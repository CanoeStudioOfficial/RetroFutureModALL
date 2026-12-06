# RetroFuture+ Nether Update 代码注释

- 模块：`retrofuturenetherupdate`
- modid：`retrofuturenetherupdate`
- 版本：`1.4.0`
- CoreMod 插件：`com.canoestudio.retrofuturenetherupdate.asm.RetroFutureNetherUpdatePlugin`
- Java 文件：182，有类级注释：173，注释字符：114506
- 加载依赖：`required-after:retrofuturecore@[1.7.0,);before:quark`
- 资源：assets 文件 1486，data 文件 0，内置包目录 无

## 模块主类

`src/main/java/com/canoestudio/retrofuturenetherupdate/RetroFutureNetherUpdate.java`

> Nether Update Backport: Minecraft 1.16's nether blocks, mobs and items for 1.12.2.
>
> <h2>Layout</h2>
> One package per stream of content (see {@code docs/PLAN.md}): each registers its own blocks, items,
> entities and sounds from its own {@code @Mod.EventBusSubscriber} class, behind its own config
> category's {@code enabled} switch. {@code common} holds what several streams share. This class only
> calls each stream's lifecycle hooks, one line per stream.
>
> <h2>Behavior source</h2>
> Current Java Edition as minecraft.wiki describes it, with 1.14.4's decompiled code for the numbers the
> wiki leaves out (1.16.5's for 1.16 content). Where today's game differs from 1.16, today's wins.
>
> <h2>Name</h2>
> The display name is not final. It is substituted from {@code gradle.properties} ({@code mod_name}) at
> build time; never write it anywhere else. The mod id is permanent.

## 内容流

| 类 | 路径 | 首行注释 |
| --- | --- | --- |
| `BiomeContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/biome/BiomeContent.java` | Stream V: the crimson forest, warped forest, soul sand valley and basalt deltas (1.16's Proposal A). |
| `BlocksContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlocksContent.java` | Stream U: chains, crying obsidian, targets, respawn anchors, lodestones and the lodestone compass, nether |
| `ChangesContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/changes/ChangesContent.java` | Stream C: 1.16's smaller changes to things 1.12.2 already has. |
| `Content` | `src/main/java/com/canoestudio/retrofuturenetherupdate/common/Content.java` | The one way every stream names and registers its blocks and items. |
| `FungusContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/FungusContent.java` | Stream F: crimson and warped nylium, fungi, roots, sprouts, weeping and twisting vines, the warped wart |
| `HoglinContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/HoglinContent.java` | Stream H: hoglins and zoglins. Entity ids 10 (hoglin) and 11 (zoglin); spawn eggs in 1.16's colors. |
| `MobsContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/MobsContent.java` | Stream Z: zombie pigmen become 1.16's zombified piglins and stay the same entity. |
| `MusicContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicContent.java` | Stream M: the Pigstep disc, 1.16's nether music and the nether biomes' ambience. No entity ids, no packets. |
| `NetheriteContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/NetheriteContent.java` | Stream N: ancient debris, netherite scrap and ingots, the netherite block, netherite tools and armor. |
| `OwnedContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/owned/OwnedContent.java` | Copies of things another family mod owns, registered only when the owner is absent (Rule 1), so this mod |
| `PiglinContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/PiglinContent.java` | Stream P: piglins, piglin brutes, bartering and the Snout banner pattern. Entity ids 15 (piglin) and 16 (piglin |
| `SoulCampfireContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/SoulCampfireContent.java` | The soul campfire: the block, its item and its tile entity. Registered by stream L when |
| `SoulContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/soul/SoulContent.java` | Stream L: soul soil, soul fire, the soul torch, the soul lantern, the soul campfire ({@code campfire} |
| `StoneContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/stone/StoneContent.java` | Stream S: blackstone, polished blackstone and its bricks, gilded blackstone, basalt and polished basalt. |
| `StriderContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/strider/StriderContent.java` | Stream R: striders and the warped fungus on a stick. Entity id 20; spawn egg in 1.16's colors. |
| `StructureContent` | `src/main/java/com/canoestudio/retrofuturenetherupdate/structure/StructureContent.java` | Stream X: 1.16's bastion remnants, ruined portals and nether fossils, in the chunks vanilla 1.16.5 puts them for the |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofuturenetherupdate` | 3 |
| `com.canoestudio.retrofuturenetherupdate.asm` | 5 |
| `com.canoestudio.retrofuturenetherupdate.babies.client` | 2 |
| `com.canoestudio.retrofuturenetherupdate.babies.client.model` | 3 |
| `com.canoestudio.retrofuturenetherupdate.babies.client.render` | 5 |
| `com.canoestudio.retrofuturenetherupdate.biome` | 15 |
| `com.canoestudio.retrofuturenetherupdate.biome.client` | 2 |
| `com.canoestudio.retrofuturenetherupdate.blocks` | 9 |
| `com.canoestudio.retrofuturenetherupdate.blocks.client` | 1 |
| `com.canoestudio.retrofuturenetherupdate.changes` | 13 |
| `com.canoestudio.retrofuturenetherupdate.changes.client` | 2 |
| `com.canoestudio.retrofuturenetherupdate.client` | 1 |
| `com.canoestudio.retrofuturenetherupdate.common` | 11 |
| `com.canoestudio.retrofuturenetherupdate.common.shape` | 2 |
| `com.canoestudio.retrofuturenetherupdate.fungus` | 9 |
| `com.canoestudio.retrofuturenetherupdate.fungus.client` | 2 |
| `com.canoestudio.retrofuturenetherupdate.hoglin` | 4 |
| `com.canoestudio.retrofuturenetherupdate.hoglin.client` | 2 |
| `com.canoestudio.retrofuturenetherupdate.lookfeel` | 1 |
| `com.canoestudio.retrofuturenetherupdate.mobs` | 10 |
| `com.canoestudio.retrofuturenetherupdate.mobs.client` | 2 |
| `com.canoestudio.retrofuturenetherupdate.music` | 6 |
| `com.canoestudio.retrofuturenetherupdate.music.client` | 3 |
| `com.canoestudio.retrofuturenetherupdate.netherite` | 4 |
| `com.canoestudio.retrofuturenetherupdate.network` | 1 |
| `com.canoestudio.retrofuturenetherupdate.owned` | 11 |
| `com.canoestudio.retrofuturenetherupdate.owned.client` | 3 |
| `com.canoestudio.retrofuturenetherupdate.piglin` | 11 |
| `com.canoestudio.retrofuturenetherupdate.piglin.client` | 2 |
| `com.canoestudio.retrofuturenetherupdate.soul` | 6 |
| `com.canoestudio.retrofuturenetherupdate.soul.campfire` | 6 |
| `com.canoestudio.retrofuturenetherupdate.soul.campfire.client` | 4 |
| `com.canoestudio.retrofuturenetherupdate.soul.client` | 1 |
| `com.canoestudio.retrofuturenetherupdate.stone` | 4 |
| `com.canoestudio.retrofuturenetherupdate.strider` | 3 |
| `com.canoestudio.retrofuturenetherupdate.strider.client` | 2 |
| `com.canoestudio.retrofuturenetherupdate.structure` | 10 |
| `com.canoestudio.retrofuturenetherupdate.worldgen` | 1 |

## com.canoestudio.retrofuturenetherupdate

### `ConfigMigration`

`src/main/java/com/canoestudio/retrofuturenetherupdate/ConfigMigration.java`

> Settings renamed between releases, rewritten in {@code config/retrofuturenetherupdate.cfg} from the mod constructor:
> before Forge's first {@code ConfigManager.sync} reads the file into {@link ModConfig} (fields set later are read
> over again from the file).
>
> <ul>
>   <li>1.2.1: {@code biomes.overrideOtherMods} (true: the 1.16 nether replaces another mod's) became
>       {@code biomes.otherMods}. True becomes {@code OURS}; false was the old default and leaves {@code otherMods}
>       alone. The old key is removed either way.</li>
> </ul>

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturenetherupdate/ModConfig.java`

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
>   <li>Every field has {@code @Config.LangKey("config.retrofuturenetherupdate.<category>.<field>")}, with a
>       name line and a {@code .tooltip} line in {@code en_us.lang}.</li>
> </ul>

## com.canoestudio.retrofuturenetherupdate.asm

### `JukeboxTransformer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/JukeboxTransformer.java`

> Patch P2 (docs/PATCHES.md): a jukebox playing one of this mod's discs gives 1.16's comparator signal (Pigstep: 13).
>
> <p>1.12.2's {@code BlockJukebox.getComparatorInputOverride} counts the signal from the disc's item id
> ({@code id + 1 - id(record_13)}), right for vanilla's twelve discs only. The head of the method becomes
> <pre>
> if (MusicHooks.active()) {
>     int signal = MusicHooks.jukeboxSignal(world, pos);   // -1 unless the disc is ours
>     if (signal >= 0) return signal;
> }
> ...vanilla's code, untouched
> </pre>
> so every other disc, and the jukebox with stream M off, is answered by vanilla's code.

### `MechanicsTransformer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/MechanicsTransformer.java`

> Patches P5 to P11 (docs/PATCHES.md), stream C: 1.16's changes to how existing things behave, where no Forge
> event comes at the right moment. Every hook is in {@code changes.ChangeHooks} and reads its setting each call,
> so a switched-off change runs vanilla's code.
>
> <ul>
>   <li><b>P5</b>, {@code EntityLivingBase.knockBack}: a head guard; the hook fires Forge's event and applies
>       1.16's knockback, scaled by {@code 1 - knockback resistance}.</li>
>   <li><b>P6</b>, {@code EntityXPOrb.onCollideWithPlayer}: its one {@code EnchantmentHelper.getEnchantedItem}
>       call goes to a hook of the same signature that picks only among damaged Mending items.</li>
>   <li><b>P7</b>, {@code Teleporter.placeInExistingPortal}: the search radius 128 (three {@code sipush 128},
>       two {@code bipush -128}) becomes the hook's 16 for the nether, 128 elsewhere.</li>
>   <li><b>P8</b>, {@code Entity.onEntityUpdate}: right after its {@code handleWaterMovement()}, a call that
>       pushes the entity along flowing lava.</li>
>   <li><b>P9</b>, {@code EntityLivingBase.checkTotemDeathProtection}: after its one {@code setEntityState}
>       (the totem has worked), a call that adds Fire Resistance.</li>
>   <li><b>P10</b>, {@code EntityLiving.despawnEntity}: a head guard; a mob riding anything does not despawn.</li>
>   <li><b>P11</b>, {@code BlockRedstoneWire}: a head guard on {@code getWeakPower} (1.16's sides), and
>       {@code getActualState}'s result passed through a hook (an unconnected wire is drawn as a cross).</li>
> </ul>

### `PigZombieTransformer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/PigZombieTransformer.java`

> Patch P1 (docs/PATCHES.md): the zombie pigman's own anger code steps aside for 1.16's zombified piglin rules
> (stream Z, {@code mobs.Anger}).
>
> <p>Six methods of {@code EntityPigZombie} get {@code if (PigmanHooks.active()) ...} at their head; the rest
> of each method is vanilla's, so with stream Z switched off nothing changes:
> <ul>
>   <li>{@code becomeAngryAt(Entity)} returns at once. It is 1.12.2's whole anger: 20-40 s of anger at
>       every player, started by any hit, and by the alarm of its own hurt-by task.</li>
>   <li>{@code isAngry()} answers from 1.16's anger state (vanilla's own speed boost reads it).</li>
>   <li>{@code isPreventingPlayerRest(EntityPlayer)} is 1.16's {@code isAngryAt(player)}, not "angry at
>       anyone".</li>
>   <li>{@code getAmbientSound()} is 1.16's: the angry grunt while angry, otherwise the ambient one;
>       {@code getHurtSound} and {@code getDeathSound} are the zombified piglin's.</li>
> </ul>

### `RetroFutureNetherUpdatePlugin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/RetroFutureNetherUpdatePlugin.java`

> This mod's own small coremod: the bytecode patches 1.16's behavior needs where 1.12.2 has no hook.
> One transformer per patch, each documented in {@code docs/PATCHES.md}. No MixinBooter.
>
> <p>Named in the jar's manifest ({@code FMLCorePlugin}, with {@code FMLCorePluginContainsFMLMod}) and, in the
> dev environment, by {@code -Dfml.coreMods.load} ({@code build.gradle}). Sorting index above 1000, so every
> class reaches the transformers with SRG member names in a real instance (MCP names in dev); each
> transformer matches both.
>
> <p>Transformers only rewrite bytecode and name hook classes as strings: nothing here loads a Minecraft
> class or a class of the mod itself.

### `SmallChangesTransformer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/SmallChangesTransformer.java`

> Patches P12 to P26 (docs/PATCHES.md), stream C: 1.16's smaller changes to how existing things behave, the low
> impact half of the 2026-11-16 audit. Every hook is in {@code changes.SmallHooks} and reads its setting on each
> call, so a switched-off change runs vanilla's code. Each patch is skipped, with a warning, when its method is
> not of the expected shape.
>
> <ul>
>   <li><b>P12</b>, {@code BlockSkull}: the wither patterns' soul sand matcher also takes soul soil.</li>
>   <li><b>P13</b>, {@code WalkNodeProcessor.checkNeighborBlocks}: magma next to a walkable node is a fire danger.</li>
>   <li><b>P14</b>, {@code EnumEnchantmentType.DIGGER}: hoes take Efficiency, Fortune and Silk Touch; and
>       {@code ItemHoe} gets a {@code getItemEnchantability} (its material's), so the table enchants it.</li>
>   <li><b>P15</b>, {@code Enchantment.canApply}: Curse of Vanishing goes on compasses.</li>
>   <li><b>P16</b>, {@code EntityParrot}: 1.16's imitation rate, on its own and on a shoulder.</li>
>   <li><b>P17</b>, {@code EntityPotion.isWaterSensitiveEntity}: snow golems too.</li>
>   <li><b>P18</b>, {@code AbstractHorse.canBeLeashedTo}: undead horses can be leashed.</li>
>   <li><b>P19</b>, {@code BlockWall.canConnectTo}: walls connect to panes and iron bars (and so they to walls).</li>
>   <li><b>P20</b>, {@code BlockFurnace.breakBlock}: the output's XP comes out with the items.</li>
>   <li><b>P21</b>, {@code BlockFarmland} and {@code BlockGrassPath}: a {@code causesSuffocation} of their own.</li>
>   <li><b>P22</b>, {@code EntityGhast.getSoundVolume}: 5, not 10.</li>
>   <li><b>P23</b>, {@code ItemArmorStand.onItemUse}: grass or snow it is placed in stays.</li>
>   <li><b>P24</b>, {@code EntityAIHurtByTarget.shouldExecute}: with {@code universalAnger}, a player's hit is
>       left to the anger reset.</li>
>   <li><b>P25</b>, {@code Entity.move}: climbing counts as steps on every climbable block, not ladders only.</li>
>   <li><b>P26</b>, {@code EnchantmentThorns.onUserHurt}: 1.16.2's armor wear (2 on a hit, none on a miss).</li>
>   <li><b>P27</b>, {@code BlockLadder.canAttachTo} and {@code BlockTripWireHook.canPlaceBlockOnSide}: power
>       sources are no longer refused.</li>
>   <li><b>P28</b>, {@code BlockGrass.updateTick} and {@code BlockMycelium.updateTick}: a full block of water above
>       turns them to dirt.</li>
> </ul>

## com.canoestudio.retrofuturenetherupdate.babies.client

### `BabyModels`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/BabyModels.java`

> When this mod's babies take 26.1's baby models (Game Drops Backport's request 1, stream 1): with Game Drops
> Backport installed, as its {@code babies.enabled} and {@code babies.babyModels} settings say (read by name every
> frame, so its settings screen applies at once); without it, when Backport Core's look is 26.1 or later. Otherwise
> babies are 1.16's shrunken adults.

### `NetherBabies`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/NetherBabies.java`

> 26.1's babies for this mod's mobs (Game Drops Backport's request 1): each 1.16 renderer is wrapped by a
> {@link BabyWrapper} that sends babies to a 26.3 baby renderer while {@link BabyModels#active}. Shadows are 26.3's
> adult radii, which 1.12 halves for children as 26.3 does ({@code MobRenderer}'s age scale).

## com.canoestudio.retrofuturenetherupdate.babies.client.model

### `BabyHoglinModel`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/model/BabyHoglinModel.java`

> 26.3's {@code BabyHoglinModel} (hoglin and zoglin): {@code HoglinModel.setupAnim} with the baby's headbutt, which
> also lowers the head. The baby has no horns and no mane.

### `BabyHumanoidModel`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/model/BabyHumanoidModel.java`

> 26.3's baby piglins on {@code HumanoidModel.setupAnim}: {@code BabyPiglinModel} with {@code PiglinModel}'s arm
> poses (dancing, melee, crossbow, admiring), {@code BabyZombifiedPiglinModel} with
> {@code AnimationUtils.animateZombieArms}, both with {@code AbstractPiglinModel}'s ear flap at 5 degrees, and the
> baby piglin armor meshes, which pose themselves the same way. 1.12 has no swimming, elytra or spear poses; arms
> hold items with the {@code ITEM} pose.

### `BabyStriderModel`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/model/BabyStriderModel.java`

> 26.3's {@code BabyStriderModel}: {@code StriderModel.setupAnim} with the baby's bob and its three bristles, which
> swing forward and back ({@code xRot}) where the adult's six swing sideways.

## com.canoestudio.retrofuturenetherupdate.babies.client.render

### `BabyArmorLayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/render/BabyArmorLayer.java`

> 26.3's {@code HumanoidArmorLayer} for babies: the baby armor meshes with the {@code humanoid_baby} equipment
> textures (leather dyed, with its overlay), and 1.12's enchantment glint. Only vanilla armor and this mod's
> netherite: babies wearing any other armor are drawn by the adult renderer instead (see {@link #isSupported}).

### `BabyHeadLayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/render/BabyHeadLayer.java`

> Blocks and skulls worn on the head: 1.12's {@code LayerCustomHead} placed by 26.4's {@code CustomHeadLayer}: its
> {@code Transforms}, then the model's {@code getCustomHeadLayerScale} (26.4 Pre-Release 1: 0.85 for baby villagers,
> 0.9 for baby piglins and zombified piglins; 26.3 drew them adult sized, and so do older looks).

### `BabyRender`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/render/BabyRender.java`

> A baby's renderer: 1.12's {@link RenderLiving} pipeline (rotations, hurt tint, layers, name tag, leash, events)
> around a 26.3 baby model, with no extra scale, as 26.3's renderers draw babies.

### `BabyWrapper`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/render/BabyWrapper.java`

> Stands in for vanilla's renderer of one mob: babies go to the 26.3 baby renderer while
> {@link BabyModels#active} (read every frame), everything else to vanilla's renderer untouched.

无类级注释：`BabyHeldItemLayer`

## com.canoestudio.retrofuturenetherupdate.biome

### `BiomeContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/BiomeContent.java`

> Stream V: the crimson forest, warped forest, soul sand valley and basalt deltas (1.16's Proposal A).
>
> <ul>
>   <li>Registers the four biomes (nether wastes is vanilla's {@code minecraft:hell}, renamed).</li>
>   <li>At post-init, replaces dimension -1's provider with {@link WorldProviderNether} (1.16's biome source, vanilla's
>       terrain). Where another mod has already replaced it, each world's mode decides ({@link NetherMode}): both (that
>       mod's nether biomes join 1.16's, {@link OtherNethers}), only ours, or only theirs (ours step aside).</li>
>   <li>Surfaces through {@link NetherSurfaces}, features through {@link NetherDecorator}, and here the pieces of
>       1.12.2's nether decoration that 1.16 leaves out of a biome: nether mushrooms (not in the forests or soul
>       sand valleys) and open lava springs (not in basalt deltas, which get delta springs instead).</li>
>   <li>1.16.5's spawn lists, with this mod's own mobs (hoglins, piglins, striders) looked up by name.</li>
> </ul>

### `BiomeVisits`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/BiomeVisits.java`

> Fires {@code visit_<biome>} for <i>Hot Tourist Destinations</i> (written by stream P) when a player stands in
> one of the four new nether biomes. Nether wastes is vanilla's {@code minecraft:hell}, which the advancement
> checks with a plain location criterion. The four are events rather than location criteria because a location
> criterion naming a biome that isn't registered (biomes switched off) fails the whole advancement.

### `NetherApiCompat`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherApiCompat.java`

> Nether API (jbredwards, {@code nether_api}) support. When it is installed it owns the nether: its provider class goes
> into whatever type dimension -1 has (this mod's too) at server start, and its generator makes the terrain, the
> height ({@code tallNether}) and the biome layout from its own registry. This mod then steps aside and joins it:
>
> <ul>
>   <li>the four 1.16 biomes go into Nether API's registry, beside vanilla's hell and the other mods' biomes, weighted
>       from Nether API's hell weight (8) times Backport Core's {@code biomes.weights} (0 leaves a biome out);</li>
>   <li>their top and filler blocks become 1.16's (nylium, soul sand over soul soil, basalt), which Nether API's own
>       surface builder lays (this mod's {@link NetherSurfaces} is for its own generator only);</li>
>   <li>{@link NetherDecorator} and the per-biome decoration changes run in its nether too
>       ({@link NetherBiomes#decorates}).</li>
> </ul>
>
> <p>A world whose {@code biomes.otherMods} mode is THEIRS adds nothing. Bastions keep their 1.16.5 slots without the
> noise-biome check, which needs this mod's biome source. Only this class touches Nether API's types, and only
> when it is loaded.

### `NetherBiome`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherBiome.java`

> One of 1.16's four new nether biomes. A {@link BiomeHell}, so code that asks "is this a nether biome" by class
> still says yes; tagged NETHER, HOT and DRY in the Biome Dictionary.
>
> <p>Vanilla mobs' spawn lists are 1.16.5's {@code BiomeMaker} entries; the 1.16 mobs of this mod (hoglins,
> piglins, striders) are added by name at post-init ({@link BiomeContent#postInit}), since entities register after
> biomes. Decoration is {@link NetherDecorator}'s.

### `NetherBiomes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherBiomes.java`

> "Which nether biome is here": the lookup other streams use (music and ambience, the <i>Hot Tourist
> Destinations</i> advancement), and the five biomes' 1.16 numbers.
>
> <p>Nether wastes is vanilla's {@code minecraft:hell} (renamed in the language file), so chunks generated before
> this mod, and worlds with the new biomes switched off, are nether wastes everywhere. The other four are this
> mod's {@code retrofuturenetherupdate:crimson_forest} and so on.
>
> <p>Safe on both sides and with stream V switched off (then only nether wastes is ever answered).

### `NetherBiomesCommand`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherBiomesCommand.java`

> {@code /netherbiomes [both|ours|theirs]}: shows or changes this world's mode ({@link NetherMode}) when another mod has
> replaced the nether. A change is saved in the world and used from its next start: the nether loaded now keeps its
> generator until then. Ops only (level 2, as {@code /gamerule}).

### `NetherBiomeSource`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherBiomeSource.java`

> The nether's biome source: 1.16.5's {@code NetherBiomeProvider} with its {@code NETHER} preset, bit for bit, so a
> seed gives the same nether biomes as vanilla 1.16 (and as seed maps show it).
>
> <ul>
>   <li><b>Noise biomes</b> ({@link #noiseKind}): one biome per 4x4x4 cell ("quart" coordinates), the parameter
>       point nearest to four noises at the cell (temperature, humidity, altitude, weirdness; y is ignored, as
>       vanilla's {@code useY} is false). Each noise is a {@code MaxMinNoiseMixer} with first octave -7 and two
>       octaves of amplitude 1, seeded from the world seed plus 0, 1, 2 and 3.</li>
>   <li><b>Block biomes</b> ({@link #getBiome}): 1.16's {@code FuzzedBiomeMagnifier} over those cells, with the
>       SHA-256-hashed world seed, as {@code World.getBiome} reads them. 1.12.2 stores one biome per column, so a
>       column takes the biome at {@link #COLUMN_Y}.</li>
> </ul>
> With {@code biomes.weights} left at 1, nothing differs from vanilla. A weight scales a point's distance (a
> larger weight grows its biome); 0 removes it.
>
> <p>With other mods' nether biomes ({@link OtherNethers}), each quart column is also in a TerraBlender region
> ({@link RegionLayer}); outside vanilla's region the noise biome is the region's biome for the point chosen, where
> it names one ({@link #noiseBiome}). Without them, nothing changes.

### `NetherDecorator`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherDecorator.java`

> The four biomes' features, and nether wastes' 1.16 additions, from 1.16.5's {@code BiomeMaker},
> {@code Features} and the feature classes. 1.12.2's own nether decoration (fire, glowstone, nether mushrooms,
> quartz, magma, open and closed lava springs) already matches 1.16's for every biome and keeps running, except
> where {@link BiomeContent} turns a piece of it off for a biome that 1.16 leaves it out of.
>
> <h2>Never cascading</h2>
> Population of chunk (x, z) may touch only the four chunks (x..x+1, z..z+1). Every feature starts at the chunk
> origin + 8 + 0..15, and every block read or written goes through {@link Region}, which reads outside the four
> chunks as bedrock (what every feature here treats as "leave alone") and drops writes there. The few 1.16
> features wider than 8 blocks (large basalt columns, wide deltas) are clipped at that edge. Placement uses flag
> 2: no neighbor updates, so nothing reaches past the edge either.

### `NetherLightRepair`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherLightRepair.java`

> Lights what nether decoration placed, as current Java's lighting does.
>
> <h2>The bug this fixes</h2>
> 1.12.2 has no block-light pass for chunks in a world without sky light: {@code Chunk.checkLight} does nothing in
> the nether. A light source placed during decoration is lit only by the placement's own light update, which
> {@code World.checkLightFor} skips when the 17 blocks around it are not all loaded. Decoration writes into the
> chunk's neighbors (its 2x2 area at +8), so lava, fire and glowstone placed near an unloaded edge stay unlit for
> good: dark patches over the lava sea, in the shape of whatever feature placed them (1.16's deltas, springs, fire
> patches; vanilla 1.12.2's own lava springs leave a few too). Current Java lights every generated chunk.
>
> <h2>How</h2>
> After each nether chunk is populated, the four chunks its decoration can write into are queued. At the end of a
> tick, every queued chunk whose surroundings are loaded is scanned for light sources whose stored block light is
> below their own light value; each is relit ({@code checkLightFor}, which spreads to its neighbors). A chunk that had
> anything relit and was already sent to players is sent again, so they see the light. A chunk whose surroundings
> are not loaded yet waits; one that unloads is dropped. Nether chunks loaded from a save are queued as well, so
> worlds generated before this fix are repaired as they are visited.

### `NetherMode`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherMode.java`

> Whose nether a world gets when another mod (Biomes O' Plenty) has replaced it: {@code biomes.otherMods}, decided per
> world and saved in it ({@code data/retrofuturenetherupdate_nether.dat}), so a world's nether never changes generator
> under it.
>
> <ul>
>   <li>A world with a saved mode keeps it.</li>
>   <li>A world without one whose nether was generated before (it has {@code DIM-1/region/*.mca}) was made before 1.2.1,
>       which had only {@code overrideOtherMods}: on, the 1.16 nether replaced the other mod's (OURS); off, the 1.16
>       biomes stepped aside (THEIRS). The migrated setting says which ({@code overrideOtherMods=true} became
>       {@code otherMods=OURS}), so such a world keeps OURS when the setting is OURS and THEIRS otherwise.</li>
>   <li>Any other world takes the setting.</li>
> </ul>
> Decided when the overworld loads, which on a server is before the nether is made (dimension 0 is the first in
> {@code DimensionManager}'s order), by registering dimension -1 with this mod's provider or the other mod's.
> {@code /netherbiomes} changes a world's saved mode for its next start.

### `NetherSurfaces`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherSurfaces.java`

> The nether's surface, per column by biome.
>
> <p>1.12.2's {@code ChunkGeneratorHell.buildSurfaces} knows one biome. This replaces it (through Forge's
> {@code ReplaceBiomeBlocks} event, answered DENY) with:
> <ul>
>   <li>vanilla's own algorithm, run with the generator's own noise and random, so nether wastes columns are
>       exactly what 1.12.2 makes, and its bedrock everywhere;</li>
>   <li>for the other four biomes, 1.16.5's surface builders ({@code NetherForestsSurfaceBuilder},
>       {@code SoulSandValleySurfaceBuilder}, {@code BasaltDeltasSurfaceBuilder}, both through
>       {@code ValleySurfaceBuilder}) on the raw terrain, with their own noises seeded from the world seed and
>       1.16's surface depth noise and per-chunk random, then vanilla's bedrock on top;</li>
>   <li>for another mod's biome ({@link OtherNethers}), vanilla's algorithm and then the biome's own
>       {@code genTerrainBlocks}, as Biomes O' Plenty's nether generator runs them, so its biomes keep their own
>       top, filler, wall and roof blocks.</li>
> </ul>
> The blocks of other streams (nylium, warped wart block, soul soil, basalt, blackstone) are looked up by name;
> when a stream is off, its block falls back to the nearest vanilla one.

### `Noise`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/Noise.java`

> 1.16.5's noise, ported line for line so a seed gives the same values: {@code ImprovedNoiseGenerator},
> {@code OctavesNoiseGenerator} and {@code MaxMinNoiseMixer}. 1.12.2's own Perlin classes differ (other
> gradients, other octave scaling), so the multi-noise biome source and the 1.16 surface builders need these.
>
> <p>{@code java.util.Random} stands in for 1.16's {@code SharedSeedRandom}: that class only counts calls, and
> its {@code consumeCount(n)} is n single steps of the same generator, which {@link #skip} reproduces.

### `OtherNethers`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/OtherNethers.java`

> Other mods' nether biomes in the 1.16 nether, placed as Biomes O' Plenty places its own from 1.18.2 on: through
> TerraBlender's nether regions ({@link RegionLayer}, region size 2). A region is 1.16's five parameter points with
> the mod's biomes in some of their slots; vanilla's region (weight 10) keeps all five.
> <ul>
>   <li>Biomes O' Plenty: its 1.19 regions, with each 1.12 biome in the slot of the modern biome it became. Common
>       (weight 13): corrupted sands for the soul sand valley (crystalline chasm), undergarden for the crimson
>       forest (undergrowth), visceral heap for the warped forest, phantasmagoric inferno for the basalt deltas
>       (erupting inferno), nether wastes kept. Rare (weight 2): the same, with the fungi forest for the nether
>       wastes (withered abyss). A biome it has switched off leaves 1.16's in its slot, as its own
>       {@code biomeOrFallback} does.</li>
>   <li>Any other mod: its biomes in the Biome Dictionary's {@code NETHER} (and in no overworld list), five to a
>       region of weight 10, in slot order soul sand valley, crimson forest, warped forest, basalt deltas, nether
>       wastes.</li>
> </ul>
> Built once at post-init when another mod had replaced the nether, and used in a world whose mode is {@code BOTH}
> ({@link NetherMode}).

### `RegionLayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/RegionLayer.java`

> Which biome region a quart column is in, as TerraBlender (1.18.2, the version Biomes O' Plenty places its nether
> biomes through from 1.18.2 on) decides it: 1.17's layered noise (LCG contexts, cached areas). A region drawn by
> weight at 1:256 quart scale, then one fuzzy zoom (context 2000), three normal zooms (2001-2003) and
> {@code regionSize} more (1001...; TerraBlender's nether_region_size, 2 by default). Region 0 is vanilla's.
> A copy of Caves &amp; Cliffs Backport's, which places other mods' overworld biomes the same way.
>
> <p>Not thread safe: the contexts and caches are mutable, as 1.17's are. One per thread.

### `WorldProviderNether`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/WorldProviderNether.java`

> Dimension -1 with 1.16's biomes: vanilla's {@link WorldProviderHell} in everything (terrain generator, light,
> dimension type {@code NETHER}, save folder) but the biome source, which is {@link NetherBiomeSource} seeded from
> the world. Registered in place of vanilla's provider through {@code DimensionManager} at post-init, unless
> another mod got there first ({@link BiomeContent#postInit}).

## com.canoestudio.retrofuturenetherupdate.biome.client

### `BiomeClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/client/BiomeClient.java`

> Client side of stream V: 1.16's biome fog colors, ambient particles (ash, white ash, crimson and warped spores)
> and the biome names in the player's language.

### `NetherApiFog`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/client/NetherApiFog.java`

> Fog in Nether API's nether: it blends a fog color per biome around the camera and asks for each one through this
> event; the four 1.16 biomes answer with 1.16's fog colors. Registered only when Nether API is installed.

## com.canoestudio.retrofuturenetherupdate.blocks

### `BlockChain`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlockChain.java`

> A chain: a thin pillar along an axis (1.16's 3x3-pixel box), iron, with 1.16's chain sounds.
>
> <p>Its ends report a small centre, so lanterns and other blocks that hang from or stand on a thin centre
> (vanilla's {@code CENTER_SMALL}) attach to it.

### `BlockCryingObsidian`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlockCryingObsidian.java`

> Crying obsidian: obsidian's strength, light level 10, purple tears dripping from its open faces.
>
> <p>1.16's {@code CryingObsidianBlock.animateTick}: one tick in five, a random face other than the top;
> if nothing solid covers it, a tear forms just outside it. The particle is drawn by a client class.

### `BlockNetherGoldOre`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlockNetherGoldOre.java`

> Nether gold ore: 2-6 gold nuggets, more with Fortune, 0-1 experience; Silk Touch keeps the block.
>
> <p>Current Java's loot table: {@code set_count 2-6}, then Fortune's {@code ore_drops} bonus (the count
> times {@code max(0, rand(fortune + 2) - 1) + 1}). Experience from 1.16's {@code OreBlock.xpOnDrop}.
> Piglins that see it mined get angry (stream P reads this block by name).

### `BlockRespawnAnchor`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlockRespawnAnchor.java`

> The respawn anchor: charged with glowstone (up to 4), it sets the player's respawn point in the nether;
> used anywhere else, it explodes.
>
> <p>1.16.5's {@code RespawnAnchorBlock.use}, in order: glowstone in the hand charges it (glowstone in the off
> hand while the main hand holds something else charges it too); an empty anchor does nothing; outside the
> nether a charged one explodes (power 5, with fire; with water beside it or above it the blast breaks no
> blocks, as 1.16's water-resistance trick works out to); in the nether it sets the respawn point
> ({@link RespawnAnchors}). Light 0, 3, 7, 11, 15 and comparator output the same, by charge.

### `BlocksContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlocksContent.java`

> Stream U: chains, crying obsidian, targets, respawn anchors, lodestones and the lodestone compass, nether
> gold ore, quartz bricks, cracked and chiseled nether bricks.
>
> <p>Numbers from 1.16.5's {@code Blocks}: chain 5/6, crying obsidian and respawn anchor 50/1200 (diamond
> pickaxe), lodestone 3.5/3.5, target 0.5, nether gold ore 3/3, cracked and chiseled nether bricks 2/6,
> quartz bricks as the quartz block (0.8).

### `BlockTarget`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlockTarget.java`

> The target: a projectile that lands on it gives a redstone signal, 15 at the centre of the face it hit
> and weaker towards the edges, for 20 ticks after an arrow (or trident) and 8 after anything else.
>
> <p>1.16's {@code TargetBlock}: the power is {@code ceil(15 * (0.5 - d) / 0.5)}, at least 1, where d is the
> hit point's larger distance from the face's centre along the face's two axes; a target already counting
> down ignores new hits. Projectile hits come from Forge's impact event (arrows, snowballs, eggs, ender
> pearls, potions, fireballs), so vanilla's projectile code is untouched.
>
> <p>Hitting the centre (15) from 30 blocks or more grants <i>Bullseye</i>.

### `ItemLodestoneCompass`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/ItemLodestoneCompass.java`

> The lodestone compass: a compass bound to a lodestone, pointing at it from anywhere in the lodestone's
> dimension, spinning elsewhere or once the lodestone is gone.
>
> <p>1.16 keeps it as a compass with NBT; 1.12.2's compass item cannot change its own name or needle, so it
> is an item of its own, made the 1.16 way: use a compass (or a lodestone compass, to rebind it) on a
> lodestone. A single compass changes in place; from a stack, one is taken off and the new one goes to the
> inventory. Same tag as 1.16: {@code LodestonePos} {X, Y, Z}, {@code LodestoneDimension} (1.12.2's number),
> {@code LodestoneTracked}. Removed {@code LodestonePos} when, in the lodestone's dimension, the block is no
> longer there. The needle is drawn by {@code client.BlocksClient}.

### `NetherGoldGeneration`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/NetherGoldGeneration.java`

> Nether gold ore: 1.16's {@code ore_gold_nether}, 10 veins of up to 10 per chunk at y 10-117, replacing
> netherrack, in every nether biome (basalt deltas get twice as many; that is stream V's). Decoration only.

### `RespawnAnchors`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/RespawnAnchors.java`

> Respawning at a respawn anchor.
>
> <h2>The one respawn point</h2>
> 1.16 has a single respawn point per player, a bed or an anchor, whichever was set last. 1.12.2 keeps beds
> only, per dimension, and never respawns anyone in the nether. So the anchor is kept beside vanilla's bed
> spawn, in the player's persistent data ({@code retrofuturenetherupdate:respawn_anchor}: x, y, z, dim):
> <ul>
>   <li>using a charged anchor in the nether records it;</li>
>   <li>vanilla setting a spawn point (sleeping in a bed, {@code /spawnpoint}) forgets it, except the
>       call vanilla makes while it rebuilds a respawning player, which is not the player choosing a bed;</li>
>   <li>on respawning after death the player goes where vanilla puts them, then, if an anchor is recorded, to
>       a free spot beside it in the nether, using one charge (1.16's {@code PlayerList.respawn});</li>
>   <li>an anchor that is gone, empty or walled in is forgotten, with 1.16's message, and the player stays
>       at vanilla's respawn point.</li>
> </ul>
> Leaving the End through its portal is not a death and never uses an anchor (as 1.16).

## com.canoestudio.retrofuturenetherupdate.blocks.client

无类级注释：`BlocksClient`

## com.canoestudio.retrofuturenetherupdate.changes

### `BlockSounds`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/BlockSounds.java`

> 1.16's sound types for nether blocks 1.12.2 already has (20w06a): {@code SoundType.NETHERRACK},
> {@code NETHER_BRICKS}, {@code NETHER_ORE}, {@code BONE_BLOCK}, {@code SOUL_SAND}, {@code NETHER_WART} and
> {@code WART_BLOCK}, set on vanilla's blocks.
>
> <p>1.12.2's stone slab is one block for all its kinds, so the nether brick slab keeps stone's sounds. 1.12.2's
> seeds play no sound when planted, so nether wart's planting sound is not heard (its break sound is).

### `ChangeHooks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/ChangeHooks.java`

> The hooks of patches P5 to P11 ({@code asm.MechanicsTransformer}, docs/PATCHES.md): 1.16's behavior where
> vanilla 1.12.2 code calls in. Each reads its setting on every call, so a change switched off in the settings
> screen is vanilla's code again at once.

### `ChangesContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/ChangesContent.java`

> Stream C: 1.16's smaller changes to things 1.12.2 already has.
>
> <ul>
>   <li>Hoes are a real tool ({@link HoeTool}).</li>
>   <li>Fire Resistance lets you see farther in lava: client only, {@code changes.client.LavaFog}.</li>
>   <li>Knockback resistance scales knockback, Mending repairs only damaged items, the nether-side portal search
>       is 16 blocks, flowing lava pushes, the totem gives Fire Resistance: patches P5 to P9, hooks in
>       {@link ChangeHooks}.</li>
>   <li>Redstone dust's dot and cross ({@link RedstoneDot}, patch P11).</li>
>   <li>Fishing treasure only in open water, lily pads in the junk ({@link Fishing}).</li>
>   <li>1.16's sounds for netherrack, nether bricks, quartz ore, bone blocks, soul sand and nether wart
>       ({@link BlockSounds}).</li>
>   <li>The low-impact rest of the 2026-11-16 audit: patches P12 to P25 with their hooks in {@link SmallHooks},
>       and {@link SmallChanges} and {@link SpawnCosts} through events.</li>
> </ul>
> 1.16's nether-tab advancements all belong to a stream (see {@code docs/streams/changes.md}); vanilla's own
> nether advancements did not change in 1.16, so none is added here.

### `Fishing`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/Fishing.java`

> 1.16's fishing (20w12a, 20w13a): treasure comes only from open water, and lily pads are junk, not treasure.
>
> <p>1.16.5's {@code FishingBobberEntity} keeps an {@code openWater} flag: true while nothing bites, and while a
> fish is on its way or nibbling it stays true only if the bobber has not been out of water for 10 ticks and
> every layer from 1 below to 2 above the bobber, 5 by 5 around it, is all water sources without collision
> ("inside") or all air and lily pads ("above"), with no inside layer over an above one. The treasure entry of
> {@code gameplay/fishing} has the {@code in_open_water} condition. Here the flag is worked out each tick after
> the hook's own tick, for every hook in a server world, and the condition reads it.

### `HoeTool`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/HoeTool.java`

> 1.16's hoe: a real tool ({@code HoeItem extends ToolItem}) whose blocks are leaves, hay bales, nether and
> warped wart blocks, dried kelp blocks, targets, shroomlights and sponges (1.16.5's {@code DIGGABLES},
> today's {@code #mineable/hoe} for the blocks 1.12.2 has).
>
> <ul>
>   <li><b>Harvest tool</b>: those blocks get {@code setHarvestLevel("hoe", 0)} (none of them needs a tool to
>       drop, so drops are unchanged), and every hoe gets the {@code hoe} tool class at its material's
>       level, so other mods' "right tool" checks see it. Our own target, warped wart block and shroomlight
>       are registered with it already; Update Aquatic's dried kelp block is found by name. Modded leaves
>       (any {@link BlockLeaves}) get it too, as today's {@code #leaves} tag carries them, but a block that
>       already names a tool keeps it.</li>
>   <li><b>Speed</b>: on those blocks a hoe digs at its material's efficiency (wood 2, stone 4, iron 6,
>       diamond 8, gold 12), plus Efficiency's {@code level² + 1}, as any 1.16 tool. 1.12.2's
>       {@link ItemHoe} digs at 1 everywhere, so the dig speed event multiplies the hand speed vanilla
>       already worked out (haste, fatigue, water and air included) by that.</li>
>   <li><b>Durability</b>: {@code ToolItem.mineBlock} takes 1 for any block that does not break instantly,
>       and {@code hurtEnemy} takes 2 per hit; 1.12.2's hoe takes nothing for blocks and 1 for a hit. The
>       missing amounts are taken here. A hoe class of another mod that writes its own mining or hitting
>       code is left alone.</li>
> </ul>
> No vanilla class is replaced or patched.

### `LavaVision`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/LavaVision.java`

> How far you see in lava: today's {@code LavaFogEnvironment} (1.16 brought it in with 3 blocks for Fire
> Resistance; current Java has 5).
>
> <p>Linear fog, from {@link #start} to {@link #end} blocks: a spectator sees from -8 to half the render
> distance, Fire Resistance 0 to 5, anyone else 0.25 to 1. 1.12.2 used exponential fog of density 2 for
> everyone. Kept out of the client package so the numbers can be tested on a server; the client's fog event
> is {@code changes.client.LavaFog}.

### `MoreFixes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/MoreFixes.java`

> 1.16's medium fixes to 1.12.2 things, through events and registry entries: parrots imitating the new nether mobs,
> snow golem shearing, creative buckets, facing the bed after respawning and curses kept on grid repair.

### `RedstoneDot`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/RedstoneDot.java`

> 1.16's redstone dot and cross (20w18a, 20w21a).
>
> <p>In 1.16 an unconnected redstone wire is a cross, which powers all four sides (1.12.2's lone dot does
> the same); using it makes a dot, which powers only the block below; using the dot makes a cross again. Any
> redstone wire powers a side exactly when it points into it ({@code getSignal}: the side's connection, with
> a lone connection drawn as a line through), so corners and T-junctions now power the blocks they point into.
>
> <p>1.12.2's wire keeps all 16 metadata values for power, so the dot is this block: a
> {@code BlockRedstoneWire} of its own, which exists only while unconnected. It turns back into vanilla's wire
> when it is used, when anything connects to it, or when the setting is off. Vanilla's wire stays
> {@code minecraft:redstone_wire}, so no world, contraption or mod sees anything but power changes.
>
> <p>The sides rule and the cross drawing are patch P11 ({@code ChangeHooks.weakPower}, {@code actualState}).

### `SmallChanges`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/SmallChanges.java`

> 1.16's smaller changes that need no patch: dispensers, the enderman's blocks, piston hardness, the vine's
> sound, burning projectiles and TNT, and the End platform. Patches P12 to P25 and their hooks
> ({@link SmallHooks}) do the rest.

### `SmallFixes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/SmallFixes.java`

> 1.16's small fixes to 1.12.2 things that events reach: Levitation and the elytra, sneaking and mounting,
> throwables and plants, blackstone on the anvil, and mushrooms on maps.

### `SmallHooks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/SmallHooks.java`

> The hooks of patches P12 to P25 ({@code asm.SmallChangesTransformer}, docs/PATCHES.md): 1.16's smaller
> behavior changes where vanilla 1.12.2 code calls in. Each reads its setting on every call, so a change switched
> off in the settings screen is vanilla's code again at once.

### `SpawnCosts`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/SpawnCosts.java`

> 1.16.2's spawn costs (20w28a): soul sand valleys and warped forests give some of their mobs a charge, and a natural
> spawn is refused when the potential energy it would add to the charges already around exceeds its budget.
>
> <ul>
>   <li>Soul sand valley: skeletons, ghasts, endermen and striders, charge 0.7, budget 0.15.</li>
>   <li>Warped forest: endermen, charge 1.0, budget 0.12.</li>
> </ul>
> As 1.16.5's {@code WorldEntitySpawner}: once per spawn pass the charges of every loaded mob that may despawn (and is
> riding nothing), each by the biome it stands in; each natural spawn attempt sums {@code charge / distance} over
> them, times its own charge; a spawned mob adds its charge for the rest of the pass. Spawners, eggs and commands
> pay nothing, as in 1.16.

### `VanillaAdvancements`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/VanillaAdvancements.java`

> 1.16's edits to vanilla advancements, made on the loaded advancements as Trails &amp; Tales Backport adds the camel to
> Two by Two: 1.12.2 cannot replace another namespace's advancement file, so after each load (the server's start,
> {@code /reload}) the loaded advancement objects get the criteria (their two final fields, by reflection), and the
> online players' progress is read again. Criteria other backports add the same way are kept.
>
> <ul>
>   <li><i>Two by Two</i> ({@code husbandry/bred_all_animals}): 1.16's donkey and mule (1.16-pre1), hoglin (20w12a) and
>       strider (20w20a), by 1.16's criterion names.</li>
>   <li><i>Stone Age</i> ({@code story/mine_stone}): {@code #stone_tool_materials} in 1.16 (20w20a), so blackstone
>       counts as cobblestone (one more criterion, either one doing).</li>
>   <li><i>Serious Dedication</i>: 1.16 took {@code husbandry/break_diamond_hoe} out for the netherite hoe's
>       ({@code retrofuturenetherupdate:husbandry/obtain_netherite_hoe}), so the old one is removed.</li>
> </ul>
> Monster Hunter and Monsters Hunted are Backport Core's ({@code advancement.MonsterHunter}, Core 1.5.0): this mod
> gives it 1.16.5's four new hostile mobs ({@link #monsterHunter}).

## com.canoestudio.retrofuturenetherupdate.changes.client

### `CaveMood`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/client/CaveMood.java`

> 1.16's cave mood ({@code MoodSoundAmbience.LEGACY_CAVE_SETTINGS}, every overworld and End biome): darkness around
> the player builds up a mood, and at its full the cave sound plays from beyond the dark spot. It replaces 1.12.2's
> {@code WorldClient.playMoodSoundAndCheckLight}, which plays the sound at random dark spots every 5 to 15 minutes;
> that one is held off by keeping its timer above zero.
>
> <p>In the nether biomes, while stream M's ambience runs, their own mood sounds play instead (as in 1.16) and this
> stays out of the way.

### `ChangesClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/client/ChangesClient.java`

> Client side of stream C: the lava fog of {@link LavaVision}, and the cave mood ({@link CaveMood}).
>
> <p>1.12.2's {@code EntityRenderer.setupFog} asks Forge's fog density event before anything else; for a
> camera in lava this sets linear fog itself and cancels the event, so vanilla's exponential lava fog is
> skipped. As in 1.16 and later, lava's fog comes before Blindness's.

## com.canoestudio.retrofuturenetherupdate.client

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturenetherupdate/client/ClientSetup.java`

> Client-only setup. A dedicated server never loads this class: the mod class reaches it through a
> no-argument call, which names no client type.
>
> <ul>
>   <li>A model for every item model request in {@link Content#itemModels()} - by exact name, never by
>       walking the model registry's keys, which some performance mods bake lazily.</li>
>   <li>One model name per multipart block ({@link Content#multipart}).</li>
>   <li>Properties a block's blockstate file leaves out ({@link Content#ignoredProperties}), such as a
>       fence gate's {@code powered} or a leaf-like block's decay flags.</li>
> </ul>
> Streams with renderers of their own register them from a {@code client} class of their own package,
> called from {@link #init()}.

## com.canoestudio.retrofuturenetherupdate.common

### `AngerGameRules`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/AngerGameRules.java`

> 1.16's two anger game rules (20w11a and 20w12a), {@code forgiveDeadPlayers} (on) and {@code universalAnger}
> (off), added to every world that lacks them when it loads, so {@code /gamerule} lists and sets them.
>
> <p>Every stream reads them through here: with the setting {@code mobs.angerGameRules} off, or in a world not
> loaded on this server yet, each acts as its 1.16 default.

### `Content`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Content.java`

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

### `FutureMcPairs`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/FutureMcPairs.java`

> Stream Fm: this mod's entries in Backport Core's tables for the other mod that adds some of 1.16's blocks
> ({@code futuremc}, 0.2.21), so a world can move over and duplicates stay out of sight (Rule 3). Quiet compat: no
> user-facing text names that mod.
>
> <h2>What it registers in a game</h2>
> Read from its jar and from a world it was installed in: {@code ancient_debris}, {@code chain}, {@code
> netherite_block}, {@code soul_soil}, {@code soul_fire_lantern}, {@code soul_fire_torch}, the netherite items and
> {@code record_pigstep}. Its blackstone set and nether gold ore register only in a development game. It also adds
> Village &amp; Pillage's lantern, smithing table and stone brick walls, which this mod copies when that mod is absent
> ({@code owned}); those copies pair with its blocks too.
>
> <ul>
>   <li>Blocks and items of the same names stand in for theirs. {@code soul_fire_lantern} is our {@code
>       soul_lantern}, {@code soul_fire_torch} our {@code soul_torch} (both 1.12.2 torches, same facings) and {@code
>       record_pigstep} our {@code music_disc_pigstep}.</li>
>   <li>Their metadata meanings are in {@code migration/futuremc_states.json} ({@code tools/futuremc/states.py}).</li>
>   <li>With both installed, {@code compat.duplicates} picks which blocks and items stay visible.</li>
>   <li>Ancient debris: only the visible one generates (theirs has its own world generator, which is taken out
>       when ours is kept), and the hidden debris smelts into the visible scrap, so debris already in a world
>       stays useful.</li>
> </ul>

### `LootFunctions`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/LootFunctions.java`

> The loot functions this mod's tables share (piglin bartering, stream P; bastion and ruined portal chests, stream
> X). A 1.12.2 table that names an item nobody registers fails as a whole, so an entry names a vanilla stand-in and
> these turn it into the real thing when the table is rolled. Registered once, by whichever stream asks first.
>
> <ul>
>   <li>{@code retrofuturenetherupdate:set_item}: the first registered of {@code items} (or the one {@code item}), with
>       {@code data}; count and tags kept. None registered: the stack is empty.</li>
>   <li>{@code retrofuturenetherupdate:enchant_randomly}: vanilla's {@code enchant_randomly} over the registered ones of
>       {@code enchantments}, named by registry name (a book becomes an enchanted book). None registered: unchanged.</li>
> </ul>

### `NetherWoodRecipe`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/NetherWoodRecipe.java`

> Recipe type {@code retrofuturenetherupdate:nether_wood_shaped}: a shaped recipe that only matches a grid with at
> least one of this mod's items in it.
>
> <p>The "nether_wood_" copies of vanilla's wooden recipes take any planks, so 1.16's mixed planks work (three
> crimson and three oak make a bookshelf). Vanilla's own recipe already covers a grid of only 1.12.2 planks, and
> a mod that gives each wood its own bookshelf or chest narrows vanilla's recipe to oak and adds one per wood.
> Matching those grids too, a copy listed before that mod's recipes took them over: spruce planks and books made
> a vanilla bookshelf instead of that mod's spruce one. Declared in {@code recipes/_factories.json}.

### `Owners`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Owners.java`

> Lookups by registry name for things other mods of the family own, and for other streams' items.
>
> <h2>The rule</h2>
> The mod that shipped a block first owns it (Rule 1). Nothing 1.16 added belongs to another family
> mod, so this mod never registers copies; it only <i>uses</i> older mods' things (Village &amp;
> Pillage's smithing table, campfire recipes, crossbow, composter, loom, blue ice) when they are
> installed. The ownership table itself is Backport Core's ({@code ownership.BlockOwnership}); this
> class is the small by-name layer that never links against another mod's classes.

### `Smelting`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Smelting.java`

> Furnace recipes from {@code assets/retrofuturenetherupdate/smelting.json}, which the generators write from
> 1.16's smelting recipes (1.12.2's JSON recipes cannot smelt).
>
> <pre>    {"stone": [{"input": "retrofuturenetherupdate:polished_blackstone_bricks", "output": "...", "xp": 0.1}]}</pre>
>
> <p>One section per stream, merged by {@code tools/assets.py merge_smelting}. An entry whose input or
> output does not exist (its stream is off) is skipped. Blast furnaces and smokers that read furnace
> recipes (Village &amp; Pillage's) pick these up on their own.

### `Sounds`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Sounds.java`

> Sound events and block sound types, for every stream.
>
> <h2>Why events are made early</h2>
> Forge fires the block registry event before the sound event one, but a {@link SoundType} needs its
> events when the block is built. So {@link #event} makes the event object at once (it is only a name)
> and keeps it; every event made is registered when the sound registry event comes. A stream asks for
> events from its block registry handler, or from a static field, and never registers them itself.
>
> <p>The sound files and {@code sounds.json} entries come from the stream's generator
> ({@code tools/assets.py copy_sound}), under this mod's id with the vanilla event names.

### `StreamCondition`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/StreamCondition.java`

> Recipe condition {@code retrofuturenetherupdate:items}: true when every item named exists.
>
> <pre>    "conditions": [{"type": "retrofuturenetherupdate:items", "items": ["retrofuturenetherupdate:blackstone"]}]</pre>
>
> <p>Every recipe the generators write carries it, listing each of this mod's items the recipe uses or
> makes. A stream switched off registers nothing, so its recipes, and other streams' recipes that use its
> items, are skipped quietly instead of failing to parse. Declared in {@code recipes/_factories.json}.

### `Triggers`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Triggers.java`

> One advancement criterion for everything 1.12.2 has no criterion for.
>
> <p>1.16's advancements test things 1.12.2's criteria cannot express (charging a respawn anchor,
> bartering, riding a strider over lava). Each stream names its moments with a string and calls
> {@link #fire(EntityPlayer, String)} when one happens; the advancement JSON asks for it:
>
> <pre>
>   "criteria": {"charged": {"trigger": "retrofuturenetherupdate:event",
>                            "conditions": {"event": "charge_respawn_anchor_max"}}}
> </pre>
>
> <p>Registered through vanilla's own trigger table, which is private in 1.12.2, so it is reached by
> reflection (never a patch).

无类级注释：`GuiHandler`

## com.canoestudio.retrofuturenetherupdate.common.shape

### `BlockNetherSlab`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/shape/BlockNetherSlab.java`

> A 1.16 slab in 1.12.2's two-block form, the family's way (Village &amp; Pillage's building slabs).
>
> <h2>Two blocks per slab</h2>
> 1.12.2 has no "type=double" slab state: a slab and the full block two of them make are separate
> blocks, and {@link net.minecraft.item.ItemSlab} swaps one for the other when a second slab is placed
> on the first. So each slab registers {@link Half} and {@link Double}; the double has no item of its own
> and drops two halves, as vanilla's do.
>
> <h2>The one-value variant</h2>
> {@link BlockSlab} insists on a variant property (how vanilla packs eight stone slabs into one block,
> compared by {@code ItemSlab} before merging). These are one block each, so the property has a single
> value, hidden from the blockstate files with {@code Content.ignore}.
>
> <p>{@link #isDouble()} is answered by the subclass rather than a field, because {@code BlockSlab}'s
> constructor calls it before any field of this class is assigned.
>
> <h2>Flammable wood slabs</h2>
> Strength, sound and map color come from the block the slab is made of. Fire behavior is the caller's
> ({@code Blocks.FIRE.setFireInfo}); nether woods never burn, so they set none.

### `Shapes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/shape/Shapes.java`

> Vanilla's block shapes with their constructors opened, for every stream's building blocks.
>
> <p>Vanilla's stairs, walls, buttons, plates and pillars already do everything 1.16's do (corners,
> connections, redstone, axis placement); 1.12.2 only hides their constructors or ties them to one
> material. Nothing here changes how they behave.
>
> <h2>Strength</h2>
> Every {@code resistance} here is 1.16's blast resistance, as the wiki and 1.16's code give it. 1.12.2's
> {@code setResistance} stores its argument tripled and explosions read it divided by five, so
> {@link #strength} passes {@code blast * 5 / 3} to land on the same number.

## com.canoestudio.retrofuturenetherupdate.fungus

### `BlockNetherPlant`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/BlockNetherPlant.java`

> The small nether plants: crimson and warped fungi, crimson and warped roots, nether sprouts.
>
> <p>All grow on nylium, soul soil, mycelium and 1.12.2's dirt blocks (1.16's {@code mayPlaceOn}). Roots and
> sprouts are replaceable like grass and fireproof (1.16's {@code REPLACEABLE_FIREPROOF_PLANT}); sprouts drop
> only with shears. A fungus grows into a huge fungus with bone meal, 40% of the time, but only on its own
> nylium ({@link HugeFungus}).

### `BlockNetherVines`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/BlockNetherVines.java`

> Weeping vines (growing down from a ceiling) and twisting vines (growing up from a floor), each a head
> block (the growing tip, with an age) over body blocks, as 1.16's {@code AbstractTopPlantBlock} and
> {@code AbstractBodyPlantBlock}.
>
> <h2>Age in 16 steps</h2>
> 1.16's tip has ages 0-25 and grows while below 25; 1.12.2 has 16 metadata values. The tip's age runs 0-15
> and a new tip takes the next age 15 times in 25, which keeps the expected length of a vine 1.16's, as
> Update Aquatic's kelp does.
>
> <h2>Rules</h2>
> Growth 10% per random tick into air; bone meal grows a run of tips (1.16's {@code 0.826} chain); a vine
> needs its own vine or a solid face behind it and breaks when that goes; a tip with vine beyond it becomes
> body and a body with nothing beyond becomes a tip. Climbable. Drops itself with shears or Silk Touch,
> otherwise a third of the time (more with Fortune). <b>Now:</b> shears on the tip stop its growth.

### `BlockNylium`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/BlockNylium.java`

> Crimson or warped nylium: netherrack with a fungal top.
>
> <p>1.16's {@code NyliumBlock}: a random tick turns it back to netherrack when the block above stops all
> light; it drops netherrack, or itself with Silk Touch. Bone meal grows the forest's plants around it
> ({@link NetherVegetation}): crimson roots and fungi on crimson, warped roots, fungi and sprouts on warped,
> with a one-in-eight chance of twisting vines.

### `FungusContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/FungusContent.java`

> Stream F: crimson and warped nylium, fungi, roots, sprouts, weeping and twisting vines, the warped wart
> block, shroomlight, and both nether wood sets.
>
> <p>Numbers from 1.16.5's {@code Blocks}: stems and hyphae 2, planks, slabs, stairs, fences and gates 2/3,
> doors and trapdoors 3, signs 1, plates and buttons 0.5, nylium 0.4, wart blocks and shroomlight 1. The woods
> use {@code Material.WOOD} so axes, fences and every wood check treat them as wood, but they are never given
> fire spread, never burn, and are not furnace fuel (1.16's {@code NETHER_WOOD}).

### `HugeFungus`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/HugeFungus.java`

> Huge crimson and warped fungi: 1.16.5's {@code HugeFungusFeature}, step for step.
>
> <p>A stem 4-13 tall (doubled one time in twelve), a hat of wart blocks with shroomlights in it, and for
> crimson, weeping vines hanging from the hat. "Planted" fungi (grown with bone meal) push through plants
> and break what is in the way; generated ones (stream V's forests) can be thick (3x3 stems, 6%) and never
> grow past the top of the world.

### `NetherSigns`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/NetherSigns.java`

> Crimson and warped signs, built the family's way (Village &amp; Pillage's wood signs).
>
> <ul>
>   <li>The blocks extend vanilla's standing and wall signs, so placement, popping off, rotation and the
>       outline behave as an oak sign's; they drop and are picked as their own item.</li>
>   <li>The tile is vanilla's sign under its own registry name ({@link Tile}): everything that works on signs
>       checks {@code instanceof TileEntitySign} (the editing screen and its packets, commands in sign text,
>       other mods' tools). The separate class exists only so a renderer can draw the right wood.</li>
>   <li>The item is vanilla's {@link ItemSign} with its two blocks swapped. Stacks to 16.</li>
> </ul>
> Hardness 1, wood sounds; unlike oak signs these never burn (nether wood).

### `NetherVegetation`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/NetherVegetation.java`

> The crimson and warped forests' small growth, from 1.16.5's features: {@code NetherVegetationFeature} (roots,
> fungi, sprouts scattered over nylium), {@code TwistingVineFeature} and the vine columns. Bone meal on nylium
> uses them now; stream V's forests will place them in generation.

### `OakRecipes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/OakRecipes.java`

> Keeps vanilla's oak-only wooden recipes from taking nether planks.
>
> <p>Forge turns every vanilla recipe that takes "planks of any kind" into one that takes the
> {@code plankWood} ore name, which these planks have (so sticks, crafting tables, chests and wooden tools
> take them, as in 1.16). But some of those recipes make an oak thing that 1.16 gives a crimson and warped
> version of: a sign, a trapdoor, a button. Vanilla's recipes come first, so crimson planks would make oak
> signs. Those few recipes are narrowed in place, keeping their names and recipe-book unlocks, the way
> Village &amp; Pillage narrows the sign recipe for its own woods: every slot that takes nether planks gets
> the same ingredient without them.

无类级注释：`NetherWood`

## com.canoestudio.retrofuturenetherupdate.fungus.client

### `NetherSignRenderer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/client/NetherSignRenderer.java`

> Draws crimson and warped signs with their 1.16 textures.
>
> <p>Vanilla's sign renderer decides whether a sign is standing by comparing its block to
> {@code Blocks.STANDING_SIGN}, so it would draw these as wall signs floating where the post should be. This
> is the family's renderer (Village &amp; Pillage's): vanilla's with that comparison made an {@code instanceof}
> and the texture read from the block's wood, and the editing screen's own wall rotation undone for a
> standing sign.

无类级注释：`FungusClient`

## com.canoestudio.retrofuturenetherupdate.hoglin

### `EntityHoglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/EntityHoglin.java`

> The hoglin: 1.16.5's {@code HoglinEntity} and {@code HoglinTasks}, with the brain's activities as 1.12.2 AI
> tasks.
>
> <ul>
>   <li>40 health, speed 0.3, knockback resistance 0.6, attack 6 (a baby's 0.5); 5 experience (3 for a baby);
>       one in five spawns is a baby.</li>
>   <li><b>Fights</b> the nearest player it can see (16 blocks), hits every 40 ticks and throws them
>       ({@link Flinging}); hurt, it fights back and so do the adult hoglins that can see it.</li>
>   <li><b>Repellents</b>: within 8 blocks (4 up or down) of a warped fungus, a respawn anchor or a nether
>       portal it will not pick a fight and walks away from it.</li>
>   <li><b>Retreats</b> for 5-20 s from piglins when they outnumber the adult hoglins about, and a baby retreats
>       from whatever hurt it.</li>
>   <li>Breeds with crimson fungus; babies follow adults; can be leashed; despawns like a monster unless kept.</li>
>   <li>Outside the nether it shakes and after 15 s becomes a zoglin, with 10 s of Nausea.</li>
>   <li>Drops porkchops (cooked if burning) and leather.</li>
> </ul>

### `EntityZoglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/EntityZoglin.java`

> The zoglin: a zombified hoglin. 1.16.5's {@code ZoglinEntity}.
>
> <p>40 health, speed 0.3, knockback resistance 0.6, attack 6 (a baby, from a baby hoglin, is half the size and
> bites for 0.5); undead; attacks every living thing it can see within 16 blocks but
> creepers and other zoglins (and players in creative or spectator), every 40 ticks, throwing what it hits like
> a hoglin. Does not burn in daylight. Drops rotten flesh.

### `Flinging`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/Flinging.java`

> Hoglins' and zoglins' attack: 1.16.5's {@code IFlinging}.
>
> <p>An adult hits for half its attack damage plus a random part of it (6 gives 3-8), and throws the target:
> sideways by {@code (knockback - target's knockback resistance) * (0.2..0.7)}, turned off the line between them
> by a whole number from -10 to 10 that the game reads as radians (so in practice any direction, as in current
> Java), and up by up to half of it. 1.12.2 has no attack-knockback attribute; hoglins' and
> zoglins' is 1.

### `HoglinContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/HoglinContent.java`

> Stream H: hoglins and zoglins. Entity ids 10 (hoglin) and 11 (zoglin); spawn eggs in 1.16's colors.
>
> <p>1.16 spawns hoglins only in crimson forests (stream V registers that spawn with the biome), as vanilla does.

## com.canoestudio.retrofuturenetherupdate.hoglin.client

### `HoglinClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/client/HoglinClient.java`

> Client side of stream H: renderers for hoglins (shaking while they turn into zoglins) and zoglins, their babies
> drawn with 26.1's models while {@code NetherBabies} says so.

### `ModelBoar`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/client/ModelBoar.java`

> The hoglin's and zoglin's model: 1.16.5's {@code BoarModel}, the same boxes, pivots and texture offsets
> (128x64), written for 1.12.2's model classes.
>
> <p>Animation as 1.16's {@code setupAnim}: the ears flap with the walk, the head follows the look and swings up
> through its attack (10 ticks), the legs swing in pairs. Babies are drawn as 1.16's {@code AgeableModel(true, 8, 6,
> 1.9, 2, 24)}: the head at 1.5/1.9 scale lifted 8 and moved 6 forward, the body at half scale.

## com.canoestudio.retrofuturenetherupdate.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturenetherupdate/lookfeel/LookAndFeel.java`

> Stream Lf: 1.16's look and feel, the changes 1.16 made beyond its content. Backport Core owns every piece that
> only one version can have at a time and shows the newest installed version's. Since Backport Core 1.4.7 Core
> also owns 1.16's own pieces that are not tied to this mod's content (its {@code presentation.versions.Look116}:
> Entity Distance, Distortion Effects, FOV Effects and their patches, F3 + F4 and F3 + N, the F3 text, the
> Create New World redirect, the title and startup logos, the button, check box and Accessibility textures, the
> multiplayer warning, the splashes and vanilla's text as 1.16.5 words it), so a later backport installed alone
> still has them. What stays here:
>
> <ul>
>   <li>the declarations that 1.16, 1.16.2 and 1.16.4 are installed;</li>
>   <li>1.16 (20w14a): the nether panorama and 1.16.5's {@code panorama_overlay.png} (a clear pixel: the title
>       screen has no gradient over the panorama from 1.16 on);</li>
>   <li>the music (stream Mu's {@code music.MusicContent}).</li>
> </ul>
> The world-loading screen ("Reading world data") comes from Core's table for 1.16.

## com.canoestudio.retrofuturenetherupdate.mobs

### `Anger`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/Anger.java`

> A zombified piglin's anger: 1.16's {@code IAngerable} state plus {@code ZombifiedPiglinEntity}'s two timers,
> kept as a capability on vanilla's {@code EntityPigZombie} and saved with it (as 1.16's {@code AngerTime} and
> {@code AngryAt}).
>
> <p>The rules that change it are in {@link ZombifiedPiglins}; this class only holds and saves the numbers.

### `Endermen`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/Endermen.java`

> 1.16's enderman, from 1.16.5's {@code EndermanEntity}, on its own: other backports' later enderman rules stack
> on top of these.
>
> <ul>
>   <li>20w22a: {@code requiresCustomPersistence} is true while it holds a block, so it never despawns with one
>       (asked through patch P10's {@code despawnEntity} guard, {@code ChangeHooks.keepRider}).</li>
>   <li>20w22a: a wither skull is an {@code IndirectEntityDamageSource} in 1.16, so the enderman dodges it
>       (64 tries to teleport, as for arrows); 1.12.2's skull hits with plain mob damage. The skull still
>       explodes where it is.</li>
>   <li>20w19a: any harm no mob caused (magma blocks, fire, cactus, falling) teleports it away 9 times in 10;
>       1.12.2 does so only for harm armor cannot block.</li>
>   <li>1.16.2: it places its block only on a full collision cube that is not bedrock, and never where an entity
>       (an item frame, say) is. Its {@code PlaceBlockGoal} replaces 1.12.2's {@code AIPlaceBlock}, which on
>       Forge 2847 also never places at all (it places only when the place event is cancelled).</li>
> </ul>

### `HurtByTargetGoal`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/HurtByTargetGoal.java`

> 1.16.5's {@code HurtByTargetGoal(mob).setAlertOthers()}: fight back at whatever hurt it, and set every mob of
> its kind within follow range (10 up and down) that has no target on it too.
>
> <p>1.12.2's {@code EntityAIHurtByTarget} is the same but for one thing: it only fights back at an attacker it
> can see. 1.16 fights back unseen ({@code HURT_BY_TARGETING.allowUnseeable()}); keeping the target afterwards
> still needs sight now and then (300 ticks of memory), as in both.

### `MobsContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/MobsContent.java`

> Stream Z: zombie pigmen become 1.16's zombified piglins and stay the same entity.
>
> <p>Vanilla's {@code minecraft:zombie_pigman} keeps its id, class, loot table (already 1.16's) and spawn egg, so
> every world, spawner and other mod that names it keeps working. What changes:
> <ul>
>   <li>the name, through 1.12.2's own key {@code entity.PigZombie.name} in this mod's {@code en_us.lang};</li>
>   <li>the model and texture (client, {@code mobs.client});</li>
>   <li>the sounds (patch P1 answers the sound getters with the events below);</li>
>   <li>1.16's anger rules ({@link Anger}, {@link ZombifiedPiglins}, {@link HurtByTargetGoal}), set up when a
>       pigman joins a world, with patch P1 switching 1.12.2's own anger code off.</li>
> </ul>

### `NeutralMobs`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/NeutralMobs.java`

> 1.16's neutral mob anger ({@code IAngerable}, 20w12a and 20w13a) for the four 1.12.2 mobs that have it:
> wolves, endermen, polar bears and iron golems. Zombified piglins have their own ({@link ZombifiedPiglins});
> Buzzy Bees Backport's bee keeps its own anger and is only told to forgive.
>
> <ul>
>   <li>Each keeps 1.16's {@code AngerTime} and {@code AngryAt} ({@link Anger}, saved with it).</li>
>   <li>Each tick ({@code updatePersistentAnger(world, true)}): a new target starts 20-39 s of anger at it; the
>       timer runs only while the target is not a player; anger at a mob ends once that mob is gone.</li>
>   <li>Wolves, polar bears and iron golems take back a player they are angry at (1 in 10 ticks, needs sight),
>       as 1.16's {@code NearestAttackableTargetGoal(..., this::isAngryAt)}. An untamed wolf looks angry exactly
>       while it is.</li>
>   <li>A player dying calms every one of them angry at that player within 32 blocks (10 up and down):
>       {@code forgiveDeadPlayers}, on in 1.16 by default. Bees too: 1.16's bee is an {@code IAngerable}.</li>
> </ul>
> Both game rules are 1.16's ({@code common.AngerGameRules}): {@code forgiveDeadPlayers} gates the forgiving;
> {@code universalAnger} makes a player's hit a 20-39 s anger at every player ({@link ResetAngerGoal}, and patch P24
> keeping 1.12.2's {@code EntityAIHurtByTarget} out of it).

### `PigLightning`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/PigLightning.java`

> 1.16.5's {@code PigEntity.thunderHit}: the zombified piglin keeps the pig's age (a baby pig makes a baby) and never
> despawns, and on Peaceful the pig only takes the lightning's harm, as any mob does.

### `PigmanHooks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/PigmanHooks.java`

> What patch P1 ({@code asm.PigZombieTransformer}) calls from vanilla's {@code EntityPigZombie}. Every patched
> method first asks {@link #active()}; false (stream Z off, or before pre-init) runs vanilla's own code.
>
> <p>Called from Minecraft's class by name: keep the names and descriptors as the transformer writes them.

### `ResetAngerGoal`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/ResetAngerGoal.java`

> 1.16.5's {@code ResetAngerGoal}: with {@code universalAnger} on, a mob a player hits forgets whoever it was angry
> at and is angry at every player for 20-39 s ({@code forgetCurrentTargetAndRefreshUniversalAnger}); with the alarm,
> so is every mob of its kind within follow range (10 up and down). The nearest player it can see is then taken
> by its angry-at-player task, which makes that player its one target again.
>
> <p>A target task without mutex bits, as 1.16's has no flags. Does nothing while the game rule is off.

### `WitherSkeletons`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/WitherSkeletons.java`

> 1.16.5's {@code WitherSkeletonEntity.registerGoals}: {@code NearestAttackableTargetGoal<>(this,
> AbstractPiglinEntity.class, true)} at priority 3, after the player (2) and with the iron golem. Piglins and brutes
> already treat wither skeletons as their nemesis.
>
> <p>Stream P's piglin class is found through the entity registry (the base class of its piglin), so this stream
> never links against it; with piglins off there is nothing to target.

### `ZombifiedPiglins`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/ZombifiedPiglins.java`

> 1.16.5's {@code ZombifiedPiglinEntity} anger rules, for vanilla's {@code EntityPigZombie}, through events.
>
> <ul>
>   <li><b>Joining a world</b>: 1.12.2's two target tasks (angry at the nearest player) give way to 1.16's:
>       {@link HurtByTargetGoal} with the alarm, and the nearest player it is angry at (1 in 10 ticks, needs
>       sight). Lava costs 8 to path through. Never from inside a goal: the list being changed is this new
>       entity's, which nothing is iterating.</li>
>   <li><b>Each tick</b> ({@code customServerAiStep}): the first angry grunt; taking a new target starts 20-39
>       s of anger at it; the timer runs only while the target is not a player, so a pigman forgets 20-39 s
>       after losing sight of you; anger at a mob ends when that mob is gone; while it has a target it raises
>       the alarm every 4-6 s when it can see the target. While angry, its death counts as a player kill.</li>
>   <li><b>Taking a target</b> ({@code setTarget}): the first grunt comes 0-1 s later.</li>
>   <li><b>A player dying</b> calms every pigman angry at them within 32 (10 up and down):
>       {@code forgiveDeadPlayers}, on by default in 1.16.</li>
>   <li><b>Spawning</b>: never on a nether wart block.</li>
> </ul>
> Speed while angry, the sounds and the sleeping check are vanilla's own code reading {@link Anger} through
> patch P1.

## com.canoestudio.retrofuturenetherupdate.mobs.client

### `MobsClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/client/MobsClient.java`

> Client side of stream Z: vanilla's zombie pigman drawn as 1.16's zombified piglin. Only the renderer is
> replaced (Forge's entity renderer registry puts it in place of vanilla's {@code RenderPigZombie}); the entity
> is untouched.

### `ModelZombifiedPiglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/client/ModelZombifiedPiglin.java`

> 1.16.5's {@code PiglinModel} as {@code PiglinRenderer} builds it for the zombified piglin: the player model
> (64x64, sleeves, trouser legs and jacket) with the piglin's wide head, snout, tusks and ears, its left ear
> gone, and the zombie's raised arms ({@code ModelHelper.animateZombieArms}, the same as 1.12.2's
> {@code ModelZombie}) when aggressive.

## com.canoestudio.retrofuturenetherupdate.music

### `ItemMusicDisc`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/ItemMusicDisc.java`

> A 1.16 music disc on 1.12.2's own record item, so the jukebox, the "Now Playing" line and the tooltip all work as
> vanilla's. 1.16's {@code MusicDiscItem} adds the comparator signal, which 1.12.2 works out from the item id; patch
> P2 ({@code asm.JukeboxTransformer}) reads it from here.
>
> <p>The description line is {@code item.record.<name>.desc}, as 1.12.2's records.

### `MusicChoice`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicChoice.java`

> Which music the game asks for: 1.16.5's {@code Minecraft.getSituationalMusic}, {@code BackgroundMusicTracks} and
> the nether biomes' {@code backgroundMusic}, in one place.
>
> <p>This is the music-choosing logic of the mod and nothing else: it reads no game state (the client fills in the
> situation) and plays nothing ({@link MusicPlayer} does). The family's presentation plan moves the music pool and
> the shared music hooks into Backport Core later; this class is the part that moves. Its API:
> <ul>
>   <li>{@link Track}: what a situation asks for (1.16's {@code BackgroundMusicSelector}).</li>
>   <li>{@link #MENU}, {@link #CREDITS}: the two situations outside a world.</li>
>   <li>{@link #inWorld}: the rules inside a world.</li>
>   <li>{@link #nether}: a nether biome's track.</li>
> </ul>
>
> <p>Safe on a dedicated server (no client types), so the self-test checks the rules there.

### `MusicContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicContent.java`

> Stream M: the Pigstep disc, 1.16's nether music and the nether biomes' ambience. No entity ids, no packets.
>
> <p>This class is common: it registers the sound events and the disc, and puts Pigstep in nether fortress chests
> until bastions (stream X) exist. Which music plays is {@link MusicChoice}; the playing, and the ambience, are the
> client's ({@code music.client}).

### `MusicHooks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicHooks.java`

> Called from patch P2 ({@code asm.JukeboxTransformer}, see {@code docs/PATCHES.md}): the head of
> {@code BlockJukebox.getComparatorInputOverride}.

### `MusicPlayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicPlayer.java`

> 1.16.5's {@code MusicTicker}: when the next track starts, and when a playing one is cut off.
>
> <p>The game's side (starting and stopping a sound) is a {@link Speaker}, so this runs without a client: the client's
> ticker ({@code music.client.Music116Ticker}) is a speaker over the sound handler, the self-test a fake one.
>
> <p>What changed from 1.12.2's ticker: a different track cuts off the playing one only if it {@link
> MusicChoice.Track#replaceCurrent replaces}; otherwise the playing one finishes and the new one follows after its
> delay. So switching game modes (20w17a) or walking into another nether biome no longer stops the music.

### `NetherAmbience`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/NetherAmbience.java`

> The five nether biomes' ambience, with 1.16.5's numbers ({@code BiomeMaker}'s {@code ambientLoopSound},
> {@code ambientMoodSound} and {@code ambientAdditionsSound}), and the mood arithmetic of 1.16.5's
> {@code BiomeSoundHandler}. The client plays them ({@code music.client.BiomeSounds}); this class has no client types.

## com.canoestudio.retrofuturenetherupdate.music.client

### `BiomeSounds`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/client/BiomeSounds.java`

> 1.16.5's {@code BiomeSoundHandler} for the five nether biomes: the biome's sound loop fading in and out over 2 s,
> its additions at 1.11% a tick, and its mood sound after long darkness. One per client player, as in 1.16 (a
> respawn or a new dimension makes a new player, and a new handler).
>
> <p>Other biomes have no 1.16 ambience but the cave mood, which stream C plays ({@code changes.client.CaveMood}).

### `Music116Step`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/client/Music116Step.java`

> 1.16's music choice as Backport Core's "1.16" music step: 1.16.5's {@code Minecraft.getSituationalMusic} with
> Forge 1.12.2's per-dimension music first, the nether biomes' tracks ({@link MusicChoice}), and 1.16's game music
> that no longer cuts off another track (20w17a). Core's ticker (1.16.5's {@code MusicManager}) plays it; this class
> only reads the situation from the client.

### `MusicClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/client/MusicClient.java`

> Client side of stream M: hands 1.16's music choice to Backport Core's music owner ({@link Music116Step}, Core's
> ticker plays it) and runs the nether biomes' ambience ({@link BiomeSounds}).

## com.canoestudio.retrofuturenetherupdate.netherite

### `AncientDebrisGeneration`

`src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/AncientDebrisGeneration.java`

> Ancient debris: 1.16.5's {@code ore_debris_large} and {@code ore_debris_small}, both "no exposed ore"
> features.
>
> <ul>
>   <li>Large: one try per chunk of up to 3, at a depth-average height (16 give or take 8);</li>
>   <li>small: one try of up to 2, anywhere from y 8 to 119.</li>
> </ul>
> 1.16's {@code NoExposedOreFeature}: a random count up to the size, each block offset from the centre by at
> most its index (capped at 7) on each axis, placed only into netherrack, basalt or blackstone and only where
> no face touches air, so debris is never seen until it is dug to. Decoration only.

### `EntityFireproofItem`

`src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/EntityFireproofItem.java`

> A dropped netherite item: it never burns, and it floats up through lava (1.16's {@code fireResistant}
> items).
>
> <p>Fire damage of every kind is ignored (1.16's {@code canBeHurtBy}), and 1.12.2's fire-immune flag skips
> the burning. In lava the item moves as 1.16.5's {@code ItemEntity} does: no gravity, sideways motion slowed to
> 95%, and a slight rise, so it slows down, then floats up; 1.12.2's random bounce of items in lava is undone.
> 1.12.2's fizz in lava is muted, as 1.16 is silent for these. Made by {@link Fireproof#createEntity}, so every drop of
> these items (a player's toss, a death, a broken block) is one of these.

### `Fireproof`

`src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/Fireproof.java`

> Netherite's items: everything here drops as an {@link EntityFireproofItem} (1.16's {@code fireResistant}).
>
> <p>Tools use 1.16's {@code ItemTier.NETHERITE} (level 4, 2031 uses, speed 9, damage bonus 4, enchantability
> 15), which with 1.12.2's own tool classes gives 1.16's numbers: sword 8, pickaxe 6, axe 10 (speed 1.0),
> shovel 6.5. The hoe's attack speed would be 5 in 1.12.2's formula (bonus - 3 + 4) and is put back to 1.16's 4.
> Armor is 1.16's {@code ArmorMaterial.NETHERITE} plus its knockback resistance of 0.1 per piece, which 1.12.2's
> armor material has no field for.

### `NetheriteContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/NetheriteContent.java`

> Stream N: ancient debris, netherite scrap and ingots, the netherite block, netherite tools and armor.
>
> <p>Numbers from 1.16.5: ancient debris 30/1200 and the netherite block 50/1200 (both diamond pickaxe, so
> explosions never break them); the netherite block is a beacon base and the ingot a beacon payment. Upgrades
> from diamond go through the smithing table (Backport Core's {@link SmithingUpgrades}, read by Village &amp;
> Pillage's table, or this mod's identical copy of it when Village &amp; Pillage is absent: {@code owned}).

## com.canoestudio.retrofuturenetherupdate.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturenetherupdate/network/NetworkHandler.java`

> The mod's one network channel.
>
> <h2>Packet ids</h2>
> Each stream owns a block of five ids (see {@code docs/PLAN.md}) and registers its packets here, inside
> its own block, so two streams can never pick the same number and merges stay mechanical:
>
> <pre>
>   0-4   common          25-29 netherite     50-54 music
>   5-9   stone           30-34 hoglins       55-59 changes
>   10-14 blocks          35-39 piglins       60-64 biomes
>   15-19 fungus          40-44 striders      65-69 structures
>   20-24 soul            45-49 mobs
> </pre>
>
> <p>The channel name is short because Forge caps channel names at 20 characters, one fewer than the
> mod id.

## com.canoestudio.retrofuturenetherupdate.owned

### `BlockLantern`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/BlockLantern.java`

> An identical copy of Village &amp; Pillage's lantern (Rule 1), registered only without it: 1.16's bastions hang
> about a hundred of them. 1.14's lantern: a light that stands on a block or hangs under one.
>
> <p>Not a workstation, but 1.14's villages are lit by them - sixty-five across the village
> structures, most of them hanging from beams and porches where a torch has nothing to stand on.
> Placed against the underside of a block it hangs; anywhere else it stands. Like 1.14's, it drops
> when whatever holds it up goes away.

### `BlockSmithingTable`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/BlockSmithingTable.java`

> The smithing table, as Village &amp; Pillage registers it: an identical copy for games without that mod
> (Rule 1). Same single state (metadata 0), wood, hardness 2.5, resistance as Village &amp; Pillage sets it
> ({@code setResistance(hardness * 5)}), wood sounds; right-clicked it opens 1.16's upgrade screen.
>
> <p>Village &amp; Pillage owns this block; with it installed this copy is never registered and its table
> does the upgrades, reading the same Backport Core registry.

### `CenterSupport`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/CenterSupport.java`

> Whether a block holds up the middle of one of its faces, as current Java's {@code canSupportCenter} asks
> for candles and lanterns: the block's shape has to reach that face over the middle two pixels.
>
> <p>1.12.2's face shapes answer that for vanilla blocks, but furniture mods (MrCrayfish's tables among
> them) answer UNDEFINED for every face of a table with a full top. So a block whose face shape says no is
> asked for its collision boxes: one has to reach the face and cover its middle. Forge's {@code isSideSolid}
> is not asked, since it says yes for a hopper's open top.

### `ContainerSmithingTable`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/ContainerSmithingTable.java`

> 1.16's netherite upgrade: a diamond item and a netherite ingot make the netherite item.
>
> <p>Ported from 1.16's {@code SmithingTableContainer}. The result keeps everything the diamond item
> carried - enchantments, name, repair cost - and its damage, because 1.16 copies the whole tag
> across and damage lives in the tag there. In 1.12.2 damage is the metadata, so it is copied
> separately. None of the netherite mods' own tables or crafting recipes do this; they all hand back
> a fresh item.

### `CrossbowEnchantment`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/CrossbowEnchantment.java`

> Quick Charge, Multishot and Piercing. What each does is in {@link ItemCrossbow}; this is only their
> place on the enchanting table: rarity, levels, and an enchanting cost of {@code base + perLevel *
> (level - 1)} up to 50. Multishot and Piercing cannot go on the same crossbow.

### `EntityCrossbowFirework`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/EntityCrossbowFirework.java`

> A firework rocket fired from a crossbow: 1.14's rocket "shot at an angle".
>
> <p>1.12.2's rocket can only rise, speeding up as it goes, and passes through anything in its way;
> so this is a rocket of its own. It flies straight at the speed it was shot, with no gravity, for a
> normal rocket's lifetime, and goes off when it hits something or its time is up. The blast is
> vanilla's: 5 damage plus 2 for each firework star, falling off over five blocks, to everything in
> line of sight - the shooter included - and credited to the shooter.

### `ItemCrossbow`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/ItemCrossbow.java`

> Village &amp; Pillage's crossbow, copied for a game without it (Rule 1): 1.14's crossbow, with current Java's
> durability. Its four advancements stay Village &amp; Pillage's; the copy has none.
>
> <p>Original description follows.
>
> <p>1.14's crossbow, with current Java's durability.
>
> <h2>Loading and firing</h2>
> Hold use to load: a second and a quarter, a quarter less for each level of Quick Charge. Letting go
> once it is drawn loads it, and it stays loaded - in a chest, in another slot, through a relog -
> until the next use fires it. It loads an arrow (any kind, from anywhere in the inventory) or a
> firework rocket held in either hand; a creative player needs no ammunition.
>
> <p>What is loaded is kept on the stack in 1.14's own tags, {@code Charged} and
> {@code ChargedProjectiles}, so a crossbow carried out of this mod into a world with Future MC or
> Crossbows Backport reads the same way to them.
>
> <h2>The enchantments</h2>
> Multishot loads three of the one arrow and fires them ten degrees apart; only the middle one can be
> picked up again. Piercing sends arrows through that many targets more. Unbreaking and Mending
> apply as to any tool; the bow's own enchantments do not.
>
> <h2>Use time</h2>
> 1.14 lets a crossbow be held drawn indefinitely and loads it on release. 1.12.2 finishes any use
> when its time runs out, before release, so the use time here is effectively endless, as the bow's
> is, and the draw is measured from it.

### `OwnedContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/OwnedContent.java`

> Copies of things another family mod owns, registered only when the owner is absent (Rule 1), so this mod
> works fully on its own: Village &amp; Pillage's smithing table (for netherite), its crossbow (for piglins), and its
> lantern, smooth quartz slab, stone brick wall and mossy stone brick stairs, slab and wall (for 1.16's bastions and
> ruined portals). Same registry paths, states and metadata as the owner's, under this mod's id, so the owner can
> rename them in place when it is added to a world.
>
> <h2>The crossbow</h2>
> Village &amp; Pillage's {@code ItemCrossbow}, its three enchantments (Quick Charge, Multishot, Piercing) and its
> three projectiles, with the owner's numbers, models, textures and sounds. Entity ids 40-42. Like the owner's, it
> steps aside when another mod's crossbow is installed (the owner's {@code compat.crossbow = AUTO}); piglins then
> carry that one, found by name.

### `Piercing`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/Piercing.java`

> The Piercing enchantment, for an arrow: it goes through as many targets as its level and hits the
> one after. 1.12.2's arrow stops at the first thing it hurts, so this mod's arrow subclasses hand
> their hits here first.
>
> <p>A target is only ever hit once by one arrow. That matters twice over: the arrow is still inside
> the target it just went through on the next tick, and an arrow that bounced off armour would
> otherwise come back for a second go.

无类级注释：`EntityCrossbowArrow`、`EntityCrossbowSpectralArrow`

## com.canoestudio.retrofuturenetherupdate.owned.client

### `CrossbowClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/client/CrossbowClient.java`

> The crossbow copy on a client (Village &amp; Pillage's {@code CrossbowClient}): its projectiles' renderers, and how a player holds it loaded.
>
> <h2>The pose</h2>
> 1.14 holds a loaded crossbow up to the shoulder, aimed. 1.12.2's player model has no such pose and
> picks its own arm poses on every frame, so the nearest it has - the bow's draw, both arms raised
> along the line of sight - is put on the model after it has chosen and before it draws.
> {@code RenderLivingEvent.Pre} fires at exactly that point. Armour copies the model's poses, so it
> follows. Drawing the crossbow already looks like this, as it uses the bow's pose.
>
> <h2>In first person</h2>
> 1.12.2 would hold it as a bow: drawn with the bow's pull, then flat in the hand. 1.14 has a
> crossbow branch of its own - turned across the body while loading, swung in to the centre once
> loaded - and only draws the other hand when it would not be in the way. Forge's
> {@code RenderSpecificHandEvent} lets a hand be drawn in place of the game's, so that branch is
> copied here, with 1.14.4's numbers, around 1.12.2's own item drawing.

### `GuiSmithingTable`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/client/GuiSmithingTable.java`

> The smithing table screen, on 1.16's own background.
>
> <p>As at the grindstone, the red cross is part of the background and shows when something is in
> the inputs but they make nothing.

无类级注释：`SmithingClient`

## com.canoestudio.retrofuturenetherupdate.piglin

### `AbstractPiglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/AbstractPiglin.java`

> 1.16.5's {@code AbstractPiglinEntity}, the base of piglins and piglin brutes, with the parts of 1.16's brain
> both use.
>
> <h2>The brain</h2>
> 1.12.2 has no brains, so this is the brain's machinery, run from the entity's own server tick
> ({@link #updateAITasks}) rather than from AI goals: {@link Memories} with their expiry; the shared sensors (living
> entities and players within 16 blocks, seen or not, every 20 ticks); and 1.16's {@code WalkToTargetTask} and
> {@code LookTask}, which carry out the walk and look targets the behaviors choose. The behaviors themselves are the
> subclasses' ({@code PiglinTasks}, {@code PiglinBruteBrain}). The 1.12.2 goal list holds only what every 1.16 mob
> does outside its brain: floating in water, and 1.16's {@code InteractWithDoorTask} as the door goal.
>
> <h2>Zombification</h2>
> Outside the nether (not when immune or AI-less) it shakes, and after 300 ticks becomes vanilla's zombie pigman
> (1.16's zombified piglin, which stream Z restyles), keeping its equipment, age, name and persistence, with
> 10 s of Nausea. 1.12.2 has no conversion event for other mods to cancel.

### `Bartering`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/Bartering.java`

> Bartering: what a piglin throws back for a gold ingot, from the loot table
> {@code retrofuturenetherupdate:gameplay/piglin_bartering} (current Java's {@code gameplay/piglin_bartering}, one roll,
> the same 18 entries and weights; written by {@code tools/piglin/generate.py}). Packs can edit it like any loot table.
>
> <h2>Other streams' items</h2>
> Blackstone, crying obsidian and Soul Speed belong to other streams, which can be switched off; 1.12.2 fails a
> whole loot table over one unknown name. So those entries name a vanilla placeholder and carry this mod's
> condition {@code retrofuturenetherupdate:registered} (the entry is left out of the draw when the thing is missing,
> as if the entry were not there) and function {@code retrofuturenetherupdate:set_item} or
> {@code retrofuturenetherupdate:enchant_randomly} (turns the placeholder into the real thing).

### `BastionMobs`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/BastionMobs.java`

> Spawning bastion remnants' piglins and brutes, for stream X.
>
> <p>1.16's bastions place their mobs from four one-entity templates ({@code bastion/mobs/*}), each a jigsaw that
> resolves to one of these; X calls {@link #spawn} with the template's name where the jigsaw would place it. Every
> one matches the template's entity: persistent, never hunting (bastion piglins leave the stables' hoglins be), and
> placed as 1.16's {@code SpawnReason.STRUCTURE} spawn, which skips the baby and random-weapon rolls but keeps the
> armor and enchantment rolls (a brute's golden axe and home always come from its own spawn code).
>
> <pre>
>   crossbow_piglin       a piglin with a crossbow
>   sword_piglin          a piglin with a golden sword
>   melee_piglin          a piglin brute (1.16.2 replaced this template's piglin with a brute)
>   melee_piglin_always   a piglin brute
> </pre>
>
> <p>Stream X marks a stable's hoglins with {@code EntityHoglin.setCannotBeHunted(true)}.

### `Crossbows`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/Crossbows.java`

> The crossbow a piglin carries: the owner's (Village &amp; Pillage), else this mod's copy, else another mod's.
>
> <h2>Held, never used</h2>
> As Village &amp; Pillage's pillagers do, the piglin times its own loading and shoots its own arrows (1.16's
> {@code ShootTargetTask} timings); the crossbow is held and shown, and marked loaded so its model shows an arrow.
> No other mod's item code runs for a mob. Loaded is 1.14's {@code Charged} tag, which every one of these crossbows
> reads.

### `EntityPiglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/EntityPiglin.java`

> The piglin: 1.16.5's {@code PiglinEntity}, its brain in {@link PiglinTasks}.
>
> <ul>
>   <li>16 health, speed 0.35 (a baby 20% faster), attack 5; 5 experience. One in five spawns a baby; an adult holds
>       a crossbow or a golden sword, half and half, and each piece of gold armor one time in ten.</li>
>   <li>Picks up and admires gold for 6 s, then barters a gold ingot ({@link Bartering}); keeps other things in
>       an inventory of 8, wears better gear, eats porkchops. Handed a gold ingot, an adult admires it at once.</li>
>   <li>Fights players without gold armor, anyone it is angry at, and wither skeletons; angry at players who
>       open chests near it or break gold blocks and ores; hunts hoglins; dances after some hoglin kills.</li>
>   <li>Avoids soul fire and its relatives, zombified piglins and zoglins; babies ride baby hoglins.</li>
>   <li>Outside the nether it becomes a zombified piglin after 15 s ({@link AbstractPiglin}).</li>
> </ul>

### `EntityPiglinBrute`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/EntityPiglinBrute.java`

> The piglin brute (1.16.2): 1.16.5's {@code PiglinBruteEntity} and {@code PiglinBruteBrain}.
>
> <ul>
>   <li>50 health, speed 0.35, attack 7, a golden axe; 20 experience.</li>
>   <li>Always hostile: attacks any player within 12 blocks it can see, gold armor or not, anyone it is angry at, and
>       wither skeletons; never barters, picks up nothing but golden axes; does not zombify any slower.</li>
>   <li>Stays near where it spawned (its home): walks back from up to 100 blocks off, potters about within 5.</li>
>   <li>Spawns only in bastion remnants (stream X, through {@link BastionMobs}); despawns in peaceful.</li>
> </ul>

### `Memories`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/Memories.java`

> A piglin's memories: 1.16's {@code Brain} memory map, without the brain.
>
> <p>Each memory is a value with an optional time to live in ticks, counted down once per server tick
> ({@link #tick()}, 1.16's {@code forgetOutdatedMemories}) and erased when it reaches zero. An entity held in a
> memory is forgotten when it dies or is removed, as 1.16's memories of living entities effectively are once its
> sensors refresh.

### `PiglinContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/PiglinContent.java`

> Stream P: piglins, piglin brutes, bartering and the Snout banner pattern. Entity ids 15 (piglin) and 16 (piglin
> brute); spawn eggs in 1.16's colors.
>
> <h2>Spawning</h2>
> Piglins spawn in the nether wastes, which is 1.12.2's {@code Hell} biome, as in 1.16 (weight 15, groups of 4),
> behind {@code piglins.spawn}; their crimson forest spawns come with the biome (stream V). Brutes spawn only in
> bastions (stream X), through {@link BastionMobs}.
>
> <h2>Gold</h2>
> Idle piglins that can see a player opening a chest, trapped chest, ender chest, barrel, shulker box or chest or
> hopper minecart turn on them; breaking a guarded block (gold blocks, gold ores, gilded blackstone, containers)
> angers every idle piglin within 16 blocks, seen or not ({@code PiglinTasks.angerNearbyPiglins}).

### `PiglinTasks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/PiglinTasks.java`

> 1.16.5's {@code PiglinTasks}: the piglin's brain, behavior for behavior, run once a server tick by
> {@link EntityPiglin}.
>
> <h2>Activities</h2>
> Every tick the core behaviors run (avoid zombified piglins and, as a baby, wither skeletons; barter when done
> admiring; start admiring gold it sees; celebrate a kill; forget the dead), then the first activity whose memory is
> set wins: admiring an item, fighting, avoiding, celebrating, riding, else idle. Leaving an activity forgets its
> memory, as 1.16's brain does ({@code addActivityAndRemoveMemoryWhenStopped}). Then the activity's own behaviors
> run; they set walk and look targets, which {@link AbstractPiglin} carries out.
>
> <h2>Item lists</h2>
> 1.16's item and block tags as current Java fills them, from what 1.12.2 and the installed mods have:
> <ul>
>   <li><b>loved</b> ({@code piglin_loved}): gold ores (vanilla's, nether gold ore, and the {@code oreGold} ore
>       name), gold block, gilded blackstone, the light weighted pressure plate, gold ingot, the bell (Village &amp;
>       Pillage's), clock, golden carrot, glistering melon, golden apples, golden armor and horse armor, golden tools,
>       raw gold and its block from any mod, and Game Drops Backport's golden dandelion (26.1);</li>
>   <li><b>repellent</b> items: soul torch, soul lantern, soul campfire; blocks: soul fire, soul torch, soul lantern,
>       a lit soul campfire;</li>
>   <li><b>guarded</b> ({@code guarded_by_piglins}): gold block, chests, trapped chests, ender chests, barrels,
>       shulker boxes, gilded blackstone, raw gold blocks and gold ores;</li>
>   <li><b>food</b>: raw and cooked porkchops.</li>
> </ul>

### `Shuffled`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/Shuffled.java`

> 1.16's {@code FirstShuffledTask}: a few weighted behaviors, tried in a freshly shuffled order (heavier ones
> likelier first) until one starts. A behavior that starts runs for a tick, so the group shuffles again two ticks
> later; the "do nothing" entry ({@code DummyTask}) holds the group for its own random time.
>
> @param <P> the mob it runs for

无类级注释：`PiglinAction`

## com.canoestudio.retrofuturenetherupdate.piglin.client

### `ModelPiglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/client/ModelPiglin.java`

> 1.16.5's {@code PiglinModel}: the player model with a piglin's wide head, snout, tusks and flapping ears, and
> its poses (dancing, admiring gold held in the off hand, a melee weapon raised high and swung down, a crossbow
> held or being loaded), with 1.16's {@code ModelHelper} arm math.

### `PiglinClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/client/PiglinClient.java`

> Client side of stream P: 1.16.5's {@code PiglinRenderer} for piglins and brutes - the piglin model, armor at
> 1.16's sizes (0.5 and 1.02), held items, and the shaking of a piglin turning into a zombified piglin.

## com.canoestudio.retrofuturenetherupdate.soul

### `BlockSoulFire`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/BlockSoulFire.java`

> Soul fire: the blue fire that burns on soul sand and soul soil.
>
> <p>1.16's {@code SoulFireBlock}: it stands only on a soul fire base block and goes out the moment that is
> gone; light 10; 2 fire damage to what is in it (normal fire's is 1) and sets it alight; it never spreads
> and never burns anything (it has none of {@code BlockFire}'s spreading, which this block does not extend).
> Vanilla fire lit or spread onto soul sand or soul soil becomes this ({@link SoulContent}).

### `BlockSoulLantern`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/BlockSoulLantern.java`

> The soul lantern: a lantern giving light 10, standing on a block or hanging under one.
>
> <p>1.16's {@code LanternBlock}: placed hanging when put against a ceiling (or when nothing below holds it),
> standing otherwise; it needs a centre to rest on or hang from (a full face, a fence or wall post, a chain's
> end) and breaks when that goes. Its own block, not Village &amp; Pillage's lantern (that is 1.14's).

### `BlockSoulTorch`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/BlockSoulTorch.java`

> The soul torch: a torch giving light 10 with a blue soul flame.
>
> <p>1.12.2's torch is one block for the floor and the wall (its {@code facing}), where 1.16 splits it into
> {@code soul_torch} and {@code soul_wall_torch}; this follows 1.12.2's torch, so everything vanilla's torch
> does (placement, popping off, the five facings) is the same. Particles at vanilla's torch positions.

### `SoulContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/SoulContent.java`

> Stream L: soul soil, soul fire, the soul torch, the soul lantern, the soul campfire ({@code campfire}
> subpackage) and Soul Speed.
>
> <p>Numbers from 1.16.5: soul soil 0.5 (shovel, no slowdown, unlike soul sand), soul lantern 3.5, light 10
> for every soul light source.
>
> <h2>Fire turning to soul fire</h2>
> In 1.16 any fire placed on soul sand or soul soil is soul fire. 1.12.2's flint and steel, fire charges,
> lava and spreading fire all place vanilla's fire; it is changed into soul fire at the end of the tick in
> which it appeared over a soul block (found through Forge's neighbor-notify event, as stream S's basalt
> generator does), so no vanilla fire code is touched.

### `SoulSoil`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/SoulSoil.java`

> Soul soil: a plain block, but for 1.16.5's {@code WitherRoseBlock.mayPlaceOn}, which takes soul soil besides
> netherrack and soul sand (20w06a). The wither rose is Village &amp; Pillage's (1.14); its bush asks the soil, so the
> soil answers yes for it, found by name. Its own checks cover netherrack and soul sand, and a wither's kill places
> one wherever {@code canPlaceBlockAt} says yes, so this is all it takes.

### `SoulSpeed`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/SoulSpeed.java`

> Soul Speed I-III: faster on soul sand and soul soil, and soul sand no longer slows the wearer.
>
> <p>1.16.5's numbers ({@code LivingEntity.tryAddSoulSpeed} and {@code SoulSpeedEnchantment}): boots only,
> very rare, treasure (never from the enchanting table; bastion chests and bartering give it), costs
> 10/level to +15. Each time the wearer moves onto a new block while on a soul block, speed gets
> {@code 0.03 * (1 + 0.35 * level)} added (transient, removed off soul blocks) and the boots lose a point
> of durability 4% of the time. Every 5 ticks while moving, a soul rises and {@code particle.soul_escape}
> may play.
>
> <h2>Soul sand's slowdown</h2>
> 1.12.2's soul sand multiplies a mob's horizontal motion by 0.4 from inside its own collision code, after
> the move. For a wearer the next tick starts by dividing the same 0.4 back out, when the mob still stands
> in soul sand, so its speed is what it would be on any block (1.16's {@code getBlockSpeedFactor} of 1). Both
> sides do this, since players move on their own client.

## com.canoestudio.retrofuturenetherupdate.soul.campfire

### `BlockSoulCampfire`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/BlockSoulCampfire.java`

> 1.16's soul campfire: Village &amp; Pillage's campfire (1.14), copied as the family's pattern, with 1.16's
> soul differences: light 10, 2 damage, drops soul soil, no lava sparks.
>
> <p>The rest of these notes are the campfire's.
>
> <h2>State</h2>
> Three properties, all kept in metadata: {@code facing} (the way the logs lie, and which slot is
> which), {@code lit}, and {@code signal_fire} - true while a hay bale sits directly underneath, which
> sends the smoke up three times as high. 1.16's fourth, {@code waterlogged}, is not a property here: the
> water is Fluidlogged API's, through Backport Core's {@link Waterloggable} (and Backport Core's 1.13+ rules, {@code waterlog/fluidlogged/WaterRules}).
>
> <h2>Water (1.16.5's {@code CampfireBlock})</h2>
> Only with Fluidlogged API installed ({@link Waterlogging#isAvailable()}). Without it the campfire is never
> waterlogged: it is placed lit, and a water bucket used on a lit one puts it out (hiss and smoke burst) and
> leaves an empty bucket, as before waterlogging.
> <ul>
> <li>Placed into a water source it is waterlogged and unlit.</li>
> <li>Water coming in (a water bucket, a command, a source forming) puts a lit one out with the hiss
> ({@code entity.generic.extinguish_fire}) and the smoke burst; what is cooking stays.</li>
> <li>A waterlogged campfire cannot be lit: flint and steel and fire charges act as on any block (fire in
> front), burning arrows and fireballs do nothing.</li>
> </ul>
>
> <h2>What it does, from minecraft.wiki (current Java)</h2>
> <ul>
> <li><b>Light 10</b> while lit, none when out.</li>
> <li><b>Hurts what stands in it</b>: 2 points of fire damage, which the half-second hurt cooldown turns
> into one hit every ten ticks. Only living things, only while lit, and not those immune to fire, with
> Fire Resistance (the damage is fire damage, so 1.12.2 already skips it) or wearing Frost Walker boots.
> Sneaking does <i>not</i> protect anyone: 1.14's snapshots briefly had that, and 19w04a took it out
> before release. It never sets anything alight, so a mob killed in one drops raw meat.</li>
> <li><b>Cooks</b> up to four foods at once, no fuel - see {@link TileEntitySoulCampfire}. Food goes on lit
> or unlit campfires alike, as in current Java (1.14.4 itself only took it while lit).</li>
> <li><b>Lit</b> by flint and steel, a fire charge or a burning arrow. Placed lit.</li>
> <li><b>Put out</b> by a shovel, a water bucket or a splash water bottle - never from below, and never
> by rain. Putting it out keeps what is cooking; it carries on when relit.</li>
> <li><b>Drops</b> one soul soil, or itself with Silk Touch, plus whatever was cooking.</li>
> <li>Mobs path around a lit one rather than through it.</li>
> </ul>

### `PacketSoulCampfireDowse`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/PacketSoulCampfireDowse.java`

> Packet 18: a campfire was doused with water, so nearby clients draw 1.14's burst of smoke.
>
> <p>1.14 spawns the burst on the client as the water flows in. Here water reaches a campfire only
> through the server - a bucket or a splash bottle - and 1.12.2 has no world event for a smoke plume,
> so the server says where and the client does the rest. Twenty plumes plus the low wisps, the same
> as 1.14's {@code placeLiquid}.

### `SoulCampfireContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/SoulCampfireContent.java`

> The soul campfire: the block, its item and its tile entity. Registered by stream L when
> {@code soul.enabled} and {@code soul.campfireEnabled} are on.

### `SoulCampfireEvents`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/SoulCampfireEvents.java`

> What reaches a campfire from outside it: projectiles.
>
> <h2>Projectiles</h2>
> <ul>
> <li>A <b>burning arrow</b> lights an unlit campfire it hits (1.14's {@code onProjectileHit}).</li>
> <li>A <b>small fireball</b> - a blaze's, or a fire charge from a dispenser - does too, as in current
> Java, but only a player's or with {@code mobGriefing} on.</li>
> <li>A <b>splash or lingering water bottle</b> puts out a lit campfire where it lands: the block it
> hit, the space in front of the face it hit, and the four spaces around that - the same spots 1.12.2's
> own water bottle already checks for fire.</li>
> </ul>
> All three are events rather than overrides, because the projectiles are vanilla's.
>
> <h2>Hay bales</h2>
> Nothing to do: 1.12.2's own {@code BlockHay.onFallenUpon} already multiplies fall damage by 0.2,
> exactly as 1.14's {@code HayBlock.fallOn} does. An earlier draft
> applied the cut again from {@code LivingFallEvent} and so cut it twice; the test that caught it now
> checks vanilla's number instead.

### `SoulCampfireRecipes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/SoulCampfireRecipes.java`

> What a campfire cooks, and into what.
>
> <h2>1.14's list, in 1.12.2's terms</h2>
> 1.14 gives the campfire a recipe type of its own, {@code campfire_cooking}, with nine recipes: beef,
> chicken, mutton, porkchop, rabbit, cod, salmon, potato and kelp. Every one is a furnace recipe too,
> and every one turns a food into a food. 1.12.2 has no recipe type to add, so the rule is that one
> instead: <b>a furnace recipe whose input and output are both {@link ItemFood}</b>. On vanilla 1.12.2
> that is exactly 1.14's list less kelp, which 1.12.2 does not have, and nothing else - the chorus
> fruit's furnace recipe makes an inedible popped fruit, and iron ore is no food at all. A mod's raw
> foods are picked up without anyone having to list them, as they would be by a datapack in 1.14.
>
> <h2>The config lists</h2>
> {@code campfire.extraFoods} adds what the rule misses - an input with no furnace recipe, or one
> whose mod does not use {@code ItemFood} - and {@code campfire.excludedFoods} takes things away. Both
> are read once, the first time anything asks, by which point every mod's furnace recipes are in.

### `TileEntitySoulCampfire`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/TileEntitySoulCampfire.java`

> A campfire's four cooking spots, ported from 1.14's {@code CampfireTileEntity}.
>
> <h2>Cooking</h2>
> Right-clicking with something {@link SoulCampfireRecipes} accepts puts one of it in the first empty spot,
> each with its own timer (600 ticks, {@code campfire.cookTime}). Only a lit campfire cooks. When a
> timer runs out the cooked item pops off into the world, as 1.14's does - there is no taking it back
> by hand, and a hopper cannot reach the spots: 1.14 deliberately gave the campfire no inventory, so
> this is not an {@code IInventory} either. A hopper underneath still collects what pops off.
>
> <h2>Going out</h2>
> Put out, 1.16 throws the food off (20w22a; setting {@code changes.campfireDropsFood}). With that off, or with
> Caves &amp; Cliffs Backport installed (1.17's 20w46a keeps it), the food stays where it is and its timer runs
> backwards at twice the speed it ran forward, never below zero; relit, it picks up from wherever that left it.
>
> <h2>The client</h2>
> The four items are sent with the block's update packet, for the renderer to draw lying on the logs.
> Timers stay on the server: the client has no use for them. The smoke is spawned from the client's
> tick, as 1.14 spawns it. The call into {@code client.SoulCampfireParticles} takes only common types,
> so a dedicated server verifying this class never has to load it (see {@code ClientSetup}).

## com.canoestudio.retrofuturenetherupdate.soul.campfire.client

### `ParticleSoulCampfireSmoke`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/client/ParticleSoulCampfireSmoke.java`

> 1.14's {@code CampfireParticle}: the big, slow, long-lived smoke plume.
>
> <p>Numbers straight from 1.14.4: three times normal size, a quarter-block hitbox so it stops under
> a ceiling, a lifetime of 80-129 ticks (280-329 over a hay bale - about 10 blocks of rise against
> about 24), almost no gravity, a slow random sideways drift, and a fade over its last 60 ticks. The
> cosy smoke is 0.9 opaque, the signal smoke 0.95.
>
> <p>It moves with collision, so a block directly above the campfire stops it, as in 1.14. Unlike
> vanilla 1.12.2 particles it is added straight to the particle manager, which draws it however far
> away the player is - 1.14 spawns campfire smoke "always visible" for the same reason: a signal fire
> is meant to be seen from a distance.

### `SoulCampfireClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/client/SoulCampfireClient.java`

> The campfire's client setup: its models, the renderer for the food on it, and the smoke textures.
>
> <p>Subscribed for the client side only, so a dedicated server never loads it. Everything is done
> from the model event rather than from {@code ClientSetup}, which keeps this stream's client code in
> its own package.
>
> <h2>Smoke textures</h2>
> 1.14's twelve {@code big_smoke} frames are stitched into the block atlas, which is the one texture
> sheet 1.12.2's particle manager will draw a mod's particle from (layer 1). Each plume picks one frame
> at random and keeps it, as 1.14's {@code pickSprite} does.

### `SoulCampfireParticles`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/client/SoulCampfireParticles.java`

> The campfire's smoke, ported from 1.14.4's {@code CampfireBlock.makeParticles} and
> {@code CampfireTileEntity.makeParticles}.
>
> <p>Every tick a lit campfire has an 11% chance of putting up two or three plumes, each from a random
> spot within a third of a block of the center, between one and three blocks up, rising at 0.07 a
> tick. Each item cooking on it gives off four wisps of ordinary smoke one tick in five, from its own
> spot on the logs.
>
> <p>The methods take only common types, so the tile entity and the packet - both loaded by a
> dedicated server - can call them without the server ever loading this class.

### `TileEntitySoulCampfireRenderer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/client/TileEntitySoulCampfireRenderer.java`

> Draws the food lying on a campfire, as 1.14's {@code CampfireTileEntityRenderer} does: each item flat
> on the logs, 0.375 of its usual size, a little over 7/16 of a block up, set in from its own side and
> turned to face out from it. The first spot is on the side the campfire faces, the rest follow round
> clockwise.

## com.canoestudio.retrofuturenetherupdate.soul.client

### `SoulClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/client/SoulClient.java`

> Client side of stream L: 1.16's soul fire flame and soul particles, drawn from the block atlas with 1.18's
> textures (1.12.2 has no particle registry to add them to).

## com.canoestudio.retrofuturenetherupdate.stone

### `BasaltGenerator`

`src/main/java/com/canoestudio/retrofuturenetherupdate/stone/BasaltGenerator.java`

> The basalt generator: lava over soul soil, touching blue ice, turns to basalt (1.16).
>
> <p>1.16's rule, from {@code FlowingFluidBlock.shouldSpreadLiquid}: a lava block (source or flowing)
> whose block below is soul soil and which has blue ice above it or on any side becomes basalt, with
> lava's fizz. Vanilla checks it when the lava is placed and when a neighbor changes; here the same two
> moments come from Forge's neighbor-notify event (fired for the changed block, so the lava itself
> and every block beside it are checked) without touching vanilla's liquid code.
>
> <p>Positions are collected during the tick and converted at its end, never inside the event: that
> event fires from inside another block change, and replacing the block that is busy notifying would
> hand vanilla a stale state.
>
> <p>Needs soul soil (stream L, looked up by name) and blue ice (whichever mod provides it; see
> {@link Owners#BLUE_ICE}). Without either it does nothing.

### `BlackstoneGeneration`

`src/main/java/com/canoestudio/retrofuturenetherupdate/stone/BlackstoneGeneration.java`

> Blackstone blobs in the nether: 1.16's {@code ore_blackstone}, which every nether biome but the basalt deltas has
> ({@code DefaultBiomeFeatures.addNetherDefaultOres}; the deltas have their own {@code blackstone_blobs}, stream V).
>
> <p>Two blobs of up to 33 blocks per chunk, replacing netherrack, at a height from 5 to 31
> ({@code TopSolidRangeConfig(5, 10, 37)}). Decoration only: nothing about the terrain changes, and
> only newly generated chunks get it.

### `BlockGildedBlackstone`

`src/main/java/com/canoestudio/retrofuturenetherupdate/stone/BlockGildedBlackstone.java`

> Gilded blackstone: blackstone with gold in it.
>
> <p>Drops (current Java's loot table): Silk Touch keeps the block; otherwise 2-5 gold nuggets with a
> chance of 10%, 14.3%, 25% and 100% at Fortune 0 to III, and the block itself the rest of the time.
> Silk Touch is vanilla's own path ({@code canSilkHarvest} is true for a plain full block).

### `StoneContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/stone/StoneContent.java`

> Stream S: blackstone, polished blackstone and its bricks, gilded blackstone, basalt and polished basalt.
>
> <p>Numbers from 1.16.5's {@code Blocks}: strength (hardness, blast resistance) blackstone 1.5/6,
> polished blackstone 2/6, its bricks, chiseled and cracked forms 1.5/6, blackstone and polished
> blackstone brick slabs 2/6, basalt 1.25/4.2, plate and button 0.5. All need a pickaxe but the button.
> Basalt and gilded blackstone have 1.16's own sound groups.

## com.canoestudio.retrofuturenetherupdate.strider

### `EntityStrider`

`src/main/java/com/canoestudio/retrofuturenetherupdate/strider/EntityStrider.java`

> The strider: 1.16.5's {@code StriderEntity}.
>
> <h2>Walking on lava</h2>
> 1.16 lets a strider stand on lava as if it were ground ({@code canStandOnFluid}: lava's top half is solid to it).
> 1.12.2 has no such thing, so after every move a strider whose feet are in a lava block with no lava above it is
> set on the lava's half-height surface, standing ({@code onGround}); fully under lava it rises (1.16's
> {@code floatStrider}: motion halved, +0.05 up). Standing there it is not "in lava" for movement, so it walks
> at land speed; lava costs nothing to path through and is where it most likes to be.
>
> <h2>Rules</h2>
> 20 health, speed 0.175; never burns and lava never hurts it; water and rain hurt it. Away from lava it is cold:
> it shivers, turns purple and moves at 2/3 speed (ridden, 0.23 of its speed instead of 0.55). Panics (1.65) when
> hurt, follows warped fungus or a warped fungus on a stick (1.4), heads for lava within 8 blocks (1.5), breeds with
> warped fungus, babies ride or follow adults. Saddled, a player holding a warped fungus on a stick steers it, and
> the stick boosts it as a carrot on a stick boosts a pig (140-980 ticks, 26.4's 140-700 with a 26.4 backport). One spawn in 30 comes saddled with a zombified piglin
> riding it, one in 10 carries a baby. Drops 2-5 string, and its saddle.

### `ItemWarpedFungusOnAStick`

`src/main/java/com/canoestudio/retrofuturenetherupdate/strider/ItemWarpedFungusOnAStick.java`

> The warped fungus on a stick: steers a saddled strider and, used while riding one, boosts it for one point of
> durability (100 uses). Worn out, it leaves the fishing rod. 1.16's {@code OnAStickItem} with its strider numbers;
> vanilla's carrot on a stick, which is the same code for pigs.

### `StriderContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/strider/StriderContent.java`

> Stream R: striders and the warped fungus on a stick. Entity id 20; spawn egg in 1.16's colors.
>
> <p>Striders are the one 1.16 mob that never needed a new biome: they spawn on lava across the nether (1.16: weight
> 60, groups of 1-2, as creatures). 1.12.2 has no "in lava" spawn placement, so one is added through Forge
> ({@code EnumHelper.addSpawnPlacementType}): a lava block, the strider then floats up to its surface.

## com.canoestudio.retrofuturenetherupdate.strider.client

### `ModelStrider`

`src/main/java/com/canoestudio/retrofuturenetherupdate/strider/client/ModelStrider.java`

> The strider's model: 1.16.5's {@code StriderModel} (64x128), its boxes, pivots, the six bristles, and its walk:
> the body sways and bobs, the legs swing and splay, the bristles wave with the walk and drift with time. The body
> turns with the head only when nothing rides it.

### `StriderClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/strider/client/StriderClient.java`

> Client side of stream R: 1.16.5's {@code StriderRenderer}: the warm or cold texture, shaking while cold, half size
> for a baby, and the saddle drawn as a second model over it.

## com.canoestudio.retrofuturenetherupdate.structure

### `BastionPiece`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/BastionPiece.java`

> A piece of a bastion: Core's jigsaw piece, except for the four piglin mob pieces.
>
> <p>1.16's bastions place their piglins and brutes from one-entity templates ({@code bastion/mobs/*}) with
> {@code SpawnReason.STRUCTURE}, which skips the piglin's baby and random-weapon rolls. 1.12.2's {@code onInitialSpawn}
> has no reason, so those pieces place their blocks here without the entity and ask stream P's
> {@code piglin.BastionMobs.spawn} (by name, so this stream never links against P) for the mob, with the template's
> weapon: a crossbow piglin keeps its crossbow (1.12.2 cannot read a {@code minecraft:crossbow} item), a sword piglin its
> golden sword, and both brute templates (1.16.2's {@code melee_piglin}s) a brute. With piglins switched off nothing
> spawns there. The stables' hoglins spawn as the template has them, through Backport Core's entity mapping, which reads
> their {@code CannotBeHunted} and gives them 1.16's first-spawn roll (one in five a baby).

### `BastionStructure`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/BastionStructure.java`

> 1.16's bastion remnant ({@code BastionFeature}): a jigsaw structure from Mojang's {@code bastion/starts} pool, depth
> 6, its start at y 33 on the chunk's corner, in the chunks 1.16.5's shared bastion and fortress grid gives bastions.

### `NetherFossils`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/NetherFossils.java`

> 1.16.5's nether fossils ({@code NetherFossilStructure}): in soul sand valleys, a candidate every two chunks (salt
> 14357921), a random column of the chunk, the first floor of 1.16's base column going down from a random height
> between the lava sea and the roof; a random rotation and one of fourteen bone templates, air left out.

### `PortalExtras`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/PortalExtras.java`

> What 1.16.5's {@code RuinedPortalPiece.postProcess} does after the template: {@code spreadNetherrack},
> {@code addNetherrackDripColumnsBelowPortal}, then vines and leaves over the piece's box, in 1.16's order and drawing
> from 1.16's random: the start chunk's decoration seed with the ruined portal's feature index (5 in
> {@code SURFACE_STRUCTURES}), after the template's chest took its loot seed from it.
>
> <p>1.16 reads the world as it stands when the start chunk is decorated. Here that is worked out ahead, without
> loading a chunk: the terrain as it will generate (Core's {@link NetherHeights#forWorld}) under the portal's own blocks
> (the template run through the piece's processors), then each write the extras make. Each chunk writes its share.

### `RuinedPortalPiece`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/RuinedPortalPiece.java`

> A ruined portal: 1.16.5's {@code RuinedPortalPiece}.
>
> <p>The template places with 1.16's processors in 1.16's order: structure blocks (and, without an air pocket, air)
> left out; the rules (gold blocks to air three times in ten, lava to magma or netherrack by placement and coldness,
> netherrack to magma seven times in a hundred where it is warm); {@code block_age} with the type's mossiness;
> {@code lava_submerged_block}; and in the nether {@code blackstone_replace}. Each block draws from its own position's
> random, as 1.16's processors do, so it is the same block for block.
>
> <p>After it 1.16 spreads netherrack and magma around the portal, hangs drip columns under it, and (jungle and swamp
> types) grows vines and leaves, all from the start chunk's decoration random and reading the terrain around. 1.16 does
> that at once from one chunk; 1.12.2 builds a chunk at a time and must not load the next, so {@link PortalExtras}
> works it out once against the terrain as it will generate (Core's {@code NetherHeights}) and each chunk writes its
> share.

### `RuinedPortals`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/RuinedPortals.java`

> 1.16.5's ruined portals ({@code RuinedPortalStructure}), in the overworld and the nether, ported line for line.
>
> <ul>
>   <li><b>Placement</b>: one candidate chunk per region, salt 34222645; 40 chunks apart (15 apart at least) in the
>       overworld and, as 1.16.5's nether settings change it ({@code DimensionSettings.nether}), 25 and 10 in the
>       nether.</li>
>   <li><b>Variant by biome</b>: the noise biome at the chunk's middle quart lists one ruined portal type
>       ({@link Type}); in the nether every biome lists the nether one.</li>
>   <li><b>The start</b> (1.16's {@code setLargeFeatureSeed} random): the type's placement and settings, then giant
>       (one in twenty) or normal template, rotation, mirror; the height from the ground at the box's middle and
>       {@code findSuitableY}'s test of the four corners against 1.16's base column (bare noise, through Core's
>       {@link NetherHeights#baseForWorld}); coldness from the biome's temperature there.</li>
> </ul>

### `StructureContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/StructureContent.java`

> Stream X: 1.16's bastion remnants, ruined portals and nether fossils, in the chunks vanilla 1.16.5 puts them for the
> world's seed.
>
> <ul>
>   <li><b>Bastions</b> ({@link BastionStructure}) take nether fortress slots, as in 1.16: Backport Core's
>       {@link NetherStructureSlots} swaps the fortress generator for one on 1.16.5's shared grid, and the biome check
>       reads stream V's 1.16 noise biome ({@link #allows}). Laid out by Core's {@code Jigsaw} from Mojang's own pool
>       and template files.</li>
>   <li><b>Ruined portals</b> ({@link RuinedPortals}) in the overworld and the nether, 1.16.5's start code line for
>       line; <b>nether fossils</b> ({@link NetherFossils}) in soul sand valleys.</li>
>   <li>Their blocks, mobs and loot through Backport Core's {@link ModernPalette} ({@link StructurePalette},
>       {@link StructureLoot}); the bastion advancements through {@link StructureEvents}.</li>
> </ul>
> Everything is placed from the populate step by Core's {@link ScatteredStructure} driver: no chunk generator is
> touched, and nothing is built in chunks generated before.

### `StructureEvents`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/StructureEvents.java`

> The bastion advancements' events (stream P's JSON): {@code enter_bastion} for <i>Those Were the Days</i>, and the
> {@code loot_bastion_*} events for <i>War Pigs</i>, fired by the loot tables' {@code advancement_event} condition.
>
> <p>1.16 tests its location criterion once a second ({@code ServerPlayerEntity.tick}, every 20 ticks): inside a
> piece of a bastion, not just its outer box ({@code LocationPredicate}'s {@code feature} asks
> {@code getStructureAt(pos, true, ...)}). Same here.

### `StructureLoot`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/StructureLoot.java`

> The chests: 1.16.5's five tables (four bastion ones and the ruined portal's), written as 1.12.2 tables by
> {@code tools/structure/generate.py}, plus today's lodestones in ruined portal chests (current Java; no weight 1.16 had
> changed since). The files' {@code LootTable} names point at them through {@link ModernPalette#lootTable}.
>
> <p>A 1.12.2 table that names an item nobody registers fails as a whole, and these name other streams' items and
> other mods' (Village &amp; Pillage's crossbow and bell). So such an entry names a vanilla stand-in and three small
> extensions do the rest, by name, when the table is rolled:
> <ul>
>   <li>{@code retrofuturenetherupdate:item_exists} (condition): true if one of {@code items} is registered, so an item
>       nobody adds drops out of the pool, as if 1.16's table did not have it;</li>
>   <li>{@code retrofuturenetherupdate:set_item} (function): the first of {@code items} that is registered;</li>
>   <li>{@code retrofuturenetherupdate:enchant_randomly} (function): 1.16's {@code enchant_randomly} from a list by name
>       (Soul Speed is stream L's).</li>
> </ul>
> And {@code retrofuturenetherupdate:advancement_event} (a pool condition that is always false): fires the
> {@code common.Triggers} event for the player the chest is opened by, which <i>War Pigs</i> waits for, as 1.16's
> {@code player_generates_container_loot} does. It draws nothing from the random, so the loot is the same.

### `StructurePalette`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/StructurePalette.java`

> Where the 1.16 blocks and mobs of the bastion, ruined portal and fossil files come from, through Backport Core's
> {@link ModernPalette}.
>
> <ul>
>   <li>This mod's blocks are named as 1.16 names them, so listing it as a source serves most: the blackstone and
>       basalt families (S), crying obsidian and nether gold ore (U), and so on.</li>
>   <li>Chain: Core reads a file's {@code minecraft:chain} by today's name, {@code minecraft:iron_chain}; U's chain.</li>
>   <li>Slabs: Core 1.1.0 reads {@code type} into the family's 1.12.2 slabs (a {@code _slab} with {@code half}, a
>       separate {@code _double_slab}) and a slab named without a type as its default, a bottom half. So this mod's
>       blackstone slabs (S), Village &amp; Pillage's smooth quartz, mossy stone brick and 1.14 stone slabs (or this
>       mod's copies without it) and 1.12.2's own stone and stone brick slabs need no mapping here.</li>
>   <li>Lanterns and stone brick walls are Village &amp; Pillage's (already a Core source), or this mod's copies.</li>
>   <li>Mobs: hoglins (H) and piglins and brutes (P), by name, only once they are registered.</li>
> </ul>

## com.canoestudio.retrofuturenetherupdate.worldgen

### `Placement116`

`src/main/java/com/canoestudio/retrofuturenetherupdate/worldgen/Placement116.java`

> 1.16's overworld structure placement, for Backport Core's placement table (the newest installed version's
> numbers win), so a world with this mod matches 1.16.5's seed maps. Every number is 1.16.5's own, read from
> its decompiled code ({@code DimensionStructuresSettings.DEFAULTS}, {@code ChunkGenerator}, {@code BiomeMaker},
> {@code OverworldBiomeProvider}) and checked against Backport Core's vanilla oracle ({@code Oracle1165OW}).
>
> <ul>
>   <li>Villages 32/8 (salt 10387312), outposts 32/8 (165745296), the four temples 32/8 (14357617 desert pyramid,
>       14357618 igloo, 14357619 jungle temple, 14357620 witch hut), monument 32/5 (10387313) and mansion 80/20
>       (10387319), both triangular; and 1.16's wider ocean grids: shipwrecks 24/4 (165745295), ocean ruins 20/8
>       (14357621). Ruined portals (40/15, salt 34222645) are this mod's own ({@code structure/RuinedPortals}).</li>
>   <li>{@code ChunkGenerator.createStructures} reads one biome per chunk, the 1:4 cell at (4x + 2, 0, 4z + 2),
>       and tries the structures that biome lists; so every single-biome check reads that cell. The monument's
>       and the mansion's squares around block (9, 9) are unchanged.</li>
>   <li>Strongholds: {@code generateStrongholds} takes the biomes of the overworld biome source's
>       {@code possibleBiomes()} that have strongholds, and 1.16.5's list leaves out the bamboo jungles (both
>       still list strongholds, but the source never names them); the mushroom field shore is in.</li>
>   <li>Outposts ask only the village grid for a village within ten chunks
>       ({@code PillagerOutpostStructure.isNearVillage}); Village &amp; Pillage reads that from the version.</li>
> </ul>
> The spawn biomes (1.16's {@code playerSpawnFriendly}: plains, forest, taiga, wooded hills, taiga hills, jungle,
> jungle hills) are 1.12.2's seven, and the biome search is 1.13's (Backport Core's P8); the block-scale biome is
> 1.15's zoom (Core, from 1.15 on).

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturenetherupdate/ModConfig.java`

- **L490-L490** [Javadoc] → `public enum OtherMods`
  > {@code biomes.otherMods}: whose biomes a nether another mod has replaced gets.
- **L537-L537** [Javadoc] → `public static final class EventHandler`
  > Saves edits made in the in-game config screen.

### `RetroFutureNetherUpdate`

`src/main/java/com/canoestudio/retrofuturenetherupdate/RetroFutureNetherUpdate.java`

- **L35-L39** [Javadoc] → `public static final BiomeWeights BIOME_WEIGHTS`
  > How much room each nether biome takes: this mod's lines in Backport Core's one {@code biomes.weights} list (Core
  > 1.6.0), in the Nether tab of Core's Biome Weights page. Core read this mod's own list, from before, across once.
  > The 1.16 nether reads them as before ({@code BiomeContent.weights}).
- **L130-L134** [Javadoc] → `public void serverStarted(FMLServerStartedEvent event)`
  > Starts the headless self-test when a test build asks for one ({@code -Pselftest=<stream>}).
  >
  > <p>Reached by name, so a release jar - which has no test classes - never links against them.

### `JukeboxTransformer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/JukeboxTransformer.java`

- **L22-L22** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `MechanicsTransformer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/MechanicsTransformer.java`

- **L37-L37** [Javadoc] → `public static volatile boolean appliedP5`
  > P5 to P11, set once each is patched; the self-test reads them.
- **L292-L292** [Javadoc] → `private static AbstractInsnNode next(AbstractInsnNode i)`
  > @return the next real instruction (labels, lines and frames skipped)

### `PigZombieTransformer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/PigZombieTransformer.java`

- **L21-L21** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `SmallChangesTransformer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/asm/SmallChangesTransformer.java`

- **L34-L34** [Javadoc] → `public static volatile boolean appliedP12`
  > Set once each patch is in; the self-test reads them.
- **L44-L44** [Javadoc] → `public static volatile boolean appliedP14Hoe`
  > P14's second half: {@code ItemHoe.getItemEnchantability}.
- **L46-L46** [Javadoc] → `public static volatile int appliedP21`
  > P21 has two classes; one count per class patched.
- **L53-L53** [Javadoc] → `public static volatile int appliedP27`
  > P27 has two classes; one count per class patched.
- **L55-L55** [Javadoc] → `public static volatile int appliedP28`
  > P28 has two classes; one count per class patched.
- **L170-L170** [Javadoc] → `private static byte[] enchantmentType(String name, byte[] bytes)`
  > The enum constant whose test is {@code item instanceof ItemTool} is DIGGER; the others are left alone.
- **L198-L202** [Javadoc] → `private static byte[] hoe(byte[] bytes)`
  > 1.16's hoe is a {@code TieredItem}: its enchantability is its tier's. 1.12.2's {@code ItemHoe} keeps
  > {@code Item}'s 0, which the enchanting table takes as "cannot be enchanted". Named as the class's own
  > {@code onItemUse} shows the environment to be.
- **L362-L365** [Javadoc] → `private static byte[] suffocation(String name, byte[] bytes)`
  > Adds {@code causesSuffocation(IBlockState)}, named as the class's own {@code isFullCube} override shows the
  > environment to be (MCP or SRG).
- **L482-L482** [Javadoc] → `private static byte[] attach(byte[] bytes, String cls, String mcp, String srg, String desc)`
  > The one {@code IBlockState.canProvidePower()} call of the attach check becomes {@code SmallHooks.attachRefusesPower}.
- **L505-L505** [Javadoc] → `private static byte[] drown(String name, byte[] bytes)`
  > {@code updateTick}'s head: {@code if (SmallHooks.drown(world, pos)) return;}.
- **L526-L526** [Javadoc] → `private static byte[] entity(byte[] bytes)`
  > {@code if (block != Blocks.LADDER) d16 = 0}: the comparison becomes {@code SmallHooks.climbable(block, LADDER)}.
- **L587-L587** [Javadoc] → `private static AbstractInsnNode previous(AbstractInsnNode i)`
  > @return the previous real instruction (labels, lines and frames skipped)
- **L596-L596** [Javadoc] → `private static AbstractInsnNode next(AbstractInsnNode i)`
  > @return the next real instruction

### `BabyModels`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/BabyModels.java`

- **L24-L24** [Javadoc] → `private static volatile Boolean forced`
  > Set only by the client self-test, to draw both looks without Game Drops Backport installed.
- **L27-L27** [Javadoc] → `public static void force(Boolean on)`
  > Self-tests only: true or false forces the models on or off, null goes back to the settings.
- **L32-L32** [Javadoc] → `public static boolean active()`
  > @return true while babies draw with 26.1's models

### `NetherBabies`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/NetherBabies.java`

- **L22-L22** [Javadoc] → `private static final float PIGLIN_HEAD_SCALE`
  > {@code PiglinRenderer.PIGLIN_CUSTOM_HEAD_TRANSFORMS}.
- **L42-L42** [Javadoc] → `public static <T extends EntityLiving> Render<T> hoglin(RenderManager manager, Render<T> adult, String texture)`
  > {@code HoglinRenderer} / {@code ZoglinRenderer}: {@code hoglin_baby} or {@code zoglin_baby}, shadow 0.7.
- **L59-L59** [Javadoc] → `public static Render<EntityStrider> strider(RenderManager manager, Render<EntityStrider> adult)`
  > {@code StriderRenderer}: {@code strider_baby}, {@code strider_cold_baby} while cold; a further halved shadow.
- **L82-L82** [Javadoc] → `public static <T extends AbstractPiglin> Render<T> piglin(RenderManager manager, Render<T> adult)`
  > {@code PiglinRenderer} for a baby piglin: {@code piglin_baby}, armor, head item, held items, shadow 0.5.
- **L103-L103** [Javadoc] → `public static Render<EntityPigZombie> zombifiedPiglin(RenderManager manager, Render<EntityPigZombie> adult)`
  > {@code ZombifiedPiglinRenderer} for a baby: {@code zombified_piglin_baby}, armor, head item, held items.
- **L117-L117** [Javadoc] → `private static void humanoidLayers(BabyRender<?> render, BabyHumanoidModel model, BabyHumanoidModel.Kind kind)`
  > {@code HumanoidMobRenderer}'s layers: armor, the head item (piglin transforms), held items.

### `BabyHoglinModel`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/model/BabyHoglinModel.java`

- **L41-L41** [Javadoc] → `static LayerDefinition createBodyLayer()`
  > 26.3's {@code BabyHoglinModel.createBodyLayer}.

### `BabyHumanoidModel`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/model/BabyHumanoidModel.java`

- **L29-L29** [Javadoc] → `public enum Kind`
  > Which of 26.3's two baby piglin models this is.
- **L36-L36** [Javadoc] → `private static final float BABY_EAR_ANGLE`
  > {@code AbstractPiglinModel.BABY_EAR_ANGLE_IN_DEGREES}.
- **L64-L64** [Javadoc] → `public static BabyHumanoidModel create(Kind kind)`
  > 26.3's {@code BabyPiglinModel} or {@code BabyZombifiedPiglinModel} (one mesh); both render translucent.
- **L69-L69** [Javadoc] → `public static BabyHumanoidModel armor(EntityEquipmentSlot slot, Kind kind)`
  > {@code AbstractPiglinModel.createBabyArmorMeshSet}: the model for one slot, earless.
- **L103-L103** [Javadoc] → `static LayerDefinition createPiglinLayer()`
  > 26.3's {@code BabyPiglinModel.createBodyLayer}, which {@code BabyZombifiedPiglinModel} uses.
- **L132-L132** [Javadoc] → `private static MeshDefinition createBabyArmorMesh(CubeDeformation g, PartPose armOffset)`
  > 26.3's {@code HumanoidModel.createBabyArmorMesh}, part names as the jar has them.
- **L242-L242** [Javadoc] → `private void piglinPose(EntityLiving e, PiglinAction action, EnumHandSide mainArm, float ageInTicks)`
  > {@code PiglinModel.setupAnim} after its super call.
- **L297-L297** [Javadoc] → `private static void poseArm(ModelPart arm, boolean holding)`
  > {@code ArmPose.EMPTY} or {@code ArmPose.ITEM}.
- **L305-L305** [Javadoc] → `private void setupAttackAnimation(EntityLiving e, EnumHandSide mainArm)`
  > {@code HumanoidModel.setupAttackAnimation}: a plain swing.
- **L333-L333** [Javadoc] → `private void animateZombieArms(EntityLiving e)`
  > {@code AnimationUtils.animateZombieArms} for a baby: arms raised only with nothing in the main hand.
- **L351-L351** [Javadoc] → `private void swingWeaponDown(EnumHandSide mainArm, float attackTime, float ageInTicks)`
  > {@code AnimationUtils.swingWeaponDown}, with its {@code bobArms}.

### `BabyStriderModel`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/model/BabyStriderModel.java`

- **L34-L34** [Javadoc] → `static LayerDefinition createBodyLayer()`
  > 26.3's {@code BabyStriderModel.createBodyLayer}.

### `BabyArmorLayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/render/BabyArmorLayer.java`

- **L36-L36** [Javadoc] → `private static boolean isVanilla(ItemArmor armor)`
  > Vanilla armor in vanilla materials, and this mod's netherite armor: the ones whose baby textures 26.3 has.
- **L41-L41** [Javadoc] → `private static String texture(ItemArmor armor)`
  > @return the {@code humanoid_baby} texture name, or null for armor 26.3 has none for
- **L63-L63** [Javadoc] → `public static boolean isSupported(EntityLivingBase entity)`
  > False when the entity wears armor this layer can't draw as 26.3 does (modded armor).

### `BabyHeadLayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/render/BabyHeadLayer.java`

- **L35-L38** [Javadoc] → `public BabyHeadLayer(HeadedModel model, float yOffset, float skullYOffset, float horizontalScale, float headLayerScale)`
  > {@code CustomHeadLayer.Transforms}: (0, 0, 1) by default, villagers (-0.1171875, -0.07421875, 1); and the
  > model's {@code getCustomHeadLayerScale}.
- **L80-L80** [Javadoc] → `private static GameProfile profile(ItemStack stack)`
  > The skull owner, as 1.12's {@code LayerCustomHead} resolves it.

### `BabyHeldItemLayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/render/BabyHeldItemLayer.java`

- **L13-L13** [Javadoc] → `public final class BabyHeldItemLayer implements LayerRenderer<EntityLivingBase>`
  > 26.3's {@code ItemInHandLayer} for babies: items at the hand with the baby offset (0, 1, -4.5)/16.

### `BabyRender`

`src/main/java/com/canoestudio/retrofuturenetherupdate/babies/client/render/BabyRender.java`

- **L13-L13** [Javadoc] → `public interface Texture<T>`
  > Chooses a baby's texture.
- **L20-L22** [Javadoc] → `public BabyRender(RenderManager manager, ModelBase model, float shadow, Texture<T> texture)`
  > @param shadow 26.3's shadow radius for the adult; 1.12 halves it for children as 26.3 does
- **L28-L28** [Javadoc] → `public static ResourceLocation tex(String path)`
  > @return {@code retrofuturenetherupdate:textures/entity/<path>.png}
- **L42-L42** [Javadoc] → `public boolean handles(T entity)`
  > Whether this renderer can draw the entity as 26.3 does; otherwise vanilla's draws it.

### `BiomeContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/BiomeContent.java`

- **L47-L47** [Javadoc] → `public static boolean providerReplaced()`
  > @return true while dimension -1 uses this mod's provider (false while the loaded world keeps another mod's nether)
- **L70-L70** [Javadoc] → `public static void postInit()`
  > Called from post-init, when every entity is registered and other mods have set up their dimensions.
- **L97-L97** [Javadoc] → `public static String nameKey(NetherBiomes.Kind kind)`
  > The lang key of a nether biome's name: {@code biome.retrofuturenetherupdate.<id>}, nether wastes included.
- **L102-L102** [Javadoc] → `public static void names(java.util.function.Function<String, String> translate)`
  > Sets the five biomes' names (vanilla's hell's too) from a translator; the client calls it again on reload.
- **L145-L145** [Javadoc] → `private static void add(@Nullable Biome biome, String name, EnumCreatureType type, int weight, int min, int max)`
  > Adds a spawn of this mod's entity {@code name}, if it is registered (its stream may be off).
- **L161-L161** [Javadoc] → `static Class<? extends Entity> entity(String name)`
  > @return the class of this mod's entity, or null
- **L172-L175** [Javadoc] → `public static boolean netherIsVanilla(DimensionType type)`
  > @return true if dimension -1 is still vanilla's: its type is {@code NETHER}, or makes exactly a
  > {@link WorldProviderHell} (and not this mod's provider already)
- **L220-L224** [Javadoc] → `public static Map<NetherBiomes.Kind, Float> weights()`
  > Backport Core's {@code biomes.weights} for the nether biomes as kind -> weight (Core 1.6.0; this mod's own list
  > before). The number is parsed as a float, as it always was; missing or unreadable entries are left out, which
  > {@link NetherBiomeSource} reads as 1.
- **L249-L252** [Javadoc] → `public static NetherBiomes.Kind decorationKind(net.minecraft.world.World world, int chunkX, int chunkZ)`
  > @return the biome a nether chunk is decorated as: the one at its +16 corner, as {@code ChunkGeneratorHell}; null
  > where that is another mod's biome (it decorates itself)
- **L263-L263** [Javadoc] → `public static final class TerrainEvents`
  > Turns off what 1.16 leaves out. Registered on the terrain-generation bus, where these events are posted.
- **L285-L285** [Javadoc] → `public static final class WastesEvents`
  > Nether wastes is vanilla's hell, whose own decorator does nothing: its 1.16 additions come in here.

### `NetherApiCompat`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherApiCompat.java`

- **L21-L21** [Javadoc] → `private static final int BASE_WEIGHT`
  > Nether API's own hell weight ({@code hellWeight} in its config, 8 by default).
- **L30-L30** [Javadoc] → `public static boolean loaded()`
  > @return true if Nether API is installed (and stream V is on)
- **L35-L35** [Javadoc] → `public static boolean hosts(World world)`
  > @return true if a world's biomes come from Nether API's nether biome provider (or a subclass of it)
- **L49-L49** [Javadoc] → `static void postInit()`
  > From {@link BiomeContent#postInit}: after Nether API's transformer has made every hell biome netherrack.
- **L77-L77** [Javadoc] → `static int weight(NetherBiomes.Kind kind, Map<NetherBiomes.Kind, Float> weights)`
  > Nether API's weight for one of the four biomes, or 0 to leave it out.
- **L87-L87** [Javadoc] → `public static final class Events`
  > Nether API posts this on the Forge bus when it builds a nether's biome registry (each time a server starts).

### `NetherBiome`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherBiome.java`

- **L50-L50** [Javadoc] → `public void decorate(World world, Random rand, BlockPos pos)`
  > Called by the nether's chunk generator for the chunk being populated (its biome at the chunk's +16 corner).

### `NetherBiomeSource`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherBiomeSource.java`

- **L21-L21** [Javadoc] → `public static final int COLUMN_Y`
  > The y whose fuzzed biome a 1.12.2 column stores: the middle of the nether's 128 blocks.
- **L24-L24** [Javadoc] → `static final class Point`
  > One parameter point of the preset, as {@code Biome.Attributes}.
- **L44-L44** [Javadoc] → `float fitness(float t, float h, float a, float w)`
  > {@code Biome.Attributes.fitness}, in float as vanilla computes it; the sampled offset is always 0.
- **L53-L53** [Javadoc] → `static List<Point> points(Map<NetherBiomes.Kind, Float> weights, boolean registeredOnly)`
  > {@code NetherBiomeProvider.Preset.NETHER}'s points, in vanilla's order (the first wins a tie).
- **L84-L84** [Javadoc] → `private final List<OtherNethers.Region> regions`
  > Other mods' regions (region 1 first), or empty.
- **L89-L89** [Javadoc] → `private final Map<Long, Biome[]> columns`
  > chunk (as a long) -> its 256 column biomes, most recently used last
- **L101-L101** [Javadoc] → `public NetherBiomeSource(long seed, Map<NetherBiomes.Kind, Float> weights, boolean registeredOnly)`
  > @param registeredOnly leave out biomes that are not registered (false: always vanilla's five, for dumps)
- **L106-L106** [Javadoc] → `public NetherBiomeSource(final long seed, Map<NetherBiomes.Kind, Float> weights, boolean registeredOnly, List<OtherNethers.Region> regions)`
  > @param regions other mods' regions, region 1 first (empty: 1.16's nether alone)
- **L135-L135** [Javadoc] → `public int region(int qx, int qz)`
  > @return the TerraBlender region of a quart column: 0 is vanilla's, n is {@code regions().get(n - 1)}
- **L140-L143** [Javadoc] → `public Biome noiseBiome(int qx, int qz)`
  > The noise biome of a quart column: 1.16's point ({@link #noiseKind}), as the column's region names it - another
  > mod's biome in that slot, or 1.16's own.
- **L160-L160** [Javadoc] → `public NetherBiomes.Kind noiseKind(int qx, int qy, int qz)`
  > {@code NetherBiomeProvider.getNoiseBiome} at quart coordinates (block coordinates divided by 4).
- **L178-L178** [Javadoc] → `public NetherBiomes.Kind blockKind(int x, int y, int z)`
  > The biome at a block, through 1.16's {@code FuzzedBiomeMagnifier}.
- **L238-L238** [Javadoc] → `public Biome[] chunk(int cx, int cz)`
  > @return the 256 column biomes of a chunk, indexed {@code z << 4 | x} as 1.12.2's biome arrays are
- **L263-L263** [Javadoc] → `private Biome blockBiomeCached(Biome[] cells, int qx0, int qz0, int x, int y, int z)`
  > The biome at a block ({@link #blockKind}'s cell, then {@link #noiseBiome}), cells memoized over a chunk.
- **L301-L304** [Javadoc] → `public static void dump(long seed, int qx0, int qz0, int n, java.io.PrintWriter out)`
  > Writes the noise biomes of an n x n area at 4-block resolution (quart x from qx0, z from qz0; y is ignored) as
  > 1.16.5's numeric biome ids, one row per z, for comparison with seed tools at scale 4.

### `NetherBiomes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherBiomes.java`

- **L14-L14** [Javadoc] → `public enum Kind`
  > The five 1.16 nether biomes, with their 1.16.5 ids, fog colors and ambient particles.
- **L22-L22** [Javadoc] → `public final String id`
  > 1.16's registry path ({@code minecraft:<id>} there; ours, but for nether wastes, here).
- **L24-L24** [Javadoc] → `public final int vanillaId`
  > 1.16.5's numeric biome id, as seed tools number them.
- **L26-L26** [Javadoc] → `public final int fogColor`
  > {@code BiomeAmbience.fogColor}, 0xRRGGBB.
- **L28-L28** [Javadoc] → `public final Particle particle`
  > The ambient particle, or null.
- **L31-L31** [Javadoc] → `public final float particleChance`
  > {@code ParticleEffectAmbience.probability}: the chance per sampled position per tick.
- **L53-L53** [Javadoc] → `public enum Particle`
  > The four ambient particles 1.16's nether biomes give off.
- **L67-L67** [Javadoc] → `public static Biome biome(Kind kind)`
  > @return the biome of a kind: vanilla's hell for nether wastes, null for one of ours not registered
- **L78-L78** [Javadoc] → `public static Kind of(@Nullable Biome biome)`
  > @return the nether biome a biome is, or null for any other biome (another mod's nether biomes too)
- **L93-L96** [Javadoc] → `public static Kind at(World world, BlockPos pos)`
  > @return the nether biome at a position, or null where the biome is none of the five (outside the nether,
  > or another mod's biome). Reads the chunk's stored biome when it is loaded, as {@code World.getBiome} does.
- **L102-L102** [Javadoc] → `public static boolean active(World world)`
  > @return true if this world's biomes come from this mod's 1.16 biome source (the nether, with V on)
- **L107-L110** [Javadoc] → `public static boolean decorates(World world)`
  > @return true if this mod's 1.16 decoration runs in this world: its own nether, or Nether API's nether, which this
  > mod's biomes join ({@link NetherApiCompat})

### `NetherDecorator`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherDecorator.java`

- **L36-L36** [Javadoc] → `public static final class Region`
  > The four chunks a population may touch, x and z from {@code min} (inclusive) to {@code min + 32}.
- **L66-L69** [Javadoc] → `public boolean writable(BlockPos p)`
  > @return true if a block may be placed here: inside, and not on the region's outer ring, since placing a
  > block reads its neighbors (observers, liquids mixing, fire) and those must be inside too
- **L75-L75** [Javadoc] → `public void set(BlockPos p, IBlockState state)`
  > Places a block without neighbor or observer updates (flags 2 | 16), or drops it where not writable.
- **L82-L82** [Javadoc] → `public int height(int x, int z)`
  > World.getHeight: the top block's y + 1 in the column (the nether's bedrock roof: 128).
- **L88-L88** [Javadoc] → `public interface Feature`
  > A feature placed at one position; returns whether it placed anything (as 1.16's {@code Feature.place}).
- **L93-L93** [Javadoc] → `static IBlockState upright(IBlockState state)`
  > @return a pillar block's state standing upright (1.12.2's {@code BlockRotatedPillar} defaults to X)
- **L100-L100** [Javadoc] → `public static void decorate(NetherBiomes.Kind kind, World world, Random rand, int chunkX, int chunkZ)`
  > Decorates the populated area of chunk (chunkX, chunkZ) as the given biome.
- **L179-L179** [Javadoc] → `public static final class Blocks16`
  > Other streams' blocks, by name; null (or false) when that stream is switched off.
- **L222-L222** [Javadoc] → `private static BlockPos squared(Random rand, BlockPos origin, int minY, int range)`
  > {@code .squared()} then a range: x and z in the chunk, then y from minY to minY + range - 1, in 1.16's order.
- **L229-L229** [Javadoc] → `private static void ranged(Region r, Random rand, BlockPos origin, int count, int height, Feature f)`
  > {@code .range(height).squared().count(count)}: each try at x, z in the chunk and y from 0 to height - 1.
- **L239-L242** [Javadoc] → `public static void multilayer(Region r, Random rand, BlockPos origin, int count, Feature f)`
  > 1.16's {@code CountMultilayerPlacement}: count tries on the topmost floor of random columns, then count on the
  > floor below that, and so on until a layer places nothing.
- **L289-L289** [Javadoc] → `private static void ore(Region r, Random rand, BlockPos origin, IBlockState state, int size, int count, int minY, int range)`
  > WorldGenMinable over netherrack, positions as 1.12.2's own ores take them (it adds 8 itself).
- **L298-L298** [Javadoc] → `private static void gravelOre(Region r, Random rand, BlockPos origin)`
  > {@code ORE_GRAVEL_NETHER}: 2 veins of 33 at y 5-41, in every biome but basalt deltas.
- **L303-L303** [Javadoc] → `private static void defaultMushrooms(Region r, Random rand, BlockPos origin)`
  > {@code BROWN_MUSHROOM_NORMAL} (1 in 4) and {@code RED_MUSHROOM_NORMAL} (1 in 8), y up to twice the top.
- **L327-L327** [Javadoc] → `private static boolean patch(Region r, Random rand, BlockPos pos, IBlockState state, Block onlyOn)`
  > {@code RandomPatchFeature} without projection: 64 tries within 7 across and 3 up or down.
- **L348-L348** [Javadoc] → `private static void firePatches(Region r, Random rand, BlockPos origin, IBlockState fire, IBlockState soil)`
  > {@code PATCH_SOUL_FIRE}: the fire placement (1 to 10 tries, y 4-123) of patches on soul soil only.
- **L356-L356** [Javadoc] → `private static void deltaSprings(Region r, Random rand, BlockPos origin, Blocks16 b)`
  > {@code SPRING_DELTA}, 16 per chunk at y 4-123, in place of the open springs 1.16 leaves out of deltas.
- **L367-L367** [Javadoc] → `public static boolean spring(Region r, Random rand, BlockPos pos, Set<Block> valid, boolean needsBlockBelow, int rockCount, int holeCount)`
  > 1.16's {@code SpringFeature} for lava.
- **L399-L399** [Javadoc] → `public static boolean basaltPillar(Region r, Random rand, BlockPos pos, IBlockState basalt)`
  > 1.16's {@code BasaltPillarFeature}: hangs from a ceiling down to the floor, with a ragged base.
- **L462-L462** [Javadoc] → `private static int spread(Random rand, int base, int spread)`
  > {@code FeatureSpread.of(base, spread).sample}.
- **L471-L471** [Javadoc] → `public static boolean basaltColumns(Region r, Random rand, BlockPos pos, int reachBase, int reachSpread, int heightBase, int heightSpread, IBlockState basalt)`
  > 1.16's {@code BasaltColumnFeature}, reach and height as {@code FeatureSpread}s.
- **L566-L569** [Javadoc] → `public static List<BlockPos> withinManhattan(BlockPos c, int xs, int ys, int zs)`
  > 1.16's {@code BlockPos.withinManhattan}: every offset within the box, nearest (Manhattan) first, in vanilla's
  > order inside each distance.
- **L594-L594** [Javadoc] → `public static boolean delta(Region r, Random rand, BlockPos pos)`
  > 1.16's {@code BasaltDeltasStructure} with {@code DELTA}'s config: lava pools (3-7 across) with magma rims (0-2).
- **L639-L639** [Javadoc] → `public static boolean replaceBlob(Region r, Random rand, BlockPos pos, IBlockState with)`
  > 1.16's {@code NetherackBlobReplacementStructure}: radius 3-7 (Manhattan) of netherrack turned into a block.
- **L671-L674** [Javadoc] → `public static boolean twistingVines(Region r, Random rand, BlockPos pos, Blocks16 b)`
  > 1.16's {@code TwistingVineFeature} (spread 8, height 4, length up to 8), through the region: its 8-block spread
  > reaches the region's edge, which stream F's version (written for bone meal) does not guard.
- **L707-L707** [Javadoc] → `private static int nextInt(Random rand, int min, int max)`
  > {@code MathHelper.nextInt(random, min, max)}.
- **L731-L731** [Javadoc] → `public static boolean weepingVines(Region r, Random rand, BlockPos pos)`
  > 1.16's {@code WeepingVineFeature}: a clump of nether wart on the ceiling, with weeping vines hanging from it.

### `NetherLightRepair`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherLightRepair.java`

- **L32-L32** [Javadoc] → `static final int PER_TICK`
  > At most this many queued chunks are scanned per tick per world, so a burst of generation is spread out.
- **L51-L51** [Javadoc] → `public static void loaded(net.minecraftforge.event.world.ChunkEvent.Load event)`
  > A nether chunk loaded from a save is checked too, so chunks generated before this fix are repaired.
- **L98-L98** [Javadoc] → `public static int repair(World world, Chunk chunk)`
  > @return how many light sources were relit in the chunk
- **L149-L149** [Javadoc] → `public static int queued(World world)`
  > @return how many chunks are waiting, for the self-test

### `NetherMode`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherMode.java`

- **L24-L24** [Javadoc] → `private static DimensionType ours`
  > This mod's dimension type; null until post-init made it (or never, with no nether or the biomes off).
- **L27-L27** [Javadoc] → `private static DimensionType theirs`
  > The other mod's dimension type; null when the nether was vanilla's.
- **L35-L35** [Javadoc] → `static void init(DimensionType oursType, @Nullable DimensionType theirsType)`
  > Called once from post-init with the two dimension types, then applies the setting until a world loads.
- **L42-L42** [Javadoc] → `public static boolean otherNether()`
  > @return true when another mod has replaced the nether, so a world's mode decides anything
- **L47-L47** [Javadoc] → `public static ModConfig.OtherMods current()`
  > @return the mode in use: the loaded world's, or the setting before any world has loaded
- **L53-L53** [Javadoc] → `static void apply(ModConfig.OtherMods mode)`
  > Registers dimension -1 for a mode. Without another mod's nether every mode is this mod's provider.
- **L75-L75** [Javadoc] → `public static final class Data extends WorldSavedData`
  > The saved mode.
- **L120-L120** [Javadoc] → `public static ModConfig.OtherMods saved(World overworld)`
  > @return this world's saved mode, or null
- **L127-L127** [Javadoc] → `public static void save(World overworld, ModConfig.OtherMods mode)`
  > Saves a world's mode, and writes it at once (a crash before the next save must not lose it).
- **L143-L143** [Javadoc] → `static boolean netherGenerated(World overworld)`
  > @return true when the world's nether has chunks on disk already
- **L150-L150** [Javadoc] → `public static void load(WorldEvent.Load event)`
  > The overworld loads: decide its mode, before the nether is made.
- **L181-L181** [Javadoc] → `public static void reset()`
  > The server stopped: back to the setting, for the next world (or a server the client joins).
- **L186-L186** [Javadoc] → `public static String id(ModConfig.OtherMods mode)`
  > @return the mode's lower-case name, as the command takes it

### `NetherSurfaces`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/NetherSurfaces.java`

- **L40-L40** [Javadoc] → `private final NoiseGeneratorPerlin stoneNoise`
  > The stone noise other mods' {@code genTerrainBlocks} take, as Biomes O' Plenty's nether generator makes it.
- **L125-L125** [Javadoc] → `private static void build(ChunkGeneratorHell gen, int seaLevel, int cx, int cz, ChunkPrimer primer, Biome[] biomes, NetherSurfaces s) throws ReflectiveOperationException`
  > Everything after the event check of vanilla's {@code buildSurfaces}, per column.
- **L174-L177** [Javadoc] → `private void otherMods(net.minecraft.world.World world, ChunkGeneratorHell gen, int cx, int cz, ChunkPrimer primer, Biome[] biomes) throws ReflectiveOperationException`
  > Other mods' biomes lay their own blocks over vanilla's surface: {@code ChunkGeneratorHellBOP.replaceBlocksForBiome}'s
  > loop (x outer, with the world x and z it passes), the generator's random, and its stone noise.
- **L197-L197** [Javadoc] → `private static void vanillaColumn(Random rand, IBlockState[] col, double slowsand, double gravel, double depth, int i)`
  > One column of 1.12.2's {@code ChunkGeneratorHell.buildSurfaces}, same random calls in the same order.
- **L253-L253** [Javadoc] → `private static final class Doubles`
  > A column's share of 1.16's per-chunk surface random.
- **L268-L272** [Javadoc] → `private void modernColumn(NetherBiomes.Kind kind, Surfaces states, IBlockState[] col, int cx, int cz, int lx, int lz)`
  > Runs the 1.16 builder of a kind on one column. 1.16 visits columns x outer, z inner with one random for the
  > chunk ({@code setBaseChunkSeed}); every nether builder (nether, forests, valleys) takes exactly three doubles
  > from it per column, so a column's doubles are found by its place in that order.
- **L310-L310** [Javadoc] → `private void forest(Doubles rand, IBlockState[] col, int x, int z, double noise, IBlockState topMaterial, IBlockState underMaterial, IBlockState wartMaterial)`
  > {@code NetherForestsSurfaceBuilder.apply}: top = nylium, under = netherrack, "underwater" = wart block.
- **L351-L351** [Javadoc] → `private void valley(Doubles rand, IBlockState[] col, int x, int z, double noise, IBlockState[] floorStates, IBlockState[] ceilingStates, Noise.Octaves[] floorNoises, Noise.Octaves[] ceilingNoises`
  > {@code ValleySurfaceBuilder.apply} for soul sand valleys and basalt deltas; gravel is the patch block of both.
- **L381-L381** [Javadoc] → `private static IBlockState pick(IBlockState[] states, Noise.Octaves[] noises, int x, int z)`
  > The state whose noise is highest at (x, 32, z): {@code stream().max(...)} over an ordered map.
- **L395-L395** [Javadoc] → `static final class Surfaces`
  > Other streams' surface blocks by name, each with its vanilla fallback when that stream is off.

### `Noise`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/Noise.java`

- **L10-L10** [Javadoc] → `public static double improved(long seed, double x, double y, double z)`
  > One {@code ImprovedNoiseGenerator} sample for a fresh random of this seed (for the self-test's cross-check).
- **L15-L15** [Javadoc] → `private static final int[][] GRADIENT`
  > 1.16's {@code SimplexNoiseGenerator.GRADIENT}.
- **L19-L19** [Javadoc] → `static void skip(Random rand, int steps)`
  > {@code SharedSeedRandom.consumeCount}: each step is one {@code next(bits)} of the generator.
- **L52-L52** [Javadoc] → `static final class Improved`
  > 1.16's {@code ImprovedNoiseGenerator}.
- **L125-L125** [Javadoc] → `static final class Octaves`
  > 1.16's {@code OctavesNoiseGenerator}.
- **L132-L132** [Javadoc] → `static Octaves ofOctaves(Random rand, int... octaves)`
  > From a set of octaves, as {@code new OctavesNoiseGenerator(random, IntStream / List)}.
- **L148-L148** [Javadoc] → `Octaves(Random rand, int firstOctave, double[] amplitudes)`
  > As {@code OctavesNoiseGenerator.create(random, firstOctave, amplitudes)}.
- **L199-L199** [Javadoc] → `double surface(double x, double y, double yScale, double yMax)`
  > {@code getSurfaceNoiseValue(x, y, yScale, yMax)}: the surface depth noise.
- **L209-L209** [Javadoc] → `static final class MaxMin`
  > 1.16's {@code MaxMinNoiseMixer}: two octave noises summed, scaled to a standard deviation near 1/6.

### `OtherNethers`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/OtherNethers.java`

- **L23-L23** [Javadoc] → `public static final int VANILLA_WEIGHT`
  > TerraBlender's vanilla_nether_region_weight and nether_region_size.
- **L29-L29** [Javadoc] → `public static final class Region`
  > A region: who it is from, its biome per 1.16 slot (null: 1.16's own), and its weight.
- **L70-L70** [Javadoc] → `private static volatile boolean active`
  > Whether this world's mode is BOTH: otherwise no region is placed and no biome is foreign.
- **L77-L77** [Javadoc] → `public static List<Region> regions()`
  > @return the other mods' regions in TerraBlender's order (region 1 first); empty when none are used
- **L82-L82** [Javadoc] → `static void setActive(boolean on)`
  > Turns the regions on (this world's mode is BOTH) or off; read when the nether's biome source is made.
- **L87-L87** [Javadoc] → `public static boolean isForeign(@Nullable Biome biome)`
  > @return true for a biome another mod's region places in this mod's nether
- **L92-L92** [Javadoc] → `static void collect()`
  > Finds the other mods' nether biomes and makes their regions.

### `RegionLayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/RegionLayer.java`

- **L5-L5** [Javadoc] → `static long next(long a, long b)`
  > LinearCongruentialGenerator.next.
- **L49-L49** [Javadoc] → `private abstract static class Layer`
  > A layer: its own context and a direct-mapped cache, as Area.
- **L80-L80** [Javadoc] → `private static long mix(long x)`
  > HashCommon.mix.
- **L180-L183** [Javadoc] → `public RegionLayer(long worldSeed, int[] regions, int[] weights, int regionSize)`
  > @param regions the region indices in TerraBlender's registration order (0 vanilla first), with their weights;
  >                regions without biomes are left out, as InitialLayer leaves them out
- **L196-L196** [Javadoc] → `public int region(int qx, int qz)`
  > The region at quart qx, qz.

### `WorldProviderNether`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/WorldProviderNether.java`

- **L10-L10** [Javadoc] → `public interface FogSource`
  > Base fog colors for the client: set by the client class, read here, so this class names no client type.
- **L12-L12** [Javadoc] → `Vec3d fog(WorldProviderNether provider, float partialTicks)`
  > @return the fog color for this frame, or null for vanilla's
- **L28-L28** [Javadoc] → `public Vec3d getFogColor(float celestialAngle, float partialTicks)`
  > 1.16: the fog takes the biome's fog color, blended over the biomes around the camera.

### `BiomeClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/biome/client/BiomeClient.java`

- **L180-L180** [Javadoc] → `private static final class Rising extends Particle`
  > 1.16's {@code RisingParticle} as {@code AshParticle} and {@code WhiteAshParticle} configure it; sprite generic_0.
- **L233-L233** [Javadoc] → `private static final class Spore extends Particle`
  > 1.16's {@code UnderwaterParticle} as the spore factories make it: drifts, no gravity, no collision.

### `BlockCryingObsidian`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlockCryingObsidian.java`

- **L25-L25** [Javadoc] → `public EnumPushReaction getPushReaction(IBlockState state)`
  > Pistons cannot move it, as obsidian (1.16's {@code PushReaction.BLOCK}).

### `BlockRespawnAnchor`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlockRespawnAnchor.java`

- **L41-L41** [Javadoc] → `public EnumPushReaction getPushReaction(IBlockState state)`
  > Pistons cannot move it, as obsidian (1.16's {@code PushReaction.BLOCK}).
- **L48-L48** [Javadoc] → `public static int scaled(int charge)`
  > 1.16's {@code getScaledChargeLevel(state, 15)}.
- **L134-L134** [Javadoc] → `public static boolean canSetSpawn(World world)`
  > @return true in a world where an anchor sets the spawn point (the nether, as 1.16's dimension types)
- **L145-L145** [Javadoc] → `static void explode(World world, BlockPos pos)`
  > 1.16's explosion: the anchor goes, then a power-5 fiery blast, harmless to blocks beside water.
- **L155-L155** [Javadoc] → `private static boolean wouldFlow(World world, BlockPos pos)`
  > 1.16's {@code isWaterThatWouldFlow}: a water source, or flowing water of level 2+ with no water under it.

### `BlockTarget`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlockTarget.java`

- **L76-L76** [Javadoc] → `public static int strength(EnumFacing face, Vec3d hit)`
  > @return the power a hit at this point of this face gives (1.16's formula)
- **L93-L97** [Javadoc] → `public static int hit(World world, BlockPos pos, EnumFacing face, Vec3d at, Entity projectile)`
  > Handles a projectile landing on a target.
  >
  > @return the power given, or 0 if the target was still counting down from an earlier hit

### `BlocksContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/BlocksContent.java`

- **L102-L102** [Javadoc] → `public static void init()`
  > Called from init: a dispenser holding glowstone charges a respawn anchor in front of it (1.16).

### `ItemLodestoneCompass`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/ItemLodestoneCompass.java`

- **L39-L39** [Javadoc] → `public static BlockPos target(ItemStack stack)`
  > @return the bound lodestone, or null if it is gone
- **L72-L72** [Javadoc] → `public static void compassOnLodestone(PlayerInteractEvent.RightClickBlock event)`
  > A vanilla compass used on a lodestone becomes a lodestone compass.
- **L81-L81** [Javadoc] → `static boolean useOn(EntityPlayer player, World world, BlockPos pos, EnumHand hand)`
  > 1.16's {@code CompassItem.useOn} for a lodestone. @return true if the click was a lodestone's

### `RespawnAnchors`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/RespawnAnchors.java`

- **L35-L35** [Javadoc] → `private static final int[][] OFFSETS`
  > 1.16's {@code RESPAWN_HORIZONTAL_OFFSETS}, then the same a block lower, a block higher, then straight above.
- **L50-L50** [Javadoc] → `private static final Set<UUID> RESPAWNING`
  > Players vanilla is rebuilding for a respawn: its own setSpawnPoint call must not forget the anchor.
- **L56-L60** [Javadoc] → `public static boolean set(EntityPlayerMP player, BlockPos pos)`
  > Records an anchor as this player's respawn point.
  >
  > @return true if it was not already the one recorded (1.16 plays its sound and says so only then)
- **L76-L76** [Javadoc] → `public static BlockPos anchor(EntityPlayer player)`
  > @return the recorded anchor, or null
- **L140-L144** [Javadoc] → `public static Vec3d useAnchor(WorldServer world, BlockPos pos)`
  > Uses one charge of the anchor at pos if it can take a player.
  >
  > @return where the player stands up, or null if the anchor is gone, empty or walled in
- **L163-L163** [Javadoc] → `static Vec3d standUp(World world, BlockPos anchor, boolean avoidDanger)`
  > 1.16's {@code findStandUpPosition}: the first offset where a player fits, standing on something.

### `BlocksClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/blocks/client/BlocksClient.java`

- **L24-L24** [Javadoc] → `public final class BlocksClient`
  > Client side of stream U: crying obsidian's tears and the lodestone compass's needle.
- **L41-L41** [Javadoc] → `public static void tear(World world, double x, double y, double z)`
  > A purple tear dripping from crying obsidian (1.16's dripping obsidian tear, drawn as a drip).
- **L66-L69** [Javadoc] → `private static final class Needle implements IItemPropertyGetter`
  > The needle: towards the bound lodestone in its dimension, spinning otherwise, with the vanilla compass's
  > swing in a player's hand.

### `BlockSounds`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/BlockSounds.java`

- **L32-L32** [Javadoc] → `static void preInit()`
  > From pre-init: sound types need their events before the sound registry event.
- **L44-L44** [Javadoc] → `static void init()`
  > From init: every block is registered, and another mod's replacement of one is the block set.
- **L65-L65** [Javadoc] → `public static Map<Block, SoundType> types()`
  > @return the sound type each block is given, for the self-test

### `ChangeHooks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/ChangeHooks.java`

- **L54-L57** [Javadoc] → `public static void knockBack(EntityLivingBase entity, Entity attacker, float strength, double xRatio, double zRatio)`
  > 1.16.5's {@code LivingEntity.knockback}, after Forge's own event as in 1.12.2: the strength is scaled by
  > {@code 1 - knockback resistance} (1.12.2 rolls the resistance as a chance to take none).
- **L81-L85** [Javadoc] → `public static ItemStack mendingItem(Enchantment enchantment, EntityLivingBase entity)`
  > Stands in for {@code EnchantmentHelper.getEnchantedItem(Mending, player)} in the XP orb's pickup: 1.16.5's
  > {@code getRandomItemWith(MENDING, player, ItemStack::isDamaged)}, a random one of the damaged items that
  > have it, so an undamaged one never takes the orb.
- **L102-L102** [Javadoc] → `public static int portalRadius(World destination)`
  > 1.16's {@code findPortalAround}: 16 blocks when the portal leads into the nether, 128 elsewhere.
- **L112-L112** [Javadoc] → `public static double lavaPushScale(World world)`
  > {@code updateFluidHeightAndDoFluidPushing(LAVA, ...)}: 0.007 in an ultrawarm dimension, 0.0023 elsewhere.
- **L117-L121** [Javadoc] → `public static void lavaPush(Entity entity)`
  > 1.16.5's {@code Entity.updateFluidHeightAndDoFluidPushing} for lava, run each tick right after 1.12.2's
  > water handling: the flow of every lava block the entity is in, averaged, normalized for all but players,
  > scaled and added to its motion.
- **L185-L185** [Javadoc] → `static float height(IBlockAccess world, BlockPos pos, IBlockState state)`
  > 1.16's {@code FluidState.getHeight}: a full block under the same fluid, else its level of 9 (a source 8/9).
- **L195-L195** [Javadoc] → `public static void totemUsed(EntityLivingBase entity)`
  > 1.16.2: the totem adds Fire Resistance for 800 ticks after Regeneration II and Absorption II.
- **L204-L208** [Javadoc] → `public static boolean keepRider(EntityLiving mob)`
  > 1.16's {@code requiresCustomPersistence}: {@code isPassenger()}, and the enderman's held block
  > ({@link com.canoestudio.retrofuturenetherupdate.mobs.Endermen#keepsHeldBlock}). True skips {@code despawnEntity},
  > as 1.16 skips {@code checkDespawn}, and keeps the idle timer at 0 there too.
- **L228-L228** [Javadoc] → `public static int weakPower(BlockRedstoneWire wire, IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side)`
  > {@code BlockRedstoneWire.getWeakPower} as 1.16.5's {@code getSignal}.
- **L233-L233** [Javadoc] → `public static IBlockState actualState(IBlockState state, IBlockAccess world, BlockPos pos)`
  > {@code BlockRedstoneWire.getActualState}'s result: 1.16 draws unconnected dust as a cross.

### `ChangesContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/ChangesContent.java`

- **L44-L44** [Javadoc] → `public static SpawnCosts spawnCosts`
  > The spawn-cost tracker, for the self-test; null with the stream off.
- **L59-L59** [Javadoc] → `public static void init()`
  > From init: every mod's blocks and items are registered by then.
- **L80-L80** [Javadoc] → `public static boolean hoes()`
  > @return true if hoes were made a tool at startup

### `Fishing`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/Fishing.java`

- **L50-L50** [Javadoc] → `private static final Map<EntityFishHook, Water> HOOKS`
  > Server hooks and their 1.16 state.
- **L66-L66** [Javadoc] → `public static boolean openWater(Entity hook)`
  > @return 1.16's {@code isOpenWaterFishing}: true for a hook this does not follow
- **L97-L97** [Javadoc] → `static void update(EntityFishHook hook, Water w)`
  > 1.16.5's {@code FishingBobberEntity.tick}, the part in the bobbing state.
- **L121-L121** [Javadoc] → `static boolean calculateOpenWater(World world, BlockPos pos)`
  > 1.16.5's {@code calculateOpenWater}.
- **L153-L153** [Javadoc] → `static int block(World world, BlockPos p)`
  > 1.16.5's {@code getOpenWaterTypeForBlock}: air or lily pad above, a still water block without collision inside.
- **L168-L168** [Javadoc] → `public void loot(LootTableLoadEvent event)`
  > Lily pads leave the treasure for the junk (weight 17), and treasure gets the open water condition.
- **L196-L200** [Javadoc] → `public static final class InOpenWater implements LootCondition`
  > {@code retrofuturenetherupdate:in_open_water}: 1.16's {@code entity_properties} of "this" with
  > {@code fishing_hook.in_open_water}, true when the looted entity is a hook fishing in open water. With the
  > setting off it always holds.
- **L230-L230** [Javadoc] → `public static void follow(EntityFishHook hook)`
  > Follows a hook as if it had just joined a server world.
- **L235-L235** [Javadoc] → `public static void tickForTest(EntityFishHook hook)`
  > Runs one tick of the open water rule for a followed hook.

### `HoeTool`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/HoeTool.java`

- **L34-L37** [Javadoc] → `private static final String[] OTHER_MODS`
  > Blocks of other mods by name: Update Aquatic owns 1.13's dried kelp block. Future MC's copies of the
  > nether blocks are listed so a pack that has them gets the same tool.
- **L44-L44** [Javadoc] → `private static final Map<Item, Hoe> HOES`
  > Per hoe item: its material, and whether it brings its own mining or hitting code.
- **L47-L47** [Javadoc] → `HoeTool()`
  > Registered on the event bus by {@link ChangesContent} when hoes are switched on.
- **L51-L51** [Javadoc] → `static void init()`
  > From init, after every mod's blocks and items are registered.
- **L88-L88** [Javadoc] → `public static boolean effective(IBlockState state)`
  > @return true if a hoe is the right tool for this state
- **L93-L93** [Javadoc] → `public static float efficiency(Item item)`
  > @return this hoe's dig speed on its own blocks: its material's efficiency, 1 if unknown
- **L119-L119** [Javadoc] → `public void broke(BlockEvent.BreakEvent event)`
  > {@code ToolItem.mineBlock}: 1 durability for every block that does not break instantly.
- **L134-L134** [Javadoc] → `public void hit(LivingHurtEvent event)`
  > {@code ToolItem.hurtEnemy} takes 2; 1.12.2's hoe takes 1 itself, after the hit lands.
- **L180-L180** [Javadoc] → `private static boolean overrides(Class<?> cls, String mcp, String srg, Class<?>... params)`
  > @return true if a class between this one and {@link ItemHoe} (excluded) declares the method

### `MoreFixes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/MoreFixes.java`

- **L51-L51** [Javadoc] → `static final Map<String, SoundEvent> IMITATE`
  > 1.16's parrot imitations, by mob: our sound events, played as the mob's ambient at a higher pitch.
- **L59-L59** [Javadoc] → `static void preInit()`
  > From pre-init: the sound events exist before the sound registry event.
- **L67-L67** [Javadoc] → `static void init()`
  > From init: every mod's entities are registered.
- **L90-L90** [Javadoc] → `static void parrots()`
  > 20w21a: 1.16.5's {@code ParrotEntity.MOB_SOUND_MAP} adds the hoglin, piglin, piglin brute and zoglin.
- **L107-L107** [Javadoc] → `static ItemStack carvedPumpkin()`
  > @return the carved pumpkin: Update Aquatic Backport's 1.13 one, else 1.12.2's pumpkin, which has the face
- **L118-L118** [Javadoc] → `public static void sheared(EntitySnowman golem)`
  > 20w07a: 1.16.5's {@code SnowGolemEntity.shear}: the shear sound and the carved pumpkin, 1.7 blocks up.
- **L144-L144** [Javadoc] → `static void giveFilled(EntityPlayer player, Item filled)`
  > 1.16-pre1: 1.16.5's {@code ItemUtils.createFilledResult} in Creative: the empty bucket stays, the filled one is added if missing.
- **L193-L193** [Javadoc] → `public void respawn(PlayerEvent.PlayerRespawnEvent event)`
  > 20w30a: 1.16.5's {@code PlayerList.respawn} turns the player to face the bed.
- **L202-L202** [Javadoc] → `public static boolean face(EntityPlayerMP player)`
  > @return true if the player was at their bed and now faces it
- **L224-L224** [Javadoc] → `public static final class CurseRepair extends RecipeRepairItem`
  > 20w06a: 1.16.5's {@code RepairItemRecipe.assemble} keeps both items' curses, at the higher level.

### `RedstoneDot`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/RedstoneDot.java`

- **L46-L52** [Javadoc] → `public static int weakPower(BlockRedstoneWire wire, IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side)`
  > 1.16.5's {@code RedstoneWireBlock.getSignal}: up and the block below as before, the block above never, and
  > a side only when the wire points into it. A dot points nowhere.
  >
  > <p>No wire gives power while any wire works out its own: vanilla's wire switches off its single instance
  > for that, so the dot's instance is asked too, or power would pass wire, block, wire between the two.
- **L71-L71** [Javadoc] → `public static int connected(IBlockAccess world, BlockPos pos)`
  > @return the horizontal sides a wire here connects to, 1.12.2's {@code isPowerSourceAt}, as bits
- **L82-L85** [Javadoc] → `static int expand(int bits)`
  > 1.16.5's {@code getConnectionState}: with no north-south connection both east and west are added, with no
  > east-west one both north and south. A lone connection becomes a line; none, a cross.
- **L103-L103** [Javadoc] → `private static boolean isPowerSourceAt(IBlockAccess world, BlockPos pos, EnumFacing side)`
  > 1.12.2's private {@code BlockRedstoneWire.isPowerSourceAt}, unchanged.
- **L121-L121** [Javadoc] → `static IBlockState crossIfLone(IBlockState state)`
  > An unconnected wire's actual state gets every side "side": the cross, as 1.16 draws (and boxes) it.
- **L147-L151** [Javadoc] → `public static final class Use`
  > 1.16.5's {@code RedstoneWireBlock.use}: a player who may build turns an unconnected cross into a dot and a
  > dot into a cross. Block use comes before the held item, as for any block, unless the player sneaks with
  > something in hand.
- **L182-L182** [Javadoc] → `public static void toggle(World world, BlockPos pos, IBlockState state)`
  > Cross to dot or dot to cross, keeping the power; the blocks the cross pointed into hear of it.

### `SmallChanges`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/SmallChanges.java`

- **L62-L62** [Javadoc] → `static SoundType vine`
  > 1.16's {@code SoundType.VINE}: grass, but its own step (the climbing sound).
- **L64-L64** [Javadoc] → `public static boolean pistonsHarder`
  > Set by {@link #init}, for the self-test.
- **L74-L74** [Javadoc] → `static void preInit()`
  > From pre-init: the vine's sound event exists before the sound registry event.
- **L80-L80** [Javadoc] → `static void init()`
  > From init: every mod's blocks and items are registered.
- **L108-L108** [Javadoc] → `static void endermanBlocks()`
  > 20w07a: 1.16.5's {@code ENDERMAN_HOLDABLE} adds nylium, fungi and roots and drops netherrack.
- **L121-L121** [Javadoc] → `static void dispensers()`
  > 20w15a: 1.16.5's dispenser behaviors for saddles, horse armor, carpets, chests and (mooshrooms, snow golems) shears.
- **L158-L158** [Javadoc] → `interface Use`
  > An equipping use; true when it worked (the stack is changed in place).
- **L163-L166** [Javadoc] → `private static void wrap(Item item, final Use use)`
  > 1.16's {@code OptionalDispenseBehavior}: the click and the smoke when it worked; otherwise whatever this item did
  > before (vanilla's drop, or another mod's own behavior).
- **L188-L188** [Javadoc] → `static boolean saddle(World world, BlockPos front, ItemStack stack)`
  > {@code IEquipable}: a pig, a strider or a tamed horse, donkey or mule, grown and unsaddled.
- **L213-L213** [Javadoc] → `private static boolean strider(EntityLivingBase e)`
  > Stream R's strider, by its own public methods (streams never link against each other).
- **L233-L233** [Javadoc] → `static boolean armor(World world, BlockPos front, ItemStack stack)`
  > Horse armor on a tamed horse, a carpet on a tamed llama, where it has none yet.
- **L256-L256** [Javadoc] → `static boolean chest(World world, BlockPos front, ItemStack stack)`
  > A chest on a tamed llama, donkey or mule that has none.
- **L267-L270** [Javadoc] → `static boolean shear(World world, BlockPos front, ItemStack stack)`
  > 1.16.5's {@code BeehiveDispenseBehavior.tryShearLivingEntity}, for the two 1.16 added: mooshrooms and snow golems
  > (a sheep is 1.14's, Village &amp; Pillage's; a beehive is Buzzy Bees Backport's own wrapper).
- **L303-L306** [Javadoc] → `public void impact(ProjectileImpactEvent event)`
  > 1.16.5's {@code TNTBlock.onProjectileHit}: any projectile on fire lights the TNT it hits. Burning arrows already
  > do in 1.12.2 (when they stick in it), so they are left to vanilla.
- **L330-L333** [Javadoc] → `public static float caveMood(float moodiness, int skyLight, int blockLight, int tickDelay)`
  > 1.16.5's {@code BiomeSoundHandler} mood step: sky light lowers it a little; without sky light, block light above 0
  > lowers it and darkness raises it by {@code 1 / tickDelay} (6000 for the cave).
- **L343-L343** [Javadoc] → `static final BlockPos END_SPAWN`
  > 1.16.5's {@code ServerWorld.END_SPAWN_POINT}.
- **L346-L349** [Javadoc] → `public void travel(EntityTravelToDimensionEvent event)`
  > 20w21a: any entity going through an End portal rebuilds the platform ({@code makeObsidianPlatform}), not only a
  > player (1.12.2's {@code Teleporter.placeInPortal} does that one).
- **L363-L363** [Javadoc] → `public static void makePlatform(World end)`
  > 1.16.5's {@code ServerWorld.makeObsidianPlatform}: 5x5 obsidian at y 48, three layers of air above.
- **L376-L379** [Javadoc] → `public void arrived(PlayerEvent.PlayerChangedDimensionEvent event)`
  > 1.16.2 (20w28a): a player arriving in the End stands in the middle of the platform's center block, not on the
  > corner of it (1.12.2's {@code placeInPortal} puts it at the block's whole coordinates).

### `SmallFixes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/SmallFixes.java`

- **L40-L40** [Javadoc] → `static void init()`
  > From init.
- **L49-L49** [Javadoc] → `static void mushroomMapColors()`
  > 20w07a: 1.16.5's mushrooms are {@code COLOR_BROWN} and {@code COLOR_RED}, not the plant green.
- **L61-L61** [Javadoc] → `public void levitation(LivingEvent.LivingUpdateEvent event)`
  > 20w19a: 1.16.5's {@code updateFallFlying} stops gliding under Levitation, and gliding cannot start.
- **L75-L75** [Javadoc] → `public void mount(EntityMountEvent event)`
  > 20w22a: 1.16.5's {@code Entity.canRide} is {@code !isShiftKeyDown()}, so a sneaking player mounts nothing.
- **L86-L90** [Javadoc] → `public void throwable(ProjectileImpactEvent.Throwable event)`
  > 1.16.2: projectiles collide only with blocks that have a collision box, so snowballs, eggs, ender pearls and
  > potions fly through grass, flowers, string, cobwebs and open gates (arrows already do). The impact is moved to
  > the first solid block behind on the same path.
- **L117-L120** [Javadoc] → `public void anvil(AnvilUpdateEvent event)`
  > 20w22a: 1.16's stone tools are repaired by {@code #stone_tool_materials}, cobblestone and blackstone. 1.12.2's
  > anvil repair with the material, as {@code ContainerRepair.updateRepairOutput} does it for cobblestone.
- **L140-L143** [Javadoc] → `public static ItemStack repair(ItemStack left, int count, String name, int baseCost, int[] costs)`
  > @param costs gets the material used and the level cost
  > @return the repaired copy of {@code left} using up to {@code count} material, or empty when nothing is repaired

### `SmallHooks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/SmallHooks.java`

- **L76-L80** [Javadoc] → `public static com.google.common.base.Predicate<IBlockState> witherBase(final Block block)`
  > Stands in for {@code BlockStateMatcher.forBlock(Blocks.SOUL_SAND)} in the wither's patterns: 1.16.5's
  > {@code BlockTags.WITHER_SUMMON_BASE_BLOCKS}, soul sand and soul soil. Read on every match, as the patterns
  > themselves are built once.
- **L96-L100** [Javadoc] → `public static PathNodeType neighbors(PathNodeType result, IBlockAccess world, int x, int y, int z)`
  > {@code checkNeighborBlocks}'s result: 1.16.5's {@code checkNeighbourBlocks} also counts magma blocks
  > ({@code isBurningBlock}) anywhere in the 3x3x3 around a walkable node, but its own column, as a fire danger.
  > Lava there is 1.15's change and Buzzy Bees Backport's.
- **L124-L124** [Javadoc] → `public static boolean hoeDigger(Item item)`
  > {@code EnumEnchantmentType.DIGGER}: 1.16's hoe is a {@code ToolItem}, so a digger too.
- **L131-L131** [Javadoc] → `public static int hoeEnchantability(ItemHoe hoe)`
  > {@code ItemHoe.getItemEnchantability}: 1.16's {@code TieredItem.getEnchantmentValue}, the material's.
- **L146-L146** [Javadoc] → `public static boolean vanishingCompass(Enchantment enchantment, ItemStack stack)`
  > 1.16's {@code CompassItem implements IVanishable}: the curse applies to it (the lodestone compass is one).
- **L164-L167** [Javadoc] → `public static boolean parrotTick(World world, Entity parrot)`
  > Stands in for {@code playMimicSound(world, this)} in {@code EntityParrot.onLivingUpdate}: 1.16.5's
  > {@code aiStep} tries {@code imitateNearbyMobs} 1 tick in 400 (1.12.2: every tick, at 1 in 50).
- **L182-L185** [Javadoc] → `public static void shoulderParrot(World world, Entity player)`
  > {@code EntityParrot.playAmbientSound}, for a parrot on a player's shoulder: 1.16.5's
  > {@code playShoulderEntityAmbientSound}, 1 tick in 200 an imitation or (failing that) its own call.
- **L196-L196** [Javadoc] → `public static boolean imitateNearbyMobs(World world, Entity entity)`
  > 1.16.5's {@code ParrotEntity.imitateNearbyMobs}: half the time, one of the mobs within 20 it can imitate.
- **L221-L221** [Javadoc] → `private static SoundEvent ambient(World world, Random rand)`
  > 1.16.5's {@code getAmbient}: no imitation on Peaceful.
- **L246-L246** [Javadoc] → `public static boolean waterSensitive(EntityLivingBase entity)`
  > 1.16's {@code isSensitiveToWater}, which the snow golem (1.16-pre1) and the strider answer yes to.
- **L265-L268** [Javadoc] → `public static void thorns(EntityLivingBase user, Entity attacker, int level)`
  > 1.16.2's {@code ThornsEnchantment.doPostHurt}: a Thorns hit wears the piece by 2 and a miss not at all
  > (vanilla 1.12.2: 3 and 1; Forge wears armor that is not {@code ISpecialArmor} by 1 either way).
- **L302-L305** [Javadoc] → `public static boolean attachRefusesPower(IBlockState state)`
  > 20w10a: 1.16's ladders and tripwire hooks go on any sturdy face, power source or not (targets, observers,
  > redstone blocks). Stands in for {@code canProvidePower} in their attach checks.
- **L316-L316** [Javadoc] → `public static boolean canLeash(AbstractHorse horse)`
  > 1.16's {@code AbstractHorseEntity} has no {@code canBeLeashed} of its own: {@code MobEntity}'s, for any horse.
- **L323-L323** [Javadoc] → `public static boolean wallToPane(IBlockAccess world, BlockPos pos)`
  > 1.16.5's {@code WallBlock.connectsTo}: {@code block instanceof PaneBlock} (glass panes and iron bars).
- **L330-L334** [Javadoc] → `public static void furnaceBroken(World world, BlockPos pos)`
  > Before a broken furnace drops its items: 1.16.5's {@code getRecipesToAwardAndPopExperience}, for what 1.12.2
  > still owes, the output slot (1.12.2 pays a smelt's XP when its result is taken out). As 1.16's
  > {@code createExperience}: count times XP, the fraction a chance of one more, orbs at the block's center.
- **L363-L363** [Javadoc] → `public static boolean suffocates()`
  > Farmland's and grass paths' {@code causesSuffocation}: 1.16's {@code isSuffocating(Blocks::always)}.
- **L370-L377** [Javadoc] → `public static boolean drown(World world, BlockPos pos)`
  > The head of {@code BlockGrass.updateTick} and {@code BlockMycelium.updateTick}: 1.16's
  > {@code SpreadableSnowyDirtBlock.canBeGrass}, a full block of water above (a source, a waterlogged block or
  > falling water: fluid amount 8) turns it to dirt (20w12a). 1.12.2 asks only for light under water, so grass
  > under shallow water lived. Spreading already stops under water there (water's light opacity is 3).
  >
  > @return true if it turned to dirt, and vanilla's tick is skipped
- **L390-L390** [Javadoc] → `public static boolean fullWater(World world, BlockPos pos)`
  > @return true if this position holds a full block of water: 1.16's fluid amount 8
- **L411-L411** [Javadoc] → `public static boolean armorStandClear(World world, BlockPos pos)`
  > Stands in for the two {@code world.setBlockToAir} of {@code ItemArmorStand.onItemUse}: 1.16 (20w07a) keeps them.
- **L421-L421** [Javadoc] → `public static boolean ignoreHurtByPlayer(EntityCreature owner)`
  > 1.16.5's {@code HurtByTargetGoal.canUse}: with {@code universalAnger}, a player's hit is not fought back here.
- **L430-L433** [Javadoc] → `public static boolean climbable(Block block, Block ladder)`
  > {@code Entity.move}'s {@code block != Blocks.LADDER}, which keeps the climb out of the step distance: 1.16.5
  > tests {@code BlockTags.CLIMBABLE} (ladders, vines, scaffolding, weeping and twisting vines).

### `SpawnCosts`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/SpawnCosts.java`

- **L29-L29** [Javadoc] → `static final class Cost`
  > One mob's cost in one biome.
- **L44-L44** [Javadoc] → `private final WeakHashMap<World, Pass> passes`
  > Per world: the pass the charges were gathered for, and the charges.
- **L65-L65** [Javadoc] → `double energyChange(BlockPos pos, double charge)`
  > {@code MobDensityTracker.getPotentialEnergyChange}.
- **L83-L83** [Javadoc] → `static Cost cost(Entity entity, World world, BlockPos pos)`
  > @return the cost of this mob at this position (by the biome there), or null
- **L105-L105** [Javadoc] → `private Pass pass(World world)`
  > {@code WorldEntitySpawner.createState}: the charges of the mobs already in the world, once per tick.
- **L132-L132** [Javadoc] → `public void checkSpawn(LivingSpawnEvent.CheckSpawn event)`
  > {@code EntityDensityManager.canSpawn}, for natural spawns only.
- **L158-L158** [Javadoc] → `public void joined(EntityJoinWorldEvent event)`
  > {@code EntityDensityManager.afterSpawn}: the mob just let through adds its charge.
- **L171-L171** [Javadoc] → `public void forget(World world)`
  > For the self-test: forget this tick's charges, so the next check gathers them again.
- **L176-L176** [Javadoc] → `public double energyChange(World world, BlockPos pos, double charge)`
  > For the self-test: the potential change a spawn of this charge would add at this position, this tick.

### `VanillaAdvancements`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/VanillaAdvancements.java`

- **L58-L58** [Javadoc] → `void check(MinecraftServer server)`
  > Edits the loaded advancements if they are new ones.
- **L89-L89** [Javadoc] → `static void remove(AdvancementList list, Advancement advancement) throws IllegalAccessException`
  > 1.12.2's {@code AdvancementList.remove}, which only the client has: the advancement and its children go.
- **L104-L104** [Javadoc] → `public static final String[] MONSTERS`
  > 1.16.5's {@code kill_a_mob} and {@code kill_all_mobs} add the hoglin, piglin, piglin brute and zoglin (20w07a).
- **L107-L107** [Javadoc] → `static void monsterHunter()`
  > From init: the registered ones join Core's Monster Hunter and Monsters Hunted.
- **L125-L125** [Javadoc] → `public static boolean twoByTwo(Advancement advancement) throws IllegalAccessException`
  > @return true if any criterion was added
- **L144-L144** [Javadoc] → `public static boolean stoneAge(Advancement advancement) throws IllegalAccessException`
  > @return true if blackstone was added
- **L160-L163** [Javadoc] → `private static boolean add(Advancement advancement, Map<String, ICriterionInstance> more, String orWith) throws IllegalAccessException`
  > Adds criteria not there yet: each as a requirement of its own, or, with {@code orWith}, as an alternative in the
  > requirement holding that criterion.

### `CaveMood`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/client/CaveMood.java`

- **L27-L27** [Javadoc] → `static final int TICK_DELAY`
  > {@code LEGACY_CAVE_SETTINGS}: 6000 ticks, 8 blocks, 2 blocks farther.
- **L83-L83** [Javadoc] → `static float mood(float moodiness, int skyLight, int blockLight)`
  > {@link SmallChanges#caveMood}, with 1.16's cave delay.
- **L88-L88** [Javadoc] → `static boolean netherAmbience(Biome biome)`
  > Whether stream M's nether ambience (with its own mood) plays in this biome.

### `ChangesClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/changes/client/ChangesClient.java`

- **L28-L28** [Javadoc] → `public void colors(net.minecraftforge.client.event.ColorHandlerEvent.Block event)`
  > The redstone dot is tinted by its power as vanilla's wire is.

### `AngerGameRules`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/AngerGameRules.java`

- **L26-L29** [Javadoc] → `private static void add(GameRules rules, String rule, String fallback)`
  > Adds a rule at its default, or, for one a saved world brought back (1.12.2 reads a rule it does not know as
  > "any value"), makes it a true/false rule again with its saved value, so {@code /gamerule} offers true and false.
- **L43-L43** [Javadoc] → `public static boolean forgiveDeadPlayers(World world)`
  > @return the world's {@code forgiveDeadPlayers}, or true (its default)
- **L51-L51** [Javadoc] → `public static boolean universalAnger(World world)`
  > @return the world's {@code universalAnger}, or false (its default)

### `Content`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Content.java`

- **L24-L27** [Javadoc] → `public static final Composting COMPOST`
  > Items this mod makes compostable, for Village &amp; Pillage's composter: asked for while items register, handed
  > over from init (Backport Core's {@code compat.Composting}, Core 1.6.0).
- **L31-L31** [Javadoc] → `private static final Map<Item, Map<Integer, String>> ITEM_MODELS`
  > item -> (metadata -> model name under this mod's {@code models/item/}), in registration order
- **L34-L34** [Javadoc] → `private static final List<Block> BLOCKS`
  > Every block registered through here, for the blockstate check.
- **L44-L44** [Javadoc] → `public static float yawToward(net.minecraft.util.math.Vec3d from, net.minecraft.util.math.BlockPos block)`
  > 1.16.5's {@code PlayerList.respawn}: the yaw that faces the bottom center of a block from a spot.
- **L51-L51** [Javadoc] → `public static void keepVehicle(net.minecraft.entity.Entity old, net.minecraft.entity.Entity converted)`
  > 1.16.5's {@code MobEntity.convertTo}: the converted mob takes the old one's seat (1.16.2).
- **L60-L65** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, @Nullable String tool)`
  > Names and registers a block. Its item, if it has one, is registered separately with
  > {@link #registerBlockItem} in the item event.
  >
  > @param tool the harvest tool ("axe", "pickaxe", "shovel"), or null for none
- **L77-L80** [Javadoc] → `public static ItemBlock registerBlockItem(IForgeRegistry<Item> registry, Block block)`
  > Registers the item for a block, with its model at metadata 0: an {@link ItemSlab} for a half slab
  > declared with {@link #slab}, else a plain {@link ItemBlock}.
- **L87-L87** [Javadoc] → `private static final Map<Block, Block> SLABS`
  > half slab -> its double
- **L90-L94** [Javadoc] → `public static BlockSlab slab(IForgeRegistry<Block> registry, String name, BlockSlab half, BlockSlab full, @Nullable String tool)`
  > Registers a slab pair: the half as {@code name}, the double as {@code name} with {@code _slab}
  > turned into {@code _double_slab} (no item; Village &amp; Pillage's naming). Their one-value
  > {@code variant} property is hidden from the blockstate files.
- **L108-L108** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers a given item for a block, under the block's name, with its model at metadata 0.
- **L124-L124** [Javadoc] → `public static <I extends Item> I item(IForgeRegistry<Item> registry, String name, I item)`
  > Names and registers an item, with its model at metadata 0.
- **L134-L134** [Javadoc] → `public static void model(Item item, int meta, String model)`
  > Asks the client for one more model: {@code models/item/<model>.json} for this metadata.
- **L144-L144** [Javadoc] → `public static Map<Item, Map<Integer, String>> itemModels()`
  > @return every item model request, for the client and the self-test
- **L149-L149** [Javadoc] → `public static List<Block> blocks()`
  > @return every block registered through here
- **L154-L154** [Javadoc] → `private static final List<Block> MULTIPART`
  > Blocks drawn from a multipart-only blockstate: every state maps to the one model name "multipart".
- **L157-L163** [Javadoc] → `public static void multipart(Block block)`
  > Declares that a block's blockstate file is multipart-only.
  >
  > <p>The client then maps every state to one model name instead of one per state - the parts are
  > picked from the state when drawn, so nothing is lost, and a block whose states multiply never asks
  > the model loader for thousands of identical models.
- **L172-L172** [Javadoc] → `private static final Map<Block, String[]> IGNORED`
  > block -> properties its blockstate file does not list (the client's state mapper ignores them).
- **L175-L178** [Javadoc] → `public static void ignore(Block block, String... properties)`
  > Declares properties a block's variants file leaves out, as vanilla's fence gates leave out
  > {@code powered}: the client maps states without them and the asset check strips them.

### `FutureMcPairs`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/FutureMcPairs.java`

- **L42-L42** [Javadoc] → `static final List<String> SAME_BLOCKS`
  > Their block's name to ours, where both are the same block under the same name.
- **L48-L48** [Javadoc] → `static final String[][] RENAMED_BLOCKS`
  > {their block, our block} where the names differ.
- **L54-L54** [Javadoc] → `static final List<String> SAME_ITEMS`
  > Items without a block, the same name in both.
- **L60-L60** [Javadoc] → `static final String[][] RENAMED_ITEMS`
  > {their item, our item} where the names differ.
- **L65-L65** [Javadoc] → `static final String THEIR_DEBRIS_GENERATOR`
  > Their ancient debris generator, by class name (it is only ever looked up, never linked against).
- **L71-L71** [Javadoc] → `public static List<String[]> blockPairs()`
  > @return every {our block, their block} pair
- **L83-L83** [Javadoc] → `public static List<String[]> itemPairs()`
  > @return every {our item, their item} pair of items without a block
- **L95-L95** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.
- **L125-L125** [Javadoc] → `public static List<Item> itemsToHide()`
  > @return the items without a block that {@code compat.duplicates} hides, all of them
- **L141-L141** [Javadoc] → `static Item item(String modId, String name)`
  > @return the item registered under exactly this mod id and name, or null
- **L156-L159** [Javadoc] → `public static void postInit()`
  > From the mod's post-init, after Backport Core's (which removes the hidden items' smelting and the hidden
  > mod's debris generator): the hidden debris smelts into the visible scrap.

### `GuiHandler`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/GuiHandler.java`

- **L8-L8** [Javadoc] → `public final class GuiHandler implements IGuiHandler`
  > The mod's screens, by id. Client screens are made by name-free calls into client classes.
- **L11-L11** [Javadoc] → `public static final int SMITHING`
  > The smithing table copy's upgrade screen.

### `LootFunctions`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/LootFunctions.java`

- **L41-L41** [Javadoc] → `public static Item first(String[] names)`
  > @return the first of these items that is registered under that very name, or null
- **L74-L74** [Javadoc] → `public static final class SetItem extends LootFunction`
  > {@code retrofuturenetherupdate:set_item}.
- **L117-L117** [Javadoc] → `public static final class EnchantByName extends LootFunction`
  > {@code retrofuturenetherupdate:enchant_randomly}.

### `Owners`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Owners.java`

- **L13-L13** [Javadoc] → `public static final String VILLAGE_AND_PILLAGE`
  > Owns the smithing table, campfire, lantern, crossbow, composter, loom and 1.13's stripped logs and blue ice.
- **L16-L16** [Javadoc] → `public static final String UPDATE_AQUATIC`
  > Owns 1.13's blocks, and a copy of Village &amp; Pillage's 1.13 blocks when that is absent.
- **L19-L19** [Javadoc] → `public static final String GAME_DROPS`
  > Game Drops Backport: 26.x's drops (26.1's golden dandelion, which piglins love, and baby models).
- **L25-L25** [Javadoc] → `public static boolean present(String owner)`
  > @return true if the owning mod is installed, so its block is used and ours is never registered
- **L30-L33** [Javadoc] → `public static Block block(String owner, String name)`
  > @return the block registered under {@code owner:name} if the owner is installed, else ours under
  > this mod's id; null if neither exists (the stream that would register ours is switched off)
- **L41-L41** [Javadoc] → `public static Item item(String owner, String name)`
  > @return the item for {@code name} the same way as {@link #block}, or null
- **L49-L53** [Javadoc] → `public static Item ours(String name)`
  > Looks up another stream's item by name, so streams never link against each other's classes.
  >
  > @return this mod's item {@code name}, or null when its stream is switched off
- **L60-L60** [Javadoc] → `public static Block ourBlock(String name)`
  > As {@link #ours(String)}, for blocks.
- **L67-L70** [Javadoc] → `public static Block first(String... ids)`
  > @return the first of these blocks that is registered ({@code "mod:name"} each), or null: for a block
  > this mod only uses and several mods may provide, owner first
- **L83-L86** [Javadoc] → `public static final String[] BLUE_ICE`
  > Blue ice for the basalt generator: Backport Core's (its shared blocks, from Core 1.5.1), an older Village &amp;
  > Pillage's or Update Aquatic's, or another mod's.

### `Smelting`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Smelting.java`

- **L26-L26** [Javadoc] → `public static void init()`
  > Called from init, after every registry event.

### `Sounds`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Sounds.java`

- **L26-L26** [Javadoc] → `public static synchronized SoundEvent event(String name)`
  > @return this mod's sound event with a vanilla event name, such as {@code block.basalt.break}
- **L40-L43** [Javadoc] → `public static SoundType type(String group)`
  > @return a block sound type from 1.16's five events {@code block.<group>.break/step/place/hit/fall},
  > volume and pitch 1 as every 1.16 group but a few
- **L54-L54** [Javadoc] → `public static List<SoundEvent> all()`
  > @return every event made so far, for the self-test

### `Triggers`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/Triggers.java`

- **L34-L34** [Javadoc] → `public static void init()`
  > Called from pre-init, before any advancement is loaded.
- **L45-L45** [Javadoc] → `public static void fire(EntityPlayer player, String event)`
  > Tells every advancement waiting for this event that it happened, for this player.

### `BlockNetherSlab`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/shape/BlockNetherSlab.java`

- **L23-L23** [Javadoc] → `public boolean canHoldWater(IBlockState state, IBlockAccess world, BlockPos pos)`
  > 1.16.5's {@code SlabBlock}: a half slab holds water, a double slab never does.
- **L32-L32** [Javadoc] → `public enum Variant implements IStringSerializable`
  > The only variant there is.
- **L44-L44** [Javadoc] → `Block half`
  > The half slab every one of these drops and is picked as; set once both halves exist.
- **L112-L112** [Javadoc] → `public Block half()`
  > @return the half slab (itself, or the half this double is made of)
- **L117-L117** [Javadoc] → `public static final class Half extends BlockNetherSlab`
  > The slab itself.
- **L130-L130** [Javadoc] → `public static final class Double extends BlockNetherSlab`
  > Two slabs stacked into one block space.

### `Shapes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/common/shape/Shapes.java`

- **L27-L27** [Javadoc] → `public static <B extends Block> B strength(B block, float hardness, float blast)`
  > Sets hardness and 1.16's blast resistance on any block.
- **L34-L34** [Javadoc] → `public static class Plain extends Block`
  > A plain full block with a material, map color, strength and sound.
- **L43-L43** [Javadoc] → `public static class Pillar extends BlockRotatedPillar`
  > A block with an axis, as logs, basalt and stems.
- **L63-L63** [Javadoc] → `public static final class Stairs extends BlockStairs implements Waterloggable`
  > Stairs made of a block; strength and sound come from it, as vanilla's.
- **L71-L77** [Javadoc] → `public static final class Wall extends BlockWall implements Waterloggable`
  > A wall made of a block.
  >
  > <p>Extending {@link BlockWall} is what makes it connect to vanilla's walls and every modded wall
  > built the same way. Vanilla's {@code variant} property (cobblestone or mossy) comes with it and is
  > pinned to its first value and hidden from the blockstate files.
- **L112-L112** [Javadoc] → `public static final class StoneButton extends BlockButtonStone`
  > A stone button (20 ticks, arrows do not press it).
- **L120-L120** [Javadoc] → `public static final class WoodButton extends BlockButtonWood`
  > A wooden button (30 ticks, arrows press it).
- **L128-L128** [Javadoc] → `public static final class PressurePlate extends BlockPressurePlate`
  > A pressure plate: {@code MOBS} for stone (players and mobs), {@code EVERYTHING} for wood.
- **L146-L146** [Javadoc] → `public static final class Door extends net.minecraft.block.BlockDoor`
  > A door; the item is a {@code net.minecraft.item.ItemDoor} the caller registers.
- **L171-L171** [Javadoc] → `public static final class Trapdoor extends net.minecraft.block.BlockTrapDoor implements Waterloggable`
  > A trapdoor.
- **L180-L183** [Javadoc] → `public static final class Fence extends net.minecraft.block.BlockFence implements Waterloggable`
  > A wooden fence. It joins every other wooden fence (vanilla's join only fences of their own
  > material, which these share: {@code Material.WOOD}) and fence gates.
- **L192-L192** [Javadoc] → `public static final class FenceGate extends net.minecraft.block.BlockFenceGate`
  > A fence gate. Its map color is passed as vanilla's plank type's; the gate's own color is overridden.

### `BlockNetherPlant`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/BlockNetherPlant.java`

- **L27-L27** [Javadoc] → `public static final Material FIREPROOF_PLANT`
  > 1.16's {@code REPLACEABLE_FIREPROOF_PLANT}: not solid, replaceable, never burns.
- **L73-L73** [Javadoc] → `public static final class Roots extends BlockNetherPlant`
  > Roots: like grass, a block placed in their space replaces them; they drop themselves.
- **L85-L85** [Javadoc] → `public static final class Sprouts extends BlockNetherPlant`
  > Nether sprouts: replaceable, dropped only with shears.
- **L110-L110** [Javadoc] → `public static final class Fungus extends BlockNetherPlant implements IGrowable`
  > A fungus: grows into a huge fungus on its own nylium.

### `BlockNetherVines`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/BlockNetherVines.java`

- **L38-L38** [Javadoc] → `static final float[] DROP_CHANCE`
  > 1.16's {@code table_bonus} for weeping and twisting vines, Fortune 0 to III.
- **L60-L60** [Javadoc] → `public boolean canStay(World world, BlockPos pos)`
  > @return true if the block behind it (opposite its growth) holds it up
- **L172-L172** [Javadoc] → `static int blocksToGrow(Random rand)`
  > 1.16's {@code PlantBlockHelper.getBlocksToGrowWhenBonemealed}: 1 + more while a 0.826-shrinking chance holds.
- **L183-L183** [Javadoc] → `public static class Head extends BlockNetherVines implements IGrowable`
  > The growing tip.
- **L210-L210** [Javadoc] → `IBlockState next(IBlockState from, Random rand)`
  > @return the state of a new tip grown from one of this age (1.16's age + 1, folded)
- **L294-L294** [Javadoc] → `public static class Body extends BlockNetherVines implements IGrowable`
  > The vine behind the tip.

### `FungusContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/FungusContent.java`

- **L54-L54** [Javadoc] → `private static final Map<String, Block> BLOCKS`
  > Every block of this stream, by name, in registration order.
- **L62-L62** [Javadoc] → `private static final Set<Item> NOT_FUEL`
  > Items that are not furnace fuel although 1.12.2 would burn their wood material.
- **L72-L76** [Javadoc] → `public static Block wart(net.minecraft.world.World world, net.minecraft.util.math.BlockPos pos, Block block)`
  > The block a world check treats this one as: a leaves block another mod grows in a wart block's place (Dynamic
  > Trees - Backport's dynamic fungus hats, whose pick-block item is the wart block) counts as that wart block, so
  > vines hang from it and mobs keep off it as they do from vanilla hats. Any other block is itself.
- **L89-L89** [Javadoc] → `public static Block wart(net.minecraft.world.World world, net.minecraft.util.math.BlockPos pos)`
  > {@link #wart(net.minecraft.world.World, net.minecraft.util.math.BlockPos, Block)} of the block there.
- **L101-L101** [Javadoc] → `public static Block block(String name)`
  > @return this stream's block by name, or null
- **L127-L127** [Javadoc] → `public static List<String> names()`
  > @return every block name this stream registers
- **L254-L254** [Javadoc] → `private static void compost()`
  > 1.16's composter chances, for the composter's owner (Rule 2).
- **L281-L281** [Javadoc] → `public static void strip(PlayerInteractEvent.RightClickBlock event)`
  > An axe strips a stem or hyphae, keeping its axis (1.16, as 1.13's logs).
- **L302-L305** [Javadoc] → `public static void bonemealNetherrack(BonemealEvent event)`
  > Bone meal on netherrack beside nylium spreads the nylium (1.16's {@code NetherrackBlock}): any nylium in
  > the 3x3x3 around it and air above; with both kinds about, either at random.
- **L334-L334** [Javadoc] → `public static void fuel(FurnaceFuelBurnTimeEvent event)`
  > Nether wood is not furnace fuel, although 1.12.2 burns anything of wood material.
- **L342-L342** [Javadoc] → `public static List<Block> logs(NetherWood w)`
  > A wood's stems and hyphae, stripped and not: 1.16's {@code #crimson_stems} or {@code #warped_stems}.
- **L351-L355** [Javadoc] → `public static void noCharcoal()`
  > Stems and hyphae are {@code logWood}, so they make campfires, soul campfires and smokers as 1.16's
  > {@code #logs} does. They are not in 1.16's {@code #logs_that_burn}, so they never smelt into charcoal:
  > once every mod has loaded, any furnace recipe another mod gave them through {@code logWood} is taken out.
- **L375-L375** [Javadoc] → `public static Block stripped(Block block)`
  > @return the stripped form of a stem or hyphae block, or null

### `HugeFungus`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/HugeFungus.java`

- **L18-L26** [Javadoc] → `public static boolean grow(World world, Random rand, BlockPos pos, NetherWood wood, boolean planted)`
  > A huge fungus here: Dynamic Trees' where Dynamic Trees - Backport grows it (through Backport Core's
  > {@code DynamicTrees.grow}: {@code dtbackport:crimson}, {@code dtbackport:warped}), otherwise the static one.
  > Dynamic Trees - Backport draws from {@code rand} exactly as {@link #place} would and refuses only before its first
  > draw, so a forest holds the same fungi in the same places either way. A planted (bone-mealed) fungus grows with
  > the world's own random, which is how Dynamic Trees - Backport tells it from a generated one.
  >
  > @return true if a fungus was grown; the base below pos must be the wood's nylium
- **L35-L39** [Javadoc] → `private static boolean onNylium(World world, BlockPos base, NetherWood wood)`
  > The wood's nylium, or a block standing in for it: Dynamic Trees - Backport's rooty nylium under a dynamic fungus
  > (its pick block is the nylium). A forest's placement can pick a fungus's own spot again, and vanilla then grows a
  > second fungus over the first, its nylium still there; so must the dynamic one.
- **L56-L56** [Javadoc] → `public static boolean place(World world, Random rand, BlockPos pos, NetherWood wood, boolean planted)`
  > The static fungus. @return true if a fungus was grown; the base below pos must be the wood's nylium

### `NetherSigns`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/NetherSigns.java`

- **L32-L32** [Javadoc] → `public static class Tile extends TileEntitySign`
  > The tile behind every nether sign; the wood to draw is read from its block.
- **L88-L88** [Javadoc] → `public static NetherWood woodOf(net.minecraft.block.Block block)`
  > @return the wood of a nether sign block, or null
- **L99-L99** [Javadoc] → `public static final class SignItem extends ItemSign`
  > The held sign: on top of a block it stands facing the player, on a side it hangs; then the editor opens.

### `NetherVegetation`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/NetherVegetation.java`

- **L14-L14** [Javadoc] → `public static final class Mix`
  > A weighted choice of plants: 1.16's {@code WeightedBlockStateProvider}.
- **L50-L50** [Javadoc] → `public static boolean place(World world, Random rand, BlockPos pos, Mix mix, int spread, int height)`
  > 1.16's {@code NetherVegetationFeature.place}: spread x spread tries within the box, on nylium only.
- **L68-L68** [Javadoc] → `public static boolean twistingVines(World world, Random rand, BlockPos pos, int spread, int height, int maxLength)`
  > 1.16's {@code TwistingVineFeature.place} with its spread, height and length.
- **L107-L107** [Javadoc] → `public static void twistingColumn(World world, Random rand, BlockPos from, int length, int minAge, int maxAge)`
  > A twisting vine column of a length, its tip at a 1.16 age from min to max (folded to ours).
- **L123-L123** [Javadoc] → `public static void weepingColumn(World world, Random rand, BlockPos from, int length, int minAge, int maxAge)`
  > A weeping vine column hanging down from a block.

### `NetherWood`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/NetherWood.java`

- **L5-L5** [Javadoc] → `public enum NetherWood`
  > The two nether woods and everything 1.16 names after them.

### `OakRecipes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/OakRecipes.java`

- **L21-L21** [Javadoc] → `private static final String[] NAMES`
  > 1.12.2's names for the vanilla recipes that make a thing 1.16 also makes from nether wood.
- **L73-L73** [Javadoc] → `static final class Without extends Ingredient`
  > An ingredient minus some items.

### `FungusClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/client/FungusClient.java`

- **L7-L7** [Javadoc] → `public final class FungusClient`
  > Client side of stream F: the sign renderer.

### `NetherSignRenderer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/fungus/client/NetherSignRenderer.java`

- **L93-L93** [Javadoc] → `private static float wallAngle(int meta)`
  > Vanilla's wall-sign angle for a facing's metadata: north 0, south 180, west 90, east -90.
- **L107-L107** [Javadoc] → `private static boolean inEditScreen(double x, double y, double z)`
  > @return true when the sign editing screen is drawing this sign (it always draws at this fixed offset)

### `EntityHoglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/EntityHoglin.java`

- **L57-L57** [Javadoc] → `EntityLivingBase avoid`
  > What it flees, and until when (1.16's AVOID_TARGET memory).
- **L112-L112** [Javadoc] → `public BlockPos nearestRepellent()`
  > @return the nearest repellent within 8 blocks across and 4 up or down, refreshed once a second
- **L141-L141** [Javadoc] → `public boolean isPacified()`
  > 1.16's PACIFIED memory: set while a repellent is near.
- **L158-L158** [Javadoc] → `void onHitTarget(EntityLivingBase target)`
  > Hit a piglin while piglins outnumber the hoglins: back off, and the other hoglins with it.
- **L191-L191** [Javadoc] → `boolean otherTargetMuchFurtherAway(EntityLivingBase other)`
  > 1.16's {@code BrainUtil.isOtherTargetMuchFurtherAwayThanCurrentAttackTarget(hoglin, other, 4)}.
- **L220-L220** [Javadoc] → `boolean piglinsOutnumberHoglins()`
  > @return true when the adult piglins it can see outnumber the adult hoglins it can see plus itself
- **L230-L230** [Javadoc] → `static boolean isPiglin(Entity entity)`
  > @return true for this mod's piglin, by registry name (stream P's)
- **L265-L265** [Javadoc] → `public boolean isConverting()`
  > @return true outside the nether (1.16's dimension types that are not piglin-safe), unless immune or AI-less
- **L278-L278** [Javadoc] → `public EntityZoglin convert()`
  > Becomes a zoglin with this one's age, name and position; 10 s of Nausea.
- **L303-L303** [Javadoc] → `public boolean canBeHunted()`
  > @return false once marked as never to be hunted (1.16: hoglins of a hunt's own group)
- **L369-L369** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.16's {@code checkHoglinSpawnRules}: anywhere but on nether wart blocks.
- **L376-L376** [Javadoc] → `protected boolean canDespawn()`
  > 26.1-pre2 fixed leashed mobs despawning: a hoglin on a lead stays.
- **L466-L466** [Javadoc] → `static final class Attack extends EntityAIAttackMelee`
  > Hits every 40 ticks (1.16's {@code MeleeAttackTask(40)}), never while pacified or retreating.
- **L490-L490** [Javadoc] → `static final class AvoidRepellent extends EntityAIBase`
  > Walk away from a repellent within 8 blocks (1.16's {@code RunAwayTask.pos(NEAREST_REPELLENT)}).
- **L518-L518** [Javadoc] → `static final class Retreat extends EntityAIBase`
  > Flee from the avoid target at 1.3x for the retreat's duration.
- **L538-L538** [Javadoc] → `static boolean runFrom(EntityCreature mob, Vec3d danger, double speed)`
  > Paths to a spot up to 15 blocks away, further from the danger. @return true if a path was set

### `EntityZoglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/EntityZoglin.java`

- **L82-L82** [Javadoc] → `static boolean isTargetable(EntityLivingBase e)`
  > 1.16's {@code isTargetable}: anything living but creepers and zoglins (and players it may not hurt).
- **L164-L164** [Javadoc] → `protected boolean canDespawn()`
  > 26.1-pre2 fixed leashed mobs despawning: a zoglin on a lead stays.

### `Flinging`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/Flinging.java`

- **L18-L18** [Javadoc] → `public static boolean hurtAndThrow(EntityLivingBase attacker, EntityLivingBase target, boolean adult)`
  > @return true if the target was hurt
- **L33-L33** [Javadoc] → `public static void throwTarget(EntityLivingBase attacker, EntityLivingBase target)`
  > The throw alone (also when a shield blocks an adult's hit).

### `HoglinClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/hoglin/client/HoglinClient.java`

- **L40-L40** [Javadoc] → `protected void applyRotations(T entity, float ageInTicks, float rotationYaw, float partialTicks)`
  > 1.16's {@code LivingRenderer.isShaking}: a converting hoglin trembles side to side.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturenetherupdate/lookfeel/LookAndFeel.java`

- **L16-L16** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides: declares 1.16 and hands Core its panorama.

### `Anger`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/Anger.java`

- **L28-L28** [Javadoc] → `int remaining`
  > 1.16's {@code remainingPersistentAngerTime}, in ticks; angry while above zero.
- **L30-L30** [Javadoc] → `UUID target`
  > 1.16's {@code persistentAngerTarget}: the one entity it is angry at, by id.
- **L33-L33** [Javadoc] → `int firstSoundIn`
  > Ticks until the first angry grunt after taking a target ({@code playFirstAngerSoundIn}).
- **L35-L35** [Javadoc] → `int alertIn`
  > Ticks until it next raises the alarm ({@code ticksUntilNextAlert}).
- **L38-L38** [Javadoc] → `EntityLivingBase knownTarget`
  > Not saved: the attack target as last set, for 1.16's "target was null" test in {@code setTarget}.
- **L41-L41** [Javadoc] → `boolean installed`
  > Not saved: 1.16's goals are installed in this entity object.
- **L48-L51** [Javadoc] → `public boolean isAngryAt(@Nullable EntityLivingBase entity)`
  > 1.16's {@code isAngryAt}: at its one target, or, with {@code universalAnger} on, at every player while it is angry
  > at no one in particular ({@code isAngryAtAllPlayers}).
- **L112-L112** [Javadoc] → `static final class Provider implements ICapabilitySerializable<NBTTagCompound>`
  > Attaches one {@link Anger} to one pigman and saves it.

### `Endermen`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/Endermen.java`

- **L44-L44** [Javadoc] → `public static boolean keepsHeldBlock(EntityLiving mob)`
  > 1.16.5's {@code requiresCustomPersistence}: {@code getCarriedBlock() != null}.
- **L77-L77** [Javadoc] → `public void skull(ProjectileImpactEvent.Fireball event)`
  > 1.16.5's {@code hurt}: a wither skull is indirect damage, which the enderman teleports away from.
- **L99-L99** [Javadoc] → `public void hurt(LivingAttackEvent event)`
  > 1.16.5's {@code hurt}: harm not caused by a living entity teleports it away 9 times in 10.
- **L117-L117** [Javadoc] → `public static boolean canPlace(World world, BlockPos pos, IBlockState held, EntityEnderman enderman)`
  > 1.16.5's {@code canPlaceBlock}.
- **L127-L127** [Javadoc] → `public static final class PlaceBlockGoal extends EntityAIBase`
  > 1.16.5's {@code EndermanEntity.PlaceBlockGoal}.
- **L152-L152** [Javadoc] → `public boolean place(World world, BlockPos pos)`
  > @return true if the held block went down at {@code pos}

### `NeutralMobs`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/NeutralMobs.java`

- **L71-L71** [Javadoc] → `static final class AngryAtPlayer extends EntityAINearestAttackableTarget<EntityPlayer>`
  > 1.16's {@code NearestAttackableTargetGoal<>(this, PlayerEntity.class, 10, true, false, this::isAngryAt)}.
- **L109-L109** [Javadoc] → `public static void updatePersistentAnger(EntityLiving mob, Anger anger)`
  > 1.16.5's {@code IAngerable.updatePersistentAnger(world, true)}.
- **L129-L129** [Javadoc] → `static void stopBeingAngry(EntityLiving mob, Anger anger)`
  > 1.16.5's {@code IAngerable.stopBeingAngry}.
- **L137-L137** [Javadoc] → `public void playerDied(LivingDeathEvent event)`
  > 1.16.5's {@code ServerPlayerEntity.tellNeutralMobsThatIDied}, while {@code forgiveDeadPlayers} is on.
- **L174-L174** [Javadoc] → `private static void forgiveBee(EntityLiving bee, EntityPlayer player)`
  > Buzzy Bees Backport's {@code EntityBee}: its public {@code getAngerTarget} and {@code stopBeingAngry}.

### `PigLightning`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/PigLightning.java`

- **L27-L27** [Javadoc] → `public static EntityPigZombie convert(EntityPig pig)`
  > @return the zombified piglin, or null on Peaceful

### `PigmanHooks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/PigmanHooks.java`

- **L22-L22** [Javadoc] → `public static boolean isAngry(EntityPigZombie pigman)`
  > {@code isAngry()}: 1.16's {@code remainingPersistentAngerTime > 0}.
- **L28-L28** [Javadoc] → `public static boolean isAngryAt(EntityPigZombie pigman, EntityPlayer player)`
  > {@code isPreventingPlayerRest(player)}: 1.16's {@code isAngryAt(player)}.
- **L34-L34** [Javadoc] → `public static SoundEvent ambientSound(EntityPigZombie pigman)`
  > {@code getAmbientSound()}: the angry grunt while angry, as 1.16.

### `ResetAngerGoal`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/ResetAngerGoal.java`

- **L51-L51** [Javadoc] → `static void refresh(EntityCreature mob)`
  > {@code IAngerable.forgetCurrentTargetAndRefreshUniversalAnger}: stop being angry, then start the timer.

### `WitherSkeletons`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/WitherSkeletons.java`

- **L53-L53** [Javadoc] → `public static final class TargetPiglins extends EntityAINearestAttackableTarget`
  > The goal; idle while the setting is off.

### `ZombifiedPiglins`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/ZombifiedPiglins.java`

- **L65-L65** [Javadoc] → `static void install(final EntityPigZombie pigman, final Anger anger)`
  > Swaps vanilla's target tasks for 1.16's. Tasks other mods added stay.
- **L88-L88** [Javadoc] → `private static void migrate(EntityPigZombie pigman, Anger anger)`
  > A pigman saved angry by 1.12.2 (or before this mod) stays angry at the same player, on 1.16's timer.
- **L130-L130** [Javadoc] → `static void tick(EntityPigZombie pigman, Anger anger)`
  > 1.16.5's {@code ZombifiedPiglinEntity.customServerAiStep}, the parts outside vanilla's own speed boost.
- **L144-L144** [Javadoc] → `static void updatePersistentAnger(EntityPigZombie pigman, Anger anger)`
  > 1.16.5's {@code IAngerable.updatePersistentAnger(world, true)}.
- **L164-L164** [Javadoc] → `static void startAngerTimer(EntityPigZombie pigman, Anger anger)`
  > {@code PERSISTENT_ANGER_TIME}: 20 to 39 seconds.
- **L176-L176** [Javadoc] → `private static void maybeAlertOthers(EntityPigZombie pigman, Anger anger)`
  > Every 4-6 s ({@code ALERT_INTERVAL}), if it can see its target, the alarm.
- **L188-L188** [Javadoc] → `static void alertOthers(EntityPigZombie pigman)`
  > Every pigman within follow range (10 up and down) with no target of its own takes this one's.
- **L207-L207** [Javadoc] → `public void setTarget(LivingSetAttackTargetEvent event)`
  > 1.16.5's {@code ZombifiedPiglinEntity.setTarget}.
- **L229-L229** [Javadoc] → `private static void setRecentlyHit(EntityPigZombie pigman, EntityPlayer player, boolean withPlayer)`
  > {@code setLastHurtByPlayer} (with a player) or 1.16's {@code lastHurtByPlayerTime = tickCount} (without).
- **L241-L241** [Javadoc] → `public void playerDied(LivingDeathEvent event)`
  > 1.16.5's {@code ServerPlayerEntity.tellNeutralMobsThatIDied}, while {@code forgiveDeadPlayers} is on.
- **L263-L263** [Javadoc] → `public void checkSpawn(LivingSpawnEvent.CheckSpawn event)`
  > 1.16's {@code checkZombifiedPiglinSpawnRules}: not on a nether wart block.
- **L273-L273** [Javadoc] → `private static int range(Random rand, int min, int max)`
  > 1.16's {@code RangedInteger.randomValue}: min to max inclusive.

### `MobsClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/mobs/client/MobsClient.java`

- **L31-L34** [Javadoc] → `static final class RenderZombifiedPiglin extends RenderBiped<EntityPigZombie>`
  > 1.16.5's {@code PiglinRenderer(manager, true)}: shadow 0.5, the biped layers (head item, elytra, held item)
  > and armor whose arms follow the zombie pose, as its {@code BipedArmorLayer} copies the body's pose.

### `ItemMusicDisc`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/ItemMusicDisc.java`

- **L17-L17** [Javadoc] → `public int comparatorSignal()`
  > @return the comparator signal from a jukebox playing this disc (1.16's {@code analogOutput})
- **L22-L22** [Javadoc] → `public SoundEvent music()`
  > @return the disc's sound event (vanilla's getter is client-only)

### `MusicChoice`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicChoice.java`

- **L15-L15** [Javadoc] → `public static final class Track`
  > 1.16's {@code BackgroundMusicSelector}: a sound event, the wait before it, and whether it cuts off other music.
- **L18-L18** [Javadoc] → `public final int minDelay`
  > Ticks to wait, at least, after a track ends before this one starts.
- **L20-L20** [Javadoc] → `public final int maxDelay`
  > Ticks to wait, at most.
- **L22-L22** [Javadoc] → `public final boolean replaceCurrent`
  > True if this track stops a different one that is playing (menu, credits, the End); false lets it finish.
- **L32-L32** [Javadoc] → `public ResourceLocation name()`
  > @return the event's name, which is how 1.16 tells two tracks apart
- **L44-L44** [Javadoc] → `public enum Dimension`
  > Where the player is, as far as music cares.
- **L51-L51** [Javadoc] → `public static final Track CREATIVE`
  > 20w17a: creative music no longer cuts off the survival track (12000-24000, was 1200-3600 and replacing).
- **L63-L63** [Javadoc] → `public static Track game(SoundEvent event)`
  > 1.16's {@code BackgroundMusicTracks.createGameMusic}: 10 to 20 minutes apart, never cutting off another track.
- **L68-L68** [Javadoc] → `public static Track legacy(SoundEvent event, int minDelay, int maxDelay)`
  > A track a dimension of another mod asks for (Forge's {@code WorldProvider.getMusicType}), with 1.12.2's rule: it replaces.
- **L73-L73** [Javadoc] → `static void setNether(NetherBiomes.Kind kind, SoundEvent event)`
  > Called by {@link MusicContent} once the nether's music events exist.
- **L78-L81** [Javadoc] → `public static Track nether(NetherBiomes.Kind kind)`
  > @return a nether biome's track (1.16: {@code music.nether.<biome>}, game-music delays), or null while the
  > stream's sound events are not registered. Warped forest's event has no sounds in 1.16, so it stays silent.
- **L87-L97** [Javadoc] → `public static Track inWorld(@Nullable Track dimensionOwn, Dimension dimension, boolean endBoss, boolean creativeFlying, @Nullable NetherBiomes.Kind biome)`
  > The music for a player in a world (1.16.5's {@code getSituationalMusic} past the credits and menu cases).
  >
  > @param dimensionOwn   what the dimension itself asks for (another mod's dimension), or null; it wins, as in
  >                       Forge 1.12.2
  > @param dimension      the player's dimension
  > @param endBoss        the boss bar asks for the dragon music (1.12.2's {@code shouldPlayEndBossMusic})
  > @param creativeFlying creative mode with flying allowed
  > @param biome          the nether biome at the player's feet ({@link NetherBiomes#at}), or null for any other
  >                       biome

### `MusicContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicContent.java`

- **L28-L28** [Javadoc] → `public static final int PIGSTEP_SIGNAL`
  > 1.16's {@code music_disc_pigstep}: comparator signal 13.
- **L31-L34** [Javadoc] → `public static final int PIGSTEP_WEIGHT`
  > Pigstep's chance in a fortress chest: one pool rolled once, Pigstep 5 against nothing 84, which is its chance in
  > a 1.16 bastion's {@code bastion_other} chests (5 of 89).
- **L48-L48** [Javadoc] → `public static void registerItems(RegistryEvent.Register<Item> event)`
  > Items register before sound events, so the events are made here (see {@link Sounds}).
- **L63-L63** [Javadoc] → `public static void lootLoad(LootTableLoadEvent event)`
  > Pigstep in nether fortress chests, off by default: 1.16 puts it in bastions only (stream X).

### `MusicHooks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicHooks.java`

- **L16-L16** [Javadoc] → `public static boolean active()`
  > @return true while the stream is on; off, the jukebox runs as vanilla's
- **L21-L25** [Javadoc] → `public static int jukeboxSignal(World world, BlockPos pos)`
  > @return the comparator signal of a jukebox playing one of this mod's discs (Pigstep: 13, as 1.16), or -1 to
  > let vanilla's code answer. 1.12.2 counts the signal from item ids, which gives a modded disc a number in the
  > thousands.

### `MusicPlayer`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/MusicPlayer.java`

- **L11-L11** [Javadoc] → `public interface Speaker`
  > Plays music for a {@link MusicPlayer}.
- **L13-L16** [Javadoc] → `Object play(SoundEvent event)`
  > Starts a track and returns its handle. An event with no sounds (warped forest's) returns a handle that never
  > plays, as 1.16 does with its empty sound.
- **L37-L37** [Javadoc] → `public void tick(MusicChoice.Track track)`
  > One game tick (1.16's {@code tick()}), with the music the situation asks for.
- **L56-L56** [Javadoc] → `public void start(MusicChoice.Track track)`
  > Starts a track now (1.16's {@code startPlaying}).
- **L63-L63** [Javadoc] → `public void stop()`
  > Stops the music (1.16's {@code stopPlaying}, which changing dimension calls) and waits 5 s longer for the next.
- **L73-L73** [Javadoc] → `public boolean isPlaying(MusicChoice.Track track)`
  > @return true if this track is the one playing (1.16's {@code isPlayingMusic})
- **L78-L78** [Javadoc] → `public Object current()`
  > @return the handle of the track playing, or null
- **L84-L84** [Javadoc] → `public int delay()`
  > @return ticks until the next track may start

### `NetherAmbience`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/NetherAmbience.java`

- **L14-L14** [Javadoc] → `public static final int MOOD_TICK_DELAY`
  > {@code MoodSoundAmbience}: ticks of darkness before a mood sound, for every nether biome.
- **L16-L16** [Javadoc] → `public static final int MOOD_SEARCH_EXTENT`
  > {@code MoodSoundAmbience}: how far from the player a mood sound's position is looked for.
- **L18-L18** [Javadoc] → `public static final double MOOD_OFFSET`
  > {@code MoodSoundAmbience}: how much farther than that position the sound is played.
- **L20-L20** [Javadoc] → `public static final double ADDITIONS_CHANCE`
  > {@code SoundAdditionsAmbience}: the chance per tick of an addition, for every nether biome.
- **L23-L23** [Javadoc] → `public static final class Settings`
  > One biome's ambience.
- **L51-L51** [Javadoc] → `static void makeEvents()`
  > Makes the fifteen sound events ({@code ambient.<biome>.loop/mood/additions}); called while items register.
- **L59-L59** [Javadoc] → `public static Settings of(@Nullable NetherBiomes.Kind kind)`
  > @return a nether biome's ambience, or null (another biome, or the stream switched off)
- **L65-L69** [Javadoc] → `public static float mood(float moodiness, int skyLight, int blockLight, int tickDelay)`
  > One tick of 1.16's mood: sky light at the sampled position lowers it a little; without sky light, block light
  > above 0 lowers it and darkness (block light 0) raises it by {@code 1 / tickDelay}. The caller plays the mood
  > sound and resets to 0 at 1 or more, and clamps it at 0 otherwise.

### `BiomeSounds`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/client/BiomeSounds.java`

- **L46-L46** [Javadoc] → `NetherAmbience.Settings settings()`
  > @return the ambience playing now, or null outside the nether biomes
- **L52-L52** [Javadoc] → `void tick(boolean on)`
  > One player tick. With {@code on} false every loop fades out and nothing new plays.
- **L112-L112** [Javadoc] → `void retire()`
  > Fades every loop out, for a handler being replaced (1.16 drops it with its player).
- **L124-L124** [Javadoc] → `static final class Loop extends MovingSound`
  > 1.16's {@code BiomeSoundHandler.Sound}: a looping ambient sound that follows the listener and fades over 40 ticks.

### `Music116Step`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/client/Music116Step.java`

- **L58-L58** [Javadoc] → `static boolean underWater(Minecraft mc)`
  > 1.16.5's {@code player.isUnderWater()} in a biome of the ocean or river category.

### `MusicClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/music/client/MusicClient.java`

- **L34-L34** [Javadoc] → `public void clientTick(TickEvent.ClientTickEvent event)`
  > 1.16's {@code ClientPlayNetHandler.handleRespawn}: a new dimension stops the music (and 5 s more to wait).
- **L54-L54** [Javadoc] → `public void playerTick(TickEvent.PlayerTickEvent event)`
  > 1.16 ticks the ambience at the end of the client player's own tick.
- **L70-L73** [Javadoc] → `public void playSound(PlaySoundEvent event)`
  > 1.16's nether biomes have their own mood sounds instead of the cave sounds 1.12.2's client world plays anywhere
  > dark: those are dropped while a nether biome's ambience plays.

### `AncientDebrisGeneration`

`src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/AncientDebrisGeneration.java`

- **L51-L51** [Javadoc] → `private static boolean replaceable(Block block)`
  > 1.16's {@code NETHER_ORE_REPLACEABLES}: netherrack, basalt, blackstone.

### `EntityFireproofItem`

`src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/EntityFireproofItem.java`

- **L55-L55** [Javadoc] → `public boolean attackEntityFrom(net.minecraft.util.DamageSource source, float amount)`
  > 1.16's {@code Item.canBeHurtBy}: a fire-resistant item ignores every fire damage.
- **L61-L61** [Javadoc] → `public void playSound(net.minecraft.util.SoundEvent sound, float volume, float pitch)`
  > 1.12.2's item update fizzes in lava even for items that cannot burn; 1.16 is silent for these.

### `Fireproof`

`src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/Fireproof.java`

- **L25-L25** [Javadoc] → `private static final UUID[] KNOCKBACK`
  > 1.16's armor knockback modifier ids, one per slot (vanilla's ARMOR_MODIFIER_UUID_PER_SLOT).
- **L37-L37** [Javadoc] → `public static class Plain extends Item`
  > Scrap and the ingot.
- **L61-L61** [Javadoc] → `public static class DebrisItem extends ItemBlock`
  > Ancient debris and the netherite block as items.

### `NetheriteContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/netherite/NetheriteContent.java`

- **L41-L41** [Javadoc] → `public static final Item.ToolMaterial TOOLS`
  > 1.16's NETHERITE tier: level 4, 2031 uses, speed 9, damage bonus 4, enchantability 15.
- **L44-L44** [Javadoc] → `public static final ItemArmor.ArmorMaterial ARMOR`
  > 1.16's NETHERITE armor: durability factor 37, 3/6/8/3, enchantability 15, toughness 3.
- **L54-L54** [Javadoc] → `private static final Map<Item, Item> UPGRADES`
  > diamond piece -> netherite piece, in 1.16's order
- **L127-L127** [Javadoc] → `public static void init()`
  > Called from init: the smithing upgrades, for whichever smithing table reads Backport Core's registry.
- **L137-L137** [Javadoc] → `public static Item upgradeOf(Item diamond)`
  > @return the netherite piece a diamond piece upgrades to, or null

### `BlockLantern`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/BlockLantern.java`

- **L24-L24** [Javadoc] → `private static final AxisAlignedBB STANDING`
  > 1.14's {@code LanternBlock} shapes, the body and the cap as one box each way up.

### `CenterSupport`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/CenterSupport.java`

- **L23-L23** [Javadoc] → `public static boolean byShape(IBlockAccess world, BlockPos at, EnumFacing face)`
  > @return true if the block at {@code at} holds up the middle of its {@code face} by its shape alone

### `ContainerSmithingTable`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/ContainerSmithingTable.java`

- **L72-L72** [Javadoc] → `public static ItemStack upgrade(ItemStack base, ItemStack addition)`
  > @return what these two inputs make, or empty
- **L163-L163** [Javadoc] → `private boolean acceptedAsAddition(ItemStack stack)`
  > True if the item in the first slot would take this as its addition.
- **L168-L168** [Javadoc] → `private class ResultSlot extends Slot`
  > Taking the result uses up one of each input, with 1.16's hammering sound.

### `EntityCrossbowArrow`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/EntityCrossbowArrow.java`

- **L13-L13** [Javadoc] → `public class EntityCrossbowArrow extends EntityTippedArrow implements Piercing.Arrow`
  > An arrow or tipped arrow from a crossbow: vanilla's, able to pierce. See {@link Piercing}.

### `EntityCrossbowFirework`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/EntityCrossbowFirework.java`

- **L137-L137** [Javadoc] → `private RayTraceResult findHit()`
  > What lies between here and where it will be next tick: the nearest living thing, else a block.
- **L180-L180** [Javadoc] → `private void dealExplosionDamage()`
  > Vanilla's {@code dealExplosionDamage}, credited to the shooter.

### `EntityCrossbowSpectralArrow`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/EntityCrossbowSpectralArrow.java`

- **L13-L13** [Javadoc] → `public class EntityCrossbowSpectralArrow extends EntitySpectralArrow implements Piercing.Arrow`
  > A spectral arrow from a crossbow: vanilla's, able to pierce. See {@link Piercing}.

### `ItemCrossbow`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/ItemCrossbow.java`

- **L43-L43** [Javadoc] → `private static final float ARROW_SPEED`
  > Arrow and rocket speeds, and the spread of 1.14's crossbow.
- **L126-L126** [Javadoc] → `public EnumAction getItemUseAction(ItemStack stack)`
  > The bow's pose while drawing, the nearest 1.12.2 has to 1.14's own.
- **L137-L137** [Javadoc] → `public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged)`
  > Loading and firing change the stack's tags; neither should look like swapping items.
- **L143-L143** [Javadoc] → `public static int chargeTicks(ItemStack stack)`
  > 1.14's {@code getChargeTime}: 25 ticks, five fewer for each level of Quick Charge.
- **L155-L158** [Javadoc] → `private static ItemStack findAmmo(EntityLivingBase user)`
  > 1.14's ammunition: an arrow or rocket in either hand, else the first arrow in the inventory.
  > Rockets are only ever taken from a hand.
- **L178-L178** [Javadoc] → `private static boolean load(EntityLivingBase user, ItemStack crossbow)`
  > Takes one piece of ammunition (none in creative) and loads it, three times over with Multishot.
- **L242-L242** [Javadoc] → `private static void fire(World world, EntityLivingBase shooter, ItemStack crossbow, float speed, float inaccuracy)`
  > 1.14's {@code fireProjectiles}: everything loaded, the second and third ten degrees either side.
- **L285-L288** [Javadoc] → `public static EntityArrow arrow(World world, EntityLivingBase shooter, ItemStack crossbow, ItemStack ammo)`
  > An arrow of the kind loaded. Vanilla's three kinds are this mod's own subclasses, which know how
  > to pierce; another mod's arrow is made by its own item and flies as it always does.
- **L311-L314** [Javadoc] → `private static Vec3d spread(EntityLivingBase shooter, float angle)`
  > Where the shooter is looking, turned by an angle about the shooter's own up - so a multishot's
  > side arrows spread across the crosshair however steeply it is aimed, as 1.14's do.
- **L325-L325** [Javadoc] → `private static Vec3d direction(float pitch, float yaw)`
  > {@code Entity.getVectorForRotation}, which is protected.
- **L334-L334** [Javadoc] → `private static float[] pitches(Random random)`
  > 1.14's three shot pitches: the middle at 1, the sides a little higher, one more than the other.

### `OwnedContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/OwnedContent.java`

- **L41-L41** [Javadoc] → `static final SoundEvent[] CROSSBOW_QUICK_CHARGE`
  > The start of a load with Quick Charge I, II and III, in place of {@link #CROSSBOW_LOADING_START}.
- **L46-L46** [Javadoc] → `public static Block lantern`
  > Village &amp; Pillage's blocks that 1.16's bastions use (stream X): lantern, smooth quartz slab, stone brick wall.
- **L50-L50** [Javadoc] → `public static Block mossyStoneBrickStairs`
  > And what 1.16's {@code block_age} turns ruined portals' stone bricks into: the mossy stairs, slab and wall.
- **L67-L67** [Javadoc] → `public static boolean copies()`
  > @return true when this game has no Village &amp; Pillage, so this mod registers its copies
- **L72-L75** [Javadoc] → `public static boolean crossbowCopy()`
  > @return true when this mod registers the crossbow copy: no Village &amp; Pillage, and none of the other
  > crossbows the owner itself steps aside for
- **L80-L80** [Javadoc] → `public static int level(@Nullable Enchantment enchantment, ItemStack stack)`
  > @return the level of one of the copy's crossbow enchantments on a stack, 0 when it has none
- **L123-L126** [Javadoc] → `public static void remapEnchantments(RegistryEvent.MissingMappings<Enchantment> event)`
  > These enchantments go by vanilla's ids ({@code minecraft:quick_charge}), as current Java lists them: a world saved
  > with this mod's old ids keeps its enchanted items.
- **L173-L177** [Javadoc] → `public static void preInit()`
  > Called from pre-init. Backport Core asks the smithing table's owner how its upgrades are set up; without
  > Village &amp; Pillage this mod is that owner, with Village &amp; Pillage's defaults: upgrades on, other
  > mods' netherite found by name, crafting-grid upgrades of other mods left as they are.

### `Piercing`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/Piercing.java`

- **L20-L20** [Javadoc] → `public interface Arrow`
  > What an arrow subclass offers to have this work for it.
- **L24-L24** [Javadoc] → `void hit(RayTraceResult result)`
  > The arrow's own hit, without the piercing - its superclass's {@code onHit}.
- **L31-L31** [Javadoc] → `private int ticksInAir`
  > Ticks in flight, kept here because the arrow's own count is private.
- **L46-L46** [Javadoc] → `void tick(boolean inGround)`
  > From the arrow's {@code onUpdate}, before its own: keeps count of the ticks in flight.
- **L51-L51** [Javadoc] → `void onHit(RayTraceResult result)`
  > From the arrow's {@code onHit}.
- **L75-L79** [Javadoc] → `private void hitNextOnPath()`
  > An arrow covers three blocks a tick, and stops looking once it has hit something; so one that has
  > just gone through a target would sail past the next one if it stood within the same tick's
  > flight. 1.14 keeps looking along the rest of the path, and so does this.
- **L101-L104** [Javadoc] → `Entity findEntityOnPath(Vec3d start, Vec3d end)`
  > {@code EntityArrow.findEntityOnPath}, passing over anything already pierced. Without piercing
  > the arrow's own is used.

### `CrossbowClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/client/CrossbowClient.java`

- **L33-L33** [Javadoc] → `public static void init()`
  > Called from the client setup; does nothing when the crossbow copy is not registered.
- **L115-L118** [Javadoc] → `private static boolean shown(EntityPlayerSP player, EnumHand hand)`
  > 1.14's choice of hands: while loading only the crossbow's hand is drawn, and a loaded crossbow
  > hides the other hand - from the off hand, only when the main hand is empty.
- **L134-L134** [Javadoc] → `private static void transformSide(int i, float equip)`
  > {@code ItemRenderer.transformSideFirstPerson}, private in 1.12.2.
- **L139-L139** [Javadoc] → `private static void transformSwing(int i, float swing)`
  > {@code ItemRenderer.transformFirstPerson}, private in 1.12.2.

### `SmithingClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/owned/client/SmithingClient.java`

- **L9-L9** [Javadoc] → `public final class SmithingClient`
  > Builds the smithing screen; reached only from the client side of the gui handler.

### `AbstractPiglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/AbstractPiglin.java`

- **L55-L55** [Javadoc] → `private static final DataParameter<Boolean> AGGRESSIVE`
  > 1.16's {@code MobEntity.isAggressive}, which 1.12.2 lacks: set while it has an attack target.
- **L62-L62** [Javadoc] → `private int livingScan`
  > 1.16's brain sensors scan every 20 ticks, each starting at a random point.
- **L106-L106** [Javadoc] → `protected abstract SoundEvent convertedSound()`
  > @return the zombified piglin's conversion sound for this kind
- **L109-L109** [Javadoc] → `protected abstract void tickBrain()`
  > The brain's tick: 1.16's {@code Brain.tick}, then the subclass's {@code updateActivity}.
- **L163-L163** [Javadoc] → `public boolean isConverting()`
  > @return true outside the nether (1.16's dimensions that are not piglin-safe), unless immune or AI-less
- **L172-L172** [Javadoc] → `protected EntityPigZombie finishConversion()`
  > 1.16's {@code convertTo(ZOMBIFIED_PIGLIN, true)}: same place, equipment, age, name; 10 s of Nausea.
- **L202-L202** [Javadoc] → `public float dropChance(EntityEquipmentSlot slot)`
  > @return the drop chance 1.12.2 keeps for a slot (2 is a guaranteed drop)
- **L208-L208** [Javadoc] → `public void setGuaranteedDrop(EntityEquipmentSlot slot)`
  > 1.16's {@code setGuaranteedDrop}.
- **L213-L213** [Javadoc] → `protected void setItemSlotAndDropWhenKilled(EntityEquipmentSlot slot, ItemStack stack)`
  > 1.16's {@code setItemSlotAndDropWhenKilled}.
- **L240-L240** [Javadoc] → `protected abstract void sense(List<EntityLivingBase> nearby, List<EntityLivingBase> visible)`
  > The subclass's own sensor, run right after the living-entities scan with its results.
- **L263-L263** [Javadoc] → `public List<EntityLivingBase> visibleLiving()`
  > @return the living entities seen at the last scan (1.16's VISIBLE_LIVING_ENTITIES)
- **L268-L271** [Javadoc] → `public boolean isTargetable(EntityLivingBase e)`
  > 1.16's {@code Sensor.isEntityTargetable}: within 16 blocks (less for a sneaking or invisible one, unless it is
  > the attack target) and in line of sight.
- **L283-L283** [Javadoc] → `static double visibility(EntityLivingBase e)`
  > 1.16's {@code LivingEntity.getVisibilityPercent}, without mob heads.
- **L304-L304** [Javadoc] → `public static boolean isAttackAllowed(@Nullable EntityLivingBase e)`
  > 1.16's {@code EntityPredicates.ATTACK_ALLOWED}: anything but creative or spectator players, or any player in peaceful.
- **L338-L338** [Javadoc] → `public void setWalkAndLook(Entity target, float speed, int closeEnough)`
  > 1.16's {@code BrainUtil.setWalkAndLookTargetMemories} for an entity.
- **L344-L344** [Javadoc] → `public void setWalkAndLook(BlockPos target, float speed, int closeEnough)`
  > As {@link #setWalkAndLook(Entity, float, int)} for a block position.
- **L350-L350** [Javadoc] → `public void setWalkTarget(Object target, float speed, int closeEnough)`
  > @param target an entity or a {@link BlockPos}
- **L370-L370** [Javadoc] → `public void setLookTarget(Object target)`
  > @param target an entity or a {@link Vec3d}
- **L388-L388** [Javadoc] → `public boolean isWalkingAwayFrom(Vec3d danger, float speed)`
  > 1.16's {@code RunAwayTask.alreadyWalkingAwayFromPosWithSameSpeed}.
- **L421-L421** [Javadoc] → `private void tickWalk()`
  > 1.16's {@code WalkToTargetTask}: paths to the walk target, re-paths when it moves 2 blocks, gives up when stuck.
- **L471-L471** [Javadoc] → `private void tickLook()`
  > 1.16's {@code LookTask}: looks at the look target until it is out of sight, gone, or 45-90 ticks have passed.
- **L496-L496** [Javadoc] → `public boolean isWithinMeleeAttackRange(EntityLivingBase target)`
  > 1.16's {@code BrainUtil.isWithinMeleeAttackRange}.
- **L502-L502** [Javadoc] → `public boolean attackEntityAsMob(Entity target)`
  > {@code EntityMob.attackEntityAsMob}: the held weapon's damage and knockback, fire aspect, shield disabling by axes.
- **L541-L541** [Javadoc] → `public boolean isHoldingMeleeWeapon()`
  > @return true when the main hand holds a tool or weapon (1.16's {@code isHoldingMeleeWeapon}: a tiered item)
- **L606-L606** [Javadoc] → `protected boolean canReplaceEqualItem(ItemStack candidate, ItemStack current)`
  > 1.16's {@code canReplaceEqualItem}: the less damaged one, or the one with tags beyond damage.
- **L630-L630** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.16's {@code checkPiglinSpawnRules}: anywhere but on nether wart blocks; no light rule.

### `Bartering`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/Bartering.java`

- **L33-L33** [Javadoc] → `static void register()`
  > Called once, from registration: the table and its condition and functions.
- **L41-L41** [Javadoc] → `public static List<ItemStack> roll(EntityPiglin piglin)`
  > @return one barter's worth of items for this piglin
- **L71-L71** [Javadoc] → `static final class Registered implements LootCondition`
  > {@code retrofuturenetherupdate:registered}: true when every named item and enchantment exists.

### `BastionMobs`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/BastionMobs.java`

- **L18-L23** [Javadoc] → `public static EntityLiving spawn(World world, BlockPos at, float yaw, String template)`
  > Spawns one bastion mob at a block, facing {@code yaw}.
  >
  > @param template one of the four names above
  > @return the entity spawned, or null when piglins are switched off or the name is unknown

### `Crossbows`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/Crossbows.java`

- **L23-L23** [Javadoc] → `private static final String[] NAMES`
  > Where to look, in order: the owner's, the copy, then the crossbows the owner itself steps aside for.
- **L30-L30** [Javadoc] → `public static Item item()`
  > @return the crossbow item piglins carry in this game, or null when no mod adds one
- **L43-L43** [Javadoc] → `public static boolean isCrossbow(ItemStack stack)`
  > @return true for anything a piglin treats as a crossbow (1.16's {@code instanceof CrossbowItem}), by name
- **L70-L70** [Javadoc] → `public static int chargeTicks(ItemStack stack)`
  > @return 1.14's charge time for a crossbow: 25 ticks, 5 fewer per level of the copy's Quick Charge
- **L75-L75** [Javadoc] → `public static boolean multishot(ItemStack stack)`
  > @return true when the held crossbow is the copy with Multishot
- **L80-L80** [Javadoc] → `public static EntityArrow arrow(World world, EntityLivingBase shooter, ItemStack crossbow)`
  > @return the arrow a crossbow shot makes: the copy's own (so its Piercing goes with it) or vanilla's

### `EntityPiglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/EntityPiglin.java`

- **L51-L51** [Javadoc] → `Activity activity`
  > The current activity (server).
- **L53-L53** [Javadoc] → `int rideCountdown`
  > The baby's ride-a-hoglin countdown, -1 until first needed.
- **L55-L55** [Javadoc] → `boolean structureSpawn`
  > Set by {@link BastionMobs} before the first spawn: 1.16's {@code SpawnReason.STRUCTURE}.
- **L208-L208** [Javadoc] → `ItemStack createSpawnWeapon()`
  > Half crossbow (the owner's, or the copy), half golden sword.
- **L238-L238** [Javadoc] → `protected void updateEquipmentIfNeeded(EntityItem item)`
  > 1.12.2's item pickup check, which 1.16 calls {@code wantsToPickUp}/{@code pickUpItem}.
- **L255-L255** [Javadoc] → `protected boolean canReplaceCurrentItem(ItemStack candidate, ItemStack current)`
  > 1.16's piglin: gold and crossbows beat anything else, and an adult never trades its crossbow for a non-crossbow.
- **L275-L275** [Javadoc] → `boolean equipItemIfPossible(ItemStack stack)`
  > 1.16's {@code equipItemIfPossible}. @return true if it now wears or holds it
- **L294-L294** [Javadoc] → `void holdInOffHand(ItemStack stack)`
  > Gold being admired always drops if it dies, without keeping the piglin from despawning.
- **L304-L304** [Javadoc] → `ItemStack addToInventory(ItemStack stack)`
  > 1.16's {@code Inventory.addItem}: merges into stacks of the same item, then empty slots. @return what is left
- **L364-L364** [Javadoc] → `public boolean startRiding(Entity vehicle, boolean force)`
  > A baby boarding a hoglin climbs to the top of up to three riders.
- **L389-L389** [Javadoc] → `private int chargeStartTick`
  > Client: when the current charge started, for the arm pose.
- **L433-L433** [Javadoc] → `void stopShooting()`
  > 1.16's {@code ShootTargetTask.stop}: a half-drawn crossbow is let down; a loaded one stays loaded.
- **L443-L443** [Javadoc] → `void shootAt(EntityLivingBase target)`
  > {@code ICrossbowUser.performCrossbowAttack(1.6)}: 14 - 4 x difficulty inaccuracy, Multishot's side bolts.
- **L476-L476** [Javadoc] → `public float chargeProgress(float partialTicks)`
  > Client: how far into its 25-tick charge it is, 0 to 1.
- **L492-L492** [Javadoc] → `public PiglinAction getArmPose()`
  > 1.16's {@code getArmPose}, from what the client knows.
- **L519-L519** [Javadoc] → `public void playLivingSound()`
  > 1.16's {@code AbstractPiglinEntity.playAmbientSound}: only while idle.

### `EntityPiglinBrute`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/EntityPiglinBrute.java`

- **L72-L72** [Javadoc] → `public void setHome(BlockPos home)`
  > 1.16's {@code PiglinBruteBrain.initMemories}: home is where it spawned.
- **L88-L88** [Javadoc] → `public void onUpdate()`
  > Despawns in peaceful, as a 1.16 monster that does not say otherwise.
- **L97-L97** [Javadoc] → `protected void updateEquipmentIfNeeded(EntityItem item)`
  > Picks up golden axes only.
- **L187-L187** [Javadoc] → `public EntityLivingBase findNearestValidAttackTarget()`
  > {@code PiglinBruteBrain.findNearestValidAttackTarget}: anger, then a player within 12, then a nemesis.
- **L207-L207** [Javadoc] → `private boolean walkTowardsHome()`
  > {@code WalkTowardsPosTask(HOME, 0.6, 2, 100)}: head home from up to 100 blocks, at most every 80 ticks.
- **L220-L220** [Javadoc] → `private boolean work()`
  > {@code WorkTask(HOME, 0.6, 5)}: within 5 of home, stroll somewhere near, at most every 180 ticks.

### `Memories`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/Memories.java`

- **L14-L14** [Javadoc] → `public enum Mem`
  > 1.16's memory module types this port uses.
- **L44-L44** [Javadoc] → `public void set(Mem key, @Nullable Object value)`
  > Sets a memory with no expiry; a null value erases it.
- **L49-L49** [Javadoc] → `public void setFor(Mem key, @Nullable Object value, long ticks)`
  > Sets a memory that is forgotten after this many ticks; a null value erases it.
- **L79-L79** [Javadoc] → `public long timeLeft(Mem key)`
  > @return the ticks left before a memory is forgotten, or -1 when it never is (or is absent)
- **L85-L85** [Javadoc] → `public boolean is(Mem key, Object value)`
  > 1.16's {@code isMemoryValue}.
- **L90-L90** [Javadoc] → `public void tick()`
  > Counts every expiring memory down by one tick and forgets those that ran out.

### `PiglinAction`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/PiglinAction.java`

- **L3-L3** [Javadoc] → `public enum PiglinAction`
  > 1.16's {@code PiglinAction}: the arm pose the client draws, worked out from synced state on either side.

### `PiglinContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/PiglinContent.java`

- **L91-L91** [Javadoc] → `public static void init()`
  > Called from init: piglins in the nether wastes.
- **L118-L118** [Javadoc] → `public static boolean isGuardedContainer(Container container)`
  > @return true for the containers 1.16 guards: chests, ender chests, barrels, shulker boxes, container minecarts
- **L143-L143** [Javadoc] → `static final class ItemSnoutPattern extends Item`
  > The Snout banner pattern: a pattern item (one to a stack, uncommon), named "Banner Pattern" over "Snout".

### `PiglinTasks`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/PiglinTasks.java`

- **L49-L49** [Javadoc] → `private static final ResourceLocation HOGLIN_ID`
  > Entity ids compared on every sensor pass, made once rather than per entity.
- **L60-L60** [Javadoc] → `static int seconds(Random random, int min, int max)`
  > 1.16's {@code TickRangeConverter.rangeOfSeconds(min, max).randomValue}.
- **L103-L103** [Javadoc] → `private static void core(EntityPiglin p)`
  > 1.16's CORE activity (the look, walk and door tasks are {@link AbstractPiglin}'s).
- **L144-L144** [Javadoc] → `private static void updateActivity(EntityPiglin p)`
  > Picks the activity: 1.16's {@code updateActivity}, first half.
- **L184-L184** [Javadoc] → `private static void afterActivity(EntityPiglin p)`
  > 1.16's {@code updateActivity}, second half.
- **L343-L343** [Javadoc] → `static boolean lookAt(AbstractPiglin p, java.util.function.Predicate<EntityLivingBase> what, double range)`
  > 1.16's {@code LookAtEntityTask}: when it looks at nothing, look at the nearest visible match within range.
- **L357-L357** [Javadoc] → `static void findInteraction(AbstractPiglin p, double range)`
  > 1.16's {@code FindInteractionAndLookTargetTask(PLAYER, range)}.
- **L371-L371** [Javadoc] → `static boolean interactWith(AbstractPiglin p, Class<? extends EntityLivingBase> kind, double range, float speed, int close)`
  > 1.16's {@code InteractWithEntityTask}: walk up to a visible one of these within range and look at it.
- **L387-L387** [Javadoc] → `static boolean walkRandomly(AbstractPiglin p, float speed, int horizontal, int vertical)`
  > 1.16's {@code WalkRandomlyTask}.
- **L399-L399** [Javadoc] → `static boolean walkTowardsLookTarget(AbstractPiglin p, float speed, int close)`
  > 1.16's {@code WalkTowardsLookTargetTask}.
- **L409-L409** [Javadoc] → `private static void avoidRepellent(EntityPiglin p)`
  > 1.16's {@code RunAwayTask.pos(NEAREST_REPELLENT, 1.0, 8, false)}.
- **L417-L417** [Javadoc] → `static void runAway(AbstractPiglin p, Vec3d danger, float speed, int range)`
  > 1.16's {@code RunAwayTask}: walk to a spot up to 16 blocks off, away from the danger, if it is within range.
- **L431-L431** [Javadoc] → `private static void forgetAttackTarget(EntityPiglin p)`
  > {@code ForgetAttackTargetTask(isAdult, findNearestValidAttackTarget)}: pick a fight with the nearest valid target.
- **L442-L442** [Javadoc] → `private static void startHunt(EntityPiglin p)`
  > 1.16's {@code StartHuntTask}.
- **L457-L457** [Javadoc] → `private static void babySometimesRideBabyHoglin(EntityPiglin p)`
  > {@code RunSometimesTask(PiglinIdleActivityTask(isBaby, NEAREST_VISIBLE_BABY_HOGLIN, RIDE_TARGET, 10-30 s), 10-40 s)}.
- **L479-L479** [Javadoc] → `static void pickUpItem(EntityPiglin p, EntityItem entity)`
  > 1.16's {@code pickUpItem}: nuggets whole, anything else one at a time; admire, eat, wear or keep it.
- **L503-L503** [Javadoc] → `private static void triggerDistracted(EntityPiglin p, EntityItem entity, ItemStack stack)`
  > <i>Oh Shiny</i>: a player in gold armor threw a loved item an adult piglin picked up.
- **L533-L533** [Javadoc] → `static void stopHoldingOffHandItem(EntityPiglin p, boolean barter)`
  > 1.16's {@code stopHoldingOffHandItem}: after admiring gold, barter it (an adult), or keep or wear the item.
- **L555-L555** [Javadoc] → `static void cancelAdmiring(EntityPiglin p)`
  > 1.16's {@code cancelAdmiring}, when it converts: drop what it was admiring.
- **L586-L586** [Javadoc] → `static void throwItem(EntityLivingBase thrower, ItemStack stack, Vec3d at)`
  > 1.16's {@code BrainUtil.throwItem}: from just below the eyes, at 0.3 blocks a tick toward the spot.
- **L602-L602** [Javadoc] → `static boolean wantsToPickup(EntityPiglin p, ItemStack stack)`
  > 1.16's {@code wantsToPickup}.
- **L626-L626** [Javadoc] → `static boolean mobInteract(EntityPiglin p, EntityPlayer player, EnumHand hand)`
  > 1.16's {@code mobInteract}: handed gold, an adult admires it. @return true if it took the item
- **L658-L661** [Javadoc] → `public static void angerNearbyPiglins(EntityPlayer player, boolean requireLineOfSight)`
  > 1.16's {@code angerNearbyPiglins}: idle piglins within 16 blocks of the player (that can see them, when asked)
  > get angry at them. Called when a player opens a chest or breaks a guarded block.
- **L674-L674** [Javadoc] → `static boolean forgives(AbstractPiglin p, EntityLivingBase dead)`
  > {@code GetAngryTask} and {@code EndAttackTask}: a dead player is forgotten only with {@code forgiveDeadPlayers}.
- **L679-L679** [Javadoc] → `private static void setAngerTargetToNearestTargetablePlayerIfFound(AbstractPiglin p, EntityLivingBase fallback)`
  > 1.16's {@code setAngerTargetToNearestTargetablePlayerIfFound}.
- **L685-L685** [Javadoc] → `private static void broadcastUniversalAnger(AbstractPiglin p)`
  > 1.16's {@code broadcastUniversalAnger}: every adult piglin nearby turns on the nearest player it can see.
- **L695-L695** [Javadoc] → `static void wasHurtBy(EntityPiglin p, EntityLivingBase by)`
  > 1.16's {@code wasHurtBy}.
- **L727-L727** [Javadoc] → `static void maybeRetaliate(AbstractPiglin p, EntityLivingBase by)`
  > 1.16's {@code maybeRetaliate}, for piglins and brutes.
- **L757-L757** [Javadoc] → `public static void setAngerTarget(AbstractPiglin p, EntityLivingBase target)`
  > 1.16's {@code setAngerTarget}: angry at it for 30 s; a hunted hoglin means no more hunting for a while.
- **L807-L807** [Javadoc] → `public static EntityLivingBase findNearestValidAttackTarget(EntityPiglin p)`
  > 1.16's {@code findNearestValidAttackTarget}.
- **L981-L981** [Javadoc] → `public static BlockPos findNearestRepellent(World world, BlockPos at)`
  > 1.16's {@code findNearestRepellent}: 8 blocks across, 4 up or down, nearest first.
- **L1038-L1038** [Javadoc] → `public static boolean isHoglin(@Nullable Entity e)`
  > @return true for this mod's hoglin, by registry name (stream H's)
- **L1043-L1043** [Javadoc] → `static boolean canBeHunted(EntityLivingBase hoglin)`
  > 1.16's {@code HoglinEntity.canBeHunted}: an adult not marked as a bastion stable's own.
- **L1048-L1048** [Javadoc] → `public static boolean isZombified(@Nullable Entity e)`
  > 1.16's zombified piglins and zoglins: vanilla's zombie pigman (stream Z's zombified piglin) and our zoglin.
- **L1061-L1061** [Javadoc] → `static boolean isWithinAttackRange(AbstractPiglin p, EntityLivingBase target, int cooldown)`
  > 1.16's {@code BrainUtil.isWithinAttackRange(mob, target, cooldown)}: a crossbow's 8 blocks less cooldown, else melee reach.
- **L1069-L1069** [Javadoc] → `public static boolean isWearingGold(EntityLivingBase e)`
  > 1.16's {@code isWearingGold}: any piece of gold armor (Forge's {@code makesPiglinsNeutral}).
- **L1098-L1098** [Javadoc] → `public static boolean isLovedItem(ItemStack stack)`
  > @return true for current Java's {@code piglin_loved} items that exist in this game
- **L1139-L1139** [Javadoc] → `public static boolean isRepellentItem(ItemStack stack)`
  > @return true for current Java's {@code piglin_repellents} items: soul torch, soul lantern, soul campfire
- **L1152-L1152** [Javadoc] → `static boolean isRepellentBlock(IBlockState state)`
  > @return true for {@code piglin_repellents} blocks: soul fire, soul torch, soul lantern, and a lit soul campfire
- **L1178-L1178** [Javadoc] → `public static boolean isGuardedBlock(IBlockState state)`
  > @return true for current Java's {@code guarded_by_piglins} blocks
- **L1219-L1219** [Javadoc] → `static EntityEquipmentSlot slotFor(ItemStack stack)`
  > @return the slot 1.12.2 would put this in

### `Shuffled`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/Shuffled.java`

- **L10-L10** [Javadoc] → `interface Behavior<P>`
  > One entry: tries to start; returns false when it cannot.
- **L27-L27** [Javadoc] → `Shuffled<P> idle(int weight, int min, int max)`
  > Adds {@code DummyTask(min, max)}: stand idle for min to max ticks.

### `ModelPiglin`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/client/ModelPiglin.java`

- **L128-L128** [Javadoc] → `private void crossbowHold(boolean rightHanded)`
  > 1.16's {@code ModelHelper.animateCrossbowHold}.
- **L138-L138** [Javadoc] → `private void crossbowCharge(boolean rightHanded, float progress)`
  > 1.16's {@code ModelHelper.animateCrossbowCharge}.
- **L153-L153** [Javadoc] → `private void swingWeaponDown(EntityLiving mob, float attackTime, float ageInTicks)`
  > 1.16's {@code ModelHelper.swingWeaponDown} and {@code bobArms}.

### `PiglinClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/piglin/client/PiglinClient.java`

- **L49-L49** [Javadoc] → `protected void applyRotations(T entity, float ageInTicks, float rotationYaw, float partialTicks)`
  > 1.16's {@code isShaking}: a converting piglin trembles.

### `BlockSoulFire`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/BlockSoulFire.java`

- **L36-L36** [Javadoc] → `public static boolean isBase(Block block)`
  > @return true if soul fire can stand on this block (1.16's {@code soul_fire_base_blocks})
- **L62-L62** [Javadoc] → `public static void extinguish(World world, BlockPos pos)`
  > Puts it out, with vanilla fire's hiss (as punching a fire out does).

### `BlockSoulLantern`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/BlockSoulLantern.java`

- **L55-L55** [Javadoc] → `static boolean supports(IBlockAccess world, BlockPos pos, EnumFacing towards)`
  > @return true if the block on that side gives a lantern something to rest on or hang from

### `SoulContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/SoulContent.java`

- **L75-L78** [Javadoc] → `public static void remapEnchantments(RegistryEvent.MissingMappings<Enchantment> event)`
  > These enchantments go by vanilla's ids ({@code minecraft:soul_speed}), as current Java lists them: a world saved
  > with this mod's old ids keeps its enchanted items.
- **L136-L136** [Javadoc] → `public static boolean convert(World world, BlockPos pos)`
  > Turns vanilla fire standing on a soul block into soul fire. @return true if it did
- **L151-L151** [Javadoc] → `public static void punch(PlayerInteractEvent.LeftClickBlock event)`
  > Punching soul fire puts it out, as vanilla's {@code extinguishFire} does only for its own fire.

### `SoulSpeed`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/SoulSpeed.java`

- **L37-L37** [Javadoc] → `private static final Map<EntityLivingBase, BlockPos> LAST`
  > Each mob's block last tick, to act on block changes as 1.16's {@code onChangedBlock}.
- **L69-L69** [Javadoc] → `static BlockPos below(EntityLivingBase mob)`
  > @return the block 1.16 reads for movement: half a block under the feet
- **L74-L74** [Javadoc] → `static boolean onSoulBlock(EntityLivingBase mob)`
  > @return true on soul sand or soul soil (1.16's {@code soul_speed_blocks})
- **L110-L110** [Javadoc] → `static void changedBlock(EntityLivingBase mob, int level)`
  > 1.16's {@code onChangedBlock} part for Soul Speed: drop the boost, then add it again if still on soul.
- **L128-L131** [Javadoc] → `static boolean inSoulSand(EntityLivingBase mob)`
  > @return true if soul sand slowed the mob last move: vanilla's {@code doBlockCollisions} calls every block
  > whose position the slightly shrunk box covers

### `BlockSoulCampfire`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/BlockSoulCampfire.java`

- **L58-L58** [Javadoc] → `private static final AxisAlignedBB SHAPE`
  > 1.14's shape: a slab seven sixteenths high.
- **L61-L61** [Javadoc] → `static final int EXTINGUISH_EVENT`
  > The block event 1.12.2 plays as a fire going out: a hiss, as 1.14's shovel and potion use.
- **L77-L80** [Javadoc] → `public static boolean isSmokeSource(IBlockState state)`
  > @return true for a lit campfire - the hook for bees calming over smoke (1.15). See the class
  > notes; nothing in this mod calls it.
- **L85-L85** [Javadoc] → `public static boolean isLit(IBlockState state)`
  > @return true if this state is one of this mod's campfires, lit
- **L119-L122** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer)`
  > Placed lit, facing the way the player looks, a signal fire if there is hay underneath; placed into a
  > water source, unlit (1.16.5: {@code LIT = !waterlogged}).
- **L132-L132** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos from)`
  > 1.14's {@code updateShape} for the block below: hay placed or taken away under it.
- **L165-L172** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ)`
  > Right-click: light it, put it out, or put food on it, depending on what is in the hand.
  >
  > <p>Lighting and putting out are handled here rather than by the items themselves because in
  > 1.12.2 flint and steel would set fire to the block in front, and a bucket would pour water
  > beside it. A lit campfire hands flint and steel back to the item, which lights the space next
  > to it as 1.14's does.
- **L234-L234** [Javadoc] → `static void setLit(World world, BlockPos pos, IBlockState state, boolean lit)`
  > Lights or puts out, without the extinguishing effects.
- **L239-L243** [Javadoc] → `public static void extinguish(World world, BlockPos pos, IBlockState state, boolean burst)`
  > Puts a lit campfire out: the hiss, the smoke burst, and the food kept for when it is relit.
  >
  > @param burst 1.14's waterlogging puff - twenty smoke plumes at once. The shovel has none.
- **L259-L262** [Javadoc] → `public void onWaterChanged(World world, BlockPos pos, IBlockState state, boolean hasWater)`
  > 1.16.5's {@code placeLiquid}: water coming into a lit campfire puts it out, with the hiss and the smoke burst,
  > keeping what is cooking.
- **L281-L281** [Javadoc] → `public static void ignite(World world, BlockPos pos, IBlockState state)`
  > Lights an unlit campfire from outside: a burning arrow. Never a waterlogged one.
- **L323-L323** [Javadoc] → `public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune)`
  > One soul soil (stream L's own, by name); Silk Touch drops the campfire itself, through {@link #canSilkHarvest}.
- **L349-L349** [Javadoc] → `public void breakBlock(World world, BlockPos pos, IBlockState state)`
  > Whatever was cooking falls out when the campfire goes.
- **L414-L417** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > 1.16's {@code animateTick} for the soul campfire: a crackle one tick in ten, and no lava sparks (1.16's
  > {@code spawnParticles} is false for it). The smoke itself comes from the tile entity's tick.

### `PacketSoulCampfireDowse`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/PacketSoulCampfireDowse.java`

- **L26-L26** [Javadoc] → `static void send(World world, BlockPos pos, boolean signal)`
  > Sends the burst to everyone within 64 blocks of the campfire.
- **L56-L56** [Javadoc] → `public static class Handler implements IMessageHandler<PacketSoulCampfireDowse, IMessage>`
  > Client-side receiver; the client classes are named only inside the method body.

### `SoulCampfireContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/SoulCampfireContent.java`

- **L24-L24** [Javadoc] → `public static final SoundEvent crackle`
  > 1.14's crackle, under this mod's id (the sound file comes from this mod's generator).
- **L30-L30** [Javadoc] → `public static boolean enabled()`
  > @return true if this mod adds the soul campfire in this game - fixed for the whole session

### `SoulCampfireRecipes`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/SoulCampfireRecipes.java`

- **L19-L19** [Javadoc] → `private static final class Extra`
  > One parsed {@code extraFoods} entry.
- **L37-L37** [Javadoc] → `private static final class Key`
  > Item and metadata, -1 for "any".
- **L60-L62** [Javadoc] → `public static ItemStack result(ItemStack input)`
  > @return what one of this cooks into, as a new stack, or empty if a campfire will not take it
- **L73-L73** [Javadoc] → `public static java.util.List<String> probe(String[] args)`
  > {@code /backporttweaks campfire <item>}: what one item cooks into.
- **L121-L121** [Javadoc] → `private static ItemStack fromOwner(ItemStack input)`
  > @return the owner's campfire result, or null when Village &amp; Pillage is absent or unreachable
- **L145-L145** [Javadoc] → `public static boolean cooks(ItemStack input)`
  > @return true if a campfire takes this
- **L150-L150** [Javadoc] → `private static ItemStack sized(ItemStack out)`
  > One input always makes the recipe's own count, as a furnace does; copied so nobody shares it.
- **L199-L199** [Javadoc] → `private static Key parse(String text)`
  > {@code modid:item} or {@code modid:item:meta}.

### `TileEntitySoulCampfire`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/TileEntitySoulCampfire.java`

- **L19-L19** [Javadoc] → `public static final int SLOTS`
  > 1.14 has four spots, one per side of the fire.
- **L30-L30** [Javadoc] → `public int cookingTime(int slot)`
  > @return the cooking progress in one spot, in ticks; for tests
- **L56-L56** [Javadoc] → `private void cook()`
  > 1.14's {@code cook}: one tick for every occupied spot, and anything done pops off.
- **L81-L86** [Javadoc] → `public boolean placeFood(ItemStack stack, int cookTime)`
  > 1.14's {@code placeFood}: one of the stack into the first empty spot.
  >
  > @param stack the player's stack, shrunk by one on success (pass a copy for creative)
  > @return false if all four spots are full
- **L100-L103** [Javadoc] → `public void dowse()`
  > Put out: 1.16.5's {@code CampfireTileEntity.dowse} throws the food off ({@code dropContents}), and the client is
  > told. With Caves &amp; Cliffs Backport installed the food stays, as from 1.17 (see the class notes).
- **L118-L118** [Javadoc] → `public static boolean dropsFood()`
  > 1.16 (20w22a to 1.16.5) throws the food off; 1.17 (20w46a, Caves &amp; Cliffs Backport's) keeps it.
- **L133-L133** [Javadoc] → `public static EnumFacing slotDirection(EnumFacing facing, int slot)`
  > @return which way spot {@code slot} faces: 1.14 counts round from the block's own facing
- **L138-L141** [Javadoc] → `public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState)`
  > The block's state changing (lit, out, hay underneath) must not throw away the tile entity and
  > the food on it; only a different block may.

### `ParticleSoulCampfireSmoke`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/client/ParticleSoulCampfireSmoke.java`

- **L26-L26** [Javadoc] → `public int getFXLayer()`
  > Layer 1: drawn from the block atlas, where {@link SoulCampfireClient} stitched the frames.

### `SoulCampfireParticles`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/campfire/client/SoulCampfireParticles.java`

- **L24-L24** [Javadoc] → `private static final double SPOT`
  > How far each cooking spot sits from the center along its side, in blocks (1.14's 0.3125).
- **L30-L30** [Javadoc] → `public static void tick(World world, BlockPos pos, IBlockState state, NonNullList<ItemStack> items)`
  > Called every client tick from a lit campfire's tile entity.
- **L56-L56** [Javadoc] → `public static void dowse(PacketSoulCampfireDowse message)`
  > The twenty-plume burst of a campfire doused with water.
- **L67-L70** [Javadoc] → `static void smoke(World world, BlockPos pos, boolean signal, boolean wisps)`
  > 1.14's {@code CampfireBlock.makeParticles}: one plume, and with {@code wisps} a low puff of
  > ordinary smoke as well.

### `SoulClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/soul/client/SoulClient.java`

- **L34-L34** [Javadoc] → `public static void soulFlame(World world, double x, double y, double z, double vx, double vy, double vz)`
  > A soul fire flame, as vanilla's torch flame moves.
- **L41-L41** [Javadoc] → `public static void soul(World world, double x, double y, double z, double vx, double vy, double vz)`
  > A soul rising from soul blocks under Soul Speed boots or from soul fire.
- **L49-L52** [Javadoc] → `private boolean atlas`
  > False while vanilla's flame constructor runs: it sets a texture index, which 1.12 only allows on
  > layer 0, so reporting the atlas layer (1) that early threw "Invalid call to Particle.setMiscTex".
- **L67-L67** [Javadoc] → `private static final class Soul extends ParticleFlame`
  > 1.16's {@code SoulParticle}: rises slowly, its eleven frames played over its life.
- **L69-L72** [Javadoc] → `private boolean atlas`
  > False while vanilla's flame constructor runs: it sets a texture index, which 1.12 only allows on
  > layer 0, so reporting the atlas layer (1) that early threw "Invalid call to Particle.setMiscTex".

### `BasaltGenerator`

`src/main/java/com/canoestudio/retrofuturenetherupdate/stone/BasaltGenerator.java`

- **L31-L31** [Javadoc] → `private static final EnumFacing[] SIDES`
  > The sides blue ice may be on: the opposites of 1.16's flow directions (up and the four horizontals).
- **L81-L81** [Javadoc] → `static boolean converts(World world, BlockPos pos)`
  > @return true if the block at pos is lava that 1.16 would turn to basalt
- **L104-L104** [Javadoc] → `private static void fizz(World world, BlockPos pos)`
  > Vanilla's lava fizz: the sound and eight large smoke particles.

### `BlockGildedBlackstone`

`src/main/java/com/canoestudio/retrofuturenetherupdate/stone/BlockGildedBlackstone.java`

- **L20-L20** [Javadoc] → `static final float[] NUGGET_CHANCE`
  > Fortune 0, I, II, III.

### `StoneContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/stone/StoneContent.java`

- **L43-L43** [Javadoc] → `private static final List<Block> WITH_ITEMS`
  > Blocks that get an item, in creative-tab order.
- **L99-L99** [Javadoc] → `private static void set(IForgeRegistry<Block> r, String prefix, Block base, String slab, float slabHardness)`
  > Stairs, slab and wall of a block: {@code <prefix>_stairs}, the slab, {@code <prefix>_wall}.

### `EntityStrider`

`src/main/java/com/canoestudio/retrofuturenetherupdate/strider/EntityStrider.java`

- **L56-L56** [Javadoc] → `private static final GameVersion DEEP_FREEZE`
  > 26.4 ({@code ItemBasedSteering}): a boost lasts 140-700 ticks, 140-980 before.
- **L70-L70** [Javadoc] → `private BlockPos rideStart`
  > Where a ride on overworld lava began, for "Feels Like Home".
- **L122-L122** [Javadoc] → `public boolean standingOnLava()`
  > @return true with its feet in the top of a lava surface block: it stands there
- **L129-L129** [Javadoc] → `public boolean isInLava()`
  > Not "in lava" for movement while standing on it: 1.16 treats the surface as ground.
- **L135-L135** [Javadoc] → `boolean isWarm()`
  > 1.16's {@code STRIDER_WARM_BLOCKS} (lava) where it stands or under it, or lava around it.
- **L162-L162** [Javadoc] → `void floatOnLava()`
  > 1.16's {@code floatStrider}, with the surface 1.12.2 cannot give it as ground.
- **L211-L211** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.16's {@code checkStriderSpawnRules}: up through the lava, there must be air.
- **L221-L221** [Javadoc] → `public boolean isNotColliding()`
  > Spawned in lava: only blocks get in the way, not the lava (vanilla's check refuses any liquid).
- **L232-L232** [Javadoc] → `public boolean isCold()`
  > @return true away from lava (1.16's "suffocating"); a rider shares its mount's
- **L318-L318** [Javadoc] → `public boolean boost()`
  > As a carrot on a stick boosts a pig. @return true if it started a boost
- **L330-L333** [Javadoc] → `public static int boostTicks(Random random)`
  > @return a boost's length: 140-980 ticks ({@code ItemBasedSteering} up to 26.3), 140-700 when the newest installed
  >         backport is 26.4 or later
- **L338-L338** [Javadoc] → `public static boolean deepFreeze()`
  > @return true when 26.4's 140-700 tick boost applies
- **L343-L343** [Javadoc] → `public static void overrideDeepFreeze(@Nullable Boolean on)`
  > Test only: forces 26.4's boost on or off; null goes back to the installed versions.
- **L358-L358** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > EntityPig's riding travel, with the strider's speeds: ridden at 0.55 of its speed (0.23 when cold).
- **L401-L401** [Javadoc] → `private void trackOverworldRide(Entity rider)`
  > "Feels Like Home": a ride of 50 blocks on lava in the overworld.
- **L506-L506** [Javadoc] → `static final class MoveToLava extends EntityAIMoveToBlock`
  > 1.16's {@code MoveToLavaGoal}: out of lava, walk to lava within 8 blocks (2 up or down) with air above.
- **L531-L531** [Javadoc] → `static final class ColdSpeed`
  > The cold slowdown as a speed modifier (1.16 multiplies its speed by 0.66 while cold).

### `StriderContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/strider/StriderContent.java`

- **L49-L49** [Javadoc] → `static Set<Item> temptItems()`
  > Warped fungus (stream F's, by name) and the warped fungus on a stick tempt striders.
- **L79-L79** [Javadoc] → `public static void postInit()`
  > Called from post-init: striders on the nether's lava.

### `StriderClient`

`src/main/java/com/canoestudio/retrofuturenetherupdate/strider/client/StriderClient.java`

- **L61-L61** [Javadoc] → `static final class Saddle implements LayerRenderer<EntityStrider>`
  > 1.16's {@code SaddleLayer}: the same model drawn again over it with the saddle texture.

### `BastionPiece`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/BastionPiece.java`

- **L37-L37** [Javadoc] → `public BastionPiece()`
  > For loading.
- **L45-L45** [Javadoc] → `String piglinTemplate()`
  > @return the piglin mob template's name ({@code sword_piglin}), or null for any other piece
- **L84-L84** [Javadoc] → `static void spawnPiglin(World world, BlockPos at, float yaw, String template)`
  > Stream P's bastion mob, by name: {@code BastionMobs.spawn(world, pos, yaw, template)}.
- **L97-L97** [Javadoc] → `public static boolean piglinsAvailable()`
  > @return true when stream P's bastion mobs can be asked for (its class is in this build)
- **L126-L126** [Javadoc] → `private static synchronized List<Mob> mobs(ResourceLocation id)`
  > The entities of a mob template, read once from the file.

### `BastionStructure`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/BastionStructure.java`

- **L17-L17** [Javadoc] → `public static final int START_Y`
  > {@code BastionFeature}'s start height and depth.
- **L36-L36** [Javadoc] → `public Start()`
  > For loading.
- **L47-L47** [Javadoc] → `public static java.util.List<com.canoestudio.retrofuturecore.structure.JigsawPiece> layout(World world, long seed, int chunkX, int chunkZ)`
  > The pieces 1.16.5 lays out for a bastion starting in this chunk of a world with this seed. Loads nothing.

### `NetherFossils`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/NetherFossils.java`

- **L24-L24** [Javadoc] → `static final int SEA_LEVEL`
  > The nether's sea level and {@code getGenDepth}.
- **L43-L43** [Javadoc] → `public Start()`
  > For loading.
- **L57-L57** [Javadoc] → `public static final class Layout`
  > What 1.16.5's start decides.
- **L62-L62** [Javadoc] → `public int x`
  > The column and the height the search starts from, as the random decides them alone.
- **L68-L68** [Javadoc] → `public static Layout layout(long seed, int chunkX, int chunkZ, @Nullable NetherHeights base)`
  > {@code NetherFossilStructure.Start.generatePieces}, line for line; null when the column has no floor above the lava sea.
- **L98-L101** [Javadoc] → `public static Layout layoutAtFloor(long seed, int chunkX, int chunkZ, int floorY)`
  > The same start with the floor search's answer given: the draws after it (rotation, template) do not depend on
  > the terrain, so this compares them with another game's fossil at its own height.
- **L118-L118** [Javadoc] → `public static class Piece extends TemplatePiece`
  > A fossil: one template, turned about its corner, air left out ({@code STRUCTURE_AND_AIR}).
- **L120-L120** [Javadoc] → `public Piece()`
  > For loading.

### `PortalExtras`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/PortalExtras.java`

- **L30-L30** [Javadoc] → `static final int STEP`
  > {@code GenerationStage.Decoration.SURFACE_STRUCTURES} and ruined portals' place in it (outposts, mansions, jungle temples, desert temples, igloos first).
- **L35-L35** [Javadoc] → `private static final EnumFacing[] HORIZONTAL`
  > {@code Direction.Plane.HORIZONTAL}'s order.
- **L59-L59** [Javadoc] → `static long decorationSeed(long worldSeed, int blockX, int blockZ)`
  > 1.16's {@code WorldgenRandom.setDecorationSeed}.
- **L67-L67** [Javadoc] → `static long featureSeed(long decorationSeed, int index, int step)`
  > 1.16's {@code WorldgenRandom.setFeatureSeed}.
- **L134-L134** [Javadoc] → `private TemplateBlock rules(BlockPos pos, TemplateBlock block)`
  > The piece's rule processor, the way 1.16's draws: one random per position, first matching rule wins.
- **L157-L157** [Javadoc] → `static long positionSeed(BlockPos pos)`
  > {@code MathHelper.getSeed}: the processors' per-position random.
- **L290-L290** [Javadoc] → `private int height(int x, int z)`
  > {@code getHeight(WORLD_SURFACE_WG, x, z)}, or {@code OCEAN_FLOOR_WG} for an ocean floor portal.
- **L308-L308** [Javadoc] → `private static final class Cell`
  > A block as the extras test it: its 1.16 name, and the 1.12.2 state where one is known.
- **L351-L351** [Javadoc] → `boolean fullFace(EnumFacing direction)`
  > {@code Block.isFaceFull(state.getCollisionShape(...), direction)}.
- **L365-L365** [Javadoc] → `private static final IBlockAccess EMPTY`
  > A world of air, for asking a lone block about its faces.

### `RuinedPortalPiece`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/RuinedPortalPiece.java`

- **L35-L35** [Javadoc] → `private transient PortalExtras extras`
  > The netherrack, magma, vines and leaves around this portal, worked out on first placement.
- **L39-L39** [Javadoc] → `public RuinedPortalPiece()`
  > For loading.
- **L56-L56** [Javadoc] → `public StructureBoundingBox templateBox()`
  > The template's own box: 1.16's piece box, which the extras are measured from.
- **L61-L65** [Javadoc] → `static StructureBoundingBox withExtras(StructureBoundingBox t)`
  > The box this piece is built in: the template's, widened to where the extras can reach (netherrack spread 14
  > blocks out from the middle, drip columns 12 below the floor, leaves one above), so every chunk they touch builds
  > its share. 1.12.2 only asks a piece for the chunks its box covers.
- **L90-L90** [Javadoc] → `protected TemplatePlacement placement()`
  > The template's settings and processors, 1.16's {@code loadTemplate}.
- **L101-L101** [Javadoc] → `private com.canoestudio.retrofuturecore.structure.TemplateProcessor rules()`
  > The rule processor: 1.16's three {@code ProcessorRule}s, read by Core as a 1.16 processor list.
- **L123-L123** [Javadoc] → `private static JsonObject rule(String block, float chance, String output)`
  > @param chance below 0 for a plain {@code block_match}
- **L154-L154** [Javadoc] → `public void placeTemplate(World world, StructureBoundingBox chunk)`
  > The template alone, in one chunk (for the self-test's block for block comparison).
- **L159-L159** [Javadoc] → `public Map<BlockPos, String> extras(World world)`
  > @return the netherrack, magma, vines and leaves this portal adds around itself, by position

### `RuinedPortals`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/RuinedPortals.java`

- **L35-L35** [Javadoc] → `public static final ScatteredPlacement NETHER_PLACEMENT`
  > 1.16.5's {@code DimensionSettings.nether}: ruined portals 25 apart, 10 at least, in the nether.
- **L44-L44** [Javadoc] → `public enum Type`
  > 1.16's {@code RuinedPortalStructure.Location}: which configured ruined portal a biome lists.
- **L53-L53** [Javadoc] → `public enum Placement`
  > 1.16's {@code RuinedPortalPiece.Location}.
- **L61-L61** [Javadoc] → `boolean oceanFloor()`
  > {@code RuinedPortalPiece.getHeightMapType}: true for {@code OCEAN_FLOOR_WG}, false for {@code WORLD_SURFACE_WG}.
- **L67-L67** [Javadoc] → `private static final Map<Integer, Type> BY_ID`
  > Each 1.16.5 biome's ruined portal, by numeric id (1.12.2's biomes keep vanilla's ids), from the oracle.
- **L102-L106** [Javadoc] → `Type type(World world, int chunkX, int chunkZ)`
  > @return the ruined portal the biome at the chunk's middle quart lists, or null for none (the end, the void). In
  > a world whose generator decides where ruined portals start (Caves &amp; Cliffs Backport's 1.18 terrain, through
  > Backport Core's {@code StartRules}), the one it names, or null where it starts none.
- **L119-L119** [Javadoc] → `static Type ruled(@Nullable String id)`
  > The type of today's id {@code ruined_portal} or {@code ruined_portal_<type>}, or null for none.
- **L135-L135** [Javadoc] → `static Biome quartBiome(World world, int chunkX, int chunkZ)`
  > The noise biome at the chunk's middle quart: 1.12.2's biomes at 1:4, as 1.16's {@code getNoiseBiome} reads.
- **L141-L141** [Javadoc] → `public static Type typeOf(Biome biome)`
  > @return a biome's ruined portal: 1.16.5's for vanilla's biomes; for other mods' biomes, by their dictionary types
- **L175-L178** [Javadoc] → `public String variantAt(World world, int chunkX, int chunkZ)`
  > Seed maps tell ruined portals apart by their type (the biome's configured ruined portal): Backport Core's
  > seed-parity dump names starts {@code ruined_portal_<type>} with it.
- **L193-L193** [Javadoc] → `public Start()`
  > For loading.
- **L205-L205** [Javadoc] → `public static final class Layout`
  > What 1.16.5's start decides, before it becomes a piece: for the piece and the self-test.
- **L220-L220** [Javadoc] → `public int firstY`
  > {@code findSuitableY}'s height before the corner test (what the random decides alone).
- **L236-L236** [Javadoc] → `public static Layout given(Type type, Placement placement, String template, Rotation rotation, Mirror mirror, BlockPos position, boolean airPocket, boolean cold, float mossiness, boolean o`
  > A layout given whole, as another game decided it: for comparing with vanilla's own pieces.
- **L256-L261** [Javadoc] → `public static Layout layout(World world, long seed, int chunkX, int chunkZ, Type type, @Nullable NetherHeights base)`
  > {@code RuinedPortalStructure.Start.generatePieces}, line for line.
  >
  > @param base 1.16's base columns ({@link NetherHeights#baseForWorld}); null or unknown columns fall back to the
  >             sea level
- **L337-L337** [Javadoc] → `private static int baseHeight(World world, @Nullable NetherHeights base, int x, int z, boolean oceanFloor)`
  > {@code ChunkGenerator.getBaseHeight}: one above the top block that is not air, or above the top solid one.
- **L343-L346** [Javadoc] → `private static int findSuitableY(Random random, @Nullable NetherHeights base, Layout l, int k, int ySpan, StructureBoundingBox box, int lowest)`
  > {@code RuinedPortalFeature.findSuitableY}. {@code lowest} is the world's bottom + 15 (1.18's
  > {@code getMinBuildHeight() + 15}; y 15 in a 1.16 world, y -49 in a 1.18 terrain world).
- **L389-L392** [Javadoc] → `private static boolean opaqueAt(@Nullable NetherHeights base, int x, int y, int z, boolean oceanFloor)`
  > The heightmap's test on the base column: {@code WORLD_SURFACE_WG} counts anything but air, {@code OCEAN_FLOOR_WG}
  > only what blocks motion. A column that cannot be known counts, so the portal stays where the random put it.

### `StructureContent`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/StructureContent.java`

- **L40-L40** [Javadoc] → `public static void preInit()`
  > Called from pre-init: before any world exists.
- **L57-L57** [Javadoc] → `public static void init()`
  > Called from init: entities are registered by now.
- **L83-L83** [Javadoc] → `static final String[] RUINED_PORTAL_IDS`
  > Today's ruined portal ids, standard first.
- **L88-L91** [Javadoc] → `static void registerLocate()`
  > Backport Core's {@code /locate structure}, under today's ids: bastions and nether fossils, and the seven ruined
  > portals by the type each start is built as (tag {@code #minecraft:ruined_portal}). Fortresses are Core's.
- **L100-L100** [Javadoc] → `static String ruinedPortalId(String type)`
  > @return today's id of a ruined portal type ({@link RuinedPortals.Type#id}); a start with no type is built standard
- **L105-L113** [Javadoc] → `static boolean allows(World world, int chunkX, int chunkZ, NetherStructureSlots.Slot slot)`
  > The biome check of 1.16.5's {@code ChunkGenerator.createStructures} for the shared slots: the noise biome at the
  > candidate chunk's middle quart, {@code ((x << 2) + 2, 0, (z << 2) + 2)}, must list the structure. Every nether
  > biome lists fortresses; all but the basalt deltas list bastions.
  >
  > <p>With stream V's biome source that is its 1.16 noise biome itself (the column biomes 1.12.2 stores are the
  > fuzzed ones, a block finer, so they would disagree near biome edges). Any other nether keeps Core's reading of
  > the block biome.
- **L126-L129** [Javadoc] → `static NetherBiomes.Kind noiseKind(World world, int chunkX, int chunkZ)`
  > @return stream V's 1.16 noise biome at a chunk's middle quart, or null when V's biome source is not this world's
  > or the biome there is another mod's

### `StructureEvents`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/StructureEvents.java`

- **L20-L20** [Javadoc] → `static final List<String> FIRED`
  > The last different events fired, newest last, for the self-test.
- **L23-L23** [Javadoc] → `public StructureEvents()`
  > Registered by {@link #init}; public for the self-test's own tick.
- **L27-L27** [Javadoc] → `public static List<String> firedForTest()`
  > @return the last events fired ("player event"), for the self-test
- **L52-L52** [Javadoc] → `public static boolean inBastion(net.minecraft.world.World world, BlockPos pos)`
  > @return true if the position is inside one of the pieces of a bastion laid out in this world

### `StructureLoot`

`src/main/java/com/canoestudio/retrofuturenetherupdate/structure/StructureLoot.java`

- **L57-L57** [Javadoc] → `public static final class ItemExists implements LootCondition`
  > Condition: one of these items is registered.
- **L87-L87** [Javadoc] → `public static final class AdvancementEvent implements LootCondition`
  > Pool condition, always false: fires an advancement event for the player the loot is rolled for.

### `Placement116`

`src/main/java/com/canoestudio/retrofuturenetherupdate/worldgen/Placement116.java`

- **L12-L12** [Javadoc] → `public static void register()`
  > Pre-init.


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

