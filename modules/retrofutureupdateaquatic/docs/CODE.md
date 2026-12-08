# RetroFuture+ Update Aquatic 代码注释

- 模块：`retrofutureupdateaquatic`
- modid：`retrofutureupdateaquatic`
- 版本：`1.5.0`
- CoreMod 插件：`com.canoestudio.retrofutureupdateaquatic.asm.RetroFutureUpdateAquaticPlugin`
- Java 文件：251，有类级注释：226，注释字符：153458
- 加载依赖：`required-after:retrofuturecore@[1.7.0,)`
- 资源：assets 文件 757，data 文件 0，内置包目录 无

## 模块主类

`src/main/java/com/canoestudio/retrofutureupdateaquatic/RetroFutureUpdateAquatic.java`

> RetroFuture Update Aquatic: Minecraft 1.13's oceans, ocean mobs and their items for 1.12.2.
>
> <h2>Layout</h2>
> One package per stream of content (see {@code docs/PLAN.md}): each registers its own blocks, items,
> entities and sounds from its own {@code @Mod.EventBusSubscriber} class, behind its own config
> category's {@code enabled} switch. {@code common} holds what several streams share. This class only
> calls each stream's lifecycle hooks, one line per stream.
>
> <h2>Behavior source</h2>
> Current Java Edition as minecraft.wiki describes it, with 1.14.4's decompiled code for the numbers the
> wiki leaves out. Where today's game differs from 1.13, today's wins.

## 内容流

| 类 | 路径 | 首行注释 |
| --- | --- | --- |
| `BlocksContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlocksContent.java` | Stream X: 1.13's smaller blocks and items. |
| `BubbleContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleContent.java` | Bubble columns: the block, its four sounds and the generator that starts columns in new chunks. |
| `Content` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/common/Content.java` | The one way every stream names and registers its blocks and items. |
| `ConduitContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/ConduitContent.java` | The conduit, Conduit Power, the nautilus shell and the heart of the sea. |
| `CoralContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/CoralContent.java` | Coral: for each of the five kinds, living and dead, a coral block, a coral, a coral fan and a wall fan - |
| `DolphinContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinContent.java` | Dolphins and Dolphin's Grace. |
| `FishContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishContent.java` | Fish: cod, salmon, pufferfish and tropical fish as mobs (entity ids 1-4 of this stream's 1-9), their |
| `KelpContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/KelpContent.java` | Kelp, dried kelp, the dried kelp block and seagrass. |
| `MechanicsContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/MechanicsContent.java` | 1.13's changes to how existing things behave ({@code mechanics} settings). Most of them are patches |
| `MobsContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/MobsContent.java` | 1.13's changes to mobs 1.12.2 already has. Nothing new is registered but seven sound events; everything |
| `OceanContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanContent.java` | 1.13's ocean biomes: warm, lukewarm, cold and frozen oceans and the deep lukewarm, deep cold and deep |
| `PhantomContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/PhantomContent.java` | Phantoms, the phantom membrane and Slow Falling. |
| `StructureContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/StructureContent.java` | 1.13's ocean structures: shipwrecks, ocean ruins and buried treasure, their loot, and the buried |
| `SwimContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/swim/SwimContent.java` | Swimming and crawling (1.13's swimming, 1.14's crawling): this mod's switches for RetroFutureCore's rules. Core owns |
| `TridentContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/TridentContent.java` | The trident, its four enchantments, the thrown trident and the drowned. |
| `TurtleContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleContent.java` | Turtles, turtle eggs, scutes, the turtle shell and the Potion of the Turtle Master. |
| `WaterContent` | `src/main/java/com/canoestudio/retrofutureupdateaquatic/water/WaterContent.java` | How water looks and feels, as 1.13 changed it. Nothing here is a block or an item: it is the water's |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofutureupdateaquatic` | 2 |
| `com.canoestudio.retrofutureupdateaquatic.asm` | 13 |
| `com.canoestudio.retrofutureupdateaquatic.babies.client` | 1 |
| `com.canoestudio.retrofutureupdateaquatic.babies.client.model` | 1 |
| `com.canoestudio.retrofutureupdateaquatic.blocks` | 14 |
| `com.canoestudio.retrofutureupdateaquatic.blocks.client` | 5 |
| `com.canoestudio.retrofutureupdateaquatic.bubble` | 7 |
| `com.canoestudio.retrofutureupdateaquatic.bubble.client` | 5 |
| `com.canoestudio.retrofutureupdateaquatic.client` | 1 |
| `com.canoestudio.retrofutureupdateaquatic.common` | 12 |
| `com.canoestudio.retrofutureupdateaquatic.common.fluidlogged` | 1 |
| `com.canoestudio.retrofutureupdateaquatic.compat` | 3 |
| `com.canoestudio.retrofutureupdateaquatic.compat.crafttweaker` | 1 |
| `com.canoestudio.retrofutureupdateaquatic.conduit` | 5 |
| `com.canoestudio.retrofutureupdateaquatic.conduit.client` | 3 |
| `com.canoestudio.retrofutureupdateaquatic.coral` | 8 |
| `com.canoestudio.retrofutureupdateaquatic.dolphin` | 17 |
| `com.canoestudio.retrofutureupdateaquatic.dolphin.client` | 4 |
| `com.canoestudio.retrofutureupdateaquatic.fish` | 16 |
| `com.canoestudio.retrofutureupdateaquatic.fish.client` | 8 |
| `com.canoestudio.retrofutureupdateaquatic.kelp` | 5 |
| `com.canoestudio.retrofutureupdateaquatic.lookfeel` | 1 |
| `com.canoestudio.retrofutureupdateaquatic.lookfeel.client` | 3 |
| `com.canoestudio.retrofutureupdateaquatic.mechanics` | 14 |
| `com.canoestudio.retrofutureupdateaquatic.mechanics.client` | 5 |
| `com.canoestudio.retrofutureupdateaquatic.mobs` | 8 |
| `com.canoestudio.retrofutureupdateaquatic.mobs.client` | 2 |
| `com.canoestudio.retrofutureupdateaquatic.network` | 1 |
| `com.canoestudio.retrofutureupdateaquatic.ocean` | 11 |
| `com.canoestudio.retrofutureupdateaquatic.phantom` | 6 |
| `com.canoestudio.retrofutureupdateaquatic.phantom.client` | 3 |
| `com.canoestudio.retrofutureupdateaquatic.structure` | 10 |
| `com.canoestudio.retrofutureupdateaquatic.swim` | 3 |
| `com.canoestudio.retrofutureupdateaquatic.swim.client` | 1 |
| `com.canoestudio.retrofutureupdateaquatic.trident` | 13 |
| `com.canoestudio.retrofutureupdateaquatic.trident.client` | 12 |
| `com.canoestudio.retrofutureupdateaquatic.turtle` | 13 |
| `com.canoestudio.retrofutureupdateaquatic.turtle.client` | 3 |
| `com.canoestudio.retrofutureupdateaquatic.water` | 6 |
| `com.canoestudio.retrofutureupdateaquatic.water.client` | 4 |

## com.canoestudio.retrofutureupdateaquatic

### `ModConfig`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ModConfig.java`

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

## com.canoestudio.retrofutureupdateaquatic.asm

### `CactusSignPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/CactusSignPatch.java`

> Signs and banners can be placed beside a cactus, which then breaks (1.13, 17w47a).
>
> <p>1.12.2's {@code BlockSign.canPlaceBlockAt} and {@code BlockBanner.canPlaceBlockAt} refuse a spot with a cactus
> beside it ({@code hasInvalidNeighbor}). The boolean that call returns goes through
> {@code MechanicsHooks.cactusBeside(boolean)}, which answers false while the setting is on. Nothing else changes:
> the sign or banner is placed, its neighbor update reaches the cactus, and 1.12.2's cactus breaks beside a solid
> block (a sign's and a banner's material, wood, is solid), as 1.13's does.

### `ChestPairingPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/ChestPairingPatch.java`

> P11: chests pair by a stored pairing, as 1.13's do (hooks: {@code mechanics/ChestPairing}). Each method that 1.12.2
> pairs chests in starts with {@code if (ChestPairing.handles(this)) return ChestPairing.<hook>(...);}, so with the
> setting off, or for another mod's chest subclass, 1.12.2's own code runs:
>
> <ul>
>   <li>{@code BlockChest}: {@code getStateForPlacement}, {@code onBlockPlacedBy}, {@code canPlaceBlockAt},
>       {@code getContainer} (inventories, hoppers, comparators), {@code getBoundingBox}; {@code onBlockAdded} returns
>       at once (1.12.2 turned neighbor chests to line up); {@code breakBlock} first calls {@code ChestPairing.broken}.</li>
>   <li>{@code TileEntityChest}: {@code getAdjacentChest} (which fills the {@code adjacentChest*} fields the renderer, the
>       lid and other mods read); and two methods are added, {@code getUpdatePacket} and {@code onDataPacket}, which send
>       the pairing to clients when it changes.</li>
>   <li>Forge's {@code VanillaDoubleChestItemHandler.get} (the chest's item handler capability).</li>
> </ul>
> Each head adds one branch, with its frame (the method's starting frame).

### `CreativeSleepPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/CreativeSleepPatch.java`

> Players in Creative can sleep with monsters nearby (1.13, 18w20a).
>
> <p>In {@code EntityPlayer.trySleep}, the one {@code List.isEmpty()} call (the monsters near the bed) becomes
> {@code MechanicsHooks.noMonstersNear(list, this)}: true for an empty list, or for a player in Creative while the
> setting is on. Nothing else in the method changes.

### `FurnaceXpPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/FurnaceXpPatch.java`

> P12: furnaces keep the experience of what they smelt (hooks: {@code mechanics/FurnaceXp}).
>
> <ul>
>   <li>{@code TileEntityFurnace.smeltItem}: its one {@code ItemStack.shrink(int)} (the input, after the result went
>       into the output) becomes {@code FurnaceXp.smelted(stack, amount, this)}, which records the result and then
>       shrinks.</li>
>   <li>{@code SlotFurnaceOutput.onCrafting(ItemStack)}: its one {@code FurnaceRecipes.getSmeltingExperience(stack)}
>       becomes {@code FurnaceXp.slotExperience(recipes, stack, this, this.player)}, which gives the stored
>       experience and answers 0 for vanilla's furnace.</li>
>   <li>{@code BlockFurnace.breakBlock}: after its one {@code InventoryHelper.dropInventoryItems} (skipped while the
>       furnace only lights or goes out), {@code FurnaceXp.broken(world, pos)}.</li>
> </ul>
> No branch is added. Each part is skipped on its own if its call is not found exactly once.

### `LeafDecayPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/LeafDecayPatch.java`

> Leaves stay up to 6 blocks from a log (1.13; 1.12.2: 4). Two classes:
>
> <ul>
>   <li>{@code BlockLeaves.updateTick} starts with
>       {@code if (MechanicsHooks.leavesTick(this, world, pos, state)) return;}. The hook runs 1.12.2's check with
>       1.13's range and answers true, or false (setting off) to let vanilla's run. Every leaves block that
>       extends {@code BlockLeaves} and keeps its {@code updateTick} (vanilla's, most mods') gets it.</li>
>   <li>{@code BlockLog.breakBlock} starts with {@code MechanicsHooks.logBroken(world, pos)}, which marks the
>       leaves up to 6 blocks around to check (vanilla's marking, 4 around, follows).</li>
> </ul>
> The one branch added is at the head of {@code updateTick}, with its frame (the method's starting frame).

### `PumpkinGolemPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/PumpkinGolemPatch.java`

> The plain pumpkin no longer builds snow golems or iron golems (1.13: only a carved pumpkin or a jack
> o'lantern does), whoever places it: a player, another mod, a command.
>
> <p>{@code BlockPumpkin.trySpawnGolem} (private, run by {@code onBlockAdded}) builds a golem when one of
> its two patterns matches. Its two {@code BlockPattern.match(World, BlockPos)} calls become calls to
> {@code BlocksHooks.golemMatch(pattern, world, pos, this)}, which gives no match for the plain pumpkin
> and vanilla's match for every other {@code BlockPumpkin} (the carved pumpkin, the jack o'lantern,
> subclasses). Nothing else in the method changes.

### `PumpkinHeadPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/PumpkinHeadPatch.java`

> The plain pumpkin is no longer worn (1.13 moved wearing to the carved pumpkin).
>
> <p>{@code EntityLiving.getSlotForItemStack} sends the pumpkin's item to the head slot by naming
> {@code Blocks.PUMPKIN}, and everything that puts an item on a head asks it: the inventory's helmet slot,
> shift-clicking into it, dispensers, armor stands, mobs picking items up. The one read of
> {@code Blocks.PUMPKIN} there becomes a call to {@code BlocksHooks.wornPumpkin()}, which answers the carved
> pumpkin while this mod's blocks are on (and {@code Blocks.PUMPKIN} when they are off). The carved
> pumpkin's own item already names the head slot, so it never gets that far; the plain pumpkin falls
> through to vanilla's "main hand".

### `RetroFutureUpdateAquaticPlugin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/RetroFutureUpdateAquaticPlugin.java`

> This mod's own small bytecode patches, each one class here and one section of {@code docs/PATCHES.md}.
> Used only where vanilla parity needs a change no event or override can make.
>
> <ul>
>   <li>{@link PumpkinHeadPatch}: the plain pumpkin is no longer worn on the head.</li>
>   <li>{@link PumpkinGolemPatch}: the plain pumpkin no longer builds golems, however it is placed.</li>
>   <li>{@link WoodPickBlockPatch}: middle-clicking 1.13's wood (a bark log) picks the wood item.</li>
>   <li>{@link LeafDecayPatch}: leaves stay up to 6 blocks from a log (1.12.2: 4).</li>
>   <li>{@link CactusSignPatch}: signs and banners can be placed beside a cactus, which breaks it.</li>
>   <li>{@link SwampHutPotPatch}: the witch hut's flower pot holds a red mushroom.</li>
>   <li>{@link CreativeSleepPatch}: players in Creative sleep with monsters nearby.</li>
>   <li>{@link ChestPairingPatch}: chests pair by a stored pairing, as 1.13's do.</li>
>   <li>{@link FurnaceXpPatch}: furnaces keep the experience of what they smelt.</li>
>   <li>{@link SmallMechanicsPatch}: tools break on their last use, mobs do not steer minecarts, levers that are on
>       give off particles.</li>
>   <li>{@link ShaderWaterPatch}: with OptiFine shaders, the water surface drawn without Fluidlogged API carries
>       water's block id.</li>
> The village biome point and the strongholds' and spawn point's biome search (1.0.0's P4 and P5) are
> RetroFutureCore's patches P9 and P8 since Core 1.1.0, shared by every backport of 1.13 and later; Biome Blend
> (1.0.1's P6) is Core's P68 since Core 1.4.7.
> </ul>
> Sorted after FML's deobfuscation (index 1001), so a release sees SRG member names and the development
> environment MCP names; every patch matches both. Each patch changes only the instructions it names, finds
> them by owner, name and descriptor (not by position), does nothing if they are not there (so running
> twice changes nothing more), adds no branch, and is written with {@code COMPUTE_MAXS} only, so it loads
> no class while transforming one. That keeps it out of the way of other transformers (Fluidlogged API's
> patch none of these methods).

### `ShaderWaterPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/ShaderWaterPatch.java`

> OptiFine shader packs: the water surface kelp, seagrass, coral, bubble columns and the conduit draw without
> Fluidlogged API carries water's block id.
>
> <p>OptiFine's {@code net.optifine.shaders.SVertexBuilder.pushEntity(IBlockState, BlockPos, IBlockAccess,
> BufferBuilder)} tags the vertices a block draws with the id of the state it is given. At its head the state goes
> through {@code water.client.ShaderWater.shaderBlockState}, which answers vanilla water for such a block in the
> translucent layer and the state itself otherwise. Without OptiFine the class never loads and nothing changes.

### `SmallMechanicsPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/SmallMechanicsPatch.java`

> Four small patches (docs/PATCHES.md P13 to P16), each skipped on its own when its instruction is not
> found exactly once:
>
> <ul>
>   <li>P13 {@code ItemStack.attemptDamageItem}: its one {@code getMaxDamage()} becomes
>       {@code MechanicsHooks.breakAbove(this)}, so an item breaks on the use that brings it to its durability.</li>
>   <li>P14 {@code EntityMinecart.moveAlongTrack}: its one {@code instanceof EntityLivingBase} (the passenger who
>       pushes a still cart) becomes {@code MechanicsHooks.steersCart(passenger)}: players only.</li>
>   <li>P15 {@code BlockLever}: gets a {@code randomDisplayTick} calling {@code mechanics/client/LeverParticles}
>       (client only; the method runs only on a client, so a server never loads that class).</li>
>   <li>P16 {@code ItemMap.updateMapData}: its one {@code Chunk.getHeightValue(int, int)} becomes
>       {@code MechanicsHooks.mapHeight(chunk, x, z)}: maps show the highest block.</li>
> </ul>

### `SwampHutPotPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/SwampHutPotPatch.java`

> The witch hut's flower pot holds a red mushroom (1.13, 17w47a).
>
> <p>1.12.2's {@code ComponentScatteredFeaturePieces.SwampHut.addComponentParts} places
> {@code FLOWER_POT.withProperty(CONTENTS, MUSHROOM_RED)}, but a pot's plant lives in its tile entity (the property is
> only the drawn state), so the pot is empty. Right after the {@code setBlockState} call that follows
> {@code Blocks.FLOWER_POT}, this adds {@code MechanicsHooks.swampHutPot(this, world, box)}, which puts a red
> mushroom in the hut's empty pots.

### `WoodPickBlockPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/WoodPickBlockPatch.java`

> Middle-clicking 1.13's wood picks the wood item, not the log.
>
> <p>This mod's wood is vanilla's bark log ({@code axis=none}) with an item of its own; vanilla's pick
> ({@code Block.getPickBlock}, Forge's) gives the log's item. {@code BlockLog} gets an override of
> {@code getPickBlock} that asks vanilla first and passes the answer through
> {@code BlocksHooks.pickBlock(this, state, answer)}:
> <pre>
>     public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player) {
>         return BlocksHooks.pickBlock(this, state, super.getPickBlock(state, target, world, pos, player));
>     }
> </pre>
> The hook changes the answer only for vanilla's two log blocks in the bark state. {@code getPickBlock} is
> Forge's own method, so it has one name everywhere. If {@code BlockLog} already has one (another patch),
> nothing is added.

无类级注释：`Patches`

## com.canoestudio.retrofutureupdateaquatic.babies.client

### `BabyModels`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/babies/client/BabyModels.java`

> Whether babies draw 26.1's baby models (the redrawn turtle) or this mod's 1.13 one.
>
> <p>26.1 belongs to Game Drops Backport, so the new babies come with it: while it is installed they follow its own
> {@code babies.enabled} and {@code babies.babyModels} settings, read every frame so its config screen applies at once.
> Without it they show only when Core's look reaches 26.1 (a later 26.x backport).

## com.canoestudio.retrofutureupdateaquatic.babies.client.model

无类级注释：`BabyTurtleModel`

## com.canoestudio.retrofutureupdateaquatic.blocks

### `BlockCarvedPumpkin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlockCarvedPumpkin.java`

> 1.13's carved pumpkin: what shears make of a pumpkin, and what golems and jack o'lanterns now need.
>
> <h2>Vanilla's pumpkin, with the face</h2>
> 1.12.2's {@link BlockPumpkin} already is 1.13's carved pumpkin in all but name: four facings, the face
> drawn on the front, golem building in {@code onBlockAdded}. It looks its golem patterns up through
> protected methods, so this class only answers those with patterns whose head is a carved pumpkin or a
> jack o'lantern (1.14.4's {@code CarvedPumpkinBlock.IS_PUMPKIN}); the spawning itself is vanilla's.
>
> <p>Strength from 1.14.4: gourd material, hardness 1, wood sounds, adobe on maps (the defaults of
> {@code BlockPumpkin}). Unlike 1.12.2's pumpkin it needs nothing under it (1.13), and it does not tick.

### `BlockPrismarineSlab`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlockPrismarineSlab.java`

> One of 1.13's prismarine slabs, in 1.12.2's two-block form (the family's slab pattern, as Village &amp;
> Pillage's building slabs).
>
> <h2>Two blocks per slab</h2>
> 1.12.2 has no {@code type=double} slab state: a slab and the full block two of them make are separate
> blocks, and {@link net.minecraft.item.ItemSlab} swaps one for the other when a second slab is placed on
> the first. So each slab registers {@link Half} and {@link Double}; the double has no item and drops two
> halves, as vanilla's do.
>
> <h2>The one-value variant</h2>
> {@link BlockSlab} insists on a variant property ({@code ItemSlab} compares it before joining two slabs),
> so these have one with a single value, {@code variant=default}. The blockstate files list it.
>
> <p>{@link #isDouble()} is answered by the subclass rather than read from a field, because
> {@code BlockSlab}'s constructor calls it before any field of this class is assigned.

### `BlockPrismarineStairs`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlockPrismarineStairs.java`

> One of 1.13's prismarine stairs.
>
> <p>Vanilla's {@link BlockStairs} already does everything - corners, upside-down placement, copying its
> strength, sound and map color from the block it is made of - and only hides its constructor. This
> exists to open it.
>
> <p>Waterloggable, as every 1.13 stair: a water source only (RetroFutureCore's rules, before Fluidlogged API's
> built-in list, which would also let in lava and flowing water).

### `BlocksContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlocksContent.java`

> Stream X: 1.13's smaller blocks and items.
>
> <ul>
>   <li>Prismarine, prismarine brick and dark prismarine stairs and slabs ({@link BlockPrismarineStairs},
>       {@link BlockPrismarineSlab}), 4 stairs from 6 blocks and 6 slabs from 3; a 1.14 stonecutter that
>       reads crafting recipes cuts them on its own.</li>
>   <li>The carved pumpkin ({@link BlockCarvedPumpkin}), carved with shears ({@link PumpkinCarving});
>       jack o'lanterns are made from it, golems built with it, dispensers place it on a golem's body
>       or put it on a head, and it is what calms endermen ({@link EndermanStare}); the plain pumpkin
>       loses its face (client), its golems and its place on the head ({@link BlocksHooks}, patched
>       in by package {@code asm}).</li>
>   <li>Wood ({@link ItemWood}): 4 logs make 3, as vanilla's hidden all-bark log; 4 planks, charcoal,
>       fuel and {@code logWood} like a log.</li>
>   <li>Packed ice from 9 ice; the undyed shulker box
>       ({@link BlockUndyedShulkerBox}), washed out of a dyed one in a cauldron ({@link BlocksEvents}).</li>
> </ul>
> Off ({@code blocks.enabled}), nothing is registered and every handler in this package does nothing.

### `BlocksEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlocksEvents.java`

> The stream's smaller event handlers: washing shulker boxes, wood
> dropping itself, and wood as fuel.

### `BlocksHooks`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlocksHooks.java`

> What this stream's patches to vanilla's classes call (package {@code asm}, see {@code docs/PATCHES.md}).
> Each answers as vanilla 1.12.2 does when the stream is off.

### `BlockUndyedShulkerBox`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlockUndyedShulkerBox.java`

> 1.13's undyed shulker box ({@code shulker_box}): what two shells and a chest make now, and what a
> cauldron washes a dyed one back into.
>
> <h2>A shulker box in every way but the color</h2>
> It is vanilla's {@link BlockShulkerBox}, so everything that box does - the inventory, opening, keeping
> its contents when broken, the tooltip, comparators, pistons, dyeing with any dye - comes from vanilla
> code. 1.12.2's box must have a dye color, and vanilla's code looks colors up in arrays, so this one
> reports purple, the color 1.12.2's recipe gave; its own tile entity class
> ({@link TileEntityUndyedShulkerBox}) is what lets the client draw it with 1.13's undyed texture.
>
> <p>Strength from 1.12.2's boxes (hardness 2, stone sounds); purple on maps, as 1.14's
> {@code Material.SHULKER}.

### `EndermanStare`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/EndermanStare.java`

> Endermen are calmed by a carved pumpkin on a player's head, not a plain one (1.13).
>
> <h2>Why the task is replaced</h2>
> 1.12.2's stare check, {@code EntityEnderman.shouldAttackPlayer}, is private and names
> {@code Blocks.PUMPKIN}, and the only thing that calls it is the enderman's own private target task,
> {@code EntityEnderman.AIFindPlayer}. So that task is swapped for {@link FindPlayer}, a port of 1.14.4's
> {@code EndermanEntity.FindPlayerGoal} with 1.14.4's {@code shouldAttackPlayer}, which asks for the
> carved pumpkin. The rest of the enderman (its other tasks, teleporting, screaming, block carrying) is
> vanilla's; teleporting goes through its own protected methods, so a subclass that overrides them is
> still asked.
>
> <h2>When</h2>
> On {@link EntityJoinWorldEvent}, server side, for any {@link EntityEnderman} (another mod's subclass
> included) whose target tasks still hold vanilla's task: an entity that is joining a world is not
> running its tasks, so its list can be edited there. The list is rebuilt in its own order with the one
> task swapped, so the tasks run in the order vanilla gave them. A task another mod put there instead is
> left alone.

### `ItemCarvedPumpkin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/ItemCarvedPumpkin.java`

> The carved pumpkin's item: placed as a block, and worn on the head (1.13 moved wearing from the pumpkin
> to the carved pumpkin), with the pumpkin blur over the screen while worn.

### `ItemWood`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/ItemWood.java`

> 1.13's wood ({@code oak_wood} and the rest): the bark-on-every-side log, as an item.
>
> <h2>1.12.2 already has the block</h2>
> Vanilla's logs have a hidden {@code axis=none} state, bark on all six faces, drawn by vanilla's own
> {@code oak_bark} models and reachable only by commands. That state is 1.13's wood, so this item places
> it rather than adding a block: worlds keep vanilla's block, other mods see a vanilla log, and stripping
> it already gives stripped wood.
>
> <h2>Not an ItemBlock</h2>
> An {@code ItemBlock} for vanilla's log would replace the log's own item in the block-to-item map, so this
> is a plain item that places the state the way {@code ItemBlock.onItemUse} does (same checks, sound,
> advancement trigger). Breaking the block gives this item back ({@link BlocksEvents#harvestDrops}), and
> picking it with the middle button gives this item too ({@link BlocksHooks#pickBlock}, patched into
> {@code BlockLog}).

### `Placement`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/Placement.java`

> Placing an item block the way vanilla's item would, for the cases where vanilla's item would refuse or
> would do too much. Used by {@link PlacementRules}.
>
> <h2>Same steps as vanilla's</h2>
> A right-click this class takes over is first offered to the clicked block, exactly as
> {@code PlayerInteractionManager.processRightClickBlock} does (so a chest still opens when clicked with a
> pumpkin), and the placement then follows {@code ItemBlock.onItemUse} inside the same block-snapshot
> capture as {@code ForgeHooks.onPlaceItemIntoWorld}: the same {@link BlockEvent.PlaceEvent} for
> protection mods, the same undo when it is cancelled, the same sound, statistic and advancement trigger.
> One thing differs, the reason for using this class: the block's own support rule is not asked.

### `PlacementRules`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/PlacementRules.java`

> 1.13's smaller placement rules.
>
> <ul>
>   <li><b>Pumpkins, jack o'lanterns and fence gates need no support</b> (1.13 dropped the rule): placed
>       over air or anything else, where 1.12.2 asks for a solid block below.</li>
>   <li><b>Doors place on a side face</b>: 1.12.2's door item works only on a block's top; 1.13's door is
>       placed like any block, against any face, and still stands only on a solid top. A click on a side is
>       handed to the door item as the click on the top of the block under the door's place.</li>
> </ul>
> Both follow {@code blocks.placementRules}. (That a plain pumpkin builds no golem is a patch,
> {@code asm.PumpkinGolemPatch}, since it holds for every way of placing one.) Everything is done at
> {@link EventPriority#LOW}, so another mod's handler that took the click first wins, and only where
> vanilla would refuse; every other click is vanilla's.
> Both sides run the same checks: the client cancels the same clicks, so it draws no block the server
> did not place.

### `PumpkinCarving`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/PumpkinCarving.java`

> Shears carve a pumpkin, and mobs that wear a pumpkin wear a carved one.
>
> <h2>Carving, from 1.14.4's {@code PumpkinBlock.onBlockActivated}</h2>
> Right-clicking a pumpkin with shears turns it into a carved pumpkin facing the clicked side (or, clicked
> on the top or bottom, facing the player), drops 4 pumpkin seeds out of the new face, plays
> {@code block.pumpkin.carve} and wears the shears by 1. Vanilla's shears and any other {@link ItemShears}.
> As in 1.14 the pumpkin takes the click before anything else a sneaking player would do, and the client
> only swings the arm.
>
> <h2>Pumpkin heads</h2>
> 1.12.2's zombies and skeletons put on a pumpkin at Halloween; 1.13's put on a carved one. Vanilla's
> pumpkin has no face now, so a mob joining the world with one on its head gets the carved pumpkin in
> its place (its drop chance for the slot is kept). A player's own head is left alone.

### `TileEntityUndyedShulkerBox`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/TileEntityUndyedShulkerBox.java`

> The undyed shulker box's tile entity: vanilla's, under its own class so the client can bind a renderer
> that draws 1.13's undyed texture to it (renderers are chosen by tile entity class). Saved under this
> mod's id.

## com.canoestudio.retrofutureupdateaquatic.blocks.client

### `BlocksClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/client/BlocksClient.java`

> The stream's client side. Loaded only on the client ({@code Side.CLIENT} subscriber), so a dedicated
> server never sees these types.
>
> <ul>
>   <li>Vanilla's pumpkin drawn without a face (1.13): every state and the item mapped to this mod's
>       {@code pumpkin} models, which use 1.12.2's own pumpkin textures.</li>
>   <li>The undyed shulker box's renderer, in the world and in hand.</li>
>   <li>Snow golems wear a carved pumpkin: vanilla's head layer is swapped for {@link LayerCarvedSnowmanHead}
>       on the first client tick, once the entity renderers exist. If another mod already replaced
>       vanilla's layer, there is nothing to swap and that mod's stays.</li>
> </ul>

### `LayerCarvedSnowmanHead`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/client/LayerCarvedSnowmanHead.java`

> Vanilla's {@code LayerSnowmanHead} with 1.13's head: a carved pumpkin. Vanilla's layer draws a plain
> pumpkin, which has no face any more.

### `UndyedShulkerBoxItemRenderer`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/client/UndyedShulkerBoxItemRenderer.java`

> Draws the undyed shulker box item the way vanilla draws the dyed ones: its tile entity, through the
> dispatcher, which picks {@link UndyedShulkerBoxRenderer}. Vanilla's item renderer would draw it purple.

### `UndyedShulkerBoxRenderer`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/client/UndyedShulkerBoxRenderer.java`

> Vanilla's shulker box renderer, with 1.13's undyed texture ({@code entity/shulker/shulker.png}) in place
> of the purple one. Vanilla's {@code render} picks the texture from a color array and hands it to
> {@link #bindTexture}; this swaps it there, so the drawing, the lid animation and the breaking
> overlay all stay vanilla's.

无类级注释：`PumpkinOverlay`

## com.canoestudio.retrofutureupdateaquatic.bubble

### `BlockBubbleColumn`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BlockBubbleColumn.java`

> The bubble column: water over soul sand (upward) or a magma block (downward, a whirlpool).
>
> <h2>Always waterlogged</h2>
> A {@link BlockUnderwater} that needs water ({@link Need#REQUIRED}), like kelp: its water is Fluidlogged API's,
> so swimming, drowning, fog, boats and flowing water all see a still water source. What differs from kelp:
> its model is empty, so only its water is drawn, and a player's ordinary ray trace passes through it as
> through water ({@link #canCollideCheck}), only a bucket's stopping on it; another block placed here replaces it; an empty
> bucket takes its water and leaves air, as 1.13's (draining a block that needs water removes it).
>
> <h2>From 1.14.4's BubbleColumnBlock and today's BubbleColumnBlock</h2>
> <ul>
>   <li>{@link #DRAG} true is a whirlpool, false an upward column. Stored in metadata: 0 drag, 1 upward.</li>
>   <li>Entities inside are pushed (1.14.4's numbers, unchanged today): upward +0.06 per collision up to
>       0.7, downward -0.03 down to -0.3, and their fall distance resets. In the top block, under air,
>       upward +0.1 up to 1.8 and downward -0.03 down to -0.9, with splash and bubble particles.</li>
>   <li>A boat on top of a column rocks instead of being pushed, and after 60 ticks is thrown up or sinks
>       ({@link BoatRocking}).</li>
>   <li>Today's column changes as one: a change below, or a new water source above, schedules this block
>       5 ticks out; its tick then sets the whole column above to the state the block below asks for
>       ({@link BubbleColumns#updateColumn}).</li>
>   <li>Particles and ambient sounds as 1.14.4's {@code animateTick} ({@code client.BubbleEffects}).</li>
> </ul>

### `BoatRocking`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BoatRocking.java`

> 1.13's boats over a bubble column: they rock, and after 60 ticks a whirlpool sinks them and throws
> their passengers off, an upward column throws them up (2.7 with a player aboard, else 0.6).
>
> <h2>From 1.14.4's BoatEntity, kept beside the boat</h2>
> 1.14.4 keeps a rocking counter in the boat itself. 1.12.2's boat has no room for one, so each side keeps
> its own table, weakly keyed by the boat: the column's collision {@link #touch}es the boat every tick it
> sits on top, and the world tick counts down ({@link #tickServer}). A boat that leaves the column before
> the count ends stops rocking and nothing happens.
>
> <p>The client keeps the same count from its own collisions (a client boat runs its block collisions
> every tick too) only to draw the rocking: 10 degrees, faded in at 0.05 a tick and out at 0.1, as 1.14.4's.
> Launching and sinking happen on the server alone.

### `BubbleColumns`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleColumns.java`

> Where bubble columns can be and how they change: today's {@code BubbleColumnBlock.updateColumn}, and the
> 20-tick wait soul sand and magma blocks have before they start one.
>
> <h2>Soul sand and magma without replacing them</h2>
> 1.13's soul sand and magma block schedule a tick of their own when placed or when water appears above
> them, and start the column in it. Ours are vanilla's 1.12.2 blocks, so the same happens here from the
> outside: {@link BubbleEvents} sees the block change ({@code NeighborNotifyEvent}) and puts the base on
> this class's own list, which the world tick works through 20 ticks later. Vanilla's scheduled tick cannot
> be used: it would run the magma block's own 1.12.2 tick, which boils the water above it away.
>
> <p>The list is not saved. A base waiting when the server stops starts its column at the next change
> next to it, or when the chunk is generated ({@link BubbleGenerator}).

### `BubbleContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleContent.java`

> Bubble columns: the block, its four sounds and the generator that starts columns in new chunks.
>
> <p>The column has no item, as in 1.13. Off ({@code bubbles.enabled}), nothing is registered and every
> handler in this package does nothing, so soul sand and magma under water behave as in 1.12.2.

### `BubbleEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleEvents.java`

> The parts of bubble columns that happen outside the block: soul sand and magma starting a column, the
> world tick that runs their wait and the boats' rocking, and air refilling inside a column.

### `BubbleGenerator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleGenerator.java`

> Columns in newly generated chunks: 1.13 starts a column over every magma block (and soul sand) that
> world generation leaves under water, such as the magma at the bottom of underwater ravines, because its
> magma block is post-processed when a chunk is finished. Here that is a generator that runs after all
> the others ({@link BubbleContent#GENERATOR_WEIGHT}) and looks at the area they have just populated.
>
> <p>Nothing happens in dimensions where water boils away (the Nether's soul sand), or with
> {@code bubbles.generate} off, nor in a superflat world without {@code decoration} (RetroFutureCore's
> {@code FlatWorlds}). The scan reads block storage directly and skips empty sections.
>
> <p>In Caves &amp; Cliffs Backport's 1.18 worlds this still runs: 1.18.2 post-processes the magma its
> {@code underwater_magma} feature places, so a column rises from every one with water above, below y 0 too. The
> sections are read by their y ({@code WorldHeights}): there slots 16 to 19 hold y -64 to -1.

### `SectionPalettes`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/SectionPalettes.java`

> Whether a section can hold a column's base, from its palette: a 1.12.2 section lists every state it was given
> (never fewer than it holds), so a palette without soul sand or magma means no block of the section is one. A
> palette this does not know (the global one, or another mod's) answers yes, and the section is read block by block.

## com.canoestudio.retrofutureupdateaquatic.bubble.client

### `BubbleClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/client/BubbleClient.java`

> The client's side of bubble columns, registered by Forge on the client only:
> <ul>
>   <li>1.14.4's {@code BubbleColumnAmbientSoundHandler}: the "woosh" or "zoom" when the player enters a
>       column (not on the first tick in a world, nor in spectator mode);</li>
>   <li>the client's count of rocking boats ({@link BoatRocking#tickClient});</li>
>   <li>{@link RenderBoatRocking} put in front of the boat renderer, once, on the first client tick (every
>       renderer exists by then, other mods' included).</li>
> </ul>

### `BubbleEffects`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/client/BubbleEffects.java`

> 1.14.4's {@code BubbleColumnBlock.animateTick}: bubbles rising in an upward column and spiralling down a
> whirlpool, and the ambient flow and whirl sounds, 1 time in 200.
>
> <p>Particles follow the particle setting as 1.14.4's "optional" particles do: none on Minimal (one in
> ten let through as Decreased), a third fewer on Decreased, none beyond 32 blocks.

### `ParticleBubbleColumnUp`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/client/ParticleBubbleColumnUp.java`

> 1.14.4's {@code BubbleColumnUpParticle}: a bubble that rises (+0.005 a tick, 0.85 drag) for 40 to 200
> ticks and pops when it leaves the water. Drawn with 1.12.2's own bubble (particle sheet index 32), the
> texture 1.13's {@code bubble_column_up} uses too.

### `ParticleCurrentDown`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/client/ParticleCurrentDown.java`

> 1.14.4's {@code CurrentDownParticle}: a bubble that spirals down a whirlpool for 30 to 90 ticks and pops
> when it leaves the water or lands. Drawn with 1.12.2's bubble (particle sheet index 32).

### `RenderBoatRocking`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/client/RenderBoatRocking.java`

> Draws a boat rocking over a bubble column, as 1.14.4's {@code BoatRenderer} does, around whatever boat
> renderer was installed before it.
>
> <p>1.14.4 tilts the boat by the rocking angle about the (1, 0, 1) axis after turning it to its yaw.
> Here the tilt is put in front of the inner renderer, in the boat's own frame (turned to its yaw about the
> same point the inner renderer turns about), so the inner renderer's own translation, yaw and hit wobble
> come after it unchanged. A boat not rocking is drawn exactly as before.

## com.canoestudio.retrofutureupdateaquatic.client

### `ClientSetup`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/client/ClientSetup.java`

> Client-only setup. A dedicated server never loads this class: the mod class reaches it through a
> no-argument call, which names no client type.
>
> <ul>
>   <li>A model for every item model request in {@link Content#itemModels()} - by exact name, never by
>       walking the model registry's keys, which some performance mods bake lazily.</li>
>   <li>One model name per multipart block ({@link Content#multipart}). A block that is the water in its space
>       ({@link PseudoWater}, without Fluidlogged API) reads its blockstate from {@code blockstates/pseudo_water/},
>       the same parts plus a water surface.</li>
>   <li>Without Fluidlogged API, biome water color on tint index 1 of those blocks: their water surface.</li>
> </ul>

## com.canoestudio.retrofutureupdateaquatic.common

### `BlockUnderwater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/BlockUnderwater.java`

> A plant-like block that lives in water: kelp, seagrass, coral and coral fans, the bubble column.
>
> <h2>Its water is waterlogging</h2>
> The water in the block's own space is Fluidlogged API's, through RetroFutureCore's {@link Waterloggable}: it
> is kept beside the block, flows, renders, carries boats and drowns mobs as any water does, and light goes
> through it as through water. The block itself is not water and has no water property: ask
> {@link Waterlogging#hasWater}.
>
> <ul>
>   <li>{@link Waterloggable.Need#REQUIRED} blocks (kelp, seagrass, bubble columns) only exist in water. Drained,
>       RetroFutureCore removes them with nothing left. Placed anywhere without a water source, by a command or
>       another mod, they get one at the end of the tick ({@link RequiredWater}), as today's game gives them
>       one: their water is part of them.</li>
>   <li>Broken, blown up or losing their support, they leave their water as a source
>       ({@code World.setBlockToAir} and {@code destroyBlock} keep it, under Fluidlogged API).</li>
> </ul>
>
> <p>The shape is a plant's: no collision, not opaque, nothing can stand on it, destroyed by pistons.
>
> <h2>Without Fluidlogged API</h2>
> Nothing can hold water, so a block made then is the water in its space instead ({@link PseudoWater}): water
> material with {@code LEVEL} 0 while it is in water, as this mod's blocks were before waterlogging. Every
> override below that differs between the two asks {@link #isPseudoWater()} and otherwise does what it did.

### `Content`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/Content.java`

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

### `LegacyWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/LegacyWater.java`

> Gives water back to blocks saved before this mod's water was waterlogging.
>
> <p>Before, kelp, seagrass, tall seagrass and bubble columns <em>were</em> the water in their space, and coral,
> coral fans and the conduit were when a bit of their metadata said so (bit 1; bit 4 for wall fans). Now that
> water is Fluidlogged API's, kept beside the block, and an old chunk has none: its kelp would stand dry. No
> property names were ever saved (1.12.2 saves block ids and metadata), so the blocks themselves load as they
> are; only their water is missing.
>
> <p>So a chunk read from disk without this mod's mark ({@value #TAG}) is searched, in its saved data, for those
> blocks (by id, and by that metadata bit where there is one); at the end of the world tick each one found and
> still there gets a water source, still water as generated water is. Every chunk saved afterwards carries the
> mark, so this happens once per chunk; new chunks are marked the first time they are saved.

### `ModernWorlds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/ModernWorlds.java`

> Worlds whose chunk generator runs a newer version's world generation in full (RetroFutureCore's
> {@code ModernGeneration}: Caves &amp; Cliffs Backport's 1.18 terrain, world type {@code cavesandcliffs}). That
> generator already places 1.18.2's coral reefs, kelp, seagrass, sea pickles and icebergs in 1.18's biomes, so this
> mod's generators of them step aside there, and the ocean rules read its biome in three dimensions.
>
> <p>Default worlds, and Caves &amp; Cliffs worlds that kept 1.12's terrain, have no such generator: everything
> there is as before.

### `OceanKind`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/OceanKind.java`

> Which of 1.13's five ocean temperatures a position belongs to.
>
> <p>Kelp grows in every ocean but the warm ones, coral reefs only in warm ones, cod in cold to
> lukewarm, tropical fish in warm and lukewarm. Every stream that decorates or populates an ocean asks
> this class, so they agree with each other, and it works with or without 1.13's own ocean biomes:
>
> <ul>
>   <li>A biome registered with {@link #register} - the oceans stream registers its warm, lukewarm,
>       cold and frozen oceans and their deep forms - is that kind.</li>
>   <li>1.12.2's frozen ocean is {@link #FROZEN}.</li>
>   <li>Vanilla's ocean and deep ocean are {@link #NORMAL} where the world's biome map has 1.13's
>       temperatures in it: there they are exactly the cells the map left at the normal temperature. The
>       oceans stream says where that is ({@link #useRealTemperatures}): chunks its biome map made, but
>       not chunks generated before it was switched on, nor worlds and world types its layers do not
>       reach.</li>
>   <li>Any other ocean (vanilla's elsewhere, or another mod's, by the biome dictionary) gets its
>       temperature from a large-scale noise seeded by the world seed, so a world without the new
>       biomes still has warm seas with reefs and cold seas with kelp, in patches a few hundred blocks
>       across, the same for every stream and every chunk. Noise never says frozen: frozen water needs
>       the frozen biome.</li>
>   <li>In a world whose generator runs today's generation (Caves &amp; Cliffs Backport's 1.18 terrain,
>       {@link ModernWorlds}), the generator's biome: 1.18's warm, lukewarm, cold and frozen oceans where 1.18 has
>       them, read in three dimensions by {@link #at}, so a lush cave under an ocean is no ocean. No noise.</li>
> </ul>

### `Owners`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/Owners.java`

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

### `PseudoWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/PseudoWater.java`

> The water model used when Fluidlogged API is not installed: the block <em>is</em> the water in its space.
>
> <p>With Fluidlogged API, kelp, seagrass, coral, coral fans, the conduit and bubble columns are waterlogged
> ({@link BlockUnderwater}): the water is kept beside the block. Without it, 1.12.2 cannot keep a block and water
> in one position, so each of these blocks is the water there whenever it is "in water", as this mod did before
> waterlogging: its material is then {@link Material#WATER}, and it carries vanilla water's
> {@link BlockLiquid#LEVEL}, always 0 (a still source). That is enough for everything that asks about water to
> treat it as water: swimming, drowning, underwater fog, squid and fish, water flowing round it and forming
> sources beside it, a boat floating over it. Vanilla reads {@code LEVEL} from any block whose material is water
> (boats, buckets, fishing hooks, lily pads, the camera's fog), and would throw on a water block without it.
>
> <ul>
>   <li>{@code LEVEL} is never stored or varied: metadata ignores it and every state has it at 0.</li>
>   <li>Kelp, seagrass and bubble columns are always water. Coral, coral fans and the conduit have 1.13's
>       {@link #WATERLOGGED} property, stored in a metadata bit, and are water only when it is true.</li>
>   <li>{@link #SURFACE} (worked out when drawn, never stored) adds a water surface to the model where nothing
>       water-like is above, tinted by the biome like water's. The client then reads the blockstate from
>       {@code blockstates/pseudo_water/}.</li>
>   <li>Broken, blown up or losing its support, a block that is water leaves still water behind.</li>
> </ul>
>
> <p>Which model a block uses is fixed when it is made: {@link #active()} at construction. Each block then knows
> from its own state container ({@link #isPseudoWater(Block)}). A world saved without Fluidlogged API keeps the
> coral's metadata bit, which {@link LegacyWater} reads when Fluidlogged API is installed later.

### `PseudoWaterBlock`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/PseudoWaterBlock.java`

> A block that is the water in its space when Fluidlogged API is not installed ({@link PseudoWater}): kelp,
> seagrass, coral, coral fans, bubble columns ({@link BlockUnderwater}) and the conduit.

### `PseudoWaterEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/PseudoWaterEvents.java`

> Buckets and the blocks that are the water in their space ({@link PseudoWater}, without Fluidlogged API), as
> 1.13's buckets and waterloggable blocks. With Fluidlogged API none of these blocks is, and buckets are its.
>
> <ul>
>   <li>An empty bucket on a waterlogged coral, fan or conduit takes its water and leaves it dry; on a bubble
>       column it takes the water and leaves air.</li>
>   <li>An empty bucket on kelp or seagrass does nothing: they are always water, and 1.13's bucket cannot take
>       water from them either. Vanilla's bucket would otherwise read them as a water source and delete them.</li>
>   <li>A water bucket on a dry coral, fan or conduit (or on the face of a block next to one) fills it, where
>       vanilla's bucket would break it and put water there.</li>
> </ul>

### `RequiredWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/RequiredWater.java`

> Gives a water source to every {@link Waterloggable.Need#REQUIRED} block placed without one.
>
> <p>Today's kelp, seagrass and bubble columns are always water: their water is part of the block, so a
> command that sets kelp in the air makes a water source there, and kelp put into falling water turns it
> into a source. Here the water is Fluidlogged API's and is kept only where there was some, so a block placed
> in the air, or in water that is not a source, is given a source once the tick that placed it is over.
> Waiting until then matters: while the block is being set, the water it replaces has not been moved into
> it yet. Placed into a source, as every placement by hand and by generation is, there is nothing to do.

### `SharedSounds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/SharedSounds.java`

> Sounds more than one stream uses, registered once.
>
> <p>1.13's {@code wet_grass} sound type is kelp's, seagrass's and every coral plant and fan's. Its
> {@link SoundType} is built here before any block registers (sounds register first at
> {@link EventPriority#HIGHEST}; blocks take the type in their constructors, which run in the block
> event, and the sound registry event comes after it in 1.12 - so the events are created here, eagerly,
> and only <em>registered</em> in the event).

### `WaterSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/WaterSpawning.java`

> Water mobs spawn in waterlogged blocks, as today's do.
>
> <p>1.12.2's in-water spawn test ({@code WorldEntitySpawner.canCreatureTypeSpawnBody}) asks for water
> <em>material</em> at the spot and below it, so the water of a waterlogged block, which is kept beside the
> block, never counts: no squid, fish or dolphin would ever spawn in a kelp forest's kelp or a reef's coral.
> 1.14.4's test asks for a water fluid there instead, which a waterlogged block has. Forge lets a placement type
> carry its own test; this gives {@code IN_WATER} 1.14.4's: water at the spot and below it (any water, kept in
> a block or not), and no full cube above.

## com.canoestudio.retrofutureupdateaquatic.common.fluidlogged

### `FluidloggedAccess`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/fluidlogged/FluidloggedAccess.java`

> The few direct calls into Fluidlogged API. Only ever reached when it is installed
> ({@code Waterlogging.isAvailable()}): no other class names a Fluidlogged API type, so the mod loads without it.

## com.canoestudio.retrofutureupdateaquatic.compat

### `PillarCompat`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/compat/PillarCompat.java`

> Pillar (Vazkii's, and the Pillar Patched fork; modid {@code pillar}): structures from JSON files, placed by an
> {@code IWorldGenerator}.
>
> <h2>The problem</h2>
> Pillar tells water from ground by {@code instanceof BlockLiquid}. Its surface rule takes
> {@code getTopSolidOrLiquidBlock}, which passes through water to the sea floor, and refuses the spot only if the
> block there is a liquid block. In 1.12.2 that block is water; with this mod's sea floors it is as often seagrass,
> kelp, coral or a sea pickle, which hold water but are not liquid blocks, so a "surface" structure is built on the
> sea floor. Its underwater rule has the mirror problem (it wants a liquid block above the floor and finds
> seagrass), and its above-water rule takes the first liquid block from the top, which under a kelp column that
> reaches the surface is metres down.
>
> <h2>The fix</h2>
> Each of those three rules is a provider in Pillar's {@code GeneratorType} enum. After every mod has loaded, they
> are wrapped (a {@link Proxy} of Pillar's interface, so nothing links against Pillar) with the same rule asking
> "does this hold water?" ({@link Waterlogging#hasWater}, a water-material block or one with water kept in it)
> where Pillar asks "is this a liquid block?". Structure files, rarity, biome and dimension rules are Pillar's own.

### `RtgCompat`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/compat/RtgCompat.java`

> Realistic Terrain Generation (the original 6.x and the Unofficial fork, both modid {@code rtg}).
>
> <h2>Biomes</h2>
> RTG builds every column from a "realistic biome" registered for the column's biome; a biome nobody registered
> becomes RTG's patch biome (plains by default), terrain, surface and biome id alike. So without a registration
> this mod's oceans are put in the biome map and then turned into plains. {@link #postInit} registers one for each
> of them ({@link RtgOceans}, the only class that links against RTG), before RTG locks its list at load complete.
>
> <h2>Where the biome is read</h2>
> RTG then "repairs" the map per chunk: oceans along coasts become beach or land to match its terrain, and the
> chunk keeps the repaired biomes. The biome provider still answers with the unrepaired map, so a structure that
> asks it puts a shipwreck where RTG made a beach. {@link #biomeAt} reads the repaired biome from RTG's landscape
> instead (cached by RTG, and reused when the chunk is made). Everything here but the registration is reflection.

### `RtgOceans`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/compat/RtgOceans.java`

> The oceans' realistic biomes. Loaded only from {@link RtgCompat#postInit} with RTG installed: this is the one class
> that links against RTG. Compiled against the Unofficial fork; every RTG type and member used here is the same in
> RTG 6.1, except the registration call, which is found by reflection.

## com.canoestudio.retrofutureupdateaquatic.compat.crafttweaker

### `CtWaterColors`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/compat/crafttweaker/CtWaterColors.java`

> {@code mods.retrofuture.WaterColors}: a biome's water and underwater fog colors, ahead of the
> {@code water.colorOverrides} config list and the built-in ones. RetroFutureCore's {@code docs/CRAFTTWEAKER.md}
> has the guide.
>
> <pre>
> mods.retrofuture.WaterColors.set("biomesoplenty:bayou", 0x4C6559, 0x232317);
> mods.retrofuture.WaterColors.set("biomesoplenty:*", 0x3F76E4);   // water only, every Biomes O' Plenty biome
> mods.retrofuture.WaterColors.setFog("minecraft:river", 0x0A0A40);
> </pre>
>
> <p>Only CraftTweaker loads this class: it finds {@code @ZenRegister} classes itself, and nothing else in the mod
> refers to it. Each change applies as the script runs (colors are looked up by id, so the biome need not exist
> yet) and shows in {@code crafttweaker.log}. Nothing here is client-only; put the same script on every side.

## com.canoestudio.retrofutureupdateaquatic.conduit

### `BlockConduit`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/BlockConduit.java`

> The conduit: 1.14.4's {@code ConduitBlock}, a waterloggable block with a {@link TileEntityConduit} that
> does the work.
>
> <ul>
>   <li>Waterloggable ({@link Waterloggable}, {@link Need#OPTIONAL}): placed into a water source it keeps the
>       water, otherwise it is dry; a bucket empties or fills it. Its water is Fluidlogged API's, and the
>       conduit needs it: its own block is the middle of the 3x3x3 of water it checks.</li>
>   <li>Hardness and blast resistance 3, light 15, a 6x6x6 pixel box for collision and selection; drops
>       itself, from an explosion too (1.14's conduit is immune to explosion losses); pickaxe fastest.</li>
>   <li>Dry, it is glass: water does not flow into it. Pistons cannot move it. Mobs do not path through.</li>
>   <li>Drawn by the tile entity's renderer; the block model is empty.</li>
> </ul>
>
> <p>Without Fluidlogged API ({@link PseudoWater}), a waterlogged conduit is the water in its own space: 1.13's
> {@code waterlogged} property, in metadata bit 1, makes it water material, as this mod's conduit was before
> waterlogging; dry, it is glass.

### `ConduitContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/ConduitContent.java`

> The conduit, Conduit Power, the nautilus shell and the heart of the sea.
>
> <ul>
>   <li>Conduit ({@link BlockConduit}, {@link TileEntityConduit}): 8 nautilus shells round a heart of the
>       sea. Its renderer is client-only ({@code conduit.client}).</li>
>   <li>Conduit Power ({@link PotionConduitPower}, {@link ConduitPowerEvents}).</li>
>   <li>Nautilus shell, also a fishing treasure (weight 1 beside the six of 1.12.2's treasure pool, as
>       1.13 added it); the drowned's off-hand shell belongs to the trident stream, which finds it by name.</li>
>   <li>Heart of the sea: the structure stream puts it in buried treasure, by name.</li>
>   <li>All three items Uncommon, today's rarity (1.21.2 made the conduit and the shell Uncommon).</li>
> </ul>
> Off ({@code conduit.enabled}), nothing is registered and the events here do nothing.

### `ConduitPowerEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/ConduitPowerEvents.java`

> What Conduit Power does, on both sides (the client predicts breath and digging for its own player):
>
> <ul>
>   <li><b>Breath</b>: as Water Breathing, the air supply does not drop underwater - and, as today's Java
>       (1.21.4), it refills there, 4 a tick as on land since 1.13. 1.12.2 lowers air after the living
>       update event, so the event adds back the one it is about to take.</li>
>   <li><b>Mining speed</b>: as Haste of the same level, 20% per level, the stronger of the two used and
>       never both (1.14.4's {@code EffectUtils.getMiningSpeedup}).</li>
> </ul>
> Seeing underwater is the client's ({@code ConduitClient}). 1.14's faster arm swing with Haste has no
> hook in 1.12.2 and is left out.

### `PotionConduitPower`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/PotionConduitPower.java`

> Conduit Power: 1.14.4's {@code Effects.CONDUIT_POWER}, beneficial, color {@code #1DC2D1}, no attribute
> modifiers. What it does is in {@link ConduitPowerEvents} (breath and mining speed) and the client's
> {@code ConduitClient} (seeing underwater as with Night Vision).
>
> <p>Its icon is 1.18's {@code mob_effect/conduit_power} texture, drawn by the client class: vanilla's
> icon sheet has no slot for it. The two drawing methods are client-only and stripped from a dedicated
> server's copy of this class.

### `TileEntityConduit`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/TileEntityConduit.java`

> The conduit's tile entity, 1.14.4's {@code ConduitTileEntity} line for line.
>
> <h2>Every 40 ticks of world time</h2>
> <ul>
>   <li>Active if the 3x3x3 around it (its own block included) is all water, and at least 16 of the 42
>       frame positions - three 5x5 rings, one in each plane through the conduit - hold prismarine (any
>       of the three), or sea lanterns. 42 is a full frame: the eye opens and it hunts.</li>
>   <li>Active, on the server: Conduit Power (13 s, ambient) to every player within
>       {@code frame / 7 * 16} blocks who is in water or rain; with a full frame, 4 magic damage to one
>       hostile mob in water or rain within 8 blocks, kept as the target until it dies or leaves.</li>
> </ul>
> Both sides run the check (the client draws from it); sounds come from the server, particles from the
> client. The target goes to the client through the tile entity's update packet.

## com.canoestudio.retrofutureupdateaquatic.conduit.client

### `ConduitClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/client/ConduitClient.java`

> The conduit's client side. FML registers this class on the client only, and nothing a server runs
> names a client type: the tile entity and the potion reach the static methods here with plain
> arguments, and only on the client.
>
> <ul>
>   <li>The tile entity renderer ({@link RenderConduit}) and the item's, which draws the closed shell
>       (1.18's item model is {@code builtin/entity} with its display transforms).</li>
>   <li>The nautilus particle's sprite, stitched into the block atlas, and the particle itself.</li>
>   <li>Conduit Power's icon in the inventory and on the HUD.</li>
>   <li><b>Seeing underwater.</b> 1.14 brightens the light map and the fog with Conduit Power while the
>       eyes are in water, the same way Night Vision does. 1.12.2 asks only whether Night Vision is
>       active, in the light map update and the fog color, both inside the world render; so for the
>       length of the world render only, the player holds a Night Vision entry, put into its effect
>       map before the frame and taken out when the HUD or a screen starts to draw (or the frame ends). No tick and no packet ever
>       sees it, and a real Night Vision is never touched.</li>
> </ul>

### `ParticleNautilus`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/client/ParticleNautilus.java`

> 1.14.4's nautilus particle: the enchanting table's "fly towards a position" particle with 1.18's
> nautilus sprite. It starts at {@code (x, y, z) + motion} and drifts to {@code (x, y, z)}, sinking a
> little at the end. 1.12.2's own enchanting particle is the same motion, but it draws from the old
> particle sheet and cannot take a sprite, so the motion is copied here.

### `RenderConduit`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/client/RenderConduit.java`

> The conduit's look: 1.14.4's {@code ConduitTileEntityRenderer}, with 1.18's textures.
>
> <ul>
>   <li>Inactive: the closed shell, a 6x6x6 cube.</li>
>   <li>Active: the cage (8x8x8) bobbing and turning, the wind round it - one of 22 frames, every 3 ticks,
>       in one of three orientations, a new one every 66 ticks - and the eye facing the camera, open with
>       a full frame.</li>
> </ul>
> 1.18 keeps the wind's frames in one 64x704 strip, the same layout 1.14 cut from a 64x1024 sheet.

## com.canoestudio.retrofutureupdateaquatic.coral

### `BlockCoral`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/BlockCoral.java`

> Coral and coral fans, living or dead, standing on the floor (wall fans are {@link BlockCoralWallFan}).
> From 1.14.4's {@code AbstractCoralPlantBlock}, {@code CoralPlantBlock}, {@code CoralFanBlock} and
> {@code CoralFinBlock}.
>
> <ul>
>   <li>Waterloggable, living or dead ({@link Need#OPTIONAL}): placed into a water source it keeps the water,
>       otherwise it is dry; a bucket empties or fills it, and water flowing in fills it.</li>
>   <li>Stands on a block with a solid top; goes (leaving its water) when that support goes.</li>
>   <li>A living one that is neither waterlogged nor touching water on any face dies 60-99 ticks later
>       unless water has come back: checked when it is placed, when a neighbor changes and when its own water
>       goes ({@link #onWaterChanged}). The dead form keeps its place and its facing, and is dry.</li>
>   <li>Drops only with Silk Touch. Breaks instantly; no collision.</li>
> </ul>
>
> <p>Living coral is 1.13's ocean plant material; dead coral keeps its stone-like {@link #DRY} material. Water
> never washes either away: they can hold water, so flowing water fills them instead.
>
> <p>Without Fluidlogged API ({@link PseudoWater}) a coral in water is the water in its space, with 1.13's
> {@code waterlogged} property in metadata bit 1 (bit 4 for wall fans); dry, living or dead, it is {@link #DRY},
> whose material blocks liquids, so flowing water does not wash it away.

### `BlockCoralBlock`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/BlockCoralBlock.java`

> A coral block, living or dead, from 1.14.4's {@code CoralBlock}.
>
> <ul>
>   <li>Stone-like: hardness 1.5, blast resistance 6, a pickaxe to mine.</li>
>   <li>A living one with no water touching any of its six faces dies 3-5 seconds (60-99 ticks) later,
>       unless water has come back by then. Dead ones stay dead.</li>
>   <li>A living one drops its dead form, or itself with Silk Touch.</li>
> </ul>

### `BlockCoralWallFan`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/BlockCoralWallFan.java`

> A coral fan on the side of a block, from 1.14.4's {@code DeadCoralWallFanBlock} and
> {@code CoralWallFanBlock}. {@link #FACING} points away from the block it hangs on.
>
> <p>It has no item of its own: placing a fan item against a side places this ({@link ItemCoralFan}), and it
> drops (with Silk Touch) and picks as the floor fan.

### `CoralContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/CoralContent.java`

> Coral: for each of the five kinds, living and dead, a coral block, a coral, a coral fan and a wall fan -
> 40 blocks, 30 items (wall fans place from the fan item). Reefs and their sea pickles are
> {@link CoralGenerator}; pickles spreading over coral with bone meal is {@link CoralPickles}.

### `CoralGenerator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/CoralGenerator.java`

> Coral reefs in warm oceans, from 1.14.4's {@code CoralTreeFeature}, {@code CoralClawFeature},
> {@code CoralMushroomFeature} and {@code SeaPickleFeature}, as the warm ocean places them:
>
> <ul>
>   <li>{@code ceil(noise(x/400, z/400) * 20)} reef pieces per chunk, each a tree, claw or mushroom of one
>       random living coral block, rising from the ocean floor;</li>
>   <li>on each coral block placed, a quarter of the time a coral or fan on top, else 5% a sea pickle, and
>       on each open side 20% a wall fan;</li>
>   <li>one chunk in 16 gets up to 20 sea pickles scattered on the floor.</li>
> </ul>
> Sea pickles are RetroFutureCore's (its shared blocks, since 1.3.1), whatever else is installed.
>
> <p>Not in a world whose generator runs today's generation ({@link ModernWorlds}: Caves &amp; Cliffs Backport's 1.18
> terrain), which places 1.18.2's reefs and sea pickles itself, with this mod's blocks. Nor in a superflat world
> without {@code decoration}, as vanilla's own features ({@code FlatWorlds}).

### `CoralPickles`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/CoralPickles.java`

> Bone meal on a lit sea pickle sitting on a living coral block, from 1.14.4's {@code SeaPickleBlock.grow}:
> the pickle becomes four, and more pickles (one to four each) appear on the coral blocks around it, in a
> diamond five blocks across, one in six of the places with water over coral.
>
> <p>Works on this mod's sea pickle by its property names. Runs early, so the pickle's own bone meal
> handling ({@code BlockSeaPickle.grow}, which looks for coral by name) never sees these.

### `ItemCoralFan`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/ItemCoralFan.java`

> A coral fan's item, as 1.13's wall-or-floor item: against the side of a block it places the wall fan,
> facing out from that side; anywhere else, the floor fan.

无类级注释：`CoralType`

## com.canoestudio.retrofutureupdateaquatic.dolphin

### `AIBreatheAir`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIBreatheAir.java`

> 1.14.4's {@code BreatheAirGoal}: below 140 air, nothing else matters until the dolphin reaches air:
> it heads for the first breathable block in a 3x3 column up to 8 above (or straight up), and pushes
> itself along every tick. It cannot be interrupted.

### `AIDefendPod`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIDefendPod.java`

> Neutral with group defense: hit, a dolphin targets its attacker and every dolphin near it that has no
> target joins in (1.14.4's {@code HurtByTargetGoal(...).setCallsForHelp()}).
>
> <p>1.14.4 passes the guardian as a class it never retaliates against; 1.12.2's constructor reads the
> same argument as classes that are never called for help, so the guardian rule is kept here instead.

### `AIDolphinJump`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIDolphinJump.java`

> 1.14.4's {@code DolphinJumpGoal}: one try in {@code chance}, if the water ahead (0, 1 and 4-7 blocks
> along the dolphin's facing) is open with two blocks of air above each, the dolphin leaps out: 0.6
> forward and 0.7 up. In the air its pitch follows its motion; the jump sound plays as it leaves the water.
> It cannot be interrupted until it is level in water again or on the ground.

### `AIFollowBoat`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIFollowBoat.java`

> 1.14.4's {@code FollowBoatGoal}: a boat within 5 blocks being steered draws the dolphin. It swims to
> just behind and below the driver, then, within 4 blocks, races 10 blocks ahead in the boat's direction;
> more than 12 behind, it closes in again. It pushes itself along each tick (0.135, or 0.18 racing a
> moving boat). It shares no control with other goals and lets any of them take over.

### `AIPlayWithItems`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIPlayWithItems.java`

> 1.14.4's {@code PlayWithItemsGoal}: a dolphin chases items floating in water within 8 blocks, picks
> one up (any item, into its mouth; see {@link EntityDolphin#updateEquipmentIfNeeded}), tosses it ahead
> with 2 seconds before anything can pick it up again, and chases it again. When the game stops the
> goal while it holds an item it tosses that too and leaves items alone for up to 5 seconds.

### `AISwimToTreasure`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AISwimToTreasure.java`

> 1.14.4's {@code SwimToTreasureGoal}, with today's target list: a dolphin fed a fish (and with at least
> 100 air) looks up the nearest shipwreck or ocean ruin within 50 chunks (current Java's
> {@code dolphin_located} tag; buried treasure is not in it), shows happy particles and swims toward it
> in hops of up to 16 blocks, until it is within 4 blocks of it across. Nothing found, or no way on, and
> it forgets the fish.

### `AISwimWithPlayer`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AISwimWithPlayer.java`

> 1.14.4's {@code SwimWithPlayerGoal}: the nearest player within 10 blocks that the dolphin can see and
> who is swimming gets Dolphin's Grace for 5 seconds; the dolphin swims alongside (stopping within 2.5
> blocks), and while the player keeps swimming within 16 blocks the effect is renewed one tick in six.
>
> <p>"Swimming" is 1.13's sprint-swimming: sprinting in water ({@link #isSwimming}). Invisibility and
> sneaking shorten the 10 blocks as they shorten a mob's sight of a player (1.14.4's visibility rule).

### `DolphinContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinContent.java`

> Dolphins and Dolphin's Grace.
>
> <p>Registers the dolphin (entity id 15 of this mod, with a spawn egg), its sounds and loot table, the
> Dolphin's Grace effect, and in {@link #postInit} the dolphin's natural spawning in every ocean biome
> that is not snowy (so other mods' oceans, and this mod's own once the oceans stream adds them, get
> dolphins too; {@link EntityDolphin#canSpawnAt} then sorts out temperatures). Off
> ({@code dolphins.enabled}), nothing is registered and everything here does nothing.

### `DolphinLookHelper`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinLookHelper.java`

> 1.14.4's {@code DolphinLookController}: the head turns toward what it looks at (aimed a little past it,
> +20 yaw and +10 pitch, as 1.14.4 does), pitch eases back to level when the dolphin has no path, and
> the body follows the head 4 degrees a tick once they are more than {@code maxTurn} apart.
>
> <p>1.12.2's look helper keeps its state private, so this one keeps its own copy.

### `DolphinMoveHelper`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinMoveHelper.java`

> 1.14.4's dolphin movement controller: turns 10 degrees a tick toward the target, pitches up to 5 a
> tick (within 85 either way) and swims along its pitch; a little lift in water, which travel's sink
> balances while the dolphin has no target.

### `DolphinNodeProcessor`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinNodeProcessor.java`

> 1.14.4's swim node processor as it is for dolphins: water, plus the air just above water ("breach"
> in 1.14.4, which 1.12.2 has no node type for; it is {@link PathNodeType#OPEN} here) at a cost of 8
> more, so a path may cross the surface but prefers to stay under it.

### `DolphinPathNavigator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinPathNavigator.java`

> 1.14.4's swimmer navigator as dolphins have it: it can plan in or out of water (a dolphin flopping on
> a beach still heads for the water), paths may break the surface ({@link DolphinNodeProcessor}), and it
> hands the move helper the path point itself, without 1.12.2's ground-height correction.

### `DolphinsGrace`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinsGrace.java`

> What Dolphin's Grace does: in water, horizontal speed is kept at 0.96 a tick instead of 0.8.
>
> <h2>How, without a patch</h2>
> 1.14.4's {@code LivingEntity.travel} replaces the water slowdown with 0.96 while the effect is on.
> 1.12.2's {@code travel} multiplies horizontal motion by its slowdown (0.8, raised by Depth Strider)
> after moving. {@link LivingEvent.LivingUpdateEvent} fires at the start of the next tick, before the
> next move, and the entity's in-water flag is still the one that travel used; scaling horizontal
> motion there by {@code 0.96 / slowdown} gives exactly 1.14's result. Vertical motion keeps vanilla's
> 0.8 in both versions.
>
> <p>Movement runs where the entity is simulated: a player's on its own client, everything else on the
> server, and only while vanilla's own check lets travel run. The effect is synced to its holder's
> client by vanilla, so the same handler serves both.

### `EntityDolphin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/EntityDolphin.java`

> The dolphin, after 1.14.4's {@code DolphinEntity} and the current Java wiki.
>
> <ul>
>   <li>Breathes air: 4800 ticks under water, refilled at once in air, drowning after that like any mob;
>       swims up to breathe below 140 ({@link AIBreatheAir}).</li>
>   <li>Dries out on land: 2400 ticks of moistness, kept full in water or rain, then 1 damage a tick;
>       flops about while on the ground.</li>
>   <li>Plays with items dropped in water, follows moving boats, leaps out of the water, swims with
>       players who sprint in water and gives them Dolphin's Grace.</li>
>   <li>Neutral: hit by anything but a guardian, it and the dolphins near it fight back. Avoids
>       guardians.</li>
>   <li>Fed a raw fish, leads to the nearest shipwreck or ocean ruin, through {@link com.canoestudio.retrofuturecore.structure.Structures}.</li>
> </ul>
>
> <p>It extends {@link EntityCreature} (1.12.2's water mob class is not one, and the AI tasks need one)
> and counts against the water creature cap through {@link #isCreatureType}.

### `PotionDolphinsGrace`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/PotionDolphinsGrace.java`

> Dolphin's Grace: water slows its holder far less (see {@link DolphinsGrace}).
>
> <p>1.14.4's numbers: beneficial, color 8954814. Its icon is 1.13's own texture, drawn by the client
> class; the two drawing methods are client-only and stripped from a dedicated server's copy of this
> class, so their {@link Minecraft} parameter never reaches a server.

无类级注释：`AIFindWater`、`AIRandomSwim`

## com.canoestudio.retrofutureupdateaquatic.dolphin.client

### `DolphinClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/client/DolphinClient.java`

> The dolphin stream's client side: the renderer, the swimming trail and the Dolphin's Grace icon.
>
> <p>Subscribed for the client only, so a dedicated server never loads it; the two static methods are
> reached from common code that runs only on the client, through calls that name no client type.

无类级注释：`ModelDolphin`、`ParticleDolphin`、`RenderDolphin`

## com.canoestudio.retrofutureupdateaquatic.fish

### `EntityAbstractFish`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityAbstractFish.java`

> 1.13's {@code AbstractFishEntity}: a small water mob that swims about at random, flees players, panics
> when hurt, flops and suffocates on land, and goes into a bucket.
>
> <h2>Why not {@code EntityWaterMob}</h2>
> 1.12.2's water mob extends {@code EntityLiving}, and every AI task fish need (wandering, avoiding,
> panicking) takes an {@code EntityCreature} - 1.13 moved water mobs under it for the same reason. So
> this is a creature with everything {@code EntityWaterMob} has copied in: breathing only in water,
> {@code isNotColliding}, the talk interval, 1-3 experience, not pushed by water.
>
> <h2>Spawning and despawning</h2>
> Fish are current Java's "water ambient" mobs: their own creature type with a cap of 20
> ({@link FishContent#waterAmbient()}), spawning only between 13 blocks under sea level and sea level, in
> water with water above and below, and despawning at once beyond 64 blocks from every player (at random
> beyond 32). A fish from a bucket, or with a name, never despawns and does not count toward the cap.
> A natural spawn brings its whole group with it ({@link FishSpawning}).

### `EntityAbstractGroupFish`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityAbstractGroupFish.java`

> 1.13's schooling fish (cod, salmon, tropical fish): a fish without a leader looks for one of its own
> kind nearby every 10-11 seconds; a leader takes followers up to its school size; followers swim after
> the leader while within 11 blocks. A natural group spawns as one school.

### `EntityAIFishSwim`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityAIFishSwim.java`

> 1.13's {@code RandomSwimmingGoal} for fish: now and then (1 in 40 checks) swim to a random point within
> 10 blocks across and 7 up or down that is water, trying up to 11 points. A schooling fish with a
> leader does not wander.

### `EntityAIFollowSchoolLeader`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityAIFollowSchoolLeader.java`

> 1.13's {@code FollowSchoolLeaderGoal}. Uses no movement bits, as 1.13's goal claims no flags, so it runs
> beside the swim and flee tasks and is asked whenever the task list checks.
>
> <p>A leaderless fish looks for a school every 200-219 ticks. 1.13 counts those down once per check,
> which 1.13 does every tick and 1.12.2 every third, so the wait is kept in world ticks here instead.

### `EntityPufferfish`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityPufferfish.java`

> Pufferfish: puffs up in three stages when something it fears comes within 2 blocks, stings whatever
> touches it while puffed, and deflates when left alone.
>
> <ul>
>   <li>Fears: players in survival or adventure, and every mob except current Java's
>       {@code not_scary_for_pufferfish} ones (turtles, guardians, cod, pufferfish, salmon, squid, tropical
>       fish). 1.12.2 has no aquatic mob type, so those are matched by class and by name.</li>
>   <li>Puffing: half puffed at once, fully after 2 seconds more; once alone, half after 3 seconds and
>       deflated after 5 (1.13's timers).</li>
>   <li>Sting: 1 + puff stage damage (difficulty-scaled for players) and Poison for 3 seconds per stage;
>       the player hears the sting sound.</li>
>   <li>Size: 0.35, 0.49 and 0.7 blocks, the hitbox following the stage.</li>
> </ul>

### `EntityTropicalFish`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityTropicalFish.java`

> Tropical fish: one of 2 shapes x 6 patterns x 15 body colors x 15 pattern colors
> ({@link TropicalFishVariant}). A wild school shares one look; 9 schools in 10 are one of the 22
> predefined common fish; the rest are random and spawn alone. The look goes into a bucket and comes back out of it.

### `FishContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishContent.java`

> Fish: cod, salmon, pufferfish and tropical fish as mobs (entity ids 1-4 of this stream's 1-9), their
> four buckets, their sounds, loot tables, spawn eggs and advancement triggers, and the water ambient
> creature type they spawn under. Spawning is {@link FishSpawning}; the raw fish names, the pufferfish's
> food effects and the fishing trigger are {@link FishEvents}. Off ({@code fish.enabled}), nothing is
> registered and every handler does nothing.

### `FishEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishEvents.java`

> Changes to vanilla's fish items and fishing.
>
> <ul>
>   <li>Eating a pufferfish gives current Java's effects: Poison II for 60 seconds (1.12.2: IV) and
>       Nausea I for 15 seconds (1.12.2: II); Hunger III for 15 seconds is unchanged. The item's own code
>       adds 1.12.2's; while a pufferfish is being eaten, those two are swapped for today's as they are
>       applied.</li>
>   <li>Every item reeled in fires the {@code fishing_rod_hooked} trigger (<i>Fishy Business</i>).</li>
> </ul>
> The raw fish names (Raw Cod, Cooked Cod, Tropical Fish) are only language lines.

### `FishMoveHelper`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishMoveHelper.java`

> 1.13's fish movement controller: turns toward the next path point (at most 90 degrees a tick), eases
> the swim speed toward the wanted one, climbs or dives along the path, and floats up a little while
> its eyes are under water.

### `FishSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishSpawning.java`

> Where and how fish spawn: current Java's water ambient spawn lists, picked by {@link OceanKind} so every
> ocean of every biome mod gets them, and current Java's group sizes.
>
> <table>
>   <tr><th>Where</th><th>Spawns (weight, group)</th></tr>
>   <tr><td>ocean, deep ocean</td><td>cod 10, 3-6</td></tr>
>   <tr><td>cold ocean</td><td>cod 15, 3-6; salmon 15, 1-5</td></tr>
>   <tr><td>frozen ocean</td><td>salmon 15, 1-5</td></tr>
>   <tr><td>lukewarm ocean</td><td>cod 15 (8 when deep), 3-6; pufferfish 5, 1-3; tropical fish 25, 8</td></tr>
>   <tr><td>warm ocean</td><td>pufferfish 15, 1-3; tropical fish 25, 8</td></tr>
>   <tr><td>river, frozen river</td><td>salmon 5, 1-5</td></tr>
> </table>
>
> <h2>Groups</h2>
> 1.12.2's spawner ignores a spawn entry's group size and spawns 1-4 at a time with fresh spawn data each
> time, which would give schools of mixed tropical fish. So the spawner spawns one fish per round
> ({@link EntityAbstractFish#getMaxSpawnedInChunk()}), and that fish brings the rest of its group: as
> current Java does, each member a random step of up to 5 blocks across from the last, at the same
> height, every one checked like a natural spawn, all sharing the first one's spawn data (its school and
> a tropical fish's look). A tropical fish of a random look (1 in 10) spawns alone, as in 1.13.
>
> <p>Natural spawns more than 64 blocks from every player are refused, as current Java never spawns a mob
> beyond the distance at which it despawns.

### `FishTriggers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishTriggers.java`

> The two advancement triggers 1.13 added for fish, which 1.12.2 lacks: {@code filled_bucket} (a mob
> scooped into a bucket) and {@code fishing_rod_hooked} (an item reeled in). Both take 1.12.2's item
> predicate ({@code {"item": "...", "data": n}}) under {@code "item"}, as 1.13's do.

### `ItemFishBucket`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/ItemFishBucket.java`

> A bucket of cod, salmon, pufferfish or tropical fish. Emptying it places water as a water bucket does
> and lets the fish out with what the bucket kept (its name, health, a tropical fish's look); the fish
> never despawns. Dispensers empty it too. A bucket of tropical fish names its fish in the tooltip.

### `SwitchTables`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/SwitchTables.java`

> A {@code switch} on an enum compiles to a lookup in an {@code int[]} that a synthetic class ({@code Biome$1})
> fills in when it first runs, one entry per enum value at that moment. A value added afterwards
> ({@code EnumHelper}) has an ordinal past the end, and the switch throws
> {@code ArrayIndexOutOfBoundsException} instead of taking its default branch.
>
> <p>The mod adds its value before any switch can have run (see {@code FishContent.createWaterAmbient}); this
> is the second line, for a table something filled even earlier: it is replaced by a longer copy whose new
> entries are 0, the default branch.

### `TropicalFishVariant`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/TropicalFishVariant.java`

> A tropical fish's look, packed into one int as 1.13 does (and as its {@code Variant} and
> {@code BucketVariantTag} NBT store it): shape in bits 0-7, pattern in 8-15, body color in 16-23,
> pattern color in 24-31.
>
> <p>2 shapes x 6 patterns make the 12 named types (Kob ... Clayfish); colors are dye metadata, which
> 1.12.2 numbers the same way as 1.13. 22 combinations are the "predefined" common fish with names of
> their own; 9 in 10 wild tropical fish are one of them.
>
> <p>Server-safe: only numbers and translation keys, no client types.

无类级注释：`EntityCod`、`EntitySalmon`

## com.canoestudio.retrofutureupdateaquatic.fish.client

### `FishRenderers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/FishRenderers.java`

> The four fish renderers, ported from 1.14.4's: the swim wiggle, lying on their side out of water, the
> pufferfish's model by puff stage, a tropical fish's body and pattern tinted by its two colors.
>
> <p>Registered from the model registry event, which runs in pre-init before the render manager exists.
> A dedicated server never loads this class: the subscriber is client-side only.

无类级注释：`ModelCod`、`ModelPufferfishBig`、`ModelPufferfishMedium`、`ModelPufferfishSmall`、`ModelSalmon`、`ModelTropicalFishA`、`ModelTropicalFishB`

## com.canoestudio.retrofutureupdateaquatic.kelp

### `BlockKelp`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/BlockKelp.java`

> Kelp: {@code kelp}, the growing top, and {@code kelp_plant}, every piece under it.
>
> <h2>From 1.14.4's KelpTopBlock and KelpBlock, with today's additions</h2>
> <ul>
>   <li>Placed only into full water (a source, or falling water, which becomes a source), on a block with a
>       solid top (not magma) or on kelp.</li>
>   <li>Always waterlogged ({@link Need#REQUIRED}): drained, it goes, with no drop; an empty bucket takes nothing
>       from it ({@link KelpContent#onBucket}).</li>
>   <li>The top grows 14% of random ticks, one block up, while the block above is a water source and it
>       is not fully grown. The piece under a new top becomes {@code kelp_plant}; a plant left with no kelp
>       above becomes a top again.</li>
>   <li>A piece that loses its support breaks a tick later, with its drop, so a column breaks from the
>       bottom up one piece per tick, as 1.13's.</li>
>   <li>Every piece drops one kelp. Breaking leaves its water.</li>
>   <li><b>Today's:</b> bone meal grows the top one block (1.16); shears on the top stop its growth for good
>       (1.18).</li>
> </ul>
>
> <h2>Age in sixteen steps</h2>
> 1.13's top has 26 ages (0-25); a 1.12.2 block has 16 metadata values. So {@link #AGE} runs 0-15, and a
> new top takes the next age only 15 times in 25 (otherwise it keeps its parent's). Starting from a
> random age 0-14, the expected height a placed kelp grows to is then the same as 1.13's from its random
> 0-24, and age 15 is "fully grown", which is also what shears set.

### `BlockSeagrass`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/BlockSeagrass.java`

> Seagrass and tall seagrass, from 1.14.4's SeaGrassBlock and TallSeaGrassBlock.
>
> <ul>
>   <li>Placed only into full water (a source, or falling water, which becomes a source) on a block with a
>       solid top, not magma. Always waterlogged ({@link Need#REQUIRED}): drained, it goes, with no drop; an
>       empty bucket takes nothing from it.</li>
>   <li>Replaceable, like grass: placing a block into it takes its place.</li>
>   <li>Drops nothing unless cut with shears: one seagrass, or two from tall seagrass.</li>
>   <li>Bone meal turns seagrass into tall seagrass when the water above is a still source.</li>
>   <li>Tall seagrass is two blocks, {@link #HALF} lower and upper; either half going takes the other.</li>
> </ul>
>
> <p>Shears are handled in {@link #harvestBlock}, not through Forge's {@code IShearable}: Forge's shears
> set an {@code IShearable} block to air directly, which takes its water with it, and seagrass has to leave
> its water.

### `KelpContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/KelpContent.java`

> Kelp, dried kelp, the dried kelp block and seagrass.
>
> <p>Registers the blocks and items, kelp's smelting, the dried kelp block's recipes and fuel, compost
> values for a composter if one is installed, and the generator ({@link KelpGenerator}). Underwater bone
> meal is {@link UnderwaterBonemeal}. An empty bucket takes nothing from kelp or seagrass ({@link #onBucket}). Off ({@code kelp.enabled}), nothing is registered and everything
> here does nothing.

### `KelpGenerator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/KelpGenerator.java`

> Kelp forests and seagrass meadows in newly generated chunks, with 1.14.4's numbers.
>
> <h2>Where</h2>
> By {@link OceanKind}, so it follows 1.13's ocean biomes when they are installed and the temperature
> noise when they are not:
> <table>
>   <tr><th></th><th>kelp (per chunk, noise-biased)</th><th>seagrass tries, tall share</th></tr>
>   <tr><td>warm</td><td>none</td><td>80, 30%</td></tr>
>   <tr><td>lukewarm</td><td>up to 80</td><td>80, 30% (deep: 80%)</td></tr>
>   <tr><td>normal</td><td>up to 80</td><td>48, 30% (deep: 80%)</td></tr>
>   <tr><td>cold</td><td>up to 120</td><td>32, 30% (deep: 40, 80%)</td></tr>
>   <tr><td>frozen</td><td>none</td><td>none</td></tr>
>   <tr><td>river</td><td>none</td><td>48, 40%</td></tr>
>   <tr><td>swamp</td><td>none</td><td>64, 60%</td></tr>
> </table>
> Warm oceans have seagrass as today's game does (1.14.4 had none there).
>
> <h2>How</h2>
> Kelp: as 1.14.4's {@code KelpFeature} and {@code TOP_SOLID_HEIGHTMAP_NOISE_BIASED} placement - the
> number of tries is {@code ceil(noise(x/80, z/80) * ratio)}, so kelp comes in forests with bare floor
> between; each try grows a column of 1-11 from the ocean floor that stops below the surface. Seagrass:
> as {@code SeaGrassFeature}, each try at its own spot anywhere in the chunk, as today's game spreads it ({@code count}
> then {@code in_square}). (1.14.4's single spread of 8 around one point clustered it on chunk corners.) Positions stay inside the
> area vanilla decorates (the chunk offset by 8), so nothing generates into an unloaded neighbor.
>
> <p>Not in a world whose generator runs today's generation ({@link ModernWorlds}: Caves &amp; Cliffs Backport's 1.18
> terrain), which places 1.18.2's kelp and seagrass itself, with this mod's blocks. Nor in a superflat world without
> {@code decoration}, as vanilla's own features ({@code FlatWorlds}).

### `UnderwaterBonemeal`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/UnderwaterBonemeal.java`

> Bone meal under water, from 1.14.4's {@code BoneMealItem.growSeagrass}: used on the sea floor (or by a
> dispenser into water) it spreads seagrass over the floor around, and grows some of the seagrass already
> there tall. In warm oceans a quarter of it is coral and coral fans instead, when the coral stream is on
> (looked up by name).
>
> <p>Through Forge's {@link BonemealEvent}, which both a player's bone meal and a dispenser's fire. A player
> aims at the floor, so the water is the block beside the face they aimed at; a dispenser aims at the
> water itself.

## com.canoestudio.retrofutureupdateaquatic.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/lookfeel/LookAndFeel.java`

> Stream Lf: 1.13's look and feel, the changes 1.13 made beyond its content. RetroFutureCore owns every piece only
> one version can have at a time (panorama, splash list, world-loading screen, options, F3 keys, fog) and shows
> the newest installed version's; this class declares 1.13 installed and hands Core what stays this mod's:
>
> <ul>
>   <li>1.13-pre1: the ocean panorama (1.13.2 jar's six faces) and its {@code panorama_overlay.png}, the gradient
>       1.13 draws over the panorama in place of 1.12.2's two;</li>
>   <li>the underwater fog (stream W), one step of Core's fog pipeline, and the underwater music
>       ({@code music.under_water}, Core's in-game music owner), client side ({@code lookfeel.client}).</li>
> </ul>
> Since RetroFutureCore 1.4.7, Core itself has 1.13's other pieces, whichever backport is installed: Biome Blend,
> Command Suggestions, F3 + C and F3 + I, 1.13's F3 text, the furnace's recipe book and its textures, 1.13's splashes,
> Allow Snooper off by default and vanilla's text as 1.13.2 words it. Their option ids are still this mod's
> ({@code retrofutureupdateaquatic:biome_blend_radius}), so saved values carry over.

## com.canoestudio.retrofutureupdateaquatic.lookfeel.client

### `LookAndFeel113`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/lookfeel/client/LookAndFeel113.java`

> 1.13's in-game music, a step of RetroFutureCore's music owner (1.13-pre1): under water in an ocean or river the
> underwater music (Axolotl, Dragon Fish, Shuniji), 1.14.4's {@code getSituationalMusic}: kept while it plays, never
> in place of the nether, End or a dimension's own music, and not when the game music is already playing. 1.13's F3
> text is RetroFutureCore's since Core 1.4.7.

### `LookAndFeelClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/lookfeel/client/LookAndFeelClient.java`

> Stream Lf's client side: the underwater fog step ({@link UnderwaterFogStep}) and the underwater music
> ({@link LookAndFeel113}). F3 + C, F3 + I, 1.13's F3 text and Biome Blend are RetroFutureCore's since Core 1.4.7.

### `UnderwaterFogStep`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/lookfeel/client/UnderwaterFogStep.java`

> 1.13's underwater visibility as one step of RetroFutureCore's fog pipeline. The fog itself is stream W's
> ({@link WaterClient#fogColor}, {@link WaterClient#fogDensity}), unchanged; Core runs it on Forge's fog events
> with every other version's fog steps, oldest version first.

## com.canoestudio.retrofutureupdateaquatic.mechanics

### `AdvancementHover`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/AdvancementHover.java`

> The text shown when hovering an advancement's name in chat ("has made the advancement [...]") is all in the
> advancement's color, its description included: green, or dark purple for a challenge (1.13-pre7; 1.14.4's
> {@code Advancement} constructor applies the frame's color to the title and appends the description to it, where
> 1.12.2 colored the title only).
>
> <p>Each loaded advancement's name keeps its hover event object's place; its text is replaced. Advancements load
> again on {@code /reload}, so each server tick checks whether the root of the story tab is still the one edited.

### `BannerMarkers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BannerMarkers.java`

> Banner markers on maps (1.13, 18w10a; 1.14.4's {@code MapBanner}, {@code MapData.tryAddBanner} and
> {@code removeStaleBanners}). Using a filled map on a banner adds a marker in the banner's color, with its name under
> it when the banner was named; using it again on the same banner takes the marker off. A marker goes when a player
> holding the map comes within reach of the map's update (128 blocks) and the banner is gone or changed.
>
> <p>1.12.2's map decorations carry a type in 4 bits and no name, so the markers are kept beside the map: in this
> world data (one list per map, by map name) and sent to clients in {@link PacketBannerMarkers}, which draw them
> ({@code mechanics/client/BannerMarkersClient}) as 1.14.4 draws a banner decoration.

### `BeaconSounds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BeaconSounds.java`

> 1.13's beacon sounds (18w19a; 1.14.4's {@code BeaconTileEntity}): a working beacon hums every 80 ticks when it
> applies its effects, sounds when it starts and stops working (its pyramid or beam completed or broken, or the beacon
> broken), and when a player picks its powers. The sounds are 1.13's files.
>
> <p>1.12.2's beacon updates its level every 80 ticks of world time; after the world's tick on those ticks each loaded
> beacon's level ({@code getField(0)}) is compared with the one seen before. A beacon seen for the first time (loaded)
> makes no start sound. Powers: a beacon screen whose primary or secondary power changed (1.12.2 sets them when the
> player confirms) plays the select sound.

### `BedExplosion`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BedExplosion.java`

> A bed that explodes where beds don't work (the Nether, the End) kills with its own death message (1.13, 17w48a;
> 1.14.4's {@code DamageSource.netherBedExplosion}, today's {@code badRespawnPoint}): "Steve was killed by
> [Intentional Game Design]", the link going to the bug report MCPE-28723.
>
> <p>1.12.2's bed blows up through a plain {@code newExplosion} with no source. The bed used is noted when the player
> clicks it; when that explosion goes off (Forge's detonate event, the same tick), this deals its damage and knockback
> itself, exactly as 1.12.2's {@code Explosion.doExplosionA} would, but with the bed's damage source, and takes the
> entities off vanilla's list.

### `BlockChanges`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BlockChanges.java`

> 1.13's smaller changes to existing blocks that events can make:
>
> <ul>
>   <li>flowing water and lava no longer spread on random ticks (17w50a): 1.12.2 random-ticks both, which runs their
>       spreading at random as well as when a neighbor changes;</li>
>   <li>Silk Touch on a snow layer drops the layer itself, one per layer (17w48a; current Java);</li>
>   <li>a 2 x 2 spruce grown from saplings turns the ground around it to podzol (1.13; 1.14.4's
>       {@code MegaPineTree.place} ends with {@code generateSaplings}, which 1.12.2 runs only in world generation).</li>
>   <li>infested blocks break instantly and wear no tool (1.13's {@code SilverfishBlock}: strength 0, resistance 0.75).
>       1.17 made them take half their host block's time, which Caves &amp; Cliffs Backport does: with 1.17 or later
>       installed they are left alone.</li>
> </ul>

### `BlockShape`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BlockShape.java`

> A block's 1.13 outline shape as edges, block-relative (0 to 1), for the outline drawn around the block looked at
> (1.13, 17w47a: "blocks with a collision box now have matching bounding boxes").
>
> <p>1.13 outlines a block by its shape ({@code VoxelShape}), and draws the shape's edges: the lines where its
> surface turns, not the boxes it was built from. 1.12.2 outlines one box. Here:
> <ul>
>   <li>a hopper, anvil and cauldron get 1.14.4's shapes (their 1.12.2 collision is a plain box or misses the
>       spout);</li>
>   <li>any other block whose collision is two or more boxes (stairs, fences, panes, iron bars, brewing stands, end
>       portal frames with an eye, piston heads, chorus plants, other mods' blocks) is outlined by those boxes, cut at
>       the top of the block (fences and walls collide 1.5 high; their 1.13 outline is 1 high);</li>
>   <li>everything else (one box: full blocks, slabs, soul sand, snow) keeps 1.12.2's outline: {@link #edges} gives
>       null.</li>
> </ul>
> Edges come from the shape on the grid of its own box coordinates, as {@code VoxelShape.forEachEdge}: a grid line is
> an edge where the four cells around it are not all filled or all empty, and not two side by side.

### `ChestPairing`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/ChestPairing.java`

> 1.13's chest pairing (patch P11, {@code asm/ChestPairingPatch}): which chest a chest is joined to is stored, as
> 1.13's {@code type} property (single, left, right) stores it, instead of 1.12.2's "any chest of the same kind beside
> it". So two single chests can stand side by side (place the second while sneaking), and a chest can be placed beside
> a double chest or between two chests and stays single.
>
> <p>Stored in the chest tile entity's Forge data ({@code getTileData()}, saved with it and sent to clients with the
> chunk) under {@link #KEY}: -1 single, else the {@link EnumFacing#getIndex() index} of the direction to the other
> half. A chest without it (from before this, or placed by a structure or command) pairs as
> 1.12.2 would, with a neighbor of the same kind that has no stored pairing either and pairs back; the server then
> stores that. A stored pairing counts only while the other half stores the way back to it.
>
> <p>Placement is 1.13's {@code ChestBlock.getStateForPlacement}: the chest faces the player; placed while sneaking
> against the side of a single chest it joins that chest (taking its facing); placed while sneaking otherwise it stays
> single; placed normally it joins a single chest of the same kind on its left or right that faces the same way.
> Breaking a half leaves the other single.
>
> <p>Only vanilla's chest and trapped chest (and their own tile entity class) are handled; another mod's chest
> subclass keeps 1.12.2's rules. Off ({@code mechanics.chestPairing}), everything is 1.12.2's, stored pairings are
> kept but not used.

### `Commands113`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/Commands113.java`

> Two of 1.13's changes to 1.12.2's commands that keep their 1.12.2 syntax:
>
> <ul>
>   <li>{@code /time set noon} and {@code /time set midnight} (18w01a: 6000 and 18000, beside 1.12.2's day and night).
>       Game Drops Backport's {@code /time} (26.1's world clocks) has them already and is left in place when
>       installed.</li>
>   <li>{@code /give} takes more than a stack and gives it as several stacks (1.13's {@code GiveCommand.giveItem}),
>       up to 100 stacks as current Java allows; 1.12.2 refused more than one stack.</li>
> </ul>
> Each replaces vanilla's command of the same name.

### `EntityFloorItemFrame`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/EntityFloorItemFrame.java`

> 1.13's item frame on a floor or a ceiling (17w50a). 1.12.2's {@code EntityHanging} takes only the four
> horizontal facings (its facing check, its box, its saved {@code Facing}), so a frame facing up or down is
> this subclass of the vanilla frame: everything that works with item frames (maps, comparators, rotating the
> item, breaking, dropping, picking) works with it.
>
> <p>From 1.14.4's {@code ItemFrameEntity}: a frame facing up or down has pitch -90 or 90 and yaw 0; its box is
> 12 pixels wide each way and 1 pixel thick, pressed against the block it is on; it stays while that block is
> solid and no other hanging entity overlaps it. {@code Facing} is saved as 1.13 saves it, the facing's index
> (0 down, 1 up, then north, south, west, east).

### `FurnaceXp`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/FurnaceXp.java`

> A furnace keeps the experience of what it smelts (1.13, as 1.14.4's {@code AbstractFurnaceTileEntity.recipeAmounts}),
> and gives all of it to the player who next takes from its output slot, however many items they take (shift-click
> too), or drops it when the furnace is broken (current Java). Items a hopper pulls out still count. Patch P12
> ({@code asm/FurnaceXpPatch}) calls these three hooks.
>
> <p>Only vanilla's own furnace ({@code TileEntityFurnace} itself): another mod's subclass (Village &amp; Pillage's
> smoker and blast furnace smelt in their own code) keeps 1.12.2's experience on taking. What was smelted is saved in
> the furnace's Forge data as output item and count, since 1.12.2's smelting recipes have no ids; the experience is
> {@code FurnaceRecipes.getSmeltingExperience} of that output, rounded per output as 1.14.4 rounds per recipe.

### `MechanicsContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/MechanicsContent.java`

> 1.13's changes to how existing things behave ({@code mechanics} settings). Most of them are patches
> ({@link MechanicsHooks}); this class has the ones that are events:
>
> <ul>
>   <li>item frames on floors and ceilings ({@link EntityFloorItemFrame}, always registered so a world keeps
>       them whatever the setting);</li>
>   <li>signs, banners, heads and redstone dust make their place sound (1.13, 17w47a). 1.12.2's items for them are
>       not {@code ItemBlock}s and play nothing; Forge's place event (server side) gives the block placed, and its
>       sound type's place sound plays for everyone around, at {@code ItemBlock}'s volume and pitch.</li>
> </ul>
> Squid spawning is {@link SquidSpawning}; the block outline is the client's {@code ShapedOutlines}.

### `MechanicsHooks`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/MechanicsHooks.java`

> What the mechanics patches (package {@code asm}, {@code docs/PATCHES.md} P7 to P10) call. Each answers as
> 1.12.2 does when its setting is off.

### `PacketBannerMarkers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/PacketBannerMarkers.java`

> Server to client (packet id 90): every banner marker of one map, placed as 1.14.4's {@code MapData.updateDecorations}
> places a decoration (half-pixel steps from the map's center, a banner's rotation of 180 degrees).

### `SquidSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/SquidSpawning.java`

> Squid spawn only in oceans and rivers (1.13.1, 18w31a; current Java).
>
> <p>1.12.2's {@code Biome} constructor gives every biome a squid entry (weight 10, groups of 4) among its water
> creatures, so squid spawn in swamp water, ponds and lakes anywhere. 1.13.1 kept them to rivers, oceans and
> beaches; 1.14 dropped the beaches, and from then on (1.14.4's biome classes, current Java) only the oceans and
> rivers list squid. Current Java wins (docs/PLAN.md): oceans and rivers.
>
> <ul>
>   <li>At load complete, once every mod has made its biomes and spawn lists, the squid entry ({@code EntitySquid}
>       exactly, not subclasses such as another mod's glow squid) comes out of every biome that is neither
>       {@link BiomeDictionary.Type#OCEAN} nor {@link BiomeDictionary.Type#RIVER}. The other water creatures keep
>       their weights, as in 1.13.1's lists.</li>
>   <li>A natural squid spawn anywhere else (an entry a mod adds later, or {@code WorldEvent.PotentialSpawns}) is
>       refused. Spawners, eggs and commands are left alone.</li>
> </ul>
> The ocean and river squid entries keep their 1.12.2 weight here: this mod's dolphins are weighted against it.

## com.canoestudio.retrofutureupdateaquatic.mechanics.client

### `BannerMarkersClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/BannerMarkersClient.java`

> Draws banner markers on maps as 1.14.4's {@code MapItemRenderer} draws a banner decoration: its icon from 1.13's
> map icon sheet and, for a named banner, the name under it on a dark backing, on held maps and in item frames.
>
> <p>Each frame, before anything renders, the markers the server sent go into the client's map data as decorations of
> {@link BannerDecoration}, which draws itself through Forge's {@code MapDecoration.render(int)} (vanilla's map
> renderer asks it first and skips its own drawing when it answers true). The client's decorations are replaced
> whenever a map packet arrives, which is handled before this runs, so a marker never misses a frame.

### `ClientChanges`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/ClientChanges.java`

> Two of 1.13's small client changes:
>
> <ul>
>   <li>the player list (Tab) sorts names ignoring case (18w06a; 1.14.4's {@code PlayerTabOverlayGui.PlayerComparator}
>       compares names with {@code compareToIgnoreCase}): spectators last, then by team, then by name;</li>
>   <li>clicking an item in the Creative inventory's item grid selects the search text, which shows it grayed and lets
>       the next typing replace it (17w50a; 1.14.4's {@code CreativeScreen.handleMouseClick}).</li>
> </ul>

### `LeverParticles`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/LeverParticles.java`

> P15: a lever that is on gives off a small redstone particle now and then (1.13, 17w48a; 1.14.4's
> {@code LeverBlock.animateTick}): a quarter of its display ticks, at the tip of the handle, half a redstone
> torch's size. Called from {@code BlockLever.randomDisplayTick}, which the patch adds; client only.

### `MechanicsClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/MechanicsClient.java`

> The mechanics stream's client side: the floor and ceiling item frame's renderer, and 1.13's shaped outline around
> the block looked at ({@link BlockShape}). The outline is drawn as vanilla's box is (black at 40%, 2 pixels wide, no
> depth writes, pulled toward the camera as 1.14.4's is); a block {@link BlockShape} has no shape for keeps
> vanilla's box.

### `RenderFloorItemFrame`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/RenderFloorItemFrame.java`

> 1.12.2's {@code RenderItemFrame}, turned by the frame's pitch as well as its yaw, as 1.14.4's
> {@code ItemFrameRenderer} is ({@code rotate X by pitch, then Y by 180 - yaw}, about the middle of the frame's
> block), so a frame facing up lies on the floor and one facing down hangs under a ceiling. The name tag sits just in
> front of the frame.

## com.canoestudio.retrofutureupdateaquatic.mobs

### `EntityAISquidFlee`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/EntityAISquidFlee.java`

> 1.14.4's {@code SquidEntity.FleeGoal}: while the squid is in water and whoever last hurt it is within 10
> blocks, it swims straight away from them, at up to three times its random swimming speed when they are
> close, slower as they get further, and never up out of the water.
>
> <p>No mutex, as in 1.14.4: it runs alongside the squid's random swimming and, being started after it,
> sets the swimming direction last each tick. It only steers; it changes no goal list.

### `MobsContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/MobsContent.java`

> 1.13's changes to mobs 1.12.2 already has. Nothing new is registered but seven sound events; everything
> else is events, and AI tasks added to (or removed from) a mob when it joins a world, never from inside a
> goal.
>
> <ul>
>   <li>{@link UndeadInWater}: zombies, skeletons and undead horses sink, no undead mob drowns, baby
>       zombies burn in daylight.</li>
>   <li>{@link SquidInk}: a hurt squid squirts ink and flees.</li>
>   <li>{@link PolarBearSpawning}: polar bears spawn on the ice of frozen oceans.</li>
>   <li>{@link ParrotImitation}: parrots imitate phantoms and drowned.</li>
>   <li>{@link SkeletonHorses}: skeleton horses keep their rider under water and are fast there; their
>       underwater sounds are swapped in on the client.</li>
> </ul>
>
> Off ({@code mobs.enabled}), every part does nothing and no sound is registered.

### `PacketSquidInk`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/PacketSquidInk.java`

> Server to client (packet id 65): a squid squirted ink. Carries what current Java's {@code spawnInk} uses
> to aim its 30 particles - the squid's position and its body's pitch and yaw - so the client makes them
> (1.12.2 has no squid ink particle to send).

### `ParrotImitation`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/ParrotImitation.java`

> Parrots imitate phantoms and drowned (1.13), through Forge's own list of mobs parrots imitate
> ({@link EntityParrot#registerMimicSound}): a parrot then imitates them as it does the others - now and
> then when one is within 20 blocks, and once in a while at random.
>
> <p>Phantoms and drowned are other streams' mobs, found by name ({@code retrofutureupdateaquatic:phantom},
> {@code retrofutureupdateaquatic:drowned}); a mob whose stream is off or missing is simply not added. The
> sounds are 1.13's own events: {@code entity.parrot.imitate.phantom} is the phantom's ambient sound at
> pitch 1.7 and volume 0.6, {@code entity.parrot.imitate.drowned} the drowned's at pitch 1.8 and volume
> 0.6 (sounds.json points at those streams' events by name, as vanilla's does), with the parrot's own
> subtitles.

### `PolarBearSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/PolarBearSpawning.java`

> Polar bears spawn on the ice of frozen oceans (1.13).
>
> <p>Current Java's rule ({@code PolarBear.checkPolarBearSpawnRules}): in a frozen or deep frozen ocean a
> polar bear spawns only on ice, in light above 8; anywhere else, as any animal, on grass. Frozen oceans
> also list polar bears (weight 1, groups of 1-2). Here "frozen ocean" is {@link OceanKind#FROZEN}: 1.12.2's
> frozen ocean, the oceans stream's frozen oceans, and any other mod's snowy ocean.
>
> <p>1.12.2 never spawns anything on ice: ice is not solid enough for its spawn placement check, and its
> animals need grass. So, with no patch:
> <ul>
>   <li>the polar bear gets its own placement type, vanilla's on-ground check or standing on ice;</li>
>   <li>Forge's spawn check event gives current Java's answer for a polar bear in a frozen ocean (yes on
>       ice in light above 8, no anywhere else there), which covers the regular spawning cycle;</li>
>   <li>chunk generation, which 1.12.2 runs with the on-ground check written in, gets the polar bears' part
>       of it again once the chunk is fully populated - its ice is frozen only at the end - with the ice
>       allowed;</li>
>   <li>every frozen ocean without a polar bear entry gets one, at post-init.</li>
> </ul>
> Spawners are left alone, as are polar bears outside frozen oceans. A superflat world spawns nothing at generation
> (1.12's {@code ChunkGeneratorFlat}), so neither does this.

### `SkeletonHorses`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/SkeletonHorses.java`

> Skeleton horses under water (1.13): they keep their rider, and they are fast there.
>
> <h2>Keeping the rider</h2>
> 1.12.2 throws any rider off a living mount once the rider's eyes are under water: the check is in the
> rider's own tick ({@code EntityLivingBase.onEntityUpdate}) and asks the mount
> ({@code shouldDismountInWater}), which a vanilla horse cannot answer differently without a patch.
> Current Java's skeleton horse says no ({@code canBeRiddenInWater}). So that one dismount is cancelled
> through Forge's mount event: when the mount is a skeleton horse, the rider is under water, and the
> dismount was called straight from that check. The last part is read from the call stack, only in that
> already rare case, so a rider still gets off by sneaking, dying, teleporting or anything else.
>
> <h2>Speed</h2>
> Current Java's skeleton horse keeps 96% of its speed each tick in water ({@code getWaterSlowDown}) where
> other mobs keep 80%. The slow-down is applied at the end of a tick's movement; at the start of the next
> tick, before it moves again, the horse's horizontal motion is scaled by 0.96 / 0.8 - the same as if the
> slow-down had been 0.96. This runs where the horse's movement is worked out: on the server, or on the
> client of the player steering it.
>
> <p>Sinking (no swim goal) is {@link UndeadInWater}'s; the underwater sounds are the client's
> ({@code client/MobsClient}).

### `SquidInk`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/SquidInk.java`

> Squid squirt ink and flee when hurt (1.13).
>
> <p>Current Java's squid, once hurt by something it can blame ({@code getRevengeTarget}), plays its
> squirt sound and blows 30 ink particles out behind itself; and a flee goal (priority 1, alongside its
> random swimming) steers it away from that attacker while the attacker is within 10 blocks.
>
> <p>1.12.2 has no hook after a hit lands, so a hit that got through to damage marks the squid, and the
> squid squirts at the start of its next tick if it then has someone to blame - which is when 1.12.2 has
> set it. The ink particles are drawn by the client from one packet ({@link PacketSquidInk}); the goal is
> added when the squid joins a world. Every {@link EntitySquid}, other mods' subclasses included.

### `UndeadInWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/UndeadInWater.java`

> Undead mobs and water, and baby zombies in the sun, as 1.13 and current Java have them.
>
> <h2>Sinking</h2>
> 1.12.2's zombies, skeletons and horses keep afloat with a swim goal that jumps them up whenever they are
> in water; current Java's zombies (with husks, zombie villagers and zombie pigmen), skeletons (with strays
> and wither skeletons) and skeleton and zombie horses have none, so they sink and walk along the bottom.
> When such a mob joins a world its swim goal is taken out and its ground navigator stops planning paths
> along the water's surface. Other mods' subclasses of these mobs are included; other undead mobs and the
> drowned (which has its own swimming) are not touched.
>
> <h2>Breathing</h2>
> Current Java's undead never run out of air. 1.12.2's do, which a sinking zombie would quickly show: every
> undead mob (by creature attribute, so other mods' too) has its air held full at the start of its tick,
> before vanilla takes a breath away.
>
> <h2>Baby zombies</h2>
> 1.12.2 leaves baby zombies out of burning in daylight; 1.13 burns them like adults. A baby that would
> burn as an adult (its kind burns at all, so not a husk) gets the adult's exact check at the start of its
> tick: bright sky above its eyes, chance by brightness, the helmet worn down instead if it has one.

## com.canoestudio.retrofutureupdateaquatic.mobs.client

### `MobsClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/client/MobsClient.java`

> The stream's client side. FML loads this class only on a client.
>
> <ul>
>   <li>Squid ink: the 30 particles of current Java's {@code Squid.spawnInk}, from {@code PacketSquidInk}.</li>
>   <li>Skeleton horses' underwater sounds (1.13). A 1.12.2 entity's sounds reach the client as plain
>       positioned sounds, with nothing saying whose they are, and the server cannot change what a vanilla
>       horse plays without a patch. So the client swaps them as they arrive: a sound played exactly where a
>       skeleton horse is, and where no other mob is closer, is that horse's. Its ambient sound with its
>       eyes under water becomes {@code ambient_water}; its swimming sound becomes 1.14.4's
>       {@code SkeletonHorseEntity.getSwimSound} choice (steps and gallops on the bottom, swimming off
>       it) at that method's volumes.</li>
> </ul>

### `ParticleSquidInk`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/client/ParticleSquidInk.java`

> 1.14.4's {@code SquidInkParticle}: a black puff on vanilla's generic smoke sprites (1.12.2's particle
> sheet indices 0-7, which 1.14's {@code generic_0}..{@code generic_7} are), shrinking through them from
> the largest, fading out over its second half, drifting with its starting speed, sinking only in air.
> Always drawn fully bright.

## com.canoestudio.retrofutureupdateaquatic.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/network/NetworkHandler.java`

> The mod's one network channel.
>
> <h2>Packet ids</h2>
> Each stream owns a block of five ids (see {@code docs/PLAN.md}) and registers its packets here, inside
> its own block, so two streams can never pick the same number and merges stay mechanical:
>
> <pre>
>   0-4   common          25-29 dolphins      50-54 oceans
>   5-9   kelp            30-34 phantoms      55-59 bubbles
>   10-14 coral           35-39 trident       60-64 blocks
>   15-19 fish            40-44 conduit       65-69 mobs
>   20-24 turtles         45-49 structures    70-74 water
>   75-79 swimming        80-84 waterlogging  85-89 woodset
>   90-94 mechanics
> </pre>
>
> <p>The channel name is short because Forge caps channel names at 20 characters, one fewer than the
> mod id.

## com.canoestudio.retrofutureupdateaquatic.ocean

### `BiomeAquaticOcean`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/BiomeAquaticOcean.java`

> One of 1.13's temperature oceans: warm, lukewarm, cold and their deep forms. Frozen ones are
> {@link BiomeFrozenOcean}.
>
> <h2>Floors</h2>
> 1.14.4's surface builder configurations, as three blocks: the top and filler of shallow floors near the
> surface, and the one block laid on deep floors (vanilla 1.12.2 always uses gravel there):
> <table>
>   <tr><th></th><th>top, filler</th><th>deep floor</th></tr>
>   <tr><td>warm</td><td>sand, sand</td><td>sand</td></tr>
>   <tr><td>lukewarm (and deep)</td><td>grass, dirt</td><td>sand</td></tr>
>   <tr><td>cold (and deep), frozen (and deep)</td><td>grass, dirt</td><td>gravel</td></tr>
> </table>
> Clay, sand and gravel disks come from vanilla's decorator, which places the same three kinds as 1.13.
>
> <h2>Numbers</h2>
> 1.14.4's biome classes: depth -1.0 or -1.8 (deep), scale 0.1, temperature 0.5, downfall 0.5, and their
> squid and polar bear spawns. Fish, dolphins and drowned are the other streams' to add; they find these
> biomes through {@link OceanKind}.

### `BiomeFrozenOcean`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/BiomeFrozenOcean.java`

> The frozen ocean and the deep frozen ocean.
>
> <h2>Temperature</h2>
> 1.13 gives both oceans a patchy temperature (today's game calls it the "frozen" temperature modifier):
> where two noises agree, the temperature is 0.2 instead of the biome's own, so a frozen ocean (0.0) has
> open water in patches and a deep frozen ocean (0.5) none frozen at all. 1.12.2's
> {@code Biome.getTemperature} is final, so {@link #temperatureAt} computes it, and this stream uses it
> wherever the world is generated: the surface ice laid with the terrain, the ice and snow laid at
> population ({@link OceanTerrain#freeze}). During play vanilla's weather sees the biome's own
> temperature, so open patches of a frozen ocean can freeze over in time; a deep frozen ocean never does.
>
> <h2>Icebergs</h2>
> Two kinds, as 1.13:
> <ul>
>   <li>the large packed ice masses with snow on top raised by 1.14.4's {@code FrozenOceanSurfaceBuilder}
>       as the terrain is laid ({@link #genTerrainBlocks});</li>
>   <li>decorated icebergs of packed ice (one chunk in 16) and of blue ice (one in 200), and blue ice
>       growing on packed ice under water ({@link Icebergs}), at decoration.</li>
> </ul>
> Blue ice is the owning mod's when it is installed, else this mod's copy; with neither there is none.

### `BopClimate`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/BopClimate.java`

> Ocean temperatures from Biomes O' Plenty's own climate, for its world type.
>
> <p>BoP's map ({@code BiomeProviderBOP}) gives every ocean cell plain ocean or deep ocean, whatever its climate, so
> 1.13's independent temperature noise would put frozen oceans beside savanna. In a BoP map the temperature comes
> from BoP's temperature layer instead: the one its {@code tempScheme} setting chose (latitude bands, small, medium or
> large zones, or random), the same instance {@code GenLayerClimate} reads to place the land biomes. Its heat runs from
> 0 (ice cap and tundra) to 8 (tropical, hot desert and wasteland) and maps 1/2/3/2/1 onto frozen, cold, normal,
> lukewarm and warm, about the shares 1.13's noise gives. The coast rule and deep forms stay 1.13's. RetroFutureCore's
> ocean biome weights move those cuts, measured on the map, so each ocean's share scales the way it does on the noise
> ({@link Heat}).</p>
>
> <p>BoP is never linked against: the climate is found by walking the finished map's layers, which also counts the
> zooms from BoP's biome cells (256 blocks at the default biome size) to the map. Any other map returns null and keeps
> the noise, so vanilla worlds are unchanged.</p>

### `Icebergs`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/Icebergs.java`

> 1.14.4's {@code IcebergFeature} and {@code BlueIceFeature}, line for line, for 1.12.2's world.
>
> <p>An iceberg is centered at sea level on the given column and reaches at most 11 blocks out, so a
> caller that centers it 12-19 blocks into the area it decorates keeps it inside the four loaded chunks.
> Blocks are set without neighbor or observer updates: 1.12.2's flag 2 alone still reads all six
> neighbors for observers, which would load the next chunk for a block on the area's edge.
>
> <p>The cave carved into an iceberg can reach up to 16 blocks from its center, past the four loaded
> chunks; only blocks in loaded chunks are carved, so it never loads a chunk (1.13 decorates a 3 x 3 chunk
> region and has the room).

### `OceanChunks`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanChunks.java`

> Which chunks have 1.13's ocean temperatures in their biomes, so {@link OceanKind} knows where a vanilla
> ocean is 1.13's normal ocean and where it is an ocean from before, whose temperature still comes from
> the noise.
>
> <h2>As vanilla handles old chunks</h2>
> Vanilla never rewrites the biomes of a chunk it has already generated: a 1.12 chunk loaded by 1.13 keeps
> its plain oceans, and vanilla tells old chunks from new ones by what the chunk's own data says (its data
> version). This does the same with one flag of its own in the chunk's saved data,
> {@code retrofutureupdateaquatic:OceanTemperatures}:
> <ul>
>   <li>a chunk generated now has the temperatures if the world's biome map does - the map has this
>       stream's layers ({@link OceanLayers}), which a flat or debug world, another dimension, or a world
>       type that builds its own map does not;</li>
>   <li>a chunk loaded from disk has them only if its data has the flag, so every chunk generated before
>       the stream was on keeps the noise, however often it is saved again;</li>
>   <li>a chunk not loaded is what the map would make there now.</li>
> </ul>
> A client knows nothing of a chunk's saved data, so on the client only the map counts.

### `OceanContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanContent.java`

> 1.13's ocean biomes: warm, lukewarm, cold and frozen oceans and the deep lukewarm, deep cold and deep
> frozen oceans (no deep warm ocean: 1.13 never generated it and today's game has removed it).
>
> <p>Registers the seven biomes, declares each to {@link OceanKind} so every stream's generation follows
> it, and turns on the generation hooks in {@link OceanTerrain}. Vanilla's ocean and deep ocean become
> 1.13's "normal" temperature in chunks these biomes' map made: that is exactly where they still generate
> ({@link OceanChunks}).
> Off ({@code oceans.enabled}), nothing is registered and no hook runs.
>
> <p>Biome names: 1.12.2 has no translation for biome names (vanilla's are English strings too, shown only
> in the debug screen), so each is 1.18's English name, checked against 1.18's language file by
> {@code tools/ocean/generate.py}.

### `OceanLayers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanLayers.java`

> Puts 1.13's ocean temperatures into the biome map, through Forge's biome generation event.
>
> <h2>How 1.13 does it</h2>
> Beside the land layers runs an ocean temperature map: improved noise sampled once per 256 blocks
> ({@code OceanLayer}: above 0.4 warm, above 0.2 lukewarm, below -0.4 frozen, below -0.2 cold, else
> normal), zoomed six times to the biome map's 4-block scale. At the very end, after rivers are mixed in,
> {@code MixOceansLayer} gives every ocean cell the temperature under it, with two exceptions within 8
> cells (32 blocks) of land: warm becomes lukewarm and frozen becomes cold, so warm and frozen water never
> touch a coast. Deep oceans take the deep form of their temperature, except warm, which stays a
> (shallow) warm ocean: 1.13 never generated its deep warm ocean, and today's game has removed it.
>
> <h2>How this does it</h2>
> The same two layers, appended to whatever map the world type built: 1.12.2's final map is the same
> river-mixed map 1.13 mixes oceans into, so nothing else in the chain changes and other mods' changes
> to it survive. Only vanilla's own ocean, deep ocean and frozen ocean cells are replaced; other mods'
> ocean biomes are left as they are, and count as ocean (not land) for the coast rule. The block-scale map
> is rebuilt from the result with vanilla's Voronoi zoom so the two always agree; if another mod has
> replaced that layer with its own, its output is mixed the same way at block scale instead.
>
> <h2>Biome weights</h2>
> RetroFutureCore's {@code biomes.weights} lines for the seven biomes move the temperature thresholds
> ({@link OceanWeights}): shallow cells read one set, deep cells another. With every weight at 1 there is one
> temperature map with 1.13's thresholds, exactly as before.
>
> <p>In Biomes O' Plenty's world type the temperature comes from BoP's climate instead of the noise
> ({@link BopClimate}), so oceans follow its latitude bands or zones. The weights work there too: BoP's
> heat is made continuous and its cuts move until each band has its weight-1 share of the map times its
> weight, so a band grows or shrinks only into the heat beside it. With every weight at 1 BoP's map is
> exactly as before.</p>

### `OceanMonuments`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanMonuments.java`

> Vanilla's ocean monument, placed by 1.13's biome rule.
>
> <p>1.12.2 only builds a monument on vanilla's deep ocean, with nothing but vanilla's water biomes for
> 29 blocks around; with deep oceans split by temperature it would hardly ever find one. 1.14.4's
> {@code OceanMonumentStructure} asks instead that the center be any deep ocean and the surroundings any
> ocean or river, both squares measured from the chunk's block (9, 9). Everything else - the spacing (32 chunks, 5 apart), the seed, the structure, its
> guardians and its saved name ("Monument") - is vanilla's own, so existing monuments are untouched.
>
> <p>Where the terrain does not follow the biome map, the monument also needs deep water where it stands (Backport
> Core's {@link MonumentTerrain}, from Core 1.4.5): in Realistic Terrain Generation worlds, whose terrain is built
> apart from the biome map, the biome rule alone put monuments on land and in lakes.

### `OceanTerrain`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanTerrain.java`

> The world generation hooks, all Forge events, registered only when the stream is on.
>
> <ul>
>   <li>{@link Generation} on the terrain bus: the biome map ({@link OceanLayers}), the underwater carvers
>       ({@link UnderwaterCarvers}, wrapping the ravine generator), the monument rule
>       ({@link OceanMonuments}), and the freezing pass for the frozen oceans.</li>
>   <li>{@link Population} on the main bus: makes carved water next to air flow once its chunk is
>       populated, and forgets a world's notes when it unloads.</li>
> </ul>

### `OceanWeights`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanWeights.java`

> RetroFutureCore's {@code biomes.weights} for the ocean biomes: each weight scales its biome's share of the ocean by
> moving the temperature thresholds of 1.13's {@code OceanLayer} (above 0.4 warm, above 0.2 lukewarm, below -0.4
> frozen, below -0.2 cold), so the warmer or colder water grows or shrinks at its edges, along the temperature map, and
> normal ocean takes up the difference. At weight 1 for every biome the thresholds are exactly 1.13's.
>
> <p>Shallow and deep cells read separate thresholds: the shallow ones from {@code warm_ocean}, {@code lukewarm_ocean},
> {@code cold_ocean} and {@code frozen_ocean}, the deep ones from {@code warm_ocean} (a deep cell of warm water is a warm
> ocean, as in 1.13), {@code deep_lukewarm_ocean}, {@code deep_cold_ocean} and {@code deep_frozen_ocean}. A share is
> read from the temperature noise's own distribution ({@link #quantiles()}, the noise sampled as the layer samples it); where
> the weights ask for more warm and cold water than there is ocean, all four shares shrink in proportion.

### `UnderwaterCarvers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/UnderwaterCarvers.java`

> 1.13's underwater caves and underwater ravines, after whatever carves the ordinary ones.
>
> <h2>How 1.13 does it</h2>
> Vanilla's caves and ravines refuse to cut anywhere near water, so ocean floors are never breached. 1.13
> gives every ocean biome two more carvers, {@code UnderwaterCaveWorldCarver} (chance 1 in 15 per start
> chunk) and {@code UnderwaterCanyonWorldCarver} (1 in 50), run after the ordinary ones in chunks whose
> biome is an ocean. They take the same shapes as caves and ravines but carve through sand, gravel and
> water as well, and fill what they carve with water. At y = 10 they leave obsidian, or a magma block one
> time in four; below that, lava. Nothing at or above sea level is touched.
>
> <h2>Here</h2>
> The ravine generator is wrapped (Forge's map generator event), so this runs right after the world's
> caves and ravines, whoever made them. The shapes, seeds and numbers are 1.14.4's. Magma is only placed
> when this mod's bubble columns exist: 1.12.2's magma block deletes the water above it on a random tick,
> which would drain the caves; without them it is obsidian. Water carved next to air (an ordinary cave,
> or the chunk edge) is noted and made to flow once the chunk is populated ({@link OceanTerrain}), as
> 1.13 schedules a fluid tick there.

## com.canoestudio.retrofutureupdateaquatic.phantom

### `ElytraRepair`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/ElytraRepair.java`

> 1.13: phantom membrane repairs the elytra in an anvil, and leather no longer does.
>
> <p>1.12.2's elytra names leather in its own {@code getIsRepairable}; without patching it, the anvil's Forge
> event answers first. Membrane gets vanilla's repair exactly ({@code ContainerRepair.updateRepairOutput}): each
> membrane mends a quarter of the durability and costs a level, renaming costs one more, the prior-work penalty
> of both items is added, and the result's penalty doubles plus one. Leather on an elytra gives nothing.
>
> <p>One difference: the event does not say who is at the anvil, so a repair costing 40 levels or more is refused
> for everyone, where vanilla still lets a creative player take it.

### `EntityPhantom`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/EntityPhantom.java`

> The phantom: 1.14.4's {@code PhantomEntity}, with current Java's guard against a zero-length steer.
>
> <h2>How it flies</h2>
> It never pathfinds. It steers toward one point, {@link #orbitOffset}, with its own move helper: turning at
> most 4 degrees a tick and speeding up while it flies straight. Three goals pick the point:
> <ul>
>   <li>{@link OrbitPointGoal}: idle, or between swoops, circles {@link #orbitPosition} 5-15 blocks out;</li>
>   <li>{@link PickAttackGoal}: with a target, moves the circle 20-40 blocks over it and every 8-12 seconds
>       switches to a swoop;</li>
>   <li>{@link SweepAttackGoal}: dives at the target, bites on contact, and breaks off after a bite, on hitting
>       a wall, on being hurt, or when a cat is within 16 blocks.</li>
> </ul>
>
> <h2>Size</h2>
> {@code Size} (0-64, 0 when spawned) widens the hitbox by 0.2 per step, scales the model by 0.15 per step and
> adds 1 attack damage per step to the base 6.
>
> <h2>1.12.2 differences in the plumbing only</h2>
> 1.12.2's look helper zeroes the pitch every tick after the move helper has set it, and the look helper cannot be
> replaced without reflection, so the move helper's pitch is put back in {@link #travel}. The target goal counts
> its own delay in game ticks, because 1.12.2 asks a goal that is not running only every third tick.

### `FamilyCats`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/FamilyCats.java`

> The cats a phantom fears: 1.12.2's tamed ocelots, and Village &amp; Pillage's cats when that mod is installed.
>
> <h2>Finding them</h2>
> Village &amp; Pillage's cat is found by its registry name ({@code retrofuturevillageandpillage:cat}), never by linking
> its class. A tamed ocelot counts with or without that mod: Village &amp; Pillage turns tamed ocelots into
> cats at the end of the tick they join (or never, with its {@code convertTamedOcelots} off), and until then
> the ocelot is the cat.
>
> <h2>Hissing</h2>
> 1.14.4's cat hisses with its own volume and pitch. Village &amp; Pillage's cat has 1.14's {@code hiss()},
> called by name. A tamed ocelot plays {@code entity.cat.hiss} at the ocelot's volume (0.4) and the usual
> living-entity pitch, as a 1.14 cat would.
>
> <h2>Village &amp; Pillage's own phantom fear</h2>
> Village &amp; Pillage makes any mob registered as {@code phantom} fear its cats, for phantoms that have no
> cat check of their own: every 10 ticks, from {@link LivingEvent.LivingUpdateEvent}, a phantom with a target
> and a cat within 16 blocks loses its target and is pushed upward, and the cats hiss. This phantom already
> does 1.14.4's check (in its swoop, every 20 ticks, no push), so with both it would break off while circling
> too, rise, and the cats would hiss twice. To keep 1.14.4's behavior, on exactly the ticks that handler
> would act on this phantom, its target reads as {@code null} from the start of the update event to its end
> (highest to lowest priority); its own goals, which run after the event, see the target as usual.

### `Insomnia`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/Insomnia.java`

> Insomnia: the "time since rest" statistic, and phantoms spawning over players who have let it grow.
>
> <h2>The statistic</h2>
> 1.13's {@code time_since_rest} is a general statistic here too ({@code stat.timeSinceRest}, shown under
> General and usable as a scoreboard criterion). It goes up one per tick while the player is not in a bed, is
> cleared on getting into one (sleeping through the night is not needed, as current Java) and on dying. Kept
> by the statistics file, it survives logging out.
>
> <h2>The spawner</h2>
> 1.14.4's {@code PhantomSpawner}, which current Java keeps: in the overworld, every 1-2 minutes while mob
> spawning and hostile mobs are on, at night or in a thunderstorm; for each player not spectating, at or above
> sea level under full sky light, when the local difficulty beats a random 0-3 and a random number below the
> statistic reaches 72000 (three days), a group of 1 + random(difficulty + 1) phantoms appears 20-34 blocks
> above, up to 10 blocks off sideways, in an empty space. The {@code doInsomnia} game rule (added to every world
> that lacks it) and {@code phantoms.insomnia} switch it off.

### `PhantomContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/PhantomContent.java`

> Phantoms, the phantom membrane and Slow Falling.
>
> <ul>
>   <li>{@link EntityPhantom}: the mob, registered as {@code phantom} (other mods of the family find it by
>       that name: cats scare it, a crossbow advancement counts it).</li>
>   <li>{@link Insomnia}: the "time since rest" statistic and the spawner that uses it.</li>
>   <li>{@code phantom_membrane}: the phantom's drop, which brews Slow Falling and repairs the elytra
>       ({@link ElytraRepair}).</li>
>   <li>{@link PotionSlowFalling} and its two potions (1:30 and 4:00); splash, lingering and tipped arrow forms
>       come from vanilla's own conversions.</li>
> </ul>
> Off ({@code phantoms.enabled}), nothing is registered and every handler does nothing.

### `PotionSlowFalling`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/PotionSlowFalling.java`

> Slow Falling: while falling, gravity is 0.01 instead of 0.08 and no fall damage builds up.
>
> <h2>Without patching travel</h2>
> 1.14 swaps the gravity constant inside {@code travel}. Here the difference is made up around vanilla's own
> travel, from {@link LivingEvent.LivingUpdateEvent}, which runs at the start of every living tick on the side
> that moves the entity (the server for mobs, the client for its own player):
> <ul>
>   <li>In the air vanilla moves first and pulls down after, so the pull is corrected at the start of the next
>       tick: it was a fall (1.14's "motion at or below zero") exactly when the motion left is at or below
>       vanilla's {@code -0.08 * 0.98}, and {@code 0.07 * 0.98} is given back.</li>
>   <li>Gliding with an elytra pulls down before moving, so the difference ({@code 0.07 - 0.0525 * lift}) is
>       added before vanilla's travel runs, and the rest of the glide follows vanilla exactly.</li>
> </ul>
> Water, lava, creative flight, levitation and no-gravity entities are left alone, as in 1.12.2 they never used
> the constant 1.14 changes. Fall distance is cleared every tick the effect is on.

## com.canoestudio.retrofutureupdateaquatic.phantom.client

### `PhantomClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/client/PhantomClient.java`

> The phantom stream's client side: the phantom's renderer and Slow Falling's icon. A dedicated server never
> loads this class (the subscriber is client-only, and the potion reaches {@link #drawEffectIcon} only from
> methods stripped on a server).

无类级注释：`ModelPhantom`、`RenderPhantom`

## com.canoestudio.retrofutureupdateaquatic.structure

### `BuriedTreasurePiece`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/BuriedTreasurePiece.java`

> The buried treasure chest: today's {@code BuriedTreasurePieces.BuriedTreasurePiece}. From the sea floor
> at its column it goes down to the first block standing on sandstone, stone, andesite, granite or diorite,
> walls that spot in (the stone below where the side has nothing under it, else the block that was there,
> or sand), and puts the chest there with the buried treasure table.
>
> <p>It is one column in its own chunk's populated area, so it is built from the real world at populate
> time, as today's piece is, with no prediction.

### `LootExplorationMap`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/LootExplorationMap.java`

> Today's {@code exploration_map} loot function, for structures found through RetroFutureCore's
> {@link Structures}: turns the item into a filled map centered on the nearest structure of a kind, with
> the unexplored land drawn in, a decoration on the structure and today's name
> ({@code filled_map.<kind>}). As today's loot table filters it out, nothing is given when there is no
> such structure within the search radius.
>
> <pre>{"function": "retrofutureupdateaquatic:exploration_map", "destination": "buried_treasure",
>  "decoration": "red_x", "zoom": 1, "search_radius": 50, "skip_existing_chunks": false}</pre>
>
> <p>Today's game searches from the chest; 1.12.2's loot context has no position, so the search starts
> where the player who opened it stands (or the entity the loot comes from). With neither, no map.

### `MapGenBuriedTreasure`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/MapGenBuriedTreasure.java`

> Buried treasure: every chunk a candidate (spacing 1, separation 0, salt 0), kept with chance 0.01 seeded
> by salt 10387320 (1.13's {@code BuriedTreasureStructure}; today's {@code legacy_type_2} reducer is the same
> roll), on beaches by the biome at the version's point ({@link StructureBiomes#middle}); the chest goes at
> block (9, 9) of the chunk.

### `MapGenOceanRuin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/MapGenOceanRuin.java`

> Ocean ruins, placed as 1.13 places them ({@code OceanRuinStructure}: spacing 16, separation 8, salt
> 14357621; 1.16 later widened it to today's 20, given by RetroFutureCore's placement table with a 1.16 backport),
> warm or cold by the biome at the version's point ({@link StructureBiomes#middle}). Both have a large
> probability of 0.3 and a cluster probability of 0.9 ({@code OceanRuinPieces}).

### `MapGenShipwreck`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/MapGenShipwreck.java`

> Shipwrecks, placed as 1.13 places them ({@code ShipwreckStructure}: spacing 16, separation 8, salt
> 165745295; 1.16 later widened it to today's 24 and 4, which RetroFutureCore's placement table gives when a 1.16
> backport is installed), sunken in any ocean and beached on beaches. Their biomes never overlap, so the biome at
> the version's point ({@link StructureBiomes#middle}) decides which one a candidate chunk gets.

### `OceanRuinPiece`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/OceanRuinPiece.java`

> One ocean ruin file: today's {@code OceanRuinPieces.OceanRuinPiece}. No pivot; air and structure blocks
> left out; each block kept with the piece's integrity (today's {@code BlockRotProcessor}). Markers: a
> {@code chest} becomes a chest (in water if there is water there) with the big or small ruin table, a
> {@code drowned} spawns a persistent drowned and leaves water below sea level, air above.

### `Placement113`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/Placement113.java`

> 1.13's structure placement, for RetroFutureCore's placement table (the newest installed version's numbers
> win; the table's {@code docs/API.md} section says how). Every number is 1.13.2's own, read from its
> decompiled code: {@code ChunkGenSettings} for the spacings and separations, each structure's
> {@code getSeedModifier} (or its {@code setLargeFeatureSeedWithSalt} call) for the salts.
>
> <ul>
>   <li>Villages 32/8, salt 10387312; desert pyramid, igloo, jungle temple, witch hut 32/8 on salts 14357617,
>       14357618, 14357619 and 14357620 (four grids; 1.12.2 has one); monument 32/5, salt 10387313, and
>       mansion 80/20, salt 10387319, both triangular.</li>
>   <li>Shipwrecks and ocean ruins 16/8 (salts 165745295 and 14357621); 1.16 widened them to 24/4 and 20/8.</li>
>   <li>Every single-biome check reads the block-scale biome at block (9, 0, 9) of the chunk
>       ({@code AbstractChunkGenerator}'s structure starts).</li>
>   <li>Strongholds also go in the mushroom field shore (1.13's "has stronghold"; 1.12.2's rule is "above sea
>       level").</li>
> </ul>
> RetroFutureCore applies the rest of 1.13's overworld rules once a 1.13 backport is installed: the temples on
> their four grids, the monument's squares, the villages' biome point, the strongholds' and spawn point's
> biome search and the hills layer's seeding.

### `ShipwreckPiece`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/ShipwreckPiece.java`

> One shipwreck: today's {@code ShipwreckPieces.ShipwreckPiece}. Turned around (4, 0, 15), air and
> structure blocks left out; each of the three chest markers gives the chest under it its loot table.

### `StructureBiomes`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/StructureBiomes.java`

> 1.13's biome rules for the ocean structures, read where the newest installed version reads them (1.13: the
> block-scale biome at block (9, 9) of the start chunk; 1.16: the 1:4 cell at (4x + 2, 4z + 2)), through the
> biome provider, so no chunk is loaded. The biome lists are the same in 1.13 and today:
>
> <ul>
>   <li>{@code has_structure/shipwreck} is {@code #is_ocean}: every ocean, by {@link OceanKind} (the
>       ocean stream's biomes, vanilla's and other mods' oceans by the biome dictionary);</li>
>   <li>{@code has_structure/shipwreck_beached} and {@code buried_treasure} are {@code #is_beach}: beach and
>       snowy beach, so the dictionary's beaches without the stone beach and the mushroom island shore,
>       neither of which today's tag has;</li>
>   <li>{@code ocean_ruin_warm}: lukewarm, warm and deep lukewarm oceans; {@code ocean_ruin_cold}: ocean,
>       cold and frozen, and their deep forms.</li>
> </ul>

### `StructureContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/StructureContent.java`

> 1.13's ocean structures: shipwrecks, ocean ruins and buried treasure, their loot, and the buried
> treasure map with its red X.
>
> <ul>
>   <li>Placement is 1.13's (spacing, separation and salt of {@code ShipwreckStructure},
>       {@code OceanRuinStructure} and {@code BuriedTreasureStructure}), so the same seed puts them where
>       1.13 does; driven by RetroFutureCore's {@link ScatteredStructure} from the populate step and laid out
>       on its terrain heights, so it works on any terrain Core can predict.</li>
>   <li>Biomes are 1.13's, read at the chunk's block (9, 9): sunken shipwrecks in every ocean, beached ones
>       and buried treasure on beaches, warm ruins in warm and lukewarm oceans, cold ruins in the rest
>       ({@link StructureBiomes}).</li>
>   <li>Structure files are Mojang's own, in {@code assets/retrofutureupdateaquatic/structures/}; loot tables
>       are today's, under {@code retrofutureupdateaquatic:chests/}, set by the files' data markers.</li>
>   <li>Dolphins and treasure maps find them through Core's {@link Structures}.</li>
> </ul>
> Off ({@code structures.enabled}), nothing generates and no table or map icon is registered.

## com.canoestudio.retrofutureupdateaquatic.swim

### `PacketSwimRules`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/swim/PacketSwimRules.java`

> Server to client (packet id 75), at login: the server's {@code swimming.enabled} and
> {@code swimming.crawling}, which its clients follow while connected. The server checks every move against
> the box these rules give, so a client that swam or crawled when the server did not would be pulled back.

### `SwimContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/swim/SwimContent.java`

> Swimming and crawling (1.13's swimming, 1.14's crawling): this mod's switches for RetroFutureCore's rules. Core owns
> the pose engine (the pose, the hitbox, the eyes, sending poses to other players and drawing them), swimming itself
> ({@code PoseRules.enableSwimming}, since Core 1.6.0: the swimming state, the movement in water and the sprint
> rules) and crawling. Without this mod, Core's own {@code movement.swimming} decides; with it, this mod's
> {@code swimming.enabled} does.
>
> <p>Crawling itself is RetroFutureCore's rule ({@code PoseRules.enableCrawling}), shared with Village & Pillage
> Backport: it is on while either mod's switch is on. This mod's switch is {@code swimming.crawling}, and only
> counts with {@code swimming.enabled} on.
>
> <p>Config {@code swimming}: {@code enabled} and {@code crawling}, both live. A server's own values win on
> its clients while they are connected (sent at login, packet 75), because the server checks movement
> against the box these rules give.

### `SwimRules`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/swim/SwimRules.java`

> This mod's own pose rule for RetroFutureCore's pose engine: Riptide's spin. Swimming itself (1.13's swimming state,
> the movement in water and the sprint rules) is RetroFutureCore's rule since its 1.6.0 ({@code PoseRules.enableSwimming},
> {@code pose.Swimming}), and crawling is Core's too ({@code PoseRules.enableCrawling}); {@link SwimContent} switches
> both on with this mod's settings.

## com.canoestudio.retrofutureupdateaquatic.swim.client

### `SwimClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/swim/client/SwimClient.java`

> Swimming's client side that is still this mod's: players raise a trident to throw it, through RetroFutureCore's model
> hook, and the server's switches are forgotten on leaving it. Input and sprinting while swimming are RetroFutureCore's
> ({@code pose.client.SwimmingClient}) since its 1.6.0.

## com.canoestudio.retrofutureupdateaquatic.trident

### `Channeling`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/Channeling.java`

> Which lightning bolts a Channeling trident called down, and by whom: 1.14's bolt "caster", which 1.12.2's
> lightning has no field for.
>
> <p>Used for <i>Very Very Frightening</i>: a villager struck by a player's channeled bolt grants it.
> 1.12.2 has no {@code channeled_lightning} trigger, so the advancement's one criterion is
> {@code minecraft:impossible} and is granted here.

### `DrownedConversion`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/DrownedConversion.java`

> Zombies turn into drowned, and husks into zombies, after 30 seconds with their eyes under water, as
> 1.13. The conversion then takes 15 seconds, during which the mob shakes, and goes on even if it leaves
> the water.
>
> <p>1.12.2's zombie has no such clock, so it is kept in the mob's own persistent data (it survives saving
> and reloading) and advanced at the start of the mob's tick. While the clock runs the mob does not run
> out of air, so it never drowns before it converts. Only plain zombies and husks convert: not zombie
> villagers, zombie pigmen, drowned or other mods' zombie kinds.
>
> <p>The new mob is made as current Java's conversion makes it: same position, baby state, name,
> equipment with its drop chances, persistence, invulnerability, silence, AI switch and loot pickup, with
> new random attribute bonuses and full health.

### `DrownedSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/DrownedSpawning.java`

> Where drowned spawn: 1.14.4's spawn lists and rule.
>
> <ul>
>   <li>Every ocean (weight 5), every river (weight 100), frozen rivers (weight 1); groups of one, as
>       monsters, in water at least two blocks deep. Oceans and rivers are found by the biome dictionary,
>       so other mods' and this mod's own ocean biomes are included.</li>
>   <li>Natural spawns need water at the spot. In a river one try in 15 succeeds; in an ocean one in 40,
>       and only more than 5 blocks below sea level.</li>
>   <li>Then the monster light rule (no block light, dark enough by sky, which is why more spawn at
>       night), on any difficulty but peaceful ({@link EntityDrowned#getCanSpawnHere}).</li>
> </ul>
> Spawners skip the water and biome rule, as 1.14.4's do.

### `EnchantmentTrident`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/EnchantmentTrident.java`

> Loyalty, Riptide, Impaling and Channeling: the four trident-only enchantments.
>
> <p>Levels, rarities and enchanting costs are 1.14.4's. Their effects live where they happen: Loyalty
> and Channeling in {@link EntityTrident}, Riptide in {@link ItemTrident} and {@link Riptide}, Impaling in
> {@link Impaling} (1.12.2 has no aquatic creature attribute, so the bonus cannot go through
> {@code calcDamageByCreature}).

### `EntityDrowned`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/EntityDrowned.java`

> The drowned: an underwater zombie, ported from 1.14.4's {@code DrownedEntity} onto 1.12.2's zombie.
>
> <ul>
>   <li>Swims after targets that are in water, with its own navigator and move helper; walks on land.
>       Attacks players at night, or by day when they are in water; also villagers and iron golems.</li>
>   <li>By day it heads for water; at night it swims up and walks out onto the shore.</li>
>   <li>6.25% spawn with a trident (which they throw: 8 damage, not picked up) and 3.75% with a fishing
>       rod; 3% hold a nautilus shell in the off hand, always dropped. Never spawns with armor.</li>
>   <li>Breathes underwater, never breaks doors, drops no head; drops 0-2 rotten flesh (current Java's
>       loot without the copper ingot of a later update).</li>
>   <li>Burns in daylight out of water, like a zombie.</li>
> </ul>
>
> <p>Spawning rules are in {@link DrownedSpawning}; zombies become drowned in {@link DrownedConversion}.

### `EntityTrident`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/EntityTrident.java`

> A thrown trident, ported from 1.14.4's {@code TridentEntity} onto 1.12.2's arrow.
>
> <ul>
>   <li>8 damage, plus Impaling against aquatic mobs. It hits one entity, then bounces off and falls;
>       it sticks in blocks like an arrow and is picked up by its thrower (or anyone, if nobody threw it).</li>
>   <li><b>Loyalty</b>: four ticks after it lands or once it has hit something, it flies back to its
>       thrower through blocks, faster with each level, and a Loyalty trident a player can pick up never
>       despawns. It also comes back from the void, as in current Java.</li>
>   <li><b>Channeling</b>: a hit in a thunderstorm on an entity under open sky calls down lightning.</li>
>   <li>Water slows it far less than an arrow (1.14.4's drag 0.99 instead of 0.6).</li>
> </ul>
>
> <p>1.12.2's arrow keeps its in-ground timer private and moves with fixed water drag, so this class
> corrects the drag after the arrow's tick, resets the despawn timer by reflection, and does the
> returning flight itself (1.14's no-clip flight, which the 1.12.2 arrow does not have).

### `Impaling`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/Impaling.java`

> Impaling: 2.5 more damage per level against aquatic mobs, as current Java (Bedrock's "anything in
> water" rule is not Java's).
>
> <p>1.12.2 has no aquatic creature attribute, so "aquatic" is: any water mob (squid and every mod's
> fish that extend vanilla's water mob), guardians and elder guardians, a mob whose creature attribute
> another mod named {@code WATER}, and the entity ids in {@code trident.impalingMobs} (this mod's fish,
> dolphins and turtles by default).
>
> <p>Thrown, the trident adds the bonus itself. In melee the bonus is added to the hit as vanilla adds
> Smite's: scaled by the attack cooldown, before armor, with the enchanted-hit particles. The cooldown is
> read when the attack starts, because the player's swing resets it before the damage is dealt.

### `ItemTrident`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/ItemTrident.java`

> The trident: 9 attack damage at 1.1 attack speed, 250 durability, thrown by holding and releasing use.
>
> <p>Ported from 1.14.4's {@code TridentItem}. Held for at least 10 ticks and released it is thrown (an
> {@link EntityTrident}, which deals 8), or, with Riptide, launches its holder while they are in water or
> rain. As current Java, a trident one use from breaking cannot be used at all.
>
> <p>The use animation is {@link EnumAction#NONE} to vanilla code, so nothing that switches on the
> action ever meets an unknown value; the raised-spear first-person view is drawn by the client hook.

### `PacketDrowning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/PacketDrowning.java`

> Server to client (packet id 35): a zombie or husk started (true) or stopped (false) converting underwater,
> so the client shakes it as 1.13 does. 1.12.2's zombie has no data parameter for it.

### `PacketSpin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/PacketSpin.java`

> Server to client (packet id 36): an entity's Riptide spin started (ticks left) or ended (0).
>
> <p>The handler names no client type; the client work is reached through a no-argument-type call.

### `Riptide`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/Riptide.java`

> Riptide's spin attack: 1.14.4's {@code LivingEntity} spin, which 1.12.2's player does not have.
>
> <p>For 20 ticks after a Riptide launch the player spins. On the server, the first living entity their
> path (last tick's box joined with this tick's) touches takes a normal attack with the trident, the
> spin ends and the player bounces back; running into a wall ends it too. Clients are told when a
> spin starts and stops, and count it down themselves, so others see the player spin. The spinning
> pose and the riptide swirl are drawn by the client hook; the player's hitbox does not shrink (that is
> the swimming stream's pose engine).
>
> <p>The state is kept per entity object, so the integrated server's and the client's copies of the
> same player never share it.

### `TridentContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/TridentContent.java`

> The trident, its four enchantments, the thrown trident and the drowned.
>
> <p>Registers the item, the enchantments (on a trident-only enchantment type), the two entities (ids
> 25 and 26 of this mod), the drowned's loot table and in-water spawn placement; {@link #init} adds the
> drowned to the spawn lists once every biome exists. Off ({@code trident.enabled}), nothing is
> registered and everything here does nothing.

### `TridentSounds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/TridentSounds.java`

> The trident's and the drowned's sounds, under 1.13's event names in this mod's namespace.
>
> <p>Built eagerly so the entity and item classes can hold them in static fields; registered in the
> sound event only when the stream is on (a sound nobody plays costs nothing, but an unregistered event
> would be played as silence, so the classes never play them with the stream off).

## com.canoestudio.retrofutureupdateaquatic.trident.client

### `ModelDrowned`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/ModelDrowned.java`

> 1.14.4's {@code DrownedModel}: a zombie with its own right arm and leg texture areas, the trident thrown
> from a raised arm, and the swimming stroke.

### `RenderTrident`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/RenderTrident.java`

> 1.14.4's {@code TridentRenderer}: the trident model along its flight, and while a Loyalty trident flies
> back, the shimmering line to its thrower. Enchanted tridents glint (as current Java).

### `TridentBakedModel`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentBakedModel.java`

> The trident item model: the flat icon in inventories, on the ground and in item frames, the 3D model
> everywhere else, as 1.14.4's item renderer chooses between {@code trident} and {@code trident_in_hand}.
> While being thrown it switches to {@code trident_throwing}, which points the spear up for a raised arm.

### `TridentClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentClient.java`

> The stream's client hooks. FML loads this class only on a client.
>
> <ul>
>   <li>Renderers for the thrown trident and the drowned; the trident item drawn flat in inventories and
>       3D in hand ({@link TridentBakedModel}, {@link TridentItemRenderer}).</li>
>   <li>First person: 1.14.4's raised-spear view while a trident is being thrown, and the Riptide spin view.</li>
>   <li>Third person, through the living render event (no patches): a spinning player turned along their
>       look and rotating, with the riptide rings added as a layer of the player renderers; a converting
>       zombie or husk shaking.</li>
> </ul>

### `TridentClientPackets`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentClientPackets.java`

> Client side of the stream's two packets. Reached from the packet handlers by calls that name no client
> type, so a dedicated server never loads this class.

### `TridentGlint`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentGlint.java`

> The enchantment glint over a trident drawn from its model. An entity model's texture is not the item atlas, so the
> item glint's settings (texture scale 8, color 0.5/0.25/0.8) make a dense, bright wash on it. Vanilla 1.12 glints an
> entity model as its armor layer does ({@code LayerArmorBase.renderEnchantedGlint}): a dim purple at a third the
> scale, two slow passes, as modern tridents' faint shimmer.

### `TridentHmi`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentHmi.java`

> Item My Hold (Hold My Items) compatibility for the held trident. That mod poses a held item for a tool
> or weapon (the way it holds a sword) and then draws the item with the model's own first-person
> transform. The trident's is 1.14.4's: written for the plain vanilla hand and for a 2-block shaft at full
> scale, so on top of that mod's pose it is drawn huge, high and off to the side. With the mod installed the
> first-person trident takes a tool-sized transform instead. Without it nothing here runs; while a throw is
> being charged, {@link TridentClient#renderHand} draws the item itself and keeps the 1.14.4 transform.

### `TridentPoses`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentPoses.java`

> 1.14.4's {@code THROW_SPEAR} arm pose: the arm holding a trident being thrown is raised overhead.
>
> <p>The drowned's model calls {@link #apply}. 1.12.2's player model cannot be changed without replacing
> it, which the swimming stream's own player model will do; that model should call {@link #apply} after
> its own angles and set {@link #playersRaiseArm}, which also makes players hold the spear point up.

无类级注释：`LayerRiptide`、`ModelTrident`、`RenderDrowned`、`TridentItemRenderer`

## com.canoestudio.retrofutureupdateaquatic.turtle

### `BlockTurtleEgg`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/BlockTurtleEgg.java`

> The turtle egg: one to four eggs in a block, cracking in three stages on sand until they hatch.
>
> <p>From 1.14.4's {@code TurtleEggBlock}, with today's trampling rule: turtles and bats never break eggs,
> nor does anything that is not alive; sneaking over them is safe, landing on them is not. A random tick
> between 0.65 and 0.69 of the day's turn (about 3 to 4 am) always cracks an egg, any other one in 500.
> Eggs need no support and drop only with Silk Touch, one egg per break.
>
> <p>Metadata: {@code eggs - 1} in bits 0-1, {@code hatch} in bits 2-3.

### `BreakEggGoal`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/BreakEggGoal.java`

> 1.14.4's {@code BreakBlockGoal} as zombies use it on turtle eggs ({@code ZombieEntity.AttackTurtleEggGoal}):
> seek an egg with two blocks of air above it within 24 blocks and 3 up or down, climb onto it and stomp
> for three seconds until the whole cluster breaks. Only where mob griefing is allowed.

### `EntityTurtle`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/EntityTurtle.java`

> The turtle, from 1.14.4's {@code TurtleEntity} with today's fixes.
>
> <ul>
>   <li>30 health, speed 0.25, 1.2 x 0.4 (a baby is 0.3 of that); breathes underwater, is not pushed by
>       water, cannot be leashed; lightning kills it outright and it drops a bowl.</li>
>   <li>Remembers the beach where it spawned or hatched (its home). Fed seagrass, two turtles mate and one
>       carries eggs home, digs for a while on sand and lays 1-4 eggs. Both wait 5 minutes before mating
>       again (today's rule; 1.13 had no wait).</li>
>   <li>Walks slowly on land and swims fast, wandering far out to sea; tempted by seagrass; panics toward
>       water when hurt.</li>
>   <li>A baby grown up drops a scute. An adult drops 0-2 seagrass (Looting adds up to 1 per level).</li>
>   <li>The second and later turtles of a spawned group are babies one time in 20, as for every animal today.</li>
> </ul>
>
> Its goals are 1.14's, ported as nested classes; the navigator and node processor are
> {@link TurtleNavigator} and {@link TurtleNodeProcessor}.

### `ItemScute`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/ItemScute.java`

> The scute. 1.20.5 renamed it "Turtle Scute" (its key became {@code item.minecraft.turtle_scute}) when the
> armadillo scute came in, so while a 1.20.5-or-newer backport's presentation is installed the item reads its
> 1.20.5 name ({@code item.retrofutureupdateaquatic.turtle_scute.name}); otherwise 1.13's "Scute". Both keys are in
> every language file, with Mojang's text for each. Presentation is registered in pre-init on both sides, so the
> server and the client agree.

### `ItemTurtleEgg`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/ItemTurtleEgg.java`

> The turtle egg item: placed like a block, or added to a block of fewer than four eggs it is aimed at, as
> 1.13's egg block lets itself be replaced by its own item.

### `MoveToBlockGoal`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/MoveToBlockGoal.java`

> 1.14.4's {@code MoveToBlockGoal}: finds a block nearby that a subclass wants, walks to stand on it, and
> stays a while. 1.12.2's own version searches differently (no vertical range, no start offset), and both
> the turtle's goals and the zombie's egg stomping depend on 1.14's search order and reach.
>
> <p>Mutex: movement and jumping (1.12.2 bits 1 and 4).

### `RandomPositions`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/RandomPositions.java`

> 1.14.4's {@code RandomPositionGenerator}, the parts turtles use. 1.12.2's has no "towards, within an
> angle" search, which the turtle's travel and homing goals are built on, and picks its candidates in a
> square rather than 1.14's disc.

### `TurtleBrewing`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleBrewing.java`

> One brewing step from one potion type to another, for drinkable, splash and lingering potions alike, as
> vanilla's own potion mixes work.
>
> <p>Forge's ready-made {@code BrewingRecipe} compares stacks without their NBT, so it would take any potion
> as the input; this checks the potion type.

### `TurtleContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleContent.java`

> Turtles, turtle eggs, scutes, the turtle shell and the Potion of the Turtle Master.
>
> <p>Registers the egg block and its item, the scute and the shell, the turtle (entity id 10, with its
> spawn egg), the three Turtle Master potions and their brewing, the shell's recipe, and in
> {@link #postInit} the beach spawns. The AI that other mobs get for turtles is {@link TurtleEvents}.
> Off ({@code turtles.enabled}), nothing is registered and everything here does nothing.

### `TurtleEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleEvents.java`

> What other mobs and the player get from this stream, added from events, never from inside a goal.
>
> <ul>
>   <li>Zombies of every kind (husks, zombie villagers, zombie pigmen, and any drowned that is a zombie)
>       seek and stomp turtle eggs (1.14.4: goal priority 4, 3 blocks up or down).</li>
>   <li>Baby turtles out of the water are hunted by zombies except zombie pigmen (target priority 5), skeletons
>       of every kind (3), wild wolves (4), wild ocelots (1), and Village &amp; Pillage's stray cats (1) and
>       foxes (4) when it is installed, all as 1.14.4.</li>
>   <li>The turtle shell gives its wearer Water Breathing for 10 seconds, refreshed every tick while their
>       head is out of the water, as today.</li>
> </ul>
>
> Goals go on as the mob joins the world (before it first ticks, so never while its goal list is being
> run), and only once per mob.

### `TurtleNavigator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleNavigator.java`

> 1.13's turtle navigator: a swimmer's path following, on land as in water, over
> {@link TurtleNodeProcessor}'s walk-and-swim paths.
>
> <p>While travelling the open sea a turtle only picks water to head for; otherwise anything with a block
> under it.

### `TurtleNodeProcessor`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleNodeProcessor.java`

> 1.13's {@code WalkAndSwimNodeProcessor}: paths that walk on land and swim through water in all three
> dimensions, preferring water (cost 0) to land (cost 6), and water beside a solid block least of all
> among water (cost 4). 1.12.2 has walking paths that float on the surface and swimming paths that never
> leave the water, nothing between.
>
> <p>1.12.2 has no {@code WATER_BORDER} node type, so the border cost is added here, where 1.13 looks it
> up as the type's priority. Doors and leaves are never passed through, as 1.13.

### `TurtleSounds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleSounds.java`

> 1.13's turtle sounds, under this mod's names ({@code retrofutureupdateaquatic:entity.turtle.hurt} and so on).
>
> <p>Created eagerly: the turtle shell's armor material takes its equip sound in the item event, which in
> 1.12 comes before the sound event. Registered only when the stream is on.

## com.canoestudio.retrofutureupdateaquatic.turtle.client

### `ModelTurtle`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/client/ModelTurtle.java`

> 1.14.4's {@code TurtleModel}: shell, plastron, head, four flippers, and the egg bulge under a turtle
> carrying eggs. A baby is drawn at a sixth of the size. On land the front flippers paddle sideways
> (faster while digging).

### `TurtleClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/client/TurtleClient.java`

> The turtle's renderer. Subscribed for the client only, so a dedicated server never loads this class or
> anything it names; item and block models go through {@code common/Content} as every stream's do.
> {@link ModelRegistryEvent} comes before the render manager is built, as entity renderers need.

无类级注释：`RenderTurtle`

## com.canoestudio.retrofutureupdateaquatic.water

### `BopWaterColors`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/BopWaterColors.java`

> Biomes O' Plenty's own water and underwater fog colors, from modern BoP, for BoP 1.12's biome ids. Generated by
> {@code tools/water/bop_colors.py}; do not edit by hand.

### `FloatingItems`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/FloatingItems.java`

> Items and experience orbs float up in water (1.13), by 1.14.4's {@code ItemEntity.applyFloatMotion} and
> {@code ExperienceOrbEntity.applyFloatMotion}.
>
> <h2>How, without a patch</h2>
> Neither entity has an update event in 1.12.2, so this runs once a tick after every entity has moved: at
> the end of each server world's tick, and (from {@code client/WaterClient}) at the end of the client's
> tick, because the client moves dropped items and orbs between the server's updates too.
>
> <p>1.14.4, with the eyes in water, replaces the tick's gravity with a small lift. 1.12.2 starts each tick
> by taking gravity off the motion and then moves. So, for one whose eyes are in water after this tick's
> move, this adds the lift and gives back the gravity the next tick takes, which leaves next tick's move
> exactly 1.14.4's:
> <ul>
>   <li>item: {@code y + (y < 0.06 ? 0.0005 : 0)}, horizontal x 0.99; gravity 0.04;</li>
>   <li>orb: {@code min(y + 0.0005, 0.06)}, horizontal x 0.99; gravity 0.03.</li>
> </ul>
> The eyes are checked the way 1.12.2 does ({@link Entity#isInsideOfMaterial}), at the same position the
> next tick starts from.

### `GradualAir`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/GradualAir.java`

> Air comes back 4 a tick after surfacing (1.14.4's {@code LivingEntity.determineNextAir}), instead of 1.12.2's
> instant refill to 300.
>
> <h2>How, without a patch</h2>
> 1.12.2's {@code EntityLivingBase.onEntityUpdate} sets air to 300 on every tick the eyes are out of water.
> That is the only refill it has, so a jump to exactly 300 from below 296 within one tick is vanilla's
> refill, and it becomes the value before plus 4.
> <ul>
>   <li><b>Players</b>: the air at the player pre-tick is remembered and corrected at the post-tick, in the
>       same tick. Both sides run it, because the client also refills its own copy every tick and the air
>       bar reads that copy.</li>
>   <li><b>Other mobs</b> have no post-tick event. At each living update (the start of their tick, before
>       vanilla's refill) the air is put back to the remembered value plus 4, so the next tick under water
>       carries on from there. Between ticks a surfaced mob reads 300, which nothing in vanilla minds.</li>
> </ul>
> Fish, squid and dolphins ({@link EntityWaterMob}) keep their own instant refill, as in 1.14.4. Entities
> whose eyes are in a bubble column are left alone: the column refills their air itself.

### `ShallowWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/ShallowWater.java`

> The jump out of shallow water (1.13: "pressing jump in flowing water at level 1, 2 and 3 now does normal
> jumps instead of swimming up").
>
> <p>1.14.4's {@code LivingEntity.livingTick} jumps normally when the entity stands on the ground and is
> submerged no deeper than 0.4 blocks, and swims up otherwise. 1.12.2 swims up whenever any water touches
> the feet, so a player standing in a thin layer of flowing water cannot jump onto the next block.
> {@link #submergedHeight} is 1.14.4's {@code submergedHeight}; the client applies the jump
> ({@code client/WaterClient}), where 1.12.2 moves the player.

### `WaterColors`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/WaterColors.java`

> 1.13's water colors and underwater fog colors, by biome.
>
> <h2>Why the texture changes too</h2>
> 1.12.2's water texture is already blue and every biome but the swamp tints it white. 1.13's texture is
> gray and each biome gives the real color (most of them 1.13's blue, {@code 0x3F76E4}). The client puts
> 1.13's texture in place ({@code client/WaterClient}); this class gives the colors through Forge's
> {@link BiomeEvent.GetWaterColor}, which every water tint in 1.12.2 asks: vanilla's water, Forge's fluid
> renderer and our own water surfaces ({@code BiomeColorHelper.getWaterColorAtPos}).
>
> <h2>Which color</h2>
> <ul>
>   <li>Vanilla's biomes: 1.14.4's values for the same biome (its {@code Biome.Builder.waterColor} and
>       {@code waterFogColor}). Only the swamps, the frozen ocean and river, and the snowy taigas and
>       beach differ from the default.</li>
>   <li>Our own ocean biomes (the oceans stream), by registry name: warm, lukewarm, cold and frozen, and
>       the deep forms, with 1.14.4's values.</li>
>   <li>Biomes O' Plenty's biomes, when it is loaded: modern BoP's own colors for the same biome
>       ({@link BopWaterColors}, generated by {@code tools/water/bop_colors.py}). A BoP 1.12 biome with no
>       modern counterpart gets the derived color.</li>
>   <li>Any other mod's biome: its 1.12.2 tint was a filter over the old blue water, so it stays a filter
>       over the new default blue, channel by channel. A biome that left the tint white gets the default.
>       Its fog is the default fog.</li>
> </ul>
>
> <h2>Overrides</h2>
> Pack makers can set any biome's colors, and those come first: the {@code water.colorOverrides} config list
> ({@code biome=water[,fog]}, e.g. {@code biomesoplenty:bayou=0x4C6559,0x232317}), and {@link #override} for code
> and CraftTweaker ({@code mods.retrofuture.WaterColors}). {@code modid:*} covers every biome of a mod, and a biome's
> own entry wins over its mod's. Code and scripts win over the config. An entry without a fog keeps the fog the
> biome would have had. A bad config entry is logged once and skipped. After the overrides come the 1.14 table and
> Biomes O' Plenty's table, then the derived color.
>
> <p>The event runs on both sides, so the colors can be checked on a dedicated server; only the client
> draws them.

### `WaterContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/WaterContent.java`

> How water looks and feels, as 1.13 changed it. Nothing here is a block or an item: it is the water's
> texture and colors ({@link WaterColors}), the view under water and its sounds ({@code client/WaterClient}),
> light through water (here), air coming back gradually ({@link GradualAir}), items and orbs floating
> ({@link FloatingItems}) and the jump out of shallow water ({@link ShallowWater}).
>
> <p>Off ({@code water.enabled}), water behaves as 1.12.2's. Each part has its own switch too.

## com.canoestudio.retrofutureupdateaquatic.water.client

### `ShaderWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/client/ShaderWater.java`

> Shader packs and the water surface that kelp, seagrass, coral, bubble columns and the conduit draw without
> Fluidlogged API ({@code PseudoWater}).
>
> <p>An OptiFine shader pack knows water by its block id: OptiFine tags every vertex a block draws with that block's
> id ({@code SVertexBuilder.pushEntity}), the pack's {@code block.properties} maps {@code minecraft:water} to its
> water id, and only quads with that id get the pack's water (color, transparency, waves, reflections). Without
> Fluidlogged API these blocks are the water in their space and draw its surface in their own model, so the surface
> was tagged as seagrass (or kelp, coral...) and drawn as plain tinted glass: opaque blue squares in the water.
>
> <ul>
>   <li>{@link #splitLayers}: the plant draws in the cut-out layer, as with Fluidlogged API, and only the water
>       surface in the translucent layer.</li>
>   <li>{@link #shaderBlockState}, called at the head of OptiFine's {@code SVertexBuilder.pushEntity} (patch
>       {@code asm.ShaderWaterPatch}): in the translucent layer such a block reports vanilla water, so its surface
>       carries water's id. The plant, in the cut-out layer, keeps its own.</li>
> </ul>
> Without OptiFine nothing calls the hook; with Fluidlogged API none of these blocks is pseudo-water and nothing
> changes.

### `UnderwaterSound`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/client/UnderwaterSound.java`

> 1.14.4's underwater sounds ({@code UnderwaterAmbientSounds}): the loop, which fades in over 2 seconds
> under water and out twice as fast above it, and the one-off additions, which stop when the head leaves
> the water. Both are heard everywhere at once (no position), as 1.14.4's "global" sounds.

### `WaterClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/client/WaterClient.java`

> The water stream's client side. FML registers this class on the client only; nothing a server runs
> names it.
>
> <ul>
>   <li><b>Texture</b>: 1.13's gray water texture in place of 1.12.2's blue one ({@link WaterTexturePack}),
>       put in before the block atlas is first stitched, while biome colors are on. Forge's water fluid
>       gets 1.13's default blue as its color, so tanks and pipes that draw it with the fluid's color are
>       not gray - except while the block models bake ({@link #fluidColorWhileBaking}).</li>
>   <li><b>Fog</b>, 1.14.4's {@code FogRenderer}: under water the fog is exponential-squared (density 0.05,
>       clearing to 0.02 over 30 seconds under water, 0.005 thicker in swamps), colored by the biome's water
>       fog color (blending over 5 seconds as the biome changes), darker below y=32 as all fog is, and
>       brightened the longer the head stays under. Respiration and Water Breathing no longer clear it.</li>
>   <li><b>Ambience</b>, 1.14.4's {@code UnderwaterAmbientSoundHandler}: sounds on going under and coming
>       up, the loop, and a 1% chance a tick of an addition (1 in 10 of those rare, 1 in 100 ultra rare).</li>
>   <li><b>Air bar</b> while air refills above water ({@link GradualAir}): 1.13 shows the bubbles whenever
>       air is not full, where 1.12.2 shows them only under water.</li>
>   <li><b>Floating items</b> on the client's own copies ({@link FloatingItems}).</li>
>   <li><b>Shallow-water jump</b> ({@link ShallowWater}), where 1.12.2 moves the player.</li>
> </ul>

### `WaterTexturePack`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/client/WaterTexturePack.java`

> Serves 1.13's water textures in place of 1.12.2's, only while biome water colors are on.
>
> <p>The files live in this mod's own folder ({@code textures/water/}), not under {@code minecraft}, so
> switching the colors off brings back 1.12.2's blue texture. The pack sits after the game's and the
> mods' packs and before any resource pack the player picks, so a player's own water texture still wins.

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `ModConfig`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ModConfig.java`

- **L475-L475** [Javadoc] → `public static final class EventHandler`
  > Saves edits made in the in-game config screen.

### `RetroFutureUpdateAquatic`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/RetroFutureUpdateAquatic.java`

- **L32-L35** [Javadoc] → `public static final BiomeWeights BIOME_WEIGHTS`
  > How often each ocean biome generates: its line in RetroFutureCore's {@code biomes.weights} list (Core 1.6.0), set on
  > Core's Biome Weights page. Each weight moves the temperature thresholds of 1.13's ocean layer (see OceanWeights).
- **L103-L107** [Javadoc] → `public void serverStarted(FMLServerStartedEvent event)`
  > Starts the headless self-test when a test build asks for one ({@code -Pselftest=<stream>}).
  >
  > <p>Reached by name, so a release jar - which has no test classes - never links against them.

### `ChestPairingPatch`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/ChestPairingPatch.java`

- **L44-L44** [Javadoc] → `private static void head(MethodNode m, String gateDesc, int[] loads, int[] loadOps, String hook, String hookDesc, int ret)`
  > {@code if (ChestPairing.handles(arg0)) return hook(args);} at the head of a method.

### `Patches`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/asm/Patches.java`

- **L12-L12** [Javadoc] → `final class Patches`
  > What the patches share: reading and writing a class, and finding a method by either of its names.
- **L17-L17** [Javadoc] → `static final String HOOKS`
  > Where the patched code calls back into the mod. Only named here, never loaded.
- **L29-L29** [Javadoc] → `static byte[] write(ClassNode node)`
  > Max stack and locals recomputed; frames kept as they are (no patch adds a branch).
- **L36-L36** [Javadoc] → `static boolean named(String name, String mcp, String srg)`
  > @return true if a name is the member's development (MCP) or release (SRG) name

### `BabyModels`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/babies/client/BabyModels.java`

- **L26-L26** [Javadoc] → `public static boolean active()`
  > @return true when babies draw 26.1's models

### `BabyTurtleModel`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/babies/client/model/BabyTurtleModel.java`

- **L12-L12** [Javadoc] → `public final class BabyTurtleModel extends BabyModel<EntityTurtle>`
  > 26.3's {@code BabyTurtleModel} with {@code TurtleModel.setupAnim} (laying an egg is 1.13's digging).

### `BlockCarvedPumpkin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlockCarvedPumpkin.java`

- **L22-L22** [Javadoc] → `private final Predicate<IBlockState> head`
  > The head of a golem: a carved pumpkin (this block) or a jack o'lantern.

### `BlockPrismarineSlab`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlockPrismarineSlab.java`

- **L19-L19** [Javadoc] → `public boolean canHoldWater(IBlockState state, net.minecraft.world.IBlockAccess world, net.minecraft.util.math.BlockPos pos)`
  > 1.13: a half slab holds water, a double one (a full block) does not.
- **L27-L27** [Javadoc] → `public enum Variant implements IStringSerializable`
  > The only variant there is.
- **L37-L37** [Javadoc] → `Block half`
  > The half slab every one of these drops and is picked as; set once both exist.
- **L101-L101** [Javadoc] → `public static final class Half extends BlockPrismarineSlab`
  > The slab itself.
- **L114-L114** [Javadoc] → `public static final class Double extends BlockPrismarineSlab`
  > Two slabs stacked into one block space.

### `BlocksContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlocksContent.java`

- **L51-L51** [Javadoc] → `private static final Map<String, Integer> PRISMARINES`
  > The three prismarines, by 1.13 name, with vanilla's state each is made of.
- **L173-L177** [Javadoc] → `private static void dispensers(Item carved)`
  > Dispensers: a carved pumpkin goes onto a golem's body (building it) or onto a mob's head, as 1.12.2's
  > pumpkin did; the plain pumpkin is just dropped now (1.13); the undyed box is placed as the dyed
  > ones are, by vanilla's own shulker box behavior.
- **L265-L268** [Javadoc] → `private static void jackOLanternFromCarved(IForgeRegistry<IRecipe> registry)`
  > 1.13's jack o'lantern is a carved pumpkin and a torch. Vanilla's recipe is edited in place, as the
  > family narrows recipes: only the pumpkin slot changes, and the recipe keeps its name and advancement.
- **L285-L288** [Javadoc] → `private static void widen(IForgeRegistry<IRecipe> registry, String name, ItemStack old, Ingredient wider)`
  > Edits a vanilla shaped recipe in place, as the family narrows recipes: every slot that takes {@code old} takes
  > {@code wider} instead, and the recipe keeps its name, its book entry and its advancement.

### `BlocksEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlocksEvents.java`

- **L32-L32** [Javadoc] → `public static final int WOOD_BURN_TIME`
  > A log's furnace time: 1.12.2 gives every wooden item block 300 ticks; wood is a plain item.
- **L38-L42** [Javadoc] → `public static void washShulkerBox(PlayerInteractEvent.RightClickBlock event)`
  > A dyed shulker box used on a cauldron with water comes out undyed, contents and name kept, and the
  > cauldron loses one level - current Java's {@code CauldronInteraction.SHULKER_BOX}, which applies to
  > the sixteen dyed boxes only. Not while sneaking, which uses the item instead (and places the box).
- **L74-L74** [Javadoc] → `public static void harvestDrops(BlockEvent.HarvestDropsEvent event)`
  > A bark log (vanilla's {@code axis=none}) is wood: it drops the wood item, Silk Touch or not.

### `BlocksHooks`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/BlocksHooks.java`

- **L23-L27** [Javadoc] → `public static Block wornPumpkin()`
  > {@code EntityLiving.getSlotForItemStack} asks for this where 1.12.2 names {@code Blocks.PUMPKIN}: the
  > block whose item goes on the head. 1.13 moved that to the carved pumpkin (whose item says so itself),
  > so the plain pumpkin is an ordinary item: held, not worn.
- **L33-L37** [Javadoc] → `public static BlockPattern.PatternHelper golemMatch(BlockPattern pattern, World world, BlockPos pos, BlockPumpkin block)`
  > {@code BlockPumpkin.trySpawnGolem} matches its golem patterns through this: no match for the plain
  > pumpkin (1.13's plain pumpkin builds nothing, however it was placed), vanilla's match for anything
  > else (the carved pumpkin, jack o'lanterns, other mods' subclasses).
- **L46-L49** [Javadoc] → `public static ItemStack pickBlock(Block block, IBlockState state, ItemStack vanilla)`
  > {@code BlockLog.getPickBlock} (added by the patch) passes vanilla's answer through this: a bark log -
  > 1.13's wood - picks the wood item rather than the log.

### `EndermanStare`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/EndermanStare.java`

- **L80-L80** [Javadoc] → `private static Item mask()`
  > @return the carved pumpkin's item, or null without this stream
- **L87-L90** [Javadoc] → `public static boolean shouldAttackPlayer(EntityEnderman enderman, EntityPlayer player)`
  > 1.14.4's {@code EndermanEntity.shouldAttackPlayer}: not with a carved pumpkin on the head; otherwise
  > only if the player looks straight at the enderman's eyes and can see it.
- **L115-L120** [Javadoc] → `static final class FindPlayer extends EntityAINearestAttackableTarget<EntityPlayer>`
  > 1.14.4's {@code EndermanEntity.FindPlayerGoal}, on 1.12.2's target task. Beside the carved pumpkin it
  > keeps 1.14.4's two other changes to 1.12.2's task: an enderman riding something does not teleport
  > at its target, and a target it has locked onto is kept only while it is alive, not a spectator, not
  > invulnerable and not on its team (else the ordinary target rules decide).
- **L124-L124** [Javadoc] → `private EntityPlayer player`
  > The player staring at it, before the five ticks it waits to turn on them.

### `ItemCarvedPumpkin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/ItemCarvedPumpkin.java`

- **L25-L28** [Javadoc] → `public void renderHelmetOverlay(ItemStack stack, EntityPlayer player, net.minecraft.client.gui.ScaledResolution resolution, float partialTicks)`
  > Forge draws vanilla's pumpkin blur only for vanilla's pumpkin and asks the item for anything else.
  > Stripped from the dedicated server with the annotation; the drawing is in a client class.

### `ItemWood`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/ItemWood.java`

- **L30-L30** [Javadoc] → `public IBlockState state()`
  > @return vanilla's bark log state for this wood
- **L42-L42** [Javadoc] → `static ItemStack log(BlockPlanks.EnumType type, int count)`
  > @return the log item (metadata included) the crafting recipe takes for this wood

### `Placement`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/Placement.java`

- **L34-L34** [Javadoc] → `static float[] hit(PlayerInteractEvent.RightClickBlock event)`
  > @return the hit position inside the clicked block, as the item use methods take it
- **L44-L44** [Javadoc] → `static BlockPos target(World world, BlockPos clicked, EnumFacing face)`
  > @return where an item block used on this face of this block goes: the block itself if replaceable
- **L49-L54** [Javadoc] → `static boolean blockTakesClick(PlayerInteractEvent.RightClickBlock event, float[] hit)`
  > Vanilla's first step of a right-click on a block: the block may take the click (a chest opens, a
  > door swings) unless the player sneaks with something in hand.
  >
  > @return true if the clicked block used the click, so nothing is placed
- **L71-L74** [Javadoc] → `static boolean roomFor(World world, BlockPos pos, Block block, EnumFacing face, EntityPlayer player, ItemStack stack)`
  > @return true if the block could go at {@code pos} by everything vanilla checks except the block's own
  > support rule: the space is replaceable, the player may edit it, and no entity is in the way
- **L84-L88** [Javadoc] → `static EnumActionResult place(EntityPlayer player, World world, BlockPos pos, EnumFacing face, EnumHand hand, float[] hit)`
  > Places the held item block at {@code pos} (server side only).
  >
  > @return SUCCESS whether or not a protection mod refused it, as vanilla's item reports

### `PumpkinCarving`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/PumpkinCarving.java`

- **L57-L57** [Javadoc] → `static void carve(World world, BlockPos pos, EnumFacing face, EntityPlayer player, ItemStack shears, net.minecraft.util.EnumHand hand)`
  > The carving itself, server side.

### `BlocksClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/client/BlocksClient.java`

- **L34-L34** [Javadoc] → `private static final String LAYERS`
  > {@code RenderLivingBase.layerRenderers}

### `PumpkinOverlay`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/blocks/client/PumpkinOverlay.java`

- **L11-L11** [Javadoc] → `public final class PumpkinOverlay`
  > Vanilla's pumpkin blur ({@code GuiIngame.renderPumpkinOverlay}), for a worn carved pumpkin.

### `BlockBubbleColumn`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BlockBubbleColumn.java`

- **L30-L30** [Javadoc] → `public static final PropertyBool DRAG`
  > 1.13's {@code drag}: true pulls down (magma), false pushes up (soul sand).
- **L33-L33** [Javadoc] → `static final int TICK_RATE`
  > 1.14.4's tick rate.
- **L54-L54** [Javadoc] → `public IBlockState withDrag(boolean drag)`
  > @return this column's state for a drag direction
- **L111-L111** [Javadoc] → `public boolean canSurvive(IBlockAccess world, BlockPos pos)`
  > @return true if the block below can carry a column: soul sand, a magma block or more column
- **L147-L147** [Javadoc] → `public boolean canCollideCheck(IBlockState state, boolean hitIfLiquid)`
  > Only a ray trace that stops on liquids (a bucket's) stops here, as on its water.
- **L153-L153** [Javadoc] → `public boolean isReplaceable(IBlockAccess world, BlockPos pos)`
  > 1.13's bubble column is replaceable: a block placed here takes its place.
- **L159-L159** [Javadoc] → `public IBlockState drained(IBlockState state)`
  > Without Fluidlogged API, 1.13's bucket takes the water and leaves air, as draining it does with it.

### `BoatRocking`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BoatRocking.java`

- **L15-L15** [Javadoc] → `public static final int ROCKING_TICKS`
  > 1.14.4: how long a boat rocks before it sinks or is thrown.
- **L37-L37** [Javadoc] → `static void touch(EntityBoat boat, boolean downwards)`
  > The column under this boat has air above it this tick.
- **L52-L52** [Javadoc] → `public static int ticks(EntityBoat boat)`
  > @return the ticks this boat has left to rock (server side), 0 if it is not rocking
- **L58-L58** [Javadoc] → `public static void tickServer(World world)`
  > One server tick of 1.14.4's {@code updateRocking} for every rocking boat in this world.
- **L97-L97** [Javadoc] → `public static void tickClient(World world)`
  > One client tick: the same count, and the angle drawn from it.
- **L125-L125** [Javadoc] → `public static float angle(EntityBoat boat, float partialTicks)`
  > @return the rocking angle to draw this boat at, in degrees; 0 when it is not rocking

### `BubbleColumns`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleColumns.java`

- **L20-L20** [Javadoc] → `public static final int BASE_DELAY`
  > 1.14.4's soul sand and magma block tick rate.
- **L23-L23** [Javadoc] → `private static final Map<World, Map<BlockPos, Long>> PENDING`
  > Bases waiting to start a column, per world: position -> world time it is due.
- **L29-L29** [Javadoc] → `public static boolean isBase(Block block)`
  > @return true for the blocks that start a column: soul sand (upward) and magma (downward)
- **L34-L34** [Javadoc] → `public static boolean isVanillaSource(IBlockState state)`
  > @return true for plain still or flowing water at level 0: a source, nothing else in it
- **L40-L40** [Javadoc] → `public static boolean canExistIn(IBlockState state)`
  > Today's {@code canExistIn}: a column or a plain water source. Never flowing water, kelp or coral.
- **L46-L51** [Javadoc] → `public static IBlockState columnFor(IBlockState below)`
  > Today's {@code getColumnState}.
  >
  > @return the state a block over {@code below} must be: the same column, an upward column over soul
  > sand, a whirlpool over magma, else still water
- **L70-L81** [Javadoc] → `public static int updateColumn(World world, BlockPos pos, IBlockState below)`
  > Today's {@code updateColumn}: sets {@code pos} and every column or water source block above it, in
  > one go, to what the block below {@code pos} asks for; stops at the first block that is neither, or
  > that already is.
  >
  > <p>Columns are set with flag 2 (clients and observers, no neighbor updates), as today's. Blocks that
  > go back to still water are then given a neighbor update of their own so that water flows on from
  > them: a column never flows, still water does.
  >
  > @param below the state under {@code pos}
  > @return how many blocks changed
- **L111-L111** [Javadoc] → `public static void scheduleBase(World world, BlockPos base)`
  > Puts a base on the list, due in {@link #BASE_DELAY} ticks, unless it is already waiting.
- **L124-L124** [Javadoc] → `public static Long due(World world, BlockPos base)`
  > @return the world time a waiting base is due, or null if it is not waiting
- **L131-L135** [Javadoc] → `public static int runDue(World world, long now)`
  > Starts the column over every base due by {@code now} that is still soul sand or magma and loaded.
  >
  > @return how many bases were due

### `BubbleContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleContent.java`

- **L20-L20** [Javadoc] → `static final int GENERATOR_WEIGHT`
  > Generators run lightest first; this one looks for bases after every other has placed its blocks.
- **L38-L38** [Javadoc] → `public static BlockBubbleColumn column()`
  > @return the bubble column block, or null when the stream is off

### `BubbleEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleEvents.java`

- **L21-L21** [Javadoc] → `static final int AIR_REFILL`
  > 1.14.4's {@code determineNextAir}: air comes back 4 a tick, as out of water.
- **L27-L30** [Javadoc] → `public static void onNeighborNotify(BlockEvent.NeighborNotifyEvent event)`
  > 1.13's soul sand and magma block: placed, or with water appearing above them, they start a column
  > 20 ticks later.
- **L55-L61** [Javadoc] → `public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event)`
  > 1.13: a mob or player whose eyes are in a bubble column gets its air back instead of losing it.
  >
  > <p>Runs at the start of the entity's tick; vanilla's air rule comes after it in the same tick and
  > still takes its one point, so that point is added here first. The result is +4 a tick to full (seen
  > as 299 at the top, which draws as ten full bubbles), the rate of 1.14.4's {@code determineNextAir}.

### `BubbleGenerator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/BubbleGenerator.java`

- **L30-L35** [Javadoc] → `public static int formInArea(World world, int x0, int z0)`
  > Starts a column over every soul sand and magma block with a water source above it in the 16x16
  > area from {@code (x0, z0)}: the area a chunk's population writes to.
  >
  > @return how many columns were started

### `SectionPalettes`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/SectionPalettes.java`

- **L35-L35** [Javadoc] → `static boolean mayHoldBase(ExtendedBlockStorage section)`
  > @return false only if no block of the section can be soul sand or magma

### `RenderBoatRocking`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/bubble/client/RenderBoatRocking.java`

- **L82-L82** [Javadoc] → `protected ResourceLocation getEntityTexture(EntityBoat boat)`
  > Never used: the inner renderer binds its own texture.

### `ClientSetup`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/client/ClientSetup.java`

- **L79-L79** [Javadoc] → `public void pseudoWaterLayers(net.minecraftforge.client.event.ModelBakeEvent event)`
  > Pseudo-water models: the plant cut-out, the water surface translucent (ShaderWater).

### `BlockUnderwater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/BlockUnderwater.java`

- **L33-L33** [Javadoc] → `public static final Material OCEAN_PLANT`
  > 1.13's {@code OCEAN_PLANT}: kelp and living coral. Water does not wash it away (it holds the water).
- **L40-L40** [Javadoc] → `public static final Material SEA_GRASS`
  > 1.13's {@code SEA_GRASS}: as {@link #OCEAN_PLANT}, and a block placed there replaces it.
- **L48-L51** [Javadoc] → `public static final Material BUBBLE_COLUMN`
  > 1.13's {@code BUBBLE_COLUMN} without its liquid flag: 1.12.2 code that sees a liquid material reads the
  > block as {@code BlockLiquid}, and the column's water is real water here anyway.
- **L54-L54** [Javadoc] → `private final boolean pseudoWater`
  > True if this block is the water in its space ({@link PseudoWater}); fixed when it is made.
- **L57-L57** [Javadoc] → `private final Material dryMaterial`
  > What the block is made of when dry, as the water in its space; with Fluidlogged API, its material.
- **L64-L67** [Javadoc] → `protected BlockUnderwater(Material material, Material dryMaterial, MapColor color)`
  > @param material    the block's material with Fluidlogged API
  > @param dryMaterial what it is made of when dry without Fluidlogged API (every state starts as water then)
- **L79-L82** [Javadoc] → `protected boolean canBeDry()`
  > @return true if this block may be dry (coral, coral fans), so that without Fluidlogged API it has
  > {@link PseudoWater#WATERLOGGED}. Asked from {@code Block}'s constructor: return a constant.
- **L87-L87** [Javadoc] → `protected BlockStateContainer container(IProperty<?>... own)`
  > @return the state container: these properties, plus {@link PseudoWater}'s when it is used
- **L97-L97** [Javadoc] → `protected IBlockState baseState()`
  > @return the base state, with {@link PseudoWater}'s properties at their defaults when it is used
- **L106-L109** [Javadoc] → `public static boolean fullWater(IBlockAccess world, BlockPos pos)`
  > 1.14.4's placement test for kelp and seagrass ({@code isTagged(WATER) && getLevel() == 8}): a water
  > source, plain or kept in a block, or falling water.
- **L119-L119** [Javadoc] → `public static boolean plainWaterSource(IBlockAccess world, BlockPos pos)`
  > @return true for a plain water block that is a source: water with nothing else in it
- **L126-L129** [Javadoc] → `public void onBlockAdded(World world, BlockPos pos, IBlockState state)`
  > A block that needs water checks, once this tick is over, that it has a source. Without Fluidlogged API it
  > is the water itself.
- **L137-L137** [Javadoc] → `public static void breakLeavingWater(World world, BlockPos pos)`
  > Breaks the block with its drops, leaving its water, as today's game does when its support goes.
- **L147-L147** [Javadoc] → `public static void removeLeavingWater(World world, BlockPos pos)`
  > Removes the block with no drops, leaving its water.
- **L157-L160** [Javadoc] → `public IBlockState placedIn(IBlockState state, IBlockAccess world, BlockPos pos)`
  > @return a state placed at this position: without Fluidlogged API, in water if it replaces a plain water
  > source (blocks that can be dry); with it, unchanged, as Fluidlogged API keeps the water itself
- **L165-L165** [Javadoc] → `public static IBlockState dry(IBlockState state)`
  > @return the state without its water, without Fluidlogged API; unchanged with it
- **L205-L205** [Javadoc] → `public boolean isReplaceable(IBlockAccess world, BlockPos pos)`
  > As water, placing another block here does not replace it (its material would say so); seagrass overrides.
- **L268-L272** [Javadoc] → `public BlockRenderLayer getRenderLayer()`
  > Cut-out, as 1.13's plants; the water around it is Fluidlogged API's to draw. Without Fluidlogged API,
  > translucent, the water's layer, for the surface it draws; {@link #canRenderInLayer} also draws the plant
  > cut-out (the model is split by layer in {@code ShaderWater}).
- **L279-L282** [Javadoc] → `public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer)`
  > Without Fluidlogged API the plant draws cut-out and only its water surface translucent (the model is split by
  > {@code ShaderWater.splitLayers}), so a shader pack can tell the water from the plant.

### `Content`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/Content.java`

- **L22-L25** [Javadoc] → `public static final Composting COMPOST`
  > Items this mod makes compostable, for Village &amp; Pillage's composter: asked for while items register, handed
  > over from init (RetroFutureCore's {@code compat.Composting}, Core 1.6.0).
- **L29-L29** [Javadoc] → `private static final Map<Item, Map<Integer, String>> ITEM_MODELS`
  > item -> (metadata -> model name under this mod's {@code models/item/}), in registration order
- **L32-L32** [Javadoc] → `private static final List<Block> BLOCKS`
  > Every block registered through here, for the blockstate check.
- **L42-L47** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, @Nullable String tool)`
  > Names and registers a block. Its item, if it has one, is registered separately with
  > {@link #registerBlockItem} in the item event.
  >
  > @param tool the harvest tool ("axe", "pickaxe", "shovel"), or null for none
- **L59-L59** [Javadoc] → `public static ItemBlock registerBlockItem(IForgeRegistry<Item> registry, Block block)`
  > Registers a plain {@link ItemBlock} for a block, with its model at metadata 0.
- **L65-L65** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers a given item for a block, under the block's name, with its model at metadata 0.
- **L76-L76** [Javadoc] → `public static <I extends Item> I item(IForgeRegistry<Item> registry, String name, I item)`
  > Names and registers an item, with its model at metadata 0.
- **L86-L86** [Javadoc] → `public static void model(Item item, int meta, String model)`
  > Asks the client for one more model: {@code models/item/<model>.json} for this metadata.
- **L96-L96** [Javadoc] → `public static Map<Item, Map<Integer, String>> itemModels()`
  > @return every item model request, for the client and the self-test
- **L101-L101** [Javadoc] → `public static List<Block> blocks()`
  > @return every block registered through here
- **L106-L106** [Javadoc] → `private static final List<Block> MULTIPART`
  > Blocks drawn from a multipart-only blockstate: every state maps to the one model name "multipart".
- **L109-L115** [Javadoc] → `public static void multipart(Block block)`
  > Declares that a block's blockstate file is multipart-only.
  >
  > <p>The client then maps every state to one model name instead of one per state - the parts are
  > picked from the state when drawn, so nothing is lost, and a block whose states multiply never asks the
  > model loader for many identical models.

### `LegacyWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/LegacyWater.java`

- **L30-L30** [Javadoc] → `public static final String TAG`
  > The mark in a chunk's {@code Level} data: its blocks have their water.
- **L33-L33** [Javadoc] → `private static final int ALWAYS`
  > Every metadata value.
- **L36-L36** [Javadoc] → `private static final Map<Block, Integer> RULES`
  > Block -> the metadata bits that meant "in water" (any of them set), {@link #ALWAYS} for every state.
- **L39-L39** [Javadoc] → `private static final Map<World, Map<ChunkPos, List<BlockPos>>> PENDING`
  > Per world: chunk -> positions waiting for their water. Filled on the chunk loading thread.
- **L45-L45** [Javadoc] → `public static void always(Block block)`
  > Every saved state of this block was water.
- **L50-L50** [Javadoc] → `public static void whenBit(Block block, int bit)`
  > A saved state of this block was water when this metadata bit is set.
- **L55-L55** [Javadoc] → `private static Map<Integer, Integer> byId()`
  > @return block id -> rule, for the ids this world uses now
- **L66-L69** [Javadoc] → `public static List<BlockPos> find(NBTTagCompound level, int chunkX, int chunkZ)`
  > @param level a chunk's saved {@code Level} data
  > @return the world positions of every saved block that was water
- **L115-L115** [Javadoc] → `public static void queue(World world, BlockPos pos)`
  > Queues one position, as a chunk load would; for tests.
- **L175-L179** [Javadoc] → `public static int run(WorldServer world)`
  > Gives water to every block waiting in a world's loaded chunks.
  >
  > @return how many blocks were given water

### `ModernWorlds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/ModernWorlds.java`

- **L14-L14** [Javadoc] → `private static boolean available`
  > False once a RetroFutureCore without {@code ModernGeneration} turned out to be installed.
- **L20-L20** [Javadoc] → `public static boolean placesFeatures(World world, @Nullable IChunkGenerator generator)`
  > @return true if this world's generator places today's features itself (its {@code IWorldGenerator} hand-off)
- **L33-L33** [Javadoc] → `public static boolean placesFeatures(World world)`
  > @return true if this world's generator places today's features itself
- **L38-L41** [Javadoc] → `public static String biomeAt(World world, BlockPos pos)`
  > @return today's biome at a block in three dimensions, without its namespace ({@code "warm_ocean"}), in a world
  > whose generator knows it; null in any other world

### `OceanKind`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/OceanKind.java`

- **L16-L16** [Javadoc] → `NONE`
  > Not an ocean. Rivers, swamps and beaches are NONE too; ask the biome dictionary for those.
- **L19-L19** [Javadoc] → `private static final double WARM_ABOVE`
  > 1.13's ocean temperature thresholds on its temperature noise.
- **L22-L22** [Javadoc] → `private static final double SCALE`
  > Blocks per noise unit: patches a few hundred blocks across, as 1.13's ocean temperature layer.
- **L30-L30** [Javadoc] → `private static volatile RealTemperatures realTemperatures`
  > Where vanilla's oceans carry 1.13's temperatures; null without the oceans stream.
- **L33-L33** [Javadoc] → `public interface RealTemperatures`
  > Answers whether the biome at a column of a world came from a map with 1.13's ocean temperatures.
- **L38-L38** [Javadoc] → `public static void register(Biome biome, OceanKind kind)`
  > Declares a biome to be an ocean of this kind. Called by whatever registers the biome.
- **L43-L43** [Javadoc] → `public static void useRealTemperatures(RealTemperatures rule)`
  > Called by the oceans stream, which knows where its biome map has been.
- **L48-L51** [Javadoc] → `public static OceanKind at(World world, BlockPos pos)`
  > @return the ocean kind at a position; {@link #NONE} if it is not in an ocean biome. In a world whose generator
  > runs today's generation ({@link ModernWorlds}), the kind of its biome there, in three dimensions.
- **L60-L66** [Javadoc] → `public static OceanKind of(World world, Biome biome, int x, int z)`
  > @return the ocean kind of a biome at a column of a world: as {@link #of(Biome, long, int, int)}, except
  > that vanilla's ocean and deep ocean are {@link #NORMAL} where the world's map has 1.13's temperatures. In a
  > world whose generator runs today's generation, its biomes are today's: a registered ocean is its kind, and
  > vanilla's ocean or deep ocean (which stands in for any ocean that has no 1.12 biome) is the generator's ocean
  > at the column's sea surface.
- **L82-L85** [Javadoc] → `public static OceanKind of(Biome biome, long seed, int x, int z)`
  > @return the ocean kind of a biome at a column, for a world with this seed, as in a map without 1.13's
  > temperatures: vanilla's ocean and deep ocean take theirs from the noise
- **L103-L103** [Javadoc] → `public static OceanKind ofModern(String id)`
  > @return the ocean kind of today's biome, by its id without the namespace ({@code "deep_lukewarm_ocean"})
- **L126-L126** [Javadoc] → `public static OceanKind fromNoise(long seed, int x, int z)`
  > @return the temperature an ordinary ocean has at a column
- **L141-L141** [Javadoc] → `public static synchronized double temperature(long seed, int x, int z)`
  > @return the raw noise, about -1 to 1
- **L151-L151** [Javadoc] → `public boolean isWarmish()`
  > @return true for warm and lukewarm, where tropical fish and pufferfish live
- **L156-L156** [Javadoc] → `public boolean isOcean()`
  > @return true for any ocean

### `Owners`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/Owners.java`

- **L13-L16** [Javadoc] → `public static final String VILLAGE_AND_PILLAGE`
  > Village &amp; Pillage Backport. Its stripped logs and wood, blue ice and the five woods' trapdoors, buttons and
  > plates, and the sea pickle, are RetroFutureCore's since 1.3.1 (Core's shared blocks).
- **L22-L22** [Javadoc] → `public static boolean present(String owner)`
  > @return true if the owning mod is installed, so its block is used and ours is never registered
- **L27-L30** [Javadoc] → `public static Block block(String owner, String name)`
  > @return the block registered under {@code owner:name} if the owner is installed, else ours under
  > this mod's id; null if neither exists (the stream that would register ours is switched off)
- **L38-L38** [Javadoc] → `public static Item item(String owner, String name)`
  > @return the item for {@code name} the same way as {@link #block}, or null
- **L46-L50** [Javadoc] → `public static Item ours(String name)`
  > Looks up another stream's item by name, so streams never link against each other's classes.
  >
  > @return this mod's item {@code name}, or null when its stream is switched off
- **L57-L57** [Javadoc] → `public static Block ourBlock(String name)`
  > As {@link #ours(String)}, for blocks.

### `PseudoWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/PseudoWater.java`

- **L26-L26** [Javadoc] → `public static final PropertyInteger LEVEL`
  > Vanilla water's level, here always 0.
- **L29-L29** [Javadoc] → `public static final PropertyBool WATERLOGGED`
  > 1.13's waterlogged property, on blocks that can also be dry.
- **L32-L32** [Javadoc] → `public static final PropertyBool SURFACE`
  > Drawn-only: this block is water and nothing water-like is above it.
- **L35-L35** [Javadoc] → `public static final int WATER_OPACITY`
  > Vanilla water's light opacity in 1.12.2.
- **L38-L38** [Javadoc] → `private static final ThreadLocal<Boolean> FORCED`
  > Self-tests: makes blocks constructed on this thread use (or not use) this model.
- **L44-L44** [Javadoc] → `public static boolean active()`
  > @return true when blocks made now are the water in their space: Fluidlogged API is not installed
- **L50-L50** [Javadoc] → `public static void forceForTest(Boolean on)`
  > Self-tests only: blocks constructed on this thread use the model ({@code true}), or not; null to stop.
- **L59-L59** [Javadoc] → `public static boolean isPseudoWater(Block block)`
  > @return true if this block was made as the water in its space
- **L64-L67** [Javadoc] → `public static BlockStateContainer container(Block block, boolean canBeDry, IProperty<?>... own)`
  > Builds a state container: the block's own properties, plus {@link #LEVEL}, {@link #SURFACE} and (for blocks
  > that can be dry) {@link #WATERLOGGED} when {@link #active()}. Called from {@code Block}'s constructor.
- **L81-L81** [Javadoc] → `public static IBlockState base(IBlockState state)`
  > @return the state with LEVEL 0, not at the surface, and waterlogged if it can be dry; unchanged otherwise
- **L90-L90** [Javadoc] → `public static boolean isWater(IBlockState state)`
  > @return true if this state is water: always, unless it has {@link #WATERLOGGED} false
- **L95-L95** [Javadoc] → `public static IBlockState withWater(IBlockState state, boolean water)`
  > @return the state in water or dry, if it has {@link #WATERLOGGED}; else unchanged
- **L100-L100** [Javadoc] → `public static int waterloggedBit(IBlockState state, int bit)`
  > @return {@code bit} if the state has {@link #WATERLOGGED} true, else 0
- **L105-L105** [Javadoc] → `public static IBlockState fromBit(IBlockState state, int meta, int bit)`
  > @return the state's water from a metadata bit, if it has {@link #WATERLOGGED}; else unchanged
- **L110-L110** [Javadoc] → `public static Material material(IBlockState state, Material dry)`
  > @return water if the state is water, else the block's dry material
- **L115-L115** [Javadoc] → `public static int lightOpacity(IBlockState state)`
  > @return water's light opacity if the state is water, else none
- **L120-L120** [Javadoc] → `public static IBlockState actualState(IBlockState state, IBlockAccess world, BlockPos pos)`
  > @return the state with LEVEL 0 and {@link #SURFACE} worked out from the block above
- **L126-L126** [Javadoc] → `public static IBlockState leftBehind(IBlockState state)`
  > @return what is left in this position when the block goes: still water if it was water, else air
- **L131-L131** [Javadoc] → `public static boolean removedByPlayer(Block block, IBlockState state, World world, BlockPos pos, EntityPlayer player)`
  > {@code Block.removedByPlayer}, leaving water behind.
- **L137-L137** [Javadoc] → `public static void exploded(Block block, World world, BlockPos pos, Explosion explosion)`
  > {@code Block.onBlockExploded}, leaving water behind.
- **L143-L143** [Javadoc] → `public static void breakNaturally(World world, BlockPos pos, IBlockState state)`
  > Drops the block and leaves water or air, as when its support goes.

### `PseudoWaterBlock`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/PseudoWaterBlock.java`

- **L9-L9** [Javadoc] → `boolean isPseudoWater()`
  > @return true if this block was made as the water in its space; false when Fluidlogged API holds its water
- **L12-L12** [Javadoc] → `default boolean isWater(IBlockState state)`
  > @return true if this state is water (only meaningful when {@link #isPseudoWater()})
- **L17-L17** [Javadoc] → `default IBlockState drained(IBlockState state)`
  > @return this state without its water, as an empty bucket leaves it, or null if a bucket cannot take it
- **L24-L24** [Javadoc] → `default IBlockState filled(IBlockState state)`
  > @return this state filled with water, as a water bucket fills it, or null if it cannot be filled

### `PseudoWaterEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/PseudoWaterEvents.java`

- **L24-L24** [Javadoc] → `private static PseudoWaterBlock at(World world, BlockPos pos)`
  > @return the block at a position if it is the water in its space, or null

### `RequiredWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/RequiredWater.java`

- **L29-L29** [Javadoc] → `public static void check(World world, BlockPos pos)`
  > Checks the block at a position at the end of this world tick. Server thread only.
- **L39-L43** [Javadoc] → `public static int flush(World world)`
  > Does the waiting checks of a world now.
  >
  > @return how many blocks were given water

### `SharedSounds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/SharedSounds.java`

- **L21-L21** [Javadoc] → `public static final SoundEvent MUSIC_UNDER_WATER`
  > 1.13's {@code music.under_water} (1.13-pre1): Axolotl, Dragon Fish and Shuniji, played by RetroFutureCore's music owner.
- **L24-L24** [Javadoc] → `public static final SoundType WET_GRASS`
  > 1.13's {@code SoundType.WET_GRASS}: volume 1, pitch 1.

### `WaterSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/WaterSpawning.java`

- **L15-L15** [Javadoc] → `public static final BiPredicate<IBlockAccess, BlockPos> IN_WATER`
  > 1.14.4's {@code IN_WATER} placement test.
- **L27-L30** [Javadoc] → `public static void init()`
  > Sets {@link #IN_WATER} on {@code SpawnPlacementType.IN_WATER}, unless something else already gave it a test.
  > Without Fluidlogged API nothing is waterlogged, and 1.12.2's own test is already this one.

### `FluidloggedAccess`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/common/fluidlogged/FluidloggedAccess.java`

- **L14-L14** [Javadoc] → `public static IBlockState fluidOrReal(World world, BlockPos pos)`
  > @return the fluid Fluidlogged API keeps at the position, as a block state, or the block there if none
- **L19-L19** [Javadoc] → `public static IBlockState fluidState(World world, BlockPos pos, IBlockState here)`
  > @return the fluid kept in this block, as a block state; ask only where there is some

### `PillarCompat`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/compat/PillarCompat.java`

- **L29-L29** [Javadoc] → `public static void loadComplete()`
  > Load complete: Pillar's enum exists from its class load, but nothing places structures before a world.
- **L58-L58** [Javadoc] → `static boolean water(World world, BlockPos pos)`
  > @return true if Pillar should treat this block as water
- **L134-L137** [Javadoc] → `static BlockPos topSolid(World world, BlockPos pos)`
  > Pillar's getTopSolidBlock: down from above the top segment to the first opaque cube that is no leaf or plant;
  > the position above it.
- **L153-L156** [Javadoc] → `static BlockPos topWater(World world, BlockPos pos)`
  > Pillar's getTopLiquidBlock, asking "holds water" (or is lava) where it asks "is a liquid block": the position
  > above the topmost one.

### `RtgCompat`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/compat/RtgCompat.java`

- **L34-L34** [Javadoc] → `public static void postInit()`
  > Post-init: RTG registers its own biomes in its post-init and locks the list at load complete.
- **L58-L58** [Javadoc] → `public static boolean handles(World world)`
  > @return true if this world's chunks come from RTG
- **L63-L66** [Javadoc] → `public static Biome biomeAt(World world, int x, int z)`
  > @return the biome RTG gives this column once its chunk is made (after its coast repair), without making the
  > chunk; null outside RTG worlds or if its landscape cannot be read

### `RtgOceans`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/compat/RtgOceans.java`

- **L39-L45** [Javadoc] → `private static void knownMod(List<Biome> oceans) throws ClassNotFoundException`
  > A realistic biome keeps its settings in {@code config/RTG/biomes/<mod>/<biome>.cfg}, the mod looked up by the
  > biome's namespace in RTG's {@code ModCompat.Mods} enum (by constant name), and the constructor throws for a mod
  > the enum does not list. So this mod is added to it, as a constant named after its mod id, with Forge's
  > {@link net.minecraftforge.common.util.EnumHelper}; RTG never switches over the enum, so a new constant is safe.
  > The enum is {@code rtg.compat.ModCompat$Mods} in the Unofficial fork, {@code rtg.util.ModCompat$Mods} in 6.1.
- **L66-L70** [Javadoc] → `static final class Ocean extends RealisticBiomeBase`
  > One of the oceans, built like RTG's own vanilla oceans: its ocean or deep ocean terrain (by the biome's base
  > height, -1.0 or -1.8), its ocean surface laid with the biome's own top and filler blocks, its ocean decorations,
  > no rivers or lakes. RTG still runs the biome's own decoration, so icebergs and the like come as usual.
- **L77-L77** [Javadoc] → `private boolean deep()`
  > Called from the super constructor, where {@link #baseBiome()} is already set.

### `CtWaterColors`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/compat/crafttweaker/CtWaterColors.java`

- **L18-L18** [Javadoc] → `public static void set(String biome, int water)`
  > Sets a biome's water color, or every biome of a mod's with {@code "modid:*"}.
- **L24-L24** [Javadoc] → `public static void set(String biome, int water, int fog)`
  > Sets a biome's water and underwater fog colors.
- **L30-L30** [Javadoc] → `public static void setFog(String biome, int fog)`
  > Sets a biome's underwater fog color only.

### `BlockConduit`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/BlockConduit.java`

- **L36-L36** [Javadoc] → `private final boolean pseudoWater`
  > True if this block is the water in its space when waterlogged ({@link PseudoWater}).
- **L73-L73** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer)`
  > Without Fluidlogged API, waterlogged when placed into a plain water source, as 1.14's.
- **L142-L142** [Javadoc] → `public boolean canDropFromExplosion(Explosion explosion)`
  > Explosions never lose it (1.14.4's loot tables list it as immune): it drops here, always.
- **L195-L198** [Javadoc] → `public BlockRenderLayer getRenderLayer()`
  > The model is empty; cut-out keeps it out of the translucent pass. Without Fluidlogged API it draws a water
  > surface when waterlogged at the top of the water: translucent, the water's layer.
- **L205-L208** [Javadoc] → `public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer)`
  > Without Fluidlogged API the plant draws cut-out and only its water surface translucent (the model is split by
  > {@code ShaderWater.splitLayers}), so a shader pack can tell the water from the plant.
- **L215-L215** [Javadoc] → `public boolean isPassable(IBlockAccess world, BlockPos pos)`
  > 1.14.4: {@code allowsMovement} is false.
- **L221-L221** [Javadoc] → `public EnumPushReaction getPushReaction(IBlockState state)`
  > A block with a tile entity: pistons cannot push it, as in 1.14.

### `ConduitContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/ConduitContent.java`

- **L44-L44** [Javadoc] → `public static final Potion CONDUIT_POWER`
  > Conduit Power; registered only when the stream is on, but always built so code may name it.
- **L145-L145** [Javadoc] → `public static void loot(LootTableLoadEvent event)`
  > The nautilus shell joins the fishing treasure pool with weight 1, as 1.13 added it.

### `ConduitPowerEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/ConduitPowerEvents.java`

- **L18-L18** [Javadoc] → `static final int REFILL`
  > 1.14.4's {@code LivingEntity.determineNextAir}: air refills 4 a tick.

### `TileEntityConduit`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/TileEntityConduit.java`

- **L36-L36** [Javadoc] → `public static final int MIN_FRAME`
  > Frame size at which the conduit is active.
- **L38-L38** [Javadoc] → `public static final int FULL_FRAME`
  > A full frame: the eye opens and the conduit attacks.
- **L40-L40** [Javadoc] → `public static final int EFFECT_TICKS`
  > Conduit Power's length, 13 s, refreshed every 2 s.
- **L126-L126** [Javadoc] → `public static boolean isFramePosition(int dx, int dy, int dz)`
  > @return true if the frame offset (dx, dy, dz) is one of the 42 positions that count
- **L135-L135** [Javadoc] → `public static boolean isFrameBlock(IBlockState state)`
  > @return true for prismarine (plain, bricks or dark) and sea lanterns
- **L167-L167** [Javadoc] → `public int range()`
  > @return the effect radius for the last frame count: 16 per 7 frame blocks
- **L249-L249** [Javadoc] → `private void spawnParticles()`
  > Client only: nautilus particles drift from frame blocks to the conduit, and around the target.
- **L282-L282** [Javadoc] → `public boolean isEyeOpen()`
  > @return true with a full frame: the eye is drawn open
- **L287-L287** [Javadoc] → `public List<BlockPos> frame()`
  > @return the frame blocks found by the last check, for tests
- **L304-L304** [Javadoc] → `public float getActiveRotation(float partialTicks)`
  > 1.14.4's rotation, in radians for the cage (the closed shell takes the same number as degrees).
- **L313-L313** [Javadoc] → `public void checkNow()`
  > Runs the 40-tick check now, as the tick would; for tests.

### `ConduitClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/client/ConduitClient.java`

- **L46-L46** [Javadoc] → `private static PotionEffect borrowed`
  > The borrowed Night Vision entry while it is in the player's map, else null.
- **L79-L79** [Javadoc] → `public static void nautilus(World world, double x, double y, double z, double dx, double dy, double dz)`
  > Adds one nautilus particle, as vanilla's particle settings and 32-block limit allow.
- **L97-L97** [Javadoc] → `public static void drawEffectIcon(int x, int y, float alpha)`
  > Draws Conduit Power's 18x18 icon at a screen position; vanilla rebinds its own sheet after.
- **L121-L121** [Javadoc] → `public static void hud(RenderGameOverlayEvent.Pre event)`
  > The world is drawn (both passes, in anaglyph 3D); the HUD is about to be.
- **L129-L129** [Javadoc] → `public static void screen(GuiScreenEvent.DrawScreenEvent.Pre event)`
  > With the HUD hidden (F1), a screen may still draw its effect list.
- **L135-L135** [Javadoc] → `public static boolean seesUnderwater(EntityPlayerSP player)`
  > @return true if this player sees underwater with Conduit Power this frame

### `ParticleNautilus`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/conduit/client/ParticleNautilus.java`

- **L37-L37** [Javadoc] → `public int getFXLayer()`
  > The block atlas, where the sprite is stitched.

### `BlockCoral`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/BlockCoral.java`

- **L29-L29** [Javadoc] → `static final Material DRY`
  > What a dead coral plant or fan is made of: no collision of its own, gray, stone-like.
- **L55-L55** [Javadoc] → `public final boolean fan`
  > True for a coral fan, false for a coral plant.
- **L57-L57** [Javadoc] → `Block dead`
  > The dead form, or null if this is dead.
- **L60-L60** [Javadoc] → `Block itemBlock`
  > The item this drops with Silk Touch and picks as: its own, or the floor fan's for a wall fan.
- **L81-L81** [Javadoc] → `public IBlockState getStateFromMeta(int meta)`
  > No metadata with Fluidlogged API; without it, bit 1 is {@code waterlogged}.
- **L97-L97** [Javadoc] → `public boolean hasSupport(IBlockAccess world, BlockPos pos, IBlockState state)`
  > @return true if this state has what it stands on
- **L109-L109** [Javadoc] → `static boolean isVanillaWaterSource(IBlockAccess world, BlockPos pos)`
  > @return true for a plain water source block: still or flowing water at level 0, nothing in it
- **L118-L118** [Javadoc] → `public boolean isInWater(IBlockAccess world, BlockPos pos, IBlockState state)`
  > 1.14.4's isInWater: waterlogged, or water touching any face.
- **L136-L136** [Javadoc] → `public void onWaterChanged(World world, BlockPos pos, IBlockState state, boolean hasWater)`
  > Its own water came or went: drained, a living coral starts its death timer.
- **L163-L163** [Javadoc] → `protected IBlockState deadState(IBlockState state)`
  > @return the dead form of this state, facing the same way, dry

### `BlockCoralBlock`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/BlockCoralBlock.java`

- **L22-L22** [Javadoc] → `final Block dead`
  > The dead form, or null if this is dead.
- **L39-L39** [Javadoc] → `public static boolean touchesWater(IBlockAccess world, BlockPos pos)`
  > @return true if water (a water block, or a waterlogged block) touches any face

### `BlockCoralWallFan`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/BlockCoralWallFan.java`

- **L37-L40** [Javadoc] → `public IBlockState getStateFromMeta(int meta)`
  > Meta 0-3: the facing. Bit 4 is the {@code waterlogged} flag without Fluidlogged API; with it, the flag is
  > ignored (see {@code common.LegacyWater}).
- **L52-L52** [Javadoc] → `public boolean hasSupport(IBlockAccess world, BlockPos pos, IBlockState state)`
  > @return true if the block behind (opposite FACING) has a solid face toward this

### `CoralContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/CoralContent.java`

- **L35-L35** [Javadoc] → `public static final SoundType CORAL`
  > 1.13's {@code SoundType.CORAL}, the living coral blocks'.
- **L56-L56** [Javadoc] → `public static List<Block> all()`
  > @return every coral block of this stream, for tests

### `CoralGenerator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/CoralGenerator.java`

- **L76-L76** [Javadoc] → `static BlockPos floor(World world, int x, int z)`
  > @return the first position above the highest block that blocks movement other than coral
- **L89-L92** [Javadoc] → `static IBlockState seaPickle(int count)`
  > A sea pickle state with this many pickles, waterlogged: this mod's own pickle, matched by property
  > name.
- **L122-L122** [Javadoc] → `public static boolean coralAt(World world, Random random, BlockPos pos, IBlockState coral)`
  > 1.14.4's func_204624_b: one coral block here, with what grows on and around it.

### `CoralPickles`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/CoralPickles.java`

- **L46-L49** [Javadoc] → `static boolean isLit(World world, BlockPos pos, IBlockState state)`
  > @return true if the sea pickle holds water: real water through RetroFutureCore, as both pickles now keep it,
  > or the stored flag older pickles still carry until their chunk converts them

### `CoralType`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/CoralType.java`

- **L5-L5** [Javadoc] → `public enum CoralType`
  > 1.13's five corals, in the order 1.13 lists them, with their map colors.

### `ItemCoralFan`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/coral/ItemCoralFan.java`

- **L48-L52** [Javadoc] → `private IBlockState wallFan(World world, BlockPos pos, EnumFacing facing)`
  > The wall fan a click places in front of the clicked side: the side is horizontal, the clicked block stays, the
  > block in front can be replaced and the clicked block holds the fan up; null when the click places the floor fan
  > (or nothing).
- **L65-L69** [Javadoc] → `public boolean canPlaceBlockOnSide(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack)`
  > The client asks this before it sends a click to the server (as it does for slabs, which {@code ItemSlab} answers
  > the same way): it would ask for the floor fan, so a fan on a wall with nothing solid under it (most walls under
  > water) is refused on the client and never placed in a real game.

### `AIBreatheAir`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIBreatheAir.java`

- **L64-L64** [Javadoc] → `private boolean canBreatheAt(BlockPos pos)`
  > No liquid there, waterlogged blocks included (except a bubble column of this mod), and nothing solid.

### `AIDolphinJump`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIDolphinJump.java`

- **L102-L102** [Javadoc] → `private static float rotlerp(float from, float to, float step)`
  > 1.14.4's {@code JumpGoal.updateRotation}.

### `AIFindWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIFindWater.java`

- **L9-L9** [Javadoc] → `final class AIFindWater extends EntityAIBase`
  > 1.14.4's {@code FindWaterGoal}: on the ground out of water, head for any water within 2 blocks.

### `AIFollowBoat`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIFollowBoat.java`

- **L105-L105** [Javadoc] → `EntityLivingBase driver()`
  > For the self-test: who the dolphin follows, or null.

### `AIPlayWithItems`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIPlayWithItems.java`

- **L16-L16** [Javadoc] → `static final Predicate<EntityItem> IN_WATER`
  > 1.14.4's {@code ITEM_SELECTOR}: can be picked up, alive, in water.
- **L24-L24** [Javadoc] → `static final int TOSS_PICKUP_DELAY`
  > 1.14.4's pickup delay on a tossed item.
- **L78-L78** [Javadoc] → `private void toss(ItemStack stack)`
  > Tosses a stack forward along the dolphin's look, as 1.14.4's {@code func_220810_a}.

### `AIRandomSwim`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AIRandomSwim.java`

- **L11-L11** [Javadoc] → `final class AIRandomSwim extends EntityAIWander`
  > 1.14.4's {@code RandomSwimmingGoal}: wander to a random spot within 10 (7 up or down) that is water.

### `AISwimToTreasure`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AISwimToTreasure.java`

- **L13-L13** [Javadoc] → `static final int RADIUS_CHUNKS`
  > 1.14.4's search radius, in chunks.
- **L16-L16** [Javadoc] → `static final String[] TARGETS`
  > Current Java's {@code dolphin_located} structure tag.
- **L72-L75** [Javadoc] → `private Vec3d towardsWithin(int xz, int y, Vec3d target, double angle)`
  > 1.14.4's {@code findRandomTargetTowardsScaled}: a random spot up to {@code xz} away (and {@code y} up or
  > down) within {@code angle} of the direction to the target, that the dolphin could be in.

### `AISwimWithPlayer`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/AISwimWithPlayer.java`

- **L11-L11** [Javadoc] → `static final int GRACE_TICKS`
  > 1.14.4's: 100 ticks of Dolphin's Grace.
- **L27-L30** [Javadoc] → `static boolean isSwimming(EntityPlayer player)`
  > 1.13's swimming is sprinting in water. When this mod gains a swimming pose of its own, this is the
  > one place to ask it instead.
- **L60-L60** [Javadoc] → `static double visibility(EntityPlayer player)`
  > 1.14.4's {@code getVisibilityMultiplier} for a player: sneaking 0.8; invisible 0.7 x armor cover (at least 0.1).

### `DolphinContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinContent.java`

- **L32-L32** [Javadoc] → `public static final int DOLPHIN_ID`
  > This stream's entity ids are 15-19; the dolphin is the first.
- **L35-L35** [Javadoc] → `public static final int EGG_PRIMARY`
  > 1.14.4's spawn egg colors.
- **L39-L39** [Javadoc] → `public static final int GROUP_MIN`
  > 1.14.4's spawn group size.
- **L61-L61** [Javadoc] → `private static final List<Biome> SPAWN_BIOMES`
  > Biomes the dolphin was added to, for the self-test.
- **L71-L71** [Javadoc] → `public static Potion dolphinsGrace()`
  > @return Dolphin's Grace, or null when this stream is off
- **L121-L124** [Javadoc] → `public static void postInit()`
  > Adds natural spawning to every ocean biome registered by now that is not snowy. Called from the mod's
  > postInit, after every mod has registered its biomes and their dictionary types.
- **L139-L139** [Javadoc] → `public static final int WATER_CREATURE_CAP`
  > Current Java's water creature cap: 5 per player.
- **L142-L142** [Javadoc] → `private static final double CAP_RANGE`
  > How far round a player its cap counts, in blocks: current Java's spawning range.
- **L145-L158** [Javadoc] → `public static void checkSpawn(net.minecraftforge.event.entity.living.LivingSpawnEvent.CheckSpawn event)`
  > Holds natural dolphin spawns to current Java's mob cap, checked for every spawn.
  >
  > <h2>Why dolphins swarmed</h2>
  > 1.12.2's spawner checks a category's cap once per tick. If the count is under it, every chunk
  > around every player then gets its spawn attempts in the same tick, each spawning up to four. In
  > open ocean that is one or two water mobs. In any water a tick's attempts can reach, it was dozens
  > of dolphins at once, and those near the player never despawn. Current Java checks the cap per
  > spawn, and counts it per player (the local mob cap), so a lake holds a pod or two and no more.
  >
  > <p>So a natural dolphin spawn is refused unless some player within range of it has fewer than 5
  > water creatures (squid included, as in current Java) within range of them. Spawners, eggs and
  > commands are not natural spawns and are left alone.
- **L169-L169** [Javadoc] → `public static boolean underLocalCap(net.minecraft.world.World world, double x, double z)`
  > @return true if a player in range of this spot has room under the water creature cap
- **L187-L192** [块注释] → `private static net.minecraft.world.World countedWorld`
  > Each player's count, kept for the rest of the tick. The count is a 256-block-wide entity search (17 by 17
  > chunks, every section), and the spawner asks it for every dolphin spawn attempt. Within a tick's spawning
  > the entities only change by joining the world, so any living entity joining clears the counts and the next
  > check counts again: the answers are the ones a fresh count would give.
- **L220-L220** [Javadoc] → `public static void worldUnloaded(net.minecraftforge.event.world.WorldEvent.Unload event)`
  > Lets go of the counted world when it unloads.
- **L229-L229** [Javadoc] → `public static int waterCreaturesAround(net.minecraft.world.World world, double x, double z)`
  > @return how many water creatures count against the cap round this spot, stopping at the cap

### `DolphinLookHelper`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinLookHelper.java`

- **L84-L84** [Javadoc] → `private static float rotateTowards(float from, float to, float maxDelta)`
  > 1.14.4's {@code LookController.clampedRotate}.

### `DolphinNodeProcessor`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinNodeProcessor.java`

- **L20-L20** [Javadoc] → `private static final float OUT_OF_WATER_COST`
  > 1.14.4 adds this to every node that has no water in it.
- **L65-L68** [Javadoc] → `static boolean isSwimmable(IBlockAccess world, BlockPos pos, IBlockState state)`
  > Water a mob can move through, 1.14.4's water fluid that allows movement: a water block, or a waterlogged
  > block whose material does not block movement (kelp, seagrass, living coral; not a conduit or a slab).
- **L73-L73** [Javadoc] → `static boolean isSwimmable(IBlockAccess world, BlockPos pos)`
  > {@link #isSwimmable(IBlockAccess, BlockPos, IBlockState)} for the block at a position.
- **L78-L78** [Javadoc] → `private static boolean isBreach(IBlockAccess world, BlockPos pos, IBlockState state)`
  > Air directly above water.
- **L105-L105** [Javadoc] → `private PathNodeType free(int x, int y, int z)`
  > 1.14.4's {@code isFree}: every block the mob would fill is water, or one is air just above water.

### `DolphinPathNavigator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinPathNavigator.java`

- **L39-L39** [Javadoc] → `BlockPos target()`
  > @return where the last move asked to go (1.14.4's {@code getTargetPos}), or null
- **L70-L70** [Javadoc] → `protected void pathFollow()`
  > 1.14.4's: reaching a point is judged by the mob's width, more loosely the faster it goes.
- **L102-L102** [Javadoc] → `public boolean canEntityStandOnPos(BlockPos pos)`
  > 1.14.4's: anything that is not a full opaque cube can be swum to.

### `DolphinsGrace`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/DolphinsGrace.java`

- **L18-L18** [Javadoc] → `public static final float SLOWDOWN`
  > 1.14.4's slowdown in water with Dolphin's Grace.
- **L52-L52** [Javadoc] → `public static float vanillaSlowdown(EntityLivingBase entity)`
  > @return the horizontal slowdown 1.12.2's travel applied in water: the entity's own, then Depth Strider

### `EntityDolphin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/EntityDolphin.java`

- **L56-L56** [Javadoc] → `public static final int LOW_AIR`
  > Below this much air the dolphin stops what it does and swims up.
- **L58-L58** [Javadoc] → `public static final byte EVENT_HAPPY`
  > 1.14.4's entity event for the happy particles of a dolphin that knows the way.
- **L61-L61** [Javadoc] → `public static final DamageSource DRYOUT`
  > 1.14.4's {@code DamageSource.DRYOUT}: the death message is vanilla's {@code death.attack.dryout}.
- **L64-L64** [Javadoc] → `public static final float WARM_SPAWN_CHANCE`
  > Lukewarm and warm oceans: 1.13's weight there is a fifth of the normal ocean's, against squid.
- **L207-L210** [Javadoc] → `public void onEntityUpdate()`
  > 1.12.2's living tick resets air to 300 whenever the eyes are out of water; a dolphin's supply is
  > 4800, refilled at once (1.14.4's {@code determineNextAir}). A bubble column of this mod counts as air.
- **L276-L276** [Javadoc] → `boolean closeToTarget(@Nullable BlockPos target)`
  > @return true when the navigator's target is within 12 blocks (1.14.4's {@code closeToTarget})
- **L284-L284** [Javadoc] → `protected void updateEquipmentIfNeeded(EntityItem item)`
  > Only what goes in the main hand, and only into an empty one (1.14.4's {@code canPickUpItem}).
- **L297-L297** [Javadoc] → `public static boolean isFood(ItemStack stack)`
  > Raw cod, raw salmon, tropical fish and pufferfish: 1.12.2's raw fish in all four kinds.
- **L339-L339** [Javadoc] → `public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount)`
  > Counts against the water creature cap, as 1.12.2's squid does, and nothing else.
- **L354-L358** [Javadoc] → `public static boolean canSpawnAt(World world, BlockPos pos, OceanKind kind, Random random)`
  > Current Java's surface water animal rule and 1.13's oceans: from 13 below sea level up to it, in
  > water with water above and below; not in cold or frozen oceans; in lukewarm and warm ones one try
  > in {@code 1 / WARM_SPAWN_CHANCE} (their dolphin weight is a fifth of the ocean's against squid).
- **L378-L378** [Javadoc] → `public boolean isNotColliding()`
  > Spawning in water: only other entities may be in the way (as 1.12.2's water mobs).
- **L384-L384** [Javadoc] → `public boolean canDespawn()`
  > Despawns as any water mob, but never while on a lead (current Java). Public for the self-test.
- **L395-L398** [Javadoc] → `public int getMaxSpawnedInChunk()`
  > 1.13's dolphin group is 1-2. 1.12.2's spawner ignores a spawn entry's group size and spawns up to
  > this many per chunk per round instead, 4 by default.
- **L409-L409** [Javadoc] → `public int getExperiencePoints(EntityPlayer player)`
  > 1-3 experience. Public for the self-test.
- **L434-L434** [Javadoc] → `public SoundEvent getAmbientSound()`
  > Public for the self-test.

### `PotionDolphinsGrace`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/PotionDolphinsGrace.java`

- **L22-L22** [Javadoc] → `public boolean hasStatusIcon()`
  > No index into vanilla's icon sheet: the icon is drawn from its own texture below.

### `DolphinClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/client/DolphinClient.java`

- **L35-L35** [Javadoc] → `public static void trail(EntityDolphin dolphin)`
  > 1.14.4's two lines of dolphin particles behind a swimming dolphin.
- **L50-L50** [Javadoc] → `public static void drawEffectIcon(int x, int y, float alpha)`
  > Draws 1.13's Dolphin's Grace icon, 18x18, at a screen position.

### `ModelDolphin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/client/ModelDolphin.java`

- **L8-L8** [Javadoc] → `final class ModelDolphin extends ModelBase`
  > 1.14.4's dolphin model, box for box: body, head with snout, back fin, two flippers, tail and tail fin.
- **L69-L69** [Javadoc] → `public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity)`
  > The whole body turns with the head; while moving, the body bobs and the tail beats.

### `ParticleDolphin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/client/ParticleDolphin.java`

- **L6-L6** [Javadoc] → `final class ParticleDolphin extends ParticleSuspendedTown`
  > 1.14.4's dolphin particle: a suspended-town speck colored (0.3, 0.5, 1.0), partly see-through, half as long-lived.

### `RenderDolphin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/dolphin/client/RenderDolphin.java`

- **L20-L20** [Javadoc] → `final class RenderDolphin extends RenderLiving<EntityDolphin>`
  > 1.14.4's dolphin renderer: its model, 0.7 shadow, and the item it carries in its mouth.
- **L35-L35** [Javadoc] → `private static final class CarriedItem implements LayerRenderer<EntityDolphin>`
  > 1.14.4's {@code DolphinCarriedItemLayer}: the held item, at the snout, shifted by the dolphin's pitch.

### `EntityAbstractFish`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityAbstractFish.java`

- **L40-L40** [Javadoc] → `boolean naturalSpawn`
  > Set by {@link FishSpawning} when the natural spawner is about to spawn this fish; read once.
- **L104-L104** [Javadoc] → `public void onEntityUpdate()`
  > Out of water a fish loses air for 16 seconds, then 1 health a second (2 damage).
- **L120-L120** [Javadoc] → `public void onLivingUpdate()`
  > Flops: a fish on land, on the ground, jumps 0.4 up and a little sideways and plays its flop sound.
- **L134-L134** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > 1.13's swimming: a slow push along the heading, 0.9 drag, and a slight sink when not chasing.
- **L153-L153** [Javadoc] → `public boolean getCanSpawnHere()`
  > Current Java: from 13 below sea level to sea level, water below and above.
- **L159-L163** [Javadoc] → `static boolean canSpawnAt(World world, BlockPos pos)`
  > Current Java's water animal spawn rule ({@code WaterAnimal.checkSurfaceWaterAnimalSpawnRules}): between 13
  > below sea level and sea level, in water with water above and below. Also asked before a natural spawn builds the
  > fish (RetroFutureCore's {@code SpawnPrechecks}).
- **L177-L177** [Javadoc] → `public int getMaxSpawnedInChunk()`
  > The natural spawner spawns one fish per round; that fish brings its group ({@link FishSpawning}).
- **L183-L183** [Javadoc] → `public abstract int minGroup()`
  > @return the smallest group a natural spawn brings (current Java's spawn entries)
- **L186-L186** [Javadoc] → `public abstract int maxGroup()`
  > @return the largest group a natural spawn brings
- **L189-L189** [Javadoc] → `public boolean spawnsAlone()`
  > @return true if this fish, spawned first, brings no group (1.13's {@code isMaxGroupSizeReached})
- **L194-L197** [Javadoc] → `public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount)`
  > Counts as a water ambient mob for the spawn cap, except when it never despawns (from a bucket or
  > named), as current Java leaves persistent mobs out of the count.
- **L206-L209** [Javadoc] → `public final IEntityLivingData onInitialSpawn(DifficultyInstance difficulty, @Nullable IEntityLivingData data)`
  > Final so a natural spawn's group is made only once this fish is fully set up (a tropical fish's
  > look is part of the group data); kinds override {@link #prepareSpawn} instead.
- **L221-L221** [Javadoc] → `protected IEntityLivingData prepareSpawn(DifficultyInstance difficulty, @Nullable IEntityLivingData data)`
  > What {@code onInitialSpawn} does for this kind.
- **L232-L232** [Javadoc] → `protected void despawnEntity()`
  > Current Java's water ambient distances: at once beyond 64 blocks, at random beyond 32.
- **L272-L272** [Javadoc] → `protected abstract ItemStack bucket()`
  > @return this kind's bucket, empty of data
- **L275-L275** [Javadoc] → `protected boolean processInteract(EntityPlayer player, EnumHand hand)`
  > A water bucket on a living fish scoops it up into its bucket, which keeps its name, health and look.
- **L316-L316** [Javadoc] → `protected void writeBucketData(ItemStack bucket)`
  > Current Java's bucket data: the name, health and the few flags a command can set.
- **L344-L344** [Javadoc] → `protected void readBucketData(NBTTagCompound tag)`
  > Reads what {@link #writeBucketData} wrote; the fish is not yet in the world.
- **L366-L369** [Javadoc] → `void releasedFrom(ItemStack bucket)`
  > Sets up a fish just let out of a bucket: as a new spawn, then whatever the bucket kept.
  > Called before the fish is added to the world.
- **L405-L405** [Javadoc] → `protected boolean canRandomSwim()`
  > True when the random swim may run; a schooling fish that has a leader follows it instead.

### `EntityAbstractGroupFish`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityAbstractGroupFish.java`

- **L29-L29** [Javadoc] → `public int getMaxSchoolSize()`
  > @return how many fish a school of this kind can hold, the leader included (1.13: 8)
- **L48-L48** [Javadoc] → `public EntityAbstractGroupFish follow(EntityAbstractGroupFish newLeader)`
  > Joins a leader's school.
- **L78-L82** [Javadoc] → `public void moveToLeader()`
  > 1.13's {@code pathToLeader}: a path to the leader with reach range 1, so it ends at the first block
  > within 1 (Manhattan) of the leader's block, and a follower already that close stays put. 1.12.2's
  > {@code tryMoveToEntityLiving} paths into the leader's own block, which piled whole schools into one spot.
- **L111-L111** [Javadoc] → `void gather(List<EntityAbstractGroupFish> candidates)`
  > Makes followers of the leaderless fish in this list, up to the school size.
- **L125-L125** [Javadoc] → `public void onUpdate()`
  > A leader that finds itself alone (1 in 200 ticks) is a leader no more.
- **L149-L149** [Javadoc] → `public static class GroupData implements IEntityLivingData`
  > Spawn data shared by a group: its leader.

### `EntityCod`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityCod.java`

- **L11-L11** [Javadoc] → `public class EntityCod extends EntityAbstractGroupFish`
  > Cod: schools of up to 8; drops raw cod (vanilla's raw fish, metadata 0), cooked when burning.

### `EntityPufferfish`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityPufferfish.java`

- **L36-L36** [Javadoc] → `private static final Set<ResourceLocation> NOT_SCARY`
  > Registry names of mobs a pufferfish does not fear, beyond any {@code EntityWaterMob}, guardian or fish.
- **L71-L71** [Javadoc] → `public static float puffScale(int state)`
  > @return 1.13's scale of the 0.7-block body for a stage
- **L118-L118** [Javadoc] → `public void onLivingUpdate()`
  > Stings every feared mob touching it while puffed.
- **L153-L153** [Javadoc] → `public static boolean isScary(@Nullable EntityLivingBase entity)`
  > @return true if a pufferfish puffs up at this entity
- **L222-L225** [Javadoc] → `static final class PuffTask extends EntityAIBase`
  > 1.13's {@code PuffGoal}: runs while anything feared is within 2 blocks. Claims no movement bits, so
  > it is asked at every check whatever else the fish is doing.

### `EntitySalmon`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntitySalmon.java`

- **L11-L11** [Javadoc] → `public class EntitySalmon extends EntityAbstractGroupFish`
  > Salmon: schools of up to 5; drops raw salmon (raw fish metadata 1), cooked when burning.

### `EntityTropicalFish`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/EntityTropicalFish.java`

- **L21-L21** [Javadoc] → `private boolean school`
  > False for a fish of a random look: it spawns alone (not saved, as in 1.13).
- **L133-L133** [Javadoc] → `static final class TropicalFishData extends GroupData`
  > A predefined school's look, shared by the whole group.

### `FishContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishContent.java`

- **L74-L74** [Javadoc] → `private static EnumCreatureType waterAmbientType`
  > The type itself, made while the mod is constructed; {@link #waterAmbient} is it once the fish register.
- **L85-L90** [Javadoc] → `public static EnumCreatureType waterAmbient()`
  > Current Java's water ambient category, which 1.12.2 lacks: its own cap of 20 (water creatures, the
  > squid's, have 5), peaceful, spawned every tick like monsters and water creatures.
  >
  > @return the creature type, or null when the stream is off
- **L96-L103** [Javadoc] → `public static void createWaterAmbient()`
  > Adds the water ambient creature type. Called from the mod's constructor, before any mod's pre-init:
  > {@code Biome.getSpawnableList} switches on the creature type through a table the JVM sizes on its first
  > call, and a type added after that call is past the table's end ("Index 4 out of bounds" in
  > {@code Biome.func_76747_a} once a world ticks). Mods that add spawns in pre-init (Quark, Bewitchment) make
  > that first call long before entities register, so the type has to exist by then. The config is not read
  > yet, so the type is added even with fish switched off; it then has nothing to spawn.

### `FishSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishSpawning.java`

- **L43-L43** [Javadoc] → `public static boolean spawns()`
  > @return true if natural spawning is on (stream on and {@code fish.spawn})
- **L48-L51** [Javadoc] → `public static void potentialSpawns(WorldEvent.PotentialSpawns event)`
  > Adds current Java's fish to the water ambient list at a position. The same entry objects every
  > time: the spawner checks a picked entry is still in the list by identity.
- **L70-L70** [Javadoc] → `static void add(List<Biome.SpawnListEntry> list, Biome biome, OceanKind kind)`
  > Fills a spawn list for a biome of this ocean kind.
- **L75-L75** [Javadoc] → `static void add(List<Biome.SpawnListEntry> list, OceanKind kind, boolean deep, boolean river)`
  > Fills a spawn list for an ocean of this kind, deep or not, or a river.
- **L105-L105** [Javadoc] → `private static boolean isDeep(Biome biome)`
  > Deep oceans sit at -1.8 (vanilla's), ordinary ones at -1.0.
- **L110-L114** [Javadoc] → `static boolean refusesBeforeBuilt(World world, BlockPos pos)`
  > What the spawner asks before it builds a fish (RetroFutureCore's {@code SpawnPrechecks}, as current Java orders
  > it): refused with no player within 64 blocks ({@link #checkSpawn}'s rule) or where the fish's own spawn rule
  > says no ({@link EntityAbstractFish#getCanSpawnHere}). Those spawns were refused after the fish was built.
- **L123-L127** [Javadoc] → `public static void checkSpawn(LivingSpawnEvent.CheckSpawn event)`
  > The natural spawner is about to spawn a fish. As in current Java, not beyond its despawn distance
  > (64 blocks from every player: 1.12.2 spawns up to 128 out, where a fish would vanish at once);
  > otherwise it will bring its group once set up.
- **L140-L144** [Javadoc] → `static void spawnGroup(EntityAbstractFish first, DifficultyInstance difficulty, @Nullable IEntityLivingData data)`
  > Spawns the rest of a naturally spawned fish's group, called from its {@code onInitialSpawn} before
  > it joins the world. Members never overlap the first fish (which still has to pass its own
  > collision check).

### `FishTriggers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/FishTriggers.java`

- **L33-L33** [Javadoc] → `static void register()`
  > Registers both triggers with the advancement system; before any server loads advancements.
- **L42-L42** [Javadoc] → `public static final class ItemTrigger implements ICriterionTrigger<ItemTrigger.Instance>`
  > A trigger that fires with an item and passes when the criterion's item predicate matches it.
- **L105-L105** [Javadoc] → `public static final class Instance extends AbstractCriterionInstance`
  > One criterion: an item predicate.

### `ItemFishBucket`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/ItemFishBucket.java`

- **L79-L88** [Javadoc] → `public boolean empty(@Nullable EntityPlayer player, World world, BlockPos pos, ItemStack stack)`
  > Places water at a position, as a water bucket would, and lets the fish out there.
  >
  > <p>A block that can hold water (a waterloggable one: kelp, coral, a slab) is filled if it is dry, as a
  > water bucket fills it; one that already holds water, such as kelp, just takes the fish. Without Fluidlogged
  > API the same goes for the blocks that are the water in their space (kelp, coral, the conduit).
  > In the Nether the water boils away and the fish is left to flop, as in 1.13.
  >
  > @return false if water cannot go there; then nothing happened
- **L135-L135** [Javadoc] → `public EntityAbstractFish release(World world, BlockPos pos, ItemStack stack, @Nullable EntityPlayer player)`
  > @return the fish let out, already in the world, or null
- **L147-L147** [Javadoc] → `public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag)`
  > 1.13's tooltip: a predefined fish's name, or its type and colors.
- **L173-L173** [Javadoc] → `static final class Dispense extends BehaviorDefaultDispenseItem`
  > Dispensers empty a fish bucket in front of them, or drop it if water cannot go there.

### `SwitchTables`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/SwitchTables.java`

- **L14-L18** [Javadoc] → `static void grow(Class<? extends Enum<?>> type, String holder)`
  > Lengthens every switch table in {@code holder} that is shorter than {@code type} has values.
  >
  > @param holder the synthetic class's name ({@code "net.minecraft.world.biome.Biome$1"})

### `TropicalFishVariant`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/TropicalFishVariant.java`

- **L7-L7** [Javadoc] → `public static final String[] TYPES`
  > The 12 types, index {@code pattern + 6 * shape}; their names are 1.13's translation key ends.
- **L11-L11** [Javadoc] → `public static final String[] COLORS`
  > Dye colors by metadata, under their 1.13 names (1.12.2 calls light gray "silver").
- **L20-L23** [Javadoc] → `public static final int[] PREDEFINED`
  > The 22 predefined fish, in 1.13's order (their names are {@code ...predefined.<index>}): type, body
  > color, pattern color.
- **L43-L43** [Javadoc] → `public static int shape(int variant)`
  > @return 0 (the small, "A" body) or 1 (the tall, "B" body)
- **L48-L48** [Javadoc] → `public static int pattern(int variant)`
  > @return 0-5
- **L53-L53** [Javadoc] → `public static int bodyColor(int variant)`
  > @return dye metadata 0-15
- **L58-L58** [Javadoc] → `public static int patternColor(int variant)`
  > @return dye metadata 0-15
- **L68-L68** [Javadoc] → `public static int predefinedIndex(int variant)`
  > @return the index into {@link #PREDEFINED}, or -1 for a fish of no common kind

### `FishRenderers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/FishRenderers.java`

- **L49-L49** [Javadoc] → `public static final class Cod extends RenderLiving<EntityCod>`
  > 1.14.4's {@code CodRenderer}.
- **L73-L73** [Javadoc] → `public static final class Salmon extends RenderLiving<EntitySalmon>`
  > 1.14.4's {@code SalmonRenderer}.
- **L104-L104** [Javadoc] → `public static final class Pufferfish extends RenderLiving<EntityPufferfish>`
  > 1.14.4's {@code PufferfishRenderer}: a model and shadow per puff stage, and a slow bob.
- **L135-L135** [Javadoc] → `public static final class TropicalFish extends RenderLiving<EntityTropicalFish>`
  > 1.14.4's {@code TropicalFishRenderer}: body by shape, tinted with the body color; pattern layer on top.
- **L157-L157** [Javadoc] → `protected void renderModel(EntityTropicalFish entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale)`
  > The body color goes on right before the body is drawn; the base class resets color afterwards.
- **L177-L177** [Javadoc] → `public static final class Pattern implements LayerRenderer<EntityTropicalFish>`
  > 1.14.4's {@code TropicalFishPatternLayer}: the pattern texture on a slightly larger body, in the pattern color.

### `ModelCod`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/ModelCod.java`

- **L10-L10** [Javadoc] → `public class ModelCod extends ModelBase`
  > 1.14.4's {@code CodModel}.

### `ModelPufferfishBig`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/ModelPufferfishBig.java`

- **L10-L10** [Javadoc] → `public class ModelPufferfishBig extends ModelBase`
  > 1.14.4's {@code PufferFishBigModel}: fully puffed.

### `ModelPufferfishMedium`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/ModelPufferfishMedium.java`

- **L10-L10** [Javadoc] → `public class ModelPufferfishMedium extends ModelBase`
  > 1.14.4's {@code PufferFishMediumModel}: half puffed.

### `ModelPufferfishSmall`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/ModelPufferfishSmall.java`

- **L10-L10** [Javadoc] → `public class ModelPufferfishSmall extends ModelBase`
  > 1.14.4's {@code PufferFishSmallModel}: the deflated pufferfish.

### `ModelSalmon`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/ModelSalmon.java`

- **L10-L10** [Javadoc] → `public class ModelSalmon extends ModelBase`
  > 1.14.4's {@code SalmonModel}.

### `ModelTropicalFishA`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/ModelTropicalFishA.java`

- **L10-L10** [Javadoc] → `public class ModelTropicalFishA extends ModelBase`
  > 1.14.4's {@code TropicalFishAModel}: the small body (shape 0). {@code grow} inflates it for the pattern layer.

### `ModelTropicalFishB`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/fish/client/ModelTropicalFishB.java`

- **L10-L10** [Javadoc] → `public class ModelTropicalFishB extends ModelBase`
  > 1.14.4's {@code TropicalFishBModel}: the tall body (shape 1). {@code grow} inflates it for the pattern layer.

### `BlockKelp`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/BlockKelp.java`

- **L35-L35** [Javadoc] → `static final double GROW_CHANCE`
  > 1.13's growth chance per random tick.
- **L38-L38** [Javadoc] → `static final double AGE_STEP_CHANCE`
  > Chance that a new top is one age older: 15 of 1.13's 25 steps fit in 16 ages.
- **L43-L43** [Javadoc] → `public final boolean top`
  > True for the top ({@code kelp}), false for {@code kelp_plant}.
- **L46-L46** [Javadoc] → `BlockKelp other`
  > The other half of the pair; set by {@link KelpContent} after both are made.
- **L92-L92** [Javadoc] → `public IBlockState randomTop(Random random)`
  > @return a top with 1.13's random starting age (0-24), in this block's steps
- **L101-L101** [Javadoc] → `public boolean hasSupport(IBlockAccess world, BlockPos pos)`
  > @return true if a kelp piece at this position has something to stand on
- **L149-L149** [Javadoc] → `private void settle(World world, BlockPos pos)`
  > Makes this piece a top or a plant according to what is above it.
- **L185-L185** [Javadoc] → `private void growFrom(World world, BlockPos pos, IBlockState state, Random random)`
  > Puts a new top above this top.
- **L192-L195** [Javadoc] → `static boolean isVanillaWaterSource(IBlockAccess world, BlockPos pos)`
  > @return true for a plain water source block: still or flowing water at level 0, with nothing in it - the
  > only thing kelp grows into, as 1.14.4's {@code == Blocks.WATER}
- **L200-L200** [Javadoc] → `BlockPos findTop(World world, BlockPos pos)`
  > @return the top of the kelp column this piece belongs to
- **L219-L219** [Javadoc] → `public void grow(World world, Random rand, BlockPos pos, IBlockState state)`
  > Today's bone meal: one more block on top, whatever the age.
- **L229-L229** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > Shears on the top: fully grown from now on, as today's game does.

### `BlockSeagrass`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/BlockSeagrass.java`

- **L47-L47** [Javadoc] → `public final boolean tall`
  > True for {@code tall_seagrass}.
- **L50-L50** [Javadoc] → `BlockSeagrass shortForm`
  > The short seagrass, for the tall one's drops and bone meal; set by {@link KelpContent}.
- **L83-L83** [Javadoc] → `public boolean isReplaceable(IBlockAccess world, BlockPos pos)`
  > Like grass: placing a block here takes its place.
- **L93-L93** [Javadoc] → `static boolean solidGround(IBlockAccess world, BlockPos ground)`
  > @return true if the block below has a solid top and is not magma
- **L99-L99** [Javadoc] → `public boolean canStay(World world, BlockPos pos, IBlockState state)`
  > @return true if this state may stay where it is
- **L125-L125** [Javadoc] → `public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state, net.minecraft.entity.EntityLivingBase placer, ItemStack stack)`
  > Tall seagrass placed by hand or by a command gets its upper half too.
- **L165-L165** [Javadoc] → `boolean growTall(World world, BlockPos pos)`
  > Short seagrass to tall, if the water above is a still source. @return true if it grew

### `KelpContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/KelpContent.java`

- **L36-L36** [Javadoc] → `public static final int DRIED_KELP_BLOCK_BURN_TIME`
  > 1.14.4's dried kelp block burn time: 20 items, plus the tick that makes it exactly 20.
- **L133-L133** [Javadoc] → `public int getMaxItemUseDuration(ItemStack stack)`
  > 1.13: eaten in 16 ticks, twice as fast as other food.
- **L166-L170** [Javadoc] → `public static void onBucket(FillBucketEvent event)`
  > An empty bucket aimed at kelp or seagrass does nothing, as today's: they hold water but are not a bucket's
  > to take (1.14.4's kelp and seagrass are not {@code IBucketPickupHandler}s). Without this, Fluidlogged API
  > would drain them, and a block that needs water would go with it.

### `KelpGenerator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/KelpGenerator.java`

- **L24-L24** [Javadoc] → `private static final NoiseGeneratorPerlin INFO_NOISE`
  > 1.14.4's Biome.INFO_NOISE: one octave, seed 2345.
- **L92-L92** [Javadoc] → `public static BlockPos oceanFloor(World world, int x, int z)`
  > @return the first position above the highest block that blocks movement, under any water
- **L105-L105** [Javadoc] → `public static boolean kelpColumn(World world, BlockPos floor, Random random)`
  > 1.14.4's KelpFeature at one floor position. @return true if anything was placed
- **L138-L138** [Javadoc] → `public static boolean seagrassAt(World world, BlockPos floor, Random random, double tallChance)`
  > 1.14.4's SeaGrassFeature at one floor position.

### `UnderwaterBonemeal`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/kelp/UnderwaterBonemeal.java`

- **L27-L27** [Javadoc] → `private static final String[] CORALS`
  > 1.14.4's {@code underwater_bonemeals} tag: the coral plants and fans bone meal can make.
- **L62-L62** [Javadoc] → `private static EnumFacing face(EntityPlayer player, BlockPos pos)`
  > The face of {@code pos} a player is looking at; up when there is no player or no hit.
- **L76-L76** [Javadoc] → `static void grow(World world, BlockPos start, Random random)`
  > 1.14.4's 128 tries, each a short random walk from the water bone meal was used in.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/lookfeel/LookAndFeel.java`

- **L17-L17** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides.

### `AdvancementHover`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/AdvancementHover.java`

- **L46-L46** [Javadoc] → `public static ITextComponent hover(DisplayInfo display)`
  > @return the 1.13 hover text of an advancement with a display, or null
- **L63-L63** [Javadoc] → `private static boolean set(ITextComponent part, DisplayInfo display)`
  > Walks the parts themselves (a text component's iterator gives copies).

### `BannerMarkers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BannerMarkers.java`

- **L42-L42** [Javadoc] → `static final int REACH`
  > 1.14.4's {@code FilledMapItem.updateMapData} reach, in blocks, at any scale.
- **L48-L48** [Javadoc] → `public static final class Marker`
  > One banner on a map, as 1.14.4's {@code MapBanner}: its block, base color and custom name.
- **L61-L61** [Javadoc] → `public static Marker of(World world, BlockPos pos)`
  > @return the banner at a block, or null where there is none (1.14.4's {@code MapBanner.fromWorld})
- **L114-L114** [Javadoc] → `public static final class Data extends WorldSavedData`
  > Every map's markers, saved with the world's maps ({@code data/retrofutureupdateaquatic_banner_markers.dat}).
- **L163-L163** [Javadoc] → `public static List<Marker> markers(World world, String mapName)`
  > @return a map's markers, in the order they were added (none: empty)
- **L169-L174** [Javadoc] → `public static boolean toggle(World world, ItemStack map, BlockPos pos)`
  > 1.14.4's {@code MapData.tryAddBanner}: a banner within the map's area is added, or taken off when the same
  > banner (same color and name) is already on it.
  >
  > @return true if the map changed
- **L202-L205** [Javadoc] → `public static void removeStale(World world, MapData mapData, double x, double z)`
  > 1.14.4's {@code removeStaleBanners} for the columns a held map updates: the markers within its reach, in
  > loaded chunks, whose banner is gone or changed.
- **L237-L237** [Javadoc] → `public static void useMap(PlayerInteractEvent.RightClickBlock event)`
  > A filled map used on a banner (1.14.4's {@code FilledMapItem.onItemUse}); both sides answer success.

### `BeaconSounds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BeaconSounds.java`

- **L72-L72** [Javadoc] → `public static SoundEvent update(TileEntityBeacon beacon)`
  > One beacon at its 80-tick update. @return the start or stop sound played, or null

### `BedExplosion`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BedExplosion.java`

- **L40-L40** [Javadoc] → `public static DamageSource source()`
  > Today's {@code badRespawnPoint}: an explosion, scaled by difficulty, with the link in its message.
- **L65-L65** [Javadoc] → `public static void mark(World world, BlockPos pos)`
  > The next explosion at this bed, this tick, is the bed's.
- **L97-L97** [Javadoc] → `static void damage(World world, Vec3d at, float size, List<Entity> entities, java.util.Map<EntityPlayer, Vec3d> knockback)`
  > 1.12.2's {@code Explosion.doExplosionA} entity loop, with the bed's damage source.

### `BlockChanges`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BlockChanges.java`

- **L34-L34** [Javadoc] → `public static void init()`
  > Init, once every backport has said its version: infested blocks' 1.13 hardness.
- **L42-L42** [Javadoc] → `public static boolean infestedInstant()`
  > @return true when infested blocks get 1.13's hardness: the setting on and nothing from 1.17 on installed
- **L48-L48** [Javadoc] → `public static void preInit()`
  > Pre-init, before any chunk counts its randomly ticking blocks.
- **L77-L77** [Javadoc] → `public static final class Saplings`
  > On Forge's terrain bus, where the sapling event is posted.

### `BlockShape`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/BlockShape.java`

- **L32-L34** [Javadoc] → `public static List<double[]> edges(World world, BlockPos pos, IBlockState state, @Nullable Entity looker)`
  > @return the outline's edges as {x1, y1, z1, x2, y2, z2} each, block-relative, or null to keep 1.12.2's box
- **L202-L205** [Javadoc] → `private static boolean edge(boolean a, boolean b, boolean c, boolean d)`
  > The four cells around a grid line, as a, b (one row) and c, d (the next): an edge unless all four are the same or
  > they are two filled side by side (a flat face goes on through the line).

### `ChestPairing`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/ChestPairing.java`

- **L29-L29** [Javadoc] → `public static final String KEY`
  > The stored pairing, in the tile entity's Forge data.
- **L39-L39** [Javadoc] → `private static final EnumFacing[] LEGACY_ORDER`
  > 1.12.2's order of looking at neighbors for an unstored chest (its tile entity's: west, east, north, south).
- **L42-L42** [Javadoc] → `private static final ThreadLocal<Pending> PENDING`
  > The partner chosen when a chest is placed, from {@code getStateForPlacement} to {@code onBlockPlacedBy}.
- **L65-L65** [Javadoc] → `public static boolean handles(Block block)`
  > Vanilla's chest or trapped chest, with the setting on.
- **L70-L70** [Javadoc] → `public static boolean handles(TileEntityChest chest)`
  > A vanilla chest tile entity in a world, on a vanilla chest block, with the setting on.
- **L88-L88** [Javadoc] → `public static Byte stored(TileEntityChest chest)`
  > @return the stored pairing: null unknown, {@link #SINGLE}, or a facing index
- **L102-L105** [Javadoc] → `public static EnumFacing partner(IBlockAccess world, BlockPos pos)`
  > @return the direction from the chest at {@code pos} to the other half of its double chest, or null when it is
  > single (or not a handled chest)
- **L154-L154** [Javadoc] → `private static void join(World world, BlockPos pos, @Nullable EnumFacing partner)`
  > Sets both halves' pairing (or one chest single) and tells clients, comparators and caches.
- **L192-L192** [Javadoc] → `public static IBlockState placement(BlockChest block, World world, BlockPos pos, EnumFacing clicked, EntityLivingBase placer)`
  > {@code getStateForPlacement}: 1.13's facing and partner (the partner kept for {@link #placed}).
- **L215-L215** [Javadoc] → `private static EnumFacing attachable(World world, BlockPos pos, EnumFacing side, Block block)`
  > 1.13's {@code getDirectionToAttach}: the facing of a single chest of this kind on that side, else null.
- **L226-L226** [Javadoc] → `public static void placed(BlockChest block, World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack)`
  > {@code onBlockPlacedBy}: stores the pairing chosen at placement, and names the chest as 1.12.2 does.
- **L256-L256** [Javadoc] → `public static boolean canPlace(World world, BlockPos pos)`
  > {@code canPlaceBlockAt}: anywhere the block can go (1.12.2 refused beside a double chest or two chests).
- **L261-L264** [Javadoc] → `public static void broken(BlockChest block, World world, BlockPos pos)`
  > Run first in {@code breakBlock}: the other half becomes single. The chunk already holds the new block here, so
  > the pairing is read from the tile entity, which is still there.
- **L282-L282** [Javadoc] → `public static AxisAlignedBB box(IBlockAccess world, BlockPos pos)`
  > {@code getBoundingBox}: the box reaches toward the other half only.
- **L300-L300** [Javadoc] → `public static ILockableContainer container(BlockChest block, World world, BlockPos pos, boolean allowBlocking)`
  > {@code getContainer}: this chest's inventory, joined to its other half's only (1.12.2's order of halves).
- **L327-L327** [Javadoc] → `private static boolean blocked(World world, BlockPos pos)`
  > 1.12.2's private {@code isBlocked}: a block above that stops the lid, or a cat sitting on it.
- **L343-L347** [Javadoc] → `public static TileEntityChest adjacent(TileEntityChest chest, EnumFacing side)`
  > {@code TileEntityChest.getAdjacentChest(side)}: the other half if it is on that side, else null. This is what fills
  > the {@code adjacentChestXNeg/XPos/ZNeg/ZPos} fields every reader uses (the renderer, the lid, other mods). Tells
  > the other half, as 1.12.2's {@code setNeighbor} does, to look again if it saw something else there.
- **L383-L383** [Javadoc] → `public static SPacketUpdateTileEntity updatePacket(TileEntityChest chest)`
  > Added {@code TileEntityChest.getUpdatePacket}: the update tag (with the pairing) for clients, when handled.
- **L389-L389** [Javadoc] → `public static void dataPacket(TileEntityChest chest, SPacketUpdateTileEntity packet)`
  > Added {@code TileEntityChest.onDataPacket}: takes the pairing from the server's update and looks again.
- **L410-L410** [Javadoc] → `public static VanillaDoubleChestItemHandler itemHandler(TileEntityChest chest)`
  > Forge's {@code VanillaDoubleChestItemHandler.get}: the item handler of the double chest by the stored pairing.

### `Commands113`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/Commands113.java`

- **L39-L39** [Javadoc] → `public static final class Time extends CommandTime`
  > 1.12.2's {@code /time}, with 1.13's two extra names.
- **L62-L62** [Javadoc] → `public static final class Give extends CommandGive`
  > 1.12.2's {@code /give <player> <item> [amount] [data] [dataTag]}, giving any amount as 1.13 does.
- **L98-L98** [Javadoc] → `public boolean isUsernameIndex(String[] args, int index)`
  > None: 26.3's {@code EntityArgument.players()} gives to every match in one run (one message).
- **L104-L104** [Javadoc] → `public static int giveTo(EntityPlayer player, Item item, int count, int meta, @Nullable NBTTagCompound tag)`
  > 1.13's {@code giveItem} for one player: stacks of at most the item's size. @return the items that went in
- **L138-L138** [Javadoc] → `public static int checkCount(ItemStack shown, int count) throws CommandException`
  > 26.3's {@code GiveCommand} limit: "Can't give more than %s of %s". @return the count
- **L146-L146** [Javadoc] → `public static int limit(Item item)`
  > Current Java's limit: 100 stacks.

### `EntityFloorItemFrame`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/EntityFloorItemFrame.java`

- **L76-L79** [Javadoc] → `public float getEyeHeight()`
  > 1.14.4's item frame: eye height 0, so its light is read in its own block. 1.12.2's default (0.425 up) reads it
  > inside the block above a frame hanging under a ceiling, which draws it black.

### `FurnaceXp`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/FurnaceXp.java`

- **L23-L23** [Javadoc] → `static final String KEY`
  > In the furnace's Forge data ({@code TileEntity.getTileData}).
- **L33-L36** [Javadoc] → `public static void smelted(ItemStack input, int amount, TileEntityFurnace furnace)`
  > Replaces {@code itemstack.shrink(1)} at the end of {@code TileEntityFurnace.smeltItem}: the input is still whole,
  > so its result is the one just smelted.
- **L47-L47** [Javadoc] → `public static void add(TileEntity furnace, ItemStack result, int count)`
  > Adds {@code count} smelts that made {@code result}.
- **L69-L69** [Javadoc] → `public static int stored(TileEntity furnace)`
  > The experience points stored, rounded as they will be given ({@code random} decides fractions).
- **L84-L84** [Javadoc] → `static int take(TileEntity furnace)`
  > Takes the stored experience out: the points to give.
- **L92-L92** [Javadoc] → `static int round(int count, float xp)`
  > 1.14.4's {@code func_214003_a} rounding.
- **L108-L112** [Javadoc] → `public static float slotExperience(FurnaceRecipes recipes, ItemStack stack, Slot slot, EntityPlayer player)`
  > Replaces {@code FurnaceRecipes.getSmeltingExperience(stack)} in {@code SlotFurnaceOutput.onCrafting(ItemStack)}.
  > For vanilla's furnace, gives the stored experience to the player and answers 0, so 1.12.2's own per-item orbs
  > are not spawned; otherwise 1.12.2's answer.
- **L124-L124** [Javadoc] → `public static void broken(World world, BlockPos pos)`
  > After {@code BlockFurnace.breakBlock} drops the furnace's items (not when it only lights or goes out).

### `MechanicsContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/MechanicsContent.java`

- **L41-L41** [Javadoc] → `public static final int ITEM_FRAME_ID`
  > This stream's entity ids (block 30-34).
- **L60-L67** [Javadoc] → `public static void placeFrame(PlayerInteractEvent.RightClickItem event)`
  > An item frame used on the top or bottom of a block. 1.12.2's item fails there (it takes only the four sides);
  > that click then goes on as a plain item use, after the clicked block had its chance to do something (a chest
  > opens, a lever flips, as with any item). This places a frame facing up or down as 1.13's
  > {@code ItemItemFrame} does - where the player may edit, on a solid block, where no other hanging thing is -
  > plays its place sound and uses up one frame. The block and face are the player's own reach and look, as the
  > client's were.
- **L102-L102** [Javadoc] → `static RayTraceResult lookedAt(EntityPlayer player)`
  > The block the player looks at within reach, as the client's {@code objectMouseOver} finds it.
- **L132-L132** [Javadoc] → `public static void playPlaceSound(World world, BlockPos pos, IBlockState state, EntityPlayer player)`
  > {@code ItemBlock}'s place sound, heard by everyone around.

### `MechanicsHooks`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/MechanicsHooks.java`

- **L26-L26** [Javadoc] → `public static final int LEAF_DISTANCE`
  > 1.13's {@code LeavesBlock}: distance 7 decays, so up to 6 steps from a log the leaves stay (1.12.2: 4).
- **L29-L29** [Javadoc] → `private static final int SIDE`
  > The cube searched: every leaf up to {@link #LEAF_DISTANCE} steps away lies inside it.
- **L37-L45** [Javadoc] → `public static boolean leavesTick(BlockLeaves block, World world, BlockPos pos, IBlockState state)`
  > Run first in {@code BlockLeaves.updateTick}. Returns false to let 1.12.2's own check run (the setting
  > off, or a leaves block without vanilla's two properties); true when this has done the tick.
  >
  > <p>1.12.2's check, with 1.13's range: a leaf marked to check (its {@code check_decay}, set when a log or
  > leaf near it goes) that can decay stays if a log, or any block that sustains leaves, is at most 6 steps
  > away through leaves, else drops as vanilla's does. Unloaded surroundings leave the mark set, so a later
  > random tick checks again (1.12.2 decided on stale data there).
- **L66-L69** [Javadoc] → `public static int distanceToLog(World world, BlockPos pos)`
  > @return the steps from a leaf to the nearest block that sustains leaves, through leaves only, as 1.13's
  > {@code distance} counts them (1 beside a log), or {@code LEAF_DISTANCE + 1} when none is that close
- **L120-L125** [Javadoc] → `public static void logBroken(World world, BlockPos pos)`
  > Run first in {@code BlockLog.breakBlock}: marks the leaves up to 6 blocks around a broken log to check
  > (1.12.2 marks 4; vanilla's own marking follows and changes nothing more). In 1.13 a broken log
  > reaches every leaf it held up through their distances; here the leaves 5 and 6 away it held up are
  > marked too.
- **L143-L147** [Javadoc] → `public static boolean cactusBeside(boolean vanilla)`
  > {@code BlockSign} and {@code BlockBanner}'s {@code canPlaceBlockAt} pass their "a cactus is beside"
  > answer through this. 1.13 lets them be placed there; the cactus then breaks, as it does beside any
  > solid block.
- **L154-L158** [Javadoc] → `public static void swampHutPot(StructureComponent hut, World world, StructureBoundingBox chunkBox)`
  > Run in the swamp hut's {@code addComponentParts} right after it places its flower pot. 1.12.2 asks for a
  > pot "with a red mushroom" by a block state, but a pot's plant is in its tile entity, so the pot comes
  > out empty; 1.13's has the red mushroom. Fills the empty pots in the hut's part of this chunk.
- **L184-L187** [Javadoc] → `public static boolean noMonstersNear(List<?> monsters, EntityPlayer player)`
  > {@code EntityPlayer.trySleep} asks this instead of "are there no monsters near the bed": 1.13 lets a
  > player in Creative sleep with monsters nearby.
- **L194-L198** [Javadoc] → `public static int breakAbove(ItemStack stack)`
  > Replaces {@code getMaxDamage()} in {@code ItemStack.attemptDamageItem}'s {@code return getItemDamage() >
  > getMaxDamage()}: 1.13.1 breaks an item when its damage reaches its durability ({@code >=}), so the durability
  > shown is the uses left. 1.12.2 broke it one use later.
- **L205-L209** [Javadoc] → `public static boolean steersCart(Object passenger)`
  > Replaces {@code entity instanceof EntityLivingBase} in {@code EntityMinecart.moveAlongTrack}, where a
  > passenger walking forward pushes a still cart: since 1.13 (18w01a) only a player does, so mobs riding carts
  > no longer steer them.
- **L216-L222** [Javadoc] → `public static int mapHeight(Chunk chunk, int x, int z)`
  > Replaces {@code chunk.getHeightValue(x, z)} in {@code ItemMap.updateMapData}: 1.13 (pre7) colors a map pixel
  > from the highest block of any kind in the column (today's {@code WORLD_SURFACE} heightmap), so stained glass,
  > shulker boxes, cauldrons and other blocks that let light through show. 1.12.2's height map skips blocks that
  > let light through. Returns the y just above that block, as {@code getHeightValue} does; vanilla's loop then goes
  > down past blocks with no map color.
- **L236-L239** [Javadoc] → `public static boolean mapLiquid(Material material)`
  > P16b: what a map counts as water, at the top and in the depth count: liquids, plus Update Aquatic's underwater
  > blocks (seagrass, kelp, living coral, bubble columns), which today's game treats as waterlogged and so as water.

### `PacketBannerMarkers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/PacketBannerMarkers.java`

- **L15-L15** [Javadoc] → `public static final class Shown`
  > One marker as the map draws it.

### `SquidSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/SquidSpawning.java`

- **L26-L26** [Javadoc] → `public static boolean squidBiome(Biome biome)`
  > @return true if squid may spawn naturally in this biome
- **L31-L31** [Javadoc] → `public static void loadComplete()`
  > From the mod's load complete.

### `BannerMarkersClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/BannerMarkersClient.java`

- **L49-L49** [Javadoc] → `public static List<PacketBannerMarkers.Shown> markers(String mapName)`
  > @return the markers this client has for a map, or null (for tests)
- **L73-L73** [Javadoc] → `public static void apply(MapData data, List<PacketBannerMarkers.Shown> markers)`
  > Puts a map's markers into its decorations, and takes out any marker no longer sent.
- **L89-L89** [Javadoc] → `public static final class BannerDecoration extends MapDecoration`
  > A banner marker; a vanilla type that shows in item frames, drawn by itself.

### `ClientChanges`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/ClientChanges.java`

- **L36-L36** [Javadoc] → `public static final Comparator<NetworkPlayerInfo> PLAYER_ORDER`
  > 1.13's player list order; 1.12.2's when the setting is off.
- **L48-L48** [Javadoc] → `public static void init()`
  > Client pre-init: the player list's ordering (a static final field) becomes {@link #PLAYER_ORDER}.

### `LeverParticles`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/LeverParticles.java`

- **L30-L30** [Javadoc] → `static void spawn(IBlockState state, World world, BlockPos pos, float scale)`
  > 1.14.4's {@code addParticles}, with 1.12.2's orientation read as 1.13's flattening reads it.
- **L50-L50** [Javadoc] → `static final class Dust extends ParticleRedstone`
  > Vanilla's redstone dust particle at a given size (1.12.2's factory always makes it full size).

### `RenderFloorItemFrame`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mechanics/client/RenderFloorItemFrame.java`

- **L67-L67** [Javadoc] → `private void renderContents(EntityItemFrame frame)`
  > 1.12.2's {@code RenderItemFrame.renderItem} (private there).

### `MobsContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/MobsContent.java`

- **L15-L15** [Javadoc] → `public static final int PACKET_SQUID_INK`
  > The id of the one packet this stream sends (its block is 65-69).
- **L48-L51** [Javadoc] → `public static void postInit()`
  > From the mod's post-init, once every mod has registered its entities and biomes and typed them: the
  > parrots' new imitations and the polar bears' spawn entries.

### `ParrotImitation`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/ParrotImitation.java`

- **L23-L23** [Javadoc] → `static int register()`
  > From post-init. @return how many mobs were added
- **L44-L44** [Javadoc] → `public static Class<? extends Entity> ourMob(String name)`
  > @return the class of this mod's entity {@code name}, or null if its stream is off or absent

### `PolarBearSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/PolarBearSpawning.java`

- **L37-L37** [Javadoc] → `public static final int WEIGHT`
  > 1.14.4's frozen ocean entry: weight 1, groups of 1 to 2.
- **L49-L49** [Javadoc] → `static void register()`
  > From post-init: the placement type and the frozen oceans' spawn entries.
- **L74-L74** [Javadoc] → `static boolean canStandAt(IBlockAccess access, BlockPos pos)`
  > The polar bear's placement: vanilla's on-ground check, or standing on ice.
- **L83-L83** [Javadoc] → `static boolean onIce(World world, BlockPos pos)`
  > @return true if the block below is ice and the two blocks of the body are free
- **L94-L94** [Javadoc] → `public static void onCheckSpawn(LivingSpawnEvent.CheckSpawn event)`
  > Current Java's rule for a polar bear in a frozen ocean.
- **L127-L133** [Javadoc] → `public static int spawnOnIce(World world, Biome biome, int centerX, int centerZ, int sizeX, int sizeZ, Random random)`
  > 1.12.2's {@code WorldEntitySpawner.performWorldGenSpawning} for the polar bear entries of a biome's
  > creature list, with the ice allowed: the same chance per pass, the same weighted pick (any other pick
  > is left to vanilla's own pass), the same group walk.
  >
  > @return the number of polar bears spawned
- **L179-L179** [Javadoc] → `public static List<Biome.SpawnListEntry> entries(Biome biome)`
  > For the self-test: the polar bear entries of a biome's creature list.

### `SkeletonHorses`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/SkeletonHorses.java`

- **L19-L19** [Javadoc] → `public static final float WATER_SLOW_DOWN`
  > 1.14.4's {@code SkeletonHorseEntity.getWaterSlowDown}.
- **L21-L21** [Javadoc] → `public static final float VANILLA_WATER_SLOW_DOWN`
  > 1.12.2's {@code EntityLivingBase.getWaterSlowDown}, which horses do not change.
- **L50-L53** [Javadoc] → `static boolean calledFromWaterCheck()`
  > @return true if the dismount in progress was called from {@code EntityLivingBase.onEntityUpdate},
  > where 1.12.2's only call is the under-water check
- **L82-L82** [Javadoc] → `static boolean movesHere(EntitySkeletonHorse horse)`
  > @return true if this side works out the horse's movement (1.12.2's {@code AbstractHorse.travel})

### `SquidInk`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/SquidInk.java`

- **L26-L26** [Javadoc] → `private static final Set<EntitySquid> HURT`
  > Squid hurt since their last tick.
- **L29-L29** [Javadoc] → `private static final float SOUND_VOLUME`
  > Vanilla's squid sound volume ({@code EntitySquid.getSoundVolume}).
- **L32-L32** [Javadoc] → `private static final double PARTICLE_RANGE`
  > Particles are sent as far as vanilla sends ordinary particles.
- **L75-L75** [Javadoc] → `public static void squirt(EntitySquid squid)`
  > Current Java's {@code Squid.spawnInk}: the sound, and the particles drawn by nearby clients.
- **L85-L85** [Javadoc] → `private static float pitch(EntitySquid squid)`
  > 1.12.2's living sound pitch ({@code EntityLivingBase.getSoundPitch}).
- **L91-L91** [Javadoc] → `public static boolean pending(EntitySquid squid)`
  > For the self-test: whether a squid is waiting to squirt.
- **L96-L96** [Javadoc] → `public static boolean flees(EntitySquid squid)`
  > @return true if this squid's goals include the flee goal

### `UndeadInWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/UndeadInWater.java`

- **L37-L37** [Javadoc] → `private static final Method SHOULD_BURN_IN_DAY`
  > {@code EntityZombie.shouldBurnInDay}, protected: false for husks and any kind that never burns.
- **L41-L41** [Javadoc] → `private static final int FULL_AIR`
  > Air an entity starts with in 1.12.2.
- **L47-L47** [Javadoc] → `public static boolean sinks(Entity entity)`
  > @return true for the mobs that sink: zombies, skeletons, skeleton and zombie horses, and their subclasses
- **L62-L67** [Javadoc] → `public static int stopSwimming(EntityLiving mob)`
  > Takes every swim goal out of a mob and, if there was one, stops its ground navigator from swimming.
  > Called only when the mob joins a world, never from inside a goal.
  >
  > @return the number of swim goals removed
- **L100-L100** [Javadoc] → `public static void onAttack(LivingAttackEvent event)`
  > An undead mob never takes drowning damage, whatever set its air to nothing.
- **L109-L109** [Javadoc] → `static void burnInDaylight(EntityZombie zombie)`
  > 1.12.2's adult zombie daylight check ({@code EntityZombie.onLivingUpdate}), for a baby.

### `MobsClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/client/MobsClient.java`

- **L33-L36** [Javadoc] → `private static final double MATCH_RADIUS`
  > How far from a sound's position its horse may be: positions are sent to an eighth of a block, and a
  > horse someone else rides is drawn a little behind where the server has it.
- **L41-L41** [Javadoc] → `private static final Map<EntitySkeletonHorse, Integer> GALLOP`
  > 1.14.4's {@code gallopTime} for the water sounds, per horse, counted here.
- **L49-L49** [Javadoc] → `public static void squidInk(final double x, final double y, final double z, final float pitch, final float yaw)`
  > Called from the packet's handler, on the network thread.
- **L76-L76** [Javadoc] → `private static Vec3d rotate(Vec3d vector, float pitch, float yaw)`
  > Current Java's {@code Squid.rotateVector}: by the body's pitch, then its yaw.
- **L131-L131** [Javadoc] → `private static EntitySkeletonHorse horseAt(double x, double y, double z)`
  > @return the skeleton horse a sound at this position belongs to, or null

### `ParticleSquidInk`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/mobs/client/ParticleSquidInk.java`

- **L10-L10** [Javadoc] → `private static final float SCALE`
  > 1.14.4's particle scale; 1.12.2 draws {@code 0.1 * particleScale}, so it is set ten times larger.
- **L26-L26** [Javadoc] → `private void selectSprite()`
  > 1.14.4's {@code selectSpriteWithAge} over {@code generic_7}..{@code generic_0}.

### `BiomeAquaticOcean`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/BiomeAquaticOcean.java`

- **L47-L47** [Javadoc] → `public IBlockState deepFloor()`
  > @return the block laid on floors more than a few blocks under the surface
- **L62-L68** [Javadoc] → `final void surface(World world, Random rand, ChunkPrimer primer, int x, int z, double noise, IBlockState floor)`
  > Vanilla 1.12.2's {@code generateBiomeTerrain} with the deep floor block as a parameter, as 1.13's
  > default surface builder has it.
  >
  > <p>The primer is written at {@code (z & 15, y, x & 15)}, exactly as vanilla does, so this biome's
  > columns line up with the vanilla biomes next to it.
- **L120-L120** [Javadoc] → `static final float FREEZING`
  > Biomes with temperature below this freeze water and hold snow, as in vanilla.
- **L123-L123** [Javadoc] → `static boolean freezes(World world, BlockPos pos, float temperature)`
  > @return true where a water source at this position would freeze at this temperature (vanilla's rule)
- **L134-L134** [Javadoc] → `static boolean snows(World world, BlockPos pos, float temperature)`
  > @return true where snow would settle at this temperature (vanilla's rule)

### `BiomeFrozenOcean`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/BiomeFrozenOcean.java`

- **L21-L21** [Javadoc] → `private static final NoiseGeneratorPerlin PATCH_NOISE`
  > 1.14.4's FrozenOceanBiome noise: three octaves, seed 3456.
- **L27-L27** [Javadoc] → `private static long noiseSeed`
  > The surface builder's two noises, seeded by the world seed; rebuilt when the seed changes.
- **L39-L39** [Javadoc] → `public float temperatureAt(BlockPos pos)`
  > @return 1.13's temperature at a position: the patch rule, then vanilla's cooling with height
- **L63-L70** [Javadoc] → `public void genTerrainBlocks(World world, Random rand, ChunkPrimer primer, int x, int z, double noise)`
  > 1.14.4's {@code FrozenOceanSurfaceBuilder}: the terrain as vanilla lays it, plus packed ice raised
  > above and below the surface where the noise is high, capped with a few blocks of snow above the
  > height a snow line would be.
  >
  > <p>Written at {@code (z & 15, y, x & 15)} like vanilla's, so the columns line up with their
  > neighbors; bedrock is laid here as vanilla lays it.
- **L161-L164** [Javadoc] → `public void decorate(World world, Random rand, BlockPos pos)`
  > Icebergs and blue ice, then vanilla's decoration (ores, disks), in 1.13's order. Positions keep inside
  > the area vanilla decorates (the chunk offset by 8), so nothing reaches an unloaded neighbor.

### `BopClimate`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/BopClimate.java`

- **L26-L26** [Javadoc] → `public static boolean disabled`
  > Test hook: true makes BoP maps use the noise again, as before this existed.
- **L32-L36** [Javadoc] → `public static GenLayer temperature(GenLayer map, int extraZooms)`
  > @param map a finished 4-block biome map
  > @param extraZooms zooms past the 4-block scale (2 for block scale)
  > @return BoP's temperature as ocean temperature codes at the map's scale, or null if the map is not BoP's
- **L43-L48** [Javadoc] → `public static GenLayer[] temperatures(GenLayer map, int extraZooms)`
  > @param map a finished 4-block biome map
  > @param extraZooms zooms past the 4-block scale (2 for block scale)
  > @return the shallow and deep cells' temperature codes from BoP's climate under this server's ocean biome weights
  >         (one layer twice when both read the same), or null if the map is not BoP's
- **L81-L81** [Javadoc] → `public static int code(int heat)`
  > BoP's heat 0-8 as an ocean temperature code.
- **L123-L123** [Javadoc] → `private static List<GenLayer> children(GenLayer layer) throws IllegalAccessException`
  > Every layer this one holds: its parent and any other GenLayer fields (BoP keeps its branches in its own).
- **L158-L174** [Javadoc] → `private static final class Heat extends GenLayer`
  > BoP's temperature layer read through, as ocean codes. It is BoP's own instance and keeps BoP's seeding: BoP never
  > seeds it past its constructor, so neither does this (each value depends only on the world seed and position).
  >
  > <h2>Biome weights</h2>
  > Under ocean weights other than 1 the heat is made continuous, heat plus an offset between 0 and 1 from 1.13's
  > temperature noise (spread evenly by the noise's own quantiles), and cut at four thresholds instead of
  > {@link #code}'s whole steps. A warmer or colder band then grows or shrinks in smooth patches, and only into the heat
  > beside it, so the oceans keep BoP's layout: warm water stays where BoP is hottest, latitude bands stay bands.
  >
  > <p>The thresholds are found on the map itself, not on the heat: BoP's cells are jagged at their own scale and the
  > zooms to the map grow or shrink a band's share unevenly (at weight 1, BoP's lukewarm heat is about a fifth of its
  > cells but a third of the map). So each world measures each band's share of the zoomed weight-1 map, then moves
  > each threshold by bisection until the zoomed band has that share times its weight, with {@link OceanWeights}'
  > arithmetic (normal water takes up the difference; too much asked shrinks all four in proportion). This runs once
  > per layer, on first use, on a fixed sample of 4096 small tiles. At weight 1 none of it is used.</p>
- **L176-L176** [Javadoc] → `private static final double[] CUTS`
  > {@link #code}'s cuts on the continuous heat: warm above 8, lukewarm above 6, cold below 3, frozen below 1.
- **L181-L181** [Javadoc] → `private final int zooms`
  > Zooms from BoP's cells to the 4-block map, where the shares are measured.
- **L183-L183** [Javadoc] → `private final double[] weights`
  > Warm, lukewarm, cold and frozen weights, or null at weight 1.
- **L186-L186** [Javadoc] → `private volatile double[] cuts`
  > Warm, lukewarm, cold and frozen thresholds on the continuous heat, or null for {@link #code}.
- **L239-L239** [Javadoc] → `private double[] calibrate() throws ReflectiveOperationException`
  > @return thresholds that give each band its weight-1 share of the map times its weight
- **L267-L270** [Javadoc] → `private static double solve(GenLayer map, Heat probe, int i, double p, double lo, double hi) throws ReflectiveOperationException`
  > Bisection for threshold {@code i} (0 warm, 1 lukewarm, 2 cold, 3 frozen) between lo and hi, so that the map has
  > a share p of that band and the ones beyond it (warm and lukewarm above, cold and frozen below).
- **L294-L294** [Javadoc] → `private static double beyond(GenLayer map, Heat probe, int i, double v) throws ReflectiveOperationException`
  > @return the map's share of band i and the ones beyond it with threshold i at v
- **L310-L314** [Javadoc] → `private static double[] shares(GenLayer map) throws ReflectiveOperationException`
  > @return each temperature code's share of the map over a fixed sample: 4096 tiles of 4 x 4 cells scattered
  >         over 64k blocks each way. The sample runs inside a map read, so it cannot reset the int cache: after
  >         each tile it hands back only the arrays the tile took ({@link CacheScope}).
- **L334-L338** [Javadoc] → `private static final class CacheScope`
  > The arrays {@link IntCache} hands out between this and {@link #release()}, given back to its free lists while the
  > ones taken before stay in use. IntCache keeps every array until {@code resetIntCache}, which a layer cannot call
  > in the middle of a map read; without this, each calibration sample would hold on to hundreds of cache-sized arrays.

### `Icebergs`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/Icebergs.java`

- **L17-L17** [Javadoc] → `private static final int FLAGS`
  > Send to clients, no neighbor updates, no observer updates.
- **L23-L28** [Javadoc] → `public static void iceberg(World world, Random rand, BlockPos column, IBlockState ice, @Nullable Block blueIce)`
  > Places one iceberg.
  >
  > @param ice     the iceberg's block: packed ice, or blue ice for the rare blue ones
  > @param blueIce blue ice, counted as iceberg material when carving; null when there is none
- **L209-L209** [Javadoc] → `private static void smooth(World world, BlockPos pos, int width, int height, boolean ellipse, int ellipseRadius, @Nullable Block blueIce)`
  > Removes ice left floating over air or standing alone after the iceberg is built.
- **L239-L244** [Javadoc] → `public static boolean blueIce(World world, Random rand, BlockPos pos, Block blueIce)`
  > 1.14.4's {@code BlueIceFeature}: under water and touching packed ice, a blue ice block, then up to 200
  > tries to grow more blue ice touching it within a few blocks.
  >
  > @return true if anything was placed

### `OceanChunks`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanChunks.java`

- **L23-L23** [Javadoc] → `public static final String TAG_NAME`
  > The flag in a chunk's saved data, beside vanilla's {@code DataVersion}.
- **L26-L26** [Javadoc] → `private static final Map<Chunk, Boolean> LOADED`
  > For each chunk loaded from disk: whether its data had the flag. Generated chunks are not listed.
- **L29-L29** [Javadoc] → `private static final Map<BiomeProvider, Boolean> LAYERED`
  > For each biome provider seen: whether its map has this stream's layers.
- **L48-L48** [Javadoc] → `public static boolean realTemperatures(World world, int x, int z)`
  > @return true if the biome at this column came from a map with 1.13's ocean temperatures
- **L59-L59** [Javadoc] → `public static boolean realTemperatures(Chunk chunk)`
  > @return true if this loaded chunk's biomes have 1.13's ocean temperatures
- **L65-L65** [Javadoc] → `public static Boolean loadedFlag(Chunk chunk)`
  > @return for a chunk loaded from disk, whether its data had the flag; null for a chunk generated now
- **L71-L71** [Javadoc] → `public static boolean layered(BiomeProvider provider)`
  > @return true if this provider's biome map has {@link OceanLayers}' mixing layer in it

### `OceanContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanContent.java`

- **L77-L77** [Javadoc] → `public static List<Biome> biomes()`
  > @return the seven biomes, in registration order; empty when the stream is off

### `OceanLayers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanLayers.java`

- **L20-L20** [Javadoc] → `static final int WARM`
  > Temperature codes in the private map.
- **L23-L23** [Javadoc] → `private static final long TEMPERATURE_SEED`
  > 1.14.4's seeds: the temperature layer's context, its zooms and the mixing layer's.
- **L26-L26** [Javadoc] → `private static final int ZOOMS`
  > Zoom steps from the 256-block temperature cells to the biome map's 4-block cells.
- **L82-L82** [Javadoc] → `static final class Ids`
  > The biome ids the mixing layer reads and writes, resolved once per world.
- **L95-L95** [Javadoc] → `private final byte[] kinds`
  > Per biome id: 0 land, 1 another mod's ocean, 2 vanilla shallow ocean, 3 vanilla deep ocean.
- **L119-L119** [Javadoc] → `int mixed(int land, int temperature, boolean nearLand)`
  > @return 1.14.4's MixOceansLayer result for an ocean cell of this kind and temperature
- **L145-L148** [Javadoc] → `static final class Temperature extends GenLayer`
  > 1.14.4's OceanLayer: the temperature of each 256-block cell, from improved noise seeded by the world seed; under
  > biome weights other than 1, at {@link OceanWeights}' thresholds.
- **L152-L152** [Javadoc] → `private final double[] thresholds`
  > Warm, lukewarm, cold and frozen thresholds, or null for 1.13's.
- **L195-L195** [Javadoc] → `static int classify(double t, double[] th)`
  > {@link #classify(double)} at other thresholds: warm, lukewarm, cold, frozen.
- **L210-L210** [Javadoc] → `static final class Mix extends GenLayer`
  > 1.14.4's MixOceansLayer over a finished map; {@code scale} 1 at the 4-block map, 4 at block scale.
- **L214-L214** [Javadoc] → `private final GenLayer deepTemperature`
  > The deep cells' temperatures: the same layer as {@link #temperature} unless the biome weights differ.
- **L278-L278** [Javadoc] → `static final class ImprovedNoise`
  > 1.14.4's ImprovedNoiseGenerator (Ken Perlin's improved noise), as OceanLayer samples it.

### `OceanMonuments`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanMonuments.java`

- **L17-L17** [Javadoc] → `private static final int SPACING`
  > Vanilla's defaults; the overworld generator always builds the monument with them.
- **L23-L23** [Javadoc] → `private static boolean coreTerrain`
  > False once an older RetroFutureCore turned out to have no {@link MonumentTerrain}.

### `OceanTerrain`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanTerrain.java`

- **L28-L28** [Javadoc] → `private static final int MAX_PENDING`
  > Chunks remembered at most per world; chunks generated but never populated fall off the end.
- **L31-L31** [Javadoc] → `private static final Map<World, Map<Long, int[]>> PENDING`
  > world -> chunk -> packed positions (x | z << 4 | y << 8) of carved water next to air
- **L61-L61** [Javadoc] → `public static synchronized int pendingChunks(World world)`
  > @return how many chunks of this world still wait for their water to be set flowing (for the self-test)
- **L67-L72** [Javadoc] → `public static int flow(World world, int chunkX, int chunkZ)`
  > Turns noted water that now has air beside or below it into flowing water with a tick scheduled, as
  > 1.13 schedules a fluid tick when its carver puts water there.
  >
  > @return how many blocks were set flowing
- **L107-L112** [Javadoc] → `static boolean freeze(World world, int chunkX, int chunkZ)`
  > Vanilla's population freezing pass (the 16 x 16 columns offset by 8) with 1.13's patchy temperature in
  > the frozen oceans, run instead of vanilla's when any of those columns is a frozen ocean.
  >
  > @return true if this pass ran in place of vanilla's
- **L155-L155** [Javadoc] → `public static final class Generation`
  > Terrain bus.
- **L185-L185** [Javadoc] → `public static final class Population`
  > Main bus.

### `OceanWeights`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/OceanWeights.java`

- **L10-L10** [Javadoc] → `static final double[] VANILLA`
  > 1.13's thresholds: warm, lukewarm, cold, frozen.
- **L13-L13** [Javadoc] → `private static double[] quantiles`
  > The temperature noise's distribution ({@link #quantiles()}).
- **L19-L19** [Javadoc] → `static double[] shallow()`
  > @return the shallow cells' thresholds under this server's weights, or null for 1.13's
- **L24-L24** [Javadoc] → `static double[] deep()`
  > @return the deep cells' thresholds under this server's weights, or null for 1.13's
- **L33-L36** [Javadoc] → `static double[] thresholds(double warm, double lukewarm, double cold, double frozen)`
  > @return the thresholds (warm, lukewarm, cold, frozen; {@link OceanLayers.Temperature#classify(double, double[])})
  >         that give each band its share times its weight, or null when every weight is 1
- **L57-L57** [Javadoc] → `private static double above(double[] q, double v)`
  > @return the share of values above v
- **L62-L62** [Javadoc] → `private static double below(double[] q, double v)`
  > @return the share of values below v
- **L67-L67** [Javadoc] → `static double rank(double[] q, double v)`
  > @return the share of values at or below v, between the quantiles around it
- **L89-L89** [Javadoc] → `private static double quantile(double[] q, double p)`
  > @return the value with a share p of the values at or below it
- **L100-L100** [Javadoc] → `private static double upper(double[] q, double p)`
  > @return the threshold above which a share p of the values lie (above every value for p 0)
- **L105-L105** [Javadoc] → `private static double lower(double[] q, double p)`
  > @return the threshold below which a share p of the values lie (below every value for p 0)
- **L110-L113** [Javadoc] → `static synchronized double[] quantiles()`
  > The noise's distribution as 4001 quantiles, made once from 16 seeds by 200 by 200 cells sampled as
  > {@code OceanLayer} samples them (about 0.1 seconds).

### `UnderwaterCarvers`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/ocean/UnderwaterCarvers.java`

- **L23-L23** [Javadoc] → `private static final float CANYON_CHANCE`
  > 1.14.4's ocean carver chances (ProbabilityConfig).
- **L26-L26** [Javadoc] → `private static final int RANGE`
  > 1.14.4's carver range, in chunks.
- **L47-L47** [Javadoc] → `public static void carve(World world, int chunkX, int chunkZ, ChunkPrimer primer)`
  > Carves one chunk's primer with every underwater carver that starts within range.
- **L70-L70** [Javadoc] → `static void largeFeatureSeed(Random random, long seed, int x, int z)`
  > 1.14.4's SharedSeedRandom.setLargeFeatureSeed.
- **L78-L78** [Javadoc] → `static final class Target`
  > The chunk being carved, its carving mask, and the water it has placed next to air.
- **L107-L107** [Javadoc] → `abstract static class Carver`
  > 1.14.4's WorldCarver with the underwater carvers' block rule.
- **L110-L110** [Javadoc] → `abstract boolean skip(double dx, double dy, double dz, int y)`
  > @return true if this point of the shape is outside it (1.14.4's func_222708_a)
- **L113-L113** [Javadoc] → `abstract boolean carvable(IBlockState state)`
  > @return true for blocks this carver may replace
- **L116-L116** [Javadoc] → `static boolean inRange(Target target, double x, double z, int step, int steps, float radius)`
  > 1.14.4's func_222702_a: whether a tunnel step can still reach the target chunk.
- **L125-L125** [Javadoc] → `final boolean carveRegion(Target target, long seed, double x, double y, double z, double hRadius, double vRadius)`
  > 1.14.4's func_222705_a: carves one ellipsoid of a tunnel where it overlaps the target chunk.
- **L160-L160** [Javadoc] → `private boolean carveBlock(Target target, Random random, int x, int y, int z)`
  > 1.14.4's UnderwaterCaveWorldCarver.func_222728_a.
- **L195-L195** [Javadoc] → `static boolean carvableBase(Block block)`
  > 1.14.4's carvable block list, as 1.12.2 names them.
- **L206-L206** [Javadoc] → `static final class Cave extends Carver`
  > 1.14.4's CaveWorldCarver shapes, carving as the underwater cave does.
- **L285-L285** [Javadoc] → `static final class Canyon extends Carver`
  > 1.14.4's CanyonWorldCarver shapes, carving as the underwater canyon does.

### `ElytraRepair`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/ElytraRepair.java`

- **L50-L53** [Javadoc] → `private static void refuse(AnvilUpdateEvent event)`
  > Cancels the event, and clears the anvil's output too: a cancelled event leaves the last result in place,
  > so leather swapped straight in for membrane would otherwise take the membrane repair.
- **L68-L68** [Javadoc] → `public static void clearOutput(Container container, ItemStack left, ItemStack right)`
  > Clears an anvil's output if it is the anvil holding exactly these two stacks.
- **L78-L78** [Javadoc] → `static final class Repair`
  > An anvil result: the item, its cost in levels and how many material items it uses.
- **L91-L95** [Javadoc] → `static Repair repair(ItemStack left, ItemStack right, String name)`
  > Vanilla's anvil repair of {@code left} with {@code right} as its material, renamed to {@code name}.
  >
  > @return the result, or null when nothing would change or it is too expensive

### `EntityPhantom`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/EntityPhantom.java`

- **L49-L49** [Javadoc] → `public static final double CAT_RANGE`
  > 1.14's cat check distance.
- **L61-L61** [Javadoc] → `private float steerPitch`
  > The pitch the move helper chose this tick, restored after 1.12.2's look helper zeroes it.
- **L107-L107** [Javadoc] → `private void updatePhantomSize()`
  > 1.14.4: the hitbox widens 0.2 per size step, in proportion; damage is 6 + size.
- **L164-L164** [Javadoc] → `protected boolean isInDaylight()`
  > 1.14.4 {@code MobEntity.isInDaylight}: as a zombie's, from the block at its rounded height.
- **L208-L208** [Javadoc] → `public boolean isInRangeToRenderDist(double distance)`
  > 1.14.4: drawn at any distance the tracker sends it from.
- **L256-L256** [Javadoc] → `public boolean attackEntityAsMob(Entity target)`
  > 1.12.2 {@code EntityMob.attackEntityAsMob}: the attack damage attribute, enchantments, knockback, fire.
- **L282-L282** [Javadoc] → `boolean canTarget(@Nullable EntityLivingBase target)`
  > 1.14's {@code canTarget} with the default predicate: alive, attackable, not creative or spectating.
- **L287-L290** [Javadoc] → `List<EntityLiving> nearbyCats()`
  > The cats within 16 blocks: 1.12.2's tamed ocelots (its cats), and Village &amp; Pillage's cats when that
  > mod is installed ({@link FamilyCats}).
- **L295-L298** [Javadoc] → `private boolean targetHidden`
  > While true, {@link #getAttackTarget} reads null: set only around other mods' update-event handlers, on
  > the ticks Village &amp; Pillage's generic phantom fear would act ({@link FamilyCats}).
- **L305-L305** [Javadoc] → `EntityLivingBase realAttackTarget()`
  > The target, whatever other mods are being shown.
- **L321-L321** [Javadoc] → `static final class BodyHelper extends EntityBodyHelper`
  > 1.14.4: the head follows the body, the body follows the heading.
- **L337-L337** [Javadoc] → `static final class MoveHelper extends EntityMoveHelper`
  > 1.14.4's {@code MoveHelperController}: steer toward {@link #orbitOffset}.
- **L391-L391** [Javadoc] → `static float approach(float current, float target, float step)`
  > 1.14 {@code MathHelper.approach}.
- **L397-L397** [Javadoc] → `static float approachDegrees(float current, float target, float step)`
  > 1.14 {@code MathHelper.approachDegrees}.
- **L406-L406** [Javadoc] → `abstract static class MoveGoal extends EntityAIBase`
  > 1.14's {@code MoveGoal}: holds the move flag; "close" is within 2 blocks of the steering point.
- **L420-L420** [Javadoc] → `static final class OrbitPointGoal extends MoveGoal`
  > 1.14.4's {@code OrbitPointGoal}.
- **L485-L485** [Javadoc] → `static final class PickAttackGoal extends EntityAIBase`
  > 1.14.4's {@code PickAttackGoal}: circle high over the target, then swoop every 8-12 seconds.
- **L542-L542** [Javadoc] → `static final class SweepAttackGoal extends MoveGoal`
  > 1.14.4's {@code SweepAttackGoal}: dive, bite, break off.
- **L605-L608** [Javadoc] → `static final class AttackPlayerGoal extends EntityAIBase`
  > 1.14.4's {@code AttackPlayerGoal}: every 3 seconds, the highest suitable player within 64 blocks (in a box
  > 16 blocks wide each way and 64 up and down).
- **L611-L611** [Javadoc] → `private int nextScan`
  > Game tick of the next scan; 1.14 waits 20 ticks for the first and 60 between.
- **L644-L644** [Javadoc] → `private static boolean withinRange(EntityPhantom p, EntityPlayer player)`
  > 1.14's 64-block targeting range, shortened for sneaking and invisible players as 1.12.2's mobs do.
- **L667-L667** [Javadoc] → `public Vec3d steeringPoint()`
  > For the self-test: the steering point and the anchor.

### `FamilyCats`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/FamilyCats.java`

- **L30-L30** [Javadoc] → `private static final int OWNER_FEAR_INTERVAL`
  > Village &amp; Pillage's handler acts when {@code ticksExisted} is a multiple of this.
- **L32-L32** [Javadoc] → `private static final float OCELOT_VOLUME`
  > A tamed ocelot's volume ({@code EntityOcelot.getSoundVolume}); 1.14's cat has the same.
- **L48-L48** [Javadoc] → `static Class<? extends Entity> ownerCat()`
  > @return Village &amp; Pillage's cat class, or null if that mod is absent
- **L76-L76** [Javadoc] → `static List<EntityLiving> catsIn(EntityLivingBase around, AxisAlignedBB box)`
  > @return the living cats in the box: Village &amp; Pillage's cats and tamed ocelots
- **L95-L95** [Javadoc] → `static void hiss(EntityLiving cat)`
  > 1.14.4's {@code CatEntity.hiss}.
- **L110-L110** [Javadoc] → `private static boolean ownerFearOn()`
  > @return true if Village &amp; Pillage's own phantom fear is switched on (its default when unreadable)
- **L122-L122** [Javadoc] → `static boolean ownerFearWouldAct(EntityPhantom phantom)`
  > @return true if Village &amp; Pillage's phantom fear would act on this phantom in this update event

### `Insomnia`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/Insomnia.java`

- **L44-L44** [Javadoc] → `public static final int THRESHOLD`
  > Three in-game days.
- **L49-L49** [Javadoc] → `private static int ticksUntilSpawn`
  > Ticks until the next attempt, in the overworld. 1.14 keeps one counter per world; only one world spawns.
- **L55-L55** [Javadoc] → `static void registerStat()`
  > Called once, while entities register. Reuses the statistic if another mod has already made it.
- **L70-L70** [Javadoc] → `public static int timeSinceRest(EntityPlayerMP player)`
  > @return the player's ticks since rest
- **L131-L131** [Javadoc] → `public static int tick(WorldServer world)`
  > 1.14.4 {@code PhantomSpawner.tick}, with current Java's game rule check. @return phantoms spawned
- **L156-L156** [Javadoc] → `public static int trySpawnOver(WorldServer world, EntityPlayerMP player, Random random)`
  > One player's roll. @return phantoms spawned
- **L177-L177** [Javadoc] → `public static List<EntityPhantom> spawnGroup(World world, BlockPos at, DifficultyInstance difficulty, int count)`
  > Spawns a group at a position as natural spawns, through Forge's spawn events.
- **L199-L199** [Javadoc] → `public static void attemptNextTick()`
  > For the self-test: makes the next {@link #tick} attempt at once.

### `PhantomContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/PhantomContent.java`

- **L29-L29** [Javadoc] → `public static final int PHANTOM_ENTITY_ID`
  > This stream's block of entity ids (20-24).
- **L32-L32** [Javadoc] → `public static final int EGG_PRIMARY`
  > 1.14.4's spawn egg colors.
- **L36-L36** [Javadoc] → `public static final int SLOW_FALLING_TICKS`
  > 1.14.4: Slow Falling lasts 1:30, its long form 4:00.

### `PotionSlowFalling`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/PotionSlowFalling.java`

- **L22-L22** [Javadoc] → `public static final int COLOR`
  > 1.14.4's color.
- **L25-L25** [Javadoc] → `static final double GRAVITY`
  > Vanilla 1.12.2's pull in the air and its drag, as doubles exactly as travel uses them.
- **L28-L28** [Javadoc] → `static final double SLOW_GRAVITY`
  > 1.14's pull with Slow Falling.
- **L56-L56** [Javadoc] → `private static boolean usesAirGravity(EntityLivingBase entity)`
  > Whether vanilla's travel would take its ordinary air or elytra branch this tick.
- **L83-L83** [Javadoc] → `static double elytraLift(EntityLivingBase entity)`
  > 1.12.2's elytra lift factor: cos^2 of the pitch, less when looking nearly straight up or down.
- **L90-L90** [Javadoc] → `public static void onFall(LivingFallEvent event)`
  > A landing with the effect on does no damage (the distance is cleared every tick; this covers the last one).

### `ModelPhantom`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/client/ModelPhantom.java`

- **L8-L8** [Javadoc] → `public class ModelPhantom extends ModelBase`
  > 1.14.4's {@code PhantomModel}, box for box, on 1.18's 64x64 texture (the same layout).
- **L69-L69** [Javadoc] → `public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity)`
  > 1.14.4: the wings beat 16 degrees each way, the tail follows at twice the rate.

### `PhantomClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/client/PhantomClient.java`

- **L32-L32** [Javadoc] → `public static void registerModels(ModelRegistryEvent event)`
  > Before the render manager exists, so the factory is picked up when it is made.
- **L46-L46** [Javadoc] → `public static void clearAnvilOutput(ItemStack left, ItemStack right)`
  > The client's half of {@code ElytraRepair.refuse}: the anvil this player has open.
- **L54-L54** [Javadoc] → `public static void drawEffectIcon(int x, int y, float alpha)`
  > Draws Slow Falling's 18x18 icon (1.18's texture) where vanilla would draw one from its sheet.

### `RenderPhantom`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/phantom/client/RenderPhantom.java`

- **L14-L14** [Javadoc] → `public class RenderPhantom extends RenderLiving<EntityPhantom>`
  > 1.14.4's {@code PhantomRenderer}: scaled by size, pitched with its flight, glowing eyes.
- **L44-L44** [Javadoc] → `static final class Eyes implements LayerRenderer<EntityPhantom>`
  > 1.14.4's {@code PhantomEyesLayer}, drawn the way 1.12.2 draws a spider's eyes: full bright, additive.

### `BuriedTreasurePiece`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/BuriedTreasurePiece.java`

- **L23-L23** [Javadoc] → `public BuriedTreasurePiece()`
  > For loading.
- **L40-L40** [Javadoc] → `private static boolean open(IBlockState state)`
  > Today's {@code isAir() || isLiquid(..)}: air, or still water or lava.
- **L46-L46** [Javadoc] → `static int oceanFloor(World world, int x, int z)`
  > {@code OCEAN_FLOOR_WG} of the column as it stands: one above the highest block that stops movement.
- **L88-L88** [Javadoc] → `private static void placeChest(World world, StructureBoundingBox chunk, Random random, BlockPos at)`
  > Today's {@code createChest}: facing away from what is solid beside it, never in water.

### `LootExplorationMap`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/LootExplorationMap.java`

- **L57-L57** [Javadoc] → `static ItemStack create(WorldServer world, BlockPos target, String kind, MapDecoration.Type type, byte zoom)`
  > Today's {@code MapItem.create} (tracking on, unlimited), biome preview, the target decoration and the name.

### `MapGenBuriedTreasure`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/MapGenBuriedTreasure.java`

- **L16-L16** [Javadoc] → `private static final int REDUCER_SALT`
  > {@code StructurePlacement.legacyArbitrarySaltProbabilityReducer}'s fixed salt.
- **L23-L23** [Javadoc] → `public static boolean frequencyRoll(long seed, int chunkX, int chunkZ)`
  > Today's {@code legacy_type_2}: {@code setLargeFeatureWithSalt(seed, x, z, 10387320).nextFloat() < 0.01}.
- **L39-L39** [Javadoc] → `public BlockPos nearest(World world, BlockPos from, int radiusChunks)`
  > The chest's column ((9, 9) in the chunk), as today's locator reports it, rather than the chunk's middle.
- **L52-L52** [Javadoc] → `public Start()`
  > For loading.

### `MapGenOceanRuin`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/MapGenOceanRuin.java`

- **L64-L68** [Javadoc] → `static Boolean warm(World world, int chunkX, int chunkZ)`
  > @return true for a warm ruin, false for a cold one, null where none goes: the biome's, or in a world whose
  > generator decides where ocean ruins start (Caves &amp; Cliffs Backport's 1.18 terrain, through RetroFutureCore's
  > {@code StartRules}) the kind it names.
- **L84-L88** [Javadoc] → `public String variantAt(World world, int chunkX, int chunkZ)`
  > Seed maps tell warm ruins from cold ones: RetroFutureCore's seed-parity dump names starts by this
  > ({@code ScatteredStructure.variantAt}, Core 1.1.0 and later; no {@code @Override}, so this still builds
  > against Core 1.1.0).
- **L96-L96** [Javadoc] → `public Start()`
  > For loading.
- **L124-L124** [Javadoc] → `private void addCluster(Random random, Rotation rotation, BlockPos origin, boolean warm)`
  > Today's addClusterRuins: four to eight small ruins in the eight spots around a large one.
- **L148-L148** [Javadoc] → `private static List<BlockPos> spots(Random r, BlockPos p)`
  > Today's allPositions, in its order.
- **L162-L162** [Javadoc] → `private void addPiece(BlockPos at, Rotation rotation, Random random, boolean warm, boolean large, float integrity)`
  > Today's addPiece: a warm ruin is one file; a cold one is brick, then cracked and mossy over it.

### `MapGenShipwreck`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/MapGenShipwreck.java`

- **L47-L51** [Javadoc] → `static Boolean beached(World world, int chunkX, int chunkZ)`
  > @return true for a beached shipwreck, false for a sunken one, null where none goes. In a world whose generator
  > decides where shipwrecks start (Caves &amp; Cliffs Backport's 1.18 terrain, through RetroFutureCore's
  > {@code StartRules}), the kind it names.
- **L77-L77** [Javadoc] → `public Start()`
  > For loading.
- **L99-L99** [Javadoc] → `public boolean isSizeableStructure()`
  > A start on terrain Core cannot predict has no pieces and is not kept.

### `OceanRuinPiece`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/OceanRuinPiece.java`

- **L32-L32** [Javadoc] → `public OceanRuinPiece()`
  > For loading.
- **L56-L62** [Javadoc] → `void settle(TerrainHeights heights)`
  > Today's {@code postProcess} height, at layout from the predicted terrain: the sea floor at the
  > corner, then {@code getHeight} over the turned footprint, which drops the ruin to the lowest column
  > when most of the footprint is more than two blocks below it. Today's column scan (down through air,
  > water and ice from one below the corner's height) lands on the floor's top block or one below the
  > corner's height, whichever is lower.

### `Placement113`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/Placement113.java`

- **L12-L12** [Javadoc] → `public static void register()`
  > Pre-init.

### `ShipwreckPiece`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/ShipwreckPiece.java`

- **L26-L26** [Javadoc] → `public ShipwreckPiece()`
  > For loading.
- **L39-L44** [Javadoc] → `void settle(TerrainHeights heights, Random random)`
  > Today's {@code postProcess} height, worked out at layout from the predicted terrain (the chunks the
  > ship covers are not built yet). Over the file's unturned footprint from the corner, as today: a sunken
  > ship sits on the average sea floor ({@code OCEAN_FLOOR_WG}); a beached one is sunk half its height,
  > plus 0 to 2, below the lowest surface ({@code WORLD_SURFACE_WG}).

### `StructureBiomes`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/StructureBiomes.java`

- **L18-L21** [Javadoc] → `public static Biome middle(World world, int chunkX, int chunkZ)`
  > @return the biome a start in this chunk reads: the newest installed version's point (RetroFutureCore's
  >         placement table), the block biome at (9, 9) for 1.13 to 1.15, the 1:4 cell at (4x + 2, 4z + 2) from 1.16
- **L34-L34** [Javadoc] → `private static int offset(BiomePoint point)`
  > @return the block in the chunk (on both axes) that a biome point reads; the middle of the cell for 1:4
- **L61-L61** [Javadoc] → `public static Boolean warmRuin(OceanKind kind)`
  > @return true for a warm ruin, false for a cold one, null where no ruin goes

### `StructureContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/structure/StructureContent.java`

- **L41-L41** [Javadoc] → `static final String SHIPWRECK_SAVE`
  > Save names: permanent once worlds have them.
- **L46-L46** [Javadoc] → `private static final int RED_X_SLOT`
  > The 1.12.2 renderer's slot for the eleventh decoration type, where our map_icons.png has the red X.
- **L58-L58** [Javadoc] → `public static void preInit()`
  > Pre-init: the template palette source, the red X decoration and the map loot function.
- **L69-L69** [Javadoc] → `public static void init()`
  > Init: loot tables, save names and the three structures.
- **L91-L95** [Javadoc] → `static void registerLocate()`
  > RetroFutureCore's {@code /locate structure}, under today's ids and tags: a shipwreck is beached where its start's
  > biome makes it one, an ocean ruin warm or cold by its ocean, and buried treasure is reported at the chest's
  > column ((9, 9) in the chunk, today's {@code locate_offset}).
- **L111-L115** [Javadoc] → `public static boolean generates(World world, String kind)`
  > Today's ocean structures are the overworld's, only where the world generates structures, and never in a
  > superflat world: 1.12's presets have no option for them, as today's default presets list none
  > ({@link FlatWorlds#structure}).
- **L121-L121** [Javadoc] → `public static MapDecoration.Type redX()`
  > @return the red X map decoration (1.13's buried treasure marker)
- **L126-L129** [Javadoc] → `private static MapDecoration.Type addRedX()`
  > 1.12.2 has no red X decoration: one more {@link MapDecoration.Type}, whose icon number is its ordinal.
  > Added on both sides in pre-init, so a server and its clients number it the same.
- **L147-L150** [Javadoc] → `public static void loot(LootTableLoadEvent event)`
  > The heart of the sea, today's first pool of buried treasure, belongs to the conduit stream; a loot
  > file naming it would fail to load whenever that stream is off, so it joins here.

### `SwimContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/swim/SwimContent.java`

- **L20-L20** [Javadoc] → `private static volatile Boolean serverEnabled`
  > The connected server's switches, on its clients; null when not connected (or the server never said).
- **L27-L27** [Javadoc] → `public static void preInit(boolean client)`
  > From the mod's pre-init.
- **L42-L42** [Javadoc] → `public static boolean swimmingOn()`
  > @return true while swimming is on (the connected server's switch on a client)
- **L48-L51** [Javadoc] → `public static boolean crawlingOn()`
  > @return true while this mod wants players to crawl where they cannot stand (needs swimming on). Crawling is
  > on while this or another backport's switch is on ({@code retrofuturecore.pose.Crawling.on()}).
- **L57-L57** [Javadoc] → `static void receivedServerRules(boolean enabled, boolean crawling)`
  > Client: what the server said (packet 75).
- **L63-L63** [Javadoc] → `public static void clearServerRules()`
  > Client: left the server; our own config counts again.
- **L82-L82** [Javadoc] → `public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event)`
  > The in-game config screen of a world this game is hosting: its players get the new switches.

### `SwimClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/swim/client/SwimClient.java`

- **L24-L24** [Javadoc] → `public void preRenderPlayer(RenderPlayerEvent.Pre event)`
  > Players raise a trident to throw it once the library's model patch is known to be in.

### `Channeling`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/Channeling.java`

- **L38-L38** [Javadoc] → `public static EntityPlayerMP caster(Entity bolt)`
  > @return the player whose Channeling trident called this bolt, or null
- **L52-L52** [Javadoc] → `public static void grant(EntityPlayerMP player, String advancement, String criterion)`
  > Grants one criterion of one of this mod's advancements, if the advancement is loaded.

### `DrownedConversion`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/DrownedConversion.java`

- **L31-L31** [Javadoc] → `public static final int UNDERWATER_TICKS`
  > 1.14.4: 600 ticks under water start it, 300 more finish it.
- **L38-L38** [Javadoc] → `public static boolean converts(Entity entity)`
  > @return true for the mobs that convert: plain zombies and husks
- **L59-L63** [Javadoc] → `public static boolean tick(EntityZombie zombie)`
  > One tick of the clock (1.14.4's {@code ZombieEntity.tick} part).
  >
  > @return true if the mob converted this tick and is now dead
- **L93-L93** [Javadoc] → `public static EntityZombie convert(EntityZombie from)`
  > Replaces the mob with its converted form: a drowned for a zombie, a zombie for a husk.
- **L107-L107** [Javadoc] → `static void copyInto(EntityZombie from, EntityZombie to)`
  > Current Java's {@code Mob.convertTo} with equipment, plus the zombie's new attribute bonuses.
- **L152-L152** [Javadoc] → `public static void onStartTracking(PlayerEvent.StartTracking event)`
  > A player who starts seeing a converting mob is told it is shaking.

### `DrownedSpawning`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/DrownedSpawning.java`

- **L37-L37** [Javadoc] → `public static void addSpawns()`
  > Adds the drowned to every ocean's and river's monster list. Called from init, after every biome exists.
- **L67-L70** [Javadoc] → `public static boolean waterRule(World world, BlockPos pos, Biome biome, Random random)`
  > 1.14.4's {@code DrownedEntity} spawn rule without the light check: water at the spot, then 1 in 15 in
  > a river, or 1 in 40 and more than 5 below sea level anywhere else.
- **L75-L75** [Javadoc] → `public static boolean waterRule(World world, BlockPos pos, boolean river, Random random)`
  > {@link #waterRule(World, BlockPos, Biome, Random)} for a spot known to be in a river or not.

### `EnchantmentTrident`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/EnchantmentTrident.java`

- **L55-L55** [Javadoc] → `protected boolean canApplyTogether(Enchantment other)`
  > Riptide goes with neither Loyalty nor Channeling (checked both ways by vanilla).

### `EntityDrowned`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/EntityDrowned.java`

- **L69-L69** [Javadoc] → `private float swimAnimation`
  > Client: 1.14.4's swim animation, 0 to 1.
- **L88-L88** [Javadoc] → `protected void initEntityAI()`
  > 1.14.4's zombie goals without the swim goal (drowned do not float), and the drowned's own.
- **L123-L123** [Javadoc] → `protected void setEquipmentBasedOnDifficulty(DifficultyInstance difficulty)`
  > 1.14.4: one in ten get a hand item, 10 in 16 of them a trident, the rest a fishing rod; never armor.
- **L137-L140** [Javadoc] → `protected void updateEquipmentIfNeeded(EntityItem itemEntity)`
  > 1.14.4's equipment preference: a held trident is only swapped for a less damaged one, any trident is
  > taken over anything else, and the rest is the zombie's rule.
- **L167-L167** [Javadoc] → `public void setBreakDoorsAItask(boolean enabled)`
  > Drowned never break doors (and their navigator is not always a ground one).
- **L177-L177** [Javadoc] → `public boolean isNotColliding()`
  > Spawned in water, so only other entities count as in the way.
- **L183-L183** [Javadoc] → `protected boolean isValidLightLevel()`
  > Monsters' light rule as current Java: no block light at all, and dark enough by sky and time.
- **L199-L199** [Javadoc] → `public boolean wantsToSwim()`
  > 1.14.4: swims when swimming up, or when its target is in the water.
- **L233-L233** [Javadoc] → `public void updateSwimming()`
  > Server: swaps between the water and ground navigators.
- **L244-L244** [Javadoc] → `public float getSwimAnimation(float partialTicks)`
  > Client: the swim animation, 0 to 1.
- **L329-L332** [Javadoc] → `public static void applyAttributeBonuses(EntityZombie zombie, float difficulty)`
  > 1.14.4's zombie attribute bonuses for a mob made by conversion: knockback resistance, follow range
  > and, rarely, the leader bonus. A spawned zombie gets them in {@code onInitialSpawn} instead.
- **L355-L355** [Javadoc] → `static final class AIAttack extends EntityAIZombieAttack`
  > Melee only when it should attack at all (night, or the target in water).
- **L375-L375** [Javadoc] → `static final class AITridentAttack extends EntityAIAttackRanged`
  > Throws its trident every 40 ticks from within 10 blocks, spear raised.
- **L404-L404** [Javadoc] → `static final class AIGoToBeach extends EntityAIMoveToBlock`
  > By night, near the surface: walk out onto a solid block with two air blocks above it.
- **L433-L433** [Javadoc] → `static final class AIGoToWater extends EntityAIBase`
  > By day, out of water: walk to water within 10 blocks.
- **L486-L486** [Javadoc] → `static final class AISwimUp extends EntityAIBase`
  > At night, deep under: swim up toward the surface.
- **L535-L535** [Javadoc] → `static final class MoveHelper extends EntityMoveHelper`
  > Swims toward its path point when swimming; on land, the usual walk with a little extra fall.

### `EntityTrident`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/EntityTrident.java`

- **L40-L40** [Javadoc] → `public static final float THROWN_DAMAGE`
  > 1.14.4's thrown damage.
- **L43-L43** [Javadoc] → `private static Field ticksInGround`
  > {@code EntityArrow.ticksInGround}: the arrow despawns when it reaches 1200.
- **L48-L48** [Javadoc] → `private boolean returning`
  > 1.14.4's no-clip state: flying back to the thrower, through blocks.
- **L84-L84** [Javadoc] → `public boolean isFoil()`
  > @return true if the thrown trident was enchanted, for the renderer's glint
- **L105-L105** [Javadoc] → `public Entity getOwner()`
  > @return the thrower: the shooting entity, or on a server the entity saved by id after a reload
- **L169-L169** [Javadoc] → `private void returningTick()`
  > The returning flight: 1.14.4's arrow tick with no clip - no block hits, no gravity, drag 0.99.
- **L220-L220** [Javadoc] → `protected void outOfWorld()`
  > Current Java: a Loyalty trident thrown into the void comes back instead of being lost.
- **L231-L231** [Javadoc] → `protected Entity findEntityOnPath(Vec3d start, Vec3d end)`
  > Once it has hit something it passes through everything until it is picked up.
- **L279-L279** [Javadoc] → `public void playSound(SoundEvent sound, float volume, float pitch)`
  > The arrow's block-hit sound becomes the trident's.
- **L285-L285** [Javadoc] → `public void onCollideWithPlayer(EntityPlayer player)`
  > Only its thrower picks it up (or anyone, when nobody threw it); a returning one too.

### `Impaling`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/Impaling.java`

- **L26-L26** [Javadoc] → `public static final float PER_LEVEL`
  > 1.14.4: 2.5 per level against aquatic mobs.
- **L29-L29** [Javadoc] → `private static final Map<EntityPlayer, Float> STRENGTH`
  > player -> attack strength at the start of their current melee hit
- **L35-L35** [Javadoc] → `public static float bonus(ItemStack weapon, EntityLivingBase target)`
  > @return the extra damage a trident stack deals to this target

### `ItemTrident`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/ItemTrident.java`

- **L35-L35** [Javadoc] → `public static final int MIN_USE_TICKS`
  > 1.14.4: a throw needs the use key held this long.
- **L50-L50** [Javadoc] → `public static boolean tooDamagedToUse(ItemStack stack)`
  > @return true when one more use would break it (current Java refuses to use it then)
- **L126-L126** [Javadoc] → `static void launch(EntityPlayer player, int riptide)`
  > Riptide: 1.14.4's push along the look direction, a 20-tick spin attack and its sound.

### `Riptide`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/Riptide.java`

- **L24-L24** [Javadoc] → `public static final int SPIN_TICKS`
  > 1.14.4: a launch spins for 20 ticks.
- **L33-L33** [Javadoc] → `public static void start(EntityLivingBase entity, int ticks)`
  > Starts a spin on this side; a server also tells the player and everyone who can see them.
- **L42-L42** [Javadoc] → `public static void stop(Entity entity)`
  > Ends a spin; a server tells the clients.
- **L54-L54** [Javadoc] → `public static int ticksLeft(Entity entity)`
  > @return the ticks left in this entity's spin, 0 if it is not spinning
- **L60-L60** [Javadoc] → `public static void clientSet(Entity entity, int ticks)`
  > Client side: a spin the server told us about (0 stops it).
- **L69-L69** [Javadoc] → `public static void clientTick()`
  > Client side: counts every known spin down by one tick.
- **L96-L96** [Javadoc] → `public static void tick(EntityPlayer player)`
  > One server tick of a spinning player: 1.14.4's {@code updateSpinAttack}.
- **L123-L123** [Javadoc] → `public static void onStartTracking(PlayerEvent.StartTracking event)`
  > A player who starts seeing a spinning player is told about the spin.

### `TridentContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/TridentContent.java`

- **L35-L35** [Javadoc] → `public static final int EGG_PRIMARY`
  > 1.14.4's drowned spawn egg colors.
- **L91-L94** [Javadoc] → `public static void remapEnchantments(RegistryEvent.MissingMappings<Enchantment> event)`
  > These enchantments go by vanilla's ids ({@code minecraft:riptide}), as current Java lists them: a world saved
  > with this mod's old ids keeps its enchanted items.
- **L154-L154** [Javadoc] → `public static void init()`
  > From the mod's init: the spawn lists, once every mod's biomes are registered and typed.
- **L181-L181** [Javadoc] → `public static DamageSource tridentDamage(Entity trident, Entity thrower)`
  > 1.14.4's {@code DamageSource.causeTridentDamage}: death messages "death.attack.trident".
- **L186-L186** [Javadoc] → `public static boolean connected(EntityPlayerMP player)`
  > @return true if a packet can be sent to this player (a real connection, not a fake or test player)

### `TridentSounds`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/TridentSounds.java`

- **L60-L60** [Javadoc] → `public static SoundEvent[] all()`
  > @return every sound of this stream, for the self-test

### `LayerRiptide`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/LayerRiptide.java`

- **L13-L13** [Javadoc] → `final class LayerRiptide implements LayerRenderer<EntityLivingBase>`
  > 1.14.4's {@code SpinAttackEffectLayer}: three turning rings of water around a player in a Riptide spin.

### `ModelDrowned`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/ModelDrowned.java`

- **L15-L15** [Javadoc] → `ModelDrowned(float scale, float yOffset)`
  > The body and its outer layer: 64x64 texture with the drowned's own right limbs.
- **L26-L26** [Javadoc] → `ModelDrowned(float scale, boolean armor)`
  > Armor: the zombie's armor model, posed as the drowned.
- **L57-L57** [Javadoc] → `private static float lerpAngle(float from, float to, float t)`
  > 1.14.4's {@code BipedModel.func_205060_a}: the shortest turn from one angle toward another.

### `ModelTrident`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/ModelTrident.java`

- **L6-L6** [Javadoc] → `public final class ModelTrident extends ModelBase`
  > 1.14.4's {@code TridentModel}: a 31-pixel shaft with a three-pronged head, texture 32x32.

### `RenderDrowned`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/RenderDrowned.java`

- **L13-L13** [Javadoc] → `final class RenderDrowned extends RenderBiped<EntityDrowned>`
  > 1.14.4's {@code DrownedRenderer}: drowned body, its translucent outer layer, armor, and the swimming tilt.
- **L45-L45** [Javadoc] → `private final class Outer implements LayerRenderer<EntityDrowned>`
  > 1.14.4's {@code DrownedOuterLayer}: the same model, 0.25 larger, with the seaweed texture.

### `TridentClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentClient.java`

- **L49-L49** [Javadoc] → `private static final Deque<Boolean> PUSHED`
  > Whether each living render's Pre pushed a matrix its Post must pop.
- **L142-L142** [Javadoc] → `public static void renderHand(RenderSpecificHandEvent event)`
  > 1.14.4's first-person trident: raised and drawn back while being thrown; held out during a spin.

### `TridentClientPackets`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentClientPackets.java`

- **L14-L14** [Javadoc] → `static final Set<Integer> DROWNING`
  > Ids of zombies and husks the server says are converting underwater: they shake.

### `TridentGlint`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentGlint.java`

- **L14-L14** [Javadoc] → `static void render(Runnable draw, ResourceLocation restore)`
  > Draws the glint over what {@code draw} draws; call after drawing it once normally.

### `TridentHmi`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentHmi.java`

- **L16-L16** [Javadoc] → `static boolean ownRender`
  > Set while {@link TridentClient#renderHand} is drawing the held item (raised throw and riptide).
- **L19-L19** [Javadoc] → `private static final ItemTransformVec3f RIGHT`
  > Tool-sized (0.55) and tilted like a held sword; tuned in first person with the mod installed.
- **L30-L30** [Javadoc] → `static Pair<? extends IBakedModel, Matrix4f> handlePerspective(IBakedModel held, ItemCameraTransforms.TransformType type)`
  > The tool-sized first-person transform, or null when the trident is not drawn that way.

### `TridentItemRenderer`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentItemRenderer.java`

- **L9-L9** [Javadoc] → `final class TridentItemRenderer extends TileEntityItemStackRenderer`
  > Draws the trident held in a hand or worn on the head from its 3D model, as 1.14.4's item renderer does.

### `TridentPoses`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/trident/client/TridentPoses.java`

- **L13-L13** [Javadoc] → `public static boolean playersRaiseArm`
  > True once a player model raises the throwing arm; until then players hold the spear as usual.
- **L19-L19** [Javadoc] → `public static EnumHandSide throwingSide(EntityLivingBase entity)`
  > @return the side of the arm raising a trident to throw it, or null
- **L28-L28** [Javadoc] → `public static void apply(ModelBiped model, EntityLivingBase entity)`
  > Raises the throwing arm of a biped model, after its own angles are set.

### `BlockTurtleEgg`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/BlockTurtleEgg.java`

- **L100-L100** [Javadoc] → `public static boolean canTrample(World world, Entity entity)`
  > Today's rule: never turtles or bats or anything not alive; players always; other mobs if mob griefing allows.
- **L108-L108** [Javadoc] → `public void removeOneEgg(World world, BlockPos pos, IBlockState state)`
  > Breaks one egg: the last one takes the block with it.
- **L123-L123** [Javadoc] → `static void gameEvent(World world, GameEvent event, BlockPos pos, IBlockState state)`
  > Server only; RetroFutureCore's dispatcher does nothing until a backport with listeners turns it on.
- **L147-L147** [Javadoc] → `public void hatch(World world, BlockPos pos, IBlockState state, Random random)`
  > The eggs hatch: one baby turtle each, at home where they hatched, facing south.
- **L165-L165** [Javadoc] → `public void updateTick(World world, BlockPos pos, IBlockState state, Random rand)`
  > Scheduled ticks do nothing; random ticks crack and hatch.
- **L170-L170** [Javadoc] → `public static boolean canGrow(World world)`
  > 1.14.4: about 3 to 4 am every tick counts, otherwise one in 500.
- **L176-L176** [Javadoc] → `public static boolean onSand(IBlockAccess world, BlockPos pos)`
  > Sand or red sand underneath (1.12.2's sand block is both).

### `BreakEggGoal`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/BreakEggGoal.java`

- **L45-L45** [Javadoc] → `private boolean canDestroy()`
  > Forge 1.14's {@code ForgeHooks.canEntityDestroy}: the mob griefing rule and the block's own say.
- **L116-L116** [Javadoc] → `private BlockPos findTarget(BlockPos pos, World world)`
  > The egg under or beside the mob's feet.

### `EntityTurtle`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/EntityTurtle.java`

- **L59-L59** [Javadoc] → `public static final Predicate<EntityLivingBase> TARGET_DRY_BABY`
  > What hunts baby turtles goes for: a baby that is out of the water.
- **L67-L67** [Javadoc] → `private static final float BABY_SPAWN_CHANCE`
  > Today's chance for each later member of a spawned group to be a baby.
- **L70-L70** [Javadoc] → `private int digging`
  > Ticks spent digging the nest; 1.14's {@code isDigging} counter.
- **L72-L72** [Javadoc] → `private float nextShamble`
  > 1.14's turtle shambles every 0.15 blocks walked, not every block.
- **L149-L149** [Javadoc] → `public void writeEntityToNBT(NBTTagCompound tag)`
  > Same keys as 1.13's turtle.
- **L170-L170** [Javadoc] → `static final class GroupData implements IEntityLivingData`
  > The data a spawned group shares: how many of it there are so far.
- **L188-L188** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.14.4: on sand (the animal check, with sand as this animal's block), lit, below sea level + 4.
- **L237-L237** [Javadoc] → `public boolean processInteract(EntityPlayer player, EnumHand hand)`
  > 1.14's {@code canBreed}: a turtle carrying eggs takes no more seagrass for breeding.
- **L284-L284** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > 1.14.4: in water, its own swimming (no water drag but its own), sinking slowly unless heading home close by.
- **L347-L347** [Javadoc] → `protected void playStepSound(BlockPos pos, Block block)`
  > Steps are played by {@link #onLivingUpdate} at 1.14's pace instead.
- **L359-L359** [Javadoc] → `protected void dropLoot(boolean recentlyHit, int looting, DamageSource source)`
  > 1.14.4's loot table: 0-2 seagrass plus Looting, and a bowl when lightning killed it. Babies drop nothing.
- **L386-L386** [Javadoc] → `static final class PanicGoal extends EntityAIPanic`
  > Hurt or burning: toward the nearest water within 7, else anywhere.
- **L431-L431** [Javadoc] → `static final class MateGoal extends EntityAIBase`
  > Breeding: no baby, but one of the pair carries eggs.
- **L511-L511** [Javadoc] → `static final class LayEggGoal extends MoveToBlockGoal`
  > Carrying eggs within 9 of home: find sand with air above, dig for 200 ticks, lay 1-4 eggs.
- **L561-L561** [Javadoc] → `static final class TemptGoal extends EntityAIBase`
  > Follows a player within 10 holding seagrass in either hand.
- **L609-L609** [Javadoc] → `static final class GoToWaterGoal extends MoveToBlockGoal`
  > On land: back to water within 24 (babies always; adults unless heading home or carrying eggs).
- **L644-L644** [Javadoc] → `static final class GoHomeGoal extends EntityAIBase`
  > Back to the home beach: always when carrying eggs, otherwise now and then when more than 64 away.
- **L709-L709** [Javadoc] → `static final class TravelGoal extends EntityAIBase`
  > In water and free: heads for a point up to 512 away, a stretch at a time.
- **L776-L776** [Javadoc] → `static final class WanderGoal extends EntityAIWander`
  > On land, free: an ordinary wander, now and then.
- **L797-L797** [Javadoc] → `static final class MoveHelper extends EntityMoveHelper`
  > 1.14.4's turtle movement: slow on land, faster in water near home, slower still for babies.

### `ItemScute`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/ItemScute.java`

- **L9-L9** [Javadoc] → `public static final String RENAMED_IN`
  > The release that renamed the scute.

### `ItemTurtleEgg`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/ItemTurtleEgg.java`

- **L30-L30** [Javadoc] → `public BlockPos addTarget(World world, BlockPos pos, EnumFacing facing)`
  > @return the egg block this use adds an egg to (the one clicked, or the one beside the clicked face), or null
- **L70-L70** [Javadoc] → `public boolean canPlaceBlockOnSide(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack)`
  > The client asks this before sending the click; adding to a cluster is always allowed.

### `MoveToBlockGoal`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/MoveToBlockGoal.java`

- **L19-L19** [Javadoc] → `protected int verticalSearchStart`
  > The first layer searched, relative to the block under the mob's feet plus one; 1.14's {@code field_203112_e}.
- **L67-L67** [Javadoc] → `public double getTargetDistance()`
  > How close (in blocks, to the center of the block above the destination) counts as there.
- **L95-L95** [Javadoc] → `protected boolean searchForDestination()`
  > 1.14.4's search: layers from the start offset outward, rings of growing radius in each.

### `RandomPositions`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/RandomPositions.java`

- **L29-L29** [Javadoc] → `static Vec3d findRandomTargetTowardsScaled(EntityCreature creature, int xz, int y, Vec3d target, double angle)`
  > Towards a target, within an angle either side of the straight line to it.

### `TurtleContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleContent.java`

- **L44-L44** [Javadoc] → `public static final int TURTLE_ENTITY_ID`
  > This stream's entity ids (10-14 in the plan); the turtle is the first.
- **L47-L47** [Javadoc] → `private static final int EGG_PRIMARY`
  > 1.14.4's spawn egg colors.
- **L56-L56** [Javadoc] → `private static Item seagrass`
  > Seagrass is the kelp stream's: looked up by name once registries are done, null when it is off.
- **L97-L97** [Javadoc] → `public static Item seagrass()`
  > @return the seagrass item turtles eat and drop, or null when the kelp stream is switched off
- **L187-L187** [Javadoc] → `public static List<Biome> spawnBiomes()`
  > @return the biomes turtles spawn in: sandy beaches that are not snowy (1.13's beach, not snowy beach or stone shore)
- **L199-L199** [Javadoc] → `public static void postInit()`
  > Beach spawns, once every mod has registered its biomes. Called from the mod's postInit.

### `TurtleEvents`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleEvents.java`

- **L34-L34** [Javadoc] → `public static final int SHELL_BREATHING_TICKS`
  > Water Breathing from the shell: today's 200 ticks, no particles.
- **L52-L52** [Javadoc] → `public static void addGoals(EntityCreature mob)`
  > Adds this stream's goals to a mob that should have them; does nothing if it has them already.
- **L89-L89** [Javadoc] → `public static final class BabyTurtleTarget extends EntityAINearestAttackableTarget<EntityTurtle>`
  > 1.14.4's {@code NearestAttackableTargetGoal<TurtleEntity>(mob, 10, checkSight, false, TARGET_DRY_BABY)}.
- **L96-L96** [Javadoc] → `public static final class WildBabyTurtleTarget extends EntityAITargetNonTamed<EntityTurtle>`
  > 1.14.4's {@code NonTamedTargetGoal<TurtleEntity>(mob, false, TARGET_DRY_BABY)}.
- **L111-L111** [Javadoc] → `public static void shellTick(EntityPlayer player)`
  > Today's {@code turtleHelmetTick}: worn on the head with the eyes out of water.
- **L119-L119** [Javadoc] → `public static boolean huntsBabyTurtles(Entity mob)`
  > @return true if the mob has been given a baby turtle target
- **L125-L125** [Javadoc] → `public static boolean seeksEggs(Entity mob)`
  > @return true if the mob has been given the egg-stomping goal

### `TurtleNavigator`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleNavigator.java`

- **L36-L36** [Javadoc] → `public void onUpdateNavigation()`
  > 1.13 {@code SwimmerPathNavigator.tick}: no ground snapping of the next point, as a swimmer.
- **L52-L52** [Javadoc] → `protected void pathFollow()`
  > 1.13 {@code SwimmerPathNavigator.pathFollow}, with Forge's MC-94054 centering fix.

### `TurtleNodeProcessor`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/TurtleNodeProcessor.java`

- **L20-L20** [Javadoc] → `private static final float WALKABLE_COST`
  > 1.13's priorities for land and for water touching a solid block.
- **L45-L49** [Javadoc] → `public PathPoint getPathPointToCoords(double x, double y, double z)`
  > The target's node. 1.14 asks with a block's own coordinates and takes {@code floor(y + 0.5)}; 1.12.2's path
  > finder already adds 0.5 to a target block (and passes an entity's feet as they are), so the extra half here
  > would aim one block above every target - over the water, never into it.
- **L102-L102** [Javadoc] → `private static boolean open(@Nullable PathPoint p)`
  > 1.13: a diagonal is tried past a side that is open, costs something, or is missing.
- **L107-L107** [Javadoc] → `private double groundHeight(BlockPos pos)`
  > Where the mob would stand in a block: the top of what is under it on land, mid-block in water.
- **L184-L184** [Javadoc] → `private PathNodeType nodeType(int x, int y, int z)`
  > The type over the mob's whole size, doors closed to it, as 1.13 asks it.
- **L199-L199** [Javadoc] → `public PathNodeType getPathNodeType(IBlockAccess access, int x, int y, int z)`
  > 1.13's single-block type: open air over water counts as walkable (the surface), doors are walls.

### `RenderTurtle`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/turtle/client/RenderTurtle.java`

- **L14-L14** [Javadoc] → `public class RenderTurtle extends RenderLiving<EntityTurtle>`
  > 1.14.4's {@code TurtleRenderer}: shadow 0.7, half that for a baby.
- **L31-L31** [Javadoc] → `static boolean newBaby(EntityTurtle turtle)`
  > @return true when this turtle draws 26.1's baby model (while Game Drops Backport's babies are on)

### `BopWaterColors`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/BopWaterColors.java`

- **L8-L8** [Javadoc] → `static final Object[][] TABLE`
  > {biome path, water, fog}: each BoP 1.12 biome with a modern counterpart, and where its colors came from.

### `FloatingItems`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/FloatingItems.java`

- **L36-L36** [Javadoc] → `public static void applyAll(World world)`
  > Applies the float to every loaded item and orb of a world.
- **L47-L47** [Javadoc] → `public static boolean apply(Entity e)`
  > @return true if the entity's motion was changed

### `GradualAir`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/GradualAir.java`

- **L23-L23** [Javadoc] → `public static final int MAX_AIR`
  > 1.12.2's fixed maximum air.
- **L25-L25** [Javadoc] → `public static final int REFILL`
  > 1.14.4's refill per tick.
- **L28-L28** [Javadoc] → `private static final Map<EntityLivingBase, Integer> SERVER`
  > Air remembered per entity, one map per side, so the two game threads never share one.
- **L32-L32** [Javadoc] → `private static Block bubbleColumn`
  > The bubble stream's column, looked up by name once; null when that stream is off.
- **L47-L47** [Javadoc] → `static boolean exempt(EntityLivingBase entity)`
  > @return true for entities this rule leaves alone
- **L62-L66** [Javadoc] → `public static int corrected(int before, int after)`
  > @param before the air at the start of the tick
  > @param after the air vanilla left
  > @return the air 1.13 would have: {@code after}, unless vanilla refilled it at once

### `ShallowWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/ShallowWater.java`

- **L19-L19** [Javadoc] → `public static final double JUMP_DEPTH`
  > 1.14.4's limit for a normal jump.
- **L21-L21** [Javadoc] → `public static final int JUMP_TICKS`
  > 1.14.4's jump cooldown, in ticks.
- **L23-L23** [Javadoc] → `public static final double SWIM_UP`
  > 1.12.2's {@code handleJumpWater}: what vanilla adds on top of a jump while in water.
- **L33-L36** [Javadoc] → `public static double submergedHeight(Entity entity)`
  > @return how far above the bottom of the entity's box the highest water surface it touches is (0 when
  > none), as 1.14.4's {@code handleFluidAcceleration} works it out
- **L67-L70** [Javadoc] → `static IBlockState water(World world, BlockPos pos)`
  > @return the water at a position as a water block's state: the block itself if it is water, the water kept
  > in it if it is waterlogged, or null if there is none
- **L85-L88** [Javadoc] → `static double surfaceHeight(World world, BlockPos pos, IBlockState state)`
  > @param state the water there, as {@link #water} gives it
  > @return the height of a water block's surface inside its own space, 1.14.4's {@code getActualHeight}
- **L110-L113** [Javadoc] → `public static boolean canJumpNormally(EntityPlayer player)`
  > @return true if 1.13 would jump normally here: on the ground, in water no deeper than
  > {@link #JUMP_DEPTH}, not flying or riding

### `WaterColors`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/WaterColors.java`

- **L30-L30** [Javadoc] → `public static final int DEFAULT_WATER`
  > 1.13's default water color and underwater fog color.
- **L39-L39** [Javadoc] → `private static Map<Biome, int[]> vanilla`
  > {water, fog} for vanilla's biomes that differ from the default.
- **L42-L42** [Javadoc] → `private static final Map<String, int[]> OURS`
  > {water, fog} for our ocean biomes, by registry path.
- **L55-L55** [Javadoc] → `private static boolean textureMissing`
  > Off when the client could not put 1.13's texture in place: the colors only suit that texture.
- **L61-L61** [Javadoc] → `private static Boolean configured`
  > The switch as it was at startup: the texture is chosen once, so the colors follow it until a restart.
- **L64-L64** [Javadoc] → `public static boolean active()`
  > @return true when biome water colors are on
- **L72-L72** [Javadoc] → `public static void textureMissing()`
  > Called by the client when 1.13's water texture could not be put in place.
- **L84-L87** [Javadoc] → `public static int water(Biome biome, int tint)`
  > @param tint the biome's own 1.12.2 tint
  > @return 1.13's water color for a biome
- **L104-L104** [Javadoc] → `public static int fog(Biome biome)`
  > @return 1.13's underwater fog color for a biome
- **L114-L114** [Javadoc] → `static int filter(int tint, int base)`
  > @return one color multiplied by another, channel by channel, as a tint over a texture
- **L140-L140** [Javadoc] → `private static volatile Map<String, int[]> bop`
  > {water, fog} for Biomes O' Plenty's biomes, by registry path; null when it is not loaded.
- **L164-L167** [Javadoc] → `public static int[] bopDefault(String path)`
  > @return Biomes O' Plenty's own {water, fog} for one of its biomes (by registry path), or null when the table
  >         has none or BoP is not loaded
- **L195-L195** [Javadoc] → `private static final int NONE`
  > No color: the next source decides.
- **L199-L199** [Javadoc] → `private static final Map<String, int[]> SET_BY_CODE`
  > Set by code and scripts ({@link #override}), by "modid:name" or "modid:*".
- **L202-L202** [Javadoc] → `private static volatile Map<String, int[]> fromConfig`
  > The config list as last read, and the array it was read from (Forge's config sync puts in a new one).
- **L206-L206** [Javadoc] → `private static final Map<Biome, int[]> RESOLVED`
  > Each biome's override, worked out once; cleared when the overrides change.
- **L209-L209** [Javadoc] → `private static final Set<String> LOGGED`
  > Bad config entries already logged, so each is logged once.
- **L212-L221** [Javadoc] → `public static void override(String biome, int water, int fog)`
  > Sets a biome's water and underwater fog colors, ahead of the {@code water.colorOverrides} config list, the
  > 1.14 table, Biomes O' Plenty's table and the derived color. Either side, any time; the client shows a new water color once the chunks
  > are drawn again.
  >
  > @param biome a biome id ({@code "biomesoplenty:bayou"}), or {@code "modid:*"} for every biome of a mod
  > @param water the water color as {@code 0xRRGGBB}, or -1 to leave it to the next source
  > @param fog the underwater fog color as {@code 0xRRGGBB}, or -1 to leave it to the next source
  > @throws IllegalArgumentException if the id or a color is not one
- **L238-L238** [Javadoc] → `public static void override(Biome biome, int water, int fog)`
  > {@link #override(String, int, int)} for a registered biome.
- **L247-L247** [Javadoc] → `public static void clearOverrides()`
  > Takes back every override made by code and scripts; the config list stays.
- **L253-L253** [Javadoc] → `private static int[] overridden(Biome biome)`
  > @return the override for a biome, {water, fog} with -1 where unset, or null for none
- **L313-L317** [Javadoc] → `public static String parse(String entry, Map<String, int[]> into)`
  > Reads one {@code biome=water[,fog]} entry into the map.
  >
  > @return null when it was read, else what is wrong with it
- **L348-L348** [Javadoc] → `private static String key(String biome)`
  > @return "modid:name" or "modid:*", lower case, or null if it is neither
- **L365-L365** [Javadoc] → `private static int color(String text)`
  > @return the color, NONE for an empty one, or Integer.MIN_VALUE if it is not a color

### `WaterContent`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/WaterContent.java`

- **L18-L18** [Javadoc] → `public static final int WATER_OPACITY`
  > 1.13's water light opacity: light drops by 1 per block of water.
- **L45-L45** [Javadoc] → `public static void registerSounds(RegistryEvent.Register<SoundEvent> event)`
  > Registered whenever the stream is on, even with the ambience switched off, so the ids never come and go.
- **L54-L58** [Javadoc] → `public static void lightThroughWater(RegistryEvent.Register<Block> event)`
  > Light through water. The block event runs after vanilla's blocks exist and before any world loads,
  > on both sides, so client and server light water alike. Light already stored in saved chunks stays
  > until something there changes, as 1.13's "newly placed water only".

### `ShaderWater`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/client/ShaderWater.java`

- **L28-L32** [Javadoc] → `public static IBlockState shaderBlockState(IBlockState state)`
  > OptiFine's {@code SVertexBuilder.pushEntity}: the state whose id its quads carry.
  >
  > @return vanilla water for a pseudo-water block that is water, drawn in the translucent layer; else the state
- **L47-L47** [Javadoc] → `public static boolean pseudoWaterLayer(BlockRenderLayer layer)`
  > @return true for a pseudo-water block: drawn in the cut-out (plant) and translucent (water surface) layers
- **L52-L52** [Javadoc] → `public static void splitLayers(ModelBakeEvent event)`
  > Every pseudo-water model ({@code blockstates/pseudo_water/}) draws its water in one layer, the rest in the other.
- **L67-L67** [Javadoc] → `static boolean water(BakedQuad quad)`
  > @return true if the quad is water (vanilla's water sprites)
- **L74-L74** [Javadoc] → `public static final class LayerSplit extends BakedModelWrapper<IBakedModel>`
  > Water quads in the translucent layer, everything else in the cut-out layer; outside chunk building, all.

### `UnderwaterSound`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/client/UnderwaterSound.java`

- **L23-L23** [Javadoc] → `static final class Loop extends UnderwaterSound`
  > The loop: {@code UnderWaterSound}.
- **L48-L48** [Javadoc] → `static final class Addition extends UnderwaterSound`
  > An addition: {@code SubSound}.

### `WaterClient`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/client/WaterClient.java`

- **L52-L52** [Javadoc] → `private static int counterInWater`
  > 1.14.4's {@code counterInWater}: ticks under water, 0 to 600.
- **L62-L62** [Javadoc] → `private static String[] drawnOverrides`
  > The color overrides the chunks on screen were drawn with.
- **L68-L71** [Javadoc] → `public static void onConfigChanged(net.minecraftforge.fml.client.event.ConfigChangedEvent.OnConfigChangedEvent event)`
  > Draws the chunks again when the color overrides change in game, so the water shows its new color at once.
  > Low priority: after {@code ModConfig}'s handler has read the new values.
- **L105-L105** [Javadoc] → `public static void models(ModelRegistryEvent event)`
  > Fired during pre-initialization, after resources are first loaded and before the block atlas is stitched.
- **L134-L134** [Javadoc] → `private static final int FLUID_COLOR`
  > Forge's water fluid's color while 1.13's texture is in place, outside model baking.
- **L139-L145** [Javadoc] → `public static void fluidColorWhileBaking(TextureStitchEvent.Pre event)`
  > White while the block models bake. With Fluidlogged API, water in the world is drawn by its fluid model
  > ({@code BakedModelFluid}), which bakes the fluid's color into every vertex and is then tinted by the biome as
  > well: with 1.13's blue there, every water block was the biome color times blue again, far darker than 1.13.
  > Baking with white leaves the biome tint alone, as vanilla's water renderer does. Every reload stitches the
  > block atlas before it bakes, so this runs before each bake.
- **L153-L153** [Javadoc] → `public static void fluidColorAfterBaking(ModelBakeEvent event)`
  > After the models are baked: the blue back, for tanks, pipes and anything else that draws the fluid.
- **L161-L165** [Javadoc] → `public static void cauldronWater(ModelBakeEvent event)`
  > 1.12.2's cauldron models draw their water with {@code blocks/water_still} and no tint, and nothing colors the
  > cauldron: with 1.13's gray texture its water was gray. 1.13 tints it by the biome's water color. The water quad
  > of every filled cauldron model (whatever pack supplies it) gets tint 0, and {@link #cauldronColors} colors it.
- **L181-L186** [Javadoc] → `public static void flatFluids(ModelBakeEvent event)`
  > Fluidlogged API draws water and lava with its own baked model ({@code BakedModelFluid}), which asks for ambient
  > occlusion: with smooth lighting, water darkened toward every shore and wall in a gradient. Vanilla's fluid
  > renderer (1.12.2's, and 1.13's onward) lights fluids flat, with no ambient occlusion, so vanilla's fluid models
  > baked by Fluidlogged API are wrapped to say no. Without Fluidlogged API there is no such model and nothing changes.
- **L197-L197** [Javadoc] → `private static boolean vanillaFluid(net.minecraft.client.renderer.block.model.IBakedModel model)`
  > Vanilla's water or lava, by the sprite (Fluidlogged API's model keys don't name the fluid).
- **L206-L206** [Javadoc] → `public static final class FlatFluid extends net.minecraftforge.client.model.BakedModelWrapper<net.minecraft.client.renderer.block.model.IBakedModel>`
  > A fluid model lit flat, as vanilla's fluid renderer lights fluids; everything else is the wrapped model's.
- **L213-L213** [Javadoc] → `public net.minecraft.client.renderer.block.model.IBakedModel wrapped()`
  > @return the model this wraps (Fluidlogged API's)
- **L229-L229** [Javadoc] → `public static void cauldronColors(net.minecraftforge.client.event.ColorHandlerEvent.Block event)`
  > The cauldron's water: the biome's water color (1.13's), only on the tint {@link #cauldronWater} gives it.
- **L241-L241** [Javadoc] → `static final class TintedCauldron extends net.minecraftforge.client.model.BakedModelWrapper<net.minecraft.client.renderer.block.model.IBakedModel>`
  > A cauldron model whose water quads carry tint 0; everything else is the wrapped model's.
- **L328-L331** [Javadoc] → `public static void input(InputUpdateEvent event)`
  > After the movement keys are read and before the player's jump is handled: a normal jump where 1.13
  > makes one. Vanilla then adds its swim-up boost for the same tick, so the jump gives that back.
- **L354-L354** [Javadoc] → `private static float waterBrightness(Entity entity)`
  > 1.14.4's {@code ClientPlayerEntity.getWaterBrightness}: 0 to 1 over 30 seconds under water.
- **L371-L374** [Javadoc] → `public static void fogColor(FogPipeline.Colors event)`
  > The fog color under water. A step of RetroFutureCore's fog pipeline ({@code lookfeel.client.UnderwaterFogStep},
  > version 1.13), so later versions' fog changes run after it.
- **L452-L452** [Javadoc] → `public static void fogDensity(FogPipeline.Density event)`
  > The fog density under water: a step of RetroFutureCore's fog pipeline, as {@link #fogColor}.

### `WaterTexturePack`

`src/main/java/com/canoestudio/retrofutureupdateaquatic/water/client/WaterTexturePack.java`

- **L24-L24** [Javadoc] → `private static final Map<String, String> FILES`
  > 1.12.2's paths and our files.
- **L53-L53** [Javadoc] → `boolean complete()`
  > @return true if every file is in the jar


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

