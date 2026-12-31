package com.vladutu.copilot.net

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.util.concurrent.TimeUnit

class NtfySubscriberTest {

    private lateinit var server: MockWebServer

    private val now = 1717250000L
    private val maxAge = 30L

    @Before
    fun setUp() {
        server = MockWebServer()
        server.start()
    }

    @After
    fun tearDown() {
        server.shutdown()
    }

    private fun makeSubscriber(topic: String = "test-topic"): NtfySubscriber = NtfySubscriber(
        client = OkHttpClient(),
        base = server.url("").toString().trimEnd('/'),
        topic = topic,
        clock = { now },
        maxAgeSec = maxAge,
    )

    /** The parsed payloads only, without the Opened/Dropped lifecycle events. */
    private fun payloads() = makeSubscriber().subscribe()
        .filterIsInstance<StreamEvent.Payload>()
        .map { it.result }

    private fun ytPayload(ts: Long, list: String): String =
        """{"v":3,"ts":$ts,"cmd":"ytmusic","form":"playlist","url":"https://music.youtube.com/watch?list=$list&shuffle=1"}"""

    @Test
    fun `emits accepted result for a valid message`() = runTest {
        server.enqueue(MockResponse().setBody(envelope(ytPayload(now, "PLone"))))

        val result = withTimeout(2000) { payloads().first() }
        assertTrue(result is ParseResult.Accepted)
        assertEquals(
            "https://music.youtube.com/watch?list=PLone&shuffle=1",
            (result as ParseResult.Accepted).message.url,
        )
    }

    @Test
    fun `emits rejected result for a stale message`() = runTest {
        val staleTs = now - maxAge - 100
        server.enqueue(MockResponse().setBody(envelope(ytPayload(staleTs, "PLstale"))))

        val result = withTimeout(2000) { payloads().first() }
        assertTrue(result is ParseResult.Rejected)
        assertTrue((result as ParseResult.Rejected).reason.contains("stale"))
    }

    @Test
    fun `filters out keepalive lines, only emits real results`() = runTest {
        val keepalive = """{"id":"x","time":$now,"event":"keepalive","topic":"t"}"""
        server.enqueue(MockResponse().setBody(keepalive + "\n" + envelope(ytPayload(now, "PLgood"))))

        val result = withTimeout(2000) { payloads().first() }
        assertTrue(result is ParseResult.Accepted)
        assertEquals(
            "https://music.youtube.com/watch?list=PLgood&shuffle=1",
            (result as ParseResult.Accepted).message.url,
        )
    }

    @Test
    fun `signals Opened on subscribe and Dropped when the stream ends`() = runTest {
        server.enqueue(MockResponse().setBody(envelope(ytPayload(now, "PLone"))))

        val events = withTimeout(2000) { makeSubscriber().subscribe().take(3).toList() }
        assertTrue(events[0] is StreamEvent.Opened)
        assertTrue(events[1] is StreamEvent.Payload)
        assertTrue(events[2] is StreamEvent.Dropped)
    }

    @Test
    fun `signals Opened without any message - connect alone means healthy`() = runTest {
        // Keepalive only, no real message: the stream must still report Opened,
        // because days can pass between real messages.
        val keepalive = """{"id":"x","time":$now,"event":"keepalive","topic":"t"}"""
        server.enqueue(MockResponse().setBody(keepalive + "\n"))

        val event = withTimeout(2000) { makeSubscriber().subscribe().first() }
        assertTrue(event is StreamEvent.Opened)
    }

    @Test
    fun `reconnects after the server closes the stream`() = runTest {
        server.enqueue(MockResponse().setBody(envelope(ytPayload(now, "PLfirst"))))
        server.enqueue(MockResponse().setBody(envelope(ytPayload(now, "PLsecond"))))

        val urls = withTimeout(5000) {
            payloads()
                .take(2)
                .toList()
                .map { (it as ParseResult.Accepted).message.url }
        }
        assertEquals(
            listOf(
                "https://music.youtube.com/watch?list=PLfirst&shuffle=1",
                "https://music.youtube.com/watch?list=PLsecond&shuffle=1",
            ),
            urls,
        )
    }

    @Test
    fun `switching topic subscribes to the new one while the old stream is still alive`() = runBlocking {
        // A quiet but healthy stream: only keepalives, for much longer than the test waits.
        val keepalive = """{"id":"x","time":$now,"event":"keepalive","topic":"t"}""" + "\n"
        repeat(2) {
            server.enqueue(
                MockResponse().setBody(keepalive.repeat(100))
                    .throttleBody(keepalive.length.toLong(), 100, TimeUnit.MILLISECONDS),
            )
        }
        val topic = MutableStateFlow("old")
        val opened = Channel<String>(Channel.UNLIMITED)
        // Same shape as ListenerService.runLoop.
        val listener = launch(Dispatchers.IO) {
            topic.collectLatest { t ->
                makeSubscriber(t).subscribe().collect { if (it is StreamEvent.Opened) opened.send(t) }
            }
        }
        try {
            assertEquals("old", withTimeout(2000) { opened.receive() })
            topic.value = "new"
            assertEquals("new", withTimeoutOrNull(2000) { opened.receive() })
        } finally {
            listener.cancel()
        }
    }

    private fun envelope(payload: String): String =
        """{"id":"x","time":$now,"event":"message","topic":"t","message":${q(payload)}}""" + "\n"

    private fun q(s: String): String =
        "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"") + "\""
}
