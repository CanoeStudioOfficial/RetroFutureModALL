# RetroFuture+ Update Aquatic

Theme: Minecraft 1.13 Update Aquatic.

Status: initial 1.13 code and resource migration complete.

This module owns the 1.13 Update Aquatic content: ocean biomes and placement,
coral/kelp/seagrass/sea-pickle blocks, blue ice and prismarine decor, conduit,
bubble columns, fish and bucket items, tridents, turtles, drowned, ocean
structures, client rendering, sounds, recipes, loot, and resources.

The migrated tree contains 100 Java source files and 768 resource files. All
registrations and translation keys use the `retrofutureupdateaquatic`
namespace. The module registers:

- seven modern ocean biomes and their BiomeDictionary types
- blocks, items, entities, potions, conduit tile entity, and creative tab
- entity renderers, special models, particles, and trident item rendering
- coral reefs, kelp, seagrass, sea pickles, icebergs, ocean ruins, shipwrecks,
  and buried treasure
- drowned conversion, turtle behavior, underwater bonemeal, fish dispensers,
  and old-ID remapping

`retrofuturecore` remains the owner of the CoreMod entry point, bootstrap
tweakers, ASM transformers, shared fluid storage/network code, configuration,
and neutral APIs. This module depends on core and must never be a core
dependency.

Shared hooks that must run before theme registration use narrow core bridges:
fluid-logging state, packets, item/block/entity lookup by registry ID,
underwater bonemeal, particles, and root-height hooks. The ASM transformers
remain in `retrofuturecore`.
