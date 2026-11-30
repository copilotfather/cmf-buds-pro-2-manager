# Google Play preparation

## Listing draft (English)

**Title (23/30):** CMF Buds Pro 2 Manager

**Short description (72/80):** An independent CMF Buds Pro 2 companion for controls, battery and widgets.

**Full description:**

An independent Android companion for CMF Buds Pro 2. Connect your earbuds over Bluetooth to view battery and connection status, adjust supported controls, and personalize your home screen with widgets.

• Check earbud and case battery status and connection diagnostics.
• Use available ANC, transparency, bass and game-mode controls. Support depends on earbud firmware and hardware revision.
• Explore local audio tools, listening profiles, battery history and optional Auto ANC.
• Add home-screen widgets for quick access to supported controls.
• Find nearby earbuds with an acoustic signal and safety confirmation.
• Try experimental CMF Watch Pro 2 integration; watch features require a compatible watch and remain in beta.

This app does not install or modify earbud firmware. Firmware checks are advisory; use Nothing X for official firmware installation. Some experimental controls may not work on every firmware or phone.

This is an independent, community-developed app. It is not affiliated with, endorsed by, or sponsored by Nothing or CMF. CMF and Nothing are trademarks of their respective owners.

**Privacy policy URL:** https://github.com/copilotfather/cmf-buds-pro-2-manager/blob/main/PRIVACY_POLICY.md

## Console declarations to complete

- App category: Tools. Ads: No (verify final binary and SDK inventory before submission).
- Target audience: select the intended adult/general audience; do not target children unless the app and policy declarations are changed accordingly.
- App access: all core features are available without an account; provide reviewer steps for Bluetooth hardware and the optional watch beta if those screens are reviewed.
- Content rating: complete the IARC questionnaire in Play Console.
- Data safety: based on the current code audit, the app has no developer backend, ads, or analytics SDK. Confirm the final Play AAB and all included libraries before declaring whether data is collected/shared. Device data is processed locally; user-initiated audio/notification forwarding goes to the user's paired PC/watch, not the developer. See privacy policy for GitHub catalogue requests and optional permissions.
- Health apps declaration: decide with the final health feature scope; the watch beta displays locally synchronized health readings and hearing-dose estimates.
- Store assets: use `play-assets/app-icon-512.png` and `play-assets/feature-graphic-1024x500.png`; capture genuine English phone screenshots. Existing `docs/screenshots/*_preview.png` are Russian-language previews and should not be uploaded as Play screenshots.
- Contact email and developer identity: configure in Play Console.

## Build

The Play variant is `playRelease`; produce its Android App Bundle with `gradlew bundlePlayRelease`. The GitHub APK remains `assembleGithubRelease`. Upload the AAB with the Play Console upload key / Play App Signing configuration. Do not upload the GitHub APK signing key as a substitute without checking the existing Play app signing setup.

Before the first upload, set `versionCode` higher than the highest version already used by this package in Play Console.

## Outstanding release checks

- Install and exercise the Play release on API 36 and an older supported Android phone, with and without Bluetooth, microphone, location, and notification permissions.
- Verify edge-to-edge insets, large screens, locale, accessibility, startup, and background behavior on physical devices.
- Inspect the merged Play manifest and AAB: no `REQUEST_INSTALL_PACKAGES`, no GitHub self-updater UI, no unintended permissions or SDKs.
- Capture genuine English Play screenshots and the listing graphics.
- Complete Play Console declarations, reviewer instructions, contact details, app signing, and any account-specific testing requirements.
