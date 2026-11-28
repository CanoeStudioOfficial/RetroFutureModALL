# RetroFutureCore

`retrofuturecore` is the sole CoreMod module. It owns the CoreMod manifest and
the shared runtime, APIs, registrations, world generation, client hooks, and
ASM transformations used by the RetroFuture content. It must not depend on a
topic module.

The complete RetroFutureCore source project was initially migrated into this
module. Minecraft 1.13 Update Aquatic content has since been split into the
`retrofutureupdateaquatic` theme module; Core retains all CoreMod ASM
implementations, bootstrap tweakers, shared fluid infrastructure, and narrow
lookup bridges.

## Included runtime

- CoreMod entry: `com.canoestudio.retrofuturecore.core.RFCLoadingPlugin`
- Bootstrap: `RFCEarlyTweaker`, `RFCLateTweaker`, and the CleanMix/Alfheim
  compatibility path
- ASM: height, soul fire, rabbit jump, creative inventory, menu, function and
  command permissions, vanilla advancements, tree generation, nuclear height,
  Nether update, age lock, horse and ocelot sound, and related delegated
  transformers
- Shared APIs, gameplay systems, registries, commands, networking, biome/world
  generation infrastructure, fluid logging, client hooks, and data resources
- Optional integration dependencies: CraftTweaker and JEI (compile-only)

The current Core tree contains 741 Java source files and 5,588 resource files.

## Source record

- Source project: Farmer's Future Delight 1.6.0
- Source Minecraft target: 1.12.2
- Author: xy177 (from source `mcmod.info`)
- Source directory: `源码/Farmers-Future-Delight-main`
- Upstream URL: not supplied by the source build or metadata
- Migration date: 2026-11-23
- Migrated files: all `api`, `bootstrap`, `client`, `compat`, `core`, and
  `proxy` sources plus shared `common` systems and resources
- Original CoreMod entry: `xy177.farmersfuturedelight.core.FFDLoadingPlugin`
- Original tweakers: `xy177.farmersfuturedelight.bootstrap.FFDEarlyTweaker`,
  `xy177.farmersfuturedelight.bootstrap.FFDLateTweaker`

## Build

```powershell
.\gradlew.bat :retrofuturecore:build
```

The reobfuscated module jar is written to `modules/retrofuturecore/build/libs`.
