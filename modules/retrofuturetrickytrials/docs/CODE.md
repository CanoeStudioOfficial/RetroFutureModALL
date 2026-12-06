# RetroFuture+ Tricky Trials 代码注释

- 模块：`retrofuturetrickytrials`
- modid：`retrofuturetrickytrials`
- 版本：`1.3.0`
- CoreMod 插件：`com.canoestudio.retrofuturetrickytrials.asm.RetroFutureTrickyTrialsPlugin`
- Java 文件：329，有类级注释：299，注释字符：167171
- 加载依赖：`required-after:retrofuturecore@[1.7.0,);before:quark`
- 资源：assets 文件 2697，data 文件 0，内置包目录 无

## 模块主类

`src/main/java/com/canoestudio/retrofuturetrickytrials/RetroFutureTrickyTrials.java`

> Tricky Trials Backport (working name): Minecraft 1.21 and every later 1.21 drop for 1.12.2.
>
> <h2>Layout</h2>
> One package per stream of content (see {@code docs/PLAN.md}): each registers its own blocks, items,
> entities and sounds from its own {@code @Mod.EventBusSubscriber} class, behind its own config
> category's {@code enabled} switch. {@code common} holds what several streams share. This class only
> calls each stream's lifecycle hooks, one line per stream.
>
> <h2>Behavior source</h2>
> Current Java Edition as minecraft.wiki describes it; the 1.21.x client jars for assets and names.

## 内容流

| 类 | 路径 | 首行注释 |
| --- | --- | --- |
| `AnimalsContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/animals/AnimalsContent.java` | Stream 16: 1.21.5's farm animal variants. Warm and cold cows, pigs and chickens on vanilla's own entities (an |
| `BoggedContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/BoggedContent.java` | Stream 4: the bogged ({@code bogged}, entity id 10), with its spawn egg and loot table. |
| `BreezeContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/BreezeContent.java` | Stream 3: the breeze, the breeze rod and wind charges. |
| `BundleContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleContent.java` | Stream 11: bundles (1.21.2). |
| `ChambersContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChambersContent.java` | Stream 10: 1.21's trial chambers. |
| `Content` | `src/main/java/com/canoestudio/retrofuturetrickytrials/common/Content.java` | The one way every stream names and registers its blocks and items. |
| `CopperContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperContent.java` | Stream 2: 1.21's copper blocks, and copies of Caves &amp; Cliffs' 1.17 copper when it is absent. |
| `CopperGearContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearContent.java` | Stream 20: 1.21.9's copper tools and items. |
| `CopperGolemContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/CopperGolemContent.java` | Stream 19: the copper golem (1.21.9). The copper golem ({@code copper_golem}, entity id 50; 51-54 unused), the eight |
| `CrafterContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/CrafterContent.java` | Stream 6: the crafter ({@code crafter}) and <i>Crafters Crafting Crafters</i>. Gui id 6 (its row). |
| `CreakingContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingContent.java` | Stream 13: the creaking ({@code creaking}, entity id 35), its spawn egg, sounds, loot table and the |
| `DecorContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/decor/DecorContent.java` | Stream 9: the 1.21 and later paintings, banner patterns, music discs, pottery sherds and armor trim |
| `EffectsContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/effects/EffectsContent.java` | Stream 8: the four effects of 1.21 and their potions. |
| `FloraContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraContent.java` | Stream 15: 1.21.5's spring plants. |
| `GhastContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/GhastContent.java` | Stream 17: the happy ghast (1.21.6). The dried ghast block, the happy ghast and its ghastling ({@code happy_ghast}, |
| `MaceContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/mace/MaceContent.java` | Stream 5: the mace, the heavy core, and Density, Breach and Wind Burst. |
| `MountsContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/MountsContent.java` | Stream 24, mounts (1.21.11, "Mounts of Mayhem"): the parched ({@code parched}, entity id 65), netherite horse armor, |
| `NautilusContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusContent.java` | Stream 23: the nautilus (1.21.11). The nautilus (entity id 60) and zombie nautilus (61; 62-64 unused), the five |
| `BoatContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/boat/BoatContent.java` | The pale oak boat and, with Wild Update (the owner of chest boats, Rule 2), the pale oak chest boat. |
| `PaleGardenContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/PaleGardenContent.java` | Stream 12: the pale garden of 1.21.4. |
| `ResinContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ResinContent.java` | Stream 14: 1.21.4's resin. |
| `ShelfContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfContent.java` | Stream 21: 1.21.9's shelves. |
| `SpearContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearContent.java` | Stream 22: 1.21.11's spears and Lunge. |
| `TrialContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialContent.java` | Stream 7: trial spawners, vaults, trial keys, Trial Omen and ominous item spawners (1.21). |
| `TuffContent` | `src/main/java/com/canoestudio/retrofuturetrickytrials/tuff/TuffContent.java` | Stream 1: 1.21's tuff blocks, and a copy of 1.17's tuff when its owner (Caves &amp; Cliffs) is absent. |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofuturetrickytrials` | 3 |
| `com.canoestudio.retrofuturetrickytrials.animals` | 9 |
| `com.canoestudio.retrofuturetrickytrials.animals.client` | 5 |
| `com.canoestudio.retrofuturetrickytrials.api` | 5 |
| `com.canoestudio.retrofuturetrickytrials.asm` | 12 |
| `com.canoestudio.retrofuturetrickytrials.bogged` | 2 |
| `com.canoestudio.retrofuturetrickytrials.bogged.client` | 3 |
| `com.canoestudio.retrofuturetrickytrials.breeze` | 8 |
| `com.canoestudio.retrofuturetrickytrials.breeze.client` | 6 |
| `com.canoestudio.retrofuturetrickytrials.bundle` | 10 |
| `com.canoestudio.retrofuturetrickytrials.bundle.client` | 4 |
| `com.canoestudio.retrofuturetrickytrials.chambers` | 11 |
| `com.canoestudio.retrofuturetrickytrials.client` | 2 |
| `com.canoestudio.retrofuturetrickytrials.common` | 8 |
| `com.canoestudio.retrofuturetrickytrials.common.building` | 3 |
| `com.canoestudio.retrofuturetrickytrials.common.client` | 2 |
| `com.canoestudio.retrofuturetrickytrials.copper` | 8 |
| `com.canoestudio.retrofuturetrickytrials.coppergear` | 4 |
| `com.canoestudio.retrofuturetrickytrials.coppergear.client` | 1 |
| `com.canoestudio.retrofuturetrickytrials.coppergolem` | 10 |
| `com.canoestudio.retrofuturetrickytrials.coppergolem.client` | 7 |
| `com.canoestudio.retrofuturetrickytrials.crafter` | 5 |
| `com.canoestudio.retrofuturetrickytrials.crafter.client` | 2 |
| `com.canoestudio.retrofuturetrickytrials.creaking` | 6 |
| `com.canoestudio.retrofuturetrickytrials.creaking.client` | 6 |
| `com.canoestudio.retrofuturetrickytrials.decor` | 12 |
| `com.canoestudio.retrofuturetrickytrials.decor.client` | 4 |
| `com.canoestudio.retrofuturetrickytrials.effects` | 4 |
| `com.canoestudio.retrofuturetrickytrials.effects.client` | 4 |
| `com.canoestudio.retrofuturetrickytrials.flora` | 13 |
| `com.canoestudio.retrofuturetrickytrials.flora.client` | 1 |
| `com.canoestudio.retrofuturetrickytrials.ghast` | 6 |
| `com.canoestudio.retrofuturetrickytrials.ghast.client` | 4 |
| `com.canoestudio.retrofuturetrickytrials.locator` | 5 |
| `com.canoestudio.retrofuturetrickytrials.locator.client` | 4 |
| `com.canoestudio.retrofuturetrickytrials.lookfeel` | 2 |
| `com.canoestudio.retrofuturetrickytrials.mace` | 6 |
| `com.canoestudio.retrofuturetrickytrials.mace.client` | 1 |
| `com.canoestudio.retrofuturetrickytrials.mounts` | 6 |
| `com.canoestudio.retrofuturetrickytrials.mounts.client` | 2 |
| `com.canoestudio.retrofuturetrickytrials.nautilus` | 11 |
| `com.canoestudio.retrofuturetrickytrials.nautilus.client` | 4 |
| `com.canoestudio.retrofuturetrickytrials.network` | 1 |
| `com.canoestudio.retrofuturetrickytrials.palegarden` | 15 |
| `com.canoestudio.retrofuturetrickytrials.palegarden.boat` | 1 |
| `com.canoestudio.retrofuturetrickytrials.palegarden.client` | 2 |
| `com.canoestudio.retrofuturetrickytrials.palegarden.wood` | 2 |
| `com.canoestudio.retrofuturetrickytrials.resin` | 5 |
| `com.canoestudio.retrofuturetrickytrials.resin.client` | 1 |
| `com.canoestudio.retrofuturetrickytrials.shelf` | 7 |
| `com.canoestudio.retrofuturetrickytrials.shelf.client` | 3 |
| `com.canoestudio.retrofuturetrickytrials.spear` | 12 |
| `com.canoestudio.retrofuturetrickytrials.spear.client` | 4 |
| `com.canoestudio.retrofuturetrickytrials.trial` | 24 |
| `com.canoestudio.retrofuturetrickytrials.trial.client` | 5 |
| `com.canoestudio.retrofuturetrickytrials.tuff` | 3 |
| `com.canoestudio.retrofuturetrickytrials.tweaks` | 12 |
| `com.canoestudio.retrofuturetrickytrials.tweaks.client` | 1 |

## com.canoestudio.retrofuturetrickytrials

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ModConfig.java`

> Configuration: one category per stream, each with an {@code enabled} switch.
>
> <h2>Rules for streams</h2>
> <ul>
>   <li>A stream edits only inside its own category class, between its markers; the category list and
>       the {@code enabled} fields are written by {@code tools/common/streams.py}.</li>
>   <li>Category classes extend {@code Object} directly. Forge 1.12 crashes at startup ("Unknown type")
>       on a category class that extends another one.</li>
>   <li>{@code enabled} is read once, during registration, and needs a restart: switching a stream off
>       means its blocks and items are never registered, so a world that has them loses them.</li>
>   <li>A changed default never reaches an installed game (Forge keeps the value in the file), so a
>       default that must change gets a new key.</li>
>   <li>Every field has an explicit {@code @Config.LangKey}; its name and {@code .tooltip} lines are in
>       en_us.lang (family Rule 4).</li>
> </ul>

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturetrickytrials/PatchCheck.java`

> The release-jar check behind {@code tools/release/boot-server.sh}: with
> {@code -Dretrofuturetrickytrials.loadPatched=true} it loads and initializes every class this mod's coremod patches
> (P1 to P30, {@code docs/PATCHES.md}), once the server has started, so the JVM verifies each one, and logs
> {@code PATCHCHECK ok <n>} or one {@code PATCHCHECK FAIL} line per class.
>
> <p>Why: Mojang's classes that Forge does not patch keep ProGuard's stack-map frames, which mark a local TOP once
> vanilla stops reading it. A patch that loads such a local is a VerifyError only in the real game, and only once the
> class loads: the dev runs recompile Minecraft with javac and never show it, and some targets (a block, an AI) may
> never load during a short boot. Without the property this does nothing. The check itself is
> Backport Core's.
>
> <p>A transformer added to {@code RetroFutureTrickyTrialsPlugin} adds its target classes here.

## com.canoestudio.retrofuturetrickytrials.animals

### `AnimalData`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/AnimalData.java`

> What 1.21.5 added to a cow, pig, chicken or wolf: its farm variant and, on a wolf, its voice. Kept in a capability
> that is not saved by Forge: the entity's own NBT carries vanilla's {@code variant} and {@code sound_variant}
> (patch P16, {@link AnimalsHooks#read}), so {@code /summon} and spawn egg NBT read as in 1.21.5.

### `AnimalsContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/AnimalsContent.java`

> Stream 16: 1.21.5's farm animal variants. Warm and cold cows, pigs and chickens on vanilla's own entities (an
> {@link AnimalData} capability, saved in the entity's NBT through patch P18, drawn by our renderers), sheep colors by
> biome, the blue and brown eggs and their thrown egg (entity {@code egg}, id 40), and wolf voices. Packet 80
> ({@link AnimalVariantMessage}) carries a variant to clients.

### `AnimalsHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/AnimalsHooks.java`

> The calls patches P16-P19 (docs/PATCHES.md) put into vanilla's classes. Each does nothing while its switch is off,
> so 1.12.2's behavior stays.

### `AnimalVariantMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/AnimalVariantMessage.java`

> Server to client, packet id 80 (the animals' block): a cow's, pig's or chicken's variant, sent when a player starts
> tracking it and whenever it changes. The handler names no client type: it hands the numbers to
> {@code animals.client.AnimalsClient}.

### `EntityColoredEgg`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/EntityColoredEgg.java`

> A thrown blue or brown egg (entity {@code egg}, id 40): 1.21.5's {@code ThrownEgg} carrying its item's chicken
> variant. One time in eight it hatches a chick of that variant, and one time in 32 of those four.

### `FarmVariant`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/FarmVariant.java`

> 1.21.5's three farm animal variants ({@code cow_variant}, {@code pig_variant}, {@code chicken_variant}: temperate,
> warm and cold, each picked by the same two biome tags), and the biome rule that picks one.
>
> <p>Vanilla's tags {@code #spawns_warm_variant_farm_animals} and {@code #spawns_cold_variant_farm_animals} name 1.21's
> biomes. 1.12.2 calls many of them by older names, and the family's other mods add 1.13-1.19 biomes under their own
> namespaces, so a biome is matched by its registry path in any namespace, under both its 1.12.2 and its 1.18 names.
> Vanilla's {@code #is_nether} and {@code #is_end} cover every biome of those dimensions; here that is Forge's
> {@code NETHER} and {@code END} biome dictionary types. Any other biome is temperate, as in vanilla.

### `ItemColoredEgg`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/ItemColoredEgg.java`

> 1.21.5's blue and brown eggs: 1.12.2's egg (16 to a stack, thrown at 1.5) whose thrown egg hatches chicks of its
> variant ({@link EntityColoredEgg}).

### `WolfVoice`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/WolfVoice.java`

> 1.21.5's seven {@code wolf_sound_variant}s. Classic is 1.12.2's own wolf sounds; the other six are 1.21.5's
> {@code entity.wolf_<name>.*} events, ours under this mod's namespace.

无类级注释：`FarmAnimals`

## com.canoestudio.retrofuturetrickytrials.animals.client

### `FarmRenderers`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/client/FarmRenderers.java`

> 1.21.5's {@code CowRenderer}, {@code PigRenderer} and {@code ChickenRenderer}: each picks its model and texture by
> the animal's variant. They extend 1.12.2's renderers, so the pig keeps its saddle layer and the chicken its wing
> flapping.
>
> <p>With a model replacer such as Better Animal Models, whose models and textures share nothing with 1.21.5's, the
> temperate animal is drawn by that mod's renderer ({@code temperate}) and the warm and cold ones by these.

### `ModelColdChicken`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/client/ModelColdChicken.java`

> 1.21.5's {@code ColdChickenModel}: 1.12.2's chicken (the same parts and texture layout as 1.21.5's
> {@code ChickenModel}, 64x32) with its two extra boxes, a fluffed crest on the head and a tail on the body.

### `ModelFarmCow`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/client/ModelFarmCow.java`

> 1.21.5's {@code CowModel}, {@code WarmCowModel} and {@code ColdCowModel} (64x64), part for part, on 1.12.2's
> quadruped: {@code leg1}-{@code leg4} are the right hind, left hind, right front and left front legs, which 1.12.2
> animates as 1.21.5 does. A calf is drawn as 1.21.5's {@code BABY_TRANSFORMER} draws it (head unscaled, 8 down and 6
> forward; the rest at half size).

### `ModelFarmPig`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/client/ModelFarmPig.java`

> 1.21.5's {@code PigModel} and {@code ColdPigModel} (64x64; the warm pig uses the plain model), part for part, on
> 1.12.2's quadruped. A piglet is drawn as 1.21.5's {@code BABY_TRANSFORMER} draws it (head unscaled, 4 down and 4
> forward; the rest at half size).

无类级注释：`AnimalsClient`

## com.canoestudio.retrofuturetrickytrials.api

### `ChamberSpawnerEvent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/ChamberSpawnerEvent.java`

> A trial chamber is placing a trial spawner, after the pack's {@code chambers.json} rules and those added through
> {@link TrialChambersApi} have had their say. Set other config names (any {@code trial_spawner} file: the jar's, a
> pack's, or one registered with {@link TrialChambersApi#registerSpawnerConfig}) or other block-entity settings.
> Fired on {@code MinecraftForge.EVENT_BUS} during world generation: read the world only around {@link #getPos()}.

### `ChamberVaultEvent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/ChamberVaultEvent.java`

> A trial chamber is placing a vault, after the pack's {@code chambers.json} rules and those added through
> {@link TrialChambersApi}. Set another loot table or key. Fired on {@code MinecraftForge.EVENT_BUS} during world
> generation: read the world only around {@link #getPos()}.

### `TrialChambersApi`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/TrialChambersApi.java`

> Tricky Trials Backport's trial chambers for other mods: the same files and rules a pack writes
> (docs/TRIAL_CHAMBERS_MODPACKS.md), given in code. Call these in pre-init, init or post-init; a pack's own file of
> the same name wins over yours, and its {@code chambers.json} rules are asked before yours.
>
> <p>Events, on {@code MinecraftForge.EVENT_BUS}: {@link ChamberSpawnerEvent} and {@link ChamberVaultEvent} (a chamber
> places a spawner or vault), {@link TrialSpawnerMobEvent} (a spawner adds a mob) and {@link VaultRewardEvent} (a vault
> pays out).

### `TrialSpawnerMobEvent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/TrialSpawnerMobEvent.java`

> A trial spawner is about to add a mob to the world: made from its config, positioned, finalized and wearing its
> equipment table's gear. Change the mob as you like; cancel to spawn nothing this time (the spawner tries again on its
> next spawn tick, as when a spot is blocked). Fired on {@code MinecraftForge.EVENT_BUS}, server side.

### `VaultRewardEvent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/VaultRewardEvent.java`

> A player unlocked a vault with its key and its loot table was rolled. The list is what the vault will eject, one item
> per second; add, remove or change stacks. An empty list keeps the key and lets the player try again, as a vault does
> when its table gives nothing. Fired on {@code MinecraftForge.EVENT_BUS}, server side.

## com.canoestudio.retrofuturetrickytrials.asm

### `AnimalsTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/AnimalsTransformer.java`

> Stream 16's patches P16-P19 (docs/PATCHES.md). Each adds a call to {@code animals.AnimalsHooks} and keeps the
> stack as it was; none adds a jump, so no frame changes. A patch whose method is not found is skipped and logged.
>
> <ul>
>   <li>P16 {@code EntityLiving.onInitialSpawn}: before each return, {@code AnimalsHooks.initialSpawn(this)}.</li>
>   <li>P17 {@code EntitySheep.onInitialSpawn}: before each return, {@code AnimalsHooks.sheepSpawn(this)}.</li>
>   <li>P18 {@code EntityAnimal.readEntityFromNBT} / {@code writeEntityToNBT}: at the head,
>       {@code AnimalsHooks.read(this, tag)} / {@code write(this, tag)}.</li>
>   <li>P19 {@code EntityWolf.getAmbientSound}, {@code getHurtSound}, {@code getDeathSound}: what each returns
>       goes through {@code AnimalsHooks.wolfSound(sound, this)}.</li>
> </ul>

### `CactusFlowerTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/CactusFlowerTransformer.java`

> Patch P1 (docs/PATCHES.md): cacti grow flowers, as 1.21.5's {@code CactusBlock.randomTick}.
>
> <p>Head of {@code BlockCactus.updateTick}: {@code if (FloraHooks.cactusTick(this, world, pos, state, rand)) return;}.
> The hook runs 1.21.5's tick and answers true, or false (1.12.2's own tick runs) while the spring plants are off.

### `DeadBushSoilTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/DeadBushSoilTransformer.java`

> Patch P2 (docs/PATCHES.md): dead bushes stand on farmland, grass, mycelium and the rest of 1.21.5's
> {@code #dry_vegetation_may_place_on}.
>
> <p>Head of {@code BlockDeadBush.canSustainBush}: {@code if (FloraHooks.deadBushSoil(state)) return true;}. Every
> placement and survival check of the dead bush ends there (Forge's {@code canSustainPlant} asks it too), and
> farmland under a dead bush stays farmland, as under a crop.

### `DesertSoundsTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/DesertSoundsTransformer.java`

> Patch P3 (docs/PATCHES.md): 1.21.5's desert ambience on 1.12.2's own blocks: sand's idle sound and the dead bush's
> ({@code AmbientDesertBlockSoundsPlayer}). Client only.
>
> <p>In {@code WorldClient}, the ambient loop's call {@code block.randomDisplayTick(state, world, pos, random)} becomes
> {@code FloraHooks.displayTick(block, state, world, pos, random)}, which makes the same call and then plays the desert
> sounds for sand and dead bushes. The stack is the same before and after, so nothing else in the method moves.

### `DoorWaterTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/DoorWaterTransformer.java`

> Patch P25 (docs/PATCHES.md): water stops at our doors (the copper doors and the pale oak door) under Fluidlogged API.
>
> <p>Fluidlogged API 3.3.3 replaces vanilla's liquid flow. Its {@code ISpecializedFluidNeighborInfo.Vanilla.canDisplaceI}
> is vanilla's {@code BlockDynamicLiquid.isBlocked} turned around, except the door/sign/ladder/sugar cane branch, which
> still answers {@code true}: "water may displace this". For vanilla's doors that never shows, as its built-in list
> waterlogs them and a waterloggable block is not displaced. Backport Core keeps the family's doors dry (1.13 and
> later never waterlog a door), so water washed ours away: placed in water they broke at once, and beside water as
> soon as it spread.
>
> <p>The branch's {@code return true} becomes {@code return DoorWater.displaced(state)}, which answers {@code false}
> for our doors and {@code true} (Fluidlogged API's own answer) for everything else.

### `MechanicsTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/MechanicsTransformer.java`

> Stream 25's patches P5-P15, P28, P29 and P30 (docs/PATCHES.md), one method each, dispatched by target class. Each only puts a call to
> {@code tweaks.MechanicsHooks} (or a sibling) where 1.12.2 has a constant, a call or a test, keeps the stack as it
> was, and adds no jump except P6's and the head tests, which jump to a label the method already has or to one with
> the method's first frame. A patch whose site is not as expected is skipped and logged.

### `MobArmorTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/MobArmorTransformer.java`

> Patch P16 (docs/PATCHES.md): mobs' spawn armor as 1.21.9 rolls it, with copper.
>
> <p>Head of {@code EntityLiving.setEquipmentBasedOnDifficulty}:
> {@code if (CopperGearHooks.equipArmor(this, difficulty)) return;}. The hook answers false while the copper gear
> stream or its {@code mobArmor} switch is off, and 1.12.2's roll runs as before.

### `PaintingItemTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/PaintingItemTransformer.java`

> Patches P26 and P27 (docs/PATCHES.md): painting items that carry their variant (stream 9, decor).
>
> <p>P26: {@code ItemHangingEntity} gets the {@code getSubItems} it did not override: 1.12.2's body
> ({@code super.getSubItems}), then {@code PaintingItems.subItems(this, tab, items)}. P27: the head of Forge's
> {@code Entity.getPickedResult} gets {@code ItemStack s = PaintingItems.pickedResult(this); if (s != null) return s;}.
> Both hooks do nothing while {@code decor} is off.

### `RetroFutureTrickyTrialsPlugin`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/RetroFutureTrickyTrialsPlugin.java`

> This mod's own small coremod: the bytecode patches 1.21's behavior needs where 1.12.2 has no hook. One transformer
> per patch, each documented in {@code docs/PATCHES.md}. No MixinBooter.
>
> <p>Named in the jar's manifest ({@code FMLCorePlugin}, with {@code FMLCorePluginContainsFMLMod}) and, in the dev
> environment, by {@code -Dfml.coreMods.load}. A transformer only rewrites a call or adds a call to a hook in the
> mod's own packages; the hook keeps 1.12.2's behavior while its stream is off.

### `SpearTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/SpearTransformer.java`

> Patches P20 and P21 (docs/PATCHES.md), for the spear stream.
>
> <ul>
>   <li><b>P20</b>: before every return of {@code EntityZombie.setEquipmentBasedOnDifficulty} and
>       {@code EntityPigZombie.setEquipmentBasedOnDifficulty}: {@code SpearEvents.spawnWeapon(this, difficulty)},
>       which turns some of the weapons just rolled into spears as 1.21.11 rolls them. Off, it changes nothing.</li>
>   <li><b>P21</b> (client): at the head of {@code ModelBiped.setRotationAngles}
>       {@code SpearModelHooks.pre(this, entity)}, and before every return {@code SpearModelHooks.post(this)} (the entity is
>       stashed by {@code pre}: Mojang's frames drop the parameter before the returns), and before every return of
>       {@code ModelZombie.setRotationAngles} and {@code ModelZombieVillager.setRotationAngles}
>       {@code SpearModelHooks.zombieArms(this)}:
>       the spear's third-person arm; and in {@code LayerHeldItem.renderHeldItem}, before the draw,
>       {@code SpearModelHooks.heldItem(entity, stack, transformType)}: the held spear's own third-person movement.</li>
> </ul>

### `StrafeSpeedTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/StrafeSpeedTransformer.java`

> Patch P4 (docs/PATCHES.md): a strafing mob that cannot step sideways walks forward at its strafing speed, as
> today's {@code MoveControl}, not at its full speed.
>
> <p>In {@code EntityMoveHelper.onUpdateMoveHelper}'s strafe branch, {@code this.moveStrafe = 0.0F; f1 = f;} becomes
> {@code this.moveStrafe = 0.0F; f1 = TweaksHooks.blockedStrafeSpeed(f, f1);}. The site is found by its shape (a
> float field of the class set to 0, then a float local copied to another), so no field name is needed. Both locals
> are the method's own floats, live there; no parameter is read.

### `ZombieHorseTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/ZombieHorseTransformer.java`

> Patch P24a (docs/PATCHES.md): 1.21.11's zombie horse (stream 24, mounts).
>
> <p>{@code EntityZombieHorse} gets three methods it did not override, each returning the hook's answer:
> {@code wearsArmor()} ({@code MountsHooks.zombieHorseWearsArmor()}), {@code isArmor(stack)}
> ({@code zombieHorseIsArmor(stack)}) and {@code canDespawn()} ({@code zombieHorseCanDespawn(this)}). Its
> {@code processInteract} gets, at the head, {@code switch (MountsHooks.zombieHorseInteract(this, player, hand))}: 1
> returns true, 2 returns false, 0 runs 1.12.2's body. A fourth new override, {@code onInitialSpawn(difficulty, data)},
> runs {@code AbstractHorse}'s and returns {@code MountsHooks.zombieHorseInitialSpawn(this, ageBefore, result)}, which
> undoes 1.12.2's one-in-five baby. Every hook answers 1.12.2's way while {@code mounts.zombieHorses} is off (false,
> false, false, 0, the age 1.12.2 rolled).

## com.canoestudio.retrofuturetrickytrials.bogged

### `BoggedContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/BoggedContent.java`

> Stream 4: the bogged ({@code bogged}, entity id 10), with its spawn egg and loot table.
>
> <p>Spawning (1.21's swamp and mangrove swamp lists): bogged in groups of 4 at weight 30, and the
> skeleton's weight there lowered from 100 to 70. Vanilla's two swamps, and Wild Update's mangrove swamp
> when it is installed. Behind {@code bogged.spawn}.

### `EntityBogged`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/EntityBogged.java`

> The bogged (1.21): a mossy swamp skeleton. 16 health, a bow drawn as a skeleton's but 4.5 seconds between
> shots (1.21's 50-tick cooldown on Hard, 70 otherwise, after the 20-tick draw), arrows of Poison (5 s).
> Shears take its two mushrooms, once.

## com.canoestudio.retrofuturetrickytrials.bogged.client

### `ModelBogged`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/client/ModelBogged.java`

> The bogged: vanilla's skeleton with 1.21's six mushroom planes on its head (64x32 texture), hidden
> once it has been sheared.

无类级注释：`BoggedClient`、`RenderBogged`

## com.canoestudio.retrofuturetrickytrials.breeze

### `BreezeAI`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/BreezeAI.java`

> The breeze's fight, as 1.21.11's {@code BreezeAi} runs it: one goal standing in for the brain's FIGHT activity
> ({@code Shoot}, {@code LongJump}, {@code Slide}, tried in that order each tick) and the IDLE activity's
> {@code SlideToTargetSink}. The brain's memories are the breeze's own timers ({@link EntityBreeze}), counted down
> every tick:
>
> <ul>
>   <li>{@code BREEZE_SHOOT} ({@code shootWindow}): 100 ticks on landing, 60 when a slide ends. Shooting needs it;
>       jumping and sliding need it gone. A shot ends it, and so does a target 16 blocks or more away.</li>
>   <li>{@code BREEZE_JUMP_COOLDOWN}: 10 ticks after landing, 2 when hurt in the last 40 ticks.</li>
>   <li>{@code BREEZE_SHOOT_COOLDOWN}: 10 ticks after a shot. {@code BREEZE_JUMP_INHALING}: 10 ticks before a jump.</li>
> </ul>
> So a breeze with a target 4 to 16 blocks away and room above jumps behind it, lands, shoots once, and jumps again.

### `BreezeContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/BreezeContent.java`

> Stream 3: the breeze, the breeze rod and wind charges.
>
> <ul>
>   <li>{@link EntityBreeze} ({@code breeze}, entity id 1), with a spawn egg; it spawns only where something
>       places it (trial spawners, stream 7).</li>
>   <li>{@link EntityWindCharge} ({@code wind_charge}, 2) and {@link EntityBreezeWindCharge}
>       ({@code breeze_wind_charge}, 3); the burst itself is {@code common/WindBurst}.</li>
>   <li>{@code breeze_rod} (four wind charges each; the mace's handle and repair item and a brewing
>       ingredient in later streams, found by name) and {@link ItemWindCharge}, which dispensers shoot.</li>
>   <li>Advancements <i>Blowback</i> and <i>Who Needs Rockets?</i> (JSON).</li>
> </ul>
> Off ({@code breeze.enabled}), nothing is registered.

### `BreezeEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/BreezeEvents.java`

> Breezes turn projectiles back, and trial mobs do not fight each other over a breeze's stray charge.
>
> <ul>
>   <li><b>Deflection</b> (1.21's {@code REVERSE}): an arrow, thrown item, fireball or any other projectile
>       about to hit a breeze is sent back at half its speed, turned 170-190 degrees, with the breeze's
>       deflect sound. Wind charges are not deflected; they hit.</li>
>   <li><b>No anger</b> (1.21's {@code no_anger_from_wind_charge}): a breeze, skeleton, stray, bogged, zombie,
>       husk, spider, cave spider or slime hit by a mob's wind charge does not turn on that mob.</li>
> </ul>

### `EntityAbstractWindCharge`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/EntityAbstractWindCharge.java`

> A wind charge in flight, the player's or the breeze's: no gravity, no drag in air, one damage to what it
> hits directly, then a {@link WindBurst}. Hitting it (a melee attack or another projectile) sends it the
> way the attacker is looking, at its own speed, as 1.21 deflects fireballs; the attacker becomes its owner.
>
> <p>It never hits its owner or another wind charge, and bursts once it climbs 30 blocks above the build
> limit.

### `EntityBreeze`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/EntityBreeze.java`

> The breeze (1.21): 30 health, a trial chamber's wind spirit. It keeps its distance with long jumps,
> shoots breeze wind charges at players and iron golems it can see within 16 blocks, takes no fall damage,
> and turns every other projectile back ({@code BreezeEvents}). Drops 1-2 breeze rods when a player kills it.
>
> <h2>Behavior</h2>
> 1.21.11's {@code BreezeAi} ({@link BreezeAI.Fight}): with a target more than 4 blocks away and four free blocks
> above, a 10-tick inhale, then a long jump to a spot 4-8 blocks behind the target, flying without drag; on landing a
> 100-tick window to shoot one wind charge (15 ticks charging), then the next jump 10 ticks after landing. Where it
> cannot jump it slides about its target and shoots after each slide. The brain's memories are the timers below,
> counted down on the entity's own tick.

### `EntityBreezeWindCharge`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/EntityBreezeWindCharge.java`

> The breeze's wind charge: a large burst, radius 3, plain explosion knockback, the breeze's own burst
> sound. Breezes are not pushed by it; deflected back at a breeze it still hits (<i>Blowback</i>).

### `EntityWindCharge`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/EntityWindCharge.java`

> The player's wind charge (thrown from the item or a dispenser): a small burst, radius 1.2, with 22%
> more knockback than a plain explosion (1.21's 1.22 multiplier). Breezes are not pushed by it.

无类级注释：`ItemWindCharge`

## com.canoestudio.retrofuturetrickytrials.breeze.client

### `ModelBreeze`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/client/ModelBreeze.java`

> The breeze's head and its three rods (the body of 1.21's breeze model, 32x32 texture). The rods turn
> about the body; the head bobs. The tornado below is {@link ModelBreezeWind}, on its own texture.

### `RenderBreeze`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/client/RenderBreeze.java`

> The breeze: body texture, full-bright eyes, and the translucent tornado with its texture drifting
> sideways, as 1.21 draws the wind.

无类级注释：`BreezeClient`、`ModelBreezeWind`、`ModelWindCharge`、`RenderWindCharge`

## com.canoestudio.retrofuturetrickytrials.bundle

### `BundleClickMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleClickMessage.java`

> Client to server: a bundle click on a slot of the open screen ({@link BundleClicks}). Packet id 55
> (the bundles block, 55-59).
>
> <p>Handled on the server thread, in order with the vanilla click packets around it. The server sends the
> changed slots and the cursor back itself, outside a vanilla click, so no update is swallowed as a
> predicted one.

### `BundleClicks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleClicks.java`

> Clicking with or on a bundle in a screen: 1.21.11's {@code BundleItem.overrideStackedOnOther} and
> {@code overrideOtherStackedOnMe}, run on both sides from the same numbers.
>
> <p>1.12.2's container has no hook for these, so the client decides with {@link #decide} before its
> screen sees the click, plays the click out locally with {@link #click} (as vanilla predicts clicks), and
> sends {@link BundleClickMessage}; the server plays it out again on the real container and sends the slots
> and the cursor back. In the creative screen the client alone decides, as it does for every creative click.

### `BundleContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleContent.java`

> Stream 11: bundles (1.21.2).
>
> <ul>
>   <li>{@code bundle} and {@code <color>_bundle} for the sixteen colors ({@link ItemBundle}); string over
>       leather, and any bundle with a dye ({@link RecipeBundleDye}).</li>
>   <li>Screens: {@link BundleClicks}, packets 55 ({@link BundleClickMessage}) and 56
>       ({@link BundleSelectMessage}); the client side is {@code bundle.client}.</li>
>   <li>A bundle destroyed as an item (fire, lava, cactus, an explosion) spills what it holds, as vanilla's
>       {@code onDestroyed}.</li>
>   <li>1.21.5's village chests: one bundle in a third of cartographer, tannery, weaponsmith and house
>       chests (Village &amp; Pillage's village loot tables; without it, the blacksmith's chest, 1.14's
>       weaponsmith).</li>
>   <li>Dispensers drop a bundle whole, as vanilla's do: 1.12.2's default.</li>
> </ul>

### `BundleContents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleContents.java`

> What a bundle holds: 1.21.11's {@code BundleContents}, kept in the bundle's NBT.
>
> <h2>NBT</h2>
> {@code BundleContents}: the stacks, newest first (a list of ordinary item stack compounds). {@code
> SelectedItem}: the index the scroll wheel picked, absent when nothing is picked. Vanilla keeps the
> selection out of saves and the network; here it is a tag that is only present while a player hovers the
> bundle in a screen, and every way out of that (moving off it, clicking it, closing the screen) clears it.
>
> <h2>Weight</h2>
> Exactly vanilla's, as fractions of a full bundle: one item weighs 1/(its stack size), a bundle weighs
> 1/16 plus what it holds, a beehive or bee nest with bees weighs a whole bundle. A bundle takes as much of
> a stack as fits under 1.

### `BundleSelectMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleSelectMessage.java`

> Client to server: the scroll wheel picked a stack in a bundle of the open screen, or the pick was cleared
> (-1): vanilla's {@code ServerboundSelectBundleItemPacket}. Packet id 56.
>
> <p>The client already shows the pick, so the server records it in its own copy of what that client was
> last sent: the pick alone sends nothing back, which would flicker while the wheel turns.

### `BundleTooltipLines`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleTooltipLines.java`

> The placeholder lines a bundle's tooltip carries where its image goes (the client draws the image over
> them). No client types, so the self-test can check them.
>
> <p>Screens do not show a tooltip's lines as the item gave them. 1.12.2's {@code GuiScreen.getItemToolTip}
> colors the name and puts gray ({@code §7}) before every other line, and other mods add their own codes.
> So a placeholder is found by the marker anywhere in the line, never by how the line starts.

### `ItemBundle`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/ItemBundle.java`

> The bundle and its sixteen dyed copies: 1.21.11's {@code BundleItem}.
>
> <ul>
>   <li>One per stack; what it holds is {@link BundleContents}.</li>
>   <li>Held down (use), it drops its stacks one at a time: the first at once, then one every 2 ticks
>       after the first 10, for up to 200 ticks.</li>
>   <li>The fullness bar: 1 + 12 x weight pixels, blue, red once full.</li>
>   <li>Clicks in screens: {@link BundleClicks}. The tooltip grid and the open look: {@code bundle.client}.</li>
> </ul>

### `RecipeBundleDye`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/RecipeBundleDye.java`

> Any bundle and one dye make the bundle of that color with the same contents: 1.21.11's
> {@code crafting_transmute} recipes (group {@code bundle_dye}). A bundle already of that color makes
> nothing, as vanilla's transmute recipe refuses an unchanged result.
>
> <p>The dye is any {@code dye<Color>} ore-dictionary item, vanilla's dye first among them.

无类级注释：`BundleSlots`、`WorldListener`

## com.canoestudio.retrofuturetrickytrials.bundle.client

### `BundleClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/client/BundleClient.java`

> The client side of bundles, all through Forge events (no patching).
>
> <ul>
>   <li><b>Clicks</b> (vanilla's {@code AbstractContainerMenu.tryItemClickBehaviourOverride}): a left or right
>       press on a slot that {@link BundleClicks#decide} calls a bundle click never reaches the screen, nor
>       its release; the click is played out here and sent to the server. In the creative screen it is
>       played out here alone, on the player's own inventory slots only, and the inventory sends its
>       changed slots as every creative click does.</li>
>   <li><b>Right-button drags</b>, with Mouse Tweaks only: a right press with a bundle on the cursor is
>       taken from Mouse Tweaks (which would put the bundle down in the first empty slot), and each stack
>       the mouse passes over while the button is held is packed, as a left click on it would pack it. The
>       first slot gets the ordinary right click if it is empty. Without Mouse Tweaks a right press is
>       untouched, as before.</li>
>   <li><b>The wheel</b> over a bundle picks a stack (vanilla's {@code BundleMouseActions} and
>       {@code ScrollWheelHandler}); moving off the bundle, shift-clicking it, a hotbar key over it, a plain
>       click on it and closing the screen clear the pick.</li>
>   <li><b>The tooltip</b>: {@link BundleTooltip}, also shown while carrying something, as vanilla does.</li>
>   <li><b>The open look</b>: {@link BundleModels}.</li>
> </ul>

### `BundleModels`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/client/BundleModels.java`

> The open bundle: 1.21.11's {@code items/<bundle>.json}. In a screen, while a stack is picked, the bundle is
> drawn as its open back, the picked item, and its open front ({@code bundle_open_back} sits 16 behind,
> {@code bundle_open_front} 16 in front, as their models say); anywhere else, and with nothing picked, the
> closed bundle.
>
> <p>1.12.2's item models cannot draw another item, so the bundle's baked model is wrapped: its overrides
> pick an open model while something is picked, the open model is drawn by {@link Renderer} in the GUI
> and is the closed model everywhere else.

### `BundleTooltip`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/client/BundleTooltip.java`

> The bundle's tooltip image: 1.21.11's {@code ClientBundleTooltip}, every size and position its own.
>
> <p>1.12.2's tooltips are text lines only, so the bundle's tooltip gets blank placeholder lines right after
> its name (where vanilla puts the image), as many as the image is tall, each wide enough for the 96-pixel
> grid; when the tooltip is drawn the image is drawn over them ({@link BundleTooltipLines}).

### `MouseTweaksCompat`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/client/MouseTweaksCompat.java`

> Whether Mouse Tweaks' right-button drag (its "RMB tweak") is on for a screen. Read by reflection, so Mouse
> Tweaks is never needed to build or run.
>
> <p>Mouse Tweaks 2.10 for 1.12.2 keeps its settings in {@code yalter.mousetweaks.Main.config} and whether it
> is off for the open screen in {@code Main.disableForThisContainer}, worked out on the first frame of each
> screen ({@code Main.oldGuiScreen}). Before that frame, the screen's own opt-outs are asked here:
> {@code @MouseTweaksIgnore} and the {@code IMTModGuiContainer*} interfaces.

## com.canoestudio.retrofuturetrickytrials.chambers

### `ChamberBiomes`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberBiomes.java`

> 1.21's {@code Structure.isValidBiome} for trial chambers: the noise biome of the stub's quart must be in
> {@code #has_structure/trial_chambers} (every overworld biome but the deep dark).
>
> <ul>
>   <li>Caves &amp; Cliffs' 1.18 terrain has three-dimensional noise biomes. Its generator keeps its terrain core's
>       {@code BiomeSource} behind {@code biomes3d}, reached by reflection as Wild Update's ancient cities reach it
>       (Backport Core has no public way yet); the quart's biome name is checked against the tag.</li>
>   <li>1.12.2's terrain has one biome per column, all of them in the tag (oceans, rivers, beaches and mushroom
>       fields included), so any overworld biome passes, except where Wild Update's deep dark is at the stub (its
>       {@code DeepDark.at}, found by name when it is installed).</li>
> </ul>

### `ChamberLayout`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberLayout.java`

> 1.21.11's jigsaw assembly ({@code JigsawPlacement.addPieces} and its {@code Placer}) for trial chambers, draw for
> draw: the start height, the start piece's rotation and element, then the children, each jigsaw in shuffled order
> sorted by {@code selection_priority}, the pieces they open queued by {@code placement_priority}
> ({@code SequencedPriorityIterator}), the pools looked up through the structure's {@code pool_aliases}, all inside a
> box {@code max_distance_from_center} out from the start and kept {@code dimension_padding} off the world's floor and
> roof (Backport Core's {@link ModernJigsaw}). Every chamber piece is rigid, so the ground is never asked.
>
> <p>The layout is always worked out in 1.21's own heights (y -64 to 319), so it is vanilla's piece for piece;
> {@link TrialChambersStructure} then moves it to the world's start height. The stub is ours; the placer, pools,
> elements, templates and pool aliases are Core's.

### `ChamberLoot`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberLoot.java`

> The chambers' chests, barrels, dispensers and decorated pots name 1.21's loot tables ({@code LootTable} in their
> block entity data). Backport Core's palette renames each to ours, {@code retrofuturetrickytrials:chambers/<path>}, an
> empty 1.12.2 table that this fills at load with one entry: a roll of vanilla's own file through the trials
> stream's {@link ModernLoot}, which reads 1.21's functions and looks every item up when the container is opened.

### `ChamberPiece`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberPiece.java`

> A piece of a trial chamber: Backport Core's jigsaw piece, placed as 1.21's {@code SinglePoolElement} places it
> ({@code getSettings}): the element's processor list, then the list's {@code protected_blocks}
> ({@code #features_cannot_replace}), which Core does not read; {@code ignore_waterlogging}, so a block placed in an
> aquifer stays dry; no air skipped. As 1.21's {@code PoolElementStructurePiece} it tells the terrain how it meets
> the ground ({@link TerrainAdaptation.AdaptingPiece}).

### `ChambersContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChambersContent.java`

> Stream 10: 1.21's trial chambers.
>
> <ul>
>   <li>The structure ({@link TrialChambersStructure}): 1.21.11's structure set, structure, pools, processor list and
>       templates, unchanged ({@code tools/chambers/generate.py}), laid out by 1.21's own jigsaw rules
>       ({@link ChamberLayout}), placed by Backport Core's templates and scattered driver.</li>
>   <li>Inside: the trials stream's trial spawners (their 1.21 configs, picked per chamber by the pool aliases), vaults
>       and ominous vaults; chests, barrels, dispensers and pots roll 1.21's tables ({@link ChamberLoot}); breezes and
>       bogged come from their streams' spawner configs.</li>
>   <li>No natural spawns inside a piece (1.21's {@code spawn_overrides}, every category empty, by piece).</li>
>   <li>{@code /locate structure minecraft:trial_chambers} (Backport Core), and the terrain adapts where a world's
>       generator can ({@code terrain_adaptation: encapsulate}).</li>
>   <li>The advancement <i>Minecraft: Trial(s) Edition</i>, parent of the trials stream's <i>Under Lock and Key</i>.</li>
>   <li>The trial explorer map, sold by cartographers at journeyman ({@link ExplorerMap}).</li>
> </ul>

### `ChamberSettings`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberSettings.java`

> 1.21.11's {@code worldgen/structure/trial_chambers.json} and {@code worldgen/structure_set/trial_chambers.json}, read
> from this jar's copies (written by {@code tools/chambers/generate.py}), so every number is vanilla's file.

### `ChamberShell`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberShell.java`

> 1.21's {@code terrain_adaptation: encapsulate} for a terrain that cannot add it to its own density (1.12.2's, and
> Caves &amp; Cliffs' 1.18 generator, whose Beardifier has no encapsulate). 1.21.11's {@code Beardifier.compute}
> gives every rigid chamber piece {@code getBuryContribution(dx / 2, dy / 2, dz / 2) * 0.8}, the distances outside
> its box, and every junction {@code getBeardContribution * 0.4}; the terrain adds that to its density, so where a
> chamber reaches the sea or a cave it is wrapped in rock rather than left open. Here the sum is added, exactly, to a
> density read off the blocks already there, {@link #ROCK} for rock and minus it for open space (air or liquid), as
> Wild Update Backport's ancient city beard does: open space within about five blocks of a piece becomes rock, and a
> junction's slope carves a little rock away above its ground.
>
> <p>Without it, a chamber whose top rises above the sea bed (1.21's layouts reach 70 blocks above the start, which
> 1.12.2's shallower world puts at the sea bed or above) stands bare in the water.

### `ExplorerMap`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ExplorerMap.java`

> The trial explorer map (1.21): 1.21.11's {@code VillagerTrades} cartographer, journeyman level,
> {@code TreasureMapForEmeralds(12, #on_trial_chambers_maps, "filled_map.trial_chambers", TRIAL_CHAMBERS, 12, 10)}.
>
> <ul>
>   <li>The map: a zoom-2 map centered on the nearest trial chambers ({@code #on_trial_chambers_maps} is
>       {@code minecraft:trial_chambers} alone), with the biome preview, a {@code "+"} decoration of today's trial
>       chambers type (Backport Core's {@link MapIcons}: its sprite and the map item's color, 12741452) and the name
>       {@code filled_map.trial_chambers}. The search is Backport Core's {@code /locate}, today's 100 regions out from
>       the villager.</li>
>   <li>The trade: 12 emeralds and a compass, 12 uses. With Village &amp; Pillage Backport, its current-Java
>       cartographer table ({@code trades.modernCartographer}) already sells this map at journeyman; with its 1.14
>       table, this mod adds the map to that table's journeyman pool through Backport Core's {@link TradeRegistry}.
>       Without it, 1.12.2's cartographer career gets it at its fourth level, beside the monument map, which is where
>       1.21.11 has it too.</li>
>   <li>No vanilla 1.21.11 chest holds one (its only {@code exploration_map} loot is the buried treasure map).</li>
> </ul>

### `FaceAttached`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/FaceAttached.java`

> Buttons and levers of today's structure files: {@code face} (floor, wall, ceiling) and {@code facing} to 1.12.2's one
> {@code facing}. Backport Core reads Minecraft's Flattening table backwards, which lists a floor or ceiling button only
> as {@code facing=north}; a floor button facing east (the trial chambers' wall dispensers) scored the same against the
> wall button facing east and came out as that, hanging on air. Here every combination maps: a floor button is
> 1.12.2's {@code up}, a ceiling one {@code down}, a wall one its facing; a lever on the floor or ceiling is
> {@code up_x}/{@code up_z} or {@code down_x}/{@code down_z} by the axis it faces along.

### `QuietGen`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/QuietGen.java`

> Block changes as today's world generation makes them: {@code WorldGenRegion.setBlock} never updates neighbors, so
> a ladder, a door or a redstone wire placed before its support stays where it is. Forge's block snapshot capture does
> the same in 1.12.2 ({@code World.setBlockState} skips {@code markAndNotifyBlock}); the snapshots taken are dropped
> afterwards rather than restored. Nested inside someone else's capture, it leaves their snapshots alone.
>
> <p>The snapshots go to a list of their own ({@link Dropped}) while the body runs. Forge takes a set that changes
> nothing back out with {@code ArrayList.remove(Object)}, which searches from the front with
> {@code BlockSnapshot.equals}: a chamber chunk sets tens of thousands of blocks, so every unchanged one walked the
> whole list (1.7% of the server thread while flying into new chunks, 2026-12-01 Spark profile).

### `TrialChambersStructure`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/TrialChambersStructure.java`

> 1.21's trial chambers: structure set {@code trial_chambers} (its {@code random_spread} grid, read from vanilla's file
> by {@link ChamberSettings}), the jigsaw structure of {@link ChamberLayout}, valid where the stub's noise biome is in
> {@code #has_structure/trial_chambers} ({@link ChamberBiomes}). Built from the populate step by Backport Core's
> scattered driver, so it works on any terrain.
>
> <p>Heights (decided 2026-11-07): in a world that goes down to y -64 (Caves &amp; Cliffs' extended height) the
> structure is where 1.21 puts it. In a world that starts at y 0 the start height is mapped proportionally,
> {@code (y + 64) * 256 / 384}: 1.21's y -40 to -20 become y 16 to 29, and the whole layout moves with the start, so
> it is still vanilla's piece for piece.
>
> <p>The mapping squeezes 1.21's depth but not the layout, so a tall layout started high can reach y 60 and more,
> where 1.21's never come near the surface. Where its top would reach the bare terrain's ground (or a sea bed) less
> than {@value #COVER} blocks over it, or its {@code encapsulate} rock would rise over the ground or a sea bed, the
> whole layout goes down until it does not ({@link #bury}): flat land near sea level, as Realistic Terrain Generation
> makes, otherwise showed its top floor in the grass, and seas its rock as grassy islands (TT 1.1.6). 1.21's
> chambers, at y -40 to -20, never show from the surface. A layout too tall to go under the ground there at all (a sea
> bed, or low land over a tall layout) does not start; generation,
> {@code /locate} and the explorer map all ask {@link #canStartAt}, so they agree.
>
> <p>Every world, extended or not (TT 1.3.0): in a world that goes below y 0 (Caves &amp; Cliffs' extended height on its
> own type, and on Default, Biomes O' Plenty, RTG, OTG and the rest it extends) the start is 1.21's, y -40 to -20, but
> a tall layout there could still reach a sea bed or low land, where it stood as a bare tuff box in the sea or on the
> grass. It goes down the same way ({@link #bury}, no lower than 1.21's {@code dimension_padding} over the world's
> bottom), and does not start where it would still show. In a world that starts at y 0 chambers do not start in an ocean,
> river or other water biome, and where the terrain cannot be predicted not with any piece under one ({@link #watery}).
>
> <p>Where a piece still meets open space (a cave or an aquifer), 1.21's {@code encapsulate} wraps it in rock
> ({@link ChamberShell}), under the ground only.

## com.canoestudio.retrofuturetrickytrials.client

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturetrickytrials/client/ClientSetup.java`

> Client-only setup. A dedicated server never loads this class: the mod class reaches it through a
> no-argument call, which names no client type.
>
> <ul>
>   <li>A model for every item model request in {@link Content#itemModels()} - by exact name, never by
>       walking the model registry's keys, which some performance mods bake lazily.</li>
>   <li>One model name per multipart block ({@link Content#multipart}).</li>
> </ul>

### `FallingLeafParticle`

`src/main/java/com/canoestudio/retrofuturetrickytrials/client/FallingLeafParticle.java`

> 26.3's {@code FallingParticle} with the numbers {@code FallingLeavesParticle}'s pale oak, poplar and tinted leaves
> providers all pass: gravity 0.07 (x 1.2 x 0.0025), wind 10, swirl on, flow-away off, size 2 x (0.05 or 0.075),
> falling at 0.021 from the start; lives up to 300 ticks and is gone when it lands or stops against something.
> The tinted leaf ({@code TintedLeavesProvider}) takes its color from the leaves it fell from.

## com.canoestudio.retrofuturetrickytrials.common

### `Content`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/Content.java`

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

### `Guis`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/Guis.java`

> The mod's one GUI handler. A stream registers its container factory here (server and client) and, from
> its client class, its screen factory; the gui id is the stream's row number in {@code docs/PLAN.md}.
>
> <p>Factories return {@code Object} so no client type appears in a signature a server loads.

### `GustMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/GustMessage.java`

> Server to client: a wind burst went off here; draw its gust. Packet id 0 (common's block).
>
> <p>The handler names no client type: it hands plain numbers to {@code common.client.ClientGust}, which
> only a client ever loads.

### `ItemTrigger`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/ItemTrigger.java`

> An advancement trigger that fires with an item and passes when the criterion's {@code "item"} (1.12.2's
> item predicate) matches it: 1.21's {@code crafter_recipe_crafted}, keyed on what was made.

### `Owners`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/Owners.java`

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
> this mod copies (copper ingot, raw copper, honeycomb, Bad Omen) in its {@code ItemOwnership}
> (Backport Core 1.2.0, CORE_REQUESTS #1). Caves &amp; Cliffs hands a switched-off stream's blocks to a
> pseudo-owner, so {@link BlockOwnership#owner} can return one; ask {@link #present} or {@link #copy}, never
> compare an owner with a mod id. When an owner is added to a world that has our copies, Core renames them
> ({@code ownership.CopyRemapping}, #2).

### `ValueTrigger`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/ValueTrigger.java`

> An advancement trigger that fires with a number and passes when it is at least the criterion's minimum,
> read from one named key: {@code "min_height"} for 1.21's {@code fall_after_explosion} with its
> {@code distance.y.min}, {@code "min_damage"} for a mace smash's damage. 1.12.2 lacks both.

### `VanillaAdvancements`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/VanillaAdvancements.java`

> 1.21's additions to vanilla advancements, for this mod's mobs and effects:
> <ul>
> <li><i>Monster Hunter</i> and <i>Monsters Hunted</i>: the bogged and the breeze (1.21), the creaking (1.21.4), and
> 1.21.11's parched, zombie nautilus and zombie horse (with this mod's zombie horses spawning), through Backport Core
> 1.5.0's {@code MonsterHunter}.</li>
> <li><i>How Did We Get Here?</i>: Wind Charged, Weaving, Oozing, Infested, Trial Omen and Breath of the Nautilus,
> through Core 1.5.0's {@code AllEffects} (Raid Omen is Village &amp; Pillage's, with the raids).</li>
> <li><i>A Furious Cocktail</i> ({@code nether/all_potions}): the four potions' effects of 1.21. Core has no list for
> it, so this is Buzzy Bees Backport's way ({@code AdvancementTweaks}): the loaded advancement's effects criterion is
> replaced by reflection, checked every server tick against the manager's current object (a reload makes a new one),
> and the players' progress is read again after a change. Effects another mod added the same way are kept.</li>
> </ul>

### `WindBurst`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/WindBurst.java`

> 1.21's wind burst: the explosion of a wind charge, the breeze's charge, the mace's Wind Burst and the
> Wind Charged effect. It breaks and damages nothing; it knocks entities back and triggers blocks.
>
> <h2>What it does</h2>
> <ul>
>   <li><b>Knockback</b> by vanilla explosion's rule: every entity within twice the radius is pushed from
>       the center, by (1 - distance / (2 radius)) times how much of it the burst can see, times the
>       burst's knockback; Blast Protection reduces it. Creative players flying and spectators are left
>       alone.</li>
>   <li><b>Blocks</b> reached by vanilla explosion's rays (only barrier and bedrock stop them): wooden
>       doors, trapdoors and fence gates flip unless powered by redstone; buttons press; levers flip;
>       chorus flowers and decorated pots break; lit candles go out. Iron doors and trapdoors are not
>       moved, and neither is anything in {@link #isImmovable}. Blocks a later stream makes openable by
>       wind (copper doors) join with {@link #openable}.</li>
>   <li><b>Fall damage</b> (players): after a burst launches a player, only the part of the next fall
>       that ends below the burst counts. Landing at least 7 blocks away vertically from a wind charge's
>       burst fires {@link #FALL_AFTER_WIND_CHARGE} (<i>Who Needs Rockets?</i>).</li>
>   <li><b>Gust particles</b> for every player within 64 blocks (one packet).</li>
> </ul>

## com.canoestudio.retrofuturetrickytrials.common.building

### `BlockShapedSlab`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/building/BlockShapedSlab.java`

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
> ({@code Content.ignoreProperties}).
>
> <p>{@link #isDouble()} is answered by the subclass rather than read from a field, because
> {@code BlockSlab}'s constructor calls it before any field of this class is assigned.

### `BlockShapedStairs`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/building/BlockShapedStairs.java`

> Modern stairs. Vanilla's {@link BlockStairs} already does corners, upside-down placement and copying
> its strength and sound from the block it is made of; it only hides its constructor.

### `Shapes`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/building/Shapes.java`

> The stairs, slab and wall cut from one block, registered and named the modern way:
> {@code <prefix>_stairs}, {@code <prefix>_slab} (+ {@code <prefix>_double_slab}), {@code <prefix>_wall}.
>
> <p>The base block need not be registered by this mod (a copy's owner may provide the real one); the
> shapes copy strength, sound and tool from whatever base they are given.

## com.canoestudio.retrofuturetrickytrials.common.client

### `ClientGust`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/client/ClientGust.java`

> Client side of {@code GustMessage}: 1.21's gust emitters. A large one (the breeze's charge, Wind Burst)
> puffs twelve 12-frame gusts over a 1.5-block ball; a small one (a thrown wind charge) seven 7-frame
> small gusts over 0.6 blocks. The frames are stitched into the block atlas, so the particles draw with
> vanilla's own particle layer.

无类级注释：`ParticleGust`

## com.canoestudio.retrofuturetrickytrials.copper

### `BlockCopperOre`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/BlockCopperOre.java`

> Our copy of Caves &amp; Cliffs' copper ore (registered only without it): hardness 3, blast resistance 3,
> a stone pickaxe, 2-5 raw copper with Fortune's multiplying rule, no experience.

### `CopperBlocks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperBlocks.java`

> Every copper block shape: Caves &amp; Cliffs' four (copied, the same classes' behavior: hardness 3, blast
> resistance 6, a stone pickaxe) and 1.21's five. Each ages on random ticks through {@link Weathering}
> unless it is waxed or fully oxidized.

### `CopperContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperContent.java`

> Stream 2: 1.21's copper blocks, and copies of Caves &amp; Cliffs' 1.17 copper when it is absent.
>
> <h2>1.21's blocks</h2>
> Chiseled copper, copper grates, copper bulbs, copper doors and copper trapdoors, each in four stages and
> waxed: 40 blocks, aging, waxing and scraping as all copper does.
>
> <h2>The copies (Rule 1)</h2>
> Caves &amp; Cliffs owns copper. Without it, this registers its copper ore, raw copper and its block, the
> copper ingot and its 32 copper blocks plus 8 double slabs, under the same names, states and metadata
> (checked against its published table, {@code caves-and-cliffs-copper-states.md}), with its ore
> generation (stone only: deepslate is its) and smelting. With it, none of these exist here and every
> recipe takes its blocks. All or nothing: the copies are one set.

### `CopperEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperEvents.java`

> What players and lightning do to this mod's copper, as Caves &amp; Cliffs does to its own (it handles its
> blocks; this handles only blocks registered under this mod's id, so nothing happens twice).
>
> <ul>
>   <li><b>Right click</b> (current Java): honeycomb waxes copper (one used); an axe takes the wax off first,
>       otherwise scrapes off one stage of oxidation (one durability). A door's two halves change together.
>       The arm swings and nothing else happens.</li>
>   <li><b>Lightning</b>: a real bolt striking our copper (or a lightning rod standing on it) turns that block
>       back to unaffected, then walks 3-5 random paths of 1-8 steps through touching copper, scraping one
>       stage off each of our blocks it reaches.</li>
> </ul>

### `CopperOreGenerator`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperOreGenerator.java`

> Our copy of Caves &amp; Cliffs' copper ore veins, registered only with the copies: {@code veinsPerChunk} veins
> (6) of up to {@code veinSize} (10), evenly between {@code minY} and {@code maxY} (1-96), in the
> Overworld's stone (granite, diorite and andesite included), in superflat only with {@code decoration} (ores are
> decoration there, as 1.12's). Its deepslate copper ore
> is not copied: without that mod there is no deepslate. Placed inside the population window.
>
> <p>A vein is a line of overlapping blobs: a random direction and length from the vein size, with a
> blob radius that swells toward the middle (the same shape as the owner's).

### `CopperStage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperStage.java`

> The four oxidation stages, in order, with their registry name prefixes and map colors. The same as
> Caves &amp; Cliffs' (the owner of copper), so our copies of its blocks match it exactly.

### `DoorWater`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/DoorWater.java`

> Patch P25's hook (docs/PATCHES.md): water never flows into our doors, as in vanilla, where {@code
> FlowingFluid.canHoldFluid} refuses a {@code DoorBlock} (1.12.2's {@code BlockDynamicLiquid.isBlocked}).
>
> <p>Called from Fluidlogged API's flow, for a door, sign, ladder or sugar cane it was about to let water displace.
> Our doors are never waterlogged (Backport Core keeps the family's doors dry, as 1.13 and later do), so displacing
> one would replace it with water: a door placed in water broke at once, and one beside water as soon as it spread.

### `Weathering`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/Weathering.java`

> The oxidation chain every copper block belongs to: what it oxidizes into, what scraping returns it to,
> and its waxed and unwaxed forms. The same table and the same rule as Caves &amp; Cliffs'
> {@code copper/Weathering} (whose author proposes it for Backport Core), so copper ages alike whichever
> mod a block comes from.
>
> <h2>Oxidation (current Java)</h2>
> On each random tick an unwaxed copper block that is not fully oxidized tries to age with chance
> 64/1125. It looks at every other unwaxed copper block within a Manhattan distance of 4: if any is less
> oxidized it stops; otherwise, with {@code a} as many at its own stage and {@code b} more oxidized, it
> ages with chance {@code ((b + 1) / (a + b + 1))^2}, times 0.75 while unaffected.
>
> <h2>Two mods' copper</h2>
> The table is Backport Core's ({@code copper.Oxidation}, CORE_REQUESTS #5), shared by every mod's copper. Until
> Caves &amp; Cliffs enters its own blocks there, they are entered by name ({@link #addOwnersBlocks}), so our
> bulbs and doors wait for its copper and age with it.
>
> <p>States carry across by property (stairs keep facing, half and shape; bulbs stay lit; a door's two
> halves change together).

## com.canoestudio.retrofuturetrickytrials.coppergear

### `CopperGearBlocks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearBlocks.java`

> 1.21.9's copper blocks: the copper torch, and copper bars, chains and lanterns in four stages, waxed or not.
>
> <p>Numbers are 1.21.11's {@code Blocks}: bars and chains hardness 5, resistance 6; lanterns 3.5 and light 15; the
> torch breaks at once and gives light 14. Bars, chains and lanterns need a pickaxe (any) to drop.

### `CopperGearContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearContent.java`

> Stream 20: 1.21.9's copper tools and items.
>
> <ul>
>   <li><b>Copper nugget</b> (9 from an ingot and back).</li>
>   <li><b>Copper tools</b>: sword, pickaxe, axe, shovel, hoe of 1.21.9's {@code ToolMaterial.COPPER}: 190 uses,
>       speed 5, +1 damage (stone's damage and attack speeds), enchantability 13, stone's mining level.</li>
>   <li><b>Copper armor</b>: 1.21.9's {@code ArmorMaterials.COPPER}: durability 11 (121/176/165/143), defense
>       2/4/3/1, no toughness, enchantability 8, {@code item.armor.equip_copper}.</li>
>   <li><b>Copper horse armor</b>: protection 4; found, not crafted (chests that hold iron horse armor).</li>
>   <li><b>Copper torch</b> (light 14, green flame), <b>copper lantern</b> (light 15), <b>copper bars</b> and
>       <b>copper chain</b>; bars, chains and lanterns in four oxidation stages and waxed.</li>
>   <li>Every copper tool, armor piece and the horse armor smelt to one nugget (0.1 experience).</li>
>   <li>Mobs wearing copper: {@link CopperGearHooks}.</li>
> </ul>
>
> <p>The copper ingot is Caves &amp; Cliffs' (Rule 1): its item when it is installed, else the copper stream's copy
> ({@code retrofuturetrickytrials:copper_ingot}). With neither (Caves &amp; Cliffs absent and the copper stream switched
> off) the items exist but nothing made from ingots can be crafted; the log says so.

### `CopperGearEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearEvents.java`

> Waxing, scraping and lightning for this stream's bars, chains and lanterns, as for every copper block.
>
> <p>The copper stream's {@code CopperEvents} does the same for every copper block under this mod's id, so while it is
> on either handler serves a click (the first one cancels the event, so it never happens twice) and its lightning
> already reaches these blocks; this stream's lightning runs only while the copper stream is off.

### `CopperGearHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearHooks.java`

> Patch P16 ({@code docs/PATCHES.md}): the armor a mob spawns with, as 1.21.9's {@code Mob.populateDefaultEquipmentSlots}.
>
> <p>Called at the head of {@code EntityLiving.setEquipmentBasedOnDifficulty}, which zombies, husks, zombie villagers,
> skeletons, strays and bogged call first (their weapons come after, unchanged). 1.21.9:
> <pre>
> if (random &lt; 0.15 * clampedAdditionalDifficulty) {
>     tier = nextInt(3)                       // leather, copper, gold (1.12.2: nextInt(2), leather or gold)
>     three times: if (random &lt; 0.1087) tier++  // 1.12.2: 0.095
>     stop = Hard ? 0.1 : 0.25
>     for head, chest, legs, feet:            // 1.12.2: feet first
>         if (not the first piece and random &lt; stop) break
>         if the slot is empty: wear tier's piece
> }
> </pre>
> Tiers 0-5: leather, copper, gold, chainmail, iron, diamond (23.60%, 32.23%, 33.29%, 9.73%, 1.10%, 0.04%).

## com.canoestudio.retrofuturetrickytrials.coppergear.client

无类级注释：`CopperGearClient`

## com.canoestudio.retrofuturetrickytrials.coppergolem

### `BlockCopperChest`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/BlockCopperChest.java`

> 1.21.9's copper chest ({@code CopperChestBlock}, {@code WeatheringCopperChestBlock}): a chest of copper, hardness 3,
> resistance 6, copper sounds, mined with a pickaxe. The unwaxed ones oxidize; honeycomb waxes them and an axe
> scrapes them ({@link CopperGolemEvents}). Copper chests of any stage join each other, never a wooden chest.
>
> <h2>Two halves, one block</h2>
> 1.21 joins copper chests of different stages and makes both halves the least oxidized one (unwaxed when only one
> was waxed); after that, whenever one half changes (oxidation, scraping, waxing, lightning) the other copies it.
> 1.12.2's chest code joins only identical blocks, so the same rule keeps them identical: {@link ItemCopperChest}
> places the least oxidized block on both sides, and {@link #neighborChanged} makes a half follow its partner. A
> double chest ages from one half only (1.21's: not the {@code right} one) and never while anyone has it open.

### `BlockCopperGolemStatue`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/BlockCopperGolemStatue.java`

> 1.21.9's copper golem statue ({@code CopperGolemStatueBlock}, {@code WeatheringCopperGolemStatueBlock}): what a
> fully oxidized copper golem turns into. Four poses (standing, sitting, running, star), cycled by using it with
> anything but an axe (honeycomb waxes an unwaxed one instead); a comparator reads the pose (1-4). 10 x 14 x 10 pixels,
> hardness 3, resistance 6, its own sounds, drops by hand, broken by pistons. The unwaxed ones oxidize, an axe scrapes
> a stage off and brings an unaffected unwaxed statue back to life as a copper golem ({@link CopperGolemEvents}).
>
> <p>Metadata: facing (2 bits) and pose (2 bits), all sixteen values. The item keeps the pose in its damage value and
> the custom name the golem had. The water is Fluidlogged API's (Backport Core's {@link Waterloggable}).

### `CopperGolemContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/CopperGolemContent.java`

> Stream 19: the copper golem (1.21.9). The copper golem ({@code copper_golem}, entity id 50; 51-54 unused), the eight
> copper chests and the eight copper golem statues (four stages, each waxed), their recipes, sounds, oxidation and
> waxing. No packets (95-99 unused): everything the client draws is synced entity data or block state.
>
> <p>Behavior is 1.21.11's ({@code CopperGolem}, {@code CopperGolemAi}, {@code TransportItemsBetweenContainers},
> {@code CopperChestBlock}, {@code WeatheringCopperChestBlock}, {@code CopperGolemStatueBlock},
> {@code WeatheringCopperGolemStatueBlock}, {@code CarvedPumpkinBlock}, {@code OfferFlowerGoal}), decompiled from the
> 1.21.11 client jar. Copper blocks and ingots are Caves &amp; Cliffs' when it is installed, the copper stream's copies
> otherwise, looked up by name.

### `CopperGolemEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/CopperGolemEvents.java`

> What the world does with the copper golem's blocks:
> <ul>
>   <li><b>Building</b> (1.21.9's {@code CarvedPumpkinBlock}): a carved pumpkin or jack o'lantern placed last onto a
>       copper block, in any of the pattern's orientations, makes a copper golem where the pumpkin was, at the copper
>       block's stage (unwaxed), and the copper block becomes a copper chest of that stage facing the pumpkin's way.
>       Snow and iron golems are tried first, as in 1.21. The pattern is checked after any block change at a pumpkin
>       (Forge's neighbor notification, which 1.12.2 sends right after the pumpkin's own golem check), so pumpkins
>       placed by players, endermen, pistons and dispensers all count. Dispensers place a pumpkin onto copper.</li>
>   <li><b>Right click</b> on chests and statues: honeycomb waxes, an axe takes the wax off or scrapes a stage; on an
>       unaffected unwaxed statue the axe brings the golem back.</li>
>   <li><b>Iron golems</b> (1.21.9's {@code OfferFlowerGoal}): their poppy offer can go to a copper golem too, and if
>       the offer runs its full 400 ticks close enough, the poppy goes onto its antenna.</li>
> </ul>

### `CopperGolemTransport`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/CopperGolemTransport.java`

> 1.21.11's {@code TransportItemsBetweenContainers} with the copper golem's settings ({@code CopperGolemAi}): an
> empty-handed golem walks to the nearest copper chest that has anything in it and takes up to 16 of the first stack;
> holding something, it walks to the nearest chest or trapped chest that is empty or already holds that item and puts
> it in. It searches 32 blocks across and 8 up and down (1 while riding), stands 60 ticks (3 s) at each chest with its
> lid open, plays its sound on the 9th, remembers up to 10 chests it tried for 6000 ticks (50 it could not reach), and
> when nothing fits it rests 140 ticks. It waits its turn behind another golem or a player at a chest.
>
> <p>Like a 1.21 brain behavior it is run every tick ({@link EntityCopperGolem#updateAITasks}), not through 1.12.2's
> task list, which only looks at starting a task every third tick. Its memories live on the golem.

### `EntityCopperGolem`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/EntityCopperGolem.java`

> 1.21.9's copper golem ({@code CopperGolem}, {@code CopperGolemAi}): 12 health, speed 0.2, steps up a block, never
> attacks, panics when hurt, opens and closes wooden doors, breathes under water and takes no fall damage. It sorts
> items from copper chests into chests ({@link CopperGolemTransport}).
>
> <h2>Oxidation</h2>
> Every 504000-552000 ticks of world time (21-23 days) it ages one stage, even while unloaded; fully oxidized and
> standing in air, it turns into a statue in a random pose with chance 0.0058 per tick. Honeycomb waxes it (no aging,
> no statue), an axe takes the wax off, or else scrapes a stage off, and each lightning bolt scrapes one stage off.
> {@code next_weather_age} is -1 for "not yet set" and -2 for waxed, as in 1.21.9.
>
> <h2>Its antenna</h2>
> 1.21.9 keeps the poppy an iron golem gives it in a {@code SADDLE} slot 1.12.2 lacks; here it is its own synced
> stack, saved as {@code antenna}. Shears take it off.

### `ItemCopperChest`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/ItemCopperChest.java`

> A copper chest's item. Placed beside a single copper chest of another stage, both halves become the least oxidized
> of the two (unwaxed when only one was waxed), as 1.21's {@code CopperChestBlock.getStateForPlacement} does.

### `ItemCopperGolemStatue`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/ItemCopperGolemStatue.java`

> A copper golem statue's item: its damage value is the pose it is placed in (1.21.9 keeps the pose in the item's
> block state). One item in the creative menu, standing, as in 1.21.9.

### `TileEntityCopperChest`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/TileEntityCopperChest.java`

> A copper chest's contents and lid: 1.12.2's chest, with the copper chest's open and close sounds for its stage
> (1.21.9), its block's name, and copper golems counted among those who have it open.

### `TileEntityCopperGolemStatue`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/TileEntityCopperGolemStatue.java`

> 1.21.9's {@code CopperGolemStatueBlockEntity}: the name the golem had, given back to the golem an axe revives and to
> the statue's item. Aging, waxing, scraping and posing keep it.

## com.canoestudio.retrofuturetrickytrials.coppergolem.client

### `CopperGolemAnimations`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/CopperGolemAnimations.java`

> 1.21.11's {@code CopperGolemAnimation}, keyframe for keyframe (written by {@code tools/coppergolem/animations.py}):
> walk and walk with an item (0.8333 s, looping), the idle head spin (3.5 s) and the four chest interactions (3 s,
> looping).

### `CopperGolemRenderers`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/CopperGolemRenderers.java`

> The copper chest's and statue's renderers (1.21.11's {@code ChestRenderer} with the copper materials, and
> {@code CopperGolemStatueBlockRenderer}), and their items' ({@code ChestSpecialRenderer},
> {@code CopperGolemStatueSpecialRenderer}).

### `ModelCopperChest`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/ModelCopperChest.java`

> 1.21.11's {@code ChestModel} (64x64 per half, the 1.15+ texture layout): bottom, lid and lock, single or one half of
> a double chest. Drawn in block space with y up and no flip, as 1.21's chest renderer draws it, so 1.21's copper
> chest textures fit as they are.

### `ModelCopperGolem`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/ModelCopperGolem.java`

> 1.21.11's {@code CopperGolemModel} (64x64): body with head and arms, two legs, and its animations
> ({@link CopperGolemAnimations}): walking (with or without an item), the idle head spin and the four chest
> interactions, each started where the entity's client tick started it.

### `ModelCopperGolemStatue`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/ModelCopperGolemStatue.java`

> 1.21.11's {@code CopperGolemStatueModel}: the copper golem model in one of four poses (standing is the golem's own
> layer; sitting, running and star are {@code createSittingPoseBodyLayer} and the others), unanimated. The root is
> turned to the statue's facing and upside down, as the statue renderer draws it without an entity's flip.

### `RenderCopperGolem`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/RenderCopperGolem.java`

> 1.21.11's {@code CopperGolemRenderer}: the texture of its stage, its glowing eyes, what it carries, and the block on
> its antenna (the poppy an iron golem gave it). Shadow 0.5.

无类级注释：`CopperGolemClient`

## com.canoestudio.retrofuturetrickytrials.crafter

### `BlockCrafter`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/BlockCrafter.java`

> The crafter (1.21): a 3x3 grid that crafts once per redstone pulse and ejects the result from its front.
>
> <p>Stored: {@link #ORIENTATION} (metadata 0-11). Shown: {@link #TRIGGERED} and {@link #CRAFTING}, read from
> the tile entity, which tells clients when they change. 1.21.11's numbers: hardness 1.5, blast resistance
> 3.5, pickaxe, a craft 4 ticks after the pulse. No tool is required (1.21.11 sets no
> {@code requiresCorrectToolForDrops}): it drops by hand, at hand speed, and a pickaxe is only quicker.

### `ContainerCrafter`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/ContainerCrafter.java`

> The crafter's screen on the server and the client: its nine slots at 1.21's places (26, 17), the
> player's inventory below.
>
> <h2>Switching slots off</h2>
> Clicking an empty grid slot with nothing on the cursor switches it off; clicking a switched-off slot
> switches it back on, as 1.21. Container clicks run on both sides (the client predicts, the server
> decides), so {@link #slotClick} does it on both. The server tells the client the switched-off slots and
> whether the crafter is powered through two window properties.

### `CrafterContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/CrafterContent.java`

> Stream 6: the crafter ({@code crafter}) and <i>Crafters Crafting Crafters</i>. Gui id 6 (its row).

### `CrafterOrientation`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/CrafterOrientation.java`

> 1.21's {@code orientation}: where the crafter's front faces and which way its top points, named
> {@code <front>_<top>} as vanilla's blockstate file names them. Twelve values, the block's metadata.

### `TileEntityCrafter`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/TileEntityCrafter.java`

> The crafter's nine slots, its switched-off slots, and its two shown states (triggered by redstone,
> crafting for 6 ticks after a craft).
>
> <h2>Hoppers</h2>
> Items spread out as 1.21 spreads them: a stack goes into a slot only if no later enabled slot is empty or
> holds less of the same item, so a hopper fills the grid evenly instead of piling one slot. They come out as
> from any container (1.21's crafter overrides only {@code canPlaceItem}): a hopper below takes from the first
> filled slot, top-left first.

## com.canoestudio.retrofuturetrickytrials.crafter.client

### `GuiCrafter`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/client/GuiCrafter.java`

> 1.21's crafter screen: its background, a red mark on switched-off slots, the redstone dot lit while
> powered, and the result the grid would make, shown at (134, 35) but never taken.

无类级注释：`CrafterClient`

## com.canoestudio.retrofuturetrickytrials.creaking

### `CreakingBrain`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingBrain.java`

> 1.21.11's {@code CreakingAi}, as a small brain of its own: two sensors and the core, idle and fight
> activities, with the memories they share as fields. Ticked by {@link EntityCreaking#updateAITasks()}, so it
> never touches {@code tasks}.
>
> <ul>
>   <li>Sensors, each every 20 ticks from a random start: {@code nearest_players} (players not in spectator mode
>       within the follow range, 32, nearest first; also the visible and the attackable ones) and
>       {@code nearest_living_entities} (living things within 16, and the visible ones).</li>
>   <li>Core: swim (0.8 a tick, while it can move); look at the look target (45-90 ticks); walk to the walk
>       target.</li>
>   <li>Idle: an active creaking targets the nearest attackable player; look at something within 8 blocks
>       every 30-60 ticks; one of: stroll at 0.3 (weight 2), walk to the look target at 0.3 (2), wait 30-60
>       ticks (1).</li>
>   <li>Fight (with a target, and only while it can move): walk at full speed to a target out of reach, attack
>       one in reach every 40 ticks, and drop a target that is no longer an attackable player nearby.</li>
> </ul>

### `CreakingContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingContent.java`

> Stream 13: the creaking ({@code creaking}, entity id 35), its spawn egg, sounds, loot table and the
> advancement <i>Heart Transplanter</i>. The heart it belongs to is stream 12's; the creaking plugs into it
> through {@link CreakingHeartHook}. Packet 65 ({@link CreakingFxMessage}) carries its particles.

### `CreakingFxMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingFxMessage.java`

> Server to client, packet id 65 (the creaking's block): the creaking's two modern particles, which 1.12.2 lacks.
>
> <ul>
>   <li>{@link #TRAIL}: 1.21.4's {@code trail} particle, one per entry (start, target, duration), all one color.
>       Sent to every player within 512 blocks, as vanilla's forced {@code sendParticles}.</li>
>   <li>{@link #CRUMBLE}: {@code block_crumble}: a count of still terrain particles of one block state, spread
>       by a gaussian around a center, each living 1-10 ticks. Sent within 32 blocks, as vanilla's unforced
>       one.</li>
> </ul>
> The handler names no client type: it hands plain numbers to {@code creaking.client.CreakingParticles}.

### `CreakingHeartHook`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingHeartHook.java`

> The creaking half of 1.21.11's {@code CreakingHeartBlockEntity}, reached by name from stream 12's
> {@code TileCreakingHeart} (see its javadoc). The heart keeps its state, ticker and comparator; this class keeps
> the link to its creaking (the creaking's UUID, saved in the heart's {@code Creaking} compound as
> {@code creaking}), spawns the creaking, sends the trail particles and the hurt sounds, and tears the creaking
> down.
>
> <p>Vanilla's per-heart fields that are not saved (the creaking itself once found, ticks existed, the update
> ticker, the emitter and its target) live in a {@link WeakHashMap} keyed on the tile object; a reloaded chunk
> makes a new tile and so starts them again, as vanilla's do.

### `EntityCreaking`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/EntityCreaking.java`

> The creaking: 1.21.11's {@code Creaking}.
>
> <ul>
>   <li>1 health, speed 0.4, 3 attack damage, follow range 32, step height 1.0625, 0.9 x 2.7 with eyes at 2.3, no
>       experience.</li>
>   <li>Freezes ({@code CAN_MOVE} false) while a player who can be attacked looks at it ({@link #checkCanMove}):
>       its movement, looking, jumping, body turning, pushing and knockback all stop. A frozen look within 12
>       blocks wakes it ({@code activate}): it targets that player, its eyes glow, and it stops making its
>       ambient sound. With no attackable player in range it goes back to sleep.</li>
>   <li>A heart's creaking ({@code home_pos}) cannot be hurt: anything that would hurt it (a living or projectile
>       attacker, or a player behind the damage) plays the invulnerable animation for 8 ticks and the sway sound,
>       and when a player was behind it, the heart sends its trails and spreads resin
>       ({@link CreakingHeartHook#creakingHurt}). It is fire immune, never uses portals, and dies the moment its
>       heart stops naming it. Only the void and {@code /kill} hurt it.</li>
>   <li>The heart broken, it twitches for 45 ticks with flickering eyes, then crumbles ({@link #tearDown}).</li>
>   <li>A spawn-egg creaking has no heart and dies to one hit.</li>
> </ul>
>
> The AI is 1.21.11's brain ({@link CreakingBrain}), ticked from {@link #updateAITasks()}; the creaking has no
> goals in {@code tasks}.

### `IllagersFleeCreaking`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/IllagersFleeCreaking.java`

> 1.21.4: illagers keep 8 blocks from a creaking ({@code AvoidEntityGoal(Creaking.class, 8.0F, walk, sprint)}), at
> 1.21.11's priorities and speeds: vindicators and Village &amp; Pillage's pillagers 1 (1.0, 1.2), evokers 3 (0.6, 1.0),
> illusioners 3 (1.0, 1.2).

## com.canoestudio.retrofuturetrickytrials.creaking.client

### `CreakingAnimations`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/client/CreakingAnimations.java`

> 1.21.11's {@code CreakingAnimation}, keyframe for keyframe: walk (1.125 s) and attack (0.7083 s), both looping,
> invulnerable (0.2917 s) and death (2.25 s).

### `CreakingPoser`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/client/CreakingPoser.java`

> 1.21.11's {@code CreakingModel.setupAnim} as plain math: the eight parts' poses (pivots from
> {@code createMesh}) for a render state. {@link ModelCreaking} copies the result onto its boxes; the self-test
> samples it on a server, since it names no client type.

### `ModelCreaking`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/client/ModelCreaking.java`

> 1.21.11's {@code CreakingModel} (64x64): root, upper body (head, body, arms) and legs. The pose is worked out by
> {@link CreakingPoser} (the head, the walk while it can move, and the attack, invulnerable and death keyframe
> animations) and copied onto the boxes here.

### `RenderCreaking`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/client/RenderCreaking.java`

> 1.21.11's {@code CreakingRenderer}: the model, shadow 0.6, and the glowing eyes (the head in the eyes texture,
> drawn full bright and additive) while the creaking is active. A twitching creaking draws no death tilt and no
> red tint, and its eyes flicker instead.

无类级注释：`CreakingClient`、`CreakingParticles`

## com.canoestudio.retrofuturetrickytrials.decor

### `DecorContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/DecorContent.java`

> Stream 9: the 1.21 and later paintings, banner patterns, music discs, pottery sherds and armor trim
> templates.
>
> <ul>
>   <li>21 paintings ({@link Paintings}) on our own painting entity ({@link EntityModernPainting}, id 25), placed
>       by vanilla's painting item as 1.21 places them ({@link DecorEvents#placePainting}). The creative inventory and JEI list each painting with its
>       variant, as 1.19.4 does ({@link PaintingItems}).</li>
>   <li>Banner patterns Flow and Guster (1.21) added to 1.12.2's pattern enum; Field Masoned and Bordure Indented
>       (1.21.2) are the items 1.21.2 now needs for the bricks and curly border patterns. With Village &amp;
>       Pillage the four are its loom's pattern items ({@link LoomPatterns}); without it they apply in the
>       crafting grid and are not used up.</li>
>   <li>Discs Creator, Creator (Music Box), Precipice (1.21), Tears (1.21.6, a ghast killed by a fireball a
>       player sent back) and Lava Chicken (1.21.7, a baby zombie riding a chicken).</li>
>   <li>Sherds Flow, Guster and Scrape, in the {@code potterySherd} ore name Trails &amp; Tales' decorated pot
>       reads, with their pot faces; templates Flow and Bolt, which Trails &amp; Tales' smithing reads
>       ({@code docs/CORE_REQUESTS.md} Decor-2).</li>
> </ul>

### `DecorEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/DecorEvents.java`

> Placing paintings with 1.21's choice, and the Tears and Lava Chicken drops.
>
> <h2>Paintings</h2>
> 1.12.2's painting item already picks as 1.21 does: every painting that fits the wall, then the largest of those,
> then one at random. 1.21's list is 1.12.2's 26 and our 21, so when the item places a vanilla painting (a right
> click on a wall made it, this tick) the choice is made again over all 47 and, when one of ours wins, ours hangs
> instead. Nothing else that spawns a painting (a summon, a loaded chunk) is touched.
>
> <h2>Discs</h2>
> 1.21.6's ghast table: Tears when the killing blow is a ghast fireball (a projectile) and a player hit it last, which
> in 1.12.2 is a fireball the player sent back. 1.21.7's zombie table: Lava Chicken from a baby zombie (zombies only,
> not husks or zombie villagers) riding a chicken, killed by a player.

### `EntityModernPainting`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/EntityModernPainting.java`

> A painting of 1.21's ({@link Paintings}): vanilla's painting in every respect but its picture, which 1.12.2's fixed
> painting atlas cannot hold. It hangs, breaks, drops a painting and sounds as 1.12.2's does; the variant is saved
> as {@code variant} (its name) and sent with the spawn packet. A custom name is kept as 1.21's and 26.3's are
> ({@link PaintingNames}).

### `ItemDecorDisc`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/ItemDecorDisc.java`

> A 1.21 music disc on 1.12.2's record item, so the jukebox, "Now Playing", the tooltip line
> ({@code item.record.<name>.desc}) and the record stat are vanilla's.
>
> <p>The disc carries its 1.21 comparator signal under the name the family's jukebox patch reads
> ({@code comparatorSignal()}; {@code docs/CORE_REQUESTS.md} Decor-1). Until that patch is shared, 1.12.2's jukebox
> counts the signal from the item id, as it does for every modded disc.

### `ItemPattern`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/ItemPattern.java`

> A banner pattern item when Village &amp; Pillage's loom is not installed: one to a stack, named "Banner Pattern"
> with the design below (Flow, Guster) or by its own name (Field Masoned, Bordure Indented), and left in the crafting
> grid when a banner recipe uses it, as a loom leaves it.

### `ItemTrimTemplate`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/ItemTrimTemplate.java`

> An armor trim smithing template (Flow, Bolt): "Smithing Template" with 1.21's four lines below it.
>
> <p>{@code DecorContent} registers each pattern with Core's {@code ArmorTrims}, which applies the trim at the smithing
> table and draws it from {@code retrofuturetrickytrials:textures/trims/models/armor/<pattern>[_leggings].png}. The
> smithing table is Trails &amp; Tales'; without it the template does nothing, but duplicates.

### `LoomPatterns`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/LoomPatterns.java`

> The four banner pattern items, and Village &amp; Pillage's loom.
>
> <h2>With Village &amp; Pillage</h2>
> Its loom's pattern slot takes only its own {@code ItemBannerPattern}, so our four items are made from that class,
> by name ({@link #item}); its loom then reads the pattern from the item as it does for the creeper charge. Its loom
> lists every enum pattern as freely chosen except the ones it knows need an item, which would put Flow and Guster
> on the free list, and 1.21.2 moved bricks and curly border behind their items too. {@link #arrangeLoom} moves those
> four from the free part of its list to the part that needs an item ({@code docs/CORE_REQUESTS.md} Decor-3 asks for a
> call to do this instead). Every step is checked; when the loom's code is not what this expects, nothing is changed
> and the patterns stay free there.
>
> <h2>Without it</h2>
> Our own {@link ItemPattern}: the four go into 1.12.2's crafting-grid banner recipe as a pattern's item, and stay in
> the grid, as 1.14 made patterns reusable ({@link #gridItems}). Bricks and curly border then need their 1.21.2 items
> there instead of a brick block and vines.

### `PaintingItems`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/PaintingItems.java`

> Painting items that carry their variant (1.19.4): the creative inventory lists the random painting, then one painting
> per placeable variant (1.12.2's 26 and our 21), ordered as 1.21.11's {@code CreativeModeTabs} orders them, by height
> then width. The variant is kept as 1.19.4 kept it, {@code EntityTag:{variant:"minecraft:<name>"}} (1.21.5 moved the
> same id into its {@code painting/variant} component). Such a painting hangs exactly that picture where it fits and
> fails elsewhere; pick-block on a hung painting gives its variant. A painting without a variant stays random.

### `PaintingNames`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/PaintingNames.java`

> Named paintings.
>
> <ul>
>   <li><b>Placing</b> (1.20.5, so always here): a renamed painting item hangs a painting with that custom name
>       ({@code HangingEntityItem.useOn} applies {@code EntityType.createDefaultStackConfig}, which copies
>       {@code custom_name}). 1.12.2's {@code ItemHangingEntity} drops the name; {@link DecorEvents} puts it on.</li>
>   <li><b>Breaking</b> (26.3): the painting drops a painting item with the painting's custom name
>       ({@code Painting.dropItem} sets {@code custom_name}; 1.21's dropped a plain one).</li>
>   <li><b>Showing</b> (26.3, "Paintings with custom names now also show those names when the player looks at
>       them"): 26.3's {@code PaintingRenderer.submit} now ends in {@code EntityRenderer.submit}, whose
>       {@code shouldShowName} is a custom name and the entity under the crosshair (or a name always shown); the
>       nameplate is the generic one, within 64 blocks ({@code client.PaintingNameplate}).</li>
> </ul>
> The 26.3 parts come with 26.3, that is, with Game Drops Backport installed.

### `Paintings`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/Paintings.java`

> The paintings 1.21 and 1.21.7 added, with 1.21.11's sizes in blocks ({@code data/minecraft/painting_variant}), in
> the order of its {@code placeable} tag. All 21 are placeable. 1.12.2's own 26 are 1.21's too, unchanged, and stay
> vanilla paintings.

### `PaintingsJei`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/PaintingsJei.java`

> JEI tells items apart by item and metadata only, so the variant paintings ({@link PaintingItems}) would show as one
> entry. The variant is their subtype; a random painting has none. Only JEI loads this class.

### `Patterns`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/Patterns.java`

> New banner patterns in 1.12.2's {@link BannerPattern} enum.
>
> <p>A constant added with {@link EnumHelper} is a pattern like any other: a banner stores it by its hash, and the
> client draws {@code minecraft:textures/entity/banner/<file>.png} and {@code .../shield/<file>.png}, which this
> mod ships under the {@code minecraft} domain. Nothing in 1.12.2 switches on this enum, so adding to it during
> registration is safe (unlike the creature types, see the memory note on switch tables).
>
> <p>Modern banners name patterns by id ({@code minecraft:flow}); 1.12.2 needs a hash, and 1.21's patterns never
> had one, so ours are {@code flw} and {@code gus}. A pattern another mod already added with the same file name is
> reused rather than doubled.

## com.canoestudio.retrofuturetrickytrials.decor.client

### `PaintingNameplate`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/client/PaintingNameplate.java`

> 26.3's named paintings on screen ({@link PaintingNames}): the painting under the crosshair shows its custom name,
> as 26.3's {@code EntityRenderer.shouldShowName} decides for an entity that is not a mob (a custom name and the
> crosshair's entity), within its 64 blocks ({@code extractNameTags}).
>
> <p>The nameplate is 1.12.2's own ({@code Render.renderLivingLabel}: {@code EntityRenderer.drawNameplate} at the
> entity's height plus half a block, at the entity's light), drawn after the world because 1.12.2's
> {@code RenderPainting} is vanilla's and not ours to change. A painting whose name is always shown
> ({@code CustomNameVisible}) already has 1.12.2's nameplate, so it is not drawn twice.

### `PaintingTooltip`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/client/PaintingTooltip.java`

> 1.19.4's painting tooltip ({@code HangingEntityItem.appendHoverText}): a painting with a variant shows its title in
> yellow, its author in gray and its size; a random one shows "Random variant" in gray, in creative only.

### `RenderModernPainting`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/client/RenderModernPainting.java`

> Draws a painting of ours as 1.12.2's {@code RenderPainting} draws one, block by block with each block's light,
> but from 1.21's textures: the picture from {@code textures/painting/<name>.png}, the back and the edges from
> {@code textures/painting/back.png}.

无类级注释：`DecorClient`

## com.canoestudio.retrofuturetrickytrials.effects

### `EffectEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/EffectEvents.java`

> What the four effects do, as 1.21.11's {@code WeavingMobEffect}, {@code OozingMobEffect},
> {@code WindChargedMobEffect}, {@code InfestedMobEffect} and {@code WebBlock}.
>
> <h2>On death</h2>
> 1.21 runs an effect's {@code onMobRemoved} when the dead entity is removed, 20 ticks into its death (players
> too). Here that is the tick its {@code deathTime} goes from 19 to 20:
> <ul>
>   <li><b>Weaving</b>: 2-3 cobwebs among 15 random spots of the 3x3x3 cube around the entity's block, each
>       replaceable with a solid top below, a puff and the cobweb sound on each; for players always, for
>       mobs only with {@code mobGriefing}.</li>
>   <li><b>Oozing</b>: two size-2 slimes half a block up, fewer as nearby slimes (within 2 blocks) near
>       {@code maxEntityCramming}.</li>
>   <li><b>Wind Charged</b>: a wind charge's burst from the middle of the body, radius 3-5, knockback 1.22.</li>
> </ul>
>
> <h2>When hurt</h2>
> <b>Infested</b>: a 10% chance, on any hit that does damage, of 1-2 silverfish thrown out the way the entity
> looks, up to 90 degrees to either side.
>
> <h2>In cobwebs</h2>
> <b>Weaving</b> lets its wearer through a cobweb at half speed and a quarter fall speed, where 1.12.2's web
> allows a quarter and a twentieth: after a web-slowed move, the same move is made again with the difference
> (horizontal once more, vertical four times more). Mobs on the server, the player on their own client.
>
> <h2>Immunity</h2>
> Silverfish cannot be Infested and slimes (not magma cubes) cannot be Oozing, as 1.21's entity tags.
>
> <h2>Particles</h2>
> 1.21 gives each of these effects its own particle in place of the colored swirl. The server leaves them out
> of the entity's swirl color and tells watching clients which of them to draw ({@link EffectParticlesMessage}).

### `EffectParticlesMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/EffectParticlesMessage.java`

> Server to client, packet id 40: which of the four effects' particles an entity shows (1.21's
> {@code DATA_EFFECT_PARTICLES} and {@code DATA_EFFECT_AMBIENCE_ID}, for our effects). The state is
> {@link EffectEvents#particleState}'s; 0 stops them.
>
> <p>The handler names no client type: it hands plain numbers to {@code effects.client.EffectsClient}.

### `EffectPotion`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/EffectPotion.java`

> One of 1.21's four effects: harmful, a color, and its own 18x18 icon
> ({@code textures/mob_effect/<name>.png}, as 1.21 draws it) instead of a cell of 1.12.2's inventory sheet.
>
> <p>Its status icon index stays -1, so vanilla draws no cell for it. The two drawing methods are client-only and stripped from a server by Forge's side transformer, so the
> {@code Gui} in their descriptors never loads there; their bodies hand plain numbers to the client class.

### `EffectsContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/EffectsContent.java`

> Stream 8: the four effects of 1.21 and their potions.
>
> <ul>
>   <li><b>Effects</b> {@code wind_charged}, {@code weaving}, {@code oozing}, {@code infested}: harmful,
>       1.21's colors. What they do is in {@link EffectEvents}.</li>
>   <li><b>Potions</b> of the same names, 3:00 (3600 ticks) each. 1.12.2 makes their splash and lingering
>       forms and tipped arrows from every potion type by itself, with vanilla's own scaling (lingering
>       clouds give a quarter, 0:45; arrows an eighth, 0:22).</li>
>   <li><b>Brewing</b>, 1.21's {@code addStartMix}: an awkward potion with a breeze rod, a slime block, stone
>       or a cobweb gives each potion; a water bottle with any of them gives a mundane potion. The breeze rod
>       is the breeze stream's, by name: with that stream off, no Wind Charging potion is brewed.</li>
> </ul>

## com.canoestudio.retrofuturetrickytrials.effects.client

### `EffectsClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/client/EffectsClient.java`

> Client side of the effects stream: the icons, and each effect's own particle on the entities that have it.
>
> <p>1.21's {@code LivingEntity.tickEffects}: each tick, one chance in 4 (15 when invisible, five times less
> when every effect is ambient) of one particle at a random point of the body, picked from the particles of
> all its visible effects. Draws that land on another effect are left to 1.12.2's own swirl.
> <ul>
>   <li>Wind Charged: 1.21's {@code small_gust}, the small gust frames at 0.15 size.</li>
>   <li>Weaving: 1.21's {@code item_cobweb}, a cobweb item crumb.</li>
>   <li>Oozing: 1.21's {@code item_slime}, which is 1.12.2's own {@code slime} particle.</li>
>   <li>Infested: 1.21's {@code infested}, a rising spell particle with its own texture.</li>
> </ul>

### `ParticleInfested`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/client/ParticleInfested.java`

> 1.21's {@code infested} particle ({@code SpellParticle.Provider} with its own texture): spawned with 1.21's
> effect-particle speed of (1, 1, 1), it drifts sideways and rises (gravity -0.1, friction 0.96), three
> quarters of a particle's usual size, for 8-40 ticks, through blocks.

### `ParticleSmallGust`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/client/ParticleSmallGust.java`

> 1.21's {@code small_gust} ({@code GustParticle.SmallProvider}): still, full-bright, 12-15 ticks through
> its seven frames, 0.15 blocks across.

无类级注释：`ParticleItemCrumb`

## com.canoestudio.retrofuturetrickytrials.flora

### `BlockBushPlant`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockBushPlant.java`

> 1.21.5's bush ({@code BushBlock}) and firefly bush ({@code FireflyBushBlock}): bone meal grows one more beside it,
> on the first free side (in a shuffled order) where one could stand.
>
> <ul>
>   <li>Bush: replaceable, a 16-wide, 13-high outline, tinted by the grass color, dropped only to shears or Silk
>       Touch.</li>
>   <li>Firefly bush: light level 2, a full-block outline, always drops itself; at night it buzzes when the sky is
>       open above it, and fireflies drift around it wherever the light is 13 or lower.</li>
> </ul>

### `BlockCactusFlower`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockCactusFlower.java`

> 1.21.5's cactus flower ({@code CactusFlowerBlock}): grows on top of cacti, and stands on a cactus, farmland, or
> the center of any top face (a full block, a fence or wall post). 14 wide and 12 high, always drops itself, makes
> pink dye.

### `BlockDryGrass`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockDryGrass.java`

> 1.21.5's short and tall dry grass ({@code ShortDryGrassBlock}, {@code TallDryGrassBlock}, both
> {@code DryVegetationBlock}s): they stand on {@code #dry_vegetation_may_place_on} (sand, terracotta, dirt, farmland),
> are offset in x, y and z like grass, replaceable, and drop only to shears or Silk Touch.
>
> <ul>
>   <li>Short: 12 wide, 10 high; bone meal turns it into tall dry grass.</li>
>   <li>Tall: 14 wide, a full block high; bone meal grows a short one beside it.</li>
>   <li>Both: now and then, on sand or terracotta two blocks deep, the wind in the dry grass is heard
>       ({@code AmbientDesertBlockSoundsPlayer.playAmbientDryGrassSounds}).</li>
> </ul>

### `BlockSegmented`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockSegmented.java`

> 1.21.5's {@code SegmentableBlock}s on the ground: wildflowers ({@code FlowerBedBlock}, like pink petals) and leaf
> litter ({@code LeafLitterBlock}). One to four pieces, laid down facing away from the player who placed the first;
> more placed on the block add one each ({@link ItemSegmented}). They drop as many as they hold.
>
> <ul>
>   <li>Wildflowers: {@code flower_amount}, 3 high, on {@code #dirt} or farmland; bone meal adds one, and on a full
>       block drops one; the stems take the grass color.</li>
>   <li>Leaf litter: {@code segment_amount}, 1 high, on any sturdy top face; replaceable; no bone meal; tinted by
>       the dry foliage color.</li>
> </ul>
>
> <p>The outline covers the quarters the pieces fill, in the models' order: the facing's quarter (north-west for
> north), then each next one counterclockwise ({@code SegmentableBlock.getShapeCalculator}).

### `BlockVegetation`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockVegetation.java`

> 1.21.5's {@code VegetationBlock}: a plant that stays on the ground it may be placed on and breaks when that goes.
>
> <p>The ground is 1.21.5's {@code mayPlaceOn}: {@code #dirt} or farmland unless a subclass says otherwise. 1.12.2's
> {@code BlockBush} asks the soil through Forge's {@code canSustainPlant}, which comes back to
> {@link #canSustainBush}, so another mod's soil that answers for plains plants holds these too.

### `FallenTrees`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FallenTrees.java`

> 1.21.5's fallen trees ({@code FallenTreeFeature}) and the leaf litter that trees drop
> ({@code PlaceOnGroundDecorator}), with the tree selectors that hold them.
>
> <p>1.21.5 put the fallen trees inside the biomes' tree selectors, at chances of 1 in 80 to 1 in 400 per tree, and
> gave the forest's and dark forest's trees leaf litter around their foot. The trees themselves are the terrain's
> (1.12.2's own, or another generator's), so:
>
> <ul>
>   <li>{@link #place(World, Random, BlockPos, Fallen)} and {@link #leafLitter(World, Random, Collection)} are the two
>       pieces a terrain with its own copy of 1.21.5's selectors calls;</li>
>   <li>{@link #fallenTreeAttempts} runs one selector's draws as extra tree attempts, placing only the fallen trees
>       (1.12.2's decoration: the trees it already placed stay as they are);</li>
>   <li>{@link #litterUnderTrees} finds the trees standing in a decorated square and gives each its leaf litter.</li>
> </ul>

### `FallingLeaves`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FallingLeaves.java`

> Which leaves get 1.21.5's tinted falling leaf ({@code TintedParticleLeavesBlock}, drawn by
> {@code FloraClient.fallingLeaf} through P3), and in which color. Nothing here touches a client type, so the
> server self-test can ask it.
>
> <p>In 26.3 oak, birch, jungle, acacia, dark oak and mangrove leaves are {@code TintedParticleLeavesBlock(0.01F)}, and
> azalea and flowering azalea {@code UntintedParticleLeavesBlock(0.01F)} with the same {@code tinted_leaves} particle
> in a fixed {@code -9399763} ({@code #70922D}). Spruce has none (26.3 took its particles away); pale oak, cherry and
> poplar have their own particle types, which their own mods draw. Every other {@link BlockLeaves}, other mods' and
> Dynamic Trees' included, is taken as tinted leaves. A Dynamic Trees leaves block is judged by its primitive leaves:
> Dynamic Trees - Backport hands its leaves' display tick to the primitive's, so a dynamic pale oak or cherry already
> drops its primitive's own leaves.

### `FloraBiomes`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraBiomes.java`

> Which of this stream's placed features each biome has, in 1.21.5's order within the vegetal step (read from the
> 1.21.11 jar's {@code worldgen/biome} files; 1.21.5's are the same), and 1.12.2's biomes by their modern names.
>
> <p>A name in brackets is a tree feature whose random selector holds fallen trees or leaf-litter trees
> ({@link FallenTrees#SELECTORS}): the trees themselves are the terrain's, only what 1.21.5 added to them is ours.

### `FloraContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraContent.java`

> Stream 15: 1.21.5's spring plants.
>
> <ul>
>   <li>Bush and firefly bush ({@link BlockBushPlant}), short and tall dry grass ({@link BlockDryGrass}), the cactus
>       flower ({@link BlockCactusFlower}), wildflowers and leaf litter ({@link BlockSegmented}, added to in place by
>       {@link ItemSegmented}).</li>
>   <li>Where they grow: {@link FloraFeatures} (every placed feature, for any terrain to call) and {@link FloraGen}
>       (1.12.2's decoration: new chunks only), fallen trees ({@link FallenTrees}).</li>
>   <li>1.21.5's changes to vanilla blocks, by bytecode patches ({@code asm}, {@link FloraHooks}): cacti grow
>       flowers; dead bushes stand on farmland and every {@code #dry_vegetation_may_place_on} block; sand and dead
>       bushes make their desert sounds.</li>
> </ul>
>
> <p>Map colors are 1.21.5's by 1.12.2's names: {@code PLANT} is {@code FOLIAGE}, {@code COLOR_YELLOW},
> {@code COLOR_PINK} and {@code COLOR_BROWN} are {@code YELLOW}, {@code PINK} and {@code BROWN}.

### `FloraFeatures`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraFeatures.java`

> Every placed feature of this stream, as 1.21.11 places it (1.21.5's numbers are the same, except that 1.21.11's
> leaf litter patch also wants grass below), with no dependence on how the world's terrain or biomes were made or on
> its height. 1.12.2's decoration ({@link FloraGen}) and any other terrain (Caves &amp; Cliffs' 1.18 generator) call
> the same code:
>
> <ul>
>   <li>{@link #vegetation(World, Random, BlockPos, String)}: every patch the biome has, in vanilla's order.</li>
>   <li>{@link #place}: one placed feature by its vanilla name.</li>
>   <li>{@link FallenTrees}: fallen trees and the leaf litter under trees, for a terrain's own tree selectors.</li>
> </ul>
>
> <p>Random draws follow vanilla's placement chain step for step (count, rarity, {@code in_square}, heightmap, biome
> filter, then the feature's own draws), so the same random gives the same plants.

### `FloraGen`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraGen.java`

> 1.12.2's decoration: after each new overworld chunk's biome decorator ({@code DecorateBiomeEvent.Post}), the
> chunk's biome gets 1.21.5's spring plants, in vanilla's order, with the chunk's own population random. Positions
> are drawn in the 16x16 square at the chunk corner + 8, as 1.12.2 decorates, so nothing reaches an ungenerated chunk.
>
> <ul>
>   <li>The patches: {@link FloraFeatures#vegetation}.</li>
>   <li>A tree selector of the biome: the forest's and dark forest's trees get their leaf litter
>       ({@link FallenTrees#litterUnderTrees}), then the selector's draws place its fallen trees
>       ({@link FallenTrees#fallenTreeAttempts}). 1.12.2's own trees stay as they are.</li>
>   <li>1.12.2 grows its own cacti in deserts and badlands; 1.21.5's cactus columns carry a flower one time in four,
>       so each cactus standing in the square with air above gets one with that chance ({@link #flowerCacti}).</li>
> </ul>
>
> <p>Old chunks are never touched. A generator that does not run 1.12.2's biome decorator (Caves &amp; Cliffs' 1.18
> terrain) never fires this event; it calls {@link FloraFeatures} and {@link FallenTrees} itself.

### `FloraHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraHooks.java`

> What the bytecode patches of this stream call ({@code asm}, {@code docs/PATCHES.md} P1-P3). Each one keeps
> 1.12.2's own behavior while the stream is off or not yet registered.

### `ItemSegmented`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/ItemSegmented.java`

> The wildflowers and leaf litter items. Used on a block of the same kind that is not yet full, while not sneaking
> (the clicked block, or the block the click would place into), they add one piece instead of placing a new block
> ({@code SegmentableBlock.canBeReplaced}). A full block, or a sneaking click, places on the next block out, as
> vanilla's same-item rule keeps even replaceable leaf litter from being replaced by its own item.

## com.canoestudio.retrofuturetrickytrials.flora.client

### `FloraClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/client/FloraClient.java`

> Client parts of the spring plants: the bush's and wildflower stems' grass tint, leaf litter's dry foliage tint
> (1.21.5's third color map), the firefly particle and the bushes' and dry grass's ambient sounds.

## com.canoestudio.retrofuturetrickytrials.ghast

### `BlockDriedGhast`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/BlockDriedGhast.java`

> The dried ghast (1.21.6's {@code DriedGhastBlock}): 10 x 10 x 10 pixels, breaks at once, faces away from the
> player who placed it. Random ticks schedule a tick 5000 ticks ahead while it is in water or not yet dry; that
> tick hydrates it one stage in water (0 to 3, with the "feels better" sound) and hatches a ghastling facing its
> way from stage 3, or dries it back one stage out of water. Rehydrating from dry takes four of those ticks, about
> 20 minutes at the default random tick speed.
>
> <p>The water is Fluidlogged API's (Backport Core's {@link Waterloggable}), so this block has no
> {@code waterlogged} property; its four facings and four stages fill the metadata.

### `DriedGhastSources`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/DriedGhastSources.java`

> Where a dried ghast is found (1.21.6). Both need Nether Update Backport, which owns the piglins and the soul sand
> valley's nether fossils, and neither needs its classes:
> <ul>
> <li><b>Bartering</b>: one dried ghast at weight 10 in {@code retrofuturenetherupdate:gameplay/piglin_bartering}, as in
> 1.21.6's {@code gameplay/piglin_bartering} (10 in 469 there).</li>
> <li><b>Nether fossils</b>: 1.21.6's {@code NetherFossilPiece.placeDriedGhast}. Half of all fossils get one, on the
> fossil's lowest layer at a random column of its box, facing a random way, where that spot is air once the fossil is
> built. The fossils are Nether Update's structure through Core's {@link ScatteredStructure}; this generator runs
> after Core's, so the bones are in place, and asks for the same chunk area Core builds.</li>
> </ul>

### `EntityHappyGhast`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/EntityHappyGhast.java`

> The happy ghast and its baby, the ghastling (1.21.6; 1.21.11's {@code HappyGhast}), one entity as in vanilla:
> 20 health, flying speed 0.05, 4 x 4 (the ghastling 0.2375 of that), no fall damage, no breeding.
>
> <ul>
> <li><b>Ghastling</b>: grows up in 20 minutes like any baby animal, faster with snowballs (each takes off 10% of
> what is left); breathes underwater; flies with a flying move control and path navigation
> ({@link GhastAi.Baby}).</li>
> <li><b>Adult</b>: floats around like a ghast (random spots within 16 blocks, kept near home: 64 blocks, or 32 when
> harnessed), never near blocks ({@link GhastAi.MoveHelper}); tempted by snowballs and, without a harness, by
> harnesses; heals 1 every 30 seconds, every second in rain or snow or in the clouds.</li>
> <li><b>Harness</b>: put on by hand or dispenser, taken off with shears while no one rides; with one, up to four
> players ride ({@link #updatePassenger}), the first steering: forward and back by the look (back at half speed),
> strafing, jump to climb. A player standing on top stops it (the "still timeout", 10 ticks after they leave),
> and then it is solid to stand on.</li>
> </ul>

### `GhastAi`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/GhastAi.java`

> The happy ghast's movement and behavior, 1.21.11's {@code Ghast.GhastMoveControl}, {@code RandomFloatAroundGoal},
> {@code HappyGhast.HappyGhastLookControl}, {@code HappyGhastFloatGoal}, {@code TemptGoal.ForNonPathfinders},
> {@code FlyingMoveControl} and the ghastling's brain ({@code HappyGhastAi}), on 1.12.2's goals and helpers.

### `GhastContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/GhastContent.java`

> Stream 17: the happy ghast (1.21.6). The dried ghast block, the happy ghast and its ghastling ({@code happy_ghast},
> entity id 45; 46-49 unused), the sixteen harnesses with their crafting and dyeing, the sounds, and the advancement
> <i>Stay Hydrated!</i>. No packets (85-89 unused): a rider's client steers, as 1.12.2's horses and boats do.

### `ItemHarness`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/ItemHarness.java`

> A harness (1.21.6), one item per dye color, stacking to 1: put on an adult happy ghast that has none by using it on
> the ghast or dispensing it at one (1.21's equippable {@code equip_on_interact}, {@code can_be_sheared}).

## com.canoestudio.retrofuturetrickytrials.ghast.client

### `GhastClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/client/GhastClient.java`

> The happy ghast's client side, from the mod's pre-init on a client only: its renderer, the riding sound
> (1.21.6's {@code RidingEntitySoundInstance}: looping, everywhere at once, 5 times the ghast's speed up to full,
> silent under water) and the rider's camera, 8 blocks back in third person instead of 4 (1.21.6's camera distance
> attribute).

### `ModelHappyGhast`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/client/ModelHappyGhast.java`

> 1.21.11's {@code HappyGhastModel} (64 x 64): a 16-pixel body and nine tentacles swaying as the ghast's do
> ({@code GhastModel.animateTentacles}). Drawn 4 times larger by the renderer (1.21 bakes that scale into the mesh,
> about the feet), the ghastling 0.2375 of that; the body shrinks to 0.9375 inside a harness.

### `ModelHappyGhastHarness`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/client/ModelHappyGhastHarness.java`

> 1.21.11's {@code HappyGhastHarnessModel} (64 x 64): the harness around the body and the goggles, raised and tipped
> up 45 degrees until someone rides, then lowered over the eyes.

### `RenderHappyGhast`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/client/RenderHappyGhast.java`

> 1.21.11's {@code HappyGhastRenderer}: the model 4 times larger (the ghastling 0.95), shadow 2 (scaled with the
> ghastling), the harness layer, and culled by a box reaching half its height below its feet (the tentacles).

## com.canoestudio.retrofuturetrickytrials.locator

### `BarMath`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/BarMath.java`

> The locator bar's drawing numbers as plain functions ({@code LocatorBarRenderer}, {@code TrackedWaypoint},
> {@code WaypointStyle}, {@code GameRenderer.projectHorizonToScreen}), so the headless self-test checks the same code
> the client draws with. Angles in degrees unless named otherwise.

### `LocatorBar`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/LocatorBar.java`

> Stream 18, the locator bar (1.21.6): the server side. Players get the waypoint transmit and receive range
> attributes, the {@code locatorBar} game rule is added to every world (on, as vanilla), and each world's
> {@link WaypointManager} sends other players' waypoints to each player once a tick.

### `WaypointManager`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/WaypointManager.java`

> One world's {@code ServerWaypointManager}: the connections between players who transmit a waypoint and players
> who receive them, each sending its own packets.
>
> <p>Vanilla updates a player's connections whenever an entity moves ({@code Entity.setPos}) and each tick through
> {@code ServerChunkCache.move}; here {@link #tick} does the same once a tick over the world's players. A connection
> sends only when its waypoint changed: a block position moved by one block, a chunk changed, or the angle turned by
> more than half a degree (vanilla's rates).

### `WaypointMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/WaypointMessage.java`

> Server to client, packet id 90 (the locator bar's block): 1.21.6's {@code ClientboundTrackedWaypointPacket}, one
> waypoint's track, untrack or update. The waypoint is a player's UUID, its color (or none) and one of
> {@code TrackedWaypoint}'s kinds: a block position, a chunk, or an angle for players more than 332 blocks away.
>
> <p>The handler names no client type: it hands plain values to {@code locator.client.ClientWaypoints}.

### `Waypoints`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/Waypoints.java`

> 1.21.6's waypoint rules as plain functions ({@code WaypointTransmitter}, {@code Waypoint}, {@code LivingEntity}'s
> waypoint methods and {@code ServerPlayer}'s crouch modifier), shared by the server code and the self-test.

## com.canoestudio.retrofuturetrickytrials.locator.client

### `LocatorBarHud`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/client/LocatorBarHud.java`

> 1.21.6's locator bar ({@code LocatorBarRenderer} and {@code Gui.nextContextualInfoState}), drawn in place of the
> experience bar (or the horse's jump bar) while the server has sent other players' waypoints:
>
> <ul>
>   <li>the bar's background, with the experience level above it as on the experience bar;</li>
>   <li>a dot per player within 60 degrees of the view, in the team's color or one from the player's UUID, farthest
>       first; the dot fades with distance (four sprites, 128 to 332 blocks);</li>
>   <li>a blinking arrow above or below a dot whose player is off the top or bottom of the screen.</li>
> </ul>
> The experience bar comes back for five seconds after experience changes, and the jump bar while charging a jump.

### `PlayerHeads`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/client/PlayerHeads.java`

> Not vanilla, off by default ({@code locatorBar.playerHeads}): a player's waypoint drawn as their skin's face and hat,
> as the tab list draws it, with a one-pixel border in the dot's color. Centered where the dot is, and smaller with
> distance as the dot's four sprites are.

无类级注释：`ClientWaypoints`、`LocatorClient`

## com.canoestudio.retrofuturetrickytrials.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturetrickytrials/lookfeel/LookAndFeel.java`

> Stream Lf: the look and feel of 1.21 to 1.21.11 that stays with this mod. It declares the versions it brings (1.21,
> 1.21.2, 1.21.6, 1.21.9, 1.21.11); Backport Core owns the rest of their look and feel since Core 1.4.7 (the options,
> air bubbles, chat drafts, rarities, fog, loading screen, F3 line, sprites, splashes, startup logo and wording), so
> they apply whichever backport is the newest installed one.
>
> <ul>
>   <li>1.21: the menu music no longer has 1.18's, 1.19's or 1.20's tracks (vanilla had dropped them by 1.21; Core
>       applies a version's removals only while that version is installed, so this version drops them too);</li>
>   <li>1.21.2: the spawner's own sounds ({@link SpawnerSounds});</li>
>   <li>1.21.6: its five menu tracks (the menu pool from 1.21.6 on, which also drops 1.21's nine);</li>
>   <li>1.21.11: the Mounts of Mayhem panorama and its overlay.</li>
> </ul>

### `SpawnerSounds`

`src/main/java/com/canoestudio/retrofuturetrickytrials/lookfeel/SpawnerSounds.java`

> 1.21.2: the monster spawner breaks, steps, is placed, hit and fallen on with its own sounds
> ({@code block.spawner.*}, 1.21.11's {@code SoundType.SPAWNER}: volume 1, pitch 1) instead of stone's.
>
> <p>1.12.2's {@code Block.setSoundType} is protected, so the field is set by its SRG name, on both sides
> (the server picks the sound it sends for breaking and placing).

## com.canoestudio.retrofuturetrickytrials.mace

### `BlockHeavyCore`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/BlockHeavyCore.java`

> The heavy core (1.21): an 8-pixel cube of metal, hardness 10 and blast resistance 1200, mined by hand in
> 15 seconds (no tool needed or helps), dropping itself unless blown up.

### `EnchantmentMace`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/EnchantmentMace.java`

> Density, Breach and Wind Burst: mace-only enchantments with 1.21.11's levels, weights (as rarities),
> enchanting costs and exclusive set. Their effects are in {@link MaceEvents} and {@link ItemMace}.

### `ItemMace`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/ItemMace.java`

> The mace (1.21): 6 attack damage, 0.6 attack speed, 500 durability, repaired with breeze rods.
>
> <h2>Smash attack</h2>
> A hit after falling more than 1.5 blocks (not while gliding) adds 4 damage per block for the first 3
> blocks, 2 per block for the next 5 and 1 per block after that, plus Density's 0.5 per block per level
> ({@link MaceEvents#onHurt}). After the hit ({@link #hitEntity}) the wielder stops falling: no fall damage
> for that fall, and the smash knocks back every other living thing within 3.5 blocks of the target
> (harder after 5 blocks). Wind Burst then launches the wielder up.

### `LittleMaidMace`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/LittleMaidMace.java`

> LittleMaidMob (LittleMaidReengaged, modid {@code lmreengaged}): maids fight with the mace.
>
> <ul>
>   <li><b>Fencer weapon</b> ({@link #install}): the mace goes into the maids' default fencer triggers, as a sword
>       does. FirisPatch 9.x keeps them in {@code ModeTrigger}'s {@code "Fencer:Sword"} map, 8.0.1 in
>       {@code TriggerSelect}'s {@code "Sword"} list; a pack's own trigger config still wins.</li>
>   <li><b>Smash</b> ({@link #beforeMace}, {@link #afterMace}): a maid's hit lands through her avatar with a mob
>       damage source naming the maid, so {@link MaceEvents#onHurt} already smashes when she really falls. Maids
>       do not jump, so a hit also smashes at {@code smashChance} percent, as if from {@code smashHeight} blocks.
>       The sound, the dust, the knockback around the target and Wind Burst follow, as {@link ItemMace#hitEntity}
>       does for a player, except that they never reach her master, other maids or anything she counts a friend.</li>
> </ul>
>
> <p>Reflection and vanilla types only, registered only when LittleMaidReengaged is loaded; nothing here is client
> code.

### `MaceContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/MaceContent.java`

> Stream 5: the mace, the heavy core, and Density, Breach and Wind Burst.
>
> <ul>
>   <li>{@link ItemMace} ({@code mace}), crafted from a heavy core over a breeze rod (the breeze stream's,
>       by name; without it the mace has no recipe).</li>
>   <li>{@link BlockHeavyCore} ({@code heavy_core}), which ominous vaults give out (stream 7).</li>
>   <li>Density I-V (uncommon, at the table), Breach I-IV (rare, at the table), Wind Burst I-III (rare,
>       treasure: vaults only), for maces only.</li>
>   <li>Advancement <i>Over-Overkill</i>.</li>
> </ul>

### `MaceEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/MaceEvents.java`

> The mace's damage rules and its anvil.
>
> <ul>
>   <li><b>Smash and Density</b> ({@link #onHurt}): a melee hit with a mace by an attacker who has fallen
>       more than 1.5 blocks gains {@link ItemMace#smashBonus} plus 0.5 per block per Density level, added
>       after vanilla's critical hit, as 1.21 adds it.</li>
>   <li><b>Breach</b>: armor protects 15% less per level. The hit is raised so that vanilla's own armor
>       step leaves what 1.21's weaker armor would; everything after it (Resistance, Protection,
>       absorption) works on that as usual.</li>
>   <li><b>Over-Overkill</b> ({@link #onDamage}): a smash dealing 100 or more fires
>       {@code retrofuturetrickytrials:mace_smash}.</li>
>   <li><b>Death message</b> ({@link #onDamage}): a smash that kills is 1.21.2's {@code mace_smash} damage type,
>       "smashed by" ({@code MaceItem.getItemDamageSource}).</li>
>   <li><b>Anvil</b> ({@link #onAnvil}): 1.12.2's anvil asks each enchantment whether it fits, and Smite,
>       Bane of Arthropods and Fire Aspect say no to anything not a sword. For a mace with an enchanted book
>       or another mace, this works the result out by vanilla's rules instead.</li>
> </ul>

## com.canoestudio.retrofuturetrickytrials.mace.client

### `MaceClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/client/MaceClient.java`

> The mace in first person with Item My Hold - Reforged. Its pose for a weapon (and the original mod's: a mace is a
> weapon with an attack damage, held as the swords and tools are) is made for vanilla's handheld transform. The
> mace's own first-person display (scale 0.9, moved to the middle) was made for the plain hand, and under that pose
> the head filled the screen, off to the right. With the mod installed the mace takes an iron sword's first-person
> transform, so it is held as the swords, pickaxes and other tools are. Without it nothing changes.

## com.canoestudio.retrofuturetrickytrials.mounts

### `EntityParched`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/EntityParched.java`

> The parched (1.21.11's {@code Parched}): a desert skeleton. 16 health, a bow drawn as a skeleton's with 1.21.11's
> slower shots (50 ticks between them on Hard, 70 otherwise, as the bogged), arrows of Weakness (30 s). It does not burn
> in daylight (it is not in 1.21.11's {@code #burn_in_daylight}) and Weakness never takes hold of it.

### `HorseArmor`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/HorseArmor.java`

> Netherite horse armor (1.21.11) and the attributes horse armor gives beyond 1.12.2's armor points.
>
> <p>1.21.11's {@code ArmorMaterials.NETHERITE} for the body: 19 armor, 3 toughness, 0.1 knockback resistance (the
> tooltip's "+1"). 1.12.2's horse armor is a Forge {@link HorseArmorType} whose protection the horse applies itself; the
> toughness and knockback resistance are added here, to horses and (stream 24) zombie horses wearing it. Made from
> diamond horse armor and a netherite ingot through Backport Core's {@code SmithingUpgrades}, so only when a netherite
> mod is installed.

### `MountsContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/MountsContent.java`

> Stream 24, mounts (1.21.11, "Mounts of Mayhem"): the parched ({@code parched}, entity id 65), netherite horse armor,
> 1.21.11's zombie horse ({@link ZombieHorses}, patch P24a), floating while ridden and mounted reach ({@link Riding}),
> and, with Trails &amp; Tales' camels, the camel husk (id 66).
>
> <p>Stream 22's spears are looked up by name ({@code retrofuturetrickytrials:iron_spear}); without them the riders keep
> the weapon their own spawn gave them.

### `MountsHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/MountsHooks.java`

> The calls patch P24a adds to {@code EntityZombieHorse} (docs/PATCHES.md): 1.21.11's zombie horse wears horse armor,
> despawns while untamed, and is tamed, fed and equipped as {@code ZombieHorse.mobInteract} does. While
> {@code mounts.zombieHorses} (or the stream) is off every hook answers 1.12.2's way.

### `Riding`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/Riding.java`

> Two riding changes the mounted mobs need.
>
> <ul>
> <li>{@code mounts.floatWhileRidden} (1.21.11): a ridden horse, zombie horse, donkey, mule, camel or camel husk (1.21.11's
> {@code #can_float_while_ridden}) whose water is more than 0.4 deep at its feet rises by 0.04 a tick after moving in
> water ({@code LivingEntity.floatInWaterWhileRidden}). It is added at the start of the next tick, before 1.12.2's water
> push and move, which is the same order. A player's mount moves on the player's client, where this runs too.</li>
> <li>{@code mounts.mountedReach} (1.20.5 and later): a mounted zombie reaches as far as its mount is wide. 1.21.11's
> {@code Mob.getAttackBoundingBox} is the rider's box widened to the vehicle's and lowered to its feet, grown by 0.828
> sideways, and a melee hit lands when it touches the target's box. 1.12.2 measures from the rider's own feet, a block
> above the ground, so a zombie on a horse could hardly ever hit. Zombies' (and husks' and zombie villagers') attack
> goal is swapped for one that measures so while riding, and as 1.12.2 does otherwise.</li>
> </ul>

### `ZombieHorses`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/ZombieHorses.java`

> 1.21.11's zombie horse, on 1.12.2's own entity ({@code mounts.zombieHorses}), and its natural spawning
> ({@code mounts.zombieHorseSpawn}).
>
> <ul>
> <li>25 health; speed {@code (9 + 3 x random) / 42.16} and jump strength {@code 0.5 + 3 x random / 15}, rolled once
> (a zombie horse from before keeps neither: 1.12.2 gave every one the same 0.2 speed).</li>
> <li>Red mushrooms tempt it (1.25 x speed) and heal it (3 health, 3 temper); tamed by riding, as a horse.</li>
> <li>Takes a saddle and horse armor (patch P24a opens the armor slot); the armor is shown, counts, and keeps the sun
> off. It burns in daylight as a zombie does, without armor.</li>
> <li>Untamed, it despawns as a monster does (P24a); a player's use makes it persistent.</li>
> <li>A mob rider controls it: it never bucks one off (1.21.11's {@code RunAroundLikeCrazyGoal} skips a mob-controlled
> horse).</li>
> <li>Drops 2-3 rotten flesh, Looting +0-1; a zombie riding one drops 0-1 red mushroom, Looting +0-1.</li>
> <li>Spawning: weight 5, alone, in plains and savannas (1.21.11's six; 1.12.2's plains, sunflower plains, ice plains,
> savanna, savanna plateau and both shattered savannas), in the monster pass and under monster rules (dark, not
> Peaceful). Never a baby (1.12.2's one-in-five baby roll is undone by P24a). A natural spawn always carries a zombie,
> holding an iron spear when stream 22's spear exists; the zombie rolls its own 5% baby and its own armor, as
> 1.21.11's does. Spawn eggs, dispensers, spawners, trial spawners and {@code /summon} give no rider.</li>
> </ul>

## com.canoestudio.retrofuturetrickytrials.mounts.client

### `ModelParched`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/client/ModelParched.java`

> 1.21.11's {@code SkeletonModel.createSingleModelDualBodyLayer} (the parched's 64 x 64 model): a skeleton whose head,
> body, arms and legs each carry a second, wider box in the lower half of the texture (the parched's wraps).

无类级注释：`MountsClient`

## com.canoestudio.retrofuturetrickytrials.nautilus

### `ContainerNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/ContainerNautilus.java`

> 1.21.11's {@code NautilusInventoryMenu}: the saddle slot at (8, 18), the armor slot at (8, 36), both only for a tamed
> adult, then the player's inventory at (8, 84); shift-clicks as {@code AbstractMountInventoryMenu.quickMoveStack}.

### `EntityAbstractNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/EntityAbstractNautilus.java`

> 1.21.11's {@code AbstractNautilus}: a tamable swimmer that takes a saddle and nautilus armor, carries one rider
> underwater with Breath of the Nautilus, and dashes when the rider jumps. Its brain is 1.12.2 goals in the order of
> 1.21.11's activities ({@link NautilusAi}).
>
> <p>The saddle and armor live in a two-slot inventory (slot 0 saddle, slot 1 armor) that the inventory screen shows;
> both are mirrored into synced data for the renderer, and the armor's numbers become attribute modifiers.

### `EntityNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/EntityNautilus.java`

> 1.21.11's {@code Nautilus}: 15 health, neutral, tamed with pufferfish, bred with fish, dries out on land (300 air,
> 2 damage each second once it runs out). A water creature of the oceans.

### `EntityZombieNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/EntityZombieNautilus.java`

> 1.21.11's {@code ZombieNautilus}: an undead nautilus that never breeds or grows up, a little faster (speed 1.1), burns
> in daylight unless it wears armor, and carries a drowned. Its warm variant, grown over with coral, is the one of warm
> oceans (Update Aquatic's {@code warm_ocean}).

### `ItemNautilusArmor`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/ItemNautilusArmor.java`

> Nautilus armor (1.21.11's {@code Item.Properties.nautilusArmor}): one to a stack, no durability, put on a tamed
> adult nautilus or zombie nautilus by use, through its inventory, or by a dispenser.

### `NautilusAi`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusAi.java`

> 1.21.11's {@code NautilusAi} and {@code ZombieNautilusAi} as 1.12.2 goals, in the order of their activities: the
> charge (FIGHT) above everything, then panic (core), breeding, temptation, and swimming about (IDLE). The brain's
> memories that matter (who it is angry at and until when, the attack-target, charge and temptation cooldowns, panic)
> are fields of the nautilus, updated each AI tick by {@link #updateMemories}.

### `NautilusArmorTier`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusArmorTier.java`

> The five nautilus armors: 1.21.11's {@code ArmorMaterials} body defense, toughness and knockback resistance, and the
> worn texture's name ({@code textures/entity/equipment/nautilus_body/<asset>.png}).

### `NautilusContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusContent.java`

> Stream 23: the nautilus (1.21.11). The nautilus (entity id 60) and zombie nautilus (61; 62-64 unused), the five
> nautilus armors, Breath of the Nautilus, the sounds, the loot, ocean spawning, Update Aquatic's drowned riding zombie
> nautiluses and its chests holding nautilus armor. Packet 115 opens a ridden nautilus's inventory (116-119 unused).
>
> <p>The nautilus shell, the fish buckets, the drowned, the trident, the pufferfish mob and the ocean structures are
> Update Aquatic's; each is looked up by name, so the stream works with or without it.

### `NautilusItems`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusItems.java`

> 1.21.11's item tags for the nautilus, on 1.12.2's items. The fish are 1.12.2's own ({@code fish} 0-3 and
> {@code cooked_fish} 0-1: cod, salmon, pufferfish, tropical fish); the fish buckets are Update Aquatic's, looked up by
> name, so without it there are none.

### `NautilusOpenMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusOpenMessage.java`

> Packet 115 (client to server): the inventory key while riding a nautilus opens its inventory, as 1.21.11's
> {@code HasCustomInventoryScreen} does (1.12.2 does it only for horses).

### `PotionBreath`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/PotionBreath.java`

> 1.21.11's Breath of the Nautilus: beneficial, color {@code #00FFEE}. Under water the air bar neither drops nor
> refills (1.21.11's {@code MobEffectUtil.hasWaterBreathing} and {@code shouldEffectsRefillAirsupply}); the air is
> held by {@link NautilusContent}'s tick handlers. Its icon is 1.21.11's 18x18 texture, drawn by the client.

## com.canoestudio.retrofuturetrickytrials.nautilus.client

### `GuiNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/client/GuiNautilus.java`

> 1.21.11's {@code NautilusInventoryScreen}: its background, the slot frames and empty-slot icons for the saddle and
> the armor (only for a tamed adult), and the nautilus following the mouse.

### `ModelNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/client/ModelNautilus.java`

> 1.21.11's {@code NautilusModel} and its four relatives, one class with a mesh per {@link Mesh}: the adult (128 x 128),
> the baby (64 x 64), the armor layer (the shell 0.01 larger), the saddle layer (the shell's top 0.2 larger, nothing
> else of the shell) and the zombie nautilus's coral-grown shell ({@code ZombieNautilusCoralModel}).
>
> <p>Animation: the head ({@code body}) turns with the look, up to 10 degrees each way, and {@code NautilusAnimation
> .SWIMMING} plays as a walk animation (time {@code (limbSwing + age / 5) x 100} ms, strength {@code min((swing amount +
> 0.2) x 3, 1)}). Its scale channels need 1.21's part scale, which 1.12.2's {@link ModelRenderer} lacks: {@link Part}
> adds it.

### `NautilusClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/client/NautilusClient.java`

> The nautilus stream's client side, from the mod's pre-init on a client only: the renderers, the inventory screen,
> the inventory key while riding (packet 115), the riding sound and Breath of the Nautilus's icon.

### `RenderNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/client/RenderNautilus.java`

> 1.21.11's {@code NautilusRenderer} and {@code ZombieNautilusRenderer}: the adult or baby model (the zombie's normal
> or coral one by variant), shadow 0.7, and the armor and saddle layers on an adult.

## com.canoestudio.retrofuturetrickytrials.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturetrickytrials/network/NetworkHandler.java`

> The mod's one network channel.
>
> <h2>Packet ids</h2>
> Each stream owns a block of five ids (see {@code docs/PLAN.md}) and registers its packets here, inside
> its own block, so two streams can never pick the same number and merges stay mechanical:
>
> <pre>
>   0-4   common        35-39 trials       65-69 creaking      95-99   copperGolem
>   5-9   tuff          40-44 effects      70-74 resin         100-104 copperGear
>   10-14 copper        45-49 decor        75-79 flora         105-109 shelves
>   15-19 breeze        50-54 chambers     80-84 animals       110-114 spears
>   20-24 bogged        55-59 bundles      85-89 happyGhast    115-119 nautilus
>   25-29 mace          60-64 paleGarden   90-94 locatorBar    120-124 mounts
>   30-34 crafter                                              125-129 tweaks
>   130-134 babies  135-139 sulfur  140-144 sulfurCube  145-149 sulfurCaves
>   150-154 poplar  155-159 softBlocks  160-164 camps
> </pre>
>
> <p>The channel name is short because Forge caps channel names at 20 characters, one fewer than the
> mod id.

## com.canoestudio.retrofuturetrickytrials.palegarden

### `BiomePaleGarden`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BiomePaleGarden.java`

> The pale garden, 1.21.4 ({@code worldgen/biome/pale_garden} of 1.21.11).
>
> <ul>
>   <li>Temperature 0.7, downfall 0.8, rain; grass {@code #778272}, foliage {@code #878D76}, water
>       {@code #76889D}, sky {@code #B9B9B9}; fog {@code #817770} (client, {@code client.PaleGardenClient}).
>       The roofed forest's height and variation (0.1, 0.2), so it joins a roofed forest without a seam.</li>
>   <li>Spawns: no animals; vanilla's usual monsters (spider, zombie, zombie villager, skeleton, creeper,
>       slime, enderman, witch at 1.21's weights, which are 1.12.2's); bats.</li>
>   <li>Decoration: ores, sand, clay and gravel disks as any 1.12.2 biome, then 1.21.11's vegetal step
>       ({@link PaleGardenFeatures#vegetation}), then springs. No mushrooms, flowers or 1.12.2 grass.</li>
> </ul>
> Not here: the glow lichen of its caves (Caves &amp; Cliffs' block), the firefly bushes 1.21.5 added by water
> (stream 15), the silence (1.21.4's {@code music_volume 0}).

### `BlockCreakingHeart`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockCreakingHeart.java`

> The creaking heart: 1.21.4's {@code CreakingHeartBlock}, without the creaking (stream 13).
>
> <ul>
>   <li>{@code axis} as a log; {@code creaking_heart_state} {@code uprooted}, {@code dormant} or
>       {@code awake}: uprooted unless a pale oak log (or wood, stripped or not) of the same axis is on both
>       ends; then awake at night (day time 12600-23400 in a world with a day) and dormant otherwise.
>       Placed, it takes the clicked face's axis.</li>
>   <li>Its tile ({@link TileCreakingHeart}) rechecks every 20-24 ticks while not uprooted, and a neighbor
>       change rechecks it next tick, as vanilla's scheduled tick.</li>
>   <li>Strength 10, the creaking heart's sounds; a heart in the trunk sometimes creaks at night (client,
>       one time in 16, when it has pale oak logs on all six sides).</li>
>   <li>Drops itself with Silk Touch, otherwise 1-3 resin clumps (more with Fortune, at most 9) when resin
>       (stream 14) exists. A heart a tree grew ({@code natural}, kept in the tile because 1.12.2's
>       metadata holds axis and state only) gives 20-24 experience to the player who breaks it, Silk Touch
>       or not.</li>
>   <li>Its comparator output comes from the tile: 0 without a creaking.</li>
> </ul>
>
> <p>Not vanilla, on request: with {@code paleGarden.creakingHeartGlow} on (the default) an awake heart gives off block
> light {@link #GLOW_LIGHT} and its core slowly brightens and dims (client/HeartGlowSprites). The state is in the block state, so the
> light changes only when the heart wakes or sleeps: {@code World.setBlockState} rechecks it then, on the server and,
> from the block change packet, on each client. It never pulses: relighting is too slow for that in 1.12.2.

### `BlockEyeblossom`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockEyeblossom.java`

> Open and closed eyeblossoms: 1.21.4's {@code EyeblossomBlock}, a flower that opens at night and closes by
> day.
>
> <ul>
>   <li><b>When</b>: open from day time 12600 to 23400, as 1.21.11's {@code timeline/day} sets
>       {@code eyeblossom_open}; in a world with no day cycle (the Nether, the End) they stay as they are.</li>
>   <li><b>Switching</b>: on a random tick (with the long sound), or on a scheduled tick (the short sound).
>       A switch schedules every eyeblossom of the old kind within 3 blocks across and 2 up or down to check
>       too, after 5 to 10 ticks per block of distance, so a field opens as a wave.</li>
>   <li>An open eyeblossom on pale moss sometimes makes a sound (client, one time in 700).</li>
>   <li>Bees of any mod (an entity named {@code bee}) touching one get 25 ticks of Poison, except on
>       Peaceful.</li>
> </ul>
> Map colors: open {@code COLOR_ORANGE} (1.12.2's adobe), closed the pale oak leaves' {@code METAL} (iron).
>
> <p>Not vanilla, on request: with {@code paleGarden.eyeblossomLight} on (the default) an open eyeblossom and its pot
> give off a dim block light, {@link #LIGHT}; closed ones give none. Open and closed are separate blocks, so the
> switch at dusk and dawn is a block change and {@code World.setBlockState} rechecks the light. The level comes from
> the block state ({@code getLightValue(IBlockState)}), so the lighting engine, Phosphor, OptiFine and Celeritas
> all see it.

### `BlockPaleHangingMoss`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPaleHangingMoss.java`

> Pale hanging moss: 1.21.4's {@code HangingMossBlock}. Hangs under any block with a full bottom face, or
> under more of itself; {@code tip} is true at the lowest block (worked out, not stored). No collision, moss
> carpet sounds, breaks instantly, drops itself only to shears or Silk Touch. Bone meal adds a block under
> the tip. Under pale oak logs or leaves it sometimes rustles (client, one time in 500).

### `BlockPaleMoss`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPaleMoss.java`

> The pale moss block: 1.21.4's {@code BonemealableFeaturePlacerBlock} with {@code pale_moss_patch_bonemeal}.
> Strength 0.1, moss sounds, broken by pistons. Bone meal on it, with air above, spreads a small patch of pale
> moss with carpets and grass ({@link PaleGardenFeatures#mossPatch}). It is in modern {@code #dirt}, so
> saplings, grass and flowers grow on it.

### `BlockPaleMossCarpet`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPaleMossCarpet.java`

> Pale moss carpet: 1.21.4's {@code MossyCarpetBlock}.
>
> <h2>States</h2>
> {@code bottom} (a carpet on the ground) and a wall side per horizontal face, {@code none}, {@code low} or
> {@code tall}, under 1.21's names, so its multipart blockstate is vanilla's. 1.12.2 stores four bits:
> <ul>
>   <li>meta 0, a carpet: its sides always grow up any wall beside it ({@code getUpdatedState(..., true)}),
>       so they are worked out from the neighbors each time, never stored;</li>
>   <li>meta 1-15, a "topper" (no bottom, sitting on a carpet): one bit per face that has a side, since
>       vanilla keeps a lost side lost and draws only some at random when it grows.</li>
> </ul>
> {@code low} or {@code tall} is then picked from the block above, and a topper drops a side the carpet
> under it lacks, as vanilla's {@code getUpdatedState}.
>
> <h2>Growing</h2>
> Placed by a player or by worldgen ({@link #placeAt}), a carpet next to a wall may grow a topper above it,
> each side with chance one half; bone meal grows one with every side it can have. A topper drops nothing.

### `BlockPaleOakLeaves`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPaleOakLeaves.java`

> Pale oak leaves.
>
> <h2>1.21.4's rules where 1.12.2's differ</h2>
> <ul>
>   <li><b>Decay distance 7.</b> 1.12.2's leaves decay unless a log is within 4; these decay only when no
>       log is reachable through leaves within 6 steps (modern {@code distance=7}). A pale oak's canopy
>       reaches 4 from its branches, so either rule keeps it; the modern one is kept for player builds.</li>
>   <li><b>Drops</b> ({@code blocks/pale_oak_leaves}): a sapling at 5% (6.25%, 8.33%, 10% with Fortune),
>       1-2 sticks at 2% (2.2%, 2.5%, 3.3%, 10%), no apples; itself with shears or Silk Touch.</li>
>   <li><b>Falling pale leaves</b> (client), untinted: leaves are never colored by the biome.</li>
> </ul>
> Fancy and fast graphics follow vanilla's own leaves, which the game switches with the option.

### `BlockPaleOakSapling`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPaleOakSapling.java`

> The pale oak sapling: 1.21.4's {@code SaplingBlock} with {@code TreeGrower.PALE_OAK}, which has a mega tree
> only. It grows like any sapling (a random tick with light 9 or more, one time in seven; bone meal 45%),
> first to stage 1, then into a tree - but only as the corner of a 2x2 of pale oak saplings at stage 1 or
> not, exactly as dark oak. Alone it never grows; bone meal still takes it to stage 1 and is used up.

### `BlockPotted`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPotted.java`

> A flower pot holding one of this mod's plants (1.13's {@code potted_*} blocks).
>
> <p>1.12.2's pot refuses anything not on its own list, so right-clicking an empty vanilla pot with one
> of our plants is caught by {@link Events} first and the pot becomes this block. Right-clicking it
> empty-handed gives the plant back and leaves an empty vanilla pot (1.14's rule); breaking it drops both.

### `Compost`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/Compost.java`

> The composter is Village &amp; Pillage's 1.14 block (Rule 2). With it installed, the pale garden's items
> compost at 1.21.4's chances ({@code ComposterBlock}): leaves, sapling, carpet and hanging moss 30%,
> eyeblossoms and the pale moss block 65%. Reached by name at init; without it, nothing composts.

### `CreakingHeartHost`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/CreakingHeartHost.java`

> A block that is a creaking heart: {@link BlockCreakingHeart}, or another mod's (Dynamic Trees - Backport's heart in a
> dynamic pale oak's trunk). Its tile is a {@link TileCreakingHeart}; the tile, the creaking and its trail ask the block
> through this, never by its class, so any heart wakes at night, spawns and tethers its creaking the same way.

### `PaleGardenContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/PaleGardenContent.java`

> Stream 12: the pale garden of 1.21.4.
>
> <ul>
>   <li>The pale oak wood set ({@link WoodSet}, vanilla's wooden sounds as 1.21.4's {@code BlockSetType.PALE_OAK}
>       has), pale oak leaves and sapling (2x2 only, {@link PaleOakTree}), the potted sapling, the boat and, with Wild
>       Update, the chest boat ({@code boat.BoatContent}; Backport Core's entities).</li>
>   <li>Pale moss block (bone meal spreads a patch), pale moss carpet (side walls), pale hanging moss.</li>
>   <li>Open and closed eyeblossoms and their pots, switching at dusk and dawn.</li>
>   <li>The creaking heart. The creaking itself is stream 13; the heart reaches it by name only
>       ({@link TileCreakingHeart}).</li>
>   <li>The pale garden biome ({@link BiomePaleGarden}, placed by {@link PaleGardenLayer}); its trees and
>       ground cover are all in {@link PaleGardenFeatures}, for other terrain to call.</li>
> </ul>
>
> <p>Map colors are 1.21.4's, by 1.12.2's names: planks and stripped wood {@code QUARTZ}, bark {@code STONE},
> leaves and sapling {@code METAL} (1.12.2's {@link MapColor#IRON}), pale moss {@code COLOR_LIGHT_GRAY}
> ({@link MapColor#SILVER}), the creaking heart and open eyeblossom {@code COLOR_ORANGE}
> ({@link MapColor#ADOBE}).

### `PaleGardenFeatures`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/PaleGardenFeatures.java`

> Everything the pale garden places in the world, in one place: the pale oak tree, the pale moss patch, the
> biome's whole vegetation step. Other terrain (Caves &amp; Cliffs' 1.18 worlds) calls {@link #vegetation}
> for a pale garden chunk, or {@link #tree} and {@link #mossPatch} on their own; nothing here depends on
> how the biome was placed or on the world's height range.
>
> <h2>Source</h2>
> 1.21.11's data and code: {@code configured_feature/pale_oak}, {@code pale_oak_creaking},
> {@code pale_oak_bonemeal}, {@code pale_moss_patch(_bonemeal)}, {@code pale_moss_vegetation},
> {@code pale_forest_flowers}, {@code flower_pale_garden} and the pale garden biome's vegetal step, with
> {@code TreeFeature}, {@code DarkOakTrunkPlacer}, {@code DarkOakFoliagePlacer},
> {@code ThreeLayersFeatureSize}, {@code PaleMossDecorator}, {@code CreakingHeartDecorator} and
> {@code VegetationPatchFeature}, followed step by step and in the same order of random draws.

### `PaleGardenLayer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/PaleGardenLayer.java`

> Places the pale garden on 1.12.2's biome layers: a roofed forest becomes pale garden where vanilla's own climate
> for the seed puts the pale garden instead of the dark forest.
>
> <h2>Where vanilla puts it</h2>
> 1.21.4 put the pale garden in the dark forest's climate: the temperate (band 2), most humid (band 4) cell of
> {@code OverworldBiomeBuilder}'s plateau table, where the middle table has the dark forest. 1.21.5 to 1.21.11 (this
> mod's newest) put it in the plateau table itself, so it takes that slot at both signs of weirdness (1.21.4 only at
> the positive one). Which of the two tables a place reads is decided by continentalness, erosion and weirdness: the
> plateau slots are high, inland ground (mid to far inland at erosion band 2, far inland at band 3, and the mid
> weirdness slices' far inland at bands 1 and 2). So, in the slot the two biomes share, 1.21.5+ makes about 7% of
> dark forest and pale garden pale (6.9 to 7.4% on seeds 42, 12345, 8675309 and -7346534567, at the surface; 1.21.4:
> 3.3 to 4.3%).
>
> <h2>How this does it</h2>
> 1.12.2's layers already decide where the roofed forest is; its temperature and humidity are those of the dark
> forest's slot by definition. So each roofed forest cell of the 1:4 biome map (one quart, as vanilla's biome cells)
> reads the seed's own continentalness, erosion and weirdness at that quart through Backport Core's
> {@link ModernClimate} (1.18 to 26.x's noises, bit for bit) and becomes pale garden where
> {@link OverworldSlots#plateau} says those pick the plateau slot. The patches are vanilla's, at vanilla's places
> for the seed (where the 1.12 map has roofed forest there), and the boundary needs no blending because the terrain
> is the roofed forest's. About 4% of roofed forest turns pale (3.9 to 4.4% of every cell on those seeds): less than
> vanilla's 7%, because part of 1.12's roofed forest stands where vanilla's climate has ocean, coast, rivers or peaks,
> and those stay roofed forest. Chunks already generated keep their biome.
>
> <p>{@code biomes.weights}' {@code pale_garden} scales it: at 1 exactly vanilla's climate rule; 0 leaves the pale
> garden out; below 1 a subset of those cells is pale and above 1 more cells are, both by a separate mask of patches
> about 256 blocks across ({@link #patches}, read only when the weight is not 1) through {@link BiomeWeights#hit} with
> a share of one in {@link #CHANCE}.
>
> <p>The event hands over the two final layers (the 1:4 biome map that shapes terrain and the 1:1 map stored in
> chunks). The 1:4 map gets {@link Pale}; the 1:1 map turns a roofed forest pale where the 1:4 map, through vanilla's
> voronoi zoom with vanilla's seed (10), is pale, so both maps agree block for block exactly as vanilla's two layers
> do.
>
> <p>Caves &amp; Cliffs' 1.18 terrain places biomes by climate and does not use these layers; it places the pale
> garden itself where 1.21.4 or 1.21.5 does and decorates it through {@link PaleGardenFeatures}.

### `TileCreakingHeart`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/TileCreakingHeart.java`

> The creaking heart's tile: 1.21.4's {@code CreakingHeartBlockEntity} without the creaking.
>
> <h2>What it does here</h2>
> Every 20-24 ticks while the heart is not uprooted it rechecks its state ({@code updateCreakingState}):
> uprooted when its logs are gone and no creaking is linked, otherwise awake at night and dormant by day.
> It keeps {@code natural} (grown by a tree) and its comparator output.
>
> <h2>The hook for the creaking (stream 13)</h2>
> Streams never link against each other, so the creaking plugs in by name. If the class
> {@value #HOOK} exists, the heart calls its public static methods, all with vanilla types only:
> <ul>
>   <li>{@code boolean tick(TileEntity heart, NBTTagCompound link)}: every tick on the server while not
>       uprooted, after the state check. Spawning, linking and unlinking the creaking are the hook's;
>       it returns whether a creaking is linked now (an uprooted heart keeps its state while one is).</li>
>   <li>{@code int signal(TileEntity heart, NBTTagCompound link)}: the comparator output (vanilla: 15 at
>       the heart, falling to 0 at 32 blocks; 0 without a creaking).</li>
>   <li>{@code void removed(TileEntity heart, NBTTagCompound link, Entity by)}: the heart was broken or blown
>       up ({@code by} may be null).</li>
> </ul>
> {@code link} is this tile's own compound, saved with it under {@code Creaking}, for the hook to keep the
> creaking's id and anything else in. Without the class nothing is called and no creaking ever appears.
>
> <h2>The glow's light (not vanilla, {@code paleGarden.creakingHeartGlow})</h2>
> On both sides, a heart relights its block once on its first tick and again whenever the setting changes: a heart lit
> before the setting was turned off (saved in its chunk, or still loaded) would otherwise keep its light, since 1.12.2
> relights only when a block's light value differs from the old one's, and both now read 0.

## com.canoestudio.retrofuturetrickytrials.palegarden.boat

### `BoatContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/boat/BoatContent.java`

> The pale oak boat and, with Wild Update (the owner of chest boats, Rule 2), the pale oak chest boat.
>
> <p>The boats are Backport Core's ({@code retrofuturecore:boat} and {@code chest_boat}, Core's {@code boat/}, our
> request #9): this registers pale oak with Core, the items under our names, and the recipes, 1.21.4's: five planks in
> a U make a boat; a boat and a chest, shapeless, make the chest boat. Worlds saved before (our own
> {@code retrofuturetrickytrials:boat}, id 30) load as Core's, wood kept ({@link #preInit}).

## com.canoestudio.retrofuturetrickytrials.palegarden.client

### `HeartGlowSprites`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/client/HeartGlowSprites.java`

> Not vanilla, on request ({@code paleGarden.creakingHeartGlow}, on by default): the awake creaking heart's side and top
> slowly brighten and dim. With the switch on, the two sprites every awake heart's model names ({@code block/creaking_heart_awake} and
> {@code block/creaking_heart_top_awake}, also Dynamic Trees - Backport's heart in a pale oak's trunk) load from their
> {@code _glow} strips (made by {@code tools/creaking/glow.py}, animated by their {@code .mcmeta}) instead. Off, nothing
> is registered and the vanilla still textures load as before.
>
> <p>Read at each texture stitch, so the switch shows after a resource reload (F3+T) or a restart.

### `PaleGardenClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/client/PaleGardenClient.java`

> Client parts of the pale garden: the falling pale oak leaf, the sign renderer (the boats are Backport Core's), and the pale
> garden's gray fog.

## com.canoestudio.retrofuturetrickytrials.palegarden.wood

### `AxeStripping`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/wood/AxeStripping.java`

> Right-clicking one of this mod's logs with an axe strips it (1.13's rule), keeping its axis.
>
> <p>Only for this mod's own blocks: other mods' stripping handlers look up their own logs, so the
> handlers never compete for the same block. Streams add their pairs with {@link #add}.

### `SignTile`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/wood/SignTile.java`

> This mod's wood sign tile, saved as {@code retrofuturetrickytrials:sign}. Backport Core's {@link WoodSign} draws and places it; the
> class is ours so the saved id stays ours.

## com.canoestudio.retrofuturetrickytrials.resin

### `BlockResinClump`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/BlockResinClump.java`

> The resin clump: 1.21.4's {@code MultifaceBlock} with resin's properties. A thin layer on any of the six
> faces of its space, each held by a full face behind it; no collision; replaceable; instant to break; drops
> one clump per face with any tool or none; pushed pistons destroy it; lava can set it alight.
>
> <h2>Four blocks, one item</h2>
> Six faces are 64 combinations and 1.12 gives a block 16 metadata values. So there are four blocks that
> differ in whether they have the up and the down face ({@code resin_clump}, {@code resin_clump_down},
> {@code resin_clump_up}, {@code resin_clump_up_down}), each keeping its four side faces in metadata. Everything
> outside this class goes through {@link #of(int)} and {@link #faces(IBlockState)}, which speak in one six-bit
> face mask (bit = {@link EnumFacing#getIndex()}); all four share the item of the first.
>
> <p>Not waterloggable yet (Core's adapter, {@code docs/CORE_REQUESTS.md} #7): it is never placed in water.

### `ItemResinClump`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ItemResinClump.java`

> The one resin clump item for the four clump blocks: 1.21.4's {@code MultifaceBlock.getStateForPlacement}.
> It puts a face of resin on the block that was clicked, joining a clump already in that space; when that face
> cannot take it, the nearest face the player is looking toward that can.

### `ResinBark`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ResinBark.java`

> Wood that holds resin without a full block face: another mod's tree whose bark stands back from the block's edge
> (Dynamic Trees - Backport's thick pale oak trunk, whose outer blocks are partly air). A resin clump against it is held
> as against a full face, and is drawn (and aimed at) {@code inset} pixels in, flat on the bark. Register with
> {@link BlockResinClump#registerBark}. Since 1.3.0.

### `ResinContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ResinContent.java`

> Stream 14: 1.21.4's resin.
>
> <ul>
>   <li>Resin clump ({@link BlockResinClump}, four blocks behind one item), block of resin, resin bricks with
>       stairs, slab and wall, chiseled resin bricks, and the resin brick item.</li>
>   <li>Two sound types as 1.21.4: resin (clump and block) and resin bricks (the bricks, their shapes, chiseled).</li>
>   <li>Recipes and smelting as 1.21.11 (a 1.14 stonecutter derives its cuts from these recipes by itself).</li>
>   <li>Resin from a hurt creaking: {@link ResinSpread}, called by the creaking by name.</li>
> </ul>
> Everything is registered at normal event priority, so another mod's generic recipes never shadow ours.

### `ResinSpread`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ResinSpread.java`

> Resin from a hurt creaking: the resin half of 1.21.4's {@code CreakingHeartBlockEntity.creakingHurt}.
>
> <h2>For the creaking (stream 13)</h2>
> The creaking calls {@link #creakingHurt(TileEntity)} by name ({@value #CLASS}), with vanilla types only, at the
> moment vanilla does: when a player hurts a creaking linked to this heart and the heart's emitter is 0 (the same
> moment it sends the 20 trail particles and sets the emitter to 100). The particles and the emitter are the
> creaking's; the resin is here. It is safe to call with the resin stream off (nothing happens) and with any tile.

## com.canoestudio.retrofuturetrickytrials.resin.client

### `ResinClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/client/ResinClient.java`

> Resin clumps drawn flat on set-in bark ({@link com.canoestudio.retrofuturetrickytrials.resin.ResinBark}): each face of
> a clump is moved its inset ({@link BlockResinClump#INSETS}) back toward the wood it rests on, so a clump on a thick
> Dynamic Trees trunk lies on the bark, not out at the block's edge. A clump on a full face (every vanilla one) has no
> inset and is drawn as before. Only the four clump blocks' own model locations are wrapped (VintageFix bakes each one
> it is asked for).

## com.canoestudio.retrofuturetrickytrials.shelf

### `BlockShelf`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/BlockShelf.java`

> 1.21.9's shelf ({@code ShelfBlock}).
>
> <ul>
>   <li>Three slots across its front. Using an unpowered shelf swaps the main-hand item with the slot clicked;
>       using a powered one swaps its whole row (up to three shelves, {@link ShelfChain}) with the rightmost three,
>       six or nine hotbar slots.</li>
>   <li>Facing and power are metadata; the place in a powered row ({@link #SIDE_CHAIN}) is the tile entity's.</li>
>   <li>A comparator behind it reads 1, 2 and 4 for the left, middle and right slots.</li>
> </ul>
> Waterloggable through Backport Core's adapter ({@link Waterloggable}), so with Fluidlogged API it holds water.

### `ShelfChain`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfChain.java`

> 1.21.9's {@code SideChainPartBlock} for shelves: powered shelves facing the same way join side by side into rows of
> up to three, favoring the shelf on the left.
>
> <p>The part is kept in the shelf's tile entity ({@link TileEntityShelf#chain()}), not in metadata: facing and power
> already take 3 of 1.12.2's 4 bits. Vanilla's {@code setBlock} of a neighbor's new part is a tile entity write
> here, so vanilla's guard against its own {@code onPlace} re-entry ({@code isBeingUpdatedByNeighbor}) is never
> needed: nothing re-enters.

### `ShelfContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfContent.java`

> Stream 21: 1.21.9's shelves.
>
> <ul>
>   <li>A shelf ({@link BlockShelf}) for every wood in the game ({@link ShelfWood}): 1.12.2's six always, pale oak
>       with stream 12, cherry and bamboo with Trails &amp; Tales, mangrove with Wild Update, crimson and warped with
>       Nether Update.</li>
>   <li>Recipes as 1.21.9 (six stripped logs make six shelves, group {@code shelf}); their sounds.</li>
> </ul>
> The blocks register at the lowest priority, after every mod's normal-priority blocks, so the woods other mods (and
> stream 12) provide are already in the registry when this stream asks for them.

### `ShelfGameEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfGameEvents.java`

> The shelf's game events, as 1.21.9 posts them, sent through Backport Core's game event module, which Wild Update's
> sculk sensors (and anything else listening) hear.
>
> <ul>
>   <li>{@code block_activate}: any change of the contents ({@code ShelfBlockEntity.setChanged()}: hoppers, commands);
>       and the shelf being powered, with {@code block_deactivate} when it loses power ({@code neighborChanged}).</li>
>   <li>{@code item_interact_finish}: a single swap ({@code swapSingleItem}).</li>
>   <li>{@code entity_interact}: each shelf of a powered row swapping with the hotbar ({@code swapHotbar}).</li>
> </ul>
> Vanilla's context is the shelf's state with no source entity, and so is this one. A row part changing posts
> nothing ({@code setBlock} posts no event).
>
> <p>The module is Core's from 1.4.0; this mod builds against 1.3.0, so it is reached by name. Every mod with a
> listener (Wild Update) needs 1.4.0 itself, so whenever something can hear the shelf, the module is there; without
> it, nothing listens and nothing is sent.

### `ShelfWood`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfWood.java`

> The twelve woods 1.21.9 makes shelves of, in vanilla's order, and who provides each wood here.
>
> <p>The six 1.12.2 woods are always there. Pale oak is stream 12's (this mod's own {@code pale_oak_planks}); cherry
> and bamboo are Trails &amp; Tales', mangrove Wild Update's, crimson and warped Nether Update's. A shelf of one of
> those woods is registered only when its wood's planks are, so a shelf never exists without its wood.

### `SideChainPart`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/SideChainPart.java`

> 1.21.9's {@code SideChainPart}: where a powered shelf sits in its row. A shelf connected to its right is the
> row's {@link #LEFT} end, one connected to its left the {@link #RIGHT} end, one connected both ways the
> {@link #CENTER}.

### `TileEntityShelf`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/TileEntityShelf.java`

> 1.21.9's {@code ShelfBlockEntity}: three items, saved as vanilla saves them ({@code Items} with {@code Slot}, and
> {@code align_items_to_bottom}), and an inventory for hoppers. Every change is sent to the clients, which draw the
> items ({@code ShelfRenderer}).
>
> <p>It also keeps the shelf's place in a powered row ({@code side_chain}; see {@link ShelfChain}), which vanilla keeps
> in the block state.

## com.canoestudio.retrofuturetrickytrials.shelf.client

### `OnShelfTransform`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/client/OnShelfTransform.java`

> 1.21.11's {@code on_shelf} display transforms ({@code ItemDisplayContext.ON_SHELF}), which 1.12.2's models do not
> have, chosen by what the item is:
>
> <ul>
>   <li>none for flat items and for special-rendered ones without one (chests, banners, shulker boxes);</li>
>   <li>a half turn for block models ({@code block/block.json}); a quarter turn for fences, walls and anvils
>       ({@code fence_inventory}, {@code wall_inventory}, {@code template_anvil}); a half turn and 4 pixels back for
>       shelves ({@code template_shelf_inventory});</li>
>   <li>heads ({@code template_skull}, {@code dragon_head}), the shield and beds ({@code template_bed}) with their
>       own.</li>
> </ul>
> Applied as vanilla's {@code ItemTransform.apply}: translate (pixels), rotate X then Y then Z, scale, then the
> model's half-block offset (which 1.12.2's {@code renderItem} adds itself).

### `RenderShelf`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/client/RenderShelf.java`

> 1.21.9's {@code ShelfRenderer}: each item at a quarter of its size, 5/16 apart, a quarter block in front of the
> shelf's center (its back board), centered on the shelf's middle height or standing on the bottom board when the
> shelf aligns its items to the bottom.
>
> <p>1.12.2 has no {@code on_shelf} display transform: {@link OnShelfTransform} carries 1.21.11's, and the item is
> lifted by its transformed extents as vanilla's {@code getModelBoundingBox} does.

无类级注释：`ShelfClient`

## com.canoestudio.retrofuturetrickytrials.spear

### `EnchantmentLunge`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/EnchantmentLunge.java`

> Lunge I-III (1.21.11): spears only; weight 5 (uncommon), anvil cost 2, enchanting cost 5 + 8 a level above the
> first to 25 + 8, at the table and on books, with no exclusive set. Its effect is {@link SpearAttacks#lunge}.

### `EntityAISpearUse`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/EntityAISpearUse.java`

> 1.21.11's {@code SpearUseGoal}: a mob holding a spear walks up to its target, starts a charge within the approach
> distance (10 blocks), runs at the target, and once within 2 blocks (or stuck) turns away to a spot 6-7 blocks off;
> when the charge has run out (the tier's delay and damage window) it backs off 9-11 blocks, for at most 5 seconds,
> and starts again. Riding, the distances are 2 blocks longer and the vehicle's {@link SpearAttacks#chargeSpeed}
> scales the pace.
>
> <p>1.21.11's goals run every other tick and halve their timers to match; 1.12.2 runs a running task every tick, so
> the timers here are the real tick counts.
>
> <p>Public so that other code can give it to its own mobs: {@code tasks.addTask(1, new EntityAISpearUse(mob, 1, 1, 10, 2))}.

### `EntityFireproofItem`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/EntityFireproofItem.java`

> A dropped netherite spear: 1.21.11's {@code fireResistant()}. It never burns, ignores fire damage and floats up
> through lava as 1.16's fire-resistant items do (the same rule as Nether Update Backport's netherite drops).

### `ItemSpear`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/ItemSpear.java`

> A spear (1.21.11). Two attacks, both in {@link SpearAttacks}:
>
> <ul>
>   <li><b>Jab</b> (attack): every target along the look between 2 and 4.5 blocks, for the spear's attack damage,
>       with knockback; only at full attack charge. A spear never mines.</li>
>   <li><b>Charge</b> (use, held): after a short delay, whatever the spear runs into is hit by speed: dismounted while
>       the wielder is fast enough, knocked back for longer, and damaged for longest by how much faster than the
>       target the wielder is moving.</li>
> </ul>
>
> <p>Stats are 1.21.11's ({@link SpearTier}): attack damage 1 + the material's bonus, speed 1 / its swing time, the
> material's durability and enchantability, repaired with the material.

### `SpearAttacks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearAttacks.java`

> The spear's two attacks, as 1.21.11's {@code PiercingWeapon} (the jab) and {@code KineticWeapon} (the charge) do
> them, and Lunge. Everything here is public so that other code (stream 24's mounted mobs) can use spears the same
> way: {@link #jab}, {@link #chargeTick}, {@link #hitsAlong}, {@link #motion}, {@link #lunge}.
>
> <h2>Speed</h2>
> 1.21.11 measures how fast an entity moved over its last tick ({@code getKnownSpeed}, blocks a second). 1.12.2 resets
> its own previous positions before a mob's item-use tick runs, so the move is sampled here at the start of each
> living entity's update ({@link SpearEvents}) and kept per entity; anything not sampled (a boat, a minecart) uses
> its position against last tick's.

### `SpearContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearContent.java`

> Stream 22: 1.21.11's spears and Lunge.
>
> <ul>
>   <li>Seven spears ({@link ItemSpear}, {@link SpearTier}): wooden, stone, copper, iron, golden, diamond and
>       netherite. Crafted from two sticks and one material on a diagonal; the netherite spear by Backport Core's
>       smithing upgrade from a diamond spear, when a netherite mod is installed. A dropped netherite spear does not
>       burn ({@link EntityFireproofItem}, entity id 55).</li>
>   <li>The jab and the charge ({@link SpearAttacks}); the client's half in {@code spear.client}.</li>
>   <li>Lunge I-III ({@link EnchantmentLunge}).</li>
>   <li>Zombies (iron) and zombie pigmen (golden) spawning with spears, and charging with them ({@link SpearEvents},
>       {@link EntityAISpearUse}, patch P20).</li>
>   <li>Advancement <i>Mob Kabob</i>: five mobs in one charge.</li>
> </ul>

### `SpearEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearEvents.java`

> The spear's server-side rules outside the item.
>
> <ul>
>   <li><b>Speed</b>: every living entity's move is sampled at the start of its update ({@link SpearAttacks#sample}).</li>
>   <li><b>A new charge</b> forgets the last one's targets.</li>
>   <li><b>Mobs with spears</b> (patch P20, {@link #spawnWeapon}): 1.21.11's zombie rolls an iron sword, an iron spear
>       or an iron shovel (1 in 6, 1 in 6, 4 in 6) where 1.12.2 rolls a sword or a shovel (1 in 3, 2 in 3), so half
>       of 1.12.2's swords become spears; a zombie pigman holds a golden spear 1 time in 20. Husks and zombie
>       villagers roll as zombies. Zombies and zombie pigmen holding a spear charge with it ({@link EntityAISpearUse}).</li>
>   <li><b>Anvil</b>: 1.12.2's anvil asks each enchantment's type, and the melee enchantments fit swords only, so a
>       spear with a book or a second spear is worked out here by vanilla's rules.</li>
> </ul>

### `SpearHitMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearHitMessage.java`

> Server to client, packet id 111: a charge hit something (1.21.11's entity event 2 for a kinetic hit, which in
> 1.12.2 would flash the wielder red). Each client plays the hit sound at the wielder, and the wielder's own view
> jolts the spear. The handler names no client type.

### `SpearJabMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearJabMessage.java`

> Client to server, packet id 110: the attack button with a spear in the main hand (1.21.11's
> {@code ServerboundPlayerActionPacket.Action.STAB}). Carries nothing; the server checks the spear and the attack
> charge (5 ticks' leeway, as 1.21.11 allows) and jabs.

### `SpearLoot`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearLoot.java`

> 1.21.11's spears in chest loot, each where 1.21.11 has it and in the table that owns that chest here:
> <ul>
> <li>Village weaponsmith: an iron spear (weight 5) and a copper spear (7), beside the iron sword. 1.12.2's one
> village smith chest ({@code minecraft:chests/village_blacksmith}) and Village &amp; Pillage's weaponsmith.</li>
> <li>End city treasure: a diamond spear (3), enchanted at levels 20-39 as the diamond sword there.</li>
> <li>Bastion treasure (Nether Update): two diamond spears (6 each), one 80-100% worn and randomly enchanted, as the two
> diamond swords.</li>
> <li>Buried treasure (an iron spear, 1) and ocean ruins (a stone spear, 2) are Update Aquatic's: its tables hold an
> empty entry of that weight named for the spear, which becomes the spear.</li>
> </ul>

### `SpearPoseMath`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearPoseMath.java`

> The spear's pose math (1.21.11's {@code SpearAnimations} and the {@code Ease} curves it uses), with no client types, so
> the client's model hooks and the server's self-test share it.

### `SpearTier`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearTier.java`

> The seven spears' numbers, from 1.21.11's {@code Items} ({@code Item.Properties.spear(material, ...)}) and its
> {@code ToolMaterial}s.
>
> <p>Every time is kept as 1.21.11 turns it into ticks: {@code (int) (seconds * 20.0F)} in float arithmetic, so a
> rounding vanilla makes is made here too.

## com.canoestudio.retrofuturetrickytrials.spear.client

### `SeamlessHeldModel`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/client/SeamlessHeldModel.java`

> The spear's long in-hand model without seams.
>
> <p>1.12.2 builds a generated item's edges as one strip per pixel that only meet edge to edge, so at the spear's
> held scale the sky shows through between them. Modern versions draw those edges closed. Every edge strip here is
> pushed out by {@link #EPS} in its own plane, so neighbors overlap; the front and back faces and every UV are
> unchanged.</p>

### `SpearClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/client/SpearClient.java`

> The spear on a client.
>
> <ul>
>   <li><b>The attack button jabs</b> (1.21.11's {@code Minecraft.startAttack}): with a spear in the main hand a click
>       never mines or hits the usual way; at full attack charge it asks the server to jab (packet 110), restarts the
>       timer, plays the jab and starts the thrust. Held down, it does not keep mining either.</li>
>   <li><b>Charging does not slow you</b> (1.21.11's {@code UseEffects(canSprint, speed 1)}): 1.12.2 cuts the walk to a
>       fifth while an item is in use, so the input is raised to undo that, and sprinting can start mid-charge.</li>
>   <li><b>Models</b>: 1.21.11's {@code items/<spear>.json} shows the flat icon in the GUI, on the ground and in item
>       frames, and the long {@code _in_hand} model everywhere else; the item's baked model picks by perspective.</li>
>   <li><b>First person</b> (1.21.11's {@code ItemInHandRenderer} spear branch): raising and swaying the spear while
>       charging, the jolt of a charge hit, and the jab's thrust over the tier's swing time.</li>
> </ul>

### `SpearModelHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/client/SpearModelHooks.java`

> Patch P21 (client): the spear's third-person arm. {@code ModelBiped.setRotationAngles} calls {@link #pre} at its
> head and {@link #post} before it returns.
>
> <ul>
>   <li>A jab is 1.21.11's thrust ({@code STAB}), not the sword's swing: {@link #pre} hides the swing from 1.12.2's own
>       angles, and {@link #post} thrusts the arm instead.</li>
>   <li>A charge holds the arm out along the look and sways it as the charge wears on ({@code ArmPose.SPEAR}).</li>
> </ul>
> Armor models are {@code ModelBiped}s posed from the same entity, so they follow; the player's sleeves copy the arm
> after this returns. Zombie-like models set their own arms after {@code ModelBiped}'s and keep them.

### `SpearPoses`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/client/SpearPoses.java`

> 1.21.11's {@code SpearAnimations} and the easing curves they use ({@code Ease}), on 1.12.2's model parts and GL
> matrix: the first-person charge and jab, and the third-person arm while charging and jabbing.

## com.canoestudio.retrofuturetrickytrials.trial

### `BlockTrialSpawner`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/BlockTrialSpawner.java`

> The trial spawner block: {@code trial_spawner_state} (six phases) and {@code ominous}, light 0, 4 or 8
> by phase. Hardness and blast resistance 50, mined with a pickaxe, drops nothing (not even with Silk
> Touch), never pushed. Its 12 states take 12 of 16 metadata values.

### `BlockVault`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/BlockVault.java`

> The vault block: {@code facing} (toward the player who placed it), {@code vault_state} and
> {@code ominous}; light 6 inactive, 12 otherwise. Hardness and blast resistance 50, mined with a
> pickaxe, drops nothing, never pushed. Its 32 states don't fit 16 metadata values: the facing and
> the phase are the metadata, and {@code ominous}, which never changes once a vault is made, is kept by
> its tile entity and shown through {@link #getActualState}.

### `ChamberRules`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/ChamberRules.java`

> A pack's rules for what trial chambers put in their trial spawners and vaults: {@code
> config/retrofuturetrickytrials/trials/chambers.json}, then rules mods add through
> {@link com.canoestudio.retrofuturetrickytrials.api.TrialChambersApi}. Not a file vanilla has: in 1.21 the chamber's
> templates name each spawner's configs, and a datapack changes them by replacing templates. Here a rule swaps the
> names as the template is placed, so a pack needs no template of its own.
>
> <pre>
> {
>   "spawners": [
>     {"replace": "minecraft:trial_chamber/melee/*", "biomes": ["#SANDY"], "configs": [
>         {"normal": "mypack:knight/normal", "ominous": "mypack:knight/ominous", "weight": 1}], "keep_weight": 3,
>      "target_cooldown_length": 36000, "required_player_range": 14}
>   ],
>   "vaults": [
>     {"ominous": false, "loot_table": "mypack:vault/normal", "key_item": {"id": "minecraft:trial_key", "count": 1}}
>   ]
> }
> </pre>
> Per spawner (or vault), the first rule that matches decides. A rule's choice is made once per chamber, so every
> spawner of one chamber that the template gave the same config gets the same new one, as 1.21's pool aliases pick
> one mob per chamber.

### `EntityOminousItemSpawner`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/EntityOminousItemSpawner.java`

> 1.21's ominous item spawner ({@code ominous_item_spawner}, entity id 15): an ominous trial spawner puts
> one above a player or one of its mobs; after 3 to 6 seconds it drops its item, or fires it straight down
> if it is a projectile (arrows, splash and lingering potions, fire charges, wind charges).

### `ItemOminousBottle`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/ItemOminousBottle.java`

> 1.21's ominous bottle: drink it for 100 minutes of Bad Omen, I to V by its metadata (0-4), as 1.21's amplifier
> component. The Bad Omen is Village &amp; Pillage's when it is installed (its raids turn it into Raid Omen in a
> village), otherwise our copy, which only feeds trials. A lower level than the Bad Omen already held changes
> nothing; the same or higher resets it (1.12.2's effect merge is 1.21's here).

### `ModernIds`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/ModernIds.java`

> 1.21's names for items, potions, enchantments and entities, as this game knows them.
>
> <p>Vanilla's data files (spawner configs, loot tables) name everything {@code minecraft:<name>}. A thing
> 1.12.2 has under that name is used as it is; anything newer is looked for under this mod's id (our
> other streams), then under each family mod that owns older content, in Rule 1's order. A thing found
> nowhere is {@code null}, and the loot entry or spawn that needs it is left out.

### `ModernLoot`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/ModernLoot.java`

> Reads 1.21's own loot table files (as 1.21.11 ships them) and rolls them, for what trial spawners eject,
> what vaults give and what ominous trial mobs wear.
>
> <p>1.12.2's loot tables can't name items that do not exist when they load, and the trial tables name
> items from several of our streams and other family mods. Reading vanilla's files ourselves lets every
> name be looked up when the table is rolled, through {@link ModernIds}: an entry whose item, potion or
> enchantment this game doesn't have is left out of its pool, so the other entries keep their relative
> weights.
>
> <h2>What is supported</h2>
> Exactly what the trial tables use: entries {@code item}, {@code loot_table} (by name or inline) and
> {@code empty}; the {@code random_chance} condition; the functions {@code set_count},
> {@code set_damage}, {@code set_potion}, {@code set_enchantments}, {@code enchant_randomly},
> {@code enchant_with_levels} and {@code set_ominous_bottle_amplifier}; numbers as constants,
> {@code uniform} and {@code binomial}; {@code set_components} for {@code minecraft:trim} only (the ominous trial
> gear's), through Backport Core's {@code ArmorTrims}: the pattern and material by path (1.21's {@code minecraft:bolt}
> is this mod's bolt, {@code minecraft:copper} Trails &amp; Tales' copper), and no trim while either is not registered.
> A table name no 1.21 file has is rolled as 1.12.2's own loot table of that name, so a
> config may point at any loot table of the game.

### `Omens`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/Omens.java`

> Bad Omen and Trial Omen.
>
> <p>Bad Omen is Village &amp; Pillage's ({@code retrofuturevillageandpillage:bad_omen}) when it is installed: our ominous
> bottle gives it, and its raids turn it into Raid Omen in a village. Without it, this stream registers
> its own Bad Omen (same name and levels), which does nothing but feed trials.
> Either way, a player with Bad Omen whom a trial spawner detects has it turned into Trial Omen.

### `SpawnData`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/SpawnData.java`

> 1.21's {@code SpawnData}: the entity to spawn (its NBT, 1.21 ids allowed), optional light limits, and
> optional equipment from a loot table, with the chance each slot drops its item.

### `SpawnerConfig`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/SpawnerConfig.java`

> 1.21's {@code TrialSpawnerConfig}: one mob pool's numbers, normal or ominous. Read from vanilla's own
> files ({@code trial_spawner/trial_chamber/<pool>/<mob>/normal.json} and {@code ominous.json}, see
> {@link TrialData}) or from a spawner's NBT; every field is optional, with vanilla's defaults.

### `TileEntityTrialSpawner`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TileEntityTrialSpawner.java`

> The trial spawner: 1.21's {@code TrialSpawner}, {@code TrialSpawnerStateData} and the state machine of
> {@code TrialSpawnerState}, with the same numbers and the same NBT names.
>
> <h2>How a trial runs</h2>
> <ul>
>   <li>Waiting for players, it looks every second for players in survival or adventure within
>       {@code required_player_range} (14) blocks that it can see; finding one, it becomes active.</li>
>   <li>Active, it spawns {@code total_mobs + total_mobs_added_per_player x (players - 1)} mobs, at most
>       {@code simultaneous_mobs + ...} alive at once, one every {@code ticks_between_spawn}; a mob dead,
>       unloaded or more than 47 blocks away no longer counts. Each player it sees joins the trial.</li>
>   <li>With every mob of the wave dead it waits two seconds, opens, and ejects one loot table's roll per
>       player who took part, every 1.5 seconds, then cools down for {@code target_cooldown_length}
>       (30 minutes).</li>
>   <li>A player with Bad Omen (theirs turned into Trial Omen, 15 minutes per level) or Trial Omen makes
>       it ominous: its mobs vanish, the ominous config takes over, and while active it drops ominous item
>       spawners above players and mobs every 8 seconds. After the cooldown it turns normal again.</li>
> </ul>
>
> <h2>Configs</h2>
> {@code normal_config} and {@code ominous_config} are the names of configs in vanilla's
> {@code trial_spawner/} data ({@link SpawnerConfig#named}), or configs written inline. Stream 10's trial
> chambers name one pool's pair, as vanilla's structures do; a player-placed spawner has the empty
> default, and a spawn egg sets its mob.

### `TileEntityVault`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TileEntityVault.java`

> The vault: 1.21's {@code VaultBlockEntity} with its server, shared and client data, and the
> {@code VaultState} machine, with the same numbers and NBT names.
>
> <ul>
>   <li>Inactive (light 6), it lights up (12) when a player who hasn't opened it comes within 4 blocks, and
>       goes out when none is left within 4.5; while lit it shows an item from its loot table, a new one
>       every second.</li>
>   <li>Its key (a trial key; an ominous trial key for the ominous vault) unlocks it once per player, ever:
>       it rolls its loot table with the player's luck and ejects the items one per second. The last 128
>       players are remembered.</li>
> </ul>

### `TrialContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialContent.java`

> Stream 7: trial spawners, vaults, trial keys, Trial Omen and ominous item spawners (1.21).
>
> <ul>
>   <li>{@code trial_spawner} ({@link BlockTrialSpawner}, {@link TileEntityTrialSpawner}) and {@code vault}
>       ({@link BlockVault}, {@link TileEntityVault}), with their items;</li>
>   <li>{@code trial_key} and {@code ominous_trial_key};</li>
>   <li>the effect {@code trial_omen};</li>
>   <li>{@code ominous_item_spawner} ({@link EntityOminousItemSpawner}, entity id 15);</li>
>   <li>{@code ominous_bottle} (metadata 0-4 = Bad Omen I-V), 1.21's, which this mod owns since 1.0.1
>       (Village &amp; Pillage 2.7.4 drops it from captains when it is here, and renames its older bottles to it);</li>
>   <li>without Village &amp; Pillage, a copy of its {@code bad_omen} effect, which it remaps when added to the world.</li>
> </ul>
> Packet id 35 ({@link TrialMessage}). Spawner configs and loot tables are vanilla's own files
> ({@link TrialData}).

### `TrialData`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialData.java`

> Vanilla's data files for the trials, as 1.21.11 ships them: {@code trial_spawner/} (spawner configs, one
> normal and one ominous per mob pool) and {@code loot_table/} (what spawners eject, what vaults give, the
> ominous mobs' equipment).
>
> <h2>Where a file is read from</h2>
> For {@code <namespace>:<path>} in folder {@code <kind>}, the first of:
> <ol>
>   <li>{@code config/retrofuturetrickytrials/trials/<namespace>/<kind>/<path>.json} - a pack's own file, which
>       replaces ours or adds a new one (a new mob pool for trial chambers, say);</li>
>   <li>a file another mod registered in code ({@link com.canoestudio.retrofuturetrickytrials.api.TrialChambersApi});</li>
>   <li>this jar's {@code assets/retrofuturetrickytrials/trials/<namespace>/<kind>/<path>.json}, vanilla's
>       own files copied unchanged by {@code tools/trial/generate.py}.</li>
> </ol>
> Files are read once and kept until {@link #reload} (each server start); a missing one is remembered as missing.

### `TrialDataCheck`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialDataCheck.java`

> At each server start: forgets the trial files read so far (so a pack's edits apply on the next world load), reads
> {@code chambers.json} again, and checks every file a pack put in {@code config/retrofuturetrickytrials/trials/}. Each
> problem is one log line naming the file and the field. Nothing here stops the game: a spawner whose config is broken
> uses the default (which spawns nothing), a loot entry whose item is missing is left out.

### `TrialEffect`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialEffect.java`

> Trial Omen and (without Village &amp; Pillage) our copy of Bad Omen: neutral effects that do nothing by
> themselves; trial spawners read them. Each draws 1.21's own icon, as 1.12.2's shared effect sheet has
> no room for more.

### `TrialMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialMessage.java`

> Server to client: one of 1.21's trial level events, with its number and data, to players within 64
> blocks as vanilla sends level events. Packet id 35 (the trials block).
>
> <p>The client plays the sound and draws the particles, as 1.21's {@code LevelEventHandler} does; the
> handler hands plain values to {@code trial.client.TrialFx}, which only a client loads.

### `TrialMobTracker`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialMobTracker.java`

> Hands a trial spawner's tracking over to a copy of its mob. Mods that replace mobs as they spawn (Special Mobs:
> cancel the join, add a copy with the same NBT and a new UUID a tick later) would otherwise leave the spawner seeing
> a failed spawn, so it spawned again every tick and the copies piled up. The copy keeps the spawner's mark (see
> {@link TileEntityTrialSpawner#MOB_TAG}) and tells the spawner its new UUID.

### `VaultSettings`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/VaultSettings.java`

> 1.21's {@code VaultConfig}: the loot table a vault gives, the key it takes, and the ranges at which it
> lights up (4) and goes out (4.5) for players nearby. Stored in the vault's NBT as {@code config}, with
> vanilla's field names; {@code key_item} may be written in 1.21's form ({@code {id, count}}) with a 1.21
> item name.

无类级注释：`DropChances`、`Json`、`TrialSpawnerPhase`、`VaultPhase`、`Weighted`

## com.canoestudio.retrofuturetrickytrials.trial.client

### `ParticleTrial`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/client/ParticleTrial.java`

> 1.21's trial particles, drawn from sprites stitched into the block atlas: the flame kinds (small flame,
> soul fire flame), the spawner's detection puffs, Trial Omen's swirl, the ominous spawning streaks and
> the vault's connection motes, each with its 1.21 motion, size and lifetime.

### `RenderOminousItemSpawner`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/client/RenderOminousItemSpawner.java`

> The ominous item spawner's item: 1.21's {@code OminousItemSpawnerRenderer}, growing to full size over
> its first 50 ticks, turning 40 degrees a tick, full bright.

### `TrialFx`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/client/TrialFx.java`

> The trials' client side: 1.21's level events 3011-3021 (sounds and particles), the spawner's and vault's
> idle effects, the ominous item spawner's streaks, effect icons, and the renderers. Only a client loads
> this class; common code reaches it with plain values.

无类级注释：`RenderTrialSpawner`、`RenderVault`

## com.canoestudio.retrofuturetrickytrials.tuff

### `BlockTuff`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tuff/BlockTuff.java`

> Tuff and every full block made from it: rock, needs a pickaxe, hardness 1.5 and blast resistance 6
> (1.21.11's numbers for all of them), gray terracotta on maps.

### `TuffContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tuff/TuffContent.java`

> Stream 1: 1.21's tuff blocks, and a copy of 1.17's tuff when its owner (Caves &amp; Cliffs) is absent.
>
> <ul>
>   <li>Tuff stairs, slab and wall; polished tuff and its three shapes; chiseled tuff; tuff bricks and
>       their three shapes; chiseled tuff bricks.</li>
>   <li>Three sound types, as 1.21: tuff (tuff, its shapes, chiseled tuff), polished tuff (and its
>       shapes), tuff bricks (and theirs, and chiseled tuff bricks).</li>
>   <li>Crafting as 1.21.11; a 1.14 stonecutter derives its cuts from these recipes by itself.</li>
> </ul>

### `TuffGenerator`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tuff/TuffGenerator.java`

> Our tuff copy's generation, only registered when we register the copy: 1.17's {@code ore_tuff}, two
> blobs of up to 33 blocks per chunk, evenly between y 0 and 16, replacing stone (and granite, diorite
> and andesite, which are stone in 1.12.2), in the Overworld only, and in superflat only with {@code decoration}.

## com.canoestudio.retrofuturetrickytrials.tweaks

### `EnderPearlChunks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/EnderPearlChunks.java`

> 1.21.2's ender pearls: a pearl thrown by a player keeps the 3x3 chunks around it loaded and ticking, renewing the
> ticket when it moves into another chunk; a chunk it leaves stays loaded 40 ticks more (1.21.2's ticket timeout),
> and so do its last chunks after it lands. When its thrower logs out the pearl leaves with them, saved with the
> player, and comes back when they log in again.
>
> <p>1.12.2's chunk tickets are Forge's {@link ForgeChunkManager} ones, one per pearl; Forge keeps an entity ticking in
> a forced chunk. Tickets are never kept over a restart: pearls in flight are reloaded with their thrower or their
> chunk.

### `GameRuleTweaks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/GameRuleTweaks.java`

> The game rules 1.21.5 and 1.21.9 added, under the names they had then (Backport Core 1.6.0's {@code GameRuleNames}
> gives them 1.21.11's names too, and joins {@code allowFireTicksAwayFromPlayer} into
> {@code fire_spread_radius_around_player}):
> {@code tntExplodes}, {@code allowFireTicksAwayFromPlayer} (1.21.5), {@code allowEnteringNetherUsingPortals},
> {@code spawnMonsters}, {@code pvp}, {@code commandBlocksEnabled} and {@code spawnerBlocksEnabled} (1.21.9). Each is
> added to a world that lacks it, with vanilla's default; with the setting off they exist but do nothing.

### `Leads`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/Leads.java`

> 1.21.6's leads: sneak-using a mob ties the mobs you lead to it; shears cut every lead on a mob (its own and those it
> holds), on a fence knot, and from a dispenser; a lead snaps at 12 blocks between the two mobs' centers instead of 10,
> with its break sound; past 6 it pulls as 1.21.6's damped spring, turning the mob ({@link #creatureLeash}, patch P7);
> the rope is drawn twice as thick (P28); a rocket boost while gliding lets go of every lead.

### `MechanicsHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/MechanicsHooks.java`

> The calls the coremod's mechanics patches (P5-P14, docs/PATCHES.md) make. Each returns 1.12.2's value while its
> setting (or the stream) is off.

### `MoreTweaks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/MoreTweaks.java`

> The 2026-11-29 audit's smaller changes: wolves eating fish and rabbit stew (1.21.2, with P29), experience orbs
> bouncing (1.21.4, P30), iron sounds (1.21.5) and rockets boosting on blocks while gliding (1.21.6). The quieter
> pistons (1.21) are {@code tweaks.client.TweaksClient}'s.

### `PortalTravel`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/PortalTravel.java`

> 1.21's portal changes for things 1.12.2 keeps out of portals or strands on the far side:
> <ul>
>   <li>a mount or vehicle goes through a nether or end portal with its riders (1.12.2's portal blocks skip anything
>       ridden or riding); the vehicle travels first, as 1.12.2 moves it, then each rider follows to its new spot and
>       mounts it again, which is where 1.21's {@code Entity.teleportCrossDimension} puts them;</li>
>   <li>an ender pearl that went through a portal still teleports its thrower, now across dimensions (1.12.2's pearl
>       drops its thrower when it changes dimension and only teleports a thrower in its own world);</li>
>   <li>primed TNT goes through nether portals (1.12.2's TNT never runs the portal countdown) and, once through, cannot
>       break portal blocks;</li>
>   <li>the cooldowns of 1.21.2 ({@link #cooldown}, patch P5).</li>
> </ul>

### `Saddles`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/Saddles.java`

> 1.21.6's saddle and horse changes, the 1.21.5 saddle Thorns, and the witch's redstone of 1.21:
> <ul>
>   <li>the saddle recipe (3 leather around an iron ingot) and the lead's (5 string, no slimeball);</li>
>   <li>1-5 leather where dungeon, desert and jungle temple and stronghold corridor chests had a saddle;</li>
>   <li>shears take off a mob's horse armor or carpet, else its saddle, when nobody rides it and the player is not
>       sneaking (leads first: see {@link Leads});</li>
>   <li>horses, donkeys and mules eat carrots exactly as apples;</li>
>   <li>Thorns on a horse's saddle hurts its attackers;</li>
>   <li>witches always drop 4-8 redstone in a pool of its own (Looting adds 0-1), no longer one of their 1-3 rolls.</li>
> </ul>

### `SmallChanges`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/SmallChanges.java`

> 1.21.2-1.21.11's smaller changes to things 1.12.2 has, under the tweaks' master switch:
> <ul>
> <li><b>Peaceful saturation</b> ({@code ServerPlayer.tickRegeneration}): with {@code naturalRegeneration} on, Peaceful
> also gives one saturation a second, up to 20, besides 1.12.2's health and food.</li>
> <li><b>Redstone lamps on maps</b>: {@code MapColor.TERRACOTTA_ORANGE} (1.12.2: none, they were invisible).</li>
> <li><b>Blindness stops sprinting</b> (1.21.4).</li>
> <li><b>Bats</b> spawn at any depth below the surface when dark, with no Halloween boost (1.21.2, 1.21.11).</li>
> </ul>

### `SmallTweaks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/SmallTweaks.java`

> Stream 25's smaller changes that need no patch: axe and shield (1.21), panic (1.21, 1.21.11), no spawn
> invulnerability and Water Breathing refilling air (1.21.4), elytra and climbables (1.21.5, 1.21.11), tool-free drops
> (1.21.4), head names (1.21.9), and the splash point P12 reads.

### `SpawnChunks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/SpawnChunks.java`

> 1.21.9 removed spawn chunks: nothing around the world spawn stays loaded for its own sake, and no area is prepared
> when the server starts.
>
> <p>Trails &amp; Tales Backport already patches the same two places for 1.20.5's radius of 2 (its patch P10) and keeps
> one value, {@code mechanics.SpawnChunks.radius}, for this mod to set: with it installed, {@link #postInit} sets that
> radius to 0 and this mod's own patch P15 stands aside (the coremod looks for its class), so the two never patch the
> same sites. Without it, P15 makes {@code World.isSpawnChunk} and {@code MinecraftServer.initialWorldChunkLoad} ask
> this class.

### `Tweaks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/Tweaks.java`

> Stream 25's shared bits: whether a change is on (the stream's switch and the change's own), and the few private
> vanilla fields and methods the changes reach, looked up once by their MCP (dev) or SRG (release) names.

### `TweaksHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/TweaksHooks.java`

> Hooks the coremod's tweaks patches call (docs/PATCHES.md). Each keeps 1.12.2's behavior while {@code tweaks} is off.

## com.canoestudio.retrofuturetrickytrials.tweaks.client

### `TweaksClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/client/TweaksClient.java`

> The client half of stream 25: gliding ends sprinting (1.21.4's {@code LocalPlayer.aiStep}), and quieter pistons
> (1.21's {@code sounds.json}: {@code attenuation_distance} 8 on {@code block.piston.extend} and {@code contract}).

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ModConfig.java`

- **L859-L859** [Javadoc] → `public static final class EventHandler`
  > Saves edits made in the in-game config screen.

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturetrickytrials/PatchCheck.java`

- **L11-L11** [Javadoc] → `private static final String[] COMMON`
  > Targets on both sides, by patch.
- **L38-L38** [Javadoc] → `private static final String[] CLIENT`
  > Client-only targets.
- **L46-L46** [Javadoc] → `private static final String[] OPTIONAL`
  > Targets in another mod, checked only when that mod is installed.
- **L54-L54** [Javadoc] → `public static List<String> targets(boolean client)`
  > Every vanilla class a transformer of this mod patches on the given side.
- **L63-L63** [Javadoc] → `public static List<String> optionalTargets()`
  > The other mods' patched classes; absent ones are skipped.
- **L68-L68** [Javadoc] → `static void runIfAsked()`
  > Runs the check when the property asks for it (Core's {@code PatchCheck.verifyPatchedClasses}).

### `RetroFutureTrickyTrials`

`src/main/java/com/canoestudio/retrofuturetrickytrials/RetroFutureTrickyTrials.java`

- **L26-L26** [Javadoc] → `public static final String MOD_NAME`
  > From gradle.properties' mod_name, the one place the (not yet final) display name is written.
- **L32-L35** [Javadoc] → `public static final BiomeWeights BIOME_WEIGHTS`
  > How often each of this mod's biomes generates: its lines in Backport Core's one {@code biomes.weights} list
  > (Core 1.6.0), set on Core's Biome Weights page. Core read this mod's own list, from before, across once.
- **L124-L124** [Javadoc] → `public void loadComplete(net.minecraftforge.fml.common.event.FMLLoadCompleteEvent event)`
  > Other mods' own registries are filled by now (LittleMaidReengaged's mode triggers).
- **L134-L134** [Javadoc] → `public void serverAboutToStart(net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent event)`
  > Reads a pack's trial files and chamber rules again and reports their problems (docs/TRIAL_CHAMBERS_MODPACKS.md).
- **L142-L146** [Javadoc] → `public void serverStarted(FMLServerStartedEvent event)`
  > Starts the headless self-test when a test build asks for one ({@code -Pselftest=<stream>}).
  >
  > <p>Reached by name, so a release jar - which has no test classes - never links against them.

### `AnimalData`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/AnimalData.java`

- **L40-L40** [Javadoc] → `public static AnimalData of(@Nullable Entity entity)`
  > @return the entity's data, or null for an entity that has none (or before the capability exists)

### `AnimalsContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/AnimalsContent.java`

- **L58-L58** [Javadoc] → `public static Item egg(FarmVariant v)`
  > @return the egg a chicken of this variant lays, or null for temperate (1.12.2's egg) or without the eggs
- **L64-L64** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.
- **L72-L72** [Javadoc] → `public static void init()`
  > From the mod's init: the dispenser throws the eggs, as it throws 1.12.2's.
- **L110-L113** [Javadoc] → `public static void registerRecipes(RegistryEvent.Register<IRecipe> event)`
  > 1.21.5's cake and pumpkin pie take {@code #eggs}. 1.12.2's recipes take its egg; ours are the same recipes with
  > a blue or brown egg in its place.
- **L146-L151** [Javadoc] → `private static Entity eggParent`
  > A spawn egg used on an animal of its own kind: 1.21.5's {@code AgeableMob.mobInteract} breeds it with itself
  > ({@code getBreedOffspring(level, this)}), so the baby has the animal's variant. 1.12.2 makes that baby with
  > {@code createChild} and fires no {@link BabyEntitySpawnEvent}, so the animal is remembered here, before it
  > handles the click, and the baby that joins the world in that click takes its variant.
- **L191-L195** [Javadoc] → `public static void livingUpdate(LivingEvent.LivingUpdateEvent event)`
  > 1.21.5's {@code gameplay/chicken_lay}: a warm chicken lays a brown egg and a cold one a blue egg. 1.12.2's
  > chicken lays when its timer runs out on its living update, which comes after this event in the same tick: a
  > warm or cold chicken about to lay lays ours and restarts the timer, so 1.12.2's never lays.

### `AnimalsHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/AnimalsHooks.java`

- **L17-L17** [Javadoc] → `public static void initialSpawn(EntityLiving entity)`
  > P16, before {@code EntityLiving.onInitialSpawn} returns.
- **L24-L24** [Javadoc] → `public static void sheepSpawn(EntitySheep sheep)`
  > P17, before {@code EntitySheep.onInitialSpawn} returns (after 1.12.2 has picked its color).
- **L29-L29** [Javadoc] → `public static void read(EntityAnimal animal, NBTTagCompound tag)`
  > P18, at the head of {@code EntityAnimal.readEntityFromNBT}.
- **L36-L36** [Javadoc] → `public static void write(EntityAnimal animal, NBTTagCompound tag)`
  > P18, at the head of {@code EntityAnimal.writeEntityToNBT}.
- **L43-L43** [Javadoc] → `public static SoundEvent wolfSound(SoundEvent sound, EntityWolf wolf)`
  > P19, on what {@code EntityWolf.getAmbientSound}, {@code getHurtSound} and {@code getDeathSound} return.

### `EntityColoredEgg`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/EntityColoredEgg.java`

- **L50-L50** [Javadoc] → `public Item item()`
  > @return this egg's item, for the particles and the renderer; null if the eggs are not registered
- **L79-L79** [Javadoc] → `int hatch()`
  > @return how many chicks hatched (0, 1 or 4)

### `FarmAnimals`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/FarmAnimals.java`

- **L22-L22** [Javadoc] → `public final class FarmAnimals`
  > The variants' rules: which animals have one, picking by biome, saving, breeding, syncing, sheep colors.
- **L30-L30** [Javadoc] → `static boolean carries(Entity e)`
  > @return true for the entities that carry {@link AnimalData}: cows (not mooshrooms), pigs, chickens, wolves
- **L36-L36** [Javadoc] → `public static Kind kindOf(Entity e)`
  > @return the kind of farm animal, whatever its switch says, or null
- **L54-L54** [Javadoc] → `public static boolean on(Kind kind)`
  > @return whether this kind's variants are switched on
- **L74-L74** [Javadoc] → `public static void setVariant(Entity e, FarmVariant v)`
  > Sets an animal's variant; on a server, every player tracking it is told.
- **L99-L99** [Javadoc] → `static void initialSpawn(Entity e)`
  > 1.21.5's {@code finalizeSpawn}: the variant of the biome at the animal's block, and a wolf's random voice.
- **L113-L113** [Javadoc] → `static void read(Entity e, NBTTagCompound tag)`
  > Vanilla's {@code VariantUtils.readVariant} and the wolf's {@code sound_variant}: an unknown id changes nothing.
- **L146-L146** [Javadoc] → `static void bred(Entity a, Entity b, Entity child, Random rand)`
  > 1.21.5's {@code getBreedOffspring}: the baby takes either parent's variant, evenly; a puppy gets a random voice.
- **L157-L157** [Javadoc] → `static void sheepSpawn(EntitySheep sheep)`
  > 1.21.5's {@code SheepColorSpawnRules}, for warm and cold biomes; temperate is 1.12.2's own (the same weights).
- **L168-L168** [Javadoc] → `public static EnumDyeColor sheepColor(FarmVariant climate, Random rand)`
  > Weights out of 100: three singles of 5, one of 3, and 82 for the common color (1 in 500 of those pink).

### `FarmVariant`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/FarmVariant.java`

- **L17-L17** [Javadoc] → `public final ResourceLocation id`
  > As vanilla saves it: {@code minecraft:temperate}.
- **L32-L32** [Javadoc] → `public static FarmVariant byId(String id)`
  > @return the variant a saved id names ({@code minecraft:cold}, or {@code cold}), or null for anything else
- **L44-L44** [Javadoc] → `static final Set<String> WARM_PATHS`
  > 1.21.11's {@code #spawns_warm_variant_farm_animals}, by path, with 1.12.2's names for the same biomes.
- **L62-L62** [Javadoc] → `static final Set<String> COLD_PATHS`
  > 1.21.11's {@code #spawns_cold_variant_farm_animals}, by path, with 1.12.2's names for the same biomes.
- **L80-L80** [Javadoc] → `public static FarmVariant forBiome(@Nullable Biome biome)`
  > @return the variant 1.21.5 spawns in this biome

### `WolfVoice`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/WolfVoice.java`

- **L21-L21** [Javadoc] → `static final String[] KINDS`
  > The six kinds of sound a voice has, in 1.21.5's order.
- **L26-L26** [Javadoc] → `private SoundEvent[] sounds`
  > ambient, death, growl, hurt, pant, whine; null until {@link #registerSounds}.
- **L51-L51** [Javadoc] → `public static WolfVoice random(Random rand)`
  > 1.21.5's {@code pickRandomSoundVariant}: any of the seven, evenly.
- **L56-L56** [Javadoc] → `public String event(String kind)`
  > @return the sound event name of one of this voice's kinds, such as {@code entity.wolf_puglin.growl}
- **L61-L61** [Javadoc] → `static void registerSounds()`
  > Makes our 36 events (classic uses 1.12.2's). From the stream's pre-init.
- **L77-L80** [Javadoc] → `public SoundEvent swap(SoundEvent classic)`
  > @return this voice's sound for one of 1.12.2's wolf sounds (ambient, death, growl, hurt, pant, whine), or the
  > sound itself when it is none of those (shake, step) or the sounds are not made

### `AnimalsClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/client/AnimalsClient.java`

- **L26-L26** [Javadoc] → `public final class AnimalsClient`
  > The animals stream's renderers, called from the mod's pre-init on a client only, and the variant packet's end.
- **L55-L55** [Javadoc] → `static final String BETTER_ANIMALS`
  > Better Animal Models (Cyber's), which replaces the cow, pig and chicken renderers at the model registry event.
- **L58-L63** [Javadoc] → `static final class Adopter`
  > On the first client tick, once the render manager holds every mod's renderers: puts this mod's variant renderers
  > back over Better Animal Models' and hands them its renderers for the temperate animal. Better Animal Models
  > registers after this mod's pre-init, so its renderers win and draw every variant with its one texture; its
  > models (128x64, its own parts) cannot take 1.21.5's textures, so the warm and cold animals keep 1.21.5's models.
- **L107-L107** [Javadoc] → `public static void schedule(final int entityId, final byte variant)`
  > From packet 80, on the network thread: sets the variant on the client's entity on the main thread.

### `FarmRenderers`

`src/main/java/com/canoestudio/retrofuturetrickytrials/animals/client/FarmRenderers.java`

- **L44-L44** [Javadoc] → `Render<EntityCow> temperate`
  > Another mod's renderer for the temperate cow ({@link AnimalsClient#adoptReplacements}), or null.
- **L76-L76** [Javadoc] → `Render<EntityPig> temperate`
  > Another mod's renderer for the temperate pig ({@link AnimalsClient#adoptReplacements}), or null.
- **L109-L109** [Javadoc] → `Render<EntityChicken> temperate`
  > Another mod's renderer for the temperate chicken ({@link AnimalsClient#adoptReplacements}), or null.
- **L138-L138** [Javadoc] → `static final class Egg extends RenderSnowball<EntityColoredEgg>`
  > The thrown blue or brown egg, drawn as its item, as 1.12.2 draws its egg.

### `ChamberSpawnerEvent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/ChamberSpawnerEvent.java`

- **L38-L38** [Javadoc] → `public long getChamber()`
  > @return the chamber's start chunk, packed as {@code ChunkPos.asLong}: the same for every spawner of one chamber
- **L43-L43** [Javadoc] → `public String getTemplateConfig()`
  > @return the normal config the chamber's template named, before any rule: {@code minecraft:trial_chamber/melee/zombie/normal}
- **L64-L64** [Javadoc] → `public int getTargetCooldownLength()`
  > @return ticks the spawner rests after a trial; 36000 (30 minutes) in vanilla
- **L73-L73** [Javadoc] → `public int getRequiredPlayerRange()`
  > @return blocks within which the spawner sees players; 14 in vanilla, 1 to 128

### `ChamberVaultEvent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/ChamberVaultEvent.java`

- **L34-L34** [Javadoc] → `public long getChamber()`
  > @return the chamber's start chunk, packed as {@code ChunkPos.asLong}
- **L39-L39** [Javadoc] → `public boolean isOminous()`
  > @return true for the ominous vault
- **L44-L44** [Javadoc] → `public String getLootTable()`
  > @return the loot table it gives: a 1.21 file's name, or any 1.12.2 loot table
- **L53-L53** [Javadoc] → `public ItemStack getKeyItem()`
  > @return the key it takes (its count is how many one unlock uses)

### `TrialChambersApi`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/TrialChambersApi.java`

- **L18-L23** [Javadoc] → `public static void registerSpawnerConfig(ResourceLocation id, JsonObject json)`
  > A trial spawner config, as a {@code trial_spawner} file (1.21.2's format: {@code spawn_potentials},
  > {@code total_mobs}, {@code loot_tables_to_eject} and the rest).
  >
  > @param id its name, for example {@code mymod:trial_chamber/knight/normal}
- **L28-L28** [Javadoc] → `public static void registerLootTable(ResourceLocation id, JsonObject json)`
  > A loot table in 1.21's format, for a config's equipment, its ejected rewards, or a vault.
- **L33-L38** [Javadoc] → `public static void addChamberRules(String source, JsonObject rules)`
  > Rules in {@code chambers.json}'s format ({@code "spawners"} and {@code "vaults"}), checked at each server start
  > after the pack's own.
  >
  > @param source who gave them, for log lines: your mod id
- **L43-L43** [Javadoc] → `public static boolean hasSpawnerConfig(String id)`
  > @return true when a spawner config of that name exists (a pack's, a mod's or vanilla's) and reads
- **L48-L48** [Javadoc] → `public static List<String> problems()`
  > @return the problems the last server start found in the packs' files and the rules

### `TrialSpawnerMobEvent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/TrialSpawnerMobEvent.java`

- **L37-L37** [Javadoc] → `public Entity getEntity()`
  > @return the mob, not yet in the world
- **L42-L42** [Javadoc] → `public boolean isOminous()`
  > @return true when the spawner is ominous (its ominous config is the one spawning)
- **L47-L47** [Javadoc] → `public String getConfig()`
  > @return the name of the config spawning, such as {@code minecraft:trial_chamber/melee/zombie/normal}; null for an inline one

### `VaultRewardEvent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/api/VaultRewardEvent.java`

- **L45-L45** [Javadoc] → `public String getLootTable()`
  > @return the loot table rolled
- **L50-L50** [Javadoc] → `public List<ItemStack> getItems()`
  > @return the items to eject, a list you may change

### `AnimalsTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/AnimalsTransformer.java`

- **L24-L24** [Javadoc] → `public static final Set<String> APPLIED`
  > The patches applied so far ("P16", ...); the self-test reads it.
- **L68-L68** [Javadoc] → `private static boolean beforeReturns(ClassNode node, String mcp, String srg, String desc, String hook, String hookDesc)`
  > Before every ARETURN of the method: {@code aload 0; invokestatic hook}.

### `CactusFlowerTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/CactusFlowerTransformer.java`

- **L18-L18** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `DeadBushSoilTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/DeadBushSoilTransformer.java`

- **L17-L17** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `DesertSoundsTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/DesertSoundsTransformer.java`

- **L20-L20** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched.

### `DoorWaterTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/DoorWaterTransformer.java`

- **L20-L20** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.
- **L39-L43** [Javadoc] → `private static boolean patch(MethodNode m)`
  > Finds {@code ALOAD state; getBlock; INSTANCEOF BlockDoor; IFNE branch}, and at the branch
  > {@code ICONST_1; IRETURN}; puts {@code ALOAD state; INVOKESTATIC DoorWater.displaced} in place of the
  > {@code ICONST_1}. The state's local is live at the branch (javac's frame there keeps it), so no frame changes.
- **L71-L71** [Javadoc] → `private static AbstractInsnNode next(AbstractInsnNode insn)`
  > The next real instruction (not a label, line number or frame).

### `MechanicsTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/MechanicsTransformer.java`

- **L33-L33** [Javadoc] → `public static final Set<String> APPLIED`
  > The patches applied so far ("P5", ...); the self-test reads it.
- **L78-L78** [Javadoc] → `boolean apply(ClassNode node)`
  > @return false when the site was not found
- **L98-L101** [Javadoc] → `static boolean trailsAndTales()`
  > Trails &amp; Tales Backport patches the spawn chunk sites itself (its P10) and exposes the radius this mod sets;
  > its coremod jar is on the class path before any game class loads.
- **L117-L117** [Javadoc] → `private static boolean portalCooldown(ClassNode node)`
  > {@code Entity.getPortalCooldown}'s {@code 300} becomes {@code PortalTravel.cooldown(this)}.
- **L138-L141** [Javadoc] → `private static boolean knockback(ClassNode node)`
  > In {@code EntityLivingBase.attackEntityFrom}, before {@code if (attacker != null) { ... knockBack(...) } else {
  > ... }}: {@code if (MechanicsHooks.projectileKnockback(this, source, attacker)) goto <after the if-else>}.
- **L193-L197** [Javadoc] → `private static boolean leashSnap(ClassNode node)`
  > {@code EntityCreature.updateLeashedState}'s two {@code 10.0F} become {@code Leads.snapDistance()}, and right after
  > its {@code super.updateLeashedState()}: {@code if (Leads.creatureLeash(this)) return;} (1.21.6's lead physics). The
  > jump's target carries {@code F_SAME}: nothing but {@code this} is on the frame there, as at the head.
- **L232-L232** [Javadoc] → `private static boolean ropeWidth(ClassNode node)`
  > {@code RenderLiving.renderLeash}'s rope width {@code 0.025D} (every one) becomes {@code Leads.ropeWidth()}.
- **L250-L250** [Javadoc] → `private static boolean wolfFood(ClassNode node)`
  > Head of {@code EntityWolf.isBreedingItem}: {@code if (MoreTweaks.wolfBreedingItem(stack)) return true;}.
- **L268-L271** [Javadoc] → `private static boolean orbBounce(ClassNode node)`
  > {@code EntityXPOrb.onUpdate}: its one {@code this.move(type, x, y, z)} becomes {@code MoreTweaks.orbMove(this, type,
  > x, y, z)} (the same stack), and before its return {@code MoreTweaks.orbLanded(this)}.
- **L297-L300** [Javadoc] → `private static boolean doors(ClassNode node)`
  > {@code ItemDoor.placeDoor}'s four {@code world.getBlockState(p).getBlock() == door}: after each {@code getBlock()}
  > that is compared with the {@code door} parameter, {@code MechanicsHooks.doorMatch(found, door)}.
- **L333-L333** [Javadoc] → `private static boolean fire(ClassNode node)`
  > Head of {@code BlockFire.updateTick}: {@code if (MechanicsHooks.fireIdle(this, world, pos, rand)) return;}
- **L354-L358** [Javadoc] → `private static boolean protection(ClassNode node)`
  > Heads of {@code EnchantmentProtection.getFireTimeForEntity} and {@code getBlastDamageReduction}:
  > {@code if (MechanicsHooks.protectionStacks()) return MechanicsHooks.fireTime(living, ticks)} (and
  > {@code blastKnockback}).
- **L386-L386** [Javadoc] → `private static boolean crystal(ClassNode node)`
  > Head of {@code EntityEnderCrystal.attackEntityFrom}: {@code if (MechanicsHooks.crystalIgnores(source)) return false;}
- **L403-L403** [Javadoc] → `private static boolean splash(ClassNode node)`
  > {@code EntityPotion.applySplash}'s {@code this.getDistanceSq(entity)} becomes {@code MechanicsHooks.splashDistanceSq(this, entity)}.
- **L422-L422** [Javadoc] → `private static boolean map(ClassNode node)`
  > Before each return of {@code MapData.updateVisiblePlayers}: {@code MechanicsHooks.hideMapMarkers(this, player)}.
- **L446-L446** [Javadoc] → `private static boolean platform(ClassNode node)`
  > {@code Teleporter.placeInPortal}'s {@code world.setBlockState(pos, state)} become {@code MechanicsHooks.platformBlock(world, pos, state)}.
- **L466-L466** [Javadoc] → `private static boolean spawnChunk(ClassNode node)`
  > {@code World.isSpawnChunk(x, z)}'s body becomes {@code return SpawnChunks.isSpawnChunk(this, x, z);}.
- **L485-L485** [Javadoc] → `private static boolean spawnArea(ClassNode node)`
  > {@code MinecraftServer.initialWorldChunkLoad}'s 192, -192 and 625 become {@code SpawnChunks}' sizes.

### `MobArmorTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/MobArmorTransformer.java`

- **L18-L18** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `PaintingItemTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/PaintingItemTransformer.java`

- **L28-L28** [Javadoc] → `public static volatile boolean appliedSubItems`
  > Set once each class has been patched; the self-test reads them.

### `RetroFutureTrickyTrialsPlugin`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/RetroFutureTrickyTrialsPlugin.java`

- **L19-L19** [Javadoc] → `static final String FLORA_HOOKS`
  > Hooks of the spring plants stream.

### `SpearTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/SpearTransformer.java`

- **L22-L22** [Javadoc] → `public static volatile boolean zombie`
  > Set once each class has been patched; the self-test reads them.
- **L86-L86** [Javadoc] → `private static byte[] zombieModel(String target, byte[] bytes)`
  > P21's zombie part: {@code SpearModelHooks.zombieArms(this)} before every return (only {@code this}, no frames).
- **L104-L108** [Javadoc] → `private static byte[] heldItem(String target, byte[] bytes)`
  > P21's item part: in {@code LayerHeldItem.renderHeldItem}, before {@code Minecraft.getMinecraft()} fetches the item
  > renderer for the draw, {@code SpearModelHooks.heldItem(entity, stack, transformType)}. Locals 1-3 are read by the
  > draw right after, so they are live there; the side (local 4) is not, so the hook takes the transform type.

### `StrafeSpeedTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/StrafeSpeedTransformer.java`

- **L20-L20** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.

### `ZombieHorseTransformer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/asm/ZombieHorseTransformer.java`

- **L26-L26** [Javadoc] → `public static volatile boolean applied`
  > Set once the class has been patched; the self-test reads it.
- **L83-L86** [Javadoc] → `private static MethodNode initialSpawn(boolean dev)`
  > {@code int age = this.getGrowingAge(); IEntityLivingData r = super.onInitialSpawn(difficulty, data);
  > return MountsHooks.zombieHorseInitialSpawn(this, age, r);} (straight-line, so no frames).
- **L108-L108** [Javadoc] → `private static MethodNode simple(int access, String name, String desc, String hook, String hookDesc, int load)`
  > {@code return MountsHooks.hook(<local load or nothing>);}

### `BoggedContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/BoggedContent.java`

- **L30-L30** [Javadoc] → `public static final int EGG_PRIMARY`
  > 1.21's spawn egg colors.
- **L73-L73** [Javadoc] → `public static void postInit()`
  > From post-init, once every mod's biomes exist.
- **L89-L89** [Javadoc] → `public static List<Biome> swamps()`
  > Vanilla's swamp and swamp hills, and Wild Update's mangrove swamp when it is installed.

### `EntityBogged`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/EntityBogged.java`

- **L93-L93** [Javadoc] → `public List<ItemStack> onSheared(ItemStack item, IBlockAccess world, BlockPos pos, int fortune)`
  > 1.21's {@code shearing/bogged}: two rolls, each a brown or a red mushroom.

### `BoggedClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/client/BoggedClient.java`

- **L8-L8** [Javadoc] → `public final class BoggedClient`
  > The bogged stream's renderer; called from the mod's pre-init on a client only.

### `ModelBogged`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/client/ModelBogged.java`

- **L28-L28** [Javadoc] → `private ModelRenderer plane(int u, int v, float top, float x, float y, float z, float rx, float ry, float rz)`
  > One 6x4 flat mushroom: a box with no depth, placed and turned.

### `RenderBogged`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bogged/client/RenderBogged.java`

- **L14-L14** [Javadoc] → `public final class RenderBogged extends RenderBiped<EntityBogged>`
  > The bogged: skeleton armor and held items, its own texture, and the mossy overlay over the body.
- **L42-L42** [Javadoc] → `private final class Overlay implements LayerRenderer<EntityBogged>`
  > As the stray's clothing layer: a slightly larger skeleton in the overlay texture.

### `BreezeAI`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/BreezeAI.java`

- **L28-L28** [Javadoc] → `public static final int SHOOT_CHARGE_TICKS`
  > {@code Shoot}: 15 ticks charging, the shot, 4 ticks recovering (its maximum duration); 10 ticks of cooldown.
- **L33-L33** [Javadoc] → `public static final int JUMP_INHALE_TICKS`
  > {@code LongJump}.
- **L41-L41** [Javadoc] → `public static final int SHOOT_WINDOW_AFTER_JUMP`
  > {@code BREEZE_SHOOT} after landing and after a slide.
- **L44-L44** [Javadoc] → `public static final double SHOOT_RANGE_SQ`
  > {@code Shoot.isTargetWithinRange}: under 16 blocks.
- **L46-L46** [Javadoc] → `public static final double GRAVITY`
  > Living entities' gravity, {@code LivingEntity.getGravity}.
- **L52-L56** [Javadoc] → `static int ttl(int ticks)`
  > A timer for a memory set with this expiry: {@code Brain.forgetOutdatedMemories} erases an expired memory before it
  > counts the others down, so one set for n ticks is still there n ticks later. The breeze counts down first, so
  > one more.
- **L61-L61** [Javadoc] → `static final class Fight extends EntityAIBase`
  > The FIGHT activity. Runs while the breeze has a target (and until a jump lands), holding movement and looking.
- **L64-L64** [Javadoc] → `private int shootTicks`
  > Ticks the running behavior has run, for {@code Behavior}'s maximum durations; -1 when not running.
- **L280-L280** [Javadoc] → `static boolean canJump(EntityBreeze b)`
  > {@code LongJump.canRun}; sets the jump target when it says yes.
- **L315-L315** [Javadoc] → `static boolean canJumpFromCurrentPosition(EntityBreeze b)`
  > Four blocks of air (or water) above the breeze's block.
- **L327-L327** [Javadoc] → `static boolean isDangerous(IBlockState state)`
  > {@code EntityType.isBlockDangerous} for a mob that fire hurts.
- **L333-L333** [Javadoc] → `static Vec3d randomPointBehindTarget(EntityLivingBase target, Random random)`
  > {@code BreezeUtil.randomPointBehindTarget}: 4-8 blocks behind where the target's head faces.
- **L340-L340** [Javadoc] → `static Vec3d randomPointInMiddleCircle(EntityBreeze b, EntityLivingBase target)`
  > {@code Slide.randomPointInMiddleCircle}.
- **L348-L348** [Javadoc] → `static boolean hasLineOfSight(EntityBreeze b, Vec3d to)`
  > {@code BreezeUtil.hasLineOfSight}: from the breeze's feet, within 50 blocks.
- **L358-L358** [Javadoc] → `static BlockPos snapToSurface(EntityBreeze b, Vec3d p)`
  > {@code LongJump.snapToSurface}: down 10 blocks to a surface, else up 10; the block above where it hits.
- **L369-L369** [Javadoc] → `static Vec3d optimalJumpVector(EntityBreeze b, Random random, Vec3d to)`
  > {@code LongJump.calculateOptimalJumpVector}: the first of the shuffled angles that reaches the spot.
- **L388-L388** [Javadoc] → `public static Vec3d jumpVectorForAngle(Vec3d from, Vec3d to, float maxVelocity, int angleDegrees)`
  > {@code LongJumpUtil.calculateJumpVectorForAngle} without the path check (the breeze does not ask for one).

### `BreezeContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/BreezeContent.java`

- **L30-L30** [Javadoc] → `public static final int EGG_PRIMARY`
  > 1.21's spawn egg colors.
- **L34-L34** [Javadoc] → `static final String[] SOUNDS`
  > Every sound this stream plays; made before the sound registry event so all are registered.

### `BreezeEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/BreezeEvents.java`

- **L47-L47** [Javadoc] → `static void reverse(Entity projectile)`
  > Back the way it came, at half speed, out of the breeze.
- **L65-L65** [Javadoc] → `static boolean calm(Entity entity)`
  > 1.21's no_anger_from_wind_charge list.

### `EntityAbstractWindCharge`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/EntityAbstractWindCharge.java`

- **L31-L31** [Javadoc] → `protected abstract WindBurst.Settings burst()`
  > The burst this charge sets off.
- **L77-L77** [Javadoc] → `public void burstHere(double x, double y, double z)`
  > Bursts at a point and is gone.
- **L83-L83** [Javadoc] → `public DamageSource damageSource()`
  > 1.21's {@code wind_charge} damage type: message "mob", a projectile.

### `EntityBreeze`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/EntityBreeze.java`

- **L33-L33** [Javadoc] → `public enum Pose`
  > What the model shows: idle, inhaling, shooting, jumping, sliding.
- **L44-L45** [Javadoc] → `int shootWindow`
  > 1.21's breeze memories, in ticks left: BREEZE_SHOOT, _SHOOT_COOLDOWN, _SHOOT_CHARGING, _SHOOT_RECOVERING,
  > _JUMP_COOLDOWN, _JUMP_INHALING.
- **L52-L52** [Javadoc] → `BlockPos jumpTarget`
  > BREEZE_JUMP_TARGET.
- **L54-L54** [Javadoc] → `boolean discardFriction`
  > {@code LivingEntity.discardFriction}: set for the flight of a long jump.
- **L56-L56** [Javadoc] → `public int jumps`
  > Long jumps made, for the self-test.
- **L59-L59** [Javadoc] → `public boolean discardsFriction()`
  > @return true while a long jump's flight ignores drag
- **L120-L123** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > 1.21's {@code travelInAir} with {@code discardFriction}: the movement, then gravity, and no drag at all, so a
  > long jump flies the arc {@code LongJumpUtil} aimed. Anything else is 1.12.2's own travel.
- **L144-L144** [Javadoc] → `boolean withinInnerCircle(net.minecraft.util.math.Vec3d p)`
  > {@code withinInnerCircleRange}: within 4 blocks across and 10 up or down of the breeze's block's center.
- **L153-L153** [Javadoc] → `void faceTowards(double x, double z)`
  > Turns body and head to face a point, as {@code lookAt(EYES, ...)} for a jump's direction.
- **L160-L160** [Javadoc] → `boolean hasTarget()`
  > @return true if a living target is set and alive
- **L166-L166** [Javadoc] → `boolean isSafeLanding(BlockPos feet)`
  > @return true if a breeze can land at this spot: solid ground, two free blocks, nothing that burns
- **L228-L228** [Javadoc] → `float yawTo(double x, double z)`
  > @return the breeze's yaw toward a point, degrees

### `ItemWindCharge`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/ItemWindCharge.java`

- **L15-L15** [Javadoc] → `public final class ItemWindCharge extends Item`
  > The wind charge item: thrown at 1.5 blocks a tick, half a second between throws, as 1.21.

### `BreezeClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/client/BreezeClient.java`

- **L10-L10** [Javadoc] → `public final class BreezeClient`
  > The breeze stream's renderers; called from the mod's pre-init on a client only.

### `ModelBreeze`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/client/ModelBreeze.java`

- **L55-L55** [Javadoc] → `void renderHead(float scale)`
  > The head alone, for the eyes layer.

### `ModelBreezeWind`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/client/ModelBreezeWind.java`

- **L7-L7** [Javadoc] → `public final class ModelBreezeWind extends ModelBase`
  > The breeze's tornado: three stacked layers on the 128x128 wind texture, each swaying its own way.

### `ModelWindCharge`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/client/ModelWindCharge.java`

- **L7-L7** [Javadoc] → `public final class ModelWindCharge extends ModelBase`
  > 1.21's wind charge: a small core inside a spinning ring of wind (64x32 texture).

### `RenderWindCharge`

`src/main/java/com/canoestudio/retrofuturetrickytrials/breeze/client/RenderWindCharge.java`

- **L11-L11** [Javadoc] → `public final class RenderWindCharge extends Render<EntityAbstractWindCharge>`
  > Both wind charges: the spinning model, translucent, its texture drifting as it flies.

### `BundleClickMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleClickMessage.java`

- **L39-L39** [Javadoc] → `public static boolean apply(EntityPlayerMP player, int windowId, int slot, boolean primary)`
  > Plays the click out on the player's open container. @return whether it was a bundle click there

### `BundleClicks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleClicks.java`

- **L10-L10** [Javadoc] → `public enum Outcome`
  > What a plain left or right click on a slot does.
- **L12-L12** [Javadoc] → `BUNDLE, /** An ordinary click on a bundle: its pick is cleared first (vanilla's`
  > A bundle click: played out here, the screen never sees it.
- **L14-L14** [Javadoc] → `UNSELECT, /** Nothing to do with bundles. */ NONE } private BundleClicks()`
  > An ordinary click on a bundle: its pick is cleared first (vanilla's {@code toggleSelectedItem(-1)}).
- **L16-L16** [Javadoc] → `NONE } private BundleClicks()`
  > Nothing to do with bundles.
- **L23-L23** [Javadoc] → `public static Outcome decide(ItemStack carried, ItemStack inSlot, boolean primary)`
  > @param primary left button (vanilla's {@code ClickAction.PRIMARY}), else right
- **L42-L46** [Javadoc] → `public static boolean dragPacks(ItemStack carried, Slot slot, EntityPlayer player)`
  > A right-button drag with a bundle on the cursor (with Mouse Tweaks, {@code BundleClient}): whether the
  > slot passed over is packed, as a left click on it would pack it. Empty slots and take-only slots
  > (crafting and furnace results) are passed over, as Mouse Tweaks passes over results with a stack.
- **L51-L55** [Javadoc] → `public static boolean click(Slot slot, boolean primary, EntityPlayer player)`
  > Plays out a click that {@link #decide} called {@link Outcome#BUNDLE}.
  >
  > @return whether it was one (false when the slot or cursor changed in between)

### `BundleContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleContent.java`

- **L49-L49** [Javadoc] → `public static final Map<String, ItemBundle> BUNDLES`
  > The plain bundle first, then the colors in vanilla's item order (white ... black).
- **L52-L52** [Javadoc] → `static final List<String> VILLAGE_CHESTS`
  > The village chests 1.21.5 adds a bundle to (Village &amp; Pillage's names).
- **L65-L65** [Javadoc] → `public static String colorName(EnumDyeColor color)`
  > 1.21's color name: 1.12.2's "silver" is light gray.
- **L70-L70** [Javadoc] → `static String dyeOre(EnumDyeColor color)`
  > The ore-dictionary name of a color's dye, as Forge registers it ({@code dyeLightGray}).
- **L130-L130** [Javadoc] → `static LootPool villageBundlePool()`
  > 1.21.11's pool: one roll, a bundle (weight 1) or nothing (weight 2).
- **L139-L139** [Javadoc] → `public static void containerClosed(PlayerContainerEvent.Close event)`
  > Clears every pick in a closing screen: the client clears its own, but its packet may come too late.
- **L170-L170** [Javadoc] → `public static int health(EntityItem item)`
  > @return an item entity's health (1.12.2 keeps it private), or 1 if it cannot be read
- **L182-L186** [Javadoc] → `public static void spill(World world, EntityItem entity)`
  > Vanilla's {@code BundleItem.onDestroyed} and {@code ItemUtils.onContainerDestroyed}: when a bundle item
  > dies of damage (its health at 0, unlike one picked up, merged, despawned or fallen out of the world),
  > every stack it held drops where it was.

### `BundleContents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleContents.java`

- **L24-L24** [Javadoc] → `static final Fraction BUNDLE_IN_BUNDLE_WEIGHT`
  > Vanilla's {@code BUNDLE_IN_BUNDLE_WEIGHT}: 4/64.
- **L34-L34** [Javadoc] → `public static List<ItemStack> items(ItemStack bundle)`
  > @return a copy of the stacks a bundle holds, newest first
- **L63-L63** [Javadoc] → `public static Fraction weightOfOne(ItemStack stack)`
  > Vanilla's {@code getWeight}: what one item of this stack weighs.
- **L71-L71** [Javadoc] → `private static boolean hasBees(ItemStack stack)`
  > A beehive or bee nest item with bees in it (1.15's {@code BlockEntityTag.Bees}, any mod's).
- **L77-L77** [Javadoc] → `public static boolean canItemBeInBundle(ItemStack stack)`
  > Vanilla's {@code canFitInsideContainerItems}: everything but shulker boxes.
- **L88-L88** [Javadoc] → `public static ItemStack selectedStack(ItemStack bundle)`
  > @return the stack the scroll wheel picked, or empty
- **L98-L98** [Javadoc] → `public static void toggleSelectedItem(ItemStack bundle, int index)`
  > Vanilla's {@code BundleItem.toggleSelectedItem}: picks this index, or clears the pick (-1, or the same).
- **L108-L108** [Javadoc] → `public static int numberOfItemsToShow(int size)`
  > Vanilla's {@code getNumberOfItemsToShow}: how many stacks the tooltip grid shows.
- **L116-L116** [Javadoc] → `public static int nextScrollWheelSelection(double amount, int current, int count)`
  > Vanilla's {@code ScrollWheelHandler.getNextScrollWheelSelection}: wheel up picks the stack before.
- **L129-L129** [Javadoc] → `public static int mulAndTruncate(Fraction fraction, int factor)`
  > Vanilla's {@code Mth.mulAndTruncate}.
- **L134-L134** [Javadoc] → `public static final class Mutable`
  > Vanilla's {@code BundleContents.Mutable}, read from and saved back to a bundle's NBT.
- **L171-L171** [Javadoc] → `public int tryInsert(ItemStack stack)`
  > Takes as much of the stack as fits (shrinking it). @return how many went in
- **L194-L194** [Javadoc] → `public int tryTransfer(Slot slot, EntityPlayer player)`
  > Takes what fits out of a slot, as the slot allows. @return how many went in
- **L209-L209** [Javadoc] → `public ItemStack removeOne()`
  > Takes out the picked stack, or the newest. @return it, or null when empty

### `BundleSelectMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleSelectMessage.java`

- **L40-L40** [Javadoc] → `public static void apply(EntityPlayerMP player, int windowId, int slot, int index)`
  > Vanilla's {@code AbstractContainerMenu.setSelectedBundleItemIndex}.

### `BundleSlots`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleSlots.java`

- **L8-L8** [Javadoc] → `final class BundleSlots`
  > 1.21's {@code Slot} helpers that 1.12.2's slots lack, in 1.12.2's slot calls.
- **L14-L14** [Javadoc] → `static boolean allowModification(Slot slot, EntityPlayer player)`
  > {@code Slot.allowModification}: the player may take from it and put its own item back.
- **L19-L19** [Javadoc] → `static ItemStack safeTake(Slot slot, int count, int max, EntityPlayer player)`
  > {@code Slot.safeTake}: up to {@code max} of {@code count}, the whole stack only from a take-only slot.
- **L38-L38** [Javadoc] → `static ItemStack safeInsert(Slot slot, ItemStack stack)`
  > {@code Slot.safeInsert}: puts what fits of the stack into the slot (shrinking it). @return the rest

### `BundleTooltipLines`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/BundleTooltipLines.java`

- **L7-L7** [Javadoc] → `public static final String MARKER`
  > In every placeholder line: two formatting codes no font draws or measures.
- **L9-L9** [Javadoc] → `public static final String PLACEHOLDER`
  > The marker and 24 spaces: 96 pixels in the default font, the grid's width.
- **L19-L19** [Javadoc] → `public static int firstPlaceholder(List<String> lines)`
  > @return the index of the first placeholder line, or -1

### `ItemBundle`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/ItemBundle.java`

- **L22-L22** [Javadoc] → `static final int FULL_BAR_COLOR`
  > Vanilla's {@code FULL_BAR_COLOR} and {@code BAR_COLOR} ({@code ARGB.colorFromFloat}, floored).
- **L28-L28** [Javadoc] → `public final EnumDyeColor color`
  > null for the plain bundle
- **L53-L53** [Javadoc] → `public void onUsingTick(ItemStack stack, EntityLivingBase entity, int count)`
  > {@code onUseTick}: the count is the ticks left, as vanilla's.
- **L66-L66** [Javadoc] → `public boolean canContinueUsing(ItemStack oldStack, ItemStack newStack)`
  > Dropping one stack changes the held bundle; vanilla keeps using it (it compares the item only).
- **L77-L80** [Javadoc] → `public static boolean dropContent(ItemStack bundle, EntityPlayer player)`
  > Takes out one stack and throws it the way a player drops an item. Both sides take it out (the client
  > hears its own sound and swings); only the server throws it and plays the emptying sound for everyone.
- **L108-L108** [Javadoc] → `public double getDurabilityForDisplay(ItemStack stack)`
  > Vanilla's bar width, {@code min(1 + 12 x weight, 13)}, as the share of 13 pixels 1.12.2 leaves off.

### `WorldListener`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/WorldListener.java`

- **L14-L14** [Javadoc] → `abstract class WorldListener implements IWorldEventListener`
  > A world event listener that does nothing; subclasses pick the events they want.

### `BundleClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/client/BundleClient.java`

- **L44-L44** [Javadoc] → `private final boolean[] swallowRelease`
  > Releases to swallow, per button, after a press played out as a bundle click.
- **L47-L47** [Javadoc] → `private final Set<Slot> dragged`
  > A right-button drag with a bundle on the cursor, taken from Mouse Tweaks: the slots already passed.
- **L154-L154** [Javadoc] → `private void play(GuiContainer gui, Slot slot, boolean primary, EntityPlayerSP player)`
  > Plays a bundle click out here and sends it to the server.
- **L164-L164** [Javadoc] → `private void drag(GuiContainer gui, Slot slot)`
  > Each frame of a right-button drag: packs the stack under the mouse, once per slot.
- **L189-L189** [Javadoc] → `private static boolean takesBundleClicks(GuiContainer gui, Slot slot)`
  > Every slot of a server-backed screen; in the creative screen, only the player's own inventory.
- **L214-L214** [Javadoc] → `private boolean scroll(GuiContainer gui, int wheel)`
  > Vanilla's {@code BundleMouseActions.onMouseScrolled}. @return whether the wheel was the bundle's
- **L238-L238** [Javadoc] → `private int onMouseScroll(double amount)`
  > Vanilla's {@code ScrollWheelHandler.onMouseScroll}, vertical only.
- **L249-L249** [Javadoc] → `private void select(GuiContainer gui, Slot slot, int index)`
  > Vanilla's {@code toggleSelectedBundleItem}: picks here and tells the server.
- **L259-L259** [Javadoc] → `private void unselect(GuiContainer gui, Slot slot)`
  > Clears a pick, if there is one.

### `BundleModels`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/client/BundleModels.java`

- **L36-L36** [Javadoc] → `private static final Map<Item, Open> OPEN`
  > item -> its open model, filled when models bake
- **L46-L46** [Javadoc] → `static void wrap(IRegistry<ModelResourceLocation, IBakedModel> registry, Item item, String name)`
  > Wraps one bundle's baked model; leaves it alone if any of its three models is missing.
- **L60-L60** [Javadoc] → `private abstract static class Wrapper implements IBakedModel`
  > Delegates everything to a model.
- **L95-L95** [Javadoc] → `static final class Closed extends Wrapper`
  > The closed bundle, whose overrides open it while a stack is picked.
- **L129-L129** [Javadoc] → `static final class Open extends Wrapper`
  > The open bundle: drawn by {@link Renderer} in the GUI, the closed bundle anywhere else.
- **L164-L164** [Javadoc] → `static final class Renderer extends TileEntityItemStackRenderer`
  > Draws an open bundle in the GUI: back, the picked item, front.

### `BundleTooltip`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/client/BundleTooltip.java`

- **L49-L49** [Javadoc] → `static void addPlaceholders(ItemStack bundle, List<String> lines, FontRenderer font)`
  > Adds the placeholder lines after the name.
- **L59-L59** [Javadoc] → `static int height(List<ItemStack> items, FontRenderer font)`
  > Vanilla's {@code getHeight}.
- **L75-L80** [Javadoc] → `static void render(ItemStack bundle, int left, int top, int width, FontRenderer font)`
  > Draws the image over its placeholder lines.
  >
  > @param left the tooltip's text left, {@param top} the first placeholder line's top, {@param width} the
  >             tooltip's text width
- **L146-L146** [Javadoc] → `private static void drawSelectedItemName(ItemStack bundle, List<ItemStack> items, int selected, int left, int top, int width, FontRenderer font)`
  > The picked stack's name in its own small tooltip, centered above (vanilla's {@code drawSelectedItemTooltip}).
- **L200-L200** [Javadoc] → `private static void nineSlice(ResourceLocation texture, int size, int border, int x, int y, int w, int h)`
  > A square sprite drawn as 1.21's {@code nine_slice} scaling does, corners kept, edges and middle stretched.

### `MouseTweaksCompat`

`src/main/java/com/canoestudio/retrofuturetrickytrials/bundle/client/MouseTweaksCompat.java`

- **L29-L29** [Javadoc] → `static boolean rmbDragOn(GuiContainer gui)`
  > @return whether Mouse Tweaks would drag with the right button in this screen

### `ChamberBiomes`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberBiomes.java`

- **L19-L22** [Javadoc] → `static boolean valid(World world, BlockPos pos)`
  > @param world the world
  > @param pos the stub at this world's heights (1.21's own in a world that goes down to y -64)
- **L40-L40** [Javadoc] → `static boolean deepDark(World world, BlockPos pos)`
  > Wild Update's {@code DeepDark.at(World, BlockPos)}, where installed.
- **L67-L67** [Javadoc] → `static String noiseBiome(World world, int qx, int qy, int qz)`
  > @return the 1.18 terrain's noise biome at a quart ("minecraft:..."), or null in a world without it

### `ChamberLayout`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberLayout.java`

- **L20-L20** [Javadoc] → `public static final int MIN_Y`
  > 1.21's overworld: {@code getMinY()} and {@code getMaxY()} (inclusive).
- **L27-L27** [Javadoc] → `public static final class Stub`
  > The {@code GenerationStub}: where the biome is checked, and the start piece.
- **L29-L29** [Javadoc] → `public final BlockPos position`
  > 1.21's stub position: the start piece's middle at the start height, in 1.21's heights.
- **L31-L31** [Javadoc] → `public final int startY`
  > The sampled start height, in 1.21's heights.
- **L44-L50** [Javadoc] → `public static Stub stub(long seed, int chunkX, int chunkZ, Random random)`
  > {@code JigsawStructure.findGenerationPoint} up to the stub: the start height from the start random, the aliases,
  > the start piece. Draws from {@code random} exactly as 1.21 does.
  >
  > @param random {@code StructureRandoms.start(seed, chunkX, chunkZ)}, 1.21's {@code makeRandom}
  > @return null where 1.21 gives no start (an empty start element, the padding)
- **L88-L90** [Javadoc] → `public static List<ChamberPiece> assemble(long seed, int chunkX, int chunkZ, Random random)`
  > The whole structure in 1.21's heights: {@link #stub}, then its children. Empty when there is no start.
- **L100-L103** [Javadoc] → `public static List<ChamberPiece> assemble(Stub stub, Random random)`
  > The children of a stub already made from {@code random}: Backport Core's {@link ModernJigsaw} with 1.21's rules
  > (priorities, the stub's pool aliases, no expansion hack), kept {@code dimension_padding} off the floor and roof.

### `ChamberLoot`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberLoot.java`

- **L28-L28** [Javadoc] → `static final Map<ResourceLocation, String> TABLES`
  > Our 1.12.2 table names to 1.21's.
- **L34-L34** [Javadoc] → `static void preInit()`
  > Pre-init: the palette's renames, from the list the stream's generator wrote.
- **L53-L53** [Javadoc] → `static final class Modern extends LootEntry`
  > One entry that adds a whole roll of a 1.21 table.

### `ChamberPiece`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberPiece.java`

- **L31-L31** [Javadoc] → `static final String[] CANNOT_REPLACE`
  > 1.21's {@code #minecraft:features_cannot_replace}, by today's name; looked up as blocks when first needed.
- **L35-L35** [Javadoc] → `static final String PROTECTING_LIST`
  > The one chamber processor list, whose last processor is {@code protected_blocks}.
- **L38-L38** [Javadoc] → `private int[] junctions`
  > 1.21's {@code JigsawJunction}s: source x, source ground y, source z, three ints each, in the order added.
- **L41-L41** [Javadoc] → `public ChamberPiece()`
  > For loading.
- **L49-L49** [Javadoc] → `public void addJunction(int x, int groundY, int z)`
  > {@code PoolElementStructurePiece.addJunction}.
- **L93-L93** [Javadoc] → `public ResourceLocation template()`
  > @return the template's name as the pool gives it, or null for an element without one
- **L118-L118** [Javadoc] → `static TemplateBlock protectedBlocks(World world, BlockPos pos, TemplateBlock block, Random random)`
  > 1.21's {@code protected_blocks} processor: what stands in the world there is never replaced.
- **L123-L123** [Javadoc] → `private boolean protects()`
  > @return true for an element whose processor list is the one that ends in {@code protected_blocks}

### `ChamberSettings`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberSettings.java`

- **L23-L23** [Javadoc] → `public final ResourceLocation startPool`
  > The structure's settings.
- **L32-L32** [Javadoc] → `public final ModernJigsaw.PoolAliases aliases`
  > {@code pool_aliases}, in file order (Backport Core resolves them).
- **L34-L34** [Javadoc] → `public final ScatteredPlacement grid`
  > The structure set's grid.
- **L36-L36** [Javadoc] → `public final Set<String> biomes`
  > {@code #minecraft:has_structure/trial_chambers}: today's biome names.

### `ChamberShell`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChamberShell.java`

- **L27-L27** [Javadoc] → `static final double ROCK`
  > {@code squeeze(1)}: 1/2 - 1/24, solid rock's final density.
- **L30-L30** [Javadoc] → `private static final float[] KERNEL`
  > 1.21.11's BEARD_KERNEL: exp(-lengthSquared(x, y + 0.5, z) / 16), x, y and z -12..11, as floats.
- **L49-L49** [Javadoc] → `interface Blocks2`
  > Where a shell reads and writes blocks: the world, or a chunk's primer.
- **L56-L56** [Javadoc] → `static boolean modern(World world)`
  > @return true where the chunk generator is Caves &amp; Cliffs' 1.18 terrain, which has no 1.12 primer
- **L67-L67** [Javadoc] → `static synchronized boolean terrainEncapsulates(World world)`
  > @return true where the 1.18 terrain's Beardifier encapsulates itself (an ENCAPSULATE effect), so nothing is left to do
- **L86-L89** [Javadoc] → `public static double density(List<? extends StructureComponent> components, int x, int y, int z)`
  > 1.21.11's Beardifier sum at a block over chambers' pieces, every rigid one {@code encapsulate}, the junctions those
  > of its chunk's Beardifier (sources inside the chunk grown by 12, exclusive).
- **L97-L101** [Javadoc] → `public static final class PrimerShell`
  > Wraps a chunk as 1.12.2's generator makes it (Forge's {@code ReplaceBiomeBlocks}, before the surface, the carvers
  > and decoration), the nearest 1.12 has to 1.21 adding it to the noise: the biome's surface then covers it as 1.21's
  > surface rules cover its rock.
- **L136-L139** [Javadoc] → `static void wrap(World world, List<StructureComponent> components, StructureBoundingBox area)`
  > Wraps one populate area (x and z of {@code area}) in the world, for a terrain that neither encapsulates nor lets
  > this into its primer. Before the pieces are placed.
- **L144-L148** [Javadoc] → `static boolean wrapsUnderGround(World world)`
  > @return true where the chambers get their shell in the world, under the ground only: a world that goes below y 0
  >         on a 1.12 terrain (Caves &amp; Cliffs' extended height on Default, Biomes O' Plenty, RTG, OTG and the
  >         like), whose primer cannot reach under y 0, so {@link PrimerShell} leaves it
- **L153-L158** [Javadoc] → `static void wrap(World world, List<StructureComponent> components, StructureBoundingBox area, boolean underGround)`
  > Wraps one populate area in the world, before the pieces are placed.
  >
  > @param underGround as {@link #wrap(List, StructureBoundingBox, int, int, boolean, boolean, Blocks2)}'s: caves and
  >        aquifers round a buried chamber are closed, the sea and the air over the ground never are
- **L163-L167** [Javadoc] → `static void reclose(World world, List<StructureComponent> components, StructureBoundingBox area)`
  > Closes again, in the world, the shell a carver cut open to the sky (a ravine or a cave mouth in a 0-255 1.12
  > terrain, whose shell went into the primer before its carvers ran): seed 1013's ravine at 814,1214 left a chamber's
  > roof bare on its floor. Before the pieces are placed.
- **L214-L214** [Javadoc] → `private static IBlockState rock(boolean extended, int y)`
  > 1.21's rock at a height: deepslate below y 0 in a world that goes that deep (where there is any), else stone.
- **L229-L234** [Javadoc] → `static void wrap(List<StructureComponent> components, StructureBoundingBox area, int minY, int maxY, boolean extended, boolean underGround, Blocks2 blocks)`
  > @param underGround fill only open space under a column's highest solid block (caves, overhangs), never the sea
  >        or the air over the ground: in a world that starts at y 0 the layout is buried so its shell is under the
  >        ground ({@link TrialChambersStructure#bury}), and where the terrain differs from that prediction the
  >        rock would otherwise stand in the sea as a grassy island, as 1.21's never does
- **L240-L246** [Javadoc] → `static void wrap(List<StructureComponent> components, StructureBoundingBox area, int minY, int maxY, boolean extended, boolean underGround, TerrainHeights bare, boolean carvedOnly, Blocks2 blocks)`
  > @param bare where not null (the world, after the carvers), a column the shell reaches over its ground that a
  >        carver cut under the bare terrain's ground, dry, is filled up to the bare terrain's ground, as the primer
  >        or the noise had it: {@link TrialChambersStructure#bury} keeps the shell under the bare ground, and a
  >        ravine through it otherwise left the chambers' roof open to the sky. Asked only for such a column
  > @param carvedOnly only the open space over such a column's ground (the rest was wrapped in the primer)
- **L318-L318** [Javadoc] → `public interface ColumnTops`
  > Told, for each column a layout reaches, how high it reaches there.
- **L320-L324** [Javadoc] → `void column(int x, int z, int pieceTop, int shellTop)`
  > @param pieceTop the highest block of a piece over the column, or {@link Integer#MIN_VALUE}
  > @param shellTop the highest block the shell would make rock if open space reached it (a piece's own blocks
  >        included), or {@link Integer#MIN_VALUE}
- **L328-L328** [Javadoc] → `public interface ColumnFilter`
  > Lets {@link #columns} skip a column whose reach cannot matter.
- **L330-L330** [Javadoc] → `boolean skip(int x, int z, int bound)`
  > @param bound the highest any piece or shell of the layout could reach over the column
- **L334-L337** [Javadoc] → `public static void columns(List<? extends StructureComponent> components, ColumnFilter filter, ColumnTops out)`
  > Every column within the shell's reach of a layout, where it is now: the highest piece block and the highest
  > block {@link #wrap} would make rock in open space (the sum over {@link #ROCK}).
- **L406-L409** [Javadoc] → `private static boolean notGround(IBlockState s)`
  > Open space, or what stands on the ground rather than being it (trees, plants, snow): in a primer there is only
  > rock, water and air, so this is {@link #open} there; in the world a tree's crown is not the ground under it.
- **L419-L423** [Javadoc] → `static void column(List<int[]> rigids, List<int[]> junctions, int x, int z, List<int[]> colRigids, List<int[]> colJunctions)`
  > The rigid pieces and junctions of the lists that can add to {@link #compute} anywhere in column (x, z), in their
  > order: for the rest it adds exactly 0 there (a piece 12 or more blocks away on an axis is 6 or more in bury's
  > halved distance; a junction outside its 24-block kernel, or outside the column's chunk grown by 12).
- **L442-L442** [Javadoc] → `static void sources(List<? extends StructureComponent> components, List<int[]> rigids, List<int[]> junctions)`
  > For the self-test: {@link #collect} over a whole layout.
- **L447-L447** [Javadoc] → `static double compute(List<int[]> rigids, List<int[]> junctions, int x, int y, int z)`
  > 1.21.11's {@code Beardifier.compute} at a block: every rigid piece ENCAPSULATE, then the junctions.
- **L467-L467** [Javadoc] → `static double bury(double x, double y, double z)`
  > 1.21.11's {@code getBuryContribution}: {@code clampedMap(length, 0, 6, 1, 0)}.
- **L473-L473** [Javadoc] → `static double beard(int x, int y, int z, int yToGround)`
  > 1.21.11's {@code getBeardContribution}.
- **L487-L487** [Javadoc] → `private static double fastInvSqrt(double v)`
  > {@code Mth.fastInvSqrt}.

### `ChambersContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ChambersContent.java`

- **L29-L33** [Javadoc] → `static final String[][] FALLBACKS`
  > Blocks of the chambers' templates that other family mods own: Village &amp; Pillage's barrel (its loot moves to a
  > chest), Trails &amp; Tales' decorated pot, Caves & Cliffs' candles, deepslate, moss, dripstone and powder snow,
  > Nether Update's chain, Wild Update's mangrove and mud.
- **L60-L60** [Javadoc] → `public static boolean generates()`
  > @return true when new chunks get trial chambers
- **L65-L65** [Javadoc] → `public static void preInit()`
  > Pre-init: this jar holds vanilla's files under their minecraft: names; the loot tables' renames.
- **L84-L84** [Javadoc] → `public static void init()`
  > From init.
- **L111-L111** [Javadoc] → `public static boolean insidePiece(World world, BlockPos pos)`
  > @return true if the block is inside a piece of a laid-out trial chamber (1.21's piece-wise structure checks)
- **L118-L118** [Javadoc] → `public void potentialSpawns(WorldEvent.PotentialSpawns event)`
  > 1.21's spawn_overrides: every category empty, by piece.
- **L127-L127** [Javadoc] → `public void playerTick(TickEvent.PlayerTickEvent event)`
  > Minecraft: Trial(s) Edition: 1.21's location trigger checks once a second.

### `ExplorerMap`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/ExplorerMap.java`

- **L32-L32** [Javadoc] → `public static final String ICON`
  > Today's sprite name, shared with every backport that asks Backport Core for it.
- **L35-L35** [Javadoc] → `public static final String NAME`
  > The map's item name (today's {@code ITEM_NAME}), vanilla's key.
- **L39-L39** [Javadoc] → `public static final int JOURNEYMAN`
  > 1.14 and later's journeyman, in Village &amp; Pillage's tables.
- **L41-L41** [Javadoc] → `public static final int CAREER_LEVEL`
  > 1.12.2's cartographer level that sells its explorer maps.
- **L53-L53** [Javadoc] → `static void preInit()`
  > Pre-init, both sides, whatever the settings: the decoration type is numbered the same on servers and clients.
- **L58-L58** [Javadoc] → `static void init()`
  > Init, after the chambers' {@code /locate} is registered.
- **L91-L91** [Javadoc] → `public static MapDecoration.Type type()`
  > @return the decoration type of today's trial chambers icon
- **L96-L96** [Javadoc] → `public static boolean offered()`
  > @return true while the setting is on and trial chambers can be located
- **L101-L101** [Javadoc] → `public static VillagerRegistry.VillagerCareer cartographer()`
  > @return 1.12.2's cartographer career, or null if another mod took it away
- **L112-L116** [Javadoc] → `public static MerchantRecipe trade(World world, BlockPos from)`
  > Today's {@code TreasureMapForEmeralds.getOffer}.
  >
  > @return the trade, or null where the world has no trial chambers within today's 100 regions
- **L124-L124** [Javadoc] → `public static ItemStack create(World world, BlockPos from)`
  > @return a trial explorer map to the trial chambers nearest {@code from}, or empty if there are none
- **L146-L149** [Javadoc] → `public static synchronized boolean villagePillageSellsIt()`
  > @return true when Village &amp; Pillage Backport's current-Java cartographer table is on: it sells this map at
  > journeyman itself. An older version without that setting has only 1.14's table.

### `FaceAttached`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/FaceAttached.java`

- **L55-L55** [Javadoc] → `static EnumFacing attachedFacing(Map<String, String> props)`
  > @return the facing 1.12.2's button keeps: up on the floor, down on the ceiling, the wall's own facing

### `QuietGen`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/QuietGen.java`

- **L26-L26** [Javadoc] → `private static final class Dropped extends ArrayList<BlockSnapshot>`
  > Snapshots that are thrown away: the one Forge just added is the one it takes back out, from the end.

### `TrialChambersStructure`

`src/main/java/com/canoestudio/retrofuturetrickytrials/chambers/TrialChambersStructure.java`

- **L38-L38** [Javadoc] → `public static int shift(World world, int startY121)`
  > @return how far 1.21's heights move in this world: 0 where it goes down to y -64, else the proportional shift
- **L49-L49** [Javadoc] → `public static ChamberLayout.Stub stub(World world, int chunkX, int chunkZ)`
  > 1.21's stub for this chunk, from a fresh start random, or null.
- **L69-L69** [Javadoc] → `public static boolean biomeAllows(World world, int chunkX, int chunkZ)`
  > @return whether 1.21 would place chambers starting in this chunk by its biome alone, before the ground is asked (for the self-tests)
- **L79-L85** [Javadoc] → `public static boolean watery(World world, int chunkX, int chunkZ)`
  > @return whether chambers starting in this chunk are refused for water: in a world that starts at y 0, where they
  >         start in an ocean, river or other water biome (Forge's {@code OCEAN}, {@code RIVER} or {@code WATER}
  >         type, so other mods' seas count too: sea beds there are within a few dozen blocks of the chambers, and
  >         terrain raised over them would show); and wherever the terrain cannot be predicted, where any piece is
  >         in such a biome. Elsewhere {@link #bury} keeps them under every sea bed and lake.
- **L102-L102** [Javadoc] → `public static boolean extended(World world)`
  > @return true where the world builds below y 0 (Caves &amp; Cliffs' extended height on any world type, and the like)
- **L107-L107** [Javadoc] → `static boolean overWater(World world, List<ChamberPiece> pieces, int dy)`
  > @return whether any piece's middle lies in an ocean, river or other water biome
- **L125-L125** [Javadoc] → `private boolean building`
  > True while this places starts (iterating its start map), during which a new chunk must not add to the map.
- **L138-L138** [Javadoc] → `private static final int REACH_CHUNKS`
  > How far, in chunks, a start's pieces and the terrain's 12-block reach around them go from its start chunk.
- **L141-L144** [Javadoc] → `public void startsNear(World world, int cx, int cz, Consumer<StructureStart> out)`
  > Backport Core's terrain adaptation planner: every start whose box, grown by 12 blocks, reaches chunk (cx, cz),
  > laid out (and kept) as the populate step will lay it out. Loads no chunks.
- **L188-L193** [Javadoc] → `private final Long2ObjectOpenHashMap<StructureStart[]> startsByChunk`
  > The starts whose box reaches each chunk, for {@link #isInsideStructure}. 1.12.2's walks every start this world
  > has loaded, for every mob spawn attempt ({@link ChambersContent.Events#potentialSpawns}), which was 3.6% of the
  > server thread while flying into new chunks (2026-12-01 Spark profile). 1.12.2 never takes a start out of the
  > map or changes its box once it is in, so new ones are added when the map grows.
- **L221-L221** [Javadoc] → `public synchronized boolean isInsideStructure(BlockPos pos)`
  > 1.12.2's {@code MapGenStructure.isInsideStructure}, from the starts whose box reaches the position's chunk.
- **L245-L245** [Javadoc] → `public static List<ChamberPiece> layout(World world, int chunkX, int chunkZ)`
  > The pieces of the chambers starting in this chunk, at this world's heights. Loads nothing.
- **L263-L266** [Javadoc] → `public static int moved(World world, int chunkX, int chunkZ)`
  > @return how far the layout starting in this chunk is moved up from 1.21's heights: {@link #shift}, then down
  >         under the ground ({@link #bury}); 0 without a start
- **L277-L277** [Javadoc] → `public static boolean exposed(World world, int chunkX, int chunkZ)`
  > @return whether the layout starting in this chunk would break through the ground even moved down ({@link #bury})
- **L292-L292** [Javadoc] → `private static final Fits FITS`
  > The last layouts' fits per world, as {@link #bury} gives them: a start is asked about, then laid out.
- **L327-L327** [Javadoc] → `public static final int COVER`
  > Blocks of ground kept over every piece of a layout moved to this world's heights.
- **L330-L330** [Javadoc] → `static final int COARSE`
  > {@link #bury}'s coarse grid in a world that goes below y 0, and how far under its lowest corner a column is surely covered.
- **L334-L337** [Javadoc] → `private static int coarseFloor(TerrainHeights terrain, Map<Long, Integer> cache, int x, int z)`
  > @return the lowest floor at the corners of the {@link #COARSE} grid cell holding (x, z), less the corners' spread
  >         (highest less lowest): on steep ground a column inside the cell can dip well under every corner
- **L358-L358** [Javadoc] → `static final int UNKNOWN_GROUND_BELOW_SEA`
  > Where the terrain cannot be predicted, how far under the sea's surface the ground is assumed to be.
- **L361-L368** [Javadoc] → `static int[] bury(World world, List<ChamberPiece> pieces, int dy)`
  > @return how much further down (zero or less) a layout moved by {@code dy} must go for every piece to have
  >         {@link #COVER} blocks of the bare terrain over it and its whole {@link ChamberShell} under the ground
  >         (the shell reaches about five blocks past every piece, sideways too: over a sea bed or a slope it built
  >         a mound, and over a shallow sea an island), never below a block over the world's bottom; then 1 if a
  >         piece still reaches the ground there or the shell rises over it, else 0. {0, 0} where the terrain cannot
  >         be predicted in a world that starts at y 0
- **L417-L417** [Javadoc] → `public Start()`
  > For loading.
- **L460-L460** [Javadoc] → `public List<StructureComponent> pieces()`
  > @return the pieces, start piece first

### `FallingLeafParticle`

`src/main/java/com/canoestudio/retrofuturetrickytrials/client/FallingLeafParticle.java`

- **L35-L35** [Javadoc] → `public FallingLeafParticle tint(int rgb)`
  > {@code setColor} from a {@code ColorParticleOption}'s RGB; {@code -1} (no tint) stays white.

### `Content`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/Content.java`

- **L28-L28** [Javadoc] → `private static final Map<Item, Map<Integer, String>> ITEM_MODELS`
  > item -> (metadata -> model name under this mod's {@code models/item/}), in registration order
- **L31-L31** [Javadoc] → `private static final List<Block> BLOCKS`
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
- **L138-L144** [Javadoc] → `public static void multipart(Block block)`
  > Declares that a block's blockstate file is multipart-only.
  >
  > <p>The client then maps every state to one model name instead of one per state - the parts are
  > picked from the state when drawn, so nothing is lost, and a block whose states multiply (water's
  > LEVEL alone is 16) never asks the model loader for thousands of identical models.
- **L150-L150** [Javadoc] → `private static final List<Block> MULTIPART_FILES`
  > Blocks whose blockstate file is multipart, however the client maps their states.
- **L153-L156** [Javadoc] → `public static void multipartFile(Block block)`
  > Declares that a block's blockstate file is multipart while its states map to variant strings as
  > usual (walls: the parts are picked by {@code up}, {@code north}, ...), for the asset check.
- **L169-L169** [Javadoc] → `private static final Map<Block, IProperty<?>[]> IGNORED`
  > Properties the client's state mapper leaves out, per block (slabs' and walls' pinned variants).
- **L172-L172** [Javadoc] → `public static void ignoreProperties(Block block, IProperty<?>... properties)`
  > Declares properties a block's blockstate file does not mention; the client and the self-test skip them.
- **L185-L185** [Javadoc] → `private static final Map<String, SoundEvent> SOUNDS`
  > Every sound event made through {@link #sound}, registered in the sound registry event.
- **L188-L192** [Javadoc] → `public static synchronized SoundEvent sound(String name)`
  > @return our sound event {@code <modid>:<name>} (sounds.json's key, such as {@code block.tuff.break}),
  > made on first use. Blocks register before sounds, so a block may hold the event before it is
  > registered; it is registered with the rest in the sound event.
- **L203-L203** [Javadoc] → `public static SoundType soundType(String name, float volume, float pitch)`
  > @return a sound type from our five events {@code block.<name>.break/step/place/hit/fall}

### `Guis`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/Guis.java`

- **L17-L17** [Javadoc] → `public interface Factory`
  > Makes a container or a screen for a block position.
- **L29-L29** [Javadoc] → `public static void init()`
  > Called once from the mod's init.
- **L38-L38** [Javadoc] → `public static void screen(int id, Factory factory)`
  > From a client class only.

### `ItemTrigger`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/ItemTrigger.java`

- **L32-L32** [Javadoc] → `public synchronized void register()`
  > Registers with the advancement system; before any server loads advancements.
- **L95-L95** [Javadoc] → `public static final class Instance extends AbstractCriterionInstance`
  > One criterion: an item predicate.

### `Owners`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/Owners.java`

- **L17-L17** [Javadoc] → `public static final String VILLAGE_AND_PILLAGE`
  > Bad Omen, raids, Raid Omen; the loom, smithing table, lantern, composter. The ominous bottle is ours (1.21).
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
- **L29-L29** [Javadoc] → `public static final String GAME_DROPS`
  > Game Drops Backport (26.x): poplar, the dappled forest.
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

### `ValueTrigger`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/ValueTrigger.java`

- **L33-L33** [Javadoc] → `public synchronized void register()`
  > Registers with the advancement system; call before any server loads advancements (pre-init).
- **L96-L96** [Javadoc] → `public static final class Instance extends AbstractCriterionInstance`
  > One criterion: a minimum.

### `VanillaAdvancements`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/VanillaAdvancements.java`

- **L36-L36** [Javadoc] → `static final String[] MOBS`
  > The mobs, as {@code MonsterHunter} gets them.
- **L38-L38** [Javadoc] → `static final String[] ALL_EFFECTS`
  > How Did We Get Here?'s, by today's id (also ours).
- **L40-L40** [Javadoc] → `static final String[] ALL_POTION_EFFECTS`
  > A Furious Cocktail's: the 1.21 potions.
- **L53-L53** [Javadoc] → `public static void preInit()`
  > Pre-init: this mod's effects for Core's How Did We Get Here? (read when the advancements load).
- **L60-L60** [Javadoc] → `public static void init()`
  > Init: this mod's mobs, as registered, for Core's Monster Hunter and Monsters Hunted.
- **L67-L67** [Javadoc] → `public static List<ResourceLocation> mobs()`
  > The mobs 1.21-1.21.11 added to both monster advancements that this mod has, in this game.
- **L82-L82** [Javadoc] → `public static List<ResourceLocation> potionEffects()`
  > This mod's effects for A Furious Cocktail, in this game.
- **L102-L102** [Javadoc] → `public static void check(MinecraftServer server)`
  > Changes A Furious Cocktail if it is a newly loaded one; public for the self-test.
- **L126-L126** [Javadoc] → `private static boolean addEffects(Advancement advancement, List<ResourceLocation> effects) throws IllegalAccessException`
  > The effects go into the advancement's {@code effects_changed} criterion: all of them at once, as 1.21's.
- **L163-L163** [Javadoc] → `public static List<ResourceLocation> effectsOf(Advancement advancement) throws IllegalAccessException`
  > For the self-test: the effect ids the advancement's effects criterion asks for.

### `WindBurst`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/WindBurst.java`

- **L52-L52** [Javadoc] → `public static final ValueTrigger FALL_AFTER_WIND_CHARGE`
  > {@code retrofuturetrickytrials:fall_after_wind_charge}: landing after a wind charge launched you.
- **L55-L55** [Javadoc] → `static final String BELL`
  > Village &amp; Pillage's bell, by name: the mod is optional.
- **L58-L58** [Javadoc] → `private static final Set<Block> OPENABLE`
  > Blocks that open like wooden doors though their material is metal (copper doors and trapdoors).
- **L61-L61** [Javadoc] → `private static final Map<EntityPlayer, Launch> LAUNCHES`
  > A player's last launch by a burst, until they land.
- **L67-L67** [Javadoc] → `public static final class Settings`
  > One burst's settings.
- **L73-L73** [Javadoc] → `final boolean windCharge`
  > True for a wind charge (player's or breeze's): counts for the advancement.
- **L88-L88** [Javadoc] → `public static void openable(Block block)`
  > Registers a metal block that wind opens, like 1.21's copper doors and trapdoors.
- **L93-L93** [Javadoc] → `public static boolean isImmovable(IBlockState state)`
  > Barrier and bedrock, as 1.21's {@code blocks_wind_charge_explosions}: they stop the rays.
- **L98-L102** [Javadoc] → `public static void burst(World world, @Nullable Entity source, double x, double y, double z, Settings s)`
  > Sets off a burst. Server side only; does nothing on a client.
  >
  > @param source the entity bursting (the charge), never pushed; may be null
- **L156-L159** [Javadoc] → `static Set<BlockPos> rayBlocks(World world, double x, double y, double z, float radius)`
  > Vanilla explosion's rays: the blocks a burst of this radius reaches. As 1.21's wind charges, the rays
  > lose 0.225 a step and pass through every block but barrier and bedrock.
- **L203-L207** [Javadoc] → `static void affect(World world, BlockPos pos, Set<BlockPos> doors)`
  > What a burst does to one block it reaches.
  >
  > @param doors lower halves of doors this burst has already flipped: a door is two blocks, flipped once
- **L279-L284** [Javadoc] → `public static void trackImpulse(EntityPlayer player, double y, boolean windCharge)`
  > Remembers that something launched a player from height {@code y}: until they land, only the part of
  > their fall below {@code y} counts. The mace's smash attack uses this too.
  >
  > @param windCharge true if a wind charge did it, which counts for <i>Who Needs Rockets?</i>
- **L293-L293** [Javadoc] → `public static boolean launched(EntityPlayer player)`
  > @return true while a burst's launch is still in the air (for the tests)

### `BlockShapedSlab`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/building/BlockShapedSlab.java`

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

### `Shapes`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/building/Shapes.java`

- **L33-L33** [Javadoc] → `public static Shapes register(IForgeRegistry<Block> registry, String prefix, Block base, boolean stairs, boolean slab, boolean wall)`
  > Registers the asked-for shapes of a base block.
- **L60-L60** [Javadoc] → `public void registerItems(IForgeRegistry<Item> registry)`
  > Registers the items: plain for stairs and wall, the joining {@link ItemSlab} for the slab.

### `ClientGust`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/client/ClientGust.java`

- **L39-L39** [Javadoc] → `public static void schedule(final double x, final double y, final double z, final boolean large)`
  > From the network thread: spawn on the client thread.

### `ParticleGust`

`src/main/java/com/canoestudio/retrofuturetrickytrials/common/client/ParticleGust.java`

- **L9-L9** [Javadoc] → `final class ParticleGust extends Particle`
  > One gust puff: plays its frames once, still and full-bright, after an optional delay in ticks.

### `CopperBlocks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperBlocks.java`

- **L46-L46** [Javadoc] → `public static class Full extends Block`
  > A block of copper, cut copper or chiseled copper.
- **L60-L60** [Javadoc] → `public static class Grate extends Full implements Waterloggable`
  > A copper grate (1.21): a see-through full block that lets light through.
- **L79-L79** [Javadoc] → `public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type)`
  > 1.21's {@code isValidSpawn(Blocks::never)}: no mob spawns on a grate.
- **L100-L103** [Javadoc] → `public static class Stairs extends BlockShapedStairs`
  > Cut copper stairs. Vanilla stairs pass random ticks to their model block, which would turn the stairs
  > into that block's next stage as a full block, so stairs tick for themselves.
- **L147-L153** [Javadoc] → `public static class Bulb extends Block`
  > The copper bulb (1.21): each rising redstone edge switches it on or off, in the same tick (1.20.4
  > dropped the delay). Light 15, 12, 8 or 4 by stage while lit; a comparator reads 15 while lit.
  >
  > <p>Not a redstone conductor (1.21's {@code isRedstoneConductor(never)}): power does not pass through it and
  > dust climbs past it as past glass. Its faces stay solid, so dust and torches still sit on it.
- **L202-L202** [Javadoc] → `void check(World world, BlockPos pos, IBlockState state)`
  > 1.21's {@code checkAndFlip}: a change of power stores it; a rising one also flips the light.
- **L226-L226** [Javadoc] → `public boolean isNormalCube(IBlockState state)`
  > 1.12's conductor test: redstone dust and {@code World.getRedstonePower} ask this.
- **L256-L256** [Javadoc] → `public static class Door extends BlockDoor`
  > The copper door (1.21): opened by hand and by wind, unlike iron; drops its own item.
- **L268-L268** [Javadoc] → `public boolean canHarvestBlock(IBlockAccess world, BlockPos pos, EntityPlayer player)`
  > 1.21.4: copper doors drop with any tool or none.
- **L328-L328** [Javadoc] → `public static class Trapdoor extends BlockTrapDoor implements Waterloggable`
  > The copper trapdoor (1.21): opened by hand and by wind, unlike iron.

### `CopperContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperContent.java`

- **L44-L44** [Javadoc] → `public static final ItemTrigger LIGHTEN_UP`
  > {@code retrofuturetrickytrials:lighten_up}: an axe scraped a lit exposed, weathered or oxidized bulb (1.21's Lighten Up).
- **L47-L47** [Javadoc] → `public static final String[] OWNED_SHAPES`
  > Caves &amp; Cliffs' four shapes; the full block's name comes from {@link CopperStage#blockName()}.
- **L49-L49** [Javadoc] → `public static final String[] SHAPES`
  > 1.21's five.
- **L52-L52** [Javadoc] → `public static final Map<String, Block> BLOCKS`
  > Every block this stream registers, by name.
- **L57-L57** [Javadoc] → `public static boolean copies`
  > True when the copies are registered (Caves &amp; Cliffs absent).
- **L73-L73** [Javadoc] → `public static String ownedName(String shape, CopperStage stage, boolean waxed)`
  > Caves &amp; Cliffs' name of one of its shapes at a stage.
- **L79-L79** [Javadoc] → `public static String name(String shape, CopperStage stage, boolean waxed)`
  > A 1.21 shape's name at a stage: {@code waxed_weathered_copper_bulb}.
- **L170-L170** [Javadoc] → `private static void chain(String shape, boolean owned)`
  > One shape's four stages and their waxed forms.
- **L228-L228** [Javadoc] → `static Block owned(String name)`
  > The owner's block or our copy, by Caves &amp; Cliffs' name.
- **L277-L277** [Javadoc] → `private static void copyRecipes(IForgeRegistry<IRecipe> r)`
  > Caves &amp; Cliffs' recipes for its copper, for our copies.
- **L317-L317** [Javadoc] → `public static void init()`
  > Smelting and the copies' ore generation, from the mod's init.

### `CopperEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperEvents.java`

- **L44-L48** [Javadoc] → `public static void rightClick(PlayerInteractEvent.RightClickBlock event)`
  > Before the default priority, and it cancels: Backport Core's oxidation table is shared, so Caves &amp; Cliffs'
  > own handler (default priority, not receiving canceled events) also knows our blocks, and it changes only the
  > clicked block, which leaves a door's other half mismatched and broken.
- **L134-L134** [Javadoc] → `static boolean isRod(IBlockState state)`
  > Any mod's lightning rod (Caves &amp; Cliffs' is {@code lightning_rod}).
- **L140-L140** [Javadoc] → `public static void cleanCopper(World world, BlockPos pos, Random rand)`
  > Turns a struck copper block of ours back to unaffected and scrapes a stage off a random walk around it.
- **L160-L160** [Javadoc] → `private static BlockPos step(World world, BlockPos from, Random rand)`
  > One step: up to 10 tries at a random touching block; the first copper one (ours) loses a stage.

### `CopperOreGenerator`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperOreGenerator.java`

- **L34-L34** [Javadoc] → `public static int vein(World world, Random random, BlockPos at, int size)`
  > Places one vein centered near {@code at}; @return how many blocks it set

### `CopperStage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/CopperStage.java`

- **L19-L19** [Javadoc] → `public String blockName()`
  > 1.18's name for the full block of a stage: {@code copper_block}, then {@code exposed_copper} and so on.
- **L24-L24** [Javadoc] → `public String name(String shape)`
  > A 1.21 shape's name at this stage: {@code copper_bulb}, {@code exposed_copper_bulb}...

### `DoorWater`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/DoorWater.java`

- **L13-L15** [Javadoc] → `public static boolean displaced(IBlockState state)`
  > @return false for our doors (water stops at them); true, Fluidlogged API's own answer, for everything else

### `Weathering`

`src/main/java/com/canoestudio/retrofuturetrickytrials/copper/Weathering.java`

- **L23-L23** [Javadoc] → `public static final float TRY_CHANCE`
  > 64/1125: the chance a random tick tries to age a block at all.
- **L29-L29** [Javadoc] → `public static void chain(Block... stages)`
  > Declares one shape's four stages, unaffected first, in Backport Core's table.
- **L34-L34** [Javadoc] → `public static void waxed(Block plain, Block waxed)`
  > Declares a block and its waxed form, in Backport Core's table.
- **L59-L59** [Javadoc] → `public static Block first(Block b)`
  > @return the unaffected form of an unwaxed copper block (itself if unaffected)
- **L64-L64** [Javadoc] → `public static int stage(Block b)`
  > @return 0-3 for unwaxed copper blocks, -1 for anything else (waxed copper included)
- **L73-L73** [Javadoc] → `public static IBlockState copy(IBlockState from, Block to)`
  > The same state on another block of the chain: every property both blocks have is copied.
- **L78-L78** [Javadoc] → `public static void change(World world, BlockPos pos, IBlockState state, Block to)`
  > Changes a copper block to another block of its chain, keeping its state; for a door, both halves.
- **L83-L83** [Javadoc] → `public static void randomTick(World world, BlockPos pos, IBlockState state, Random rand)`
  > A random tick on an unwaxed copper block: Backport Core's rule, while {@code copper.oxidation} is on.
- **L90-L90** [Javadoc] → `public static float ageChance(World world, BlockPos pos, int age)`
  > @return the chance this block ages, given every mod's copper around it
- **L95-L97** [Javadoc] → `public static void addOwnersBlocks()`
  > Enters Caves &amp; Cliffs' copper blocks by name, for the nearby-copper count, when it provides them.
- **L132-L132** [Javadoc] → `public static boolean isWax(ItemStack stack)`
  > @return whether this stack waxes copper: an item in {@code copper.waxItems}, or one with the ore name honeycomb
- **L149-L149** [Javadoc] → `public static void registerWaxOres()`
  > Gives every installed item of {@code copper.waxItems} the ore name honeycomb, so recipes take them.

### `CopperGearBlocks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearBlocks.java`

- **L33-L33** [Javadoc] → `static void age(World world, BlockPos pos, IBlockState state, Random rand)`
  > The random tick of an unwaxed, not fully oxidized block: Backport Core's rule, while copper oxidizes.
- **L43-L46** [Javadoc] → `public static final class Torch extends BlockTorch`
  > The copper torch: 1.12.2's torch block (floor and wall in one, by {@code facing}) with 1.21.9's copper flame.
  > Its {@code randomDisplayTick} is the torch's: smoke and a flame at the tip, the flame the green copper one.
- **L75-L75** [Javadoc] → `public static final class Bars extends BlockPane`
  > Copper bars: 1.12.2's iron bars (a pane) of copper, connecting to bars, panes and solid faces alike.
- **L103-L103** [Javadoc] → `public static final class Chain extends Block`
  > The copper chain: 1.16's chain (Nether Update's in 1.12.2) of copper: a 3x3 pole along {@code axis}.
- **L195-L199** [Javadoc] → `public static final class Lantern extends Block`
  > The copper lantern: 1.14's lantern (Village &amp; Pillage's in 1.12.2) of copper. It stands on a block whose top
  > holds its center, or hangs under one whose bottom does (placed against a bottom face it hangs if it can),
  > and drops when that support goes. Light 15.
- **L230-L230** [Javadoc] → `static boolean holdsCenter(IBlockAccess world, BlockPos pos, EnumFacing face)`
  > {@code Block.canSupportCenter}: a face that holds the middle 2x2, as a fence post, wall, bars or chain end do.

### `CopperGearContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearContent.java`

- **L51-L51** [Javadoc] → `public static final String[] SHAPES`
  > The three shapes that oxidize, by their unaffected name.
- **L56-L56** [Javadoc] → `public static final Map<String, Block> BLOCKS`
  > Every block of this stream, by name.
- **L58-L58** [Javadoc] → `public static final Map<String, Item> ITEMS`
  > Every item of this stream (block items included), by name.
- **L75-L75** [Javadoc] → `public static String name(String shape, int stage, boolean waxed)`
  > A shape's name at a stage, waxed or not: {@code waxed_weathered_copper_chain}.
- **L80-L80** [Javadoc] → `public static Item ingot()`
  > The copper ingot: Caves &amp; Cliffs' if installed, else the copper stream's copy; null if neither.
- **L165-L165** [Javadoc] → `public static final class ItemCopperHorseArmor extends Item`
  > Copper horse armor: protection 4, one to a stack.
- **L260-L260** [Javadoc] → `static final Map<String, Integer> HORSE_ARMOR_CHESTS`
  > 1.21.9's chests with copper horse armor beside iron horse armor, with its weight there.
- **L274-L274** [Javadoc] → `public static final List<String> LOOT_ADDED`
  > @return the loot tables copper horse armor was added to, for the self-test

### `CopperGearEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearEvents.java`

- **L42-L42** [Javadoc] → `static boolean isWax(ItemStack stack)`
  > Wax: an item in {@code copper.waxItems}, or any item with the ore name honeycomb (the copper stream's rule).
- **L136-L139** [Javadoc] → `public static void cleanCopper(World world, BlockPos pos, Random rand)`
  > 1.17's {@code LightningBolt.clearCopperOnLightningStrike}: the struck copper turns unaffected, then 3-5 random
  > walks of 1-8 steps through touching copper scrape one stage off each block they reach (ours only).

### `CopperGearHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/CopperGearHooks.java`

- **L18-L18** [Javadoc] → `private static final EntityEquipmentSlot[] ORDER`
  > 1.21.9's {@code EQUIPMENT_POPULATION_ORDER}.
- **L25-L25** [Javadoc] → `public static boolean equipArmor(EntityLiving mob, DifficultyInstance difficulty)`
  > @return true when this did the armor (and 1.12.2's own roll is skipped)
- **L56-L56** [Javadoc] → `public static Item armor(EntityEquipmentSlot slot, int tier)`
  > {@code Mob.getEquipmentForSlot}: the piece for a slot at a tier (0 leather ... 5 diamond).

### `CopperGearClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergear/client/CopperGearClient.java`

- **L18-L18** [Javadoc] → `public final class CopperGearClient`
  > The copper torch's green flame (1.21.9's {@code copper_fire_flame}: a flame particle with its own sprite).
- **L32-L32** [Javadoc] → `public static void flame(World world, double x, double y, double z)`
  > Spawns one copper flame, as the torch spawns its flame.
- **L46-L51** [Javadoc] → `static final class CopperFlame extends Particle`
  > 1.12.2's {@code ParticleFlame} (motion, shrinking scale, brightening toward full bright), drawn from the block
  > atlas with the copper sprite. It extends {@link Particle}, not {@code ParticleFlame}: that constructor calls
  > {@code setParticleTextureIndex(48)}, which throws on any particle whose {@code getFXLayer()} is not 0, and a
  > subclass's layer override already applies inside the super constructor.

### `BlockCopperChest`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/BlockCopperChest.java`

- **L26-L26** [Javadoc] → `public final int stage`
  > 0 unaffected to 3 oxidized.
- **L51-L51** [Javadoc] → `public boolean canHarvestBlock(IBlockAccess world, BlockPos pos, EntityPlayer player)`
  > 1.21's {@code requiresCorrectToolForDrops}: a pickaxe, or nothing drops (1.12.2's wood material would not ask).
- **L65-L65** [Javadoc] → `public float getPlayerRelativeBlockHardness(IBlockState state, EntityPlayer player, World world, BlockPos pos)`
  > Mined as slowly by hand as any block that needs a tool (Forge would ask the wood material instead).
- **L75-L75** [Javadoc] → `public static boolean isCopperChest(Block block)`
  > @return whether a block is any copper chest (1.21's {@code #copper_chests})
- **L80-L80** [Javadoc] → `public boolean canPlaceBlockAt(World world, BlockPos pos)`
  > 1.12.2's rule (at most two chests side by side) for copper chests of every stage.
- **L99-L99** [Javadoc] → `public static EnumFacing partnerSide(IBlockAccess world, BlockPos pos)`
  > @return the side the other half of this chest is on, or null for a single chest
- **L116-L119** [Javadoc] → `public static BlockCopperChest leastOxidized(BlockCopperChest a, BlockCopperChest b)`
  > 1.21's {@code getLeastOxidizedChestOfConnectedBlocks}: the block both halves become, the least oxidized of the
  > two, unwaxed when only one of them is waxed.
- **L134-L134** [Javadoc] → `static void setChestBlock(World world, BlockPos pos, BlockCopperChest to, int flags)`
  > Makes the chest at {@code pos} (and its partner, if any) the given block, keeping facings and contents.
- **L142-L142** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos)`
  > A half follows its partner when the partner turns into another copper chest (1.21's {@code updateShape}).
- **L155-L158** [Javadoc] → `public void breakBlock(World world, BlockPos pos, IBlockState state)`
  > A copper chest turning into another (aging, scraping, waxing) keeps its contents and tile entity: 1.12.2 calls
  > this for every block change, and a chest's would drop everything.
- **L193-L193** [Javadoc] → `public static boolean isChestBlockedAt(World world, BlockPos pos)`
  > 1.21's {@code ChestBlock.isChestBlockedAt}: a block above that stops the lid, or a sitting cat.

### `BlockCopperGolemStatue`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/BlockCopperGolemStatue.java`

- **L45-L45** [Javadoc] → `private static final AxisAlignedBB SHAPE`
  > {@code Block.column(10, 0, 14)}.
- **L48-L48** [Javadoc] → `private static final Material STATUE`
  > 1.21's statue material: solid, mined by hand, destroyed by pistons.
- **L92-L92** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > The pose comes from the item's damage value.
- **L138-L138** [Javadoc] → `public EnumBlockRenderType getRenderType(IBlockState state)`
  > Drawn whole by its tile entity renderer; the block model is only the breaking particle.
- **L159-L159** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > Anything but an axe turns the statue to its next pose (honeycomb on an unwaxed one waxes it instead).
- **L199-L199** [Javadoc] → `public void breakBlock(World world, BlockPos pos, IBlockState state)`
  > Aging, waxing and scraping keep the tile entity (and so the name); only a real removal drops anything.
- **L232-L232** [Javadoc] → `ItemStack item(IBlockAccess world, BlockPos pos, IBlockState state)`
  > 1.21's loot table and clone stack: this statue with its pose and the golem's name.
- **L247-L247** [Javadoc] → `public enum Pose implements IStringSerializable`
  > 1.21.9's {@code CopperGolemStatueBlock.Pose}.
- **L259-L259** [Javadoc] → `public Pose next()`
  > 1.21's {@code getNextPose}: star wraps round to standing.
- **L264-L264** [Javadoc] → `public static Pose byId(int id)`
  > Out of range is standing (1.21's {@code OutOfBoundsStrategy.ZERO}).

### `CopperGolemContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/CopperGolemContent.java`

- **L42-L42** [Javadoc] → `public static final int EGG_PRIMARY`
  > Spawn egg colors: the two commonest of 1.21.9's egg texture (its light and dark copper).
- **L46-L46** [Javadoc] → `public static final String[] STATE_NAMES`
  > The weathering state names (1.21's {@code WeatheringCopper.WeatherState}), in stage order.
- **L64-L64** [Javadoc] → `public static final SoundEvent[] CHEST_OPEN`
  > Chest open and close sounds by stage: unaffected and exposed share the plain ones (1.21.9).
- **L70-L70** [Javadoc] → `static final SoundType COPPER_SOUND`
  > 1.21's {@code SoundType.COPPER}, for the chests (the copper stream's events).
- **L72-L72** [Javadoc] → `static final SoundType STATUE_SOUND`
  > 1.21.9's {@code SoundType.COPPER_GOLEM_STATUE}.
- **L75-L75** [Javadoc] → `static final MapColor[] MAP_COLORS`
  > Map colors by stage: the copper stream's (1.12.2 has no warped colors).
- **L78-L78** [Javadoc] → `static BlockChest.Type copperType`
  > The chest type every copper chest shares, so 1.12.2's chest code joins copper chests only with each other.
- **L81-L81** [Javadoc] → `public static final BlockCopperChest[][] CHESTS`
  > [waxed ? 1 : 0][stage]
- **L85-L85** [Javadoc] → `static final String[] COPPER_BLOCKS`
  > 1.21's {@code #copper} block tag, by name: the owner's copper blocks or the copper stream's copies.
- **L113-L113** [Javadoc] → `public static String stateName(int stage)`
  > @return the weathering state's saved name, such as "exposed"
- **L118-L118** [Javadoc] → `public static int stageOf(String name)`
  > @return the stage of a saved weathering state name; 0 for anything unknown (1.21's codec default)
- **L124-L128** [Javadoc] → `public static int copperBlockStage(Block block)`
  > 1.21's {@code #copper} block tag: the eight full copper blocks.
  >
  > @return the stage 0-3 of the copper block, or -1 if this block is not one
- **L138-L138** [Javadoc] → `public static Item ingot()`
  > @return the copper ingot: Caves &amp; Cliffs' when installed, else the copper stream's copy (null if neither)
- **L197-L197** [Javadoc] → `public static void registerRecipes(RegistryEvent.Register<IRecipe> event)`
  > After the items: the owner's copper ingot and every honeycomb are registered by then.
- **L227-L227** [Javadoc] → `private static void registerWax()`
  > Every item in {@code copper.waxItems} under the ore name honeycomb, as the copper streams do (once each).

### `CopperGolemEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/CopperGolemEvents.java`

- **L65-L65** [Javadoc] → `public static void init()`
  > From the mod's init: dispensers place pumpkins onto copper blocks too (1.21's {@code canSpawnGolem}).
- **L75-L80** [Javadoc] → `public static Block carvedPumpkin()`
  > The carved pumpkin, which builds golems (1.21.9's {@code CarvedPumpkinBlock}). 1.12.2's pumpkin has a face and
  > is the carved pumpkin; Update Aquatic Backport owns 1.13's split (Rule 1), where that block becomes the plain
  > pumpkin and {@code retrofutureupdateaquatic:carved_pumpkin} is the carved one, so with it installed only its carved
  > pumpkin (and the jack o'lantern) builds a copper golem.
- **L95-L95** [Javadoc] → `public static boolean isWax(ItemStack stack)`
  > Wax: an item in {@code copper.waxItems}, or any item with the ore name honeycomb (the copper streams' rule).
- **L145-L145** [Javadoc] → `public static EntityCopperGolem trySpawnCopperGolem(World world, BlockPos pos)`
  > @return the golem made, or null when the pumpkin is not on copper
- **L191-L191** [Javadoc] → `static final class PumpkinOntoCopper implements IBehaviorDispenseItem`
  > 1.21's carved pumpkin dispensing: placed in front when it would build a golem on copper, else as before.
- **L220-L220** [Javadoc] → `public static void rightClick(PlayerInteractEvent.RightClickBlock event)`
  > Before the copper streams' handlers, which would change one chest half without its tile entity rule.
- **L278-L278** [Javadoc] → `static void reviveStatue(World world, BlockPos pos, IBlockState state, ItemStack axe, EntityPlayer player)`
  > 1.21.9: an axe on an unaffected, unwaxed statue turns it back into a copper golem with its name.
- **L313-L317** [Javadoc] → `public static final class OfferFlower extends EntityAIBase`
  > 1.21.9's {@code OfferFlowerGoal}: by day, 1 in 8000 ticks, the iron golem holds out a poppy for 400 ticks to the
  > nearest villager or copper golem within 6 blocks; a copper golem with nothing on its antenna that is still within
  > reach when the offer ends gets the poppy.
- **L387-L387** [Javadoc] → `public void force(net.minecraft.entity.EntityLivingBase target, int ticks)`
  > For the self-test: the target and the countdown.

### `CopperGolemTransport`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/CopperGolemTransport.java`

- **L58-L58** [Javadoc] → `static final class Target`
  > A chest the golem is going to: its position, container (both halves of a double chest) and block.
- **L98-L98** [Javadoc] → `private BlockPos walkingTo`
  > The position the navigator was last sent to, so a path is not recomputed every tick.
- **L128-L128** [Javadoc] → `void update(WorldServer world)`
  > One tick of the brain: start if the memories allow it, else tick or stop.
- **L244-L244** [Javadoc] → `private void walkTowardsTarget()`
  > 1.21's walk and look target memories, followed by its move-to-target sink.
- **L272-L272** [Javadoc] → `private void onStartTravelling()`
  > 1.21's {@code onStartTravelling}, with the copper golem's callback: its chest closes and it goes idle.
- **L281-L281** [Javadoc] → `private void onTargetInteraction(Target t)`
  > Looking at the chest, standing still, and the copper golem's interaction (lid, state, sound).
- **L336-L336** [Javadoc] → `public BlockPos findTarget(WorldServer world)`
  > For the self-test: where {@link #getTransportTarget} would go now.
- **L343-L343** [Javadoc] → `Target getTransportTarget(WorldServer world)`
  > The nearest wanted chest within the search box, in loaded chunks only, not yet tried and not locked.
- **L443-L443** [Javadoc] → `static List<Target> getConnectedTargets(Target t, World world)`
  > The chest and, for a double chest, its other half.
- **L457-L457** [Javadoc] → `static BlockPos otherHalf(World world, BlockPos pos)`
  > @return the other half of a double chest (a chest of the same type beside it), or null
- **L518-L518** [Javadoc] → `private boolean isWantedBlock(IBlockState state)`
  > Empty-handed: a copper chest; holding something: a (trapped) chest, 1.21's two blocks, not modded chests.
- **L528-L528** [Javadoc] → `private boolean isWithinTargetDistance(double range, Target t, World world, Vec3d at)`
  > The chest's collision box, grown by {@code range} sideways and 0.5 up and down, meets the golem's box at {@code at}.
- **L543-L543** [Javadoc] → `private static boolean canSeeAnyTargetSide(Target t, World world, Vec3d from)`
  > A clear line from the golem to the middle of any of the chest's six faces that ends on the chest.
- **L556-L556** [Javadoc] → `static boolean isAnotherMobInteractingWithTarget(Target t, World world)`
  > Someone (a player or another golem) has this chest or its other half open: 1.21's copper golem queues.
- **L574-L574** [Javadoc] → `public static boolean isSameItem(ItemStack a, ItemStack b)`
  > 1.21's {@code ItemStack.isSameItem}: the same item, whatever its damage, enchantments, name or contents.
- **L611-L611** [Javadoc] → `public static ItemStack pickupItemFromContainer(IInventory container)`
  > Up to 16 of the first stack, from the first slot that has one.
- **L622-L627** [Javadoc] → `public static ItemStack addItemsToContainer(ItemStack hand, IInventory container)`
  > 1.21's {@code addItemsToContainer}: slot by slot, the whole held stack into the first empty slot, or as much as
  > fits onto a matching stack (same item and data) before it.
  >
  > @return what is still held
- **L679-L679** [Javadoc] → `static IInventory containerAt(World world, BlockPos pos)`
  > @return the chest's container as the golem sees it (both halves of a double chest)

### `EntityCopperGolem`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/EntityCopperGolem.java`

- **L79-L79** [Javadoc] → `public int transportCooldown`
  > 1.21's {@code TRANSPORT_ITEMS_COOLDOWN_TICKS} memory: present while above 0.
- **L86-L86** [Javadoc] → `private final List<BlockPos> opened`
  > The chests this golem has open now (both halves of a double chest), for 1.21's {@code ContainerUser}.
- **L128-L132** [Javadoc] → `protected void initEntityAI()`
  > The brain's goals that 1.12.2's task list can run (its core and idle activities): panic, doors, looking at
  > players, and strolling or standing about while resting from sorting. Sorting itself runs every tick from
  > {@link #updateAITasks}.
- **L150-L150** [Javadoc] → `public int getWeatherState()`
  > @return 0 unaffected, 1 exposed, 2 weathered, 3 oxidized
- **L220-L220** [Javadoc] → `public boolean isPanicking()`
  > 1.21's {@code IS_PANICKING}: hurt in the last 40 ticks (its hurt-by memory), or burning.
- **L229-L229** [Javadoc] → `void openChest(BlockPos pos)`
  > Opens a chest (both halves) for this golem: the lid lifts and its open sound plays, as for a player.
- **L248-L248** [Javadoc] → `void keepChestOpen()`
  > 1.12.2's chests recount their players every 200 ticks; a golem's open lid stays up through it.
- **L258-L258** [Javadoc] → `void clearOpenedChestPos()`
  > Closes what this golem has open (1.21 lets the chest notice within 5 ticks; here at once).
- **L295-L295** [Javadoc] → `protected void updateAITasks()`
  > The brain's tick: the cooldown counts down, then sorting runs (1.21's core, then idle activity).
- **L350-L350** [Javadoc] → `public void turnToStatue(WorldServer world)`
  > 1.21's {@code turnToStatue}: an oxidized statue in a random pose, facing the golem's way, with its name.
- **L373-L373** [Javadoc] → `void dropPreservedEquipment()`
  > What it was sure to drop: the stack it carried from a chest and the poppy on its antenna.
- **L387-L387** [Javadoc] → `private void setupAnimationStates()`
  > 1.21's client {@code setupAnimationStates}: the idle head spin every 200-240 ticks, and the chest animations.
- **L466-L466** [Javadoc] → `void throwItem(ItemStack stack, Vec3d to)`
  > 1.21's {@code BehaviorUtils.throwItem}: from just below the eyes, toward the player.
- **L484-L484** [Javadoc] → `void shear()`
  > Shears take the poppy off its antenna (1.21's {@code shear}).
- **L540-L540** [Javadoc] → `protected void dropFewItems(boolean wasRecentlyHit, int looting)`
  > 1.21.9's {@code entities/copper_golem}: 1-3 copper ingots, and up to one more per Looting level.
- **L599-L599** [Javadoc] → `public void spawn(int stage)`
  > From a built golem: its stage from the copper block, and the spawn sound.
- **L681-L681** [Javadoc] → `static final class Panic extends EntityAIPanic`
  > 1.21's {@code AnimalPanic(1.5)}: while hurt in the last 40 ticks or burning, runs about at 1.5 times its speed.
- **L707-L710** [Javadoc] → `static final class Rest extends EntityAIBase`
  > 1.21's idle {@code RunOne}: while it rests from sorting and has nowhere to walk, either a short stroll (2
  > blocks across, 2 up or down) or 30-60 ticks of standing still, even odds.

### `TileEntityCopperChest`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/TileEntityCopperChest.java`

- **L18-L18** [Javadoc] → `int golemsUsing`
  > Copper golems that have this chest open now (1.21's {@code ContainerUser}s that are not players).
- **L26-L26** [Javadoc] → `public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState)`
  > Aging or waxing swaps the block under the chest: the contents stay (1.21's {@code shouldChangedStateKeepBlockEntity}).
- **L36-L36** [Javadoc] → `public void update()`
  > 1.12.2's chest update, with copper sounds and golems kept in the periodic recount of openers.

### `TileEntityCopperGolemStatue`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/TileEntityCopperGolemStatue.java`

- **L20-L20** [Javadoc] → `void createStatue(EntityCopperGolem golem)`
  > 1.21's {@code createStatue}: keeps the golem's name.
- **L26-L30** [Javadoc] → `EntityCopperGolem removeStatue(IBlockState state)`
  > 1.21's {@code removeStatue}: a copper golem at the statue's bottom center, facing its way, with its name.
  >
  > @return the golem, not yet spawned

### `CopperGolemClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/CopperGolemClient.java`

- **L18-L18** [Javadoc] → `public final class CopperGolemClient`
  > The copper golem stream's client side, from the mod's pre-init on a client only.
- **L35-L35** [Javadoc] → `public void models(ModelRegistryEvent event)`
  > The chest and statue items are drawn by their own renderer ({@code builtin/entity} models).

### `CopperGolemRenderers`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/CopperGolemRenderers.java`

- **L48-L48** [Javadoc] → `static float ease(float open)`
  > 1.21's lid easing: {@code 1 - (1 - open)^3}.
- **L54-L54** [Javadoc] → `public static final class Chest extends TileEntitySpecialRenderer<TileEntityCopperChest>`
  > Each half draws itself (1.21's left and right models); a double chest opens as far as its more open half.
- **L133-L133** [Javadoc] → `public static final class Statue extends TileEntitySpecialRenderer<TileEntityCopperGolemStatue>`
  > The statue: its pose's model in its stage's texture, facing its way.
- **L180-L180** [Javadoc] → `public static final class Items extends TileEntityItemStackRenderer`
  > The items: a closed single chest facing south, and the statue in its item's pose.

### `ModelCopperChest`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/ModelCopperChest.java`

- **L45-L45** [Javadoc] → `void render(float open, float scale)`
  > @param open the eased openness, 0 shut to 1 open

### `ModelCopperGolem`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/ModelCopperGolem.java`

- **L128-L128** [Javadoc] → `void renderAgain(float scale)`
  > Draws again in the pose just set (the eyes layer).
- **L133-L133** [Javadoc] → `static void transform(float scale, AnimatedPart... chain)`
  > {@code ModelPart.translateAndRotate} for a chain of parts, as {@link AnimatedPart#render} moves to each.
- **L152-L152** [Javadoc] → `void translateToHand(EntityCopperGolem golem, boolean right, float scale)`
  > 1.21's {@code translateToHand}.
- **L164-L164** [Javadoc] → `void applyBlockOnAntennaTransform(float scale)`
  > 1.21's {@code applyBlockOnAntennaTransform}.

### `ModelCopperGolemStatue`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/ModelCopperGolemStatue.java`

- **L57-L57** [Javadoc] → `private void standing()`
  > {@code createBodyLayer}, with the root at 0 (the statue model's {@code root.y = 0}).
- **L68-L68** [Javadoc] → `private void running()`
  > {@code createRunningPoseBodyLayer}.
- **L87-L87** [Javadoc] → `private void sitting()`
  > {@code createSittingPoseBodyLayer}.
- **L108-L108** [Javadoc] → `private void star()`
  > {@code createStarPoseBodyLayer}.
- **L123-L126** [Javadoc] → `void render(float facingOppositeDegrees, boolean flip, float scale)`
  > {@code setupAnim(direction)}: the root turned to face the given way (its opposite's angle, as 1.21) and flipped
  > upside down; {@code flip} false leaves the flip to the caller (the item renderer's own {@code scale(-1, -1, 1)}).

### `RenderCopperGolem`

`src/main/java/com/canoestudio/retrofuturetrickytrials/coppergolem/client/RenderCopperGolem.java`

- **L52-L52** [Javadoc] → `static final class Eyes implements LayerRenderer<EntityCopperGolem>`
  > 1.21's emissive eyes layer: the eyes texture, full bright and added on top.
- **L91-L91** [Javadoc] → `static final class HeldItem implements LayerRenderer<EntityCopperGolem>`
  > 1.21's {@code ItemInHandLayer} on the copper golem's hands.
- **L130-L130** [Javadoc] → `static final class Antenna implements LayerRenderer<EntityCopperGolem>`
  > 1.21's {@code BlockDecorationLayer}: the block on its antenna, upright, centered on the antenna's top.

### `BlockCrafter`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/BlockCrafter.java`

- **L36-L36** [Javadoc] → `static final Material MATERIAL`
  > Stone, but mined by anything: 1.12's {@code ROCK} needs a pickaxe to drop and slows bare hands to a third.
- **L119-L119** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos from)`
  > A rising redstone edge triggers a craft 4 ticks later; a falling one clears the trigger.

### `ContainerCrafter`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/ContainerCrafter.java`

- **L18-L18** [Javadoc] → `int clientDisabled`
  > On a client: the server's switched-off slots and power, from window properties.
- **L79-L79** [Javadoc] → `public boolean disabled(int slot)`
  > @return whether a grid slot is switched off, as this side knows it

### `CrafterContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/CrafterContent.java`

- **L27-L27** [Javadoc] → `public static final ItemTrigger CRAFTED`
  > {@code retrofuturetrickytrials:crafter_crafted}: what a crafter made, for players within 17 blocks.

### `CrafterOrientation`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/CrafterOrientation.java`

- **L42-L45** [Javadoc] → `public static CrafterOrientation forPlacement(EnumFacing towardPlayer, EnumFacing playerFacing)`
  > 1.21's placement: the front faces the player; looking straight up or down, the top points the way
  > they face (up) or toward them (down).

### `TileEntityCrafter`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/TileEntityCrafter.java`

- **L68-L68** [Javadoc] → `public int signal()`
  > 1.21's comparator signal: how many slots hold something or are switched off, 0-9.
- **L95-L95** [Javadoc] → `boolean accepts(int slot, ItemStack stack)`
  > May a hopper put this stack in this slot? 1.21's {@code canPlaceItem}.
- **L118-L118** [Javadoc] → `public InventoryCrafting grid()`
  > The grid as a crafting inventory, for recipes and the screen's preview.
- **L132-L138** [Javadoc] → `public boolean craft()`
  > One craft, on a redstone pulse: the recipe the grid makes, ejected out of the front (into a container
  > there if it takes it), one of each ingredient used and its remainder ejected too. Players within 17
  > blocks are told what was made (<i>Crafters Crafting Crafters</i>).
  >
  > @return true if something was made
- **L231-L231** [Javadoc] → `public NBTTagCompound getUpdateTag()`
  > Clients need the two shown states (and the switched-off slots, for the screen).
- **L276-L276** [Javadoc] → `private final class Handler implements IItemHandler`
  > Hoppers, droppers and pipes: insert by 1.21's even-spreading rule, extract from any slot.

### `CrafterClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/client/CrafterClient.java`

- **L10-L10** [Javadoc] → `public final class CrafterClient`
  > The crafter's screen; called from the mod's pre-init on a client only.

### `GuiCrafter`

`src/main/java/com/canoestudio/retrofuturetrickytrials/crafter/client/GuiCrafter.java`

- **L57-L57** [Javadoc] → `private ItemStack preview()`
  > What the grid as shown would make.

### `CreakingBrain`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingBrain.java`

- **L27-L27** [Javadoc] → `static final double ATTACK_REACH`
  > {@code Mob.DEFAULT_ATTACK_REACH}: sqrt(2.04) - 0.6.
- **L63-L63** [Javadoc] → `private int waitTicks`
  > RunOne's running child: 0 none, 3 waiting (the two others are one-shots).
- **L86-L86** [Javadoc] → `static boolean canAttack(EntityLivingBase mob, EntityPlayer p)`
  > {@code LivingEntity.canAttack} for a player: not peaceful, not invulnerable, not a spectator, alive.
- **L92-L92** [Javadoc] → `private boolean targetable(EntityLivingBase target, boolean combat)`
  > {@code TargetingConditions} with the follow range; visibility scaling unless it is the attack target.
- **L119-L119** [Javadoc] → `private static double visibility(EntityLivingBase target)`
  > {@code getVisibilityPercent}: sneaking 0.8; invisible 0.7 times the armor worn (at least 0.1).
- **L150-L150** [Javadoc] → `void updateActivity()`
  > {@code updateActivity}: fight only with a target and while it can move.
- **L243-L243** [Javadoc] → `private static int[] shuffled(Random rand, int[] weights)`
  > {@code ShufflingList.shuffle}: each entry ordered by -random^(1/weight). @return the indices in order
- **L289-L289** [Javadoc] → `boolean inReach(EntityLivingBase target)`
  > {@code isWithinMeleeAttackRange}: its box grown by the reach across touches the target's.
- **L294-L294** [Javadoc] → `private void lookAtTarget()`
  > {@code LookAtTargetSink(45, 90)}.
- **L338-L338** [Javadoc] → `private void moveToTarget()`
  > {@code MoveToTargetSink}: paths to the walk target, repathing when it has moved.

### `CreakingContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingContent.java`

- **L30-L30** [Javadoc] → `public static final int EGG_PRIMARY`
  > 1.21.4's spawn egg colors (the creaking's gray and orange).
- **L48-L48** [Javadoc] → `public static final ItemTrigger HEART_TRANSPLANTED`
  > 1.21.6's <i>Heart Transplanter</i>: placing a heart that wakes or sleeps between its logs, or the log that completes one.
- **L58-L58** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.
- **L96-L99** [Javadoc] → `public static boolean transplants(World world, BlockPos pos, IBlockState placed)`
  > The advancement's three criteria: a heart placed awake or dormant, or a pale oak log placed in line with a
  > heart of the same axis that has another such log on its far side.

### `CreakingFxMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingFxMessage.java`

- **L26-L26** [Javadoc] → `double[] data`
  > TRAIL: x, y, z, tx, ty, tz, duration per entry; CRUMBLE: x, y, z, dx, dy, dz.

### `CreakingHeartHook`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/CreakingHeartHook.java`

- **L46-L46** [Javadoc] → `static final class State`
  > Vanilla's transient fields, per tile.
- **L90-L90** [Javadoc] → `public static boolean tick(TileEntity heart, NBTTagCompound link)`
  > Every server tick while the heart is not uprooted. @return whether a creaking is linked
- **L148-L148** [Javadoc] → `public static int signal(TileEntity heart, NBTTagCompound link)`
  > The comparator output: 15 at the heart, falling to 0 at 32 blocks; 0 without a creaking.
- **L162-L162** [Javadoc] → `public static void removed(TileEntity heart, NBTTagCompound link, @Nullable Entity by)`
  > The heart was broken by a player or blown up: the creaking dies as if killed.
- **L198-L198** [Javadoc] → `static EntityCreaking protector(World world, NBTTagCompound link, State s)`
  > {@code getCreakingProtector}.
- **L223-L223** [Javadoc] → `public static int emitter(TileEntity heart)`
  > The hurt call's ticks left (100 after a player hits the creaking, 0 when quiet); for tests.
- **L229-L229** [Javadoc] → `public static EntityCreaking creaking(TileEntity heart)`
  > The linked creaking, if loaded; for tests.
- **L236-L236** [Javadoc] → `public static boolean isProtector(TileEntity heart, EntityCreaking creaking)`
  > {@code isProtector}: the creaking's own check, every tick.
- **L250-L250** [Javadoc] → `static EntityCreaking spawnProtector(WorldServer world, BlockPos heart)`
  > {@code spawnProtector}: {@code SpawnUtil.trySpawnMob} with 5 tries, 16 across, 8 up and down, on top of a collider that is not leaves.
- **L277-L277** [Javadoc] → `static boolean moveToPossibleSpawnPosition(World world, int range, BlockPos.MutableBlockPos pos)`
  > {@code SpawnUtil.moveToPossibleSpawnPosition} with {@code ON_TOP_OF_COLLIDER_NO_LEAVES}.
- **L295-L295** [Javadoc] → `static void creakingHurt(TileEntity heart)`
  > {@code creakingHurt}: a player hurt the creaking; the heart calls for it.
- **L317-L317** [Javadoc] → `private static void spreadResin(TileEntity heart)`
  > The resin half of {@code creakingHurt} is stream 14's, by name.
- **L338-L338** [Javadoc] → `static void emitParticles(WorldServer world, TileEntity heart, NBTTagCompound link, State s, int count, boolean toCreaking)`
  > {@code emitParticles}: trails between the creaking's box and the heart's block (orange to it, gray from it).
- **L363-L363** [Javadoc] → `static void removeProtector(TileEntity heart, NBTTagCompound link, @Nullable DamageSource source)`
  > {@code removeProtector}: null tears the creaking down; a damage source kills it with the twitching death.

### `EntityCreaking`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/EntityCreaking.java`

- **L81-L81** [Javadoc] → `static final byte EVENT_INVULNERABLE`
  > Entity events: vanilla's 66 (the invulnerable flash) and 4 (an attack); 20 is 1.12.2's poof.
- **L91-L91** [Javadoc] → `public int attackAnimationStart`
  > Client animation states (1.21's {@code AnimationState}: the tick each started, or MIN_VALUE).
- **L132-L132** [Javadoc] → `public void setTransient(BlockPos home)`
  > {@code setTransient}: bound to a heart, with its path costs.
- **L192-L192** [Javadoc] → `EntityPlayer blameSourceForDamage(DamageSource source)`
  > {@code blameSourceForDamage}: the last attacker and the player behind the damage, as a real hurt would set them.
- **L232-L232** [Javadoc] → `public void notifyDataManagerChange(DataParameter<?> key)`
  > {@code fireImmune}: a heart's creaking (1.12.2's flag is a final getter over a field, set here on both sides).
- **L265-L265** [Javadoc] → `public void onLivingUpdate()`
  > {@code aiStep}'s own part, before 1.12.2's living update.
- **L329-L329** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > {@code updateWalkAnimation}: the walk runs faster than 1.12.2's (up to 3, from 25 times the distance).
- **L356-L356** [Javadoc] → `public void tearDown()`
  > {@code tearDown}: crumbles into pale oak wood and an awake heart, with the death sound, and is gone.
- **L385-L385** [Javadoc] → `public void creakingDeathEffects(DamageSource source)`
  > {@code creakingDeathEffects}: dies to the damage (kill credit, drops) with the twitch sound.
- **L406-L406** [Javadoc] → `public boolean playerIsStuckInYou()`
  > {@code playerIsStuckInYou}: a player's eyes inside the creaking for more than 4 heart updates.
- **L427-L427** [Javadoc] → `public boolean checkCanMove()`
  > {@code checkCanMove}.
- **L458-L458** [Javadoc] → `static boolean wearsDisguise(EntityPlayer p)`
  > {@code #gaze_disguise_equipment}: a carved pumpkin on the head.
- **L464-L464** [Javadoc] → `public boolean isLookingAtMe(EntityPlayer p)`
  > {@code isLookingAtMe(player, 0.5, false, true, eyes, feet + 0.5, between)}.
- **L479-L482** [Javadoc] → `static boolean seesThrough(World world, Vec3d from, Vec3d to)`
  > {@code hasLineOfSight} with {@code ClipContext.Block.VISUAL}: 128 blocks at most, and glass, stained glass,
  > panes and iron bars (whose visual shape is empty) let the look through.
- **L508-L508** [Javadoc] → `private static Vec3d exit(BlockPos pos, Vec3d start, Vec3d dir)`
  > Where a ray from {@code start} going {@code dir} leaves the unit cube at {@code pos}.
- **L582-L582** [Javadoc] → `private void checkEyeBlink()`
  > {@code checkEyeBlink}: the twitching creaking's eyes flicker, slower as it dies.
- **L731-L731** [Javadoc] → `static final class Navigation extends PathNavigateGround`
  > {@code CreakingPathNavigation}: stops while frozen; its paths stay within 32 blocks of home.
- **L752-L752** [Javadoc] → `public static final class HomeNodeProcessor extends WalkNodeProcessor`
  > {@code HomeNodeEvaluator}: a node farther than 32 blocks from home, and no nearer than the creaking, is blocked.
- **L770-L773** [Javadoc] → `protected boolean canBeRidden(Entity vehicle)`
  > 1.21.11's {@code #cannot_be_pushed_onto_boats}: a boat bumping into the creaking does not pick it up. 1.12.2's boat
  > seats any small enough mob but a water mob or a player.

### `IllagersFleeCreaking`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/IllagersFleeCreaking.java`

- **L45-L45** [Javadoc] → `static void add(EntityCreature mob, int priority, double walk, double sprint)`
  > Once per mob: a mob read from disk joins again on every load.
- **L55-L55** [Javadoc] → `public static final class Avoid extends EntityAIAvoidEntity<EntityCreaking>`
  > 1.21.4's {@code AvoidEntityGoal<Creaking>}.

### `CreakingClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/client/CreakingClient.java`

- **L8-L8** [Javadoc] → `public final class CreakingClient`
  > The creaking stream's renderer; called from the mod's pre-init on a client only.

### `CreakingParticles`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/client/CreakingParticles.java`

- **L11-L11** [Javadoc] → `public final class CreakingParticles`
  > Client side of {@code CreakingFxMessage}: the trail and block crumble particles.
- **L19-L19** [Javadoc] → `public static void schedule(final byte kind, final int color, final int count, final int stateId, final double[] data)`
  > From the network thread: spawn on the client thread.
- **L43-L43** [Javadoc] → `static void crumble(Minecraft mc, World world, int count, int stateId, double[] d)`
  > {@code block_crumble}: terrain particles that do not move, living 1-10 ticks.
- **L62-L62** [Javadoc] → `static final class Trail extends Particle`
  > 1.21.4's {@code TrailParticle}: glides to its target, arriving as it dies; full bright, size 0.26.
- **L86-L86** [Javadoc] → `private static float scale(int channel, float f)`
  > {@code ARGB.scaleRGB}: a channel times a factor, clamped to 255.

### `CreakingPoser`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/client/CreakingPoser.java`

- **L31-L38** [Javadoc] → `public void pose(float walkPos, float walkSpeed, float ageInTicks, float headYaw, float headPitch, boolean canMove, int attackStart, int invulnerableStart, int deathStart)`
  > {@code setupAnim}: reset every part, turn the head, then the walk (only while it can move, by the walk
  > position and speed) and the attack, invulnerable and death animations (each from the tick it started, or
  > {@link Integer#MIN_VALUE} when stopped).
  >
  > @param walkPos 1.21's {@code walkAnimationPos} (1.12.2's interpolated {@code limbSwing})
  > @param walkSpeed 1.21's {@code walkAnimationSpeed} (1.12.2's interpolated {@code limbSwingAmount}, at most 1)
- **L57-L57** [Javadoc] → `private void apply(AnimationDefinition def, int start, float ageInTicks)`
  > {@code KeyframeAnimation.apply(AnimationState, ageInTicks)}: the time since it started, at 50 ms a tick.

### `ModelCreaking`

`src/main/java/com/canoestudio/retrofuturetrickytrials/creaking/client/ModelCreaking.java`

- **L68-L68** [Javadoc] → `private AnimatedPart part(String name)`
  > A part at the poser's pivot for that name.
- **L109-L109** [Javadoc] → `void renderHeadOnly(float scale)`
  > The eyes layer: the head alone ({@code createEyesLayer} keeps only the head), in the pose just set.

### `DecorContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/DecorContent.java`

- **L39-L39** [Javadoc] → `public static final String SHERD_ORE`
  > The ore name Trails &amp; Tales' decorated pot recipe takes sherds by.
- **L41-L41** [Javadoc] → `public static final String TRIM_TEMPLATE_ORE`
  > The ore name our trim templates carry, for Trails &amp; Tales' smithing table.
- **L47-L47** [Javadoc] → `static final Object[][] DISCS`
  > Disc name, comparator signal, rarity: 1.21.11's jukebox songs and items.
- **L77-L77** [Javadoc] → `public static void registerBlocks(RegistryEvent.Register<Block> event)`
  > The first registry event: the two new patterns join the enum before anything reads it.
- **L183-L183** [Javadoc] → `public static void postInit()`
  > Post-init: the new patterns move behind their items in Village &amp; Pillage's loom.

### `DecorEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/DecorEvents.java`

- **L41-L41** [Javadoc] → `private static BlockPos placing`
  > Where the painting item is being used this tick on the server: the block the painting will hang from.
- **L46-L46** [Javadoc] → `private static String placingName`
  > The custom name of the painting item being used there, or null.
- **L53-L57** [Javadoc] → `public static void placeVariant(PlayerInteractEvent.RightClickBlock event)`
  > A painting that carries its variant ({@link PaintingItems}) hangs that picture, as 1.19.4's
  > {@code HangingEntityItem.useOn} does: on a side face the player may edit, and only where it fits (otherwise the
  > item stays in hand). Runs on both sides, like the item's own use, which it replaces.
- **L141-L146** [Javadoc] → `public static Entity choose(World world, BlockPos pos, EnumFacing facing, EntityPainting vanilla, Random random)`
  > 1.21's {@code Painting.create} over 1.12.2's paintings and ours: the largest that fit, one at random.
  >
  > @param vanilla a vanilla painting at this spot, set to the chosen art when a vanilla one wins
  > @return {@code vanilla}, a new painting of ours, or null when nothing fits
- **L198-L198** [Javadoc] → `static void setFacing(EntityPainting painting, EnumFacing facing)`
  > {@code updateFacingWithBoundingBox} is protected; it sizes the box from the current art.
- **L234-L234** [Javadoc] → `static boolean killedByPlayer(EntityLivingBase entity)`
  > 1.21's {@code killed_by_player}: a player hurt it within the last 100 ticks.

### `ItemDecorDisc`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/ItemDecorDisc.java`

- **L21-L21** [Javadoc] → `public int comparatorSignal()`
  > @return the comparator signal from a jukebox playing this disc (1.21's {@code comparator_output})
- **L26-L26** [Javadoc] → `public SoundEvent music()`
  > @return the disc's sound event (vanilla's getter is client-only)

### `ItemTrimTemplate`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/ItemTrimTemplate.java`

- **L24-L24** [Javadoc] → `public String pattern()`
  > @return the trim pattern's name, such as {@code flow}

### `LoomPatterns`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/LoomPatterns.java`

- **L30-L33** [Javadoc] → `static Item item(@Nullable BannerPattern pattern, @Nullable String description, EnumRarity rarity)`
  > @param description the design's name in Village &amp; Pillage's English fallback, or null for an item with no
  >                    description line (1.21.2's two)
- **L47-L47** [Javadoc] → `static void gridItems()`
  > Without Village &amp; Pillage's items, ours become the grid recipe's pattern items.
- **L61-L61** [Javadoc] → `static List<BannerPattern> needItems()`
  > @return the patterns that need an item in 1.21's loom and are ours to move
- **L72-L72** [Javadoc] → `static void arrangeLoom()`
  > Moves {@link #needItems} out of Village &amp; Pillage's free patterns. Post-init, before any loom is used.
- **L123-L123** [Javadoc] → `private static boolean setStaticInt(Field field, int value)`
  > Writes a static final int (its class has just been initialized, so no code has read it yet).

### `PaintingItems`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/PaintingItems.java`

- **L25-L25** [Javadoc] → `public static final class Entry`
  > One placeable painting: 1.12.2's art or one of ours.
- **L43-L43** [Javadoc] → `public EntityHanging create(World world, BlockPos pos, EnumFacing facing)`
  > The painting this entry hangs at {@code pos} (the block in front of the wall), sized for its picture.
- **L79-L79** [Javadoc] → `public static List<Entry> all()`
  > Every placeable painting, in creative order.
- **L84-L84** [Javadoc] → `public static String artName(EntityPainting.EnumArt art)`
  > 1.12.2's art title as its modern id: {@code SkullAndRoses} becomes {@code skull_and_roses}.
- **L89-L89** [Javadoc] → `public static String bare(String id)`
  > A variant id without its {@code minecraft:} namespace.
- **L105-L105** [Javadoc] → `public static Entry of(ItemStack stack)`
  > The variant a painting item carries, or null for a random painting (no variant, or one we do not know).
- **L115-L118** [Javadoc] → `public static void subItems(Item item, CreativeTabs tab, NonNullList<ItemStack> items)`
  > Patch P26 (docs/PATCHES.md): {@code ItemHangingEntity.getSubItems}, after 1.12.2's own entry. Adds the variant
  > paintings after the random one.
- **L137-L140** [Javadoc] → `public static ItemStack pickedResult(Entity entity)`
  > Patch P27 (docs/PATCHES.md): the head of {@code Entity.getPickedResult}. A vanilla painting gives its variant;
  > null runs 1.12.2's body (a plain painting).

### `PaintingNames`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/PaintingNames.java`

- **L23-L23** [Javadoc] → `public static volatile boolean forceSince263`
  > For the self-tests: 26.3's parts without Game Drops Backport installed.
- **L29-L29** [Javadoc] → `public static boolean since263()`
  > @return true when 26.3's named paintings apply: Game Drops Backport (26.x) is installed
- **L34-L34** [Javadoc] → `public static void name(@Nullable Entity painting, ItemStack stack)`
  > Placing: the item's custom name goes on the painting it hangs (1.20.5's createDefaultStackConfig).
- **L41-L41** [Javadoc] → `public static ItemStack drop(EntityHanging painting)`
  > @return the item a painting breaks into: a painting, with the painting's custom name from 26.3
- **L50-L54** [Javadoc] → `public static void itemJoin(EntityJoinWorldEvent event)`
  > 1.12.2's {@code EntityPainting.onBroken} drops {@code new ItemStack(Items.PAINTING)} right after the painting is
  > set dead, through {@code EntityHanging.entityDropItem}: 0.15 blocks out from the wall, at the painting's height.
  > That item joining the world, exactly there, gets the dead painting's name.
- **L76-L76** [Javadoc] → `private static boolean droppedBy(EntityHanging painting, EntityItem item)`
  > @return true when the item stands where {@code EntityHanging.entityDropItem(stack, 0)} puts the painting's drop

### `Paintings`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/Paintings.java`

- **L10-L10** [Javadoc] → `public static final class Variant`
  > One painting: its name (texture {@code textures/painting/<name>.png}) and its size in blocks.

### `Patterns`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/Patterns.java`

- **L32-L32** [Javadoc] → `static String fileName(BannerPattern pattern)`
  > {@code getFileName} is client-only; the field is not.
- **L37-L37** [Javadoc] → `static void setGridItem(BannerPattern pattern, ItemStack item)`
  > Sets the item a crafting-grid banner recipe needs for this pattern (1.12.2's creeper head, say).

### `DecorClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/client/DecorClient.java`

- **L8-L8** [Javadoc] → `public final class DecorClient`
  > Client side of stream 9: the painting renderer.

### `PaintingNameplate`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/client/PaintingNameplate.java`

- **L25-L25** [Javadoc] → `public static final double DISTANCE`
  > 26.3's {@code extractNameTags} distance for an entity: 64 blocks.
- **L28-L28** [Javadoc] → `public static volatile String lastDrawn`
  > For the client self-test: the name last drawn, and on which frame count.
- **L35-L35** [Javadoc] → `public static Entity shown(Minecraft mc)`
  > @return the painting whose name 26.3 shows now, or null
- **L49-L49** [Javadoc] → `public static boolean shows(@Nullable Entity entity, Entity viewer)`
  > 26.3's rule for a painting under the crosshair, seen by the viewer.

### `RenderModernPainting`

`src/main/java/com/canoestudio/retrofuturetrickytrials/decor/client/RenderModernPainting.java`

- **L69-L69** [Javadoc] → `private void draw(EntityModernPainting painting, int width, int height, boolean front)`
  > The picture (front) or the back and four edges, one block-sized cell at a time.
- **L121-L121** [Javadoc] → `private void setLightmap(EntityModernPainting painting, float cx, float cy)`
  > 1.12.2's {@code RenderPainting.setLightmap}: the light of the block behind this cell.

### `EffectEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/EffectEvents.java`

- **L62-L62** [Javadoc] → `private static final Map<Entity, Boolean> WEBBED_SERVER`
  > Entities whose last move was slowed by a web while they had Weaving; one map per side.
- **L66-L66** [Javadoc] → `private static final Map<EntityLivingBase, Integer> SENT`
  > Server: entities with one of our effects, or whose clients still draw one, and what was last sent.
- **L80-L80** [Javadoc] → `static List<EffectPotion> ours()`
  > @return the four effects in 1.21's order; empty when the stream is off
- **L146-L146** [Javadoc] → `static void onRemoved(EntityLivingBase entity)`
  > 1.21's {@code triggerOnDeathMobEffects} for our effects (the entity's others don't act on removal).
- **L171-L176** [Javadoc] → `static Set<BlockPos> weave(World world, Random random, BlockPos pos)`
  > 1.21's {@code spawnCobwebsRandomlyAround}: 15 random spots of {@code BlockPos.randomInCube(random, 15,
  > pos, 1)}, the first 2-3 distinct ones that are replaceable over a sturdy top.
  >
  > @return the cobwebs placed
- **L208-L211** [Javadoc] → `private static void web(EntityLivingBase entity)`
  > Weaving in cobwebs: 1.21's web slows a Weaving entity to (0.5, 0.25, 0.5) of its move, 1.12.2's to (0.25,
  > 0.05, 0.25). After a web-slowed move the rest is moved again, through the same collision as any move.
- **L261-L261** [Javadoc] → `static int slimesToSpawn(int cramming, int nearby, int count)`
  > 1.21's {@code numberOfSlimesToSpawn}: all of them without a cramming limit, else what fits under it.
- **L266-L266** [Javadoc] → `static List<EntitySlime> ooze(World world, EntityLivingBase entity)`
  > @return the slimes spawned
- **L298-L301** [Javadoc] → `static void burst(World world, EntityLivingBase entity)`
  > 1.21's wind charge explosion from the middle of the body: radius 3 + 0-2, the wind charge's 1.22
  > knockback, the large gust, the breeze's burst sound. The dying entity is not pushed.
- **L312-L312** [Javadoc] → `public static void hurt(LivingHurtEvent event)`
  > After every other handler, so only a hit that really lands counts (1.21 calls onMobHurt after the damage).
- **L323-L323** [Javadoc] → `static List<EntitySilverfish> infest(EntityLivingBase entity)`
  > @return the silverfish released (none 90% of the time)
- **L361-L364** [Javadoc] → `static int particleState(EntityLivingBase entity)`
  > What watching clients draw for this entity: bits 0-3 our visible effects in 1.21's order, bit 4 all
  > effects ambient, bits 8-15 how many other effects show particles (the swirl's share of the draws).
- **L388-L388** [Javadoc] → `static int swirlColor(EntityLivingBase entity)`
  > The swirl color of the entity's other effects only (0, no swirl, if there are none).
- **L400-L400** [Javadoc] → `public static void worldTick(TickEvent.WorldTickEvent event)`
  > After every entity's update and before the entity tracker sends their data: color and particle state.
- **L460-L460** [Javadoc] → `static int sentState(EntityLivingBase entity)`
  > @return the particle state last sent for this entity (for the tests)

### `EffectPotion`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/EffectPotion.java`

- **L21-L21** [Javadoc] → `public String shortName()`
  > @return the short name, such as {@code weaving}

### `EffectsContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/EffectsContent.java`

- **L25-L25** [Javadoc] → `public static final int DURATION`
  > 1.21's potion duration for all four: 3:00.
- **L28-L28** [Javadoc] → `static final String COBWEB_PLACE`
  > The cobweb placing sound of 1.21's level event 3018.
- **L30-L30** [Javadoc] → `static final String BURST_SOUND`
  > Wind Charged's burst sound (1.21's {@code BREEZE_WIND_CHARGE_BURST}); its files ship with the breeze stream.
- **L98-L98** [Javadoc] → `public static void init()`
  > Brewing recipes; from init, once every stream's items exist.
- **L113-L113** [Javadoc] → `private static void startMix(Ingredient ingredient, PotionType potion)`
  > 1.21's {@code PotionBrewing.Builder.addStartMix}: water to mundane, awkward to the potion.
- **L119-L119** [Javadoc] → `static SoundEvent sound(String name)`
  > @return our sound event of this name (registered above)

### `EffectsClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/client/EffectsClient.java`

- **L36-L36** [Javadoc] → `private static final Map<Integer, Integer> STATES`
  > entity id -> particle state, client thread only
- **L56-L56** [Javadoc] → `public static void drawIcon(String name, int x, int y, float alpha)`
  > Draws an effect's 18x18 icon at the given screen point, then puts the inventory sheet back.
- **L67-L67** [Javadoc] → `public static void schedule(final int entityId, final int state)`
  > From the network thread.
- **L158-L158** [Javadoc] → `private static boolean shown(Minecraft mc, World world, double x, double y, double z)`
  > 1.12.2's {@code RenderGlobal} rule for a plain particle: within 32 blocks, and the particle setting.

### `ParticleItemCrumb`

`src/main/java/com/canoestudio/retrofuturetrickytrials/effects/client/ParticleItemCrumb.java`

- **L7-L7** [Javadoc] → `final class ParticleItemCrumb extends ParticleBreaking`
  > 1.21's {@code BreakingItemParticle} without a set speed ({@code item_cobweb}, {@code item_slime}).

### `BlockBushPlant`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockBushPlant.java`

- **L52-L52** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > {@code FireflyBushBlock.animateTick}.

### `BlockDryGrass`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockDryGrass.java`

- **L32-L32** [Javadoc] → `public EnumPlantType getPlantType(IBlockAccess world, BlockPos pos)`
  > Desert, so another mod's sand that answers for desert plants holds dry grass too.

### `BlockSegmented`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockSegmented.java`

- **L32-L32** [Javadoc] → `private static PropertyInteger building`
  > Set by the constructor before createBlockState runs: which amount property this instance uses.
- **L112-L112** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > {@code SegmentableBlock.getStateForPlacement}: the first piece faces away from the placer.
- **L126-L126** [Javadoc] → `public boolean canBlockStay(World world, BlockPos pos, IBlockState state)`
  > Leaf litter stands on any sturdy top face ({@code LeafLitterBlock.canSurvive}).
- **L163-L163** [Javadoc] → `public void grow(World world, Random rand, BlockPos pos, IBlockState state)`
  > {@code FlowerBedBlock.performBonemeal}.
- **L174-L174** [Javadoc] → `public static boolean canAddTo(IBlockState state, Item held)`
  > @return true if one more piece can be added to this state

### `BlockVegetation`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/BlockVegetation.java`

- **L34-L38** [Javadoc] → `BlockVegetation(Material material, MapColor color, SoundType sound, AxisAlignedBB box, boolean replaceable, boolean shearsOnly)`
  > @param box        the outline, before any offset
  > @param replaceable 1.21.5's {@code replaceable()}: placing a block here replaces the plant
  > @param shearsOnly the loot table drops the plant only to shears or Silk Touch
- **L48-L48** [Javadoc] → `static AxisAlignedBB column(double width, double minY, double maxY)`
  > {@code Block.column(width, minY, maxY)} in sixteenths.
- **L55-L55** [Javadoc] → `protected boolean canSustainBush(IBlockState state)`
  > {@code VegetationBlock.mayPlaceOn}: {@code #dirt} or farmland.
- **L77-L80** [Javadoc] → `public void harvestBlock(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity te, ItemStack stack)`
  > The loot table's {@code match_tool shears or silk_touch} for a shears-only plant: 1.12.2's shears break a
  > non-{@code IShearable} block as any tool would, so the drop is given here, once.
- **L103-L103** [Javadoc] → `static boolean isDirtTag(IBlockState state)`
  > {@code #dirt}: dirt, coarse dirt and podzol, grass, mycelium, moss and pale moss, rooted dirt, mud.
- **L110-L110** [Javadoc] → `static boolean isSandTag(IBlockState state)`
  > {@code #sand}: sand, red sand, suspicious sand.
- **L116-L116** [Javadoc] → `static boolean isTerracottaTag(IBlockState state)`
  > {@code #terracotta}: terracotta and the sixteen colors (1.12.2's hardened clay).
- **L122-L122** [Javadoc] → `static boolean isDryVegetationSoil(IBlockState state)`
  > {@code #dry_vegetation_may_place_on}: {@code #sand}, {@code #terracotta}, {@code #dirt}, farmland.
- **L127-L127** [Javadoc] → `static boolean isPlainDirt(IBlockState state)`
  > 1.12.2's coarse dirt and podzol are dirt variants; every variant is {@code #dirt}.
- **L145-L145** [Javadoc] → `static boolean sturdyTop(IBlockAccess world, BlockPos pos)`
  > {@code isFaceSturdy(UP)}.
- **L151-L154** [Javadoc] → `static BlockPos spreadable(World world, BlockPos pos, IBlockState state, List<EnumFacing> order)`
  > {@code BonemealableBlock.getSpreadableNeighbourPos}: the first horizontal neighbor, in this order, that is
  > empty and where {@code state} could stand; null if none.
- **L167-L167** [Javadoc] → `static List<EnumFacing> horizontal()`
  > {@code Direction.Plane.HORIZONTAL}: north, east, south, west.
- **L177-L177** [Javadoc] → `static List<EnumFacing> shuffledHorizontal(Random rand)`
  > {@code Direction.Plane.HORIZONTAL.shuffledCopy(random)}: {@code Util.shuffle}, from the end.

### `FallenTrees`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FallenTrees.java`

- **L31-L31** [Javadoc] → `public enum Fallen`
  > The four fallen trees of 1.21.5 ({@code TreeFeatures.FALLEN_*}): trunk, length, and whether the stump gets vines.
- **L59-L59** [Javadoc] → `static final class Selector`
  > One tree selector of 1.21.5: its count, and its entries in order (a null kind is a tree of the terrain's).
- **L66-L66** [Javadoc] → `Selector(int count, boolean weighted, Object... entries)`
  > Count {@code count} nine times in ten and {@code count + 1} one time in ten, or exactly {@code count}.
- **L78-L78** [Javadoc] → `int count(Random rand, int bigWeight)`
  > The count, as {@code weighted_list}: {@code data: count, weight: w0; data: count+1, weight: 1}.
- **L87-L87** [Javadoc] → `static final Map<String, Selector> SELECTORS`
  > Selector name -> its count weights (nine in ten, or nineteen in twenty for plains) and entries.
- **L119-L119** [Javadoc] → `static boolean dropsLitter(String selector)`
  > The selectors whose trees (all but the fallen ones) drop leaf litter: the forest's and the dark forest's.
- **L131-L135** [Javadoc] → `static void fallenTreeAttempts(World world, Random rand, BlockPos origin, String selectorName, String biomeFeature)`
  > Runs a selector's placement and draws as 1.21.5 does ({@code count}, {@code in_square}, water depth 0,
  > OCEAN_FLOOR, the biome), but places only the attempts that pick a fallen tree: the other entries are the
  > terrain's trees, which it has placed itself.
- **L166-L166** [Javadoc] → `static boolean saplingSurvives(World world, BlockPos pos)`
  > {@code would_survive <sapling>}: every fallen tree's sapling stands on {@code #dirt} or farmland.
- **L176-L181** [Javadoc] → `public static void place(World world, Random rand, BlockPos origin, Fallen kind)`
  > {@code FallenTreeFeature.place}: an upright one-block stump at {@code origin} (vines on its sides for oak and
  > jungle), and, two or three blocks away in a random direction, a log lying on the ground, its length minus two
  > blocks long, if it fits along valid tree positions with no more than two blocks of it over a gap; mushrooms on
  > one log in ten (red two times in three).
- **L241-L241** [Javadoc] → `private static void trunkVines(World world, Random rand, BlockPos log)`
  > {@code TrunkVineDecorator} on one log: each side two times in three, a vine hanging up to four more down.
- **L257-L257** [Javadoc] → `private static void vine(World world, BlockPos pos, PropertyBool side)`
  > {@code TreeDecorator.Context.placeVine}.
- **L275-L275** [Javadoc] → `static boolean validTreePos(World world, BlockPos pos)`
  > {@code TreeFeature.validTreePos}: air, or a block in {@code #replaceable_by_trees}.
- **L294-L300** [Javadoc] → `public static void leafLitter(World world, Random rand, Collection<BlockPos> trunk)`
  > The two {@code place_on_ground} decorators of 1.21.5's leaf-litter trees, around the lowest logs of one tree:
  > 96 tries within 4 blocks across and 2 up or down of one to three pieces, then 150 tries within 2 and 2 of one
  > to four. A piece lands on top of a full opaque block, in air or vines, with nothing but leaves above.
  >
  > @param trunk the tree's lowest logs (one for most trees, four for a dark oak)
- **L353-L357** [Javadoc] → `public static void litterUnderTrees(World world, Random rand, BlockPos origin)`
  > 1.12.2's decoration: every tree standing in the decorated square (a log on {@code #dirt}, the lowest of its
  > column) gets its leaf litter, a dark oak's four trunk logs as one tree. Runs before the fallen trees of the same
  > chunk, which 1.21.5 does not give litter.

### `FallingLeaves`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FallingLeaves.java`

- **L24-L27** [Javadoc] → `public static final float CHANCE`
  > The chance per display tick, {@code Blocks.java}'s {@code new TintedParticleLeavesBlock(0.01F, ...)} for oak, birch,
  > jungle, acacia, dark oak and mangrove, and the azaleas' {@code UntintedParticleLeavesBlock(0.01F, ...)}.
- **L30-L30** [Javadoc] → `public static final int AZALEA`
  > {@code Blocks.AZALEA_LEAVES}' particle color, {@code -9399763}.
- **L33-L33** [Javadoc] → `private static final Set<ResourceLocation> OWN_PARTICLES`
  > Leaves whose own mod draws their own falling leaves.
- **L40-L40** [Javadoc] → `private static final Set<ResourceLocation> AZALEA_LEAVES`
  > Caves & Cliffs Backport's azalea leaves: no block color handler, 26.3's fixed color.
- **L46-L46** [Javadoc] → `private static final IBlockState NONE`
  > Stands for "no tinted leaf" in {@link #SOURCES}, which cannot hold null.
- **L57-L57** [Javadoc] → `public static boolean on()`
  > The stream is on and {@code flora.fallingLeaves} is set.
- **L62-L65** [Javadoc] → `public static IBlockState source(IBlockState state)`
  > @return the leaves this block's falling leaves are judged by (the primitive leaves of a Dynamic Trees leaves
  >         block, otherwise the state itself), or {@code null} where no tinted leaf falls
- **L97-L97** [Javadoc] → `public static Integer fixedColor(IBlockState source)`
  > @return the fixed particle color for these leaves, or {@code null} to take the block color handler's tint 0
- **L103-L103** [Javadoc] → `static IBlockState primitive(IBlockState state)`
  > A Dynamic Trees {@code BlockDynamicLeaves}' {@code getProperties(state).getPrimitiveLeaves()}, else the state.

### `FloraBiomes`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraBiomes.java`

- **L121-L125** [Javadoc] → `public static String modernName(@Nullable Biome biome)`
  > @return the biome's 1.21.5 name: 1.12.2's own biomes by the table above, any other mod's biome by its registry
  > path when 1.21.5 has a biome of that name (the family's pale garden, Caves &amp; Cliffs' meadow, Wild Update's
  > mangrove swamp), else null
- **L142-L142** [Javadoc] → `public static List<String> features(@Nullable String biome)`
  > @return this stream's features in a biome (1.21.5 name), in vanilla's order; empty for none
- **L148-L148** [Javadoc] → `static boolean hasLitterTrees(@Nullable Biome biome)`
  > Does the biome's tree selector give its trees leaf litter (the forest, the dark forest)?
- **L158-L158** [Javadoc] → `static boolean has(@Nullable Biome biome, String feature)`
  > The {@code biome} placement filter: does the biome at a position have this placed feature?

### `FloraContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraContent.java`

- **L49-L49** [Javadoc] → `public static BlockBushPlant bush`
  > Null when the stream is off.
- **L67-L67** [Javadoc] → `public static void preInit()`
  > Pre-init: this mod ships these first (1.21.5), so it owns them in Backport Core's table.
- **L75-L78** [Javadoc] → `public static void postInit()`
  > Post-init: leaf litter smelts from any leaves ({@code #leaves}: every {@code treeLeaves} ore, so other mods'
  > leaves too, registered by now), and compost chances go to Village &amp; Pillage's composter.
- **L92-L95** [Javadoc] → `private static void beeFlowers()`
  > Buzzy Bees' {@code BeeFlowers}: wildflowers and the cactus flower are flowers to bees and bee food, as 1.21.5's
  > {@code #bee_attractive} and {@code #bee_food} list them.
- **L185-L188** [Javadoc] → `private static void compost()`
  > The composter is Village &amp; Pillage's 1.14 block (Rule 2): with it installed, every plant here composts at
  > 30%; without it, nothing composts.

### `FloraFeatures`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraFeatures.java`

- **L18-L18** [Javadoc] → `static final int FLAGS`
  > Worldgen block flags: send to clients, no neighbor updates (vanilla's 2).
- **L21-L21** [Javadoc] → `private static final NoiseGeneratorPerlin INFO_NOISE`
  > {@code Biome.BIOME_INFO_NOISE}: one octave of simplex noise seeded 2345 (1.12.2's grass color noise).
- **L27-L36** [Javadoc] → `public static void vegetation(World world, Random rand, BlockPos origin, String biome)`
  > Places every patch of this stream that the biome has, in 1.21.5's order. Tree features (fallen trees, leaf
  > litter under trees) are left to {@link FallenTrees}, since they belong to the terrain's own tree selectors, and
  > the cactus patches to {@link #place}: 1.21.5's {@code patch_cactus_desert} and {@code patch_cactus_decorated} are
  > the older cactus patches with flowers added, so a terrain that places its own calls {@code place} instead.
  >
  > @param origin the north-west corner of the 16x16 square positions are drawn in (1.12.2's decoration: the chunk
  >               corner + 8; a modern generator: the chunk corner); y is ignored
  > @param biome  the biome's 1.21.5 name ({@link FloraBiomes#modernName})
- **L48-L55** [Javadoc] → `public static boolean place(World world, Random rand, BlockPos origin, String feature)`
  > Places one of this stream's placed features by its 1.21.5 name ({@code patch_bush},
  > {@code patch_firefly_bush_near_water}, {@code patch_firefly_bush_swamp}, {@code patch_firefly_bush_near_water_swamp},
  > {@code patch_dry_grass_desert}, {@code patch_dry_grass_badlands}, {@code wildflowers_birch_forest},
  > {@code wildflowers_meadow}, {@code patch_leaf_litter}, {@code patch_cactus_desert}, {@code patch_cactus_decorated}).
  >
  > @return false for a name this stream does not place
- **L136-L139** [Javadoc] → `private static void fireflyNearWater(World world, Random rand, BlockPos origin, String feature, int count, boolean noLeaves)`
  > {@code patch_firefly_bush_near_water(_swamp)}: count, {@code in_square}, the heightmap, the biome, then only where
  > a firefly bush could stand in air with water beside the block under it.
- **L158-L158** [Javadoc] → `public static void patch(World world, Random rand, BlockPos origin, int tries, int xz, int y, Kind kind)`
  > {@code RandomPatchFeature}: tries at a triangular spread around the origin, each through the inner filter.
- **L196-L196** [Javadoc] → `static IBlockState segmented(BlockSegmented block, int index)`
  > The weighted list's entry: north, east, south, west at one, then the same at two, ...
- **L202-L202** [Javadoc] → `static boolean simple(World world, BlockPos pos, IBlockState state)`
  > {@code SimpleBlockFeature}: the state, where it can stand.
- **L213-L216** [Javadoc] → `static void cactusColumn(World world, Random rand, BlockPos origin)`
  > {@code patch_cactus}'s {@code block_column}: 1-3 cacti (biased to the bottom) and, one time in four, a cactus
  > flower on top; the column is cut from the top where the block above a layer is not air (the flower first).
- **L245-L245** [Javadoc] → `static boolean rarity(Random rand, int chance)`
  > {@code rarity_filter}: one time in {@code chance}.
- **L250-L250** [Javadoc] → `static BlockPos square(Random rand, BlockPos origin)`
  > {@code in_square}.
- **L257-L257** [Javadoc] → `static BlockPos filtered(World world, BlockPos pos, String feature)`
  > The {@code biome} filter: the position, if its biome has the feature.
- **L271-L271** [Javadoc] → `static BlockPos motionBlocking(World world, BlockPos column, boolean noLeaves)`
  > MOTION_BLOCKING (or MOTION_BLOCKING_NO_LEAVES): above the highest block that blocks motion or holds a fluid.
- **L286-L286** [Javadoc] → `static BlockPos oceanFloor(World world, BlockPos column)`
  > OCEAN_FLOOR: above the highest block that blocks motion (leaves count).
- **L299-L299** [Javadoc] → `static BlockPos worldSurface(World world, BlockPos column)`
  > WORLD_SURFACE(_WG): above the highest block that is not air.
- **L312-L312** [Javadoc] → `static boolean waterBeside(World world, BlockPos pos)`
  > {@code matching_fluids water} at one of the four sides of this block.

### `FloraGen`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraGen.java`

- **L32-L32** [Javadoc] → `public static void decorate(World world, Random rand, BlockPos corner, String biome)`
  > Everything this stream adds to one 1.12.2 chunk whose biome (at the chunk corner + 16, as 1.12.2 decorates) is given.
- **L53-L53** [Javadoc] → `static void flowerCacti(World world, Random rand, BlockPos origin)`
  > One time in four, a cactus flower on each cactus column in the square that has air above it.

### `FloraHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/FloraHooks.java`

- **L30-L35** [Javadoc] → `public static boolean cactusTick(Block cactus, World world, BlockPos pos, IBlockState state, Random rand)`
  > Called first in {@code BlockCactus.updateTick}; true means it was handled. 1.21.5's random tick: a cactus with
  > air above ages to 15 whatever its height (1.12.2 stops at three tall); at age 8 a flower may open on top, one
  > time in ten (one in four on a cactus three or more tall), where a cactus could grow; at 15 a cactus under three
  > tall grows one taller. Forge's crop events wrap it as they wrap 1.12.2's growth.
- **L79-L83** [Javadoc] → `public static boolean deadBushSoil(IBlockState soil)`
  > Called first in {@code BlockDeadBush.canSustainBush}; true means the ground holds a dead bush. 1.21.5 lets it stand
  > on all of {@code #dry_vegetation_may_place_on}: sand, terracotta, {@code #dirt} (grass and mycelium too) and
  > farmland. False falls through to 1.12.2's own list.
- **L92-L97** [Javadoc] → `public static void displayTick(Block block, IBlockState state, World world, BlockPos pos, Random rand)`
  > Replaces the {@code randomDisplayTick} call in {@code WorldClient}'s ambient loop: the block's own display tick,
  > then 1.21.5's desert sounds for 1.12.2's sand and dead bush, which have no display tick of their own to override,
  > and 1.21.5's falling leaves ({@code TintedParticleLeavesBlock}) for every leaves block, any mod's, that does not
  > draw its own ({@link FallingLeaves}).
- **L116-L116** [Javadoc] → `static void sand(World world, BlockPos pos, Random rand)`
  > {@code playAmbientSandSounds}: one time in 2100 under open air, if sand lies around on all four sides.
- **L123-L123** [Javadoc] → `static void deadBush(World world, BlockPos pos, Random rand)`
  > {@code playAmbientDeadBushSounds}: one time in 130 (a third as often on red sand or terracotta).
- **L136-L136** [Javadoc] → `static boolean dryVegetationSounds(World world, BlockPos pos)`
  > {@code shouldPlayDesertDryVegetationBlockSounds}: this block and the one under it are sand or terracotta.
- **L141-L141** [Javadoc] → `private static boolean triggersDry(IBlockState state)`
  > {@code #triggers_ambient_desert_dry_vegetation_block_sounds}: terracotta, sand, red sand.
- **L150-L150** [Javadoc] → `private static boolean sandAround(World world, BlockPos pos)`
  > {@code shouldPlayAmbientSandSound}, as vanilla counts it.
- **L166-L166** [Javadoc] → `private static boolean columnHasSand(World world, BlockPos pos)`
  > {@code columnContainsTriggeringBlock}: sand at the surface of this column, near this height.

### `ItemSegmented`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/ItemSegmented.java`

- **L54-L58** [Javadoc] → `public BlockPos addTarget(World world, BlockPos pos, EnumFacing facing, @Nullable EntityPlayer player)`
  > The block a click adds one piece to: the clicked block, or the block the click would place into, while it is
  > this item's block, not yet full, and the player is not sneaking; null when the click places a new block (or
  > nothing).
- **L71-L75** [Javadoc] → `public boolean canPlaceBlockOnSide(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack)`
  > The client asks this before it sends a click to the server (as it does for slabs): without it, a click on
  > wildflowers is refused on the client because wildflowers cannot stand on wildflowers, and adding one never
  > happens in a real game.

### `FloraClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/flora/client/FloraClient.java`

- **L41-L41** [Javadoc] → `private static final TextureAtlasSprite[] LEAF`
  > {@code particles/tinted_leaves.json}: {@code leaf_0} to {@code leaf_11}.
- **L43-L43** [Javadoc] → `private static int[] dryFoliage`
  > {@code DryFoliageColor}'s map; {@code FOLIAGE_DRY_DEFAULT} until it is loaded.
- **L62-L66** [Javadoc] → `public static void fireflyBush(World world, BlockPos pos, Random rand)`
  > {@code FireflyBushBlock.animateTick}: one time in thirty at night (day time 12600 to 23400, as 1.21.11's day
  > timeline sets {@code firefly_bush_sounds}) under open sky, the buzz; seven times in ten where the light is 13 or
  > lower, a firefly somewhere within 5 blocks across and 5 up.
- **L88-L95** [Javadoc] → `public static void fallingLeaf(IBlockState state, IBlockState source, World world, BlockPos pos, Random rand)`
  > {@code FallingParticlesLeavesBlock.makeFallingLeavesParticles} with 26.3's chance for every tinted leaves block
  > ({@link FallingLeaves#CHANCE}): one time in a hundred, when the block below has no full top face, a {@code tinted_leaves}
  > particle just under the leaves ({@code ParticleUtils.spawnParticleBelow}), colored as the leaves are drawn
  > ({@code getClientLeafTintColor}: the block color handler's tint 0, or white where there is none).
  >
  > @param source the leaves the particle is judged by ({@link FallingLeaves#source})
- **L118-L118** [Javadoc] → `public static int spawned`
  > How many falling leaves this client has made, and the last one's color; the client self-test reads them.
- **L130-L130** [Javadoc] → `private static boolean openAbove(World world, BlockPos pos)`
  > MOTION_BLOCKING_NO_LEAVES at the column is at or below the bush: nothing but leaves over it.
- **L144-L144** [Javadoc] → `public static void dryGrass(World world, BlockPos pos, Random rand)`
  > {@code playAmbientDryGrassSounds}: one time in 200 on sand or terracotta two deep, the wind, at the player.
- **L168-L168** [Javadoc] → `static int dryFoliage(Biome biome)`
  > {@code DryFoliageColor.get}: the color map at the biome's temperature and downfall, as foliage's.
- **L194-L194** [Javadoc] → `static int averageDryFoliage(IBlockAccess world, BlockPos pos)`
  > {@code BiomeColors.getAverageDryFoliageColor}, over the 3x3 around the block as 1.12.2 averages grass.
- **L251-L255** [Javadoc] → `static final class Firefly extends Particle`
  > 1.21.11's {@code FireflyParticle}: lives 200-300 ticks, fades in over its first 30% and out over its last half,
  > glows (its light rises over the first 10% and falls over the last 30%), wanders off in a new direction one tick
  > in twenty, speeds up sideways when it bumps into something above or below, and goes when it enters a block.

### `BlockDriedGhast`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/BlockDriedGhast.java`

- **L156-L156** [Javadoc] → `void spawnGhastling(World world, BlockPos pos, IBlockState state)`
  > The block goes (its water stays), and a ghastling hatches at its bottom center, facing the block's way.
- **L195-L195** [Javadoc] → `static boolean isSoulGround(IBlockState state)`
  > Soul sand and Nether Update's soul soil (1.21's {@code triggers_ambient_dried_ghast_block_sounds}).

### `DriedGhastSources`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/DriedGhastSources.java`

- **L41-L41** [Javadoc] → `static final int GENERATOR_WEIGHT`
  > After Core's structure driver (weight 0).
- **L44-L44** [Javadoc] → `public static int placed`
  > The fossils that got one, for the self-test.
- **L99-L104** [Javadoc] → `public static boolean place(World world, StructureBoundingBox box, StructureBoundingBox area)`
  > 1.21.6's {@code placeDriedGhast} for one fossil's box: the spot is the same whichever chunk asks, so only the one
  > holding it ({@code area}) places.
  >
  > @return true if it placed one

### `EntityHappyGhast`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/EntityHappyGhast.java`

- **L52-L52** [Javadoc] → `static final double[][] SEATS`
  > 1.21's passenger attachments, front, left, back, right, turned with the body.
- **L54-L54** [Javadoc] → `static final double PLAYER_SEAT_DROP`
  > A player sits 0.6 below the attachment point (1.21's player vehicle attachment).
- **L62-L62** [Javadoc] → `static final double CLOUD_HEIGHT`
  > 1.12.2's overworld clouds are drawn at y 128; 1.21 counts the 4 blocks above that height as "in the clouds".
- **L74-L74** [Javadoc] → `private Boolean setUpAsChild`
  > The child state the controls were last set up for, so they change only when it does.
- **L76-L76** [Javadoc] → `private Entity dismounted`
  > On a client, the local player who just got off, to be put on top until the server's teleport arrives.
- **L129-L129** [Javadoc] → `private void adultSetup()`
  > 1.21's {@code adultGhastSetup}: the ghast's move and look controls and its goals.
- **L137-L137** [Javadoc] → `private void babySetup()`
  > 1.21's {@code babyGhastSetup}: a flying move control, a flying navigation and the baby's behaviors.
- **L149-L149** [Javadoc] → `private void setLookHelper(net.minecraft.entity.ai.EntityLookHelper helper)`
  > 1.12.2's look helper is private, set as the creaking's is.
- **L176-L176** [Javadoc] → `public void setHarness(ItemStack stack)`
  > Puts a harness on (or takes it off with an empty stack), with the harness's equip sound.
- **L190-L190** [Javadoc] → `public boolean canWearHarness()`
  > 1.21's {@code canUseSlot(BODY)}: an adult that is alive.
- **L204-L207** [Javadoc] → `boolean shear(EntityPlayer player, EnumHand hand, ItemStack shears)`
  > Shears take the harness off, dropped at the middle of the four seats (4 above the feet), with the harness's
  > unequip sound; not while anyone rides, nor while sneaking (1.21.6's {@code attemptToShearEquipment}).
- **L322-L322** [Javadoc] → `public Vec3d dismountLocation()`
  > 1.21's dismount location: the middle of the ghast's top.
- **L327-L330** [Javadoc] → `public net.minecraft.util.EnumFacing getAdjustedHorizontalFacing()`
  > 1.12.2's {@code EntityLivingBase.dismountEntity} looks for ground around the rider in this direction; with none it
  > puts the rider at the vehicle's x and z on its top ({@code minY + height}), which is 1.21's dismount location.
- **L337-L340** [Javadoc] → `public boolean canBeSteered()`
  > 1.12.2's {@code EntityLiving.canPassengerSteer} also asks this: with a controlling player (harness on, not on
  > its still timeout) the rider's client flies it and the server follows its vehicle-move packets.
- **L346-L346** [Javadoc] → `public Entity getControllingPassenger()`
  > The first passenger steers when it is a player, the ghast wears a harness and is not on its still timeout.
- **L372-L372** [Javadoc] → `public Vec3d seat(int index)`
  > @return seat {@code index}'s offset from the ghast's feet, turned with its body (1.21's attachment points)
- **L390-L390** [Javadoc] → `public double getYOffset()`
  > 1.21's riding offset when the ghast itself rides something.
- **L421-L425** [Javadoc] → `static final double STANDING_TOLERANCE`
  > 1.21 reaches 1.0E-5 below the top: its server sends exact positions while the ghast is still. 1.12.2's player
  > stands on the client's copy of the ghast, which trails the server's by the tracker's interpolation and rounding,
  > so a rising ghast would never see the player on it; this reaches half a block below the top instead.
- **L428-L428** [Javadoc] → `boolean scanPlayerAboveGhast()`
  > A player (not riding a happy ghast) standing on top or just above, within a block of its sides.
- **L445-L452** [Javadoc] → `public static boolean liftOntoTop(EntityPlayer player)`
  > A player whose feet are within {@link #STANDING_TOLERANCE} below the top of a stopped adult is put on the top. The
  > player's own side runs this (the client for a real player): 1.12.2's copy of the ghast catches up with the
  > server's stopping point over a few ticks and can rise into a player standing on it, and 1.12.2's collision ignores a
  > box the player is already inside, so the player would sink through. 1.21's exact positions do not need this.
  >
  > @return whether the player was lifted
- **L475-L475** [Javadoc] → `void stopInPlace()`
  > 1.21's {@code stopInPlace}.
- **L487-L490** [Javadoc] → `public AxisAlignedBB getCollisionBoundingBox()`
  > Solid like a boat while it stays still; on a client also to a player at or above its top (so one can land on
  > it); never as a ghastling or dead (1.21's {@code canBeCollidedWith}).
- **L511-L511** [Javadoc] → `public AxisAlignedBB getCollisionBox(Entity other)`
  > A ridden ghast bumps into other ghasts that have riders (1.21: {@code isVehicle() && other instanceof HappyGhast}).
- **L557-L560** [Javadoc] → `private boolean holdsQuadLeash()`
  > 1.21.6's quad leash: a horse (not a llama) leashed to this ghast makes it a leash holder, which shows the ropes
  > on its harness. 1.12.2 draws one lead from the holder's center.
- **L577-L580** [Javadoc] → `public boolean isPlayerControlled()`
  > 1.21's {@code Mob.updateControlFlags} switches off goals that move, look or jump while a player steers; every goal
  > of the happy ghast is one, so its goals stand down (1.12.2's control flags only hold while another goal runs).
- **L595-L595** [Javadoc] → `void checkRestriction()`
  > 1.21's {@code checkRestriction}: home is where it is, moved when it strays 16 past the radius.
- **L607-L607** [Javadoc] → `void continuousHeal()`
  > 1 health every 600 ticks, every 20 in rain or snow or in the clouds.
- **L617-L617** [Javadoc] → `static boolean precipitationAt(World world, BlockPos pos)`
  > 1.21's {@code precipitationAt(pos) != NONE}: raining, open to the sky, and rain or snow falling there.
- **L626-L626** [Javadoc] → `public boolean isInClouds()`
  > In the overworld's cloud layer (1.21: between the cloud height and 4 above it).
- **L688-L688** [Javadoc] → `public void flyRidden(EntityPlayer rider)`
  > One tick of flight under a rider: 1.21's {@code getRiddenInput} and {@code travel}.
- **L694-L697** [Javadoc] → `public static Vec3d riddenInput(float strafe, float forward, float pitch, boolean jumping, double flyingSpeed)`
  > 1.21's {@code getRiddenInput}: strafe as pressed; forward goes where the rider looks (back at half speed,
  > mirrored), jump adds 0.5 up; all scaled by 3.9 times the flying speed.
- **L718-L718** [Javadoc] → `void tickRidden(EntityPlayer rider)`
  > 1.21's {@code tickRidden}: turns 8% of the way to the rider's yaw each tick and takes half their pitch.
- **L739-L739** [Javadoc] → `void travelFlying(float strafe, float vertical, float forward)`
  > 1.21's {@code travelFlying} with the happy ghast's speed (flying speed x 5/3) in water, lava and air alike.

### `GhastAi`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/GhastAi.java`

- **L46-L46** [Javadoc] → `static void adultGoals(EntityHappyGhast ghast)`
  > 1.21's adult goals: float (3), tempt (4), float around (5).
- **L54-L54** [Javadoc] → `static void babyGoals(EntityHappyGhast ghast)`
  > A ghastling has no goals: its brain runs from {@link Brain} instead.
- **L66-L66** [Javadoc] → `static boolean tempts(EntityHappyGhast ghast, ItemStack stack)`
  > What tempts it: snowballs, and harnesses too for an adult without one.
- **L94-L94** [Javadoc] → `static final class FloatGoal extends EntityAIBase`
  > 1.21's {@code HappyGhastFloatGoal}: jumps out of water and lava, unless on its still timeout.
- **L116-L116** [Javadoc] → `static final class TemptGoal extends EntityAIBase`
  > 1.21's {@code TemptGoal.ForNonPathfinders}: flies at a random point on the line to the player's eyes.
- **L167-L167** [Javadoc] → `static final class RandomFloatAroundGoal extends EntityAIBase`
  > 1.21's {@code Ghast.RandomFloatAroundGoal}: a new spot when there is none, it is reached, or it is 60 away.
- **L261-L261** [Javadoc] → `private static Set<Block> avoids`
  > Blocks the adult keeps away from (1.21's {@code happy_ghast_avoids}; the family's copies when installed).
- **L281-L285** [Javadoc] → `static final class MoveHelper extends EntityMoveHelper`
  > 1.21's {@code GhastMoveControl} (careful): every 2-6 ticks a push of flying speed x 5/3 toward the wanted spot,
  > if the spot and everything a block around it is clear of solid blocks, fluids and avoided blocks, and the way
  > there is clear; stopped in place while on its still timeout.
- **L354-L354** [Javadoc] → `private boolean clearAt(World world, BlockPos pos, @Nullable AxisAlignedBB sweep, boolean inWater, boolean inLava)`
  > 1.21's {@code blockTraversalPossible}; {@code sweep} null for the check around the destination.
- **L380-L383** [Javadoc] → `static final class LookHelper extends EntityLookHelper`
  > 1.21's {@code HappyGhastLookControl}: on its still timeout it squares up to the nearest quarter turn (so it is
  > a level platform), else faces what it was told to look at for 2 ticks, else the way it moves.
- **L446-L446** [Javadoc] → `static void faceMovementDirection(EntityLiving mob)`
  > 1.21's {@code Ghast.faceMovementDirection}, without an attack target.
- **L458-L458** [Javadoc] → `static final class BabyMoveHelper extends EntityMoveHelper`
  > 1.21's {@code FlyingMoveControl(mob, 180, true)}: turns up to 90 degrees a tick, hovers when it has nowhere to go.
- **L506-L506** [Javadoc] → `static final Set<String> FOLLOWABLE`
  > 1.21's {@code followable_friendly_mobs}, by registry path (vanilla's and the family's).
- **L511-L516** [Javadoc] → `static final class Brain extends EntityAIBase`
  > {@code HappyGhastAi} as one goal: core (swim; panic at 2x for 100-120 ticks after a hurt; look at the look target
  > for 45-90 ticks; walk to the walk target; the temptation cooldown) and idle in order (follow a snowball at 1.25 to 3
  > blocks; follow the nearest visible player, then the nearest visible adult friendly mob, from 3 to 16 blocks at
  > 1.1; else fly to a random spot within 10 at 1.0, or to the look target).
- **L639-L639** [Javadoc] → `private boolean followable(Entity e)`
  > BabyFollowAdult(3..16): from 3 to 17 blocks away.
- **L721-L721** [Javadoc] → `private void moveToTarget()`
  > MoveToTargetSink: path to the walk target, drop it once within reach or when no path is found.
- **L757-L757** [Javadoc] → `static boolean causesPanic(DamageSource source)`
  > 1.21's {@code panic_causes}: what hurts it from outside, not starving, drowning or the void.
- **L763-L767** [Javadoc] → `private static final WalkNodeProcessor NODES`
  > 1.21's {@code AirAndWaterRandomPos.getPos}: ten tries at a spot up to {@code horizontal} away within 90 degrees of
  > where it looks, {@code vertical} up or down plus {@code yOffset}, moved up out of solid blocks, kept within home;
  > the best by path weight.

### `GhastContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/GhastContent.java`

- **L47-L47** [Javadoc] → `public static final int EGG_PRIMARY`
  > Spawn egg colors, the two commonest of 1.21.6's egg texture (its white body and gray face).
- **L69-L72** [Javadoc] → `static final SoundType DRIED_GHAST_SOUND`
  > 1.21's {@code SoundType.DRIED_GHAST}: its break, step and fall; no place or hit sound (the block plays its own
  > place sound, dry or in water).
- **L77-L77** [Javadoc] → `public static final ItemTrigger PLACED_IN_WATER`
  > 1.21.6's <i>Stay Hydrated!</i>: a dried ghast placed into water.
- **L81-L81** [Javadoc] → `public static final Map<String, ItemHarness> HARNESSES`
  > color name (white, orange, ...) -> harness
- **L94-L94** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.
- **L101-L101** [Javadoc] → `public static String colorName(EnumDyeColor color)`
  > 1.21's color names (light_blue, light_gray), not 1.12.2's (lightBlue, silver).
- **L187-L187** [Javadoc] → `public static void onPlace(BlockEvent.PlaceEvent event)`
  > <i>Stay Hydrated!</i>: a player places a dried ghast that holds water.
- **L198-L202** [Javadoc] → `public static void onPlayerTick(TickEvent.PlayerTickEvent event)`
  > 1.12.2 kicks a player whose vehicle floats for 80 ticks while flight is off; 1.21 exempts flying vehicles
  > ({@code isFlyingVehicle}), the adult happy ghast among them. The count is cleared each tick for its riders,
  > after their movement packets and before the network tick that would kick them.

### `ItemHarness`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/ItemHarness.java`

- **L37-L37** [Javadoc] → `static boolean equip(ItemStack stack, EntityLivingBase target)`
  > 1.21's {@code Equippable.equipOnTarget}: an adult, living happy ghast with no harness takes one off the stack.
- **L52-L52** [Javadoc] → `static final BehaviorDefaultDispenseItem DISPENSE`
  > 1.21's {@code EquipmentDispenseItemBehavior}: onto a happy ghast in front, else dispensed as an item.

### `GhastClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/client/GhastClient.java`

- **L77-L77** [Javadoc] → `static double clippedDistance(Minecraft mc, Entity entity, float partialTicks, double distance)`
  > 1.12.2's {@code orientCamera} distance: the camera pulled in before the nearest block on eight rays.
- **L106-L106** [Javadoc] → `static final class RidingSound extends MovingSound`
  > 1.21.6's {@code RidingEntitySoundInstance} for {@code entity.happy_ghast.riding}.

### `RenderHappyGhast`

`src/main/java/com/canoestudio/retrofuturetrickytrials/ghast/client/RenderHappyGhast.java`

- **L58-L58** [Javadoc] → `private final class HarnessLayer implements LayerRenderer<EntityHappyGhast>`
  > 1.21's {@code SimpleEquipmentLayer} for the happy ghast's body: the harness of the color worn.

### `BarMath`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/BarMath.java`

- **L7-L7** [Javadoc] → `public static final int VISIBLE_DEGREES`
  > {@code LocatorBarRenderer.VISIBLE_DEGREE_RANGE}: dots are shown within 60 degrees either side.
- **L9-L9** [Javadoc] → `public static final int NEAR`
  > {@code WaypointStyle.DEFAULT_NEAR_DISTANCE} and {@code DEFAULT_FAR_DISTANCE}.
- **L12-L12** [Javadoc] → `public static final int SPRITES`
  > The default style's sprites, {@code default_0} to {@code default_3}.
- **L22-L26** [Javadoc] → `public static double yawToPoint(double camX, double camZ, float camYaw, double x, double z)`
  > {@code Vec3iWaypoint} / {@code ChunkWaypoint.yawAngleToCamera}: the angle from the camera's look to the point.
  >
  > @return degrees, -180 to 180; negative is to the left
- **L35-L35** [Javadoc] → `public static double yawToAzimuth(float camYaw, float radians)`
  > {@code AzimuthWaypoint.yawAngleToCamera}.
- **L40-L40** [Javadoc] → `public static boolean visible(double yaw)`
  > @return true when a dot at this angle is drawn
- **L45-L45** [Javadoc] → `public static int dotX(int guiWidth, double yaw)`
  > The dot's x: {@code ceil((guiWidth - 9) / 2) + floor(yaw * 173 / 2 / 60)}.
- **L50-L50** [Javadoc] → `public static int sprite(float distance)`
  > {@code WaypointStyle.sprite} for the default style: 0 nearer than 128, 3 from 332, 1 or 2 between.
- **L61-L61** [Javadoc] → `public static double horizon(float pitch, float fov)`
  > {@code GameRenderer.projectHorizonToScreen}: tan(pitch) / tan(fov / 2).
- **L72-L72** [Javadoc] → `public static int pitchFromHorizon(double horizon)`
  > The chunk and angle waypoints' arrow: down when the horizon is below the screen's bottom edge, up above the top.
- **L80-L85** [Javadoc] → `public static int pitchToPoint(double dx, double dy, double dz, float camYaw, float camPitch, float fov)`
  > {@code Vec3iWaypoint.pitchDirectionToCamera}: the point projected to the screen ({@code projectPointToScreen});
  > off the top or bottom edge an arrow points to it, and behind the camera it always points up or down.
  >
  > @param dx, dy, dz the point minus the camera

### `LocatorBar`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/LocatorBar.java`

- **L28-L28** [Javadoc] → `public static final String RULE`
  > {@code GameRules.LOCATOR_BAR}, under its 1.21.6 name.
- **L46-L46** [Javadoc] → `public static void init()`
  > Invisibility hides its wearer ({@code MobEffects.INVISIBILITY}'s {@code waypoint_transmit_range_hide} modifier).
- **L51-L51** [Javadoc] → `public static boolean rule(World world)`
  > The rule's value: true where a world lacks it.

### `WaypointManager`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/WaypointManager.java`

- **L18-L18** [Javadoc] → `public interface Sender`
  > Where packets go: the network in game, a recorder in the self-test.
- **L23-L23** [Javadoc] → `static final class Connection`
  > One connection ({@code WaypointTransmitter.Entity*Connection}).
- **L84-L84** [Javadoc] → `WaypointMessage update()`
  > @return the update to send, or null when nothing changed
- **L118-L118** [Javadoc] → `private final Map<EntityPlayerMP, Map<EntityLivingBase, Connection>> connections`
  > Receiver to (source to connection). Identity maps: a respawned player is a new object with the same UUID.
- **L127-L133** [Javadoc] → `public void tick(List<EntityPlayerMP> players, boolean ruleOn, int viewDistance)`
  > One tick of the world.
  >
  > @param players      the world's players (fake players excluded by the caller)
  > @param ruleOn       the {@code locatorBar} game rule
  > @param viewDistance the server's view distance in chunks
- **L224-L224** [Javadoc] → `public void breakAll()`
  > {@code breakAllConnections}.
- **L234-L234** [Javadoc] → `public int connection(EntityLivingBase source, EntityPlayerMP receiver)`
  > For the self-test: the kind of connection from a source to a receiver, or -1 for none.
- **L241-L241** [Javadoc] → `public int size()`
  > For the self-test: how many connections there are.

### `WaypointMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/WaypointMessage.java`

- **L21-L21** [Javadoc] → `public int color`
  > RGB, or -1 for none (the client then colors it by the UUID).
- **L23-L23** [Javadoc] → `public byte type`
  > {@link Waypoints#EMPTY}, {@link Waypoints#BLOCK}, {@link Waypoints#CHUNK} or {@link Waypoints#AZIMUTH}.
- **L25-L25** [Javadoc] → `public int x`
  > BLOCK: x, y, z; CHUNK: chunk x, z.
- **L29-L29** [Javadoc] → `public float angle`
  > AZIMUTH: radians.
- **L65-L65** [Javadoc] → `static WaypointMessage remove(UUID id)`
  > {@code removeWaypoint}: an untrack with an empty waypoint.

### `Waypoints`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/Waypoints.java`

- **L29-L29** [Javadoc] → `public static final double MAX_RANGE`
  > {@code Waypoint.MAX_RANGE}.
- **L31-L31** [Javadoc] → `public static final float REALLY_FAR_DISTANCE`
  > {@code WaypointTransmitter.REALLY_FAR_DISTANCE}: beyond this a waypoint is only a direction.
- **L33-L33** [Javadoc] → `public static final float AZIMUTH_STEP`
  > {@code EntityAzimuthConnection.update}: half a degree, in radians.
- **L36-L39** [Javadoc] → `public static final IAttribute TRANSMIT_RANGE`
  > {@code Attributes.WAYPOINT_TRANSMIT_RANGE}: how far an entity shows on others' locator bars. 0 by default,
  > 6e7 for players ({@code Player.createAttributes}). Its tooltip key is vanilla's.
- **L42-L42** [Javadoc] → `public static final IAttribute RECEIVE_RANGE`
  > {@code Attributes.WAYPOINT_RECEIVE_RANGE}: how far a player sees others on its locator bar.
- **L46-L46** [Javadoc] → `public static final UUID HIDE_ID`
  > {@code Waypoint.WAYPOINT_TRANSMIT_RANGE_HIDE_MODIFIER}: -1, multiply total (1.12.2's operation 2).
- **L48-L48** [Javadoc] → `public static final UUID CROUCH_ID`
  > {@code ServerPlayer.WAYPOINT_TRANSMIT_RANGE_CROUCH_MODIFIER}.
- **L50-L50** [Javadoc] → `public static final UUID INVISIBILITY_ID`
  > The invisibility effect's modifier ({@code MobEffects.INVISIBILITY}, {@code effect.waypoint_transmit_range_hide}).
- **L56-L56** [Javadoc] → `public static final byte EMPTY`
  > The four kinds of {@code TrackedWaypoint}, in vanilla's order.
- **L65-L65** [Javadoc] → `public static void addAttributes(EntityPlayer player)`
  > Gives a player the two attributes with {@code Player.createAttributes}' values (once per entity).
- **L80-L80** [Javadoc] → `public static boolean transmits(EntityLivingBase entity)`
  > {@code LivingEntity.isTransmittingWaypoint}.
- **L85-L85** [Javadoc] → `public static boolean receives(EntityPlayer player)`
  > {@code ServerPlayer.isReceivingWaypoints}.
- **L90-L93** [Javadoc] → `public static boolean hidesWearer(ItemStack head)`
  > 1.21.6's {@code Waypoint.addHideAttribute} items worn on the head: the carved pumpkin (1.12.2's pumpkin) and every
  > mob head (1.12.2's skull item, and another mod's {@code carved_pumpkin} or {@code piglin_head}).
- **L110-L110** [Javadoc] → `public static boolean crouching(EntityPlayer player)`
  > {@code Entity.isCrouching}: 1.12.2's sneak, except while flying, gliding or sleeping (no crouching pose then).
- **L115-L118** [Javadoc] → `public static void updateModifiers(EntityPlayer player)`
  > Applies the transient hide modifiers vanilla applies: the crouch one ({@code ServerPlayer.updatePlayerAttributes})
  > and the head item's ({@code ItemAttributeModifiers} on the head slot). Invisibility's comes from the effect.
- **L147-L150** [Javadoc] → `public static boolean ignores(EntityLivingBase source, EntityPlayerMP receiver)`
  > {@code WaypointTransmitter.doesSourceIgnoreReceiver}: a spectator receiver sees everyone; a spectator source, a
  > source carrying the receiver, or one at least {@code min(transmit, receive)} away is not shown.
- **L163-L163** [Javadoc] → `public static boolean reallyFar(EntityLivingBase source, EntityPlayerMP receiver)`
  > {@code WaypointTransmitter.isReallyFar}.
- **L168-L171** [Javadoc] → `public static boolean chunkVisible(int chunkX, int chunkZ, EntityPlayerMP receiver, int viewDistance)`
  > {@code WaypointTransmitter.isChunkVisible}: the chunk is within the receiver's view distance (1.12.2 sends a
  > square of chunks around the player's chunk).
- **L176-L180** [Javadoc] → `public static int connectionType(EntityLivingBase source, EntityPlayerMP receiver, int viewDistance)`
  > {@code LivingEntity.makeWaypointConnectionWith}'s choice.
  >
  > @return {@link #AZIMUTH}, {@link #CHUNK} or {@link #BLOCK}, or -1 for no connection
- **L191-L191** [Javadoc] → `public static float azimuth(EntityLivingBase source, EntityPlayerMP receiver)`
  > {@code EntityAzimuthConnection}'s angle, in radians: receiver minus source, turned 90 degrees clockwise.
- **L199-L204** [Javadoc] → `public static int teamColor(EntityLivingBase source)`
  > {@code Waypoint.Icon.cloneAndAssignStyle}'s color: the team's color, black shown as dark gray, none without a
  > team or a team with no color.
  >
  > @return the RGB color, or -1 for none
- **L218-L218** [Javadoc] → `public static int rgb(TextFormatting color)`
  > {@code ChatFormatting}'s colors, the same table 1.12.2's font renderer builds; -1 for a non-color.
- **L234-L234** [Javadoc] → `public static int idColor(UUID id)`
  > The color a waypoint without one is drawn in: {@code ARGB.setBrightness(ARGB.color(255, uuid.hashCode()), 0.9F)}.

### `ClientWaypoints`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/client/ClientWaypoints.java`

- **L16-L16** [Javadoc] → `public final class ClientWaypoints`
  > {@code ClientWaypointManager}: the waypoints the server sent, by UUID.
- **L20-L20** [Javadoc] → `static final class Tracked`
  > One {@code TrackedWaypoint}.
- **L40-L40** [Javadoc] → `public static void receive(byte operation, UUID id, int color, byte type, int x, int y, int z, float angle)`
  > Called by {@link WaypointMessage.Handler} on the network thread; applied on the client thread.
- **L77-L77** [Javadoc] → `public void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event)`
  > The waypoints go with the connection.

### `LocatorBarHud`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/client/LocatorBarHud.java`

- **L45-L45** [Javadoc] → `private static final int UNREADY`
  > {@code LocalPlayer.experienceDisplayStartTick}'s two waiting values.
- **L48-L48** [Javadoc] → `public static volatile int frames`
  > For a look in game: frames the bar was drawn.
- **L50-L50** [Javadoc] → `public static volatile int lastHeads`
  > For the client self-test: players drawn as heads on the last frame ({@code locatorBar.playerHeads}).
- **L59-L62** [Javadoc] → `public void tick(TickEvent.ClientTickEvent event)`
  > {@code LocalPlayer.setExperienceValues}: a change shows the experience bar for 100 ticks. The values the server
  > sends as a player joins or respawns (its first 20 ticks) do not, as vanilla skips the first packet.
- **L125-L125** [Javadoc] → `private static void background(Minecraft mc, int left, int top)`
  > {@code hud/locator_bar_background}: a 12 x 5 nine-slice sprite (5 pixels each end, the middle tiled) at 182 x 5.
- **L135-L135** [Javadoc] → `private static void level(FontRenderer font, int width, int height, int level)`
  > {@code ContextualBarRenderer.renderExperienceLevel}: as 1.12.2's level text.
- **L214-L217** [Javadoc] → `private static double[] blockTarget(Minecraft mc, ClientWaypoints.Tracked w, float partial)`
  > {@code Vec3iWaypoint.position}: the player's eyes while it is loaded within 3 blocks (Manhattan) of the sent
  > position, else the block's center.
- **L233-L233** [Javadoc] → `private static double distanceSq(ClientWaypoints.Tracked w, Entity e)`
  > {@code TrackedWaypoint.distanceSquared}: infinite for an angle; a chunk's middle at the entity's height.
- **L244-L244** [Javadoc] → `private float fov(Minecraft mc, float partial)`
  > {@code GameRenderer.getFov(camera, partial, true)}: 1.12.2's {@code EntityRenderer.getFOVModifier}.

### `LocatorClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/client/LocatorClient.java`

- **L7-L7** [Javadoc] → `public final class LocatorClient`
  > Stream 18's client side: the waypoints the server sends and the bar that shows them.

### `PlayerHeads`

`src/main/java/com/canoestudio/retrofuturetrickytrials/locator/client/PlayerHeads.java`

- **L25-L25** [Javadoc] → `private static final float[] SCALES`
  > The face's size against the nearest one's, per dot sprite (the dots are 7, 5, 5 and 3 pixels across).
- **L28-L28** [Javadoc] → `private static Field textures`
  > {@code NetworkPlayerInfo.playerTextures}: holds the skin once it has downloaded.
- **L36-L36** [Javadoc] → `static ResourceLocation skin(Minecraft mc, UUID id)`
  > @return the player's downloaded skin, or null while it has not loaded (or for a waypoint that is no player)
- **L61-L61** [Javadoc] → `static void draw(Minecraft mc, ResourceLocation skin, UUID id, int x, int top, int sprite, int color)`
  > Draws the head where {@code LocatorBarHud} would draw the dot's 9 x 9 sprite at {@code (x, top - 2)}.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturetrickytrials/lookfeel/LookAndFeel.java`

- **L20-L23** [Javadoc] → `public static final String[] OLDER_MENU_TRACKS`
  > The menu tracks of the versions before 1.21, by vanilla path, whichever backport plays them (Core 1.2.0's removal
  > by path); vanilla 1.21 has none of them.
- **L39-L39** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides: hands Core 1.21.x's pieces.
- **L69-L69** [Javadoc] → `public static void init()`
  > Init, both sides: the spawner's 1.21.2 sounds.
- **L74-L74** [Javadoc] → `static List<String> lines(String resource)`
  > @return the jar resource's non-blank lines, or none when it is missing

### `SpawnerSounds`

`src/main/java/com/canoestudio/retrofuturetrickytrials/lookfeel/SpawnerSounds.java`

- **L12-L12** [Javadoc] → `public static final SoundType SPAWNER`
  > 1.21.11's {@code SoundType.SPAWNER}.

### `BlockHeavyCore`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/BlockHeavyCore.java`

- **L19-L19** [Javadoc] → `static final Material METAL`
  > Metal that any hand can mine, as 1.21's heavy core is.

### `EnchantmentMace`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/EnchantmentMace.java`

- **L19-L19** [Javadoc] → `private final boolean damageSet`
  > In 1.21's {@code exclusive_set/damage}: not with Sharpness, Smite, Bane, Impaling or each other.
- **L64-L64** [Javadoc] → `static boolean inDamageSet(Enchantment e)`
  > 1.21's damage set: Sharpness, Smite, Bane of Arthropods, Impaling (any mod's, by name), Density, Breach.

### `ItemMace`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/ItemMace.java`

- **L39-L39** [Javadoc] → `static final float[] WIND_BURST`
  > Wind Burst's knockback multiplier per level (1.21.11's lookup; beyond III, 1.5 + 0.35 a level).
- **L76-L76** [Javadoc] → `public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment)`
  > At the enchanting table also Smite, Bane of Arthropods and Fire Aspect, as 1.21's tags allow.
- **L95-L95** [Javadoc] → `static boolean canSmash(EntityLivingBase attacker)`
  > @return true if this attacker's hit is a smash attack
- **L100-L100** [Javadoc] → `static float smashBonus(float fall)`
  > The smash's bonus damage for a fall, before Density.
- **L150-L150** [Javadoc] → `static void knockback(World world, EntityLivingBase attacker, EntityLivingBase target, float fall)`
  > 1.21's smash knockback: everything living within 3.5 blocks of the target but the two of them and the wielder's own.
- **L171-L171** [Javadoc] → `static boolean takes(Enchantment e)`
  > For the anvil: every enchantment a mace takes (see {@link MaceEvents#acceptsOnMace}).

### `LittleMaidMace`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/LittleMaidMace.java`

- **L54-L54** [Javadoc] → `private static final Map<EntityLivingBase, Boolean> SMASHING`
  > Maids whose current hit smashes, and whether the fall was made up.
- **L57-L57** [Javadoc] → `static final String CATEGORY`
  > The file category; the same keys the earlier {@code @Config} fields wrote, so their values carry over.
- **L60-L60** [Javadoc] → `public static boolean enabled`
  > {@code mace.littlemaid.enabled}: fencer maids take the mace. Read at load complete.
- **L62-L62** [Javadoc] → `public static int smashChance`
  > {@code mace.littlemaid.smashChance}: percent of a maid's mace hits that smash.
- **L64-L64** [Javadoc] → `public static double smashHeight`
  > {@code mace.littlemaid.smashHeight}: the fall, in blocks, a chance smash hits as.
- **L70-L76** [Javadoc] → `public static void install()`
  > Load complete: reads the settings, then, with LittleMaidReengaged installed, joins the mace to its triggers.
  >
  > <p>The settings live in retrofuturetrickytrials.cfg but not in {@code ModConfig}: a compat for one mod that few
  > packs use stays off Backport Core's settings screen (which lists {@code @Config} fields) and is edited in the
  > file only. They are kept in Forge's own Configuration for the file, so its saves keep them.
- **L139-L139** [Javadoc] → `private static Configuration forgeConfiguration()`
  > Forge's own Configuration for this mod's {@code @Config} file (package-private in ConfigManager).
- **L152-L152** [Javadoc] → `static String addFencerTrigger(Item item) throws ReflectiveOperationException`
  > @return which trigger list took the mace, or one that already had it
- **L190-L190** [Javadoc] → `static boolean isFriend(EntityLivingBase maid, Entity e)`
  > Her master, other maids, her master's pets, and whatever her own friend-or-foe check calls a friend.
- **L218-L218** [Javadoc] → `public static final class Events`
  > Event handlers, registered only with LittleMaidReengaged loaded.
- **L221-L221** [Javadoc] → `public void beforeMace(LivingHurtEvent event)`
  > Before {@link MaceEvents#onHurt} (HIGH): a chance smash makes up the fall it reads.
- **L252-L252** [Javadoc] → `public void afterMace(LivingHurtEvent event)`
  > After every other handler: the smash's sound, dust, knockback and Wind Burst, and the fall ends.
- **L293-L293** [Javadoc] → `static void smash(final EntityLivingBase maid, EntityLivingBase target, ItemStack mace, float fall)`
  > {@link ItemMace#hitEntity}'s effects, for a maid.
- **L321-L321** [Javadoc] → `static void knockback(World world, EntityLivingBase maid, EntityLivingBase target, float fall)`
  > {@link ItemMace#knockback}, sparing the maid's friends.

### `MaceContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/MaceContent.java`

- **L25-L25** [Javadoc] → `public static final EnumEnchantmentType MACE`
  > Maces only.
- **L72-L75** [Javadoc] → `public static void remapEnchantments(RegistryEvent.MissingMappings<Enchantment> event)`
  > These enchantments go by vanilla's ids ({@code minecraft:density}), as current Java lists them: a world saved
  > with this mod's old ids keeps its enchanted items.

### `MaceEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mace/MaceEvents.java`

- **L34-L34** [Javadoc] → `public static final ValueTrigger MACE_SMASH`
  > {@code retrofuturetrickytrials:mace_smash}: a smash attack's damage, for <i>Over-Overkill</i>.
- **L37-L37** [Javadoc] → `private static final Map<EntityLivingBase, EntityPlayerMP> SMASHED`
  > Targets hit by a smash this tick, so the damage event knows it was one.
- **L40-L40** [Javadoc] → `public static final String MACE_SMASH_TYPE`
  > 1.21.2's {@code damage_type/mace_smash.json} message id.
- **L43-L43** [Javadoc] → `private static final Map<EntityLivingBase, DamageSource> SMASH_SOURCES`
  > Targets hit by a smash this tick (by anyone), and the hit's source.
- **L46-L46** [Javadoc] → `private static final Map<DamageSource, String> RENAMED`
  > Sources renamed to {@code mace_smash} for a killing smash, and the type each had.
- **L52-L52** [Javadoc] → `static boolean acceptsOnMace(Enchantment e)`
  > The enchantments 1.21 puts on a mace beyond those 1.12.2's types already allow.
- **L89-L92** [Javadoc] → `static float breached(EntityLivingBase target, float amount, int level)`
  > @return the hit that, after vanilla's armor step, leaves what armor working at (1 - 0.15 x level) of its
  > strength would have left of {@code amount}
- **L134-L140** [Javadoc] → `static void renameForDeath(DamageSource source)`
  > 1.21.2's mace hits a smash with {@code damageSources().mace(attacker)}: death message
  > {@code death.attack.mace_smash} ("%1$s was smashed by %2$s", {@code .item} with a named mace). 1.12.2's player
  > attack makes its own source, so a killing smash's is renamed here, after every other damage handler and just
  > before the combat tracker records it; the death message reads it from there. The name goes back before drops
  > ({@link #onDrops}), so drop rules asking for a {@code player} kill still see one.
- **L230-L230** [Javadoc] → `static int rarityCost(Enchantment.Rarity rarity)`
  > 1.12.2's anvil multipliers: common 1, uncommon 2, rare 4, very rare 8.

### `EntityParched`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/EntityParched.java`

- **L29-L33** [Javadoc] → `private boolean inDaylightCheck`
  > True from the start of {@link #onLivingUpdate} until 1.12.2's daylight check in {@code AbstractSkeleton} is past
  > (the next call it makes is {@link #updateArmSwingProgress}), so that check cannot set it on fire. Fire from
  > anything else (lava, fire blocks, Fire Aspect) comes later in the tick or from elsewhere and still burns it.
- **L81-L81** [Javadoc] → `boolean inDaylightCheck()`
  > @return true while the daylight check runs; for the self-test

### `HorseArmor`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/HorseArmor.java`

- **L45-L45** [Javadoc] → `public static final class ItemNetheriteHorseArmor extends Item`
  > Netherite horse armor: protection 19, one to a stack.
- **L58-L58** [Javadoc] → `public static void onUpdate(LivingEvent.LivingUpdateEvent event)`
  > A horse wearing netherite gets its toughness and knockback resistance; anything else has them taken off.
- **L67-L67** [Javadoc] → `static void apply(EntityZombieHorse horse, ItemStack armor)`
  > The zombie horse's armor, as {@link EntityHorse#setHorseArmorStack} gives a horse's, with netherite's extras.

### `MountsContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/MountsContent.java`

- **L32-L32** [Javadoc] → `public static final int PARCHED_EGG_PRIMARY`
  > 1.21.11's spawn egg is a texture; its two commonest colors.
- **L43-L43** [Javadoc] → `public static java.util.function.Function<String, Item> lookup`
  > How other streams' items are found: {@link Owners#ours}. The self-test swaps it to stand in for stream 22.
- **L53-L53** [Javadoc] → `public static ItemStack ironSpear()`
  > @return a new iron spear from stream 22, or empty when that stream is absent or off
- **L87-L87** [Javadoc] → `public static void postInit()`
  > From post-init, once every mod's biomes and items exist.
- **L109-L109** [Javadoc] → `static Biome[] deserts()`
  > 1.21.11's desert, in 1.12.2's three: desert, desert hills and the desert M.
- **L114-L114** [Javadoc] → `public static void onCheckSpawn(LivingSpawnEvent.CheckSpawn event)`
  > 1.21.11's {@code Monster.checkSurfaceMonstersSpawnRules}: a natural parched needs the sky.

### `MountsHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/MountsHooks.java`

- **L22-L22** [Javadoc] → `public static final int VANILLA`
  > {@link #zombieHorseInteract}: run 1.12.2's own {@code processInteract}.
- **L24-L24** [Javadoc] → `public static final int CONSUMED`
  > {@link #zombieHorseInteract}: return true.
- **L26-L26** [Javadoc] → `public static final int PASS`
  > {@link #zombieHorseInteract}: return false.
- **L38-L38** [Javadoc] → `public static boolean zombieHorseWearsArmor()`
  > {@code wearsArmor()}: 1.21.11's zombie horse has a body slot ({@code canUseSlot} is true for every slot).
- **L43-L43** [Javadoc] → `public static boolean zombieHorseIsArmor(ItemStack stack)`
  > {@code isArmor(stack)}: any horse armor, as a horse's.
- **L48-L53** [Javadoc] → `public static IEntityLivingData zombieHorseInitialSpawn(EntityZombieHorse horse, int ageBefore, IEntityLivingData data)`
  > {@code onInitialSpawn(difficulty, data)}, after 1.12.2's {@code AbstractHorse.onInitialSpawn} has run: that rolls
  > a baby one time in five on every first spawn (natural, spawn egg, {@code /summon}). 1.21.11's
  > {@code AgeableMob.finalizeSpawn} makes a baby only from the second mob of a group on, and a zombie horse spawns
  > alone (1 x 1), so it never makes one: the age goes back to what it was.
- **L61-L61** [Javadoc] → `public static boolean zombieHorseCanDespawn(EntityZombieHorse horse)`
  > {@code canDespawn()}: 1.21.11's {@code removeWhenFarAway} is true, and a tamed horse is persistent.
- **L66-L66** [Javadoc] → `public static boolean isZombieHorseFood(ItemStack stack)`
  > @return true if this item is 1.21.11's {@code #zombie_horse_food} (a red mushroom)
- **L71-L76** [Javadoc] → `public static int zombieHorseInteract(EntityZombieHorse horse, EntityPlayer player, EnumHand hand)`
  > 1.21.11's {@code ZombieHorse.mobInteract} (with {@code Entity.interact} making it persistent, and
  > {@code AbstractHorse.mobInteract} after it), in 1.12.2's terms.
  >
  > @return {@link #VANILLA}, {@link #CONSUMED} or {@link #PASS}
- **L156-L156** [Javadoc] → `static boolean eat(AbstractHorse horse)`
  > 1.21.11's {@code AbstractHorse.handleEating} for a red mushroom: 3 health, no growth, 3 temper. Server only.

### `Riding`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/Riding.java`

- **L34-L34** [Javadoc] → `static final double ATTACK_REACH`
  > 1.21.11's {@code Mob.DEFAULT_ATTACK_REACH}: sqrt(2.04) - 0.6.
- **L67-L67** [Javadoc] → `static double waterAboveFeet(Entity e)`
  > How deep the water is above its feet, in its column (1.21's {@code getFluidHeight}, for the middle).
- **L108-L108** [Javadoc] → `static AxisAlignedBB attackBox(Entity attacker)`
  > 1.21.11's attack box for a rider; the rider's own box when not riding.
- **L121-L121** [Javadoc] → `public static final class MountedZombieAttack extends EntityAIZombieAttack`
  > A zombie's attack that, while riding, hits whatever touches 1.21.11's attack box.
- **L138-L138** [Javadoc] → `public double reachForTest(EntityLivingBase target)`
  > @return {@link #getAttackReachSqr}, for the self-test

### `ZombieHorses`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/ZombieHorses.java`

- **L64-L64** [Javadoc] → `static final String ROLLED`
  > Forge entity data: the 1.21.11 attributes were rolled.
- **L66-L66** [Javadoc] → `static final String RIDER`
  > Forge entity data: a natural spawn still owes its zombie rider.
- **L68-L68** [Javadoc] → `static final String CHECKED`
  > Forge entity data, between {@code CheckSpawn} and {@code SpecialSpawn}: natural spawning let it through.
- **L82-L82** [Javadoc] → `public static boolean spawnOn()`
  > @return true when this mod's zombie horses spawn on their own (1.21.11), so they count for Monsters Hunted
- **L87-L87** [Javadoc] → `static Biome[] biomes()`
  > 1.21.11's plains and savannas, in 1.12.2's names.
- **L108-L108** [Javadoc] → `static ItemStack armor(AbstractHorse horse)`
  > @return the zombie horse's armor (its chest's slot 1), or empty
- **L114-L114** [Javadoc] → `static boolean mobControlled(Entity mount)`
  > @return true if the first passenger is a mob (1.21.11's {@code isMobControlled})
- **L135-L135** [Javadoc] → `static void roll(EntityZombieHorse horse)`
  > 1.21.11's attributes: 25 health (a full horse stays full) and the rolled speed and jump.
- **L157-L157** [Javadoc] → `static void goals(EntityZombieHorse horse)`
  > 1.21.11's goals: AbstractHorse's, the crazy run skipped while a mob rides, and the red mushroom tempt at 3.
- **L177-L177** [Javadoc] → `static final class RunAroundUnlessMobRides extends EntityAIRunAroundLikeCrazy`
  > 1.21.11's {@code RunAroundLikeCrazyGoal.canUse}: not while a mob rides.
- **L214-L218** [Javadoc] → `static void syncArmor(EntityZombieHorse horse)`
  > Shows the armor in the chest's slot 1 as the horse's chest equipment (synced to clients by 1.12.2's own
  > equipment packets; never dropped, as the chest drops it), and gives its armor value as a horse's armor does,
  > with netherite's toughness and knockback resistance.
- **L227-L227** [Javadoc] → `static void burn(EntityZombieHorse horse)`
  > 1.21.11's {@code Mob.burnUndead} with the body slot as the sun protection.
- **L240-L245** [Javadoc] → `static EntityZombie spawnRider(EntityZombieHorse horse)`
  > 1.21.11's {@code ZombieHorse.finalizeSpawn} for a natural spawn: a zombie rides it, with an iron spear. The
  > zombie's own {@code finalizeSpawn} runs as for a natural zombie: a baby 5% of the time, its armor and the rest.
  > A baby's chicken jockey roll may still mark or spawn a chicken; 1.21.11 leaves that chicken, and the zombie moves
  > to the horse ({@code startRiding} drops the chicken first).
- **L265-L265** [Javadoc] → `public static void onCheckSpawn(LivingSpawnEvent.CheckSpawn event)`
  > Monster rules for a natural zombie horse (1.21.11's {@code Monster.checkMonsterSpawnRules}, in 1.12.2's terms).
- **L283-L283** [Javadoc] → `static boolean monsterRules(EntityLiving mob)`
  > 1.12.2's {@code EntityMob.getCanSpawnHere}: not Peaceful, dark enough, and a block it may spawn on.
- **L303-L309** [Javadoc] → `public static void onSpecialSpawn(LivingSpawnEvent.SpecialSpawn event)`
  > A natural spawn owes a rider, spawned on its first tick (when it is in the world for sure). Forge fires this
  > event with no spawner for natural spawns, but also for spawn eggs and dispensers ({@code ItemMonsterPlacer
  > .spawnCreature}) and this mod's trial spawner; only natural spawning asks {@code CheckSpawn} first, so only a
  > horse {@link #onCheckSpawn} let through gets a rider (1.21.11: NATURAL only, not SPAWN_ITEM_USE, DISPENSER or
  > TRIAL_SPAWNER).
- **L338-L338** [Javadoc] → `public static void onDrops(LivingDropsEvent event)`
  > 1.21.11's {@code entities/zombie}: 0-1 red mushroom (Looting +0-1) for a zombie riding a zombie horse.

### `MountsClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/mounts/client/MountsClient.java`

- **L26-L26** [Javadoc] → `public final class MountsClient`
  > The mounts stream's renderers; called from the mod's pre-init on a client only.
- **L40-L40** [Javadoc] → `static final class RenderParched extends RenderBiped<EntityParched>`
  > The parched: 1.21.11's {@code ParchedRenderer}, a skeleton's armor and held items, its own model and texture.
- **L66-L69** [Javadoc] → `public static final class ArmorLayerInstaller`
  > Puts the armor layer on 1.12.2's zombie horse renderer once the render manager exists (it is built after
  > pre-init).
- **L91-L95** [Javadoc] → `static final class ZombieHorseArmor implements LayerRenderer<EntityZombieHorse>`
  > The zombie horse's horse armor: 1.12.2 draws a horse's armor as one more texture over the same model (its layered
  > texture), so this draws the main model again in the armor's texture. The armor reaches the client as the horse's
  > chest equipment ({@code ZombieHorses.syncArmor}).

### `EntityAbstractNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/EntityAbstractNautilus.java`

- **L52-L52** [Javadoc] → `public static final double MOUNTED_Y_OFFSET`
  > 1.21.11's passenger attachment (1.1375 up) less a player's vehicle attachment (0.6) plus 1.12.2's player offset.
- **L80-L80** [Javadoc] → `float playerJumpPendingScale`
  > The rider's charged jump, waiting for the next ridden tick on the side that moves the nautilus.
- **L83-L83** [Javadoc] → `private boolean equipSounds`
  > Equip sounds are for changes after the first tick, not for loading.
- **L118-L118** [Javadoc] → `static void setLookHelper(EntityLiving mob, net.minecraft.entity.ai.EntityLookHelper helper)`
  > EntityLiving's look helper is private and final; 1.21's nautilus has its own.
- **L180-L180** [Javadoc] → `protected boolean canDespawn()`
  > 1.21.11's {@code removeWhenFarAway}: always, once nothing made it persistent.
- **L207-L207** [Javadoc] → `public boolean isFood(ItemStack stack)`
  > 1.21.11's {@code isFood}: pufferfish to tame a wild adult, else any fish or fish bucket.
- **L217-L217** [Javadoc] → `protected void consumeItemFromStack(EntityPlayer player, ItemStack stack)`
  > 1.21.11's {@code usePlayerItem}: a fish bucket leaves a water bucket.
- **L286-L286** [Javadoc] → `void tryToTame(EntityPlayer player)`
  > 1.21.11's {@code tryToTame}: one in three; hearts or smoke, and the eating sound either way.
- **L331-L331** [Javadoc] → `public boolean canUseEquipment()`
  > 1.21.11's {@code canUseSlot(SADDLE / BODY)}: an alive, tamed adult.
- **L360-L360** [Javadoc] → `boolean tryEquip(EntityPlayer player, ItemStack stack)`
  > Equip on use (1.21.11's {@code Equippable.equipOnInteract}): into an empty slot of a tamed adult.
- **L377-L377** [Javadoc] → `public boolean dispenseEquip(ItemStack stack)`
  > Puts a stack into a slot from a dispenser; false if it cannot go there.
- **L389-L392** [Javadoc] → `boolean shear(EntityPlayer player, ItemStack shears)`
  > 1.21.6's {@code attemptToShearEquipment}: the body armor first, then the saddle, dropped at the seat's height,
  > with the item's unequip sound; one shears damage. Not while ridden.
- **L433-L433** [Javadoc] → `void updateEquipment()`
  > Mirrors the two slots into synced data and the armor's numbers into attribute modifiers.
- **L477-L477** [Javadoc] → `public void openInventory(EntityPlayer player)`
  > 1.21.11's {@code openCustomInventoryScreen}: a tamed nautilus, when no one else rides it.
- **L507-L507** [Javadoc] → `public Entity getControllingPassenger()`
  > The first passenger steers when it is a player and the nautilus wears a saddle.
- **L516-L520** [Javadoc] → `public boolean canBeSteered()`
  > 1.12.2's {@code EntityLiving.canPassengerSteer} also asks this. With a controlling player (saddled, a player in
  > front) the rider's client swims it and the server follows its vehicle-move packets; without the override neither
  > side moved it.
- **L526-L526** [Javadoc] → `public boolean isPlayerControlled()`
  > 1.21's {@code Mob.updateControlFlags}: while a player steers, goals that move or look stand down.
- **L537-L537** [Javadoc] → `public boolean isMobControlled()`
  > 1.21.11's {@code isMobControlled}: a mob rides it.
- **L566-L566** [Javadoc] → `public void travelRidden(EntityPlayer rider)`
  > One ridden tick: 1.21.11's {@code getRiddenInput}, {@code getRiddenSpeed} and travel, after any pending dash.
- **L576-L578** [Javadoc] → `public static Vec3d riddenInput(float strafe, float forward, float pitch)`
  > 1.21.11's {@code getRiddenInput}: strafe as pressed; forward goes where the rider looks (back at half, mirrored).
- **L600-L600** [Javadoc] → `void tickRidden(EntityPlayer rider)`
  > 1.21.11's {@code tickRidden}: half way to the rider's yaw each tick, half their pitch.
- **L608-L611** [Javadoc] → `void travelAs(float strafe, float vertical, float forward, float speed)`
  > 1.21.11's {@code travelInWater}: the input at the given speed, moved, then 0.9 of the motion kept, with no
  > gravity. Out of water 1.12.2's own travel (gravity and ground friction) at that speed.
- **L629-L629** [Javadoc] → `private void updateLimbs()`
  > 1.12.2's limb swing, which its water travel would have done.
- **L646-L646** [Javadoc] → `public void setJumpPower(int power)`
  > From the rider's client when they let go of jump.
- **L659-L659** [Javadoc] → `public void handleStartJump(int power)`
  > The server hears of the dash: its sound, and the synced dash flag that starts the cooldown everywhere.
- **L670-L670** [Javadoc] → `void executeRidersJump(float scale, EntityPlayer rider)`
  > 1.21.11's {@code executeRidersJump}: the rider's look x momentum x charge x speed.
- **L706-L706** [Javadoc] → `private void onDashStarted()`
  > 1.21.11's {@code onSyncedDataUpdated(DASH)}: a cooldown of 40 unless one is running.
- **L736-L736** [Javadoc] → `void applyEffects()`
  > Breath of the Nautilus for a player riding it: given when missing, refreshed every 40 ticks, 60 ticks long.
- **L778-L778** [Javadoc] → `void checkRestriction()`
  > 1.21.11's {@code checkRestriction}: a tamed nautilus keeps near where it is, moved when it strays 8 past.
- **L803-L803** [Javadoc] → `public boolean isAggravated()`
  > 1.21.11's {@code isAggravated}: angry at someone or attacking.
- **L858-L858** [Javadoc] → `public static boolean isNautilusArmor(Item item)`
  > For the item check: any of our nautilus armor items.
- **L863-L866** [Javadoc] → `protected boolean canBeRidden(Entity vehicle)`
  > 1.21.11's {@code #cannot_be_pushed_onto_boats}: a boat bumping into a nautilus does not pick it up. 1.12.2's boat
  > seats any small enough mob but a water mob or a player.

### `EntityNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/EntityNautilus.java`

- **L20-L20** [Javadoc] → `public static final DamageSource DRY_OUT`
  > Dry-out damage (1.13's {@code dryOut}; 1.12.2 has no such source).
- **L60-L60** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.21.11's {@code checkNautilusSpawnRules}: 5 to 25 below sea level, water under it and above it.
- **L73-L73** [Javadoc] → `public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount)`
  > A water creature for the spawn caps, as 1.21.11's category.
- **L82-L82** [Javadoc] → `public void onEntityUpdate()`
  > 1.21.11's {@code handleAirSupply}: out of water it loses air; at -20, 2 damage and air back to 0.

### `EntityZombieNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/EntityZombieNautilus.java`

- **L30-L30** [Javadoc] → `public static final String WARM_BIOME`
  > 1.21.11's {@code #spawns_coral_variant_zombie_nautilus}, by biome path.
- **L69-L69** [Javadoc] → `public static int variantAt(World world, BlockPos pos)`
  > The variant spawned at a place: warm in a warm ocean, else temperate.
- **L75-L75** [Javadoc] → `public static int variantFor(@Nullable String biomePath)`
  > By a biome's path: {@code warm_ocean} (any mod's) is warm.
- **L113-L113** [Javadoc] → `public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount)`
  > A monster for the spawn caps, as 1.21.11's category.
- **L135-L139** [Javadoc] → `void burnUndead()`
  > 1.21.11's {@code Mob.burnUndead} for {@code #burn_in_daylight}, with the body slot as its sun protection: in
  > daylight, bright, open to the sky and dry, it catches fire for 8 seconds unless it wears armor (which has no
  > durability to lose).

### `ItemNautilusArmor`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/ItemNautilusArmor.java`

- **L30-L30** [Javadoc] → `static final BehaviorDefaultDispenseItem DISPENSE`
  > 1.21's {@code EquipmentDispenseItemBehavior}: onto a nautilus in front that can take it, else dropped.

### `NautilusAi`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusAi.java`

- **L41-L41** [Javadoc] → `public static final int CHARGE_DURATION`
  > A Behavior's default duration.
- **L45-L45** [Javadoc] → `public static final double SENSOR_RANGE`
  > NEAREST_VISIBLE_LIVING_ENTITIES' range.
- **L47-L47** [Javadoc] → `public static final ResourceLocation PUFFERFISH`
  > 1.21.11's {@code #nautilus_hostiles}: the pufferfish (Update Aquatic's mob).
- **L53-L53** [Javadoc] → `static int nonPlayerAttackCooldown(Random rand)`
  > {@code TIME_BETWEEN_NON_PLAYER_ATTACKS}: 2400-3600 ticks.
- **L58-L58** [Javadoc] → `static void setAngerTarget(EntityAbstractNautilus n, EntityLivingBase attacker)`
  > {@code setAngerTarget}: angry for 400 ticks at anything it may attack.
- **L66-L66** [Javadoc] → `static boolean isAttackableIgnoringSight(EntityAbstractNautilus n, EntityLivingBase e)`
  > {@code Sensor.isEntityAttackableIgnoringLineOfSight}: alive, not itself, not a creative or spectator player.
- **L80-L80** [Javadoc] → `static boolean chargeHits(EntityAbstractNautilus n, EntityLivingBase e)`
  > {@code ATTACK_TARGET_CONDITIONS}: what a charge may hit.
- **L102-L107** [Javadoc] → `static void updateMemories(EntityAbstractNautilus n)`
  > The brain's memory upkeep and {@code StartAttacking}: forget anger once it expires; count the cooldowns down; with
  > no attack target, take the one it is angry at (if it is in water), else, when the hunting cooldown is over, roll a
  > new one and half the time go for the nearest visible pufferfish in water. Only an untamed adult in water that is
  > not in love hunts.
- **L160-L160** [Javadoc] → `static Vec3d randomSwimmablePos(EntityAbstractNautilus n, int xz, int y)`
  > {@code BehaviorUtils.getRandomSwimmablePos}: up to 10 tries at a water block within the ranges (and home).
- **L178-L178** [Javadoc] → `public static final class SwimMoveHelper extends EntityMoveHelper`
  > 1.21's {@code SmoothSwimmingMoveControl}.
- **L247-L247** [Javadoc] → `static float rotateTowards(float from, float to, float max)`
  > 1.21's {@code Mth.approachDegrees}-style {@code rotateTowards}.
- **L253-L253** [Javadoc] → `public static final class SwimLookHelper extends EntityLookHelper`
  > 1.21's {@code SmoothSwimmingLookControl}.
- **L327-L327** [Javadoc] → `public static final class Charge extends EntityAIBase`
  > 1.21's {@code ChargeAttack}: a straight dash at the attack target, hitting the first thing it touches.
- **L411-L411** [Javadoc] → `static void knockBack(EntityAbstractNautilus n, EntityLivingBase victim, float speed)`
  > {@code ChargeAttack.dealKnockBack} and {@code causeExtraKnockback}.
- **L425-L425** [Javadoc] → `public static final class Panic extends EntityAIBase`
  > 1.21's {@code AnimalPanic(1.6)}: after a hurt, 100-120 ticks of swimming to spots within 5 x 4.
- **L468-L468** [Javadoc] → `public static final class Tempt extends EntityAIBase`
  > 1.21's {@code FollowTemptation}: a player within 10 holding nautilus food, followed to 3.5 (2.5 for a baby).
- **L520-L520** [Javadoc] → `static EntityPlayer temptingPlayer(EntityAbstractNautilus n)`
  > The nautilus temptation sensor: the nearest player within 10 holding nautilus food in either hand.
- **L538-L538** [Javadoc] → `public static final class Swim extends EntityAIBase`
  > 1.21's {@code RandomStroll.swim(1.0)}: with nowhere to go, a water spot within 10 x 7.
- **L566-L569** [Javadoc] → `public static final class FollowRiderTarget extends EntityAIBase`
  > A mob riding a zombie nautilus steers it in 1.21.11 (the rider's navigation is its mount's): toward the rider's
  > attack target.

### `NautilusContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusContent.java`

- **L64-L64** [Javadoc] → `public static final int GUI_ID`
  > The GUI id is the stream's row.
- **L66-L66** [Javadoc] → `public static final int EGG_PRIMARY`
  > Spawn egg colors, the two commonest of each 1.21.11 egg texture.
- **L71-L71** [Javadoc] → `public static final int WEIGHT`
  > Weights in 1.21.11's ocean spawn lists: 5 in temperate and warm oceans, 2 in cold and frozen ones.
- **L74-L74** [Javadoc] → `public static final float JOCKEY_CHANCE`
  > {@code Drowned.ZOMBIE_NAUTILUS_JOCKEY_CHANCE}.
- **L77-L77** [Javadoc] → `public static final String[] ARMOR_CHESTS`
  > Update Aquatic's chests that 1.21.11 gives nautilus armor.
- **L123-L123** [Javadoc] → `static final Set<Entity> PENDING_RIDERS`
  > Natural drowned waiting for their first tick, when they may get a zombie nautilus.
- **L125-L125** [Javadoc] → `private static final Map<Entity, Integer> HELD_AIR`
  > Air held by Breath of the Nautilus: a player's at the start of its tick; another mob's from its last tick.
- **L179-L179** [Javadoc] → `public static void init()`
  > From the mod's init.
- **L190-L190** [Javadoc] → `public static void postInit()`
  > From post-init, once every mod's biomes exist.
- **L207-L207** [Javadoc] → `static List<Biome> oceans()`
  > Every ocean (1.12.2's three and Update Aquatic's warm, lukewarm and cold ones).
- **L213-L213** [Javadoc] → `static int weight(Biome biome)`
  > 2 in cold and frozen oceans, 5 in the others.
- **L246-L246** [Javadoc] → `public static Item shell()`
  > Update Aquatic's nautilus shell, or null without it.
- **L252-L252** [Javadoc] → `static LootPool shellPool(Item shell)`
  > 1.21.11's {@code entities/nautilus}: a shell for a player kill, 5% (6% with Looting I, +1% each level more).
- **L259-L259** [Javadoc] → `static LootPool armorPool()`
  > 1.21.11's pool in six ocean chests: nothing 148, copper 20, iron 10, golden 5, diamond 2.
- **L276-L276** [Javadoc] → `static void openRidden(EntityPlayerMP player)`
  > Packet 115's work: the inventory of the nautilus the player rides.
- **L288-L288** [Javadoc] → `public static boolean holdsAir(EntityLivingBase e)`
  > Under water with the effect and no other way to breathe, the air is held where it was.
- **L350-L350** [Javadoc] → `public static void onSpecialSpawn(LivingSpawnEvent.SpecialSpawn event)`
  > A drowned spawned naturally (not by a spawner) is marked; it may get its mount on its first tick.
- **L360-L365** [Javadoc] → `public static EntityZombieNautilus maybeMount(EntityLiving drowned)`
  > 1.21.11's {@code Drowned.finalizeSpawn}: a natural adult drowned holding a trident, outside rivers, rides a new
  > zombie nautilus half the time.
  >
  > @return the zombie nautilus, or null
- **L387-L387** [Javadoc] → `public static EntityZombieNautilus mount(EntityLiving rider)`
  > Puts a rider on a fresh zombie nautilus where it stands.

### `NautilusItems`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/NautilusItems.java`

- **L12-L12** [Javadoc] → `public static final String[] BUCKETS`
  > 1.21.11's {@code #nautilus_bucket_food}.
- **L15-L18** [Javadoc] → `public static java.util.function.Function<String, Item> uaItem`
  > Update Aquatic's item by name, or null without it. The self-test swaps in stand-ins to try the paths that need
  > Update Aquatic.
- **L29-L29** [Javadoc] → `public static boolean isTamingItem(ItemStack stack)`
  > 1.21.11's {@code #nautilus_taming_items}: a pufferfish or a bucket of pufferfish.
- **L41-L41** [Javadoc] → `public static boolean isFood(ItemStack stack)`
  > 1.21.11's {@code #nautilus_food}: {@code #fishes} and the fish buckets.

### `ModelNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/client/ModelNautilus.java`

- **L25-L25** [Javadoc] → `Part corals`
  > The coral mesh's corals, hidden when the zombie nautilus wears armor.
- **L151-L151** [Javadoc] → `static float sample(float[] values, float t)`
  > Linear interpolation of a channel at a time in [0, 1).
- **L162-L162** [Javadoc] → `static final class Part extends ModelRenderer`
  > A {@link ModelRenderer} with 1.21's part scale, applied after its rotation, to its boxes and children.

### `NautilusClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/client/NautilusClient.java`

- **L52-L52** [Javadoc] → `public static void drawIcon(int x, int y, float alpha)`
  > Breath of the Nautilus's 18 x 18 icon, then the inventory sheet bound again for the effects after it.
- **L79-L79** [Javadoc] → `public void openGui(GuiOpenEvent event)`
  > 1.21.11: the inventory key while riding a tamed nautilus opens its inventory instead.
- **L94-L97** [Javadoc] → `static final class RidingSound extends MovingSound`
  > 1.21.11's {@code RidingEntitySoundInstance} for {@code entity.nautilus.riding}: looping, everywhere at once,
  > heard only under water, 5 times the nautilus's speed up to full.

### `RenderNautilus`

`src/main/java/com/canoestudio/retrofuturetrickytrials/nautilus/client/RenderNautilus.java`

- **L60-L60** [Javadoc] → `static final class Equipment implements LayerRenderer<EntityAbstractNautilus>`
  > 1.21's {@code SimpleEquipmentLayer} for the body armor or the saddle.

### `BiomePaleGarden`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BiomePaleGarden.java`

- **L42-L45** [Javadoc] → `public void plantFlower(World world, Random rand, BlockPos pos)`
  > Bone meal's flower (1.21.4): the pale garden's one flower feature, {@code flower_pale_garden}, is a closed
  > eyeblossom with a scheduled tick, so one grown at night opens.
- **L79-L79** [Javadoc] → `public static class Decorator extends BiomeDecorator`
  > 1.12.2's decoration with everything vegetal replaced by 1.21.11's pale garden step.

### `BlockCreakingHeart`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockCreakingHeart.java`

- **L68-L71** [Javadoc] → `public static final int GLOW_LIGHT`
  > The light an awake heart gives off with {@code paleGarden.creakingHeartGlow} on. The JVM property
  > {@code retrofuturetrickytrials.creakingHeartLight} sets another level (0-15), for comparing them.
- **L74-L74** [Javadoc] → `public static int glowLight(State state)`
  > @return {@link #GLOW_LIGHT} for an awake heart with {@code paleGarden.creakingHeartGlow} on, else 0
- **L125-L125** [Javadoc] → `public static boolean active(World world)`
  > @return true when hearts are awake here now (modern {@code creaking_active})
- **L137-L137** [Javadoc] → `public static boolean isPaleOakLog(IBlockState state)`
  > Pale oak logs, wood and their stripped forms: modern {@code #pale_oak_logs}.
- **L144-L144** [Javadoc] → `public static boolean requiredLogs(IBlockState state, IBlockAccess world, BlockPos pos)`
  > {@code hasRequiredLogs}: a pale oak log of the same axis on both ends.
- **L165-L165** [Javadoc] → `static IBlockState updateState(IBlockState state, World world, BlockPos pos)`
  > {@code CreakingHeartBlock.updateState}: an uprooted heart with its logs wakes or sleeps by the time.
- **L239-L239** [Javadoc] → `public void onBlockHarvested(World world, BlockPos pos, IBlockState state, EntityPlayer player)`
  > {@code playerWillDestroy}: tells the creaking (stream 13) and gives a natural heart's experience.
- **L283-L283** [Javadoc] → `public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune)`
  > {@code blocks/creaking_heart}: 1-3 resin clumps, plus 0 to Fortune more, at most 9.

### `BlockEyeblossom`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockEyeblossom.java`

- **L28-L28** [Javadoc] → `private static final AxisAlignedBB SHAPE`
  > {@code Block.column(6, 0, 11)}: a flower's shape.
- **L31-L31** [Javadoc] → `public static final int LIGHT`
  > The light an open eyeblossom gives off with {@code paleGarden.eyeblossomLight} on: fairly dim.
- **L44-L44** [Javadoc] → `public static boolean openNow(World world, boolean current)`
  > @return true at the time of day when eyeblossoms are open, false when closed; {@code current} where there is no day
- **L56-L56** [Javadoc] → `public static int light(boolean open)`
  > @return {@link #LIGHT} for an open eyeblossom with {@code paleGarden.eyeblossomLight} on, else 0
- **L67-L67** [Javadoc] → `public BlockEyeblossom other()`
  > @return the eyeblossom of the other kind
- **L101-L101** [Javadoc] → `private boolean trySwitch(World world, BlockPos pos, Random rand)`
  > {@code tryChangingState}.
- **L140-L140** [Javadoc] → `public static final class Potted extends BlockPotted`
  > A potted eyeblossom: switches with the time of day on random ticks, with the long sound.

### `BlockPaleHangingMoss`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPaleHangingMoss.java`

- **L36-L36** [Javadoc] → `private static final AxisAlignedBB BASE`
  > Block.column(14, 0, 16) and the tip's column(14, 2, 16).
- **L81-L81** [Javadoc] → `public boolean canStay(IBlockAccess world, BlockPos pos)`
  > {@code canStayAtPosition}: a full face above, or more hanging moss.
- **L93-L93** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos from)`
  > Vanilla schedules a tick and breaks then; a falling strand comes down a block per tick, as there.

### `BlockPaleMossCarpet`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPaleMossCarpet.java`

- **L134-L134** [Javadoc] → `private static boolean canSupportAtFace(IBlockAccess world, BlockPos pos, EnumFacing face)`
  > {@code MultifaceBlock.canAttachTo}: the neighbor's facing side is a full face.
- **L141-L141** [Javadoc] → `static IBlockState updated(IBlockState state, IBlockAccess world, BlockPos pos, boolean placing)`
  > {@code getUpdatedState}.
- **L173-L173** [Javadoc] → `private static boolean storedSide(IBlockState topper, EnumFacing face)`
  > A topper's stored side (its metadata bit), as the block above sees it.
- **L178-L178** [Javadoc] → `private static boolean hasSideBelow(IBlockAccess world, BlockPos pos, IBlockState below, EnumFacing face)`
  > Whether the carpet below shows a side on this face (worked out, since a carpet stores none).
- **L186-L186** [Javadoc] → `private IBlockState topper(IBlockAccess world, BlockPos pos, Random rand, boolean always)`
  > {@code createTopperWithSideChance}: the topper this carpet would grow above itself, or null.
- **L208-L208** [Javadoc] → `public static void placeAt(World world, BlockPos pos, Random rand, int flags)`
  > {@code MossyCarpetBlock.placeAt}: a carpet, and a topper with sides at chance one half.
- **L238-L238** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos from)`
  > {@code updateShape}: gone when unsupported or left with no face; a lost topper side stays lost.
- **L283-L283** [Javadoc] → `private static AxisAlignedBB wall(EnumFacing face, Side side)`
  > A side: 1/16 thick on its face, 10/16 high when low, full when tall.
- **L298-L298** [Javadoc] → `public void addCollisionBoxToList(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> boxes, @Nullable Entity entity, boolean actual)`
  > Only the carpet itself collides; its sides are walked through.

### `BlockPaleOakLeaves`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPaleOakLeaves.java`

- **L49-L49** [Javadoc] → `public net.minecraft.block.material.MapColor getMapColor(IBlockState state, IBlockAccess world, BlockPos pos)`
  > 1.21.4: {@code MapColor.METAL}, 1.12.2's iron.
- **L79-L79** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > Placed by a player: never decays (1.20's {@code persistent=true}).
- **L134-L134** [Javadoc] → `static boolean reachesLog(World world, BlockPos start)`
  > @return true if a log is reachable from here through leaves in at most 6 steps (1.20's distance < 7)
- **L191-L194** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > 1.21.4's {@code UntintedParticleLeavesBlock(0.02F, PALE_OAK_LEAVES)}: vanilla's drips, then a pale leaf
  > one time in fifty when nothing under the block has a full top face.

### `BlockPotted`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/BlockPotted.java`

- **L41-L41** [Javadoc] → `private static final Map<Item, BlockPotted> BY_PLANT`
  > plant item -> its potted block
- **L51-L51** [Javadoc] → `public BlockPotted setPlant(Item plant)`
  > Links this pot with its plant's item; call once the item exists.
- **L137-L137** [Javadoc] → `public static final class Events`
  > Putting our plants into vanilla's empty pot.

### `Compost`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/Compost.java`

- **L28-L28** [Javadoc] → `public static void init()`
  > Init: hands the chances to Village &amp; Pillage's composter, if it is installed.

### `CreakingHeartHost`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/CreakingHeartHost.java`

- **L10-L10** [Javadoc] → `BlockCreakingHeart.State heartState(IBlockState state)`
  > @return the heart's state in this block state
- **L13-L13** [Javadoc] → `IBlockState withHeartState(IBlockState state, BlockCreakingHeart.State heart)`
  > @return this block state with the heart in another state (the same state if it shows none)
- **L16-L16** [Javadoc] → `boolean hasRequiredLogs(IBlockState state, IBlockAccess world, BlockPos pos)`
  > @return whether the heart has the logs it lives between ({@code CreakingHeartBlock.hasRequiredLogs})
- **L19-L22** [Javadoc] → `default int heartLight(IBlockState state)`
  > @return the light the heart gives off in this state: {@link BlockCreakingHeart#glowLight} (since 1.2.1). Another
  > mod's heart returns this from its {@code getLightValue}.
- **L27-L30** [Javadoc] → `default boolean resinWood(IBlockAccess world, BlockPos pos, IBlockState state)`
  > @return whether this block is the heart's tree's own wood, which resin from a hurt creaking spreads through
  > ({@code ResinSpread}) besides vanilla's pale oak logs. Another mod's heart answers for its tree (since 1.3.0).
- **L35-L38** [Javadoc] → `default boolean resinFace(IBlockAccess world, BlockPos wood, EnumFacing side)`
  > @return whether resin can sit against {@code side} of this heart's tree's wood at {@code wood} (from
  > {@link #resinWood}): only a full face, so no clump floats off thin or set-back wood (since 1.3.0)
- **L44-L44** [Javadoc] → `default int resinDepth()`
  > @return how many steps resin walks through the tree's wood from the heart: vanilla's 2 (since 1.3.0)

### `PaleGardenContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/PaleGardenContent.java`

- **L51-L51** [Javadoc] → `public static WoodSet set`
  > Null when the stream is off.
- **L64-L64** [Javadoc] → `public static BiomePaleGarden biome`
  > Null when the stream is off or the biome is switched off.
- **L74-L74** [Javadoc] → `public static void init()`
  > Init: compost chances to Village &amp; Pillage's composter.
- **L90-L90** [Javadoc] → `public static boolean eyeblossomStew`
  > True once Village &amp; Pillage took the eyeblossoms into its suspicious stew, for the self-test.
- **L93-L97** [Javadoc] → `private static void suspiciousStew()`
  > 1.21.4's eyeblossoms in suspicious stew ({@code EyeblossomBlock.Type}): open, Blindness for 11 seconds; closed,
  > Nausea for 7. Suspicious stew is Village &amp; Pillage's, through its {@code StewEffects.add} (no compile
  > dependency); without it there is none.
- **L115-L115** [Javadoc] → `public static void preInit()`
  > Pre-init: this mod ships these first (1.21.4), so it owns them in Backport Core's table.
- **L244-L248** [Javadoc] → `private static void rtgTerrain(Biome biome, String template)`
  > Realistic Terrain Generation builds only biomes registered with it, and makes any other one plains. Backport
  > Core's {@code RtgBiomes} (1.4.5) registers this biome on the terrain of the vanilla biome named here; reached by
  > name, so with an older Core the biome simply stays RTG's patch biome in RTG worlds.

### `PaleGardenFeatures`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/PaleGardenFeatures.java`

- **L33-L33** [Javadoc] → `public enum TreeKind`
  > The three pale oak configured features.
- **L35-L35** [Javadoc] → `PALE_OAK, /**`
  > {@code pale_oak}: with the pale moss decorator (worldgen).
- **L37-L37** [Javadoc] → `CREAKING, /**`
  > {@code pale_oak_creaking}: also a creaking heart in the trunk.
- **L39-L39** [Javadoc] → `BONEMEAL } /** Modern`
  > {@code pale_oak_bonemeal}: a sapling's tree, no decorators.
- **L43-L43** [Javadoc] → `private static final EnumFacing[] HORIZONTAL`
  > Modern {@code Plane.HORIZONTAL}'s order, which a random direction is drawn from.
- **L46-L46** [Javadoc] → `private static final int FLAGS`
  > Block-update flags for worldgen: send to clients, no neighbor updates (vanilla's 19 minus observers).
- **L56-L59** [Javadoc] → `public static boolean tree(World world, Random rand, BlockPos origin, TreeKind kind)`
  > Places a pale oak whose 2x2 trunk has its north-west column at {@code origin} (the block above the
  > ground). @return false, changing nothing, where there is no room; true once anything is placed
- **L119-L119** [Javadoc] → `private static int maxFreeHeight(World world, int height, BlockPos origin)`
  > {@code TreeFeature.getMaxFreeTreeHeight} with {@code three_layers_feature_size(1, 1, 0, 1, 2)}.
- **L134-L134** [Javadoc] → `private static List<Object[]> trunk(World world, Random rand, int height, BlockPos origin, Set<BlockPos> logs)`
  > {@code DarkOakTrunkPlacer.placeTrunk}. @return the foliage attachments: {pos, double trunk}
- **L180-L180** [Javadoc] → `private static void foliage(World world, Random rand, BlockPos pos, boolean doubleTrunk, Set<BlockPos> leaves)`
  > {@code DarkOakFoliagePlacer.createFoliage} at radius 0.
- **L206-L206** [Javadoc] → `static boolean skipLeaf(int dx, int dy, int dz, int range, boolean doubleTrunk)`
  > {@code DarkOakFoliagePlacer.shouldSkipLocationSigned} and {@code shouldSkipLocation}.
- **L227-L227** [Javadoc] → `private static void leaf(World world, BlockPos pos, Set<BlockPos> leaves)`
  > {@code FoliagePlacer.tryPlaceLeaf}: never over persistent leaves.
- **L241-L241** [Javadoc] → `private static void setDirt(World world, BlockPos pos)`
  > {@code TrunkPlacer.setDirtAt}: dirt unless it already is dirt (grass and mycelium count as not).
- **L254-L254** [Javadoc] → `private static void paleMoss(World world, Random rand, List<BlockPos> logs, List<BlockPos> leaves)`
  > {@code PaleMossDecorator(ground 0.8, trunk 0.4, leaves 0.15)}.
- **L282-L282** [Javadoc] → `private static void hanger(World world, Random rand, BlockPos pos)`
  > {@code PaleMossDecorator.addMossHanger}: a strand that stops at each block with chance one half.
- **L292-L292** [Javadoc] → `private static void creakingHeart(World world, Random rand, List<BlockPos> logs)`
  > {@code CreakingHeartDecorator(1.0)}: the first log, in a shuffled order, with a log on all six sides.
- **L319-L319** [Javadoc] → `private static <T> void shuffle(List<T> list, Random rand)`
  > Modern {@code Util.shuffle}.
- **L331-L337** [Javadoc] → `public static boolean mossPatch(World world, Random rand, BlockPos origin, boolean bonemeal)`
  > {@code pale_moss_patch} (radius 2-4, vegetation 30%) or, for bone meal, {@code pale_moss_patch_bonemeal}
  > (radius 1-2, 60%): pale moss replaces the ground in a rounded square around {@code origin}, then
  > pale moss carpets, short grass and tall grass grow on some of it.
  >
  > @return true if any ground was turned to pale moss
- **L378-L378** [Javadoc] → `private static boolean placeMossGround(World world, BlockPos pos)`
  > {@code VegetationPatchFeature.placeGround} at depth 1.
- **L391-L391** [Javadoc] → `private static void mossVegetation(World world, Random rand, BlockPos pos)`
  > {@code pale_moss_vegetation}: pale moss carpet 25, short grass 25, tall grass 10.
- **L418-L425** [Javadoc] → `public static void vegetation(World world, Random rand, BlockPos corner, Biome biome)`
  > The pale garden's vegetal decoration for one 1.12.2 population area: 16 tree tries (one in ten a
  > creaking tree), a pale moss patch, closed eyeblossom patches (1 in 8), a single eyeblossom (1 in 32),
  > two short grass patches, pumpkins (1 in 300) and sugar cane (1 in 6). Positions are drawn in the 16x16
  > square at {@code corner} + 8, as 1.12.2's decorators do, so nothing reaches into an ungenerated chunk.
  >
  > @param corner the chunk's north-west corner (block coordinates, y ignored)
- **L513-L513** [Javadoc] → `private static void eyeblossom(World world, BlockPos pos)`
  > {@code pale_forest_flowers}' block: a closed eyeblossom on air where it can stay, ticked once soon.
- **L522-L522** [Javadoc] → `private static BlockPos offset(Random rand, BlockPos pos, int xz, int y)`
  > {@code RandomPatchFeature}'s offset: a triangular spread of xz and y.
- **L541-L541** [Javadoc] → `static BlockPos oceanFloor(World world, BlockPos column)`
  > OCEAN_FLOOR: above the highest block that blocks motion (leaves count).
- **L552-L552** [Javadoc] → `static BlockPos motionBlocking(World world, BlockPos column)`
  > MOTION_BLOCKING: above the highest block that blocks motion or holds a fluid.
- **L557-L557** [Javadoc] → `static BlockPos motionBlockingNoLeaves(World world, BlockPos column)`
  > MOTION_BLOCKING_NO_LEAVES: as {@link #motionBlocking}, leaves left out.
- **L574-L574** [Javadoc] → `static BlockPos worldSurface(World world, BlockPos column)`
  > WORLD_SURFACE: above the highest block that is not air.
- **L579-L579** [Javadoc] → `private static int waterDepth(World world, BlockPos floor)`
  > {@code SurfaceWaterDepthFilter}: WORLD_SURFACE minus OCEAN_FLOOR at this column.
- **L595-L595** [Javadoc] → `static boolean validTreePos(World world, BlockPos pos)`
  > {@code TreeFeature.validTreePos}: air, or a block in {@code #replaceable_by_trees}.
- **L610-L610** [Javadoc] → `private static boolean isFree(World world, BlockPos pos)`
  > {@code TrunkPlacer.isFree}: a valid tree position or a log.
- **L620-L620** [Javadoc] → `static boolean isLog(World world, BlockPos pos)`
  > {@code #logs}: vanilla's and every mod's logs, wood and stripped forms.
- **L627-L627** [Javadoc] → `static boolean isDirtTag(IBlockState state)`
  > {@code #dirt}: dirt (and coarse dirt, podzol), grass, mycelium, moss and pale moss, rooted dirt, mud.
- **L634-L634** [Javadoc] → `static boolean isMossReplaceable(IBlockState state)`
  > {@code #moss_replaceable}: {@code #base_stone_overworld}, {@code #cave_vines} and {@code #dirt}.
- **L646-L646** [Javadoc] → `private static boolean named(Block b, String... paths)`
  > A block of any mod whose registry path is one of these (the owners' blocks this mod does not link against).
- **L660-L660** [Javadoc] → `static boolean sturdyTop(World world, BlockPos pos)`
  > {@code isFaceSturdy(UP)}.

### `PaleGardenLayer`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/PaleGardenLayer.java`

- **L25-L25** [Javadoc] → `static final int CHANCE`
  > About one roofed forest cell in this many is pale at weight 1 (measured: 3.9 to 4.4%): {@link BiomeWeights#hit}'s share.
- **L28-L28** [Javadoc] → `private static final long PATCH_SEED`
  > The patch mask's seed (the old one-in-three mask's, before 1.2.0).
- **L34-L34** [Javadoc] → `public static void register()`
  > Pre-init: the event is on Forge's terrain bus, which annotations do not reach.
- **L58-L62** [Javadoc] → `static boolean climate(ModernClimate climate, int quartX, int quartZ, double[] v)`
  > @return true where vanilla 1.21.5+ would make this roofed forest quart pale garden: the seed's continentalness,
  >         erosion and weirdness at its corner block pick the plateau slot. {@code v} is scratch, {@link
  >         ModernClimate#VALUES} long.
- **L69-L69** [Javadoc] → `static GenLayer patches()`
  > For a weight other than 1: uniform numbers in [0, 2^24) per cell of 1:256, fuzzy then plain zooms, smoothed.
- **L77-L77** [Javadoc] → `static final class Cells extends GenLayer`
  > A uniform number in [0, 2^24) per cell.
- **L96-L96** [Javadoc] → `static final class Pale extends GenLayer`
  > The 1:4 map: a roofed forest whose quart's climate is the plateau slot becomes the pale garden.
- **L154-L154** [Javadoc] → `static final class Fine extends GenLayer`
  > The 1:1 map: a roofed forest becomes the pale garden where the 1:4 map, voronoi-zoomed as vanilla does, is pale.

### `TileCreakingHeart`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/TileCreakingHeart.java`

- **L20-L20** [Javadoc] → `public static final String HOOK`
  > The creaking stream's hook class, by name.
- **L36-L36** [Javadoc] → `private Boolean litWith`
  > The glow setting this heart's light was last worked out with; null until its first relight.
- **L49-L49** [Javadoc] → `public NBTTagCompound link()`
  > The creaking stream's data for this heart (saved with the tile).
- **L121-L121** [Javadoc] → `static IBlockState updateCreakingState(IBlockState state, World world, BlockPos pos, boolean linked)`
  > {@code CreakingHeartBlockEntity.updateCreakingState}.
- **L144-L144** [Javadoc] → `/** The heart was broken or blown up (another mod's heart calls this from its block). */ public void removed(@Nullable Entity by)`
  > The heart is being broken or blown up.
- **L145-L145** [Javadoc] → `public void removed(@Nullable Entity by)`
  > The heart was broken or blown up (another mod's heart calls this from its block).

### `BoatContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/boat/BoatContent.java`

- **L24-L24** [Javadoc] → `public static final BoatItems BOATS`
  > Our boat woods, in registration order: items and recipes are Backport Core's {@link BoatItems} (Core 1.6.0).
- **L31-L31** [Javadoc] → `public static void preInit()`
  > Our boats saved before Core 1.4.4 load as Core's, with or without the pale garden on.
- **L36-L36** [Javadoc] → `public static boolean chestBoats()`
  > @return true if chest boats exist in this game: Wild Update owns them (1.19)
- **L41-L41** [Javadoc] → `public static Item item(String wood)`
  > @return the item of a wood's boat, or null if that boat is not in this game
- **L47-L47** [Javadoc] → `public static Item item(String wood, boolean chest)`
  > @return the item of a wood's boat or chest boat, or null if it is not in this game

### `HeartGlowSprites`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/client/HeartGlowSprites.java`

- **L33-L33** [Javadoc] → `static final class Glow extends TextureAtlasSprite`
  > A sprite that loads its pixels and animation from the {@code _glow} texture next to its own.
- **L45-L45** [Javadoc] → `public boolean load(IResourceManager manager, ResourceLocation location, Function<ResourceLocation, TextureAtlasSprite> getter)`
  > As the atlas loads a sprite (size, then frames), from the glow strip. @return false: mipmaps still to do
- **L66-L66** [Javadoc] → `private boolean loadStill(IResourceManager manager, ResourceLocation location)`
  > The vanilla texture, as the atlas would have loaded it.

### `PaleGardenClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/client/PaleGardenClient.java`

- **L42-L42** [Javadoc] → `public static void leaf(World world, BlockPos pos, Random rand)`
  > Called from the leaves' random display tick: one leaf just under the block ({@code spawnParticleBelow}).
- **L59-L63** [Javadoc] → `public void fog(EntityViewRenderEvent.FogColors event)`
  > The pale garden's fog color, {@code #817770}, blended in by how much of the area around the camera
  > (a 5x5 of 4-block cells, as modern fog samples biomes) is pale garden, with the overworld's
  > day-night darkening applied as 1.12.2 applies it to its own fog color.

### `AxeStripping`

`src/main/java/com/canoestudio/retrofuturetrickytrials/palegarden/wood/AxeStripping.java`

- **L28-L28** [Javadoc] → `public static final SoundEvent STRIP`
  > 1.13's {@code item.axe.strip}; 1.12.2 has no stripping sound.
- **L33-L33** [Javadoc] → `private static final java.util.List<java.util.function.Function<IBlockState, IBlockState>> RULES`
  > Rules that need the whole state (vanilla logs keep their wood in metadata); null means "not mine".
- **L50-L50** [Javadoc] → `public static void addRule(java.util.function.Function<IBlockState, IBlockState> rule)`
  > Adds a stripping rule for states a block-to-block pair cannot express.
- **L55-L55** [Javadoc] → `public static IBlockState stripped(IBlockState state)`
  > @return the stripped form of a state, or null if no rule of ours strips it

### `BlockResinClump`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/BlockResinClump.java`

- **L42-L42** [Javadoc] → `public static final String[] NAMES`
  > The registry name of each of the four, indexed by (down ? 1 : 0) | (up ? 2 : 0).
- **L45-L45** [Javadoc] → `private static final BlockResinClump[] BLOCKS`
  > The four blocks, in {@link #NAMES} order; filled as they are constructed.
- **L48-L48** [Javadoc] → `private static final AxisAlignedBB[] FACE_BOXES`
  > {@code Block.boxZ(16, 0, 1)} turned to each face: one pixel thick.
- **L63-L63** [Javadoc] → `public BlockResinClump(int index, SoundType sound)`
  > @param index 0-3, the place in {@link #NAMES}
- **L78-L78** [Javadoc] → `public static boolean registered()`
  > @return true once the four blocks exist (the stream is on)
- **L83-L83** [Javadoc] → `public static BlockResinClump base()`
  > @return the first of the four blocks, whose item is the resin clump; null with the stream off
- **L89-L89** [Javadoc] → `public static IBlockState of(int mask)`
  > @return the state with exactly these faces, or air for none
- **L102-L102** [Javadoc] → `public static int faces(IBlockState state)`
  > @return the six-bit face mask of a state; 0 if it is not a resin clump
- **L120-L123** [Javadoc] → `public static boolean supported(IBlockAccess world, BlockPos pos, EnumFacing face)`
  > {@code MultifaceBlock.canAttachTo}: the block on the {@code face} side of {@code pos} shows a full face
  > toward it, or is bark another mod registered ({@link #registerBark}).
- **L132-L132** [Javadoc] → `public static void registerBark(ResinBark bark)`
  > Another mod's wood that holds resin with its bark set in from the block's edge (since 1.3.0).
- **L148-L148** [Javadoc] → `public static int inset(IBlockAccess world, BlockPos pos, EnumFacing face)`
  > @return how many pixels behind its space this clump's {@code face} is drawn: its bark's inset, 0 on a full face
- **L162-L162** [Javadoc] → `public static int insets(IBlockAccess world, BlockPos pos, int mask)`
  > Each face's inset, 4 bits a face by {@link EnumFacing#getIndex()}, for the model ({@link #INSETS}).
- **L173-L173** [Javadoc] → `public static final net.minecraftforge.common.property.IUnlistedProperty<Integer> INSETS`
  > The faces' insets ({@link #insets}), for the client's model to draw each face flat on its bark.
- **L197-L197** [Javadoc] → `private static AxisAlignedBB box(EnumFacing f, int inset)`
  > A face's box, moved {@code inset} pixels behind its space.
- **L207-L207** [Javadoc] → `public static boolean canAdd(IBlockAccess world, BlockPos pos, EnumFacing face)`
  > @return true if a face of resin can be added on {@code face} in {@code pos} (air, or a clump without it)
- **L222-L222** [Javadoc] → `public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos)`
  > Each face's inset ({@link #INSETS}): a face on set-in bark is drawn on the bark.
- **L275-L275** [Javadoc] → `public boolean canPlaceBlockAt(World world, BlockPos pos)`
  > As an item it goes wherever one of the six neighbors offers a full face ({@link ItemResinClump}).
- **L295-L298** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos from)`
  > {@code updateShape}: a face whose support goes is lost without a drop; when the last one goes the block is
  > destroyed as vanilla's {@code updateOrDestroy} does, dropping what it had.
- **L357-L357** [Javadoc] → `public RayTraceResult collisionRayTrace(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end)`
  > Aimed at by face, so the empty middle of a clump on two faces is not part of it.
- **L390-L390** [Javadoc] → `public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune)`
  > {@code blocks/resin_clump}: one clump per face, with or without a tool.

### `ItemResinClump`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ItemResinClump.java`

- **L30-L30** [Javadoc] → `public static Object[] addTarget(World world, BlockPos pos, EnumFacing side, @Nullable EntityPlayer player)`
  > Where a click puts resin: {@code {position, face}}, or null when it puts none.
- **L62-L62** [Javadoc] → `private static EnumFacing[] nearestLooking(@Nullable EntityPlayer player)`
  > {@code Direction.orderedByNearest}: the six faces in the order the player looks toward them.
- **L109-L112** [Javadoc] → `public boolean canPlaceBlockOnSide(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack)`
  > The client asks this before it sends a click to the server. ItemBlock's answer looks at the block alone and
  > refuses a click that only adds a face to a clump, so in a real game that click would never reach the server.

### `ResinBark`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ResinBark.java`

- **L13-L19** [Javadoc] → `Integer inset(IBlockAccess world, BlockPos wood, IBlockState state, EnumFacing side)`
  > @param wood  the block behind the clump
  > @param state its state
  > @param side  its side the clump is on
  > @return how many pixels in from the block's edge its bark is on that side (0 for a full face, at most 15), or
  > null if it holds no resin there

### `ResinContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ResinContent.java`

- **L44-L44** [Javadoc] → `public static SoundType resinSound`
  > Resin's sound type (the clump, the block, and the resin a hurt creaking spreads).
- **L54-L54** [Javadoc] → `public static void preInit()`
  > Pre-init: this mod ships these first (1.21.4), so it owns them in Backport Core's table.
- **L101-L104** [Javadoc] → `public static void onLootLoad(LootTableLoadEvent event)`
  > 1.21.4's {@code chests/woodland_mansion}: 2-4 resin clumps at weight 50, in the pool with the iron ingots and the
  > bucket.
- **L148-L151** [Javadoc] → `public static final class BlockResin extends Block`
  > The block of resin: 1.21.4's {@code Properties.of()} with resin's sound, so it breaks at once and drops
  > itself with any tool. Rock, for the note block's bass drum (its {@code BASEDRUM} instrument).
- **L166-L169** [Javadoc] → `public static final class BlockResinBricks extends Block`
  > Resin bricks and chiseled resin bricks: rock, needs a pickaxe, hardness 1.5, blast resistance 6, orange
  > terracotta on maps.

### `ResinSpread`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/ResinSpread.java`

- **L24-L24** [Javadoc] → `public static final String CLASS`
  > This class, for the creaking's lookup by name.
- **L30-L35** [Javadoc] → `public static int creakingHurt(@Nullable TileEntity heart)`
  > When the heart is awake, 2-3 times: a face of resin on a pale oak log near it, with the resin place sound.
  >
  > @param heart the creaking heart's tile (on the server)
  > @return how many faces of resin were placed
- **L59-L65** [Javadoc] → `public static BlockPos spreadResin(World world, BlockPos heart, Random rand)`
  > {@code spreadResin}: a breadth-first walk from the heart through pale oak logs (depth 2, at most 64 places);
  > at the first log with an air neighbor (or a clump missing that face), in shuffled order, resin goes on the
  > face against the log.
  >
  > @return where resin was placed, or null
- **L123-L123** [Javadoc] → `private static List<EnumFacing> shuffled(Random rand)`
  > {@code Util.shuffledCopy(Direction.values(), random)}.

### `ResinClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/resin/client/ResinClient.java`

- **L68-L68** [Javadoc] → `static final class OnBark implements IBakedModel`
  > The clump's model with each face moved onto its bark.
- **L108-L108** [Javadoc] → `private static EnumFacing faceOf(BakedQuad q)`
  > The face of the block a quad lies on (its plane within half a pixel of that edge), or null.

### `BlockShelf`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/BlockShelf.java`

- **L47-L47** [Javadoc] → `private static final AxisAlignedBB[] NORTH_BOXES`
  > North-facing boxes (front toward -z): the top board, the back, the bottom board.
- **L70-L70** [Javadoc] → `static AxisAlignedBB rotate(AxisAlignedBB b, EnumFacing facing)`
  > Turns a north-facing box to face this way, about the block's center.
- **L178-L178** [Javadoc] → `public RayTraceResult collisionRayTrace(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end)`
  > The three boards, so a click between them goes on to the back, as vanilla's shape does.
- **L251-L255** [Javadoc] → `public int getComparatorInputOverride(IBlockState state, World world, BlockPos pos)`
  > Vanilla answers only a comparator reading from behind the shelf ({@code direction == facing.getOpposite()}).
  > 1.12.2 does not say which comparator asks, so the shelf answers when a comparator behind it (directly, or
  > through one solid block, as comparators read) faces it, and 0 otherwise.
- **L266-L266** [Javadoc] → `public static int signal(TileEntityShelf shelf)`
  > @return 1, 2 and 4 for the filled left, middle and right slots
- **L286-L286** [Javadoc] → `private static boolean isComparatorFacing(IBlockState state, EnumFacing towardShelf)`
  > A comparator's FACING points at the block it reads.
- **L293-L296** [Javadoc] → `public static int hitSlot(EnumFacing face, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > {@code SelectableSlotContainer.getHitSlot}: the slot under the click on the shelf's front, left to right as seen
  > from in front; -1 for any other face.
- **L351-L351** [Javadoc] → `static boolean swapSingleItem(ItemStack held, EntityPlayer player, TileEntityShelf shelf, int slot)`
  > @return true if the slot had an item
- **L362-L362** [Javadoc] → `static boolean swapHotbar(World world, BlockPos pos, InventoryPlayer inventory)`
  > The row's slots, left to right, against the hotbar's last three, six or nine.

### `ShelfChain`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfChain.java`

- **L22-L22** [Javadoc] → `static boolean isConnectable(IBlockState state)`
  > {@code ShelfBlock.isConnectable}: any wooden shelf that is powered.
- **L39-L39** [Javadoc] → `static List<BlockPos> allConnectedTo(World world, BlockPos pos)`
  > @return the shelves of the row this one is in, left to right; empty when it is not powered
- **L102-L102** [Javadoc] → `private static final class Neighbor`
  > One place beside the shelf: a shelf of the row's kind (powered, facing the same way) or nothing.
- **L106-L106** [Javadoc] → `final SideChainPart part`
  > null: not a connectable shelf facing the same way
- **L152-L152** [Javadoc] → `private static final class Neighbors`
  > Vanilla's {@code Neighbors}: left is the facing turned clockwise, right counterclockwise.

### `ShelfContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfContent.java`

- **L47-L47** [Javadoc] → `public static Map<ShelfWood, BlockShelf> shelves()`
  > @return the shelves registered in this game, by wood
- **L52-L52** [Javadoc] → `public static void preInit()`
  > Pre-init: shelves first shipped in 1.21.9, so this mod owns every one in Backport Core's table.
- **L117-L117** [Javadoc] → `public static final class ItemShelf extends ItemBlock`
  > The shelf's item: fuel as any wooden block (300 ticks), except crimson's and warped's, which do not burn.

### `ShelfGameEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfGameEvents.java`

- **L36-L36** [Javadoc] → `public static synchronized boolean available()`
  > @return true if Backport Core's game event module is in this game
- **L56-L56** [Javadoc] → `static void post(World world, BlockPos pos, String name, IBlockState state)`
  > Posts a vanilla game event at the shelf, from the server.
- **L78-L78** [Javadoc] → `public static synchronized String last()`
  > For the self-test: the last event a shelf posted (whether or not Core's module was there to send it).

### `ShelfWood`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/ShelfWood.java`

- **L28-L28** [Javadoc] → `POPLAR("poplar", Owners.GAME_DROPS, "poplar_planks", "stripped_poplar_log", MapColor.SILVER, true), SPRUCE("spruce", null, "spruce_planks", "stripped_spruce_log", MapColor.OBSIDIAN, true), WARPED("warped", Owne`
  > 26.3's poplar, Game Drops Backport's wood (its request 2): light gray, flammable.
- **L33-L33** [Javadoc] → `private static final String[] STRIPPED_LOG_COPIES`
  > The family mods that may register a copy of a stripped log when its owner is absent, in the order asked.
- **L39-L39** [Javadoc] → `public final String owner`
  > The mod whose planks this wood needs, or null for 1.12.2's own woods
- **L44-L44** [Javadoc] → `final MapColor mapColor`
  > 1.21.9's map color (its planks', or its log's top for spruce, dark oak, jungle, mangrove), as 1.12.2 names it
- **L46-L46** [Javadoc] → `public final boolean flammable`
  > Overworld woods burn and are fuel; crimson and warped are not ({@code non_flammable_wood}).
- **L62-L62** [Javadoc] → `public boolean exists()`
  > @return true if this wood exists in this game: always for 1.12.2's, else when its owner registered its planks
- **L73-L79** [Javadoc] → `public ItemStack ingredient()`
  > The recipe's ingredient: 1.21.9's six stripped logs. Stripped logs are 1.13's: their owner's (Core's
  > ownership table), else any family mod's copy. A 1.12.2 wood with no stripped log in the game takes its plain
  > log instead, so the shelf can still be made.
  >
  > @return the ingredient, or null when there is none
- **L97-L97** [Javadoc] → `public Block findStrippedLog()`
  > @return the stripped log the recipe uses, or null when no mod registers one

### `SideChainPart`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/SideChainPart.java`

- **L55-L55** [Javadoc] → `public static SideChainPart byName(String name)`
  > @return the part with this name, or {@link #UNCONNECTED}

### `TileEntityShelf`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/TileEntityShelf.java`

- **L48-L48** [Javadoc] → `public ItemStack swapItemNoUpdate(int slot, ItemStack stack)`
  > {@code swapItemNoUpdate}: puts a stack in a slot and returns what was there, without telling anyone.
- **L97-L97** [Javadoc] → `public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState)`
  > Power changes swap the metadata under this tile entity; it is only replaced when the block goes.
- **L103-L103** [Javadoc] → `public void markDirty()`
  > {@code setChanged()}: a change of the contents, posting {@code block_activate}.
- **L109-L112** [Javadoc] → `void setChanged(@Nullable String gameEvent)`
  > {@code setChanged(event)}: saved, comparators told, the game event posted (none for null), and the clients sent
  > the new contents.

### `OnShelfTransform`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/client/OnShelfTransform.java`

- **L26-L26** [Javadoc] → `private static final float[] SKULL_EXTENTS`
  > What 1.12.2's special renderers draw, in model space (0 to 1), for the transformed bounding box.
- **L74-L74** [Javadoc] → `private static boolean isModernWall(Block block)`
  > Backport Core's {@code ModernWall} (the family's walls), by name so no Core version is needed to link.
- **L84-L84** [Javadoc] → `static float[] specialExtents(ItemStack stack)`
  > @return the extents of a special-rendered item, or null to take them from the model's quads
- **L98-L98** [Javadoc] → `float transformedY(float x, float y, float z)`
  > @return the height of a model-space point once transformed (the half-block offset included)
- **L116-L116** [Javadoc] → `void apply()`
  > Applies the transform to the GL matrix; 1.12.2's renderItem then adds the half-block offset.

### `RenderShelf`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/client/RenderShelf.java`

- **L29-L29** [Javadoc] → `private final Map<IBakedModel, float[]> heights`
  > model -> {minY, maxY} of its quads after its on_shelf transform; weak, so reloaded models go
- **L75-L78** [Javadoc] → `private float[] height(ItemStack stack, IBakedModel model, OnShelfTransform transform)`
  > Vanilla's {@code getModelBoundingBox}: the lowest and highest point of the item's extents after its
  > {@code on_shelf} transform (quads for a baked model, the drawn shape for a special-rendered one).

### `ShelfClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/shelf/client/ShelfClient.java`

- **L8-L8** [Javadoc] → `public final class ShelfClient`
  > The shelf's item renderer; called from the mod's pre-init on a client only.

### `EntityAISpearUse`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/EntityAISpearUse.java`

- **L122-L122** [Javadoc] → `private Vec3d away(EntityLivingBase target, double range, int vertical)`
  > 1.21.11's {@code LandRandomPos.getPosAway}; 1.12.2's generator takes whole blocks.

### `ItemSpear`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/ItemSpear.java`

- **L30-L30** [Javadoc] → `private final Supplier<Object> repair`
  > What repairs it, read late: an ore name, or an item another mod or stream owns.
- **L76-L76** [Javadoc] → `public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment)`
  > At the table: 1.21.11's {@code enchantable/melee_weapon} and {@code enchantable/lunge} (see {@link SpearContent#takes}).
- **L112-L112** [Javadoc] → `public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker)`
  > 1.21.11's {@code Weapon(1)}: a hit wears it by one.
- **L134-L139** [Javadoc] → `public boolean canContinueUsing(ItemStack oldStack, ItemStack newStack)`
  > 1.21.11 keeps a use going while the hand holds the same item ({@code ItemStack.isSameItem}), whatever happened to
  > the stack. Forge's default asks for the very same stack object, so on a client the slot update that follows a
  > charge's wear would end the charge, and the held button would start a new one four ticks later: the charge
  > sound again, the delay again, and every target's cooldown forgotten.

### `SpearAttacks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearAttacks.java`

- **L40-L40** [Javadoc] → `public static final String DAMAGE_TYPE`
  > 1.21.11's {@code damage_type/spear}: "was speared by".
- **L43-L43** [Javadoc] → `private static final Map<Entity, double[]> MOTION`
  > entity -> {x, y, z at the last sample, dx, dy, dz over the tick before it}
- **L45-L45** [Javadoc] → `private static final Map<EntityLivingBase, Map<Entity, Long>> STABBED`
  > wielder -> targets hit in the current charge, with the world time of their last hit
- **L47-L47** [Javadoc] → `private static final Map<EntityLivingBase, Long> FEEDBACK`
  > wielder -> world time of the last charge-hit feedback (1.21.11's {@code lastKineticHitFeedbackTime})
- **L49-L49** [Javadoc] → `private static final Map<Class<?>, Float> CHARGE_SPEED`
  > Vehicles whose charge is faster or slower (1.21.11's {@code Mob.chargeSpeedModifier}), by class.
- **L59-L59** [Javadoc] → `public static void sample(Entity e)`
  > Records an entity's position for this tick (called at the start of every living update).
- **L76-L76** [Javadoc] → `public static void setMotion(Entity e, double dx, double dy, double dz)`
  > Sets an entity's last move outright (blocks per tick), as if it had just moved so.
- **L83-L83** [Javadoc] → `public static Vec3d movement(Entity e)`
  > @return the entity's last move in blocks per tick (1.21.11's {@code getKnownMovement})
- **L94-L97** [Javadoc] → `public static Vec3d motion(Entity e)`
  > @return 1.21.11's {@code KineticWeapon.getMotion}: blocks a second, a mob riding something taking its root
  > vehicle's
- **L106-L106** [Javadoc] → `public static synchronized void setChargeSpeed(Class<? extends Entity> vehicle, float modifier)`
  > Lets a vehicle class charge faster or slower for the mobs riding it (1.21.11's {@code Mob.chargeSpeedModifier}).
- **L111-L111** [Javadoc] → `public static synchronized float chargeSpeed(Entity mob)`
  > @return the charge speed modifier of the vehicle a mob rides, 1 on foot
- **L142-L142** [Javadoc] → `public static boolean canHit(Entity attacker, Entity target)`
  > 1.21.11's {@code PiercingWeapon.canHitEntity}.
- **L158-L162** [Javadoc] → `public static List<Entity> hitsAlong(final EntityLivingBase attacker)`
  > 1.21.11's {@code ProjectileUtil.getHitEntitiesAlong}: every entity whose box (grown by the hitbox margin) the
  > look crosses between the minimum and maximum reach - the maximum pushed out by the wielder's move along their
  > look. A block in the way cuts the line short, and a block nearer than the minimum reach stops it all.
- **L203-L203** [Javadoc] → `public static boolean charged(EntityPlayer player, float leeway)`
  > 1.21.11's {@code Player.cannotAttackWithItem}: a spear jabs only at full charge, the server allowing 5 ticks.
- **L208-L213** [Javadoc] → `public static boolean jab(EntityLivingBase attacker)`
  > The jab: everything along the look ({@link #hitsAlong}) for the wielder's attack damage, with knockback, then
  > Lunge. A player's attack timer starts again.
  >
  > @return true if anything was hit
- **L242-L242** [Javadoc] → `public static void jabSound(EntityLivingBase attacker, SpearTier tier)`
  > The jab's whoosh, for everyone but the wielder (whose own game plays it).
- **L248-L248** [Javadoc] → `public static void useSound(EntityLivingBase user, SpearTier tier)`
  > The charge's start.
- **L254-L254** [Javadoc] → `public static DamageSource source(EntityLivingBase attacker)`
  > A spear hit's damage source: 1.21.11's {@code spear} damage type.
- **L259-L265** [Javadoc] → `public static boolean stab(EntityLivingBase attacker, EnumHand hand, Entity target, float damage, float strength, boolean dealDamage, boolean knockback, boolean dismount)`
  > 1.21.11's {@code stabAttack}, for players and mobs.
  >
  > @param damage    the hit before enchantments
  > @param strength  a player's attack charge (1 for a charge, which is not scaled)
  > @return true if it hurt, knocked back or dismounted the target
- **L368-L368** [Javadoc] → `public static void startCharge(EntityLivingBase user)`
  > A new charge forgets the targets of the last (1.21.11's {@code startUsingItem}).
- **L375-L380** [Javadoc] → `public static boolean feedback(EntityLivingBase user, long now)`
  > 1.21.11's {@code LivingEntity.onKineticHit}: the hit sound and the view's jolt come at most once every 11 ticks a
  > wielder ({@code gameTime - last > 10}), however many targets or hits.
  >
  > @return true if this hit gets its feedback (and records it)
- **L392-L392** [Javadoc] → `public static long lastFeedback(EntityLivingBase user)`
  > @return the world time of the wielder's last charge-hit feedback, or -1
- **L400-L400** [Javadoc] → `public static long lastStab(EntityLivingBase user, Entity target)`
  > @return the world time this charge last hit a target, or -1
- **L409-L409** [Javadoc] → `public static int stabbedLiving(EntityLivingBase user)`
  > @return how many living things this charge has hit (for <i>Mob Kabob</i>)
- **L426-L426** [Javadoc] → `public static float chargeDamage(SpearTier tier, double baseDamage, double relativeSpeed)`
  > The charge's damage before enchantments: the wielder's base attack damage and the closing speed's share.
- **L431-L438** [Javadoc] → `public static boolean chargeTick(EntityLivingBase user, ItemStack stack, int remaining)`
  > One tick of a held charge (1.21.11's {@code KineticWeapon.damageEntities}): after the tier's delay, each target
  > along the look not hit in the last 10 ticks is dismounted, knocked back and damaged as the wielder's speed and
  > closing speed allow, for the wielder's base attack damage plus {@code floor(closing speed x multiplier)}.
  >
  > @param remaining the use's remaining ticks, as {@code onUsingTick} gets them
  > @return true if anything was hit
- **L494-L500** [Javadoc] → `public static int lunge(EntityLivingBase user)`
  > Lunge after a jab (1.21.11's {@code post_piercing_attack}): not riding, gliding or in water, and a player needs
  > more than 6 food points (or creative flight). Wears the spear by one, tires by 4 a level, pushes the wielder along their
  > look's level part by 0.458 a level, and plays the level's lunge sound.
  >
  > @return the level that lunged, 0 if none
- **L539-L539** [Javadoc] → `public static ItemStack spear(EntityLivingBase e)`
  > @return the spear in an entity's main hand, or empty

### `SpearContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearContent.java`

- **L39-L39** [Javadoc] → `public static final EnumEnchantmentType SPEAR`
  > Spears only.
- **L43-L43** [Javadoc] → `public static final ValueTrigger MOB_KABOB`
  > {@code retrofuturetrickytrials:spear_mobs}: living things hit in one charge, for <i>Mob Kabob</i>.
- **L49-L49** [Javadoc] → `private static final Set<Enchantment> MELEE`
  > 1.21.11's {@code enchantable/melee_weapon} enchantments, which 1.12.2 gives swords only.
- **L63-L63** [Javadoc] → `public static ItemSpear spear(SpearTier tier)`
  > @return the spear of a tier, or null while the stream is off
- **L76-L76** [Javadoc] → `static boolean atTable(Enchantment e)`
  > At the enchanting table: the melee set, Lunge, and whatever 1.12.2's types already let on a spear (Unbreaking).
- **L81-L81** [Javadoc] → `public static boolean takes(Enchantment e)`
  > At the anvil: the same, Mending and Curse of Vanishing coming in through their own types.
- **L148-L148** [Javadoc] → `private static void recipe(RegistryEvent.Register<IRecipe> event, SpearTier tier, Object material)`
  > 1.21.11's spear recipe: the material top right, two sticks down to the bottom left.
- **L155-L155** [Javadoc] → `public static boolean holdsSpear(Entity e)`
  > @return true if an entity holds a spear in its main hand

### `SpearEvents`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearEvents.java`

- **L45-L45** [Javadoc] → `public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event)`
  > A spear never mines (1.21.11's {@code Minecraft.continueAttack} skips spears), not even in creative.
- **L72-L75** [Javadoc] → `public static void spawnWeapon(EntityLiving mob, DifficultyInstance difficulty)`
  > Patch P20: the end of {@code EntityZombie.setEquipmentBasedOnDifficulty} and
  > {@code EntityPigZombie.setEquipmentBasedOnDifficulty}.
- **L90-L94** [Javadoc] → `public static void onLightning(EntityStruckByLightningEvent event)`
  > 1.21.11's {@code Pig.thunderHit} gives the zombified piglin its spawn equipment, so one in 20 holds a golden
  > spear. 1.12.2's {@code EntityPig.onStruckByLightning} hands it a golden sword: the same conversion here, then
  > {@link #spawnWeapon}.
- **L185-L185** [Javadoc] → `static int rarityCost(Enchantment.Rarity rarity)`
  > 1.12.2's anvil multipliers: common 1, uncommon 2, rare 4, very rare 8.

### `SpearLoot`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearLoot.java`

- **L34-L34** [Javadoc] → `public static final List<String> ADDED`
  > The tables spears went into, for the self-test.
- **L83-L83** [Javadoc] → `private static boolean fillPlaceholder(LootTable table, SpearTier tier)`
  > Update Aquatic's empty entry named for the spear, replaced by the spear at its weight.
- **L113-L116** [Javadoc] → `static final class EnchantRandomly extends LootFunction`
  > 1.12.2's {@code enchant_randomly} with every enchantment a spear takes: 1.12.2's asks each enchantment's type,
  > and the melee ones (1.21.11's {@code enchantable/melee_weapon}) fit swords only.

### `SpearPoseMath`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearPoseMath.java`

- **L77-L77** [Javadoc] → `public static final class Use`
  > 1.21.11's {@code SpearAnimations.UseParams}: where a charge of so many ticks is in its raise, sway and lowering.
- **L113-L119** [Javadoc] → `public static float[] handUse(float headX, float headY, float zRot, boolean right, SpearTier tier, float ticks, boolean gliding)`
  > 1.21.11's {@code SpearAnimations.thirdPersonHandUse}: the arm held out along the look ({@code -pi/2 + head pitch
  > + 0.8}, about 44 degrees down from level for a level head), clamped, then raised and swayed as a charge of
  > {@code ticks} wears on (nothing more at 0 ticks: a mob just holding a spear).
  >
  > @return {xRot, yRot, zRot}
- **L140-L145** [Javadoc] → `public static boolean spearArm(boolean player, boolean thisArmSpear, boolean zombie, boolean otherArmSpear)`
  > Which arms of a held spear take 1.21.11's {@code ArmPose.SPEAR}: the arm holding a spear, always, idle too, for a
  > mob ({@code HumanoidMobRenderer}) and a player alike ({@code AvatarRenderer} falls back to
  > {@code usesSpearPose}, which answers true for {@code #spears} whether or not the spear is in use); on a zombie-kind
  > mob model ({@code AbstractZombieRenderer}) also the other arm, and the zombie's arms-out pose is skipped.

### `SpearTier`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/SpearTier.java`

- **L13-L13** [Javadoc] → `public static final int CONTACT_COOLDOWN`
  > 1.21.11's {@code KineticWeapon}: a target can be hit again after this many ticks of one charge.
- **L15-L15** [Javadoc] → `public static final float MIN_REACH`
  > 1.21.11's spear {@code AttackRange}: reach 2 to 4.5 (creative 2 to 6.5), hitbox margin 0.125, mobs at half.
- **L22-L22** [Javadoc] → `public static final float MOB_SPEED_FACTOR`
  > A mob's speeds count five times less against the charge's thresholds (1.21.11: 0.2 for non-players).
- **L24-L24** [Javadoc] → `public static final float FORWARD_MOVEMENT`
  > {@code KineticWeapon.forwardMovement}, which only the drawn pose uses.
- **L29-L29** [Javadoc] → `public final float damageBonus`
  > The material's attack damage bonus: a spear hits for 1 + this (a player's base 1).
- **L32-L32** [Javadoc] → `public final float swingSeconds`
  > Seconds per jab: attack speed is 1 / this.
- **L34-L34** [Javadoc] → `public final float damageMultiplier`
  > The charge's damage per block a second of closing speed.
- **L40-L40** [Javadoc] → `public final int swingTicks`
  > The jab's swing animation length, {@code (int) (swing * 20)}.
- **L59-L59** [Javadoc] → `public float attackDamage()`
  > A spear's attack damage, a player's base 1 included.
- **L64-L64** [Javadoc] → `public double attackSpeed()`
  > Attacks a second: 1.21.11's modifier is {@code 1 / swing - 4} over a player's base 4.
- **L69-L69** [Javadoc] → `public int damageUseDuration()`
  > {@code KineticWeapon.computeDamageUseDuration}: the delay and the damage window, how long a mob holds a charge.
- **L74-L74** [Javadoc] → `public static final class Condition`
  > 1.21.11's {@code KineticWeapon.Condition}: until a time, at least a speed and a closing speed (blocks a second).
- **L86-L91** [Javadoc] → `public boolean test(int ticks, double speed, double relative, double factor)`
  > @param ticks    ticks of the charge after its delay
  > @param speed    the wielder's speed along their look, blocks a second
  > @param relative how much faster than the target along that look, at least 0
  > @param factor   1 for a player, 0.2 for a mob

### `SeamlessHeldModel`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/client/SeamlessHeldModel.java`

- **L22-L22** [Javadoc] → `static final float EPS`
  > Model units (a block is 1, a texture pixel 1/16): about a thirtieth of a pixel.
- **L45-L45** [Javadoc] → `static BakedQuad widen(BakedQuad quad)`
  > Pushes an edge strip's corners away from its center along the two axes in its plane.

### `SpearClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/client/SpearClient.java`

- **L55-L58** [Javadoc] → `private static final boolean ITEM_MY_HOLD`
  > Item My Hold - Reforged (client only) draws every held item in a visible hand with its own sway. With it
  > installed an idle spear is left to it, so a spear is held like every other item; charges and jabs stay ours.
- **L60-L65** [Javadoc] → `static boolean ownRender`
  > True while this class draws the spear in first person itself (charge and jab). Otherwise, with Item My Hold -
  > Reforged installed, it draws the spear and gives it its own tool pose, which the long in-hand model's 1.21
  > offsets (made for the plain hand) turn into a huge stretched shaft; the icon with vanilla's handheld
  > transform (like a sword) is held instead.
- **L67-L70** [Javadoc] → `private static final long[] ownEndTick`
  > World tick and partial tick each hand's spear was last drawn by this class: charging or jabbing. Kept apart, as a
  > float of the total world time loses whole ticks past about 16.7 million.
- **L73-L73** [Javadoc] → `private static final float RETURN_TICKS`
  > Ticks Item My Hold's pose eases in from the pointed-out spear after a charge or jab.
- **L76-L76** [Javadoc] → `private static final Map<Entity, Long> FEEDBACK`
  > When each wielder last landed a charge hit (packet 111), for the jolt of its spear in third person.
- **L88-L88** [Javadoc] → `public static void kineticHit(final int entityId, final boolean wood)`
  > Packet 111: a charge hit; the sound at the wielder, and the wielder's own spear jolts.
- **L108-L108** [Javadoc] → `static float feedbackTicks(Entity entity, float partial)`
  > Ticks since {@code entity}'s last charge hit (1.21.11's {@code ticksSinceKineticHitFeedback}); large if none.
- **L243-L248** [Javadoc] → `public void beginReturn(RenderSpecificHandEvent event)`
  > Item My Hold - Reforged draws the idle spear, with its hand, from its own pose, so the moment a charge or jab
  > ended the hand and spear jumped from the pointed-out pose to its resting one. For {@link #RETURN_TICKS} after,
  > an offset (forward, up, tilted: the pointed spear) eases to nothing around its drawing: pushed here, before
  > its handler, and popped by {@link #endReturn}, after it.
- **L324-L324** [Javadoc] → `static final class ByPerspective implements IBakedModel`
  > The icon in the GUI, on the ground and in frames; the in-hand model held, worn and in first person.
- **L328-L328** [Javadoc] → `final IBakedModel handheld`
  > The icon with vanilla's handheld transforms, for Item My Hold - Reforged's first person; may be null.

### `SpearModelHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/client/SpearModelHooks.java`

- **L23-L23** [Javadoc] → `private static ModelBiped entityModel`
  > The entity {@link #pre} was handed, for {@link #post}; see that method.
- **L26-L26** [Javadoc] → `private static ModelBiped zombieModel`
  > The spear arms a zombie-kind model keeps, for {@link #zombieArms}.
- **L53-L56** [Javadoc] → `public static void post(ModelBiped model)`
  > Takes only the model: Mojang's stack-map frames mark the entity parameter unusable by the method's end, so
  > reading it there is a VerifyError in a real client. The entity comes from {@link #pre}'s stash.
- **L100-L104** [Javadoc] → `public static void zombieArms(ModelBiped model)`
  > Patch P21, before every return of {@code ModelZombie.setRotationAngles} and
  > {@code ModelZombieVillager.setRotationAngles}: puts back the spear arms {@link #post} set, over the zombie's
  > arms-out pose. Update Aquatic's drowned model extends {@code ModelZombie}, so it follows, with its swimming after.
- **L118-L124** [Javadoc] → `public static void heldItem(EntityLivingBase living, ItemStack stack, ItemCameraTransforms.TransformType type)`
  > Patch P21, in {@code LayerHeldItem.renderHeldItem} just before the item is drawn (the matrix is at the hand, as
  > 1.21.11's {@code ItemInHandLayer} has it before {@code item.submit}): the held spear's own movement in third
  > person. A jab tips it forward and pushes it out ({@code SpearAnimations.thirdPersonAttackItem}); a charge lowers
  > it to point along the look like a lance, sways it and raises it back at the end ({@code thirdPersonUseItem}).
  > The arm alone ({@link #post}) only holds it upright.

### `SpearPoses`

`src/main/java/com/canoestudio/retrofuturetrickytrials/spear/client/SpearPoses.java`

- **L23-L23** [Javadoc] → `static void firstPersonUse(float feedbackTicks, float ticks, int i, SpearTier tier)`
  > 1.21.11's {@code firstPersonUse}, after its {@code translate(i * 0.56, -0.52, -0.72)}.
- **L36-L36** [Javadoc] → `static void firstPersonAttack(float p, int i)`
  > 1.21.11's {@code firstPersonAttack} (the jab), after the hand's usual placement.
- **L46-L46** [Javadoc] → `static void thirdPersonHandUse(ModelRenderer arm, ModelRenderer head, boolean right, SpearTier tier, float ticks, boolean gliding)`
  > 1.21.11's {@code thirdPersonHandUse} on a model part ({@link SpearPoseMath#handUse}).
- **L54-L58** [Javadoc] → `static void thirdPersonUseItem(SpearTier tier, float ticks, float attack, int i, float feedbackTicks)`
  > 1.21.11's {@code thirdPersonUseItem}: the held spear while charging, on the item's matrix at the hand. It drops
  > from upright to point along the look (70 degrees over the raise), slides forward by {@code forwardMovement}, turns
  > its blade ahead and swings back as the sway starts, and comes back up at the end of the damage window.
- **L73-L73** [Javadoc] → `static void thirdPersonAttackItem(float attack)`
  > 1.21.11's {@code thirdPersonAttackItem}: the jab tips the held spear forward and pushes it out.
- **L84-L84** [Javadoc] → `static void thirdPersonAttackHand(ModelRenderer arm, float p)`
  > 1.21.11's {@code thirdPersonAttackHand}: the jab's thrust, in place of the sword's swing.

### `BlockTrialSpawner`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/BlockTrialSpawner.java`

- **L106-L106** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > A spawn egg sets the mob of both configs, as 1.21's {@code SpawnEggItem.useOn}.

### `BlockVault`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/BlockVault.java`

- **L98-L101** [Javadoc] → `public TileEntity createTileEntity(World world, IBlockState state)`
  > Placing {@code ominous=true} (as a structure does) makes an ominous vault: the flag, the ominous
  > trial key and the ominous reward table.
- **L143-L143** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > 1.21's {@code useItemOn}: any item, while active, is tried as the key.

### `ChamberRules`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/ChamberRules.java`

- **L30-L30** [Javadoc] → `public static final String FILE`
  > The pack's file, in {@link TrialData#folder()}.
- **L32-L32** [Javadoc] → `static final int COOLDOWN`
  > What vanilla's chamber spawners rest for and see.
- **L38-L38** [Javadoc] → `private static final List<Object[]> API`
  > Rules mods gave in code: source name, then the JSON, read again at each reload.
- **L40-L40** [Javadoc] → `private static final ThreadLocal<Long> CHAMBER`
  > The chamber being built (its start chunk, packed), or null outside one.
- **L134-L134** [Javadoc] → `public static synchronized void add(String source, JsonObject json)`
  > Rules from a mod, in the file's format; read with the pack's at each server start (after the pack's).
- **L139-L143** [Javadoc] → `public static synchronized void reload(List<String> problems)`
  > Reads the pack's file and the mods' rules again.
  >
  > @param problems where each problem found goes, as a line naming the file and the field
- **L390-L390** [Javadoc] → `static String ominousFor(String normal)`
  > @return {@code .../ominous} for a {@code .../normal} config when that file exists, else the normal config itself
- **L405-L405** [Javadoc] → `public static void inChamber(long chamber, Runnable build)`
  > Runs {@code build} with the chamber that starts in that chunk as the one being built.
- **L420-L420** [Javadoc] → `public static TemplateBlock process(World world, BlockPos pos, TemplateBlock block, Random random)`
  > A chamber template's processor: its trial spawners and vaults, as the rules and events say.
- **L437-L437** [Javadoc] → `private static Random choice(World world, long chamber, Rule rule, String about)`
  > @return the random a rule decides with in one chamber: the same for every block of it the rule looks at
- **L528-L528** [Javadoc] → `public static synchronized int[] counts()`
  > @return the rules read, for the self-test: spawner rules, then vault rules

### `DropChances`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/DropChances.java`

- **L8-L8** [Javadoc] → `final class DropChances`
  > A mob's equipment drop chances, which 1.12.2 keeps private: hands and armor, by slot index.

### `EntityOminousItemSpawner`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/EntityOminousItemSpawner.java`

- **L97-L102** [Javadoc] → `private Entity projectile(ItemStack stack)`
  > Fires a projectile item straight down with its dispenser numbers (1.21's {@code ProjectileItem}):
  > power 1.1 and spread 6 for arrows, 1.375 and 3 for thrown potions, 1 and 6.67 for charges.
  >
  > @return the projectile, or null when the item is not one

### `Json`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/Json.java`

- **L19-L19** [Javadoc] → `final class Json`
  > JSON and NBT, both ways, as 1.21's codecs read the same data from either.
- **L83-L83** [Javadoc] → `static NBTTagIntArray uuid(UUID id)`
  > 1.16+'s UUID as four ints, most significant first.

### `ModernIds`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/ModernIds.java`

- **L21-L21** [Javadoc] → `private static final String[] NAMESPACES`
  > Where a 1.21 name is looked for after {@code minecraft}, in order.
- **L28-L28** [Javadoc] → `public static ItemStack stack(String id)`
  > @return a stack of one of the item a 1.21 id names, or null if this game has none
- **L56-L56** [Javadoc] → `public static ResourceLocation entity(String id)`
  > @return the registry name this game spawns a 1.21 entity id under, or null

### `ModernLoot`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/ModernLoot.java`

- **L37-L37** [Javadoc] → `public static List<ItemStack> roll(WorldServer world, String table, Random random, float luck)`
  > @return the items of a roll, split into stacks no bigger than each item allows
- **L115-L115** [Javadoc] → `private static boolean available(JsonObject entry)`
  > An item entry whose item (or potion, or enchantment) this game lacks takes no part in its pool.
- **L264-L264** [Javadoc] → `static final java.util.Set<String> FUNCTIONS`
  > The functions a pack's table may use; {@link TrialDataCheck} warns about any other.
- **L285-L285** [Javadoc] → `private static ItemStack withName(ItemStack stack, @Nullable JsonElement name)`
  > {@code set_name}: a plain string, or a text component (its {@code text}, or the whole component as JSON).
- **L305-L305** [Javadoc] → `private static ItemStack withTrim(ItemStack stack, JsonObject fn)`
  > {@code set_components} with a {@code minecraft:trim}: 1.21's trial chamber gear, bolt and flow in copper.
- **L321-L321** [Javadoc] → `public static <T> T trimPart(java.util.Collection<T> parts, String vanillaId)`
  > @return the registered pattern or material whose id path is the vanilla id's, ours first
- **L353-L353** [Javadoc] → `private static List<PotionEffect> effectsOnly(String id)`
  > A potion 1.21 has and 1.12.2 lacks, as its effects.
- **L363-L363** [Javadoc] → `private static Object potionOf(String id)`
  > @return a potion type, or the effects list (wrapped) for a potion only 1.21 has; null when neither
- **L373-L373** [Javadoc] → `static ItemStack withPotion(ItemStack stack, String id)`
  > 1.21 gives any arrow a potion; 1.12.2 makes that a tipped arrow.

### `Omens`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/Omens.java`

- **L13-L13** [Javadoc] → `public static final int TRIAL_OMEN_PER_BAD_OMEN_LEVEL`
  > 1.21: 15 minutes of Trial Omen per level of Bad Omen.
- **L38-L38** [Javadoc] → `static void transformBadOmenIntoTrialOmen(EntityPlayer player)`
  > 1.21's {@code transformBadOmenIntoTrialOmen}.

### `SpawnData`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/SpawnData.java`

- **L23-L23** [Javadoc] → `final NBTTagCompound entity`
  > The entity's NBT, as written (its {@code id} may be a 1.21 name).
- **L27-L27** [Javadoc] → `final float[] dropChances`
  > Per slot (EntityEquipmentSlot ordinal), the drop chance of equipment put there.
- **L41-L41** [Javadoc] → `static SpawnData empty()`
  > An empty spawn: nothing to spawn.
- **L151-L151** [Javadoc] → `ResourceLocation entityId()`
  > @return the entity's id in this game, or null when it has none or this game lacks the mob
- **L162-L162** [Javadoc] → `boolean onlyId()`
  > As 1.21: "only an id" means the mob is finalized like a natural spawn (its random gear).
- **L167-L167** [Javadoc] → `Entity create(World world)`
  > @return the entity, made but not yet in the world, or null when this game can't make it
- **L193-L193** [Javadoc] → `void equip(EntityLiving mob)`
  > 1.21's {@code Mob.equip(EquipmentTable)}: each item into the slot it belongs in.

### `SpawnerConfig`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/SpawnerConfig.java`

- **L19-L19** [Javadoc] → `final String id`
  > The registry name this config came from (stored by name), or null for one written inline.
- **L69-L69** [Javadoc] → `long ticksBetweenItemSpawners()`
  > Between ominous item spawners, always 8 seconds in 1.21.
- **L74-L74** [Javadoc] → `SpawnerConfig withSpawning(String entityId)`
  > As 1.21's {@code withSpawning}: this config with its mobs replaced by one entity (a spawn egg's).
- **L98-L101** [Javadoc] → `public static SpawnerConfig named(String id)`
  > @return the registered config of that name (for example
  > {@code minecraft:trial_chamber/melee/zombie/normal}), or null when no file has it
- **L123-L123** [Javadoc] → `public String id()`
  > @return this config's name, or null for one written inline

### `TileEntityTrialSpawner`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TileEntityTrialSpawner.java`

- **L45-L49** [Javadoc] → `static final String MOB_TAG`
  > Marks a mob this spawner made, in its Forge entity data, which a copy of the mob keeps: {@code Pos} (the
  > spawner), {@code Dim} and {@code Mob} (the UUID the spawner tracks). Mods that replace mobs on spawn (Special
  > Mobs) cancel the join and add a copy with a new UUID; the copy hands the spawner its new UUID.
- **L51-L51** [Javadoc] → `private static final int REPLACEMENT_WAIT`
  > How long a mob whose join was cancelled holds its place, waiting for a replacement.
- **L63-L63** [Javadoc] → `private final Map<UUID, Long> awaitingReplacement`
  > Tracked mobs whose join was cancelled, to the time they stop waiting for a replacement. Not saved.
- **L100-L105** [Javadoc] → `public boolean configure(String normalConfig, String ominousConfig)`
  > Sets the spawner's configs by name, as a trial chamber does: for example
  > {@code minecraft:trial_chamber/melee/zombie/normal} and {@code .../ominous}.
  >
  > @return false when either name has no config
- **L136-L136** [Javadoc] → `public void overridePeacefulAndMobSpawnRule()`
  > For tests, as vanilla's own: spawn in peaceful and without the mob-spawning rule.
- **L141-L141** [Javadoc] → `public void onlySelectPlayers(@Nullable List<? extends EntityPlayer> players)`
  > For tests, as vanilla's {@code EntitySelector.onlySelectPlayers}: only these count as players.
- **L391-L391** [Javadoc] → `public Entity getOrCreateDisplayEntity(TrialSpawnerPhase phase)`
  > The mob shown spinning inside: the next one to spawn. On the server only its presence matters.
- **L467-L467** [Javadoc] → `private List<UUID> detect(World world, boolean lineOfSight)`
  > 1.21's {@code PlayerDetector.NO_CREATIVE_PLAYERS}.
- **L484-L484** [Javadoc] → `/** Set while this posts`
  > Sight from {@code from} to the center of {@code target}: nothing in between, or the target itself.
- **L485-L485** [Javadoc] → `private static boolean specialSpawning`
  > Set while this posts {@code SpecialSpawn}, which has no spawner to name it (1.21.11's {@code TRIAL_SPAWNER}).
- **L488-L488** [Javadoc] → `public static boolean spawning()`
  > @return true while a trial spawner is asking {@code SpecialSpawn}, so natural-spawn listeners can tell it apart
- **L493-L493** [Javadoc] → `public static boolean specialSpawn(EntityLiving mob, World world, double x, double y, double z)`
  > Posts {@code SpecialSpawn} as the trial spawner does (no spawner); public for the self-test.
- **L532-L532** [Javadoc] → `private static void dropPreservedEquipment(EntityLiving mob)`
  > Equipment a mob picked up (drop chance above 1) falls when it vanishes, as in 1.21.
- **L550-L550** [Javadoc] → `private boolean spawnMob(WorldServer world)`
  > Spawns one mob; true when it counts as spawned (it joined, or a cancelled join waits for a replacement).
- **L618-L621** [Javadoc] → `void mobJoined(Entity mob, UUID was)`
  > A mob carrying this spawner's mark joined. If it is a copy of a tracked mob (a new UUID for one whose join was
  > cancelled, or that died as the copy came), the spawner tracks the copy in its place.
- **L650-L650** [Javadoc] → `static void spawnItemUp(World world, ItemStack stack, BlockPos pos)`
  > 1.21's {@code DefaultDispenseItemBehavior.spawnItem} upward from 1.2 blocks above the block's bottom.
- **L747-L747** [Javadoc] → `public void overrideEntityToSpawn(String entityId)`
  > A spawn egg's mob for both configs, as 1.21's {@code overrideEntityToSpawn}.
- **L828-L828** [Javadoc] → `public NBTTagCompound getUpdateTag()`
  > As 1.21: the client gets the next mob (to show it) and, while active, when it spawns (for the spin).

### `TileEntityVault`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TileEntityVault.java`

- **L61-L61** [Javadoc] → `public void setConfig(VaultSettings config)`
  > Sets what the vault gives and takes ({@link VaultSettings#normal}, {@link VaultSettings#ominous}).
- **L67-L67** [Javadoc] → `public void onlySelectPlayers(@Nullable List<? extends EntityPlayer> players)`
  > For tests: only these count as players nearby.
- **L97-L100** [Javadoc] → `public boolean ominousFlag()`
  > Whether this is an ominous vault. The block's metadata holds its facing and phase; the
  > {@code ominous} state (fixed for a vault's life) is kept here and shown by the block's actual state.
- **L116-L116** [Javadoc] → `public void makeOminous()`
  > As trial chambers' ominous vault: the ominous state, key and loot table.
- **L250-L250** [Javadoc] → `public void tryInsertKey(WorldServer world, EntityPlayer player, ItemStack held)`
  > 1.21's {@code tryInsertKey}, from a right click with an item while active.
- **L342-L342** [Javadoc] → `private void updateConnectedPlayersWithinRange(WorldServer world, double range)`
  > Players nearby who haven't opened the vault (1.21's {@code INCLUDING_CREATIVE_PLAYERS}, no sight needed).

### `TrialContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialContent.java`

- **L26-L26** [Javadoc] → `private static final int TRIAL_OMEN_COLOR`
  > 1.21's Trial Omen and Bad Omen colors.
- **L30-L30** [Javadoc] → `public static final ItemTrigger VAULT_USED`
  > A key used on an active vault, normal or ominous (1.21's {@code item_used_on_block} there).
- **L39-L39** [Javadoc] → `public static Potion badOmen`
  > Our copy of Bad Omen, null when Village &amp; Pillage provides it.
- **L41-L41** [Javadoc] → `public static Item ominousBottle`
  > 1.21's ominous bottle, ours whenever trials are on.
- **L51-L51** [Javadoc] → `public static boolean copiesOmens()`
  > A copy of Village &amp; Pillage's Bad Omen, only without it.

### `TrialData`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialData.java`

- **L21-L21** [Javadoc] → `public static final String FOLDER`
  > Under the config folder: a pack's trial files.
- **L31-L31** [Javadoc] → `public static synchronized JsonElement read(String kind, String id)`
  > @return the parsed file, or null when neither place has it
- **L44-L44** [Javadoc] → `public static synchronized void register(String kind, ResourceLocation id, JsonElement json)`
  > A file given in code, below a pack's file of the same name and above ours.
- **L51-L51** [Javadoc] → `public static synchronized void reload()`
  > Forgets every file read, so the next read sees a pack's edits.
- **L56-L56** [Javadoc] → `public static File folder()`
  > @return {@code config/retrofuturetrickytrials/trials}, or null before Forge knows the config folder
- **L63-L63** [Javadoc] → `static File packFile(String kind, ResourceLocation rl)`
  > @return the pack's file for a name, or null when the pack has none
- **L74-L74** [Javadoc] → `static synchronized boolean builtIn(String kind, ResourceLocation rl)`
  > @return true when a file of that name is in the jar or was registered in code (a pack's own aside)

### `TrialDataCheck`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialDataCheck.java`

- **L31-L31** [Javadoc] → `public static synchronized List<String> run()`
  > Server start (before any world loads).
- **L60-L60** [Javadoc] → `public static synchronized List<String> problems()`
  > @return the problems the last {@link #run} found
- **L198-L198** [Javadoc] → `static void table(String at, String name, List<String> problems)`
  > Reports a loot table name that neither a trial file nor any jar's 1.12.2 loot tables have.
- **L214-L214** [Javadoc] → `private static boolean oldTable(ResourceLocation rl)`
  > @return true when some jar has it as 1.12.2's {@code assets/<namespace>/loot_tables/<path>.json}

### `TrialMessage`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialMessage.java`

- **L15-L15** [Javadoc] → `public static final int SPAWN_PARTICLES`
  > A mob spawned: flames at the spawner.
- **L17-L17** [Javadoc] → `public static final int SPAWN_MOB`
  > A mob spawned: sound and flames where it stands.

### `TrialSpawnerPhase`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/TrialSpawnerPhase.java`

- **L5-L5** [Javadoc] → `public enum TrialSpawnerPhase implements IStringSerializable`
  > 1.21's {@code TrialSpawnerState}: the block state property {@code trial_spawner_state}, with its light and look.
- **L14-L14** [Javadoc] → `public enum Particles`
  > What the client draws in each phase (1.21's {@code ParticleEmission}).

### `VaultPhase`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/VaultPhase.java`

- **L5-L5** [Javadoc] → `public enum VaultPhase implements IStringSerializable`
  > 1.21's {@code VaultState}: the block state property {@code vault_state}, with its light.

### `VaultSettings`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/VaultSettings.java`

- **L32-L32** [Javadoc] → `public static VaultSettings normal()`
  > A vault as players place it, and the normal vault of trial chambers: a trial key for the reward table.
- **L37-L37** [Javadoc] → `public static VaultSettings ominous()`
  > The ominous vault of trial chambers: an ominous trial key for the ominous reward table.
- **L42-L42** [Javadoc] → `boolean isOminousReward()`
  > @return true for the ominous vault's settings: the ominous trial key and the ominous reward table
- **L74-L74** [Javadoc] → `static ItemStack stack(NBTTagCompound tag)`
  > A stack in 1.12.2's form ({@code Count}), or 1.21's ({@code count}, a 1.21 name).

### `Weighted`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/Weighted.java`

- **L9-L9** [Javadoc] → `public final class Weighted<T>`
  > 1.21's {@code WeightedList}: values with integer weights, one drawn in proportion to its weight.

### `ParticleTrial`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/client/ParticleTrial.java`

- **L88-L88** [Javadoc] → `ParticleTrial colors(int from, int to)`
  > The ominous spawning streak runs from one color to another.

### `RenderTrialSpawner`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/client/RenderTrialSpawner.java`

- **L10-L10** [Javadoc] → `final class RenderTrialSpawner extends TileEntitySpecialRenderer<TileEntityTrialSpawner>`
  > The mob spinning inside a trial spawner: 1.21's {@code TrialSpawnerRenderer}, as the mob spawner draws it.

### `RenderVault`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/client/RenderVault.java`

- **L13-L13** [Javadoc] → `final class RenderVault extends TileEntitySpecialRenderer<TileEntityVault>`
  > The item turning inside a lit vault: 1.21's {@code VaultRenderer}, 10 degrees a tick, 0.4 blocks up.

### `TrialFx`

`src/main/java/com/canoestudio/retrofuturetrickytrials/trial/client/TrialFx.java`

- **L72-L72** [Javadoc] → `public static void schedule(final int event, final long pos, final int data)`
  > From the network thread: run on the client thread.
- **L203-L203** [Javadoc] → `public static void tickSpawner(TileEntityTrialSpawner te, boolean ominous)`
  > 1.21's {@code TrialSpawner.tickClient}: the phase's particles, the mob's spin, the crackle.
- **L253-L253** [Javadoc] → `public static void tickVault(TileEntityVault te, boolean ominous)`
  > 1.21's {@code VaultBlockEntity.Client.tick}.
- **L300-L300** [Javadoc] → `public static void ominousSpawning(EntityOminousItemSpawner e)`
  > 1.21's {@code OminousItemSpawner.addParticles}, every 5 ticks.

### `TuffContent`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tuff/TuffContent.java`

- **L28-L28** [Javadoc] → `public static Block tuff`
  > Our tuff, when we register the copy; null when Caves &amp; Cliffs provides it or the stream is off.
- **L30-L30** [Javadoc] → `private static Block tuffModel`
  > The tuff every shape is cut from: ours, or an unregistered twin standing in for the owner's.
- **L126-L126** [Javadoc] → `private static void shapes(IForgeRegistry<IRecipe> registry, Block base, Shapes s)`
  > Vanilla's three shape recipes: 6 to 4 stairs, 3 to 6 slabs, 6 to 6 walls.

### `EnderPearlChunks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/EnderPearlChunks.java`

- **L34-L34** [Javadoc] → `static final int TIMEOUT`
  > 1.21.2's {@code TicketType.ENDER_PEARL} timeout.
- **L36-L36** [Javadoc] → `static final String SAVED`
  > Player data key for the pearls saved with a player who logged out.
- **L45-L45** [Javadoc] → `public static void init()`
  > Registers the (unused) callback Forge needs before any ticket; tickets left from a crash are released.
- **L57-L57** [Javadoc] → `static final class Loader`
  > One pearl's ticket: its 3x3 around {@link #center}, and chunks it left, each with the tick it is let go.
- **L69-L69** [Javadoc] → `public static int forcedFor(World world)`
  > @return the chunks a pearl keeps loaded in this world, for the self-test

### `GameRuleTweaks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/GameRuleTweaks.java`

- **L57-L57** [Javadoc] → `static boolean rule(World world, String name, boolean byDefault)`
  > @return the rule's value, or its default where the world lacks it or the setting is off
- **L74-L78** [Javadoc] → `public static int fireSpreadRadius(World world)`
  > 26.1's {@code fire_spread_radius_around_player} (Backport Core 1.6.0's {@code GameRuleNames}): -1 while fire
  > ticks away from players, 0 while {@code doFireTick} is off, else the radius (128 unless set). With the setting
  > off, 128.

### `Leads`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/Leads.java`

- **L46-L46** [Javadoc] → `public static final float SNAP`
  > 1.21.6's {@code Leashable.LEASH_TOO_FAR_DIST}.
- **L52-L52** [Javadoc] → `public static float snapDistance()`
  > {@code EntityCreature.updateLeashedState}'s two 10.0F (patch P7).
- **L61-L61** [Javadoc] → `static final double ELASTIC`
  > {@code Leashable.LEASH_ELASTIC_DIST}.
- **L63-L63** [Javadoc] → `static final double ELASTIC_XZ`
  > {@code Leashable.AXIS_SPECIFIC_ELASTICITY}.
- **L66-L66** [Javadoc] → `static final double TORSION`
  > {@code Leashable.TORSIONAL_ELASTICITY} and {@code STIFFNESS}.
- **L69-L69** [Javadoc] → `static final double[][] ENTITY_POINT`
  > {@code ENTITY_ATTACHMENT_POINT}, {@code LEASHER_ATTACHMENT_POINT} and {@code SHARED_QUAD_ATTACHMENT_POINTS}.
- **L74-L74** [Javadoc] → `private static final Map<Entity, double[]> ANGULAR`
  > {@code LeashData.angularMomentum}, per leashed mob.
- **L77-L77** [Javadoc] → `public static final String BREAK_SOUND`
  > {@code SoundEvents.LEAD_BREAK}.
- **L80-L83** [Javadoc] → `public static final SoundEvent[] SOUNDS`
  > The tweaks' sound events (tools/tweaks/.sounds), made here and touched from pre-init so they exist before the sound
  > registry event, which registers what Content has made by then (made later, an event is never registered).
- **L88-L96** [Javadoc] → `public static boolean creatureLeash(EntityCreature mob)`
  > Patch P7, right after {@code super.updateLeashedState()}: 1.21.6's {@code Leashable.tickLeash} for a leashed
  > creature. Past 12 blocks (centers) the lead snaps with the break sound; past the elastic distance it pulls as a
  > damped spring at the mob's attachment point, turning the mob, and drags it with 0.11 of the holder's relative
  > motion. Closer, 1.12.2's own walk toward the holder runs (the method goes on: {@code closeRangeLeashBehaviour}).
  > A sitting tameable keeps 1.12.2's rule; a happy ghast has its own method.
  >
  > @return true when the rest of 1.12.2's method is to be skipped
- **L134-L134** [Javadoc] → `static boolean elastic(EntityCreature mob, Entity holder)`
  > {@code checkElasticInteractions}: false when no attachment point is past the elastic distance.
- **L186-L186** [Javadoc] → `private static Vec3d yRot(double x, double y, double z, double angle)`
  > {@code Vec3.yRot}.
- **L193-L193** [Javadoc] → `private static Vec3d movement(Entity e)`
  > {@code getKnownMovement}: a server player's motion fields are not kept, so its last step.
- **L201-L201** [Javadoc] → `private static Vec3d holderMovement(Entity e)`
  > {@code getHolderMovement}: a mob without AI counts as still.
- **L206-L206** [Javadoc] → `static float angularFriction(Entity e)`
  > {@code Leashable.angularFriction}.
- **L216-L216** [Javadoc] → `public static double angularMomentum(Entity e)`
  > For the self-test.
- **L222-L222** [Javadoc] → `public static double ropeWidth()`
  > 1.21.6's rope is twice 1.12.2's 0.025 wide ({@code LeashFeatureRenderer.LEASH_WIDTH}); patch P28.
- **L231-L235** [Javadoc] → `public static boolean dropAll(Entity holder)`
  > 1.21.6's {@code dropAllLeashConnections}: every lead the entity holds drops, with the break sound once.
  >
  > @return true if one did
- **L247-L247** [Javadoc] → `public static void onRightClickItem(PlayerInteractEvent.RightClickItem event)`
  > 1.21.6's {@code FireworkRocketItem.use}: a rocket boost while gliding lets go of every lead.
- **L257-L261** [Javadoc] → `public static void onKnot(PlayerInteractEvent.EntityInteract event)`
  > 1.21.6's {@code LeashFenceKnotEntity.interact}: shears cut every lead on the knot; else the player's own mobs are
  > tied to it, as in 1.12.2; else, not sneaking, the knot's mobs move onto the player (1.12.2 dropped their leads);
  > sneaking with nothing to tie does nothing.
- **L314-L318** [Javadoc] → `public static void postInit()`
  > 1.21.6's {@code ShearsDispenseItemBehavior}: shears in a dispenser cut the leads of a mob in front first, else do
  > what shears did there before (another mod's behavior, or dropping them). From post-init, so it wraps whatever other
  > mods registered.
- **L336-L336** [Javadoc] → `public static boolean dispenserCut(IBlockSource source)`
  > The first mob in the block in front with leads on it or from it loses them all.
- **L385-L385** [Javadoc] → `static boolean canHold(EntityLiving mob)`
  > 1.21.6's {@code Leashable.canBeLeashed} for 1.12.2's mobs: no monsters, water or ambient mobs, no babies.
- **L391-L391** [Javadoc] → `static List<EntityLiving> ledBy(Entity around, Entity holder)`
  > The leashed mobs within 1.21.6's 32-block box whose holder is {@code holder}.
- **L404-L404** [Javadoc] → `static double distance(Entity a, Entity b)`
  > 1.21.6 measures leads between the centers of the two boxes.
- **L414-L414** [Javadoc] → `static boolean snip(EntityLiving mob, EntityPlayer player, ItemStack shears, EnumHand hand)`
  > Shears cut a mob's own lead and the leads of every mob it holds (1.21.6's {@code shearOffAllLeashConnections}).

### `MechanicsHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/MechanicsHooks.java`

- **L42-L48** [Javadoc] → `public static boolean projectileKnockback(EntityLivingBase target, DamageSource source, Entity attacker)`
  > P6, in {@code EntityLivingBase.attackEntityFrom} just before 1.12.2's {@code if (attacker != null) knockBack(...)}:
  > 1.21's {@code LivingEntity.hurtServer} knocks back from a projectile's own direction of travel (potions and
  > fireworks: away from themselves), whoever shot it, and also when nothing did (a dispenser).
  >
  > @return true when this knocked back, so 1.12.2's shooter-based knockback is skipped
- **L72-L72** [Javadoc] → `static boolean isProjectile(Entity e)`
  > 1.21's {@code Projectile}s that exist in 1.12.2.
- **L80-L83** [Javadoc] → `public static Block doorMatch(Block found, Block door)`
  > P8, {@code ItemDoor.placeDoor}'s {@code getBlock() == door} tests for a neighboring door: 1.21's
  > {@code DoorBlock.getHinge} counts a door of any material, so a new door pairs with it.
- **L90-L98** [Javadoc] → `public static boolean fireIdle(Block fire, World world, BlockPos pos, Random rand)`
  > P9, the head of {@code BlockFire.updateTick}: 1.21.5's fire neither burns nor spreads unless a player is within
  > 128 blocks ({@code ServerLevel.canSpreadFireAround}); it only schedules its next tick. The distance is 26.1's
  > {@code fire_spread_radius_around_player} (Backport Core's {@code GameRuleNames}, over 1.21.5's
  > {@code allowFireTicksAwayFromPlayer}): -1 anywhere, 0 nowhere (1.12.2's {@code doFireTick} off), else that
  > radius.
  >
  > @return true to skip this tick
- **L120-L120** [Javadoc] → `public static boolean protectionStacks()`
  > P10: whether {@code EnchantmentProtection}'s two helpers use the additive rules below.
- **L125-L125** [Javadoc] → `static int armorLevels(Enchantment ench, EntityLivingBase living)`
  > The sum of an enchantment's levels over the armor worn (1.21 adds an attribute modifier per piece).
- **L136-L136** [Javadoc] → `public static int fireTime(EntityLivingBase living, int ticks)`
  > 1.21's {@code burning_time}: 15% less per level of Fire Protection, summed over every piece.
- **L142-L142** [Javadoc] → `public static double blastKnockback(EntityLivingBase living, double knockback)`
  > 1.21's {@code explosion_knockback_resistance}: 15% per level of Blast Protection, summed, at most all of it.
- **L150-L150** [Javadoc] → `public static boolean crystalIgnores(DamageSource source)`
  > P11, the head of {@code EntityEnderCrystal.attackEntityFrom}: 1.21's crystal is fire immune.
- **L159-L159** [Javadoc] → `static void splashedAt(EntityPotion potion, Vec3d at)`
  > Where a splash potion hit, recorded from its impact event, which comes just before {@code applySplash}.
- **L164-L168** [Javadoc] → `public static double splashDistanceSq(EntityPotion potion, Entity entity)`
  > P12, {@code EntityPotion.applySplash}'s {@code getDistanceSq(entity)}: 1.21.2's {@code ThrownSplashPotion} measures
  > from its box, moved to the hit, to the mob's box grown by the projectile margin; 1.12.2 from its center to the
  > mob's feet. Both keep 1.12.2's "under 16, strength 1 - distance / 4".
- **L191-L194** [Javadoc] → `public static void hideMapMarkers(MapData data, EntityPlayer holder)`
  > P13, at the end of {@code MapData.updateVisiblePlayers}: 1.21.2's {@code MapItemSavedData.tickCarriedBy} removes
  > the marker of every other player wearing a carved pumpkin (1.12.2's pumpkin, the same block).
- **L220-L223** [Javadoc] → `public static boolean platformBlock(World world, BlockPos pos, IBlockState state)`
  > P14, {@code Teleporter.placeInPortal}'s {@code setBlockState} calls building the End's obsidian platform: 1.21's
  > {@code EndPlatformFeature} breaks what was there as if mined, dropping it, before placing obsidian or air.

### `MoreTweaks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/MoreTweaks.java`

- **L39-L39** [Javadoc] → `public static boolean isWolfFood(ItemStack stack)`
  > 1.21.2's {@code #wolf_food}: {@code #meat} (1.12.2's wolf meat), the four fish, cooked cod and salmon, rabbit stew.
- **L48-L48** [Javadoc] → `static boolean isNewWolfFood(ItemStack stack)`
  > The foods 1.21.2 added to {@code #wolf_food}: every fish (raw and cooked) and rabbit stew.
- **L53-L56** [Javadoc] → `public static boolean wolfBreedingItem(ItemStack stack)`
  > P29, the head of {@code EntityWolf.isBreedingItem}: true for fish and rabbit stew, so wolves breed on them, grow
  > up on them and beg for them (1.12.2's {@code EntityAIBeg} asks the same).
- **L61-L65** [Javadoc] → `public static void onInteract(PlayerInteractEvent.EntityInteract event)`
  > 1.21.11's {@code Wolf.mobInteract}: a hurt tame wolf eats any wolf food and heals twice its nutrition. Fish and
  > stew otherwise go through 1.12.2's {@code EntityAnimal} breeding and growing, here so the stew leaves its bowl
  > ({@code Mob.usePlayerItem}'s use remainder, 1.21.2).
- **L107-L107** [Javadoc] → `static void use(EntityPlayer player, EnumHand hand, ItemStack stack)`
  > 1.21.11's {@code Mob.usePlayerItem}: one used (not in creative), and rabbit stew's bowl given back.
- **L129-L129** [Javadoc] → `private static final ThreadLocal<double[]> ORB_MOTION_Y`
  > The vertical motion an orb moved with this tick, between P30's two calls (one orb ticks at a time per thread).
- **L132-L132** [Javadoc] → `public static void orbMove(EntityXPOrb orb, MoverType type, double x, double y, double z)`
  > P30, in place of {@code EntityXPOrb.onUpdate}'s {@code this.move(...)}: the same move, remembering its y.
- **L138-L141** [Javadoc] → `public static void orbLanded(EntityXPOrb orb)`
  > P30, before {@code EntityXPOrb.onUpdate} returns: 1.21.4's {@code ExperienceOrb.tick}, an orb that lands faster
  > than its gravity bounces back up with 0.4 of its speed. 1.12.2's landing sets the motion to 0.
- **L154-L154** [Javadoc] → `private static SoundType iron`
  > 1.21.5's {@code SoundType.IRON}: the five {@code block.iron.*} events, volume and pitch 1.
- **L157-L157** [Javadoc] → `static final String[] IRON_BLOCKS`
  > The blocks of {@code SoundType.IRON} in 1.21.5 (and {@code BlockSetType.IRON}'s three).
- **L160-L160** [Javadoc] → `public static void preInit()`
  > Pre-init: the sound events, so the sound registry event registers them.
- **L167-L167** [Javadoc] → `public static void init()`
  > Init: the iron blocks take the iron sounds (the blocks registered under those names now, a replacement too).
- **L194-L194** [Javadoc] → `public static SoundType ironSoundType()`
  > @return the iron sound type, or null while the change is off; for the self-test
- **L203-L206** [Javadoc] → `public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event)`
  > 1.21.6's {@code FireworkRocketItem.useOn} passes while the player glides, so the use goes on to the item's own
  > use, the boost. The block is still used first (a door, a chest), as in 1.21.6; only the placing is skipped.

### `PortalTravel`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/PortalTravel.java`

- **L52-L52** [Javadoc] → `public static final String PORTAL_TNT`
  > Set on TNT that came through a portal (Forge entity data, so it follows the TNT through saving and travel).
- **L55-L55** [Javadoc] → `private static final Map<UUID, UUID> PEARL_OWNERS`
  > Thrown pearl -> its thrower, kept for the pearl's later copies in other dimensions.
- **L69-L72** [Javadoc] → `public static int cooldown(Entity entity)`
  > {@code Entity.getPortalCooldown}'s 300 (patch P5). 1.21.2's {@code getDimensionChangingDelay}: a mount whose
  > first rider is a player waits that player's 10 ticks, boats and minecarts 10, projectiles 2, anything else 300.
- **L108-L108** [Javadoc] → `public static void tick(World world, boolean riders, boolean tnt)`
  > One world's check, also run by the self-test.
- **L173-L173** [Javadoc] → `public static void onDetonate(ExplosionEvent.Detonate event)`
  > TNT that came through a portal leaves portal blocks standing (1.21's PrimedTnt).
- **L187-L192** [Javadoc] → `public static Entity carry(Entity entity, int dimension, @Nullable ITeleporter teleporter)`
  > Sends an entity and its riders to a dimension: the entity first, by {@code teleporter} (the world's own when
  > null), then each rider to the entity's new position, mounted again.
  >
  > @return the entity in its new dimension, or null when it did not go
- **L252-L252** [Javadoc] → `public static final class At implements ITeleporter`
  > Puts an entity at a fixed spot in its new world: a rider where its mount came out.
- **L284-L284** [Javadoc] → `public static void onJoin(EntityJoinWorldEvent event)`
  > Remembers each pearl's thrower, and gives a pearl's copy in another dimension its thrower back.
- **L305-L305** [Javadoc] → `public static EntityLivingBase owner(EntityEnderPearl pearl)`
  > @return the thrower a pearl was thrown by, in whichever world it now is
- **L341-L344** [Javadoc] → `public static void onImpact(ProjectileImpactEvent.Throwable event)`
  > A pearl landing in another dimension than its thrower's: 1.21's {@code ThrownEnderpearl.onHit} sends the thrower
  > there (5 damage for a player, 5% endermite chance), where 1.12.2's pearl only teleports a thrower in its world.

### `Saddles`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/Saddles.java`

- **L53-L53** [Javadoc] → `static final Set<ResourceLocation> SADDLE_CHESTS`
  > The chests whose saddle 1.21.6 turned into 1-5 leather.
- **L169-L169** [Javadoc] → `public static boolean eatCarrot(AbstractHorse horse)`
  > 1.21.6's {@code AbstractHorse.handleEating} for a carrot: an apple's 3 health, 60 ticks of growth, 3 temper.
- **L190-L193** [Javadoc] → `public static boolean shearEquipment(EntityLiving mob, EntityPlayer player, ItemStack shears, EnumHand hand)`
  > 1.21.6's {@code Entity.attemptToShearEquipment}: the first shearable piece in slot order (body armor or carpet
  > before the saddle) drops where a rider would sit.
- **L235-L235** [Javadoc] → `public static void onHurt(LivingHurtEvent event)`
  > Thorns on a horse's saddle (1.21.5): the saddle slot is equipment, so its Thorns answers attackers.

### `SmallChanges`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/SmallChanges.java`

- **L35-L35** [Javadoc] → `public static void init()`
  > From init.
- **L59-L59** [Javadoc] → `public static void onBlindTick(TickEvent.PlayerTickEvent event)`
  > 1.21.4: a blind player cannot sprint (the client decides sprinting, so its own tick stops it).
- **L69-L73** [Javadoc] → `public static void onBatSpawn(LivingSpawnEvent.CheckSpawn event)`
  > 1.21.11's {@code Bat.checkBatSpawnRules} for a natural bat spawn: anywhere below the surface (1.12.2: below sea
  > level), half the time, light at most a random 0-3 (no Halloween boost), on overworld stone, deepslate or tuff,
  > where 1.12.2's block-below and room rules allow.
- **L83-L83** [Javadoc] → `public static boolean batMaySpawn(EntityBat bat)`
  > Public for the self-test.
- **L95-L95** [Javadoc] → `static boolean batsSpawnOn(IBlockState state)`
  > {@code #bats_spawnable_on}: {@code #base_stone_overworld}, stone (granite, diorite, andesite), deepslate, tuff.
- **L105-L105** [Javadoc] → `public static void peacefulSaturation(FoodStats food)`
  > One saturation more, up to 20; public for the self-test.

### `SmallTweaks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/SmallTweaks.java`

- **L54-L54** [Javadoc] → `static final String HEAD_NAME`
  > Forge tile data key for a placed head's custom name.
- **L64-L68** [Javadoc] → `public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event)`
  > 1.21's {@code AxeItem.useOn} passes when the off hand holds a shield and the player is not sneaking, so the use
  > raises the shield. 1.12.2's axe has no use of its own; stripping and scraping are the family's events (Update
  > Aquatic's logs, Caves &amp; Cliffs' and this mod's copper, this mod's pale oak), all after this one.
- **L90-L90** [Javadoc] → `static final Set<String> ENVIRONMENTAL`
  > 1.21's {@code #panic_environmental_causes}, as 1.12.2's (and the family's) damage type names.
- **L93-L93** [Javadoc] → `static final Set<String> CAUSES`
  > The rest of 1.21's {@code #panic_causes}.
- **L99-L99** [Javadoc] → `public static boolean panicCause(DamageSource source, boolean environmentalOnly)`
  > @return whether a damage source makes an animal panic under 1.21's tags
- **L105-L105** [Javadoc] → `public static void onJoin(EntityJoinWorldEvent event)`
  > Swaps 1.12.2's panic goals for {@link Panic}; it behaves as 1.12.2's while the setting is off.
- **L132-L136** [Javadoc] → `public static final class Panic extends EntityAIPanic`
  > 1.21's {@code PanicGoal}: panics while the last damage (kept 2 seconds, 1.12.2's {@code getLastDamageSource} too)
  > is one of the panic causes, environmental ones only for an adult polar bear; never while a mob rides and steers
  > a mount (1.21.11). 1.12.2's panicked for as long as it had a revenge target, from anything with an attacker.
- **L165-L165** [Javadoc] → `public boolean shouldPanic()`
  > 1.21's {@code PanicGoal.shouldPanic}, with 1.21.11's mob-steered mounts.
- **L175-L175** [Javadoc] → `private static BlockPos water(EntityCreature e, int range, int vertical)`
  > 1.12.2's (private) {@code EntityAIPanic.getRandPos}: the nearest water within the range.
- **L231-L231** [Javadoc] → `static boolean glidesThrough(EntityLivingBase living)`
  > 1.21.11's {@code #can_glide_through}: vines, twisting and weeping vines, cave vines.
- **L242-L242** [Javadoc] → `static final Set<String> TOOL_FREE_PATHS`
  > Other mods' blocks of the 1.21.4 list, by registry path.

### `SpawnChunks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/SpawnChunks.java`

- **L23-L23** [Javadoc] → `public static void postInit()`
  > With Trails &amp; Tales: its radius becomes 0 (1.21.9), or stays its own 2 with the setting off.
- **L37-L37** [Javadoc] → `public static boolean isSpawnChunk(World world, int x, int z)`
  > P15: the whole body of {@code World.isSpawnChunk(x, z)}. 1.12.2 keeps 17 by 17 chunks; 1.21.9 none.
- **L48-L48** [Javadoc] → `public static int prepareBlocks()`
  > P15: {@code initialWorldChunkLoad}'s 192, how far the start area reaches; -16 runs its loops no times.
- **L53-L53** [Javadoc] → `public static int prepareStart()`
  > P15: {@code initialWorldChunkLoad}'s -192, where its loops start.
- **L58-L58** [Javadoc] → `public static int prepareCount()`
  > P15: {@code initialWorldChunkLoad}'s 625, the count its progress is out of (never 0: it divides).

### `Tweaks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/Tweaks.java`

- **L17-L17** [Javadoc] → `public static boolean on(boolean setting)`
  > @return the change's own setting, while the stream itself is on
- **L22-L22** [Javadoc] → `public static boolean server(World world)`
  > @return true for a server world
- **L77-L77** [Javadoc] → `public static Entity exploder(net.minecraft.world.Explosion explosion)`
  > @return the entity that exploded (1.12.2 keeps it private)
- **L83-L83** [Javadoc] → `static final Field IN_PORTAL`
  > {@code Entity.inPortal}: set by {@code setPortal}, read by vanilla's portal countdown.

### `TweaksHooks`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/TweaksHooks.java`

- **L10-L18** [Javadoc] → `public static float blockedStrafeSpeed(float full, float strafing)`
  > Patch P4, {@code EntityMoveHelper}'s strafe where the side step is not walkable. 1.12.2 then walks forward at the
  > mob's full movement speed ({@code f1 = f}), four times its strafing speed: a strafing skeleton darts at its
  > target. Today's {@code MoveControl} walks forward at the strafing speed.
  >
  > @param full     1.12.2's speed there: the movement speed attribute
  > @param strafing the strafing speed already worked out: {@code speed * attribute}
  > @return the speed to walk forward at

### `TweaksClient`

`src/main/java/com/canoestudio/retrofuturetrickytrials/tweaks/client/TweaksClient.java`

- **L23-L23** [Javadoc] → `public static final float PISTON_DISTANCE`
  > 1.21's attenuation distance of the piston sounds; 1.12.2's is 16.
- **L26-L26** [Javadoc] → `public static volatile int pistonsQuieted`
  > For the client self-test: piston sources whose distance was set.
- **L36-L39** [Javadoc] → `public static void onPlayerTick(TickEvent.PlayerTickEvent event)`
  > Sprinting is the client's own state; the player's tick decides it, then reports it to the server after this
  > event, so a sprint ended here is never sent.
- **L48-L52** [Javadoc] → `public static void onPlaySound(PlaySoundSourceEvent event)`
  > 1.14's {@code SoundEngine.play} distance, {@code max(volume, 1) * attenuation_distance}, for the piston sounds
  > (Backport Core reads the distance from {@code sounds.json} for sounds that set one; vanilla's piston entries are
  > 1.12.2's, so it is set here, behind the setting).


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

