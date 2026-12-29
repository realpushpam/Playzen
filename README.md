<div align="center">

![Playzen banner](fastlane/metadata/android/en-US/images/featureGraphic.png)

# Playzen

**A simple, ad-free video player for Android, with colors that follow your video.**

![Android](https://img.shields.io/badge/Android-7.0%2B-FF6A3D?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-FF6A3D?logo=kotlin&logoColor=white)
![License](https://img.shields.io/badge/License-GPL--3.0-FF6A3D)

[Features](#-features) · [Formats](#-supported-formats) · [Build](#-build)

</div>

> [!NOTE]
> Playzen is in development and may have bugs.

## ✨ Features

| Playback | Library | Look and feel |
|---|---|---|
| Audio and subtitle track selection | Tree, folder and file views | Colors from the video or cover art |
| Playback speed and subtitle delay | Search | Material 3 design |
| Swipe for brightness, volume and seek | Play from URL or file picker | Light and dark themes |
| Zoom and picture-in-picture | SMB, FTP, SFTP and WebDAV | Android TV support |
| Background playback | External subtitles | Free, with no ads |

## 🎞 Supported formats

| Type | Formats |
|---|---|
| **Video** | H.263, H.264, H.265/HEVC, MPEG-4 SP, VP8, VP9, AV1 |
| **Audio** | Vorbis, Opus, FLAC, ALAC, PCM/WAVE, MP1, MP2, MP3, AMR, AAC, AC-3, E-AC-3, DTS, DTS-HD, TrueHD |
| **Subtitles** | SRT, SSA, ASS, TTML, VTT, DVB |

Video support depends on the device. SSA/ASS styling is limited.

## 🛠 Build

**On GitHub:** open the **Actions** tab, run the build workflow and download the APK from **Artifacts**.

**On a computer** (JDK 17 or newer and the Android SDK):

```bash
./gradlew assembleDebug
```

APK files are created in `app/build/outputs/apk/debug/`. Most recent phones use `arm64-v8a`.

## 🔌 For developers

- [Player intent API](PLAYER_API.md)
- [Runtime decoder switching](feature/player/DECODER_SWITCHING.md)

## 📄 License

[MIT license](LICENSE)
