# Test Plan — The Simplest Stopwatch 2

## General info

- App: `SimpleStopwatch.apk`
- Platform: Android
- Device: Pixel 4a emulator, Android 16
- Stack: Java 21, Maven, Appium 2 (UiAutomator2), TestNG, Allure
- Architecture: Page Object Model

## What we test

- Core stopwatch functionality — start, pause, reset.
- Settings drawer: changing the tile background color, switching the app theme.
- Overflow menu: Terms & Conditions item.
- App stability in unusual situations: rapid repeated taps, sending the app to background and back.

## Scenarios

11 in total: 8 positive and 3 negative.

### Positive

**TS-01 — First app launch**
Open the app. The main screen appears, the timer shows `00:00.00`.

**TS-02 — Start the timer**
Tap on the stopwatch tile. The timer starts counting; after 1.5 seconds the value is greater than `00:00.00` and the format is `MM:SS.cc`.

**TS-03 — Pause**
The timer is running. Tap the tile again and remember the value. Wait one second — the value hasn't changed.

**TS-04 — Reset via long-press**
The timer is paused at some value greater than zero. Long-press the tile for about a second. The value resets to `00:00.00` and the timer stays stopped.

Note: long-press only works when the timer is paused. If the timer is running, nothing happens.

**TS-05 — Opening the drawer**
Tap the drawer handle at the top of the screen. An action bar with the title `The Simplest Stopwatch 2` appears along with the settings panel.

**TS-06 — Changing the tile background color**
Drawer is open. Tap on the red section of the rainbow strip. The tile background turns red.

**TS-07 — Toggling the theme (light/dark)**
Drawer is open. Tap the theme icon. The overall app background changes — the theme has switched.

**TS-08 — Terms & Conditions**
Open the drawer, then the overflow menu (three dots), tap "Terms & Conditions". An external app opens (browser). Press the system Back — we return to the app.

### Negative

**TS-N1 — Long-press on a zero timer**
The timer is at `00:00.00` and has never been started. Long-press the tile. The value stays at `00:00.00`, the app doesn't crash, and the timer still starts on a regular tap afterwards.

**TS-N2 — Rapid repeated taps**
Do 10 taps in a row with about 100 ms between them. The app doesn't crash and the timer ends up in a consistent state — either stopped or running (depending on whether the number of taps was even or odd).

**TS-N3 — Backgrounding and coming back**
The timer is running, remember the value. Send the app to background for 3 seconds, then bring it back. The app opens on the same screen and the timer has advanced by about 3 seconds.
