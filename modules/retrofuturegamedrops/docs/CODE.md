# RetroFuture+ Game Drops 代码注释

- 模块：`retrofuturegamedrops`
- modid：`retrofuturegamedrops`
- 版本：`1.3.0`
- CoreMod 插件：`com.canoestudio.retrofuturegamedrops.asm.RetroFutureGameDropsPlugin`
- Java 文件：182，有类级注释：158，注释字符：97878
- 加载依赖：`required-after:retrofuturecore@[1.7.0,)`
- 资源：assets 文件 2261，data 文件 0，内置包目录 retrofuturegamedrops_packs

## 模块主类

`src/main/java/com/canoestudio/retrofuturegamedrops/RetroFutureGameDrops.java`

> Game Drops Backport: Minecraft's 26.x game drops (26.1 Tiny Takeover, 26.2, 26.3 and later 26.x) for 1.12.2.
>
> <h2>Layout</h2>
> One package per stream of content (see {@code docs/PLAN.md}): each registers its own blocks, items,
> entities and sounds from its own {@code @Mod.EventBusSubscriber} class, behind its own config
> category's {@code enabled} switch. This class only calls each stream's lifecycle hooks, one line per stream.
>
> <h2>Behavior source</h2>
> Current Java Edition as minecraft.wiki describes it; each 26.x release's client jar for assets and names.

## 内容流

