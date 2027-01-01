# Integrating the PVZ Editor overlay

This is a native Android UI scaffold, not a ready-to-install modified game APK.

## Source integration
1. Add `PvzEditorOverlay.java` to an Android project using package `com.pvzeditor`.
2. In an Activity source you own or are authorized to modify, call `PvzEditorOverlay.attach(this)` after `setContentView(...)`.
3. Build and test the host app first.
4. Connect the preview/import/apply actions only after the target asset format is parsed and validated.

## Current behavior
- Adds a small PVZ EDITOR button to the Activity content view.
- Opens a native AlertDialog panel.
- Plant Editor opens a plant selector.
- Preview/import/apply/restore currently show explanatory placeholder messages.

## Not implemented yet
- No APK patching, game-memory modification, asset replacement, or compiled animation decoding.
- The target PVZ v3.6.0 APK has not been rebuilt with this code.
