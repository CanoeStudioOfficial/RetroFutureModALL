# RetroFuture+ Lush Caves 代码注释

- 模块：`retrofuturelushcave`
- modid：`retrofuturelushcave`
- 版本：`1.4.0`
- CoreMod 插件：`com.canoestudio.retrofuturelushcave.height.asm.RetroFutureLushCavePlugin`
- Java 文件：318，有类级注释：295，注释字符：194528
- 加载依赖：`required-after:retrofuturecore@[1.7.0,);before:retrofuturethewildupdate;before:retrofuturetrailsandtales;before:retrofuturetrickytrials`
- 资源：assets 文件 1181，data 文件 0，内置包目录 retrofuturelushcave_packs

## 模块主类

`src/main/java/com/canoestudio/retrofuturelushcave/RetroFutureLushCave.java`

> Caves & Cliffs Backport: Minecraft 1.17's and 1.18's blocks, items, mobs and caves for 1.12.2.
>
> <h2>Layout</h2>
> One package per stream of content (see {@code docs/PLAN.md}): each registers its own blocks, items,
> entities and sounds from its own {@code @Mod.EventBusSubscriber} class, behind its own config
> category's {@code enabled} switch. {@code common} holds what several streams share. This class only
> calls each stream's lifecycle hooks, one line per stream.
>
> <h2>Behavior source</h2>
> Current Java Edition as minecraft.wiki describes it. Where today's game differs from 1.17 or 1.18,
> today's wins.

## 内容流

| 类 | 路径 | 首行注释 |
| --- | --- | --- |
| `AmethystContent` | `src/main/java/com/canoestudio/retrofuturelushcave/amethyst/AmethystContent.java` | Stream Am: block of amethyst, budding amethyst, the three buds and the cluster, tinted glass, the |
| `AxolotlContent` | `src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlContent.java` | Stream Ax: the axolotl (entity id 10 of this stream's 10-14), the bucket of axolotl and their sounds. |
| `BlocksContent` | `src/main/java/com/canoestudio/retrofuturelushcave/blocks/BlocksContent.java` | Stream X: the light block, the <i>Caves &amp; Cliffs</i> advancement ({@link WorldFall}) and 1.17's small |
| `CandleContent` | `src/main/java/com/canoestudio/retrofuturelushcave/candle/CandleContent.java` | Stream Ca: the candle and its sixteen dyed forms, and the seventeen cakes with a candle on them. |
| `Content` | `src/main/java/com/canoestudio/retrofuturelushcave/common/Content.java` | The one way every stream names and registers its blocks and items. |
| `CopperContent` | `src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperContent.java` | Stream Cu: copper ore and deepslate copper ore, raw copper and its block, the copper ingot, the 32 |
| `DeepslateContent` | `src/main/java/com/canoestudio/retrofuturelushcave/deepslate/DeepslateContent.java` | Stream D: deepslate and its four sets, calcite, tuff, smooth basalt, the seven deepslate ores, raw iron |
| `DripstoneContent` | `src/main/java/com/canoestudio/retrofuturelushcave/dripstone/DripstoneContent.java` | Stream Dr: the dripstone block, pointed dripstone ({@link BlockPointedDripstone}, Backport Core's speleothem), the lava cauldron, and dripstone caves ({@link DripstoneCaveGenerator} |
| `GlowSquidContent` | `src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/GlowSquidContent.java` | Stream Gs: the glow squid, the glow ink sac, the glow item frame and glowing sign text |
| `GoatContent` | `src/main/java/com/canoestudio/retrofuturelushcave/goat/GoatContent.java` | Stream Gt: goats and screaming goats. |
| `HeightContent` | `src/main/java/com/canoestudio/retrofuturelushcave/height/HeightContent.java` | Stream H's start-up: decides once, in pre-init, whether extended height is on for this session, and registers the |
| `LushContent` | `src/main/java/com/canoestudio/retrofuturelushcave/lush/LushContent.java` | Stream L: moss and moss carpet, azaleas, their leaves and tree, potted azaleas, rooted dirt, hanging roots, |
| `MusicContent` | `src/main/java/com/canoestudio/retrofuturelushcave/music/MusicContent.java` | Stream Mu: the Otherside disc, 1.18's biome music and the tracks 1.18 added to the game and menu music. No |
| `PowderSnowContent` | `src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/PowderSnowContent.java` | Stream Ps: powder snow, its bucket and cauldron. Freezing is {@link Freezing}, everything event-driven |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofuturelushcave` | 4 |
| `com.canoestudio.retrofuturelushcave.amethyst` | 6 |
| `com.canoestudio.retrofuturelushcave.amethyst.client` | 3 |
| `com.canoestudio.retrofuturelushcave.axolotl` | 11 |
| `com.canoestudio.retrofuturelushcave.axolotl.client` | 2 |
| `com.canoestudio.retrofuturelushcave.babies.client` | 2 |
| `com.canoestudio.retrofuturelushcave.babies.client.model` | 3 |
| `com.canoestudio.retrofuturelushcave.babies.client.render` | 2 |
| `com.canoestudio.retrofuturelushcave.blocks` | 5 |
| `com.canoestudio.retrofuturelushcave.blocks.client` | 1 |
| `com.canoestudio.retrofuturelushcave.candle` | 8 |
| `com.canoestudio.retrofuturelushcave.candle.client` | 1 |
| `com.canoestudio.retrofuturelushcave.caves` | 2 |
| `com.canoestudio.retrofuturelushcave.caves.client` | 1 |
| `com.canoestudio.retrofuturelushcave.changes` | 5 |
| `com.canoestudio.retrofuturelushcave.changes.client` | 1 |
| `com.canoestudio.retrofuturelushcave.client` | 2 |
| `com.canoestudio.retrofuturelushcave.common` | 13 |
| `com.canoestudio.retrofuturelushcave.copper` | 11 |
| `com.canoestudio.retrofuturelushcave.copper.client` | 2 |
| `com.canoestudio.retrofuturelushcave.cubic` | 4 |
| `com.canoestudio.retrofuturelushcave.deepslate` | 13 |
| `com.canoestudio.retrofuturelushcave.deepslate.client` | 5 |
| `com.canoestudio.retrofuturelushcave.dripstone` | 6 |
| `com.canoestudio.retrofuturelushcave.dripstone.client` | 1 |
| `com.canoestudio.retrofuturelushcave.glowsquid` | 7 |
| `com.canoestudio.retrofuturelushcave.glowsquid.client` | 6 |
| `com.canoestudio.retrofuturelushcave.goat` | 2 |
| `com.canoestudio.retrofuturelushcave.goat.client` | 1 |
| `com.canoestudio.retrofuturelushcave.height` | 16 |
| `com.canoestudio.retrofuturelushcave.height.asm` | 24 |
| `com.canoestudio.retrofuturelushcave.height.client` | 2 |
| `com.canoestudio.retrofuturelushcave.height.compat` | 5 |
| `com.canoestudio.retrofuturelushcave.height.mixin` | 1 |
| `com.canoestudio.retrofuturelushcave.lookfeel` | 1 |
| `com.canoestudio.retrofuturelushcave.lush` | 20 |
| `com.canoestudio.retrofuturelushcave.lush.client` | 1 |
| `com.canoestudio.retrofuturelushcave.music` | 4 |
| `com.canoestudio.retrofuturelushcave.music.client` | 2 |
| `com.canoestudio.retrofuturelushcave.network` | 1 |
| `com.canoestudio.retrofuturelushcave.ores` | 3 |
| `com.canoestudio.retrofuturelushcave.powdersnow` | 9 |
| `com.canoestudio.retrofuturelushcave.powdersnow.client` | 1 |
| `com.canoestudio.retrofuturelushcave.spawning` | 4 |
| `com.canoestudio.retrofuturelushcave.terrain` | 22 |
| `com.canoestudio.retrofuturelushcave.terrain.core` | 61 |
| `com.canoestudio.retrofuturelushcave.upgrade` | 6 |
| `com.canoestudio.retrofuturelushcave.upgrade.client` | 2 |
| `com.canoestudio.retrofuturelushcave.upgrade.ffd` | 3 |

## com.canoestudio.retrofuturelushcave

### `ConfigMigration`

`src/main/java/com/canoestudio/retrofuturelushcave/ConfigMigration.java`

> Changed defaults carried into installed {@code config/retrofuturelushcave.cfg} files, from the mod constructor:
> before Forge's first {@code ConfigManager.sync} reads the file into {@link ModConfig}. Forge writes a default only
> for a key the file does not have, so without this a changed default never reaches an installed game.
>
> <p>Each step runs once per game folder, and only where the value is still the old default: a value someone set
> is theirs. Which steps ran is kept in {@code config/retrofuturelushcave-migrations.txt}, so a name taken out
> again later stays out.
>
> <ul>
>   <li>1.3.0: {@code height.otherWorldTypes} gains {@code BIOMESOP} (Biomes O' Plenty's world type) where it is still
>       {@code RTG, OTG}.</li>
> </ul>

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturelushcave/ModConfig.java`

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
>       in {@code en_us.lang}.</li>
> </ul>

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturelushcave/PatchCheck.java`

> The release-jar check behind {@code tools/release/boot-server.sh}: with {@code -Dretrofuturelushcave.loadPatched=true}
> it loads and initializes every class this mod's coremods patch, once the server has started, so the JVM verifies
> each one, and logs {@code PATCHCHECK ok <n>} or one {@code PATCHCHECK FAIL} line per class.
>
> <p>Why: Mojang's classes that Forge does not patch keep ProGuard's stack-map frames, which mark a local TOP once
> vanilla stops reading it. A patch that loads such a local is a VerifyError only in the real game, and only once the
> class is linked: the dev runs recompile Minecraft with javac and never show it, and extended height's own start-up
> check loads its targets without linking them. Without the property this does nothing. The check itself is
> Backport Core's.

## com.canoestudio.retrofuturelushcave.amethyst

### `AmethystContent`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/AmethystContent.java`

> Stream Am: block of amethyst, budding amethyst, the three buds and the cluster, tinted glass, the
> amethyst shard and the spyglass; geodes are {@link GeodeGenerator}, chimes {@link AmethystEvents}.

### `BlockAmethyst`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/BlockAmethyst.java`

> Block of amethyst, and {@link Budding} amethyst. Both chime when walked on (at most once a second per
> walker, louder the faster it goes) and when a projectile hits them ({@link AmethystEvents}).

### `BlockAmethystCluster`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/BlockAmethystCluster.java`

> The small, medium and large amethyst buds and the amethyst cluster: six facings, each needing a solid
> face behind it, giving light 1, 2, 4 and 5. Buds drop nothing (Silk Touch gives them); the cluster drops
> 4 shards when mined with a pickaxe (Fortune's ore formula) and 2 otherwise. Pistons break them.

### `GeodeGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/GeodeGenerator.java`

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

### `ItemSpyglass`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/ItemSpyglass.java`

> The spyglass: hold use to look through it (the zoom and the scope are drawn by the client,
> {@code amethyst.client.SpyglassClient}). While looking, the server checks every few ticks what the player
> looks at within 100 blocks, for <i>Is It a Bird?</i>, <i>Is It a Balloon?</i> and <i>Is It a Plane?</i>.

无类级注释：`AmethystEvents`

## com.canoestudio.retrofuturelushcave.amethyst.client

### `SeamlessSpyglassModel`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/client/SeamlessSpyglassModel.java`

> The spyglass's in-hand model without seams.
>
> <p>1.12.2 bakes each box face to end exactly where its neighbor starts, and samples its UVs right up to the edge of
> the texture's 2-pixel column, so held close to the camera a thin gap shows along the edges where the transparent
> texels next to the column are hit. Every face here is pushed out by {@link #EPS} in its own plane, so neighbors
> overlap, and its UVs are pulled in by {@link #UV_SHRINK} of a texel toward the face's center, as 1.14+ does.</p>

### `SpyglassClient`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/client/SpyglassClient.java`

> Looking through the spyglass, client side: the field of view drops to a tenth (as Java's), the held
> item is hidden, and the scope texture is drawn over the screen with black around it; the crosshair and
> the rest of the HUD stay hidden while scoping in first person. As Java's, it is held as the 3D
> {@code spyglass_in_hand} model and shown as the flat icon in the GUI, on the ground and in frames. Not in vanilla:
> holding the Zoom with Spyglass key does the same with a spyglass anywhere in the inventory.

### `SpyglassPose`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/client/SpyglassPose.java`

> The spyglass's third-person pose, 1.17's {@code ArmPose.SPYGLASS}: the arm holding it comes up to the face and
> follows the head, and the spyglass is drawn at the eye with its {@code head} transform, as 1.17's
> {@code PlayerItemInHandLayer.renderArmWithSpyglass} does (the one in the hand is hidden meanwhile).
>
> <p>{@code ModelBiped.setRotationAngles} calls {@link #pre} at its head and {@link #post} before it returns
> ({@code ChangesTransformer}). Armor models are {@code ModelBiped}s posed from the same entity, so they follow; the
> player's sleeves copy the arm after this returns.</p>

## com.canoestudio.retrofuturelushcave.axolotl

### `AxolotlContent`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlContent.java`

> Stream Ax: the axolotl (entity id 10 of this stream's 10-14), the bucket of axolotl and their sounds.
> Behavior is {@link EntityAxolotl} and {@link AxolotlGoals}; natural spawning {@link AxolotlSpawning}; what
> other mobs do about axolotls {@link AxolotlEvents}. Off ({@code axolotls.enabled}), nothing is registered and
> every handler does nothing.

### `AxolotlEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlEvents.java`

> What the rest of the world does about axolotls: natural spawning each world tick, the mobs they fight
> fighting back, nobody attacking one that plays dead, and splashes of water keeping them wet.

### `AxolotlGoals`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlGoals.java`

> The axolotl's goals: 1.17's brain activities (play dead, fight, idle) as 1.12.2 goals, in the brain's order
> of precedence. Speeds are 1.17's: 0.5 idling in water, 0.6 chasing or following in water, 0.15 on land.

### `AxolotlHabitat`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlHabitat.java`

> Where axolotls may spawn naturally: the one question {@link AxolotlSpawning} asks about a place, beyond the
> axolotl's own rule (water, with clay right below).
>
> <p>In 1.18 the answer is "inside a lush cave": {@link LushCaves}, the default. {@link DarkUndergroundWater}
> was the stand-in before the cave regions existed.

### `AxolotlNavigator`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlNavigator.java`

> The axolotl's navigator, 1.17's {@code AxolotlPathNavigation}: a swimmer's path following, on land as in
> water, over {@link AxolotlNodeProcessor}'s walk-and-swim paths. It heads for anything with a block under it.

### `AxolotlNodeProcessor`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlNodeProcessor.java`

> 1.17's {@code AmphibiousNodeEvaluator} for 1.12.2: paths that walk on land and swim through water in all
> three dimensions, preferring water (cost 0) to land (cost 6), and water beside a solid block least of all
> among water (cost 4). 1.12.2 has walking paths that float on the surface and swimming paths that never
> leave the water, nothing between.
>
> <p>1.12.2 has no {@code WATER_BORDER} node type, so the border cost is added here, where later versions look
> it up as the type's priority. Doors and leaves are never passed through.

### `AxolotlSpawning`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlSpawning.java`

> Natural axolotl spawning: 1.17's own mob category ("axolotls", at most 5 around a player) as a small spawner
> of our own.
>
> <h2>Why not the biome spawn lists</h2>
> 1.12.2 spawns by biome, and a biome is a whole column: there is no "this cave, but not the hill above it".
> Lush caves here are regions inside the ground, so the spawner asks {@link #habitat} about each place instead.
> It otherwise works as the vanilla spawner does: every tick, one random block in every chunk within 7 chunks
> of a player; if that block is water, a group is tried around it.
>
> <h2>The group (1.17's numbers)</h2>
> Up to three walks of 4-6 steps from the first block, each step up to 5 blocks sideways; each step spawns an
> axolotl if the place allows it (water, clay right below, the habitat, 24 blocks from players and the world
> spawn, nothing in the way), up to four. A group shares two colors, and its third and fourth are babies.

### `AxolotlTargets`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlTargets.java`

> What axolotls attack: 1.17's two entity tags as two config lists of registry names.
>
> <p>Names only, so fish, drowned and glow squid from other mods (or other streams of this one) are found when
> they are installed and simply never match when they are not.

### `EntityAxolotl`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/EntityAxolotl.java`

> 1.17's axolotl: an amphibious animal that swims freely, crawls slowly on land and dries out there, hunts
> fish and squid, fights guardians and drowned beside the player and heals whoever lands the kill, plays dead
> when hurt, and is carried in a bucket.
>
> <h2>From a brain to goals</h2>
> 1.17's axolotl is driven by a brain (activities, memories, sensors); 1.12.2 has goals. The same behavior
> is kept as goals ({@link AxolotlGoals}) plus three counters on the entity, counted in
> {@link #updateAITasks()} so they never depend on which goal happens to be asked:
> <ul>
>   <li>{@code playDeadTicks} - the {@code PLAY_DEAD_TICKS} memory;</li>
>   <li>{@code huntingCooldown} - {@code HAS_HUNTING_COOLDOWN}, two minutes after every fight;</li>
>   <li>the target scan once a second - the attackables sensor.</li>
> </ul>

### `ItemAxolotlBucket`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/ItemAxolotlBucket.java`

> The bucket of axolotl. Emptying it places water as a water bucket does and lets the axolotl out with what
> the bucket kept: its color, age, health and name. That axolotl never despawns. Dispensers empty it too.

无类级注释：`AxolotlVariant`

## com.canoestudio.retrofuturelushcave.axolotl.client

### `AxolotlClient`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/client/AxolotlClient.java`

> The axolotl's renderer, 1.17's: one texture per color, shadow 0.5. Reached only from {@code ClientSetup},
> during pre-init, so a dedicated server never loads it.

### `ModelAxolotl`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/client/ModelAxolotl.java`

> 1.17's {@code AxolotlModel}: the same boxes, pivots and five poses (lying still, crawling, hovering in
> water, swimming, playing dead).
>
> <p>Every pose eases each part a twentieth of the way toward its goal per frame, starting from where the
> part was last drawn for this axolotl, so the model keeps its last rotations on the entity
> ({@link EntityAxolotl#modelRotations}) as 1.17 does.

## com.canoestudio.retrofuturelushcave.babies.client

### `BabyModels`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/BabyModels.java`

> When this mod's babies take 26.1's baby models (Game Drops Backport's request 1, stream 1): with Game Drops
> Backport installed, as its {@code babies.enabled} and {@code babies.babyModels} settings say (read by name every
> frame, so its settings screen applies at once); without it, when Backport Core's look is 26.1 or later. Otherwise
> babies are 1.16's shrunken adults.

### `CaveBabies`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/CaveBabies.java`

> 26.1's babies for this mod's goat and axolotl (Game Drops Backport's request 1): each 1.17 renderer is wrapped by
> a {@link BabyWrapper} that sends babies to a 26.3 baby renderer while {@link BabyModels#active}. Shadows are 26.3's
> adult radii, which 1.12 halves for children as 26.3 does. The glow squid has no babies here (1.17 had none), so it
> keeps its renderer.

## com.canoestudio.retrofuturelushcave.babies.client.model

### `BabyAxolotlModel`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/model/BabyAxolotlModel.java`

> 26.3's {@code BabyAxolotlModel}: seven keyframe animations, one running at a time as 26.3's
> {@code Axolotl.tickBabyAnimations} picks it. 1.17's axolotl entity has no animation states, so this model keeps
> them per axolotl on the client, advanced once a tick when the baby is drawn.

### `BabyGoatModel`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/model/BabyGoatModel.java`

> 26.3's {@code BabyGoatModel}: {@code QuadrupedModel.setupAnim} and {@code GoatModel}'s horns (the baby has small
> ones, shown as the goat has them) and ram; out of a ram the head is held at 22.5 degrees.

无类级注释：`BabyAxolotlAnimation`

## com.canoestudio.retrofuturelushcave.babies.client.render

### `BabyRender`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/render/BabyRender.java`

> A baby's renderer: 1.12's {@link RenderLiving} pipeline (rotations, hurt tint, layers, name tag, leash, events)
> around a 26.3 baby model, with no extra scale, as 26.3's renderers draw babies.

### `BabyWrapper`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/render/BabyWrapper.java`

> Stands in for vanilla's renderer of one mob: babies go to the 26.3 baby renderer while
> {@link BabyModels#active} (read every frame), everything else to vanilla's renderer untouched.

## com.canoestudio.retrofuturelushcave.blocks

### `BlockLight`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/BlockLight.java`

> The light block: an invisible, intangible block that gives off light at a level from 0 to 15.
>
> <h2>Behavior (current Java)</h2>
> <ul>
>   <li>Nothing collides with it and nothing can target it, except a player whose main hand holds a light:
>       that player sees its outline and, in creative mode, a marker showing its level.</li>
>   <li>Using it raises the level by one, 15 wrapping to 0, for a creative-mode operator only.</li>
>   <li>It cannot be mined, pushed or blown up. Another block placed into it replaces it, a falling block
>       passes through it, and one that lands in it replaces it.</li>
>   <li>Flowing water and lava do not pass through it.</li>
> </ul>
>
> <h2>How, in 1.12.2</h2>
> The material is the structure void's: not solid, no shadow, and one of the few a flowing liquid treats as
> blocked. It is not replaceable and breaks when pushed, so both of those are overridden here.
>
> <p>A block's ray trace is not told who is asking, so the question "does this player hold a light" goes to
> {@link #client}, which only a client sets. A server never targets a light block by itself: it acts on the
> position a click packet names.

### `BlocksContent`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/BlocksContent.java`

> Stream X: the light block, the <i>Caves &amp; Cliffs</i> advancement ({@link WorldFall}) and 1.17's small
> changes to things 1.12.2 already has ({@link VanillaChanges}).

### `ItemLight`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/ItemLight.java`

> The light item. Its level is kept where Java Edition keeps it, in {@code BlockStateTag.level}
> ({@code /give @p retrofuturelushcave:light 1 0 {BlockStateTag:{level:"7"}}}); without it the level is 15.
> It is in no creative tab, as 1.12.2's barrier: commands and pick block give it.

### `VanillaChanges`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/VanillaChanges.java`

> 1.17's changes to things 1.12.2 already has, each behind its own switch in the {@code blocks} category:
>
> <ul>
>   <li>a shovel makes a path from dirt, coarse dirt, podzol, mycelium and rooted dirt, not only grass;</li>
>   <li>a shulker hit by another shulker's bullet may leave a new shulker behind;</li>
>   <li>zombies, husks, zombie villagers, polar bears and guardians that die burning drop their food cooked;</li>
>   <li>pufferfish gives Poison II instead of Poison IV;</li>
>   <li>llamas leave players alone in Peaceful;</li>
>   <li>infested blocks mine faster with a pickaxe, and infested cobblestone takes half as long as
>       cobblestone (the others already do);</li>
>   <li>endermen can pick up rooted dirt.</li>
> </ul>
>
> All of it is events and public vanilla calls; nothing here replaces a vanilla block or patches a class.

### `WorldFall`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/WorldFall.java`

> The <i>Caves &amp; Cliffs</i> advancement: free fall from the top of the world to its bottom and survive.
>
> <h2>The rule (current Java)</h2>
> A player's fall starts on the first tick their fall distance is above zero and ends when it is back at
> zero, however that happens: landing, water, a ladder. If they are alive then, the fall counts when it
> started no more than one block under the build limit, ended no more than five blocks above the world's
> floor, and covered all of the height between but five blocks. In 1.18 those are y 319, y -59 and 379.
>
> <p>The limits are read from the world each time ({@link WorldHeights}), so the same code asks for y 255
> down to y 5 in a world of 1.12.2's height and for 1.18's numbers in a world with extended height.

## com.canoestudio.retrofuturelushcave.blocks.client

### `LightClient`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/client/LightClient.java`

> The client's side of the light block: who may point at one, and the marker that shows its level.
>
> <p>The marker is 1.12.2's barrier marker with the light's own picture: shown to a creative-mode player
> whose main hand holds a light, from the block's random display tick, thinned by the particles option
> the way every vanilla particle is.

## com.canoestudio.retrofuturelushcave.candle

### `BlockAbstractCandle`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/BlockAbstractCandle.java`

> What candles and candle cakes share: the {@code lit} state, lighting and putting out, and the flame and
> smoke over every wick.

### `BlockCandle`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/BlockCandle.java`

> A candle, plain or dyed: one to four in a block, each lit one giving light 3. Lit with flint and steel, a
> fire charge or a burning arrow ({@link CandleEvents}), put out with an empty hand. Needs something under
> it that holds up its middle; drops as many candles as it holds; pistons break it.
>
> <p>Waterloggable (1.18.2), through Backport Core's {@link Waterloggable}: placed into a water source it keeps
> the water and is unlit (candles are always placed unlit); water coming in puts a lit one out; a waterlogged one
> cannot be lit ({@link BlockAbstractCandle#canLight(IBlockAccess, BlockPos, IBlockState)}). Candle cakes hold none.

### `BlockCandleCake`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/BlockCandleCake.java`

> A whole cake with one candle on it, made by using a candle on an uneaten cake. The candle lights and goes
> out as a candle does (light 3); eating a slice leaves a cake with one slice gone and drops the candle.
> Breaking it gives the candle only, as a cake gives nothing.

### `CandleContent`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/CandleContent.java`

> Stream Ca: the candle and its sixteen dyed forms, and the seventeen cakes with a candle on them.
>
> <h2>Names</h2>
> 1.18's: {@code candle}, {@code white_candle} ... {@code black_candle}, {@code candle_cake},
> {@code white_candle_cake} ... {@code black_candle_cake}. Index 0 of each array is the plain one, index
> {@code 1 + dye metadata} the dyed ones. Candle cakes have no item.

### `CandleDispense`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/CandleDispense.java`

> 1.17: a dispenser with flint and steel lights the unlit candle or candle cake in front of it (not a waterlogged
> candle), using one durability, as 1.18.2's flint-and-steel dispense behavior. Anything else goes to the behavior
> that was registered before (vanilla's fire and TNT, or another mod's), so this only adds to it.

### `CandleEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/CandleEvents.java`

> What other things do to candles (current Java):
> <ul>
>   <li>flint and steel and fire charges light a candle or candle cake instead of starting a fire next to it
>       (one durability, or the charge);</li>
>   <li>a candle used on an uneaten cake puts it on the cake;</li>
>   <li>a burning projectile lights the candle it hits;</li>
>   <li>a splash water bottle puts out the candles where it lands.</li>
> </ul>
> The clicks are cancelled on both sides, so vanilla's own handling (fire, eating the cake) never runs.

### `CenterSupport`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/CenterSupport.java`

> Whether a block holds up the middle of one of its faces, as current Java's {@code canSupportCenter} asks
> for candles and lanterns: the block's shape has to reach that face over the middle two pixels.
>
> <p>1.12.2's face shapes answer that for vanilla blocks, but furniture mods (MrCrayfish's tables among
> them) answer UNDEFINED for every face of a table with a full top. So a block whose face shape says no is
> asked for its collision boxes: one has to reach the face and cover its middle. Forge's {@code isSideSolid}
> is not asked, since it says yes for a hopper's open top.

### `ItemCandle`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/ItemCandle.java`

> A candle in the hand. Used on a block of the same candles that holds fewer than four (or on something next
> to one), it adds a candle there instead of placing a new block; sneaking places as any block does.

## com.canoestudio.retrofuturelushcave.candle.client

### `CandleParticles`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/client/CandleParticles.java`

> A lit wick, client side (1.17's numbers): always a small flame, smoke 30% of the time and the candle's
> crackle 17% of the time. Reached only from the candle's client-only display tick.

## com.canoestudio.retrofuturelushcave.caves

### `CaveOverride`

`src/main/java/com/canoestudio/retrofuturelushcave/caves/CaveOverride.java`

> The 1.12.2 overrides (docs/CAVE_OVERRIDE.md). Caves: 1.18's caves in place of 1.12's in worlds with 1.12 terrain,
> carved into the 1.12 chunk by {@link LegacyCaves} where vanilla's MapGenCaves would run (see
> {@link CaveWeights.OldCaves}). Surface: a new Default world is made as a Caves &amp; Cliffs world.
>
> <p>Both are decided when the overworld is made and saved in {@code data/retrofuturelushcave_overrides.dat}, so
> a world keeps what it was made with: an existing world keeps 1.12 caves unless {@code overrideExistingWorlds} is
> on, and the master switch off turns the caves override off everywhere.

### `CaveWeights`

`src/main/java/com/canoestudio/retrofuturelushcave/caves/CaveWeights.java`

> The {@code caves} category's carver and noise cave settings (docs/CAVE_WEIGHTS.md). For the 1.18 terrain it is the
> {@link CaveSettings.Source}: a snapshot, rebuilt only when a setting changed. In 1.12 world types it wraps vanilla's
> {@link MapGenCaves} and {@link MapGenRavine}; with the defaults both call vanilla's code unchanged.

## com.canoestudio.retrofuturelushcave.caves.client

### `OverrideNotice`

`src/main/java/com/canoestudio/retrofuturelushcave/caves/client/OverrideNotice.java`

> A short notice on the Create New World screen (both pages) when the 1.12.2 overrides (docs/CAVE_OVERRIDE.md) will
> change a world of the selected type: 1.18 caves in place of 1.12's, or a Default world made with 1.18 terrain. Not
> for the Caves &amp; Cliffs type itself, and not when every override is off. It sits in the free band between the
> last button above and the Create / Cancel row, whatever buttons the screen (or another mod) has there; where that
> band is too small, one line goes above the title.

## com.canoestudio.retrofuturelushcave.changes

### `ChangesHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/ChangesHooks.java`

> What the "Other Changes" patches ({@code height.asm.ChangesTransformer}) call. Each gives back 1.12.2's value with
> its setting off.

### `ExperienceOrbs`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/ExperienceOrbs.java`

> 1.17's experience orbs ({@code ExperienceOrb} of 1.18.2):
> <ul>
>   <li><b>Count.</b> An orb stands for a number of orbs of its value. A player picks it up one at a time, every 2
>       ticks as before, and it is gone when the last is taken.</li>
>   <li><b>Merging when made.</b> A new orb ({@code ExperienceOrb.award}) whose value an orb within half a block
>       already has joins that one instead (one random group of the 40 below is tried), and that orb's age starts
>       again.</li>
>   <li><b>Merging while lying around.</b> Once a second (when {@code tickCount % 20 == 1}), an orb takes in the orbs
>       of its value touching it (its box grown by half a block) whose entity id is in its group (the same id modulo
>       40); the merged orb keeps the younger age.</li>
>   <li><b>Dead players.</b> An orb stops following a player who has died; it follows the nearest living one within
>       8 blocks instead, if any.</li>
> </ul>
>
> <h2>How, in 1.12.2</h2>
> The count is kept in the orb's Forge data ({@value #COUNT}), so it is saved. A pickup of an orb that stands for more
> than one leaves an orb behind in its place with one fewer (made before 1.12.2's pickup changes the orb's value for
> Mending); the orb taken is the one 1.12.2 picks up, so its sound, its flight to the player and every mod's pickup
> handling stay. 1.12.2's orb looks for the nearest player within 8 blocks, dead or alive, while it moves; with a dead
> player that close, the orb is given the nearest living player before it moves and its search is put off for that
> tick, then let go again.

### `Mineshafts`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/Mineshafts.java`

> 1.17's mineshafts ({@code MineShaftPieces} of 1.18.2), in both world types:
> <ul>
>   <li><b>Holding up bridges.</b> Where a corridor's floor is planks under its first and last support (a bridge over a
>       cave), a log pillar goes down to the first solid ground within 20 blocks (not through lava); with none, a
>       fence on the bridge and a chain up to the first ceiling within 50 blocks hold it from above.</li>
>   <li><b>Cobwebs</b> by the supports only where two of their six sides touch a full face.</li>
>   <li><b>Floors</b> fill whatever does not have a full top (not only air).</li>
>   <li><b>Nothing cut.</b> A piece built later does not carve through another piece's planks, logs, fences or chains
>       ({@code MineShaftPiece.canBeReplaced}).</li>
> </ul>
> The layout is 1.12.2's own, made by 1.12.2's code with the same random numbers: when a mineshaft start is made, its
> pieces are read back from their saved form as the subclasses here ({@link #modernize}), which then build them.
> The subclasses also take 1.12.2's piece names, so mineshafts read from the save build the same way. With the
> setting off, the subclasses build exactly as 1.12.2. The chain is Nether Update Backport's when installed (Backport
> Core's palette resolves it), else the shaft's own fence.
>
> <p>The rest of 1.12.2's rules stay: what counts as inside (sky light below 8, where 1.18.2 asks the heightmap),
> standing torches, rails.

### `SmallChanges`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/SmallChanges.java`

> The event-driven changes of the "Other Changes" page:
> <ul>
>   <li><b>Sleeping and the weather</b> (1.18, 21w44a, MC-63340): {@code ServerLevel.tick} resets the weather cycle
>       after a night slept through only {@code if (... RULE_WEATHER_CYCLE && this.isRaining())}. 1.12.2's {@code
>       WorldServer.wakeAllPlayers} always does; on a clear night the weather timers it reset are put back at the end
>       of the same tick.</li>
>   <li><b>Horses and llamas tempted</b> (1.18): {@code AbstractHorse.addBehaviourGoals}' {@code TemptGoal(1.25,
>       golden carrot, golden apple, enchanted golden apple)} for horses, donkeys and mules (priority 3), and {@code
>       Llama}'s {@code TemptGoal(1.25, hay block)} (priority 4); skeleton and zombie horses have none.</li>
>   <li><b>Enchanting table light</b> (1.18, 21w37a): light level 7.</li>
> </ul>

### `StrongholdBurial`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/StrongholdBurial.java`

> 1.17's buried strongholds in the Default world type (21w07a, MC-216191): "Strongholds are no longer exposed in
> oceans. Instead, they get covered by the seabed." 1.17 did it with the noise (a stronghold piece's {@code
> NoiseEffect.BURY} raises the density around its box, so the ground closes over it); Caves & Cliffs worlds do the
> same ({@code terrain.core.Beardifier}).
>
> <p>1.12.2's Default generator has no density to raise, so here the water of the terrain around each stronghold piece
> (its box and one block beyond, the faces 1.12.2's {@code isLiquidInStructureBoundingBox} reads) is made stone when
> the chunk's terrain is made, after the caves, before anything is built. 1.12.2 then builds the pieces it skipped for
> touching water, so the stronghold is whole, sealed in a mound of stone on the sea floor. Air (caves) is left alone,
> as 1.17 carves its caves after the noise. Only new chunks; with the setting off the generator is 1.12.2's.

## com.canoestudio.retrofuturelushcave.changes.client

无类级注释：`ChangesClientHooks`

## com.canoestudio.retrofuturelushcave.client

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturelushcave/client/ClientSetup.java`

> Client-only setup. A dedicated server never loads this class: the mod class reaches it through a
> no-argument call, which names no client type.
>
> <ul>
>   <li>A model for every item model request in {@link Content#itemModels()} - by exact name, never by
>       walking the model registry's keys, which some performance mods bake lazily.</li>
>   <li>One model name per multipart block ({@link Content#multipart}).</li>
> </ul>

### `CustomizeWorldScreen`

`src/main/java/com/canoestudio/retrofuturelushcave/client/CustomizeWorldScreen.java`

> Create World's Customize screen for the Caves &amp; Cliffs world type, in the family's settings look (Backport Core's
> settings screen): the vanilla preset (Normal, Large Biomes, Amplified), the modded biomes' share, region size and
> mods when a mod with overworld biomes is installed, and a way to Core's Biome Weights page. What it sets goes into the
> world's generator options ({@link WorldOptions}), so each world keeps its own. There is deliberately no temperature,
> rainfall or land size slider: any of those would change what a seed makes, and seeds match vanilla's.

## com.canoestudio.retrofuturelushcave.common

### `Advancements`

`src/main/java/com/canoestudio/retrofuturelushcave/common/Advancements.java`

> Grants our advancements from code. Each one's file in {@code assets/<modid>/advancements/} has a single
> criterion {@code code} with the {@code minecraft:impossible} trigger, so only these calls complete it -
> 1.12 has none of the triggers (item used on block, lightning strike) that 1.17 uses.

### `BlockCCOre`

`src/main/java/com/canoestudio/retrofuturelushcave/common/BlockCCOre.java`

> An ore block dropping an item, with 1.12's (and current Java's) two Fortune rules:
> {@link Bonus#MULTIPLY} (coal, lapis, diamond, emerald, the raw ores: the count is multiplied by a random
> 1 to fortune + 1, weighted toward 1) and {@link Bonus#ADD} (redstone: 0 to fortune extra).
> Experience is dropped only when the drop is not the block itself.

### `BlockCCSlab`

`src/main/java/com/canoestudio/retrofuturelushcave/common/BlockCCSlab.java`

> A slab of one of our blocks, as 1.12 builds slabs: a half block ({@link Half}, top or bottom) and a
> separate double block ({@link Double}) that a second slab turns it into; vanilla's {@code ItemSlab}
> does the placing. Both copy hardness, resistance and sound from the full block.
>
> <p>1.12's slab code wants a "variant" property for blocks that hold several slab kinds; ours hold
> one, so the property has one value and never shows ({@code variant=default} in blockstate files).
>
> <p>Registry names: {@code <name>_slab} and {@code <name>_double_slab}, as the family's released mods name them.

### `BlockCCStairs`

`src/main/java/com/canoestudio/retrofuturelushcave/common/BlockCCStairs.java`

> Stairs of one of our blocks. Vanilla's {@link BlockStairs} does everything (shapes, corners, half,
> hardness, resistance and sound copied from the model block); only its constructor is protected.

### `BlockIds`

`src/main/java/com/canoestudio/retrofuturelushcave/common/BlockIds.java`

> Free ids in a registry, for blocks made per installed mod (deepslate forms of modded ores, raw ore blocks). 1.12.2
> has 4096 block ids; a big pack can use nearly all of them, and one block past the limit crashes the game at startup
> ("Invalid id 4096 - maximum id range exceeded"). JustEnoughIDs and RoughlyEnoughIDs raise the limit, which this
> reads from the registry itself.

### `CaveRegions`

`src/main/java/com/canoestudio/retrofuturelushcave/common/CaveRegions.java`

> Where the cave regions are: 1.18's lush caves and dripstone caves, which 1.12.2 cannot make biomes because its
> biomes are whole columns. Streams Dr and L decorate inside them, Ax spawns axolotls in lush ones and Mu plays
> their music.
>
> <h2>The noise</h2>
> One 3D value noise, stateless and cheap (two octaves, 16 hashes a sample): lattice cells 256 blocks wide and 48
> tall, with a quarter-weight octave of 96 by 24 for ragged edges. Its value is in -1..1 and centered on 0.
> <b>Dripstone</b> regions are where it is above {@link #THRESHOLD}, <b>lush</b> regions where it is below
> {@code -THRESHOLD}: the two tails of one noise, so the two kinds never overlap and never touch. Each tail is
> 9% of the underground (measured), in blobs two hundred to several hundred blocks across and a few tens tall.
>
> <h2>Weights</h2>
> {@code biomes.weights} scales each tail's share: weight w moves that tail's threshold to where the noise is past it
> w times as often as past {@link #THRESHOLD} ({@link #threshold}). The noise is not uniform, so the threshold comes
> from its distribution, measured once on a fixed grid under fixed keys (no world involved, the same in every game).
> Weight 1 is exactly {@link #THRESHOLD}, so default worlds are unchanged to the block; 0 is no region. No threshold
> goes under {@link #MIN_THRESHOLD}, so the tails still never touch. Clients get the server's thresholds in
> {@link PacketCaveRegions}.
>
> <h2>The key</h2>
> The noise is keyed by the first eight bytes of the SHA-256 of the world seed, not by the seed: clients need the
> regions (music) and get the key in {@link PacketCaveRegions}, and the seed itself never leaves the server, as in
> vanilla since 1.15. Methods taking a {@code seed} take the world seed and hash it (one cached entry).
>
> <h2>Underground</h2>
> A position is underground when it is at least {@link #COVER} blocks under the column's height map, which also
> rules out anything open to the sky (a ravine's floor is its column's height).

### `Compat`

`src/main/java/com/canoestudio/retrofuturelushcave/common/Compat.java`

> Soft integrations with other mods of the family, none of them required.
>
> <p>Every call goes through reflection or registry names, so this mod never links against another
> mod's classes and loads the same with or without it.
>
> <h2>Composting</h2>
> The composter is a 1.14 block. When a mod that has one is installed, the items 1.14 lets you compost
> from this update (azaleas, moss, dripleaf, glow berries and the rest) are added to it. Streams ask with
> {@code Content.COMPOST.add} while registering items, and {@link #init} hands them over (Backport Core's
> {@code compat.Composting}, Core 1.6.0).
>
> <h2>Stonecutting</h2>
> Village &amp; Pillage's stonecutter works out its cuts from the crafting recipes of blocks of rock, so the
> deepslate sets reach it on their own; copper is metal ({@code Material.IRON}), which it does not take. Streams
> call {@link #stonecut} with 1.17's stonecutting recipes, and {@link #init} adds them to V&amp;P's list of extra
> cuts in memory, never in its config file (the entries V&amp;P reads after the ones it derived; one already there is
> not added twice).

### `Content`

`src/main/java/com/canoestudio/retrofuturelushcave/common/Content.java`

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

### `ModSounds`

`src/main/java/com/canoestudio/retrofuturelushcave/common/ModSounds.java`

> Sound events and block sound types, made on first use and registered together.
>
> <p>Blocks take their sound type in their constructors, during the block registry event, and 1.12
> fires the sound event registry event after it. So events are created here when a stream first asks
> for them and only registered later; a stream that is switched off never asks, and its sounds are
> never registered. Names are 1.18's ({@code block.deepslate.break}) under this mod's namespace, and
> {@code sounds.json} (written by each stream's generator) maps them to the files.

### `Owners`

`src/main/java/com/canoestudio/retrofuturelushcave/common/Owners.java`

> Who owns a block that more than one mod of this family needs.
>
> <h2>The rule</h2>
> The mod that shipped a block first owns it. When the owner is installed this mod registers nothing
> for that block and uses the owner's; when it is not, this mod registers its own copy under its own
> id, with the same states and metadata, so the owner can later rename it in place.
>
> <h2>What this mod owns</h2>
> Everything 1.17 and 1.18 added. Nothing here is copied from another family mod: what we need from
> them (honeycomb, basalt, tropical fish buckets) is looked up by name and used only when installed.
> Backport Core's {@code BlockOwnership} table is told about our blocks for the later updates that copy
> them.

### `PacketCaveRegions`

`src/main/java/com/canoestudio/retrofuturelushcave/common/PacketCaveRegions.java`

> Server to client, packet id 0, on login: the cave region key ({@link CaveRegions#key}, a hash of the seed, never
> the seed), the server's two region switches and its two thresholds ({@code biomes.weights}), so the client finds
> the same regions for its music. A packet from a server without thresholds (1.2.0 and older) means the default ones.

### `VanillaAdvancements`

`src/main/java/com/canoestudio/retrofuturelushcave/common/VanillaAdvancements.java`

> 1.17's and 1.18's changes to vanilla advancements, the family's way (Buzzy Bees' {@code AdvancementTweaks}):
> <ul>
>   <li><i>Two by Two</i> ({@code husbandry/bred_all_animals}) also needs an axolotl and a goat bred (1.17's criteria
>       {@code minecraft:axolotl} and {@code minecraft:goat}); <i>A Balanced Diet</i> ({@code husbandry/balanced_diet})
>       also glow berries eaten ({@code glow_berries}). 1.12.2 cannot add to another namespace's advancement file, so
>       the loaded advancements get the criteria by reflection whenever the server has loaded new ones (start,
>       {@code /reload}), and players' progress is read again so their listeners include them. Criteria other mods
>       add the same way are kept.</li>
>   <li>1.18's <i>Sound of Music</i> ({@code adventure/play_jukebox_in_meadows}, under <i>Sweet Dreams</i>): a music
>       disc put in a jukebox in a meadow. A meadow is 1.18's, where the world has 1.18 terrain.</li>
>   <li>1.18's <i>Star Trader</i> ({@code adventure/trade_at_world_height}, under <i>What a Deal!</i>): a trade with a
>       villager while standing at y 319 or higher, as 1.18's criterion. 1.12.2 has no trade trigger, so a trade is
>       seen as a rise in the uses of the open trade screen's offers (Village &amp; Pillage reads trades the same way).</li>
> </ul>
> The two new ones are this mod's files with the {@code code} criterion ({@link Advancements}).

无类级注释：`BlockBasic`

## com.canoestudio.retrofuturelushcave.copper

### `BlockLightningRod`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/BlockLightningRod.java`

> The lightning rod: a thin copper rod pointing any of six ways. Lightning that would strike within 128
> blocks goes to the nearest rod with open sky instead ({@link Lightning}); a struck rod gives a full
> redstone signal for 8 ticks (strong into the block it stands on, weak to every side), and the copper
> block it stands on is cleaned of oxidation.
>
> <p>1.21.9: eight rods, four oxidation stages waxed and not, aging, waxing and scraping like the other copper
> blocks ({@link Weathering}). A struck unwaxed rod goes back to unaffected ({@link Lightning}).
>
> <p>Its tile entity holds nothing; it only lets the strike code find rods among the loaded tile entities
> without scanning chunks (1.12 has no points of interest).

### `CopperBlocks`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperBlocks.java`

> The four copper shapes - full and cut blocks, stairs, slabs - each oxidizing on random ticks through
> {@link Weathering} unless waxed or fully oxidized. Hardness 3, blast resistance 6, a stone pickaxe.

### `CopperContent`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperContent.java`

> Stream Cu: copper ore and deepslate copper ore, raw copper and its block, the copper ingot, the 32
> copper blocks (block, cut, cut stairs, cut slab; four stages; waxed and not) plus their double slabs,
> and the lightning rod. Oxidation, waxing and scraping are {@link Weathering} and
> {@link CopperInteractions}; lightning is {@link Lightning}; ore generation {@link CopperOreGenerator};
> drowned drops {@link DrownedCopper}.
>
> <p>Registry names are 1.18's: {@code copper_block}, {@code exposed_copper}, {@code cut_copper},
> {@code exposed_cut_copper_stairs}, {@code waxed_weathered_cut_copper_slab} and so on; double slabs are
> {@code <slab name minus _slab>_double_slab} ({@code cut_copper_double_slab}).

### `CopperDispense`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperDispense.java`

> 1.17: a dispenser with honeycomb waxes the copper block in front of it (any mod's copper in Backport Core's table),
> using one honeycomb, with the wax particles, as 1.18.2's honeycomb dispense behavior. Anything else goes to the
> behavior registered before (by default, dropping the honeycomb). Every wax item is covered: those with the ore name
> honeycomb and those in {@code copper.waxItems}.

### `CopperInteractions`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperInteractions.java`

> Right-clicking copper (current Java): honeycomb waxes it (one honeycomb, <i>Wax On</i>); an axe takes the
> wax off first (<i>Wax Off</i>), otherwise scrapes off one stage of oxidation; the axe loses one durability.
> Both sides cancel the click so the arm swings and nothing else happens; only the server changes blocks.

### `CopperOreGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperOreGenerator.java`

> Copper ore veins, 1.17's numbers within 1.12's height: {@code veinsPerChunk} veins (6) of up to
> {@code veinSize} (10; about 7 blocks a vein on average, a little under 1.12's own size-10 veins), evenly between {@code minY} and {@code maxY} (0-96), in the overworld's
> stone (granite, diorite and andesite included, as 1.17); any that lands in deepslate is deepslate copper
> ore. Placed inside the population window like vanilla's ores, so it never loads another chunk.
>
> <p>A vein is a line of overlapping blobs: a random direction and length from the vein size, with a
> blob radius that swells toward the middle.

### `DrownedCopper`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/DrownedCopper.java`

> 1.17: drowned killed by a player drop a copper ingot 11% of the time, 2% more per Looting level.
> The drowned are Update Aquatic Backport's (Rule 2), found by registry name.

### `Lightning`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/Lightning.java`

> Lightning and copper, at the moment a bolt joins the world (1.12 posts {@code EntityJoinWorldEvent}
> from {@code addWeatherEffect}; no patch needed).
>
> <ul>
>   <li><b>Rods</b>: natural lightning (from a thunderstorm, not commands or tridents, as in Java) goes to
>       the nearest lightning rod within 128 blocks that is the top block of its column and has rain on it.
>       The bolt is cancelled and a new one made above the rod. The fire the cancelled bolt already lit
>       (1.12 lights it in the bolt's constructor) is put out.</li>
>   <li><b>Cleaning</b>: any real bolt striking unwaxed copper (a lightning rod is copper since 1.21.9) turns
>       that block back to unaffected; on unwaxed or waxed copper it then walks 3-5 random paths of 1-8
>       steps through touching copper, scraping one stage off each block it reaches.</li>
>   <li><b>Surge Protector</b>: a rod struck with a villager within 30 blocks and no fire lit grants it to
>       players within 30 blocks.</li>
> </ul>

### `PacketCopperParticles`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/PacketCopperParticles.java`

> Server to client: copper at this position was waxed, had its wax taken off or was scraped, so the client draws 1.17's
> particles on its faces (1.18.2's level events 3003, 3004 and 3005). 1.12 cannot send a mod's particle or an unknown
> level event, so this goes to everyone within 64 blocks, as a level event does.

### `Weathering`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/Weathering.java`

> The oxidation chain every copper block belongs to: what it oxidizes into, what scraping returns it to,
> and its waxed and unwaxed forms. The table and the aging rule are Backport Core's ({@code copper.Oxidation},
> Core 1.3.0), shared with every family mod's copper: Tricky Trials' bulbs, doors and grates wait for this mod's
> copper and age with it, and an axe or honeycomb from either mod treats both alike. Wax items stay here.
>
> <h2>Oxidation (current Java)</h2>
> On each random tick an unwaxed copper block that is not fully oxidized tries to age with chance
> 64/1125. It looks at every other unwaxed copper block within a Manhattan distance of 4: if any is less
> oxidized it stops; otherwise, with {@code a} as many at its own stage and {@code b} more oxidized, it
> ages with chance {@code ((b + 1) / (a + b + 1))^2}, times 0.75 while unaffected. So a lone block ages
> steadily, a block among fresh copper waits for the rest, and a patch ages roughly together.
>
> <p>States carry across by property (stairs keep facing, half and shape; slabs keep their half).

无类级注释：`CopperStage`

## com.canoestudio.retrofuturelushcave.copper.client

### `ParticleWax`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/client/ParticleWax.java`

> 1.17's wax on, wax off and scrape particles: glow particles (1.18.2's {@code GlowParticle} with its WaxOn, WaxOff and
> Scrape providers) in honey orange, pale pink or copper green, drifting slowly off the face they came from and
> brightening as they age, for 10 to 39 ticks.

无类级注释：`CopperClient`

## com.canoestudio.retrofuturelushcave.cubic

### `CubicGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/cubic/CubicGenerator.java`

> The cube generator of a cubic Caves &amp; Cliffs world: 1.18.2's overworld, block for block what the world's
> {@link ModernGenerator} gives a normal Caves &amp; Cliffs world, in Cubic Chunks' cubes.
>
> <ul>
>   <li><b>Columns</b> ({@link #generateColumn}): 1.18 finishes a chunk as a whole column (its decoration crosses
>       chunk borders, and a feature sees what was decorated before it), so a column is finished as in a normal world:
>       the same pipeline, workers and order, its biomes, 3D biomes, fluid updates and structure starts. Its blocks are
>       kept as the core's codes until each of its 24 cubes has taken its own.</li>
>   <li><b>Cubes</b> ({@link #generateCube}): each cube reads its 16 blocks of height straight from the finished
>       column's codes (no copy: {@link CodePrimer}). Above y 319 and below -64 (outside the world's limits, which
>       Cubic Chunks keeps) a cube is air. A cube's chests, spawners, nests and waterlogged blocks are given to it when
>       it is in the world ({@link #onCubeLoad}).</li>
>   <li><b>All cubes of a column together.</b> A finished column is never finished again the same way (the pipeline
>       drops it once nothing reads it), so a column's cubes are made in the tick its column is: population asks for
>       whole columns ({@link #getPopulationPregenerationRequirements}), and whatever is left at the end of the tick, or
>       when the world saves, is generated then ({@link #drain}).</li>
>   <li><b>Population</b>: 1.12's population of a column (the structures' pieces, the decoration events other mods
>       generate in, world-generation animals) and other mods' world generators, as in a normal world, run once per
>       column, when its anchor cube (y 0 to 15) is populated. A cube is complete once the anchors of its own column
>       and of the three to its -x and -z are populated ({@link #getFullPopulationRequirements}): 1.12's rule for a
>       chunk, whose population writes into the chunk and the three to its +x and +z.</li>
> </ul>

### `CubicSupport`

`src/main/java/com/canoestudio/retrofuturelushcave/cubic/CubicSupport.java`

> Cubic Chunks support: with it installed the height coremod stays off (it refuses to run beside it), and a Caves
> &amp; Cliffs world is a cubic world from y -64 to 319 whose cubes come from the 1.18 terrain ({@link CubicGenerator}).
>
> <p>This class names no Cubic Chunks type in a field or signature, so the rest of the mod can call it whether or not
> Cubic Chunks is installed; everything that does lives in the other classes of this package, which load only when it
> is.

### `CubicWorlds`

`src/main/java/com/canoestudio/retrofuturelushcave/cubic/CubicWorlds.java`

> What a cubic Caves &amp; Cliffs world needs from Cubic Chunks beyond its world type: its height limits, the cubes'
> tile entities and water once they exist, and the columns' cubes all generated together. Loaded only with Cubic
> Chunks installed (it names its classes everywhere).

### `CubicWorldType`

`src/main/java/com/canoestudio/retrofuturelushcave/cubic/CubicWorldType.java`

> The Caves &amp; Cliffs world type ({@code cavesandcliffs}) as a Cubic Chunks world type, registered in its place when
> Cubic Chunks is installed. Its overworld is cubic from y -64 to 319 (Cubic Chunks' own height limits, set for the
> world by {@link CubicWorlds#onAttachWorld}), and its cubes come from the 1.18 terrain ({@link CubicGenerator}). A
> Caves &amp; Cliffs world that keeps 1.12's terrain ({@code ModernTerrain}: one made before the 1.18 terrain) gets
> Cubic Chunks' vanilla-compatibility generator over that terrain, as any vanilla world type does.

## com.canoestudio.retrofuturelushcave.deepslate

### `BlockCCPillar`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/BlockCCPillar.java`

> A block with an axis, as logs have: deepslate. Without Silk Touch it may drop another block
> (deepslate drops cobbled deepslate); with it, or when no other drop is set, it drops itself. Its default state
> stands upright (axis=y), as vanilla's.

### `BlockDeepslateRedstoneOre`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/BlockDeepslateRedstoneOre.java`

> Deepslate redstone ore: one block with a {@code lit} property, as current Java has it (1.12 uses two
> blocks). Touching, walking on or right-clicking it lights it (light 9, red particles); a random tick
> puts it out. Drops 4-5 redstone, Fortune adding 0 to its level, 1-5 experience.

### `BlockInfestedDeepslate`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/BlockInfestedDeepslate.java`

> Infested deepslate: looks like deepslate (with its axis), breaks in half the time, drops nothing and
> lets a silverfish out; with Silk Touch it drops plain deepslate and no silverfish.

### `BlockModdedDeepslateOre`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/BlockModdedDeepslateOre.java`

> The deepslate form of another mod's stone ore ({@link ModdedOres}), by 1.18's rules for deepslate ores: 1.5 times as
> hard (at least 4.5), deepslate's sound, and everything else - harvest tool and level, drops, experience, Fortune,
> Silk Touch, light, render layers - handed to the original ore with its own state. Wherever the original drops itself,
> this drops itself instead, as a deepslate ore does.

### `DeepslateContent`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/DeepslateContent.java`

> Stream D: deepslate and its four sets, calcite, tuff, smooth basalt, the seven deepslate ores, raw iron
> and raw gold with their blocks. Raw ore drops from vanilla's ores are {@link RawOreDrops}; the
> deepslate layer in new chunks is {@link DeepslateLayer}.
>
> <p>Numbers (hardness / blast resistance, current Java): deepslate 3/6; cobbled, polished, bricks,
> tiles, their cracked and chiseled forms and every stair, slab and wall 3.5/6; deepslate ores 4.5/3;
> infested deepslate 1.5/0.75; calcite 0.75/0.75; tuff 1.5/6; smooth basalt 1.25/4.2; raw ore blocks 5/6.

### `DeepslateLayer`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/DeepslateLayer.java`

> The deepslate layer in new chunks: stone (granite, diorite and andesite too, as 1.18 has none in its
> deepslate) below {@code layerFull} becomes deepslate, between it and
> {@code layerTop} more and more of it does, the further down; every stone ore there becomes its
> deepslate ore, infested stone infested deepslate, and tuff blobs sit in it.
>
> <h2>Why after population, and when</h2>
> Replacing stone while the terrain is laid out would stop 1.12's caves and ravines (they carve only
> stone, dirt and the like) and every ore generator (they replace only stone) below the layer. So the
> swap waits until a chunk can receive no more population: chunk C is written by its own populator and
> those of the chunks west, north and north-west of it, so C is swapped once all four have populated.
> It runs as the last world generator; a chunk whose neighbors were unloaded at that moment is picked
> up when they load again or by a sweep every ten seconds.
>
> <h2>Which chunks</h2>
> Only chunks first generated with this on. Each carries a status byte in its saved data
> ({@code retrofuturelushcave.deepslate}: 0 never, 1 pending, 2 done), so chunks of a world from
> before the mod - which have no byte - are never touched. Worlds whose height already goes below 0
> (another extended-height terrain) are skipped, as are the world types in {@code skipWorldTypes}.
>
> <p>It only swaps blocks inside the chunk's own storage, with no neighbor updates and no light change
> (every swapped block is opaque both ways). A chunk already sent to players is resent.

### `ItemModdedDeepslateOre`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/ItemModdedDeepslateOre.java`

> The item of a {@link BlockModdedDeepslateOre}: named "Deepslate " + the original's name in the current language, and
> listed in the original's creative tab - only once the original is a confirmed ore. An unconfirmed candidate has no
> tab at all, which keeps it out of the creative menu and out of JEI (JEI lists an item by its creative tabs).

### `ItemModdedRawOre`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/ItemModdedRawOre.java`

> A raw metal of another mod's ore ({@link ModdedRawOres}): raw tin, raw lead. Listed in Materials only once an ore of
> its metal is confirmed in this game; until then it has no creative tab, which keeps it out of the creative menu and
> out of JEI (JEI lists an item by its creative tabs), as an unconfirmed deepslate form is.

### `ModdedOres`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/ModdedOres.java`

> Stream O1: deepslate forms of every other mod's stone ores.
>
> <h2>Finding them</h2>
> Candidates are picked at the last moment block registration allows - this mod's {@code Register<Block>} handler at
> LOWEST priority, after every mod's own - by registry name (an "ore" word in it) and by state (rock, a full opaque
> cube, breakable, no tile entity), one per metadata. Nether and End ores (by name) and this family's own ores are left
> out, as are those in {@code deepslate.moddedOresExclude}. Every candidate gets a block and an item, since registration
> can't wait; it becomes a <em>confirmed</em> ore once the ore dictionary lists it under an {@code ore*} name. An
> unconfirmed candidate is never generated, has no creative tab and so is not in JEI either.
>
> <p>{@code deepslate.moddedOresInclude} names ores whose mods give them no {@code ore*} name (Super Ores, Scaling
> Health's crystal ore): they skip the name test and are confirmed without the ore dictionary, here and for stream O2's
> ore heights ({@link #includedOre}). The state test, the exclude list and the Nether and End tests still apply.
>
> <h2>What the form is</h2>
> {@link BlockModdedDeepslateOre}: 1.18's deepslate ore rules (hardness 1.5 times the stone ore's, at least 4.5; same
> harvest tool and level, drops, experience and Fortune; deepslate's sound), plus the original's ore dictionary names
> and smelting. Its texture is made on the client ({@code deepslate.client.ModdedOreTextures}).
>
> <h2>Where it is placed</h2>
> {@link DeepslateLayer} (Default worlds) swaps a confirmed ore in the deepslate layer for its form. Caves &amp; Cliffs
> worlds ask {@link #deepslateForm(IBlockState)} where they place a modded ore in deepslate.
>
> <p>The list goes to the log and to {@code config/retrofuturelushcave-modded-ores.txt}.

### `ModdedRawOres`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/ModdedRawOres.java`

> 1.17's raw ores for other mods' metal ores (see docs/MODDED_RAW_ORES.md).
>
> <h2>Which metals</h2>
> A fixed list of the metals 1.12.2 mods put in stone ({@link #KNOWN}) plus {@code deepslate.moddedRawOresExtra}, so
> the items and blocks are registered the same in every game whatever the ore dictionary says at registration time.
> Each gets {@code raw_<metal>} and {@code raw_<metal>_block}. A metal becomes <em>active</em> when one of stream O1's
> confirmed ores ({@link ModdedOres}) is listed under {@code ore<Metal>} and smelts to something: only then is it in
> the creative menu and JEI, with drops, smelting and recipes. Iron, gold and copper ores of other mods use this
> mod's own raw iron, raw gold and raw copper.
>
> <h2>Drops</h2>
> An active metal's ores, the stone ore and its deepslate form, drop the raw item where they would drop themselves,
> with 1.17's ore Fortune; Silk Touch keeps the ore ({@code deepslate.moddedRawOreDrops}).
>
> <h2>Ore dictionary</h2>
> {@code raw<Metal>}, and every {@code ore*} name of the ores that drop it, so ore-processing machines take the raw
> item as they take the ore ({@code deepslate.rawOreOreNames} leaves the second out). Raw iron, gold and copper get
> {@code oreIron}, {@code oreGold} and {@code oreCopper} the same way. {@link RawOreMachines} gives the big machines
> their own raw recipes at {@code deepslate.rawOreMachineYield}.

### `RawOreDrops`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/RawOreDrops.java`

> 1.17: iron ore and gold ore drop raw iron and raw gold, with Fortune's ore formula (as current Java),
> and still drop themselves with Silk Touch. Config {@code deepslate.rawOreDrops}.
>
> <p>Runs early so that auto-smelting and ore-doubling handlers later in the chain see the raw ore.

### `RawOreMachines`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/RawOreMachines.java`

> Other mods' ore-processing machines get raw ore recipes of their own ({@code deepslate.rawOreMachineYield}).
>
> <p>Each recipe is the machine's own recipe for the metal's ore, with the raw ore in and the output scaled: three
> thirds (REDUCED, current Mekanism's raw ore numbers) or the same (FULL). Where a machine has chance outputs, the
> fraction is a chance (1 raw ore: 1 dust and 33% another); where it has none, the input is a stack (3 raw ores: 4
> dust), with a 1-raw-ore recipe after it for the odd one. Each recipe goes where the machine finds it before the ore
> recipe, which with the ore dictionary names ({@link RawOreNames}) would match the raw ore too.
>
> <p>Covered: Thermal Expansion's Pulverizer, Mekanism's Enrichment, Purification, Chemical Injection and Chemical
> Dissolution chambers, Immersive Engineering's Crusher and Arc Furnace, NuclearCraft's Manufactory and Melter, Tech
> Reborn's Grinder and Industrial Grinder, and Ender IO's SAG Mill. Any other machine sees the raw ore through its ore
> dictionary names and gives the full amount (or nothing, with the names off). Everything is by reflection: none of
> these mods is needed to build or run.

### `RawOreNames`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/RawOreNames.java`

> {@code deepslate.rawOreOreNames}: whether raw ores also get their ores' {@code ore*} names. The ore dictionary is one
> list for every mod, so a mod ID in the setting (a mod that treats every {@code ore*} entry as a block) turns the names
> off for the whole game while that mod is installed; an ore name turns off that one; {@code *} turns them all off.

## com.canoestudio.retrofuturelushcave.deepslate.client

### `ModdedOreClient`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/ModdedOreClient.java`

> The client half of stream O1: how the deepslate forms of other mods' ores look.
>
> <h2>Textures</h2>
> Made at every resource load (startup, F3 + T, a resource pack change) and served by an in-memory pack that sits
> below every resource pack, so a pack can replace any of them by name:
> <ul>
>   <li>{@code retrofuturelushcave:block/deepslate_ores/<modid>/<texture path>}: one per texture the original's
>       model uses. The texture minus the stone it was drawn on (vanilla's, in the current pack or the default one,
>       or the mod's own stone: what most of its ore textures share) is drawn over deepslate, its grey pixels moved to
>       deepslate's darker greys as 1.17's own deepslate ores were ({@link OrePainter#onDeepslate}). Overlay layers (mostly
>       see-through textures, such as glowing ore bits) are used as they are; a texture with no stone to subtract
>       is kept and listed in the log.</li>
>   <li>{@code retrofuturelushcave:block/deepslate_ores/_form/<modid>/<name>}: the same for the model's main
>       texture, for the plain cube model the blockstate names.</li>
> </ul>
>
> <h2>Models</h2>
> The pack also serves a blockstate and block and item models (a cube of the main texture). Once the models are
> baked, each form's is replaced by the original's baked model with its quads retextured, so ores drawn in several
> layers (an overlay layer, an emissive one) or not as a plain cube keep their shape and layers; the original's
> color handlers tint it. Only known model names are asked for, never the whole registry (VintageFix bakes lazily).

### `OrePainter`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/OrePainter.java`

> The image work behind modded deepslate ore textures: an ore texture minus the stone it was drawn on is the ore's
> overlay, and the overlay drawn over deepslate is the deepslate ore. Plain {@code java.awt} images; every image is
> read into ARGB first, so palette and keyed-transparency PNGs come out right.

### `OreTextures`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/OreTextures.java`

> Which stone each modded ore texture was drawn on, which of its pixels are ore, and the deepslate textures that
> follow. Plain images in, plain images out (no game classes), so the dev tool ({@code tools/oretextures}) runs the
> very code the game does.
>
> <h2>Texture families</h2>
> A mod's ore textures are usually one drawing recolored: Thermal Foundation's and Immersive Engineering's ores share
> their specks' shapes. Pixel by pixel, a speck is where the family's textures differ from the stone (or from each
> other); a pixel of stone is the same in all of them. That shared shape is the family's mask, and it cuts an ore whose
> specks are nearly the stone's own grey (silver, platinum, aluminum) as cleanly as a colorful one. Textures of one mod
> and size whose clear-cut specks mostly overlap form a family; a texture in none (or in a family of one) is cut by its
> own difference from the stone as before.

### `RawOreClient`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/RawOreClient.java`

> How other mods' raw ores look ({@link ModdedRawOres}).
>
> <p>Each raw ore's item texture {@code retrofuturelushcave:item/raw_ores/raw_<metal>} and block texture
> {@code block/raw_ores/raw_<metal>_block} are made at every resource load and served, with their models and
> blockstates, by an in-memory pack below every resource pack, so a resource pack can replace them by name:
> <ul>
>   <li>a texture from the newer version of the mod whose ore it is, where that mod's art license allows it
>       ({@link #LICENSED}, shipped in {@code textures/item/raw_ores/<modid>/} with the license beside it,
>       docs/MODDED_RAW_ORES.md);</li>
>   <li>otherwise vanilla's raw iron (and raw iron block) recolored with the metal's own colors, from its ingot's
>       texture, or, with no ingot texture, from its ore's texture minus the stone.</li>
> </ul>

### `ShaderBlockIds`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/ShaderBlockIds.java`

> Shader block ids (OptiFine's shaders) for our blocks: each gets the id a shader pack gives the vanilla block it is,
> and each deepslate form of another mod's ore the id its original ore gets.
>
> <p>Shaders tell blocks apart by the ids a pack gives them in {@code shaders/block.properties} (Complementary's
> glowing ores, for one). A modern pack names our blocks by their vanilla names ({@code deepslate_iron_ore}), which
> 1.12 has no blocks for, and no pack names a deepslate form. Besides the pack's file, OptiFine reads
> {@code <modid>:shaders/block.properties} from every mod's resources each time it loads the ids (a shader pack or
> option change, a resource reload). A pack that sets an id aside for modded ores (Complementary's 10024) also gets
> every other mod's ore it doesn't name, and those ores' deepslate forms, under that id, so they glow too.
> Ours is made at that moment and served by a pack below every resource pack: the
> shader pack's own file (and other mods' files) read with OptiFine's own macro processor and block parser; every
> entry naming a vanilla block 1.12 lacks is repeated for our block of that name, and every form whose original an
> entry matches is listed under that entry's id - the first one, as OptiFine takes the first match. Without OptiFine,
> or with no shader pack, nothing asks for the file and nothing here runs.

## com.canoestudio.retrofuturelushcave.dripstone

### `BlockLavaCauldron`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/BlockLavaCauldron.java`

> A cauldron full of lava (1.17 made each filling its own block; 1.12's cauldron only knows water levels).
>
> <p>It is vanilla's cauldron in every way but its contents: the same shape, hardness and item. An empty
> bucket takes the lava and leaves vanilla's empty cauldron; a bucket of water or lava replaces what is in
> it. Light 15, comparator 3, and whatever stands in the lava burns as in lava.

### `BlockPointedDripstone`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/BlockPointedDripstone.java`

> Pointed dripstone: Backport Core's speleothem (Core 1.5.0, {@link BlockSpeleothem}: the states, support, thickness,
> tip merging, falling as {@code retrofuturecore:falling_speleothem}, stalagmite impaling, trident breaking and growth,
> shared with Game Drops' icicles), with what only dripstone does:
>
> <ul>
>   <li>Random ticks reach the topmost segment of a stalactite: with a water or lava source above the block it hangs
>       from, a drip may fill a cauldron up to ten blocks under the tip (45/256 water, 15/256 lava), before Core's
>       growth roll.</li>
>   <li>It grows (Core's rule, 64/5625) only hanging from a dripstone block with a water source above it
>       ({@code canGrow}), and the search for a stalagmite to grow stops at a block a drip cannot pass.</li>
>   <li>Tips drip particles: always a few, more with a liquid above.</li>
> </ul>
>
> The registry name, states and metadata ({@code thickness | (down ? 8 : 0)}) are those of 1.1.7 and older, so saved
> pointed dripstone loads as it was.

### `DripstoneCaveGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/DripstoneCaveGenerator.java`

> Dripstone caves: what 1.18 puts in its dripstone caves biome, in the caves of our dripstone
> {@link com.canoestudio.retrofuturelushcave.common.CaveRegions}.
>
> <h2>Features (1.18's settings)</h2>
> <ul>
>   <li><b>Clusters</b>: a patch 2-8 blocks each way of dripstone block on floor and ceiling (2-4 deep) with
>       stalagmites and stalactites up to 3-6 long, taller toward the middle, and - in wet clusters - one-block
>       <b>pools</b> of water set in the floor.</li>
>   <li><b>Large dripstone</b>: a column of dripstone block from floor and ceiling, each a cone whose height
>       follows 1.18's curve, leaning with a "wind" when wide and blunt.</li>
>   <li><b>Pointed dripstone</b>: single ones, one or two long, on a small patch of dripstone block.</li>
>   <li><b>Extra copper</b>: {@code extraCopperVeins} more tries a chunk (16) at veins of 20, most of them
>       around y 48.</li>
> </ul>
> 1.18 tries each feature at random heights of its whole 384-block world and most tries land in rock; here
> the tries are scaled to the 64 levels they are spread over, and each must start in air, underground, inside
> a dripstone region.
>
> <h2>Staying inside the population window</h2>
> Every feature starts in the middle 16x16 of the 2x2 chunks being populated and reads and writes only
> inside them ({@link Window}), so it never loads or generates another chunk. Large dripstone is capped at a
> radius of 7 for that.

### `DripstoneContent`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/DripstoneContent.java`

> Stream Dr: the dripstone block, pointed dripstone ({@link BlockPointedDripstone}, Backport Core's speleothem), the lava cauldron, and dripstone caves ({@link DripstoneCaveGenerator}
> in the {@link com.canoestudio.retrofuturelushcave.common.CaveRegions}).

### `DripstoneEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/DripstoneEvents.java`

> What dripstone does outside its own blocks: drips landing in cauldrons and lava buckets on vanilla's cauldron. The
> stalagmite and falling stalactite damage and tridents breaking pointed dripstone are Backport Core's
> ({@code speleothem.SpeleothemEvents}). Registered on the event bus only when the stream is on.

### `EntityFallingStalactite`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/EntityFallingStalactite.java`

> A falling stalactite segment saved by 1.1.7 or older ({@code retrofuturelushcave:falling_stalactite}). Since 1.2.0
> stalactites fall as Backport Core's {@link EntityFallingSpeleothem}; one of these loaded from an old world turns into
> that on its first tick, with its segment, place, speed, fall time and damage, and nothing else ever makes one.

## com.canoestudio.retrofuturelushcave.dripstone.client

无类级注释：`DripstoneClient`

## com.canoestudio.retrofuturelushcave.glowsquid

### `EntityGlowItemFrame`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/EntityGlowItemFrame.java`

> The glow item frame: an item frame of its own entity type whose contents are drawn at full brightness.
>
> <p>It is a subclass of the vanilla frame, so everything that works with item frames (comparators, maps,
> other mods looking for {@code EntityItemFrame}) works with it. What differs is the item it drops and is
> picked as, its sounds and its look.

### `EntityGlowSquid`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/EntityGlowSquid.java`

> The glow squid: a squid that is drawn at full brightness, sheds glow particles, spawns only in lightless
> water deep underground, and goes dark for five seconds (and squirts glowing ink) when something hurts it.

### `GlowingText`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/GlowingText.java`

> Glowing sign text: a glow ink sac on a sign makes its text glow, an ink sac undoes it.
>
> <h2>Where the glow is kept</h2>
> On the sign itself, under current Java's name {@code GlowingText}, inside the sign's Forge data compound
> ({@code ForgeData.GlowingText} in the tile entity's NBT). Forge saves that compound with the tile entity
> and, because a sign's update packet is its whole NBT, vanilla's own packets carry it to every client - so
> there is no side list of positions, no packet of ours and no bytecode patch. Everything that reads or
> writes the flag goes through {@link #get} and {@link #set}.

### `GlowSquidContent`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/GlowSquidContent.java`

> Stream Gs: the glow squid, the glow ink sac, the glow item frame and glowing sign text
> ({@link GlowingText}).

### `ItemGlowItemFrame`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/ItemGlowItemFrame.java`

> Hangs a glow item frame. Vanilla's hanging-entity item only knows how to make paintings and item frames,
> so this repeats its placement rule for our entity: on the side of a block, where the frame fits.

### `PacketGlowInk`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/PacketGlowInk.java`

> Server to client: a glow squid at this position, tilted this way, squirted ink. 1.12 cannot send a mod's
> particle from the server, so the client makes the thirty particles itself.

### `SwitchTables`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/SwitchTables.java`

> A {@code switch} on an enum compiles to a lookup in an {@code int[]} that a synthetic class ({@code Biome$1})
> fills in when it first runs, one entry per enum value at that moment. A value added afterwards
> ({@code EnumHelper}) has an ordinal past the end, and the switch throws
> {@code ArrayIndexOutOfBoundsException} instead of taking its default branch.
>
> <p>The mod adds its value before any switch can have run (see {@code GlowSquidContent.construct}); this
> is the second line, for a table something filled even earlier: it is replaced by a longer copy whose new
> entries are 0, the default branch.

## com.canoestudio.retrofuturelushcave.glowsquid.client

### `ParticleGlowInk`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/client/ParticleGlowInk.java`

> 1.17's glow squid ink: a large full-bright teal puff that runs through the eight generic particle pictures,
> fades over the second half of its life and sinks once it is out of the water.

### `RenderGlowingSign`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/client/RenderGlowingSign.java`

> The sign renderer: vanilla's, and for a sign whose text glows a second pass over the text at full
> brightness with current Java's outline (the text once more at each of the eight pixels around it, in the
> outline color, then the text itself on top).
>
> <p>1.12 signs have black text only, and current Java outlines glowing black text in pale yellow
> ({@code 0xF0EBCC}) and leaves the letters black.

### `RenderGlowItemFrame`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/client/RenderGlowItemFrame.java`

> Vanilla's item frame renderer with the glow frame's models, and with the item or map in it drawn at
> current Java's glow-frame light (block 13, sky 15) whatever the light around it.
>
> <p>Vanilla's renderer keeps its model names and its item drawing private, so both methods are repeated
> here; they differ from vanilla's only in the two models and the light.

### `RenderGlowSquid`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/client/RenderGlowSquid.java`

> The squid's renderer with the glow squid's texture (the same layout). The brightness is the entity's own
> ({@code EntityGlowSquid.getBrightnessForRender}), which the render manager applies before drawing.

无类级注释：`GlowSquidClient`、`ParticleGlow`

## com.canoestudio.retrofuturelushcave.goat

### `GoatCondition`

`src/main/java/com/canoestudio/retrofuturelushcave/goat/GoatCondition.java`

> The condition {@code retrofuturelushcave:goats}: true when goats are switched on.
>
> <p>The boat advancement carries it, because it has no item of ours an {@code item_exists} condition could
> test. Forge finds this class through {@code advancements/_factories.json}; a condition registered from
> code would be lost, because Forge clears its condition table each time it loads advancements.

### `GoatContent`

`src/main/java/com/canoestudio/retrofuturelushcave/goat/GoatContent.java`

> Stream Gt: goats and screaming goats.
>
> <p>The goat is Backport Core's since Core 1.6.0 ({@code retrofuturecore:goat}, Core's {@code goat.Goats}): this mod's
> goat moved there unchanged, so Wild Update Backport no longer needs a copy of it. Here are only this mod's part:
> asking Core for the goat with this mod's settings (the owner's, so they win over Wild Update's), the boat
> advancement ({@code retrofuturelushcave:husbandry/ride_a_boat_with_a_goat}, which Core grants), and the kids'
> renderer ({@code client.GoatClient}). A world's {@code retrofuturelushcave:goat} and its sound events become
> Core's as it loads, with every saved tag.

## com.canoestudio.retrofuturelushcave.goat.client

### `GoatClient`

`src/main/java/com/canoestudio/retrofuturelushcave/goat/client/GoatClient.java`

> Client half of the goat stream: Core draws the goat; this mod wraps Core's renderer with 26.1's kid model while
> {@code CaveBabies} says so. Reached from {@code ClientSetup} only when goats are on.

## com.canoestudio.retrofuturelushcave.height

### `AlfheimHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/AlfheimHooks.java`

> What the patched Alfheim 1.6 sites call ({@code asm/AlfheimPatches}): its lighting engine's position key and its
> chunks' boundary flags, in the layout of {@link AlfheimKey}.
>
> <p>The key layout is one for the session, fixed the first time Alfheim's engine is used: wide when extended height
> is on, else Alfheim's own (every method here then computes exactly what the code it replaces did).
> {@link HeightContent} reads {@link #wide()} right after it decides, and refuses extended height if the layout was
> already fixed narrow; so a wide key never meets a narrow one.

### `AlfheimKey`

`src/main/java/com/canoestudio/retrofuturelushcave/height/AlfheimKey.java`

> Alfheim's lighting-queue position key and boundary flags, as plain arithmetic (no Minecraft classes, so it is
> unit-tested on its own: {@code tools/height/run.sh AlfheimKeyTest}). {@link AlfheimHooks} calls this from the
> patched Alfheim sites.
>
> <pre>
>   narrow (Alfheim 1.6's own):  z 26 bits (0-25, + 2^25)  x 26 bits (26-51, + 2^25)  y 8 bits (52-59, raw)    light 60-63
>   wide (extended height on):   z 25 bits (0-24, + 2^24)  x 25 bits (25-49, + 2^24)  y 9 bits (50-58, + 64)  bit 59 spare, light 60-63
> </pre>
>
> The wide layout holds y -64..447 (an extended world uses -64..319, a vanilla one 0..255) and x, z within
> ±16,777,216; further out positions alias in the queue (wrong light there, no crash). Neighbor keys are the key plus
> a per-facing shift built the way Alfheim builds them; leaving the world is an explicit y compare, since a 384 range
> has no carry bit.

### `DefaultWorldType`

`src/main/java/com/canoestudio/retrofuturelushcave/height/DefaultWorldType.java`

> The Caves & Cliffs world type as the one new worlds start on, as 1.18's terrain is vanilla's default
> ({@code height.defaultWorldType}). Only where nobody chose: the Create World screen starts on it
> ({@code height.client.CreateWorldDefault}), and a dedicated server whose server.properties has no {@code level-type}
> yet (a new server) gets {@code level-type=cavesandcliffs}. A player who picks Default, a server that names DEFAULT,
> and every existing world keep 1.12's terrain. Nothing changes when the world type is off.

### `HeightContent`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightContent.java`

> Stream H's start-up: decides once, in pre-init, whether extended height is on for this session, and registers the
> Caves & Cliffs world type when it is.
>
> <p>It is on only when the config switch is on, the coremod ran, no mod that changes the same parts of the game is
> installed, and every patch site was found. To know the last before any world exists, every patched class is
> loaded here (which is when the transformer patches it) and the drift report is read.

### `HeightDimensions`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightDimensions.java`

> Dimensions other than the overworld with y -64 to 319 ({@code height.dimensions}). Their own generator keeps making
> their terrain from y 0 to 255 (a 1.12 {@code ChunkPrimer} holds nothing else); the sections below 0 and above 255
> start empty. The overworld goes by its world type ({@link HeightHooks#worldConstructed}).
>
> <p>As with the overworld, the height is a property of the dimension's save, decided once when it is first made and
> kept in its own {@code data/} folder ({@code DIM-1/data/retrofuturelushcave_height.dat}): a dimension that already
> had region files keeps y 0 to 255, and one made extended stays extended when its id leaves the list. Deleting the
> dimension's folder starts it again.
>
> <p>The client is told which dimensions are extended ({@link HeightDimensionsPacket}) when its connection starts and
> whenever another dimension becomes extended, always before the respawn packet that makes its client world.

### `HeightDimensionsPacket`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightDimensionsPacket.java`

> Server to client, packet id 67: the dimensions other than the overworld that run from y -64 to 319
> ({@code height.dimensions}, {@link HeightDimensions}). The client makes each such dimension's world extended when it
> makes it, before any of its chunks arrives.
>
> <p>Sent when the connection starts (with every listed dimension that is or will be extended: the player's own was
> loaded just before), when a dimension becomes extended as it loads (to every player: a portal or a respawn loads the
> target dimension before it sends the respawn packet), and when a player joins an extended dimension (a fallback; the
> client then extends its current world). The overworld's notice is {@link HeightPacket}'s.

### `HeightHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightHooks.java`

> What the patched sites call that is more than arithmetic: deciding a world's height when it is constructed, the
> extra section list in the save, the chunk packet's section mask, and the side list of block changes outside 0-255.

### `HeightLayout`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightLayout.java`

> The section layout of an extended chunk, as plain integer arithmetic (no Minecraft classes, so it is unit-tested
> on its own: {@code tools/height/run.sh HeightLayoutTest}).
>
> <pre>
>   slots  0-15   y   0 .. 255   (vanilla's: storageArrays[y >> 4] in any mod keeps working)
>   slots 16-19   y 256 .. 319   (the natural continuation of y >> 4)
>   slots 20-23   y -64 ..  -1   (out of the way of mods that guard y >= 0)
> </pre>
>
> The layout is the same in every world: what differs is the length of a chunk's section array (16 in a vanilla
> world, 24 in an extended one). {@link #slot(int)} answers a slot for every y from -64 to 319, and a vanilla chunk
> treats slots 16 and up as outside, exactly as vanilla treats y outside 0-255. Every patched site compares the slot
> against the array's length, so one mapping serves both kinds of world with no per-world branch.

### `HeightPacket`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightPacket.java`

> Server to client, packet id 66: the overworld runs from y -64 to 319 though its world type is another mod's (RTG,
> OTG with {@code height.otherWorldTypes}, or one upgraded by {@code /cavesandcliffs upgradeworld}). A Caves &amp; Cliffs
> world needs none: the client sees its world type in the join and respawn packets.
>
> <p>Sent once per connection, as the player's connection starts (FML's ServerConnectionFromClientEvent, in
> PlayerList.initializeConnectionToPlayer before the join packet). The client keeps it until it disconnects
> ({@link HeightHooks#serverOverworldExtended}), so every overworld client world it makes on that server (the login,
> a portal, a respawn from another dimension) is extended when it is made, before any chunk arrives. A respawn sends
> the overworld's chunks before the player joins the world (PlayerList.recreatePlayerEntity, with another player near
> the spawn), so a later notice would come too late for them.
>
> <p>Also sent when the player joins the overworld, for a client that got its world first some other way (the client
> then extends its current world: {@code height.client.ClientHeight}).

### `Heights`

`src/main/java/com/canoestudio/retrofuturelushcave/height/Heights.java`

> A world's height, for every patched site and for the rest of the mod. Plain static methods: the patches only push
> their arguments and call one of these, so all the logic is ordinary Java.
>
> <p>A world without extended height (every world but a Caves & Cliffs overworld, and every world when the coremod
> is off) answers 0 / 256 / 16 sections, and every patched site then computes exactly what vanilla's did.

### `HeightWorld`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightWorld.java`

> Added to {@code net.minecraft.world.World} by the coremod ({@code asm.WorldPatch}), with two int fields behind it:
> how many blocks the world reaches below y 0 and above y 255. Both start at 0, so a world nobody marks is vanilla's
> 0-255 with no constructor change. Only {@link Heights} calls this; everything else asks {@link Heights}.

### `IdsCompat`

`src/main/java/com/canoestudio/retrofuturelushcave/height/IdsCompat.java`

> Roughly Enough IDs and Just Enough IDs (both mod id {@code jeid}; JEID 1.0.3-1.0.4, REID 2.0-2.3 share these parts).
>
> <p><b>Blocks.</b> Their mixin on {@code BlockStateContainer.getDataForNBT} writes palette indices into
> {@code Blocks}/{@code Data} and keeps the palette in the container, and their {@code AnvilChunkLoader} mixin saves it
> as the section's {@code Palette} (and reads it back before {@code setDataFromNBT}) for vanilla's {@code Sections}
> only. Our list of the sections below 0 and above 255 is written and read by {@code HeightHooks}, so it does the same
> here, through their container interface ({@code INewBlockStateContainer}, resolved by name: no compile dependency).
> Without this, every section outside 0-255 came back as palette indices read as block ids: air, stone and nulls.
>
> <p><b>Biomes.</b> They make a chunk's biomes an int array: {@code Chunk.getBiomeArray()} answers a new array of their
> error biome each call and {@code setBiomeArray} does nothing, and after {@code IChunkGenerator.generateChunk} they
> fill the int array from the biome provider. Our generator's surface biomes are put into the int array
> ({@code INewChunk.setIntBiomeArray}) once the chunk is in the world, and our code that reads a chunk's biomes reads
> the int array ({@link #biomeBytes(Chunk)}).
>
> <p>At start-up {@link #check()} resolves both interfaces and round-trips a section through our save code; if either
> fails, extended height stays off (a log line says why), as with any patch it cannot apply.

### `PaperFixesCheck`

`src/main/java/com/canoestudio/retrofuturelushcave/height/PaperFixesCheck.java`

> PaperFixes (Elephant1214): its {@code pathingChunkCache} and {@code pathNodeCache} options overwrite ChunkCache and
> WalkNodeProcessor code with y 0-255 copies ({@code height.asm.PaperFixesPatches}). Mixin reads those mixin classes
> through the transformers when ChunkCache and WalkNodeProcessor load; with an option on, its class must have been
> patched, or nothing below y 0 is drawn and mobs see air there.

### `PhosphorHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/PhosphorHooks.java`

> What the patched Phosphor sites call ({@code asm/PhosphorPatches}): its lighting engine's position key and its chunks'
> boundary flags. Phosphor's key is the one Alfheim kept (z 26 bits, x 26, y 8, light 4; "outside 0-255" a carry into
> the light bits), so the arithmetic is {@link AlfheimKey}'s: its narrow layout is Phosphor's own, its wide layout makes
> room for y -64..319.
>
> <p>The key layout is one for the session, fixed the first time Phosphor's engine is used: wide when extended height
> is on, else Phosphor's own (every method here then computes exactly what the code it replaces did).
> {@link HeightContent} reads {@link #wide()} right after it decides, and refuses extended height if the layout was
> already fixed narrow; so a wide key never meets a narrow one.

### `ValkyrieCheck`

`src/main/java/com/canoestudio/retrofuturelushcave/height/ValkyrieCheck.java`

> Valkyrie (Red Studio): without OptiFine its mixins overwrite the render frustum methods that extended height patches
> ({@code height.asm.ValkyriePatches}). Mixin reads those mixin classes through the transformers when ViewFrustum and
> RenderGlobal load, which {@code HeightContent}'s start-up check does; both must have been patched by then, or its
> code would put every render chunk at y 0 to 383 (nothing drawn below 0).

### `WorldTypeCavesAndCliffs`

`src/main/java/com/canoestudio/retrofuturelushcave/height/WorldTypeCavesAndCliffs.java`

> The "Caves & Cliffs" world type ({@code cavesandcliffs}): an overworld from y -64 to 319.
>
> <p>The terrain is 1.18.2's ({@code terrain.ModernGenerator}), with the vanilla preset and modded biome settings the
> world's generator options hold ({@code terrain.WorldOptions}; Create World's Customize button). A Caves & Cliffs
> world created before the 1.18 terrain existed keeps the terrain it was made with: vanilla 1.12's (same seed, same
> biomes, same structures as the Default type) with solid stone from y -1 down to bedrock at y -64
> ({@link Generator}).
>
> <p>With Cubic Chunks installed the coremod is off, and {@code cubic.CubicWorldType} (this type made cubic) is
> registered in its place: the same terrain, in Cubic Chunks' cubes.

## com.canoestudio.retrofuturelushcave.height.asm

### `AiPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/AiPatches.java`

> Mob movement and AI that stop at y 0 or 1. Below y 0 of an extended world:
> <ul>
>   <li>{@code WalkNodeProcessor.getPathNodeType} only looks at the floor from y 1 up, so every node below y 1 is
>       OPEN, never WALKABLE. {@code EntityMoveHelper}'s strafe then cancels each strafe and walks forward: skeletons
>       and other strafing mobs rush in. {@code FlyingNodeProcessor} has the same check.</li>
>   <li>{@code WalkNodeProcessor.getStart} (a mob off the ground) and {@code getSafePoint} (stepping down) stop
>       walking down at y 0, so paths start and end in the air there.</li>
>   <li>{@code PathNavigateGround.getPathToPos} looks for the ground under a target only above y 0.</li>
>   <li>{@code EntityBat.updateAITasks} drops a target below y 1 every tick and picks a new one: bats twitch, turn
>       and end up inside blocks.</li>
>   <li>{@code EntityLivingBase.attemptTeleport} (endermen, chorus fruit) finds no ground below y 0.</li>
> </ul>
> Each becomes the world's bottom (the same 0 or 1 in a 0-255 world). A miss leaves that class as vanilla's without
> turning extended height off, since a mob AI quirk is not worth losing the world's height over. The sites go to the
> mod-compat report ({@code PatchReport.compatLines}).

### `AlfheimPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/AlfheimPatches.java`

> Alfheim 1.6 (a Phosphor descendant; plan {@code docs/streams/optifine-alfheim.md}, section 2): its lighting engine's
> position key gets room for y -64..319, its chunk code reads sections by our slots, its boundary flags cover two
> sections per bit in an extended world, and its overwrites of {@code Chunk.relightBlock} get our sites back.
>
> <p>The mixin classes are patched as Mixin reads them through the transformer chain, before it applies them (as
> VintageFix's {@code ChunkMixin}, {@code SmallPatches}). Every site calls {@code height.AlfheimHooks},
> {@code Heights} or {@code HeightLayout}; each computes Alfheim's own value unless extended height is on (the key
> layout) or the world is extended (sections, flags, bottoms). Patterns are Alfheim 1.6's exactly; the coremod refuses
> any other Alfheim version before this runs.

### `AnvilChunkLoaderPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/AnvilChunkLoaderPatch.java`

> {@code AnvilChunkLoader}: vanilla's {@code Sections} list keeps exactly the 16 sections of y 0-255, written as
> vanilla writes them; the sections below 0 and above 255 go to {@code retrofuturelushcave:Sections} with a signed
> {@code Y}, which vanilla never reads ({@code height.HeightHooks}). Reading a chunk first lets a Farmer's Future
> Delight region that could not be converted convert it ({@code upgrade.ffd.FfdConversion#readChunk}).

### `Asm`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/Asm.java`

> The pattern language the patches are written in. A pattern is a run of consecutive real instructions (labels,
> line numbers and frames between them are skipped); members match by MCP name (dev) or SRG name (an instance), plus
> descriptor. Nothing here loads a class. The plain helpers underneath (matching a name, finding a method, the next
> real instruction, reading and writing classes) are Backport Core's {@link AsmUtil}.

### `ChangesTransformer`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ChangesTransformer.java`

> The "Other Changes" page's patches: 1.17 and 1.18 changes inside vanilla methods that no Forge event reaches. Unlike
> {@link HeightTransformer} these apply whether or not extended height is on. Each puts a static call to {@code
> changes.ChangesHooks} (or {@code changes.client.ChangesClientHooks}) between a vanilla value and its use, or before
> a call, with no jump and no new local, so no frame changes; the mycelium patch adds one method that calls the
> superclass and passes its answer through a hook. With a setting off, each hook gives back 1.12.2's value.
>
> <ul>
>   <li>{@code EntityMinecart} (minecarts in water): the gravity in {@code onUpdate}, {@code getMaximumSpeed}'s and
>       Forge's {@code getMaxSpeed}'s results, Forge's {@code getSlopeAdjustment}, and the end of {@code applyDrag}.</li>
>   <li>{@code EntityItem.attackEntityFrom}: before {@code setDead}, a destroyed shulker box spills its contents.</li>
>   <li>{@code BlockMycelium}: a {@code canSustainPlant} override (super's answer, then the hook).</li>
>   <li>{@code NetHandlerPlayServer.processCustomPayload}: the anvil name limit 35 of {@code MC|ItemName}.</li>
>   <li>{@code EntityLiving.updateEquipmentIfNeeded}: zombies leave glow ink sacs on the ground (1.17.1).</li>
>   <li>Client: {@code GuiIngameForge.renderHealth}'s absorption heart texture offsets ({@code MARGIN + 144} and
>       {@code + 153}), {@code EntityPlayerSP.onLivingUpdate}'s {@code collidedHorizontally} in the sprint test, and
>       {@code ModelBiped.setRotationAngles}'s head and returns for the spyglass's arm pose.</li>
> </ul>
> A target not of the expected shape is left exactly as it was (logged), so 1.12.2's behavior stays.

### `ChunkCachePatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ChunkCachePatch.java`

> {@code net.minecraft.world.ChunkCache} (the region the client renders from, and pathfinding's view): its block,
> light and side-solid lookups answer the world's height range instead of 0-255.

### `ChunkPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ChunkPatch.java`

> {@code net.minecraft.world.chunk.Chunk}: 24 sections in an extended world; every {@code storageArrays[y >> 4]}
> becomes {@code storageArrays[HeightLayout.slot(y)]}; top-down loops stop at the world's bottom instead of 0; the
> height map keeps full ints; the relight round robin covers every section.

### `ClassPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ClassPatch.java`

> The patches of one target class. Each site is found by an exact pattern with an exact number of matches; if any
> site of the class is not found, the class is left exactly as it was (no half-patched class) and the miss is
> reported, which turns extended height off for the session.

### `ClientPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ClientPatches.java`

> The client's patches, one class each: receiving chunks, the render frustum (24 render chunks high from the world's
> bottom), and the fog colour near the bottom. Only names classes as strings, so a dedicated server never loads a
> client class through here.

### `ModCompatPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ModCompatPatches.java`

> Other mods' own code that assumes y 0-255 (plan {@code docs/streams/moddedores.md}, O3): BuildCraft 8.0.0 (and
> 7.99.24.8, same classes), KAGIC X11p13 and Scape and Run: Parasites 1.9.21. One class per target. Every site calls {@code height.compat}'s
> {@code BuildCraftHooks} or {@code KagicHooks}, which answer the mod's own value in a world of 0-255, so only a
> Caves &amp; Cliffs world sees a change. The patched sites push only the mod's own locals and fields: no Minecraft
> member name is emitted. A miss leaves that class as its mod wrote it ({@link ClassPatch#modCompat}).

### `PaperFixesPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PaperFixesPatches.java`

> PaperFixes 2.0 (Elephant1214): two of its Lithium ports overwrite code that reads blocks by y with a 0-255 copy.
> <ul>
>   <li>{@code pathing_chunk_cache.ChunkCacheMixin} ({@code pathingChunkCache}) overwrites
>       {@code ChunkCache.getBlockState}: air outside 0-256, and {@code getBlockStorageArray()[y >> 4]}. ChunkCache is
>       the view chunk rendering and pathfinding read, so nothing below 0 was drawn and mobs saw air there.</li>
>   <li>{@code path_node_cache.WalkNodeProcessorMixin} ({@code pathNodeCache}) overwrites
>       {@code WalkNodeProcessor.checkNeighborBlocks}: the same bounds and read for its section shortcut.</li>
> </ul>
> Mixin applies them after this coremod's transformer, so they replace {@link ChunkCachePatch}'s site. The mixin
> classes are patched as Mixin reads them through the transformer chain (as {@link AlfheimPatches}): the bounds become
> the widest world's ({@code HeightLayout.EXTENDED_MIN_Y}..{@code EXTENDED_MAX_Y}) and each section read goes through
> {@code HeightHooks.sectionAt}, our slot or null outside the chunk's array, which PaperFixes already treats as an
> empty section. A 0-255 world reads exactly as before (its array has no slot below 0 or above 255). Patterns are
> PaperFixes 2.0.1's; a miss turns extended height off with PaperFixes and its options named ({@code HeightContent}).

### `PatchReport`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PatchReport.java`

> Per site, found or not: the pattern-drift report. Written by the transformer as each target class loads, read by
> {@code height.HeightContent} (which turns extended height off for the session on any miss) and by the self-test
> (which fails on any miss).

### `PhosphorPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PhosphorPatches.java`

> Phosphor (jellysquid's 0.2.6 and 0.2.7, and its fork Hesperus 0.2.9.1-0.2.9.3; plan {@code docs/streams/height.md},
> "Phosphor"): its lighting engine's position key gets room for y -64..319, its sections are read by our slots, its
> boundary flags cover two sections per bit in an extended world, and its {@code Chunk.relightBlock} overwrite gets our
> sites back. The same design as {@link AlfheimPatches} (Alfheim is a Phosphor descendant and kept these structures);
> in Phosphor most of the code is in plain classes ({@code LightingEngine}, {@code LightingHooks},
> {@code LightingEngineHelpers}), and the one mixin with height code, {@code MixinChunk}, is patched as Mixin reads it.
>
> <p>Every site calls {@code height.PhosphorHooks}, {@code Heights} or {@code HeightLayout}; each computes Phosphor's
> own value unless extended height is on (the key layout) or the world is extended (sections, flags, bottoms). The
> height code of all five builds is the same bytecode; the coremod refuses any other version before this runs.

### `PlayerChunkMapEntryPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PlayerChunkMapEntryPatch.java`

> {@code PlayerChunkMapEntry}: vanilla packs a changed block into a short ({@code x << 12 | z << 8 | y}), which holds
> y 0-255 only. A change outside that goes to a side list instead and is sent as a single-block packet on the entry's
> next update ({@code height.HeightHooks}); changes inside 0-255 take vanilla's path, and the packet formats do not
> change.

### `PortalPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PortalPatches.java`

> Nether portals at every height, as in 1.18: a frame lights anywhere from the world's bottom to its top, a portal
> below 0 spawns zombie pigmen like any other, and the overworld's portal search and portal building cover the whole
> height. Each site is one of 1.12's {@code y > 0} / {@code y >= 0} floors, which becomes the world's bottom
> ({@code Heights.minY}, 0 in any world that is not extended); the tops already come from
> {@code WorldProvider.getActualHeight} (patched). The fallback height for a portal built where no space was found
> stays clamped to 70 and up, as 1.18's {@code max(minY + 1, 70)} is.

### `RetroFutureLushCavePlugin`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/RetroFutureLushCavePlugin.java`

> The extended-height coremod (stream H, {@code docs/EXTENDED_HEIGHT.md}): our own ASM, one transformer, one small
> patch class per target class, no mixins. Named in the jar's manifest ({@code FMLCorePlugin} with
> {@code FMLCorePluginContainsFMLMod}, so the mod stays one jar) and, in the dev environment, by
> {@code -Dfml.coreMods.load} ({@code build.gradle}).
>
> <p>It patches nothing when the config switch {@code height.enabled} is off or a mod that changes the same parts of
> the game is installed (checked again, with a log line, in {@code height.HeightContent}). Sorting index 1500: after
> Fluidlogged API's transformers (1401), so they see vanilla's code and ours sees theirs.

### `SPacketChunkDataPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/SPacketChunkDataPatch.java`

> {@code SPacketChunkData(Chunk, int)}: "full chunk" ({@code 65535}) becomes all of an extended chunk's 24 sections.
> The section mask is already an int and the format is unchanged; the client's {@code Chunk.read} reads by slot.

### `StellarCoreCompat`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/StellarCoreCompat.java`

> StellarCore's {@code WorldBlockPosJudgement} option (on by default) {@code @Overwrite}s
> {@code World.isOutsideBuildHeight} with {@code y < 0 || y >= 256}, replacing {@link WorldPatch}'s patch of it (and
> {@code isValid}, which calls it). Mixin runs after every coremod transformer, so our transformer cannot see that
> body. Instead, when StellarCore is installed, this mod adds a mixin config of its own
> ({@code mixins.retrofuturelushcave.stellarcore.json}: one empty mixin on {@code World}) whose plugin
> ({@link StellarCoreMixinPlugin}) gets {@code World} after every mixin is applied and points StellarCore's two
> compares at the world's height, as {@link WorldPatch} does for vanilla's. StellarCore's code stays.
>
> <p>The match is exact (StellarCore 1.5.22 and 1.6.0 compile to the same bytecode); if the body is anything else,
> nothing changes and {@code HeightHooks}' probe keeps the world 0-255 and says why. This class never touches Mixin
> itself: the config is added by reflection, and only when StellarCore (which needs Mixin) is installed.

### `StellarCoreMixinPlugin`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/StellarCoreMixinPlugin.java`

> The plugin of {@code mixins.retrofuturelushcave.stellarcore.json}, added only when StellarCore is installed
> ({@link StellarCoreCompat}). Mixin calls {@link #postApply} after every mixin on {@code World} is applied, StellarCore's
> {@code @Overwrite} included; that is where its build-height check is pointed at the world's height.

### `ValkyriePatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ValkyriePatches.java`

> Valkyrie 0.3 (Red Studio; a 1.12.2 client optimization mod): without OptiFine it {@code @Overwrite}s the
> {@code ViewFrustum} methods that place and find render chunks and {@code RenderGlobal.getRenderChunkOffset}, with
> y counted from 0 and the walk bounded by 0-256. Mixin applies them after this coremod's transformer, so they replace
> {@link ClientPatches.ViewFrustumPatch}'s and {@link ClientPatches.RenderGlobalPatch}'s sites: the frustum ran from
> y 0 to 383, nothing below 0 was drawn, and a camera above y 320 crashed {@code renderEntities}. The mixin classes are
> patched as Mixin reads them through the transformer chain (as {@link AlfheimPatches}), with the same changes as
> vanilla's methods get. Patterns are Valkyrie 0.3-Dev-5's; a miss turns extended height off, with Valkyrie named
> ({@code HeightContent}). Valkyrie's other mixins do not touch height.

### `WorldPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/WorldPatch.java`

> {@code net.minecraft.world.World}: carries its height ({@code height.HeightWorld}), decides it when constructed,
> and answers every build-height and light range check with it instead of 0 and 256.

### `WorldProviderPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/WorldProviderPatch.java`

> {@code WorldProvider.getHeight()} and {@code getActualHeight()} (Forge's): 256 becomes the world's top, so
> {@code world.getHeight()} answers 320 in an extended world (the Nether's 128 stays).

无类级注释：`HeightTransformer`、`SmallPatches`

## com.canoestudio.retrofuturelushcave.height.client

### `CreateWorldDefault`

`src/main/java/com/canoestudio/retrofuturelushcave/height/client/CreateWorldDefault.java`

> The Create World screen starts on the Caves & Cliffs world type ({@link DefaultWorldType}). Only a new screen: one
> re-creating a world (its seed is filled in) keeps that world's type, and coming back from a sub-screen keeps the
> pick. Picking Default still makes a 1.12 world.

无类级注释：`ClientHeight`

## com.canoestudio.retrofuturelushcave.height.compat

### `BuildCraftHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/BuildCraftHooks.java`

> BuildCraft 8.0.0 / 7.99.24.8 in a world with 1.18's height (plan {@code docs/streams/moddedores.md}, O3; patches in
> {@code height.asm.ModCompatPatches}). Each method answers exactly what BuildCraft's own code did in a world of 0-255.

### `KagicHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/KagicHooks.java`

> KAGIC X11p13 in a world with 1.18's height (plan {@code docs/streams/moddedores.md}, O3; patches in
> {@code height.asm.ModCompatPatches}). Each method answers exactly what KAGIC's own code did in a world of 0-255.

### `MowzieHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/MowzieHooks.java`

> Mowzie's Mobs 1.5.x in a world with 1.18's terrain (patch in {@code height.asm.ModCompatPatches.MowziePatch}).
>
> <p>The Frostmaw and the Barakoa villages (with Barako) are placed by {@code MowzieWorldGenerator.findGenHeight}: it
> walks a column down from the config's top (y 100) to its bottom (y 50) and takes the first full block, but only if
> that block is the biome's top block, its filler or plain stone; anything else fails the attempt. That fits 1.12's
> terrain, where nothing has grown yet when it runs (it is called from {@code PopulateChunkEvent.Pre}). In 1.18's
> terrain the chunk already has its trees then, so a search in a snowy taiga or a grove stopped at spruce leaves;
> the ground of the snowy mountains is snow block, ice or stone of other kinds; and where the ground is above y 100
> the walk started inside the mountain and placed the Frostmaw, or a whole Barakoa village, in solid rock (seed 1234,
> 300 x 300 chunks: 5 Frostmaws, 3 of them at y 101 in rock, against 12 in a 1.12 world).
>
> <p>In a world with 1.18's terrain {@link #findGenHeight} finds the column's ground from the world's top instead,
> looking past leaves, and takes the blocks 1.18's surface rules put there (snow block, ice, packed ice, coarse dirt,
> podzol, gravel, sand, terracotta, and stone of any kind) as ground. Everywhere else it is Mowzie's own method, line
> for line.
>
> <p>Mowzie's shipped ceiling, y 100, is 1.12's surface: its snowy biomes and savannas lie at y 63 to about 100. 1.18
> lifts both: a grove or a snowy taiga beside the mountains sits at y 120 to 170, a savanna plateau at 105 to 160. With
> the ceiling kept, those attempts failed (seed 1234, 300 x 300 chunks: 3 of the 14 Frostmaw spots, 5 of the 22
> Barakoa village spots). In a world with 1.18's terrain the shipped ceiling is therefore the world's top; a ceiling
> set to anything else in Mowzie's config is kept, and ground above it fails the attempt instead of burying the boss.
> The floor (y 50) is kept as set.

### `OtgHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/OtgHooks.java`

> Open Terrain Generator in a world from y -64 to 319 (patch in {@code height.asm.ModCompatPatches.OtgMaterialPatch}).
> OTG's {@code ForgeWorld.getMaterial} answers null for y 256 and up (outside its world), and its own callers do not
> expect a null there: its snow and ice pass ({@code FrozenSurfaceHelper.freezeLiquid}) walks down from a column's
> height map, so anything built above y 255 beside a chunk OTG populates crashed the server. Above 255 it now gets the
> block that is there (air where the chunk is not loaded or above the world).

### `ParasitesHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/ParasitesHooks.java`

> Scape and Run: Parasites 1.9.21 in a world with 1.18's height (patch in {@code height.asm.ModCompatPatches}).
> SRP spawns its mobs with a spawner of its own, {@code SRPWorldEntitySpawner}, whose {@code getRandomChunkPosition}
> is a copy of vanilla's: it draws a spawn attempt's height from 0, so no parasite ever spawned below y 0. It now
> draws from the world's bottom, exactly as the patched vanilla spawner does. SRP 1.10 spawns through
> {@code SRPWorldParasiteSpawner}, whose draw is the same copy (same patch), and rewrote the old spawner's draw and
> searches to start at y 1 ({@link #floor}).

## com.canoestudio.retrofuturelushcave.height.mixin

### `MixinWorldStellarCore`

`src/main/java/com/canoestudio/retrofuturelushcave/height/mixin/MixinWorldStellarCore.java`

> Empty: it only puts {@code World} in front of {@code height.asm.StellarCoreMixinPlugin}, whose postApply does the
> work. Applied only when StellarCore is installed; priority after StellarCore's default 1000.

## com.canoestudio.retrofuturelushcave.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturelushcave/lookfeel/LookAndFeel.java`

> Stream Lf: the look and feel of 1.17 and 1.18, the changes they made beyond their content. Backport Core owns
> every piece only one version can have at a time and shows the newest installed version's. Since Backport Core
> 1.4.7 Core also owns 1.17's and 1.18's own pieces that are not tied to this mod's content (its
> {@code presentation.versions.Look118}: Hide Lightning Flashes, the Autosave Indicator, the clouds at 192, 1.18.1's
> fog, 1.18.2's F3 Block and Chunk rows, the brightness default, the splashes, the title and startup logos, the
> button, check box and Accessibility textures, the multiplayer warning and vanilla's text as 1.18.2 words it), so a
> later backport installed alone still has them. What stays here (assets from {@code tools/lookfeel/generate.py}):
>
> <ul>
>   <li>the declarations that 1.17, 1.18, 1.18.1 and 1.18.2 are installed;</li>
>   <li>1.17's amethyst geode panorama (21w15a) and 1.18's Caves &amp; Cliffs panorama (21w41a), with 1.18.2's
>       panorama overlay (one clear pixel);</li>
>   <li>1.18's menu music (stream Mu's {@code music.MusicContent}).</li>
> </ul>
> The world-loading screen stays 1.16's (Core's table has no revision at 1.17 or 1.18).

## com.canoestudio.retrofuturelushcave.lush

### `AzaleaTree`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/AzaleaTree.java`

> The azalea tree, as 26.3's {@code azalea_tree}: an oak trunk of 4-6 upright logs that steps one way near its
> top and then 2-3 more logs along that way, rooted dirt under it, and loose clouds of leaves (50 tries each,
> within 2 across and 1 up or down) around every log from the fourth and the bend; one leaf in four is
> flowering.

### `BlockAzalea`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockAzalea.java`

> Azalea and flowering azalea: a bush on dirt, farmland or clay, solid enough to stand on (a top half on a
> thin stem). Bone meal grows an azalea tree 45% of the time.

### `BlockAzaleaLeaves`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockAzaleaLeaves.java`

> Azalea leaves and flowering azalea leaves: vanilla leaves (decay near no log, shears) that drop their own
> azalea (5%, Fortune 6.25%, 8.3%, 10%) and sticks (2%, 1-2). Always drawn see-through: 1.12 switches only its
> own two leaf blocks between fancy and fast.

### `BlockBigDripleaf`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockBigDripleaf.java`

> Big dripleaf: a leaf on a stack of stems, on clay, moss, dirt or farmland. An entity standing on the leaf
> makes it unstable; 10 ticks later it tilts part way, 10 ticks after that all the way (nothing can stand on
> it), and 100 ticks later it springs back. A projectile tilts it all the way at once. While it is powered by
> redstone it never tilts. Bone meal adds a stem.
>
> <h2>Noticing who stands on it</h2>
> 1.12 only tells a block about entities inside its space, and an entity on the leaf is above its collision
> box. So the leaf asks for a tick whenever an entity's collision search touches it, and that tick looks for
> someone standing on it. That covers everything that moves, items included.

### `BlockCaveVines`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockCaveVines.java`

> Cave vines: a hanging vine of plant blocks ending in a growing tip, either of which may carry glow berries
> (light 14). Using a vine with berries picks them; bone meal grows berries; shears on the tip stop it growing.
> Climbable.
>
> <h2>The tip's age</h2>
> Current Java gives the tip an age of 0-25: each growth adds one, 25 stops, and a planted vine starts at a
> random age, so vines end at different lengths. 1.12 has 16 metadata values and the tip also needs its
> berries bit, so the age here has 8 steps (0-7) and a growth advances it 7 times in 25: the same expected
> 25 growths from 0, and the same random start.

### `BlockCeilingPlant`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockCeilingPlant.java`

> The two plants that hang from a solid ceiling: hanging roots (replaceable like tall grass; dropped only
> for shears) and the spore blossom (drops itself; green spores drift down from it and hang in the air
> around it, drawn by the client).

### `BlockGlowLichen`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockGlowLichen.java`

> Glow lichen: a thin growth on any of the six faces of its space, each needing a solid face behind it; light
> 7; replaceable; dropped only for shears (one per face); bone meal spreads it to a neighboring face.
>
> <h2>Four blocks, one item</h2>
> Six faces are 64 combinations and 1.12 gives a block 16 metadata values. So there are four blocks that
> differ in whether they have the up and the down face ({@code glow_lichen}, {@code glow_lichen_up},
> {@code glow_lichen_down}, {@code glow_lichen_up_down}), each keeping its four side faces in metadata. No
> tile entity: lichen is on most cave walls. Everything outside this class goes through {@link #of(int)} and
> {@link #faces(IBlockState)}, which speak in one six-bit face mask (bit = {@link EnumFacing#getIndex()}),
> and all four share the item of the first.

### `BlockLushPlant`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockLushPlant.java`

> What every lush plant shares: no collision, cut-out drawing, broken by pistons, and breaking as soon as
> {@link #canStay} stops holding (dropping whatever {@code getDrops} gives).

### `BlockMoss`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockMoss.java`

> Moss block. Bone meal spreads moss over the stone and dirt around it and grows plants on it: the moss
> patch of 1.17 (a 3x3 to 5x5 square without its corners, each edge column 75% of the time, following the
> ground up or down by up to 5; 60% of the new moss gets a plant).

### `BlockPottedAzalea`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockPottedAzalea.java`

> A flower pot holding an azalea or a flowering azalea.
>
> <p>1.12 keeps a pot plant in the pot tile entity and only accepts its own list of plants, so these are
> blocks of their own with no tile entity: {@link LushEvents} swaps an empty vanilla pot for one when an
> azalea is used on it, and using this block gives the azalea back and leaves the vanilla pot.

### `BlockRootedDirt`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockRootedDirt.java`

> Rooted dirt: dirt for plants, bone meal grows hanging roots under it, and a hoe turns it to dirt and pulls
> the roots out ({@link LushEvents}).

### `BlockSmallDripleaf`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockSmallDripleaf.java`

> Small dripleaf: two blocks tall, on clay or moss. Dropped only for shears. Bone meal turns it into a big
> dripleaf 2 to 5 blocks tall, facing the same way.

### `ItemGlowBerries`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/ItemGlowBerries.java`

> Glow berries: food (2 hunger, 0.4 saturation) that plants a cave vine under a solid block or under
> another cave vine. Used anywhere else they are eaten.

### `ItemGlowLichen`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/ItemGlowLichen.java`

> The one glow lichen item for the four glow lichen blocks: puts a face of lichen on the block that was
> clicked, joining lichen already in that space; when that face cannot take it, the nearest face the player
> is looking toward that can.

### `LushCaveGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushCaveGenerator.java`

> Lush caves and glow lichen in newly generated chunks.
>
> <h2>Lush caves</h2>
> Runs when a chunk populates, over the 16x16 columns of its population window, after the caves are carved.
> Every cave air block inside a {@link LushRegions lush region} that has a floor or a ceiling of stone, dirt,
> gravel or sand is dressed, by 1.18's proportions:
> <ul>
>   <li><b>Floors</b>: moss over most of them, 70% of it under moss vegetation (grass, moss carpet, tall grass,
>       azaleas); patches of clay two deep, their middles sunk into pools of water wherever the water is held
>       in on all sides; a dripleaf on one clay block in ten (four big to one small).</li>
>   <li><b>Ceilings</b>: moss over most of them; cave vines under 12% of the moss, up to 20 long, a fifth of
>       their blocks with berries; a spore blossom under 1.5%.</li>
>   <li><b>Azalea trees</b>: 1.18.2's rooted_azalea_tree ({@link #rootedTrees}): 1-2 tries a chunk at a random
>       height, which must land in lush cave air under a ceiling, so most chunks of a lush cave get none. From
>       that ceiling the column is followed up, at most 100 blocks, to the first air on dirt, sand, terracotta
>       or snow with room above. An azalea tree goes there, and rooted dirt runs from it back down to the cave
>       (20 tries a layer within 2 blocks), ending in hanging roots.</li>
> </ul>
> Underground means at least 4 below the column's highest block, so an open ravine floor is not a cave.
>
> <h2>Glow lichen</h2>
> Everywhere underground, lush or not, 1.18.2's placed feature {@code glow_lichen} ({@link #lichen}): 104-157 tries a
> chunk at heights drawn from y -64 to 256, kept at least 13 below the ocean floor, each putting lichen on the
> ceiling or a wall of stone, deepslate, tuff, calcite or dripstone next to that air (or one space over) and half the
> time spreading it once. The Caves &amp; Cliffs world type places its own, the same feature in 1.18's step order.
>
> <p>Nothing is written outside the population window, so no other chunk is ever loaded.

### `LushContent`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushContent.java`

> Stream L: moss and moss carpet, azaleas, their leaves and tree, potted azaleas, rooted dirt, hanging roots,
> the spore blossom, cave vines and glow berries, big and small dripleaf and glow lichen. The caves themselves
> are {@link LushCaveGenerator} over {@link LushRegions}; hoes, flower pots and fuel are {@link LushEvents}.

### `LushEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushEvents.java`

> What the lush blocks need from vanilla things: the hoe on rooted dirt, azaleas into flower pots, projectiles
> on big dripleaves, and azaleas as furnace fuel. Registered only when the stream is on.

### `LushLoot`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushLoot.java`

> 1.17's chest loot for the lush caves' items, as in 1.18.2's tables:
> <ul>
>   <li>mineshaft chests (the chest minecarts): glow berries, weight 15, 3-6, in the pool that rolls 2-4 times (the one
>       with iron ingots, bread and seeds; Forge names it {@code pool1});</li>
>   <li>shipwreck supply chests (Update Aquatic Backport's table, which keeps a weight 7 empty placeholder named
>       {@code minecraft:moss_block} for this): moss blocks, weight 7, 1-4, in place of the placeholder.</li>
> </ul>

### `LushRegions`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushRegions.java`

> Where the lush caves are: the lush tail of {@link CaveRegions}, the regions shared with dripstone caves, axolotl
> spawning and cave music. Dripstone regions are the other tail of the same noise, so the two never overlap.
> Everything in this package asks only these methods; {@link #patch} is this package's own noise.

无类级注释：`Soil`

## com.canoestudio.retrofuturelushcave.lush.client

### `SporeParticles`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/client/SporeParticles.java`

> The spore blossom's two particles, drawn from 1.12's own particle sheet (the falling drip and the smallest
> generic puff) in the green current Java gives them. Client only: reached from the block's display tick.

## com.canoestudio.retrofuturelushcave.music

### `ItemMusicDisc`

`src/main/java/com/canoestudio/retrofuturelushcave/music/ItemMusicDisc.java`

> A 1.18 music disc on 1.12.2's own record item, so the jukebox, the "Now Playing" line, the tooltip, the rare name
> color and the record stat are vanilla's. The description line is {@code item.record.<name>.desc}, as 1.12.2's
> records.
>
> <p>1.18's disc also carries its comparator signal. 1.12.2's jukebox works the signal out from the item id, right
> for vanilla's twelve discs only; the value is kept here, under the name the family's jukebox patch reads, for
> when that patch is shared (see {@code docs/CORE_REQUESTS.md}).

### `MusicChoice`

`src/main/java/com/canoestudio/retrofuturelushcave/music/MusicChoice.java`

> Which music 1.18 asks for where 1.12.2 would play the game music: the last line of 1.18.2's
> {@code Minecraft.getSituationalMusic}, {@code biome.getBackgroundMusic().orElse(Musics.GAME)}.
>
> <p>The choosing logic alone: it reads no game state (the client fills in the situation) and plays nothing
> (Backport Core's music ticker does). No client types, so the self-test checks the rules on a server.

### `MusicContent`

`src/main/java/com/canoestudio/retrofuturelushcave/music/MusicContent.java`

> Stream Mu: the Otherside disc, 1.18's biome music and the tracks 1.18 added to the game and menu music. No
> entity ids, no packets (ids 60-64 are unused; a 1.18 world's biomes come in the terrain's packet 65).
>
> <p>This class is common: the disc, its loot, the sound events and the menu tracks handed to Backport Core. Which
> music plays is {@link MusicChoice}, where the player is {@link MusicRegions}; the client part is
> {@code music.client}.

### `MusicRegions`

`src/main/java/com/canoestudio/retrofuturelushcave/music/MusicRegions.java`

> Which of 1.18's music biomes a position is in: the one question stream Mu asks of the cave regions
> ({@code common/CaveRegions}) and of the 1.18 terrain.
>
> <p>1.12.2 biomes are per column, so a cave biome is not a biome here, and the mountain biomes are the terrain
> stream's. Whoever knows the answer installs a {@link Locator} once, from common code (it names no client type, and
> is asked on the client thread only, with the client's world):
> <pre>{@code
> MusicRegions.setLocator((world, pos) -> CaveRegions.isLush(world, pos) ? MusicRegions.Region.LUSH_CAVES : ...);
> }</pre>
> {@link MusicContent} installs {@link #BIOMES}; until something is installed every position is {@link Region#NONE}.

## com.canoestudio.retrofuturelushcave.music.client

### `GameMusicPack`

`src/main/java/com/canoestudio/retrofuturelushcave/music/client/GameMusicPack.java`

> Adds the tracks 1.18 put in the game music to 1.12.2's own {@code music.game}, only while the switch is on.
> The same kind of pack ({@link #FINGERSPIT}) adds 26.2's tracks to this mod's biome lists while Game Drops
> Backport, which ships them, is installed.
>
> <p>It serves one file, {@code minecraft:sounds.json}, which the game merges with every other pack's: its
> {@code music.game} lists four more sounds and replaces nothing, so 1.12.2's twelve tracks, another mod's and a
> resource pack's all stay. The creative music includes the game music by reference, so it gains them too. The file
> sits outside {@code assets/} (Forge serves all of a mod's {@code assets/}, all the time); the tracks themselves
> are ordinary sound files of this mod.

### `MusicClient`

`src/main/java/com/canoestudio/retrofuturelushcave/music/client/MusicClient.java`

> Client side of stream Mu: 1.18's biome music as Backport Core's "1.18" music step (Core's ticker plays it), and
> the built-in pack that adds 1.18's tracks to the game music.

## com.canoestudio.retrofuturelushcave.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturelushcave/network/NetworkHandler.java`

> The mod's one network channel.
>
> <h2>Packet ids</h2>
> Each stream owns a block of five ids (see {@code docs/PLAN.md}) and registers its packets here, inside
> its own block, so two streams can never pick the same number and merges stay mechanical:
>
> <pre>
>   0-4   common          25-29 lush           50-54 goats
>   5-9   deepslate       30-34 powder snow    55-59 blocks
>   10-14 copper          35-39 candles        60-64 music
>   15-19 amethyst        40-44 glow squid     65-74 terrain
>   20-24 dripstone       45-49 axolotls
> </pre>
>
> <p>The channel name is short because Forge caps channel names at 20 characters, one fewer than the
> mod id.

## com.canoestudio.retrofuturelushcave.ores

### `ModdedOres`

`src/main/java/com/canoestudio/retrofuturelushcave/ores/ModdedOres.java`

> The overworld ores: every block state under an {@code ore*} ore dictionary name, less Nether and End ores. Built on
> first use (world generation runs after post-init, so every mod's names are in), and again after any name is added.
>
> <p>Nether and End ores are those under an {@code oreNether*} or {@code oreEnd*} name, vanilla's quartz ore, and
> blocks whose registry name says nether or end ({@code nether_*}, {@code *_end_*}, {@code endore}...). A block that is
> both (a mod listing its Nether ore under {@code oreCopper} too) counts as Nether or End.
>
> <p>Ores named in {@code deepslate.moddedOresInclude} count too, with no ore dictionary name (the same states that
> get deepslate forms: full blocks of rock, no Nether or End ores).

### `OreHeights`

`src/main/java/com/canoestudio/retrofuturelushcave/ores/OreHeights.java`

> Stream O2: other mods' ores in the lower half of a Caves &amp; Cliffs world, as 1.18 moved vanilla's.
>
> <p>{@code Chunk.populate} calls {@link #generateWorld} instead of Forge's {@code GameRegistry.generateWorld} (the
> height coremod's Chunk patch). In a Caves &amp; Cliffs overworld it runs every mod's {@code IWorldGenerator} as Forge
> does, same order, same random, and while one runs:
> <ul>
>   <li>an ore ({@link ModdedOres}) the generator sets at y 0 to 63 is set at {@code 2y - 64} instead (the World patch's
>       {@code setBlockState} asks {@link #setBlockPos}); 64 and above stay;</li>
>   <li>its stone check ({@code Block.isReplaceableOreGen}, which {@code WorldGenMinable} and most mods' vein code ask;
>       patched to call {@link #isReplaceableOreGen}) is answered at that target height too, where deepslate and tuff
>       count as stone. An ore whose target fails the check is not placed; a non-ore placement still needs the check
>       to pass where it is, at every position the run checked (not only the last), and is never moved;</li>
>   <li>only positions in the four chunks population may write (the chunk and its +x, +z neighbors, vanilla's +8
>       offset) move; anything a generator places beyond them is left as the mod placed it.</li>
> </ul>
> Then, so each block of rock keeps the mod's own density in a band twice as tall, every generator that has placed a
> moved ore runs a second time for the chunk with a random of its own, and from that run only the moved ores are kept:
> everything else it would set, and every entity it would spawn, is dropped. A generator that throws in that second
> run is left out of it from then on (logged once); the first run is Forge's own and throws as it would.
>
> <p>Not moved: Nether and End ores, every non-ore block, generators of this mod family ({@code com.canoestudio}),
> other dimensions, Default and other worlds (Forge's own method runs), and worlds in Cubic Chunks (no coremod).

### `OreVeins`

`src/main/java/com/canoestudio/retrofuturelushcave/ores/OreVeins.java`

> Large ore veins of other mods' metals in a Caves &amp; Cliffs world's 1.18 terrain ({@code height.moddedOreVeins}):
> {@link ModdedVeins} finds the positions in a finished chunk, this places the blocks into the 1.12 chunk. A vein block
> is the metal's first stone ore (its deepslate form where it replaces deepslate), its raw ore block, or granite (upper
> band) or tuff (lower band). Metals come from {@code height.moddedOreVeinMetals}; a metal gets veins only with raw ores
> on and an ore of it in the game ({@link ModdedRawOres}). One per chunk generator; server thread.

## com.canoestudio.retrofuturelushcave.powdersnow

### `BlockPowderSnow`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/BlockPowderSnow.java`

> Powder snow: a block entities fall into.
>
> <h2>Collision (current Java)</h2>
> 1.12 asks a block for its collision boxes with the entity that is moving, so the block can answer per
> entity, as Java's does:
> <ul>
>   <li>an entity that has fallen more than 2.5 blocks lands on a box 0.9 high (and takes no fall
>       damage: {@link #onFallenUpon}), then sinks in;</li>
>   <li>falling blocks, and anything that can walk on powder snow ({@link Freezing#canWalkOn}) while it is
>       above the block and not sneaking, get the full cube;</li>
>   <li>everything else gets nothing.</li>
> </ul>
>
> <h2>Sinking</h2>
> Java multiplies an entity's movement inside the block by (0.9, 1.5, 0.9) and clears its velocity each
> tick. 1.12 has that only for cobwebs, with their numbers, so here the velocity is reset after each move
> to the value that gives Java's sinking speed on the next one ({@link #stick}).

### `BlockPowderSnowCauldron`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/BlockPowderSnowCauldron.java`

> A cauldron holding powder snow, one to three levels. Snowfall makes one from an empty cauldron and fills
> it ({@link PowderSnowEvents}); a powder snow bucket fills any cauldron; an empty bucket takes a full one.
> It drops the vanilla cauldron and turns back into it when emptied.

### `Freezing`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/Freezing.java`

> Powder snow and the entities in it. Freezing itself is Backport Core's freeze ticks (Core 1.5.0, {@code freeze.FreezeTicks}:
> the counter, the damage, the slowdown, the frost overlay and the shaking of a frozen mob, shared with the family):
> powder snow holds an entity each tick it touches it ({@link #markInSnow}, {@code FreezeTicks.markInFreezingBlock}),
> which is 1.17's {@code isInPowderSnow} and the freeze tick it adds. What stays here is powder snow's own:
>
> <ul>
>   <li>whether powder snow touched an entity this tick ({@link #inSnow}), for parrots, climbing and skeletons;</li>
>   <li>climbing out of it as up a ladder, and the climb-on-top goal of mobs that walk on it;</li>
>   <li>skeletons turning into strays ({@link StrayConversion}) and their shaking while they do, sent to watchers
>       ({@link PacketFreeze}).</li>
> </ul>
>
> <h2>Where the state lives</h2>
> In the compound {@value #TAG} of the entity's Forge data: {@code Seen} (the world time powder snow last touched it),
> for skeletons {@code SnowTime} and {@code Convert}, and {@code Sent}/{@code Flags} for the shaking. The compound exists
> only while one of them matters, and an entity that never met powder snow is never given Forge data. A freeze count
> saved by 1.1.7 and older ({@code Ticks} here) is not read: such an entity thaws.

### `ItemPowderSnowBucket`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/ItemPowderSnowBucket.java`

> Powder snow bucket: places powder snow as a block item does (against the clicked face, not where a
> liquid would go) and leaves an empty bucket.
>
> <p>It is not an {@code ItemBlock}: powder snow has no item of its own, and an {@code ItemBlock} would make
> this bucket "the block's item" for Silk Touch and for every mod that asks.

### `PacketFreeze`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/PacketFreeze.java`

> Server to client, packet id 30: an entity's freeze ticks and whether it is freezing or shaking. Sent when
> either changes, not every tick: the client counts the ticks itself in between.

### `PowderSnowContent`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/PowderSnowContent.java`

> Stream Ps: powder snow, its bucket and cauldron. Freezing is {@link Freezing}, everything event-driven
> {@link PowderSnowEvents}, the patches {@link PowderSnowGenerator}.

### `PowderSnowGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/PowderSnowGenerator.java`

> Patches of powder snow in snowy high ground.
>
> <p>1.18 puts powder snow in its groves and snowy slopes, as noise-shaped patches of the surface a few
> blocks deep, level with the ground. 1.12's terrain has neither biome, so a patch goes wherever the ground
> is under snow, cold enough to snow at its height, and at or above {@code patchMinY}: the snowy tops of
> mountains and hills, not the flat snowfields.
>
> <p>A patch is a rough disc 2 to 4 blocks across its radius, three deep in the middle and one at the rim.
> It replaces the snow layer and the ground under it, so its top is flush with the ground around it.
> It stays inside the four chunks that are loaded while a chunk is populated.

### `StrayConversion`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/StrayConversion.java`

> Skeletons turning into strays (current Java): 140 ticks in powder snow start it, 300 ticks of shaking
> finish it, and once started it finishes wherever the skeleton goes. Only the plain skeleton converts, not
> wither skeletons or another mod's.

无类级注释：`PowderSnowEvents`

## com.canoestudio.retrofuturelushcave.powdersnow.client

### `PowderSnowClient`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/client/PowderSnowClient.java`

> Powder snow on the client: the white fog with the camera inside the block, and skeletons turning into strays
> shaking (the frost overlay and frozen mobs shaking are Backport Core's). Registered from {@code ClientSetup} only when
> the stream is on.

## com.canoestudio.retrofuturelushcave.spawning

### `LocalMobCap`

`src/main/java/com/canoestudio/retrofuturelushcave/spawning/LocalMobCap.java`

> 1.18's local mob cap, {@code LocalMobCapCalculator} of 1.18.2: besides the world's cap, every player has a cap of
> their own for each mob category, the category's number (70 monsters, 10 animals, 15 ambient, 5 water creatures).
> A mob counts toward the cap of each player within 128 blocks (horizontally) of its chunk's center, and a chunk is
> spawned in only while one of the players within 128 blocks of its center has room in that category. A chunk with
> no player that close is not spawned in at all. Spectators neither count nor are counted for.
>
> <p>As in 1.18.2's {@code NaturalSpawner}, the counts are taken when a tick's spawning starts (here: the first spawn
> list the tick asks for), from the loaded mobs that the world's own cap counts (1.12.2's {@code countEntities(type,
> true)}: not persistent), and every mob that joins the world in that tick is added. Each chunk is decided once per
> category and tick, before its groups are spawned, so a group already started finishes, as in 1.18.2.
>
> <p>1.12.2's {@code WorldEntitySpawner} asks {@code WorldServer.getSpawnListEntryForTypeAt} and {@code
> canCreatureTypeSpawnHere} for what may spawn at a place, and both fire Forge's {@code PotentialSpawns}; a chunk
> whose players are all full gets an empty list, so nothing spawns there. The world's own cap, the spawn heights
> (the extended-height patch of {@code WorldEntitySpawner}) and everything else of the spawner stay as they are.

### `SnowSpawns`

`src/main/java/com/canoestudio/retrofuturelushcave/spawning/SnowSpawns.java`

> Where rabbits and wolves spawn, 1.18.2's {@code Rabbit.checkRabbitSpawnRules} and {@code Wolf.checkWolfSpawnRules}:
> on a block of the {@code rabbits_spawnable_on} tag (grass block, snow, snow block, sand: not red sand) or the {@code
> wolves_spawnable_on} tag (grass block, snow, snow block), with a light level above 8. 1.12.2 takes grass blocks
> only, as every animal does ({@code EntityAnimal.getCanSpawnHere}).
>
> <p>On a grass block nothing changes: 1.12.2's own test runs. On the other blocks the spawn is allowed when 1.12.2's
> test would allow it on grass (light above 8, the block below lets the mob spawn, nothing in the way); otherwise the
> event is left alone, so chunk generation's animals, which skip the test, are not turned away. Natural spawning and
> spawners both ask, as in 1.18.2.

### `SpawnLight`

`src/main/java/com/canoestudio/retrofuturelushcave/spawning/SpawnLight.java`

> 1.18's light rule for monster spawning, {@code Monster.isDarkEnoughToSpawn} of 1.18.2:
> <ol>
>   <li>no spawn if the sky light is above {@code rand(32)} (as 1.12.2);</li>
>   <li>no spawn if the block light is above 0 (new);</li>
>   <li>no spawn if the raw brightness, with the sky darkened by 10 in a thunderstorm, is above {@code rand(8)}
>       (as 1.12.2, without its look at the neighbors of slabs and stairs).</li>
> </ol>
> 1.18.2 has no per-dimension values yet (those came in 1.19), so the rule is the same in every dimension. It applies
> to natural spawns and to spawners alike, as in 1.18.2's {@code BaseSpawner}, which checks the mob's spawn rules.
>
> <p>It replaces 1.12.2's {@code EntityMob.isValidLightLevel} for every mob that keeps it: an {@link EntityMob}
> whose class and superclasses override neither {@code isValidLightLevel} nor {@code getCanSpawnHere} (husks and
> strays, which only add a sky check, are taken too). Blazes, silverfish, endermites, guardians, zombie pigmen and
> modded mobs with spawn rules of their own keep theirs. With Wild Update Backport's Nether light setting on, the
> Nether is Wild Update's (1.19.3's values) and this leaves it alone.

### `SquidSpawns`

`src/main/java/com/canoestudio/retrofuturelushcave/spawning/SquidSpawns.java`

> Where squid spawn, 1.18's {@code WaterAnimal.checkSurfaceWaterAnimalSpawnRules}: from 13 below sea level up to sea
> level (y 50 to 63), with water below and a water block above. 1.12.2's squid take y 46 to 62 and look at nothing
> else. Glow squid have their own rule (dark water below y 30, {@code glowsquid}); Update Aquatic Backport's fish and
> dolphins are that mod's. Natural spawning and spawners both ask, as in 1.18.2.

## com.canoestudio.retrofuturelushcave.terrain

### `BiomeMap`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/BiomeMap.java`

> 1.18's biomes as 1.12 biomes: what a column's biome array holds (mob spawning, grass and water colors, rain and snow)
> and what the biome provider answers before a chunk exists (1.12 structures, the spawn point).
>
> <p>A biome one of the family's backports registers under the 1.18 name (they register 1.13+ biomes under their
> modern names) is taken first; otherwise the closest 1.12 biome below. The 1.18 mountain biomes map to 1.12's
> mountains (goats spawn there), the warm oceans to the ocean. Other mods' biomes are not matched by name (Biomes O'
> Plenty's grove is a temperate forest, not 1.18's snowy grove): {@link ModdedBiomes} places them by climate, and
> {@link #biome(int, int, int)} answers with them where they take a 1.18 biome's place.

### `ChunkBiomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ChunkBiomes.java`

> 1.18's biomes in three dimensions, for a world with 1.18 terrain: lush caves and dripstone caves lie under other
> biomes, and 1.12 keeps one biome per column. Each loaded chunk's stored biomes (1.18's 4x4x4 quarts, y -64 to 319)
> are kept here: from the pipeline for a chunk just generated, from the noise for one loaded from disk (they are a
> pure function of the seed and the position). {@link #biome} is 1.18's {@code BiomeManager.getBiome} over them, the
> biome 1.18's mob spawner reads at a spawn position.
>
> <p>{@link #spawns} gives the spawn list for a position: 1.18's lists for the two cave biomes (no animals; bats;
> glow squid; the common monsters, drowned in dripstone caves; tropical fish where a mod adds a water ambient group),
> resolved against the mobs installed, unless a mod registers a 1.12 biome under the cave biome's 1.18 name (then
> its lists); any other biome's 1.12 lists.
>
> <p>Server thread.

### `ClientBiomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ClientBiomes.java`

> A client's copy of 1.18's biomes in three dimensions, in a world with 1.18 terrain: each chunk's stored biomes as
> the server sends them ({@link PacketChunkBiomes}, after the chunk itself), and 1.18's zoom over them. This is what
> 1.18's client reads at the camera ({@code Level.getBiome}: BiomeManager over the chunks' biomes from the chunk
> packet), for the biome music.
>
> <p>Common code, no client types; the client thread only (the packet handler schedules onto it).

### `DappledForest`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/DappledForest.java`

> 26.3's dappled forest's vegetal step in the 1.18 terrain ({@link Editions#GAME_DROPS}): Game Drops Backport's
> {@code PoplarFeatures.vegetation} (its poplars, fallen poplars and spruces, brown mushrooms, red shrubs and grass),
> called by name at population, where it has its world. It draws its positions in the square offset by 8 that 1.12
> populates and checks the biome at each, so it runs for a chunk whose square has the dappled forest's biome in it.
> The rest of the biome's features (ores, lakes, springs, glow lichen) are the terrain core's, by 26.3's list.

### `DynamicTreesGate`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/DynamicTreesGate.java`

> Dynamic Trees grows its own trees in a 1.12 world and cancels 1.12's TREE and BIG_SHROOM decoration (and CACTUS,
> unless {@code vanillaCactusWorldGen}) in every biome its biome database says to. The 1.18 terrain places its trees
> itself, so each 1.18 tree (huge mushroom, cactus patch) asks Backport Core the same question for the biome its own
> biome filter read where it lands ({@link DynamicTrees#replacesTrees}, the 1.18 biome as the 1.12 biome the world
> stores for it) and steps aside where Dynamic Trees grows its own; Dynamic Trees' world generator then grows its
> trees there, each by the biome at its own spot. Asked per tree, not per chunk: a chunk across a biome border has
> both kinds of biome, and a chunk-wide answer put the 1.18 trees beside Dynamic Trees' on one side of the border or
> left the other side bare.
>
> <p>Per chunk ({@link #allows}), only the cactus patches 1.21.5's spring plants place (Tricky Trials) are asked, by
> the biome at the middle of the chunk's decoration square, as 1.12.2 decorates.
>
> <p>Asked directly, not through the decoration event: the 1.18 trees are placed while a chunk is generated, before it
> is in the world, and other mods generate in that event (Biomes O' Plenty places its trees in it, which reads the
> world, asks for the chunk being generated, and recurses until the stack overflows).

### `FluidUpdates`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/FluidUpdates.java`

> What 1.18.2 does to a generated chunk when it starts ticking, in a 1.12 world with 1.18 terrain: the fluid ticks
> its features scheduled (springs, the fluids beside a geode's crack: delay 0) and its post-processing
> ({@code LevelChunk.postProcessGeneration}: the aquifer fluids the noise and carvers marked tick, other marked blocks
> take their shape from their neighbors). Without this a spring in a cave wall stayed a still source.
>
> <p>1.18 runs both once the 3x3 chunks around are complete (ChunkMap.prepareTickingChunk); here, at the end of the
> world tick after the chunk and its eight neighbors are loaded and the four populations that write into it are
> done. The positions ({@link Marks} entries, from the generator) wait with the chunk: in memory while it is loaded,
> in its NBT when it is saved before that.
>
> <p><b>Openings made by population.</b> 1.18 marks every aquifer fluid with the flag, exposed or not, and its
> structures are placed during decoration, before the chunk ticks, so a structure that opens a marked fluid lets it
> flow. The generator keeps only the marked fluids that are exposed when the chunk is finished, before 1.12's
> population. So every block 1.12's population sets ({@code Chunk.populate}: the structures' pieces, other mods'
> {@code IWorldGenerator}s, the family's structures placed through Backport Core) is seen here
> ({@link #populationWrite}, called by {@code Chunk.setBlockState} while Forge's {@code Chunk.populating} is set): a
> block that does not stop motion is an opening, and the fluid source above it or beside it, if the generator has not
> placed its updates yet, the population has not set it, and the aquifer flagged its position, gets the same update
> as a marked one. The flag is a function of the position ({@link FluidMarks#flagged}), so nothing else is kept.
> Every population that writes next to a chunk's fluids runs before that chunk is ready (the 1.12 population of a
> chunk writes 8 to 23 blocks from its corner, and a chunk waits for the four whose window covers it, which reach 8
> blocks past each side), so the openings are all known when the updates run.
>
> <p>Per position, as 1.18:
> <ul>
>   <li>a still or flowing liquid gets its tick now: a still one is first made the flowing block, as 1.12's
>       BlockStaticLiquid.updateLiquid does, then BlockDynamicLiquid.updateTick runs on the flowing state, which
>       spreads a source down and to the sides as FlowingFluid.tick does (every block it places ticks in turn) and
>       leaves the source still (no mixing check on the source itself, as 1.18's tick has none);</li>
>   <li>water kept in a block (Backport Core's waterlogging, at every height: Fluidlogged API with Core's section
>       store keeps y below 0 and above 255) gets the same tick, which Fluidlogged API runs on the kept water;</li>
>   <li>post-processing of any other block: a plant that cannot stay goes without a drop (1.18's updateShape gives
>       air), anything else gets a neighbor update (sand and gravel over a lake fall, glow lichen loses faces
>       without support).</li>
> </ul>

### `HeldStore`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/HeldStore.java`

> The pipeline's {@link Pipeline.Store} for a world: the chunks held ahead of the explored area that decoration has
> written into, in region files of their own ({@code <world>/retrofuturelushcave_terrain/r.x.z.mca}, deflated as
> 1.12's are), plus the one piece of decoration state that is not a chunk's ({@code state.dat}: glow lichen's
> direction order). With them a world stopped and started again decorates the chunks beyond its explored area as one
> that never stopped.
>
> <p>Writes go to one writer thread (deflating 230 KB takes a few milliseconds); a load of a chunk still waiting to
> be written gets the waiting bytes. A chunk that settles (nothing reads it again) gets a one-byte entry in place of
> its data, so the sectors are used again and the files stay about the size of the area held at once.
>
> <p>Crashes: the pipeline's decoration journal ({@link Journal}, in {@code journal/}) is written ahead of everything
> that depends on it: an entry waits for the record its chunk carries, and the game's save of a chunk waits for the
> journal ({@link #beforeChunkSave}). A world save closes a journal segment ({@link #checkpoint}); a segment is
> deleted once the entries of that save are written and every chunk that settled during it is in the game's region
> files (until then only the records give such a chunk back). After a crash {@link #recover} replays what is left.
> A settled chunk's entry is forgotten only once the game has the chunk.

### `ModDecoration`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModDecoration.java`

> Other mods' world generation that hangs on 1.12's decoration, in a world with 1.18 terrain.
>
> <p>The 1.18 features replace 1.12's biome decorator and population features, so their Forge events never fired
> and what other mods do in them never ran: Quark's stone revamp (marble, limestone, jasper, slate and its granite,
> diorite and andesite clusters) and underground biomes run in the decorator's DIRT ore event, its varied dungeons in
> the DUNGEON population event. {@link #populate} fires the events of 1.12's population that the 1.18 terrain has a
> counterpart for, in 1.12's order, once per chunk, from the generator's populate (the chunk and its neighbors are in
> the world, as in a Default world):
> <ul>
>   <li>{@code PopulateChunkEvent.Populate} DUNGEON (1.18 places its own monster rooms; the 1.12 dungeon is not
>       placed whatever the answer);</li>
>   <li>{@code DecorateBiomeEvent.Pre}, {@code OreGenEvent.Pre}, {@code OreGenEvent.GenerateMinable} DIRT (1.18
>       places its own dirt, so the answer is not used), {@code OreGenEvent.Post}, {@code DecorateBiomeEvent.Post},
>       at the chunk's corner as BiomeDecorator gives them, with the biome's decorator at that chunk.</li>
> </ul>
> Not fired: the other ore types (a mod that denies one to place its own would place it beside 1.18's ores) and
> {@code DecorateBiomeEvent.Decorate} (Biomes O' Plenty grows its trees in TREE, beside the 1.18 trees; see
> {@link DynamicTreesGate}). The events get a random of their own, seeded from the chunk, so the animals that follow
> are the same with or without the mods that draw from it.
>
> <p>In a chunk another mod's biome holds ({@link ModdedBiomes}), the biome's own {@code decorate} runs instead of these
> events ({@link #decorateModded}).
>
> <p>Quark's stone revamp denies 1.12's granite, diorite and andesite in a Default world and places its own clusters
> instead; {@link #quarkStones} asks it the same question, and the 1.18 granite, diorite and andesite blobs step
> aside where it says, so they do not generate twice.

### `ModdedBiomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModdedBiomes.java`

> Other mods' overworld biomes in the 1.18 terrain, placed the way Biomes O' Plenty places its own from 1.18 on:
> through TerraBlender's regions. 1.17's layered noise ({@link RegionLayer}) puts each quart column in a region drawn
> by weight (vanilla's 10, Biomes O' Plenty's 13 and its rare one's 2, TerraBlender's and Biomes O' Plenty's defaults,
> region size 3); each region has its own climate parameter list, searched with the 1.18 terrain's own climate, so
> its biomes follow 1.18's climate noise as 1.18's own do.
> <ul>
>   <li>Biomes O' Plenty's regions are its 1.18.2 tables ({@link BopRegionBuilder}) over the 1.12 biomes by name;
>       a 1.18 name 1.12 never had takes a 1.12 biome with no 1.18 slot, by host matching, else falls back as
>       Biomes O' Plenty does.</li>
>   <li>Every other mod's biomes (Forge's {@code BiomeManager} lists: Defiled Lands, Traverse) share one more region,
>       vanilla's parameter list with them in the slots of the 1.18 biomes they fit.</li>
> </ul>
> Where a region names a 1.18 biome, the 1.18 terrain's own answer stands (TerraBlender's deferred placeholder), so
> the family's newer biomes, the cave biomes and vanilla's own layout are kept. A column a modded biome holds gets
> its biome (spawns, colors, weather), its top and filler blocks and its decoration. With no such mod the world is
> exactly 1.18's.
>
> <p>Immutable once built; any thread (each thread has its own sampler and layer).

### `ModernBiomeProvider`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernBiomeProvider.java`

> The 1.12 biome provider of a Caves &amp; Cliffs world: 1.18.2's biome source, read at each column's surface (the
> noise's preliminary surface level, as 1.18 structures read it), mapped to 1.12 biomes ({@link BiomeMap}). It answers
> for places no chunk exists yet: 1.12 structures' biome checks, the spawn search, other mods. Generated chunks keep
> their own column biomes (the zoomed biome at each column's top block), which {@code World.getBiome} reads first.
>
> <p>Thread safe: every thread gets its own biome source over the shared noise and climate.

### `ModernFeatures`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernFeatures.java`

> Other backports' placed features in the 1.18 terrain: Tricky Trials' 1.21.5 spring plants (its stream 15,
> {@code docs/CORE_REQUESTS.md} #11 there), so that with Tricky Trials installed the newest version's plants grow
> here too. Without it nothing here runs and decoration is exactly 1.18.2's.
>
> <p>Tricky Trials' features take a {@link World}, and the terrain core decorates held chunks before they are in the
> world, so the core leaves requests ({@link Marks} kinds from {@link Marks#REQUEST}) where they belong and this
> runs them once the chunk and its eight neighbors are in the world ({@link FluidUpdates}, which keeps them with the
> chunk across saves):
> <ul>
>   <li>The tree selectors get 1.21.5's entries at Tricky Trials' chances ({@code FallenTrees.SELECTORS}; the
>       forest's {@code trees_birch_and_oak} is 1.21.5's {@code trees_birch_and_oak_leaf_litter}). A fallen tree the
>       selector picks is a {@link Marks#FALLEN} request ({@code FallenTrees.place}); a forest or dark forest tree,
>       once it stands, a {@link Marks#LITTER} request for its leaf litter ({@code FallenTrees.leafLitter}).</li>
>   <li>The cactus patches are left out of the core's decoration (its tree gate's CACTUS) and placed here as 1.21.5's,
>       flowers included ({@code FloraFeatures.place(..., "patch_cactus_desert" / "patch_cactus_decorated")}).</li>
>   <li>The rest of the vegetal step's new patches (bush, firefly bush, dry grass, wildflowers, leaf litter), after the
>       chunk's trees: one {@link Marks#VEGETATION} request per chunk. Vanilla decorates the union of the biomes'
>       features, each filtered by the biome at its position, so every patch of every 1.18 biome the chunk's surface
>       has is placed once, in 1.21.5's order (Tricky Trials' per-biome lists merged); for a chunk of one biome that
>       is {@code FloraFeatures.vegetation} itself.</li>
> </ul>
> Positions are drawn as 1.21.5 draws them from the chunk corner, with a random of the world seed and the chunk.
> Tricky Trials' own 1.12.2 path ({@code FloraGen}, on {@code DecorateBiomeEvent.Post}, which {@link ModDecoration}
> fires for other mods) is skipped in these chunks, so nothing grows twice.

### `ModernGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernGenerator.java`

> The chunk generator of a Caves &amp; Cliffs world: 1.18.2's overworld from y -64 to 319, from the terrain core.
>
> <ul>
>   <li>{@link #generateChunk}: the {@link Pipeline} finishes the chunk (noise fill, biomes, surface and carvers on
>       worker threads ahead of need; then the placed features of every chunk around it, in 1.18's step order), and
>       its blocks go straight into the chunk's 24 sections ({@code height.HeightLayout} slots). The column biomes
>       are 1.18's at each column's top block, as 1.12 biomes ({@link BiomeMap}). 1.12's structures get their
>       starts from 1.18's structure sets ({@link ModernStructures}).</li>
>   <li>{@link #populate}: what 1.12 still does after the terrain: the structures' pieces, and the animals of
>       world generation. No 1.12 lakes, dungeons, ores, trees or snow: the 1.18 features did all that. Other
>       mods' world generators run after it as in any world; this mod's own 1.17 ones step aside
>       ({@link ModernTerrain#owns}).</li>
> </ul>

### `ModernLocate`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernLocate.java`

> {@code /locate biome} in the 1.18 terrain, through Backport Core's biome search: every biome as 26.x's
> {@code findClosestBiome3d} finds it, the noise biome ({@code getNoiseBiome}) at each quart the search asks, so the
> meadow, the grove, the slopes and peaks, the cave biomes and the newer editions' biomes are found where the 1.18
> terrain has them; where another mod's biome takes a 1.18 biome's place ({@link ModdedBiomes}), that biome.
>
> <p>The ids come from one table, {@link Biomes}: the ones registered with Core are {@link Biomes#name} of every
> overworld biome, and the sampler answers {@link Biomes#name} of the noise biome, so the two cannot drift apart. The
> saved world cannot be asked instead: it holds 1.12 biomes ({@link BiomeMap}: a meadow is saved as plains, a grove
> as a cold taiga). Each search gets its own {@link BiomeSource}, so it shares no cache with the world's generator
> threads.</p>

### `ModernStructures`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernStructures.java`

> 1.12's own structures where 1.18.2 puts them: each generator's start check asks the terrain core's
> {@link Structures} (1.18.2's structure sets: placement, the structure chosen and its own start checks, so a start
> is where Chunkbase shows one), and its pieces stay 1.12's. {@code /locate} and explorer maps search the same starts.
>
> <p>What 1.12 has no pieces for (pillager outposts, buried treasure, ruined portals, shipwrecks, ocean ruins) is not
> generated here; the family's backports place their own.

### `ModernTerrain`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernTerrain.java`

> Which worlds get 1.18 terrain, and what their biome provider and chunk generator share.
>
> <p>A Caves &amp; Cliffs overworld (extended height) created with this generator gets it for good: the choice is
> saved in the world ({@code data/retrofuturelushcave_terrain.dat}). One created before it existed (its chunks
> are 1.12 terrain with stone below 0) keeps that terrain, so no seam runs through it.

### `Nests`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/Nests.java`

> The bees of a bee nest 1.18's trees put down (BeehiveDecorator), in the nest a backport registers under
> {@code bee_nest} (Buzzy Bees Backport's). Without one the nest is air ({@link StateMap}).
>
> <p>Vanilla stores 2 or 3 bees, each a compound holding only the bee's entity id, {@code random.nextInt(599)}
> ticks into its stay and not carrying nectar (600 ticks' minimum stay): {@code BeehiveBlockEntity.storeBee}'s
> format, which the backport's hive reads. The terrain core draws those numbers from the feature's random as
> vanilla does and keeps its own sequence, but does not hand them over; these come from a random seeded by the
> nest's position (vanilla's nest position itself is not reproducible, see the core's Trees).

### `PacketChunkBiomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/PacketChunkBiomes.java`

> Server to client, packet id 65, after each chunk packet of a world with 1.18 terrain: the chunk's stored 1.18
> biomes (1.18's chunk packet carries them in each section), with the world's zoom seed (the seed's SHA-256, which
> 1.18 sends in its login packet; never the seed). The client keeps them in {@link ClientBiomes}.
>
> <p>The 1,536 quarts go as runs (a biome id and a count), usually a few dozen bytes.

### `SectionWriter`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/SectionWriter.java`

> Fills a 1.12 section from a finished chunk's codes the fast way: each distinct state goes into the section's
> palette once (through vanilla's own {@code set}, so palette growth and resizing are vanilla's), then every block's
> palette index is written straight into the section's bit array, and the section's block and tick counts are set
> once. The result is the same section {@code ExtendedBlockStorage.set} block by block would give, at a fraction of
> the cost (that path looks each state up in the palette and recounts per block).
>
> <p>If the fields cannot be reached (another mod replaced the classes), it falls back to vanilla's {@code set}.
> One per generator; server thread.

### `StateMap`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/StateMap.java`

> The terrain core's block codes (each a 1.18.2 block state, {@link BlockCodes#state}) as 1.12 block states.
>
> <p>Resolved once per code, the first time it is asked for: a table of the vanilla 1.18 blocks whose 1.12 name or
> variant differs, else a block registered under the 1.18 name (this mod's first, then {@code minecraft}, then any
> other mod's: the family's backports register 1.13+ blocks under their modern names). Properties with the same name
> on the 1.12 block are copied over; the rest are dropped. {@code waterlogged=true} becomes a flag: the water is
> placed through Backport Core's waterlogging once the chunk is in the world. A state nothing resolves becomes air (a
> plant, a fluid plant) or water (a waterlogged one), logged once.
>
> <p>Codes are registered by the core's feature classes as they are initialized; {@link #state} resolves new ones as
> they appear, so the table grows with the core. Not thread safe: one instance per generator, used on one thread.

### `StructureBeards`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/StructureBeards.java`

> 1.18's terrain adaptation around structures ({@code adapt_noise}: villages, pillager outposts, strongholds), for
> the pipeline's fills: before a chunk's fill is queued, the structure starts that can reach it are laid out (1.12
> lays out a start when the chunks around it are generated, and builds it when they are populated; laying it out
> first changes nothing, as every start comes from its own seed) and their pieces given to
> {@link Beardifier#forChunk}, in 1.18's order: by structure, each structure's starts in the order a chunk lists its
> references, each start's pieces in its own order.
>
> <ul>
>   <li>Villages: 1.12's houses, lamps and wells as 1.18's rigid jigsaw pieces (beard), their ground at the level
>       {@link ModernStructures.Village} set them on; roads follow the ground (1.18's terrain-matching pieces have
>       no beard of their own).</li>
>   <li>Strongholds: every piece buried (1.18's StrongholdPiece noise effect).</li>
>   <li>Other mods' structures registered with Backport Core's {@link TerrainAdaptation} (Village &amp; Pillage's
>       outposts; 1.19's ancient cities, beard_box), after these.</li>
> </ul>
>
> <p>Where a backport builds the villages instead (Village &amp; Pillage's 1.14 villages, through Backport Core's
> {@code StructureGenerators}), 1.12's are neither laid out nor adapted to: the backport's registered village kind
> takes their place at the front of the order.

### `UpgradeTerrain`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/UpgradeTerrain.java`

> An upgraded world's chunks for the 1.18 pipeline ({@link Pipeline.Upgrades}): which are old and still to upgrade,
> the blending data of the old ones near each chunk, and the old blocks the 1.18 features read from y 0 up.
> Server thread only.

### `WorldOptions`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/WorldOptions.java`

> A Caves &amp; Cliffs world's own terrain settings, kept in its generator options string (level.dat's
> {@code generatorOptions}: the Customize screen writes it on Create World, a server takes it from server.properties'
> {@code generator-settings}). Empty, or a world made before these settings, means Normal with the config's modded
> biome settings.
>
> <p>The string is either a preset name alone ({@code normal}, {@code large_biomes}, {@code amplified}) or JSON:
> <pre>
> {"preset":"large_biomes","moddedShare":75,"regionSize":4,"excludedMods":["traverse"]}
> </pre>
> Every key is optional. {@code preset} is the vanilla noise settings (seeds match vanilla's world of that type);
> {@code moddedShare} the percent of the world in other mods' biome regions (0 to 100; absent: the config's region
> weights); {@code regionSize} TerraBlender's region size, 2 to 6 (absent: the config's); {@code excludedMods} mods
> whose biomes stay out of this world, on top of the config's list. Unknown keys are ignored, so a newer version's
> string still loads.

## com.canoestudio.retrofuturelushcave.terrain.core

### `Beardifier`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Beardifier.java`

> 1.18.2's Beardifier: the terrain adaptation around structure pieces, added to the final density of every block
> (NoiseChunk: cacheAllInCell(add(final_density, beardifier))). Pieces bury themselves (strongholds) or get a
> beard of ground under them and air over them (every other piece of a structure with adapt_noise); jigsaw
> junctions get a lighter beard.
>
> <p>Build one per chunk with {@link #forChunk}, from the pieces of every structure start that adapts noise and
> touches the chunk, in the order vanilla's StructureFeatureManager.startsForFeature lists the starts and each
> start lists its pieces (the sum is in that order, and floating-point addition is only commutative two terms at
> a time). It keeps vanilla's filter: pieces within 12 blocks of the chunk, and of a jigsaw piece only rigid ones,
> plus its junctions within 12.
>
> <p>Every contribution is exactly 0.0 outside a box around its piece or junction ({@link #touches}), so where no
> box reaches a noise cell the fill keeps its whole-cell shortcuts.
>
> <p>{@link #BEARD_BOX} is 1.19's {@code beard_box} (ancient cities, through Backport Core's terrain adaptation): air
> through the whole of the piece's box above its ground and ground under it, falling off past the box's sides, top
> and bottom. It and its pieces' junctions use 1.19.2's kernel (the gaussian alone, as a float, times the slope in
> double); the rest keep 1.18.2's.

### `Biomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Biomes.java`

> 1.18.2's biomes as int ids: the index in Biomes.java's declaration order (net.minecraft.world.level.biome.Biomes),
> which is also the order the oracle writes. Only the overworld's 54 (ids 1-53 and the void) come out of the
> overworld biome source; the nether and end ids are listed so the table is the whole vanilla list.

### `BiomeSource`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BiomeSource.java`

> 1.18.2's overworld MultiNoiseBiomeSource.getNoiseBiome(quartX, quartY, quartZ, sampler) on the noise router's
> climate functions (Climate.Sampler: temperature, vegetation, continents, erosion, depth, ridges at the quart's
> block corner, each cast to float and quantized). Answers from a cold search; see Climate on ties.
>
> Climate columns are kept by quart position, direct-mapped 128x128 like ColumnCache, so neighboring chunks and
> the surface's look-ups around a chunk reuse them. One instance per thread.

### `BiomeZoom`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BiomeZoom.java`

> BiomeManager.getBiome over a BiomeSource's stored biomes: the block-scale biome at a position, as 1.18's F3 screen,
> mob spawning and the client's colors see it. The same zoom as Decorator.zoomedBiome and SurfaceBuilder's. Used by
> the 1.12 chunk generator for each column's 1.12 biome (the biome at the column's top block). One per thread, with
> that thread's BiomeSource.

### `Blending`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Blending.java`

> 1.18.2's terrain blending between old chunks (made before the world was upgraded to y -64..319) and the chunks the
> 1.18 generator makes next to them: {@code Blender} and {@code BlendingData}, with no Minecraft classes.
>
> <p>An old chunk's {@link Data} holds, along the edges that face new chunks, the height of its terrain, a density
> column read from its blocks and its biome. A new chunk's {@link Blender} reads the data of the old chunks within
> seven chunks: its column offset and factor move toward the old heights ({@link Blender#blendOffsetAndFactor}),
> its density toward the old densities right at the border ({@link Blender#blendDensity}), its biomes toward the old
> ones ({@link Blender#blendBiome}), and its carvers stay four blocks clear of the old chunks ({@link CarveMask}).
> Arithmetic as Mojang's, in the same order; the one difference is the order the inverse-distance sums visit the old
> chunks (Mojang's is its hash map's).

### `BlockCodes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BlockCodes.java`

> The block codes of the terrain core's chunk arrays (one char, 16 bits, per block), each one 1.18.2 block state.
> 0-9 come out of ChunkFiller (the noise fill), 10-33 out of SurfaceBuilder, 34 on out of the features. The older
> oracle dumps (fill, surface, carvers) use VanillaWorld's byte codes, the same numbers 0-33; the feature dumps
> name every state (STATES: the block's path, then its properties sorted by name, as VanillaFeatureDump writes
> them) and the checks map names to codes. Keep this list and docs/TERRAIN_CORE.md in step.

### `BopRegionBuilder`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BopRegionBuilder.java`

> Biomes O' Plenty 1.18.2's overworld regions (its "common" and "rare" TerraBlender regions): 1.18's
> OverworldBiomeBuilder slots (the same temperature, humidity, continentalness, erosion and weirdness cells) with
> Biomes O' Plenty's biome tables in vanilla's places. A Biomes O' Plenty biome that is not there falls back the
> way Biomes O' Plenty's own BiomeUtil.biomeOrFallback does, to the next biome named for that slot and in the end to
> vanilla's.
>
> <p>Biomes O' Plenty biomes are named by their 1.18 names and resolved through {@link Resolver}; vanilla ones are
> 1.18 ids ({@link Biomes}). The rare region is the common one with its middle biomes replaced by the rare table's
> (muskeg, ominous woods, mystic grove, fungal jungle) where it names one. Underground biomes (spider nest, glowing
> grotto) are left out: 1.12 has none.

### `Carvers`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Carvers.java`

> 1.18.2's overworld carvers (NoiseBasedChunkGenerator.applyCarvers, GenerationStep.Carving.AIR): CAVE,
> CAVE_EXTRA_UNDERGROUND and CANYON with data/worldgen/Carvers' configurations, started from every chunk within 8
> of the one being carved. Runs in place on a chunk after SurfaceBuilder, and needs nothing of its neighbors'
> blocks: carving only ever writes the chunk being carved.
>
> <p>Every overworld biome lists the same three carvers in the same order (BiomeDefaultFeatures
> .addDefaultCarversAndLakes from OverworldBiomes.globalOverworldGeneration; the oracle checks it), so the start
> chunk's carver biome never changes the result and is not looked up.
>
> <p>A carver's path (its tunnels, rooms, every radius and step) depends only on the start chunk and the world
> seed; the chunk being carved only cuts tunnels short (canReach) and clips ellipsoids to itself. So each start
> chunk's paths are recorded once and replayed for every chunk that can see them, in vanilla's order: start
> chunk by start chunk, carver by carver, cave by cave, room before its tunnels, a branching tunnel's two branches
> where it branches. canReach is tested where vanilla tests it, and ellipsoids are clipped as vanilla clips them;
> a tunnel whose recorded ellipsoids (its branches' included) all miss the chunk's bounds is skipped, which
> changes nothing because carveEllipsoid returns without effect for each of them.
>
> One instance per thread.

### `Caves`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Caves.java`

> Lava lakes (MiscOverworldPlacements LAKE_LAVA_UNDERGROUND / LAKE_LAVA_SURFACE, Feature.LAKE) and monster rooms
> (CavePlacements MONSTER_ROOM / MONSTER_ROOM_DEEP, MonsterRoomFeature) as 1.18.2 places them.

### `CaveSettings`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/CaveSettings.java`

> The cave settings the 1.18 terrain reads (docs/CAVE_WEIGHTS.md): per carver a chance multiplier and a start y
> range, per noise cave kind a y range it may open in (or none). An immutable snapshot; {@link #VANILLA} is 1.18.2's
> numbers, and with it every result is vanilla's to the block. The game side sets {@link #current()} from the config.

### `ChunkFiller`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ChunkFiller.java`

> 1.18.2's noise fill for one chunk (NoiseBasedChunkGenerator.doFill with NoiseChunk, the aquifer and the ore
> veinifier): stone, air, water, lava and ore veins from y -64 to 319, before surface rules, carvers and features.
>
> One instance per thread; it keeps its scratch arrays between chunks.

### `Climate`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Climate.java`

> 1.18.2's overworld biome parameters (OverworldBiomeBuilder) and the search Climate.RTree does over them, plus
> an exact shortcut for the search. With {@link Editions}, the newer versions' parameters: 1.19's mangrove swamp and
> deep dark, 1.20's cherry grove (checked against the oracles by tools/terrain/NewerBiomeCheck).
>
> <p>Parameters are quantized longs (Climate.quantizeCoord: (long) (value * 10000.0F)) in Mojang's order:
> temperature, humidity, continentalness, erosion, depth, weirdness, offset.
>
> <p><b>Ties.</b> Vanilla's search starts from the thread's previous answer (RTree.lastResult, a ThreadLocal) and
> keeps it when another leaf is exactly as close, so where two biomes tie (a climate value exactly on a shared
> border, about one quart in a few thousand) vanilla's answer depends on what that worker thread looked up before.
> That is not reproducible, not even by vanilla itself, so this class always answers as vanilla does from a cold
> start (no previous result): the closest leaf, ties going to the leaf the tree's depth-first order reaches
> first. The oracle dumps vanilla the same way (it clears lastResult before every query).
>
> <p>Immutable after construction and safe to share between threads.

### `ClimateWeights`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ClimateWeights.java`

> The family's biome weights (Backport Core's {@code biomes.weights}) in the 1.18 terrain. The climate places every
> biome in a box of climate space; a weight moves the borders of its biome's boxes, TerraBlender-style, so the biome
> grows into or gives way to its neighbors along the climate, and its patches stay where the seed puts them, only
> larger or smaller.
>
> <p>Each leaf of the climate competes by its distance to the target less its biome's margin (a signed distance in
> the five climate parameters other than depth). A margin above 0 lets the biome win up to that far outside its
> boxes; below 0 it loses that far inside them. A surface biome only takes from or gives to biomes of its own
> {@link #category}: land never spreads onto ocean, river or shore, and an ocean only into other oceans. An
> underground biome (lush, dripstone and sulfur caves, the deep dark, ice caves) grows or shrinks its box the same
> way, its depth range unchanged. Weight 0 turns a biome off: its neighbors fill its place, as they would without it.
>
> <p>The margin is found per biome so that its share of the world is its weight-1 share times the weight
> ({@link #create}), measured on the world's own climate: 16384 columns 256 blocks apart, 16384 blocks each way from
> 0, 0 (for underground biomes seven heights each). The climate's large-scale noise differs from seed to seed, so a
> world's own sample is what makes a weight of 3 come out about three times as much in that world.
> A weight asking for more than the biome's category can give stops at the most it can take. With every weight 1 the
> climate is built without any of this, so worlds stay exactly as before.

### `ColumnCache`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ColumnCache.java`

> The per-column (2D) values of the noise router, kept by quart position (4x4 blocks), which is the resolution
> Mojang's flat caches sample them at. They depend only on the seed and the position, so a value computed for
> one chunk is reused by its neighbors. Direct-mapped: 128x128 quarts (512x512 blocks). One instance per thread.

### `Decorator`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Decorator.java`

> 1.18.2's decoration (ChunkGenerator.applyBiomeDecoration) for one chunk on its 3x3 Region, after every chunk of
> the region has been filled, surfaced and carved (and decorated already where its turn came first: features
> write into neighbors, so the order chunks are decorated in matters, in vanilla as here).
>
> <p>The loop is vanilla's: a WorldgenRandom over Xoroshiro (XoroRandom), setDecorationSeed(world seed, chunk
> min x, min z); per step, the union over every biome stored in the 3x3 chunks of that biome's features for the
> step, as indices into the step's global order (FeatureTables.STEPS, BiomeSource.featuresPerStep), sorted; each
> placed with setFeatureSeed(decoration seed, index, step) through its placement modifiers, in the order vanilla's
> lazy streams run them (each position goes all the way through the remaining modifiers and the feature before
> the next one is drawn). Structure pieces, which vanilla places first in each step, are not here yet.
>
> <p>Features not ported yet are skipped. A subset decorates exactly as vanilla does with the rest disabled (each
> feature's random is its own), which is how the checks test each stream; {@link #only} restricts to one.
>
> One instance per thread.

### `Dripstone`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Dripstone.java`

> Dripstone caves' features as 1.18.2 places them: large dripstone (LargeDripstoneFeature), dripstone clusters
> (DripstoneClusterFeature) and pointed dripstone (a SimpleRandomSelector over two inline placed
> PointedDripstoneFeatures), with DripstoneUtils and Column.scan.

### `Editions`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Editions.java`

> Which newer vanilla versions' overworld additions a world's 1.18 terrain has: flags, 0 for exactly 1.18.2.
>
> <p>The terrain shape is the same in 1.18.2, 1.19 and 1.20 (one exception below); what they add is biomes, and
> the biomes' features take their places in FeatureSorter's per-step order. Each addition comes with the backport
> that has its blocks, so a world gets it only when that backport is installed when the world is made:
> <ul>
>   <li>{@link #WILD}: 1.19's mangrove swamp and deep dark (Wild Update Backport): OverworldBiomeBuilder's 1.19
>       lines, the 1.19 surface rules (mud, the mangrove swamp's water), and 1.19's aquifers (none in the deep dark's
>       region; a level at or below y -10 that comes from the surface gets lava the way a deep one does).</li>
>   <li>{@link #CHERRY}: 1.20's cherry grove (Trails &amp; Tales Backport), in PLATEAU_BIOMES_VARIANT. The aquifers
>       are 1.20's (the same as 1.19's).</li>
>   <li>{@link #PALE}: 1.21.4's pale garden (Tricky Trials Backport, with its pale garden biome registered), in
>       PLATEAU_BIOMES_VARIANT where the dark forest was. Its feature tables are 1.21.4's for every biome (which
>       drop seagrass_simple and list ore_diamond_medium), the aquifers mark fluids for updates by 1.21.4's rule
>       (ChunkFiller.Aquifer#flagged1214), and the RTree and aquifer sampling are 1.20's.</li>
>   <li>{@link #SPRING}, always with PALE: 1.21.5 to 1.21.11 moved the pale garden into PLATEAU_BIOMES[2][4], so it
>       takes the dark forest's slot at both weirdness signs; the tables are 1.21.11's (FeatureTables12111). The
>       default with Tricky Trials Backport (the newest version installed wins); the setting
>       height.paleGarden1214 gives 1.21.4's instead. The rest is PALE's: 1.21.11's terrain changes (the aquifer's
>       sampling above the surface, the preliminary surface level, the carvers' trigonometry) are not here.</li>
>   <li>{@link #GAME_DROPS}: 26.2's sulfur caves and 26.3's dappled forest (Game Drops Backport, with both biomes
>       registered): the sulfur caves in OverworldBiomeBuilder.addUndergroundBiomes (after the lush caves) and their
>       bands in the surface rules before deepslate (26.3's material rules), the dappled forest in
>       MIDDLE_BIOMES_VARIANT[1][0] with coarse dirt on its grass where small_patch is above 1.2. The RTree and
>       aquifer sampling are 1.20's, the aquifer marks and the spawn search 1.21.4's (as with PALE); the feature
>       tables stay the other editions' (the two biomes' lists are 26.3's, filtered to those tables' names; their
>       own features are Game Drops' at population). With all the others, the biomes are 26.3's.</li>
>   <li>{@link #DEEP_FREEZE}, always with GAME_DROPS: 26.4's ice caves (Game Drops Backport 1.1.0, with its ice caves
>       biome registered): last in addUndergroundBiomes (after the deep dark), with 26.4's humidity -1..0.7 on the
>       dripstone and sulfur caves; Climate.Parameter.distance's 26.4 rule (a value at a range's max is 1 away, so
>       every range is half open); the ice caves' bands (calcite and packed ice up the 3D ice_cave_gradient) after the
>       sulfur caves' in the surface rules. With all the others, the biomes are 26.4's.</li>
> </ul>
> With WILD and CHERRY, the tables are 1.20.1's; with WILD alone 1.19.2's; with CHERRY alone 1.20.1's without the
> mangrove swamp's and the deep dark's features (and 1.18.2's swamp line in the biome builder). With PALE they are
> 1.21.4's over the biomes the editions have. Oracles: tools/terrain/oracle-newer.

### `FeatureTables`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FeatureTables.java`

> 1.18.2's placed features per decoration step, generated by tools/terrain/make_feature_tables.py from the
> oracle's feature_tables.txt (VanillaFeatureDump). Do not edit by hand.

### `FeatureTables12111`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FeatureTables12111.java`

> 1.21.11's placed features per decoration step ({@link Editions#SPRING}), generated by
> tools/terrain/make_1214_feature_tables.py from the Oracle12111 table (tools/terrain/oracle-newer): FeatureSorter over
> the biome source's biomes for each edition combination with the pale garden, and every overworld biome's list
> (1.21.4 drops seagrass_simple from the oceans and adds ore_diamond_medium everywhere; 1.21.5's spring features are
> placed outside the core, so they are skipped with their indexes kept). Do not edit by hand.

### `FeatureTables1214`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FeatureTables1214.java`

> 1.21.4's placed features per decoration step ({@link Editions#PALE}), generated by
> tools/terrain/make_1214_feature_tables.py from the Oracle1214 table (tools/terrain/oracle-newer): FeatureSorter over
> the biome source's biomes for each edition combination with the pale garden, and every overworld biome's list
> (1.21.4 drops seagrass_simple from the oceans and adds ore_diamond_medium everywhere; 1.21.5's spring features are
> placed outside the core, so they are skipped with their indexes kept). Do not edit by hand.

### `FluidMarks`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FluidMarks.java`

> The post-processing marks 1.18.2's noise fill and carvers leave on aquifer fluids, for a finished chunk.
>
> <p>NoiseBasedChunkGenerator.doFill and WorldCarver.carveBlock mark a fluid block for post-processing when the
> aquifer's {@code shouldScheduleFluidUpdate()} is true after deciding it. For every answer that is a fluid that flag
> is one thing: the similarity of the two nearest aquifer centers is at least FLOWING_UPDATE_SIMULARITY
> (similarity(10 * 10, 12 * 12)), i.e. their squared distances differ by at most 44 (from d1 &gt; 0 on every path that
> returns a fluid sets it true; d1 &lt;= 0 sets it to d1 &gt;= that threshold). Below y -54 the global lava answers
> first, with the flag false. So the mark is a function of the position alone and is found after the fact.
>
> <p>A mark matters only where the fluid can move when the chunk starts ticking (FlowingFluid.tick of a source
> spreads down and to the sides). A source whose side and lower neighbors are its own fluid or block motion does
> nothing, so only exposed fluids are looked at: the flag is computed for those few (the marks vanilla leaves on
> the rest change nothing).
>
> <p>1.21.4 ({@link Editions#PALE}) marks less: only where near aquifer centers hold different fluid statuses
> (ChunkFiller.Aquifer#flagged1214), still a function of the position alone.

### `Fossils`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Fossils.java`

> Fossils (CavePlacements FOSSIL_UPPER / FOSSIL_LOWER, CaveFeatures FOSSIL_COAL / FOSSIL_DIAMONDS) as 1.18.2 places
> them: FossilFeature with its two structure templates (FossilTables), StructurePlaceSettings with a random rotation
> and the feature's random (so BlockRotProcessor draws from it, one nextFloat per template block), and
> StructureTemplate.placeInWorld: every block of a template goes through the processors before any is placed, so
> ProtectedBlockProcessor reads the world as it stood before that template.

### `FossilTables`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FossilTables.java`

> 1.18.2's fossil templates (structures/fossil), generated by tools/terrain/make_fossil_tables.py. Do not edit
> by hand. Per template (FossilFeatureConfiguration order: spine_1..4, skull_1..4; COAL[i] is the _coal overlay):
> the size, then per block x, y, z and its state, in StructureTemplate.loadPalette's order.

### `ImprovedNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ImprovedNoise.java`

> 1.18's ImprovedNoise (one Perlin octave). Same arithmetic in the same order, so results are bit-identical;
> what differs is how the work is laid out (a doubled permutation table, gradients by switch).

### `Journal`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Journal.java`

> The decoration journal ({@link Pipeline#setLog}): one record per {@link Pipeline#finish} that decorated or
> finished a chunk. A crash loses the held chunks' state in memory; the records since the last world save, replayed
> onto the held chunks as they were then ({@link Pipeline#replay}), give it back exactly.
>
> <p>Records are packed ({@link #pack}) and written by a thread of the journal's own, in the order handed over; a
> record counts as written once the operating system has it (unbuffered writes: a killed JVM loses nothing written).
> What must not reach the disk before a record waits for it ({@link #await}): the game's save of the chunk the record
> finished, and the held-chunk store's entries carrying its number. So whatever is on disk after a kill, the journal
> holds every record it depends on.
>
> <p>Files {@code j.<n>.log} in a directory of their own, one segment per world save ({@link #rotate}); a record is
> its length, its CRC-32 and its bytes, in one write (a kill leaves at most the last record cut short, which
> {@link #read} stops at). Plain Java; {@link #append}, {@link #rotate} and {@link #deleteBelow} from one thread.

### `LegacyCaves`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/LegacyCaves.java`

> 1.18's caves cut into a chunk of 1.12 terrain (docs/CAVE_OVERRIDE.md): the noise caves, the carvers and the
> aquifer, from the same seed and noise as the 1.18 terrain, so they line up with it below y 0 in a hybrid world.
>
> <p>The chunk comes in {@link Pipeline}'s layout (index (x * 16 + z) * HEIGHT + y - MIN_Y), with the 1.12 primer's
> blocks as block codes at y 0..255, BEDROCK below and AIR above. Codes 1.18's carvers do not know (another mod's
> blocks) are passed as BEDROCK, so nothing carves them.
>
> <p>1.18 decides between "near the surface" (entrances only) and "underground" (cheese, spaghetti, noodles) from
> the sloped cheese, the terrain's own density. 1.12 terrain has none, so each block's comes from its column's 1.12
> height: initial_density with the offset that puts depth 0 at that height, and a fixed factor.
>
> <p>Original water, lava and ice never change, and nothing next to them is carved, 1.12's rule (MapGenCaves and
> MapGenRavine skip a tunnel segment beside water): oceans, rivers and lakes never drain into caves. Not even a block
> the aquifer would fill with the same fluid: that water would carry the lake on into the cave's air beyond it.
> Across the chunk's sides the same rule holds against the neighbor chunks the caller knows ({@code outside}): their
> water, lava and ice as they stand.
>
> One instance per thread.

### `LegacyRandom`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/LegacyRandom.java`

> java.util.Random's 48-bit LCG and its methods, bit for bit, without the synchronization: what 1.18.2's
> LegacyRandomSource and a WorldgenRandom over it compute (WorldgenRandom extends Random and only overrides next),
> plus WorldgenRandom's seeding helpers.

### `LushCaves`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/LushCaves.java`

> Lush caves' vegetation (CavePlacements / CaveFeatures: lush_caves_ceiling_vegetation, cave_vines, lush_caves_clay,
> lush_caves_vegetation, spore_blossom, classic_vines_cave_feature) and glow lichen (every overworld biome) as 1.18.2
> places them. rooted_azalea_tree waits for the tree features.

### `Marks`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Marks.java`

> One chunk's positions that 1.18.2 updates once the chunk is in the world, recorded while it is generated (no block
> changes):
> <ul>
>   <li>{@link #TICK}: a fluid tick scheduled with delay 0 ({@code WorldGenLevel.scheduleTick(pos, fluid, 0)}:
>       SpringFeature after placing its fluid, GeodeFeature at the fluids next to a crack it opens);</li>
>   <li>{@link #POST}: {@code ChunkAccess.markPosForPostprocessing}, which {@code LevelChunk.postProcessGeneration}
>       answers when the chunk starts ticking: the fluid there ticks, any other block takes its shape from its
>       neighbors. Marked by the noise fill and the carvers (aquifer fluids with {@code shouldScheduleFluidUpdate},
>       see {@link FluidMarks}), {@code WorldGenRegion.setBlock} of a block with {@code hasPostProcess} (small
>       mushrooms, magma: {@link BlockCodes#F_POST}), {@code Feature.markAboveForPostProcessing} (lakes, disks) and
>       glow lichen.</li>
> </ul>
> Kinds from {@link #REQUEST} on are not 1.18.2's: they ask the game to place a newer version's feature at the
> position once the chunk is in the world (another backport's code, which needs a World: the generator's
> {@code terrain.ModernFeatures}). Only a generator given those features ({@link Decorator#modernTrees}) makes them,
> so a world without them has none.
>
> <p>Each entry is an int: kind &lt;&lt; 20 | (y + 64) &lt;&lt; 8 | x &lt;&lt; 4 | z (chunk-local x and z).

### `Misc`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Misc.java`

> Springs (MiscOverworldPlacements / Features SPRING_WATER, SPRING_LAVA, SPRING_LAVA_FROZEN), disks (DISK_SAND,
> DISK_CLAY, DISK_GRAVEL: Feature.DISK, DiskReplaceFeature over BaseDiskFeature) and underwater magma
> (CavePlacements / CaveFeatures UNDERWATER_MAGMA) as 1.18.2 places them.

### `ModdedVeins`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ModdedVeins.java`

> Large ore veins for other mods' metals, made as 1.18's OreVeinifier makes copper and iron veins (a toggle noise whose
> sign picks the band, two ridged noises for the ribbon, a gap noise, 70% of the ribbon solid, 2% raw ore blocks
> among the ores, granite or tuff filler), from noises and a positional random of their own. Nothing here is
> vanilla's: the noises are keyed by {@code retrofuturelushcave:} names, so they share no state with vanilla's and
> vanilla's veins, which the noise fill makes, are untouched.
>
> <p>It runs on a finished chunk ({@link #find}) and only reports positions: a modded vein block goes where the
> finished chunk has plain stone or deepslate, so vanilla's veins, ore blobs, caves and features stay exactly where
> they are. The caller places the blocks.
>
> <p>Bands, as vanilla's: the toggle's positive side is the upper band (y 0 to 50, granite filler, like copper), the
> negative side the lower band (y -60 to -8, tuff filler, like iron). Which of a band's metals a vein is comes from a
> slow 2D selector noise, cut into equal shares. The frequency moves the toggle threshold so that the veins fill
> {@code frequency} times the volume vanilla's veins fill (1: the same, 0.4 strength as vanilla).
>
> <p>One instance per thread; it keeps its scratch arrays between chunks.

### `ModernNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ModernNoise.java`

> 26.x's NormalNoise (with its default normalization) for the two noises only 26.x's surface rules ask
> ({@link Editions#GAME_DROPS}): small_patch (the dappled forest's coarse dirt) and sulfur_cave_gradient (the sulfur
> caves' bands). 26.x rebuilt the noise library: each octave's amplitude comes from the noise's base amplitude and a
> normalization over the octaves' expected deviation, and the Perlin samples are float. The seeding is 1.18's (two
> positional forks of the noise's random, each octave by "octave_" + index), so the lattices are the same as
> {@link ImprovedNoise}'s; the arithmetic below is 26.3's PerlinNoise.get and NoiseStack.get, float for float.

### `NewerFeatureTables`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/NewerFeatureTables.java`

> The newer versions' placed features per decoration step ({@link Editions}), generated by
> tools/terrain/make_newer_feature_tables.py from the oracles Oracle119 and Oracle120 (tools/terrain/oracle-newer).
> FeatureSorter over the biome source's biomes; 1.18.2's biomes keep 1.18.2's features in every one (the oracles
> say so: tools/terrain/compare_newer.py), so only the order and the new biomes are here. Do not edit by hand.

### `Ores`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Ores.java`

> The overworld's Feature.ORE placed features, from data/worldgen/placement/OrePlacements and
> features/OreFeatures: commonOrePlacement (count, in square, height, biome), rareOrePlacement (rarity, in square,
> height, biome), orePlacement with a uniform count (ore_gold_lower). Heights are VerticalAnchors resolved for the
> overworld (bottom -64, top 319, aboveBottom(n) -64 + n); triangle() is a trapezoid with plateau 0.

### `OverworldNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/OverworldNoise.java`

> 1.18.2's overworld noise router (NoiseRouterData.overworldWithNewCaves, any {@link Presets preset}), written out as plain
> code instead of a tree of density function objects. Every method computes what Mojang's function computes at
> one position, with the same floating-point operations in the same order.
>
> Immutable after construction and safe to share between threads.

### `PaleGarden`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/PaleGarden.java`

> 1.21.4's pale garden features ({@link Editions#PALE}), as vanilla 1.21.4 places them, draw for draw:
> <ul>
>   <li>pale_garden_vegetation: 16 tries of pale_oak_creaking_checked (0.1) or pale_oak_checked, both
>       wouldSurvive(pale oak sapling). The tree is 1.21.4's TreeFeature with DarkOakTrunkPlacer(6, 2, 1),
>       DarkOakFoliagePlacer(0, 0), ThreeLayersFeatureSize(1, 1, 0, 1, 2), ignoring vines, decorated by
>       PaleMossDecorator(0.15, 0.4, 0.8) and, for the creaking one, CreakingHeartDecorator(1.0); 1.21.4's
>       validTreePos (air or #replaceable_by_trees), waterlogged leaves and box-limited updateLeaves.</li>
>   <li>pale_moss_patch: VegetationPatchFeature (pale moss over #moss_replaceable, radius 2-4, 0.3 vegetation:
>       pale moss carpet 25, short grass 25, tall grass 10). A carpet goes in by MossyCarpetBlock.placeAt, whose
>       topper draws from the WorldGenRegion's own random ({@link #begin}).</li>
>   <li>pale_garden_flowers and flower_pale_garden: closed eyeblossom patches (96 tries over 7/3, and one).</li>
> </ul>
> Its own class rather than Trees' and Vegetation's 1.18.2 code, which these do not share: the 1.21.4 tree
> differs from 1.18.2's TreeFeature in validTreePos, the leaves and updateLeaves.

### `PerlinSimplexNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/PerlinSimplexNoise.java`

> 1.18.2's PerlinSimplexNoise (2D only) for a contiguous octave list firstOctave..0, seeded the way Biome's static
> noises are: new WorldgenRandom(new LegacyRandomSource(seed)), which draws exactly like java.util.Random.

### `Pipeline`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Pipeline.java`

> The whole 1.18 overworld for a chunk generator that asks for one finished chunk at a time (1.12's), with no
> Minecraft classes: fill, biomes, surface and carvers on a pool of worker threads, ahead of need; decoration on the
> asking thread, in the order chunks are asked for.
>
> <p>Decoration of a chunk writes into the 3x3 chunks around it and reads the 5x5 ({@link Region}). So a chunk is
> finished (no later decoration can change it) once the 3x3 around it is decorated, which needs the 7x7 around it
> filled. {@link #finish} does exactly that and hands back the chunk; each chunk is filled once and decorated once.
> Vanilla 1.18 decorates in whatever order its chunk system reaches chunks, so features that cross a chunk border
> depend on that order there too; here it is the order 1.12 asks for chunks.
>
> <p>Held chunks ({@link Proto}) are dropped once nothing can read them again (finished, and every chunk within two
> decorated: "settled"); a settled chunk is never decorated again. Beyond a memory cap the least recently used ones
> go first: with a {@link Store} a dropped chunk that decoration has written into is kept there and comes back as it
> was, so the cap changes nothing; without one it is filled again when asked for (what decoration had written into
> it is lost). {@link #saveHeld} writes every such chunk still held to the store, so a world stopped and started
> again decorates the chunks beyond its explored area exactly as one that never stopped.
>
> <p>A crash between two world saves: with a {@link Log}, every {@link #finish} that decorated or finished a chunk
> hands a record of it (each decoration's writes and marks, in order) to the journal before handing the chunk back,
> and the game writes no chunk before the journal has every record so far ({@link Journal#await}), so the game can
> never have a chunk on disk whose neighbors' share of its features is not on disk too. Each held chunk
> keeps the number of the last record that changed it ({@code lsn}, saved with it); {@link #replay} applies, after a
> crash, every record newer than a chunk's to the chunk as the store has it (or as the noise gives it), which puts
> back every held chunk as it was at the last record. The store forgets a chunk that settled only once the game has
> it on disk ({@link Store#released}).
>
> <p>Structure terrain adaptation: a {@link BeardSource} gives each chunk's beardifier (the structure pieces near
> it) when the chunk is first asked for, on the asking thread, before its fill is queued.
>
> <p>{@link #finish}, {@link #prefetch} and {@link #saveHeld} are for one thread (1.12's server thread); the pool is
> internal.

### `Presets`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Presets.java`

> The overworld's vanilla noise settings presets (1.18.2's NoiseGeneratorSettings.OVERWORLD, LARGE_BIOMES and
> AMPLIFIED, the same in every newer version the editions cover).
> <ul>
>   <li>{@link #LARGE_BIOMES}: the temperature, vegetation, continentalness and erosion noises are the "_large" ones
>       (their own seeds, from the noise's name, and a first octave 2 lower: everything 4 times wider). Ridges, the
>       shift and every cave noise are Normal's.</li>
>   <li>{@link #AMPLIFIED}: TerrainShaper.overworld(true) (positive offsets doubled, factors through
>       1.25 - 6.25 / (f + 5), jaggedness doubled; only the splines' constants are transformed), the top slide
>       starting at the very top instead of 64 blocks below it, and a bottom slide toward 0.4 instead of 0.1171875.</li>
> </ul>
> Surface rules, carvers, features and structures are the same in all three.

### `Region`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Region.java`

> The chunks a chunk's decoration reads and writes: WorldGenRegion at FEATURES writes one chunk out (the 3x3) and
> reads further; the features ported read at most two out (large dripstone: radius 9 plus its wind drift), so this
> holds the 5x5. Holds each chunk's blocks (ChunkFiller's layout) and its
> OCEAN_FLOOR_WG and WORLD_SURFACE_WG heightmaps as they stood after carving: from LIQUID_CARVERS on, setBlockState updates only the
> POST_FEATURES heightmaps, so the worldgen ones stay at that snapshot through decoration.
>
> <p>It also keeps each chunk's POST_FEATURES heightmaps (WORLD_SURFACE, OCEAN_FLOOR, MOTION_BLOCKING,
> MOTION_BLOCKING_NO_LEAVES) as ProtoChunk.setBlockState does: every {@link #set} runs Heightmap.update for the
> four; section writes ({@link #setRaw}, BulkSectionAccess) move none. Vanilla primes them from the blocks when a
> chunk is first decorated, read or written at FEATURES. Every setBlock keeps them exact (update only rescans when
> the top block stops matching) and no section write changes a block's heightmap predicates (ores replace rock
> with rock), so priming them once after carving ({@link #primeHeightmaps}) gives vanilla's number at every read.
>
> <p>Light: during FEATURES no chunk within one of the chunk being decorated has been lit (LIGHT needs all its
> neighbors at FEATURES), so vanilla's light engine answers block light 0 and sky light 15 everywhere a feature
> asks (unlit columns have no data layers: BlockLightSectionStorage gives 0, SkyLightSectionStorage 15), and
> WorldGenRegion's sky darkening is 0. {@link #blockLight} and {@link #rawBrightness} are those answers.
>
> Fill it with {@link #set} before Decorator.decorate; the arrays are written in place.

### `RegionLayer`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/RegionLayer.java`

> Which biome region a quart column is in, as TerraBlender (1.18.2, the version Biomes O' Plenty 1.18.2 places its
> biomes through) decides it: 1.17's layered noise (LCG contexts, cached areas). A region drawn by weight at 1:256
> quart scale, then one fuzzy zoom (context 2000), three normal zooms (2001-2003) and {@code regionSize} more
> (1001...; TerraBlender's overworld_region_size, 3 by default). Region 0 is vanilla's.
>
> <p>Not thread safe: the contexts and caches are mutable, as 1.17's are. One per thread.

### `RegionTree`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/RegionTree.java`

> A biome region's own climate parameter list and the search over it: 1.18.2's Climate.RTree (10 children per node,
> built and searched as {@link Climate} builds and searches the overworld's), over leaves whose values are ints: a
> 1.18 biome id (0 and up) or another mod's biome (-1 - its index). TerraBlender gives each region such a tree.
>
> <p>Immutable once built; any thread.

### `Rules`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Rules.java`

> Which version's code the 1.18.2 features run (Decorator.rules): the newest one a family backport installed brings.
> The features and their order stay the world's (Editions: 1.18.2's, or 1.19.2's and 1.20.1's with the newer
> biomes); what changes is how the newer versions place the same features. The changes, by version (Mojang's code
> compared release to release; checked against vanilla dumps, tools/terrain/oracle-newer):
> <ul>
>   <li>{@link #V119} (1.19.2, Wild Update Backport): the disks test for source water in their placement and only
>       disk_sand turns to sandstone, over the air block (1.18's DiskReplaceFeature did it for any falling block, over
>       cave air too); ice_patch looks one block below the heightmap, filtering on the snow block and then the biome
>       there; trees grow through seagrass; leaves grown into source water are waterlogged; glow lichen spreads in a
>       fresh shuffle of the directions (1.18.2 shuffled one process-global array).</li>
>   <li>{@link #V120} (1.20.1, Trails &amp; Tales Backport): TreeFeature.updateLeaves keeps to the tree's box and can
>       leave a leaf one further than its distance (Trees.updateLeaves120); geodes take an exact inverse square
>       root.</li>
>   <li>{@link #V121} (1.21.11, Tricky Trials Backport): bee nests shuffle with the tree's random, huge mushrooms
>       replace only #replaceable_by_mushrooms, dark oak branches put their leaves on the branch, Mth.sin and cos of
>       a double, trees grow through small flowers, trees_mangrove without its survival filter, underwater magma
>       only between fully occluding faces, disks mark only the top of a run for post-processing. Not checked against
>       vanilla (docs/streams/generator.md, Not done).</li>
> </ul>
> Everything else between the versions (codecs, RandomSource, Material's removal, the shuffles' helpers) places the
> same blocks for the blocks the core has.

### `SpawnSearch`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/SpawnSearch.java`

> 1.18.2's spawn point search on the climate ({@code Climate.SpawnFinder}, which {@code MinecraftServer.setInitialSpawn}
> starts from): the block x, z nearest 0, 0 whose climate best fits {@code OverworldBiomeBuilder.spawnTarget}, inland
> and away from the rivers' weirdness band. The world spawn is then the first spawnable block of the chunk holding
> it, or of the chunks spiralling out from it (done on the real chunks, by the caller).
>
> <p>With {@link Editions#PALE} the fitness is 1.21.4's: the climate's fit times 2048 squared plus the squared
> distance (1.18.2 adds a distance penalty that grows with the fourth power). With {@link Editions#DEEP_FREEZE} the
> climate's fit takes 26.4's Climate.Parameter.distance (a value at a range's max is 1 away) over its five parameters.

### `Spline`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Spline.java`

> 1.18's CubicSpline over the terrain shaper's point: continents, erosion, ridges (peaks and valleys), weirdness.
> Float arithmetic in Mojang's order.

### `Structures`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Structures.java`

> 1.18.2's overworld structure placement: which chunks start which structure (ChunkGenerator.createStructures with
> data/worldgen/StructureSets), for a seed, as vanilla decides it before any piece is placed.
>
> <p>A structure set's placement names the candidate chunks (RandomSpreadStructurePlacement: one per spacing x
> spacing cell; ConcentricRingsStructurePlacement: strongholds' 128 ring positions, each moved to a nearby biome
> that can hold one). At a candidate, createStructures tries the set's structures (more than one: a weighted draw,
> dropping each that fails) and each structure's own start check decides: the biome at the start position (the
> chunk middle at the surface, or the jigsaw start piece's center, the ruined portal's chosen height, ...), heights
> at corners (pyramids, temples, mansions), a probability (mineshafts, buried treasure), the biomes around
> (monuments), no village nearby (outposts). Every check here is the vanilla one with its own random draws; the
> jigsaw start templates' and ruined portals' boxes come from vanilla's template files (StructureTables).
>
> <p>Heights are the noise fill's base column (getBaseHeight: WORLD_SURFACE_WG or OCEAN_FLOOR_WG), biomes the
> biome source's answer at a quart (cold search, see Climate). Pieces themselves are not built here.
>
> One instance per thread.

### `StructureTables`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/StructureTables.java`

> 1.18.2 data the structure placement needs, generated by tools/terrain/make_structure_tables.py from the
> oracle's structure_tables.txt (VanillaStructureDump, read from vanilla's registries, biome tags and template
> files). Do not edit by hand.

### `SurfaceBuilder`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/SurfaceBuilder.java`

> 1.18.2's overworld surface: SurfaceSystem.buildSurface with the rules of SurfaceRuleData.overworld() (bedrock
> floor, the preliminary-surface rules, the deepslate gradient) written out as plain code, plus the eroded
> badlands pillars and frozen ocean icebergs. Runs on a chunk ChunkFiller filled, in place.
>
> <p>Biomes come from BiomeSource through BiomeManager's zoom (the 1.15 fuzzy offset with the SHA-256 of the
> seed), at block resolution, with ChunkAccess.getNoiseBiome's clamp of quart y to the world's height: in
> vanilla the surface step reads stored biomes, its own chunk's and its neighbors' (at BIOMES or later).
>
> <p>Mojang's rule tree is a sequence of conditions that are pure functions of the position and the column scan
> (lazy only for speed), so evaluating the same tests in the same order, skipping the ones whose answer cannot
> change the result, gives the same block. Every noise and random draw is the same call on the same seed.
>
> One instance per thread.

### `TerrainShaper`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/TerrainShaper.java`

> 1.18.2's TerrainShaper.overworld(amplified): the offset, factor and jaggedness splines. Amplified passes value
> transformers down to every builder, which apply them to constant values only (Spline.transform), exactly where
> Mojang's code does: the factor's outer spline and its 6.25 branch keep NO_TRANSFORM.

### `Trees`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Trees.java`

> Trees as 1.18.2 places them (TreeFeature, its trunk and foliage placers, feature sizes and decorators; the tree
> placements of VegetationPlacements / TreePlacements): every overworld tree. Straight, fancy, forking, dark oak,
> giant, mega jungle and bending trunks; blob, spruce, pine, fancy, acacia, dark oak, mega jungle, mega pine, bush
> and random spread foliage; two- and three-layer feature sizes; the beehive, cocoa, trunk vine, leave vine and
> alter ground decorators; huge red and brown mushrooms (dark forests, mushroom fields) and the azalea tree's root
> system (rooted_azalea_tree).
>
> <p>TreeFeature keeps three HashSet&lt;BlockPos&gt; (trunk, foliage, decorations) and the decorators read the trunk
> and foliage sets as lists sorted by y, ties in HashSet order: LushCaves.Pos hashes as Vec3i does, so a
> java.util.HashSet filled in vanilla's order iterates in vanilla's order. After the decorators, updateLeaves gives
> leaves near the trunk their distance (BFS 1..6, the rest stay 7) and StructureTemplate.updateShapeAtEdge lets the
> blocks on both sides of the changed shape's faces update their shape (snowy grass under new leaves loses its snow).
>
> <p>BeehiveDecorator shuffles its candidate positions with Collections.shuffle(list) without the feature's random,
> so vanilla's hive position is not reproducible; this picks with a java.util.Random seeded from the position. Every
> draw from the feature's random (the chance, the bees) is vanilla's.

### `Upgrade`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Upgrade.java`

> How one chunk of an upgraded world differs from a chunk of a world that was always y -64..319 (1.18's
> {@code BelowZeroRetrogen} and {@code Blender}): what {@link Pipeline} needs to fill and decorate it.
>
> <ul>
>   <li>An old chunk being upgraded ({@link #upgrading}): its blocks from y 0 up stay as they are; it gets 1.18's
>       noise, surface, carvers and features below y 0 only. Its old bedrock at y 0..4 becomes deepslate, and a
>       column with air at y 0 (a hole in the old bedrock) stays air below 0.</li>
>   <li>Any chunk within 7 of an old one ({@link #blender}): its terrain, biomes and caves blend toward the old
>       chunks.</li>
> </ul>
>
> Built on the asking thread; read by the fill's worker thread.

### `Vegetation`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Vegetation.java`

> VEGETAL_DECORATION's plants as 1.18.2 (with Forge 40.2.21's canSustainPlant, which the reference runs) places
> them: VegetationPlacements / VegetationFeatures and AquaticPlacements / AquaticFeatures without the trees (random
> patches with simple blocks and block columns, the noise state providers, bamboo, vines, seagrass, kelp, sea
> pickles and coral). Plus every plant's canSurvive and updateShape, which trees need when they cut a plant
> (StructureTemplate.updateShapeAtEdge in TreeFeature).
>
> <p>During FEATURES nothing is lit (Region.rawBrightness is 15), so MushroomBlock.canSurvive holds only on its
> mushroom_grow_block tag (mycelium, podzol).

### `XoroRandom`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/XoroRandom.java`

> 1.18.2's decoration random: a WorldgenRandom over a XoroshiroRandomSource. WorldgenRandom extends
> java.util.Random and overrides only next(bits), which for a non-legacy source is the Xoroshiro128++ nextLong
> shifted down, so every other method (nextInt(bound), nextFloat, nextDouble, nextLong, nextBoolean) is
> java.util.Random's algorithm on top of it. setSeed reseeds the Xoroshiro state as RandomSupport
> .upgradeSeedTo128bit does (Xoroshiro.ofSeed).

无类级注释：`BlendedNoise`、`DoubleNoise`、`Geodes`、`LongSet`、`McMath`、`OctaveNoise`、`SurfaceFeatures`、`Xoroshiro`

## com.canoestudio.retrofuturelushcave.upgrade

### `AutoUpgrade`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/AutoUpgrade.java`

> {@code height.upgradeOldWorlds}: a 0-255 overworld that can be upgraded is upgraded as it opens, as 1.18 upgraded
> old worlds, without {@code /cavesandcliffs upgradeworld}. It takes the command's backup of level.dat first and then
> marks the world exactly as the command's confirm does; {@link WorldUpgrade#worldConstructed} switches it in the same
> call, from the overworld's constructor, before any chunk is loaded or ticked. Server side only, so the same on a
> dedicated server and in single player.
>
> <p>Left alone, each with a log line saying why: a world upgraded or extended already, a new world (no chunks yet),
> a world type that is neither Default nor in {@code height.otherWorldTypes}, extended height off or refused, and a
> backup that fails.

### `LoadChanges`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/LoadChanges.java`

> Whether this mod will change an existing world as it opens, and how: one query for the world list's warning
> (single player, {@code upgrade.client.LoadWarningScreen}) and the server's log. {@link AutoUpgrade}
> ({@code height.upgradeOldWorlds}) is built in; other parts of the mod that change old worlds at load register a
> {@link Source}.
>
> <p>A world that would change is copied whole into a zip first, once, at load ({@link #atLoad}), as modern vanilla's
> "Backup and load" does: {@code backups/<date>_<folder>.zip} next to {@code saves} in single player, next to the
> world folder on a server. Its path, and the player's "don't show this again", are kept in the world's own
> {@code data/retrofuturelushcave_loadwarning.dat}, so each world asks once.

### `OldChunks`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/OldChunks.java`

> The old chunks of an upgraded world as 1.18's blending and retrogen read them: their blocks from y 0 to 255, biomes
> and whether 1.12 populated them. A loaded chunk is read in place; any other from the chunk loader's queue of chunks
> waiting to be written or from its region file, without loading it into the world (no events, no capabilities).
> Server thread only.

### `StructureGuard`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/StructureGuard.java`

> No structure starts in an old chunk of an upgraded world, and none reaches into one (1.18: ProtoChunk refuses a
> start in an upgrading chunk, and an old chunk is past the structure steps). Every structure generator built on
> {@code MapGenStructure} goes through {@code recursiveGenerate} when it makes a start (1.12's own, Backport Core's
> {@code ScatteredStructure}, {@code ModernJigsaw} and data-driven structures, every family backport's, other mods'):
> the coremod hands each new start here ({@code ModCompatPatches.StructureGuardPatch}). A start that would lie in or
> reach into an old chunk is emptied (no pieces), so nothing is built; it is still kept, so the same chunk is not
> asked again. Starts saved before the upgrade are read from the save, not made here, and go on as before.

### `UpgradeCommand`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/UpgradeCommand.java`

> {@code /cavesandcliffs upgradeworld [confirm|cancel|status]}: upgrades this 0-255 world to y -64..319 on its next
> load, the way 1.18 upgraded old worlds ({@link WorldUpgrade}). Operators of level 4 (the server console, a single
> player with cheats on).

### `WorldUpgrade`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/WorldUpgrade.java`

> Upgrading an existing 0-255 world to y -64..319, the way 1.18 upgraded old worlds: {@code /cavesandcliffs
> upgradeworld} marks the world, and on its next load it switches. Every chunk the world had then is an old chunk; each
> gets its part below y 0 when it first loads ({@code terrain.ModernGenerator#upgradeChunk}), and new chunks next to
> old ones blend toward them.
>
> <p>The state is the world's {@code data/retrofuturelushcave_upgrade.dat}: {@code State} (pending or upgraded),
> then for an upgraded world which chunks are old and which of those are upgraded, one bit per chunk per region file.
> It is written in place of nothing else, so stopping the game at any point leaves either the old world or the
> upgraded one.

## com.canoestudio.retrofuturelushcave.upgrade.client

### `LoadWarningClient`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/client/LoadWarningClient.java`

> The world list's entries ask first ({@link LoadWarningScreen}) when this mod would change their world as it opens.
> Each entry of a new world list is swapped for one that checks {@link LoadChanges} before vanilla's own join (its
> version question included), on a double-click, the Play Selected World button or the entry's arrow alike.

### `LoadWarningScreen`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/client/LoadWarningScreen.java`

> Before an existing world opens from the world list and this mod would change it (an upgrade to y -64..319, other
> parts' changes; {@link LoadChanges}): what changes, that the whole world is backed up first and where, and Back or
> Continue, as vanilla asks before opening a world from another version. "Don't show this again" is kept in the
> world. Back changes nothing; Continue opens the world, and the server zips it before anything changes.

## com.canoestudio.retrofuturelushcave.upgrade.ffd

### `FfdConversion`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/ffd/FfdConversion.java`

> Converts a world made with Farmer's Future Delight (FFD) to this mod and the other backports, the first time it
> is opened without FFD: its own 1.18 world ({@code ffd_cac}, y -64..319) becomes a Caves &amp; Cliffs world. Runs
> once, from the overworld's constructor ({@code HeightHooks.worldConstructed}), before any chunk is read.
>
> <p>What FFD saves differently, and what is done about it (docs/FFD_WORLDS.md):
> <ul>
>   <li>Sections below 0 and above 255 sit in vanilla's {@code Sections} with Y -4..-1 and 16..19, which neither
>       vanilla nor this mod reads there; they move to {@code retrofuturelushcave:Sections} unchanged.</li>
>   <li>Its blocks and biomes are saved by number. Every chunk's numbers are rewritten from the old save's table
>       ({@code level.dat}, backed up first as {@value #BACKUP}) to the backports' blocks at the matching state
>       ({@link FfdTable}); a block no installed backport has becomes air and is counted in the log. Its waterlogging
>       (a {@code waterlogged} property, or a carrier block) is dropped: the block stays, dry.</li>
>   <li>A tile entity at a converted block takes the new block's own tile entity name, with its saved data (chests,
>       barrels and the like keep their items); one whose new block has none is removed.</li>
>   <li>Items, mobs, enchantments and potions are renamed wherever chunks and player files hold them; the
>       registries keep FFD's names as aliases for the rest ({@link FfdMissing}).</li>
>   <li>Chunks FFD made but never populated (never sent to a player) are dropped and made again by this mod's
>       terrain; the rest become old chunks of an upgraded world, already full height, so new chunks blend toward
>       them and no new structure reaches into them.</li>
> </ul>
> Each region and player file is copied to {@value #BACKUP_DIR} (once, before its first rewrite), then written whole
> to a temporary file and moved over the old one; each converted chunk carries {@value #MARK}, so a crash part way
> leaves files either side of the line and a restart finishes the rest. A file that cannot be converted (locked by
> another program, a full disk, a broken chunk) is listed in the state file as {@value #PARTIAL} and tried again at
> every start until it converts; until then its chunks are converted as the game reads them ({@link #readChunk}), so
> none loads with FFD's numbers in it.

### `FfdMissing`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/ffd/FfdMissing.java`

> A world saved with Farmer's Future Delight, opened without it: its names are missing. Blocks and biomes are
> stored by number in chunks, so the conversion ({@link FfdConversion}) rewrites those numbers itself and their
> names are dropped here. Items, entities, enchantments and potions are remapped to the backport's (Forge keeps the
> FFD name as an alias, so a stack or mob anywhere loads as ours); one with no installed counterpart is dropped
> rather than left to FML's missing-entries prompt, which would stop a dedicated server until someone answers it.
>
> <p>Only when the conversion can run ({@link FfdConversion#possible()}); otherwise FML asks as it would.

### `FfdTable`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/ffd/FfdTable.java`

> Farmer's Future Delight's names and what each is in the backport family, from {@code ffd/mapping.txt} (made by
> {@code tools/ffd/generate.py} from registry dumps of both). A name may list several targets (the same block in more
> than one backport); the first one installed is used. Everything here is resolved against the live registries, so
> a target whose backport is not installed is skipped.

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `ConfigMigration`

`src/main/java/com/canoestudio/retrofuturelushcave/ConfigMigration.java`

- **L32-L32** [Javadoc] → `public static List<String> run(File config, File done)`
  > @return the steps that changed the config file this time

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturelushcave/ModConfig.java`

- **L178-L178** [Javadoc] → `public enum RawOreYield`
  > {@link Deepslate#rawOreMachineYield}.
- **L919-L919** [Javadoc] → `public static final class EventHandler`
  > Saves edits made in the in-game config screen.

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturelushcave/PatchCheck.java`

- **L18-L18** [Javadoc] → `public static List<String> targets(boolean client)`
  > Every class a transformer of this mod patches on the given side and can load in this game.
- **L33-L33** [Javadoc] → `static void runIfAsked()`
  > Runs the check when the property asks for it (Core's {@code PatchCheck.verifyPatchedClasses}).

### `RetroFutureLushCave`

`src/main/java/com/canoestudio/retrofuturelushcave/RetroFutureLushCave.java`

- **L32-L36** [Javadoc] → `public static final BiomeWeights BIOME_WEIGHTS`
  > How often lush and dripstone caves generate in Default and the other 1.12 world types: this mod's lines in Backport
  > Core's one {@code biomes.weights} list (Core 1.6.0), set on Core's Biome Weights page. Core read this mod's own
  > list, from before, across once. Caves &amp; Cliffs worlds (1.18 terrain) don't use them.
- **L44-L44** [Javadoc] → `public RetroFutureLushCave()`
  > Before any mod's pre-init: what must exist before the first spawn list is read.
- **L118-L122** [Javadoc] → `public void serverStarted(FMLServerStartedEvent event)`
  > Starts the headless self-test when a test build asks for one ({@code -Pselftest=<stream>}).
  >
  > <p>Reached by name, so a release jar - which has no test classes - never links against them.

### `AmethystContent`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/AmethystContent.java`

- **L33-L33** [Javadoc] → `public static BlockAmethystCluster[] stages`
  > Small, medium, large bud, cluster: the order budding amethyst grows them in.
- **L79-L79** [Javadoc] → `public static final String[] BLOCK_NAMES`
  > Every block name this stream registers, for Core's ownership table.
- **L83-L83** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: tells Core which blocks are ours (or, switched off, that nobody provides them).
- **L88-L88** [Javadoc] → `private static SoundType bud(String size, SoundType cluster)`
  > 1.18's bud sound types: their own break and place, the cluster's step, hit and fall.
- **L135-L135** [Javadoc] → `public static void init()`
  > Geodes, from the mod's init.

### `AmethystEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/AmethystEvents.java`

- **L14-L14** [Javadoc] → `public final class AmethystEvents`
  > Amethyst chimes: when a projectile hits amethyst, and when something walks on it.
- **L42-L42** [Javadoc] → `static void stepChime(World world, BlockPos pos, Entity entity)`
  > At most one chime a second for each walker; quieter at walking pace (current Java).

### `BlockAmethyst`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/BlockAmethyst.java`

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

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/BlockAmethystCluster.java`

- **L37-L37** [Javadoc] → `BlockAmethystCluster next`
  > The next stage a budding block grows this into; null for the cluster.
- **L44-L46** [Javadoc] → `public BlockAmethystCluster(SoundType sound, int height, int offset, int light, boolean cluster)`
  > @param height and offset as 1.18's: cluster 7/3, large 5/3, medium 4/3, small 3/4 (sixteenths)
- **L159-L159** [Javadoc] → `private static final ThreadLocal<ItemStack> TOOL`
  > Set by the harvest that is breaking this block, so drops can know the tool (1.12 does not pass it).

### `GeodeGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/GeodeGenerator.java`

- **L30-L30** [Javadoc] → `private static final class SeedNoise`
  > The geode noise of the last world seed asked for (it depends on the seed alone).
- **L34-L34** [Javadoc] → `final double bound`
  > A bound on |noise * 0.05|, with a margin, for skipping blocks that cannot reach the outer layer.
- **L73-L73** [Javadoc] → `private static double fastInvSqrt(double x)`
  > Mth.fastInvSqrt(double).
- **L87-L87** [Javadoc] → `private static int between(Random random, int min, int max)`
  > UniformInt.of(min, max).sample(random).
- **L92-L96** [Javadoc] → `public static boolean place(World world, Random random, BlockPos corner, int minX, int minZ)`
  > Places a geode at a corner, writing only inside {@code [minX, minX+32) x [minZ, minZ+32)}.
  >
  > @return true if it was placed
- **L215-L215** [Javadoc] → `private static boolean invalidHere(IBlockState s)`
  > BlockTags.GEODE_INVALID_BLOCKS (the feature counts air with them).
- **L222-L222** [Javadoc] → `private static boolean cannotReplace(IBlockState s)`
  > BlockTags.FEATURES_CANNOT_REPLACE, and any tile entity.

### `ItemSpyglass`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/ItemSpyglass.java`

- **L71-L71** [Javadoc] → `public static Entity lookedAt(EntityPlayer player)`
  > Grants the advancement for what the player is looking at, if any; @return that entity, for tests
- **L85-L85** [Javadoc] → `static Entity lookingAt(EntityPlayer player)`
  > The nearest entity the look ray hits within range, not behind a block. Server-safe (no client ray trace).

### `SeamlessSpyglassModel`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/client/SeamlessSpyglassModel.java`

- **L22-L22** [Javadoc] → `static final float EPS`
  > Model units (a block is 1, a texture pixel 1/16): about a thirtieth of a pixel.
- **L25-L25** [Javadoc] → `static final float UV_SHRINK`
  > Texels each UV moves toward the face's center.
- **L48-L48** [Javadoc] → `static BakedQuad widen(BakedQuad quad)`
  > Pushes a face's corners away from its center along the two axes in its plane.

### `SpyglassClient`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/client/SpyglassClient.java`

- **L58-L58** [Javadoc] → `static final KeyBinding ZOOM`
  > Not in vanilla: held, it looks through a spyglass anywhere in the inventory.
- **L62-L62** [Javadoc] → `private static boolean keyZoom`
  > The zoom key is looking through a spyglass right now.
- **L71-L74** [Javadoc] → `static EnumHand poseHand(EntityLivingBase e)`
  > The hand whose spyglass this entity holds up to its eye, or null: using it, or (this player only) scoping
  > through the zoom key with one in hand, main hand first. Not when it is only in the inventory.
- **L108-L108** [Javadoc] → `private static void updateKeyZoom(Minecraft mc)`
  > Starts and ends the zoom key's scope, with the spyglass's sounds (heard by this player only).
- **L123-L123** [Javadoc] → `public void input(InputUpdateEvent event)`
  > Slowed and not sprinting while the zoom key scopes, as while using the spyglass.
- **L157-L157** [Javadoc] → `static final class ByPerspective implements IBakedModel`
  > The icon in the GUI, on the ground and in frames; the in-hand model held, worn and in first person.
- **L179-L179** [Javadoc] → `private final ItemOverrideList overrides`
  > While held up to the eye, the spyglass is drawn there by {@link SpyglassPose}, not in the hand.
- **L229-L229** [Javadoc] → `static final class NotInHand implements IBakedModel`
  > Draws nothing held in third person; otherwise as {@link ByPerspective}.
- **L283-L283** [Javadoc] → `private static final int SETTLE_TICKS`
  > Client ticks the zoom-out takes to settle: 1.12 halves the gap to the target field of view each tick.
- **L296-L301** [Javadoc] → `public void renderTick(TickEvent.RenderTickEvent event)`
  > 1.12 redoes its search for visible chunk sections only when the camera moves or turns, and that search culls by
  > the frustum of the moment, so a zoomed-in search keeps drawing only the narrow view after the field of view
  > widens again. While the field of view changes for the spyglass the search is redone every frame; 1.18+ applies
  > the frustum every frame apart from the search, so it never has this.
- **L317-L317** [Javadoc] → `private static Field dirtyField`
  > {@code RenderGlobal.displayListEntitiesDirty}; OptiFine keeps it, and renderers that replace the search ignore it.

### `SpyglassPose`

`src/main/java/com/canoestudio/retrofuturelushcave/amethyst/client/SpyglassPose.java`

- **L32-L32** [Javadoc] → `static boolean atEye`
  > The eye layer is drawing the spyglass, so it is shown, not hidden.
- **L42-L42** [Javadoc] → `public static void post(ModelBiped model)`
  > Takes only the model: Mojang's frames may mark the entity unusable by the method's end; it comes from {@link #pre}.
- **L76-L76** [Javadoc] → `static final class AtEye implements LayerRenderer<EntityLivingBase>`
  > Draws the spyglass at the eye while it is held up, as 1.17's {@code renderArmWithSpyglass}.

### `AxolotlContent`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlContent.java`

- **L30-L30** [Javadoc] → `public static Item bucket`
  > The bucket of axolotl; null when the stream is off.
- **L82-L85** [Javadoc] → `static Item tropicalFishBucket()`
  > @return the bucket of tropical fish, a 1.13 item this mod does not have: another mod's when installed
  > (looked up by name, so nothing links against it), else null
- **L96-L99** [Javadoc] → `public static boolean isBreedingItem(ItemStack stack)`
  > Current Java: only a bucket of tropical fish. In a game that has no such bucket, the config's
  > {@code breedingItem} stands in (the tropical fish itself by default).

### `AxolotlEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlEvents.java`

- **L39-L39** [Javadoc] → `public static void onSetAttackTarget(LivingSetAttackTargetEvent event)`
  > No mob keeps (or takes) a target that is playing dead.
- **L51-L55** [Javadoc] → `public static void onJoin(EntityJoinWorldEvent event)`
  > Current Java: guardians, elder guardians and drowned attack axolotls. The mobs in {@code hostileTargets}
  > get one more target goal as they join the world (not while any goal runs, so no task list is edited
  > under its own loop).
- **L75-L75** [Javadoc] → `public static void onPotionImpact(ProjectileImpactEvent.Throwable event)`
  > A splash water bottle wets every axolotl within its reach.

### `AxolotlGoals`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlGoals.java`

- **L29-L32** [Javadoc] → `static final class PlayDead extends EntityAIBase`
  > Playing dead: holds every other goal off for as long as the axolotl's counter runs, and gives it
  > Regeneration for ten seconds when it starts. The counter itself is the entity's.
- **L59-L59** [Javadoc] → `static final class Tempt extends EntityAIBase`
  > Follows a player within 10 blocks who holds what axolotls breed with.
- **L109-L109** [Javadoc] → `static final class FollowAdult extends EntityAIBase`
  > A baby keeps near the closest adult.
- **L172-L176** [Javadoc] → `static final class Attack extends EntityAIBase`
  > The fight: chases the target and bites it once a second when in reach. It ends when the target is dead
  > or gone, out of range, or the axolotl is ready to breed - and every ending goes through
  > {@link EntityAxolotl#onStopAttacking}.
- **L246-L246** [Javadoc] → `static final class FindWater extends EntityAIBase`
  > On land, heads for the nearest water within 6 blocks.
- **L292-L295** [Javadoc] → `static final class Wander extends EntityAIBase`
  > Idling: swims to random water within 10 blocks, or strolls on land, with a short rest between legs
  > (and a longer one after finding nowhere to go, so a walled-in axolotl does not search every tick).

### `AxolotlHabitat`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlHabitat.java`

- **L10-L13** [Javadoc] → `boolean canSpawnAt(World world, BlockPos pos)`
  > @param pos a water block with clay below it, in a loaded chunk
  > @return true if axolotls spawn there
- **L16-L16** [Javadoc] → `final class LushCaves implements AxolotlHabitat`
  > 1.18's: in a lush region of {@link CaveRegions}, underground.
- **L24-L24** [Javadoc] → `final class DarkUndergroundWater implements AxolotlHabitat`
  > The stand-in: underground (below the top solid block of its column) and completely dark.

### `AxolotlNavigator`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlNavigator.java`

- **L34-L34** [Javadoc] → `public void onUpdateNavigation()`
  > {@code WaterBoundPathNavigation.tick}: no ground snapping of the next point, as a swimmer.
- **L50-L50** [Javadoc] → `protected void pathFollow()`
  > {@code WaterBoundPathNavigation}'s path following, with Forge's MC-94054 centering fix.

### `AxolotlNodeProcessor`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlNodeProcessor.java`

- **L20-L20** [Javadoc] → `private static final float WALKABLE_COST`
  > The priorities for land and for water touching a solid block.
- **L45-L49** [Javadoc] → `public PathPoint getPathPointToCoords(double x, double y, double z)`
  > The target's node. Later versions ask with a block's own coordinates and take {@code floor(y + 0.5)}; 1.12.2's path
  > finder already adds 0.5 to a target block (and passes an entity's feet as they are), so the extra half here
  > would aim one block above every target - over the water, never into it.
- **L102-L102** [Javadoc] → `private static boolean open(@Nullable PathPoint p)`
  > A diagonal is tried past a side that is open, costs something, or is missing.
- **L107-L107** [Javadoc] → `private double groundHeight(BlockPos pos)`
  > Where the mob would stand in a block: the top of what is under it on land, mid-block in water.
- **L181-L181** [Javadoc] → `private PathNodeType nodeType(int x, int y, int z)`
  > The type over the mob's whole size, doors closed to it.
- **L196-L196** [Javadoc] → `public PathNodeType getPathNodeType(IBlockAccess access, int x, int y, int z)`
  > The single-block type: open air over water counts as walkable (the surface), doors are walls.

### `AxolotlSpawning`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlSpawning.java`

- **L23-L26** [Javadoc] → `public static AxolotlHabitat habitat`
  > Where axolotls may spawn. The stand-in is dark underground water; the integrator replaces it with the
  > lush regions of {@code common/CaveRegions} (see {@code docs/streams/axolotl.md}).
- **L35-L35** [Javadoc] → `static void tick(WorldServer world)`
  > One spawning round for a world; called every tick.
- **L94-L94** [Javadoc] → `private static int countOwnChunks(List<EntityPlayer> players, int index)`
  > @return how many chunks of this player's 17x17 no earlier player in the list already covers
- **L124-L128** [Javadoc] → `public static int spawnGroup(WorldServer world, BlockPos start)`
  > Tries a group around a block.
  >
  > @return how many axolotls spawned

### `AxolotlTargets`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlTargets.java`

- **L20-L20** [Javadoc] → `private static void refresh()`
  > Re-reads a list when the config screen replaced it.
- **L44-L44** [Javadoc] → `static boolean any()`
  > @return false when both lists are empty, so nothing needs looking for
- **L50-L50** [Javadoc] → `static boolean isHunted(Entity entity)`
  > @return true for prey: attacked, then left alone for two minutes
- **L60-L60** [Javadoc] → `static boolean isHostile(Entity entity)`
  > @return true for the mobs axolotls always attack, and that attack them

### `AxolotlVariant`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/AxolotlVariant.java`

- **L5-L5** [Javadoc] → `public enum AxolotlVariant`
  > The five axolotl colors, with 1.17's ids. Blue never spawns: only breeding gives it, one time in 1200.
- **L17-L17** [Javadoc] → `public final String name`
  > The texture's suffix: {@code textures/entity/axolotl/axolotl_<name>.png}.
- **L27-L27** [Javadoc] → `public static AxolotlVariant byId(int id)`
  > @return the variant with this id; an id out of range (a damaged save or bucket) gives lucy

### `EntityAxolotl`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/EntityAxolotl.java`

- **L50-L50** [Javadoc] → `public static final int MAX_AIR`
  > Five minutes out of water before it starts taking damage.
- **L52-L52** [Javadoc] → `private static final int REHYDRATE_AIR`
  > What a splash of water gives back.
- **L59-L59** [Javadoc] → `public static final DamageSource DRY_OUT`
  > 1.17's {@code DamageSource.DRY_OUT}; its death message is the vanilla key {@code death.attack.dryout}.
- **L65-L68** [Javadoc] → `public final float[] modelRotations`
  > The model's part rotations as last drawn (ten parts, x y z each), which 1.17 keeps on the entity so each
  > frame eases from the last. Plain numbers, so the server loads this class without any client type.
- **L150-L150** [Javadoc] → `public void setPlayDeadTicks(int ticks)`
  > Starts (or, with 0, ends) playing dead; the synced flag follows on the next AI tick.
- **L203-L207** [Javadoc] → `protected EntityBodyHelper createBodyHelper()`
  > 1.17's {@code BodyRotationControl} with the axolotl's {@code getMaxHeadYRot() = 1}: the body keeps within a degree
  > of the head. 1.12's body helper lets the head turn 75 degrees from the body, and the model turns its body by that
  > gap around a pivot 5 pixels behind the entity, so a watching axolotl was drawn swung off its hitbox.
- **L218-L218** [Javadoc] → `public void onEntityUpdate()`
  > Dries out: out of water and rain its air runs down, and at the end it loses a heart a second.
- **L236-L236** [Javadoc] → `public void rehydrate()`
  > A splash of water gives back a minute and a half.
- **L241-L241** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > 1.17's swimming: pushed along its heading, up and down as the move helper asks, 0.9 drag, no sinking.
- **L280-L280** [Javadoc] → `boolean isFighting`
  > Set by the attack goal while it runs, so a dead target is only dropped here when no fight will end on it.
- **L287-L287** [Javadoc] → `public EntityLivingBase findTarget()`
  > @return the nearest mob within 8 blocks, in water and in sight, that axolotls attack right now
- **L311-L311** [Javadoc] → `public boolean attackEntityFrom(DamageSource source, float amount)`
  > One time in three, a hit taken in water that leaves it alive makes it play dead for ten seconds.
- **L334-L334** [Javadoc] → `double attackReachSq(EntityLivingBase target)`
  > 1.17's reach for its bite, squared.
- **L339-L342** [Javadoc] → `void onStopAttacking(@Nullable EntityLivingBase target)`
  > The end of a fight. A target that died to a player still within 20 blocks earns that player the
  > axolotl's help; every fight is followed by two minutes without hunting.
- **L356-L356** [Javadoc] → `public void applySupportingEffects(EntityPlayer player)`
  > Regeneration, five seconds more each time up to two minutes, and Mining Fatigue taken away.
- **L375-L375** [Javadoc] → `protected void consumeItemFromStack(EntityPlayer player, ItemStack stack)`
  > A bucket fed to it is handed back as a bucket of water (any other item's own container, if it has one).
- **L400-L400** [Javadoc] → `public EntityAgeable createChild(EntityAgeable mate)`
  > One time in 1200 the baby is blue; otherwise it takes after one parent. It never despawns.
- **L417-L417** [Javadoc] → `public static final class GroupData implements IEntityLivingData`
  > What a natural group shares: its two colors, and how many have spawned (from the third on, babies).
- **L446-L446** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.17's rule: in water, with clay right below. Where that may be is {@link AxolotlHabitat}'s.
- **L458-L458** [Javadoc] → `protected boolean canDespawn()`
  > As 1.17: a wild axolotl despawns as monsters do; one from a bucket, bred or named stays.
- **L466-L466** [Javadoc] → `public boolean processInteract(EntityPlayer player, EnumHand hand)`
  > A bucket of water on a living axolotl scoops it up; the bucket keeps its color, age, health and name.
- **L499-L499** [Javadoc] → `public void writeBucketData(ItemStack bucket)`
  > Current Java's bucket data: name, health, the flags a command can set, then color, age and cooldown.
- **L532-L532** [Javadoc] → `public void readBucketData(ItemStack bucket)`
  > Sets up an axolotl just let out of a bucket, before it joins the world. An empty bucket tag gives lucy.
- **L573-L573** [Javadoc] → `public void playLivingSound()`
  > Silent while playing dead.
- **L606-L606** [Javadoc] → `protected ResourceLocation getLootTable()`
  > Axolotls drop nothing but experience.
- **L615-L619** [Javadoc] → `static final class MoveHelper extends EntityMoveHelper`
  > 1.17's {@code SmoothSwimmingMoveControl(85, 10, 0.1, 0.5, no gravity)}: turns at most 10 degrees a tick
  > toward the next path point; in water it pitches toward it (at most 85 degrees) and swims along its pitch
  > at a tenth of the asked speed, on land it walks at half. Still while playing dead.
- **L674-L680** [Javadoc] → `/** 1.17's`
  > 1.17's {@code SmoothSwimmingLookControl}: the head turns toward what it looks at (aimed a little past it,
  > +20 yaw and +10 pitch), pitch eases back to level without a path, and the body follows the head once they
  > are more than {@code maxTurn} apart. Still while playing dead.
  >
  > <p>1.12.2's look helper keeps its state private, so this one keeps its own copy.
- **L681-L681** [Javadoc] → `static final class BodyHelper extends EntityBodyHelper`
  > 1.17's {@code BodyRotationControl}, for a mob whose head may turn {@link #MAX_HEAD_YAW} from its body.
- **L683-L683** [Javadoc] → `static final float MAX_HEAD_YAW`
  > 1.17's {@code Axolotl.getMaxHeadYRot()}.
- **L718-L718** [Javadoc] → `static float rotateIfNecessary(float angle, float target, float max)`
  > 1.17's {@code Mth.rotateIfNecessary}: {@code angle} moved to within {@code max} of {@code target}.

### `ItemAxolotlBucket`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/ItemAxolotlBucket.java`

- **L67-L74** [Javadoc] → `public boolean empty(@Nullable EntityPlayer player, World world, BlockPos pos, ItemStack stack)`
  > Places water at a position, as a water bucket would, and lets the axolotl out there.
  >
  > <p>A block that can hold water (a slab, a stair) is filled if it is dry; one that already holds water just
  > takes the axolotl. In the Nether the water boils away and the axolotl is left on dry ground.
  >
  > @return false if water cannot go there; then nothing happened
- **L110-L110** [Javadoc] → `public EntityAxolotl release(World world, BlockPos pos, ItemStack stack, @Nullable EntityPlayer player)`
  > @return the axolotl let out, already in the world, or null
- **L122-L122** [Javadoc] → `static final class Dispense extends BehaviorDefaultDispenseItem`
  > Dispensers empty the bucket in front of them, or drop it if water cannot go there.

### `ModelAxolotl`

`src/main/java/com/canoestudio/retrofuturelushcave/axolotl/client/ModelAxolotl.java`

- **L15-L15** [Javadoc] → `private final ModelRenderer[] parts`
  > In the order they are saved on the entity.
- **L52-L52** [Javadoc] → `private ModelRenderer part(int u, int v, float x, float y, float z, int w, int h, int d, float px, float py, float pz)`
  > A part with one box, grown by 1.17's 0.001 so flat parts do not fight the body's faces.
- **L134-L134** [Javadoc] → `private static float lerp(float amount, float from, float to)`
  > 1.17's {@code Mth.rotLerp}, used as it is there (on radians).

### `BabyModels`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/BabyModels.java`

- **L24-L24** [Javadoc] → `private static volatile Boolean forced`
  > Set only by the client self-test, to draw both looks without Game Drops Backport installed.
- **L27-L27** [Javadoc] → `public static void force(Boolean on)`
  > Self-tests only: true or false forces the models on or off, null goes back to the settings.
- **L32-L32** [Javadoc] → `public static boolean active()`
  > @return true while babies draw with 26.1's models

### `CaveBabies`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/CaveBabies.java`

- **L26-L26** [Javadoc] → `public static Render<EntityGoat> goat(RenderManager manager, Render<EntityGoat> adult)`
  > {@code GoatRenderer}: {@code goat_baby}, shadow 0.7.
- **L37-L37** [Javadoc] → `public static Render<EntityAxolotl> axolotl(RenderManager manager, Render<EntityAxolotl> adult)`
  > {@code AxolotlRenderer}: {@code axolotl_<variant>_baby}, shadow 0.5.

### `BabyAxolotlAnimation`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/model/BabyAxolotlAnimation.java`

- **L11-L11** [Javadoc] → `public final class BabyAxolotlAnimation`
  > 26.3's {@code BabyAxolotlAnimation}, transcribed from the jar: the baby axolotl's keyframe animations.

### `BabyAxolotlModel`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/model/BabyAxolotlModel.java`

- **L42-L42** [Javadoc] → `static LayerDefinition createBodyLayer()`
  > 26.3's {@code BabyAxolotlModel.createBodyLayer}.
- **L104-L104** [Javadoc] → `static final class States`
  > 26.3's {@code Axolotl} animation states, for one baby.
- **L116-L116** [Javadoc] → `void tick(EntityAxolotl e)`
  > {@code Axolotl.tickBabyAnimations}, once per entity tick.

### `BabyGoatModel`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/model/BabyGoatModel.java`

- **L33-L33** [Javadoc] → `static LayerDefinition createBodyLayer()`
  > 26.3's {@code BabyGoatModel.createBodyLayer}.

### `BabyRender`

`src/main/java/com/canoestudio/retrofuturelushcave/babies/client/render/BabyRender.java`

- **L13-L13** [Javadoc] → `public interface Texture<T>`
  > Chooses a baby's texture.
- **L20-L22** [Javadoc] → `public BabyRender(RenderManager manager, ModelBase model, float shadow, Texture<T> texture)`
  > @param shadow 26.3's shadow radius for the adult; 1.12 halves it for children as 26.3 does
- **L28-L28** [Javadoc] → `public static ResourceLocation tex(String path)`
  > @return {@code retrofuturegamedrops:textures/entity/<path>.png}
- **L42-L42** [Javadoc] → `public boolean handles(T entity)`
  > Whether this renderer can draw the entity as 26.3 does; otherwise vanilla's draws it.

### `BlockLight`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/BlockLight.java`

- **L36-L36** [Javadoc] → `public interface ClientHook`
  > What only a client can answer or do. Null on a dedicated server.
- **L39-L39** [Javadoc] → `boolean holding()`
  > @return whether the calling thread is the client's and its player holds a light in the main hand
- **L42-L42** [Javadoc] → `void display(World world, BlockPos pos, int level)`
  > Shows the marker of a light block at this level, if this player should see one.
- **L49-L49** [Javadoc] → `private static boolean passing`
  > Set while a light block is taken out of the world for a moment to let a falling block start.
- **L120-L120** [Javadoc] → `public boolean canCollideCheck(IBlockState state, boolean hitIfLiquid)`
  > Only the player holding a light can point at one.
- **L165-L165** [Javadoc] → `public static boolean canAdjust(EntityPlayer player)`
  > Whether this player may change a light block's level: a creative-mode operator holding a light.
- **L192-L199** [Javadoc] → `private static void letFall(World world, BlockPos pos, IBlockState state)`
  > Starts the fall of a sand-like block resting on this light.
  >
  > <p>1.12.2's falling blocks ask one fixed question about what is under them (air, fire or liquid), and
  > a light block is none of those. So for the length of the falling block's own update the light is
  > swapped for air, silently: no neighbor updates, nothing sent to clients. The falling block then falls
  > through the light, which has no collision, and takes its place only if it comes to rest in it.

### `BlocksContent`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/BlocksContent.java`

- **L21-L21** [Javadoc] → `public static WorldFall worldFall`
  > The advancement's fall tracker, kept for the self-test. Null when the stream is off.
- **L24-L24** [Javadoc] → `public static VanillaChanges changes`
  > The changes to vanilla things, kept for the self-test. Null when the stream is off.
- **L27-L27** [Javadoc] → `public static final String[] BLOCK_NAMES`
  > Every block name this stream registers, for Core's ownership table.
- **L57-L57** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: tells Core which blocks are ours (or, switched off, that nobody provides them).
- **L62-L62** [Javadoc] → `public static void init()`
  > From the mod's init: the advancement and the changes to vanilla things.

### `ItemLight`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/ItemLight.java`

- **L41-L41** [Javadoc] → `public static int level(ItemStack stack)`
  > @return the level this stack places: {@code BlockStateTag.level} when it is 0-15, else 15
- **L62-L62** [Javadoc] → `public static ItemStack withLevel(ItemStack stack, int level)`
  > Writes a level on a stack as Java Edition does: nothing for 15, the default.
- **L75-L78** [Javadoc] → `public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > Places beside a clicked light block instead of into it, and never into another light block: a light
  > block gives way to every block but its own kind.

### `VanillaChanges`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/VanillaChanges.java`

- **L54-L54** [Javadoc] → `private static Method shulkerTeleport`
  > {@code EntityShulker.tryTeleportToNewPosition}, protected.
- **L57-L57** [Javadoc] → `private static boolean teleportBroken`
  > Set if that method cannot be reached, so the failure is logged once.
- **L60-L60** [Javadoc] → `private final List<BulletHit> hits`
  > Shulkers hit by a bullet this tick, settled when the tick ends.
- **L63-L63** [Javadoc] → `static void init()`
  > From the mod's init: the changes that are settings on vanilla objects rather than events.
- **L77-L77** [Javadoc] → `public static boolean flattens(IBlockState state)`
  > @return whether 1.17 lets a shovel flatten this block and 1.12.2 does not
- **L140-L144** [Javadoc] → `public void serverTick(TickEvent.ServerTickEvent event)`
  > Settles the bullet hits of the tick. It waits for the tick's end because the damage event comes before
  > the shulker's own reaction: one at low health may teleport away by itself, and then, as in current Java,
  > the bullet does nothing more.
- **L152-L152** [Javadoc] → `public void settleHits()`
  > Public for the self-test, which has no tick between a hit and its checks.
- **L164-L164** [Javadoc] → `private static void duplicate(BulletHit hit)`
  > Current Java's {@code Shulker.hitByShulkerBullet}.
- **L194-L194** [Javadoc] → `private static boolean teleport(EntityShulker shulker)`
  > @return whether the shulker found a new place and went there
- **L268-L268** [Javadoc] → `public void breakSpeed(PlayerEvent.BreakSpeed event)`
  > Infested cobblestone shares the others' hardness (0.75) in 1.12.2; 1.17 gives it 1, half of cobblestone's 2.

### `WorldFall`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/WorldFall.java`

- **L19-L19** [Javadoc] → `private final Map<EntityPlayer, Double> starts`
  > Where each falling player's fall began (y). Weak, so a player who leaves is forgotten.
- **L29-L29** [Javadoc] → `public void update(EntityPlayerMP player)`
  > One tick of one player; public for the self-test.
- **L44-L44** [Javadoc] → `public static boolean qualifies(World world, double startY, double endY)`
  > @return whether a fall from one height to another spans this world from top to bottom

### `LightClient`

`src/main/java/com/canoestudio/retrofuturelushcave/blocks/client/LightClient.java`

- **L51-L51** [Javadoc] → `private static final class Marker extends Particle`
  > A still picture half a block across that faces the camera for four seconds.

### `BlockAbstractCandle`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/BlockAbstractCandle.java`

- **L32-L32** [Javadoc] → `protected abstract Vec3d[] wicks(IBlockState state)`
  > @return where each wick's flame sits, relative to the block's corner
- **L35-L35** [Javadoc] → `public static boolean canLight(IBlockState state)`
  > @return whether this is an unlit candle or candle cake
- **L40-L40** [Javadoc] → `public static boolean canLight(IBlockAccess world, BlockPos pos, IBlockState state)`
  > 1.18.2's {@code canLight}: an unlit candle or candle cake, and never a waterlogged candle.
- **L53-L53** [Javadoc] → `public static void extinguish(World world, BlockPos pos, IBlockState state)`
  > Puts a lit candle out: a puff of smoke over each wick and the extinguish sound.

### `BlockCandle`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/BlockCandle.java`

- **L32-L32** [Javadoc] → `private static final AxisAlignedBB[] BOXES`
  > 1.18's shapes for one to four candles.
- **L36-L36** [Javadoc] → `private static final Vec3d[][] WICKS`
  > 1.18's flame positions for one to four candles.
- **L51-L51** [Javadoc] → `public float getEnchantPowerBonus(World world, BlockPos pos)`
  > 1.18 candles give no enchanting power; with Quark, ours stand in for its candles and give what its do.
- **L99-L99** [Javadoc] → `static boolean supported(IBlockAccess world, BlockPos pos)`
  > @return whether the block below holds up the middle of its top face, as current Java asks
- **L164-L164** [Javadoc] → `public void onWaterChanged(World world, BlockPos pos, IBlockState state, boolean hasWater)`
  > 1.18.2's {@code placeLiquid}: water coming into a lit candle puts it out.

### `BlockCandleCake`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/BlockCandleCake.java`

- **L47-L47** [Javadoc] → `public Block candle()`
  > @return the candle on this cake
- **L171-L171** [Javadoc] → `public int getComparatorInputOverride(IBlockState state, World world, BlockPos pos)`
  > A whole cake's signal.

### `CandleContent`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/CandleContent.java`

- **L36-L36** [Javadoc] → `public static final String[] COLORS`
  > 1.18's color names in dye metadata order (1.12 calls light gray "silver").
- **L40-L40** [Javadoc] → `private static final String[] DYES`
  > The ore names of the sixteen dyes, in the same order.
- **L48-L48** [Javadoc] → `public static final String[] BLOCK_NAMES`
  > Every block name this stream registers, for Core's ownership table.
- **L58-L58** [Javadoc] → `public static String name(int i)`
  > @return the registry name of candle {@code i}: 0 the plain one, 1-16 the dyed ones
- **L74-L74** [Javadoc] → `public static BlockCandleCake cakeFor(Block candle)`
  > @return the cake that carries this candle, or null if the block is not one of our candles
- **L85-L85** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: tells Core which blocks are ours (or, switched off, that nobody provides them).
- **L154-L158** [Javadoc] → `private static void registerHoneycombOres()`
  > The honeycomb lookup the copper stream uses, by name and without its classes: every installed item of
  > {@code copper.waxItems} gets the ore name honeycomb (registering twice changes nothing), and any other
  > mod's item that already has that ore name counts too.

### `CandleDispense`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/CandleDispense.java`

- **L21-L21** [Javadoc] → `public static void register()`
  > From the mod's init, after vanilla's behaviors exist.

### `CenterSupport`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/CenterSupport.java`

- **L23-L23** [Javadoc] → `public static boolean byShape(IBlockAccess world, BlockPos at, EnumFacing face)`
  > @return true if the block at {@code at} holds up the middle of its {@code face} by its shape alone

### `ItemCandle`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/ItemCandle.java`

- **L55-L58** [Javadoc] → `private BlockPos addTarget(EntityPlayer player, World world, BlockPos pos, EnumFacing facing)`
  > The candles a click adds one to: the clicked block, or the block the click would place into, while it holds
  > fewer than four of these candles; null when the click places a new block (always while sneaking).
- **L73-L77** [Javadoc] → `public boolean canPlaceBlockOnSide(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack)`
  > The client asks this before it sends a click to the server (as it does for slabs, which {@code ItemSlab} answers
  > the same way): without it, a click on candles is refused on the client because a candle cannot stand on a
  > candle or go into one, and adding a candle never happens in a real game.

### `CandleParticles`

`src/main/java/com/canoestudio/retrofuturelushcave/candle/client/CandleParticles.java`

- **L33-L33** [Javadoc] → `private static final class SmallFlame extends Particle`
  > 1.17's small flame: 1.12's flame particle at half its size. 1.12's keeps its size private, so it is rewritten here.

### `CaveOverride`

`src/main/java/com/canoestudio/retrofuturelushcave/caves/CaveOverride.java`

- **L38-L38** [Javadoc] → `private static final Map<String, Boolean> MADE_WITH_CAVES`
  > Per world folder: whether the world was made with the caves override.
- **L40-L40** [Javadoc] → `private static volatile Boolean forced`
  > Self-tests: the choice in place of the saved one, or null.
- **L46-L50** [Javadoc] → `public static void worldConstructed(World world, File dir, WorldInfo info)`
  > Server overworld being constructed (height.HeightHooks.worldConstructed), before its world type is read for its
  > height, biome provider and generator. Reads or makes the world's choice; a new Default world with the surface
  > override becomes a Caves &amp; Cliffs world here.
- **L60-L60** [Javadoc] → `public static boolean active(World world)`
  > True when 1.18 caves replace 1.12's in this world's new chunks.
- **L83-L87** [Javadoc] → `public static String createNoticeKey(WorldType type)`
  > The Create New World notice for a new world of this type (caves.client.OverrideNotice): the lang key of what the
  > overrides will change, or null when they change nothing (the Caves &amp; Cliffs type, Superflat, Debug, or every
  > override off). Surface wins: a Default world made as a Caves &amp; Cliffs world has 1.18 caves anyway.
- **L103-L107** [Javadoc] → `public static String loadChange(File worldDir, WorldInfo info)`
  > What the overrides would change in the new chunks of this existing world, as one lang key, or null for nothing:
  > for the load confirmation (upgrade.LoadChanges). Only the caves override with overrideExistingWorlds can change
  > an existing world; Surface never does. Reads the saved choice and writes nothing.
- **L124-L124** [Javadoc] → `public static void forceForTest(Boolean caves)`
  > Self-tests: the caves choice in place of the world's saved one (null: the saved one again).
- **L129-L133** [Javadoc] → `private static synchronized NBTTagCompound choice(File dir, WorldInfo info)`
  > The world's saved choice, made now when it has none: a world without region files is new and takes the
  > switches; an existing one keeps 1.12 caves and its surface. Usually made from the overworld's construction;
  > from the first carve when the height patches are off.
- **L161-L161** [Javadoc] → `final char[] before`
  > The primer's codes at y 0..255, index (x * 16 + z) * 256 + y.
- **L164-L164** [Javadoc] → `final char[][] outside`
  > The neighbor chunks' planes beside this chunk's sides (LegacyCaves.carve's outside).
- **L169-L173** [Javadoc] → `private static final Map<World, Map<Long, Ring>> RINGS`
  > Per world, the blocks each recent chunk's carve changed on its outer ring, with what they were, for
  > {@link #populate}. Recent chunks only: a chunk populates soon after its neighbors are made; one that waits
  > longer (unloaded at the edge of the explored area) loses its record and keeps its carve as it is.
- **L217-L217** [Javadoc] → `private static Chunk loaded(World world, int cx, int cz)`
  > The loaded, already generated chunk cx, cz, or null. Never loads or generates one.
- **L225-L230** [Javadoc] → `private static void readSides(Work w, World world, int cx, int cz)`
  > The neighbor chunks' columns beside this chunk's sides, as block codes (LegacyCaves.carve's outside). Water or lava
  > the neighbor's own carve made (its ring record) reads as air: only original water and lava (lakes, rivers, the
  > sea) stop this chunk's carve at the side. Counting the neighbor's cave water and lava too walled every cave pool
  > and lava lake that crossed a chunk side with a line of stone along the chunk grid.
- **L272-L280** [Javadoc] → `public static void populate(PopulateChunkEvent.Pre event)`
  > The rule across chunk sides once both chunks are there: a chunk's carve sees a neighbor only if that neighbor was
  > generated first and is still loaded, and a neighbor is sometimes made while the chunk itself is still being made.
  > When chunk cx, cz populates, it and its +x and +z neighbors all exist: along those two sides, a block a carve
  > changed (its ring record) that is still open (air, water or lava) and lies beside water or lava the other chunk's
  > carve did not make goes back to what that carve found; where both carves opened the two blocks and only one holds
  > fluid (each chunk's aquifer reads its own 1.12 surface, which differs across the side), the fluid one goes back.
  > Before anything decorates the chunk.
- **L300-L300** [Javadoc] → `private static void seam(World world, Map<Long, Ring> rings, int ax, int az, int bx, int bz)`
  > One side between chunk a (west or north) and chunk b (east or south).
- **L359-L359** [Javadoc] → `public static void carve(World world, int cx, int cz, ChunkPrimer primer)`
  > Carves chunk cx, cz of 1.12 terrain with 1.18's caves, as the switches say.
- **L434-L437** [Javadoc] → `private static char code(Work w, IBlockState state)`
  > The block code a 1.12 block carves as: the codes 1.18's carvers replace for the blocks 1.12's carvers replace,
  > fluids and ice as themselves, and BEDROCK (never carved) for anything else, other mods' blocks included.

### `CaveWeights`

`src/main/java/com/canoestudio/retrofuturelushcave/caves/CaveWeights.java`

- **L91-L91** [Javadoc] → `static boolean oldCavesVanilla()`
  > True when 1.12's caves are vanilla's: chance 1 and start y 0..126.
- **L103-L106** [Javadoc] → `public static double mapY(double y, int from, int to, int min, int max)`
  > Maps vanilla's start y (from..to) linearly onto the configured range, keeping vanilla's skew toward the
  > bottom of its range.
- **L113-L113** [Javadoc] → `static boolean roll(java.util.Random rand, double multiplier, int n)`
  > True with the chance multiplier times vanilla's 1 in n, drawn with one call like vanilla's nextInt(n).
- **L118-L118** [Javadoc] → `public static final class OldCaves extends MapGenCaves`
  > 1.12.2's MapGenCaves, with the caves settings' chance and start y.
- **L166-L166** [Javadoc] → `public static final class OldRavines extends MapGenRavine`
  > 1.12.2's MapGenRavine, with the caves settings' chance and start y.

### `OverrideNotice`

`src/main/java/com/canoestudio/retrofuturelushcave/caves/client/OverrideNotice.java`

- **L23-L23** [Javadoc] → `public static volatile List<String> lastLines`
  > For the client self-test: the lines drawn last, and where.

### `ChangesHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/ChangesHooks.java`

- **L23-L23** [Javadoc] → `public static final double CART_GRAVITY`
  > 1.12.2's minecart gravity per tick.
- **L25-L25** [Javadoc] → `public static final double CART_WATER_GRAVITY`
  > 1.17's minecart gravity in water ({@code AbstractMinecart.tick}: -0.005).
- **L113-L113** [Javadoc] → `public static int anvilNameLimit()`
  > The longest name the server takes from an anvil: 50 from 1.17 (ServerGamePacketListenerImpl), 35 before.
- **L122-L122** [Javadoc] → `public static final int ABSORBING`
  > icons.png's heart columns ({@code Gui.HeartType} of 1.18.2: x = 16 + index * 18, half hearts 9 further).
- **L125-L125** [Javadoc] → `public static final int POISONED_ABSORPTION`
  > Where Forge's renderHealth draws absorption under Poison (MARGIN 16 + 36) and Wither (16 + 72).
- **L129-L129** [Javadoc] → `public static int absorptionU(int u)`
  > The texture x of an absorption heart (full or half) as 1.17 draws it, from the one 1.12.2's Forge computed.
- **L143-L143** [Javadoc] → `public static final double MINOR_ANGLE`
  > 1.18.2's LocalPlayer.isHorizontalCollisionMinor: under 8 degrees (0.13962634F radians).
- **L146-L146** [Javadoc] → `public static boolean isMinor(float strafe, float forward, float yaw, double dx, double dz)`
  > 1.18.2's isHorizontalCollisionMinor, from the input (strafe, forward, yaw) and the movement that resulted.

### `ExperienceOrbs`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/ExperienceOrbs.java`

- **L29-L29** [Javadoc] → `public static final String COUNT`
  > The orb's count in its Forge data (1.17's {@code Count}).
- **L35-L35** [Javadoc] → `private static final Map<EntityXPOrb, Integer> HELD`
  > Orbs whose search this tick was put off, with the value to give back.
- **L38-L38** [Javadoc] → `private static boolean leavingBehind`
  > While an orb left behind by a pickup joins: it does not merge into the orb being picked up.
- **L57-L57** [Javadoc] → `private static boolean canMerge(EntityXPOrb orb, int id, int value)`
  > 1.18.2's {@code canMerge(orb, id, value)}.
- **L62-L62** [Javadoc] → `public static void join(EntityJoinWorldEvent event)`
  > {@code ExperienceOrb.tryMergeToExisting}: a newly made orb joins an orb within half a block.
- **L79-L79** [Javadoc] → `public static boolean mergeToExisting(World world, EntityXPOrb orb)`
  > @return whether the new orb went into one already there (it must then not be spawned)
- **L95-L95** [Javadoc] → `private static void merge(EntityXPOrb into, EntityXPOrb other)`
  > {@code ExperienceOrb.merge}.
- **L102-L105** [Javadoc] → `public static void pickup(PlayerPickupXpEvent event)`
  > {@code ExperienceOrb.playerTouch}: an orb that stands for more is not used up. 1.12.2 picks up the orb as it
  > always does; one with one fewer is left in its place.
- **L159-L159** [Javadoc] → `private static void scan(EntityXPOrb orb)`
  > {@code ExperienceOrb.scanForEntities}' merging.
- **L169-L172** [Javadoc] → `private static void awayFromDead(World world)`
  > The orbs within 8 blocks of a dead player (1.12.2's orbs follow only players within 8 blocks): each follows the
  > nearest living player within 8 blocks, or none, and does not look again while it moves this tick.
- **L202-L202** [Javadoc] → `private static void letGo(World world)`
  > The orbs held this tick look for players again from the next tick on, as if they had looked this tick.
- **L221-L221** [Javadoc] → `public static EntityPlayer nearestLiving(World world, Entity orb)`
  > 1.12.2's {@code getClosestPlayerToEntity(orb, 8)}, without spectators and players who have died.
- **L238-L238** [Javadoc] → `public static EntityPlayer following(EntityXPOrb orb)`
  > The player an orb follows (1.12.2's private {@code closestPlayer}), for the self-test.

### `Mineshafts`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/Mineshafts.java`

- **L51-L51** [Javadoc] → `public static void init()`
  > Init: 1.12.2's piece names read as the subclasses here, and the Default world type's generator.
- **L60-L60** [Javadoc] → `public static void initMapGen(InitMapGenEvent event)`
  > The Default world type's mineshafts: 1.12.2's generator, starts given the subclasses.
- **L69-L69** [Javadoc] → `public static final class Generator extends MapGenMineshaft`
  > 1.12.2's mineshaft generator, whose starts are given the subclasses.
- **L77-L80** [Javadoc] → `public static StructureStart modernize(World world, StructureStart start)`
  > A new mineshaft start with its pieces read back from their saved form, so they are the subclasses here (the
  > names are theirs, see {@link #init}). Nothing else changes: the layout was made already.
- **L90-L90** [Javadoc] → `public static IBlockState chain(IBlockState fence)`
  > The chain hanging a bridge: Nether Update Backport's when installed.
- **L128-L128** [Javadoc] → `static IBlockState log(MapGenMineshaft.Type type)`
  > The shaft's wood ({@code MineshaftFeature.Type.getWoodState}): oak or dark oak logs, upright.
- **L147-L147** [Javadoc] → `static boolean canBeReplaced(IBlockState state, MapGenMineshaft.Type type)`
  > {@code MineShaftPiece.canBeReplaced}: not the shaft's planks, wood, fence or a chain.
- **L154-L154** [Javadoc] → `static boolean replaceableByStructures(IBlockState state)`
  > {@code StructurePiece.isReplaceableByStructures}: air, liquids, glow lichen (and seagrass, which 1.12.2 lacks).
- **L164-L164** [Javadoc] → `static void pillarDownOrChainUp(World world, IBlockState log, IBlockState fence, BlockPos start, StructureBoundingBox box)`
  > {@code fillPillarDownOrChainUp}: a pillar down to the ground within 20 blocks, else a chain up within 50.
- **L202-L202** [Javadoc] → `private static void fill(World world, IBlockState state, int x, int z, int from, int to)`
  > {@code fillColumnBetween}: y from (inclusive) to (exclusive).
- **L212-L212** [Javadoc] → `public static class Corridor extends StructureMineshaftPieces.Corridor`
  > A corridor: 1.12.2's, with 1.17's supports, cobwebs and floor.
- **L315-L315** [Javadoc] → `private void setPlanks(World world, StructureBoundingBox box, IBlockState planks, int x, int y, int z)`
  > {@code setPlanksBlock}: inside, where the block has no full top.
- **L325-L325** [Javadoc] → `private void placeDoubleLowerOrUpperSupport(World world, StructureBoundingBox box, int x, int y, int z)`
  > {@code placeDoubleLowerOrUpperSupport}: under both sides of a support that stands on planks.
- **L337-L337** [Javadoc] → `private void placeSupport(World world, StructureBoundingBox box, int x1, int y1, int z, int y2, int x2, Random rand)`
  > 1.12.2's support.
- **L358-L358** [Javadoc] → `private void placeCobWeb(World world, StructureBoundingBox box, Random rand, float chance, int x, int y, int z)`
  > {@code maybePlaceCobWeb}: inside, by chance, and touching full faces on at least two sides.
- **L366-L366** [Javadoc] → `private boolean hasSturdyNeighbours(World world, StructureBoundingBox box, int x, int y, int z, int needed)`
  > {@code hasSturdyNeighbours}.
- **L380-L380** [Javadoc] → `public static class Crossing extends StructureMineshaftPieces.Cross`
  > A crossing: 1.12.2's, with 1.17's floor.
- **L449-L449** [Javadoc] → `public static class Room extends StructureMineshaftPieces.Room`
  > A room: 1.12.2's, which does not cut other pieces' supports.
- **L470-L470** [Javadoc] → `public static class Stairs extends StructureMineshaftPieces.Stairs`
  > Stairs: 1.12.2's, which do not cut other pieces' supports.

### `SmallChanges`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/SmallChanges.java`

- **L40-L40** [Javadoc] → `public static final Set<Item> HORSE_FOOD`
  > 1.18.2's AbstractHorse temptation items.
- **L45-L45** [Javadoc] → `private static int vanillaTableLight`
  > 1.12.2's enchanting table light (none).
- **L48-L48** [Javadoc] → `private static final Map<World, int[]> WEATHER`
  > The weather of worlds whose players woke up this tick, to put back at its end.
- **L83-L86** [Javadoc] → `public static void wakeUp(PlayerWakeUpEvent event)`
  > wakeAllPlayers wakes each player with {@code wakeUpPlayer(false, false, true)}, before it resets the weather; a
  > player leaving the bed or pushed out wakes otherwise.
- **L110-L110** [Javadoc] → `static void restore(World world, int[] w)`
  > Puts back the weather saved when the players woke, unless sleeping changed nothing.
- **L121-L121** [Javadoc] → `public static void sleptThrough(WorldServer world)`
  > For the self-test: the weather as a night slept through leaves it in a world, 1.12.2's reset and all.

### `StrongholdBurial`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/StrongholdBurial.java`

- **L21-L21** [Javadoc] → `public static final int MARGIN`
  > Blocks beyond a piece's box that are buried with it.
- **L39-L39** [Javadoc] → `public static final class Generator extends MapGenStronghold`
  > 1.12.2's stronghold generator, which buries its pieces in each new chunk's terrain.
- **L54-L54** [Javadoc] → `public static int bury(StructureStart start, int chunkX, int chunkZ, ChunkPrimer primer)`
  > Makes the water of one chunk's terrain within {@value #MARGIN} of the start's pieces stone.

### `ChangesClientHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/changes/client/ChangesClientHooks.java`

- **L20-L20** [Javadoc] → `public final class ChangesClientHooks`
  > The client side of the "Other Changes" page: what {@code height.asm.ChangesTransformer}'s client patches call.
- **L26-L26** [Javadoc] → `private static float lastStrafe`
  > The local player's last move: what it meant to do (strafe, forward, yaw) and where it went.
- **L39-L39** [Javadoc] → `public static int absorptionU(int u)`
  > @param u the texture x Forge's renderHealth computed for an absorption heart (full or half)
- **L48-L48** [Javadoc] → `public static boolean sprintBlocked(EntityPlayerSP player)`
  > Replaces {@code collidedHorizontally} in EntityPlayerSP's sprint test.
- **L74-L74** [Javadoc] → `public static void initGui(GuiScreenEvent.InitGuiEvent.Post event)`
  > Anvil names of 50 characters (1.17): the text field (the server's limit is patched).

### `CustomizeWorldScreen`

`src/main/java/com/canoestudio/retrofuturelushcave/client/CustomizeWorldScreen.java`

- **L54-L54** [Javadoc] → `private final Map<String, Integer> mods`
  > Mod id to biome count, of the mods whose biomes can take part; empty hides the Modded Biomes section.
- **L89-L89** [Javadoc] → `public static void open(Minecraft mc, GuiCreateWorld parent)`
  > WorldType.onCustomizeButton.
- **L338-L338** [Javadoc] → `final class Header extends Row`
  > A section title, as the settings screen's group rows.
- **L363-L363** [Javadoc] → `final class PresetRow extends Row`
  > The three vanilla presets, one button each, the chosen one marked.
- **L420-L420** [Javadoc] → `abstract class Slider`
  > An integer slider drawn as the settings screen's: vanilla's button with a handle and a mark at the default.
- **L485-L485** [Javadoc] → `final class SliderRow extends Row`
  > A named setting with a slider and a reset to the config's value.
- **L539-L539** [Javadoc] → `final class ModRow extends Row`
  > One mod whose overworld biomes can take part, with its on/off.
- **L586-L586** [Javadoc] → `final class WeightsRow extends Row`
  > Opens Backport Core's Biome Weights page (the family's one list; not per world).

### `Advancements`

`src/main/java/com/canoestudio/retrofuturelushcave/common/Advancements.java`

- **L13-L13** [Javadoc] → `public static void grant(EntityPlayer player, String path)`
  > @param path such as {@code husbandry/wax_on}; does nothing for fake players, clients or unknown paths
- **L29-L29** [Javadoc] → `public static boolean has(EntityPlayerMP p, String path)`
  > @return whether the player has it, for tests

### `BlockBasic`

`src/main/java/com/canoestudio/retrofuturelushcave/common/BlockBasic.java`

- **L8-L8** [Javadoc] → `public class BlockBasic extends Block`
  > A plain full block with its material, map color, sound, hardness and blast resistance.
- **L11-L11** [Javadoc] → `public BlockBasic(Material material, MapColor color, SoundType sound, float hardness, float resistance)`
  > @param resistance blast resistance in current Java's units, as the wiki gives it
- **L19-L22** [Javadoc] → `public static <B extends Block> B resistance(B block, float javaResistance)`
  > Sets blast resistance in current Java's units. 1.12's {@code setResistance(r)} stores {@code 3r} and
  > explosions read a fifth of that, so it behaves as Java's {@code 0.6r} (stone: 10 here, 6 in Java).

### `BlockCCOre`

`src/main/java/com/canoestudio/retrofuturelushcave/common/BlockCCOre.java`

- **L28-L30** [Javadoc] → `public BlockCCOre(MapColor color, SoundType sound, Supplier<Item> drop, int meta, int min, int max, Bonus bonus, int xpMin, int xpMax)`
  > @param drop what it drops, or a supplier returning null to drop itself (raw ore drops switched off)
- **L36-L36** [Javadoc] → `public BlockCCOre(MapColor color, SoundType sound, float hardness, float resistance, Supplier<Item> drop, int meta, int min, int max, Bonus bonus, int xpMin, int xpMax)`
  > With its own hardness and blast resistance (Java units); the other constructor is a deepslate ore's 4.5 / 3.

### `BlockCCSlab`

`src/main/java/com/canoestudio/retrofuturelushcave/common/BlockCCSlab.java`

- **L49-L49** [Javadoc] → `public boolean canHoldWater(IBlockState state, IBlockAccess world, BlockPos pos)`
  > A half slab holds water; a double slab is a full block and holds none (1.18.2's {@code SlabBlock}).
- **L55-L55** [Javadoc] → `public static class Half extends BlockCCSlab`
  > The half slab: the one with an item.
- **L67-L67** [Javadoc] → `public static class Double extends BlockCCSlab`
  > The double slab: two halves in one block, dropping two half slabs.

### `BlockIds`

`src/main/java/com/canoestudio/retrofuturelushcave/common/BlockIds.java`

- **L13-L13** [Javadoc] → `public static final int RESERVE`
  > Ids left for mods that register after this mod.
- **L25-L25** [Javadoc] → `public static int free(IForgeRegistry<?> registry)`
  > @return how many more entries the registry takes, or {@link Integer#MAX_VALUE} when it can't be read
- **L52-L52** [Javadoc] → `public static boolean room(IForgeRegistry<?> registry, String what)`
  > @return whether one more block of this kind fits while leaving {@link #RESERVE} ids for other mods

### `CaveRegions`

`src/main/java/com/canoestudio/retrofuturelushcave/common/CaveRegions.java`

- **L24-L27** [Javadoc] → `public static final double MIN_THRESHOLD`
  > The lowest threshold a weight can give: the two tails then stay at least 0.1 of noise apart, which is at
  > least {@code 0.1 / SLOPE_XZ}, 6 blocks.
- **L31-L35** [Javadoc] → `private static final double XZ`
  > Lattice spacing. Until 2026-11-13 the cells were 128 and 48 wide: lush areas then came out about 2.3 times
  > narrower than 1.18.2's lush caves biome (by moss-bearing chunks, chunk-weighted median 145 against 792), so
  > they read as small pockets. Twice as wide puts them at 360-870 on three seeds with the same 9% share.
- **L38-L41** [Javadoc] → `public static final double SLOPE_XZ`
  > The most the noise changes per block along x or z, and along y. Each octave is a trilinear blend of lattice
  > values in -1..1 through smoothstep (slope at most 1.5), so per cell it changes by at most 2 * 1.5 = 3.
- **L44-L44** [Javadoc] → `private static final class Keyed`
  > The last seed hashed and its key, as one object so threads never see a half-written pair.
- **L56-L56** [Javadoc] → `private static final class Cached`
  > The thresholds for one {@code biomes.weights} array (compared by identity: a config sync makes a new one).
- **L70-L70** [Javadoc] → `private static final int BINS`
  > Distribution bins of |noise| over 0..1.
- **L72-L72** [Javadoc] → `private static volatile long[] tail`
  > {@code tail[i]}: the samples with |noise| in bin i or above; measured on first use.
- **L75-L75** [Javadoc] → `private static volatile boolean clientKnown`
  > What the server told this client: whether it has spoken, its key, its two region switches and thresholds.
- **L87-L87** [Javadoc] → `public static long key(long seed)`
  > @return the region key of a world seed
- **L97-L97** [Javadoc] → `public static double noise(long seed, int x, int y, int z)`
  > @return the region noise at a block of a world with this seed, -1..1
- **L102-L102** [Javadoc] → `public static Region at(long seed, int x, int y, int z)`
  > @return the region a block is in by the noise alone (no config, dimension or depth check)
- **L111-L111** [Javadoc] → `public static Region atKeyed(long key, int x, int y, int z)`
  > By this server's {@code biomes.weights}.
- **L117-L117** [Javadoc] → `public static Region atKeyed(long key, int x, int y, int z, double lush, double dripstone)`
  > With explicit thresholds: lush below {@code -lush}, dripstone above {@code dripstone}.
- **L123-L123** [Javadoc] → `public static double lushThreshold()`
  > @return this server's lush threshold, from {@code biomes.weights} (infinite: no lush regions)
- **L128-L128** [Javadoc] → `public static double dripstoneThreshold()`
  > @return this server's dripstone threshold, from {@code biomes.weights} (infinite: no dripstone regions)
- **L144-L147** [Javadoc] → `public static double threshold(double weight)`
  > @return the threshold at which a tail of the noise is {@code weight} times its share at {@link #THRESHOLD}:
  >         exactly {@link #THRESHOLD} for 1, infinite (no region) for 0, never under {@link #MIN_THRESHOLD}
- **L170-L170** [Javadoc] → `public static double share(double threshold)`
  > @return the measured share of the noise past {@code threshold} in one tail (0..0.5)
- **L188-L193** [Javadoc] → `private static long[] distribution()`
  > The noise's distribution: |noise| under 16 fixed keys, each on a 64 x 16 x 64 grid 97 blocks across and 17 up
  > (steps that line up with no lattice), about 24 x 6 x 24 cells of the coarse octave a key. The noise is the
  > same field in every world, shifted by the key, so this stands for every world. About a million samples, once,
  > and only when a weight is not 1.
- **L219-L225** [Javadoc] → `public static boolean mayContain(long seed, Region kind, int minX, int minZ, int minY, int maxY)`
  > A cheap test for a 16x16 area from {@code minX, minZ} between two heights: samples every 8 blocks across and
  > 4 up, so no block is more than 4 + 4 across and 2 up from a sample, and the noise there differs from it by
  > at most {@code 8 * SLOPE_XZ + 2 * SLOPE_Y}.
  >
  > @return false only if no block of it can be in a region of that kind
- **L249-L249** [Javadoc] → `public static boolean lush(World world, int x, int y, int z)`
  > @return whether a block is in a lush region (config on, the overworld, not a flat world), by the noise
- **L254-L254** [Javadoc] → `public static boolean dripstone(World world, int x, int y, int z)`
  > @return whether a block is in a dripstone region (config on, the overworld, not a flat world), by the noise
- **L259-L259** [Javadoc] → `public static boolean underground(World world, BlockPos pos)`
  > @return whether a block is under at least {@link #COVER} blocks of its column; the chunk must be loaded
- **L288-L288** [Javadoc] → `static void receive(long key, boolean lush, boolean dripstone, double lushThreshold, double dripstoneThreshold)`
  > From {@link PacketCaveRegions}, on a client: the server's key, switches and thresholds.
- **L298-L298** [Javadoc] → `static void forget()`
  > On leaving a server: a server without this mod says nothing, so nothing is known.
- **L332-L332** [Javadoc] → `private static double lattice(long seed, int x, int y, int z)`
  > A lattice point's value, -1..1: a 64-bit mix of the key and the three coordinates.

### `Compat`

`src/main/java/com/canoestudio/retrofuturelushcave/common/Compat.java`

- **L22-L27** [Javadoc] → `public static void stonecut(String input, String output, int count)`
  > Asks for a stonecutting recipe, if Village &amp; Pillage's stonecutter is in this game.
  >
  > @param input  a block of ours, by registry path
  > @param output a block of ours, by registry path
- **L33-L33** [Javadoc] → `public static List<String> stonecutting()`
  > @return the stonecutting recipes asked for, in V&amp;P's {@code input=output*count} form
- **L38-L38** [Javadoc] → `public static void init()`
  > Called from the mod's init, after every registry event.
- **L46-L49** [Javadoc] → `public static void configChanged(ConfigChangedEvent.OnConfigChangedEvent event)`
  > Village &amp; Pillage reads its config file back into its fields when its settings are saved, which drops the
  > cuts added here; this puts them back after its own handler, so they never reach its file either.

### `Content`

`src/main/java/com/canoestudio/retrofuturelushcave/common/Content.java`

- **L22-L25** [Javadoc] → `public static final Composting COMPOST`
  > Items this mod makes compostable, for Village &amp; Pillage's composter: asked for while items register, handed
  > over from init (Backport Core's {@code compat.Composting}, Core 1.6.0).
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
- **L81-L81** [Javadoc] → `public static <I extends Item> I item(IForgeRegistry<Item> registry, String name, I item)`
  > Names and registers an item, with its model at metadata 0.
- **L91-L91** [Javadoc] → `public static void model(Item item, int meta, String model)`
  > Asks the client for one more model: {@code models/item/<model>.json} for this metadata.
- **L101-L101** [Javadoc] → `public static Map<Item, Map<Integer, String>> itemModels()`
  > @return every item model request, for the client and the self-test
- **L106-L106** [Javadoc] → `public static List<Block> blocks()`
  > @return every block registered through here
- **L111-L111** [Javadoc] → `private static final List<Block> MULTIPART`
  > Blocks drawn from a multipart-only blockstate: every state maps to the one model name "multipart".
- **L114-L121** [Javadoc] → `public static void multipart(Block block)`
  > Declares that a block's blockstate file is multipart-only.
  >
  > <p>The client then maps every state to one model name instead of one per state - the parts are
  > picked from the state when drawn, so nothing is lost, and a block whose states multiply (water's
  > LEVEL alone is 16) never asks the model loader for thousands of identical models.
  > Blocks whose states multiply must use this.

### `ModSounds`

`src/main/java/com/canoestudio/retrofuturelushcave/common/ModSounds.java`

- **L28-L28** [Javadoc] → `public static synchronized SoundEvent event(String name)`
  > @return the event {@code retrofuturelushcave:<name>}, made once
- **L43-L46** [Javadoc] → `public static synchronized SoundType type(String group, float volume, float pitch)`
  > @param group 1.18's sound group, such as {@code block.deepslate}: its break, step, place, hit and
  >              fall events

### `Owners`

`src/main/java/com/canoestudio/retrofuturelushcave/common/Owners.java`

- **L13-L13** [Javadoc] → `public static final String UPDATE_AQUATIC`
  > 1.13: tropical fish buckets (axolotl breeding), the drowned (copper drops), fish (axolotl prey).
- **L16-L16** [Javadoc] → `public static final String VILLAGE_AND_PILLAGE`
  > 1.14: the composter, stonecutter and blast furnace, foxes.
- **L19-L19** [Javadoc] → `public static final String BUZZY_BEES`
  > 1.15: honeycomb, which waxes copper and makes candles.
- **L22-L22** [Javadoc] → `public static final String NETHER_UPDATE`
  > 1.16: basalt, smelted into our smooth basalt.
- **L25-L25** [Javadoc] → `public static final String GAME_DROPS`
  > Game Drops Backport: 26.x's drops (26.1's baby models follow its settings).
- **L31-L39** [Javadoc] → `public static void declare(boolean enabled, String... names)`
  > Tells Core's ownership table about one stream's blocks, from pre-init: they are ours, and we register them
  > exactly while the stream is on (Core 1.3.0's per-name {@code provides}). With the stream off, Core answers
  > "nobody provides them" and later updates register their own copies; turned on again in a world that has
  > those copies, Core renames them to ours ({@code ownership.CopyRemapping}).
  >
  > <p>Core's table lists tuff and the copper set for us already; a later update's claim never takes our names,
  > whatever the load order.
- **L53-L53** [Javadoc] → `public static boolean present(String owner)`
  > @return true if the owning mod is installed, so its block is used and ours is never registered
- **L58-L61** [Javadoc] → `public static Block block(String owner, String name)`
  > @return the block registered under {@code owner:name} if the owner is installed, else ours under
  > this mod's id; null if neither exists (the stream that would register ours is switched off)
- **L69-L69** [Javadoc] → `public static Item item(String owner, String name)`
  > @return the item for {@code name} the same way as {@link #block}, or null
- **L77-L81** [Javadoc] → `public static Item ours(String name)`
  > Looks up another stream's item by name, so streams never link against each other's classes.
  >
  > @return this mod's item {@code name}, or null when its stream is switched off
- **L88-L88** [Javadoc] → `public static Block ourBlock(String name)`
  > As {@link #ours(String)}, for blocks.

### `VanillaAdvancements`

`src/main/java/com/canoestudio/retrofuturelushcave/common/VanillaAdvancements.java`

- **L48-L48** [Javadoc] → `public static final double STAR_TRADER_Y`
  > 1.18's Star Trader: the player at y 319 or above.
- **L58-L58** [Javadoc] → `private static final Map<EntityPlayer, Object[]> TRADING`
  > Per player with a trade screen open: its merchant and the total uses of its offers when last looked at.
- **L75-L75** [Javadoc] → `public static void check(MinecraftServer server)`
  > Changes the loaded Two by Two and A Balanced Diet if they are new; public for the self-test.
- **L111-L111** [Javadoc] → `private static boolean bred(Advancement two, String name, ResourceLocation entity) throws IllegalAccessException`
  > One more bred_animals criterion with a child of this type, when the entity is registered.
- **L123-L123** [Javadoc] → `private static boolean add(Advancement advancement, String name, ICriterionInstance instance) throws IllegalAccessException`
  > @return true if the criterion was added (false if the advancement already had it)
- **L155-L155** [Javadoc] → `public static boolean inMeadow(World world, net.minecraft.util.math.BlockPos pos)`
  > @return whether 1.18's biome here is the meadow (a world with 1.18 terrain only)
- **L196-L196** [Javadoc] → `public static int uses(IMerchant merchant, EntityPlayer player)`
  > @return the total uses of everything this merchant offers the player

### `BlockLightningRod`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/BlockLightningRod.java`

- **L35-L35** [Javadoc] → `public static final int POWER_TICKS`
  > How long a struck rod stays powered.
- **L38-L38** [Javadoc] → `public BlockLightningRod(SoundType sound, CopperStage stage, boolean ages)`
  > A rod at an oxidation stage (1.21.9); {@code ages} for the unwaxed ones that are not yet fully oxidized.
- **L73-L73** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer)`
  > Points away from the face clicked; placed against a rod pointing the same way, it continues the other way.
- **L115-L115** [Javadoc] → `public void onStruck(World world, BlockPos pos, IBlockState state)`
  > Called by {@link Lightning} when a bolt strikes this rod.
- **L122-L122** [Javadoc] → `public void randomTick(World world, BlockPos pos, IBlockState state, Random rand)`
  > Oxidation (1.21.9), never the unpowering {@link #updateTick} that 1.12's default random tick would run.
- **L128-L131** [Javadoc] → `public void onBlockAdded(World world, BlockPos pos, IBlockState state)`
  > A powered rod that became another block (it oxidized, was waxed or scraped while lit) takes over the pending
  > unpowering tick, which 1.12 keeps per block, as 1.21.9's {@code onPlace}.
- **L162-L162** [Javadoc] → `public int getStrongPower(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side)`
  > Strong power into the block the rod stands on (the side the rod points away from).
- **L184-L184** [Javadoc] → `public static class TileEntityLightningRod extends TileEntity`
  > Marker tile entity: no data, no ticking. Keeps the tile entity when only {@code powered} changes.

### `CopperBlocks`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperBlocks.java`

- **L20-L20** [Javadoc] → `public static class Full extends BlockBasic`
  > A block of copper or cut copper.
- **L33-L36** [Javadoc] → `public static class Stairs extends BlockCCStairs`
  > Cut copper stairs. Vanilla stairs pass random ticks to their model block, which would turn the stairs
  > into that block's next stage as a full block, so stairs tick for themselves.

### `CopperContent`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperContent.java`

- **L42-L42** [Javadoc] → `public static final String[] SHAPES`
  > The four shapes' name stems; the full block's name comes from {@link CopperStage#blockName()}.
- **L64-L64** [Javadoc] → `public static String name(String shape, CopperStage stage, boolean waxed)`
  > @return the registry name of a shape at a stage, waxed or not
- **L70-L70** [Javadoc] → `public static String rodName(CopperStage stage, boolean waxed)`
  > @return a lightning rod's registry name (1.21.9): {@code lightning_rod}, {@code waxed_exposed_lightning_rod} and so on
- **L142-L142** [Javadoc] → `public static String[] blockNames()`
  > Every block name this stream registers, known before registration, for Core's ownership table.
- **L162-L162** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: tells Core which blocks are ours (or, switched off, that nobody provides them).
- **L266-L266** [Javadoc] → `public static void init()`
  > Smelting and world generation, from the mod's init.

### `CopperDispense`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperDispense.java`

- **L30-L30** [Javadoc] → `public static void register()`
  > From the mod's post-init, once every mod's honeycomb and ore names exist.

### `CopperOreGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperOreGenerator.java`

- **L37-L37** [Javadoc] → `public static int vein(World world, Random random, BlockPos at, int size)`
  > Places one vein centered near {@code at}; @return how many blocks it set

### `CopperStage`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/CopperStage.java`

- **L5-L5** [Javadoc] → `public enum CopperStage`
  > The four oxidation stages, in order, with their registry name prefixes and map colors.
- **L20-L20** [Javadoc] → `public String blockName()`
  > 1.18's name for the full block of a stage: {@code copper_block}, then {@code exposed_copper} and so on.

### `Lightning`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/Lightning.java`

- **L34-L34** [Javadoc] → `private static boolean redirecting`
  > Set while we add our own redirected bolt, so it is not redirected again.
- **L36-L36** [Javadoc] → `static boolean forceNatural`
  > For tests: treat the next bolts as natural ones.
- **L51-L51** [Javadoc] → `private static boolean natural()`
  > @return whether the bolt being added comes from a thunderstorm's random strike
- **L94-L97** [Javadoc] → `public static void tridentHit(net.minecraftforge.event.entity.ProjectileImpactEvent.Arrow event)`
  > 1.17's {@code LightningRodBlock.onProjectileHit}: in a thunderstorm, a Channeling trident (Update Aquatic
  > Backport's) that hits a lightning rod under open sky calls lightning down onto the rod, with the trident's thunder.
- **L122-L122** [Javadoc] → `static boolean channeling(Entity projectile)`
  > @return whether this is Update Aquatic Backport's trident with Channeling
- **L139-L139** [Javadoc] → `private static void rememberCaster(EntityLightningBolt bolt, @Nullable Entity owner)`
  > Update Aquatic's record of who called a bolt (for Very Very Frightening), when it is there.
- **L154-L154** [Javadoc] → `static void strike(World world, BlockPos at, @Nullable Entity bolt)`
  > What a bolt does to the block it hits; {@code at} is that block.
- **L165-L168** [Javadoc] → `public static void cleanCopper(World world, BlockPos pos, Random rand)`
  > Turns a struck unwaxed copper block back to unaffected and scrapes a stage off a random walk around it; struck
  > waxed copper stays as it is but still starts the walks (1.21.11 {@code LightningBolt.clearCopperOnLightningStrike}).
- **L191-L191** [Javadoc] → `private static BlockPos step(World world, BlockPos from, Random rand)`
  > One step: up to 10 tries at a random touching block; the first copper one loses a stage.
- **L208-L208** [Javadoc] → `public static BlockPos findRod(World world, BlockPos strike)`
  > @return the nearest rod within range that tops its column and has rain falling on it, or null

### `PacketCopperParticles`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/PacketCopperParticles.java`

- **L28-L28** [Javadoc] → `public static void send(World world, BlockPos pos, int kind)`
  > Sends the particles of a change at {@code pos} to the players near it.
- **L49-L49** [Javadoc] → `public static final class Handler implements IMessageHandler<PacketCopperParticles, IMessage>`
  > Registered for the client side only; names the client class only inside the method a client runs.

### `Weathering`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/Weathering.java`

- **L23-L23** [Javadoc] → `public static final float TRY_CHANCE`
  > 64/1125: the chance a random tick tries to age a block at all.
- **L29-L29** [Javadoc] → `public static void chain(Block... stages)`
  > Declares one shape's four stages, unaffected first, in Backport Core's table.
- **L34-L34** [Javadoc] → `public static void waxed(Block plain, Block waxed)`
  > Declares a block and its waxed form, in Backport Core's table.
- **L59-L59** [Javadoc] → `public static Block first(Block b)`
  > @return the unaffected form of an unwaxed copper block (itself if unaffected)
- **L64-L64** [Javadoc] → `public static int stage(Block b)`
  > @return 0-3 for unwaxed copper blocks (any mod's), -1 for anything else (waxed copper included)
- **L73-L73** [Javadoc] → `public static IBlockState copy(IBlockState from, Block to)`
  > The same state on another block of the chain: every property both blocks have is copied.
- **L78-L78** [Javadoc] → `public static void randomTick(World world, BlockPos pos, IBlockState state, Random rand)`
  > A random tick on an unwaxed copper block: Backport Core's rule, while {@code copper.oxidation} is on.
- **L85-L85** [Javadoc] → `public static float ageChance(World world, BlockPos pos, int age)`
  > @return the chance this block ages, given every mod's copper around it; 0 if a less oxidized one is near
- **L93-L93** [Javadoc] → `public static boolean isWax(ItemStack stack)`
  > @return whether this stack waxes copper: an item in {@code copper.waxItems}, or one with the ore name honeycomb
- **L110-L110** [Javadoc] → `public static void registerWaxOres()`
  > Gives every installed item of {@code copper.waxItems} the ore name honeycomb, so recipes take them.

### `CopperClient`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/client/CopperClient.java`

- **L16-L16** [Javadoc] → `public final class CopperClient`
  > Copper on the client: the wax and scrape particles. Registered from {@code ClientSetup} only when the stream is on.
- **L36-L36** [Javadoc] → `public static void particles(final BlockPos pos, final int kind)`
  > From the network thread: 3 to 5 particles on each face of the block, as 1.18.2's spawnParticlesOnBlockFaces.
- **L49-L49** [Javadoc] → `public static int spawn(Minecraft mc, BlockPos pos, int kind)`
  > @return how many particles were added

### `ParticleWax`

`src/main/java/com/canoestudio/retrofuturelushcave/copper/client/ParticleWax.java`

- **L33-L33** [Javadoc] → `public int getFXLayer()`
  > Drawn from the block texture sheet, where the glow sprite is stitched.

### `CubicGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/cubic/CubicGenerator.java`

- **L34-L34** [Javadoc] → `static final int MIN_CUBE`
  > The lowest and highest cube y of the world (y -64 to 319).
- **L39-L39** [Javadoc] → `static final int ANCHOR`
  > The cube whose population is its column's.
- **L47-L47** [Javadoc] → `private final Map<Long, Column> columns`
  > Finished columns whose cubes are not all made yet.
- **L49-L49** [Javadoc] → `private final Map<CubePos, Extras> extras`
  > Tile entities and water for cubes made but not yet in the world (their load event follows at once).
- **L54-L54** [Javadoc] → `public long columnsMade`
  > Counters for the self-test and benchmark.
- **L69-L69** [Javadoc] → `public ModernGenerator terrain()`
  > The terrain generator behind the cubes.
- **L74-L74** [Javadoc] → `private static final class Column`
  > A finished column: its codes, which cubes took theirs, and its specials by cube.
- **L181-L187** [Javadoc] → `private void above(Column column, int x, int y, int z)`
  > Makes the column's cubes above this one first, top down. Cubic Chunks gives a new cube's sky light from the
  > column's surface as far as its cubes exist yet, and asks for a column's cubes from the bottom up: a cube under
  > the ground made before the ones over it starts in full sky light, which then spreads into its caves. Built top
  > down, every cube starts as a normal world's fresh chunk does, dark under the ground, so what reads the light
  > while it is built (1.12's mineshafts bridge gaps darker than 8 with planks) builds the same.
- **L201-L205** [Javadoc] → `private Column lost(int x, int z)`
  > A cube whose column is not held: its column was made before the server stopped without saving (a crash) and
  > this cube never was. The pipeline gives the column again (filled; its decoration, which it already did, is not
  > repeated), so this cube may miss the features that reached into it.
- **L220-L220** [Javadoc] → `void onCubeLoad(ICube cube)`
  > A cube we made is in the world: its tile entities and the water in its waterlogged blocks.
- **L237-L237** [Javadoc] → `void drain()`
  > Makes every cube of the columns finished so far that is not made yet (end of tick, world save).
- **L270-L270** [Javadoc] → `public int heldColumns()`
  > For the self-test: columns finished whose cubes are not all made.
- **L330-L333** [Javadoc] → `static final class CodePrimer extends CubePrimer`
  > A cube's blocks read straight from a finished column's codes: Cubic Chunks builds the cube by asking for each
  > block's state ({@code Cube(Chunk, int, CubePrimer)}), so nothing is copied or looked up by id.

### `CubicSupport`

`src/main/java/com/canoestudio/retrofuturelushcave/cubic/CubicSupport.java`

- **L12-L12** [Javadoc] → `public static final boolean PRESENT`
  > Whether Cubic Chunks is installed: its API on the class path (true from the coremod phase on).
- **L16-L16** [Javadoc] → `public static final int MIN_Y`
  > The world's range: 1.18.2's. Cubic Chunks' own heights are set to it for these worlds.
- **L20-L20** [Javadoc] → `private static final String[][] CONFLICTS`
  > Mods that change the world's height their own way: no cubic Caves &amp; Cliffs world beside them.
- **L32-L36** [Javadoc] → `public static WorldType preInit()`
  > Pre-init, when the height coremod is off and Cubic Chunks is installed: registers the cubic Caves &amp; Cliffs
  > world type and the events behind it. Null (and a log line) when Cubic Chunks' API is not the one this was built
  > for, or a mod with heights of its own is installed.
- **L59-L59** [Javadoc] → `public static boolean on()`
  > Whether a cubic Caves &amp; Cliffs world type is registered this session.
- **L64-L68** [Javadoc] → `public static boolean willBeCubic(World world)`
  > Whether the world is the overworld of a Caves &amp; Cliffs world that is, or is about to be made, cubic. True
  > from the world's constructor on, before Cubic Chunks sets the world up (its biome provider and first chunk
  > generator are asked for first).
- **L74-L74** [Javadoc] → `public static int minY(World world)`
  > {@code Heights.minY} in a world the coremod did not patch: Cubic Chunks' bottom in a cubic Caves &amp; Cliffs world.
- **L79-L79** [Javadoc] → `public static int maxY(World world)`
  > {@code Heights.maxY} likewise.

### `CubicWorlds`

`src/main/java/com/canoestudio/retrofuturelushcave/cubic/CubicWorlds.java`

- **L29-L29** [Javadoc] → `private static final String DATA`
  > Cubic Chunks' per-world settings ({@code data/cubicChunksData.dat}): it reads its height limits from them.
- **L44-L44** [Javadoc] → `static boolean dimensionCubic(World world)`
  > Whether Cubic Chunks makes the overworld cubic (it is unless its config excludes dimension 0).
- **L57-L57** [Javadoc] → `static CubicGenerator generator(World world)`
  > The world's cube generator, when it is ours.
- **L72-L76** [Javadoc] → `private static Boolean populated(WorldServer world, Chunk column)`
  > {@code FluidUpdates}' "the populations that write into this column ran" in a cubic world: the column's anchor
  > cube was populated (loaded from disk if it is not loaded; never generated here). Null for a world that is not
  > ours, where vanilla's flag answers.
- **L89-L93** [Javadoc] → `public void onAttachWorld(AttachCapabilitiesEvent<World> event)`
  > Before Cubic Chunks sets a new world up (its own handler, at normal priority, reads its settings or makes
  > them from its config's default limits, which are all of y): the settings of a new cubic Caves &amp; Cliffs
  > overworld get 1.18.2's limits, -64 to 320. A world that has them already keeps them.
- **L109-L109** [Javadoc] → `public void onCubeLoad(CubeEvent.Load event)`
  > A cube our generator made is in the world: its tile entities and water.
- **L123-L123** [Javadoc] → `public void onWorldTick(TickEvent.WorldTickEvent event)`
  > Every column's cubes are made in the tick its column was: nothing is left to a later, different pipeline.

### `BlockCCPillar`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/BlockCCPillar.java`

- **L32-L32** [Javadoc] → `public void dropsWithoutSilkTouch(IBlockState state)`
  > What breaking it without Silk Touch gives, set once the other block exists.

### `BlockDeepslateRedstoneOre`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/BlockDeepslateRedstoneOre.java`

- **L113-L113** [Javadoc] → `private static void particles(World world, BlockPos pos)`
  > A dust particle just outside each face that is not covered.

### `DeepslateContent`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/DeepslateContent.java`

- **L44-L44** [Javadoc] → `public static final String[] SETS`
  > The four deepslate kinds that have stairs, slabs and walls.
- **L52-L52** [Javadoc] → `public static final Map<String, String> ORE_NAMES`
  > Stone ore (registry name) to our deepslate ore, for the layer pass.
- **L66-L66** [Javadoc] → `public static boolean oresEnabled()`
  > deepslate.ores: the seven deepslate ores (and, with moddedOres, other mods'), with or without the rest.
- **L74-L77** [Javadoc] → `public static Block host()`
  > The deepslate the deepslate ores go in: ours, else another mod's (Deeper Depths', by the 1.18 terrain's name
  > rules), else null. Looked up once, after every block is registered.
- **L87-L87** [Javadoc] → `public static IBlockState hostState()`
  > The host deepslate standing up (axis y where it has an axis), or null.
- **L103-L103** [Javadoc] → `public static String full(String set)`
  > Full block name for a set ("deepslate_brick" -> "deepslate_bricks").
- **L138-L138** [Javadoc] → `private static void registerRock(IForgeRegistry<Block> r, SoundType deepslateSound, MapColor dark)`
  > deepslate.enabled: deepslate, its sets, calcite, tuff and smooth basalt (the raw ore blocks follow the ores).
- **L168-L168** [Javadoc] → `public static String[] oreNames()`
  > The deepslate ores' names (deepslate.ores).
- **L177-L177** [Javadoc] → `public static String[] blockNames()`
  > Every other block name this stream registers (deepslate.enabled), known before registration, for Core's ownership table.
- **L193-L193** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: tells Core which blocks are ours (or, switched off, that nobody provides them).
- **L288-L288** [Javadoc] → `public static void init()`
  > Smelting, from the mod's init (after every registry event).

### `DeepslateLayer`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/DeepslateLayer.java`

- **L46-L46** [Javadoc] → `private static final Map<Chunk, State> STATES`
  > What the server knows about each loaded chunk. Server thread only.
- **L55-L55** [Javadoc] → `boolean populated`
  > Every populator has run for this chunk itself (not its neighbors).
- **L91-L91** [Javadoc] → `public static int status(Chunk chunk)`
  > @return the status of a loaded chunk, for tests; -1 if untracked
- **L137-L137** [Javadoc] → `public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator generator, IChunkProvider provider)`
  > Runs last among world generators, so chunk (x, z) has finished populating.
- **L165-L165** [Javadoc] → `public static void sweep(World world)`
  > Tries every pending, populated, loaded chunk of a world.
- **L178-L178** [Javadoc] → `private static void tryAround(World world, int x, int z)`
  > Chunk (x, z) populates itself and its east, south and south-east neighbors.
- **L265-L265** [Javadoc] → `private static Map<IBlockState, IBlockState> oreSwaps()`
  > {@link #swaps()} less the rock: the ores alone.
- **L271-L275** [Javadoc] → `public static int convert(World world, Chunk chunk)`
  > Swaps one chunk's blocks. Deterministic for a seed and chunk.
  >
  > @return the bit mask of the storage sections changed
- **L329-L335** [Javadoc] → `public static int oresOnly(Chunk chunk)`
  > deepslate.ores without the rest of the deepslate: no layer. Another mod's deepslate (Deeper Depths' blobs, its
  > own generation) is left where it is, and every stone ore of a vein that touches it becomes its deepslate ore:
  > the vein's ores next to the deepslate, and the ores joined to those. Only within the chunk. Deterministic.
  >
  > @return the bit mask of the storage sections changed
- **L383-L383** [Javadoc] → `private static boolean touches(ExtendedBlockStorage[] storage, int x0, int y0, int z0, Block host, int height)`
  > Whether a block in the chunk has the host deepslate beside it (within the chunk).

### `ItemModdedRawOre`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/ItemModdedRawOre.java`

- **L38-L38** [Javadoc] → `public static class RawBlockItem extends ItemBlock`
  > The raw metal's storage block: Building Blocks, once its metal is confirmed.
- **L65-L65** [Javadoc] → `public static boolean isRawBlock(net.minecraft.block.Block b)`
  > For tests: whether a block is a raw metal's storage block.

### `ModdedOres`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/ModdedOres.java`

- **L47-L47** [Javadoc] → `public static final String PREFIX`
  > Registry paths of the forms start with this: {@code deepslate/<modid>/<name>[_<meta>]}.
- **L50-L50** [Javadoc] → `public static final String FORMAT_KEY`
  > "Deepslate %s" in the current language; the original's name goes in.
- **L52-L52** [Javadoc] → `public static final String LOWERCASE_KEY`
  > "true" in languages that put the original's name after a word of their own in lower case (Dutch, Polish, ...).
- **L55-L55** [Javadoc] → `private static final Pattern ORE_WORD`
  > An "ore" word in a registry path: ore, ores, ore_copper, copper_ore, oreCopper (lowered), copperore.
- **L57-L60** [Javadoc] → `private static final Pattern NOT_ORE`
  > Words ending in "ore" that are not ores, each a whole word: at the start of the name or after {@code _ . / -}
  > (reactor_core, spore_blossom), never the end of a longer one (crystalore, synctumore, zincore are ores).
- **L63-L63** [Javadoc] → `private static final Pattern NETHER_END`
  > Nether and End ores, by registry path or ore dictionary name.
- **L67-L70** [Javadoc] → `private static final Pattern NETHER_END_NAME`
  > Nether and End ores by ore dictionary name or translation key, where words run together (oreClathrateEnder,
  > oreNetherCopper): their hosts, and glowstone, which only the Nether has.
- **L73-L73** [Javadoc] → `private static final Set<String> KNOWN_END`
  > End ores whose names don't say so (name:meta): Biomes O' Plenty's amethyst and Quark's biotite, in end stone.
- **L77-L77** [Javadoc] → `public static final class Form`
  > A candidate: one metadata of another mod's stone ore, and its deepslate form.
- **L85-L85** [Javadoc] → `volatile boolean confirmed`
  > Listed under an ore* name in the ore dictionary.
- **L87-L87** [Javadoc] → `boolean netherOrEnd`
  > Listed under a Nether or End ore name: never confirmed.
- **L89-L89** [Javadoc] → `boolean notStone`
  > Mined with something other than a pickaxe: a sand or gravel host (oil sand), which deepslate is not.
- **L94-L94** [Javadoc] → `boolean included`
  > Listed in deepslate.moddedOresInclude: confirmed without an ore dictionary name.
- **L128-L128** [Javadoc] → `int originalItemMeta()`
  > The original's item metadata: the block's metadata when the item has subtypes.
- **L134-L134** [Javadoc] → `public ItemStack originalStack()`
  > @return the original ore as an item, or empty if it has none
- **L140-L140** [Javadoc] → `ItemStack swapSelf(ItemStack s)`
  > A drop that is the original ore itself becomes this form, as a deepslate ore drops itself.
- **L149-L149** [Javadoc] → `String displayName()`
  > "Deepslate " + the original's name, in the current language (on a server, English).
- **L181-L181** [Javadoc] → `private static final Map<String, String> LEFT_OUT`
  > Left out, with why, for the report.
- **L191-L191** [Javadoc] → `public static List<Form> forms()`
  > @return every candidate, confirmed or not, in registration order
- **L196-L196** [Javadoc] → `public static Form form(Block block)`
  > @return the form a block is, or null if it is not one
- **L206-L211** [Javadoc] → `public static IBlockState deepslateForm(IBlockState stoneOre)`
  > The lookup for whatever places ores: the deepslate form of a stone ore state.
  >
  > @return the deepslate form's state, or null when the state is not another mod's confirmed stone ore (or the
  >         setting is off)
- **L218-L218** [Javadoc] → `static void addSwaps(Map<IBlockState, IBlockState> swaps)`
  > Adds every confirmed ore's states to {@link DeepslateLayer}'s swaps.
- **L244-L248** [Javadoc] → `private static boolean netherOrEndByState(Block b, IBlockState st)`
  > A Nether or End ore told by what registration already knows: the block's translation key, and the state's
  > property values (Thermal Foundation's ore_fluid has type=glowstone and type=ender in one block with its
  > Overworld ores).
- **L266-L266** [Javadoc] → `private static boolean listed(Set<String> list, ResourceLocation name, int meta)`
  > The registry name or its namespace is in the list (modid:name, modid:name:meta or modid:*).
- **L272-L272** [Javadoc] → `private static boolean namedAnyMeta(Set<String> list, ResourceLocation name)`
  > The list names the block itself, with or without a metadata (modid:* does not count).
- **L286-L286** [Javadoc] → `private static boolean listedAnyMeta(Set<String> list, ResourceLocation name)`
  > As {@link #listed}, for some metadata of the block.
- **L311-L311** [Javadoc] → `private static synchronized Set<String> include()`
  > {@code deepslate.moddedOresInclude}, lowered, read once: a change needs a restart.
- **L332-L332** [Javadoc] → `public static boolean included(ResourceLocation name, int meta)`
  > Whether {@code deepslate.moddedOresInclude} lists this block and metadata (by name, name:meta or modid:*).
- **L338-L338** [Javadoc] → `private static boolean rockCube(Block b, IBlockState st, float hardness)`
  > A full opaque cube of rock with no tile entity that can be broken: what an ore in stone is.
- **L348-L348** [Javadoc] → `private static String netherOrEndReason(ResourceLocation name, Block b, @Nullable IBlockState st, int meta)`
  > Why a block is a Nether or End ore, by what registration knows, or null.
- **L363-L363** [Javadoc] → `private static void includedLeftOut(String what, String reason)`
  > An included block left out: warned once, and listed in the report.
- **L376-L379** [Javadoc] → `public static boolean includedOre(Block b, IBlockState st)`
  > Stream O2's lookup ({@link com.canoestudio.retrofuturelushcave.ores.ModdedOres}): a state the include list
  > makes an overworld ore. As for a deepslate form, it must be a full block of rock and no Nether or End ore.
- **L612-L612** [Javadoc] → `private static boolean stoneHost(Form f)`
  > The original is mined with a pickaxe (or with no tool at all), as an ore in stone is.
- **L632-L632** [Javadoc] → `public static void postInit()`
  > From post-init and load-complete: every late ore dictionary name, and the smelting results.
- **L670-L670** [Javadoc] → `public static void loadComplete()`
  > From load-complete: the last ore dictionary names and smelting, then the list for the log and the report.
- **L738-L738** [Javadoc] → `public static Set<Block> originals()`
  > Every original ore block that has at least one form, for the client.
- **L743-L743** [Javadoc] → `public static String leftOut(String name)`
  > For tests: the reason an ore was left out, or null.

### `ModdedRawOres`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/ModdedRawOres.java`

- **L45-L48** [Javadoc] → `static final String[] KNOWN`
  > Metals of 1.12.2 mods' Overworld ores, by ore dictionary name. Order is registration order; never reorder or
  > remove (a removed item is a missing item in old worlds), only append.
- **L53-L53** [Javadoc] → `private static final Map<String, String> SAME`
  > Other spellings of a metal's ore dictionary name: ore and ingot names that mean the same metal.
- **L67-L67** [Javadoc] → `public static final class Metal`
  > One raw metal: its item, storage block and what this game made of it.
- **L70-L70** [Javadoc] → `public final String path`
  > raw_ + the name in snake case: raw_tin, raw_cold_iron.
- **L75-L75** [Javadoc] → `final boolean own`
  > This mod's own raw iron, gold or copper: not ours to register here.
- **L78-L78** [Javadoc] → `final Set<Block> oreBlocks`
  > The ores that drop it: originals and their deepslate forms.
- **L81-L81** [Javadoc] → `final Set<IBlockState> stoneOres`
  > The stone ores (not deepslate forms) that drop it, first confirmed first.
- **L83-L83** [Javadoc] → `final Set<String> oreNames`
  > Every ore dictionary name of its ores (oreTin, oreAluminium...).
- **L86-L86** [Javadoc] → `ItemStack ingot`
  > What one raw item smelts into, and its experience: the ore's.
- **L89-L89** [Javadoc] → `final Set<String> mods`
  > The mods whose ores drop it.
- **L124-L124** [Javadoc] → `public List<IBlockState> stoneOres()`
  > The stone ores that drop it, first confirmed first (mod load order): a modded ore vein uses the first.
- **L137-L137** [Javadoc] → `public boolean dropsFrom(IBlockState st)`
  > @return whether a block state is one of the ores that drop this
- **L169-L169** [Javadoc] → `static String canonical(String suffix)`
  > The metal an ore dictionary suffix names, after {@link #SAME}.
- **L175-L175** [Javadoc] → `public static Collection<Metal> metals()`
  > @return every metal, active or not, in registration order
- **L185-L185** [Javadoc] → `private static boolean ownMetal(String name)`
  > The metals of the vanilla-named raw items this mod has anyway.
- **L285-L288** [Javadoc] → `static void oreConfirmed(ModdedOres.Form f, String oreName)`
  > From {@link ModdedOres} each time an ore is confirmed under an ore name, and from post-init and load-complete
  > for all of them: ties the ore to its metal, and gives the raw item that ore name.
- **L321-L321** [Javadoc] → `private static void aliasOreNames(Metal m)`
  > Gives the raw item its ores' ore names, unless {@code deepslate.rawOreOreNames} says not to.
- **L333-L333** [Javadoc] → `static void activate()`
  > Post-init and load-complete: which metals are active, their smelting, recipes and harvest levels.
- **L433-L433** [Javadoc] → `public static Metal dropFor(IBlockState st)`
  > @return the raw item an active metal's ore drops, or null
- **L481-L481** [Javadoc] → `public static final String FORMAT_KEY`
  > "Raw %s" in the current language, for a metal with no name of its own in the lang files.
- **L502-L502** [Javadoc] → `public static List<String> report()`
  > Lines for the modded-ores report.
- **L515-L515** [Javadoc] → `static boolean loaded(String modid)`
  > For tests: whether Loader has a mod.
- **L520-L520** [Javadoc] → `static List<Metal> active()`
  > For {@link RawOreMachines}: the active metals.

### `RawOreMachines`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/RawOreMachines.java`

- **L36-L36** [Javadoc] → `private static final Map<String, String> REPORT`
  > Machine -> what it got, for the report.
- **L38-L38** [Javadoc] → `private static final Set<String> DONE`
  > machine/metal pairs done, so a second pass (load-complete) adds nothing twice.
- **L49-L49** [Javadoc] → `public static double factor()`
  > REDUCED: two thirds, current Mekanism's raw ore numbers at every tier (3 raw ores -> 4 dust, 1 -> 2 clumps, 3 -> 8 shards, 3 -> 2000 mB).
- **L54-L57** [Javadoc] → `public static int batch(int count)`
  > The smallest input stack (1, 2 or 4) whose output, scaled, is a whole number: 1 for FULL; 2 for an ore that
  > gives 2 (3 raw ores, 4 dust), as Mekanism's.
- **L74-L74** [Javadoc] → `static void run()`
  > From post-init and load-complete.
- **L131-L131** [Javadoc] → `private static boolean first(String machine, ModdedRawOres.Metal m)`
  > The first time each machine/metal pair is seen: true.
- **L139-L139** [Javadoc] → `public static ItemStack oreStack(ModdedRawOres.Metal m)`
  > One ore stack of the metal, to find the machines' ore recipes by: vanilla's own for iron and gold.
- **L223-L223** [Javadoc] → `static final Map<Item, Object> RAW`
  > Raw ore -> its Pulverizer recipe, for the map wrapper (ore names on) or for the record.
- **L273-L273** [Javadoc] → `static void wrap()`
  > Puts the raw ores' recipes in front of the Pulverizer's map: again after each refresh (world load).
- **L313-L313** [Javadoc] → `static final class RawFirst extends ForwardingMap<Object, Object>`
  > The Pulverizer's recipe map, asked for a raw ore's own recipe first.
- **L872-L875** [Javadoc] → `static final class OreLists`
  > Moves the raw ores to the end of every ore name they share with ores, so whatever takes "the" ore of a name (the
  > first: Mekanism's Combiner, Tech Reborn's recipes, Immersive Engineering's Excavator) gets an ore block.

### `RawOreNames`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/RawOreNames.java`

- **L54-L54** [Javadoc] → `public static boolean allowed()`
  > @return whether raw ores get ore* names at all in this game
- **L60-L60** [Javadoc] → `public static boolean allowed(String oreName)`
  > @return whether a raw ore may be listed under this ore name
- **L66-L66** [Javadoc] → `public static String why()`
  > @return the setting entries that turned the names off, or null

### `ModdedOreClient`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/ModdedOreClient.java`

- **L65-L65** [Javadoc] → `private static final Map<ResourceLocation, byte[]> FILES`
  > Generated files of the current load: location -> bytes.
- **L67-L67** [Javadoc] → `private static final Map<String, ResourceLocation> REDRAWN`
  > Original sprite name -> our sprite name, for the textures that were redrawn this load.
- **L69-L69** [Javadoc] → `private static final Set<String> PLAIN`
  > Original sprite names whose redrawn texture is deepslate alone (a base layer): never tinted.
- **L71-L71** [Javadoc] → `private static final List<String> KEPT`
  > What the last load did, for the log and the client self-test.
- **L74-L74** [Javadoc] → `private static final Map<String, Integer> FAMILIES`
  > Texture name -> texture family number, for textures a family cut at the last load (the self-test, the log).
- **L113-L113** [Javadoc] → `private static String formTail(ModdedOres.Form f)`
  > The form's path without "deepslate/": modid/name[_meta].
- **L264-L267** [Javadoc] → `private static net.minecraft.client.renderer.BlockModelShapes shapes(Minecraft mc)`
  > The block model shapes, through the model manager: the first model load (at startup) runs before the block
  > renderer exists.
- **L274-L278** [Javadoc] → `private static void addTextures(ResourceLocation loc, List<ResourceLocation> list, Set<ResourceLocation> seen, int depth)`
  > A model's textures and its parents'. A vanilla model reports only the textures it names itself, so a child that
  > fills in one texture of its parent (NuclearCraft's ore_lead names the overlay; its parent names vanilla stone as
  > the base) would hide the stone it is drawn on.
- **L294-L294** [Javadoc] → `private static final int MOD_STONE_BLOCKS`
  > How many of a mod's blocks are looked at for its own stone.
- **L297-L300** [Javadoc] → `private static List<BufferedImage> modStones(Minecraft mc, IResourceManager rm, String ns, Set<ResourceLocation> oreTextures)`
  > The textures of a mod's own stone blocks (rock, a full opaque cube, not an ore): what its ores may have been
  > drawn on. Read from each block's default state's model, by name.
- **L356-L356** [Javadoc] → `private static boolean put(IResourceManager rm, ResourceLocation file, BufferedImage img, @Nullable ResourceLocation originalFile)`
  > Stores a painted texture, with the original's animation file when it has one.
- **L430-L430** [Javadoc] → `public static Map<Block, String> baked()`
  > For the client self-test: "retextured" or "cube" per form block, from the last model load.
- **L435-L435** [Javadoc] → `public static Map<String, ResourceLocation> redrawn()`
  > For the client self-test: original sprite name -> our sprite name.
- **L444-L444** [Javadoc] → `public static Map<String, Integer> families()`
  > For the client self-test: texture name -> texture family, for textures a family cut at the last load.
- **L449-L449** [Javadoc] → `public static Map<String, Integer> shaderIds()`
  > For the client self-test: form registry name -> the shader block id it was given at the last shader load.
- **L454-L454** [Javadoc] → `public static Set<String> shaderNamed()`
  > For the client self-test: our blocks' entries (by their vanilla names) at the last shader load.
- **L459-L459** [Javadoc] → `public static List<String> kept()`
  > For the client self-test: textures kept as they are at the last load (no stone found under them).
- **L464-L464** [Javadoc] → `static final class Retextured implements IBakedModel`
  > The original ore's baked model, its quads moved onto the redrawn sprites.
- **L558-L561** [Javadoc] → `static final class Pack implements IResourcePack`
  > Serves the forms' blockstates and models (made from their names) and the textures painted at the last stitch.
  > A default pack: below every resource pack, never listed.

### `OrePainter`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/OrePainter.java`

- **L8-L8** [Javadoc] → `static final int TOLERANCE`
  > How far (per channel) a pixel may be from the stone under it and still count as stone.
- **L10-L10** [Javadoc] → `static final int SHADE`
  > How far (per channel) a pixel anywhere may be from one of the stone's own shades and still count as stone.
- **L12-L12** [Javadoc] → `static final int MAX_SHADES`
  > A stone with more shades than this (a detailed resource pack's) is matched by place only.
- **L14-L14** [Javadoc] → `static final double MATCH`
  > An ore texture matches a base when at least this share of its pixels are the base's.
- **L16-L16** [Javadoc] → `static final double LAYER`
  > A texture with at least this share of see-through pixels is an overlay layer, used as it is.
- **L19-L19** [Javadoc] → `static final int NONE`
  > "Undefined" in a base: matches nothing.
- **L31-L31** [Javadoc] → `static int frame(BufferedImage img)`
  > The side of one animation frame: frames stack downward and are square.
- **L37-L37** [Javadoc] → `static int[] firstFrame(BufferedImage img)`
  > The first frame's pixels (w x f, row by row).
- **L43-L43** [Javadoc] → `static int[] scaled(BufferedImage img, int w, int h)`
  > An image scaled to w x h by nearest pixel, as Minecraft scales a 16x texture against a 32x one.
- **L59-L59** [Javadoc] → `static int distance(int a, int b)`
  > The largest per-channel difference of two colors.
- **L77-L77** [Javadoc] → `static double clear(int[] px)`
  > @return the share of see-through pixels
- **L88-L88** [Javadoc] → `static double match(int[] px, int[] base)`
  > @return the share of the texture's pixels that are the base's
- **L99-L103** [Javadoc] → `static int[] consensus(List<int[]> textures)`
  > A mod's own stone: per pixel, the color most of its ore textures agree on (at least half of them, and two).
  >
  > @return the base, {@link #NONE} where they don't agree; or null when fewer than three textures are given
- **L130-L134** [Javadoc] → `static BufferedImage paint(BufferedImage ore, List<int[]> bases, BufferedImage deepslate)`
  > Paints the deepslate ore: every pixel of the ore that is none of the bases (and not see-through) over deepslate.
  >
  > @param bases the stones the ore may have been drawn on, each the size of one frame
- **L139-L141** [Javadoc] → `static BufferedImage paint(BufferedImage ore, List<int[]> bases, BufferedImage deepslate, boolean[] oreMask)`
  > @param oreMask the pixels (of one frame) to draw as ore, from the texture's family; null to tell them by color
- **L185-L185** [Javadoc] → `static final int GREY`
  > A pixel of this chroma (largest channel minus smallest) or less is grey and moves the whole shift.
- **L187-L187** [Javadoc] → `static final int COLORED`
  > A pixel of this chroma or more is colored and keeps its color.
- **L190-L195** [Javadoc] → `static int onDeepslate(int p, int shift)`
  > An ore pixel as 1.17 draws it on deepslate. Mojang kept the colored pixels of each speck and redrew the grey ones
  > (the speck's shading, silver and white specks) in deepslate's own greys: each keeps its contrast with the rock
  > around it, moved by deepslate's brightness minus the stone's (stone's 162 / 143 / 92 became 121 / 100 / 48).
  > Here the move is weighted by how grey the pixel is.
- **L204-L204** [Javadoc] → `private static int channel(int c, int d)`
  > One channel moved by d; a dark one never below a quarter of itself (vanilla's coal: 37 became 10).
- **L209-L209** [Javadoc] → `static double meanLuma(int[] px)`
  > The mean luminance of the defined (opaque) pixels.

### `OreTextures`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/OreTextures.java`

- **L16-L16** [Javadoc] → `static final int LOW`
  > A difference above this from an exactly matched stone is drawn, not stone.
- **L18-L18** [Javadoc] → `static final double EXACT`
  > A texture is on an exact copy of its stone when at least this share of its pixels equal the stone's.
- **L20-L20** [Javadoc] → `static final int AGREE`
  > Two pixels are the same color within this (per channel).
- **L22-L22** [Javadoc] → `static final double SAME_STONE`
  > Two textures were drawn on one copy of a stone when at least this share of their pixels agree...
- **L24-L24** [Javadoc] → `static final double SAME_TEXTURE`
  > ...and are not (nearly) one texture when less than this share do.
- **L26-L26** [Javadoc] → `static final double MIN_DRAWN`
  > A family member with less than this share of its pixels left as ore is cut by its own colors instead.
- **L30-L30** [Javadoc] → `final Map<String, BufferedImage> painted`
  > Texture name -> its deepslate texture.
- **L32-L32** [Javadoc] → `final Map<String, List<int[]>> bases`
  > Texture name -> the stones it was drawn on (one frame each).
- **L34-L34** [Javadoc] → `final List<String> kept`
  > Texture names with no stone found under them (kept as they are).
- **L36-L36** [Javadoc] → `final Set<String> plain`
  > Texture names whose texture is the stone itself (a base layer).
- **L38-L38** [Javadoc] → `final Map<String, boolean[]> familyMasks`
  > Texture name -> the pixels drawn as ore, for textures cut by a family's mask.
- **L40-L40** [Javadoc] → `final Map<String, Integer> family`
  > Texture name -> its family's number (textures of one family share it).
- **L47-L52** [Javadoc] → `static Result paint(Map<String, BufferedImage> images, List<BufferedImage> stones, Function<String, List<BufferedImage>> modStones, BufferedImage deepslate, boolean families)`
  > @param images    every texture by name ("namespace:path"); null images are skipped
  > @param stones    vanilla stone (the current pack's, the default one)
  > @param modStones a mod's own stone blocks' textures, by namespace
  > @param families  whether texture families may cut textures (off: the method before families, for comparisons)
- **L163-L163** [Javadoc] → `static int[] difference(int[] px, List<int[]> bases)`
  > Per pixel of the first frame: how far the texture is from the nearest of its stones (255 where none is defined).
- **L181-L181** [Javadoc] → `static boolean exact(BufferedImage img, List<int[]> bases)`
  > Whether a texture was drawn on an exact copy of one of its stones (so any difference above {@link #LOW} is drawn).
- **L198-L203** [Javadoc] → `private static void cutFamilies(Map<String, BufferedImage> images, Result r)`
  > Sorts each mod's still (unanimated) ore textures of one size into families: textures drawn on one copy of a
  > stone (most of their pixels agree). Within a family a pixel is stone where another member has the very same
  > color there, and ore where this member differs from all of them: the pixels that vary between a mod's ores
  > are its specks, however grey.
- **L314-L314** [Javadoc] → `static double agreement(int[] a, int[] b)`
  > The share of two textures' pixels with the same color (within {@link #AGREE}).
- **L332-L332** [Javadoc] → `static double overlap(boolean[] a, boolean[] b)`
  > Shared / either, over two pixel sets.

### `RawOreClient`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/RawOreClient.java`

- **L50-L50** [Javadoc] → `static final String[] LICENSED`
  > Licensed art, by the mod whose ore it is, in order of preference when several mods' ores drop one raw ore.
- **L57-L57** [Javadoc] → `private static final Map<String, String> SOURCES`
  > Metal -> where its item texture came from at the last load ("licensed:mekanism", "ingot", "ore", "none").
- **L78-L78** [Javadoc] → `public static Map<String, String> sources()`
  > @return where each metal's texture came from at the last resource load, for the log and tests
- **L159-L161** [Javadoc] → `private static int[] palette(Minecraft mc, IResourceManager rm, ModdedRawOres.Metal m, @Nullable BufferedImage stone)`
  > The metal's colors, lightest last: the ingot's texture, or the ore's texture minus stone. Null if neither.
- **L195-L195** [Javadoc] → `private static BufferedImage itemTexture(IResourceManager rm, ItemStack stack)`
  > The first texture of an item's model.
- **L240-L240** [Javadoc] → `private static BufferedImage blockTexture(Minecraft mc, IResourceManager rm, IBlockState st)`
  > The first texture of a block state's model.
- **L287-L290** [Javadoc] → `static int[] pixels(BufferedImage img, @Nullable BufferedImage stone)`
  > A texture's opaque pixels, darkest first, without the darkest 10% (outlines) and the lightest 5% (shine). With a
  > stone, only the pixels unlike the stone under them (scaled to the same size): the ore bits.
- **L320-L323** [Javadoc] → `static BufferedImage recolor(BufferedImage shape, int[] palette)`
  > The shape with the palette: its shades, darkest to lightest, each get the average color of the same share of
  > the palette, so light and dark spots stay where the shape has them.
- **L408-L408** [Javadoc] → `public static byte[] served(ResourceLocation file)`
  > For the client self-test: a served file.
- **L414-L414** [Javadoc] → `static final class Pack implements IResourcePack`
  > Serves the raw ores' blockstates, models and the textures made at the last stitch. Below every resource pack.

### `ShaderBlockIds`

`src/main/java/com/canoestudio/retrofuturelushcave/deepslate/client/ShaderBlockIds.java`

- **L30-L30** [Javadoc] → `static final Map<String, Integer> LAST`
  > What the last build listed, for the client self-test and the log: form registry name -> shader block id.
- **L32-L32** [Javadoc] → `static final java.util.Set<String> NAMED`
  > Our blocks' entries (by their vanilla names) in the last build.
- **L38-L38** [Javadoc] → `public static void init()`
  > Adds the pack that serves the file.
- **L54-L54** [Javadoc] → `static final class Pack implements net.minecraft.client.resources.IResourcePack`
  > Serves {@link #FILE}, made when it is asked for.
- **L92-L92** [Javadoc] → `public static String build()`
  > @return the file's text: possibly empty, never null
- **L231-L234** [Javadoc] → `static String ours(String token)`
  > A pack's entry for a vanilla block 1.12 doesn't have ({@code deepslate_iron_ore}, {@code minecraft:tuff}) as the
  > entry for our block of that name, its properties kept where our block has them; null when it is no such entry.
- **L275-L278** [Javadoc] → `static int moddedOresId(@Nullable InputStream in) throws java.io.IOException`
  > @return the id a pack's block.properties sets aside for modded ores, by its comment (Complementary:
  > {@code # block.10024: Modded Ores (...)}); -1 when it has none
- **L298-L301** [Javadoc] → `private static List<String> unnamedOres(List<Object[]> entries, Method matches, Method parse, Object parser) throws Exception`
  > @return other mods' ores (ore dictionary {@code ore*} names) that no entry of the pack or other mods' files
  > matches, as OptiFine block names with their metadata; never vanilla's or ours
- **L351-L354** [Javadoc] → `private static void addIfPresent(List<Properties> files, @Nullable InputStream in, String path) throws Exception`
  > Reads a block.properties as OptiFine does: macros and {@code #if}s first, then keys in file order (OptiFine's
  > ordered properties), as the first matching entry wins.

### `BlockLavaCauldron`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/BlockLavaCauldron.java`

- **L71-L71** [Javadoc] → `public void onEntityCollision(World world, BlockPos pos, IBlockState state, Entity entity)`
  > Current Java: in the lava when the feet are under its surface and the head is above the cauldron's floor.

### `BlockPointedDripstone`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/BlockPointedDripstone.java`

- **L34-L34** [Javadoc] → `public enum Fluid`
  > What a stalactite drips.
- **L39-L39** [Javadoc] → `private static final AxisAlignedBB DRIP_SPACE`
  > A drip passes a block that leaves this middle of the column free.
- **L59-L59** [Javadoc] → `protected boolean canGrow(World world, BlockPos pos)`
  > 1.18.2's {@code canGrow}: hanging from a dripstone block with a water source above it (water kept in a block counts).
- **L65-L65** [Javadoc] → `protected boolean blocksStalagmiteScan(World world, BlockPos pos, IBlockState state)`
  > The stalagmite search stops where a drip could not fall on.
- **L71-L71** [Javadoc] → `protected void onRandomTick(World world, BlockPos pos, IBlockState state, Random random)`
  > A drip first, then Core's growth roll, as 1.18.2's {@code randomTick}.
- **L84-L84** [Javadoc] → `public static boolean canDrip(IBlockState state)`
  > @return whether this is a stalactite's free tip, the only segment that drips
- **L89-L89** [Javadoc] → `public static boolean canDrip(IBlockAccess world, BlockPos pos, IBlockState state)`
  > 1.18.2's {@code canDrip}: a free stalactite tip that is not waterlogged.
- **L94-L94** [Javadoc] → `private static BlockPos findVertical(World world, BlockPos from, EnumFacing direction, int maxIterations, boolean dripPath, @Nullable EnumFacing pathDirection, Target target)`
  > Walks a column: @return the first position whose state is the target, or null when the path ends first.
- **L119-L119** [Javadoc] → `static BlockPos findRoot(World world, BlockPos pos, IBlockState state, int maxIterations)`
  > @return the block a column grows from (the first that is not pointed dripstone), or null if too far
- **L131-L131** [Javadoc] → `static Fluid sourceFluid(IBlockState state)`
  > @return a still source of water or lava, or NONE
- **L144-L147** [Javadoc] → `public static Fluid fluidAbove(World world, BlockPos pos, IBlockState state)`
  > @return the source above the block a stalactite hangs from: NONE when there is none there, null when
  > this is no stalactite or its root is more than ten segments away
- **L162-L162** [Javadoc] → `static boolean canDripThrough(World world, BlockPos pos, IBlockState state)`
  > @return whether a drip can fall through this block: air, or anything that leaves the column's middle open
- **L175-L175** [Javadoc] → `static boolean canReceiveDrip(IBlockState state, Fluid fluid)`
  > @return whether a drip of this fluid does something to this block
- **L193-L193** [Javadoc] → `static BlockPos findTipAboveCauldron(final World world, BlockPos cauldron)`
  > @return the dripping tip up to ten blocks above a cauldron with a clear path, or null
- **L206-L212** [Javadoc] → `static boolean maybeTransferFluid(IBlockState state, World world, BlockPos pos, float roll)`
  > A drip from a stalactite's tip into a cauldron below: a drop shows at the tip now and the cauldron
  > gains a level when it lands, 50 ticks plus one per block of fall later.
  >
  > @param roll this random tick's roll, 0..1
  > @return whether a drip was sent

### `DripstoneCaveGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/DripstoneCaveGenerator.java`

- **L74-L74** [Javadoc] → `private static int spread(Random random)`
  > 1.18's spread of single pointed dripstones around a try: a bell around 0, at most 10.
- **L79-L79** [Javadoc] → `private static boolean regionNear(long seed, int chunkX, int chunkZ)`
  > @return whether any of a coarse grid of points in this chunk's window is in a dripstone region
- **L93-L93** [Javadoc] → `public static final class Window`
  > The 2x2 chunks being populated: nothing outside is read (it counts as bedrock) or written.
- **L125-L125** [Javadoc] → `BlockPos randomStart(Random random)`
  > @return a random place in the window's middle where a feature may start, or null
- **L131-L131** [Javadoc] → `boolean start(BlockPos p)`
  > A feature starts in air or water, underground, in a dripstone region.
- **L150-L150** [Javadoc] → `boolean baseStone(IBlockState s)`
  > 1.18's base stone: what dripstone replaces and grows from.
- **L168-L172** [Javadoc] → `void growPointed(BlockPos p, EnumFacing direction, int height, boolean mergeTip)`
  > A stalagmite or stalactite of {@code height} from its first segment at {@code p}: base, middles,
  > frustum, tip. Only from a dripstone base and only into air or water; a segment where water was is
  > waterlogged (1.18.2's {@code DripstoneUtils.growPointedDripstone}: {@code isWaterAt}, flowing water too).
- **L203-L208** [Javadoc] → `int[] column(BlockPos p, int range, boolean lavaEdge)`
  > Looks up and down an open column from {@code p}.
  >
  > @return {floor y, ceiling y}, each {@code Integer.MIN_VALUE} when no acceptable edge is within range;
  > null when {@code p} itself is not open
- **L234-L234** [Javadoc] → `public static boolean cluster(Window w, Random random, BlockPos origin)`
  > @return whether anything could be tried (the start was open)
- **L307-L307** [Javadoc] → `private static int dripstoneHeight(Random random, int dx, int dz, float density, int max)`
  > A cluster column's dripstone length: none for most columns of a sparse cluster, longer near the middle.
- **L316-L316** [Javadoc] → `private static boolean canPlacePool(Window w, BlockPos pos)`
  > A pool block needs rock or water on its four sides and below, and no water on top.
- **L348-L348** [Javadoc] → `public static boolean largeDripstone(Window w, Random random, BlockPos origin)`
  > @return whether a column was built
- **L380-L380** [Javadoc] → `private static final class Large`
  > One half of a large dripstone column: a cone from the floor or the ceiling.
- **L399-L399** [Javadoc] → `int heightAt(double r)`
  > 1.18's cone: how tall it is this far from its axis.
- **L414-L414** [Javadoc] → `boolean settle(Window w, int originY, double windX, double windZ)`
  > Pushes the root back into the rock until its whole rim is embedded, halving the radius when it never is.
- **L481-L481** [Javadoc] → `public static boolean pointed(Window w, Random random, BlockPos origin)`
  > A single pointed dripstone on the nearest floor or ceiling, one long (two, one time in five).

### `DripstoneContent`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/DripstoneContent.java`

- **L36-L36** [Javadoc] → `public static final int FALLING_STALACTITE_ID`
  > This stream's entity ids are 1-4.
- **L44-L44** [Javadoc] → `public static final String[] BLOCK_NAMES`
  > Every block name this stream registers, for Core's ownership table.
- **L54-L57** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: block ownership, and 1.1.7's falling stalactite entity, kept only so one saved in flight
  > loads and turns into Backport Core's falling segment ({@link EntityFallingStalactite}); never sent to clients.
- **L105-L105** [Javadoc] → `public static void init()`
  > From the mod's init: events and dripstone caves.

### `DripstoneEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/DripstoneEvents.java`

- **L44-L44** [Javadoc] → `private static final Map<World, List<long[]>> DRIPS`
  > Drips on their way down, per world: {cauldron position, world time they land}. Server thread only; lost on a restart.
- **L76-L81** [Javadoc] → `public static int landDrips(World world, boolean all)`
  > Lands every drip that is due (or every one, for tests): the cauldron looks up for its stalactite again
  > and takes what it drips now.
  >
  > @return how many cauldrons changed
- **L129-L129** [Javadoc] → `public void onRightClick(PlayerInteractEvent.RightClickBlock event)`
  > A bucket of lava on vanilla's cauldron, whatever is in it, makes a lava cauldron.

### `EntityFallingStalactite`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/EntityFallingStalactite.java`

- **L39-L39** [Javadoc] → `public EntityFallingSpeleothem replacement()`
  > @return Core's falling segment carrying everything this one had
- **L55-L55** [Javadoc] → `protected void readEntityFromNBT(NBTTagCompound tag)`
  > 1.1.7's fields: {@code Thickness} (the segment's metadata), {@code Time}, {@code FallHurtAmount}, {@code FallHurtMax}.

### `DripstoneClient`

`src/main/java/com/canoestudio/retrofuturelushcave/dripstone/client/DripstoneClient.java`

- **L27-L27** [Javadoc] → `public final class DripstoneClient`
  > Stream Dr's client side: the drip particle with its landing sound (Backport Core draws falling stalactites).
- **L42-L42** [Javadoc] → `public static void drip(World world, double x, double y, double z, boolean lava)`
  > A drop that hangs under a stalactite's tip, falls, and is heard when it lands.
- **L68-L68** [Javadoc] → `private static final class RenderFalling extends Render<EntityFallingStalactite>`
  > 1.1.7's falling stalactite, which turns into Core's on its first server tick: nothing to draw.

### `EntityGlowItemFrame`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/EntityGlowItemFrame.java`

- **L30-L30** [Javadoc] → `public void playSound(SoundEvent sound, float volume, float pitch)`
  > Every sound the vanilla frame's code plays, as the glow frame's own.
- **L47-L47** [Javadoc] → `public void dropItemOrSelf(@Nullable Entity breaker, boolean dropSelf)`
  > Drops the glow frame itself where vanilla would drop an item frame; the contents are vanilla's business.
- **L63-L63** [Javadoc] → `public void writeSpawnData(ByteBuf buffer)`
  > A mod entity's spawn packet carries a position but not what a hanging entity hangs on.
- **L76-L76** [Javadoc] → `public int getBrightnessForRender()`
  > Current Java: the frame is drawn with block light 5 at least.

### `EntityGlowSquid`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/EntityGlowSquid.java`

- **L26-L26** [Javadoc] → `public static final int DARK_TIME`
  > How long a hurt glow squid stays dark.
- **L83-L83** [Javadoc] → `public boolean attackEntityFrom(DamageSource source, float amount)`
  > As current Java: only a hit that has an attacker behind it makes the squid squirt and go dark.
- **L94-L94** [Javadoc] → `private void squirt()`
  > The squirt sound, and thirty ink particles on every client that sees this squid.
- **L113-L113** [Javadoc] → `public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount)`
  > Glow squid have their own spawn group, so they neither fill the squid's cap nor are held back by it.
- **L122-L122** [Javadoc] → `public boolean getCanSpawnHere()`
  > Current Java: in water, at least 33 blocks below sea level, where no light at all reaches.
- **L128-L131** [Javadoc] → `static boolean canSpawnAt(World world, BlockPos pos)`
  > 1.17's {@code GlowSquid.checkGlowSquideSpawnRules}: 33 or more below sea level, in water, in the dark. Also asked
  > before a natural spawn builds the squid (Backport Core's {@code SpawnPrechecks}), as current Java orders it.
- **L139-L139** [Javadoc] → `public int getBrightnessForRender()`
  > Full block light, fading to the world's light over the last ten dark ticks' worth; sky light as it is.

### `GlowSquidContent`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/GlowSquidContent.java`

- **L34-L34** [Javadoc] → `public static final int GLOW_SQUID_ID`
  > Entity ids 5-9 are this stream's.
- **L44-L47** [Javadoc] → `public static EnumCreatureType undergroundWater`
  > 1.17's "underground water creature" spawn group: its own cap of 5, so glow squid never take the squid's
  > places. Null if it could not be added; glow squid then share the water creatures' cap.
- **L57-L64** [Javadoc] → `public static void construct()`
  > From the mod's constructor, before any mod's pre-init.
  >
  > <p>{@code Biome.getSpawnableList} switches on the creature type through a table sized when it first runs.
  > Mods that add spawns in pre-init run it, and a type added afterwards has an ordinal past the table's end
  > and crashes the mob spawner. So the type is added here, where no switch can have run - before the config
  > is read, which is why it is added even when the stream is off (it then has no spawns and costs nothing).
- **L81-L81** [Javadoc] → `public static EnumCreatureType spawnGroup()`
  > The group glow squid spawn in and count against.
- **L146-L146** [Javadoc] → `public static void init()`
  > From the mod's init: glow squid spawn in every biome of the overworld (1.18: weight 10).

### `GlowingText`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/GlowingText.java`

- **L36-L36** [Javadoc] → `public static void set(TileEntitySign sign, boolean glowing)`
  > Sets or clears the glow, saves the sign and sends it to the clients watching it.
- **L56-L60** [Javadoc] → `public static void rightClick(PlayerInteractEvent.RightClickBlock event)`
  > Current Java's sign rule: a glow ink sac on a sign that does not glow, or an ink sac on one that does,
  > changes it, plays the sac's sound and uses one up (not in creative mode). Anything else is left to the
  > sign. Sneaking uses the item instead of the block, as everywhere, and neither sac does anything then.

### `PacketGlowInk`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/PacketGlowInk.java`

- **L42-L42** [Javadoc] → `public static final class Handler implements IMessageHandler<PacketGlowInk, IMessage>`
  > Registered for the client side only; names the client class only inside the method a client runs.

### `SwitchTables`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/SwitchTables.java`

- **L14-L18** [Javadoc] → `static void grow(Class<? extends Enum<?>> type, String holder)`
  > Lengthens every switch table in {@code holder} that is shorter than {@code type} has values.
  >
  > @param holder the synthetic class's name ({@code "net.minecraft.world.biome.Biome$1"})

### `GlowSquidClient`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/client/GlowSquidClient.java`

- **L30-L30** [Javadoc] → `public final class GlowSquidClient`
  > Stream Gs on the client: the two entity renderers, the glowing sign renderer, the glow and ink particles.
- **L33-L33** [Javadoc] → `static final ResourceLocation FRAME`
  > The frame's two looks, loaded as item models so the game loads and stitches them like any other.
- **L45-L45** [Javadoc] → `public static void init()`
  > From {@code ClientSetup.init}, in pre-init, when the stream is on.
- **L81-L81** [Javadoc] → `public static void glowParticle(World world, double x, double y, double z)`
  > One glow particle; called by the glow squid every client tick.
- **L91-L91** [Javadoc] → `public static void ink(final double x, final double y, final double z, final float pitch, final float yaw)`
  > A squirt of glowing ink, as current Java's squid: thirty particles thrown out behind the squid.

### `ParticleGlow`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/client/ParticleGlow.java`

- **L8-L8** [Javadoc] → `public class ParticleGlow extends Particle`
  > 1.17's glow particle as a glow squid sheds it: small, slow, pale or dark teal, brightening as it ages.
- **L27-L27** [Javadoc] → `public int getFXLayer()`
  > Drawn from the block texture sheet, where its sprite was stitched.

### `RenderGlowItemFrame`

`src/main/java/com/canoestudio/retrofuturelushcave/glowsquid/client/RenderGlowItemFrame.java`

- **L27-L27** [Javadoc] → `private static final float GLOW_BLOCK`
  > 1.17's 15728850: block light 13, sky light 15.

### `GoatContent`

`src/main/java/com/canoestudio/retrofuturelushcave/goat/GoatContent.java`

- **L8-L8** [Javadoc] → `public static final String BOAT_ADVANCEMENT`
  > Granted by Core's goat: a player and a goat in the same boat.
- **L11-L11** [Javadoc] → `static final Goats.Settings SETTINGS`
  > This mod's goat settings, handed to Core.
- **L37-L37** [Javadoc] → `public static void preInit()`
  > From pre-init: asks Core for the goat, even with goats off (Core then registers none).
- **L46-L46** [Javadoc] → `public static boolean on()`
  > @return true once Core's goat is registered in this game

### `AlfheimHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/AlfheimHooks.java`

- **L20-L20** [Javadoc] → `public static long encode(BlockPos pos)`
  > {@code LightingEngine.encodeWorldCoord(BlockPos)}.
- **L25-L25** [Javadoc] → `public static BlockPos.MutableBlockPos decode(BlockPos.MutableBlockPos pos, long key)`
  > {@code LightingEngine.decodeWorldCoord(MutableBlockPos, long)}.
- **L30-L30** [Javadoc] → `public static int yShift()`
  > {@code LightingEngine.<clinit>}: the neighbor shifts' y shift.
- **L35-L35** [Javadoc] → `public static int xShift()`
  > {@code LightingEngine.<clinit>}: the neighbor shifts' x shift.
- **L40-L40** [Javadoc] → `public static long chunkMask()`
  > {@code LightingEngine.M_CHUNK}.
- **L45-L45** [Javadoc] → `public static boolean outside(long key, World world)`
  > {@code LightingEngine.fetchNeighborDataFromCursor}: {@code (key & Y_CHECK) != 0}.
- **L50-L54** [Javadoc] → `public static Chunk inWorld(@Nullable Chunk chunk, World world, BlockPos pos)`
  > {@code LightingEngine.processLightUpdatesForTypeInner}: a queued position's chunk, or null (skipped, as an
  > unloaded chunk is) when the position is outside the world's height. Alfheim's own key garbles such a y into one
  > inside; a wide key keeps it, and the section read would throw.
- **L60-L60** [Javadoc] → `public static int flagMask(int sectionY, World world)`
  > {@code ChunkMixin.alfheim$relightSkylightColumn}: {@code 1 << sectionY}.
- **L65-L65** [Javadoc] → `public static int flagBottom(int bit, World world)`
  > {@code ChunkMixin.alfheim$scheduleRelightChecksForBoundary}: {@code bit << 4}.
- **L70-L70** [Javadoc] → `public static int flagTop(int bit, World world)`
  > {@code ChunkMixin.alfheim$scheduleRelightChecksForBoundary}: {@code (bit << 4) + 15}.

### `AlfheimKey`

`src/main/java/com/canoestudio/retrofuturelushcave/height/AlfheimKey.java`

- **L5-L5** [Javadoc] → `public static final long NARROW_Y_CHECK`
  > Alfheim's {@code Y_CHECK}: the carry into the light bits that marks a narrow neighbor key outside 0..255.
- **L7-L7** [Javadoc] → `public static final long NARROW_CHUNK_MASK`
  > Alfheim's {@code M_CHUNK}: a narrow key masked to its chunk.
- **L19-L19** [Javadoc] → `public static final long WIDE_CHUNK_MASK`
  > A wide key masked to its chunk: x bits 29-49, z bits 4-24.
- **L47-L47** [Javadoc] → `public static int yShift(boolean wide)`
  > The y shift of {@code <clinit>}'s neighbor shifts (Alfheim's 52).
- **L52-L52** [Javadoc] → `public static int xShift(boolean wide)`
  > The x shift of {@code <clinit>}'s neighbor shifts (Alfheim's 26).
- **L61-L61** [Javadoc] → `public static long neighborShift(int dx, int dy, int dz, boolean wide)`
  > The neighbor shift for a unit offset, built as Alfheim's {@code <clinit>} builds it.
- **L66-L69** [Javadoc] → `public static boolean outside(long key, boolean wide, int minY, int maxY)`
  > Whether a neighbor key (a position key plus a neighbor shift) is outside the world's height {@code minY} (incl.)
  > to {@code maxY} (excl.). Narrow: Alfheim's carry test, which only knows 0..255.
- **L83-L83** [Javadoc] → `public static int flagMask(int sectionY, boolean extended, int minSection)`
  > The flag bit (as a mask) of section y {@code sectionY}.
- **L88-L88** [Javadoc] → `public static int flagBottom(int bit, boolean extended, int minY)`
  > The lowest block y a flag bit covers.
- **L93-L93** [Javadoc] → `public static int flagTop(int bit, boolean extended, int minY)`
  > The highest block y a flag bit covers (inclusive, as Alfheim's {@code (i << 4) + 15}).

### `DefaultWorldType`

`src/main/java/com/canoestudio/retrofuturelushcave/height/DefaultWorldType.java`

- **L20-L20** [Javadoc] → `public static WorldType preferred()`
  > @return the world type new worlds should start on, or null to leave vanilla's Default
- **L26-L29** [Javadoc] → `public static void serverInit()`
  > From init. A dedicated server reads server.properties before init and its {@code level-type} only after, when it
  > makes or loads the world; a key that is not there yet is a new server's.

### `HeightContent`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightContent.java`

- **L17-L17** [Javadoc] → `private static final String[][] CONFLICT_MODS`
  > Mod ids of the mods extended height refuses to run with (see {@code RetroFutureLushCavePlugin.CONFLICTS}).
- **L25-L25** [Javadoc] → `private static final String PHOSPHOR`
  > Phosphor's and its fork Hesperus' mod id.
- **L37-L37** [Javadoc] → `public static boolean allowed()`
  > Whether extended height is on this session.
- **L42-L42** [Javadoc] → `public static String refusal()`
  > Why extended height is off, or null when it is on.
- **L48-L48** [Javadoc] → `public static WorldType worldType()`
  > The Caves & Cliffs world type, or null when extended height is off.

### `HeightDimensions`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightDimensions.java`

- **L21-L21** [Javadoc] → `private static final Set<Integer> EXTENDED`
  > Server: the dimensions whose loaded world is extended (server thread).
- **L24-L24** [Javadoc] → `public static volatile Set<Integer> serverExtended`
  > Client: the dimensions the connected server said are extended. Cleared on connect and disconnect.
- **L27-L27** [Javadoc] → `private static final Set<String> WARNED`
  > What was logged once this session: bad entries of {@code height.dimensions}, each dimension's height line.
- **L33-L33** [Javadoc] → `public static Set<Integer> listed()`
  > The dimension ids in {@code height.dimensions}; bad entries and 0 are logged once and left out.
- **L81-L81** [Javadoc] → `public static boolean isListed(int dimension)`
  > Whether the dimension id is in {@code height.dimensions}.
- **L90-L94** [Javadoc] → `static void serverWorldConstructed(World world, File saveDir)`
  > End of a server {@code World}'s constructor for any dimension but the overworld (from
  > {@link HeightHooks#worldConstructed}), before it has a chunk provider or a chunk: its saved height, or, for a new
  > listed dimension, y -64 to 319.
- **L150-L153** [Javadoc] → `private static String refusal(World world, File dimDir)`
  > Why a new listed dimension cannot be extended, or null. Only what is known before its first chunk: a dimension
  > that was generated before (region files), which 1.18 never extended either.
- **L163-L166** [Javadoc] → `private static String extendChecked(World world)`
  > Extends the world, then checks the world itself answers the extended range (a mod's own World subclass or a mixin
  > that overrides the build-height checks would not): puts it back to 0-255 and returns why, if not.
- **L196-L196** [Javadoc] → `static void unloaded(World world)`
  > {@code WorldEvent.Unload} of a dimension: forgotten until it loads again.
- **L205-L208** [Javadoc] → `public static int[] extendedForClients()`
  > The dimensions a client of this server must treat as extended: every loaded extended one, and every listed one not
  > loaded now that will be extended when it loads (its save says so, or it is new). Server thread.
- **L229-L229** [Javadoc] → `private static boolean willBeExtended(int dim)`
  > A listed dimension not loaded now: whether it will be extended when it loads.
- **L253-L253** [Javadoc] → `static File dimensionDirectory(WorldProvider provider, File saveDir)`
  > The dimension's own save folder ({@code DIM-1}), or the world's for a provider with none.
- **L278-L278** [Javadoc] → `public static boolean clientExtended(int dimension)`
  > Client: whether the connected server said this dimension is extended.

### `HeightDimensionsPacket`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightDimensionsPacket.java`

- **L28-L28** [Javadoc] → `public int[] dimensions()`
  > The dimension ids carried (a copy).
- **L83-L83** [Javadoc] → `static void broadcast()`
  > A dimension became extended as it loaded: every player is told, before any is sent there. Server thread.
- **L100-L100** [Javadoc] → `public static void onConnection(FMLNetworkEvent.ServerConnectionFromClientEvent event)`
  > The connection starts (server thread, before the join packet; the player's dimension is loaded already).
- **L131-L131** [Javadoc] → `public static void onConnect(FMLNetworkEvent.ClientConnectedToServerEvent event)`
  > A new connection: whatever the last server said no longer holds.

### `HeightHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightHooks.java`

- **L34-L34** [Javadoc] → `public static final String SECTIONS`
  > The save's list of the sections below y 0 and above y 255; vanilla never reads it.
- **L36-L36** [Javadoc] → `public static final String DATA_FILE`
  > The world's height, in the save's {@code data/}.
- **L39-L39** [Javadoc] → `private static final Map<PlayerChunkMapEntry, Set<BlockPos>> OUTSIDE`
  > Block changes outside y 0-255 waiting for their entry's next update (server thread only).
- **L49-L52** [Javadoc] → `public static int surfaceHeight(int height)`
  > {@code World.getHeight(x, z)}'s answer: 1.12's never goes below 0 (0 means nothing in the column), so neither
  > does an extended world's; only a column open to the sky down past y 0 ever had one.
- **L57-L62** [Javadoc] → `public static void worldConstructed(World world)`
  > End of {@code World}'s constructor, before the world has a chunk. A Caves & Cliffs overworld gets y -64..319;
  > every other world keeps vanilla's range. The server takes the height saved with the world when there is one
  > (writing it for a new world), so a world never changes height; the client goes by the world type the server
  > sent in its join and respawn packets, which only a Caves & Cliffs overworld has.
- **L158-L162** [Javadoc] → `public static volatile boolean serverOverworldExtended`
  > Client: the server this client is connected to said its overworld runs from y -64 to 319 though its world type is
  > another mod's ({@link HeightPacket}); every overworld client world made while connected is extended. Cleared on
  > disconnect. Client thread.
- **L165-L165** [Javadoc] → `public static boolean hasRegions(File dir)`
  > Whether the world folder has region files (chunks saved): a world that existed before.
- **L178-L183** [Javadoc] → `public static boolean extendClient(World world)`
  > The client's overworld of a server whose overworld is extended though its world type is another mod's (RTG,
  > OTG; {@link HeightPacket}): it is extended now, before the first chunk arrives. Client thread.
  >
  > @return whether it was not extended before and is now
- **L196-L196** [Javadoc] → `private static String overridden`
  > Null until the first extended world; then whether the patched World methods answer the extended range.
- **L222-L226** [Javadoc] → `private static String probe(World world)`
  > Checks that the patched build-height checks answer the extended range in this world. A mixin that overwrites a
  > patched method after the transformer ran is invisible to the drift report; this is where it shows. Pure calls,
  > safe while the world is being constructed.
- **L243-L243** [Javadoc] → `public static String overridden()`
  > Why extended height was turned off at the first extended world, or null.
- **L249-L249** [Javadoc] → `public static File saveDirectory(World world)`
  > A world's save directory (the overworld's, for every dimension), or null.
- **L255-L258** [Javadoc] → `public static void readChunk(World world, NBTTagCompound level)`
  > Head of {@code AnvilChunkLoader.readChunkFromNBT}, any thread, with the chunk's {@code Level} tag: a chunk of a
  > Farmer's Future Delight region file the conversion could not rewrite is converted before it is read.
- **L319-L319** [Javadoc] → `public static ExtendedBlockStorage[] vanillaSections(Chunk chunk)`
  > {@code AnvilChunkLoader.writeChunkToNBT}: the sections vanilla's {@code Sections} list gets (y 0-255).
- **L325-L325** [Javadoc] → `public static void writeSections(Chunk chunk, World world, NBTTagCompound level)`
  > After vanilla's {@code Sections}: the other sections, as vanilla writes a section but with a signed {@code Y}.
- **L343-L347** [Javadoc] → `static NBTTagCompound writeSection(ExtendedBlockStorage section, boolean sky)`
  > One section as vanilla's {@code writeChunkToNBT} writes it, with a signed {@code Y}. With Roughly Enough IDs or
  > Just Enough IDs its {@code getDataForNBT} writes palette indices and keeps the palette in the container, which
  > its own code then saves as {@code Palette}; so does this ({@link IdsCompat}).
- **L365-L365** [Javadoc] → `public static void readSections(Chunk chunk, NBTTagCompound level)`
  > After vanilla set the chunk's sections from {@code Sections}: puts back the ones from our list.
- **L397-L397** [Javadoc] → `static ExtendedBlockStorage readSection(NBTTagCompound tag, int y, boolean sky)`
  > One section of our list, written by {@link #writeSection}.
- **L416-L416** [Javadoc] → `public static int chunkPacketFilter(int filter, Chunk chunk)`
  > {@code SPacketChunkData}: vanilla's "full chunk" filter means every section of an extended chunk.
- **L426-L426** [Javadoc] → `public static void blockChangedOutside(PlayerChunkMapEntry entry, PlayerChunkMap map, boolean sent, int x, int y, int z)`
  > {@code PlayerChunkMapEntry.blockChanged} for a y outside 0-255: kept here until the entry's next update.
- **L441-L441** [Javadoc] → `public static void flushOutside(PlayerChunkMapEntry entry)`
  > Start of {@code PlayerChunkMapEntry.update}: one block-change packet (and block entity) per pending change.
- **L466-L466** [Javadoc] → `public static volatile long sentOutside`
  > Block changes sent through the side list so far (read by the self-test).
- **L473-L473** [Javadoc] → `public static ExtendedBlockStorage sectionAt(World world, int x, int sectionY, int z)`
  > Nothirium: {@code WorldUtil.getSection(world, x, sectionY, z)}, by our slots.
- **L480-L480** [Javadoc] → `public static ExtendedBlockStorage sectionAt(Chunk chunk, int sectionY)`
  > Celeritas's {@code ClonedChunkSection.getChunkSection(chunk, sectionY)}, by our slots.
- **L488-L491** [Javadoc] → `public static ExtendedBlockStorage sectionAt(ExtendedBlockStorage[] sections, int sectionY)`
  > OptiFine's {@code RenderChunkUtils.getCountBlocks}: {@code sections[sectionY]} by our slots, null outside the
  > array (a vanilla world's 16 sections read as before).

### `HeightLayout`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightLayout.java`

- **L5-L5** [Javadoc] → `public static final int VANILLA_SECTIONS`
  > Sections of a vanilla chunk.
- **L7-L7** [Javadoc] → `public static final int EXTENDED_SECTIONS`
  > Sections of an extended chunk.
- **L9-L9** [Javadoc] → `public static final int EXTENDED_MIN_Y`
  > Lowest block y of an extended world.
- **L11-L11** [Javadoc] → `public static final int EXTENDED_MAX_Y`
  > One above the highest block y of an extended world.
- **L13-L13** [Javadoc] → `public static final int FIRST_LOW_SLOT`
  > First slot of the sections below y 0.
- **L16-L16** [Javadoc] → `public static final int OUTSIDE`
  > The slot of a y outside -64..319: larger than any section array, so a bounds check rejects it.
- **L22-L22** [Javadoc] → `public static int slot(int y)`
  > The storage slot holding block y, or {@link #OUTSIDE}.
- **L30-L30** [Javadoc] → `public static int sectionSlot(int sectionY)`
  > The storage slot of section y {@code sectionY} (block y >> 4, -4..19), or {@link #OUTSIDE}.
- **L38-L43** [Javadoc] → `public static int renderRegionY(int y)`
  > The y origin of OptiFine's render region holding block y: 0 at every height. OptiFine's Render Regions put a
  > render chunk's vertices in one buffer per 256x256 column, relative to the region's corner, and draw that
  > buffer from y 0; for the vertices it subtracts {@code y >> 8 << 8}, which is 0 only for y 0-255 (y -64..-1
  > gave -256, drawing the deep sections 256 blocks up in the sky; y 256-319 gave 256, drawing them 256 down).
- **L48-L48** [Javadoc] → `public static int slotBase(int slot)`
  > The lowest block y of a slot (what {@code ExtendedBlockStorage.getYLocation()} answers for it).
- **L53-L56** [Javadoc] → `public static int byHeight(int fromBottom, int length)`
  > The slot at height position {@code fromBottom} (0 is the lowest section) of a section array of the given length:
  > lets a vanilla loop that walks the array by index walk it by height instead.
- **L65-L69** [Javadoc] → `public static int listSection(int index, int lists)`
  > The vanilla section (0-15) nearest to entity list {@code index} of a chunk with {@code lists} entity lists
  > (indexed from the bottom: list 0 holds y -64 in an extended chunk, y 0 in a vanilla one): what a mod's 16-entry
  > per-section array should use for that list, the same section as {@code clamp(y >> 4, 0, 15)} picks for a y in it.
- **L75-L78** [Javadoc] → `public static int notBelow(int y)`
  > Patched in front of vanilla's {@code y >= 0} section guards: 0 (passes) for every y an extended world can hold,
  > so the guard that follows ({@code slot(y) < length}) decides; -1 below that.
- **L83-L83** [Javadoc] → `public static boolean inside(int y, int length)`
  > Whether block y has a slot in a section array of the given length.

### `HeightPacket`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightPacket.java`

- **L60-L60** [Javadoc] → `static boolean needed(World world)`
  > Whether players of this world need the packet: an extended overworld that is not a Caves &amp; Cliffs one.
- **L80-L80** [Javadoc] → `public static void onConnection(FMLNetworkEvent.ServerConnectionFromClientEvent event)`
  > The connection starts (server thread, before the join packet): told once, for the whole connection.
- **L104-L104** [Javadoc] → `public static void onConnect(FMLNetworkEvent.ClientConnectedToServerEvent event)`
  > A new connection: whatever the last server said no longer holds (it says so again, after this).
- **L110-L110** [Javadoc] → `public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event)`
  > The client left the server: the next one says for itself.

### `HeightWorld`

`src/main/java/com/canoestudio/retrofuturelushcave/height/HeightWorld.java`

- **L5-L5** [Javadoc] → `int retrofuturelushcave$minY()`
  > The lowest block y.
- **L8-L8** [Javadoc] → `int retrofuturelushcave$maxY()`
  > One above the highest block y.
- **L11-L11** [Javadoc] → `void retrofuturelushcave$setHeight(int minY, int maxY)`
  > Sets the world's range; called once, while the world is constructed, before its first chunk exists.

### `Heights`

`src/main/java/com/canoestudio/retrofuturelushcave/height/Heights.java`

- **L12-L15** [Javadoc] → `private static final boolean WORLD_PATCHED`
  > Whether {@code World} carries {@link HeightWorld}. False when the coremod did not run or its World patch was
  > skipped; then no world is ever extended and the cast below is never reached.
- **L21-L25** [Javadoc] → `private static final boolean CUBIC`
  > Whether Cubic Chunks is installed (its API on the class path). The coremod refuses to run with it, so then no
  > world is patched, and a Caves &amp; Cliffs world is a cubic one ({@code cubic.CubicSupport}) whose range is Cubic
  > Chunks' own.
- **L29-L29** [Javadoc] → `public static int minY(World world)`
  > The lowest block y of the world: -64 in an extended world (or a cubic Caves &amp; Cliffs one), else 0.
- **L40-L40** [Javadoc] → `public static int maxY(World world)`
  > One above the highest block y: 320 in an extended world (or a cubic Caves &amp; Cliffs one), else 256.
- **L51-L51** [Javadoc] → `public static int topY(World world)`
  > The highest block y.
- **L56-L60** [Javadoc] → `public static boolean isExtended(World world)`
  > Whether the world's chunks are the coremod's extended ones (24 sections, {@link HeightLayout}): the patched
  > sites, the section slots and Backport Core's waterlogging store go by this. False in a cubic world, whose
  > columns keep vanilla's 16 slots and whose blocks live in Cubic Chunks' cubes.
- **L65-L65** [Javadoc] → `public static boolean isTall(World world)`
  > Whether the world builds outside 0-255: an extended world, or a cubic Caves &amp; Cliffs one (-64 to 319).
- **L70-L70** [Javadoc] → `public static int sections(World world)`
  > Length of a chunk's section array in this world: 24 when extended, else 16.
- **L75-L75** [Javadoc] → `public static int slot(World world, int y)`
  > The storage slot of block y in this world's chunks, or -1 when the world has no such height.
- **L81-L81** [Javadoc] → `public static boolean inside(World world, int y)`
  > Whether the world holds blocks at height y.
- **L90-L90** [Javadoc] → `public static int maskHeight(int height, World world)`
  > {@code Chunk.relightBlock}: vanilla masks the stored height with 255; an extended height is a full int.
- **L95-L95** [Javadoc] → `public static int minSection(World world)`
  > The lowest section y ({@code minY >> 4}).
- **L100-L100** [Javadoc] → `public static int maxSection(World world)`
  > One above the highest section y ({@code maxY >> 4}).
- **L105-L105** [Javadoc] → `public static int topSectionMiddle(World world)`
  > {@code RenderGlobal.setupTerrain}: the middle of the top render chunk (vanilla's 248).
- **L110-L110** [Javadoc] → `public static int bottomSectionMiddle(World world)`
  > {@code RenderGlobal.setupTerrain}: the middle of the bottom render chunk (vanilla's 8).
- **L115-L115** [Javadoc] → `public static double voidY(World world)`
  > {@code Entity.onEntityUpdate}: the void starts 64 blocks below the world's bottom (y -64 in vanilla).
- **L120-L124** [Javadoc] → `public static int belowBottom(World world)`
  > {@code Chunk.getPrecipitationHeight}: "no block in this column", one below the world's bottom (vanilla's -1).
  > Vanilla's -1 is also the answer for a column topped at y -2 (that block's y + 1) once the walk goes below 0,
  > and its loop then never ends; nothing in the world answers {@code minY - 1}.
- **L129-L129** [Javadoc] → `public static int aboveBottom(World world)`
  > {@code EntityFallingBlock.onUpdate}: one above the world's bottom (vanilla's 1).
- **L134-L137** [Javadoc] → `public static int minYOf(net.minecraft.world.IBlockAccess access)`
  > The lowest block y of what pathfinding reads: a world, or the {@code ChunkCache} it builds over one (its world's);
  > 0 for anything else, as vanilla.
- **L148-L148** [Javadoc] → `public static int aboveBottomOf(net.minecraft.world.IBlockAccess access)`
  > {@code WalkNodeProcessor.getPathNodeType}'s floor check: one above the bottom (vanilla's 1).
- **L170-L170** [Javadoc] → `public static int relightChecks(Chunk chunk)`
  > A chunk's relight round-robin length: 256 columns per section ({@code 4096} in a vanilla chunk).
- **L175-L175** [Javadoc] → `public static int chunkSections(Chunk chunk)`
  > A chunk's section count, for its relight round robin.
- **L180-L180** [Javadoc] → `public static int chunkSectionsTimes16(Chunk chunk)`
  > Columns times sections of a chunk's relight round robin ({@code 256} in a vanilla chunk).
- **L185-L190** [Javadoc] → `public static int spawnY(Random random, int bound, World world)`
  > {@code WorldEntitySpawner.getRandomChunkPosition}: the height a spawn attempt tries. Vanilla draws
  > {@code nextInt(bound)}, from y 0; an extended world draws from its bottom, as 1.18 does. One draw either way.
  > In an extended dimension ({@code height.dimensions}, terrain from y 0 up) the draws below 0 find empty space
  > unless something was built there, so its mobs come a little less often (the user's choice, 2026-12-01).
- **L196-L200** [Javadoc] → `public static int buildLimit(MinecraftServer server, EntityPlayerMP player)`
  > {@code NetHandlerPlayServer}: the build limit for a player's world. The server's {@code max-build-height}
  > (256 at most) stays the limit everywhere but an extended world, whose limit is its top when the setting is at
  > vanilla's maximum.

### `IdsCompat`

`src/main/java/com/canoestudio/retrofuturelushcave/height/IdsCompat.java`

- **L36-L36** [Javadoc] → `private static final Map<File, int[]> LOST`
  > Sections kept aside per world directory this session (logged once each).
- **L38-L38** [Javadoc] → `private static final Map<Chunk, byte[]> GENERATED`
  > Biomes our generator made, for chunks not yet in the world (server thread).
- **L41-L41** [Javadoc] → `private static boolean present`
  > REID/JEID's palette handled in our save code (resolved, and the round trip passed).
- **L43-L43** [Javadoc] → `private static boolean biomes`
  > REID/JEID's int biome array reachable (independent of extended height: the generator writes biomes anyway).
- **L45-L45** [Javadoc] → `private static String refusal`
  > Why REID/JEID's palette cannot be handled, or null.
- **L52-L52** [Javadoc] → `private static Method setAdd2`
  > REID's NEID-format {@code Add2} (not in JEID).
- **L63-L63** [Javadoc] → `public static boolean present()`
  > Whether REID or JEID is installed and its palette is handled by our save code.
- **L73-L76** [Javadoc] → `static void init()`
  > Pre-init, before extended height is decided: resolves REID/JEID's interfaces and round-trips a section through
  > our save code. Registers the biome hook when their int biome array is reachable.
- **L103-L103** [Javadoc] → `static String refusal()`
  > Why extended height cannot run with the installed REID/JEID, or null (not installed, or handled).
- **L156-L156** [Javadoc] → `private static String roundTrip()`
  > Our save code on a section of many states (more than 256, so the palette needs two bytes) and back.
- **L204-L204** [Javadoc] → `static void writePalette(BlockStateContainer data, NBTTagCompound tag)`
  > After {@code getDataForNBT}: the palette it left in the container, as their own save code writes it.
- **L219-L219** [Javadoc] → `static void readPalette(BlockStateContainer data, NBTTagCompound tag)`
  > Before {@code setDataFromNBT}: the section's palette (and REID's {@code Add2}), as their own read code sets them.
- **L234-L238** [Javadoc] → `static boolean paletteLost(NBTTagCompound level, NBTTagCompound section)`
  > Whether a section of our list was written by Caves &amp; Cliffs 1.1.5 or older under REID/JEID: no palette, in a
  > chunk whose vanilla sections have one (they wrote it, and their {@code getDataForNBT} always makes one). Its
  > {@code Blocks} are palette indices whose palette was never saved.
- **L252-L255** [Javadoc] → `static void keepLost(Chunk chunk, NBTTagList sections)`
  > Keeps the sections {@link #paletteLost} found, untouched, in {@code <world>/retrofuturelushcave_lost_sections/}
  > (the first copy of each chunk is never overwritten), so nothing that a later repair could use is destroyed.
- **L293-L296** [Javadoc] → `public static byte[] biomeBytes(Chunk chunk)`
  > A chunk's biomes as vanilla's byte array ({@code z << 4 | x}; 255 = not set): the chunk's own array, or with
  > REID/JEID a copy of its int array (ids above 255 wrap, as everything here that reads bytes did before).
- **L309-L309** [Javadoc] → `public static byte[] biomeBytes(NBTTagCompound level)`
  > A saved chunk's {@code Level.Biomes}: bytes as vanilla writes them, or REID/JEID's int array; null if absent.
- **L326-L326** [Javadoc] → `public static int[] intBiomes(Chunk chunk)`
  > REID/JEID's int biome array of a chunk (the live array); with neither installed, the bytes as ints.
- **L343-L347** [Javadoc] → `public static void generated(Chunk chunk, byte[] ids)`
  > Our generator's biomes for a chunk it just made ({@code generateChunk}). Vanilla keeps the bytes it wrote; with
  > REID/JEID they go into the int array now and again once the chunk is in the world, after their own
  > post-generation fill from the biome provider has run ({@link #onChunkLoad}).
- **L372-L372** [Javadoc] → `public static void onChunkLoad(ChunkEvent.Load event)`
  > {@code ChunkProviderServer.provideChunk}'s {@code onLoad}: after their fill, puts our biomes back.

### `PaperFixesCheck`

`src/main/java/com/canoestudio/retrofuturelushcave/height/PaperFixesCheck.java`

- **L23-L23** [Javadoc] → `static String missed(java.util.List<String> missed)`
  > The refusal for a missed PaperFixes site.
- **L29-L29** [Javadoc] → `static String unpatched(ClassLoader loader)`
  > Why extended height cannot run with the installed PaperFixes, or null (not installed, options off, or patched).
- **L58-L58** [Javadoc] → `private static boolean option(String name)`
  > One of PaperFixes' performance options (true if it cannot be read: then its mixin applies by default).

### `PhosphorHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/PhosphorHooks.java`

- **L20-L20** [Javadoc] → `public static long encode(long x, long y, long z)`
  > {@code LightingEngine.encodeWorldCoord(long, long, long)} (the {@code BlockPos} overload calls it).
- **L25-L25** [Javadoc] → `public static BlockPos.MutableBlockPos decode(BlockPos.MutableBlockPos pos, long key)`
  > {@code LightingEngine.decodeWorldCoord(MutableBlockPos, long)}.
- **L30-L30** [Javadoc] → `public static int yShift()`
  > {@code LightingEngine.<clinit>}: the neighbor shifts' y shift.
- **L35-L35** [Javadoc] → `public static int xShift()`
  > {@code LightingEngine.<clinit>}: the neighbor shifts' x shift.
- **L40-L40** [Javadoc] → `public static long chunkMask()`
  > {@code LightingEngine.mChunk}.
- **L45-L45** [Javadoc] → `public static boolean outside(long key, World world)`
  > {@code LightingEngine.fetchNeighborDataFromCursor}: {@code (key & yCheck) != 0}.
- **L50-L55** [Javadoc] → `public static Chunk inWorld(@Nullable Chunk chunk, World world, BlockPos pos)`
  > {@code LightingEngine.processLightUpdatesForTypeInner}: a queued position's chunk, or null (skipped, as an
  > unloaded chunk is) when the position is outside the world's height. Phosphor's {@code World.checkLightFor}
  > enqueues any position; its own key garbles such a y into one inside, a wide key keeps it, and the section read
  > would throw.
- **L61-L61** [Javadoc] → `public static int flagMask(int sectionY, World world)`
  > {@code LightingHooks}: {@code 1 << sectionY}, a section's boundary flag bit.
- **L66-L66** [Javadoc] → `public static int flagBottom(int bit, World world)`
  > {@code LightingHooks.scheduleRelightChecksForBoundary}: {@code bit << 4}.
- **L71-L71** [Javadoc] → `public static int flagTop(int bit, World world)`
  > {@code LightingHooks.scheduleRelightChecksForBoundary}: {@code (bit << 4) + 15}.

### `ValkyrieCheck`

`src/main/java/com/canoestudio/retrofuturelushcave/height/ValkyrieCheck.java`

- **L22-L22** [Javadoc] → `static String unpatched()`
  > Why extended height cannot run with the installed Valkyrie, or null (not installed, or patched).
- **L39-L39** [Javadoc] → `private static boolean optiFine()`
  > Valkyrie's own answer (Red Core's {@code OptiNotFine}), so the two agree; false if it cannot be asked.

### `WorldTypeCavesAndCliffs`

`src/main/java/com/canoestudio/retrofuturelushcave/height/WorldTypeCavesAndCliffs.java`

- **L36-L36** [Javadoc] → `public boolean isCustomizable()`
  > Create World's Customize button: the vanilla presets and the modded biomes ({@code client.CustomizeWorldScreen}).
- **L48-L48** [Javadoc] → `static final class Generator extends ChunkGeneratorOverworld`
  > Vanilla's overworld generator, then the sections below y 0.
- **L79-L82** [Javadoc] → `static void fillBelowZero(Chunk chunk, boolean sky)`
  > Fills y -64..-1 of a freshly generated chunk: bedrock at -64, stone above. Written straight into the four
  > sections (slots 20-23); their sky light stays 0, which is right under solid stone, so no relight is needed.

### `AiPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/AiPatches.java`

- **L35-L35** [Javadoc] → `private static InsnList aboveBottomOf(int var)`
  > {@code Heights.aboveBottomOf(access)}, the access being local {@code var}.
- **L40-L40** [Javadoc] → `private static InsnList minYOfBlockaccess()`
  > {@code Heights.minYOf(this.blockaccess)} in a node processor.
- **L51-L51** [Javadoc] → `private static void floorCheck(ClassPatch patch, MethodNode m)`
  > {@code getPathNodeType(access, x, y, z)}: {@code y >= 1} (y is local 3) becomes one above the bottom.

### `AlfheimPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/AlfheimPatches.java`

- **L50-L50** [Javadoc] → `static FieldInsnNode own(ClassNode node, String mcp, String srg)`
  > {@code getfield} of one of the class's own fields (by either name), as the class declares it; null if none.
- **L60-L63** [Javadoc] → `static boolean headRedirect(MethodNode m, InsnList head)`
  > Puts {@code head} (which ends in a return) in front of the method's body, which stays as unreachable code behind
  > a frame. Only when the body does not open with a frame of its own (two frames on one offset are invalid).
- **L75-L75** [Javadoc] → `static final class LightingEnginePatch extends ClassPatch`
  > {@code dev.redstudio.alfheim.lighting.LightingEngine}: A1-A7.
- **L156-L156** [Javadoc] → `static final class ChunkMixinPatch extends ClassPatch`
  > {@code dev.redstudio.alfheim.mixin.ChunkMixin}: A8-A13, A15.
- **L260-L260** [Javadoc] → `private void flagMask(MethodNode m, String id, int var)`
  > {@code iconst_1; iload var; ishl} becomes {@code AlfheimHooks.flagMask(var, world)}.
- **L274-L278** [Javadoc] → `static final class ChunkCacheMixinPatch extends ClassPatch`
  > {@code dev.redstudio.alfheim.mixin.ChunkCacheMixin} (A14): its {@code getLightForExt} overwrite reads the state
  > and asks it for the light through patched {@code ChunkCache}/{@code World} methods; no height of its own. Checked,
  > not changed: any other body is a miss.

### `Asm`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/Asm.java`

- **L20-L20** [Javadoc] → `public static final String HEIGHTS`
  > Where every patched site calls.
- **L29-L33** [Javadoc] → `public static volatile boolean srg`
  > True in a real instance, where Minecraft's members have SRG names; false in the dev environment (MCP names).
  > Set by the loading plugin from FML's {@code runtimeDeobfuscationEnabled}; matching accepts either, this only
  > picks the name of a member a patch emits.
- **L39-L39** [Javadoc] → `public static String n(String mcp, String srg)`
  > The emitted name of a member: SRG in an instance, MCP in dev.
- **L44-L44** [Javadoc] → `public interface P`
  > One instruction test.
- **L53-L53** [Javadoc] → `public static P iload(final int var)`
  > An int load of a given local, or of any local when {@code var < 0}.
- **L66-L66** [Javadoc] → `public static P icst(final int value)`
  > An int constant, in whatever form javac chose.
- **L87-L87** [Javadoc] → `public static P getY()`
  > {@code BlockPos.getY()} through any owner (BlockPos, MutableBlockPos, Vec3i).
- **L92-L92** [Javadoc] → `public static P zeroJump()`
  > One of the zero-compare jumps.
- **L122-L122** [Javadoc] → `public static AbstractInsnNode next(AbstractInsnNode n)`
  > The next real instruction after {@code n}, or null.
- **L127-L127** [Javadoc] → `public static AbstractInsnNode at(AbstractInsnNode n, int k)`
  > The real instruction {@code k} steps after {@code n} (0 is {@code n}).
- **L136-L136** [Javadoc] → `public static List<AbstractInsnNode> find(MethodNode m, P... pattern)`
  > Every place in the method where the pattern starts; each result is the pattern's first instruction.
- **L162-L162** [Javadoc] → `public static void replace(MethodNode m, AbstractInsnNode n, InsnList with)`
  > Replaces one instruction by a list (which may be empty).
- **L192-L192** [Javadoc] → `public static MethodInsnNode slot()`
  > {@code HeightLayout.slot(int)}: replaces {@code iconst_4; ishr} on a y.
- **L197-L197** [Javadoc] → `public static InsnList worldInt(InsnList pushWorld, String heightsMethod)`
  > Pushes the world, then calls a {@code (World)I} method of Heights on it.
- **L203-L203** [Javadoc] → `public static InsnList self()`
  > {@code aload 0}
- **L208-L208** [Javadoc] → `public static InsnList selfField(String owner, String name, String desc)`
  > {@code aload 0; getfield owner.name}
- **L217-L217** [Javadoc] → `public static int twoOperand(int zeroJump)`
  > The comparing jump that replaces a zero-compare jump ({@code IFLT} becomes {@code IF_ICMPLT}, ...).
- **L237-L240** [Javadoc] → `public static void compareWith(MethodNode m, AbstractInsnNode zeroJump, InsnList push)`
  > Turns a compare-with-zero jump ({@code y < 0}) into a compare with the value {@code push} leaves on the stack
  > ({@code y < minY}): the pushed value goes in front of the jump, which becomes its two-operand form.
- **L246-L246** [Javadoc] → `public static void shiftToSlot(MethodNode m, AbstractInsnNode iconst4)`
  > Replaces {@code iconst_4; ishr} (starting at {@code iconst4}) with {@code HeightLayout.slot(int)}.

### `ChangesTransformer`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ChangesTransformer.java`

- **L40-L40** [Javadoc] → `public static final String[] COMMON`
  > Every target with its side: true for client-only classes.
- **L44-L44** [Javadoc] → `public static final Map<String, Boolean> APPLIED`
  > Each target class once patched in the running game; the self-test reads it.
- **L68-L68** [Javadoc] → `static byte[] patch(String target, byte[] bytes)`
  > @return the patched class, or null when the class is not a target or not of the expected shape
- **L97-L97** [Javadoc] → `public static byte[] patchForTest(String target, byte[] bytes)`
  > For the self-test: the class as given, patched (null when it would be left alone), without loading anything.
- **L122-L122** [Javadoc] → `private static byte[] cart(byte[] bytes)`
  > Minecarts in water (1.17).
- **L148-L148** [Javadoc] → `private static byte[] item(byte[] bytes)`
  > Shulker box items spill their contents when destroyed (1.17).
- **L161-L161** [Javadoc] → `private static byte[] mycelium(byte[] bytes)`
  > Plants on mycelium (1.17): {@code canSustainPlant} is super's answer through the hook.
- **L186-L186** [Javadoc] → `private static byte[] net(byte[] bytes)`
  > Anvil names of 50 characters (1.17): the server's limit.
- **L199-L202** [Javadoc] → `private static byte[] living(byte[] bytes)`
  > Zombies leave glow ink sacs on the ground (1.17.1's {@code Zombie.wantsToPickUp}): in {@code
  > updateEquipmentIfNeeded}, {@code canEquipItem}'s answer goes through a hook with the mob and the item entity.
- **L216-L216** [Javadoc] → `private static byte[] gui(byte[] bytes)`
  > Absorption hearts under Poison and Wither (1.17).
- **L231-L231** [Javadoc] → `private static byte[] playerSP(byte[] bytes)`
  > Sprinting past walls (1.18).
- **L245-L249** [Javadoc] → `private static byte[] biped(byte[] bytes)`
  > The spyglass's third-person pose (1.17): {@code ModelBiped.setRotationAngles} calls {@code SpyglassPose.pre(this,
  > entity)} at its head, where every parameter is live, and {@code SpyglassPose.post(this)} before every return
  > (only {@code this}). The hooks pose only an entity holding a spyglass up.
- **L273-L273** [Javadoc] → `public static List<String> targets(boolean client)`
  > The names, for the self-test's report.

### `ChunkPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ChunkPatch.java`

- **L25-L25** [Javadoc] → `private static final String POPULATING`
  > Forge's own static field (not obfuscated): the chunk being populated, else null.
- **L29-L29** [Javadoc] → `static final String GENERATE_WORLD_DESC`
  > {@code GameRegistry.generateWorld(int, int, World, IChunkGenerator, IChunkProvider)}.
- **L227-L233** [Javadoc] → `private void oreHeights(ClassNode node)`
  > Stream O2: {@code Chunk.populate} runs other mods' world generators through {@code ores.OreHeights.generateWorld}
  > (same arguments), which calls Forge's own {@code GameRegistry.generateWorld} outside a Caves &amp; Cliffs world.
  > Galacticraft's coremod has already swapped that call for its own {@code TransformerHooks.otherModGenerate}
  > (same arguments): that call stays, and {@link ModCompatPatches.GalacticraftGeneratePatch} points the
  > {@code GameRegistry.generateWorld} inside it at {@code OreHeights} instead.
- **L257-L257** [Javadoc] → `private static InsnList minus(InsnList value)`
  > The list, then {@code isub}.
- **L263-L263** [Javadoc] → `private void slots(MethodNode m, String id, int count)`
  > Every {@code storageArrays[v >> 4]} of the method (exactly {@code count}) indexes by slot instead.
- **L294-L294** [Javadoc] → `private static InsnList chunkInt(String name)`
  > {@code Heights.<name>(this)}, a {@code (Chunk)I} method.

### `ClassPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ClassPatch.java`

- **L14-L14** [Javadoc] → `public final String target`
  > Dotted class name.
- **L23-L23** [Javadoc] → `protected ClassPatch(String target, String label)`
  > With a report label of its own, for a class whose simple name another patch's target already has.
- **L29-L29** [Javadoc] → `protected abstract void apply(ClassNode node)`
  > Finds and applies every site, recording each with {@link #site} or {@link #expect}.
- **L32-L36** [Javadoc] → `protected boolean modCompat()`
  > A patch of another mod's own code that only makes that mod work with the extra height (package
  > {@code height.compat}): its sites go to the mod-compat report, and a miss leaves that class as the mod wrote it
  > while extended height stays on.
- **L67-L67** [Javadoc] → `protected final boolean site(String id, boolean found)`
  > Records one site as found or not.
- **L85-L88** [Javadoc] → `protected final List<AbstractInsnNode> expect(String id, MethodNode m, int count, Asm.P... pattern)`
  > The matches of a pattern in a method, recorded as one site that is found when there are exactly {@code count}
  > matches. Returns no matches when the site is missed, so callers can apply whatever comes back.
- **L103-L106** [Javadoc] → `protected final void range(MethodNode m, String id, int mins, int maxes, java.util.function.Supplier<org.objectweb.asm.tree.InsnList> pushWorld)`
  > The usual range check: {@code pos.getY() <cmp> 0} becomes a compare with the world's bottom ({@code mins}
  > matches), and {@code pos.getY() <cmp> 256} with its top ({@code maxes} matches).
- **L119-L119** [Javadoc] → `protected final MethodNode method(ClassNode node, String mcp, String srg, String desc)`
  > A method that must exist, recorded as a site of its own when it does not.

### `ClientPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ClientPatches.java`

- **L27-L27** [Javadoc] → `static final class NetHandlerPlayClientPatch extends ClassPatch`
  > {@code NetHandlerPlayClient.handleChunkData}: re-renders the chunk's whole height, not 0-256.
- **L51-L51** [Javadoc] → `static final class WorldClientPatch extends ClassPatch`
  > {@code WorldClient.doPreChunk}: an unloaded chunk re-renders its whole height.
- **L69-L72** [Javadoc] → `static final class ViewFrustumPatch extends ClassPatch`
  > {@code ViewFrustum}: as many render chunks high as the world has sections, render chunk {@code i} (from the
  > bottom) at y {@code minY + 16 i}.
- **L137-L140** [Javadoc] → `static final class RenderGlobalPatch extends ClassPatch`
  > {@code RenderGlobal}: the neighbour walk stays inside the world's height, and a camera above or below the world
  > starts from its top or bottom render chunks.
- **L221-L221** [Javadoc] → `static final class Variant`
  > The matches of whichever of a site's two variants a class has.
- **L224-L224** [Javadoc] → `final boolean optifine`
  > True when the second (OptiFine's) variant was found.
- **L233-L237** [Javadoc] → `static Variant variant(ClassPatch patch, String id, MethodNode m, int vanillaCount, P[] vanilla, int optifineCount, P[] optifine)`
  > A site with a vanilla and an OptiFine variant: found when exactly one of them has its exact count of matches
  > and the other none; the report names the variant ({@code id (OptiFine)}). No OptiFine detection by class
  > name: the bytecode decides.
- **L255-L260** [Javadoc] → `static final class OptiFineChunkVisibilityPatch extends ClassPatch`
  > OptiFine (O6): {@code ChunkVisibility.getMaxChunkY(world, entity, renderDistance)}, which lowers setupTerrain's
  > maxChunkY to the highest non-empty section around the player, reads section slots as heights (slots 20-23,
  > our y -64..-1, are always stone). In an extended world it answers the world's top (nothing culled: OptiFine's
  > "chunk visibility" saving is given up there); in any other world its own body runs.
- **L282-L286** [Javadoc] → `static final class OptiFineRenderChunkUtilsPatch extends ClassPatch`
  > OptiFine (O7): {@code RenderChunkUtils.getCountBlocks(renderChunk)}, which sizes Render Regions' buffers, reads
  > {@code chunk.getBlockStorageArray()[y >> 4]}, which throws for a render chunk below 0: it reads our slot instead
  > ({@code HeightHooks.sectionAt(sections, sectionY)}, null outside the array, as an empty section).
- **L309-L316** [Javadoc] → `static final class RenderChunkPatch extends ClassPatch`
  > {@code RenderChunk.preRenderBlocks}: with OptiFine's Render Regions on, a render chunk's vertices are written
  > relative to its region's corner {@code (x >> 8 << 8, y >> 8 << 8, z >> 8 << 8)}, but the region is drawn from
  > y 0. The y term is 0 for y 0-255 only: below 0 it is -256, which drew every section from y -64 to -1 256 blocks
  > up (caves floating over the mountains), and above 255 it drew y 256-319 inside the ground. The y term becomes
  > {@code HeightLayout.renderRegionY}, 0. Vanilla's method has no regions (its {@code setTranslation(-x, -y, -z)}
  > is right at every height): nothing to patch then.
- **L347-L347** [Javadoc] → `private static boolean frameAtHead(MethodNode m)`
  > Whether a frame already stands before the method's first instruction (a jump back to it).
- **L357-L360** [Javadoc] → `static final class EntityRendererPatch extends ClassPatch`
  > {@code EntityRenderer.updateFogColor}: the fog darkens toward black near the bottom of the world, measured from
  > the world's bottom as in 1.18 ({@code (y - minY) * voidFogFactor}) instead of from y 0.
- **L380-L380** [Javadoc] → `static final class CeleritasManagerPatch extends ClassPatch`
  > Celeritas: its render section manager covers the world's sections, not 0-16.
- **L412-L412** [Javadoc] → `static final class CeleritasSlicePatch extends ClassPatch`
  > Celeritas: {@code WorldSlice.prepare} reads {@code chunk.getBlockStorageArray()[sectionY]}: by our slots.
- **L437-L437** [Javadoc] → `static final class CeleritasSectionPatch extends ClassPatch`
  > Celeritas: {@code ClonedChunkSection.getChunkSection(chunk, sectionY)} reads our slots (negative y: 20-23).
- **L459-L463** [Javadoc] → `static final class EntityCullingAccessPatch extends ClassPatch`
  > Entity Culling (meldexun; RLCraft): its ray tracer's {@code CachedBlockAccess.getChunkSection(x, sectionY, z)}
  > reads {@code chunk.getBlockStorageArray()[sectionY]}, which throws for a section below 0 once the world's
  > build height lets the ray get there; it reads our slot instead (null outside the world, as an empty section).
- **L496-L496** [Javadoc] → `private static P sectionY()`
  > {@code getSectionY()} on a render chunk, through the class or the interface.
- **L502-L502** [Javadoc] → `private static InsnList nothiriumWorldInt(String name)`
  > {@code Heights.<name>(WorldUtil.getWorld())}: the client world's section range.
- **L508-L508** [Javadoc] → `static final class NothiriumWorldUtilPatch extends ClassPatch`
  > {@code WorldUtil.getSection(world, x, sectionY, z)}: by our slots (the original allows 0-15 only).
- **L530-L530** [Javadoc] → `static final class NothiriumRenderChunkPatch extends ClassPatch`
  > {@code RenderChunk.markDirty}: a render chunk outside the world height is all visible (not outside 0-15).
- **L548-L548** [Javadoc] → `static final class NothiriumDirectionPatch extends ClassPatch`
  > {@code Direction.UP/DOWN.isFaceCulled}: the faces at the world top and bottom section, not 15 and 0.

### `HeightTransformer`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/HeightTransformer.java`

- **L9-L9** [Javadoc] → `public final class HeightTransformer implements IClassTransformer`
  > Hands each target class to its patch. Everything else passes through untouched.
- **L26-L31** [Javadoc] → `public static ClassPatch[] modCompat()`
  > The patches of other mods' own code that assumes y 0-255 (plan {@code docs/streams/moddedores.md}, O3; hooks in
  > {@code height.compat}). Apart from {@link #all}: those classes exist only with their mod installed (so neither
  > the start-up load check nor the offline drift check knows them), and a miss leaves that class as its mod wrote
  > it without turning extended height off. Both sides.
- **L54-L54** [Javadoc] → `public static ClassPatch[] all(boolean client)`
  > Every patch for one side; the self-test and the offline drift check use the same list.
- **L114-L114** [Javadoc] → `public static Map<String, Boolean> targets(boolean client)`
  > The patched classes by name, for the start-up check that loads each one.
- **L136-L140** [Javadoc] → `private static final String DUMP`
  > {@code -Dretrofuturelushcave.height.dump=<dir>}: each target class is written there as this transformer
  > receives it (after every earlier transformer, OptiFine's class replacements included), to read the code a
  > pack's other mods leave when a site is not found.

### `ModCompatPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ModCompatPatches.java`

- **L58-L58** [Javadoc] → `abstract static class ModPatch extends ClassPatch`
  > The base of every mod-compat patch.
- **L70-L73** [Javadoc] → `static final class QuarryPatch extends ModPatch`
  > {@code buildcraft.builders.tile.TileQuarry}: the mining box bottom BuildCraft clamps to a hard-coded 0 becomes the
  > world's bottom (B1), and a saved box whose bottom is 0 only because of that clamp is lowered at load (B2).
- **L156-L160** [Javadoc] → `static final class SpringPopulatePatch extends ModPatch`
  > {@code buildcraft.core.gen.SpringPopulate}: water springs look for bedrock in layers 0-4 of the world (B3).
  > {@code for (i = 0; i < 5; i++) { pos = new BlockPos(x, i, z); ... y = i > 0 ? i : i - 1; ... }}: both the
  > searched y and the spring's y are offset by the world's bottom.
- **L191-L194** [Javadoc] → `static final class InjectorPatch extends ModPatch`
  > {@code mod.akrivus.kagic.blocks.BlockInjector}: the y-5 floor in its three methods becomes the world's bottom + 5
  > (K1), and the "a seed is already there" 256 becomes 1024 (K2), which a taller world needs to land below the floor.
- **L247-L250** [Javadoc] → `static final class InjectorResultPatch extends ModPatch`
  > {@code mod.akrivus.kagic.util.injector.InjectorResult.create}: the depth bonus is {@code min(1, depth / y)}; y
  > counts as at least 6 (KAGIC's lowest seed in a 0-255 world), so it never divides by 0 or a negative y (K3).
- **L268-L268** [Javadoc] → `static final class MeteorRubyTickPatch extends ModPatch`
  > {@code mod.akrivus.kagic.init.ModEvents.onWorldTick}: meteor rubies fall from the world's top, not 256 (K4).
- **L287-L287** [Javadoc] → `static final class MeteorRubyCommandPatch extends ModPatch`
  > {@code mod.akrivus.kagic.command.CommandMeteorRuby}: {@code /meteorruby} drops it from the world's top (K4).
- **L323-L328** [Javadoc] → `/** * Open Terrain Generator 1.12 (v9)`
  > Not another mod's code, but patched the same soft way: {@code MapGenStructure.recursiveGenerate} hands each new
  > structure start to {@code upgrade.StructureGuard}, which empties a start that would lie in or reach into an old
  > chunk of an upgraded world (1.18 starts no structure in an old chunk). A miss only means no world can be
  > upgraded this session ({@code /cavesandcliffs upgradeworld} says so).
- **L329-L335** [Javadoc] → `static final class OtgMaterialPatch extends ModPatch`
  > Open Terrain Generator 1.12 (v9) {@code com.pg85.otg.forge.world.ForgeWorld.getMaterial}: it answers null for y
  > 256 and up, which its snow and ice pass does not expect (anything built above 255 beside a chunk OTG populates
  > crashed the server). At the method's start, y &gt;= 256 now returns {@code OtgHooks.above}: the block there as
  > OTG's material, air where it is not loaded. A 0-255 world never builds there, so nothing changes for it. The
  > inserted code reads only the method's own parameters and {@code this}.
- **L401-L406** [Javadoc] → `static final String GC_HOOKS`
  > {@code com.dhanantry.scapeandrunparasites.world.SRPWorldEntitySpawner} (Scape and Run: Parasites 1.9.21): SRP's
  > own spawner, on by default ("Evolution Custom Spawner"), picks each attempt's height in
  > {@code getRandomChunkPosition}, a copy of vanilla's that draws from 0, so parasites never spawned below y 0. The
  > draw becomes {@code ParasitesHooks.spawnY}, the same change as vanilla's spawner gets (S1).
- **L409-L415** [Javadoc] → `static final class GalacticraftGeneratePatch extends ModPatch`
  > Galacticraft Legacy 4.0.x: its coremod swaps {@code Chunk.populate}'s {@code GameRegistry.generateWorld} for
  > {@code TransformerHooks.otherModGenerate} (same arguments), which skips space stations and logs a failing
  > generator, then calls {@code GameRegistry.generateWorld} itself. That inner call goes to {@code OreHeights}, as
  > {@code Chunk.populate}'s own does without Galacticraft ({@code ChunkPatch.oreHeights}). A miss leaves other mods'
  > ores in y 0-255 only.
- **L459-L462** [Javadoc] → `private void applyFloors(ClassNode node)`
  > SRP 1.10's {@code SRPWorldEntitySpawner}: the draw is {@code 1 + nextInt(max(2, height - 2) - 1 + 1)} and the
  > ground and water searches start at y 1. Each constant 1 becomes {@code ParasitesHooks.floor(1, world)}.
- **L498-L502** [Javadoc] → `static final class ParasitesSpawner110Patch extends ParasitesSpawnerPatch`
  > {@code com.dhanantry.scapeandrunparasites.world.SRPWorldParasiteSpawner} (SRP 1.10): the spawner SRP 1.10's world
  > tick runs. Its {@code getRandomChunkPosition} is the same copy of vanilla's as 1.9.21's old spawner, so it gets
  > the same {@code ParasitesHooks.spawnY} draw.
- **L511-L516** [Javadoc] → `static final class MowzieGenHeightPatch extends ModPatch`
  > {@code com.bobmowzie.mowziesmobs.server.world.MowzieWorldGenerator} (Mowzie's Mobs 1.5.x): the ground search the
  > Frostmaw and the Barakoa villages are placed by, {@code findGenHeight}, becomes {@code MowzieHooks.findGenHeight}
  > (same arguments), which is Mowzie's own search outside a world with 1.18's terrain. The old body stays behind a
  > frame as unreachable code.

### `PaperFixesPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PaperFixesPatches.java`

- **L23-L23** [Javadoc] → `static void widen(ClassPatch patch, MethodNode m, String id, int yVar, int reads)`
  > {@code y < 0} becomes {@code y < -64}, {@code y >= 256} becomes {@code y >= 320}, the reads by our slots.
- **L39-L39** [Javadoc] → `static final class PathingChunkCachePatch extends ClassPatch`
  > {@code me.elephant1214.paperfixes.mixin.common.lithium.pathing_chunk_cache.ChunkCacheMixin.getBlockState}.
- **L56-L56** [Javadoc] → `static final class WalkNodeProcessorPatch extends ClassPatch`
  > {@code me.elephant1214.paperfixes.mixin.common.lithium.path_node_cache.WalkNodeProcessorMixin}.

### `PatchReport`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PatchReport.java`

- **L24-L27** [Javadoc] → `private static final Map<String, Boolean> COMPAT`
  > The sites of the mod-compat patches (other mods' own code, {@code height.compat}), kept apart: a miss there
  > leaves that one class as its mod wrote it and never turns extended height off.
- **L34-L34** [Javadoc] → `public static synchronized List<String> compatLines()`
  > Every mod-compat site seen so far (its class loaded), as {@code "<class>.<site>: found"} or {@code ": NOT FOUND"}.
- **L43-L43** [Javadoc] → `public static synchronized boolean compatPatched(String label)`
  > Whether every site of one mod-compat class (by its report label) was found, so the class was patched.
- **L57-L57** [Javadoc] → `public static synchronized boolean classPatched(String targetPrefix)`
  > Whether the class's patches were all found (and so applied).
- **L71-L71** [Javadoc] → `public static synchronized List<String> lines()`
  > Every site seen so far, as {@code "<class>.<site>: found"} or {@code ": NOT FOUND"}.
- **L90-L90** [Javadoc] → `public static synchronized void clear()`
  > Forgets every site (the offline drift check runs the patches once per side).

### `PhosphorPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PhosphorPatches.java`

- **L47-L47** [Javadoc] → `static final class LightingEnginePatch extends ClassPatch`
  > {@code mod.world.lighting.LightingEngine}: the position key, the queue filter, the neighbor section.
- **L128-L128** [Javadoc] → `static final class LightingHooksPatch extends ClassPatch`
  > {@code mod.world.lighting.LightingHooks}: the sky light column, boundary flags, the block light scan.
- **L204-L204** [Javadoc] → `private void flagMask(MethodNode m, String id, int var)`
  > {@code iconst_1; iload var; ishl} becomes {@code PhosphorHooks.flagMask(var, world)} (world: parameter 0).
- **L218-L218** [Javadoc] → `static final class LightingEngineHelpersPatch extends ClassPatch`
  > {@code mod.world.lighting.LightingEngineHelpers.posToState(BlockPos, Chunk)}: the section, by slot.
- **L235-L240** [Javadoc] → `static final class MixinChunkPatch extends ClassPatch`
  > {@code mixins.lighting.common.MixinChunk}: every light read, its {@code generateSkylightMap} redirect, and its
  > {@code relightBlock} overwrite (which drops {@code ChunkPatch}'s {@code relightBlock.mask} and {@code .bottom}).
  > Its other overwrites need nothing: {@code getLightFor} reads through {@code getCachedLightFor} (patched here),
  > {@code checkLight()} goes to {@code LightingHooks}, and {@code recheckGaps} works in real heights.

### `PortalPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/PortalPatches.java`

- **L19-L19** [Javadoc] → `private static void floor(MethodNode m, AbstractInsnNode jump, InsnList pushWorld)`
  > A zero-compare jump on a height ({@code y > 0}, {@code y >= 0}) becomes a compare with the world's bottom.
- **L24-L27** [Javadoc] → `static final class BlockPortalPatch extends ClassPatch`
  > {@code BlockPortal.updateTick}: zombie pigmen come out of a portal. Vanilla walks down from the portal block to
  > the ground while {@code y > 0}, and spawns only from a portal above 0.
- **L50-L53** [Javadoc] → `static final class BlockPortalSizePatch extends ClassPatch`
  > {@code BlockPortal.Size}: lighting a frame from above its bottom row walks down to that row while
  > {@code y > 0}; below 0 it never reached the frame's bottom and the portal did not light.
- **L72-L76** [Javadoc] → `static final class TeleporterPatch extends ClassPatch`
  > {@code Teleporter}: an arriving entity's search for a portal (within 128 blocks) and the column search for where
  > to build one both run from the top ({@code getActualHeight() - 1}) down to y 0; they run down to the world's
  > bottom.

### `RetroFutureLushCavePlugin`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/RetroFutureLushCavePlugin.java`

- **L25-L28** [Javadoc] → `public static final String[][] CONFLICTS`
  > Mods whose own height or lighting code covers what ours patches. Each is named by a class only it has, so the
  > check works before any mod is loaded.
- **L36-L36** [Javadoc] → `static volatile boolean active`
  > Whether the transformer patches anything this session.
- **L38-L38** [Javadoc] → `private static volatile String refusal`
  > Why not, when it does not: the config switch, or the conflicting mod's name.
- **L42-L42** [Javadoc] → `public static String refusal()`
  > Null when the coremod is on; else why it is off.
- **L118-L118** [Javadoc] → `public static final String ALFHEIM_VERSION`
  > The one Alfheim version the {@code AlfheimPatches} are written for.
- **L121-L124** [Javadoc] → `static String alfheimVersion()`
  > The installed Alfheim's version (its {@code ProjectConstants.VERSION}, read from the class file: no mod is
  > loaded yet), "unknown" when that cannot be read, or null when Alfheim is not installed.
- **L146-L150** [Javadoc] → `public static final java.util.Set<String> PHOSPHOR_VERSIONS`
  > The Phosphor builds the {@code PhosphorPatches} are written for, by {@code PhosphorConstants.MOD_VERSION}:
  > jellysquid's Phosphor 0.2.6 and 0.2.7, and its fork Hesperus 0.2.9.1-0.2.9.3 (all mod id
  > {@code phosphor-lighting}; their height and lighting code is the same bytecode).
- **L156-L159** [Javadoc] → `public static String phosphorVersion()`
  > The installed Phosphor's (or Hesperus') version (its {@code PhosphorConstants.MOD_VERSION}, read from the class
  > file), "unknown" when that cannot be read, or null when no Phosphor is installed.
- **L169-L169** [Javadoc] → `static String constant(String resource, String field)`
  > A {@code String} constant of a class file, read without loading the class; null when there is none.
- **L188-L188** [Javadoc] → `static boolean configEnabled(File file)`
  > The config file's {@code height { B:enabled=... }}, read as text (Forge's config is not loaded yet).

### `SmallPatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/SmallPatches.java`

- **L13-L13** [Javadoc] → `final class SmallPatches`
  > The one- and two-site patches of the server side, one class each.
- **L25-L29** [Javadoc] → `static final class BlockOreGenPatch extends ClassPatch`
  > Stream O2: Forge's {@code Block.isReplaceableOreGen} (the stone check of {@code WorldGenMinable} and most mods'
  > vein code; body {@code return target.apply(state);}) becomes {@code return OreHeights.isReplaceableOreGen(state,
  > world, pos, target);}, which answers the same outside a remapped run. Blocks that override it are unchanged.
- **L57-L57** [Javadoc] → `static final class EntityPatch extends ClassPatch`
  > {@code Entity.onEntityUpdate}: {@code posY < -64} (the void) becomes 64 below the world's bottom.
- **L75-L78** [Javadoc] → `static final class FallingBlockPatch extends ClassPatch`
  > {@code EntityFallingBlock.onUpdate}: a falling block that has fallen below y 1 or above 256 for five seconds is
  > dropped; 1.18 measures from the world's bottom and top.
- **L96-L99** [Javadoc] → `static final class NetHandlerPlayServerPatch extends ClassPatch`
  > {@code NetHandlerPlayServer}: placing and breaking check the server's build limit (at most 256); in an extended
  > world the limit is its top.
- **L124-L127** [Javadoc] → `static final class SpawnerPatch extends ClassPatch`
  > {@code WorldEntitySpawner.getRandomChunkPosition}: a spawn attempt's height is drawn from the world's bottom, so
  > mobs spawn below y 0 in an extended world. One random draw either way.
- **L145-L149** [Javadoc] → `static final class VintageFixChunkPatch extends ClassPatch`
  > VintageFix's {@code chunk_access.ChunkMixin} overwrites {@code Chunk.getBlockState(int, int, int)} with vanilla's
  > body less the debug-world branch, after our transformer patched Chunk. Mixin reads a mixin class through the
  > transformer chain, so its overwrite gets the same three sites as ours: the y guard and both section lookups.
- **L172-L178** [Javadoc] → `static final class VintageFixChunkCachePatch extends ClassPatch`
  > VintageFix's {@code allocation_rate.MixinChunkCache} overwrites {@code ChunkCache.getLightForExt} (the light the
  > client renders blocks with) with vanilla's body and a reused MutableBlockPos, replacing our patched method: its
  > {@code y >= 0 && y < 256} guard gave every block below y 0 the default light, full sky light, so the depths
  > rendered bright. Its guard gets the world's range, as vanilla's does. The world is the mixin's shadow field
  > (always the SRG name in VintageFix's jar), which Mixin moves to ChunkCache.
- **L205-L212** [Javadoc] → `static final class EagleMixinsRadiationPatch extends ClassPatch`
  > EagleMixins 1.2.4's sub-chunk radiation ({@code nuclearcraft.subchunkradiation.RadiationHandlerMixin}, its
  > overwrite of NuclearCraft's {@code RadiationHandler.updateWorldRadiation}) walks a chunk's entity lists and
  > selects sub-chunk {@code i} of its 16-entry arrays for list {@code i}: list 20 (y 256) and up threw. The list
  > index becomes the sub-chunk its own {@code setSubchunk(BlockPos)} picks for those heights
  > ({@code HeightLayout.listSection}). Every other sub-chunk index in its mixins is a 0-15 loop or a clamped
  > {@code y >> 4}. Mixin reads a mixin class through the transformer chain, as for VintageFix's.

### `StellarCoreCompat`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/StellarCoreCompat.java`

- **L21-L21** [Javadoc] → `private static volatile String version`
  > StellarCore's version, or null when it is not installed.
- **L24-L24** [Javadoc] → `private static volatile String result`
  > Null until World is mixed; then "adapted", "not overwritten", or why the body was left alone.
- **L31-L31** [Javadoc] → `static void register()`
  > Called by the loading plugin when extended height is on: adds the mixin config if StellarCore is installed.
- **L50-L50** [Javadoc] → `public static String version()`
  > StellarCore's version, or null when it is not installed.
- **L56-L56** [Javadoc] → `public static String result()`
  > What happened to World's StellarCore checks: null if nothing ran, else "adapted", "not overwritten" or why not.
- **L62-L62** [Javadoc] → `static void postApply(ClassNode world)`
  > From the mixin plugin's postApply on World.
- **L80-L84** [Javadoc] → `static String rewrite(ClassNode world)`
  > Rewrites StellarCore's {@code isOutsideBuildHeight} in place: {@code y < 0} becomes {@code y < minY} and
  > {@code y >= 256} becomes {@code y >= maxY}. Returns "adapted", "not overwritten" (StellarCore's option is off: our
  > own patch is still there), or why the method was left alone. Changes nothing unless it returns "adapted".
- **L121-L121** [Javadoc] → `private static boolean mergedFromStellar(MethodNode m)`
  > Mixin marks a merged method with {@code @MixinMerged} (visible in current Mixin builds, invisible in older ones).

### `ValkyriePatches`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/ValkyriePatches.java`

- **L22-L22** [Javadoc] → `static final class ViewFrustumMixinPatch extends ClassPatch`
  > {@code dev.redstudio.valkyrie.mixin.ViewFrustumMixin}: its four overwrites count render chunks from minY.
- **L86-L90** [Javadoc] → `static final class RenderGlobalMixinPatch extends ClassPatch`
  > {@code dev.redstudio.valkyrie.mixin.RenderGlobalMixin}: its {@code getRenderChunkOffset} overwrite keeps the walk
  > inside 0-256; it becomes the world's height, as vanilla's does. The world is {@code RenderGlobal}'s own field
  > (the mixin has no shadow of it; the method runs as {@code RenderGlobal}'s once merged).

### `WorldPatch`

`src/main/java/com/canoestudio/retrofuturelushcave/height/asm/WorldPatch.java`

- **L111-L111** [Javadoc] → `private void minAndMax(MethodNode m, String id, int mins, int maxes)`
  > {@code pos.getY() <cmp> 0} becomes {@code < minY}, {@code pos.getY() <cmp> 256} becomes {@code < maxY}.
- **L123-L123** [Javadoc] → `private void top(MethodNode m, String id, int count)`
  > {@code new BlockPos(x, 255, z)} becomes the world's top.
- **L130-L130** [Javadoc] → `private void clampToMin(MethodNode m, String id)`
  > {@code new BlockPos(pos.getX(), 0, pos.getZ())} becomes the world's bottom.
- **L147-L147** [Javadoc] → `private void addHeight(ClassNode node)`
  > Implements HeightWorld with two int fields that start at 0 (a vanilla world).

### `ClientHeight`

`src/main/java/com/canoestudio/retrofuturelushcave/height/client/ClientHeight.java`

- **L11-L11** [Javadoc] → `public final class ClientHeight`
  > The client half of {@code height.HeightPacket}. Client thread; only ever loaded on the client.
- **L17-L21** [Javadoc] → `public static void extend()`
  > The current world (the overworld, or a dimension in the server's height.dimensions) runs from y -64 to 319: extended now; the chunk provider's stand-in for chunks it has not
  > got (made with the world, so with 16 sections of entity lists, which RenderGlobal.renderEntities indexes by the
  > world's slots) made again; and its render chunks laid out again.

### `CreateWorldDefault`

`src/main/java/com/canoestudio/retrofuturelushcave/height/client/CreateWorldDefault.java`

- **L20-L20** [Javadoc] → `public static volatile int applied`
  > For the client self-test: screens set.

### `BuildCraftHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/BuildCraftHooks.java`

- **L16-L19** [Javadoc] → `public static int quarryFloor(TileEntity quarry)`
  > {@code TileQuarry.onPlacedBy}: the mining box bottom when {@code top - 1 - miningMaxDepth} is below the world
  > (BuildCraft: 0, "TODO: ask the world"). The world's lowest y.
- **L24-L31** [Javadoc] → `public static BlockPos savedQuarryFloor(TileEntity quarry, @Nullable BlockPos frameMax, @Nullable BlockPos miningMin, int maxDepth)`
  > {@code TileQuarry.readFromNBT}: a quarry placed before this patch has a box bottom of 0 only because of that clamp.
  > Returns the box's new lowest corner (the bottom BuildCraft would give it now), or null to leave the box as saved.
  >
  > @param frameMax  the frame box's highest corner (null when the quarry has no box)
  > @param miningMin the mining box's lowest corner (null when the quarry has no box)
  > @param maxDepth  BuildCraft's {@code miningMaxDepth}
- **L48-L51** [Javadoc] → `public static Object quarryIterator(@Nullable Object iterator, @Nullable BlockPos lowered)`
  > {@code TileQuarry.readFromNBT}: the saved box iterator is dropped when the box was lowered (the quarry makes a
  > new one over the whole box and walks past what it already dug); otherwise kept.
- **L57-L60** [Javadoc] → `public static int springY(int layer, World world)`
  > {@code SpringPopulate.doPopulate}: water springs look for bedrock in the bottom five layers (y 0-4); this is
  > layer {@code i}'s y in the world.

### `KagicHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/KagicHooks.java`

- **L11-L11** [Javadoc] → `static final int FLOOR`
  > KAGIC's injector floor above the world's bottom: a seed goes no lower than y 5.
- **L13-L13** [Javadoc] → `static final int DEPTH_MIN`
  > The lowest y the depth bonus divides by: KAGIC's lowest seed y in a 0-255 world.
- **L19-L19** [Javadoc] → `public static int injectorFloor(World world)`
  > {@code BlockInjector}: the lowest y a gem seed may go, 5 above the world's bottom.
- **L24-L27** [Javadoc] → `public static int seedTaken(World world)`
  > {@code BlockInjector.calcDistanceUsingRedstoneSignals}: what it adds to the distance when a seed is already
  > there, so the result lands below the floor and the injection fails. 256 cannot do that in a taller world.
- **L32-L35** [Javadoc] → `public static int depthY(int y, World world)`
  > {@code InjectorResult.create}: the y its depth bonus divides by. A seed in a 0-255 world sits at 6 or higher;
  > below that (a taller world) it counts as 6, so it never divides by 0 or by a negative y.
- **L40-L40** [Javadoc] → `public static double meteorY(Entity ruby)`
  > Meteor rubies fall from the top of the world (KAGIC: 256).
- **L45-L45** [Javadoc] → `public static double meteorY(ICommandSender sender)`
  > {@code /meteorruby}: the same, from the command sender's world, as a double for the ruby's position.
- **L50-L50** [Javadoc] → `public static int meteorTop(ICommandSender sender)`
  > {@code /meteorruby}: the same as an int, for the sound's position and the chat message.

### `MowzieHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/MowzieHooks.java`

- **L17-L17** [Javadoc] → `private static final int SHIPPED_HEIGHT_MAX`
  > The Frostmaw's and the Barakoa village's {@code height_max} as Mowzie's Mobs 1.5.x ships it.
- **L23-L23** [Javadoc] → `public static int findGenHeight(World world, BlockPos pos, int heightMax, int heightMin)`
  > {@code MowzieWorldGenerator.findGenHeight}: the ground's height relative to {@code pos}, or -1.
- **L56-L56** [Javadoc] → `private static int legacy(World world, BlockPos pos, int heightMax, int heightMin)`
  > Mowzie's own findGenHeight (1.5.8).
- **L74-L74** [Javadoc] → `private static boolean ground(IBlockState state)`
  > A block 1.18's surface rules lay as a column's floor, or the rock under it.
- **L82-L82** [Javadoc] → `private static boolean modern(World world)`
  > A server world whose chunks come from 1.18's terrain (not a hybrid one, whose surface is its own mod's).

### `OtgHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/OtgHooks.java`

- **L20-L23** [Javadoc] → `public static Object above(World world, int x, int y, int z)`
  > {@code ForgeWorld.getMaterial(x, y, z, ...)} for y &gt;= 256: OTG's material for the block there, as a
  > {@code LocalMaterialData}; null only if OTG's material class cannot be reached (then OTG's own answer stands).

### `ParasitesHooks`

`src/main/java/com/canoestudio/retrofuturelushcave/height/compat/ParasitesHooks.java`

- **L14-L17** [Javadoc] → `public static int spawnY(Random random, int bound, World world)`
  > {@code SRPWorldEntitySpawner.getRandomChunkPosition}: {@code random.nextInt(bound)} becomes a draw from the
  > world's bottom up to {@code bound}. One random draw either way, and the same draw as SRP's in a world of 0-255.
- **L22-L25** [Javadoc] → `public static int floor(int y, World world)`
  > SRP 1.10's {@code SRPWorldEntitySpawner}: a search or draw floor SRP wrote as a constant (y 1) becomes the same
  > distance above the world's bottom. Unchanged in a world of 0-255.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturelushcave/lookfeel/LookAndFeel.java`

- **L16-L16** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides: declares 1.17 and 1.18 and hands Core their panoramas.

### `AzaleaTree`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/AzaleaTree.java`

- **L20-L26** [Javadoc] → `public static boolean grow(World world, Random rand, BlockPos base, int minX, int minZ, int flags, boolean anyGround)`
  > @param base where the lowest log goes
  > @param minX and minZ: the 32x32 window leaves and logs must stay in (world generation), or
  >             {@code Integer.MIN_VALUE} for none
  > @param anyGround true to grow on whatever is there (world generation, which has checked it), false for
  >                  the soils an azalea can stand on
- **L79-L79** [Javadoc] → `private static final EnumFacing[] HORIZONTAL`
  > {@code Direction.Plane.HORIZONTAL}'s order.

### `BlockBigDripleaf`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockBigDripleaf.java`

- **L103-L103** [Javadoc] → `public void onBlockAdded(World world, BlockPos pos, IBlockState state)`
  > A leaf placed on a leaf: the lower one becomes a stem.
- **L184-L184** [Javadoc] → `public void tilt(World world, BlockPos pos, IBlockState state, Tilt tilt, @Nullable SoundEvent sound)`
  > Sets a tilt and asks for the tick that ends it: 10 ticks for unstable and partial, 100 for full.
- **L230-L234** [Javadoc] → `public static int placeTall(World world, Random rand, BlockPos pos, EnumFacing facing, int flags)`
  > Stands a dripleaf of 2 to 5 blocks (less if there is no room) at {@code pos}: stems and a leaf on top.
  >
  > @return how tall it is; 0 if there was no room at all
- **L249-L249** [Javadoc] → `static boolean canReplace(World world, BlockPos pos)`
  > 1.18.2's {@code canReplace}: air, water, or small dripleaf (which a big one grows over).
- **L256-L256** [Javadoc] → `public static class Stem extends BlockLushPlant implements IGrowable, Waterloggable`
  > The stem under a leaf. Breaks when what is under or over it goes; drops a big dripleaf.
- **L348-L348** [Javadoc] → `public boolean canPlaceBlockAt(World world, BlockPos pos)`
  > For the item: a big dripleaf may also go on top of another one.

### `BlockCaveVines`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockCaveVines.java`

- **L112-L112** [Javadoc] → `public static class Head extends BlockCaveVines`
  > The tip: grows downward on random ticks.
- **L136-L139** [Javadoc] → `public IBlockState generated(Random rand)`
  > A generated tip: 1.18.2's cave_vine feature gives it age 23-25 of 25, so it grows a few times at most; here
  > 5-7 of 7, as the 1.18 terrain maps it.
- **L144-L144** [Javadoc] → `public IBlockState planted(Random rand)`
  > A newly planted tip: a random age short of the last, as current Java.
- **L189-L189** [Javadoc] → `public static class Body extends BlockCaveVines`
  > Every vine block above the tip.

### `BlockCeilingPlant`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockCeilingPlant.java`

- **L46-L46** [Javadoc] → `public static class Roots extends BlockCeilingPlant implements IShearable, Waterloggable`
  > Hanging roots.
- **L78-L78** [Javadoc] → `public static class SporeBlossom extends BlockCeilingPlant`
  > Spore blossom.
- **L85-L88** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > As current Java: one falling spore from under the flower each display tick, and 14 tries at a
  > drifting spore in open air within 10 blocks sideways and 10 up or down.

### `BlockGlowLichen`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockGlowLichen.java`

- **L46-L46** [Javadoc] → `private static final BlockGlowLichen[] BLOCKS`
  > The four blocks, indexed by (down ? 1 : 0) | (up ? 2 : 0). Filled as they are constructed.
- **L49-L49** [Javadoc] → `public static final String[] NAMES`
  > The registry name of each of the four, in {@link #BLOCKS} order.
- **L65-L65** [Javadoc] → `public BlockGlowLichen(int index)`
  > @param index 0-3, the place in {@link #NAMES}
- **L77-L77** [Javadoc] → `public static boolean registered()`
  > @return whether the four blocks are registered (the lush stream is on)
- **L82-L82** [Javadoc] → `public static IBlockState of(int mask)`
  > @return the state with exactly these faces, or air for none; only while {@link #registered()}
- **L95-L95** [Javadoc] → `public static int faces(IBlockState state)`
  > @return the six-bit face mask of a state; 0 if it is not glow lichen
- **L113-L113** [Javadoc] → `public static boolean supported(World world, BlockPos pos, EnumFacing face)`
  > @return true if lichen in {@code pos} can hold on to the block on its {@code face} side
- **L172-L172** [Javadoc] → `public boolean canPlaceBlockAt(World world, BlockPos pos)`
  > As an item it can go wherever one of the six neighbors offers a solid face ({@link ItemGlowLichen}).
- **L196-L196** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos from)`
  > A face whose support goes is lost; the last one takes the block with it.
- **L271-L275** [Javadoc] → `public static List<Object[]> spreads(World world, BlockPos pos, int mask)`
  > Every way this lichen could spread by one face, as {position, face} pairs: for each face it has and each
  > direction along that face, another face of its own space, the same face of the next space over, or the
  > face around the corner.
- **L304-L304** [Javadoc] → `private static boolean open(IBlockState s)`
  > 1.18.2's {@code canSpreadInto}: air, lichen, or a water source (which the new lichen keeps).
- **L310-L310** [Javadoc] → `public static boolean canAdd(World world, BlockPos pos, EnumFacing face)`
  > @return true if the space is air, a water source or lichen without that face, and the face has something to hold
- **L316-L316** [Javadoc] → `public static void add(World world, BlockPos pos, EnumFacing face, int flags)`
  > Adds one face to whatever lichen is (or is not yet) at a position.

### `BlockLushPlant`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockLushPlant.java`

- **L26-L26** [Javadoc] → `public abstract boolean canStay(World world, BlockPos pos, IBlockState state)`
  > @return true while the block at {@code pos} (this one, or this one about to be placed) is supported
- **L73-L73** [Javadoc] → `protected static boolean solidAbove(World world, BlockPos pos)`
  > @return true if the block above {@code pos} has a solid bottom face to hang from

### `BlockMoss`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockMoss.java`

- **L36-L36** [Javadoc] → `public boolean canSustainPlant(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing direction, IPlantable plantable)`
  > Moss counts as dirt for everything that grows on dirt.
- **L58-L63** [Javadoc] → `public static void patch(World world, Random rand, BlockPos origin, int rx, int rz, float vegetation, float edge)`
  > The floor vegetation patch of 1.17 with moss as its ground.
  >
  > @param origin an air block above the ground
  > @param rx     and rz the radii before the edge ring
- **L95-L95** [Javadoc] → `public static void vegetation(World world, Random rand, BlockPos air)`
  > The moss vegetation of 1.17: grass 50, moss carpet 25, tall grass 10, azalea 7, flowering azalea 4.
- **L111-L111** [Javadoc] → `public static class Carpet extends BlockLushPlant`
  > Moss carpet: a sixteenth of a block, on anything but air.

### `BlockSmallDripleaf`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/BlockSmallDripleaf.java`

- **L37-L37** [Javadoc] → `public static final PropertyBool UPPER`
  > True for the top block (half=upper in current Java).
- **L72-L72** [Javadoc] → `public EnumOffsetType getOffsetType()`
  > 1.17: a random offset, sideways and down, the same for both halves (it is drawn from x and z only).
- **L104-L104** [Javadoc] → `public void onWaterChanged(World world, BlockPos pos, IBlockState state, boolean hasWater)`
  > On dirt it stands only in a water source: drained, the lower half (and so the upper) breaks.
- **L123-L123** [Javadoc] → `public void place(World world, BlockPos pos, EnumFacing facing, int flags)`
  > Places both halves, for world generation and tests.
- **L130-L130** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos from)`
  > Breaking one half takes the other with it, without a second drop.

### `LushCaveGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushCaveGenerator.java`

- **L54-L58** [Javadoc] → `public static int decorate(World world, Random random, int x0, int z0, long seed)`
  > Dresses the lush cave air of the 16x16 columns from {@code x0, z0}.
  >
  > @return how many floor and ceiling blocks were dressed
- **L92-L99** [Javadoc] → `public static int rootedTrees(World world, Random random, int x0, int z0, long seed)`
  > 1.18.2's rooted_azalea_tree placement over the 16x16 columns from {@code x0, z0}: 1-2 tries, each at a random
  > column and a random height (bottom to 256 in 1.18, 0-255 here), scanning up at most 12 through air for a
  > solid ceiling; the air under that ceiling must be lush (vanilla's biome filter) and underground. Most tries
  > miss, as in vanilla: the random height has to land in a lush cave. Then {@link #rootedTree}.
  >
  > @return how many trees were placed
- **L169-L169** [Javadoc] → `private static void dripleaf(World world, Random random, BlockPos at)`
  > One small (1 in 5) or big dripleaf standing at {@code at}, in air or in the water there.
- **L181-L181** [Javadoc] → `private static boolean airOrWater(World world, BlockPos pos)`
  > Air or a water source: where 1.18 places glow lichen and hanging roots (waterlogged in the water).
- **L188-L188** [Javadoc] → `private static boolean holdsWater(World world, BlockPos ground)`
  > @return true if water put in place of this floor block would stay: solid under it and on all four sides
- **L206-L206** [Javadoc] → `private static boolean ceiling(World world, Random random, BlockPos air, long seed)`
  > @return true if the ceiling above this air block is moss now
- **L224-L224** [Javadoc] → `public static void vines(World world, Random random, BlockPos top)`
  > Cave vines hanging from the block above {@code top}: 1.18's lengths (most under 8, a few up to 20).
- **L242-L248** [Javadoc] → `public static boolean rootedTree(World world, Random random, BlockPos origin, int minX, int minZ)`
  > 1.17's root system: an azalea tree on the first open ground above a cave, rooted dirt from it down to the
  > cave and hanging roots in the cave.
  >
  > @param origin an air block under the cave's ceiling
  > @param minX   and minZ: the 32x32 window everything stays in
- **L282-L282** [Javadoc] → `public static final String AZALEA_SPECIES`
  > Dynamic Trees - Backport's azalea species.
- **L285-L291** [Javadoc] → `public static boolean growDynamicAzalea(World world, BlockPos base, Random random)`
  > Grows Dynamic Trees - Backport's azalea through Backport Core at a tree's spot.
  >
  > @return whether a tree stands there now: Core's grow can answer true where Dynamic Trees found the soil good but
  > its trunk had no room (another tree's leaves in the spot), and then took its rooty soil back, so the trunk is
  > looked at
- **L300-L300** [Javadoc] → `private static boolean dynamicBranch(IBlockState s)`
  > Dynamic Trees' TreeHelper.isBranch, or a block named "...branch" without it.
- **L327-L331** [Javadoc] → `public static boolean dynamicAzaleas(World world)`
  > Whether the azalea trees over lush caves are Dynamic Trees - Backport's in this world: Dynamic Trees (linked
  > through Backport Core) and the add-on are installed, and Dynamic Trees runs in the dimension. A spot it refuses
  > then gets no tree, not the static one.
- **L363-L370** [Javadoc] → `public static void placeRoots(World world, Random random, BlockPos origin, int treeY, int minX, int minZ)`
  > RootSystemFeature's placeDirt and placeRoots under a placed tree: rooted dirt from the origin up to (not
  > including) the block under the tree, which the tree made its own ground, then hanging roots around the origin.
  >
  > @param origin the air block under the cave's ceiling the root system started from
  > @param treeY  the tree's base (the sapling's block)
  > @param minX   and minZ: the 32x32 window everything stays in
- **L393-L393** [Javadoc] → `private static boolean treePosition(IBlockState s)`
  > The root system's allowed tree position: air, water, leaves or a replaceable plant.
- **L402-L405** [Javadoc] → `private static boolean azaleaGrowsOn(IBlockState s)`
  > {@code azalea_grows_on}: the dirt tag (with the family's mud, muddy mangrove roots and pale moss), sand,
  > terracotta, snow blocks and powder snow, as the 1.18 terrain's root system asks.
- **L412-L412** [Javadoc] → `private static boolean dirtTag(IBlockState s)`
  > Today's {@code dirt} tag: Soil's, and 1.19's mud and muddy mangrove roots, 1.21.4's pale moss block.
- **L424-L427** [Javadoc] → `private static Block[] newer()`
  > Mud and muddy mangrove roots (Wild Update), the pale moss block (Tricky Trials), by whichever backport owns them,
  > and our powder snow; null for each one not installed.
- **L441-L441** [Javadoc] → `private static boolean spaceForTree(World world, BlockPos pos)`
  > RootSystemFeature.spaceForTree: the 3 blocks above are air, or water in the first one.
- **L452-L452** [Javadoc] → `private static boolean rootReplaceable(IBlockState s)`
  > {@code azalea_root_replaceable}: base stone, the dirt tag, clay, gravel, sand, terracotta, snow blocks, powder snow.
- **L466-L469** [Javadoc] → `public static int oceanFloor(World world, int x, int z)`
  > 1.18.2's OCEAN_FLOOR_WG height in a column: one above the highest block that blocks motion, as it stands before
  > the features (so not leaves, logs or the other plant blocks the decoration grows).
- **L482-L482** [Javadoc] → `public static boolean lichenBase(IBlockState s)`
  > GLOW_LICHEN's can_be_placed_on: stone, andesite, diorite, granite, dripstone block, calcite, tuff, deepslate.
- **L506-L506** [Javadoc] → `private static final EnumFacing[] LICHEN_DIRECTIONS`
  > GLOW_LICHEN's valid directions, in GlowLichenConfiguration's order: the ceiling (up), then the walls.
- **L509-L512** [Javadoc] → `private static final List<EnumFacing> SPREAD_ORDER`
  > MultifaceBlock.DIRECTIONS: one static array that every spread shuffles in place, so each spread starts from the
  > order the previous one left (1.18.2 does the same for the life of the JVM).
- **L515-L522** [Javadoc] → `public static int lichen(World world, Random random, int x0, int z0)`
  > 1.18.2's placed feature {@code glow_lichen}: 104-157 tries a chunk ({@code UniformInt}), each at a height drawn
  > uniformly from y -64 to 256 (RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT), then in the square, then kept only at least 13
  > below the column's ocean floor (OCEAN_FLOOR_WG). A 1.12 world has no blocks below 0, so the tries that land there
  > do nothing, and the rest are as dense a block as in 1.18.
  >
  > @return how many tries placed lichen
- **L527-L527** [Javadoc] → `public static int lichen(World world, Random random, int x0, int z0, int count)`
  > {@link #lichen(World, Random, int, int)} with a given number of tries.
- **L544-L544** [Javadoc] → `private static boolean lichenFeature(World world, Random random, BlockPos origin)`
  > GlowLichenFeature.place with GLOW_LICHEN's configuration (search range 20, no floor, chance of spreading 0.5).
- **L569-L569** [Javadoc] → `private static List<EnumFacing> shuffledDirections(Random random, EnumFacing except)`
  > GlowLichenConfiguration.getShuffledDirections(Except): a fresh list of the valid directions, shuffled.
- **L581-L581** [Javadoc] → `private static boolean lichenSpace(IBlockState s)`
  > GlowLichenFeature.isAirOrWater.
- **L586-L586** [Javadoc] → `private static boolean placeLichenIfPossible(World world, Random random, BlockPos pos, List<EnumFacing> dirs)`
  > GlowLichenFeature.placeGlowLichenIfPossible: on the first direction with a lichen-able block, or nothing.
- **L606-L606** [Javadoc] → `private static boolean spreadFromFaceTowardRandomDirection(World world, Random random, BlockPos pos, EnumFacing face)`
  > MultifaceBlock.spreadFromFaceTowardRandomDirection.
- **L618-L618** [Javadoc] → `private static boolean spreadFromFaceTowardDirection(World world, BlockPos pos, int mask, EnumFacing face, EnumFacing d)`
  > MultifaceBlock.spreadFromFaceTowardDirection: the same space, the next space over, or around the corner.

### `LushContent`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushContent.java`

- **L55-L55** [Javadoc] → `public static BlockGlowLichen[] glowLichen`
  > The four glow lichen blocks, in {@link BlockGlowLichen#NAMES} order; the first carries the item.
- **L61-L61** [Javadoc] → `private static final List<Block> WITH_ITEM`
  > The blocks that have an item of their own, in creative order.
- **L64-L64** [Javadoc] → `public static final String[] BLOCK_NAMES`
  > Every block name this stream registers, for Core's ownership table.
- **L81-L81** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: tells Core which blocks are ours (or, switched off, that nobody provides them).
- **L186-L186** [Javadoc] → `public static void init()`
  > From the mod's init: events, what burns, and the caves.
- **L215-L215** [Javadoc] → `static void traderTrades()`
  > 1.18.2's wandering trader: small dripleaf, rooted dirt and moss blocks, two for an emerald, five times each.
- **L227-L231** [Javadoc] → `static void bees()`
  > Buzzy Bees Backport's bees (its {@code api.BeeFlowers}, by reflection): flowering azaleas and their leaves are
  > flowers (1.17's {@code flowers} tag), and a pollinating bee gives cave vines berries (1.17's
  > {@code bee_growables}; 1.18.2's bee bone-meals them).

### `LushEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushEvents.java`

- **L26-L26** [Javadoc] → `public void hoe(UseHoeEvent event)`
  > A hoe on rooted dirt: dirt, and the roots come out as hanging roots.
- **L42-L42** [Javadoc] → `public void pot(PlayerInteractEvent.RightClickBlock event)`
  > An azalea used on an empty flower pot.
- **L68-L68** [Javadoc] → `public void projectile(ProjectileImpactEvent event)`
  > A projectile that hits a big dripleaf tilts it all the way.
- **L84-L84** [Javadoc] → `public void fuel(FurnaceFuelBurnTimeEvent event)`
  > Azaleas smelt half an item.

### `LushLoot`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushLoot.java`

- **L25-L25** [Javadoc] → `public static final ResourceLocation SHIPWRECK_SUPPLY`
  > Update Aquatic Backport's shipwreck supply chest.
- **L27-L27** [Javadoc] → `static final String MOSS_PLACEHOLDER`
  > The name of Update Aquatic's placeholder entry for moss.

### `LushRegions`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/LushRegions.java`

- **L13-L13** [Javadoc] → `public static boolean isLush(World world, BlockPos pos)`
  > @return true if lush regions are on and this position of this world is in one (above ground or below)
- **L18-L18** [Javadoc] → `public static boolean isLush(long seed, int x, int y, int z)`
  > @return whether a block of a world with this seed is in a lush region, by the noise alone
- **L23-L23** [Javadoc] → `public static double value(long seed, int x, int y, int z)`
  > The region noise, -1 to 1; lush below {@code -CaveRegions.THRESHOLD}.
- **L28-L28** [Javadoc] → `public static boolean mayContain(long seed, int minX, int minZ, int minY, int maxY)`
  > @return false only if no block of the 16x16 area from {@code minX, minZ} between the heights can be lush
- **L33-L33** [Javadoc] → `public static double patch(long seed, int salt, int x, int z, double cell)`
  > A 2D noise, 0 to 1, for laying patches (moss, clay, pools) over a region's floors and ceilings.

### `Soil`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/Soil.java`

- **L11-L11** [Javadoc] → `public final class Soil`
  > Current Java's block tags the lush blocks ask about, as plain checks.
- **L17-L17** [Javadoc] → `public static boolean dirt(IBlockState s)`
  > The {@code dirt} tag: dirt of every kind, grass, mycelium, rooted dirt, moss.
- **L23-L23** [Javadoc] → `public static boolean azalea(IBlockState s)`
  > Azaleas: dirt, farmland and clay.
- **L28-L28** [Javadoc] → `public static boolean bigDripleaf(IBlockState s)`
  > Big dripleaf: clay, moss, dirt and farmland.
- **L33-L33** [Javadoc] → `public static boolean smallDripleaf(IBlockState s)`
  > Small dripleaf out of water: clay and moss only.
- **L38-L41** [Javadoc] → `public static boolean smallDripleaf(IBlockAccess world, BlockPos pos)`
  > 1.18.2's {@code SmallDripleafBlock.mayPlaceOn}: clay or moss, or (with a water source in the dripleaf's own
  > space) any dirt or farmland.
- **L49-L49** [Javadoc] → `public static boolean baseStone(IBlockState s)`
  > The overworld base stone: stone of every kind, deepslate and tuff (stream D, by name).
- **L59-L59** [Javadoc] → `public static boolean mossReplaceable(IBlockState s)`
  > {@code moss_replaceable}: what moss spreads over - base stone and dirt.
- **L64-L64** [Javadoc] → `public static boolean lushReplaceable(IBlockState s)`
  > {@code lush_ground_replaceable}: what a lush cave floor or ceiling patch replaces.

### `SporeParticles`

`src/main/java/com/canoestudio/retrofuturelushcave/lush/client/SporeParticles.java`

- **L14-L14** [Javadoc] → `public static void falling(World world, double x, double y, double z)`
  > A spore falling from the flower.
- **L19-L19** [Javadoc] → `public static void air(World world, double x, double y, double z)`
  > A spore hanging in the air nearby.

### `ItemMusicDisc`

`src/main/java/com/canoestudio/retrofuturelushcave/music/ItemMusicDisc.java`

- **L17-L17** [Javadoc] → `public int comparatorSignal()`
  > @return the comparator signal from a jukebox playing this disc (1.18's {@code analogOutput})
- **L22-L22** [Javadoc] → `public SoundEvent music()`
  > @return the disc's sound event (vanilla's getter is client-only)

### `MusicChoice`

`src/main/java/com/canoestudio/retrofuturelushcave/music/MusicChoice.java`

- **L12-L12** [Javadoc] → `public static final class Track`
  > 1.18's {@code Music}: a sound event, the wait before it, and whether it cuts off a different track.
- **L38-L38** [Javadoc] → `public static Track game(SoundEvent event)`
  > 1.18's {@code Musics.createGameMusic}: 10 to 20 minutes apart, never cutting off another track.
- **L43-L43** [Javadoc] → `static void setBiome(MusicRegions.Region region, SoundEvent event)`
  > Called by {@link MusicContent} once the biome's music event exists.
- **L48-L48** [Javadoc] → `public static Track biome(MusicRegions.Region region)`
  > @return a music biome's track, or null for {@link MusicRegions.Region#NONE} and while the stream is off
- **L54-L54** [Javadoc] → `public static boolean isBiomeMusic(@Nullable SoundEvent event)`
  > @return true when the event is one of the biomes' music events
- **L66-L74** [Javadoc] → `public static Track choose(SoundEvent chosen, MusicRegions.Region region, boolean biomePlaying)`
  > 1.18's change to the choice made so far.
  >
  > @param chosen       the event chosen by 1.12.2 and the versions before 1.18 (the game music, the creative
  >                     music, the nether's, a dimension's own, ...)
  > @param region       the music biome at the player's feet
  > @param biomePlaying true while one of the biomes' tracks is the one playing
  > @return the track to play instead, or null to leave the choice alone

### `MusicContent`

`src/main/java/com/canoestudio/retrofuturelushcave/music/MusicContent.java`

- **L36-L36** [Javadoc] → `public static final int OTHERSIDE_SIGNAL`
  > 1.18's {@code music_disc_otherside}: comparator signal 14.
- **L39-L39** [Javadoc] → `public static final int DUNGEON_WEIGHT`
  > Otherside's weight in the first pool of 1.18's {@code chests/simple_dungeon} (2 of 129).
- **L42-L42** [Javadoc] → `public static final int STRONGHOLD_WEIGHT`
  > Otherside's weight in the first pool of 1.18's {@code chests/stronghold_corridor} (1 of 100).
- **L46-L46** [Javadoc] → `public static final String LOOT_NAME`
  > The name of the disc's entry in a vanilla pool, and of our own pool where that pool is gone.
- **L49-L49** [Javadoc] → `public static final String MENU_TRACKS`
  > Where the generator lists the tracks 1.18 added to the menu music: a sound name and a weight per line.
- **L61-L61** [Javadoc] → `public static void registerItems(RegistryEvent.Register<Item> event)`
  > Items register before sound events, so the events are made here (see {@link ModSounds}).
- **L76-L81** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init, on both sides: 1.18's menu tracks join Backport Core's menu music pool.
  >
  > <p>Naming the version is also what makes Core run 1.18's music step (a version's steps are skipped until
  > that version is installed).
- **L97-L97** [Javadoc] → `public static List<String[]> menuTracks()`
  > @return the tracks 1.18 added to the menu music, as {sound name, weight}
- **L119-L125** [Javadoc] → `public static void lootLoad(LootTableLoadEvent event)`
  > Otherside in dungeon and stronghold corridor chests, at 1.18's weights (and current Java's).
  >
  > <p>1.18 lists it in the first pool of each table, among 1.12.2's own entries, so it joins that pool
  > ("main") and the weights come out as vanilla's: 2 of 129 and 1 of 100 per roll. Where another mod has
  > removed or renamed that pool, a pool of our own rolls once at the same chance.

### `MusicRegions`

`src/main/java/com/canoestudio/retrofuturelushcave/music/MusicRegions.java`

- **L12-L12** [Javadoc] → `public enum Region`
  > 1.18's biomes with music of their own, by their {@code music.overworld.<id>} event.
- **L24-L24** [Javadoc] → `public final String id`
  > 1.18's biome id, or null for {@link #NONE}.
- **L32-L32** [Javadoc] → `public interface Locator`
  > Answers for one position. Must be cheap (asked every client tick) and must not load or generate chunks.
- **L44-L47** [Javadoc] → `public static final Locator CAVES`
  > Lush and dripstone caves, from {@link CaveRegions}: underground in one of its regions. On a client this is
  > what the server sent at login, so it costs one noise sample and loads nothing (the player's chunk is loaded).
- **L61-L65** [Javadoc] → `public static final Locator BIOMES`
  > 1.18's biome at the position where the server sends 1.18's biomes (a world with 1.18 terrain:
  > {@code terrain.ClientBiomes}, as 1.18's client reads its chunks' biomes), all eight music biomes, no depth test;
  > anywhere else {@link #CAVES}.
- **L76-L76** [Javadoc] → `public static Region of(int biome)`
  > @return the music biome of a 1.18 biome id ({@code terrain.core.Biomes}); NONE for any other
- **L105-L105** [Javadoc] → `public static void setLocator(Locator value)`
  > Installs the answer; null puts back "none everywhere".
- **L110-L110** [Javadoc] → `public static Region at(World world, BlockPos pos)`
  > @return the music biome at a position; never null, and {@link Region#NONE} if the locator fails

### `GameMusicPack`

`src/main/java/com/canoestudio/retrofuturelushcave/music/client/GameMusicPack.java`

- **L21-L21** [Javadoc] → `static final String FINGERSPIT`
  > 26.2's additions to the eight biome lists (fingerspit's tracks, Game Drops Backport's files).
- **L29-L29** [Javadoc] → `GameMusicPack()`
  > 1.18's game music pack.
- **L54-L54** [Javadoc] → `boolean complete()`
  > @return true if the file is in the jar
- **L64-L64** [Javadoc] → `public <T extends IMetadataSection> T getPackMetadata(MetadataSerializer serializer, String section)`
  > A default pack is never listed or described, so there is no pack.mcmeta to read.

### `MusicClient`

`src/main/java/com/canoestudio/retrofuturelushcave/music/client/MusicClient.java`

- **L24-L24** [Javadoc] → `public static void init()`
  > From {@code ClientSetup}, in pre-init: before the sound handler first reads the sound lists.
- **L52-L52** [Javadoc] → `static void biomeMusic(GameMusic.Situation s)`
  > 1.18.2's {@code getSituationalMusic}, its last line: the biome's music where the game music would play.
- **L72-L72** [Javadoc] → `public static volatile boolean fingerspitInstalled`
  > For the client self-test: 26.2's biome additions are in the default packs.
- **L75-L75** [Javadoc] → `public static boolean fingerspitShipped()`
  > @return true when Game Drops Backport's fingerspit tracks are installed (26.2, which added them to the lists)
- **L86-L86** [Javadoc] → `private static void installFingerspit()`
  > 26.2: fingerspit's tracks join the eight biome lists, as 26.3's sounds.json has them.

### `ModdedOres`

`src/main/java/com/canoestudio/retrofuturelushcave/ores/ModdedOres.java`

- **L24-L24** [Javadoc] → `private static volatile Map<Block, Integer> ores`
  > Block to a mask of its ore metadata (bit m = metadata m is an ore).
- **L32-L32** [Javadoc] → `public static boolean isOre(IBlockState state)`
  > Whether the state is an overworld ore.
- **L51-L51** [Javadoc] → `public static int blockCount()`
  > How many blocks have an ore state (for the log and the self-test).
- **L145-L145** [Javadoc] → `public static final class Listener`
  > A name added after the list was built (late registration, the self-test's stand-ins) rebuilds it.

### `OreHeights`

`src/main/java/com/canoestudio/retrofuturelushcave/ores/OreHeights.java`

- **L39-L39** [Javadoc] → `public static final int SEAM`
  > The ore band's top (exclusive): y 0 to 63 stretches to -64 to 63.
- **L41-L41** [Javadoc] → `private static final long SECOND_RUN_SALT`
  > Added to the chunk seed of the second run.
- **L43-L43** [Javadoc] → `private static final BlockPos DROP`
  > {@code World.setBlockState} returns false at once for a position outside the world.
- **L46-L46** [Javadoc] → `private static World active`
  > The world whose generators run under the remap, else null (read by every patched setBlockState).
- **L49-L49** [Javadoc] → `private static int pass`
  > 1 for the generators' own run, 2 for the second run.
- **L55-L55** [Javadoc] → `private static long checkedPos`
  > The last stone check's position (as a long) and what it found where it was and at the target.
- **L58-L63** [Javadoc] → `private static LongOpenHashSet onlyThere`
  > Every position of this generator run whose stone check passed only for its target, not for its own block. A
  > generator may check a list of positions and set them later (Bedrock Ores: the bedrock at y 0-2, whose targets
  > at -64 to -60 are the real bedrock), so the last check alone can't tell; anything but a moved ore set at one of
  > these is dropped.
- **L65-L65** [Javadoc] → `private static boolean placing`
  > The last {@link #setBlockPos} moved an ore: {@link #placedState} picks the block.
- **L68-L68** [Javadoc] → `private static final Set<IWorldGenerator> ORE_GENERATORS`
  > Generators that have placed an ore the remap moved: they run again for the doubling.
- **L70-L70** [Javadoc] → `private static final Set<IWorldGenerator> BROKEN`
  > Generators that threw in a second run: never run twice again.
- **L83-L83** [Javadoc] → `public static long movedOres, secondRunOres, droppedOres`
  > For the self-test and the census: ores moved and placed by the second run since start.
- **L92-L92** [Javadoc] → `public static void generateWorld(int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider)`
  > In place of {@code GameRegistry.generateWorld}, from the patched {@code Chunk.populate}.
- **L170-L170** [Javadoc] → `public static boolean applies(World world, @Nullable IChunkGenerator generator)`
  > A Caves &amp; Cliffs overworld with 1.18 terrain, extended to -64, with the setting on.
- **L187-L187** [Javadoc] → `private static List<IWorldGenerator> generators()`
  > Forge's sorted generator list, or null when it cannot be read (then Forge's own method runs).
- **L218-L222** [Javadoc] → `public static BlockPos setBlockPos(World world, BlockPos pos, IBlockState state)`
  > {@code World.setBlockState(pos, state, flags)}, first thing: the position to set instead. Outside a remapped run
  > this returns {@code pos} at once. {@link #DROP} (far below the world) makes vanilla's own range check return
  > false.
- **L254-L256** [Javadoc] → `public static IBlockState placedState(World world, BlockPos at, IBlockState state)`
  > {@code World.setBlockState}, right after {@link #setBlockPos}: the state to set, at the position it returned.
- **L271-L275** [Javadoc] → `public static IBlockState placed(IBlockState ore, IBlockState replaced)`
  > The one place that chooses the block of an ore set at its remapped height, over the block it replaces: its
  > deepslate form (stream O1, {@link com.canoestudio.retrofuturelushcave.deepslate.ModdedOres#deepslateForm})
  > where it replaces deepslate or tuff, as 1.18's ores do; otherwise, or when it has none, the ore itself.
- **L290-L290** [Javadoc] → `public static boolean isReplaceableOreGen(IBlockState state, IBlockAccess access, BlockPos pos, Predicate<IBlockState> target)`
  > {@code Block.isReplaceableOreGen}'s body ({@code target.apply(state)}), answered for the remap too.
- **L313-L313** [Javadoc] → `private static boolean stoneAt(World world, BlockPos at, @Nullable Predicate<IBlockState> test)`
  > Whether an ore may replace the block at {@code at}: the generator's own test, or a deep stone.
- **L344-L344** [Javadoc] → `public static int targetY(int y)`
  > y 0 to 63 to y -64 to 62.
- **L353-L353** [Javadoc] → `public static boolean running()`
  > Whether a remapped run is in progress (for tests).
- **L358-L358** [Javadoc] → `public static final class Entities`
  > Entities a generator spawns in the second run are not added.

### `OreVeins`

`src/main/java/com/canoestudio/retrofuturelushcave/ores/OreVeins.java`

- **L25-L25** [Javadoc] → `private final long[] placed`
  > Vein blocks placed in this world this session, per metal number * 4 + kind (logged when the world unloads).
- **L27-L27** [Javadoc] → `private final int[] lowY`
  > The lowest and highest y of a placed ore or raw block, per metal number.
- **L56-L56** [Javadoc] → `public String name(int metal)`
  > The metal names, by metal number.
- **L61-L61** [Javadoc] → `public static List<String> table()`
  > The metals of the last world set up (for the census and the report).
- **L66-L70** [Javadoc] → `public static OreVeins of(OverworldNoise noise, IBlockState granite, IBlockState tuff)`
  > The veins of a world with this noise, or null when the setting is off or no listed metal has an ore here.
  >
  > @param granite the fill's granite and tuff as 1.12 states
- **L152-L152** [Javadoc] → `private static IBlockState chosen(List<IBlockState> stones, String which)`
  > The ore among a metal's that {@code modid:name} or {@code modid:name:meta} names, or null.
- **L186-L189** [Javadoc] → `public int apply(Chunk chunk, char[] blocks, int maxY)`
  > Places the veins of a finished chunk (its codes in {@code blocks}) into the 1.12 chunk's sections, below
  > {@code maxY}, where the finished chunk has plain stone or deepslate. Returns how many blocks were placed.
- **L222-L222** [Javadoc] → `private IBlockState state(int p, char[] blocks)`
  > The block of a found position over the finished chunk's code there.
- **L237-L240** [Javadoc] → `public java.util.Map<Integer, IBlockState> blocks(int cx, int cz, char[] blocks, int maxY)`
  > What {@link #apply} would place for a finished chunk, without placing it: Pipeline index ((x * 16 + z) * 384 +
  > y + 64) to state.
- **L251-L251** [Javadoc] → `public void logPlaced()`
  > One log line: what the veins placed in this world this session, per metal (when the world unloads).
- **L270-L270** [Javadoc] → `public boolean isVeinBlock(Block b)`
  > Whether a block is one of the veins' ores or raw blocks (for tests).

### `BlockPowderSnow`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/BlockPowderSnow.java`

- **L38-L38** [Javadoc] → `public static final Material MATERIAL`
  > Java's powder snow material: snow-colored, not solid, no collision, not replaceable.
- **L138-L138** [Javadoc] → `public static boolean feetIn(Entity entity)`
  > @return whether the block an entity's feet are in is powder snow
- **L143-L151** [Javadoc] → `private static void stick(Entity entity)`
  > Java's "stuck in block": no fall distance, and the next move goes at (0.9, 1.5, 0.9) of what was asked
  > from a standstill.
  >
  > <p>This runs at the end of a move. A living entity then takes gravity ((v - 0.08) * 0.98) before it
  > moves again, an item takes it (v - 0.04) at the start of its next tick, so a velocity of -0.04 and
  > -0.02 makes the next fall Java's 1.5 times one tick of gravity. Sideways the velocity is cleared, so
  > an entity moves only by what it pushes in one tick.
- **L165-L165** [Javadoc] → `public void onFallenUpon(World world, BlockPos pos, Entity entity, float fallDistance)`
  > No fall damage; the landing sound from 4 blocks up, as in Java.
- **L175-L178** [Javadoc] → `public PathNodeType getAiPathNodeType(IBlockState state, IBlockAccess world, BlockPos pos, @Nullable EntityLiving entity)`
  > Mobs do not path into powder snow, or over it: it does not hold them. Those that walk on it see a
  > solid block.
- **L219-L219** [Javadoc] → `public static void pickUp(World world, BlockPos pos, IBlockState state)`
  > Takes the block as a bucket would: gone, with its break effect.

### `BlockPowderSnowCauldron`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/BlockPowderSnowCauldron.java`

- **L103-L103** [Javadoc] → `public void onEntityCollision(World world, BlockPos pos, IBlockState state, Entity entity)`
  > An entity on fire in the snow is put out, and the snow it touched melts: a water cauldron one level lower.
- **L159-L159** [Javadoc] → `static void empty(EntityPlayer player, EnumHand hand)`
  > A bucket was emptied into a cauldron: survival players get the empty bucket back.
- **L167-L167** [Javadoc] → `static void fill(EntityPlayer player, EnumHand hand, ItemStack held, ItemStack filled)`
  > One empty bucket of a stack was filled: the filled one goes to the hand, the inventory or the ground.
- **L184-L188** [Javadoc] → `public static boolean snowInto(World world, BlockPos pos)`
  > Snow falling on a cauldron: an empty vanilla cauldron becomes level 1, ours gains a level.
  >
  > @return whether anything changed

### `Freezing`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/Freezing.java`

- **L45-L45** [Javadoc] → `public static final DamageSource FREEZE`
  > Java's {@code freeze} damage, Core's.
- **L47-L47** [Javadoc] → `public static final UUID SLOW`
  > The slowdown's modifier, Core's.
- **L52-L52** [Javadoc] → `private static final Field DATA`
  > Forge's per-entity data, null until something asks for it.
- **L63-L63** [Javadoc] → `static NBTTagCompound peek(Entity entity)`
  > @return the entity's powder snow data, or null if it has none; never creates any
- **L82-L82** [Javadoc] → `public static void markInSnow(EntityLivingBase entity)`
  > Powder snow touched this entity this tick: it is held, and freezes while {@code powderSnow.freezing} is on.
- **L104-L104** [Javadoc] → `public static boolean inSnow(Entity entity)`
  > @return whether powder snow touched the entity on its last move
- **L113-L113** [Javadoc] → `public static void setTicks(EntityLivingBase entity, int ticks)`
  > For tests and commands: sets the freeze ticks outright.
- **L126-L126** [Javadoc] → `public static boolean converting(Entity entity)`
  > @return whether a skeleton is shaking as it turns into a stray (a frozen mob's shaking is Core's)
- **L132-L132** [Javadoc] → `public static boolean shaking(Entity entity)`
  > @return whether the entity shakes: fully frozen, or a skeleton turning into a stray
- **L139-L139** [Javadoc] → `private static final class Ids`
  > Config id lists, parsed once per array the config holds.
- **L159-L162** [Javadoc] → `public static boolean spawnsInSnow(Entity entity)`
  > @return whether a mob may spawn inside powder snow: 1.17's entity types immune to it (strays, polar bears, snow
  > golems, the wither), whatever freezing's own immunity list says
- **L168-L168** [Javadoc] → `public static boolean freezeImmune(Entity entity)`
  > Core's {@code #immune_to_freezing}.
- **L187-L187** [Javadoc] → `public static boolean walkableId(ResourceLocation id)`
  > 26.4's {@code #powder_snow_walkable_mobs} by id: other backports' foxes and frostbites, and the config's list.
- **L193-L193** [Javadoc] → `static final ResourceLocation FROSTBITE`
  > Game Drops' frostbite (26.4).
- **L196-L196** [Javadoc] → `public static boolean canWalkOn(Entity entity)`
  > @return whether powder snow holds this entity up: a mob that walks on it, or anything in warm boots (Core's list)
- **L204-L204** [Javadoc] → `public static boolean canFreeze(EntityLivingBase e)`
  > Core's {@code canFreeze}.
- **L221-L221** [Javadoc] → `static void tick(EntityLivingBase e)`
  > Every living entity, every tick, both sides. Does nothing for one powder snow never touched.
- **L257-L261** [Javadoc] → `private static void climb(EntityLivingBase e)`
  > Anything that walks on powder snow climbs out of it as up a ladder: pushing against it or jumping
  > while its feet are in it. Java sets 0.2 after the move, which gravity and the 1.5 make 0.1764 on the
  > next; this runs before the move, so it sets that.
- **L274-L274** [Javadoc] → `private static void hop(EntityLiving e)`
  > Java's climb-on-top goal: a mob that walks on powder snow jumps while it is in it and has room above.
- **L301-L301** [Javadoc] → `static void startTracking(EntityPlayerMP watcher, Entity target)`
  > A player starts seeing an entity: tell them if it is a skeleton shaking into a stray.
- **L309-L309** [Javadoc] → `static void joined(Entity entity)`
  > An entity (re)enters a world: its watchers are new, so what was sent no longer counts.
- **L317-L317** [Javadoc] → `public static void received(Entity entity, int ticks, int flags)`
  > Client side, from {@link PacketFreeze}.

### `ItemPowderSnowBucket`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/ItemPowderSnowBucket.java`

- **L48-L48** [Javadoc] → `public boolean place(World world, BlockPos pos, EntityPlayer player)`
  > Puts powder snow at a position with the bucket's sound; the caller has checked it may.

### `PacketFreeze`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/PacketFreeze.java`

- **L38-L38** [Javadoc] → `public static final class Handler implements IMessageHandler<PacketFreeze, IMessage>`
  > Names no client type: the work is in the client class, which only a client loads.

### `PowderSnowContent`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/PowderSnowContent.java`

- **L37-L37** [Javadoc] → `public static final String[] BLOCK_NAMES`
  > Every block name this stream registers, for Core's ownership table.
- **L70-L70** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: tells Core which blocks are ours (or, switched off, that nobody provides them).
- **L75-L75** [Javadoc] → `public static void init()`
  > From the mod's init: events, generation, dispensers.
- **L85-L88** [Javadoc] → `private static void dispensers()`
  > A dispenser places powder snow from its bucket into air, and takes powder snow with an empty bucket.
  > The empty bucket keeps whatever behavior it had for everything else.

### `PowderSnowEvents`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/PowderSnowEvents.java`

- **L41-L41** [Javadoc] → `public final class PowderSnowEvents`
  > Everything powder snow does through events. Registered from the mod's init only when the stream is on.
- **L46-L46** [Javadoc] → `private final Random random`
  > Our own, so the cauldron rolls do not shift the world's random sequence.
- **L73-L73** [Javadoc] → `public void hurtSound(PlaySoundAtEntityEvent event)`
  > A fully frozen player's hurt sound is Java's freezing one.
- **L82-L82** [Javadoc] → `public void worldLoad(WorldEvent.Load event)`
  > Java's freezeDamage game rule, for worlds that do not have it yet.
- **L91-L91** [Javadoc] → `public void checkSpawn(LivingSpawnEvent.CheckSpawn event)`
  > Mobs do not spawn inside powder snow, except those it cannot hurt.
- **L105-L105** [Javadoc] → `public void playerTick(TickEvent.PlayerTickEvent event)`
  > Light as a Rabbit: standing on powder snow in boots that hold. Looked at four times a second.
- **L122-L122** [Javadoc] → `public static void dropShoulderParrots(EntityPlayer player)`
  > 1.17: parrots leave a player's shoulders in powder snow, as they do in water ({@code Player.aiStep}).
- **L138-L142** [Javadoc] → `public void fireballImpact(net.minecraftforge.event.entity.ProjectileImpactEvent.Fireball event)`
  > 1.17: a burning fireball (a fire charge or a blaze's, or a ghast's) flies through powder snow and melts it with
  > {@code mobGriefing} on, as 1.18.2's {@code PowderSnowBlock.entityInside} with a projectile that has no
  > collision with it. 1.12.2 would stop it on the block, so the impact is cancelled and it flies on.
- **L169-L169** [Javadoc] → `public void fillBucket(FillBucketEvent event)`
  > An empty bucket takes powder snow, through the same event that lets a bucket take a modded liquid.
- **L193-L193** [Javadoc] → `public void bucketOnCauldron(PlayerInteractEvent.RightClickBlock event)`
  > A powder snow bucket fills a vanilla cauldron (whatever is in it) and a lava cauldron. Ours handles itself.
- **L216-L220** [Javadoc] → `public void worldTick(TickEvent.WorldTickEvent event)`
  > 1.12 calls a block's rain hook only where it rains, never where it snows, so this is our own pass over
  > the loaded chunks while the weather is on: vanilla's one column in sixteen chunks a tick, and Java's
  > one in ten for a cauldron under snow.
- **L239-L239** [Javadoc] → `static boolean snowfall(World world, BlockPos pos, Random random)`
  > One snowfall roll on the block under the sky at a column.
- **L248-L248** [Javadoc] → `public static boolean snowsAt(World world, BlockPos pos)`
  > @return whether the weather at a position is snow: a biome with weather, cold enough at that height

### `PowderSnowGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/PowderSnowGenerator.java`

- **L43-L46** [Javadoc] → `public static int patch(World world, Random random, int centerX, int centerZ, int minY, boolean climate)`
  > @param climate false places the patch on any ground at any height (for tests)
  > @return how many blocks became powder snow
- **L80-L80** [Javadoc] → `private static BlockPos surface(World world, int x, int z, int minY, boolean climate)`
  > @return the top ground block of a column if a patch may take it, else null
- **L96-L96** [Javadoc] → `private static boolean ground(IBlockState state)`
  > What a patch replaces: the natural ground of snowy heights, never ores, ice, water or anything built.

### `StrayConversion`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/StrayConversion.java`

- **L12-L12** [Javadoc] → `private static final String[] KEPT`
  > What Java's conversion carries over; the stray is otherwise new, at full health.
- **L19-L19** [Javadoc] → `static boolean tick(EntitySkeleton skeleton, NBTTagCompound f, boolean inSnow)`
  > @return whether the skeleton is shaking (converting)

### `PowderSnowClient`

`src/main/java/com/canoestudio/retrofuturelushcave/powdersnow/client/PowderSnowClient.java`

- **L26-L26** [Javadoc] → `private float shake`
  > What the shake added to the body yaw in Pre, taken back in Post.
- **L36-L36** [Javadoc] → `public static void receive(final int entityId, final int ticks, final int flags)`
  > From the network thread: applied on the client thread, to the entity if the client has it.
- **L52-L52** [Javadoc] → `public void fogColor(EntityViewRenderEvent.FogColors event)`
  > The powder snow fog color of Java.
- **L62-L62** [Javadoc] → `public void fogDensity(EntityViewRenderEvent.FogDensity event)`
  > The powder snow fog of Java: linear, from the eye to 2 blocks.
- **L74-L74** [Javadoc] → `public void shakeStart(RenderLivingEvent.Pre<EntityLivingBase> event)`
  > The shake of Java: the body swings by cos(age * 3.25) * pi * 0.4 degrees.

### `LocalMobCap`

`src/main/java/com/canoestudio/retrofuturelushcave/spawning/LocalMobCap.java`

- **L30-L30** [Javadoc] → `public static final double RANGE_SQ`
  > 1.18.2's {@code ChunkMap.playerIsCloseEnoughForSpawning}: within 128 blocks of the chunk's center.
- **L38-L38** [Javadoc] → `private static final class State`
  > One tick's counts in one world.
- **L64-L64** [Javadoc] → `void add(Entity e)`
  > 1.18.2's {@code addMob}: the mob counts for every player near its chunk.
- **L88-L88** [Javadoc] → `List<EntityPlayer> near(int cx, int cz)`
  > 1.18.2's {@code getPlayersCloseForSpawning}.
- **L111-L111** [Javadoc] → `boolean canSpawn(EnumCreatureType type, int cx, int cz)`
  > 1.18.2's {@code canSpawn}: one player near the chunk with room in the category is enough.
- **L147-L147** [Javadoc] → `public static boolean canSpawn(WorldServer world, EnumCreatureType type, int chunkX, int chunkZ)`
  > @return whether 1.18's local cap lets this category spawn in this chunk now
- **L152-L152** [Javadoc] → `public static int count(WorldServer world, EntityPlayer player, EnumCreatureType type)`
  > @return how many mobs of a category count toward a player's own cap now
- **L158-L158** [Javadoc] → `public static void forget(World world)`
  > Forgets this tick's counts, so they are taken again (for the self-test, which changes them within a tick).
- **L175-L175** [Javadoc] → `public static void join(EntityJoinWorldEvent event)`
  > A mob that joins while a tick's counts are kept (one the spawner just made) counts at once.

### `SnowSpawns`

`src/main/java/com/canoestudio/retrofuturelushcave/spawning/SnowSpawns.java`

- **L41-L41** [Javadoc] → `public static boolean extraBlock(EntityLiving mob, IBlockState below)`
  > @return whether 1.18.2's spawn block tag has the block the mob would spawn on, other than the grass block
- **L51-L51** [Javadoc] → `public static boolean canSpawnHere(EntityLiving mob)`
  > 1.18.2's rule for a place on one of the tags' blocks other than grass, with 1.12.2's other tests.

### `SpawnLight`

`src/main/java/com/canoestudio/retrofuturelushcave/spawning/SpawnLight.java`

- **L35-L35** [Javadoc] → `private static final ConcurrentHashMap<Class<?>, Boolean> USES_VANILLA_LIGHT`
  > Per mob class: whether it uses 1.12.2's light test, so this rule replaces it.
- **L54-L54** [Javadoc] → `public static boolean applies(EntityMob mob)`
  > @return whether this mob uses 1.12.2's {@code EntityMob.isValidLightLevel}, so 1.18's rule replaces it
- **L92-L95** [Javadoc] → `public static boolean canSpawnHere(EntityMob mob)`
  > 1.12.2's {@code EntityMob.getCanSpawnHere} and the {@code isNotColliding} test after it (an allowed spawn skips
  > vanilla's own), with 1.18.2's light test in place of 1.12.2's.
- **L118-L118** [Javadoc] → `public static boolean isDarkEnoughToSpawn(World world, BlockPos pos, Random random, boolean thundering)`
  > 1.18.2's {@code Monster.isDarkEnoughToSpawn}.
- **L129-L132** [Javadoc] → `static int rawBrightness(World world, BlockPos pos, boolean thundering)`
  > 1.18.2's {@code getMaxLocalRawBrightness}: the greater of the darkened sky light and the block light, with the
  > sky darkened by 10 in a thunderstorm. Like 1.12.2's thunder test, it swaps the world's darkening for the call.
- **L154-L154** [Javadoc] → `public static boolean wildUpdateOwnsNether()`
  > @return whether Wild Update Backport is installed with its Nether spawn light change on

### `SquidSpawns`

`src/main/java/com/canoestudio/retrofuturelushcave/spawning/SquidSpawns.java`

- **L34-L34** [Javadoc] → `public static boolean canSpawnAt(World world, BlockPos pos)`
  > 1.18.2's rule for a squid at this block.

### `BiomeMap`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/BiomeMap.java`

- **L90-L90** [Javadoc] → `private final boolean[] registered`
  > Whether a mod registers a 1.12 biome under the 1.18 name (so it is that biome, spawns and all).
- **L108-L108** [Javadoc] → `private static Biome modern(String name)`
  > A biome a family backport registered under this 1.18 name, if any (never vanilla 1.12's own, whose names differ).
- **L125-L129** [Javadoc] → `private static final java.util.Map<String, Integer> UPGRADED`
  > 1.12's biomes as 1.18 names them after an old world is upgraded (Mojang's renames, with the biomes 1.18 removed
  > as their 1.18 replacements: hills and mutated variants as their base biome, mountains as windswept hills, snowy
  > mountains as snowy plains, the badlands plateaus as badlands).
- **L201-L204** [Javadoc] → `public static int upgraded(Biome legacy)`
  > The 1.18 biome id an old 1.12 chunk's biome becomes in an upgraded world: vanilla's by Mojang's renames, a
  > family backport's registered under a 1.18 name as that biome, or -1 for another mod's biome.
- **L227-L227** [Javadoc] → `public Biome biome(int modern)`
  > The 1.12 biome of a 1.18 biome id.
- **L232-L232** [Javadoc] → `public boolean registered(int modern)`
  > Whether some mod registers a 1.12 biome under this 1.18 biome's name (not a nearest stand-in).
- **L237-L237** [Javadoc] → `public byte id(int modern)`
  > Its numeric 1.12 id, as a chunk's biome array holds it.
- **L242-L242** [Javadoc] → `private ModdedBiomes modded`
  > Other mods' biomes in the 1.18 terrain, or null for none (the world is 1.18's).
- **L255-L255** [Javadoc] → `public Biome biome(int modern, int x, int z)`
  > The 1.12 biome of 1.18 biome {@code modern} at block x, z: a modded biome where one takes its place.
- **L262-L262** [Javadoc] → `public byte id(int modern, int x, int z)`
  > {@link #biome(int, int, int)}'s numeric id.

### `ChunkBiomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ChunkBiomes.java`

- **L34-L34** [Javadoc] → `private List<Map<EnumCreatureType, List<Biome.SpawnListEntry>>> caves`
  > Per cave biome (0 dripstone, 1 lush), its spawn lists by group; built on first use.
- **L44-L48** [Javadoc] → `private static long key(int cx, int cz)`
  > A chunk's map key. The packed position is multiplied by an odd constant (a bijection, so two chunks never share
  > a key): the packed long's own hash is {@code cx ^ cz}, which every chunk on a diagonal shares, and the map's
  > buckets turned into trees that every biome lookup searched.
- **L53-L53** [Javadoc] → `synchronized void put(int cx, int cz, byte[] quarts)`
  > A generated chunk's stored biomes (BiomeSource.fillChunk's layout); the array is kept.
- **L59-L59** [Javadoc] → `synchronized byte[] kept(int cx, int cz)`
  > The stored biomes kept for a chunk (not computed), or null.
- **L69-L72** [Javadoc] → `synchronized byte[] quarts(int cx, int cz)`
  > A loaded chunk's stored biomes (BiomeSource.fillChunk's layout; the kept array, not to be written), or null for
  > a chunk not loaded.
- **L116-L116** [Javadoc] → `synchronized int biome(int x, int y, int z)`
  > 1.18's biome id at a block (the zoomed biome, as its mob spawner and F3 screen read it).
- **L121-L121** [Javadoc] → `synchronized List<Biome.SpawnListEntry> spawns(EnumCreatureType type, int x, int y, int z)`
  > The spawn list for a group at a block: its 1.18 biome's (see the class comment).
- **L142-L146** [Javadoc] → `private static Map<EnumCreatureType, List<Biome.SpawnListEntry>> caveLists(boolean lush)`
  > OverworldBiomes.lushCaves / dripstoneCaves: BiomeDefaultFeatures.commonSpawns (caveSpawns and monsters(95, 5,
  > 100)), lush caves' axolotls and tropical fish, dripstone caves' drowned. Axolotls have their own spawner here
  > ({@code axolotl.AxolotlSpawning}, which asks this mod's lush caves), so they are not in a list.
- **L180-L180** [Javadoc] → `private static EnumCreatureType group(String category)`
  > 1.18's MobCategory as a 1.12 group: vanilla's four, or one a mod added under the 1.18 name (any prefix).
- **L196-L196** [Javadoc] → `private static Class<? extends EntityLiving> mob(String name)`
  > A living mob registered under the 1.18 name: vanilla's first, then any mod's (the first by id).

### `ClientBiomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ClientBiomes.java`

- **L13-L13** [Javadoc] → `private static int dimension`
  > The dimension the chunks are from, or {@link Integer#MIN_VALUE} while nothing has arrived.
- **L51-L51** [Javadoc] → `static void put(int dim, long seed, int cx, int cz, byte[] quarts)`
  > From the packet: a chunk's stored biomes (the array is kept).
- **L63-L63** [Javadoc] → `static void remove(int cx, int cz)`
  > The client unloaded a chunk.
- **L69-L69** [Javadoc] → `static void forget()`
  > The client left its world (a dimension change, a disconnect).
- **L78-L78** [Javadoc] → `public static boolean active(World world)`
  > @return whether the server sends 1.18's biomes for this client world
- **L83-L83** [Javadoc] → `public static boolean has(int cx, int cz)`
  > @return whether the client holds a chunk's biomes (for the self-test)
- **L88-L88** [Javadoc] → `public static int size()`
  > @return how many chunks' biomes the client holds (for the self-test)
- **L93-L96** [Javadoc] → `public static int biome(World world, int x, int y, int z)`
  > 1.18's biome id at a block ({@code core.Biomes}), as 1.18's client reads it; -1 where this world has no 1.18
  > biomes or the chunk has not arrived.

### `DappledForest`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/DappledForest.java`

- **L28-L28** [Javadoc] → `static DappledForest of(int editions)`
  > Game Drops' vegetation, or null for a world without its edition (or a Game Drops without the method).
- **L49-L49** [Javadoc] → `void populate(World world, int x, int z)`
  > The vegetal step for population of chunk x, z (the square from x * 16 + 8, z * 16 + 8).

### `DynamicTreesGate`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/DynamicTreesGate.java`

- **L23-L23** [Javadoc] → `static Decorator.TreeGate of(World world, BiomeMap map)`
  > The gate for a world, or null when Dynamic Trees is not installed.
- **L43-L47** [Javadoc] → `private final java.util.Map<Long, java.util.List<Object[]>> handed`
  > Dynamic Trees - Backport's trees (cherry, mangrove, pale oak) where the 1.18 terrain places them, by the chunk
  > whose population grows them: the chunk being generated is not in the world yet, so each is grown once its spot
  > is populated ({@link #growHanded}), through Backport Core as the backports' own decoration grows them.
- **L64-L68** [Javadoc] → `public boolean handRooted(String name, int x, int y, int z, int rootY)`
  > Dynamic Trees - Backport's azalea where a root system found its tree's spot over a lush cave: grown once that
  > spot is populated, as the trees {@link #hand} takes, and only where it grew the root system's rooted dirt and
  > hanging roots follow ({@link LushCaveGenerator#placeRoots}). Where Dynamic Trees refuses, nothing is placed.
- **L80-L80** [Javadoc] → `private static boolean installed(String name)`
  > Whether Dynamic Trees - Backport has this species: made only with the backport that owns the tree.
- **L90-L90** [Javadoc] → `private final java.util.ArrayDeque<Object[]> waiting`
  > Trees whose population came while another chunk's trees were growing: grown after those, not inside them.
- **L94-L98** [Javadoc] → `void growHanded(int cx, int cz, java.util.Random random)`
  > From the chunk's population (server thread): grows the trees handed over in its square. A tree that reaches a
  > chunk not generated yet makes the game generate and populate it from inside this call; that chunk's trees wait
  > until this chunk's are done, so the populations never nest deeper than one.

### `FluidUpdates`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/FluidUpdates.java`

- **L39-L39** [Javadoc] → `private static final int LAVA_LEVEL`
  > Below this only the global lava fills, unflagged (NoiseBasedAquifer).
- **L42-L42** [Javadoc] → `private static final class Pending`
  > A chunk the generator made whose updates have not run yet.
- **L45-L45** [Javadoc] → `IntSet opened`
  > Fluid sources (POST entries) a population opened, flagged by the aquifer.
- **L47-L47** [Javadoc] → `IntSet written`
  > Positions the population set (entries of kind 0): no longer the terrain's fluid.
- **L55-L59** [Javadoc] → `private static final Map<Chunk, Pending> PENDING`
  > Chunks with updates still to run (weak: an unloaded chunk's entry goes with it, after its save wrote it). Every
  > chunk the generator makes is here until its updates run, with no updates of its own too: a population may open
  > its fluids. Its monitor guards the entries' sets.
- **L61-L61** [Javadoc] → `private static final Set<Chunk> CHECK`
  > Chunks to look at after this tick: loaded, or next to one that loaded.
- **L64-L64** [Javadoc] → `public static long applied`
  > Counters (self-test, log).
- **L67-L67** [Javadoc] → `public static long openedTicked`
  > Fluid sources a population opened that got their update.
- **L69-L69** [Javadoc] → `public static long modernRuns`
  > Chunks whose newer features (ModernFeatures) ran.
- **L71-L71** [Javadoc] → `public static long nanos`
  > Time spent running updates (not looking for ready chunks), in nanoseconds.
- **L73-L73** [Javadoc] → `public static long writeNanos`
  > Time spent in {@link #populationWrite}, in nanoseconds, while {@link #timing} is set (self-test).
- **L77-L77** [Javadoc] → `private static Chunk lastChunk`
  > The last chunk {@link #populationWrite} looked up and its entry (populations write one chunk at a time).
- **L84-L84** [Javadoc] → `static void put(Chunk chunk, int[] updates)`
  > A chunk the generator just made: its updates wait for its neighbors.
- **L92-L92** [Javadoc] → `public static int[] pending(Chunk chunk)`
  > For the self-test: the updates a loaded chunk still waits with (null for none).
- **L104-L104** [Javadoc] → `public static int[] opened(Chunk chunk)`
  > For the self-test: the fluid sources a population opened in a chunk still waiting (null for none).
- **L112-L112** [Javadoc] → `public static int[] own(Chunk chunk)`
  > For the self-test: the generator's own updates of a chunk still waiting, without the opened fluids.
- **L120-L120** [Javadoc] → `public static boolean waiting(Chunk chunk)`
  > For the self-test: whether the chunk still waits (its updates have not run).
- **L170-L170** [Javadoc] → `private static int[] withOpened(Pending p)`
  > The chunk's updates, then the opened fluids not already among them. Holding PENDING's monitor.
- **L195-L199** [Javadoc] → `public static void populationWrite(ChunkPos populating, Chunk chunk, BlockPos pos, IBlockState state)`
  > {@code Chunk.setBlockState}, at its start (patched in by {@code height.asm.ChunkPatch}): {@code populating} is
  > Forge's {@code Chunk.populating}, the chunk being populated, null outside {@code Chunk.populate}. Records the
  > block as set by the population, and, if it does not stop motion, the flagged fluid sources it opens.
- **L251-L251** [Javadoc] → `private static void opening(World world, ChunkProviderServer provider, FluidMarks marks, Chunk from, int x, int y, int z)`
  > A fluid next to an opening: kept if it is a flagged source of a chunk still waiting that the population left.
- **L282-L282** [Javadoc] → `private static boolean source(World world, BlockPos at, IBlockState state)`
  > A water or lava source, or water kept in a block (only with waterlogging installed).
- **L326-L326** [Javadoc] → `public static void run(WorldServer world)`
  > Runs the updates of every chunk looked at that is ready now (the world tick's end; the self-test).
- **L364-L367** [Javadoc] → `public static volatile java.util.function.BiFunction<WorldServer, Chunk, Boolean> populated`
  > Whether a column's population ran, where vanilla's flag does not say (a Cubic Chunks world populates cubes:
  > {@code cubic.CubicWorlds}); null answers leave it to the flag. Null without Cubic Chunks.
- **L376-L376** [Javadoc] → `private static boolean ready(WorldServer world, Chunk c)`
  > The 3x3 around is loaded and the populations that write into the chunk ran.
- **L390-L390** [Javadoc] → `private static void apply(World world, Chunk chunk, int[] updates, int own)`
  > The updates; from index {@code own} on, the fluid sources the population opened.
- **L471-L471** [Javadoc] → `static final class IntSet`
  > A small set of ints (open addressing; 0 is a valid key, kept apart).

### `HeldStore`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/HeldStore.java`

- **L36-L36** [Javadoc] → `private final java.util.Set<Long> noFile`
  > Regions found without a file: only {@link #region} creates one, so none is looked for on disk again.
- **L38-L41** [Javadoc] → `private volatile boolean closed`
  > Set by {@link #close}: no region file is opened or kept after it. The world still saves and reads a few chunks
  > after its Unload event; a file reopened then was never closed, and Windows would not let the world be deleted.
- **L43-L43** [Javadoc] → `private final Map<Long, byte[]> pending`
  > Bytes handed to the writer and not yet written, by chunk.
- **L52-L52** [Javadoc] → `final Journal journal`
  > The decoration journal.
- **L54-L54** [Javadoc] → `private List<byte[]> pendingRecords`
  > Records found on disk when the world loaded, replayed by {@link #recover} (then null).
- **L56-L56** [Javadoc] → `private final File chunkRegions`
  > The game's region files of this world's chunks.
- **L58-L61** [Javadoc] → `private final TreeMap<Integer, List<long[]>> released`
  > Per journal segment, the chunks that settled while it was written and that it (or this store's entry) must
  > give back until the game has them on disk: the key, and 1 if this store holds an entry to forget then.
- **L63-L63** [Javadoc] → `private int oldest`
  > The oldest segment still on disk.
- **L65-L65** [Javadoc] → `private volatile int checkpointWritten`
  > The last segment whose world save's entries are all written (set by the writer thread).
- **L67-L67** [Javadoc] → `private long savedLsn`
  > The number of the last journal record when the world was last saved (state.dat).
- **L69-L69** [Javadoc] → `private final Map<Long, int[]> headers`
  > Region headers read while pruning, by region key (1024 offsets each, null for no file).
- **L82-L85** [Javadoc] → `void open(Pipeline pipeline)`
  > Reads the journal left on disk and has the pipeline journal its finishes, numbered after every record and
  > entry there may be. Once, after {@link #loadState} and before the first chunk is finished.
- **L102-L105** [Javadoc] → `void recover(Pipeline pipeline)`
  > After a crash (records on disk): puts the held chunks back as the last record left them, writes them, and
  > deletes the old segments. Once, before the first chunk is finished or the world saved; nothing without records.
- **L126-L126** [Javadoc] → `void beforeChunkSave()`
  > The game is about to write a chunk: every journal record handed over so far goes first.
- **L131-L134** [Javadoc] → `void checkpoint()`
  > The world saved (the held chunks were just handed over): closes the journal segment, and deletes the
  > segments nothing needs any more.
- **L173-L173** [Javadoc] → `boolean durable(int cx, int cz)`
  > Whether the game has written chunk cx, cz to its region file (pending writes do not count).
- **L204-L204** [Javadoc] → `private RegionFile region(int cx, int cz, boolean create)`
  > The region file holding chunk cx, cz, or null if it does not exist and create is false.
- **L329-L329** [Javadoc] → `java.util.function.BiPredicate<Integer, Integer> upgrading`
  > An upgraded world's old chunks still to get their part below y 0 (they go through the pipeline), or null.
- **L337-L337** [Javadoc] → `void flush()`
  > Waits until every write handed over so far is done.
- **L347-L347** [Javadoc] → `void close()`
  > Writes what is waiting, then closes the files (after the world's last save: its chunks are on disk).
- **L378-L378** [Javadoc] → `private byte[] readClosed(int cx, int cz)`
  > A held chunk read after {@link #close}: its region file is opened for the read and closed again.

### `ModDecoration`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModDecoration.java`

- **L27-L27** [Javadoc] → `private static int decorating`
  > Set while a modded biome decorates a chunk: 1.12's ores and springs are denied ({@link Deny}).
- **L35-L35** [Javadoc] → `static void populate(IChunkGenerator generator, World world, int x, int z, boolean village, @Nullable ModernFeatures modern, @Nullable ModdedBiomes modded)`
  > The events of 1.12's population for chunk x, z (see the class comment).
- **L72-L77** [Javadoc] → `private static void decorateModded(World world, Random rand, BlockPos pos, Biome biome)`
  > Another mod's biome ({@link ModdedBiomes}) decorates the chunk as in a Default world: its own {@code decorate}
  > (its decorator, with every decoration event, which Biomes O' Plenty generates in), while the 1.18 trees and
  > plants step aside there. 1.12's ores, water and lava springs and sand, gravel and clay patches are denied: the 1.18
  > terrain has its own.
- **L116-L121** [Javadoc] → `private static java.util.List<BlockPos> thaw(World world, BlockPos pos)`
  > Takes the single snow layers off the top of the chunk's population area (16 by 16 from 8 blocks in, where
  > 1.12's decoration places), for {@link #decorateModded}.
  >
  > @return where they came off (laid again after the decoration)
- **L138-L142** [Javadoc] → `public static final class Deny`
  > Denies 1.12's ores, springs and sand, gravel and clay patches while a modded biome decorates (last, after every
  > other listener, which still run): the 1.18 features placed their own, and 1.12's patches on a 1.18 river floor
  > over a cave fell as hundreds of falling blocks per run.
- **L162-L162** [Javadoc] → `static Decorator.TreeGate gate(@Nullable final Decorator.TreeGate a, @Nullable final Decorator.TreeGate b)`
  > Both gates, either may leave a kind out (null for none).
- **L191-L194** [Javadoc] → `static Decorator.TreeGate quarkStones()`
  > Quark's stone revamp: RevampStoneGen denies 1.12's GRANITE, DIORITE and ANDESITE ore events for each stone it
  > generates itself ({@code StoneInfo.enabled}), in every dimension; null when Quark or the feature is absent.

### `ModdedBiomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModdedBiomes.java`

- **L44-L44** [Javadoc] → `private static final String[] TAGS`
  > The BiomeDictionary types that tell biomes apart here, in bit order.
- **L126-L126** [Javadoc] → `static final Set<String> FAMILY`
  > The modids whose biomes {@link BiomeMap} places by their 1.18 names: the family's.
- **L134-L134** [Javadoc] → `static final class Entry`
  > A modded biome placed in the 1.18 terrain.
- **L142-L142** [Javadoc] → `final IBlockState seaFloor`
  > Its floor under water when it names one other than dirt (Biomes O' Plenty's seaFloorBlock), or null.
- **L159-L159** [Javadoc] → `private final Entry[] entries`
  > Every modded biome a region names.
- **L165-L165** [Javadoc] → `static final int VANILLA`
  > Region 0, vanilla's: its answers are the 1.18 terrain's own.
- **L167-L167** [Javadoc] → `static final int BOP`
  > Biomes O' Plenty 1.18.2's regions, registered after vanilla's in TerraBlender's order.
- **L170-L170** [Javadoc] → `static final int OTHERS`
  > Every other mod's biomes: vanilla's parameter list with them in their hosts' slots.
- **L176-L176** [Javadoc] → `private final RegionTree[] trees`
  > Per region, its parameter list, or null (vanilla's, or a region without biomes).
- **L190-L190** [Javadoc] → `private final class Kit`
  > A thread's climate sampler, region layer and per-quart answers.
- **L203-L203** [Javadoc] → `int answer(int qx, int qz)`
  > The entry a region's parameter list names at a quart column's surface, or -1 (the 1.18 biome).
- **L241-L241** [Javadoc] → `private static final Map<String, String> BOP_ALIASES`
  > Biomes O' Plenty 1.18 names whose 1.12 biome has another name.
- **L254-L257** [Javadoc] → `static ModdedBiomes create(long seed, OverworldNoise noise, Climate climate, WorldOptions options)`
  > The modded biomes of a new world's terrain, or null when the config turns them off or no installed mod has one:
  > then the world is 1.18's.
- **L318-L318** [Javadoc] → `static Set<String> configExcluded()`
  > The config's moddedBiomesExcluded, lowercase.
- **L329-L334** [Javadoc] → `public static int[] weights(boolean bop, boolean others, int share)`
  > The region weights (vanilla, Biomes O' Plenty, its rare one, the other mods'): the config's, or with a world's
  > modded share (percent) vanilla's weight set so the modded regions present take that share of the draws. At 100
  > vanilla's region is left out; where a modded region names a 1.18 biome (oceans, rivers, caves, many of Biomes O'
  > Plenty's slots), the 1.18 biome still stands, so the world keeps those.
- **L357-L357** [Javadoc] → `static int configShare(boolean bop, boolean others)`
  > The modded share (percent) the config's weights give, with the regions present; 0 with none.
- **L364-L367** [Javadoc] → `public static Map<String, Integer> participants()`
  > The mods whose overworld biomes can take part (Biomes O' Plenty, and those with biomes in Forge's BiomeManager),
  > by mod id, with their biome count, the config's exclusions applied. For the Customize screen.
- **L397-L397** [Javadoc] → `public static int defaultShare(Set<String> excludedMods)`
  > The modded share (percent) the config's weights give for the mods present, leaving out the given ones.
- **L415-L420** [Javadoc] → `private static void bopRegions(Map<String, Biome> bop, List<Entry> entries, Map<Biome, Integer> index, RegionTree[] trees, StringBuilder plan)`
  > Biomes O' Plenty 1.18.2's common and rare regions ({@link BopRegionBuilder}) over the 1.12 biomes: a 1.18 name
  > takes the 1.12 biome of that name (or its {@link #BOP_ALIASES 1.12 name}); a 1.18 name 1.12 never had takes a
  > 1.12 biome the 1.18 tables have no slot for, the closest to the 1.18 biome the slot falls back to (as the host
  > matching places other mods' biomes); one left over falls back as Biomes O' Plenty's own tables do.
- **L487-L490** [Javadoc] → `private static RegionTree othersRegion(Climate climate, Map<ResourceLocation, Entry> others, List<Entry> entries, Map<Biome, Integer> index, StringBuilder plan)`
  > The region for every other mod's biomes: vanilla's parameter list with each modded biome in the slots of the
  > 1.18 biomes it fits ({@link #hosts}), a host's slots shared out among its modded biomes in turn.
- **L573-L573** [Javadoc] → `private static Map<String, Biome> biomesOPlenty(Set<String> excluded)`
  > Biomes O' Plenty's present overworld biomes (its config decides which), by registry path.
- **L626-L626** [Javadoc] → `private static final int KIND`
  > The tags that say what kind of land a biome is: these must agree before the climate counts.
- **L629-L629** [Javadoc] → `private static final double MARGIN`
  > How much worse than its best host a host may score and still get the modded biome.
- **L640-L640** [Javadoc] → `static void hosts(Biome biome, boolean[] out)`
  > The 1.18 biomes a modded biome takes the place of: those that score within {@link #MARGIN} of its best.
- **L649-L652** [Javadoc] → `static double[] scores(Biome biome)`
  > How well a modded biome fits each 1.18 biome (lower is better; MAX_VALUE where it is of another kind: land,
  > mountain, river, beach, ocean, mushroom): kind tags, temperature, rainfall and the other tags.
- **L718-L718** [Javadoc] → `List<Biome> biomes()`
  > Every modded biome the regions place ({@code /locate biome}'s possible biomes).
- **L727-L727** [Javadoc] → `Entry at(int x, int z, int host)`
  > The modded biome in place of 1.18 biome {@code host} at block x, z, or null for the 1.18 biome itself.
- **L739-L739** [Javadoc] → `int region(int x, int z)`
  > The region at block x, z (for the probe).
- **L744-L747** [Javadoc] → `com.canoestudio.retrofuturelushcave.terrain.core.Decorator.TreeGate gate(final ModernBiomeProvider provider)`
  > The 1.18 trees, cacti and surface plants step aside in a chunk whose center a modded biome holds: that biome's
  > own decoration grows there ({@code ModDecoration}). Asked on the server thread.
- **L761-L761** [Javadoc] → `boolean hosts(int host)`
  > Whether a modded biome may take this 1.18 biome's place (a 1.18.2 surface biome).
- **L766-L766** [Javadoc] → `Entry entry(@Nullable Biome biome)`
  > The entry of a modded biome placed here, or null for any other biome.

### `ModernBiomeProvider`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernBiomeProvider.java`

- **L32-L32** [Javadoc] → `int modern(int x, int z)`
  > The 1.18 biome at the quart holding block x, z, at the column's surface.
- **L45-L45** [Javadoc] → `public int modernBiome(int x, int z)`
  > The 1.18 biome id at block x, z (the quart at its surface).

### `ModernFeatures`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernFeatures.java`

- **L42-L42** [Javadoc] → `private final Set<IEventListener> skipped`
  > Tricky Trials' FloraGen listeners on the event bus, left out of the decoration event here.
- **L45-L45** [Javadoc] → `private final Decorator.TreeGate gate`
  > Dynamic Trees' gate, asked again before the cactus patches (null: none).
- **L65-L65** [Javadoc] → `static ModernFeatures of(@Nullable Decorator.TreeGate gate)`
  > Tricky Trials' spring plants, or null when it is not installed (or its plants are turned off).
- **L135-L138** [Javadoc] → `private static List<String> order(Map<String, List<String>> features)`
  > One order for every biome's patches that keeps each biome's own order (they are all cut from 1.21.5's one
  > vegetal step order): each list's neighbors are edges, ties go by name.
- **L180-L180** [Javadoc] → `Decorator.TreeGate cactusGate()`
  > Leaves the cactus patches to Tricky Trials ({@link Decorator.TreeGate#CACTUS}).
- **L185-L185** [Javadoc] → `static int[] withVegetation(int[] updates)`
  > The chunk's vegetation request, added to the updates the chunk waits with.
- **L193-L193** [Javadoc] → `void postDecorated(Event event)`
  > Posts the event to every listener but Tricky Trials' own 1.12.2 decoration (EventBus.post, without it).
- **L206-L209** [Javadoc] → `void run(World world, Chunk chunk, int[] requests)`
  > Runs a chunk's requests, in the order the core made them (its trees' fallen trees and leaf litter), then its
  > patches; the chunk and its eight neighbors are in the world.
- **L233-L233** [Javadoc] → `private void vegetation(World world, Random rand, Chunk chunk) throws ReflectiveOperationException`
  > Every patch of the biomes on the chunk's surface, once, in 1.21.5's order (see the class comment).
- **L263-L263** [Javadoc] → `private String modernName(World world, @Nullable net.minecraft.world.biome.Biome biome) throws ReflectiveOperationException`
  > Tricky Trials' 1.21.5 name for a biome of the world.

### `ModernGenerator`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernGenerator.java`

- **L52-L52** [Javadoc] → `static final int PREFETCH`
  > How far around each asked-for chunk the workers fill ahead, in chunks.
- **L64-L64** [Javadoc] → `private final ModernStructures.Village village`
  > 1.12's villages where 1.18 starts villages, or null where a backport builds them instead ({@link #villages}).
- **L67-L70** [Javadoc] → `private final MapGenStructure villages`
  > The village generator in use: {@link #village}, or the one a backport put in its place through Backport Core's
  > {@code StructureGenerators} (Village &amp; Pillage's 1.14 villages, which ask {@link #startRule} where they start).
- **L77-L77** [Javadoc] → `private final ChunkFiller heights`
  > Heights before any chunk exists (structures, villages, the spawn), on the server thread.
- **L80-L80** [Javadoc] → `private final Map<Long, long[]> water`
  > Waterlogged positions of generated chunks, placed once the chunk is in the world ({@link #placeWater}).
- **L82-L82** [Javadoc] → `public com.canoestudio.retrofuturelushcave.terrain.core.FluidMarks fluidMarks()`
  > The aquifer's fluid-update flag, for the openings 1.12's population makes ({@link FluidUpdates}).
- **L87-L87** [Javadoc] → `private final StructureBeards beards`
  > The structure pieces' terrain adaptation for the fills (null without structures).
- **L89-L89** [Javadoc] → `private final HeldStore store`
  > Held chunks across restarts (null for a world without a save directory).
- **L91-L91** [Javadoc] → `private final UpgradeTerrain upgrade`
  > An upgraded world's old chunks ({@code upgrade.WorldUpgrade}), or null.
- **L94-L94** [Javadoc] → `final ChunkBiomes biomes3d`
  > 1.18's biomes in three dimensions for loaded chunks: mob spawning, the axolotls' lush caves.
- **L96-L96** [Javadoc] → `private final ModernFeatures modern`
  > Other backports' newer placed features (Tricky Trials' spring plants), or null for none.
- **L99-L102** [Javadoc] → `private final com.canoestudio.retrofuturelushcave.ores.OreVeins oreVeins`
  > Other mods' metals' large ore veins ({@code height.moddedOreVeins}), placed over each finished chunk's plain
  > stone and deepslate, or null for none.
- **L105-L105** [Javadoc] → `private final DappledForest dappled`
  > Game Drops' dappled forest's vegetation, in a world with its edition (else null).
- **L109-L109** [Javadoc] → `public long writeNanos`
  > Time spent writing finished chunks into 1.12 chunks, for the benchmark.
- **L112-L112** [Javadoc] → `private final int rules`
  > Whose code 1.18.2's own features run (terrain.core.Rules).
- **L114-L118** [Javadoc] → `final boolean hybrid`
  > Not the world's chunk generator: another mod's (RTG, OTG) makes the chunks from y 0 up, and this one gives each
  > its part below y 0 as it is made or first loads ({@link #hybridChunkMade}, {@link #upgradeChunk}). It touches
  > none of the world's structure generators.
- **L121-L121** [Javadoc] → `ModernTerrain terrain()`
  > The terrain this generator makes ({@link ModernLocate}).
- **L227-L227** [Javadoc] → `public com.canoestudio.retrofuturelushcave.ores.OreVeins oreVeins()`
  > Other mods' metals' ore veins in this world, or null for none.
- **L233-L233** [Javadoc] → `ModernFeatures modern()`
  > Other backports' newer placed features, or null for none.
- **L239-L239** [Javadoc] → `public boolean hasModernFeatures()`
  > Whether other backports' newer placed features (Tricky Trials' spring plants) grow in this world.
- **L244-L247** [Javadoc] → `public void sameDecoration(Pipeline other)`
  > Gives a second pipeline (the self-test's) this world's decoration in the core: the feature rules, and with other
  > backports' newer features the newer tree selectors and the cactus patches left to the backport.
- **L256-L256** [Javadoc] → `public int rules()`
  > Whose code 1.18.2's features run ({@code terrain.core.Rules}): the newest installed backport's.
- **L261-L261** [Javadoc] → `public int editions()`
  > The newer versions' biomes this world has ({@code terrain.core.Editions} flags).
- **L266-L266** [Javadoc] → `public int preset()`
  > The world's vanilla preset ({@code terrain.core.Presets}), from its generator options.
- **L271-L271** [Javadoc] → `public Pipeline.BeardSource beards()`
  > The structure pieces' terrain adaptation, for the self-test's second pipeline (null without structures).
- **L276-L276** [Javadoc] → `public void tick()`
  > Once per world tick, on the server thread: packs the held chunks once generation goes quiet.
- **L281-L281** [Javadoc] → `public void saveHeld()`
  > Saves the held chunks decoration wrote into and the decoration state, for a restart (when the world saves).
- **L294-L294** [Javadoc] → `void beforeChunkSave()`
  > The game is about to write a chunk of this world (ChunkDataEvent.Save): the decoration journal goes first.
- **L301-L301** [Javadoc] → `public void flushHeld()`
  > Waits for every held chunk handed to the store to be written (the self-test).
- **L319-L319** [Javadoc] → `private DynamicTreesGate dynamicTrees`
  > Dynamic Trees' gate, which grows the add-on's trees the 1.18 terrain hands it ({@link DynamicTreesGate#growHanded}).
- **L366-L369** [Javadoc] → `public interface Specials`
  > Where a finished chunk's blocks that need more than their state go: a tile entity (a chest's loot, a spawner's
  > mob, a nest's bees) and water kept in a block. A Cubic Chunks world hands them to the cube that holds them.
- **L376-L380** [Javadoc] → `public Pipeline.Proto generateColumn(Chunk column, Specials specials)`
  > A column of a Cubic Chunks world ({@code cubic.CubicGenerator}): everything {@link #generateChunk} does but
  > writing the blocks, which the cubes take from the returned chunk's codes ({@link Pipeline.Proto#blocks}, final
  > once finished).
- **L393-L393** [Javadoc] → `public net.minecraft.block.state.IBlockState[] states()`
  > The 1.12 state of every block code ({@link StateMap}), for the cubes.
- **L402-L402** [Javadoc] → `private void column(Chunk chunk, Pipeline.Proto p, Specials specials)`
  > The steps of a finished chunk after its blocks: the 3D biomes, its specials, updates, column biomes, starts.
- **L433-L439** [Javadoc] → `private void moddedSurface(Chunk chunk, Pipeline.Proto p)`
  > Other mods' biomes ({@link ModdedBiomes}): in a column whose 1.18 biome a modded one replaces, the soil the 1.18
  > surface rule laid (grass, dirt, sand, snow and what lies under them, down to the stone) becomes the modded
  > biome's top and filler blocks, as its 1.12 surface would be; under water only a sea floor the biome names
  > (Biomes O' Plenty's) replaces it. Rock, ice and terracotta stay 1.18's. Not in a Cubic Chunks world (its cubes
  > take the block codes).
- **L541-L541** [Javadoc] → `private void writeSections(Chunk chunk, Pipeline.Proto p)`
  > The finished blocks into the chunk's sections.
- **L557-L557** [Javadoc] → `private static final String BIOMES_3D`
  > The 3D biomes of an upgraded world's chunk that are not the noise's, in its save.
- **L560-L560** [Javadoc] → `public boolean isHybrid()`
  > Whether this pipeline gives another mod's chunks (RTG, OTG) their part below y 0 ({@link #hybrid}).
- **L565-L565** [Javadoc] → `public boolean upgraded()`
  > Whether this world is an old one upgraded to y -64..319.
- **L570-L573** [Javadoc] → `void chunkLoaded(Chunk chunk, net.minecraft.nbt.NBTTagCompound nbt)`
  > ChunkDataEvent.Load in an upgraded world: a chunk the 0-255 world saved (no section list of the extended world
  > in its save) gets its part below y 0 now, before it joins the world; a chunk saved since gets its 3D biomes back.
- **L595-L595** [Javadoc] → `void chunkSaving(Chunk chunk, net.minecraft.nbt.NBTTagCompound nbt)`
  > ChunkDataEvent.Save in an upgraded world: the 3D biomes of a chunk near old ones (blended or retrogen).
- **L607-L611** [Javadoc] → `void hybridChunkMade(Chunk chunk)`
  > ChunkEvent.Load in a hybrid world (another mod's generator, {@link #hybrid}): a chunk that generator just made,
  > before it populates, gets its part below y 0 as an old chunk would. A chunk from disk had its turn at
  > ChunkDataEvent.Load. Server thread.
- **L619-L619** [Javadoc] → `public volatile int upgradedChunks`
  > Old chunks upgraded below y 0 this session (for the self-test).
- **L622-L627** [Javadoc] → `public boolean upgradeChunk(final Chunk chunk)`
  > 1.18's below-zero retrogen of an old chunk, as it loads: the 1.18 pipeline makes the chunk with its blocks from
  > y 0 up as they are (BelowZeroRetrogen: noise, surface, carvers and features below 0 only), and its four sections
  > below 0 go in; its bedrock at y 0..4 becomes deepslate. A chunk 1.12 never populated also gets 1.18's features
  > above 0 (its status was before features). A chunk with no bedrock at y 0 is left as it is. Server thread.
- **L757-L757** [Javadoc] → `private void specials(int cx, int cz, char[] blocks, Specials out)`
  > Blocks that need more than their state: water kept in them, a chest's loot, a spawner's mob, a nest's bees.
- **L811-L811** [Javadoc] → `private net.minecraft.tileentity.TileEntity blockTile(net.minecraft.block.state.IBlockState state)`
  > The tile entity the block itself makes for this state (another mod's class when it replaced vanilla's), or null.
- **L821-L824** [Javadoc] → `private net.minecraft.tileentity.TileEntity suspicious(net.minecraft.block.state.IBlockState state, BlockPos pos)`
  > 1.20.1's DesertWellFeature.placeSusSand: the tile of Trails &amp; Tales' suspicious sand (by name) with the desert
  > well table, and the position's 1.20 BlockPos.asLong as its seed.
- **L839-L842** [Javadoc] → `private net.minecraft.tileentity.TileEntity naturalHeart(net.minecraft.block.state.IBlockState state)`
  > A creaking heart a pale oak grew: its tile (Tricky Trials Backport's TileCreakingHeart, by name) marked
  > natural, as 1.21.4's CreakingHeartDecorator places it, so breaking it gives experience.
- **L857-L860** [Javadoc] → `void placeWater(Chunk chunk)`
  > Gives the waterlogged blocks of a chunk just generated their water (Backport Core's waterlogging; without
  > Fluidlogged API, nothing). Called when the chunk is loaded into the world, right after {@link #generateChunk}.
- **L942-L945** [Javadoc] → `public List<Biome.SpawnListEntry> getPossibleCreatures(EnumCreatureType creatureType, BlockPos pos)`
  > The spawn list at a position: 1.18's biome there in three dimensions ({@link ChunkBiomes}), so lush caves and
  > dripstone caves under other biomes spawn what 1.18's do; swamp huts and monuments as 1.12's.
- **L959-L959** [Javadoc] → `byte[] quarts(int cx, int cz)`
  > A loaded chunk's stored 1.18 biomes (4 x 4 quart columns of 96, not to be written), or null. Server thread.
- **L964-L964** [Javadoc] → `long zoomSeed()`
  > The world's zoom seed: the seed's SHA-256, which a client may know (never the seed).
- **L969-L969** [Javadoc] → `public int biome3d(int x, int y, int z)`
  > 1.18's biome id at a block (three dimensions: the cave biomes under the surface ones). Server thread.
- **L974-L977** [Javadoc] → `public boolean coldEnoughToSnow(World world, BlockPos pos)`
  > Backport Core's {@link FreezeTopLayer.Climate}: snow over the family's structures, built after the pipeline's
  > freeze_top_layer, by 1.18's temperatures (Biome.coldEnoughToSnow at the zoomed 3D biome), as that feature.
- **L1003-L1007** [Javadoc] → `public StartRule startRule(World world, String kind)`
  > 1.18.2's structure sets for the structures other backports build (Update Aquatic's shipwrecks, ocean ruins and
  > buried treasure, the Nether backport's ruined portals, Village &amp; Pillage's outposts): the terrain core's
  > placement, biome checks at the start's height and weighted choice, as for this generator's own structures.
- **L1055-L1058** [Javadoc] → `public String featureVersion(World world)`
  > Every 1.18.2 placed feature is the terrain core's ({@code Decorator}), with the family's blocks where their
  > backports are installed ({@link StateMap}): a backport's own generators for features 1.18 has step aside.
- **L1127-L1130** [Javadoc] → `public int surface(int x, int z)`
  > 1.18's WORLD_SURFACE_WG of the bare noise terrain at block x, z (one above the top block, water included), as
  > 1.18's structures read it. Server thread.
- **L1137-L1137** [Javadoc] → `public int floor(int x, int z)`
  > OCEAN_FLOOR_WG: one above the top block that is not water or air.
- **L1144-L1144** [Javadoc] → `public boolean wet(int x, int z)`
  > Whether the top of the bare terrain at x, z is water.
- **L1161-L1165** [Javadoc] → `public boolean placesFeature(World world, String feature)`
  > Every placed feature the world's biomes list (1.18.2's, and the newer ones it has), and every block the core's
  > features put down: 1.12 hooks the
  > family's backports use to add them (bee nests on trees, say) step aside in these worlds.
- **L1203-L1208** [Javadoc] → `BlockPos findSpawn()`
  > 1.18.2's world spawn ({@code MinecraftServer.setInitialSpawn}): the chunk holding the climate's spawn position
  > ({@link SpawnSearch}), at y 64 in its middle, then the first spawnable block of that chunk or of the chunks
  > spiralling out from it, 11 by 11 ({@code PlayerRespawnLogic.getSpawnPosInChunk}). Generates the chunks it
  > looks at, as vanilla does.
- **L1236-L1236** [Javadoc] → `public int[] climateSpawn()`
  > The climate's spawn position, {x, z} ({@link SpawnSearch}); the self-test checks the spawn against it.
- **L1241-L1241** [Javadoc] → `private BlockPos spawnInChunk(int cx, int cz)`
  > getSpawnPosInChunk: the first column, x outer and z inner, with a spawnable block.
- **L1256-L1259** [Javadoc] → `private BlockPos spawnInColumn(Chunk chunk, int x, int z)`
  > getOverworldRespawnPos: none where the top block is a fluid; else the block above the highest one with a full
  > top face, searching down from two above the MOTION_BLOCKING height and stopping at a fluid.
- **L1308-L1308** [Javadoc] → `public String stats()`
  > Counters for the benchmark: where the server thread's time per chunk went.
- **L1322-L1322** [Javadoc] → `public boolean ownVillages()`
  > For the self-test: whether the villages are 1.12's (false: a backport builds them in their place).
- **L1327-L1327** [Javadoc] → `public MapGenStructure villageGenerator()`
  > For the self-test: the village generator in use (1.12's, or a backport's in its place).
- **L1332-L1335** [Javadoc] → `public List<net.minecraft.world.gen.structure.StructureStart> adaptingStartsNear(int cx, int cz, boolean strongholds)`
  > For the self-test: the laid-out villages (or strongholds) whose 1.18 adapt_noise box reaches the chunk; no
  > villages where a backport builds them.
- **L1346-L1346** [Javadoc] → `public static volatile java.util.function.BiConsumer<Long, char[]> onFinished`
  > For the restart self-test: told each chunk's finished 1.18 blocks as the generator makes it.
- **L1349-L1349** [Javadoc] → `public int biomeChunks()`
  > For the self-test: how many chunks' 3D biomes are kept.
- **L1354-L1354** [Javadoc] → `public int held()`
  > For the self-test: the pipeline's held chunk count.

### `ModernLocate`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernLocate.java`

- **L34-L34** [Javadoc] → `public static Set<String> ids()`
  > @return the id of every overworld biome the 1.18 terrain can make, with any edition, from {@link Biomes}
- **L45-L45** [Javadoc] → `public static String id(int b)`
  > @return {@code /locate biome}'s id of 1.18 biome {@code b}
- **L50-L50** [Javadoc] → `public static BiomeLocate.Sampler sampler(WorldServer world)`
  > @return the sampler of a world with 1.18 terrain, or null for another world
- **L85-L85** [Javadoc] → `public static boolean cave(int biome)`
  > @return whether 1.18's noise biome is one under the ground, which the surface map never shows

### `ModernStructures`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernStructures.java`

- **L45-L45** [Javadoc] → `int startAt(int set, int cx, int cz)`
  > The structure of set starting at the chunk (its index in Structures.STRUCTURE_NAMES[set]), or -1.
- **L66-L66** [Javadoc] → `private final Map<Long, Integer>[] chosen`
  > Per set, candidates' start checks, the most recently used 1024 kept (a pure function of seed and chunk).
- **L81-L84** [Javadoc] → `BlockPos nearest(World world, BlockPos from, boolean unexplored, int maxRadius, int... sets)`
  > The block position of the nearest start of any of the sets, searched in growing squares up to maxRadius
  > chunks; skips chunks already generated when unexplored is set (explorer maps).
- **L119-L122** [Javadoc] → `static StructureStart laidOut(MapGenStructure generator, Map<Long, StructureStart> map, World world, int x, int z)`
  > The laid-out start of a 1.12 generator at chunk x, z, laying it out first if the generator has not (as its
  > {@code generate} would), or null if none starts there. Server thread.
- **L134-L134** [Javadoc] → `static boolean reaches(StructureStart s, int cx, int cz)`
  > Whether a start's box grown by 12 blocks (1.18's adapt_noise box) reaches chunk cx, cz.
- **L144-L151** [Javadoc] → `final class Village extends MapGenVillage`
  > 1.12's villages, where 1.18 starts villages. Each house is set on the ground when the village is laid out
  > rather than when its chunk is populated: 1.12's average ground level over the house's footprint (the first
  > free block, at least the world's average ground level less one, as {@code getAverageGroundLevel}), but read
  > from the terrain's noise before any chunk exists, so the terrain can adapt to the houses (1.18's beardifier)
  > and the heights do not depend on which chunks were generated first. Pieces of other mods keep measuring as
  > they build.
- **L171-L174** [Javadoc] → `void startsNear(World world, int cx, int cz, Consumer<StructureStart> out)`
  > Every laid-out village whose adapt_noise box reaches chunk cx, cz, in the order 1.18 lists a chunk's
  > references ({@link #referenceOrder}). Server thread.
- **L211-L211** [Javadoc] → `final class Temple extends MapGenScatteredFeature`
  > Desert pyramids, jungle temples, swamp huts and igloos, on their four 1.18 grids.
- **L305-L305** [Javadoc] → `void startsNear(World world, int cx, int cz, Consumer<StructureStart> out)`
  > Every laid-out stronghold whose adapt_noise box reaches chunk cx, cz, in 1.18's reference order.
- **L351-L351** [Javadoc] → `final class Mansion extends MapGenStructure`
  > Woodland mansions: 1.12's pieces, on the height of our terrain (1.12's start reads vanilla 1.12's noise).
- **L381-L388** [Javadoc] → `public static final class MonumentStart extends StructureStart`
  > StructureOceanMonument.StartMonument at 1.18.2's corner: OceanMonumentFeature.createTopPiece puts the building's
  > corner 29 blocks west and north of the start chunk's corner, 1.12's 8 blocks further east and south (its
  > population offset). The seed, the facing and the rooms are 1.12's and 1.18's alike. Saved under its own name:
  > 1.12's start lays its rooms out again after every load at its own corner (its building saves no rooms), so a
  > monument saved before this keeps that start and its place. After loading, the rooms are laid out again here
  > from the same seed, as 1.12's and 1.18's starts do (OceanMonumentFeature.regeneratePiecesAfterLoad).
- **L456-L459** [Javadoc] → `public static final class MansionStart extends StructureStart`
  > WoodlandMansion.Start with the corner heights from our terrain. Saved under its own name; its pieces are
  > 1.12's ({@code WMP}), and after loading it behaves as 1.12's start (the cobblestone under the floor included).
- **L528-L532** [Javadoc] → `private static final Map<Class<?>, Integer> TOP_ABOVE_GROUND`
  > Per 1.12 village piece class, the K of its {@code boundingBox.offset(0, averageGroundLvl - maxY + K, 0)} in
  > addComponentParts (the box's top above the ground). Roads (Path) follow the ground block by block and are not
  > here; nor are other mods' pieces.
- **L552-L552** [Javadoc] → `public static int groundOf(StructureComponent piece)`
  > A village piece's ground level (averageGroundLvl), or -1 where it is not set yet.
- **L561-L561** [Javadoc] → `public static boolean grounded(StructureComponent piece)`
  > Whether a piece is one {@link #ground} sets on the ground (a 1.12 village house, lamp or well).
- **L566-L566** [Javadoc] → `static void ground(StructureStart start, World world, ModernGenerator generator)`
  > Sets each 1.12 village house of a start on the ground of the terrain's noise, and the start's box around them.
- **L611-L615** [Javadoc] → `public static long[] referenceOrder(long[] keys, int n)`
  > The order 1.18 iterates one structure's references from a chunk: a fastutil LongOpenHashSet (default
  > capacity, 32 slots below 24 entries) filled in createReferences' scan order (x outer, z inner), iterated as
  > its iterator does: the zero key first, then the slots from the top down.
- **L663-L663** [Javadoc] → `public static void register()`
  > Registers the starts this class saves under its own names. Once, in init.

### `ModernTerrain`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/ModernTerrain.java`

- **L39-L39** [Javadoc] → `final int editions`
  > The newer versions' additions this world has ({@link Editions}), decided when it was made.
- **L41-L41** [Javadoc] → `final WorldOptions options`
  > The world's own settings (its generator options: the Customize screen's preset and modded biomes).
- **L53-L57** [Javadoc] → `private static Climate weightedClimate(OverworldNoise noise, int editions)`
  > The climate under Backport Core's biome weights ({@code biomes.weights}) for the biomes the 1.18 terrain places
  > ({@link ClimateWeights}): every installed backport's registered overworld biome by its 1.18 name. All at 1: the
  > plain climate, so the world is exactly as before. Read when the world loads.
- **L76-L79** [Javadoc] → `static WorldOptions options(World world)`
  > A world's own terrain settings: a Caves &amp; Cliffs world's generator options ({@link WorldOptions}); Normal and
  > the config's for any other world (a hybrid world's options are its own generator's).
- **L96-L96** [Javadoc] → `public int preset()`
  > The world's terrain preset ({@link com.canoestudio.retrofuturelushcave.terrain.core.Presets}).
- **L101-L101** [Javadoc] → `public static synchronized ModernTerrain of(World world)`
  > The shared terrain objects of a server world that gets 1.18 terrain, or null.
- **L122-L126** [Javadoc] → `public static synchronized ModernGenerator generator(World world)`
  > The 1.18 chunk generator for a world type's getChunkGenerator, or null for 1.12's. One per world: a Cubic Chunks
  > world asks for it twice (its cube generator, and the chunk provider it puts in place of the world's), and both
  > must be the same pipeline.
- **L142-L146** [Javadoc] → `public static ModernGenerator host(World world)`
  > The 1.18 pipeline of a server world: its chunk generator in a Caves &amp; Cliffs world, or in a hybrid world (another
  > mod's generator from y 0 up, {@code upgrade.WorldUpgrade#hybrid}) the one that gives each chunk its part below
  > y 0, made on first use; null for any other world.
- **L176-L176** [Javadoc] → `public static net.minecraft.world.biome.BiomeProvider biomeProvider(World world)`
  > The 1.18 biome provider for a world type's getBiomeProvider, or null for 1.12's.
- **L183-L183** [Javadoc] → `public static boolean owns(World world)`
  > True when this world's chunks come from the 1.18 generator: this mod's 1.17 world generators step aside there.
- **L193-L193** [Javadoc] → `static int threads()`
  > Worker threads: the config, or cores less two (one for the server thread, one for the rest), 1 to 6.
- **L202-L202** [Javadoc] → `static int cap()`
  > Chunks held ahead at most: about 200 KB each, a sixteenth of the heap, 256 to 2048.
- **L213-L216** [Javadoc] → `public static void chooseModern(File dir)`
  > An old world upgraded to y -64..319 (upgrade.WorldUpgrade): its new chunks get the 1.18 terrain, with the newer
  > biomes the installed backports have blocks for, as a new world would. Written before the world's generator exists.
- **L230-L237** [Javadoc] → `static int installedEditions()`
  > The newer versions' additions the installed backports have the blocks for: 1.19's mangrove swamp and deep dark
  > with a mod registering mud and the mangrove wood (Wild Update Backport), 1.20's cherry grove with one registering
  > the cherry wood and pink petals (Trails &amp; Tales Backport), 1.21.4's pale garden with Tricky Trials Backport
  > and its pale garden biome registered (its paleGarden.generateBiome), 26.2's sulfur caves and 26.3's dappled
  > forest with Game Drops Backport and both its biomes registered, 26.4's ice caves with those and its ice caves
  > registered (Game Drops 1.1.0). Read when a world is made.
- **L266-L271** [Javadoc] → `static int installedRules()`
  > Whose code 1.18.2's own features run (terrain.core.Rules): the newest installed family backport's version, as
  > the family's rule has it (Tricky Trials 1.21.11, Trails &amp; Tales 1.20.1, Wild Update 1.19.2), else 1.18.2's.
  > Read when the generator is made, not saved: the features and their order stay the world's biomes', and a
  > change between two runs moves no terrain.
- **L298-L303** [Javadoc] → `private static int decide(World world)`
  > Reads the world's saved choice, or makes it (1.18 for a world with no chunks yet, with the newer biomes the
  > installed backports have blocks for) and saves it: the editions (1.18 terrain), or -1 for 1.12's. Runs in the
  > world's constructor, before its per-world storage can save, so the file is read and written directly. A world
  > keeps its biomes when a backport is added or removed later, so no seam runs through it.
- **L362-L365** [Javadoc] → `public static int biomeAt(World world, int x, int y, int z)`
  > 1.18's biome id at a block of a world with 1.18 terrain (three dimensions), or -1 for any other world. In a hybrid
  > world only below y 0: from y 0 up its own generator's biomes stand, and this mod's 1.17 cave regions with them.
- **L377-L377** [Javadoc] → `public static void onWorldTick(net.minecraftforge.fml.common.gameevent.TickEvent.WorldTickEvent event)`
  > Packs the held chunks once a Caves &amp; Cliffs world stops generating (Pipeline.tick).
- **L388-L388** [Javadoc] → `public static void onWorldSave(WorldEvent.Save event)`
  > The held chunks go to disk with the world, so a restart decorates the chunks beyond the explored area alike.
- **L403-L406** [Javadoc] → `public static void onChunkDataLoad(ChunkDataEvent.Load event)`
  > An upgraded world's chunk as it loads from disk, before it joins the world: an old one gets its part below
  > y 0 (ModernGenerator.chunkLoaded). Forge posts this on the server thread.
- **L416-L419** [Javadoc] → `public static void onChunkSave(ChunkDataEvent.Save event)`
  > The game writes a chunk only after the decoration journal has every record so far: a crash never leaves a chunk
  > on disk whose neighbors' share of its features exists only in memory.
- **L439-L442** [Javadoc] → `public static void onChunkLoad(ChunkEvent.Load event)`
  > A chunk the generator just made is now in the world: its waterlogged blocks get their water. In a hybrid world a
  > chunk its own generator just made gets its part below y 0 first, before it populates.
- **L453-L453** [Javadoc] → `public static void onCreateSpawn(WorldEvent.CreateSpawnPosition event)`
  > The spawn point: 1.18.2's for the seed (ModernGenerator.findSpawn).

### `Nests`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/Nests.java`

- **L18-L18** [Javadoc] → `static TileEntity create(World world, BlockPos pos, IBlockState state)`
  > The nest's tile entity with its bees, or null when the block has none.

### `PacketChunkBiomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/PacketChunkBiomes.java`

- **L94-L94** [Javadoc] → `public static void onWatch(ChunkWatchEvent.Watch event)`
  > Fired just after the chunk packet went to the player (PlayerChunkMapEntry).

### `SectionWriter`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/SectionWriter.java`

- **L34-L34** [Javadoc] → `private int[] seen`
  > Per code: the stamp of the section it was last seen in, and its palette index there.
- **L39-L39** [Javadoc] → `private final int[] first`
  > Where each distinct code first appears (palette resizes keep only the states some cell holds).
- **L47-L50** [Javadoc] → `ExtendedBlockStorage write(char[] blocks, int base, boolean sky)`
  > Section base y (a multiple of 16, -64..304) of a finished chunk into a new section, or null if it holds only
  > air.

### `StateMap`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/StateMap.java`

- **L22-L22** [Javadoc] → `public static final int WATER`
  > Flag: the block holds a water source (1.18's waterlogged=true, or a water plant).
- **L24-L24** [Javadoc] → `public static final int CHEST`
  > Flag: a chest (the monster room's), which gets the simple dungeon loot table.
- **L26-L26** [Javadoc] → `public static final int SPAWNER`
  > Flag: a mob spawner (the monster room's), which gets a dungeon mob.
- **L28-L28** [Javadoc] → `public static final int TILE`
  > Flag: the 1.12 block has a tile entity other than the above; the chunk makes it when first asked.
- **L30-L30** [Javadoc] → `public static final int NEST`
  > Flag: a bee nest (1.18's beehive decorator), which gets its bees ({@link Nests}).
- **L32-L32** [Javadoc] → `public static final int HEART`
  > Flag: a creaking heart a pale oak grew (1.21.4), whose tile is marked natural (Tricky Trials Backport's).
- **L34-L34** [Javadoc] → `public static final int SUSPICIOUS`
  > Trails &amp; Tales' suspicious sand: its tile gets the desert well table (the only feature that places it).
- **L38-L38** [Javadoc] → `public final List<String> unresolved`
  > The states that resolved to nothing (air or water instead), for the self-test.
- **L43-L43** [Javadoc] → `private static final Map<String, String> FALLBACK`
  > Used only when no installed mod has the 1.18 block: the nearest 1.12 one.
- **L45-L45** [Javadoc] → `private static final Map<String, String[]> SLABS`
  > 1.18 slabs: the 1.12 single slab and double slab, with the variant.
- **L239-L239** [Javadoc] → `private static volatile java.util.Set<Block> testHidden`
  > Blocks treated as not registered: a content group turned off, simulated by the self-tests. Empty in play.
- **L242-L242** [Javadoc] → `public static void hideForTest(java.util.Set<Block> blocks)`
  > Self-tests: resolve as if these blocks were not registered (a content group off); an empty set undoes it.
- **L247-L247** [Javadoc] → `public IBlockState state(int code)`
  > The 1.12 state of a code.
- **L255-L255** [Javadoc] → `public int flags(int code)`
  > The code's flags ({@link #WATER}, {@link #CHEST}, ...).
- **L263-L263** [Javadoc] → `public void resolveAll()`
  > Resolves every code the core has registered so far (the generator does this once, up front).
- **L330-L333** [Javadoc] → `private static IBlockState byName(String name, Map<String, String> props)`
  > A 1.18 name as a 1.12 state: the table of vanilla blocks whose 1.12 name differs, else a block registered under
  > the 1.18 name ({@link #byModernName}), else the nearest 1.12 block ({@code FALLBACK}); null for none.
- **L354-L366** [Javadoc] → `private IBlockState deepFamily(String name, Map<String, String> props)`
  > Deepslate's ores, infested deepslate and the veins' raw ore blocks, which follow the deepslate the chunk has.
  > With deepslate.enabled or deepslate.ores off (another mod's deepslate, Deeper Depths', or stone below y 0) they
  > once found no block and generated as air: empty ore-shaped pockets in the rock.
  > <ul>
  > <li>A deepslate ore is a block of its 1.18 name (this mod's, deepslate.ores) only where the deepslate is a real
  > deepslate; else its stone ore's deepslate form (moddedOres), or the stone ore, as Deeper Depths leaves ores in its
  > deepslate; else stone.</li>
  > <li>Infested deepslate without a block of its name: the deepslate, infested where it can be (Deeper Depths' has
  > an infested property), else infested stone.</li>
  > <li>A raw ore block without a block of its name: the vein's ore (deepslate iron ore, copper ore).</li>
  > </ul>
- **L406-L406** [Javadoc] → `private boolean deepslateIsRock()`
  > Whether the chunk's deepslate (code {@link BlockCodes#DEEPSLATE}) is a deepslate block, not stone instead.
- **L412-L412** [Javadoc] → `public static Block modernBlock(String name)`
  > The block registered under a 1.18 name, by {@link #byModernName}'s rules; null for none.
- **L417-L417** [Javadoc] → `private static IBlockState special(String name, Map<String, String> props)`
  > Blocks whose 1.18 properties do not carry over by name.
- **L527-L532** [Javadoc] → `private static String mushroomVariant(boolean stem, Map<String, String> props)`
  > 1.12's huge mushroom variant for 1.18's face mask (a face is true where it shows the cap, or the stem's bark).
  > 1.12 names a cap block by the compass corner or edge it sits on (the top shows cap on each); a mask 1.12 has no
  > name for (both of two opposite sides, three sides) is all_outside, and red's side blocks without a top (up=false)
  > take their compass variant.
- **L555-L555** [Javadoc] → `private static IBlockState parse(String legacy)`
  > A 1.12 state written as "namespace:block[prop=value,...]", or null if the block is not there.
- **L572-L577** [Javadoc] → `private static Block byModernName(String name)`
  > A block registered under this 1.18 name: this mod's, then vanilla's, then any other mod's (Village &amp; Pillage's
  > bamboo, sweet berry bush, cornflower and lily of the valley; Buzzy Bees' bee nest; Update Aquatic's kelp and
  > coral). Of two mods' copies, the one Backport Core's duplicate hiding keeps (Village &amp; Pillage's or Future
  > MC's sweet berry bush, as its settings say), else the first by id.

### `StructureBeards`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/StructureBeards.java`

- **L20-L20** [Javadoc] → `private final ModernStructures.Village village`
  > Null where a backport builds the villages in place of 1.12's.
- **L61-L61** [Javadoc] → `private void plan(TerrainAdaptation.Entry e, int cx, int cz, List<Beardifier.Piece> pieces)`
  > A registered kind's starts near the chunk, their pieces with its noise effect.
- **L75-L75** [Javadoc] → `private static void add(StructureStart start, int effect, List<Beardifier.Piece> pieces)`
  > A start's pieces with one noise effect; jigsaw pieces by their projection, ground and junctions.
- **L90-L91** [Javadoc] → `private int effect(TerrainAdaptation.Entry e)`
  > 1.18.2's noise effects: beard_thin is its BEARD, bury its BURY; 1.19's beard_box (ancient cities) is added; 1.21's
  > encapsulate it has not.

### `UpgradeTerrain`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/UpgradeTerrain.java`

- **L25-L25** [Javadoc] → `private final LinkedHashMap<Long, Blending.Data> data`
  > BlendingData per old chunk, calculated once (its sides never change: which chunks are old is fixed).
- **L32-L32** [Javadoc] → `private static final Blending.Data NONE`
  > Old chunks with no data (not on disk): kept apart so they are not read again.
- **L34-L34** [Javadoc] → `private final char[] codes`
  > Block code per state id (OldChunks.stateId), 0xFFFF until asked.
- **L50-L53** [Javadoc] → `boolean upgrades(int cx, int cz)`
  > Whether the pipeline must fill and decorate the chunk although the world holds it: an old chunk that is still
  > to get its part below y 0 and gets one (it has bedrock at y 0). An old chunk that never will is marked done.
- **L108-L113** [Javadoc] → `private Upgrade hybrid(int cx, int cz, boolean blocks)`
  > A hybrid world's chunk ({@link WorldUpgrade#hybrid}): every chunk is old, so nothing blends (1.18's Blender
  > inside old land changes nothing but the biomes), and 1.12's population, not 1.18's features, decorates from y 0
  > up. A chunk not made yet upgrades once it is; until then its blocks from y 0 up are unknown (the features read
  > the noise's there, and write only below 0).
- **L124-L124** [Javadoc] → `private int oldSides(int cx, int cz)`
  > The Direction8 bits around cx, cz whose chunk is old.
- **L151-L151** [Javadoc] → `private static byte[] biomes(OldChunks.OldChunk c)`
  > The old chunk's biomes per column (x * 16 + z), 1.18 ids.
- **L162-L165** [Javadoc] → `byte[] biomesOf(OldChunks.OldChunk c)`
  > {@link #biomes}, but in a hybrid world a biome 1.18 has no counterpart of (OTG's own, another mod's) is plains
  > rather than the noise's: the noise there belongs to 1.18's terrain, not this generator's.
- **L178-L178** [Javadoc] → `char[] codes(OldChunks.OldChunk c)`
  > The old chunk's blocks as block codes, (x * 16 + z) * 256 + y.
- **L195-L195** [Javadoc] → `char code(int id)`
  > The block code of a 1.12 state: its own where the 1.18 terrain has it, else air, water, lava or stone.

### `WorldOptions`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/WorldOptions.java`

- **L18-L18** [Javadoc] → `public final int preset`
  > {@link Presets}.
- **L20-L20** [Javadoc] → `public final int moddedShare`
  > Percent of the world in modded regions, or -1 for the config's weights.
- **L22-L22** [Javadoc] → `public final int regionSize`
  > TerraBlender's region size, or -1 for the config's.
- **L24-L24** [Javadoc] → `public final Set<String> excludedMods`
  > Mod ids whose biomes stay out of this world (lowercase).
- **L34-L37** [Javadoc] → `public static WorldOptions parse(@Nullable String options, @Nullable StringBuilder problem)`
  > The options in a generator options string. Never null: a string this version cannot read is reported in
  > problem (when given) and means Normal.
- **L90-L90** [Javadoc] → `public String write()`
  > The generator options string: a bare preset name when nothing else is set, "" for all defaults.

### `Beardifier`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Beardifier.java`

- **L10-L10** [Javadoc] → `public static final int BEARD_BOX`
  > 1.19's beard_box.
- **L14-L14** [Javadoc] → `private static final float[] KERNEL_119`
  > 1.19.2's BEARD_KERNEL: exp(-lengthSquared(x, y + 0.5, z) / 16).
- **L31-L31** [Javadoc] → `public static final class Piece`
  > A structure piece: its bounding box (inclusive), noise effect and, for a jigsaw piece, its projection.
- **L39-L39** [Javadoc] → `public final int effect`
  > StructurePiece.getNoiseEffect: BEARD for every piece but strongholds' (BURY).
- **L41-L41** [Javadoc] → `public final boolean jigsaw`
  > PoolElementStructurePiece (jigsaw), with its ground level delta, projection and junctions.
- **L45-L45** [Javadoc] → `public final int[] junctions`
  > Junctions: source x, source ground y, source z, three ints each.
- **L67-L67** [Javadoc] → `boolean isCloseToChunk(int cx, int cz, int distance)`
  > StructurePiece.isCloseToChunk.
- **L83-L83** [Javadoc] → `private int[] reach`
  > Per rigid piece and junction: lo x, lo y, lo z, hi x, hi y, hi z (inclusive) outside which it adds 0.0.
- **L90-L90** [Javadoc] → `public static Beardifier forChunk(int cx, int cz, List<Piece> pieces)`
  > The Beardifier vanilla builds for chunk cx, cz from these pieces (Beardifier's constructor), or null if none apply.
- **L177-L177** [Javadoc] → `public boolean touches(int x0, int y0, int z0, int x1, int y1, int z1)`
  > Whether any contribution can be other than 0.0 in the box x0..x1, y0..y1, z0..z1 (inclusive).
- **L188-L188** [Javadoc] → `public double compute(int i, int j, int k)`
  > Beardifier.compute at a block.
- **L231-L231** [Javadoc] → `private static double getBeardContribution119(int x, int y, int z, int yToGround)`
  > 1.19.2's getBeardContribution: the kernel at (x, y, z), its slope from the height above the ground.
- **L262-L262** [Javadoc] → `public static long kernelHash119()`
  > A hash of 1.19.2's kernel, to compare with its BEARD_KERNEL.
- **L271-L271** [Javadoc] → `public static long kernelHash()`
  > A hash of the kernel, to compare with vanilla's BEARD_KERNEL.

### `BiomeSource`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BiomeSource.java`

- **L17-L17** [Javadoc] → `private final long[] climates`
  > Per column, its five quantized climate values (temperature, humidity, continents, erosion, weirdness).
- **L19-L19** [Javadoc] → `private final byte[] stored`
  > Per column, the biome at each quart y of the world (-16..79), or -1 until asked.
- **L22-L22** [Javadoc] → `private final int[] generations`
  > The column cache's blender generation each slot was computed under (blended offsets differ per chunk).
- **L24-L27** [Javadoc] → `java.util.Map<Long, byte[]> overrides`
  > An upgraded world's biomes that are not the climate's (Pipeline.Upgrades): per chunk, its stored quarts
  > (fillChunk's layout) as blending and the upgrade made them. Null in every other world.
- **L30-L30** [Javadoc] → `private byte[] override(int qx, int qz)`
  > The overriding quarts of the chunk holding quart qx, qz, or null.
- **L77-L80** [Javadoc] → `public void target(int qx, int qy, int qz, long[] out)`
  > The climate target at a quart position (Climate.Sampler.sample: the six quantized values in Mojang's order and
  > offset 0), into out (7 longs): what a TerraBlender region's own parameter list is searched with.
- **L93-L93** [Javadoc] → `public int biome(int qx, int qy, int qz)`
  > The biome id at a quart position (any y: the depth function goes on past the world's height).
- **L106-L108** [Javadoc] → `public int stored(int qx, int qy, int qz)`
  > ChunkAccess.getNoiseBiome: the biome a chunk stores at a quart, quart y clamped to the world's height.
- **L120-L123** [Javadoc] → `public int slotOf(int qx, int qz)`
  > The cache slot holding quart column qx, qz, computing it if needed. It stays valid until a look-up of a
  > column 128 quarts away in x or z (direct-mapped).
- **L128-L128** [Javadoc] → `public int storedInSlot(int slot, int qy)`
  > stored() for a column already in the given slot.
- **L141-L144** [Javadoc] → `public void fillChunk(int cx, int cz, byte[] out)`
  > The chunk's stored biomes, as ChunkAccess.fillBiomesFromNoise writes them: out[(qx * 4 + qz) * 96 + qy + 16]
  > for the chunk's quarts qx, qz in 0..3 and quart y -16..79.

### `BiomeZoom`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BiomeZoom.java`

- **L7-L7** [Javadoc] → `public interface Quarts`
  > Stored biomes by quart: BiomeSource.stored, or a chunk store kept elsewhere (the same numbers).
- **L16-L16** [Javadoc] → `public BiomeZoom(long seed, Quarts biomes)`
  > Over stored biomes kept by the caller, for the world seed.
- **L26-L26** [Javadoc] → `public static BiomeZoom ofZoomSeed(long zoomSeed, Quarts biomes)`
  > Over stored biomes, for a zoom seed ({@link #zoomSeed}) rather than the world seed: a client's.
- **L31-L34** [Javadoc] → `public static long zoomSeed(long seed)`
  > BiomeManager.obfuscateSeed: the seed's SHA-256, what 1.18's server sends its clients for this zoom (in the
  > login and respawn packets) in place of the seed.
- **L39-L39** [Javadoc] → `public int biome(int x, int y, int z)`
  > The biome id at block x, y, z.

### `Biomes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Biomes.java`

- **L68-L68** [Javadoc] → `public static final int MANGROVE_SWAMP`
  > 1.19's (with Wild Update Backport installed, {@link Editions#WILD}).
- **L70-L70** [Javadoc] → `public static final int DEEP_DARK`
  > 1.19's (with Wild Update Backport installed, {@link Editions#WILD}).
- **L72-L72** [Javadoc] → `public static final int CHERRY_GROVE`
  > 1.20's (with Trails &amp; Tales Backport installed, {@link Editions#CHERRY}).
- **L74-L74** [Javadoc] → `public static final int PALE_GARDEN`
  > 1.21.4's (with Tricky Trials Backport's pale garden registered, {@link Editions#PALE}).
- **L76-L76** [Javadoc] → `public static final int SULFUR_CAVES`
  > 26.2's (with Game Drops Backport's sulfur caves registered, {@link Editions#GAME_DROPS}).
- **L78-L78** [Javadoc] → `public static final int DAPPLED_FOREST`
  > 26.3's (with Game Drops Backport's dappled forest registered, {@link Editions#GAME_DROPS}).
- **L80-L80** [Javadoc] → `public static final int ICE_CAVES`
  > 26.4's (with Game Drops Backport's ice caves registered, {@link Editions#DEEP_FREEZE}).
- **L84-L84** [Javadoc] → `public static boolean overworld(int id)`
  > True for the overworld's biomes: 1.18.2's and the newer ones (not the nether's, the end's or the void).
- **L101-L101** [Javadoc] → `public static String name(int id)`
  > The biome's path, as in "minecraft:" + name(id).
- **L121-L127** [Javadoc] → `private static final float[] BASE_TEMPERATURE`
  > Every biome's Biome.ClimateSettings from 1.18.2's registry, by biome id (oracle: VanillaBiomeInfoDump,
  > biome_info.txt, float bits as vanilla stores them): base temperature, FROZEN temperature modifier, downfall,
  > precipitation (0 none, 1 rain, 2 snow). Ids: the_void plains sunflower_plains snowy_plains ice_spikes desert swamp forest flower_forest birch_forest dark_forest old_growth_birch_forest old_growth_pine_taiga old_growth_spruce_taiga taiga snowy_taiga savanna savanna_plateau windswept_hills windswept_gravelly_hills windswept_forest windswept_savanna jungle sparse_jungle bamboo_jungle badlands eroded_badlands wooded_badlands meadow grove snowy_slopes frozen_peaks jagged_peaks stony_peaks river frozen_river beach snowy_beach stony_shore warm_ocean lukewarm_ocean deep_lukewarm_ocean ocean deep_ocean cold_ocean deep_cold_ocean frozen_ocean deep_frozen_ocean mushroom_fields dripstone_caves lush_caves nether_wastes warped_forest crimson_forest soul_sand_valley basalt_deltas the_end end_highlands end_midlands small_end_islands end_barrens.
  > The newer biomes follow in id order (the ice caves last: 26.4's worldgen/biome/ice_caves.json, temperature 0,
  > downfall 0, snow).
- **L148-L148** [Javadoc] → `public static float temperature(int biome, int x, int y, int z)`
  > Biome.getTemperature (getHeightAdjustedTemperature) at a block, for every biome.
- **L172-L172** [Javadoc] → `public static boolean coldEnoughToSnow(int biome, int x, int y, int z)`
  > Biome.coldEnoughToSnow: !warmEnoughToRain, temperature below 0.15.
- **L177-L177** [Javadoc] → `public static boolean shouldMeltFrozenOceanIcebergSlightly(int biome, int x, int y, int z)`
  > Biome.shouldMeltFrozenOceanIcebergSlightly.

### `BlendedNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BlendedNoise.java`

- **L3-L3** [Javadoc] → `public final class BlendedNoise`
  > 1.18's BlendedNoise for the overworld (the "base 3D noise"): xz and y scale 1, factors 80 and 160, cells 4x8x4.

### `Blending`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Blending.java`

- **L6-L6** [Javadoc] → `static final int OLD_MIN_Y`
  > BlendingData.AREA_WITH_OLD_GENERATION: y 0 to 255.
- **L14-L14** [Javadoc] → `public static final int COLUMNS`
  > BlendingData.CELL_COLUMN_COUNT.
- **L16-L16** [Javadoc] → `static final int CELLS`
  > cellCountPerColumn: two cells per section of the old area.
- **L20-L20** [Javadoc] → `static final int HEIGHT_RANGE_CELLS`
  > Blender.HEIGHT_BLENDING_RANGE_CELLS: QuartPos.fromSection(7) - 1.
- **L22-L22** [Javadoc] → `public static final int HEIGHT_RANGE_CHUNKS`
  > Blender.HEIGHT_BLENDING_RANGE_CHUNKS: QuartPos.toSection(HEIGHT_BLENDING_RANGE_CELLS + 3).
- **L24-L24** [Javadoc] → `public static final int DENSITY_RANGE_CHUNKS`
  > Blender.DENSITY_BLENDING_RANGE_CHUNKS: QuartPos.toSection(5).
- **L29-L29** [Javadoc] → `public static final int NORTH`
  > Direction8, in Mojang's order; bit i of a sides mask is direction i.
- **L38-L38** [Javadoc] → `public static final int[][] STEPS`
  > Each direction's chunk step x, z.
- **L41-L41** [Javadoc] → `private static final DoubleNoise SHIFT`
  > Blender's SHIFT_NOISE: the offset noise from XoroshiroRandomSource(42). Read only, so shared.
- **L47-L47** [Javadoc] → `public interface OldBlocks`
  > The blocks of an old chunk, as BlendingData reads them (local x, z; y 0..255).
- **L49-L49** [Javadoc] → `int surfaceHeight(int x, int z)`
  > BlendingData.getHeightAtXZ: the highest of its surface blocks (podzol, gravel, grass, stone, ...), or 0.
- **L52-L52** [Javadoc] → `boolean ground(int x, int y, int z)`
  > BlendingData.isGround: not air, leaves, logs or mushroom blocks, with a collision shape.
- **L55-L55** [Javadoc] → `int biome(int x, int z)`
  > The chunk's biome at block x, z (1.18 id), or -1 for one 1.18 has no counterpart of.
- **L59-L59** [Javadoc] → `public static final class Data`
  > One old chunk's BlendingData: its edge columns facing new chunks, calculated once (calculateData).
- **L65-L67** [Javadoc] → `public Data(OldBlocks blocks, int sides)`
  > @param sides the Direction8 bits whose neighbor is not an old chunk (sideByGenerationAge(..., false))
- **L175-L175** [Javadoc] → `public boolean hasEdges()`
  > Whether any edge column was calculated (an old chunk with only old neighbors has none).
- **L222-L222** [Javadoc] → `private static double length(double a, double b)`
  > Mth.length.
- **L235-L239** [Javadoc] → `public static final class Blender`
  > One chunk's Blender (Blender.of for the chunk being generated): the old chunks' data within
  > {@link #HEIGHT_RANGE_CHUNKS}, the ones within {@link #DENSITY_RANGE_CHUNKS} for the density too.
  > Read only once built, so the fill's worker thread can use it.
- **L253-L253** [Javadoc] → `public Blender(int centerX, int centerZ, Data[] data)`
  > data: the old chunks' data, data[(dx + 7) * 15 + dz + 7] for dx, dz within 7 of the center (null for none).
- **L346-L349** [Javadoc] → `public void blendOffsetAndFactor(int x, int z, double[] out)`
  > Blender.blendOffsetAndFactor at block x, z: out[0] the alpha (1: the new terrain alone), out[1] the offset
  > the splines blend toward.
- **L400-L400** [Javadoc] → `public double blendDensity(int x, int y, int z, double density)`
  > Blender.blendDensity: the density at a noise corner, moved toward the old chunks' right at the border.
- **L447-L447** [Javadoc] → `public int blendBiome(int qx, int qz)`
  > Blender.blendBiome at quart qx, qz: the nearest old biome within half the range, or -1 for none.
- **L479-L479** [Javadoc] → `public boolean hasEdges()`
  > Whether any old chunk in range has edge columns (else blending changes nothing but the old floor).
- **L490-L493** [Javadoc] → `public static final class CarveMask`
  > Blender.addAroundOldChunksCarvingMaskFilter: carvers leave alone what lies within 4 blocks of an old chunk's
  > 0..255 box (the chunk itself when it is old, and its old neighbors), measured from a jittered point.
- **L497-L501** [Javadoc] → `public static CarveMask of(boolean self, int oldSides)`
  > @param self the chunk itself is old (it is being upgraded)
  > @param oldSides the Direction8 bits whose neighbor is old (sideByGenerationAge(..., true))
  > @return the mask, or null when neither applies
- **L523-L523** [Javadoc] → `public boolean masked(int x, int y, int z)`
  > The filter at chunk-local x, z and block y: true leaves the block uncarved.

### `BlockCodes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BlockCodes.java`

- **L66-L66** [Javadoc] → `public static final int FIXED`
  > The fixed codes above; features add theirs with {@link #register} (in class initializers) from here on.
- **L83-L83** [Javadoc] → `private static short[] flags`
  > Per code: the F_* bits (Material properties, fluid, leaves).
- **L85-L85** [Javadoc] → `private static int[] blockOf`
  > Per code: its block's index (states of one block share it).
- **L90-L90** [Javadoc] → `public static final int F_BLOCKS_MOTION`
  > Material.blocksMotion.
- **L92-L92** [Javadoc] → `public static final int F_FLUID`
  > A non-empty fluid state (water, lava, waterlogged, water plants).
- **L94-L94** [Javadoc] → `public static final int F_LEAVES`
  > LeavesBlock.
- **L96-L96** [Javadoc] → `public static final int F_SOLID`
  > Material.isSolid.
- **L98-L98** [Javadoc] → `public static final int F_LIQUID`
  > Material.isLiquid.
- **L100-L100** [Javadoc] → `public static final int F_REPLACEABLE`
  > Material.isReplaceable.
- **L102-L102** [Javadoc] → `public static final int F_WATER`
  > A water fluid state (FluidTags.WATER): water, waterlogged, water plants.
- **L104-L104** [Javadoc] → `public static final int F_SOLID_RENDER`
  > BlockState.isSolidRender: a full cube that occludes (rock-like blocks that are not in NOT_OCCLUDING).
- **L106-L106** [Javadoc] → `public static final int F_STURDY`
  > Every face full (isFaceSturdy, Block.isFaceFull of the collision shape, canSupportCenter): full collision cubes.
- **L108-L108** [Javadoc] → `public static final int F_TOP_FULL`
  > The UP face full though the block is not (azalea: its canopy box reaches the top).
- **L110-L110** [Javadoc] → `public static final int F_BOTTOM_FULL`
  > The DOWN face full though the block is not (carpets, dirt path, farmland, end portal frame).
- **L113-L113** [Javadoc] → `public static final int F_REPLACEABLE_PLANT`
  > Material.REPLACEABLE_PLANT (grass, ferns, dead bush, vines, glow lichen, hanging roots, the tall plants).
- **L115-L118** [Javadoc] → `public static final int F_POST`
  > BlockBehaviour.Properties.hasPostProcess: WorldGenRegion.setBlock marks the position for post-processing
  > (the two small mushrooms and the magma block in 1.18.2's Blocks).
- **L121-L121** [Javadoc] → `public static int count()`
  > How many codes exist so far.
- **L126-L129** [Javadoc] → `public static synchronized int register(String state)`
  > The code of a vanilla state named as state() names it (block path, properties sorted), registering it if new.
  > Call from class initializers only (not thread safe).
- **L188-L188** [Javadoc] → `private static final java.util.Set<String> NOT_OCCLUDING`
  > Solid, motion-blocking blocks that are no full occluding cube.
- **L194-L194** [Javadoc] → `private static final java.util.Set<String> NOT_STURDY`
  > Motion-blocking blocks without a full collision cube.
- **L265-L265** [Javadoc] → `public static int flags(int code)`
  > The code's heightmap flags (F_*).
- **L270-L270** [Javadoc] → `public static String state(int code)`
  > The code's state: block path, then properties sorted by name ("grass_block[snowy=false]").
- **L275-L275** [Javadoc] → `public static int byState(String state)`
  > The code of a state named as state() names it, or -1.
- **L281-L281** [Javadoc] → `public static String name(int code)`
  > The code's block (state() without properties).
- **L288-L288** [Javadoc] → `public static boolean sameBlock(int a, int b)`
  > BlockState.is(other.getBlock()): the same block, any properties.
- **L293-L293** [Javadoc] → `public static boolean sturdy(int code)`
  > isFaceSturdy on every side (the support shape): full collision cubes but leaves, whose support shape is empty.
- **L298-L301** [Javadoc] → `public static boolean sturdyFace(int code, int face)`
  > BlockState.isFaceSturdy(face) / Block.canSupportCenter: the support shape, which is the collision shape except
  > for leaves (empty). {@link #faceFull} is the collision shape's face (vines, glow lichen, snow layers).
- **L306-L309** [Javadoc] → `public static boolean faceFull(int code, int face)`
  > Block.isFaceFull(collision shape, face) / isFaceSturdy(face): face as a Direction ordinal (down, up, north,
  > south, west, east).
- **L331-L331** [Javadoc] → `public static boolean isAir(int code)`
  > Material.isAir.
- **L336-L336** [Javadoc] → `public static boolean blocksMotion(int code)`
  > Material.blocksMotion: what OCEAN_FLOOR_WG and MOTION_BLOCKING count (neither air, fluid nor powder snow).
- **L351-L351** [Javadoc] → `public static final int CAVE_AIR`
  > Registered after the fixed codes (the class initializer above must run first).

### `BopRegionBuilder`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/BopRegionBuilder.java`

- **L5-L5** [Javadoc] → `public static final int MISSING`
  > No biome for a name: {@link Resolver#resolve} answers this, and the slot falls back.
- **L8-L8** [Javadoc] → `public interface Resolver`
  > Resolves a Biomes O' Plenty 1.18 name to a region value (a modded biome), or {@link #MISSING}.
- **L10-L13** [Javadoc] → `int resolve(String name, int home)`
  > @param name  the 1.18 name, without namespace
  > @param home  the 1.18 biome the slot falls back to in the end without it (where a stand-in should fit)
- **L27-L27** [Javadoc] → `public static void build(Resolver resolver, boolean rare, RegionTree.Builder out)`
  > Adds a region's leaves to out.
- **L157-L160** [Javadoc] → `private int or(String a, String b, int fallback, int home)`
  > The first of the names there is, else the fallback (BiomeUtil.biomeOrFallback); home is the 1.18 biome the
  > chain ends at, which a stand-in for a missing name should fit.
- **L173-L173** [Javadoc] → `private int or(String a, int vanilla)`
  > A chain ending at a 1.18 biome, its own home.
- **L376-L376** [Javadoc] → `private int rareOr(int i, int j, P w, int common)`
  > The rare region's pick in place of a middle pick: its rare table, else that middle pick.
- **L385-L385** [Javadoc] → `private int coldWet(int middle, int j)`
  > The cold wet slot (temperature 0, highest erosion): the middle biome, or in the rare region muskeg first.
- **L470-L470** [Javadoc] → `private int steep(int i, int j, int fallback, int home)`
  > pickPeakBiomeBOP's and pickSlopeBiomeBOP's shared part.

### `Carvers`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Carvers.java`

- **L12-L12** [Javadoc] → `private static final int LOWEST_CARVED`
  > WorldGenerationContext's min gen y + 1.
- **L14-L14** [Javadoc] → `private static final int HIGHEST_CARVED`
  > min gen y + gen depth - 1 - 7 (not upgrading).
- **L16-L16** [Javadoc] → `private static final int LAVA_LEVEL`
  > lava_level aboveBottom(8) of all three.
- **L18-L18** [Javadoc] → `private static final int RANGE_BLOCKS`
  > (getRange() * 2 - 1) * 16.
- **L26-L26** [Javadoc] → `private static final int MUD`
  > 1.19's mud, in 1.19's #dirt and so carved (only 1.19's mangrove swamp has it).
- **L44-L44** [Javadoc] → `private final Hook hook`
  > What a carved block becomes in 1.12 terrain (LegacyCaves), or null for 1.18's aquifer and surface.
- **L74-L74** [Javadoc] → `static boolean replaceable(int code)`
  > True for the block codes 1.18's carvers may carve (WorldCarver's replaceable tag).
- **L79-L79** [Javadoc] → `interface Hook`
  > What a carved block becomes, when the carvers cut 1.12 terrain (docs/CAVE_OVERRIDE.md).
- **L81-L81** [Javadoc] → `int carved(int x, int y, int z)`
  > AIR, WATER or LAVA, or a negative value to leave the block (an aquifer barrier).
- **L85-L89** [Javadoc] → `Carvers(long seed, Hook hook)`
  > Carvers for caves in 1.12 terrain (LegacyCaves): the same paths, with the hook deciding each carved block. The
  > exposed dirt under grass a carver removes becomes GRASS_BLOCK, which the caller maps to the 1.12 biome's top
  > block.
- **L97-L97** [Javadoc] → `void carveLegacy(int cx, int cz, char[] blocks, int highest)`
  > Carves a chunk of 1.12 terrain (hook constructor) up to y highest.
- **L108-L110** [Javadoc] → `public void carve(int cx, int cz, char[] blocks)`
  > Carves chunk cx, cz in blocks (ChunkFiller's layout), which ChunkFiller.fill and SurfaceBuilder.build made.
- **L115-L115** [Javadoc] → `private int highest`
  > The highest y carved: HIGHEST_CARVED, or -1 in an old chunk being upgraded.
- **L117-L117** [Javadoc] → `private Blending.CarveMask extra`
  > Blender.addAroundOldChunksCarvingMaskFilter's filter, or null.
- **L120-L123** [Javadoc] → `public void carve(int cx, int cz, char[] blocks, boolean upgrading, Blending.CarveMask extra)`
  > carve for an upgraded world: upgrading, the chunk is an old one getting its part below y 0 (WorldCarver's
  > gen depth is then BelowZeroRetrogen's 64, and it carves up to y -1); extra, the filter around old chunks.
- **L135-L135** [Javadoc] → `private CaveSettings settings`
  > The cave settings the recorded paths were made with (docs/CAVE_WEIGHTS.md).
- **L168-L168** [Javadoc] → `static final class Path`
  > One ellipsoid run: a room (one ellipsoid, no canReach) or a tunnel (steps, maybe two branches at its end).
- **L172-L172** [Javadoc] → `final double floor`
  > CAVE's floor level (the skip checker), or the canyon's width factors.
- **L178-L178** [Javadoc] → `double[] steps`
  > Per step: x, y, z, horizontal radius, vertical radius, step index.
- **L182-L182** [Javadoc] → `double loX`
  > Over the steps and the branches': the x and z range in which carveEllipsoid's bounds test can pass.
- **L254-L254** [Javadoc] → `private static void cave(List<Path> out, LegacyRandom r, int sx, int sz, int minY, int maxY)`
  > CaveWorldCarver.carve.
- **L295-L295** [Javadoc] → `private static Path tunnel(long seed, double x, double y, double z, double hm, double vm, float thickness, float yaw, float pitch, int start, int end, double yScale, double floor)`
  > CaveWorldCarver.createTunnel, recorded.
- **L334-L334** [Javadoc] → `private static void canyon(List<Path> out, LegacyRandom r, int sx, int sz, int minY, int maxY)`
  > CanyonWorldCarver.carve and doCarve, recorded.
- **L416-L416** [Javadoc] → `private boolean canReach(double x, double z, int j, int end, float thickness)`
  > WorldCarver.canReach for the chunk being carved.
- **L425-L425** [Javadoc] → `private void carveEllipsoid(Path p, double x, double y, double z, double hr, double vr)`
  > WorldCarver.carveEllipsoid.
- **L474-L474** [Javadoc] → `private boolean carveBlock(int column, int x, int y, int z, boolean grass)`
  > WorldCarver.carveBlock; returns the column's grass flag.

### `CaveSettings`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/CaveSettings.java`

- **L15-L15** [Javadoc] → `public static final int[] VANILLA_MIN_Y`
  > Vanilla's start y ranges: aboveBottom(8)..absolute(180), aboveBottom(8)..absolute(47), absolute(10..67).
- **L20-L20** [Javadoc] → `private static final int SPAN`
  > y -64..320, the noise's corner range.
- **L22-L22** [Javadoc] → `private static final double FADE`
  > Blocks over which a noise cave kind closes outside its range.
- **L29-L29** [Javadoc] → `public interface Source`
  > Where the current settings come from: the game side's config reader, or none (vanilla).
- **L36-L36** [Javadoc] → `public static CaveSettings current()`
  > The settings now; read once per chunk filled or carved, so one chunk never mixes two.
- **L68-L68** [Javadoc] → `private final double[][] closed`
  > Per noise kind, how closed it is at each y (index y + 64): 0 open, 1 closed; null when open everywhere.
- **L71-L74** [Javadoc] → `public CaveSettings(double[] chance, int[] minY, int[] maxY, boolean[] noiseOn, int[] noiseMin, int[] noiseMax)`
  > chances, start-y mins and maxes per carver (CAVE, CAVE_EXTRA_UNDERGROUND, CANYON); per noise kind (CHEESE,
  > SPAGHETTI, ENTRANCES, NOODLE) whether it is on and its y range. A min above its max is swapped.
- **L109-L109** [Javadoc] → `float probability(int carver, float vanilla)`
  > The carver's chance per chunk: vanilla's probability times the multiplier, as the float vanilla compares.
- **L119-L119** [Javadoc] → `public double closed(int kind, int y)`
  > How closed noise cave kind k is at y: 0 open (vanilla), 1 closed.
- **L129-L129** [Javadoc] → `public boolean noiseVanilla()`
  > True when no noise cave kind is closed anywhere: mainDensity adds nothing.

### `Caves`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Caves.java`

- **L17-L17** [Javadoc] → `static final int[] CHEST`
  > chest[facing=north|east|south|west,type=single,waterlogged=false], by Direction's 2D data value order.
- **L56-L59** [Javadoc] → `private static void scanDownToNotAir(Region level, XoroRandom random, Next next, int x, int y, int z)`
  > EnvironmentScanPlacement.scanningFor(DOWN, allOf(not(ONLY_IN_AIR), insideWorld(0, -5, 0)), 32), the search
  > condition always true: up to 32 steps down, then one last test.
- **L80-L80** [Javadoc] → `static boolean featuresCannotReplace(int code)`
  > BlockTags.FEATURES_CANNOT_REPLACE: bedrock, spawner, chest, end portal frame.
- **L85-L85** [Javadoc] → `private static boolean lavaPoolStoneCannotReplace(int code)`
  > BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE: features_cannot_replace, leaves, logs.
- **L95-L95** [Javadoc] → `static final class Lake implements Feature`
  > LakeFeature with simple fluid and barrier providers (no draws for either).
- **L193-L193** [Javadoc] → `static final class MonsterRoom implements Feature`
  > MonsterRoomFeature (the spawner's mob drawn last: no block depends on it, the later attempts' positions do).
- **L290-L290** [Javadoc] → `private static int reorientChest(Region level, int x, int y, int z)`
  > StructurePiece.reorient for a chest facing north.

### `ChunkFiller`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ChunkFiller.java`

- **L47-L47** [Javadoc] → `private static final byte SKY`
  > Sloped cheese is negative whatever the 3D noise says (far above the ground): not even that is computed.
- **L49-L49** [Javadoc] → `private static final byte NEGATIVE`
  > Sloped cheese is computed and negative, which makes the main density negative: caves are not computed.
- **L51-L51** [Javadoc] → `private static final byte GROUND`
  > Sloped cheese is computed; the main density needs the caves.
- **L58-L58** [Javadoc] → `private static final double BASE_3D_BOUND`
  > The base 3D noise stays inside this: 16 octaves of at most 2 each, weighted to sum under 2.
- **L80-L82** [Javadoc] → `public void fill(int cx, int cz, char[] out)`
  > Fills out (16 * 16 * 384 chars, index (x * 16 + z) * 384 + (y + 64)) with the block codes of chunk cx, cz.
- **L87-L90** [Javadoc] → `public void fill(int cx, int cz, char[] out, Beardifier beard)`
  > fill with structure terrain adaptation: beard (Beardifier.forChunk for this chunk, or null for none) is added
  > to the final density of every block, as vanilla's NoiseChunk adds the beardifier.
- **L95-L95** [Javadoc] → `private Blending.Blender blender`
  > The current fill's Blender (an upgraded world's chunk near old ones), or null.
- **L98-L102** [Javadoc] → `public void fill(int cx, int cz, char[] out, Beardifier beard, Blending.Blender blender)`
  > fill with 1.18's blending: blender (Blending.Blender for this chunk, or null) moves the main density at each
  > noise corner toward the old chunks' (DensityFunctions.blendDensity, before the interpolation). The column
  > values come blended from the column cache ({@link ColumnCache#setBlender}).
- **L132-L132** [Javadoc] → `private void prepareCornerColumn(int xi, int zi)`
  > Sloped cheese and what is known from it for one column of corners (xi, zi of the chunk's 5 x 5).
- **L183-L187** [Javadoc] → `public void baseColumn(int x, int z, char[] out)`
  > NoiseBasedChunkGenerator.getBaseColumn at block x, z: the column's blocks from the noise fill alone (no
  > structures, surface or carvers), out[y + 64] for y -64..319. Only the noise cell column holding x, z is
  > computed (fill's blocks there are the same cell by cell).
- **L196-L200** [Javadoc] → `public int baseHeight(int x, int z, boolean oceanFloor)`
  > NoiseBasedChunkGenerator.getBaseHeight at block x, z for WORLD_SURFACE_WG (oceanFloor false: one above the
  > highest non-air block) or OCEAN_FLOOR_WG (true: one above the highest block that blocks motion, neither air
  > nor fluid), or -64 if there is none. Fills cells from the top only until the answer is known.
- **L220-L220** [Javadoc] → `private int startColumn(int x, int z)`
  > Sets up the cell column holding x, z; returns the column's index in the chunk (local x * 16 + local z).
- **L242-L242** [Javadoc] → `private void need(int bit)`
  > Makes sure the given function group is computed at the cell's 8 corners and loads it into cell[].
- **L313-L313** [Javadoc] → `private double lerp3(int f, double tx, double ty, double tz)`
  > Mth.lerp3 on the cell's corners of function f (X, then Y, then Z), as the cell cache computes it.
- **L326-L326** [Javadoc] → `private double lerpYXZ(int f, double tx, double ty, double tz)`
  > The interpolator's running value (Y, then X, then Z), as the ore veinifier reads it.
- **L339-L342** [Javadoc] → `private static final double SURE`
  > An interpolated value lies between the smallest and largest of its 8 corners, give or take rounding far
  > smaller than this. Corners all above it make every block of the cell positive; all below minus it, negative.
- **L365-L365** [Javadoc] → `private CaveSettings caves`
  > The cave settings of the fill or column being made (docs/CAVE_WEIGHTS.md).
- **L492-L496** [Javadoc] → `private void fillCellBeard(int cellX, int cellY, int cellZ, int localX, int localZ, char[] out)`
  > A cell some structure piece's terrain adaptation reaches: every block the long way, final density plus the
  > beardifier, as vanilla does it. The functions needed are the same as in fillCell (noodles where their
  > toggle can reach 0, veins where their toggle can reach 0.4); only the whole-cell answers are left out.
- **L548-L548** [Javadoc] → `private double density(double main, boolean noodles, double tx, double ty, double tz)`
  > final_density at a block of the cell, from the interpolated main density.
- **L557-L557** [Javadoc] → `private int vein(int x, int y, int z, double tx, double ty, double tz)`
  > OreVeinifier: the block of a solid position.
- **L589-L589** [Javadoc] → `static final class Aquifer`
  > NoiseBasedAquifer, for one chunk at a time.
- **L596-L596** [Javadoc] → `private static final int[][] SURFACE_SAMPLING_OFFSETS_IN_CHUNKS_120`
  > 1.20 moved the chunk itself to the front, so its own early return comes first.
- **L603-L606** [Javadoc] → `int lavaLevel`
  > The global lava level: 1.18's -54, or 1.12's 10 when the aquifer fills caves carved into 1.12 terrain
  > (LegacyCaves, docs/CAVE_OVERRIDE.md).
- **L608-L608** [Javadoc] → `java.util.function.IntBinaryOperator surfaceSource`
  > The preliminary surface level at x, z in place of the noise's, or null (LegacyCaves: 1.12's heights).
- **L617-L617** [Javadoc] → `private int[] statusLevel`
  > Fluid status per grid cell: the level, and whether its fluid is lava.
- **L621-L621** [Javadoc] → `private final boolean newer`
  > 1.19's aquifer ({@link Editions#newerAquifers}).
- **L623-L623** [Javadoc] → `private final int[][] sampling`
  > The neighbors computeFluid reads, in its version's order.
- **L625-L625** [Javadoc] → `private int firstQuartX`
  > The chunk's first quart, for NoiseChunk's flat caches (1.19's deep dark test reads two of them).
- **L692-L692** [Javadoc] → `private boolean globalLava(int y)`
  > The global fluid picker: lava below y -54, the sea above. True for lava.
- **L710-L710** [Javadoc] → `static final int UNDECIDED`
  > quick(): the answer needs the full search and the density.
- **L745-L745** [Javadoc] → `int quick(int x, int y, int z)`
  > The block of a position whose density is not above 0, when the summaries decide it; else UNDECIDED.
- **L758-L761** [Javadoc] → `int quickCell(int x, int y, int z)`
  > For a whole cell (4x8x4 from x, y, z) of densities not above 0: AIR, WATER or LAVA when every block in
  > it is that, else UNDECIDED.
- **L821-L821** [Javadoc] → `int computeSubstance(int x, int y, int z, double density)`
  > Returns the block code, or -1 for solid (the vein check and stone follow).
- **L830-L830** [Javadoc] → `int full(int x, int y, int z, double density)`
  > The aquifer's full answer for a density not above 0 at y -54 or higher.
- **L911-L916** [Javadoc] → `boolean flagged1214(int x, int y, int z)`
  > 1.21.4's shouldScheduleFluidUpdate after a fluid answer at x, y, z (y at least -54; {@link Editions#PALE}):
  > the four nearest aquifer centers now, and a mark only where two near ones hold different fluid statuses
  > (1.18.2 to 1.20 mark wherever the two nearest are similar). {@link #begin} must be for the chunk holding
  > x, z.
- **L986-L986** [Javadoc] → `private boolean sameStatus(int a, int b)`
  > Aquifer.FluidStatus.equals: the same level and the same fluid.
- **L991-L991** [Javadoc] → `private double barrier`
  > The barrier noise at the block being decided, computed at most once (NaN until then).
- **L994-L994** [Javadoc] → `private double pressure(int x, int y, int z, int levelA, boolean lavaA, int levelB, boolean lavaB)`
  > calculatePressure between two aquifers' fluid statuses.
- **L1029-L1029** [Javadoc] → `private int status(long pos)`
  > getAquiferStatus: the index of the grid cell holding this aquifer center, its status computed.
- **L1118-L1122** [Javadoc] → `private boolean deepDarkRegion(int x, int y, int z)`
  > OverworldBiomeBuilder.isDeepDarkRegion(erosion, depth) on the NoiseChunk's router: erosion and the offset in
  > depth are flat-cached, so inside the chunk's 5 x 5 quarts they are the quart corner's values, and exact at
  > the block outside them.

### `Climate`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Climate.java`

- **L39-L42** [Javadoc] → `static long dist(long min, long max, long v, boolean halfOpen)`
  > Climate.Parameter.distance. 26.4 ({@link Editions#from264}, halfOpen) counts a value at the max as 1 away (target
  > - max + 1), so a range holds min to max - 1 and a point is never at distance 0.
- **L49-L49** [Javadoc] → `private final Node[] leaves`
  > Leaves in OverworldBiomeBuilder's order.
- **L51-L51** [Javadoc] → `private final Node[] byRank`
  > Leaves in the tree's depth-first order: rank r is byRank[r].
- **L55-L55** [Javadoc] → `public final int editions`
  > The newer versions' additions this table has ({@link Editions} flags).
- **L57-L57** [Javadoc] → `private final boolean halfOpen`
  > 26.4's Climate.Parameter.distance ({@link Editions#from264}).
- **L68-L71** [Javadoc] → `final double[] weights`
  > Biome weights ({@link ClimateWeights}): per biome id, the weight (1 none, 0 off), or null for none. The
  > margins start at 0 and are set by the calibration before the climate is used; at null nothing below changes.
- **L73-L73** [Javadoc] → `final double[] margins`
  > Per biome id, the margin in quantized units by which its leaves win (more) or lose (less) near its borders.
- **L99-L99** [Javadoc] → `public int leafBiome(int i)`
  > Leaf i's biome, in OverworldBiomeBuilder's order.
- **L104-L104** [Javadoc] → `public long[][] leafBounds(int i)`
  > Leaf i's quantized bounds (Mojang's parameter order, offset last), copied.
- **L109-L109** [Javadoc] → `public String describeLeaf(int i)`
  > Leaf i in the oracles' format: biome name, then min and max of the six parameters, then the offset.
- **L239-L239** [Javadoc] → `static Node search(Node node, long[] t, Node last, boolean halfOpen)`
  > RTree.SubTree.search, Mojang's code: the closest leaf, keeping last when nothing is strictly closer.
- **L260-L260** [Javadoc] → `public int searchTree(long[] target)`
  > The biome vanilla's tree search finds from a cold start. target: 7 quantized values (offset 0).
- **L265-L265** [Javadoc] → `public int searchBruteForce(long[] target)`
  > The same by trying every leaf: the closest, ties to the lowest depth-first rank.
- **L281-L295** [块注释] → `private final Fast fast`
  > Every overworld leaf is a "surface" leaf whose depth is the point 0 or the point 1 (addSurfaceBiome adds
  > both), or one of a few underground leaves (depth 0.2 to 0.9). A leaf's squared distance is the sum of one
  > term per parameter, so for a column (fixed temperature, humidity, continentalness, erosion, weirdness) the
  > closest depth-0 leaf at any depth d is the depth-0 leaf closest in the other five parameters (ties to the
  > lowest rank), at distance that + d^2; the same for depth 1 with (d - 1)^2. Per column the search is then
  > that pair plus the underground leaves; per y it is a comparison of four numbers.
  >
  > The depth-0 (and depth-1) leaves' five other parameters are boxes on a grid whose lines are every leaf's
  > bounds. A column strictly inside a grid cell is inside exactly the leaves that cover the cell, so the
  > closest of them (distance 0, lowest rank) is precomputed per cell. A value beyond the outermost line of a
  > parameter counts as inside the outermost cell: the leaves reaching that line are exactly the ones covering
  > it, and they are all equally (and least) far. A value exactly on a grid line, or a cell no leaf covers,
  > falls back to trying every leaf (rare: a few columns per thousand).
- **L299-L299** [Javadoc] → `public static final class Column`
  > One column's precomputed search: the closest depth-0 and depth-1 leaves, and the others' distances.
- **L313-L313** [Javadoc] → `public void column(Column c, long temperature, long humidity, long continentalness, long erosion, long weirdness)`
  > Fills c for a column's five climate values (quantized).
- **L318-L318** [Javadoc] → `public int biome(Column c, long depth)`
  > The biome at quantized depth in a column filled by column().
- **L333-L333** [Javadoc] → `private final long offsetTerm`
  > The squared offset distance of the surface leaves (all at offset 0) from a target's 0.
- **L335-L335** [Javadoc] → `private Node[][][] byBiome`
  > With weights: per class and biome id, that biome's leaves in the class.
- **L337-L337** [Javadoc] → `private int[][][] weighted`
  > With weights: per class and category, the weighted biomes (not off) of that category in the class.
- **L450-L454** [Javadoc] → `private int weighted(int k, int rank, long distance5, long[] target)`
  > The class's winner under the biome weights: the leaf of the plain winner's category with the least distance
  > less its biome's margin (ties to the lowest rank), so a weighted biome grows or shrinks at its borders, only
  > into or out of biomes of its own kind (land, ocean, river, shore). A biome at weight 0 never wins.
- **L499-L503** [Javadoc] → `private long weightedOther(Node n, long[] target, long plain)`
  > An underground leaf's distance without depth under the biome weights: its box grown (margin above 0) or
  > shrunk (below 0) by the margin, a signed distance (inside: minus the distance to the nearest face that is not
  > the climate's own edge); off: never the closest.
- **L535-L535** [Javadoc] → `private int cell(int g, long v)`
  > The cell along grid parameter g holding v, or -1 when v is exactly on a line.
- **L669-L669** [Javadoc] → `private static final class Builder`
  > OverworldBiomeBuilder.addBiomes, line for line.
- **L724-L724** [Javadoc] → `private final int editions`
  > Editions flags: which newer lines to add (see the methods below).
- **L933-L936** [Javadoc] → `private void addSwamp(P w, P continentalness)`
  > The swamp line of the mid slice, the low slice and the valleys: 1.18.2's over every unfrozen temperature;
  > 1.19's (WILD) swamp in the two cool ones and the mangrove swamp in the two warm ones.

### `ClimateWeights`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ClimateWeights.java`

- **L17-L17** [Javadoc] → `private static final double MAX_MARGIN`
  > The farthest a border moves, in quantized climate units (2.0 in the climate's own).
- **L23-L23** [Javadoc] → `private static final int[] YS`
  > The heights an underground biome's share is measured at.
- **L31-L31** [Javadoc] → `static int category(int biome)`
  > The biome's kind, between which a weight never moves a border.
- **L45-L45** [Javadoc] → `public static int biome(String name)`
  > The biome id with this path, or -1.
- **L55-L59** [Javadoc] → `public static Climate create(OverworldNoise noise, int editions, double[] weights, StringBuilder log)`
  > @param weights per biome id, the weight (1 none, 0 off); null or all 1 for none
  > @param log     receives one line per weighted biome (its share at 1, the target and what it got), or nothing
  > @return the climate for these editions under these weights: the plain one when no weight differs from 1
- **L156-L156** [Javadoc] → `static boolean underground(Climate climate, int biome)`
  > True when the biome's leaves are underground ones (a depth range other than the surface's points 0 and 1).
- **L167-L167** [Javadoc] → `private static final class Samples`
  > A world's climate columns, as BiomeSource reads them.
- **L203-L203** [Javadoc] → `double[] shares(Climate c, boolean underground)`
  > Every biome's share: of the columns' surfaces, plus (with underground) of the heights for cave biomes.

### `ColumnCache`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ColumnCache.java`

- **L38-L38** [Javadoc] → `private int generation`
  > Bumped whenever the blender changes; 0 while none is set ({@link BiomeSource} keys its columns with it).
- **L47-L50** [Javadoc] → `public void setBlender(Blending.Blender blender)`
  > While a chunk with a Blender is produced (null after): every column value is the blended one, as 1.18's
  > NoiseChunk wraps BlendAlpha and BlendOffset for every density function it computes for that chunk.
- **L63-L63** [Javadoc] → `public int generation()`
  > The current blender's generation (0 for none).
- **L84-L84** [Javadoc] → `public void get(int x, int z, double[] out)`
  > Copies the column values of the quart holding block x, z into out (OverworldNoise.COL_* indexes).
- **L95-L95** [Javadoc] → `public int preliminarySurfaceLevel(int x, int z)`
  > NoiseChunk.preliminarySurfaceLevel.

### `Decorator`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Decorator.java`

- **L19-L19** [Javadoc] → `private final Placed[][] features`
  > Per step, per index: the ported feature, or null.
- **L21-L21** [Javadoc] → `private final int[][][] biomeSteps`
  > Per biome, per step: the indices of its features.
- **L23-L23** [Javadoc] → `private final boolean[][] biomeHas`
  > Per biome: every feature it has, any step (BiomeGenerationSettings.hasFeature), by Placed.id.
- **L28-L28** [Javadoc] → `private int positionKind`
  > While a TREES or CACTUS feature runs under a gate: its kind, asked per column ({@link TreeGate#allowsAt}).
- **L35-L35** [Javadoc] → `public static java.util.Set<String> placedFeatureNames(int editions)`
  > Every placed feature the overworld's biomes list (ported or not) with these editions, by name, any step.
- **L44-L48** [Javadoc] → `private static final String[][] DAPPLED_FOREST`
  > 26.3's dappled forest's features per step (Editions.GAME_DROPS), less its vegetal step's trees, mushrooms, shrubs
  > and grass: Game Drops' PoplarFeatures.vegetation places those at population (ModernGenerator). Names the
  > editions' step order does not hold are left out, as for any biome.
- **L62-L65** [Javadoc] → `private static final String[][] SULFUR_CAVES`
  > 26.2's sulfur caves' features per step (Editions.GAME_DROPS). Its springs, pools and spikes are Game Drops'
  > own, placed at population; here they are names no step order holds, so they are left out.
- **L79-L83** [Javadoc] → `private static final String[][] ICE_CAVES`
  > 26.4's ice caves' features per step (Editions.DEEP_FREEZE). Its large icicles, ice_cave_ore_* ores, snow layers,
  > crystals, icicle clusters and crevasses are Game Drops' own, placed at population; here they are names no step
  > order holds, so they are left out.
- **L97-L99** [Javadoc] → `private static int bit(int biome)`
  > The bit of a biome in a chunk's biome mask: 64 on the void's, 65 to 67 on three nether biomes' (never stored).
- **L104-L104** [Javadoc] → `static String[][] steps(int editions)`
  > FeatureSorter's per-step order for the editions' biomes.
- **L140-L143** [Javadoc] → `static String[][] biomeFeatures(int biome, int editions)`
  > A biome's placed features per step (the deep dark's are 1.19.2's or, with the cherry grove, 1.20.1's; with the
  > pale garden every biome's are 1.21.4's).
- **L281-L281** [Javadoc] → `public java.util.List<String> ported()`
  > The ported placed features' names, in step and index order (for the oracle's -Dfeatures).
- **L294-L294** [Javadoc] → `public void only(Set<String> names)`
  > Runs only the named placed features (null: every ported one), as VanillaFeatureDump's -Dfeatures does.
- **L301-L304** [Javadoc] → `public void rules(int version)`
  > The newest installed version whose changes to 1.18.2's own features apply ({@link Rules}): with Wild Update
  > Backport 1.19.2's, Trails &amp; Tales 1.20.1's, Tricky Trials 1.21.11's. 1.18.2's by default.
- **L309-L318** [Javadoc] → `public interface TreeGate`
  > Asked at most once per decorated chunk and kind, when the chunk has a feature of that kind to place: false
  > leaves out that chunk's features of the kind ({@link #TREES}: every surface tree feature, huge mushrooms
  > included, not the azalea tree; {@link #CACTUS}: the cactus patches). Every feature keeps its own seed, so the
  > rest of the chunk is exactly as without a gate. The game answers it for a mod that grows its own trees
  > instead (Dynamic Trees), or its own granite, diorite and andesite ({@link #GRANITE}, {@link #DIORITE},
  > {@link #ANDESITE}: the two ore features of each, for Quark's stone revamp), or where another mod's biome decorates
  > the chunk ({@link #PLANTS}: the surface plants, flowers, grass, berries, bamboo, vines, lily pads, mossy
  > boulders; not the sea's). Null: everything, as vanilla.
- **L330-L335** [Javadoc] → `default boolean allowsAt(int x, int z, int biome, int kind)`
  > Asked for each {@link #TREES} or {@link #CACTUS} feature where it is placed, once {@link #allows} let the
  > chunk have them, with the 1.18 biome its biome filter read there: false leaves that one out (Dynamic Trees,
  > by that biome, as its own trees pick theirs). The feature's later draws in the chunk are then not the same
  > as without it.
- **L340-L346** [Javadoc] → `default boolean hand(String species, int x, int y, int z)`
  > Asked by a tree that a mod grows its own version of ({@link Trees.Handed}: the cherry, mangrove and pale oak,
  > Dynamic Trees - Backport's species) where it would be placed: true takes it over (the mod grows its own
  > there later), and the 1.18 tree is not placed. Called from the pipeline's threads.
  >
  > @param species the mod's species ({@code dtbackport:cherry})
- **L351-L357** [Javadoc] → `default boolean handRooted(String species, int x, int y, int z, int rootY)`
  > As {@link #hand}, for the azalea tree of a root system ({@link Trees.RootSystem}): true takes over the tree
  > and its roots. The mod grows its tree later and, only where it grew, lays the rooted dirt from {@code rootY}
  > up to the tree and the hanging roots under {@code rootY}; where it refuses, nothing is placed.
  >
  > @param rootY the root system's origin, the air under the lush cave's ceiling
- **L363-L363** [Javadoc] → `static final ThreadLocal<Decorator> CURRENT`
  > The decorator running on this thread, for the trees that ask its gate ({@link Trees.Handed}).
- **L374-L378** [Javadoc] → `public static final class ModernTrees`
  > A newer version's tree selector for one of 1.18.2's tree features, as another backport gives it (1.21.5's
  > fallen trees and leaf litter, from Tricky Trials): its entries in order, each a chance and either one of
  > 1.18.2's entries ({@link #TERRAIN}: in their order, with their chances) or a fallen tree (its index, 0 to 7).
- **L385-L385** [Javadoc] → `public ModernTrees(float[] chances, int[] fallen, boolean litter)`
  > @param litter the selector's trees (not its fallen trees or huge mushrooms) drop leaf litter
- **L393-L400** [Javadoc] → `public java.util.List<String> modernTrees(Map<String, ModernTrees> selectors)`
  > Gives 1.18.2's tree features a newer version's selectors (keyed by the 1.18.2 placed feature's name): a fallen
  > tree picked leaves a {@link Marks#FALLEN} request at its position, a tree that drops leaf litter a
  > {@link Marks#LITTER} request at its foot once it stands. The placements (count, square, filters) stay 1.18.2's.
  > Never called for a world without that backport, so its decoration stays exactly 1.18.2's.
  >
  > @return the names that did not match 1.18.2's entries (left as they were)
- **L434-L434** [Javadoc] → `public void decorate(Region region)`
  > Decorates the region's center chunk.
- **L534-L534** [Javadoc] → `static final int HEIGHTMAP`
  > HeightmapPlacement, argument: Region's heightmap type, or WG_OCEAN_FLOOR / WG_WORLD_SURFACE.
- **L536-L536** [Javadoc] → `static final int CUSTOM`
  > A Modifier from Placed.mods, argument: its index.
- **L539-L539** [Javadoc] → `static final int COUNT_EXTRA`
  > CountPlacement over PlacementUtils.countExtra: arguments base, total weight (1 / chance), extra.
- **L541-L541** [Javadoc] → `static final int WATER_DEPTH`
  > SurfaceWaterDepthFilter, argument: max depth (live WORLD_SURFACE - OCEAN_FLOOR).
- **L547-L547** [Javadoc] → `static final class Placed`
  > A placed feature: its placement modifiers as ops (opcode, then its arguments) and its feature.
- **L554-L554** [Javadoc] → `int kind`
  > 0, or the {@link TreeGate} kind that may leave this feature out.
- **L563-L563** [Javadoc] → `Placed mods(Modifier... mods)`
  > The modifiers CUSTOM ops refer to, by index.
- **L570-L570** [Javadoc] → `interface Modifier`
  > A placement modifier that is not an op: it calls next.at(x, y, z) for each position it gives.
- **L575-L575** [Javadoc] → `static final class Next`
  > The rest of a placed feature's modifiers after a Modifier.
- **L587-L587** [Javadoc] → `boolean place(Region region, XoroRandom random, int x, int y, int z)`
  > ConfiguredFeature.place at x, y, z (Feature.place's ensureCanWrite of the origin included).
- **L592-L592** [Javadoc] → `private void run(Placed p, int at, int x, int y, int z)`
  > PlacedFeature.placeWithContext: each modifier's positions flow lazily through the rest, depth first.
- **L694-L694** [Javadoc] → `private int uniformHeight(int i, int j)`
  > UniformHeight.sample (anchors already resolved).
- **L699-L699** [Javadoc] → `private int veryBiasedHeight(int i, int j, int inner)`
  > VeryBiasedToBottomHeight.sample (Mth.nextInt: min when min >= max).
- **L713-L713** [Javadoc] → `private int trapezoidHeight(int i, int j, int plateau)`
  > TrapezoidHeight.sample.
- **L729-L729** [Javadoc] → `int zoomedBiome(int x, int y, int z)`
  > BiomeManager.getBiome over the region's stored biomes (quart y clamped to the world).
- **L770-L770** [Javadoc] → `static boolean matches(int rule, int code)`
  > TagMatchTest on base_stone_overworld, stone_ore_replaceables, deepslate_ore_replaceables (the jar's block tags).
- **L782-L782** [Javadoc] → `static final class Ore implements Feature`
  > Feature.ORE with an OreConfiguration: targets (rule, code pairs), size, discard chance on air exposure.
- **L903-L903** [Javadoc] → `private boolean canPlace(Region level, XoroRandom random, int state, int rule, int x, int y, int z)`
  > OreFeature.canPlaceOre.
- **L918-L918** [Javadoc] → `static boolean adjacentToAir(Region level, int x, int y, int z)`
  > Feature.isAdjacentToAir.

### `DoubleNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/DoubleNoise.java`

- **L3-L3** [Javadoc] → `public final class DoubleNoise`
  > 1.18's NormalNoise: two octave stacks, the second sampled slightly scaled.
- **L16-L16** [Javadoc] → `public DoubleNoise(LegacyRandom random, int firstOctave, double... amplitudes)`
  > NormalNoise.create over a LegacyRandomSource (GeodeFeature).

### `Dripstone`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Dripstone.java`

- **L14-L14** [Javadoc] → `static final int TIP_MERGE`
  > DripstoneThickness order: tip_merge, tip, frustum, middle, base.
- **L21-L21** [Javadoc] → `static final int[][][] POINTED`
  > pointed_dripstone by [thickness][up ? 1 : 0][waterlogged ? 1 : 0].
- **L50-L50** [Javadoc] → `private static void randomOffset(Region level, XoroRandom random, Next next, int x, int y, int z)`
  > RandomOffsetPlacement(ClampedNormalInt(0, 3, -10, 10), ClampedNormalInt(0, 0.6, -2, 2)): x, y, then z.
- **L58-L58** [Javadoc] → `static int clampedNormalInt(XoroRandom random, float mean, float deviation, int min, int max)`
  > ClampedNormalInt.sample.
- **L77-L77** [Javadoc] → `static boolean baseStoneOverworld(int code)`
  > BlockTags.BASE_STONE_OVERWORLD (and DRIPSTONE_REPLACEABLE, which is that tag).
- **L118-L118** [Javadoc] → `static void growPointedDripstone(Region level, int x, int y, int z, boolean up, int height, boolean merge)`
  > buildBaseToTipColumn through growPointedDripstone's consumer: base first, at y, then on in the direction.
- **L164-L164** [Javadoc] → `static boolean scan(Region level, int x, int y, int z, int range, Test allowed, Test target, int[] out)`
  > Column.scan's two directions from y (allowed there): {ceiling, floor}, EMPTY where absent; null if not allowed at y.
- **L312-L312** [Javadoc] → `static final class Wind`
  > LargeDripstoneFeature.WindOffsetter.
- **L336-L336** [Javadoc] → `int x(int x, int y)`
  > BlockPos.offset(vec.x, 0, vec.z) with vec = wind * (originY - y): new BlockPos floors each double.
- **L532-L532** [Javadoc] → `private static boolean placePointed(Region level, XoroRandom random, int x, int y, int z)`
  > PointedDripstoneFeature(0.2, 0.7, 0.5, 0.5).

### `Editions`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Editions.java`

- **L11-L11** [Javadoc] → `public static final int SPRING`
  > With PALE: 1.21.5's pale garden placement and 1.21.11's tables (the newest Tricky Trials Backport covers).
- **L13-L13** [Javadoc] → `public static final int GAME_DROPS`
  > 26.2's sulfur caves and 26.3's dappled forest (Game Drops Backport).
- **L15-L15** [Javadoc] → `public static final int DEEP_FREEZE`
  > With GAME_DROPS: 26.4's ice caves, its cave humidity and its climate distance (Game Drops Backport 1.1.0).
- **L17-L17** [Javadoc] → `public static final int ALL`
  > Every edition: 26.4's overworld biomes.
- **L20-L20** [Javadoc] → `public static boolean newerAquifers(int editions)`
  > 1.19's aquifers (and 1.20's): any newer edition.
- **L25-L25** [Javadoc] → `public static boolean from120(int editions)`
  > 1.20's RTree (6 children per node) and aquifer sampling order: CHERRY or anything newer.
- **L30-L30** [Javadoc] → `public static boolean from1214(int editions)`
  > 1.21.4's aquifer marks and spawn search: PALE or anything newer.
- **L35-L35** [Javadoc] → `public static boolean from264(int editions)`
  > 26.4's climate: the ice caves, the caves' humidity and Climate.Parameter.distance's half-open ranges.
- **L40-L45** [Javadoc] → `public static String name(int editions)`
  > The world's saved name for the editions: "1.18", "1.19" (WILD), "1.20" (both), "1.20-cherry" (CHERRY); with the
  > pale garden "1.21.4" (all three), else "1.21.4-" and the others it has, "1.21.4-wild-pale", "1.21.4-cherry-pale",
  > "1.21.4-pale"; with SPRING the same with "1.21.11"; with GAME_DROPS "26.3" (every edition), else the others'
  > name and "-26.3" ("1.18-26.3" with Game Drops alone); with DEEP_FREEZE the same with "26.4".
- **L74-L74** [Javadoc] → `public static int byName(String name)`
  > The editions of a saved name, or -1 for one this version does not know.

### `FeatureTables`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FeatureTables.java`

- **L7-L7** [Javadoc] → `static final String[][] STEPS`
  > Per step (GenerationStep.Decoration order), BiomeSource.featuresPerStep(): the index order of its features.
- **L22-L22** [Javadoc] → `static final String[][][] BIOMES`
  > Per biome id, per step: the biome's placed features (BiomeGenerationSettings.features()).

### `FeatureTables12111`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FeatureTables12111.java`

- **L7-L7** [Javadoc] → `static final String[][] STEPS_ALL`
  > WILD | CHERRY | PALE: 1.21.11's order.
- **L22-L22** [Javadoc] → `static final String[][] STEPS_WILD`
  > WILD | PALE: without the cherry grove.
- **L37-L37** [Javadoc] → `static final String[][] STEPS_CHERRY`
  > CHERRY | PALE: without the mangrove swamp and the deep dark.
- **L52-L52** [Javadoc] → `static final String[][] STEPS_PALE`
  > PALE alone: without the mangrove swamp, the deep dark and the cherry grove.
- **L67-L67** [Javadoc] → `static final String[][][] BIOMES`
  > Per biome id (Biomes), its placed features per step; empty for biomes outside the overworld.

### `FeatureTables1214`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FeatureTables1214.java`

- **L7-L7** [Javadoc] → `static final String[][] STEPS_ALL`
  > WILD | CHERRY | PALE: 1.21.4's order.
- **L22-L22** [Javadoc] → `static final String[][] STEPS_WILD`
  > WILD | PALE: without the cherry grove.
- **L37-L37** [Javadoc] → `static final String[][] STEPS_CHERRY`
  > CHERRY | PALE: without the mangrove swamp and the deep dark.
- **L52-L52** [Javadoc] → `static final String[][] STEPS_PALE`
  > PALE alone: without the mangrove swamp, the deep dark and the cherry grove.
- **L67-L67** [Javadoc] → `static final String[][][] BIOMES`
  > Per biome id (Biomes), its placed features per step; empty for biomes outside the overworld.

### `FluidMarks`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/FluidMarks.java`

- **L9-L9** [Javadoc] → `private final ThreadLocal<ChunkFiller.Aquifer> aquifer1214`
  > 1.21.4's rule ({@link Editions#PALE}): an aquifer per thread, for the fluid statuses it compares.
- **L18-L25** [Javadoc] → `public int[] finish(char[] blocks, char[] north, char[] south, char[] west, char[] east, int cx, int cz, Marks decoration)`
  > The finished chunk's updates: decoration's marks where they can change something, then the aquifer's
  > ({@link #scan}). A fluid tick or a post-processed fluid that cannot move does nothing in 1.18 (FlowingFluid.tick
  > of an enclosed source), nor does the post-processing of a block whose shape no neighbor decides (rock, ore,
  > dirt: updateShape gives the same state), so those are left out: what is kept is a fluid that can flow, sand or
  > gravel over air or fluid, a block that is not a full obstacle (plants, glow lichen: their survival) and the
  > hasPostProcess blocks.
- **L72-L77** [Javadoc] → `public void scan(char[] blocks, char[] north, char[] south, char[] west, char[] east, int cx, int cz, Marks out)`
  > Adds a {@link Marks#POST} for every water or lava source of the chunk (water kept in a block included) that the
  > aquifer marked and that has a
  > neighbor (below or beside) it can flow into or meet. Neighbor chunks' blocks are read where given (north,
  > south, west, east: z - 1, z + 1, x - 1, x + 1; null counts as open).
- **L112-L112** [Javadoc] → `private static boolean open(boolean lava, int n, boolean below)`
  > Whether a source can flow into (or meet) this neighbor: not its own fluid, not a block that stops motion.
- **L125-L128** [Javadoc] → `public boolean flaggedAt(int cx, int cz, int x, int y, int z)`
  > The aquifer's mark for a fluid in chunk cx, cz at x, y, z, by the world's rule (1.21.4's with
  > {@link Editions#PALE}): what scan tests, for the oracle (tools/terrain/FluidMarkCheck).
- **L138-L138** [Javadoc] → `public boolean flagged(int x, int y, int z)`
  > NoiseBasedAquifer's shouldScheduleFluidUpdate for a fluid it answers at x, y, z (y at least -54).

### `Fossils`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Fossils.java`

- **L13-L13** [Javadoc] → `static final int[] BONE`
  > bone_block[axis=x/y/z].
- **L42-L42** [Javadoc] → `private static int rotate(int code, int rotation)`
  > BlockState.rotate for bone blocks (RotatedPillarBlock: a quarter turn swaps x and z).
- **L55-L55** [Javadoc] → `private static boolean protectedBlock(int code)`
  > ProtectedBlockProcessor(features_cannot_replace).

### `Geodes`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Geodes.java`

- **L9-L9** [Javadoc] → `final class Geodes`
  > The amethyst geode (CavePlacements / CaveFeatures AMETHYST_GEODE, GeodeFeature) as 1.18.2 places it.
- **L17-L17** [Javadoc] → `static final String[] DIRECTION_NAMES`
  > Direction.values() order.
- **L22-L22** [Javadoc] → `static final int[][] PLACEMENTS`
  > Inner placements (small, medium, large bud, cluster) by facing and waterlogged: [kind][facing * 2 + wet].
- **L42-L42** [Javadoc] → `static double invSqrt(boolean exact, double x)`
  > 1.20's Mth.invSqrt(double) (exact) or 1.18.2's Mth.fastInvSqrt.
- **L47-L47** [Javadoc] → `static double fastInvSqrt(double x)`
  > Mth.fastInvSqrt(double).
- **L56-L56** [Javadoc] → `private static boolean invalid(int code)`
  > BlockTags.GEODE_INVALID_BLOCKS: bedrock, water, lava, ice, packed ice, blue ice.
- **L65-L68** [Javadoc] → `static final class Geode implements Feature`
  > GeodeFeature with AMETHYST_GEODE's configuration. Its NormalNoise (a LegacyRandomSource on the world seed,
  > first octave -4, one amplitude) is the same at every placement, so it is made once.
- **L82-L82** [Javadoc] → `private final double noiseBound`
  > A bound on |noise * NOISE_MULTIPLIER|, with a margin, for skipping positions that cannot reach the outer layer.

### `ImprovedNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ImprovedNoise.java`

- **L7-L7** [Javadoc] → `private final int[] p`
  > The permutation, doubled plus one, so {@code p[p[i] + j]} needs no wrap for j in 0..256.
- **L10-L10** [Javadoc] → `public ImprovedNoise(LegacyRandom random)`
  > The same from a LegacyRandomSource (GeodeFeature's noise).
- **L54-L54** [Javadoc] → `public double noise(double x, double y, double z)`
  > noise(x, y, z, 0, 0).
- **L68-L68** [Javadoc] → `public double noise(double x, double y, double z, double yScale, double yMax)`
  > The legacy form the blended terrain noise uses: y snapped to steps of yScale.
- **L89-L89** [Javadoc] → `private static final double[] GX`
  > SimplexNoise.GRADIENT as doubles: x, y, z per hash.

### `Journal`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Journal.java`

- **L19-L19** [Javadoc] → `public static final int HEADER`
  > Ints before a record's decorations (see {@link Pipeline}'s journal).
- **L26-L26** [Javadoc] → `private int segment`
  > The segment new records go to (the submitting thread's view).
- **L28-L28** [Javadoc] → `private volatile long submitted`
  > The number of the last record handed over, and of the last one written (or given up on).
- **L40-L40** [Javadoc] → `private static final class Task`
  > A rotation or deletion, run on the writer thread in order with the records.
- **L53-L53** [Javadoc] → `public Journal(File dir, Consumer<IOException> onError)`
  > onError: told once, on the writer thread, if a write fails (records are dropped from then on).
- **L59-L59** [Javadoc] → `private TreeMap<Integer, File> segments()`
  > The segments on disk, by number.
- **L78-L81** [Javadoc] → `public List<byte[]> read() throws IOException`
  > Every whole record on disk ({@link #unpack} reads one), oldest first, up to the first one cut short or
  > damaged: the journal is a prefix of what was decorated. Call before the first {@link #append}.
- **L114-L114** [Javadoc] → `public static long last(List<byte[]> records)`
  > The highest record number in records ({@link #read}), or 0.
- **L123-L123** [Javadoc] → `public int segment()`
  > The segment records handed over now go to; the first is one past every segment on disk.
- **L141-L144** [Javadoc] → `public void append(int[] record, int size)`
  > Hands over a record (Pipeline's ints, the header first; copied). It is written soon after; {@link #await} its
  > number before anything that depends on it goes to disk.
- **L152-L152** [Javadoc] → `public long submitted()`
  > The number of the last record handed over.
- **L157-L157** [Javadoc] → `public void await(long n)`
  > Waits until every record up to number n is written (at once if it is; never forever if writing failed).
- **L177-L180** [Javadoc] → `public int rotate()`
  > Closes the segment being written once the records handed over so far are in it, and starts the next; returns
  > the number of the one closed.
- **L189-L189** [Javadoc] → `public void deleteBelow(int first)`
  > Deletes every segment numbered below first (on the writer thread, after what was handed over before).
- **L195-L195** [Javadoc] → `public void flush()`
  > Waits until everything handed over so far is written or done.
- **L218-L218** [Javadoc] → `public void close()`
  > Writes what is waiting, then closes the file and stops the thread.
- **L324-L330** [Javadoc] → `static int pack(int[] r, byte[] b, int at)`
  > A record as bytes at b[at...], returning the end: the header ints, then per decoration its three ints and its
  > ops (pairs from {@link Region#ops}), each op header rearranged so neighboring blocks are close numbers (kind,
  > chunk, x, z, then y lowest) and written as the zigzag varint of its difference from the previous header,
  > shifted left one with the low bit set when the value differs from the previous op's; then that value as a
  > varint. About a third of the ints' size: section writes come in blobs of one block.
- **L371-L371** [Javadoc] → `public static int[] unpack(byte[] b)`
  > A record's bytes ({@link #pack}, as {@link #read} gives them) back as Pipeline's ints.

### `LegacyCaves`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/LegacyCaves.java`

- **L8-L8** [Javadoc] → `public static final int TOP`
  > The primer's top.
- **L10-L10** [Javadoc] → `public static final int LAVA_BELOW`
  > 1.12's lava level: carved blocks under y 10 are lava (MapGenCaves, MapGenRavine).
- **L12-L12** [Javadoc] → `private static final double FACTOR`
  > The sloped cheese's factor: about 1.18's for plains and gentle hills.
- **L14-L14** [Javadoc] → `public static final int OPENING_DEPTH`
  > With openings off, nothing within this many blocks of the 1.12 surface is carved.
- **L24-L24** [Javadoc] → `private final int[] heights`
  > Per column, the highest solid block (not air, water, lava or ice); -1 for none.
- **L28-L28** [Javadoc] → `private char[][] outside`
  > The 4 neighbor planes for this carve, or null entries for neighbors not known (see {@link #carve}).
- **L42-L49** [Javadoc] → `public void carve(int cx, int cz, char[] b, boolean noiseCaves, boolean carve, boolean aquifers, boolean openings)`
  > Carves chunk cx, cz in place.
  >
  > @param noiseCaves cheese, spaghetti, noodle and entrance caves
  > @param carve      1.18's carvers
  > @param aquifers   1.18's aquifer decides what fills carved space; else air, lava under y 10
  > @param openings   caves may open at the surface; else nothing within 8 blocks of it changes
- **L54-L61** [Javadoc] → `public void carve(int cx, int cz, char[] b, boolean noiseCaves, boolean carve, boolean aquifers, boolean openings, char[][] outside)`
  > Carves chunk cx, cz in place, with what lies across its sides where known.
  >
  > @param outside null, or 4 planes of the neighbor chunks' block codes next to this chunk's sides, each
  >                {@code [along * 256 + y]} for y 0..255: [0] the -x neighbor's column beside lx 0 (along = lz),
  >                [1] the +x neighbor's beside lx 15, [2] the -z neighbor's beside lz 0 (along = lx), [3] the +z
  >                neighbor's beside lz 15; a null plane for a neighbor not generated yet
- **L107-L107** [Javadoc] → `private int surfaceAt(int x, int z)`
  > The preliminary surface level the aquifer reads: the nearest column of this chunk's 1.12 height.
- **L114-L114** [Javadoc] → `private int fluid(int x, int y, int z, double density)`
  > What carved space at a density not above 0 becomes: AIR, WATER or LAVA, or -1 to leave it.
- **L123-L126** [Javadoc] → `static double sloped(int h, int y)`
  > The stand-in sloped cheese at y in a column whose top solid block is h: depth 0 at the first air above it, as in
  > 1.18, where the top block is the last one with density above 0.
- **L206-L209** [Javadoc] → `private void guard(char[] b, boolean openings)`
  > Puts back what may not change: original water, lava and ice; anything carved next to one of them (or next to
  > fluid across a known side); with openings off, anything within 8 blocks of the surface.
- **L250-L250** [Javadoc] → `private static boolean touches(char[] o, int lx, int y, int lz, int at, int now)`
  > True when a neighbor of the block held original fluid.
- **L257-L257** [Javadoc] → `private boolean touchesOutside(int lx, int y, int lz, int now)`
  > True when a known neighbor chunk's block across this chunk's side holds fluid.

### `LegacyRandom`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/LegacyRandom.java`

- **L53-L53** [Javadoc] → `public int between(int min, int max)`
  > Mth.randomBetweenInclusive.
- **L58-L58** [Javadoc] → `public float between(float min, float max)`
  > Mth.randomBetween (UniformFloat.sample).
- **L63-L63** [Javadoc] → `public void setLargeFeatureSeed(long worldSeed, int x, int z)`
  > WorldgenRandom.setLargeFeatureSeed.
- **L71-L71** [Javadoc] → `public long setDecorationSeed(long worldSeed, int x, int z)`
  > WorldgenRandom.setDecorationSeed: returns the seed set.
- **L81-L81** [Javadoc] → `public void setFeatureSeed(long decorationSeed, int index, int step)`
  > WorldgenRandom.setFeatureSeed.
- **L86-L86** [Javadoc] → `public void setLargeFeatureWithSalt(long worldSeed, int x, int z, int salt)`
  > WorldgenRandom.setLargeFeatureWithSalt.

### `LongSet`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/LongSet.java`

- **L3-L3** [Javadoc] → `final class LongSet`
  > A set of longs, open addressing, no boxing (chunk keys the pipeline has settled). Not thread safe.

### `LushCaves`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/LushCaves.java`

- **L23-L23** [Javadoc] → `static final int[][] CAVE_VINES`
  > cave_vines[age][berries], age 23..25.
- **L25-L25** [Javadoc] → `static final int[] CAVE_VINES_PLANT`
  > cave_vines_plant[berries].
- **L27-L27** [Javadoc] → `private static final String[] FACING`
  > Horizontal facings in Direction 2D data order: south, west, north, east.
- **L29-L29** [Javadoc] → `static final int[][][] SMALL_DRIPLEAF`
  > small_dripleaf[facing][upper][waterlogged].
- **L31-L31** [Javadoc] → `static final int[][] BIG_DRIPLEAF`
  > big_dripleaf[facing][waterlogged] (tilt none), big_dripleaf_stem[facing][waterlogged].
- **L34-L34** [Javadoc] → `static final int[][] LICHEN`
  > glow_lichen by face mask (bit = Direction ordinal: down, up, north, south, west, east) and waterlogged.
- **L36-L36** [Javadoc] → `static final int[] VINE`
  > vine by face mask over up, north, south, west, east (bit = Direction ordinal).
- **L120-L120** [Javadoc] → `static Modifier scan(int dy, boolean sturdyDown, int offset)`
  > dy 1 scans up, -1 down; target solid, or hasSturdyFace(DOWN) when sturdyDown.
- **L193-L193** [Javadoc] → `static boolean placeInline(Feature f, Region level, XoroRandom random, int x, int y, int z)`
  > An inline PlacedFeature without modifiers: ConfiguredFeature.place's ensureCanWrite, then the feature.
- **L200-L200** [Javadoc] → `static final class Pos`
  > BlockPos as a HashSet key: Vec3i's hashCode, so the set iterates in vanilla's order.
- **L244-L244** [Javadoc] → `Patch(int ground, boolean ceiling, boolean waterlogged, int depthConstant, int depthMin, int depthMax, float extraBottomBlockChance, int verticalRange, float vegetationChance, float extraEdgeColumnChance,`
  > depthConstant > 0: ConstantInt; else UniformInt(depthMin, depthMax). xzRadius is UniformInt(4, 7).
- **L354-L354** [Javadoc] → `static int waterloggedVariant(int code)`
  > The same state with waterlogged=true, if it has the property and it is false; else -1.
- **L381-L381** [Javadoc] → `static final class DripleafSelector implements Feature`
  > DRIPLEAF: small dripleaf, then big dripleaf columns facing east, west, south, north.
- **L395-L398** [Javadoc] → `static final class Column implements Feature`
  > Cave vines: a body layer (WeightedListInt over UniformInts: weight, min, max triples) of cave_vines_plant
  > (4:1 without and with berries), then one cave_vines head (4:1, age 23..25).
- **L427-L427** [Javadoc] → `static int weightedUniform(XoroRandom random, int total, int[] entries)`
  > WeightedListInt over UniformInts (weight, min, max triples): the entry by nextInt(total), then its draw.
- **L443-L443** [Javadoc] → `static boolean placeColumn(Region level, XoroRandom random, int x, int y, int z, int[] aint, int dy, boolean prioritizeTip, Test allowed, LayerState states)`
  > BlockColumnFeature.place after the layer heights were drawn.
- **L484-L484** [Javadoc] → `static final class BigDripleaf implements Feature`
  > makeDripleaf(facing): stem WeightedListInt(UniformInt(0, 4) weight 2, 0 weight 1), one leaf, up through air or water.
- **L503-L503** [Javadoc] → `static final class SmallDripleaf implements Feature`
  > makeSmallDripleaf: facing east, west, north, south (weight 1 each), placed as a double plant.
- **L529-L529** [Javadoc] → `static void placeDouble(Region level, int x, int y, int z, int lower, int upper)`
  > DoublePlantBlock.placeAt: lower, then upper, each waterlogged from the water there.
- **L544-L544** [Javadoc] → `static final class MossVegetation implements Feature`
  > MOSS_VEGETATION: flowering azalea 4, azalea 7, moss carpet 25, grass 50, tall grass 10.
- **L591-L591** [Javadoc] → `static final class Vines implements Feature`
  > VinesFeature: the first of up, north, south, west, east with a full face toward it.
- **L610-L614** [Javadoc] → `static final int[] DIRECTIONS`
  > MultifaceBlock.DIRECTIONS: a static array that spreadFromFaceTowardRandomDirection shuffles in place
  > (Collections.shuffle over Arrays.asList), so every spread starts from the order the previous one left, for
  > the life of the JVM. Kept the same way here: process-global, mutated by every lichen spread.
- **L617-L617** [Javadoc] → `private static final int[] VALID`
  > GLOW_LICHEN's valid directions: ceiling (up), then the walls (north, east, south, west).
- **L638-L638** [Javadoc] → `static int stateForPlacement(Region level, int state, int x, int y, int z, int dir)`
  > MultifaceBlock.getStateForPlacement for glow lichen; -1 for null.

### `Marks`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Marks.java`

- **L8-L8** [Javadoc] → `public static final int REQUEST`
  > The first request kind.
- **L10-L10** [Javadoc] → `public static final int FALLEN`
  > A fallen tree at the position: FALLEN + the fallen tree's index ({@link Decorator.ModernTrees}), 0 to 7.
- **L12-L12** [Javadoc] → `public static final int LITTER`
  > Leaf litter around a tree whose lowest log is at the position.
- **L14-L14** [Javadoc] → `public static final int LITTER_2X2`
  > Leaf litter around a tree whose lowest logs are the 2x2 from the position (a dark oak).
- **L16-L16** [Javadoc] → `public static final int VEGETATION`
  > The chunk's newer vegetation patches (the generator adds it once per chunk; the position is unused).

### `McMath`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/McMath.java`

- **L3-L3** [Javadoc] → `public final class McMath`
  > The parts of 1.18.2's Mth the carvers and features use, bit for bit (sin and cos from its 65,536-entry table).
- **L24-L24** [Javadoc] → `public static float sin121(double v)`
  > 1.21.11's Mth.sin(double): the same table, indexed from the double with a double factor.
- **L29-L29** [Javadoc] → `public static float cos121(double v)`
  > 1.21.11's Mth.cos(double).
- **L34-L34** [Javadoc] → `static float sin(int rules, float v)`
  > Mth.sin of a float by the feature rules: 1.21 has only Mth.sin(double), which a float widens to.
- **L39-L39** [Javadoc] → `static float cos(int rules, float v)`
  > Mth.cos of a float by the feature rules.
- **L44-L44** [Javadoc] → `public static long sinTableHash()`
  > A hash of the table, to compare with vanilla's (the oracle writes the same hash of Mth.SIN).
- **L99-L99** [Javadoc] → `public static float clamp(float v, float min, float max)`
  > Mth.clamp(float).
- **L107-L107** [Javadoc] → `public static float clampedLerp(float a, float b, float t)`
  > Mth.clampedLerp(float).
- **L115-L115** [Javadoc] → `public static float clampedMap(float v, float fromA, float fromB, float toA, float toB)`
  > Mth.clampedMap(float).
- **L120-L120** [Javadoc] → `public static float sqrt(float v)`
  > Mth.sqrt(float).

### `Misc`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Misc.java`

- **L55-L55** [Javadoc] → `static final class Spring implements Feature`
  > SpringFeature with requiresBlockBelow, rock count 4, hole count 1.
- **L118-L118** [Javadoc] → `static final int MUD`
  > DiskReplaceFeature: only from water; BaseDiskFeature's columns, sandstone under falling blocks over air.
- **L121-L125** [Javadoc] → `static final class GrassDisk implements Feature`
  > 1.19's disk_grass: DiskFeature (1.19.2: every block of the column from halfHeight above to halfHeight below that
  > matches the target gets the provider's state, top down) on mud, radius 2-6, half height 2; RuleBasedBlockState
  > provider: grass block where the block above is neither Material.isSolid nor water (Fluids.WATER), else dirt.
- **L192-L192** [Javadoc] → `boolean columns(Region level, XoroRandom random, int x, int y, int z)`
  > BaseDiskFeature.place, or from 1.19 on DiskFeature.place.
- **L232-L236** [Javadoc] → `private boolean columns119(Region level, XoroRandom random, int x, int y, int z)`
  > 1.19.2's DiskFeature: per column (BlockPos.betweenClosed, x fastest; the columns are independent), top down
  > from halfHeight above to halfHeight below, each target block gets the RuleBasedBlockStateProvider's state:
  > disk_sand is sandstone where the block below is air (the air block only), every other disk its block.
- **L272-L272** [Javadoc] → `static final class UnderwaterMagma implements Feature`
  > UnderwaterMagmaFeature: the floor under the water column, then a box around it, a draw per position.

### `ModdedVeins`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ModdedVeins.java`

- **L13-L13** [Javadoc] → `private static final int CELL_LAYERS`
  > Cells of 4 x 8 x 4 from y -64; layers 0..14 reach y 55, over both bands (-60 to 50).
- **L42-L46** [Javadoc] → `public ModdedVeins(OverworldNoise noise, int[] upper, int[] lower, double frequency)`
  > @param upper metal numbers of the upper band, in order (any int under 256, returned by {@link #metal})
  > @param lower the lower band's
  > @param frequency the veins' volume as a share of vanilla's veins' (0 for none)
- **L64-L64** [Javadoc] → `public double threshold()`
  > The toggle strength veins need: 0.4 for vanilla's volume, lower for more.
- **L69-L69** [Javadoc] → `public boolean active()`
  > Whether any vein can generate.
- **L89-L89** [Javadoc] → `private static double[] cuts(double[] sorted, int n)`
  > n - 1 cut points that split the selector's values into n equal shares.
- **L98-L101** [Javadoc] → `private double thresholdFor(double frequency)`
  > The toggle strength at which the veins fill {@code frequency} times what they fill at vanilla's 0.4, from a fixed
  > sample of the toggle over both bands.
- **L132-L135** [Javadoc] → `public int find(int cx, int cz, char[] blocks, int maxY)`
  > The vein blocks of finished chunk cx, cz (blocks as Pipeline: index (x * 16 + z) * 384 + (y + 64)), at plain
  > stone or deepslate below maxY. Returns how many; read them with {@link #at}.
- **L287-L287** [Javadoc] → `private static boolean near(double[] v, int c000, int c100, int c001, int c101)`
  > Whether the interpolated value can come within the ribbon's 0.08 of 0 in this cell.
- **L313-L313** [Javadoc] → `private static double lerp(double[] v, int c000, int c100, int c001, int c101, double tx, double ty, double tz)`
  > Trilinear: the cell's corners at c (x0 z0), c100 (x1 z0), c001 (x0 z1), c101 (x1 z1), each +1 for y1.
- **L331-L331** [Javadoc] → `public int at(int i)`
  > The i-th position found: the blocks index ({@link #index}), its {@link #kind} and {@link #metal}.

### `ModernNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/ModernNoise.java`

- **L10-L10** [Javadoc] → `private final Octave[] layers`
  > Two layers per octave (first, second), with their frequencies and float amplitudes.
- **L15-L19** [Javadoc] → `public ModernNoise(Xoroshiro random, double baseAmplitude, int baseOctave, int octaveCount, double... modifiers)`
  > NormalNoise.Parameters: base amplitude, base octave, octave count and amplitude modifiers (empty for all 1).
  >
  > @param random the noise's random (the positional factory's fromHashOf("minecraft:" + name))
- **L65-L65** [Javadoc] → `public float get(double x, double y, double z)`
  > NoiseStack.get(x, y, z).
- **L75-L75** [Javadoc] → `static double wrap(double x)`
  > 26.3's GradientNoise.wrap.
- **L98-L98** [Javadoc] → `static final class Octave`
  > 26.3's PerlinNoise (one octave): GradientNoise's offsets and permutation, as 1.18's ImprovedNoise draws them.

### `NewerFeatureTables`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/NewerFeatureTables.java`

- **L7-L7** [Javadoc] → `static final String[][] STEPS_WILD`
  > 1.19.2's order (mangrove swamp and deep dark).
- **L22-L22** [Javadoc] → `static final String[][] STEPS_BOTH`
  > 1.20.1's order (mangrove swamp, deep dark, cherry grove).
- **L37-L37** [Javadoc] → `static final String[][] STEPS_CHERRY`
  > 1.20.1's order over its biomes without the mangrove swamp and the deep dark.
- **L52-L52** [Javadoc] → `static final String[][] MANGROVE_SWAMP`
  > 1.20.1's mangrove swamp (1.19.2's is the same).
- **L67-L67** [Javadoc] → `static final String[][] DEEP_DARK_119`
  > 1.19.2's deep dark (ore_copper_large, which 1.20 changed to ore_copper).
- **L82-L82** [Javadoc] → `static final String[][] DEEP_DARK`
  > 1.20.1's deep dark.
- **L97-L97** [Javadoc] → `static final String[][] CHERRY_GROVE`
  > 1.20.1's cherry grove.

### `OctaveNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/OctaveNoise.java`

- **L3-L3** [Javadoc] → `public final class OctaveNoise`
  > 1.18's PerlinNoise: a stack of octaves.
- **L6-L6** [Javadoc] → `private static final double NO_WRAP`
  > Below this, wrap() is the identity (the floor it takes is 0), with a wide safety margin.
- **L9-L9** [Javadoc] → `private final ImprovedNoise[] levels`
  > By octave slot; null where the amplitude is zero.
- **L56-L56** [Javadoc] → `public static OctaveNoise create(Xoroshiro random, int firstOctave, double[] amplitudes)`
  > PerlinNoise.create(random, firstOctave, amplitudes): each octave seeded by name.
- **L68-L71** [Javadoc] → `public static OctaveNoise create(LegacyRandom random, int firstOctave, double[] amplitudes)`
  > PerlinNoise.create over a LegacyRandomSource: its positional factory is seeded by one nextLong, each octave
  > by ("octave_" + octave).hashCode() ^ that seed.
- **L83-L83** [Javadoc] → `public static OctaveNoise createLegacy(Xoroshiro random, int firstOctave)`
  > PerlinNoise.createLegacyForBlendedNoise(random, firstOctave..0): octaves drawn in sequence, highest first.
- **L118-L118** [Javadoc] → `public ImprovedNoise octave(int fromTop)`
  > PerlinNoise.getOctaveNoise: octaves counted from the highest frequency down.

### `OverworldNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/OverworldNoise.java`

- **L11-L11** [Javadoc] → `public final Xoroshiro.Positional positional`
  > The world's root positional random (XOROSHIRO seeded with the world seed, forked), shared by surface rules.
- **L69-L69** [Javadoc] → `private static final double Y_FROM`
  > DimensionType.MIN_Y * 2 and MAX_Y * 2: the range of the "y" density function.
- **L73-L73** [Javadoc] → `public final int editions`
  > The newer versions' additions the world has ({@link Editions}): only the aquifers read it here.
- **L75-L75** [Javadoc] → `public final int preset`
  > The vanilla noise settings preset ({@link Presets}).
- **L77-L77** [Javadoc] → `private final double topSlideOffset`
  > The top slide's offset in cells (NoiseSlider(-0.078125, 2, 8), amplified 0).
- **L79-L79** [Javadoc] → `private final double bottomSlideTarget`
  > The bottom slide's target (NoiseSlider(0.1171875, 3, 0), amplified 0.4).
- **L170-L170** [Javadoc] → `static double yFunction(int y)`
  > The "y" density function: nominally y itself, through a clamped lerp.
- **L189-L192** [Javadoc] → `public void column(int x, int z, double[] out, int at, float[] point)`
  > Fills out with the column values at block x, z: shiftX, shiftZ, continents, erosion, ridges, offset, factor,
  > jaggedness (COL_* indexes). point is a scratch float[4].
- **L244-L249** [Javadoc] → `public void blend(double[] col, int at, double alpha, double blendOffset)`
  > The column values with 1.18's blending (Blender.blendOffsetAndFactor's alpha and offset, the BlendAlpha and
  > BlendOffset of the offset, factor and jaggedness splines): DensityFunctions.lerp(alpha, blend, spline) in
  > 1.18.2 is blend * (alpha * -1 + 1) + spline * alpha; 1.19's lerp with a constant blend is
  > alpha * (spline - blend) + blend. With alpha 1 and offset 0 this is what {@link #column} wrote.
- **L273-L273** [Javadoc] → `public static final int COL_SPLINE_OFFSET`
  > The splines before blending (1.18.2: clamped; 1.19: the offset with its -0.50375 added).
- **L279-L279** [Javadoc] → `public static double depth(int y, double offset)`
  > overworld/depth: the height gradient plus the offset spline.
- **L284-L284** [Javadoc] → `public static double initialDensity(int y, double offset, double factor)`
  > initial_density_without_jaggedness.
- **L291-L291** [Javadoc] → `public static int preliminarySurfaceLevel(double offset, double factor)`
  > NoiseRouterData.computePreliminarySurfaceLevelScanning for a column's offset and factor (Normal's slides).
- **L296-L296** [Javadoc] → `public int preliminarySurface(double offset, double factor)`
  > The same with this world's preset's slides.
- **L314-L314** [Javadoc] → `public static double slide(double v, int y)`
  > NoiseRouterData.applySlide with the overworld's sliders (Normal's).
- **L319-L319** [Javadoc] → `public double slidePreset(double v, int y)`
  > NoiseRouterData.applySlide with this world's preset's sliders.
- **L324-L327** [Javadoc] → `private static double slide(double v, int y, double topOffset, double bottomTarget)`
  > NoiseSlider.applySlide for the top (target -0.078125, size 2, offset topOffset cells) and the bottom (target
  > bottomTarget, size 3, offset 0), in cells of 8 blocks from y -64 (48 cells).
- **L336-L336** [Javadoc] → `public double slopedCheese(int x, int y, int z, double offset, double factor, double jaggedness)`
  > overworld/sloped_cheese.
- **L374-L374** [Javadoc] → `public double roughness(int x, int y, int z)`
  > overworld/caves/spaghetti_roughness_function.
- **L384-L384** [Javadoc] → `public double entrances(int x, int y, int z, double roughness)`
  > overworld/caves/entrances, given the roughness there.
- **L397-L397** [Javadoc] → `double entrances(int x, int y, int z, double roughness, double closeEntrance, double closeSpaghetti)`
  > entrances with closeEntrance added to the cave entrance half and closeSpaghetti to the spaghetti 3D half.
- **L410-L410** [Javadoc] → `public double spaghetti2d(int x, int y, int z)`
  > overworld/caves/spaghetti_2d.
- **L425-L425** [Javadoc] → `public double pillars(int x, int y, int z)`
  > overworld/caves/pillars.
- **L439-L439** [Javadoc] → `public double mainDensity(int x, int y, int z, double offset, double factor, double jaggedness)`
  > The function under the main interpolator: terrain and caves, slid at the world's top and bottom.
- **L444-L444** [Javadoc] → `public double jaggedMax()`
  > The largest value the jagged noise can take.
- **L449-L452** [Javadoc] → `public static double slopedCheeseWithoutNoise(int y, double offset, double factor, double jagUpperBound)`
  > Sloped cheese without its base 3D noise, with the jaggedness term replaced by the given upper bound:
  > nothing here samples noise, and the real value is at most this plus the base 3D noise.
- **L459-L459** [Javadoc] → `public double mainDensity(int x, int y, int z, double sloped)`
  > The same, from the sloped cheese already computed there.
- **L464-L467** [Javadoc] → `private static final double CLOSE`
  > How much a closed noise cave kind adds to its density term (docs/CAVE_WEIGHTS.md): every term it is added to
  > stays above -1, so +2 makes it stone.
- **L470-L473** [Javadoc] → `public double mainDensity(int x, int y, int z, double sloped, CaveSettings caves)`
  > mainDensity with the given cave settings: each noise cave kind's term gets CLOSE times how closed the kind is
  > at y. With vanilla settings nothing is added.
- **L501-L501** [Javadoc] → `static final int TERM_CHEESE`
  > caveTerms' outputs: see {@link #caveDensity}.
- **L508-L513** [Javadoc] → `void caveTerms(int x, int y, int z, CaveSettings caves, double[] out, int at)`
  > mainDensity's cave terms at a point, without the sloped cheese (LegacyCaves, docs/CAVE_OVERRIDE.md): the cheese
  > caves (d6 less its sloped term), min(entrances, spaghetti), the pillars, and entrances x 5. They are noise
  > only, so they can be interpolated between cell corners; {@link #caveDensity} then adds a sloped cheese per
  > block.
- **L535-L535** [Javadoc] → `static double caveDensity(double cheese, double tunnels, double pillars, double entrances5, double sloped, int y)`
  > mainDensity from caveTerms' (interpolated) terms and a sloped cheese: the same branches.
- **L556-L559** [Javadoc] → `public double noodleToggle(int x, int y, int z, CaveSettings caves)`
  > noodleToggle with the given cave settings: where noodles are closed the toggle is pulled under 0, which is how
  > vanilla turns them off outside y -60..320.
- **L597-L597** [Javadoc] → `public static double veinRidged(double a, double b)`
  > The vein "ridged" function from the two interpolated vein noises.
- **L606-L606** [Javadoc] → `public static double noodleDensity(double toggle, double thickness, double ridgeA, double ridgeB)`
  > The noodle cave density from its four interpolated inputs.
- **L614-L614** [Javadoc] → `public static double finalDensity(double main, double noodle)`
  > final_density from the interpolated main density and the noodle density.

### `PaleGarden`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/PaleGarden.java`

- **L17-L17** [Javadoc] → `static final int[][] LEAVES`
  > [distance 1..7][waterlogged 0, 1].
- **L24-L24** [Javadoc] → `static final int CREAKING_HEART_DORMANT`
  > 1.21.5's state names (SPRING): dormant.
- **L26-L26** [Javadoc] → `static final int NONE`
  > Wall sides of MossyCarpetBlock.
- **L31-L31** [Javadoc] → `static final int[] CARPET`
  > [bottom 0/1][north][east][south][west] (each NONE, LOW, TALL) as one index, see {@link #carpet}.
- **L78-L78** [Javadoc] → `static final int CARPET_BASE`
  > The default carpet: bottom, no sides.
- **L89-L89** [Javadoc] → `private static int side(int carpet, int dir)`
  > The carpet's side toward a horizontal Direction ordinal (north 2, south 3, west 4, east 5).
- **L123-L123** [Javadoc] → `private static final int[] HORIZONTAL`
  > Direction.Plane.HORIZONTAL's order: north, east, south, west.
- **L133-L133** [Javadoc] → `private final int heart`
  > The heart a creaking tree grows: 1.21.4's state, or 1.21.5's with SPRING.
- **L135-L135** [Javadoc] → `private final boolean spring`
  > 1.21.5 and later (Editions.SPRING).
- **L145-L145** [Javadoc] → `void begin(int cx, int cz)`
  > Before a chunk's decoration: WorldGenRegion's random, at the center chunk's world position.
- **L150-L150** [Javadoc] → `private boolean regionBoolean()`
  > XoroshiroRandomSource.nextBoolean.
- **L175-L175** [Javadoc] → `static boolean validTreePos(int code)`
  > TreeFeature.validTreePos: air or #replaceable_by_trees.
- **L196-L196** [Javadoc] → `static boolean log(int code)`
  > BlockTags.LOGS.
- **L203-L203** [Javadoc] → `private static boolean waterSource(int code)`
  > FluidState.isSourceOfType(WATER): a water source, a waterlogged block or a water plant.
- **L208-L208** [Javadoc] → `private static boolean bushSoil(int code)`
  > BushBlock.mayPlaceOn: #dirt (with the pale moss block) or farmland.
- **L213-L213** [Javadoc] → `private static boolean canAttachTo(Region level, int x, int y, int z, int dir)`
  > MultifaceBlock.canAttachTo(level, pos, dir): the neighbor's support or collision face toward pos is full.
- **L294-L294** [Javadoc] → `private int sizeAt(int h, int i)`
  > ThreeLayersFeatureSize(1, 1, 0, 1, 2).getSizeAtHeight.
- **L314-L314** [Javadoc] → `private void setDirtAt(int x, int y, int z)`
  > TrunkPlacer.setDirtAt: dirt unless #dirt already, grass and mycelium excepted (the trunk setter).
- **L328-L328** [Javadoc] → `private List<int[]> trunk(XoroRandom random, int h, int x, int y, int z)`
  > DarkOakTrunkPlacer.placeTrunk: attachments as {x, y, z, double trunk}.
- **L371-L371** [Javadoc] → `private void foliage(XoroRandom random, int x, int y, int z, boolean doubleTrunk)`
  > DarkOakFoliagePlacer.createFoliage with radius 0 and offset 0.
- **L397-L397** [Javadoc] → `private boolean skipSigned(int dx, int dy, int dz, int r, boolean doubleTrunk)`
  > DarkOakFoliagePlacer.shouldSkipLocationSigned (no draws).
- **L417-L417** [Javadoc] → `private void tryPlaceLeaf(int x, int y, int z)`
  > FoliagePlacer.tryPlaceLeaf: not over persistent leaves, a valid tree position, waterlogged in a water source.
- **L427-L427** [Javadoc] → `private void paleMoss(XoroRandom random, List<LushCaves.Pos> logList, List<LushCaves.Pos> leafList)`
  > PaleMossDecorator(0.15, 0.4, 0.8).
- **L463-L463** [Javadoc] → `private void creakingHeart(XoroRandom random, List<LushCaves.Pos> logList)`
  > CreakingHeartDecorator(1.0): a shuffled log with logs on all six sides becomes a natural, active heart.
- **L483-L483** [Javadoc] → `static <T> void shuffle(List<T> list, XoroRandom random)`
  > Util.shuffle(list, random).
- **L502-L502** [Javadoc] → `private static int optionalDistance(int code)`
  > LeavesBlock.getOptionalDistanceAt: a log 0, leaves their distance, anything else -1.
- **L516-L516** [Javadoc] → `private static int withDistance(int code, int d)`
  > The same leaves with another distance (pale oak's or 1.18.2's codes).
- **L526-L526** [Javadoc] → `static Trees.Shape updateLeaves(Region level, int[] box, HashSet<LushCaves.Pos> logs, HashSet<LushCaves.Pos> decorations)`
  > 1.20's TreeFeature.updateLeaves: a BFS from the logs inside the box only, buckets by distance.
- **L581-L581** [Javadoc] → `boolean mossPatch(Region level, XoroRandom random, int x, int y, int z)`
  > VegetationPatchFeature with ConfiguredFeature.place's ensureCanWrite already done by the caller.
- **L631-L631** [Javadoc] → `private boolean mossVegetation(Region level, XoroRandom random, int x, int y, int z)`
  > PALE_MOSS_VEGETATION: SimpleBlockFeature over pale moss carpet 25, short grass 25, tall grass 10.
- **L657-L660** [Javadoc] → `private void placeCarpet(Region level, int x, int y, int z)`
  > MossyCarpetBlock.placeAt(level, pos, level.getRandom(), 2). 1.21.5 and later (SPRING) update the carpet again
  > once its topper is in, so a side under a topper's side is tall.
- **L694-L694** [Javadoc] → `static int updatedState(Region level, int carpet, int x, int y, int z, boolean placing)`
  > MossyCarpetBlock.getUpdatedState.
- **L724-L724** [Javadoc] → `private boolean placeEyeblossom(Region level, XoroRandom random, int x, int y, int z)`
  > SimpleBlockFeature(closed eyeblossom, schedule tick): the bush test, then the block (the tick is 1.12's).
- **L735-L738** [Javadoc] → `static int updateShape(Region level, int state, int dir, int neighbor, int x, int y, int z)`
  > The pale garden blocks' updateShape, or -1 for any other block: MossyCarpetBlock (gone without support or
  > faces, its sides updated), HangingMossBlock (tip unless more moss hangs below), the eyeblossom (a bush).

### `PerlinSimplexNoise`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/PerlinSimplexNoise.java`

- **L25-L25** [Javadoc] → `double getValue(double x, double y)`
  > getValue(x, y, false).
- **L38-L38** [Javadoc] → `static final class SimplexNoise`
  > SimplexNoise, the 2D half.

### `Pipeline`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Pipeline.java`

- **L20-L20** [Javadoc] → `public static final int QUARTS`
  > BiomeSource.fillChunk's layout: 4 x 4 quart columns of 96 quarts.
- **L23-L23** [Javadoc] → `public static final class Proto`
  > One chunk on its way: blocks (ChunkFiller's layout), the worldgen and live heightmaps, the column biomes.
- **L27-L31** [Javadoc] → `public char[] blocks`
  > The blocks, or null while the chunk is packed ({@link Packed}: held, filled and not used for a while). A
  > chunk {@link #finish} hands back is unpacked; the array is never reused, so a copy of the reference stays
  > valid (packing drops the Proto's reference only).
- **L33-L33** [Javadoc] → `Packed packed`
  > The blocks per section while packed, else null.
- **L35-L35** [Javadoc] → `long lastUse`
  > {@code sequence} when this chunk's blocks were last used.
- **L37-L37** [Javadoc] → `public final int[] worldgen`
  > Region.worldgenHeights: OCEAN_FLOOR_WG, then WORLD_SURFACE_WG (512).
- **L39-L39** [Javadoc] → `public final int[] heights`
  > Region.primeHeightmaps, kept live by decoration (Region.HEIGHTMAPS * 256).
- **L41-L41** [Javadoc] → `public final byte[] surfaceBiomes`
  > The biome id at each column's top block after carving (x * 16 + z).
- **L43-L43** [Javadoc] → `public final byte[] quarts`
  > The chunk's stored (3D, quart) biomes, BiomeSource.fillChunk's layout.
- **L45-L45** [Javadoc] → `final Marks marks`
  > Ticks and post-processing marks decoration left in this chunk ({@link Marks}).
- **L47-L50** [Javadoc] → `public int[] updates`
  > Once finished: every position 1.18.2 updates when the chunk starts ticking ({@link Marks} entries), the
  > decoration's marks and the aquifer fluids' ({@link FluidMarks}).
- **L54-L54** [Javadoc] → `int changes`
  > Bumped by every decoration that writes into this chunk; {@code saved} is its value at the last store write.
- **L57-L57** [Javadoc] → `long lsn`
  > The number of the last journal record that changed this chunk ({@link Log}); 0 for none.
- **L59-L59** [Javadoc] → `Beardifier beard`
  > The structure pieces' terrain adaptation for the fill, or null.
- **L61-L61** [Javadoc] → `public Upgrade upgrade`
  > In an upgraded world: how this chunk is an old one or next to old ones ({@link Upgrade}), or null.
- **L76-L76** [Javadoc] → `public int get(int x, int y, int z)`
  > The code at chunk-local x, z and block y.
- **L84-L89** [Javadoc] → `static final class Packed`
  > A chunk's blocks packed per 16-high section, as 1.18's paletted containers keep them: one code for a section of
  > one block (most of them: the air above the surface, the deepslate below the caves), else the section's palette
  > and an index of ceil(log2 n) bits per block, entries not straddling longs. 14 to 19 KB a chunk against the
  > array's 192 KB. Lossless: unpacking gives back the same array.
- **L93-L93** [Javadoc] → `final long[][] data`
  > Per section: null for one code, else the indexes (entry i = column * 16 + y within the section).
- **L112-L114** [Javadoc] → `static Packed pack(char[] blocks, int[] slots, char[] scratch)`
  > Packs blocks. slots: a scratch table of 65536 zeros (left zeroed), the asking thread's.
- **L186-L186** [Javadoc] → `public interface BeardSource`
  > The structure pieces near a chunk, as a beardifier for its fill.
- **L188-L188** [Javadoc] → `Beardifier forChunk(int cx, int cz)`
  > Beardifier.forChunk for chunk cx, cz, or null for none. Called on the asking thread.
- **L192-L196** [Javadoc] → `public interface Store`
  > Where held chunks go when they are dropped or the world is saved, so that nothing decoration wrote is lost.
  > Called on the asking thread; {@link #save} may hand the bytes to a writer thread, as long as a later
  > {@link #load} of the same chunk sees them.
- **L198-L198** [Javadoc] → `byte[] load(int cx, int cz)`
  > What {@link #save} kept for this chunk ({@link Pipeline#decode} reads it), or null.
- **L203-L208** [Javadoc] → `void released(int cx, int cz, boolean hasEntry, boolean unsaved)`
  > The chunk settled and is dropped: nothing reads it again once the game has it on disk. hasEntry: this store
  > holds an entry for it (to forget once the game has the chunk); unsaved: decoration changed it since that
  > entry (or it has none), so until the game has the chunk on disk only the journal records since the last
  > world save can give it back.
- **L211-L214** [Javadoc] → `boolean finished(int cx, int cz)`
  > Whether the world already holds this chunk as finished (a chunk the generator made in an earlier run): it
  > was decorated then, and is never decorated again.
- **L218-L222** [Javadoc] → `public interface Log`
  > Where the journal records go ({@link Journal}). Called on the asking thread, inside {@link #finish}, before the
  > chunk is handed back; the record may be written later, as long as nothing that depends on it (the game's
  > write of the chunk, a store entry carrying its number) reaches the disk first.
- **L224-L224** [Javadoc] → `void append(int[] record, int size)`
  > The record's first size ints; they may be changed once this returns.
- **L228-L231** [Javadoc] → `public interface Upgrades`
  > An upgraded world (a 0-255 world given y -64..319, as 1.18 upgraded old worlds): which chunks are old ones and
  > which are near them. Called on the asking thread, when a chunk is first held.
- **L233-L237** [Javadoc] → `Upgrade forChunk(int cx, int cz, boolean blocks)`
  > The chunk's {@link Upgrade}, or null for a chunk that is neither old (still to upgrade) nor within 7 chunks
  > of an old one. blocks: false for a chunk restored from the store (filled already), which needs only to know
  > whether it is upgrading.
- **L241-L241** [Javadoc] → `static final class Task implements Runnable, Comparable<Task>`
  > The fill of one Proto, queued on the pool or run by the asking thread if no worker has started it.
- **L283-L283** [Javadoc] → `final class Kit`
  > One thread's terrain objects (every core class but OverworldNoise and Climate keeps per-thread caches).
- **L325-L330** [Javadoc] → `void produceUpgrade(Proto p, Upgrade up)`
  > produce in an upgraded world, in 1.18's status order: the biomes (blended, and for an old chunk the
  > retrogen's: its old biome but for lush and dripstone caves below 0), then the noise (blended), then for an
  > old chunk its old blocks from y 0 up and the bedrock rules, then the surface and the carvers (an old
  > chunk's only below y 0). Every column value is the blended one meanwhile.
- **L381-L381** [Javadoc] → `private Upgrades upgrades`
  > The upgraded world's chunks, or null for any other world.
- **L383-L383** [Javadoc] → `private volatile java.util.Map<Long, byte[]> biomeOverrides`
  > Per chunk, the stored biomes of the held chunks that have an {@link Upgrade} (read by every BiomeSource).
- **L387-L387** [Javadoc] → `public synchronized void setUpgrades(Upgrades upgrades)`
  > Marks the world as an upgraded one ({@link Upgrades}); before the first chunk is asked for.
- **L396-L396** [Javadoc] → `public synchronized boolean upgraded()`
  > Whether this world is an upgraded one.
- **L401-L401** [Javadoc] → `private void forget(long k)`
  > A held chunk is dropped: its biomes stop overriding.
- **L421-L421** [Javadoc] → `private final LinkedHashMap<Long, Proto> held`
  > Held chunks, least recently used first.
- **L424-L432** [Javadoc] → `static final long IDLE_MIN`
  > Held chunks whose blocks went unused for {@code idle} steps of {@code sequence} (one per finish and per
  > prefetch) are packed ({@link Packed}): the frontier around the explored area, which waits until the player
  > comes that way. The chunks decoration keeps coming back to stay unpacked. How soon that is depends on the view
  > distance (one lap of the spawn square's spiral, one row as the player walks), so the window learns it: a chunk
  > unpacked again within 8 windows of its last use widens it to that gap and a quarter, and it narrows by an
  > eighth every 128 steps, never below IDLE_MIN (the spawn square's laps widen it to a lap; walking brings it back
  > to about one row within a few rows).
- **L437-L437** [Javadoc] → `private static final long PACK_EVERY`
  > {@link #packIdle} runs every this many steps of {@code sequence}.
- **L442-L442** [Javadoc] → `public long packs`
  > Chunks packed and unpacked, for the benchmark and the log.
- **L446-L446** [Javadoc] → `private final LongSet gone`
  > Chunks dropped once settled: finished and decorated, as is everything within two of them.
- **L452-L452** [Javadoc] → `private long lsn`
  > The number of the last journal record written.
- **L454-L454** [Javadoc] → `private int[] record`
  > The record being built by {@link #finish}: ints, see {@link #journal}; the header first.
- **L458-L458** [Javadoc] → `private final List<Proto> touched`
  > The chunks the record being built changes.
- **L461-L461** [Javadoc] → `public final AtomicLong fillNanos`
  > Counters for the benchmark and the log.
- **L471-L471** [Javadoc] → `public long journalNanos`
  > Time spent handing journal records over ({@link Log}) on the asking thread, and how many.
- **L475-L479** [Javadoc] → `public Pipeline(long seed, int threads, int cap)`
  > @param seed the world seed
  > @param threads worker threads (0: fill on the asking thread only)
  > @param cap how many chunks to hold at most (each about 200 KB)
- **L484-L484** [Javadoc] → `/** The feature rules' version (`
  > Which chunks get their surface trees ({@link Decorator.TreeGate}); asked on the thread that calls {@link #finish}.
- **L485-L485** [Javadoc] → `public void rules(int version)`
  > The feature rules' version ({@link Decorator#rules}); before the first chunk is asked for.
- **L494-L494** [Javadoc] → `public List<String> modernTrees(Map<String, Decorator.ModernTrees> selectors)`
  > A newer version's tree selectors ({@link Decorator#modernTrees}); before the first chunk is asked for.
- **L499-L499** [Javadoc] → `public Pipeline(OverworldNoise noise, Climate climate, int threads, int cap)`
  > Over a world's noise and climate, shared with its biome provider (both are read only).
- **L538-L538** [Javadoc] → `public synchronized void setBeards(BeardSource beards)`
  > The structure pieces' terrain adaptation for every chunk asked for from now on.
- **L543-L543** [Javadoc] → `public synchronized void setStore(Store store)`
  > Where dropped and saved chunks go (see the class comment).
- **L548-L551** [Javadoc] → `public synchronized void setLog(Log log, long last)`
  > Journal every finish from now on ({@link Log}), numbering records after {@code last} (the highest record
  > number a held chunk in the store or a journal record may carry).
- **L557-L557** [Javadoc] → `public synchronized long lsn()`
  > The number of the last journal record written or replayed.
- **L562-L562** [Javadoc] → `public void shutdown()`
  > Stops the workers; queued fills are dropped. Call {@link #saveHeld} first to keep what decoration wrote.
- **L579-L579** [Javadoc] → `private Proto proto(int cx, int cz, long priority)`
  > The held chunk, queuing its fill (at this priority: lower first) if it is new.
- **L623-L623** [Javadoc] → `private Proto filled(Proto p)`
  > Waits for a chunk's fill, running it here if no worker has started it.
- **L656-L656** [Javadoc] → `private Proto use(Proto p)`
  > A filled chunk about to have its blocks read or written: unpacked, and marked used now.
- **L673-L673** [Javadoc] → `static final int QUIET_TICKS`
  > Game ticks without a chunk asked for after which every filled held chunk is packed.
- **L678-L683** [Javadoc] → `public synchronized void tick()`
  > Once per game tick (the server thread). The idle window counts chunks asked for, so with nothing generated
  > (players standing still after the spawn area loaded) it never moves: after {@link #QUIET_TICKS} ticks without a
  > chunk asked for, and every as many after, every filled held chunk is packed. Decoration unpacks the few it
  > needs when generation resumes.
- **L695-L695** [Javadoc] → `private void packIdle()`
  > Packs the filled held chunks whose blocks went unused for {@code idle} steps.
- **L708-L708** [Javadoc] → `private void pack(long before)`
  > Packs the filled held chunks last used before that step.
- **L721-L724** [Javadoc] → `public synchronized void prefetch(int cx, int cz, int radius)`
  > Queues the fills of the chunks within radius of cx, cz that are not held yet, nearest first, behind every
  > fill already asked for by {@link #finish}.
- **L742-L744** [Javadoc] → `public synchronized Proto finish(int cx, int cz)`
  > The finished chunk cx, cz: the 3x3 around it decorated. The returned blocks stay valid until the next call.
- **L796-L796** [Javadoc] → `public FluidMarks fluidMarks()`
  > The aquifer's fluid-update flag (the openings 1.12's population makes are checked against it).
- **L801-L801** [Javadoc] → `private int[] updates(Proto c)`
  > The finished chunk's updates: decoration's marks, then the aquifer fluids' that can move.
- **L812-L815** [Javadoc] → `private boolean settledAway(int cx, int cz)`
  > A chunk that is not held and settled already (dropped this run, or finished by an earlier run): it is never
  > decorated or read again, so it need not be filled.
- **L892-L897** [Javadoc] → `private void journal(Proto c, boolean newly)`
  > Hands the record of this finish to the journal ({@link Log}; {@link Journal} packs and writes it): its number
  > (two ints), the chunk finished, 1 if this finish finished it, glow lichen's direction order after it (six 3-bit
  > directions), the number of decorations, then each decoration's center x, z, op count and ops
  > ({@link Region#ops}). The chunks it changed carry its number.
- **L922-L930** [Javadoc] → `public synchronized int replay(List<byte[]> records)`
  > After a crash: puts back the held chunks as the journal's records (oldest first, as {@link Journal#read}
  > gives them) left them. Each record is applied to every chunk whose {@code lsn} (the store's entry, or 0 for a
  > chunk the noise gives) is older, as {@link #finish} made it: its writes and marks in order through the same
  > code, then the decorated and finished flags. Call before the first {@link #finish}; the chunks stay held (and
  > changed) for the next {@link #saveHeld}.
  >
  > @return how many records changed at least one chunk
- **L1010-L1010** [Javadoc] → `private Proto replayed(int cx, int cz, long n, long base)`
  > A chunk record n changes, filled; marked changed (and touched) if the record is newer than it.
- **L1020-L1025** [Javadoc] → `public synchronized int dropSettled(java.util.function.BiPredicate<Integer, Integer> durable)`
  > Drops the held chunks that settled and that the game has on disk ({@code durable}): after a {@link #replay},
  > the chunks the records brought back that nothing reads again.
  >
  > @return how many were dropped
- **L1045-L1045** [Javadoc] → `private void release(int cx, int cz)`
  > Drops the held chunks around cx, cz that nothing can read again.
- **L1067-L1067** [Javadoc] → `private boolean settled(int cx, int cz)`
  > Whether every chunk within decoration's read distance of cx, cz is decorated (so none reads it again).
- **L1082-L1082** [Javadoc] → `private void trim()`
  > Above the cap, drops the least recently used chunks that no fill is running for (into the store, if any).
- **L1107-L1112** [Javadoc] → `public synchronized int saveHeld()`
  > Writes every held chunk that decoration wrote into since it was last written to the store (chunks only
  > filled come back the same from the noise). Call when the world is saved.
  >
  > @return how many chunks were written
- **L1129-L1129** [Javadoc] → `public synchronized int held()`
  > How many chunks are held.
- **L1137-L1140** [Javadoc] → `private static final int FORMAT`
  > 3: the number of the last journal record that changed the chunk (a long) follows the flags; 2: the decoration
  > marks follow (a count, then the entries); 1: without them. All three are read.
- **L1144-L1144** [Javadoc] → `public static byte[] encode(Proto p)`
  > A held chunk as bytes, for a {@link Store}.
- **L1162-L1162** [Javadoc] → `public Proto decode(byte[] data)`
  > A chunk {@link #encode} wrote, filled and ready (null for bytes of another format).
- **L1200-L1203** [Javadoc] → `public static int[] lichenOrder()`
  > The order MultifaceBlock.DIRECTIONS is in: the one piece of decoration state that is not a chunk's (every
  > glow lichen spread in the JVM shuffles it). Saved beside the held chunks.
- **L1210-L1210** [Javadoc] → `public static void setLichenOrder(int[] order)`
  > Puts back an order {@link #lichenOrder} gave (a permutation of 0..5; anything else is ignored).

### `Presets`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Presets.java`

- **L14-L14** [Javadoc] → `public static String name(int preset)`
  > The preset's vanilla name ("normal", "large_biomes", "amplified").
- **L19-L19** [Javadoc] → `public static int byName(String name)`
  > The preset by vanilla name (case and "-"/"_" ignored; "large" and "largebiomes" too), or -1.

### `Region`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Region.java`

- **L7-L7** [Javadoc] → `public static final int WORLD_SURFACE`
  > Heightmap types, as indices into a chunk's heights array (type * 256 + x * 16 + z).
- **L14-L14** [Javadoc] → `public static final int READ`
  > Chunks held: (2 * READ + 1) squared, index (dx + READ) * SIDE + dz + READ.
- **L22-L22** [Javadoc] → `private final Marks[] marks`
  > Each chunk's tick and post-processing marks ({@link Marks}); null entries drop them.
- **L26-L29** [Javadoc] → `int rules`
  > The newest version whose changes to 1.18.2's own features apply ({@link Decorator#rules}): 118, 119, 120 or
  > 121. Set by the decorator for each chunk; the features read it.
- **L34-L34** [Javadoc] → `static final int OP_SET`
  > Recorded writes kinds ({@link #ops}): {@link #set}, {@link #setRaw}, {@link #mark}.
- **L38-L42** [Javadoc] → `int[] ops`
  > With {@link #recording}, every write and mark as two ints, in order: kind &lt;&lt; 30 | chunk index &lt;&lt; 25 |
  > column (x * 16 + z) &lt;&lt; 17 | y + 64, then the code (or the mark entry). The decoration journal
  > ({@link Pipeline}) replays them onto the same chunks ({@link #apply}).
- **L46-L49** [Javadoc] → `int writeTop`
  > Writes at or above this y are dropped: 0 while an old chunk being upgraded is decorated (WorldGenRegion's
  > ensureCanWrite for a center that isUpgrading: only its new part, y -64..-1, in any of the 3x3 chunks).
- **L52-L56** [Javadoc] → `public void set(int cx, int cz, char[][] blocks9, int[][] oceanFloor9, int[][] heights9)`
  > Center chunk cx, cz; for the CHUNKS chunks (index (dx + READ) * SIDE + dz + READ) the blocks, the OCEAN_FLOOR_WG snapshot
  > (worldgenHeights' output) and the live heightmaps (primeHeightmaps' output, HEIGHTMAPS * 256 ints), all
  > kept by the caller from one decoration to the next.
- **L61-L61** [Javadoc] → `public void set(int cx, int cz, char[][] blocks9, int[][] oceanFloor9, int[][] heights9, Marks[] marks9)`
  > As {@link #set(int, int, char[][], int[][], int[][])}, with each chunk's marks (null: none kept).
- **L75-L79** [Javadoc] → `public static void worldgenHeights(char[] blocks, int[] out)`
  > The worldgen heightmaps of a chunk's blocks as they stand after carving, 512 ints: per column (x * 16 + z)
  > OCEAN_FLOOR_WG (one above the highest block that blocks motion, or -64), then from 256 on WORLD_SURFACE_WG
  > (one above the highest non-air block).
- **L102-L102** [Javadoc] → `public static void primeHeightmaps(char[] blocks, int[] out)`
  > Heightmap.primeHeightmaps for the four POST_FEATURES types: per type and column, one above the top match.
- **L119-L119** [Javadoc] → `static boolean matches(int type, int code)`
  > Heightmap.Types' predicates.
- **L143-L147** [Javadoc] → `public int get(int x, int y, int z)`
  > The block at x, y, z; air outside the world's height (vanilla: void air, which is air too). Cave air in a
  > section holding only air-like blocks reads as air: ProtoChunk.getBlockState answers AIR for any section whose
  > hasOnlyAir() (no block that is not air), so a lake's cave air above the ground there is plain air to features.
- **L160-L160** [Javadoc] → `public static boolean sectionOnlyAir(char[] blocks, int section)`
  > LevelChunkSection.hasOnlyAir: no block of the 16-high section is anything but air, cave air or void air.
- **L174-L174** [Javadoc] → `public static void readAsVanilla(char[] blocks)`
  > What ProtoChunk.getBlockState shows of a chunk: cave air in sections holding only air-like blocks as air.
- **L188-L188** [Javadoc] → `public void setRaw(int x, int y, int z, int code)`
  > A section write (BulkSectionAccess / LevelChunkSection.setBlockState): no heightmap moves.
- **L209-L209** [Javadoc] → `static void apply(int op, int value, char[] b, int[] h, Marks m)`
  > One recorded write ({@link #ops}: op, then value) onto the chunk it was made in, as it was made.
- **L226-L226** [Javadoc] → `static int opChunk(int op)`
  > The chunk index (dx + READ) * SIDE + dz + READ a recorded write ({@link #ops}) was made in.
- **L231-L234** [Javadoc] → `public boolean set(int x, int y, int z, int code)`
  > WorldGenRegion.setBlock: dropped outside the writable 3x3 (ensureCanWrite) or the world's height
  > (ProtoChunk.setBlockState), then Heightmap.update for the four POST_FEATURES heightmaps.
- **L248-L248** [Javadoc] → `private static void place(char[] b, int[] h, Marks m, int col, int y, int code)`
  > {@link #set} in one chunk's arrays, at column col (x * 16 + z).
- **L278-L282** [Javadoc] → `public void mark(int x, int y, int z, int kind)`
  > ChunkAccess.markPosForPostprocessing ({@link Marks#POST}) or WorldGenLevel.scheduleTick(pos, fluid, 0)
  > ({@link Marks#TICK}) on the chunk holding the position. Kept for the writable 3x3 (every mark 1.18.2's
  > overworld features make is at or next to a block they write; one that lands a chunk further out is dropped).
- **L298-L298** [Javadoc] → `public void markAbove(int x, int y, int z)`
  > Feature.markAboveForPostProcessing: up to two blocks above, stopping at the first air.
- **L308-L308** [Javadoc] → `public boolean canWrite(int x, int z)`
  > WorldGenRegion.ensureCanWrite: within one chunk of the center.
- **L313-L313** [Javadoc] → `public int oceanFloor(int x, int z)`
  > WorldGenRegion.getHeight(OCEAN_FLOOR_WG, x, z).
- **L318-L318** [Javadoc] → `public int worldSurfaceWg(int x, int z)`
  > WorldGenRegion.getHeight(WORLD_SURFACE_WG, x, z).
- **L323-L323** [Javadoc] → `public int height(int type, int x, int z)`
  > WorldGenRegion.getHeight(type, x, z) for WORLD_SURFACE, OCEAN_FLOOR, MOTION_BLOCKING(_NO_LEAVES).
- **L328-L328** [Javadoc] → `public int blockLight(int x, int y, int z)`
  > getBrightness(LightLayer.BLOCK, pos) during FEATURES: nothing lit yet.
- **L333-L333** [Javadoc] → `public int rawBrightness(int x, int y, int z, int amount)`
  > getRawBrightness(pos, amount) during FEATURES: max(block 0, sky 15 - amount).

### `RegionLayer`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/RegionLayer.java`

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

### `RegionTree`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/RegionTree.java`

- **L14-L14** [Javadoc] → `public int search(long[] target)`
  > The value of the closest leaf to a target (7 quantized values, offset 0), as a cold-start search finds it.
- **L19-L19** [Javadoc] → `public static final class Builder`
  > Leaves added one by one, then built into a tree.
- **L23-L23** [Javadoc] → `public void add(long[] min, long[] max, int value)`
  > A leaf: quantized bounds in Mojang's parameter order (offset last).

### `Rules`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Rules.java`

- **L12-L12** [Javadoc] → `public static String name(int rules)`
  > The Minecraft version whose code the rules are: "1.18.2", "1.19.2", "1.20.1" or "1.21.11".

### `SpawnSearch`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/SpawnSearch.java`

- **L31-L31** [Javadoc] → `public int[] find()`
  > The climate spawn position: {x, z} in blocks (vanilla's y is 0).
- **L63-L63** [Javadoc] → `long fitness(int x, int z)`
  > getSpawnPositionAndFitness: the distance penalty plus the best target's fitness, sampled at quart y 0.

### `Spline`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Spline.java`

- **L12-L12** [Javadoc] → `public abstract float apply(float[] point)`
  > point = {continents, erosion, ridges, weirdness}.
- **L23-L23** [Javadoc] → `public static Builder builder(int coordinate, int transform)`
  > A builder whose constant values go through a value transformer first (CubicSpline.Builder's).
- **L28-L28** [Javadoc] → `public static final int NO_TRANSFORM`
  > TerrainShaper's value transformers: none, and amplified's offset, factor and jaggedness.
- **L34-L34** [Javadoc] → `static float transform(int transform, float v)`
  > TerrainShaper.getAmplifiedOffset, getAmplifiedFactor, getAmplifiedJaggedness.

### `StructureTables`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/StructureTables.java`

- **L7-L7** [Javadoc] → `static final int[][][] BIOMES`
  > Per structure set (Structures.SET_*), per structure in the set: its biome tag as biome ids (Biomes).
- **L66-L66** [Javadoc] → `static final int[][] WEIGHTS`
  > Per structure set, per structure: its weight in the set.
- **L84-L84** [Javadoc] → `static final int[] OCEAN_OR_RIVER`
  > Biomes of category OCEAN or RIVER (ocean monuments).
- **L87-L91** [Javadoc] → `static final int[][] START_POOLS`
  > Start pools' templates lists (weight-expanded, as getRandomTemplate draws from them), run-length encoded: per run
  > the count, then 0 for the empty element or 1, the ground level delta and for rotations NONE, CLOCKWISE_90,
  > CLOCKWISE_180, COUNTERCLOCKWISE_90 the bounding box at the origin: minX, maxX, minZ, maxZ.
- **L140-L144** [Javadoc] → `static final int[][] PORTALS`
  > Ruined portal templates (portal_1..10, giant_portal_1..3): per rotation (NONE, CLOCKWISE_90, CLOCKWISE_180,
  > COUNTERCLOCKWISE_90) and mirror (NONE, FRONT_BACK) the bounding box at the origin with its pivot: minX, maxX,
  > minZ, maxZ, y span.

### `Structures`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Structures.java`

- **L27-L27** [Javadoc] → `public static final String[][] STRUCTURE_NAMES`
  > Per set, its structures in the set's order (the index a start reports).
- **L57-L57** [Javadoc] → `private final boolean[][][] allowed`
  > [set][structure][biome]: the structure's biome tag.
- **L60-L60** [Javadoc] → `private final int[][] poolEntries`
  > Start pools expanded: per pool, per entry, the offset into the run table, or -1 for the empty element.
- **L137-L137** [Javadoc] → `public static int spacing(int set)`
  > The set's RandomSpreadStructurePlacement: spacing, separation, salt, triangular (strongholds: 0s).
- **L154-L154** [Javadoc] → `public long potentialChunk(int set, int cx, int cz)`
  > RandomSpreadStructurePlacement.getPotentialFeatureChunk: the candidate of the cell holding chunk cx, cz, packed.
- **L172-L172** [Javadoc] → `public boolean isFeatureChunk(int set, int cx, int cz)`
  > StructurePlacement.isFeatureChunk.
- **L186-L189** [Javadoc] → `public int startAt(int set, int cx, int cz)`
  > The structure of set that starts at chunk cx, cz (its index in STRUCTURE_NAMES[set]), or -1 if none: the
  > placement, then createStructures' choice among the set's structures.
- **L194-L197** [Javadoc] → `public List<int[]> starts(int set, int minCx, int minCz, int maxCx, int maxCz)`
  > Every start of set in chunks minCx..maxCx-1, minCz..maxCz-1: cx, cz, structure index per start, in the order
  > of the placement's cells (x outer, z inner). Strongholds: every ring position, whatever the area.
- **L228-L228** [Javadoc] → `private int choose(int set, int cx, int cz)`
  > createStructures at a feature chunk.
- **L312-L312** [Javadoc] → `private int firstOccupied(int x, int z, boolean oceanFloor)`
  > getFirstOccupiedHeight: getBaseHeight - 1.
- **L317-L317** [Javadoc] → `private boolean biomeOnTop(int x, int z, boolean oceanFloor, boolean[] tag)`
  > PieceGeneratorSupplier.Context.validBiomeOnTop at block x, z.
- **L323-L323** [Javadoc] → `private int lowestY(int cx, int cz, int dx, int dz)`
  > Context.getLowestY(dx, dz): the lowest of getCornerHeights(minX, dx, minZ, dz).
- **L334-L334** [Javadoc] → `private boolean allOceanOrRiver(int x, int y, int z, int r)`
  > BiomeSource.getBiomesWithin: every biome in the quart box around x, y, z is ocean or river.
- **L354-L354** [Javadoc] → `private boolean outpostLocation(int cx, int cz)`
  > PillagerOutpostFeature.checkLocation.
- **L375-L378** [Javadoc] → `private boolean jigsaw(int pool, int cx, int cz, boolean[] tag)`
  > JigsawPlacement.addPieces' start check: the start pool's random template and rotation at the chunk's
  > corner (y 0, the height from the heightmap), the biome at its box center on the surface.
- **L400-L400** [Javadoc] → `private boolean mansion(int cx, int cz, boolean[] tag)`
  > WoodlandMansionFeature.pieceGeneratorSupplier's checks.
- **L433-L433** [Javadoc] → `private boolean ruinedPortal(int type, int cx, int cz, boolean[] tag)`
  > RuinedPortalFeature.pieceGeneratorSupplier's checks for one portal type (the set's order).
- **L500-L500** [Javadoc] → `private int suitableY(LegacyRandom r, int placement, int top, int ySpan, int minX, int maxX, int minZ, int maxZ)`
  > RuinedPortalFeature.findSuitableY (not IN_NETHER).
- **L539-L539** [Javadoc] → `public int[] ringPositions()`
  > ChunkGenerator.generateRingPositions for the strongholds' rings: cx, cz pairs in ring order.
- **L579-L582** [Javadoc] → `private long findBiomeHorizontal(int x, int y, int z, int radius, boolean[] tag, Random random)`
  > BiomeSource.findBiomeHorizontal(x, y, z, radius, 1, tag, random, false): a random quart (reservoir draw) of
  > the square ring at the radius whose biome is in the tag; its block x, z packed, or Long.MIN_VALUE.

### `SurfaceBuilder`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/SurfaceBuilder.java`

- **L14-L14** [Javadoc] → `private static final int MUD`
  > 1.19's mud (SurfaceRuleData.MUD): the mangrove swamp's floor and the ground under it.
- **L16-L16** [Javadoc] → `private static final int SULFUR`
  > 26.2's sulfur and cinnabar (Game Drops Backport's): the sulfur caves' bands.
- **L46-L46** [Javadoc] → `private final ModernNoise smallPatchNoise`
  > 26.x's small_patch and sulfur_cave_gradient ({@link Editions#GAME_DROPS}), else null.
- **L49-L49** [Javadoc] → `private final ModernNoise iceGradientNoise`
  > 26.4's ice_cave_gradient ({@link Editions#DEEP_FREEZE}), else null.
- **L56-L56** [Javadoc] → `private final int[] heights`
  > WORLD_SURFACE_WG per column (x * 16 + z): one above the highest non-air block, or MIN_Y.
- **L84-L87** [Javadoc] → `private boolean sulfurColumn`
  > Whether the column's four zoom quart columns hold the sulfur caves or the ice caves at any height (else no block
  > asks for their bands).
- **L98-L98** [Javadoc] → `private boolean topMode`
  > In topMaterial (see there).
- **L145-L148** [Javadoc] → `Marks marks`
  > Where the fluids the surface rules place are marked for post-processing (SurfaceSystem's BlockColumn.setBlock
  > marks every fluid it sets: the swamps' water, the oceans' water over a hole), or null.
- **L151-L151** [Javadoc] → `void markFluid(int localX, int y, int localZ, int code)`
  > A fluid set by the surface rules (or topMaterial for a carver) at chunk-local x, z: marked.
- **L164-L164** [Javadoc] → `private void set(int y, int code)`
  > BlockColumn.setBlock: ProtoChunk.setBlockState and the WORLD_SURFACE_WG heightmap's update.
- **L194-L196** [Javadoc] → `public void build(int cx, int cz, char[] blocks)`
  > Builds the surface of chunk cx, cz in blocks (ChunkFiller's layout, index (x * 16 + z) * 384 + y + 64).
- **L235-L240** [Javadoc] → `public int topMaterial(int cx, int cz, char[] blocks, int x, int y, int z, boolean fluidAbove)`
  > SurfaceSystem.topMaterial (CarvingContext.topMaterial): the overworld rules at one block with stone depth
  > above and below 1 and the water height one above it when the carved block above is a fluid, else none. The
  > carvers ask it for dirt under a carved column that held grass or mycelium. Returns a block code, or -1 when
  > no rule applies (the dirt stays).
- **L281-L281** [Javadoc] → `private int unclampedBiome(int x, int y, int z)`
  > BiomeManager.getBiome straight from the biome source, for quart y below the world (topMaterial only).
- **L323-L323** [Javadoc] → `private void buildColumn(int top)`
  > SurfaceSystem.buildSurface's scan down one column.
- **L426-L430** [Javadoc] → `private int sulfurBand()`
  > 26.3's material rule overworld/underground's first line (Editions.GAME_DROPS): in the sulfur caves,
  > sulfur_cave_bands (cinnabar, sulfur, cinnabar up the 3D gradient); 26.4's second (Editions.DEEP_FREEZE): in the
  > ice caves, ice_cave_bands; else NONE (deepslate's gradient next).
- **L449-L452** [Javadoc] → `private int iceBand()`
  > 26.4's ice_cave_bands: calcite from -0.6 to -0.5 of the 3D ice_cave_gradient, packed ice to 0.2, calcite to 0.3,
  > packed ice to 0.5, calcite to 0.7, else NONE.
- **L470-L470** [Javadoc] → `private double smallPatch()`
  > small_patch at the column (26.3's noise_threshold, 2D).
- **L479-L479** [Javadoc] → `private boolean gradient(Xoroshiro.Positional p, int y, int trueAtAndBelow, int falseAtAndAbove)`
  > VerticalGradientConditionSource between trueAtAndBelow and falseAtAndAbove (exclusive here).
- **L502-L507** [Javadoc] → `private boolean onCeiling()`
  > ON_CEILING, stoneDepthBelow <= 1. Vanilla's stone depth below is y minus the bottom of the run of solid
  > (neither air nor fluid) blocks y is in, plus 1, found by scanning down from the run's top; it is 1 exactly
  > when the block under y is not solid. Nothing below y has been changed yet when y is ruled on, so asking that
  > block gives the same answer without the scan (no other rule reads the depth below).
- **L521-L521** [Javadoc] → `private boolean waterBlock(int offset)`
  > waterBlockCheck(offset, 0).
- **L526-L526** [Javadoc] → `private boolean waterStart()`
  > c8: waterStartCheck(-6, -1).
- **L543-L543** [Javadoc] → `private boolean surfaceNoiseAbove(double v)`
  > SurfaceRuleData.surfaceNoiseAbove.
- **L554-L554** [Javadoc] → `private boolean surfaceBands()`
  > c14, c15, c16: the three bands of the surface noise badlands use.
- **L619-L619** [Javadoc] → `private boolean deepUnderFloor(int range)`
  > stoneDepthCheck(0, true, range, FLOOR).
- **L625-L625** [Javadoc] → `private boolean steep()`
  > SurfaceRules.Context.SteepMaterialCondition.
- **L649-L653** [Javadoc] → `private int height(int c)`
  > WORLD_SURFACE_WG at a column. In topMaterial the carvers have changed the chunk since build, and vanilla's
  > heightmap follows every setBlockState exactly (it is always one above the highest non-air block), so the
  > column is scanned.
- **L667-L667** [Javadoc] → `private int grass()`
  > grass: c7 ? grass : dirt.
- **L680-L680** [Javadoc] → `private int surface()`
  > The part of SurfaceRuleData.overworldLike under abovePreliminarySurface (surfacerules$rulesource8).
- **L764-L764** [Javadoc] → `private int stonyRule(int b)`
  > surfacerules$rulesource3: stony peaks and shore, windswept hills, sand by beaches and deserts.
- **L794-L794** [Javadoc] → `private int floorRule(int b)`
  > surfacerules$rulesource7: the floor at or above water. Never null (it ends in grass).
- **L889-L889** [Javadoc] → `private int underFloorRule(int b)`
  > surfacerules$rulesource6: under the floor, above the water start. Never null (it ends in dirt).
- **L949-L949** [Javadoc] → `private int surfaceDepth(int x, int z)`
  > SurfaceSystem.getSurfaceDepth.
- **L955-L955** [Javadoc] → `private int minSurfaceLevel()`
  > SurfaceRules.Context.getMinSurfaceLevel.
- **L1081-L1081** [Javadoc] → `static long obfuscateSeed(long seed)`
  > BiomeManager.obfuscateSeed: Hashing.sha256().hashLong(seed).asLong().
- **L1100-L1100** [Javadoc] → `private int slot00`
  > The 4 quart columns the zoom can pick from for the current block column: (l, j1) (l+1, j1) (l, j1+1) (l+1, j1+1).
- **L1127-L1127** [Javadoc] → `int zoomedBiome(int x, int y, int z)`
  > BiomeManager.getBiome at a block, over stored biomes (quart y clamped).

### `SurfaceFeatures`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/SurfaceFeatures.java`

- **L9-L9** [Javadoc] → `final class SurfaceFeatures`
  > Surface features as 1.18.2 places them: icebergs, forest rock, ice spikes and patches, the desert well, blue ice, freeze_top_layer.
- **L44-L49** [Javadoc] → `static final class FreezeTopLayer implements Feature`
  > SnowAndFreezeFeature over the chunk's 16x16 columns at MOTION_BLOCKING: ice where Biome.shouldFreeze (still
  > water source, not warm enough to rain at that block, block light below 10, which it always is while
  > decorating), then a snow layer where Biome.shouldSnow (air, and SnowLayerBlock.canSurvive on the block below,
  > after the ice), and the block below snowy if it has the property. The biome is the zoomed one at the top block.
- **L85-L85** [Javadoc] → `private static boolean snowSurvives(int below)`
  > SnowLayerBlock.canSurvive on the block below (outside the world: void air).
- **L104-L104** [Javadoc] → `static final class Iceberg implements Feature`
  > IcebergFeature at sea level, with its config state (packed or blue ice).
- **L502-L502** [Javadoc] → `static final int SUSPICIOUS_SAND`
  > Trails &amp; Tales Backport's suspicious sand (1.20), the desert well's archaeology; plain sand without it.
- **L561-L565** [Javadoc] → `private boolean place120(Region level, XoroRandom random, int x, int y, int z)`
  > 1.20.1's DesertWellFeature: the basin a block deeper, sand under the water cross, and two suspicious sand
  > with the desert well table (one under a random block of the cross, one under that): two Util.getRandom draws
  > of the feature random. The table and seed go on in ModernGenerator.specials.

### `TerrainShaper`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/TerrainShaper.java`

- **L44-L44** [Javadoc] → `public float offsetSpline(float[] point)`
  > The offset spline alone (1.19 adds the global offset in double: NoiseRouterData's add(constant, spline)).

### `Trees`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Trees.java`

- **L24-L24** [Javadoc] → `static final int CHERRY`
  > 1.20 (Editions.CHERRY) and 1.19 (Editions.WILD).
- **L27-L27** [Javadoc] → `static final int[][] LOG`
  > log[wood][axis x, y, z].
- **L29-L29** [Javadoc] → `static final String[] LEAF_TYPES`
  > The leaves: the woods, then azalea and flowering azalea.
- **L36-L36** [Javadoc] → `static final int[][] LEAVES`
  > leaves[type][distance 1..7] (persistent=false).
- **L38-L38** [Javadoc] → `static final int[][] LEAVES_WET`
  > 1.19's waterlogged leaves[type][distance 1..7] (every leaves block got the property in 1.19).
- **L41-L41** [Javadoc] → `static final int MANGROVE_ROOTS`
  > 1.19's mangrove roots (dry, waterlogged), muddy mangrove roots, hanging propagules by age.
- **L54-L54** [Javadoc] → `static final int[][] COCOA`
  > cocoa[age][facing as Direction ordinal 2..5].
- **L56-L56** [Javadoc] → `static final int[] BROWN_MUSHROOM_BLOCK`
  > Huge mushroom blocks by face mask (bit = Direction ordinal: down, up, north, south, west, east).
- **L60-L60** [Javadoc] → `private static int[] leafDistance`
  > Per code: the leaf distance (1..7) or 0; and the code with another distance.
- **L229-L236** [Javadoc] → `private static Tree mangrove(boolean tall)`
  > 1.19.2's TreeFeatures.MANGROVE and TALL_MANGROVE: UpwardsBranchingTrunkPlacer(2, 1, 4 / 4, 1, 9, extra branch
  > steps 1-4 / 1-6, 0.5, extra branch length 0-1, mangrove_logs_can_grow_through), RandomSpreadFoliagePlacer(3, 0,
  > 2, 70), MangroveRootPlacer(trunk offset 1-3 / 3-7, mangrove roots, moss carpet above 0.5, mangrove root placement
  > (mangrove_roots_can_grow_through, muddy roots in mud and muddy roots, width 8, length 15, skew 0.2)),
  > TwoLayersFeatureSize(2 / 3, 0, 2); decorators LeaveVineDecorator(0.125), AttachedToLeavesDecorator(0.14, 1, 0,
  > hanging propagule of age 0-4, 2, down), BeehiveDecorator(0.01); ignoring vines.
- **L251-L251** [Javadoc] → `static boolean propaguleSurvives(Region level, int x, int y, int z)`
  > BlockPredicate.wouldSurvive(mangrove propagule): BushBlock.mayPlaceOn (dirt tag, farmland) or clay below.
- **L257-L257** [Javadoc] → `/** * A tree another mod grows its own version of: the decorator's gate is asked first (`
  > mangrove_checked / tall_mangrove_checked: wouldSurvive(propagule), then the tree.
- **L258-L261** [Javadoc] → `static final class Handed implements Feature`
  > A tree another mod grows its own version of: the decorator's gate is asked first ({@link Decorator.TreeGate#hand})
  > and, when it takes the tree, the 1.18 one is not placed (its own draws are not made).
- **L295-L299** [Javadoc] → `private static Tree cherry(float bees)`
  > 1.20.1's TreeFeatures.cherry(): CherryTrunkPlacer(7, 1, 0, branch count 1-3 by weight, branch length 2-4, branch
  > start -4 to -3 from the top, branch end -1 to 0), CherryFoliagePlacer(4, 0, 5, 0.25, 0.5, 1/6, 1/3),
  > TwoLayersFeatureSize(1, 0, 2), ignoring vines; with a BeehiveDecorator of {@code bees} (negative: none).
- **L311-L311** [Javadoc] → `private static Tree fancyOak(float bees)`
  > createFancyOak: FancyTrunkPlacer(3, 11, 0), FancyFoliagePlacer(2, 4, 4), TwoLayers(0, 0, 0, min clipped 4).
- **L317-L317** [Javadoc] → `private static Feature inline(Feature f)`
  > PlacementUtils.inlinePlaced: no modifiers, then the feature (ensureCanWrite first).
- **L322-L322** [Javadoc] → `static boolean saplingSurvives(Region level, int x, int y, int z)`
  > BlockPredicate.wouldSurvive(sapling): BushBlock.mayPlaceOn the block below (dirt tag or farmland).
- **L328-L328** [Javadoc] → `static final class Checked implements Feature`
  > A *_checked placed tree: BlockPredicateFilter(wouldSurvive(sapling)), then the tree (ensureCanWrite first).
- **L342-L345** [Javadoc] → `static final class OnSnow implements Feature`
  > TreePlacements' SNOW_TREE_FILTER_DECORATOR: EnvironmentScanPlacement up (at most 8) to a block that is not powder
  > snow, then snow block or powder snow below.
- **L385-L389** [Javadoc] → `static Feature modern(Feature feature, Decorator.ModernTrees spec)`
  > A tree feature with a newer selector's entries ({@link Decorator#modernTrees}): 1.18.2's entries where the newer
  > one keeps them (same order and chances), fallen trees as requests, and the trees wrapped for their leaf litter.
  > Null when the newer entries do not match 1.18.2's.
- **L425-L428** [Javadoc] → `static final class FallenRequest implements Feature`
  > A fallen tree's placed feature, filtered by its sapling's survival as the trees are: a {@link Marks#FALLEN}
  > request at the position, for the backport that places it in the world. Draws nothing.
- **L446-L446** [Javadoc] → `static final class Litter implements Feature`
  > A checked tree whose decorators drop leaf litter: a {@link Marks#LITTER} request at its foot once it stands.
- **L456-L456** [Javadoc] → `static Feature of(Feature f)`
  > The tree, wrapped if it is a checked tree (huge mushrooms are not).
- **L475-L475** [Javadoc] → `static final class Selector implements Feature`
  > RandomFeatureConfiguration (Feature.RANDOM_SELECTOR): the first entry whose chance passes, else the default.
- **L526-L526** [Javadoc] → `static boolean validTreePos(int code)`
  > TreeFeature.validTreePos: air, leaves, Material.REPLACEABLE_PLANT, or water.
- **L532-L532** [Javadoc] → `static boolean validTreePos119(int code)`
  > 1.19's TreeFeature.validTreePos: also Material.REPLACEABLE_WATER_PLANT (seagrass).
- **L541-L541** [Javadoc] → `static boolean mangroveLogsGrowThrough(int code)`
  > BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH (1.19.2).
- **L552-L552** [Javadoc] → `static boolean mangroveRootsGrowThrough(int code)`
  > BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH (1.19.2).
- **L563-L563** [Javadoc] → `static boolean isFree(int code)`
  > TreeFeature.isFree: validTreePos or BlockTags.LOGS.
- **L568-L568** [Javadoc] → `static boolean isLog(int code)`
  > BlockTags.LOGS (the nether stems, not the huge mushroom's).
- **L575-L579** [Javadoc] → `static boolean validTreePos121(int code)`
  > 1.21.11's validTreePos: air or #replaceable_by_trees, which since 1.21.5 also holds the small flowers and
  > 1.21's new plants. (1.20.1's tag holds exactly 1.19.2's REPLACEABLE_PLANT blocks, water, seagrass and leaves:
  > {@link #validTreePos119}.)
- **L596-L596** [Javadoc] → `static boolean dirtNotGrass(int code)`
  > TrunkPlacer.isDirt: the dirt tag but not grass or mycelium.
- **L620-L620** [Javadoc] → `static final int CHERRY_TRUNK`
  > 1.20's CherryTrunkPlacer and CherryFoliagePlacer.
- **L622-L622** [Javadoc] → `static final int UPWARDS_BRANCHING`
  > 1.19's UpwardsBranchingTrunkPlacer (the mangroves').
- **L631-L631** [Javadoc] → `static final int D_LEAVE_VINE_119`
  > 1.19's LeaveVineDecorator (nextFloat against its probability; 1.18's draws nextInt(4)).
- **L633-L633** [Javadoc] → `static final int D_PROPAGULE`
  > 1.19's AttachedToLeavesDecorator with the mangroves' hanging propagules.
- **L635-L635** [Javadoc] → `static final int D_BEEHIVE`
  > The beehive at this place in the list (else it runs first: every 1.18 tree with one has no other).
- **L638-L638** [Javadoc] → `private static final int EAST`
  > VineBlock.EAST, WEST, SOUTH, NORTH (Direction ordinals).
- **L644-L644** [Javadoc] → `static boolean airOrLeaves(int code)`
  > TreeFeature.isAirOrLeaves.
- **L649-L649** [Javadoc] → `static final java.util.Map<Integer, int[]> LOG_BY_STATE`
  > Per y-axis log code: the wood's x, y, z axis codes.
- **L662-L662** [Javadoc] → `final float beehive`
  > BeehiveDecorator probability, or negative for none.
- **L671-L671** [Javadoc] → `final int blobHeight`
  > BlobFoliagePlacer height.
- **L673-L673** [Javadoc] → `final IntP foliageInt`
  > Spruce: trunk height; pine: height.
- **L678-L678** [Javadoc] → `int minClipped`
  > FeatureSize.minClippedHeight, or -1.
- **L686-L686** [Javadoc] → `int[] three`
  > ThreeLayersFeatureSize(limit, upperLimit, lowerSize, middleSize, upperSize), or null for two layers.
- **L692-L692** [Javadoc] → `boolean azaleaLeaves`
  > azalea_tree's leaves: WeightedStateProvider(azalea leaves 3, flowering azalea leaves 1).
- **L694-L694** [Javadoc] → `int minRules`
  > The oldest version whose TreeFeature this tree runs (Rules): the mangroves 1.19's, the cherries 1.20's.
- **L696-L696** [Javadoc] → `private int r`
  > While placing: the rules it runs, the newer of the world's and its own.
- **L698-L698** [Javadoc] → `int spreadAttempts`
  > RandomSpreadFoliagePlacer's leaf placement attempts.
- **L700-L700** [Javadoc] → `IntP branchSteps`
  > UpwardsBranchingTrunkPlacer: extra branch steps, branch per log chance, extra branch length.
- **L704-L704** [Javadoc] → `IntP rootOffset`
  > MangroveRootPlacer's trunk offset, or null for no root placer.
- **L706-L706** [Javadoc] → `float leaveVineChance`
  > LeaveVineDecorator's probability (1.19's D_LEAVE_VINE_119).
- **L724-L724** [Javadoc] → `Tree azalea()`
  > azalea_tree: rooted dirt, forced, and the weighted azalea leaves.
- **L732-L732** [Javadoc] → `private int sizeAt(int h, int y)`
  > FeatureSize.getSizeAtHeight.
- **L743-L743** [Javadoc] → `private int leafState(XoroRandom random)`
  > The foliage provider's state (draws only for the weighted azalea leaves).
- **L782-L782** [Javadoc] → `private boolean valid(int code)`
  > TreeFeature.validTreePos by the rules the tree runs.
- **L787-L787** [Javadoc] → `private boolean free(int code)`
  > TrunkPlacer.isFree (1.18.2's TreeFeature.isFree): validTreePos or BlockTags.LOGS.
- **L792-L796** [Javadoc] → `private boolean leaf(XoroRandom random, int x, int y, int z)`
  > FoliagePlacer.tryPlaceLeaf: at a valid position the foliage provider's state; from 1.19 on waterlogged where
  > the position holds source water (every leaves block has the property since 1.19). 1.21 also leaves
  > persistent leaves alone; the generator never has any.
- **L1159-L1159** [Javadoc] → `private boolean canPlaceRoot(int code)`
  > MangroveRootPlacer.canPlaceRoot: TreeFeature.validTreePos or mangrove_roots_can_grow_through.
- **L1164-L1164** [Javadoc] → `private boolean mangroveRoots(XoroRandom random, int x, int y, int z, int oy)`
  > MangroveRootPlacer.placeRoots, from the feature's position x, y, z to the trunk origin y oy.
- **L1228-L1228** [Javadoc] → `private void placeRoot(XoroRandom random, int x, int y, int z)`
  > MangroveRootPlacer.placeRoot: muddy roots in mud, else RootPlacer.placeRoot (roots, moss carpet above 0.5).
- **L1245-L1245** [Javadoc] → `private void leaveVines119(XoroRandom random, List<LushCaves.Pos> leafList)`
  > LeaveVineDecorator (1.19): nextFloat against the probability, each side of each leaf.
- **L1263-L1266** [Javadoc] → `private void hangingPropagules(XoroRandom random, List<LushCaves.Pos> leafList)`
  > AttachedToLeavesDecorator(0.14, 1, 0, propagule, 2, [down]): the leaves in Util.shuffledCopy's order; a leaf
  > with two air blocks below gets a hanging propagule under it, keeping 1 block around it free of others.
- **L1410-L1410** [Javadoc] → `private static final int[] HX`
  > Direction.Plane.HORIZONTAL (north, east, south, west) steps.
- **L1414-L1414** [Javadoc] → `private List<int[]> forkingTrunk(XoroRandom random, int h, int ox, int oy, int oz)`
  > Attachments as {x, y, z, radius offset}.
- **L1473-L1473** [Javadoc] → `private List<int[]> fancyTrunk(XoroRandom random, int h, int ox, int oy, int oz)`
  > Attachments as {x, y, z, branch base}.
- **L1739-L1739** [Javadoc] → `private static final int[] CLOCKWISE`
  > Direction.Plane.HORIZONTAL's clockwise turn: north east, east south, south west, west north.
- **L1742-L1742** [Javadoc] → `private void hangingLeavesRow(XoroRandom random, int ax, int ay, int az, int r, int dy, boolean doubleTrunk, float chance, float extensionChance)`
  > FoliagePlacer.placeLeavesRowWithHangingLeavesBelow (1.20.1).
- **L1768-L1768** [Javadoc] → `private boolean hangingExtension(XoroRandom random, float chance, int bx, int by, int bz, int x, int y, int z)`
  > FoliagePlacer.tryPlaceExtension: within 7 (Manhattan) of the row's centre below, by chance, a leaf.
- **L1808-L1808** [Javadoc] → `private void beehive(XoroRandom random, List<LushCaves.Pos> logs, List<LushCaves.Pos> leafList)`
  > BeehiveDecorator: worldgen facing south, spawn directions east, south, west.
- **L1855-L1855** [Javadoc] → `private void cocoa(XoroRandom random, List<LushCaves.Pos> logs)`
  > CocoaDecorator: the lowest three log layers, each side by 1/4, facing the log.
- **L1877-L1877** [Javadoc] → `private void trunkVines(XoroRandom random, List<LushCaves.Pos> logs)`
  > TrunkVineDecorator: per log, west, east, north, south by 2/3 each.
- **L1895-L1895** [Javadoc] → `private void leaveVines(XoroRandom random, List<LushCaves.Pos> leafList)`
  > LeaveVineDecorator: per leaf, west, east, north, south by 1/4 each, hanging down up to 4 more.
- **L1923-L1923** [Javadoc] → `private void alterGround(XoroRandom random, List<LushCaves.Pos> logs)`
  > AlterGroundDecorator(podzol) around the lowest log layer.
- **L1972-L1972** [Javadoc] → `private static final int[] HORIZONTAL`
  > Direction.Plane.HORIZONTAL: north, east, south, west, as Direction ordinals.
- **L2028-L2031** [Javadoc] → `private static boolean mushroomReplaces(Region level, int code)`
  > Where a huge mushroom puts a block: 1.21.11's AbstractHugeMushroomFeature.placeMushroomBlock, air or
  > #replaceable_by_mushrooms; before, anything that is not a full occluding cube.
- **L2188-L2188** [Javadoc] → `static final class Shape`
  > A DiscreteVoxelShape over a bounding box.
- **L2220-L2220** [Javadoc] → `void updateShapeAtEdge(Region level)`
  > DiscreteVoxelShape.forAllFaces with updateShapeAtEdge's consumer: z faces, then y, then x.
- **L2289-L2289** [Javadoc] → `static int updateShape(Region level, int state, int dir, int neighbor, int x, int y, int z)`
  > Block.updateShape(state, direction, neighbor) for the blocks trees can border (others keep their state).
- **L2388-L2388** [Javadoc] → `private static int vineUpdated(Region level, int mask, int x, int y, int z)`
  > VineBlock.getUpdatedState as a face mask.
- **L2410-L2410** [Javadoc] → `private static boolean snowSurvives(int below)`
  > SnowLayerBlock.canSurvive (snow below must be 8 layers; freeze_top_layer makes single layers only).
- **L2430-L2430** [Javadoc] → `static int wetLeaves(int code)`
  > A leaves code (any distance) waterlogged.
- **L2435-L2441** [Javadoc] → `static Shape updateLeaves120(Region level, int[] box, HashSet<LushCaves.Pos> logs, HashSet<LushCaves.Pos> decorations)`
  > 1.20's TreeFeature.updateLeaves: from the logs (level 0) outwards, only inside the box, every leaves block or
  > log it reaches queued at min(its distance, level + 1) (LeavesBlock.getOptionalDistanceAt: logs 0). A leaves
  > block can be queued at two levels before it is reached (by a neighbor of its own level met first); it then
  > takes the higher one, the last it is popped at. So the result follows HashSet&lt;BlockPos&gt;'s iteration
  > order, which java.util.HashSet over Pos (BlockPos's hash) reproduces.
- **L2492-L2492** [Javadoc] → `static Shape updateLeaves(Region level, int[] box, HashSet<LushCaves.Pos> logs, HashSet<LushCaves.Pos> decorations)`
  > TreeFeature.updateLeaves.

### `Upgrade`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Upgrade.java`

- **L7-L7** [Javadoc] → `public final boolean upgrading`
  > The old chunk gets its part below y 0 (BelowZeroRetrogen).
- **L9-L12** [Javadoc] → `public final boolean decorateAll`
  > The old chunk was never populated by 1.12 (TerrainPopulated false, 1.18's status before features): after its
  > part below 0 it is decorated as any chunk, at every height.
- **L14-L14** [Javadoc] → `public final Blending.Blender blender`
  > The old chunks within range, or null for none.
- **L16-L16** [Javadoc] → `public final Blending.CarveMask carveMask`
  > The carvers' filter around old chunks (this one, if upgrading, and its old neighbors), or null.
- **L18-L21** [Javadoc] → `char[] old`
  > The old chunk's blocks from y 0 to 255 as block codes, column (x * 16 + z) * 256 + y: what the 1.18 features
  > read there. Dropped once the chunk is filled.
- **L23-L23** [Javadoc] → `private final boolean[] holes`
  > Columns (x * 16 + z) with air at y 0 (BelowZeroRetrogen's missing bedrock).
- **L25-L25** [Javadoc] → `private final byte[] oldBiomes`
  > The old chunk's biome per column (x * 16 + z), 1.18 ids, -1 for one 1.18 has no counterpart of.
- **L39-L39** [Javadoc] → `void applyBiomes(int cx, int cz, byte[] quarts)`
  > The chunk's stored biomes after Blender.getBiomeResolver and, upgrading, BelowZeroRetrogen.getBiomeResolver.
- **L57-L61** [Javadoc] → `public static void retrogenBiomes(byte[] quarts, byte[] oldBiomes)`
  > BelowZeroRetrogen.getBiomeResolver over a chunk's stored biomes (BiomeSource.fillChunk's layout), from its old
  > biome per column (x * 16 + z, 1.18 ids, -1 for none: that column keeps the noise's): for a chunk whose fill ran
  > before its old blocks were known (a hybrid world's neighbor, {@code terrain.ModernGenerator}).
- **L86-L86** [Javadoc] → `void overlay(char[] blocks)`
  > The old blocks from y 0 up, back over whatever the fill or the surface put there.
- **L96-L96** [Javadoc] → `static void replaceOldBedrock(char[] blocks)`
  > BelowZeroRetrogen.replaceOldBedrock: bedrock at y 0..4 becomes deepslate.
- **L108-L108** [Javadoc] → `void applyBedrockMask(char[] blocks)`
  > BelowZeroRetrogen.applyBedrockMask: a column with a hole in the old bedrock is air below y 0.

### `Vegetation`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Vegetation.java`

- **L41-L41** [Javadoc] → `static final int[] KELP`
  > kelp[age], age 20..23 (KelpFeature's nextInt(4) + 20).
- **L43-L43** [Javadoc] → `static final int[] SEA_PICKLE`
  > sea_pickle[pickles=n,waterlogged=true], n 1..4.
- **L49-L49** [Javadoc] → `static final int[] TALL_GRASS`
  > The tall plants: [lower, upper].
- **L57-L57** [Javadoc] → `private static final String[] CORAL_TYPES`
  > Coral types in the tags' order: tube, brain, bubble, fire, horn.
- **L60-L60** [Javadoc] → `static final int[] CORALS`
  > BlockTags.CORALS in the tag's order: the five coral plants, then the five fans (waterlogged, the default).
- **L62-L62** [Javadoc] → `static final int[][] WALL_CORALS`
  > Wall fans [type][facing as Direction ordinal 2..5] (waterlogged).
- **L90-L90** [Javadoc] → `private static final int K_BUSH`
  > BushBlock with the default mayPlaceOn (dirt tag or farmland): flowers, grass, ferns, berries, saplings.
- **L108-L108** [Javadoc] → `private static final int K_AZALEA`
  > AzaleaBlock: clay or the bush's dirt / farmland.
- **L110-L110** [Javadoc] → `private static final int K_CARPET`
  > CarpetBlock: anything but air below.
- **L114-L114** [Javadoc] → `private static int[] otherHalf`
  > Per double plant half: the code of the other half.
- **L201-L201** [Javadoc] → `static boolean sourceWater(int code)`
  > A water source fluid state (Fluids.WATER, not flowing): water level 0, waterlogged blocks, water plants.
- **L210-L210** [Javadoc] → `static boolean canSurvive(Region level, int code, int x, int y, int z)`
  > BlockState.canSurvive at x, y, z for the plants (Forge's canSustainPlant); true for anything else.
- **L320-L323** [Javadoc] → `static int updateShape(Region level, int state, int dir, int neighbor, int x, int y, int z)`
  > Block.updateShape(state, direction, neighbor) for the plants (the new state, or the same code). Ticks they
  > schedule are not run during worldgen and do not matter here.
- **L481-L481** [Javadoc] → `static Feature grassJungle()`
  > patch_grass_jungle (also bamboo_vegetation's default).
- **L511-L511** [Javadoc] → `static Modifier noiseThreshold(double level, int below, int above)`
  > NoiseThresholdCountPlacement: Biome.BIOME_INFO_NOISE at x / 200, z / 200.
- **L522-L522** [Javadoc] → `static Modifier noiseBased(int ratio, double factor, double offset)`
  > NoiseBasedCountPlacement.
- **L533-L533** [Javadoc] → `static Modifier clampedCount(int min, int max, int lo, int hi)`
  > CountPlacement over ClampedInt(UniformInt(min, max), lo, hi).
- **L553-L553** [Javadoc] → `static final class Filtered implements Feature`
  > PlacementUtils.filtered / inlinePlaced with a BlockPredicateFilter: the test, then the feature (ensureCanWrite).
- **L569-L569** [Javadoc] → `static Feature onlyInAir(Feature f)`
  > PlacementUtils.onlyWhenEmpty: BlockPredicate.matchesBlock(AIR) (plain air only).
- **L574-L574** [Javadoc] → `static Feature patch(int tries, int xzSpread, int ySpread, Feature inner)`
  > RandomPatchFeature (also Feature.FLOWER and NO_BONEMEAL_FLOWER).
- **L592-L592** [Javadoc] → `static final class SimpleRandom implements Feature`
  > SimpleRandomSelectorFeature: nextInt(size), then that inline placed feature.
- **L615-L615** [Javadoc] → `static Feature weighted(int[] entries)`
  > WeightedStateProvider: (code, weight) pairs, nextInt(total).
- **L634-L634** [Javadoc] → `static final class SimpleBlock implements Feature`
  > SimpleBlockFeature: canSurvive, then a double plant (both halves, the upper in air only) or the block.
- **L667-L667** [Javadoc] → `private static int noiseState(int[] states, double noise)`
  > NoiseProvider.getRandomState(list, noise).
- **L673-L673** [Javadoc] → `static final class ForestFlowers implements StateProvider`
  > flower_flower_forest: NoiseProvider(2345, (0, [1]), 0.020833334, 11 flowers).
- **L685-L685** [Javadoc] → `static final class PlainFlowers implements StateProvider`
  > flower_plain: NoiseThresholdProvider(2345, (0, [1]), 0.005, -0.8, 1/3, dandelion, tulips, others).
- **L701-L701** [Javadoc] → `static final class MeadowFlowers implements StateProvider`
  > flower_meadow: DualNoiseProvider(variety 1..3, slow (-10, [1]) at 1.0, 2345, (-3, [1]) at 1.0, 8 plants).
- **L724-L724** [Javadoc] → `static final class BlockColumn implements Feature`
  > BlockColumnConfiguration.simple(BiasedToBottomInt(min, max), state): up, through plain air only.
- **L744-L744** [Javadoc] → `static final class CactusSpot implements Predicate`
  > patch_cactus's filter: air and the cactus would survive.
- **L752-L752** [Javadoc] → `static final class SugarCaneSpot implements Predicate`
  > patch_sugar_cane's filter: air, the cane would survive, and water (or flowing water) next to the block below.
- **L763-L763** [Javadoc] → `private static boolean waterFluid(int code)`
  > matchesFluids(WATER, FLOWING_WATER): the fluid state's type.
- **L910-L910** [Javadoc] → `private static final int[] HORIZONTAL`
  > Direction.Plane.HORIZONTAL: north, east, south, west, as Direction ordinals.
- **L973-L973** [Javadoc] → `private static void shuffle(int[] a, XoroRandom random)`
  > Collections.shuffle(list, random) over the first n of an int array.

### `XoroRandom`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/XoroRandom.java`

- **L41-L41** [Javadoc] → `public int next(int bits)`
  > WorldgenRandom.next.
- **L80-L85** [Javadoc] → `public double nextGaussian()`
  > java.util.Random.nextGaussian (WorldgenRandom does not override it): the polar method with StrictMath, its
  > second value kept for the next call. WorldgenRandom.setSeed does not call Random.setSeed, so the kept value
  > survives setFeatureSeed and setDecorationSeed; only a new WorldgenRandom (one per chunk's decoration) starts
  > without one: {@link #newRandom}.
- **L105-L105** [Javadoc] → `public void newRandom()`
  > As a freshly constructed WorldgenRandom: no kept Gaussian.
- **L110-L110** [Javadoc] → `public float normal(float mean, float deviation)`
  > Mth.normal.
- **L115-L115** [Javadoc] → `public int between(int min, int max)`
  > Mth.randomBetweenInclusive.
- **L120-L120** [Javadoc] → `public float between(float min, float max)`
  > Mth.randomBetween.
- **L125-L125** [Javadoc] → `public long setDecorationSeed(long worldSeed, int x, int z)`
  > WorldgenRandom.setDecorationSeed: returns the seed set.
- **L135-L135** [Javadoc] → `public void setFeatureSeed(long decorationSeed, int index, int step)`
  > WorldgenRandom.setFeatureSeed.

### `Xoroshiro`

`src/main/java/com/canoestudio/retrofuturelushcave/terrain/core/Xoroshiro.java`

- **L7-L7** [Javadoc] → `public final class Xoroshiro`
  > 1.18's Xoroshiro128++ random source and its positional factory, bit for bit.
- **L83-L83** [Javadoc] → `public static long positionSeed(int x, int y, int z)`
  > Mth.getSeed.

### `AutoUpgrade`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/AutoUpgrade.java`

- **L26-L26** [Javadoc] → `private static volatile String notice`
  > The backup's full path, for the one chat notice after the upgrade (single player).
- **L33-L33** [Javadoc] → `public enum Result`
  > What {@link #run} did.
- **L35-L35** [Javadoc] → `UPGRADING, /** The setting is off. */ OFF, /** No chunks saved yet: nothing old to upgrade. */ NEW_WORLD, /** Already upgraded, marked or extended. */ ALREADY,`
  > Marked: the world switches now.
- **L37-L37** [Javadoc] → `OFF, /** No chunks saved yet: nothing old to upgrade. */ NEW_WORLD, /** Already upgraded, marked or extended. */ ALREADY, /** Its world type can't be upgraded. */ TYP`
  > The setting is off.
- **L39-L39** [Javadoc] → `NEW_WORLD, /** Already upgraded, marked or extended. */ ALREADY, /** Its world type can't be upgraded. */ TYPE, /** Extended height is off or refused in this game. */`
  > No chunks saved yet: nothing old to upgrade.
- **L41-L41** [Javadoc] → `ALREADY, /** Its world type can't be upgraded. */ TYPE, /** Extended height is off or refused in this game. */ REFUSED, /** The backup (or the mark) could not be written. */`
  > Already upgraded, marked or extended.
- **L43-L43** [Javadoc] → `TYPE, /** Extended height is off or refused in this game. */ REFUSED, /** The backup (or the mark) could not be written. */ FAILED } /** * From`
  > Its world type can't be upgraded.
- **L45-L45** [Javadoc] → `REFUSED, /** The backup (or the mark) could not be written. */ FAILED } /** * From`
  > Extended height is off or refused in this game.
- **L47-L47** [Javadoc] → `FAILED } /** * From`
  > The backup (or the mark) could not be written.
- **L51-L54** [Javadoc] → `public static Result run(File dir, WorldInfo info)`
  > From {@link WorldUpgrade#worldConstructed} for an overworld with no upgrade state: marks it for the switch when
  > {@code height.upgradeOldWorlds} is on and it can be upgraded.
- **L91-L94** [Javadoc] → `public static Result check(File dir, WorldInfo info)`
  > What {@link #run} would do, with nothing written: {@link Result#UPGRADING} when the world would be upgraded as it
  > opens. For the world list's warning ({@link LoadChanges}). Extended height being off counts as refused here.
- **L141-L141** [Javadoc] → `public static void heightOff(@Nullable File dir)`
  > Extended height is off or refused in this game: an old world the setting would upgrade says why it is not.
- **L151-L151** [Javadoc] → `public static void loggedIn(PlayerEvent.PlayerLoggedInEvent event)`
  > Single player: the first player in after an upgrade at load is told once, with the backup's path.
- **L171-L171** [Javadoc] → `public static String pendingNotice()`
  > For the self-test.

### `LoadChanges`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/LoadChanges.java`

- **L29-L29** [Javadoc] → `public interface Source`
  > One part of the mod that changes old worlds as they open.
- **L31-L34** [Javadoc] → `String change(File worldDir, WorldInfo info)`
  > A translation key for one plain line saying what changes in this world as it opens, or null when nothing
  > does. Must write nothing and be cheap: it runs from the world list (no server, no World) and at load.
- **L52-L52** [Javadoc] → `public static List<String> describe(File dir, WorldInfo info)`
  > The translation keys of what changes in this world as it opens; empty when nothing does. Writes nothing.
- **L71-L71** [Javadoc] → `public static boolean dontShow(File dir)`
  > Whether the player ticked "Don't show this again" for this world.
- **L86-L86** [Javadoc] → `public static String backup(File dir)`
  > The backup made for this world's changes, or null when none was made yet.
- **L93-L93** [Javadoc] → `public static File backupDir(File dir)`
  > Where this world's backup goes: {@code backups} beside {@code saves}, or beside a server's world folder.
- **L102-L102** [Javadoc] → `public static boolean backupFailed(File dir)`
  > Whether this world's backup failed at this load: nothing may change it then.
- **L107-L110** [Javadoc] → `public static void atLoad(File dir, WorldInfo info)`
  > The overworld at load (server thread, before anything changes it): says what changes and, the first time, zips the
  > whole world. On a dedicated server this log is the warning; in single player the world list showed it.
- **L146-L146** [Javadoc] → `static File zip(File dir, File into) throws IOException`
  > Zips the world folder (all but session.lock) as {@code <date>_<folder>.zip}, entries under the folder's name.

### `OldChunks`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/OldChunks.java`

- **L41-L41** [Javadoc] → `public static int stateId(IBlockState state)`
  > A block state as the sections store it: block id << 4 | meta.
- **L60-L60** [Javadoc] → `public static final class OldChunk`
  > One old chunk.
- **L64-L64** [Javadoc] → `final char[] ids`
  > State ids, (x * 16 + z) * 256 + y.
- **L66-L66** [Javadoc] → `final byte[] biomes`
  > 1.12 biome ids, z << 4 | x.
- **L68-L68** [Javadoc] → `public final boolean populated`
  > 1.12 populated it (TerrainPopulated).
- **L82-L82** [Javadoc] → `public char[] ids()`
  > The state ids from y 0 to 255, (x * 16 + z) * 256 + y. Not to be written.
- **L92-L92** [Javadoc] → `public boolean[] holes()`
  > BelowZeroRetrogen's missing bedrock: the columns (x * 16 + z) with air at y 0.
- **L101-L104** [Javadoc] → `public boolean eligible()`
  > ChunkHeightAndBiomeFix: an old chunk is upgraded below 0 only if it has bedrock somewhere at y 0 and is not
  > air all over y 0 (a chunk with no bedrock floor, of a flat or void world, stays as it is).
- **L134-L134** [Javadoc] → `private void findQueue()`
  > The chunk loader's queue of chunks waiting to be written (the provider exists only after the generator).
- **L153-L153** [Javadoc] → `public OldChunk get(int cx, int cz)`
  > The old chunk at cx, cz, or null if the world has no such chunk.
- **L173-L173** [Javadoc] → `public OldChunk refresh(Chunk chunk)`
  > A chunk as it loads (its blocks are what the world now holds).
- **L308-L308** [Javadoc] → `private static boolean surface(IBlockState state)`
  > BlendingData.SURFACE_BLOCKS, as 1.12 has them.
- **L324-L324** [Javadoc] → `private static boolean ground(IBlockState state)`
  > BlendingData.isGround.
- **L337-L337** [Javadoc] → `public static com.canoestudio.retrofuturelushcave.terrain.core.Blending.OldBlocks blocks(final OldChunk c)`
  > An old chunk's blocks for {@code Blending.Data}, biomes as 1.18 ids.
- **L363-L363** [Javadoc] → `private static final IBlockAccess EMPTY`
  > A world of nothing but air, for collision boxes.

### `StructureGuard`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/StructureGuard.java`

- **L16-L16** [Javadoc] → `public static volatile int emptied`
  > Starts emptied this session (for the self-test and the log).
- **L22-L22** [Javadoc] → `public static boolean patched()`
  > Whether the coremod patched MapGenStructure (else no world may be upgraded).
- **L43-L43** [Javadoc] → `public static StructureStart filter(StructureStart start, MapGenStructure gen)`
  > From MapGenStructure.recursiveGenerate, right after getStructureStart.

### `UpgradeCommand`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/UpgradeCommand.java`

- **L25-L25** [Javadoc] → `public static final String BACKUP`
  > Where level.dat is copied before the world is marked.
- **L114-L114** [Javadoc] → `private static String refusal(WorldServer overworld, File dir)`
  > Why this world can't be upgraded, or null.

### `WorldUpgrade`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/WorldUpgrade.java`

- **L38-L38** [Javadoc] → `private final Map<Long, long[]> old`
  > Per region (x << 32 | z): 1024 bits, chunk (x & 31) + (z & 31) * 32.
- **L44-L47** [Javadoc] → `private boolean hybrid`
  > Another mod's world type (RTG, OTG: {@code height.otherWorldTypes}) with y -64..319: its own generator makes every
  > chunk from y 0 up, so every chunk is old and gets 1.18's part below 0 as it is made or first loads.
- **L54-L54** [Javadoc] → `public static synchronized WorldUpgrade of(World world)`
  > The upgraded world's state, or null for a world that is not an upgraded one. Server side.
- **L77-L77** [Javadoc] → `public boolean isOld(int cx, int cz)`
  > Whether the chunk existed when the world was upgraded (BlendingData's old noise).
- **L82-L85** [Javadoc] → `public boolean hybrid()`
  > Whether this world keeps another mod's generator (RTG, OTG) from y 0 up: every chunk gets 1.18's part below 0,
  > and that generator places its structures as before (no structure guard).
- **L90-L90** [Javadoc] → `public static boolean hybridType(@Nullable WorldType type)`
  > Whether new worlds of this type get y -64..319 under their own terrain ({@code height.otherWorldTypes}).
- **L103-L106** [Javadoc] → `public static void startHybrid(World world, File dir)`
  > A new world of a {@link #hybridType} (no region files yet), from {@code HeightHooks.worldConstructed}: it runs from
  > y -64 to 319 under its own terrain from the start.
- **L121-L121** [Javadoc] → `public boolean pending(int cx, int cz)`
  > Whether the chunk is an old one that has not had its part below y 0 yet.
- **L126-L126** [Javadoc] → `public void markDone(int cx, int cz)`
  > The chunk got its part below y 0 (or never will: no bedrock at y 0); saved with the world.
- **L142-L142** [Javadoc] → `public boolean oldWithin(int cx, int cz, int r)`
  > Whether any old chunk lies within r chunks of cx, cz.
- **L168-L171** [Javadoc] → `public static void worldConstructed(World world, File dir, WorldInfo info)`
  > From the end of the overworld's constructor ({@code HeightHooks.worldConstructed}), before its height is read:
  > a world marked by the command switches to y -64..319 now; an upgraded world gets its state.
- **L237-L242** [Javadoc] → `public static void convertedFullHeight(File dir)`
  > A world converted from Farmer's Future Delight ({@code upgrade.ffd.FfdConversion}), whose chunks are full height
  > already: it becomes an upgraded world whose every chunk is old and done. New chunks blend toward the old ones and
  > no new structure reaches into them, as after the command; none is given a part below 0. Before the overworld's
  > height is read (the same constructor call), so the switch below finds it upgraded.
- **L262-L262** [Javadoc] → `private static String refusalAtLoad(File dir, WorldInfo info)`
  > Why a marked world cannot switch now (the command checked the same when it was asked), or null.
- **L280-L284** [Javadoc] → `public static String refusal()`
  > Why no world can be upgraded in this game, or null: extended height must be on (no Cubic Chunks, Caves Not
  > Cliffs, Farmer's Future Delight, other Alfheim or Phosphor versions; see {@code docs/EXTENDED_HEIGHT.md}), and
  > the structure guard patched.
- **L316-L316** [Javadoc] → `private void scan(File regions)`
  > Every chunk in the region files: the region header's location table.
- **L356-L356** [Javadoc] → `public synchronized void save()`
  > From WorldEvent.Save and Unload: the upgraded chunks, when any changed.
- **L432-L432** [Javadoc] → `static boolean writeAtomic(File file, NBTTagCompound tag)`
  > Writes a temporary file and moves it over the old one, so a crash leaves one or the other whole.
- **L449-L449** [Javadoc] → `static boolean isPending(File dir)`
  > Whether the world is marked for the switch at its next load.
- **L455-L455** [Javadoc] → `static boolean markPending(File dir)`
  > Marks the world for the switch at its next load.
- **L463-L463** [Javadoc] → `static boolean cancel(File dir)`
  > Clears a pending request.
- **L469-L469** [Javadoc] → `static boolean extendedNow(World overworld)`
  > Whether the overworld is extended now (a Caves &amp; Cliffs world, or one upgraded earlier).

### `LoadWarningClient`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/client/LoadWarningClient.java`

- **L27-L27** [Javadoc] → `public static volatile int swapped`
  > For the client test: entries swapped so far.
- **L58-L58** [Javadoc] → `public static final class Entry extends GuiListWorldSelectionEntry`
  > A world list entry that asks first when this mod would change its world.
- **L82-L82** [Javadoc] → `public List<String> changes()`
  > What would change in this world as it opens (translation keys), and whether the screen comes up.

### `LoadWarningScreen`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/client/LoadWarningScreen.java`

- **L84-L84** [Javadoc] → `public void back()`
  > Back to the world list; nothing in the world is touched.
- **L89-L89** [Javadoc] → `public void proceed()`
  > Opens the world (the server backs it up first); keeps "don't show this again" in the world when ticked.
- **L97-L97** [Javadoc] → `public void setDontShow(boolean on)`
  > For the client test: ticks the box as a click would.

### `FfdConversion`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/ffd/FfdConversion.java`

- **L49-L49** [Javadoc] → `public static final String BACKUP_DIR`
  > Copies of the region and player files from before the conversion, at the same paths inside it.
- **L53-L53** [Javadoc] → `public static final String PARTIAL`
  > State of a conversion some files of which failed: they are in {@code Failed}, retried at the next start.
- **L55-L58** [Javadoc] → `public static final String FAIL_PROPERTY`
  > For tests: region (or player) files to fail on purpose, after their backup, as a comma-separated list of paths
  > inside the world ({@code region/r.0.0.mca}) or file names.
- **L66-L66** [Javadoc] → `private static volatile FfdConversion lazy`
  > The conversion of the open world while some of its region files are still not converted, or null.
- **L73-L73** [Javadoc] → `private final int[] blocks`
  > Old state (id << 4 | meta) to new, or -1 to keep.
- **L75-L75** [Javadoc] → `private final boolean[] dried`
  > Old states that are FFD's waterlogged form of another mod's block (vanilla's mostly), dried.
- **L78-L78** [Javadoc] → `private final Map<Integer, String> ffdIds`
  > Old FFD block id to its name, for the tile entity and block-name passes.
- **L98-L98** [Javadoc] → `final Map<String, String> failed`
  > Files (paths inside the world) that could not be converted, with why.
- **L100-L100** [Javadoc] → `private final List<String> notBackedUp`
  > Of those, the ones with no backup.
- **L103-L103** [Javadoc] → `private final Set<String> pending`
  > Not-yet-converted regions, {@code dim:rx:rz}, whose chunks are converted as they load.
- **L116-L116** [Javadoc] → `public static boolean possible()`
  > Whether this game can convert an FFD world: FFD is not installed, and this mod's extended height is on.
- **L125-L128** [Javadoc] → `public static void worldConstructed(World world, File dir, WorldInfo info)`
  > From {@code HeightHooks.worldConstructed}, the overworld on the server, before its height is read: converts
  > an FFD world that has not been converted yet, or retries the files an earlier conversion could not convert.
- **L242-L248** [Javadoc] → `private void wetVanilla(String name, int oldId)`
  > FFD keeps a waterlogged vanilla (or other mod's) block in a meta the block does not use: the wet form of its
  > i-th dry state (by meta) at its i-th unused meta ({@code WaterloggedBlockApi}: stairs, fences, walls, panes,
  > trapdoors, ladders, signs, chests, leaves, rails, slabs). 1.12 reads an unused meta as air, so a shipwreck's
  > stairs and chests would vanish: they become the dry block. Any other unused meta becomes the block's own reading
  > of it.
- **L330-L330** [Javadoc] → `private void convertRegionSafely(File f, boolean overworld)`
  > Converts one region file; a failure leaves it as it was and lists it for the next start.
- **L396-L396** [Javadoc] → `private static int savedChunks(File f) throws IOException`
  > How many chunks a region file's header lists.
- **L411-L414** [Javadoc] → `private void backup(File f) throws IOException`
  > Copies a file to {@value #BACKUP_DIR} at the same path, unless it is there already (a copy is made once, before
  > the file is first rewritten: a later start must not replace it with a converted file).
- **L432-L432** [Javadoc] → `private String rel(File f)`
  > A file's path inside the world, with forward slashes.
- **L452-L452** [Javadoc] → `private void retry(NBTTagList list)`
  > The files an earlier start could not convert (paths inside the world), once more.
- **L481-L481** [Javadoc] → `private void startLazy()`
  > After the state file listed failed files: their regions' chunks are converted as they load, this session.
- **L516-L516** [Javadoc] → `public static boolean lazyActive()`
  > Whether a chunk read or write must ask ({@link #readChunk}, {@link #chunkSaved}).
- **L521-L526** [Javadoc] → `public static void readChunk(World world, @Nullable File worldDir, NBTTagCompound level)`
  > From the head of {@code AnvilChunkLoader.readChunkFromNBT} ({@code HeightHooks.readChunk}), any thread: a chunk
  > of a region file the conversion could not rewrite is converted now, before the game reads a block of it, so no
  > chunk ever loads with FFD's block numbers, out-of-range sections or names in it. It is not dropped when FFD never
  > populated it (the game is reading it already): this mod's decorator populates it.
- **L552-L555** [Javadoc] → `public static void chunkSaved(ChunkDataEvent.Save event)`
  > A chunk of a not-yet-converted region the game saves: it is the backports' now (converted as it loaded, or
  > made new), so it is marked and the retry at the next start leaves it as it is.
- **L570-L570** [Javadoc] → `private boolean convertChunk(NBTTagCompound level, boolean overworld, boolean mayDrop)`
  > @return false for a chunk to drop (FFD made it but never populated it, and {@code mayDrop})
- **L657-L657** [Javadoc] → `private int map(int state)`
  > The new state of an old one, or -1 to keep it; counts what is converted and lost.
- **L685-L685** [Javadoc] → `private static int oldState(NBTTagList sections, int x, int y, int z)`
  > The old state at a block position, from the chunk's (not yet converted) sections, or -1.
- **L739-L739** [Javadoc] → `private String tileKey(IBlockState state)`
  > The name of the tile entity a block makes in this state, or null when it makes none.
- **L775-L775** [Javadoc] → `private void walk(NBTTagCompound c)`
  > Every item, mob and block name inside a tag, renamed (items with no counterpart become empty).
- **L832-L832** [Javadoc] → `private void blockName(NBTTagCompound c, String nameKey, String metaKey)`
  > A block saved by name (falling blocks, endermen, minecarts), with its meta beside it.
- **L868-L868** [Javadoc] → `private void ticks(NBTTagCompound level)`
  > Scheduled block updates name their block.
- **L935-L938** [Javadoc] → `private void writeState(File file, @Nullable NBTTagCompound prior, long ms)`
  > The state file: {@value #CONVERTED} once every file is converted, otherwise {@value #PARTIAL} with the files left
  > in {@code Failed} (tried again at the next start). A retry adds its counts to the earlier ones.

### `FfdTable`

`src/main/java/com/canoestudio/retrofuturelushcave/upgrade/ffd/FfdTable.java`

- **L27-L27** [Javadoc] → `private final Map<String, List<String[]>[]> blocks`
  > Block name to 16 lists of (target name, target meta), by meta.
- **L29-L29** [Javadoc] → `private final Map<String, List<String[]>> items`
  > Item name to (target name, target meta or "*").
- **L32-L32** [Javadoc] → `private final Map<String, List<String>> others`
  > Registry ("ENCHANTMENTS", "POTIONS", "POTION_TYPES") + " " + name to targets.
- **L108-L108** [Javadoc] → `public IBlockState block(String name, int meta)`
  > What an FFD block at this meta is now, or null when no installed backport has it (it becomes air).
- **L125-L125** [Javadoc] → `public boolean knowsBlock(String name)`
  > Whether the table knows this FFD block at all (installed or not).
- **L130-L130** [Javadoc] → `public Object[] item(String name)`
  > (item name, meta or -1 to keep the stack's) for an FFD item, or null.
- **L158-L158** [Javadoc] → `public String other(String registry, String name)`
  > An enchantment, potion or potion type of FFD's: the installed target's name, or null.
- **L175-L175** [Javadoc] → `Map<String, Integer> itemTargetCounts(Iterable<ResourceLocation> names)`
  > Every item target name in use (for the remaps: a target two FFD items share cannot take an id twice).
- **L187-L191** [Javadoc] → `static String shared(String target)`
  > Backport Core 1.5.1's name for a Village &amp; Pillage or Update Aquatic block it took over (its shared blocks:
  > stripped logs and wood, the five woods' trapdoors, buttons and pressure plates, blue ice, sea pickles), tried
  > before the older name; null for any other name. Same states and metadata, so the meta carries over.


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

