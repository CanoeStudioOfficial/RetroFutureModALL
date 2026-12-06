# RetroFuture+ The Wild Update 代码注释

- 模块：`retrofuturethewildupdate`
- modid：`retrofuturethewildupdate`
- 版本：`1.4.0`
- CoreMod 插件：`com.canoestudio.retrofuturethewildupdate.asm.RetroFutureWildUpdatePlugin`
- Java 文件：148，有类级注释：138，注释字符：93792
- 加载依赖：`required-after:retrofuturecore@[1.7.0,);before:quark`
- 资源：assets 文件 961，data 文件 0，内置包目录 无

## 模块主类

`src/main/java/com/canoestudio/retrofuturethewildupdate/RetroFutureWildUpdate.java`

> Wild Update Backport: Minecraft 1.19's sculk, warden, mangroves, mud, frogs and allays for 1.12.2.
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
| `AllayContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayContent.java` | The allay: entity {@code retrofuturethewildupdate:allay} (id 10, tracked as 1.19's: 128 blocks, every 2 ticks), |
| `BoatContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/boat/BoatContent.java` | The mangrove boat and boats with chests for all seven woods. |
| `ChangesContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/changes/ChangesContent.java` | Stream C, "Other 1.19.x changes": smaller changes 1.19 to 1.19.4 made to things 1.12.2 already has. Each sits behind |
| `Content` | `src/main/java/com/canoestudio/retrofuturethewildupdate/common/Content.java` | The one way every stream names and registers its blocks and items. |
| `DeepDarkContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDarkContent.java` | Stream DD: the deep dark, ancient cities and reinforced deepslate. |
| `FrogContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogContent.java` | Frogs, tadpoles, frogspawn, froglights and the bucket of tadpole. |
| `GoatContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/goat/GoatContent.java` | Stream Gt: goats, for goat horns. |
| `ItemsContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemsContent.java` | Stream I: the recovery compass, echo shards, music disc 5 and its fragments, goat horns and Swift Sneak. |
| `MangroveContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/MangroveContent.java` | The mangrove wood set: logs, wood, stripped forms, planks, stairs, slab, fence, fence gate, door, |
| `MudContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/mud/MudContent.java` | Mud, packed mud, mud bricks, and mud brick stairs, slab and wall. |
| `SculkContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkContent.java` | Sculk, the sculk vein, the sculk catalyst, the sculk sensor and the sculk shrieker (1.19's numbers throughout; |
| `SwampContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/SwampContent.java` | Stream Sw: the mangrove swamp ({@link BiomeMangroveSwamp}), registered as {@code retrofuturethewildupdate:mangrove_swamp}. |
| `WardenContent` | `src/main/java/com/canoestudio/retrofuturethewildupdate/warden/WardenContent.java` | The warden and Darkness: registration and what other streams call. |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofuturethewildupdate` | 3 |
| `com.canoestudio.retrofuturethewildupdate.allay` | 6 |
| `com.canoestudio.retrofuturethewildupdate.allay.client` | 2 |
| `com.canoestudio.retrofuturethewildupdate.asm` | 6 |
| `com.canoestudio.retrofuturethewildupdate.boat` | 1 |
| `com.canoestudio.retrofuturethewildupdate.changes` | 10 |
| `com.canoestudio.retrofuturethewildupdate.changes.client` | 2 |
| `com.canoestudio.retrofuturethewildupdate.client` | 2 |
| `com.canoestudio.retrofuturethewildupdate.common` | 5 |
| `com.canoestudio.retrofuturethewildupdate.deepdark` | 9 |
| `com.canoestudio.retrofuturethewildupdate.deepdark.city` | 6 |
| `com.canoestudio.retrofuturethewildupdate.frog` | 17 |
| `com.canoestudio.retrofuturethewildupdate.frog.client` | 4 |
| `com.canoestudio.retrofuturethewildupdate.goat` | 2 |
| `com.canoestudio.retrofuturethewildupdate.items` | 11 |
| `com.canoestudio.retrofuturethewildupdate.items.client` | 2 |
| `com.canoestudio.retrofuturethewildupdate.lookfeel` | 1 |
| `com.canoestudio.retrofuturethewildupdate.mangrove` | 10 |
| `com.canoestudio.retrofuturethewildupdate.mangrove.client` | 3 |
| `com.canoestudio.retrofuturethewildupdate.mud` | 2 |
| `com.canoestudio.retrofuturethewildupdate.music` | 1 |
| `com.canoestudio.retrofuturethewildupdate.music.client` | 1 |
| `com.canoestudio.retrofuturethewildupdate.network` | 1 |
| `com.canoestudio.retrofuturethewildupdate.sculk` | 19 |
| `com.canoestudio.retrofuturethewildupdate.sculk.client` | 1 |
| `com.canoestudio.retrofuturethewildupdate.sculk.gen` | 1 |
| `com.canoestudio.retrofuturethewildupdate.swamp` | 4 |
| `com.canoestudio.retrofuturethewildupdate.warden` | 10 |
| `com.canoestudio.retrofuturethewildupdate.warden.client` | 6 |

## com.canoestudio.retrofuturethewildupdate

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturethewildupdate/ModConfig.java`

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
>   <li>Every field has an explicit {@code @Config.LangKey}; its English name and {@code .tooltip} line are
>       written into {@code en_us.lang} by the stream's generator.</li>
> </ul>

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturethewildupdate/PatchCheck.java`

> The release-jar check behind {@code tools/release/boot-server.sh}: with {@code -Dretrofuturethewildupdate.loadPatched=true}
> it loads and initializes every class this mod's coremod patches, once the server has started, so the JVM verifies
> each one, and logs {@code PATCHCHECK ok <n>} or one {@code PATCHCHECK FAIL} line per class.
>
> <p>Why: Mojang's classes that Forge does not patch keep ProGuard's stack-map frames, which mark a local TOP once
> vanilla stops reading it. A patch that loads such a local is a VerifyError only in the real game, and only once the
> class loads: the dev runs recompile Minecraft with javac and never show it, and some targets (a command, an item)
> may never load during a short boot. Without the property this does nothing. The check itself is Backport Core's.

## com.canoestudio.retrofuturethewildupdate.allay

### `AllayBrain`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayBrain.java`

> 1.19's allay brain ({@code AllayAi}), kept as memories and behaviors run in vanilla's order each tick.
>
> <p>Core: swim, panic (2.5x for as long as the last damage is under 2 seconds old), look at the look target
> for 45-90 ticks, walk to the walk target, count the note block (600) and pickup (60) cooldowns down.
> Idle, by priority: go to the nearest visible wanted item within 32 blocks (1.75x); go to the deposit
> target and throw an item at it from within 3 blocks (2.25x, 20-tick runs, current Java); stay within 16
> blocks of the deposit target unless an item is wanted (2.25x, to within 4); look at a mob within 6 blocks
> every 30-60 ticks; otherwise one of fly about (10 across, 7 up and down, 2 low, weight 2), fly to the
> look target (weight 2), wait 30-60 ticks (weight 1).
>
> <p>The deposit target is the liked note block (above it) while the allay heard it in the last 600 ticks,
> else the liked player within 64 blocks.

### `AllayContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayContent.java`

> The allay: entity {@code retrofuturethewildupdate:allay} (id 10, tracked as 1.19's: 128 blocks, every 2 ticks),
> its spawn egg (1.19's colors 0x00DAFF and 0x00ADFF), sounds, advancements and the structures it lives in
> ({@link AllayStructures}).
>
> <h2>Duplication</h2>
> 1.19.1: a dancing allay given an amethyst shard duplicates. The shard is Caves &amp; Cliffs' (by name);
> without it, another mod's {@code gemAmethyst}; with neither, allays do not duplicate. The chime is
> Caves &amp; Cliffs' {@code block.amethyst_block.chime}, or our identical copy without it.

### `AllayMoveHelper`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayMoveHelper.java`

> 1.19's {@code FlyingMoveControl(mob, 20, true)}: turns up to 90 degrees a tick toward its target, pitches
> up to 20, and hovers in place when it has nowhere to go. 1.12.2's {@code EntityFlyHelper} turns more
> slowly and lets the mob fall as soon as it stops.

### `AllayStructures`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayStructures.java`

> Where allays generate.
>
> <h2>Woodland mansions (vanilla 1.12.2)</h2>
> 1.19 added four "Group of Allays" markers to the mansion room {@code 2x2_a1} (its four cells), each
> spawning 1-3 persistent allays. 1.12.2's room is the same room, with air in those four places. After a
> chunk is populated, every mansion piece of that room inside it gets the allays at the transformed marker
> positions, exactly where 1.19's markers would be: found through the chunk generator's own mansion
> generator (any {@code MapGenStructure} named {@code Mansion}), so any generator that builds vanilla's
> mansions gets them.
>
> <h2>Pillager outposts (Village &amp; Pillage)</h2>
> 1.19's outpost features pool has a third cage, {@code feature_cage_with_allays} (weight 1, after
> {@code feature_cage2}), holding two allays. With Village &amp; Pillage installed its features pool is
> given that element (its own template loader reads our converted template), and after its outposts are
> built in a chunk, the cages' two allays are spawned. Found by name; if anything is missing the outposts
> are left as they are and the log says so.

### `AllayTriggers`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayTriggers.java`

> 1.19's two allay triggers, under our names:
> <ul>
>   <li>{@code retrofuturethewildupdate:thrown_item_picked_up_by_player} ({@code item}, {@code entity}: the
>       thrower's entity id), for <i>You've Got a Friend in Me</i>;</li>
>   <li>{@code retrofuturethewildupdate:allay_drop_item_on_block} ({@code item}, {@code block}), for
>       <i>Birthday Song</i>.</li>
> </ul>

### `EntityAllay`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/EntityAllay.java`

> The allay: 1.19's {@code Allay}, current Java's rules.
>
> <p>It flies; given an item it keeps one in its hand and collects matching items (up to a stack, in a
> one-slot inventory), and delivers them to the player who gave it the item, or to a note block it heard
> played in the last 30 seconds. It dances while a jukebox within 10 blocks plays, and a dancing allay
> given an amethyst shard duplicates (6000-tick cooldown). It heals 1 health every 10 ticks, never
> despawns, takes no fall damage and cannot be hurt by the player it likes.
>
> <p>Its AI is 1.19's brain in small: {@link AllayBrain}.

## com.canoestudio.retrofuturethewildupdate.allay.client

### `ModelAllay`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/client/ModelAllay.java`

> Current Java's {@code AllayModel}: 32 x 32 texture, a head, a body with an inner layer, two arms and two
> flat wings; flapping, idle bobbing, arms raised while holding an item, and the jukebox dance (sway,
> head tilt and a double spin every 55 ticks).

无类级注释：`AllayClient`

## com.canoestudio.retrofuturethewildupdate.asm

### `ChangesTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/ChangesTransformer.java`

> Patches P4 to P7 ({@code docs/PATCHES.md}), stream C: four 1.19.x changes inside vanilla methods that no Forge event
> reaches. Each puts a static call to {@code changes.ChangesHooks} between a vanilla value and its use (loading
> {@code this} or a parameter for it, no jump, no new local, no new frame), or, for the jukebox, adds three
> overrides that call the superclass and pass its result through a hook.
>
> <ul>
>   <li><b>P4</b>, minecarts: {@code EntityMinecart.killMinecart}'s {@code Items.MINECART} passes through
>       {@code cartItem}; the chest and hopper carts' {@code Item.getItemFromBlock(...)} through {@code cartBlockItem},
>       the furnace and TNT carts' {@code Blocks.FURNACE}/{@code Blocks.TNT} through {@code cartBlock}.</li>
>   <li><b>P5</b>, {@code BlockJukebox}: adds {@code canProvidePower}, {@code getWeakPower} and Forge's
>       {@code isSideSolid}, each the superclass's result through a hook.</li>
>   <li><b>P6</b>, {@code ItemPotion.hasEffect} (client): each returned value through {@code potionGlint}.</li>
>   <li><b>P7</b>, {@code BlockShulkerBox.getBlockFaceShape}: each returned value through {@code shulkerFace}.</li>
> </ul>
> A target of another shape is left alone (logged), so vanilla's behavior stays.

### `DeepDarkTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/DeepDarkTransformer.java`

> Patches P19 and P20 ({@code docs/PATCHES.md}), stream DD: no springs and no lakes whose liquid could reach an
> ancient city ({@code CityLiquids}), as 26.3's deep dark has none.
>
> <ul>
>   <li>P19: {@code WorldGenLiquids.generate}'s first {@code worldIn.getBlockState(position.up())} becomes
>       {@code CityLiquids.springBlock(worldIn, position.up())}: air near a city, so the spring finds no stone over it
>       and is not placed.</li>
>   <li>P20: {@code WorldGenLakes.generate}'s {@code position.getY()} in {@code if (position.getY() <= 4) return false}
>       passes through {@code CityLiquids.lakeHeight(y, position, worldIn)}: 0 near a city. Both locals are read by
>       vanilla after that point.</li>
> </ul>
>
> <p>Each is one call between a value and its use: no jump, no new local, no new frame. A target of another shape is
> left alone (logged).

### `RetroFutureWildUpdatePlugin`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/RetroFutureWildUpdatePlugin.java`

> This mod's own small coremod: the bytecode patches 1.19's behavior needs where 1.12.2 has no hook. One
> transformer per patch group, each patch documented in {@code docs/PATCHES.md}. No MixinBooter.
>
> <p>Named in the jar's manifest ({@code FMLCorePlugin}, with {@code FMLCorePluginContainsFMLMod}) and, in the dev
> environment, by {@code -Dfml.coreMods.load} ({@code build.gradle}). Sorting index above 1000, so every class reaches
> the transformers with SRG member names in a real instance (MCP names in dev); each transformer matches both.
>
> <p>Transformers only rewrite bytecode and name hook classes as strings: nothing here loads a Minecraft class or a
> class of the mod itself. A stream adding patches adds its transformer to {@link #getASMTransformerClass}. The
> helpers they share are Backport Core's {@link AsmUtil} (Core 1.6.0).

### `RulesTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/RulesTransformer.java`

> Patches P12 to P17 ({@code docs/PATCHES.md}), the low-impact 1.19.x changes: the 1.19.3 and 1.19.4 game rules, empty
> spawners and armor stand names. Each puts a static call to {@code changes.RulesHooks} between a vanilla value and its
> use, or swaps one call for a hook of the same shape (loading at most {@code this} or a parameter the method still
> reads after that point, no jump, no new local, no new frame). Mojang's classes that Forge does not patch keep
> ProGuard's stack-map frames, which mark a local TOP once vanilla stops reading it; a load past that point is a
> VerifyError only in the real game. {@code tools/release/boot-server.sh} and the family's frame verifier catch it. With its setting off (or the game rule at its 1.12.2 value) each hook gives back 1.12.2's value.
>
> <ul>
>   <li><b>P12</b> {@code Explosion.doExplosionB}: the drop chance {@code 1.0F / this.size} through {@code dropChance}
>       (the three explosion drop decay rules).</li>
>   <li><b>P13</b> {@code WorldServer.updateBlocks}: its {@code canSnowAt(pos, true)} becomes {@code snowAt}
>       (snowAccumulationHeight).</li>
>   <li><b>P14</b> {@code World.playBroadcastSound}: each listener's {@code broadcastSound} becomes {@code
>       broadcastSound} (globalSoundEvents).</li>
>   <li><b>P15</b> {@code BlockVine.updateTick}: its {@code worldIn.rand.nextInt(4)} through {@code vineRoll}
>       (doVinesSpread).</li>
>   <li><b>P16</b> {@code CommandFill.execute} and {@code CommandClone.execute}: both {@code 32768}s become {@code
>       blockLimit()} (commandModificationBlockLimit).</li>
>   <li><b>P17</b> {@code MobSpawnerBaseLogic}: the {@code new WeightedSpawnerEntity()} of its field initializer through
>       {@code newSpawnData}, {@code isActivated}'s result through {@code spawnerActive}, and (client) {@code
>       getCachedEntity}'s {@code AnvilChunkLoader.readWorldEntity} becomes {@code spawnerEntity} (empty spawners).</li>
>   <li><b>P18</b> {@code ItemArmorStand.onItemUse}: its {@code ItemMonsterPlacer.applyItemEntityDataToEntity} becomes
>       {@code armorStandData}; {@code EntityArmorStand.dropBlock}: the new {@code ItemStack} through {@code
>       armorStandItem} (armor stand names).</li>
> </ul>
> The water and lava source rules need no patch (Forge's {@code CreateFluidSourceEvent}). A target of another shape is
> left alone (logged), so vanilla's behavior stays.

### `ShadersTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/ShadersTransformer.java`

> Patches P10 and P11 ({@code docs/PATCHES.md}), stream W: Darkness for OptiFine shader packs. Modern OptiFine (1.19+)
> gives shader packs two uniforms, {@code darknessFactor} and {@code darknessLightFactor}, also usable as variables in
> {@code shaders.properties} custom uniforms. OptiFine 1.12.2 HD U G5 has neither: a pack that reads them gets 0 and
> OptiFine logs "Model variable not found: darknessFactor". These two patches define them as 1.19's OptiFine does, next
> to {@code blindness}:
>
> <ul>
>   <li>P10, {@code net.optifine.shaders.Shaders}: two {@code ShaderUniform1f} fields made in its static init
>   ({@code shaderUniforms.make1f("darknessFactor")}, after {@code blindness}'s), two {@code float} fields set at the
>   start of {@code beginRender} from {@code DarknessShaders} (once a frame), and {@code useProgram} sets both uniforms
>   on every program after {@code blindness}.</li>
>   <li>P11, {@code net.optifine.shaders.uniform.ShaderParameterFloat}: two enum constants, {@code DARKNESS_FACTOR}
>   and {@code DARKNESS_LIGHT_FACTOR}, made as {@code BLINDNESS} is (on the uniform, so {@code eval} reads its value),
>   appended to {@code $VALUES}. {@code ShaderExpressionResolver} registers every constant by name, so custom uniforms
>   find them. Only applied once P10 is.</li>
> </ul>
>
> Each site is matched strictly (exactly one hit); a class of another shape (another OptiFine build) is left alone with
> a log line. Nothing here jumps or adds a local; the code inserted at {@code beginRender}'s head reads its float
> parameter before any frame.

### `SwampTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/SwampTransformer.java`

> Patch P9 ({@code docs/PATCHES.md}), stream Sw: in {@code GenLayerShore.getInts}, the swamp is one of the biomes
> that get no beach where they meet the ocean ({@code k != Biome.getIdForBiome(Biomes.SWAMPLAND)}). The biome id
> {@code k} read for that one comparison passes through {@code SwampHooks.shoreBiome}, which answers the swamp's id
> for the mangrove swamp, so it gets no beach either. One static call between a value and its use: no jump, no new
> local, no new frame. A target of another shape is left alone (logged).

## com.canoestudio.retrofuturethewildupdate.boat

### `BoatContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/boat/BoatContent.java`

> The mangrove boat and boats with chests for all seven woods.
>
> <p>The boats are Backport Core's ({@code retrofuturecore:boat} and {@code chest_boat}, Core's {@code boat/}, our
> request 4): this registers the mangrove wood with Core and the items, under our names, and the recipes. Worlds
> saved before (our own {@code retrofuturethewildupdate:boat} and {@code chest_boat}, ids 1 and 2) load as Core's, wood and
> chest kept ({@link #preInit}). The mangrove boat exists only when the mangrove wood stream is on. Boats and boats
> with chests burn for 1200 ticks, as 1.19's (Core's item).

## com.canoestudio.retrofuturethewildupdate.changes

### `ChangesContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/ChangesContent.java`

> Stream C, "Other 1.19.x changes": smaller changes 1.19 to 1.19.4 made to things 1.12.2 already has. Each sits behind
> its own switch in {@code ModConfig.changes}. The rest of the stream is in {@link ItemChanges}, {@link MobChanges},
> {@link Jukeboxes}, {@link ShulkerBoxes}, the hooks of patches P4 to P7 ({@link ChangesHooks}) and, on the client,
> the door models ({@code client.DoorModels}).

### `ChangesHooks`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/ChangesHooks.java`

> The static methods patches P4 to P7 put into vanilla code ({@code docs/PATCHES.md}). Each takes vanilla's value and
> returns it unchanged while its switch is off, so a disabled change behaves exactly as 1.12.2.

### `HurtTilt`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/HurtTilt.java`

> 1.19.4's directional hurt tilt (23w06a, MC-26678): the camera tilts away from where a hit came from. 1.12.2's
> {@code hurtCameraEffect} already turns the tilt by {@code attackedAtYaw}, but only the server works that out; the
> client's own player resets it to 0 on every hurt, so the tilt always leans the same way.
>
> <p>As 1.19.4's {@code ServerPlayer.indicateDamage}: when a player takes a fresh hit from an entity, not blocked by a
> shield, the server sends that player the direction ({@code atan2(dz, dx)} in degrees less the player's yaw, the
> same as 1.12.2's {@code attackedAtYaw}, packet 50). The client keeps the last one it was sent, as 1.19.4's
> {@code Player.hurtDir}, so a hit with no attacker (a fall, fire) tilts the way the last one did; a new player
> (respawn) starts at 0. Without this mod on the server, nothing is sent and the client tilts as 1.12.2's does.

### `ItemChanges`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/ItemChanges.java`

> 1.19's to 1.19.4's changes to items and blocks that events reach:
> <ul>
>   <li>the four block minecarts are crafted shapeless (1.19; their drops are patch P4);</li>
>   <li>ores and spawners blown up by an explosion a player caused drop experience (1.19's {@code Explosion}: the block's
>       {@code spawnAfterBreak} with {@code dropExperience} when {@code getSourceMob()} is a player);</li>
>   <li>rabbits always drop one raw rabbit (1.19.3's loot table);</li>
>   <li>armor and elytra swap with what is worn (1.19.4's {@code Equipable.swapWithEquipmentSlot});</li>
>   <li>scaffolding burns for 50 ticks, as bamboo (1.19's furnace fuel table);</li>
>   <li>splash and lingering water puts out burning mobs and players within 4 blocks (1.19.3's
>       {@code ThrownPotion.applyWater}).</li>
> </ul>

### `Jukeboxes`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/Jukeboxes.java`

> 1.19.4's jukebox, on 1.12.2's: it knows when a disc is playing and when the song is over, shows a note above itself
> every second while playing, gives a redstone signal of 15 while playing (patch P5 reads {@link #isPlaying}), and
> hoppers and droppers put discs in and take them out.
>
> <p>1.12.2's jukebox tile does not tick, so every jukebox tile is remembered when Forge gathers its capabilities and
> ticked from the world tick, as 1.19.4's {@code JukeboxBlockEntity.tick} does. Its state is 1.19.4's three fields
> ({@code IsPlaying}, {@code RecordStartTick}, {@code TickCount}) plus whether the current disc has been seen yet,
> kept in the tile's Forge data so it is saved with the jukebox. A disc put in by any means (a player, a hopper,
> another mod) starts playing on the tick it is seen.

### `LeavesWater`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/LeavesWater.java`

> All leaves waterloggable (1.19, 22w12a: "Leaves are now waterloggable"), with Fluidlogged API: any {@link
> BlockLeaves} takes a water source, as 1.19's {@code LeavesBlock} is a {@code SimpleWaterloggedBlock}. That includes
> the leaves of other family mods (Caves &amp; Cliffs' azalea leaves), which Backport Core's rules otherwise keep dry
> as 1.18 has them: this answers after Core's (receiving its refusal) and before Fluidlogged API's own lists. Vanilla's
> leaves Fluidlogged API waterlogs by itself (tested), and mangrove leaves are waterloggable by themselves.
> Registered by name only with Fluidlogged API installed.

### `MobChanges`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/MobChanges.java`

> 1.19.3's and 1.19.4's changes to mobs, each from Mojang's code of that version:
> <ul>
>   <li>creepers ignite with a fire charge ({@code Creeper.mobInteract}, the {@code creeper_igniters} tag);</li>
>   <li>an enderman's carried block drops as mined with a Silk Touch diamond axe ({@code EnderMan.dropCustomDeathLoot});</li>
>   <li>foals' stats vary around their parents' average ({@code AbstractHorse.createOffspringAttribute});</li>
>   <li>endermen, skeletons and wither skeletons spawn in the Nether at light level 7 and below (the Nether's
>       {@code monster_spawn_light_level} of 7 and block light limit of 15).</li>
> </ul>

### `RulesEvents`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/RulesEvents.java`

> The event-driven low-impact 1.19.x changes:
> <ul>
>   <li>the 1.19.3 and 1.19.4 game rules ({@link RulesHooks#RULES}) added to every world that lacks them; {@code
>       waterSourceConversion} and {@code lavaSourceConversion} through Forge's {@code CreateFluidSourceEvent} (1.19.3's
>       {@code WaterFluid}/{@code LavaFluid.canConvertToSource}), the others in the patches' hooks;</li>
>   <li>no spawns on chorus flowers or scaffolding (1.19.3, 22w42a, MC-160610 and MC-150488: their {@code isValidSpawn}
>       is never), outside spawners as in 1.19.3's {@code Mob.checkMobSpawnRules};</li>
>   <li>mangrove logs in bonus chests (1.19, 22w15a: {@code chests/spawn_bonus_chest}'s log pool gains {@code
>       mangrove_log}, weight 3, 1 to 3, as each other log);</li>
>   <li>all leaves waterloggable (1.19, 22w12a), with Fluidlogged API ({@code LeavesWater}).</li>
> </ul>

### `RulesHooks`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/RulesHooks.java`

> The static methods patches P12 to P18 put into vanilla code ({@code docs/PATCHES.md}), and the game rules they read.
> Each takes vanilla's value and gives it back unchanged while its switch is off, so a disabled change behaves exactly
> as 1.12.2.

### `ShulkerBoxes`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/ShulkerBoxes.java`

> 1.19.3's shulker box tells its neighbors whenever its lid starts or stops moving ({@code doNeighborUpdates}: when
> it starts opening or closing and when it is fully open or closed), so a torch or other attached block on a face that
> no longer supports it (patch P7 gives the open box 1.19.3's support faces) pops off. 1.12.2's never told them.
>
> <p>Every shulker box tile is remembered when Forge gathers its capabilities; each server world tick compares each
> loaded box's animation status with the last one seen.

## com.canoestudio.retrofuturethewildupdate.changes.client

### `ChangesClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/client/ChangesClient.java`

> Stream C on the client: 1.19's door models (MC-67308, door tops no longer flip when opened) for 1.12.2's seven
> doors. Each vanilla door's states are mapped to a blockstate file of ours carrying 1.19's variants, whose models are
> 1.19's templates with 1.12.2's own door textures ({@code tools/changes/generate.py}). The powered property is left
> out, as vanilla's mapper leaves it out.

### `HurtTiltClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/client/HurtTiltClient.java`

> {@link HurtTilt} on the client: keeps the last direction the server sent as the player's {@code attackedAtYaw}
> before each frame, as 1.19.4's {@code Player.hurtDir}, so 1.12.2's {@code hurtCameraEffect} tilts that way. Only
> once the server has sent one (a server without this mod leaves 1.12.2's tilt); a new player (respawn) starts at 0.

## com.canoestudio.retrofuturethewildupdate.client

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturethewildupdate/client/ClientSetup.java`

> Client-only setup. A dedicated server never loads this class: the mod class reaches it through a
> no-argument call, which names no client type.
>
> <ul>
>   <li>A model for every item model request in {@link Content#itemModels()} - by exact name, never by
>       walking the model registry's keys, which some performance mods bake lazily.</li>
>   <li>One model name per multipart block ({@link Content#multipart}).</li>
>   <li>Properties left out of variant names ({@link Content#ignore}).</li>
> </ul>

### `LayerGlState`

`src/main/java/com/canoestudio/retrofuturethewildupdate/client/LayerGlState.java`

> The GL state a glowing or translucent entity layer changes, read before the layer, so the layer can set what it needs
> and leave everything as it found it.
>
> <p>{@code GlStateManager} skips a call when its cache already holds the value. Mods that draw a mob in their HUD
> with raw {@code GL11} calls (Damage Indicators' portrait) leave that cache different from GL, so a plain
> {@code GlStateManager.enableBlend()} can do nothing: the layer then draws with blending off and its transparent
> texels come out black. Ending a layer with a fixed {@code enableLighting()} is worse: the HUD mod turns lighting off
> again behind the cache, the cache still says on, the hotbar's own {@code enableLighting()} is skipped, and its blocks
> draw flat.
>
> <p>So every state a layer sets is forced (set to the other value first, so the cached call always reaches GL), and
> {@link #restore()} puts back both what GL had and what the cache had, even where those differed: the mod that drew
> the mob then sees the state exactly as a mob without these layers would leave it. The cache is read by reflection,
> found by shape (an int capability and a boolean), not by field name; if that fails the cache is taken to match GL.

## com.canoestudio.retrofuturethewildupdate.common

### `Content`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/Content.java`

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

### `Guard`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/Guard.java`

> Keeps an error in one of our hooks from taking the game down with it. Our worldgen runs inside other mods'
> generators (OTG, RTG, Biomes O' Plenty and the rest) and asks them for biomes and terrain; when one of them is in a
> bad state, the feature is skipped for that chunk and the game carries on. Each site logs its first error, with the
> stack, once per session.
>
> <p>In a self-test run the error is thrown again, so a test fails instead of passing over a skipped feature.

### `ModBuilding`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/ModBuilding.java`

> Stairs, slabs and walls made from one of this mod's blocks, shared by every stream that has them.
>
> <p>Each is vanilla's class with the least added to make a new one exist: protected constructors, a slab's
> one-value variant, a wall's cobblestone variant pinned. The blockstate files leave the pinned properties
> out ({@link Content#ignore}).
>
> <p>All three are {@link Waterloggable}, as 1.19 makes every stair, slab and wall (a double slab holds no water).

### `Owners`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/Owners.java`

> Who owns a block that more than one mod of this family needs.
>
> <h2>The rule</h2>
> The mod that shipped a block first owns it. When the owner is installed this mod registers nothing
> for that block and uses the owner's; when it is not, this mod registers its own copy under its own
> id, with the same states and metadata, so the owner can later rename it in place.
>
> <h2>Lookups by name</h2>
> The family's ownership table is Backport Core's {@code BlockOwnership}; this class keeps the owners'
> mod ids and the by-name lookups every stream uses, which never link against another mod's classes.

### `VanillaRecipes`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/VanillaRecipes.java`

> Keeps vanilla's "any planks" recipes from swallowing a new wood's planks.
>
> <p>Forge turns vanilla's sign, trapdoor, wooden button and wooden pressure plate recipes into
> {@code plankWood} ore recipes, and vanilla's are registered first, so six mangrove planks would make an
> oak trapdoor and the mangrove one could never be crafted. 1.13+ gave each wood its own recipes; here the
> vanilla recipe stays where it is (same name, recipe book unlock, place in the registry) and only its
> ingredients learn to refuse the new planks. Sticks, chests, crafting tables and the rest keep taking any
> planks, as in 1.19.

## com.canoestudio.retrofuturethewildupdate.deepdark

### `AncientCityLoot`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/AncientCityLoot.java`

> 1.19.2's {@code chests/ancient_city} and {@code chests/ancient_city_ice_box}, entry for entry, weight for weight.
> The files ({@code loot_tables/chests/ancient_city*.json}) are empty; the pools are built here at load, because some
> entries are other backports' items: Caves &amp; Cliffs' Otherside disc, candles, amethyst shards and glow berries,
> Nether Update's soul torches, Village &amp; Pillage's suspicious stew. An entry whose item nobody installed provides
> stays as an empty entry of its weight, so every other entry keeps 1.19's chance.

### `BiomeDeepDark`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/BiomeDeepDark.java`

> 1.19's deep dark as a 1.12.2 biome ({@code OverworldBiomes.deepDark}: temperature 0.8, downfall 0.4, rain, no mob
> spawns). It is never placed in a 1.12.2 biome map: Caves &amp; Cliffs' 1.18 terrain picks it by name
> ({@code BiomeMap.modern}) for the deep dark's blocks, so its F3 screen and spawner read it there.

### `BlockReinforcedDeepslate`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/BlockReinforcedDeepslate.java`

> 1.19's reinforced deepslate ({@code Blocks.REINFORCED_DEEPSLATE}): deepslate's map color and sound, strength 55 and
> blast resistance 1200, drops nothing ({@code noLootTable}), cannot be pushed ({@code PushReaction.BLOCK}), and is in
> {@code #wither_immune} and {@code #dragon_immune}. Breakable in survival, slowly, with any tool.

### `DeepDark`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDark.java`

> Where the deep dark is (the plan's <i>Decided</i> 1).
>
> <ul>
>   <li><b>1.18 terrain</b> (Caves &amp; Cliffs' {@code cavesandcliffs} worlds, through Backport Core 1.2.0's
>       {@code ModernGeneration}): 1.19's own 3D biome, {@code minecraft:deep_dark}, at real heights.</li>
>   <li><b>Any other overworld</b>: 1.19 picks the deep dark as a bottom biome where erosion is low (the
>       mountains' and high ground's erosion levels 0 and 1, {@code OverworldBiomeBuilder}). 1.12.2 has no erosion,
>       so the high ground stands in: a column whose 1.12 biome is a hills, mountain or plateau biome (Forge's
>       {@code HILLS} or {@code MOUNTAIN}, or a base height of 0.45 and up), never an ocean, river or
>       beach. Heights are 1.19's moved up by {@link #shift} (59 in a 0-255 world): y 1 to 40, 1.19's -58 to -19.
>       Backport Core's {@code biomes.weights} line {@code retrofuturethewildupdate:deep_dark} scales it ({@link #column}):
>       1 is exactly the high ground; below 1 a subset of it, above 1 more land too, decided per cell of 128 blocks;
>       0 none.</li>
>   <li><b>Superflat</b>: as today's, the preset's one biome everywhere, so the deep dark only where that biome is
>       the deep dark ({@link #flat}), at any height.</li>
> </ul>

### `DeepDarkContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDarkContent.java`

> Stream DD: the deep dark, ancient cities and reinforced deepslate.
>
> <ul>
>   <li><b>Reinforced deepslate</b> ({@link BlockReinforcedDeepslate}): the frame of the city's portal.</li>
>   <li><b>The deep dark</b> ({@link DeepDark}): 1.18 terrain's own biome where Caves &amp; Cliffs makes it, else a
>       region under high ground. Its sculk veins and patches ({@link DeepDarkFeatures}), no natural spawns, and a
>       1.12 biome under 1.19's name ({@link BiomeDeepDark}) that Caves &amp; Cliffs' 1.18 terrain reports there.</li>
>   <li><b>Ancient cities</b> ({@link AncientCityStructure}): Mojang's 1.19.2 templates and pools, laid out as 1.19.2
>       lays them out, on 1.19's grid; loot in {@link AncientCityLoot}; {@code /locate structure minecraft:ancient_city}.</li>
>   <li>The deepslate set the cities are built of is Caves &amp; Cliffs'; without it, {@link DeepslateCopies}.</li>
> </ul>

### `DeepDarkFeatures`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDarkFeatures.java`

> The deep dark's two features of its own (1.19.2's {@code CavePlacements}, step {@code underground_decoration}), placed
> in each chunk from the populate step, a half chunk in as 1.12.2 decorates:
>
> <ul>
>   <li>{@code sculk_vein}: 204 to 250 tries, spread in the chunk, uniform from the bottom of the world to y 256, kept
>       where the deep dark is; each a {@code MultifaceGrowthFeature} of sculk vein, search range 20, on floors, walls
>       and ceilings of stone, andesite, diorite, granite, dripstone, calcite, tuff and deepslate, always spreading.</li>
>   <li>{@code sculk_patch_deep_dark}: 256 tries, spread in the chunk, uniform from the bottom to y 256, kept where
>       the deep dark is, each placed right there (no environment scan): stream S's {@link SculkPatch#DEEP_DARK},
>       which starts only in air or water beside a full block.</li>
> </ul>
> Heights are 1.19's, moved by {@link DeepDark#shift}. With Caves &amp; Cliffs' 1.18 terrain these run after its own
> decoration (it places no sculk) rather than at their place in 1.19's feature order. They run, with the city's sculk
> patches before them, once the chunks they can reach are loaded ({@link DeepDarkPending}), from a random of the
> chunk's own.
>
> <p>{@link Spawns}: nothing spawns naturally in the deep dark (1.19's empty {@code MobSpawnSettings}). Spawners and
> shriekers' wardens are not natural spawns.

### `DeepDarkPending`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDarkPending.java`

> The deep dark's decoration of populated chunks, waiting until it can run without generating a chunk.
>
> <p>1.19 decorates a chunk with the 3 x 3 chunks around it in hand, and a sculk vein's search (20 blocks) or a patch's
> charges reach into them. 1.12.2 populates a half chunk in, with only the 2 x 2 chunks under the area sure to exist;
> reaching further generates chunks in the middle of populating (cascading generation), and leaving those tries out
> loses half the sculk. So each populated chunk's deep dark decoration (the city's sculk patches in its area, then the
> two features) waits here until the 4 x 4 chunks its reach can touch ({@link #REACH_BEFORE}, {@link #REACH_AFTER})
> are loaded, and runs then, whole, from the chunk's own random: on the chunk's populate if they are, else on a later
> populate nearby, else on a server tick once they are ({@link #tick}). Loaded, not just generated: reading a saved
> chunk loads it, and a chunk's load populates the unpopulated neighbors it completes, which is cascading generation
> all the same (a pregenerator, which unloads as it goes, showed it). Kept with the world, so a chunk left waiting at
> the edge of the explored area is decorated when exploring resumes.

### `DeepslateCopies`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepslateCopies.java`

> Deepslate and its four sets, for ancient cities when Caves &amp; Cliffs is not installed.
>
> <p>Caves &amp; Cliffs owns deepslate (family rule 1). Without it, this registers copies under this mod's id
> with the owner's names, states, metadata, numbers, sounds, recipes, smelting and ore dictionary entries,
> so the owner can take them over by name later. With it, nothing here is registered and {@link #get}
> answers with the owner's blocks.
>
> <p>Numbers (current Java): deepslate hardness 3, resistance 6; everything else 3.5 and 6; pickaxe.
> Metadata: deepslate is a pillar (axis y=0, x=4, z=8); a half slab is 0 bottom / 8 top; stairs are vanilla's;
> the full blocks, double slabs and walls are always 0 (a wall's sides and post are worked out from its
> neighbors, with current Java's none/low/tall sides).
>
> <p>The {@code block.deepslate} sound events are registered whenever the deep dark is on, even with
> Caves &amp; Cliffs installed: reinforced deepslate uses {@link #deepslateSound()}.

### `QuietGen`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/QuietGen.java`

> Block changes as 1.19's world generation makes them: {@code WorldGenRegion.setBlock} never updates neighbors, so a
> ladder whose wall rotted away ({@code block_rot}) or a mushroom next to new sculk stays where it is. 1.12.2 has no such
> region; Forge's block snapshot capture does the same ({@code World.setBlockState} skips {@code markAndNotifyBlock},
> {@code Chunk.setBlockState} skips {@code onBlockAdded}), and the snapshots taken are dropped afterwards rather than
> restored. Nested inside someone else's capture, it leaves their snapshots alone.
>
> <p>Skipping {@code markAndNotifyBlock} also skips telling clients ({@code notifyBlockUpdate}). A city piece or a
> deep dark decoration can land in a chunk a player already has (a neighbor's populate, or decoration that waited for
> its chunks), and the player would keep seeing the old block until something resent it. So each change made with
> flag 2, in a populated chunk, is sent afterwards, as {@code markAndNotifyBlock} would have; neighbors still are not
> told.

## com.canoestudio.retrofuturethewildupdate.deepdark.city

### `AncientCityStructure`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/AncientCityStructure.java`

> 1.19's ancient city: structure set {@code ancient_cities} ({@code RandomSpreadStructurePlacement(24, 8, LINEAR,
> 20083232)}), the jigsaw structure of {@link CityLayout} at y -27 (1.19's; moved up by {@link DeepDark#shift} in a
> world that starts at y 0), valid where the deep dark is at the stub's position (1.19's {@code Structure.isValidBiome}:
> the noise biome of the stub's quart). Built from the populate step by Backport Core's scattered driver.
>
> <p>Terrain: 1.19 shapes it with {@code beard_box}, a cavern the city's boxes cut out of the noise: air through each
> rigid piece's box above its ground, ground under it, falling off past its sides, top and bottom, added to the
> terrain's density so that it opens into the caves around it. A terrain that adapts to structures (Backport Core's
> {@code TerrainAdaptation}, which {@link #startsNear} plans for) carves it in its own noise, as 1.19 does. Elsewhere
> (1.12.2's terrain, which has no density to add it to) {@link Start#generateStructure} carves the same beard into
> the blocks before the pieces are placed: {@link CityBeard}.

### `CityBeard`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityBeard.java`

> 1.19.2's {@code beard_box} for a terrain that cannot add it to its own density (1.12.2's): the Beardifier's sum over
> the city's rigid pieces ({@code getBeardContribution(dx, distance outside the box vertically, dz, y - ground) * 0.8})
> and its junctions ({@code * 0.4}), exactly as 1.19.2 computes it, added to a density read off the blocks already
> there: {@link #ROCK} for rock, minus it for open space. That is the final density of solid rock deep underground in
> 1.18 and later ({@code squeeze} of a clamped 1) and of open cave, so the beard carves and fills where vanilla's would
> in rock and in cave: air through each box above its ground and about a block past its sides and top, ground a block
> or so under it, junctions sloping into their neighbors.

### `CityLayout`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityLayout.java`

> 1.19.2's jigsaw assembly ({@code JigsawPlacement.addPieces} and its {@code Placer}) for the ancient city: the start
> piece turned and moved so its {@code minecraft:city_anchor} jigsaw lands on the start position, then breadth first
> to depth 7, each jigsaw trying its pool's elements (and then its fallback's) in shuffled order, each in shuffled
> rotations, joining the first that has a matching jigsaw and fits in the free space, all inside a cube 116 blocks
> out from the start. Every piece of the city is rigid, so the ground is never asked.
>
> <p>The random is drawn as 1.19.2 draws it: {@code Util.shuffle}, a Fisher-Yates of n - 1 draws, for jigsaws,
> rotations and pools alike (Backport Core 1.1.0's {@code Jigsaw} is 1.16.5's, whose pool shuffle is fastutil's n
> draws, and has no start jigsaw or distance). Pools, elements, templates and the pieces themselves are Core's.

### `CityLiquids`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityLiquids.java`

> No liquid in an ancient city's space, as in 26.3. There the city's {@code beard_box} is in the noise, the deep
> dark's aquifer holds no fluid, its biome has no lakes and no springs, and the carvers fill with lava only at and
> below y -56. 1.12.2's generation around a city in 1.12 terrain (vanilla's and RTG's alike) has three things 26.3
> does not:
>
> <ul>
>   <li>1.12.2's carvers ({@code MapGenCaves}, {@code MapGenRavine}) fill with lava up to y 10, which is 1.19's -49
>       moved up by {@link DeepDark#SHIFT}: the bottom of every city (y 8 here) stands in it. Around a city, the
>       carvers' lava above y {@link #LAVA_LEVEL} (1.19's -56) becomes the air a 1.19 carver leaves there
>       ({@link Carvers}, after each carver, in the chunk's primer).</li>
>   <li>Springs ({@code WorldGenLiquids}) and lakes ({@code WorldGenLakes}), 1.12.2's and RTG's: none whose liquid
>       could reach a city (patches P19 and P20, {@link #springBlock} and {@link #lakeHeight}).</li>
>   <li>Anything else that left liquid in the cavern before the city is built (another mod's pond): the populate-time
>       carve clears it with the rock ({@link CityBeard}).</li>
> </ul>
>
> <p>1.18 terrain (Caves &amp; Cliffs') has 1.18's carvers and features, so none of this applies there.

### `CityPiece`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityPiece.java`

> A piece of an ancient city: Core's jigsaw piece, placed here so the city's processor lists run as 1.19's do
> ({@link CityProcessors}: Core 1.1.0 reads {@code block_rot} without its {@code rottable_blocks} and has no
> {@code protected_blocks}), and the {@code ancient_city/sculk} pool's feature element places 1.19's
> {@code sculk_patch_ancient_city} (stream S's {@link SculkPatch#ANCIENT_CITY}).
>
> <p>As 1.19's {@code PoolElementStructurePiece} it tells the terrain how it meets the ground
> ({@link TerrainAdaptation.AdaptingPiece}: its projection, ground level delta and jigsaw junctions), so a terrain
> that adapts to structures carves the city's {@code beard_box} around it.

### `CityProcessors`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityProcessors.java`

> 1.19.2's three ancient city processor lists ({@code ProcessorLists}), each in its order:
>
> <ul>
>   <li>{@code ancient_city_start_degradation}: the rule below, then {@code protected_blocks}.</li>
>   <li>{@code ancient_city_generic_degradation}: {@code block_rot} of {@code #ancient_city_replaceable} at integrity
>       0.95, the rule, {@code protected_blocks}.</li>
>   <li>{@code ancient_city_walls_degradation}: as generic, with deepslate tile slabs 30% gone too.</li>
> </ul>
> The rule: 30% of deepslate bricks cracked, 30% of deepslate tiles cracked, 5% of soul lanterns gone (the first rule
> a block matches wins). {@code protected_blocks} leaves {@code #features_cannot_replace} in the world alone.

## com.canoestudio.retrofuturethewildupdate.frog

### `AnimationClock`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/AnimationClock.java`

> 1.19's {@code AnimationState}: when an entity animation started and how far it has run, in milliseconds
> at 20 ticks a second. Plain data, so the entity can hold it on both sides; only the client advances it.

### `AxolotlPrey`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/AxolotlPrey.java`

> 22w11a: axolotls hunt tadpoles. 1.19 adds the tadpole to {@code #axolotl_hunt_targets}, so a tadpole is prey
> like a fish: attacked in water, then two minutes of hunting cooldown.
>
> <p>The axolotl is Caves &amp; Cliffs Backport's, whose hunt targets are its config list
> {@code axolotls.huntTargets} of registry names. The tadpole is added to that list when C&amp;C is installed,
> by reflection (this mod never links against C&amp;C), and again after C&amp;C's config screen re-reads the
> list from its file.

### `BlockFroglight`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/BlockFroglight.java`

> Ochre, verdant and pearlescent froglights: 1.19's {@code RotatedPillarBlock} with hardness and resistance
> 0.3, light 15, the froglight sounds, any tool. Placed along an axis as logs are.
>
> <p>Map colors: 1.19's {@code SAND}, {@code GLOW_LICHEN} and {@code COLOR_PINK}; 1.12.2 has no glow lichen
> color, so verdant takes the nearest one it has ({@code SILVER}).

### `BlockFrogspawn`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/BlockFrogspawn.java`

> Frogspawn, as 1.19.2's {@code FrogspawnBlock}.
>
> <ul>
>   <li>Sits on a water source with nothing liquid in its own space; anything else around it and it is
>       gone (no drop).</li>
>   <li>Hatches 3600 to 11999 ticks after it is placed: it breaks, plays the hatch sound and lets out 2 to 5
>       tadpoles into the water below, each facing a random way, kept from despawning.</li>
>   <li>A falling block landing in it breaks it; nothing else does (1.19 has no other entity break it).</li>
>   <li>Broken instantly, drops nothing even with Silk Touch; no collision, 1.5 pixels high.</li>
> </ul>

### `EntityFrog`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/EntityFrog.java`

> The frog, as 1.19.2's {@code Frog} and {@code FrogAi}.
>
> <h2>Numbers</h2>
> 10 health, 10 attack damage, movement speed 1 (x 0.1 on land and x 0.02 in water through
> {@link SmoothSwimMoveHelper}), 0.5 x 0.5, steps up a full block, breathes underwater, is not pushed by
> water, takes 5 less fall damage, never a baby. Breeds with slimeballs: the pair's mother becomes pregnant
> (no child is born) and lays frogspawn on water next to land. Water costs 4 to path through, trapdoors are
> avoided.
>
> <h2>Behavior</h2>
> 1.19's brain picks one activity a tick, the first of: <b>tongue</b> (has an attack target), <b>lay spawn</b>
> (pregnant), <b>long jump</b> (no tempting player, no partner, jump cooldown over, on land), <b>swim</b>
> (in water), <b>idle</b>. Here the activity is worked out on the entity's tick ({@link #activity()}) and
> each task in {@link FrogAi} runs only in its own activities. Timers live in {@link FrogMemory} and here.
>
> <h2>Two navigators</h2>
> 1.12.2 has no amphibious navigator. The frog walks (and paddles along the surface) with a ground
> navigator that may swim, and swims underwater with a second, water-only navigator used by its random
> swimming; the move helper follows whichever has a path.

### `EntityTadpole`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/EntityTadpole.java`

> The tadpole, as 1.19.2's {@code Tadpole} (an {@code AbstractFish}).
>
> <ul>
>   <li>6 health, 0.4 x 0.3, speed 1 (x 0.02 in water); swims at random, follows a player holding a
>       slimeball, panics when hurt; flops and slowly suffocates out of water (1.12.2's water-mob air, as
>       1.19's).</li>
>   <li>Grows into a frog 24000 ticks after it hatched (its {@code Age}); the frog's variant comes from the
>       biome it grows up in, and it keeps the tadpole's name and NoAI. Feeding a slimeball takes off 10% of
>       the time left.</li>
>   <li>A water bucket picks it up into a bucket of tadpole that keeps its age. It never despawns and drops
>       no experience.</li>
>   <li>26.1's age lock ({@link AgeLockable}, held by Game Drops Backport's golden dandelion): a locked tadpole
>       stays at its age (the lock puts it back to 0), refuses slimeballs, and its bucket keeps the lock
>       ({@code AgeLocked}), as 26.3's {@code Tadpole}.</li>
> </ul>

### `FilledBucketTrigger`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FilledBucketTrigger.java`

> {@code retrofuturethewildupdate:filled_bucket}: 1.13's {@code minecraft:filled_bucket} (an {@code item} predicate),
> which 1.12.2 does not have and 1.19's <i>Bukkit Bukkit</i> uses for the bucket of tadpole.

### `FrogAi`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogAi.java`

> Frogs' and tadpoles' behaviors: 1.19.2's {@code FrogAi}, {@code TadpoleAi} and the brain behaviors they
> use, as 1.12.2 tasks. Each frog task runs only in its own activities ({@link EntityFrog#activity()}).
>
> <p>Mutex bits: 1 movement, 2 looking.

### `FrogContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogContent.java`

> Frogs, tadpoles, frogspawn, froglights and the bucket of tadpole.
>
> <p>Entities {@code retrofuturethewildupdate:frog} (id 5) and {@code tadpole} (id 6), tracked within 160 blocks
> (1.19's tracking range 10) every 3 ticks, with 1.19's spawn eggs. Where frogs spawn and which variant they
> are is {@link FrogSpawns}. A small magma cube a frog eats drops the froglight of the frog's variant and
> nothing else; a small slime drops exactly one slimeball (1.19's loot tables).

### `FrogLeashTrigger`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogLeashTrigger.java`

> {@code retrofuturethewildupdate:leashed_frog}: a player put a lead on a frog, optionally of one {@code variant}
> ({@code "minecraft:warm"}...). 1.12.2 has no {@code player_interacted_with_entity} trigger, which 1.19's
> <i>When the Squad Hops into Town</i> uses with a lead and each variant; this trigger stands in for it.

### `FrogMemory`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogMemory.java`

> What 1.19's brain remembers for a frog or a tadpole, kept as plain fields and counted down on the
> entity's own tick (never inside a task's {@code shouldExecute}, which a busy task list may not ask).

### `FrogSpawns`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogSpawns.java`

> Every rule about where frogs come from, in one place, so other terrain (the mangrove swamp stream, or a
> mod that replaces the overworld's biomes with 1.18's) can hook in by calling {@link #addSpawns(Biome)}
> for its own biomes.
>
> <h2>Variants</h2>
> 1.19 picks a frog's variant from the biome it is created in (spawned, hatched from a spawn egg, or grown
> from a tadpole): its {@code #spawns_cold_variant_frogs} biome tag gives cold frogs, then
> {@code #spawns_warm_variant_frogs} warm ones, everything else temperate. Biomes are matched by their name
> in any namespace, so 1.12.2's names (ice_flats, mesa, hell...) and 1.19's (snowy_slopes, grove,
> mangrove_swamp...) both work, whichever mod registers them. A biome in neither list falls back to Forge's
> biome dictionary: {@code SNOWY} or {@code END} is cold, {@code HOT} or {@code NETHER} warm.
>
> <h2>Spawning</h2>
> As 1.19's swamp and mangrove swamp: creature category, weight 10, groups of 2 to 5, standing on grass,
> mud, mangrove roots or muddy mangrove roots, at a light level above 8.

### `FrogVariant`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogVariant.java`

> 1.19's three frog variants, saved as 1.19 saves them ({@code variant: "minecraft:warm"}).
>
> <p>Each one has the froglight it drops when it eats a small magma cube: temperate frogs ochre, warm frogs
> pearlescent, cold frogs verdant.

### `ItemFrogspawn`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/ItemFrogspawn.java`

> 1.19's {@code PlaceOnWaterBlockItem} for frogspawn: aimed at a water source with air above, it places
> the frogspawn on the water, as a lily pad is placed. Used on a block it does nothing.

### `ItemTadpoleBucket`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/ItemTadpoleBucket.java`

> The bucket of tadpole: 1.19's {@code MobBucketItem}. Emptied like a water bucket, it places water and lets
> out the tadpole it holds, with its age and the data a bucket keeps (name, NoAI, Silent, NoGravity, Glowing,
> Invulnerable, Health). Stacks to 1. A dispenser empties it the same way and keeps the empty bucket.

### `SmoothSwimMoveHelper`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/SmoothSwimMoveHelper.java`

> 1.19's {@code SmoothSwimmingMoveControl}, which frogs and tadpoles use on land and in water.
>
> <p>While the mob has a path it turns toward the next point (at most {@code maxTurnY} degrees a tick) and
> moves at speed x {@code outsideWaterSpeed} on land, or in water at speed x {@code inWaterSpeed}, pitched
> toward the point (at most {@code maxTurnX} degrees) so it swims up and down. In water it drifts up by
> 0.005 a tick. Unlike 1.12.2's own move helper it never jumps: these mobs step up whole blocks instead.

无类级注释：`FrogSounds`

## com.canoestudio.retrofuturethewildupdate.frog.client

### `Keyframes`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/client/Keyframes.java`

> 1.19's keyframe animations ({@code AnimationDefinition}, {@code KeyframeAnimations}) for our models.
>
> <p>The keyframes themselves are data: {@code tools/frogs/generate.py} reads 1.19.2's animation definitions
> into {@code assets/retrofuturethewildupdate/animations/<entity>.json}, already in model units (positions in pixels
> with y flipped, rotations in radians, scales as the amount added to 1), as 1.19's {@code posVec},
> {@code degreeVec} and {@code scaleVec} make them. Interpolation is linear or Catmull-Rom, as 1.19's.

### `Part`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/client/Part.java`

> A model part as 1.19's {@code ModelPart}: a pose it resets to before each frame's animation, a scale
> (1.12.2's parts have none), and 1.19's rotation order (x, then y, then z, applied as one quaternion),
> so keyframe animations made for 1.19's models look as they do there.

无类级注释：`FrogClient`、`ModelFrog`

## com.canoestudio.retrofuturethewildupdate.goat

### `GoatCondition`

`src/main/java/com/canoestudio/retrofuturethewildupdate/goat/GoatCondition.java`

> The condition {@code retrofuturethewildupdate:goats}: true when our goat is registered (goats on, Caves &amp; Cliffs absent).
>
> <p>The boat advancement carries it, because it has no item of ours an {@code item_exists} condition could
> test. Forge finds this class through {@code advancements/_factories.json}; a condition registered from
> code would be lost, because Forge clears its condition table each time it loads advancements.

### `GoatContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/goat/GoatContent.java`

> Stream Gt: goats, for goat horns.
>
> <p>Caves &amp; Cliffs owns goats (family rule 1). Until Backport Core 1.6.0 this mod carried a copy of its goat for
> games without it ({@code retrofuturethewildupdate:goat}); the goat is Core's now ({@code retrofuturecore:goat}, Core's
> {@code goat.Goats}), so this only asks Core for it with this mod's settings. With Caves &amp; Cliffs installed its
> settings win, as they did when the copy stood aside. A world's {@code retrofuturethewildupdate:goat} and its sound events
> become Core's as it loads, with every saved tag.
>
> <p>What 1.19 added to the goat stays this mod's: a ram into a {@code #snaps_goat_horn} block breaks off a horn
> ({@code items.GoatHorns}, handed to Core as its horn snapping rule).

## com.canoestudio.retrofuturethewildupdate.items

### `Discovery`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/Discovery.java`

> 1.19's {@code isDiscoverable} and {@code isTradeable} for enchantments 1.12.2 has no flag for: Swift Sneak.
>
> <ul>
>   <li><b>{@code enchant_randomly} without a list</b> (mineshaft, temple, mansion books...) picks any
>       enchantment in 1.12.2. Every such function in every loot table is swapped, as the table loads, for one
>       that does the same but skips hidden enchantments, as 1.19's skips undiscoverable ones. A function that
>       names its enchantments (the ancient city's Swift Sneak book) is left alone.</li>
>   <li><b>Trades</b>: 1.12.2's librarian (and Village &amp; Pillage's, which uses the same trade) picks any
>       enchantment. Before a merchant's trades are shown, a book offering a hidden enchantment is re-rolled in
>       place with 1.12.2's own book formula over the tradeable ones, so the offer the player sees never names
>       it. The trade objects are left as they are.</li>
> </ul>

### `EnchantmentSwiftSneak`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/EnchantmentSwiftSneak.java`

> 1.19's Swift Sneak: leggings, levels I-III, very rare, enchantability 25 per level to 50 more.
>
> <p>1.19 marks it treasure, not tradeable and not discoverable: enchanting tables, {@code enchant_with_levels}
> loot (fishing among it) and random enchanting never pick it, librarians never sell it, and it is only found
> where a loot table names it (ancient cities). 1.12.2 has the treasure flag only:
> <ul>
>   <li>not discoverable at the enchanting table or by {@code enchant_with_levels}: both go through
>       {@code EnchantmentHelper.getEnchantmentDatas}, which asks {@link #canApplyAtEnchantingTable} and, for
>       books, {@link #isAllowedOnBooks}; both are false. An anvil asks {@link #canApply}, which Forge routes
>       through {@code canApplyAtEnchantingTable}; here it asks the item instead, so a book still goes onto
>       leggings;</li>
>   <li>not by {@code enchant_randomly} without a list, nor in trades: {@link Discovery}.</li>
> </ul>

### `GoatHorns`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/GoatHorns.java`

> Goat horns from goats.
>
> <h2>For any goat (the API)</h2>
> {@link #create} is 1.19's {@code Goat.createHorn}: a regular goat's horn is one of the four regular
> instruments, a screaming goat's one of the four screaming ones, the same one every time for one goat (seeded
> by its UUID). {@link #drop} throws it as 1.19's {@code dropHorn} does. This is the supplier side of
> {@code docs/CORE_REQUESTS.md} request 6; a goat that knows nothing of this mod can also make the stack by name:
> {@code retrofuturethewildupdate:goat_horn} with an {@code instrument} string tag.
>
> <h2>The goat</h2>
> The goat is Backport Core's since Core 1.6.0, with or without Caves &amp; Cliffs. 1.19's horn snapping is this
> mod's: {@link #RULE}, which Core's goat runs each tick. (Until 1.3.0 this class ran it from outside on either
> family goat, found by name, through reflection.)

### `Instrument`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/Instrument.java`

> 1.19's eight goat horn instruments ({@code Instruments}): each plays its own sound
> ({@code item.goat_horn.sound.0} to {@code .7}), for 140 ticks, heard 256 blocks away.
>
> <p>The first four are {@code #regular_goat_horns}, the last four {@code #screaming_goat_horns}. A horn
> keeps its instrument as 1.19's does, in the {@code instrument} tag as a namespaced id
> ({@code "minecraft:ponder_goat_horn"}); a bare name reads the same way.

### `ItemDescribed`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemDescribed.java`

> An item with a gray description line under its name: 1.19's {@code DiscFragmentItem}
> ({@code item.minecraft.disc_fragment_5.desc}, "Music Disc - 5").

### `ItemGoatHorn`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemGoatHorn.java`

> 1.19's goat horn ({@code InstrumentItem} over {@code #goat_horns}).
>
> <p>Used, it plays its instrument's sound for everyone within 256 blocks (volume 256 / 16, 1.12.2's
> attenuation scales the same way), emits {@code instrument_play}, and puts every goat horn on a 140-tick
> cooldown (1.19's cooldown is per item, so one horn blocks them all). It is "used" for those 140 ticks, as
> 1.19's, which slows the player as any item in use does.

### `ItemMusicDisc`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemMusicDisc.java`

> Music disc 5 on 1.12.2's own record item, so the jukebox, the "Now Playing" line, the tooltip, the rare name
> color and the record stat are vanilla's. Its description line is {@code item.record.5.desc}, as 1.12.2's
> records name theirs.
>
> <p>1.19's disc 5 gives a comparator signal of 15. 1.12.2's jukebox works the signal out from the item id, right
> only for vanilla's twelve discs; the value is kept here under the name the family's discs use
> ({@code comparatorSignal()}), for the jukebox patch that reads it.

### `ItemsContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemsContent.java`

> Stream I: the recovery compass, echo shards, music disc 5 and its fragments, goat horns and Swift Sneak.
>
> <p>1.19.2's numbers: echo shards, fragments and compasses stack to 64; the disc and horns to 1; the disc is rare
> (1.12.2's records are). Recipes: the recovery compass is a compass ringed by eight echo shards, disc 5 nine
> fragments (both shaped, as 1.19's).

### `ItemsLoot`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemsLoot.java`

> Every loot this stream adds, in one place.
>
> <ul>
>   <li><b>Pillager outposts</b> (Village &amp; Pillage's {@code retrofuturevillageandpillage:chests/pillager_outpost}, by
>       name): 1.19's goat horn pool, one roll of 0-1 of a regular goat horn.</li>
>   <li><b>Ancient-city loot</b> (echo shards, disc fragments, Swift Sneak books) is in the ancient cities' own chests,
>       stream DD's {@code deepdark.AncientCityLoot}; the temporary stronghold and dungeon fallback is gone with them.</li>
>   <li>Every table: list-less random enchanting skips Swift Sneak ({@link Discovery}).</li>
> </ul>

### `LastDeathLocation`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/LastDeathLocation.java`

> 1.19's per-player last death location ({@code Player.lastDeathLocation}), which the recovery compass points to.
>
> <p>Set where the player dies (their block position, in their dimension), copied to the respawned player as
> 1.19's {@code restoreFrom} copies it, saved with the player (in Forge's player data as
> {@code LastDeathLocation: {dimension, pos: [x, y, z]}}, 1.19's tag with 1.12.2's numeric dimension), and sent to
> the player's own client on login, respawn and dimension change, as 1.19's login and respawn packets carry it.
> Other players' locations never reach a client, as in 1.19.

### `SetInstrument`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/SetInstrument.java`

> 1.19's {@code set_instrument} loot function: a random instrument from one of the instrument tags.
>
> <p>In a loot table: {@code {"function": "retrofuturethewildupdate:set_instrument", "options": "#minecraft:regular_goat_horns"}}
> ({@code #minecraft:screaming_goat_horns}, {@code #minecraft:goat_horns}).

## com.canoestudio.retrofuturethewildupdate.items.client

### `ItemsClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/client/ItemsClient.java`

> Stream I's client side: the recovery compass's needle, the goat horn's {@code tooting} model, the last death
> location from the server, and Swift Sneak's sneaking speed.

### `RecoveryCompassAngle`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/client/RecoveryCompassAngle.java`

> The recovery compass's {@code angle}: 1.19's {@code CompassItemPropertyFunction} with the
> {@code getLastDeathLocation} target.
>
> <p>Held by the local player in the dimension where they last died, it points there, swinging toward it with
> 1.19's wobble; anywhere else, with no death, held by anyone else or in an item frame, it spins (1.19's random
> wobble plus a per-entity offset). An item with no holder and no frame shows 0.

## com.canoestudio.retrofuturethewildupdate.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturethewildupdate/lookfeel/LookAndFeel.java`

> Stream Lf: 1.19.x's look and feel, the changes 1.19 to 1.19.4 made beyond their content. Backport Core owns every
> piece only one version can have at a time (the panorama, the splash list, the menu music, the options screens, the
> F3 keys, changed defaults) and shows the newest installed version's; this class declares 1.19 to 1.19.4 installed and
> hands Core what is this mod's own.
>
> <ul>
>   <li>1.19 (22w15a): the mangrove swamp panorama, with 1.19.4's overlay (unchanged since 1.16: one clear pixel);</li>
>   <li>menu music (22w16a, 22w17a): <i>Aerie</i>, <i>Firebugs</i> and <i>Labyrinthine</i> join the title screen's
>       pool, and the five tracks 1.18 put there leave it (Caves &amp; Cliffs' names: a removal of a track that is not
>       installed is nothing);</li>
>   <li>Darkness Pulsing (22w12a, Accessibility Settings): the scale the warden stream's Darkness reads.</li>
> </ul>
> The rest of 1.19.x's look and feel is Backport Core's own since Core 1.4.7 ({@code presentation.versions.Look119}:
> the title logo, the Mojang Studios logo, the button, check box and creative tab textures, the Accessibility icon, the
> multiplayer warning, the splashes, vanilla's text, F3 + F's removal and the F3 "Allocation rate" line, Auto-Jump off,
> Damage Tilt, Glint Speed and Glint Strength with their patches), so that any 1.19 or later backport has it.

## com.canoestudio.retrofuturethewildupdate.mangrove

### `BlockMangroveLeaves`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockMangroveLeaves.java`

> Mangrove leaves.
>
> <p>Vanilla's {@link BlockLeaves} underneath, so decay, shearing, fancy and fast graphics and every
> leaf check in other mods work as an oak leaf's. What 1.19 changes:
> <ul>
>   <li><b>No sapling drop</b>: mangrove leaves drop only sticks (1-2, at 1.19's chances by Fortune:
>       2%, 2.2%, 2.5%, 3.3%, 10%); the propagule grows hanging under them instead.</li>
>   <li><b>Bone meal</b> on leaves with air below grows a new hanging propagule (age 0) under them.</li>
>   <li>They hold a water source ({@link Waterloggable}, with Fluidlogged API), as every 1.19 leaf does.</li>
>   <li>Tinted with 1.19's fixed mangrove color, {@code 0x92C648} (client).</li>
>   <li><b>Decay at 1.19's range</b>: a mangrove canopy spreads up to 6 blocks from its logs, past
>       1.12.2's 4-block leaf rule, so these leaves use 1.19's: they stay while a log is within 6 steps
>       through leaves. A changed neighbor starts the check (1.19 updates leaf distances the same way), so
>       cutting a tree down still takes all of its canopy with it.</li>
> </ul>
> The two decay properties are vanilla's and are left out of the blockstate file, as vanilla's are.

### `BlockMangroveLog`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockMangroveLog.java`

> Mangrove log, mangrove wood, stripped mangrove log and stripped mangrove wood.
>
> <p>All four extend vanilla's {@link BlockLog}, so leaves next to them do not decay, breaking one starts
> nearby leaves decaying, and every mod that looks for logs finds them. 1.19 puts all four in its
> {@code logs} tag, as here.
>
> <p>One property, {@code axis} ({@code x}, {@code y}, {@code z}, and 1.12.2's {@code none}, which nothing
> in survival reaches), in vanilla logs' metadata bits 2-3.
>
> <p>1.19's numbers: hardness 2 and blast resistance 2 (vanilla log's); map color red, except the
> unstripped log's bark sides, which are podzol (1.12.2's {@link MapColor#OBSIDIAN}). 1.19's mangrove
> wood block is red all round.

### `BlockMangroveRoots`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockMangroveRoots.java`

> Mangrove roots and muddy mangrove roots.
>
> <h2>Mangrove roots</h2>
> 1.19: wood material (axe), hardness and resistance 0.7, podzol map color, see-through like leaves
> (cutout), never suffocating or blocking sight, and two roots stacked hide the faces between them
> (vertically only). They still conduct redstone and hold blocks as a full block, as 1.19's do.
> They hold water ({@link Waterloggable}, with Fluidlogged API), and a tree grown in water keeps it around them.
> The destroy crack covers every layer of the model, as 1.19's does ({@link RootsCrack}).
>
> <h2>Muddy mangrove roots</h2>
> A rotated pillar of dirt material (shovel), hardness 0.7: mud and roots, crafted shapeless.

### `BlockPottedPropagule`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockPottedPropagule.java`

> {@code potted_mangrove_propagule}: a flower pot holding a propagule.
>
> <p>1.12.2's flower pot keeps its plant in a tile whose contents are drawn from a fixed list, so it cannot
> show a new plant. As in 1.13+, where every potted plant is its own block, a propagule put into an empty
> vanilla pot turns the pot into this block; taking it out (an empty hand) turns it back into the empty
> vanilla pot. Breaking it drops the pot and the propagule.

### `BlockPropagule`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockPropagule.java`

> The mangrove propagule: 1.19's sapling for mangroves, standing on the ground or hanging from leaves.
>
> <h2>States</h2>
> {@code hanging}, {@code age} 0-4 and {@code stage} 0-1, as 1.19 (the blockstate file names hanging and
> age; stage is left out, as vanilla leaves a sapling's out). A standing propagule is always age 4 - that is
> what 1.19 places - and grows in two stages like any sapling. A hanging one grows from age 0 to 4 under
> mangrove leaves, one age per random tick, and drops itself only when fully grown.
>
> <p>Metadata: standing {@code 0 + stage}; hanging {@code 8 + age}.
>
> <h2>Growing</h2>
> Standing: 1 in 7 random ticks advances it, with no light check (1.19 overrides the sapling's); bone meal
> advances it 45% of the time; the second advance grows a mangrove (85% the tall kind). Hanging: random
> ticks and bone meal add an age until 4; a hanging propagule never grows a tree.
>
> <h2>Where it stands</h2>
> 1.19's {@code dirt} tag plus farmland and clay: grass, dirt, coarse dirt, podzol, mycelium, farmland, clay,
> and by name our mud and muddy mangrove roots and Caves &amp; Cliffs' rooted dirt and moss. It can be placed
> in water, and keeps a water source ({@link Waterloggable}, with Fluidlogged API), standing or hanging, as 1.19's.
> Grown into a tree, it leaves its water where it stood, as 1.19's sapling growth does.

### `MangroveBuilding`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/MangroveBuilding.java`

> The mangrove wood set's building blocks: each a subclass of the vanilla class oak's is, built with
> oak's material, hardness and sounds, so everything they do is vanilla's own code. 1.19 colors them
> all red on maps (mangrove planks' color). Their constructors are protected, hence one small subclass
> each.

### `MangroveContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/MangroveContent.java`

> The mangrove wood set: logs, wood, stripped forms, planks, stairs, slab, fence, fence gate, door,
> trapdoor, button, pressure plate, sign, leaves, propagule (and its potted form), roots and muddy roots.
>
> <h2>Numbers</h2>
> 1.19.2's {@code Blocks}, {@code FireBlock}, furnace fuel table, composter table and loot tables: see
> each block's class and {@code docs/streams/mangrove.md}.
>
> <h2>Switched off</h2>
> With {@code mangrove.enabled} off nothing is registered and every lookup here returns null.

### `MangroveSign`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/MangroveSign.java`

> The mangrove sign: standing and wall blocks, the item, and the tile.
>
> <p>Both blocks extend vanilla's sign blocks, so placement, popping off, rotation and the outline are an
> oak sign's. The tile is a vanilla {@link TileEntitySign} under its own class: the editing screen, its
> packets, commands in sign text and the family's sign dyeing all check {@code instanceof TileEntitySign},
> and a tile class can have only one renderer, which is how this one draws the mangrove texture.
>
> <p>1.19's numbers: hardness 1, wood sounds, mangrove log's map color (podzol); the item stacks to 16.

### `RootsCrack`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/RootsCrack.java`

> The destroy crack on mangrove roots, drawn as 1.19 draws it.
>
> <h2>Why roots need this</h2>
> Mangrove roots are see-through, with layers inside the block: the two crossed planes and the inner sides of the
> six walls, all seen through the holes of the near walls. 1.19 draws the crack on every layer: its crumbling pass
> writes color only, so no crack quad hides another. 1.12.2's pass ({@code RenderGlobal.drawBlockDamageTexture})
> also writes depth, and it draws the model's quads in a fixed order: the down, up, north, south, west and east
> buckets, then the unculled quads. A crack quad behind one drawn before it fails the depth test. The crossed planes
> come last, so they never get the crack, and the far inner walls get it from some sides but not others.
>
> <h2>What this does</h2>
> During the crack pass only, the block gives its model the camera position and the sides it would draw
> ({@link #VIEW}, from {@code getExtendedState}). The model then returns every quad it would draw as unculled quads,
> each split into quarters (so the crossed planes no longer cross each other), each drawn before the quads in front
> of it ({@link #order}). Each layer then passes the depth test where 1.19's would. The quarters also take 1.19's crack coordinates
> ({@code SheetedDecalTextureGenerator}: projected from the block position along the face's direction), not the
> model's own UVs. The chunk render (and everything else) gets the model's quads as they are.
>
> The geometry here is plain math, so the headless self-test runs it on a dedicated server.

### `WorldGenMangroveTree`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/WorldGenMangroveTree.java`

> 1.19's mangrove and tall mangrove trees: roots arching down from a raised trunk, branching logs, a loose
> canopy, vines, hanging propagules and now and then a bee nest.
>
> <p>The rules and numbers are 1.19's {@code TreeFeatures.MANGROVE} and {@code TALL_MANGROVE}, rewritten
> for 1.12.2's world: an upwards-branching trunk (2+0..1+0..4 logs, tall 4+0..1+0..9; a branch from 50% of
> logs), random-spread foliage (70 tries within 2 blocks across and 1 up or down of each branch end), the
> mangrove root placer (trunk raised 1-3 blocks, tall 3-7; roots grow down and out until they reach
> ground, at most 15 long, skewing outwards past 5 blocks; in mud they become muddy roots), moss carpet on
> half the roots' tops (Caves &amp; Cliffs' carpet, when installed), vines on 12.5% of leaf sides, hanging
> propagules under 14% of leaves with two air blocks below, and a bee nest on 1% of trees (Buzzy Bees',
> when installed; empty, since its bees are its own).
>
> <p>Like 1.19's, a tree whose roots find no ground within reach is not placed at all; anything else
> places what fits.
>
> <p>Water (with Fluidlogged API): roots placed where there is any water hold a source (1.19's {@code
> RootPlacer}: {@code FluidTags.WATER}), leaves keep a water source they are placed into (its {@code
> FoliagePlacer}: a source only), and logs replace water as 1.19's do. Without Fluidlogged API every one of them
> replaces the water.

## com.canoestudio.retrofuturethewildupdate.mangrove.client

### `MangroveClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/client/MangroveClient.java`

> The mangrove set's client side: the sign renderer, the leaves' fixed tint and their fancy/fast switch, and the
> roots' crack ({@link RootsCrackModel}).
> Forge loads this class only on the client.

### `MangroveSignRenderer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/client/MangroveSignRenderer.java`

> Draws mangrove signs with 1.19's texture.
>
> <p>Vanilla's sign renderer tells a standing sign from a wall sign by comparing the block to
> {@code Blocks.STANDING_SIGN}, so it would hang every mangrove sign off its post. This draws the same model
> the same way, with that test made an {@code instanceof}. The sign editing screen makes the same
> comparison when it turns the sign to face the player; for a standing sign it applies the wall angle for
> the sign's metadata, which this undoes while the screen is drawing it.

### `RootsCrackModel`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/client/RootsCrackModel.java`

> Mangrove roots' block model, with the crack's quads for {@link RootsCrack}: for a state carrying a
> {@link RootsCrack.View} (the crack pass only), every quad the block draws from that view, quartered, farthest
> first, all unculled, with 1.19's crack coordinates. Any other state gets the model as it is.

## com.canoestudio.retrofuturethewildupdate.mud

### `BlockMud`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mud/BlockMud.java`

> Mud: a dirt-like block (shovel, hardness 0.5) whose collision box is 14 pixels high, so things sink in a
> little, as soul sand's 14 pixels do but without slowing anyone. It still holds blocks, conducts redstone
> and suffocates as a full block, and mobs never path across it (1.19's {@code isPathfindable} false).
>
> <h2>Drying into clay</h2>
> 1.19: mud on top of a block that a pointed dripstone hangs from turns into clay, from the dripstone's own
> random tick (each stalactite segment 17.6% per tick, never in the Nether). Pointed dripstone is Caves &amp;
> Cliffs'; its random tick is not ours to add to, so mud does the same from its own random tick: with
> {@code n} stalactite segments under its support, 1 - (1 - 0.17578125)^n per tick, which is the rate the
> segments' ticks give together.

### `MudContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mud/MudContent.java`

> Mud, packed mud, mud bricks, and mud brick stairs, slab and wall.
>
> <p>1.19.2's numbers: mud is dirt's (hardness 0.5, shovel); packed mud hardness 1, resistance 3 (shovel,
> as dirt's); mud bricks, stairs, slab and wall hardness 1.5, resistance 3, pickaxe. Mud comes from a water
> bottle used on dirt, coarse dirt or Caves &amp; Cliffs' rooted dirt, by a player or a dispenser.

## com.canoestudio.retrofuturethewildupdate.music

### `BiomeMusic`

`src/main/java/com/canoestudio/retrofuturethewildupdate/music/BiomeMusic.java`

> 1.19's biome music (22w16a): the swamp and the mangrove swamp play {@code music.overworld.swamp} (<i>Aerie</i>,
> <i>Firebugs</i>, <i>Labyrinthine</i>), the deep dark {@code music.overworld.deep_dark} (<i>Ancestry</i>), each
> as 1.19's {@code Musics.createGameMusic}: 10 to 20 minutes apart, never cutting off another track. The tracks and
> volumes are 1.19.4's {@code sounds.json} (0.4 for the swamp's three, since 1.19.3; 1.0 for <i>Ancestry</i>).
>
> <p>The choosing rule alone lives here, in common code, so the server-side self-test checks it; the client hands
> it to Backport Core's music ticker as the step "1.19 biome music" ({@code music.client.BiomeMusicClient}).
>
> <p>Where: 1.19 reads the biome at the camera's block. In a world with Caves &amp; Cliffs' 1.18 terrain that is its
> client copy of the 3D biomes ({@code terrain.ClientBiomes}, by reflection), which is the only place the deep
> dark exists; anywhere else the column's biome (Backport Core's {@code UndergroundBiomes.biomeAt}): 1.12.2's
> swamp and swamp hills, which 1.18 folded into the swamp, and the mangrove swamp.

## com.canoestudio.retrofuturethewildupdate.music.client

### `BiomeMusicClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/music/client/BiomeMusicClient.java`

> 1.19's biome music as Backport Core's music step "1.19 biome music", after 1.13's underwater music, 1.16's
> nether and 1.18's biomes (Caves &amp; Cliffs). The rule is {@link BiomeMusic#choose}.

## com.canoestudio.retrofuturethewildupdate.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturethewildupdate/network/NetworkHandler.java`

> The mod's one network channel.
>
> <h2>Packet ids</h2>
> Each stream owns a block of five ids (see {@code docs/PLAN.md}) and registers its packets here, inside
> its own block, so two streams can never pick the same number and merges stay mechanical:
>
> <pre>
>   0-4   common          25-29 sculk         50-54 changes
>   5-9   vibrations      30-34 frogs         55-59 swamp
>   10-14 mangrove        35-39 allay         60-64 deep dark
>   15-19 mud             40-44 warden        65-69 waterlogging
>   20-24 boats           45-49 items
> </pre>
>
> <p>The channel name is short because Forge caps channel names at 20 characters, one fewer than the
> mod id.

## com.canoestudio.retrofuturethewildupdate.sculk

### `BlockSculk`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculk.java`

> Sculk: 1.19.2's {@code SculkBlock}. Hardness 0.2; with Silk Touch drops itself, otherwise 1 experience.
>
> <p>Charges pass through it, and on it they are spent: one in {@code chargeDecayRate} steps, outside the no-growth
> radius and where fewer than three sensors or shriekers stand within 4 blocks (and 2 above), a charge of at least
> {@code rand(growthSpawnCost)} grows a sensor (or, one time in 11, a shrieker) on top and pays the cost; otherwise
> one step in {@code additionalDecayRate} it decays, more the farther it is from the catalyst.

### `BlockSculkCatalyst`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculkCatalyst.java`

> The sculk catalyst: 1.19.2's {@code SculkCatalystBlock}. Hardness 3, resistance 3, light 6; with Silk Touch drops
> itself, otherwise 5 experience (**now:** 1.19.1). Its tile entity hears mobs die within 8 blocks
> ({@link TileSculkCatalyst}); each one makes it bloom for 8 ticks with souls and a sound.

### `BlockSculkSensor`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculkSensor.java`

> The sculk sensor: 1.19.2's {@code SculkSensorBlock}. Half a block high, hardness 1.5, light 1; with Silk Touch
> drops itself, otherwise 5 experience. Hears vibrations within 8 blocks ({@link TileSculkSensor}).
>
> <p>{@code sculk_sensor_phase}: {@code inactive} -> heard something -> {@code active} for 40 ticks, giving off
> redstone power from 15 (right next to it) down to 1 (8 blocks away) -> {@code cooldown} for 1 tick -> inactive.
> A comparator reads the last vibration's frequency (current Java's, 1-15) while it is active. Stepping on it
> activates it at full power, sneaking or not; a warden stepping on it does not.
>
> <p>It holds a water source ({@link Waterloggable}, with Fluidlogged API), and a waterlogged sensor clicks
> silently: 1.19.2 plays neither {@code sculk_clicking} nor {@code sculk_clicking_stop} for it.
>
> <p>The power lives in the tile entity (phase x power is 48 states, more than metadata holds); 1.19's
> {@code power} property is not part of any model, so nothing is lost on the client.

### `BlockSculkShrieker`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculkShrieker.java`

> The sculk shrieker: 1.19.2's {@code SculkShriekerBlock}. Collision half a block high, hardness 3, resistance 3;
> with Silk Touch drops itself, otherwise 5 experience.
>
> <p>{@code shrieking} for 90 ticks after a player steps on it or a nearby sculk sensor clicked because of one
> ({@link TileSculkShrieker}); {@code can_summon} only for shriekers made by world generation (placed and
> catalyst-grown ones never summon). Breaking a shrieking one still gives its response. It holds a water source
> ({@link Waterloggable}, with Fluidlogged API).

### `BlockSculkVein`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculkVein.java`

> The sculk vein: a thin layer on any of the six faces of its block, as 1.19's multiface {@code SculkVeinBlock}.
>
> <h2>Faces in a tile entity</h2>
> Six booleans make 64 states, and 1.12.2's metadata holds 16, so the faces live in {@link TileSculkVein} (a byte,
> one bit per {@link EnumFacing#getIndex()}, under {@code Faces}, the layout asked of Backport Core as request 3)
> and come back through {@link #getActualState}. Everything that reads or writes faces goes through
> {@link #faces} and {@link #set}.
>
> <p>Water (with Fluidlogged API): a vein holds a water source ({@link Waterloggable}), spreads and regrows into
> water sources as 1.19's does ({@link #waterSource}), and a vein that loses its last face leaves its water behind.
> Without Fluidlogged API veins never enter water, since they could not keep it.
>
> <p>No collision; hardness 0.2; destroyed by pistons; with Silk Touch drops one vein per face, otherwise nothing.
> Charges travelling through a vein turn the blocks it sits on into sculk (the vein then retreats from every face
> that now touches sculk).

### `ItemSculkVein`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/ItemSculkVein.java`

> The sculk vein item: placed as 1.19 places multiface blocks. Clicking a vein that has a free face, or a block
> that can be replaced, works in that block; otherwise in the block in front of the clicked face. The face it
> sticks to is the first that can hold it of the clicked block's (when not replacing) and then the directions the
> player looks toward, nearest first.

### `KillMobNearCatalystTrigger`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/KillMobNearCatalystTrigger.java`

> 1.19's {@code minecraft:kill_mob_near_sculk_catalyst} trigger, under our name
> ({@code retrofuturethewildupdate:kill_mob_near_sculk_catalyst}): a mob the player last hurt gave its experience to a
> catalyst. <i>It Spreads</i> uses it, with no conditions, as vanilla's does.

### `SculkBehaviour`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkBehaviour.java`

> 1.19's {@code SculkBehaviour}: how a block takes part in a sculk charge's journey. Sculk and the sculk vein
> implement it; every other block a charge passes through uses {@link #DEFAULT}.

### `SculkContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkContent.java`

> Sculk, the sculk vein, the sculk catalyst, the sculk sensor and the sculk shrieker (1.19's numbers throughout;
> see each block's class), their sounds, and the rules around them that live outside the blocks:
>
> <ul>
>   <li>the {@code doWardenSpawning} game rule (default true), added to every world that lacks it;</li>
>   <li>each player's warden warning level ({@link WardenSpawnTracker}), ticked on the server and kept through
>       death and the End's exit portal, as 1.19.3's {@code restoreFrom} keeps it;</li>
>   <li>hoes mine all five faster, as 1.19's {@code #mineable/hoe} (1.12.2's hoes are not tools, so the hoe's
>       material efficiency, plus Efficiency, is applied through {@code BreakSpeed});</li>
>   <li>sneaking players still step on sensors and shriekers: 1.19's {@code stepOn} runs for them, 1.12.2's
>       {@code onEntityWalk} does not.</li>
> </ul>
> The warden's four reply sounds are registered here, because the shrieker plays them with or without stream W.

### `SculkEffectPacket`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkEffectPacket.java`

> Packet 25: sculk's client effects, 1.19's level events and particles.
>
> <ul>
>   <li>{@link #CHARGE}: level event 3006, a charge moving (data: strength in bits 6+, the faces it travels on in
>       bits 0-5) or spent (data 0: the pop and the charge sound);</li>
>   <li>{@link #SHRIEK}: level event 3007, the shriek's rings and sound;</li>
>   <li>{@link #SOUL}: a catalyst's bloom, souls rising off its top (data: how many).</li>
> </ul>
> One packet carries every entry of a step, sent to players within 64 blocks.

### `SculkExperience`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkExperience.java`

> A dying mob's experience, for the catalyst: 1.19's {@code getExperienceReward}, {@code shouldDropExperience}
> and {@code skipDropExperience}.
>
> <p>1.12.2 drops experience 20 ticks after death, so the catalyst takes it at death (as 1.19 does) and the
> later drop is cancelled through {@link LivingExperienceDropEvent}. The amount is the mob's own
> {@code getExperiencePoints}, which 1.12.2 keeps protected (reached by its SRG name). As in 1.19, it does not
> matter whether a player killed it.

### `SculkSpreader`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkSpreader.java`

> 1.19.2's {@code SculkSpreader}: charges ("cursors") that creep through sculk from where a mob died near a
> catalyst, turning blocks into sculk, laying veins and growing sensors and shriekers as they are spent.
>
> <p>Two kinds, as vanilla's: the catalyst's (growth costs 10, no growth within 4 blocks of the catalyst, decay
> 1 in 10, extra decay 1 in 5) and world generation's (50, 1, 5, 10; also replaces the deepslate building blocks,
> and its shriekers can summon). Saved as 1.19 saves it: a {@code cursors} list of {@code pos} (int array),
> {@code charge}, {@code decay_delay}, {@code update_delay} and {@code facings} (direction names).

### `SculkTags`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkTags.java`

> 1.19's {@code #sculk_replaceable} and {@code #sculk_replaceable_world_gen} block tags, as fixed sets (1.12.2 has
> no tags).
>
> <p>{@code #sculk_replaceable}: overworld base stone (stone, granite, diorite, andesite; Caves &amp; Cliffs'
> deepslate and tuff), {@code #dirt} (dirt, coarse dirt, podzol, grass, mycelium; Caves &amp; Cliffs' rooted dirt
> and moss; our mud and muddy mangrove roots), terracotta, netherrack, sand and red sand, gravel, soul sand, clay,
> end stone, plain sandstone and red sandstone, and Caves &amp; Cliffs' calcite, smooth basalt and dripstone block.
> With Nether Update Backport, 1.16's crimson and warped nylium, basalt, blackstone and soul soil too.
>
> <p>{@code #sculk_replaceable_world_gen} adds the deepslate building blocks ancient cities are made of.

### `TileSculkCatalyst`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/TileSculkCatalyst.java`

> The sculk catalyst's tile entity: 1.19.2's {@code SculkCatalystBlockEntity}. An immediate game-event listener
> (radius 8) that hears {@code entity_die}: a living thing that has experience to give (and is not a baby) gives
> it all to a new charge at its feet instead of dropping it (see {@link SculkExperience}), the player who last hurt
> it earns <i>It Spreads</i>, and the catalyst blooms. Every tick the charges move ({@link SculkSpreader}).

### `TileSculkSensor`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/TileSculkSensor.java`

> The sculk sensor's tile entity: 1.19.2's {@code SculkSensorBlockEntity}. A vibration listener of radius 8 that
> hears everything in {@code #vibrations} (except its own block being placed or broken), only while inactive, and
> lets a sneaking player earn <i>Sneak 100</i>. Also holds the sensor's redstone power and its last vibration's
> frequency ({@code last_vibration_frequency}).

### `TileSculkShrieker`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/TileSculkShrieker.java`

> The sculk shrieker's tile entity: 1.19.2's {@code SculkShriekerBlockEntity}.
>
> <p>Listens (radius 8) only for {@code sculk_sensor_tendrils_clicking} caused by a player (directly, riding,
> by a projectile, or by an item they threw). A shriek: {@code shrieking} for 90 ticks, the shriek particles and
> sound, and a {@code shriek} game event (heard 32 blocks away). If the shrieker can summon (generated, not
> peaceful, {@code doWardenSpawning}), the shriek first needs a warning ({@link WardenSpawnTracker}); when it ends,
> a warning level 1-3 plays a distant warden sound and level 4 summons a warden within 5 blocks across and 6 up
> or down, and everyone within 40 blocks gets Darkness for 13 seconds.
>
> <h2>The warden and Darkness by name</h2>
> Both belong to stream W: the warden is {@code retrofuturethewildupdate:warden} in the entity registry and Darkness
> {@code retrofuturethewildupdate:darkness} in the potion registry. Either missing (stream W not built, or switched
> off) and that part does nothing; a level-4 shriek without a warden plays the angry listening sound instead,
> as vanilla does when no spot is found. A summoned warden carries {@link #SUMMONED} in its Forge data, so W can
> play its emerging animation (1.19's {@code MobSpawnType.TRIGGERED}).

### `VeinSpreader`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/VeinSpreader.java`

> 1.19.2's {@code MultifaceSpreader} with the sculk vein's spreader config ({@code SculkVeinSpreaderConfig}): from
> each face of a source, veins spread to the same block (another face), along the same plane into the next block,
> or wrapped around the edge of the supporting block.
>
> <p>The vein's faces live in its tile entity, so this works on positions rather than states; a source's faces
> are read once, before anything is placed, as vanilla reads them from the source state it was handed.

### `WardenSpawnTracker`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/WardenSpawnTracker.java`

> 1.19.2's {@code WardenSpawnTracker}: each player's warning level, 0 to 4.
>
> <p>A shriek a player caused raises the level of every player within 16 blocks of the shrieker to one above the
> highest of theirs, unless a warden is within the 48-block cube around it or any of them is on the 200-tick
> cooldown that each raise starts. The level falls by one every 12000 ticks without a warning.
>
> <p>1.19 keeps it on the player, and since 1.19.3 it survives death: {@code restoreFrom} copies it to the
> respawned player. Here it is the compound {@code retrofuturethewildupdate:warden_spawn_tracker} in the player's Forge
> data, with 1.19's three fields, copied to the new player by {@link SculkContent#clone}.

无类级注释：`TileSculkVein`

## com.canoestudio.retrofuturethewildupdate.sculk.client

### `SculkClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/client/SculkClient.java`

> Sculk's client effects from packet 25, as 1.19's level renderer draws them: the charge's particles creeping
> over the faces it travels on (with its bubbling sound), the pop when a charge is spent, the souls of a
> blooming catalyst, and the shriek's rising rings. The sprites are 1.19's, stitched into the block atlas.

## com.canoestudio.retrofuturethewildupdate.sculk.gen

### `SculkPatch`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/gen/SculkPatch.java`

> 1.19.2's {@code SculkPatchFeature}, the one place sculk is generated: world generation's spreader
> ({@link SculkSpreader#createWorldGenSpreader()}) run from one origin, then maybe a catalyst on it and rare
> shriekers (that can summon) around it.
>
> <p>Placement belongs to the deep dark (stream DD), which calls {@link #place} with vanilla's configurations
> below: {@code sculk_patch_deep_dark} 256 times per chunk, spread in the chunk, from the bottom to the top of
> the terrain, on the floor of caves; {@code sculk_patch_ancient_city} from the city's pieces. Any terrain can
> call it (1.18 extended-height worlds included): it needs only a world and a position.

## com.canoestudio.retrofuturethewildupdate.swamp

### `BiomeMangroveSwamp`

`src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/BiomeMangroveSwamp.java`

> 1.19's mangrove swamp ({@code OverworldBiomes.mangroveSwamp}) as a 1.12.2 biome.
>
> <ul>
>   <li><b>Climate</b>: temperature 0.8, downfall 0.9, rain; sky and fog as 1.19's (the sky from temperature 0.8,
>       which 1.12.2's formula gives the same; fog 0xC0D8FF, 1.12.2's default).</li>
>   <li><b>Colors</b>: water {@code 0x3A7A6A}, underwater fog {@code 0x4D7A60}, foliage {@code 0x8DB127}, grass by
>       the swamp modifier ({@code 0x4C763C} where the biome noise at x and z times 0.0225 is under -0.1, else
>       {@code 0x6A7039}, as 1.12.2's swamp). 1.12.2's water texture is already blue and the biome color multiplies
>       it, so the tint is the color divided by 1.13's blue; with 1.13's gray texture in place the exact color is
>       given instead ({@link SwampContent#waterColor}).</li>
>   <li><b>Spawns</b>: the common monsters (1.12.2's defaults are the same), one more slime entry (1, 1-1), frogs
>       (10, 2-5, from the frog stream, by this biome's name), tropical fish (25, 8-8, Update Aquatic's when
>       installed), bats; no farm animals and no squid.</li>
>   <li><b>Surface</b> (1.19's {@code SurfaceRuleData}): mud on the floor and under it, above water and below; where
>       the swamp noise is above 0, a floor at y 60 to 62 becomes water, so the swamp is full of shallow pools.
>       1.12.2's terrain has no separate swamp noise, so the swamp's own (the biome noise at a quarter of x and z,
>       as 1.12.2's swamp uses) stands in.</li>
>   <li><b>Decoration</b>: {@link MangroveSwampDecorator}; and 1.12.2's swamp fossil (1 in 64 chunks), which
>       stands in for 1.19's fossil features.</li>
> </ul>
> Height as 1.12.2's swamp (base -0.2, variation 0.1), since it takes the swamp's place in the hot band.

### `MangroveSwampDecorator`

`src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/MangroveSwampDecorator.java`

> The mangrove swamp's decoration: 1.19.2's placed features for the biome, with their numbers, on 1.12.2's
> decoration area (the chunk offset by 8, so nothing reaches past the chunks that are already there).
>
> <table>
>   <tr><th>Step</th><th>1.19.2 placed feature</th><th>Here</th></tr>
>   <tr><td>ores</td><td>the default ores and underground variety</td><td>1.12.2's ({@code generateOres})</td></tr>
>   <tr><td>ores</td><td>{@code disk_grass}: once, on the top solid block if it is mud</td><td>disk of radius 2-6,
>       2 up and down: dirt and mud become grass where nothing solid and no water is above, else dirt</td></tr>
>   <tr><td>ores</td><td>{@code disk_clay}: once, on the top solid block under water</td><td>radius 2-3, 1 up and
>       down: dirt and clay become clay</td></tr>
>   <tr><td>fluid springs</td><td>the default springs</td><td>1.12.2's (50 water, 20 lava)</td></tr>
>   <tr><td>vegetation</td><td>{@code trees_mangrove}: 25, water at most 5 deep, on the ocean floor where a
>       propagule would stand</td><td>85% tall mangroves, else mangroves ({@link WorldGenMangroveTree})</td></tr>
>   <tr><td>vegetation</td><td>{@code patch_grass_normal}: 5 on the world surface</td><td>32 tries each, 7 across
>       and 3 up or down, grass where there is air and it can stand</td></tr>
>   <tr><td>vegetation</td><td>{@code patch_dead_bush}: 1 on the world surface</td><td>4 tries, dead bushes</td></tr>
>   <tr><td>vegetation</td><td>{@code patch_waterlily}: 4 on the world surface</td><td>10 tries, lily pads</td></tr>
>   <tr><td>vegetation</td><td>{@code seagrass_swamp}: 64, 60% tall</td><td>Update Aquatic's, which places it in
>       every swamp-type biome</td></tr>
> </table>
> 1.12.2's own swamp decoration (oak swamp trees, blue orchids, mushrooms, sugar cane, sand and gravel patches,
> pumpkins) is not placed: 1.19's mangrove swamp has none of it.
>
> <p>The heightmaps are 1.19's: the <i>world surface</i> is the first block above the highest one that is not air
> (plants and water included), the <i>ocean floor</i> the first above the highest one that blocks movement.

### `SwampContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/SwampContent.java`

> Stream Sw: the mangrove swamp ({@link BiomeMangroveSwamp}), registered as {@code retrofuturethewildupdate:mangrove_swamp}.
>
> <h2>Where it generates</h2>
> <ul>
>   <li><b>1.12.2's terrain</b>: 1.19 puts the mangrove swamp in the swamp's slot of the hot climates, so it joins
>       Forge's hot band ({@code BiomeType.DESERT}: desert 30, savanna 20, plains 10) at the swamp's weight, 10. Like
>       1.12.2's swamp it meets the ocean without a beach (patch P9, {@code GenLayerShore}). {@code swamp.enabled}
>       decides it for each world as it is created or loaded ({@link #applyPlacement}), so turning it off stops new
>       mangrove swamps without touching chunks already made. {@code biomes.weights} scales the weight (1: 10).</li>
>   <li><b>Biomes O' Plenty's terrain</b>: BoP copies every modded hot band entry into all four of its hot climates
>       (tropical, savanna, hot desert, wasteland), where its own biomes weigh 1 to 20, so the swamp's 10 made mangrove
>       swamps take a quarter of the savanna climate and three times the savannas' area. 1.19's mangrove swamp is
>       the swampy lowland of the hot desert and warm columns, so here it is in BoP's hot desert, tropical and hot
>       swamp climates only, at the weight BoP gives the swamp (5), and never in its savanna or wasteland climates
>       ({@link #bopPlacement}). BoP's default climate map rarely makes the tropical and hot swamp climates.</li>
>   <li><b>Caves &amp; Cliffs' 1.18 terrain</b>: that terrain chooses its biomes by 1.19's climate parameters itself
>       and takes a biome a mod registers under the modern name, so its mangrove swamps are this biome (spawns,
>       colors, frogs). It places 1.19's features there itself, our blocks by name; this biome's own decorator does
>       not run in those worlds, and it steps aside for any generator that says it places a feature
>       ({@link #generatorPlaces}).</li>
> </ul>

### `SwampHooks`

`src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/SwampHooks.java`

> Called from patched vanilla code (patch P9, {@code asm/SwampTransformer}, {@code docs/PATCHES.md}). Keep the
> signatures: the transformer names them as strings.

## com.canoestudio.retrofuturethewildupdate.warden

### `AngerManagement`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/AngerManagement.java`

> 1.19.2's {@code AngerManagement}: the warden's anger at each suspect, 0 to 150.
>
> <p>Ticked every 20 ticks: every suspect's anger drops by 1 and a suspect at 1 or that can no longer be targeted is
> forgotten. A suspect that left (unloaded, or went to another dimension) is kept by its UUID and looked up again
> every 2 ticks of this tick. Suspects are sorted angry first, then players first, then by anger; the warden is angry
> at the first one that it can target. {@code highestAnger} is 1.19's own quirk: the sort records the largest anger
> it compares, and a lone suspect's anger is taken as it is.

### `AnimationState`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/AnimationState.java`

> 1.19's {@code AnimationState}: when an animation started, and how long it has played, in milliseconds of game time.
> Held by the entity on both sides; only the client starts and reads them.

### `DarknessFactor`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/DarknessFactor.java`

> 1.19.2's {@code MobEffectInstance.FactorData} for Darkness (padding 22 ticks) and its {@code LightTexture} pulse, as
> plain math so the server-side tests can check it. The client keeps one for its player.
>
> <p>The factor rises from 0 to 1 over the effect's first 22 ticks and falls back to 0 over its last 22; an effect
> lengthened while it runs moves the timestamp along (1.19's {@code update}), so the factor does not jump.

### `EntityWarden`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/EntityWarden.java`

> The warden: 1.19.2's {@code Warden}.
>
> <p>500 health, 30 melee damage (knockback 1.5), knockback resistance 1, speed 0.3, fire immune, never despawns.
> Blind: it finds others by vibrations (radius 16, {@code #warden_can_listen}), by sniffing, and by being touched or
> hurt, and grows angry at each suspect separately ({@link AngerManagement}). At 80 anger it roars and fights that
> one: melee, and the sonic boom (10 damage through armor, shields and Protection, at up to 15 blocks across and 20
> up or down) when it has not hit in melee for 2 seconds. It emerges from the ground when a shrieker summons it
> (invulnerable, 134 ticks), gives Darkness to players within 20 blocks every 6 seconds, and digs back down 1200
> ticks after the last disturbance (invulnerable, 100 ticks; gone without drops). Drops one sculk catalyst.
>
> <p>Its mind is {@link WardenBrain}, ticked from {@link #updateAITasks()}. No AI task is added to 1.12's lists.

### `PotionDarkness`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/PotionDarkness.java`

> Darkness: 1.19's harmful effect, color 2696993. What it does is all on the client
> ({@code warden.client.DarknessClient}): the world's light pulses down and the fog closes in to 15 blocks.
> Drawn from its own 18x18 icon, as 1.19 draws every effect.

### `SonicBoomPacket`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/SonicBoomPacket.java`

> Packet 40: the sonic boom's line of particles. 1.19 sends one {@code sonic_boom} particle at each whole block along
> the line from the warden's chest to the target's eyes (and 6 past it), each to the players within 32 blocks of it;
> this sends the line once to every player within 32 blocks of any point on it.

### `WardenBrain`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/WardenBrain.java`

> The warden's mind: 1.19.2's {@code Brain} with exactly the memories, sensor, activities and behaviors of
> {@code WardenAi}, on its own tick. No vanilla AI task list is used (nothing here touches {@code entity.tasks}).
>
> <h2>How 1.19's brain runs, and so this one</h2>
> Each tick: memories past their time are forgotten, the sensor runs (every 20 ticks), every stopped behavior of the
> active activities (core plus one) whose memory conditions hold tries to start, in priority order, then every
> running behavior ticks, or stops when timed out or no longer usable. Running behaviors keep running when the
> activity changes. After the tick the activity is the first of emerge, dig, roar, fight, investigate, sniff and idle
> whose required memory is there; changing activity erases the memories of the activities left.
>
> <p>Memories with a time to live are present on every tick up to and including the one their time runs out.

### `WardenContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/WardenContent.java`

> The warden and Darkness: registration and what other streams call.
>
> <ul>
>   <li>Entity {@code retrofuturethewildupdate:warden} (id 15), tracked like 1.19's (up to the view distance, every 3 ticks),
>       with its spawn egg (1.19's colors). Shriekers (stream S) summon it by this name and mark it with
>       {@link #SUMMONED} in its Forge data before it spawns, so it emerges.</li>
>   <li>Potion {@code retrofuturethewildupdate:darkness} ({@link PotionDarkness}); shriekers give it by this name.</li>
>   <li>Sounds {@code entity.warden.*} and the parrot's imitation. {@code entity.warden.listening_angry} is shared
>       with the shrieker: whichever stream registers first owns the entry, the other uses it.</li>
>   <li>Damage type {@code sonic_boom} (1.19's: through armor, shields and protection enchantments, magic).</li>
> </ul>

无类级注释：`AngerLevel`、`WardenPose`

## com.canoestudio.retrofuturethewildupdate.warden.client

### `DarknessClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/client/DarknessClient.java`

> Darkness on the client, as 1.19.2 draws it, without patches.
>
> <h2>The factor</h2>
> 1.19's {@code FactorData} ({@link DarknessFactor}), kept here for the player since 1.12's effects have no such data.
>
> <h2>The light</h2>
> 1.19's {@code LightTexture}: everything darker by a pulse, {@code max(0, cos((age - partial) * pi * 0.025) * 0.45
> * factor)}, and the brightness setting lowered by the factor. 1.12 recomputes the lightmap in {@code renderWorld}
> when its update flag is set: before each frame this class computes it instead (1.12.2's own formula plus those two
> steps), uploads it and clears the flag, so vanilla's pass is skipped for that tick. Night Vision still brightens first,
> and the pulse is taken off after it, as in 1.19. The {@code darknessEffectScale} client setting scales both, as 1.19's
> <i>Darkness Pulsing</i> option.
>
> <h2>The fog</h2>
> 1.19's {@code DarknessFogFunction}: the fog's end moves from the view distance to 15 blocks with the factor (the start
> at three quarters of it, 0 for the sky), and the fog color darkens by {@code (1 - factor)^2}. Blindness takes
> priority, lava's fog is left alone; under water Darkness replaces the water fog, as in 1.19.

### `DarknessShaders`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/client/DarknessShaders.java`

> What OptiFine's shader uniforms {@code darknessFactor} and {@code darknessLightFactor} read (patch P10,
> {@code asm.ShadersTransformer}), once a frame from {@code Shaders.beginRender}. Modern OptiFine sets them from
> 1.19's {@code LightTexture.updateLightTexture} and Iris from the same two values:
>
> <ul>
>   <li>{@code darknessFactor}: {@code getDarknessGamma(partialTicks) * darknessEffectScale}, the effect's
>   {@code FactorData} factor times the Darkness Pulsing setting;</li>
>   <li>{@code darknessLightFactor}: {@code calculateDarknessScale(player, darknessFactor, partialTicks) *
>   darknessEffectScale}, {@code max(0, cos((tickCount - partialTicks) * pi * 0.025) * 0.45 * darknessFactor)} times
>   the setting again.</li>
> </ul>
> Both 0 without the effect, as in 1.19.

### `WardenAnimations`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/client/WardenAnimations.java`

> The warden's six animations: 1.19.2's keyframes, unchanged. Generated by {@code tools/warden/generate.py}; do not edit.

无类级注释：`ModelWarden`、`RenderWarden`、`WardenClient`

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturethewildupdate/ModConfig.java`

- **L260-L260** [Javadoc] → `public static final class Goats`
  > Caves & Cliffs' goat settings, copied with its goat: used only when Caves & Cliffs is not installed.
- **L287-L287** [Javadoc] → `public static final class EventHandler`
  > Saves edits made in the in-game config screen.

### `PatchCheck`

`src/main/java/com/canoestudio/retrofuturethewildupdate/PatchCheck.java`

- **L19-L19** [Javadoc] → `public static List<String> targets(boolean client)`
  > Every class a transformer of this mod patches on the given side (OptiFine's classes left out).
- **L29-L29** [Javadoc] → `static void runIfAsked()`
  > Runs the check when the property asks for it (Core's {@code PatchCheck.verifyPatchedClasses}).

### `RetroFutureWildUpdate`

`src/main/java/com/canoestudio/retrofuturethewildupdate/RetroFutureWildUpdate.java`

- **L34-L37** [Javadoc] → `public static final BiomeWeights BIOME_WEIGHTS`
  > How often each of this mod's biomes generates: its lines in Backport Core's one {@code biomes.weights} list
  > (Core 1.6.0), set on Core's Biome Weights page. Core read this mod's own list, from before, across once.
- **L104-L108** [Javadoc] → `public void serverStarted(FMLServerStartedEvent event)`
  > Starts the headless self-test when a test build asks for one ({@code -Pselftest=<stream>}).
  >
  > <p>Reached by name, so a release jar - which has no test classes - never links against them.

### `AllayBrain`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayBrain.java`

- **L35-L35** [Javadoc] → `static final int CLOSE_ENOUGH`
  > {@code StayCloseToTarget(…, 4, 16, 2.25)}.
- **L111-L111** [Javadoc] → `void hearNoteBlock(BlockPos pos)`
  > 1.19's {@code AllayAi.hearNoteblock}.
- **L123-L123** [Javadoc] → `Tracker depositTarget()`
  > 1.19's {@code getItemDepositPosition}.
- **L156-L156** [Javadoc] → `private void sense()`
  > 1.19's sensors, every 20 ticks: the nearest visible wanted item.
- **L302-L302** [Javadoc] → `private Vec3d flyingStrollTarget()`
  > {@code AirAndWaterRandomPos.getPos(mob, 10, 7, -2, look.x, look.z, pi/2)}: ten tries, the first that works.
- **L360-L360** [Javadoc] → `private void moveToTarget()`
  > {@code MoveToTargetSink}: paths to the walk target; forgets it once within its distance.
- **L395-L395** [Javadoc] → `private void lookAtTarget()`
  > {@code LookAtTargetSink(45, 90)}.
- **L455-L455** [Javadoc] → `interface Tracker`
  > 1.19's {@code PositionTracker}.

### `AllayContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayContent.java`

- **L31-L31** [Javadoc] → `static final String THROWER_TAG`
  > Where a thrown item remembers the allay that threw it (1.19's {@code ItemEntity.thrower}).
- **L41-L41** [Javadoc] → `public static final SoundEvent OWN_CHIME`
  > Ours, registered only when Caves &amp; Cliffs (which owns it) is absent.
- **L57-L57** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init.
- **L64-L64** [Javadoc] → `public static void init()`
  > From the mod's init.
- **L92-L92** [Javadoc] → `static SoundEvent chime()`
  > @return the amethyst chime: Caves &amp; Cliffs', else ours
- **L102-L102** [Javadoc] → `public static boolean isDuplicationItem(ItemStack stack)`
  > 1.19's {@code #duplicates_allays}: the amethyst shard.
- **L119-L119** [Javadoc] → `public static void onPickup(PlayerEvent.ItemPickupEvent event)`
  > <i>You've Got a Friend in Me</i>: a player picks up an item an allay threw.

### `AllayStructures`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayStructures.java`

- **L42-L42** [Javadoc] → `static final BlockPos[] MANSION_MARKERS`
  > 1.19's {@code 2x2_a1} "Group of Allays" markers, template coordinates.
- **L49-L49** [Javadoc] → `static final double[][] CAGE_ALLAYS`
  > The two allays of 1.19's {@code feature_cage_with_allays}: x, y, z, yaw, pitch; both in block (4, 1, 4).
- **L56-L56** [Javadoc] → `static int cageIndex`
  > The cage's index in Village &amp; Pillage's pool, or -1 when not added.
- **L119-L119** [Javadoc] → `static int spawnMansionAllays(World world, StructureComponent piece, StructureBoundingBox box, Random random)`
  > 1.19's {@code WoodlandMansionPieces.MansionTemplate.handleDataMarker("Group of Allays")}.
- **L179-L179** [Javadoc] → `static void addOutpostCage()`
  > Adds 1.19's allay cage to Village &amp; Pillage's features pool, after its second cage.
- **L227-L227** [Javadoc] → `static final class Outposts implements IWorldGenerator`
  > After Village &amp; Pillage builds a chunk of an outpost: the allays of each allay cage in it.
- **L279-L279** [Javadoc] → `static int spawnCageAllays(World world, StructureComponent piece, StructureBoundingBox box)`
  > The cage's two allays, placed as Village &amp; Pillage places a template's entities.
- **L340-L340** [Javadoc] → `static StructureBoundingBox populationBox(int chunkX, int chunkZ)`
  > The box a chunk's population writes into: {@code MapGenStructure.generateStructure}'s.

### `AllayTriggers`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/AllayTriggers.java`

- **L95-L95** [Javadoc] → `public void trigger(EntityPlayerMP player, BlockPos pos, ItemStack stack)`
  > An allay dropped an item on a block (the block under where it threw it).
- **L101-L101** [Javadoc] → `public void trigger(EntityPlayerMP player, ItemStack stack, @Nullable Entity thrower)`
  > A player picked up an item something threw.

### `EntityAllay`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/EntityAllay.java`

- **L57-L57** [Javadoc] → `public static final int JUKEBOX_RADIUS`
  > 1.19's {@code GameEvent.JUKEBOX_PLAY.getNotificationRadius()}.
- **L63-L63** [Javadoc] → `static final float[] THROW_SOUND_PITCHES`
  > 1.19's {@code Allay.THROW_SOUND_PITCHES}.
- **L132-L132** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > 1.19's {@code Allay.travel}: flying drag 0.91, water 0.8, lava 0.5.
- **L190-L190** [Javadoc] → `public boolean isFlapping()`
  > 1.19's {@code isFlapping}: the wings flap whenever it is off the ground.
- **L329-L329** [Javadoc] → `public boolean isOnSameTeam(Entity other)`
  > Current Java: the liked player counts as an ally.
- **L340-L340** [Javadoc] → `public void onDeath(DamageSource cause)`
  > 1.19's {@code dropEquipment}: the inventory always drops (whatever {@code doMobLoot} says).
- **L367-L367** [Javadoc] → `public boolean canCollect()`
  > 1.19's {@code canPickUpLoot}: holding an item and not just after throwing one.
- **L372-L372** [Javadoc] → `public boolean canPickUpLoot()`
  > The allay takes no armor or weapons the vanilla way.
- **L378-L378** [Javadoc] → `public boolean wantsToPickUp(ItemStack stack)`
  > 1.19's {@code wantsToPickUp}, with current Java's potion rule.
- **L385-L388** [Javadoc] → `static boolean considersEqual(ItemStack held, ItemStack other)`
  > Current Java's {@code allayConsidersItemEqual}: the same item (and, in 1.12.2, the same subtype, since
  > 1.19's wool colors and the like are items of their own), damage ignored, and the same potion.
- **L394-L394** [Javadoc] → `boolean canAdd(ItemStack stack)`
  > 1.19's {@code SimpleContainer.canAddItem}.
- **L406-L406** [Javadoc] → `void pickUp(EntityItem entity)`
  > 1.19's {@code InventoryCarrier.pickUpItem}.
- **L481-L485** [Javadoc] → `EntityItem throwItem(ItemStack stack, Vec3d target, float vx, float vy, float yOffset)`
  > 1.19's {@code BehaviorUtils.throwItem}: from just under the eyes, toward a target, with the given
  > speed on each axis and the default pickup delay. Marks the item as the allay's, for
  > <i>You've Got a Friend in Me</i>.
- **L546-L546** [Javadoc] → `private BlockPos findPlayingJukebox()`
  > @return the nearest jukebox holding a disc within 10 blocks, from the loaded chunks' tile entities
- **L599-L599** [Javadoc] → `EntityAllay duplicate()`
  > 1.19.1's duplication: a new persistent allay in the same spot, both on cooldown.
- **L611-L611** [Javadoc] → `public int getBrightnessForRender()`
  > Current Java's renderer draws the allay at full block light.
- **L695-L695** [Javadoc] → `private final class NoteBlockEars implements VibrationListener.Config`
  > 1.19's {@code AllayVibrationListenerConfig}: note blocks only, and only the liked one once it has one.
- **L698-L698** [Javadoc] → `public boolean active()`
  > Wild Update's own vibrations setting, also while another backport keeps game events running.
- **L728-L728** [Javadoc] → `private final class JukeboxEars implements GameEventListener`
  > 1.19's {@code Allay.JukeboxListener}.
- **L760-L760** [Javadoc] → `EntityPlayerMP likedPlayerInReach()`
  > @return the liked player if they can be delivered to: alive, not a spectator, within 64 blocks

### `AllayClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/client/AllayClient.java`

- **L21-L21** [Javadoc] → `public final class AllayClient`
  > The allay's renderer: translucent, full block light, shadow 0.4, its held item between its hands.
- **L30-L30** [Javadoc] → `public static void init()`
  > From the client's pre-init.
- **L60-L60** [Javadoc] → `static final class HeldItem implements LayerRenderer<EntityAllay>`
  > Current Java's {@code ItemInHandLayer} with the allay model's hand.

### `ModelAllay`

`src/main/java/com/canoestudio/retrofuturethewildupdate/allay/client/ModelAllay.java`

- **L128-L128** [Javadoc] → `void translateToHand(float scale)`
  > Current Java's {@code translateToHand}: the held item sits between the hands.

### `ChangesTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/ChangesTransformer.java`

- **L31-L31** [Javadoc] → `public static final String[] TARGETS`
  > The targets, for the self-test.
- **L37-L37** [Javadoc] → `public static volatile int appliedP4`
  > Set once each patch has been applied to the running game's class; the self-test reads them.
- **L52-L52** [Javadoc] → `private static byte[] patch(String transformedName, byte[] bytes, boolean live)`
  > @return the patched class, or null when the class is not a target or not of the expected shape
- **L84-L84** [Javadoc] → `private static byte[] cart(byte[] bytes, String target, String kind, String owner, String[] names, String hook, String type, boolean live)`
  > P4: the one matching instruction in {@code killMinecart} is followed by {@code ALOAD 0; INVOKESTATIC hook}.
- **L121-L121** [Javadoc] → `private static byte[] jukebox(byte[] bytes, boolean live)`
  > P5: three overrides on the jukebox, each {@code return hook(super.x(...), ...)}.
- **L183-L183** [Javadoc] → `private static byte[] potion(byte[] bytes, boolean live)`
  > P6: {@code ALOAD 1; INVOKESTATIC potionBegin} first, and {@code INVOKESTATIC potionGlint} before each {@code IRETURN}.
- **L214-L214** [Javadoc] → `private static byte[] shulker(byte[] bytes, boolean live)`
  > P7: {@code ALOAD 1, 2, 3, 4; INVOKESTATIC shulkerBegin} first, and {@code INVOKESTATIC shulkerFace} before each {@code ARETURN}.
- **L256-L259** [Javadoc] → `private static boolean server()`
  > Whether this is a dedicated server. If the side cannot be read it counts as a server: the only use is to keep
  > quiet about a client-only method a server strips, and a false warning is worse than a missing one.
- **L272-L272** [Javadoc] → `public static byte[] patchForTest(String transformedName, byte[] bytes)`
  > For the self-test: runs the patch for one class on raw bytes without marking it applied.

### `DeepDarkTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/DeepDarkTransformer.java`

- **L21-L21** [Javadoc] → `public static final String[] TARGETS`
  > The targets, for {@code PatchCheck}.
- **L24-L24** [Javadoc] → `public static volatile boolean appliedP19, appliedP20`
  > Set once each class has been patched; the self-test reads them.
- **L45-L45** [Javadoc] → `public static byte[] patchSprings(byte[] bytes)`
  > Public for the self-test, which runs it on the MCP and SRG forms of the class. @return null if not patched
- **L51-L51** [Javadoc] → `public static byte[] patchLakes(byte[] bytes)`
  > Public for the self-test. @return null if not patched

### `RulesTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/RulesTransformer.java`

- **L34-L34** [Javadoc] → `public static final String[] TARGETS`
  > The targets, for the self-test.
- **L37-L37** [Javadoc] → `public static final Map<String, Integer> APPLIED`
  > Each target once patched in the running game, with its hook count; the self-test reads it.
- **L60-L60** [Javadoc] → `public static final class Result`
  > A patched class and how many sites it got.
- **L71-L71** [Javadoc] → `public static Result patch(String target, byte[] bytes)`
  > @return the patched class, or null when it is not a target or not of the expected shape
- **L126-L126** [Javadoc] → `private static AbstractInsnNode next(AbstractInsnNode n)`
  > The next real instruction after {@code n}, or null.
- **L158-L158** [Javadoc] → `private static Result explosion(byte[] bytes)`
  > P12: {@code FCONST_1; ALOAD 0; GETFIELD size; FDIV}, then {@code ALOAD 0; dropChance}.
- **L182-L182** [Javadoc] → `private static Result snow(byte[] bytes)`
  > P13: {@code canSnowAt(BlockPos, boolean)} on the world becomes the static {@code snowAt(World, BlockPos, boolean)}.
- **L195-L195** [Javadoc] → `private static Result sound(byte[] bytes)`
  > P14: {@code listener.broadcastSound(id, pos, data)} becomes {@code broadcastSound(listener, id, pos, data, this)}.
- **L211-L211** [Javadoc] → `private static Result vine(byte[] bytes)`
  > P15: {@code worldIn.rand.nextInt(4)}, then {@code ALOAD 1; vineRoll}.
- **L233-L237** [Javadoc] → `private static Result limit(byte[] bytes, String target)`
  > P16: each {@code LDC 32768} becomes {@code blockLimit()}, which finds the server itself. Loading the {@code server}
  > parameter here would be a VerifyError in the real game: in Mojang's ProGuard-framed {@code CommandClone} that
  > local is TOP by the time the limit is read (dev runs recompile Minecraft with javac and never show it).
- **L252-L252** [Javadoc] → `private static Result spawner(byte[] bytes)`
  > P17: empty spawners.
- **L285-L285** [Javadoc] → `private static Result standItem(byte[] bytes)`
  > P18: the armor stand item's entity data call becomes {@code armorStandData}, same arguments.
- **L302-L302** [Javadoc] → `private static Result stand(byte[] bytes)`
  > P18: {@code new ItemStack(Items.ARMOR_STAND)} in {@code dropBlock}, then {@code ALOAD 0; armorStandItem}.

### `ShadersTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/ShadersTransformer.java`

- **L31-L31** [Javadoc] → `private static final String[][] NAMES`
  > 1.19 OptiFine's names: uniform field, value field, uniform name, enum constant.
- **L37-L37** [Javadoc] → `public static volatile boolean appliedP10`
  > Set once the class has been patched; P11 and the tests read them.
- **L63-L63** [Javadoc] → `public static byte[] shaders(byte[] bytes)`
  > Public for the offline check. @return the patched class, or the same array if not patched
- **L76-L76** [Javadoc] → `public static byte[] parameters(byte[] bytes)`
  > Public for the offline check. @return the patched class, or the same array if not patched
- **L91-L91** [Javadoc] → `private static String shadersWhy(ClassNode node)`
  > Patches node in place. @return null when patched, else why not (node then unchanged)

### `SwampTransformer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/asm/SwampTransformer.java`

- **L18-L18** [Javadoc] → `public static final String[] TARGETS`
  > The target, for {@code PatchCheck}.
- **L21-L21** [Javadoc] → `public static volatile boolean appliedP9`
  > Set once the class has been patched; the self-test reads it.
- **L32-L32** [Javadoc] → `public static byte[] patch(byte[] bytes)`
  > Public for the self-test, which runs it on the MCP and SRG forms of the class. @return null if not patched

### `BoatContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/boat/BoatContent.java`

- **L49-L49** [Javadoc] → `public static void preInit()`
  > Our boats saved before Core 1.4.4 load as Core's, with or without this stream on.
- **L55-L55** [Javadoc] → `public static List<Item> items()`
  > @return every boat and chest boat item of ours, for the tests
- **L60-L60** [Javadoc] → `public static List<BoatWood> woods()`
  > @return the woods we make chest boats of: vanilla's six, then mangrove when it is on

### `ChangesContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/ChangesContent.java`

- **L15-L15** [Javadoc] → `static final Object[][] GOLEM_EGGS`
  > 1.19.3's two spawn eggs: entity, colors (from 1.19.4's {@code Items}), and the vanilla item they stand for.
- **L21-L21** [Javadoc] → `static final Object[][] POTION_COLORS`
  > 1.19.4's new effect colors (its {@code MobEffects}), by 1.12.2 registry name; Turtle Master follows its two.
- **L70-L70** [Javadoc] → `static final int[] POLAR_BEAR_EGG`
  > 22w44a's polar bear spawn egg (1.19.4's {@code Items}): 15658718 and 14014157, from 1.12.2's 15921906 and 9803152.
- **L73-L73** [Javadoc] → `static void polarBearEgg()`
  > Recolors the egg in place: a new egg info would make its kill statistics a second time.

### `ChangesHooks`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/ChangesHooks.java`

- **L36-L36** [Javadoc] → `static boolean dropsItself(EntityMinecart cart)`
  > @return true for the four vanilla carts 1.19 made drop themselves; subclasses of other mods keep their drops
- **L43-L43** [Javadoc] → `public static Item cartItem(Item vanilla, EntityMinecart cart)`
  > In {@code EntityMinecart.killMinecart}: the item the cart drops, in place of {@code Items.MINECART}.
- **L55-L55** [Javadoc] → `public static Item cartBlockItem(Item vanilla, EntityMinecart cart)`
  > In the chest and hopper carts' {@code killMinecart}: their separate block drop, gone (air drops nothing).
- **L60-L60** [Javadoc] → `public static Block cartBlock(Block vanilla, EntityMinecart cart)`
  > As {@link #cartBlockItem} for the furnace and TNT carts, which drop {@code new ItemStack(block)}.
- **L68-L68** [Javadoc] → `public static boolean jukeboxIsSource(boolean vanilla)`
  > {@code BlockJukebox.canProvidePower}: true while the change is on.
- **L73-L77** [Javadoc] → `public static int jukeboxPower(int vanilla, IBlockAccess world, BlockPos pos)`
  > {@code BlockJukebox.getWeakPower}: 15 while a disc plays. A signal source is no longer a 1.12.2 "normal cube",
  > so it would stop passing on the power that reaches it; 1.19.4's jukebox is still a conductor (its level reads
  > the larger of the two), so the power going into it is passed on as well.
- **L86-L89** [Javadoc] → `public static boolean jukeboxSideSolid(boolean vanilla)`
  > {@code BlockJukebox.isSideSolid}: every side stays solid. Forge reads a signal source as not solid, except the
  > block of redstone, which it special-cases the same way.
- **L97-L97** [Javadoc] → `private static final ThreadLocal<ItemStack> POTION_STACK`
  > P6's stack, stashed at the method's first line: vanilla's ProGuard frames drop the parameter before its returns.
- **L100-L100** [Javadoc] → `public static void potionBegin(ItemStack stack)`
  > P6, from the first line of {@code ItemPotion.hasEffect}.
- **L105-L105** [Javadoc] → `public static boolean potionGlint(boolean vanilla)`
  > P6, before each return of {@code ItemPotion.hasEffect}: the stashed stack's answer.
- **L115-L115** [Javadoc] → `public static boolean potionGlint(boolean vanilla, ItemStack stack)`
  > {@code ItemPotion.hasEffect}.
- **L123-L123** [Javadoc] → `private static final ThreadLocal<Object[]> SHULKER_ARGS`
  > P7's arguments, stashed at the method's first line: vanilla's ProGuard frames drop the parameters before its returns.
- **L126-L126** [Javadoc] → `public static void shulkerBegin(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face)`
  > P7, from the first line of {@code BlockShulkerBox.getBlockFaceShape}.
- **L131-L131** [Javadoc] → `public static BlockFaceShape shulkerFace(BlockFaceShape vanilla)`
  > P7, before each return of {@code BlockShulkerBox.getBlockFaceShape}: the stashed arguments' answer.
- **L141-L145** [Javadoc] → `public static BlockFaceShape shulkerFace(BlockFaceShape vanilla, IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face)`
  > {@code BlockShulkerBox.getBlockFaceShape}. 1.19.3: while not closed, the support shape is a one-pixel plate on the
  > face opposite the lid, so only that face holds a torch; closed, every face does. 1.12.2 had the lid and base
  > faces unsolid while open, the sides solid, and every face unsolid while moving.

### `HurtTilt`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/HurtTilt.java`

- **L28-L28** [Javadoc] → `private static final Map<EntityPlayerMP, Boolean> FRESH`
  > Players whose hit is a fresh one (not within the half of the hurt cooldown that takes only the excess).
- **L38-L38** [Javadoc] → `public static float direction(double dx, double dz, float yaw)`
  > 1.19.4's {@code hurtDir} for a hit from {@code dx}, {@code dz} away, at the player's {@code yaw}.
- **L43-L43** [Javadoc] → `public static void attack(LivingAttackEvent event)`
  > Before 1.12.2's {@code attackEntityFrom} sorts the hit: whether it lands outside the hurt cooldown.
- **L53-L53** [Javadoc] → `public static void hurt(LivingHurtEvent event)`
  > The hit landed (a shield's block leaves 0): send the direction, as {@code indicateDamage} does.
- **L75-L75** [Javadoc] → `public static java.util.function.BiConsumer<EntityPlayerMP, Float> sender`
  > Sends packet 50; the self-test swaps it to see what would be sent.
- **L81-L81** [Javadoc] → `public static class Packet implements IMessage`
  > Server to client (packet 50): the direction the player's last hit came from, 1.19.4's hurt animation yaw.
- **L104-L104** [Javadoc] → `public static class Handler implements IMessageHandler<Packet, IMessage>`
  > Hands the direction to the client, which sets {@link #client} in its pre-init; names no client type.

### `ItemChanges`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/ItemChanges.java`

- **L77-L77** [Javadoc] → `public static void recipes(RegistryEvent.Register<IRecipe> event)`
  > The four 1.19 shapeless recipes, keeping 1.12.2's names so the recipe book's unlocks still find them.
- **L102-L105** [Javadoc] → `public static void explosion(ExplosionEvent.Detonate event)`
  > Before the blocks go: for each block the explosion destroys, the experience it would drop when mined without a
  > tool ({@code getExpDrop}, 1.12.2's ores and spawner give 1.19's amounts), as orbs at its center.
- **L137-L137** [Javadoc] → `static EntityLivingBase sourceMob(Explosion explosion)`
  > 1.19's {@code Explosion.getSourceMob}: a primed TNT's igniter, a living source, or a projectile's living owner.
- **L160-L160** [Javadoc] → `public static void loot(LootTableLoadEvent event)`
  > 1.19.3's rabbit table: the meat pool's count is 1 instead of 0 to 1; everything else as 1.12.2's.
- **L190-L194** [Javadoc] → `public static void swap(PlayerInteractEvent.RightClickItem event)`
  > 1.19.4: using armor or an elytra while that slot is taken swaps the two (unless the worn piece has Curse of Binding
  > or is the same stack). With the slot empty, 1.12.2's own equip runs, which 1.19.4's matches. Items whose class has
  > its own right-click are left to it.
- **L220-L220** [Javadoc] → `static synchronized boolean plainUse(Item item)`
  > @return true when the item's right-click is {@code ItemArmor}'s or {@code ItemElytra}'s own
- **L240-L240** [Javadoc] → `public static void fuel(FurnaceFuelBurnTimeEvent event)`
  > 1.19's furnace fuel table: scaffolding 50 ticks, as bamboo (1.14 to 1.18: 400). Village &amp; Pillage's block.
- **L252-L252** [Javadoc] → `public static final int SCAFFOLDING_BURN_TIME`
  > 1.19's {@code AbstractFurnaceBlockEntity}: {@code add(map, Blocks.SCAFFOLDING, 50)}, as bamboo.
- **L262-L266** [Javadoc] → `public static void waterBottle(ProjectileImpactEvent.Throwable event)`
  > 1.19.3's {@code ThrownPotion.applyWater}: a splash or lingering water bottle (water with no effects) puts out
  > every burning living thing alive in the box 4 blocks out and 2 up and down whose center is within 4 blocks of
  > the bottle. 1.12.2's own {@code applyWater} still hurts endermen and blazes.

### `Jukeboxes`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/Jukeboxes.java`

- **L45-L45** [Javadoc] → `private static final Map<String, Integer> SECONDS`
  > 1.19.4's {@code RecordItem} lengths in seconds (later discs from their versions' {@code jukebox_song} files).
- **L57-L57** [Javadoc] → `private static final int SONG_END_PADDING`
  > 1.19.4's {@code SONG_END_PADDING}.
- **L70-L72** [Javadoc] → `public static int lengthInTicks(Item item)`
  > @return the song's length in ticks, or -1 for a disc whose length is unknown (it plays until taken out)
- **L88-L88** [Javadoc] → `public static boolean isPlaying(@Nullable TileEntity te)`
  > @return true while the tile's disc is playing (1.19.4's {@code isRecordPlaying})
- **L134-L134** [Javadoc] → `public static void tick(TileEntityJukebox te)`
  > One tick of 1.19.4's {@code JukeboxBlockEntity.tick} (which only runs while the jukebox has a disc).
- **L180-L180** [Javadoc] → `private static void particles(TileEntityJukebox te)`
  > 1.19.4's {@code spawnMusicParticles}: one note 1.2 above the block's bottom center, its color one of four.
- **L213-L216** [Javadoc] → `static final class Discs implements IItemHandler`
  > 1.19.4's jukebox as a one-slot container: a disc goes in only when it is empty ({@code canPlaceItem}) and starts
  > playing ({@code setItem}); taking it out stops it ({@code removeItem}) without popping it into the world.

### `MobChanges`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/MobChanges.java`

- **L121-L121** [Javadoc] → `public static NonNullList<ItemStack> carriedBlockDrops(World world, BlockPos pos, IBlockState state)`
  > What a block drops when mined with a Silk Touch tool: its silk drop when it can be silk harvested, else its drops.
- **L143-L143** [Javadoc] → `public static final double MIN_HEALTH`
  > 1.19.4's {@code AbstractHorse} ranges: {@code generateMaxHealth}, {@code generateJumpStrength}, {@code generateSpeed}.
- **L175-L175** [Javadoc] → `public static double createOffspringAttribute(double a, double b, double min, double max, Random random)`
  > 1.19.4's {@code AbstractHorse.createOffspringAttribute}.
- **L199-L199** [Javadoc] → `static final int NETHER_SPAWN_LIGHT`
  > 1.19.3's Nether {@code monster_spawn_light_level}.
- **L202-L206** [Javadoc] → `public static void netherSpawn(LivingSpawnEvent.CheckSpawn event)`
  > 1.12.2's {@code EntityMob.isValidLightLevel} lets a monster spawn at light {@code i} only if {@code i <= rand(8)}:
  > always in the dark, one try in eight at 7. 1.19.3's Nether takes every spot at 7 or below. For the three mobs
  > 1.19.3 names, the light test is replaced by that; the rest of {@code getCanSpawnHere} stays as vanilla's.
- **L227-L227** [Javadoc] → `public static boolean netherSpawnAllowed(EntityLiving mob)`
  > {@code EntityMob.getCanSpawnHere} with 1.19.3's Nether light test in place of 1.12.2's.

### `RulesEvents`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/RulesEvents.java`

- **L83-L83** [Javadoc] → `public static boolean noSpawnOn(Block block)`
  > @return true for a block 1.19.3 never lets a mob spawn on

### `RulesHooks`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/RulesHooks.java`

- **L45-L45** [Javadoc] → `public static final String[][] RULES`
  > Every rule with its default, in the order 1.19.4's GameRules lists them.
- **L61-L61** [Javadoc] → `public static boolean bool(World world, String rule, boolean def)`
  > A boolean rule, or its default where the world does not have it (yet).
- **L77-L80** [Javadoc] → `public static final java.util.Set<String> TNT_EXPLODERS`
  > Other backports' entities whose explosions are TNT's ({@code ExplosionInteraction.TNT}), by class name: Game Drops
  > Backport's TNT cube (26.2, {@code SulfurCube}'s explosion). Another mod may add its own.
- **L84-L84** [Javadoc] → `public static String decayRule(Explosion explosion)`
  > The rule this explosion's drops follow.
- **L125-L125** [Javadoc] → `public static boolean snowAt(World world, BlockPos pos, boolean checkLight)`
  > In place of {@code world.canSnowAt(pos, checkLight)}: true only where 1.12.2 is to place its one layer.
- **L145-L145** [Javadoc] → `private static boolean snowCould(World world, BlockPos pos)`
  > 1.12.2's canSnowAtBody for a position that already holds snow: cold enough, in the world, dark enough.
- **L165-L165** [Javadoc] → `public static int vineRoll(int roll, World world)`
  > P15: doVinesSpread. A roll that is never 0 is a vine that never spreads (1.19.4's VineBlock.randomTick).
- **L170-L170** [Javadoc] → `public static int blockLimit()`
  > P16: commandModificationBlockLimit (1.19.4), for /fill and /clone, on the running server.
- **L175-L175** [Javadoc] → `public static int blockLimit(MinecraftServer server)`
  > commandModificationBlockLimit on {@code server}, or 1.12.2's 32768.
- **L188-L188** [Javadoc] → `public static WeightedSpawnerEntity newSpawnData(WeightedSpawnerEntity pig)`
  > The first spawn data of every spawner: 1.12.2's pig, or nothing.
- **L206-L206** [Javadoc] → `public static Entity spawnerEntity(NBTTagCompound tag, World world, boolean spawn)`
  > Client: the mob drawn inside, none for an empty spawner (1.12.2 would log a warning every frame).

### `ChangesClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/changes/client/ChangesClient.java`

- **L29-L29** [Javadoc] → `public static Map<Block, String> doors()`
  > The vanilla doors and their blockstate files of ours (1.19's names).

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturethewildupdate/client/ClientSetup.java`

- **L66-L70** [Javadoc] → `private static void clientTest()`
  > A test build's client test, reached by name (a release has no test classes): {@code runClient -Pclienttest=darkness}
  > (or {@code rootscrack}),
  > or a file {@code selftest-darkness} in the game directory (a test instance, whose JVM arguments the launcher keeps).

### `LayerGlState`

`src/main/java/com/canoestudio/retrofuturethewildupdate/client/LayerGlState.java`

- **L47-L47** [Javadoc] → `public static LayerGlState capture()`
  > The state now, in GL and in GlStateManager's cache.
- **L52-L55** [Javadoc] → `public void restore()`
  > Back to the captured state, in GL and in GlStateManager's cache, and the color to white as vanilla's layers leave
  > it (GL's current color is undefined after a draw with a color array, so it is not read).
- **L78-L78** [Javadoc] → `private static void raw(int capability, boolean on)`
  > GL only, behind the cache: how the caller had it.
- **L133-L133** [Javadoc] → `private static final class Cache`
  > GlStateManager's cached values for lighting, blend, alpha test and the depth mask.
- **L138-L138** [Javadoc] → `static Field on`
  > BooleanState's own boolean.
- **L140-L140** [Javadoc] → `static Object depth`
  > The state object holding the depth test; its one boolean is the depth mask.
- **L207-L207** [Javadoc] → `private static int capability(Object o) throws IllegalAccessException`
  > A BooleanState's capability: an object with exactly one int and one boolean field; else -1.

### `Content`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/Content.java`

- **L24-L27** [Javadoc] → `public static final Composting COMPOST`
  > Items this mod makes compostable, for Village &amp; Pillage's composter: asked for while items register, handed
  > over from init (Backport Core's {@code compat.Composting}, Core 1.6.0).
- **L31-L31** [Javadoc] → `private static final Map<Item, Map<Integer, String>> ITEM_MODELS`
  > item -> (metadata -> model name under this mod's {@code models/item/}), in registration order
- **L34-L34** [Javadoc] → `private static final List<Block> BLOCKS`
  > Every block registered through here, for the blockstate check.
- **L44-L49** [Javadoc] → `public static <B extends Block> B block(IForgeRegistry<Block> registry, String name, B block, @Nullable String tool)`
  > Names and registers a block. Its item, if it has one, is registered separately with
  > {@link #registerBlockItem} in the item event.
  >
  > @param tool the harvest tool ("axe", "pickaxe", "shovel"), or null for none
- **L61-L61** [Javadoc] → `public static ItemBlock registerBlockItem(IForgeRegistry<Item> registry, Block block)`
  > Registers a plain {@link ItemBlock} for a block, with its model at metadata 0.
- **L67-L67** [Javadoc] → `public static <I extends Item> I blockItem(IForgeRegistry<Item> registry, Block block, I item)`
  > Registers a given item for a block, under the block's name, with its model at metadata 0.
- **L83-L83** [Javadoc] → `public static <I extends Item> I item(IForgeRegistry<Item> registry, String name, I item)`
  > Names and registers an item, with its model at metadata 0.
- **L93-L93** [Javadoc] → `public static void model(Item item, int meta, String model)`
  > Asks the client for one more model: {@code models/item/<model>.json} for this metadata.
- **L103-L103** [Javadoc] → `public static Map<Item, Map<Integer, String>> itemModels()`
  > @return every item model request, for the client and the self-test
- **L108-L108** [Javadoc] → `public static List<Block> blocks()`
  > @return every block registered through here
- **L113-L113** [Javadoc] → `private static final List<Block> MULTIPART`
  > Blocks drawn from a multipart-only blockstate: every state maps to the one model name "multipart".
- **L116-L122** [Javadoc] → `public static void multipart(Block block)`
  > Declares that a block's blockstate file is multipart-only.
  >
  > <p>The client then maps every state to one model name instead of one per state - the parts are
  > picked from the state when drawn, so nothing is lost, and a block whose states multiply (water's
  > LEVEL alone is 16) never asks the model loader for thousands of identical models.
- **L131-L131** [Javadoc] → `private static final Map<Block, List<IProperty<?>>> IGNORED`
  > Properties the client's state mapper leaves out of a block's variant names, per block.
- **L134-L138** [Javadoc] → `public static void ignore(Block block, IProperty<?>... properties)`
  > Declares properties a block's blockstate file does not name, as vanilla does for a door's
  > {@code powered} or a slab's one-value {@code variant}. The client maps states without them, and the
  > self-test's state dump leaves them out the same way, so the asset check sees what the client sees.
- **L148-L148** [Javadoc] → `public static Map<Block, List<IProperty<?>>> ignoredProperties()`
  > @return every block with ignored properties, and those properties
- **L153-L153** [Javadoc] → `public static List<IProperty<?>> ignored(Block block)`
  > @return the properties ignored for one block (empty if none)

### `Guard`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/Guard.java`

- **L16-L19** [Javadoc] → `public static void warnOnce(String key, String message, Throwable e)`
  > Logs a failure a feature falls back from, at WARN with the exception, once per key for the session. Unlike
  > {@link #caught} it never throws, in a self-test run either: the fallback is the intended behavior.
- **L26-L30** [Javadoc] → `public static void caught(String site, Throwable e)`
  > Logs {@code e} for {@code site} (once per session) and returns, or throws it again in a self-test run.
  >
  > @param site what was skipped, for the log ("ancient city lava level")

### `ModBuilding`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/ModBuilding.java`

- **L32-L32** [Javadoc] → `public static class Stairs extends BlockStairs implements Waterloggable`
  > Stairs of a block; strength and sound come from the block's state, as vanilla's.
- **L40-L44** [Javadoc] → `public static class Wall extends BlockWall implements Waterloggable`
  > A wall of a block. Extending {@link BlockWall} is what makes it join vanilla's walls and fences as
  > walls do. Vanilla's {@code variant} (cobblestone or mossy) cannot be removed, so it stays at its first
  > value and the blockstate file ignores it.
- **L87-L91** [Javadoc] → `public abstract static class Slab extends BlockSlab implements Waterloggable`
  > A slab, in 1.12.2's two-block form: {@link Half} and its {@link Double}. {@link BlockSlab} insists on a
  > variant property; here it has one value. {@link #isDouble()} is answered by the subclass, because the
  > superclass constructor asks before any field is set.
- **L94-L94** [Javadoc] → `public boolean canHoldWater(IBlockState state, IBlockAccess world, BlockPos pos)`
  > 1.19: a slab holds water, a double slab (a full block) does not.
- **L102-L102** [Javadoc] → `public enum Variant implements IStringSerializable`
  > The only variant.
- **L178-L178** [Javadoc] → `public static class Half extends Slab`
  > The slab itself.
- **L191-L191** [Javadoc] → `public static class Double extends Slab`
  > Two slabs in one space; no item of its own, drops two halves.

### `Owners`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/Owners.java`

- **L13-L13** [Javadoc] → `public static final String VILLAGE_AND_PILLAGE`
  > 1.14: the wandering trader, pillager outposts, scaffolding, the composter, sign dyeing, stripped logs.
- **L16-L16** [Javadoc] → `public static final String BUZZY_BEES`
  > 1.15: bee nests (in mangrove trees).
- **L19-L19** [Javadoc] → `public static final String CAVES_AND_CLIFFS`
  > 1.17 and 1.18: goats, deepslate, pointed dripstone, rooted dirt, moss, amethyst, glow lichen.
- **L22-L22** [Javadoc] → `public static final String UPDATE_AQUATIC`
  > 1.13: kelp, seagrass and the water plants' technique.
- **L24-L24** [Javadoc] → `public static final String GAME_DROPS`
  > Game Drops Backport (26.x): 26.1 took name tags out of the ancient city's chests.
- **L30-L30** [Javadoc] → `public static boolean present(String owner)`
  > @return true if the owning mod is installed, so its block is used and ours is never registered
- **L35-L38** [Javadoc] → `public static Block block(String owner, String name)`
  > @return the block registered under {@code owner:name} if the owner is installed, else ours under
  > this mod's id; null if neither exists (the stream that would register ours is switched off)
- **L46-L46** [Javadoc] → `public static Item item(String owner, String name)`
  > @return the item for {@code name} the same way as {@link #block}, or null
- **L54-L58** [Javadoc] → `public static Item ours(String name)`
  > Looks up another stream's item by name, so streams never link against each other's classes.
  >
  > @return this mod's item {@code name}, or null when its stream is switched off
- **L65-L65** [Javadoc] → `public static Block ourBlock(String name)`
  > As {@link #ours(String)}, for blocks.

### `VanillaRecipes`

`src/main/java/com/canoestudio/retrofuturethewildupdate/common/VanillaRecipes.java`

- **L25-L29** [Javadoc] → `public static boolean exclude(IForgeRegistry<IRecipe> registry, String name, Predicate<ItemStack> reject)`
  > Makes every ingredient of a registered recipe refuse the stacks {@code reject} accepts.
  >
  > @return true if the recipe was found and changed
- **L61-L61** [Javadoc] → `private static final class Excluding extends Ingredient`
  > An ingredient that is another one minus some stacks.

### `AncientCityLoot`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/AncientCityLoot.java`

- **L118-L118** [Javadoc] → `private static void add(List<LootEntry> entries, @Nullable Item item, String name, int weight, LootFunction... functions)`
  > An entry for an item that may be absent; absent, an empty entry of the same weight.
- **L162-L165** [Javadoc] → `static final class StewEffect extends LootFunction`
  > 1.19's {@code set_stew_effect} for the ice box: one of night vision (7 to 10 seconds) or blindness (5 to 7), in
  > 1.14's stew layout ({@code Effects: [{EffectId: byte, EffectDuration: int}]}), which Village &amp; Pillage reads.

### `DeepDark`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDark.java`

- **L17-L17** [Javadoc] → `public static final int MIN_Y_119`
  > 1.19's deep dark heights this mod uses without 1.18 terrain, in 1.19's coordinates.
- **L19-L19** [Javadoc] → `public static final int SHIFT`
  > How far 1.19's heights move up in a world that starts at y 0.
- **L30-L30** [Javadoc] → `private static final String TERRAIN_BEARDIFIER`
  > The 1.18 terrain's Beardifier, whose BEARD_BOX field says it carves 1.19's beard_box (DD-5).
- **L34-L38** [Javadoc] → `public static boolean terrainCarvesCities(World world)`
  > @return true where the world's terrain carves an ancient city's {@code beard_box} in its own noise: 1.18 terrain
  >     whose Beardifier has it (Backport Core's {@code TerrainAdaptation} has no way to ask yet). Elsewhere the city
  >     carves its beard into the blocks itself.
- **L56-L56** [Javadoc] → `public static int shift(World world)`
  > @return how far 1.19's y moves in this world: 0 where the world goes down to y -64, else 59
- **L61-L61** [Javadoc] → `private static final java.util.Map<World, int[]> HEIGHTS`
  > By world: its whole height range, {min, max exclusive}.
- **L64-L69** [Javadoc] → `public static int minY(World world)`
  > @return the world's lowest buildable y, whatever height scope the caller is in. Farmer's Future Delight answers
  >     0 inside the legacy scope it populates in, so asking there would move the deep dark and its cities up 59 to
  >     1.12's heights; asked inside {@link WorldHeights#enterFullHeight} it answers its real -64, as it does for
  >     {@code /locate}.
- **L74-L74** [Javadoc] → `public static int maxYExclusive(World world)`
  > @return one above the world's highest buildable y, whatever height scope the caller is in
- **L98-L98** [Javadoc] → `public static boolean modern(World world)`
  > @return true when 1.18 terrain answers this world's 3D biomes
- **L103-L103** [Javadoc] → `public static String modernBiome(World world, BlockPos pos)`
  > @return the 1.18 terrain's biome id at a block, or null in a world without it
- **L131-L136** [Javadoc] → `public static boolean noiseAt(World world, BlockPos pos)`
  > 1.19's {@code Structure.isValidBiome}: the noise biome of the quart (not the zoomed biome a block reports, which
  > may be a neighbor's). Caves &amp; Cliffs' generator keeps its terrain core's {@code BiomeSource} behind its 3D
  > biomes; reached by reflection until Backport Core's {@code ModernGeneration} offers it
  > ({@code docs/CORE_REQUESTS.md} DD-1). Anywhere else, {@link #at}.
- **L146-L146** [Javadoc] → `static String noiseBiome(World world, int qx, int qy, int qz)`
  > @return the 1.18 noise biome at a quart, or null when this world has none we can reach
- **L190-L190** [Javadoc] → `public static boolean at(World world, BlockPos pos)`
  > @return true if this block is in the deep dark
- **L206-L209** [Javadoc] → `static final int CHANCE`
  > About one land column in this many is high ground on 1.12's Default map (16% of the map, 59% of it land): the
  > deep dark's share for {@link BiomeWeights#hit} when its weight is not 1.
- **L211-L211** [Javadoc] → `static final int CELL_BITS`
  > With a weight other than 1, cells of 2^this blocks (8 chunks) gain or lose the deep dark together.
- **L214-L214** [Javadoc] → `public static boolean column(World world, int x, int z, @Nullable Biome biome)`
  > @return whether a column of a 1.12 map has the deep dark under it, by its biome and the deep dark's weight
- **L219-L222** [Javadoc] → `public static boolean column(long seed, int x, int z, @Nullable Biome biome, double weight)`
  > {@link #column} at a given weight: at 1 exactly {@link #highGround}; 0 never; below 1 high ground in a share
  > {@code weight} of the cells; above 1 high ground and, in some cells, other land (never ocean, river or beach).
- **L234-L234** [Javadoc] → `static long cellHash(long seed, int cellX, int cellZ)`
  > A cell's own number for the world seed (SplitMix64's finalizer over the seed and the cell).
- **L244-L244** [Javadoc] → `static boolean land(@Nullable Biome biome)`
  > @return false for ocean, river and beach biomes (and none): the deep dark is never under them
- **L250-L250** [Javadoc] → `static boolean flat(@Nullable Biome biome)`
  > @return whether a superflat world's biome is the deep dark: only the deep dark biome itself
- **L255-L255** [Javadoc] → `public static boolean highGround(@Nullable Biome biome)`
  > The stand-in for 1.19's low erosion in a 1.12 biome map.

### `DeepDarkContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDarkContent.java`

- **L44-L44** [Javadoc] → `public static boolean cities()`
  > Ancient cities generate (the stream is on).
- **L59-L59** [Javadoc] → `public static IBlockState fillBlock()`
  > The deepslate the deep dark is made of: Caves &amp; Cliffs', our copy, or stone.
- **L91-L91** [Javadoc] → `public static void preInit()`
  > From pre-init.
- **L108-L108** [Javadoc] → `public static void init()`
  > From init.
- **L136-L136** [Javadoc] → `static ResourceLocation id(String path)`
  > @return the id the templates' loot tables are served under

### `DeepDarkFeatures`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDarkFeatures.java`

- **L63-L63** [Javadoc] → `private static boolean column(World world, int x, int z)`
  > @return whether the deep dark is under this column of a 1.12 map ({@link DeepDark#column})
- **L68-L68** [Javadoc] → `static void decorate(World world, int chunkX, int chunkZ, DeepDarkPending.Entry entry)`
  > A populate area's deep dark decoration, its chunks all generated: the city's patches, then the features.
- **L89-L89** [Javadoc] → `static Random chunkRandom(long worldSeed, int chunkX, int chunkZ)`
  > A random of the chunk's own (Forge's populate seeding, salted), the same whenever its decoration runs.
- **L171-L171** [Javadoc] → `static boolean canBePlacedOn(IBlockState state)`
  > 1.19's {@code can_be_placed_on}: stone, andesite, diorite, granite, dripstone block, calcite, tuff, deepslate.
- **L196-L196** [Javadoc] → `public static final class Waiting`
  > Runs the deep dark decoration left waiting once its chunks are loaded together ({@link DeepDarkPending#tick}).
- **L209-L209** [Javadoc] → `public static final class Spawns`
  > No natural spawns in the deep dark.

### `DeepDarkPending`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepDarkPending.java`

- **L20-L20** [Javadoc] → `static final int REACH_BEFORE`
  > Chunks a populate area's decoration can touch: one before it to two after, each way.
- **L22-L22** [Javadoc] → `private static final int LOOK`
  > How far from a populated chunk to look for decoration that may have become ready.
- **L25-L25** [Javadoc] → `private final Map<Long, Entry> entries`
  > By populate chunk: whether to run the features, and the city's sculk patches in its area.
- **L34-L34** [Javadoc] → `interface Decorator`
  > What runs a ready chunk's decoration.
- **L53-L53** [Javadoc] → `static ChunkPos populateChunk(BlockPos p)`
  > @return the chunk whose populate area (a half chunk in) holds this block
- **L58-L58** [Javadoc] → `public void cityPatch(BlockPos pos)`
  > A city sculk patch to place with its populate chunk's decoration.
- **L65-L65** [Javadoc] → `void features(int chunkX, int chunkZ)`
  > The chunk's deep dark features, to place with its decoration.
- **L71-L71** [Javadoc] → `public boolean isWaiting(int chunkX, int chunkZ)`
  > @return true if the populate chunk's decoration is waiting
- **L76-L76** [Javadoc] → `public int waiting()`
  > @return the number of populate chunks waiting
- **L91-L91** [Javadoc] → `void runReady(World world, int chunkX, int chunkZ, Decorator decorator)`
  > Runs every waiting decoration near chunk (chunkX, chunkZ) whose chunks are all generated.
- **L120-L120** [Javadoc] → `static final int TICK_INTERVAL`
  > How often, in ticks, {@link #tick} looks for decoration whose chunks have come to be loaded together.
- **L123-L126** [Javadoc] → `void tick(World world, Decorator decorator)`
  > Runs every waiting decoration whose chunks are all loaded: for those left waiting once populating stops nearby
  > (a pregenerator unloads chunks as it goes, so their 4 x 4 may only come together when a player comes by).
- **L148-L148** [Javadoc] → `static boolean ready(World world, int chunkX, int chunkZ)`
  > @return true when every chunk a populate area's decoration can touch is loaded

### `DeepslateCopies`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/DeepslateCopies.java`

- **L54-L54** [Javadoc] → `public static final String[] SETS`
  > The four deepslate kinds that have stairs, slabs and walls.
- **L60-L60** [Javadoc] → `private static final SoundType DEEPSLATE_SOUND`
  > 1.19's {@code SoundType.DEEPSLATE}, {@code POLISHED_DEEPSLATE}, {@code DEEPSLATE_BRICKS}, {@code DEEPSLATE_TILES}.
- **L85-L85** [Javadoc] → `public static SoundType deepslateSound()`
  > @return 1.19's deepslate sound type, under this mod's namespace; registered whenever the deep dark is on
- **L90-L90** [Javadoc] → `public static boolean registered()`
  > @return true when this mod registers its own deepslate (deep dark on, Caves &amp; Cliffs absent)
- **L95-L99** [Javadoc] → `public static Block get(String name)`
  > @param name a block name such as {@code deepslate_tiles} or {@code cobbled_deepslate_wall}
  > @return Caves &amp; Cliffs' block of that name when it is installed (after block registration), else ours;
  > null when neither exists
- **L108-L108** [Javadoc] → `public static String full(String set)`
  > Full block name for a set ("deepslate_brick" -> "deepslate_bricks").
- **L241-L241** [Javadoc] → `public static class Pillar extends BlockRotatedPillar`
  > Deepslate: an axis, as logs have; without Silk Touch it drops another block (cobbled deepslate).
- **L273-L273** [Javadoc] → `public static class Stairs extends ModBuilding.Stairs implements Waterloggable`
  > Stairs that hold water, as the owner's do.
- **L280-L280** [Javadoc] → `public static class Slab extends ModBuilding.Slab.Half implements Waterloggable`
  > A half slab that holds water, as the owner's does.
- **L286-L286** [Javadoc] → `String set()`
  > The set this slab belongs to, from its registry name ("deepslate_tile_slab" -> "deepslate_tile").
- **L298-L298** [Javadoc] → `public static class DoubleSlab extends ModBuilding.Slab.Double implements Waterloggable`
  > A double slab: a full block, holding no water.
- **L310-L319** [Javadoc] → `public static class Wall extends Block implements Waterloggable`
  > A wall with current Java's sides, the owner's states exactly: {@code up} and each side none, low or tall,
  > all worked out in {@link #getActualState}; metadata is always 0.
  >
  > <ul>
  >   <li>A side connects to walls (these and 1.12's), fence gates, panes and iron bars, and solid faces.</li>
  >   <li>A side is tall when the block above has a solid bottom or is a wall connected the same way.</li>
  >   <li>The post is dropped only on a straight run with matching sides and nothing above that needs it.</li>
  > </ul>
- **L346-L346** [Javadoc] → `private static final double COLLISION_TOP`
  > Entities cannot step or jump over a wall: its collision is a block and a half tall.
- **L389-L389** [Javadoc] → `protected boolean connects(IBlockAccess world, BlockPos pos, EnumFacing facing)`
  > @return whether this wall at {@code pos} joins what is on its {@code facing} side
- **L438-L438** [Javadoc] → `protected boolean needsPost(IBlockState above, IBlockState aboveActual)`
  > @return true for what stands on a wall's post: another post, torches, lanterns, signs, banners, end rods

### `AncientCityStructure`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/AncientCityStructure.java`

- **L32-L32** [Javadoc] → `public static int startY(World world)`
  > @return the start height in this world: -27, or 32 where the world starts at y 0
- **L37-L37** [Javadoc] → `public static CityLayout.Stub stub(World world, int chunkX, int chunkZ)`
  > The stub 1.19 checks the biome at, or null if there is no start. Draws from a fresh start random.
- **L52-L52** [Javadoc] → `static BlockPos quartPos(BlockPos p)`
  > {@code QuartPos.fromBlock}, back to the quart's corner block: where 1.19 samples the noise biome.
- **L57-L57** [Javadoc] → `private static final int REACH_CHUNKS`
  > How far, in chunks, a city's pieces and their beard reach from its start chunk (116 blocks, 12 more, a piece).
- **L60-L60** [Javadoc] → `private boolean building`
  > True while this places starts (iterating its start map), during which a new chunk must not add to the map.
- **L73-L77** [Javadoc] → `public void startsNear(World world, int cx, int cz, Consumer<StructureStart> out)`
  > Backport Core's terrain adaptation planner: every start whose box, grown by 12 blocks, reaches chunk (cx, cz),
  > laid out (and kept) as the populate step will lay it out. Loads no chunks: the biome check reads the terrain's
  > noise biome.
- **L113-L113** [Javadoc] → `static boolean reaches(StructureBoundingBox b, int cx, int cz)`
  > Whether a box grown by 12 blocks (the beard's reach) reaches chunk (cx, cz).
- **L126-L126** [Javadoc] → `public Start()`
  > For loading.
- **L158-L163** [Javadoc] → `static void updateVeinsAtEdges(World world, List<StructureComponent> components, StructureBoundingBox area)`
  > 1.17's {@code StructureTemplate.updateShapeAtEdge}, for the veins and the glow lichen: a neighbor's decoration grew
  > them on rock this area's pieces and beard have since taken away (the vein or lichen at x 7 of a chunk on rock at
  > x 8, where this area starts). Each one in the area and the ring around it drops the faces left without support,
  > as 1.19's multiface blocks do; 26.3 has the beard in the noise, so no rock goes after the lichen grows.
- **L195-L195** [Javadoc] → `static boolean isLichen(net.minecraft.block.state.IBlockState s)`
  > @return true for Caves &amp; Cliffs' glow lichen (any of its four blocks)
- **L202-L206** [Javadoc] → `public static final class PrimerBeard`
  > 1.12.2's terrain: each new chunk gets the beard of the cities that reach it in its primer, before the carvers
  > and before anything is decorated ({@link CityBeard#carvePrimer}). Not in 1.18 terrain, which has no 1.12 primer
  > for the depths and carves the beard itself.
- **L235-L235** [Javadoc] → `public static List<CityPiece> layout(World world, int chunkX, int chunkZ)`
  > The pieces of the city starting in this chunk. Loads nothing.

### `CityBeard`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityBeard.java`

- **L20-L20** [Javadoc] → `static final double ROCK`
  > {@code squeeze(1)}: 1/2 - 1/24.
- **L23-L23** [Javadoc] → `private static final float[] KERNEL`
  > 1.19.2's BEARD_KERNEL: exp(-lengthSquared(x, y + 0.5, z) / 16), x, y and z -12..11, as floats.
- **L42-L45** [Javadoc] → `public static double density(List<? extends StructureComponent> components, int x, int y, int z)`
  > 1.19.2's terrain beard at a block: {@code Beardifier.compute} of the chunk holding it over a city's pieces (every
  > rigid one {@code beard_box}), as the 1.18 terrain adds it to its density.
- **L65-L65** [Javadoc] → `interface Blocks2`
  > Where a carve reads and writes blocks: the world, or a chunk's primer.
- **L72-L76** [Javadoc] → `public static void carvePrimer(World world, ChunkPrimer primer, int chunkX, int chunkZ, List<StructureComponent> components)`
  > Carves the city's beard into a chunk as it is generated (Forge's {@code ReplaceBiomeBlocks}, before 1.12.2's
  > carvers): the nearest 1.12 has to 1.19 adding it to the noise, so it is there before any chunk around is
  > decorated and no sculk grows on rock it takes away. Heights 0 to 255.
- **L94-L97** [Javadoc] → `static void carve(World world, List<StructureComponent> components, StructureBoundingBox chunk)`
  > Carves the beard of a city's pieces into one populate area (x and z of {@code chunk}), for a chunk generator
  > that does not let it into the primer; where it did, this finds the beard already there.
- **L172-L175** [Javadoc] → `static double compute(List<int[]> rigids, List<int[]> junctions, int x, int y, int z)`
  > 1.19.2's {@code Beardifier.compute} at a block, every piece {@code beard_box}: the pieces, then the junctions
  > that its chunk's Beardifier keeps (sources inside the chunk grown by 12, exclusive).
- **L196-L196** [Javadoc] → `static double contribution(int x, int y, int z, int yToGround)`
  > 1.19.2's {@code getBeardContribution}.
- **L210-L210** [Javadoc] → `private static double fastInvSqrt(double v)`
  > {@code Mth.fastInvSqrt}.

### `CityLayout`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityLayout.java`

- **L23-L23** [Javadoc] → `public static final ResourceLocation START_POOL`
  > {@code Structures.ANCIENT_CITY}'s settings.
- **L28-L28** [Javadoc] → `public static final int START_Y_119`
  > {@code ConstantHeight.of(VerticalAnchor.absolute(-27))}.
- **L31-L31** [Javadoc] → `public static final class Stub`
  > 1.19's {@code GenerationStub}: where the biome is checked, and the pieces.
- **L47-L52** [Javadoc] → `public static Stub start(BlockPos origin, Random random)`
  > The start piece and the stub's position, as {@code JigsawPlacement.addPieces} computes them before any child.
  >
  > @param origin the chunk's corner at the start height
  > @return null when the start pool gives nothing or the template has no anchor
- **L88-L88** [Javadoc] → `public static List<CityPiece> assemble(BlockPos origin, Random random)`
  > The whole city: {@link #start}, then its children. Empty when there is no start.
- **L127-L127** [Javadoc] → `boolean fits(StructureBoundingBox box)`
  > "The box, shrunk by a quarter block, is all inside the free shape."
- **L252-L252** [Javadoc] → `static <T> List<T> shuffled(List<T> in, Random random)`
  > 1.19's {@code Util.shuffledCopy}: a copy, shuffled with n - 1 draws (the same draws as Collections.shuffle).

### `CityLiquids`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityLiquids.java`

- **L29-L29** [Javadoc] → `static final int LAVA_LEVEL`
  > 1.19's carver lava level (above_bottom 8: y -56), moved up by {@link DeepDark#SHIFT}: lava at and below this.
- **L31-L31** [Javadoc] → `static final int LAVA_TOP_112`
  > 1.12.2's carvers put lava where {@code y - 1 < 10}.
- **L33-L33** [Javadoc] → `static final int BEARD`
  > How far past a piece the beard carves: the city's space ends here.
- **L35-L35** [Javadoc] → `static final int FLOW`
  > How far past the city's space a spring's water runs (7 blocks, and lava 3), with a block to spare.
- **L37-L37** [Javadoc] → `static final int LAVA_FLOW`
  > Lava's run in the Overworld (3), with a block to spare.
- **L45-L45** [Javadoc] → `private static final Map<World, Map<Long, int[][]>> BOXES`
  > By world: recently asked chunks' piece boxes ({minX, minY, minZ, maxX, maxY, maxZ} each), most recent last.
- **L50-L53** [Javadoc] → `static int[][] boxes(World world, int cx, int cz)`
  > @return the boxes of the city pieces whose beard reaches chunk (cx, cz) (feature elements, which take no room,
  >     left out); laid out as the populate step lays them out, and kept, as {@link AncientCityStructure#startsNear}
- **L94-L97** [Javadoc] → `static boolean near(World world, int x0, int y0, int z0, int x1, int y1, int z1, int grow, int up)`
  > @return true if the box from (x0, y0, z0) to (x1, y1, z1) comes within {@code grow} blocks (sideways, and below) or
  >     {@code up} blocks (above) of a city piece
- **L114-L118** [Javadoc] → `public static IBlockState springBlock(World world, BlockPos above)`
  > P19: {@code WorldGenLiquids.generate}'s first block read (the stone it needs above the spring) goes through here.
  > Where the spring's water or lava could run into a city, the answer is air, and the spring is not placed: 26.3's
  > deep dark has no springs.
- **L134-L138** [Javadoc] → `public static int lakeHeight(int y, BlockPos corner, World world)`
  > P20: {@code WorldGenLakes.generate}'s height test ({@code position.getY() <= 4}: no lake), once it has gone down
  > through the air, goes through here with the lake's corner. A lake whose 16 x 8 x 16 could reach a city answers
  > 0, and is not placed: 26.3's deep dark has no lakes.
- **L156-L159** [Javadoc] → `public static final class Carvers`
  > Wraps the cave and ravine carvers of 1.12 terrain (vanilla's, RTG's, or whatever another mod put there before
  > us) so that around a city, each leaves 1.19's lava level: lava from {@link #LAVA_LEVEL} + 1 to 10 becomes air.
- **L170-L170** [Javadoc] → `static final class Carver extends MapGenBase`
  > A carver, then 1.19's lava level around a city.
- **L192-L192** [Javadoc] → `static int lavaLevel(ChunkPrimer primer, int chunkX, int chunkZ, int[][] boxes)`
  > @return how many lava blocks over 1.19's lava level, within the city's space and a flow of it, became air

### `CityPiece`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityPiece.java`

- **L27-L27** [Javadoc] → `private int[] junctions`
  > 1.19's {@code JigsawJunction}s: source x, source ground y, source z, three ints each, in the order added.
- **L30-L30** [Javadoc] → `public CityPiece()`
  > For loading.
- **L42-L42** [Javadoc] → `void addJunction(int x, int groundY, int z)`
  > {@code PoolElementStructurePiece.addJunction}.
- **L84-L84** [Javadoc] → `public boolean isFeature()`
  > @return true for a feature element (the sculk patches), which take no room

### `CityProcessors`

`src/main/java/com/canoestudio/retrofuturethewildupdate/deepdark/city/CityProcessors.java`

- **L18-L18** [Javadoc] → `public static final Set<String> REPLACEABLE`
  > 1.19.2's {@code #ancient_city_replaceable}.
- **L42-L42** [Javadoc] → `static final TemplateProcessor ROT`
  > {@code BlockRotProcessor(#ancient_city_replaceable, 0.95)}: a listed block is left out one time in twenty.
- **L65-L65** [Javadoc] → `static final TemplateProcessor PROTECTED`
  > {@code ProtectedBlockProcessor(#features_cannot_replace)}: bedrock, spawners, chests, end portal frames, reinforced deepslate.

### `AnimationClock`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/AnimationClock.java`

- **L25-L25** [Javadoc] → `public void updateTime(float ageInTicks, float speed)`
  > Advances to {@code ageInTicks} (partial ticks included), {@code speed} times as fast.

### `AxolotlPrey`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/AxolotlPrey.java`

- **L22-L22** [Javadoc] → `public static void init()`
  > Called from the frogs' init, once the tadpole is registered.
- **L29-L29** [Javadoc] → `public static boolean add()`
  > @return true if the tadpole is in C&amp;C's hunt targets now
- **L52-L52** [Javadoc] → `public static final class Events`
  > C&amp;C's config screen syncs its fields from the file on the change event; the list is topped up after.

### `BlockFroglight`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/BlockFroglight.java`

- **L9-L9** [Javadoc] → `public static final Material MATERIAL`
  > 1.19's {@code Material.FROGLIGHT}: solid, any tool, pushable.

### `BlockFrogspawn`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/BlockFrogspawn.java`

- **L38-L38** [Javadoc] → `public static final Material MATERIAL`
  > 1.19's {@code Material.FROGSPAWN}: no collision, not solid, destroyed when pushed.
- **L45-L45** [Javadoc] → `static int minHatchDelay`
  > Hatch delay bounds, changeable by the self-test as 1.19's game tests do.
- **L49-L49** [Javadoc] → `public static void setHatchDelay(int min, int max)`
  > 1.19's {@code setHatchDelay}, for tests.
- **L93-L96** [Javadoc] → `public static boolean mayPlaceAt(IBlockAccess world, BlockPos pos)`
  > 1.19's {@code mayPlaceOn}: a water source below (1.19's {@code Fluids.WATER}, so also the water a
  > waterlogged block holds, with Fluidlogged API), and no fluid here.
- **L102-L102** [Javadoc] → `static boolean isWaterSource(IBlockAccess world, BlockPos pos)`
  > @return true for still water: a water source block, or the water a waterlogged block holds
- **L117-L117** [Javadoc] → `static int hatchDelay(Random random)`
  > 1.19's {@code nextInt(min, max)}: min inclusive, max exclusive.

### `EntityFrog`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/EntityFrog.java`

- **L61-L61** [Javadoc] → `int longJumpCooldown`
  > {@code LONG_JUMP_COOLDOWN_TICKS}: 100 to 140 ticks between long jumps.
- **L63-L63** [Javadoc] → `boolean midJump`
  > {@code LONG_JUMP_MID_JUMP} and how long it has lasted.
- **L66-L66** [Javadoc] → `boolean pregnant`
  > {@code IS_PREGNANT}.
- **L68-L68** [Javadoc] → `EntityFrog breedTarget`
  > {@code BREED_TARGET}.
- **L71-L71** [Javadoc] → `EntityLivingBase nearestAttackable`
  > {@code NEAREST_ATTACKABLE}, refreshed every 20 ticks as 1.19's sensors are.
- **L74-L74** [Javadoc] → `final List<UUID> unreachable`
  > {@code UNREACHABLE_TONGUE_TARGETS}: up to 5, forgotten 100 ticks after the last was added.
- **L77-L77** [Javadoc] → `UUID leashingPlayer`
  > A player who used a lead on this frog last tick, for <i>When the Squad Hops into Town</i>.
- **L81-L81** [Javadoc] → `public final AnimationClock jumpAnimation`
  > Client animation clocks, 1.19's {@code AnimationState}s.
- **L115-L119** [Javadoc] → `public static class FrogNavigator extends PathNavigateGround`
  > The land navigator, on 1.19's frog node evaluator. {@link #pathAnywhere} is 1.19's {@code
  > AmphibiousPathNavigation.createPath}, which paths from wherever the frog is ({@code canUpdatePath} is always
  > true): 1.12.2's ground navigator gives no path at all while the frog is off the ground.
- **L135-L138** [Javadoc] → `public net.minecraft.pathfinding.Path pathAnywhere(Entity target)`
  > A path to an entity, from wherever the frog is, without touching the path it follows. Null when the
  > frog's own node is already the closest one to the target (1.12.2's pathfinder gives no one-node path).
- **L152-L152** [Javadoc] → `public PathNavigateSwimmer swimNavigator()`
  > The underwater navigator (see the class comment).
- **L239-L239** [Javadoc] → `private Activity pickActivity()`
  > 1.19's {@code FrogAi.updateActivity}: the first valid of tongue, lay spawn, long jump, swim, idle.
- **L288-L288** [Javadoc] → `private void serverBrainTick()`
  > Sensors, timers and the activity, before the tasks run.
- **L365-L365** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > 1.19's {@code Frog.travel}, plus 1.19's frictionless flight during a long jump.
- **L385-L385** [Javadoc] → `double jumpBoostPower()`
  > {@code getJumpBoostPower}: 0.1 per Jump Boost level.
- **L418-L418** [Javadoc] → `public EntityAgeable createChild(EntityAgeable partner)`
  > Frogs breed into frogspawn, never into a child.
- **L425-L425** [Javadoc] → `void spawnChildFromBreeding(EntityFrog partner)`
  > 1.19's {@code Frog.spawnChildFromBreeding}: the mother becomes pregnant, both rest 6000 ticks.
- **L446-L446** [Javadoc] → `public static boolean canEat(EntityLivingBase target)`
  > 1.19's {@code Frog.canEat}: slimes and magma cubes of size 1 (and nothing else).
- **L470-L470** [Javadoc] → `public IEntityLivingData onInitialSpawn(DifficultyInstance difficulty, @Nullable IEntityLivingData data)`
  > 1.19's {@code finalizeSpawn}: the variant from the biome it is created in.
- **L526-L529** [Javadoc] → `static class FrogNodeProcessor extends WalkNodeProcessor`
  > 1.19's {@code FrogNodeEvaluator}: a spot above a lily pad (or Caves &amp; Cliffs' big dripleaf) counts as
  > open, never as ground to walk on: frogs reach lily pads by long jumps.

### `EntityTadpole`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/EntityTadpole.java`

- **L31-L31** [Javadoc] → `public static final int TICKS_TO_BE_FROG`
  > {@code Tadpole.ticksToBeFrog}
- **L67-L67** [Javadoc] → `public void onEntityUpdate()`
  > Out of water it loses a point of air a tick and, from -20, takes 2 drowning damage each second.
- **L104-L104** [Javadoc] → `public void setAge(int age)`
  > Sets the age, growing into a frog at {@link #TICKS_TO_BE_FROG}.
- **L113-L113** [Javadoc] → `public boolean isBaby()`
  > A tadpole is always a baby the age lock can hold.
- **L119-L119** [Javadoc] → `public int startAge()`
  > 26.3's {@code Tadpole.setAgeLockedData}: the lock puts its age back to 0.
- **L168-L168** [Javadoc] → `public void travel(float strafe, float vertical, float forward)`
  > {@code AbstractFish.travel}: swims at 0.01, slowed by 0.9 a tick, sinking slightly.
- **L233-L233** [Javadoc] → `public void saveToBucketTag(ItemStack stack)`
  > 1.19's {@code Bucketable.saveDefaultDataToBucketTag} and the tadpole's age.
- **L262-L262** [Javadoc] → `public void loadFromBucketTag(NBTTagCompound tag)`
  > 1.19's {@code Bucketable.loadDefaultDataFromBucketTag} and the age.
- **L302-L302** [Javadoc] → `protected boolean canDespawn()`
  > Always "from a bucket" in 1.19: it never despawns.

### `FilledBucketTrigger`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FilledBucketTrigger.java`

- **L33-L33** [Javadoc] → `public static void register()`
  > Adds the trigger to vanilla's list ({@code CriteriaTriggers.register} is private).

### `FrogAi`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogAi.java`

- **L36-L36** [Javadoc] → `public static final int MIN_JUMP_COOLDOWN`
  > {@code TIME_BETWEEN_LONG_JUMPS}: uniform 100 to 140 ticks.
- **L43-L43** [Javadoc] → `public static final double TARGET_DISTANCE`
  > {@code FrogAttackablesSensor.TARGET_DETECTION_DISTANCE}
- **L45-L45** [Javadoc] → `public static final float EATING_DISTANCE`
  > {@code ShootTongue.EATING_DISTANCE}
- **L55-L55** [Javadoc] → `static boolean preferJumpTo(Block block)`
  > 1.19's {@code #frog_prefer_jump_to}: lily pads and big dripleaf.
- **L89-L89** [Javadoc] → `static Vec3d randomSwimPos(EntityCreature mob, int xz, int y)`
  > 1.19's {@code BehaviorUtils.getRandomSwimmablePos}: a random water position within reach.
- **L101-L101** [Javadoc] → `static Vec3d swimTarget(EntityCreature mob)`
  > 1.19's {@code RandomSwim} tiers: keeps going out the same way while the water lasts.
- **L127-L127** [Javadoc] → `static EntityLivingBase findAttackable(EntityFrog frog)`
  > 1.19's {@code NearestVisibleLivingEntitySensor} for frogs: the nearest small slime it can see within 10.
- **L148-L148** [Javadoc] → `static class Panic extends EntityAIBase`
  > 1.19's {@code AnimalPanic}: while hurt in the last 40 ticks, runs to random spots at double speed.
- **L199-L199** [Javadoc] → `static class Tempt extends EntityAIBase`
  > 1.19's {@code FollowTemptation} at 1.25 times speed, stopping within 2.5 blocks; 100-tick cooldown after.
- **L254-L254** [Javadoc] → `static class Tongue extends EntityAIBase`
  > 1.19's {@code ShootTongue}: walks up to a small slime, catches it with its tongue and eats it.
- **L283-L288** [Javadoc] → `private boolean canPathTo(EntityLivingBase target)`
  > 1.19's {@code canPathfindToTarget}: a path (accuracy 0) whose last node is within 1.75 of the target's
  > block, from wherever the frog is (in the air too: 1.19's frog navigator always paths). 1.12.2 gives no
  > path when the frog's own node is already the closest, as next to its prey; that is 1.19's one-node path,
  > measured from the frog's own node.
- **L391-L391** [Javadoc] → `static class MakeLove extends EntityAIBase`
  > 1.19's {@code AnimalMakeLove}: two frogs in love walk together; after 60 to 109 ticks within 3 blocks, one becomes pregnant.
- **L474-L474** [Javadoc] → `static List<BlockPos> manhattan(int range)`
  > Every position within a Manhattan distance box, nearest first, as {@code BlockPos.withinManhattan}.
- **L497-L497** [Javadoc] → `static boolean noCollision(World world, BlockPos pos)`
  > No collision at all at this position (1.19's {@code getCollisionShape(...).isEmpty()}).
- **L503-L507** [Javadoc] → `static class LaySpawn extends EntityAIBase`
  > 1.19's {@code TryFindLandNearWater} (range 8, speed 1) and {@code TryLaySpawnOnWaterNearLand}: a pregnant
  > frog walks to land next to water; on the ground beside open water with air above it, it lays frogspawn
  > there, with the lay-spawn sound, and is no longer pregnant.
- **L565-L565** [Javadoc] → `private void tryLay(World world)`
  > {@code TryLaySpawnOnWaterNearLand.start}.
- **L590-L593** [Javadoc] → `static class FindLand extends EntityAIBase`
  > 1.19's {@code TryFindLand}: in water, heads for the nearest dry spot with solid ground under it
  > (range 8 at 1.5 times speed while swimming, 6 at normal speed otherwise), at most every 60 ticks.
- **L638-L643** [Javadoc] → `static class LongJump extends EntityAIBase`
  > 1.19's {@code LongJumpToPreferredBlock} (and {@code LongJumpToRandomPos}): on land, every 100 to 140
  > ticks, the frog picks a spot up to 4 blocks across and 2 up or down (half the time looking for a lily pad
  > or big dripleaf first) that it cannot simply walk to, crouches for 40 ticks and leaps there on a
  > computed arc (65 to 80 degrees, at most 1.5 blocks a tick, a clear flight).
- **L739-L739** [Javadoc] → `private BlockPos randomCandidate()`
  > Weighted by the squared distance, rounded up, as 1.19's {@code PossibleJump}.
- **L803-L803** [Javadoc] → `private boolean walkable(BlockPos target)`
  > {@code createPath(target, 0, 8)} reaches it: a path to the spot that stays within 8 blocks.
- **L822-L822** [Javadoc] → `private boolean acceptable(BlockPos target)`
  > {@code isAcceptableLandingPosition} with {@code willNotLandInFluid}.
- **L857-L857** [Javadoc] → `private Vec3d jumpForAngle(Vec3d target, int angle)`
  > {@code calculateJumpVectorForAngle}: the launch velocity for an arc at this angle, or null.
- **L900-L900** [Javadoc] → `private boolean clear(Vec3d a, Vec3d b)`
  > {@code isClearTransition}: the frog's box fits all along this step of the flight.
- **L925-L929** [Javadoc] → `static class FrogWander extends EntityAIBase`
  > The idle and swim activities' wandering: 1.19's {@code RunOne} on land (stroll, walk to what it looks
  > at, croak, rest 5 to 20 ticks; weights 1, 1, 3, 2) and its {@code GateBehavior} in water (random swim at
  > 0.75 times speed, else a stroll, then 30 to 60 ticks of drifting).
- **L1005-L1011** [Javadoc] → `static int idleWander(EntityFrog frog, int[] weights)`
  > One weighted pick of stroll / walk to look target / croak / rest, falling to the next when one
  > cannot start, as {@code RunOne} does.
  >
  > @param weights stroll, look-walk, croak, rest
  > @return the index started (2 = croak, the caller runs it), or -1
- **L1060-L1060** [Javadoc] → `static class TadpoleWander extends EntityAIBase`
  > 1.19's {@code TadpoleAi} idle: random swim at half speed (weight 2), toward what it looks at (3), drift (5).

### `FrogContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogContent.java`

- **L51-L51** [Javadoc] → `public static List<Block> froglights()`
  > @return the three froglights, ochre, verdant, pearlescent
- **L106-L106** [Javadoc] → `public static void registerTriggers()`
  > From the mod's pre-init: <i>Bukkit Bukkit</i>'s and <i>When the Squad Hops into Town</i>'s triggers.
- **L112-L112** [Javadoc] → `public static void init()`
  > From the mod's init: natural spawns, the tadpole bucket's dispenser behavior, and axolotls hunting tadpoles.
- **L122-L122** [Javadoc] → `public static void onDrops(LivingDropsEvent event)`
  > 1.19's magma cube and slime loot tables, for a frog's kill.
- **L146-L146** [Javadoc] → `public static void onInteract(PlayerInteractEvent.EntityInteract event)`
  > Remembers who used a lead on a frog; the frog checks next tick that it is now on that player's lead.

### `FrogLeashTrigger`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogLeashTrigger.java`

- **L33-L33** [Javadoc] → `public static void register()`
  > Adds the trigger to vanilla's list ({@code CriteriaTriggers.register} is private).

### `FrogMemory`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogMemory.java`

- **L15-L15** [Javadoc] → `public static final double TEMPT_RANGE`
  > 1.19's {@code TemptingSensor} range for frogs and tadpoles.
- **L17-L17** [Javadoc] → `public static final int TEMPT_COOLDOWN`
  > {@code FollowTemptation.TEMPTATION_COOLDOWN}
- **L26-L26** [Javadoc] → `public Entity lookTarget`
  > {@code LOOK_TARGET}: an entity looked at by {@code LookAtTargetSink}, for 45 to 89 ticks.
- **L30-L30** [Javadoc] → `public int nextLook`
  > {@code RunSometimes(SetEntityLookTarget(player, 6), 30..60)}: ticks until the next look.
- **L33-L33** [Javadoc] → `public int idleTicks`
  > Ticks a "do nothing" behavior still holds the mob idle.
- **L36-L36** [Javadoc] → `void tick(EntityLiving mob, Random random)`
  > Counts the timers down and refreshes the tempting player and the look target, once per tick.
- **L65-L65** [Javadoc] → `static EntityPlayer findTempter(EntityLiving mob)`
  > 1.19's {@code TemptingSensor}: the nearest non-spectator player within 10 holding a slimeball.
- **L83-L83** [Javadoc] → `public static boolean tempts(ItemStack stack)`
  > Frogs' and tadpoles' food: slimeballs.

### `FrogSounds`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogSounds.java`

- **L12-L12** [Javadoc] → `public final class FrogSounds`
  > The frog stream's sound events (current Java's sounds.json) and the froglight and frogspawn sound types.
- **L33-L33** [Javadoc] → `public static final SoundType FROGLIGHT`
  > 1.19's {@code SoundType.FROGLIGHT}.
- **L35-L35** [Javadoc] → `public static final SoundType FROGSPAWN`
  > 1.19's {@code SoundType.FROGSPAWN}.
- **L59-L59** [Javadoc] → `public static List<SoundEvent> all()`
  > @return every sound event of this stream, for the tests

### `FrogSpawns`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogSpawns.java`

- **L28-L28** [Javadoc] → `private static final Set<String> COLD`
  > 1.19's {@code #spawns_cold_variant_frogs}, plus the 1.12.2 biomes 1.18's data fixer turns into them.
- **L38-L38** [Javadoc] → `private static final Set<String> WARM`
  > 1.19's {@code #spawns_warm_variant_frogs}, the same way.
- **L49-L49** [Javadoc] → `private static final Set<String> SPAWN_BIOMES`
  > Biomes frogs spawn in: 1.19's swamp (1.12.2's swampland and its hills) and the mangrove swamp.
- **L58-L58** [Javadoc] → `public static FrogVariant variantFor(Biome biome)`
  > @return the variant a frog created in this biome gets
- **L76-L76** [Javadoc] → `public static boolean spawnsIn(Biome biome)`
  > @return true if frogs spawn naturally in this biome (by name, in any namespace)
- **L81-L84** [Javadoc] → `public static void addSpawns(Biome biome)`
  > Adds frogs to a biome's creature spawns (once). The hook for other terrain: call it for a biome that
  > should have 1.19's swamp frogs.
- **L93-L93** [Javadoc] → `static void addAll()`
  > From init: every registered biome whose name is a swamp's.
- **L103-L103** [Javadoc] → `public static List<Biome> spawnBiomes()`
  > @return the biomes frogs were added to
- **L108-L108** [Javadoc] → `public static boolean spawnableOn(Block block)`
  > 1.19's {@code #frogs_spawnable_on}: grass, mud, mangrove roots, muddy mangrove roots.
- **L114-L114** [Javadoc] → `public static boolean canSpawnAt(World world, BlockPos pos)`
  > 1.19's {@code Frog.checkFrogSpawnRules}: a spawnable block below and raw light above 8.

### `FrogVariant`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/FrogVariant.java`

- **L14-L14** [Javadoc] → `public final String id`
  > 1.19's name, {@code minecraft:temperate} and so on.
- **L16-L16** [Javadoc] → `public final String froglight`
  > The froglight block this variant makes from a small magma cube.
- **L18-L18** [Javadoc] → `public final ResourceLocation texture`
  > {@code textures/entity/frog/<name>_frog.png}
- **L31-L31** [Javadoc] → `public static FrogVariant byId(String id)`
  > @return the variant saved under this name (with or without {@code minecraft:}), or temperate

### `ItemTadpoleBucket`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/ItemTadpoleBucket.java`

- **L38-L38** [Javadoc] → `public net.minecraftforge.common.capabilities.ICapabilityProvider initCapabilities(ItemStack stack, @Nullable NBTTagCompound nbt)`
  > Not a fluid container: emptying it into a tank would lose the tadpole (1.19's is not one either).
- **L45-L45** [Javadoc] → `void registerDispenser()`
  > Registers the dispenser behavior: water out, tadpole out, empty bucket back.
- **L86-L91** [Javadoc] → `boolean place(@Nullable EntityPlayer player, World world, BlockPos pos)`
  > Places a water source as vanilla's water bucket does (evaporating in the Nether), with the tadpole
  > bucket's own emptying sound.
  >
  > @return false if the water could not go there
- **L117-L117** [Javadoc] → `static void release(World world, ItemStack stack, BlockPos pos)`
  > Lets the bucket's tadpole out at a position.

### `SmoothSwimMoveHelper`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/SmoothSwimMoveHelper.java`

- **L25-L25** [Javadoc] → `protected boolean navigating()`
  > @return true while the mob follows a path (frogs have two navigators, see {@link EntityFrog})
- **L72-L72** [Javadoc] → `public void setAction(Action action)`
  > Points the mob at a position directly, without a path (frogs' and tadpoles' swimming).

### `FrogClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/client/FrogClient.java`

- **L17-L17** [Javadoc] → `public final class FrogClient`
  > Renderers for frogs (1.19's model, animations and three textures, shadow 0.3) and tadpoles (shadow 0.14).
- **L26-L26** [Javadoc] → `public static void init()`
  > From the client's pre-init.
- **L57-L57** [Javadoc] → `public static class ModelTadpole extends ModelBase`
  > 1.19's {@code TadpoleModel}: a 3 x 2 x 3 body and a flat tail that wags, faster out of water.

### `Keyframes`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/client/Keyframes.java`

- **L27-L27** [Javadoc] → `static final class Channel`
  > One bone's channel: position, rotation or scale keyframes.
- **L44-L44** [Javadoc] → `public static final class Definition`
  > One animation.
- **L62-L62** [Javadoc] → `public static Map<String, Definition> load(String file)`
  > @return the animations in {@code animations/<file>.json}, read once (empty if missing)
- **L104-L104** [Javadoc] → `public static void animate(Map<String, Part> parts, AnimationClock clock, Definition def, float ageInTicks, float speed)`
  > 1.19's {@code HierarchicalModel.animate}: advances the clock and, if it runs, applies the animation.
- **L115-L115** [Javadoc] → `static void apply(Map<String, Part> parts, Definition def, long millis)`
  > 1.19's {@code KeyframeAnimations.animate}, at full strength.
- **L178-L178** [Javadoc] → `static float catmullrom(float t, float p0, float p1, float p2, float p3)`
  > 1.19's {@code Mth.catmullrom}.

### `ModelFrog`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/client/ModelFrog.java`

- **L13-L13** [Javadoc] → `public class ModelFrog extends ModelBase`
  > 1.19's {@code FrogModel}: its parts, 48 x 48 texture, and its six keyframe animations.

### `Part`

`src/main/java/com/canoestudio/retrofuturethewildupdate/frog/client/Part.java`

- **L28-L28** [Javadoc] → `public Part pose(float x, float y, float z)`
  > Sets and remembers the initial pose (1.19's {@code PartPose.offset}).
- **L42-L42** [Javadoc] → `public void reset()`
  > 1.19's {@code resetPose}.

### `GoatContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/goat/GoatContent.java`

- **L10-L10** [Javadoc] → `public static final String BOAT_ADVANCEMENT`
  > Granted by Core's goat: a player and a goat in the same boat (1.17's, loaded only without Caves &amp; Cliffs).
- **L38-L38** [Javadoc] → `public static void preInit()`
  > From pre-init: asks Core for the goat (with Caves &amp; Cliffs installed, its settings are used instead).
- **L43-L46** [Javadoc] → `public static boolean enabled()`
  > @return true when this mod's goat settings are the ones in use: goats switched on and Caves &amp; Cliffs, the
  > owner, not installed
- **L51-L51** [Javadoc] → `public static boolean on()`
  > @return true once Core's goat is registered in this game

### `Discovery`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/Discovery.java`

- **L41-L41** [Javadoc] → `public static void hide(Enchantment enchantment)`
  > Marks an enchantment as 1.19's undiscoverable and untradeable.
- **L52-L52** [Javadoc] → `public static int swapRandomEnchants(LootTable table)`
  > Swaps every list-less {@code enchant_randomly} in a table; called from the table's load event.
- **L87-L87** [Javadoc] → `static final class DiscoverableEnchantRandomly extends LootFunction`
  > 1.12.2's {@code EnchantRandomly} with an empty list, minus hidden enchantments.
- **L119-L119** [Javadoc] → `public static int rerollTrades(IMerchant merchant, MerchantRecipeList recipes, Random random)`
  > @return how many offers were re-rolled
- **L146-L146** [Javadoc] → `private static void reroll(ItemStack book, ItemStack price, Random random)`
  > 1.12.2's {@code ListEnchantedBookForEmeralds}, over the tradeable enchantments, written into the offer.

### `EnchantmentSwiftSneak`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/EnchantmentSwiftSneak.java`

- **L12-L12** [Javadoc] → `public static final float PER_LEVEL`
  > 1.19's {@code EnchantmentHelper.SWIFT_SNEAK_EXTRA_FACTOR}.
- **L14-L14** [Javadoc] → `public static final float BASE`
  > 1.12.2's and 1.19's base sneaking speed.
- **L46-L46** [Javadoc] → `public boolean canApply(ItemStack stack)`
  > Forge's {@code canApply} asks {@link #canApplyAtEnchantingTable}; the anvil's answer is the item's own.
- **L57-L60** [Javadoc] → `public static float sneakSpeed(Enchantment swiftSneak, EntityLivingBase entity)`
  > @return 1.19's sneaking speed for this entity: {@code clamp(0.3 + 0.15 * level, 0, 1)}, the level being the
  > highest on its worn leggings

### `GoatHorns`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/GoatHorns.java`

- **L26-L26** [Javadoc] → `public static ItemStack create(boolean screaming, UUID goat)`
  > @return the horn this goat drops, or EMPTY when goat horns are switched off
- **L32-L37** [Javadoc] → `public static EntityItem drop(EntityLivingBase goat, boolean screaming)`
  > Throws a goat's horn as 1.19's {@code dropHorn}: from the goat's feet, 0.3-0.7 up and up to 0.2 sideways.
  > The goat's own horn state is the caller's.
  >
  > @return the dropped entity, or null with goat horns off
- **L57-L57** [Javadoc] → `public static boolean snapsHorn(IBlockState state)`
  > 1.19.2's {@code #snaps_goat_horn}: natural logs, stone, packed ice, and iron, coal, copper and emerald ore.
- **L78-L84** [Javadoc] → `public static final Goats.HornSnapping RULE`
  > 1.19's horn snapping, handed to Backport Core's goat ({@code retrofuturecore.goat.Goats#setHornSnapping}) from this
  > mod's init while goat horns are on. Core's goat runs 1.19.2's {@code RamTarget} block ending with it: while it
  > charges with its head lowered, touches no mob, and the block ahead of it (or the one above) is in {@code
  > #snaps_goat_horn}, it plays its ram impact, loses a horn (dropped with {@link ItemsContent#HORN_BREAK}) and ends
  > the ram with a full cooldown.

### `Instrument`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/Instrument.java`

- **L21-L21** [Javadoc] → `public static final int DURATION`
  > 1.19's {@code Instruments.GOAT_HORN_DURATION}: the use time and the cooldown.
- **L23-L23** [Javadoc] → `public static final float RANGE`
  > 1.19's {@code Instruments.GOAT_HORN_RANGE_BLOCKS}.
- **L27-L27** [Javadoc] → `public static final Instrument[] REGULAR`
  > 1.19's {@code #regular_goat_horns} and {@code #screaming_goat_horns}, in their tag order.
- **L37-L37** [Javadoc] → `public String key()`
  > @return {@code minecraft:<id>}, as 1.19 writes it
- **L42-L42** [Javadoc] → `public String soundName()`
  > @return the sound event's path, {@code item.goat_horn.sound.<n>}
- **L47-L47** [Javadoc] → `public String translationKey()`
  > @return the tooltip's translation key, 1.19's {@code instrument.minecraft.<id>} under this mod
- **L52-L52** [Javadoc] → `public static Instrument byName(@Nullable String name)`
  > @return the instrument named by a string, namespaced or not; null if none
- **L70-L73** [Javadoc] → `public static Instrument of(ItemStack stack)`
  > @return the stack's instrument; a horn without one (or with an unknown one) is the first of
  > {@code #goat_horns}, Ponder, as 1.19's {@code InstrumentItem.getInstrument}
- **L87-L87** [Javadoc] → `public static Instrument random(Instrument[] set, Random random)`
  > As 1.19's {@code getRandomElement}: one of the set, uniformly.
- **L92-L95** [Javadoc] → `public static Instrument forGoat(boolean screaming, UUID goat)`
  > The horn a goat drops: 1.19's {@code Goat.createHorn} seeds a random with the goat's UUID hash, so one
  > goat always drops the same instrument.

### `ItemGoatHorn`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemGoatHorn.java`

- **L34-L34** [Javadoc] → `public ItemStack create(Instrument instrument)`
  > @return a horn with this instrument
- **L51-L54** [Javadoc] → `static void play(World world, EntityPlayer player, Instrument instrument)`
  > 1.19's {@code InstrumentItem.play}: the sound for everyone but the player (whose own client plays it
  > from its side of the same call), and the game event.
- **L66-L66** [Javadoc] → `public EnumAction getItemUseAction(ItemStack stack)`
  > 1.12.2 has no horn pose; the item's {@code tooting} model (1.19's) shows it raised instead.

### `ItemMusicDisc`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemMusicDisc.java`

- **L17-L17** [Javadoc] → `public int comparatorSignal()`
  > @return the comparator signal from a jukebox playing this disc (1.19's {@code analogOutput})
- **L22-L22** [Javadoc] → `public SoundEvent music()`
  > @return the disc's sound event (vanilla's getter is client-only)

### `ItemsContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/ItemsContent.java`

- **L109-L112** [Javadoc] → `public static void remapEnchantments(RegistryEvent.MissingMappings<Enchantment> event)`
  > These enchantments go by vanilla's ids ({@code minecraft:swift_sneak}), as current Java lists them: a world saved
  > with this mod's old ids keeps its enchanted items.
- **L166-L166** [Javadoc] → `public static void init()`
  > Called from the mod's init.
- **L179-L179** [Javadoc] → `public static final class Trades`
  > Before a merchant's offers are shown, books naming Swift Sneak are re-rolled ({@link Discovery}).

### `LastDeathLocation`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/LastDeathLocation.java`

- **L82-L82** [Javadoc] → `public void death(LivingDeathEvent event)`
  > 1.19 sets the location in {@code die}, after the death is certain: a cancelled death leaves it.
- **L92-L92** [Javadoc] → `public void clone(PlayerEvent.Clone event)`
  > 1.19's {@code restoreFrom}: kept through death and through the End's exit portal alike.
- **L122-L122** [Javadoc] → `public static class Packet implements IMessage`
  > Server to client (packet 45): the player's own last death location, or none.
- **L150-L150** [Javadoc] → `public static class Handler implements IMessageHandler<Packet, IMessage>`
  > Hands the location to the client, which sets {@link #client} in its pre-init; names no client type.

### `SetInstrument`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/SetInstrument.java`

- **L30-L30** [Javadoc] → `static Instrument[] tag(String options)`
  > @return the instruments a tag name stands for (unknown names: all eight, logged)

### `ItemsClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/client/ItemsClient.java`

- **L23-L23** [Javadoc] → `public static void init()`
  > Called from {@code ClientSetup} in pre-init.
- **L51-L56** [Javadoc] → `public void input(InputUpdateEvent event)`
  > 1.19's {@code LocalPlayer.aiStep}: sneaking input is scaled by {@code clamp(0.3 + 0.15 * Swift Sneak, 0, 1)}
  > instead of 1.12.2's fixed 0.3. This event runs right after 1.12.2 applied its 0.3 and before an item in use
  > slows the input further, the same place in the order as 1.19's. Movement is the client's, as in vanilla, so
  > the server takes it as it is.

### `RecoveryCompassAngle`

`src/main/java/com/canoestudio/retrofuturethewildupdate/items/client/RecoveryCompassAngle.java`

- **L18-L18** [Javadoc] → `static LastDeathLocation lastDeath`
  > The local player's own last death location (1.19 sends only your own).
- **L74-L74** [Javadoc] → `static final class Wobble`
  > 1.19's {@code CompassWobble}.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturethewildupdate/lookfeel/LookAndFeel.java`

- **L14-L18** [Javadoc] → `public static final SliderOption DARKNESS`
  > 1.19's Darkness Pulsing (Accessibility Settings), 0 to 100%: how far the Darkness effect's pulse darkens the
  > screen. 1.19.4's {@code darknessEffectScale}; the warden stream reads it by its id
  > ({@code Presentation.option("retrofuturethewildupdate:darkness_effect_scale")}) or through {@link #darknessScale()}.
- **L22-L22** [Javadoc] → `static final String[] MENU_REMOVED_1_19`
  > Caves &amp; Cliffs' 1.18 menu tracks, which 1.19 took off the title screen.
- **L31-L31** [Javadoc] → `static final String[] MENU_ADDED_1_19`
  > The tracks 1.19 put on the title screen (1.19's {@code music.menu}, weight 1 each, at volume 0.4).
- **L43-L43** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides: hands Core 1.19's pieces.
- **L72-L72** [Javadoc] → `public static float darknessScale()`
  > @return Darkness Pulsing, 0 to 1 (1.19.4's {@code darknessEffectScale().get()})

### `BlockMangroveLeaves`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockMangroveLeaves.java`

- **L24-L24** [Javadoc] → `private static final float[] STICK_CHANCE`
  > 1.19's loot table: the chance of sticks at Fortune 0 to 4.
- **L36-L36** [Javadoc] → `public IBlockState getStateFromMeta(int meta)`
  > Vanilla leaves' layout: bit 4 set = placed by a player (never decays), bit 8 = check decay.
- **L55-L55** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, net.minecraft.util.EnumFacing facing, float hitX, float hitY, float hitZ, int meta, net.minecraft.entity.Ent`
  > A leaf placed by hand never decays, as vanilla's.
- **L92-L92** [Javadoc] → `static final int RANGE`
  > 1.19's leaf range: a log within this many steps through leaves keeps a leaf alive.
- **L116-L116** [Javadoc] → `static boolean logWithin(World world, BlockPos pos, int range)`
  > @return true if a log is reachable from {@code pos} in at most {@code range} steps through leaves
- **L144-L144** [Javadoc] → `public void setFancy(boolean fancy)`
  > Lets the client switch between fancy and fast leaves, as it does for vanilla's.
- **L169-L169** [Javadoc] → `public Boolean waterFlowsThrough(IBlockState state, net.minecraft.world.IBlockAccess world, BlockPos pos, net.minecraft.util.EnumFacing side)`
  > A full collision box: water neither runs out of waterlogged leaves nor in (26.3's canPassThroughWall).

### `BlockMangroveLog`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockMangroveLog.java`

- **L13-L13** [Javadoc] → `public final boolean wood`
  > True for the wood blocks, which show bark (or stripped bark) on every face.
- **L16-L16** [Javadoc] → `public final boolean stripped`
  > True for the stripped log and the stripped wood.

### `BlockMangroveRoots`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockMangroveRoots.java`

- **L30-L30** [Javadoc] → `public static class Roots extends Block implements Waterloggable`
  > {@code mangrove_roots}.
- **L69-L72** [Javadoc] → `public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos)`
  > The crack pass reads the block through the client world, the chunk render through a chunk cache: only the
  > crack pass gets a {@link RootsCrack.View}, which has the model draw the crack's quads.
- **L104-L104** [Javadoc] → `public static class Muddy extends BlockRotatedPillar`
  > {@code muddy_mangrove_roots}.

### `BlockPottedPropagule`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockPottedPropagule.java`

- **L30-L30** [Javadoc] → `private static final AxisAlignedBB POT`
  > Vanilla's flower pot outline: 6 x 6 pixels, 6 high.
- **L39-L43** [Javadoc] → `static boolean tryPot(PlayerInteractEvent.RightClickBlock event, BlockPottedPropagule potted, Block propagule)`
  > Puts a held propagule into an empty vanilla flower pot. Called from the right-click event.
  >
  > @return true if it did (the event is then cancelled)
- **L148-L148** [Javadoc] → `static boolean isEmptyPot(World world, BlockPos pos)`
  > Vanilla's own empty pot, for the tests.

### `BlockPropagule`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/BlockPropagule.java`

- **L30-L30** [Javadoc] → `private static final AxisAlignedBB[] SHAPE`
  > 1.19's shapes by age (hanging); a standing propagule uses the last. Pixels: x/z 7-9, from y to 16.
- **L49-L49** [Javadoc] → `public IBlockState hanging(int age)`
  > @return a new hanging propagule of this age
- **L156-L156** [Javadoc] → `private void advance(World world, BlockPos pos, IBlockState state, Random random)`
  > A sapling's two steps: stage 0 to 1, then a tree.

### `MangroveBuilding`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/MangroveBuilding.java`

- **L37-L37** [Javadoc] → `public static class Planks extends Block`
  > Mangrove planks: hardness 2, resistance 3.
- **L47-L47** [Javadoc] → `public static class Stairs extends BlockStairs implements Waterloggable`
  > {@code mangrove_stairs}, from the planks.
- **L55-L55** [Javadoc] → `public static class Fence extends BlockFence implements Waterloggable`
  > {@code mangrove_fence}: hardness 2, resistance 3.
- **L65-L65** [Javadoc] → `public static class FenceGate extends BlockFenceGate`
  > {@code mangrove_fence_gate}: hardness 2, resistance 3.
- **L81-L81** [Javadoc] → `public static class Door extends BlockDoor`
  > {@code mangrove_door}: hardness 3; drops and is picked as our door item.
- **L107-L107** [Javadoc] → `public static class Trapdoor extends BlockTrapDoor implements Waterloggable`
  > {@code mangrove_trapdoor}: hardness 3.
- **L123-L123** [Javadoc] → `public static class Button extends BlockButtonWood`
  > {@code mangrove_button}: hardness 0.5.
- **L131-L131** [Javadoc] → `public static class PressurePlate extends BlockPressurePlate`
  > {@code mangrove_pressure_plate}: hardness 0.5, everything presses it.
- **L146-L153** [Javadoc] → `public abstract static class Slab extends BlockSlab implements Waterloggable`
  > {@code mangrove_slab} and its double, in 1.12.2's two-block form.
  >
  > <p>{@link BlockSlab} insists on a variant property (it is how vanilla packs eight stone slabs into
  > one block); here it has one value and the blockstate files leave it out. {@link #isDouble()} is
  > answered by the subclass, because {@code BlockSlab}'s constructor calls it before fields are set.
  > Hardness 2, resistance 3, as 1.19's.
- **L156-L156** [Javadoc] → `public boolean canHoldWater(IBlockState state, IBlockAccess world, BlockPos pos)`
  > 1.19: a slab holds water, a double slab (a full block) does not.
- **L164-L164** [Javadoc] → `public enum Variant implements IStringSerializable`
  > The only variant.
- **L239-L239** [Javadoc] → `public static final class Half extends Slab`
  > The slab itself.
- **L251-L251** [Javadoc] → `public static final class Double extends Slab`
  > Two slabs in one space; no item of its own, drops two halves.

### `MangroveContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/MangroveContent.java`

- **L66-L66** [Javadoc] → `public static final SoundType ROOTS_SOUND`
  > 1.19's {@code SoundType.MANGROVE_ROOTS} and {@code MUDDY_MANGROVE_ROOTS}: volume 1, pitch 1.
- **L95-L95** [Javadoc] → `private static final List<Block> WITH_ITEMS`
  > Blocks with an ordinary item, in creative-tab order.
- **L118-L118** [Javadoc] → `public static IBlockState leavesForTree()`
  > Leaves as a tree places them: decaying, not yet checked.
- **L275-L275** [Javadoc] → `public static void init()`
  > Called from the mod's init: the wandering trader's propagule (5 emeralds, 8 uses), through Core.
- **L345-L348** [Javadoc] → `public static void fuel(FurnaceFuelBurnTimeEvent event)`
  > 1.19's burn times where 1.12.2's material rule (300 for any wooden block) differs: the slab 150, door
  > and sign 200, button and propagule 100.
- **L397-L397** [Javadoc] → `public static List<Block> blocksWithItems()`
  > @return every block of this stream that has a plain item, for the tests
- **L402-L402** [Javadoc] → `public static ResourceLocation name(Block block)`
  > Names for the generator and tests.

### `MangroveSign`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/MangroveSign.java`

- **L34-L34** [Javadoc] → `public static class Tile extends TileEntitySign`
  > The tile behind both mangrove sign blocks. Nothing but a sign under its own class.
- **L38-L38** [Javadoc] → `public static class Standing extends BlockStandingSign implements Waterloggable`
  > On top of a block, in any of sixteen directions.
- **L68-L68** [Javadoc] → `public static class Wall extends BlockWallSign implements Waterloggable`
  > On the side of a block.
- **L98-L101** [Javadoc] → `public static class SignItem extends ItemSign`
  > The mangrove sign as held: vanilla's {@link ItemSign} with its two blocks swapped for ours. Placing on
  > top stands it facing the player, on a side hangs it there, then the editing screen opens.

### `RootsCrack`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/RootsCrack.java`

- **L17-L17** [Javadoc] → `public static final class View`
  > The camera, relative to the block's corner, and the sides the block draws (bit {@code 1 << face index}).
- **L41-L41** [Javadoc] → `public interface Viewer`
  > Set by the client: the view of a block in the crack pass, or null.
- **L46-L46** [Javadoc] → `public static volatile Viewer viewer`
  > Set by the client (null on a server).
- **L73-L76** [Javadoc] → `public static float[][] quarters(float[] c)`
  > The four quarters of a quad: corners {@code c} (x, y, z of four corners in winding order, in blocks), split at
  > the middle of both pairs of sides. Each quarter keeps the winding.
- **L95-L95** [Javadoc] → `private static void point(float[] c, float s, float t, float[] out, int at)`
  > The point (s, t) of the quad: corner 0 at (0, 0), 1 at (0, 1), 2 at (1, 1), 3 at (1, 0).
- **L102-L105** [Javadoc] → `public static float[] decal(EnumFacing face, float x, float y, float z)`
  > 1.19's crack coordinates for a point (block-local, in blocks) of a quad facing {@code face}: the position turned
  > by 180 degrees about Y, -90 about X and the direction's rotation, negated. The crack repeats every block.
- **L124-L127** [Javadoc] → `public static float[] decalUVs(EnumFacing face, float[] c)`
  > The crack coordinates (u, v per corner, 0-1 of the crack texture) of a quad no larger than a block face: 1.19's
  > repeating coordinates, moved by whole blocks into 0-1, since 1.12.2's crack is a sprite in the atlas.
- **L152-L152** [Javadoc] → `public static final class Piece<T>`
  > A quad of the crack: its corners and what it was made from.
- **L163-L172** [Javadoc] → `public static <T> List<Piece<T>> order(List<float[]> corners, List<T> sources, View view)`
  > The crack's quads for a view: the quarters of every quad given, in an order that draws each one before every
  > quad in front of it. The quarters are ordered as a BSP tree of their planes: at each plane, the side away from
  > the camera, then the plane's own quads, then the camera's side. No quarter of the roots crosses another's plane
  > (the crossed planes meet at their middles, the walls lie on the block's sides), so nothing is split. A quad that
  > did cross a plane would go to the side of its center.
  >
  > @param corners the corners of each quad (see {@link #quarters})
  > @param sources what each quad was made from, handed back with its quarters
- **L227-L227** [Javadoc] → `private static double[] plane(float[] c)`
  > The plane of a quad: unit normal (from its first three corners) and offset; null for a degenerate quad.

### `WorldGenMangroveTree`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/WorldGenMangroveTree.java`

- **L30-L34** [Javadoc] → `private final int flags`
  > Block flags exactly as {@code setBlockAndNotifyAdequately} uses them: 3 for a grown tree; for generation 2, plus
  > 16 when Forge's {@code fixVanillaCascading} is on, so the blocks placed in water notify no neighbors and load no
  > further chunks.
- **L114-L114** [Javadoc] → `static boolean validTreePos(World world, BlockPos pos)`
  > {@code TreeFeature.validTreePos}: air, leaves, replaceable plants, water.
- **L125-L125** [Javadoc] → `private static boolean logsGrowThrough(Block block)`
  > {@code #mangrove_logs_can_grow_through}.
- **L131-L131** [Javadoc] → `private static boolean rootsGrowThrough(Block block)`
  > {@code #mangrove_roots_can_grow_through}.
- **L165-L165** [Javadoc] → `private int maxFreeHeight(World world, int height, BlockPos trunk)`
  > {@code TwoLayersFeatureSize(limit, 0, 2)}: the trunk's first blocks need no room around them.
- **L183-L183** [Javadoc] → `private static List<BlockPos> simulateRoots(World world, Random random, BlockPos sapling, BlockPos trunk)`
  > @return every root position in placing order, or null if the roots cannot reach ground

### `MangroveClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/client/MangroveClient.java`

- **L26-L26** [Javadoc] → `public static final int LEAVES_COLOR`
  > 1.19's {@code FoliageColor.getMangroveColor()}.
- **L39-L39** [Javadoc] → `public static void bake(ModelBakeEvent event)`
  > Mangrove roots' model, with the crack's quads drawn as 1.19 draws them.
- **L70-L70** [Javadoc] → `public static void tick(TickEvent.ClientTickEvent event)`
  > Vanilla tells its own leaves when graphics change; ours follow the setting every tick.

### `MangroveSignRenderer`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/client/MangroveSignRenderer.java`

- **L91-L91** [Javadoc] → `private static float wallAngle(int meta)`
  > Vanilla's wall-sign angle for a facing's metadata: north 0, south 180, west 90, east -90.
- **L105-L105** [Javadoc] → `private static boolean inEditScreen(double x, double y, double z)`
  > The editing screen always draws its sign at this one offset.

### `RootsCrackModel`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mangrove/client/RootsCrackModel.java`

- **L34-L34** [Javadoc] → `public static final RootsCrack.Viewer VIEWER`
  > The client's {@link RootsCrack.Viewer}: the camera of this frame, and the sides the block would draw.
- **L111-L111** [Javadoc] → `private static BakedQuad quad(BakedQuad q, float[] c)`
  > A quarter of {@code q}: its corners, and its crack coordinates in {@code q}'s own sprite.

### `BlockMud`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mud/BlockMud.java`

- **L25-L25** [Javadoc] → `private static final AxisAlignedBB COLLISION`
  > 1.19's collision: 16 x 14 x 16 pixels.
- **L28-L28** [Javadoc] → `static final float DRIP_CHANCE`
  > 1.19's chance per stalactite segment's random tick.
- **L62-L65** [Javadoc] → `public boolean canSustainPlant(IBlockState state, IBlockAccess world, BlockPos pos, net.minecraft.util.EnumFacing direction, net.minecraftforge.common.IPlantable plantable)`
  > 1.19's {@code #dirt} holds mud, so what grows on dirt grows on mud (grass, flowers, saplings, dead bushes,
  > sugar cane beside water): asked as dirt would be. Cactus stays on sand.
- **L86-L89** [Javadoc] → `static int stalactiteSegments(World world, BlockPos support)`
  > @return how many downward-pointing pointed dripstone blocks hang in a column under {@code support}
  > (at most 11, as 1.19 searches), 0 without Caves &amp; Cliffs

### `MudContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/mud/MudContent.java`

- **L74-L74** [Javadoc] → `public static final SoundType MUD_SOUND`
  > 1.19's {@code SoundType.MUD}, {@code PACKED_MUD}, {@code MUD_BRICKS}: volume 1, pitch 1.
- **L197-L197** [Javadoc] → `static boolean convertible(IBlockState state)`
  > 1.19's {@code #convertable_to_mud}: dirt, coarse dirt, rooted dirt.
- **L211-L211** [Javadoc] → `public static void rightClick(PlayerInteractEvent.RightClickBlock event)`
  > A player using a water bottle on dirt: mud, a splash, and the glass bottle back.
- **L253-L257** [Javadoc] → `public static void init()`
  > Called from the mod's init: dispensers with a water bottle facing dirt make mud and keep the glass
  > bottle, as 1.19.2's; anything else does what the dispenser did before. Endermen can pick up mud and
  > muddy mangrove roots, which 1.19 puts in {@code #dirt} and so in {@code #enderman_holdable}.
- **L287-L287** [Javadoc] → `public static List<Block> blocksWithItems()`
  > For the tests.
- **L292-L292** [Javadoc] → `static Object wallVariant()`
  > For the tests: vanilla's wall variant property, left out of the blockstate.

### `BiomeMusic`

`src/main/java/com/canoestudio/retrofuturethewildupdate/music/BiomeMusic.java`

- **L23-L23** [Javadoc] → `public enum Region`
  > 1.19's music biomes.
- **L28-L28** [Javadoc] → `public static final class Choice`
  > 1.19's {@code Music}, as Core's ticker takes it.
- **L65-L65** [Javadoc] → `public static Choice game(SoundEvent event)`
  > 1.19's {@code Musics.createGameMusic}.
- **L70-L70** [Javadoc] → `public static Choice track(Region region)`
  > @return the region's track, or null for none
- **L83-L94** [Javadoc] → `public static Choice choose(boolean gameMusic, SoundEvent chosen, boolean chosenReplaces, @Nullable SoundEvent underWater, Region region, boolean ourPlaying)`
  > 1.19's change to the choice made so far (the last line of {@code Minecraft.getSituationalMusic},
  > {@code biome.getBackgroundMusic().orElse(Musics.GAME)}).
  >
  > @param gameMusic    true where 1.12.2 would play its game music: not creative flying, the nether, the End or a
  >                     dimension's own music, which all come before the biome's in 1.19
  > @param chosen       the track the earlier versions chose (1.13's underwater music stays)
  > @param underWater   1.13's underwater music event, or null
  > @param region       the music biome at the player
  > @param ourPlaying   true while one of these biomes' tracks is playing
  > @return the track to play instead, or null to leave the choice alone
- **L109-L109** [Javadoc] → `public static Region of(@Nullable Biome biome)`
  > @return the region of a 1.12.2 column biome
- **L127-L127** [Javadoc] → `public static Region at(World world, BlockPos pos)`
  > @return the music biome at a block of the client's world (cheap: asked every client tick)
- **L142-L142** [Javadoc] → `public static Region ofModern(int id)`
  > @return the region of a Caves &amp; Cliffs 1.18 terrain biome id
- **L176-L176** [Javadoc] → `public static boolean modernIds()`
  > For the tests: whether the 1.18 terrain's biome ids were found.

### `BlockSculk`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculk.java`

- **L68-L68** [Javadoc] → `private static boolean canPlaceGrowth(World world, BlockPos pos)`
  > Air or a water source above (1.19; water only with Fluidlogged API), and at most two growths near.

### `BlockSculkCatalyst`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculkCatalyst.java`

- **L33-L33** [Javadoc] → `public static void bloom(WorldServer world, BlockPos pos, IBlockState state, Random random)`
  > Blooms: 8 ticks of {@code bloom}, two souls rising off the top, and the bloom sound.

### `BlockSculkSensor`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculkSensor.java`

- **L93-L93** [Javadoc] → `public void onEntityWalk(World world, BlockPos pos, Entity entity)`
  > 1.19's {@code stepOn}. Also reached for sneaking players, whom 1.12.2's walking skips (see SculkContent).
- **L166-L166** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > 1.19's sculk-to-redstone dust while active; 1.12.2's dust takes one color, so it is sculk's cyan.
- **L220-L220** [Javadoc] → `public net.minecraft.util.BlockRenderLayer getRenderLayer()`
  > 1.19's {@code ItemBlockRenderTypes}: cutout, so the open parts of its textures are see-through, not black.

### `BlockSculkShrieker`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculkShrieker.java`

- **L48-L48** [Javadoc] → `static void stepOn(World world, BlockPos pos, Entity entity)`
  > 1.19's {@code stepOn}; also reached for sneaking players (see SculkContent).
- **L88-L88** [Javadoc] → `public net.minecraft.util.BlockRenderLayer getRenderLayer()`
  > 1.19's {@code ItemBlockRenderTypes}: cutout, so the open parts of its textures are see-through, not black.
- **L129-L129** [Javadoc] → `public int damageDropped(IBlockState state)`
  > The item places a shrieker that cannot summon, whatever state it was picked from.

### `BlockSculkVein`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/BlockSculkVein.java`

- **L43-L43** [Javadoc] → `public static final PropertyBool[] FACES`
  > By {@link EnumFacing#getIndex()}: down, up, north, south, west, east.
- **L56-L56** [Javadoc] → `private static boolean placingWithFaces`
  > True while {@link #set} places a vein whose faces it is about to give it (no faceless check needed).
- **L114-L114** [Javadoc] → `public static int faces(IBlockAccess world, BlockPos pos)`
  > @return the faces of the vein at a position (0 when it is not a vein)
- **L120-L120** [Javadoc] → `public static Set<EnumFacing> availableFaces(IBlockAccess world, BlockPos pos, IBlockState state)`
  > 1.19's {@code MultifaceBlock.availableFaces}: a vein's faces, an empty set for anything else.
- **L125-L130** [Javadoc] → `public static boolean dropUnsupported(World world, BlockPos pos, int flags)`
  > 1.19's {@code MultifaceBlock.updateShape} for a neighbor that changed without telling it (world generation): the
  > faces whose support is gone are dropped, and a vein left with none becomes its water or air.
  >
  > @return true if the vein changed
- **L145-L145** [Javadoc] → `public static boolean canAttachTo(IBlockAccess world, EnumFacing face, BlockPos support)`
  > 1.19's {@code MultifaceBlock.canAttachTo}: the support's touching face is full.
- **L151-L156** [Javadoc] → `public static boolean set(World world, BlockPos pos, int mask, int flags)`
  > Makes the block at a position a vein with exactly these faces (air when none).
  >
  > @param flags {@link World#setBlockState(BlockPos, IBlockState, int)}'s
  > @return true if anything changed
- **L196-L196** [Javadoc] → `/** * @return true for a water source block a vein or a growth may take, keeping the water: 1.19's`
  > 1.19's {@code SculkVeinBlock.regrow}: a vein on every listed face that can hold one.
- **L197-L200** [Javadoc] → `public static boolean waterSource(World world, BlockPos pos)`
  > @return true for a water source block a vein or a growth may take, keeping the water: 1.19's {@code
  > is(Blocks.WATER) && isSource()}. Always false without Fluidlogged API, where nothing could keep it.
- **L219-L219** [Javadoc] → `public static boolean hasSubstrateAccess(World world, IBlockState state, BlockPos pos)`
  > 1.19's {@code hasSubstrateAccess}: a vein that sits on a block sculk can replace.
- **L328-L335** [Javadoc] → `public void breakBlock(World world, BlockPos pos, IBlockState state)`
  > Takes the vein's tile entity away as {@code World.removeTileEntity} does, but leaves the world's tile entity
  > list to drop it in its batched pass at the start of the next tile entity update ({@code
  > markTileEntityForRemoval}, what chunk unloading uses) instead of searching the whole list now. A charge
  > spreading through a sculk patch removes thousands of veins, and with every vein a tile entity each removal
  > searched every tile entity loaded: most of a deep dark's generation time. The tile entity is invalidated and
  > off its chunk at once, as before; one still waiting to join the world (none on its chunk yet) goes the vanilla way.
- **L400-L400** [Javadoc] → `public boolean isReplaceable(IBlockAccess world, BlockPos pos)`
  > Any block placed against a vein takes its place (the vein item adds a face instead, in {@link ItemSculkVein}).
- **L412-L412** [Javadoc] → `public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos from)`
  > 1.19's {@code updateShape}: a face whose support is gone goes; with none left the vein goes (no drop).
- **L431-L436** [Javadoc] → `public void onBlockAdded(World world, BlockPos pos, IBlockState state)`
  > A vein placed without faces (1.12.2's {@code /setblock} gives the default state, and faces live only in the
  > tile entity's {@code Faces} byte) is checked a tick later, after {@code /setblock}'s data tag has been read:
  > if it still has none, it goes, as 1.19's {@code canSurvive} and {@code updateShape} have no faceless vein.
  > Otherwise it would draw 1.19's no-face model, all six faces, as a cube.
- **L463-L463** [Javadoc] → `public void harvestBlock(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity te, ItemStack stack)`
  > Silk Touch: one vein per face (1.19's loot table); anything else: nothing.

### `ItemSculkVein`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/ItemSculkVein.java`

- **L67-L67** [Javadoc] → `static EnumFacing[] nearestLookingDirections(Entity player, EnumFacing clickedFace, boolean replaceClicked)`
  > 1.19's {@code BlockPlaceContext.getNearestLookingDirections}.
- **L85-L85** [Javadoc] → `static EnumFacing[] orderedByNearest(Entity entity)`
  > 1.19's {@code Direction.orderedByNearest}: the six directions, the one the entity looks toward most first.

### `KillMobNearCatalystTrigger`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/KillMobNearCatalystTrigger.java`

- **L31-L31** [Javadoc] → `public static void register()`
  > Adds the trigger to vanilla's list ({@code CriteriaTriggers.register} is private).

### `SculkBehaviour`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkBehaviour.java`

- **L14-L14** [Javadoc] → `SculkBehaviour DEFAULT`
  > Any other block: veins grow into the space (or onto the given faces), and the charge decays.

### `SculkContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkContent.java`

- **L38-L38** [Javadoc] → `public static final Material SCULK_MATERIAL`
  > 1.19's {@code Material.SCULK}: solid, no tool needed, black on maps.
- **L79-L79** [Javadoc] → `public static final SoundType SCULK_SOUND`
  > 1.19's sound types: volume 1, pitch 1.
- **L127-L127** [Javadoc] → `public static List<Block> blocks()`
  > @return the five blocks, for the tests and the hoe (empty when sculk is off)
- **L132-L132** [Javadoc] → `public static SoundEvent wardenReply(int level)`
  > 1.19's {@code SOUND_BY_LEVEL}: the warden answering a shriek, by warning level.
- **L198-L198** [Javadoc] → `public static void worldLoad(WorldEvent.Load event)`
  > 1.19's {@code doWardenSpawning}, for every world that does not have it yet.
- **L229-L229** [Javadoc] → `public static void breakSpeed(PlayerEvent.BreakSpeed event)`
  > Hoes mine sculk blocks at their material's speed (1.19's {@code #mineable/hoe}), Efficiency included.
- **L253-L257** [Javadoc] → `public static void clone(PlayerEvent.Clone event)`
  > 1.19.3's {@code ServerPlayer.restoreFrom} hands the old player's warden spawn tracker to the new one, after
  > death and through the End's exit portal alike. Forge keeps only {@code PlayerPersisted} on a new player, so
  > the tracker is copied here; other dimension changes keep the same player in 1.12.2.

### `SculkEffectPacket`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkEffectPacket.java`

- **L23-L23** [Javadoc] → `public static final class Entry`
  > One effect at one block.
- **L45-L45** [Javadoc] → `public static void send(World world, BlockPos around, List<Entry> entries)`
  > Sends effects to the players near {@code around}; nothing when the list is empty or the world is a client's.
- **L78-L78** [Javadoc] → `public static class Handler implements IMessageHandler<SculkEffectPacket, IMessage>`
  > Hands the packet to the client's effect code, which sets {@link #client}; names no client type.

### `SculkExperience`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkExperience.java`

- **L38-L41** [Javadoc] → `public static boolean shouldDrop(EntityLivingBase entity)`
  > 1.19's {@code shouldDropExperience}: monsters always (baby zombies too), the tadpole never (stream F's, by
  > name), anything else when it is not a baby.
- **L52-L52** [Javadoc] → `public static int reward(EntityLivingBase entity)`
  > @return the experience the entity would drop (a player: 7 per level, at most 100, none with keepInventory)
- **L66-L66** [Javadoc] → `public static void drop(LivingExperienceDropEvent event)`
  > A mob whose experience a catalyst took drops none.

### `SculkSpreader`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkSpreader.java`

- **L123-L128** [Javadoc] → `public void updateCursors(World world, BlockPos origin, Random random, boolean spreadVeins)`
  > One step for every cursor, then cursors on the same block merge (up to 1000), and the charge particles are
  > sent (1.19's level event 3006).
  >
  > @param origin the catalyst (or the feature's origin)
- **L175-L175** [Javadoc] → `public static class ChargeCursor`
  > One charge on its way.
- **L177-L177** [Javadoc] → `private static final List<BlockPos> NON_CORNER_NEIGHBORS`
  > The 18 neighbors that share a face or an edge (no corners).

### `SculkTags`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/SculkTags.java`

- **L17-L17** [Javadoc] → `static final String NETHER_UPDATE`
  > 1.16's nylium, basalt, blackstone and soul soil.

### `TileSculkCatalyst`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/TileSculkCatalyst.java`

- **L48-L48** [Javadoc] → `public Rules rules()`
  > Wild Update Backport 1.0.0's dispatch (1.19.2's).
- **L54-L54** [Javadoc] → `public boolean active()`
  > Wild Update's own vibrations setting, also while another backport keeps game events running.

### `TileSculkSensor`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/TileSculkSensor.java`

- **L23-L23** [Javadoc] → `public boolean active()`
  > Wild Update's own vibrations setting, also while another backport keeps game events running.
- **L59-L59** [Javadoc] → `public static int redstoneStrengthForDistance(float distance, int radius)`
  > 1.19's {@code getRedstoneStrengthForDistance}: 15 at the sensor, down to 1 at the edge of its range.

### `TileSculkShrieker`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/TileSculkShrieker.java`

- **L45-L45** [Javadoc] → `public boolean active()`
  > Wild Update's own vibrations setting, also while another backport keeps game events running.
- **L53-L53** [Javadoc] → `public static final String SUMMONED`
  > Set to true in a warden's {@code getEntityData()} when a shrieker summoned it.
- **L101-L101** [Javadoc] → `public static EntityPlayerMP tryGetPlayer(@Nullable Entity entity)`
  > 1.19's {@code tryGetPlayer}: the player behind an entity, if any.
- **L165-L165** [Javadoc] → `public void tryRespond(WorldServer world, IBlockState state)`
  > At the end of a shriek (or when a shrieking one is broken): the response, and Darkness.
- **L185-L185** [Javadoc] → `private boolean trySummonWarden(WorldServer world)`
  > 1.19's {@code SpawnUtil.trySpawnMob} with {@code ON_TOP_OF_COLLIDER}: 20 tries, 5 across, 6 up and down.
- **L217-L217** [Javadoc] → `public static BlockPos spawnPosition(World world, BlockPos start, int range)`
  > Walks down from {@code start} to the first block whose top is full with nothing solid above it.
- **L235-L235** [Javadoc] → `public static void applyDarknessAround(WorldServer world, Vec3d at, @Nullable Entity source, int radius)`
  > 1.19's {@code Warden.applyDarknessAround}: Darkness 260 ticks to survival and adventure players in range.

### `TileSculkVein`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/TileSculkVein.java`

- **L13-L13** [Javadoc] → `public class TileSculkVein extends TileEntity`
  > A sculk vein's faces: one bit per {@code EnumFacing.getIndex()}, saved as the byte {@code Faces}.

### `VeinSpreader`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/VeinSpreader.java`

- **L13-L13** [Javadoc] → `public enum Type`
  > 1.19's {@code SpreadType}: where a face can spread to, from {@code pos} toward {@code dir}, off {@code face}.
- **L62-L67** [Javadoc] → `public long spreadAll(World world, BlockPos pos, boolean worldGen)`
  > Spreads from every face of the block at {@code pos} (from every side when it is not a vein) toward every
  > direction.
  >
  > @return how many faces were placed
- **L85-L90** [Javadoc] → `public boolean spreadFromFaceTowardRandomDirection(World world, BlockPos pos, EnumFacing face, java.util.Random random)`
  > 1.19's {@code spreadFromFaceTowardRandomDirection}: from one face of the vein at {@code pos}, toward the first
  > direction (in shuffled order) it can spread to. Used by the deep dark's {@code sculk_vein} feature (stream DD).
  >
  > @return true if a face was placed
- **L127-L127** [Javadoc] → `static boolean isValidStateForPlacement(World world, IBlockState at, BlockPos pos, EnumFacing face)`
  > {@code MultifaceBlock.isValidStateForPlacement}: the face is free and the block behind it holds a vein.
- **L135-L135** [Javadoc] → `private static boolean stateCanBeReplaced(World world, BlockPos source, BlockPos to, EnumFacing face, IBlockState at)`
  > {@code SculkVeinSpreaderConfig.stateCanBeReplaced}.

### `WardenSpawnTracker`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/WardenSpawnTracker.java`

- **L50-L50** [Javadoc] → `public static void copy(EntityPlayer from, EntityPlayer to)`
  > Copies the tracker from one player to another, or clears the other's when the first has none.
- **L63-L63** [Javadoc] → `public static void tick(EntityPlayer player)`
  > The player's server tick. Players who were never warned keep no data.
- **L81-L81** [Javadoc] → `public static OptionalInt tryWarn(WorldServer world, BlockPos pos, EntityPlayerMP player)`
  > @return the new warning level, or empty when no warning was given

### `SculkClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/client/SculkClient.java`

- **L39-L39** [Javadoc] → `public static void init()`
  > From the client's pre-init.
- **L102-L102** [Javadoc] → `private static void charge(World world, BlockPos pos, int data, Random r)`
  > 1.19's level event 3006.
- **L141-L141** [Javadoc] → `private static void onFace(World world, BlockPos pos, EnumFacing face, int strength, double offset, Random r)`
  > 1.19's {@code ParticleUtils.spawnParticleOnFace}, {@code UniformInt.of(0, strength)} of them.
- **L158-L158** [Javadoc] → `static final class Animated extends Particle`
  > A full-bright particle whose sprite follows its age, friction 0.96 and no gravity or collision (charge, pop, soul).
- **L220-L223** [Javadoc] → `static final class Shriek extends Particle`
  > 1.19's {@code ShriekParticle}: after its delay, a ring rising 0.1 a tick for 30 ticks, growing and fading,
  > drawn as two quads tilted 60 degrees either way about the horizontal.
- **L274-L274** [Javadoc] → `private void quad(BufferBuilder buffer, float x, float y, float z, float size, float alpha, float tilt, boolean turn)`
  > A square rotated about X by {@code tilt}, then (for the second) half a turn about Y, as 1.19's quaternions.

### `SculkPatch`

`src/main/java/com/canoestudio/retrofuturethewildupdate/sculk/gen/SculkPatch.java`

- **L19-L19** [Javadoc] → `public static final SculkPatch DEEP_DARK`
  > 1.19's {@code sculk_patch_deep_dark}: 10 charges of 32, 64 attempts, 0 growth rounds, 1 spread round, no shriekers, catalyst 1 in 2.
- **L21-L21** [Javadoc] → `public static final SculkPatch ANCIENT_CITY`
  > 1.19's {@code sculk_patch_ancient_city}: as the deep dark's, with 1 to 3 shrieker attempts.
- **L45-L45** [Javadoc] → `public boolean place(World world, Random random, BlockPos origin)`
  > @return true if the patch was placed (false when sculk is off or the origin cannot spread)

### `BiomeMangroveSwamp`

`src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/BiomeMangroveSwamp.java`

- **L25-L25** [Javadoc] → `public static final int WATER_COLOR`
  > 1.19's colors.
- **L32-L32** [Javadoc] → `static final int MODERN_DEFAULT_WATER`
  > 1.13's default water color, which the 1.12.2 tint is worked out against.
- **L35-L35** [Javadoc] → `public static final int WATER_TINT`
  > The 1.12.2 tint over the blue water texture: 1.19's color divided by 1.13's blue, channel by channel.
- **L62-L62** [Javadoc] → `private void surfaceBlocks()`
  > Mud as top and filler; read when the chunk is made, so mud registered after the biome is seen.
- **L101-L101** [Javadoc] → `public static int grassColor(BlockPos pos)`
  > 1.19's swamp grass modifier, the same noise and colors as 1.12.2's swamp.

### `MangroveSwampDecorator`

`src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/MangroveSwampDecorator.java`

- **L29-L29** [Javadoc] → `public static final int TREE_COUNT`
  > 1.19.2's numbers.
- **L104-L104** [Javadoc] → `private BlockPos inSquare(Random random)`
  > {@code InSquarePlacement}: a random column of the decoration area.
- **L109-L109** [Javadoc] → `private void springs(World world, Random random, ChunkPos chunk)`
  > As 1.12.2's own springs (1.19's are the same features).
- **L136-L136** [Javadoc] → `public static BlockPos worldSurface(World world, BlockPos column)`
  > 1.19's WORLD_SURFACE: the position above the highest block that is not air.
- **L149-L149** [Javadoc] → `public static BlockPos oceanFloor(World world, BlockPos column)`
  > 1.19's OCEAN_FLOOR: the position above the highest block that blocks movement.
- **L162-L162** [Javadoc] → `static boolean propaguleSurvives(World world, BlockPos pos)`
  > {@code BlockPredicate.wouldSurvive(mangrove_propagule)}: a standing propagule's soil below.
- **L170-L170** [Javadoc] → `static int patch(World world, Random random, BlockPos origin, IBlockState state, int tries)`
  > {@code RandomPatchFeature} of a {@code SimpleBlockFeature} only where empty. @return how many were placed
- **L189-L189** [Javadoc] → `static void diskGrass(World world, Random random, BlockPos center)`
  > 1.19.2's {@code disk_grass}.
- **L208-L208** [Javadoc] → `static void diskClay(World world, Random random, BlockPos center)`
  > 1.19.2's {@code disk_clay}.
- **L234-L234** [Javadoc] → `private static void disk(World world, BlockPos center, int radius, int halfHeight, Disk disk)`
  > 1.19's {@code DiskFeature}: every column within the radius, from {@code halfHeight} above to below, top down.

### `SwampContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/SwampContent.java`

- **L40-L40** [Javadoc] → `public static final int WEIGHT`
  > Forge's hot band, at the swamp's own weight (scaled by {@code biomes.weights}).
- **L43-L43** [Javadoc] → `static final int BOP_SWAMP_WEIGHT`
  > Biomes O' Plenty's swamp weight in its hot swamp climate, when its list does not hold the swamp.
- **L46-L46** [Javadoc] → `public static final int FISH_WEIGHT`
  > 1.19's tropical fish in the mangrove swamp: water ambient, 25, groups of 8.
- **L67-L70** [Javadoc] → `public static void registerBiomes(RegistryEvent.Register<Biome> event)`
  > Always registered, so a world that has mangrove swamps loads them whatever the setting. Before the deep dark
  > (high priority), so the two get the same ids at every launch (a superflat preset names its biome by id).
- **L81-L81** [Javadoc] → `static double weightFactor()`
  > {@code biomes.weights}' number for the mangrove swamp.
- **L86-L86** [Javadoc] → `static int bandWeight()`
  > The hot band weight: the swamp's 10 times {@code biomes.weights}, 0 when the swamp is off.
- **L91-L91** [Javadoc] → `static int scaled(int base, double factor)`
  > {@code base * factor}, rounded, at least 1 unless the factor is 0.
- **L99-L102** [Javadoc] → `public static void applyPlacement()`
  > Puts the biome in Forge's hot band, or takes it out, as {@code swamp.enabled} says. Called at registration and
  > before each server starts, since 1.12.2 copies the band when a world's biome layers are made.
- **L122-L122** [Javadoc] → `public static void loadComplete()`
  > Load complete: every mod's post-init has run, Biomes O' Plenty's copy of the hot band included.
- **L131-L131** [Javadoc] → `static final java.util.Set<String> BOP_HOME`
  > BoP's climates the mangrove swamp goes in: hot desert, tropical, hot swamp.
- **L134-L139** [Javadoc] → `static void bopPlacement()`
  > Takes the mangrove swamp out of every Biomes O' Plenty climate (its post-init copied the hot band entry into the
  > four hot ones) and puts it in {@link #BOP_HOME} at the swamp's weight in the hot swamp climate times
  > {@code biomes.weights}.
  > Reached by name; without BoP nothing happens.
- **L185-L185** [Javadoc] → `public static boolean placed()`
  > @return whether the biome is in the hot band now
- **L190-L190** [Javadoc] → `static int id()`
  > P9's hook value: the biome's numeric id, or -1.
- **L197-L201** [Javadoc] → `public static void waterColor(BiomeEvent.GetWaterColor event)`
  > 1.19's water color once something has put 1.13's gray water texture in place: the biome's 1.12.2 tint is then
  > replaced (Update Aquatic does that for every biome and gives other mods' a filtered default blue), so this
  > runs last and gives the exact color.
- **L211-L216** [Javadoc] → `public static void checkSpawn(LivingSpawnEvent.CheckSpawn event)`
  > 1.19's {@code #allows_surface_slime_spawns} holds the mangrove swamp, so slimes spawn on its surface as in the
  > swamp: between y 50 and 70, half the time, by the moon's brightness, in light no brighter than a random 0-7.
  > 1.12.2's {@code EntitySlime} names its swamp outright, so the same rule is given here; the slime chunk rule
  > below y 40 stays the slime's own.
- **L237-L237** [Javadoc] → `static boolean surfaceRule(World world, EntityLiving slime)`
  > Slime.checkSlimeSpawnRules' surface half (1.12.2's swamp test, the same numbers).
- **L255-L259** [Javadoc] → `public static void potentialSpawns(WorldEvent.PotentialSpawns event)`
  > 1.19's tropical fish (25, 8-8), when Update Aquatic has them: its water ambient list is filled per position,
  > so the entry is added there, the same object every time (the spawner checks a picked entry by identity), and
  > only while its fish spawn.
- **L314-L317** [Javadoc] → `public static boolean generatorPlaces(World world, String feature)`
  > Backport Core's {@code DecorationSource} (1.2.0 onward), asked by name so this works with the Core it compiles
  > against: whether the world's generator places this 1.19 feature itself.
- **L345-L349** [Javadoc] → `private static void rtgTerrain(Biome biome, String template)`
  > Realistic Terrain Generation builds only biomes registered with it, and makes any other one plains. Backport
  > Core's {@code RtgBiomes} (1.4.5) registers this biome on the terrain of the vanilla biome named here; reached by
  > name, so with an older Core the biome simply stays RTG's patch biome in RTG worlds.

### `SwampHooks`

`src/main/java/com/canoestudio/retrofuturethewildupdate/swamp/SwampHooks.java`

- **L11-L15** [Javadoc] → `public static int shoreBiome(int id)`
  > P9, {@code GenLayerShore.getInts}: the biome id its "no beach for the swamp" test compares. The mangrove swamp
  > answers as the swamp, so like it, it meets the ocean with no beach between; every other id is itself. Looked
  > up each time: Forge may give biomes other ids in each world.

### `AngerLevel`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/AngerLevel.java`

- **L5-L5** [Javadoc] → `public enum AngerLevel`
  > 1.19's {@code AngerLevel}: calm below 40, agitated from 40, angry from 80, each with its ambient and listening sound.

### `AngerManagement`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/AngerManagement.java`

- **L39-L39** [Javadoc] → `public void tick(WorldServer world, Predicate<Entity> stillTargetable)`
  > @param stillTargetable the warden's {@code canTargetEntity}
- **L71-L71** [Javadoc] → `private static boolean hasLeft(Entity e, WorldServer world)`
  > 1.19's unloaded or changed-dimension removal: gone from this world but not killed.
- **L100-L100** [Javadoc] → `public int increaseAnger(Entity suspect, int amount)`
  > @return the suspect's anger after the increase, at most 150 (plus any anger it had while away)
- **L132-L132** [Javadoc] → `public int getActiveAnger(@Nullable Entity target)`
  > @return the anger at this entity, or with none the highest anger (1.19's {@code getActiveAnger})

### `AnimationState`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/AnimationState.java`

- **L23-L23** [Javadoc] → `public void updateTime(float ageInTicks, float speed)`
  > @param ageInTicks the entity's age plus the partial tick; @param speed 1 for real time

### `DarknessFactor`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/DarknessFactor.java`

- **L15-L15** [Javadoc] → `public void reset()`
  > No effect: back to a new effect's state.
- **L26-L26** [Javadoc] → `public void tick(int duration)`
  > Once a tick while the effect runs, with its remaining duration.
- **L49-L53** [Javadoc] → `public static float pulse(int age, float partialTicks, float gamma)`
  > 1.19's {@code calculateDarknessScale}: how much darker the lightmap is this frame.
  >
  > @param gamma the factor times the pulsing setting

### `EntityWarden`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/EntityWarden.java`

- **L51-L51** [Javadoc] → `public boolean active()`
  > Wild Update's own vibrations setting, also while another backport keeps game events running.
- **L239-L239** [Javadoc] → `protected void playStepSound(BlockPos pos, Block block)`
  > 1.12's whole-block step cadence is replaced by 1.19's warden's: a step every 0.55 blocks walked.
- **L348-L348** [Javadoc] → `protected void updateAITasks()`
  > 1.19's {@code customServerAiStep}.
- **L387-L387** [Javadoc] → `public int getHeartBeatDelay()`
  > 40 ticks calm, down to 10 at anger 80.
- **L403-L403** [Javadoc] → `public boolean canTargetEntity(@Nullable Entity e)`
  > 1.19's {@code canTargetEntity}.
- **L455-L455** [Javadoc] → `public EntityLivingBase getEntityAngryAt()`
  > @return the entity the warden is angry at, when angry enough (80) to fight it
- **L461-L461** [Javadoc] → `public void setAttackTargetFromBrain(EntityLivingBase target)`
  > 1.19's {@code setAttackTarget}: fight it now, the sonic boom not for 10 seconds.
- **L473-L473** [Javadoc] → `public boolean isWithinMeleeAttackRange(EntityLivingBase target)`
  > 1.19's melee reach: (2 x width)^2 + the target's width, from feet to feet.
- **L514-L514** [Javadoc] → `private boolean blocks(EntityPlayer player)`
  > 1.12's private {@code canBlockDamageSource} for a melee hit from this warden.
- **L525-L525** [Javadoc] → `void sonicBoom(WorldServer world, EntityLivingBase target)`
  > The sonic boom landing: 1.19's {@code SonicBoom.tick} when its sound plays.
- **L554-L554** [Javadoc] → `protected void collideWithEntity(Entity e)`
  > 1.19's {@code doPush}: whatever bumps into the warden is a suspect.
- **L644-L644** [Javadoc] → `public int angerAt(EntityPlayerMP player)`
  > For the tests: the player's view of how angry this warden is at it.

### `SonicBoomPacket`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/SonicBoomPacket.java`

- **L20-L20** [Javadoc] → `public int count`
  > Particles at {@code from + dir * i} for i = 1 .. count - 1.
- **L65-L65** [Javadoc] → `public static class Handler implements IMessageHandler<SonicBoomPacket, IMessage>`
  > Hands the packet to the client's particle code; the client sets {@link #client} in its pre-init.

### `WardenBrain`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/WardenBrain.java`

- **L33-L33** [Javadoc] → `final boolean saved`
  > Saved with the warden (1.19's memories that have a codec).
- **L58-L58** [Javadoc] → `public static final class WalkTarget`
  > Where to walk: a block or an entity, how fast (times the speed attribute) and how close is close enough.
- **L85-L85** [Javadoc] → `public static final class LookTarget`
  > A look target: a block's center or an entity (at its eyes or feet).
- **L201-L201** [Javadoc] → `public long timeToLive(Memory m)`
  > @return the ticks a memory has left, or -1 if absent or permanent (for the tests)
- **L272-L272** [Javadoc] → `private void sense(WorldServer world)`
  > 1.19's {@code WardenEntitySensor}: living entities within 24, the visible ones, and the nearest attackable.
- **L308-L308** [Javadoc] → `private boolean targetableForSight(EntityLivingBase e)`
  > 1.19's non-combat targeting conditions: not a spectator or creative player, not on the warden's team.
- **L316-L316** [Javadoc] → `void updateActivity()`
  > 1.19's {@code WardenAi.updateActivity}.
- **L373-L373** [Javadoc] → `void setDigCooldown()`
  > 1.19's {@code WardenAi.setDigCooldown}: refreshed to 1200 only while it is still there.
- **L380-L380** [Javadoc] → `void setDisturbanceLocation(BlockPos pos)`
  > 1.19's {@code WardenAi.setDisturbanceLocation}.
- **L403-L403** [Javadoc] → `private void lookAtEntity(EntityLivingBase e)`
  > 1.19's {@code BehaviorUtils.lookAtEntity}.
- **L445-L445** [Javadoc] → `abstract class Behavior`
  > 1.19's {@code Behavior}: starts when its conditions hold, runs between its min and max duration.
- **L476-L476** [Javadoc] → `final class Swim extends Behavior`
  > {@code Swim(0.8)}.
- **L510-L510** [Javadoc] → `final class LookAtTargetSink extends Behavior`
  > {@code LookAtTargetSink(45, 90)}.
- **L542-L542** [Javadoc] → `final class MoveToTargetSink extends Behavior`
  > {@code MoveToTargetSink(150, 250)}: paths to the walk target with 1.12's navigator.
- **L744-L744** [Javadoc] → `final class SetRoarTarget extends Behavior`
  > {@code SetRoarTarget(Warden::getEntityAngryAt)}.
- **L780-L783** [Javadoc] → `final class IdleRunOne extends Behavior`
  > {@code RunOne} of {@code RandomStroll(0.5)} (weight 2) and {@code DoNothing(30, 60)} (weight 1), while not
  > sniffing: the order is shuffled by weight and the first one that can start runs.
- **L892-L892** [Javadoc] → `final class StopAttackingIfTargetInvalid extends Behavior`
  > {@code StopAttackingIfTargetInvalid(!angry || !canTarget, onTargetInvalid, false)}.
- **L914-L914** [Javadoc] → `final class SetEntityLookTarget extends Behavior`
  > {@code SetEntityLookTarget(isTarget, followRange)}.
- **L932-L932** [Javadoc] → `final class SetWalkTargetFromAttackTarget extends Behavior`
  > {@code SetWalkTargetFromAttackTargetIfTargetOutOfReach(1.2)}.
- **L996-L996** [Javadoc] → `final class MeleeAttack extends Behavior`
  > {@code MeleeAttack(18)}.
- **L1014-L1014** [Javadoc] → `final class GoToDisturbance extends Behavior`
  > {@code GoToTargetLocation(DISTURBANCE_LOCATION, 2, 0.7)}.

### `WardenContent`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/WardenContent.java`

- **L36-L36** [Javadoc] → `public static final String SUMMONED`
  > Set to true in a warden's {@code getEntityData()} by the shrieker that summons it (1.19's TRIGGERED spawn).
- **L59-L59** [Javadoc] → `private static final int EGG_PRIMARY`
  > 1.19's spawn egg colors.
- **L98-L98** [Javadoc] → `public static void registerSharedSounds(RegistryEvent.Register<SoundEvent> event)`
  > After the sculk stream's sounds: {@code listening_angry} is registered here only if it is not there yet.
- **L129-L132** [Javadoc] → `public static void preInit()`
  > From the mod's pre-init: 1.19 adds Darkness to How Did We Get Here? ({@code nether/all_effects}), which Backport
  > Core's {@code AllEffects} asks for while this mod's Darkness is registered.
- **L139-L139** [Javadoc] → `public static void init()`
  > From the mod's init: parrots imitate wardens, through Forge's table (Forge replaces vanilla's id-keyed one).
- **L147-L147** [Javadoc] → `static Item sculkCatalyst()`
  > The sculk catalyst the warden drops: the sculk stream's, by name; null when that is off.
- **L153-L153** [Javadoc] → `public static DamageSource sonicBoom(Entity warden)`
  > 1.19's {@code DamageSource.sonicBoom}: armor, shields and protection enchantments do not stop it.
- **L158-L161** [Javadoc] → `public static void applyDarknessAround(WorldServer world, Vec3d at, @Nullable Entity source, int radius)`
  > 1.19's {@code Warden.applyDarknessAround}: Darkness for 260 ticks (hidden particles) to every survival or
  > adventure player within the radius who is not on the source's team, unless they have it for 200 ticks more.

### `WardenPose`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/WardenPose.java`

- **L3-L3** [Javadoc] → `public enum WardenPose`
  > The poses 1.19's warden uses (1.19's {@code Pose}), synced to the client to start each animation.

### `DarknessClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/client/DarknessClient.java`

- **L72-L75** [Javadoc] → `public static void registerWithCore()`
  > Hands Darkness to Backport Core's 26.1 lightmap ({@code presentation.Darkness}, Core 1.5.0), which lowers the
  > light by the factor and pulses it by Darkness Pulsing while it draws the lightmap.
- **L90-L90** [Javadoc] → `public static float factor(float partialTicks)`
  > @return the Darkness factor for the frame, 0 without the effect
- **L137-L137** [Javadoc] → `private static void computeLightmap(Minecraft mc, float partialTicks, float torchFlicker, float boss, float bossPrev, int[] out)`
  > 1.12.2's {@code EntityRenderer.updateLightmap} with 1.19.2's two Darkness steps.
- **L220-L220** [Javadoc] → `public static void fog(EntityViewRenderEvent.RenderFogEvent event)`
  > Fog in open air: vanilla's linear fog, the end pulled in.
- **L235-L235** [Javadoc] → `public static void fogDensity(EntityViewRenderEvent.FogDensity event)`
  > Fog under water: 1.19 puts Darkness's fog before water's.

### `ModelWarden`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/client/ModelWarden.java`

- **L20-L20** [Javadoc] → `public class ModelWarden extends ModelBase`
  > 1.19.2's {@code WardenModel}: its parts, walk and idle motion, tendrils, and the six keyframe animations.

### `RenderWarden`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/client/RenderWarden.java`

- **L19-L19** [Javadoc] → `public class RenderWarden extends RenderLiving<EntityWarden>`
  > 1.19.2's {@code WardenRenderer}: the model, shadow 0.9, and five glowing layers.
- **L32-L32** [Javadoc] → `interface Alpha`
  > How bright a layer is, from the warden, the partial tick and its age in ticks.
- **L47-L47** [Javadoc] → `private LayerGlState beforeLayers`
  > The GL state before the layers, which each layer puts back; null outside {@link #renderLayers}.
- **L67-L71** [Javadoc] → `final class Emissive implements LayerRenderer<EntityWarden>`
  > 1.19's {@code WardenEmissiveLayer}: some parts drawn again with another texture, translucent, full bright and
  > unshaded, at the layer's brightness. Each state is forced and put back as it was ({@link LayerGlState}), so the
  > layer draws the same in another mod's HUD portrait and leaves that HUD's state alone.

### `WardenClient`

`src/main/java/com/canoestudio/retrofuturethewildupdate/warden/client/WardenClient.java`

- **L20-L20** [Javadoc] → `public final class WardenClient`
  > The warden's renderer and the sonic boom particle. Darkness is {@link DarknessClient}.
- **L29-L29** [Javadoc] → `public static void init()`
  > From the client's pre-init.
- **L59-L59** [Javadoc] → `static final class SonicBoom extends Particle`
  > 1.19's {@code SonicBoomParticle}: a huge-explosion-style sprite sequence, 16 ticks, 3 blocks across, full bright.


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

