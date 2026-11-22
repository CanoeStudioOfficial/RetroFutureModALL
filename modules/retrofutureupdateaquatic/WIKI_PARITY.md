# Update Aquatic 1.13 parity audit

This module is a Forge 1.12.2 backport of the Java Edition 1.13 Update
Aquatic feature set found in the supplied Farmer's Future Delight sources.
The audit was performed before the migration against the official Minecraft
Wiki pages below (retrieved through the Wiki API on 2026-11-21):

- https://minecraft.wiki/w/Java_Edition_1.13
- https://minecraft.wiki/w/Update_Aquatic
- https://minecraft.wiki/w/Swimming
- https://minecraft.wiki/w/Waterlogging
- https://minecraft.wiki/w/Bubble_Column
- https://minecraft.wiki/w/Conduit
- https://minecraft.wiki/w/Coral
- https://minecraft.wiki/w/Sea_Pickle
- https://minecraft.wiki/w/Shipwreck
- https://minecraft.wiki/w/Buried_Treasure

## Migration checklist

| 1.13 feature | Required behavior | 1.12.2 implementation |
| --- | --- | --- |
| Waterlogging | A plant or partial block occupies the same cell as a water source; breaking it restores water | `RetroWaterlogging`, `FluidloggedSupport`, and the aquatic block classes |
| Kelp and seagrass | Water-only placement, vertical growth, tall seagrass and dried kelp smelting | `BlockKelp`, `BlockSeagrass`, `AquaticWorldGenerator`, furnace recipes |
| Coral | Five live variants, dead variants, silk-touch drops, and death when no adjacent water remains | `ModBlocks.CoralSet`, `BlockCoralBlock`, `BlockCoralPlant`, `BlockCoralFan` |
| Sea pickles | One to four pickles per cell, underwater light, and bone-meal spreading on living coral | `BlockSeaPickle` and `AquaticBonemeal` |
| Bubble columns | Soul sand creates upward columns, magma creates downward columns, columns propagate through water, and entities/boats are moved | `BlockBubbleColumn` and `BubbleColumnEvents` |
| Conduit | Heart of the Sea plus eight nautilus shells, prismarine frame activation, range scaling and conduit power | `BlockConduit`, `TileEntityConduit`, `AquaticEntityEvents` |
| Fish and buckets | Cod, salmon, pufferfish and tropical fish, including bucket capture/release | `EntityAquaticFish`, `ItemFishBucket`, and fish renderers |
| Turtles | Breeding, home beaches, egg cracking, scute drops and turtle helmet | `EntityTurtle`, `BlockTurtleEgg`, `ItemTurtleHelmet` |
| Drowned | Ocean/river spawning, zombie conversion after 30 seconds submerged, trident attacks and nautilus drops | `EntityDrowned`, `AquaticEntityEvents`, `ModAquaticSpawns` |
| Dolphins | Neutral aquatic mob, Dolphin's Grace, and structure location memory | `EntityDolphin`, `AquaticStructureData`, and `ModPotions` |
| Phantoms | Insomnia tracking, sky spawning, circling/swooping AI and phantom membranes | `AquaticPlayerEvents`, `EntityPhantom`, and phantom AI classes |
| Trident | Melee/throwing, loyalty return, impaling, channeling lightning and riptide launch | `ItemTrident`, `EntityThrownTrident`, and `ModEnchantments` |
| Turtle shell and phantom membrane | Turtle shell breathing reserve and Elytra repair with phantom membrane | `ItemTurtleHelmet` and the anvil event in `AquaticPlayerEvents` |
| Ocean generation | Warm/cold/frozen seafloor decoration, coral reefs, kelp, icebergs and blue ice | `AquaticWorldGenerator` and `AquaticFrozenOceanGenerator` |
| Exploration | Shipwrecks, ocean ruins, buried treasure and treasure maps | `AquaticStructureGenerator`, loot tables and structure templates |
| Wood and carved pumpkins | Axe stripping for all six wood types and shears converting pumpkins | `ModBlocks` and `AquaticInteractionEvents` |
| Fishing and loot | Open-water treasure gating, nautilus shell treasure and water lily junk loot | `AquaticFishing` |
| Swimming | Sprint swimming, one-block hitbox, look-direction steering and sneaking descent | Forge Coremod transformer and `RetroPlayerMovement` |

## 1.12.2 adaptation notes

Forge 1.12.2 has no block-state fluid layer, no vanilla swimming pose, no
bubble-column block, and no 1.13 player travel method. The shared core's
waterlogged state and optional Fluidlogged API bridge provide the missing
fluid layer. Bubble columns are represented by a non-colliding water-material
block and are refreshed from block events so vanilla water updates do not
need to be overwritten.

The swimming and player travel changes alter vanilla method control flow, so
they are injected by the Forge Coremod shipped in `retrofuturemccore` and
exposed through `RetroPlayerMovement`. The aquatic module only enables that
API and supplies its Dolphin's Grace potion. No Minecraft source or compiled
vanilla class is edited in either project. The transformer accepts both
deobfuscated and SRG/obfuscated method names for development and production
launch environments.

## Verification

The Java sources and packaged jars build with:

```text
gradlew.bat :retrofutureupdateaquatic:compileJava
gradlew.bat :retrofuturemccore:build :retrofutureupdateaquatic:build
```

The feature-level checks are listed in the table above; the runtime smoke
checks should cover a soul-sand/magma bubble column, bone-meal growth in a
warm ocean, sprint swimming through a one-block gap, conduit activation, and
the existing structure/entity paths.

### Completed 1.12.2 smoke checks (2026-11-22)

- `:retrofuturemccore:build` and `:retrofutureupdateaquatic:build`: passed.
- `buildAllMods`: passed, including every module that consumes the shared
  Core API.
- Forge `runClient`: reached the Minecraft 1.12.2 title screen with seven mods
  loaded; `RetroCorePlugin` reported `RetroPlayerTransformer` as active.
- A second client launch reached the title screen and loaded the aquatic
  texture and sound atlases without bubble-column model errors. The bubble
  column state now carries a fixed source-water level for the 1.12 liquid
  movement code and has model variants for all loader-visible levels.
- An integrated single-player world started and ran through the initial chunk
  preparation without the former bubble-column `BlockLiquid.getDepth` crash.
- Natural fish spawning was exercised during the world run. A constructor
  ordering NPE in `EntityAquaticFish` was fixed; the final build contains the
  null-safe attribute initialization and applies each fish type's health after
  its type is assigned.

The development launcher also prints the standard Forge warnings about an
unsigned dev coremod, Maven's library-folder layout, Realms authentication,
and the available Forge patch update. None of these warnings stopped mod
loading. A full interactive feature script for swimming, conduit activation,
and structure generation remains dependent on manual in-world input; the
loader, resource, entity-spawn, and server-tick paths were covered here.
