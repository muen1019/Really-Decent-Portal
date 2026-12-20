# Really Decent Portal release notes

[繁體中文](RELEASE_NOTES.zh-Hant.md)

## 0.1.11

- Added native system shortcut capture for compatible Android devices and Samsung DeX. Supported shortcuts, such as Alt+Tab and the Windows key, can be sent to the focused remote desktop without enabling the accessibility service.
- Uses Android's keyboard capture API on Android 16 QPR2 (API 36.1) and later, with the Samsung DeX API on compatible older devices. Capture is released when the remote session loses focus or disconnects.
- Added the **Native shortcut capture (DeX / Android)** option in Settings, enabled by default. The supported shortcuts depend on the device and firmware.
- Existing installations signed with the release key can update directly and retain saved connections and settings.

[Download 0.1.11](https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.11)

## 0.1.10

- On the screen trackpad, slow swipes move the pointer more precisely. A quick swipe carries the pointer briefly in the same direction after you lift your finger and gradually slows to a stop. Touch the screen again to stop it immediately.
- When the desktop is zoomed in or the on-screen keyboard covers part of it, the view follows the screen-trackpad pointer near the edge of the visible area.
- Added more padding around the artwork in the launcher and README icons.

[Download 0.1.10](https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.10)

## 0.1.9

Updated the Android launcher icon with a teal tablet in front of a desktop monitor and gold remote connection arrows. The icon matches the project README.

## 0.1.8

### Screen touchpad

- In screen touchpad mode, double-tap with one finger and move while the second touch is still down to drag with the left button. The second touch can land slightly away from the first. Two quick taps released without dragging still double-click.
- For a right-click, tap with two fingers or hold one finger still and release it. Double-tap with two fingers and move while the second touch is still down to drag with the right button.
- Swipe with two fingers to scroll the remote content vertically or horizontally. Pinch or spread to resize the entire remote desktop view on the Android screen.

With **Double-tap and drag** enabled, a single tap can wait for Android’s double-tap timeout before sending the click. Turn off the setting for clicks on lift.

### Downloads

Install the signed `Really-Decent-Portal-0.1.8-arm64-v8a.apk` on an ARM64 device running Android 10 (API 29) or later. Use `SHA256SUMS.txt` or `RELEASE_ARTIFACTS.json` to verify the APK and the matching `Really-Decent-Portal-0.1.8-source.zip`. The matching source ZIP includes build instructions and license notices. GitHub’s generated **Source code** downloads use the `v0.1.8` tag.

[0.1.8 release](https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.8)
