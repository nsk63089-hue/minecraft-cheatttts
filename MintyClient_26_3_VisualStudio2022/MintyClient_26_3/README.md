# MintyClient 26.3

A Fabric client-mod starter for Minecraft Java Edition 26.3.

## Included

- Fabric client entrypoint
- ClickGUI opened with J by default
- Keybind registered in Options > Controls
- Basic module-toggle state
- Settings file stored in `.minecraft/config/mintyclient.properties`
- Gradle bootstrap script for Windows

## Important scope

This starter currently provides the ClickGUI, keybind, module-toggle framework, and settings persistence. The Entity Visuals and Diamond Visuals buttons are framework placeholders: they do not yet draw entities or ore outlines. There is no automated aiming, process-memory reader, server bypass, or public-server ore reveal.

The next development step is to implement permitted visual features for single-player or a server where the operator has explicitly authorized them.

## Version pins

- Minecraft Java: 26.3
- Java: 25
- Fabric Loader: 0.20.1
- Fabric API: 0.167.0+26.3
- Fabric Loom: 1.19-SNAPSHOT
- Gradle wrapper: 9.8.2

These pins follow the Fabric 26.3 example project available when this starter was prepared.

## Build on Windows

1. Install JDK 25 x64.
2. Extract this folder somewhere short, for example `C:\MinecraftMods\MintyClient`.
3. Open Visual Studio 2022.
4. Choose File > Open > Folder.
5. Select the `MintyClient_26_3` folder.
6. Open View > Terminal. If Terminal is not visible, use Tools > Command Line > Developer PowerShell.
7. In the terminal, confirm Java:

   ```powershell
   java -version
   ```

   It must report version 25.

8. Run the bootstrap script:

   ```powershell
   powershell -ExecutionPolicy Bypass -File .\setup-gradle.ps1
   ```

   The script downloads Gradle 9.8.2, generates `gradlew.bat`, then builds the project.

9. The compiled mod will be in `build\libs`. Use the JAR with the shortest filename, not the `-sources` JAR.

## Run a development client

After the wrapper has been generated:

```powershell
.\gradlew.bat runClient
```

A separate development Minecraft instance will launch.

## Install the built mod

1. Install Fabric Loader 0.20.1 for Minecraft 26.3 using the official Fabric installer.
2. Download the matching Fabric API 0.167.0+26.3 jar.
3. Put Fabric API and the MintyClient jar into the same `.minecraft\mods` folder.
4. Launch the Fabric 26.3 profile.

## Open the GUI

Press J in a world. You can change the key in Options > Controls > Key Binds > MintyClient.

## Visual Studio 2022 note

Visual Studio 2022 is being used as a folder editor and terminal host. It does not provide the same Java/Gradle project integration as IntelliJ IDEA. Gradle is the build system and the terminal commands above are the authoritative build/run path.
