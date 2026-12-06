# RetroFuture+ Trails & Tales 代码注释

- 模块：`retrofuturetrailsandtales`
- modid：`retrofuturetrailsandtales`
- 版本：`1.2.0`
- CoreMod 插件：`com.canoestudio.retrofuturetrailsandtales.asm.RetroFutureTrailsAndTalesPlugin`
- Java 文件：248，有类级注释：232，注释字符：146165
- 加载依赖：`required-after:retrofuturecore@[1.7.0,);before:quark`
- 资源：assets 文件 1356，data 文件 0，内置包目录 retrofuturetrailsandtales_packs

## 模块主类

`src/main/java/com/canoestudio/retrofuturetrailsandtales/RetroFutureTrailsAndTales.java`

> RetroFuture+ Trails & Tales: Minecraft 1.20's Trails & Tales (with 1.20.5's armadillo and wolf armor) for
> 1.12.2.
>
> <h2>Layout</h2>
> One package per stream of content (see {@code docs/PLAN.md}): each registers its own blocks, items,
> entities and sounds from its own {@code @Mod.EventBusSubscriber} class, behind its own config
> category's {@code enabled} switch. {@code common} holds what several streams share. This class only
> calls each stream's lifecycle hooks, one line per stream.
>
> <h2>Behavior source</h2>
> Current Java Edition as minecraft.wiki describes it, with 1.14.4's decompiled code for the numbers the
> wiki leaves out. Where today's game differs from 1.20, today's wins.

## 内容流

| 类 | 路径 | 首行注释 |
| --- | --- | --- |
| `ArchaeologyContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ArchaeologyContent.java` | Stream A: the brush, suspicious sand and gravel, the twenty pottery sherds, the decorated pot, the six |
| `ArmadilloContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloContent.java` | Stream Ar: the armadillo and the armadillo scute. |
| `BambooWoodContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/BambooWoodContent.java` | Stream B: 1.20's bamboo wood set. The bamboo plant itself is Village & Pillage's (1.14). |
| `CherryGroveContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/CherryGroveContent.java` | Stream G: the cherry grove biome ({@code retrofuturetrailsandtales:cherry_grove}). Config {@code cherryGrove}; no |
| `BoatContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/boat/BoatContent.java` | Stream Bo: cherry boats, bamboo rafts, and their chest forms. |
| `BookshelfContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/bookshelf/BookshelfContent.java` | Stream K: the chiseled bookshelf and the advancement <i>The Power of Books</i>. |
| `CamelContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelContent.java` | Stream Ca: camels. |
| `CherryContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/CherryContent.java` | Stream C: the cherry wood set, cherry leaves and saplings, and pink petals. |
| `Content` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/common/Content.java` | The one way every stream names and registers its blocks and items. |
| `HangingSignContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/HangingSignContent.java` | Stream H: hanging signs for every wood in the game, and the chain they hang from when no mod adds one. |
| `HeadsContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/HeadsContent.java` | Stream Hd: the piglin head and mob heads on note blocks. |
| `SensorContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/SensorContent.java` | Stream Sc: the calibrated sculk sensor, this mod's copy of the sculk sensor when Wild Update Backport (its |
| `SignsContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignsContent.java` | Stream Sg: 1.20's sign changes, on every sign whose tile is a {@code TileEntitySign}. |
| `SmithingContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingContent.java` | Stream Sm: 1.20's smithing templates and armor trims. |
| `SnifferContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferContent.java` | Stream N: the sniffer, the sniffer egg, torchflowers and pitcher plants. |
| `StructuresContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/StructuresContent.java` | Stream St: everywhere 1.20 puts suspicious sand and gravel. |
| `WolfContent` | `src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfContent.java` | Stream W: wolves (1.20.5's wolf armor, wolf variants and tamed-wolf changes). |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofuturetrailsandtales` | 3 |
| `com.canoestudio.retrofuturetrailsandtales.archaeology` | 11 |
| `com.canoestudio.retrofuturetrailsandtales.archaeology.client` | 5 |
| `com.canoestudio.retrofuturetrailsandtales.armadillo` | 7 |
| `com.canoestudio.retrofuturetrailsandtales.armadillo.client` | 6 |
| `com.canoestudio.retrofuturetrailsandtales.asm` | 27 |
| `com.canoestudio.retrofuturetrailsandtales.bamboo` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.bamboo.plant` | 5 |
| `com.canoestudio.retrofuturetrailsandtales.biome` | 4 |
| `com.canoestudio.retrofuturetrailsandtales.boat` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.bookshelf` | 3 |
| `com.canoestudio.retrofuturetrailsandtales.camel` | 7 |
| `com.canoestudio.retrofuturetrailsandtales.camel.client` | 6 |
| `com.canoestudio.retrofuturetrailsandtales.cherry` | 6 |
| `com.canoestudio.retrofuturetrailsandtales.cherry.client` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.client` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.common` | 4 |
| `com.canoestudio.retrofuturetrailsandtales.common.wood` | 2 |
| `com.canoestudio.retrofuturetrailsandtales.effectparticles` | 2 |
| `com.canoestudio.retrofuturetrailsandtales.effectparticles.client` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.hangingsign` | 6 |
| `com.canoestudio.retrofuturetrailsandtales.hangingsign.client` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.heads` | 5 |
| `com.canoestudio.retrofuturetrailsandtales.heads.client` | 4 |
| `com.canoestudio.retrofuturetrailsandtales.lookfeel` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.lookfeel.client` | 3 |
| `com.canoestudio.retrofuturetrailsandtales.mechanics` | 9 |
| `com.canoestudio.retrofuturetrailsandtales.mechanics.client` | 3 |
| `com.canoestudio.retrofuturetrailsandtales.migrate` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.misc` | 2 |
| `com.canoestudio.retrofuturetrailsandtales.music` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.music.client` | 2 |
| `com.canoestudio.retrofuturetrailsandtales.network` | 1 |
| `com.canoestudio.retrofuturetrailsandtales.presentation1205` | 4 |
| `com.canoestudio.retrofuturetrailsandtales.presentation1205.client` | 10 |
| `com.canoestudio.retrofuturetrailsandtales.sculk` | 6 |
| `com.canoestudio.retrofuturetrailsandtales.sign` | 6 |
| `com.canoestudio.retrofuturetrailsandtales.sign.client` | 7 |
| `com.canoestudio.retrofuturetrailsandtales.smithing` | 10 |
| `com.canoestudio.retrofuturetrailsandtales.smithing.client` | 2 |
| `com.canoestudio.retrofuturetrailsandtales.smithing.copy` | 10 |
| `com.canoestudio.retrofuturetrailsandtales.smithing.copy.noise` | 4 |
| `com.canoestudio.retrofuturetrailsandtales.sniffer` | 16 |
| `com.canoestudio.retrofuturetrailsandtales.sniffer.client` | 5 |
| `com.canoestudio.retrofuturetrailsandtales.structure` | 13 |
| `com.canoestudio.retrofuturetrailsandtales.wolf` | 9 |
| `com.canoestudio.retrofuturetrailsandtales.wolf.client` | 4 |

## com.canoestudio.retrofuturetrailsandtales

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/ModConfig.java`

> Configuration: one category per stream, each with an {@code enabled} switch.
>
> <h2>Rules for streams</h2>
> <ul>
>   <li>A stream edits only inside its own category class.</li>
>   <li>Category classes extend {@code Object} directly. Forge 1.12 crashes at startup ("Unknown type")
>       on a category class that extends another one.</li>
>   <li>{@code enabled} is read once, during registration, and needs a restart: switching a stream off
>       means its blocks and items are never registered, so a world that has them loses them.</li>
>   <li>A changed default never reaches an installed game (Forge keeps the value in the file), so a
>       default that must change gets a new key.</li>
> </ul>

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/PatchCheck.java`

> The release-jar check behind {@code tools/release/boot-server.sh}: with
> {@code -Dretrofuturetrailsandtales.loadPatched=true} it loads and initializes every class this mod's coremod patches
> (P1 to P25, {@code docs/PATCHES.md}), once the server has started, so the JVM verifies each one, and logs
> {@code PATCHCHECK ok <n>} or one {@code PATCHCHECK FAIL} line per class.
>
> <p>Why: Mojang's classes that Forge does not patch keep ProGuard's stack-map frames, which mark a local TOP once
> vanilla stops reading it. A patch that loads such a local is a VerifyError only in the real game, and only once the
> class loads: the dev runs recompile Minecraft with javac and never show it, and some targets (a block, an AI) may
> never load during a short boot. Without the property this does nothing. The check itself is
> Backport Core's.
>
> <p>A patch added to {@code RetroFutureTrailsAndTalesPlugin.TRANSFORMERS} adds its target classes here.

## com.canoestudio.retrofuturetrailsandtales.archaeology

### `ArchaeologyContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ArchaeologyContent.java`

> Stream A: the brush, suspicious sand and gravel, the twenty pottery sherds, the decorated pot, the six
> archaeology loot tables and the advancements <i>Respecting the Remnants</i> and <i>Careful
> Restoration</i>.
>
> <h2>For structures</h2>
> The suspicious blocks are {@code retrofuturetrailsandtales:suspicious_sand} and {@code suspicious_gravel};
> a structure places one and writes {@code LootTable} (one of {@link ArchaeologyLoot#TABLES}, or any table)
> and {@code LootTableSeed} into its tile entity's NBT, by name, with no link to this class.

### `ArchaeologyLoot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ArchaeologyLoot.java`

> The six archaeology loot tables, as 1.20.6 has them, under this mod's id:
> {@code retrofuturetrailsandtales:archaeology/<desert_pyramid|desert_well|ocean_ruin_cold|ocean_ruin_warm|
> trail_ruins_common|trail_ruins_rare>}.
>
> <p>The JSON files (from {@code tools/archaeology/generate.py}) hold every entry 1.12.2 always has. The
> entries for items another stream or family mod owns are added here when the table loads, each only when
> its item exists, with 1.20.6's weight; without it that entry is simply not in the table:
> <ul>
>   <li>desert well: suspicious stew (Village &amp; Pillage), one of six effects as 1.20.6's
>       {@code set_stew_effect};</li>
>   <li>warm ocean ruins: sniffer egg (stream N);</li>
>   <li>common trail ruins: blue and white dye (Village &amp; Pillage's, else 1.12.2's lapis lazuli and bone
>       meal, which are its blue and white dye), red, green, purple and brown candles (Caves &amp; Cliffs),
>       spruce and oak hanging signs (stream H);</li>
>   <li>rare trail ruins: the wayfinder, raiser, shaper and host trim templates (stream Sm) and the music
>       disc Relic (stream St).</li>
> </ul>

### `ArchaeologyNetwork`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ArchaeologyNetwork.java`

> Stream A's two packets (ids 40 and 41): the effects 1.12.2 has no level event or particle for.
>
> <ul>
>   <li>40, {@link BrushCompleted}: vanilla's level event 3008, the brush-completed sound of a suspicious
>       block and its break particles, for everyone within 64 blocks.</li>
>   <li>41, {@link DustPlume}: the seven {@code dust_plume} particles above a pot that takes an item.</li>
> </ul>
> Handlers run on the client thread through {@code archaeology.client.ArchaeologyClient}, named only inside
> method bodies, so a dedicated server never loads it.

### `BlockDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/BlockDecoratedPot.java`

> The decorated pot: 1.20.4's {@code DecoratedPotBlock}.
>
> <ul>
>   <li>Placed facing the way the player faces; drawn only by its tile entity renderer.</li>
>   <li>Used with an item: an empty pot takes one, a pot holding that item takes one more up to a stack
>       (it wobbles, fills with a rising pitch and puffs dust); anything else, or an empty hand, makes it
>       wobble the other way with the fail sound. Creative players keep their item.</li>
>   <li>Broken with a sword, axe, pickaxe, shovel, hoe or trident (and no Silk Touch) it cracks and drops
>       its four sherds and bricks with the shatter sound; otherwise it drops itself with its faces. A
>       projectile shatters it too. A piston breaks it (drops itself). Whatever it holds spills out.</li>
>   <li>A comparator reads how full it is.</li>
>   <li>{@link Waterloggable}, as 1.20's (with Fluidlogged API; dry without it); broken or shattered, it leaves
>       its water.</li>
> </ul>

### `BlockSuspicious`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/BlockSuspicious.java`

> Suspicious sand and suspicious gravel: 1.20's {@code BrushableBlock}.
>
> <ul>
>   <li>{@code dusted} 0-3, in metadata; the brushing itself is in {@link TileSuspicious}.</li>
>   <li>Every placement and neighbor change schedules a tick 2 ticks later, except while a chunk populates
>       ({@link Population}): 1.20's world generation places blocks with neither, so one a structure puts over air
>       stays until the world runs and a neighbor changes. The tick lets the tile entity
>       wind its brushing back ({@link TileSuspicious#checkReset}) and, with nothing solid below, the block
>       falls like sand. A falling suspicious block never becomes a block again: where it lands it breaks
>       with the block-break particles and sound, and drops nothing (vanilla's falling block with its drop
>       disabled). 1.12.2's falling entity places the block first, so {@link #onEndFalling} removes it at
>       once.</li>
>   <li>Mined, pushed by a piston or blown up, it drops nothing (1.20's loot table for it is empty).</li>
> </ul>

### `ItemBrush`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ItemBrush.java`

> The brush: 1.20's {@code BrushItem}, 64 durability.
>
> <p>Using it on a block starts a 200-tick use. While the player keeps looking at a block (an entity in the
> way, or nothing, stops it), every 10th tick (the 5th, 15th, ...) is a stroke: dust particles off the
> face, the block's brushing sound, and on a suspicious block one brush of its tile entity, which costs one
> durability when it finishes the block. Holding the button starts the next use when one runs out.

### `ItemDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ItemDecoratedPot.java`

> The decorated pot's item: its faces are under {@code BlockEntityTag.sherds}. The tooltip lists them as
> 1.20 does (front, left, right, back), after a blank line, unless all four are bricks.

### `Population`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/Population.java`

> Which chunks of a world are being populated right now, so a suspicious block placed or disturbed then gets no
> tick ({@link BlockSuspicious}).
>
> <p>1.20 places the blocks of structures and features into a {@code WorldGenRegion}: no {@code onPlace}, no neighbor
> or shape updates, so a suspicious block over air or water stays until the world itself runs and a neighbor changes.
> 1.12.2 populates straight into the world: {@code onBlockAdded} runs for every block set, and a later structure or
> feature setting a block next to it with a notifying flag calls {@code neighborChanged}. Both would schedule the fall.
>
> <p>A chunk's population is 1.12.2's {@code Chunk.populate}: the generator's {@code populate} (from Forge's
> {@link PopulateChunkEvent.Pre}, which vanilla's and the family's generators fire first) and then every
> {@link IWorldGenerator} (this mod's first and last ones, by weight). Only the server thread populates; the set is
> emptied at the start of every server tick, so a generator that throws cannot leave a chunk marked.

### `RecipeDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/RecipeDecoratedPot.java`

> 1.20's {@code crafting_decorated_pot}: four bricks or sherds in a diamond on a 3x3 grid make a pot with
> those faces - the top one is the back, then left, right, and the bottom one the front.
>
> <p>A sherd is any item in the {@code potterySherd} ore name (this mod's twenty, and any other mod's), so
> a later update's sherds go onto pots without code here.

### `TileDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/TileDecoratedPot.java`

> A decorated pot's four faces and its one stack: 1.20.4's {@code DecoratedPotBlockEntity}.
>
> <h2>NBT (1.20.4's names)</h2>
> {@code sherds}: four item ids, back, left, right, front ({@code minecraft:brick} for a plain face), left
> out when all four are bricks; {@code item}: the stack inside; {@code LootTable}/{@code LootTableSeed}
> for a pot a structure fills (rolled when it is first opened or emptied, as a chest's).
> The item form keeps the faces under {@code BlockEntityTag}, which 1.12.2 copies into the tile entity on
> placement.
>
> <h2>Hoppers</h2>
> One slot: an empty pot takes any stack, a filled one only more of the same item, up to its stack size.

### `TileSuspicious`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/TileSuspicious.java`

> The buried item of a suspicious block and how far it has been brushed: 1.20's {@code BrushableBlockEntity}.
>
> <h2>Brushing (vanilla's numbers)</h2>
> A brush brushes every 10 ticks while it is held on the block. Each brush pushes the reset back to 40
> ticks away; one counts only after a 10-tick cooldown. The first brush rolls the loot table (so the
> item is decided by whoever brushes first, with their luck). 10 brushes finish it: the item drops on the
> brushed face and the block turns into sand or gravel. The {@code dusted} state is 1 from one brush, 2
> from three, 3 from six. Left alone, it loses 2 brushes every 4 ticks once the 40 ticks are up.
>
> <h2>NBT (1.20's names, for structures and other mods)</h2>
> {@code LootTable} (string) and {@code LootTableSeed} (long, 0 = random) until it is first brushed, then
> {@code item} (an item stack); {@code hit_direction} (the brushed face, 0-5) while brushing. A structure
> places the block and writes {@code LootTable}/{@code LootTableSeed} into its tile entity; see
> {@code docs/streams/archaeology.md}.

## com.canoestudio.retrofuturetrailsandtales.archaeology.client

### `ArchaeologyClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/client/ArchaeologyClient.java`

> Stream A's client side: the pot and suspicious-block renderers, the pot item's renderer, the brush's
> {@code brushing} model property and first-person brushing motion, and the two effect packets.

### `ParticleDustPlume`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/client/ParticleDustPlume.java`

> 1.20.3's {@code dust_plume} particle (a pot taking an item): an ash-smoke puff colored {@code #BAB1C2}
> less up to 0.2, rising 0.15 a tick with half gravity, its gravity and drag easing off each tick, on the
> generic smoke sprites 7 down to 0, growing to full size over its first thirty-second.

### `PotModel`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/client/PotModel.java`

> The decorated pot's model, 1.20's {@code DecoratedPotRenderer} layers part for part: the neck, top and
> bottom on the 32x32 base texture, and four sides on 16x16 pattern textures, each side a single
> outward face.

### `RenderDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/client/RenderDecoratedPot.java`

> Draws a placed pot turned to its facing, with 1.20.3's wobble: the positive wobble (an item went in)
> rocks it on two axes for 7 ticks, the negative one (nothing went in) twists it for 10.

### `RenderSuspicious`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/client/RenderSuspicious.java`

> 1.20's {@code BrushableBlockRenderer}: once a suspicious block is dusted, its item pokes out of the
> brushed face, further out at each stage, lit by the light in front of that face.

## com.canoestudio.retrofuturetrailsandtales.armadillo

### `AnimationClock`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/AnimationClock.java`

> 1.20's {@code AnimationState}: when an animation started, in entity ticks, or stopped.
>
> <p>Its time is the milliseconds since the start at 20 ticks a second, as current Java reads it from the
> tick count (1.20.6 sums the same time frame by frame).

### `ArmadilloAdvancements`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloAdvancements.java`

> The armadillo's advancements.
>
> <ul>
>   <li><i>Isn't It Scute?</i> ({@code adventure/brush_armadillo}) is this mod's own file under the adventure
>       tab. 1.12.2 has no trigger for using an item on a mob, so it is granted when a player brushes a scute
>       off an armadillo.</li>
>   <li>1.20.5 added the armadillo to <i>Two by Two</i> ({@code bred_all_animals}: one more criterion and
>       requirement, {@code minecraft:armadillo}). 1.12.2 cannot add to another namespace's advancement file,
>       so the loaded advancement gets the criterion by reflection whenever the server has loaded a new one
>       (start, {@code /reload}), and players' progress is reloaded so their listeners include it. Criteria
>       other mods add the same way are kept.</li>
> </ul>

### `ArmadilloBrain`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloBrain.java`

> The armadillo's brain: 1.20.5's {@code ArmadilloAi} and the vanilla behaviors and sensors it is made of,
> on 1.12.2 (current Java where they differ).
>
> <h2>How 1.20 runs it, and how this does</h2>
> Each tick, as 1.20's {@code Brain.tick}: memories with an expiry count down (the danger memory), the
> sensors whose timers ran out scan (nearest living entities, hurt-by, temptation and nearest adult every 20
> ticks, the scare detector every 5), every stopped behavior of the core activity and of the active one
> (panic while danger is remembered and the armadillo is not panicking, else idle) tries to start, in 1.20's
> priority order, and every running behavior - of any activity - ticks until it times out or its own
> condition fails. Behaviors run side by side; there is no mutex. The armadillo's own memories are fields.
>
> <p>Priorities, as 1.20 numbers them: core 0-6 (swim, panic, look at target, move to target, the two
> cooldowns, rolling out), idle 0-4 (look at a player sometimes, make love, temptation or following an
> adult, look around, stroll), panic 0 (ball up). Within one priority 1.20's order depends on a hash map;
> here it is core, then idle, then panic.
>
> <p>It is ticked from the entity's {@code updateAITasks}, after 1.12.2's navigator and ahead of its move
> and look helpers, where 1.20 runs it from {@code customServerAiStep}. 1.20 saves no armadillo memories.

### `ArmadilloContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloContent.java`

> Stream Ar: the armadillo and the armadillo scute.
>
> <ul>
>   <li>Entity {@code armadillo}, id 15 of this stream's block 15-19, with its spawn egg (1.20.5's colors).</li>
>   <li>Item {@code armadillo_scute}: shed by armadillos and brushed off them. Wolf armor (the wolves stream)
>       is made from it; that stream finds it by name ({@code Owners.ours("armadillo_scute")}).</li>
>   <li>Brushing: the brush is the archaeology stream's ({@code retrofuturetrailsandtales:brush}). This stream
>       never links against it - it recognizes the item by its registry name ({@link #isBrush}), so brushing
>       works whenever both streams are in the game, and a dispenser holding the brush brushes an armadillo in
>       front of it, as 1.20.5's does.</li>
>   <li>Spiders and cave spiders keep 6 blocks from an armadillo that is not rolled up (1.20.5's avoid goal).</li>
>   <li>Spawns in savannas and badlands ({@link ArmadilloSpawns}).</li>
> </ul>

### `ArmadilloSpawns`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloSpawns.java`

> Where armadillos spawn: 1.20.5's biome files, the one place this stream decides it.
>
> <ul>
>   <li>Savanna, savanna plateau and windswept savanna: weight 10, groups of 2-3 (with the other animals).</li>
>   <li>Badlands, wooded badlands and eroded badlands: weight 6, groups of 1-2 (the only animal there).</li>
> </ul>
>
> Biomes are matched by registry path in any namespace, under 1.12.2's names (savanna_rock is the savanna
> plateau, mutated_* the shattered savannas and the bryce and plateau badlands, all of which 1.18 merged into
> those six) and under 1.18's, so 1.18-style terrain from another mod gets them with no code of its own. A
> terrain that registers biomes after init, or under other names, calls {@link #addSpawns(Biome)} or reads
> {@link #forBiomePath(String)}.

### `ArmadilloState`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloState.java`

> 1.20.5's {@code Armadillo.ArmadilloState}: idle, rolling up, rolled up (scared) and unrolling, with each
> state's animation length in ticks and when the shell hides the rest of the body.

### `EntityArmadillo`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/EntityArmadillo.java`

> 1.20.5's armadillo (current Java where they differ).
>
> <p>12 health, speed 0.14, 0.7 x 0.65, eyes at 0.26 (a baby is 0.6 the size, eyes at 0.21875). Floats. Bred
> and tempted with spider eyes. What it does is its {@link ArmadilloBrain}: it strolls, looks around, follows a
> player holding spider eyes, and when something scares it - an undead mob, a sprinting or riding player, or
> whoever hurt it, within 7 blocks across and 2 up or down - it rolls up into its shell, peeks out now and
> then, and unrolls about 3 seconds after the danger is gone. Rolled up it takes {@code (damage - 1) / 2}, does
> not turn, cannot be fed, and spiders stop avoiding it.
>
> <p>An adult sheds a scute every 5-10 minutes ({@code gameplay/armadillo_shed}); brushing an adult gives one
> at once ({@code brush/armadillo}) and costs the brush 16 durability.

## com.canoestudio.retrofuturetrailsandtales.armadillo.client

### `AnimatedPart`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/AnimatedPart.java`

> A model part as 1.20's {@code ModelPart} has it: a pose (position and rotation) it returns to each frame, a
> scale, and {@code skipDraw} (its own cubes hidden, its children still drawn), none of which 1.12.2's
> {@link ModelRenderer} has. Drawn the same way - moved to its pivot, turned Z then Y then X, then scaled -
> with its cubes in one display list and its children inside its transform.

### `ArmadilloAnimations`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/ArmadilloAnimations.java`

> 1.20.6's armadillo animations ({@code ArmadilloAnimation}), keyframe for keyframe. Generated by
> {@code tools/armadillo/animations.py}; do not edit by hand.

### `BabyArmadilloAnimations`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/BabyArmadilloAnimations.java`

> 26.1's baby animations ({@code BabyArmadilloAnimation}, as 26.3 has them), keyframe for keyframe. Generated by
> {@code tools/babies/animations.py}; do not edit by hand.

### `KeyframeAnimation`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/KeyframeAnimation.java`

> 1.20's keyframe animations ({@code AnimationDefinition}, {@code AnimationChannel}, {@code Keyframe} and
> {@code KeyframeAnimations.animate}) for 1.12.2 models made of {@link AnimatedPart}s.
>
> <p>Each bone has channels; a channel moves, turns or scales its part by keyframes. At a time, the two
> keyframes around it are found, the later one's interpolation (linear or Catmull-Rom) gives the value,
> which is multiplied by a scale (the walk's strength) and added to the part's pose, as 1.20 does.

### `ModelArmadillo`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/ModelArmadillo.java`

> 1.20.5's {@code ArmadilloModel}: the same parts, cubes, texture offsets (64 x 64), pivots and rotations.
>
> <p>Rolled up ({@code shouldHideInShell}) the body's own cubes, the hind legs and the tail are hidden and the
> ball cube shown; otherwise the head follows the look, clamped to 25 degrees down, 22.5 up and 32.5 aside.
> Then 1.20.5's keyframe animations: the walk by the limb swing (speed 16.5, strength x 2.5), and rolling out,
> rolling up and peeking by their clocks. A baby is drawn at 0.6 size, 16.02 pixels down
> ({@code AgeableHierarchicalModel(0.6, 16.02)}).
>
> <p>Built with {@code baby}, 26.1's {@code BabyArmadilloModel} instead: its own parts (64 x 64, for
> {@code armadillo_baby.png}) and animations ({@code BabyArmadilloAnimation}), drawn at full size, walking only
> while out of its shell (26.3's {@code ArmadilloModel}).

无类级注释：`ArmadilloClient`

## com.canoestudio.retrofuturetrailsandtales.asm

### `ArrowPickupTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/ArrowPickupTransformer.java`

> P12, named arrows (1.20.3): each {@code this.getArrowStack()} in {@code EntityArrow.onCollideWithPlayer} is followed by
> {@code ALOAD 0; MechanicsHooks.arrowPickup(stack, this)} (a stack in, a stack out), which gives back the named item
> the arrow was shot from.

### `Asm`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/Asm.java`

> This coremod's log and its record of the patches applied, which the self-tests read. The helpers the transformers
> share (reading and writing classes, matching members by MCP or SRG name) are Backport Core's {@code AsmUtil}.

### `BarrierParticleTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/BarrierParticleTransformer.java`

> P23, barrier particles at every Particles setting (1.20.3, client): {@code WorldClient.showBarrierParticles}'s one
> {@code this.spawnParticle(type, x, y, z, dx, dy, dz, args)} becomes
> {@code BugFixes.barrierParticle(this, type, x, y, z, dx, dy, dz, args)} (same stack), which spawns it as 1.20.3's
> {@code block_marker} is spawned: past the Particles setting.

### `BarrierTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/BarrierTransformer.java`

> P16, 1.20.2's barriers: adds Forge's {@code addLandingEffects} to {@code BlockBarrier} as
> {@code return SmallTweaks.barrierLanding()} (true: handled, so no dust), skipped if the class already has one.

### `ChorusSoundTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/ChorusSoundTransformer.java`

> P24, chorus fruit's sound where the eater lands (1.20.3): in {@code ItemChorusFruit.onItemUseFinish}, the one
> {@code world.playSound(null, x, y, z, sound, category, volume, pitch)} (where the eater stood) becomes
> {@code BugFixes.chorusStart(world, ...)} and the one {@code entity.playSound(sound, volume, pitch)} (where it landed)
> becomes {@code BugFixes.chorusEnd(entity, sound, volume, pitch)}, both with the same stack; the first line hands the
> eater to {@code BugFixes.chorusEater(entity)}. Backport Core 1.5.0's P77 wants the same world call (to quiet a silent
> eater) and, running after this one, finds it gone and skips: {@code chorusStart} and {@code chorusEnd} stay quiet for a
> silent eater themselves.

### `ChunkFailureTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/ChunkFailureTransformer.java`

> P4, 1.20.5's chunk toasts: the first line of {@code ChunkProviderServer.saveChunkData(chunk)} calls {@code
> ChunkFailures.saving(chunk)}, and the first line of {@code loadChunkFromFile(x, z)} calls {@code
> ChunkFailures.loading(x, z)}, so the log lines those methods' catch blocks write ("Failed to save chunk", "Couldn't
> save chunk", "Couldn't load chunk", none naming the chunk) can be matched to their chunk. The hooks only remember
> the position; nothing else changes. {@code ChunkProviderServer} is one of the classes Forge replaces, so its frames
> are javac's; the inserted code reads only parameters, before anything else runs.

### `EffectParticlesTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/EffectParticlesTransformer.java`

> Patch P3 (docs/PATCHES.md): 1.20.5's effect particles, one per effect in its own color.
>
> <p>{@code EntityLivingBase.updatePotionEffects} reads the blended color, {@code int i =
> dataManager.get(POTION_EFFECTS)}, and draws a swirl while it is above 0. That read becomes
> <pre>
> int i = EffectParticles.effectColor(dataManager.get(POTION_EFFECTS), this);
> </pre>
> The hook answers the color unchanged on the server, while the feature is off, and for an entity the server sent no
> list for; otherwise it draws 1.20.6's particle itself and answers 0. Two instructions on the stack after the
> {@code intValue}: no jump, no new local, no frame changed ({@code this} is read where vanilla reads it next).

### `EnchantingTableTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/EnchantingTableTransformer.java`

> P13, 1.20's enchanting table. In {@code ContainerEnchantment.onCraftMatrixChanged}, just before
> {@code this.rand.setSeed(this.xpSeed)}, the bookshelf power local becomes
> {@code EnchantingTables.power(power, this.world, this.position)} (load, call, store into the same local: no new
> local, no jump). In {@code BlockEnchantmentTable.randomDisplayTick} (client) the one {@code World.isAirBlock} call
> becomes {@code EnchantingTables.particlesPass(world, pos)} (same stack).

### `EnderPearlTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/EnderPearlTransformer.java`

> P17, 1.20.2's {@code enderPearlsVanishOnDeath}: {@code EntityEnderPearl.onUpdate}'s one
> {@code thrower.isEntityAlive()} becomes {@code NewGameRules.pearlOwnerAlive(thrower)} (same stack).

### `EntityNameTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/EntityNameTransformer.java`

> P20 (client), 1.20.3's names of looked-at entities: {@code Render.canRenderName}'s body becomes
> {@code return MechanicsClient.canRenderName(entity)} (straight-line code, no frame). Renderers that override it
> (every mob's, item frames') are untouched.

### `FallingBlockTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/FallingBlockTransformer.java`

> P22, falling blocks spare items and experience orbs (1.20): {@code EntityFallingBlock.fall}'s one
> {@code world.getEntitiesWithinAABBExcludingEntity(this, box)} becomes
> {@code BugFixes.fallingBlockVictims(world, this, box)} (same stack), which keeps only living entities.

### `HopperTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/HopperTransformer.java`

> P14, 1.20.5's hoppers under full blocks: {@code TileEntityHopper.pullItems}'s one
> {@code getCaptureItems(world, x, y, z)} becomes {@code SmallTweaks.captureItems(world, x, y, z)} (same stack).

### `JukeboxTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/JukeboxTransformer.java`

> P7, Relic's comparator signal (stream St): every {@code IRETURN} of {@code BlockJukebox.getComparatorInputOverride}
> first passes its value through {@code JukeboxHooks.signal(I)I}.
>
> <p>1.12.2 counts the signal from the disc's item id ({@code id + 1 - id(record_13)}), so the value it returns for
> Relic is Relic's id offset; the hook turns exactly that value into 1.20's 14 and hands every other value back. It reads
> no local and adds no branch, so no stack-map frame changes, and it stacks with Nether Update's P2 (a head that answers
> for its own discs) in either order: P2's own return of 13 for Pigstep passes through unchanged.

### `MeleeReachTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/MeleeReachTransformer.java`

> P8, 1.20.2's mob melee reach: the first line of every {@code checkAndPerformAttack(EntityLivingBase, double)} in
> {@code EntityAIAttackMelee} and in each class that extends it or {@code EntityAIZombieAttack} (vanilla's polar bear,
> spider, rabbit and other mods' melee AIs) becomes
> {@code distSq = MeleeReach.distance(this.attacker, target, distSq, this.getAttackReachSqr(target))}.
> Parameters only, on the first line; no jump, no new local.

### `PortalTimeTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/PortalTimeTransformer.java`

> P18, 1.20.3's portal delay game rules: {@code EntityPlayer.getMaxInPortalTime}'s body becomes
> {@code return NewGameRules.portalTime(this)} (straight-line code, no frame).

### `PrecipitationTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/PrecipitationTransformer.java`

> P19, 1.20.2's {@code randomTickSpeed} for snow and ice. In {@code WorldServer.updateBlocks}, the
> {@code this.rand.nextInt(16)} right after {@code this.provider.canDoRainSnowIce(chunk)} becomes
> {@code NewGameRules.precipitationRoll(this.rand, 16, this)} ({@code ALOAD 0} pushed before the call: no jump, no
> local).

### `RetroFutureTrailsAndTalesPlugin`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/RetroFutureTrailsAndTalesPlugin.java`

> This mod's own small coremod: the bytecode patches 1.20's behavior needs where 1.12.2 has no hook. One
> transformer per patch, each documented in {@code docs/PATCHES.md}. No MixinBooter.
>
> <p>Named in the jar's manifest ({@code FMLCorePlugin}, with {@code FMLCorePluginContainsFMLMod}) and, in the dev
> environment, by {@code -Dfml.coreMods.load} ({@code build.gradle}). Sorting index above 1000, so every class reaches
> the transformers with SRG member names in a real instance (MCP names in dev); each transformer matches both.
>
> <p>Transformers only rewrite bytecode and name hook classes as strings: nothing here loads a Minecraft class or a
> class of the mod itself. A patch is added to {@link #TRANSFORMERS}.

### `ShieldTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/ShieldTransformer.java`

> P9, 1.20.3's shield facing: {@code EntityLivingBase.canBlockDamageSource}'s one {@code this.getLook(1.0F)} becomes
> {@code MechanicsHooks.shieldLook(this, 1.0F)} (same stack: the entity and a float in, a vector out).

### `SlimeJumpTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/SlimeJumpTransformer.java`

> P11, Jump Boost on slimes and magma cubes (1.20): the one {@code this.motionY = v} in {@code EntitySlime.jump} and
> {@code EntityMagmaCube.jump} becomes {@code MechanicsHooks.slimeJump(this, v)} (same stack: the entity and a double
> consumed).

### `SpawnChanceTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/SpawnChanceTransformer.java`

> P6, 1.20.5's creature spawn chance at chunk generation in the badlands: {@code WorldEntitySpawner.performWorldGenSpawning}'s
> one {@code biome.getSpawningChance()} becomes {@code WolfHooks.spawningChance(biome)} (same stack: a biome in, a float
> out), which answers 0.03 for the badlands, 0.04 for the wooded badlands and the biome's own value elsewhere.

### `SpawnChunkTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/SpawnChunkTransformer.java`

> P10, 1.20.5's spawn chunks. {@code World.isSpawnChunk(II)Z}'s body becomes
> {@code return SpawnChunks.isSpawnChunk(this, x, z)} (straight-line code: no frame, no local but the parameters).
> In {@code MinecraftServer.initialWorldChunkLoad}, the constants {@code 192}, {@code -192} and {@code 625}
> (each a {@code SIPUSH}) become calls that push the start area's reach, start and chunk count.

### `SpongeTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/SpongeTransformer.java`

> P15, 1.20.2's sponge sounds. Adds Forge's {@code getSoundType(IBlockState, World, BlockPos, Entity)} to
> {@code BlockSponge} as {@code return BlockSounds.spongeSound(this, state)} (1.12.2's sponge has one sound type for
> both states; a block of its own is the only way a state picks one), skipped if the class already has it; and in
> {@code BlockSponge.tryAbsorb} the one {@code World.playEvent(int, BlockPos, int)} becomes
> {@code BlockSounds.absorbed(world, type, pos, data)} (same stack), which also plays the absorb sound.

### `StepSoundTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/StepSoundTransformer.java`

> P2, 1.20's step sounds for players: {@code Entity.move}'s one call {@code this.playStepSound(blockpos, block)}
> becomes {@code StepSounds.playStepSound(this, blockpos, block)} (same arguments on the stack, nothing else moves).
> The hook plays 1.20.6's {@code Player.playStepSound} for players and calls the entity's own method for every other
> entity, so overrides keep working. In the same method, the swim sound 1.12.2 plays instead of a step in water becomes
> {@code StepSounds.swimSound(this, sound, volume, pitch)}: 1.20.6's {@code Player.playStepSound} adds a muffled step
> while walking on the bottom.

### `VillagerSeedTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/VillagerSeedTransformer.java`

> P21, 1.20's farmers and the sniffer's seeds ({@code sniffer.VillagerSeeds}):
> <ul>
>   <li>{@code EntityVillager.updateEquipmentIfNeeded}: its one {@code this.canVillagerPickupItem(item)} becomes
>       {@code VillagerSeeds.canPickUp(this, item)} (same stack);</li>
>   <li>{@code EntityVillager.isFarmItemInInventory}: before each {@code IRETURN}, {@code ALOAD 0;
>       VillagerSeeds.hasSeeds(result, this)} (a boolean in, a boolean out).</li>
> </ul>
> No jump, no new local. {@code EntityVillager} is patched by Forge, so it is javac-built.

### `WolfTargetTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/WolfTargetTransformer.java`

> P25, tamed wolves leave armor stands alone (1.20.5): before each {@code IRETURN} of
> {@code EntityWolf.shouldAttackEntity(target, owner)}, {@code ALOAD 1; BugFixes.wolfShouldAttack(result, target)} (a
> boolean in, a boolean out). No jump, no new local; {@code EntityWolf} is patched by Forge, so it is javac-built.

### `WolfTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/WolfTransformer.java`

> P5, 1.20.5's wolf variant in spawn packs and in the entity's own tag ({@code wolf.WolfHooks}):
> <ul>
>   <li>{@code EntityWolf.readEntityFromNBT} / {@code writeEntityToNBT}: first line, {@code WolfHooks.readNbt(this, tag)}
>       / {@code writeNbt(this, tag)};</li>
>   <li>adds {@code onInitialSpawn} (1.12.2's {@code EntityWolf} has none): {@code return
>       WolfHooks.initialSpawn(this, super.onInitialSpawn(difficulty, data));}. Named as the class names its own methods
>       (MCP in dev, SRG in a real instance); skipped if the class already has one (another coremod added it).</li>
> </ul>
> No jump anywhere; parameters are read on the first line only.

无类级注释：`BugFixesHooks`

## com.canoestudio.retrofuturetrailsandtales.bamboo

### `BambooWoodContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/BambooWoodContent.java`

> Stream B: 1.20's bamboo wood set. The bamboo plant itself is Village & Pillage's (1.14).
>
> <p>The block of bamboo is made from 9 of the installed bamboo: Village & Pillage's
> ({@code villagerbackport:bamboo}), or this mod's own copy of it when that mod is absent and the copy is
> built (see {@code docs/PLAN.md}, Still open 5); with neither, the bamboo wood set is still registered
> (a world keeps its blocks) but the block of bamboo cannot be crafted.
>
> <p>Map colors are 1.20's: planks, mosaic and stripped bamboo {@code COLOR_YELLOW}, the block of bamboo's
> sides {@code PLANT} (1.12.2: {@link MapColor#YELLOW}, {@link MapColor#FOLIAGE}).

## com.canoestudio.retrofuturetrailsandtales.bamboo.plant

### `BambooFeature`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/plant/BambooFeature.java`

> 1.14's {@code BambooFeature}: one stalk of bamboo, grown in one go.
>
> <p>The stalk is 5 to 16 blocks tall, thick all the way up, and finished like a stalk that grew on
> its own: large leaves on the top two blocks, small leaves on the one below, and the top marked as
> done growing. Some stalks also lay a disc of podzol around their foot, radius 1 to 4, over grass
> and dirt - which is where a bamboo jungle's podzol comes from.
>
> <h2>Chunk edges</h2>
> Population may only touch the 16x16 area offset 8 blocks into the chunk; anything outside it can
> land in a chunk that is not generated yet and make the game generate it, which cascades. The stalk
> itself is one column inside that area. The podzol disc is clipped to it.

### `BambooPlant`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/plant/BambooPlant.java`

> Our copy of Village & Pillage's bamboo plant (family Rule 1), registered only when that mod is absent and
> no other installed mod provides bamboo: the stalk ({@code bamboo}), the shoot ({@code bamboo_sapling}), the
> bamboo item, and bamboo scattered through jungles. The block classes are the owner's, copied by
> {@code tools/bamboo/copy_from_owner.py}; this class holds what the owner's {@code BambooContent} held for
> them, under the same field names.

### `BlockBamboo`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/plant/BlockBamboo.java`

> 1.14's bamboo stalk.
>
> <h2>The three properties</h2>
> <ul>
> <li><b>age</b> is the stalk's thickness, not its growth: 0 is the thin stalk a fresh shoot
> grows into, 1 the thick one. A stalk turns thick once it is three blocks tall, and every block
> grown above a thick one is thick too. A thin block below a thick one thickens to match.</li>
> <li><b>leaves</b> - none, small or large - follows the top of the stalk as it grows: the top two
> blocks carry large leaves, the one below them small ones, and everything lower is bare.</li>
> <li><b>stage</b> 1 means this block has stopped growing. The stalk stops somewhere between 12
> and 16 blocks: from the 12th block on each new block has a quarter chance of being the last, and
> the 16th always is.</li>
> </ul>
> All twelve combinations fit in the 16 metadata values with room to spare.
>
> <h2>Growing</h2>
> Exactly 1.14's rules, read from its bytecode: a third of random ticks add a block on top, if
> there is air there with light 9 or more. Bone meal adds one or two at once. The stalk grows on
> 1.14's bamboo soils (see {@link #isSoil}) and on itself.
>
> <h2>Breaking</h2>
> Hardness 1, mined fastest with an axe, and broken instantly by a sword. Like sugar cane, the
> blocks above a broken one have nothing to stand on and break too.
>
> <h2>Shape</h2>
> Every block is nudged off-center by up to a quarter of a block, by position, as tall grass is -
> which is what makes a grove look planted by nothing. The outline is 6 or 10 pixels across
> depending on the leaves; the part that stops you is a 3-pixel pole.

### `BlockBambooSapling`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/plant/BlockBambooSapling.java`

> The bamboo shoot: what planting a piece of bamboo on soil makes, and the bottom block of every
> stalk until something grows above it.
>
> <p>A third of random ticks it sends up the first block of stalk, already wearing small leaves,
> given air above and light 9 or more. Bone meal does the same at once. As soon as there is stalk
> above it, it becomes stalk itself - a thin, bare block - so the shoot is only ever seen alone.
>
> <p>No collision, a 8x12x8 outline nudged off-center like the stalk, and the same sword rule.

### `JungleBamboo`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/plant/JungleBamboo.java`

> The thin scattering of bamboo 1.14 adds to ordinary jungles and jungle hills.
>
> <p>1.14's numbers: sixteen attempts a chunk, each at a random column and a random height between
> the bottom of the world and twice the height of the ground there. Only an attempt that happens to
> land on open ground grows a stalk, so most chunks get none and a stand turns up every few chunks.
> No podzol.
>
> <p>1.14 places this bamboo before the jungle's trees and grass, which would otherwise take the
> ground first, so it runs at the start of decoration ({@link DecorateBiomeEvent.Pre}) rather than
> as a world generator afterward. It draws from a random of its own, seeded per chunk, so a jungle's
> trees and plants come out where they would without this mod.
>
> <p>Future MC already puts its own bamboo in jungles, so with it installed this does nothing.

## com.canoestudio.retrofuturetrailsandtales.biome

### `BiomeCherryGrove`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/BiomeCherryGrove.java`

> 1.20's cherry grove ({@code worldgen/biome/cherry_grove.json}, from the 1.20.6 jar's data generator) as a 1.12.2
> biome.
>
> <ul>
>   <li><b>Climate</b>: temperature 0.5, downfall 0.8, rain. The sky is {@code 0x7BA4FF}, which 1.12.2's own
>       formula gives for temperature 0.5; the fog {@code 0xC0D8FF} is 1.12.2's default.</li>
>   <li><b>Colors</b>: grass and foliage {@code 0xB6DB61}; water and underwater fog {@code 0x5DB7EF}. 1.12.2's water
>       texture is blue and the biome color multiplies it, so the tint is the color divided by 1.13's blue, channel by
>       channel: every channel of 1.20's color is above 1.13's blue, so the tint is white, the texture as it is. With
>       1.13's gray texture (Update Aquatic) the exact color is given ({@link CherryGroveContent#waterColor}).</li>
>   <li><b>Spawns</b>: pigs (1, 1-2), rabbits (2, 2-6), sheep (2, 2-4); the common monsters and bats, which are 1.12.2's
>       defaults already; no squid (1.20's {@code water_creature} list is empty). Bees come from the nests on the
>       trees, as in 1.20 (Buzzy Bees Backport).</li>
>   <li><b>Height</b>: 1.12.2's extreme hills' (base 1.0, variation 0.5), the land it takes over
>       ({@link CherryGroveLayer}), so the terrain is the same block for block with or without this biome.</li>
>   <li><b>Surface</b>: grass over dirt (1.20's surface rules give the cherry grove nothing of its own).</li>
>   <li><b>Decoration</b>: {@link CherryGroveDecorator}.</li>
> </ul>

### `CherryGroveContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/CherryGroveContent.java`

> Stream G: the cherry grove biome ({@code retrofuturetrailsandtales:cherry_grove}). Config {@code cherryGrove}; no
> packets (ids 20-24 unused), no entities.
>
> <ul>
>   <li><b>The biome</b>: {@link BiomeCherryGrove}, decorated by {@link CherryGroveDecorator}. It needs the cherry
>       stream's trees, leaves, sapling and petals, so it is registered only when both streams are on.</li>
>   <li><b>1.12.2's terrain</b>: {@link CherryGroveLayer}, part of the extreme hills (<i>Decided</i> 1).</li>
>   <li><b>Caves &amp; Cliffs' 1.18 terrain</b>: that world, when made with our cherry log, leaves and petals
>       registered, places 1.20's cherry grove by 1.20's climate and decorates it with 1.20.1's features (the
>       same numbers as 1.20.6's), our blocks by name; its {@code BiomeMap} takes a biome a mod registers under the
>       modern name, so its cherry grove columns are this biome (spawns, colors, music, bees). Its generator places
>       the features itself, so this biome's decorator does not run there; it also steps aside for any generator
>       that says it places a feature ({@link #generatorPlaces}).</li>
>   <li><b>Bees</b> (Buzzy Bees Backport, by name): cherry logs carry nests and the grove's chance per tree is 1.20's
>       5% ({@code cherry_bees_005}); cherry leaves and pink petals are flowers to bees, as 1.20's {@code flowers}
>       block and item tags list them ({@link #bees}).</li>
>   <li><b>Music</b>: 1.20's {@code music.overworld.cherry_grove}, played by 1.20's biome music ({@code music.BiomeMusic}).</li>
> </ul>

### `CherryGroveDecorator`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/CherryGroveDecorator.java`

> The cherry grove's decoration in 1.12.2's terrain: 1.20.6's placed features for the biome, in its step order and
> with its numbers, on 1.12.2's decoration area (the chunk offset by 8, so nothing reaches an ungenerated chunk).
>
> <table>
>   <tr><th>1.20.6 step</th><th>Placed features</th><th>Here</th></tr>
>   <tr><td>ores</td><td>the default ores, {@code disk_sand} 3, {@code disk_clay} 1, {@code disk_gravel} 1,
>       {@code ore_emerald}</td><td>1.12.2's ores and disks (the same counts), and 1.12.2's mountain emeralds
>       (3-8 at y 4-31, as its extreme hills); tuff and copper are Caves &amp; Cliffs'</td></tr>
>   <tr><td>underground decoration</td><td>{@code ore_infested}</td><td>1.12.2's mountain silverfish stone (7 veins
>       of 9, y 0-63)</td></tr>
>   <tr><td>fluid springs</td><td>the default springs</td><td>1.12.2's (50 water, 20 lava)</td></tr>
>   <tr><td rowspan="4">vegetation</td><td>{@code patch_tall_grass_2}: 7 where the biome noise is at least -0.8, else
>       0; then 1 in 32; motion-blocking surface</td><td>96 tries, 7 across, 3 up or down: tall grass</td></tr>
>   <tr><td>{@code patch_grass_plain}: 10 where the noise is at least -0.8, else 5; worldgen surface</td><td>32 tries,
>       7 across, 3 up or down: grass</td></tr>
>   <tr><td>{@code flower_cherry}: 10, else 5; motion-blocking surface</td><td>96 tries, 6 across, 2 up or down: pink
>       petals, any facing, 1 to 4 flowers</td></tr>
>   <tr><td>{@code trees_cherry}: 10 (9 in 10) or 11; no water above (worldgen heightmaps); ocean floor; where a
>       cherry sapling would stand</td><td>{@code cherry_bees_005}: {@link CherryTree}; the 5% bee nest is Buzzy Bees Backport's
>       ({@link CherryGroveContent#bees})</td></tr>
> </table>
> Each position is also checked as 1.20's {@code biome} filter does: it must be in a cherry grove. Amethyst geodes,
> glow lichen, monster rooms and lakes come from the generator and the other backports, as for every biome.
>
> <p>The heightmaps are 1.20's: <i>world surface</i> is the first block above the highest one that is not air,
> <i>motion blocking</i> above the highest one that blocks movement or holds a fluid, <i>ocean floor</i> above the
> highest one that blocks movement. The <i>worldgen</i> ones ({@code WORLD_SURFACE_WG}, {@code OCEAN_FLOOR_WG}: the
> grass patches' surface and the trees' water-depth check) stop being updated in 1.20 once features start, so here
> they skip plants, leaves and logs. A tree also needs its trunk's own block to be air or
> {@code #replaceable_by_trees}, as 1.20's {@code TreeFeature} checks; pink petals are not in that tag. The biome noise
> is read at the chunk's corner, as 1.20 reads it at the placement origin. Blocks are set without neighbor or observer
> updates (flags 2 and 16), as 1.20's worldgen region sets them, so nothing reaches past the loaded chunks.

### `CherryGroveLayer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/CherryGroveLayer.java`

> Places the cherry grove on 1.12.2's biome layers (plan, <i>Decided</i> 1): part of the extreme hills becomes cherry
> grove.
>
> <h2>Why this way</h2>
> 1.20 put the cherry grove into the plateau table's variant row (high, uneroded land) in the cold and temperate
> columns at the two driest humidities, in the meadow's place: a mountain-slope biome of the cool and temperate
> latitudes. 1.12.2's biome layers have no climate or plateaus; their high land of the temperate and cool bands is the
> extreme hills, in both of those bands and no other. So a second, independent layer of patches about 256 blocks
> across is laid over the biome map, and extreme hills (and their wooded hills, {@code extreme_hills_with_trees})
> under one of them is cherry grove. The gravelly variants (1.18's windswept gravelly hills) and the extreme hills
> edge stay as they are.
>
> <p>The grove has the extreme hills' height numbers, so the terrain is the same block for block with or without it,
> and nothing else in the biome map moves: a seed's map is 1.12.2's (Chunkbase's) apart from the groves. How much of
> the hills becomes grove ({@link #CHANCE}) is set so the grove's share of the world is 1.20's (0.30% of the
> overworld's area, measured over 1.20's own biome source; {@code docs/streams/grove.md}).
>
> <p>{@code biomes.weights}' {@code cherry_grove} scales the one in {@link #CHANCE} ({@link BiomeWeights#hit}): at 1 the
> mask draws exactly what it always did; 0 leaves the grove out.
>
> <h2>How</h2>
> Forge's {@link WorldTypeEvent.InitBiomeGens} hands over the final layers: the 1:4 biome map that shapes terrain,
> and the 1:1 map stored in chunks, which is vanilla's voronoi zoom of that same 1:4 map. The grove goes into the
> 1:4 map ({@link Grove}, which reads the patch mask at the same scale), and the zoom is pointed at the new 1:4 map,
> so the 1:1 map is the zoom of the map with groves, block for block as vanilla's two maps agree. The zoom itself
> stays in place, so Backport Core's later steps on the same event (it seeds the hills layer's river noise and swaps
> the voronoi zoom for 1.15's fuzzy one, both at {@code LOWEST}) find the layers they look for.
>
> <p>Caves &amp; Cliffs' 1.18 terrain places biomes by 1.20's climate (its {@code Editions.CHERRY}) and does not use
> these layers.

## com.canoestudio.retrofuturetrailsandtales.boat

### `BoatContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/boat/BoatContent.java`

> Stream Bo: cherry boats, bamboo rafts, and their chest forms.
>
> <p>The boats are Backport Core's ({@code retrofuturecore:boat} and {@code chest_boat}, Core's {@code boat/}): this
> registers our two woods with Core, the items under our names, and the recipes. Worlds saved before (our own
> {@code retrofuturetrailsandtales:boat} and {@code chest_boat}, ids 1 and 2) load as Core's, wood and chest kept
> ({@link #preInit}). Recipes are 1.20's: five planks in a U make a boat (bamboo planks a raft); a boat and a chest,
> shapeless, make the chest form.

## com.canoestudio.retrofuturetrailsandtales.bookshelf

### `BlockChiseledBookshelf`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bookshelf/BlockChiseledBookshelf.java`

> The chiseled bookshelf.
>
> <h2>1.20's rules</h2>
> <ul>
>   <li>Faces the player who placed it; only that face takes books.</li>
>   <li>The face is two rows of three slots. Clicking a slot with a book puts one in; clicking a full slot
>       takes its book out (into the hand, or dropped if there is no room). Clicking an empty slot with
>       anything else does nothing at all (it doesn't place the held block either).</li>
>   <li>A comparator reads the slot last touched, 1-6.</li>
>   <li>Breaking it drops the books; the shelf itself only with Silk Touch. No enchanting power.</li>
> </ul>
>
> <h2>Slots in the state</h2>
> The six {@code slot_N_occupied} properties are worked out from the tile ({@link #getActualState}); only
> the facing is saved in metadata. They have 1.20's names, so 1.20's multipart blockstate fits as it is.

### `BookshelfContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bookshelf/BookshelfContent.java`

> Stream K: the chiseled bookshelf and the advancement <i>The Power of Books</i>.
>
> <p>The advancement is granted when a player places a comparator that reads a chiseled bookshelf, or a
> chiseled bookshelf a comparator already faces (1.20's condition: the shelf with a comparator beside it
> facing away from it, which is how a comparator reads a block).

### `TileChiseledBookshelf`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bookshelf/TileChiseledBookshelf.java`

> The six books of a chiseled bookshelf and the slot last touched (1.20's {@code ChiseledBookShelfBlockEntity}).
>
> <ul>
>   <li>Each slot holds one book: book, written book, book and quill, enchanted book or knowledge book
>       (1.20's {@code bookshelf_books} tag), plus any item another mod adds to the {@code bookshelfBook} ore name.</li>
>   <li>Hoppers and droppers put books in and take them out through Forge's item handler, from any side.</li>
>   <li>{@link #lastSlot} is what a comparator reads: the slot last added to or taken from, 1-6, 0 for none.</li>
>   <li>Which slots hold a book is part of the update packet, so the client draws the right books; every
>       change re-renders the block there.</li>
> </ul>

## com.canoestudio.retrofuturetrailsandtales.camel

### `AnimationClock`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/AnimationClock.java`

> 1.20's {@code AnimationState}: when an animation started, in entity ticks, or stopped.
>
> <p>Its time is the milliseconds since the start at 20 ticks a second, read from the entity's tick count
> plus the partial tick, as current Java reads it.

### `CamelAdvancements`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelAdvancements.java`

> 1.20 added the camel to <i>Two by Two</i> ({@code husbandry/bred_all_animals}): one more criterion,
> {@code minecraft:camel} (bred two camels), as one more requirement.
>
> <p>1.12.2 cannot add to another namespace's advancement file, so the loaded advancement gets the criterion
> (its two final fields, by reflection). The server builds new advancement objects whenever it loads them
> (start, {@code /reload}); each server tick checks whether the loaded one is still the one changed, changes a
> new one and reloads players' progress so their listeners include the criterion. Criteria other mods add the
> same way are kept.

### `CamelBrain`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelBrain.java`

> The camel's brain: 1.20's {@code CamelAi} and the vanilla behaviors it is made of, on 1.12.2.
>
> <h2>How 1.20 runs it, and how this does</h2>
> 1.20 gives the camel a {@code Brain}: memories, sensors that fill some of them every 20 ticks, and
> behaviors by priority. Each tick every stopped behavior starts if its memories and its own conditions
> allow, lowest priority number first; every running behavior then ticks until it times out (a random time
> between its minimum and maximum) or its own condition fails. Behaviors run side by side; there is no
> mutex. The camel has two activities, core and idle, both always active, so this is one list in 1.20's
> priority order (core's six are numbered 0-5 by their place, idle's five are 0-4):
> <pre>
>   0 Swim(0.8)                         0 SetEntityLookTargetSometimes(player, 6, 30-60)
>   1 CamelPanic(4.0)                   1 AnimalMakeLove(camel)
>   2 LookAtTargetSink(45, 90)          2 RunOne(FollowTemptation 2.5, BabyFollowAdult 5-16 2.5)
>   3 MoveToTargetSink(150, 250)        3 RandomLookAround(150-250, 30, 0, 0)
>   4 CountDown(temptation cooldown)    4 RunOne(stroll 2.0, walk to look target 2.0, sit or stand, DoNothing 30-60)
>   5 CountDown(gaze cooldown)
> </pre>
> It is ticked from the entity's {@code updateAITasks}, after 1.12.2's navigation and before its move and
> look helpers, the order 1.20's {@code Mob.serverAiStep} has. Nothing is saved: 1.20 saves no camel memory.

### `CamelContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelContent.java`

> Stream Ca: camels.
>
> <ul>
>   <li>Entity {@code camel}, id 10 of this mod's block 10-14, with its spawn egg (1.20's colors). Tracked
>       80 blocks out, every 3 ticks, as 1.12.2 tracks horses.</li>
>   <li>Its eleven 1.20 sounds; the saddle sound plays 1.12.2's horse saddle, as 1.20's camel saddle event does.</li>
>   <li>The long data serializer the camel's pose tick needs ({@code retrofuturetrailsandtales:long}).</li>
>   <li>Camels in desert villages ({@link CamelVillages}) and in <i>Two by Two</i> ({@link CamelAdvancements}).</li>
> </ul>
> Camels never spawn naturally, as in 1.20, unless 1.21.5 or later is installed ({@link CamelSpawns}).

### `CamelSpawns`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelSpawns.java`

> 1.21.5's (25w07a) natural camel spawns: deserts, weight 1, groups of 1 (26.3's {@code desertSpawns}), on
> {@code #camels_spawnable_on} ({@code #sand}) in light above 8 ({@link EntityCamel#getCanSpawnHere}). 1.20 has none,
> so they are added only while 1.21.5 or later is the newest installed version (Tricky Trials Backport).
>
> <p>Biomes are matched by registry path in any namespace: 1.12.2's desert, desert hills and desert M, which 1.18
> merged into desert. Another terrain calls {@link #addSpawns(Biome)}.

### `CamelVillages`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelVillages.java`

> Camels in desert villages: the one place this mod generates camels.
>
> <h2>What 1.20 does</h2>
> Each of 1.20's three desert town centers ({@code village/desert/town_centers/desert_meeting_point_1..3})
> has one jigsaw to the {@code village/desert/camel} pool, whose one element ({@code camel_spawn}) places one
> camel standing on the floor beside it: so every (non-zombie) desert village has one camel at its center.
> The jigsaws: meeting point 1 at (8, 0, 4) facing up with its top south, 2 at (6, 0, 1) top west, 3 at
> (7, 0, 8) top north; the camel piece turns to match the top, and its camel stands at its block's corner as
> the turn moves it (north 0,0; east 1,0; south 1,1; west 0,1), facing the turn.
>
> <h2>Here</h2>
> Villages are Village &amp; Pillage's. Its 1.14 desert town centers are the same three templates without the
> camel jigsaw, so the camel is put where 1.20 puts it. Nothing of that mod is linked against: its villages are
> read from the world's saved structure data ({@code Village}, or {@code OTGVillage} with Open Terrain
> Generator) - its pieces save their pool, element index, position and rotation - and the element's template
> name from its own {@code pools.json}, found by resource name. Anything missing or different is skipped.
>
> <p>Without it, vanilla 1.12.2's desert villages (start piece {@code ViStart}, type 1, not zombie) get one
> camel at a corner of their well, the first corner where it fits.
>
> <p>Each camel is spawned once, when the chunk whose population area holds its spot is populated (after the
> village pieces there are placed), with no random draws, so the same seed gives the same camels. A vanilla well's
> camel is placed when the chunk holding the middle of the well is populated instead: which corner it takes depends
> on the blocks around the well at that moment, and asked again later (as the village grows) the answer can move to
> a corner whose chunk was populated already, which left the village without its camel.
> {@link #spawnInChunk} is the entry point for any other terrain generator that populates chunks its own way.

### `EntityCamel`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/EntityCamel.java`

> 1.20's camel ({@code Camel}), on 1.12.2's horse.
>
> <h2>What it is built on</h2>
> 1.12.2's {@link AbstractHorse}, as 1.20's camel is built on 1.20's: the saddle inventory and its screen,
> the jump bar (1.12.2's {@code IJumpingMount}, here the dash), riding, eating grass, fall damage and the
> saddle dropped on death all come from it. What the camel changes is overridden here, number for number:
> <ul>
>   <li>32 health, speed 0.09, jump strength 0.42, step height 1.5; 1.7 wide and 2.375 tall (0.945 sitting),
>       eye height 2.275 (0.845 sitting); a baby is 0.45 of that.</li>
>   <li>Always tame; never rears; carries two riders; bred and healed with cactus.</li>
>   <li><b>Sitting</b>: the synced "last pose change tick" is the game time of the last sit or stand, negated
>       while sitting, as in 1.20. Sitting down takes 40 ticks, standing up 52; while sitting or in either
>       move it refuses to move, and a rider pressing forward stands it up.</li>
>   <li><b>Dash</b> (the jump key): a push of 22.2222 x speed along the camel's facing and up by 1.4285 x jump
>       strength, scaled by the jump bar; then a 55-tick cooldown, the dash-ready sound when it ends.</li>
>   <li>The AI is 1.20's brain ({@link CamelBrain}), the body and head turn as 1.20's do (30 degrees), and the
>       walk animation follows 1.20's camel (6x the distance, eased by 0.2, none while sitting or dashing).</li>
> </ul>

## com.canoestudio.retrofuturetrailsandtales.camel.client

### `AnimatedPart`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/AnimatedPart.java`

> A model part as 1.20's {@code ModelPart} has it: a pose it returns to each frame, and a scale, which
> 1.12.2's {@link ModelRenderer} lacks. Drawn the same way - moved to its pivot, turned Z then Y then X,
> then scaled - with its cubes in one display list and its children inside its transform.

### `CamelAnimations`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/CamelAnimations.java`

> 1.20's camel animations ({@code CamelAnimation}), keyframe for keyframe. Generated by
> {@code tools/camel/animations.py}; do not edit by hand.

### `CamelBabyAnimations`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/CamelBabyAnimations.java`

> 26.1's baby animations ({@code CamelBabyAnimation}, as 26.3 has them), keyframe for keyframe. Generated by
> {@code tools/babies/animations.py}; do not edit by hand.

### `CamelClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/CamelClient.java`

> Client parts of the camel stream: the renderer, and the dash's cooldown on the jump bar.
>
> <p>1.20's jump bar, while the camel's dash cools down, shows the cooldown bar in place of the charge and does
> not charge at all. 1.12.2's player charges the bar whatever the mount, so after each of its ticks on a cooling
> camel the charge is put back to nothing and its counter to where it was (1.20 leaves it untouched), and the
> cooldown bar (1.20's {@code hud/jump_bar_cooldown} sprite) is drawn over the jump bar.

### `KeyframeAnimation`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/KeyframeAnimation.java`

> 1.20's keyframe animations ({@code AnimationDefinition}, {@code AnimationChannel}, {@code Keyframe} and
> {@code KeyframeAnimations.animate}) for 1.12.2 models made of {@link AnimatedPart}s.
>
> <p>Each bone has channels; a channel moves, turns or scales its part by keyframes. At a time, the two
> keyframes around it are found, the later one's interpolation (linear or Catmull-Rom) gives the value,
> which is multiplied by a scale (the walk's strength) and added to the part's pose, as 1.20 does.

### `ModelCamel`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/ModelCamel.java`

> 1.20's {@code CamelModel}: the same parts, cubes, texture offsets (128 x 128), pivots and 0.05 grown saddle
> and bridle, with 1.20's keyframe animations (walk by the limb swing at 2x, strength 2.5x; then sit, sit pose,
> stand up, idle and dash by their clocks), the head turned within 30 degrees and tipped back as the dash cools
> down, the saddle and bridle shown when saddled and the reins when also ridden, and a baby at 0.45 size moved
> down 29.35 pixels ({@code 1.834375} blocks after scaling).
>
> <p>Built with {@code baby}, 26.1's {@code BabyCamelModel} instead: its own parts (64 x 64, for
> {@code camel_baby.png}) and animations ({@code CamelBabyAnimation}), drawn at full size and never saddled.

## com.canoestudio.retrofuturetrailsandtales.cherry

### `BlockCherryLeaves`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/BlockCherryLeaves.java`

> Cherry leaves.
>
> <h2>1.20's rules where 1.12.2's differ</h2>
> <ul>
>   <li><b>Decay distance 7.</b> 1.12.2's leaves decay unless a log is within 4; a cherry tree's hanging
>       leaves can be 6 from the nearest log, so these decay only when no log is reachable through
>       leaves within 6 steps (1.20's {@code distance=7}).</li>
>   <li><b>Drops</b> ({@code blocks/cherry_leaves} in 1.20.6): a sapling at 5% (6.25%, 8.33%, 10% with
>       Fortune), 1-2 sticks at 2% (2.2%, 2.5%, 3.3%, 10%), no apples; itself with shears or Silk Touch.</li>
>   <li><b>Falling petals</b> under leaves with no full block below, one time in ten (client).</li>
>   <li><b>Waterlogged</b> ({@link Waterloggable}, as every 1.19+ leaf), with Fluidlogged API; dry without it.
>       Placed by a growing tree into a water source, they keep it.</li>
> </ul>
> Fancy and fast graphics follow vanilla's own leaves, which the game switches with the option.

### `BlockCherrySapling`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/BlockCherrySapling.java`

> The cherry sapling: vanilla's sapling rules (grows in light 9 or more, one random tick in seven, in two
> stages; bone meal works 45% of the time) growing a {@link CherryTree}.

### `BlockPinkPetals`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/BlockPinkPetals.java`

> Pink petals: 1 to 4 petals on the ground, turned to face the player who placed the first.
>
> <ul>
>   <li>Placing more on a block of petals adds one, up to 4 ({@link ItemPinkPetals}).</li>
>   <li>Bone meal adds one; on a full block it drops one petal instead.</li>
>   <li>Drops as many petals as it has.</li>
>   <li>Its outline covers the quadrants its petals fill (1.20.2), in the model's order: for a block
>       facing north, north-west, south-west, south-east, north-east.</li>
> </ul>

### `CherryContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/CherryContent.java`

> Stream C: the cherry wood set, cherry leaves and saplings, and pink petals.
>
> <p>Map colors are 1.20's: cherry planks and stripped wood {@code TERRACOTTA_WHITE}, bark
> {@code TERRACOTTA_GRAY}, leaves {@code COLOR_PINK}. 1.12.2 names those {@link MapColor#WHITE_STAINED_HARDENED_CLAY},
> {@link MapColor#GRAY_STAINED_HARDENED_CLAY} and {@link MapColor#PINK}.

### `CherryTree`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/CherryTree.java`

> 1.20's cherry tree ({@code configured_feature/cherry} in the 1.20.6 jar): a trunk of 7-8 that splits into
> one to three branches, each ending under a wide, flat blossom canopy with leaves hanging from its rim.
>
> <h2>Trunk ({@code cherry_trunk_placer})</h2>
> Base height 7, plus 0-1. Branch count 1, 2 or 3 (equally likely); with 3 the trunk itself goes to the
> top and carries the middle canopy. Each side branch starts 3-4 below the top, runs 2-4 out (one more if
> it starts low), and ends 0-1 below the top, walking toward its end with sideways logs and upright
> ones in the proportion the slope needs. Two side branches leave in opposite directions.
>
> <h2>Canopy ({@code cherry_foliage_placer}: radius 4, height 5, offset 0)</h2>
> Rows around each branch end, from 3 above it down to 1 below: radii 1, 2, 3, 3, 2. Corners are left out,
> the edge of a radius-3 row is thinned (25%), the bottom wide row loses edge leaves (25%), and the two
> lowest rows grow hanging leaves from their rim (1 in 6), each sometimes one longer (1 in 3).
>
> <p>The numbers are the data file's; the placement walks are written from what the two placers produce.
>
> <p>Water: 1.20's {@code replaceable_by_trees} holds {@code water}, so a tree may grow into it. Logs replace it;
> a leaf placed into a water source keeps it ({@code FoliagePlacer.tryPlaceLeaf}), with Fluidlogged API.

### `ItemPinkPetals`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/ItemPinkPetals.java`

> The pink petals item: placed on petals that are not yet full (the clicked block, or the block the
> click would place into), it adds one petal instead of placing a new block.

## com.canoestudio.retrofuturetrailsandtales.cherry.client

### `CherryClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/client/CherryClient.java`

> Client parts of the cherry stream: 1.20's falling cherry petal particle ({@code cherry_leaves}).
>
> <p>The twelve petal sprites ({@code particle/cherry_0..11}) are stitched into the block atlas, which is
> the atlas 1.12.2's particle layer 1 draws from.

## com.canoestudio.retrofuturetrailsandtales.client

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/client/ClientSetup.java`

> Client-only setup. A dedicated server never loads this class: the mod class reaches it through a
> no-argument call, which names no client type.
>
> <ul>
>   <li>A model for every item model request in {@link Content#itemModels()} - by exact name, never by
>       walking the model registry's keys, which some performance mods bake lazily.</li>
>   <li>One model name per multipart block ({@link Content#multipart}).</li>
> </ul>
>
> Streams with client work of their own (renderers, colors, particles) add a class in their own
> {@code <stream>.client} package and one line in {@link #init}.

## com.canoestudio.retrofuturetrailsandtales.common

### `BlockPotted`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/BlockPotted.java`

> A flower pot holding one of this mod's plants (1.13's {@code potted_*} blocks).
>
> <p>1.12.2's pot refuses anything not on its own list, so right-clicking an empty vanilla pot with one
> of our plants is caught by {@link Events} first and the pot becomes this block. Right-clicking it
> empty-handed gives the plant back and leaves an empty vanilla pot (1.14's rule); breaking it drops both.

### `Content`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/Content.java`

> The one way every stream names and registers its blocks and items.
>
> <p>Going through here means a block always gets its translation key, vanilla creative tab and harvest tool
> the same way, and the client always gets a model request for every item: {@code client.ClientSetup}
> registers every entry in {@link #itemModels()} and nothing else, so an item can never end up
> without a model because a stream forgot its client class. It holds names only, never client types,
> so the server loads it safely.
>
> <p>A stream keeps the blocks it registers in its own fields; this class only records what the client
> and the self-test need.

### `Owners`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/Owners.java`

> Who owns a block or item that more than one mod of the family needs (family Rule 1).
>
> <h2>The rule</h2>
> Content belongs to the mod for the update it first shipped in. When the owner is installed this mod
> registers nothing for it and uses the owner's; when it is not, this mod registers its own copy under its
> own id, with the same states and metadata, so the owner can later rename it in place. Backport Core's
> {@link BlockOwnership} keeps the table; this class adds the family's mod ids and lookups by registry
> name that never link against another mod's classes.

### `Vibrations`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/Vibrations.java`

> 1.20's {@code gameEvent} calls, on Backport Core's shared game events: what this mod's blocks and mobs post,
> heard by every backport's sculk sensors, wardens and allays. Nothing happens unless some backport has game
> events on.

## com.canoestudio.retrofuturetrailsandtales.common.wood

### `AxeStripping`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/wood/AxeStripping.java`

> Right-clicking one of this mod's logs with an axe strips it (1.13's rule), keeping its axis.
>
> <p>Only for this mod's own blocks: other mods' stripping handlers look up their own logs, so the
> handlers never compete for the same block. Streams add their pairs with {@link #add}.

### `SignTile`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/wood/SignTile.java`

> This mod's wood sign tile, saved as {@code retrofuturetrailsandtales:sign}. Backport Core's {@link WoodSign} draws and places it; the
> class is ours so the saved id stays ours.

## com.canoestudio.retrofuturetrailsandtales.effectparticles

### `EffectParticles`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/effectparticles/EffectParticles.java`

> 1.20.5's effect particles (24w03a): "Status effect particle colors are no longer blended into one particle color.
> All active visible status effect particles are rendered separately. Emission frequency was lowered."
>
> <h2>1.20.6</h2>
> {@code LivingEntity.updateSynchronizedMobEffectParticles} syncs a list, one particle per visible effect ({@code
> MobEffect.createParticleOptions}: {@code entity_effect} in the effect's color, alpha 255, or {@code
> floor(38.25)} = 38 for an ambient one), and whether every visible effect is ambient ({@code
> areAllEffectsAmbient}). Each tick {@code tickEffects}, on the client, draws one chance in 4 (15 while invisible,
> five times less when all are ambient) of one particle, picked at random from the list, at a random point of the
> body.
>
> <h2>Here</h2>
> 1.12.2 syncs one blended color ({@code POTION_EFFECTS}) and one ambient flag. The server sends each tracked
> entity's list in a packet of its own ({@link EffectParticlesMessage}, packet 90) when it changes, to a player who
> starts tracking the entity, and to a player for themselves on log-in, respawn and dimension change. On the client,
> patch P3 hands {@code EntityLivingBase.updatePotionEffects}' blended color to {@link #effectColor}, which draws
> 1.20.6's particle and answers 0 (so 1.12.2 draws nothing) for an entity the server sent a list for, while
> {@link #active}. Off, or for an entity no list came for (a server without this mod), 1.12.2's swirl is drawn.
>
> <p>Tricky Trials draws its four 1.21 effects (wind charged, weaving, oozing, infested) with their own particles,
> on 1.21's same roll. They stay in the list (so the pick is among all visible effects, as 1.21's), sent with alpha 0:
> a pick that lands on one is left to Tricky Trials.

### `EffectParticlesMessage`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/effectparticles/EffectParticlesMessage.java`

> Packet 90 (block 90-94, effect particles): one entity's effect particles, 1.20.6's {@code DATA_EFFECT_PARTICLES}
> and {@code DATA_EFFECT_AMBIENCE_ID}. Server to client. The handler runs on the client thread through {@code
> effectparticles.client.EffectParticlesClient}, named only inside a method body.

## com.canoestudio.retrofuturetrailsandtales.effectparticles.client

### `EffectParticlesClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/effectparticles/client/EffectParticlesClient.java`

> Client side of 1.20.5's effect particles: keeps the lists the server sends, and draws one particle as 1.20.6's
> {@code SpellParticle.MobEffectProvider} does ({@code entity_effect}: 1.12.2's spell particle, given the color and
> alpha after it is made, so its speed is 1.20.6's (1, 1, 1) and not the color, as 1.12.2's {@code mobSpell} takes it).

## com.canoestudio.retrofuturetrailsandtales.hangingsign

### `BlockChain`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/BlockChain.java`

> 1.16's chain, Nether Update's block (family Rule 1): registered only when no installed mod provides one,
> for the hanging sign recipe. Its states are 1.16's: {@code axis} x, y, z, in 1.12.2's pillar metadata (y 0,
> x 4, z 8). Nether Update's copy must match, so the owner can rename ours in place. It is {@link Waterloggable}
> as 1.16's and Nether Update's are; the water is Fluidlogged API's (not a block state property), so no state
> changes, and without Fluidlogged API it is dry.
>
> <p>Numbers are 1.16's: hardness 5, blast resistance 6, metal map color, 3/16 thick, chain sounds.

### `BlockHangingSign`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/BlockHangingSign.java`

> Hanging signs: {@link Ceiling} hangs under a block, {@link Wall} hangs from a bracket on a wall.
>
> <p>Both extend {@link BlockSign}, so editing, commands in sign text and every {@code instanceof} check
> work as for any sign; they are not {@code BlockStandingSign}/{@code BlockWallSign}, whose support rules
> (a block below, a block behind) are not these.
>
> <p>Both are {@link Waterloggable}, as 1.20's {@code CeilingHangingSignBlock} and {@code WallHangingSignBlock}
> are (with Fluidlogged API; dry without it). One that loses its support drops and leaves its water.

### `HangingSignContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/HangingSignContent.java`

> Stream H: hanging signs for every wood in the game, and the chain they hang from when no mod adds one.
>
> <p>Recipe (1.20): 2 chains over 6 stripped logs make 6 hanging signs, each wood its own; see
> {@link HangingWood#log()} for which stripped log each wood takes.

### `HangingWood`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/HangingWood.java`

> Every wood 1.20 gives a hanging sign, and where its stripped log comes from (family Rule 2: hanging signs
> are 1.20's, so this mod adds them for other mods' woods too).
>
> <p>A wood whose mod is not installed (crimson and warped without Nether Update, mangrove without Wild
> Update) or whose stream is switched off (cherry, bamboo) gets no hanging sign at all.

### `ItemHangingSign`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/ItemHangingSign.java`

> A hanging sign item, placing 1.20's way.
>
> <ul>
>   <li>Clicking the underside of a block hangs a ceiling sign under it.</li>
>   <li>Clicking a side of a block puts a wall hanging sign against it, its board turned to face the
>       player; failing that, a ceiling sign if the block above the new spot holds one.</li>
>   <li>Clicking a top face hangs a ceiling sign there only if the block above holds it: hanging signs
>       never stand on the ground.</li>
>   <li>A ceiling sign under a block without a full bottom face, or placed while sneaking, hangs by a V of
>       chains ({@code attached}) and turns to any of 16 directions; otherwise it turns to the nearest of 4.</li>
> </ul>
> Burns for 800 ticks; stacks to 16; opens the sign editor once placed.

### `TileHangingSign`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/TileHangingSign.java`

> A hanging sign's tile: vanilla's sign tile (so editing and the sign packets work unchanged) plus whether
> a ceiling sign hangs by a V of chains ({@code attached}), which its metadata has no room for. Saved, and
> sent with the sign's update packet, which is its whole save.

## com.canoestudio.retrofuturetrailsandtales.hangingsign.client

### `HangingSignRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/client/HangingSignRenderer.java`

> Draws hanging signs with 1.20's model ({@code HangingSignRenderer}): a 14x10x2 board, two pairs of
> crossed chains (or one V of chains when attached), and for wall signs a 16x2x4 plank bracket; the wood's
> {@code entity/signs/hanging/<wood>.png} (64x32). Text: four lines 9 apart, 0.9 of a sign's scale, up to
> 60 pixels wide, in the board's middle.

## com.canoestudio.retrofuturetrailsandtales.heads

### `BlockPiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/BlockPiglinHead.java`

> The piglin head, standing and on a wall, as one block the way 1.12.2's skull is one block: {@link #FACING}
> is {@code up} for a standing head (its 16-step rotation is in {@link TilePiglinHead}) or the direction a
> wall head looks.
>
> <p>1.20's {@code SkullBlock}/{@code PiglinWallSkullBlock}: strength 1, stone sounds, destroyed by pistons,
> the piglin's wider shape (10 x 8 x 10 standing, 10 x 8 x 8 on a wall), no occlusion.

### `HeadsContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/HeadsContent.java`

> Stream Hd: the piglin head and mob heads on note blocks.
>
> <ul>
>   <li>{@link BlockPiglinHead} / {@link ItemPiglinHead}: standing and wall piglin head, worn on the head;
>       its ears flap while it is powered, or worn by a walking mob (client).</li>
>   <li>A piglin - Nether Update's, found by its registry name - killed by a charged creeper's explosion
>       drops one ({@link #onDrops}), once per creeper, as every 1.12.2 head drop is.</li>
>   <li>{@link NoteBlockHeads}: a head on a note block plays its mob's sound.</li>
>   <li>A dispenser puts the piglin head on the mob or armor stand in front of it, or fails (1.20).</li>
> </ul>

### `ItemPiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/ItemPiglinHead.java`

> The piglin head item: placed as 1.12.2's {@code ItemSkull} places a head (standing on a top face, turned
> to the player in 16 steps; on a wall facing out of it), and worn in the head slot.

### `NoteBlockHeads`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/NoteBlockHeads.java`

> 1.20's mob heads on note blocks, for 1.12.2's own note block.
>
> <p>A head on top of a note block makes it play that mob's sound instead of a note (1.20's
> {@code NoteBlockInstrument} mob-head instruments: pitch 1, volume 3, record category, no note particle):
> skeleton, wither skeleton, zombie, creeper, ender dragon, piglin. A player head is an instrument too, but
> with no sound of its own (1.20 reads one from the head's {@code note_block_sound}, which 1.12.2's heads
> cannot carry), so it plays nothing. 1.12.2's note block plays nothing at all with a block above it, so
> every case here is added, none replaced:
> <ul>
>   <li><b>Using it</b> (right click): vanilla still tunes it; the head's sound plays.</li>
>   <li><b>Hitting it</b> (survival left click): the head's sound plays.</li>
>   <li><b>Powering it</b>: note blocks with a head on top are tracked per world (found when a chunk loads
>       and when a head or note block is placed) and the head's sound plays on each rising edge of power,
>       read at the end of the world tick - 1.20's {@code POWERED} property, kept here instead of in the
>       block state.</li>
>   <li><b>Placing a head</b>: a head item used on a note block's top face goes on it without sneaking
>       (1.20's {@code note_block_top_instruments} tag: the note block skips its own use).</li>
> </ul>

### `TilePiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/TilePiglinHead.java`

> A piglin head's rotation (standing heads, 16 steps, as 1.12.2's {@code TileEntitySkull} keeps it) and its
> powered animation.
>
> <p>1.20.2's {@code SkullBlockEntity.animation}: on the client, while the head is powered, the animation
> counter runs one step a tick (the ears flap); unpowered it stops where it is. Only the client ticks it,
> as 1.20's ticker exists only client-side.

## com.canoestudio.retrofuturetrailsandtales.heads.client

### `LayerPiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/client/LayerPiglinHead.java`

> A worn piglin head, drawn where 1.12.2's {@code LayerCustomHead} draws a worn skull (its skull branch, line
> for line), with the wearer's walk animation driving the ears as 1.20's {@code CustomHeadLayer} does.
>
> <p>Added beside every {@code LayerCustomHead}, on the same head part; the item renderer draws nothing
> for the worn stack, so the generic worn-item path that layer takes for a non-skull item shows nothing.

### `ModelPiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/client/ModelPiglinHead.java`

> 1.20's {@code PiglinHeadModel}: the piglin's head from {@code PiglinModel.addHead} (64 x 64 texture), with
> the ears flapping by the animation value.

### `RenderPiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/client/RenderPiglinHead.java`

> The piglin head drawn as 1.20's {@code SkullBlockRenderer.renderSkull} draws it, in 1.12.2's skull
> renderer's GL setup: standing at the block's center, or on a wall a quarter block out from it, the
> powered animation passed to the ears.

无类级注释：`HeadsClient`

## com.canoestudio.retrofuturetrailsandtales.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/lookfeel/LookAndFeel.java`

> Stream Lf: 1.20's look and feel, the changes 1.20 to 1.20.6 made beyond their content. Backport Core owns every
> piece only one version can have at a time (the panorama, the splash list, the title logo, the loading screen, the
> options screens, the F3 keys) and shows the newest installed version's; this class declares 1.20 to 1.20.5 installed
> and hands Core what is this mod's own.
>
> <ul>
>   <li>1.20 (23w14a): the cherry grove panorama and 1.20.6's {@code panorama_overlay.png};</li>
>   <li>1.20's menu music (23w17a): A Familiar Room, Bromeliad, Crescent Dunes and Echo in the Wind join the title
>       screen's pool, and 1.19's Aerie, Firebugs and Labyrinthine leave it. A Familiar Room also joins the game
>       music (client side, {@code ModConfig.lookAndFeel.gameMusic});</li>
>   <li>the brushing arm pose (client side, {@code lookfeel.client.BrushPose}).</li>
> </ul>
> The rest of 1.20.x's look and feel is Backport Core's own since Core 1.4.7 ({@code presentation.versions.Look120}:
> the title logo, Minceraft and "Java Edition", the splashes, vanilla's text, the window icon, Ctrl + scroll GUI Scale,
> F3 + 1 and F3 + 2, Menu Background Blur and {@code menu_background.png}, the 1.20.5 loading and dimension-change
> screens, the shield arm and Ctrl + pick block), so that any 1.20 or later backport has it. With
> {@code lookAndFeel.enabled} off this mod declares no 1.20 version, so those stay off too unless a newer backport
> is installed.

## com.canoestudio.retrofuturetrailsandtales.lookfeel.client

### `BrushPose`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/lookfeel/client/BrushPose.java`

> 1.20's third-person brushing pose ({@code HumanoidModel.ArmPose.BRUSH}), on Backport Core's player model hook (Core's
> patch P3, run after 1.12.2's own angles): {@code arm.xRot = arm.xRot * 0.5 - PI / 5}, {@code yRot = 0}. 1.12.2 draws
> a used brush as any held item ({@code ITEM}: {@code * 0.5 - PI / 10}). 1.20.5's shield arm is Backport Core's since
> Core 1.4.7.

### `GameMusicPack`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/lookfeel/client/GameMusicPack.java`

> 1.20 (23w17a) put A Familiar Room in {@code music.game}, the music of every overworld biome. A built-in pack
> serves one file, {@code minecraft:sounds.json}, which the game merges with every other pack's: its {@code
> music.game} lists the one track and replaces nothing, so 1.12.2's tracks and any other mod's or resource pack's
> stay (and the creative music, which includes the game music, gains it too). The file sits outside {@code assets/}
> so it is read only while {@code lookAndFeel.gameMusic} is on.

### `LookClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/lookfeel/client/LookClient.java`

> Stream Lf's client side: A Familiar Room in the game music ({@link GameMusicPack}) and the brushing arm pose
> ({@link BrushPose}). The rest of 1.20's look that is drawn or pressed (the F3 chart keys, Ctrl + scroll GUI Scale,
> the window icon, 1.20.5's loading and dimension-change screens and shield arm) is Backport Core's since Core 1.4.7
> ({@code presentation.versions.client.Look120Client}).

## com.canoestudio.retrofuturetrailsandtales.mechanics

### `BlockSounds`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/BlockSounds.java`

> The 1.20.x sound and color swaps of existing things:
> <ul>
>   <li>1.20.2 (23w31a): jukeboxes and tripwire hooks use wood sounds, levers, repeaters and comparators stone
>       sounds (1.12.2: the other way round).</li>
>   <li>1.20.2 (23w31a): sponges and wet sponges get their own sounds ({@code SoundType.SPONGE} and
>       {@code WET_SPONGE}; 1.12.2: grass), and a sponge soaking up water plays {@code block.sponge.absorb}
>       ({@code SpongeBlock.tryAbsorbWater}). The wet state's sound is picked by the method P15 adds to
>       {@code BlockSponge}.</li>
>   <li>1.20.5 (24w10a): cobwebs get their own sounds ({@code SoundType.COBWEB}; 1.12.2: stone).</li>
>   <li>1.20 (23w12a): Wither's color is 7561558 (1.12.2: 3484199), the color of its particles.</li>
> </ul>
> The sound types and the color are set on the vanilla objects when the game starts and again whenever the setting
> changes, so turning it off puts back 1.12.2's.

### `BugFixes`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/BugFixes.java`

> 1.20.x's fixes to old behavior, all behind {@code mechanics.bugFixes}:
> <ul>
>   <li>falling blocks (anvils, dripstone) hurt only living things, not items and experience orbs (1.20, P22);</li>
>   <li>a held barrier's particles show at every Particles setting (1.20.3, P23, client);</li>
>   <li>chorus fruit plays its teleport sound once, where the eater lands, for everyone (1.20.3, P24);</li>
>   <li>tamed wolves do not attack an armor stand their owner hits (1.20.5, P25);</li>
>   <li>a shulker box updates observers as its lid starts and stops moving (1.20.2);</li>
>   <li>armor stands breathe underwater, so they make no bubbles (1.20.3);</li>
>   <li>slime spawners spawn slimes anywhere, not only in slime chunks and swamps (1.20.3);</li>
>   <li>wet wolves are shaded by the shake alone, not also by the light (1.20.5, {@code RenderWolfVariant});</li>
>   <li>projectiles keep their owner through portals (1.20.3).</li>
> </ul>

### `DyeRecipes`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/DyeRecipes.java`

> 1.20's re-dyeing (23w12a): {@code dye_<color>_wool}, {@code dye_<color>_bed} (one dye and one of any other color)
> and {@code dye_<color>_carpet} (one dye in the middle of eight of any other colors, mixed), in place of 1.12.2's
> white-only recipes, which stay (they give the same). The dye is the color's ore name, as 1.12.2's other dye recipes
> take any mod's dye.

### `EnchantingTables`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/EnchantingTables.java`

> 1.20's enchanting table (23w12a, MC-2474), patch P13. 1.20's {@code EnchantingTableBlock.isValidBookShelf}: a
> bookshelf at one of the 32 places two blocks out (rows y 0 and 1) counts when the one block halfway to it, at the
> shelf's own height ({@code offset / 2}, rounded toward zero), is in {@code #enchantment_power_transmitter}
> ({@code #replaceable}: air, water, lava, grass, ferns, dead bushes, vines, fire, snow layers, structure voids and
> the like). 1.12.2 asks for air in both rows of the ring next to the table, by eight directions.

### `MechanicsHooks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/MechanicsHooks.java`

> The smaller 1.20.x rules: the shield's facing (P9), Jump Boost on slimes (P11), chorus fruit and fall distance,
> named arrows (with P12). Each hook checks its own setting, so with it off the game behaves as 1.12.2.

### `MeleeReach`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/MeleeReach.java`

> 1.20.2's mob melee reach (23w31a), patch P8. 1.12.2's {@code EntityAIAttackMelee} hits when the squared distance from
> the attacker's feet to the target's feet is at most {@code getAttackReachSqr} ({@code (2 * width)^2 + target width}):
> a wide mob reaches far (an iron golem nearly three blocks, through a wall), and the height of either mob never counts.
> 1.20.2's {@code Mob.isWithinMeleeAttackRange} instead asks whether the attacker's box, widened by
> {@code sqrt(2.04) - 0.6} to each side and not at all up or down (joined with its mount's box when riding), touches
> the target's hitbox (its box, cut off below the point it sits at when riding: {@code LivingEntity.getHitbox}), and
> {@code MeleeAttackGoal.canPerformAttack} also needs the attacker to see the target.
>
> <p>The patch hands every {@code checkAndPerformAttack} (vanilla's and each override in a class that extends
> {@code EntityAIAttackMelee} or {@code EntityAIZombieAttack}) a distance that answers 1.20.2's question against the
> method's own reach: well inside the reach when the target is in range and seen, just beyond it otherwise. Every
> comparison the method makes then follows 1.20.2, and overrides that use the reach for something else (the polar
> bear's warning, within twice the reach) keep the real distance when it is larger.

### `NewGameRules`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/NewGameRules.java`

> The game rules 1.20.2 to 1.20.5 added, where 1.12.2 has the behavior they control, and 1.20.2's
> {@code randomTickSpeed} for snow and ice. Added to each world's rules when it loads (an existing value is kept);
> with the setting off they are not added and every hook gives 1.12.2's answer.
> <ul>
>   <li>{@code enderPearlsVanishOnDeath} (1.20.2, true): P17. False keeps a dead player's thrown pearls flying.</li>
>   <li>{@code projectilesCanBreakBlocks} (1.20.3, true): whether a projectile shatters a decorated pot (the only
>       block it breaks in this mod; other backports may read it with {@link #projectilesCanBreakBlocks}).</li>
>   <li>{@code playersNetherPortalDefaultDelay} (1.20.3, 80) and {@code playersNetherPortalCreativeDelay} (1.20.3, 0):
>       P18, the ticks a player stands in a portal before it takes them, at least 1.</li>
>   <li>{@code spawnChunkRadius} (1.20.5, 2, 0 to 32): the spawn chunks' radius ({@link SpawnChunks}), read from the
>       overworld's rules.</li>
>   <li>{@code randomTickSpeed} (1.20.2, 23w31a): P19. 1.20.2's {@code ServerLevel.tickChunk} tries
>       {@code randomTickSpeed} times per chunk, each with a 1 in 48 chance (1.12.2: once, 1 in 16, whatever the
>       rule), to freeze water, lay snow or fill a cauldron.</li>
> </ul>

### `SpawnChunks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/SpawnChunks.java`

> 1.20.5's spawn chunks (24w03a's {@code spawnChunkRadius}, default 2), patch P10. 1.12.2 keeps every chunk whose
> center is within 128 blocks of the world spawn loaded (17 by 17 chunks, {@code World.isSpawnChunk}, asked by
> {@code WorldProviderSurface.canDropChunk}) and prepares 25 by 25 chunks when the server starts
> ({@code MinecraftServer.initialWorldChunkLoad}). 1.20.5 keeps the chunks within {@link #radius} chunks of the
> spawn's chunk (5 by 5) and prepares that same area.
>
> <p>{@link #radius} is the one value: 1.21.9 removed spawn chunks entirely, and Tricky Trials Backport, when it is
> installed, sets it to 0, which keeps none and prepares none.

无类级注释：`SmallTweaks`

## com.canoestudio.retrofuturetrailsandtales.mechanics.client

### `BatAnimations`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/client/BatAnimations.java`

> 1.20.6's bat animations ({@code BatAnimation}, new in 1.20.3), keyframe for keyframe. Generated by
> {@code tools/mechanics/bat_animations.py}; do not edit by hand.

### `ModelBat120`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/client/ModelBat120.java`

> 1.20.3's {@code BatModel} (23w43a, reshaped to Bedrock's in 23w44a): the same parts, cubes, texture offsets (32 x 32)
> and pivots, posed by 1.20.3's keyframe animations, flying or resting. A resting bat's head follows its look
> ({@code applyHeadRotation}); the animations turn it and the body upside down.
>
> <p>1.20.3's {@code Bat.setupAnimationStates} switches the two animations' clocks each tick by
> {@code isResting}; 1.12.2's bat has no clocks, so this keeps them per bat on the client.

无类级注释：`MechanicsClient`

## com.canoestudio.retrofuturetrailsandtales.migrate

### `FutureMcPairs`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/migrate/FutureMcPairs.java`

> This mod's entries in Backport Core's tables for the other mod that adds some of the same blocks ({@code futuremc},
> 0.2.21), so a world can move over and duplicates stay out of sight (Rule 3). Quiet compat: no user-facing text
> names that mod.
>
> <h2>What it has of ours</h2>
> Nothing of 1.20: no cherry or bamboo wood, hanging signs, chiseled bookshelf, archaeology, sniffer, camel,
> armadillo, wolf armor, smithing templates or piglin head (read from its 0.2.21 registry classes, {@code FBlocks},
> {@code FItems}, {@code FEntities}). What it shares is the copies this mod makes of other family mods' blocks when
> their owners are absent:
> <ul>
>   <li>the six stripped logs and six stripped woods (Village &amp; Pillage's; Update Aquatic copies them too);</li>
>   <li>{@code bamboo}, the plant (Village &amp; Pillage's): its {@code thick} and {@code mature} are our {@code
>       age} and {@code stage}, counted, as Village &amp; Pillage declares; its item is the block's;</li>
>   <li>{@code chain} (Nether Update's), vertical only in that mod;</li>
>   <li>{@code smithing_table} (Village &amp; Pillage's), for the smithing stream's copy: its {@code facing} has nothing
>       to go to, as Village &amp; Pillage declares. A pair only once that copy registers.</li>
> </ul>
> Each pair counts only while both halves exist: with an owner installed this mod registers no copy, and the owner's
> own pairs take over.
>
> <p>Its axe turns vanilla's logs into its own stripped logs before this mod's stripping is asked (its handler runs at
> normal priority, this mod's at low). With ours kept, this mod strips first, so a stripped log is the visible one.
>
> <p>Metadata meanings: {@code migration/futuremc_states.json} ({@code tools/futuremc/states.py}), the owners' recorded
> entries.

## com.canoestudio.retrofuturetrailsandtales.misc

### `DeathMessages`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/misc/DeathMessages.java`

> 1.20's two new damage types (23w06a moved damage to data; {@code generic_kill} and {@code outside_border} are
> 1.20's), as death messages: {@code /kill} kills with {@code genericKill} ("%1$s was killed")
> instead of {@code outOfWorld} ("fell out of the world"), and the world border hurts with {@code outsideBorder}
> ("%1$s left the confines of this world") instead of {@code inWall} ("suffocated in a wall").
>
> <p>The damage itself is left alone. 1.12.2 tests {@code source == DamageSource.OUT_OF_WORLD} by identity wherever
> 1.20.6 tests the {@code bypasses_invulnerability} and {@code bypasses_resistance} tags that {@code generic_kill}
> is in (the Invulnerable flag, a player's respawn invulnerability, a spawning wither, Resistance), and other mods test
> it to let {@code /kill} through their own immunities; a new source would fail all of those. So {@code /kill} still
> hurts with {@code OUT_OF_WORLD} and the border with {@code IN_WALL}, and only the combat tracker's record of that hit,
> which every death message is made from, gets the new source. That record is made inside the same
> {@code attackEntityFrom} call, after {@link LivingAttackEvent}: the event arms the entity's combat list, the list's
> next entry of the expected source (in the same tick) takes the new one. The record also decides 1.12.2's "fell"
> messages: an {@code OUT_OF_WORLD} entry counts as the longest fall, which 1.20.6 keeps for {@code out_of_world}
> only ({@code always_most_significant_fall}), so a {@code /kill} after a fall is "was killed" in both.
>
> <p>Recognized as vanilla's own calls: {@code /kill} is {@code EntityLivingBase.onKillCommand}'s
> {@code OUT_OF_WORLD} with {@code Float.MAX_VALUE} (void damage is 4); the border is
> {@code EntityLivingBase.onEntityUpdate}'s {@code IN_WALL} hit of a player that is not inside an opaque block, is
> outside the border, and gets exactly the border's damage for its distance ({@code max(1, floor(-d * perBlock))}).

### `StepSounds`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/misc/StepSounds.java`

> 1.20's step sounds for players (patch P2, 1.20.6's {@code Player.playStepSound} and {@code Entity}'s
> {@code getPrimaryStepSoundBlockPos}, {@code playCombinationStepSounds}, {@code playMuffledStepSound}): with a
> {@code #combination_step_sound_blocks} block on top of the one walked on (carpets, moss carpet, snow, nether sprouts
> and the roots) both play, the top one at 0.15 of its volume and the one below muffled (0.05, pitch 0.8); with an
> {@code #inside_step_sound_blocks} block there (powder snow, sculk vein, glow lichen, lily pad, small amethyst bud,
> pink petals) only that one plays. 1.12.2 played the block below a carpet, and only snow layers on top.
>
> <p>Other mods' copies of the tagged blocks match by their modern id as the registry path (Caves &amp; Cliffs' moss
> carpet, Nether Update's sprouts and roots ...). Every entity that is not a player goes to its own
> {@code playStepSound}, as in 1.20.6.

## com.canoestudio.retrofuturetrailsandtales.music

### `BiomeMusic`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/music/BiomeMusic.java`

> 1.20's biome music (as 1.20.6 has it): Aaron Cherof's Bromeliad, Crescent Dunes and Echo in the Wind, with Left to
> Bloom and the older tracks, by biome. 1.20.6's {@code Minecraft.getSituationalMusic} plays a biome's
> {@code music.overworld.<biome>} wherever the game music would play.
>
> <p>The table is 1.20.6's {@code sounds.json}, track for track (weights and volumes included). The tracks come from
> the mods that ship them: 1.12.2's own (by their old file names), this mod's, Caves &amp; Cliffs Backport's 1.18
> tracks and Wild Update Backport's swamp tracks; a track whose mod is absent is left out of the list
> ({@code music.client.BiomeMusicPack} writes the sound list at load).
>
> <p>1.20 also rewrote the lists of 1.18's eight music biomes (meadow, grove, the peaks, the slopes, lush and
> dripstone caves). Caves &amp; Cliffs owns those regions and chooses where they play; this mod's "1.20" music step,
> which runs after its "1.18" one, swaps each for 1.20's list ({@code music.client.BiomeMusicClient}). Swamp and deep
> dark music are 1.19's, Wild Update's.
>
> <p>26.2 added fingerspit's Ebb, Home, Memories, Nightly and Shores to 17 of these lists (26.3's {@code sounds.json},
> weight 2, volume 0.4, but Nightly at full volume in the dripstone caves, as vanilla has it). Game Drops Backport
> ships those tracks, so they join the lists only with it installed ({@link #ADDED_26_2}). 26.2's eighteenth, Ebb in
> the swamp, has no list here: swamp music is 1.19's.
>
> <p>No client types: the self-test reads the table and the biome mapping on a server.

## com.canoestudio.retrofuturetrailsandtales.music.client

### `BiomeMusicClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/music/client/BiomeMusicClient.java`

> Client side of 1.20's biome music: Backport Core's "1.20" music step, and the built-in pack that writes the
> biomes' sound lists ({@link BiomeMusicPack}).
>
> <p>The step follows the last line of 1.20.6's {@code Minecraft.getSituationalMusic},
> {@code biome.getBackgroundMusic().orElse(Musics.GAME)}: only where the game music would play (not flying in
> creative, not under water, not in the Nether or the End or a dimension with its own music, all of which the steps
> before it chose), the biome at the player's feet gives its music, 10 to 20 minutes apart and never cutting off a
> track already playing ({@code Musics.createGameMusic}). Where Caves &amp; Cliffs' "1.18" step chose one of 1.18's
> eight biomes, the same biome's 1.20 list plays instead.

### `BiomeMusicPack`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/music/client/BiomeMusicPack.java`

> A built-in pack serving one more {@code retrofuturetrailsandtales:sounds.json}, which the sound handler merges with
> the mod's own: the music biomes' lists, written when read from the tracks installed ({@link BiomeMusic#soundsJson}),
> so a list never names a file that is not there.

## com.canoestudio.retrofuturetrailsandtales.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/network/NetworkHandler.java`

> The mod's one network channel.
>
> <h2>Packet ids</h2>
> Each stream owns a block of five ids (see {@code docs/PLAN.md}) and registers its packets here, inside
> its own block, so two streams can never pick the same number and merges stay mechanical:
>
> <pre>
>   0-4   common          30-34 signs              60-64 smithing
>   5-9   cherry          35-39 chiseledBookshelf  65-69 armadillos
>   10-14 bamboo          40-44 archaeology        70-74 wolves
>   15-19 boats           45-49 structures         75-79 calibratedSculkSensor
>   20-24 cherryGrove     50-54 sniffer            80-84 heads
>   25-29 hangingSigns    55-59 camels             85-89 misc
>                                                 90-94 effectParticles
> </pre>
>
> <p>The channel name is short because Forge caps channel names at 20 characters, one fewer than the
> mod id.

## com.canoestudio.retrofuturetrailsandtales.presentation1205

### `ChunkFailures`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/ChunkFailures.java`

> 1.20.5's chunk toasts, the part that finds the failures: 1.20.6's {@code ChunkMap} calls {@code
> MinecraftServer.reportChunkLoadFailure / reportChunkSaveFailure} (which only the integrated server answers, with
> the toast) wherever it catches a chunk that cannot be read or written. 1.12.2 catches the same failures and only
> logs them, so an appender on the loggers of those catch blocks hears every one, as it happens, on the thread that
> caught it:
>
> <table>
>   <tr><th>logger</th><th>line</th><th>where 1.12.2 writes it</th><th>chunk</th></tr>
>   <tr><td>FML</td><td>"Unhandled exception loading chunk:", then the {@code QueuedChunk}'s text</td>
>       <td>Forge's chunk loading threads, for every chunk read from disk while playing</td><td>the QueuedChunk</td></tr>
>   <tr><td>AnvilChunkLoader</td><td>"Failed to save chunk"</td><td>the file IO thread (writing a region file) or
>       the server thread (turning a chunk into NBT)</td><td>{@code chunksBeingSaved}, or patch P4's</td></tr>
>   <tr><td>ChunkProviderServer</td><td>"Couldn't load chunk" / "Couldn't save chunk ..."</td><td>the server thread
>       </td><td>patch P4's</td></tr>
> </table>
> Patch P4 hands this class the chunk {@code ChunkProviderServer.saveChunkData} and {@code loadChunkFromFile} are
> working on, on their first line, since those log lines name no chunk. Failures that are an {@link Error} are not
> reported, as 1.20.6 crashes on those instead.
>
> <p>The appender is installed only on a client (1.20.6's dedicated server reports nothing), and by the self-tests.

### `LowDiskSpaceTicker`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/LowDiskSpaceTicker.java`

> When 1.20.6's integrated server looks at the disk: {@code IntegratedServer.saveEverything} ends with {@code
> warnOnLowDiskSpace}, and the server saves everything on its autosave (every 6000 ticks, {@code
> computeNextAutosaveInterval} at 20 ticks a second, counted only while the game runs), on {@code /save-all}, and when
> the game pauses (the pause is the client's, {@code Presentation1205Client}). 1.12.2 autosaves every 900 ticks; the
> toast keeps 1.20.6's cadence rather than following 1.12.2's saves.
>
> <p>Registered by the client only: a dedicated server shows nothing, as 1.20.6's.

### `Presentation1205`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/Presentation1205.java`

> Stream presentation1205: 1.20.5's world warnings and its new language, each on its own config option and only while
> Backport Core's newest installed version is 1.20.5 or later.
>
> <ul>
>   <li>Chunk toasts (24w03a): in singleplayer a red "Failed to load chunk at [x, z]" or "Failed to save chunk at
>       [x, z]" toast, "See log for more details" ({@link ChunkFailures}, which watches the log lines 1.12.2 writes when
>       it catches those failures, and patch P4 for the chunk the server thread is handling);</li>
>   <li>low disk space (24w03a): opening a singleplayer world with under 64 MB free on its drive shows "Warning! Low
>       disk space!" (Continue / Back), and the game's saves and chunk failures show "Low disk space!" while that
>       lasts ({@link DiskSpace}, {@link LowDiskSpaceTicker});</li>
>   <li>the Failed to Load World screen (24w05a, {@code RecoverWorldDataScreen}): a world whose {@code level.dat}
>       cannot be read is listed as 1.20.5 lists it and opens that screen, with Attempt to Restore from
>       {@code level.dat_old} (client side);</li>
>   <li>Viossa (24w06a), {@code vp_vl}, in the language list, with 1.20.6's text (client side).</li>
> </ul>
> The new keys' text, in the family's languages and Viossa, is in {@code vanilla_text_1205/}, which Core composes into
> vanilla's language files ({@code tools/presentation1205/generate.py}).

无类级注释：`DiskSpace`

## com.canoestudio.retrofuturetrailsandtales.presentation1205.client

### `LevelData`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/LevelData.java`

> A world folder's {@code level.dat} and {@code level.dat_old} as 1.20.6's {@code LevelStorageAccess} reads them:
> {@link #issue} is what {@code getSummary(getDataTag())} / {@code getDataTagFallback()} throw (1.12.2's terms: the
> file read with {@code Files.newInputStream}, gzip NBT, its {@code Data} through the data fixer into a {@code
> WorldInfo}), and {@link #restoreFromOld} is {@code restoreLevelDataFromOld}.

### `Presentation1205Client`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/Presentation1205Client.java`

> Stream presentation1205, client side: the toasts (1.20.6's {@code SystemToast.onLowDiskSpace}, {@code
> onChunkLoadFailure}, {@code onChunkSaveFailure}, called the way {@code IntegratedServer} calls them), the world list
> and its checks ({@link WorldListHandler}, {@link WorldOpening}), the pause check of {@link LowDiskSpaceTicker} and
> Viossa ({@link ViossaPack}).

### `RecoverWorldDataScreen`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/RecoverWorldDataScreen.java`

> 1.20.5's {@code RecoverWorldDataScreen} (24w05a), as 1.20.6 has it: "Failed to load world", the folder's issues
> (the state of level.dat and of level.dat_old: their time and what reading them threw), Report a Bug, Attempt to
> Restore (only when level.dat fails and level.dat_old reads; otherwise its tooltip says "No state to recover from
> available") and Back, in one centered column with 8 pixels between rows.
>
> <p>Attempt to Restore makes a backup first (Backport Core's {@link WorldBackups#backup}, 1.13's Make Backup) and
> shows the backup toast, then moves level.dat aside as {@code level.dat_corrupted_<date>} and level.dat_old into its
> place: "Recovery done" / "Recovery was successful!" (Continue opens the world, Back goes back), or "Failed to recover
> from previous state.".

### `SystemToast1205`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/SystemToast1205.java`

> This stream's system toasts. With Backport Core 1.4.5 or later they go to Core's {@code SystemToasts}, the family's
> one drawer (the same toast in Core's slots, with the newest installed version's look); with Core 1.4.4 this class
> draws them itself, as below.
>
> <p>1.20.6's {@code SystemToast} for this stream's toasts: as wide as its text (at least 160), the background drawn in
> rows from the 160 by 32 system toast, yellow title (or the title's own color) and white message, shown 5 seconds (10
> for low disk space), and {@code addOrUpdate} restarting a shown toast with new text.
>
> <p>1.12.2's toast list slides every toast in and out by 160 pixels; a wider toast moves itself the rest of the way,
> so it slides by its own width as 1.20.6's {@code ToastComponent} does. 1.12.2 has no Notification Time option, so the
> time is 1.20.6's default.

### `ViossaPack`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/ViossaPack.java`

> 1.20.5's Viossa ({@code vp_vl}) in the language list: 1.12.2 builds the list from every default and selected
> resource pack's {@code pack.mcmeta} "language" section, so this pack (no files, in the client's default packs)
> answers that section with 1.20.6's entry ("Viossa", region "Vilant", left to right). The text itself is in this
> mod's {@code lang/vp_vl.lang} and, for vanilla's keys, {@code vanilla_text_1205/vp_vl.lang}.
>
> <p>With the option off, a game that was set to Viossa reads English, as a version without Viossa would.

### `WorldEntry`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/WorldEntry.java`

> A world of the World Selection list, opened through 1.20.6's checks ({@link WorldOpening}) before 1.12.2's own
> ({@link #joinVanilla}).
>
> <p>A corrupted entry is 1.20.6's {@code CorruptedLevelSummary}: a folder whose level.dat is missing or cannot be
> read. It shows the folder's name, the folder and level.dat's time, and "Failed to load world summary" in red, and it
> opens the Failed to Load World screen; Edit and Re-Create are off for it ({@link WorldListHandler}).

### `WorldListHandler`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/WorldListHandler.java`

> The World Selection screen as 1.20.6's checks need it: every entry 1.12.2 built becomes a {@link WorldEntry}, which
> opens through {@link WorldOpening}; with the recovery screen on, a world whose level.dat is missing or unreadable
> is listed as 1.20.6's {@code CorruptedLevelSummary} (also when 1.12.2 left it out, or listed it from
> level.dat_old), sorted by level.dat's time as 1.20.6 sorts it. For a corrupted world the Play Selected World button
> reads "Attempt to Recover", and Edit and Re-Create are off. Entries of another mod's own class are left as they are.

### `WorldOpening`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/WorldOpening.java`

> 1.20.6's {@code WorldOpenFlows.openWorld} for a world of the list, the parts 1.12.2 lacks, in 1.20.6's order:
> <ol>
>   <li>{@code openWorldLoadLevelData}: level.dat must read, or the Failed to Load World screen shows; after a
>       successful restore, Continue opens the world again from the start;</li>
>   <li>{@code openWorldCheckDiskSpace}: under 64 MB free, "Warning! Low disk space!" with Continue and Back;</li>
> </ol>
> then 1.12.2's own opening (its version question, Forge's checks). Back returns to a reloaded world list.

无类级注释：`Screens1206`、`SystemToastView`

## com.canoestudio.retrofuturetrailsandtales.sculk

### `BlockCalibratedSculkSensor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/BlockCalibratedSculkSensor.java`

> The calibrated sculk sensor: 1.20.6's {@code CalibratedSculkSensorBlock}.
>
> <ul>
>   <li>{@code facing}: the way the placing player looked. The side toward the player (the back,
>       {@code facing.getOpposite()}) is the input, with its own texture: a redstone signal there of strength
>       1-15 makes the sensor hear only vibrations of that frequency (none: everything).</li>
>   <li>It gives no power out of its back; to every other side, and strongly into the block below, as the
>       sculk sensor.</li>
>   <li>Listens 16 blocks; active 10 ticks; 10 ticks of cooldown.</li>
> </ul>
> Metadata: the phase in bits 0-1, the facing's horizontal index in bits 2-3.

### `BlockSculkSensor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/BlockSculkSensor.java`

> The sculk sensor as 1.20.6's {@code SculkSensorBlock}: this mod's copy when Wild Update Backport (its owner) is
> absent, and the base of the calibrated sculk sensor. Same states and metadata as Wild Update Backport's sensor
> ({@code sculk_sensor_phase}, metadata = the phase), so the owner can take a world's copies over.
>
> <ul>
>   <li>{@code inactive} -> hears a vibration ({@link TileSculkSensor}) -> {@code active} for
>       {@link #activeTicks()} (30; the calibrated sensor 10) with redstone power from 15 (at the sensor) down to
>       1 (at the edge of its range), strongly powering the block below -> {@code cooldown} for 10 ticks ->
>       {@code inactive}, with {@code sculk_clicking_stop}.</li>
>   <li>A comparator reads the last vibration's frequency while active.</li>
>   <li>Activating resonates amethyst beside it (Backport Core's {@link SensorActivation}; see
>       {@link Resonance}), then posts {@code sculk_sensor_tendrils_clicking}.</li>
>   <li>Stepping on it schedules a step vibration from the entity (1.20's {@code forceScheduleVibration}),
>       sneaking or not; a warden stepping on it does not.</li>
>   <li>It holds water (Backport Core's {@link Waterloggable}); a waterlogged sensor clicks silently.</li>
> </ul>
> The power lives in the tile entity: 1.20's {@code power} property is not part of any model.

### `Resonance`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/Resonance.java`

> 1.20's amethyst resonance ({@code SculkSensorBlock.tryResonateVibration}), for every backport's sculk sensors
> through Backport Core's {@code SensorActivation}: each amethyst block ({@code #vibration_resonators}) beside an
> activating sensor posts {@code resonate_<frequency>} from itself, carrying the vibration's frequency on to
> sensors further off, and plays {@code block.amethyst_block.resonate} at the note for that frequency.

### `SensorContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/SensorContent.java`

> Stream Sc: the calibrated sculk sensor, this mod's copy of the sculk sensor when Wild Update Backport (its
> owner) is absent, and 1.20's vibration rules for the whole game (Backport Core's game events, required as
> "1.20" while this stream is on).
>
> <ul>
>   <li>Recipe (1.20): three amethyst shards ({@code gemAmethyst}: Caves &amp; Cliffs Backport's, or this mod's
>       copy when it has one) over and beside a sculk sensor (Wild Update Backport's, or ours).</li>
>   <li>Amethyst resonance ({@link Resonance}) for every backport's sensors.</li>
>   <li>Hoes mine both sensors faster (1.20's {@code #mineable/hoe}); sneaking players still step on them.</li>
> </ul>

### `TileCalibratedSculkSensor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/TileCalibratedSculkSensor.java`

> The calibrated sculk sensor's tile entity: 1.20.6's {@code CalibratedSculkSensorBlockEntity}. Listens 16
> blocks; with a signal of 1-15 into its back it hears only vibrations of that frequency.

### `TileSculkSensor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/TileSculkSensor.java`

> The sculk sensor's tile entity: 1.20.6's {@code SculkSensorBlockEntity} on Backport Core's
> {@link VibrationSystem}. Listens 8 blocks to {@code #vibrations}, only while inactive and not to its own block
> being placed or broken; sneaking past it earns <i>Sneak 100</i> (with Wild Update Backport). Keeps
> {@code last_vibration_frequency}, the {@code listener} tag, and the sensor's redstone power.

## com.canoestudio.retrofuturetrailsandtales.sign

### `SignData`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignData.java`

> What a 1.20 sign keeps that 1.12.2's {@code TileEntitySign} has no room for, as a capability on every
> sign tile (vanilla's, ours, hanging signs, Village & Pillage's and any other mod's that extends it).
>
> <h2>Storage</h2>
> Forge saves a tile's capabilities under {@code ForgeCaps}, and a sign's update packet is its whole save,
> so this reaches clients whenever the sign loads or changes, with no packet of ours. The tag mirrors
> 1.20's {@code SignBlockEntity}:
> <pre>
>   retrofuturetrailsandtales:sign {
>     front_text: {has_glowing_text}             // front lines stay in vanilla's Text1-4; front color: below
>     back_text:  {messages: [4 x JSON], color, has_glowing_text}
>     is_waxed
>   }
> </pre>
> The front color is Village & Pillage's: its sign dyeing (1.14) keeps the color in the tile's Forge data
> under {@code villagerbackport:Color}, which this mod's wood sign renderer already reads. Using the same
> key means a sign dyed before keeps its color and both mods' renderers agree ({@link SignSides#color}).
>
> <p>{@link #editor} (1.20's {@code playerWhoMayEdit}) is not saved, as in 1.20.

### `SignEditing`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignEditing.java`

> The server's side of editing a sign, as 1.20's {@code SignBlockEntity} and {@code SignBlock}.
>
> <ul>
>   <li>{@link #open}: the player may edit this face; the client is sent the sign and told to open the
>       editor for that face (1.20's {@code ServerPlayer.openTextEdit}).</li>
>   <li>{@link #update}: text from the editor, accepted only from the player who may edit, while the sign
>       is not waxed and they are within 8 blocks (1.20's {@code updateSignText}); each line keeps its
>       old style, its formatting codes are stripped.</li>
>   <li>{@link #runCommands}: the click commands of one face (1.20 runs a face's own).</li>
> </ul>
> A sign placed from an item opens vanilla's editor (vanilla's {@code openEditSign} marks the placer); the
> client swaps in our screen, whose text arrives here as a front update that vanilla's mark allows.

### `SignInteraction`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignInteraction.java`

> Right-clicking a placed sign, as 1.20's {@code SignBlock.use}, on the face toward the player:
> <ol>
>   <li>its click commands run;</li>
>   <li>waxed: the "waxed interact fail" sound and nothing more;</li>
>   <li>holding a sign applicator, while the player may build and nobody else is editing: dye recolors the
>       face, glow ink makes it glow, an ink sac stops the glow (each only on a face with text, and only if it
>       changes anything), honeycomb waxes the sign; the item is used up outside creative;</li>
>   <li>otherwise, unless it had commands, the editor opens for that face - if the player may build (not in
>       Adventure mode), nobody else is editing and every line is plain text.</li>
> </ol>
> Sneaking with an item in either hand skips all of it, as for any block. Runs ahead of other handlers and
> is cancelled on both sides, so Village & Pillage's front-only dyeing never also runs, and vanilla's
> {@code BlockSign} (which would run the front's commands a second time) is never reached.
>
> <p>1.12.2's dye items: without 1.14's plain dyes (Village & Pillage), all sixteen are dyes, and the ink
> sac is also black dye - it stops the glow on a glowing face, else dyes it black. With them, the ink sac,
> cocoa beans, lapis and bone meal are what 1.20's are: the ink sac only stops the glow, the others open the
> editor like any item.

### `SignNetwork`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignNetwork.java`

> Stream Sg's packets (ids 30 and 31 of its block 30-34). Vanilla's sign packets have no face, so the
> editor uses these instead.
>
> <ul>
>   <li>30, {@link Update} (to the server): 1.20's {@code ServerboundSignUpdatePacket} - position, face,
>       four lines of at most 384 characters.</li>
>   <li>31, {@link Open} (to the client): 1.20's {@code ClientboundOpenSignEditorPacket} - position, face.</li>
>   <li>32, {@link WaxOn} (to the clients within 64 blocks): level event 3003's particles - position.</li>
> </ul>
> The client handler runs through {@code sign.client.SignClient}, named only inside a method body.

### `SignsContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignsContent.java`

> Stream Sg: 1.20's sign changes, on every sign whose tile is a {@code TileEntitySign}.
>
> <ul>
>   <li>{@link SignData}: back text, per-face glow, waxing, as a capability on each sign tile.</li>
>   <li>{@link SignInteraction}: right-clicking a placed sign edits the face toward the player, or dyes,
>       glows, un-glows or waxes it.</li>
>   <li>{@link SignNetwork}: the editor's packets (ids 30 and 31 of the block 30-34).</li>
>   <li>{@code sign.client}: the 1.20 edit screens, and renderers that draw both faces for vanilla's, our
>       and Village & Pillage's signs and our hanging signs.</li>
> </ul>
> Honeycomb (Buzzy Bees) and glow ink (Caves & Cliffs) are found by name: without them there is no waxing
> or glowing text, because nothing could be got to do it with.

### `SignSides`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignSides.java`

> Both faces of a sign, 1.20's {@code SignText} pair, read and changed through one place.
>
> <p>The front's lines are vanilla's {@code signText}; its color is Village & Pillage's tag (see
> {@link SignData}); everything else is in {@link SignData}. With this stream off (no capability) a sign
> has only its vanilla front, black and not glowing.

## com.canoestudio.retrofuturetrailsandtales.sign.client

### `HangingSignSidesRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/HangingSignSidesRenderer.java`

> Stream H's hanging sign renderer with both faces' text, colors and glow ({@link SignTextRenderer}); the
> back turned half a turn about the board's middle, as 1.20 draws it.

### `OtherSignRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/OtherSignRenderer.java`

> Other mods' signs with a renderer of their own (Decided 6's limit, closed): their renderer still draws the board and
> the front text; this wraps it and adds what it cannot know about, in vanilla's sign layout (where 1.12.2's renderer
> and every mod copying it puts the text): the back face's text ({@link SignTextRenderer}, turned half a turn as 1.20's
> {@code translateSignText}), and, on a glowing front, the front text again glowing over theirs (1.20's outline and
> full-bright text). A sign whose own renderer lays its board out differently gets the text in vanilla's place.
>
> <p>Wrapped once, on the first client tick (after every mod's own binding): every {@code TileEntitySign} subclass
> bound to a renderer that is not this mod's.

### `SignClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/SignClient.java`

> Stream Sg's client side.
>
> <ul>
>   <li>Vanilla's sign editor (opened by placing any sign) is swapped for {@link SignEditScreen}, on the
>       front face.</li>
>   <li>The server's "open the editor" packet opens {@link SignEditScreen} on the face it names.</li>
>   <li>Renderers that draw both faces are bound in post-init, after every mod's own (Village & Pillage
>       binds its dyed-sign and wood-sign renderers while models register): {@link StandardSignRenderer}
>       for vanilla's tile, this mod's wood sign tile and Village & Pillage's, and
>       {@link HangingSignSidesRenderer} for hanging signs.</li>
> </ul>

### `SignEditScreen`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/SignEditScreen.java`

> 1.20's sign edit screens ({@code SignEditScreen} and {@code HangingSignEditScreen}, through
> {@code AbstractSignEditScreen}), for one face of a sign.
>
> <ul>
>   <li>Title "Edit Sign Message" (hanging: "Edit Hanging Sign Message") at y 40; Done at
>       {@code height / 4 + 144}, 200 wide.</li>
>   <li>A sign: its board (and stick, if standing) at 62.5x, centered at x, y 90 (+31 for the model); text
>       at 0.977x, lines 10 apart, 90 wide. A hanging sign: its 16x16 {@code gui/hanging_signs/<wood>} at
>       4.5x, centered 13 above y 125; text at 1x, lines 9 apart, 60 wide.</li>
>   <li>The text in the face's color (full color when it glows), a blinking cursor - "_" at the end of a
>       line, else a bar - and the selection; typing replaces the selection, a character goes in only while
>       the line still fits its width.</li>
>   <li>Keys: up and down (and Enter) change line; left, right, Home and End move (Shift selects); Backspace
>       and Delete; Ctrl+A, C, X, V. Escape or Done closes.</li>
>   <li>Each change shows on the sign in the world at once; on closing the face's lines go to the server
>       (packet 30). The screen closes by itself if the sign goes or the player moves more than 8 blocks
>       away.</li>
> </ul>

### `SignTextRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/SignTextRenderer.java`

> Draws one face's four lines in the world, as 1.20's {@code SignRenderer.renderSignText}: the face's
> color at 40% ({@code getDarkColor}); glowing text in the full color at full brightness, with an outline
> in the dark color (black glowing text: a cream outline) when the camera is within 16 blocks, or always
> for black.
>
> <p>Called with the matrix already at the face's text origin and scale.

### `StandardSignRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/StandardSignRenderer.java`

> Standing and wall signs with both faces, in place of vanilla's renderer, this mod's wood sign renderer
> and Village & Pillage's: vanilla's model and placement, the wood's texture, and each face's text
> ({@link SignTextRenderer}) - the back turned half a turn about the board's middle, as 1.20's
> {@code SignRenderer.translateSignText}.
>
> <p>Textures: vanilla's {@code textures/entity/sign.png}; this mod's woods' {@code entity/signs/<wood>};
> Village & Pillage's five woods' {@code villagerbackport:textures/entity/signs/<wood>.png}, the wood
> read from the block's name ({@code spruce_sign}, {@code spruce_wall_sign}). A sign block of any other mod
> that uses vanilla's tile draws with vanilla's texture, as vanilla's renderer drew it.

### `WaxParticles`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/WaxParticles.java`

> Level event 3003's particles (1.20.6 {@code LevelRenderer.levelEvent}: {@code ParticleUtils.spawnParticlesOnBlockFaces(
> level, pos, ParticleTypes.WAX_ON, UniformInt.of(3, 5))}): three to five on each of the six faces, 0.55 from the
> block's center, spread over the face, their speed along the face random in -0.5..0.5. The particle is
> {@code GlowParticle.WaxOnProvider}: color (0.91, 0.55, 0.08), speed times 0.005 sideways and 0.01 up, 10 to 39
> ticks, on the {@code glow} sprite, three quarters size, drag 0.96, no collision, brightening to full block light
> over its life.

## com.canoestudio.retrofuturetrailsandtales.smithing

### `BlockSmithingTable`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/BlockSmithingTable.java`

> The smithing table, as Village &amp; Pillage registers it, for games without that mod and without Nether Update's
> copy (Rule 1): one state (metadata 0), wood, hardness 2.5, resistance as Village &amp; Pillage sets it
> ({@code setResistance(hardness * 5)}), wood sounds. Right-clicked it opens 1.20's three-slot screen.

### `ContainerSmithing`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/ContainerSmithing.java`

> 1.20's {@code SmithingMenu}: template (8, 48), base (26, 48), addition (44, 48), result (98, 48).
>
> <ul>
> <li>Each input slot takes only what some recipe takes there; shift-clicking from the inventory sends an item to the
> first input slot it fits, template, base, then addition (1.20's {@code getSlotToQuickMoveTo}).</li>
> <li>The result is {@link SmithingTemplates#find}'s; taking it uses up one of each input (the template too) and
> plays the smithing table's sound.</li>
> <li>Transforms keep the base's enchantments, name and damage; trims write the trim (Backport Core).</li>
> </ul>

### `ItemSmithingTemplate`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/ItemSmithingTemplate.java`

> A smithing template: named "Smithing Template", with 1.20's {@code SmithingTemplateItem} lines under the name:
> what it is (gray), then "Applies to:" and "Ingredients:" (gray) with their answers (blue).

### `ModdedArmorTrims`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/ModdedArmorTrims.java`

> Bonus content beyond 1.20: trims on other mods' armor (Backport Core's renderer), from this mod's Modded Armor Trims
> setting. Backport Core asks the setting each time armor is drawn.

### `SmithingAdvancements`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingAdvancements.java`

> 1.20's two trim advancements, whose {@code recipe_crafted} triggers 1.12.2 lacks: their criteria are
> {@code minecraft:impossible} and granted here when a trimmed piece is taken from the table.
> <ul>
> <li><i>Crafting a New Look</i> ({@code adventure/trim_with_any_armor_pattern}): any trim.</li>
> <li><i>Smithing with Style</i> ({@code adventure/trim_with_all_exclusive_armor_patterns}): one criterion per
> exclusive pattern (spire, snout, rib, ward, silence, vex, tide, wayfinder), all required.</li>
> </ul>

### `SmithingContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingContent.java`

> Stream Sm: 1.20's smithing templates and armor trims.
>
> <ul>
> <li>The seventeen templates ({@link Templates}), each duplicating with 7 diamonds and its block, as 1.20.6's
> recipes; a block another family mod owns (cobbled deepslate, blackstone) is used when that mod is installed, and
> the recipe is left out without it.</li>
> <li>Backport Core does the smithing ({@code smithing.SmithingTemplates}) and the trims ({@code smithing.ArmorTrims}):
> this registers the netherite upgrade template, the sixteen patterns and 1.20's ten materials.</li>
> <li>The table: this mod's 1.20 container ({@link ContainerSmithing}) on whichever smithing table is in the game -
> Village &amp; Pillage's, Nether Update's copy, or this mod's own copy ({@link BlockSmithingTable}) when neither
> is installed ({@link SmithingTables}).</li>
> <li>Where templates are found: {@link SmithingLoot}. The copper and amethyst it needs: {@code smithing.copy}.</li>
> </ul>

### `SmithingGui`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingGui.java`

> This mod's GUI handler (the only one: Forge keeps one per mod). Id 0 is the smithing table; another stream that
> needs a screen adds its own id here.

### `SmithingLoot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingLoot.java`

> Where 1.20 puts its templates: each in a pool of its own added to the structure's loot table, with 1.20.6's
> weights (an empty entry against the template) and counts.
>
> <p>Structures 1.12.2 has get theirs always: desert pyramid (dune), jungle temple (wild), nether fortress (rib),
> end city (spire), stronghold corridor and library (eye), woodland mansion (vex), elder guardian (tide). The rest
> go into their owner's table when the owner is installed: Village &amp; Pillage's pillager outpost (sentry),
> Update Aquatic's shipwrecks (coast), Nether Update's bastions (snout, netherite upgrade), Wild Update's ancient
> city (ward, silence). Trail ruins' four are archaeology's (stream A).
>
> <p><b>Fallback loot</b> (Decided 3), only while that owner is absent, at the same odds, in the nearest 1.12.2
> structure: sentry in woodland mansions (the illagers' other home), coast in dungeons, snout and the netherite
> upgrade in nether fortresses (the Nether's one structure), ward and silence in abandoned mineshafts (deep
> underground). With the owner installed, only vanilla's sources.

### `SmithingTables`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingTables.java`

> 1.20's smithing table on whichever table is in the game.
>
> <p>1.20 has only the three-slot table, and the template requirement is on by default (Decided 2). Village &amp;
> Pillage's table and Nether Update's copy of it are 1.16's two-slot table; until their own code has the template
> slot ({@code SmithingTemplates.declareTableSupport} from them, Backport Core request 1), right-clicking either
> opens this mod's 1.20 container instead, on that block. Their tables stay theirs otherwise (drops, recipe,
> placement). Once a table's owner declares support, its own screen is left alone.
>
> <p>As vanilla, sneaking with an item in either hand places the item rather than opening the table.

### `Templates`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/Templates.java`

> 1.20's seventeen smithing templates, with what each duplicates with (1.20.6's
> {@code <name>_smithing_template.json}: 7 diamonds, the template and this block make two).

## com.canoestudio.retrofuturetrailsandtales.smithing.client

### `GuiSmithing`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/client/GuiSmithing.java`

> 1.20's {@code SmithingScreen}: its background, "Upgrade Gear" at (44, 15), the red cross at (65, 46) when all
> three inputs make nothing, an armor stand at (141, 75), scale 25, wearing (or holding) what is in the result slot,
> and the empty input slots' icons cycling every 1.5 seconds with a 4-tick fade (1.20's
> {@code CyclingSlotBackground}). Hovering an empty input slot or the cross says what goes there, wrapped at 115
> pixels.

无类级注释：`SmithingClient`

## com.canoestudio.retrofuturetrailsandtales.smithing.copy

### `AmethystCopies`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/AmethystCopies.java`

> Our copy of Caves &amp; Cliffs' amethyst (Rule 1), registered only without it: the amethyst shard for the amethyst
> trim and the calibrated sculk sensor, with what makes it obtainable in vanilla - amethyst geodes, whose shell is
> calcite and smooth basalt, budding amethyst growing the three buds and the cluster, and the block of amethyst.
> The blocks and geodes are the owner's own classes ({@code tools/smithing/copy_from_owner.py}), with its states,
> numbers and sounds; tinted glass and the spyglass are not copied (nothing of ours is made from them).
>
> <p>Registered when the smithing stream or the calibrated sculk sensor is on. When Caves &amp; Cliffs is added to
> a world later, Backport Core renames these to its blocks (they belong to it in Core's ownership table).

### `BlockAmethyst`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/BlockAmethyst.java`

> Block of amethyst, and {@link Budding} amethyst. Both chime when walked on (at most once a second per
> walker, louder the faster it goes) and when a projectile hits them ({@link AmethystEvents}).

### `BlockAmethystCluster`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/BlockAmethystCluster.java`

> The small, medium and large amethyst buds and the amethyst cluster: six facings, each needing a solid
> face behind it, giving light 1, 2, 4 and 5. Buds drop nothing (Silk Touch gives them); the cluster drops
> 4 shards when mined with a pickaxe (Fortune's ore formula) and 2 otherwise. Pistons break them.

### `BlockCopperOre`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/BlockCopperOre.java`

> Our copy of Caves &amp; Cliffs' copper ore (registered only without it): hardness 3, blast resistance 3,
> a stone pickaxe, 2-5 raw copper with Fortune's multiplying rule, no experience.

### `CopperCopies`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/CopperCopies.java`

> Our copy of Caves &amp; Cliffs' copper (Rule 1), registered only without it and without Tricky Trials (which copies
> the whole copper set): the copper ingot for the brush and the copper trim, with what makes it obtainable - copper
> ore (2-5 raw copper, Fortune multiplying), its veins in the Overworld's stone (6 a chunk, up to 10 blocks, y 1-96),
> raw copper, and smelting either into an ingot (0.7 experience). The ore and veins are Tricky Trials' copy of the
> owner's classes ({@code tools/smithing/copy_from_owner.py}). The copper blocks are not copied: nothing of ours is
> made from them.
>
> <p>Registered when the smithing or archaeology stream is on. Ore names {@code oreCopper}, {@code ingotCopper},
> {@code rawCopper}, so any mod's copper works in our recipes and ours in theirs.

### `CopperOreGenerator`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/CopperOreGenerator.java`

> Our copy of Caves &amp; Cliffs' copper ore veins, registered only with the copies: {@code veinsPerChunk} veins
> (6) of up to {@code veinSize} (10), evenly between {@code minY} and {@code maxY} (1-96), in the
> Overworld's stone (granite, diorite and andesite included), in superflat only with {@code decoration} (ores are
> decoration there, as 1.12's). Its deepslate copper ore
> is not copied: without that mod there is no deepslate. Placed inside the population window.
>
> <p>A vein is a line of overlapping blobs: a random direction and length from the vein size, with a
> blob radius that swells toward the middle (the same shape as the owner's).

### `CopySounds`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/CopySounds.java`

> The copies' sound events (as Caves &amp; Cliffs' {@code ModSounds}, under our id): made while the blocks register,
> registered in the sound event, which comes after the block and item events.

### `GeodeGenerator`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/GeodeGenerator.java`

> Amethyst geodes in 1.12 worlds, 1.17's settings within 1.12's height: one in {@code geodeRarity} chunks (24),
> between {@code geodeMinY} and {@code geodeMaxY} (6-46).
>
> <h2>Shape: 1.18.2's GeodeFeature with AMETHYST_GEODE's configuration</h2>
> Three or four points 4-6 blocks from a corner on each axis, each with an offset of 1-2. For every block in
> reach, {@code s} is the sum over the points of {@code fastInvSqrt(distance^2 + offset) + n}, where {@code n} is
> the geode noise there (a NormalNoise on the world seed, first octave -4) times 0.05, so a geode swells or
> shrinks with the noise around it. Thresholds from the layer sizes (filling 1.7, inner 2.2, middle 3.2, outer
> 4.2, each as {@code 1 / sqrt(size)}, the last three widened by points / 6) pick air, amethyst (budding 8.3% of
> the time), calcite or smooth basalt. 95% of geodes get a crack: three points (7, 5 and 1 over the corner) out
> one side, at the far corner or at the corner itself, whose own sum opens the shell to the air inside. Then 35%
> of the budding blocks get a random bud or cluster on their first open face, in Direction order. This is the
> code of the 1.18 terrain's geode ({@code terrain/core/Geodes}) on java.util.Random.
>
> <p>A geode aborts if more than one of its points lies in air, bedrock, water, lava or ice. It never replaces
> bedrock, spawners, chests, end portal frames or tile entities, and it stays inside the population window, so
> it never loads another chunk. Calcite and smooth basalt are stream D's; without them (stream off) no geodes
> generate.

无类级注释：`AmethystEvents`、`BlockBasic`

## com.canoestudio.retrofuturetrailsandtales.smithing.copy.noise

### `ImprovedNoise`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/noise/ImprovedNoise.java`

> 1.18's ImprovedNoise (one Perlin octave). Same arithmetic in the same order, so results are bit-identical;
> what differs is how the work is laid out (a doubled permutation table, gradients by switch).

### `LegacyRandom`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/noise/LegacyRandom.java`

> java.util.Random's 48-bit LCG and its methods, bit for bit, without the synchronization: what 1.18.2's
> LegacyRandomSource and a WorldgenRandom over it compute (WorldgenRandom extends Random and only overrides next),
> plus WorldgenRandom's seeding helpers.

无类级注释：`DoubleNoise`、`OctaveNoise`

## com.canoestudio.retrofuturetrailsandtales.sniffer

### `AnimationClock`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/AnimationClock.java`

> 1.20's {@code AnimationState}: when an animation started, in entity ticks, or stopped.
>
> <p>Its time is the milliseconds since the start at 20 ticks a second, as current Java reads it from
> {@code tickCount} (1.20.1 summed the same time frame by frame).

### `BlockPitcherCrop`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockPitcherCrop.java`

> 1.20's pitcher crop: five ages on farmland, two blocks tall from age 3.
>
> <p>As 1.20's {@code PitcherCropBlock}: only the lower half ticks; a random tick grows it one age with the
> crop chance (25 / growth speed, no light minimum) when it has light 8 or the sky, and from age 3 only when
> the block above is free, which then becomes the upper half. Bone meal on either half adds one age. A half
> that loses its other half breaks; only the lower half drops anything - a pod until age 4, then the pitcher
> plant - and a creative player breaking the upper half takes the lower one without drops.

### `BlockPitcherPlant`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockPitcherPlant.java`

> 1.20's pitcher plant: a two-block flower (1.20's {@code DoublePlantBlock}, not a tall flower - bone meal
> does not copy it) on grass, dirt or farmland, offset on the ground like vanilla's flowers.
>
> <p>Placed only with room for both halves; a half without its other half breaks. Only the lower half drops
> the plant: breaking the upper half breaks the lower one with its drop, except in creative mode.

### `BlockSnifferEgg`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockSnifferEgg.java`

> 1.20's sniffer egg: three stages, then a snifflet.
>
> <p>As 1.20's {@code SnifferEggBlock}: placing it schedules its next stage a third of 24000 ticks away
> (12000 on a hatch-boost block - Caves & Cliffs' moss block), plus up to 299; each stage cracks (sound) and
> schedules the next, and the third hatches a baby sniffer at the block's center, facing a random way. On
> moss the egg shows green sparkles when placed. Mobs never path through it. Hardness 0.5, metal sounds.
>
> <p>1.12.2 runs {@code onBlockAdded} only when the block itself changes, not for a new stage of the same
> block, so each stage schedules the next from {@code updateTick}; the delay is the same as 1.20's.

### `BlockTorchflower`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockTorchflower.java`

> 1.20's torchflower: a small flower (1.20's {@code FlowerBlock}) on grass, dirt or farmland, offset on the
> ground like vanilla's flowers, broken instantly. Grown from a torchflower crop.
>
> <p>Not vanilla, on request: with {@code sniffer.torchflowerLight} on (the default) the torchflower and its pot
> give off block light {@link #LIGHT}. The level comes from the block state ({@code getLightValue(IBlockState)}),
> so the lighting engine, Phosphor, OptiFine and Celeritas all see it.

### `BlockTorchflowerCrop`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockTorchflowerCrop.java`

> 1.20's torchflower crop: two ages on farmland, then a torchflower.
>
> <p>As 1.20's {@code TorchflowerCropBlock}: a crop whose third age is the torchflower block itself; it skips
> two random ticks in three, and bone meal adds one age. Breaking it at any age gives back one seed.

### `EntitySniffer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/EntitySniffer.java`

> 1.20's sniffer.
>
> <p>14 health, speed 0.1, 1.9 x 1.75 (0.4 lower while digging); eyes at 0.6 of its height. Floats, keeps out
> of water unless burning or already in it. Bred and tempted with torchflower seeds; two sniffers in love lay
> a sniffer egg (an item) instead of a baby, with the parents' usual cooldown, hearts and experience. A baby
> (snifflet) takes 48000 ticks to grow up; feeding it seeds speeds that up as for any animal.
>
> <p>What it does is its {@link SnifferBrain}: it scents and sniffs, picks a spot of grass, dirt, podzol,
> coarse dirt, moss, mud or rooted dirt it has not dug before within 10-18 blocks, walks there searching,
> digs for 160-180 ticks dropping a torchflower seed or a pitcher pod (the {@code gameplay/sniffer_digging}
> loot table) 120 ticks in, then stands up happy and does not dig again for 9600 ticks. Its state is sent
> to the client, which plays the matching animation and sounds.
>
> <p>For 26.1's age lock ({@link AgeLockable}, Game Drops Backport's golden dandelion), a snifflet starts at -48000
> (26.3's {@code Sniffer.getBabyStartAge}), so a locked or unlocked snifflet goes back to -48000, not -24000.

### `SnifferAdvancements`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferAdvancements.java`

> The sniffer's advancements.
>
> <ul>
>   <li><i>Smells Interesting</i>, <i>Little Sniffs</i> and <i>Planting the Past</i> are this mod's own files
>       under the husbandry tab. 1.12.2 has no trigger for feeding a mob, so <i>Little Sniffs</i> is granted
>       when a player feeds a snifflet torchflower seeds.</li>
>   <li>1.20 added the sniffer to <i>Two by Two</i> ({@code bred_all_animals}: one more criterion and one more
>       requirement, {@code minecraft:sniffer}, the parent being a sniffer) and both seeds to <i>A Seedy
>       Place</i> ({@code plant_seed}: two more criteria in its one any-of requirement). 1.12.2 cannot add to
>       another namespace's advancement file, so the loaded advancements get the criteria (their two final
>       fields, by reflection). The server builds new advancement objects when it loads them (start,
>       {@code /reload}); each server tick checks whether the loaded ones are still those changed, changes new
>       ones and reloads players' progress so their listeners include the new criteria. Criteria another mod
>       adds the same way are kept.</li>
> </ul>

### `SnifferBrain`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferBrain.java`

> The sniffer's brain: 1.20's {@code SnifferAi} and the vanilla behaviors it is made of, on 1.12.2.
>
> <h2>How 1.20 runs it, and how this does</h2>
> 1.20 gives the sniffer a {@code Brain}: memories, sensors that fill some of them every 20 ticks, and
> behaviors in activities. Each tick every stopped behavior of the core activity and of the one active
> activity (the first of dig, sniff and idle whose memory conditions hold) starts if its memories and
> extra conditions allow; every running behavior - of any activity - then ticks until it times out (a random
> time between its minimum and maximum) or its own condition fails. Behaviors run side by side; there is
> no mutex. This class is that machine with the sniffer's own memories as fields and every behavior it
> uses ported from 1.20 (current Java where they differ: the walk-to-target time is 500-700 ticks).
>
> <p>It is ticked from the entity's {@code updateAITasks}, ahead of 1.12.2's move and look helpers, as
> 1.20 runs it from {@code customServerAiStep}. Saved with the entity: the sniff cooldown and the explored
> positions, the two sniffer memories 1.20 saves.

### `SnifferContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferContent.java`

> Stream N: the sniffer, the sniffer egg, torchflowers and pitcher plants.
>
> <ul>
>   <li>Entity {@code sniffer}, id 5 of this mod's block 5-9, with its spawn egg (1.20's colors).</li>
>   <li>Blocks {@code torchflower}, {@code potted_torchflower}, {@code torchflower_crop},
>       {@code pitcher_crop}, {@code pitcher_plant}, {@code sniffer_egg}; items {@code torchflower_seeds}
>       and {@code pitcher_pod} plant the crops on farmland.</li>
>   <li>1.20's recipes: a torchflower makes an orange dye, a pitcher plant two cyan dyes.</li>
>   <li>The sniffer egg comes from breeding here and from warm ocean ruins' suspicious sand, which the
>       archaeology and structure streams fill; they find the item by name ({@code Owners.ours("sniffer_egg")}).</li>
>   <li>With the family installed: dug from Caves & Cliffs' moss and rooted dirt and Wild Update's mud and
>       muddy mangrove roots, hatching twice as fast on Caves & Cliffs' moss; torchflowers and pitcher plants
>       are flowers to Buzzy Bees' bees; the composter (Village & Pillage) takes the seeds, pods and flowers
>       at 1.20's chances.</li>
>   <li>1.20 also feeds both new seeds to chickens and parrots: they are added to 1.12.2's own lists.</li>
> </ul>

### `SnifferHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferHead.java`

> 1.20's {@code Sniffer.getMaxHeadYRot()}, 50 degrees: how far the head turns from the body. 1.12.2 fixes it at 75 in
> both places 1.20 reads it, so both get a sniffer version: the look helper ({@code LookControl.clampHeadRotationToBody},
> while it has a path) and the body helper ({@code BodyRotationControl}: the head kept within it while walking, the
> body following a head turned further, and the head easing to the front after standing still).

### `SnifferSide`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferSide.java`

> What the sniffer stream does only on a client. The server keeps this no-op one; the client's
> {@code sniffer.client.SnifferClient} replaces it, so common code never names a client class.

### `VillagerSeeds`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/VillagerSeeds.java`

> Patch P21: 1.20's farmers plant torchflower seeds and pitcher pods. 1.20.6's {@code Villager.WANTED_ITEMS} adds both
> to the items a villager picks up, and its {@code hasFarmSeeds} and {@code HarvestFarmland} plant anything in
> {@code #villager_plantable_seeds} (wheat seeds, potatoes, carrots, beetroot seeds, torchflower seeds and pitcher pods)
> on empty farmland. They never harvest either: a torchflower crop turns into a torchflower instead of ripening and
> the pitcher crop is not a {@code CropBlock}, so {@code HarvestFarmland} leaves both alone.
>
> <p>Only with Village &amp; Pillage Backport, whose farmers farm by 1.14's rules: its farming goal plants any seed
> that grows on farmland as a crop, which both items are, once {@code isFarmItemInInventory} says the farmer has some.
> 1.12.2's farmers are left as they are without it.

无类级注释：`CropGrowth`、`Half`、`SnifferState`

## com.canoestudio.retrofuturetrailsandtales.sniffer.client

### `AnimatedPart`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/AnimatedPart.java`

> A model part as 1.20's {@code ModelPart} has it: a pose it returns to each frame, and a scale, which
> 1.12.2's {@link ModelRenderer} lacks. Drawn the same way - moved to its pivot, turned Z then Y then X,
> then scaled - with its cubes in one display list and its children inside its transform.

### `KeyframeAnimation`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/KeyframeAnimation.java`

> 1.20's keyframe animations ({@code AnimationDefinition}, {@code AnimationChannel}, {@code Keyframe} and
> {@code KeyframeAnimations.animate}) for 1.12.2 models made of {@link AnimatedPart}s.
>
> <p>Each bone has channels; a channel moves, turns or scales its part by keyframes. At a time, the two
> keyframes around it are found, the later one's interpolation (linear or Catmull-Rom) gives the value,
> which is multiplied by a scale (the walk's strength) and added to the part's pose, as 1.20 does.

### `ModelSniffer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/ModelSniffer.java`

> 1.20's {@code SnifferModel}: the same parts, cubes, texture offsets (192 x 192) and pivots, with 1.20's
> keyframe animations (walk or search walk by the limb swing, then digging, long sniff, standing up, happy and
> scenting by their clocks) and, for a snifflet, the baby head and 1.20's half size 24 pixels down
> ({@code AgeableHierarchicalModel(0.5, 24)}).
>
> <p>Built with {@code snifflet}, 26.1's snifflet instead: 26.3's {@code SniffletModel} parts (128 x 128, for
> {@code snifflet.png}) drawn at full size with the adult's animations, as 26.3's {@code SnifferRenderer} draws it
> (a {@code SnifferModel} of the {@code sniffer_baby} layer, so without {@code BABY_TRANSFORM}).

### `SnifferAnimations`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/SnifferAnimations.java`

> 1.20's sniffer animations ({@code SnifferAnimation}), keyframe for keyframe. Generated by
> {@code tools/sniffer/animations.py}; do not edit by hand.

### `SnifferClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/SnifferClient.java`

> Client parts of the sniffer stream: the renderer, the digging sound that follows a sniffer, and the
> sparkles of an egg on moss.

## com.canoestudio.retrofuturetrailsandtales.structure

### `Archaeology`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/Archaeology.java`

> 1.20's archaeology processors, worked out the way 1.20's {@code StructureTemplate.processBlockInfos} does: every block
> of the file through each processor's {@code processBlock}, then each processor's {@code finalizeProcessing} over the
> whole list. Only {@code capped} has a list step: it shuffles the indices of the whole processed list with the random
> {@code RandomSource.create(seed).forkPositional().at(piece position)} and lets its delegate change up to
> {@code limit} blocks. So which gravel or sand becomes suspicious depends on the whole file, not on the chunk being
> built, and is worked out here in full for every chunk (the result is the same each time).
>
> <p>Backport Core places the files and their per-block {@code rule} processors (with the same per-position random, so
> gravel turns to dirt where 1.20 turns it); it skips {@code capped}. {@link #place} then puts the suspicious blocks
> this works out into the chunk, by name ({@code retrofuturetrailsandtales:suspicious_gravel}, {@code LootTable} and
> {@code LootTableSeed} in its tile entity).

### `DesertPyramids`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/DesertPyramids.java`

> 1.20's desert pyramid cellar ({@code DesertPyramidPiece.addCellar}) and its suspicious sand
> ({@code DesertPyramidStructure.afterPlace}), added to the pyramid of whichever generator builds it: 1.12.2's own,
> Backport Core's 1.13+ grid ({@code ModernTemples}) or Caves &amp; Cliffs' 1.18 one. All of them build 1.12.2's
> {@code ComponentScatteredFeaturePieces.DesertPyramid}, which is block for block 1.20's pyramid body apart from one
> sandstone (1.12.2 runs a wall to z 18, 1.20 to 17), so the cellar goes in by 1.20's own piece coordinates.
>
> <p>Run after each chunk's populate step has built its structures, inside that step's box, as 1.20's piece builds
> per chunk. The 5-7 suspicious sand of the 83 cellar spots and the collapsed roof's one are picked as 1.20 picks
> them ({@code forkPositional} randoms of the world seed). Not vanilla's: the roof's sandstone-or-sand and the stair
> fill's {@code nextBoolean} come from a per-chunk random, where 1.20 draws its world-generation region's.

### `DesertWells`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/DesertWells.java`

> 1.20's desert well ({@code DesertWellFeature}) in place of 1.12.2's: its basin is a block deeper, sand under the water
> cross, and two suspicious sand with the desert well table, one under a random block of the cross and one under that.
>
> <p>1.12.2's desert decoration asks the {@code DESERT_WELL} event, then draws its 1-in-1000 chance and position from
> the decoration random. This denies the event and makes the same draws itself, so every later draw of the chunk's
> decoration (fossils) is what it was; the well is then 1.20's. The suspicious sand picks come from a random of the
> well's own position, so they draw nothing from the decoration random either (1.20 draws them from its feature
> random, which has no counterpart in 1.12.2's terrain). Caves &amp; Cliffs' 1.18 terrain places its own wells
> ({@code docs/streams/structures.md}).

### `FallbackLoot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/FallbackLoot.java`

> Decided 3's fallback loot: an item whose only 1.20 source is a structure another family mod owns is added, when
> that owner is absent, to the archaeology table of the structure here that is most like it, with its 1.20 weight.
> With the owner installed nothing is added: only vanilla's sources.
>
> <ul>
>   <li>Warm ocean ruins (Update Aquatic): angler, shelter and snort sherds and the sniffer egg, weight 1 each (as in
>       1.20's {@code ocean_ruin_warm}), into the desert pyramid's suspicious sand: the warm, sandy site.</li>
>   <li>Cold ocean ruins (Update Aquatic): blade, explorer, mourner and plenty sherds, weight 1 each (as in
>       {@code ocean_ruin_cold}), into common trail ruins' suspicious gravel: the cold, gravelly site.</li>
> </ul>
> Each entry is named {@code fallback_<item>}. Another stream adds its own owner's items with {@link #add}.

### `JukeboxHooks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/JukeboxHooks.java`

> Called from patch P7 ({@code asm.JukeboxTransformer}, see {@code docs/PATCHES.md}): each value
> {@code BlockJukebox.getComparatorInputOverride} returns.

### `OceanRuins`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/OceanRuins.java`

> 1.20's suspicious sand and gravel in Update Aquatic Backport's ocean ruins ({@code OceanRuinPieces}: each ruin file
> through {@code CappedProcessor(RuleProcessor(sand or gravel to suspicious sand or gravel with the warm or cold
> table), 5)}, after its integrity and the structure-and-air ignore). Update Aquatic owns the ruins and builds them
> with Backport Core's templates; nothing here names its classes: its ruins are Core's ocean ruin kind
> ({@code ScatteredStructure.of(world, "ocean_ruin")}), its pieces Core's {@code TemplatePiece}s, and a piece's
> warm or cold is the {@code BiomeType} it saves. Without Update Aquatic there are no ocean ruins
> ({@code docs/PLAN.md}: the ocean-ruin loot then comes from fallback loot, Decided 3).
>
> <p>Which blocks the capped processor picks depends on what survives the ruin's integrity, which Backport Core rolls
> with its own per-position random (Update Aquatic's ruins are 1.13's, not 1.20's, so they are not vanilla's block
> for block anyway); the same roll is made here, so the five come from blocks that are really there.

### `StructuresContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/StructuresContent.java`

> Stream St: everywhere 1.20 puts suspicious sand and gravel.
>
> <ul>
>   <li><b>Trail ruins</b> ({@link TrailRuinsStructure}): 1.20.1's structure set, structure, pools, processor lists,
>       tags and 84 templates, unchanged, laid out by 1.20.1's jigsaw rules ({@link TrailLayout}), placed by Backport
>       Core's templates and scattered driver, buried 15 blocks under the surface, with suspicious gravel from the
>       {@code capped} archaeology processors ({@link Archaeology}). {@code /locate structure minecraft:trail_ruins}.</li>
>   <li><b>Desert pyramids</b> ({@link DesertPyramids}): 1.20's cellar and its suspicious sand, in whichever
>       generator's pyramid (1.12.2's, Backport Core's, Caves &amp; Cliffs').</li>
>   <li><b>Desert wells</b> ({@link DesertWells}): 1.20's well in 1.12.2's terrain.</li>
>   <li><b>Ocean ruins</b> ({@link OceanRuins}): Update Aquatic's, when it is installed.</li>
> </ul>
> All of it needs the archaeology stream's blocks; with archaeology off nothing here generates. The music disc
> <b>Relic</b> (trail ruins' rare loot) is registered here; archaeology's loot adds it to the table.

### `TrailLayout`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/TrailLayout.java`

> 1.20.1's jigsaw assembly ({@code JigsawPlacement.addPieces} and its {@code Placer}), draw for draw, for trail ruins:
> the start piece's rotation and element, the start projected to {@code WORLD_SURFACE_WG} at its middle plus the start
> height, then breadth first to the depth, each jigsaw (shuffled) trying its pool's elements and then the fallback's
> (shuffled), each in shuffled rotations, inside a box {@code max_distance_from_center} out from the start, or the
> parent's own box for a joint inside it. Records the jigsaw junctions as 1.20.1 does, for the terrain's beard.
>
> <p>The stub is ours; the placer is Backport Core's {@link ModernJigsaw} (1.20+'s, {@code Util.shuffle}'s n - 1
> draws, the junctions kept), on Core's pools, elements and templates.

### `TrailRuins`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/TrailRuins.java`

> Trail ruins' settings, read from 1.20.1's own files in this jar: {@code worldgen/structure/trail_ruins.json} (start
> pool, size, start height, projection, max distance, terrain adaptation, biome tag) and
> {@code worldgen/structure_set/trail_ruins.json} (the {@code random_spread} grid). Nothing is typed in by hand; the
> self-test pins the values 1.20.1 ships (34, 8, 83469867; size 7; y -15 on the surface; 80; bury).

### `TrailRuinsPiece`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/TrailRuinsPiece.java`

> One trail ruins piece: 1.20.1's {@code PoolElementStructurePiece} with a {@code SinglePoolElement}. Backport Core
> places the file and its {@code rule} processors (gravel to dirt and coarse dirt, mud bricks to packed mud); this adds
> what Core leaves out, the {@code capped} archaeology processors that turn some of the gravel into suspicious gravel
> with the common or rare table ({@link Archaeology}). As 1.20.1's piece it tells the terrain how it meets the ground
> ({@link TerrainAdaptation.AdaptingPiece}: rigid, its ground level delta, its jigsaw junctions) for {@code bury}.

### `TrailRuinsStructure`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/TrailRuinsStructure.java`

> 1.20.1's trail ruins: structure set {@code trail_ruins} (its {@code random_spread} grid, from vanilla's file), the
> jigsaw structure of {@link TrailLayout}, valid where the stub's biome is in {@code #has_structure/trail_ruins}
> (taiga, snowy taiga, both old growth taigas, old growth birch forest, jungle). Built from the populate step by
> Backport Core's scattered driver, so it works on any terrain: the start sits 15 blocks under the surface at its
> middle, as 1.20's {@code start_height} and {@code project_start_to_heightmap} put it, so the ruins are buried in
> 1.12.2's terrain as in 1.20's; a terrain that adapts to structures (Caves &amp; Cliffs' 1.18 generator) also gets
> 1.20's {@code bury} around the pieces.

### `VanillaRandom`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/VanillaRandom.java`

> 1.20's random helpers, draw for draw. {@code LegacyRandomSource} is {@link java.util.Random}'s generator (same seed
> scrambling, {@code next}, {@code nextInt}, {@code nextLong}, {@code nextFloat}), so a plain {@code Random} stands in.

### `VanillaTemplate`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/VanillaTemplate.java`

> A structure file's blocks in the order 1.20's {@code StructureTemplate} keeps them ({@code loadPalette} and
> {@code buildInfoList}): the full blocks, then the other blocks without data, then the blocks with data, each sorted by
> y, then x, then z. The order is what a {@code capped} processor's shuffle picks from, so this is read from the file
> itself (Backport Core's {@code ModernTemplate} keeps jigsaws and structure blocks apart and does not need the order).
>
> <p>"Full" is 1.20's {@code !hasDynamicShape() && isCollisionShapeFullBlock}: {@link #full} answers it by today's
> block name and properties for every block the archaeology structures' files have, and by name pattern for the rest.

## com.canoestudio.retrofuturetrailsandtales.wolf

### `ItemWolfArmor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/ItemWolfArmor.java`

> 1.20.5's wolf armor: an {@code AnimalArmorItem} of the armadillo material, canine body type, with an overlay.
>
> <ul>
>   <li>One per stack, 64 durability ({@code ArmorItem.Type.BODY.getDurability(4)}: 16 x 4).</li>
>   <li>Not enchantable, at the table or with books ({@code AnimalArmorItem.isEnchantable} is false).</li>
>   <li>Repaired in an anvil with armadillo scutes (the material's repair ingredient).</li>
>   <li>Dyeable: the color is kept where 1.12.2 keeps leather's ({@code display.color}), which also gives it
>       1.12.2's "Dyed" / "Color: #RRGGBB" tooltip line.</li>
> </ul>

### `RecipeWolfArmorDye`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/RecipeWolfArmorDye.java`

> 1.20.5's {@code ArmorDyeRecipe} for wolf armor: one wolf armor and at least one dye anywhere in the grid,
> nothing else. The color is mixed as 1.20.5's {@code DyedItemColor.applyDyes} mixes it (the item's own color,
> if any, counts as one more dye). Dyes are any item the ore dictionary calls a dye.

### `WolfArmor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfArmor.java`

> A wolf's body armor: 1.20.5's {@code Wolf.actuallyHurt}, {@code hurtArmor}, {@code Crackiness} and the armor's
> attribute modifier.

### `WolfContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfContent.java`

> Stream W: wolves (1.20.5's wolf armor, wolf variants and tamed-wolf changes).
>
> <p>1.12.2's own {@code EntityWolf} stays the wolf; everything 1.20.5 adds is kept in {@link WolfData} and done
> from events, so nothing replaces or patches the vanilla class.
>
> <ul>
>   <li>Item {@code wolf_armor} ({@link ItemWolfArmor}): six armadillo scutes, dyeable in the grid
>       ({@link RecipeWolfArmorDye}) and washed in a cauldron.</li>
>   <li>The owner of a tamed adult wolf puts it on, takes it off with shears (not while cursed with binding, unless
>       in creative) and, with the wolf sitting, repairs it with a scute: an eighth of its durability each.</li>
>   <li>Worn, it absorbs all damage but {@link WolfArmor#BYPASSES_WOLF_ARMOR}, cracking in three stages, and
>       drops when the wolf dies.</li>
>   <li>Variants ({@link WolfVariant}): a new wolf takes its biome's; a pup one parent's at random; a wolf saved
>       before this mod stays pale.</li>
>   <li>Tamed wolves (1.20.5): 40 health (a tamed wolf from an older world has its health doubled once, as 1.20.5's
>       {@code FixWolfHealth} does), food heals twice its hunger value, whining below 20 health, and damage from
>       mobs is no longer halved first - which also leaves a snow golem's snowball with only its knockback.</li>
>   <li>Spawning ({@link WolfSpawns}).</li>
>   <li>Advancements <i>Good as New</i>, <i>Shear Brilliance</i> and <i>The Whole Pack</i>, under husbandry.</li>
> </ul>

### `WolfData`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfData.java`

> What 1.20.5 adds to a wolf, kept beside 1.12.2's: its variant, its body armor and whether its health was raised
> to 1.20.5's tamed 40.
>
> <p>Saved under {@code ForgeCaps/retrofuturetrailsandtales:wolf} as {@code variant} (1.20's id, such as
> {@code minecraft:ashen}), {@code body_armor} (the item) and {@code health40}. A wolf saved before this mod has
> none of it: its variant stays unset until it joins the world, where {@link WolfContent} makes it pale.

### `WolfHooks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfHooks.java`

> Hooks for patches P5 ({@code EntityWolf}) and P6 ({@code WorldEntitySpawner}), and 1.20.6's wolf panic goal.
>
> <ul>
>   <li><b>Pack variant</b> (1.20.5's {@code Wolf.finalizeSpawn} and {@code WolfPackData}): the first wolf of a spawned
>       pack takes its biome's variant and hands it on in the spawn data 1.12.2 passes from one wolf of a pack to the
>       next ({@code onInitialSpawn}'s {@code IEntityLivingData}); the rest take the same.</li>
>   <li><b>The {@code variant} tag</b>: 1.20.5 saves a wolf's variant as {@code variant} at the entity's top level, so
>       {@code /summon minecraft:wolf ~ ~ ~ {variant:"minecraft:ashen"}} and a spawn egg's {@code EntityTag} set it.
>       Read and written beside this mod's capability.</li>
>   <li><b>Creature spawn chance</b> at chunk generation ({@code MobSpawnSettings.creatureGenerationProbability}):
>       1.20.5's badlands 0.03 and wooded badlands 0.04 (1.12.2: 0.1 for every biome).</li>
> </ul>

### `WolfNetwork`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfNetwork.java`

> Stream W's packets (ids 70 and 71 of its block 70-74).
>
> <ul>
>   <li>70, {@link State}: a wolf's variant and body armor, which 1.20 keeps in synced entity data. Sent to a
>       player who starts tracking the wolf and to every tracker when either changes.</li>
>   <li>71, {@link ArmorBroke}: the body armor broke - 1.20's entity event 65 (break sound and item particles,
>       played by each client).</li>
> </ul>
> Handlers run on the client thread through {@code wolf.client.WolfClient}, named only inside method bodies.

### `WolfSpawns`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfSpawns.java`

> Where wolves spawn: 1.20.5's biome builders ({@code OverworldBiomes}) and spawn rule.
>
> <ul>
>   <li>1.12.2 already has 1.20's wolves in every taiga (8, 4-4) and the forest (5, 4-4). 1.20 adds the savanna
>       plateau (8, 4-8), the sparse jungle - 1.12.2's jungle edge (8, 2-4) - and the wooded badlands - 1.12.2's
>       mesa plateau F (2, 4-8); the grove (1, 1-1) is Caves &amp; Cliffs' biome and gets its wolves when it has
>       none. A biome with 1.18's name gets 1.20's entry too when it has no wolves, so 1.18-style terrain needs no
>       code of its own. Others call {@link #addSpawns(Biome)} or read {@link #forBiomePath(String)}.</li>
>   <li>The spawn rule is 1.20.5's {@code checkWolfSpawnRules}: on {@code #wolves_spawnable_on} (grass, snow,
>       snow blocks, coarse dirt, podzol) with a raw light above 8.</li>
> </ul>

### `WolfVariant`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfVariant.java`

> 1.20.5's nine wolf variants ({@code WolfVariants}) and the biomes that choose them.
>
> <p>Vanilla picks the variant whose biome set holds the biome a wolf spawns in, else pale. The sets are 1.20's
> (taiga; savannas; grove; old growth pine taiga; snowy taiga; jungles; forest; old growth spruce taiga;
> badlands), matched here by registry path in any namespace, under 1.12.2's names and 1.18's: 1.12.2's hills and
> "M" biomes are the ones 1.18 folded into each. The grove belongs to Caves &amp; Cliffs and is found by its path
> only, so nothing links against that mod.

## com.canoestudio.retrofuturetrailsandtales.wolf.client

### `ModelBabyWolf`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/client/ModelBabyWolf.java`

> 26.1's {@code BabyWolfModel} (26.3's {@code createBodyLayer}, 32 x 32, for the {@code *_baby} textures) with
> {@code WolfModel.setupAnim}: tail wag, sitting, the begging head tilt and shaking dry. Drawn at full size: 1.12.2's
> child shrinking is not applied, as 26.3 draws its baby models.
>
> <p>The tail's raise comes from the renderer's {@code handleRotationFloat} (1.20's tail angle, as for the adult),
> the walk from 1.12.2's limb swing, which 1.12.2 already triples for children as 26.3 does.

### `ModelWolfArmor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/client/ModelWolfArmor.java`

> 1.20.5's {@code ModelLayers.WOLF_ARMOR}: the wolf model with every cube inflated by 0.2. It is 1.12.2's wolf
> model (the one the wolf under it is drawn with, so the two move as one) with its cubes rebuilt inflated.

### `RenderWolfVariant`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/client/RenderWolfVariant.java`

> 1.20.5's {@code WolfRenderer} in place of 1.12.2's: the variant's wild, tame and angry textures, the tail
> height from the share of health lost (1.20's {@code getTailAngle}, which 1.12.2 counts in health points), and
> the armor layer drawn before the collar.
>
> <p>While Core's {@code VanillaRevisions.babyModels()} (26.1 installed, as with Game Drops Backport), a puppy is
> 26.3's: {@code BabyWolfModel}, the variant's {@code _baby}, {@code _tame_baby} and {@code _angry_baby} textures,
> {@code wolf_collar_baby} and no armor (26.3's {@code WolfArmorLayer} skips babies).

### `WolfClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/client/WolfClient.java`

> Client parts of the wolves stream: the wolf renderer, wolf armor's item colors and dyed model, and the wolf
> state the server sends.

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/ModConfig.java`

- **L266-L266** [Javadoc] → `public enum ModdedArmorTrims`
  > {@link Smithing#moddedArmorTrims}.
- **L440-L440** [Javadoc] → `public static final class EventHandler`
  > Saves edits made in the in-game config screen.

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/PatchCheck.java`

- **L11-L11** [Javadoc] → `private static final String[] COMMON`
  > Targets on both sides, by patch.
- **L43-L43** [Javadoc] → `private static final String[] CLIENT`
  > Client-only targets.
- **L53-L53** [Javadoc] → `public static List<String> targets(boolean client)`
  > Every class a transformer of this mod patches on the given side.
- **L62-L62** [Javadoc] → `static void runIfAsked()`
  > Runs the check when the property asks for it (Core's {@code PatchCheck.verifyPatchedClasses}).

### `RetroFutureTrailsAndTales`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/RetroFutureTrailsAndTales.java`

- **L34-L37** [Javadoc] → `public static final BiomeWeights BIOME_WEIGHTS`
  > How often each of this mod's biomes generates: its lines in Backport Core's one {@code biomes.weights} list
  > (Core 1.6.0), set on Core's Biome Weights page. Core read this mod's own list, from before, across once.
- **L108-L112** [Javadoc] → `public void serverStarted(FMLServerStartedEvent event)`
  > Starts the headless self-test when a test build asks for one ({@code -Pselftest=<stream>}).
  >
  > <p>Reached by name, so a release jar - which has no test classes - never links against them.

### `ArchaeologyContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ArchaeologyContent.java`

- **L79-L79** [Javadoc] → `public static BlockSuspicious suspiciousSand`
  > All null when the stream is off.
- **L85-L85** [Javadoc] → `public static final Map<String, Item> SHERD_ITEMS`
  > Sherd name ("angler") to item.
- **L188-L188** [Javadoc] → `static void lootGenerated(EntityPlayerMP player, ResourceLocation table)`
  > A player rolled a suspicious block's loot table: the table's criterion of <i>Respecting the Remnants</i>.
- **L232-L235** [Javadoc] → `public static void onBreak(BlockEvent.BreakEvent event)`
  > Breaking a pot with a pot-breaking tool cracks it first (vanilla's {@code playerWillDestroy}), so its
  > break effect is the shatter and its drops are the sherds. Lowest priority, after anything that cancels.
- **L247-L247** [Javadoc] → `public static void onProjectileImpact(ProjectileImpactEvent event)`
  > Arrows, snowballs, eggs, fireballs, wither skulls and tridents shatter pots (1.20's impact projectiles).
- **L273-L273** [Javadoc] → `static boolean mayInteract(Entity projectile, World world, BlockPos pos)`
  > Vanilla's {@code Projectile.mayInteract}: a player's may edit there; a mob's only with mob griefing on.
- **L292-L298** [Javadoc] → `public static boolean placeSuspicious(World world, BlockPos pos, boolean gravel, ResourceLocation table, long seed, int flags)`
  > Places suspicious sand ({@code gravel} false) or gravel holding a loot table, with the given flags.
  > Other streams and mods can do the same by name: the block, then {@code LootTable}/{@code LootTableSeed}
  > in its tile entity's NBT.
  >
  > @return false when the stream is off or the block could not be set
- **L312-L312** [Javadoc] → `public static Item sherd(String name)`
  > @return this mod's sherd item for a name such as "angler", or null

### `ArchaeologyLoot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ArchaeologyLoot.java`

- **L76-L76** [Javadoc] → `private static void dye(LootPool pool, String name, int vanillaMeta)`
  > Village &amp; Pillage's 1.14 dye when installed, else 1.12.2's dye of that color.
- **L99-L102** [Javadoc] → `static final class SetStewEffect extends LootFunction`
  > 1.20.6's {@code set_stew_effect} for the desert well: one of six effects at random, its duration in
  > whole seconds from the range (ticks for an instant effect, as vanilla), written in 1.14's stew NBT.

### `BlockDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/BlockDecoratedPot.java`

- **L55-L55** [Javadoc] → `private static final AxisAlignedBB SHAPE`
  > 1.20's shape: a 14-wide column, full height.
- **L58-L61** [Javadoc] → `public static Predicate<BlockPos> localShattering`
  > Client hook: true while the local player is breaking the pot at this position with a tool that shatters it. The breaking
  > player's own client plays the break sound from the state it still has, which is not cracked yet.
- **L225-L225** [Javadoc] → `static final net.minecraft.util.ResourceLocation MACE`
  > Tricky Trials Backport's mace (1.21).
- **L228-L231** [Javadoc] → `public static boolean breaksPots(ItemStack stack)`
  > 1.20's {@code breaks_decorated_pots} item tag: swords, axes, pickaxes, shovels, hoes, the trident; and 1.21's mace,
  > which exists only with Tricky Trials Backport.
- **L252-L252** [Javadoc] → `public static boolean shatters(ItemStack mainHand)`
  > True if breaking with this main-hand item cracks the pot (vanilla's {@code playerWillDestroy}).
- **L257-L257** [Javadoc] → `public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest)`
  > Keeps the tile entity until the drops are made (as the flower pot does).
- **L304-L304** [Javadoc] → `public void breakBlock(World world, BlockPos pos, IBlockState state)`
  > Whatever it holds spills out when it goes, however it goes (vanilla's {@code onRemove}).
- **L319-L324** [Javadoc] → `public void shatter(World world, BlockPos pos, IBlockState state, @Nullable net.minecraft.entity.Entity projectile)`
  > A projectile shatters it ({@link ArchaeologyContent} calls this from the impact event): 1.20's
  > {@code destroyBlock(pos, true, projectile)}, which also posts {@code block_destroy} from the projectile.
  > 1.12.2's {@code World.destroyBlock} done by hand (break effect, drops, air): it takes no entity, and Backport
  > Core 1.5.0 posts a {@code block_destroy} of its own from it (P82), with no source, which would make two.

### `BlockSuspicious`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/BlockSuspicious.java`

- **L36-L36** [Javadoc] → `public static final int TICK_DELAY`
  > Vanilla's {@code BrushableBlock.TICK_DELAY}.
- **L56-L56** [Javadoc] → `public IBlockState turnsInto()`
  > @return the block brushing it to the end leaves behind: sand or gravel
- **L101-L101** [Javadoc] → `public void onBlockAdded(World world, BlockPos pos, IBlockState state)`
  > 1.20's {@code onPlace}; nothing while a chunk populates, as 1.20's world generation calls no {@code onPlace}.
- **L109-L109** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos)`
  > 1.20's {@code updateShape}; nothing while a chunk populates, as 1.20's world generation sends no updates.
- **L140-L140** [Javadoc] → `public void onEndFalling(World world, BlockPos pos, IBlockState fallingState, IBlockState hitState)`
  > Where it lands it breaks (vanilla's {@code onBrokenAfterFall}: the block-break effect, no drop).
- **L180-L185** [Javadoc] → `public boolean canSustainPlant(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing direction, IPlantable plantable)`
  > 1.20: suspicious sand is in {@code #sand}, so cactus, dead bushes and sugar cane (beside water) grow on it as on
  > sand ({@code CactusBlock}, {@code #dead_bush_may_place_on}, {@code SugarCaneBlock}). Suspicious gravel is in
  > neither {@code #sand} nor {@code #dirt}, so it holds none of them. 1.12.2's default answers by block, and knew
  > neither.
- **L208-L211** [Javadoc] → `public int getDustColor(IBlockState state)`
  > 1.20's suspicious blocks are not falling blocks there, so their falling dust takes the block's map
  > color (sand's, stone's) rather than sand's dust color.

### `ItemBrush`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ItemBrush.java`

- **L33-L33** [Javadoc] → `public static final int ANIMATION_DURATION`
  > Vanilla's {@code ANIMATION_DURATION}: one stroke every 10 ticks.
- **L45-L48** [Javadoc] → `public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > Starts brushing when a block is in reach. FAIL keeps 1.12.2 from swinging the arm (vanilla's
  > CONSUME); the other hand is kept from using its item meanwhile by {@link ArchaeologyContent}.
- **L105-L108** [Javadoc] → `static RayTraceResult hitResult(EntityPlayer player)`
  > What the player is looking at within block reach, entities included (vanilla's
  > {@code getHitResultOnViewVector}): the block hit, or an ENTITY or MISS result.
- **L137-L137** [Javadoc] → `private static void spawnDustParticles(World world, RayTraceResult hit, IBlockState state, Vec3d view, EnumHandSide arm)`
  > Vanilla's dust spray: 7-11 block particles off the hit point, swept along the face.
- **L177-L177** [Javadoc] → `public static float brushing(ItemStack stack, @Nullable EntityLivingBase entity)`
  > The {@code brushing} model predicate (1.20's item property): stroke progress, 0 when not in use.

### `ItemDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/ItemDecoratedPot.java`

- **L23-L23** [Javadoc] → `public static Item[] sherds(ItemStack stack)`
  > @return back, left, right, front of a pot stack

### `Population`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/Population.java`

- **L35-L35** [Javadoc] → `public static synchronized boolean active(World world)`
  > @return true while any chunk of this world is being populated
- **L54-L54** [Javadoc] → `public static synchronized long marked()`
  > @return how many times a chunk was marked as populating since the game started (for the self-test)
- **L85-L85** [Javadoc] → `static final class Edge implements IWorldGenerator`
  > The first (begin) and last (end) of the world generators {@code GameRegistry.generateWorld} runs.

### `RecipeDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/RecipeDecoratedPot.java`

- **L22-L22** [Javadoc] → `public static boolean isIngredient(ItemStack stack)`
  > 1.20's {@code decorated_pot_ingredients} tag: brick or a sherd.
- **L39-L39** [Javadoc] → `static final int[] SLOTS`
  > Grid slots of back, left, right, front, on a 3-wide grid.
- **L73-L73** [Javadoc] → `static boolean onlySherds(net.minecraft.inventory.IInventory grid)`
  > @return true if every face of this grid is a sherd (<i>Careful Restoration</i>)

### `TileDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/TileDecoratedPot.java`

- **L34-L34** [Javadoc] → `public static final int EVENT_POT_WOBBLES`
  > Block event id for a wobble; its parameter is the {@link Wobble} ordinal.
- **L37-L37** [Javadoc] → `private final Item[] sherds`
  > Back, left, right, front, as 1.20's {@code PotDecorations.ordered()}.
- **L44-L44** [Javadoc] → `public long wobbleStartedAtTick`
  > Client: when the last wobble started, and which.
- **L124-L124** [Javadoc] → `public Item[] sherds()`
  > @return back, left, right, front (bricks for plain faces)
- **L143-L143** [Javadoc] → `public static ItemStack potItem(Item pot, Item[] sherds)`
  > @return the pot as an item with these faces (1.20's {@code createDecoratedPotItem})
- **L171-L171** [Javadoc] → `static Item[] readSherds(NBTTagCompound tag)`
  > Reads a {@code sherds} list into back, left, right, front; unknown or missing ids are bricks.
- **L205-L205** [Javadoc] → `public int comparatorSignal()`
  > Vanilla's container signal for one slot of one stack.

### `TileSuspicious`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/TileSuspicious.java`

- **L43-L47** [Javadoc] → `public boolean brush(long time, EntityPlayer player, EnumFacing face)`
  > One brush stroke at game time {@code time}.
  >
  > @return true if this stroke finished the block (the brush then loses one durability)
- **L72-L72** [Javadoc] → `void unpackLootTable(@Nullable EntityPlayer player)`
  > Rolls the loot table, once.
- **L129-L129** [Javadoc] → `public void checkReset()`
  > From the block's scheduled tick: winds the brushing back once it is left alone.
- **L187-L187** [Javadoc] → `public void setItem(ItemStack stack)`
  > Sets the buried item directly (creative, tests); clears any loot table.
- **L232-L232** [Javadoc] → `public NBTTagCompound getUpdateTag()`
  > The client draws the item poking out of the brushed face: it needs the item and the face.

### `ArchaeologyClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/client/ArchaeologyClient.java`

- **L43-L43** [Javadoc] → `public void registerModels(net.minecraftforge.client.event.ModelRegistryEvent event)`
  > Called from the item registry event's end: the items exist by then.
- **L94-L94** [Javadoc] → `public void renderHand(RenderSpecificHandEvent event)`
  > 1.20's {@code applyBrushTransform}: the brush sweeps back and forth once per stroke.

### `PotModel`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/client/PotModel.java`

- **L29-L29** [Javadoc] → `final ModelRenderer[] sides`
  > Back, left, right, front, as the faces are stored.
- **L70-L70** [Javadoc] → `void render(Item[] sherds)`
  > Draws the whole pot in block space (0-1) with these faces; the caller has set up the transform.
- **L88-L92** [Javadoc] → `static ResourceLocation pattern(Item item)`
  > The pattern for a face: a sherd {@code <ns>:<x>_pottery_sherd} draws
  > {@code <ns>:textures/entity/decorated_pot/<x>_pottery_pattern.png} when that texture exists (so another
  > mod's sherds bring their own); a brick, or a sherd without one, the plain side.
- **L115-L115** [Javadoc] → `private static final class NorthFace extends ModelBox`
  > A zero-depth box that draws only its north face, as 1.20's {@code EnumSet.of(Direction.NORTH)}.

### `RenderDecoratedPot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/archaeology/client/RenderDecoratedPot.java`

- **L50-L50** [Javadoc] → `public static class ItemRenderer extends TileEntityItemStackRenderer`
  > The pot's item, drawn by the same model (its item model is {@code builtin/entity}).

### `AnimationClock`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/AnimationClock.java`

- **L26-L26** [Javadoc] → `public void fastForward(int ticks, float speed)`
  > 1.20's {@code fastForward(ticks, speed)}: moves a started animation this many ticks on.
- **L33-L33** [Javadoc] → `public long timeInMillis(float ageInTicks)`
  > @return milliseconds since the start at this (partial) tick

### `ArmadilloAdvancements`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloAdvancements.java`

- **L30-L30** [Javadoc] → `public static final String ARMADILLO_CRITERION`
  > 1.20.5's criterion name.
- **L60-L60** [Javadoc] → `public static void check(MinecraftServer server)`
  > Changes the loaded Two by Two if it is new; public for the self-test.

### `ArmadilloBrain`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloBrain.java`

- **L33-L33** [Javadoc] → `static final int DANGER_MEMORY_TICKS`
  > 1.20.5's scare sensor: how long a scare is remembered, and how often it scans.
- **L36-L36** [Javadoc] → `static final int BALL_UP_STAY_IN_STATE`
  > 1.20.5's {@code ArmadilloBallUp}: the longest it stays balled up, and the "danger still around" mark.
- **L39-L39** [Javadoc] → `static final Set<String> PANIC_ENVIRONMENTAL_CAUSES`
  > 26.3's {@code panic_environmental_causes} damage types, as 1.12.2 names them (and freezing).
- **L51-L51** [Javadoc] → `List<EntityLivingBase> nearest`
  > The nearest living entities within the follow range, closest first; null until the first scan.
- **L53-L53** [Javadoc] → `List<EntityLivingBase> visible`
  > Those of them the armadillo can see; null until the first scan.
- **L57-L57** [Javadoc] → `int temptationCooldown`
  > Ticks left, or -1 when absent.
- **L62-L62** [Javadoc] → `int danger`
  > Ticks until the danger memory expires; 0 when absent.
- **L148-L148** [Javadoc] → `void updateActivity()`
  > 1.20.5's {@code ArmadilloAi.updateActivity}: panic if its conditions hold, else idle.
- **L157-L157** [Javadoc] → `void detectDanger()`
  > 1.20's {@code setMemoryWithExpiry(DANGER_DETECTED_RECENTLY, true, 80)}.
- **L217-L217** [Javadoc] → `private void senseLiving()`
  > 1.20's NearestLivingEntitySensor: living entities within the follow range (16), and the visible ones.
- **L234-L237** [Javadoc] → `private boolean targetable(EntityLivingBase e, double range)`
  > 1.20's non-combat {@code TargetingConditions} with a range: not a spectator, and within the range scaled
  > by how visible the entity is (sneaking 0.8; invisible 0.7 times its armor cover, at least 0.1).
- **L256-L256** [Javadoc] → `private void senseTemptation()`
  > 1.20's TemptingSensor: the closest player within 10 (current Java's tempt range) holding spider eyes.
- **L276-L276** [Javadoc] → `Vec3d landPos(int xz, int y)`
  > 1.20's {@code LandRandomPos.getPos}: a random standing spot on land, as 1.12.2 finds one.
- **L282-L282** [Javadoc] → `private BlockPos lookForWater()`
  > 1.20's {@code AnimalPanic.lookForWater}: the nearest water within 5 across and 1 up or down.
- **L304-L304** [Javadoc] → `static final class Look`
  > 1.20's look target: an {@code EntityTracker} (at the eyes or the feet) or a {@code BlockPosTracker}.
- **L329-L329** [Javadoc] → `static final class WalkTarget`
  > 1.20's {@code WalkTarget}: a block or an entity, a speed multiplier and how close is close enough.
- **L357-L357** [Javadoc] → `abstract class Behavior`
  > 1.20's {@code Behavior}: a random run time between min and max, entry conditions, start/tick/stop.
- **L369-L369** [Javadoc] → `boolean memoriesOk()`
  > The memory conditions of 1.20's entry map.
- **L419-L419** [Javadoc] → `abstract class OneShot extends Behavior`
  > 1.20's one-shot behaviors: run for the tick they start in.
- **L442-L442** [Javadoc] → `final class RunOne extends Behavior`
  > 1.20's {@code RunOne}: a shuffled weighted list; the first child that starts is the one that runs.
- **L448-L448** [Javadoc] → `RunOne(boolean needsNoWalkTarget)`
  > @param needsNoWalkTarget 1.20's {@code WALK_TARGET: VALUE_ABSENT} entry condition
- **L513-L513** [Javadoc] → `final class Swim extends Behavior`
  > 1.20's {@code Swim(0.8)}: jump in water or lava, 80% of ticks (the armadillo's eyes are below 0.4).
- **L537-L540** [Javadoc] → `final class Panic extends Behavior`
  > 1.20.5's {@code ArmadilloPanic(2.0)}: current Java's {@code AnimalPanic} for environmental damage (fire,
  > lava, cactus, magma, lightning, freezing) remembered by the hurt-by sensor; it unrolls first.
- **L590-L590** [Javadoc] → `final class LookAtTarget extends Behavior`
  > 1.20's {@code LookAtTargetSink(45, 90)}.
- **L627-L631** [Javadoc] → `final class MoveToTarget extends Behavior`
  > 1.20's {@code MoveToTargetSink}, which does not start while the armadillo is rolled up: follows the walk
  > target's path for 150-250 ticks, repaths when the target moves more than two blocks, and on a failed
  > path walks towards it; when stuck it waits up to 40 ticks before trying again.
- **L702-L702** [Javadoc] → `private boolean stuck()`
  > 1.12.2's navigator gives up on a path it cannot follow by clearing it; 1.20 calls that stuck.
- **L707-L710** [Javadoc] → `boolean reached(WalkTarget target)`
  > 1.20: reached when the target block is within its close-enough distance (Manhattan) of the mob's block.
  > Measured from the node 1.12.2's navigator walked the mob to ({@code node + (int) (width + 1) / 2}).
- **L742-L742** [Javadoc] → `final class CountDownTemptation extends Behavior`
  > 1.20's {@code CountDownCooldownTicks(TEMPTATION_COOLDOWN_TICKS)}.
- **L774-L774** [Javadoc] → `final class CountDownGaze extends Behavior`
  > 1.20's {@code CountDownCooldownTicks(GAZE_COOLDOWN_TICKS)}.
- **L806-L806** [Javadoc] → `final class RollingOut extends OneShot`
  > 1.20.5's {@code ARMADILLO_ROLLING_OUT}: with no danger remembered, a rolled-up armadillo unrolls.
- **L820-L820** [Javadoc] → `final class LookAtPlayerSometimes extends OneShot`
  > 1.20's {@code SetEntityLookTargetSometimes.create(PLAYER, 6, 30-60)}.
- **L843-L843** [Javadoc] → `private boolean tickDownAndCheck()`
  > 1.20's {@code Ticker.tickDownAndCheck}: true once every 30-60 calls.
- **L853-L853** [Javadoc] → `final class MakeLove extends Behavior`
  > 1.20's {@code AnimalMakeLove(ARMADILLO, 1.0, 1)}.
- **L892-L892** [Javadoc] → `private void lockGazeAndWalk(EntityArmadillo other)`
  > 1.20's {@code BehaviorUtils.lockGazeAndWalkToEachOther}.
- **L928-L928** [Javadoc] → `final class FollowTemptation extends Behavior`
  > 1.20's {@code FollowTemptation}, 1.25 fast, close enough at 1 block (baby) or 2.
- **L977-L977** [Javadoc] → `final class FollowAdult extends OneShot`
  > 1.20's {@code BabyFollowAdult.create(5-16, 1.25)}: a baby walks to an adult 5 to 17 blocks away.
- **L996-L996** [Javadoc] → `final class RandomLookAround extends Behavior`
  > 1.20's {@code RandomLookAround(150-250, 30, 0, 0)}: glance up to 30 degrees aside, level.
- **L1020-L1020** [Javadoc] → `final class RandomStroll extends OneShot`
  > 1.20's {@code RandomStroll.stroll(1.0)}: a land spot within 10 across and 7 up or down.
- **L1035-L1035** [Javadoc] → `final class WalkToLookTarget extends OneShot`
  > 1.20's {@code SetWalkTargetFromLookTarget.create(1.0, 3)}.
- **L1049-L1049** [Javadoc] → `final class DoNothing extends Behavior`
  > 1.20's {@code DoNothing(30, 60)}.
- **L1063-L1068** [Javadoc] → `final class BallUp extends Behavior`
  > 1.20.5's {@code ArmadilloBallUp}: on the ground it rolls up, and stays rolled up for up to 5 minutes while
  > it feels threatened. Rolling for more than 10 ticks it is rolled up (the landing sound if on the ground);
  > rolled up, it peeks out every 150-450 ticks while danger was seen within the last 5 ticks of the memory,
  > and starts unrolling when the memory has under 30 ticks left; new danger while unrolling rolls it back up.

### `ArmadilloContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloContent.java`

- **L38-L38** [Javadoc] → `public static final ResourceLocation BRUSH_ID`
  > The archaeology stream's brush.
- **L56-L56** [Javadoc] → `public static Item scute`
  > Null when the stream is off.
- **L72-L72** [Javadoc] → `public static boolean isBrush(ItemStack stack)`
  > @return true for the brush (the archaeology stream's item, recognized by name)
- **L77-L77** [Javadoc] → `public static void preInit()`
  > Pre-init: the loot tables.
- **L85-L85** [Javadoc] → `public static void init()`
  > Init: spawns and the dispenser's brush, which need every biome and item registered.
- **L125-L125** [Javadoc] → `public static void spiderJoins(EntityJoinWorldEvent event)`
  > 1.20.5: spiders (and so cave spiders) avoid an armadillo that is not rolled up, priority 2.
- **L136-L139** [Javadoc] → `public static void checkSpawn(LivingSpawnEvent.CheckSpawn event)`
  > 1.20.5's spawn rules hold for chunk-generation spawns too, which 1.12.2 places without asking the mob:
  > an armadillo that would not spawn there naturally is turned away.
- **L150-L154** [Javadoc] → `private static void registerBrushDispensing()`
  > 1.20.5's brush in a dispenser: brushes the first adult armadillo in the block in front (16 durability, the
  > brush breaking when used up); with none it fails (click) and keeps the brush. When another behavior was
  > already registered for the brush, that one runs when there is no armadillo.
- **L166-L166** [Javadoc] → `static final class BrushDispenseBehavior implements IBehaviorDispenseItem`
  > Chooses between brushing an armadillo and the brush's earlier behavior (1.12.2's {@code dispense} is final).
- **L191-L191** [Javadoc] → `static final class Brushing extends Bootstrap.BehaviorDispenseOptional`
  > 1.20.5's optional dispense behavior: the click of a failed dispense when nothing was brushed.

### `ArmadilloSpawns`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloSpawns.java`

- **L13-L13** [Javadoc] → `public static final int[] SAVANNA`
  > {weight, min, max}
- **L33-L33** [Javadoc] → `public static int[] forBiomePath(String path)`
  > @return {weight, min, max} for a biome registry path (1.12.2 or 1.18 name), or null where none spawn
- **L39-L39** [Javadoc] → `public static void addAll()`
  > Adds armadillos to every registered biome they spawn in; called from init.
- **L46-L46** [Javadoc] → `public static void addSpawns(Biome biome)`
  > Adds armadillos to this biome's creature list if it is one they spawn in, once.

### `ArmadilloState`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/ArmadilloState.java`

- **L49-L49** [Javadoc] → `public String serializedName()`
  > 1.20's saved name ({@code "state"} in the entity's NBT).
- **L54-L54** [Javadoc] → `public static ArmadilloState fromName(String name)`
  > @return the state saved under this name, or idle (1.20's codec default)
- **L64-L64** [Javadoc] → `public static ArmadilloState byId(int id)`
  > @return the state with this network id (1.20's ids are the ordinals), or idle when out of range

### `EntityArmadillo`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/EntityArmadillo.java`

- **L51-L51** [Javadoc] → `public static final float BABY_EYE_HEIGHT`
  > Current Java's baby eye height (1.20.5 scaled the adult's).
- **L55-L55** [Javadoc] → `public static final byte EVENT_PEEK`
  > Entity event: peek out of the shell (1.20.5's 64), which plays the peek animation and sound on clients.
- **L107-L107** [Javadoc] → `public void setScaleForAge(boolean child)`
  > 1.20.5's {@code getAgeScale}: a baby is 0.6 the size (1.12.2's default is half).
- **L144-L144** [Javadoc] → `public int scuteTime()`
  > @return ticks until this armadillo next sheds a scute (counted down by its server tick)
- **L153-L153** [Javadoc] → `public boolean isPanicking()`
  > @return true while 1.20's panic behavior runs (environmental damage)
- **L158-L158** [Javadoc] → `public int dangerTicks()`
  > @return ticks left of the remembered danger, 0 when none
- **L175-L175** [Javadoc] → `public void rollUp()`
  > 1.20.5's {@code rollUp}: stops, forgets love, the roll sound, rolling.
- **L186-L186** [Javadoc] → `public void rollOut()`
  > 1.20.5's {@code rollOut}: the unroll-finish sound, idle.
- **L195-L195** [Javadoc] → `private void stopInPlace()`
  > 1.20's {@code Mob.stopInPlace}.
- **L208-L208** [Javadoc] → `public boolean canStayRolledUp()`
  > 1.20.5's {@code canStayRolledUp}: not panicking, in a liquid, leashed, riding or ridden.
- **L213-L216** [Javadoc] → `public boolean isScaredBy(EntityLivingBase e)`
  > 1.20.5's {@code isScaredBy}: within 7 blocks across and 2 up or down of its box, an undead mob, whoever
  > hurt it last, or a player (not a spectator) who is sprinting or riding.
- **L248-L248** [Javadoc] → `private void clampHeadRotationToBody()`
  > 1.20's {@code Mob.clampHeadRotationToBody} with the armadillo's limit (none while rolled up).
- **L257-L257** [Javadoc] → `public int getMaxHeadYRot()`
  > 1.20.5's {@code getMaxHeadYRot}: 32 degrees, none while rolled up.
- **L317-L317** [Javadoc] → `private int pickNextScuteDropTime()`
  > 1.20.5: 5 to 10 minutes.
- **L322-L322** [Javadoc] → `private boolean dropLoot(ResourceLocation table, @Nullable EntityPlayer player)`
  > @return true if the table gave anything, each stack dropped where the armadillo stands
- **L364-L364** [Javadoc] → `protected void damageEntity(DamageSource source, float amount)`
  > 1.20's {@code actuallyHurt}: hurt by a living thing it rolls up; by fire, lava and the like it unrolls.
- **L387-L390** [Javadoc] → `public boolean processInteract(EntityPlayer player, EnumHand hand)`
  > Current Java's {@code mobInteract}: a brush sheds a scute from an adult (16 durability); rolled up, nothing
  > else; otherwise feeding and breeding as any animal, with the armadillo's eating sound.
- **L412-L417** [Javadoc] → `public boolean brushOffScute(@Nullable EntityPlayer player)`
  > 1.20.5's {@code brushOffScute}: an adult drops the {@code brush/armadillo} loot (a scute) and plays the
  > brush sound. Also called by the dispenser's brush.
  >
  > @return false for a baby
- **L435-L435** [Javadoc] → `void spawnChildFromBreeding(EntityArmadillo partner)`
  > 1.20's {@code Animal.spawnChildFromBreeding}, as 1.12.2's {@code EntityAIMate.spawnBaby} does it.
- **L480-L483** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.20.5's {@code checkArmadilloSpawnRules}: on {@code armadillo_spawnable_on} (grass, the badlands
  > terracottas, red sand, coarse dirt) with light above 8.
- **L491-L491** [Javadoc] → `public static boolean isSpawnableOn(IBlockState state)`
  > 1.20.5's {@code armadillo_spawnable_on} tag.
- **L568-L568** [Javadoc] → `static float rotateIfNecessary(float current, float target, float max)`
  > 1.20's {@code Mth.rotateIfNecessary}: {@code current} turned just enough to be within {@code max} of target.
- **L575-L575** [Javadoc] → `static float rotateTowards(float from, float to, float maxDelta)`
  > 1.20's {@code Mth.rotateTowards}.
- **L581-L581** [Javadoc] → `static final class ArmadilloLook extends EntityLookHelper`
  > 1.20's {@code LookControl}, with the armadillo's head limit.
- **L659-L659** [Javadoc] → `static final class ArmadilloBodyHelper extends net.minecraft.entity.EntityBodyHelper`
  > 1.20's {@code BodyRotationControl} with the armadillo's head limit, idle while it is rolled up.

### `AnimatedPart`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/AnimatedPart.java`

- **L16-L16** [Javadoc] → `public boolean skipDraw`
  > 1.20's {@code skipDraw}.
- **L31-L31** [Javadoc] → `public AnimatedPart pose(float x, float y, float z, float xRot, float yRot, float zRot)`
  > Sets the part's pivot and rotation (radians) and remembers them as the pose to reset to.
- **L43-L43** [Javadoc] → `public void reset()`
  > 1.20's {@code resetPose}.

### `ArmadilloClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/ArmadilloClient.java`

- **L12-L12** [Javadoc] → `public final class ArmadilloClient`
  > Client parts of the armadillo stream: the renderer.
- **L25-L29** [Javadoc] → `static final class Render extends RenderLiving<EntityArmadillo>`
  > 1.20.5's {@code ArmadilloRenderer}: shadow 0.4 (halved for a baby, as 1.12.2 does), one texture. While Core's
  > {@code VanillaRevisions.babyModels()} (26.1 installed, as with Game Drops Backport), a baby is 26.3's:
  > {@code BabyArmadilloModel} and {@code armadillo_baby.png}.
- **L39-L39** [Javadoc] → `static boolean modernBaby(EntityArmadillo entity)`
  > @return true when this one is drawn as 26.1's baby

### `KeyframeAnimation`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/KeyframeAnimation.java`

- **L14-L14** [Javadoc] → `public interface Interpolation`
  > How a keyframe is reached from the one before.
- **L37-L37** [Javadoc] → `static float catmullrom(float t, float p0, float p1, float p2, float p3)`
  > 1.20's {@code Mth.catmullrom}.
- **L43-L43** [Javadoc] → `public static final class Key`
  > A keyframe: a time in seconds and a target, reached by its interpolation.
- **L101-L101** [Javadoc] → `public static float[] pos(float x, float y, float z)`
  > 1.20's {@code posVec}: model y points down, so y is negated.
- **L106-L106** [Javadoc] → `public static float[] deg(float x, float y, float z)`
  > 1.20's {@code degreeVec}, in radians.
- **L112-L112** [Javadoc] → `public static float[] scale(float x, float y, float z)`
  > 1.20's {@code scaleVec}: stored as the change from 1.
- **L117-L117** [Javadoc] → `public void apply(Map<String, AnimatedPart> parts, long millis, float scale)`
  > 1.20's {@code KeyframeAnimations.animate}: adds this animation at a time to the parts' poses.
- **L157-L157** [Javadoc] → `private static int firstAtOrAfter(Key[] keys, float seconds)`
  > 1.20's {@code Mth.binarySearch} for the first keyframe whose time is at or after the given seconds.

### `ModelArmadillo`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/armadillo/client/ModelArmadillo.java`

- **L32-L32** [Javadoc] → `private final boolean baby`
  > 26.1's baby model: no baby scale, the baby animations.
- **L97-L97** [Javadoc] → `private static void box(AnimatedPart part, int u, int v, float x, float y, float z, int w, int h, int d, float grow)`
  > 1.20's {@code texOffs(u, v).addBox(x, y, z, w, h, d, new CubeDeformation(grow))}.
- **L102-L102** [Javadoc] → `private static void mirrored(AnimatedPart part, int u, int v, float x, float y, float z, int w, int h, int d)`
  > 26.3's {@code texOffs(u, v).mirror().addBox(x, y, z, w, h, d)}.

### `Asm`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/Asm.java`

- **L13-L13** [Javadoc] → `public static final List<String> APPLIED`
  > Which patches the running game applied, by number ("P1"), for the self-tests.

### `BugFixesHooks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/BugFixesHooks.java`

- **L3-L3** [Javadoc] → `final class BugFixesHooks`
  > The hook class P22 to P25 call, named as a string so no transformer loads it.

### `EffectParticlesTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/EffectParticlesTransformer.java`

- **L42-L45** [Javadoc] → `static AbstractInsnNode colorRead(MethodNode m)`
  > @return the {@code Integer.intValue()} of {@code dataManager.get(POTION_EFFECTS)}: GETSTATIC, the
  > {@code EntityDataManager.get} call, a CHECKCAST to Integer and the unboxing, in that order
- **L69-L69** [Javadoc] → `private static AbstractInsnNode next(AbstractInsnNode insn)`
  > @return the next real instruction (labels, line numbers and frames skipped), or null

### `FallingBlockTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/FallingBlockTransformer.java`

- **L49-L49** [Javadoc] → `static boolean named(MethodInsnNode call, String mcp, String srg, String desc)`
  > A call by name (MCP or SRG) and descriptor, whatever class it is made on (a subclass of World, say).

### `RetroFutureTrailsAndTalesPlugin`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/RetroFutureTrailsAndTalesPlugin.java`

- **L15-L15** [Javadoc] → `public static final String[] TRANSFORMERS`
  > Every patch, in PATCHES.md order.

### `StepSoundTransformer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/asm/StepSoundTransformer.java`

- **L52-L56** [Javadoc] → `static void patchSwim(MethodNode move)`
  > The water branch next to it: the first {@code this.playSound(sound, volume, pitch)} after {@code this.getSwimSound()}
  > becomes {@code StepSounds.swimSound(this, sound, volume, pitch)} (same stack), which also plays 1.20.6's muffled step
  > for a player walking on the bottom.

### `BambooWoodContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/BambooWoodContent.java`

- **L30-L30** [Javadoc] → `public static WoodSet set`
  > Null when the stream is off.
- **L40-L40** [Javadoc] → `public static void preInit()`
  > Pre-init: the blocks this mod ships first, for Backport Core's ownership table.
- **L50-L50** [Javadoc] → `public static Item bambooItem()`
  > @return the bamboo item the block of bamboo is made from, or null when no mod adds bamboo
- **L73-L77** [Javadoc] → `public static void registerRecipes(RegistryEvent.Register<IRecipe> event)`
  > Normal priority, in mod order: every mod's items (the bamboo item included) are registered before the
  > recipe event starts. At low priority these recipes came after every other mod's, and a mod's "any planks"
  > trapdoor recipe listed ahead of them turned bamboo planks into oak trapdoors.

### `BambooFeature`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/plant/BambooFeature.java`

- **L18-L23** [Javadoc] → `static boolean place(World world, Random rand, BlockPos pos, float podzolChance, int areaX, int areaZ)`
  > @param podzolChance chance of the podzol disc: 0.2 in bamboo jungles, 0 elsewhere
  > @param areaX        west edge of the area population may touch
  > @param areaZ        north edge of that area
  > @return true if a stalk was placed
- **L69-L69** [Javadoc] → `private static boolean isDirtLike(IBlockState state)`
  > 1.14's {@code dirt_like} tag: dirt in all its kinds, grass and mycelium.

### `BambooPlant`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/plant/BambooPlant.java`

- **L32-L32** [Javadoc] → `public static boolean registering()`
  > @return true if this game gets our copy: the bamboo stream is on and nobody else adds bamboo
- **L38-L38** [Javadoc] → `static boolean futureMcBamboo()`
  > The owner leaves jungles alone when Future MC puts its own bamboo there; so does the copy.

### `BlockBamboo`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bamboo/plant/BlockBamboo.java`

- **L40-L40** [Javadoc] → `public static final PropertyInteger AGE`
  > Thickness: 0 thin, 1 thick. Named as 1.14 names it.
- **L43-L43** [Javadoc] → `public static final PropertyInteger STAGE`
  > 1 once this block will grow no further.
- **L46-L46** [Javadoc] → `public static final int MAX_HEIGHT`
  > The tallest a stalk ever grows.
- **L53-L56** [Javadoc] → `static final Material MATERIAL`
  > 1.14's {@code Material.BAMBOO}: blocks movement (so water cannot wash it away and mobs path
  > around it), burns, and is broken rather than shoved by a piston.
- **L108-L114** [Javadoc] → `public static boolean isSoil(IBlockState state)`
  > 1.14's {@code bamboo_plantable_on} tag: sand, red sand, gravel, dirt, coarse dirt, podzol,
  > grass and mycelium, and bamboo itself.
  >
  > <p>Any block made of grass is accepted too, so modded grass blocks take bamboo the way the
  > vanilla grass block does.
- **L134-L137** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > What placing bamboo here makes: a shoot on bare soil, or another block of stalk on top of a
  > stalk or shoot, as thick as the stalk below.
- **L166-L166** [Javadoc] → `public void updateTick(World world, BlockPos pos, IBlockState state, Random rand)`
  > Scheduled ticks only check the block can still stand; growth is the random tick.
- **L193-L196** [Javadoc] → `protected void grow(IBlockState state, World world, BlockPos pos, Random rand, int height)`
  > Adds one block on top of the block at {@code pos}, which is {@code height} blocks tall
  > counting itself, and moves the leaves up with it.
- **L221-L221** [Javadoc] → `protected int heightAbove(IBlockAccess world, BlockPos pos)`
  > @return how many blocks of bamboo stand directly above this one, up to 16
- **L230-L230** [Javadoc] → `protected int heightBelow(IBlockAccess world, BlockPos pos)`
  > @return how many blocks of bamboo stand directly below this one, up to 16
- **L251-L251** [Javadoc] → `public void grow(World world, Random rand, BlockPos pos, IBlockState state)`
  > One or two blocks on top of the whole stalk, wherever on it the bone meal was used.
- **L273-L273** [Javadoc] → `public float getPlayerRelativeBlockHardness(IBlockState state, EntityPlayer player, World world, BlockPos pos)`
  > A sword cuts bamboo in one hit, as in 1.14.
- **L363-L363** [Javadoc] → `public IBlockState trunk()`
  > Thick, bare and still growing: the body of a stalk, as worldgen builds it.

### `BiomeCherryGrove`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/BiomeCherryGrove.java`

- **L20-L20** [Javadoc] → `public static final float TEMPERATURE`
  > 1.20.6's numbers.
- **L30-L30** [Javadoc] → `public static final float BASE_HEIGHT`
  > 1.12.2's extreme hills, whose ground the grove takes.
- **L34-L34** [Javadoc] → `static final int MODERN_DEFAULT_WATER`
  > 1.13's default water color, which the 1.12.2 tint is worked out against.
- **L37-L37** [Javadoc] → `public static final int WATER_TINT`
  > The 1.12.2 tint over the blue water texture: 1.20's color divided by 1.13's blue, each channel at most 255.
- **L63-L67** [Javadoc] → `public void plantFlower(World world, Random rand, BlockPos pos)`
  > Bone meal on grass: 1.20's {@code GrassBlock.performBonemeal} grows the biome's first flower feature where 1.12.2
  > would plant one flower, and the grove's is {@code flower_cherry}, so a patch of pink petals grows around the spot
  > instead of 1.12.2's poppies and dandelions. Without pink petals (the cherry stream off), 1.12.2's flowers.
- **L83-L86** [Javadoc] → `public static double infoNoise(double x, double z)`
  > 1.20's {@code Biome.BIOME_INFO_NOISE} (one octave of simplex noise seeded 2345): 1.12.2's
  > {@code GRASS_COLOR_NOISE} is the same noise from the same seed.

### `CherryGroveContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/CherryGroveContent.java`

- **L33-L33** [Javadoc] → `public static final float BEE_NEST_CHANCE`
  > 1.20's {@code cherry_bees_005}: a nest on one cherry tree in twenty.
- **L36-L36** [Javadoc] → `public static SoundEvent music`
  > 1.20.6's {@code music.overworld.cherry_grove}, null while the stream is off.
- **L38-L38** [Javadoc] → `public static BiomeCherryGrove biome`
  > Null while the biome is not registered.
- **L44-L44** [Javadoc] → `public static boolean enabled()`
  > Whether the biome is registered: both this stream and the cherry stream are on.
- **L49-L49** [Javadoc] → `public static boolean generates()`
  > Whether new 1.12.2 biome maps get the grove.
- **L54-L54** [Javadoc] → `public static void preInit()`
  > Pre-init.
- **L61-L61** [Javadoc] → `public static void init()`
  > Init: the other backports' tables.
- **L92-L95** [Javadoc] → `public static void waterColor(BiomeEvent.GetWaterColor event)`
  > 1.12.2's water texture is blue and the biome's tint multiplies it; when something replaces the tint (Update
  > Aquatic's 1.13 gray texture and its colors), this runs last and gives 1.20's exact color.
- **L108-L115** [Javadoc] → `public static boolean bees()`
  > Buzzy Bees' {@code BeeNests} and {@code BeeFlowers}, by name: cherry logs (any axis) carry nests; the grove's
  > chance per tree is 5%; cherry leaves and pink petals, block and item, are flowers. Buzzy Bees' populate pass
  > then gives the grove's trees their nests in 1.12.2 terrain, and its sapling rule (5% with a flower within 2)
  > the cherry sapling's, as 1.20's {@code CherryTreeGrower} picks {@code cherry_bees_005} near flowers.
  >
  > @return true when every table took them
- **L148-L151** [Javadoc] → `public static boolean generatorPlaces(World world, String feature)`
  > Backport Core's {@code DecorationSource} (1.2.0 onward), asked by name so this works with the Core it compiles
  > against: whether the world's generator places this 1.20 feature itself.
- **L179-L183** [Javadoc] → `private static void rtgTerrain(Biome biome, String template)`
  > Realistic Terrain Generation builds only biomes registered with it, and makes any other one plains. Backport
  > Core's {@code RtgBiomes} (1.4.5) registers this biome on the terrain of the vanilla biome named here; reached by
  > name, so with an older Core the biome simply stays RTG's patch biome in RTG worlds.

### `CherryGroveDecorator`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/CherryGroveDecorator.java`

- **L34-L34** [Javadoc] → `public static final double NOISE_LEVEL`
  > 1.20.6's numbers.
- **L50-L50** [Javadoc] → `public static final int TREES`
  > {@code weighted_list}: 10 at weight 9, 11 at weight 1.
- **L56-L56** [Javadoc] → `public static final int EMERALD_MIN`
  > 1.12.2's mountain extras.
- **L64-L64** [Javadoc] → `static java.util.List<BlockPos> treeTries`
  > For tests: the positions trees were tried at in the last decoration (null: not recording).
- **L66-L66** [Javadoc] → `static long[] stats`
  > For tests: chunks, grass patches in the grove, grass placed, petal patches in the grove, petals placed, petal patches on a canopy.
- **L165-L165** [Javadoc] → `private BlockPos inSquare(Random random)`
  > {@code InSquarePlacement}: a random column of the decoration area.
- **L170-L170** [Javadoc] → `static boolean inGrove(World world, BlockPos pos)`
  > 1.20's {@code BiomeFilter}: the feature belongs to the biome at the position.
- **L175-L175** [Javadoc] → `private static final java.util.Set<String> REPLACEABLE_BY_TREES`
  > Block ids of other backports' plants in 1.20's {@code #replaceable_by_trees}.
- **L180-L184** [Javadoc] → `static boolean validTreePos(World world, BlockPos pos)`
  > 1.20's {@code TreeFeature.validTreePos}: air or {@code #replaceable_by_trees} (leaves, grass, fern, dead bush,
  > vines, the tall flowers and grasses, water, and the other backports' glow lichen, hanging roots, seagrass,
  > pitcher plant and nether roots). Pink petals are not in it.
- **L202-L202** [Javadoc] → `private void disks(World world, Random random, ChunkPos chunk)`
  > 1.12.2's decorator disks: 3 sand, 1 clay, 1 gravel (1.20's disk counts), each on the top solid or liquid.
- **L221-L221** [Javadoc] → `private void emeralds(World world, Random random, ChunkPos chunk)`
  > 1.12.2's {@code BiomeHills.decorate}: 3-8 single emerald ores in stone, y 4-31.
- **L243-L243** [Javadoc] → `private void springs(World world, Random random, ChunkPos chunk)`
  > As 1.12.2's own springs (1.20's are the same features).
- **L270-L277** [Javadoc] → `static int patch(World world, Random random, BlockPos origin, int tries, int spread, int ySpread, IBlockState state, BlockPinkPetals petals)`
  > {@code RandomPatchFeature} with a {@code simple_block} on air: each try is offset by {@code nextInt(spread + 1)
  > - nextInt(spread + 1)} across and the same with {@code ySpread} up or down; the block goes where there is air and
  > it can stand. Pink petals (when {@code petals} is given) are one of 1.20's sixteen weighted states: four
  > facings, 1 to 4 flowers.
  >
  > @return how many were placed
- **L283-L288** [Javadoc] → `public static int bonemealPetals(World world, Random random, BlockPos origin)`
  > {@code flower_cherry} grown by bone meal: 1.20's {@code GrassBlock.performBonemeal} places the biome's first flower
  > feature where it would have put a flower, which in the grove is this whole patch of petals.
  >
  > @return the petals placed
- **L325-L325** [Javadoc] → `private static final EnumFacing[] FACINGS`
  > The data file's facing order: north, east, south, west.
- **L328-L328** [Javadoc] → `static int tallGrassPatch(World world, Random random, BlockPos origin)`
  > {@code patch_tall_grass}: 96 tries of tall grass, both halves, where the upper half has air too.
- **L356-L356** [Javadoc] → `public static BlockPos worldSurface(World world, BlockPos column)`
  > WORLD_SURFACE: the position above the highest block that is not air.
- **L361-L361** [Javadoc] → `public static BlockPos motionBlocking(World world, BlockPos column)`
  > MOTION_BLOCKING: above the highest block that blocks movement or holds a fluid.
- **L366-L366** [Javadoc] → `public static BlockPos oceanFloor(World world, BlockPos column)`
  > OCEAN_FLOOR: above the highest block that blocks movement.
- **L371-L374** [Javadoc] → `public static BlockPos worldSurfaceWG(World world, BlockPos column)`
  > WORLD_SURFACE_WG: as {@link #worldSurface}, of the terrain alone. 1.20's worldgen heightmaps stop being updated
  > once features start, so trees, leaves and plants (this chunk's or a neighbor's) are not in them.
- **L379-L379** [Javadoc] → `public static BlockPos oceanFloorWG(World world, BlockPos column)`
  > OCEAN_FLOOR_WG: as {@link #oceanFloor}, of the terrain alone.
- **L384-L384** [Javadoc] → `static boolean feature(IBlockState state, Material m)`
  > A block that features place, which the worldgen heightmaps do not see: plants, leaves, logs.

### `CherryGroveLayer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/biome/CherryGroveLayer.java`

- **L21-L21** [Javadoc] → `public static final int CHANCE`
  > One mask cell in this many is grove.
- **L23-L23** [Javadoc] → `static final long MASK_SEED`
  > The mask's own seed, so its patches are independent of every vanilla layer.
- **L29-L29** [Javadoc] → `public static void register()`
  > Pre-init: the event is on Forge's terrain bus, which annotations do not reach.
- **L48-L51** [Javadoc] → `public static GenLayer[] wrap(GenLayer[] layers, long seed, Biome grove)`
  > The final layers with the grove laid over the 1:4 map: {@code layers[0]} (and any later layer that is the same
  > object, as vanilla's third is) becomes the grove layer, and the 1:1 zoom ({@code layers[1]}) reads from it.
- **L79-L79** [Javadoc] → `static GenLayer mask()`
  > The patch mask at the biome map's 1:4 scale: cells of 1:256, fuzzy then plain zooms, smoothed.
- **L87-L87** [Javadoc] → `static boolean takes(int id)`
  > Whether a 1.12.2 biome id is ground the grove takes.
- **L92-L92** [Javadoc] → `static final class Cells extends GenLayer`
  > 1 in {@link #CHANCE} cells grove (1), the rest not (0).
- **L101-L101** [Javadoc] → `private boolean roll()`
  > One cell's roll, after {@code initChunkSeed}: at weight 1 the one draw it always made.
- **L123-L123** [Javadoc] → `static final class Grove extends GenLayer`
  > Extreme hills where the mask is grove become the cherry grove.

### `BoatContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/boat/BoatContent.java`

- **L24-L24** [Javadoc] → `public static final BoatItems BOATS`
  > Our boat woods, in registration order: items and recipes are Backport Core's {@link BoatItems} (Core 1.6.0).
- **L36-L36** [Javadoc] → `public static void preInit()`
  > Our boats saved before Core 1.4.4 load as Core's, with or without this stream on.
- **L42-L42** [Javadoc] → `public static Item item(String wood, boolean chest)`
  > @return the item of a wood's boat, or null if that boat is not in this game

### `BlockChiseledBookshelf`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bookshelf/BlockChiseledBookshelf.java`

- **L123-L129** [Javadoc] → `public static int slotAt(EnumFacing front, EnumFacing clicked, float hitX, float hitY, float hitZ)`
  > 1.20's {@code getHitSlot}: where on the front face the click landed. Across the face, from the
  > viewer's left: under 6/16 is the first column, under 11/16 the second, else the third; the top half is
  > the first row.
  >
  > @return 0-5, or -1 if the click was not on the front
- **L222-L222** [Javadoc] → `public Item getItemDropped(IBlockState state, Random rand, int fortune)`
  > Only Silk Touch gives the shelf back.

### `BookshelfContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bookshelf/BookshelfContent.java`

- **L48-L48** [Javadoc] → `public static BlockChiseledBookshelf shelf`
  > Null when the stream is off.
- **L138-L138** [Javadoc] → `static boolean reads(World world, BlockPos comparator, BlockPos from)`
  > @return true if a comparator at {@code comparator} takes its input from {@code from}

### `TileChiseledBookshelf`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/bookshelf/TileChiseledBookshelf.java`

- **L28-L28** [Javadoc] → `private int lastSlot`
  > Slot last touched, 0-5, or -1.
- **L42-L45** [Javadoc] → `public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate)`
  > Books only (this Forge's {@code ItemStackHandler.insertItem} does not ask {@link #isItemValid}), and
  > a copy is stored: an empty slot would otherwise keep the caller's own stack object.
- **L61-L61** [Javadoc] → `public static boolean isBook(ItemStack stack)`
  > @return true if 1.20's chiseled bookshelf takes this item
- **L87-L87** [Javadoc] → `public void put(int slot, ItemStack stack)`
  > Puts a copy of one of the stack into an empty slot.
- **L94-L94** [Javadoc] → `public ItemStack take(int slot)`
  > @return the book taken out of a slot
- **L101-L101** [Javadoc] → `public int signal()`
  > @return the comparator signal: last slot touched, 1-6, or 0
- **L141-L141** [Javadoc] → `public NBTTagCompound getUpdateTag()`
  > The client needs the books (their kind: enchanted ones look no different, but a mod might).

### `AnimationClock`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/AnimationClock.java`

- **L18-L18** [Javadoc] → `public void animateWhen(boolean condition, int tick)`
  > 1.20's {@code animateWhen}: started (if stopped) while the condition holds, stopped when it does not.
- **L35-L35** [Javadoc] → `public long timeInMillis(float ageInTicks)`
  > @return milliseconds since the start at this (partial) tick

### `CamelAdvancements`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelAdvancements.java`

- **L26-L26** [Javadoc] → `public static final String CAMEL_CRITERION`
  > 1.20's criterion name.
- **L45-L45** [Javadoc] → `void check(MinecraftServer server)`
  > Changes the loaded <i>Two by Two</i> if it is a new one.
- **L66-L66** [Javadoc] → `static boolean addCamel(Advancement advancement) throws IllegalAccessException`
  > @return true if added (false if it already had it)

### `CamelBrain`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelBrain.java`

- **L45-L45** [Javadoc] → `int temptationCooldown`
  > Ticks left; 0 when absent.
- **L48-L48** [Javadoc] → `List<EntityLivingBase> visible`
  > The visible living entities, closest first; null until the first scan.
- **L101-L104** [Javadoc] → `void sense()`
  > 1.20's sensors: nearest living entities (and the visible ones), hurt by, the camel's temptation (a player
  > within 10 blocks holding cactus, not riding it) and the nearest visible grown camel.
- **L159-L159** [Javadoc] → `Vec3d landPos(int xz, int y)`
  > 1.20's {@code LandRandomPos.getPos}: a random standing spot on land, as 1.12.2 finds one.
- **L165-L165** [Javadoc] → `private BlockPos lookForWater()`
  > 1.20's {@code AnimalPanic.lookForWater}: the nearest 2x2 of water within 5 across and 1 up or down.
- **L193-L193** [Javadoc] → `static final class WalkTarget`
  > 1.20's {@code WalkTarget}: a block or an entity, a speed multiplier and how close is close enough.
- **L221-L221** [Javadoc] → `abstract class Behavior`
  > 1.20's {@code Behavior}: a random run time between min and max, entry memories, start/tick/stop.
- **L233-L233** [Javadoc] → `boolean memoriesOk()`
  > The memory conditions of 1.20's entry map.
- **L283-L283** [Javadoc] → `abstract class OneShot extends Behavior`
  > 1.20's one-shot behaviors: run for the tick they start in.
- **L306-L306** [Javadoc] → `final class RunOne extends Behavior`
  > 1.20's {@code RunOne}: a shuffled weighted list; the first child that starts is the one that runs.
- **L371-L371** [Javadoc] → `final class Swim extends Behavior`
  > 1.20's {@code Swim(0.8)}: jump in water or lava, 80% of ticks.
- **L395-L395** [Javadoc] → `final class Panic extends Behavior`
  > 1.20's {@code CamelPanic(4.0)}: {@code AnimalPanic}, standing up at once first.
- **L448-L448** [Javadoc] → `final class LookAtTarget extends Behavior`
  > 1.20's {@code LookAtTargetSink(45, 90)}.
- **L487-L487** [Javadoc] → `final class MoveToTarget extends Behavior`
  > 1.20's {@code MoveToTargetSink(150, 250)}: follows the walk target's path.
- **L551-L557** [Javadoc] → `boolean reached(WalkTarget target)`
  > 1.20: reached when the target block is within its close-enough distance (Manhattan) of the mob.
  >
  > <p>1.20 walks a mob's center to the middle of each path node. 1.12.2 walks it to
  > {@code node + (int) (width + 1) / 2}, a whole block off for a camel 1.7 wide, so the mob's block is
  > taken back to the node it walked to; without this a target "close enough at 0" is never reached.
- **L568-L571** [Javadoc] → `private boolean endsHere(Path path)`
  > @return true if a path goes nowhere: it ends on the node the camel stands on. 1.12.2's pathfinder
  > has then brought it as close as it can, and the target is let go.
- **L605-L605** [Javadoc] → `final class CountDown extends Behavior`
  > 1.20's {@code CountDownCooldownTicks} on the temptation or the gaze cooldown.
- **L654-L654** [Javadoc] → `final class LookAtPlayerSometimes extends OneShot`
  > 1.20's {@code SetEntityLookTargetSometimes(PLAYER, 6, 30-60)}.
- **L686-L686** [Javadoc] → `final class MakeLove extends Behavior`
  > 1.20's {@code AnimalMakeLove(CAMEL)}: speed 1.0, close enough at 2, a baby after 60-109 ticks.
- **L759-L759** [Javadoc] → `final class FollowTemptation extends Behavior`
  > 1.20's {@code FollowTemptation}, 2.5 fast, close enough at 2.5 (baby) or 3.5 blocks.
- **L808-L808** [Javadoc] → `final class BabyFollowAdult extends OneShot`
  > 1.20's {@code BabyFollowAdult.create(5-16, 2.5)}, only while the camel will move.
- **L828-L828** [Javadoc] → `final class RandomLookAround extends Behavior`
  > 1.20's {@code RandomLookAround(150-250, 30, 0, 0)}: a glance up to 30 degrees aside, level.
- **L856-L856** [Javadoc] → `final class RandomStroll extends OneShot`
  > 1.20's {@code RandomStroll.stroll(2.0)}: a land spot within 10 across and 7 up or down.
- **L871-L871** [Javadoc] → `final class WalkToLookTarget extends OneShot`
  > 1.20's {@code SetWalkTargetFromLookTarget.create(2.0, 3)}.
- **L885-L885** [Javadoc] → `final class RandomSitting extends Behavior`
  > 1.20's {@code CamelAi.RandomSitting(20)}: sits down, or stands up, after 20 seconds in a pose.
- **L909-L909** [Javadoc] → `final class DoNothing extends Behavior`
  > 1.20's {@code DoNothing(30, 60)}.

### `CamelContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelContent.java`

- **L23-L23** [Javadoc] → `public static final int EGG_PRIMARY`
  > 1.20's spawn egg colors.
- **L53-L53** [Javadoc] → `public static void preInit()`
  > Pre-init: the village and advancement hooks.
- **L61-L61** [Javadoc] → `public static void init()`
  > Init: 1.21.5's desert spawns, which need every biome registered.
- **L68-L68** [Javadoc] → `public static void registerSerializers(RegistryEvent.Register<DataSerializerEntry> event)`
  > Registered whether or not camels are on, so a world's synced entity data never misses it.

### `CamelSpawns`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelSpawns.java`

- **L24-L24** [Javadoc] → `public static boolean active()`
  > @return true when camels spawn naturally at all: 1.21.5 or later installed
- **L29-L29** [Javadoc] → `public static boolean spawnsIn(String path)`
  > @return true for a biome registry path (1.12.2 or 1.18 name) camels spawn in
- **L34-L34** [Javadoc] → `public static void addAll()`
  > Init: adds camels to every registered desert.
- **L44-L44** [Javadoc] → `public static void addSpawns(Biome biome)`
  > Adds camels to this biome's creature list if it is a desert, once.

### `CamelVillages`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/CamelVillages.java`

- **L48-L48** [Javadoc] → `private static final Map<String, Object[]> JIGSAWS`
  > 1.20's camel jigsaw in each desert meeting point: position and the direction of its top.
- **L57-L57** [Javadoc] → `private static List<String> townCenters`
  > Village & Pillage's town center templates by element index; empty when it is absent.
- **L71-L71** [Javadoc] → `public static final class Spot`
  > A camel to place: where, and which way it faces.
- **L75-L75** [Javadoc] → `final BlockPos anchor`
  > The block whose chunk population places the camel.
- **L89-L89** [Javadoc] → `public static void spawnInChunk(World world, int chunkX, int chunkZ)`
  > Spawns the camels of every desert village whose camel stands in this chunk's population area.
- **L102-L102** [Javadoc] → `private static final Map<MapStorage, Set<String>> NO_FILE`
  > Per storage, the structure names that had no data on disk: 1.12's MapStorage looks for the file on every ask.
- **L106-L110** [Javadoc] → `static MapGenStructureData structureData(World world, String name)`
  > The world's saved data of a structure, as {@code getOrLoadData}. A name with no file stays without one until its
  > generator creates the data, which puts it in the storage's loaded map ({@code setData}): after one miss only
  > that map is read.
- **L138-L138** [Javadoc] → `static List<Spot> spotsNear(World world, int chunkX, int chunkZ)`
  > @return the camel spots of the desert villages that start within two chunks of this one
- **L167-L167** [Javadoc] → `static Spot spotOf(World world, NBTTagCompound start)`
  > @return the camel spot of a saved village start, or null if it is not a (live) desert village
- **L192-L192** [Javadoc] → `public static Spot modernSpot(NBTTagCompound piece)`
  > 1.20's camel beside a Village &amp; Pillage desert meeting point.
- **L236-L236** [Javadoc] → `static BlockPos transform(BlockPos pos, Rotation rotation)`
  > 1.12.2's template rotation of a block offset (about the origin), as Village &amp; Pillage turns its pieces.
- **L250-L254** [Javadoc] → `static Spot wellSpot(World world, NBTTagCompound piece)`
  > A vanilla 1.12.2 desert village: one camel at the first corner of its well (north-west, north-east,
  > south-east, south-west) where it fits, standing on the ground there; null until the well is placed. Its
  > anchor is inside the well, so all four corners are loaded when the anchor's chunk is populated.
- **L296-L299** [Javadoc] → `public static synchronized List<String> townCenters()`
  > Village &amp; Pillage's desert town center templates, by the element index its pieces save: the
  > {@code village/desert/town_centers} pool of its {@code pools.json}, read once by resource name.

### `EntityCamel`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/EntityCamel.java`

- **L68-L68** [Javadoc] → `public static final DataSerializer<Long> LONG`
  > 1.12.2 has no long serializer: this one is registered with Forge (see {@code CamelContent}).
- **L142-L145** [Javadoc] → `public IEntityLivingData onInitialSpawn(DifficultyInstance difficulty, @Nullable IEntityLivingData data)`
  > 1.20 spawns camels grown up (a horse's one-in-five foal is 1.12.2's) and as if standing for good, so a
  > new camel can sit at once.
- **L170-L170** [Javadoc] → `private void refreshDimensions()`
  > 1.20's dimensions: standing or sitting, times 0.45 for a baby.
- **L259-L259** [Javadoc] → `private void clampHeadRotationToBody()`
  > 1.20's {@code Mob.clampHeadRotationToBody}.
- **L279-L279** [Javadoc] → `private void travelRidden(EntityPlayer player)`
  > 1.20's {@code LivingEntity.travelRidden} with the camel's (and horse's) ridden input, turn and dash.
- **L302-L302** [Javadoc] → `private void tickRidden(EntityPlayer player, float forward)`
  > 1.20's {@code AbstractHorse.tickRidden} and the camel's: turn with the rider, dash, stand up to go.
- **L320-L324** [Javadoc] → `private void camelTravel(float strafe, float vertical, float forward, boolean ridden)`
  > 1.20's {@code Camel.travel}: on the ground while it refuses to move, it keeps only its fall. Movement
  > itself is 1.12.2's (through the horse's riderless branch, which is the plain living-entity move), with
  > 1.20's ridden air control (a tenth of the speed) and the camel's walk animation.
- **L353-L353** [Javadoc] → `public boolean canBeSteered()`
  > False while the camel moves itself, so the horse's travel takes its riderless branch.
- **L359-L365** [Javadoc] → `public boolean canPassengerSteer()`
  > Whether this side moves the camel: on the rider's own client. 1.12.2's {@code EntityLiving} answers
  > {@code canBeSteered() && ...}, which {@link #canBeSteered} turns false while the camel moves itself; then
  > {@code EntityLivingBase.travel} (run only on the server or where this is true) skipped every ridden move on
  > the rider's client, and a ridden camel never moved. So this answers as {@code Entity} does, for the steering
  > rider ({@link #getControllingPassenger} is a player on a saddled camel, or nobody).
- **L372-L372** [Javadoc] → `public void moveRelative(float strafe, float up, float forward, float friction)`
  > 1.20's flying speed for a mob a player rides: a tenth of its speed, in place of 1.12.2's 0.02.
- **L381-L381** [Javadoc] → `private void updateWalkAnimation()`
  > 1.20's camel {@code updateWalkAnimation}: 6x the distance moved, eased by 0.2, none sitting or dashing.
- **L392-L392** [Javadoc] → `public float getRiddenSpeed(EntityPlayer player)`
  > 1.20: the speed attribute, plus 0.1 while the rider sprints and the dash is ready.
- **L398-L398** [Javadoc] → `public void executeRidersJump(float scale)`
  > 1.20's {@code executeRidersJump}: the dash.
- **L412-L412** [Javadoc] → `private double getJumpPower()`
  > 1.20's {@code LivingEntity.getJumpPower()}: jump strength, plus 0.1 a level of Jump Boost.
- **L421-L421** [Javadoc] → `private float getBlockSpeedFactor()`
  > 1.20's block speed factor: soul sand (the one 1.12.2 block 1.20 slows) at the feet or just below.
- **L439-L439** [Javadoc] → `public Entity getControllingPassenger()`
  > 1.20: a player steers only a saddled camel (1.12.2's horse lets any first rider).
- **L462-L465** [Javadoc] → `public Vec3d getPassengerAttachmentPoint(Entity passenger, float partialTicks)`
  > 1.20's {@code getPassengerAttachmentPoint}: the first rider 0.5 forward, the second 0.7 back (0.2 further
  > forward for an animal), at the body's height as the sitting animations move it.
- **L490-L490** [Javadoc] → `double getBodyAnchorAnimationYOffset(boolean first, float partialTicks, float height, float scale)`
  > 1.20's {@code getBodyAnchorAnimationYOffset}, following the sit and stand animations.
- **L527-L527** [Javadoc] → `protected boolean canFitPassenger(Entity passenger)`
  > 1.20: two riders (it checks {@code <= 2}, as 1.20 does; right-clicking seats only up to two).
- **L535-L535** [Javadoc] → `public void setJumpPower(int power)`
  > 1.20's {@code onPlayerJump}: only saddled, on the ground, with the dash ready. Client side.
- **L546-L549** [Javadoc] → `public boolean canJump()`
  > 1.20: the jump bar shows (and so the dash works) while saddled and not sitting. On a client only for
  > the rider who steers, as 1.20 shows it only to the driver, not to the second rider.
- **L562-L562** [Javadoc] → `public void handleStartJump(int power)`
  > Server: the rider dashed. 1.20's client never sends it during the cooldown; 1.12.2's may, so it is checked.
- **L640-L640** [Javadoc] → `public boolean canCamelChangePose()`
  > 1.20's {@code wouldNotSuffocateAtTargetPose}: room for the other pose's box.
- **L669-L672** [Javadoc] → `public boolean processInteract(EntityPlayer player, EnumHand hand)`
  > 1.20's {@code mobInteract}: sneaking opens the inventory; a saddle is put on; cactus feeds; otherwise a
  > player gets on, while there are fewer than two riders.
- **L703-L703** [Javadoc] → `public void openGUI(EntityPlayer player)`
  > 1.20 opens the camel's inventory to anyone, whoever rides it, while it is not a baby.
- **L717-L720** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.21.5's {@code checkCamelSpawnRules}: on {@code #camels_spawnable_on} in light above 8 (1.12.2's animal rule
  > wants grass, which deserts never have).
- **L728-L728** [Javadoc] → `public static boolean isSpawnableOn(net.minecraft.block.state.IBlockState state)`
  > 26.3's {@code camels_spawnable_on}: {@code #sand} (sand, red sand, suspicious sand).
- **L734-L734** [Javadoc] → `protected boolean handleEating(EntityPlayer player, ItemStack stack)`
  > 1.20's camel {@code handleEating}: heals 2, falls in love when grown, grows a baby by 10 seconds.
- **L768-L768** [Javadoc] → `public void onInventoryChanged(IInventory inventory)`
  > The saddle sound is the camel's own (1.20's {@code getSaddleSoundEvent}).
- **L795-L795** [Javadoc] → `void spawnChildFromBreeding(EntityCamel mate)`
  > 1.20's {@code Animal.spawnChildFromBreeding}, with Forge's baby event as 1.12.2's breeding fires it.
- **L852-L852** [Javadoc] → `protected void playStepSound(BlockPos pos, Block block)`
  > 1.20: the sand step on {@code #camel_sand_step_sound_blocks} (sand, red sand, suspicious sand, concrete powder).
- **L867-L867** [Javadoc] → `final class MoveHelper extends EntityMoveHelper`
  > 1.20's {@code CamelMoveControl}: a walk order stands a sitting camel up first.
- **L884-L884** [Javadoc] → `final class LookHelper extends EntityLookHelper`
  > 1.20's {@code CamelLookControl}: still while ridden; otherwise the head stays within 30 degrees while walking.
- **L903-L903** [Javadoc] → `static float rotateIfNecessary(float angle, float towards, float max)`
  > 1.20's {@code Mth.rotateIfNecessary}.
- **L910-L910** [Javadoc] → `static final class BodyHelper extends net.minecraft.entity.EntityBodyHelper`
  > 1.20's {@code BodyRotationControl} with the camel's 30 degrees, still while it refuses to move.

### `AnimatedPart`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/AnimatedPart.java`

- **L26-L26** [Javadoc] → `public AnimatedPart pose(float x, float y, float z)`
  > Sets the part's pivot and remembers it as the pose to reset to.
- **L35-L35** [Javadoc] → `public void reset()`
  > 1.20's {@code resetPose}.

### `CamelClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/CamelClient.java`

- **L40-L40** [Javadoc] → `private static EntityCamel coolingCamel(EntityPlayerSP player)`
  > The camel the local player steers while its dash cools down, or null.
- **L67-L67** [Javadoc] → `public void overlay(RenderGameOverlayEvent.Post event)`
  > 1.20's {@code renderJumpMeter}: the cooldown bar over the background while the dash cools down.
- **L87-L91** [Javadoc] → `static final class Render extends RenderLiving<EntityCamel>`
  > 1.20's {@code CamelRenderer}: shadow 0.7, one texture. While Core's {@code VanillaRevisions.babyModels()}
  > (26.1 installed, as with Game Drops Backport), a baby is 26.3's: {@code BabyCamelModel} and
  > {@code camel_baby.png}.
- **L101-L101** [Javadoc] → `static boolean modernBaby(EntityCamel entity)`
  > @return true when this one is drawn as 26.1's baby

### `KeyframeAnimation`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/KeyframeAnimation.java`

- **L14-L14** [Javadoc] → `public interface Interpolation`
  > How a keyframe is reached from the one before.
- **L37-L37** [Javadoc] → `static float catmullrom(float t, float p0, float p1, float p2, float p3)`
  > 1.20's {@code Mth.catmullrom}.
- **L43-L43** [Javadoc] → `public static final class Key`
  > A keyframe: a time in seconds and a target, reached by its interpolation.
- **L101-L101** [Javadoc] → `public static float[] pos(float x, float y, float z)`
  > 1.20's {@code posVec}: model y points down, so y is negated.
- **L106-L106** [Javadoc] → `public static float[] deg(float x, float y, float z)`
  > 1.20's {@code degreeVec}, in radians.
- **L112-L112** [Javadoc] → `public static float[] scale(float x, float y, float z)`
  > 1.20's {@code scaleVec}: stored as the change from 1.
- **L117-L117** [Javadoc] → `public void apply(Map<String, AnimatedPart> parts, long millis, float scale)`
  > 1.20's {@code KeyframeAnimations.animate}: adds this animation at a time to the parts' poses.
- **L157-L157** [Javadoc] → `private static int firstAtOrAfter(Key[] keys, float seconds)`
  > 1.20's {@code Mth.binarySearch} for the first keyframe whose time is at or after the given seconds.

### `ModelCamel`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/camel/client/ModelCamel.java`

- **L28-L28** [Javadoc] → `private final boolean baby`
  > 26.1's baby model: no baby scale, the baby animations.
- **L103-L103** [Javadoc] → `private static void box(AnimatedPart part, int u, int v, float x, float y, float z, int w, int h, int d, float grow, boolean mirror)`
  > 1.20's {@code texOffs(u, v)[.mirror()].addBox(x, y, z, w, h, d, new CubeDeformation(grow))}.
- **L145-L145** [Javadoc] → `private void applyHeadRotation(EntityCamel camel, float yaw, float pitch, float ageInTicks)`
  > 1.20: within 30 degrees aside and -25 to 45 up and down; tipped up to 45 degrees back by the dash cooldown.

### `BlockCherryLeaves`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/BlockCherryLeaves.java`

- **L74-L74** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > Placed by a player: never decays (1.20's {@code persistent=true}).
- **L129-L129** [Javadoc] → `static boolean reachesLog(World world, BlockPos start)`
  > @return true if a log is reachable from here through leaves in at most 6 steps (1.20's distance < 7)
- **L198-L198** [Javadoc] → `public Boolean waterFlowsThrough(IBlockState state, net.minecraft.world.IBlockAccess world, BlockPos pos, net.minecraft.util.EnumFacing side)`
  > A full collision box: water neither runs out of waterlogged leaves nor in (26.3's canPassThroughWall).

### `BlockPinkPetals`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/BlockPinkPetals.java`

- **L31-L31** [Javadoc] → `private static final int[][] QUADRANTS`
  > The quadrants of a north-facing block, in petal order, as {minX, minZ} in sixteenths.
- **L100-L100** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > 1.20: facing the opposite way to the placer.
- **L144-L144** [Javadoc] → `public static boolean canAddTo(IBlockState state)`
  > @return true if more petals can be placed into this state

### `CherryContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/CherryContent.java`

- **L42-L42** [Javadoc] → `public static WoodSet set`
  > Null when the stream is off.
- **L56-L56** [Javadoc] → `/** * Init: 26.3's`
  > Pre-init: tell Backport Core which blocks this mod ships first.
- **L57-L61** [Javadoc] → `public static void init()`
  > Init: 26.3's {@code cherry_checked} and {@code cherry_bees_005}, which Game Drops Backport's camps grow in their
  > jigsaw pools, are this mod's worldgen cherry where a cherry sapling would survive (the bee nest needs a bee
  > backport and is left out, as everywhere in this mod). Registered at init, after the camps' preInit fallback.

### `CherryTree`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/CherryTree.java`

- **L36-L36** [Javadoc] → `private final int flags`
  > {@code setBlockAndNotifyAdequately}'s flags, for the leaves placed through {@link Waterlogging}.
- **L112-L112** [Javadoc] → `private static int startOffset(Random rand)`
  > branch_start_offset_from_top: -4 to -3
- **L117-L117** [Javadoc] → `private BlockPos branch(World world, Random rand, int height, BlockPos pos, EnumFacing dir, int start, boolean trunkContinues)`
  > @return where the branch's canopy is centered: one above its last log
- **L183-L183** [Javadoc] → `private void hangingRow(World world, Random rand, BlockPos center, int range, int y)`
  > A row, then leaves hanging from under its rim where a leaf of this tree is directly above.
- **L220-L220** [Javadoc] → `private static boolean free(World world, BlockPos pos)`
  > 1.20's {@code TreeFeature.validTreePos}: air, or {@code replaceable_by_trees} (leaves, replaceable plants, water).

### `ItemPinkPetals`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/ItemPinkPetals.java`

- **L46-L49** [Javadoc] → `public static BlockPos addTarget(World world, BlockPos pos, EnumFacing facing)`
  > The petals a click adds one to: the clicked block, or the block the click would place into, while not yet
  > full; null when the click places new petals (or nothing).
- **L59-L63** [Javadoc] → `public boolean canPlaceBlockOnSide(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack)`
  > The client asks this before it sends a click to the server (as it does for slabs, which {@code ItemSlab} answers
  > the same way): without it, a click on petals is refused on the client because petals cannot stand on
  > petals, and adding a petal never happens in a real game.

### `CherryClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/cherry/client/CherryClient.java`

- **L32-L32** [Javadoc] → `public static void petal(World world, BlockPos pos, Random rand)`
  > Called from the leaves' random display tick: one petal just under the block.
- **L42-L42** [Javadoc] → `public void colors(ColorHandlerEvent.Block event)`
  > Pink petals' stems (tint index 1) take the biome's grass color, as 1.20's FlowerBed does.
- **L66-L69** [Javadoc] → `static final class Petal extends Particle`
  > 1.20's {@code CherryParticle}: lives 300 ticks, falls very slowly (gravity 0.00075), drifts sideways
  > more and more in one direction, spins, and is gone when it lands or stops against something.

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/client/ClientSetup.java`

- **L51-L51** [Javadoc] → `public static void postInit()`
  > Client post-init: work that must come after every mod's own setup (renderers that replace others').

### `BlockPotted`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/BlockPotted.java`

- **L41-L41** [Javadoc] → `private static final Map<Item, BlockPotted> BY_PLANT`
  > plant item -> its potted block
- **L51-L51** [Javadoc] → `public BlockPotted setPlant(Item plant)`
  > Links this pot with its plant's item; call once the item exists.
- **L137-L137** [Javadoc] → `public static final class Events`
  > Putting our plants into vanilla's empty pot.

### `Content`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/Content.java`

- **L23-L26** [Javadoc] → `public static final Composting COMPOST`
  > Items this mod makes compostable, for Village &amp; Pillage's composter: asked for while items register, handed
  > over from init (Backport Core's {@code compat.Composting}, Core 1.6.0).
- **L30-L30** [Javadoc] → `private static final Map<Item, Map<Integer, String>> ITEM_MODELS`
  > item -> (metadata -> model name under this mod's {@code models/item/}), in registration order
- **L33-L33** [Javadoc] → `private static final List<Block> BLOCKS`
  > Every block registered through here, for the blockstate check.
- **L39-L39** [Javadoc] → `public static final WoodRegistrar WOOD`
  > This mod's names for Backport Core's wood sets ({@code wood.WoodSet}): blocks harvested by axes, items, models.
- **L66-L71** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, @Nullable String tool)`
  > Names and registers a block. Its item, if it has one, is registered separately with
  > {@link #registerBlockItem} in the item event.
  >
  > @param tool the harvest tool ("axe", "pickaxe", "shovel"), or null for none
- **L83-L83** [Javadoc] → `public static ItemBlock registerBlockItem(IForgeRegistry<Item> registry, Block block)`
  > Registers a plain {@link ItemBlock} for a block, with its model at metadata 0.
- **L89-L89** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers a given item for a block, under the block's name, with its model at metadata 0.
- **L105-L105** [Javadoc] → `public static <I extends Item> I item(IForgeRegistry<Item> registry, String name, I item)`
  > Names and registers an item, with its model at metadata 0.
- **L115-L115** [Javadoc] → `public static void model(Item item, int meta, String model)`
  > Asks the client for one more model: {@code models/item/<model>.json} for this metadata.
- **L125-L125** [Javadoc] → `public static Map<Item, Map<Integer, String>> itemModels()`
  > @return every item model request, for the client and the self-test
- **L130-L130** [Javadoc] → `public static List<Block> blocks()`
  > @return every block registered through here
- **L135-L135** [Javadoc] → `private static final List<Block> MULTIPART`
  > Blocks drawn from a multipart-only blockstate: every state maps to the one model name "multipart".
- **L138-L145** [Javadoc] → `public static void multipart(Block block)`
  > Declares that a block's blockstate file is multipart-only.
  >
  > <p>The client then maps every state to one model name instead of one per state - the parts are
  > picked from the state when drawn, so nothing is lost, and a block whose states multiply (water's
  > LEVEL alone is 16) never asks the model loader for thousands of identical models.
  > {@link BlockPseudoWater} blocks must use this.

### `Owners`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/Owners.java`

- **L17-L17** [Javadoc] → `public static final String VILLAGE_AND_PILLAGE`
  > Owns the smithing table, bamboo, stripped logs and the five woods' extra signs, among others.
- **L19-L19** [Javadoc] → `public static final String BUZZY_BEES`
  > Owns honeycomb (sign waxing).
- **L21-L21** [Javadoc] → `public static final String NETHER_UPDATE`
  > Owns chains, crimson and warped wood, netherite, bastions and piglins.
- **L23-L23** [Javadoc] → `public static final String CAVES_AND_CLIFFS`
  > Owns amethyst, copper, glow ink, moss and the grove.
- **L25-L25** [Javadoc] → `public static final String WILD_UPDATE`
  > Owns sculk and the sculk sensor, mangrove wood, mud bricks, chest boats and ancient cities.
- **L27-L27** [Javadoc] → `public static final String GAME_DROPS`
  > Game Drops Backport (26.x): poplar.
- **L33-L33** [Javadoc] → `public static boolean present(String owner)`
  > @return true if that family mod is installed
- **L38-L41** [Javadoc] → `public static boolean shouldRegisterCopy(String path)`
  > For a block this mod copies from its owner: register ours only if no installed mod provides it.
  > Call from the block registry event (Core's table is complete by then).
- **L46-L49** [Javadoc] → `public static Block block(String owner, String name)`
  > @return the block registered under {@code owner:name} if the owner is installed, else ours under
  > this mod's id; null if neither exists
- **L57-L57** [Javadoc] → `public static Item item(String owner, String name)`
  > @return the item for {@code name} the same way as {@link #block}, or null
- **L65-L65** [Javadoc] → `public static Item theirs(String owner, String name)`
  > @return another family mod's item {@code owner:name}, or null when that mod or item is absent
- **L76-L76** [Javadoc] → `public static Block theirBlock(String owner, String name)`
  > As {@link #theirs}, for blocks.
- **L87-L91** [Javadoc] → `public static Item ours(String name)`
  > Looks up another stream's item by name, so streams never link against each other's classes.
  >
  > @return this mod's item {@code name}, or null when its stream is switched off
- **L98-L98** [Javadoc] → `public static Block ourBlock(String name)`
  > As {@link #ours(String)}, for blocks.

### `Vibrations`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/Vibrations.java`

- **L20-L20** [Javadoc] → `public static void entity(Entity entity, GameEvent event)`
  > {@code Entity.gameEvent(event)}: at the entity, the entity as the source.
- **L25-L25** [Javadoc] → `public static void entity(Entity entity, GameEvent event, @Nullable Entity source)`
  > {@code Entity.gameEvent(event, source)}: at the entity, another source.
- **L32-L32** [Javadoc] → `public static void block(World world, GameEvent event, BlockPos pos, @Nullable Entity source)`
  > {@code Level.gameEvent(source, event, pos)}: at the block's center, no block state.
- **L39-L39** [Javadoc] → `public static void block(World world, GameEvent event, BlockPos pos, @Nullable Entity source, @Nullable IBlockState state)`
  > {@code Level.gameEvent(event, pos, Context.of(source, state))}.

### `AxeStripping`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/common/wood/AxeStripping.java`

- **L28-L28** [Javadoc] → `public static final SoundEvent STRIP`
  > 1.13's {@code item.axe.strip}; 1.12.2 has no stripping sound.
- **L33-L33** [Javadoc] → `private static final java.util.List<java.util.function.Function<IBlockState, IBlockState>> RULES`
  > Rules that need the whole state (vanilla logs keep their wood in metadata); null means "not mine".
- **L50-L50** [Javadoc] → `public static void addRule(java.util.function.Function<IBlockState, IBlockState> rule)`
  > Adds a stripping rule for states a block-to-block pair cannot express.
- **L55-L55** [Javadoc] → `public static IBlockState stripped(IBlockState state)`
  > @return the stripped form of a state, or null if no rule of ours strips it

### `EffectParticles`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/effectparticles/EffectParticles.java`

- **L35-L35** [Javadoc] → `public static final int AMBIENT_ALPHA`
  > 1.20.6's {@code MobEffect.AMBIENT_ALPHA}: {@code Mth.floor(38.25F)}.
- **L37-L37** [Javadoc] → `public static final String VERSION`
  > The version these particles came in.
- **L40-L40** [Javadoc] → `public static final List<ResourceLocation> OWN_PARTICLE`
  > Effects another mod draws its own particle for (alpha 0 in the list).
- **L47-L47** [Javadoc] → `private static final Map<EntityLivingBase, Synced> LAST`
  > Server: what each entity's trackers were last sent. Server thread only.
- **L49-L49** [Javadoc] → `private static final Map<EntityLivingBase, Boolean> PENDING`
  > Server: entities whose effects changed this tick. Server thread only.
- **L51-L51** [Javadoc] → `public static int sent`
  > Messages sent, for the tests.
- **L54-L54** [Javadoc] → `static final Map<Integer, Synced> CLIENT`
  > Client: entity id to the list the server sent. Client thread only.
- **L60-L60** [Javadoc] → `public static boolean active()`
  > @return true while the client draws 1.20.5's particles: the option is on and 1.20.5 or later is shown
- **L69-L69** [Javadoc] → `public static final class Synced`
  > One entity's particles: each visible effect's ARGB color, and whether every visible effect is ambient.
- **L99-L99** [Javadoc] → `public static Synced compute(EntityLivingBase entity)`
  > 1.20.6's {@code updateSynchronizedMobEffectParticles} and {@code areAllEffectsAmbient}.
- **L118-L118** [Javadoc] → `public static int color(PotionEffect effect)`
  > 1.20.6's {@code MobEffect.createParticleOptions}: the effect's color, alpha 38 when ambient, else 255.
- **L125-L125** [Javadoc] → `public static Synced lastSent(EntityLivingBase entity)`
  > @return what the entity's trackers were last sent, or null (for the tests)
- **L134-L134** [Javadoc] → `public static void colorCalculated(PotionColorCalculationEvent event)`
  > Fired whenever 1.12.2 recomputes the blended color: an effect was added, changed or removed.
- **L140-L140** [Javadoc] → `public static void removed(PotionEvent.PotionRemoveEvent event)`
  > The last effect going leaves no color to compute, so removals are watched as well.
- **L157-L157** [Javadoc] → `public static void worldTick(TickEvent.WorldTickEvent event)`
  > After every entity's update: each changed entity's list, sent if it differs from what was sent.
- **L185-L185** [Javadoc] → `static void update(EntityLivingBase entity)`
  > Sends the entity's list to its trackers (and itself) if it changed.
- **L208-L208** [Javadoc] → `static void sendTo(EntityLivingBase entity, EntityPlayerMP player)`
  > Sends one player the entity's list, if it has particles.
- **L249-L253** [Javadoc] → `public static int effectColor(int vanilla, EntityLivingBase entity)`
  > Patch P3's hook, in {@code EntityLivingBase.updatePotionEffects} on both sides, with the blended color 1.12.2
  > just read. On the client, for an entity the server sent a list for, while {@link #active}: 1.20.6's {@code
  > tickEffects} particle, and 0 back so 1.12.2 draws nothing. Otherwise the color, unchanged.
- **L275-L280** [Javadoc] → `public static int roll(Random random, boolean invisible, Synced synced)`
  > 1.20.6's roll: one chance in 4 (15 while invisible, times 5 when every effect is ambient), then one of the
  > list's particles.
  >
  > @return the picked ARGB color, or 0 for no particle this tick (none rolled, or one another mod draws)
- **L294-L294** [Javadoc] → `public static Map<Integer, Synced> clientLists()`
  > @return the client's lists by entity id (client thread only)
- **L299-L299** [Javadoc] → `public static void received(int entityId, Synced synced)`
  > Client thread: the server's list for an entity (an empty one too: the server speaks for that entity).

### `EffectParticlesMessage`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/effectparticles/EffectParticlesMessage.java`

- **L14-L14** [Javadoc] → `static final int MAX`
  > More than any game has; a longer list is cut here.

### `EffectParticlesClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/effectparticles/client/EffectParticlesClient.java`

- **L21-L21** [Javadoc] → `public static int drawn`
  > Particles drawn, and the last one's color, for the client test.
- **L43-L43** [Javadoc] → `public static void schedule(final int entityId, final EffectParticles.Synced synced)`
  > From the network thread.
- **L53-L53** [Javadoc] → `public void joined(EntityJoinWorldEvent event)`
  > A new entity under an old id (it came back into view, or a player respawned) starts with no list.
- **L68-L68** [Javadoc] → `public void tick(TickEvent.ClientTickEvent event)`
  > Lists of entities no longer in the client's world are dropped every five seconds.
- **L98-L98** [Javadoc] → `public static void spawn(double x, double y, double z, int argb)`
  > 1.20.6's {@code addParticle} for an {@code entity_effect}: within 32 blocks and the particle setting.
- **L114-L114** [Javadoc] → `private static boolean shown(Minecraft mc, double x, double y, double z)`
  > 1.12.2's {@code RenderGlobal} rule for a particle that doesn't ignore range.

### `BlockHangingSign`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/BlockHangingSign.java`

- **L64-L64** [Javadoc] → `public abstract boolean canStay(World world, BlockPos pos, IBlockState state)`
  > @return true if this state may stay where it is
- **L88-L93** [Javadoc] → `public static class Ceiling extends BlockHangingSign`
  > Under a block. {@code rotation} 0-15 is saved; {@code attached} (hung by a V of chains, used when the
  > block above has no full bottom or the player sneaks) is kept by the tile, since metadata is full.
  > 1.20's rule for support: the block above holds up the middle of its bottom face (a full block, a fence,
  > a wall, iron bars, a chain).
- **L160-L160** [Javadoc] → `public static boolean holdsCenter(World world, BlockPos above)`
  > @return true if the block at {@code above} holds up the middle of its bottom face
- **L178-L178** [Javadoc] → `public static boolean fullBelow(World world, BlockPos above)`
  > @return true if the block above has a full bottom face, so the sign hangs by straight chains
- **L184-L187** [Javadoc] → `public static class Wall extends BlockHangingSign`
  > On a wall: the bracket goes into the block on the sign's left or right (its board faces along
  > {@code facing}, so the wall is beside it), or into another wall hanging sign along the same line.
- **L241-L241** [Javadoc] → `private static boolean attachesTo(World world, IBlockState sign, BlockPos at, EnumFacing face)`
  > 1.20's {@code canAttachTo}: another wall hanging sign on the same line, or a full face.

### `HangingSignContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/HangingSignContent.java`

- **L34-L34** [Javadoc] → `private static final Map<String, SoundType> SOUND_TYPES`
  > One sound type per 1.20 sound set, made eagerly (blocks take it in their constructors).
- **L50-L50** [Javadoc] → `public static BlockChain chain`
  > Our chain, or null when another mod provides chains (or the stream is off).
- **L109-L109** [Javadoc] → `public static Item chainItem()`
  > @return the chain item the recipe takes: the owner's, or ours
- **L118-L118** [Javadoc] → `public static void registerRecipes(RegistryEvent.Register<IRecipe> event)`
  > Low priority: other mods' stripped logs and chains are registered by then.

### `HangingWood`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/HangingWood.java`

- **L24-L24** [Javadoc] → `POPLAR("poplar", "hanging_sign", Owners.GAME_DROPS, -1)`
  > 26.3's poplar, Game Drops Backport's wood (its request 1).
- **L28-L28** [Javadoc] → `public final String soundSet`
  > 1.20's sound set: "hanging_sign" gives block.hanging_sign.break and the rest.
- **L30-L30** [Javadoc] → `public final String mod`
  > The family mod that adds this wood, or null for vanilla's and ours.
- **L33-L33** [Javadoc] → `private final int vanillaMeta`
  > 1.12.2's planks metadata for vanilla woods, else -1.
- **L43-L43** [Javadoc] → `public boolean present()`
  > @return true if this wood exists in this game, so its hanging signs are registered
- **L54-L60** [Javadoc] → `public ItemStack log()`
  > What the recipe takes: 1.20's stripped log of this wood from whichever mod has it. For vanilla woods:
  > Backport Core's (its shared blocks, from Core 1.5.1), else an older Village & Pillage's, else an older Update
  > Aquatic's copy, else this mod's own copy.
  >
  > @return the ingredient stack, or null when the wood's mod lacks it (no recipe)

### `ItemHangingSign`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/ItemHangingSign.java`

- **L86-L86** [Javadoc] → `IBlockState wallState(EntityPlayer player, EnumFacing clickedFace)`
  > The board faces the player, across the clicked wall: of the two directions along the wall, the one toward them.
- **L98-L98** [Javadoc] → `static int rotation(EntityPlayer player, boolean attached)`
  > 1.20: 16 directions when attached, else the nearest of 4 (in 16ths).

### `HangingSignRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/hangingsign/client/HangingSignRenderer.java`

- **L25-L25** [Javadoc] → `public static final int LINE_HEIGHT`
  > 1.20's hanging sign text: lines 9 apart, at most 60 pixels wide.
- **L86-L89** [Javadoc] → `protected void renderText(TileHangingSign te)`
  > The board's text, from the board's middle. Here the front only, in black; stream Sg's renderer
  > ({@code sign.client.HangingSignSidesRenderer}) draws both faces with their colors over this.
- **L110-L110** [Javadoc] → `protected static void textOrigin()`
  > 1.20's hanging sign text offset and scale (0.9 of a sign's), from the board's middle.
- **L127-L127** [Javadoc] → `static final class Model extends ModelBase`
  > 1.20's hanging sign layer, in 1.12.2's model parts.

### `HeadsContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/HeadsContent.java`

- **L39-L39** [Javadoc] → `public static final ResourceLocation PIGLIN`
  > Nether Update's piglin; only an adult one drops the head.
- **L50-L50** [Javadoc] → `public static BlockPiglinHead head`
  > Null when the stream is off.
- **L52-L52** [Javadoc] → `public static ItemPiglinHead headItem`
  > Null when the stream is off.
- **L121-L127** [Javadoc] → `public static EntityItem headDrop(EntityLivingBase dead, @Nullable ResourceLocation key, DamageSource source)`
  > 1.20's {@code Piglin.dropCustomDeathLoot}: a piglin (an adult: 1.20 drops no loot for babies) killed by
  > a charged creeper that has dropped no head yet drops a piglin head, and the creeper counts it.
  >
  > @param key the dead entity's registry name, null for an unregistered one
  > @return the head to drop, or null
- **L150-L153** [Javadoc] → `static final IBehaviorDispenseItem EQUIP`
  > 1.20's head behavior: put it on the first mob or armor stand in front that can wear it, or fail
  > (the failure click, the head stays in the dispenser).

### `ItemPiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/ItemPiglinHead.java`

- **L69-L69** [Javadoc] → `public static int rotationFor(float yaw)`
  > 1.12.2's and 1.20's 16-step rotation from the placer's yaw.

### `NoteBlockHeads`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/NoteBlockHeads.java`

- **L41-L41** [Javadoc] → `private static final Map<World, Map<BlockPos, Boolean>> TRACKED`
  > Per world: tracked note block positions and whether each was powered at the last look.
- **L43-L43** [Javadoc] → `private static final Map<World, Set<BlockPos>> PENDING`
  > Per world: positions to start tracking at the next tick, once neighbors can be read safely.
- **L51-L51** [Javadoc] → `public static boolean isHead(IBlockState state)`
  > @return true if the block above a note block makes it a mob head instrument (player heads included)
- **L57-L60** [Javadoc] → `public static SoundEvent soundFor(World world, BlockPos notePos)`
  > @return the sound a note block at {@code pos} plays with this head on top, or null when the head has
  > none (a player head) or there is no head
- **L91-L91** [Javadoc] → `public static boolean hasHead(World world, BlockPos notePos)`
  > @return true if a note block at this position has a head (any head) on top
- **L96-L96** [Javadoc] → `public static boolean play(World world, BlockPos notePos)`
  > {@link #play(World, BlockPos, net.minecraft.entity.Entity)} with no one playing it (redstone).
- **L101-L104** [Javadoc] → `public static boolean play(World world, BlockPos notePos, @Nullable net.minecraft.entity.Entity player)`
  > 1.20's {@code playNote} and {@code NoteBlock.triggerEvent} for a mob head: {@code note_block_play} from the
  > player (any head, the silent player head too), then the sound at the block's center, pitch 1.
- **L116-L116** [Javadoc] → `public static boolean isHeadItem(ItemStack stack)`
  > @return true for the items 1.20's {@code note_block_top_instruments} tag holds: every head
- **L147-L147** [Javadoc] → `static boolean activates(EntityPlayer player)`
  > 1.12.2's rule for whether a right click reaches the block: not sneaking, or sneaking empty-handed.
- **L230-L230** [Javadoc] → `public static void tick(World world)`
  > Starts tracking what is pending, then plays every tracked note block whose power just rose.
- **L274-L274** [Javadoc] → `public static Boolean trackedPower(World world, BlockPos pos)`
  > @return whether this note block is tracked, and its last power reading (null when not tracked)

### `TilePiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/TilePiglinHead.java`

- **L40-L40** [Javadoc] → `public float getAnimation(float partialTicks)`
  > 1.20's {@code getAnimation}: the counter, plus the partial tick while it runs.

### `HeadsClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/client/HeadsClient.java`

- **L25-L25** [Javadoc] → `public final class HeadsClient`
  > Stream Hd's client: the piglin head's block and item renderers and the worn-head layer.
- **L28-L28** [Javadoc] → `private final Set<RenderLivingBase<?>> seen`
  > Renderers already given a {@link LayerPiglinHead} (or found to need none).
- **L49-L53** [Javadoc] → `public void preRender(RenderLivingEvent.Pre<?> event)`
  > Before an entity is drawn: remembers it (for the item renderer) and, the first time its renderer is
  > seen, adds a worn-piglin-head layer beside each {@code LayerCustomHead} it has. Renderers are reached
  > as they are used, so those another mod adds late get the layer too.

### `ModelPiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/client/ModelPiglinHead.java`

- **L30-L30** [Javadoc] → `public void setupAnim(float animation, float yRot, float xRot)`
  > 1.20's {@code setupAnim(animation, yRot, xRot)}, degrees in.

### `RenderPiglinHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/heads/client/RenderPiglinHead.java`

- **L27-L27** [Javadoc] → `static EntityLivingBase drawing`
  > The living entity being drawn now (set around each entity render), so the item renderer can skip a worn head.
- **L59-L64** [Javadoc] → `static void renderHead(float x, float y, float z, EnumFacing facing, float rotation, float animation)`
  > Draws the head with its texture already bound.
  >
  > @param facing   {@code UP} for a standing head, else the direction a wall head looks
  > @param rotation degrees, for a standing head
- **L82-L82** [Javadoc] → `static float wallRotation(EnumFacing facing)`
  > 1.20's {@code RotationSegment.convertToDegrees(convertToSegment(facing.getOpposite()))}.
- **L87-L87** [Javadoc] → `public static final class ItemRenderer extends TileEntityItemStackRenderer`
  > The item: a standing head turned to face the viewer, as 1.12.2 draws its skull items.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/lookfeel/LookAndFeel.java`

- **L13-L13** [Javadoc] → `static final String[] REMOVED_MENU_TRACKS`
  > 1.19.4's menu tracks that 1.20 took out of the title screen's pool, by their file under {@code sounds/}.
- **L15-L15** [Javadoc] → `static final String[] MENU_TRACKS`
  > 1.20's four menu tracks, in this mod's sounds.
- **L17-L17** [Javadoc] → `static final String[] TRACK_OWNERS`
  > The mods whose sounds may hold 1.19's tracks: vanilla's own name, and Wild Update's.
- **L25-L25** [Javadoc] → `public static boolean enabled()`
  > @return true when the stream is on
- **L30-L30** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides: hands Core 1.20's pieces.

### `BrushPose`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/lookfeel/client/BrushPose.java`

- **L19-L19** [Javadoc] → `public static volatile int brushPosed`
  > For the client self-test: how many arms the pose set.

### `GameMusicPack`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/lookfeel/client/GameMusicPack.java`

- **L29-L29** [Javadoc] → `public static volatile boolean installed`
  > For the client self-test.
- **L32-L32** [Javadoc] → `static void install()`
  > Adds the pack: for every later reload, and to the live resource manager now (before the sound handler reads).

### `LookClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/lookfeel/client/LookClient.java`

- **L15-L15** [Javadoc] → `public static void init()`
  > From {@code ClientSetup}, in pre-init: before the sound handler first reads the sound lists.

### `BlockSounds`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/BlockSounds.java`

- **L52-L52** [Javadoc] → `public static final SoundEvent PLAYER_TELEPORT`
  > 1.20.3's {@code entity.player.teleport}, played where a player's ender pearl lands.
- **L60-L60** [Javadoc] → `public static final int WITHER_COLOR`
  > 1.20's {@code MobEffects.WITHER} color, and 1.12.2's.
- **L85-L85** [Javadoc] → `public static void apply()`
  > Called from init and after the settings change.
- **L100-L100** [Javadoc] → `private static void set(Block block, SoundType type)`
  > Sets a block's sound type; null puts back the one it had before this class first changed it.
- **L134-L134** [Javadoc] → `public static SoundType spongeSound(Block block, IBlockState state)`
  > P15: the {@code getSoundType(state, world, pos, entity)} added to {@code BlockSponge}: a wet sponge's own sounds.
- **L143-L146** [Javadoc] → `public static void absorbed(World world, int type, BlockPos pos, int data)`
  > P15: {@code BlockSponge.tryAbsorb}'s {@code worldIn.playEvent(2001, pos, id(water))}, the splash of a sponge that
  > just soaked up water; 1.20.2 also plays {@code block.sponge.absorb} there.
- **L154-L154** [Javadoc] → `public static SoundType soundOf(Block block, IBlockState state, World world, BlockPos pos, Entity entity)`
  > For the self-test: the sound a block makes now.

### `BugFixes`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/BugFixes.java`

- **L47-L47** [Javadoc] → `private static final Map<TileEntityShulkerBox, TileEntityShulkerBox.AnimationStatus> SHULKERS`
  > Every shulker box tile seen, with the lid's last status (null: not looked at yet).
- **L51-L51** [Javadoc] → `public static volatile int shulkerUpdates`
  > For the self-test: how many times a shulker box has updated its observers.
- **L63-L67** [Javadoc] → `public static List<Entity> fallingBlockVictims(World world, Entity falling, AxisAlignedBB box)`
  > {@code EntityFallingBlock.fall}'s victims. 1.20's {@code FallingBlockEntity.causeFallDamage} hurts only
  > {@code LIVING_ENTITY_STILL_ALIVE} and {@code NO_CREATIVE_OR_SPECTATOR}; 1.12.2 hurt every entity in the box, so a
  > landing anvil destroyed the items and experience orbs under it.
- **L85-L88** [Javadoc] → `public static void barrierParticle(World world, EnumParticleTypes type, double x, double y, double z, double dx, double dy, double dz, int... args)`
  > {@code WorldClient.showBarrierParticles}'s particle. 1.20.3's {@code block_marker} particle overrides the
  > limiter, so it shows at Minimal particles; 1.12.2's barrier particle was dropped there like any other.
- **L95-L95** [Javadoc] → `public static boolean barrierForced(EnumParticleTypes type)`
  > @return whether a barrier's particle is spawned past the Particles setting
- **L102-L102** [Javadoc] → `private static Entity chorusEater`
  > Who is finishing chorus fruit now (server thread), set on the method's first line.
- **L109-L112** [Javadoc] → `public static void chorusStart(World world, EntityPlayer player, double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch)`
  > The sound 1.12.2 plays where the eater stood. 1.20.3 plays none there; a silent eater makes none either way
  > (26.4's fix, which Backport Core 1.5.0 makes on this same call).
- **L120-L123** [Javadoc] → `public static void chorusEnd(Entity entity, SoundEvent sound, float volume, float pitch)`
  > The sound where the eater landed. 1.12.2's {@code entity.playSound} leaves out a player who ate it (their own
  > client was meant to play it, and does not); 1.20.3's {@code ChorusFruitItem} plays it for everyone there.
- **L134-L134** [Javadoc] → `public static boolean wolfShouldAttack(boolean vanilla, EntityLivingBase target)`
  > What {@code EntityWolf.shouldAttackEntity} returns: 1.20.5's {@code Wolf.wantsToAttack} adds armor stands.
- **L150-L154** [Javadoc] → `public static void worldTick(TickEvent.WorldTickEvent event)`
  > 1.20.2's {@code ShulkerBoxBlockEntity.doNeighborUpdates} runs {@code updateNeighbourShapes} as the lid starts
  > opening, is fully open, starts closing and is shut, which observers see. 1.12.2's lid told no one. (Telling the
  > other neighbors is 1.19.3's, Wild Update Backport's.) Checked once a tick, after the lid has moved.
- **L187-L187** [Javadoc] → `private static final Map<UUID, Entity> TRAVELING`
  > Owners of projectiles changing dimension this tick, by the projectile's UUID (the copy keeps it).
- **L190-L195** [Javadoc] → `public static void projectileTravels(EntityTravelToDimensionEvent event)`
  > 1.20.3's {@code Projectile.restoreFrom} carries the cached owner over to the copy a portal makes, so an arrow,
  > snowball, ender pearl, potion or fireball that goes through still belongs to whoever shot it (kill credit,
  > damage, pickup rights). 1.12.2 copies the projectile through its saved data, which keeps no arrow's or fireball's
  > shooter and finds a throwable's thrower by name only in the new world, so the copy had no owner.
- **L220-L220** [Javadoc] → `public static void serverTick(TickEvent.ServerTickEvent event)`
  > A travel another mod stopped after this one saw it leaves nothing behind past the tick.
- **L255-L259** [Javadoc] → `public static void armorStandAir(LivingEvent.LivingUpdateEvent event)`
  > 1.20.3 puts armor stands in {@code #can_breathe_under_water}. 1.12.2's ran out of air like a mob, so every 15
  > seconds under water they puffed out bubbles (the drowning damage they ignore). Topped up before the air is
  > counted down, on both sides.
- **L269-L275** [Javadoc] → `public static void slimeSpawner(LivingSpawnEvent.CheckSpawn event)`
  > 1.20.3's {@code Slime.checkSlimeSpawnRules}: from a spawner, a slime needs only what any mob does (a block below
  > it can spawn on: a sturdy top, not too bright) and room; the slime chunk, swamp, height and moon rules are for
  > natural spawns. 1.12.2's {@code EntitySlime.getCanSpawnHere} applied them to spawners too, so a slime spawner did
  > nothing outside a slime chunk or swamp. Magma cubes keep their own rules. Left alone when another mod has decided
  > already.

### `DyeRecipes`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/DyeRecipes.java`

- **L28-L28** [Javadoc] → `private static final String[] DYES`
  > Forge's dye ore names, in {@code EnumDyeColor.getDyeDamage} order.
- **L65-L65** [Javadoc] → `static Ingredient others(Item item, EnumDyeColor color)`
  > Every color of the item but {@code color} (1.20's tag minus that color's item).

### `EnchantingTables`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/EnchantingTables.java`

- **L18-L18** [Javadoc] → `public static boolean transmits(World world, BlockPos pos)`
  > 1.20's {@code #replaceable}, read as 1.12.2's replaceable materials (and any air block).
- **L24-L27** [Javadoc] → `public static float power(float vanilla, World world, BlockPos table)`
  > P13, before {@code ContainerEnchantment.onCraftMatrixChanged} seeds its random: 1.12.2's bookshelf power in,
  > 1.20's out. Forge's {@code getEnchantPower} is still each shelf's power, so modded bookshelves keep theirs.
- **L49-L53** [Javadoc] → `public static boolean particlesPass(World world, BlockPos between)`
  > P13, {@code BlockEnchantmentTable.randomDisplayTick}'s {@code worldIn.isAirBlock(pos.add(i / 2, 0, j / 2))}: whether
  > a shelf's particles fly to the table. 1.12.2's loop asks this for the lower row's halfway block only, for both
  > rows' shelves.

### `MechanicsHooks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/MechanicsHooks.java`

- **L31-L31** [Javadoc] → `public static final String ARROW_ITEM`
  > The entity tag key holding a shot arrow's item, as 1.20.3's {@code AbstractArrow.pickupItemStack}.
- **L41-L45** [Javadoc] → `public static Vec3d shieldLook(EntityLivingBase entity, float partialTicks)`
  > Replaces {@code this.getLook(1.0F)} in {@code EntityLivingBase.canBlockDamageSource}. 1.20.3's
  > {@code isDamageSourceBlocked} uses {@code calculateViewVector(0, yHeadRot)}: the facing without the pitch, so a
  > player looking straight up or down still blocks what is in front (1.12.2's vector shrinks to nothing there).
- **L56-L60** [Javadoc] → `public static void slimeJump(Entity slime, double motionY)`
  > Replaces {@code this.motionY = v} in {@code EntitySlime.jump} and {@code EntityMagmaCube.jump}. 1.20's
  > {@code Slime.jumpFromGround} uses {@code getJumpPower()}, which adds Jump Boost's {@code 0.1 * (amplifier + 1)}
  > as every other mob's jump does (1.12.2's slimes set a fixed speed).
- **L73-L73** [Javadoc] → `public static void eatingTick(LivingEntityUseItemEvent.Tick event)`
  > Where an entity eating chorus fruit stood on its last use tick, just before the fruit is eaten.
- **L82-L82** [Javadoc] → `public static void eaten(LivingEntityUseItemEvent.Finish event)`
  > 1.20's {@code ChorusFruitItem.finishUsingItem} calls {@code resetFallDistance()} after a teleport.
- **L98-L102** [Javadoc] → `public static void arrowShot(EntityJoinWorldEvent event)`
  > 1.20.3's {@code AbstractArrow(type, owner, level, stack)}: the arrow keeps the shot item and takes its custom
  > name. A bow spawns its arrow from {@code onPlayerStoppedUsing} while the bow is still the player's active item
  > and before the ammunition shrinks, so the ammunition is found as {@code ItemBow.findAmmo} finds it.
- **L127-L127** [Javadoc] → `public static ItemStack findAmmo(EntityPlayer player)`
  > {@code ItemBow.findAmmo}: the off hand, the main hand, then the inventory in order.
- **L148-L151** [Javadoc] → `public static ItemStack arrowPickup(ItemStack vanilla, EntityArrow arrow)`
  > P12: follows {@code this.getArrowStack()} in {@code EntityArrow.onCollideWithPlayer}. An arrow shot from a named
  > item gives that item back, as 1.20.3's {@code getPickupItem} returns a copy of {@code pickupItemStack}.

### `MeleeReach`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/MeleeReach.java`

- **L11-L11** [Javadoc] → `public static final double REACH`
  > 1.20.2's {@code Mob.DEFAULT_ATTACK_REACH}.
- **L21-L25** [Javadoc] → `public static double distance(EntityLiving attacker, EntityLivingBase target, double distSq, double reach)`
  > Called first in each patched {@code checkAndPerformAttack(target, distSq)}; the result replaces {@code distSq}.
  >
  > @param reach the method's own {@code getAttackReachSqr(target)}
- **L37-L37** [Javadoc] → `public static boolean canHit(EntityLiving attacker, EntityLivingBase target)`
  > 1.20.2's {@code isWithinMeleeAttackRange} and line of sight.
- **L42-L42** [Javadoc] → `public static boolean withinRange(EntityLivingBase attacker, EntityLivingBase target)`
  > {@code Mob.isWithinMeleeAttackRange}: the attack box touches the target's hitbox.
- **L48-L48** [Javadoc] → `public static AxisAlignedBB attackBox(EntityLivingBase attacker)`
  > {@code Mob.getAttackBoundingBox}.
- **L61-L66** [Javadoc] → `public static AxisAlignedBB hitbox(EntityLivingBase target)`
  > {@code LivingEntity.getHitbox}: a rider's box starts no lower than the point it sits at (1.12.2's
  > {@code posY + getMountedYOffset()} of the mount, where 1.20.2 has {@code getPassengerRidingPosition}).
  >
  > @return null when nothing of the box is left above that point

### `NewGameRules`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/NewGameRules.java`

- **L41-L41** [Javadoc] → `public static void add(GameRules rules)`
  > Adds the rules a world's rules lack, at 1.20.5's defaults.
- **L70-L73** [Javadoc] → `public static boolean pearlOwnerAlive(EntityLivingBase thrower)`
  > P17, {@code EntityEnderPearl.onUpdate}'s {@code !thrower.isEntityAlive()}: a dead player's pearl vanishes only
  > while {@code enderPearlsVanishOnDeath} is true (1.20.2's {@code ThrownEnderpearl.tick}).
- **L78-L78** [Javadoc] → `public static boolean projectilesCanBreakBlocks(World world)`
  > {@code projectilesCanBreakBlocks}: true without the setting.
- **L83-L86** [Javadoc] → `public static int portalTime(EntityPlayer player)`
  > P18, the body of {@code EntityPlayer.getMaxInPortalTime}: 1.20.3's {@code Player.getPortalWaitTime},
  > {@code max(1, rule)} by whether the player is invulnerable (1.12.2: 1 or 80).
- **L95-L95** [Javadoc] → `public static int spawnChunkRadius(int fallback)`
  > The spawn chunks' radius from the overworld's {@code spawnChunkRadius}, or {@code fallback} without the rule.
- **L108-L113** [Javadoc] → `public static int precipitationRoll(Random random, int bound, World world)`
  > P19, {@code WorldServer.updateBlocks}'s {@code this.rand.nextInt(16)} that decides a chunk's snow and ice try:
  > 0 means try. With the setting, 0 comes back with 1.20.2's chance of at least one of {@code randomTickSpeed}
  > tries at 1 in 48 (3: 6.1%, 1.12.2: 6.25%; 0: never). At most one try per chunk per tick, as 1.12.2's code has
  > one.

### `SmallTweaks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/SmallTweaks.java`

- **L24-L24** [Javadoc] → `public final class SmallTweaks`
  > The smallest 1.20.x changes: hoppers under full blocks (P14), barrier landings (P16), the ender pearl's sound.
- **L33-L38** [Javadoc] → `public static List<EntityItem> captureItems(World world, double x, double y, double z)`
  > Replaces {@code TileEntityHopper.getCaptureItems(world, x, y, z)} in {@code pullItems}, reached when there is no
  > container above. 1.20.5's {@code HopperBlockEntity.suckInItems}: a hopper block (grid aligned: not a hopper
  > minecart) with a block above whose collision box is a full cube picks up no items, unless that block is a
  > beehive or bee nest ({@code #does_not_block_hoppers}).
- **L69-L73** [Javadoc] → `public static boolean barrierLanding()`
  > The {@code addLandingEffects} P16 adds to {@code BlockBarrier}: true means handled, so a fall onto a barrier
  > spawns none of the dust 1.12.2 draws with the barrier's sprite. (Running over one already shows none: 1.12.2
  > skips invisible blocks there.)
- **L80-L84** [Javadoc] → `public static void pearlTeleport(EnderTeleportEvent event)`
  > 1.20.3's {@code ThrownEnderpearl.onHit} plays {@code entity.player.teleport} at the pearl when it teleports its
  > player. 1.12.2's pearl posts this event for a player it is about to teleport, with the pearl's position; a
  > chorus fruit or an enderman posts it without a pearl there.

### `SpawnChunks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/SpawnChunks.java`

- **L9-L9** [Javadoc] → `public static volatile int radius`
  > In chunks around the spawn's chunk; 0 or less keeps none. Another backport may change it.
- **L19-L22** [Javadoc] → `public static int effectiveRadius()`
  > {@link #radius}, or, while it is above 0, the overworld's {@code spawnChunkRadius} game rule (1.20.5, added by
  > {@link NewGameRules}). A radius of 0 set by another backport wins over the rule.
- **L28-L28** [Javadoc] → `public static boolean isSpawnChunk(World world, int x, int z)`
  > Replaces the body of {@code World.isSpawnChunk(x, z)}.
- **L40-L40** [Javadoc] → `public static int prepareBlocks()`
  > {@code initialWorldChunkLoad}'s 192: how far, in blocks, the start area reaches (below the start: none).
- **L49-L49** [Javadoc] → `public static int prepareStart()`
  > {@code initialWorldChunkLoad}'s -192, where the loops start.
- **L54-L54** [Javadoc] → `public static int prepareCount()`
  > {@code initialWorldChunkLoad}'s 625, the chunk count its progress is out of.

### `MechanicsClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/client/MechanicsClient.java`

- **L15-L15** [Javadoc] → `public final class MechanicsClient`
  > Client parts of the mechanics stream: 1.20.3's bat, and 1.20.3's names of looked-at entities (P20).
- **L27-L30** [Javadoc] → `public static final class BatRender extends RenderLiving<EntityBat>`
  > 1.20.3's {@code BatRenderer}: the new model at full size (shadow 0.25), no bobbing of its own (the animations
  > move it). With the setting off it hands the bat to 1.12.2's {@link RenderBat}.
- **L55-L61** [Javadoc] → `public static boolean canRenderName(Entity entity)`
  > P20, the body of {@code Render.canRenderName}, for entities whose renderer does not override it (not mobs):
  > 1.12.2 shows a name only with {@code CustomNameVisible}; 1.20.3's {@code EntityRenderer.shouldShowName} also
  > shows a custom name while the entity is under the crosshair. 1.20.3's crosshair entity is any entity the
  > crosshair hits; 1.12.2 keeps that in {@code objectMouseOver}, since its {@code pointedEntity} is set only for
  > living entities and item frames (whose renderers do not come here).
- **L69-L69** [Javadoc] → `static Entity crosshairEntity()`
  > 1.20.3's {@code Minecraft.crosshairPickEntity}: the entity the crosshair hits, of any kind.

### `ModelBat120`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/mechanics/client/ModelBat120.java`

- **L17-L17** [Javadoc] → `static final class Clocks`
  > A bat's two animation clocks, 1.20.3's {@code flyAnimationState} and {@code restAnimationState}.

### `FutureMcPairs`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/migrate/FutureMcPairs.java`

- **L25-L25** [Javadoc] → `static final List<String> SAME_BLOCKS`
  > Blocks of the same name in both.
- **L41-L41** [Javadoc] → `public static List<String[]> blockPairs()`
  > @return every {our block, their block} pair
- **L50-L50** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.
- **L74-L74** [Javadoc] → `public static List<String[]> corePairs()`
  > {Core's, Future MC's} for Backport Core's stripped logs and woods, while Core registers them.
- **L88-L88** [Javadoc] → `public static void stripFirst(PlayerInteractEvent.RightClickBlock event)`
  > With ours kept, our stripping goes ahead of theirs; it cancels the click when it strips, so theirs never runs.

### `DeathMessages`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/misc/DeathMessages.java`

- **L26-L26** [Javadoc] → `public static final DamageSource GENERIC_KILL`
  > 1.20's {@code generic_kill}, with {@code OUT_OF_WORLD}'s properties.
- **L28-L28** [Javadoc] → `public static final DamageSource OUTSIDE_BORDER`
  > 1.20's {@code outside_border}, with {@code IN_WALL}'s properties.
- **L38-L38** [Javadoc] → `public static boolean enabled()`
  > @return true while the change is on
- **L55-L55** [Javadoc] → `public static DamageSource replacement(EntityLivingBase entity, DamageSource source, float amount)`
  > @return the 1.20 source this vanilla hit is recorded with, or null when it is not one of the two
- **L66-L66** [Javadoc] → `static float borderDamage(EntityLivingBase entity)`
  > @return 1.12.2's border damage for this entity this tick (as {@code onEntityUpdate}), or -1 when it takes none
- **L106-L106** [Javadoc] → `static final class Entries extends ArrayList<CombatEntry>`
  > A combat tracker's entry list that records the next armed hit with its 1.20 source.

### `StepSounds`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/misc/StepSounds.java`

- **L40-L40** [Javadoc] → `public static volatile String lastCombination`
  > For the self-test: the last combination played ({@code top>below}), or null.
- **L46-L46** [Javadoc] → `public static boolean enabled()`
  > @return true while 1.20's step sounds are on
- **L64-L64** [Javadoc] → `public static void playStepSound(Entity entity, BlockPos pos, Block block)`
  > P2: {@code Entity.move}'s step sound.
- **L88-L88** [Javadoc] → `public static volatile Block lastUnderwater`
  > For the self-test: the block of the last muffled underwater step, or null.
- **L91-L96** [Javadoc] → `public static void swimSound(Entity entity, SoundEvent sound, float volume, float pitch)`
  > P2, {@code Entity.move}'s swim sound, which 1.12.2 plays in water instead of a step. 1.20.6's
  > {@code Player.playStepSound} plays the swim sound and the block's step muffled (0.05 of its volume, pitch 0.8),
  > reached only while the player walks on the bottom ({@code Entity.vibrationAndSoundEffectsFromBlock}: on the
  > ground or a ladder). Swimming above the bottom plays the swim sound alone, as before.

### `BiomeMusic`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/music/BiomeMusic.java`

- **L24-L24** [Javadoc] → `public static final class Entry`
  > One entry of a {@code music.overworld.*} list: a 1.20.6 track name, its weight and volume.
- **L37-L37** [Javadoc] → `static final Map<String, List<Entry>> LISTS`
  > 1.20.6's music biomes (the part of each event name after {@code music.overworld.}), in sounds.json order.
- **L41-L41** [Javadoc] → `public static final Map<String, List<Entry>> ADDED_26_2`
  > 26.2's additions to the lists ({@link #add}), by music biome: fingerspit's tracks.
- **L43-L43** [Javadoc] → `public static final String[] FINGERSPIT`
  > fingerspit's five tracks, 26.2's, which Game Drops Backport ships.
- **L47-L47** [Javadoc] → `public static final String[] REGIONS_1_18`
  > 1.18's music biomes, whose lists 1.20 rewrote; Caves &amp; Cliffs chooses where they play.
- **L113-L117** [Javadoc] → `private static final Map<String, String> VANILLA`
  > 1.12.2's biomes by registry path, to 1.20.6's music biome (OverworldBiomes: forest() gives birch and old growth
  > birch forests the forest's music, darkForest() too; badlands() all three badlands; oldGrowthTaiga() both old
  > growth taigas).
- **L119-L119** [Javadoc] → `private static final Map<String, String> MODERN`
  > Modern ids other mods' biomes may carry as their path, to their music biome.
- **L156-L156** [Javadoc] → `private static void add(String biome, String... entries)`
  > A later version's entries at the end of a music biome's list.
- **L182-L182** [Javadoc] → `public static boolean enabled()`
  > @return true while the feature is on
- **L187-L187** [Javadoc] → `public static Map<String, List<Entry>> lists()`
  > @return the music biomes, in sounds.json order
- **L192-L192** [Javadoc] → `public static SoundEvent event(String biome)`
  > @return the event of a music biome, or null (feature off, or the grove's while its stream is off)
- **L201-L201** [Javadoc] → `public static List<SoundEvent> events()`
  > @return every registered biome music event
- **L211-L211** [Javadoc] → `public static String musicOf(@Nullable Biome biome)`
  > @return the music biome of a biome, or null for one with only the game music
- **L227-L227** [Javadoc] → `private static final Map<String, String> OLD_NAMES`
  > 1.12.2's tracks, by the names 1.20 gave their files (23w14a's rename).
- **L229-L229** [Javadoc] → `private static final String[] OURS`
  > The tracks this mod ships.
- **L241-L245** [Javadoc] → `public static String file(String track)`
  > @return the sound file of a 1.20.6 track name ({@code namespace:music/game/...}) from the mod that ships it, or
  >         null when that mod is not installed: 1.12.2's own, this mod's, Caves &amp; Cliffs' 1.18 tracks, Wild
  >         Update's swamp tracks, Game Drops' 26.2 tracks
- **L279-L279** [Javadoc] → `public static String soundsJson()`
  > @return this mod's {@code sounds.json} part with every music biome's list, of the tracks installed

### `BiomeMusicClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/music/client/BiomeMusicClient.java`

- **L29-L29** [Javadoc] → `public static volatile String lastBiome`
  > For the client self-test: the last music biome the step chose, or null.
- **L35-L35** [Javadoc] → `public static void init()`
  > From {@code ClientSetup.init}, in pre-init: before the sound handler first reads the sound lists.
- **L52-L52** [Javadoc] → `static GameMusic.Track pick(GameMusic.Situation s)`
  > @return 1.20's choice, or null to leave the choice as it is
- **L83-L83** [Javadoc] → `static String region18(@Nullable SoundEvent event)`
  > @return the 1.18 music biome Caves &amp; Cliffs chose ({@code cavesandcliffsbackport:music.overworld.<id>}), or null
- **L112-L112** [Javadoc] → `static boolean addPack(IResourcePack pack)`
  > Adds a built-in pack for every later reload and to the live resource manager now.

### `BiomeMusicPack`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/music/client/BiomeMusicPack.java`

- **L25-L25** [Javadoc] → `public static volatile boolean installed`
  > For the client self-test.

### `ChunkFailures`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/ChunkFailures.java`

- **L34-L34** [Javadoc] → `public interface Listener`
  > Who shows the toast (the client).
- **L36-L36** [Javadoc] → `void chunkFailure(boolean load, ChunkPos pos)`
  > Called on the thread that caught the failure.
- **L52-L52** [Javadoc] → `public static volatile int reports`
  > For the self-tests: the reports so far, and the last one ("load [x, z]" / "save [x, z]").
- **L66-L66** [Javadoc] → `public static void saving(Chunk chunk)`
  > {@code ChunkProviderServer.saveChunkData(chunk)} starts.
- **L73-L73** [Javadoc] → `public static void loading(int x, int z)`
  > {@code ChunkProviderServer.loadChunkFromFile(x, z)} starts.
- **L98-L102** [Javadoc] → `public static synchronized boolean install()`
  > Adds the appender to the three loggers (again, if a log4j reconfiguration dropped it). Safe to call often.
  >
  > @return true when it is in place
- **L174-L174** [Javadoc] → `private static ChunkPos beingSaved()`
  > The chunk the file IO thread is writing: the one entry of a loader's {@code chunksBeingSaved}.
- **L206-L209** [Javadoc] → `static ChunkPos queuedPos(String text)`
  > QueuedChunk.toString: {@code "net.minecraftforge.common.chunkio.QueuedChunk {
  > x: 1
  > z: 2
  > world: ..."}.

### `DiskSpace`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/DiskSpace.java`

- **L7-L7** [Javadoc] → `public final class DiskSpace`
  > 1.20.6's {@code LevelStorageAccess.checkForLowDiskSpace}: under 64 MB usable on the drive of a world's folder.
- **L10-L10** [Javadoc] → `public static final long WARNING_THRESHOLD`
  > 1.20.6's {@code LevelStorageSource.DISK_SPACE_WARNING_THRESHOLD}.
- **L13-L13** [Javadoc] → `public static volatile Long testUsableSpace`
  > For the self-tests: the usable space every check sees, or null for the drive's own.
- **L20-L20** [Javadoc] → `public static long estimate(File folder)`
  > @return the usable bytes on the folder's drive; Long.MAX_VALUE when it cannot be read, as 1.20.6

### `LowDiskSpaceTicker`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/LowDiskSpaceTicker.java`

- **L17-L17** [Javadoc] → `public static final int AUTOSAVE_INTERVAL`
  > 1.20.6's autosave interval at 20 ticks a second.
- **L20-L20** [Javadoc] → `public interface Listener`
  > Who shows the toast.
- **L28-L28** [Javadoc] → `private volatile boolean afterSaveAll`
  > Set by {@code /save-all}, which runs before its save; the check comes at the end of that tick.
- **L31-L31** [Javadoc] → `public static volatile int checks`
  > For the self-tests: how often the disk was looked at.
- **L38-L38** [Javadoc] → `public static File worldFolder()`
  > @return the integrated server's overworld folder, or null on a dedicated server or with no world
- **L49-L49** [Javadoc] → `public static void check()`
  > 1.20.6's {@code IntegratedServer.warnOnLowDiskSpace}.
- **L83-L83** [Javadoc] → `public void advance(int ticks)`
  > Counts server ticks toward the next autosave check.
- **L92-L92** [Javadoc] → `public void onCommand(CommandEvent event)`
  > {@code /save-all} saves everything: the check follows once the command has run.

### `Presentation1205`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/Presentation1205.java`

- **L11-L11** [Javadoc] → `public static final ResourceLocation VANILLA_TEXT`
  > The vanilla text folder of this stream's keys, and of 1.12.2's keys in Viossa.
- **L43-L43** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides: 1.20.5 joins Core's versions, with this stream's text.

### `LevelData`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/LevelData.java`

- **L34-L34** [Javadoc] → `static final DateTimeFormatter FILE_DATE`
  > 1.20.6's {@code FileNameDateFormatter}: {@code yyyy-MM-dd_HH-mm-ss}.
- **L43-L43** [Javadoc] → `private static final Map<String, Object[]> CACHE`
  > The world list reads every world's level.dat; a file unchanged since is not read again.
- **L49-L49** [Javadoc] → `public static Exception issue(File folder, boolean old)`
  > @return what reading the file throws, or null when it reads as a world
- **L66-L66** [Javadoc] → `public static synchronized Exception cachedIssue(File folder)`
  > {@link #issue} of level.dat, remembered while the file's time and size stay the same.
- **L81-L81** [Javadoc] → `public static Instant modified(File folder, boolean old)`
  > @return the file's modification time, or null (1.20.6's {@code getFileModificationTime})
- **L91-L91** [Javadoc] → `public static long lastPlayed(File folder)`
  > 1.20.6's {@code LevelStorageSource.getFileModificationTime(LevelDirectory)}: level.dat's, else level.dat_old's, else -1.
- **L100-L100** [Javadoc] → `public static boolean listed(File folder)`
  > 1.20.6's world list shows a folder with either file present.
- **L105-L108** [Javadoc] → `public static boolean restoreFromOld(File folder)`
  > 1.20.6's {@code restoreLevelDataFromOld}, {@code Util.safeReplaceOrMoveFile(level.dat, level.dat_old,
  > level.dat_corrupted_<date>, true)}: level.dat (if any) moves aside, then level.dat_old becomes level.dat.
- **L146-L146** [Javadoc] → `private static boolean retry(String what, Step step)`
  > 1.20.6's {@code Util.runWithRetries(10, ...)}.

### `Presentation1205Client`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/Presentation1205Client.java`

- **L76-L76** [Javadoc] → `public void onWorldLoad(WorldEvent.Load event)`
  > The integrated server's worlds load: the appender goes back on if a log4j reconfiguration took it off.
- **L84-L84** [Javadoc] → `public void onClientTick(TickEvent.ClientTickEvent event)`
  > IntegratedServer.tickServer: pausing saves everything, which ends with the disk check.

### `RecoverWorldDataScreen`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/RecoverWorldDataScreen.java`

- **L32-L32** [Javadoc] → `public static final String BUG_TRACKER`
  > 1.20.6's bug tracker link.
- **L34-L34** [Javadoc] → `static final DateTimeFormatter DATE`
  > 1.20.6's {@code WorldSelectionList.DATE_FORMAT}.
- **L69-L69** [Javadoc] → `private String info(boolean old, @Nullable Exception issue)`
  > 1.20.6's {@code buildInfo}: one file's line.
- **L121-L121** [Javadoc] → `public void confirmClicked(boolean result, int id)`
  > The link screen's answer: Open opens the bug tracker (Copy to Clipboard copied it already).
- **L151-L151** [Javadoc] → `public void attemptRestore()`
  > 1.20.6's {@code attemptRestore}.
- **L174-L174** [Javadoc] → `static boolean backupWithToast(Minecraft mc, File saves, String folderName)`
  > 1.20.6's {@code EditWorldScreen.makeBackupAndShowToast}.

### `Screens1206`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/Screens1206.java`

- **L14-L14** [Javadoc] → `public final class Screens1206`
  > 1.20.6's ConfirmScreen, AlertScreen and GenericMessageScreen, laid out as 1.20.6 lays them out.
- **L18-L18** [Javadoc] → `static final int LINE`
  > 1.20.6's {@code MultiLineLabel} and font line height.
- **L24-L24** [Javadoc] → `public static String text(String key, Object... args)`
  > I18n text with the language file's {@code \n} turned into line breaks (1.12.2's files keep it literal).
- **L43-L43** [Javadoc] → `public static class Confirm extends GuiScreen`
  > 1.20.6's {@code ConfirmScreen}: title, message and two buttons; Escape answers no.
- **L101-L101** [Javadoc] → `public void answer(boolean yes)`
  > For the self-tests: presses yes or no.
- **L107-L107** [Javadoc] → `public static class Alert extends GuiScreen`
  > 1.20.6's {@code AlertScreen}: title at 70, message at 90, one button (Back); Escape closes the screen.
- **L146-L149** [Javadoc] → `public static class Message extends GuiScreen`
  > 1.20.6's {@code GenericMessageScreen} (one centered line), shown for a frame before slow work, as 1.20.6's
  > {@code forceSetScreen} draws it: the work runs on the tick after the screen was first drawn.

### `SystemToast1205`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/SystemToast1205.java`

- **L22-L22** [Javadoc] → `public enum Id`
  > 1.20.6's {@code SystemToast.SystemToastId}s this stream shows.
- **L136-L136** [Javadoc] → `private static void row(GuiToast gui, int w, int v, int y, int h)`
  > 1.20.6's {@code renderBackgroundRow}: a row of the 160 by 32 sprite at v, stretched to w by 64-wide tiles.
- **L158-L158** [Javadoc] → `public static void add(Minecraft mc, Id id, String title, @Nullable String message)`
  > 1.20.6's {@code SystemToast.add}: Core's drawer when it has one.
- **L165-L165** [Javadoc] → `public static void addOrUpdate(GuiToast toasts, Id id, String title, @Nullable String message)`
  > 1.20.6's {@code SystemToast.addOrUpdate}: Core's drawer when it has one.
- **L178-L178** [Javadoc] → `public static SystemToastView find(Minecraft mc, Id id)`
  > @return the shown or waiting toast of this id, in Core's drawer or 1.12.2's toast list, or null
- **L185-L185** [Javadoc] → `public static void clear(Minecraft mc)`
  > Clears every toast, Core's system toasts too.
- **L191-L191** [Javadoc] → `public static boolean coreDraws()`
  > @return true when Backport Core draws the toasts (1.4.5 or later)
- **L196-L199** [Javadoc] → `private static final class CoreDrawer`
  > Core 1.4.5's {@code presentation.client.SystemToasts}, reached by reflection so this mod still runs on Core 1.4.4,
  > which has no toast ids. Each of this stream's ids is one of Core's by name.
- **L235-L235** [Javadoc] → `static boolean call(String what, @Nullable Id id, @Nullable String title, @Nullable String message)`
  > @return true when Core took the call

### `SystemToastView`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/SystemToastView.java`

- **L8-L8** [Javadoc] → `public interface SystemToastView`
  > A shown system toast's text and size, from Backport Core's drawer or {@link SystemToast1205}.

### `ViossaPack`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/ViossaPack.java`

- **L30-L30** [Javadoc] → `public static final Language VIOSSA`
  > 1.20.6's pack.mcmeta entry.

### `WorldEntry`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/WorldEntry.java`

- **L28-L28** [Javadoc] → `private static final SimpleDateFormat DATE_FORMAT`
  > 1.12.2's world list date format, as its other entries show it.
- **L53-L53** [Javadoc] → `static WorldSummary corruptedSummary(String folder, final long lastPlayed)`
  > A corrupted folder's summary: its name, level.dat's time, nothing else known.
- **L74-L74** [Javadoc] → `void joinVanilla()`
  > 1.12.2's own opening: the version question, Forge's checks, the integrated server.

### `WorldListHandler`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/WorldListHandler.java`

- **L89-L89** [Javadoc] → `static WorldEntry entry(GuiListWorldSelection list, WorldSummary summary, boolean corrupted)`
  > A new entry for this folder: its icon texture is the old entry's, so that one is released first.
- **L160-L160** [Javadoc] → `static void buttons(GuiWorldSelection screen)`
  > Play Selected World / Edit / Re-Create for the selected entry (ids 1, 4 and 5 of GuiWorldSelection).

### `WorldOpening`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/presentation1205/client/WorldOpening.java`

- **L56-L56** [Javadoc] → `private static void reopen(WorldEntry entry)`
  > After a restore: the world as 1.12.2 now reads it, opened from the start.

### `BlockCalibratedSculkSensor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/BlockCalibratedSculkSensor.java`

- **L31-L31** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing side, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer)`
  > 1.20's {@code getStateForPlacement}: {@code context.getHorizontalDirection()}, where the player looks.
- **L39-L39** [Javadoc] → `public int getWeakPower(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side)`
  > No power out of the back: 1.20's {@code getSignal}, {@code direction != FACING}.
- **L46-L46** [Javadoc] → `public static int backSignal(World world, BlockPos pos, IBlockState state)`
  > The frequency the back's signal asks for, 0 for none: 1.20's {@code getBackSignal}.

### `BlockSculkSensor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/BlockSculkSensor.java`

- **L78-L78** [Javadoc] → `public int activeTicks()`
  > 1.20's {@code getActiveTicks}.
- **L109-L109** [Javadoc] → `public void onEntityWalk(World world, BlockPos pos, Entity entity)`
  > 1.20's {@code stepOn}. Also reached for sneaking players, whom 1.12.2's walking skips (see SensorContent).
- **L131-L131** [Javadoc] → `public void onBlockAdded(World world, BlockPos pos, IBlockState state)`
  > 1.20's {@code onPlace}: a sensor placed with power left over (a structure, a command) loses it.
- **L165-L165** [Javadoc] → `public void activate(@Nullable Entity source, World world, BlockPos pos, IBlockState state, int power, int frequency)`
  > 1.20's {@code activate}.
- **L182-L182** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > 1.20's sculk-to-redstone dust while active; 1.12.2's dust takes one color, so it is sculk's cyan.
- **L215-L215** [Javadoc] → `public int getStrongPower(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side)`
  > 1.20's {@code getDirectSignal}: the block below, through {@code Direction.UP}.
- **L243-L243** [Javadoc] → `public BlockRenderLayer getRenderLayer()`
  > Cutout, so the open parts of the tendrils' textures are see-through.
- **L302-L302** [Javadoc] → `public Item getItemDropped(IBlockState state, Random rand, int fortune)`
  > 1.20's loot table: only with Silk Touch.
- **L313-L313** [Javadoc] → `public int getExpDrop(IBlockState state, IBlockAccess world, BlockPos pos, int fortune)`
  > 1.20's {@code spawnAfterBreak}: 5 experience, none with Silk Touch (Forge asks only without it).

### `Resonance`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/Resonance.java`

- **L19-L19** [Javadoc] → `static final float[] PITCH`
  > 1.20's {@code RESONANCE_PITCH_BEND}: frequency 0-15 to a note block note, as a pitch.

### `SensorContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/SensorContent.java`

- **L52-L52** [Javadoc] → `public static BlockCalibratedSculkSensor calibrated`
  > Null when the stream is off.
- **L54-L54** [Javadoc] → `public static BlockSculkSensor sensor`
  > Our sculk sensor: null when Wild Update Backport registers its own (or the stream is off).
- **L80-L80** [Javadoc] → `public static void init()`
  > Every mod's blocks exist: the amethyst blocks that resonate.
- **L118-L118** [Javadoc] → `public static Item sensorItem()`
  > @return the sculk sensor item the recipe takes: Wild Update Backport's, or ours
- **L127-L127** [Javadoc] → `public static void registerRecipes(RegistryEvent.Register<IRecipe> event)`
  > Low priority: other mods' sensors and amethyst are registered by then.
- **L148-L148** [Javadoc] → `static Object amethystShard()`
  > Caves &amp; Cliffs Backport's shard (or this mod's copy) by name, else any mod's {@code gemAmethyst}.
- **L172-L172** [Javadoc] → `public static void playerTick(TickEvent.PlayerTickEvent event)`
  > 1.20's {@code stepOn} runs for sneaking players too; 1.12.2's {@code onEntityWalk} does not.
- **L188-L188** [Javadoc] → `public static void breakSpeed(PlayerEvent.BreakSpeed event)`
  > Hoes mine the sensors at their material's speed (1.20's {@code #mineable/hoe}), Efficiency included.

### `TileSculkSensor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sculk/TileSculkSensor.java`

- **L31-L31** [Javadoc] → `protected class User implements VibrationSystem.User`
  > 1.20's {@code SculkSensorBlockEntity.VibrationUser}.

### `SignData`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignData.java`

- **L38-L38** [Javadoc] → `public UUID editor`
  > The one player who may send this sign new text, until they do; null for nobody.
- **L98-L102** [Javadoc] → `void resolve(final net.minecraft.tileentity.TileEntitySign sign)`
  > Selectors, scores and other entity text on the back resolved as the sign loads, as the front's are
  > (1.12.2's {@code TileEntitySign.readFromNBT}; 1.20.6's {@code SignBlockEntity.loadLines} does both faces): the
  > same sender (the sign, permission level 2), on a server world only, as 1.20.6.
- **L149-L149** [Javadoc] → `public static volatile int resolvedLoads`
  > For the self-test: how many loads resolved a back face.
- **L152-L152** [Javadoc] → `static final class Provider implements ICapabilitySerializable<NBTTagCompound>`
  > Attached to each sign tile by {@link SignsContent#attach}.

### `SignEditing`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignEditing.java`

- **L28-L28** [Javadoc] → `public static final int MAX_LINE`
  > 1.20's {@code ServerboundSignUpdatePacket} reads lines of at most 384 characters.
- **L49-L49** [Javadoc] → `public static boolean otherPlayerEditing(TileEntitySign sign, EntityPlayer player)`
  > 1.20's {@code otherPlayerIsEditingSign}, with its tick's clearing of a gone or far editor done here.
- **L70-L70** [Javadoc] → `public static boolean update(EntityPlayerMP player, BlockPos pos, boolean front, String[] lines)`
  > @return true if the text was taken
- **L106-L106** [Javadoc] → `public static void changed(TileEntitySign sign)`
  > Saves and sends the sign to everyone watching it.
- **L113-L113** [Javadoc] → `public static boolean runCommands(final TileEntitySign sign, final EntityPlayer player, boolean front)`
  > @return true if a line of this face has a click command (each is run, as 1.20's {@code executeClickCommandsIfPresent})

### `SignInteraction`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignInteraction.java`

- **L27-L27** [Javadoc] → `enum Kind`
  > What an item does to a sign face (1.20's {@code SignApplicator}s).
- **L56-L56** [Javadoc] → `public static EnumActionResult use(TileEntitySign sign, EntityPlayer player, ItemStack held)`
  > The server's half: @return 1.20's result
- **L92-L92** [Javadoc] → `static Kind kind(ItemStack held, TileEntitySign sign, boolean front)`
  > @return what the held item does to this face, or null for nothing
- **L119-L119** [Javadoc] → `static boolean apply(Kind kind, ItemStack held, TileEntitySign sign, boolean front, EntityPlayer player)`
  > 1.20's {@code canApplyToSign} and {@code tryApplyToSign}: @return true if the sign changed

### `SignNetwork`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignNetwork.java`

- **L114-L114** [Javadoc] → `public static final class WaxOn implements IMessage`
  > Level event 3003's particles: wax-on particles on every face of the waxed block.

### `SignSides`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignSides.java`

- **L21-L21** [Javadoc] → `public static final String FRONT_COLOR_KEY`
  > Village & Pillage's front color tag (its {@code flora.SignColor}), in the tile's Forge data.
- **L24-L24** [Javadoc] → `private static final int[] TEXT_COLORS`
  > 1.20's {@code DyeColor.getTextColor()}, by 1.12.2 metadata (white first).
- **L32-L32** [Javadoc] → `public static final double EDIT_DISTANCE_SQ`
  > 1.20's {@code SignBlockEntity.playerIsTooFarAwayToEdit}: farther than 8 blocks from the sign's center.
- **L44-L44** [Javadoc] → `public static ITextComponent[] lines(TileEntitySign sign, boolean front)`
  > @return the four lines of one face; the front's are the tile's own array, the back's the data's
- **L63-L63** [Javadoc] → `public static boolean setColor(TileEntitySign sign, boolean front, EnumDyeColor color)`
  > @return true if the color changed
- **L90-L90** [Javadoc] → `public static boolean setGlowing(TileEntitySign sign, boolean front, boolean glowing)`
  > @return true if it changed
- **L109-L109** [Javadoc] → `public static boolean setWaxed(TileEntitySign sign, boolean waxed)`
  > 1.20's {@code setWaxed}: @return true if it changed
- **L119-L119** [Javadoc] → `public static boolean hasMessage(TileEntitySign sign, boolean front)`
  > 1.20's {@code SignText.hasMessage}: some line of the face has text.
- **L129-L132** [Javadoc] → `public static boolean editableText(TileEntitySign sign, boolean front)`
  > 1.20's {@code SignBlock.hasEditableText}: every line is plain text (1.20: literal contents), so a sign
  > made with translated or score text by commands is never opened for editing.
- **L142-L142** [Javadoc] → `public static boolean isFacingFront(TileEntitySign sign, EntityPlayer player)`
  > 1.20's {@code SignBlockEntity.isFacingFrontText}: the player is within 90 degrees of the front's facing.
- **L160-L160** [Javadoc] → `public static float yRotation(IBlockState state, TileEntitySign sign)`
  > The front face's yaw, 1.20's {@code getYRotationDegrees}: south 0, west 90, north 180, east 270.
- **L178-L178** [Javadoc] → `static boolean isCeilingHanging(Block block)`
  > A ceiling hanging sign of ours: rotation in metadata like a standing sign. Found by name, not class.
- **L184-L184** [Javadoc] → `public static boolean isHanging(Block block)`
  > @return true for a hanging sign of either kind (1.20's smaller text area and its own edit screen)
- **L190-L190** [Javadoc] → `public static int textColor(EnumDyeColor color)`
  > 1.20's text color of a dye, full strength.
- **L195-L195** [Javadoc] → `public static int darkColor(EnumDyeColor color, boolean glowing)`
  > 1.20's {@code SignRenderer.getDarkColor}: 40% of the text color; black glowing text: 0xF0EBCC.
- **L207-L207** [Javadoc] → `public static String colorName(EnumDyeColor color)`
  > 1.14+ names: 1.12.2's "silver" is "light_gray".

### `SignsContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/SignsContent.java`

- **L32-L32** [Javadoc] → `public static Item honeycomb`
  > Buzzy Bees' honeycomb, found in init; null without it. Tests may swap in a stand-in.
- **L35-L35** [Javadoc] → `public static Item glowInkSac`
  > Caves & Cliffs' glow ink sac, found in init; null without it.
- **L38-L41** [Javadoc] → `public static boolean modernDyes`
  > True when 1.14's plain dyes exist (Village & Pillage's {@code black_dye}): 1.12.2's ink sac, cocoa
  > beans, lapis and bone meal are then only themselves, as in 1.20, not also dyes.

### `OtherSignRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/OtherSignRenderer.java`

- **L25-L25** [Javadoc] → `public static final List<String> WRAPPED`
  > For the client self-test: the tile classes wrapped.

### `SignClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/SignClient.java`

- **L56-L56** [Javadoc] → `public static void open(final BlockPos pos, final boolean front)`
  > The server's packet 31: open the editor on that face of the sign there.
- **L87-L87** [Javadoc] → `public void onClientTick(net.minecraftforge.fml.common.gameevent.TickEvent.ClientTickEvent event)`
  > Other mods' sign renderers, once every mod has bound its own: {@link OtherSignRenderer}.

### `SignEditScreen`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/SignEditScreen.java`

- **L35-L35** [Javadoc] → `private ResourceLocation flat`
  > 26.2's flat texture for this sign, looked up once per screen ({@link #flatTexture}).
- **L90-L90** [Javadoc] → `private boolean valid()`
  > 1.20's {@code isValid}: the sign is still there and the player within 8 blocks of it.
- **L193-L193** [Javadoc] → `private void insert(String text)`
  > Replaces the selection; kept only if the line still fits ({@code font.width(s) <= maxWidth}).
- **L205-L205** [Javadoc] → `private void set(String s)`
  > The line, here and on the sign in the world (1.20 shows the change at once).
- **L265-L265** [Javadoc] → `private void renderText()`
  > 1.20's {@code AbstractSignEditScreen.renderSignText}.
- **L298-L298** [Javadoc] → `private static void highlight(int left, int top, int right, int bottom)`
  > The text selection, drawn as 1.12.2's text fields draw theirs (blue, OR_REVERSE).
- **L316-L323** [Javadoc] → `static ResourceLocation flatTexture(Block block)`
  > 26.2's flat sign texture for a standing or wall sign, {@code <namespace>:textures/gui/signs/<wood>.png} from the
  > sign block's name ({@code retrofuturetrailsandtales:cherry_wall_sign} gives cherry, Game Drops Backport's
  > {@code poplar_sign} poplar, 1.12.2's own sign {@code minecraft:} oak), when the newest installed version is 26.2
  > or later and a mod or resource pack has the file, else vanilla's {@code textures/gui/signs/<wood>.png} (the
  > newest backport's copy: Game Drops Backport supplies 26.3's twelve vanilla woods, oak among them); else null, and
  > the sign is drawn as 1.20's model.
- **L357-L357** [Javadoc] → `static ResourceLocation hangingTexture(Block block)`
  > {@code gui/hanging_signs/<wood>.png}, the wood from the block's name ({@code oak_hanging_sign}).

### `SignTextRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/SignTextRenderer.java`

- **L21-L21** [Javadoc] → `private static final double OUTLINE_DISTANCE_SQ`
  > 1.20's {@code SignRenderer.OUTLINE_RENDER_DISTANCE}: 16 blocks, squared.
- **L75-L75** [Javadoc] → `static boolean outlineVisible(BlockPos pos, int textColor)`
  > 1.20's {@code isOutlineVisible}.

### `StandardSignRenderer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/StandardSignRenderer.java`

- **L85-L85** [Javadoc] → `public static ResourceLocation texture(Block block)`
  > The board texture for a sign block (also the edit screen's).

### `WaxParticles`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sign/client/WaxParticles.java`

- **L23-L23** [Javadoc] → `public static volatile int spawned`
  > For the client self-test.
- **L31-L31** [Javadoc] → `public static void receive(final BlockPos pos)`
  > From the packet: on the client thread.
- **L62-L62** [Javadoc] → `static final class WaxOn extends Particle`
  > 1.20.6's {@code GlowParticle} as {@code WaxOnProvider} makes it.

### `ContainerSmithing`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/ContainerSmithing.java`

- **L59-L59** [Javadoc] → `public static boolean accepts(int slot, ItemStack stack)`
  > @return true if this stack goes in that input slot
- **L88-L88** [Javadoc] → `public boolean hasRecipeError()`
  > 1.20's {@code hasRecipeError}: all three inputs filled and no result.
- **L159-L159** [Javadoc] → `private boolean mergeInto(ItemStack stack, int first)`
  > 1.20's {@code moveItemStackTo(stack, slot, 3)}: that input slot and the ones after it that take the stack.
- **L182-L182** [Javadoc] → `private class ResultSlot extends Slot`
  > Taking the result uses up one of each input, with the smithing table's sound (1.20's level event 1044).

### `ItemSmithingTemplate`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/ItemSmithingTemplate.java`

- **L29-L29** [Javadoc] → `public String getTranslationKey(ItemStack stack)`
  > 1.20: every template's own name key gives "Smithing Template", the same for all.

### `ModdedArmorTrims`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/ModdedArmorTrims.java`

- **L12-L12** [Javadoc] → `public static void register()`
  > Hands the setting to Backport Core; an older Core without it keeps 1.20's behavior.

### `SmithingContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingContent.java`

- **L52-L52** [Javadoc] → `public static boolean registersTable()`
  > Our copy of the smithing table: only without Village &amp; Pillage (its owner) and Nether Update (which copies it).
- **L57-L57** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.
- **L70-L70** [Javadoc] → `public static void init()`
  > From the mod's init.
- **L80-L80** [Javadoc] → `public static void postInit()`
  > From the mod's post-init: every netherite mod's ingot gets the ore name the netherite material reads.
- **L162-L167** [Javadoc] → `static void registerMaterials()`
  > 1.20's {@code TrimMaterials}, in its order, with its colors: the item in the addition slot and the palette.
  > Iron, gold, diamond and netherite take their {@code _darker} palette on armor of their own kind. Copper and
  > amethyst are any mod's by ore name (Caves &amp; Cliffs' first, our copies without it); netherite is any netherite
  > mod's ingot, as Backport Core finds them.

### `SmithingLoot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingLoot.java`

- **L41-L41** [Javadoc] → `private static final Map<ResourceLocation, List<List<Drop>>> POOLS`
  > Loot table to the pools added to it; each pool is a list (one template, or ward and silence together).
- **L106-L106** [Javadoc] → `static int poolsFor(ResourceLocation table)`
  > @return the pools added to that table, for the self-test

### `SmithingTables`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/SmithingTables.java`

- **L32-L32** [Javadoc] → `public static boolean isTable(Block block)`
  > @return true if this block is a smithing table our container opens on

### `Templates`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/Templates.java`

- **L31-L31** [Javadoc] → `public final String pattern`
  > The pattern's name (and the trim pattern's id path); {@code netherite_upgrade} for the upgrade.
- **L33-L36** [Javadoc] → `public final Boolean exclusive`
  > In 1.20's {@code Smithing with Style} (the eight "exclusive" patterns); null for the netherite upgrade, which
  > is no trim.
- **L39-L39** [Javadoc] → `public final String duplicatesWith`
  > The block it duplicates with, {@code modid:name}.
- **L55-L55** [Javadoc] → `public String itemName()`
  > 1.20's item name: {@code coast_armor_trim_smithing_template}, {@code netherite_upgrade_smithing_template}.
- **L65-L65** [Javadoc] → `public static Templates of(ItemStack stack)`
  > @return the template this stack is, or null
- **L79-L79** [Javadoc] → `ItemStack duplicationBlock()`
  > The block a template duplicates with, as an item stack; empty when its owner is absent.

### `GuiSmithing`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/client/GuiSmithing.java`

- **L50-L50** [Javadoc] → `private final ArmorStandPreview stand`
  > 1.20's armor stand preview, shared with the recipe viewer's smithing page (Backport Core).
- **L113-L113** [Javadoc] → `private void hints(int mouseX, int mouseY)`
  > 1.20's {@code renderOnboardingTooltips}.
- **L135-L135** [Javadoc] → `private final class Cycling`
  > 1.20's {@code CyclingSlotBackground}: an empty slot's icons, one every 30 ticks, fading in over 4.

### `SmithingClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/client/SmithingClient.java`

- **L14-L14** [Javadoc] → `public final class SmithingClient`
  > The smithing stream's client parts: the 1.20 screen and its empty-slot icons in the item atlas.
- **L18-L18** [Javadoc] → `static final String[] ICONS`
  > 1.20's {@code item/empty_slot_*} icons that 1.12.2 lacks (its armor-slot icons it has).
- **L39-L39** [Javadoc] → `public static Object screen(ContainerSmithing container)`
  > For the GUI handler; returns {@code Object} so the common class names no client type.

### `AmethystCopies`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/AmethystCopies.java`

- **L34-L34** [Javadoc] → `public static BlockAmethystCluster[] stages`
  > Small, medium, large bud, cluster: the order budding amethyst grows them in.
- **L88-L88** [Javadoc] → `private static SoundType bud(String size, SoundType cluster)`
  > 1.18's bud sound types: their own break and place, the cluster's step, hit and fall.

### `AmethystEvents`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/AmethystEvents.java`

- **L15-L15** [Javadoc] → `public final class AmethystEvents`
  > Amethyst chimes: when a projectile hits amethyst, and when something walks on it.
- **L43-L43** [Javadoc] → `static void stepChime(World world, BlockPos pos, Entity entity)`
  > At most one chime a second for each walker; quieter at walking pace (current Java).

### `BlockAmethyst`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/BlockAmethyst.java`

- **L32-L36** [Javadoc] → `public static class Budding extends BlockAmethyst`
  > Budding amethyst: on each random tick, one in five, it picks a face at random and grows a small bud
  > there if the space is air or still water, or grows the bud already there one stage. It cannot be
  > obtained (it drops nothing, even with Silk Touch) and breaks when pushed by a piston.
- **L63-L63** [Javadoc] → `public static boolean canGrowInto(IBlockState state)`
  > Air or a still water source, which the bud keeps (waterlogged, with Fluidlogged API installed).
- **L85-L85** [Javadoc] → `public static class Tinted extends BlockBasic`
  > Tinted glass: glass that light does not pass; drops itself, unlike glass.
- **L121-L121** [Javadoc] → `static void chime(World world, BlockPos pos, float volumeScale)`
  > The chime, at 1.18's volume (0.5 + random) and pitch (0.5 + random * 1.2).

### `BlockAmethystCluster`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/BlockAmethystCluster.java`

- **L37-L37** [Javadoc] → `BlockAmethystCluster next`
  > The next stage a budding block grows this into; null for the cluster.
- **L44-L46** [Javadoc] → `public BlockAmethystCluster(SoundType sound, int height, int offset, int light, boolean cluster)`
  > @param height and offset as 1.18's: cluster 7/3, large 5/3, medium 4/3, small 3/4 (sixteenths)
- **L159-L159** [Javadoc] → `private static final ThreadLocal<ItemStack> TOOL`
  > Set by the harvest that is breaking this block, so drops can know the tool (1.12 does not pass it).

### `BlockBasic`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/BlockBasic.java`

- **L9-L9** [Javadoc] → `public class BlockBasic extends Block`
  > A plain full block with its material, map color, sound, hardness and blast resistance.
- **L12-L12** [Javadoc] → `public BlockBasic(Material material, MapColor color, SoundType sound, float hardness, float resistance)`
  > @param resistance blast resistance in current Java's units, as the wiki gives it
- **L20-L23** [Javadoc] → `public static <B extends Block> B resistance(B block, float javaResistance)`
  > Sets blast resistance in current Java's units. 1.12's {@code setResistance(r)} stores {@code 3r} and
  > explosions read a fifth of that, so it behaves as Java's {@code 0.6r} (stone: 10 here, 6 in Java).

### `CopperOreGenerator`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/CopperOreGenerator.java`

- **L35-L35** [Javadoc] → `public static int vein(World world, Random random, BlockPos at, int size)`
  > Places one vein centered near {@code at}; @return how many blocks it set

### `CopySounds`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/CopySounds.java`

- **L38-L38** [Javadoc] → `static SoundType type(String group)`
  > A block sound type from {@code <group>.break/.step/.place/.hit/.fall}.

### `GeodeGenerator`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/GeodeGenerator.java`

- **L31-L31** [Javadoc] → `private static final class SeedNoise`
  > The geode noise of the last world seed asked for (it depends on the seed alone).
- **L35-L35** [Javadoc] → `final double bound`
  > A bound on |noise * 0.05|, with a margin, for skipping blocks that cannot reach the outer layer.
- **L74-L74** [Javadoc] → `private static double fastInvSqrt(double x)`
  > Mth.fastInvSqrt(double).
- **L88-L88** [Javadoc] → `private static int between(Random random, int min, int max)`
  > UniformInt.of(min, max).sample(random).
- **L93-L97** [Javadoc] → `public static boolean place(World world, Random random, BlockPos corner, int minX, int minZ)`
  > Places a geode at a corner, writing only inside {@code [minX, minX+32) x [minZ, minZ+32)}.
  >
  > @return true if it was placed
- **L216-L216** [Javadoc] → `private static boolean invalidHere(IBlockState s)`
  > BlockTags.GEODE_INVALID_BLOCKS (the feature counts air with them).
- **L223-L223** [Javadoc] → `private static boolean cannotReplace(IBlockState s)`
  > BlockTags.FEATURES_CANNOT_REPLACE, and any tile entity.

### `DoubleNoise`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/noise/DoubleNoise.java`

- **L4-L4** [Javadoc] → `public final class DoubleNoise`
  > 1.18's NormalNoise: two octave stacks, the second sampled slightly scaled.
- **L13-L13** [Javadoc] → `public DoubleNoise(LegacyRandom random, int firstOctave, double... amplitudes)`
  > NormalNoise.create over a LegacyRandomSource (GeodeFeature).

### `ImprovedNoise`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/noise/ImprovedNoise.java`

- **L8-L8** [Javadoc] → `private final int[] p`
  > The permutation, doubled plus one, so {@code p[p[i] + j]} needs no wrap for j in 0..256.
- **L11-L11** [Javadoc] → `public ImprovedNoise(LegacyRandom random)`
  > The same from a LegacyRandomSource (GeodeFeature's noise).
- **L36-L36** [Javadoc] → `public double noise(double x, double y, double z)`
  > noise(x, y, z, 0, 0).
- **L50-L50** [Javadoc] → `public double noise(double x, double y, double z, double yScale, double yMax)`
  > The legacy form the blended terrain noise uses: y snapped to steps of yScale.
- **L71-L71** [Javadoc] → `private static final double[] GX`
  > SimplexNoise.GRADIENT as doubles: x, y, z per hash.

### `LegacyRandom`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/noise/LegacyRandom.java`

- **L54-L54** [Javadoc] → `public int between(int min, int max)`
  > Mth.randomBetweenInclusive.
- **L59-L59** [Javadoc] → `public float between(float min, float max)`
  > Mth.randomBetween (UniformFloat.sample).
- **L64-L64** [Javadoc] → `public void setLargeFeatureSeed(long worldSeed, int x, int z)`
  > WorldgenRandom.setLargeFeatureSeed.
- **L72-L72** [Javadoc] → `public long setDecorationSeed(long worldSeed, int x, int z)`
  > WorldgenRandom.setDecorationSeed: returns the seed set.
- **L82-L82** [Javadoc] → `public void setFeatureSeed(long decorationSeed, int index, int step)`
  > WorldgenRandom.setFeatureSeed.
- **L87-L87** [Javadoc] → `public void setLargeFeatureWithSalt(long worldSeed, int x, int z, int salt)`
  > WorldgenRandom.setLargeFeatureWithSalt.

### `OctaveNoise`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/smithing/copy/noise/OctaveNoise.java`

- **L4-L4** [Javadoc] → `public final class OctaveNoise`
  > 1.18's PerlinNoise: a stack of octaves.
- **L7-L7** [Javadoc] → `private static final double NO_WRAP`
  > Below this, wrap() is the identity (the floor it takes is 0), with a wide safety margin.
- **L10-L10** [Javadoc] → `private final ImprovedNoise[] levels`
  > By octave slot; null where the amplitude is zero.
- **L57-L60** [Javadoc] → `public static OctaveNoise create(LegacyRandom random, int firstOctave, double[] amplitudes)`
  > PerlinNoise.create over a LegacyRandomSource: its positional factory is seeded by one nextLong, each octave
  > by ("octave_" + octave).hashCode() ^ that seed.
- **L93-L93** [Javadoc] → `public ImprovedNoise octave(int fromTop)`
  > PerlinNoise.getOctaveNoise: octaves counted from the highest frequency down.

### `AnimationClock`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/AnimationClock.java`

- **L26-L26** [Javadoc] → `public long timeInMillis(float ageInTicks)`
  > @return milliseconds since the start at this (partial) tick

### `BlockPitcherCrop`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockPitcherCrop.java`

- **L127-L127** [Javadoc] → `protected void checkAndDropBlock(World world, BlockPos pos, IBlockState state)`
  > 1.20's {@code updateShape} turning a half that cannot survive into air - destroyed, with its drops.
- **L163-L163** [Javadoc] → `void grow(World world, IBlockState lower, BlockPos pos, int by)`
  > 1.20's {@code PitcherCropBlock.grow}, on the lower half.

### `BlockPitcherPlant`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockPitcherPlant.java`

- **L79-L79** [Javadoc] → `public void placeAt(World world, BlockPos pos, int flags)`
  > Places both halves, as 1.20's {@code DoublePlantBlock.placeAt}.

### `BlockSnifferEgg`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockSnifferEgg.java`

- **L33-L33** [Javadoc] → `static final int EVENT_BOOST_PARTICLES`
  > Block event: the moss sparkles (1.20's level event 3009), shown by every client nearby.
- **L100-L100** [Javadoc] → `public static boolean hatchBoost(IBlockAccess world, BlockPos pos)`
  > @return true if the block below speeds hatching (1.20's {@code sniffer_egg_hatch_boost}: moss)
- **L105-L105** [Javadoc] → `static int stageDelay(World world, BlockPos pos)`
  > @return the ticks to the next stage: a third of the hatch time, plus 0-299

### `BlockTorchflower`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockTorchflower.java`

- **L15-L15** [Javadoc] → `public static final int LIGHT`
  > The light a torchflower gives off with {@code sniffer.torchflowerLight} on: between a soul torch and a redstone torch.
- **L42-L42** [Javadoc] → `public static int light()`
  > @return {@link #LIGHT} with {@code sniffer.torchflowerLight} on, else 0
- **L53-L53** [Javadoc] → `public static final class Potted extends BlockPotted`
  > The potted torchflower: the same light as the flower.

### `BlockTorchflowerCrop`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/BlockTorchflowerCrop.java`

- **L82-L82** [Javadoc] → `IBlockState grown(IBlockState state)`
  > The state one age on: age 1, then the torchflower.

### `CropGrowth`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/CropGrowth.java`

- **L11-L11** [Javadoc] → `final class CropGrowth`
  > 1.20's {@code CropBlock} numbers that both sniffer crops share.
- **L17-L21** [Javadoc] → `static float speed(Block block, IBlockAccess world, BlockPos pos)`
  > 1.20's {@code CropBlock.getGrowthSpeed}: 1, plus 1 for the farmland under the crop (3 if moist) and a
  > quarter of that for each of the eight around it, halved when the same crop stands in rows on both
  > axes or on a diagonal.
- **L56-L56** [Javadoc] → `static int light(World world, BlockPos pos)`
  > 1.20's {@code getRawBrightness(pos, 0)}: the brighter of sky and block light at the crop itself.
- **L61-L61** [Javadoc] → `static boolean enoughLight(World world, BlockPos pos)`
  > 1.20's {@code CropBlock.canSurvive} light rule: light 8 or the open sky.

### `EntitySniffer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/EntitySniffer.java`

- **L54-L54** [Javadoc] → `public static final byte EVENT_DIGGING`
  > Entity event: digging started (1.20's 63), which starts the digging sound on clients.
- **L133-L133** [Javadoc] → `public int sniffCooldown()`
  > @return ticks left before this sniffer sniffs for a new spot (0 when it may)
- **L138-L138** [Javadoc] → `public int exploredCount()`
  > @return how many dug spots it remembers (up to 21, as 1.20)
- **L180-L180** [Javadoc] → `private void refreshSize()`
  > 1.20's digging dimensions: 0.4 lower while digging (1.12.2 then scales a baby by half).
- **L193-L193** [Javadoc] → `public EntitySniffer transitionTo(SnifferState state)`
  > 1.20's {@code transitionTo}: a new state, with its sound.
- **L230-L230** [Javadoc] → `private BlockPos onPos()`
  > 1.20's {@code getOnPos}: the block the sniffer stands on.
- **L237-L237** [Javadoc] → `private Vec3d headPosition()`
  > 1.20's head position: 2.25 blocks ahead of the sniffer, on its look direction.
- **L247-L247** [Javadoc] → `BlockPos calculateDigPosition()`
  > 1.20's {@code calculateDigPosition}: five tries 10 to 18 blocks out for a block it may dig.
- **L301-L301** [Javadoc] → `private void emitDiggingParticles()`
  > 1.20's {@code emitDiggingParticles}: dirt bits and hit sounds from 1.7 s to 6 s into the dig.
- **L412-L412** [Javadoc] → `void spawnEggFromBreeding(EntitySniffer partner)`
  > 1.20's {@code spawnChildFromBreeding}: a sniffer egg item where the sniffer stands.
- **L422-L422** [Javadoc] → `private void finalizeBreeding(EntitySniffer partner)`
  > 1.20's {@code finalizeSpawnChildFromBreeding} with no child entity.

### `Half`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/Half.java`

- **L6-L6** [Javadoc] → `public enum Half implements IStringSerializable`
  > 1.13's {@code DoubleBlockHalf}, with its state names.

### `SnifferAdvancements`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferAdvancements.java`

- **L32-L32** [Javadoc] → `public static final String SNIFFER_CRITERION`
  > 1.20's criterion names.
- **L65-L65** [Javadoc] → `public static void check(MinecraftServer server)`
  > Changes the loaded vanilla advancements if they are new; public for the self-test.
- **L107-L110** [Javadoc] → `private static boolean add(Advancement advancement, String name, ICriterionInstance instance, boolean anyOf) throws IllegalAccessException`
  > @param anyOf true to add it to the advancement's first requirement (any of), false as a requirement of its own
  > @return true if added (false if the advancement already had it)

### `SnifferBrain`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferBrain.java`

- **L45-L45** [Javadoc] → `int sniffCooldown`
  > Ticks left of the sniff cooldown; 0 when absent.
- **L47-L47** [Javadoc] → `final List<int[]> explored`
  > Most recent first: {dimension, x, y, z}.
- **L52-L52** [Javadoc] → `int temptationCooldown`
  > Ticks left before temptation can start again; 0 when absent.
- **L54-L54** [Javadoc] → `List<EntityLivingBase> visible`
  > The nearest living entities' visible ones, closest first; null until the first scan.
- **L148-L148** [Javadoc] → `private void sense()`
  > 1.20's sensors: nearest living entities, hurt by, and the sniffer's temptation (torchflower seeds).
- **L184-L184** [Javadoc] → `void resetSniffing()`
  > 1.20's {@code SnifferAi.resetSniffing}.
- **L217-L217** [Javadoc] → `void storeExplored(BlockPos pos)`
  > 1.20's {@code storeExploredPosition}: the newest first, keeping at most 20 older ones.
- **L251-L251** [Javadoc] → `Vec3d landPos(int xz, int y)`
  > 1.20's {@code LandRandomPos.getPos}: a random standing spot on land, as 1.12.2 finds one.
- **L257-L257** [Javadoc] → `private BlockPos lookForWater()`
  > 1.20's {@code AnimalPanic.lookForWater}: the nearest 2x2 of water within 5 across and 1 up or down.
- **L285-L285** [Javadoc] → `static final class WalkTarget`
  > 1.20's {@code WalkTarget}: a block or an entity, a speed multiplier and how close is close enough.
- **L313-L313** [Javadoc] → `abstract class Behavior`
  > 1.20's {@code Behavior}: a random run time between min and max, entry memories, start/tick/stop.
- **L325-L325** [Javadoc] → `boolean memoriesOk()`
  > The memory conditions of 1.20's entry map.
- **L375-L375** [Javadoc] → `abstract class OneShot extends Behavior`
  > 1.20's one-shot behaviors: run for the tick they start in.
- **L398-L398** [Javadoc] → `final class RunOne extends Behavior`
  > 1.20's {@code RunOne}: a shuffled weighted list; the first child that starts is the one that runs.
- **L458-L458** [Javadoc] → `final class Swim extends Behavior`
  > 1.20's {@code Swim(0.8)}: jump in water or lava, 80% of ticks.
- **L482-L482** [Javadoc] → `final class Panic extends Behavior`
  > 1.20's {@code AnimalPanic(2.0)}, which first resets the sniffing.
- **L535-L535** [Javadoc] → `final class MoveToTarget extends Behavior`
  > 1.20's {@code MoveToTargetSink}: follows the walk target's path; current Java's 500-700 ticks.
- **L599-L606** [Javadoc] → `boolean reached(WalkTarget target)`
  > 1.20: reached when the target block is within its close-enough distance (Manhattan) of the mob.
  >
  > <p>1.20 walks a mob's center to the middle of each path node, so its block is the node's. 1.12.2
  > walks it to {@code node + (int) (width + 1) / 2}, a whole block off for a sniffer 1.9 wide, so the mob's
  > block is taken back to the node it walked to; without this a target "close enough at 0" is never
  > reached and the sniffer walks to it for ever.
- **L617-L621** [Javadoc] → `private boolean endsHere(Path path)`
  > @return true if a path goes nowhere: it ends on the node the sniffer stands on. 1.12.2's pathfinder
  > then has brought it as close as it can, and a target it cannot get nearer to is let go, where
  > 1.20 would keep pathing to it; only the sniff target is kept, for Searching to time out as in 1.20.
- **L655-L655** [Javadoc] → `final class CountDownTemptation extends Behavior`
  > 1.20's {@code CountDownCooldownTicks} on the temptation cooldown.
- **L684-L684** [Javadoc] → `final class MakeLove extends Behavior`
  > 1.20's {@code AnimalMakeLove}, which first resets the sniffing; the "child" is an egg.
- **L756-L756** [Javadoc] → `final class FollowTemptation extends Behavior`
  > 1.20's {@code FollowTemptation}, 1.25 fast, close enough at 2.5 (snifflet) or 3.5 blocks.
- **L806-L806** [Javadoc] → `final class LookAtTarget extends Behavior`
  > 1.20's {@code LookAtTargetSink(45, 90)}.
- **L846-L846** [Javadoc] → `final class FeelingHappy extends Behavior`
  > 1.20's {@code SnifferAi.FeelingHappy(40, 100)}.
- **L874-L874** [Javadoc] → `final class WalkToLookTarget extends OneShot`
  > 1.20's {@code SetWalkTargetFromLookTarget.create(1.0, 3)}.
- **L888-L888** [Javadoc] → `final class LookAtPlayer extends OneShot`
  > 1.20's {@code SetEntityLookTarget.create(PLAYER, 6)}: the closest visible player within 6 blocks.
- **L905-L905** [Javadoc] → `final class RandomStroll extends OneShot`
  > 1.20's {@code RandomStroll.stroll(1.0)}: a land spot within 10 across and 7 up or down.
- **L920-L920** [Javadoc] → `final class DoNothing extends Behavior`
  > 1.20's {@code DoNothing(5, 20)}.
- **L932-L932** [Javadoc] → `final class Scenting extends Behavior`
  > 1.20's {@code SnifferAi.Scenting(40, 80)}: lifts its nose and sniffs the air.
- **L965-L965** [Javadoc] → `final class Sniffing extends Behavior`
  > 1.20's {@code SnifferAi.Sniffing(40, 80)}: a long sniff that, run to the end, picks a spot to dig.
- **L1008-L1008** [Javadoc] → `final class Searching extends Behavior`
  > 1.20's {@code SnifferAi.Searching}: walks to the spot with its nose down, for up to 600 ticks.
- **L1053-L1053** [Javadoc] → `final class Digging extends Behavior`
  > 1.20's {@code SnifferAi.Digging(160, 180)}.
- **L1090-L1090** [Javadoc] → `final class FinishedDigging extends Behavior`
  > 1.20's {@code SnifferAi.FinishedDigging(40)}: stands up, remembers the spot, is happy.

### `SnifferContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferContent.java`

- **L46-L46** [Javadoc] → `private static final Set<String> FAMILY_DIGGABLE`
  > Blocks of the family that 1.20's {@code sniffer_diggable_block} tag lists, by registry path.
- **L49-L49** [Javadoc] → `private static final String HATCH_BOOST`
  > 1.20's {@code sniffer_egg_hatch_boost}: the moss block.
- **L51-L51** [Javadoc] → `private static final Set<String> FAMILY`
  > Mods whose blocks of those names count: the owners and any family copies.
- **L74-L74** [Javadoc] → `public static BlockTorchflower torchflower`
  > Null when the stream is off.
- **L104-L104** [Javadoc] → `public static void setSide(SnifferSide clientSide)`
  > Called by the client's setup to put its side in place.
- **L109-L109** [Javadoc] → `public static void preInit()`
  > Pre-init: tell Backport Core which blocks this mod ships first, and register the digging loot.
- **L118-L118** [Javadoc] → `public static void init()`
  > Init: the family hooks that need every block and item registered.
- **L175-L180** [Javadoc] → `private static void suspiciousStew()`
  > 1.20's torchflower in suspicious stew: Night Vision for 5 seconds ({@code Blocks.TORCHFLOWER}'s
  > {@code FlowerBlock(MobEffects.NIGHT_VISION, 5.0F)}), crafted or from a brown mooshroom fed one. Suspicious stew is
  > Village &amp; Pillage's (1.14), so without it there is none (Rule 1: an interaction with another mod's content);
  > with a Village &amp; Pillage too old for {@code StewEffects.add}, the torchflower is not in its stew.
- **L197-L197** [Javadoc] → `public static boolean torchflowerStew`
  > For the self-test: Village &amp; Pillage took the torchflower.
- **L235-L235** [Javadoc] → `public static boolean isDiggable(IBlockState state)`
  > 1.20's {@code sniffer_diggable_block}: dirt, coarse dirt, podzol, grass, and the family's blocks of the tag.
- **L245-L245** [Javadoc] → `public static boolean isHatchBoost(IBlockState state)`
  > 1.20's {@code sniffer_egg_hatch_boost}: the moss block (Caves & Cliffs').
- **L264-L264** [Javadoc] → `private static void beeFlowers()`
  > Buzzy Bees' {@code BeeFlowers}: torchflowers and pitcher plants are flowers, as 1.20's flower tags list them.
- **L282-L287** [Javadoc] → `private static void beeGrowsTorchflowers()`
  > 1.20.6's {@code BeeGrowCropGoal}: a bee grows a {@code CropBlock} below it one stage, and the torchflower
  > crop's last stage is the torchflower ({@code TorchflowerCropBlock.getStateForAge(2)}). The pitcher crop is no
  > {@code CropBlock} (a double plant), so 1.20.6's bees leave it alone, and so do these. Needs Buzzy Bees' grower
  > hook ({@code BeeFlowers.addGrower}); an older Buzzy Bees leaves the crop to grow on its own.
- **L302-L302** [Javadoc] → `public static boolean beesGrowCrops`
  > For the self-test: Buzzy Bees took the torchflower crop's grower.
- **L305-L305** [Javadoc] → `static void grantLittleSniffs(net.minecraft.entity.player.EntityPlayerMP player)`
  > Little Sniffs: a player fed a snifflet.

### `SnifferHead`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferHead.java`

- **L11-L11** [Javadoc] → `public static final float MAX_HEAD_YAW`
  > 1.20's {@code Sniffer.getMaxHeadYRot}.
- **L17-L17** [Javadoc] → `static float within(float from, float to, float max)`
  > {@code Mth.rotateIfNecessary}: {@code to} kept within {@code max} degrees of {@code from}.
- **L29-L29** [Javadoc] → `static final class Look extends EntityLookHelper`
  > The look helper, with 1.20's limit while the sniffer has a path.
- **L47-L47** [Javadoc] → `static final class Body extends EntityBodyHelper`
  > 1.12.2's {@code EntityBodyHelper} (1.20's {@code BodyRotationControl}) with 50 in place of 75.

### `SnifferSide`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferSide.java`

- **L8-L8** [Javadoc] → `public void diggingSound(EntitySniffer sniffer)`
  > 1.20's {@code SnifferSoundInstance}: the digging sound, following the sniffer while it digs or searches.
- **L12-L12** [Javadoc] → `public void eggBoostParticles(World world, BlockPos pos)`
  > 1.20's level event 3009: sparkles on every face of an egg on moss.

### `SnifferState`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/SnifferState.java`

- **L3-L3** [Javadoc] → `public enum SnifferState`
  > 1.20's {@code Sniffer.State}, in its order (the ordinal is what the client is sent).

### `VillagerSeeds`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/VillagerSeeds.java`

- **L22-L22** [Javadoc] → `public static Boolean forceFarmers`
  > For the self-test: pretend Village &amp; Pillage is there (null: ask the loader).
- **L28-L28** [Javadoc] → `public static boolean enabled()`
  > @return true while villagers take and plant the sniffer's seeds
- **L46-L46** [Javadoc] → `public static boolean canPickUp(EntityVillager villager, Item item)`
  > P21: {@code EntityVillager.updateEquipmentIfNeeded}'s {@code canVillagerPickupItem(item)}.
- **L51-L51** [Javadoc] → `public static boolean hasSeeds(boolean vanilla, EntityVillager villager)`
  > P21: what {@code EntityVillager.isFarmItemInInventory} returns.

### `AnimatedPart`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/AnimatedPart.java`

- **L26-L26** [Javadoc] → `public AnimatedPart pose(float x, float y, float z)`
  > Sets the part's pivot and remembers it as the pose to reset to.
- **L35-L35** [Javadoc] → `public void reset()`
  > 1.20's {@code resetPose}.

### `KeyframeAnimation`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/KeyframeAnimation.java`

- **L14-L14** [Javadoc] → `public interface Interpolation`
  > How a keyframe is reached from the one before.
- **L37-L37** [Javadoc] → `static float catmullrom(float t, float p0, float p1, float p2, float p3)`
  > 1.20's {@code Mth.catmullrom}.
- **L43-L43** [Javadoc] → `public static final class Key`
  > A keyframe: a time in seconds and a target, reached by its interpolation.
- **L101-L101** [Javadoc] → `public static float[] pos(float x, float y, float z)`
  > 1.20's {@code posVec}: model y points down, so y is negated.
- **L106-L106** [Javadoc] → `public static float[] deg(float x, float y, float z)`
  > 1.20's {@code degreeVec}, in radians.
- **L112-L112** [Javadoc] → `public static float[] scale(float x, float y, float z)`
  > 1.20's {@code scaleVec}: stored as the change from 1.
- **L117-L117** [Javadoc] → `public void apply(Map<String, AnimatedPart> parts, long millis, float scale)`
  > 1.20's {@code KeyframeAnimations.animate}: adds this animation at a time to the parts' poses.
- **L157-L157** [Javadoc] → `private static int firstAtOrAfter(Key[] keys, float seconds)`
  > 1.20's {@code Mth.binarySearch} for the first keyframe whose time is at or after the given seconds.

### `ModelSniffer`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/ModelSniffer.java`

- **L24-L24** [Javadoc] → `private final boolean snifflet`
  > 26.1's snifflet model: no baby scale or baby head.
- **L90-L90** [Javadoc] → `private static void box(AnimatedPart part, int u, int v, float x, float y, float z, int w, int h, int d, float grow)`
  > 1.20's {@code texOffs(u, v).addBox(x, y, z, w, h, d, new CubeDeformation(grow))}.

### `SnifferClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/sniffer/client/SnifferClient.java`

- **L47-L50** [Javadoc] → `public void eggBoostParticles(World world, BlockPos pos)`
  > 1.20's level event 3009 ({@code ParticleUtils.spawnParticlesOnBlockFaces} with the egg-crack particle,
  > 3 to 6 on each face): the happy-villager particle with 1.20's {@code glint} sprite, white.
- **L75-L75** [Javadoc] → `static final class EggCrack extends ParticleSuspendedTown`
  > 1.20's {@code SuspendedTownParticle.EggCrackProvider}: white, the glint sprite.
- **L89-L93** [Javadoc] → `static final class Render extends RenderLiving<EntitySniffer>`
  > 1.20's {@code SnifferRenderer}: shadow 1.1, one texture. While Core's {@code VanillaRevisions.babyModels()}
  > (26.1 installed, as with Game Drops Backport), a snifflet is 26.3's: the {@code sniffer_baby} model and
  > {@code snifflet.png}.
- **L103-L103** [Javadoc] → `static boolean modernBaby(EntitySniffer entity)`
  > @return true when this one is drawn as 26.1's baby
- **L120-L123** [Javadoc] → `static final class DiggingSound extends MovingSound`
  > 1.20's {@code SnifferSoundInstance}: the digging sound, linear falloff, played once at the sniffer and
  > following it, stopped when it is gone, attacking, or neither digging nor searching.

### `Archaeology`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/Archaeology.java`

- **L38-L38** [Javadoc] → `public static final class Info`
  > A processed block: where it goes, today's name and properties, its data.
- **L64-L64** [Javadoc] → `public interface Step`
  > One processor of a list.
- **L66-L66** [Javadoc] → `Info process(Info original, Info current)`
  > {@code processBlock}; null drops the block.
- **L70-L70** [Javadoc] → `default List<Info> finish(long worldSeed, BlockPos position, List<Info> originals, List<Info> processed)`
  > {@code finalizeProcessing}.
- **L78-L78** [Javadoc] → `interface Test`
  > A rule's input test.
- **L98-L98** [Javadoc] → `public static final class RuleStep implements Step`
  > {@code RuleProcessor}: one random per block from its position; the first rule that matches.
- **L126-L126** [Javadoc] → `public static final class CappedStep implements Step`
  > {@code CappedProcessor}: at most {@code limit} of the list changed by the delegate, in a shuffled order.
- **L174-L174** [Javadoc] → `public static Step ignore(String... names)`
  > {@code BlockIgnoreProcessor}.
- **L183-L183** [Javadoc] → `public static Step blockToLoot(String block, String output, String lootTable)`
  > A rule step of one block-match rule: {@code block} becomes {@code output} with a loot table (1.20's ocean ruins).
- **L196-L200** [Javadoc] → `public static synchronized List<Step> list(ResourceLocation id)`
  > A processor list file, {@code assets/<this mod>/worldgen/processor_list/<path>.json} for {@code minecraft:<path>},
  > as steps. Processors with no list step and no effect on what {@code capped} sees are kept as they are (rules);
  > anything else unknown is skipped with a warning.
- **L221-L221** [Javadoc] → `public static boolean hasListStep(ResourceLocation id)`
  > @return true if the list has a {@code capped} processor, the only one Backport Core leaves to us
- **L326-L326** [Javadoc] → `static Set<String> tag(String id)`
  > A block tag, from {@code assets/<this mod>/tags/blocks/<path>.json} (vanilla's file, copied).
- **L360-L367** [Javadoc] → `public static List<Info> process(VanillaTemplate template, BlockPos position, TemplatePlacement placement, long worldSeed, List<Step> before, List<Step> steps)`
  > {@code StructureTemplate.processBlockInfos} for one placed file.
  >
  > @param before the steps a pool element or piece puts ahead of the list (structure block ignore, jigsaw
  >               replacement, integrity); applied in order
  > @param steps  the processor list
  > @return the processed blocks, in the file's order
- **L404-L404** [Javadoc] → `public static List<Info> suspicious(List<Info> processed)`
  > The suspicious blocks among the processed ones.
- **L415-L415** [Javadoc] → `public static final Step STRUCTURE_BLOCK`
  > {@code SinglePoolElement}'s own processors ahead of its list: structure blocks left out, jigsaws to their final state.
- **L448-L448** [Javadoc] → `static synchronized Block block(boolean gravel)`
  > Trails &amp; Tales' blocks, by name; null while archaeology is off.
- **L465-L465** [Javadoc] → `public static ResourceLocation table(String vanilla)`
  > 1.20's archaeology tables, as this mod names them.
- **L472-L477** [Javadoc] → `public static boolean set(World world, BlockPos pos, boolean gravel, ResourceLocation table, long seed)`
  > Sets one suspicious block, as 1.20's template sets it: the block (flags 2, no neighbor updates) and its
  > {@code LootTable} and {@code LootTableSeed}.
  >
  > @return true if it was set
- **L489-L494** [Javadoc] → `static void unschedule(World world, BlockPos pos)`
  > 1.20's world generation places blocks without {@code onPlace}, so a suspicious block it puts over air gets no
  > tick and stays until a neighbor changes. 1.12.2's {@code onBlockAdded} schedules the block's fall check; this
  > takes that one tick back out. {@code getPendingBlockUpdates} hands over the whole column's ticks, so every other
  > one is put back as it was.
- **L514-L523** [Javadoc] → `public static void unscheduleFalling(World world, @Nullable StructureBoundingBox box)`
  > 1.20's world generation schedules no tick for the blocks a structure places, so its sand and gravel over air or
  > water stay put until the world runs and a neighbor changes. 1.12.2's {@code onBlockAdded} schedules the fall of
  > every falling block a structure sets outside the generator's own decoration (Backport Core's scattered driver and
  > this mod's generators run as world generators), and a plain gravel block that falls takes the suspicious one beside
  > it along. This takes back the pending ticks of the falling blocks inside {@code box} (both corners included); every
  > other tick of those columns is put back as it was.
  >
  > @param box a piece's box clipped to the populate step's box
- **L545-L545** [Javadoc] → `public static StructureBoundingBox clip(StructureBoundingBox a, StructureBoundingBox b)`
  > @return the part of {@code a} inside {@code b}, or null when they do not meet
- **L569-L573** [Javadoc] → `public static int place(World world, List<Info> processed, StructureBoundingBox clip)`
  > Puts the suspicious blocks of a processed file that fall inside {@code clip} into the world.
  >
  > @return how many were set

### `DesertPyramids`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/DesertPyramids.java`

- **L44-L44** [Javadoc] → `public static List<StructureComponent> pyramidsIn(WorldServer world, StructureBoundingBox box)`
  > Every desert pyramid start of the world's generator whose box meets {@code box}.
- **L77-L77** [Javadoc] → `public static synchronized List<MapGenStructure> templeGenerators(WorldServer world)`
  > The scattered-feature (temple) generators a chunk generator holds, found by type through its fields.
- **L178-L178** [Javadoc] → `void place(@Nullable World world, IBlockState state, int x, int y, int z, StructureBoundingBox box)`
  > {@code StructurePiece.placeBlock}.
- **L193-L193** [Javadoc] → `void box(@Nullable World world, StructureBoundingBox box, int x0, int y0, int z0, int x1, int y1, int z1, IBlockState state, boolean excludeAir)`
  > {@code StructurePiece.generateBox} with one state.
- **L207-L207** [Javadoc] → `boolean isAir(@Nullable World world, int x, int y, int z, StructureBoundingBox box)`
  > {@code getBlock(...).isAir()}: outside the box is air.
- **L223-L223** [Javadoc] → `static final int CX`
  > 1.20's cellar origin in the piece: {@code new BlockPos(16, -4, 13)}.
- **L228-L228** [Javadoc] → `public static void apply(World world, StructureComponent pyramid, BoundingBoxes start, StructureBoundingBox box, Random random)`
  > What 1.20 adds to one pyramid inside {@code box}: the cellar, then the suspicious sand.
- **L242-L242** [Javadoc] → `public static final class BoundingBoxes`
  > The start's box middle ({@code calculateBoundingBox().getCenter()}).
- **L274-L274** [Javadoc] → `private static BlockPos addCellarRoom(@Nullable World world, long seed, Frame f, StructureBoundingBox box, Random random, List<BlockPos> spots)`
  > @return the collapsed roof's random spot
- **L347-L347** [Javadoc] → `static final Comparator<BlockPos> VEC3I`
  > {@code Vec3i.compareTo}: by y, then z, then x.
- **L351-L351** [Javadoc] → `static void afterPlace(World world, BlockPos center, StructureBoundingBox box, List<BlockPos> spots, BlockPos roof)`
  > {@code DesertPyramidStructure.afterPlace}.
- **L372-L375** [Javadoc] → `public static List<BlockPos> suspiciousSpots(long seed, StructureComponent pyramid, StructureBoundingBox start)`
  > Every position 1.20 makes suspicious in a pyramid, whatever chunk it is in: the collapsed roof's spot, then the
  > 5-7 cellar spots picked. For tests and tools; builds nothing.
- **L386-L386** [Javadoc] → `public static List<BlockPos> picks(long seed, BlockPos center, List<BlockPos> spots)`
  > The picks alone, for tests: the shuffled spots, the first {@code n} suspicious.

### `DesertWells`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/DesertWells.java`

- **L30-L30** [Javadoc] → `public static void decorate(DecorateBiomeEvent.Decorate event)`
  > 1.12.2's {@code BiomeDesert.decorate} well step, with 1.20's well.
- **L48-L48** [Javadoc] → `public static boolean place(World world, BlockPos origin)`
  > {@code DesertWellFeature.place}.

### `FallbackLoot`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/FallbackLoot.java`

- **L19-L19** [Javadoc] → `public static final class Entry`
  > One fallback: an item of ours, the owner whose structure is its real source, the table it joins, its weight.
- **L52-L52** [Javadoc] → `public static synchronized void add(String item, String owner, ResourceLocation table, int weight)`
  > Adds a fallback, before tables load (pre-init or init).
- **L61-L61** [Javadoc] → `static void onLoad(LootTableLoadEvent event)`
  > Adds the fallbacks of absent owners to the table that is loading.

### `JukeboxHooks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/JukeboxHooks.java`

- **L8-L8** [Javadoc] → `public static final int RELIC_SIGNAL`
  > 1.20's {@code RecordItem} analog output for Relic.
- **L14-L17** [Javadoc] → `public static int signal(int vanilla)`
  > @return 14 for the value 1.12.2 counts for Relic ({@code id(relic) + 1 - id(record_13)}), every other value as
  > it is (vanilla's discs, an empty jukebox's 0, another mod's own answer)

### `OceanRuins`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/OceanRuins.java`

- **L35-L35** [Javadoc] → `private static final Map<StructureComponent, List<Archaeology.Info>> KNOWN`
  > Worked-out suspicious blocks per piece (a piece is the same object for as long as its start is kept).
- **L38-L38** [Javadoc] → `static void populate(World world, StructureBoundingBox box)`
  > Adds the archaeology to every ocean ruin piece inside the populate step's box.
- **L83-L83** [Javadoc] → `public static List<Archaeology.Info> work(long worldSeed, NBTTagCompound tag)`
  > One ruin piece as it saves itself ({@code TemplatePiece}'s keys and Update Aquatic's {@code BiomeType}).

### `StructuresContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/StructuresContent.java`

- **L44-L44** [Javadoc] → `static final class ItemRelic extends ItemRecord`
  > 1.20's music disc Relic by Aaron Cherof: 1.12.2's record item, named "Music Disc" as every disc.
- **L59-L59** [Javadoc] → `public static void onLootTableLoad(net.minecraftforge.event.LootTableLoadEvent event)`
  > Decided 3's fallback loot for the items whose structure's owner is absent ({@link FallbackLoot}).
- **L74-L77** [Javadoc] → `static final String[][] FALLBACKS`
  > Blocks of the trail ruins' files that no family mod installed may provide: Wild Update's mud and mud bricks,
  > Village &amp; Pillage's 1.14 workstations, campfire and brick wall. The owner's block is always used when present.
- **L102-L102** [Javadoc] → `public static boolean generates()`
  > @return true when new chunks get this stream's structures (it needs archaeology's blocks)
- **L107-L107** [Javadoc] → `public static void preInit()`
  > Pre-init: this jar holds 1.20.1's files under their minecraft: names.
- **L120-L120** [Javadoc] → `public static void init()`
  > From init.
- **L143-L143** [Javadoc] → `static StructureBoundingBox populateBox(World world, int chunkX, int chunkZ)`
  > The populate step's box: 1.12.2's MapGenStructure box, the world's full height.
- **L150-L150** [Javadoc] → `static final class Generator implements IWorldGenerator`
  > Pyramids and ocean ruins, once their builders have placed this chunk's part.

### `TrailLayout`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/TrailLayout.java`

- **L21-L21** [Javadoc] → `public static final class Stub`
  > {@code Structure.GenerationStub}: where the biome is checked, and the start piece.
- **L23-L23** [Javadoc] → `public final BlockPos position`
  > The start piece's middle at the start's height.
- **L33-L39** [Javadoc] → `public static Stub stub(int chunkX, int chunkZ, Random random, IntBinaryOperator surface)`
  > {@code JigsawPlacement.addPieces} up to the stub. Draws from {@code random} as 1.20.1 does.
  >
  > @param random  {@code StructureRandoms.start(seed, chunkX, chunkZ)}
  > @param surface {@code getFirstFreeHeight(x, z, WORLD_SURFACE_WG)}
  > @return null where 1.20.1 has no start (an empty start element, a missing pool)
- **L65-L69** [Javadoc] → `public static List<TrailRuinsPiece> assemble(Stub stub, Random random, IntBinaryOperator surface)`
  > The children of a stub made from {@code random} (continue with the same random): Backport Core's
  > {@link ModernJigsaw} with 1.20.1's rules (no priorities, no aliases, no expansion hack: trail ruins have
  > {@code use_expansion_hack: false}), the ground asked for terrain-matching pieces.

### `TrailRuins`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/TrailRuins.java`

- **L25-L25** [Javadoc] → `public final Set<String> biomes`
  > {@code #has_structure/trail_ruins}: today's biome ids.

### `TrailRuinsPiece`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/TrailRuinsPiece.java`

- **L29-L29** [Javadoc] → `private int[] junctions`
  > {@code JigsawJunction}s: source x, source ground y, source z, three ints each, in the order added.
- **L31-L31** [Javadoc] → `private transient List<Archaeology.Info> suspicious`
  > The suspicious blocks this piece's file gets, worked out once (the same for every chunk).
- **L35-L35** [Javadoc] → `public TrailRuinsPiece()`
  > For loading.
- **L43-L43** [Javadoc] → `public void addJunction(int x, int groundY, int z)`
  > {@code PoolElementStructurePiece.addJunction}.
- **L88-L88** [Javadoc] → `public ResourceLocation template()`
  > @return the template's name as the pool gives it, or null
- **L94-L94** [Javadoc] → `public ResourceLocation processorList()`
  > @return the element's processor list id, or null for none (or one written out in the pool)
- **L114-L117** [Javadoc] → `public synchronized List<Archaeology.Info> suspicious(long worldSeed)`
  > The suspicious blocks 1.20.1 gives this piece in a world of this seed: its file through the element's processors
  > ({@code SinglePoolElement.getSettings}: structure blocks left out, jigsaws to their final state, then the list).
- **L133-L133** [Javadoc] → `public List<Archaeology.Info> processed(long worldSeed)`
  > Every block 1.20.1 places for this piece, processed, in its file's order (for tests and tools).

### `TrailRuinsStructure`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/TrailRuinsStructure.java`

- **L38-L38** [Javadoc] → `static IntBinaryOperator surface(World world)`
  > {@code getFirstFreeHeight(x, z, WORLD_SURFACE_WG)} of the world's terrain, without loading chunks.
- **L48-L48** [Javadoc] → `public static TrailLayout.Stub stub(World world, int chunkX, int chunkZ)`
  > 1.20.1's stub for this chunk, from a fresh start random, or null.
- **L55-L55** [Javadoc] → `public static List<TrailRuinsPiece> layout(World world, int chunkX, int chunkZ)`
  > The pieces of the trail ruins starting in this chunk (whatever the biome). Loads nothing.
- **L72-L72** [Javadoc] → `public static boolean validBiome(World world, BlockPos pos)`
  > {@code Structure.isValidBiome}: the stub's biome (its noise biome where the terrain has them) is in the tag.
- **L86-L86** [Javadoc] → `private boolean building`
  > True while this places starts (iterating its start map), during which a new chunk must not add to the map.
- **L99-L99** [Javadoc] → `private static final int REACH_CHUNKS`
  > How far, in chunks, a start's pieces and the terrain's 12-block reach around them go from its start chunk.
- **L102-L105** [Javadoc] → `public void startsNear(World world, int cx, int cz, Consumer<StructureStart> out)`
  > Backport Core's terrain adaptation planner: every start whose box, grown by 12 blocks, reaches chunk (cx, cz),
  > laid out (and kept) as the populate step will lay it out. Loads no chunks.
- **L150-L150** [Javadoc] → `public Start()`
  > For loading.
- **L168-L168** [Javadoc] → `public List<StructureComponent> pieces()`
  > @return the pieces, start piece first
- **L180-L180** [Javadoc] → `static String noiseBiome(World world, int qx, int qy, int qz)`
  > @return the 1.18 terrain's noise biome at a quart ("minecraft:..."), or null in a world without it

### `VanillaRandom`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/VanillaRandom.java`

- **L14-L14** [Javadoc] → `public static long seed(int x, int y, int z)`
  > {@code Mth.getSeed(x, y, z)}.
- **L25-L25** [Javadoc] → `public static Random at(BlockPos pos)`
  > {@code RandomSource.create(Mth.getSeed(pos))}: a rule processor's random.
- **L30-L30** [Javadoc] → `public static Random positional(long worldSeed, BlockPos pos)`
  > {@code RandomSource.create(worldSeed).forkPositional().at(pos)}.
- **L36-L36** [Javadoc] → `public static <T> void shuffle(List<T> list, Random random)`
  > {@code Util.shuffle} (and {@code Util.toShuffledList}): n - 1 draws, the same as {@link Collections#shuffle}.
- **L41-L41** [Javadoc] → `public static long asLong(BlockPos pos)`
  > 1.20's {@code BlockPos.asLong}: x in the top 26 bits, then z (26), then y (12); 1.12.2's toLong orders them x, y, z.
- **L46-L46** [Javadoc] → `public static int between(Random random, int min, int max)`
  > {@code RandomSource.nextIntBetweenInclusive}.

### `VanillaTemplate`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/structure/VanillaTemplate.java`

- **L26-L26** [Javadoc] → `public static final class Block`
  > One block of the file: its position in the file, today's name and properties, and its data, if any.
- **L45-L45** [Javadoc] → `public final List<Block> blocks`
  > Palette 0's blocks in 1.20's order (the archaeology structures' files have one palette).
- **L53-L57** [Javadoc] → `public static synchronized VanillaTemplate load(ResourceLocation id)`
  > @param id the file's id as {@code ModernTemplate.load} takes it ({@code assets/<ns>/structures/<path>.nbt}, or
  >           {@code structure/})
  > @return the template; an empty one, logged, if the file is missing
- **L142-L142** [Javadoc] → `private static final Set<String> NOT_FULL`
  > Blocks whose collision shape is not a full cube (or that have a dynamic shape), by today's name.
- **L161-L161** [Javadoc] → `private static final String[] NOT_FULL_SUFFIXES`
  > Name endings of block families whose collision is never (or not always) a full cube.
- **L167-L167** [Javadoc] → `public static boolean full(String name, Map<String, String> props)`
  > 1.20's {@code !state.getBlock().hasDynamicShape() && state.isCollisionShapeFullBlock(...)}.

### `ItemWolfArmor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/ItemWolfArmor.java`

- **L11-L11** [Javadoc] → `public static final int DEFENSE`
  > 1.20.5's {@code ArmorMaterials.ARMADILLO} defense for the body.
- **L48-L48** [Javadoc] → `public static int getColor(ItemStack stack)`
  > @return the dyed RGB, or -1 when undyed

### `RecipeWolfArmorDye`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/RecipeWolfArmorDye.java`

- **L17-L17** [Javadoc] → `private static final int[] DIFFUSE`
  > 1.20.6's {@code DyeColor} texture colors, by 1.12.2 dye metadata order (white 0 ... black 15).
- **L58-L58** [Javadoc] → `public static ItemStack applyDyes(ItemStack stack, List<EnumDyeColor> dyes)`
  > 1.20.5's {@code DyedItemColor.applyDyes}.

### `WolfArmor`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfArmor.java`

- **L23-L23** [Javadoc] → `public static final UUID BODY_MODIFIER`
  > 1.20.5's {@code ArmorItem} modifier UUID for the body slot.
- **L26-L30** [Javadoc] → `static final Set<String> BYPASSES_WOLF_ARMOR`
  > 1.20.5's {@code #bypasses_wolf_armor} damage types, by 1.12.2 (and family) damage type names: everything that
  > bypasses invulnerability (the void, {@code /kill}), cramming, drowning, drying out, freezing, suffocation,
  > magic, standing outside the border, starving, thorns and wither.
- **L35-L35** [Javadoc] → `public enum Crack`
  > 1.20.5's {@code Crackiness.WOLF_ARMOR}: the fractions of durability left below which each level starts.
- **L68-L68** [Javadoc] → `public static boolean canAbsorb(WolfData data, DamageSource source)`
  > 1.20.5's {@code canArmorAbsorb}.
- **L73-L73** [Javadoc] → `public static void set(EntityWolf wolf, WolfData data, ItemStack stack)`
  > Puts on or takes off the armor (empty), with its 11 armor points, and tells the trackers.
- **L80-L80** [Javadoc] → `static void updateModifier(EntityWolf wolf, WolfData data)`
  > Keeps 1.20.5's armor attribute modifier in step with the armor worn.
- **L91-L94** [Javadoc] → `static void absorb(EntityWolf wolf, WolfData data, float amount)`
  > 1.20.5's {@code Wolf.actuallyHurt} when the armor absorbs: the armor takes {@code ceil(amount)} damage and
  > the wolf none; crossing into another crack level plays the crack sound with 20 scute particles.
- **L112-L115** [Javadoc] → `static void hurtByUnabsorbed(EntityWolf wolf, WolfData data, float amount)`
  > 1.20.5's {@code hurtArmor} ({@code doHurtEquipment} for the body): damage that is not absorbed but is
  > blocked by armor wears it by a quarter, at least 1.
- **L127-L132** [Javadoc] → `static boolean hurtAndBreak(EntityWolf wolf, WolfData data, int amount)`
  > 1.20.5's {@code ItemStack.hurtAndBreak} for the body slot: on breaking, the armor is gone and every tracker
  > plays the break (entity event 65).
  >
  > @return true if it broke
- **L149-L149** [Javadoc] → `static void repair(EntityWolf wolf, WolfData data)`
  > 1.20.5's {@code Wolf.mobInteract} scute repair: an eighth of the durability.

### `WolfContent`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfContent.java`

- **L80-L80** [Javadoc] → `public static final float TAME_HEALTH`
  > 1.20.5's {@code TAME_HEALTH}.
- **L85-L85** [Javadoc] → `public static Item wolfArmor`
  > Null when the stream is off.
- **L88-L88** [Javadoc] → `private static EntityWolf armorHurt`
  > The wolf whose armor just absorbed a hit: its hurt sound is 1.20.5's armor damage sound. Server thread.
- **L91-L91** [Javadoc] → `private static EntityWolf updating`
  > The living entity being updated, when it is a wolf: its pant may be 1.20.5's whine. Server thread.
- **L108-L108** [Javadoc] → `public static void preInit()`
  > Pre-init: the wolf data capability.
- **L115-L115** [Javadoc] → `public static void init()`
  > Init: spawns, which need every biome registered.
- **L213-L217** [Javadoc] → `static void tamedHealth(EntityWolf wolf, WolfData data)`
  > 1.20.5's 40 tamed health. 1.12.2 sets a tamed wolf's base to 20 whenever it is tamed or loaded; it is set back
  > to 40 here, and the first time a wolf gets it, its health is doubled: 1.12.2's taming leaves it at 20 (1.20.5
  > sets 40) and a wolf from an older world keeps its share (1.20.5's {@code FixWolfHealth}).
- **L251-L259** [Javadoc] → `public static void hurt(LivingHurtEvent event)`
  > 1.20.5's {@code Wolf.hurt} and {@code actuallyHurt}.
  >
  > <p>1.12.2's wolf first turns damage from any mob (not a player or an arrow) into {@code (d + 1) / 2}; 1.20.5
  > dropped that. This is the first point after it, so the amount is turned back: on a fresh hit 1.12.2 has
  > just stored the halved amount as {@code lastDamage} and reset the hurt timer, and the real damage is
  > {@code 2h - 1}; within the hurt cooldown only the excess over the last hit arrives, the difference of two
  > halved amounts, so it is doubled.
- **L299-L299** [Javadoc] → `public static void sound(PlaySoundAtEntityEvent event)`
  > 1.20.5's sound choices that 1.12.2 makes inside the wolf: the armor's hurt sound, and whining below 20.
- **L314-L314** [Javadoc] → `public static void drops(LivingDropsEvent event)`
  > The armor drops on death (1.20's body slot drops it for sure), with mob loot on.
- **L335-L335** [Javadoc] → `public static void interact(PlayerInteractEvent.EntityInteract event)`
  > 1.20.5's {@code Wolf.mobInteract} for a tamed wolf: feeding, armor on, shears, scute repair.
- **L417-L417** [Javadoc] → `public static void cauldron(PlayerInteractEvent.RightClickBlock event)`
  > 1.20.5's cauldron washes the dye off wolf armor, one level of water each.
- **L440-L440** [Javadoc] → `public static void tamed(AnimalTameEvent event)`
  > The Whole Pack: taming each variant once. Lowest priority: by now nothing has stopped the taming.
- **L451-L454** [Javadoc] → `public static void baby(BabyEntitySpawnEvent event)`
  > 1.20.5's {@code Wolf.getBreedOffspring}: the pup takes one parent's variant at random, and a tamed pup one
  > parent's collar color and full tamed health.
- **L479-L483** [Javadoc] → `public static void checkSpawn(LivingSpawnEvent.CheckSpawn event)`
  > 1.20.5's spawn rule ({@link WolfSpawns#canSpawnAt}) in place of 1.12.2's grass-only one, for natural,
  > chunk-generation and spawner spawns alike; the rest of the check (its light-based path weight off grass,
  > the block's own rule, room to stand) is 1.12.2's, as 1.20's is the same.
- **L509-L509** [Javadoc] → `public static Capability<WolfData> capability()`
  > For the self-test.

### `WolfData`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfData.java`

- **L25-L25** [Javadoc] → `public WolfVariant variant`
  > Null until decided (a new wolf by its biome, an old one pale).
- **L29-L29** [Javadoc] → `public boolean health40`
  > Set once a tamed wolf's health has been doubled to 1.20.5's scale, so it is never doubled again.
- **L48-L48** [Javadoc] → `public static WolfData of(EntityWolf wolf)`
  > @return the wolf's data; never null while the stream is on (every wolf gets it)
- **L85-L85** [Javadoc] → `static final class Provider implements ICapabilitySerializable<NBTTagCompound>`
  > Attaches the data to a wolf.

### `WolfHooks`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfHooks.java`

- **L19-L19** [Javadoc] → `public static final class PackData implements IEntityLivingData`
  > 1.20.5's {@code Wolf.WolfPackData}.
- **L31-L31** [Javadoc] → `public static IEntityLivingData initialSpawn(EntityWolf wolf, @Nullable IEntityLivingData data)`
  > P5: {@code EntityWolf.onInitialSpawn}, after the superclass's; @return the spawn data for the pack's next wolf
- **L49-L49** [Javadoc] → `public static void readNbt(EntityWolf wolf, NBTTagCompound tag)`
  > P5: the first line of {@code EntityWolf.readEntityFromNBT}.
- **L61-L61** [Javadoc] → `public static void writeNbt(EntityWolf wolf, NBTTagCompound tag)`
  > P5: the first line of {@code EntityWolf.writeEntityToNBT}.
- **L69-L69** [Javadoc] → `static WolfVariant byTag(String value)`
  > @return the variant of a tag value, with or without its namespace (1.20.5 reads a resource location)
- **L79-L79** [Javadoc] → `public static float spawningChance(Biome biome)`
  > P6: {@code WorldEntitySpawner.performWorldGenSpawning}'s {@code biome.getSpawningChance()}.
- **L98-L98** [Javadoc] → `public static final class Panic extends EntityAIPanic`
  > 1.20.6's {@code Wolf.WolfPanicGoal}: a wolf runs only when on fire or freezing (not when hurt, as other animals).
- **L120-L120** [Javadoc] → `static boolean freezing(Entity entity)`
  > 1.20.6's {@code isFreezing}: in powder snow, which is Caves &amp; Cliffs' ({@code powdersnow.Freezing.inSnow}).

### `WolfNetwork`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfNetwork.java`

- **L37-L37** [Javadoc] → `static void broadcastState(EntityWolf wolf)`
  > Sends the wolf's state to every player tracking it.

### `WolfSpawns`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfSpawns.java`

- **L19-L19** [Javadoc] → `public static final int[] TAIGA`
  > {weight, min, max}
- **L49-L49** [Javadoc] → `public static int[] forBiomePath(String path)`
  > @return {weight, min, max} for a biome path, or null where 1.20 adds none to 1.12.2's
- **L61-L61** [Javadoc] → `public static void addSpawns(Biome biome)`
  > Adds 1.20's wolves to this biome when it is one of 1.20's wolf biomes and has no wolves yet.
- **L78-L78** [Javadoc] → `public static boolean isSpawnableOn(IBlockState state)`
  > 1.20.5's {@code #wolves_spawnable_on}.
- **L90-L90** [Javadoc] → `public static boolean canSpawnAt(World world, BlockPos pos)`
  > 1.20.5's {@code checkWolfSpawnRules}.

### `WolfVariant`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/WolfVariant.java`

- **L36-L36** [Javadoc] → `public final String texture`
  > The texture stem under {@code textures/entity/wolf/}: 1.20's {@code wolf}, {@code wolf_ashen}, ...
- **L45-L45** [Javadoc] → `public String id()`
  > @return 1.20's id, {@code minecraft:pale} and so on, as its {@code variant} tag stores it
- **L50-L50** [Javadoc] → `public static WolfVariant byId(String id)`
  > @return the variant for a saved id, or null for an unknown one
- **L56-L56** [Javadoc] → `public static WolfVariant byOrdinal(int i)`
  > @return the variant by ordinal (the packet's form), pale when out of range
- **L62-L62** [Javadoc] → `public static WolfVariant forBiomePath(String path)`
  > @return the variant a biome registry path chooses, or null (vanilla then gives pale)
- **L68-L68** [Javadoc] → `public static WolfVariant forBiome(@Nullable Biome biome)`
  > 1.20.5's {@code WolfVariants.getSpawnVariant}: the biome's variant, else pale.

### `ModelBabyWolf`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/client/ModelBabyWolf.java`

- **L13-L13** [Javadoc] → `private static final float AGE_SCALE`
  > 26.3's {@code getAgeScale()} for a baby, which the sitting pose scales by.
- **L82-L82** [Javadoc] → `public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity)`
  > 26.3's {@code Model.resetPose} then {@code WolfModel.setupAnim} with {@code BabyWolfModel}'s overrides.
- **L124-L124** [Javadoc] → `private void sit()`
  > {@code WolfModel.setSittingPose} at a baby's age scale, then {@code BabyWolfModel}'s one radian less body tilt.

### `RenderWolfVariant`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/client/RenderWolfVariant.java`

- **L62-L62** [Javadoc] → `public static boolean modernBaby(EntityWolf wolf)`
  > @return true when this wolf is drawn as 26.1's puppy
- **L67-L67** [Javadoc] → `public ModelBase modelFor(EntityWolf wolf)`
  > @return the model this renderer draws the wolf with: 26.1's baby model or 1.12.2's wolf
- **L79-L83** [Javadoc] → `protected void renderModel(EntityWolf wolf, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor)`
  > 1.20.5's {@code WolfRenderer.render}: a wet wolf's body is shaded by {@code getWetShade} alone, and its armor and
  > collar are not. 1.12.2's {@code RenderWolf} multiplied the shade by the wolf's brightness, which the light map
  > already applies, so a wet wolf was drawn twice as dark in the shade, layers and all.
- **L98-L98** [Javadoc] → `public static float wetTint(EntityWolf wolf, float partialTicks)`
  > @return 1.20.5's tint of a wet wolf's body ({@code getWetShade}), or -1 to leave 1.12.2's color as it is
- **L106-L106** [Javadoc] → `private float partialTicksForShade`
  > The frame's partial tick, which {@code renderModel} is not given.
- **L135-L135** [Javadoc] → `static final class CollarLayer implements LayerRenderer<EntityWolf>`
  > 1.12.2's {@code LayerWolfCollar} with 26.3's {@code WolfCollarLayer} texture choice.
- **L160-L160** [Javadoc] → `static final class ArmorLayer implements LayerRenderer<EntityWolf>`
  > 1.20.5's {@code WolfArmorLayer}: the armor, its dyed overlay, and its cracks (none on a 26.1 puppy).

### `WolfClient`

`src/main/java/com/canoestudio/retrofuturetrailsandtales/wolf/client/WolfClient.java`

- **L29-L29** [Javadoc] → `private static final Map<Integer, Object[]> PENDING`
  > States that arrived before their wolf: entity id -> (variant, armor).
- **L44-L44** [Javadoc] → `public void models(ModelRegistryEvent event)`
  > The item shows its overlay only when dyed: 1.20.5 tints it with a transparent color when it is not.
- **L53-L53** [Javadoc] → `public void colors(ColorHandlerEvent.Item event)`
  > 1.20.5's item color: layer 1 (the overlay) in the dyed color.
- **L63-L63** [Javadoc] → `public static void state(final int id, final WolfVariant variant, final ItemStack armor)`
  > Packet 70, on the network thread.
- **L76-L76** [Javadoc] → `public static void joined(EntityWolf wolf)`
  > A wolf joined the client world: a state that came first is applied now.
- **L92-L95** [Javadoc] → `public static void armorBroke(final int id, final ItemStack armor)`
  > Packet 71: 1.20's {@code LivingEntity.breakItem} for the body slot - the armor's break sound and five item
  > particles from the wolf's eyes.


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

