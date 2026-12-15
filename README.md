# Fcitx5-Enhancer-NeoForge

This is a NeoForge port of [Fcitx5-Enhancer (Fabric)](https://github.com/NLR-DevTeam/Fcitx5-Enhancer).

For detailed information about features, usage, and how this mod works, please refer to the [original repository](https://github.com/NLR-DevTeam/Fcitx5-Enhancer).

## Supported Minecraft Versions

This repository builds NeoForge mod JARs covering all NeoForge-supported Minecraft releases from **1.20.1** to **26.3**:

| Artifact Target | Supported Minecraft Versions | Native Wayland Support |
| --- | --- | --- |
| `1.20.1` | `1.20.1` | Yes |
| `1.20.2` | `1.20.2` | Yes |
| `1.20.4` | `1.20.3`, `1.20.4` | Yes |
| `1.20.6` | `1.20.5`, `1.20.6` | Yes |
| `1.21.1` | `1.21`, `1.21.1` | Yes |
| `1.21.3` | `1.21.2`, `1.21.3` | Yes |
| `1.21.4` | `1.21.4` | Yes |
| `1.21.5` | `1.21.5` | Yes |
| `1.21.8` | `1.21.6`, `1.21.7`, `1.21.8` | Yes |
| `1.21.10` | `1.21.9`, `1.21.10` | Yes |
| `1.21.11` | `1.21.11` | Yes |
| `26.1.2` | `26.1`, `26.1.1`, `26.1.2` | Disabled (matches upstream) |
| `26.2` | `26.2` | Disabled (matches upstream) |
| `26.3` | `26.3` | Disabled (matches upstream) |

> [!NOTE]
> Minecraft 26.3 uses SDL3 and may default to native Wayland (`SDL_VIDEO_DRIVER=wayland`). If Fcitx5's input window does not appear under Wayland, either enable Fcitx 5 as your compositor's Wayland virtual keyboard or launch with `SDL_VIDEO_DRIVER=x11` (XWayland), which is also required for `libfcitx5_detector.so` X11 detection.

## Download

Download the JAR matching your Minecraft version from [GitHub Releases](https://github.com/MingxuanGame/Fcitx5-Enhancer-NeoForge/releases).

> [!IMPORTANT]
> This mod is distributed **exclusively on GitHub Releases** and will **NOT** be uploaded to **Modrinth** or **CurseForge**.

## Requirements

- [Cloth Config API](https://modrinth.com/mod/cloth-config)

## Compile

### Building the Mod

Requirements:
- **JDK 21** to run Gradle

Build all supported Minecraft versions at once:

```shell
git clone https://github.com/MingxuanGame/Fcitx5-Enhancer-NeoForge.git
cd Fcitx5-Enhancer-NeoForge
./gradlew buildAll --no-daemon
```

All compiled mod JARs will be collected in `build/libs/`.

To build a single Minecraft version (for example `26.3` or `1.21.1`):

```shell
./gradlew :26.3:build --no-daemon
```

### Compiling the Native Libraries (Optional)

Prebuilt Linux `x86_64` native libraries (`libfcitx5_detector.so` and `libwayland_support.so`) are bundled inside the mod JARs. If you are on a different architecture (e.g. `aarch64`) or an incompatible glibc environment, compile them manually and place the resulting `.so` files into `.minecraft/.fcitx5-enhancer/`:

#### Base X11 Detector (`libfcitx5_detector.so`)

Requirements: JDK (with JNI headers), CMake 3.10+, C++17 compiler, `libX11` development headers.

```shell
cd common/src/native/base
mkdir build && cd build
cmake ..
make
```

#### Wayland Support (`libwayland_support.so`, for MC `1.20.1`–`1.21.11`)

Requirements: JDK (with JNI headers), CMake 3.14+, C++17 compiler, `pkg-config`, `wayland-client`, `wayland-scanner`, `wayland-protocols`.

```shell
cd common/src/native/wayland
mkdir build && cd build
cmake ..
make
```

## License

This project is licensed under the [MIT License](LICENSE), preserving the original MIT license from [NLR-DevTeam/Fcitx5-Enhancer](https://github.com/NLR-DevTeam/Fcitx5-Enhancer).
