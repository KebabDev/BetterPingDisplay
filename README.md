# BetterPingDisplay

<img align="right" width="128" src="src/main/resources/assets/betterpingdisplay/icon.png" alt="BetterPingDisplay icon">

Client-side Fabric mod that appends each player's current ping to their name in the tab list and above their head. Ping is green below 80 ms, yellow from 80–150 ms, and red above 150 ms. The separator stays white.

## Build

Requires JDK 25 and Gradle 9.7.1 or newer. The project targets Minecraft Java Edition 26.3 and Fabric Loader 0.20.1. It does not depend on Fabric API.

From this directory, run:

```sh
gradle build
```

The jar is written to `build/libs/`.
