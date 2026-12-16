# VR Soundboard Builder

A GitHub-ready Android project and GitHub Actions APK builder, with a simple static website at `index.html`.

## Build
1. Create a **new** GitHub repository (do not reuse an old one).
2. Upload the contents of this folder to the repository root.
3. Open **Actions** → **Build VR Soundboard APK** → **Run workflow**.
4. Open the completed run and download the `VR-Soundboard-debug-apk` artifact.

The workflow also runs automatically on pushes to `main` or `master`.

## Website
Enable GitHub Pages in Settings → Pages → Deploy from a branch → `main` → `/ (root)`. The site explains how to trigger a build.

## Current app scope
- Seven built-in original sound effects.
- Categories, favorites, master volume, stop all.
- Android document picker for selecting audio files (custom playback is not implemented in this starter build).
- Playback through Quest audio output.

**Microphone limitation:** a normal Quest Android app cannot inject audio into the system microphone stream for other games. This project does not provide a virtual microphone or mic passthrough. USB output selection is not implemented in this starter version.
