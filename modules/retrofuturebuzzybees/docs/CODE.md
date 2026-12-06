# RetroFuture+ Buzzy Bees 代码注释

- 模块：`retrofuturebuzzybees`
- modid：`retrofuturebuzzybees`
- 版本：`1.4.0`
- CoreMod 插件：`com.canoestudio.retrofuturebuzzybees.asm.RetroFutureBuzzyBeesPlugin`
- Java 文件：68，有类级注释：64，注释字符：35413
- 加载依赖：`required-after:retrofuturecore@[1.7.0,)`
- 资源：assets 文件 131，data 文件 0，内置包目录 无

## 模块主类

`src/main/java/com/canoestudio/retrofuturebuzzybees/RetroFutureBuzzyBees.java`

> Buzzy Bees Backport: Minecraft 1.15's bees, hives, honey, iron golem repair and smaller changes for 1.12.2.
>
> <h2>Layout</h2>
> One package per stream of content (see {@code docs/PLAN.md}): each registers its own blocks, items,
> entities and sounds from its own {@code @Mod.EventBusSubscriber} class, behind its own config
> category's {@code enabled} switch. {@code common} holds what several streams share. This class only
> calls each stream's lifecycle hooks, one line per stream.
>
> <h2>Behavior source</h2>
> Current Java Edition as minecraft.wiki describes it, with decompiled vanilla code for the numbers the
> wiki leaves out. Where today's game differs from 1.15, today's wins.

## 内容流

| 类 | 路径 | 首行注释 |
| --- | --- | --- |
| `BeeContent` | `src/main/java/com/canoestudio/retrofuturebuzzybees/bee/BeeContent.java` | Stream B: bees, bee nests and beehives. Registered only when {@code bees.enabled} is on. |
| `Content` | `src/main/java/com/canoestudio/retrofuturebuzzybees/common/Content.java` | The one way every stream names and registers its blocks and items. |
| `HoneyContent` | `src/main/java/com/canoestudio/retrofuturebuzzybees/honey/HoneyContent.java` | Stream H: the honey bottle, honeycomb, honey block and honeycomb block. |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofuturebuzzybees` | 2 |
| `com.canoestudio.retrofuturebuzzybees.api` | 3 |
| `com.canoestudio.retrofuturebuzzybees.asm` | 9 |
| `com.canoestudio.retrofuturebuzzybees.babies.client` | 1 |
| `com.canoestudio.retrofuturebuzzybees.babies.client.model` | 1 |
| `com.canoestudio.retrofuturebuzzybees.bee` | 7 |
| `com.canoestudio.retrofuturebuzzybees.bee.client` | 4 |
| `com.canoestudio.retrofuturebuzzybees.client` | 1 |
| `com.canoestudio.retrofuturebuzzybees.common` | 4 |
| `com.canoestudio.retrofuturebuzzybees.golem` | 1 |
| `com.canoestudio.retrofuturebuzzybees.golem.client` | 1 |
| `com.canoestudio.retrofuturebuzzybees.honey` | 7 |
| `com.canoestudio.retrofuturebuzzybees.honey.client` | 1 |
| `com.canoestudio.retrofuturebuzzybees.lookfeel` | 1 |
| `com.canoestudio.retrofuturebuzzybees.lookfeel.client` | 1 |
| `com.canoestudio.retrofuturebuzzybees.migrate` | 2 |
| `com.canoestudio.retrofuturebuzzybees.nestgen` | 3 |
| `com.canoestudio.retrofuturebuzzybees.network` | 1 |
| `com.canoestudio.retrofuturebuzzybees.tweaks` | 14 |
| `com.canoestudio.retrofuturebuzzybees.tweaks.client` | 3 |
| `com.canoestudio.retrofuturebuzzybees.worldgen` | 1 |

## com.canoestudio.retrofuturebuzzybees

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturebuzzybees/ModConfig.java`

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
>   <li>Every field has an explicit {@code @Config.LangKey}, with a name line and a {@code .tooltip} line
>       in {@code en_us.lang} (the config screen shows the tooltip in place of the comment).</li>
> </ul>

## com.canoestudio.retrofuturebuzzybees.api

### `BeeFlowers`

`src/main/java/com/canoestudio/retrofuturebuzzybees/api/BeeFlowers.java`

> What bees count as flowers and what they grow: 1.15's {@code flowers}, {@code tall_flowers} and
> {@code bee_growables} tags, which 1.12.2 lacks.
>
> <p>Other mods - later backports of the family with their own flowers and crops - add to it:
> {@code BeeFlowers.addFlower(state -> ...)}, {@code BeeFlowers.addFlowerItem(stack -> ...)} and
> {@code BeeFlowers.addGrowable(...)} (raised one {@code age} step) or {@code BeeFlowers.addGrower(...)} (any grown
> state, for a crop whose last stage is another block), from pre-init or init. Reach it by reflection or a soft dependency;
> it never changes shape.

### `BeeNests`

`src/main/java/com/canoestudio/retrofuturebuzzybees/api/BeeNests.java`

