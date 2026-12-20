<h1 align="center"><img align="middle" src="assets/app-icon.png" width="48" height="48" alt="" /> Really Decent Portal</h1>

<p align="center"><strong>Remote desktop for Android tablets</strong></p>

<p align="center">
  <a href="https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.11"><img src="https://img.shields.io/badge/Stable-v0.1.11-167D75?style=flat-square" alt="Stable v0.1.11" /></a>
  <img src="https://img.shields.io/badge/Android-10%2B-287E3A?style=flat-square&amp;logo=android&amp;logoColor=white" alt="Android 10 or later" />
  <a href="https://github.com/FreeRDP/FreeRDP/releases/tag/3.33.1"><img src="https://img.shields.io/badge/FreeRDP-3.33.1-276589?style=flat-square" alt="FreeRDP 3.33.1" /></a>
</p>

<p align="center">
  <a href="https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.11">Download</a> ·
  <a href="#install-and-connect">Quick start</a> ·
  <a href="RELEASE_NOTES.md">Release notes</a> ·
  <a href="README.zh-Hant.md">繁體中文</a>
</p>

Based on FreeRDP and aFreeRDP, Really Decent Portal supports physical trackpads, keyboards, mice, and the S Pen.

## Input features

- **Physical trackpads.** Use primary and secondary clicks, smooth vertical and horizontal two-finger scrolling, diagonal scrolling when the device reports both axes, and double-tap-and-hold to drag. These controls work in both touchscreen modes.
- **S Pen.** The app forwards hover, tip contact, pressure, and the barrel button through RDP pen input. Hover tracking, pen contact, and the side button were tested on a Samsung tablet in both touchscreen modes. Pen behavior depends on the remote Windows session and application.
- **Touch, keyboard, and mouse.** Switch the screen between direct touch and an on-screen trackpad. Physical keyboards support modifiers, key repeat, and system shortcut capture on compatible Android and Samsung DeX devices. The optional accessibility service offers additional shortcut compatibility. Physical mice support scrolling, dragging, and side buttons that can navigate browser history in supported browsers.

New connections default to full-screen resolution, 200% remote desktop scaling, and hidden Android system bars. If a connection ends, the dialog displays the reason. **Copy error details** includes the full error codes and diagnostic information.

## Install and connect

**Version 0.1.11** supports ARM64 devices running Android 10 (API 29) or later. The app is available in English and Traditional Chinese. [Download 0.1.11](https://github.com/muen1019/Really-Decent-Portal/releases/tag/v0.1.11)

1. Download and install `Really-Decent-Portal-0.1.11-arm64-v8a.apk`. Compare its SHA-256 against the matching `SHA256SUMS.txt`.
2. Add a remote PC and enter its address, port, and sign-in details.

The app uses the package name `io.github.muen1019.reallydecentportal`. Install the newer signed APK over an existing release to keep your saved connections and settings. Check [GitHub Releases](https://github.com/muen1019/Really-Decent-Portal/releases/latest) for updates.

## Source and licenses

The modified source is in [`source/`](source/). The native core is based on [FreeRDP 3.33.1](https://github.com/FreeRDP/FreeRDP/releases/tag/3.33.1). The matching `Really-Decent-Portal-0.1.11-source.zip` includes the source, dependency versions, and build instructions. To build from this repository, point `-SourceRoot` to `source/`. [Build instructions](SOURCE_OFFER/build/BUILD.md) · [Corresponding source](SOURCE_OFFER/SOURCE_LOCATION.md)

Licenses apply by file and component. [License scope](LICENSE.md) · [Third-party notices](THIRD_PARTY_NOTICES.en.md) · [Original license texts](LICENSES/) · [Runtime component and source map](CURRENT_RUNTIME_LICENSE_MAP.json)
