# MineVisuals — Minecraft 1.21.4 / Fabric

This is a starter client-side mod project. It is not a prebuilt JAR.

## Build without installing Java locally

The included GitHub Actions workflow builds the mod on GitHub's runner using Java 21.

1. Create a GitHub repository and upload all files from this folder.
2. Open the repository's **Actions** tab.
3. Select **Build MineVisuals** and click **Run workflow** (or wait for the first push build).
4. Open the completed workflow run and download the **MineVisuals-1.21.4-Fabric** artifact.
5. Extract the downloaded artifact ZIP. Put the `.jar` in your Minecraft instance's `mods` folder.

Requires Fabric Loader and Fabric API for Minecraft 1.21.4.

## In-game

Press **Right Shift** to open the menu. This is an early GUI prototype: tabs are present, while ESP/Tracers/Chams and functional HUD modules are not implemented yet.