| 类 | 路径 | 首行注释 |
| --- | --- | --- |
| `BabiesContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/babies/BabiesContent.java` | Stream 1 (26.1, Tiny Takeover): the golden dandelion and its potted form, name tag recipes and trades, and the |
| `CampsContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampsContent.java` | Stream 7: 26.3's abandoned camps and explorer maps. |
| `FrostbiteContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/FrostbiteContent.java` | 26.4 stream 2: the frostbite, ice balls, the Freezing effect and its potions. |
| `IceBlocksContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/IceBlocksContent.java` | 26.4 streams 3 and 4: the ice and snow building blocks, the calcite set and chiseled soulshale. |
| `IceCavesContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCavesContent.java` | 26.4 stream 1: the ice caves and their blocks. |
| `JukeboxContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/jukebox/JukeboxContent.java` | 26.4 stream 6: jukebox playlists ({@link Playlists}) and the music disc Flurry ("Hyper Potions - Flurry", 154 s, |
| `BoatContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/poplar/boat/BoatContent.java` | The poplar boat and, with Wild Update (the owner of chest boats, Rule 2), the poplar chest boat. |
| `Content` | `src/main/java/com/canoestudio/retrofuturegamedrops/poplar/Content.java` | The one way every stream names and registers its blocks and items. |
| `PoplarContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/poplar/PoplarContent.java` | Stream 5: poplar and the dappled forest (26.3). |
| `SulfurContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/SulfurContent.java` | Stream 2: 26.2's sulfur and cinnabar blocks, potent sulfur, sulfur spikes and the music disc Bounce. |
| `SulfurCavesContent` | `src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurCavesContent.java` | Stream 4's registrations: the biome, the music event, a tuff copy where no family mod has tuff (Rule 1: Caves &amp; |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofuturegamedrops` | 3 |
| `com.canoestudio.retrofuturegamedrops.asm` | 4 |
| `com.canoestudio.retrofuturegamedrops.babies` | 7 |
| `com.canoestudio.retrofuturegamedrops.babies.client` | 3 |
| `com.canoestudio.retrofuturegamedrops.babies.client.model` | 15 |
| `com.canoestudio.retrofuturegamedrops.babies.client.render` | 6 |
| `com.canoestudio.retrofuturegamedrops.camps` | 14 |
| `com.canoestudio.retrofuturegamedrops.changes` | 16 |
| `com.canoestudio.retrofuturegamedrops.changes.client` | 2 |
| `com.canoestudio.retrofuturegamedrops.frostbite` | 7 |
| `com.canoestudio.retrofuturegamedrops.frostbite.client` | 3 |
| `com.canoestudio.retrofuturegamedrops.iceblocks` | 6 |
| `com.canoestudio.retrofuturegamedrops.iceblocks.client` | 1 |
| `com.canoestudio.retrofuturegamedrops.icecaves` | 11 |
| `com.canoestudio.retrofuturegamedrops.icecaves.client` | 2 |
| `com.canoestudio.retrofuturegamedrops.jukebox` | 2 |
| `com.canoestudio.retrofuturegamedrops.jukebox.client` | 1 |
| `com.canoestudio.retrofuturegamedrops.lookfeel` | 2 |
| `com.canoestudio.retrofuturegamedrops.lookfeel.client` | 3 |
| `com.canoestudio.retrofuturegamedrops.music.client` | 1 |
| `com.canoestudio.retrofuturegamedrops.network` | 1 |
| `com.canoestudio.retrofuturegamedrops.poplar` | 15 |
| `com.canoestudio.retrofuturegamedrops.poplar.boat` | 1 |
| `com.canoestudio.retrofuturegamedrops.poplar.client` | 1 |
| `com.canoestudio.retrofuturegamedrops.poplar.wood` | 2 |
| `com.canoestudio.retrofuturegamedrops.softblocks` | 10 |
| `com.canoestudio.retrofuturegamedrops.softblocks.client` | 2 |
| `com.canoestudio.retrofuturegamedrops.sulfur` | 14 |
| `com.canoestudio.retrofuturegamedrops.sulfur.client` | 3 |
| `com.canoestudio.retrofuturegamedrops.sulfurcaves` | 13 |
| `com.canoestudio.retrofuturegamedrops.sulfurcaves.client` | 1 |
| `com.canoestudio.retrofuturegamedrops.sulfurcube` | 6 |
| `com.canoestudio.retrofuturegamedrops.sulfurcube.client` | 4 |

## com.canoestudio.retrofuturegamedrops

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturegamedrops/ModConfig.java`

> Configuration: one category per stream (docs/PLAN.md), each with an {@code enabled} switch.
>
> <h2>Rules for streams</h2>
> <ul>
>   <li>A stream edits only inside its own category class, between its markers.</li>
>   <li>Category classes extend {@code Object} directly. Forge 1.12 crashes at startup ("Unknown type")
>       on a category class that extends another one.</li>
>   <li>{@code enabled} is read once, during registration, and needs a restart: switching a stream off
>       means its blocks and items are never registered, so a world that has them loses them.</li>
>   <li>A changed default never reaches an installed game (Forge keeps the value in the file), so a
>       default that must change gets a new key.</li>
>   <li>Every field has an explicit {@code @Config.LangKey}; its name and {@code .tooltip} lines are in
>       en_us.lang (family Rule 4; tooltips from {@code tools/lang/build_langs.py config}).</li>
>   <li>Each category's icon names the stream's own item first and a vanilla stand-in after the {@code |}, so
>       the settings screen shows something before the stream is built.</li>
> </ul>

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturegamedrops/PatchCheck.java`

> The release-jar check behind {@code tools/release/boot-server.sh}: with {@code -Dretrofuturegamedrops.loadPatched=true}
> it loads and initializes every class this mod's coremod patches, once the server has started, so the JVM verifies
> each one, and logs {@code PATCHCHECK ok <n>} or one {@code PATCHCHECK FAIL} line per class.
>
> <p>Why: Mojang's classes that Forge does not patch keep ProGuard's stack-map frames, which mark a local TOP once
> vanilla stops reading it. A patch that loads such a local is a VerifyError only in the real game, and only once the
> class loads: the dev runs recompile Minecraft with javac and never show it, and some targets (a command, an item)
> may never load during a short boot. Without the property this does nothing. The check itself is
> Backport Core's.
>
> <p>Each transformer lists its targets in a {@code TARGETS} array and adds it to {@link RetroFutureGameDropsPlugin#serverTargets}
> or {@link RetroFutureGameDropsPlugin#clientTargets}. With no patches yet, the check passes with 0 classes.

## com.canoestudio.retrofuturegamedrops.asm

### `ChangesTransformer`

`src/main/java/com/canoestudio/retrofuturegamedrops/asm/ChangesTransformer.java`

> The changes stream's patches (docs/PATCHES.md, P1-P5). Each one calls {@code changes.ChangeHooks}, which keeps 1.12.2's
> behavior while its setting is off. Inserted code loads method parameters only at a method's head (the ProGuard
> frames rule); the rest replace one instruction with a static call of the same stack shape.
>
> <ul>
>   <li><b>P1</b> {@code BlockBed.onLanded}: the bounce constant 0.66 becomes {@code ChangeHooks.bedBounce()}.</li>
>   <li><b>P2</b> {@code EntityEnderman.attackEntityFrom}: at the head, {@code if (endermanTakesProjectile(this, source))
>       return super.attackEntityFrom(source, amount);}.</li>
>   <li><b>P3</b> {@code EntityLiving.despawnEntity}: at the head, {@code if (persistentDespawn(this)) return;}.</li>
>   <li><b>P4</b> {@code EntityWitch.attackEntityWithRangedAttack}: its {@code EntityPotion.shoot} becomes
>       {@code ChangeHooks.witchShoot}.</li>
>   <li><b>P5</b> {@code EntityZombie.onLivingUpdate}, {@code AbstractSkeleton.onLivingUpdate}: the helmet's
>       {@code setItemDamage} becomes {@code ChangeHooks.sunDamage}.</li>
>   <li><b>P7</b> {@code NetHandlerPlayServer.processChatMessage}: at the head, {@code SpamCounters.chatPacket(this,
>       packet)} (never returns); the spam limit 200 becomes {@code SpamCounters.spamLimit(this)}.</li>
> </ul>

### `DeepFreezeTransformer`

`src/main/java/com/canoestudio/retrofuturegamedrops/asm/DeepFreezeTransformer.java`

> 26.4's changes to existing blocks (docs/PATCHES.md, P8-P11), each calling {@code changes.DeepFreezeHooks}, which
> keeps 1.12.2's behavior while its setting is off.
>
> <ul>
>   <li><b>P8</b> {@code BlockSnow.canPlaceBlockAt}: its {@code Blocks.PACKED_ICE} becomes
>       {@code DeepFreezeHooks.snowRefuses()} (26.4's {@code #cannot_support_snow_layer} lost packed ice).</li>
>   <li><b>P9</b> {@code BlockMushroom.canBlockStay}: at the head, {@code if (mushroomRule()) return
>       mushroomStays(world, pos);}; in {@code updateTick} the two {@code canBlockStay} calls (where it spreads to)
>       become {@code DeepFreezeHooks.mushroomSpreads}, which keeps the light rule.</li>
>   <li><b>P10</b> {@code BlockBreakable.shouldSideBeRendered} (client): at the head, {@code if (iceFaceHidden(this,
>       world, pos, side)) return false;} ({@code #face_occluding_ice_blocks}).</li>
>   <li><b>P11</b> {@code BlockFrostedIce.slightlyMelt}: at the head, {@code frostedIceCracks(world, pos, state)} (the
>       {@code block_change} game event of 26.4's {@code CrackingIceBlock}).</li>
> </ul>

### `LootOriginTransformer`

`src/main/java/com/canoestudio/retrofuturegamedrops/asm/LootOriginTransformer.java`

> Patch P6 (docs/PATCHES.md): container loot rolls at the container. 26.3's {@code RandomizableContainer.unpackLootTable}
> gives the loot context the container's position ({@code ORIGIN}); 1.12.2's {@code TileEntityLockableLoot.fillWithLoot}
> gives none. The method now starts with {@code LootOrigin.enter(this)} (only {@code this} is read, at the head) and
> calls {@code LootOrigin.exit()} before each return, so a camp table rolled inside it knows the container's block.
> Elsewhere {@code LootOrigin} is empty and the camp loot falls back to the opening player's block.

### `RetroFutureGameDropsPlugin`

`src/main/java/com/canoestudio/retrofuturegamedrops/asm/RetroFutureGameDropsPlugin.java`

> This mod's own small coremod: the bytecode patches 26.x's behavior needs where 1.12.2 has no hook. One transformer
> per patch, each documented in {@code docs/PATCHES.md}. No MixinBooter.
>
> <p>Named in the jar's manifest ({@code FMLCorePlugin}, with {@code FMLCorePluginContainsFMLMod}) and, in the dev
> environment, by {@code -Dfml.coreMods.load}. A transformer only rewrites a call or adds a call to a hook in the
> mod's own packages; the hook keeps 1.12.2's behavior while its stream is off.
>
> <p>The patches: the changes stream's P1-P5 ({@link ChangesTransformer}); the camps' P6 ({@link LootOriginTransformer}); the changes stream's P7 (spam counters); 26.4's P8-P11 ({@link DeepFreezeTransformer}).

## com.canoestudio.retrofuturegamedrops.babies

### `AgeLock`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/AgeLock.java`

> 26.1's age lock ({@code AgeableMob}): a golden dandelion used on a baby stops it growing up, and a second one
> lets it grow again; skeleton and zombie horses never grow up and no longer panic when hurt.
>
> <ul>
>   <li>Works on every {@link EntityAgeable} baby (any mod's) except villagers and skeleton and zombie horses
>       (26.3's {@code cannot_be_age_locked}), and on every mob that implements Backport Core's
>       {@link AgeLockable} (Wild Update's tadpole, always a baby). Each use resets the baby's age to the start
>       (-24000, or its {@link AgeLockable#startAge()}: a snifflet's -48000, a tadpole's 0), uses one dandelion
>       (not in creative), plays {@code item.golden_dandelion.use} or {@code .unuse}, and starts a 2-second
>       cooldown on that mob. A locked baby never despawns.</li>
>   <li>While locked the age stays at the start, and food that only grows a baby ({@link EntityAnimal}'s breeding
>       item) is refused and not used up (an {@code AgeLockable} owner refuses its own). Saved as
>       {@link AgeLockable#LOCKED} ({@code AgeLocked}) in the mob's Forge data.</li>
>   <li>For 2 seconds after a use, particles drift down from above the mob (locked) or up (unlocked).</li>
> </ul>

### `AgeLockMessage`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/AgeLockMessage.java`

> Server to client, packet id 5: a baby's age lock, sent when a golden dandelion is used on it (with its
> 2 seconds of particles) and when a player starts seeing a locked baby (without).
>
> <p>The handler names no client type: it hands plain values to {@code babies.client.BabiesClient}.

### `BabiesContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/BabiesContent.java`

> Stream 1 (26.1, Tiny Takeover): the golden dandelion and its potted form, name tag recipes and trades, and the
> sound events of the adult sound variants, the new baby sounds and the trumpet.
>
> <ul>
>   <li>Golden dandelion: a dandelion in a ring of 8 gold nuggets; yellow dye; a flower pot plant. Flammability
>       60/100, as a dandelion.</li>
>   <li>Name tag: paper and any metal nugget (iron, gold, or any mod's copper nugget, by ore name).</li>
>   <li>Wandering trader (Village &amp; Pillage reads Core's trade registry; without it nothing does): a golden
>       dandelion for 2 emeralds, 12 uses, and a name tag for 1 emerald, 5 uses, both in the ordinary pool
>       (26.3's {@code wandering_trader/common}).</li>
>   <li>Woodland mansion chests no longer hold name tags (26.1).</li>
> </ul>
> Nothing here is registered while {@code babies.enabled} is off.

### `BlockGoldenDandelion`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/BlockGoldenDandelion.java`

> 26.1's golden dandelion: a small flower like the dandelion (hardness 0, random offset, a 6-wide, 10-high
> outline, plant sounds). Used on a baby mob it is {@link AgeLock}'s item.

### `BlockPottedGoldenDandelion`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/BlockPottedGoldenDandelion.java`

> The potted golden dandelion (1.13's {@code potted_*} blocks), Tricky Trials' pot pattern.
>
> <p>1.12.2's pot refuses anything not on its own list, so right-clicking an empty vanilla pot with one
> of our plants is caught by {@link Events} first and the pot becomes this block. Right-clicking it
> empty-handed gives the plant back and leaves an empty vanilla pot (1.14's rule); breaking it drops both.

### `SoundVariants`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/SoundVariants.java`

> 26.1's sound variants and baby sounds.
>
> <h2>Adult variants</h2>
> Pigs ({@code classic}, {@code mini}, {@code big}), cows ({@code classic}, {@code moody}), chickens ({@code classic},
> {@code picky}) and cats ({@code classic}, {@code royal}) each keep one variant for life, saved as
> {@code retrofuturegamedrops:SoundVariant}. As 26.3 does it, a mob that spawns (naturally, from a spawn egg, by command)
> picks one at random, all equally likely; a bred baby, a chicken from a thrown egg and a mob from a world made before
> this mod are {@code classic}. A cat is Village &amp; Pillage's cat or 1.12.2's tamed ocelot (every ocelot gets
> a variant, heard once tamed). Mooshrooms keep the
> classic cow sounds.
>
> <h2>Baby sounds</h2>
> Babies of every variant share one set: {@code entity.baby_pig}, {@code baby_chicken}, {@code baby_cat},
> {@code baby_wolf}, and {@code baby_horse} (a horse's calls; any horse-like baby's steps and landing).
>
> <p>The swap happens in {@link PlaySoundAtEntityEvent} by the 1.12.2 event's name, at low priority so other
> mods' sound changes come first. Pigs also play their eat sound when fed (26.1's {@code entity.pig.eat}).

### `Trumpet`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/Trumpet.java`

> 26.1's trumpet: a note block on a block of copper, cut copper, chiseled copper, or cut copper stairs or slabs
> (waxed or not, any family mod's copper in Backport Core's oxidation table) plays the trumpet of that copper's
> stage: {@code trumpet}, {@code trumpet_exposed}, {@code trumpet_weathered}, {@code trumpet_oxidized}.
>
> <p>Same pitch rule, volume (3) and note particle as every instrument. 1.12.2's instruments are a fixed enum,
> so the note is cancelled and played here, on the server, which sends both the sound and the particle.

## com.canoestudio.retrofuturegamedrops.babies.client

### `BabyRenderers`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/BabyRenderers.java`

> 26.1's baby models for 1.12.2's babies, behind Core's {@code VanillaRevisions.babyModels()} (this mod hands it
> {@code babies.babyModels}): each vanilla renderer below is wrapped
> by a {@link BabyWrapper} sending babies to a 26.3 baby renderer. Shadows are 26.3's adult radii, which 1.12
> halves for children as 26.3 does.

### `GrowthParticle`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/GrowthParticle.java`

> 26.3's {@code pause_mob_growth} and {@code reset_mob_growth} ({@code SimpleVerticalParticle}): the glint sprite,
> no gravity, drifting 0.03 a tick down (paused) or up (reset), living 8 ticks, sized 0.5-1.1 of normal.

无类级注释：`BabiesClient`

## com.canoestudio.retrofuturegamedrops.babies.client.model

### `BabyEquineModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyEquineModel.java`

> 26.3's {@code BabyHorseModel} (horse, skeleton and zombie horse) and {@code BabyDonkeyModel} (donkey and mule)
> with {@code AbstractEquineModel.setupAnim}: grazing, rearing, mouth, tail swish and walk.

### `BabyFelineModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyFelineModel.java`

> 26.3's {@code BabyFelineModel}, shared by {@code BabyOcelotModel} and {@code BabyCatModel} (one layer for both).
> 1.12's cats can't lie down or relax, so those branches of {@code setupAnim} never run.

### `BabyHumanoidModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyHumanoidModel.java`

> 26.3's baby humanoids on {@code HumanoidModel.setupAnim} with {@code AnimationUtils.animateZombieArms}:
> {@code BabyZombieModel} (zombie, husk), {@code BabyZombieVillagerModel}, {@code BabyZombifiedPiglinModel}
> (with its ear flap), and the baby armor meshes, which pose themselves the same way.
> 1.12 has no swimming, elytra or two-handed poses; arms hold items with the {@code ITEM} pose.

### `RabbitModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/RabbitModel.java`

> 26.3's {@code RabbitModel}: the keyframed hop and idle head tilt both rabbit models share. 1.12's rabbit has no
> animation states, so {@code Rabbit.setupAnimationStates} runs here, once per entity tick seen; a rabbit keeps its
> states when it grows up.

无类级注释：`AdultRabbitAnimation`、`AdultRabbitModel`、`BabyChickenModel`、`BabyLlamaModel`、`BabyPolarBearModel`、`BabyQuadrupedModel`、`BabyRabbitAnimation`、`BabyRabbitModel`、`BabySheepModel`、`BabyVillagerModel`、`BabyWolfModel`

## com.canoestudio.retrofuturegamedrops.babies.client.render

### `BabyArmorLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyArmorLayer.java`

> 26.3's {@code HumanoidArmorLayer} for babies: the baby armor meshes with the {@code humanoid_baby} equipment
> textures (leather dyed, with its overlay), and 1.12's enchantment glint. Only vanilla armor: babies wearing any
> other armor are drawn by vanilla's renderer instead (see {@link #isSupported}).

### `BabyHeadLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyHeadLayer.java`

> Blocks and skulls worn on the head: 1.12's {@code LayerCustomHead} placed by 26.4's {@code CustomHeadLayer}: its
> {@code Transforms}, then the model's {@code getCustomHeadLayerScale} (26.4 Pre-Release 1: 0.75 for baby zombies and
> husks, 0.85 for baby villagers and zombie villagers, 0.9 for baby zombified piglins; 26.3 drew them adult sized, and so do older looks).

### `BabyRender`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyRender.java`

> A baby's renderer: 1.12's {@link RenderLiving} pipeline (rotations, hurt tint, layers, name tag, leash, events)
> around a 26.3 baby model, with no extra scale, as 26.3's renderers draw babies.

### `BabyWrapper`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyWrapper.java`

> Stands in for vanilla's renderer of one mob: babies go to the 26.3 baby renderer while
> Core's {@code VanillaRevisions.babyModels()} (read every frame: 26.1 installed, Core's textures switch on, and
> {@code babies.enabled && babies.babyModels}, the switch this mod hands Core), everything else to vanilla's renderer
> untouched. The other backports draw their own babies by the same answer. A mob whose adult 26.1 also redrew (the
> rabbit) has an adult renderer too, which draws adults while its {@link BabyRender#handles} says so.

### `OverlayLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/OverlayLayer.java`

> A copy of the body model drawn again with another texture, optionally tinted: 26.3's sheep wool, wolf collar,
> horse markings and villager type layers ({@code coloredCutoutModelCopyLayerRender}). Skipped when invisible.

无类级注释：`BabyHeldItemLayer`

## com.canoestudio.retrofuturegamedrops.camps

### `AbandonedCampStructure`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/AbandonedCampStructure.java`

> 26.3's abandoned camps: structure set {@code abandoned_camp} (its {@code random_spread} grid, from vanilla's file)
> of 18 jigsaw structures, one per biome. A candidate chunk picks among them as 26.3's
> {@code ChunkGenerator.createStructures} does: weighted draws from {@code setLargeFeatureSeed}'s random, each
> structure tried with a fresh start random and dropped from the draw when its stub's biome is not its own, until one
> starts or none is left. Built from the populate step by Backport Core's scattered driver.

### `CampBees`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampBees.java`

> 26.3's {@code BeehiveDecorator} on the camps' {@code _bees} trees ({@code cherry_bees_005},
> {@code fancy_oak_bees_002}, {@code birch_bees_002}, {@code super_birch_bees_0002}), with Buzzy Bees' bee nest.
>
> <p>1.12.2's tree generators do not report their blocks, so the logs and leaves the tree placed are found by
> comparing its box before and after it grows. Then, as 26.3: with the feature's probability (the name's suffix,
> {@code _005} is 0.05), the nest goes on the logs' layer {@code max(lowest leaf - 1, lowest log + 1)} (without
> leaves, 1-3 above the lowest log, never above the top one), on a random free east, south or west side of one of
> them where the nest and the block south of it are air, facing south, with 2-3 bees 0-598 ticks into their rest
> ({@code Occupant.create}: minimum 600). No bee nest block installed (Buzzy Bees): no nest, the tree unchanged.

### `CampBiomes`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampBiomes.java`

> Today's biome id at a block, as 26.3's {@code Structure.isValidBiome} and its loot's {@code location_check} see it.
>
> <ul>
>   <li>Caves &amp; Cliffs' 1.18 terrain has three-dimensional noise biomes. Its generator keeps its terrain core's
>       {@code BiomeSource} behind {@code biomes3d}, reached by reflection as Tricky Trials' trial chambers and Trails
>       &amp; Tales' trail ruins reach it; the quart's biome is the answer.</li>
>   <li>Elsewhere, 1.12.2's one biome per column, by the id Backport Core's {@code /locate biome} knows it by
>       (1.18's merges: birch forest hills is birch forest, mega taiga is old growth pine taiga, ...).</li>
> </ul>

### `CampLayout`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampLayout.java`

> 26.3's jigsaw assembly ({@code JigsawStructure.findGenerationPoint} and {@code JigsawPlacement.addPieces}) for
> abandoned camps, draw for draw: the start piece's rotation and element, the start projected to
> {@code WORLD_SURFACE_WG} at its middle, then Backport Core's {@link ModernJigsaw} (26.x's {@code Placer}) to the
> structure's {@code size}, inside a box {@code max_distance_from_center} out from the start, with 26.3's expansion
> hack and its nameless feature jigsaws (the camps' {@code minecraft:down} joints grow trees). No camp jigsaw has a
> placement or selection priority. Every camp element is rigid: the ground is asked only for the start.

### `CampLoot`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampLoot.java`

> The camps' chests, barrels and copper chests name 26.3's loot tables ({@code LootTable} in their block entity
> data). Backport Core's palette renames each to ours, {@code retrofuturegamedrops:camps/<path>}, an empty 1.12.2 table
> that this fills at load with one entry: a roll of 26.3's own file ({@code camps/loot_table/<path>.json}), every
> item looked up when the container is opened, so an item no installed mod has (a copper spear without Tricky Trials)
> takes no part in its pool.
>
> <p>What the camp tables use: item entries, {@code set_count}, {@code set_name} (the camp maps' names),
> {@code set_potion}, {@code exploration_map} with {@code filtered} (no structure: no map), and the
> {@code inverted location_check} on the biome. The origin is the container's block, as 26.3's {@code ORIGIN}
> (patch P6, {@link LootOrigin}); a roll outside a container (a minecart's, a command's) falls back to the opening
> player's block.

### `CampPiece`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampPiece.java`

> A piece of an abandoned camp: Backport Core's jigsaw piece (its element places itself: 26.3's legacy single
> element skips the template's air, a feature element grows its tree), and, as 26.3's
> {@code PoolElementStructurePiece}, it tells the terrain how it meets the ground ({@code beard_thin}).
>
> <p>A template is placed here rather than by Core's element only to leave out its entities, the soft blocks
> stream's cushions, where that stream is off: 1.12.2 would log each one it cannot make. Every camp template is a
> rigid {@code legacy_single_pool_element} with no processors, which is all this does.

### `CampsContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampsContent.java`

> Stream 7: 26.3's abandoned camps and explorer maps.
>
> <ul>
>   <li>The camps ({@link AbandonedCampStructure}): 26.3's structure set, 18 structures, pools and templates,
>       unchanged ({@code tools/camps/generate.py}), laid out by 26.3's own jigsaw rules ({@link CampLayout}), placed by
>       Backport Core's templates and scattered driver, where 26.3 places them for the same seed; trees from the
>       pools' features ({@link CampTrees}); 26.3's chest, barrel and copper chest loot ({@link CampLoot});
>       {@code /locate structure minecraft:abandoned_camp_<biome>} (Backport Core); the terrain's {@code beard_thin}
>       where a world's generator adapts to structures.</li>
>   <li>The sixteen explorer map items ({@link ExplorerMaps}), each made only where its structure exists, copied
>       with empty maps in a crafting grid ({@link ExplorerMapCloning}).</li>
> </ul>

### `CampSettings`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampSettings.java`

> 26.3's abandoned camp files as this jar holds them ({@code tools/camps/generate.py}): the structure set
> {@code abandoned_camp} (its {@code random_spread} grid and its 18 weighted structures) and each structure's start
> pool, depth, distance, heightmap projection and biome tag. Nothing here is a number written by hand.

### `CampTrees`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampTrees.java`

> The trees of the camps' {@code feature_pool_element}s ({@code abandoned_camp/trees/*}), 26.3's placed features by
> the nearest 1.12.2 tree generator:
>
> <ul>
>   <li>oak, fancy oak, birch, tall ("super") birch, spruce, pine, mega spruce and pine, jungle, mega jungle and
>       acacia: 1.12.2's own generators, which make the same shapes; Dynamic Trees' trees where it grows its own in
>       the biome. The {@code _bees} variants get 26.3's bee nest
>       decorator at post-init ({@link CampBees}) where Buzzy Bees is installed.</li>
>   <li>cherry, pale oak and the three poplars: their owners' trees, grown from the owner's sapling (found by today's
>       name through Backport Core's palette). The owning stream may register a placer of its own for these feature
>       names with {@link JigsawPools#feature}; registered later, it wins. Without the owner, no tree. The
>       {@code cherry_bees_005} tree gets its nest as the vanilla {@code _bees} trees do, whoever places it.</li>
>   <li>bamboo ({@code bamboo_no_podzol}): 26.3's {@code BambooFeature}, a stalk of 5-16, with the owner's bamboo.</li>
> </ul>
> Each placer, like the {@code _checked} filters, places nothing where the sapling could not stand.

### `ExplorerMapCloning`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/ExplorerMapCloning.java`

> 26.3's {@code map_cloning} ({@code crafting_transmute}, input {@code #clonable_maps}, material {@code map} 1 to 8,
> {@code add_material_count_to_result}) for the sixteen explorer map items: one explorer map and 1-8 empty maps,
> anywhere in the grid, make that many plus one of the same map, with all its data (the map, its name). 1.12.2's own
> {@code RecipesMapClone} keeps copying filled maps; it takes only {@code filled_map}.

### `ExplorerMaps`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/ExplorerMaps.java`

> 26.3's explorer maps: sixteen map items of their own ({@code Items}: {@code registerItem(..., MapItem::new)}), each
> its own texture and name, made by loot and trades as filled maps were.
>
> <ul>
>   <li>A map is made where its structure exists: today's {@code exploration_map} loot function asks Backport Core's
>       {@code /locate} for the destination tag's nearest structure; none (no backport has the structure, or none is
>       in range) and the map is not made, as 26.3's {@code filtered} modifier discards a map without an id. A zoom-2
>       map centered on it, with the biome preview and a {@code "+"} decoration of today's type (Backport Core's
>       {@link MapIcons} for the types 1.12.2 lacks).</li>
>   <li>26.3's {@code ExplorerMapItemFix}, live: a filled map whose {@code "+"} decoration is one of the explorer
>       types (the monument and mansion maps 1.12.2's cartographer sells, the village, swamp, jungle, trial chambers and
>       buried treasure maps of the other backports) becomes that type's map item when it reaches a player's inventory,
>       an open container or a villager's offers, and loses its old name where it was the type's old one.</li>
> </ul>

### `ItemExplorerMap`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/ItemExplorerMap.java`

> One of 26.3's explorer map items: a filled map ({@code MapItem}) under its own name and texture. 1.12.2's map
> code reads a map's data by the stack's damage ({@code map_<n>}), whichever map item holds it, and draws any
> {@link ItemMap} in hand and in item frames.

### `LootOrigin`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/LootOrigin.java`

> Patch P6's hooks: the container whose loot is being rolled ({@code TileEntityLockableLoot.fillWithLoot}), per
> thread, so the camp loot's {@code location_check} and {@code exploration_map} start at the container, as 26.3's
> {@code ORIGIN} does. Public only because patched vanilla code calls it.

无类级注释：`CampsClient`

## com.canoestudio.retrofuturegamedrops.changes

### `AdvancementCountsCommand`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/AdvancementCountsCommand.java`

> {@code /advancement grant|revoke <targets> only|from|through|until|everything ...} as 26.3 answers it (26.2 and 26.3,
> MC-123068). {@code targets} is any number of players, not one. The reply counts as 26.3's {@code AdvancementCommands}
> with its {@code CommandResponseTracker}: one advancement or several ({@code one}/{@code many}), to the one player it
> changed or to how many players it changed ({@code to.one}/{@code to.many}); "many" counts the advancements asked for.
> Nothing changed is the error, worded by the players asked for. 26.3's keys and English ("Granted the advancement %s to
> %s", "Revoked %s advancements from %s players", ...). {@code test} (1.12.2's, gone from 26.x) and everything while the
> setting is off are 1.12.2's.

### `ChangeHooks`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/ChangeHooks.java`

> What this mod's patches call ({@code docs/PATCHES.md}, P1-P5). Each hook gives 1.12.2's behavior while its setting is
> off, so a patched class with the stream switched off works as vanilla's.

### `Changes`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/Changes.java`

> The "changes" stream: 26.1 to 26.3's changes to things 1.12.2 already has, one setting each
> ({@code docs/streams/changes.md}). This class holds the ones done with events; {@link ChangeHooks} the ones the
> patches call, {@link TimeCommand} the commands; {@code /gamerule}'s messages are Backport Core's command, turned on here.

### `DeepFreezeChanges`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/DeepFreezeChanges.java`

> 26.4's changes to existing things done with events (the patched ones are {@link DeepFreezeHooks}):
> <ul>
>   <li>Ice, packed ice, frosted ice and any mod's blue ice get 26.4's own sound sets ({@code block.ice.*},
>       {@code block.packed_ice.*}, ...; 1.12.2's are glass).</li>
>   <li>Snowballs knock players back ({@code #knocks_back_players_even_with_zero_damage}): a 0-damage hit still pushes,
>       unless a shield blocks it.</li>
>   <li>A carrot on a stick boosts a pig for 140-700 ticks ({@code ItemBasedSteering}; 1.12.2's 140-980). A finished
>       boost resets the synced total to 0, and a synced 0 is no boost (26.4 Pre-Release 2), so a client that starts
>       tracking the pig later doesn't replay the last boost.</li>
>   <li>A perching ender dragon takes no thrown damage ({@code #cannot_hurt_perching_ender_dragon} gained
>       {@code thrown}); the projectile is set on fire for a second, as arrows are.</li>
> </ul>

### `DeepFreezeHooks`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/DeepFreezeHooks.java`

> What 26.4's patches P8-P11 call ({@code asm/DeepFreezeTransformer}); each answers as 1.12.2 while its setting is off.

### `EndermanRules`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/EndermanRules.java`

> 26.3's enderman rules that 1.12.2 lacks, in their own handlers (so other mods' enderman rules, Nether Update's
> among them, stack with these):
> <ul>
> <li>{@code teleportTargets}: no landing on a sign (MC-58061; 26.3's {@code #entities_can_teleport_to} holds
> hanging signs but no standing or wall sign, so the search goes on below it, which here moves the target down to the
> sign's own block, where 1.12.2's search continues), nor on a waterlogged block (MC-220319, 26.3's
> {@code canRandomlyTeleportTo}). Runs before {@link Changes#onEnderTeleport}, which then judges the moved target.</li>
> <li>{@code endermenArrows}: an enderman that dodges an arrow lets it fly on (26.3 pre-release 1), where 1.12.2 sends
> it back when every try failed and counts it stuck in the enderman when one worked.</li>
> <li>{@code endermenPlacing}: 26.3's {@code EndermanLeaveBlockGoal.canPlaceBlock}: never onto bedrock, never where an
> entity (an item frame, a mob, a dropped item) is. The goal is 1.12.2's own otherwise, and Forge's place event can
> refuse it, as it can a player's placing.</li>
> </ul>

### `HostGameModeCommand`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/HostGameModeCommand.java`

> 1.12.2's {@code /gamemode}, and 26.2's {@code GameModeCommand}: when the player whose mode changes is the host of the
> world ({@code isSingleplayerOwner}), the world's default game mode becomes it too ({@code setDefaultGameType}), so
> F3 + N (which runs {@code /gamemode}) does the same. 26.3 dropped this when World Options split the host's own game
> mode from the default, so the setting ({@code hostGameModeDefault}) is off by default.

### `PeacefulSpawning`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/PeacefulSpawning.java`

> Ocelots on Peaceful (26.2, MC-1788). 26.x's natural spawner runs the monster category on every difficulty (only the
> {@code spawn_monsters} rule stops it) and refuses each monster on Peaceful by itself ({@code isAllowedInPeaceful},
> {@code checkMonsterSpawnRules}), so the jungles' ocelots, listed with the monsters, still spawn. 1.12.2 skips the
> whole category on Peaceful ({@code spawnHostileMobs} false). Here, on Peaceful, 1.12.2's own spawner runs that
> category once more after each world tick, with the same caps, chunks, packs and rules, and Forge's spawn check refuses
> every {@link IMob} it picks but those 26.2 allows on Peaceful ({@link #ALLOWED_MONSTERS}): what is left is what 26.2
> lets through (vanilla's ocelots, Nether Update's piglins, and any other mod's non-monster the monster lists hold). The dedicated server's {@code spawn-monsters=false} and {@code doMobSpawning} still stop it,
> as they stop the category on other difficulties.

### `ServerProperties`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/ServerProperties.java`

> server.properties of a dedicated server. {@code DedicatedServer} is not in the client jar, so this class is only
> loaded behind {@code MinecraftServer.isDedicatedServer()}.

### `SmallRules`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/SmallRules.java`

> Three small 26.x fixes to things 1.12.2 already has:
> <ul>
> <li>{@code saplingBonemeal} (26.3, {@code TreeGrower.canGrow}): a sapling whose tree is only a 2x2 one (1.12.2's
> dark oak) is no bone meal target without its 2x2; the bone meal stays in hand.</li>
> <li>{@code spawnTrampling} (26.3, {@code FarmlandBlock.fallOn}): a player cannot trample farmland the server's spawn
> protection covers for them (mobs follow mob griefing, as before).</li>
> <li>{@code persistentTrapHorses} (26.1, {@code SkeletonHorse.aiStep}): a skeleton trap horse that must persist (a
> named one) never reaches 1.12.2's 18000-tick end.</li>
> </ul>

### `SpamCounters`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/SpamCounters.java`

> 26.2's separate spam counters (MC-302268): {@code chatSpamThrottler} and {@code commandSpamThrottler}, each a
> {@code TickThrottler(20, 20 * seconds)}: a message adds 20, every tick takes 1 away, and the player is kicked
> ("Kicked for spamming") when a message leaves the counter at the threshold or more. The thresholds are the
> dedicated server's {@code chat-spam-threshold-seconds} and {@code command-spam-threshold-seconds} (10 each, written to
> server.properties as 26.2 lists them; 0 never kicks); an integrated server (Open to LAN) has 0 for both, as 26.2's
> {@code IntegratedServer}. Operators and the host are never kicked. 1.12.2's single counter (chat and commands together,
> kicked over 200) stays in the class but never kicks while this is on: patch P7 hands its limit here.

### `TeamCounts`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/TeamCounts.java`

> {@code /scoreboard teams join <team> [<members>...]} and {@code /scoreboard teams leave [<members>...]} answering as
> 26.3's {@code /team join} and {@code /team leave} (26.3: "the result reflects the exact count of entities that have
> joined or left"). 26.3's {@code CommandResponseTracker}: the one member that changed by name, otherwise how many
> ("Added %s members to team %s", "Removed %s members from any team"); members already out of any team are not an
> error, as 1.12.2's "Could not remove" was. An unknown team is 26.3's "Unknown team". Members are read as 1.12.2 reads
> them (names, UUIDs, selectors; the sender when none is given).

### `TeleportTrails`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/TeleportTrails.java`

> 26.3's teleport trails ({@code teleportTrails}): 128 portal particles strewn between where an enderman, a shulker or
> a chorus fruit eater was and where it went (level events 2018, 2016 and 2017). 1.12.2's {@code attemptTeleport}
> spawns its trail on the server, where no one sees it. A teleport is caught by its event (endermen and shulkers; the
> chorus fruit by its use finishing), known to have worked when the mob stands at the target, and sent to the players
> within 64 blocks of where it began, as a level event is.

### `TimeCommand`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/TimeCommand.java`

> 26.1's {@code /time} on world clocks ({@link WorldClocks}), in place of 1.12.2's (same name). Its forms:
> <pre>
> time [of &lt;clock&gt;] set &lt;time&gt;|&lt;time marker&gt;
> time [of &lt;clock&gt;] add &lt;time&gt;
> time [of &lt;clock&gt;] pause|resume
> time [of &lt;clock&gt;] rate &lt;rate&gt;
> time [of &lt;clock&gt;] query time|&lt;timeline&gt; [repetition]
> time query gametime
> </pre>
> {@code set day}, {@code noon}, {@code night} and {@code midnight} are time markers now: the clock goes forward to the
> next one (an error if it is already there), where 1.12.2 set the time back to that tick of day 0. A time takes
> 26.x's units ({@code 1d}, {@code 20s}, {@code 5t}). Without {@code of}, the clock is the sender's dimension's
> ({@code minecraft:overworld}, {@code minecraft:the_end} in the End; the Nether has none). Messages are 26.1's.
>
> <p>1.12.2's {@code query daytime} and {@code query day}, gone from 26.1, still answer (as {@code query minecraft:day}
> and {@code query minecraft:day repetition}) so old command blocks keep working; they are not suggested. While the
> setting is off, this is 1.12.2's own command.

### `UnpublishCommand`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/UnpublishCommand.java`

> 26.2's {@code /unpublish} (permission level 4): a world opened to LAN is closed again: the LAN listener stops, the
> world is no longer announced on the network and every player but the host leaves ("Server closed"). 26.3's messages;
> a dedicated server, or a world not open to LAN, answers "No multiplayer game published".

### `WorldClocks`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/WorldClocks.java`

> 26.1's world clocks ({@code ServerClockManager}) over 1.12.2's world time.
>
> <ul>
>   <li>{@code minecraft:overworld}: its total ticks are 1.12.2's overworld world time, so everything that reads the
>       time of day (sky, sleep, mobs, other mods) follows it. Rate and pause are kept here: after each overworld tick
>       the one tick 1.12.2 added is replaced by the clock's own advance ({@code partialTick + rate}).</li>
>   <li>{@code minecraft:the_end}: 26.1's second clock, which nothing in 1.12.2 reads; counted here.</li>
> </ul>
> Both advance only while {@code doDaylightCycle} is true (26.x's {@code advance_time}). While a clock is paused or
> not at rate 1, players get the time every tick with the client's own advance off, so the sky matches.

## com.canoestudio.retrofuturegamedrops.changes.client

### `IceAmbience`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/client/IceAmbience.java`

> 26.4's {@code AmbientIceBlockSoundsPlayer}: ice "resonates" ({@code block.ice.ambient}, ambient, at the block's
> corner) with chance 1/10000 an animate tick, when water is under it, air above, and ice in all four directions out to
> 8 blocks: the middle of a frozen lake. 1.12.2's ice has no animate tick, so the animate ticks are drawn here as
> {@code WorldClient.doVoidFogParticles} draws them: 667 random blocks within 16 and 667 within 32 of the player, each
> client tick.

### `TeleportTrailsClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/client/TeleportTrailsClient.java`

> The client's side of {@link TeleportTrails}: 26.3's {@code LevelEventHandler} cases 2018 (an enderman's box,
> 0.6 by 2.9) and 2016/2017 ({@code singleBlockTeleportationParticles}), 128 portal particles at random points
> between the two positions.

## com.canoestudio.retrofuturegamedrops.frostbite

### `EntityAIFrostbiteAttack`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/EntityAIFrostbiteAttack.java`

> The frostbite's two attack goals, as 26.4's {@code RangedZombie}: the ranged goal (priority 1) runs while
> {@link #shouldDoRangedAttack} holds, the melee goal ({@link Melee}, priority 2) otherwise.
>
> <h2>Ranged ({@code RangedZombieRangedAttackGoal}, a {@code RangedAttackGoal})</h2>
> Speed 1.0, radius 16, keeps walking toward the target ({@code stopWhenInRange} false). The first throw waits
> {@code floor(lerp(dist/16, min, max))} ticks, each later one {@code floor(dist/16 x (max - min) + min)}; a throw
> needs line of sight.
>
> <h2>When ranged ({@code shouldDoRangedAttack})</h2>
> An ice ball in the main hand and a living target within 16 blocks; then ranged from 5 blocks out (3 once it is
> ranged already), and closer only when the target is out of melee reach and the path toward it stops short of it.

### `EntityFrostbite`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/EntityFrostbite.java`

> 26.4's frostbite ({@code Frostbite extends RangedZombie extends Zombie}), on 1.12.2's zombie.
>
> <h2>Numbers (26.4 Pre-Release 1)</h2>
> <ul>
>   <li>24 health, speed 0.21 (a baby's +50%), the zombie's 35 follow range, 3 attack damage and 2 armor; the
>       zombie's size, baby chance, reinforcements (frostbites) and burning in daylight.</li>
>   <li>25% spawn holding an ice ball (no sword or shovel). With one, it throws ice balls at a target within 16
>       blocks ({@link EntityAIFrostbiteAttack}: ranged from 5 blocks out until 3); without one, melee only. A melee
>       hit gives 3 s of Freezing.</li>
>   <li>Immune to Freezing (undead; Backport Core's freeze ticks). In water 600 ticks with its eyes under, then 300
>       more, it becomes a zombie (keeping its equipment), not a drowned.</li>
>   <li>Drops 0-2 rotten flesh and 0-3 ice balls, each +0-1 per Looting level.</li>
>   <li>Spawns as cold variants do ({@code checkColdVariantSpawnRules}): a monster's rules, and with the sky in view
>       (through powder snow) except in ice caves.</li>
> </ul>

### `EntityIceBall`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/EntityIceBall.java`

> 26.4's ice ball ({@code IceBall}, a {@code ThrowableBallProjectile}): 0.25 x 0.25, gravity 0.03 (1.12.2's throwable
> default). On an entity it deals {@code ceil(speed x 1.3)} as thrown damage ({@code BASE_DAMAGE = 1.3}); it does not
> freeze. On any hit it breaks with {@code entity.ice_ball.break} (volume 0.5, pitch {@code 0.4 / (r x 0.4 + 0.8)})
> and 8 item particles of the ice ball.

### `FrostbiteContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/FrostbiteContent.java`

> 26.4 stream 2: the frostbite, ice balls, the Freezing effect and its potions.
>
> <h2>Registry names (26.4's)</h2>
> Entities {@code frostbite} (id 16) and {@code ice_ball} (id 17); items {@code ice_ball} and the frostbite's spawn
> egg; effect {@code freezing}; potions {@code freezing} (900 ticks) and {@code long_freezing} (1800), with their
> splash, lingering and tipped arrow forms (1.12.2 scales those as 26.4: a quarter, an eighth).
>
> <h2>Brewing (26.4's 13 recipes; 1.12.2 makes the splash and lingering ones from these)</h2>
> Awkward + ice ball = Freezing, water + ice ball = mundane, Freezing + redstone = long Freezing.
>
> <h2>Spawning (26.4's biome files, monster category, groups of 4)</h2>
> Frostbites: snowy plains 10, ice spikes 25, frozen river 25, frozen ocean 25, and by name where their owners add
> them: Update Aquatic's deep frozen ocean 25, Caves &amp; Cliffs' frozen peaks 25, jagged peaks 10 and snowy slopes
> 10; ice caves 50 (stream 1). Strays newly in 26.4 (95): frozen river, frozen ocean and those four.

### `FrostbiteEvents`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/FrostbiteEvents.java`

> The frostbite stream's work outside its classes:
> <ul>
>   <li>26.4's freezing conversions ({@code Zombie}'s new tracker): a zombie in powder snow, wearing no leather, for
>       140 ticks starts a 300-tick conversion into a frostbite (level event 1056); a husk becomes a zombie (1041) and
>       Update Aquatic's drowned a zombie (1058) the same way. Leaving the snow resets it. Powder snow is Caves &amp;
>       Cliffs' (any mod's {@code powder_snow}); equipment and the ability to pick up loot carry over.</li>
>   <li>Frostbites call frostbites as reinforcements ({@code this.getType()}).</li>
>   <li>{@code canBeAffected}: Freezing never lands on what can't freeze ({@code #immune_to_freezing}); when it does it
>       plays {@code event.mob_effect.freezing} ({@code withSoundOnAdded}).</li>
>   <li>In Caves &amp; Cliffs' 1.18 terrain, its frozen peaks, jagged peaks and snowy slopes spawn frostbites (25, 10,
>       10) and strays (95), by the generator's biome.</li>
> </ul>

### `ItemIceBall`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/ItemIceBall.java`

> 26.4's ice ball item ({@code IceBallItem}): stacks to 16, no cooldown; thrown at 1.5 with inaccuracy 1.0 and
> {@code entity.ice_ball.throw} (players, volume 0.5, pitch {@code 0.4 / (r x 0.4 + 0.8)}); a dispenser shoots it.

### `PotionFreezing`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/PotionFreezing.java`

> 26.4's Freezing ({@code FreezingMobEffect}, harmful, color 0x9EEEEE): every tick it adds one to Backport Core's
> freeze ticks ({@code freezeForTicks(1)}); while it lasts the counter does not thaw and full freezing hurts 1.5
> ({@code DAMAGE_VALUE}; registered with {@link FreezeTicks#registerEffect}). Everything else (the damage every 40
> ticks, the slowness, the frost overlay, leather armor, fire) is Core's freeze ticks. Its icon is 26.4's 18x18
> {@code mob_effect/freezing}, not a cell of 1.12.2's sheet.

## com.canoestudio.retrofuturegamedrops.frostbite.client

### `FrostbiteClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/client/FrostbiteClient.java`

> The frostbite stream's client: the renderers, the ice ball's model, Freezing's icon, and 26.4's {@code freezing}
> particle on entities whose only effect is Freezing (1.12.2's client knows an entity's effect color, not its
> effects: color 0x9EEEEE is Freezing alone), one in 4 ticks as {@code LivingEntity.tickEffects}, beside 1.12.2's swirl.

### `ModelFrostbite`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/client/ModelFrostbite.java`

> 26.4's frostbite body ({@code HumanoidModel.createBodyLayerWithCustomLeftArmsAndLegs}, the drowned's): the zombie's
> humanoid on a 64x64 texture, with the left arm at UV (32, 48) and the left leg at (16, 48) instead of mirrored. The
> outer layer is the same mesh inflated 0.25.

### `RenderFrostbite`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/client/RenderFrostbite.java`

> 26.4's {@code FrostbiteRenderer}: the zombie's renderer with {@code zombie/frostbite.png} and the outer layer
> ({@code FrostbiteOuterLayer}: {@code zombie/frostbite_outer_layer.png}, inflated 0.25, adults only). A baby uses the
> babies stream's 26.1 baby zombie model with {@code zombie/frostbite_baby.png} where baby models are on.

## com.canoestudio.retrofuturegamedrops.iceblocks

### `BlockIceStone`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/BlockIceStone.java`

> A full block of this stream with 26.4's numbers. Hardness and blast resistance are given as 26.4 states them; 1.12.2
> stores resistance tripled and reports it fifthed, so it is set as {@code resistance x 5 / 3}.
>
> <p>{@code requiresCorrectToolForDrops} on a material 1.12.2 lets anything harvest (packed ice, kept so a note block
> on it plays the chime as 26.4's {@code CHIME} instrument): {@link #toolRequired} checks the tool itself.

### `BlockShapedSlab`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/BlockShapedSlab.java`

> A modern slab in 1.12.2's two-block form, the family's layout (Village &amp; Pillage's slabs are the same).
>
> <h2>Two blocks per slab</h2>
> 1.12.2 has no {@code type=double} state: a slab ({@code <name>_slab}) and the full block two of them make
> ({@code <name>_double_slab}) are separate blocks, and {@link net.minecraft.item.ItemSlab} swaps one for
> the other when a second slab is placed on the first. The double has no item and drops two halves.
>
> <h2>The one-value variant</h2>
> {@link BlockSlab} insists on a variant property, which {@code ItemSlab} compares before joining two
> slabs. These slabs are one block each, so it has one value; the client's state mapper hides it
> ({@code Reg.ignoreProperties}).
>
> <p>{@link #isDouble()} is answered by the subclass rather than read from a field, because
> {@code BlockSlab}'s constructor calls it before any field of this class is assigned.

### `BlockShapedStairs`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/BlockShapedStairs.java`

> Modern stairs. Vanilla's {@link BlockStairs} already does corners, upside-down placement and copying
> its strength and sound from the block it is made of; it only hides its constructor.

### `IceBlocksContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/IceBlocksContent.java`

> 26.4 streams 3 and 4: the ice and snow building blocks, the calcite set and chiseled soulshale.
>
> <h2>Registry names (26.4's)</h2>
> <ul>
>   <li>{@code packed_ice_bricks}, {@code packed_ice_brick_stairs/_slab/_wall}, {@code chiseled_packed_ice};</li>
>   <li>{@code snow_bricks}, {@code snow_brick_stairs/_slab/_wall};</li>
>   <li>with Caves &amp; Cliffs' calcite: {@code calcite_pillar}, {@code calcite_stairs/_slab/_wall},
>       {@code polished_calcite} (+ {@code _stairs/_slab/_wall}), {@code polished_calcite_bricks}
>       (+ {@code polished_calcite_brick_stairs/_slab/_wall});</li>
>   <li>with Wild Update's ancient cities: {@code chiseled_soulshale}.</li>
> </ul>
> Each slab also has our {@code <x>_double_slab}.
>
> <h2>Numbers (26.4 Pre-Release 1, {@code Blocks.java})</h2>
> Packed ice bricks: 0.5/0.5, packed ice's sounds and chime, friction 0.6 (not slippery), pickaxe needed. Snow bricks:
> 0.6/0.6, snow's sounds, shovel needed. The calcite set copies calcite: 0.75/0.75, calcite's sounds, the base drum,
> pickaxe needed. Chiseled soulshale: 2.0/6.0, its own sounds, any tool. Shapes copy their block. Every block drops
> itself, none melts. Recipes as 26.4's crafting; a 1.14 stonecutter derives its cuts from them (26.4 has no
> stonecutter recipe for snow bricks, and none of ours is a 2x2 of snow bricks' kind).

### `Reg`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/Reg.java`

> How this stream names and registers its blocks, items and sounds, and what the client and the self-test need to
> know about them (item models, ignored properties, multipart files). Names only, never client types.
>
> <p>The family's {@code common.Content} pattern, kept inside this stream's package: the plan's streams share no
> classes.

### `Shapes`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/Shapes.java`

> The stairs, slab and wall cut from one block, registered and named the modern way:
> {@code <prefix>_stairs}, {@code <prefix>_slab} (+ {@code <prefix>_double_slab}), {@code <prefix>_wall}.
>
> <p>The base block need not be registered by this mod (a copy's owner may provide the real one); the
> shapes copy strength, sound and tool from whatever base they are given.

## com.canoestudio.retrofuturegamedrops.iceblocks.client

无类级注释：`IceBlocksClient`

## com.canoestudio.retrofuturegamedrops.icecaves

### `BiomeIceCaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/BiomeIceCaves.java`

> 26.4's ice caves as a 1.12.2 biome ({@code worldgen/biome/ice_caves.json}): temperature 0, downfall 0, snow, water
> and its fog {@code #14559b}, sky {@code #7fa1ff}, the sulfur caves' music. Never in a 1.12.2 biome map; a superflat
> preset may use it, and its spawn lists are the ones the ice caves use ({@link IceCavesEvents}).

### `BlockBrittleIce`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/BlockBrittleIce.java`

> 26.4's brittle ice ({@code BrittleIceBlock}, a {@code CrackingIceBlock}).
>
> <h2>Numbers (26.4 Pre-Release 1)</h2>
> <ul>
>   <li>Ages 0-3. A living thing standing on it ({@code stepOn}) cracks it one age, then waits {@value #TICK_DELAY}
>       ticks (a scheduled tick that does nothing): four steps' worth to break. At age 3 the next crack breaks it,
>       with no drop, and cracks each brittle ice beside it once, scheduling theirs.</li>
>   <li>Frostbites and strays never crack it ({@code #does_not_break_brittle_ice}); other mobs only with
>       {@code mobGriefing}; players unless the spot is spawn-protected.</li>
>   <li>Each crack plays {@code block.brittle_ice.crack} and sends {@code block_change}; the first shows break
>       particles (level event 2014).</li>
>   <li>Hardness 0.5, resistance 0.5, friction 0.98, the chime, never melts (no random ticks), drops only with Silk
>       Touch, leaves air when broken, pistons break it. Its faces against ice, frosted
>       ice and brittle ice are hidden ({@code #face_occluding_ice_blocks}).</li>
> </ul>

### `BlockIceCrystal`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/BlockIceCrystal.java`

> 26.4's ice crystal ({@code IceCrystalBlock}, an {@code AbstractCrystalClusterBlock} of height 7 and width 10, as the
> amethyst cluster): light 4, hardness and resistance 1.5, the chime, faces the side it was placed on and needs a
> sturdy face behind it; without one it turns to air (no drop). Drops itself with any tool or none. Holds water
> (Backport Core's {@link Waterloggable}). Over packed ice it chimes ({@code block.ice_crystal.ambient}) with chance
> 1/250 an animate tick ({@code AmbientIceCrystalBlockSoundsPlayer}).

### `BlockIcicle`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/BlockIcicle.java`

> 26.4's icicle ({@code IcicleBlock}): a speleothem of packed ice, on Backport Core's {@link BlockSpeleothem}.
>
> <h2>Numbers (26.4 Pre-Release 1)</h2>
> <ul>
>   <li>Grows on packed ice, down only, never merging tips, to the length {@code MAX_GROWING_LENGTH = 4} lets
>       {@code findTip} reach (5 segments), with the shared chance 0.011377778 a random tick.</li>
>   <li>{@code wouldMelt}: water evaporates here (the Nether), block light (not sky light) above 4, or magma one or two
>       blocks below ({@code #melts_icicle_above}). A melting icicle neither grows nor stays: a random tick on any
>       segment but the one at its root drops it as a falling stalactite from there down, or, for a stalagmite or a
>       tip over something, breaks it with drops.</li>
>   <li>Hardness 0.5, resistance 0.5, light blue on maps, the chime, no sideways offset, any tool; its landing sound
>       is {@code block.icicle.land} (level event 1055: volume 2, pitch 0.9-1.0).</li>
>   <li>A free-hanging tip shows falling snow dust (snow's) with chance 0.02 an animate tick.</li>
> </ul>
> {@code attached} picks the base models. 26.4 sets it when a segment is placed or generated against something that
> is not an icicle and never changes it; 1.12.2 has no metadata left for it, so it is read from the neighbor
> ({@link #getActualState}), which gives the same answer except for a column whose support was replaced later.

### `IceCaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCaves.java`

> Where the ice caves are. 26.4 adds them to {@code OverworldBiomeBuilder.addUndergroundBiomes}: temperature -1 to
> -0.8, humidity -1 to 0.7, continentalness -1.05 to -0.19 (deep ocean and ocean), any erosion, weirdness 0.5 to 1.1,
> depth 0.2 to 0.9: under the coldest oceans. 1.12.2 has no underground biomes, so a block's answer comes from:
> <ul>
>   <li><b>1.18 terrain with 26.4's ice caves</b> (Caves &amp; Cliffs' worlds made with its {@code DEEP_FREEZE}
>       edition): its own 3D biome. The terrain places them by 26.4's climate, lays their bands and names the biome
>       ({@link #terrainHasIceCaves}).</li>
>   <li><b>1.18 terrain</b> made before that edition: the box over its own climate noise at its real heights
>       (continentalness, weirdness, depth), with the temperature band read from its surface biome: frozen and deep
>       frozen ocean, 1.18's coldest oceans (temperature below -0.45). Its lush caves, dripstone caves and deep dark
>       stay.</li>
>   <li><b>Any other overworld</b>: our own patches ({@link #patchAt}), one 512-block cell in 3, a ragged disc of radius
>       20 to 69, under snowy oceans (frozen ocean, Update Aquatic's deep frozen ocean; without Update Aquatic, whose
>       frozen oceans 1.12.2 hardly makes, under any snowy biome), at 26.4's depth below the column's ground: 26 to 115
>       blocks where the world goes down to -64, two thirds of that (17 to 77) in a 0-255 world.</li>
>   <li><b>Superflat</b>: the preset's biome everywhere, so only where that biome is the ice caves.</li>
> </ul>

### `IceCavesContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCavesContent.java`

> 26.4 stream 1: the ice caves and their blocks.
>
> <h2>Registry names (26.4's)</h2>
> {@code icicle}, {@code ice_crystal}, {@code brittle_ice}, in this mod's domain. The biome and its generation are
> {@link IceCaves} (where) and {@code IceCavesGen} (what).
>
> <h2>Trades</h2>
> Village &amp; Pillage's wandering trader, through Backport Core's {@link TradeRegistry}, common pool: 1 ice crystal
> for 2 emeralds and 2 icicles for 1 emerald, 5 uses each, 1 experience.

### `IceCavesEvents`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCavesEvents.java`

> What the ice cave blocks do outside their own methods:
> <ul>
>   <li>Brittle ice's {@code stepOn}: 26.4 calls it each tick something stands on the block; 1.12.2's
>       {@code onEntityWalk} only on a step, so a living thing on the ground is checked here every tick, at
>       {@code getOnPos} (0.2 below the feet).</li>
>   <li>26.4's {@code LiquidBlock.shouldSpreadLiquid}: water (any level) with blue ice beside it, on one of the four
>       horizontal sides, becomes brittle ice (age 0). 1.12.2 runs it from the water's own block update; here, from
>       Forge's neighbor notification of the water or of the blue ice. Any mod's {@code blue_ice}.</li>
> </ul>

### `IceCavesGen`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCavesGen.java`

> The ice caves in newly generated chunks, over a chunk's population window, in 26.4's order (Pre-Release 1,
> {@code worldgen/biome/ice_caves.json}):
> <ol>
>   <li><b>Bands</b> ({@code overworld/ice_cave_bands}, before deepslate): by the {@code ice_cave_gradient} noise,
>       calcite from -0.6 to -0.5, packed ice to 0.2, calcite to 0.3, packed ice to 0.5, calcite to 0.7, stone or
>       deepslate outside. Calcite is Caves &amp; Cliffs'; without it, packed ice. They come after 1.12's ores and take
>       them, as 26.4's bands come before its ores.</li>
>   <li>Local modifications: {@code large_icicle} (48-64 tries), packed ice spikes as large dripstone.</li>
>   <li>Underground ores: the 21 {@code ice_cave_ore_*} placements, each ore in a size-20 stone (or deepslate) blob.</li>
>   <li>Underground decoration: {@code snow_layers}, {@code ice_crystals}, {@code icicle_cluster}, {@code ice_crevasse}.</li>
> </ol>
> Every feature keeps its 26.4 counts, sizes and heights (proportional in a 0-255 world, as the sulfur caves). Its
> placements check the biome at their origin, as 26.4's {@code biome} modifier. Writes stay inside the four chunks
> 1.12.2 guarantees around the window; a feature reaching past them is cut there (26.4's region is 3x3 chunks).

### `IceCavesLocate`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCavesLocate.java`

> {@code /locate biome minecraft:ice_caves}: our patches under snowy oceans, at 26.4's depth below the ground, through
> Backport Core's biome search (as the sulfur caves). In Caves &amp; Cliffs' 1.18 terrain made before its 26.4 edition,
> 26.4's climate box over its noise ({@link IceCaves.Modern#mask}), the one the generator carves by; with the edition
> nothing here (Caves &amp; Cliffs' own search finds its ice caves biome); elsewhere the terrain's own biomes.
>
> <p>The search samples one height per 64 blocks, so a column counts when the caves reach into the 64 blocks around
> that height, in both terrains.</p>

### `IceNoise`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceNoise.java`

> The ice caves' noises: a 2D value noise for the patches' ragged edges, and the bands' 3D gradient
> ({@code ice_cave_gradient}: 26.4's first octave -4 and amplitudes 1, 0, 1, so a 16-block octave and a 4-block one;
> the sulfur caves' gradient is an octave lower). 26.x's noise library differs from 1.12.2's, so the values are not
> vanilla's; the scale keeps the bands' thresholds meaningful.

### `Reg`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/Reg.java`

> How this stream names and registers its blocks, items and sounds, and what the client and the self-test need to
> know about them (item models, ignored properties, multipart files). Names only, never client types.
>
> <p>The family's {@code common.Content} pattern, kept inside this stream's package: the plan's streams share no
> classes.

## com.canoestudio.retrofuturegamedrops.icecaves.client

### `IceCavesClientWorld`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/client/IceCavesClientWorld.java`

> The ice caves on the client, read from Backport Core's underground biomes at the player: 26.4's music (the sulfur
> caves' track, {@code music.overworld.sulfur_caves}, 12000-24000 ticks apart) where 1.12.2 would play the game music,
> and its fog {@code #14559b} (under water too) at the brightness 1.12.2 gives its own fog, eased over a second.

无类级注释：`IceCavesClient`

## com.canoestudio.retrofuturegamedrops.jukebox

### `JukeboxContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/jukebox/JukeboxContent.java`

> 26.4 stream 6: jukebox playlists ({@link Playlists}) and the music disc Flurry ("Hyper Potions - Flurry", 154 s,
> comparator 7, uncommon), with a 30% chance in igloo basement chests (a pool of its own, one roll). The jukebox's
> 26.4 textures (a bottom of its own) are the look and feel stream's, under 26.4.

### `Playlists`

`src/main/java/com/canoestudio/retrofuturegamedrops/jukebox/Playlists.java`

> 26.4's jukebox playlists ({@code JukeboxBlockEntity}): a jukebox under a single chest, trapped chest or copper chest
> ({@code #jukebox_containers}; a double chest turns it off) plays the discs in that chest.
>
> <ul>
>   <li>When a song ends, the jukebox swaps its disc for the next disc in the chest: the first slot after the one it
>       last took ({@code playlist_position}), wrapping round, skipping anything that isn't a disc. With no other disc
>       the same one plays again: the playlist loops forever.</li>
>   <li>An empty jukebox in playlist mode takes the next disc at once (every tick), so ejecting one skips to the
>       next.</li>
>   <li>Taking a disc out in playlist mode is a {@code block_change} game event (26.4 Pre-Release 2; putting one
>       in is not).</li>
> </ul>
> 1.12.2's jukebox doesn't know when a song ends; 26.4's lengths ({@code jukebox_song/*.json}) tell it, by the disc's
> song name ({@code record_13}'s 13, {@code music_disc_otherside}'s otherside). A disc with no known length (another
> mod's) never ends, as in 1.12.2. Checked every tick, for the jukeboxes in loaded chunks.

## com.canoestudio.retrofuturegamedrops.jukebox.client

无类级注释：`JukeboxClient`

## com.canoestudio.retrofuturegamedrops.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/LookAndFeel.java`

> Stream 8: the look and feel of 26.1 to 26.3, the changes those drops made beyond their content (docs/PLAN.md).
> Backport Core owns every piece only one version can have at a time and shows the newest installed version's; this
> mod registers 26.1, 26.2 and 26.3, so its pieces win over Tricky Trials' 1.21.11.
>
> <ul>
>   <li>26.1: the version only (its one splash change names a Java version, which Core leaves out);</li>
>   <li>26.2: two splashes, fingerspit's five menu tracks in place of 1.21.6's five, and the pause menu's icon
>       row (Core lays it out from the four sprites here, and draws the system toast from {@code toast/system});</li>
>   <li>26.3: the dappled forest panorama and overlay, the curly-quote splash fix, vanilla text as 26.3 words it,
>       and World Options... on the pause menu ({@code lookfeel.client}).</li>
> </ul>

### `WorldOptionsRules`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/WorldOptionsRules.java`

> The decisions of 26.3's {@code WorldOptionsScreen}, apart from its widgets, so the headless self-test checks the
> same code the screen runs. Tooltips are lang keys.

## com.canoestudio.retrofuturegamedrops.lookfeel.client

### `Lan`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/client/Lan.java`

> 26.3's {@code publishServer(LAN, port)} and {@code unpublishServer()} on 1.12.2. Publishing is
> {@code IntegratedServer.shareToLAN} with the port chosen on World Options instead of the first free one; game mode and
> command access are World Options' own (Force Game Mode, Command Access), set by the caller. Unpublishing (1.12.2 has
> none) closes the TCP listener (the integrated server's local channel stays), stops the LAN announcer, sends every
> player but the host off with "Server closed", and clears the published state. On the server thread.

### `LookAndFeelClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/client/LookAndFeelClient.java`

> 26.3's menus, on Forge's GUI events (no patch): the pause menu's Open to LAN slot (button 7, which Backport Core
> places) becomes World Options..., and the in-world Options screen loses Difficulty and its lock (26.1 moved them to
> World Options).

### `WorldOptionsScreen`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/client/WorldOptionsScreen.java`

> 26.3's {@code WorldOptionsScreen}, opened from the pause menu in place of Open to LAN: a header (World Options), a
> scrolling content of two two-column grids, and a footer with Apply Changes and Cancel. Changes apply only with
> Apply Changes; locking the difficulty asks first.
> <ul>
>   <li>General (a host): Default Game Mode, Personal Game Mode (308 wide), Allow Commands, Difficulty and its lock,
>       then Game Rules... (Backport Core's Game Rules screen, the server's rules; with commands, not in hardcore).
>       Not a host: Difficulty, inactive (1.12.2 has no packet to change a server's difficulty), and Game Rules...
>       (an operator). 26.3's Restrictions... is left out: 1.12.2 has no chat restrictions.</li>
>   <li>Multiplayer (a host): LAN, Port, Command Access, Force Game Mode. Turning LAN off closes the world again
>       ({@link Lan#unpublish}); a new port while open closes it and opens it on that port, as 26.3's
>       {@code changeMultiplayerScope}.</li>
> </ul>

## com.canoestudio.retrofuturegamedrops.music.client

### `GameMusicPack`

`src/main/java/com/canoestudio/retrofuturegamedrops/music/client/GameMusicPack.java`

> 26.2's game music: fingerspit's Ebb, Home, Memories, Nightly and Shores join {@code music.game} (26.3's
> {@code sounds.json}: weight 2, volume 0.4, streamed), and so the creative music, which lists the game music by
> reference.
>
> <p>A built-in pack serving one file, {@code minecraft:sounds.json}, as Caves &amp; Cliffs' and Trails &amp; Tales'
> game music do: its {@code music.game} adds five sounds and replaces nothing, so 1.12.2's tracks and every other
> backport's stay. The file sits outside {@code assets/}. The biomes' lists are their owners' (Trails &amp; Tales'
> 1.20 lists, Caves &amp; Cliffs' 1.18 ones), which add these tracks when this mod is installed; the sulfur caves'
> list is this mod's own.

## com.canoestudio.retrofuturegamedrops.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturegamedrops/network/NetworkHandler.java`

> The mod's one network channel.
>
> <h2>Packet ids</h2>
> Each stream owns a block of five ids (docs/PLAN.md) and registers its packets here, inside its own block, so
> two streams never pick the same number:
>
> <pre>
>   5-9   babies        25-29 poplar
>   10-14 sulfur        30-34 softBlocks
>   15-19 sulfurCube    35-39 camps
>   20-24 sulfurCaves   40-44 changes
> </pre>

## com.canoestudio.retrofuturegamedrops.poplar

### `BiomeDappledForest`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BiomeDappledForest.java`

> The dappled forest, 26.3 ({@code worldgen/biome/dappled_forest}).
>
> <ul>
>   <li>Temperature 0.6, downfall 0.6, rain; grass {@code #DF6827}, foliage {@code #E68E30}, water {@code #375154},
>       sky {@code #7CA3FF}; fog {@code #CCD8E2} (client, {@code client.PoplarClient}). The plains' height and
>       variation (0.125, 0.05), since it takes the place of plains.</li>
>   <li>Spawns: sheep 12, pig 10, chicken 10, cow 8 (4 each), rabbit 4 (2-4), fox 4 (2-4, Village &amp; Pillage's
>       fox, Rule 2); 1.12.2's usual monsters, which are 26.3's (spider, zombie, zombie villager, skeleton, creeper,
>       slime, enderman, witch); bats.</li>
>   <li>Surface: grass and dirt, with patches of coarse dirt (26.3's {@code small_patch} noise above 1.2; here
>       1.12.2's surface noise above 1.75, the threshold it uses for the giant taiga's coarse dirt).</li>
>   <li>Decoration: ores, sand, clay and gravel disks as any 1.12.2 biome, then 26.3's vegetal step
>       ({@link PoplarFeatures#vegetation}), then springs. No 1.12.2 trees, flowers, grass or mushrooms of its own.</li>
> </ul>
> Not here: glow squids and glow lichen in its caves (Caves &amp; Cliffs' mob and block), the cold farm animal
> variants (Tricky Trials' animals), the forest music (1.12.2 has one overworld music).

### `BlockPoplarLeaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockPoplarLeaves.java`

> Red, orange and yellow poplar leaves (26.3's {@code UntintedParticleLeavesBlock}).
>
> <h2>26.3's rules where 1.12.2's differ</h2>
> <ul>
>   <li><b>Decay distance 7.</b> 1.12.2's leaves decay unless a log is within 4; these decay only when no
>       log is reachable through leaves within 6 steps (modern {@code distance=7}), so a poplar's canopy, which
>       reaches 7 across from its trunk, keeps its edges.</li>
>   <li><b>Drops</b> ({@code blocks/red_poplar_leaves}): a sapling at 5% (6.25%, 8.33%, 10% with Fortune),
>       1-2 sticks at 2% (2.2%, 2.5%, 3.3%, 10%), no apples; itself with shears or Silk Touch.</li>
>   <li><b>Sounds</b>: {@code SoundType.POPLAR_LEAVES} (leaf litter's sounds), and the ambient rustle one time in
>       300 when a log of {@code #overworld_natural_logs} and three of the same leaves are beside it.</li>
>   <li><b>Falling poplar leaves</b> (client), untinted, one time in a hundred: leaves are never colored by the
>       biome.</li>
>   <li><b>Waterlogged</b> ({@link Waterloggable}, as every 26.3 leaf), with Fluidlogged API: a water source
>       only; dry without it.</li>
> </ul>
> Fancy and fast graphics follow vanilla's own leaves, which the game switches with the option.

### `BlockPoplarSapling`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockPoplarSapling.java`

> The poplar sapling: 26.3's {@code SaplingBlock} with {@code TreeGrower.POPLAR}: a red, orange or yellow poplar,
> one in three each, with no mega tree and no flower trees. It grows like any sapling (a random tick with light 9
> or more, one time in seven; bone meal 45%), first to stage 1, then into a tree. Bone meal works only where the
> shortest poplar (base height 7) stays inside the world.

### `BlockPotted`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockPotted.java`

> A flower pot holding one of this mod's plants (1.13's {@code potted_*} blocks).
>
> <p>1.12.2's pot refuses anything not on its own list, so right-clicking an empty vanilla pot with one
> of our plants is caught by {@link Events} first and the pot becomes this block. Right-clicking it
> empty-handed gives the plant back and leaves an empty vanilla pot (1.14's rule); breaking it drops both.

### `BlockRedShrub`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockRedShrub.java`

> The red shrub: 26.3's {@code BushBlock}. A plant 13 pixels high on dirt, grass, podzol, farmland or any of the
> dirt family; replaceable, no collision, breaks at once. Bone meal spreads it to one empty side (north, east,
> south or west, in a random order) where it can stand, every time, as long as such a side exists.

### `BlockShelfMushroom`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockShelfMushroom.java`

> The shelf mushroom: 26.3's {@code ShelfMushroomBlock}, a bracket fungus on the side of a block, in two sizes.
>
> <ul>
>   <li>{@code facing} points away from its support, which must have a full face toward it; it pops off (and drops)
>       when that support goes. Placed on the clicked side when it can stand there, else on the first side in the
>       order the player looks.</li>
>   <li>{@code age} 0 or 1: bone meal grows a small one to the big one, every time; a big one drops two.</li>
>   <li>Bounces what lands on it like a bed (restitution 0.75, four fifths of that for anything not alive) unless it
>       sneaks, plays its bounce sound (not for items or lit TNT), and halves the fall damage.</li>
>   <li>Breaks at once; pushed by a piston it pops off. Its outline and collision are 26.3's two boxes per size.</li>
> </ul>

### `BlockShelfMushroomSprout`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockShelfMushroomSprout.java`

> A shelf mushroom still growing ({@code shelf_mushroom_sprout}): three stages before the small mushroom, a nub, then
> a small cap on its stem, then a cap a little smaller than the small mushroom's, its shapes in whole pixels and its
> texture shown one texel a pixel (tools/poplar/sprouts.py). It is ours, not 26.3's: Dynamic Trees - Backport's young poplars carry these until their trunk is thick enough
> for the mushroom.
>
> <ul>
>   <li>{@code facing} as the mushroom's; {@code stage} 0 to 2. A random tick grows it a stage about one time in four,
>       bone meal at once; from its last stage it becomes the small shelf mushroom, with the same facing, once its
>       support would hold that mushroom (a full face, or a whole-log Dynamic Trees branch), and waits until then.</li>
>   <li>Held by a full face behind it or a Dynamic Trees branch of radius 4 or more; it sits {@link #INSET} pixels
>       toward a thinner branch than a whole log, so its back rests on the wood; it pops off without it.</li>
>   <li>Breaking it drops nothing, silk touch included: it is not yet a mushroom. Picking it gives the mushroom.</li>
>   <li>Too small to bounce anything; its outline and collision are its own small boxes.</li>
> </ul>

### `Compost`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/Compost.java`

> The composter is Village &amp; Pillage's 1.14 block (Rule 2). With it installed, the poplar items
> compost at 26.3's chances: leaves, sapling and red shrub 30%, the shelf mushroom 65%.
> Reached by name at init; without it, nothing composts.

### `Content`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/Content.java`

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

### `DappledForestLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/DappledForestLayer.java`

> Places the dappled forest on 1.12.2's biome layers where 26.3 places it: plains of the cool climate.
>
> <h2>Why this way</h2>
> 26.3 put the dappled forest in {@code OverworldBiomeBuilder.MIDDLE_BIOMES_VARIANT[1][0]}: the variant (weirdness above
> 0) of the cool temperature band's driest slot, where plains grow otherwise, so dappled forests are plains ground
> beside taigas, snowy plains and old growth forests. 1.12.2's biome layers have that band too: {@code GenLayerBiome}
> draws each cool cell (climate 3, beside the icy one) from the cool list, forest, extreme hills, taiga or plains. So
> (decision 1 of the plan, Tricky Trials' pale garden pattern) a cool cell that {@code GenLayerBiome} made plains
> becomes a dappled forest one time in {@link #CHANCE}, for weirdness's half and the driest of plains' two humidity
> slots. The plains of the warm and desert climates stay plains. Everything else is untouched, so 1.12.2's map is the
> same around it; the dappled forest then passes through vanilla's own zooms, edges, rivers and shores as any biome.
> {@code biomes.weights}' {@code dappled_forest} scales the one in {@link #CHANCE} ({@link BiomeWeights#hit}): at 1 the
> layer draws exactly what it always did.
> Chunks already generated keep their biome.
>
> <h2>How</h2>
> Forge's {@link WorldTypeEvent.InitBiomeGens} hands over the final layers, last of all handlers, so other mods' rebuilt
> stacks (Village &amp; Pillage's 1.14 layers) and wrappers (Update Aquatic's oceans, the cherry grove, the pale garden)
> are in. Every {@code GenLayer} field is walked down to vanilla's {@link GenLayerBiome}, and each layer reading it
> is given {@link Dappled} in its place, which reads the biome and the climate it came from at the same
> cells. A world type with no {@code GenLayerBiome} (a single biome world, other mods' own generators) gets none.
>
> <p>Caves &amp; Cliffs' 1.18 terrain places biomes by climate and does not use these layers; it can place
> {@code retrofuturegamedrops:dappled_forest} where 26.3 does and decorate it through {@link PoplarFeatures#vegetation}.

### `LeafLitter`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/LeafLitter.java`

> Leaf litter is Tricky Trials' block (1.21.5). The dappled forest's poplars drop it around their foot when Tricky
> Trials is installed; without it they drop none (no copy of it is registered here yet: see
> {@code docs/CORE_REQUESTS.md}).

### `Owners`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/Owners.java`

> Who owns the things from older updates this mod needs (family Rule 1), and the lookups for them.
>
> <h2>The rule</h2>
> The mod for the version line in which a thing first shipped owns it. When the owner is installed this
> mod registers nothing for it and uses the owner's; when it is not, this mod registers its own copy
> under its own id, with the same states and metadata, so the owner can later rename it in place.
> Blocks go through Backport Core's {@link BlockOwnership}; items and effects are looked up here by name,
>
> <h2>Core's tables</h2>
> Caves &amp; Cliffs' tuff and copper set are in Core's {@code BlockOwnership} table, and the items and effects
> this mod copies (copper ingot, raw copper, honeycomb, the ominous bottle, Bad Omen) in its {@code ItemOwnership}
> (Backport Core 1.2.0, CORE_REQUESTS #1). Caves &amp; Cliffs hands a switched-off stream's blocks to a
> pseudo-owner, so {@link BlockOwnership#owner} can return one; ask {@link #present} or {@link #copy}, never
> compare an owner with a mod id. When an owner is added to a world that has our copies, Core renames them
> ({@code ownership.CopyRemapping}, #2).

### `PoplarContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/PoplarContent.java`

> Stream 5: poplar and the dappled forest (26.3).
>
> <ul>
>   <li>The poplar wood set ({@link WoodSet}; 26.3's {@code BlockSetType.POPLAR} uses the defaults, which are 1.12.2's
>       wooden sounds), red, orange and yellow poplar leaves, the poplar sapling (a red, orange or yellow poplar),
>       the potted sapling and the boat ({@code boat.BoatContent}; the chest boat with Wild Update; Backport Core's entities).</li>
>   <li>The red shrub ({@link BlockRedShrub}) and the shelf mushroom ({@link BlockShelfMushroom}).</li>
>   <li>The dappled forest ({@link BiomeDappledForest}, placed by {@link DappledForestLayer}); its trees, fallen
>       poplars and ground cover are all in {@link PoplarFeatures}, for other terrain to call.</li>
> </ul>
>
> <p>The hanging sign and the shelf are Trails &amp; Tales' and Tricky Trials' blocks, which those mods add for every
> wood in the game (Rule 2), so they are not registered here ({@code docs/CORE_REQUESTS.md}).
>
> <p>Map colors are 26.3's, by 1.12.2's names: planks and stripped wood {@code COLOR_LIGHT_GRAY}
> ({@link MapColor#SILVER}), bark {@code PODZOL} ({@link MapColor#OBSIDIAN}), leaves red, orange
> ({@link MapColor#ADOBE}) and yellow, the sapling {@code METAL} ({@link MapColor#IRON}).

### `PoplarFeatures`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/PoplarFeatures.java`

> 26.3's poplar trees, fallen poplars and the dappled forest's vegetal step, on any 1.12.2 world.
>
> <h2>The poplar ({@code worldgen/feature/red_poplar}, orange, yellow)</h2>
> {@code TreeFeature} with {@code poplar_trunk_placer(7, 4, 0; above branches 4, branches 1-4)},
> {@code poplar_foliage_placer(radius 5-8 weighted 5/5/1/1, height 5-6, side holes 0.15)} and
> {@code two_layers_feature_size(upper 2)}, step for step and in the same order of random draws: a 7-11 high trunk
> with dirt under it (grass and mycelium become dirt), one to four one-block branches four below the top, a tall
> rhombus of leaves around the upper trunk with logs reaching out inside it, then the decorators: leaf litter on the
> ground around it (the {@code _leaf_litter} trees, worldgen only) and shelf mushrooms on its lower trunk (40%).
>
> <h2>The fallen poplar ({@code fallen_poplar_tree})</h2>
> {@code FallenTreeFeature}: a one-block stump, and two to three blocks away a 2-5 long log lying on the ground in one
> of four directions, with brown mushrooms on top (10% a block) and shelf mushrooms on its sides (80%).
>
> <h2>The vegetal step ({@link #vegetation})</h2>
> {@code trees_dappled_forest} (6 tries: red 200, orange 240, yellow 90 poplars with leaf litter, spruce 27, fallen
> poplar 120), {@code brown_mushroom_dappled_forest} (one chunk in two, 96 tries), {@code patch_red_shrub} (8 tries)
> and {@code patch_grass_forest} (2 patches of 32 tries). The spruce is 1.12.2's own. Positions are drawn in the
> 16x16 square offset by 8, as 1.12.2 decorates, so nothing reaches an ungenerated chunk. Nothing here depends on
> how the biome was placed or on the world's height, so other terrain (Caves &amp; Cliffs' 1.18 generator) can call
> {@link #vegetation}, {@link #tree} and {@link #fallenTree} directly.

### `PoplarTrades`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/PoplarTrades.java`

> 26.3's wandering trader trades for poplar, through Backport Core's {@link TradeRegistry} (the trader is Village &amp;
> Pillage's; without it nothing reads the registry):
> <ul>
>   <li>common ({@link TradeRegistry.TraderPool#ORDINARY}): a poplar sapling for 5 emeralds, 8 uses; 3 shelf
>       mushrooms for 1 emerald, 12 uses;</li>
>   <li>uncommon ({@link TradeRegistry.TraderPool#SPECIAL}): 8 poplar logs for 1 emerald, 4 uses.</li>
> </ul>
> Each gives 1 experience, as {@code villager_trade}'s defaults.

## com.canoestudio.retrofuturegamedrops.poplar.boat

### `BoatContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/boat/BoatContent.java`

> The poplar boat and, with Wild Update (the owner of chest boats, Rule 2), the poplar chest boat.
>
> <p>The boats are Backport Core's ({@code retrofuturecore:boat} and {@code chest_boat}, Core's {@code boat/}, our
> {@code docs/CORE_REQUESTS.md} 5): this registers poplar with Core, the items under our names, and the recipes, 26.3's:
> five planks in a U make a boat; a boat and a chest, shapeless, make the chest boat. Both burn for 1200 ticks. Worlds
> saved before (our own {@code retrofuturegamedrops:boat} and {@code chest_boat}, ids 6 and 7) load as Core's, wood and
> chest kept ({@link #preInit}). The items and recipes are Core's {@link BoatItems} (Core 1.6.0).

## com.canoestudio.retrofuturegamedrops.poplar.client

### `PoplarClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/client/PoplarClient.java`

> Client parts of the poplar stream: item and block models, the falling poplar leaves, the sign renderer (the boats are Backport Core's),
> and the dappled forest's fog.

## com.canoestudio.retrofuturegamedrops.poplar.wood

### `AxeStripping`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/wood/AxeStripping.java`

> Right-clicking one of this mod's logs with an axe strips it (1.13's rule), keeping its axis.
>
> <p>Only for this mod's own blocks: other mods' stripping handlers look up their own logs, so the
> handlers never compete for the same block. Streams add their pairs with {@link #add}.

### `SignTile`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/wood/SignTile.java`

> This mod's wood sign tile, saved as {@code retrofuturegamedrops:sign}. Backport Core's {@link WoodSign} draws and places it; the
> class is ours so the saved id stays ours.

## com.canoestudio.retrofuturegamedrops.softblocks

### `BlockSoftSlab`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/BlockSoftSlab.java`

> A wool or concrete slab. A half slab holds 8 colors (metadata: color index, 8 = top); the double slab holds all 16
> (metadata = dye color) and drops two halves of its color. 1.12.2 has no {@code type=double}, so the double is its
> own block, as the family's other slabs. Half slabs are waterloggable, as 26.x's; the double is not.

### `BlockSoftStairs`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/BlockSoftStairs.java`

> Wool or concrete stairs in two colors (bit 8 of the metadata picks one; {@link SoftColors}). Everything else is
> vanilla's {@link BlockStairs}: corners, upside-down placement, strength and sound from the full block.
> Waterloggable, as 26.x's stairs (Backport Core, with Fluidlogged API).

### `BlockStrawBed`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/BlockStrawBed.java`

> 26.3's straw bed ({@code StrawBedBlock}, {@code straw_bed_rule}): a two-block bed 4 pixels high (5 with the
> pillow). In the Overworld it lets a player sleep when it is dark, never sets the spawn point and breaks when the
> sleeper gets up; where a bed explodes (the Nether, the End) using it only breaks it. Either way nothing drops.
>
> <p>It uses vanilla's bed properties ({@link BlockBed#PART}, {@link BlockBed#OCCUPIED}) and answers
> {@link #isBed}, so 1.12.2's own sleeping code (and Forge's {@code setBedOccupied}) works on it. It is not a
> {@link BlockBed}, so villagers and cats (Village &amp; Pillage) never take it for one. Spawn and breaking on
> waking are in {@link StrawBedSleep}.

### `EntityCushion`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/EntityCushion.java`

> 26.3's cushion ({@code Cushion}, a {@code BlockAttachedEntity}): a 1 x 0.25 seat with no collision, resting on
> the block below. Right-click to sit (sneaking does not), any hit breaks it into its item, and every 100 ticks it
> checks its support and breaks if the block under it is gone or blocks now fill its space. Fire and lava break it;
> so does being moved (a piston). The rider sits as on 26.3: the cushion's top is its seat.

### `ItemCushion`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/ItemCushion.java`

> The cushion item, one metadata per color (the dye's). Used on the top of a block, it places a cushion there, at the
> height of the face clicked, turned the way the player faces (26.3's {@code CushionItem}). Stacks to 16 and burns for
> 50 ticks, as a wool slab.

### `ItemSoftBlock`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/ItemSoftBlock.java`

> The item of a stairs or half slab block: one metadata per color (the dye's own metadata), each with 26.3's name
> ({@code tile.retrofuturegamedrops.<color>_<shape>.name}). A slab item also stacks two halves into the double slab,
> as vanilla's {@code ItemSlab}, which cannot be used here because the double has a different color property.

### `ItemStrawBed`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/ItemStrawBed.java`

> Places both halves of a straw bed, foot where the player clicks and head beyond it, as 26.3's bed items do: on
> any face, with nothing needed underneath (a 26.x bed floats). Stacks to 16.

### `SoftBlocks`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/SoftBlocks.java`

> Stream 6 (26.3): wool and concrete stairs and slabs in 16 colors, cushions and the straw bed. Everything is
> registered from here, behind {@code softBlocks.enabled}.
>
> <h2>Other family mods (Rule 2)</h2>
> <ul>
>   <li>Village &amp; Pillage's stonecutter cuts concrete into these stairs (1) and slabs (2) by itself: it reads the
>       crafting recipes of every {@code BlockStairs} and {@code BlockSlab} made from one rock block.</li>
>   <li>Village &amp; Pillage's composter takes straw beds (26.3: 85%).</li>
>   <li>Wool shapes dampen vibrations (Wild Update's sculk, through Backport Core's game events) once Core lets a mod
>       add to {@code #dampens_vibrations} (docs/CORE_REQUESTS.md).</li>
> </ul>

### `SoftColors`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/SoftColors.java`

> How the sixteen colors share blocks, to save 1.12.2's block ids: 26.3 has a block per color and shape (64, plus a
> double slab state each), this stream has 22.
>
> <ul>
>   <li>Stairs use 3 of the 4 metadata bits (facing, half), so a stairs block holds 2 colors: 8 per material.</li>
>   <li>A half slab uses 1 bit (half), so it holds 8 colors: 2 per material.</li>
>   <li>A double slab holds all 16: 1 per material.</li>
> </ul>
> A block is named after its first color ({@code white_wool_stairs} holds white and orange). Each color keeps its
> own item metadata, name and model, so in game nothing shows the grouping.

### `StrawBedSleep`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/StrawBedSleep.java`

> The straw bed's rules that live outside the block ({@code straw_bed_rule}: can_set_spawn never, destroy_on_leave),
> and shears on wool shapes ({@code #shears_major_breaking_speed}).

## com.canoestudio.retrofuturegamedrops.softblocks.client

无类级注释：`RenderCushion`、`SoftBlocksClient`

## com.canoestudio.retrofuturegamedrops.sulfur

### `BlockPotentSulfur`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/BlockPotentSulfur.java`

> Potent sulfur (26.2): sulfur's numbers, gold on maps, and a block entity that does the work.
>
> <h2>States (26.3's {@code PotentSulfurBlock})</h2>
> Worked out on placement and whenever a neighbor changes: {@code dry} without a water source right above;
> with one, {@code continuous} over a lava source, {@code dormant} (or {@code erupting}, kept) over a magma
> block, else {@code wet}. A block that newly becomes a geyser restarts its countdown.
>
> <h2>Water</h2>
> A water source above means a still water block or water kept in a block (Backport Core, with Fluidlogged
> API), as 26.3 reads the fluid state there.

### `BlockShapedSlab`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/BlockShapedSlab.java`

> A modern slab in 1.12.2's two-block form, the family's layout (Village &amp; Pillage's slabs are the same).
>
> <h2>Two blocks per slab</h2>
> 1.12.2 has no {@code type=double} state: a slab ({@code <name>_slab}) and the full block two of them make
> ({@code <name>_double_slab}) are separate blocks, and {@link net.minecraft.item.ItemSlab} swaps one for
> the other when a second slab is placed on the first. The double has no item and drops two halves.
>
> <h2>The one-value variant</h2>
> {@link BlockSlab} insists on a variant property, which {@code ItemSlab} compares before joining two
> slabs. These slabs are one block each, so it has one value; the client's state mapper hides it
> ({@code Reg.ignoreProperties}).
>
> <p>{@link #isDouble()} is answered by the subclass rather than read from a field, because
> {@code BlockSlab}'s constructor calls it before any field of this class is assigned.

### `BlockShapedStairs`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/BlockShapedStairs.java`

> Modern stairs. Vanilla's {@link BlockStairs} already does corners, upside-down placement and copying
> its strength and sound from the block it is made of; it only hides its constructor.

### `BlockSulfurSpike`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/BlockSulfurSpike.java`

> The sulfur spike (26.2): 26.3's {@code SulfurSpikeBlock} on its {@code SpeleothemBlock}, pointed dripstone's
> rules without the dripping.
>
> <h2>States</h2>
> {@code thickness} (tip_merge, tip, frustum, middle, base) and {@code vertical_direction} (up, down), metadata
> {@code thickness | (down ? 8 : 0)}; 26.3's {@code waterlogged} is Backport Core's kept water. Every segment works
> out its thickness from the segments before and after it, and two tips that meet merge unless the placer sneaked.
>
> <h2>Behavior</h2>
> <ul>
>   <li>A segment needs a solid face or a segment of its own direction behind it. A stalagmite that loses it
>       breaks next tick; a stalactite falls two ticks later with every segment below it, as falling blocks. The
>       tip hurts what it lands on: its length (at least 6) per block fallen, 40 at most, as a falling stalactite.
>       A fallen segment breaks into its item with the spike's landing sound.</li>
>   <li>Random ticks grow a stalactite hanging from a sulfur block, or the stalagmite under it, by one
>       (0.011377778 per tick), up to two long.</li>
>   <li>A thrown trident faster than 0.6 breaks it ({@link SulfurEvents}).</li>
>   <li>Any tool gets it; it is pushed off by pistons and offset sideways as pointed dripstone.</li>
> </ul>
> <p>It extends {@link BlockFalling} only so 1.12.2's falling block tells it where it landed; it never falls as
> sand does.

### `BlockSulfurStone`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/BlockSulfurStone.java`

> Sulfur, cinnabar and every full block cut from them: rock, needs a pickaxe, hardness 1.5 and blast
> resistance 6 (26.3's numbers for all of them), yellow (sulfur) or red (cinnabar) on maps.

### `ItemSulfurDisc`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/ItemSulfurDisc.java`

> Music disc Bounce on 1.12.2's record item, so the jukebox, "Now Playing", the tooltip line
> ({@code item.record.bounce.desc}) and the record stat are vanilla's. Uncommon, as 26.3's.
>
> <p>It carries 26.3's comparator signal (8) under the name Backport Core's jukebox patch reads
> ({@code comparatorSignal()}, patch P41 since Core 1.4.4), so a comparator next to a jukebox playing it gives 8.

### `ItemSulfurSpike`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/ItemSulfurSpike.java`

> The spike's item: places only where the chosen direction can hold on (26.3's {@code getStateForPlacement} returns
> nothing otherwise). The check is here, not in the block's {@code canPlaceBlockAt}, because 1.12.2's falling block
> asks the block too and must be able to set a fallen segment down so it can break.

### `Reg`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/Reg.java`

> How this stream names and registers its blocks, items and sounds, and what the client and the self-test need to
> know about them (item models, ignored properties, multipart files). Names only, never client types.
>
> <p>The family's {@code common.Content} pattern, kept inside this stream's package: the plan's streams share no
> classes.

### `Shapes`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/Shapes.java`

> The stairs, slab and wall cut from one block, registered and named the modern way:
> {@code <prefix>_stairs}, {@code <prefix>_slab} (+ {@code <prefix>_double_slab}), {@code <prefix>_wall}.
>
> <p>The base block need not be registered by this mod (a copy's owner may provide the real one); the
> shapes copy strength, sound and tool from whatever base they are given.

### `SulfurContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/SulfurContent.java`

> Stream 2: 26.2's sulfur and cinnabar blocks, potent sulfur, sulfur spikes and the music disc Bounce.
>
> <h2>Registry names (26.3's, for the streams that use these blocks by name)</h2>
> <ul>
>   <li>{@code sulfur}, {@code polished_sulfur}, {@code sulfur_bricks}, {@code chiseled_sulfur}, and the same four
>       for cinnabar;</li>
>   <li>{@code <x>_stairs}, {@code <x>_slab} (+ our {@code <x>_double_slab}), {@code <x>_wall} for x in sulfur,
>       polished_sulfur, sulfur_brick, cinnabar, polished_cinnabar, cinnabar_brick;</li>
>   <li>{@code potent_sulfur}, {@code sulfur_spike}, {@code music_disc_bounce}.</li>
> </ul>
> All in this mod's domain ({@code retrofuturegamedrops:}).
>
> <h2>Numbers (26.3)</h2>
> Every stone block: hardness 1.5, blast resistance 6, pickaxe needed, three sound types (sulfur, cinnabar, potent
> sulfur); the spike: 1.5 and 3, no tool needed. Crafting as 26.3; a 1.14 stonecutter derives its cuts from these
> recipes by itself.

### `SulfurEvents`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/SulfurEvents.java`

> What sulfur spikes do outside their block: tridents break them, and a falling tip hurts as 26.3's falling
> stalactite. Registered on the event bus only when the stream is on.

### `TilePotentSulfur`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/TilePotentSulfur.java`

> Potent sulfur's block entity: 26.3's {@code PotentSulfurBlockEntity} and its five tickers, picked by the block's state.
>
> <ul>
>   <li><b>Gas</b> (wet, dormant): every 10 ticks, living things whose eyes are within 3 blocks of the pool's surface,
>       with water below the eyes and a clear line to the pool, get Nausea for 4 s. Clients puff gas every 20 ticks.</li>
>   <li><b>Countdown</b> (dormant, erupting): counted in seconds; dormant waits 15-30 s plus 10 s per water block
>       past the first, an eruption lasts 1-2 s plus 1 s per water block past the first. Each geyser's numbers are
>       fixed by the world seed and its position, as 26.3's positional random.</li>
>   <li><b>Launch</b> (erupting, continuous): every tick, anything in the plume (6 blocks per water block, up to the
>       first solid block) that rises slower than {@code 0.3 + 0.1 * water} gets 0.2 more upward speed. Runs on clients
>       too, as 26.3's: a player's own movement is the client's.</li>
> </ul>

无类级注释：`PotentState`、`Thickness`

## com.canoestudio.retrofuturegamedrops.sulfur.client

### `Particles`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/client/Particles.java`

> 26.3's potent sulfur particles on 1.12.2's particle class. 26.3's {@code quadSize} is 1.12.2's {@code 0.1 *
> particleScale}; {@link Modern} runs 26.3's {@code Particle.tick} (gravity, friction, the sideways speed-up when
> blocked), which 1.12.2's own update lacks. Frames are stitched into the block atlas ({@link #stitch}).

### `SulfurParticles`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/client/SulfurParticles.java`

> Potent sulfur's particles, called from the block and its block entity on the client. Only common types in these
> signatures, so the server may link the callers; the particles themselves are in {@link Particles}.

无类级注释：`SulfurClient`

## com.canoestudio.retrofuturegamedrops.sulfurcaves

### `BiomeSulfurCaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/BiomeSulfurCaves.java`

> 26.2's sulfur caves as a 1.12.2 biome ({@code worldgen/biome/sulfur_caves.json}): temperature 0.8, downfall 0.4,
> rain, grass {@code #aba64f}, foliage {@code #77ab2f}, water {@code #34bf89}. Never placed in a 1.12.2 biome map;
> a superflat preset may use it, and its spawn lists are the ones the sulfur caves use ({@link SulfurSpawns}).

### `Deferred`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Deferred.java`

> Sulfur cave work past 1.12's population window, through Core's {@link DeferredPlacement}: run once every chunk it
> touches is generated and populated (so it reads what 26.3's 3 by 3 feature region would show it), saved with the
> world until then.
> <ul>
>   <li>{@code sulfur_spike}: a spike try whose spot is within 3 columns of the window's edge or past it (26.3 throws
>       them up to 10 out from a spot in the chunk). The whole placement after the count and offset: the biome check,
>       up or down (its own random, seeded from the world seed and the spot), the scan, the speleothem with its base
>       patch (3 columns at most each way).</li>
>   <li>{@code sulfur_spring_tuff}: one of a large spring's tuff tries past the window: scan down at most 4 to a solid
>       block, tuff there.</li>
> </ul>

### `Features`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Features.java`

> 26.3's sulfur cave features, placed as its {@code placed_feature} files say, inside the population area: the chunk
> from {@code ax, az} and its three neighbors to +x and +z, 32 blocks square. A try that would reach past it (a spike
> thrown far, a large spring's outer tuff) goes to Core's {@code DeferredPlacement}, which runs it once the chunks there
> are ready, as 26.3's 3 by 3 region would ({@link Deferred}).

### `LegacyRegions`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/LegacyRegions.java`

> Sulfur cave regions in a world without 1.18 terrain.
>
> <p>26.2's climate box, measured over its climate noise (Caves &amp; Cliffs' exact 1.18 noise, seeds 1, 42 and 1144,
> 16384 blocks square): 0.007% to 0.022% of all columns, 0.01% to 0.03% of land, in 6 to 12 patches of a median 2 to 18
> chunks and at most 72. That is too rare to come across in a 1.12.2 world, so here they are about 25 times as common:
> one 512-block cell in 4 holds a patch, a disc of radius 20 to 69 blocks around a random point of the cell with a
> ragged edge (a 2D value noise moves the edge in or out by up to a third), only where the center's biome and the
> column's are low land ({@link SulfurCaves#lowland}). That is about 0.3% of columns, a patch within a kilometer or so
> of most low land, in patches of 5 to 58 chunks. {@code /locate biome minecraft:sulfur_caves} finds them
> ({@link #locator}). {@code biomes.weights}' {@code sulfur_caves} scales the one cell in 4 ({@link #patch}); at 1 the
> cells are exactly the ones they always were.
>
> <p>Depth: 26.2's 0.2 to 0.9, about 26 to 115 blocks under the ground, two thirds of that in a 0-255 world.

### `ModernClimate`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/ModernClimate.java`

> 26.2's sulfur caves over Caves &amp; Cliffs' 1.18 terrain, until that terrain knows the biome itself
> ({@code docs/CORE_REQUESTS.md} SC-1): its climate noise is 1.18's, which 26.2 still uses, so 26.2's climate box picks
> the same columns and depths vanilla would. Reached by reflection: the generator's {@code biomes3d}, its
> {@code BiomeSource} and that source's {@code OverworldNoise}, from which we build our own {@code ColumnCache}.
>
> <p>Where the terrain's own biome at a quart is lush caves, dripstone caves or the deep dark, that biome stays: the
> lush caves' box overlaps ours (humidity 0.7 and up, distance 0 to both), the others never do.

### `Noise`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Noise.java`

> The two noises of this stream: a 2D value noise for the legacy regions' edges, and the bands' 3D gradient.
>
> <p>26.2's {@code sulfur_cave_gradient} is a normal noise with octaves -5 and -3 (1/32 and 1/8 per block,
> amplitude modifiers 1, 0, 1). 26.x rebuilt the noise library ({@code NoiseStack}, its own normalization), so this
> is the same shape from improved Perlin noise rather than its exact values: two octaves at those frequencies,
> weighted 4:1 as an octave noise weighs them, each the sum of two offset samples as a normal noise is, scaled so its
> spread gives sulfur and cinnabar equal shares (the wiki's "roughly equal amounts").

### `Speleothems`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Speleothems.java`

> 26.3's {@code speleothem} and {@code speleothem_cluster} features (1.17's pointed dripstone and dripstone cluster,
> generalized) with sulfur as the base block, sulfur spikes as the pointed block and {@code
> #sulfur_spike_replaceable_blocks} (sulfur, cinnabar) as what they may replace.

### `Springs`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Springs.java`

> Sulfur springs: 26.3's {@code rooted_sulfur_spring}, a {@code root_system} whose tree is {@code sulfur_spring}.
>
> <p>From a sulfur cave ceiling the column is followed up, at most 184 blocks and never above the surface, to the
> first air with 5 more air above, whose ground is solid (not lava) and level (8 blocks out each way, the ground is
> within 2 of it). There a spring is placed (by weight: one of four small 200, three medium 90, two large 20, the extra
> large 5): first tuff on solid ground around it (64, 80, 96 or 128 tries within 7, 8, 9 or 10 blocks, triangular),
> then the spring's template, centered, 7 blocks down, at a random rotation. Then sulfur roots run from the ceiling up
> to it (20 tries a layer within 2 blocks, replacing stone, dirt, sand, gravel, clay, terracotta and snow) and one
> hanging sulfur under the ceiling.

### `SulfurCaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurCaves.java`

> Where the sulfur caves are (decision 2). 26.2 adds them to {@code OverworldBiomeBuilder.addUndergroundBiomes} as an
> underground biome: continentalness from the coast's -0.19 to the inland's 0.55, erosion 0.45 to 1 (levels 5 and 6),
> weirdness -1.1 to -0.85, depth 0.2 to 0.9. 1.12.2 has no underground biomes, so a block's answer comes from:
> <ul>
>   <li><b>1.18 terrain</b> (Caves &amp; Cliffs' {@code cavesandcliffs} worlds): its biome, if it ever knows
>       {@code minecraft:sulfur_caves}; until then the same climate box over its own climate noise
>       ({@link ModernClimate}), at its real heights, wherever its own biome there is not lush caves, dripstone caves or
>       the deep dark.</li>
>   <li><b>Any other overworld</b>: our own regions ({@link LegacyRegions}), as rare and as large as 26.2's (measured on
>       its climate noise), under low, dry land (never oceans, rivers, beaches, hills or mountains), at 26.2's depth
>       below the column's ground: 26 to 115 blocks where the world goes down to y -64, two thirds of that (17 to 77) in
>       a 0-255 world, the proportional placement. Caves &amp; Cliffs' lush and dripstone regions win where they
>       meet.</li>
>   <li><b>Superflat</b>: the preset's one biome everywhere, so only where that biome is the sulfur caves.</li>
> </ul>
> A column's answer is a mask over the world's height ({@link #mask}); a block's is that mask at its y.

### `SulfurCavesContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurCavesContent.java`

> Stream 4's registrations: the biome, the music event, a tuff copy where no family mod has tuff (Rule 1: Caves &amp;
> Cliffs owns it, Tricky Trials copies it), Bounce in mineshaft chests, and the world generator.
>
> <p>Stream 2's blocks are found by name ({@link #block}); without them (sulfur off) nothing generates.

### `SulfurCavesGen`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurCavesGen.java`

> The sulfur caves in newly generated chunks, over the 16x16 columns of a chunk's population window, in 26.2's order:
> <ol>
>   <li><b>Bands</b> ({@code overworld/sulfur_cave_bands}, first in the underground material rule): by the
>       {@code sulfur_cave_gradient} noise, cinnabar from -0.4 to -0.1, sulfur from 0 to 0.4, cinnabar from 0.4 up,
>       stone between. 26.2 lays them before any feature, so its ores, stone blobs and dirt never land in them; here
>       they come after 1.12's (or the 1.18 terrain's) features, so they also take the stone, deepslate, tuff, dirt,
>       gravel and ores those put there ({@link SulfurCaves#bandReplaceable}).</li>
>   <li>Lakes step: {@code rooted_sulfur_spring}, then {@code sulfur_pool} ({@link Features}).</li>
>   <li>Underground decoration: {@code sulfur_spike_cluster}, then {@code sulfur_spike}.</li>
> </ol>
> The other features 26.2 lists for the biome are vanilla's everywhere (ores, geodes, lava lakes, springs, glow
> lichen), which 1.12 or the family's backports already place.
>
> <p>Writes stay inside the chunk and the three around its population window, which 1.12 guarantees are generated: a
> try that would reach further (a spike thrown near or past the window's edge, the outermost tuff of a large spring)
> waits in Core's {@code DeferredPlacement} until the chunks there are ready ({@link Deferred}).
>
> <p>Each column of the window that is in the sulfur caves is registered with Core's {@code UndergroundBiomes}.

### `SulfurSpawns`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurSpawns.java`

> Inside the sulfur caves, the biome's spawns replace the column's (26.3: sulfur cubes, creepers, skeletons, slimes,
> cave spiders instead of spiders, zombies, endermen, witches, zombie villagers; bats as ambient), and each player is
> told whether they are inside (music and fog, {@link SulfurNet}).

无类级注释：`SulfurNet`

## com.canoestudio.retrofuturegamedrops.sulfurcaves.client

### `SulfurCavesClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/client/SulfurCavesClient.java`

> The sulfur caves on the client: 26.2's music ({@code music.overworld.sulfur_caves}, 12000-24000 ticks apart, as
> every biome's) where 1.12.2 would play the game music, and its fog color {@code #8cb831} (under water
> {@code #17543c}) at the brightness 1.12.2 gives its own fog there, eased in and out over a second.

## com.canoestudio.retrofuturegamedrops.sulfurcube

### `Archetype`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/Archetype.java`

> 26.3's twelve sulfur cube archetypes and 26.4's cold one ({@code data/minecraft/sulfur_cube_archetype/*.json}): what a cube becomes while it
> holds a block. The values are the attribute modifiers' results on a cube's base values, already clamped as 26.3's
> attribute ranges clamp them: knockback resistance to -2..1 (26.x lowered its minimum, so -1 doubles knockback and -2
> triples it), explosion knockback resistance and bounciness to 0-1.
>
> <p>Friction and air drag work as 26.3's {@code LivingEntity.computeModifiedFriction}: a block's (or the air's) loss
> of speed per tick is multiplied by the modifier, so 0 keeps all speed and 2 doubles the loss.

### `ArchetypeItems`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/ArchetypeItems.java`

> Which items a sulfur cube swallows and what each makes it: 26.3's {@code #sulfur_cube_archetype/*} item tags
> ({@code #sulfur_cube_swallowable} is their union), read once after every mod has registered.
>
> <p>Each 26.3 name resolves to 1.12.2's item and metadata where 1.12.2 has the block (the flattening's old names);
> otherwise to the block of that name from this mod or another family mod, when that mod is installed (Rule 2), and
> to nothing when none is. Item tags become 1.12.2's ore dictionary names or 1.12.2's colored blocks.
>
> <p>Other mods add blocks to a 26.3 tag; a 1.12.2 mod lists its blocks in the ore dictionary instead. So each list also
> takes the ore dictionary names of the blocks it names (stone, cobblestone, blockIron, oreGold, blockWool, ...), and
> the {@code sulfurCube.extraBlocks} setting adds any other block, as a data pack would.

### `EntitySulfurCube`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/EntitySulfurCube.java`

> The sulfur cube (26.2; 26.3's {@code SulfurCube} and {@code AbstractCubeMob}).
>
> <p>An ageable cube mob: adults are size 2 (8 health, 0.98 blocks), babies size 1 (4 health). It hops like a slime,
> follows a player holding something it can swallow (a baby: a slimeball), and hops to dropped blocks it can swallow.
> A swallowed block (26.3's body slot; here a synced stack) stops its AI until it is sheared off, gives it its
> archetype's physics, knockback and sounds, and makes it immune to the damage of
> {@code #sulfur_cube_with_block_immune_to} (falls, players, mobs, projectiles, explosions...). A cube that holds TNT
> is primed by fire, flint and steel, fire charges, redstone and explosions. Adults split into two babies on death;
> babies grow up on slimeballs. Adults go into a bucket.

### `HotCubeDamage`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/HotCubeDamage.java`

> 26.2's {@code sulfur_cube_hot} damage, as the hot archetype deals it on contact (26.3's
> {@code SulfurCube.applyContactDamage}, {@code attribute_to_source} false: the cube is the source only when it hurts a
> player). The damage type's tags, for 1.12.2:
> <ul>
> <li>{@code is_fire}: fire damage, so fire-immune mobs (blazes, wither skeletons, ...) and Fire Resistance take none,
> and Fire Protection reduces it;</li>
> <li>{@code bypasses_shield}: no damage location, so 1.12.2's shield check never blocks it (armor still counts, as
> {@code bypasses_armor} does not hold it);</li>
> <li>{@code no_knockback}, {@code no_wolf_retaliation}: no attacker is handed to the victim, so it is not knocked
> back and a tamed wolf does not turn on the cube;</li>
> <li>{@code burn_from_stepping}: Frost Walker boots make their wearer immune (26.2's Frost Walker
> {@code damage_immunity}), as they do on 1.12.2's magma blocks;</li>
> <li>{@code panic_environmental_causes}: a mob that panics (one with 1.12.2's {@link EntityAIPanic}) runs off, as
> 26.2's {@code PanicGoal} does.</li>
> </ul>
> The damage type's {@code scaling} ({@code when_caused_by_living_non_player}) scales a player's damage with
> difficulty, as an {@link EntityDamageSource} from the cube does; its exhaustion, 0.1, is 1.12.2's default.

### `ItemSulfurCubeBucket`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/ItemSulfurCubeBucket.java`

> The bucket of sulfur cube (26.2): an adult cube scooped up with an empty bucket, placed again on a block. It keeps
> what 26.3's {@code Bucketable} keeps (name, health, flags), its age and the block it holds, which the tooltip names.

### `SulfurCubes`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/SulfurCubes.java`

> Stream 3 (26.2): the sulfur cube, its bucket, sounds, spawning and the advancement <i>Uh Oh</i>. Everything is
> registered from here, behind {@code sulfurCube.enabled}.
>
> <h2>Spawning</h2>
> 26.3 spawns sulfur cubes only in the sulfur caves (monster category, weight 100, groups of 2-4, at any light). The
> caves are stream 4's; a cube may spawn where the biome is {@code retrofuturegamedrops:sulfur_caves}, or underground
> on sulfur, cinnabar or potent sulfur, which only the sulfur caves generate.
>
> <h2>Blocks it swallows</h2>
> {@link ArchetypeItems}: 1.12.2's blocks, stream 2's sulfur and cinnabar, and the blocks of other family mods
> by name when they are installed (Rule 2).

## com.canoestudio.retrofuturegamedrops.sulfurcube.client

### `HeldBlockPose`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/client/HeldBlockPose.java`

> Where the sulfur cube's held block sits. 26.3's {@code SulfurCubeInnerLayer} translates by (-0.5, -0.518, -0.5) and
> draws the block, so it is centered in the gel. 1.12.2's {@code BlockModelRenderer.renderModelBrightness} first
> rotates 90 degrees about Y around the current origin (and never rotates back), which moves a block drawn from that
> corner one whole block sideways. Like 1.12.2's {@code RenderTNTPrimed}, rotate -90 first and translate to the
> matching corner (z +0.5), so the two rotations cancel and the block lands where 26.3 puts it.
>
> <p>No client classes here, so the self-test can check the math on a dedicated server.

### `ModelSulfurCube`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/client/ModelSulfurCube.java`

> 26.3's {@code SulfurCubeModel} and {@code SmallSulfurCubeModel}: one centered box. The adult's outer gel is 18
> pixels and its inner core 16 (a 128 texture); the baby's are 10 and 8 (a 64 texture).

### `RenderSulfurCube`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/client/RenderSulfurCube.java`

> 26.3's {@code SulfurCubeRenderer} and {@code SulfurCubeInnerLayer}: the translucent outer gel around either the
> inner core or the block the cube holds; squish while it hops (not while it holds a block), TNT's swell and flash
> while primed. A skull (only ever there by command: 26.3's tags list none) is drawn as 26.3 draws it, by its custom
> head layer.

无类级注释：`SulfurCubeClient`

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturegamedrops/ModConfig.java`

- **L410-L410** [Javadoc] → `public static final class EventHandler`
  > Saves edits made in the in-game config screen.

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturegamedrops/PatchCheck.java`

- **L16-L16** [Javadoc] → `public static List<String> targets(boolean client)`
  > Every class a transformer of this mod patches on the given side (OptiFine's classes left out).
- **L25-L25** [Javadoc] → `static void runIfAsked()`
  > Runs the check when the property asks for it (Core's {@code PatchCheck.verifyPatchedClasses}).

### `RetroFutureGameDrops`

`src/main/java/com/canoestudio/retrofuturegamedrops/RetroFutureGameDrops.java`

- **L26-L26** [Javadoc] → `public static final String MOD_NAME`
  > From gradle.properties' mod_name, the one place the display name is written.
- **L32-L35** [Javadoc] → `public static final BiomeWeights BIOME_WEIGHTS`
  > How often each of this mod's biomes generates: its lines in Backport Core's one {@code biomes.weights} list
  > (Core 1.6.0), set on Core's Biome Weights page. Core read this mod's own list, from before, across once.
- **L114-L119** [Javadoc] → `public void serverStarted(FMLServerStartedEvent event)`
  > Runs the release-jar patch check when asked ({@code tools/release/boot-server.sh}), then starts the headless
  > self-test when a test build asks for one ({@code -Pselftest=<stream>}).
  >
  > <p>The self-test is reached by name, so a release jar - which has no test classes - never links against it.

### `ChangesTransformer`

`src/main/java/com/canoestudio/retrofuturegamedrops/asm/ChangesTransformer.java`

- **L28-L28** [Javadoc] → `static final String[] TARGETS`
  > For PatchCheck: every class patched here (all on both sides).
- **L31-L31** [Javadoc] → `public static volatile boolean appliedP1`
  > Set once each patch is applied; the self-test reads them.

### `LootOriginTransformer`

`src/main/java/com/canoestudio/retrofuturegamedrops/asm/LootOriginTransformer.java`

- **L19-L19** [Javadoc] → `public static volatile boolean appliedP6`
  > Set once the patch is applied; the self-test reads it.

### `RetroFutureGameDropsPlugin`

`src/main/java/com/canoestudio/retrofuturegamedrops/asm/RetroFutureGameDropsPlugin.java`

- **L19-L19** [Javadoc] → `public String[] getASMTransformerClass()`
  > Every transformer, in the order they run.
- **L32-L32** [Javadoc] → `public static String[] serverTargets()`
  > The classes the transformers patch on both sides, for {@code PatchCheck}: each transformer's TARGETS.
- **L41-L41** [Javadoc] → `public static String[] clientTargets()`
  > The classes patched only on the client, for {@code PatchCheck}.

### `AgeLock`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/AgeLock.java`

- **L41-L41** [Javadoc] → `private static final String HELD_AGE`
  > The age a baby is held at, recorded the first tick it is held (26.1: babies of undead horses keep theirs).
- **L46-L46** [Javadoc] → `private static final Map<Entity, Long> LAST_USE`
  > Mob -> world time of its last use, for the cooldown.
- **L58-L58** [Javadoc] → `public static boolean lockable(Entity entity)`
  > @return true for a mob the lock knows: an {@link EntityAgeable} or an {@link AgeLockable}
- **L63-L63** [Javadoc] → `public static boolean isBaby(EntityLiving mob)`
  > @return whether a {@link #lockable} mob is a baby
- **L68-L68** [Javadoc] → `static int age(EntityLiving mob)`
  > @return a {@link #lockable} mob's age, in its own terms
- **L81-L81** [Javadoc] → `public static int startAge(EntityLiving mob)`
  > @return the age a {@link #lockable} mob's babies start at (26.3's {@code getBabyStartAge})
- **L86-L86** [Javadoc] → `public static boolean cannotBeLocked(Entity entity)`
  > @return true for mobs 26.3 lists in {@code cannot_be_age_locked}
- **L95-L95** [Javadoc] → `static boolean held(EntityLiving mob)`
  > @return true while this baby's age must not move
- **L100-L100** [Javadoc] → `public static void toggle(EntityLiving mob, EntityPlayer player, ItemStack stack)`
  > Toggles the lock, as a golden dandelion does. Server side.
- **L159-L159** [Javadoc] → `public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event)`
  > Fired before {@code onLivingUpdate} adds one to the age: the age is set one lower so it stays put.
- **L180-L180** [Javadoc] → `public static void onJoin(EntityJoinWorldEvent event)`
  > Skeleton and zombie horses lose 1.12.2's panic task (26.1: they no longer panic when hurt).
- **L201-L201** [Javadoc] → `public static void onStartTracking(PlayerEvent.StartTracking event)`
  > A player who starts seeing a locked baby learns it is locked (its client refuses food the same way).

### `BabiesContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/BabiesContent.java`

- **L45-L45** [Javadoc] → `static final Map<String, SoundEvent> SOUNDS`
  > Our sound events, by vanilla event name (such as {@code entity.pig_mini.ambient}).
- **L48-L48** [Javadoc] → `static final List<String> SOUND_NAMES`
  > Every sound event this stream adds, in 26.3's names.
- **L81-L81** [Javadoc] → `public static SoundEvent sound(String name)`
  > @return our sound event for a 26.3 event name, or null when the stream is off
- **L143-L143** [Javadoc] → `private static Ingredient metalNuggets()`
  > 26.3's {@code #minecraft:metal_nuggets}: copper, iron and gold nuggets, any mod's, by ore name.
- **L163-L163** [Javadoc] → `public static void onLootTable(LootTableLoadEvent event)`
  > 26.1 took the name tag out of the woodland mansion's chests.
- **L177-L177** [Javadoc] → `/** * Pre-init, both sides: hands Core this stream's switch for 26.1's baby models * (`
  > From init: the wandering trader's two trades (read by Village &amp; Pillage, if installed).
- **L178-L181** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides: hands Core this stream's switch for 26.1's baby models
  > ({@code VanillaRevisions.babyModels()}), which the other backports' baby renderers read too.

### `BlockGoldenDandelion`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/BlockGoldenDandelion.java`

- **L12-L12** [Javadoc] → `private static final AxisAlignedBB AABB`
  > 1.12.2's flower outline, the same as 26.3's {@code Block.column(6, 0, 10)}.

### `BlockPottedGoldenDandelion`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/BlockPottedGoldenDandelion.java`

- **L41-L41** [Javadoc] → `private static final Map<Item, BlockPottedGoldenDandelion> BY_PLANT`
  > plant item -> its potted block
- **L51-L51** [Javadoc] → `BlockPottedGoldenDandelion setPlant(Item plant)`
  > Links this pot with its plant's item; call once the item exists.
- **L137-L137** [Javadoc] → `public static final class Events`
  > Putting our plants into vanilla's empty pot.

### `SoundVariants`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/SoundVariants.java`

- **L52-L52** [Javadoc] → `private static boolean eggHatching`
  > True while a thrown egg hatches its chickens (the rest of this server tick).
- **L61-L61** [Javadoc] → `static String[] variantsOf(Entity e)`
  > @return the variant names of a mob with sound variants, or null
- **L78-L78** [Javadoc] → `static boolean isCat(Entity e)`
  > Village &amp; Pillage's cat, or an ocelot (1.12.2's cat once tamed).
- **L83-L83** [Javadoc] → `public static String variant(Entity e)`
  > @return this mob's variant, {@code classic} until one is chosen
- **L149-L152** [Javadoc] → `static String replacement(Entity e, String path)`
  > @param path a 1.12.2 sound event's path, such as {@code entity.pig.ambient}
  > @return the 26.3 event this mob plays instead, or null to keep it
- **L193-L196** [Javadoc] → `private static String pick(String path, String prefix, boolean baby, String babySet, String variant, String... calls)`
  > Pigs and chickens: a baby plays its baby set (steps included); an adult of a non-classic variant plays the
  > variant's sound for the named calls and keeps the classic step.
- **L215-L215** [Javadoc] → `public static void onFeed(PlayerInteractEvent.EntityInteract event)`
  > {@code Pig.playEatingSound}: a fed pig, when 26.3's {@code Animal.mobInteract} would feed it.

### `Trumpet`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/Trumpet.java`

- **L27-L27** [Javadoc] → `public static int stage(Block below)`
  > @return 0-3, the copper stage of a block that gives the trumpet, or -1
- **L44-L44** [Javadoc] → `static boolean trumpetShape(String path)`
  > 26.3's trumpet blocks, by the unaffected form's name: every mod in the family names them as vanilla does.

### `BabiesClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/BabiesClient.java`

- **L25-L25** [Javadoc] → `public final class BabiesClient`
  > Client side of stream 1: item models, the age lock's particles, and (with the switch on) the baby models.
- **L31-L31** [Javadoc] → `private static final Map<Integer, Integer> TIMERS`
  > Entity id -> ticks of particles left (26.3's {@code ageLockParticleTimer}, 40 ticks, one every 2).
- **L53-L53** [Javadoc] → `public static void ageLock(final int entityId, final boolean locked, final boolean particles)`
  > From {@code AgeLockMessage}, on the network thread.
- **L77-L77** [Javadoc] → `public static void tick(TickEvent.ClientTickEvent event)`
  > {@code AgeableMob.makeAgeLockedParticle}: every other tick, one particle above the mob.

### `BabyRenderers`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/BabyRenderers.java`

- **L92-L92** [Javadoc] → `static final String TT_COW`
  > Tricky Trials' renderers for its farm animal variants (no compile dependency: named, and asked by reflection).
- **L97-L97** [Javadoc] → `static final String[] FARM_VARIANTS`
  > 26.3's farm animal variants, in Tricky Trials' {@code FarmVariant} order.
- **L106-L109** [Javadoc] → `static <T extends Entity> BabyRender.Texture<T> farm(Map<Class<? extends Entity>, Render<? extends Entity>> map, Class<? extends Entity> cls, String ttRenderer, final String mob)`
  > A calf's, piglet's or chick's texture: its Tricky Trials variant's baby texture when Tricky Trials draws that
  > animal's variants, else the temperate one (1.12.2's one look, as the adult then has).
- **L140-L140** [Javadoc] → `static int ttVariantIndex(Entity entity)`
  > Tricky Trials' variant of the animal as an index into {@link #FARM_VARIANTS}; temperate if unknown.
- **L173-L173** [Javadoc] → `public static void install()`
  > From client post-init (by reflection from the mod class): wraps vanilla's renderers.
- **L226-L229** [Javadoc] → `private static void rabbits(RenderManager rm, Map<Class<? extends Entity>, Render<? extends Entity>> map)`
  > 26.3's {@code RabbitRenderer}: the baby (with the babies) and 26.1's adult, which has its own switch,
  > {@code babies.adultRabbit}, read each frame.
- **L259-L259** [Javadoc] → `public static boolean adultRabbits()`
  > 26.1's adult rabbit: Core's textures at 26.1 or newer and {@code babies.enabled && babies.adultRabbit}.
- **L264-L267** [Javadoc] → `static boolean hasOtherLayers(RenderLivingBase<?> vanilla)`
  > Whether another mod has added a layer to vanilla's rabbit renderer (which has none of its own). Such a layer
  > is drawn for 1.12.2's model, so vanilla's renderer keeps drawing adults and the layer stays right.
- **L436-L436** [Javadoc] → `private static BabyRender<EntityZombie> zombie(RenderManager rm, BabyHumanoidModel model, boolean piglin, ResourceLocation texture, float headY, float skullY, float headScale, float layerScale)`
  > AbstractZombieRenderer / HumanoidMobRenderer: armor, head item, held items; 0.5 shadow.
- **L460-L460** [Javadoc] → `private static <T extends EntityLiving> void wrap(Map<Class<? extends Entity>, Render<? extends Entity>> map, Class<? extends T> cls, Class<?> vanillaClass, BabyRender<? extends T> baby)`
  > Wraps a class's renderer if it is still vanilla's own.
- **L466-L466** [Javadoc] → `private static <T extends EntityLiving> void wrap(Map<Class<? extends Entity>, Render<? extends Entity>> map, Class<? extends T> cls, Class<?> vanillaClass, String familyClass, BabyRender<? extends T> baby)`
  > Wraps a class's renderer if it is vanilla's own, or the named family renderer this baby renderer knows.

### `AdultRabbitAnimation`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/AdultRabbitAnimation.java`

- **L11-L11** [Javadoc] → `public final class AdultRabbitAnimation`
  > 26.3's {@code RabbitAnimation} (the adult's), transcribed from the jar: the hop and the idle head tilt.

### `AdultRabbitModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/AdultRabbitModel.java`

- **L9-L9** [Javadoc] → `public final class AdultRabbitModel extends RabbitModel`
  > 26.3's {@code AdultRabbitModel} (26.1's adult rabbit): {@link RabbitModel} with the adult's mesh and animations.

### `BabyChickenModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyChickenModel.java`

- **L13-L13** [Javadoc] → `public final class BabyChickenModel extends BabyModel<EntityChicken>`
  > 26.3's {@code BabyChickenModel} with {@code ChickenModel.setupAnim}. The head is part of the body.

### `BabyHumanoidModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyHumanoidModel.java`

- **L68-L68** [Javadoc] → `public static BabyHumanoidModel armor(EntityEquipmentSlot slot, boolean piglin)`
  > {@code HumanoidModel.createBabyArmorMeshSet}: the model for one slot, humanoid or piglin.
- **L107-L107** [Javadoc] → `static LayerDefinition createZombieLayer(CubeDeformation g)`
  > 26.3's {@code BabyZombieModel.createBodyLayer} (zombie and husk).
- **L130-L130** [Javadoc] → `static LayerDefinition createZombieVillagerLayer()`
  > 26.3's {@code BabyZombieVillagerModel.createBodyLayer}.
- **L161-L161** [Javadoc] → `static LayerDefinition createPiglinLayer()`
  > 26.3's {@code BabyPiglinModel.createBodyLayer}, which {@code BabyZombifiedPiglinModel} uses.
- **L190-L190** [Javadoc] → `private static MeshDefinition createBabyArmorMesh(CubeDeformation g, PartPose armOffset)`
  > 26.3's {@code HumanoidModel.createBabyArmorMesh}, part names as the jar has them.
- **L288-L288** [Javadoc] → `private static void poseArm(ModelPart arm, boolean holding)`
  > {@code ArmPose.EMPTY} or {@code ArmPose.ITEM}.
- **L296-L296** [Javadoc] → `private void setupAttackAnimation(EntityZombie e, EnumHandSide mainArm)`
  > {@code HumanoidModel.setupAttackAnimation} (a plain swing), then {@code AnimationUtils.animateZombieArms}.

### `BabyLlamaModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyLlamaModel.java`

- **L14-L14** [Javadoc] → `public final class BabyLlamaModel extends BabyModel<EntityLlama>`
  > 26.3's {@code BabyLlamaModel} with {@code LlamaModel.setupAnim}. Babies never show chests.

### `BabyPolarBearModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyPolarBearModel.java`

- **L5-L5** [Javadoc] → `public final class BabyPolarBearModel extends BabyQuadrupedModel<EntityPolarBear>`
  > 26.3's {@code BabyPolarBearModel} with {@code PolarBearModel.setupAnim} (standing up).

### `BabyQuadrupedModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyQuadrupedModel.java`

- **L14-L14** [Javadoc] → `public class BabyQuadrupedModel<T extends EntityLivingBase> extends BabyModel<T>`
  > 26.3's {@code QuadrupedModel} for its baby layers: head, body and four legs.
- **L39-L39** [Javadoc] → `public static LayerDefinition cow()`
  > 26.3's {@code BabyCowModel.createBodyLayer} (cow and mooshroom).
- **L63-L63** [Javadoc] → `public static LayerDefinition pig()`
  > 26.3's {@code BabyPigModel.createBodyLayer(CubeDeformation.NONE)}.
- **L90-L90** [Javadoc] → `public static LayerDefinition sheep()`
  > 26.3's {@code BabySheepModel.createBodyLayer}, also its wool layer's geometry.
- **L109-L109** [Javadoc] → `public static LayerDefinition polarBear()`
  > 26.3's {@code BabyPolarBearModel.createBodyLayer}.

### `BabyRabbitAnimation`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyRabbitAnimation.java`

- **L11-L11** [Javadoc] → `public final class BabyRabbitAnimation`
  > 26.3's {@code BabyRabbitAnimation}, transcribed from the jar: the hop and the idle head tilt.

### `BabyRabbitModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyRabbitModel.java`

- **L9-L9** [Javadoc] → `public final class BabyRabbitModel extends RabbitModel`
  > 26.3's {@code BabyRabbitModel}: {@link RabbitModel} with the baby's mesh and animations.

### `BabySheepModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabySheepModel.java`

- **L5-L5** [Javadoc] → `public final class BabySheepModel extends BabyQuadrupedModel<EntitySheep>`
  > 26.3's {@code BabySheepModel} with {@code SheepModel.setupAnim} (grazing head). Body and wool layers alike.

### `BabyVillagerModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyVillagerModel.java`

- **L15-L15** [Javadoc] → `public final class BabyVillagerModel extends BabyModel<EntityVillager> implements HeadedModel`
  > 26.3's {@code BabyVillagerModel} with {@code VillagerModel.setupAnim}. 1.12's villagers are never unhappy.

### `BabyWolfModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/BabyWolfModel.java`

- **L14-L14** [Javadoc] → `public final class BabyWolfModel extends BabyModel<EntityWolf>`
  > 26.3's {@code BabyWolfModel} with {@code WolfModel.setupAnim}: tail wag, sitting, begging tilt, shaking dry.

### `RabbitModel`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/model/RabbitModel.java`

- **L25-L25** [Javadoc] → `public static final class States`
  > A rabbit's client animation state ({@code Rabbit}'s fields).
- **L29-L29** [Javadoc] → `public int idleAnimationTimeout`
  > {@code Rabbit.idleAnimationTimeout}, which starts at {@code random.nextInt(40) + 180}.
- **L52-L52** [Javadoc] → `public static States states(EntityRabbit e)`
  > The rabbit's animation states, as last ticked (for the self-test's scenes).
- **L62-L62** [Javadoc] → `public static States tick(EntityRabbit e)`
  > {@code Rabbit.setupAnimationStates}, from the client's {@code baseTick}.

### `BabyArmorLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyArmorLayer.java`

- **L35-L35** [Javadoc] → `private static boolean isVanilla(ItemArmor armor)`
  > Vanilla armor in vanilla materials, whose baby textures 26.3 has.
- **L47-L47** [Javadoc] → `public static boolean isSupported(EntityLivingBase entity)`
  > False when the entity wears armor this layer can't draw as 26.3 does (modded armor).

### `BabyHeadLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyHeadLayer.java`

- **L35-L38** [Javadoc] → `public BabyHeadLayer(HeadedModel model, float yOffset, float skullYOffset, float horizontalScale, float headLayerScale)`
  > {@code CustomHeadLayer.Transforms}: (0, 0, 1) by default, villagers (-0.1171875, -0.07421875, 1); and the
  > model's {@code getCustomHeadLayerScale}.
- **L80-L80** [Javadoc] → `private static GameProfile profile(ItemStack stack)`
  > The skull owner, as 1.12's {@code LayerCustomHead} resolves it.

### `BabyHeldItemLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyHeldItemLayer.java`

- **L13-L13** [Javadoc] → `public final class BabyHeldItemLayer implements LayerRenderer<EntityLivingBase>`
  > 26.3's {@code ItemInHandLayer} for babies: items at the hand with the baby offset (0, 1, -4.5)/16.

### `BabyRender`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyRender.java`

- **L13-L13** [Javadoc] → `public interface Texture<T>`
  > Chooses a baby's texture.
- **L20-L22** [Javadoc] → `public BabyRender(RenderManager manager, ModelBase model, float shadow, Texture<T> texture)`
  > @param shadow 26.3's shadow radius for the adult; 1.12 halves it for children as 26.3 does
- **L28-L28** [Javadoc] → `public static ResourceLocation tex(String path)`
  > @return {@code retrofuturegamedrops:textures/entity/<path>.png}
- **L42-L42** [Javadoc] → `public boolean handles(T entity)`
  > Whether this renderer can draw the entity as 26.3 does; otherwise vanilla's draws it.

### `BabyWrapper`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/BabyWrapper.java`

- **L26-L26** [Javadoc] → `public BabyWrapper(Render<T> vanilla, BabyRender<T> baby, BabyRender<T> adult)`
  > @param adult 26.1's adult renderer, or null to leave adults to vanilla's

### `OverlayLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/babies/client/render/OverlayLayer.java`

- **L12-L12** [Javadoc] → `public interface Overlay<T>`
  > The overlay's texture and tint for an entity, or null for none.
- **L14-L14** [Javadoc] → `ResourceLocation texture(T entity)`
  > @return the texture, or null to draw nothing
- **L17-L17** [Javadoc] → `float[] color(T entity, float partialTicks)`
  > @return red, green, blue
- **L35-L35** [Javadoc] → `public static <T extends EntityLivingBase> Overlay<T> plain(final ResourceLocation texture)`
  > An untinted overlay.

### `AbandonedCampStructure`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/AbandonedCampStructure.java`

- **L32-L32** [Javadoc] → `public static final class Choice`
  > What starts in a chunk: the variant and its stub.
- **L45-L45** [Javadoc] → `static IntBinaryOperator surface(World world)`
  > {@code getFirstFreeHeight(x, z, WORLD_SURFACE_WG)} of the world's terrain, without loading chunks.
- **L58-L61** [Javadoc] → `public static Choice choose(World world, int chunkX, int chunkZ)`
  > 26.3's choice for a candidate chunk (whatever the grid says), or null where none of the 18 starts.
  > Loads nothing.
- **L101-L101** [Javadoc] → `public static boolean possible(CampSettings.Variant v)`
  > @return true if some biome of this world (a registered biome, or a terrain mod's own) is the variant's
- **L116-L116** [Javadoc] → `public static List<CampPiece> layout(World world, int chunkX, int chunkZ)`
  > The pieces of the camp starting in this chunk, start piece first; empty where none starts.
- **L130-L130** [Javadoc] → `private boolean building`
  > True while this places starts (iterating its start map), during which a new chunk must not add to the map.
- **L143-L143** [Javadoc] → `private static final int REACH_CHUNKS`
  > How far, in chunks, a start's pieces and the terrain's 12-block reach around them go from its start chunk.
- **L146-L146** [Javadoc] → `public void startsNear(World world, int cx, int cz, Consumer<StructureStart> out)`
  > Backport Core's terrain adaptation planner ({@code beard_thin}). Loads no chunks.
- **L191-L191** [Javadoc] → `public Start()`
  > For loading.
- **L209-L209** [Javadoc] → `public List<StructureComponent> pieces()`
  > @return the pieces, start piece first

### `CampBees`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampBees.java`

- **L28-L28** [Javadoc] → `private static final EnumFacing[] SIDES`
  > 26.3's {@code SPAWN_DIRECTIONS}: the horizontal directions but north, in {@code Direction.Plane} order.
- **L30-L30** [Javadoc] → `private static final int REACH`
  > The box a camp tree can fill, around its sapling spot: a fancy oak's branches, a tall birch's top.
- **L34-L34** [Javadoc] → `static final String[] FEATURES`
  > The camps' {@code _bees} trees.
- **L41-L41** [Javadoc] → `static final class Placer implements JigsawPools.FeaturePlacer`
  > A tree placer with 26.3's {@code BeehiveDecorator} after it.
- **L57-L60** [Javadoc] → `static void postInit()`
  > Post-init: the nest goes on whichever tree places a {@code _bees} feature, ours or the one a sibling registered
  > later (Trails &amp; Tales' {@code cherry_bees_005}, its cherry without a nest).
- **L70-L70** [Javadoc] → `public static float probability(String feature)`
  > @return the {@code _bees_<digits>} feature's probability (0.05 for {@code _005}), or 0 for any other tree
- **L83-L83** [Javadoc] → `public static void grow(World world, BlockPos pos, Random random, float probability, Runnable grow)`
  > Grows a tree with {@code grow} and then decorates it as a {@code BeehiveDecorator(probability)}.
- **L108-L108** [Javadoc] → `public static boolean decorate(World world, Random random, float probability, List<BlockPos> logs, List<BlockPos> leaves)`
  > 26.3's {@code BeehiveDecorator.place}, the tree's logs and leaves in any order.
- **L148-L148** [Javadoc] → `public static IBlockState nest()`
  > The bee nest facing south, or null when no installed mod has one.
- **L159-L159** [Javadoc] → `static void fill(World world, Random random, BlockPos at)`
  > 2-3 bees in the nest's saved {@code Bees}, as 26.3's {@code storeBee(Occupant.create(random.nextInt(599)))}.

### `CampBiomes`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampBiomes.java`

- **L19-L19** [Javadoc] → `static String at(World world, BlockPos pos)`
  > @return today's id ({@code minecraft:forest}) at the block, or null
- **L30-L33** [Javadoc] → `static boolean column(World world, int x, int z, java.util.Set<String> biomes)`
  > {@code couldStructureExistInColumn}: some quart of the column has one of the biomes. Without 3D biomes the column
  > has its one biome.

### `CampLayout`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampLayout.java`

- **L21-L21** [Javadoc] → `public static final class Stub`
  > {@code Structure.GenerationStub}: where the biome is checked, and the start piece.
- **L23-L23** [Javadoc] → `public final BlockPos position`
  > The start piece's middle at the start's height.
- **L33-L41** [Javadoc] → `public static Stub stub(CampSettings.Variant v, int chunkX, int chunkZ, Random random, IntBinaryOperator surface, @Nullable java.util.function.BiPredicate<Integer, Integer> column)`
  > {@code JigsawStructure.findGenerationPoint} up to the stub. Draws from {@code random} exactly as 26.3 does.
  >
  > @param random  {@code StructureRandoms.start(seed, chunkX, chunkZ)}, today's {@code makeRandom}
  > @param surface {@code getFirstFreeHeight(x, z, WORLD_SURFACE_WG)}
  > @param column  {@code couldStructureExistInColumn} at the start piece's middle, asked before the ground is; null
  >                for every column
  > @return null where 26.3 has no start
- **L69-L74** [Javadoc] → `public static List<CampPiece> assemble(CampSettings.Variant v, Stub stub, Random random, int minY, int maxY)`
  > The children of a stub made from {@code random}, the start piece first: Backport Core's {@link ModernJigsaw}
  > with 26.3's rules (priorities, nameless features, the expansion hack as the structure says).
  >
  > @param minY the world's lowest block; @param maxY its highest

### `CampLoot`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampLoot.java`

- **L40-L40** [Javadoc] → `static final Map<ResourceLocation, String> OURS`
  > Our 1.12.2 table names to 26.3's paths.
- **L42-L42** [Javadoc] → `public static volatile BlockPos lastOrigin`
  > For the self-test: the origin of the last container roll.
- **L64-L64** [Javadoc] → `static final class Modern extends LootEntry`
  > One entry that adds a whole roll of a 26.3 table.
- **L90-L90** [Javadoc] → `public static List<ItemStack> roll(World world, @Nullable BlockPos origin, String path, Random random)`
  > @return a roll of the 26.3 table at {@code path} ({@code chests/abandoned_camp_common_chest})
- **L207-L207** [Javadoc] → `static boolean condition(@Nullable JsonElement c, World world, @Nullable BlockPos origin)`
  > 26.3's {@code inverted} and {@code location_check} (biomes) conditions.
- **L252-L256** [Javadoc] → `public static ItemStack stack(String name)`
  > Today's item name to a stack of one: our own item (the explorer maps, the soft blocks stream's cushions and
  > straw beds), the family owner's (Backport Core's item ownership), then 1.12.2's item and metadata under today's
  > name (Backport Core's {@code ModernItems}: {@code cobweb} is {@code web}); EMPTY when there is none.

### `CampPiece`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampPiece.java`

- **L36-L36** [Javadoc] → `private int[] junctions`
  > 26.3's {@code JigsawJunction}s: source x, source ground y, source z, three ints each.
- **L39-L39** [Javadoc] → `public CampPiece()`
  > For loading.
- **L56-L56** [Javadoc] → `static final ResourceLocation CUSHION`
  > 26.3's cushion entity, the camps' only entity, by the soft blocks stream's name.
- **L92-L92** [Javadoc] → `public static void clearGrowth(World world, BlockPos pos)`
  > A tree's or plant's block where the template has air: taken out (Core then takes the tree's cut-off leaves).
- **L104-L108** [Javadoc] → `private static void wholeBeds(World world, StructureBoundingBox area)`
  > A straw bed half built here gets its other half now, also where that half is in the next chunk (which exists:
  > 1.12.2 populates a chunk only once its neighbors exist). Otherwise anything placed beside the lone half before
  > the next chunk builds its part tells it its other half is gone, and it breaks.
- **L128-L128** [Javadoc] → `static final int FILL_DEPTH`
  > How far down the ground is filled under a camp's floor (26.3's beard reaches 12 blocks).
- **L131-L134** [Javadoc] → `private static void groundBelow(World world, StructureBoundingBox area)`
  > Fills the gap between a camp piece's bottom layer and the ground under it with the biome's filler, as 26.3's
  > beard gives it ground to stand on: only under columns where the piece has a block at its bottom.
- **L155-L155** [Javadoc] → `private static boolean open(World world, BlockPos pos)`
  > Air, liquid, or a plant, leaf or anything a block may replace: not ground.
- **L163-L163** [Javadoc] → `private static IBlockState filler(World world, BlockPos pos)`
  > The biome's filler (dirt in most), sandstone for sand: nothing under a camp may fall.

### `CampSettings`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampSettings.java`

- **L22-L22** [Javadoc] → `public static final class Variant`
  > One of the set's structures: {@code minecraft:abandoned_camp_<variant>}.
- **L24-L24** [Javadoc] → `public final String id`
  > Today's id, {@code minecraft:abandoned_camp_forest}.
- **L26-L26** [Javadoc] → `public final String name`
  > The part after {@code abandoned_camp_}: {@code forest}.
- **L35-L35** [Javadoc] → `public final Set<String> biomes`
  > Today's biome ids, {@code minecraft:forest}.
- **L60-L60** [Javadoc] → `public final List<Variant> variants`
  > The set's structures in the file's order (today's selection order).
- **L94-L94** [Javadoc] → `public Variant variant(String id)`
  > @return the variant of this id ({@code minecraft:} optional), or null
- **L106-L106** [Javadoc] → `public static List<String> structureTag(String idOrTag)`
  > @return the ids of a structure tag ({@code #minecraft:on_abandoned_camp_swamp}), or the id itself
- **L137-L137** [Javadoc] → `static JsonObject read(String path)`
  > @return a JSON file under this mod's assets, or null

### `CampTrees`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampTrees.java`

- **L72-L72** [Javadoc] → `static boolean soil(World world, BlockPos pos)`
  > {@code would_survive(sapling)}: the ground under the spot takes a sapling.
- **L83-L83** [Javadoc] → `static void grow(World world, BlockPos pos, Random random, String feature, Supplier<WorldGenerator> tree)`
  > The tree, or Dynamic Trees' where it grows its own in the biome (Backport Core's {@code DynamicTrees.grow}).
- **L100-L100** [Javadoc] → `static void sapling(String feature, String saplingName, boolean twoByTwo)`
  > Places the owner's sapling (four for a two-by-two tree) and grows it, as bone meal would.
- **L137-L137** [Javadoc] → `static void bamboo(World world, BlockPos pos, Random random)`
  > 26.3's {@code BambooFeature} without podzol: 5-16 stalks, the top three leafed.

### `CampsClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampsClient.java`

- **L13-L13** [Javadoc] → `public final class CampsClient`
  > The explorer map items' models. Client only.

### `CampsContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/CampsContent.java`

- **L28-L28** [Javadoc] → `public static final String KIND`
  > Backport Core's kind name (today's structure set).
- **L32-L36** [Javadoc] → `static final String[][] FALLBACKS`
  > Blocks of the camps' templates that no installed mod may have, by what stands in: Village &amp; Pillage's barrel
  > and Tricky Trials' copper chest keep their loot as chests; the soft blocks stream's white wool stairs, the tents'
  > cloth, are white wool without it.
- **L52-L52** [Javadoc] → `public static boolean generates()`
  > @return true when new chunks get abandoned camps
- **L57-L57** [Javadoc] → `public static void preInit()`
  > Pre-init.
- **L74-L74** [Javadoc] → `public static void init()`
  > Init.
- **L112-L112** [Javadoc] → `public static void postInit()`
  > Post-init: the bee nests on the {@code _bees} trees, whoever places the tree.
- **L127-L127** [Javadoc] → `public static void recipes(RegistryEvent.Register<IRecipe> event)`
  > 26.3's map cloning for the explorer maps ({@link ExplorerMapCloning}).

### `ExplorerMapCloning`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/ExplorerMapCloning.java`

- **L66-L66** [Javadoc] → `public boolean isDynamic()`
  > A special recipe: not in the recipe book, as 1.12.2's map cloning.

### `ExplorerMaps`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/ExplorerMaps.java`

- **L39-L39** [Javadoc] → `static final class Kind`
  > One map item: its decoration (Backport Core's sprite name, or a 1.12.2 type) and 1.21's old name key.
- **L85-L85** [Javadoc] → `static void preInit()`
  > Pre-init, both sides: the decoration types are numbered the same on servers and clients.
- **L92-L92** [Javadoc] → `static List<Item> items()`
  > @return the items, registry path to item, made once
- **L110-L110** [Javadoc] → `public static MapDecoration.Type type(String item)`
  > @return the decoration type of a map item's name ({@code minecraft:abandoned_camp_map}), or null
- **L117-L126** [Javadoc] → `public static ItemStack create(World world, BlockPos from, Item item, String destination, String decoration, int searchRadius, boolean skipExisting)`
  > Today's {@code exploration_map} (zoom 2) on a stack of one of our map items.
  >
  > @param destination a structure id or tag, {@code #minecraft:on_mineshaft_maps}
  > @param decoration  today's decoration id, {@code minecraft:mineshaft}
  > @param searchRadius the function's {@code search_radius} (26.3: 50), in regions
  > @param skipExisting the function's {@code skip_existing_chunks} (26.3: true): pass over the structures another
  >                     map already leads to, and claim the one found (Backport Core's {@code StructureClaims})
  > @return the map, or null where no such structure can be found
- **L175-L175** [Javadoc] → `private static MapDecoration.Type byDecoration(String decoration, @Nullable MapDecoration.Type fallback)`
  > Today's decoration id to its 1.12.2 type, or the item's own type.
- **L192-L192** [Javadoc] → `static ItemStack setupNewMap(World world, Item item, int x, int z, byte scale)`
  > 1.12.2's {@code ItemMap.setupNewMap}, on our item.
- **L209-L209** [Javadoc] → `static ItemStack upgrade(ItemStack stack)`
  > @return our map item for an old filled explorer map, or the stack itself (unchanged)
- **L252-L252** [Javadoc] → `static boolean upgrade(MerchantRecipeList recipes)`
  > @return true if a villager's offer was changed
- **L314-L314** [Javadoc] → `static synchronized IMerchant merchant(ContainerMerchant c)`
  > ContainerMerchant's merchant, found by its type (one field holds an IMerchant).
- **L332-L332** [Javadoc] → `public static List<String> names()`
  > @return every map item's registry path, in 26.3's order

### `LootOrigin`

`src/main/java/com/canoestudio/retrofuturegamedrops/camps/LootOrigin.java`

- **L24-L24** [Javadoc] → `static BlockPos of(@Nullable World world)`
  > @return the block of the container being filled in this world, or null outside {@code fillWithLoot}

### `AdvancementCountsCommand`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/AdvancementCountsCommand.java`

- **L89-L89** [Javadoc] → `static List<Advancement> advancements(Advancement target, Mode mode)`
  > 26.3's {@code getAdvancements}: the parents nearest first, the advancement, then its children depth first.
- **L111-L111** [Javadoc] → `static ITextComponent name(Advancement advancement)`
  > 26.3's {@code Advancement.name}: the bracketed, colored title with its description on hover, or the id.
- **L200-L203** [Javadoc] → `public boolean isUsernameIndex(String[] args, int index)`
  > While on, grant and revoke read their targets themselves (26.3 answers once for all of them); 1.12.2's handler
  > would otherwise run the command once per player a selector matches. {@code test} keeps 1.12.2's.

### `ChangeHooks`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/ChangeHooks.java`

- **L20-L20** [Javadoc] → `static final double OLD_BED_BOUNCE`
  > 1.12.2's bed restitution ({@code BlockBed.onLanded}).
- **L22-L22** [Javadoc] → `static final double BED_BOUNCE`
  > 26.2's {@code bounceRestitution(0.75F)} for beds, as the float it is.
- **L33-L33** [Javadoc] → `public static double bedBounce()`
  > P1: the constant {@code BlockBed.onLanded} sends a falling entity back up with.
- **L40-L45** [Javadoc] → `public static boolean endermanTakesProjectile(EntityEnderman enderman, DamageSource source)`
  > P2, at the head of {@code EntityEnderman.attackEntityFrom}: true when a riding enderman is hit by a projectile.
  > The patch then runs {@code EntityMob.attackEntityFrom} (26.3's {@code super.hurtServer}) instead of 1.12.2's 64
  > teleport tries, so the enderman is hurt. Other damage needs nothing here: a riding enderman's teleports are all
  > refused ({@link Changes#onEnderTeleport}).
- **L53-L59** [Javadoc] → `public static boolean persistentDespawn(EntityLiving mob)`
  > P3, at the head of {@code EntityLiving.despawnEntity}: 26.3's {@code checkDespawn} for a persistent mob. 1.12.2
  > zeroes a persistent mob's idle time every tick, so it always wanders; 26.3 zeroes it only while a player is within
  > 32 blocks, so with nobody near it counts up and {@code EntityAIWander} (idle time 100 or more) stops.
  >
  > @return true to skip 1.12.2's own body (only for a persistent mob, while the setting is on)
- **L80-L83** [Javadoc] → `public static boolean customPersistence(EntityLiving mob)`
  > 26.1's {@code Mob.requiresCustomPersistence}: a mob on a lead or riding something never despawns (1.12.2 let a
  > leashed squid, ocelot or modded mob go, and a mob in a boat).
- **L107-L111** [Javadoc] → `public static void witchShoot(EntityThrowable potion, double x, double y, double z, float velocity, float inaccuracy)`
  > P4, in place of {@code EntityWitch.attackEntityWithRangedAttack}'s {@code shoot}: 26.1 throws at 0.45 instead
  > of 0.75 when the target is 2 blocks away or closer (horizontally), so the potion no longer flies over it.
  > {@code x} and {@code z} are the aim's horizontal offsets, from which 1.12.2 also takes the distance.
- **L121-L125** [Javadoc] → `public static void sunDamage(ItemStack helmet, int damage)`
  > P5, in place of the {@code setItemDamage} 1.12.2's zombies and skeletons use on the helmet that shields them from
  > the sun: 26.3's {@code hurtAndBreak}, so Unbreaking can save the point. Breaking is left to the code after the
  > call, which checks the damage as before.

### `Changes`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/Changes.java`

- **L70-L70** [Javadoc] → `public static boolean on(boolean setting)`
  > @return the change's own setting, while the stream itself is on
- **L75-L75** [Javadoc] → `public static void serverStarting(net.minecraftforge.fml.common.event.FMLServerStartingEvent event)`
  > Registers the commands this stream replaces or adds, and reads the spam thresholds.
- **L98-L98** [Javadoc] → `static Ingredient mushrooms()`
  > 26.3's {@code #mushrooms}: brown, red and (with the poplar stream) the shelf mushroom.
- **L110-L115** [Javadoc] → `public static void registerRecipes(RegistryEvent.Register<IRecipe> event)`
  > 26.3's {@code mushroom_stew}: shapeless, two of {@code #mushrooms} and a bowl. Replaces 1.12.2's
  > {@code minecraft:mushroom_stew} (one brown, one red), as Tricky Trials replaces the lead recipe. Low priority, so
  > the poplar stream's shelf mushroom item is registered first. Ours keeps the id {@code minecraft:mushroom_stew}, so
  > vanilla's recipe-book advancement for it still loads and unlocks it.
- **L134-L134** [Javadoc] → `static Set<String> teamColorNames()`
  > @return the names 26.2 accepts for a team color: each color's own (dark_purple), and reset
- **L145-L149** [Javadoc] → `public static void onCommand(CommandEvent event)`
  > {@code /scoreboard teams option <team> color <value>}: 1.12.2 reads the value loosely ({@code darkpurple},
  > {@code DarkPurple}); 26.2's {@code /team modify} takes only {@code dark_purple}. Other values get 1.12.2's own
  > "valid values" error.
- **L178-L182** [Javadoc] → `public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event)`
  > 26.3's {@code BlockTransformer.playerHasBlockingItemUseIntent}: main hand, a shield in the off hand, not sneaking.
  > The hoe or shovel is not used on the block (the block itself still is, as a chest opens), so the use goes on to
  > the off hand and raises the shield. Axes are Tricky Trials' (1.21's same rule).
- **L207-L207** [Javadoc] → `static final Set<String> DANGEROUS`
  > 26.3's {@code #dangerous_for_teleportation}, by registry path (1.12.2's and the family's blocks).
- **L217-L223** [Javadoc] → `public static void onEnderTeleport(EnderTeleportEvent event)`
  > Endermen: none while riding (26.3's {@code teleport} returns false for a passenger), and not onto
  > {@code #enderman_does_not_teleport_to} (bedrock and the dangerous blocks). 1.12.2's {@code attemptTeleport}
  > lands on the first block below the target that blocks movement; the same search is made here, and the
  > enderman's box there must not touch a dangerous block. A refused try is just a failed one: 1.12.2 tries again,
  > as 26.3 does. Shulkers: not onto bedrock ({@code #shulker_does_not_teleport_to}), the block they would attach to.
- **L280-L280** [Javadoc] → `static final String LEADER_BONUS`
  > 1.12.2's modifier name ({@code EntityZombie.onInitialSpawn}; its UUID is random).
- **L283-L286** [Javadoc] → `public static void onJoin(EntityJoinWorldEvent event)`
  > 26.1's {@code Zombie.finalizeSpawn} sets a leader's health to its raised maximum; 1.12.2 raises the maximum and
  > leaves the health at 20. Checked once per zombie, when it first joins a world after its spawn set it up.
- **L318-L322** [Javadoc] → `static void wrapSpawnEggDispensing()`
  > 26.2's {@code SpawnEggItemBehavior}: when the mob cannot spawn ({@code EntityType.canSpawn}, false for a monster
  > on Peaceful) the egg is given back unused. 1.12.2 spawns the monster, which vanishes the same tick, and uses the
  > egg up. Wraps whatever behavior the spawn egg has (vanilla's or another mod's).
- **L351-L351** [Javadoc] → `private static final Map<EntityPlayerMP, Long> LAST_TRIP`
  > Players whose last spectator portal trip was this many ticks ago or less wait (1.12.2's player cooldown, 10).
- **L354-L359** [Javadoc] → `public static void onPlayerTick(TickEvent.PlayerTickEvent event)`
  > 26.3 lets spectators use nether portals, end portals and end gateways. 1.12.2's spectators never collide with
  > blocks ({@code noClip}), so their portal blocks are found here, each tick: a nether portal sends them across
  > at once (1.12.2's portal time for a player who takes no damage is 1 tick) to an existing portal (26.3 builds none
  > for a spectator); the end portal runs its own collision; a gateway its own teleport.

### `DeepFreezeChanges`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/DeepFreezeChanges.java`

- **L39-L39** [Javadoc] → `public static final SoundEvent ICE_AMBIENT`
  > Packed ice's set is also the ice bricks' (stream iceblocks registers it when on); made in post-init.
- **L69-L69** [Javadoc] → `public static void postInit()`
  > After every mod's blocks exist: the ice blocks' sound sets.
- **L85-L85** [Javadoc] → `static SoundType packedIce()`
  > {@code block.packed_ice.*}: the ice blocks stream's events, or ours when that stream is off.
- **L130-L130** [Javadoc] → `static void snowballKnockback(EntityPlayer player, EntitySnowball ball, net.minecraft.util.DamageSource source)`
  > {@code Player.hurtServer} with a tagged weapon at 0 damage: the hurt and the push, not the health.
- **L138-L138** [Javadoc] → `public static void push(EntityPlayer player, EntitySnowball ball)`
  > The push itself: the hurt time, 0.4 along the ball's flight, unless a shield is up or the player was just hurt.

### `DeepFreezeHooks`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/DeepFreezeHooks.java`

- **L30-L30** [Javadoc] → `private static int populating`
  > How many populations run now (server thread): world generation keeps 1.12.2's mushroom rule.
- **L38-L41** [Javadoc] → `public static Block snowRefuses()`
  > {@code BlockSnow.canPlaceBlockAt}'s packed ice: 26.4's {@code #cannot_support_snow_layer} is ice and barriers
  > only, so the comparison is made with ice a second time.
- **L48-L48** [Javadoc] → `public static boolean mushroomRule()`
  > Whether 26.4's mushroom rule answers {@code canBlockStay}: on, and not inside world generation.
- **L53-L53** [Javadoc] → `public static boolean mushroomStays(World world, BlockPos pos)`
  > 26.4's {@code MushroomBlock.canSurvive}: the block below supports its center, whatever the light.
- **L61-L61** [Javadoc] → `public static boolean mushroomSpreads(BlockMushroom mushroom, World world, BlockPos pos, IBlockState state)`
  > 26.4's {@code canSpreadTo} (the caller checked it is empty): mycelium, podzol or nylium, or light under 13 and support.
- **L75-L75** [Javadoc] → `static boolean supportsCenter(IBlockAccess world, BlockPos pos)`
  > {@code canSupportCenter(UP)}: a top face that covers the middle of the block.
- **L83-L83** [Javadoc] → `public static boolean iceFaceHidden(Block self, IBlockAccess world, BlockPos pos, EnumFacing side)`
  > {@code IceBlock.skipRendering}: ice and frosted ice hide their faces against {@code #face_occluding_ice_blocks}.
- **L94-L94** [Javadoc] → `public static void frostedIceCracks(World world, BlockPos pos, IBlockState state)`
  > {@code CrackingIceBlock.slightlyMelt}: each crack (an age below 3 growing) sends {@code block_change}.
- **L102-L102** [Javadoc] → `public static final class Population`
  > Counts populations, so generated mushrooms keep 1.12.2's rule (26.4 filters its own by the heightmap).

### `EndermanRules`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/EndermanRules.java`

- **L74-L77** [Javadoc] → `static BlockPos landing(World world, BlockPos start)`
  > 1.12.2's {@code attemptTeleport} search: the first block below {@code start} that blocks movement, or null when
  > there is none (or the chunk is not loaded: 1.12.2 does not teleport there either).
- **L93-L93** [Javadoc] → `public static boolean isSign(IBlockState state)`
  > Standing and wall signs, vanilla's and other mods'; hanging signs stay a place to land, as in 26.3.
- **L118-L118** [Javadoc] → `public static void dodge(EntityEnderman enderman, EntityArrow arrow)`
  > 26.3's {@code repeatedlyTryToTeleport} for a projectile: 1.12.2's own (an indirect hit), its result unused.
- **L135-L135** [Javadoc] → `public static boolean replacePlaceGoal(EntityEnderman enderman)`
  > Swaps 1.12.2's place-block goal for {@link PlaceBlock}, at its priority. @return whether it was there
- **L150-L150** [Javadoc] → `public static boolean canPlace(World world, BlockPos pos, IBlockState carried, Entity enderman)`
  > 26.3's {@code canPlaceBlock}, with 1.12.2's air, full-cube and can-place checks for its block shapes.
- **L162-L165** [Javadoc] → `public static final class PlaceBlock extends EntityAIBase`
  > 1.12.2's {@code EntityEnderman.AIPlaceBlock} (1 in 2000 each tick while mob griefing allows, a spot within a
  > block around it), deciding by {@link #canPlace}. Forge's place event refuses it when cancelled.
- **L190-L190** [Javadoc] → `public boolean place(World world, BlockPos pos)`
  > @return whether the carried block went down at {@code pos}

### `HostGameModeCommand`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/HostGameModeCommand.java`

- **L28-L28** [Javadoc] → `public static boolean isHost(MinecraftServer server, EntityPlayer player)`
  > 26.x's {@code IntegratedServer.isSingleplayerOwner}: the owner's name, ignoring case.

### `PeacefulSpawning`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/PeacefulSpawning.java`

- **L30-L30** [Javadoc] → `public static boolean inPass`
  > True while our pass runs (server thread): its monsters are refused.
- **L32-L32** [Javadoc] → `public static int spawned`
  > For the self-test: entities our pass let spawn, and monsters it refused.
- **L36-L42** [Javadoc] → `public static final Set<ResourceLocation> ALLOWED_MONSTERS`
  > The family's {@link IMob} mobs whose 26.2 entity type is allowed on Peaceful (not built {@code notInPeaceful()}):
  > Nether Update's piglin (26.2 snapshot 4; its brute stays off), named so Nether Update stays optional, and 1.12.2's
  > shulker (no biome lists it; its spawn egg works on Peaceful). 26.2's other allowed monster-category types need no
  > name: the sulfur cube, the zombie horse and Tricky Trials' zombie nautilus are no {@link IMob}, Tricky Trials has
  > no camel husk, and the dragon has no egg and no spawn list.
- **L49-L49** [Javadoc] → `public static boolean refusedOnPeaceful(Class<? extends Entity> type, ResourceLocation id)`
  > 26.2's {@code !EntityType.isAllowedInPeaceful()} for 1.12.2: an {@link IMob}, unless one of {@link #ALLOWED_MONSTERS}.
- **L77-L77** [Javadoc] → `public static int runPass(WorldServer world)`
  > One monster-category pass of 1.12.2's spawner, monsters refused. @return how many spawned
- **L97-L97** [Javadoc] → `public static void onCheckSpawnLast(LivingSpawnEvent.CheckSpawn event)`
  > Lower-priority listeners (another mod's spawn rules) must not let a refused monster back in.

### `ServerProperties`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/ServerProperties.java`

- **L11-L11** [Javadoc] → `public static int getInt(MinecraftServer server, String key, int defaultValue)`
  > 1.12.2's {@code getIntProperty}: the value, or the default, which is then added to the file.

### `SmallRules`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/SmallRules.java`

- **L43-L43** [Javadoc] → `public static boolean canGrow(World world, BlockPos pos, IBlockState state)`
  > 26.3's {@code canGrow}: true unless a dark oak sapling lacks a 2x2 of dark oak saplings it belongs to.
- **L77-L77** [Javadoc] → `public static boolean underSpawnProtection(World world, BlockPos pos, EntityPlayer player)`
  > 26.3's {@code isUnderSpawnProtection}: 1.12.2's {@code isBlockProtected} (dedicated servers, ops excepted).
- **L97-L97** [Javadoc] → `static void holdTrapTime(EntitySkeletonHorse horse)`
  > 26.1 stops counting for a persistent trap horse; its count stays where it was (1.12.2's update adds the tick).
- **L113-L113** [Javadoc] → `public static int trapTime(EntitySkeletonHorse horse) throws IllegalAccessException`
  > For the self-test.

### `SpamCounters`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/SpamCounters.java`

- **L17-L17** [Javadoc] → `static final int DEFAULT_SECONDS`
  > 26.2's defaults (seconds).
- **L23-L23** [Javadoc] → `private static final Map<NetHandlerPlayServer, int[]> COUNTS`
  > Per connection: {chat count, command count, server tick of the last update, last packet was a command (1)}.
- **L29-L29** [Javadoc] → `static void serverStarting(MinecraftServer server)`
  > At server start: the two thresholds, as ticks.
- **L63-L67** [Javadoc] → `public static boolean chatPacket(NetHandlerPlayServer handler, CPacketChatMessage packet)`
  > P7, at the head of {@code processChatMessage}: on the server thread, remembers whether this message is a command
  > (1.12.2 sends both through the one packet). Off the server thread (the first call, which queues the packet) it
  > does nothing. Never stops the method.
- **L80-L84** [Javadoc] → `public static int spamLimit(NetHandlerPlayServer handler)`
  > P7, in place of {@code processChatMessage}'s 200: 1.12.2's own limit while off. While on, the message just handled
  > counts on its own counter, the player is kicked as 26.2 kicks, and the limit returned is one 1.12.2's counter
  > never passes.
- **L100-L104** [Javadoc] → `public static boolean count(NetHandlerPlayServer handler, boolean command, int now)`
  > 26.2's {@code detectRateSpam}: one message on its counter at server tick {@code now}.
  >
  > @return whether the player is to be kicked
- **L117-L117** [Javadoc] → `public static int[] thresholds()`
  > The two thresholds, in ticks: {chat, command}.
- **L122-L122** [Javadoc] → `static boolean exempt(MinecraftServer server, GameProfile profile)`
  > 26.2's {@code isOp(...) || isSingleplayerOwner(...)}.
- **L131-L131** [Javadoc] → `public static int[] countsNow(NetHandlerPlayServer handler, int now)`
  > For the self-test: {chat, command} counts of a connection now.

### `TeamCounts`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/TeamCounts.java`

- **L33-L33** [Javadoc] → `static boolean handle(ICommand command, ICommandSender sender, String[] args)`
  > @return true when the command was ours to answer (the original is then canceled)
- **L94-L94** [Javadoc] → `static List<String> members(MinecraftServer server, ICommandSender sender, String[] args, int start) throws CommandException`
  > 1.12.2's {@code joinTeam} and {@code leaveTeam} reading of the members, in order, each once.
- **L114-L114** [Javadoc] → `static ITextComponent feedbackName(MinecraftServer server, String member)`
  > 26.3's {@code ScoreHolder.getFeedbackDisplayName}: the entity's or player's name, its score name on hover.
- **L138-L141** [Javadoc] → `static ITextComponent formattedName(ScorePlayerTeam team)`
  > 26.3's {@code PlayerTeam.getFormattedDisplayName}: the display name in square brackets in the team's color, the
  > team's name on hover and as its shift-click insertion.

### `TeleportTrails`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/TeleportTrails.java`

- **L34-L34** [Javadoc] → `public static final byte ENDERMAN`
  > 26.3's two trail shapes: across the enderman's box, or around single blocks.
- **L40-L40** [Javadoc] → `public static int sent`
  > For the self-test: trails sent.
- **L77-L77** [Javadoc] → `public static void onUseTick(LivingEntityUseItemEvent.Tick event)`
  > Where the eater stood while eating; the teleport comes as the use finishes.
- **L102-L102** [Javadoc] → `public static void onWorldTick(TickEvent.WorldTickEvent event)`
  > At the end of each world tick: the teleports of this tick that worked.
- **L124-L124** [Javadoc] → `static boolean landed(Pending p)`
  > It stands at the target: 1.12.2 keeps x and z and only lowers y (a shulker is centered on its block).
- **L139-L139** [Javadoc] → `public static boolean landedFor(Entity entity, double fromX, double fromY, double fromZ, double toX, double toY, double toZ)`
  > For the self-test: what {@link #onWorldTick} decides for one teleport.

### `TimeCommand`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/TimeCommand.java`

- **L177-L177** [Javadoc] → `static String defaultClock(World world) throws CommandException`
  > 26.1's {@code DimensionType.defaultClock}: the overworld's clock, the End's own, none for the Nether.
- **L203-L203** [Javadoc] → `static long durationToNext(long from, long to)`
  > {@code ClockTimeMarker.durationToNext}.
- **L209-L213** [Javadoc] → `static Integer parseTime(String s, int min, boolean lenient) throws CommandException`
  > 26.x's {@code TimeArgument}: a number with an optional unit, {@code d} (24000), {@code s} (20) or {@code t}.
  >
  > @param lenient true: a word that is no time gives null (then it is a marker); false: an error

### `UnpublishCommand`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/UnpublishCommand.java`

- **L12-L12** [Javadoc] → `public static volatile Predicate<MinecraftServer> unpublisher`
  > Set by the client: closes the integrated server's LAN (on the server thread); false when it was not open.

### `WorldClocks`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/WorldClocks.java`

- **L30-L30** [Javadoc] → `public static final class Clock`
  > One clock's state (26.1's {@code ClockState}: total ticks, partial tick, rate, paused).
- **L41-L41** [Javadoc] → `int advance()`
  > {@code ServerClockInstance.tick}: the whole ticks this tick advances.
- **L53-L53** [Javadoc] → `static final Object[][] DAY_MARKERS`
  > 26.1's time markers of {@code minecraft:day}: id, ticks, shown in commands. Period 24000.
- **L61-L61** [Javadoc] → `static final Map<String, Integer> TIMELINES`
  > 26.3's timelines, all on the overworld clock: id to period ticks (0 = none).
- **L82-L82** [Javadoc] → `public static WorldClocks get(MinecraftServer server)`
  > @return this save's clocks (kept with the overworld's data)
- **L93-L93** [Javadoc] → `public Clock clock(String id)`
  > @return the clock by id, or null; {@code minecraft:} may be left out
- **L103-L103** [Javadoc] → `public long totalTicks(MinecraftServer server, String clock)`
  > The overworld clock's total ticks are 1.12.2's world time.
- **L108-L108** [Javadoc] → `public void setTotalTicks(MinecraftServer server, String clock, long ticks)`
  > {@code setTotalTicks}: 1.12.2's {@code setAllWorldTimes} for the overworld clock (every world, as /time did).
- **L167-L167** [Javadoc] → `static void sync(MinecraftServer server)`
  > Sends every player their world's time now; the client advances it itself only while the clock runs normally.

### `IceAmbience`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/client/IceAmbience.java`

- **L55-L55** [Javadoc] → `public static boolean resonates(World world, BlockPos pos)`
  > {@code playAmbientIceSounds}' conditions.

### `TeleportTrailsClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/changes/client/TeleportTrailsClient.java`

- **L14-L14** [Javadoc] → `private static final float ENDERMAN_WIDTH`
  > 26.3's {@code EntityTypes.ENDERMAN} size.
- **L33-L33** [Javadoc] → `public static int spawn(World world, byte kind, BlockPos from, BlockPos to)`
  > @return how many particles were asked for (always 128)

### `EntityAIFrostbiteAttack`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/EntityAIFrostbiteAttack.java`

- **L112-L112** [Javadoc] → `public static class Melee extends EntityAIZombieAttack`
  > {@code RangedZombieMeleeAttackGoal}: the zombie's attack (arms raised) every {@value EntityFrostbite#MELEE_ATTACK_TICKS} ticks.

### `EntityFrostbite`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/EntityFrostbite.java`

- **L78-L78** [Javadoc] → `protected void setEquipmentBasedOnDifficulty(DifficultyInstance difficulty)`
  > {@code populateDefaultEquipmentSlots}: 25% an ice ball in the main hand, and nothing else.
- **L122-L122** [Javadoc] → `public boolean attackEntityAsMob(Entity target)`
  > A melee hit gives Freezing for 60 ticks.
- **L132-L132** [Javadoc] → `public void attackEntityWithRangedAttack(EntityLivingBase target, float distanceFactor)`
  > {@code RangedZombie.performRangedAttack}: velocity 1.6, the difficulty's uncertainty, the ice ball's arc.
- **L151-L151** [Javadoc] → `public boolean holdsIceBall()`
  > {@code RangedZombie.canHoldRangedWeapon}: an ice ball in the main hand.
- **L156-L156** [Javadoc] → `public int intervalMin()`
  > {@code getAttackIntervalMin/Max}, in ticks: Easy 60/60, Normal 20/40, Hard 15/30.
- **L228-L228** [Javadoc] → `public boolean getCanSpawnHere()`
  > {@code Monster.checkColdVariantSpawnRules}.
- **L234-L237** [Javadoc] → `public static boolean coldVariantSky(World world, BlockPos pos)`
  > The cold variants' extra rule (frostbites and, in 26.4, strays): in ice caves nothing more; elsewhere the sky in
  > view from the top of the powder snow column the mob stands in.

### `EntityIceBall`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/EntityIceBall.java`

- **L31-L31** [Javadoc] → `public int damage()`
  > {@code getDamage}: from the speed at impact.

### `FrostbiteContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/FrostbiteContent.java`

- **L41-L41** [Javadoc] → `public static final int EGG_PRIMARY`
  > 26.4's egg is a texture (Core's SpawnEggModels); these tint 1.12.2's.
- **L89-L89** [Javadoc] → `public static void init()`
  > Brewing, the parrot's sound and the spawns; once every mod's biomes exist.

### `FrostbiteEvents`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/FrostbiteEvents.java`

- **L79-L79** [Javadoc] → `static boolean inPowderSnow(EntityLivingBase e)`
  > {@code isInPowderSnow}: a powder snow block inside the entity's box.
- **L101-L101** [Javadoc] → `static void convert(EntityZombie from, boolean toFrostbite)`
  > The zombie to a frostbite; a husk or drowned to a zombie.

### `FrostbiteClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/frostbite/client/FrostbiteClient.java`

- **L41-L41** [Javadoc] → `private static final net.minecraft.network.datasync.DataParameter<Integer> POTION_COLOR`
  > {@code EntityLivingBase.POTION_EFFECTS}: the synced swirl color.
- **L49-L49** [Javadoc] → `public static void preInit()`
  > From pre-init on a client.
- **L84-L84** [Javadoc] → `public static void drawIcon(int x, int y, float alpha)`
  > Freezing's 18x18 icon at a screen point, then the inventory sheet bound again for vanilla's next cells.
- **L118-L118** [Javadoc] → `static final class FreezingParticle extends Particle`
  > 26.4's {@code FreezingParticle}.

### `BlockIceStone`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/BlockIceStone.java`

- **L31-L34** [Javadoc] → `static boolean toolRequired(Block block, boolean required, IBlockAccess world, BlockPos pos, EntityPlayer player)`
  > {@code requiresCorrectToolForDrops}: the held item must be the block's tool, at its level or above. A block whose
  > material already needs a tool is left to Forge.
- **L49-L49** [Javadoc] → `public static class Pillar extends BlockRotatedPillar`
  > {@code calcite_pillar}: a {@code RotatedPillarBlock} copying calcite.

### `BlockShapedSlab`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/BlockShapedSlab.java`

- **L21-L21** [Javadoc] → `public boolean canHoldWater(IBlockState state, net.minecraft.world.IBlockAccess world, net.minecraft.util.math.BlockPos pos)`
  > 1.13+: a slab holds water, a double slab does not (Backport Core's adapter, with Fluidlogged API).
- **L30-L30** [Javadoc] → `public enum Variant implements IStringSerializable`
  > The only variant there is.
- **L40-L40** [Javadoc] → `Block half`
  > The half slab every one of these drops and is picked as; set once both halves exist.
- **L121-L121** [Javadoc] → `public Block half()`
  > @return the half slab (itself, or the double's half)
- **L126-L126** [Javadoc] → `public static class Half extends BlockShapedSlab`
  > The slab itself.
- **L139-L139** [Javadoc] → `public static class Double extends BlockShapedSlab`
  > Two slabs stacked into one block space.

### `IceBlocksContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/IceBlocksContent.java`

- **L59-L59** [Javadoc] → `public static boolean calcite()`
  > The calcite set exists only beside Caves &amp; Cliffs' calcite (Rule 2).
- **L64-L64** [Javadoc] → `public static boolean soulshale()`
  > Chiseled soulshale comes only from Wild Update's ancient cities.
- **L171-L171** [Javadoc] → `private static void shapes(IForgeRegistry<IRecipe> r, Block base, Shapes s)`
  > Vanilla's three shape recipes: 6 to 4 stairs, 3 to 6 slabs, 6 to 6 walls.
- **L184-L187** [Javadoc] → `public static final class Loot`
  > 26.4's {@code chests/ancient_city}: chiseled soulshale, weight 3, one, in the main pool (5-10 rolls). Wild Update
  > builds the pool at load; this runs after it.

### `Reg`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/Reg.java`

- **L36-L36** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, String tool)`
  > Names and registers a block; @param tool the harvest tool, or null
- **L52-L52** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers an item for a block under the block's name, placed next to vanilla's block of that name.
- **L61-L61** [Javadoc] → `public static ItemBlock blockItemNoTab(IForgeRegistry<Item> registry, Block block)`
  > {@link #blockItem} for a block 26.4 lists in no creative tab.
- **L80-L80** [Javadoc] → `public static Map<Item, String> itemModels()`
  > item -> model name under {@code models/item/} (metadata 0)
- **L89-L89** [Javadoc] → `public static void multipartFile(Block block)`
  > A block whose blockstate file is multipart (walls), for the asset check.
- **L98-L98** [Javadoc] → `public static void ignoreProperties(Block block, IProperty<?>... properties)`
  > Properties the client's state mapper leaves out (slabs' one-value variant).
- **L107-L107** [Javadoc] → `public static synchronized SoundEvent sound(String name)`
  > @return our sound event {@code retrofuturegamedrops:<name>}, made on first use, registered in the sound event
- **L122-L122** [Javadoc] → `public static SoundType soundType(String name)`
  > @return a sound type from our five events {@code block.<name>.break/step/place/hit/fall}

### `Shapes`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/Shapes.java`

- **L23-L23** [Javadoc] → `public static class Wall extends ModernWall`
  > Core's wall with this stream's tool rule.
- **L48-L48** [Javadoc] → `public static Shapes register(IForgeRegistry<Block> registry, String prefix, Block base, boolean toolRequired)`
  > Registers the asked-for shapes of a base block.
- **L75-L75** [Javadoc] → `public void registerItems(IForgeRegistry<Item> registry)`
  > Registers the items: plain for stairs and wall, the joining {@link ItemSlab} for the slab.

### `IceBlocksClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/iceblocks/client/IceBlocksClient.java`

- **L20-L20** [Javadoc] → `public final class IceBlocksClient`
  > The stream's client setup: item models and the slabs' state mapper.

### `BiomeIceCaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/BiomeIceCaves.java`

- **L38-L38** [Javadoc] → `static List<SpawnListEntry> monsters()`
  > 26.4's monster list in order; the frostbite once stream 2 registers it, Caves &amp; Cliffs' glow squid is water's.

### `BlockBrittleIce`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/BlockBrittleIce.java`

- **L80-L80** [Javadoc] → `public boolean shouldSideBeRendered(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side)`
  > {@code IceBlock.skipRendering} against {@code #face_occluding_ice_blocks}.
- **L116-L116** [Javadoc] → `public void stepOn(World world, BlockPos pos, IBlockState state, Entity entity)`
  > {@code stepOn}, from {@link IceCavesEvents} each tick a living thing stands on this block.
- **L127-L127** [Javadoc] → `static boolean shouldCrack(Entity entity, BlockPos pos, World world)`
  > {@code shouldEntityIncreaseCracking}.
- **L138-L138** [Javadoc] → `static boolean doesNotBreak(Entity entity)`
  > {@code #does_not_break_brittle_ice}: frostbites and strays.
- **L143-L143** [Javadoc] → `boolean slightlyMelt(IBlockState state, World world, BlockPos pos)`
  > {@code CrackingIceBlock.slightlyMelt}: @return whether it broke
- **L161-L161** [Javadoc] → `void propagateMelting(World world, BlockPos pos)`
  > {@code CrackingIceBlock.propagateMelting}: cracks each brittle ice beside it once and schedules its wait.

### `BlockIceCrystal`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/BlockIceCrystal.java`

- **L135-L135** [Javadoc] → `public static boolean canStay(IBlockAccess world, BlockPos pos, EnumFacing facing)`
  > {@code canSurvive}: the block behind has a sturdy face toward this one.

### `BlockIcicle`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/BlockIcicle.java`

- **L85-L85** [Javadoc] → `public static boolean wouldMelt(World world, BlockPos pos)`
  > {@code wouldMelt}.
- **L91-L91** [Javadoc] → `static boolean meltsAbove(IBlockState state)`
  > {@code #melts_icicle_above}: magma.

### `IceCaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCaves.java`

- **L157-L157** [Javadoc] → `static int depthBlocks(World world, double depth)`
  > 26.x depth to blocks below the ground: 128 per unit, two thirds of that in a 0-255 world.
- **L162-L162** [Javadoc] → `static boolean cold(@Nullable Biome biome)`
  > The 1.12 stand-in for 26.4's temperature and continentalness: a snowy ocean (any snowy biome without Update Aquatic).
- **L178-L181** [Javadoc] → `static int[] patch(long seed, int cellX, int cellZ, double weight)`
  > {@link #patch} under a given weight ({@code biomes.weights}' {@code ice_caves}): 1 is the cell's own roll, other
  > weights add or drop cells by a second hash.
- **L244-L244** [Javadoc] → `public static int worldY(World world, int y264)`
  > @return a 26.4 height in this world: itself where it goes down to -64, else {@code (y + 64) * 256 / 384}
- **L253-L253** [Javadoc] → `static int ground(World world, int x, int z)`
  > A column's ground: its highest block that blocks movement (the sea floor under an ocean).
- **L299-L299** [Javadoc] → `private static final Map<World, Boolean> EDITIONS`
  > A world's terrain and its editions never change: asked once per world.
- **L304-L309** [Javadoc] → `public static boolean terrainHasIceCaves(World world)`
  > @return true when the world is Caves &amp; Cliffs' 1.18 terrain made with its 26.4 edition
  >     ({@code Editions.DEEP_FREEZE}): the terrain places the ice caves by 26.4's climate, lays their bands and
  >     names the biome, so our climate box ({@link Modern}), the bands at population and our locate step aside. A
  >     1.18 world made before that edition keeps them.
- **L348-L348** [Javadoc] → `static final class Modern`
  > 26.4's box over Caves &amp; Cliffs' 1.18 climate noise, reached by reflection (as the sulfur caves stream does).

### `IceCavesEvents`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCavesEvents.java`

- **L30-L30** [Javadoc] → `public void potentialSpawns(net.minecraftforge.event.world.WorldEvent.PotentialSpawns event)`
  > Under ground in the ice caves, 26.4's spawn lists (monsters, bats) instead of the column biome's.
- **L63-L63** [Javadoc] → `public static boolean freezeNextToBlueIce(World world, BlockPos pos)`
  > @return whether the water at {@code pos} turned into brittle ice
- **L81-L81** [Javadoc] → `static boolean isBlueIce(Block block)`
  > Any installed mod's blue ice (Update Aquatic's in the family).

### `IceCavesGen`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceCavesGen.java`

- **L43-L43** [Javadoc] → `public static int populate(World world, int chunkX, int chunkZ)`
  > @return how many blocks the bands changed
- **L104-L104** [Javadoc] → `static IBlockState band(double v, IBlockState packed, IBlockState calcite)`
  > 26.4's {@code ice_cave_bands}: null keeps the stone.
- **L122-L122** [Javadoc] → `static boolean replaceable(IBlockState state)`
  > What 26.4's material rule and its stone features would have made: stone, deepslate, tuff, dirt, gravel, ores.
- **L172-L172** [Javadoc] → `static boolean stoneLike(IBlockState s)`
  > {@code #stone_ore_replaceables}: stone, granite, diorite, andesite (1.12.2's stone and its variants).
- **L182-L182** [Javadoc] → `static boolean baseStone(IBlockState s)`
  > {@code #base_stone_overworld}.
- **L193-L193** [Javadoc] → `static final class Gen`
  > One population's features, writing only inside the four guaranteed chunks.
- **L214-L214** [Javadoc] → `IBlockState get(BlockPos p)`
  > Outside the area: stone, which every feature treats as solid and none replaces.
- **L249-L249** [Javadoc] → `int trapezoid(int min, int max)`
  > {@code TrapezoidHeight} with plateau 0.
- **L259-L259** [Javadoc] → `int offsetTri(int n)`
  > {@code TrapezoidInt} with plateau 0 as {@code offset}'s x and z: -n to n.
- **L272-L272** [Javadoc] → `BlockPos scanDown(BlockPos from, int steps, java.util.function.Predicate<IBlockState> target)`
  > {@code environment_scan} down through air, up to {@code steps}: the target's position, or null.
- **L291-L291** [Javadoc] → `void snowLayers(int x0, int z0)`
  > {@code snow_layers}: 16-24 anchors x 32, offset -4..4, down to a solid block through air, one up.
- **L311-L311** [Javadoc] → `void crystals(int x0, int z0)`
  > {@code ice_crystals}: 48-64 anchors x 2, offset -2..2, onto packed ice, facing up.
- **L333-L336** [Javadoc] → `void icicleClusters(int x0, int z0)`
  > {@code icicle_cluster}: 24-64 tries; {@code speleothem_cluster} on ceilings only, radius 6, height 3-5,
  > density 0.3-0.7, search 32, columns only under packed ice (no replaceables), bases attached, no water.
- **L409-L409** [Javadoc] → `void grow(BlockPos start, int length)`
  > {@code growSpeleothem} with {@code set_attached}: only under packed ice (the base block).
- **L436-L436** [Javadoc] → `void largeIcicles(int x0, int z0)`
  > {@code large_icicle}: 48-64 tries of {@code large_speleothem} in packed ice, large dripstone's numbers.
- **L610-L610** [Javadoc] → `void ores(int x0, int z0)`
  > The 21 {@code ice_cave_ore_*} placements, in 26.4's order (counts, rarities and heights as vanilla's ores).
- **L642-L642** [Javadoc] → `int anchor(int v)`
  > A 26.4 height anchor: {@code above_bottom} offsets from BOTTOM, {@code below_top} from TOP, else absolute.
- **L658-L658** [Javadoc] → `int tries(int count, boolean rarity)`
  > count (or rarity 1/n when {@code rarity}, or 0-1 when -1), in_square, height, biome.
- **L694-L694** [Javadoc] → `IBlockState hostTarget(IBlockState s, int y)`
  > The host: stone where stone was, deepslate where deepslate, and ice or calcite to stone (deepslate under 4).
- **L729-L729** [Javadoc] → `boolean blob(BlockPos pos, int size, float discard, Target target)`
  > {@code OreFeature}: 1.12.2's and 26.x's blob shape, with the air-exposure discard. @return whether it placed any
- **L787-L787** [Javadoc] → `void crevasses(int x0, int z0)`
  > {@code ice_crevasse}: 16 tries, 24 above the bottom to 64 below the top, down through air (8) onto carvable.
- **L828-L828** [Javadoc] → `Object[] surface(BlockPos center, int range)`
  > {@code findCarvableSurface}: from y + range/2 down to y - range/2... the first carvable block under air.
- **L959-L959** [Javadoc] → `boolean barrier(BlockPos p)`
  > {@code #blocks_fluid_flow}: blocks movement, or a sign.
- **L1013-L1013** [Javadoc] → `static boolean carvable(IBlockState s)`
  > {@code #ice_crevasse_replaceables}: stone and its variants, deepslate, tuff, calcite, packed ice.
- **L1023-L1023** [Javadoc] → `static double spikeHeight(double distance, double radius, double scale, double bluntness)`
  > {@code SpeleothemUtils.getSpeleothemHeight}.

### `IceNoise`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/IceNoise.java`

- **L9-L9** [Javadoc] → `static final double SCALE`
  > Scales the summed octaves so the bands come out sulfur 38%, cinnabar 38%, stone 24% (2.4 million samples).
- **L17-L17** [Javadoc] → `static double value2(long seed, double x, double z)`
  > 2D value noise, 0 to 1.
- **L26-L26** [Javadoc] → `static double gradient(long worldSeed, int x, int y, int z)`
  > The bands' gradient at a block, centered on 0.
- **L57-L57** [Javadoc] → `static final class Perlin`
  > Ken Perlin's improved noise, -1 to 1, with a random offset.

### `Reg`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/Reg.java`

- **L36-L36** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, String tool)`
  > Names and registers a block; @param tool the harvest tool, or null
- **L52-L52** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers an item for a block under the block's name, placed next to vanilla's block of that name.
- **L61-L61** [Javadoc] → `public static ItemBlock blockItemNoTab(IForgeRegistry<Item> registry, Block block)`
  > {@link #blockItem} for a block 26.4 lists in no creative tab.
- **L80-L80** [Javadoc] → `public static Map<Item, String> itemModels()`
  > item -> model name under {@code models/item/} (metadata 0)
- **L89-L89** [Javadoc] → `public static void multipartFile(Block block)`
  > A block whose blockstate file is multipart (walls), for the asset check.
- **L98-L98** [Javadoc] → `public static void ignoreProperties(Block block, IProperty<?>... properties)`
  > Properties the client's state mapper leaves out (slabs' one-value variant).
- **L107-L107** [Javadoc] → `public static synchronized SoundEvent sound(String name)`
  > @return our sound event {@code retrofuturegamedrops:<name>}, made on first use, registered in the sound event
- **L122-L122** [Javadoc] → `public static SoundType soundType(String name)`
  > @return a sound type from our five events {@code block.<name>.break/step/place/hit/fall}

### `IceCavesClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/icecaves/client/IceCavesClient.java`

- **L20-L20** [Javadoc] → `public final class IceCavesClient`
  > The stream's client setup: item models and the slabs' state mapper.

### `JukeboxContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/jukebox/JukeboxContent.java`

- **L51-L51** [Javadoc] → `public static final class Disc extends ItemRecord`
  > Flurry on 1.12.2's record item; its comparator signal through Core's {@code comparatorSignal()} (P41).
- **L88-L88** [Javadoc] → `public static final class Loot`
  > {@code chests/igloo_chest}'s 26.4 pool: one roll, 30%, the disc.

### `Playlists`

`src/main/java/com/canoestudio/retrofuturegamedrops/jukebox/Playlists.java`

- **L31-L31** [Javadoc] → `static final Map<String, Float> LENGTHS`
  > 26.4's {@code length_in_seconds} by song.
- **L48-L48** [Javadoc] → `static String song(Item item)`
  > @return the song a disc plays, by its registry name, or null
- **L59-L59** [Javadoc] → `public static int lengthTicks(ItemStack disc)`
  > @return the song's length in ticks, or -1 when unknown
- **L66-L66** [Javadoc] → `static boolean container(Block block)`
  > {@code #jukebox_containers}: chests, trapped chests and any mod's copper chests.
- **L75-L75** [Javadoc] → `public static IInventory playlistChest(World world, BlockPos jukebox)`
  > {@code isInPlaylistMode}: a single container above.
- **L92-L92** [Javadoc] → `public static int nextPosition(IInventory chest, int start)`
  > {@code findNextPlaylistPosition}: the first disc slot after {@code start}, wrapping; -1 when none.
- **L106-L109** [Javadoc] → `public static boolean advance(World world, BlockPos pos, BlockJukebox.TileEntityJukebox jukebox, IInventory chest, boolean replay)`
  > {@code tryToAdvancePlaylist}: swaps the jukebox's disc (or nothing) into the next disc's slot and plays that one;
  > with no next disc and {@code replay}, the same disc again.
- **L142-L142** [Javadoc] → `public static final class Events`
  > Every jukebox in loaded chunks, every tick, on the server.

### `JukeboxClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/jukebox/client/JukeboxClient.java`

- **L13-L13** [Javadoc] → `public final class JukeboxClient`
  > The Flurry disc's item model.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/LookAndFeel.java`

- **L14-L14** [Javadoc] → `public static final String[] MENU_1_21_6`
  > 1.21.6's menu tracks, by vanilla path: 26.2 replaced them on the menu.
- **L20-L20** [Javadoc] → `public static final String[] MENU_26_2`
  > 26.2's menu tracks (fingerspit), as 26.3's {@code music.menu} lists them: weight 2, volume 0.4.
- **L31-L31** [Javadoc] → `public static void preInit(boolean client)`
  > Pre-init, both sides: hands Core 26.x's pieces. Also registers the versions, so this mod is the newest.
- **L128-L128** [Javadoc] → `static final String[] SIGN_WOODS`
  > 26.3's vanilla woods with a {@code gui/signs} texture (poplar's is this mod's own sign's).
- **L132-L132** [Javadoc] → `static final String[] CHECKBOX_SPRITES`
  > 26.3's {@code widget/checkbox} sprites.
- **L135-L135** [Javadoc] → `static final String[] PAUSE_SPRITES`
  > 26.2's pause-menu row sprites and {@code toast/system}, in the row's order.
- **L139-L139** [Javadoc] → `static final String[] TITLE_SPRITES`
  > 26.2's title-screen row sprites, in the row's order.
- **L146-L146** [Javadoc] → `private static ResourceLocation vanilla(String path)`
  > @return our copy of one of vanilla's 26.x assets ({@code assets/<modid>/vanilla/<path>})

### `WorldOptionsRules`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/WorldOptionsRules.java`

- **L15-L15** [Javadoc] → `public static boolean gameModeActive(boolean hardcore, boolean allowCommands)`
  > {@code updateButton}: Default and Personal Game Mode work only with commands allowed, never in hardcore.
- **L25-L29** [Javadoc] → `public static boolean gameRulesActive(boolean hardcore, boolean commands, boolean serverHasCore)`
  > 26.3's Game Rules... ({@code createGameRulesButton}, then {@code updateButton}): only with commands (a host: as
  > chosen on the screen; others: operator level 2), never in hardcore, and only with Backport Core on the server
  > (it answers the screen).
- **L40-L40** [Javadoc] → `public static boolean commandAccessActive(boolean lan, boolean allowCommands)`
  > {@code updateGuestCommandAccessButton}: on only with LAN and commands allowed; else off.
- **L55-L55** [Javadoc] → `public static boolean forceActive(boolean hardcore, boolean lan, boolean commandAccess)`
  > {@code updateForceGameModeButton}: forced in hardcore and without LAN, free with command access.
- **L75-L75** [Javadoc] → `public static String difficultyBlocked(boolean allowed, boolean locked, boolean hardcore)`
  > {@code DifficultyButtons.updateDifficultyButtonsState}: the tooltip of a disabled difficulty, or null.
- **L83-L88** [Javadoc] → `public static String portError(String text, int initialPort, IntPredicate available)`
  > {@code tryParsePort}: an empty box takes a free port; a number must be 1024 to 65535 and free (or the port the
  > world is already open on).
  >
  > @return the error's lang key, or null when {@code text} is a usable port
- **L107-L107** [Javadoc] → `public static boolean active()`
  > The pause and options screens change only while this is on and the newest menu look is 26.3.

### `Lan`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/client/Lan.java`

- **L44-L44** [Javadoc] → `public static boolean unpublish(IntegratedServer server)`
  > 26.3's {@code IntegratedServer.unpublishServer}. @return false when the world was not open to LAN
- **L90-L90** [Javadoc] → `public static int tcpListeners(IntegratedServer server)`
  > For the self-test: how many TCP listeners the server has open.
- **L105-L105** [Javadoc] → `public static boolean announcing(IntegratedServer server)`
  > For the self-test: whether the LAN announcer is running.
- **L111-L114** [Javadoc] → `static int port(IntegratedServer server)`
  > The port the world is open on: the one World Options opened it on, else the LAN announcer's (1.12.2's
  > {@code /publish} picks one and keeps it only there). -1 when not open.

### `LookAndFeelClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/client/LookAndFeelClient.java`

- **L23-L23** [Javadoc] → `static final int OPEN_TO_LAN`
  > 1.12.2's ids: GuiIngameMenu's Open to LAN, GuiOptions' Difficulty and its lock.

### `WorldOptionsScreen`

`src/main/java/com/canoestudio/retrofuturegamedrops/lookfeel/client/WorldOptionsScreen.java`

- **L44-L44** [Javadoc] → `static int publishedPort`
  > The port this mod last opened the world on (1.12.2 keeps none).
- **L46-L46** [Javadoc] → `public static volatile int applied`
  > For the client self-test.
- **L199-L199** [Javadoc] → `void refresh()`
  > Values, labels, tooltips and states, as 26.3's update* methods leave them.
- **L281-L281** [Javadoc] → `boolean lanPortChanged()`
  > 26.3's {@code lanPortChanged}: open, kept open, and a port other than the one it is open on (blank: a new one).
- **L411-L411** [Javadoc] → `void applyChanges()`
  > 26.3's {@code applyChanges}, with 1.12.2's own calls: the client's world info for difficulty (as GuiOptions).
- **L598-L598** [Javadoc] → `final class Cycle extends GuiButton`
  > 26.3's {@code CycleButton}: "Name: Value", its tooltip a lang key.
- **L618-L618** [Javadoc] → `void label(String text, boolean active, @Nullable String tooltip)`
  > A plain button's label (Game Rules...), not "Name: Value".

### `GameMusicPack`

`src/main/java/com/canoestudio/retrofuturegamedrops/music/client/GameMusicPack.java`

- **L30-L30** [Javadoc] → `public static volatile boolean installed`
  > For the self-test: the pack is in the default packs.
- **L33-L33** [Javadoc] → `public static void install()`
  > Client pre-init: before the sound handler first reads the sound lists.
- **L77-L77** [Javadoc] → `public <T extends IMetadataSection> T getPackMetadata(MetadataSerializer serializer, String section)`
  > A default pack is never listed or described, so there is no pack.mcmeta to read.

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturegamedrops/network/NetworkHandler.java`

- **L9-L9** [Javadoc] → `public static final String CHANNEL`
  > Forge caps channel names at 20 characters.

### `BiomeDappledForest`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BiomeDappledForest.java`

- **L55-L55** [Javadoc] → `void addFox()`
  > Init: Village &amp; Pillage's fox, weight 4 in groups of 2-4, when it is installed.
- **L64-L64** [Javadoc] → `public void genTerrainBlocks(World world, Random rand, ChunkPrimer primer, int x, int z, double noise)`
  > Coarse dirt in patches, then 1.12.2's grass and dirt surface.
- **L98-L98** [Javadoc] → `public static class Decorator extends BiomeDecorator`
  > 1.12.2's decoration with everything vegetal replaced by 26.3's dappled forest step.

### `BlockPoplarLeaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockPoplarLeaves.java`

- **L37-L37** [Javadoc] → `public enum Color`
  > The three leaf colors: map color and falling-leaf particle textures.
- **L97-L97** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > Placed by a player: never decays (1.20's {@code persistent=true}).
- **L152-L152** [Javadoc] → `static boolean reachesLog(World world, BlockPos start)`
  > @return true if a log is reachable from here through leaves in at most 6 steps (1.20's distance < 7)
- **L209-L213** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > 26.3's {@code LeavesBlock.animateTick} and {@code UntintedParticleLeavesBlock(0.01F, *_POPLAR_LEAVES)}: vanilla's
  > drips, the ambient rustle ({@code AmbientLeavesBlockSoundPlayer}), then a poplar leaf one time in a hundred when
  > nothing under the block has a full top face.
- **L228-L228** [Javadoc] → `private void ambient(World world, BlockPos pos, Random rand)`
  > One time in 300: a natural log and three of these leaves among the four sides, counted in vanilla's order.
- **L251-L251** [Javadoc] → `static boolean naturalLog(Block b)`
  > {@code #overworld_natural_logs}: vanilla's six (not their wood blocks), poplar, and the family's new woods.
- **L264-L264** [Javadoc] → `public Boolean waterFlowsThrough(IBlockState state, net.minecraft.world.IBlockAccess world, BlockPos pos, net.minecraft.util.EnumFacing side)`
  > A full collision box: water neither runs out of waterlogged leaves nor in (26.3's canPassThroughWall).

### `BlockPotted`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockPotted.java`

- **L41-L41** [Javadoc] → `private static final Map<Item, BlockPotted> BY_PLANT`
  > plant item -> its potted block
- **L51-L51** [Javadoc] → `public BlockPotted setPlant(Item plant)`
  > Links this pot with its plant's item; call once the item exists.
- **L137-L137** [Javadoc] → `public static final class Events`
  > Putting our plants into vanilla's empty pot.

### `BlockRedShrub`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockRedShrub.java`

- **L28-L28** [Javadoc] → `public MapColor getMapColor(IBlockState state, IBlockAccess world, BlockPos pos)`
  > 26.3: {@code MapColor.CRIMSON_NYLIUM}, which 1.12.2 lacks; its nearest is red.
- **L61-L61** [Javadoc] → `public void grow(World world, Random rand, BlockPos pos, IBlockState state)`
  > {@code BonemealableBlock.findSpreadableNeighbourPos}: the four sides shuffled, the first that is free.

### `BlockShelfMushroom`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockShelfMushroom.java`

- **L44-L44** [Javadoc] → `private static final AxisAlignedBB[][][] BOXES`
  > [age][horizontal index][box]: 26.3's shapes, made for north and turned.
- **L63-L63** [Javadoc] → `private static AxisAlignedBB column(double sizeX, double sizeZ, double minY, double maxY)`
  > {@code Block.column(sizeX, sizeZ, minY, maxY)}: centered in x and z, in pixels.
- **L69-L69** [Javadoc] → `private static AxisAlignedBB rotate(AxisAlignedBB b, EnumFacing to)`
  > A north box turned to face another horizontal side ({@code Shapes.rotateHorizontal}).
- **L120-L124** [Javadoc] → `public static boolean canStay(IBlockAccess world, BlockPos pos, EnumFacing facing)`
  > {@code canSurvive}: the block behind it (opposite its facing) has a full face toward it. A Dynamic Trees branch
  > reports no full face even at a whole log's thickness; one that is a whole log (its {@code radius} 8 or more) holds a
  > mushroom as a log does, so the dynamic poplars' mushrooms stay as their trunks grow.
- **L131-L131** [Javadoc] → `private static boolean wholeBranch(IBlockState state)`
  > A block with an integer {@code radius} of 8 or more: a whole-log Dynamic Trees branch (by property, not class).
- **L159-L163** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing clicked, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > {@code getStateForPlacement}: the sides in the order the player looks ({@code getNearestLookingDirections}),
  > horizontal ones only, the mushroom facing back toward the player, the first that holds. 1.12.2 gives no look
  > order for a block placed by something other than a player, so the clicked side comes first then.
- **L177-L177** [Javadoc] → `static List<EnumFacing> lookOrder(@Nullable EntityLivingBase placer, EnumFacing clicked)`
  > {@code Direction.orderedByNearest}, horizontal sides only, in the order the placer looks.
- **L259-L259** [Javadoc] → `public void onFallenUpon(World world, BlockPos pos, Entity entity, float fallDistance)`
  > {@code fallOn}: fall damage reduced by {@code fallDistanceReduction} 0.5.
- **L265-L269** [Javadoc] → `public void onLanded(World world, Entity entity)`
  > {@code Entity.restituteMovementAfterCollisions} with {@code bounceRestitution} 0.75: sent back up at 0.75 of the
  > speed it landed with (0.6 for anything not alive), unless it sneaks or came down slower than gravity pulls in
  > a tick; then {@code bounceOn}'s sound.

### `BlockShelfMushroomSprout`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/BlockShelfMushroomSprout.java`

- **L38-L41** [Javadoc] → `public static final PropertyInteger INSET`
  > Actual state only: how many pixels the sprout sits toward its support, so its back rests on the wood: 8 minus a
  > Dynamic Trees branch's radius behind it (radius 4 to 8), 0 against a full face.
- **L43-L43** [Javadoc] → `public static final int MIN_BRANCH_RADIUS`
  > The thinnest Dynamic Trees branch a sprout stands against (it sits up to 4 pixels in, on the wood).
- **L45-L45** [Javadoc] → `public static final int GROWTH_CHANCE`
  > One random tick in this many grows it a stage.
- **L49-L49** [Javadoc] → `private static final AxisAlignedBB[][][] OUTLINE`
  > [stage][inset][horizontal index]: the sprout's outline, made for north (its support to the south) and turned.
- **L93-L93** [Javadoc] → `public IBlockState getActualState(IBlockState state, IBlockAccess world, BlockPos pos)`
  > {@link #INSET} from what is behind it.
- **L100-L100** [Javadoc] → `public static int inset(IBlockAccess world, BlockPos pos, EnumFacing facing)`
  > 8 minus the radius of a Dynamic Trees branch behind it (4 to 8), 0 against anything else.
- **L136-L136** [Javadoc] → `public static boolean canStay(IBlockAccess world, BlockPos pos, EnumFacing facing)`
  > A full face behind it, or a Dynamic Trees branch of radius {@link #MIN_BRANCH_RADIUS} or more.
- **L143-L143** [Javadoc] → `private static int branchRadius(IBlockState state)`
  > A Dynamic Trees branch's {@code radius} (by property, not class), 0 for anything else.
- **L190-L190** [Javadoc] → `public boolean canGrow(World world, BlockPos pos, IBlockState state, boolean isClient)`
  > A stage on, or from the last into the small mushroom when its support would hold one.

### `Compost`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/Compost.java`

- **L28-L28** [Javadoc] → `public static void init()`
  > Init: hands the chances to Village &amp; Pillage's composter, if it is installed.

### `Content`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/Content.java`

- **L27-L27** [Javadoc] → `private static final Map<Item, Map<Integer, String>> ITEM_MODELS`
  > item -> (metadata -> model name under this mod's {@code models/item/}), in registration order
- **L30-L30** [Javadoc] → `private static final List<Block> BLOCKS`
  > Every block registered through here, for the blockstate check.
- **L38-L38** [Javadoc] → `public static final com.canoestudio.retrofuturecore.wood.WoodRegistrar WOOD`
  > This mod's names for Backport Core's wood sets ({@code wood.WoodSet}): blocks harvested by axes, items, models.
- **L65-L70** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, @Nullable String tool)`
  > Names and registers a block. Its item, if it has one, is registered separately with
  > {@link #registerBlockItem} in the item event.
  >
  > @param tool the harvest tool ("axe", "pickaxe", "shovel"), or null for none
- **L82-L82** [Javadoc] → `public static ItemBlock registerBlockItem(IForgeRegistry<Item> registry, Block block)`
  > Registers a plain {@link ItemBlock} for a block, with its model at metadata 0.
- **L88-L88** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers a given item for a block, under the block's name, with its model at metadata 0.
- **L104-L104** [Javadoc] → `public static <I extends Item> I item(IForgeRegistry<Item> registry, String name, I item)`
  > Names and registers an item, with its model at metadata 0.
- **L114-L114** [Javadoc] → `public static void model(Item item, int meta, String model)`
  > Asks the client for one more model: {@code models/item/<model>.json} for this metadata.
- **L124-L124** [Javadoc] → `public static Map<Item, Map<Integer, String>> itemModels()`
  > @return every item model request, for the client and the self-test
- **L129-L129** [Javadoc] → `public static List<Block> blocks()`
  > @return every block registered through here
- **L134-L134** [Javadoc] → `private static final List<Block> MULTIPART`
  > Blocks drawn from a multipart-only blockstate: every state maps to the one model name "multipart".
- **L137-L143** [Javadoc] → `public static void multipart(Block block)`
  > Declares that a block's blockstate file is multipart-only.
  >
  > <p>The client then maps every state to one model name instead of one per state - the parts are
  > picked from the state when drawn, so nothing is lost, and a block whose states multiply (water's
  > LEVEL alone is 16) never asks the model loader for thousands of identical models.
- **L149-L149** [Javadoc] → `private static final List<Block> MULTIPART_FILES`
  > Blocks whose blockstate file is multipart, however the client maps their states.
- **L152-L155** [Javadoc] → `public static void multipartFile(Block block)`
  > Declares that a block's blockstate file is multipart while its states map to variant strings as
  > usual (walls: the parts are picked by {@code up}, {@code north}, ...), for the asset check.
- **L168-L168** [Javadoc] → `private static final Map<Block, IProperty<?>[]> IGNORED`
  > Properties the client's state mapper leaves out, per block (slabs' and walls' pinned variants).
- **L171-L171** [Javadoc] → `public static void ignoreProperties(Block block, IProperty<?>... properties)`
  > Declares properties a block's blockstate file does not mention; the client and the self-test skip them.
- **L184-L184** [Javadoc] → `private static final Map<String, SoundEvent> SOUNDS`
  > Every sound event made through {@link #sound}, registered in the sound registry event.
- **L187-L191** [Javadoc] → `public static synchronized SoundEvent sound(String name)`
  > @return our sound event {@code <modid>:<name>} (sounds.json's key, such as {@code block.tuff.break}),
  > made on first use. Blocks register before sounds, so a block may hold the event before it is
  > registered; it is registered with the rest in the sound event.
- **L202-L202** [Javadoc] → `public static SoundType soundType(String name, float volume, float pitch)`
  > @return a sound type from our five events {@code block.<name>.break/step/place/hit/fall}

### `DappledForestLayer`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/DappledForestLayer.java`

- **L26-L26** [Javadoc] → `static final int CHANCE`
  > A cool plains cell in this many becomes dappled forest.
- **L28-L28** [Javadoc] → `static final int COOL`
  > {@code GenLayerBiome}'s climate for the cool list.
- **L37-L37** [Javadoc] → `public static void register()`
  > Pre-init: the event is on Forge's terrain bus, which annotations do not reach.
- **L64-L68** [Javadoc] → `static boolean insert(GenLayer[] tops, BiomeDappledForest dappled, long seed) throws IllegalAccessException`
  > Finds vanilla's {@link GenLayerBiome} below the final layers, through every {@code GenLayer} field of every layer
  > (vanilla's {@code parent}, {@link GenLayerRiverMix}'s biome input, and other mods' wrappers), and puts
  > {@link Dappled} in its place wherever a layer reads it.
- **L121-L121** [Javadoc] → `private static synchronized java.util.List<Field> layerFields(Class<?> cls)`
  > Every instance field of a layer class and its superclasses that can hold a {@link GenLayer}.
- **L139-L139** [Javadoc] → `static final class Dappled extends GenLayer`
  > {@link GenLayerBiome}'s output, with one cool plains cell in {@link #CHANCE} made dappled forest.
- **L148-L148** [Javadoc] → `Dappled(GenLayer biomes, @Nullable GenLayer climate, int dappled, double weight)`
  > @param biomes {@link GenLayerBiome} in a world (any layer in the self-test)
- **L159-L159** [Javadoc] → `private boolean roll()`
  > One cool plains cell's roll, after {@code initChunkSeed}: at weight 1 the one draw it always made.

### `LeafLitter`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/LeafLitter.java`

- **L18-L18** [Javadoc] → `static Block block()`
  > @return Tricky Trials' leaf litter, or null when it is not in this game

### `Owners`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/Owners.java`

- **L17-L17** [Javadoc] → `public static final String VILLAGE_AND_PILLAGE`
  > Bad Omen, raids, Raid Omen and the ominous bottle; the loom, smithing table, lantern, composter.
- **L19-L19** [Javadoc] → `public static final String BUZZY_BEES`
  > Honeycomb (copper waxing), bees.
- **L21-L21** [Javadoc] → `public static final String NETHER_UPDATE`
  > Netherite, chains, crimson and warped wood.
- **L23-L23** [Javadoc] → `public static final String CAVES_AND_CLIFFS`
  > Copper, tuff, the lightning rod, moss.
- **L25-L25** [Javadoc] → `public static final String WILD_UPDATE`
  > Mangrove wood and swamps, chest boats.
- **L27-L27** [Javadoc] → `public static final String TRAILS_AND_TALES`
  > Decorated pots and sherds, armor trims, hanging signs, cherry and bamboo wood, camels.
- **L29-L29** [Javadoc] → `public static final String TRICKY_TRIALS`
  > Leaf litter, shelves (1.21).
- **L32-L32** [Javadoc] → `public static final String[] OXIDATION`
  > The four oxidation stages, in order, as vanilla names their blocks' prefixes.
- **L38-L38** [Javadoc] → `public static boolean present(String owner)`
  > @return true if the owning mod is installed
- **L43-L43** [Javadoc] → `public static boolean copy(String path)`
  > @return true if this mod should register its own copy of an owned block
- **L48-L48** [Javadoc] → `public static Block block(String path)`
  > @return the owner's block if it provides it, else ours; null if neither is registered
- **L54-L57** [Javadoc] → `public static Item item(String owner, String name)`
  > @return the item {@code owner:name} if the owner is installed and has it, else ours under this mod's
  > id; null if neither exists
- **L69-L69** [Javadoc] → `public static Potion effect(String owner, String name)`
  > As {@link #item}, for effects.
- **L83-L87** [Javadoc] → `public static Item ours(String name)`
  > Looks up another stream's item by name, so streams never link against each other's classes.
  >
  > @return this mod's item {@code name}, or null when its stream is switched off
- **L93-L93** [Javadoc] → `public static Block ourBlock(String name)`
  > As {@link #ours(String)}, for blocks.

### `PoplarContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/PoplarContent.java`

- **L38-L42** [Javadoc] → `public static final SoundType RED_SHRUB`
  > 26.3's {@code SoundType.RED_SHRUB}: break and place only. Its step, hit and fall are {@code EMPTY}; they are
  > never played (it breaks at once, and steps and falls sound the block under it), so vanilla's grass events
  > stand in for them.
- **L46-L46** [Javadoc] → `public static final SoundType SHELF_MUSHROOM`
  > 26.3's {@code SoundType.SHELF_MUSHROOM}: its hit is {@code EMPTY}, never played (it breaks at once).
- **L52-L52** [Javadoc] → `public static WoodSet set`
  > Null when the stream is off.
- **L61-L61** [Javadoc] → `public static BlockShelfMushroomSprout shelfMushroomSprout`
  > The shelf mushroom still growing: no item, drops nothing (Dynamic Trees - Backport's young poplars carry it).
- **L63-L63** [Javadoc] → `public static BiomeDappledForest biome`
  > Null when the stream is off or the biome is switched off.
- **L73-L76** [Javadoc] → `public static void preInit(boolean client)`
  > Pre-init: this mod ships these first (26.3), so it owns them in Backport Core's table; on a client, the models and
  > renderers (a class a dedicated server never loads).
- **L92-L92** [Javadoc] → `public static void init()`
  > Init: compost chances to Village &amp; Pillage's composter, the wandering trader's poplar trades.
- **L200-L204** [Javadoc] → `private static void rtgTerrain(Biome biome, String template)`
  > Realistic Terrain Generation builds only biomes registered with it, and makes any other one plains. Backport
  > Core's {@code RtgBiomes} (1.4.5) registers this biome on the terrain of the vanilla biome named here; reached by
  > name, so with an older Core the biome simply stays RTG's patch biome in RTG worlds.

### `PoplarFeatures`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/PoplarFeatures.java`

- **L39-L39** [Javadoc] → `public static final int BASE_HEIGHT`
  > {@code poplar_trunk_placer}'s base height: the shortest poplar.
- **L48-L48** [Javadoc] → `private static final int[] TREE_WEIGHTS`
  > {@code trees_dappled_forest}'s weights, in its order: red, orange, yellow (with leaf litter), spruce, fallen.
- **L62-L62** [Javadoc] → `private static int trapezoid(Random rand, int min, int max)`
  > {@code TrapezoidInt(min, max, plateau 0)}: two draws, peaked in the middle.
- **L74-L74** [Javadoc] → `private static final class Tree`
  > What a tree placed: its trunk blocks (with the dirt under it) and its leaves.
- **L93-L96** [Javadoc] → `void leaf(BlockPos pos, IBlockState state)`
  > {@code FoliagePlacer.tryPlaceLeaf}: leaves keep a water source there (26.3 sets {@code waterlogged}); flowing
  > water is replaced.
- **L103-L108** [Javadoc] → `public static boolean tree(World world, Random rand, BlockPos origin, BlockPoplarLeaves.Color color, boolean leafLitter)`
  > Places one poplar with its trunk at {@code origin}, as {@code TreeFeature.place}.
  >
  > @param leafLitter the worldgen trees' {@code _leaf_litter} form, with leaf litter around its foot
  > @return false if it did not fit (nothing is placed then)
- **L113-L116** [Javadoc] → `public static boolean tree(World world, Random rand, BlockPos origin, BlockPoplarLeaves.Color color, boolean leafLitter, boolean worldgen)`
  > As {@link #tree(World, Random, BlockPos, BlockPoplarLeaves.Color, boolean)}. worldgen: where Dynamic Trees has
  > the poplar but refuses the spot, nothing grows (true), or the static poplar does, as a sapling's growth (false).
- **L171-L171** [Javadoc] → `private static int radius(Random rand)`
  > The weighted radius list: 5 (weight 5), 6 (5), 7 (1), 8 (1).
- **L177-L177** [Javadoc] → `private static int maxFreeHeight(World world, int maxHeight, BlockPos origin)`
  > {@code getMaxFreeTreeHeight} with {@code two_layers_feature_size(limit 1, lower 0, upper 2)}, vines ignored.
- **L194-L194** [Javadoc] → `private static BlockPos trunk(World world, Random rand, int treeHeight, BlockPos origin, Tree tree)`
  > {@code PoplarTrunkPlacer.placeTrunk}: @return the foliage attachment point
- **L214-L214** [Javadoc] → `private static List<EnumFacing> shuffledHorizontal(Random rand)`
  > {@code Direction.allShuffled} ({@code Util.shuffle}), then the horizontal ones in that order.
- **L231-L231** [Javadoc] → `private static void soilBeneath(World world, BlockPos pos, Tree tree)`
  > {@code soil_beneath_tree}: dirt, unless it is already dirt, coarse dirt, podzol, mud or moss.
- **L247-L247** [Javadoc] → `private static void foliage(World world, Random rand, Tree tree, BlockPos at, int foliageHeight, int leafRadius)`
  > {@code PoplarFoliagePlacer.createFoliage} (offset 0, a single trunk).
- **L317-L317** [Javadoc] → `private static void tryLeaf(World world, Tree tree, BlockPos pos)`
  > {@code FoliagePlacer.tryPlaceLeaf}: not over persistent (player-placed) leaves, on a valid tree position.
- **L333-L333** [Javadoc] → `private static List<BlockPos> sortedByY(Set<BlockPos> positions)`
  > {@code TreeDecorator.Context}'s order: by height, stable, from vanilla's hash set order.
- **L345-L351** [Javadoc] → `private static void leafLitter(World world, Random rand, List<BlockPos> logs, int tries, int radius, int height, boolean four)`
  > {@code PlaceOnGroundDecorator} with leaf litter: {@code tries} random spots in the box around the tree's lowest
  > layer (widened by {@code radius}, {@code height} up and down); a spot with a full solid block, air (or vine)
  > above, and nothing but leaves over it gets a leaf litter of one of the provider's states.
  >
  > @param four the second provider, which has four-piece litter too (16 states, not 12)
- **L387-L387** [Javadoc] → `private static IBlockState litterState(Block litter, EnumFacing facing, int amount)`
  > A leaf litter state by property name, so the owner's block and our copy both work.
- **L401-L407** [Javadoc] → `public static void shelfMushrooms(World world, Random rand, List<BlockPos> logs, float probability, int minDy, int maxDy)`
  > {@code ShelfMushroomDecorator}: with chance {@code probability}, shelf mushrooms on the lowest logs. A standing
  > tree: two neighboring sides picked once, each log {@code minDy} to {@code maxDy} above the trunk's bottom (26.3's 1
  > to 4; a Dynamic Trees poplar's bottom two, 0 to 1) tries them in order (a quarter each) and takes the first that is
  > free, not wet and has no mushroom under it. A fallen log: both long sides of every log, a quarter each, never
  > beside another mushroom.
- **L449-L449** [Javadoc] → `private static List<BlockPos> dynamicTrunk(World world, BlockPos origin)`
  > A Dynamic Trees trunk from its first log up: the blocks with a {@code radius}, as a branch has.
- **L470-L473** [Javadoc] → `public static int wantedRadius(int i, int top, int height)`
  > The radius at least the {@code i}th trunk log (from the bottom) grows to, with mushrooms up to log {@code top} of
  > {@code height}: 8 to the mushrooms, two less a log above, never the top two logs; -1 once nothing more changes.
- **L482-L482** [Javadoc] → `public static final int DT_SHELF_MIN`
  > A Dynamic Trees poplar's shelf mushrooms: its bottom two logs (Dynamic Trees - Backport's slimmer poplar).
- **L486-L492** [Javadoc] → `static void fullTrunkUnderMushrooms(World world, List<BlockPos> trunk)`
  > A shelf mushroom sits against a whole log; a Dynamic Trees trunk is thinner, so the logs up to the highest mushroom
  > grow a full log thick, and each log above two sizes thinner than the one below it, until the trunk's own thickness
  > takes over; the top two logs (and the leaves they feed) stay as grown. Dynamic Trees - Backport's
  > {@code Decorators} does the same for the poplars it grows itself. Only ever thicker (Dynamic Trees only thickens
  > a branch).
- **L519-L519** [Javadoc] → `private static boolean mushroomSpot(World world, BlockPos pos)`
  > {@code isBlockReplaceableWithShelfMushroom}: replaceable, and no water there or beside it.
- **L551-L551** [Javadoc] → `public static boolean fallenTree(World world, Random rand, BlockPos origin)`
  > {@code FallenTreeFeature.place} for {@code fallen_poplar_tree}: always true, as vanilla's.
- **L625-L628** [Javadoc] → `public static void vegetation(World world, Random rand, BlockPos corner, Biome biome)`
  > The dappled forest's 26.3 vegetal step for the chunk whose decoration corner is {@code corner} (1.12.2's
  > {@code chunkPos}; positions are drawn from {@code corner + 8}).
- **L706-L706** [Javadoc] → `private static void patch(World world, Random rand, BlockPos center, int tries, IBlockState state)`
  > {@code count, offset(trapezoid 7, 3, 7), air}, then {@code simple_block}: placed where it can stand.
- **L724-L724** [Javadoc] → `private static boolean saplingSurvives(World world, BlockPos pos)`
  > {@code would_survive poplar_sapling}.
- **L734-L734** [Javadoc] → `static int oceanFloor(World world, int x, int z)`
  > {@code OCEAN_FLOOR}: one above the highest block that blocks motion (leaves too), fluids not counted.
- **L747-L747** [Javadoc] → `static int motionBlocking(World world, int x, int z)`
  > {@code MOTION_BLOCKING}: as {@link #oceanFloor}, fluids counted.
- **L760-L760** [Javadoc] → `static int motionBlockingNoLeaves(World world, int x, int z)`
  > {@code MOTION_BLOCKING_NO_LEAVES}.
- **L773-L773** [Javadoc] → `static int worldSurface(World world, int x, int z)`
  > {@code WORLD_SURFACE_WG}: one above the highest block that is not air.
- **L785-L785** [Javadoc] → `static boolean validTreePos(World world, BlockPos pos)`
  > {@code TreeFeature.validTreePos}: air, or a block in {@code #replaceable_by_trees}.
- **L801-L801** [Javadoc] → `private static boolean isFree(World world, BlockPos pos)`
  > {@code TrunkPlacer.isFree}: a valid tree position or a log.

### `BoatContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/boat/BoatContent.java`

- **L24-L24** [Javadoc] → `public static final BoatItems BOATS`
  > Our boat woods: poplar.
- **L35-L35** [Javadoc] → `public static void preInit()`
  > Our boats saved before Core 1.4.4 load as Core's, with or without poplar on.
- **L41-L41** [Javadoc] → `public static boolean chestBoats()`
  > @return true if chest boats exist in this game: Wild Update owns them (1.19)
- **L52-L52** [Javadoc] → `public static Item item(String wood, boolean chest)`
  > @return the item of a wood's boat, or null if that boat is not in this game

### `PoplarClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/client/PoplarClient.java`

- **L40-L40** [Javadoc] → `private static final TextureAtlasSprite[][] SPRITES`
  > [color][1-4]: {@code particle/red_poplar_1} to {@code yellow_poplar_4}.
- **L54-L54** [Javadoc] → `public static void leaf(World world, BlockPos pos, Random rand, BlockPoplarLeaves.Color color)`
  > Called from the leaves' random display tick: one leaf just under the block ({@code spawnParticleBelow}).
- **L65-L65** [Javadoc] → `public void registerModels(ModelRegistryEvent event)`
  > A model for every item model request, and the state mappers for pinned and multipart blocks.
- **L98-L102** [Javadoc] → `public void fog(EntityViewRenderEvent.FogColors event)`
  > The dappled forest's fog color, {@code #CCD8E2}, blended in by how much of the area around the camera
  > (a 5x5 of 4-block cells, as modern fog samples biomes) is dappled forest, with the overworld's
  > day-night darkening applied as 1.12.2 applies it to its own fog color.
- **L139-L143** [Javadoc] → `static final class Leaf extends Particle`
  > 26.3's {@code FallingLeavesParticle.PoplarProvider}: gravity 0.07 (x 1.2 x 0.0025), wind 10, swirl on,
  > flow-away off, size 2 x (0.05 or 0.075), falling at 0.021 from the start; lives up to 300 ticks and is
  > gone when it lands or stops against something.

### `AxeStripping`

`src/main/java/com/canoestudio/retrofuturegamedrops/poplar/wood/AxeStripping.java`

- **L28-L28** [Javadoc] → `public static final SoundEvent STRIP`
  > 1.13's {@code item.axe.strip}; 1.12.2 has no stripping sound.
- **L33-L33** [Javadoc] → `private static final java.util.List<java.util.function.Function<IBlockState, IBlockState>> RULES`
  > Rules that need the whole state (vanilla logs keep their wood in metadata); null means "not mine".
- **L50-L50** [Javadoc] → `public static void addRule(java.util.function.Function<IBlockState, IBlockState> rule)`
  > Adds a stripping rule for states a block-to-block pair cannot express.
- **L55-L55** [Javadoc] → `public static IBlockState stripped(IBlockState state)`
  > @return the stripped form of a state, or null if no rule of ours strips it

### `BlockSoftSlab`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/BlockSoftSlab.java`

- **L126-L126** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, net.minecraft.util.EnumFacing facing, float hitX, float hitY, float hitZ, int meta, net.minecraft.entity.Ent`
  > The item's metadata is the dye's; vanilla's placement then picks the half.
- **L152-L152** [Javadoc] → `abstract Half halfFor(EnumDyeColor c)`
  > The half slab of the same material and color, as an item.
- **L170-L170** [Javadoc] → `public static final class Half extends BlockSoftSlab`
  > A half slab.
- **L195-L195** [Javadoc] → `boolean has(EnumDyeColor c)`
  > @return whether this half slab has this color
- **L201-L201** [Javadoc] → `public static final class Double extends BlockSoftSlab`
  > Two halves of one color in one space.

### `BlockSoftStairs`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/BlockSoftStairs.java`

- **L25-L25** [Javadoc] → `private static EnumDyeColor[] pending`
  > Set just before construction: {@code createBlockState} runs inside the super constructor.

### `BlockStrawBed`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/BlockStrawBed.java`

- **L36-L36** [Javadoc] → `private static final AxisAlignedBB[] PILLOW`
  > The pillow by the head part's facing: the half toward the head end.
- **L59-L59** [Javadoc] → `public static BlockPos other(IBlockState state, BlockPos pos)`
  > The other half: from the foot toward the head, from the head back.
- **L105-L105** [Javadoc] → `static void countSleep(EntityPlayer player)`
  > 26.3's {@code getSleepStat}: a night in a straw bed counts as one, not as a night in a bed.
- **L122-L125** [Javadoc] → `void breakBed(World world, BlockPos head)`
  > 26.4's {@code destroyOnUse} and {@code destroyOnLeave}: {@code destroyBlock} without a drop, so the break particles
  > and the sound set's break sound (break_leave since 26.4 Pre-Release 2); the head takes the foot with it.
- **L267-L267** [Javadoc] → `public IBlockState withRotation(IBlockState state, net.minecraft.util.Rotation rot)`
  > As 1.12.2's bed: a rotated structure turns both halves, so each still points at the other.

### `EntityCushion`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/EntityCushion.java`

- **L77-L77** [Javadoc] → `void breakIfBurning()`
  > 26.3: fire in its space hurts it ({@code destroyIfInFire}), and lava does through its fluid.
- **L109-L109** [Javadoc] → `private static boolean hasAnchorBelow(World world, AxisAlignedBB box)`
  > A block whose outline reaches into the 1/64 under the cushion (fluids have no outline in 26.x).
- **L129-L129** [Javadoc] → `private static boolean isAnchorBuried(World world, AxisAlignedBB box)`
  > The bottom 1/64 of its space is fully covered by collision boxes: it would be inside a block.
- **L168-L168** [Javadoc] → `void dropItem(Entity causedBy)`
  > Breaks into its item (none for a creative player), with 26.3's sound and wool particles.
- **L271-L276** [Javadoc] → `private static boolean leaveWithoutStepping(EntityPlayer player, EntityCushion seat)`
  > Moving from one cushion to another: 1.12.2's {@code startRiding} first dismounts, and a living rider's dismount
  > teleports it to a free spot beside the old seat, so the player stood up there and then slid over to the new
  > cushion. This leaves the old seat as {@code Entity.dismountRidingEntity} does (no dismount spot), so the move
  > goes straight from seat to seat.
- **L296-L296** [Javadoc] → `public double getMountedYOffset()`
  > 26.3's attachment points: the seat at the cushion's top (0.25), the player's at 0.6 above its feet.

### `ItemSoftBlock`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/ItemSoftBlock.java`

- **L27-L27** [Javadoc] → `private final String shape`
  > {@code wool_stairs}, {@code concrete_slab}, ...

### `SoftBlocks`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/SoftBlocks.java`

- **L40-L40** [Javadoc] → `private static final List<SoundEvent> SOUNDS`
  > Before the sound fields: they add themselves to it.
- **L48-L48** [Javadoc] → `public static final SoundEvent strawBedBreak`
  > 26.3's break sound, still registered so a world saved before 26.4's change loads without a missing sound event.
- **L50-L50** [Javadoc] → `public static final SoundType STRAW_BED`
  > 26.4 Pre-Release 2: the straw bed's break sound is break_leave ({@code block_sound_set/straw_bed.json}).
- **L55-L55** [Javadoc] → `public static final Map<String, BlockSoftStairs[]> STAIRS`
  > material -> its stairs blocks (2 colors each), in dye order
- **L57-L57** [Javadoc] → `public static final Map<String, BlockSoftSlab.Half[]> SLABS`
  > material -> its two half slabs (8 colors each)
- **L93-L93** [Javadoc] → `public static BlockSoftStairs stairs(String material, EnumDyeColor c)`
  > @return the stairs block that has this color
- **L98-L98** [Javadoc] → `public static BlockSoftSlab.Half slab(String material, EnumDyeColor c)`
  > @return the half slab that has this color
- **L237-L237** [Javadoc] → `private static net.minecraft.item.crafting.Ingredient others(EnumDyeColor c, boolean stairs)`
  > The wool stairs (or slabs) of every color but {@code c}, as one ingredient.
- **L248-L248** [Javadoc] → `static String dyeOre(EnumDyeColor c)`
  > Forge's dye ore names: {@code dyeWhite}, {@code dyeLightGray}, ... (a dye's ore id is 15 - its color).
- **L264-L264** [Javadoc] → `public static net.minecraft.stats.StatBase sleepInStrawBed`
  > 26.3's {@code sleep_in_straw_bed}: counted instead of {@code sleep_in_bed} when the bed is a straw bed.
- **L268-L268** [Javadoc] → `public static void init()`
  > Init: the straw bed statistic, and the hand-offs to other family mods.
- **L291-L291** [Javadoc] → `static void unprotectLater(EntityItem item)`
  > The lightning-proof time of a dropped cushion: 20 ticks, then the item is ordinary again.

### `SoftColors`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/SoftColors.java`

- **L13-L13** [Javadoc] → `public static String modern(EnumDyeColor color)`
  > 26.3's name of a color ({@code light_gray}; 1.12.2 calls it {@code silver}).
- **L18-L18** [Javadoc] → `static EnumDyeColor[] range(int first, int count)`
  > The colors from {@code first}, {@code count} of them, in dye order.
- **L23-L23** [Javadoc] → `static PropertyEnum<EnumDyeColor> property(EnumDyeColor[] colors)`
  > A color property limited to these colors; its values sort in dye order.
- **L28-L28** [Javadoc] → `static int indexOf(EnumDyeColor[] colors, EnumDyeColor color)`
  > @return the index of {@code color} in {@code colors}, or -1

### `StrawBedSleep`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/StrawBedSleep.java`

- **L27-L27** [Javadoc] → `static final double SLEEP_HEIGHT`
  > 26.3 lays a sleeper on the foot's top (0.25); 1.12.2 lays one 0.125 above a 0.5625 bed.
- **L40-L40** [Javadoc] → `public static void onSetSpawn(PlayerSetSpawnEvent event)`
  > The spawn point is never set by a straw bed (the bed is still there while the sleeper wakes).
- **L48-L48** [Javadoc] → `public static void onWakeUp(PlayerWakeUpEvent event)`
  > Getting up breaks the bed, once 1.12.2 has finished waking the sleeper (it still reads the bed).
- **L79-L79** [Javadoc] → `public static void onPlayerTick(TickEvent.PlayerTickEvent event)`
  > A sleeper lies on the straw, not 0.3 above it. Both sides: the client moves its own player.
- **L92-L92** [Javadoc] → `public static void onBreakSpeed(PlayerEvent.BreakSpeed event)`
  > Shears cut wool stairs and slabs as fast as wool (5); a hoe is the straw bed's tool ({@code #mineable/hoe}).
- **L121-L124** [Javadoc] → `public static float hoeSpeed(ItemStack held)`
  > A hoe's speed on its blocks, as Wild Update gives sculk: its material's efficiency, plus Efficiency's bonus as
  > {@code EntityPlayer.getDigSpeed} adds it. 1 for anything else.

### `RenderCushion`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/client/RenderCushion.java`

- **L16-L16** [Javadoc] → `public class RenderCushion extends Render<EntityCushion>`
  > 26.3's {@code CushionRenderer} and {@code CushionModel}: one 16 x 4 x 16 box on a 64 x 64 texture per color.

### `SoftBlocksClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/softblocks/client/SoftBlocksClient.java`

- **L20-L20** [Javadoc] → `public final class SoftBlocksClient`
  > Item models per color, the straw bed's state mapper (occupied is not drawn) and the cushion's renderer.

### `BlockPotentSulfur`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/BlockPotentSulfur.java`

- **L34-L34** [Javadoc] → `public static final int WATER_BLOCKS`
  > Up to this many water blocks above make a pool (26.3's {@code ALLOWED_WATER_BLOCKS_ABOVE}).
- **L70-L70** [Javadoc] → `static boolean isWaterSource(IBlockAccess world, BlockPos pos)`
  > @return whether the position holds a still water source (a water block, or water kept in a block)
- **L79-L79** [Javadoc] → `public IBlockState validState(IBlockState state, IBlockAccess world, BlockPos pos)`
  > 26.3's {@code validBlockState}.
- **L119-L119** [Javadoc] → `private boolean refresh(World world, BlockPos pos, IBlockState state)`
  > Sets the valid state; @return whether it changed (the change calls {@link #onBlockAdded} itself)
- **L133-L133** [Javadoc] → `void started(World world, BlockPos pos, IBlockState state)`
  > 26.3's {@code onPlace}: an eruption starts with a block event (the clients' plume clock), its sound and a game event.

### `BlockShapedSlab`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/BlockShapedSlab.java`

- **L21-L21** [Javadoc] → `public boolean canHoldWater(IBlockState state, net.minecraft.world.IBlockAccess world, net.minecraft.util.math.BlockPos pos)`
  > 1.13+: a slab holds water, a double slab does not (Backport Core's adapter, with Fluidlogged API).
- **L30-L30** [Javadoc] → `public enum Variant implements IStringSerializable`
  > The only variant there is.
- **L40-L40** [Javadoc] → `Block half`
  > The half slab every one of these drops and is picked as; set once both halves exist.
- **L113-L113** [Javadoc] → `public Block half()`
  > @return the half slab (itself, or the double's half)
- **L118-L118** [Javadoc] → `public static class Half extends BlockShapedSlab`
  > The slab itself.
- **L131-L131** [Javadoc] → `public static class Double extends BlockShapedSlab`
  > Two slabs stacked into one block space.

### `BlockSulfurSpike`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/BlockSulfurSpike.java`

- **L56-L56** [Javadoc] → `private final Block growsOn`
  > The block a stalactite grows from (our sulfur).
- **L131-L131** [Javadoc] → `public Vec3d getOffset(IBlockState state, IBlockAccess world, BlockPos pos)`
  > 26.3's offset: up to an eighth of a block each way (the base's inset), the same for a whole column.
- **L171-L171** [Javadoc] → `public boolean canHarvestBlock(IBlockAccess world, BlockPos pos, EntityPlayer player)`
  > No tool needed (26.3 has no {@code requiresCorrectToolForDrops} here); a pickaxe is only faster.
- **L209-L209** [Javadoc] → `public static boolean isValidPlacement(IBlockAccess world, BlockPos pos, EnumFacing direction)`
  > @return whether a segment pointing {@code direction} at {@code pos} has something to hold on to
- **L245-L245** [Javadoc] → `public IBlockState placementState(IBlockAccess world, BlockPos pos, EnumFacing preferred, boolean mergeTips)`
  > Pointing the preferred way if it can hold on that way, else the other way (if neither, it does not survive).
- **L292-L292** [Javadoc] → `static void spawnFallingStalactite(IBlockState state, World world, BlockPos pos)`
  > Turns a stalactite, from {@code pos} down to its tip, into falling blocks; only the tip hurts.
- **L322-L322** [Javadoc] → `public void onEndFalling(World world, BlockPos pos, IBlockState falling, IBlockState hit)`
  > Where 1.12.2's falling block set it down: a stalactite cannot hang there, so it breaks with its landing sound.
- **L355-L355** [Javadoc] → `void growIfPossible(IBlockState state, World world, BlockPos pos, Random random)`
  > Grows the stalactite whose topmost segment is at {@code pos}, or the stalagmite under its tip, by one.

### `ItemSulfurDisc`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/ItemSulfurDisc.java`

- **L19-L19** [Javadoc] → `public int comparatorSignal()`
  > @return the comparator signal from a jukebox playing this disc (26.3's {@code comparator_output})
- **L24-L24** [Javadoc] → `public SoundEvent music()`
  > @return the disc's sound event (vanilla's getter is client-only)

### `PotentState`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/PotentState.java`

- **L5-L5** [Javadoc] → `public enum PotentState implements IStringSerializable`
  > 26.2's {@code potent_sulfur_state}: what the block does, from the water above and the block below.
- **L7-L7** [Javadoc] → `DRY, /** Water above: bubbles and nausea gas. */ WET, /** Water above, magma below, between eruptions. */ DORMANT, /** Water above, magma below, erupting. */ ERUPTING, /** Water above,`
  > No water source right above.
- **L9-L9** [Javadoc] → `WET, /** Water above, magma below, between eruptions. */ DORMANT, /** Water above, magma below, erupting. */ ERUPTING, /** Water above, a lava source below: erupting all the time. */ CONTINU`
  > Water above: bubbles and nausea gas.
- **L11-L11** [Javadoc] → `DORMANT, /** Water above, magma below, erupting. */ ERUPTING, /** Water above, a lava source below: erupting all the time. */ CONTINUOUS`
  > Water above, magma below, between eruptions.
- **L13-L13** [Javadoc] → `ERUPTING, /** Water above, a lava source below: erupting all the time. */ CONTINUOUS`
  > Water above, magma below, erupting.
- **L15-L15** [Javadoc] → `CONTINUOUS`
  > Water above, a lava source below: erupting all the time.

### `Reg`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/Reg.java`

- **L36-L36** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, String tool)`
  > Names and registers a block; @param tool the harvest tool, or null
- **L52-L52** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers an item for a block under the block's name, placed next to vanilla's block of that name.
- **L70-L70** [Javadoc] → `public static Map<Item, String> itemModels()`
  > item -> model name under {@code models/item/} (metadata 0)
- **L79-L79** [Javadoc] → `static void multipartFile(Block block)`
  > A block whose blockstate file is multipart (walls), for the asset check.
- **L88-L88** [Javadoc] → `static void ignoreProperties(Block block, IProperty<?>... properties)`
  > Properties the client's state mapper leaves out (slabs' one-value variant).
- **L97-L97** [Javadoc] → `public static synchronized SoundEvent sound(String name)`
  > @return our sound event {@code retrofuturegamedrops:<name>}, made on first use, registered in the sound event
- **L112-L112** [Javadoc] → `public static SoundType soundType(String name)`
  > @return a sound type from our five events {@code block.<name>.break/step/place/hit/fall}

### `Shapes`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/Shapes.java`

- **L32-L32** [Javadoc] → `public static Shapes register(IForgeRegistry<Block> registry, String prefix, Block base, boolean stairs, boolean slab, boolean wall)`
  > Registers the asked-for shapes of a base block.
- **L59-L59** [Javadoc] → `public void registerItems(IForgeRegistry<Item> registry)`
  > Registers the items: plain for stairs and wall, the joining {@link ItemSlab} for the slab.

### `SulfurContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/SulfurContent.java`

- **L51-L51** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.
- **L150-L150** [Javadoc] → `private static void shapes(IForgeRegistry<IRecipe> r, Block base, Shapes s)`
  > Vanilla's three shape recipes: 6 to 4 stairs, 3 to 6 slabs, 6 to 6 walls.

### `SulfurEvents`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/SulfurEvents.java`

- **L23-L23** [Javadoc] → `public static final DamageSource FALLING_STALACTITE`
  > 26.3's {@code falling_stalactite}: as an anvil, a helmet takes a quarter of it and wears for it.
- **L26-L29** [Javadoc] → `public void onAttack(LivingAttackEvent event)`
  > 1.12.2's falling block hurts as "a falling block"; a falling spike's tip is a falling stalactite in 26.3. The
  > hit is swapped for ours, same amount, when a falling spike is where it lands.
- **L59-L62** [Javadoc] → `public void onProjectile(ProjectileImpactEvent event)`
  > A thrown trident moving faster than 0.6 breaks the spike it hits (26.3's {@code onProjectileHit}). Any mod's
  > trident, by its entity name: Update Aquatic's when it is installed, nothing without one.

### `Thickness`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/Thickness.java`

- **L5-L5** [Javadoc] → `public enum Thickness implements IStringSerializable`
  > 26.3's {@code SpeleothemThickness}, in its order.

### `TilePotentSulfur`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/TilePotentSulfur.java`

- **L42-L42** [Javadoc] → `public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState)`
  > A modded block entity is replaced on every state change unless it says otherwise; this one lives with its block.
- **L119-L119** [Javadoc] → `static Random positional(World world, BlockPos pos)`
  > A fresh random from the seed and the position, as 26.3's {@code geyserPositional}.
- **L158-L158** [Javadoc] → `public static boolean notAffectedByGeysers(Entity e)`
  > 26.2's {@code #not_affected_by_geysers}: the ender dragon (and its parts).
- **L222-L222** [Javadoc] → `static boolean passable(IBlockAccess world, BlockPos pos, IBlockState state)`
  > 26.3's {@code isGeyserPassableBlock}: air, water, or anything without a collision box.
- **L230-L230** [Javadoc] → `public static BlockPos findGasSource(IBlockAccess world, BlockPos origin)`
  > @return the first open block above up to four water blocks over the sulfur (the pool's surface), or null
- **L261-L261** [Javadoc] → `public static boolean canBeReachedByGas(World world, BlockPos source, Vec3d eye)`
  > 26.3's {@code canBeReachedByNoxiousGas}.
- **L295-L295** [Javadoc] → `List<Entity> plumeEntities()`
  > For the self-test: the entities a launch would push.

### `Particles`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/client/Particles.java`

- **L41-L41** [Javadoc] → `abstract static class Modern extends Particle`
  > 26.3's particle tick.
- **L101-L101** [Javadoc] → `static final class Bubble extends Modern`
  > {@code SulfurBubbleParticle}: rises until it leaves the water, three blocks up or stops rising, growing.
- **L149-L149** [Javadoc] → `static final class TilePotentSulfurAccess`
  > Water at a position, as the block sees it (Backport Core's kept water included).
- **L156-L156** [Javadoc] → `abstract static class Emitter extends Particle`
  > An emitter that draws nothing.
- **L179-L179** [Javadoc] → `static final class GasCloud extends Emitter`
  > {@code NoxiousGasCloudParticle}: for 20 ticks, every second tick, gas at a random reachable point.
- **L204-L204** [Javadoc] → `abstract static class AshSmoke extends Modern`
  > 26.3's {@code BaseAshSmokeParticle} setup.
- **L230-L230** [Javadoc] → `static final class Gas extends AshSmoke`
  > {@code NoxiousGasParticle}: drifts up, fading out over its second half.
- **L251-L251** [Javadoc] → `static final class Eruption extends Emitter`
  > {@code GeyserEruptionParticle}: one second of base (every 2 ticks), plume (every tick) and poof (every 10).
- **L286-L286** [Javadoc] → `static final class Base extends AshSmoke`
  > {@code GeyserBaseParticle} (and the poof, with its own frames and impulse): a burst at the surface.
- **L299-L299** [Javadoc] → `static final class Plume extends Modern`
  > {@code GeyserPlumeParticle}: shoots up five blocks per water block, spraying outward and growing as it goes.

### `SulfurClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/client/SulfurClient.java`

- **L21-L21** [Javadoc] → `public final class SulfurClient`
  > The stream's client setup: item models, the slabs' state mapper and the particle frames.

### `SulfurParticles`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfur/client/SulfurParticles.java`

- **L12-L12** [Javadoc] → `public static void bubble(World world, double x, double y, double z)`
  > 26.3's {@code sulfur_bubbles}: a bubble rising through the water above the block.
- **L17-L17** [Javadoc] → `public static void gasCloud(World world, BlockPos source)`
  > 26.3's {@code noxious_gas_cloud}: puffs gas over the pool's surface for a second.
- **L22-L22** [Javadoc] → `public static void geyser(World world, double x, double y, double z, int waterBlocks)`
  > 26.3's {@code geyser}: one second of plume, base and poof particles.

### `BiomeSulfurCaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/BiomeSulfurCaves.java`

- **L36-L36** [Javadoc] → `static List<SpawnListEntry> monsters()`
  > 26.3's monster spawns in order; the sulfur cube only once it is registered (stream 3).

### `Deferred`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Deferred.java`

- **L20-L20** [Javadoc] → `static final int SPIKE_REACH`
  > How far a spike's work reaches sideways from its spot: the base patch, one step and two random ones.
- **L22-L22** [Javadoc] → `static final int SPIKE_HEIGHT`
  > And up and down: the scan (12) and a two-block spike with its root.

### `Features`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Features.java`

- **L25-L25** [Javadoc] → `final int bx, bz`
  > The area's far edges (exclusive): ax + 32 and az + 32 in population, the queued box's for deferred work.
- **L30-L30** [Javadoc] → `private final java.util.List<BlockPos> placedSpikes`
  > Every spike segment this run placed, for {@link #settleSpikes}.
- **L59-L59** [Javadoc] → `boolean inColumns(BlockPos p, int r)`
  > @return true if the columns within {@code r} of {@code p} are all in the area
- **L64-L64** [Javadoc] → `IBlockState get(BlockPos p)`
  > The block, or bedrock outside the area (never replaced, never air).
- **L79-L79** [Javadoc] → `boolean solid(BlockPos p)`
  > 26.x's {@code solid} predicate: the legacy "solid" of a block.
- **L85-L88** [Javadoc] → `boolean ground(BlockPos p)`
  > Ground for a sulfur spring and its tuff: {@link #solid}, but never a tree or a plant. 1.12.2 counts leaves as
  > solid, so the spring's ground check and tuff scan would take a forest canopy for ground and build on the trees.
- **L94-L94** [Javadoc] → `static boolean vegetation(IBlockState s)`
  > @return true for what grows on the ground: leaves, logs, plants, vines, cacti, pumpkins and melons
- **L106-L106** [Javadoc] → `static boolean treeBlock(IBlockState s)`
  > @return true for a tree's own blocks: leaves, logs and what hangs from them
- **L134-L134** [Javadoc] → `int height()`
  > {@code height_range} uniform from the bottom to y 256, in this world's heights.
- **L146-L149** [Javadoc] → `void rootedSprings(int x0, int z0)`
  > Count 1-2, in square, height uniform; scan up through air at most 12 to a solid ceiling, one down; in the biome;
  > then {@code root_system} with the sulfur spring as its tree ({@link Springs}).
- **L167-L171** [Javadoc] → `void pools(int x0, int z0)`
  > Count 256, in square, height uniform; on a solid block; scan up (anything) at most 32 to air, one down; that block
  > must be sulfur; in the biome. Then a water lake with a sulfur barrier, then wet potent sulfur on the first solid
  > block with water above, scanning down at most 4.
- **L195-L195** [Javadoc] → `boolean lake(BlockPos origin)`
  > 26.3's {@code LakeFeature} with water, a sulfur barrier, never touching sulfur spikes.
- **L280-L280** [Javadoc] → `static boolean cannotReplace(IBlockState s)`
  > {@code #features_cannot_replace}: bedrock, spawners, chests, end portal frames, reinforced deepslate, ...
- **L292-L292** [Javadoc] → `void spikeClusters(int x0, int z0)`
  > Count 48-96, in square, height uniform, in the biome: {@code speleothem_cluster}.
- **L303-L307** [Javadoc] → `void spikes(int x0, int z0)`
  > Count 192-256, in square, height uniform, then count 1-5 each, offset by clamped normals (3, 0.6, 3), in the
  > biome; then one of two {@code speleothem}s: scanning down to a floor (one up) or up to a ceiling (one down) through
  > air or water, at most 12.
- **L331-L331** [Javadoc] → `void single(BlockPos p, boolean down)`
  > The {@code sulfur_spike} placement after its biome filter: scan to a floor or ceiling, then the speleothem.
- **L368-L368** [Javadoc] → `BlockPos scan(BlockPos start, EnumFacing dir, int maxSteps, Scan allowed, Scan target)`
  > 26.x's {@code EnvironmentScanPlacement}.
- **L390-L390** [Javadoc] → `static IBlockState with(IBlockState state, String property, String value)`
  > A state with a property set by its names, or the state as it was.
- **L409-L409** [Javadoc] → `void placeSpike(BlockPos p, IBlockState state)`
  > Places a spike state, keeping water that is there (Core's waterlogging).
- **L422-L427** [Javadoc] → `void settleSpikes()`
  > 26.3 shapes every placed segment from its neighbors (a placed block's updateShape); worldgen here places them with no
  > updates, and overlapping clusters can cut a pair or a column in two. Each segment this run placed takes the thickness
  > its neighbors give it, a few rounds so a change carries along a column: two tips stacked on each other become a
  > frustum under a tip, and a merged tip whose other half is gone becomes a plain tip.

### `LegacyRegions`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/LegacyRegions.java`

- **L21-L21** [Javadoc] → `static int[] patch(long seed, int cellX, int cellZ)`
  > A patch: its center and radius, or null where the cell has none.
- **L27-L27** [Javadoc] → `static int[] patch(long seed, int cellX, int cellZ, double weight)`
  > {@link #patch} under a given weight: 1 is the cell's own roll, other weights add or drop cells by a second hash.
- **L43-L43** [Javadoc] → `static boolean inPatch(long seed, int x, int z)`
  > @return true if the column is inside a patch by the noise alone (no biome or depth check)
- **L72-L72** [Javadoc] → `static int[] nearest(long seed, int x, int z, int cells)`
  > The patch nearest a column, searching the cells around it; for tests and {@code /locate}-like lookups.
- **L122-L129** [Javadoc] → `static void locator()`
  > {@code /locate biome} in a world without 1.18 terrain: 1.12.2's column biomes know nothing under ground, so this
  > answers {@code sulfur_caves} where {@link #mask} would put the sulfur caves (the ground from Core's
  > {@code TerrainHeights}, without loading chunks; sea level where it has no answer), within 32 blocks of the height the
  > search asks, and the sources before this one (else the world's layers) everywhere else. Not in Caves &amp;
  > Cliffs' 1.18 terrain, with or without its own sulfur caves: there these patches are not made, and its own source
  > answers.
- **L171-L171** [Javadoc] → `private static boolean ccRegion(World world, int x, int y, int z)`
  > Caves &amp; Cliffs' own lush and dripstone regions in 1.12 terrain win where they meet ours.

### `ModernClimate`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/ModernClimate.java`

- **L26-L26** [Javadoc] → `private static final Map<World, Object[]> STATE`
  > Per world: {source, columns}; the columns are ours, the source the terrain's (used under its lock).
- **L36-L36** [Javadoc] → `/** @return whether the world is made by Caves &amp`
  > @return true for a world with Caves &amp; Cliffs' 1.18 terrain, whose own climate places the sulfur caves
- **L37-L37** [Javadoc] → `static boolean onModernTerrain(World world)`
  > @return whether the world is made by Caves &amp; Cliffs' 1.18 terrain (its own sulfur caves or not)
- **L105-L105** [Javadoc] → `static boolean[] mask(World world, int x, int z, int min, int height)`
  > The column's mask by 26.2's box, quart by quart, as 1.18's biome lookup reads it.

### `Noise`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Noise.java`

- **L9-L9** [Javadoc] → `static final double SCALE`
  > Scales the summed octaves so the bands come out sulfur 38%, cinnabar 38%, stone 24% (2.4 million samples).
- **L17-L17** [Javadoc] → `static double value2(long seed, double x, double z)`
  > 2D value noise, 0 to 1.
- **L26-L26** [Javadoc] → `static double gradient(long worldSeed, int x, int y, int z)`
  > The bands' gradient at a block, centered on 0.
- **L57-L57** [Javadoc] → `static final class Perlin`
  > Ken Perlin's improved noise, -1 to 1, with a random offset.

### `Speleothems`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Speleothems.java`

- **L19-L19** [Javadoc] → `void single(BlockPos origin)`
  > Defaults: taller 0.2, directional spread 0.7, spread radius 2 and 3 both 0.5.
- **L60-L64** [Javadoc] → `void cluster(BlockPos origin)`
  > 26.3's sulfur_spike_cluster: search 12, height 1-4, wetness 0, density 0.3-0.7, radius 2-8 each way, layer
  > thickness 2-4, height deviation 3, stalagmite and stalactite within 1 of each other, 0.1 at the edge rising over
  > 3 blocks, height bias over 8.
- **L124-L124** [Javadoc] → `private Integer edge(BlockPos pos, EnumFacing dir)`
  > 26.x's {@code Column.scan} one way: through air or water, at most 11 steps, to a block that is neither.
- **L186-L186** [Javadoc] → `private void grow(BlockPos start, EnumFacing tip, int length, boolean merged)`
  > {@code growSpeleothem}: base, middles, frustum, tip from the root along the tip direction, if rooted in base.

### `Springs`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/Springs.java`

- **L37-L37** [Javadoc] → `boolean rootSystem(BlockPos origin)`
  > 26.3's {@code RootSystemFeature.place}.
- **L66-L66** [Javadoc] → `private int surface(BlockPos p)`
  > {@code WORLD_SURFACE}: one above the highest block that is not air.
- **L113-L113** [Javadoc] → `private static boolean rootReplaceable(IBlockState s)`
  > {@code #azalea_root_replaceable}: overworld stone, substrate (dirt, mud, moss, grass), terracotta, sands, ...
- **L128-L128** [Javadoc] → `boolean spring(BlockPos at)`
  > The weighted spring: tuff, then the template.
- **L176-L179** [Javadoc] → `private boolean treesInReach(BlockPos at, int r)`
  > @return true if a tree's leaves or logs stand within {@code r} blocks of {@code at} (the spring's template box)
  >     from the ground up four blocks, where the template's rim, spikes and air go
- **L195-L195** [Javadoc] → `private int trapezoid(int r)`
  > {@code trapezoid} from -r to r with no plateau: a triangle.
- **L208-L208** [Javadoc] → `static final class Template`
  > A 26.3 structure file: its size, palette (by 26.3 name) and blocks.
- **L247-L250** [Javadoc] → `void place(Features f, BlockPos origin, int rotation)`
  > {@code TemplateFeature.place}: rotation 0-3 clockwise quarter turns; the corner moves so the template's
  > middle is at {@code origin}.
- **L330-L334** [Javadoc] → `private static void thickenSpikes(Features f, final List<BlockPos> spikes, List<Boolean> wet)`
  > The templates save every spike as a lone tip. 26.3 fixes their shapes after a template is placed (each segment
  > works its thickness out from its neighbors), and so must this: a spike two or more tall is a base, middles and a
  > frustum with the tip on top, never tips stacked on tips. Tip end first, so each segment sees the one before it.
- **L376-L376** [Javadoc] → `private static IBlockState state(Features f, NBTTagCompound entry)`
  > 26.3's names in 1.12.2's blocks and ours.

### `SulfurCaves`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurCaves.java`

- **L28-L28** [Javadoc] → `static final double DEPTH_MIN`
  > 26.2's depth range of underground biomes.
- **L41-L41** [Javadoc] → `public static boolean generates(World world)`
  > @return true if this world can have sulfur caves at all: the overworld, with the stream on
- **L46-L46** [Javadoc] → `public static boolean at(World world, BlockPos pos)`
  > @return true if this block is in the sulfur caves (server side)
- **L61-L64** [Javadoc] → `public static boolean[] mask(World world, int x, int z)`
  > @return the column's sulfur cave heights, indexed by y minus the world's bottom, or null where it has none. The
  >     column's chunk must be generated (the legacy depth is measured from its ground).
- **L96-L96** [Javadoc] → `public static void forget(World world)`
  > Forgets a world's cached columns (a test that rebuilds terrain).
- **L153-L153** [Javadoc] → `public static boolean extended(World world)`
  > @return true where the world goes down to y -64 (Caves &amp; Cliffs' extended height): vanilla's heights
- **L158-L161** [Javadoc] → `public static int worldY(World world, int y262)`
  > @return a 26.2 height in this world: itself where the world goes down to -64, else mapped proportionally,
  >     {@code (y + 64) * 256 / 384}
- **L170-L170** [Javadoc] → `static int ground(World world, int x, int z)`
  > A column's ground: its highest block that blocks movement and is not a tree, else -1 below the bottom.
- **L219-L219** [Javadoc] → `private static String modernBiomeName(World world)`
  > @return non-null when the world's 1.18 terrain has a 3D biome named {@link #BIOME}: then it is the answer
- **L225-L230** [Javadoc] → `public static boolean terrainHasSulfurCaves(World world)`
  > @return true when the world is Caves &amp; Cliffs' 1.18 terrain made with its Game Drops edition
  >     ({@code Editions.GAME_DROPS}): the terrain places the sulfur caves, lays their bands and names the biome
  >     itself, so our climate box ({@link ModernClimate}) and the bands at population step aside. A 1.18 world made
  >     before that edition (or without Game Drops) keeps them.
- **L248-L248** [Javadoc] → `private static final Map<World, Boolean> EDITIONS`
  > A world's terrain and its edition never change: asked once per world.
- **L272-L272** [Javadoc] → `public static String modernBiome(World world, BlockPos pos)`
  > @return the 1.18 terrain's biome id at a block, or null in a world without it (Core's {@code ModernGeneration})
- **L284-L284** [Javadoc] → `private static final Map<World, Map<Long, String[]>> COLUMNS`
  > Recent 1.18 biome columns per world, by cell: the ice caves' and the sulfur caves' masks read the same ones.
- **L287-L291** [Javadoc] → `public static String[] modernColumn(World world, int x, int z, int min, int height)`
  > @return {@link #modernBiome} up a column, one id per 4 blocks from the world's bottom ({@code min}), as both
  >     caves' masks read it. Each cell's column was asked twice per chunk, a hundred lookups each time (2.3% of the
  >     server thread with the ice caves' mask, same profile).
- **L324-L324** [Javadoc] → `static boolean lowland(@Nullable Biome biome)`
  > The 1.12 stand-in for 26.2's high erosion and moderate continentalness: low land, not water or high ground.
- **L338-L338** [Javadoc] → `static boolean bandReplaceable(IBlockState state)`
  > @return true for blocks the bands replace: what 26.2's material rules and its stone features would have made

### `SulfurCavesContent`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurCavesContent.java`

- **L39-L39** [Javadoc] → `public static Block tuffCopy`
  > Our tuff, or null where a family mod has its own.
- **L75-L75** [Javadoc] → `public static boolean blocksPresent()`
  > @return true when stream 2's blocks are there: the caves cannot generate without them
- **L81-L81** [Javadoc] → `public static Block block(String path)`
  > A block of ours by name (stream 2's), or null.
- **L89-L89** [Javadoc] → `public static IBlockState tuff()`
  > Tuff: Caves &amp; Cliffs', else Tricky Trials' copy, else ours.
- **L102-L102** [Javadoc] → `static boolean copiesTuff()`
  > @return true when no family mod registers tuff, so we copy it
- **L170-L173** [Javadoc] → `public static void loot(LootTableLoadEvent event)`
  > 26.3's {@code chests/abandoned_mineshaft}: Bounce in the rail pool (3 rolls), weight 10, beside rails 20, powered,
  > detector and activator rails 5 each and torches 15. 26.3 has no biome condition on it.
- **L194-L194** [Javadoc] → `static final class BlockTuff extends Block`
  > Tuff (1.17's, Caves &amp; Cliffs'), as Tricky Trials copies it.

### `SulfurCavesGen`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurCavesGen.java`

- **L28-L28** [Javadoc] → `public static int populate(World world, int chunkX, int chunkZ)`
  > @return how many blocks the bands changed
- **L87-L91** [Javadoc] → `static void registerBiome(World world, int x0, int z0)`
  > The window's columns into Core's underground biomes, so F3, grass, foliage and water colors (and anything reading
  > {@code UndergroundBiomes}) see the sulfur caves at their heights. A superflat world's column biome is already
  > ours.
- **L107-L107** [Javadoc] → `static IBlockState band(double v, IBlockState sulfur, IBlockState cinnabar)`
  > 26.2's {@code sulfur_cave_bands}: null keeps the stone.

### `SulfurNet`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/SulfurNet.java`

- **L11-L11** [Javadoc] → `public final class SulfurNet`
  > Packet 20: whether the player is in the sulfur caves, sent when it changes.
- **L14-L14** [Javadoc] → `public static volatile boolean inside`
  > On the client: the server's last word.

### `SulfurCavesClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcaves/client/SulfurCavesClient.java`

- **L30-L30** [Javadoc] → `private static final float DEFAULT_LUMA`
  > 1.12.2's overworld fog at full daylight (WorldProvider.getFogColor), and its underwater fog.
- **L38-L38** [Javadoc] → `public static void init()`
  > From pre-init.

### `Archetype`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/Archetype.java`

- **L6-L9** [Javadoc] → `COLD("cold", 0.5, 0.5, 0.1, 1 - 0.95, 1 - 0.99, false, 0.6625F, 0.09F, 1.0F, 0.05F), EXPLOSIVE("explosive", -1, 0, 0.5, 1 - 0.7, 1 - 0.7, true, 0.4125F, 0.09F, 0.7F, 0.1F), FAST_FLAT("fast_flat", -1, 0, 0.5, 1`
  > 26.4's cold archetype ({@code cold.json}, blue ice): fast sliding's numbers and sounds ({@code fast_sliding.hit},
  > {@code fast_sliding.push}); on the ground and not riding it freezes the water sources under it ({@link #freezes()}).
- **L22-L26** [Javadoc] → `NONE("none", 0, 0, 0.0, 1.0, 1.0, false, 0.33F, 0.06F, 0.5F, 0.2F)`
  > Something no archetype names (26.3's tags list no skull, so a skull is only ever in a cube by command): the base
  > attributes ({@code createSulfurCubeAttributes}, Attributes' defaults), not buoyant, the default knockback (0.33,
  > 0.06) and sound settings (regular's sounds, threshold 0.2, cooldown 0.5).
- **L29-L29** [Javadoc] → `public static final float DEFAULT_H_POWER`
  > 26.3's {@code SulfurCubeArchetype.DEFAULT_KNOCKBACK_MODIFIERS} ({@link #NONE}'s).
- **L33-L33** [Javadoc] → `public static final float EXPLOSION_POWER`
  > The explosive archetype's explosion: power 3, no fire, a 120-tick (6 s) fuse.
- **L46-L46** [Javadoc] → `public final float pushSoundCooldown`
  > seconds
- **L65-L65** [Javadoc] → `public boolean freezes()`
  > 26.4's cold archetype: {@code replace_disk} of frosted ice, radius 3, under the cube.
- **L74-L74** [Javadoc] → `public boolean hot()`
  > The hot archetype burns what it touches: 1 damage of type {@code sulfurCubeHot}.
- **L79-L79** [Javadoc] → `public static float modifiedFriction(float friction, float modifier)`
  > 26.3's {@code computeModifiedFriction}: {@code 1 - (1 - friction) * modifier}, clamped to 0-1.

### `ArchetypeItems`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/ArchetypeItems.java`

- **L21-L21** [Javadoc] → `private static final String[] FAMILY`
  > Namespaces a 26.3 name is looked for in, in order, after 1.12.2's own items.
- **L26-L26** [Javadoc] → `private static final Map<String, String[]> OLD`
  > 26.3 names that are a different item or metadata in 1.12.2: "item@meta", meta -1 for any.
- **L74-L74** [Javadoc] → `private static final Map<String, String[]> TAGS`
  > Item tags of 26.3: their 1.12.2 forms ("ore:name" for an ore dictionary name), then family names.
- **L104-L104** [Javadoc] → `private static final Map<Archetype, String> LISTS`
  > 26.3's item tags, in its files' order.
- **L157-L157** [Javadoc] → `private static final Map<Item, Map<Integer, Archetype>> BY_ITEM`
  > item -> meta (or -1 for any) -> archetype
- **L168-L168** [Javadoc] → `public static synchronized void build()`
  > Reads the lists; runs once, after every mod has registered its items and ore names.
- **L198-L198** [Javadoc] → `public static boolean extra(String entry)`
  > One {@code sulfurCube.extraBlocks} entry: {@code modid:block=kind} or {@code modid:block@meta=kind}.
- **L237-L237** [Javadoc] → `static List<ItemStack> resolve(String name)`
  > @return the stacks (metadata WILDCARD for any) a 26.3 name or tag stands for here; empty when none exists
- **L274-L274** [Javadoc] → `public static Archetype of(ItemStack stack)`
  > @return what this stack makes a cube, or null when a cube does not swallow it
- **L288-L291** [Javadoc] → `public static Archetype held(ItemStack stack)`
  > @return the archetype of what a cube holds: {@link #of}, or {@link Archetype#NONE} for something no archetype
  >     names (a skull put in by command), null for nothing
- **L300-L300** [Javadoc] → `public static boolean swallowable(ItemStack stack)`
  > 26.3's {@code #sulfur_cube_swallowable}.
- **L305-L305** [Javadoc] → `public static Set<Item> items()`
  > @return every item some archetype names, for the dispenser behavior

### `EntitySulfurCube`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/EntitySulfurCube.java`

- **L59-L59** [Javadoc] → `public static final float BASE_SIZE`
  > 26.3's {@code EntityType} size, scaled by the cube's size.
- **L64-L66** [Javadoc] → `private static final Set<String> IMMUNE`
  > {@code #sulfur_cube_with_block_immune_to} as 1.12.2 and the family name their damage types (plus every explosion).
- **L70-L70** [Javadoc] → `private static final Set<String> NO_KNOCKBACK`
  > {@code #no_knockback} among those.
- **L82-L82** [Javadoc] → `private Archetype archetype`
  > The archetype of the held block, null while it holds nothing.
- **L85-L85** [Javadoc] → `private float hurtAmount`
  > A damage amount handed from {@link #attackEntityFrom} to {@link #knockBack}, -1 outside it.
- **L130-L130** [Javadoc] → `public void setCubeSize(int size, boolean resetHealth)`
  > 26.3's {@code setSize}: 4 health per size, speed 0.2 + 0.1 per size; size 1 makes an adult a baby.
- **L155-L155** [Javadoc] → `public void setScaleForAge(boolean child)`
  > Babies are smaller through their size, not 1.12.2's half scale.
- **L233-L233** [Javadoc] → `public void setBodyItem(ItemStack stack)`
  > Sets the held block and everything its archetype changes (26.3's {@code collectEquipmentChanges}).
- **L270-L270** [Javadoc] → `public boolean primeTime(boolean imminent)`
  > 26.3's {@code primeTime}: a 6 s fuse, or TNT's short random fuse when an explosion set it off.
- **L285-L288** [Javadoc] → `public boolean equipItem(ItemStack stack)`
  > 26.4's {@code equipItem}: swallows one of the stack, spitting out a different block it held. Babies swallow
  > nothing, and nor does a primed cube (26.4 Pre-Release 1: a dispenser could swap the TNT out of a lit one).
- **L309-L309** [Javadoc] → `void vibration(GameEvent event, Entity source)`
  > A game event for Wild Update's sculk, through Backport Core (nothing without a listener).
- **L314-L314** [Javadoc] → `private float passengerOffset()`
  > 26.3's passenger attachment: the top of the cube less a sixty-fourth per size.
- **L362-L362** [Javadoc] → `private BlockPos lastFreezePos`
  > The block the cold archetype last froze from ({@code onChangedBlock} runs on each change of block).
- **L365-L369** [Javadoc] → `public void freezeWater()`
  > 26.4's cold archetype's {@code replace_disk}: on the ground and riding nothing, with {@code mobGriefing}, every
  > water source in the layer under the cube within 3 of it ({@code distToCenterSqr < 9}) with air above and no entity
  > in the way becomes frosted ice (age 0, melting as Frost Walker's), sending {@code block_place}.
- **L412-L412** [Javadoc] → `private void primeWhenPowered()`
  > 26.3: a TNT cube on or beside a powered position primes.
- **L464-L464** [Javadoc] → `public boolean getCanSpawnHere()`
  > 26.3's spawn rule is always true: no light or block check beyond 1.12.2's own.
- **L471-L471** [Javadoc] → `public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount)`
  > Counted as a monster for spawning (26.3's {@code MobCategory.MONSTER}), without being an {@code IMob}.
- **L546-L546** [Javadoc] → `private double fluidHeight()`
  > @return how far above the cube's feet the liquid it is in reaches
- **L567-L571** [Javadoc] → `public void move(MoverType type, double x, double y, double z)`
  > 26.3's {@code restituteMovementAfterCollisions}: a cube that holds a block bounces off what it hits by its
  > bounciness (and off slime blocks and beds by theirs); honey blocks and sneaking stop the bounce. Each bounce
  > emits the {@code bounce} game event.
- **L638-L638** [Javadoc] → `public boolean startRiding(Entity entity, boolean force)`
  > 26.2's {@code #cannot_be_pushed_onto_boats}: a boat bumping into a cube no longer takes it aboard.
- **L692-L692** [Javadoc] → `private void applyContactDamage(Entity entity)`
  > The hot archetype: 1 damage of {@code sulfurCubeHot} ({@link HotCubeDamage}: 26.2's damage type's tags).
- **L732-L732** [Javadoc] → `private void defaultKnockback(DamageSource source, float amount)`
  > 26.3's {@code dealDefaultKnockback}: away from the attacker, or along a projectile's flight.
- **L755-L758** [Javadoc] → `public void knockBack(Entity attacker, float strength, double xRatio, double zRatio)`
  > 26.3's sulfur cube knockback while it holds a block: the archetype's horizontal and vertical power, turned by
  > where the attacker aims and stands, scaled by the square root of the damage, and the archetype's hit sound.
- **L828-L828** [Javadoc] → `public double explosionKnockbackResistance()`
  > Explosions push a cube that holds a block by the archetype's explosion knockback resistance.
- **L960-L960** [Javadoc] → `public void setDead()`
  > 26.3's {@code AbstractCubeMob.remove}: an adult that dies splits into two babies, unless it was primed.
- **L1069-L1069** [Javadoc] → `static final class CubeMoveHelper extends EntityMoveHelper`
  > 26.3's {@code CubeMobMoveControl}: hops toward a direction, more often when it wants something.
- **L1151-L1151** [Javadoc] → `private static final class TemptGoal extends EntityAIBase`
  > 26.3's {@code TemptGoal.ForNonPathfinders}: 8 blocks, stops 1 block away, 5 s calm-down after.
- **L1208-L1208** [Javadoc] → `private static final class SearchForItemsGoal extends EntityAIBase`
  > 26.3's {@code SulfurCubeSearchForItemsGoal}: an adult hops to a swallowable item within 8 blocks.

### `HotCubeDamage`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/HotCubeDamage.java`

- **L25-L25** [Javadoc] → `static final class FromCube extends EntityDamageSource`
  > The player's source: from the cube (death message, difficulty scaling), with no attacker or location.
- **L32-L32** [Javadoc] → `public Entity getTrueSource()`
  > {@code no_knockback}, {@code no_wolf_retaliation}: no attacker for knockback, revenge or Thorns.
- **L45-L45** [Javadoc] → `public Vec3d getDamageLocation()`
  > {@code bypasses_shield}: 1.12.2's shield blocks only damage that has a location.
- **L52-L52** [Javadoc] → `public Entity cube()`
  > The cube, for the death message and difficulty scaling (which read the field, not the getters).
- **L58-L58** [Javadoc] → `public static DamageSource source(Entity cube, Entity target)`
  > The source the hot archetype hurts {@code target} with.
- **L63-L67** [Javadoc] → `public static boolean immune(Entity target)`
  > Fire-immune mobs ({@code is_fire}: 26.2's {@code isInvulnerableTo} for a {@code fireImmune()} type; 1.12.2's
  > {@code attackEntityFrom} leaves that to the caller, as its magma block does) and Frost Walker boots
  > ({@code burn_from_stepping}), both as 1.12.2's magma block asks.
- **L73-L73** [Javadoc] → `public static boolean hurt(Entity cube, Entity target)`
  > Contact damage: 1, unless Frost Walker protects; a mob that was hurt and can panic runs. @return hurt
- **L85-L89** [Javadoc] → `public static boolean panic(EntityCreature mob)`
  > 26.2's {@code PanicGoal} on {@code panic_environmental_causes}: 1.12.2's {@link EntityAIPanic} panics only with
  > an attacker or while burning, so its run is started here: a random spot 5 blocks out, 4 up or down (its
  > {@code findRandomPosition}), at the goal's own speed. @return whether the mob was sent running

### `ItemSulfurCubeBucket`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/ItemSulfurCubeBucket.java`

- **L35-L35** [Javadoc] → `public static ItemStack of(EntitySulfurCube cube)`
  > @return a bucket holding this cube
- **L107-L107** [Javadoc] → `public static ItemStack content(ItemStack bucket)`
  > @return the block a bucketed cube holds, or empty

### `SulfurCubes`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/SulfurCubes.java`

- **L47-L47** [Javadoc] → `public static final String HOT_DAMAGE`
  > 26.3's damage type {@code sulfur_cube_hot} (message id {@code sulfurCubeHot}).
- **L49-L49** [Javadoc] → `public static final int EGG_PRIMARY`
  > 26.3's spawn egg colors are a texture; these are its two main colors.
- **L53-L53** [Javadoc] → `private static final List<SoundEvent> SOUNDS`
  > Before the sound fields: they add themselves to it.
- **L88-L88** [Javadoc] → `public static Consumer<EntitySulfurCube> landingParticles`
  > Set by the client: the goo a landing cube splashes.
- **L148-L148** [Javadoc] → `public static void postInit()`
  > After every mod has registered: the swallowable items and the dispenser behavior for them.
- **L167-L170** [Javadoc] → `static ItemStack dispenseOrElse(IBlockSource source, ItemStack stack, IBehaviorDispenseItem previous)`
  > 26.3's {@code SulfurCubeBlockDispenseItemBehavior}: a dispenser feeds a swallowable block to a cube in front of
  > it; with no cube there, the item's own behavior runs (TNT still primes).
- **L185-L188** [Javadoc] → `static void dispenserShears()`
  > 26.2's {@code ShearDispenseBehavior} for the cube ({@code Shearable}, ready while it holds a block): a dispenser's
  > shears cut the block out of a cube in front and lose a point; with none, the shears' earlier behavior runs.
- **L220-L225** [Javadoc] → `static void dispenserArmor()`
  > 26.2's dispenser equips a cube's body slot only ({@code canDispenserEquipIntoSlot}): 1.12.2's armor behavior took
  > any mob that can pick up loot, empty adult cubes too. Wrapped for every item using it (armor, elytra, other
  > mods' armor), it equips the first other mob in front, as 1.12.2 does, and drops the item when only cubes are
  > there.
- **L241-L241** [Javadoc] → `public static ItemStack dispenseArmorSkippingCubes(IBlockSource source, ItemStack stack)`
  > 1.12.2's {@code ItemArmor.dispenseArmor}, without sulfur cubes. @return the rest, or empty when nothing took it
- **L260-L260** [Javadoc] → `static void grantUhOh(EntityPlayerMP player, String criterion)`
  > Grants one of <i>Uh Oh</i>'s criteria (either completes it).
- **L268-L268** [Javadoc] → `public static boolean inSulfurCaves(World world, BlockPos pos)`
  > @return whether a sulfur cube may spawn here: in the sulfur caves (see the class comment)
- **L290-L294** [Javadoc] → `public static void onDetonate(ExplosionEvent.Detonate event)`
  > Explosions push a cube that holds a block by its archetype's explosion knockback resistance (26.3's
  > {@code explosion_knockback_resistance}); 1.12.2's explosion pushes every mob fully, so these cubes are taken out
  > of its list and hurt and pushed here, as 1.12.2's {@code Explosion.doExplosionA} would.

### `HeldBlockPose`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/client/HeldBlockPose.java`

- **L5-L5** [Javadoc] → `public static final float YAW`
  > The yaw applied before the block is drawn.
- **L7-L7** [Javadoc] → `public static final float X`
  > The translation after {@link #YAW}: 26.3's (-0.5, -0.518, -0.5) seen from the rotated frame.
- **L11-L11** [Javadoc] → `public static final float LEGACY_DRAW_YAW`
  > The yaw 1.12.2's {@code renderModelBrightness} applies before drawing the block's quads.
- **L17-L17** [Javadoc] → `public static double[] place(double x, double y, double z)`
  > Where block-space point (x, y, z) ends up after {@link #YAW}, the translation and the legacy draw yaw.
- **L24-L24** [Javadoc] → `private static double[] rotateY(float deg, double x, double y, double z)`
  > {@code glRotatef(deg, 0, 1, 0)} applied to a point.

### `RenderSulfurCube`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/client/RenderSulfurCube.java`

- **L132-L132** [Javadoc] → `static boolean isSkull(ItemStack stack)`
  > @return true for what 26.3 draws as a skull (an {@code AbstractSkullBlock} item): 1.12.2's six heads
- **L137-L137** [Javadoc] → `static boolean showsBlock(ItemStack stack)`
  > @return true if the cube draws the held item as a block (26.3's non-empty {@code containedBlock})
- **L142-L146** [Javadoc] → `private void renderSkull(ItemStack stack, float limbSwing)`
  > 26.3's {@code CustomHeadLayer} with {@code SulfurCubeRenderer.CUSTOM_HEAD_TRANSFORMS}: scale 0.842 (19/16's
  > inverse), the cube part's pose (none), down 0.625, then the skull at 1.1875 as on a mob's head. 1.12.2's own head
  > layer does the last step the same way (its skull renderer flips back what it flips).
- **L171-L171** [Javadoc] → `static final float SKULL_SCALE`
  > 26.3's {@code COUNTER_SKULL_SCALE} and the transforms' skull y offset.
- **L186-L186** [Javadoc] → `private void renderBlock(EntitySulfurCube cube, IBlockState state, boolean baby)`
  > The held block, upright inside the gel, flashing white while the fuse burns (as primed TNT does).

### `SulfurCubeClient`

`src/main/java/com/canoestudio/retrofuturegamedrops/sulfurcube/client/SulfurCubeClient.java`

- **L23-L23** [Javadoc] → `public final class SulfurCubeClient`
  > The cube's renderer, the bucket's model and the goo a landing cube splashes (26.3's {@code sulfur_cube_goo}).
- **L50-L50** [Javadoc] → `private static void landing(EntitySulfurCube cube)`
  > 26.3's {@code AbstractCubeMob.tick}: 16 goo particles per block of width, in a ring around the cube.
- **L66-L66** [Javadoc] → `private static final class Goo extends ParticleBreaking`
  > 26.3's {@code BreakingItemParticle} with the goo sprite: 1.12.2's item-breaking particle.


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

