# Deep Freeze Info

A small [Jade](https://modrinth.com/mod/jade) add-on for Minecraft 26.4 (Deep Freeze). Look at a block and Jade's info box shows:

- **Brittle ice:** how many times it has cracked (0 to 3), and a warning when the next crack breaks it.
- **Icicles:** how long the icicle is, the block light at its base, and a warning when it is about to melt. A hanging icicle whose base melts falls down.
- **Jukebox playlists:** with a chest on top of a jukebox, how many discs are in the playlist and which one plays next. Jade's own line still shows the disc playing now.

Each line can be turned off in Jade's settings, under Plugins.

Install Jade on the client. For the jukebox playlist line, the server also needs Jade and this mod.

## Build

Each loader is its own Gradle build. Both read the shared code in `common/`.

```
cd fabric && ./gradlew build      # fabric/build/libs/deepfreezeinfo-<version>-fabric.jar
cd neoforge && ./gradlew build    # neoforge/build/libs/deepfreezeinfo-<version>-neoforge.jar
```

Needs JDK 25. Targets Minecraft 26.4 and 26.4.1, Fabric Loader 0.20+, NeoForge 26.4 and Jade 26.4.1+.

## License

MIT

## Releasing

Publishing a GitHub release runs `.github/workflows/publish.yml`. It builds both jars and uploads them to Modrinth and CurseForge, using the changelog in `CHANGELOG.md`. One-time setup in the repo's Settings → Secrets and variables → Actions:

- Secrets: `MODRINTH_TOKEN`, `CURSEFORGE_TOKEN`
- Variables: `MODRINTH_ID` (the project's ID or slug) and `CURSEFORGE_ID` (the number on the project page)

Before a release, bump `version` in both `build.gradle` files and add a section to `CHANGELOG.md`.
