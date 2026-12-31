# Changelog

All notable changes to Copilot are documented here. Each entry corresponds to a
released version tag and is built from the commits between that tag and the
previous one. This project loosely follows [Keep a Changelog](https://keepachangelog.com)
and [Semantic Versioning](https://semver.org).

## [0.31.7] - 2026-12-31

### Fixed
- Listen on the new topic right after it is regenerated
- Keep the knob selection on screen when twisting fast across pages

### Build
- Bump com.github.TeamNewPipe:NewPipeExtractor from v0.26.4 to v0.27.3
- Bump androidx.lifecycle from 2.11.0 to 2.11.1
- Bump androidx.activity:activity-compose from 1.13.0 to 1.13.1
- Bump com.google.zxing:core from 3.5.4 to 3.6.0 (#67)
- Bump androidx.core:core-ktx from 1.19.1 to 1.20.0 (#66)
- Bump org.json:json from 20260814 to 20261213
- Bump androidx.compose:compose-bom from 2026.09.00 to 2026.12.00
- Bump gradle-wrapper from 9.9.3 to 9.9.4 (#64)
- Bump kotlin from 2.4.21 to 2.5.0 (#62)
- Bump gradle-wrapper from 9.9.2 to 9.9.3 (#61)
- Bump gradle-wrapper from 9.9.1 to 9.9.2 (#60)
- Bump com.android.application from 9.5.1 to 9.5.3 (#58)
- Bump org.robolectric:robolectric from 4.18 to 4.18.1 (#57)
- Bump org.jetbrains.kotlinx:kotlinx-serialization-json (#56)
- Bump gradle-wrapper from 9.9.0 to 9.9.1 (#55)
- Bump org.robolectric:robolectric from 4.17 to 4.18 (#54)
- Bump com.android.application from 9.5.0 to 9.5.1 (#52)
- Bump gradle-wrapper from 9.8.2 to 9.9.0 (#53)
- Bump androidx.datastore:datastore-preferences (#51)
- Bump com.android.application from 9.4.1 to 9.5.0 (#50)
- Bump gradle-wrapper from 9.8.1 to 9.8.2 (#49)
- Bump okhttp from 5.5.0 to 5.5.1 (#47)
- Bump org.jetbrains.kotlinx:kotlinx-serialization-json (#48)

## [0.31.6] - 2026-10-26

### Added
- Log which paste host served a successful upload

## [0.31.5] - 2026-10-26

### Fixed
- Fall back to paste.c-net.org when dpaste upload fails

## [0.31.3] - 2026-10-26

### Added
- Log each stale APK removed at startup

## [0.31.2] - 2026-10-26

### Added
- Download percentage and stale APK cleanup

## [0.31.0] - 2026-10-26

### Added
- Self-update from GitHub releases

## [0.30.1] - 2026-10-24

### Added
- Route youtube commands through NewPipe when the toggle is on

## [0.30.0] - 2026-10-16

### Added
- Optional YouTube Music playback through NewPipe

### Build
- Bump gradle-wrapper from 9.8.0 to 9.8.1 (#46)
- Bump kotlin from 2.4.20 to 2.4.21 (#45)
- Bump androidx.core:core-ktx from 1.13.1 to 1.19.1 (#43)
- Bump androidx.navigation:navigation-compose (#44)
- Bump gradle-wrapper from 9.7.1 to 9.8.0 (#42)
- Bump com.android.application from 9.4.0 to 9.4.1 (#41)

## [0.29.2] - 2026-09-20

### Fixed
- Arm BACK grabber when bubble is requested after Copilot paused

### Build
- Bump org.robolectric:robolectric from 4.16.1 to 4.17 (#40)
- Bump kotlin from 2.4.10 to 2.4.20 (#39)
- Bump androidx.navigation:navigation-compose (#38)
- Bump androidx.compose:compose-bom (#37)
- Bump com.android.application from 9.3.2 to 9.4.0 (#36)
- Bump androidx.navigation:navigation-compose (#35)
- Bump actions/setup-java from 5 to 6
- Bump com.android.application from 9.3.1 to 9.3.2 (#33)
- Bump gradle-wrapper from 9.7.0 to 9.7.1 (#32)
- Bump androidx.compose:compose-bom (#31)
- Bump okhttp from 5.4.0 to 5.5.0 (#29)
- Bump org.json:json from 20260719 to 20260814
- Bump gradle-wrapper from 9.6.1 to 9.7.0 (#28)

## [0.29.1] - 2026-08-03

### Fixed
- Knob long-press via the carbox's BUTTON_1 hold channel

## [0.29.0] - 2026-08-02

### Added
- Knob long-press delete + knob-ready confirm dialogs + Discover promote-on-use

### Fixed
- Locale.forLanguageTag over the deprecated Locale constructor

## [0.28.0] - 2026-07-27

### Added
- App language setting — English/Romanian, full UI translation

### Changed
- Plain Gradle console in make check (tmux drops rich-console floods)

### Build
- Bump com.github.TeamNewPipe:NewPipeExtractor (#26)
- Bump org.json:json from 20260522 to 20260719

## [0.27.2] - 2026-07-18

### Added
- Bigger white voice-dialog text, action button before Cancel

## [0.27.1] - 2026-07-18

### Added
- Voice adds land first + play-by-voice on Songs

## [0.27.0] - 2026-07-17

### Added
- Add-by-voice tile on Discover

### Changed
- Enable parallel Gradle sync (Android Studio suggestion)

### Build
- Bump kotlin from 2.4.0 to 2.4.10 (#24)
- Bump com.android.application from 9.2.1 to 9.3.0 (#23)

## [0.26.2] - 2026-07-14

### Fixed
- Arm a safety-net repair on deliveries into a live split

## [0.26.1] - 2026-07-13

### Fixed
- Declare YouTube and SoundCloud in manifest queries

## [0.26.0] - 2026-07-13

### Added
- Launch plain-YouTube links in the YouTube app

## [0.25.2] - 2026-07-13

### Added
- Switch log share from litterbox to dpaste.com

## [0.25.1] - 2026-07-12

### Fixed
- Confirm guard ignores off-screen Go-now node

## [0.25.0] - 2026-07-12

### Added
- Clear-all button in the Songs list header

### Fixed
- Drop dead safe call on non-null Response.body

## [0.24.0] - 2026-07-10

### Added
- Share log via 72h upload + on-screen QR

## [0.23.7] - 2026-07-10

### Added
- Converge every command through the repair reconciler

## [0.23.6] - 2026-07-10

### Added
- Fill the half-empty split that LAUNCH_ADJACENT builds on the carbox

## [0.23.5] - 2026-07-09

### Added
- Reconcile toward the nav|music split instead of protecting it

## [0.23.4] - 2026-07-09

### Fixed
- Deliver destinations plain — nav apps exit splits on deep links

## [0.23.3] - 2026-07-09

### Added
- Pair nav targets with the last music app

## [0.23.2] - 2026-07-09

### Added
- Opt-in split-screen launches with paired nav|music orchestration

## [0.23.1] - 2026-07-09

### Fixed
- Keep split-screen alive with FLAG_ACTIVITY_LAUNCH_ADJACENT

## [0.23.0] - 2026-07-09

### Added
- Portrait layout mode behind a Settings orientation dropdown

### Changed
- Drop design screenshots

### Fixed
- Let long tile labels wrap to 2 lines under tall fonts

## [0.22.0] - 2026-07-09

### Added
- Tiles-per-page sliders for the menu and list rails

### Fixed
- Only mirror pager settles caused by real finger drags
- Keep the first knob event off the tap-only chrome

## [0.21.5] - 2026-07-08

### Added
- Glow intensity slider for the theme background

## [0.21.4] - 2026-07-08

### Added
- Top-center navy glow under the BMW sweep

### Fixed
- Drop redundant cast flagged by the compiler

## [0.21.3] - 2026-07-08

### Added
- Toggle for the theme background sweep

## [0.21.2] - 2026-07-08

### Added
- Faded M tricolor background sweep for the BMW theme

## [0.21.1] - 2026-07-06

### Added
- Focused-item dot strip on paged rails

## [0.21.0] - 2026-07-06

### Added
- BMW theme behind a Settings theme dropdown

## [0.20.3] - 2026-07-05

### Fixed
- Show SoundCloud tracks on the now-playing strip

## [0.20.2] - 2026-07-05

### Fixed
- Tint now-playing note glyph for in-car legibility

## [0.20.1] - 2026-07-05

### Fixed
- Auto-return after launch + pause live playback so deep links switch tracks

## [0.20.0] - 2026-07-05

### Added
- Accept and launch SoundCloud tracks and playlists

## [0.19.0] - 2026-07-05

### Added
- Honest connection state from stream lifecycle + status redesign

## [0.18.0] - 2026-07-05

### Added
- Amber focus fill on tiles + grouped settings screen

## [0.17.4] - 2026-07-04

### Added
- Single big line "Title - Artist" in now-playing strip

## [0.17.3] - 2026-07-03

### Fixed
- Sync page dots/focus when swiping the pager by finger

## [0.17.2] - 2026-07-03

### Added
- Persistent now-playing strip on all browsing screens

### Fixed
- Stop fast-twist page bounce; paginate Music 4-up

## [0.17.1] - 2026-07-03

### Fixed
- Liked-count badge, uniform home icons, aligned wrapping tiles

## [0.17.0] - 2026-07-03

### Added
- Knob-rail redesign — vertical tiles across all screens

### Build
- Bump gradle-wrapper from 9.6.0 to 9.6.1 (#22)
- Bump androidx.compose:compose-bom (#21)
- Skip auto-generated changelog commits

### Docs
- Tidy up changelog history

## [0.16.2] - 2026-06-29

### Build
- Auto-generate CHANGELOG.md on release

## [0.16.1] - 2026-06-29

### Changed
- Music Time Machine now randomises sweep direction and builds years up to the #1 track.

## [0.16.0] - 2026-06-28

### Changed
- Music Time Machine replaces Top Weekly — a chronological, random-years tour of the charts.

## [0.15.0] - 2026-06-27

### Added
- Tap Waze's "Go now" via the car knob (DPAD_CENTER) press.

### Docs
- Design spec and implementation plan for the Waze Go-now knob tap.

## [0.14.1] - 2026-06-25

### Changed
- Resolved Kotlin compiler warnings.

## [0.14.0] - 2026-06-25

### Added
- Configurable tile text size and highlight border in Settings.

### Build
- Bump Gradle wrapper 9.5.1 → 9.6.0 (#20).
- Bump com.google.zxing:core 3.5.3 → 3.5.4 (#19).
- Bump actions/checkout 6 → 7.

## [0.13.1] - 2026-06-22

### Added
- In-app accessibility grant flow and documented permissions.

## [0.13.0] - 2026-06-22

### Build
- Move the signing key out of the repo (local-only keystore).

### Fixed
- Make the topic-determinism test JVM-independent.

## [0.12.0] - 2026-06-22

### Added
- Dynamic per-install ntfy topic with QR pairing.

## [0.11.0] - 2026-06-21

### Added
- Auto-start on boot behind a Settings toggle (FGS-free boot path).

## [0.10.0] - 2026-06-20

### Changed
- Unify all tile grids onto one readable inline tile (icon/cover on the left, big label).

### Build
- Bump lifecycle 2.10.0 → 2.11.0 (#17).
- Bump androidx.compose:compose-bom (#16).

## [0.9.3] - 2026-06-15

### Fixed
- Show the focus ring on the Home heart for knob navigation.

### Docs
- Add README.

## [0.9.2] - 2026-06-14

### Changed
- Liked screen is now a readable list with Copy; dropped per-item delete.

## [0.9.1] - 2026-06-14

### Added
- Home heart reflects saved state (outline vs filled).

## [0.9.0] - 2026-06-14

### Added
- Liked Songs — mark the currently-playing track to a local list.

## [0.8.2] - 2026-06-13

### Changed
- Shuffle the Top Weekly playlist.

## [0.8.1] - 2026-06-12

### Fixed
- Music page uses the standard ScreenHeader (back + title) with sub-screen padding.

## [0.8.0] - 2026-06-12

### Added
- 2×2 home (Waze / Maps / Places / Music) plus a dedicated Music page hosting the five media tiles.

## [0.7.1] - 2026-06-12

### Fixed
- Shrink the Top Weekly busy spinner — progress ring was clipped at icon size.

## [0.7.0] - 2026-06-12

### Added
- Top Weekly — one-tap US+GB chart queue via an anonymous temp playlist.

## [0.6.2] - 2026-06-12

### Fixed
- Discover tiles get the sibling-tile look and keep knob focus across a mix launch.

### Build
- Add `make check` (assembleDebug + unit tests + lint).

## [0.6.1] - 2026-06-11

### Fixed
- Auto-start discovered playlists like Pilot-published ones.

## [0.6.0] - 2026-06-11

### Added
- Discover — keyword music discovery via the NewPipe Extractor.

## [0.5.0] - 2026-06-11

### Changed
- Remove auto-start on carbox boot.
- Read locale from `LocalConfiguration` in composables.

### Build
- Migrate to AGP 9.2.1 with built-in Kotlin, compileSdk 37 (interim: Kotlin 2.4.0, AGP 8.13.2, compileSdk 36, Gradle 9.5.1).
- Run `testDebugUnitTest` in release.sh (AGP 9 dropped release unit tests).
- Add Dependabot weekly updates + CI auto-merge for patch/minor.
- Dependency bumps: turbine 1.1.0 → 1.2.1 (#15), org.json 20240303 → 20260522,
  okhttp 4.12.0 → 5.4.0, compose-bom, activity-compose (#7), coroutines-test (#6),
  navigation-compose (#4), serialization-json (#13), lifecycle 2.8.6 → 2.10.0 (#5),
  datastore-preferences (#11), test core-ktx 1.6.1 → 1.7.0 (#9), test.ext:junit 1.2.1 → 1.3.0 (#8).

## [0.4.0] - 2026-06-08

### Added
- Show the app version on the Status screen.

## [0.3.1] - 2026-06-08

### Fixed
- Ignore non-app windows when tracking the foreground app for switch-back.

## [0.3.0] - 2026-06-08

### Added
- Auto-return to the previous app after YT Music loads.

### Build
- Add `scripts/version.sh` + Makefile (version/release/wrapper targets).

## [0.2.0] - 2026-06-07

Initial released version. Highlights of the work leading up to it:

### Added
- Receive and dispatch messages by `form`/`cmd`: songs (11-char video-id validation),
  Waze navigation (host-allowlist, `com.waze`), Google Maps (`cmd=maps`, App Links),
  and radio via VLC (`cmd=radio`).
- Wire schema evolution to v3; merged DriveDeck into Copilot.
- Shuffle YT Music playlists on launch.
- BMW iDrive knob navigation — linear walk with a bold focus border.
- Overlay bubble on Pilot events; bring Copilot to front on BACK while showing.
- Promote items to the top of the saved list on re-share/tap.
- Surface drop reasons and clock skew on the status screen; surface launch failures to the driver.
- Auto-start MainActivity on boot via a foreground-service bounce.
- 2×2 home grid with larger tiles; resume the last screen.

### Changed
- Adopt PilotTheme; amber-on-charcoal bubble icon and new launcher icon.

### Fixed
- Bind UI to a process-scoped state flow to avoid a cold-start race.
- Knob-nav desync; centered launcher play-triangle.
- Declare `com.waze`, YT Music, and Google Maps in `<queries>` for Android 11+.
- Drop `setPackage` for `cmd=maps` to support App Links.
- Crash logs to Downloads; scrollable status; home/list layout polish.

### Build
- Release automation — wrapper, signing, `release.sh`, docs.

[0.31.7]: https://github.com/Vladutu/copilot/compare/v0.31.6...v0.31.7
[0.31.6]: https://github.com/Vladutu/copilot/compare/v0.31.5...v0.31.6
[0.31.5]: https://github.com/Vladutu/copilot/compare/v0.31.4...v0.31.5
[0.31.3]: https://github.com/Vladutu/copilot/compare/v0.31.2...v0.31.3
[0.31.2]: https://github.com/Vladutu/copilot/compare/v0.31.1...v0.31.2
[0.31.0]: https://github.com/Vladutu/copilot/compare/v0.30.1...v0.31.0
[0.30.1]: https://github.com/Vladutu/copilot/compare/v0.30.0...v0.30.1
[0.30.0]: https://github.com/Vladutu/copilot/compare/v0.29.2...v0.30.0
[0.29.2]: https://github.com/Vladutu/copilot/compare/v0.29.1...v0.29.2
[0.29.1]: https://github.com/Vladutu/copilot/compare/v0.29.0...v0.29.1
[0.29.0]: https://github.com/Vladutu/copilot/compare/v0.28.0...v0.29.0
[0.28.0]: https://github.com/Vladutu/copilot/compare/v0.27.2...v0.28.0
[0.27.2]: https://github.com/Vladutu/copilot/compare/v0.27.1...v0.27.2
[0.27.1]: https://github.com/Vladutu/copilot/compare/v0.27.0...v0.27.1
[0.27.0]: https://github.com/Vladutu/copilot/compare/v0.26.2...v0.27.0
[0.26.2]: https://github.com/Vladutu/copilot/compare/v0.26.1...v0.26.2
[0.26.1]: https://github.com/Vladutu/copilot/compare/v0.26.0...v0.26.1
[0.26.0]: https://github.com/Vladutu/copilot/compare/v0.25.2...v0.26.0
[0.25.2]: https://github.com/Vladutu/copilot/compare/v0.25.1...v0.25.2
[0.25.1]: https://github.com/Vladutu/copilot/compare/v0.25.0...v0.25.1
[0.25.0]: https://github.com/Vladutu/copilot/compare/v0.24.0...v0.25.0
[0.24.0]: https://github.com/Vladutu/copilot/compare/v0.23.7...v0.24.0
[0.23.7]: https://github.com/Vladutu/copilot/compare/v0.23.6...v0.23.7
[0.23.6]: https://github.com/Vladutu/copilot/compare/v0.23.5...v0.23.6
[0.23.5]: https://github.com/Vladutu/copilot/compare/v0.23.4...v0.23.5
[0.23.4]: https://github.com/Vladutu/copilot/compare/v0.23.3...v0.23.4
[0.23.3]: https://github.com/Vladutu/copilot/compare/v0.23.2...v0.23.3
[0.23.2]: https://github.com/Vladutu/copilot/compare/v0.23.1...v0.23.2
[0.23.1]: https://github.com/Vladutu/copilot/compare/v0.23.0...v0.23.1
[0.23.0]: https://github.com/Vladutu/copilot/compare/v0.22.0...v0.23.0
[0.22.0]: https://github.com/Vladutu/copilot/compare/v0.21.5...v0.22.0
[0.21.5]: https://github.com/Vladutu/copilot/compare/v0.21.4...v0.21.5
[0.21.4]: https://github.com/Vladutu/copilot/compare/v0.21.3...v0.21.4
[0.21.3]: https://github.com/Vladutu/copilot/compare/v0.21.2...v0.21.3
[0.21.2]: https://github.com/Vladutu/copilot/compare/v0.21.1...v0.21.2
[0.21.1]: https://github.com/Vladutu/copilot/compare/v0.21.0...v0.21.1
[0.21.0]: https://github.com/Vladutu/copilot/compare/v0.20.3...v0.21.0
[0.20.3]: https://github.com/Vladutu/copilot/compare/v0.20.2...v0.20.3
[0.20.2]: https://github.com/Vladutu/copilot/compare/v0.20.1...v0.20.2
[0.20.1]: https://github.com/Vladutu/copilot/compare/v0.20.0...v0.20.1
[0.20.0]: https://github.com/Vladutu/copilot/compare/v0.19.0...v0.20.0
[0.19.0]: https://github.com/Vladutu/copilot/compare/v0.18.0...v0.19.0
[0.18.0]: https://github.com/Vladutu/copilot/compare/v0.17.4...v0.18.0
[0.17.4]: https://github.com/Vladutu/copilot/compare/v0.17.3...v0.17.4
[0.17.3]: https://github.com/Vladutu/copilot/compare/v0.17.2...v0.17.3
[0.17.2]: https://github.com/Vladutu/copilot/compare/v0.17.1...v0.17.2
[0.17.1]: https://github.com/Vladutu/copilot/compare/v0.17.0...v0.17.1
[0.17.0]: https://github.com/Vladutu/copilot/compare/v0.16.2...v0.17.0
[0.16.2]: https://github.com/Vladutu/copilot/compare/v0.16.1...v0.16.2
[0.16.1]: https://github.com/Vladutu/copilot/compare/v0.16.0...v0.16.1
[0.16.0]: https://github.com/Vladutu/copilot/compare/v0.15.0...v0.16.0
[0.15.0]: https://github.com/Vladutu/copilot/compare/v0.14.1...v0.15.0
[0.14.1]: https://github.com/Vladutu/copilot/compare/v0.14.0...v0.14.1
[0.14.0]: https://github.com/Vladutu/copilot/compare/v0.13.1...v0.14.0
[0.13.1]: https://github.com/Vladutu/copilot/compare/v0.13.0...v0.13.1
[0.13.0]: https://github.com/Vladutu/copilot/compare/v0.12.0...v0.13.0
[0.12.0]: https://github.com/Vladutu/copilot/compare/v0.11.0...v0.12.0
[0.11.0]: https://github.com/Vladutu/copilot/compare/v0.10.0...v0.11.0
[0.10.0]: https://github.com/Vladutu/copilot/compare/v0.9.3...v0.10.0
[0.9.3]: https://github.com/Vladutu/copilot/compare/v0.9.2...v0.9.3
[0.9.2]: https://github.com/Vladutu/copilot/compare/v0.9.1...v0.9.2
[0.9.1]: https://github.com/Vladutu/copilot/compare/v0.9.0...v0.9.1
[0.9.0]: https://github.com/Vladutu/copilot/compare/v0.8.2...v0.9.0
[0.8.2]: https://github.com/Vladutu/copilot/compare/v0.8.1...v0.8.2
[0.8.1]: https://github.com/Vladutu/copilot/compare/v0.8.0...v0.8.1
[0.8.0]: https://github.com/Vladutu/copilot/compare/v0.7.1...v0.8.0
[0.7.1]: https://github.com/Vladutu/copilot/compare/v0.7.0...v0.7.1
[0.7.0]: https://github.com/Vladutu/copilot/compare/v0.6.2...v0.7.0
[0.6.2]: https://github.com/Vladutu/copilot/compare/v0.6.1...v0.6.2
[0.6.1]: https://github.com/Vladutu/copilot/compare/v0.6.0...v0.6.1
[0.6.0]: https://github.com/Vladutu/copilot/compare/v0.5.0...v0.6.0
[0.5.0]: https://github.com/Vladutu/copilot/compare/v0.4.0...v0.5.0
[0.4.0]: https://github.com/Vladutu/copilot/compare/v0.3.1...v0.4.0
[0.3.1]: https://github.com/Vladutu/copilot/compare/v0.3.0...v0.3.1
[0.3.0]: https://github.com/Vladutu/copilot/compare/v0.2.0...v0.3.0
[0.2.0]: https://github.com/Vladutu/copilot/releases/tag/v0.2.0
