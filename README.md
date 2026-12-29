# Mace Click Switcher — Fabric 26.2

Client-side Fabric mod source project.

## Behavior

1. First left click: normal Minecraft attack.
2. Second left click within 350 ms: cancel the attack and select hotbar slot 3.
3. Third left click: normal Minecraft attack with the item in slot 3 (put your mace there).
4. Repeat the sequence.

The second click only switches slots; it does not attack. The click window is currently 350 ms.

## Build

Requirements: JDK 25, Gradle 9.x, Minecraft 26.2, Fabric Loader and Fabric API versions specified in `gradle.properties`.

Run from this project directory:

```bash
gradle build
```

The built mod JAR will be in `build/libs/`.

## GitHub Actions

The workflow at `.github/workflows/build.yml` builds the mod on every push and can also be started manually from the Actions tab. Download the artifact named `MaceClickSwitcher-Fabric-26.2` from a successful run.

This source has been corrected to remove the invalid `client.screen` field access. It still needs a successful GitHub build and in-game test against the exact Minecraft 26.2 / Fabric API release.
