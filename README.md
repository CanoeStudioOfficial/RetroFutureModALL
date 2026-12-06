# RetroFuture

Multi-module RetroFuturaGradle workspace for Minecraft 1.12.2 Forge mods.

## Discovered Modules

The workspace contains `retrofuturecore` and all 17 planned theme modules:

- 1.13-1.21: `retrofutureupdateaquatic`, `retrofuturevillageandpillage`,
  `retrofuturebuzzybees`, `retrofuturenetherupdate`, `retrofuturelushcave`,
  `retrofuturethewildupdate`, `retrofuturetrailsandtales`,
  `retrofuturetrickytrials`
- 1.21.2-1.21.11: `retrofuturebundlesofbravery`,
  `retrofuturethegardenawakens`, `retrofuturespringtolife`,
  `retrofuturechasetheskies`, `retrofuturethecopperage`,
  `retrofuturemountsofmayhem`
- 26.1-26.3: `retrofuturetinytakeover`, `retrofuturechaoscubed`,
  `retrofuturewildernessbound`

`retrofutureupdateaquatic` owns the 1.13 Update Aquatic content, and
`retrofuturelushcave` now owns the combined 1.17/1.18 Caves & Cliffs content,
resources, and registration. The remaining theme projects are scaffolds with
metadata and documentation. `retrofuturemccore` is retired and must not be
restored. See
[`docs/FARMERS_MIGRATION.md`](docs/FARMERS_MIGRATION.md) for source audit and
migration status.

Theme modules are independently installable with Core. Core only registers
content in its own namespace; a missing theme never has its blocks, items,
entities, sounds, client resources, or theme-specific event subscribers
activated as a fallback. Cross-theme integrations use the public availability
bridges and become active only when both participating themes are installed.

## Build

Build every mod:

```powershell
.\gradlew.bat build
```

Build one all-in-one distribution jar (Binnie-style aggregation):

```powershell
.\gradlew.bat all
# Equivalent explicit task:
.\gradlew.bat buildAllInOne
```

The all-in-one artifact is written to `build/libs/retrofuture-all-<version>.jar`.
It contains all currently discovered modules in one installable file while
preserving each module's original Forge Mod ID, entry point, metadata, mixins,
and resource namespace. The normal module jars are still generated under each
module's `build/libs` directory.

The `all` project is only an aggregator. It has no mod source of its own; its
`jar` task depends on the individual modules' `reobfJar` tasks and copies their
compiled classes and resources into one final archive, just like the reference
Binnie project.

Build one module:

```powershell
.\gradlew.bat :retrofuturecore:build
```

List discovered modules:

```powershell
.\gradlew.bat listMods
```

Artifacts are written under each module's `build/libs` directory.

## Add Another Mod

Create a new folder under `modules/<modid>` with this shape:

```text
modules/<modid>/
  gradle.properties
  tags.properties
  CHANGELOG.md
  README.md
  src/main/java/...
  src/main/resources/...
```

`settings.gradle` automatically includes any folder under `modules` that contains `gradle.properties`.

Common build behavior lives in `gradle/scripts/mod-build.gradle`. Module-specific dependencies or task tweaks can go in `modules/<modid>/extra.gradle`.
