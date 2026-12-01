# Apex Garage 3D 1.8.4

Create, tune and race cars. Version 1.8.4 fixes vehicle collision, deformation, bridge support, door and mirror impacts, and braking. Solaris LSR and Phantom X-3000 have built-in brakes with three and five times the strongest normal brake force respectively. See RELEASE_NOTES_1.8.4.md for details.

## Play and install

- Browser and iPhone: https://sustavdima95-svg.github.io/apex-garage-3d/
- On iPhone open the site in Safari, tap Share > Add to Home Screen, then launch the new icon. This is an installable web app, not a signed IPA.
- On Android download `ApexGarage3D-android.apk` from the v1.8.4 GitHub Release. The Android Studio project is in `mobile/android/ApexGarage3D`.
- On Windows, Linux or macOS download the corresponding release ZIP and run the enclosed application.
- iOS Xcode sources are in `mobile/ios/ApexGarage3D` and the `ApexGarage3D-iOS-Xcode.zip` release asset. A signed IPA requires an Apple developer signing profile and is not provided.

## AI car design

In the garage on phones tap ✦ ИИ. Select the mobile Qwen2.5 0.5B model and load it on first use. It requires a compatible WebGPU browser and downloads model weights separately (~945 MB VRAM required); the model weights are not included in the APK or web app. A device without WebGPU can still play. On desktop the Ollama Qwen3 14B launchers remain in the desktop ZIPs.

## Controls

Steer with the large left/right buttons. The gas and brake are the tall pedals; nitro and handbrake are beside them. Swipe on the open part of the screen to look around. The one Actions menu contains camera, doors, exit, upright reset, return to start and fullscreen.

## Build

- Android: JDK 17, Android SDK 35 and Gradle 8.11.1; open `mobile/android/ApexGarage3D` in Android Studio or run `gradle assembleDebug` from that directory. The APK distributed by CI is debug signed for installation and testing; future builds might require uninstalling the previous version before installing an APK signed by a different key.
- iOS: open `mobile/ios/ApexGarage3D/ApexGarage3D.xcodeproj` in Xcode on macOS and set your Apple signing team to run on a device. GitHub CI builds the unsigned iOS Simulator target and packages the Xcode source.
- Desktop: `npm install` then `npm run build`. CI uploads Windows, Linux and macOS release archives with the AI launchers.

The mobile UI is built from the supplied Solaris Clean game. Original game logic, vehicle customisation and desktop AI options remain available.
