# Skin3D but not cubic — Fabric 26.3 port

Community compatibility port based on the original CC0-1.0 source by LiukRast.

Target: Minecraft 26.3, Fabric Loader 0.20.1+, Fabric API 0.169.0+26.3, Java 25.

The port migrates the player model and skull model to the 26.3 mesh/layer API and updates the skin alpha hook. The optional bundled blinking resource pack is not included in this first build revision.

Build locally with Java 25 and Gradle 9.8.2:

```sh
gradle build
```

GitHub Actions builds the JAR on every push and publishes it as the workflow artifact.

Original project: https://github.com/LIUKRAST/Skins3D-Fabric
