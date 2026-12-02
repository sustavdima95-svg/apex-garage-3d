# Apex Garage 3D 1.8.5

Build, tune and race cars. Version 1.8.5 adds crash replays and photo mode, independent detached wheels, stronger speed-scaled damage, breakable bridge railings, and updated bridge handling. The 1.8.4 vehicle brakes and fixes remain included. See RELEASE_NOTES_1.8.5.md.

## Play and install

- Browser and iPhone: https://sustavdima95-svg.github.io/apex-garage-3d/
- On iPhone, open the site in Safari and use Share > Add to Home Screen. This is a web app; no signed IPA is distributed.
- Android: download `ApexGarage3D-android.apk` from the v1.8.5 Release. The APK is debug signed for testing. If its signing key differs from an earlier install, you may need to uninstall that version first.
- Windows, Linux and macOS: download the ZIP for your operating system from the Release and run the enclosed app. macOS ZIPs are unsigned, so macOS may require explicit approval to open.
- iOS Xcode source: `ApexGarage3D-iOS-Xcode.zip`. Running it on an iPhone requires Apple code signing in Xcode. CI builds the unsigned simulator app only.

## Controls

On a phone, the handbrake sits above the steering buttons. Gas, brake and nitro are on the right. Tap Menu to pause, enter photo mode, view crash replays or return to garage. On a computer press Escape for the pause menu.

## Build

- Desktop: `npm install` and `npm run build`. GitHub Actions creates Windows x64, Linux x64, macOS x64 and macOS arm64 archives.
- Android: JDK 17, Android SDK 35 and Gradle 8.11.1; build in `mobile/android/ApexGarage3D` with `gradle :app:assembleDebug`.
- iOS: open `mobile/ios/ApexGarage3D/ApexGarage3D.xcodeproj` in Xcode and choose your signing team for a device build.

The AI car design models download separately when supported; the model weights are not embedded in these builds.