> Where bee nests grow: which logs make a nest tree, and each biome's chance per tree.
>
> <p>1.15.2's table for 1.12.2's biomes: plains and sunflower plains 5%, flower forest 2%, forest, birch
> forest and the tall birch forests 0.2%. Later updates' trees (mangrove, cherry) and biomes (meadow) are
> added by their own backports through {@link #addTree} and {@link #setBiomeChance}.

### `BeeSmoke`

`src/main/java/com/canoestudio/retrofuturebuzzybees/api/BeeSmoke.java`

> What calms bees under a hive: 1.15's {@code CampfireBlock.isSmokeyPos}, and fire directly beneath.
>
> <p>The campfire is Backport Core's (since Core 1.5.1, its shared blocks), read by name and its {@code lit}
> property; beside an older Village &amp; Pillage it is that mod's, and an older world's this mod's own copy. Other mods add theirs - Nether Update's soul campfire - with {@link #addSource}.

## com.canoestudio.retrofuturebuzzybees.asm

### `BedReachTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/BedReachTransformer.java`

> Patch P10 (docs/PATCHES.md): bed reach and the monster check measure from the middle of the bed, as 1.15.2.
>
> <p>{@code EntityPlayer.trySleep} measures both from the bed block's corner. Its one {@code bedInRange(pos, facing)}
> call becomes {@code tweaks.PlayerTweaks.bedInRange(this, pos, facing)}, and its one
> {@code world.getEntitiesWithinAABB(Class, box, predicate)} call (the monsters) becomes
> {@code tweaks.PlayerTweaks.monstersNearBed(world, Class, box, predicate)}. Same arguments, same stack; both answer
> as 1.12.2 with the tweaks stream off.

### `ElytraStartTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/ElytraStartTransformer.java`

> Patch P3 (docs/PATCHES.md): the server lets a player open elytra while still rising, as 1.15's
> {@code tryToStartFallFlying}, which dropped 1.12.2's "only while falling" test.
>
> <p>{@code NetHandlerPlayServer.processEntityAction} reads {@code player.motionY} once, in its
> {@code START_FALL_FLYING} case ({@code motionY < 0.0}); that read becomes
> {@code tweaks.ElytraStart.fallSpeed(player)}, which returns a falling speed while the switch is on (and no
> Levitation, 1.15's other new condition) and the real {@code motionY} otherwise.

### `FireworkAngleTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/FireworkAngleTransformer.java`

> Patch P4 (docs/PATCHES.md): a firework rocket "shot at an angle" (1.15's {@code shotAtAngle}, here: fired
> from a dispenser) flies straight at its speed instead of speeding up sideways and rising.
>
> <p>{@code EntityFireworkRocket.onUpdate}, when the rocket boosts no one, runs
> {@code motionX *= 1.15; motionZ *= 1.15; motionY += 0.04;} and then {@code move(SELF, motion)}. Those three
> statements become {@code tweaks.DispensedFireworks.accelerate(this)}, which does exactly the same for
> every other rocket and nothing for one shot at an angle (1.15's {@code if (!isShotAtAngle())}).

### `HiddenEffectsTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/HiddenEffectsTransformer.java`

> Patch P6 (docs/PATCHES.md): 1.15.2's hidden effects. Two classes:
>
> <ul>
>   <li>{@code PotionEffect} gets a field for the hidden effect and implements {@code tweaks.HiddenEffectHolder}
>       (four small methods that read or set its fields). {@code onUpdate} starts with
>       {@code int r = HiddenEffects.tick(this, entity); if (r >= 0) return r != 0;} (r is -1 unless there is a
>       hidden effect), {@code writeCustomPotionEffectToNBT} returns through {@code HiddenEffects.write} and
>       {@code readCustomPotionEffectFromNBT} through {@code HiddenEffects.read} (the {@code HiddenEffect} tag).</li>
>   <li>{@code EntityLivingBase.addPotionEffect}'s one {@code existing.combine(added)} becomes
>       {@code HiddenEffects.combine(existing, added, this)}.</li>
> </ul>
> One branch is added, at the head of {@code onUpdate}, with its frame. If any part of {@code PotionEffect} is not
> as expected, nothing in it is patched; {@code HiddenEffects.combine} then sees an effect without the holder and
> combines as 1.12.2 does (the two classes may load in either order). The self-test reads {@link #applied}.

### `PistonStickTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/PistonStickTransformer.java`

> Patch P1 (docs/PATCHES.md): honey and slime blocks do not pull each other in a piston contraption, as
> 1.15's {@code PistonBlockStructureHelper.canStick}.
>
> <p>Two call sites in {@code BlockPistonStructureHelper}, each turned into a call to
> {@code honey.PistonStick}:
> <ol>
>   <li>in {@code addBranchingBlocks}, the call {@code addBlockLine(neighbor, side)} that drags a block
>       touching a sticky one becomes {@code PistonStick.branch(this, neighbor, side)}, which skips a
>       neighbor that cannot stick to the sticky block;</li>
>   <li>in {@code addBlockLine}, the {@code isAir} test of the loop that collects the blocks a sticky block
>       pulls behind it (the second {@code isAir} call in the method) becomes
>       {@code PistonStick.airOrUnstuck(..., this)}, which also ends the line where the next block cannot
>       stick to the one in front of it.</li>
> </ol>
> Both keep vanilla's behavior for every other pair of blocks. If the method shapes differ (another mod
> rewrote them), the patch is skipped and logged, never half-applied.

### `RetroFutureBuzzyBeesPlugin`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/RetroFutureBuzzyBeesPlugin.java`

> This mod's own small coremod: the bytecode patches 1.15's behavior needs where 1.12.2 has no hook.
> One transformer per patch, each documented in {@code docs/PATCHES.md}. No MixinBooter.
>
> <p>Named in the jar's manifest ({@code FMLCorePlugin}, with {@code FMLCorePluginContainsFMLMod}) and, in the
> dev environment, by {@code -Dfml.coreMods.load}.

### `ShoulderRidingTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/ShoulderRidingTransformer.java`

> Patch P5 (docs/PATCHES.md): parrots stay on the player's shoulders while the player rides something, as
> 1.15's {@code PlayerEntity.livingTick}, whose shoulder-drop test no longer has {@code isPassenger()}.
>
> <p>{@code EntityPlayer.onLivingUpdate} drops the shoulder parrots when
> {@code !world.isRemote && (fallDistance > 0.5F || isInWater() || isRiding()) || capabilities.isFlying}.
> That {@code isRiding()} call, the last one before the {@code spawnShoulderEntities()} call, becomes
> {@code tweaks.ShoulderParrots.ridingDrops(this)}: false while the switch is on, {@code isRiding()}
> otherwise. The method's other {@code isRiding()} calls are untouched.

### `WorkbenchShiftTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/WorkbenchShiftTransformer.java`

> Patch P2 (docs/PATCHES.md): at a crafting table, shift-clicking a stack in the player's inventory moves it
> into the crafting grid first, as 1.15's {@code WorkbenchContainer.transferStackInSlot}.
>
> <p>{@code ContainerWorkbench.transferStackInSlot} has four {@code mergeItemStack} calls; the second
> (inventory to hotbar, slots 37-46) and the third (hotbar to inventory, slots 10-37) become
> {@code tweaks.CraftingShift.merge(this, stack, start, end, reverse)}, which tries the grid (slots 1-10)
> before doing what the call did. The other two calls (taking the result, emptying the grid) stay.

### `WorldTweaksTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/WorldTweaksTransformer.java`

> Patches P7, P8 and P9 (docs/PATCHES.md), whose hooks are {@code tweaks.WorldTweaks}:
>
> <ul>
>   <li><b>P7</b> {@code Teleporter.placeInExistingPortal}: its one {@code world.getActualHeight()} (the top of each
>       column searched) becomes {@code WorldTweaks.portalSearchTop(world)}.</li>
>   <li><b>P8</b> {@code WalkNodeProcessor.checkNeighborBlocks} starts with
>       {@code PathNodeType t = WorldTweaks.neighbors(world, x, y, z, type, this.entity); if (t != null) return t;}
>       (one branch, with its frame).</li>
>   <li><b>P9</b> {@code BlockFarmland.neighborChanged} and {@code onBlockAdded}: each
>       {@code state.getMaterial().isSolid()} of the block above becomes {@code WorldTweaks.killsFarmland(state)}.</li>
> </ul>
> Each finds its instructions by owner, name and descriptor and changes nothing if they are not exactly there.

## com.canoestudio.retrofuturebuzzybees.babies.client

### `BabyModels`

`src/main/java/com/canoestudio/retrofuturebuzzybees/babies/client/BabyModels.java`

> Whether babies draw 26.1's baby models (the redrawn bee) or this mod's 1.15 one.
>
> <p>26.1 belongs to Game Drops Backport, so the new babies come with it: while it is installed they follow its own
> {@code babies.enabled} and {@code babies.babyModels} settings, read every frame so its config screen applies at once.
> Without it they show only when Core's look reaches 26.1 (a later 26.x backport).

## com.canoestudio.retrofuturebuzzybees.babies.client.model

无类级注释：`BabyBeeModel`

## com.canoestudio.retrofuturebuzzybees.bee

### `BeeContent`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/BeeContent.java`

> Stream B: bees, bee nests and beehives. Registered only when {@code bees.enabled} is on.
>
> <p>Honey items come from stream H by name ({@code Owners.ours}); with honey switched off, hives still
> fill, but shears and bottles take nothing.

### `BeeDispensing`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/BeeDispensing.java`

> 1.15's dispenser uses on hives: shears take 3 honeycombs (dropped), a glass bottle takes a honey bottle.
> Both only from a full hive in front; anything else falls through to the behavior that was there before,
> so sheep shearing and other mods' bottle behaviors keep working. Bees leave as from a normal harvest by
> no one: they are not set on anybody.

### `BlockBeehive`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/BlockBeehive.java`

> The bee nest and the beehive, from 1.16.5's {@code BeehiveBlock}: one class, {@link #nest} telling them
> apart (a nest drops nothing without Silk Touch; a hive drops itself empty).
>
> <p>Metadata holds only the facing. The honey level is the tile entity's, read into {@code honey_level} by
> {@link #getActualState}; change it only through {@link TileEntityBeehive#setHoneyLevel}.

### `EntityBee`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/EntityBee.java`

> The bee, from 1.16.5's {@code BeeEntity} (1.15's bee with 1.16's neutral-mob anger), rewritten for
> 1.12.2's AI.
>
> <h2>Goals, by priority</h2>
> 0 sting, 1 enter the hive, 2 breed, 3 follow a flower, 4 pollinate, 5 follow the parent, find a hive,
> go to the hive, 6 go back to a remembered flower, 7 grow crops, 8 wander, 9 swim. Targets: 1 revenge
> (calling hive mates), 2 the player it is angry at, 3 forget a dead target.
>
> <p>Timers and bookkeeping run on the entity tick, never inside a goal's {@code shouldExecute} (a goal
> behind another holding the movement bit is never asked). Goal lists are filled once, in the constructor.

### `HiveIndex`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/HiveIndex.java`

> The loaded hives and nests of each world, by chunk: 1.12.2's stand-in for 1.15's point-of-interest
> search that homeless bees use to find a hive within 20 blocks.
>
> <p>Hive tile entities add themselves when they load and remove themselves when they are removed or
> their chunk unloads, so a search only looks at the few chunks around the bee.

### `ItemBeehive`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/ItemBeehive.java`

> A nest or hive as an item. Silk Touch and Creative keep its bees and honey level in
> {@code BlockEntityTag}, which 1.12.2's {@link ItemBlock} hands to the placed tile entity on its own.
> The tooltip shows both (current Java, 1.21.2), and a nest with bees stacks no further than one.

### `TileEntityBeehive`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/TileEntityBeehive.java`

> A bee nest's or beehive's bees, honey level and remembered flower, from 1.16.5's
> {@code BeehiveTileEntity}.
>
> <p>The honey level (0-5) lives here rather than in the block's metadata, which has room only for the
> facing; the block reads it into its {@code honey_level} property for drawing and comparators. It is synced
> to clients with the tile's update packet.

## com.canoestudio.retrofuturebuzzybees.bee.client

### `BeeClient`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/client/BeeClient.java`

> Client half of the bee stream: the renderer, the drip particles and the flight buzz.
>
> <p>Common code reaches it only through calls that name no client type ({@link #nectar}, {@link #hiveDrip}).

### `ModelBee`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/client/ModelBee.java`

> 1.15's bee model (64x64 texture): body with stinger and antennae, two wings, three pairs of legs, all
> hanging from one root bone at y 19. Animation from 1.16.5's {@code BeeModel}: wings beat while flying,
> the body bobs unless angry, and it rolls over toward a close target.

### `ParticleBeeDrip`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/client/ParticleBeeDrip.java`

> 1.15's drip particles for honey and nectar, on 1.12.2's own drip sprites (particles.png 112-114), colored
> with 1.16.5's {@code DripParticle} values.
>
> <ul>
>   <li>{@link Kind#DRIPPING_HONEY}: hangs under a full hive for 100 ticks, then falls.</li>
>   <li>{@link Kind#FALLING_HONEY}: falls and lands as {@link Kind#LANDING_HONEY}, with the drip sound.</li>
>   <li>{@link Kind#FALLING_NECTAR}: what a pollinated bee sheds; short, slow, no landing.</li>
> </ul>

无类级注释：`RenderBee`

## com.canoestudio.retrofuturebuzzybees.client

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturebuzzybees/client/ClientSetup.java`

> Client-only setup. A dedicated server never loads this class: the mod class reaches it through a
> no-argument call, which names no client type.
>
> <ul>
>   <li>A model for every item model request in {@link Content#itemModels()} - by exact name, never by
>       walking the model registry's keys, which some performance mods bake lazily.</li>
>   <li>One model name per multipart block ({@link Content#multipart}).</li>
> </ul>
> Streams with client code of their own (renderers, particles, layers) reach it the same way, from their
> own {@code client} class, called from here.

## com.canoestudio.retrofuturebuzzybees.common

### `Advancements`

`src/main/java/com/canoestudio/retrofuturebuzzybees/common/Advancements.java`

> Grants this mod's advancements from code.
>
> <p>1.15's triggers ({@code slide_down_block}, {@code bee_nest_destroyed}, the smoky location check) do not
> exist in 1.12.2, and registering new trigger types needs a private vanilla method. Each of our
> advancements instead has one {@code minecraft:impossible} criterion, and the code that sees the event
> grants it here. They sit in vanilla's tabs through their {@code parent}.

### `Compat`

`src/main/java/com/canoestudio/retrofuturebuzzybees/common/Compat.java`

> Soft integrations with other mods of the family, none of them required, and this mod's entries in
> Backport Core's shared tables.
>
> <p>Calls into other family mods go through registry names or reflection, so this mod never links
> against another mod's classes and loads the same with or without it. Backport Core is required and is
> called directly.

### `Content`

`src/main/java/com/canoestudio/retrofuturebuzzybees/common/Content.java`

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

`src/main/java/com/canoestudio/retrofuturebuzzybees/common/Owners.java`

> Who owns a block that more than one mod of this family needs.
>
> <h2>The rule</h2>
> The mod that shipped a block first owns it. When the owner is installed this mod registers nothing
> for that block and uses the owner's; when it is not, this mod registers its own copy under its own
> id, with the same states and metadata, so the owner can later rename it in place.
>
> <h2>Temporary home</h2>
> The shared ownership table belongs in the family's core library. Until this mod depends on it, the
> table is this class: one constant per owner, and lookups by registry name that never link against
> the other mod's classes.

## com.canoestudio.retrofuturebuzzybees.golem

### `GolemRepair`

`src/main/java/com/canoestudio/retrofuturebuzzybees/golem/GolemRepair.java`

> Stream I: iron golems crack as they lose health and are repaired with iron ingots, as 1.15's
> {@code IronGolemEntity}.
>
> <p>Works on every {@code EntityIronGolem}: built by players, spawned by villages (Village &amp; Pillage's
> golem spawner makes vanilla golems, so its golems need nothing more) or by other mods. Done with events,
> so the golem class itself is untouched.

## com.canoestudio.retrofuturebuzzybees.golem.client

### `GolemClient`

`src/main/java/com/canoestudio/retrofuturebuzzybees/golem/client/GolemClient.java`

> The cracks: a layer over whatever renderer draws iron golems (vanilla's, or another mod's replacement if
> it still draws a living model), added at init, once the renderers exist.

## com.canoestudio.retrofuturebuzzybees.honey

### `BlockHoney`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/BlockHoney.java`

> The honey block, from 1.16.5's {@code HoneyBlock} (unchanged since 1.15).
>
> <ul>
>   <li>Its collision box is 1/16 in from every side and 1/16 short of the top, so an entity on it or
>       against it is inside the block's space and gets {@link #onEntityCollision} every tick.</li>
>   <li>On top: horizontal motion times 0.4 (1.15's speed factor). Jumps at half height:
>       {@link HoneyEvents}, which also handles both through a carpet or slab on top.</li>
>   <li>Against a side while falling faster than 0.08 a tick: the fall is capped at 0.05 a tick, fall
>       distance resets, with sounds and particles - and the <i>Sticky Situation</i> advancement.</li>
>   <li>Landing: a fifth of the fall damage.</li>
>   <li>Pistons move it and what touches it ({@link #isStickyBlock}).</li>
> </ul>

### `HoneyContent`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/HoneyContent.java`

> Stream H: the honey bottle, honeycomb, honey block and honeycomb block.
>
> <p>Registered only when {@code honey.enabled} is on. Other streams reach these by name
> ({@code Owners.ours("honey_bottle")}), never through this class.

### `HoneyEvents`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/HoneyEvents.java`

> The honey block's effects that are not the block's own methods, and the honey bottle's sound.
>
> <ul>
>   <li><b>Half jumps</b> from honey: 1.15's jump factor 0.5 applies to the jump's base height (0.42),
>       not to Jump Boost's extra.</li>
>   <li><b>Through a carpet or slab</b>: 1.15 reads an entity's speed and jump factor from the block it is
>       in, or, if that block has none, from the block half a block below its feet - so honey under a
>       carpet still slows and holds. The block's own collision handles an entity on bare honey.</li>
>   <li><b>The drinking sound</b>: 1.12.2 plays its generic drink for every drink; a player drinking honey
>       hears 1.15's honey sound instead.</li>
>   <li>Honey pistons on the server world ({@link HoneyPistons}).</li>
> </ul>

### `HoneyPistons`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/HoneyPistons.java`

> Honey blocks moved by pistons, as 1.15.
>
> <ol>
>   <li><b>Carrying</b>: a honey block pushed sideways takes the entities standing on it along (1.15's
>       {@code PistonTileEntity} moves every entity on the ground whose middle is over the moving block).
>       1.12.2's piston only pushes what the block runs into. Done at the start of each tick, before the
>       piston's own update, by the same 0.5-block step.</li>
>   <li><b>No launching</b>: 1.12.2's piston throws entities hit by any block that says
>       {@code isStickyBlock}, which was meant for slime. Honey must not bounce them, so at the end of the
>       tick the launch (motion set to exactly the push direction's 1.0) is taken back off the entities
>       around a moving honey block.</li>
> </ol>
> Runs on the server world (from {@link HoneyEvents}) and on the client world (from the client class),
> because each side moves its own copy of the player.

### `ItemHoneyBottle`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/ItemHoneyBottle.java`

> The honey bottle: 6 hunger, 0.1 saturation modifier (1.2 saturation), drunk in 40 ticks, stacks to 16,
> can be drunk on a full hunger bar (19w34a), cures Poison and leaves a glass bottle - in the grid too, so a honey block's recipe hands the bottles back.
>
> <p>The drinking sound is vanilla's generic one for every drink in 1.12.2; {@link HoneyEvents} swaps it
> for 1.15's honey sound.

### `PistonStick`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/PistonStick.java`

> Called from the patched {@code BlockPistonStructureHelper} (patch P1, {@code asm/PistonStickTransformer}):
> 1.15's rule that a honey block and a slime block do not stick to each other. Every other pair of blocks
> sticks exactly as before.

无类级注释：`BlockHoneycomb`

## com.canoestudio.retrofuturebuzzybees.honey.client

无类级注释：`HoneyClient`

## com.canoestudio.retrofuturebuzzybees.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturebuzzybees/lookfeel/LookAndFeel.java`

> 1.15's look and feel: the changes 1.15 made beyond its content. Backport Core owns every piece only one version
> can have at a time (panorama, splash list, world-loading screen, options screens) and shows the newest installed
> version's; this class declares 1.15 and 1.15.2 installed and hands Core what stays this mod's: the bee panorama
> (19w41a; 1.15.2's six faces, which the asset index carries; the jar's are 1x1 placeholders) and the jar's
> {@code panorama_overlay.png} (1.13's gradient, unchanged).
>
> <p>Since Backport Core 1.4.7, Core itself has 1.15's other pieces, whichever backport is installed: Sneak and Sprint,
> Hold or Toggle (still {@code retrofuturebuzzybees:} ids, so saved values carry over) and the toggle itself,
> {@code widgets.png}, the check box and the multiplayer warning (1.15.2), the window title (1.15.2), the F3 text
> without "chunk updates", the startup logo, the Accessibility icon, 1.15's splashes and vanilla's text as 1.15.2
> words it. The hardcore death screen's "Title screen" button (19w35a) is Core's death-screen owner, by version.

## com.canoestudio.retrofuturebuzzybees.lookfeel.client

### `ToggleMigration`

`src/main/java/com/canoestudio/retrofuturebuzzybees/lookfeel/client/ToggleMigration.java`

> Up to 1.1.1 this mod's config had {@code tweaks.toggleSneak} and {@code tweaks.toggleSprint}, which the Sneak and
> Sprint options on Accessibility Settings showed and set. Since 1.1.2 the options and the toggle are Backport Core's
> (1.4.7), with the same ids, and the config switches are gone. An options.txt that has the options saved already
> holds the config's value (every launch copied it there); where it has none, a {@code true} left in this mod's config
> file becomes Toggle, once. Called from the client setup; names no client type (the server self-test reads it).

## com.canoestudio.retrofuturebuzzybees.migrate

### `FutureMcBees`

`src/main/java/com/canoestudio/retrofuturebuzzybees/migrate/FutureMcBees.java`

> Carries bees and honey across when a world the other bee mod was removed from loads.
>
> <p>Backport Core turns that mod's nests and hives into ours and gives them fresh tile entities, but it
> only moves items. Its hives save bees almost as ours do ({@code Bees} with {@code EntityData},
> {@code TicksInHive}, {@code MinOccupationTicks}; {@code HoneyLevel}; {@code FlowerPos}), so after Core's
> pass this copies them into our tile entity, the bees renamed to ours. Free-flying bees of that mod, which
> vanilla drops on loading because nothing can read them, are respawned as ours at the end of the tick.

### `FutureMcPairs`

`src/main/java/com/canoestudio/retrofuturebuzzybees/migrate/FutureMcPairs.java`

> Stream F: this mod's entries in Backport Core's tables for the other mod that adds 1.15's bees
> ({@code futuremc}), so a world can move over and duplicates stay out of sight. Quiet compat (Rule 3):
> no user-facing text names that mod.
>
> <ul>
>   <li>Blocks and items of the same names stand in for theirs: bee_nest, beehive, honey_block,
>       honeycomb_block, honey_bottle, honeycomb. Their hives' {@code full} property is dropped: ours keeps
>       the exact honey level in the tile entity, carried over by {@link FutureMcBees}.</li>
>   <li>Their metadata meanings are in {@code migration/futuremc_states.json} (tools/futuremc/states.py).</li>
>   <li>With both installed, {@code compat.duplicates} picks which blocks and items stay visible.</li>
> </ul>

## com.canoestudio.retrofuturebuzzybees.nestgen

### `DynamicTreeNests`

`src/main/java/com/canoestudio/retrofuturebuzzybees/nestgen/DynamicTreeNests.java`

> Bee nests on Dynamic Trees' oaks and birches. Dynamic Trees grows its trees from its own world generator (weight
> 20), after the populate event the static trees are scanned in, so its trunks are scanned by a generator of their
> own that runs after it, with the same biome chances. A trunk is Dynamic Trees' oak or birch branch standing on its
> rooty soil, under its leaves. Nothing here runs without Dynamic Trees.

### `GeneratorNests`

`src/main/java/com/canoestudio/retrofuturebuzzybees/nestgen/GeneratorNests.java`

> Whether the populate scan gives a chunk's trees their nests, or the world has them another way or not at all.
>
> <ul>
>   <li>A generator that places today's trees with their nests itself (Backport Core's {@link DecorationSource}:
>       Caves &amp; Cliffs Backport's 1.18 terrain places 1.18's trees with their beehive decorators, bees included):
>       the scan would add a second nest to trees that rolled theirs.</li>
>   <li>A superflat world without {@code decoration} ({@link FlatWorlds#decoration}): superflat grows no trees, and
>       so no nests, unless its preset has {@code decoration}. 1.12's flat generator still fires the populate events,
>       and its villages build log corners and farm borders.</li>
> </ul>

### `NestGenerator`

`src/main/java/com/canoestudio/retrofuturebuzzybees/nestgen/NestGenerator.java`

> Stream G: bee nests on trees, as 1.15's {@code BeehiveTreeDecorator}.
>
> <ul>
>   <li><b>Generation</b>: after a chunk is populated, every oak and birch trunk in its decoration area gets
>       a nest with its biome's chance ({@link BeeNests#chance}). 1.12.2 has no per-tree hook, so the trunks
>       are found by looking: a nest-tree log standing on dirt or grass, under leaves. Not where the world's
>       generator places today's trees with their nests itself, nor in a superflat world without
>       {@code decoration} ({@link GeneratorNests}). Dynamic Trees' oaks and birches get theirs after its own
>       generator has grown them ({@link DynamicTreeNests}).</li>
>   <li><b>Saplings</b>: an oak or birch sapling with a flower within 2 blocks (one up or down) grows a
>       nest 5% of the time, in any biome or dimension. The sapling event fires before the tree exists, so it
>       is remembered and the nest placed at the end of the same tick.</li>
>   <li><b>Placement</b>: on the trunk one block below the lowest leaves (never below the trunk's base),
>       on its west, east or south side, facing south, only where the nest and the block south of it are
>       air; 2-3 bees inside, already partway through their rest.</li>
> </ul>
> Finds the nest block by name, so it does nothing with the bee stream switched off.

## com.canoestudio.retrofuturebuzzybees.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturebuzzybees/network/NetworkHandler.java`

> The mod's one network channel.
>
> <h2>Packet ids</h2>
> Each stream owns a block of five ids (see {@code docs/PLAN.md}) and registers its packets here, inside
> its own block, so two streams can never pick the same number and merges stay mechanical:
>
> <pre>
>   0-4   common          15-19 nests         30-34 migrate
>   5-9   honey           20-24 golems
>   10-14 bees            25-29 tweaks        35-39 campfire
> </pre>
>
> <p>The channel name is short because Forge caps channel names at 20 characters, one fewer than the
> mod id.

## com.canoestudio.retrofuturebuzzybees.tweaks

### `AdvancementTweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/AdvancementTweaks.java`

> 1.15's additions to two vanilla advancements: <i>Two by Two</i> ({@code husbandry/bred_all_animals}) also
> needs a bee bred ({@code bred_bee}), and <i>A Balanced Diet</i> ({@code husbandry/balanced_diet}) a honey
> bottle eaten ({@code honey_bottle}). Each is one more criterion and one more requirement, as 1.15's files.
>
> <p>1.12.2 has no way to add to another namespace's advancement file, so the loaded advancement objects
> get the criterion (their two final fields, by reflection). The server's advancement manager builds new
> objects when it loads (server start, {@code /reload}), so each server tick checks whether the loaded
> object is still the one changed; a new one is changed too and every player's progress is read again from
> their file (what {@code /reload} itself has just done), so their listeners include the new criterion and
> progress saved for it is kept. Another mod adding its own criteria the same way is kept.

### `BellRedstone`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/BellRedstone.java`

> 1.15: a bell rings when it becomes powered. The bell is Village &amp; Pillage's (Rule 2), which has no
> redstone handling; it is rung through its public {@code ringByVillager(World, BlockPos)}, found by name,
> on the rising edge only. A block next to a bell changing is what can change its power, so the check
> runs on Forge's neighbor-notify event.

### `BugFixes`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/BugFixes.java`

> 1.15 bug fixes that events and reflection can make (docs/streams/tweaks.md):
> <ul>
>   <li>Curse of Vanishing items in a horse's, donkey's, mule's or llama's inventory vanish when it dies (19w37a).</li>
>   <li>An ender pearl whose thrower logs out waits for them: it no longer dies with the old player object, and
>       teleports them if they are back before it lands (19w38a).</li>
>   <li>A water or lava bucket can't wash an end portal block away (19w35a); {@link DispenserTweaks} does the
>       dispensers' half.</li>
> </ul>

### `CraftingShift`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/CraftingShift.java`

> Called from the patched {@code ContainerWorkbench.transferStackInSlot} (patch P2,
> {@code asm/WorkbenchShiftTransformer}) in place of its two inventory-to-inventory {@code mergeItemStack}
> calls: 1.15 first tries the crafting grid (slots 1-9) and only moves the stack to the other part of the
> inventory when nothing went into the grid.

### `DispensedFireworks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/DispensedFireworks.java`

> 1.15's dispensed firework rockets: shot the way the dispenser faces, at speed 0.5 with inaccuracy 1
> ({@code shoot(dx, dy, dz, 0.5F, 1.0F)}), and "shot at an angle", so they fly straight instead of
> speeding up and rising (patch P4, which calls {@link #accelerate}). Placed at the dispenser's face as
> current Java does.
>
> <p>1.12.2 has no shot-at-angle flag on the rocket, so it rides in the rocket's firework item, which is
> saved with the rocket and sent to clients with it: a {@value #TAG} compound holding the launch motion. The
> client takes that motion on the rocket's first tick (the spawn packet carries none for rockets). The
> item's {@code Fireworks} tag, its explosions and its flight time are untouched.

### `DispenserTweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/DispenserTweaks.java`

> 1.15's dispenser changes. Each wraps the behavior that was there before and falls through to it, so
> anything it does not handle (and other mods' behaviors registered earlier) still works.
> <ul>
>   <li>a glass bottle facing water fills with water (after the bee stream's hive check);</li>
>   <li>an armor stand is placed in front, facing away from the dispenser;</li>
>   <li>a fire charge lights an unlit campfire in front (Village &amp; Pillage's, by name and {@code lit});</li>
>   <li>a water or lava bucket facing an end portal block throws the bucket out instead of washing the portal away.</li>
> </ul>

### `ElytraStart`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/ElytraStart.java`

> Called from the patched {@code NetHandlerPlayServer.processEntityAction} (patch P3,
> {@code asm/ElytraStartTransformer}) in place of its {@code player.motionY} read, the "falling" half of
> 1.12.2's start-gliding test. 1.15's {@code tryToStartFallFlying} asks only that the player is off the
> ground, not already gliding, not in water and without Levitation; the rest of the test is vanilla's own.
> The client half (sending the request while rising) is {@code tweaks.client.ElytraClient}.

### `ExperienceDrops`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/ExperienceDrops.java`

> 1.15's experience drop timing: a dying mob or player drops its experience at once, with its loot
> ({@code LivingEntity.spawnDrops} calls {@code dropExperience}), not 20 ticks later at the end of the death
> animation as 1.12.2's {@code onDeathUpdate} does.
>
> <p>At death (Forge's death event, last, when nobody cancelled it) the experience is worked out with
> 1.12.2's own rule and amount, through Forge's experience event so other mods still change it, and the
> orbs are spawned where the entity died; the later drop is then cancelled. Mobs whose class has its own
> death animation code (the ender dragon, other mods' bosses) are left alone.

### `HiddenEffectHolder`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/HiddenEffectHolder.java`

> What patch P6 ({@code asm/HiddenEffectsTransformer}) adds to {@code PotionEffect}: 1.15.2's hidden effect (the
> weaker effect of the same kind waiting under this one) and setters for the details it takes back when this one
> runs out. Every {@code PotionEffect} implements it once the patch is in; {@link HiddenEffects#holder} casts.

### `HiddenEffects`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/HiddenEffects.java`

> 1.15.2: a weaker effect is kept, hidden, under a stronger one of the same kind, and comes back when the stronger
> one runs out. A beacon's Haste II no longer wipes a Haste I potion with eight minutes left; the potion's time
> runs on underneath and is there again when the beacon's runs out.
>
> <p>Called from patch P6 ({@code asm/HiddenEffectsTransformer}). Each method is 1.15.2's {@code MobEffectInstance}
> code ({@code update}, {@code tick}, {@code tickDownDuration}, the {@code HiddenEffect} tag) over 1.12.2's
> {@code PotionEffect}. Off, every call answers as 1.12.2 does; hidden effects already saved stay in the save and
> wait, but are not used.

### `PlayerTweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/PlayerTweaks.java`

> 1.15's player-side changes: beds setting the respawn point when used, eating in Creative, and the five
> game rules 1.15 added.

### `ShoulderParrots`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/ShoulderParrots.java`

> Called from the patched {@code EntityPlayer.onLivingUpdate} (patch P5, {@code asm/ShoulderRidingTransformer})
> in place of the {@code isRiding()} of its shoulder-drop test: 1.15 keeps parrots on the shoulders of a
> riding player. Falling, water, flying, sleeping and being hurt still drop them, as in both versions.

### `Tweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/Tweaks.java`

> Stream X: 1.15's smaller changes to blocks, items and mobs, each behind its own {@code tweaks} switch.
> The player-facing rules (beds, game rules, Creative eating) are in {@link PlayerTweaks}, the dispensers in
> {@link DispenserTweaks}, the bell in {@link BellRedstone}. The ones that need a bytecode patch
> ({@code docs/PATCHES.md}, P2-P5) have their hooks in {@link CraftingShift}, {@link ElytraStart},
> {@link DispensedFireworks} and {@link ShoulderParrots}; the advancements are {@link AdvancementTweaks}.

### `WorldTweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/WorldTweaks.java`

> Hooks for three of 1.15's smaller changes, each called from its patch (docs/PATCHES.md):
>
> <ul>
>   <li>P7 {@link #portalSearchTop}: an entity coming through a portal finds a portal in the top half of the Nether.</li>
>   <li>P8 {@link #neighbors}: mobs keep away from lava when they find a path, and avoid walking over honey.</li>
>   <li>P9 {@link #killsFarmland}: a block a piston pushes over farmland no longer turns it to dirt.</li>
> </ul>
> Each answers as 1.12.2 does with its switch (or the whole tweaks stream) off.

## com.canoestudio.retrofuturebuzzybees.tweaks.client

### `ElytraClient`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/client/ElytraClient.java`

> Client half of 1.15's elytra start: pressing jump in the air opens the elytra while still rising.
>
> <p>Forge's input event fires in {@code EntityPlayerSP.onLivingUpdate} right after the movement keys are
> read and before vanilla's own elytra test, with the same motion and ground state that test sees. 1.12.2
> sends {@code START_FALL_FLYING} only while falling; this sends it in the other case 1.15 allows
> (rising or level), with 1.15's other conditions: a fresh jump press, not flying, riding or on a ladder, not
> toggling creative flight with the same press, off the ground, not in water, no Levitation and a usable
> elytra. The server accepts it through patch P3.

### `HardcoreDeathScreen`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/client/HardcoreDeathScreen.java`

> 1.15's Hardcore death screen: "Spectate World" and "Title Screen" (1.12.2: "Spectate World" and "Delete World", or
> "Leave Server" on a server). 1.15's Title Screen leaves the world and opens the title screen at once, with no
> question; 1.12.2's second button opened the title screen without leaving the world, and never deleted anything.
> The world is deleted by hand from the world list, as in 1.15.

### `TweaksClient`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/client/TweaksClient.java`

> Client half of the tweaks: closing the death screen once the server has respawned the player
> (doImmediateRespawn). Also registers {@link ElytraClient} (elytra while rising) and {@link HardcoreDeathScreen}
> (1.15's Hardcore buttons). 1.15's splashes and the Sneak and Sprint toggles are Backport Core's since Core 1.4.7.

## com.canoestudio.retrofuturebuzzybees.worldgen

### `Placement115`

`src/main/java/com/canoestudio/retrofuturebuzzybees/worldgen/Placement115.java`

> 1.15's structure placement, for Backport Core's placement table (the newest installed version's numbers
> win), so a world with this mod matches 1.15's seed maps. Every number is 1.15.2's own, read from its
> decompiled code: {@code ChunkGeneratorSettings} for the spacings and separations, each feature's
> {@code getRandomSalt} (or its {@code setLargeFeatureWithSalt} call) for the salts.
>
> <ul>
>   <li>The grids are 1.14's: villages 32/8 (salt 10387312), outposts 32/8 (165745296), the four temples 32/8
>       (14357617 desert pyramid, 14357618 igloo, 14357619 jungle temple, 14357620 witch hut), monument 32/5
>       (10387313) and mansion 80/20 (10387319), both triangular, shipwrecks and ocean ruins 16/8 (165745295,
>       14357621).</li>
>   <li>Every single-biome check reads the block biome at block (9, 0, 9) of the chunk
>       ({@code ChunkGenerator.createStructures}), but 1.15's block biome is a new one: the 3D zoom of the
>       server's {@code BiomeManager} (hashed seed, {@code FuzzyOffsetConstantColumnBiomeZoomer}), which Backport
>       Core switches on for 1.15 and later. So villages and temples near biome edges move again.</li>
>   <li>The biome lists are 1.14's: bamboo jungles have jungle temples, strongholds also go in the mushroom
>       field shore (and the bamboo jungles, above sea level).</li>
> </ul>

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturebuzzybees/ModConfig.java`

- **L206-L206** [Javadoc] → `public static final class Campfire`
  > Mirrors Village &amp; Pillage's own campfire category; Backport Core's campfire reads these without V&amp;P.
- **L236-L236** [Javadoc] → `public static final class EventHandler`
  > Saves edits made in the in-game config screen.

### `RetroFutureBuzzyBees`

`src/main/java/com/canoestudio/retrofuturebuzzybees/RetroFutureBuzzyBees.java`

- **L79-L83** [Javadoc] → `public void serverStarted(FMLServerStartedEvent event)`
  > Starts the headless self-test when a test build asks for one ({@code -Pselftest=<stream>}).
  >
  > <p>Reached by name, so a release jar - which has no test classes - never links against them.

### `BeeFlowers`

`src/main/java/com/canoestudio/retrofuturebuzzybees/api/BeeFlowers.java`

- **L29-L29** [Javadoc] → `private static final String[] FAMILY_FLOWERS`
  > Village & Pillage's 1.14 flowers, by name: the mod is optional.
- **L32-L32** [Javadoc] → `private static final ResourceLocation SWEET_BERRY_BUSH`
  > Village & Pillage's sweet berry bush, grown by bees as 1.15 does.
- **L50-L54** [Javadoc] → `public static void addGrower(Function<IBlockState, IBlockState> grower)`
  > A crop a bee grows to a state of its own choosing: the function answers the state one stage on, or null when
  > it does not grow this one (not its block, or ripe). For crops like 1.20's torchflower crop, whose
  > {@code CropBlock.getStateForAge} gives the flower itself at the last stage.
- **L59-L59** [Javadoc] → `public static boolean isFlower(IBlockState state)`
  > @return true if a bee pollinates this state: small flowers, and tall flowers except a sunflower's stem
- **L90-L93** [Javadoc] → `public static boolean isFlowerItem(ItemStack stack)`
  > @return true if this item breeds and tempts bees: any flower item (1.15's {@code flowers} item tag),
  > wither rose included
- **L128-L131** [Javadoc] → `public static IBlockState grow(IBlockState state)`
  > @return the grown-by-one state if a pollinating bee grows this one (1.15's {@code bee_growables}:
  > crops, melon and pumpkin stems, sweet berry bushes), else null

### `BeeNests`

`src/main/java/com/canoestudio/retrofuturebuzzybees/api/BeeNests.java`

- **L26-L26** [Javadoc] → `public static void addTree(Predicate<IBlockState> log)`
  > A log that can carry a bee nest, as oak and birch do.
- **L31-L31** [Javadoc] → `public static void setBiomeChance(Biome biome, float chance)`
  > Sets a biome's chance per tree (0 to 1), replacing vanilla's or the dictionary's.
- **L36-L36** [Javadoc] → `public static boolean isNestTree(IBlockState state)`
  > @return true for an oak or birch log (any axis), or a log another mod added
- **L50-L50** [Javadoc] → `public static float chance(Biome biome, boolean moddedBiomes)`
  > @return the chance a tree generated in this biome gets a nest

### `BeeSmoke`

`src/main/java/com/canoestudio/retrofuturebuzzybees/api/BeeSmoke.java`

- **L20-L20** [Javadoc] → `private static final ResourceLocation OUR_CAMPFIRE`
  > This mod's identical copy of it, registered when Village &amp; Pillage is absent.
- **L23-L23** [Javadoc] → `private static final AxisAlignedBB COLUMN`
  > 1.15's smoke column: a solid block that fills the middle of the column stops the smoke.
- **L29-L29** [Javadoc] → `public static void addSource(Predicate<IBlockState> source)`
  > Registers another lit campfire-like block.
- **L34-L34** [Javadoc] → `public static boolean isSmokeSource(IBlockState state)`
  > @return true for a lit campfire
- **L53-L57** [Javadoc] → `public static boolean isSmokey(World world, BlockPos hive)`
  > @return true if bees in a hive at this position stay calm: a lit campfire within 5 blocks below whose
  > smoke reaches it (it passes through one solid block only when that block sits right on the campfire),
  > or fire right under the hive

### `BedReachTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/BedReachTransformer.java`

- **L20-L20** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `ElytraStartTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/ElytraStartTransformer.java`

- **L20-L20** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `FireworkAngleTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/FireworkAngleTransformer.java`

- **L23-L23** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test and the dispenser behavior read it.
- **L99-L99** [Javadoc] → `private static boolean straight(AbstractInsnNode from, AbstractInsnNode to)`
  > No jumps, frames or jump targets inside the range, so removing it cannot break control flow.

### `HiddenEffectsTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/HiddenEffectsTransformer.java`

- **L31-L31** [Javadoc] → `public static volatile boolean applied`
  > Set once {@code PotionEffect} has been patched; {@code addPotionEffect} is patched only then.
- **L33-L33** [Javadoc] → `public static volatile boolean appliedAdd`
  > Set once {@code EntityLivingBase.addPotionEffect} has been patched.

### `PistonStickTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/PistonStickTransformer.java`

- **L28-L28** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `ShoulderRidingTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/ShoulderRidingTransformer.java`

- **L18-L18** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `WorkbenchShiftTransformer`

`src/main/java/com/canoestudio/retrofuturebuzzybees/asm/WorkbenchShiftTransformer.java`

- **L19-L19** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.
- **L48-L48** [Javadoc] → `private static boolean range(AbstractInsnNode call, int start, int end)`
  > The call's arguments end with the constants start, end, false.

### `BabyModels`

`src/main/java/com/canoestudio/retrofuturebuzzybees/babies/client/BabyModels.java`

- **L26-L26** [Javadoc] → `public static boolean active()`
  > @return true when babies draw 26.1's models

### `BabyBeeModel`

`src/main/java/com/canoestudio/retrofuturebuzzybees/babies/client/model/BabyBeeModel.java`

- **L12-L12** [Javadoc] → `public final class BabyBeeModel extends BabyModel<EntityBee>`
  > 26.3's {@code BabyBeeModel} with {@code BeeModel.setupAnim}.

### `BeeContent`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/BeeContent.java`

- **L22-L22** [Javadoc] → `public static final int BEE_ENTITY_ID`
  > Entity id 1 of this mod (plan: bees 1-4).
- **L24-L24** [Javadoc] → `public static final String STING_DAMAGE`
  > The damage type: "<player> was stung to death".
- **L102-L102** [Javadoc] → `public static void init()`
  > From the mod's init, after every registry: the dispenser behaviors.

### `BeeDispensing`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/BeeDispensing.java`

- **L70-L70** [Javadoc] → `static ItemStack fill(IBlockSource source, ItemStack empty, ItemStack filled)`
  > 1.15's {@code fillBottle}: a single bottle becomes the filled one; otherwise it goes in the dispenser or out.

### `BlockBeehive`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/BlockBeehive.java`

- **L107-L107** [Javadoc] → `public static int honeyLevel(IBlockAccess world, BlockPos pos)`
  > @return the honey level at a position, 0 if it is not a hive
- **L123-L127** [Javadoc] → `static void bottled(World world, BlockPos pos, EntityPlayer player)`
  > 1.19's {@code BeehiveBlock.use} posts {@code fluid_pickup} from the player when a bottle takes the honey, for
  > Backport Core's sensors (silent unless a backport with game events is installed). Core's click comparison is
  > told, so it doesn't also post the hive's change.
- **L189-L189** [Javadoc] → `public static void dropHoneycomb(World world, BlockPos pos)`
  > 3 honeycombs, dropped at the hive (shears by hand or from a dispenser).
- **L197-L197** [Javadoc] → `public static void takeHoney(World world, IBlockState state, BlockPos pos, @Nullable EntityPlayer player, TileEntityBeehive.Release reason)`
  > Empties the hive's honey and lets the bees out for this reason, setting them on the player if not calm.
- **L213-L213** [Javadoc] → `static void angerNearbyBees(World world, BlockPos pos)`
  > Every bee within 8 blocks (6 up and down) without a target turns on a random nearby player.
- **L258-L258** [Javadoc] → `public ItemStack withContents(@Nullable TileEntityBeehive hive)`
  > @return this block as an item carrying the hive's bees and honey level (Silk Touch, Creative)
- **L270-L270** [Javadoc] → `public void onBlockHarvested(World world, BlockPos pos, IBlockState state, EntityPlayer player)`
  > Creative: a hive with bees or honey drops itself with them, as 1.15.
- **L298-L298** [Javadoc] → `public void onBlockExploded(World world, BlockPos pos, Explosion explosion)`
  > Explosions let the bees out (1.15's TNT, creeper and wither rule).
- **L308-L308** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block neighbor, BlockPos from)`
  > Fire next to the hive throws the bees out (1.15's {@code updatePostPlacement}).
- **L342-L342** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > A full hive drips honey from its underside when the block below leaves room (1.15).

### `EntityBee`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/EntityBee.java`

- **L65-L65** [Javadoc] → `public static final int ANGER_MIN`
  > Anger lasts a random 20-39 seconds (1.16's neutral mobs).
- **L219-L219** [Javadoc] → `public void stopBeingAngry()`
  > 1.16's {@code resetTargets}: calm down completely.
- **L227-L227** [Javadoc] → `private void updateAnger()`
  > 1.16's {@code IAngerable.updateAnger}, once a tick on the server.
- **L289-L289** [Javadoc] → `public void onHoneyDelivered()`
  > Leaving the hive with honey made: the nectar is gone.
- **L295-L295** [Javadoc] → `public void catchUpAfterHive(int ticksInHive)`
  > Time spent in the hive counts toward growing up and the breeding cooldown (1.15).
- **L322-L322** [Javadoc] → `boolean wantsToEnterHive()`
  > 1.15's {@code canEnterHive}: tired, rain, night, or carrying nectar - unless kept out, busy or angry.
- **L336-L336** [Javadoc] → `boolean isWithin(BlockPos pos, int distance)`
  > Block to block, as 1.15's {@code isCloserThan}.
- **L341-L341** [Javadoc] → `boolean isNearCentre(BlockPos pos, double distance)`
  > From the block's middle to the bee itself.
- **L350-L350** [Javadoc] → `void pathRandomlyTowards(BlockPos target)`
  > Heads toward a far position in short random hops (1.15's {@code pathfindRandomlyTowards}).
- **L384-L384** [Javadoc] → `public float getRollAmount(float partialTicks)`
  > @return the roll toward a close target, for the model
- **L575-L575** [Javadoc] → `static final class BeeFlyHelper extends EntityMoveHelper`
  > 1.15's {@code FlyingMovementController(bee, 20, true)}: flies to its target and hovers when idle.
- **L612-L612** [Javadoc] → `static final class BeeLookHelper extends EntityLookHelper`
  > Does not turn to look around while angry (1.15).
- **L633-L633** [Javadoc] → `abstract class PassiveGoal extends EntityAIBase`
  > A goal that never runs while the bee is angry (1.15's {@code PassiveGoal}).
- **L695-L698** [Javadoc] → `final class FlowerTemptGoal extends EntityAIBase`
  > Follows a player holding a flower within 10 blocks, stopping 2.5 away (1.15's {@code TemptGoal} at 1.25
  > speed). Our own: 1.12.2's tempt goal only takes walking mobs.
- **L749-L749** [Javadoc] → `final class LocateHiveGoal extends PassiveGoal`
  > Looks up a hive with room within 20 blocks, every 200 ticks while homeless and wanting home.
- **L797-L797** [Javadoc] → `final class GoToHiveGoal extends PassiveGoal`
  > Flies to its hive: hops while far, a direct path within 16 blocks, gives up on a stuck path.
- **L900-L900** [Javadoc] → `static boolean reaches(Path path, BlockPos pos)`
  > @return true if a path ends at (next to) this block
- **L906-L906** [Javadoc] → `final class GoToKnownFlowerGoal extends PassiveGoal`
  > Goes back to the flower it remembers, after 2400 ticks without nectar.
- **L953-L953** [Javadoc] → `final class GrowCropGoal extends PassiveGoal`
  > With nectar and a hive, about one try in 30 ticks to grow a crop 1-2 blocks below, 10 per load.
- **L979-L979** [Javadoc] → `void growBelow()`
  > One growth attempt: the crop 1, then 2, blocks below the bee.
- **L994-L994** [Javadoc] → `final class PollinateGoal extends PassiveGoal`
  > Finds a flower within 5 blocks, hovers over it for 400 ticks and takes its nectar.
- **L1124-L1124** [Javadoc] → `private BlockPos findFlower(int range)`
  > 1.15's search order: the bee's own level first, outward in rings, then up and down alternately.
- **L1145-L1145** [Javadoc] → `final class WanderGoal extends EntityAIBase`
  > Flies to random air nearby, heading home when more than 22 blocks from its hive.
- **L1181-L1181** [Javadoc] → `static final class HurtByTargetGoal extends EntityAIHurtByTarget`
  > Revenge, calling every bee in range that can see the attacker (1.15's {@code AngerGoal}).
- **L1203-L1203** [Javadoc] → `static final class AngryAtPlayerGoal extends EntityAINearestAttackableTarget<EntityPlayer>`
  > Goes for the player it is angry at (1.15's {@code AttackPlayerGoal}).
- **L1231-L1231** [Javadoc] → `static final class ForgetDeadTargetGoal extends EntityAIBase`
  > Forgets a player it was angry at who died (1.16's {@code ResetAngerGoal}).

### `HiveIndex`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/HiveIndex.java`

- **L55-L55** [Javadoc] → `static synchronized List<BlockPos> near(World world, BlockPos center, int radius)`
  > @return the indexed hives within {@code radius} blocks (any height) of a position

### `TileEntityBeehive`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/TileEntityBeehive.java`

- **L34-L34** [Javadoc] → `public enum Release`
  > Why bees leave: honey made, done resting, or thrown out (broken, harvested, on fire).
- **L63-L63** [Javadoc] → `public void setHoneyLevel(int level)`
  > Sets the honey level, redraws the block and tells comparators.
- **L92-L92** [Javadoc] → `public boolean isSedated()`
  > @return true if bees here are calm: smoke from below (see {@link BeeSmoke#isSmokey})
- **L97-L97** [Javadoc] → `public boolean isNearFire()`
  > @return true if fire touches the hive's 3x3x3 neighborhood, which throws bees out and stops them entering
- **L110-L110** [Javadoc] → `public void addBee(Entity entity, boolean hasNectar)`
  > A bee going in: kept as its saved data, resting 2400 ticks with nectar or 600 without.
- **L138-L138** [Javadoc] → `public void addBeeData(NBTTagCompound data, int ticksInHive, boolean hasNectar)`
  > Adds a bee from saved data (generation, tests).
- **L146-L149** [Javadoc] → `public List<EntityBee> releaseAll(@Nullable EntityPlayer player, IBlockState state, Release reason)`
  > Lets every bee out that can leave, and sets those near the player on them unless the hive is sedated.
  > Emergencies (breaking, harvesting, fire) let them out even at night, in rain and with the front blocked.
- **L176-L176** [Javadoc] → `static boolean isNight(World world)`
  > 1.15's day-cycle test: no night in the Nether or the End, where bees work around the clock.
- **L317-L317** [Javadoc] → `public NBTTagList writeBees()`
  > @return the bees as 1.15 saves them: {@code EntityData}, {@code TicksInHive}, {@code MinOccupationTicks}

### `BeeClient`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/client/BeeClient.java`

- **L29-L29** [Javadoc] → `public static void nectar(World world, double x, double y, double z)`
  > A pollinated bee sheds nectar.
- **L34-L37** [Javadoc] → `public static void hiveDrip(World world, BlockPos pos)`
  > A full hive drips honey (1.15's {@code BeehiveBlock.animateTick}): 70% of display ticks, from under the
  > hive, when the block below is not a full solid top and holds no liquid.
- **L54-L54** [Javadoc] → `public void join(EntityJoinWorldEvent event)`
  > Every bee that appears on the client gets its looping buzz (1.15's {@code BeeSound}).
- **L62-L62** [Javadoc] → `static final class BuzzSound extends MovingSound`
  > The flight buzz, louder and higher with speed; aggressive while angry.

### `RenderBee`

`src/main/java/com/canoestudio/retrofuturebuzzybees/bee/client/RenderBee.java`

- **L12-L12** [Javadoc] → `public class RenderBee extends RenderLiving<EntityBee>`
  > The bee's renderer: shadow 0.4, normal, angry and nectar textures (1.15's).
- **L32-L32** [Javadoc] → `static boolean newBaby(EntityBee bee)`
  > @return true when this bee draws 26.1's baby model (while Game Drops Backport's babies are on)

### `Advancements`

`src/main/java/com/canoestudio/retrofuturebuzzybees/common/Advancements.java`

- **L12-L16** [Javadoc] → `public static boolean grant(EntityPlayerMP player, String path)`
  > Grants every remaining criterion of {@code retrofuturebuzzybees:<path>}.
  >
  > @return true if the player did not have it before
- **L37-L37** [Javadoc] → `public static boolean has(EntityPlayerMP player, String path)`
  > @return true if the player has {@code retrofuturebuzzybees:<path>}

### `Compat`

`src/main/java/com/canoestudio/retrofuturebuzzybees/common/Compat.java`

- **L12-L12** [Javadoc] → `public static void preInit()`
  > Called from the mod's pre-init.

### `Content`

`src/main/java/com/canoestudio/retrofuturebuzzybees/common/Content.java`

- **L21-L21** [Javadoc] → `private static final Map<Item, Map<Integer, String>> ITEM_MODELS`
  > item -> (metadata -> model name under this mod's {@code models/item/}), in registration order
- **L24-L24** [Javadoc] → `private static final List<Block> BLOCKS`
  > Every block registered through here, for the blockstate check.
- **L34-L39** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, @Nullable String tool)`
  > Names and registers a block. Its item, if it has one, is registered separately with
  > {@link #registerBlockItem} in the item event.
  >
  > @param tool the harvest tool ("axe", "pickaxe", "shovel"), or null for none
- **L51-L51** [Javadoc] → `public static ItemBlock registerBlockItem(IForgeRegistry<Item> registry, Block block)`
  > Registers a plain {@link ItemBlock} for a block, with its model at metadata 0.
- **L57-L57** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers a given item for a block, under the block's name, with its model at metadata 0.
- **L68-L68** [Javadoc] → `public static <I extends Item> I item(IForgeRegistry<Item> registry, String name, I item)`
  > Names and registers an item, with its model at metadata 0.
- **L78-L78** [Javadoc] → `public static void model(Item item, int meta, String model)`
  > Asks the client for one more model: {@code models/item/<model>.json} for this metadata.
- **L88-L88** [Javadoc] → `public static Map<Item, Map<Integer, String>> itemModels()`
  > @return every item model request, for the client and the self-test
- **L93-L93** [Javadoc] → `public static List<Block> blocks()`
  > @return every block registered through here
- **L98-L98** [Javadoc] → `private static final List<Block> MULTIPART`
  > Blocks drawn from a multipart-only blockstate: every state maps to the one model name "multipart".
- **L101-L106** [Javadoc] → `public static void multipart(Block block)`
  > Declares that a block's blockstate file is multipart-only.
  >
  > <p>The client then maps every state to one model name instead of one per state - the parts are
  > picked from the state when drawn, so nothing is lost, and a block whose states multiply never asks the model loader for thousands of identical models.

### `Owners`

`src/main/java/com/canoestudio/retrofuturebuzzybees/common/Owners.java`

- **L13-L13** [Javadoc] → `public static final String VILLAGE_AND_PILLAGE`
  > Owns stripped logs and wood, blue ice, sea pickles and the five woods' trapdoors, buttons and plates.
- **L19-L19** [Javadoc] → `public static boolean present(String owner)`
  > @return true if the owning mod is installed, so its block is used and ours is never registered
- **L24-L27** [Javadoc] → `public static Block block(String owner, String name)`
  > @return the block registered under {@code owner:name} if the owner is installed, else ours under
  > this mod's id; null if neither exists (the stream that would register ours is switched off)
- **L35-L35** [Javadoc] → `public static Item item(String owner, String name)`
  > @return the item for {@code name} the same way as {@link #block}, or null
- **L43-L47** [Javadoc] → `public static Item ours(String name)`
  > Looks up another stream's item by name, so streams never link against each other's classes.
  >
  > @return this mod's item {@code name}, or null when its stream is switched off
- **L54-L54** [Javadoc] → `public static Block ourBlock(String name)`
  > As {@link #ours(String)}, for blocks.

### `GolemRepair`

`src/main/java/com/canoestudio/retrofuturebuzzybees/golem/GolemRepair.java`

- **L23-L23** [Javadoc] → `public static final float INGOT_HEAL`
  > Health healed by one iron ingot: four bring a golem from 1 to its full 100.
- **L29-L29** [Javadoc] → `public enum Cracks`
  > 1.15's crack stages: none down to 75% health, then low, medium below 50%, high below 25%.
- **L65-L65** [Javadoc] → `public static void damaged(LivingDamageEvent event)`
  > The crack sound when a hit takes the golem into a new stage.
- **L79-L79** [Javadoc] → `public static void interact(PlayerInteractEvent.EntityInteract event)`
  > An iron ingot heals 25; refused at full health, kept in Creative.
- **L97-L97** [Javadoc] → `public static boolean repair(EntityIronGolem golem, EntityPlayer player, ItemStack ingot)`
  > @return true if the golem was healed (on the client: if it would be)

### `BlockHoney`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/BlockHoney.java`

- **L30-L30** [Javadoc] → `public static final double SPEED_FACTOR`
  > 1.15's speed factor for an entity standing on honey.
- **L32-L32** [Javadoc] → `public static final double JUMP_FACTOR`
  > 1.15's jump factor.
- **L73-L73** [Javadoc] → `public boolean shouldSideBeRendered(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side)`
  > Like glass and slime: no faces between two honey blocks.
- **L121-L121** [Javadoc] → `static boolean isSliding(BlockPos pos, Entity entity)`
  > 1.15's test: in the air, below the top, falling, and touching a side rather than over the middle.
- **L138-L138** [Javadoc] → `private static boolean isOnTop(BlockPos pos, Entity entity)`
  > The entity's own block is this one: 1.15 applies the speed factor of the block an entity is in.
- **L149-L149** [Javadoc] → `static void particles(World world, Entity entity, int count)`
  > The bits of honey 1.15 shows sliding (5) and landing (10), sent to everyone watching.

### `BlockHoneycomb`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/BlockHoneycomb.java`

- **L7-L7** [Javadoc] → `public class BlockHoneycomb extends Block`
  > The honeycomb block: decorative, hardness 0.6, coral block sounds (1.15's values).

### `HoneyContent`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/HoneyContent.java`

- **L35-L35** [Javadoc] → `public static final SoundType HONEY`
  > 1.15's {@code SoundType.HONEY}.
- **L37-L37** [Javadoc] → `public static final SoundType CORAL`
  > 1.13's {@code SoundType.CORAL}, the honeycomb block's.
- **L54-L54** [Javadoc] → `public static boolean on()`
  > @return true if this stream registered its content

### `HoneyEvents`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/HoneyEvents.java`

- **L23-L23** [Javadoc] → `static boolean onHoney(EntityLivingBase entity, boolean bareToo)`
  > @return true if 1.15 would give this entity the honey block's speed and jump factor
- **L51-L51** [Javadoc] → `public static void walk(LivingEvent.LivingUpdateEvent event)`
  > Honey under a carpet or slab slows what walks on it; bare honey does it in its collision method.

### `HoneyPistons`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/HoneyPistons.java`

- **L20-L20** [Javadoc] → `private static final Map<World, List<TileEntityPiston>> MOVING`
  > Each world's honey pistons seen at the start of this tick.
- **L23-L26** [Javadoc] → `private static final java.lang.reflect.Field PROGRESS`
  > The piston's progress, 0 to 1. Read from the field: {@code getProgress(float)} is client-only, and a
  > dedicated server has no such method.
- **L41-L41** [Javadoc] → `public static void before(World world)`
  > Start of a world tick: carry what stands on moving honey, and remember the pistons for {@link #after}.
- **L70-L70** [Javadoc] → `public static void after(World world)`
  > End of a world tick: undo the slime launch the piston gave entities around moving honey.
- **L123-L123** [Javadoc] → `static EnumFacing direction(TileEntityPiston piston)`
  > The way the block itself moves: the piston's facing when extending, the other way when pulled back.
- **L128-L128** [Javadoc] → `private static net.minecraft.util.math.Vec3d offset(TileEntityPiston piston, float progress)`
  > 1.12.2's {@code moveByPositionAndProgress} offset for a progress.

### `PistonStick`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/PistonStick.java`

- **L27-L27** [Javadoc] → `private static int glue(IBlockState state)`
  > The kind of glue a sticky block has: slime, honey, or none of these two (sticks to everything).
- **L39-L39** [Javadoc] → `public static boolean canStick(IBlockState a, IBlockState b)`
  > @return false only for honey against slime (either way round), as 1.15's {@code canStick}
- **L46-L46** [Javadoc] → `public static boolean branch(BlockPistonStructureHelper helper, BlockPos pos, EnumFacing side)`
  > Replaces {@code addBlockLine(pos, side)} in {@code addBranchingBlocks}: a neighbor that cannot stick is left.
- **L66-L69** [Javadoc] → `public static boolean airOrUnstuck(Block block, IBlockState state, IBlockAccess world, BlockPos pos, BlockPistonStructureHelper helper)`
  > Replaces {@code isAir} in the loop collecting what a sticky block pulls behind it: the line also ends where
  > the next block cannot stick to the one in front of it.

### `HoneyClient`

`src/main/java/com/canoestudio/retrofuturebuzzybees/honey/client/HoneyClient.java`

- **L10-L10** [Javadoc] → `public final class HoneyClient`
  > Client half of the honey stream: honey pistons in the client's world, which moves the player.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturebuzzybees/lookfeel/LookAndFeel.java`

- **L17-L17** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides.

### `ToggleMigration`

`src/main/java/com/canoestudio/retrofuturebuzzybees/lookfeel/client/ToggleMigration.java`

- **L20-L20** [Javadoc] → `public static void migrate()`
  > Client pre-init.
- **L35-L35** [Javadoc] → `static boolean migrate(List<String> configLines, String key, CycleOption option)`
  > @return true when {@code key} was on in the old config and the option had no saved value: it is Toggle now
- **L45-L45** [Javadoc] → `public static boolean wasOn(List<String> configLines, String key)`
  > @return true when the Forge config lines have {@code B:<key>=true}

### `FutureMcBees`

`src/main/java/com/canoestudio/retrofuturebuzzybees/migrate/FutureMcBees.java`

- **L43-L43** [Javadoc] → `public static void loaded(ChunkDataEvent.Load event)`
  > After Backport Core's conversion of the same chunk (it runs at normal priority).
- **L83-L83** [Javadoc] → `public static void fillHive(TileEntityBeehive ours, NBTTagCompound theirs)`
  > Copies their hive's bees, honey and flower into ours.
- **L101-L101** [Javadoc] → `static NBTTagCompound asOurBee(NBTTagCompound theirs)`
  > Their bee's saved data as ours: the same vanilla fields and 1.15's own names for the rest.

### `FutureMcPairs`

`src/main/java/com/canoestudio/retrofuturebuzzybees/migrate/FutureMcPairs.java`

- **L24-L24** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.

### `DynamicTreeNests`

`src/main/java/com/canoestudio/retrofuturebuzzybees/nestgen/DynamicTreeNests.java`

- **L19-L19** [Javadoc] → `static final int WEIGHT`
  > After Dynamic Trees' {@code WorldGeneratorTrees} (20).
- **L35-L35** [Javadoc] → `private static Block oakBlock`
  > The trunks' blocks, found once: the nest scan asks this of every block down every column it reads.
- **L47-L47** [Javadoc] → `static boolean isRootySoil(Block block)`
  > Dynamic Trees' rooty dirt (and its grass and podzol looks), sand or water: what its trees stand on.

### `GeneratorNests`

`src/main/java/com/canoestudio/retrofuturebuzzybees/nestgen/GeneratorNests.java`

- **L16-L16** [Javadoc] → `public static boolean scans(World world, @Nullable IChunkGenerator generator)`
  > @return true when the populate scan should look for trunks in a chunk this generator just populated

### `NestGenerator`

`src/main/java/com/canoestudio/retrofuturebuzzybees/nestgen/NestGenerator.java`

- **L42-L42** [Javadoc] → `public static final float SAPLING_CHANCE`
  > 1.15.2's chance for a sapling near flowers.
- **L46-L46** [Javadoc] → `private static final Map<World, List<BlockPos>> PENDING`
  > Saplings that started growing this tick near flowers, per world, with the roll already made.
- **L49-L49** [Javadoc] → `public static Float saplingChanceOverride`
  > Test hook: replaces the sapling chance when set.
- **L78-L83** [Javadoc] → `public static int scan(World world, Random rand, int x0, int z0, boolean always)`
  > Gives every nest-tree trunk in the 16x16 area from (x0, z0) its biome's chance of a nest.
  >
  > @param always true to give every trunk a nest (tests)
  > @return how many nests were placed
- **L88-L91** [Javadoc] → `static int scan(World world, Random rand, int x0, int z0, boolean always, boolean dynamic)`
  > @param dynamic true for Dynamic Trees' trunks (standing on its rooty soil), false for static trees (on dirt or
  >                grass)
- **L109-L109** [Javadoc] → `static BlockPos trunkBase(World world, int x, int z)`
  > @return the lowest log of a nest-tree trunk in this column, standing on dirt or grass (or Dynamic Trees' rooty soil), or null
- **L143-L147** [Javadoc] → `static boolean isTree(World world, BlockPos base)`
  > True when the trunk at {@code base} is a grown tree: at least {@link #MIN_TRUNK} logs with leaves
  > around its top. 1.15 decorates only trees it just generated; 1.12 villages border every farm with
  > single oak logs on dirt and build log corners on houses, and neither has leaves.
- **L168-L168** [Javadoc] → `private static final int MIN_TRUNK`
  > The shortest vanilla oak or birch trunk is 4 logs.
- **L171-L175** [Javadoc] → `public static boolean decorate(World world, Random rand, BlockPos base)`
  > Puts a nest on the trunk standing at {@code base}, as 1.15's decorator.
  >
  > @return true if one was placed
- **L218-L222** [Javadoc] → `static void fullTrunk(World world, BlockPos base, BlockPos log)`
  > A Dynamic Trees trunk (a branch block with a {@code radius}) is often thinner than a block, and a nest beside it
  > would hang in the air: from its base up to the nest, the trunk is made a full log thick, as 1.15's nests sit
  > against a whole log. Dynamic Trees only ever thickens a branch, so it stays that way as the tree grows.
- **L242-L242** [Javadoc] → `private static void fill(World world, Random rand, BlockPos at)`
  > 2-3 bees, each already 0-598 ticks into its rest.
- **L263-L263** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: the sapling event is posted on Forge's terrain-generation bus, not the main one.
- **L299-L299** [Javadoc] → `static boolean hasFlowersNear(World world, BlockPos pos)`
  > 1.15.2's {@code Tree.hasFlowers}: a flower within 2 blocks across and 1 up or down.
- **L316-L316** [Javadoc] → `public static void growPending(World world)`
  > Puts nests on the trees that grew this tick from flowered saplings.

### `AdvancementTweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/AdvancementTweaks.java`

- **L42-L42** [Javadoc] → `private static Advancement twoByTwo`
  > The advancement objects last changed (the manager's current ones once checked).
- **L65-L65** [Javadoc] → `private static Advancement ironBlock`
  > The iron block's recipe advancement last changed: a new object means the manager loaded again.
- **L69-L74** [Javadoc] → `public static int recipeUnlocks(MinecraftServer server)`
  > 1.12.2 unlocks a storage block's recipe (iron, gold, hay, slime, bone...) on holding a stack of 9 of its item;
  > 1.15 (19w46a) on holding one. Every {@code minecraft:recipes/} advancement's inventory criterion that asks for
  > at least 9 of an item is changed in place to ask for any count, so its listeners need nothing new. Returns
  > how many were changed (for the self-test).
- **L112-L112** [Javadoc] → `public static void check(MinecraftServer server)`
  > Changes the loaded advancements if they are new; public for the self-test.
- **L151-L151** [Javadoc] → `private static boolean add(Advancement advancement, String name, ICriterionInstance instance) throws IllegalAccessException`
  > @return true if the criterion was added (false if the advancement already had it)

### `BellRedstone`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/BellRedstone.java`

- **L51-L51** [Javadoc] → `public static int rings()`
  > @return how many bells this has rung since start (the self-test reads it)
- **L56-L56** [Javadoc] → `public static boolean check(World world, BlockPos pos)`
  > Rings the bell if it has just become powered; remembers power so it rings once per rising edge.

### `BugFixes`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/BugFixes.java`

- **L40-L44** [Javadoc] → `public static void horseDied(LivingDeathEvent event)`
  > {@code AbstractHorse.onDeath} drops every stack of its inventory after Forge's death event; 1.15's
  > {@code dropInventory} skips Curse of Vanishing ones. Lowest priority, and not when another mod cancelled the
  > death.
- **L73-L78** [Javadoc] → `public static void loggedOut(PlayerEvent.PlayerLoggedOutEvent event)`
  > 1.12.2's pearl keeps the thrower's player object; once that player logs out it is dead, and the pearl's next
  > tick kills the pearl. Each loaded pearl of the leaving player gets the player's name (1.12.2 writes it only
  > when the pearl is saved) and forgets the object, so it looks the thrower up by name again: no one while they
  > are away (the pearl lands and is gone, as 1.15's does), the new player object once they are back.
- **L109-L112** [Javadoc] → `public static void bucket(FillBucketEvent event)`
  > 1.12.2's {@code ItemBucket.tryPlaceContainedLiquid} breaks any block whose material isn't solid, the end
  > portal's included; 1.15's {@code EndPortalBlock} says a fluid can't replace it, so the bucket does nothing.
- **L130-L130** [Javadoc] → `public static boolean keepsFluidOut(World world, BlockPos pos)`
  > True for the blocks 1.15 won't let a bucket's fluid replace: the end portal.

### `DispensedFireworks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/DispensedFireworks.java`

- **L31-L31** [Javadoc] → `public static void accelerate(EntityFireworkRocket rocket)`
  > From the patched {@code onUpdate}: vanilla's speed-up, except for a rocket shot at an angle.
- **L45-L45** [Javadoc] → `public static NBTTagCompound shot(EntityFireworkRocket rocket)`
  > @return the rocket's launch motion if it was shot at an angle, else null
- **L54-L54** [Javadoc] → `static void register()`
  > Replaces vanilla's dispenser behavior for rockets, unless the patch is missing or another mod replaced it.
- **L82-L82** [Javadoc] → `public static EntityFireworkRocket fire(IBlockSource source, ItemStack stack)`
  > 1.15's dispensed rocket, placed as current Java places it; also used by the self-test.
- **L104-L104** [Javadoc] → `private static void shoot(EntityFireworkRocket rocket, double x, double y, double z, float velocity, float inaccuracy)`
  > 1.15's {@code FireworkRocketEntity.shoot}.

### `DispenserTweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/DispenserTweaks.java`

- **L27-L27** [Javadoc] → `private static final ResourceLocation CORE_CAMPFIRE`
  > Backport Core's (its shared blocks, since 1.5.1).
- **L30-L30** [Javadoc] → `private static final ResourceLocation OUR_CAMPFIRE`
  > This mod's identical copy, registered when Village &amp; Pillage is absent.
- **L102-L106** [Javadoc] → `static void registerBuckets()`
  > 19w35a: a water or lava bucket facing an end portal block can't wash it away; the dispenser throws the bucket
  > out instead, as 1.15's when the liquid can't be placed. Registered once loading is complete: mods such as
  > Fluidlogged API replace the buckets' behaviors in their own init, and this wraps whatever is there last.
- **L129-L129** [Javadoc] → `static IProperty<Boolean> litProperty(IBlockState state)`
  > @return a campfire's {@code lit} property, or null for anything else
- **L144-L144** [Javadoc] → `static ItemStack fill(IBlockSource source, ItemStack empty, ItemStack filled)`
  > 1.15's {@code fillBottle}: a single bottle becomes the filled one; otherwise it goes in the dispenser or out.

### `ElytraStart`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/ElytraStart.java`

- **L17-L17** [Javadoc] → `public static double fallSpeed(EntityPlayerMP player)`
  > @return the speed vanilla compares with 0: "falling" for 1.15's rule, the real one when switched off

### `ExperienceDrops`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/ExperienceDrops.java`

- **L36-L36** [Javadoc] → `private static final Set<EntityLivingBase> DROPPED`
  > Entities whose experience was dropped at death; their end-of-animation drop is cancelled.
- **L70-L70** [Javadoc] → `public static void later(LivingExperienceDropEvent event)`
  > The end-of-animation drop of an entity that already dropped its experience at death.
- **L78-L78** [Javadoc] → `static boolean vanillaDeath(Class<?> type)`
  > @return true if no class between this one and {@code EntityLivingBase} has its own death animation code

### `HiddenEffectHolder`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/HiddenEffectHolder.java`

- **L14-L14** [Javadoc] → `void retrofuturebuzzybees$set(int duration, int amplifier, boolean ambient, boolean particles)`
  > Sets duration, amplifier, ambient and particles at once (1.15.2's {@code setDetailsFrom}, less the potion).

### `HiddenEffects`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/HiddenEffects.java`

- **L34-L40** [Javadoc] → `public static void combine(PotionEffect existing, PotionEffect added, EntityLivingBase entity)`
  > {@code EntityLivingBase.addPotionEffect} calls this instead of {@code existing.combine(added)}.
  >
  > <p>On a client, the effect added is the server's whole new state of it (the server combined already and sent
  > the result), so it is taken as it is, as 1.15.2's client does ({@code forceAddEffect}); 1.12.2's combine would
  > keep a stronger effect the server has just let run out. On the server, 1.15.2's {@code update}.
- **L53-L53** [Javadoc] → `public static boolean update(PotionEffect self, PotionEffect other)`
  > 1.15.2's {@code MobEffectInstance.update}: merges {@code other} into {@code self}.
- **L96-L100** [Javadoc] → `public static int tick(PotionEffect effect, EntityLivingBase entity)`
  > Run first in {@code PotionEffect.onUpdate}: -1 lets 1.12.2's run (no hidden effect, or the setting off), else
  > the answer (1 still going, 0 run out). 1.15.2's {@code tick}: the effect works, every effect in the chain
  > counts down, and when this one reaches 0 the hidden one takes its place, with what time it has left.
- **L125-L128** [Javadoc] → `private static void changed(EntityLivingBase entity, PotionEffect effect, int oldAmplifier)`
  > What 1.15.2's {@code onEffectUpdated(effect, true)} does when the hidden effect comes back: the attribute
  > modifiers follow the new amplifier, the particles are recomputed and a player is told.
- **L147-L150** [Javadoc] → `public static NBTTagCompound write(PotionEffect effect, NBTTagCompound nbt)`
  > Run as {@code PotionEffect.writeCustomPotionEffectToNBT} returns: the hidden effect, if any, under
  > {@code HiddenEffect}, written the same way (so a chain nests), as 1.15.2 saves it.
- **L159-L159** [Javadoc] → `public static PotionEffect read(@Nullable PotionEffect effect, NBTTagCompound nbt)`
  > Run as {@code PotionEffect.readCustomPotionEffectFromNBT} returns: reads {@code HiddenEffect} back.

### `PlayerTweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/PlayerTweaks.java`

- **L57-L57** [Javadoc] → `private static final List<UUID> RESPAWN`
  > Players to respawn next tick (doImmediateRespawn).
- **L65-L68** [Javadoc] → `public static void sleep(PlayerSleepInBedEvent event)`
  > 1.15's {@code trySleep}: in the Overworld, with the bed in reach, the respawn point is set (and said)
  > before it checks the time of day and for monsters, so trying to sleep by day still sets it.
- **L85-L85** [Javadoc] → `private static boolean inReach(EntityPlayer player, BlockPos pos)`
  > Within 3 blocks across and 2 up or down of a bed block, from its middle when on (1.15.2), else its corner.
- **L94-L97** [Javadoc] → `public static boolean bedInRange(EntityPlayer player, BlockPos bed, @Nullable EnumFacing facing)`
  > Replaces {@code EntityPlayer.bedInRange} in {@code trySleep}: either half of the bed, measured from the middle of
  > the block, as 1.15.2's {@code ServerPlayerEntity}; 1.12.2 measures from the block's corner.
- **L102-L105** [Javadoc] → `public static <T extends Entity> List<T> monstersNearBed(World world, Class<? extends T> type, AxisAlignedBB box, @Nullable Predicate<? super T> filter)`
  > Replaces {@code trySleep}'s monster search: 1.12.2 builds the box 8 across and 5 up from the bed block's corner;
  > 1.15.2 from its middle, so the box moves half a block on x and z.
- **L112-L112** [Javadoc] → `static void setSpawn(EntityPlayer player, BlockPos bed)`
  > Sets the bed as the respawn point; "Respawn point set" only when it changed.
- **L124-L127** [Javadoc] → `private static final List<EntityItem> THROWN`
  > New items (age 0) that joined a world this tick: the ones 1.12.2 may then age to despawn in a minute. Forge's
  > toss path drops them without a thrower, so nothing else marks them; the list is emptied every tick.
- **L130-L130** [Javadoc] → `static final int CREATIVE_AGE`
  > 1.12.2's {@code setAgeToCreativeDespawnTime}: 6000 - 1200, one minute left.
- **L141-L145** [Javadoc] → `public static void creativeThrown(TickEvent.ServerTickEvent event)`
  > 19w44a: items thrown out of the Creative inventory last 5 minutes, as any other. 1.12.2's
  > {@code processCreativeInventoryAction} drops the item and then ages it to 4800 of 6000 ticks; that comes after
  > the item joins the world, so this puts the age back at the end of the same tick.
- **L157-L160** [Javadoc] → `static void resetCreativeAge(EntityItem item)`
  > Only a new item (age 0 when it joined) that was then aged to 4800 in the same tick is put back; in vanilla only
  > {@code setAgeToCreativeDespawnTime} does that, and only the Creative drop calls it.
- **L241-L241** [Javadoc] → `public static void attacked(LivingAttackEvent event)`
  > The damage rules apply to players, as 1.15's.
- **L267-L267** [Javadoc] → `public static void tick(TickEvent.ServerTickEvent event)`
  > doImmediateRespawn: the server respawns the player as if they had pressed Respawn.
- **L291-L291** [Javadoc] → `public static void spawn(LivingSpawnEvent.CheckSpawn event)`
  > doInsomnia off: no phantoms (Update Aquatic's, when its spawner goes through Forge's spawn check).

### `Tweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/Tweaks.java`

- **L66-L69** [Javadoc] → `private static final Map<World, Integer> POPULATING`
  > How deep each world is in populating chunks: animals joining then are generation spawns. A depth, not a flag:
  > populating one chunk can populate a neighbor, whose end must not end the outer one.
- **L83-L83** [Javadoc] → `public static void init()`
  > From the mod's init, after every registry (dispenser behaviors wrap the bee stream's).
- **L124-L128** [Javadoc] → `public static void scaffoldingFuel(FurnaceFuelBurnTimeEvent event)`
  > Village &amp; Pillage's scaffolding burns for 50 ticks, as in 1.14; 1.15-pre1 made it 400, two items. Runs
  > after V&amp;P's own fuel handler (setting a burn time cancels the event, hence receiveCanceled), and only
  > raises it, so a pack that made it burn longer keeps that.
- **L144-L150** [Javadoc] → `public static void magmaUnderStepless(LivingEvent.LivingUpdateEvent event)`
  > 1.12.2's {@code Entity.move} calls {@code onEntityWalk} only for entities that make steps, so guardians, elder
  > guardians, squid, silverfish, endermites and bats never take magma damage. 1.15 (19w34a) calls it for anything
  > on the ground that isn't sneaking. This runs the magma block's own {@code onEntityWalk} for those mobs (fire
  > immunity and Frost Walker still protect them), and only for them, so no one is hurt twice. Shulkers are left out
  > as in 1.15. Only magma: the other blocks' walk effects stay as 1.12.2 has them.
- **L173-L173** [Javadoc] → `public static void placed(BlockEvent.PlaceEvent event)`
  > Wet sponge in the Nether: dry at once, with a hiss and a puff (1.15's {@code WetSpongeBlock}).
- **L209-L209** [Javadoc] → `public static void facePendingRails(World world)`
  > Turns the rails placed in this world this tick (also called by the self-test).
- **L227-L227** [Javadoc] → `static void faceRail(World world, BlockPos pos, EnumFacing facing)`
  > A straight rail that connected to nothing turns to run the way the player looked (1.15).
- **L249-L249** [Javadoc] → `public static void drops(BlockEvent.HarvestDropsEvent event)`
  > Large ferns drop wheat seeds 1 in 8, like tall grass (1.15).
- **L263-L263** [Javadoc] → `public static void spawnEgg(PlayerInteractEvent.EntityInteract event)`
  > A zombie-kind's spawn egg on an adult of its kind makes a baby (1.15).
- **L309-L309** [Javadoc] → `public static void joined(EntityJoinWorldEvent event)`
  > Animals spawned with a new chunk are sometimes babies (1.15's group spawns): 5% or 10% by kind; ocelots too, as {@link #naturalOcelot} has them in the regular cycle.
- **L325-L330** [Javadoc] → `/** After every mod's post-init. */ public static void loadComplete()`
  > Ocelots as minecraft.wiki describes current Java: groups of 1 to 3 where a biome lists them (1.12.2's jungle
  > says 1 to 1), and 5% babies (1.15-pre4 put ocelots with the other baby animals). Run in post-init so biome mods
  > have added their spawns. 1.12.2's regular spawn cycle sizes its packs itself; the counts matter to anything
  > that reads them, such as chunk generation.
- **L331-L331** [Javadoc] → `public static void loadComplete()`
  > After every mod's post-init.
- **L353-L356** [Javadoc] → `public static void naturalOcelot(LivingSpawnEvent.SpecialSpawn event)`
  > The regular spawn cycle (not chunk generation, which {@link #joined} covers, and not spawners): an ocelot is a
  > baby 5% of the time. Forge's special-spawn event comes before {@code onInitialSpawn}, which keeps the age.

### `WorldTweaks`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/WorldTweaks.java`

- **L26-L31** [Javadoc] → `public static int portalSearchTop(World world)`
  > {@code Teleporter.placeInExistingPortal} searches each column from {@code world.getActualHeight() - 1} down; this
  > replaces that height. The Nether's actual height is 128, so 1.12.2 never finds a portal built above y 128 there
  > and builds a new one. 1.15 finds them (its portal search covers the whole world height), so the search starts at
  > the top of the world.
- **L42-L47** [Javadoc] → `static final PathNodeType HONEY`
  > A node on a honey block (19w41a): 1.15's {@code WalkNodeProcessor} gives a node over honey its own type,
  > {@code STICKY_HONEY}, which costs a mob 8 to step on and skips the neighbor check. 1.12.2 has no such type, and
  > DANGER_OTHER costs the same 8 and is just as passable, so mobs go round honey where they can. Honey is a 1.15
  > block, so there is no 1.12.2 behavior to keep and no switch.
- **L50-L56** [Javadoc] → `public static PathNodeType neighbors(IBlockAccess world, int x, int y, int z, PathNodeType type, @Nullable EntityLiving entity)`
  > Run first in {@code WalkNodeProcessor.checkNeighborBlocks}; null lets 1.12.2's run. 1.15's
  > {@code checkNeighbourBlocks}: a walkable node next to cactus, fire or lava is a danger, and 1.15 looks at the
  > 26 blocks around (above and below too), not only the 8 at the same height, and counts lava with fire. A danger
  > costs a mob 8 to cross, so paths keep a block away from lava where they can. Forge's own path types of modded
  > blocks count as in 1.12.2.
- **L97-L101** [Javadoc] → `public static boolean killsFarmland(IBlockState above)`
  > {@code BlockFarmland}'s two "is the block above solid" checks (on a neighbor change and when placed) ask this
  > instead. 1.15's farmland also survives a block being moved over it by a piston (the moving block, solid in
  > 1.12.2, turned it to dirt on its way), so blocks that can be placed on farmland can be pushed onto it too.

### `ElytraClient`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/client/ElytraClient.java`

- **L24-L24** [Javadoc] → `private boolean wasJumping`
  > Was jump held at the last input update (vanilla's own {@code flag}, including auto-jump).

### `HardcoreDeathScreen`

`src/main/java/com/canoestudio/retrofuturebuzzybees/tweaks/client/HardcoreDeathScreen.java`

- **L16-L16** [Javadoc] → `static final int SECOND_BUTTON`
  > The second button of 1.12.2's death screen.

### `Placement115`

`src/main/java/com/canoestudio/retrofuturebuzzybees/worldgen/Placement115.java`

- **L12-L12** [Javadoc] → `public static void register()`
  > Pre-init.


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

