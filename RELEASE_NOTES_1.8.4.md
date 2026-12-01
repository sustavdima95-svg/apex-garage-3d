# Apex Garage 3D 1.8.4 — Major bug fixes

This release focuses on crash behaviour, vehicle integrity and mobile collision performance.

## Fixed

- Crash deformation now handles additional surfaces that touch during the crush, rather than only the first contact. The front shell and supporting parts stay connected instead of leaving large holes or suspended fragments.
- Wall impacts absorb speed during the crush. Below 170 km/h the car does not rebound; above that speed rebound increases gradually with impact speed.
- Damage processing has bounded work on mobile to reduce collision freezes.
- Road and bridge collision support follows the deck across small seams, with bounded vertical corrections to prevent the car from jumping or falling through an intermittent sample.
- Each open door reacts to its own contact. A light brush closes that door; a hard hit or a reverse-direction snag can tear it away. Door-mounted mirrors can break off when struck.
- The strongest ordinary GT brakes now have a valid braking value. Solaris LSR has fixed brakes at 3× the strongest ordinary brake force; Phantom X-3000 has fixed brakes at 5×. Neither set can be swapped in the garage.
- The Phantom unlock code has been replaced with a longer secret code. Existing unlocked saves remain valid.

## Downloads

Windows, Linux and macOS desktop ZIPs and an Android APK are attached. iPhone players can install the browser game from Safari via Share > Add to Home Screen. iOS Xcode sources are attached; a device IPA requires Apple code signing. The Android APK is debug-signed for testing, so installation over an older build can require reinstalling.
