# RetroFuture+ Village & Pillage 代码注释

- 模块：`retrofuturevillageandpillage`
- modid：`retrofuturevillageandpillage`
- 版本：`2.9.0`
- CoreMod 插件：`none`
- Java 文件：383，有类级注释：349，注释字符：296716
- 加载依赖：`required-after:retrofuturecore@[1.7.0,)`
- 资源：assets 文件 1529，data 文件 0，内置包目录 无

## 模块主类

`src/main/java/com/canoestudio/retrofuturevillageandpillage/RetroFutureVillageAndPillage.java`

> Villager Trading Revamp - 1.14's village trading behaviour, rebuilt for 1.12.2.
>
> <p>Covers restocking on 1.14's clock, supply-and-demand pricing, villager experience and levels,
> 1.14's trade screen and villager appearance, employment from workstations, and the twelve
> workstation blocks themselves.
>
> <p>Nothing here patches a class or replaces an entity. Villager behaviour is reached through
> events and reflection into the fields vanilla already keeps, so trades contributed by any other
> mod are restocked and priced on the same terms without this mod knowing they exist - which is what
> lets it sit in a pack of two hundred mods without arguing with any of them.
>
> <p>The blocks are its own rather than borrowed from mods that already back-port them, so it runs
> on a bare 1.12.2 install with nothing else present.

## 内容流

| 类 | 路径 | 首行注释 |
| --- | --- | --- |
| `BambooContent` | `src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooContent.java` | Bamboo, scaffolding, the bamboo jungle and pandas: everything in this package, registered. |
| `BuildingContent` | `src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BuildingContent.java` | Registers 1.14's building blocks from {@link BuildingTable}: blocks, items, recipes, smelting and |
| `CatContent` | `src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatContent.java` | 1.14's cats: registration, and the switch that decides whether any of it happens. |
| `CrossbowContent` | `src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/CrossbowContent.java` | The player's crossbow: the item, its three enchantments and the projectiles it fires. |
| `FloraContent` | `src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraContent.java` | Registers stream F's content: 1.14's three new flowers, the four dyes that stopped being other |
| `FoxContent` | `src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxContent.java` | Foxes and sweet berries: what is registered, and whose copy is in use when Future MC adds them too. |
| `IllagerContent` | `src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/IllagerContent.java` | The pillager, the ravager, and the pillagers' stand-in crossbow. |
| `TraderContent` | `src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderContent.java` | The wandering trader and its trader llamas: registration, sounds, and the mobs that hunt it. |

## 包一览

| 包 | 文件数 |
| --- | --- |
| `com.canoestudio.retrofuturevillageandpillage` | 3 |
| `com.canoestudio.retrofuturevillageandpillage.babies.client` | 2 |
| `com.canoestudio.retrofuturevillageandpillage.babies.client.model` | 5 |
| `com.canoestudio.retrofuturevillageandpillage.babies.client.render` | 4 |
| `com.canoestudio.retrofuturevillageandpillage.bamboo` | 14 |
| `com.canoestudio.retrofuturevillageandpillage.bamboo.client` | 3 |
| `com.canoestudio.retrofuturevillageandpillage.block` | 44 |
| `com.canoestudio.retrofuturevillageandpillage.building` | 11 |
| `com.canoestudio.retrofuturevillageandpillage.building.client` | 2 |
| `com.canoestudio.retrofuturevillageandpillage.cat` | 11 |
| `com.canoestudio.retrofuturevillageandpillage.cat.client` | 3 |
| `com.canoestudio.retrofuturevillageandpillage.client` | 39 |
| `com.canoestudio.retrofuturevillageandpillage.compat` | 11 |
| `com.canoestudio.retrofuturevillageandpillage.crossbow` | 10 |
| `com.canoestudio.retrofuturevillageandpillage.data` | 2 |
| `com.canoestudio.retrofuturevillageandpillage.flora` | 21 |
| `com.canoestudio.retrofuturevillageandpillage.flora.client` | 5 |
| `com.canoestudio.retrofuturevillageandpillage.fox` | 8 |
| `com.canoestudio.retrofuturevillageandpillage.fox.client` | 4 |
| `com.canoestudio.retrofuturevillageandpillage.home` | 21 |
| `com.canoestudio.retrofuturevillageandpillage.illager` | 10 |
| `com.canoestudio.retrofuturevillageandpillage.item` | 2 |
| `com.canoestudio.retrofuturevillageandpillage.job` | 20 |
| `com.canoestudio.retrofuturevillageandpillage.lookfeel` | 1 |
| `com.canoestudio.retrofuturevillageandpillage.mechanics` | 11 |
| `com.canoestudio.retrofuturevillageandpillage.mechanics.client` | 4 |
| `com.canoestudio.retrofuturevillageandpillage.migrate` | 4 |
| `com.canoestudio.retrofuturevillageandpillage.migrate.client` | 1 |
| `com.canoestudio.retrofuturevillageandpillage.network` | 9 |
| `com.canoestudio.retrofuturevillageandpillage.raid` | 15 |
| `com.canoestudio.retrofuturevillageandpillage.restock` | 3 |
| `com.canoestudio.retrofuturevillageandpillage.trade` | 27 |
| `com.canoestudio.retrofuturevillageandpillage.trader` | 7 |
| `com.canoestudio.retrofuturevillageandpillage.trader.client` | 4 |
| `com.canoestudio.retrofuturevillageandpillage.village` | 7 |
| `com.canoestudio.retrofuturevillageandpillage.village.modern` | 14 |
| `com.canoestudio.retrofuturevillageandpillage.worldgen` | 1 |
| `mezz.jei.api` | 7 |
| `mezz.jei.api.gui` | 5 |
| `mezz.jei.api.ingredients` | 3 |
| `mezz.jei.api.recipe` | 4 |
| `yalter.mousetweaks.api` | 1 |

## com.canoestudio.retrofuturevillageandpillage

### `GuiHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/GuiHandler.java`

> Opens this mod's screens.
>
> <p>The barrel deliberately does not come through here: it reports itself as a chest-shaped
> container, so vanilla's own window handling opens it with no handler involved. The furnaces do,
> because they reuse vanilla's container but need their own background - and there is no vanilla
> route for that pairing.

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/ModConfig.java`

> Configuration, defaulting to 1.14's own numbers.
>
> <p>Everything here is server-side behavior, so the values that matter are the ones on the
> host. Nothing is synced to clients yet because nothing in this phase is visible client-side -
> the client only ever sees the resulting trade list, which vanilla already sends.

## com.canoestudio.retrofuturevillageandpillage.babies.client

### `BabyModels`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/BabyModels.java`

> Whether babies draw 26.1's baby models (the redrawn foxes, cats, pandas and villagers) or this mod's 1.14 ones.
>
> <p>26.1 belongs to Game Drops Backport, so the new babies come with it: while it is installed they follow its own
> {@code babies.enabled} and {@code babies.babyModels} settings, read every frame so its config screen applies at once.
> Without it they show only when Core's look reaches 26.1 (a later 26.x backport).

### `VillagerBabies`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/VillagerBabies.java`

> 26.1's baby villager: {@code BabyVillagerModel}, {@code villager_baby.png} and the biome's {@code villager/baby}
> overlay (26.3's {@code VillagerProfessionLayer} gives babies their type and never a profession or badge), with
> {@code CustomHeadLayer}'s worn blocks and skulls.
>
> <p>Wrapped around 1.12's villager renderer only when it is still vanilla's, so a mod that brought its own keeps
> drawing babies its way; the 1.14 skin layers ({@code LayerInstaller}) stay on that renderer for adults.

## com.canoestudio.retrofuturevillageandpillage.babies.client.model

无类级注释：`BabyCatModel`、`BabyFoxModel`、`BabyPandaModel`、`BabyVillagerModel`、`FoxBabyAnimation`

## com.canoestudio.retrofuturevillageandpillage.babies.client.render

### `BabyHeadLayer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/render/BabyHeadLayer.java`

> Blocks and skulls worn on the head: 1.12's {@code LayerCustomHead} placed by 26.4's {@code CustomHeadLayer}: its
> {@code Transforms}, then the model's {@code getCustomHeadLayerScale} (26.4 Pre-Release 1: 0.85 for baby villagers,
> 0.9 for baby piglins and zombified piglins; 26.3 drew them adult sized, and so do older looks).

### `BabyRender`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/render/BabyRender.java`

> A baby's renderer: 1.12's {@link RenderLiving} pipeline (rotations, hurt tint, layers, name tag, leash, events)
> around a 26.3 baby model, with no extra scale, as 26.3's renderers draw babies.

### `BabyWrapper`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/render/BabyWrapper.java`

> Stands in for vanilla's renderer of one mob: babies go to the 26.3 baby renderer while
> {@link BabyModels#active()} (read every frame), everything else to vanilla's renderer untouched.

### `OverlayLayer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/render/OverlayLayer.java`

> A copy of the body model drawn again with another texture, optionally tinted: 26.3's sheep wool, wolf collar,
> horse markings and villager type layers ({@code coloredCutoutModelCopyLayerRender}). Skipped when invisible.

## com.canoestudio.retrofuturevillageandpillage.bamboo

### `BambooCondition`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooCondition.java`

> {@code retrofuturevillageandpillage:bamboo}: true when this mod adds bamboo and scaffolding
> ({@code bamboo.enabled}). The stick and scaffolding recipes carry it, so they are only loaded
> alongside the items they use.
>
> <p>Named in {@code recipes/_factories.json}, like {@code CrossbowCondition}, because Forge only
> reads back the conditions named in that folder's own factory file.

### `BambooContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooContent.java`

> Bamboo, scaffolding, the bamboo jungle and pandas: everything in this package, registered.
>
> <p>All of it is switched by {@code bamboo.enabled}. Turned off, nothing here is registered and
> every field below stays null. The bamboo jungle has its own switch, {@code bamboo.bambooJungle}.
>
> <h2>Sound types</h2>
> Blocks are registered before sounds, and a {@link SoundType} holds its sounds from the moment it
> is made, so the three sound types are built when the sounds are and the blocks ask for them each
> time rather than being handed one at construction.
>
> <h2>Future MC</h2>
> Which mod's bamboo and scaffolding stay visible, and whose pandas spawn, follows
> {@code compat.futureMcDuplicates}: see {@link BambooFutureMc}.

### `BambooFeature`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooFeature.java`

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

### `BambooFutureMc`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooFutureMc.java`

> Living alongside Future MC, which adds bamboo, scaffolding and pandas of its own.
>
> <p>Follows {@code compat.futureMcDuplicates}, the setting that already decides between the two
> mods' workstations:
> <ul>
> <li><b>Bamboo and scaffolding</b>: the hidden mod's two items lose their recipes and leave the
> creative menu and JEI. They keep existing and working, so anything already placed still stands
> and still drops.</li>
> <li><b>Pandas</b>: with this mod's kept, Future MC's pandas stop spawning naturally; with Future
> MC's kept, this mod's stop spawning in ordinary jungles. This mod's still live in bamboo jungles
> either way, since Future MC has no bamboo jungle.</li>
> <li><b>Jungle bamboo</b>: Future MC already scatters its bamboo through jungles, so this mod's
> light jungle bamboo stands aside whenever Future MC is installed, whichever copy is kept.</li>
> </ul>
> Pandas eat, and breed on, either mod's bamboo.

### `BambooJungleLayers`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooJungleLayers.java`

> Puts 1.14's bamboo jungles into the biome map.
>
> <h2>Vanilla's world types: 1.14's own layers</h2>
> For the default, large biomes and amplified world types, while no other mod has changed the map yet, the
> map is rebuilt as 1.14.4 builds it ({@link Layers114}): one jungle cell in ten becomes bamboo jungle right
> after the biome layer, and the later layers treat it as 1.14's do, so a seed gives the same map as on
> 1.14's seed maps. Update Aquatic's ocean temperatures, if installed, are mixed in after this (a lower
> priority), as 1.14 mixes them last.
>
> <h2>Other maps: a filter</h2>
> A map another mod built or changed is not rebuilt, which would undo its changes. It is filtered instead:
> beside it runs a second, private map with one cell in ten (the {@code bambooJungleRarity} setting) marked at
> the same 256-block scale and zoomed in with vanilla's zoom layer; wherever the finished map says jungle
> and the private map is marked, the jungle becomes bamboo jungle, and jungle hills bamboo jungle hills. The
> proportion and size of bamboo jungles are 1.14's; their places are not.
>
> <h2>Biome weight</h2>
> Backport Core's {@code biomes.weights} line {@code retrofuturevillageandpillage:bamboo_jungle} scales both maps' one-in-ten roll
> ({@link #weighted}): at 1 it is the roll alone, so seeds keep 1.14's map; at 0 there is no bamboo jungle.

### `BiomeBambooJungle`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BiomeBambooJungle.java`

> The bamboo jungle and bamboo jungle hills.
>
> <p>A jungle in every respect but its plants: the same climate, terrain, grass, melons, vines,
> temples, parrots and ocelots, with bamboo everywhere, patches of podzol under it, and pandas.
>
> <h2>Bamboo</h2>
> 1.14's own numbers. Each chunk tries {@code ceil((noise + 0.3) * 160)} stalks, where the noise is
> the same broad, 80-block-scale noise 1.12 colors grass with, so a bamboo jungle has dense thickets
> and open glades rather than an even spread. A fifth of the stalks lay podzol. Bamboo goes in
> before the trees, as in 1.14, so it stands on the ground rather than in the canopy.
>
> <h2>Trees</h2>
> Thirty attempts a chunk (a tenth of chunks get one more), each choosing in turn: a fancy oak 5% of
> the time, otherwise a jungle bush 15%, otherwise a giant jungle tree 70%, otherwise nothing - which
> is how 1.14's selector reads. Fewer and bigger trees than a jungle's fifty.

### `BlockBamboo`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BlockBamboo.java`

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

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BlockBambooSapling.java`

> The bamboo shoot: what planting a piece of bamboo on soil makes, and the bottom block of every
> stalk until something grows above it.
>
> <p>A third of random ticks it sends up the first block of stalk, already wearing small leaves,
> given air above and light 9 or more. Bone meal does the same at once. As soon as there is stalk
> above it, it becomes stalk itself - a thin, bare block - so the shoot is only ever seen alone.
>
> <p>No collision, a 8x12x8 outline nudged off-center like the stalk, and the same sword rule.

### `BlockScaffolding`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BlockScaffolding.java`

> 1.14's scaffolding.
>
> <h2>Support</h2>
> Every scaffold knows its <b>distance</b> from support, 0 to 7, recomputed whenever a neighbor
> changes, exactly as 1.14 does it:
> <ul>
> <li>standing on a block with a solid top: 0;</li>
> <li>standing on scaffolding: the same distance as the scaffold below, so a column carries its
> base's distance all the way up;</li>
> <li>otherwise one more than the nearest scaffold beside it.</li>
> </ul>
> A scaffold that works out to 7 cannot exist: it breaks and drops itself, and anything leaning on
> it follows - so a run reaches six blocks out from a supported column and no further, and taking
> out the bottom of a tower brings the whole tower down as items. One that was already 7 when
> ticked (only possible when a piston or a mod put it there) falls as a falling block instead.
>
> <p>A scaffold hanging in the air with nothing under it shows the extra frame along its bottom
> edge - the <b>bottom</b> state - and that frame is something to stand on.
>
> <h2>Moving through it</h2>
> 1.14 has a "climbable" block tag and a collision shape that depends on the entity. 1.12 has
> neither, but has the two pieces that make the same thing:
> <ul>
> <li><b>Collision per entity.</b> {@link #addCollisionBoxToList} is handed the entity, so the box
> it adds can depend on where that entity is. Above the top of a scaffold and not sneaking, it is
> solid underfoot. Anywhere else it has no collision at all - the sides walk straight through - apart
> from the bottom frame of a hanging scaffold. This is 1.14's {@code getCollisionShape} line for
> line.</li>
> <li><b>Climbing</b> is a ladder: {@link #isLadder} says yes while the entity is not sneaking, so
> falling inside a scaffold is slowed to a slide and walking into one does not hurt. Jumping inside
> a scaffold climbs it, done in {@link #onEntityCollision} the way 1.14 does on a ladder when the
> jump key is held.</li>
> <li><b>Sneaking</b> drops through the top and descends at 1.14's climbing speed, without fall
> damage. 1.12's own ladder rule would instead hold a sneaking player still, so a sneaking entity is
> not on a ladder here and its descent is slowed in {@link #onEntityCollision}.</li>
> </ul>
> None of this touches how players move: it only answers the questions the game already asks every
> block, so anything that rewrites player movement - Aqua Acrobatics, for one - is unaffected and
> still sees an ordinary block.
>
> <h2>Water</h2>
> Waterloggable as in current Java: placed into a water source it keeps it, a bucket fills or drains
> it, and the water changes nothing else about it. Without Fluidlogged API it holds none, as before
> 1.13; flowing water still cannot wash it away.
>
> <h2>Not 1.14</h2>
> The outline is always a full block. 1.14 shows the full block only while you hold scaffolding,
> and the frame otherwise, but 1.12's outline cannot see what is in your hand.

### `EntityPanda`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/EntityPanda.java`

> 1.14's panda, behavior for behavior, from its bytecode.
>
> <h2>Personality</h2>
> Two genes ({@link PandaGene}) make one of seven personalities, which change a lot:
> <ul>
> <li><b>Lazy</b> pandas move at half speed, lie on their backs, and sit longer.</li>
> <li><b>Worried</b> pandas keep away from players (8 blocks) and monsters (4), and cower in a
> thunderstorm, unable to be fed or to do anything else.</li>
> <li><b>Playful</b> pandas roll over far more often - about every three seconds when free.</li>
> <li><b>Aggressive</b> pandas keep attacking whatever hit them, and join in when another panda is
> hit. Every other panda bites back once and lets it go.</li>
> <li><b>Weak</b> pandas have half the health (10) and their cubs sneeze far more often.</li>
> <li><b>Brown</b> pandas are only a color.</li>
> </ul>
>
> <h2>Genes</h2>
> A wild panda draws both genes at random. A cub takes one gene from each parent - from each parent
> one of its two, at random - with a 1 in 32 chance that either is replaced by a random one.
>
> <h2>Food and breeding</h2>
> Bamboo is food; cake too, but only if they find it. Pandas pick up bamboo and cake lying within
> six blocks, sit down and eat it. Handed bamboo, an adult goes into love mode, and a cub grows a
> tenth of the way up. Breeding needs bamboo growing near the pair (within 7 blocks across, 2 up):
> without it a panda trying to breed shakes its head, bleats at the nearest player and gives up for
> thirty seconds. 1.14 also sets that player as its target; here it only looks at them, which is the
> behavior the wiki describes - see {@link BreedGoal}.
>
> <h2>Cubs</h2>
> Cubs roll and sneeze. A sneeze knocks every adult panda within 10 blocks into a jump and, one time
> in 700, leaves a slime ball.

### `ItemScaffolding`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/ItemScaffolding.java`

> Scaffolding as an item: 1.14's {@code ScaffoldingBlockItem}.
>
> <p>Using it on a scaffold does not put the new one against the face you clicked. It extends the
> structure instead:
> <ul>
> <li>clicking the <b>top</b> of a scaffold extends it outward, in the direction you face, past
> any scaffolds already there - up to seven blocks out;</li>
> <li>clicking a <b>side or the bottom</b> builds the column up to its top, however tall it is;</li>
> <li><b>sneaking</b>, it goes the way the clicked face points, through any scaffolds in the way.</li>
> </ul>
> Anywhere else it places like any block, as long as the spot is within reach of support.

### `JungleBamboo`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/JungleBamboo.java`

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

### `Layers114`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/Layers114.java`

> 1.14.4's overworld biome layers ({@code Layers.getDefaultLayers}), built from 1.12.2's layer classes where
> they already do what 1.14 does, so a world matches 1.14's seed maps:
>
> <ul>
>   <li>{@link RareBiomeLarge}: 1.14's {@code RareBiomeLargeLayer}, salt 1001, right after the biome layer
>       and before its two zooms: one jungle cell in ten (256 blocks across) becomes a bamboo jungle.</li>
>   <li>{@link BiomeEdge}: 1.14's {@code BiomeEdgeLayer} also turns a swamp next to bamboo jungle into jungle
>       edge.</li>
>   <li>{@link Hills}: 1.14's {@code RegionHillsLayer} makes bamboo jungle hills of bamboo jungle, and reads a
>       river noise seeded with the world seed. 1.12.2's hills layer never seeds the two zoom layers of its
>       river noise ({@code initWorldGenSeed} only reaches its biome parent), so which areas turn into their
>       rare variants differs from 1.13 on, whose layer contexts all get the seed.</li>
>   <li>Everything else is vanilla 1.12.2's class with 1.14's salt, which Backport Core's vanilla oracle
>       ({@code tools/vanilla-oracle}) shows to give 1.14.4's map cell for cell. 1.13's ocean temperatures
>       are Update Aquatic's, which mixes them in after this.</li>
> </ul>
> The bamboo jungle's {@code getBiomeClass()} is the jungle's, so 1.12.2's shore layer and "same biome"
> checks treat it as 1.14's jungle category does.

### `PandaGene`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/PandaGene.java`

> A panda's genes, and the personality two of them make.
>
> <p>Every panda carries two genes, a main one and a hidden one. Its personality is its main gene,
> unless that gene is recessive - brown or weak - in which case the panda only shows it when the
> hidden gene matches, and is otherwise normal. So a brown panda always has two brown genes, and two
> normal-looking pandas can have a brown cub.
>
> <p>Ids, names, which genes are recessive and how often each turns up are 1.14's.

## com.canoestudio.retrofuturevillageandpillage.bamboo.client

### `BambooClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/client/BambooClient.java`

> The client half of the bamboo stream: item models and the panda's renderer.
>
> <p>Kept in a class of its own under {@code client/} for the reason given on
> {@link com.canoestudio.retrofuturevillageandpillage.client.ClientSetup}: a server must never be asked to load
> any of these types. FML subscribes this class on the client only.

### `ModelPanda`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/client/ModelPanda.java`

> 1.14's panda model, box for box: a 13x10x9 head with its muzzle and ears, a 19x26x13 body turned
> on its side, and four 6x9x6 legs, on a 64x64 texture.
>
> <p>The poses - head shaking when unhappy, the sneeze, sitting up to eat, cowering, lying on its
> back and rolling - are 1.14's {@code setupAnim}, numbers included. The whole-body turns that go
> with sitting, lying back and rolling are the renderer's: see {@link RenderPanda}.

### `RenderPanda`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/client/RenderPanda.java`

> 1.14's panda renderer: one texture per personality, and the whole-body turns of 1.14's
> {@code setupRotations} - the somersault of a roll in four quarter-turns with a hop between each,
> sitting up, cowering with a tremble, and lying on its back.

## com.canoestudio.retrofuturevillageandpillage.block

### `BannerPatterns`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BannerPatterns.java`

> The order the loom presents banner patterns in, and where the free ones end.
>
> <h2>Why this is not just the enum</h2>
> 1.14 addresses patterns by their position in {@link BannerPattern}, and the loom leans on that
> ordering twice: the button a player clicks <em>is</em> the ordinal, and everything past a fixed
> point in the list is a pattern that cannot be chosen freely. Both of those break if the ordering
> is not the one the loom was written against.
>
> <p>1.12.2's enum is 1.14's with two differences: it has no globe, and the creeper sits in the
> middle of the list rather than with the other special patterns at the end. 1.14 moved it precisely
> so the split could be "the last five" - so this rebuilds that arrangement.
>
> <p>Which leaves the list identical to 1.14's in everything the loom shows: the same thirty-four
> choices, in the same order, four to a row and nine rows deep, so the scrollbar behaves the same
> way too. The globe never appears in the free list, in 1.14 or here: it is added to 1.12.2's enum
> by {@link com.canoestudio.retrofuturevillageandpillage.flora.GlobePattern} and joins the special patterns,
> reached only through its pattern item, which the master cartographer sells.
>
> <h2>Index zero</h2>
> {@code BASE} occupies it, as in 1.14, and doubles as "nothing chosen" - which is what makes zero a
> usable empty value over the wire without a separate sentinel.

### `BlockBarrel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockBarrel.java`

> A barrel: a chest that does not need room above it.
>
> <h2>The point of the block</h2>
> A chest refuses to open with a solid block on top, which is why villages could never put storage
> under a staircase or in a cellar. A barrel has no lid to swing, so it has no such requirement -
> that is the whole reason 1.14 added it, and it is the one behaviour that must not be lost in
> porting it.
>
> <h2>Facing</h2>
> Unusually among these blocks, a barrel faces any of six directions rather than four - the lid can
> point at the floor or ceiling. It is placed facing away from the player, so looking down at the
> ground gives an upward-facing barrel, which is what 1.14 does.

### `BlockBell`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockBell.java`

> A village bell: ring it and the raiders in earshot light up, and villagers run home.
>
> <h2>What it does</h2>
> 1.14's bell: nearby <em>raiders</em> glow, so a village under attack can see where the attackers
> are, and villagers within 32 blocks go home - see {@link TileEntityBell} and
> {@code raid.BellHearing}. Raiders are 1.14's: 1.12.2's own illagers and witches, and any mod's
> pillagers and ravagers. With no raider in reach it only rings, as in 1.14.
>
> <h2>1.14's timing, kept</h2>
> The ring is immediate; the resonance and the glow follow a moment later. That gap is what makes a
> bell feel like a bell rather than a button, so it is preserved with a scheduled block update -
> which also means the block needs no tile entity of its own.
>
> <h2>How it hangs</h2>
> 1.14's four mountings, with its models: on a floor stand, hanging from a ceiling, from one wall,
> or between two. Placed like 1.14's - on top of a block it stands, under one it hangs, against a
> wall it hangs from that wall, or between two if there is one opposite. 1.14's villages hang about
> a third of their bells from beams. Only the frame differs; the bell itself is drawn the same way
> whatever holds it, by {@code TileEntityBellRenderer}. Bells placed before this existed are floor
> bells, which is what their saved state reads as.

### `BlockCartographyTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockCartographyTable.java`

> A cartography table: copies and widens maps.
>
> <p>Like the grindstone it keeps nothing between uses, so it has no tile entity - the container
> holds the two inputs while the screen is open and hands them back when it closes.

### `BlockComposter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockComposter.java`

> A composter: a bin you can stand in, rather than a solid block.
>
> <h2>Why this is its own class</h2>
> Every other workstation collides as either a full cube or one box. A composter is neither - it is
> open at the top, so its collision is four walls and a floor with a hole in the middle. One
> bounding box cannot describe that, and {@code getBoundingBox} only returns one.
>
> <p>1.14 expresses it as a subtraction: the whole cube minus an inner box from
> {@code (2, 2, 2)} to {@code (14, 16, 14)}. 1.12.2 has no shape algebra, so the same result is
> built the other way round, by listing the five pieces that are left.
>
> <p>The outline drawn when you look at it stays a full cube, which is what 1.14 does too and what
> makes the block feel solid to aim at even though you can step inside it.

### `BlockFletchingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockFletchingTable.java`

> A fletching table: the same saw as the stonecutter, working wood instead of rock.
>
> <h2>Why it does anything at all</h2>
> 1.14 ships the fletching table as furniture. It gives a villager a job and has no use of its own -
> right through to the versions after it, opening one does nothing. That leaves the one workstation
> in the set that a player has no reason ever to touch.
>
> <p>So this one has two tabs, both this mod's own idea. The Saw tab is the stonecutter's machine with a
> different question asked of each block - is this wood rather than is this rock - which means a log
> becomes planks and planks become stairs, slabs and the rest in a single click; see {@link CutterKind}.
> The Arrows tab makes arrows from a tip, a shaft and a feather; see {@link FletchingArrowRecipes} and
> {@link ContainerFletchingTable}. Each tab can be turned off, and with both off the table does nothing.
>
> <p>Holds nothing between uses, so no tile entity - what is in it when the screen closes goes back
> to the player, as with the grindstone, cartography table and stonecutter.

### `BlockFurnaceVariant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockFurnaceVariant.java`

> A smoker or blast furnace: half the cook time, a fraction of the recipes.
>
> <h2>Lit state</h2>
> Vanilla registers a furnace twice - once lit, once not - as two separate blocks, swapping one for
> the other and carrying the tile entity across by hand. That was a workaround for a limitation
> 1.12.2 does not have. A {@code lit} property does the same job without a second registry entry, a
> second item to hide from the creative menu, or the swap code that has to preserve state.

### `BlockGrindstone`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockGrindstone.java`

> A grindstone: takes the enchantments off an item and hands back some experience.
>
> <p>The block does almost nothing itself - it opens a screen, and the container does the work. It
> has no tile entity because it holds nothing between uses: whatever is in it when the screen closes
> goes back to the player, exactly as a crafting table or anvil behaves.
>
> <h2>Floor, wall and ceiling</h2>
> As 1.14's {@code GrindstoneBlock}, a {@code HorizontalFaceBlock}: it stands on the floor, hangs
> from the ceiling or sticks out of a wall, by the way you are looking as you place it - mostly down
> for the floor, mostly up for the ceiling, otherwise on the wall in front of you. Like 1.14's it
> needs nothing to hold it up.
>
> <p>Metadata keeps the facing in its low two bits, as it was before the grindstone had a face, so
> every grindstone already in a world is a floor one, as it was.

### `BlockLantern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockLantern.java`

> 1.14's lantern: a light that stands on a block or hangs under one.
>
> <p>Not a workstation, but 1.14's villages are lit by them - sixty-five across the village
> structures, most of them hanging from beams and porches where a torch has nothing to stand on.
> Placed against the underside of a block it hangs; anywhere else it stands. Like 1.14's, it drops
> when whatever holds it up goes away.
>
> <p>Waterloggable, standing or hanging, as in current Java: it holds a water source (Fluidlogged API's,
> through Backport Core's {@link Waterloggable}) and the water changes nothing else about it. Without
> Fluidlogged API it holds none, as before 1.13.

### `BlockLectern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockLectern.java`

> A lectern: holds one book for anyone to read, and reports how far through it they are.
>
> <h2>What it is for</h2>
> A librarian's workstation, and the only block in 1.14 that turns reading into a redstone signal.
> A comparator beside one reads the open page, and every page turn sends a brief pulse - which is
> what lets a book be used as a selector rather than just decoration.
>
> <h2>Three properties in four bits</h2>
> Facing, whether a book is on it, and whether it is pulsing: four directions times two times two is
> exactly sixteen, which is all the metadata 1.12.2 has. It fits with nothing to spare, which is why
> facing is stored as a horizontal index rather than a full one.

### `BlockLoom`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockLoom.java`

> A loom: applies one banner pattern at a time, chosen rather than crafted.
>
> <p>Holds nothing between uses, so no tile entity - whatever is in it when the screen closes goes
> back to the player, the same as the grindstone, cartography table and stonecutter.

### `BlockSmithingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockSmithingTable.java`

> The smithing table: the toolsmith's workstation, and 1.16's netherite upgrade when there is
> netherite to upgrade with.
>
> <p>1.14's table did nothing, and with nothing to upgrade neither does this one - a screen that
> could never produce anything would only be confusing. With a netherite mod installed, or smithing
> recipes added to Future MC (CraftTweaker's included), it opens 1.16's upgrade screen; see
> {@link SmithingUpgrades} for how they are found.

### `BlockStonecutter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockStonecutter.java`

> A stonecutter: cuts one stone block into a shape, without a crafting grid.
>
> <p>Holds nothing between uses, so no tile entity - what is in it when the screen closes goes back
> to the player.
>
> <p>1.14's saw does not hurt anything that stands on it, despite the blade, and neither does this
> one. The block is shaped rather than a cube only so it looks right.

### `BlockWorkstation`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockWorkstation.java`

> A villager workstation: a plain full cube that does nothing but offer a job.
>
> <h2>One class, twelve blocks</h2>
> 1.14's workstations are twelve separate classes because most of them do something - a barrel
> opens, a composter fills, a bell rings. None of that is here yet: for now these exist to be
> placed, to look right, and to give a villager a job, which is the same behaviour twelve times
> over. Writing it once means the differences stay in the data, where they are easy to change.
>
> <h2>Why the variants are subclasses and not constructor flags</h2>
> They were flags, and it crashed on startup. {@link Block}'s constructor calls
> {@code createBlockState()} and {@code isOpaqueCube()} on the way up - before the subclass
> constructor body has run, so before any field it sets has a value. A {@code directional} flag read
> during that window is always false, so the state container came back empty and setting the facing
> property on it threw.
>
> <p>The same trap had already produced a quieter bug: {@code isOpaqueCube} reading a shape field
> that was still null meant every block was treated as a solid cube for lighting, which would have
> had lecterns casting a full block's shadow.
>
> <p>Answering both questions by which class it is removes the timing question entirely - an
> overridden method is correct from the first call, whereas a field is only correct after the
> constructor that sets it has run.

### `BlockWorkstationFacing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockWorkstationFacing.java`

> A workstation that remembers which way it was placed.
>
> <p>{@link #createBlockState()} is overridden rather than branching on a field, because it is
> called from {@link net.minecraft.block.Block}'s constructor - see the note on
> {@link BlockWorkstation} for what happened when it was a field.

### `BlockWorkstationShaped`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockWorkstationShaped.java`

> A workstation with its own outline rather than a full cube - lectern, grindstone, stonecutter, bell.
>
> <p>Getting the cube answers wrong reaches well past the block itself: a full cube tells the
> renderer that neighbouring faces can be skipped and tells lighting that it is blocked, so a
> lectern claiming to be one makes the blocks behind it stop drawing and casts a solid shadow.
>
> <p>The three cube questions are answered by constant, not by field, because
> {@link net.minecraft.block.Block}'s constructor asks them before any field is set. The outline
> itself is a field, which is safe - it is only ever read during play.

### `CenterSupport`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/CenterSupport.java`

> Whether a block holds up the middle of one of its faces, as current Java's {@code canSupportCenter} asks
> for candles and lanterns: the block's shape has to reach that face over the middle two pixels.
>
> <p>1.12.2's face shapes answer that for vanilla blocks, but furniture mods (MrCrayfish's tables among
> them) answer UNDEFINED for every face of a table with a full top. So a block whose face shape says no is
> asked for its collision boxes: one has to reach the face and cover its middle. Forge's {@code isSideSolid}
> is not asked, since it says yes for a hopper's open top.

### `Compostables`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/Compostables.java`

> What a composter accepts, and how likely each thing is to raise its level.
>
> <h2>1.14's table, minus what 1.12.2 does not have</h2>
> The chances are 1.14's own, banded at 30%, 50%, 65%, 85% and 100% - roughly "how much plant is in
> it". Around a dozen of 1.14's entries are items that did not exist in 1.12.2 at all: sweet
> berries, kelp, seagrass, bamboo, sea pickles, and the flowers added alongside them. Those are
> simply absent rather than substituted, since inventing an equivalent would be guessing.
>
> <p>Several entries are metadata variants here where 1.14 gives each its own item - saplings,
> leaves, flowers and tall plants are all one block with a damage value - so matching is done on
> item and metadata rather than item alone.

### `ContainerCartographyTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerCartographyTable.java`

> Copies and zooms out maps, without a crafting grid.
>
> <h2>What it changes</h2>
> Both operations already existed in 1.12.2 as crafting recipes - a map beside an empty map copies
> it, a map surrounded by eight paper zooms it out. What 1.14 added was somewhere to do it that
> shows you the result first, and that does not cost eight paper to widen a map by one step.
>
> <p>So the recipes are not replaced. This is a second, cheaper route to the same two results, which
> is exactly the relationship 1.14's table has to its own crafting recipes.
>
> <h2>Locking</h2>
> 1.14's third operation, a glass pane to lock a map so it never changes again, works too. 1.12.2
> has no locked flag to set, so see {@link MapLocking} for how it is done without one. A locked map
> cannot be zoomed or locked again.
>
> <h2>Explorer maps</h2>
> As in 26.3, any map item copies and locks - Game Drops Backport's explorer maps come out as themselves, two of
> the same item - and only the filled map zooms out ({@link #isExtendable}).

### `ContainerFletchingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerFletchingTable.java`

> The fletching table: a Saw tab (the stonecutter's machine, for wood) and an Arrows tab (tip, shaft and feather).
>
> <p>Vanilla's fletching table has no screen, so both tabs are this mod's own. The saw is
> {@link ContainerStonecutter} unchanged; the arrow slots come after the player's inventory and are put away while
> the Saw tab shows, and the saw's while the Arrows tab shows.
>
> <p>The tab travels the same way the saw's choice does: a click is a button press of the open window (ids from
> {@link #BUTTON_TAB}), and the open tab comes back as a window property. Switching gives the old tab's items back.

### `ContainerFurnaceVariant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerFurnaceVariant.java`

> A furnace screen whose input slot refuses what the block cannot cook.
>
> <h2>Why the tile entity's own check is not enough</h2>
> {@code TileEntityFurnace.isItemValidForSlot} governs hoppers, but not the screen: vanilla's
> {@link ContainerFurnace} builds its input as a plain {@link Slot}, and a plain slot accepts
> anything. Without this a player could put iron in a smoker by hand while a hopper could not, which
> is both inconsistent and the wrong way round.
>
> <p>Rather than rebuild the container, the existing input slot is replaced in place - everything
> else about the screen, including quick-move behaviour and the fuel and result slots, stays
> vanilla's.

### `ContainerGrindstone`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerGrindstone.java`

> Strips enchantments off an item and hands back some of the experience.
>
> <h2>What it does</h2>
> Two inputs and one output. Put in a single enchanted item and it comes back plain, with experience
> orbs for what was removed. Put in two of the same item and they are combined - durability added
> together plus a five percent bonus - and the result comes out unenchanted too.
>
> <p>Curses are never removed. That is the point of a curse, and it is what keeps the grindstone from
> being a way out of Binding or Vanishing.
>
> <h2>How much experience</h2>
> 1.14's formula, kept exactly: each non-cursed enchantment is worth its
> {@code getMinEnchantability} at the level it sits at - so a level-four enchantment returns far more
> than a level-one - and the total is then halved and randomised as
> {@code ceil(total / 2) + random(ceil(total / 2))}.
>
> <p>That means disenchanting is deliberately lossy and variable. It is a way to recover something
> from an item you do not want, not a way to move enchantments between items.

### `ContainerLectern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerLectern.java`

> The open lectern: no slots, only a page number and four buttons.
>
> <h2>A container with nothing in it</h2>
> There is nothing here to click on or drag - the book itself is drawn from the lectern's tile
> entity, which every nearby client already has, since it is also what draws the book sitting on the
> stand. What the container is for is the two channels that come with being one: vanilla's
> button-press message carries "previous page", "next page" and "take book" from the screen, and the
> window-property message carries the page back. 1.14's lectern works exactly this way, down to the
> button numbers.
>
> <p>So this mod adds no packets of its own for reading a book, and anything that watches containers
> sees an ordinary one.

### `ContainerLoom`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerLoom.java`

> Applies one banner pattern: a banner, a dye, and a design picked from a list.
>
> <p>A third slot takes a {@link ItemBannerPattern banner pattern}, which is how the four designs
> that are not in the list are reached. That item is read and not consumed - only the banner and the
> dye are spent - so one pattern serves any number of banners, which is the whole reason 1.14
> introduced it.
>
> <h2>How the choice travels</h2>
> The same route the stonecutter uses: clicking a design goes over vanilla's enchantment-button
> channel, which carries any container's button presses, and the chosen index comes back as a window
> property. 1.14's loom uses that same channel for the same reason. So there are no packets of this
> mod's own here.
>
> <h2>What the index means</h2>
> A position in {@link BannerPatterns}, where zero is "nothing chosen" and anything above
> {@link BannerPatterns#FREE_COUNT} is a design only a pattern item can select. Both of those are
> 1.14's arrangement - see that class for why the ordering had to be rebuilt rather than taken from
> the enum.

### `ContainerSmithingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerSmithingTable.java`

> 1.16's netherite upgrade: a diamond item and a netherite ingot make the netherite item.
>
> <p>Ported from 1.16's {@code SmithingTableContainer}. The result keeps everything the diamond item
> carried - enchantments, name, repair cost - and its damage, because 1.16 copies the whole tag
> across and damage lives in the tag there. In 1.12.2 damage is the metadata, so it is copied
> separately. None of the netherite mods' own tables or crafting recipes do this; they all hand back
> a fresh item.

### `ContainerStonecutter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerStonecutter.java`

> Cuts one stone block into a chosen shape.
>
> <p>One input, one output, and a list of everything the input could become - see
> {@link StonecutterRecipes} for where that list comes from. Which entry is chosen is the only extra
> state, and it is the only thing that needs syncing.
>
> <h2>How the choice travels</h2>
> Clicking an entry goes over vanilla's enchantment-button channel, which is a plain
> "button {@code n} of the open window was pressed" message with no enchanting in it - 1.14's
> stonecutter uses the same one for the same reason. The chosen index comes back as a window property,
> the same mechanism a furnace uses for its burn time. So no packets of this mod's own are involved,
> and nothing here depends on the mod being installed server-side beyond the block itself.

### `CookingBooks`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/CookingBooks.java`

> 1.14's recipe books for this mod's cooking blocks, kept by Backport Core ({@link SmeltingBooks}), as the furnace's is.
>
> <ul>
>   <li><b>Blast furnace</b>: the ores and metals it takes ({@link FurnaceKind#BLAST_FURNACE}), tabs Blocks (iron ore)
>   and Miscellaneous (iron shovel and golden leggings), "Showing blastable".</li>
>   <li><b>Smoker</b>: the food it takes, one tab Food (porkchop), "Showing smokable".</li>
>   <li><b>Campfire</b>: no screen in 1.14 either; its recipes unlock as you pick up their food and toast with the
>   campfire, as 1.14's {@code campfire_cooking} recipes do.</li>
> </ul>

### `CropSounds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/CropSounds.java`

> 1.14's crop sounds: a soft rustle when seeds go in, and a crunch when a crop is broken.
>
> <p>1.12.2 crops use the generic plant sounds, which are grass, and planting makes no sound at
> all - seeds are not block items, so nothing plays the block's place sound. 1.14 gave crops their
> own sound type, and its farmers play the planting sound as they replant.
>
> <h2>Which blocks</h2>
> The three sound types are 1.14's {@code SoundType.CROP}, {@code STEM} and {@code NETHER_WART}.
> Wheat, carrots, potatoes and beetroot take the crop sounds, as does every other mod's
> {@link BlockCrops} still using the plain plant sounds - a mod that chose its own keeps them.
> Pumpkin and melon stems already sound like wood in 1.12.2 and only gain the planting sound, as
> in 1.14. Nether wart gets its own.
>
> <p>The sound type is a field on the block, set here once loading is over, on both sides: the
> client plays break and step sounds from its own copy of the block.

### `CutterKind`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/CutterKind.java`

> The two saws, and the only thing that differs between them.
>
> <h2>One machine, two materials</h2>
> A stonecutter and a fletching table do the same job: take one whole block, offer every shape that
> block could be cut into, and hand back the chosen one. 1.14 only shipped the stone one - its
> fletching table does nothing at all - so the wooden one is this mod's own idea rather than a port,
> and the honest way to build it was to notice that the saw already written did not care what it was
> cutting.
>
> <p>What actually differs is a single question: which blocks is this saw willing to accept. So that
> is what lives here, along with the settings each one reads. Everything else - reading the crafting
> recipes backwards, working out how many a cut yields, the screen, the container - is shared.
>
> <p>The material test is what makes the split natural rather than arbitrary: a stonecutter works
> rock and a fletching table works wood, and the game already records which is which on every block
> in it, including every block a mod added.

### `FletchingArrowRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/FletchingArrowRecipes.java`

> The fletching table's Arrows tab: a tip, a shaft and a feather make arrows.
>
> <p>Vanilla's fletching table does nothing in any version, so all of this is the mod's own. It follows vanilla
> where vanilla has an answer: tipped arrows take any potion as vanilla's lingering potion recipe does (water makes
> Arrows of Splashing), and copy the potion the same way.
>
> <p>Two kinds of recipe, with one rule each:
>
> <ul>
>   <li><b>Arrows from scratch</b> (tip, shaft and feather, no arrow going in) make {@code fletchingArrowYield}
>       times the crafting table's count: flint, a stick and a feather make 8 at the default 2.</li>
>   <li><b>Arrows made from arrows</b> (arrows plus one other item) never make more arrows than go in, and take half
>       the other item per arrow, rounded up. Vanilla's spectral arrow (4 dust and 1 arrow for 2) becomes 1 dust and 1
>       arrow for 1. Tipped arrows are their own rule: a potion or splash potion and 4 arrows make 4 tipped, a
>       lingering potion and 8 arrows make 8, as vanilla's recipe.</li>
> </ul>
>
> <p>Other mods' arrows are read from their crafting recipes and follow the same two rules.
>
> <p>Scripts' changes ({@code mods.retrofuture.FletchingArrows}) are kept by Backport Core. An added recipe is checked
> before the table's own. Tipped arrows are one rule, which a script removes as {@code <minecraft:tipped_arrow>}.

### `FurnaceKind`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/FurnaceKind.java`

> The two specialised furnaces, and what each one will accept.
>
> <h2>What makes them different from a furnace</h2>
> Both cook in half the time and take only part of what a furnace does. That trade is the whole
> design: a smoker is faster for food and useless for anything else, so it is worth building
> alongside a furnace rather than instead of one.
>
> <h2>Deciding what qualifies</h2>
> 1.14 answers this with item tags - {@code minecraft:smelts_to_food} and an ore list - which 1.12.2
> has no equivalent of. Rather than transcribe a list of item ids that would go stale the moment a
> mod adds an ore, each kind asks a question about the item:
>
> <ul>
>   <li>a smoker takes anything whose smelted result is food;</li>
>   <li>a blast furnace takes anything registered as an ore, or that smelts into an ingot, a gem or a nugget -
>       the last being 1.14's {@code iron_nugget_from_blasting} and {@code gold_nugget_from_blasting}: iron and
>       gold tools, weapons and armor (and horse armor) melted down, as 1.12.2's furnace already does.</li>
> </ul>
>
> <p>Both are answered from the furnace recipe list and the ore dictionary, so a modded ore is
> accepted the moment its mod registers it properly - with no list here to maintain.
>
> <p>Scripts change both ({@code mods.retrofuture.Smoker}, {@code mods.retrofuture.BlastFurnace}, kept by Backport
> Core): an added recipe needs no furnace recipe, and a removed one still smelts in a furnace.

### `ItemBlockWorkstation`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ItemBlockWorkstation.java`

> A workstation's item form, named through {@link Names} so it stays readable when this mod's
> language file is not loaded - see that class for why that happens.
>
> <p>The fallback is derived from the block's own registry name, so a block added later cannot end
> up nameless.

### `MapLocking`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/MapLocking.java`

> 1.14's locked maps: a map that never changes again.
>
> <h2>How, without a {@code locked} field</h2>
> 1.12.2's {@code MapData} has nowhere to say "locked", and the update a lock has to stop happens
> inside {@code ItemMap.onUpdate}, which has no hook. But that update already has a condition: it
> only draws while the holder stands in the dimension the map belongs to. A locked map is therefore
> a copy of the map whose dimension is one no world uses. Nothing can ever stand in it, so nothing
> ever draws on it again, and the vanilla code needs no change at all.
>
> <p>As in 1.14, locking makes a new map rather than freezing the old one: the map that went in
> keeps updating everywhere else it is held, and the locked one is a snapshot with a map id of its
> own. Copies of a locked map share its id, so they are locked too.
>
> <p>One difference from 1.14: a locked map does not show its holder's position, because the same
> dimension test decides whether the holder's marker is drawn.

### `ModBlocks`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ModBlocks.java`

> The twelve villager workstations, registered as this mod's own blocks.
>
> <h2>Why ours and not another mod's</h2>
> Several of these exist already in mods that back-port 1.14 content, and binding to those would
> have been less work. It would also have made this mod useless on its own - installing it would
> mean installing whatever provides the barrel and whatever provides the smoker, and a librarian's
> behaviour would depend on which of them a pack happened to include. Shipping them here means the
> mod works on a bare 1.12.2 install, which is worth the duplication in packs that have both.
>
> <p>Nothing stops a pack pointing a career at another mod's block instead - the workstation mapping
> is configuration, and these are only its defaults.
>
> <h2>Shapes</h2>
> Most of these are genuinely full cubes in 1.14 and are registered as such. The four that are not -
> lectern, grindstone, stonecutter and bell - carry their own outline, ported alongside 1.14's own
> models. The composter is a cube outwardly but hollow on top, and keeps 1.14's model with a full
> collision box, which is close enough until it does something.

### `ModSounds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ModSounds.java`

> Sounds this mod ships.
>
> <h2>Why these are ours and not vanilla's</h2>
> Bells arrived with the block in 1.14, so 1.12.2 has no bell sound at all. The nearest substitute
> was the note block's bell instrument, which is a real bell but pitched for music - noticeably
> higher and shorter than the deep toll the block should have.
>
> <p>So 1.14's own three samples are shipped instead: two ring variants and the resonance.

### `ModStats`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ModStats.java`

> 1.14's new statistics (1.14-pre2 named them), on the General tab of the statistics screen: the workstations
> opened, the bell rung, the campfire used, raids triggered and won. Each counts where 1.14 awards it - a
> workstation when its screen opens, the rest from where it happens - under 1.14's names.

### `Names`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/Names.java`

> Readable names when the language file is not loaded.
>
> <h2>Why this used to happen</h2>
> The jar shipped without a {@code pack.mcmeta}, so {@code FMLFileResourcePack} substituted a dummy
> one declaring {@code pack_format: 2}. {@code FMLClientHandler.addModAsResource} wraps any pack
> declaring exactly 2 in {@link net.minecraft.client.resources.LegacyV2Adapter}, whose
> {@code fudgePath} rewrites every path under {@code lang/} ending in {@code .lang} by uppercasing
> the region code. So each request for {@code lang/en_us.lang} was quietly turned into
> {@code lang/en_US.lang}, which a zip lookup does not find.
>
> <p>That is why textures and models were fine while only translations went missing: nothing else
> goes through that rewrite. A {@code pack.mcmeta} declaring format 3, which is 1.12.2's own, keeps
> the adapter out of the way and is why the uppercase file name so many 1.12.2 tutorials recommend
> also works.
>
> <p>The fallbacks stay. They cost nothing where translations load, and they are what kept the mod
> readable through three releases of not knowing this. A translation is used whenever one exists.
>
> <p>Deliberately server-safe: this uses the common {@code I18n}, not the client-only one, because
> container titles are built server-side.

### `StonecutterRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/StonecutterRecipes.java`

> What a stonecutter can turn each block into.
>
> <h2>Why these are derived rather than listed</h2>
> 1.14 ships ninety-five stonecutting recipes as data files, naming every block by hand. Copying that
> list would have produced a stonecutter that works on vanilla stone and nothing else - and in 1.12.2
> not even all of that, since roughly half of 1.14's stone variants (granite stairs, andesite walls,
> prismarine slabs) do not exist here to be cut into.
>
> <p>So the list is worked out from the crafting recipes the game already has. Any recipe that turns
> some number of one stone block into stairs, slabs, walls, or another whole block of the same family
> describes a shape a stonecutter should be able to cut. Reading those and inverting them produces
> 1.12.2's own stone variants, and every modded one alongside them, without this mod knowing which
> mods are installed - the same reasoning behind the composter's ore dictionary entries.
>
> <p>The practical difference: a pack with Chisel, Quark or Rustic gets its blocks in the stonecutter
> for free, and gets them right, because each mod has already declared what its own blocks are worth.
>
> <h2>Counts</h2>
> Follow 1.14: one stairs or wall per block, two slabs per block, and whole blocks at whatever ratio
> the crafting recipe used. That makes stairs strictly cheaper to cut than to craft - six blocks for
> four stairs becomes one for one - which is the entire point of the block in 1.14.
>
> <h2>What is refused, and why</h2>
> Derivation is only safe while it cannot make something out of less than it took. So:
>
> <ul>
>   <li>Inputs must be whole blocks of rock. A recipe taking slabs, stairs or walls is skipped, or
>       cutting two slabs into a chiseled block would become one slab into a chiseled block - half the
>       stone for the same result.
>   <li>Whole-block outputs must divide exactly and never exceed their input. Nine of something into
>       one of something else is a compression recipe, and reading it backwards would be a
>       nine-for-one duplicator.
>   <li>Slabs only double when the crafting recipe already did. A mod that trades one block for one
>       slab keeps that rate.
> </ul>
>
> <p>The handful of vanilla shapes this cannot reach - the chiseled variants, whose 1.12.2 recipes
> take slabs - are listed explicitly: 1.12.2's as configuration defaults, and the other backports'
> (with copper, which is metal) in {@link #VANILLA_CUTS}, at vanilla's own rates. Buttons and pressure
> plates craft one for one but are not cut, so they are skipped.

### `TileEntityBarrel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityBarrel.java`

> A barrel's contents.
>
> <h2>Reusing the chest</h2>
> A barrel holds the same twenty-seven slots as a chest and presents the same screen, so it uses
> vanilla's {@link ContainerChest} rather than a container of its own. That also means the block can
> simply call {@code displayGUIChest}, and the client opens the standard screen with no handler and
> no packet of ours involved.
>
> <p>Extending {@link TileEntityLockableLoot} brings loot table support along with it, so a barrel
> generated in a structure can be filled the way a chest would be. It also makes hoppers work from
> every side without any extra plumbing - the lid's direction is decoration, not a restriction.
>
> <h2>What a barrel is not</h2>
> It is not a chest. There is no double variant to pair with, no lid to animate, and - the reason it
> exists at all - nothing has to be able to see the sky above it. Vanilla's chest refuses to open
> with a solid block on top; a barrel does not care, which is why villages use them in cellars.

### `TileEntityBell`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityBell.java`

> A bell's swing, and the raiders it gives away.
>
> <h2>State that only the client needs</h2>
> None of this is saved or sent as tile entity data. A swing lasts two and a half seconds and means
> nothing afterwards, so persisting it would be pointless - a bell rung as the world saved should
> not still be swinging when it loads.
>
> <p>The ring is announced with a block event instead: the server calls
> {@code world.addBlockEvent}, which every client watching the block receives and turns into a
> swing locally. That is how 1.14 does it and how vanilla drives chest lids and note blocks - one
> tiny packet, no synchronised state, and clients out of range simply never hear about it.

### `TileEntityComposter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityComposter.java`

> Lets hoppers work a composter.
>
> <h2>Why there is a tile entity at all</h2>
> The composter has nothing to remember - its entire state is the fill level, which lives in the
> block state. It needs one anyway, because a 1.12.2 hopper only talks to an {@link ISidedInventory},
> and that has to be attached to a tile entity. 1.14 has no such requirement: its composter provides
> an inventory on demand without storing one.
>
> <p>So this holds no items of its own. It presents a two-slot inventory as a facade over the block
> state: putting something in the top slot composts it immediately and the slot goes back to empty,
> and the bottom slot appears to contain bone meal exactly when the composter is full.
>
> <h2>Sides</h2>
> In from the top, out from the bottom, nothing from the sides - which is how 1.14 wires it and also
> the only arrangement that reads correctly for a bin you tip things into.

### `TileEntityFurnaceVariant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityFurnaceVariant.java`

> A furnace that is faster but pickier.
>
> <h2>Built on vanilla's furnace</h2>
> Inventory, fuel handling, hopper wiring, experience accounting and saving are all identical to a
> furnace, so this extends {@link TileEntityFurnace} and inherits every bit of it.
>
> <h2>Except the tick, which has to be rewritten</h2>
> Vanilla's {@code update()} cannot be reused, and not for stylistic reasons. When the burn state
> changes it calls {@code BlockFurnace.setState}, which reads {@code BlockFurnace.FACING} off
> whatever block is at the position and then <em>replaces that block with a vanilla furnace</em>. On
> a smoker the property read alone throws - a block property is identified by object, and this block
> carries its own - and had it succeeded, the block would have turned into a furnace the moment it
> lit.
>
> <p>So the loop is written out here. It reads and writes the same four values through
> {@code getField} and {@code setField} rather than reaching for private fields, so what is
> duplicated is only the sequencing, and the lit state goes onto a property of this block instead of
> swapping the block for a different one.
>
> <h2>Where the recipe restriction is enforced</h2>
> On the way in, not on the way through: the screen's input slot via {@link ContainerFurnaceVariant},
> and hoppers via {@link #isItemValidForSlot}. Between them nothing disallowed can get in, so the
> loop below does not need to test it again.

### `TileEntityLectern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityLectern.java`

> The book on a lectern, and which page it is open at.
>
> <h2>Why the page is saved</h2>
> Because it is the output. A lectern's whole redstone contribution is a comparator reading how far
> through the book the reader has got, so the page is as much part of the block's state as the book
> is - a lectern that forgot its page on reload would reset every circuit built on it.
>
> <p>Both are sent to clients as tile entity data rather than through the open screen, because both
> are needed by anyone who has not opened it: the book to draw it sitting on the stand, and the page
> so a second reader opens where the first left off.

### `VanillaRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/VanillaRecipes.java`

> Vanilla recipes this mod takes away, when a workstation is configured to be the only route.
>
> <p>Only one so far: applying a banner pattern in a crafting table, which 1.14 removed when the
> loom arrived. It is off by default - see {@code workstations.loomOnlyBannerPatterns} for why
> taking something away is the opt-in half of that.
>
> <h2>Why it is safe to remove here</h2>
> Vanilla's own recipes are registered from {@code Bootstrap}, long before any mod's registry event
> runs, so by the time this fires the entry is already in place and this is simply a later edit to
> the same registry. Nothing is registered in its place: a missing recipe is a recipe that does not
> match, which is exactly the intent.
>
> <p>Duplicating a banner is a separate recipe and is left alone, because 1.14 left it alone too.

## com.canoestudio.retrofuturevillageandpillage.building

### `BlockBuildingSlab`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BlockBuildingSlab.java`

> One of 1.14's new slabs, in 1.12.2's two-block form.
>
> <h2>Two blocks per slab</h2>
> 1.12.2 has no "type=double" slab state: a slab and the full block two of them make are separate
> blocks, and {@link net.minecraft.item.ItemSlab} swaps one for the other when a second slab is
> placed on the first. So each row of {@link BuildingTable} with a slab registers {@link Half} and
> {@link Double} - the double has no item of its own and drops two halves, as vanilla's do.
>
> <h2>The one-value variant</h2>
> {@link BlockSlab} insists on a variant property: it is how vanilla packs eight stone slabs into one
> block, and {@code ItemSlab} compares it before merging two slabs into a double. These slabs are one
> block each, so the property has a single value. It is hidden from the blockstate files by the
> client's state mapper.
>
> <p>{@link #isDouble()} is answered by the subclass rather than read from a field, because
> {@code BlockSlab}'s constructor calls it before any field of this class is assigned.

### `BlockBuildingStairs`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BlockBuildingStairs.java`

> One of 1.14's new stairs.
>
> <p>Vanilla's {@link BlockStairs} already does everything - corners, upside-down placement, copying
> its strength and sound from the block it is made of - and only hides its constructor. This exists
> to open it.

### `BlockBuildingWall`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BlockBuildingWall.java`

> One of 1.14's new walls.
>
> <h2>Why vanilla's wall, with its baggage</h2>
> Extending {@link BlockWall} is what makes these connect: a wall joins anything whose face shape is
> a thick middle pole, which is what every {@code BlockWall} reports, so these join vanilla's
> cobblestone walls, each other and every modded wall built the same way, exactly as 1.14's walls
> join each other. It is also how the stonecutter recognizes a wall when it reads the crafting
> recipes.
>
> <p>The cost is vanilla's {@code variant} property, which is how the one cobblestone wall block
> carries its mossy twin. {@code BlockWall}'s constructor sets it, so it cannot be removed; instead
> it is pinned to its first value here and ignored by the client's state mapper, and nothing about
> these blocks ever reads it.

### `BlockSmoothStone`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BlockSmoothStone.java`

> Smooth stone, smooth sandstone, smooth red sandstone and smooth quartz.
>
> <p>Plain cubes with 1.14's numbers: hardness 2 and blast resistance 6, which 1.12.2 spells
> {@code setResistance(10)} because it stores resistance at three fifths of what it reports. They
> need a pickaxe, as every stone does.

### `BlockWoodSign`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BlockWoodSign.java`

> The standing and wall forms of the five new wood signs.
>
> <p>Both extend vanilla's own sign blocks, so placement rules, popping off when their support goes,
> rotation, mirroring and the outline all behave exactly as an oak sign's do. What changes is the
> tile (see {@link TileEntityWoodSign}) and what the block drops and is picked as.
>
> <p>The numbers are vanilla's: hardness 1, wood sounds, and no statistics of their own, since a sign
> block is never held - the item is.

### `BuildingCondition`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BuildingCondition.java`

> {@code retrofuturevillageandpillage:building} in a recipe's conditions: the recipe exists only while this mod adds 1.14's
> building blocks - smooth stone among them, which the blast furnace's recipe asks for.

### `BuildingContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BuildingContent.java`

> Registers 1.14's building blocks from {@link BuildingTable}: blocks, items, recipes, smelting and
> ore dictionary names, plus the five wood signs.
>
> <h2>One path for all of them</h2>
> Every row of the table goes through the same few lines below, so a row cannot end up with a block
> but no item, or an item but no recipe. Stonecutter entries are not registered here at all: the
> stonecutter reads the crafting recipes this class registers and works its cuts out from them (see
> {@code StonecutterRecipes}), which is also how other mods' slabs reach it.
>
> <h2>Recipes in code</h2>
> Registered from the table rather than shipped as about sixty JSON files, for the same reason the
> blocks are: a JSON file per recipe is a JSON file to forget. They are ordinary shaped recipes, so
> JEI, crafting books and recipe-reading mods see them like any other.
>
> <h2>Seven vanilla recipes change</h2>
> 1.14 split seven of 1.12.2's recipes, and leaving them alone would leave two recipes on one
> crafting pattern, of which the game only ever uses the first registered - vanilla's. See
> {@code building.vanillaRecipeChanges} for the list. They are narrowed in place, keeping their
> names, so recipe-book advancements and pack scripts that name them still find them.
>
> <h2>Switched off</h2>
> With {@code building.enabled} off nothing here is registered, every field stays empty and villages
> keep their 1.12.2 stand-ins.

### `BuildingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BuildingTable.java`

> Every slab, stair and wall 1.14 added, as one table.
>
> <h2>Why a table</h2>
> 1.14 added forty-two shaped stone blocks, and each one differs from the next only in which block it
> is cut from, what it looks like and which of the three shapes exist. Writing a class per block would
> be forty-two copies of the same class; writing a registration line per block would be forty-two
> chances to forget its item, its recipe, its model or its stonecutter entry. So each material is one
> row below, and everything about it - registration, items, crafting recipes, ore dictionary names,
> models, blockstates and language entries - is derived from that row.
>
> <p>The model, blockstate and language files are generated from this file by
> {@code tools/building/generate.py}, which reads the rows below as text. Keep each row on one line
> in the form it already has, and rerun the script after changing one.
>
> <h2>What a row says</h2>
> <ul>
>   <li><b>name</b> - the 1.14 prefix, so {@code andesite} becomes {@code andesite_slab},
>       {@code andesite_stairs} and {@code andesite_wall}, which are 1.14's own names.</li>
>   <li><b>base</b> - the block it is made from, as {@code modid:name} plus metadata. Hardness,
>       blast resistance and sound are copied from it, as 1.14 does, and its recipes take it.</li>
>   <li><b>textures</b> - side, top and bottom, as 1.12.2 texture names. Vanilla's own textures, so a
>       resource pack that retextures andesite retextures andesite stairs with it.</li>
>   <li><b>shapes</b> - which of slab, stairs and wall 1.14 has for it. Many materials only got some:
>       polished granite has no wall, brick only gained one, cut sandstone only has a slab.</li>
> </ul>
>
> <h2>What is not here</h2>
> Shapes 1.12.2 already has (stone brick stairs, the cobblestone and mossy cobblestone walls, the
> smooth stone slab, which is 1.12.2's "Stone Slab") are left to vanilla. The four smooth blocks that
> 1.12.2 never had as blocks of their own are listed in {@link #FULL_BLOCKS}; they come first because
> some rows are made from them.

### `ItemWoodSign`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/ItemWoodSign.java`

> A spruce, birch, jungle, acacia or dark oak sign, as held.
>
> <p>Vanilla's {@link ItemSign} with its two block names swapped: placing on top of a block stands the
> sign up facing the player, placing on a side hangs it there, and either way the editing screen opens
> straight after. It stays an {@code ItemSign} so anything that recognizes signs by their item - a
> sorting mod, a recipe that takes "any sign" - recognizes these.
>
> <p>Stacks to 16, as vanilla's does.

### `SignWood`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/SignWood.java`

> The five woods 1.14 gave signs of their own. Oak keeps vanilla's sign.

### `TileEntityWoodSign`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/TileEntityWoodSign.java`

> The tile behind a spruce, birch, jungle, acacia or dark oak sign.
>
> <p>Deliberately nothing but a vanilla sign under its own registry name. Everything that works on
> signs checks {@code instanceof TileEntitySign} - the editing screen and its packets, the server's
> update handling, commands run from sign text, dyeing the text, other mods' sign tools - so being one
> is what makes all of it work here without a line of its own.
>
> <p>The separate class exists for one reason: a tile entity class can only have one renderer, and
> vanilla's draws the oak texture. Which wood to draw is read from the block, not stored here.

## com.canoestudio.retrofuturevillageandpillage.building.client

### `BuildingClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/client/BuildingClient.java`

> The building blocks' models and the wood signs' renderer.
>
> <p>Its own class, subscribed on the client only, for the reason {@code ClientSetup} explains: a
> server verifying {@link BuildingContent} must never meet a client type in it.
>
> <h2>State mappers</h2>
> Each mapper drops a property the blockstate files have no use for, so the files stay what 1.14's
> look like:
> <ul>
>   <li>slabs: the one-value {@code variant} {@link BlockBuildingSlab} needs for {@code ItemSlab};</li>
>   <li>walls: vanilla's cobblestone/mossy {@code variant}, which these never change;</li>
>   <li>signs: their rotation and facing, since a sign is drawn by its renderer and its block model
>       is only there to name the particle texture.</li>
> </ul>
> Every block gets an explicit mapping, never a lookup over the model registry's keys, which
> VintageFix bakes lazily.

### `TileEntityWoodSignRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/client/TileEntityWoodSignRenderer.java`

> Draws the five new wood signs, with 1.14's textures.
>
> <h2>Why not vanilla's renderer with another texture</h2>
> Vanilla's sign renderer decides whether a sign is standing by comparing its block to
> {@code Blocks.STANDING_SIGN}, so it would draw every one of these as a wall sign, floating where
> the post should be. This is that renderer with the comparison made an {@code instanceof} and the
> texture read from the block's wood - otherwise line for line the same, text and all.
>
> <h2>The editing screen</h2>
> {@link GuiEditSign} makes the same comparison when it turns the sign to face the player, so for a
> standing sign it applies the wall rotation for the sign's metadata instead of the standing one.
> Undoing that here is simpler than replacing the screen: when the screen draws a standing sign, this
> rotates it by the wall angle the screen used, which leaves it facing front as an oak sign does.

## com.canoestudio.retrofuturevillageandpillage.cat

### `CatAdvancements`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatAdvancements.java`

> <i>A Complete Catalogue</i>: tame a cat of every coat.
>
> <p>1.14 does it with a {@code catType} condition on the tame trigger, which 1.12.2's trigger has no
> room for. So, as with the crossbow's advancements, the advancement is this mod's own, with one
> impossible criterion per coat named as {@link EntityCat#TYPES} names them, granted from code when a
> cat is tamed. Cats that came from old tamed ocelots do not count - 1.14's did not either.
>
> <p>It sits under vanilla's <i>Best Friends Forever</i>, as 1.14's does, and only exists with
> {@code cats.enabled} on ({@link CatCondition}).

### `CatCondition`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatCondition.java`

> {@code retrofuturevillageandpillage:cats} - true when this mod adds cats. Keeps <i>A Complete Catalogue</i> out
> of the advancement screen when there are no cats to tame.

### `CatContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatContent.java`

> 1.14's cats: registration, and the switch that decides whether any of it happens.
>
> <h2>The split</h2>
> In 1.12.2 a cat is a tamed ocelot. 1.14 made them two animals: the {@link EntityCat cat}, with
> eleven coats, which lives in villages and witch huts and is tamed with raw fish; and the ocelot,
> which stays in the jungle and can no longer be tamed at all, only won over (its "trust", see
> {@link OcelotTrust}). Old worlds' tamed ocelots become cats when they load, as 1.14's own world
> upgrade made them.
>
> <h2>What lives where</h2>
> <ul>
>   <li>{@link EntityCat} and its goals - the animal itself.</li>
>   <li>{@link OcelotTrust} - the 1.14 ocelot, done to 1.12.2's own ocelot with events, and the
>       conversion of tamed ones.</li>
>   <li>{@link CatSpawner} - stray cats in villages, black cats at witch huts.</li>
>   <li>{@link CatFear} - creepers and phantoms keeping away from cats; cats on chests.</li>
>   <li>{@link CatAdvancements} - <i>A Complete Catalogue</i>.</li>
> </ul>
>
> <p>Everything is skipped with {@code cats.enabled} off: no entity is registered, and the event
> handlers are never put on the bus. The entity id never changes once a world has used it.

### `CatFear`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatFear.java`

> What cats do to other things: creepers and phantoms keep away from them, and a cat sitting on a
> chest stops it being opened.
>
> <h2>Creepers</h2>
> 1.12.2's creeper already runs from ocelots (six blocks, at 1.0 and 1.2 speed); this adds the same goal
> for cats, to every creeper and every subclass of one, as it joins the world.
>
> <h2>Phantoms</h2>
> 1.12.2 has no phantom, so this is for whichever mod brings one: any living thing registered as
> {@code phantom}. 1.14's phantom checks for cats within 16 blocks each time it would carry on a swoop,
> and if it finds any, gives the swoop up while each cat hisses at it. Other mods' phantoms have their
> own AI, so this does the part that works for any of them: twice a second, a phantom with a cat
> within 16 blocks loses its target and is nudged upward, and the cats hiss - once per broken-off
> attack, not every half second. The attack can resume once it is clear of the cats.

### `CatSpawner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatSpawner.java`

> Where cats come from: 1.14's {@code CatSpawner}, run on the overworld.
>
> <h2>The rule</h2>
> Once a minute (1200 ticks), if animals and mob spawning are on, one random player is picked and a
> spot is chosen 8 to 31 blocks away from them on each horizontal axis, at the player's own height.
> If the ground there would take an animal:
> <ul>
>   <li><b>In a village</b> - one with more than four occupied homes within 48 blocks of the spot, and
>       fewer than five cats within 48 blocks across and 8 up or down - a stray cat appears, of a
>       random coat (black only on a full moon).</li>
>   <li><b>In a witch hut</b> with no cat within 16 blocks across, a black cat appears, and stays.</li>
> </ul>
>
> <h2>"Occupied homes"</h2>
> 1.14 counts beds that a villager has claimed. This mod keeps those claims on the villagers
> ({@link HomeSite}), so villagers near the spot are asked which beds are theirs. With this mod's homes
> turned off ({@code homes.enabled}) no villager claims a bed, and 1.12.2's own door village is
> asked instead: its door count stands in for its homes, which is what a door village's doors are.
>
> <p>Whether the spot is in a village at all is {@link RaidVillages#isVillage}'s answer - the same one
> raids use.
>
> <h2>Witch huts</h2>
> 1.12.2 files witch huts with desert and jungle temples as {@code Temple}; a temple in a swamp is a
> witch hut. Structures from other mods are not found.

### `EntityAICatLieOnBed`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/EntityAICatLieOnBed.java`

> A tamed cat wandering over to a bed and lying down on it. 1.14's {@code CatLieOnBedGoal}.
>
> <p>Any bed with room above it, within eight blocks; the cat lies there until it gets bored (1.12.2's
> move-to-block timer, one to two minutes) or something else wants it. 1.14 looks for a bed every two
> seconds rather than every ten to twenty, which is what {@link #shouldExecute} restores.
>
> <p>Uses this mod's own bed test ({@link HomeSite#isBed}), so modded beds count wherever they count for
> villagers.

### `EntityAICatRelaxOnOwner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/EntityAICatRelaxOnOwner.java`

> A tamed cat curling up on the bed its owner is sleeping in, and its morning gift. 1.14's
> {@code CatRelaxOnOwnerGoal}.
>
> <h2>The night</h2>
> When its owner is asleep within ten blocks, the cat makes for the foot of their bed, unless another
> cat is already settled there. Close to them it first looks at them with its head lowered, then
> after a little under a second lies down. It holds no mutex - it runs alongside whatever else the
> cat is doing, as in 1.14.
>
> <h2>The morning</h2>
> When its owner gets up, if they slept the night through (a sleep timer at its full 100) and it is
> now dawn - 1.14 checks the sun is between 0.77 and 0.8 of the way round - the cat has seven chances in
> ten of leaving them a present: it hops to a random spot within five blocks and drops one roll of
> {@code gameplay/cat_morning_gift}.
>
> <p>The table is 1.14's but for its phantom membrane, which 1.12.2 lacks. Its weight (2 in 62) is
> kept here instead: when it comes up and some mod has a phantom membrane, that is the gift; when no
> mod does, the table is rolled as usual.
>
> <p>The gift is decided in {@link #resetTask}, which runs whenever this goal ends; that is safe to
> rely on because the goal has no mutex, so nothing can stop it without ending it.

### `EntityAICatSitOnBlock`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/EntityAICatSitOnBlock.java`

> A tamed cat going to sit on a chest, a lit furnace or the foot of a bed. 1.14's
> {@code CatSitOnBlockGoal}.
>
> <p>A chest only while nobody has it open. A cat sitting on a chest stops it opening
> ({@link CatFear#onChestOpen}), as in 1.14.

### `EntityAICatTempt`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/EntityAICatTempt.java`

> A stray cat creeping after a player who holds raw cod or salmon. 1.14's {@code CatTemptGoal}.
>
> <p>Only strays: a tamed cat follows its owner anyway. 1.12.2's tempt goal matches items, not
> metadata, so {@link #isTempting} is overridden to turn away clownfish and pufferfish, which share
> the fish item with cod and salmon.
>
> <p>1.14 also lets a stray settle on one player for a while and stop being startled by them; 1.12.2's
> goal keeps its "scared by movement" flag private and final, so a cat here stays as skittish as an
> ocelot was. A small difference no one is likely to notice.

### `EntityCat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/EntityCat.java`

> 1.14's cat.
>
> <h2>The animal</h2>
> Ten hearts' worth of half-hearts (10 health), the ocelot's speed and bite, no fall damage. A stray
> cat runs from players who come near and slinks after one holding raw cod or salmon, meowing
> to beg; fed one, it is tamed one time in three, and sits. A tamed cat:
> <ul>
>   <li>follows its owner, and sits or stands when its owner uses an empty hand (or anything that is
>       not food or dye) on it;</li>
>   <li>is healed by fish, and breeds with another tamed cat on fish; a kitten takes one parent's
>       coat and, if its parent is tamed, its owner and one parent's collar;</li>
>   <li>has a collar - red to start with - that its owner can dye;</li>
>   <li>sits on chests (which then cannot be opened), lit furnaces and the foot of beds, and lies down
>       on beds;</li>
>   <li>curls up on its owner's bed while they sleep, and in the morning has seven chances in ten of
>       having brought them something ({@code gameplay/cat_morning_gift}).</li>
> </ul>
> Untamed cats hunt rabbits (1.14 adds baby turtles, which 1.12.2 has none of), and despawn like any
> other passing animal unless they came with their village or witch hut.
>
> <h2>Coats</h2>
> Eleven, numbered as 1.14 numbers them (its {@code CatType}), so a world, a template and
> 1.14's own data agree: tabby, tuxedo ({@code black}), red, Siamese, British shorthair, calico,
> Persian, ragdoll, white, Jellie, and black ({@code all_black}). The last is the witch's cat, and
> otherwise turns up only on a full moon.
>
> <h2>Why not a subclass of the ocelot</h2>
> It would have been less code - the model and half the goals are the ocelot's - but everything that
> looks for ocelots would then find cats: other mods' taming tweaks, 1.12.2's own ocelot code reading
> a skin field cats do not use, and this mod's {@link OcelotTrust}, which must leave cats alone.

### `OcelotTrust`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/OcelotTrust.java`

> 1.14's ocelot, made out of 1.12.2's with events, and the move of tamed ocelots to cats.
>
> <h2>Trust instead of taming</h2>
> A 1.14 ocelot cannot be tamed. Fed raw cod or salmon from within three blocks, it comes to trust the
> player one time in three (hearts; smoke otherwise). A trusting ocelot stops running from players, no
> longer despawns, and from then on fish makes it breed, as fish makes any animal breed. Trust is the
> ocelot's, not one player's, and is kept in its entity data ({@value #TRUSTING}) - 1.14's
> {@code Trusting} tag, under this mod's name so nothing else mistakes it for its own.
>
> <p>Untrusting ocelots run from every player within 16 blocks. 1.12.2 only gives its ocelots that
> goal once {@code setTamed} has been called on them, which happens when one loads from disk but not
> when one first spawns; so the goal is put on every ocelot as it joins the world, and asks whether
> the ocelot trusts anyone rather than being removed when it starts to - the goal list is never
> edited after that.
>
> <p>1.14's ocelots also make their own noises. 1.12.2's wild ocelot is silent and borrows the cat's
> hurt and death sounds, so those are swapped as they are played, and an ambient call is added about
> once every 45 seconds, 1.14's interval.
>
> <h2>Old tamed ocelots</h2>
> A tamed ocelot is a cat that predates the split. When one joins the world it is swapped for a
> {@link EntityCat} with its owner, name, age, health, sitting and coat - 1.12.2's tuxedo, red and
> Siamese skins are 1.14's coats 1 to 3, the same numbers, which is how 1.14's own world upgrade did it.
>
> <p>The swap waits for the end of the server tick. The join event can fire while a chunk is loading,
> and cancelling it there - the obvious way to replace an entity - leaves the old one registered with
> the chunk but not the world: invisible, solid, and saved with the chunk for ever. Letting it join
> and then killing it the ordinary way avoids that, and doing both halves at the same moment means a
> server stopping in between loses nothing.
>
> <p>Only {@link EntityOcelot} itself is touched, never another mod's subclass of it.

## com.canoestudio.retrofuturevillageandpillage.cat.client

### `CatClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/client/CatClient.java`

> The cat's client half, in a class only a client loads (see
> {@link com.canoestudio.retrofuturevillageandpillage.client.ClientSetup} for why that matters).
>
> <p>The renderer is registered from the model event, which a client fires during pre-initialization,
> before Minecraft builds its entity renderers from the factories registered so far.

### `ModelCat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/client/ModelCat.java`

> 1.14's cat model: 1.12.2's ocelot model, which it is built on, plus the cat's own sitting pose and
> the lying-down and settling poses 1.14 added.
>
> <p>It is a copy rather than a subclass because 1.12.2's ocelot model casts the entity it animates
> to an ocelot. The geometry, texture layout and walking, creeping and running animations are that
> model's; the sitting pose is 1.14's (front legs at 16.1 rather than 15.8); the lying pose and the
> head-lowered "relax" pose are 1.14's {@code CatModel}, blended in by amounts the cat keeps
> ({@link EntityCat#getLieDownAmount} and friends).
>
> <p>{@code inflate} grows every box, for the collar layer drawn just over the body.

### `RenderCat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/client/RenderCat.java`

> 1.14's cat renderer: four-fifths size, the coat chosen by type, a dyed collar on tamed cats, and
> the cat rolled onto its side as it lies down - shuffled a little further over when it is lying next
> to a sleeping player, so it curls against them rather than inside them.

## com.canoestudio.retrofuturevillageandpillage.client

### `ClientSetup`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/ClientSetup.java`

> Everything that only exists on a client, kept in a class a server never loads.
>
> <h2>Why a separate class and not a separate method</h2>
> This began as a method on the mod class, guarded so a server would never call it. That is not
> enough, and the mod crashed every dedicated server on startup because of it.
>
> <p>The reason is that the JVM verifies bytecode a whole class at a time, before any of it runs.
> Verifying a method body means checking that each argument is assignable to the parameter it is
> passed as, and answering that question requires loading the parameter's type. So
> {@code ClientRegistry.bindTileEntitySpecialRenderer(Class, TileEntitySpecialRenderer)} pulls
> {@code TileEntitySpecialRenderer} in while the mod class is being verified - which is long before
> the guard that would have stopped it being called. Forge's side transformer then refuses to hand
> over a client-only class on a server, and loading the mod fails.
>
> <p>Moving it to its own class is what actually works: nothing here is named in any descriptor the
> mod class carries, so a server verifying that class has no reason to look at this one. The call
> that reaches it takes no arguments and returns nothing, which is resolved when it first runs
> rather than when the caller is verified - and on a server it never runs.
>
> <p>The same trap is why {@link com.canoestudio.retrofuturevillageandpillage.GuiHandler} declares its screens as
> {@code Object}: assignability to {@code Object} is the one case the verifier can answer without
> loading anything.

### `ComposterParticles`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/ComposterParticles.java`

> 1.14's {@code ComposterBlock.handleFill} particles: ten glints over the compost each time an item goes in, whether
> or not the level rose. 1.14's {@code composter} particle is the happy villager's sparkle, white and gone in 3 to 7
> ticks, so this is 1.12.2's happy villager particle with that lifetime.
>
> <p>Takes only common types, so the block can call it on the client without a dedicated server loading this class.

### `CrossbowClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/CrossbowClient.java`

> The crossbow on a client: its projectiles' renderers, and how a player holds it loaded.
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

### `GuiCartographyTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiCartographyTable.java`

> The cartography table screen.
>
> <p>Most of this is the preview to the right of the slots: the map is drawn on a sheet of parchment
> whose shape changes with what is in the modifier slot - one sheet normally, two overlapping when
> copying, and a larger sheet with the map shrunk into the middle of it when zooming out. It is the
> clearest part of 1.14's table, since it shows what you are about to get before you pay for it.
>
> <p>1.14's third layout, for locking a map behind a glass pane, draws its padlock over the preview.

### `GuiFletchingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiFletchingTable.java`

> The fletching table screen: the saw's screen with two tabs on top, Saw and Arrows, drawn as the creative inventory's.
>
> <p>The Arrows tab covers the saw's grid and draws a row of three slots (tip, shaft, feather) on the saw's input
> line, the crafting table's arrow and a result slot. Empty slots show a faded flint, stick and feather, as the 1.20 smithing table shows its templates.
> Everything is drawn from the stonecutter's texture and vanilla's own, so resource packs carry over.

### `GuiFurnaceVariant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiFurnaceVariant.java`

> The smoker and blast furnace screen, using 1.14's own backgrounds.
>
> <h2>Why not just reuse the furnace screen</h2>
> Mechanically it is a furnace screen - same three slots in the same places, same flame and same
> progress arrow - and the container is vanilla's. Only the background differs, and 1.14 gives each
> of these blocks its own so they read as distinct machines rather than reskinned furnaces.
>
> <p>Subclassing {@code GuiFurnace} would have been shorter, but its background drawing is a single
> method with the texture baked in - overriding it means reproducing the whole thing anyway, and
> inheriting a field pointing at the wrong texture is a trap for whoever reads it next.
>
> <h2>The recipe book</h2>
> 1.14's blast furnace and smoker each have their own book (Backport Core's, registered by {@code CookingBooks}):
> the green button at guiLeft + 20 and the book beside the screen, as Core's furnace screen lays them out.

### `GuiGrindstone`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiGrindstone.java`

> The grindstone screen, using 1.14's own background.
>
> <p>The crossed-out marker beside the result slot is part of that background and is drawn only when
> something is in the inputs but nothing will come of it - which is how a player finds out that two
> different items, or a plain unenchanted one, produce nothing.

### `GuiLectern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiLectern.java`

> Reading a book on a lectern.
>
> <h2>Why this is not the vanilla book screen</h2>
> Vanilla's {@code GuiScreenBook} keeps its page number, its parsed text and its buttons private, and
> turning a page has to reach the server here - a lectern's page is shared, and pulses redstone. So
> reaching into it would have meant reflection into four private fields and a screen other mods
> commonly replace. This draws the same book from the same texture instead, and owns its page.
>
> <p>Whose page it is matters: the number lives on the lectern, not on the reader, so two people at
> the same lectern turn the same pages, and a comparator sees it happen. That is the difference
> between a lectern and a book held in hand.

### `GuiLoom`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiLoom.java`

> The loom screen: a banner and a dye on the left, every design in the middle, the result on the
> right.
>
> <h2>Where the little banners come from</h2>
> Each design is shown as a miniature banner rather than an icon, and there is no icon to show -
> banner patterns exist only as textures composited at runtime. So each one is built the way a real
> banner is: a grey base with the design in white, handed to vanilla's banner texture cache, and
> drawn scaled down to five by ten pixels. That is 1.14's approach and its two colours.
>
> <p>Thirty-four of those would be a visible stall if they were all built at once, so one is built
> per tick and drawn once it exists - which is why the grid fills in over the first second or so.
> 1.14 does the same, for the same reason.
>
> <h2>The three states of the middle panel</h2>
> The list of designs appears only when there is a banner and a dye and no pattern item; a pattern
> item replaces the whole list with the single design it carries; and a banner already holding six
> patterns shows neither, only a marker over the output slot. All three are 1.14's rules.

### `GuiSmithingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiSmithingTable.java`

> The smithing table screen, on 1.16's own background.
>
> <p>As at the grindstone, the red cross is part of the background and shows when something is in
> the inputs but they make nothing.

### `GuiStonecutter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiStonecutter.java`

> The stonecutter screen: the input on the left, every shape it could become in the middle, and the
> chosen one on the right.
>
> <p>Twelve shapes are visible at once in a four-by-three grid, with the rest reached by the
> scrollbar or the mouse wheel. Modded stone tends to produce longer lists than vanilla's - a pack
> with Chisel can put dozens of variants behind one block - so the scrolling matters more here than
> it does in 1.14.

### `GuiVillagerMerchant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiVillagerMerchant.java`

> A rebuild of 1.14's merchant screen for 1.12.2.
>
> <h2>How this replaces the vanilla screen</h2>
> It does not replace the container. {@link MerchantOverlay} swaps this screen in for
> {@code GuiMerchant} as it opens, handing over the <em>same</em> {@link ContainerMerchant} instance
> - already bound to the server's window id - and the same client-side {@code NpcMerchant} holding
> the trade list. Vanilla's container class is untouched, so FermiumMixins' patch on it and any
> other mod hooking the merchant container keep working exactly as before. Trade selection goes out
> on vanilla's own {@code MC|TrSel} channel, so the server needs no changes at all.
>
> <p>What does change is where the slots are: 1.14 moves the player inventory 100px right to make
> room for the trade list, which {@link SlotLayout} applies to the client's copy of the container.
>
> <h2>Layout</h2>
> Every coordinate here is taken from 1.14.4's {@code MerchantScreen}. The window is 276x166 as in
> both versions, drawn from 1.14's own 512x256 texture:
> <ul>
>   <li>seven trade rows down the left, 89x20 each, starting at (5, 18) and stepping 20px</li>
>   <li>a scrollbar at x=94 when there are more than seven trades</li>
>   <li>the experience bar at (136, 16), 102x5</li>
>   <li>trade slots at (136,37), (162,37) and (220,37)</li>
> </ul>
>
> <h2>Why Mouse Tweaks is told to keep out</h2>
> Mouse Tweaks drives slots by calling {@code PlayerControllerMP.windowClick} itself rather than
> going through {@code GuiContainer.handleMouseClick}, so a screen cannot see, order or refuse what
> it does. On this screen that is fatal: its right-button tweak quick-moves whatever slot the cursor
> passes over, and on a merchant screen the slot next to the result is the trade's payment. Holding
> shift and the right button empties the payment slot again and again instead of trading, and the
> refill dutifully reloads it - a loop that looks exactly like trades being refused.
>
> <p>It would also fight the trade list, which uses the wheel for scrolling.
>
> <p>1.14's merchant screen has no such helper, so ignoring it here is both the fix and the more
> faithful behaviour. Every other screen in the game is untouched.

### `HeadShake`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/HeadShake.java`

> 1.14's "no": the villager bows its head and shakes it side to side for two seconds.
>
> <p>The numbers are 1.14's {@code VillagerModel}: while shaking, the head's pitch is held at 0.4
> radians and it rolls by {@code 0.3 sin(0.45 * ageInTicks)}. Kept per villager as the tick the shake
> ends, by the villager's own clock, so it lasts 40 ticks whatever the frame rate.

### `LayerInstaller`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/LayerInstaller.java`

> Attaches the level badge layer to whatever villager renderer is actually in use.
>
> <h2>Why this is done by hand</h2>
> {@code RenderLivingBase.addLayer} is protected, so a layer can normally only be added from inside
> a renderer - which would mean shipping our own and registering it in place of the existing one.
> That is exactly what should not happen here: MoBends, iChunUtil and Classy Hats all supply or
> decorate villager renderers, and replacing the registered renderer would silently discard whoever
> registered before us. Appending to the live renderer's layer list instead leaves every one of them
> intact and adds a single extra pass.
>
> <h2>Why on first render rather than at load</h2>
> Renderers are built during client startup and can be replaced by other mods afterwards, so there
> is no load-time moment that is reliably after everyone else. Waiting until a villager is actually
> drawn sidesteps the ordering question entirely: whatever renderer is in use by then is the real
> one. The work happens once and the handler is a no-op from then on.

### `LayerVillagerHeldItem`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/LayerVillagerHeldItem.java`

> Draws what a villager is holding up, in front of its folded arms.
>
> <p>1.12.2's villager model has no hands to hold anything in, so it never drew a held item. This is
> the game's own held-item layer for villagers: the item sits forward of the arms and is drawn the
> way an item lying on the ground is, which is what gives it its size and angle.

### `LayerVillagerSkin`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/LayerVillagerSkin.java`

> Draws a villager in 1.14's appearance: body, biome outfit, profession outfit and rank badge.
>
> <h2>One pass, not four</h2>
> 1.14 stacks four textures by rendering the model once per texture. Doing that here meant four
> passes over identical geometry, which fight for the same depth values - flickering without a depth
> bias, and showing seams along every box silhouette with one.
>
> <p>{@link VillagerSkinComposer} flattens the four into a single image instead, so this is one
> ordinary render pass with one ordinary texture. There is nothing left to fight, and the model is
> rendered a quarter as often.
>
> <h2>Why this still cannot be the renderer's own texture</h2>
> {@code RenderVillager.getEntityTexture} returns {@code profession.getSkin()}, which holds one
> texture per profession - and a 1.12.2 profession covers up to four 1.14 outfits, so it cannot tell
> a fisherman from a fletcher. It also knows nothing of biome or rank. Overriding the method means
> replacing the renderer, which would discard MoBends, iChunUtil and Classy Hats.
>
> <p>So the composed texture is drawn as a layer, and {@link VanillaSkinSuppressor} stops the
> renderer drawing its own underneath.

### `MerchantOverlay`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/MerchantOverlay.java`

> Draws a villager's level and experience above the vanilla trade screen.
>
> <h2>Why an overlay rather than a custom screen</h2>
> 1.14 shows the level as part of a redesigned merchant screen. Rebuilding that here would mean a
> custom {@code Container} and {@code GuiScreen}, and opening ours instead of vanilla's - which is
> the one part of this feature with real compatibility cost. FermiumMixins patches
> {@code ContainerMerchant} (its {@code ContainerMerchant_DropsMixin}), and any mod that opens or
> decorates a merchant screen expects the vanilla classes. Replacing them means their work silently
> stops applying to villagers.
>
> <p>Drawing on top of the vanilla screen avoids all of it. Vanilla's container and screen stay
> exactly as they are, every other mod's patches and hooks keep working, and this mod contributes
> pixels and nothing else. The cost is that the level display sits outside the window rather than
> being integrated into it, and that trades cannot be visually locked behind a level - a container
> change would be needed for that, and it is not worth the conflict surface.
>
> <p>The overlay is drawn <em>above</em> the window rather than inside it. The area inside is shared
> with vanilla's widgets and with anything another mod chooses to draw; the strip above is not.

### `ModelPillager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/ModelPillager.java`

> 1.14's {@code PillagerModel}: the illager, arms always free, with 1.14's two crossbow poses -
> held up to the eye, and drawn back while loading.

### `ModOutfits`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/ModOutfits.java`

> {@code display.modOutfits}: which 1.14 outfit another mod's villagers wear.
>
> <p>Another mod's profession comes with a texture of its own, a whole 1.12.2-style villager, and
> there is no telling which part of it is the clothes. So by default such villagers keep it, with
> 1.14's rank badge drawn on. A pack that would rather see them in 1.14's clothes names the closest
> outfit here, by profession or by a single career:
> <pre>
>   somemod:chef=butcher            every career of the profession somemod:chef
>   minecraft:farmer/beekeeper=farmer   one career, here one a mod added to a vanilla profession
> </pre>
> A mapped villager is dressed exactly as a vanilla one: biome clothing, the outfit, its hat and the
> badge. {@code none} gives the biome clothing alone.

### `SeamlessItemModel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SeamlessItemModel.java`

> A generated item model without seams.
>
> <p>1.12.2 builds a generated item's edges as one strip per pixel that only meet edge to edge, so held close to the
> camera the background shows through between them. Modern versions draw those edges closed. Every edge strip here is
> pushed out by {@link #EPS} in its own plane so neighbors overlap; front and back faces and every UV are unchanged.
> The models the item's overrides pick (a crossbow's pulling and loaded states) are wrapped the same way.</p>

### `SleepCache`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SleepCache.java`

> Which villagers the client believes are asleep, and in which bed.
>
> <p>The bed is worth keeping alongside the flag rather than working out from where the villager is
> standing: the renderer needs the bed's facing to lay the villager along it rather than across it,
> and a villager's own rotation says nothing about which way the bed points.

### `SleepPoseClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SleepPoseClient.java`

> The client's half of {@link SleepPose}.
>
> <p>What a punch can hit is worked out on the client from the client's own copy of the villager,
> and entity sizes are never sent over the network. So the server shrinking a sleeper changes
> nothing about where a player can hit it; the client has to shrink its copy too, from what
> {@link SleepCache} has been told.

### `SleepRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SleepRenderer.java`

> Draws a sleeping villager lying in its bed.
>
> <h2>Why this is a transform and not a pose</h2>
> 1.14 gives every living entity a sleeping pose and a renderer that reads it. 1.12.2 has nothing of
> the kind - the only thing in the game that lies down is the player, and that is written into the
> player renderer specifically. Rather than replace the villager renderer wholesale, which would
> fight every mod that decorates it, the model is simply tipped over before vanilla draws it.
>
> <p>Rotating about the villager's own position is what the two translations are for: GL transforms
> compose, and rotating first would swing the villager around the world origin rather than turning
> it on the spot. Translate to it, turn it, translate back, and vanilla's own drawing follows.

### `SlotLayout`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SlotLayout.java`

> Moves an existing container's slots to 1.14's merchant layout, client-side.
>
> <h2>Why move slots instead of building a new container</h2>
> 1.14's merchant screen puts the player inventory 100 pixels further right than 1.12.2's, to make
> room for the trade list down the left. The obvious way to get that is a custom {@code Container}
> with the new coordinates - but that would mean replacing {@code ContainerMerchant}, which is
> exactly the class FermiumMixins patches, and would take this mod's screen out of reach of every
> other mod that hooks the vanilla merchant container.
>
> <p>Slot coordinates are only ever used client-side, for drawing and for hit-testing the mouse.
> The server never reads them. So the entire layout change can be made on the client's copy of the
> container, leaving vanilla's class - and every patch applied to it - completely untouched.
>
> <h2>The final-field problem</h2>
> {@link Slot#xPos} and {@link Slot#yPos} are {@code public final int}. Reflection can write a final
> instance field, but only after clearing the {@code FINAL} bit from the field's modifiers, which is
> what {@link #unfinalise} does. This works on Java 8, which is the only thing 1.12.2 runs on.
>
> <p>If any of that fails the layout is left alone and {@link #isAvailable()} reports false, which
> makes the caller fall back to the vanilla screen rather than draw a 1.14 layout over 1.12.2 slot
> positions - which would look correct but put the click targets in the wrong place.

### `TileEntityBellRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/TileEntityBellRenderer.java`

> Draws the bell body, and swings it when rung.
>
> <h2>Why the body is not in the block model</h2>
> It was, as static geometry, because a block model is simpler than a renderer and the bell had
> nothing to animate. Making it swing changes that: a block model cannot move, so the body has to be
> drawn in code. It is removed from the model at the same time, or it would appear twice - once
> hanging still and once swinging through it.
>
> <h2>The model and the swing</h2>
> Both taken from 1.14's {@code BellModel} and its renderer rather than approximated: a 6x7x6 body
> and an 8x2x8 lip on a 32x32 sheet, and a swing of
> {@code sin(t / PI) / (4 + t / 3)} - a sine that decays as the bell settles, applied about the axis
> across the direction it was struck from.

### `TileEntityLecternRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/TileEntityLecternRenderer.java`

> The book lying open on a lectern.
>
> <p>Drawn rather than modelled because it is not always there: a block model would need a second
> variant for every facing, and would still be a flat approximation of an open book. Vanilla already
> ships the model - it is the one that floats above an enchanting table - and its texture, so this is
> the geometry 1.14 uses, placed the way 1.14 places it.

### `Translate`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/Translate.java`

> Localised strings with a built-in English fallback.
>
> <h2>Why this exists</h2>
> {@link I18n#format} returns the key unchanged when it cannot resolve it, which is how untranslated
> text ends up rendered as {@code gui.retrofuturevillageandpillage.level.3} on screen. That happened for three
> releases even though the lang file was present, correctly named and at the right path in the
> built jar.
>
> <p>Rather than leave the interface showing raw keys, every lookup falls back to a hardcoded
> English string when the key does not resolve. Translations still work wherever the lang file loads
> normally - this only takes over when it does not.
>
> <p>The cause was a missing {@code pack.mcmeta}, and is fixed; see
> {@link com.canoestudio.retrofuturevillageandpillage.block.Names} for the chain. This is kept as a safety net
> rather than removed, since a pack can break resource loading in other ways.

### `VanillaSkinSuppressor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VanillaSkinSuppressor.java`

> Stops the vanilla villager texture being drawn underneath the 1.14 one.
>
> <h2>Why it was being drawn at all</h2>
> The 1.14 appearance is added as a render layer, because overriding
> {@code RenderVillager.getEntityTexture} would mean replacing the renderer and discarding MoBends,
> iChunUtil and Classy Hats along with it. A layer draws <em>in addition to</em> the renderer's own
> pass, so the old texture was still being rendered - covered up, but competing for the same depth
> values the whole time. That competition is what produced the flicker, and the depth bias used to
> settle it is what produced the seams.
>
> <p>Covering it up was treating the symptom. Removing it is the fix.
>
> <h2>How</h2>
> The renderer asks the profession which texture to use, and the profession simply holds a
> {@code ResourceLocation} in a field. Pointing that at a fully transparent image means the
> renderer's pass draws nothing: entity rendering runs with alpha testing on, so transparent
> fragments are discarded before they reach the depth buffer. Nothing is written, so nothing can be
> fought over, and the composed texture is the only thing drawn.
>
> <h2>Other mods' professions</h2>
> Only the six vanilla professions are blanked for good. Another mod's is blanked only while the
> renderer this mod's layer sits on is drawing it - see {@link #blankWhileDrawing} - because a mod
> may draw its villagers with a renderer of its own, and there a blank texture would mean an
> invisible villager.
>
> <p>The zombie texture is untouched. Curing and zombie villager rendering go through
> {@code getZombieSkin}, which this mod has no replacement for.

### `VillageOutlineRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillageOutlineRenderer.java`

> Draws the beds of a village, and a box around the lot.
>
> <p>Green for a bed somebody has claimed, red for one going spare, and a white box containing them
> all. The colours are the useful part: a village full of red is a village of villagers who cannot
> get to their beds, and that looks identical to a working village until somebody draws it.
>
> <p>Shown for a fixed time and then forgotten. Nothing about it refreshes - it is a photograph
> rather than a display - so the command is worth running again after changing anything.

### `VillagerArms`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerArms.java`

> Mirrors the villager's left arm, as 1.14's model does.
>
> <p>The folded arms are three boxes: right arm, left arm, and the forearms across the front. Both
> arms read the same patch of the texture. 1.14 draws the left one mirrored, so whatever is on the
> outside of one sleeve is on the outside of the other; 1.12.2's model does not, and an outfit drawn
> for 1.14 shows its left sleeve inside out - the detail meant for the outer side facing the body.
>
> <p>The box is swapped for 1.14's in the model the renderer already uses, which keeps any other
> mod's wrapping of the renderer intact. Only the plain villager model, recognised by its three arm
> boxes in 1.12.2's places, is changed.

### `VillagerHat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerHat.java`

> The two boxes 1.14 added to the villager's head, which the 1.12.2 model does not have.
>
> <h2>Why villagers were bareheaded</h2>
> 1.14's textures draw every hat - the farmer's straw hat, the librarian's cap, the snowy and desert
> head wraps - on a second, slightly larger head box at texture offset 32,0, and wide brims on a flat
> 16x16 sheet at 30,47. The 1.12.2 {@link ModelVillager} has neither box, so those pixels were in the
> composed texture all along with nothing to draw them on.
>
> <p>The boxes are 1.14's {@code VillagerModel} ones, exactly: the hat on the head, the brim on the hat,
> laid flat. They follow the head through the model's own pose, so nodding and head-shaking carry the
> hat with them.

### `VillagerLevelCache`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerLevelCache.java`

> What the client knows about nearby villagers' levels, so their badges can be drawn.
>
> <h2>Why a cache rather than entity data</h2>
> The level lives in the villager's Forge data on the server, which is never sent to clients. The
> usual way to publish something like this is a {@code DataParameter}, but those have to be declared
> in the entity class's constructor and {@link EntityVillager} is not ours to change - registering
> one from outside would desync every client that does not have the mod. So the server sends the
> value directly and it is kept here, keyed by entity id.
>
> <p>Populated when a player starts tracking a villager and refreshed when one levels up. Villagers
> level rarely, so entries are written far less often than they are read.
>
> <h2>Lifetime</h2>
> Instances exist only to receive the world-unload event; all state is static.
> Cleared when the client leaves a world. Entity ids are only unique within a session, so carrying
> them across would eventually paint a badge on whatever entity inherited the id. Individual entries
> are not removed when a villager goes out of range: the id stays valid for the session, and a stale
> entry costs two ints rather than a wrong badge - the next update corrects it if the level changed
> while out of sight.

### `VillagerSkin`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerSkin.java`

> Picks which 1.14 textures make up a villager's appearance.
>
> <h2>How 1.14 builds a villager</h2>
> Four textures stacked, not one: a plain body, a biome outfit, a profession outfit, and the rank
> badge. 1.12.2 has a single flat texture per profession, which is why villagers still looked old
> once the badge alone was ported.
>
> <h2>Profession versus career</h2>
> 1.12.2 splits the same idea across two levels - six professions, each with careers underneath -
> and it is the <em>career</em> that lines up with a 1.14 profession. A 1.12.2 "farmer" profession
> covers farmer, fisherman, shepherd and fletcher, which are four separate looks in 1.14. So the
> mapping is keyed on career name rather than profession, which is also why the vanilla renderer
> could never do this on its own: it picks its texture per profession.
>
> <p>Career names are read from the registry rather than assumed by index, so a career another mod
> inserted cannot shift everything after it onto the wrong outfit.
>
> <h2>Unrecognised villagers keep their own look</h2>
> A career with no 1.14 counterpart - anything another mod registered - returns null and is left
> entirely alone. Ice and Fire registers its own villagers, and dressing them in a vanilla outfit
> because they happen to sit under a vanilla profession would be worse than leaving them be.

### `VillagerSkinComposer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerSkinComposer.java`

> Flattens 1.14's stacked villager textures into a single one.
>
> <h2>Why not just draw them in order</h2>
> The obvious way to reproduce a stack of textures is to render the model once per texture, which is
> what 1.14 does and what this mod did first. On identical geometry that means several passes
> competing for the same depth values, and every remedy for it has its own cost: without a depth
> bias the passes flicker, and with one the bias leaks along box silhouettes as visible seams.
>
> <p>None of that is necessary. The textures are stacked the same way for every villager sharing a
> biome, profession and rank, so the stacking can be done once - on the image rather than on the
> screen. Compositing produces one ordinary texture and one ordinary render pass, which is not a
> special case at all and cannot fight with anything.
>
> <p>It is also cheaper. Four passes over the model became one, for every villager, every frame.
>
> <h2>Caching</h2>
> Keyed on the combination that produced it, so villagers sharing a look share a texture. The
> theoretical maximum is seven biomes times fourteen professions times five ranks, and a real world
> uses a handful. Each is a 64x64 image, so even the pathological case is a few megabytes.

无类级注释：`EffectIcons`、`MapLockTooltip`、`ModelRavager`、`RenderPillager`、`RenderRavager`

## com.canoestudio.retrofuturevillageandpillage.compat

### `ConvertedVillagers`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/ConvertedVillagers.java`

> Keeps a villager ordinary on its way through zombification and back.
>
> <h2>Why</h2>
> Curing is something players do on purpose, over and over, for the discount. In a pack that turns
> random mobs into something worse, every zombification is then a fresh roll: one in a few hundred
> comes back an Infernal Mobs elite that explodes, a Scaling Health blight or a Champion, standing
> in the middle of the player's base. And Dregora's EagleMixins rolls every librarian that appears
> for a one-in-ten chance of becoming a Sussyberian or Mentalberian, which refuse to trade at all -
> a cured librarian appears as a brand new entity, so it is rolled again on every cure.
>
> <p>None of those mods has an API for "leave this one alone", but each one marks a mob it has
> already dealt with, and a mob that looks dealt with is skipped:
> <ul>
>   <li><b>Infernal Mobs</b> - RLTweaker patches its spawn roll to skip any mob carrying
>       {@code InfernalMobsInitialized}. Without RLTweaker there is no such check, so an elite made
>       anyway is taken apart again before anything has ticked; see {@link #undoInfernal}.</li>
>   <li><b>Scaling Health</b> - processes a mob once, on its first update, and records that by
>       setting {@code scalinghealth:difficulty}. Set beforehand, there is no bonus health and no
>       blight roll.</li>
>   <li><b>Champions</b> - rolls a rank only for a mob that has none. Given Champions' own empty
>       rank first, it never rolls.</li>
>   <li><b>EagleMixins</b> - rolls a librarian only once, and records it as {@code BerianCheck}.</li>
> </ul>
> All of these are written before the other mods see the mob: the callers run at the highest
> priority of {@link EntityJoinWorldEvent}, and all four mods act at normal priority or later.

### `FutureMc`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/FutureMc.java`

> Living alongside Future MC, which back-ports twelve of the same blocks.
>
> <h2>The problem</h2>
> Both mods add a barrel, a smoker, a loom and so on, under the same names and with 1.14's own
> recipes. Installed together that is two of everything in the item list, two recipes fighting over
> each crafting grid - only one of which can win - and villagers that walk past a Future MC barrel
> because it is not the barrel this mod knows.
>
> <h2>What this does about it</h2>
> <ul>
> <li><b>Both sets employ villagers.</b> Future MC's blocks are added to the workstation mapping
> beside this mod's own, so a fisherman takes either barrel.</li>
> <li><b>One of each pair is hidden.</b> The hidden block keeps existing, so anything already placed
> in a world carries on working and still drops itself. It loses its crafting recipe, its place in
> the creative menu and its entry in JEI, and villages stop being built with it.</li>
> </ul>
>
> <h2>Nothing here needs Future MC</h2>
> Every block is looked up by name. Without Future MC - or with one of its blocks turned off in its
> own config - the lookup comes back empty and that pair is simply not a pair.
>
> <h2>The smithing table</h2>
> Follows the same setting as the rest. It used to be Future MC's always, while this mod's was
> decorative. Now this mod's does the netherite upgrade too, and reads Future MC's own smithing
> recipes as one of its sources (see {@code SmithingUpgrades}), so keeping it loses nothing and adds
> every other netherite mod's gear. When it is the one kept, Future MC's JEI smithing page is hidden
> as well, since its table can no longer be crafted.
>
> <h2>Backport Core</h2>
> The hiding itself - creative menu, recipes, smelting, the visible twin for builders - is Backport
> Core's {@link DuplicateBlocks}; this class tells it this mod's pairs and how
> {@code compat.futureMcDuplicates} is set, and keeps the methods the rest of this mod calls.

### `FutureMcFletchingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/FutureMcFletchingTable.java`

> Future MC's fletching table has no screen, as vanilla's. With both mods installed, right-clicking it opens this
> mod's fletching table (both tabs), so the table works whichever of the two a pack keeps.

### `JeiFletching`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/JeiFletching.java`

> JEI pages for the stonecutter and both fletching table tabs: Saw and Arrows.
>
> <p>Vanilla JEI on 1.14+ shows stonecutting; the fletching table's two tabs are this mod's own and get one page each.

### `JeiPlugin`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/JeiPlugin.java`

> Keeps the hidden half of each duplicated workstation out of JEI's item list, and lists the
> smithing table's netherite upgrades.
>
> <p>JEI finds this class by its annotation and is the only thing that ever loads it, so without
> JEI none of the types named here are looked for. They are compiled against stand-ins that are
> left out of the jar - see the note in build.gradle.
>
> @see FutureMc

### `JeiSmithing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/JeiSmithing.java`

> The smithing table's netherite upgrades in JEI, laid out as the table's own slot row.
>
> <p>Only shown when this mod's table is the one in use. When it replaces Future MC's, Future MC's
> own smithing page is hidden - see {@link JeiPlugin}.

### `JeiTradeLists`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/JeiTradeLists.java`

> Shows JEI Villagers the trades villagers actually sell.
>
> <h2>The problem</h2>
> JEI Villagers lists a career's trades by reading the trade list the career registered with Forge,
> once, while JEI starts. Villagers here sell from {@link ModernTrades} instead, so it listed
> 1.12.2's trades - including enchanted books priced the old way - for villagers that will never
> offer them.
>
> <h2>The fix</h2>
> For the length of JEI's startup only, each career that has a 1.14 table gets that table in place
> of its registered one; the moment JEI is done, the registered lists go back. JEI's startup happens
> on the client as the game finishes loading, before any world - so no villager anywhere is building
> trades while the swap is in place, and villagers still on 1.12.2's trades keep unlocking exactly
> what they always would.
>
> <p>Only with {@code trades.table = MODERN}, and only when JEI Villagers is installed.

### `LittleMaidCompat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/LittleMaidCompat.java`

> Lets LittleMaidReengaged's maids use the crossbow as their archer weapon.
>
> <p>A maid becomes an archer, and picks her weapon, through her mode triggers: an item counts when it is
> an {@code ItemBow} or is listed as a trigger for the archer's {@code "Archer:Bow"} selector. Each new maid
> starts from a copy of the default triggers, and a saved maid's own changes are put back on top of that
> copy, so adding the crossbow to the defaults at load complete reaches every maid. A pack can still turn it
> off for a maid, or with a "-" entry in LittleMaidReengaged's trigger config. Reflection only: nothing here
> loads when LittleMaidReengaged is absent.
>
> <p>Firing needs one more thing, in {@code ItemCrossbow}: a maid draws and releases on her own timer, so a
> fake player's release loads the crossbow at any draw, and her next use fires it.

### `TradeStagesCompat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/TradeStagesCompat.java`

> Lets TradeStages Legacy's rules see this mod's trades.
>
> <h2>What was missing</h2>
> TradeStages Legacy locks trades behind game stages by matching a rule's profession, career and trade
> level against labels it stores on each trade. It writes those labels while vanilla's
> {@code populateBuyingList} runs. This mod builds its villagers' trades itself (1.14's tables, levels
> unlocked by experience), so vanilla never runs for them and the labels were never written. Rules
> that only name an item still worked, but every rule naming a career or a level matched nothing.
>
> <p>This writes the same labels onto this mod's trades: the Forge profession's registry name, the
> career's name, and the level each trade unlocked at, which this mod already records. The labels go
> on before the trading screen opens and again whenever a level unlocks, so a villager from an older
> world gets them the first time somebody trades with it.
>
> <p>Through reflection, so this mod neither needs nor ships any of TradeStages Legacy's code. Its
> labels are methods its own mixin adds to every {@code MerchantRecipe}; when it is not installed
> none of this runs.

### `VillageNamesCompat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/VillageNamesCompat.java`

> Keeps Village Names from giving this mod's villagers 1.12.2 jobs and trades.
>
> <h2>What it did</h2>
> Every time a villager joins the world (spawning, and every chunk load after), Village Names checks
> its trade list and, if the list is empty, runs vanilla's {@code populateBuyingList}. In 1.14 a villager
> without a job has no trades, so this mod keeps those lists empty on purpose. Vanilla's method then
> gave such a villager a random 1.12.2 career (when it had none) and that career's trades: a jobless
> villager selling arrows, or a nitwit selling beef, and one that could look employed to everything
> after it.
>
> <p>So for a villager this mod keeps out of work, its career, level and empty list are noted before any
> other mod sees it join, and put back after every other mod has. Villagers with jobs are left alone:
> their lists are not empty, so Village Names does not touch them, and their trades are this mod's.
> Only active when Village Names is installed.
>
> <h2>Its "Modern Villager Trades"</h2>
> Village Names also rewrites a vanilla villager's trade list into its own take on 1.14's, one career level at a
> time: on every villager update (and every right-click), when the level stored in its own
> {@code ModularSkin} capability is below the villager's career level, it raises that stored level by one and
> matches, inserts and erases entries by position. Run over this mod's 1.14 lists it duplicated trades or erased
> them all, and a villager with an empty list ignores a right-click: no trade window. This mod already gives
> villagers 1.14's trades, so before Village Names looks, its stored level is raised to the career level, which
> tells it the trades are already modern. Its names, skins and everything else keep working.

### `VillagerAccess`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/VillagerAccess.java`

> Reflective access to the parts of {@link EntityVillager} that vanilla keeps private.
>
> <p>1.12.2 exposes almost nothing about a villager's trading state. {@code buyingList},
> {@code careerLevel}, {@code careerId} and {@code timeUntilReset} are all private with no
> accessors, so any mod that wants to reason about restocking has to either coremod the class
> or reach in reflectively. Reflection is the quieter of the two: it reads and writes the same
> fields vanilla does without changing the bytecode other mods are patching.
>
> <p>Every lookup is resolved once during {@link #init()} and cached. If a lookup fails - a
> coremod renamed a field, a future Forge build moved something - the field stays null and
> {@link #isAvailable()} reports false, which makes the whole mod stand down rather than throw
> once per villager per tick. Failing silent-but-disabled is the right call here because the
> mod is an enhancement: a pack that loads without restocking is a pack that still works.

## com.canoestudio.retrofuturevillageandpillage.crossbow

### `CrossbowAdvancements`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/CrossbowAdvancements.java`

> 1.14's four crossbow advancements. They are this mod's own, so 1.14's {@code shot_crossbow} and
> {@code killed_by_crossbow} triggers are kept here instead: each advancement has one impossible
> criterion, granted from code.
>
> <ul>
>   <li><b>Ol' Betsy</b> - fire a crossbow.</li>
>   <li><b>Who's the Pillager Now?</b> - kill a pillager with one.</li>
>   <li><b>Two Birds, One Arrow</b> - kill two phantoms with one shot. 1.12.2 has no phantom, so
>       this needs a mod that adds one (anything registered as {@code phantom}).</li>
>   <li><b>Arbalistic</b> - kill five different kinds of mob with one shot.</li>
> </ul>
>
> <p>"One shot" is everything one pull of the trigger let go - all three arrows of a Multishot,
> however many each pierces, and a rocket's blast. Each projectile carries the number of the shot it
> belongs to.

### `CrossbowCondition`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/CrossbowCondition.java`

> {@code retrofuturevillageandpillage:crossbow}: true when this mod adds the crossbow. Its recipe and the four
> crossbow advancements carry it, so they are only loaded alongside the item.
>
> <p>Named in {@code _factories.json} files rather than registered from code: Forge clears every
> condition before it loads recipes, and again before advancements, and reads back only those named
> in that folder's own factory file - so it is named in both.

### `CrossbowContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/CrossbowContent.java`

> The player's crossbow: the item, its three enchantments and the projectiles it fires.
>
> <h2>Stepping aside</h2>
> Future MC and Crossbows Backport each add a crossbow of their own. With either installed this one
> is not registered at all (unless {@code compat.crossbow} says otherwise), so a pack never has two:
> everything here is then null, and pillagers, outposts and fletchers use theirs. The recipe and the
> advancements carry a {@link CrossbowCondition} so they go with it.

### `CrossbowEnchantment`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/CrossbowEnchantment.java`

> Quick Charge, Multishot and Piercing. What each does is in {@link ItemCrossbow}; this is only their
> place on the enchanting table: rarity, levels, and an enchanting cost of {@code base + perLevel *
> (level - 1)} up to 50. Multishot and Piercing cannot go on the same crossbow.

### `EntityCrossbowFirework`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/EntityCrossbowFirework.java`

> A firework rocket fired from a crossbow: 1.14's rocket "shot at an angle".
>
> <p>1.12.2's rocket can only rise, speeding up as it goes, and passes through anything in its way;
> so this is a rocket of its own. It flies straight at the speed it was shot, with no gravity, for a
> normal rocket's lifetime, and goes off when it hits something or its time is up. The blast is
> vanilla's: 5 damage plus 2 for each firework star, falling off over five blocks, to everything in
> line of sight - the shooter included - and credited to the shooter.

### `ItemCrossbow`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/ItemCrossbow.java`

> 1.14's crossbow, with current Java's durability.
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

### `Piercing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/Piercing.java`

> The Piercing enchantment, for an arrow: it goes through as many targets as its level and hits the
> one after. 1.12.2's arrow stops at the first thing it hurts, so this mod's arrow subclasses hand
> their hits here first.
>
> <p>A target is only ever hit once by one arrow. That matters twice over: the arrow is still inside
> the target it just went through on the next tick, and an arrow that bounced off armour would
> otherwise come back for a second go.

### `ShieldPass`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/ShieldPass.java`

> 1.14's {@code LivingEntity.isDamageSourceBlocked}: a shield never stops a piercing arrow. 1.12.2 decides that inside
> {@code attackEntityFrom}, from how long the shield has been up, so for the one hit the target's shield counts as
> only just raised (under the five ticks blocking needs) and is put back as it was straight after.

无类级注释：`EntityCrossbowArrow`、`EntityCrossbowSpectralArrow`

## com.canoestudio.retrofuturevillageandpillage.data

### `VillagerTradeData`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/data/VillagerTradeData.java`

> The per-villager bookkeeping 1.14 keeps on {@code VillagerEntity} and 1.12.2 has nowhere to put.
>
> <p>1.14 stores {@code LastRestock}, {@code RestocksToday} and {@code Xp} as fields written
> straight into the entity's NBT, and keeps {@code demand} on each {@code MerchantOffer}. We cannot
> add fields to {@link EntityVillager} or to {@code MerchantRecipe}, so all of it lives in the
> entity's Forge data compound - the tag Forge already persists under {@code ForgeData} for every
> entity, saved and loaded automatically with no capability to register and no serializer to write.
>
> <p>Using ForgeData rather than a capability is a deliberate choice. A capability is the more
> idiomatic home for this, but it means registering a type, a provider and a storage implementation,
> and attaching it to an entity class that thirty other mods in a large pack already touch.
> ForgeData has none of that surface: it is a plain compound tag, nested under this mod's own key,
> that no other mod has a reason to read. When the XP bar needs this data client-side it will be
> sent in a packet of our own; nothing here has to change for that.
>
> <p>Layout:
> <pre>
> ForgeData/retrofuturevillageandpillage/
>   LastRestock   long   game time of last restock
>   RestocksToday int    daily allowance spent
>   LastDayCheck  long   world time at last day-rollover check
>   Xp            int    trading experience, drives level
>   AppliedLevel  int    the level actually in effect; lags Xp until the screen closes
>   LevelUpAt     long   game time a pending level-up lands, absent when none is due
>   Trades/&lt;key&gt;/  per-trade state, keyed by TradeKey
>     Base        int    the trade's original buy-stack count, before any price adjustment
>     Demand      int    1.14's demand value
>     Uses        int    last observed toolUses, for detecting completed trades
> </pre>

### `VillagerTypes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/data/VillagerTypes.java`

> A villager's type: which of 1.14's seven biome outfits it wears, for life.
>
> <h2>Fixed, not read from where it stands</h2>
> 1.14 gives a villager its type when it spawns, from the biome it spawns in, and keeps it: a desert
> villager led into a taiga is still a desert villager. This mod first read the biome under the
> villager every frame instead, so a villager changed clothes as it walked across a biome border.
>
> <p>The type is stored with the rest of this mod's villager data the first time a villager enters
> the world - spawned, generated with a village, or loaded from an older save, which takes the biome
> it stands in then. The client learns it alongside the career; see {@code PacketVillagerLevel}.
>
> <h2>Babies</h2>
> 1.14's rule: half the time the biome the baby is born in, otherwise one parent's type, each parent
> equally likely.
>
> <h2>Zombies</h2>
> Nothing to do. A zombified villager carries this mod's data across and back again (see
> {@code Zombification}), so a cured villager wears what it wore before. One that was only ever a
> zombie takes the biome it is cured in.

## com.canoestudio.retrofuturevillageandpillage.flora

### `BlockFloraFlower`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/BlockFloraFlower.java`

> A one-block-tall flower: the cornflower and the lily of the valley, and the base of the wither rose.
>
> <h2>Why not {@code BlockFlower}</h2>
> 1.12.2's {@code BlockFlower} is two blocks, yellow and red, that carry every flower as a metadata
> value of one enum - and that enum is a fixed list of nine. There is no slot in it for a tenth
> flower, so these are plain {@link BlockBush}es that behave as 1.12.2's flowers do: they stand on
> grass, dirt and farmland, break when the block beneath them goes, are knocked off by water, and
> sit at a small random offset within their block so a meadow of them does not look gridded.
>
> <p>The shape is 1.14's: six pixels wide and ten tall, centered, moved by that same offset.
>
> <h2>What else treats them as flowers</h2>
> Biomes plant them from bone meal through Forge's {@code Biome.addFlower} (see
> {@link FloraWorldGen}), flower pots take them through {@link BlockFloraPot}, mooshrooms and the
> stew recipe through {@link StewEffects}, and composters at 1.14's 65%.

### `BlockFloraPot`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/BlockFloraPot.java`

> A flower pot holding one of this package's flowers.
>
> <h2>Why a block per flower</h2>
> 1.12.2's flower pot keeps its plant in a tile entity, but it only knows how to draw the plants in
> its own hard-coded list, and nothing outside the class can add to that list. 1.14 solved the
> same problem by making every potted plant a block of its own - {@code potted_cornflower} and so on
> - and that is what this does too, with 1.14's names. A pot is turned into one of these when a
> player puts the flower in (see {@link FlowerPots}) and back into an ordinary empty pot when they
> take it out.
>
> <h2>Behavior</h2>
> 1.14's: right-click a full pot with anything that is not itself a pottable plant and the flower
> comes out, into the empty hand or the inventory or, failing both, onto the ground. Broken, it
> drops the pot and the flower. It needs a solid top under it, as 1.12.2's pot does. A wither rose
> in a pot does not wither anything.

### `BlockWitherRose`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/BlockWitherRose.java`

> The wither rose: a black flower that withers whatever walks through it.
>
> <h2>Contact</h2>
> Any living thing standing in the block gets Wither for two seconds (1.14's 40 ticks), renewed for
> as long as it stays - so it takes damage while inside and for a moment after leaving, as the wiki
> describes. Not on Peaceful, and not to the three mobs the wiki names as immune - the Wither,
> wither skeletons and the ender dragon - nor to anything else that refuses the effect, nor to a
> creative or spectator player, who is invulnerable to it as in 1.14.
>
> <h2>Where it can stand</h2>
> Wherever other flowers can, and also on netherrack and soul sand, which is where it is most often
> planted - the Wither is usually fought in the Nether or near one.
>
> <h2>Where it comes from</h2>
> It does not generate. A mob the Wither kills leaves one where it died (see {@link WitherRoses}),
> and it does not grow from bone meal. Smoke drifts up from its stem.

### `DyeInteractions`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/DyeInteractions.java`

> The two dye-related clicks 1.12.2 hard-codes to its own items.
>
> <h2>Wolf collars</h2>
> A tamed wolf's {@code processInteract} recolors its collar only for {@code Items.DYE}; anything
> else in its owner's hand makes it sit or stand. So the new dyes are caught first: an owner using a
> dye of a different color recolors the collar and spends the dye (not in creative), exactly as with
> 1.12.2's dyes. The same color falls through to the wolf, which sits, as it does for vanilla dye.
>
> <h2>Washing leather horse armor</h2>
> A cauldron with water in it takes the dye out of leather armor and lowers the water a level. 1.12.2
> does that only for {@code ItemArmor} made of leather; this does the same for leather horse armor,
> as 1.14's cauldron does.

### `FloraContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraContent.java`

> Registers stream F's content: 1.14's three new flowers, the four dyes that stopped being other
> things, suspicious stew, leather horse armor and the Globe banner pattern.
>
> <h2>What lives where</h2>
> Blocks and items are created here and nowhere else, so everything else in this package can treat
> a null field as "this is switched off" - which is what {@code flora.enabled} does: with it off
> none of the registration methods below registers anything, every field stays null, and the
> handlers that read them (mooshrooms, sign dyeing, wither roses, worldgen) each check
> {@link #enabled()} before touching a field.
>
> <h2>The dyes</h2>
> 1.14 split white, black, brown and blue dye off from bone meal, ink sacs, cocoa beans and lapis
> lazuli, which in 1.12.2 <em>are</em> those dyes. This mod adds the four dyes as items of their own
> and leaves the old four exactly as they were - bone meal still grows things, an ink sac is still
> black dye to every 1.12.2 recipe - so nothing that worked before stops working.
>
> <p>The new dyes join the ore dictionary under {@code dyeWhite}, {@code dyeBlack}, {@code dyeBrown}
> and {@code dyeBlue}, and under {@code dye}. Forge has already rewritten every vanilla shaped and
> shapeless recipe that took a dye to take the ore dictionary name instead, and most mods write
> theirs that way too, so that one line is what makes stained glass, wool, terracotta, concrete
> powder, beds and other mods' recipes accept them. The handful of vanilla recipes that look for
> {@code Items.DYE} by hand - leather armor dyeing, firework stars, banner patterns - are covered
> by {@link ModernDyeRecipe}.
>
> <h2>Registry names</h2>
> 1.14's own, under this mod's domain: {@code retrofuturevillageandpillage:cornflower},
> {@code retrofuturevillageandpillage:white_dye}, {@code retrofuturevillageandpillage:suspicious_stew} and so on. Changing
> any of them deletes the item from every world that has it.

### `FloraFutureMc`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraFutureMc.java`

> Living alongside Future MC, which adds the same three flowers, the same four dyes and suspicious
> stew.
>
> <p>Follows {@code compat.futureMcDuplicates}, the setting that already decides between the two
> mods' workstations:
> <ul>
> <li><b>KEEP_OURS</b> (the default): Future MC's copies leave the creative menu and JEI, and lose
> their crafting recipes. Each gains a one-for-one recipe into this mod's copy, so a Future MC
> flower picked in the wild, or a dye already in a chest, is never stranded. Future MC's flowers
> still generate - its worldgen has no switch this mod can reach - and they work anywhere ours
> do as stew ingredients and mooshroom food.</li>
> <li><b>KEEP_FUTURE_MC</b>: the reverse. This mod's flowers, dyes and stew leave the menus, their
> recipes are not registered, its flowers stop generating and bone meal stops growing them, and
> each gains a recipe into Future MC's copy. Brown mooshrooms, leather horse armor, the Globe
> pattern and sign dyeing stay, since Future MC has none of them; a brown mooshroom's stew is
> still this mod's.</li>
> <li><b>SHOW_BOTH</b>: nothing is hidden.</li>
> </ul>
> Without Future MC none of this does anything. Its items are found by name - {@code futuremc:dye}
> meta 0 to 3 is white, blue, brown and black - so this needs nothing from it at compile time.

### `FloraRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraRecipes.java`

> Stream F's crafting recipes, registered in code rather than as JSON so that they disappear with
> {@code flora.enabled} and so the stew recipes can carry each flower's effect in their output.
>
> <h2>The dyes</h2>
> 1.14's eight one-item recipes: bone meal or a lily of the valley to white dye, an ink sac or a
> wither rose to black, cocoa beans to brown, lapis lazuli or a cornflower to blue. Each gives one
> dye. They ask for the exact item, not its ore dictionary name - {@code dyeWhite} includes white
> dye itself, and a recipe turning white dye into white dye is a loop JEI would list forever.
>
> <p>Nothing turns the new dyes back into bone meal or the others, as in 1.14.
>
> <h2>Dark prismarine</h2>
> 1.15 (1.15-pre1) made it eight prismarine shards around black dye, and current Java still does; the ink sac
> no longer goes in directly. Vanilla's own recipe is edited in place, its ink sac slot becoming black dye, so
> it keeps its name and the advancement that unlocks it. An ink sac is one craft from black dye, and a wither
> rose's dye works too.
>
> <h2>Suspicious stew</h2>
> One shapeless recipe per flower - bowl, red mushroom, brown mushroom and the flower - each with
> that flower's stew as its output, so JEI shows every one and which effect it gives. 1.14 does this
> with a single special recipe that hides the effect; listing them is the one deliberate departure,
> because a 1.12.2 pack leans on JEI to discover recipes at all.
>
> <h2>Leather horse armor</h2>
> 1.14's shape, an H of leather. Plus the two special recipes that teach the grid about the new dyes
> and the new armor: {@link LeatherHorseArmorDyeRecipe} and {@link ModernDyeRecipe}.

### `FloraWorldGen`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraWorldGen.java`

> Where cornflowers and lilies of the valley grow.
>
> <h2>Which biomes</h2>
> minecraft.wiki's, mapped onto 1.12.2's biomes:
> <ul>
> <li><b>Cornflower:</b> plains, sunflower plains and flower forest.</li>
> <li><b>Lily of the valley:</b> forest (and its hills), birch forest and old growth birch forest
> (and their hills), dark forest (and its hills), and flower forest.</li>
> </ul>
> A modded biome joins by its biome dictionary types: a plains that is not snowy, savanna or dead
> grows cornflowers, and a forest that is not coniferous, snowy, jungle or dead grows lilies - which
> is how the dozens of plains and woods in a big pack pick them up without being listed.
>
> <h2>How much</h2>
> 1.14 places flowers as scattered patches; this does the same, after the chunk's own decoration, as
> a world generator - so it runs under any chunk generator, OTG and RTG included, because Forge calls
> world generators for every one of them. A patch is placed as 1.12.2's own flower patches are
> (64 tries around a random height, see {@link #patch}), and each try plants only where the flower
> could stand anyway: on grass or dirt, in an empty block.
> Patches are centered in the middle of the four chunks being populated so no try reaches a chunk
> that might not be loaded.
>
> <h2>Bone meal</h2>
> 1.12.2's grass picks the flower bone meal grows from the biome's list ({@code Biome.addFlower}),
> so each flower is added to its biomes' lists - cornflowers in plains, sunflower plains and flower
> forests at the weight of the oxeye daisy, lilies of the valley in flower forests only, as the wiki
> says. Done when the first world loads, when every mod's biomes and dictionary types are in.

### `FlowerPots`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FlowerPots.java`

> Putting this package's flowers into 1.12.2's flower pot.
>
> <p>1.12.2's pot refuses anything not on its own list, so a player right-clicking an empty pot
> with a cornflower is caught here first: the pot becomes {@link BlockFloraPot potted_cornflower},
> the flower is spent (not in creative), and the "flowers potted" statistic counts it, as vanilla's
> pot does. Taking it back out is the potted block's own business.
>
> <p>The event is cancelled on both sides, so the client does not go on to try placing the flower on
> top of the pot; the server still receives the click, as Forge sends it regardless.

### `GlobePattern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/GlobePattern.java`

> 1.14's fifth banner pattern, the Globe, which 1.12.2's {@link BannerPattern} does not have.
>
> <h2>How it gets in</h2>
> Banner patterns are an enum, so the design is added to it with Forge's {@link EnumHelper}, the
> same way mods add horse armor or enchantment types. The new constant is a pattern in every respect
> the game cares about: a banner stores it by its hash in NBT, and the client draws it from
> {@code textures/entity/banner/globe.png} and {@code textures/entity/shield/globe.png}, both of
> which this mod ships under the {@code minecraft} domain, where 1.12.2's renderer looks.
>
> <p>It has no crafting-grid shape and no grid item, so 1.12.2's banner recipes skip it - which is
> correct, because in 1.14 it is only ever applied at a loom from its pattern item.
>
> <h2>Future MC</h2>
> Future MC adds its own Globe the same way, under the name {@code GLOBE} with the hash
> {@code glo}. Two Globes would be two loom entries and two textures for one design, so when one is
> already there - Future MC loads first, being earlier in the alphabet - this reuses it. Otherwise
> it adds one with 1.14's own hash, {@code glb}.
>
> <h2>When</h2>
> {@link com.canoestudio.retrofuturevillageandpillage.block.BannerPatterns} builds the loom's list from the
> enum once, when that class first loads, so the Globe has to exist by then; it asks for it from its
> own static initializer, and item registration asks too. Whichever comes first adds it. Both sides
> of a connection run the same code at the same point, so they agree on the list.

### `ItemLeatherHorseArmor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/ItemLeatherHorseArmor.java`

> Leather horse armor: 1.14's cheapest horse armor, worth three armor points, and dyeable.
>
> <h2>Being horse armor</h2>
> 1.12.2's horses know three armors, as the constants of {@link HorseArmorType}. Forge lets a mod
> add more through {@link EnumHelper#addHorseArmor}, and an item becomes horse armor by answering
> {@link #getHorseArmorType} with one of them: the horse's armor slot then takes it, the horse gains
> its armor points, and it is saved and synced like iron, gold or diamond. That is all done here.
>
> <h2>Color</h2>
> Stored exactly where leather armor keeps it - {@code display.color} - so it behaves like leather
> armor everywhere: the crafting grid dyes it (see {@link LeatherHorseArmorDyeRecipe}), a filled
> cauldron washes it ({@link CauldronWashing}), and undyed it is leather's own brown, {@code A06540}.
>
> <h2>Drawing it</h2>
> 1.12.2 draws horse armor by baking it into the horse's own texture, and a baked texture cannot be
> tinted. So {@link #getHorseArmorTexture} answers null, which leaves the armor out of the baked
> texture, and a render layer on the client draws it over the horse in its color instead
> ({@code flora.client.LayerLeatherHorseArmor}). The pattern is 1.12.2's iron horse armor redrawn
> in grey for tinting, since 1.14's leather texture is laid out for 1.14's horse model, not 1.12.2's.

### `ItemModernDye`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/ItemModernDye.java`

> One of 1.14's four new dyes: white, black, brown or blue.
>
> <p>In 1.12.2 those four colors are bone meal, the ink sac, cocoa beans and lapis lazuli, each of
> which is also something else. 1.14 gave each color a plain dye of its own; these are those dyes.
> The old items keep every use they had - see {@link FloraContent} for how the new ones reach every
> recipe that wants a dye.
>
> <p>A dye item does three things outside the crafting grid, all handled to match 1.12.2's own
> dyes: it dyes a sheep (here), a tamed wolf's collar ({@link DyeInteractions}, since the wolf
> answers the click before any item is asked) and, new in 1.14, a sign's text ({@link SignDyeing}).

### `ItemSuspiciousStew`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/ItemSuspiciousStew.java`

> Suspicious stew: mushroom stew with a flower in it, and the flower's effect when eaten.
>
> <h2>Food</h2>
> 1.14's: six hunger, 0.6 saturation, edible when full, does not stack, and leaves the bowl behind,
> as mushroom stew does. The effect is a hidden surprise - the item says nothing about it, which is
> the point of the name.
>
> <h2>Where the effect is kept</h2>
> In 1.14's own NBT layout, an {@code Effects} list of {@code {EffectId: byte, EffectDuration: int}},
> so a stew means the same thing to anything that reads 1.14's format. A stew with no list (the one
> in the creative menu, or one another mod made) is plain mushroom stew in all but name.
>
> <h2>Where it comes from</h2>
> The crafting grid (bowl, red and brown mushroom, and a small flower - see {@link FloraRecipes}),
> a brown mooshroom fed a flower and milked with a bowl ({@link Mooshrooms}), and an expert farmer.

### `LeatherHorseArmorDyeRecipe`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/LeatherHorseArmorDyeRecipe.java`

> Dyeing leather horse armor in the crafting grid: one piece of armor and any number of dyes.
>
> <p>The mix is 1.12.2's {@code RecipesArmorDyes} - and 1.14's, which did not change it: every dye
> and the armor's current color (if it has one) are averaged, then brightened back up to the average
> of their brightest channels, so mixing does not just make everything muddier.
>
> <p>Any dye counts, by the ore dictionary: 1.12.2's dye items, this mod's four new ones, and every
> other mod's that registers its dyes properly.

### `ModernDyeRecipe`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/ModernDyeRecipe.java`

> Lets the new dyes into the three vanilla recipes that look for {@code Items.DYE} by hand.
>
> <h2>The problem</h2>
> Forge rewrites vanilla's shaped and shapeless recipes to take dyes by ore dictionary name, so the
> new dyes work in those without help. Three recipes are not shaped or shapeless but code, and each
> tests {@code item == Items.DYE} directly: dyeing leather armor ({@code RecipesArmorDyes}), coloring
> a firework star ({@code RecipeFireworks}) and adding a pattern to a banner
> ({@code RecipesBanners.RecipeAddPattern}). To them a white dye is not a dye.
>
> <h2>What this does</h2>
> It stands in front of them. When the grid holds one of the new dyes, it makes a copy of the grid
> with each new dye replaced by 1.12.2's dye of the same color - white dye by bone meal, and so on -
> and asks each of the three whether that copy is a recipe. If one says yes, its answer is this
> recipe's answer. The player's grid itself is never changed, and the dye they put in is the one
> that is used up.
>
> <p>Only those three are asked. A wider net would catch recipes where bone meal, an ink sac or
> cocoa beans mean the item rather than the color - a bone block, a book and quill, a cookie - and
> 1.14 deliberately keeps the new dyes out of those.

### `Mooshrooms`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/Mooshrooms.java`

> Brown mooshrooms, on 1.12.2's own mooshroom.
>
> <h2>Not a new entity</h2>
> A brown mooshroom in 1.14 is the same entity as a red one with a different {@code Type}. Here it
> is the same too: 1.12.2's {@link EntityMooshroom} with a flag in its Forge data, which is saved
> with it and survives anything that saves and reloads the entity. Nothing about red mooshrooms
> changes, no entity is replaced, and a mod that knows 1.12.2's mooshroom still knows every
> mooshroom in the world. The client learns which ones are brown from {@link PacketMooshroomType}
> and draws those with 1.14's brown texture and brown mushrooms.
>
> <h2>What makes one brown</h2>
> <ul>
> <li><b>Lightning.</b> A bolt turns a red mooshroom brown and a brown one red, with 1.14's convert
> sound, and does it no harm. A bolt lingers for a few ticks and strikes everything under it on each
> of them, so the bolt's id is remembered and each bolt converts a mooshroom once, as in 1.14.</li>
> <li><b>Breeding.</b> Two parents of the same color have a calf of their color, except one time in
> 1024 it is the other; parents of different colors have either, at even odds.</li>
> </ul>
> Nothing spawns brown. Natural mooshrooms are red, as in 1.14.
>
> <h2>What a brown one does</h2>
> <ul>
> <li><b>Fed a small flower</b>, it eats it (eat sound, effect particles) and remembers the flower's
> stew effect. Fed another before being milked, it puffs smoke and leaves the second flower alone.
> Calves cannot be fed.</li>
> <li><b>Milked with a bowl</b> after eating, it gives that flower's suspicious stew and forgets the
> flower; until it eats again it gives ordinary mushroom stew. This works in creative too, as it has
> since 1.16.</li>
> <li><b>Sheared</b>, it drops brown mushrooms rather than red - however it was sheared, by a player,
> a dispenser or another mod's shears. See {@link #onJoinWorld}.</li>
> </ul>

### `PacketMooshroomType`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/PacketMooshroomType.java`

> Tells a client whether a mooshroom is brown. Packet 19 on this mod's channel.
>
> <p>The type lives in the mooshroom's Forge data on the server (see {@link Mooshrooms}), which is
> saved with it but never sent anywhere; the client needs it only to pick a texture. Sent to a player
> when they start tracking a mooshroom, and to everyone tracking it when it changes.

### `SignColor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/SignColor.java`

> The color a sign's text is drawn in, and where it is kept.
>
> <h2>Storage</h2>
> In the sign tile's Forge data ({@link TileEntity#getTileData()}), under
> {@code retrofuturevillageandpillage:Color}, holding the dye's 1.14 name ({@code "red"}, {@code "light_blue"} -
> 1.14's own {@code Color} tag uses the same names). 1.12.2's sign does not save fields it does not
> know, but Forge saves and loads that compound for every tile entity, and a sign's update packet is
> its whole save, so the color reaches clients when the sign loads and whenever it changes, with no
> packet of this mod's own.
>
> <h2>For other signs</h2>
> Anything that extends {@code TileEntitySign} can be dyed (see {@link SignDyeing}). A mod drawing
> its own sign - another wood's sign, say - only needs to call {@link #textColor} for the color to
> draw text in; 0 is black, as an undyed sign is.
>
> <h2>Drawn color</h2>
> 1.14's: each dye has a text color brighter than its wool color, and a sign draws it at 40%, so the
> text stays dark enough to read on the wood. Black stays black.

### `SignDyeing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/SignDyeing.java`

> Right-clicking a sign with a dye recolors its text, as 1.14's {@code SignBlock.onBlockActivated}.
>
> <p>Any dye: 1.12.2's dye items, the four new ones, and other mods' that are in the ore dictionary
> as dyes. The dye is spent unless the player is in creative, and only when the color actually
> changes - dyeing a red sign red costs nothing. The player must be allowed to edit the world there.
>
> <p>Works on any sign whose tile entity is a {@code TileEntitySign}, which covers 1.12.2's sign
> and the wood signs of mods that build on it. The color is drawn by
> {@code flora.client.TileEntityDyedSignRenderer} for 1.12.2's own sign; a mod drawing its own reads
> {@link SignColor#textColor}.
>
> <p>Cancelled on both sides so the dye is not also used on the block (bone meal, cocoa beans),
> and so the client swings its arm. The server still hears the click: Forge sends it first.

### `StewEffects`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/StewEffects.java`

> Which effect each small flower puts in a suspicious stew, and for how long.
>
> <h2>The table</h2>
> Current Java's, from minecraft.wiki's Suspicious Stew page - several durations changed after 1.14
> (the cornflower's Jump Boost went from six seconds to five, the lily of the valley's Poison from
> twelve to eleven, and so on), and the plan is to follow the game as it is now:
>
> <pre>
>   allium              Fire Resistance   3 s
>   azure bluet         Blindness        11 s
>   blue orchid         Saturation       7 ticks
>   dandelion           Saturation       7 ticks
>   cornflower          Jump Boost        5 s
>   lily of the valley  Poison           11 s
>   oxeye daisy         Regeneration      7 s
>   poppy               Night Vision      5 s
>   tulips (all four)   Weakness          7 s
>   wither rose         Wither            7 s
> </pre>
>
> <p>Later versions' flowers come from the backports that add them, through {@link #add} (Trails &amp; Tales
> Backport's torchflower: Night Vision, 5 s, as 1.20; eyeblossoms when one adds them). Future MC's
> cornflower, lily of the valley and wither rose count as ours, so a mooshroom fed one of those, or
> a stew crafted with one, works the same.
>
> <p>The amplifier is always zero: 1.14 never made a stronger stew.

### `WitherRoses`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/WitherRoses.java`

> The Wither leaving a wither rose where it kills something.
>
> <p>1.14's {@code LivingEntity.createWitherRose}, run from {@code onDeath}: when the killer is the
> Wither - by its skulls or its touch - a rose is planted in the block the victim died in if that
> block is empty and a wither rose could stand there, and mob griefing is allowed for the Wither.
> Otherwise it drops as an item. Every living thing counts, players and villagers included, and the
> rose comes whether or not the victim drops loot.
>
> <p>Lowest priority and ignoring cancelled deaths, so a mod that saves the victim (a totem, a
> revive) wins and no rose is left for a death that did not happen.

## com.canoestudio.retrofuturevillageandpillage.flora.client

### `FloraClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/client/FloraClient.java`

> Stream F's client side: item models, the leather horse armor's tint, the dyed sign renderer, the
> brown mooshroom's look, and the layer that draws leather horse armor on horses.
>
> <p>A class of its own under {@code client/}, subscribed only on a client, so a dedicated server
> never loads any of the client types it names.
>
> <h2>Brown mooshrooms</h2>
> Whatever renderer draws mooshrooms - vanilla's, or one another mod registered - keeps drawing the
> red ones. A brown one is drawn by {@link RenderBrownMooshroom} instead: the event that would start
> the usual renderer is cancelled and this one is run in its place, with the same position, so
> nothing about red mooshrooms or other mods' renderers is replaced.
>
> <h2>Leather horse armor</h2>
> Its layer is appended to the live horse renderer on the first horse drawn, the way this mod's
> villager layers are (see {@code client.LayerInstaller}): whatever renderer is in use by then is
> the real one.

### `LayerLeatherHorseArmor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/client/LayerLeatherHorseArmor.java`

> Draws leather horse armor over a horse, in its dye color.
>
> <p>1.12.2 bakes horse armor into the horse's texture, which cannot be tinted, so leather horse
> armor opts out of that (see {@link ItemLeatherHorseArmor#getHorseArmorTexture}) and is drawn here
> instead: the horse's own model drawn a second time with a grey armor texture, colored by the dye.
> The texture is 1.12.2's iron horse armor redrawn in grey, so it fits 1.12.2's horse model exactly.
>
> <p>The armor a horse wears reaches the client through Forge's {@code HORSE_ARMOR_STACK} entry in
> the horse's synced data, which has no public getter, so it is read through that field.

### `MooshroomClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/client/MooshroomClient.java`

> Where {@link PacketMooshroomType} lands on the client. A class of its own so the packet's handler,
> which a server also loads, names no client type in any signature.

### `RenderBrownMooshroom`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/client/RenderBrownMooshroom.java`

> Draws a brown mooshroom: 1.14's brown mooshroom texture on 1.12.2's cow model, with brown
> mushrooms on its back and head where a red one has red ones.
>
> <p>The mushroom layer is 1.12.2's {@code LayerMooshroomMushroom} line for line, with the block
> swapped - same three mushrooms, same angles - so a brown mooshroom and a red one stand side by side
> as 1.14's do.

### `TileEntityDyedSignRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/client/TileEntityDyedSignRenderer.java`

> 1.12.2's sign renderer with the text in the sign's dye color.
>
> <p>An undyed sign - and any sign while it is being broken - is handed straight to vanilla's
> renderer, so for every sign nobody has dyed nothing at all changes. A dyed one is drawn by a copy
> of vanilla's {@code render} whose only difference is the color passed to {@code drawString}, which
> vanilla hard-codes to black. See {@link SignColor} for the colors.

## com.canoestudio.retrofuturevillageandpillage.fox

### `BerryBushGenerator`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/BerryBushGenerator.java`

> Sweet berry bush patches in taigas, at 1.14's rates.
>
> <h2>1.14's numbers</h2>
> An ordinary taiga tries one patch per chunk; a snowy taiga one patch in twelve chunks. Each patch
> picks a column in the chunk and a height anywhere from bedrock to twice the surface - 1.14's
> "heightmap double" placement - and then makes 64 attempts within 7 blocks across and 3 up or down,
> each placing a ripe bush where there is air above grass, dirt or podzol. Because the height is
> drawn up to twice the surface, roughly half the patches start in the sky and place nothing; that is
> why 1.14's bushes are scattered rather than everywhere, and it is copied as it is.
>
> <p>1.14.4 put none in giant tree taigas; current Java does, rarely, so they share the snowy taiga's
> one in twelve.
>
> <h2>Which biomes</h2>
> Anything the Forge biome dictionary calls {@code CONIFEROUS}, which is every vanilla taiga and the
> taigas of Biomes O' Plenty, OTG presets and the like. Snowy ones ({@code SNOWY}) and the vanilla
> giant (redwood) taigas use the rare rate.
>
> <h2>Chunk edges</h2>
> Patch columns are picked in the square starting 8 blocks into the chunk, as vanilla decoration
> does, so the 7-block spread stays within the four chunks population is allowed to touch. Bushes are placed without neighbor updates
> and need no support beyond the block under them, which is already generated.

### `BlockSweetBerryBush`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/BlockSweetBerryBush.java`

> The sweet berry bush: a four-stage plant that is picked rather than broken, and that pricks
> anything walking through it.
>
> <h2>Growing</h2>
> Each random tick a bush below its last stage grows one stage with a one-in-five chance, if the
> block above it has a light level of 9 or more - 1.14's numbers, and Forge's crop-growth events
> fire around it as for any crop, so growth-tweaking mods see it. Bone meal always adds one stage.
>
> <h2>Picking</h2>
> Using a bush at stage 2 (a few berries) gives one or two berries, and at stage 3 (fully ripe) two or
> three, and puts it back to stage 1 - the bush stays. Bone meal on an unripe bush is let through to
> grow it instead of picking. Breaking a ripe bush drops the same berries (plus Fortune), and an
> unripe one nothing; the bush itself is never dropped, and is replanted from its berries.
>
> <h2>Thorns</h2>
> A living thing inside a bush is slowed almost to a crawl, and, once the bush is past its first
> stage, takes half a heart each tick it is actually moving. Foxes are the exception: they are never
> slowed or hurt, and path straight through bushes while every other mob routes around them.
>
> <p>1.14 slows by scaling the movement of the tick that entity is in and then dropping its velocity.
> 1.12.2 has no such hook, so the velocity is dropped after each move instead: the next tick moves
> only by that tick's own push, which is the same crawl with no momentum to carry through.

### `EntityFox`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/EntityFox.java`

> The fox, after current Java's: a small, skittish taiga hunter that sleeps through the day.
>
> <h2>Day and night</h2>
> By day a fox looks for shade - anywhere it cannot see the sky - and sleeps there, curled up, until
> something it does not trust comes within 12 blocks (a non-sneaking player, a monster, an untamed
> wolf, its prey), night falls, it is hurt, it gets wet or a thunderstorm starts. At night it hunts,
> wanders and, near a village, strolls through it. Its ambient sound at night is sometimes a screech,
> when no player is within 16 blocks.
>
> <h2>Hunting</h2>
> Red foxes go after chickens and rabbits first; snow foxes put fish first, which 1.12.2 has none of as
> mobs, so they hunt the same two. A fox stalks its prey to within 6 blocks, crouches, and once fully
> crouched with a clear line pounces - a high leap that bites on landing within 2 blocks. Pouncing
> into a snow layer buries its face in the snow for two seconds.
>
> <h2>The mouth</h2>
> A fox carries one item in its mouth: 20% of foxes spawn with one (an emerald, egg, rabbit's foot or
> hide, wheat, leather or a feather). It picks up any item it walks over while its mouth is empty, and
> swaps what it holds for food - spitting the old item out - if it has not just eaten. Food in its
> mouth is eaten after 30 seconds, 2 seconds' worth of crunching first. Whatever it holds drops when
> it dies. Foxes walk to ripe sweet berry bushes within 12 blocks and pick them, taking a berry in the
> mouth when it is empty and dropping the rest. Picking up items and picking bushes both need
> {@code mobGriefing}, as in 1.14.
>
> <h2>Trust</h2>
> Foxes flee non-sneaking players (16 blocks), untamed wolves and polar bears (8 blocks). Two foxes
> bred with sweet berries have a cub that trusts the players who fed them - up to two - and it neither
> flees those players nor wakes for them, and it attacks whatever hurts them.
>
> <h2>Sitting, crouching, pouncing...</h2>
> The seven states are one byte of synced flags, as in 1.14, so the client's model can show each of
> them without packets of its own.

### `FoxContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxContent.java`

> Foxes and sweet berries: what is registered, and whose copy is in use when Future MC adds them too.
>
> <h2>Registered whenever {@code foxes.enabled} is on</h2>
> The bush, the berries and the fox are always registered with the switch on, Future MC or not, so a
> world never loses them because a mod was added or a setting changed. What the duplicate setting
> changes is only which copy is <i>live</i>:
>
> <h2>Living alongside Future MC</h2>
> Future MC adds sweet berries and their bush (and, in some versions, a fox) under the same names.
> {@code compat.futureMcDuplicates} - the same setting that decides between the two mods' barrels -
> picks one:
> <ul>
> <li><b>KEEP_OURS</b> (default): this mod's bushes generate and its foxes spawn. Future MC's berries
> are hidden from JEI and the creative menu, and its fox, if it has one, no longer spawns naturally.
> Its own bushes still generate, since that is its world generator; switch them off in Future MC's
> config ({@code berry bush > Spawn Rate}) to have only these.</li>
> <li><b>KEEP_FUTURE_MC</b>: this mod's bushes stop generating and its foxes stop spawning, and its
> berries are hidden. Trades and village fields use Future MC's berries.</li>
> <li><b>SHOW_BOTH</b>: both, side by side.</li>
> </ul>
> Foxes eat, breed on and pick either mod's berries in every mode.

### `FoxEvents`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxEvents.java`

> The few things foxes and berries need from game-wide events.

### `FoxGoals`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxGoals.java`

> The fox's goals, one class each, after 1.14's {@code Fox} inner goals.
>
> <h2>Mutex bits</h2>
> 1.12.2's goals exclude one another by bits where 1.14 uses flags: 1 is moving, 2 looking and 4
> jumping or swimming. Each goal below carries the bits of the flags 1.14 gave it.
>
> <h2>Timers</h2>
> Two goals count down inside {@code shouldExecute} as 1.14's do (sleep and shelter). That is only
> safe because nothing that outranks them holds their bits for long - a goal blocked by a
> higher-priority one is never asked, so its timer just pauses, which is the behavior wanted here.

### `FoxPrey`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxPrey.java`

> What a fox hunts and what its food does to it, as 1.14 has it.
>
> <ul>
>   <li>Fish: cod, salmon and tropical fish ({@code AbstractSchoolingFish}), whoever's mod adds them - Update
>       Aquatic Backport's, say. Pufferfish are left alone.</li>
>   <li>Baby turtles out of the water ({@code Turtle.BABY_ON_LAND_SELECTOR}).</li>
>   <li>Food effects: 1.14's {@code LivingEntity.eat} gives any eater the food's effects. 1.12.2's foods give theirs
>       to players only, so they are given here: each food's own effect at its own odds (rotten flesh, raw chicken,
>       spider eyes, poisonous potatoes), golden apples' and pufferfish's at current Java's strengths. A chorus fruit
>       already teleports the fox in 1.12.2.</li>
> </ul>

### `ItemSweetBerries`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/ItemSweetBerries.java`

> Sweet berries: a quick snack that is also the bush's seed.
>
> <p>Two hunger points and 0.4 saturation, eaten as fast as any food. Used on grass, dirt, podzol,
> coarse dirt or farmland they plant a stage-0 bush in the space above; used anywhere else they are
> eaten, as 1.14 does by trying to place first and eating when that fails.
>
> <p>Foxes eat them, breed on them, and pick them from bushes; composters take them at 30%.

## com.canoestudio.retrofuturevillageandpillage.fox.client

### `FoxClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/client/FoxClient.java`

> The fox's renderer and the berries' item model, registered from a client-only class so that a
> dedicated server never loads a type it does not have.
>
> <p>The model event fires before the render manager is built, which is when Forge turns the
> registered factories into renderers, so registering the fox's here is in time.

### `LayerFoxHeldItem`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/client/LayerFoxHeldItem.java`

> The item in a fox's mouth, drawn across its snout and following its head. Positions are 1.14.4's
> {@code FoxHeldItemLayer}: one set for an adult and one for a cub, each awake or asleep.

### `ModelFox`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/client/ModelFox.java`

> 1.14.4's fox model, box for box, with its poses for sitting, sleeping, crouching and the
> face-plant. The numbers are 1.14.4's {@code FoxModel}, read from its bytecode.
>
> <p>The cub is drawn as 1.14 draws it: the head at three quarters scale and the body at half, rather
> than the whole model shrunk.

### `RenderFox`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/client/RenderFox.java`

> Draws a fox: red or snow, with its eyes shut while asleep, tipped forward through a pounce, and
> holding whatever is in its mouth.

## com.canoestudio.retrofuturevillageandpillage.home

### `BedBreeding`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/BedBreeding.java`

> Beds, not doors, decide whether a village grows.
>
> <h2>What 1.12.2 counts and what 1.14 counts</h2>
> 1.12.2 counts doors. {@code EntityAIVillagerMating} breeds while the population is under 35% of
> the door count, which is why a wall of doors in a field breeds a village. 1.14 counts beds: a
> villager will only breed if there is a bed free for the child, which is why a 1.14 village grows
> to the size someone built for it.
>
> <p>The door rule lives inside a vanilla AI task and cannot be edited without a coremod, so it is
> left where it is and beds are added as a second requirement: a baby is only born if there is a
> free bed near where it would be born. In a village with more doors than beds - which is every
> 1.12.2 village - beds are the binding limit, which is the behaviour being ported.
>
> <p>Gating the birth rather than the courtship is deliberate. Whether two villagers are willing is
> decided deep inside vanilla's task; whether a child appears is an event anybody can answer.
>
> <p>The event is the birth itself, {@code BabyEntitySpawnEvent}, which Forge fires from vanilla's
> mating task and which this mod's own fires too. It used to be every child villager joining the
> world, and a child joins the world for plenty of reasons that are not being born: a spawn egg, a
> baby zombie villager being cured, and its own chunk loading. Refusing those kept existing
> children out of a village that had since filled its beds.

### `BedInteraction`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/BedInteraction.java`

> Clicking on a sleeping villager, or on the bed it is sleeping in.
>
> <h2>Either click wakes it</h2>
> A villager wakes when its bed is used - a right-click on the bed - or when it is right-clicked
> itself, and goes back to sleep a moment later if the bed is still free. The wiki gives the first
> on its Villager page and the second on its Bed page; both are honoured. The trade screen never
> opens from a click on a sleeper.
>
> <p>Both clicks are still claimed outright here. A sleeping villager stands in the same block as its
> bed, so a click aimed at the bed lands on the villager, and a click on a villager would otherwise
> open its trade screen in the middle of the night.
>
> <p>Runs at the highest priority so it is decided before anything else looks at the click -
> including this mod's own pricing, which sits at the lowest and skips cancelled interactions.

### `EntityAIBabyPlay`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIBabyPlay.java`

> 1.14's baby villagers at play.
>
> <p>From 09:00 to 12:00 and again from 16:00 to 18:00 (ticks 3000-6000 and 10000-12000), babies
> play, choosing among what 1.14's {@code play} activity offers, with its weights:
> <ul>
> <li><b>Chase</b> another baby. 1.14's {@code WalkToVillagerBabiesTask}: a baby someone is chasing
> runs off, a group with an "it" closes in on whoever that is, otherwise any baby will do. That is
> the game of tag the wiki describes.</li>
> <li><b>Bounce on a bed</b>: 1.14's {@code JumpOnBedTask}, three to six jumps on the nearest bed
> within 16 blocks.</li>
> <li><b>Wander</b>, or <b>stand about</b> for a second or two.</li>
> </ul>
> This replaces 1.12.2's own {@code EntityAIPlay}, which had babies follow each other at any hour.

### `EntityAIBreedOnBeds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIBreedOnBeds.java`

> Two villagers having a baby, the way the game does it.
>
> <h2>Who</h2>
> Two grown villagers near each other, both with a bed of their own and the food to be willing -
> see {@link VillagerFood} - and neither on its five-minute cooldown. Employed villagers do not breed during work hours;
> nitwits and the unemployed can, at any time they are up and about.
>
> <h2>How</h2>
> They spend about fourteen to sixteen seconds together, hearts showing now and then. Then both eat
> the food breeding costs, whatever happens next. A baby needs a free bed within 48 blocks that the
> parent can find a path to and that has two empty blocks above it; with one, the baby is born and
> given that bed. Without one, both parents show angry particles and no baby comes.
>
> <p>This replaces 1.12.2's own mating goal, which counts doors and gives up with no village, so a
> breeder built of beds and food without doors never bred at all.

### `EntityAIGatherAtBell`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIGatherAtBell.java`

> 1.14's afternoon gathering: grown villagers meet at the bell.
>
> <p>From 15:00 to 17:00 (ticks 9000 to 11000) a villager heads for the nearest bell within 48
> blocks, the village's meeting point, and spends the rest of the window near it: drifting around
> within 8 blocks of the bell, now and then walking up to another villager to mingle, the way 1.14's
> {@code meet} activity does with {@code StayNearPointTask}, {@code WorkTask} and
> {@code CongregateTask}. Gossip spreads when villagers meet face to face, so this is also when news
> gets round the village fastest.
>
> <p>A villager that cannot find a bell, or cannot get to one, carries on wandering, as in the game.

### `EntityAIInteractWithDoors`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIInteractWithDoors.java`

> The current game's {@code InteractWithDoor}: while a villager is following a path, the wooden door
> at the point it has just left or the point it is heading for is opened, and every door it opened or
> walked through is shut again once it is past - unless another villager is coming through it.
>
> <h2>Why 1.12.2's door goals had to go</h2>
> {@code EntityAIOpenDoor} only opens a door the villager has already walked into: it waits for a
> horizontal collision and looks two path points ahead. {@code EntityAIRestrictOpenDoor} is worse at
> night: near any village door it switches the villager's navigator to "cannot enter or open doors",
> so a villager reaching its own front door at dusk could no longer path through it to its bed.
>
> <h2>Why every tick, and why the check for others</h2>
> An earlier version opened the doors on a path once, when the path was taken, and shut them behind.
> Two villagers heading home through one door then shut it on each other: the first through closed it
> while the second stood in the doorway, and the second - its path unchanged - never opened it again
> and stood pressed against it all night. The game asks about the two nearest path points on every
> tick, which re-opens a door shut in a villager's face, and leaves open a door that another villager
> within two blocks is passing through.
>
> <p>Uses no movement or look mutex, so it runs beside whatever goal is walking the villager, as the
> game's runs in the core activity beside every other.

### `EntityAIShelterAtNight`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIShelterAtNight.java`

> A villager with no bed waits out the night indoors.
>
> <p>The game's villager without a bed goes inside a house at night and stays there until morning,
> and walks out again only if it notices a free bed - which {@link HomeClaims} keeps looking for, so
> the moment one is claimed this gives way to {@link EntityAISleep}.
>
> <p>"Inside" is read as anywhere the sky cannot be seen: under a roof. A villager already under one
> simply stays where it is. One out in the open looks for a roofed spot nearby, goes there and
> stays. If there is nowhere roofed in reach it is left to do as it likes.

### `EntityAISleep`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAISleep.java`

> Villagers going to bed at dusk and getting up at dawn.
>
> <h2>Sleeping where nothing sleeps</h2>
> 1.14 has a sleeping state on every living entity - a bed position, a pose, and a renderer that
> lays the model down. 1.12.2 has none of that outside the player, so all of it is built here: the
> villager walks to its bed, is held in it until morning, and {@link
> com.canoestudio.retrofuturevillageandpillage.client.SleepRenderer} draws it lying down.
>
> <p>Held rather than parked. A sleeping villager keeps hold of the movement mutex for as long as
> it is asleep, which is what stops the wandering goals walking it out of bed - the same reason
> 1.14 switches the whole brain to the REST activity rather than merely stopping the legs.
>
> <p>What it deliberately does not do is outrank fear. The flee goals sit above this one, so a
> villager gets out of bed when something dangerous turns up, which is both 1.14's behaviour and
> the reason a village under attack is a village of villagers awake enough to want a golem.

### `EntityAIVillagerPanic`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIVillagerPanic.java`

> A frightened villager running.
>
> <p>The game's panic: while a villager is hurt, or can see a zombie or an illager, it drops what it
> is doing - including sleeping, see {@link EntityAISleep} - and moves at half as fast again as it
> walks. If whatever it is afraid of is within six blocks it runs away from it, up to sixteen blocks;
> otherwise it shuffles about nearby, ready to run.
>
> <p>1.12.2's villager only runs from a few monsters and never from whoever is hitting it, so a
> player or a skeleton could beat one to death without it moving.

### `GolemSpawner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/GolemSpawner.java`

> The game's iron golem spawning.
>
> <h2>The rules</h2>
> A villager counts towards a golem only if all of this holds:
>
> <ul>
>   <li>it is grown</li>
>   <li>it has slept within the last 24000 ticks</li>
>   <li>it has not been near a golem in the last 600 ticks</li>
> </ul>
>
> <p>A job does not come into it. 1.14 also asked for a profession and a recent shift at work; the
> game since asks only for sleep, and nitwits and unemployed villagers count like anyone else.
>
> <p>When one of them tries, it counts the eligible villagers within ten blocks - 1.14 stops
> counting at five - and spawns a golem if there are enough. A panicking villager needs three; two
> villagers gossiping need five. On success <em>every</em> villager nearby is marked as having seen
> a golem, not merely the ones that counted, which is the thirty-second cooldown that stops a
> frightened village producing a wall of them.
>
> <p>The sleeping condition is the whole reason iron golem farms are built the way they are, and
> it is why this had to wait for beds: a villager that cannot reach a bed never qualifies, however
> frightened it is.

### `HomeClaims`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/HomeClaims.java`

> Villagers claiming a bed to call home.
>
> <h2>Deliberately the same design as claiming a workstation</h2>
> The problem is the same one, so the answer is: claiming runs on the villager's own tick rather
> than inside an AI goal, because a claim is bookkeeping and a villager standing beside a free bed
> should not have to win the movement mutex to notice it. That mistake cost a great deal of time
> when workstations were built, and there is no reason to repeat it here.
>
> <p>A bed is only claimed if the villager can actually walk to it and end up touching it, which is
> the same standard a workstation is held to, and for the same reason: a home behind a wall is not
> a home, and holding a claim on one stops the villager looking for a real one.

### `HomeSite`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/HomeSite.java`

> A villager's bed, and whether it is in it.
>
> <h2>The same shape as a job site, for the same reasons</h2>
> 1.14 tracks a home the way it tracks a workplace - a point of interest with a ticket, held in the
> villager's brain as {@code MemoryModuleType.HOME}. This mirrors {@link JobSite}: the claim lives
> on the villager, and {@link PoiTickets} decides who may hold each bed, one villager per bed.
>
> <p>What a home is for is worth saying plainly, because sleeping reads as decoration and is not.
> From 1.14 a villager only counts towards an iron golem if it has slept within the last day, so a
> village with nowhere to sleep is a village with no golems. Beds also decide whether a village can
> grow. The bed is the centre of village life in a way the door it replaced never was.

### `PanicWatch`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/PanicWatch.java`

> What frightens a villager, and the golems that reassure it.
>
> <h2>Panic</h2>
> A villager panics while it has just been hurt, while whoever hurt it is still within six blocks,
> or while it can see a zombie or an illager close by. A panicking villager wakes if it was asleep,
> runs - see {@link EntityAIVillagerPanic} - and every hundred ticks asks for an iron golem, needing
> three eligible villagers.
>
> <p>Seeing a hostile is looked up once a second, the rate the game's own sensors run at; being hurt
> is read straight off the villager, so a hit is felt the moment it lands.
>
> <h2>Golems</h2>
> Every 200 ticks a villager with an iron golem within 16 blocks is stamped as having seen one, and a
> villager stamped in the last 600 ticks will not help summon another. With a golem about, the stamp
> never goes stale, so a village keeps the golems it has and only gets a new one once they have died
> or wandered off.

### `Persistence`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/Persistence.java`

> A witch made from a villager struck by lightning never despawns, as in the game.
>
> <p>1.12.2 spawns that witch as an ordinary monster, so it wanders off and despawns like any other.
> There is no event for the conversion itself, only for the strike, so the strike is noted and the
> witch that appears on that same tick, where the villager was standing, is the one it became.

### `SleepPose`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/SleepPose.java`

> A sleeping villager's size: a small box lying in the bed, not a standing one sticking out of it.
>
> <h2>What went wrong without it</h2>
> 1.12.2 has no poses, so a villager laid in a bed kept its standing box - 0.6 wide and 1.95 tall,
> starting three quarters of a block above the bed. That reached into the block two above the bed:
> a player could hit the villager by punching the air up there, and a block placed there smothered
> it, because the suffocation test is taken at a fixed eye height of 1.62.
>
> <p>1.14's {@code Pose.SLEEPING} is a 0.2 by 0.2 box with its eyes at 0.2. The box is matched
> here, on both sides - the server for collisions and the client for what a punch can hit, since
> neither tells the other an entity's size. The eye height cannot be changed without overriding the
> villager class, so suffocation is refused outright while asleep instead: with 1.14's eyes the head
> is inside the bed, which is never a solid block, so a sleeper there cannot suffocate either.

### `SleepSync`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/SleepSync.java`

> Publishes a villager's sleeping state to the clients that can see it.
>
> <p>Three moments cover it: falling asleep, waking, and a player coming close enough to see the
> bed. That third one is not optional. A villager goes to sleep once and the news goes out once, so
> without it anybody who arrives afterwards - walks over from the next village, logs back in, or
> simply renders the chunk late - is told nothing and sees a villager standing bolt upright on its
> mattress. 1.14 never has to think about this because sleeping is part of the entity's own synced
> data and arrives with it; here it is a message, and messages only reach whoever was listening.

### `VillageCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillageCommand.java`

> {@code /village} - draws the village you are standing in.
>
> <p>Puts a box round every bed within range, green where a villager has claimed one and red where
> it is going spare, with a white box containing the lot. Everything it draws is read from the same
> index and the same claims the villagers use, so the picture is what they see rather than a second
> opinion assembled for the occasion.
>
> <p>The counts printed alongside are the ones that decide behaviour: beds against villagers tells
> you whether the village can grow, and how many villagers are eligible for a golem tells you why
> one has or has not appeared.

### `VillageDebug`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillageDebug.java`

> Says out loud what village life is doing, for anyone trying to test it.
>
> <h2>Why this exists at all</h2>
> Most of this mod can be checked by looking: a price changed, a villager took a job, a book was
> rolled. Gossip, sleeping and golem spawning cannot. They turn on conditions that are invisible -
> whether a villager slept in the last day, worked in the last day and a half, how many neighbours
> qualify - and when nothing happens there is no way to tell which of those was the one that failed.
>
> <p>So this reports the near misses, not only the successes. "Two of three eligible" is the line
> that tells you the village is one rested villager short of a golem; a silent village tells you
> nothing at all.

### `VillageOutline`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillageOutline.java`

> Working out what a village looks like, for something to draw.
>
> <p>Reads the same bed index the villagers themselves read, so what gets drawn is what they can
> actually see rather than a second opinion assembled for the picture. A debug view that disagrees
> with the thing it is debugging is worse than none.

### `VillagerFood`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillagerFood.java`

> A villager's food, and whether it has enough to breed.
>
> <h2>The game's rule</h2>
> Each food a villager carries is worth some nutrition: bread 4, and a carrot, a potato or a
> beetroot 1 each. A villager is willing to breed when the food in its inventory plus whatever it
> has left over from last time comes to 12 or more. Breeding eats food until there are at least 12
> unspent points, then uses up 12 of them - whether or not a baby comes of it.
>
> <p>1.12.2's rule was different in every respect: one stack of 3 bread or 12 carrots or potatoes,
> no mixing, beetroot never counted, and trading could make a villager willing with no food at all.

### `VillageWatch`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillageWatch.java`

> Announces villages as the game works out that it has one.
>
> <h2>Why this is a poll and not an event</h2>
> 1.12.2 grows villages quietly. {@code VillageCollection} decides on its own schedule that a
> cluster of doors is a village, adjusts its centre and radius as more are found, and merges or
> drops them without telling anybody - there is no event for any of it. So the list is read
> periodically and compared with what was there last time.
>
> <p>Worth reporting because so much depends on it and none of it is visible. Whether a village
> exists at all decides breeding and golem spawning, and a player building a village has no way to
> tell whether the game agrees with them that they have built one.

## com.canoestudio.retrofuturevillageandpillage.illager

### `Crossbows`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/Crossbows.java`

> The crossbow a pillager carries: whichever mod adds one.
>
> <h2>Held, never used</h2>
> The pillager does its own loading and shooting, with 1.14's timings and aim. The crossbow is only
> held and shown, and marked loaded or not so its model shows an arrow - nothing of another mod's
> item code ever runs for a mob, so a crossbow written only for players cannot fail on one.
>
> <p>Future MC, Crossbows Backport and this mod's own crossbow all mark a loaded crossbow with
> 1.14's {@code Charged} tag; Spartan Weaponry uses {@code isLoaded}. The pillagers' stand-in uses
> {@code Charged} as well.

### `EntityAICrossbowAttack`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/EntityAICrossbowAttack.java`

> 1.14's {@code RangedCrossbowAttackGoal}: close in, load, hold aim for a moment, fire.
>
> <p>The same four states and timings. The load is timed here rather than by using the crossbow
> item, so another mod's crossbow is only ever held - see {@link Crossbows}. The loading sounds
> play where 1.14's crossbow plays them: a fifth of the way in, half way, and at the end.

### `EntityAIPatrol`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/EntityAIPatrol.java`

> 1.14's {@code PatrollerEntity.PatrolGoal}: the captain walks the patrol towards a point up to 500
> blocks off in ten-block legs, swinging a little to one side, and the others follow its steps.
>
> <p>The captain picks a new destination once it is within ten blocks of the old one. A leg the
> pathfinder cannot manage is replaced by a short wander, as in 1.14.

### `EntityAIRaiderHurtByTarget`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/EntityAIRaiderHurtByTarget.java`

> Fights back, but never against another raider: 1.14's {@code HurtByTargetGoal(this,
> AbstractRaiderEntity.class)}.
>
> <p>1.12.2's goal looks the same but is not: the classes it is given only stop it calling those
> mobs for help, and it still turns on whoever hit it. A pillager's stray bolt in a ravager's flank
> was enough to set the ravager on the pillagers.

### `EntityPillager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/EntityPillager.java`

> 1.14's pillager: an illager with a crossbow.
>
> <p>24 health, 1.14's speed and senses, and its crossbow attack: walk in to eight blocks, load for
> a second and a quarter, wait one to two seconds aimed, fire, repeat. On the later waves of a
> strong raid it may carry a multishot crossbow (three arrows at once) that loads faster, as in
> 1.14. With this mod's crossbow those are its real enchantments, and so is anything else the
> crossbow has (Piercing, from a difficult spawn); another mod's crossbow knows nothing of this mod's
> enchantments, so for one of those the raid's are kept on the pillager itself.
>
> <p>As in 1.14: a pillager holding firework rockets in its off hand fires one of them (three with multishot) in
> place of its bolts, and every shot wears its crossbow, 1 a bolt and 3 a rocket, until it breaks and the pillager
> has nothing to shoot with. One that spawns on its own, at an outpost say, is a captain 6% of the time.

### `EntityRavager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/EntityRavager.java`

> 1.14's ravager.
>
> <p>100 health, a 12-damage bite that throws its target back, and 1.14's shield rule: a bite
> blocked by a shield stuns it half the time - it stands dazed for two seconds, then roars,
> hurting and scattering everything within four blocks that is not an illager. It walks through
> leaves as if they were not there and tears them down when they are in the way. Illagers ride it
> on the later waves of a raid.

### `IllagerContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/IllagerContent.java`

> The pillager, the ravager, and the pillagers' stand-in crossbow.
>
> <p>Registered whatever raid system is in use, and never renamed or removed: a world that has had
> them must always find them. Neither mob spawns naturally - only raids, patrols and outposts send
> them - but both have spawn eggs. The ominous bottle is Tricky Trials Backport's (1.21) since 2.7.4;
> older worlds' bottles are {@link com.canoestudio.retrofuturevillageandpillage.migrate.OminousBottles}' to look after.

### `ItemPillagerCrossbow`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/ItemPillagerCrossbow.java`

> The crossbow pillagers carry when there is no real one: when {@code compat.crossbow} is OFF and no
> other mod adds one.
>
> <p>It does nothing in a player's hand: it is a prop for the pillager to hold, with 1.14's model and
> its loaded look, and a pillager never drops it. The real crossbow is
> {@link com.canoestudio.retrofuturevillageandpillage.crossbow.ItemCrossbow}.

### `PatrolSpawner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/PatrolSpawner.java`

> 1.14's {@code PatrolSpawner}: bands of pillagers out on the land, led by a captain carrying the
> ominous banner. Killing that captain away from a raid is how a player is meant to come by Bad Omen.
>
> <p>1.14's numbers: a check every ten to eleven minutes, from the fifth in-game day, by day, one
> chance in five; 24 to 48 blocks from a random player who is not in a village; never on mushroom
> islands; one pillager more for each step of local difficulty, scattered a few blocks about the
> captain. Overworld only, and only with this mod's raids.
>
> <p>1.15's {@code doPatrolSpawning} game rule (added to every world, on by default): off, no patrol spawns and the
> timer stands still, as in 1.15.2's {@code PatrolSpawner.tick}.

无类级注释：`Celebrates`

## com.canoestudio.retrofuturevillageandpillage.item

### `ItemBannerPattern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/item/ItemBannerPattern.java`

> A banner pattern, carried as an item so a loom can read it.
>
> <h2>What this replaces</h2>
> 1.12.2 applies the creeper, skull, flower and Mojang patterns by putting the thing itself into a
> crafting grid - a creeper head, a wither skeleton skull, an oxeye daisy, an enchanted golden
> apple. 1.14 moved all four behind an item crafted from that thing and a sheet of paper, which is
> what the loom's third slot takes.
>
> <p>The point of the change is that the item is <em>not</em> consumed: one banner pattern applies
> its design to as many banners as a player likes, so the head or the apple is spent once rather
> than once per banner. Wearing out was never the interesting part of it.
>
> <p>Each of these stacks to one, as 1.14's do, and reads "Banner Pattern" with the design named
> underneath - so four items that would otherwise be indistinguishable are told apart by the second
> line rather than the first.

### `ModItems`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/item/ModItems.java`

> Items this mod adds that are not the item form of a block.
>
> <p>Only the four banner patterns so far. Globe is the fifth in 1.14 and is not here: 1.12.2's
> {@link BannerPattern} has no globe design to point at, and the only source of one in 1.14 is the
> wandering trader - so an item for it would name a pattern that cannot be drawn and could not be
> come by in any case. See {@link com.canoestudio.retrofuturevillageandpillage.block.BannerPatterns}.

## com.canoestudio.retrofuturevillageandpillage.job

### `ClaimReach`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/ClaimReach.java`

> How long a villager has been unable to get to its workstation or its bed.
>
> <h2>1.14's rule</h2>
> 1.14 keeps one timestamp, {@code CANT_REACH_WALK_TARGET_SINCE}: set when a walk fails to find a
> path, cleared the moment one succeeds. Its {@code StayNearPointTask} for the job site and for the
> home each read it, and a villager that has gone 1200 ticks - a minute - without being able to walk
> to its claim lets the claim go and looks for another. That applies to every claim, at any time,
> whether or not the villager has ever been there: a workstation walled off after it was claimed is
> given up just the same as one that was never reachable.
>
> <p>Kept per claim here rather than shared, so a bed it cannot reach does not cost a villager the
> workstation it walks to every day without trouble.

### `Employment`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/Employment.java`

> Villagers take their job from a workstation, and lose it if they never used one.
>
> <h2>1.14's rules</h2>
> Two brain tasks, and they are short enough to state exactly:
>
> <ul>
>   <li>{@code AssignProfessionTask} - a villager with no profession that has claimed a job site
>       takes the profession that site belongs to.</li>
>   <li>{@code ChangeJobTask} - a villager with no job site loses its profession, but only if
>       {@code xp == 0 && level <= 1}. Any trading at all and the job is permanent.</li>
> </ul>
>
> <p>That second condition is what makes the system fair: breaking a lectern next to a librarian you
> have traded with does not undo your work, but a villager you never used goes back on the market.
>
> <h2>Standing in for the NONE profession</h2>
> 1.14 has a profession meaning "unemployed". 1.12.2 has no such thing - every villager has one of
> six, and the closest in spirit is the nitwit, which has no trades at all. So unemployment here is
> the nitwit profession with a career of zero.
>
> <p>Career zero is doing real work in that pair. It is already 1.12.2's own value for "has not
> picked a career", the texture layer already reads it as "no profession outfit" and so renders the
> plain biome clothing 1.14 gives an unemployed villager, and the workstation registry already reads
> it as "no workstation to seek". The unemployed state needed no new concept.

### `EntityAIFarm`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/EntityAIFarm.java`

> A farmer tending its fields: harvesting ripe crops and replanting empty farmland.
>
> <p>Takes the place of 1.12.2's {@code EntityAIHarvestFarmland}, keeping its walking and its
> planting, and changing when and where it farms to 1.14's rules:
> <ul>
> <li><b>During work hours only.</b> 1.14 farms as part of the farmer's working day; 1.12.2 farmed at
> any hour, all night included.</li>
> <li><b>Around its composter.</b> 1.14 farms the farmland near the farmer's job site - it strolls
> between farmland within four blocks of itself while within six of the composter, so roughly ten
> blocks of it. 1.12.2 farmed any field within sixteen blocks of wherever it stood, which in a large
> village meant everyone's fields. The reach is {@code jobs.farmRadius}.</li>
> <li><b>Harvests while it has room.</b> 1.14 harvests whenever the farmer has an empty slot or a
> seed stack to add to. 1.12.2 stopped harvesting once a farmer had "enough" food, and never started
> again until it gave some away.</li>
> <li><b>Looks more often.</b> 1.12.2 searched for work every ten to twenty seconds; 1.14.3 made
> farmers "spend more time farming", and this searches every two to four.</li>
> </ul>
> A farmer whose career has no workstation registered still farms, at any hour, wherever it is - the
> same fail-open rule as the rest of the job system. With {@code jobs.modernFarming} off it farms as
> 1.12.2's did.
>
> <p>Plants with the planting sound 1.14's farmers make. Harvesting needs nothing extra: crops are
> broken with {@code destroyBlock}, which plays the crop's own break sound.

### `EntityAIWorkAtSite`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/EntityAIWorkAtSite.java`

> Sends a villager to the workstation it has claimed.
>
> <h2>Standing in for the brain</h2>
> 1.14 does this with a scheduled brain task that runs during working hours and walks the villager
> to its point of interest. 1.12.2 has neither brains nor schedules, so this is an ordinary
> {@link EntityAIBase} that does the same job: walk to the workstation, and stop once standing at it.
>
> <h2>Walking only</h2>
> Claiming a workstation deliberately does not happen here - see {@link JobSiteClaims} for why
> putting it here made villagers ignore a workstation at their feet for minutes at a time. This goal
> reserves the movement mutex, so it is only asked whether it wants to run when nothing more urgent
> is moving the villager; that is the right rule for walking somewhere and quite the wrong one for
> writing down which block is yours.
>
> <p>Deliberately undemanding. It only runs when the villager actually has something to gain -
> trades to replenish - and gives up rather than pathing forever at an unreachable block. A villager
> that cannot get to work should look like it gave up, not like it is stuck.

### `FarmerWork`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/FarmerWork.java`

> What a farmer does at its composter: bakes bread and composts the seeds it has no use for.
>
> <p>Current Java's {@code WorkAtComposter}, which runs each time a farmer uses its workstation -
> here, each time it arrives at the composter during work hours, no more than once every fifteen
> seconds, which is the same cadence. 1.14 baked bread on restock instead; 20w13a (1.16) moved it to
> the composter and added the composting, and the wiki describes the newer behaviour, so that is the
> one followed.
>
> <h2>Bread</h2>
> Three wheat make one bread, at most three loaves a visit, and none once the farmer carries more
> than 36. Bread is the food worth most for breeding (see {@code VillagerFood}), and farmers share
> it, so this is what keeps a village growing - without it wheat only piles up.
>
> <h2>Composting</h2>
> A farmer keeps ten of each kind of seed for replanting and composts the rest, up to twenty items a
> visit, stopping once the composter is full. A full composter is emptied first, the bone meal
> landing on top of it for anyone to take. Current Java stops at level 7 and lets the composter
> ripen on its own; this mod's composter has no ripening step - its last item takes it straight to
> ready - so the farmer fills it to ready and collects next visit.

### `FarmWork`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/FarmWork.java`

> Only farmers tend crops.
>
> <p>In the game, farming is the farmer's job alone. 1.12.2 hands its harvesting goal to a villager
> once, as it spawns or loads, by profession rather than by career - and its farmer profession also
> covers the fisherman, the shepherd and the fletcher. So all four farmed, and a villager that took
> up farming later on never started until the world was reloaded.
>
> <p>Checked on the villager's regular poll, so a change of job is picked up within a second.
>
> <p>A farmer's goal is this mod's {@link EntityAIFarm}, which farms by 1.14's rules - see there.
> One still holding 1.12.2's own goal has it swapped on the same poll.

### `JobSite`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSite.java`

> A villager's claim on a workstation.
>
> <h2>Where claims are kept</h2>
> Each villager records its own claim in the data this mod already keeps on it, and
> {@link JobSiteTickets} - 1.14's job-site tickets - decides who is allowed one: a workstation has
> at most one holder per dimension, saved with the world.
>
> <p>Claims used to be kept on the villagers alone, with a block counted as taken if a villager near
> the one searching had recorded it. That missed every owner that was asleep or wandering beyond the
> search radius, or sitting in a chunk that was not loaded, and nothing ever noticed two villagers on
> one block afterwards - which is how villagers came to share workstations.

### `JobSiteAttacher`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteAttacher.java`

> Gives every villager the go-to-work behaviour as it enters the world.
>
> <h2>Adding rather than replacing</h2>
> {@code EntityLiving.tasks} is public, so the goal can simply be appended - no reflection, and no
> touching what is already there. That matters in a large pack: villagers arrive with AI from
> vanilla and from every mod that has had an opinion about them, and this contributes one more goal
> without disturbing the order of the rest.
>
> <p>The priority is deliberately low. Fleeing zombies, trading with a player and breeding all
> matter more than walking to a lectern, and a villager that ignored a player to go to work would be
> worse than one that never worked at all.

### `JobSiteClaims`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteClaims.java`

> Claiming a workstation, and taking the job it offers.
>
> <h2>Why this is not part of the walking goal</h2>
> It was, and it made villagers wildly inconsistent: two standing beside a free cauldron would
> ignore it for minutes, then one would suddenly take it.
>
> <p>The cause is that claiming was done inside {@code shouldExecute} on the goal that walks to
> work, which reserves the movement mutex at priority 8. {@code EntityAITasks} does not ask a goal
> whether it wants to run while a goal of the same or better priority holds a mutex it overlaps -
> and a villager has eight of those competing for movement: four flee-from-monster goals at
> priority 1, going indoors at 2, the two door goals at 3 and 4, staying near home at 5, mating at
> 6, following a golem at 7. Whether a villager could even be <em>asked</em> about work therefore
> depended on the time of day, the weather, whether a monster or a golem was nearby, whether it had
> strayed from its home radius, and whether it was mating season.
>
> <p>None of that has anything to do with claiming a workstation. A claim is bookkeeping - it writes
> a position into the villager's data - and a villager already standing next to a workstation does
> not need to move at all, so making it compete for the right to move was wrong in the first place.
>
> <p>So claiming runs here, on the villager's own tick, and {@link EntityAIWorkAtSite} is left to do
> only what it is actually for: walking to a workstation already claimed.

### `JobSiteRegistry`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteRegistry.java`

> Which block a villager of a given career goes to work at.
>
> <h2>What 1.14 does</h2>
> Every profession has a point-of-interest block - a librarian works at a lectern, a fisherman at a
> barrel - and a villager that cannot reach its workstation cannot restock. That is the whole reason
> workstations matter: they turn restocking from something that happens on a timer into something a
> village has to be built for.
>
> <p>1.12.2 has no point-of-interest system at all, so the mapping lives here and is checked
> directly against the world.
>
> <h2>Keyed on career</h2>
> As with textures and trade tiers, it is 1.12.2's <em>career</em> that lines up with a 1.14
> profession - one 1.12.2 profession covers up to four of them, and a farmer and a fisherman do not
> share a workstation.
>
> <h2>Only what exists</h2>
> An entry naming a block that is not installed is skipped, and a career left with no workstation
> at all is not gated - it restocks freely. That matters, because gating a career on a block that
> does not exist would recreate the permanently-stuck villager this mod set out to fix.
>
> <h2>More than one block per career</h2>
> A career may be listed against any number of blocks, and a villager of that career works at
> whichever of them it reaches first. A block still offers exactly one career, because an
> unemployed villager arriving at it has to become something. This is what lets another mod's
> barrel employ a fisherman alongside this mod's own - see {@link FutureMc}.
>
> <p>The mapping is configurable, so a pack can point a career at any blocks it likes.

### `JobSiteWork`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteWork.java`

> Whether a villager may restock, and whether it has reason to go to work.
>
> <h2>The gate</h2>
> In 1.14 restocking happens inside the task that walks a villager to its workstation, so reaching
> the workstation is a precondition rather than a check - a villager that cannot get to its lectern
> simply never runs the code that refills its trades. This applies the same rule explicitly.
>
> <h2>Why it fails open</h2>
> A career with no workstation registered is not gated. Most of 1.14's workstations are blocks this
> mod has not added yet, and gating a librarian on a lectern that does not exist would leave it
> permanently sold out - which is precisely the bug this mod was written to fix. As blocks are
> added and mapped, their careers become gated on their own; nothing here needs changing.
>
> <p>The same reasoning covers a villager whose workstation was destroyed: it reverts to restocking
> freely until it finds another, rather than being stranded by a broken block.

### `LongPathFinder`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/LongPathFinder.java`

> The game's path search, with 1.14's budget instead of 1.12's.
>
> <h2>Why villagers could not find their way home</h2>
> 1.12's {@code PathFinder} stops after looking at 200 nodes, whatever the distance it was asked about.
> That is plenty for a zombie chasing a player across a field and nowhere near enough to cross a
> village: a route that turns through a door, round a well and up a path between houses spends its 200
> nodes long before it gets anywhere, and the search hands back the closest point it reached instead.
> A villager forty blocks from its bed was asking for a path it could never be given.
>
> <p>1.14 fixed exactly this. Its navigator builds its path finder with a budget of the follow range
> times sixteen ({@code PathNavigator}: {@code getPathFinder(floor(FOLLOW_RANGE * 16))}), which for a
> villager's 48 blocks is 768 nodes, and its villagers cross their villages without trouble.
>
> <p>It uses 1.12's heap and the villager's own node processor (with its door and water settings),
> with 1.14.4's search on top: its budget, costs, heuristic and stopping rule (see {@link #search}).
> It is used for the paths this mod asks for (to a workstation, a bed or the bell), never for
> vanilla's own goals, so a villager wandering about costs exactly what it did before.

### `MasonCareer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/MasonCareer.java`

> The mason, 1.14's stonecutter villager, which 1.12.2 has no equivalent of.
>
> <h2>Why a career and not a profession</h2>
> 1.12.2 files what 1.14 calls a profession one level down, as a career. Twelve of the thirteen line
> up already; the mason is the one that does not exist. Adding it as a career under the existing
> smith profession means every part of this mod keeps working unchanged - the outfit lookup, the
> texture suppressor and the trade tier logic all key on career names and all recognise it
> immediately. A new profession would have to be taught to each of them separately, and would render
> without the biome clothing every other villager wears.
>
> <p>The smith is the natural home: it already covers the armorer, weaponsmith and toolsmith, and a
> mason is the same kind of tradesman.
>
> <h2>Trades</h2>
> Taken from 1.14's own {@code VillagerTrades} rather than transcribed, with 1.12.2's item forms -
> the stone variants are metadata on one block here, where 1.14 gives each its own.
>
> <p>1.14 offers a villager at most two trades per level and picks them at random from a longer
> list; 1.12.2 adds every entry it is given. Tiers with a wide choice - the stone variants, and the
> thirty-two terracottas - are therefore wrapped in {@link OneOf} so a mason ends up with a couple
> of trades per tier rather than dozens.

### `MobGriefingExemption`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/MobGriefingExemption.java`

> Villagers farming and picking up food with the {@code mobGriefing} gamerule off, when
> {@code jobs.ignoreMobGriefing} says so.
>
> <h2>Why the gamerule stops them</h2>
> In 1.12.2 and in current Minecraft alike, a villager may only harvest, replant or pick items up
> while {@code mobGriefing} is on. Plenty of worlds turn it off to keep creepers from blowing holes
> in things, and their farmers then stand beside ripe fields doing nothing - which looks like a bug
> in this mod, and is the vanilla rule.
>
> <h2>Why not just answer yes to the gamerule for villagers</h2>
> Forge lets a mod overrule the gamerule for one entity, but that answer goes to every question
> asked of it, and one of those is whether a mob landing on farmland tramples it. Saying yes for
> villagers would let them flatten the very fields they are meant to be tending. So the two things
> this is for are let through by name instead: the farming goal asks {@link #allowsFarming}, and
> the item pickup 1.12.2 skips is done here, the same way it does it.

### `PoiTickets`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/PoiTickets.java`

> Who holds each workstation and each bed: 1.14's point-of-interest tickets, one per block.
>
> <h2>Why claims stopped being only on the villager</h2>
> Claims used to live on the villagers alone, and a block counted as taken if a villager <em>near the
> one searching</em> had recorded it. That only sees owners that are loaded and close: one asleep in a
> bed across the village, wandered off past the search radius, or standing in a chunk that has not
> loaded yet was invisible, its workstation or bed looked free, and a second villager took it. Nothing
> ever noticed afterwards, so the two then shared it for good - for a bed, whoever got there first
> slept and the other stood beside it, gave it up, and went looking for one at bedtime.
>
> <p>So each dimension keeps the 1.14 rule in one place: a job site (any workstation) and a home (a
> bed, keyed on its head) each have at most one holder, by UUID, saved with the world. A villager may
> only claim a block nobody holds, and a villager carrying a claim the register gives to someone else
> loses it - which is how old saves that already have two villagers on one block sort themselves out:
> the first of them to be asked keeps it, and the others look for another without losing anything
> else for it.
>
> <p>The villager still records its own claim as before; this only decides who is allowed one.

### `SpawnSource`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/SpawnSource.java`

> Notices villagers a player made with a spawn egg or a bare {@code /summon}.
>
> <h2>Why it matters</h2>
> Those villagers are always unemployed in the current game until they claim a job site. 1.12.2
> instead rolls them a random profession as they appear, one time in six a nitwit - and a nitwit
> never takes a job. So without this, a player placing villagers from eggs got a nitwit every so
> often, which the current game never does. Nitwits come from villages, and from curing zombie
> villagers that were nitwits.
>
> <p>Neither path has an event of its own, so the moment is caught from the outside: the egg use or
> the command is noted, and a villager joining that same world on that same tick is the one it made.
> A {@code /summon} that gives the villager data of its own skips the random roll, so whatever
> profession it names is the player's choice and is left alone.

### `UnreachableSites`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/UnreachableSites.java`

> Workstations a villager has tried and failed to get to, remembered briefly.
>
> <h2>Why remembering matters</h2>
> Without it a villager picks the nearest workstation, fails to reach it, gives the claim up, and
> then picks the same one again - because it is still the nearest. That is a loop, and it is what
> kept villagers walking at a blocked door for minutes on end.
>
> <p>So a failure is remembered for long enough that the next search passes over it and looks at the
> next one out. A few rounds of that and the villager settles on something it can actually walk to.
>
> <h2>Why it is forgotten again</h2>
> The reason a workstation was unreachable is usually temporary - a door someone barricaded, a
> villager asleep in the way, a path that happened not to solve. A permanent blacklist would leave a
> villager refusing a workstation long after the wall in front of it came down. A minute is long
> enough to stop the loop and short enough that clearing the way is noticed.
>
> <p>Kept in memory rather than on the villager. This is a note about a failed attempt, not
> something about the villager worth saving - and forgetting it all when the game restarts just
> means everyone tries once more, which is the right behaviour anyway.

### `WorkPathing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/WorkPathing.java`

> Lets a villager path further than usual, but only to its workstation, its bed or the bell.
>
> <h2>Why the follow range is left alone</h2>
> Follow range is what {@code PathNavigate.getPathSearchRange} returns for <em>every</em> path an
> entity asks for, so a villager given a permanently large one searches a far larger volume every
> time it wanders, heads indoors, flees a zombie or follows a golem. In a village with a lot of
> villagers everything then moves in jerks.
>
> <p>So the long reach never goes on the attribute. These paths are searched by {@link LongPathFinder}
> with the range passed in directly, and every other goal searches the distance it was written for.

### `WorkstationIndex`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/WorkstationIndex.java`

> Where the workstations are, kept per chunk so a villager can be asked about a wide area cheaply.
>
> <h2>Why an index and not a search</h2>
> A villager looking for work used to read the world block by block, which puts a hard ceiling on how
> far it can see: the cost is the volume, so doubling the reach costs eight times as much. That
> ceiling is what left villagers in a large village jobless - the nearest free workstation was simply
> beyond what they could afford to look at.
>
> <p>1.14 has the same problem and solves it by not searching at all. Its {@code
> PointOfInterestManager} records where every point of interest is as chunks are generated, and a
> villager acquiring a job site queries that index rather than the world - which is exactly why 1.14
> can reach 48 blocks without it costing anything. This is that idea, in the smallest form that
> answers the one question asked of it: which workstations are in this chunk.
>
> <p>With that, reach costs nothing worth measuring. A search at 48 blocks looks at 49 chunks and
> reads a short list from each, instead of reading a hundred thousand blocks.
>
> <h2>How it stays honest</h2>
> A chunk is scanned the first time anybody asks about it and the answer kept. It is thrown away when
> the chunk unloads, when a workstation is placed or broken in it, and in any case after a while - so
> a workstation that appeared by some route this does not watch, a piston or another mod's doing, is
> picked up within a minute rather than never.
>
> <p>Being wrong is survivable in both directions, which is what makes the caching safe. An entry
> that lingers after its block is gone hands a villager a claim that {@link JobSite#validated} throws
> out on the next tick, and it looks again. An entry not yet noticed only means a villager waits.
>
> <p>Deliberately not a record of <em>claims</em>: those stay on the villagers themselves, for the
> reasons in {@link JobSite}. This is a cache of what the world contains, which is a fact the world
> can be re-read for at any time, and so it never needs saving or migrating.

无类级注释：`JobSiteTickets`

## com.canoestudio.retrofuturevillageandpillage.lookfeel

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/lookfeel/LookAndFeel.java`

> 1.14's look and feel: the changes 1.14 made beyond its content. Backport Core owns every piece only one
> version can have at a time (panorama, splash list, world-loading screen, options screens, F3 keys) and shows
> the newest installed version's; this class declares 1.14, 1.14.1 and 1.14.2 installed and hands Core what stays
> this mod's: the village panorama (1.14.4's six faces from the asset index, which override the jar's 1.13 ones)
> and the jar's {@code panorama_overlay.png} (1.13's gradient, unchanged).
>
> <p>Since Backport Core 1.4.7, Core itself has 1.14's other pieces, whichever backport is installed: the splash
> changes, Mouse Settings' Scroll Sensitivity and Discrete Scrolling (still {@code retrofuturevillageandpillage:} ids, so saved
> values carry over) with the hotbar scroll, 1.14.1's F3 + N and F3 + Esc, 1.14.2's F3 server chunk line, the title
> screen's Accessibility icon, the startup screen's {@code mojang.png} and vanilla's text as 1.14.4 words it. Core
> builds 1.14's Accessibility Settings and Mouse Settings screens, the world-loading grid, the pause menu's feedback
> row, Use VBOs' removal and Text Background Opacity by version, as before.

## com.canoestudio.retrofuturevillageandpillage.mechanics

### `Cartography`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/Cartography.java`

> The map icons current Java's cartographer maps carry (today's {@code MapDecorationTypes}), added through Backport
> Core in pre-init on both sides so a server and its clients number them the same.

### `CrouchSync`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/CrouchSync.java`

> The short crouch and crawling have to be the same on the server and on each player's own client, which both work
> the pose out (a 1.5 box on one side and 1.65 on the other is a player the server keeps pulling back). The server's
> {@link ModConfig.Mechanics#shortCrouch} and {@link ModConfig.Mechanics#crawling} count: they are sent to each player
> who joins, and again if they change. A client on a server without this mod never hears them and keeps 1.12.2's
> crouch, with no crawling from this mod. The packet is the short crouch's boolean, then (since 2.8.2) crawling's: a
> 2.8.1 client reads the first and ignores the rest.

### `EntityAIRaidBreakDoor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/EntityAIRaidBreakDoor.java`

> 1.14's {@code VindicatorEntity.BreakDoorGoal}: a vindicator in a raid breaks a wooden door in its way, on Normal and
> Hard (1.12.2's {@code EntityAIBreakDoor} breaks only on Hard, and only zombies have it). 240 ticks, as
> {@code BreakDoorGoal}'s floor ({@code max(240, 6)}); started on one try in ten, as 1.14's {@code nextInt(10)}.

### `Mechanics`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/Mechanics.java`

> 1.14's changes to things 1.12.2 already has (and 1.18's illagers), each behind its setting in
> {@link ModConfig.Mechanics}. Everything here is an event or a task added to a mob; the three that need a patch (the
> crouch's eyes, map icons and torches on panes) are Backport Core's, switched on from {@link #preInit}.

### `MechanicsSounds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/MechanicsSounds.java`

> 1.14's sounds for things 1.12.2 has: the six note block instruments (19w09a) and the parrot's pillager and ravager
> imitations (19w11a). 1.14 also had parrots imitate pandas; 1.15 (19w41a) took that out, so it is not here.

### `ModernRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/ModernRecipes.java`

> 1.14's (18w43a) recipe changes to vanilla's own, as current Java still has them:
>
> <ul>
>   <li>Rabbit stew (both mushrooms) and beetroot soup are shapeless. Vanilla's recipes are replaced under their own
>       names, so the advancements that unlock them still do.</li>
>   <li>A carpet is dyed in the grid: one dye and one carpet of another color make one carpet of the dye's color
>       ({@code dye_<color>_carpet}). The dye is any of its color in the ore dictionary, so this mod's black, blue,
>       brown and white dyes work too.</li>
> </ul>

### `ModernSiege`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/ModernSiege.java`

> 1.14's zombie siege ({@code VillageSiege}, unchanged through today's game), in place of 1.12.2's in the overworld.
>
> <p>1.12.2's siege needs a door village of at least 10 doors and 20 villagers, and spawns inside its radius. 1.14's
> comes for any player standing in a village ({@code isVillage}: within a section of a claimed bed, workstation or
> bell; here {@link RaidVillages#isVillage}, which also counts 1.12.2's door villages), outside mushroom fields: at
> midnight one night in ten, it picks a spot 32 blocks from the player and spawns 20 zombies there, one every 3
> ticks, each on the surface within 8 blocks of the spot, in the village, where a zombie could spawn.
>
> <p>Swapped in for {@code WorldServer.villageSiege} when the overworld loads; with the setting off it runs 1.12.2's.

### `Parity114`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/Parity114.java`

> Smaller 1.14 changes to vanilla mobs and blocks, each from the matching 1.14 (or 1.15.2) code:
>
> <ul>
>   <li>Wolves hunt foxes, as they hunt sheep and rabbits ({@code WolfEntity.TARGET_ENTITIES}).</li>
>   <li>A blaze needs to see its target to throw fireballs or strike (1.14.3, {@code BlazeAttackGoal}).</li>
>   <li>Villagers sweat during a raid: one tick in a hundred, splash drops about them ({@code VillagerEntity},
>       entity event 42).</li>
>   <li>A skeleton or zombie horse spawn egg used on one makes a foal (19w08a; 1.12.2's undead horses have no
>       child to make).</li>
>   <li>A dispenser shears the sheep in front of it (18w43a, {@code ShearsDispenseBehavior}).</li>
>   <li>An arrow rings a bell it hits on a proper side ({@code BellBlock.onProjectileHit}).</li>
>   <li>A flaming arrow a shield blocks does not set the holder on fire (1.14.3; {@code AbstractArrowEntity}
>       puts the fire back when the hit fails).</li>
>   <li>A banner with more than six patterns cannot be copied in the crafting grid, the Ominous Banner among them
>       (19w12a, {@code BannerDuplicateRecipe}).</li>
> </ul>

### `SugarCane`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/SugarCane.java`

> Sugar cane breaks one segment at a time, as since 1.14: a cane that loses what holds it up breaks a tick later
> ({@code SugarCaneBlock.updateShape} schedules a tick, {@code tick} calls {@code destroyBlock}), so a column comes
> down from the bottom one segment a tick, each with its break particles. 1.12.2's {@code BlockReed.neighborChanged}
> drops it at once, and the whole column with it in the same tick.
>
> <p>No patch: a neighbor update that would reach a cane that can no longer stay is cancelled and sent again here,
> in vanilla's order, with that cane given a tick instead. The block passed along is the one now at the changed
> position (Forge's event does not say which was there before), which only differs for a block that gives power.
> Unloaded with its chunk before its tick, a cane still breaks on its own next random tick, as in 1.12.2.

### `Targeting`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/Targeting.java`

> Who a mob may pick as a target, as current Java decides it, for 1.12.2's {@code EntityAINearestAttackableTarget}.
>
> <ul>
>   <li>1.18 (21w37a, ravagers 1.18-pre8): illagers and ravagers never target a baby villager ({@code AbstractIllager.canAttack},
>       the ravager's own predicate).</li>
>   <li>1.14 (19w08a): {@code TargetingConditions} scales a mob's follow range by the target's visibility
>       ({@code LivingEntity.getVisibilityPercent}): invisible, 0.7 x its armor cover (at least 0.1); sneaking 0.8;
>       wearing the looker's own head 0.5; never under 2 blocks. 1.12.2 does this only for players found through
>       {@code getNearestAttackablePlayer}, so guardians (which target any living thing) saw invisible players and
>       zombies and illagers saw invisible villagers.</li>
> </ul>

### `VanillaAdvancements`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/VanillaAdvancements.java`

> 1.14's additions to two vanilla advancements (19w12a), the family's way (Caves &amp; Cliffs' and the Nether
> Update's {@code VanillaAdvancements}): <i>Two by Two</i> ({@code husbandry/bred_all_animals}) also needs a fox, a
> cat and a panda bred (criteria {@code minecraft:fox}, {@code minecraft:cat}, {@code minecraft:panda}), and <i>A
> Balanced Diet</i> ({@code husbandry/balanced_diet}) sweet berries and suspicious stew eaten. 1.12.2 cannot add to
> another namespace's advancement file, so the loaded advancements get the criteria by reflection whenever the
> server has loaded new ones (start, {@code /reload}), and players' progress is read again so their listeners
> include them. Each is added only while its animal or food is in the game: this mod's, or Future MC's where that is
> the copy kept. Criteria other mods add the same way are kept.

## com.canoestudio.retrofuturevillageandpillage.mechanics.client

### `GuiBookEditor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/client/GuiBookEditor.java`

> The book and quill editor as 1.14 (18w43a) rewrote it ({@code BookEditScreen}): a cursor that moves with the arrow
> keys, Home and End (Ctrl for the page) and the mouse; Shift and dragging select; Ctrl+A, C, X and V; Ctrl+Backspace
> and Ctrl+Delete take a word; a double click selects a word and a third the page; Page Up and Page Down turn pages;
> and a book holds 100 pages (1.12.2: 50).
>
> <p>It edits and signs exactly as 1.12.2's {@code GuiScreenBook} does, with the same {@code MC|BEdit} and
> {@code MC|BSign} messages, so a server needs nothing to accept it. A page holds what fits in the 116 x 128 text
> area, under 256 characters.
>
> <p>Sign names the book on the editor's own page as 1.14 does; at 1.21.6 or later (Core's menus look) it opens
> {@link GuiBookSign} instead, as 1.21.6 does.

### `GuiBookSign`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/client/GuiBookSign.java`

> The book's signing screen as 1.21.6 split it out of the editor ({@code BookSignScreen}, as in 26.3): the title in a
> borderless box centered on the page (15 characters), "by" the player, the warning, and Sign and Close / Cancel. Cancel
> goes back to the editor and keeps the title; Escape closes both without saving; Enter signs once the box holds text.
> Signing is the editor's {@code MC|BSign}.

### `HorseArmorClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/client/HorseArmorClient.java`

> 1.14 (19w08a) draws horse armor as a layer over the horse ({@code HorseArmorLayer}) where 1.12.2 bakes it into the
> horse's texture: so the armor no longer turns red with the horse when it is hurt, and an invisible horse's armor
> still shows.
>
> <p>1.12.2 bakes the texture each armor type names; with {@link ModConfig.Mechanics#horseArmorLayer} on at start-up,
> iron, gold and diamond name none here (their texture is kept for the layer), so the baked texture is the bare
> horse and {@code flora.client.LayerLeatherHorseArmor} draws the armor, as it already draws leather. The textures
> stay 1.12.2's: 1.14's are laid out for 1.14's horse model.

无类级注释：`MechanicsClient`

## com.canoestudio.retrofuturevillageandpillage.migrate

### `FutureMcPairs`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/FutureMcPairs.java`

> This mod's part of Backport Core's Future MC table: which of this mod's blocks and items stand in
> for Future MC's, where the names alone don't say.
>
> <p>Core does the converting - {@code /futuremc}, and worlds Future MC has been taken out of (its
> {@code migrate} package). A Future MC block becomes this mod's block of the same name unless it is
> renamed here; what each metadata value meant is in {@code migration/futuremc_states.json}, written by
> {@code /futuremc dump} on a server with Future MC 0.2.21 installed.

### `ItemFutureMcStandIn`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/ItemFutureMcStandIn.java`

> Future MC items, in a world Future MC has been removed from, that can't simply be renamed.
>
> <p>Forge can point an old item name at one new item, keeping its damage value. That's wrong for
> two kinds of Future MC item:
> <ul>
>   <li>its one dye item, white, blue, brown and black by damage, where this mod has four items;</li>
>   <li>its six bark woods, each its own item, which are 1.12.2's logs, one item with the wood in
>   the damage value.</li>
> </ul>
> Each of those names points at a stand-in here instead. A stand-in looks and is named like what it
> stands for, works in recipes as that (the dyes as dyes, the woods as logs), and turns into it the
> moment it's in a player's inventory; {@code /futuremc} and the chunk conversion turn the ones in
> containers straight into the real thing. None is in a creative tab or has a recipe: nothing makes
> one except loading such a world.
>
> <p>The behaviour is Backport Core's {@link StandInItem}; what each one stands for is this mod's. The
> registry names ({@code retrofuturevillageandpillage:future_mc_*}) are in worlds already: never rename them.

### `ItemOminousBottleStandIn`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/ItemOminousBottleStandIn.java`

> Ominous bottles that Village &amp; Pillage 2.2.0 to 2.7.3 made, in a game without Tricky Trials Backport (or
> Deeper Depths), which owns ominous bottles now.
>
> <p>Registered under the old item's name, {@code retrofuturevillageandpillage:ominous_bottle}, only while no other bottle is
> there, so every stack a world holds loads as this and keeps its count and level (metadata 0-4). With Tricky Trials
> added later, the name is missing again and {@link OminousBottles} points it at Tricky Trials' bottle. It is named
> and drawn as an ominous bottle and does nothing else; nothing makes one except loading such a world.

### `OminousBottles`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/OminousBottles.java`

> The ominous bottle, which 1.21 added and which Tricky Trials Backport owns since its 1.0.1 (Backport Core 1.4.5's
> ownership table). Village &amp; Pillage 2.2.0 to 2.7.3 had its own, {@code retrofuturevillageandpillage:ominous_bottle}
> (metadata 0-4 = Bad Omen I-V, as Tricky Trials' and Deeper Depths'), and worlds still hold it.
>
> <ul>
>   <li><b>With Tricky Trials' bottle</b> (installed, trials on), captains drop it (1.21) and the old name is
>   pointed at it (Forge's {@code MissingMappings}): the same item and metadata, so every stack keeps its count and
>   level wherever it is.</li>
>   <li><b>Without it, with Deeper Depths</b>, the old name is pointed at Deeper Depths' bottle, the same way.</li>
>   <li><b>With neither</b>, {@link ItemOminousBottleStandIn} takes the old name, so old bottles keep their count
>   and level and become Tricky Trials' the day it is added. It is named and drawn as an ominous bottle and does
>   nothing else: Village &amp; Pillage alone has 1.14's raids, where captains give Bad Omen and there is no
>   bottle.</li>
> </ul>
> Which bottle is there is read from the registry itself, at the lowest priority of the item event, so a Tricky
> Trials with its trials switched off counts as no bottle.

## com.canoestudio.retrofuturevillageandpillage.migrate.client

### `MigrateClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/client/MigrateClient.java`

> Draws each stand-in for a removed Future MC item as what it stands for, and old ominous bottles as ominous bottles.

## com.canoestudio.retrofuturevillageandpillage.network

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/NetworkHandler.java`

> This mod's network channel.
>
> <p>Two messages server to client, both about villagers: the client is told what a villager's
> experience is, and never asked to report or change anything. Nothing a client says can influence
> trading, which is the part worth keeping one-directional.
>
> <p>One message goes the other way, and it is not about villagers at all - it carries the text
> someone typed into a draft book on a lectern, which has to originate on the client because that is
> where the typing happens. It is checked on arrival rather than trusted; see
> {@link PacketLecternEdit}.

### `PacketLecternEdit`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketLecternEdit.java`

> The text of a draft book being written on a lectern.
>
> <h2>Why this needs a message of its own</h2>
> Vanilla already has one - {@code MC|BEdit} - and it cannot be used here, because it writes to
> whatever the player is holding. A book on a lectern is not held by anyone, which is the whole point
> of it being on a lectern, so the target has to be named explicitly.
>
> <p>This is the only message in this mod that travels client to server, so it is the only one whose
> contents a modified client controls. It is treated accordingly: the block has to be a lectern, the
> player has to have it open, they have to be close enough and allowed to build, and the book has to
> still be a draft. The size limits are vanilla's own for the same reason vanilla has them - a page
> list is otherwise a way to make the server store an arbitrary amount of text.

### `PacketRefillTrade`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketRefillTrade.java`

> Asks the server to load the selected trade's cost into the merchant's input slots.
>
> <h2>Why this is a packet and not a handful of clicks</h2>
> It used to be clicks. The screen moved the items itself, through the same
> {@code windowClick} path a player uses by hand - pick a stack up, put it down in the slot - which
> has the advantage of needing no server code at all, and one fatal disadvantage: it is not atomic.
>
> <p>Every click is a packet the server answers in its own time, and it answers by checking that the
> slot held what the client thought it held. A player shift-clicking the result slot to trade in
> bulk is sending clicks of their own against the same container at the same time. Interleave the
> two and the server finds a slot it does not recognise, rejects the transaction and re-sends the
> whole container - and the trade the player was making quietly does not happen. Nothing is broken
> afterwards, which is what makes it so confusing to watch: the trade simply refuses.
>
> <p>1.14 does not have this problem because its refill is not clicks. {@code MerchantContainer}
> moves the items on the server, in one operation, with the player's input never in flight. This is
> that: one request, one atomic move, one container update.

### `PacketTradeList`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketTradeList.java`

> A villager's trade list, sent again to the player whose trade screen is open on it: 26.3's
> {@code sendMerchantOffers} after {@code updateTrades}, so a level's new trades appear without closing the screen.
>
> <p>1.12.2 sends the list once, on {@code MC|TrList}, and its client takes it only while the screen is a
> {@code GuiMerchant} - this mod's own trade screen is not one. So the list goes on this mod's channel and the client
> hands it to whichever merchant screen is open with that window id.
>
> <p>The list is kept as bytes until the client reads it: {@code MerchantRecipeList.readFromBuf} is client-only.

### `PacketVillageOutline`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillageOutline.java`

> The beds of a village, sent to one player so their client can draw them.
>
> <p>Worked out on the server because that is where the index and the villagers' claims live, and
> drawn on the client because that is where a picture can be. Sent once, when asked for, and shown
> for a while - nothing about it refreshes, so a village that changes while the outline is up wants
> the command running again.

### `PacketVillagerData`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillagerData.java`

> Carries a villager's trading experience to the client that is about to open its trade screen.
>
> <p>Everything this mod tracks lives on the server. The client needs the experience total to draw
> the level and progress bar, and vanilla's merchant screen packet has no room for it - 1.12.2's
> {@code SPacketOpenWindow} sends a window id, a type string and a title, and the recipe list
> follows on a separate custom channel. So we send our own.
>
> <p>There is deliberately no entity id in the message. The client never learns which villager a
> merchant screen belongs to: {@code NetHandlerPlayClient.handleOpenWindow} builds a throwaway
> {@code NpcMerchant} stub rather than resolving the real entity, so an id would be useless for
> matching. A player can only have one trade screen open at a time, which makes "the villager the
> player is currently interacting with" an unambiguous target on its own.

### `PacketVillagerLevel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillagerLevel.java`

> Tells a client what level a villager it can see has reached.
>
> <h2>Why this is separate from {@link PacketVillagerData}</h2>
> That one is scoped to an open trade screen and carries no entity id, because the client never
> learns which villager a merchant screen belongs to - vanilla hands it a throwaway stub. The level
> badge has the opposite requirement: it has to be drawn on every villager in view, whether or not
> anyone is trading with them, so each message has to say which villager it is about.
>
> <p>Sent when a player starts tracking a villager and again whenever one levels up. Villagers level
> rarely and are tracked once on approach, so this is not periodic traffic.

### `PacketVillagerShake`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillagerShake.java`

> Tells nearby clients that a villager is shaking its head.
>
> <p>1.14 keeps a head-shake countdown on the villager as synchronised entity data. 1.12.2's
> villager has no such field and no room to add one, so the start of a shake is sent instead; the
> client counts the 40 ticks down itself. Sent only when a villager refuses a player, at most once
> per shake.

### `PacketVillagerSleep`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillagerSleep.java`

> Tells nearby clients that a villager has got into or out of bed.
>
> <p>Sleeping is server-side state with no route to the client of its own - it lives in the
> villager's Forge data, which is never transmitted - and it has to reach the client because that
> is where the villager is drawn lying down. 1.14 has no such packet because sleeping is a pose on
> the entity itself, synchronised like any other; 1.12.2 has no pose to use.
>
> <p>Sent only when a villager falls asleep or wakes, which is twice a day per villager.

## com.canoestudio.retrofuturevillageandpillage.raid

### `BellHearing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/BellHearing.java`

> Which villagers heard a bell, and when: 1.14's {@code HEARD_BELL_TIME} memory.
>
> <p>Kept in memory only, as 1.14 keeps it. Hiding lasts fifteen seconds; a villager saved halfway
> through and loaded again simply comes out, which is what it would have done anyway.

### `EntityAIGiveHeroGifts`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/EntityAIGiveHeroGifts.java`

> A villager giving a Hero of the Village something: 1.14's {@code GiveHeroGiftsTask}.
>
> <p>A hero in sight gets walked up to and, once within five blocks and a second has passed, thrown
> a gift - what its profession's loot table says, a poppy from a baby, wheat seeds from a villager
> with no job. Then nothing more for 30 seconds to five minutes and a half, as in 1.14.
>
> <p>With Raids Backport running, its villagers already give gifts. This only gives them for the
> careers it has none for - the mason, which is this mod's - so nobody is given two.

### `EntityAIRaidResponse`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/EntityAIRaidResponse.java`

> A villager living through a raid, or hiding from a bell: 1.14's PRE_RAID, RAID and HIDE
> activities, as one goal.
>
> <ul>
>   <li><b>Hide</b> - the bell was rung, with no raid on. Go to a bed within 32 blocks and
>       stay there for fifteen seconds ({@code HideFromRaidOnBellRingTask}, {@code ExpireHidingTask}).</li>
>   <li><b>Pre-raid</b> - a raid has begun but no raider has arrived. Gather at the bell, a little
>       quicker than walking, and ring it now and then when standing by it ({@code RingBellTask}).</li>
>   <li><b>Raid</b> - the raiders are here. Go to a bed within 24 blocks and stay
>       ({@code FindHidingPlaceDuringRaidTask}).</li>
>   <li><b>Victory</b> - come out under the open sky, jump about and set off fireworks
>       ({@code GoOutsideAfterRaidTask}, {@code CelebrateRaidVictoryTask}).</li>
> </ul>
>
> <p>Below panicking and above sleep: a villager runs from a pillager in its path, and a raid gets
> it out of bed. A villager with no bed in reach hides under the nearest roof instead, as it does at
> night.
>
> <p>Nothing is counted in {@link #shouldExecute}: whether to act is read from the raid and the
> bell each time, so a villager this goal is not asked about loses nothing.

### `ModEffects`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/ModEffects.java`

> Bad Omen, Raid Omen and Hero of the Village.
>
> <p>Registered whatever raid system is in use, so a world that has had them never finds an effect
> missing. Bad Omen from other mods counts too - Deeper Depths and Raids Backport each register one -
> so an omen picked up from any of them starts this mod's raids.

### `OminousBanner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/OminousBanner.java`

> 1.14's ominous banner, which raid and patrol captains wear.
>
> <p>Every pattern it uses is already in 1.12.2: rhombus, bottom stripe, centre stripe, border,
> middle stripe, top half and roundel, on white, by their 1.12.2 hash names.

### `RaidCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidCommand.java`

> {@code /raid start [level] [x y z] | stop [x y z] | status | patrol [x y z]} - this mod's raids, by hand.
>
> <p>{@code start} does what a Raid Omen running out does: starts a raid on the village there, or
> raises the one already there by that many levels. Only when this mod runs the raids.

### `RaiderData`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaiderData.java`

> What a raider remembers about its raid: 1.14's {@code RaidId}, {@code Wave} and leader flag.
>
> <p>Kept in the entity's Forge data, so any mob can be a raider - 1.12.2's own illagers and
> witches, and any other mod's - without this mod owning its class. Saved with the entity, so a
> raider whose chunk unloads mid-raid rejoins when it loads again, as in 1.14.

### `RaiderGoals`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaiderGoals.java`

> What any mob does while it is a raider: 1.14's {@code AbstractRaiderEntity} goals, added to
> mobs that were never written for raids.
>
> <ul>
>   <li>{@link MoveTowardsRaid} - head for the village until inside it (priority 3).</li>
>   <li>{@link InvadeHome} - then go from bed to bed looking for villagers (priority 4).</li>
>   <li>{@link CelebrateLoss} - after a defeat for the village, jump about cheering (priority 5).</li>
>   <li>{@link ObtainBanner} - with the wave's captain dead, fetch its ominous banner and lead (priority 1).</li>
>   <li>{@link HealRaiders} - a witch's: now and then throw a helpful potion at a raider (target, priority 1).</li>
> </ul>
>
> <p>All three stand idle for a mob that is not in a raid, so adding them once and leaving them is
> safe - the same mob outside a raid behaves exactly as its own mod wrote it.

### `RaidEvents`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidEvents.java`

> Everything that drives this mod's own raids from outside them.
>
> <ul>
>   <li>A player with Bad Omen in a village gets Raid Omen for 30 seconds, and the raid starts where
>       they were when it runs out - current Java's rule. With {@code raids.raidOmen} off it starts
>       at once, as in 1.14.</li>
>   <li>Killing a captain - a raider wearing the ominous banner, outside a raid - gives Bad Omen, one
>       level more than the killer had, up to V, for 100 minutes, as in 1.14. With Tricky Trials
>       Backport's ominous bottle (1.21, {@link OminousBottles#captainsDropBottles}) a pillager captain
>       outside a raid drops a bottle of a random level, I to V, instead, and no captain gives Bad Omen;
>       drinking it gives this mod's Bad Omen.</li>
>   <li>Raiders saved mid-raid rejoin it as they load, never despawn while in it, and make whoever
>       kills them a hero of the village.</li>
> </ul>
>
> <p>Registered always; every handler stands down unless this mod's raids are the ones in use.

### `RaidManager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidManager.java`

> Every raid in one dimension: 1.14's {@code RaidManager}, saved with the world.
>
> <p>Saved per dimension, as 1.14 keeps a manager per world. The raids' raiders are not saved here:
> each raider remembers its own raid (see {@link RaiderData}) and rejoins when its chunk loads.

### `Raids`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/Raids.java`

> Where villagers find out about raids, raiders and heroes.
>
> <h2>Raiders by name</h2>
> Several mods add pillagers and ravagers, and none of them share a class. 1.14 decides who is a
> raider by a tag of entity types; this does the same by registry name, ignoring whose mod it is: a
> {@code pillager} is a pillager whether it is Raids Backport's or anybody else's. 1.12.2's own
> illagers carry their old names ({@code vindication_illager} and so on), so both spellings count.

### `RaidsBackportRaids`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidsBackportRaids.java`

> Raids Backport's raids, read by reflection.
>
> <h2>Why reflection</h2>
> The mod is optional, so nothing here may name one of its classes where the JVM would have to load
> it. Every member is looked up once, by name, the first time this view is built, and if any of
> them is missing - a renamed method in a later version - the whole view is refused and villagers
> fall back to living without raids. A half-working bridge would be worse than none.
>
> <p>Checked against Raids Backport 1.1.5b.

### `RaidView`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidView.java`

> Whichever raid system is running, as villagers need to see it.
>
> <p>Everything a villager does about a raid - hiding, ringing the bell, celebrating - asks this
> and nothing else, so it is written once and works whether the raids are Raids Backport's or,
> later, this mod's own.

### `RaidVillages`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidVillages.java`

> Where the village is, as 1.14's raids see it.
>
> <h2>1.14's rule</h2>
> A position is in a village when its 16-block section is within one section of a section holding
> an <em>occupied</em> point of interest: a bed someone sleeps in, a workstation someone works at,
> a bell someone meets at. Not doors, which is what 1.12.2's own villages are made of.
>
> <p>Here the claims live on the villagers, so the villagers are asked: every bed and workstation
> claimed by a villager nearby, and every bell with a villager within 48 blocks of it. 1.12.2's
> door village counts as well, so a village whose villagers have no beds still has raids.
>
> <h2>Cost</h2>
> Every raider asks this every few ticks while it walks in, so answers are kept per section for two
> seconds. Villages change on the scale of minutes.

### `VillageRaid`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/VillageRaid.java`

> One raid on one village: 1.14's {@code Raid}, ported.
>
> <p>The timings, the wave table, the spawn rings, the boss bar and the outcome rules are 1.14's.
> What changes is who the raiders are: any mob can be one (see {@link RaiderData}), and the wave
> table names its members by registry name, so a pillager is whichever mod's pillager is installed.

## com.canoestudio.retrofuturevillageandpillage.restock

### `RestockHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/restock/RestockHandler.java`

> Ports 1.14's villager restock rules onto 1.12.2's villagers.
>
> <h2>Why 1.12.2 villagers lock up</h2>
> Vanilla 1.12.2 only ever arms a restock as a side effect of a successful trade. In
> {@code EntityVillager.useRecipe} the countdown is set behind
> {@code if (recipe.getToolUses() == 1 || rand.nextInt(5) == 0)} - so after the first use of a
> trade, every further restock depends on a one-in-five roll. If a villager's trades all reach
> {@code toolUses >= maxTradeUses} without that roll coming up, there is no usable trade left,
> {@code useRecipe} is never called again, the countdown is never armed, and the villager is
> bricked permanently. There is no timer anywhere in 1.12.2 that can rescue it.
>
> <h2>What 1.14 does instead</h2>
> 1.14 moves the decision out of the trade handler and onto a clock, which is what makes it
> robust: {@code canRestock()} is {@code restocksToday < 2 && gameTime > lastRestock + 2400},
> and restocking sets every offer's uses back to zero rather than raising its cap. No roll, no
> dependency on the player trading again, and a hard limit of two restocks per day so it cannot
> be farmed. This class implements exactly that predicate against 1.12.2's
> {@link MerchantRecipe}, whose {@code toolUses}/{@code maxTradeUses} pair is a clean one-to-one
> match for 1.14's {@code uses}/{@code maxUses}.
>
> <h2>Compatibility</h2>
> This runs off {@link LivingEvent.LivingUpdateEvent} and edits the recipe list the villager
> already owns. It does not subclass {@link EntityVillager}, replace entities on spawn, patch
> bytecode, or register anything into {@code VillagerRegistry}. That matters in a large pack:
> mods add villager content by registering professions and careers, and their trades land in the
> same {@code buyingList} this reads, so they get restocking for free without this mod ever
> naming them.

### `RestockRules`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/restock/RestockRules.java`

> When a villager is allowed to restock.
>
> <h2>Why this is not simply part of the restock itself</h2>
> Because two things need the answer, and they used to disagree. Restocking is done by
> {@link RestockHandler} when a villager is at its workstation; walking it there is a separate AI
> goal, and that goal asked a different and much weaker question - "is anything sold out?" - with no
> regard for whether a restock could actually follow.
>
> <p>What that produces is a villager that walks to its workstation, cannot restock, gets released
> by the goal, is picked up by whatever wants to move it next, wanders off, notices its trades are
> still sold out and walks back. Over and over, at walking-to-work speed, until an allowance
> happens to come round. Asking one question from both places is what stops that.

### `WorkSounds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/restock/WorkSounds.java`

> The noise a villager makes when it works at its job site.
>
> <h2>Where this comes from</h2>
> 1.14 plays a work sound when a villager uses its workstation, one per profession
> ({@code entity.villager.work_*}): an armorer's blast furnace crackles, a farmer's composter fills,
> a fletcher whittles at the fletching table, a toolsmith hammers at the smithing table. This mod
> ships those same sound events with 1.14's own files, volumes and pitches.
>
> <p>Picked by the villager's career, as 1.14 picks it by profession. A career 1.14 does not have -
> another mod's - gets its workstation's own sound if it is one of this mod's, or else the noise the
> block makes when struck, which is always of the right material.

## com.canoestudio.retrofuturevillageandpillage.trade

### `BookAnnouncer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/BookAnnouncer.java`

> Says in chat what a villager's new enchanted book trades turned out to be.
>
> <h2>What this is for</h2>
> Rerolling a librarian means breaking and replacing its lectern until the book it offers is the one
> you want. The roll itself is instant; finding out what it rolled is not - it means walking up to
> the villager and opening the trade screen, every single time, and the answer is usually no.
>
> <p>So the result is reported as it happens. The reroll becomes break, replace, read the line that
> appeared, and only walk over when it says something worth walking over for.
>
> <p>Only enchanted books are announced. Every other trade a villager rolls is knowable at a glance
> from what it is selling, and announcing those would bury the one line that mattered.

### `DiscountCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/DiscountCommand.java`

> {@code /discount [radius]} - villagers treat you as the player who cured them.
>
> <p>With no argument it is the villager you are looking at; with a radius it is every villager
> that close. It adds exactly what a cure adds - 20 major and 25 minor positive gossip about you -
> so the discount is the cure discount, no more, and repeating it changes nothing once both are at
> their caps.
>
> <p>It exists to give back a discount a player already earned and lost: a cure that came back with
> the wrong villager's record, or a librarian put back with {@code /librarian}.

### `EnchantedTrades`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/EnchantedTrades.java`

> The enchanted trades, priced as 26.1 prices them.
>
> <h2>26.1</h2>
> 26.1 moved villager trades into data ({@code VillagerTrade}) and with them the enchanting cost: the
> {@code enchant_randomly} and {@code enchant_with_levels} functions that enchant the item leave an
> {@code additional_trade_cost} on it, which the trade adds to what it wants ({@code TradeCost.toItemCost}, clamped
> to 0 to a stack), doubled when the book holds one of {@code #double_trade_price}. In 26.3's
> {@code VillagerTrades}:
> <ul>
>   <li>The librarian's book ({@code enchantedBook}): wants 0 emeralds plus the cost, then a book; one enchantment of
>       {@code #tradeable} (every non-treasure enchantment, both curses, frost walker and mending; not soul speed,
>       swift sneak or wind burst) at a level from its minimum to its maximum; cost
>       {@code 2 + random(5 + level * 10) + 3 * level}; doubled for {@code #treasure}. A book that rolls nothing is
>       discarded ({@code discardItemIfItsNot}).</li>
>   <li>Enchanted gear ({@code enchantedItem}): {@code enchant_with_levels} at 5 to 19 from {@code #on_traded_equipment}
>       (the non-treasure enchantments), the cost being that level, added to the trade's emeralds. An item that comes
>       out with no enchantment is discarded, so the villager draws another trade.</li>
> </ul>
> The numbers are 1.14's; what is 26.1's is the pool, the order of the costs (emeralds, then the book) and the
> discarding. In 1.12.2's terms {@code #treasure} is {@link Enchantment#isTreasureEnchantment()} and
> {@code #tradeable} is every enchantment allowed on books but the three 26.x keeps off them, by name in any mod.

### `ForgiveCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/ForgiveCommand.java`

> {@code /forgive} - makes villagers drop what they hold against you.
>
> <p>With no argument it is the villager you are looking at; with a radius it is every villager
> that close. Only the grudges go - hurting and killing - and only the ones about the player who
> ran it. Goodwill from trading and curing is left exactly as it was.
>
> <p>It exists because a grudge otherwise takes up to ten days to wear off, and because villages
> that lived through the version where grudges added up are still carrying the result.

### `Gossip`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/Gossip.java`

> What a villager thinks of each player, and what that is worth at the till.
>
> <h2>1.14's reputation, in the villager's own data</h2>
> 1.14 keeps this in a {@code GossipManager} per villager: a map of player to a map of
> {@link GossipType} to how much of it has accrued. Reputation for a player is the weighted sum,
> and a villager offers a discount proportional to it. Everything the player does around villagers
> feeds it - trading, hurting one, killing one, curing one of zombiehood - and it wears off daily
> and spreads between villagers who talk to each other.
>
> <p>Stored here in the same compound the rest of this mod's villager data lives in, keyed by player
> UUID and gossip name, which is close enough to 1.14's own save shape to read at a glance:
> <pre>
>   Gossip: { "&lt;player-uuid&gt;": { trading: 8, major_positive: 20 } }
> </pre>
>
> <p>Only the villager holds it, and it dies with the villager - which is 1.14's behaviour and the
> reason curing one zombie villager does not make a whole village cheap on its own. It spreads
> because villagers repeat it to each other, and only the part worth repeating.

### `GossipType`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/GossipType.java`

> The kinds of opinion a villager holds about a player, ported from 1.14's {@code GossipType}.
>
> <p>The numbers are 1.14's, with the cure caps the game has had since:
> <pre>
>   MAJOR_NEGATIVE("major_negative", -5, 100, 10, 10)
>   MINOR_NEGATIVE("minor_negative", -1, 200, 20, 20)
>   MINOR_POSITIVE("minor_positive",  1,  25,  1,  5)   (the game now caps this at 25; 1.14 had 200)
>   MAJOR_POSITIVE("major_positive",  5,  20,  0, 100)   (the game now caps this at 20; 1.14 had 100)
>   TRADING       ("trading",         1,  25,  2, 20)
> </pre>
>
> <p>Reading across: how much a point of it is worth, how much of it can pile up, how much of it
> wears off each day, and how much is lost each time it is repeated to another villager.
>
> <p>The shape of the table is what gives the system its character. Killing a villager is worth five
> times what hurting one is and takes ten days to wear off; trading is worth a single point, caps
> out fast and fades in a fortnight; and being cured of zombiehood is the only thing here that never
> fades at all, because {@code MAJOR_POSITIVE} decays by zero.

### `LevelGate`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/LevelGate.java`

> Applies villager level-ups on 1.14's terms: after the trade screen closes, and only when the
> villager has actually earned one. With trades.tradesUpdateWhileOpen, on 26.3's: at the trade that earns it, the
> new trades appearing on the open screen ({@link TradeScreen}).
>
> <h2>What 1.12.2 gets wrong</h2>
> Both versions share the same reset block in {@code updateAITasks} - count down from 40, then
> unlock a tier of trades and apply a regeneration effect. What differs is when it is armed:
>
> <pre>
> 1.14  onTrade:     if (canLevelUp())                      { timeUntilReset = 40; flag = true; }
> 1.12  useRecipe:   if (toolUses == 1 || rand(5) == 0)      { timeUntilReset = 40; flag = true; }
> </pre>
>
> <p>So in 1.14 the block is a <em>level-up</em>, and the regeneration particles are its cue. In
> 1.12.2 it is an ordinary post-trade event that also happens to hand out a tier of trades, which
> is why particles appeared after a first trade that earned nothing.
>
> <p>Both versions also guard the block with "not currently trading", which is the deferral: the
> countdown cannot expire while the screen is open, so the level-up lands once the player walks
> away. That behaviour is kept here.
>
> <h2>How this works</h2>
> Vanilla's reset is cancelled outright, and the level-up is applied deliberately when the villager
> has both earned it and closed the screen. The applied level is stored separately from experience,
> so experience can keep accruing - and the bar can sit full - while the level itself waits.

### `LevelSyncHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/LevelSyncHandler.java`

> Publishes villager levels to the clients that can see them, for the rank badge.
>
> <p>The level is server-side state with no route to the client of its own - it lives in the
> villager's Forge data, which is never transmitted. The trade screen gets it in its own packet, but
> the badge has to be drawn on every villager in view, so it needs the value before anyone opens a
> screen.
>
> <p>Two moments cover that: when a player starts tracking a villager, and when one levels up.
> Tracking begins as a player approaches and is exactly when the client first needs to draw it;
> level-ups are rare. Nothing here is periodic.

### `LibrarianCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/LibrarianCommand.java`

> {@code /librarian <enchantment> [level] [villager level] [price] [cured]} - spawns a librarian
> that sells the given enchanted book.
>
> <p>For putting back a librarian lost to a bad cure: one that came back as a Sussyberian, or with
> a fresh roll of trades in place of the book it was kept for. It is the librarian a lectern would
> have hired - this mod's first level of trades, at the 1.14 price for the book - with the book
> made the one asked for. A higher villager level unlocks that level's trades too.
>
> <p>It starts with a little experience, as any villager a player has traded with has, so it keeps
> its trades whether or not there is a free lectern nearby; without that, a librarian with no
> workstation loses its job and the book with it. {@code cured} adds the gossip a cure leaves for
> the player who ran the command, so the book comes at the cured price.

### `ModernTrades`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/ModernTrades.java`

> 1.14's trade tables, in 1.12.2's items.
>
> <h2>Source</h2>
> {@code VillagerTrades} from the 1.14.4 sources, entry for entry and in the same order, with the
> few later changes minecraft.wiki documents for current Java applied on top: the librarian's
> bookshelf is 9 emeralds for one rather than 6 for three, an enchanted fishing rod is stocked 3
> like every other piece of enchanted gear.
>
> <h2>Versions</h2>
> Rows carry the version they belong to ({@link TradeVersion}, the newest installed backport's): 1.15's bookshelf
> price (19w45a), 1.17's mason's dripstone, 1.21's cartographer, 26.1's master librarian candles, cake price and iron
> sword stock, 26.4's cake, iron sword and freezing arrows. Enchanted
> books and gear follow the version too ({@link EnchantedTrades}).
>
> <h2>Picking</h2>
> Each level is a pool, and a villager reaching that level takes two different trades from it at
> random - 1.14's {@code addTrades(offers, pool, 2)}. A pool of two or fewer is taken whole. That is
> the whole reason two 1.14 farmers can sell different things, where 1.12.2's career lists give
> every farmer the same trades in the same order.
>
> <h2>Items 1.12.2 does not have</h2>
> A 1.14 item with a 1.12.2 equivalent uses it: cod is raw fish, white dye is bone meal, the stained
> terracottas are one block's metadata. One with no equivalent at all - the crossbow, the campfire,
> the lantern, sweet berries, the turtle scute - is looked up by name from the mods that commonly
> add it, and drops out of its pool when none of them is installed, so the villager simply picks
> from what is left. Nothing here needs another mod.
>
> <p>1.14's own white, black, brown and blue dyes, suspicious stew, leather horse armor and Globe
> banner pattern come from this mod's flora package. With it switched off, a shepherd takes 1.12.2's
> bone meal and the rest for those colors, the leatherworker's horse armor drops out of its pool,
> and the cartographer sells one of this mod's other four patterns in place of the Globe.

### `PriceEngine`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/PriceEngine.java`

> 1.14's supply-and-demand pricing, applied to 1.12.2 trades.
>
> <h2>The formula</h2>
> 1.14 computes a trade's buy price in {@code MerchantOffer.getBuyingStack()} as
> <pre>
>   int i = baseCount;
>   int j = Math.max(0, floor(i * demand * priceMultiplier));
>   count = clamp(i + j + specialPrice, 1, maxStackSize);
> </pre>
> and updates demand on restock in {@code updateDemand()} as
> <pre>
>   demand = demand + uses - (maxUses - uses);
> </pre>
>
> <p>The {@code Math.max(0, ...)} is easy to miss and important: demand can go negative for a trade
> nobody uses, but it never discounts below the base price. Demand only ever makes things more
> expensive or leaves them alone. Discounts in 1.14 come from {@code specialPrice}, which is driven
> by gossip, curing a zombie villager, and Hero of the Village - a separate term, added in
> {@link #applyPrice(EntityVillager, MerchantRecipe, String, int, net.minecraft.entity.player.EntityPlayer)}.
>
> <h2>Why the price is written into the recipe</h2>
> 1.12.2's {@code ContainerMerchant} and {@code InventoryMerchant} match the player's input against
> {@code MerchantRecipe.getItemToBuy()} directly, and the client renders the same stack. There is no
> hook between "the recipe" and "the price shown and charged", so a price that is not physically in
> the recipe would neither display nor be enforced. We therefore rewrite the count on the buy stack
> itself, computing it from a base count recorded in {@link VillagerTradeData} rather than from the
> stack's current value.
>
> <h2>Why the surcharge is not left there</h2>
> A villager's trades are saved into its NBT, so a surcharge sitting in the recipe becomes part of
> the world save. That has two consequences worth avoiding: turning demand pricing off would leave
> prices frozen wherever they last landed, and uninstalling the mod would leave them inflated
> permanently with nothing left to undo them.
>
> <p>So the surcharge is only present while a player is actually trading - written on interact just
> before the trade screen opens, and taken back off once the villager has no customer. At rest,
> which is when a villager is saved, its recipes hold their base prices. Nothing is lost by not
> persisting the surcharge: demand itself is stored separately, and the price is recomputed from it
> the next time someone opens the screen.

### `PricingHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/PricingHandler.java`

> Writes demand-adjusted prices onto a villager's trades at the moment a player opens them.
>
> <h2>Timing</h2>
> {@code EntityPlayer.interactOn} fires Forge's interact hook before calling
> {@code processInitialInteract}, which is what opens the trade screen:
> <pre>
>   EnumActionResult cancelResult = ForgeHooks.onInteractEntity(this, entityToInteractOn, hand);
>   if (cancelResult != null) return cancelResult;
>   ...
>   if (entityToInteractOn.processInitialInteract(this, hand))
> </pre>
> So by the time vanilla builds the recipe list to send to the client, the prices we set here are
> already in place - the player never sees a price change under them, and the container validates
> trades against the same adjusted stack it displayed.
>
> <p>Taking the surcharge back off is deliberately <em>not</em> done from a GUI-close event. It
> happens on the next routine poll once the villager has no customer, which covers closing the
> screen normally along with the cases a close event would miss: disconnecting mid-trade, or the
> chunk unloading while the screen is open.
>
> <h2>Compatibility</h2>
> The handler observes the event and never cancels it or changes its result, so it cannot stop
> another mod's interaction from running. It uses {@link EventPriority#LOWEST} so that any mod which
> <em>does</em> cancel the interaction - a protection mod, say - has already done so, and we skip
> pricing a trade screen that is never going to open.

### `RefusalHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/RefusalHandler.java`

> The "no" a villager gives when it has nothing to trade.
>
> <p>1.14 answers a right-click from a villager that has no offers, or from a child, by shaking its
> head and making the villager's disagreeing noise. That covers nitwits, unemployed villagers and
> babies. 1.12.2 does nothing at all for any of them, which reads as the click not having landed.
>
> <p>The head shake is drawn by the client ({@code HeadShake}), told by a packet, since 1.12.2's
> villager has no field to carry it. Every click answers, as in 1.14 and since: each one says no
> again and restarts the 40-tick shake, so holding the button down gives a steady string of "no"s
> and a head that keeps shaking until it is let go.

### `ReputationEvents`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/ReputationEvents.java`

> The things a player can do that a villager will remember.
>
> <p>1.14 routes these through {@code IReputationType} and hands them to every villager that ought
> to know, which for a killing means the witnesses rather than the victim. The four events and their
> weights are 1.14's:
>
> <pre>
>   ZOMBIE_VILLAGER_CURED -&gt; MAJOR_POSITIVE +20 and MINOR_POSITIVE +25
>   TRADE                 -&gt; TRADING        +2
>   VILLAGER_HURT         -&gt; MINOR_NEGATIVE +25
>   VILLAGER_KILLED       -&gt; MAJOR_NEGATIVE +25
> </pre>
>
> <p>Trading is handled where trades are counted rather than here, because that is the only place
> that knows a trade actually completed.

### `RollMessagesCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/RollMessagesCommand.java`

> {@code /rollmessages on|off}: whether this player is told what a villager's new book trades rolled.
>
> <p>Per player, and open to everyone. The "Rolled:" line is clickable to run {@code off}, so a player
> who is not rerolling anything can be rid of it in one click without needing to be an operator - and
> without switching it off for every other player on the server, which is what the config does.

### `ShowWares`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/ShowWares.java`

> A villager holding up what it would give you for the item in your hand.
>
> <h2>The game's rule</h2>
> A player within four blocks that the villager can see becomes the villager's focus, and it looks at
> them. While that player holds an item one of the villager's trades takes, the villager holds up
> what that trade gives - an emerald to a player holding wheat, if it buys wheat. With more than one
> such trade it cycles through them every two seconds. It keeps it up for as long as 45 seconds, and
> stops once the player walks further than about four blocks off or puts away anything it wants.
>
> <p>Not during the gathering or sleeping parts of the day, not while being traded with, and only
> trades that still have stock count. The item in its hand is for show: it is never dropped on death.
>
> <p>1.12.2 has none of this, and its villager model does not draw a held item at all - the client
> half is {@code LayerVillagerHeldItem}.

### `TradeExperience`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeExperience.java`

> The experience a player gets for trading.
>
> <p>The game gives 3 to 6 experience per trade, and 5 more on the trade that earns the villager a
> level. 1.12.2 gives the same 3 to 6 but adds its 5 on a trade's first use after each restock, and
> on one trade in five at random, which has nothing to do with levels here.
>
> <p>The orb is 1.12.2's, so it is left to appear and has its value set again as it joins the world:
> 3 to 6, the bonus taken out. The bonus is paid separately, by {@link #levelUpBonus}, at the moment
> a trade is found to have earned a level.

### `TradeKey`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeKey.java`

> A stable identity for a {@link MerchantRecipe}.
>
> <p>1.14 never needs this: a {@code MerchantOffer} carries its own {@code demand} and
> {@code specialPrice} fields, so per-trade state lives on the trade. 1.12.2's
> {@link MerchantRecipe} has nowhere to put extra state and no id to key it by, so anything this
> mod wants to remember about a single trade has to be stored beside the villager under a key we
> derive from the trade's own contents.
>
> <p><b>Stack counts are deliberately excluded from the key.</b> This is the subtle part. Demand
> pricing works by rewriting the count on the buy stack, so if the count were part of the identity,
> the first price adjustment would change the trade's key, the stored state would be orphaned, and
> the next adjustment would start over from a base it had already inflated. Prices would compound
> every restock and run away. Keying on item identity alone keeps a trade recognisable across every
> price change we make to it.
>
> <p>The sell stack's NBT <em>is</em> included, because trades that differ only by NBT are common
> and genuinely distinct - a librarian's Sharpness book and Mending book are the same item and
> metadata, and RLCraft Villager Tomes generates whole trade lists that differ by nothing else.
> Buy-side NBT is ignored: vanilla and mod trades overwhelmingly buy plain items, and including it
> would make the key sensitive to incidental tags on the stack a mod happened to construct.

### `TradeScreen`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeScreen.java`

> 26.3's trade screen that keeps up with the villager: "New villager trades, unlocked from a villager leveling up
> their profession, will now update even if the player has the trading UI open."
>
> <p>26.3's {@code Villager.rewardTradeXp} levels the villager inside the trade that earns it
> ({@code increaseMerchantCareer}); {@code updateTrades} adds the level's trades and, with a player trading, runs
> {@code updateSpecialPrices}, which prices the offers for that player and sends them to the open screen
> ({@code sendMerchantOffers}, with the new level and experience). {@link LevelGate} does the first part; this is the
> rest: the new trades priced for the player as {@link PricingHandler} prices a screen being opened, then the list
> and the level data sent again.

### `TradeStock`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeStock.java`

> Sets how many times a trade can be used to the stock 1.14 gives the same trade.
>
> <h2>Why</h2>
> 1.12.2's {@link MerchantRecipe} defaults to <b>7</b> uses - the three-argument constructor passes
> {@code maxTradeUses = 7}, and almost every vanilla trade takes that default. 1.14 gives every trade
> its own figure in {@code VillagerTrades}, and they are mostly far more generous.
>
> <p>That gap matters once experience is in play. The experience values and the level thresholds are
> both 1.14's, and 1.14 calibrated them against 1.14's stock. Paying those amounts over less than
> half the trades means a villager earns well under half the experience per restock, and with
> restocking capped at twice a day a villager can sell out with the next level still out of reach.
>
> <h2>Per trade, from 1.14's table</h2>
> The figure is not one number per direction. Of the trades a villager buys from the player, the
> everyday ones - crops, wool, string, meat, paper - take 16, while the valuable ones - iron, gold,
> diamonds, books, flint - take 12. Of the trades it sells, enchanted tools, weapons and armour take
> only 3, a diamond hoe 3, and a handful of food and building blocks 16; everything else is 12. Those
> figures are copied here keyed by item, and a trade found in the table is set to exactly that,
> downwards as well as up - an enchanted diamond sword with twelve in stock is not 1.14's sword.
>
> <h2>Trades 1.14 has no figure for</h2>
> Another mod's trades, and the odd 1.12.2 trade with no 1.14 equivalent, fall back to the
> configured per-direction figure and are only ever raised to it. A mod that deliberately made a
> trade scarce has made a decision worth respecting, and there is no version of "matching 1.14" that
> justifies overriding a trade 1.14 never had.

### `TradeTables`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeTables.java`

> Which trade table a villager's trades come from, and building them from it.
>
> <h2>Two tables</h2>
> <b>Modern</b> is 1.14's, from {@link ModernTrades}: each level a pool, two trades drawn from it.
> <b>Legacy</b> is whatever the career registered with Forge - 1.12.2's own trades, plus anything
> another mod added to a career. {@code trades.table} picks which one new villagers get.
>
> <h2>A villager keeps the table it was built with</h2>
> Each villager records the table its list came from. A villager anyone has traded with keeps it for
> good, and keeps unlocking from it as it levels, so switching the setting never takes away or
> reshuffles trades a player has worked for. A villager nobody has traded with has nothing to lose,
> so it is rebuilt from the configured table the next time it is looked at - which is how villages
> that existed before this update get the new trades.
>
> <h2>Careers 1.14 never had</h2>
> A career with no 1.14 table, which means one another mod added, uses its own registered trades
> whatever the setting says.

### `TradeTier`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeTier.java`

> Works out which tier a trade belongs to, from its position in the villager's trade list.
>
> <h2>Why position rather than career level</h2>
> The obvious source looks like {@code EntityVillager.careerLevel}, and it is wrong.
> {@code populateBuyingList()} increments it on every call and only afterwards asks the career for
> that level's trades - and it is called on every restock, whether or not any trades are left to
> unlock. So it counts restocks, not progress, and climbs indefinitely. Using it as a tier made
> every trade on a well-used villager read as tier five, which is what made the experience preview
> fill the whole bar regardless of what was selected.
>
> <p>What is reliable is order. {@code populateBuyingList()} appends each tier's trades to the end
> of the list as they unlock, so the list is grouped by tier from the start. Walking the career's
> own tier definitions and counting how many trades each contributes gives the boundaries, and a
> trade's index says which group it falls in.
>
> <p>This reads the career definitions live from {@link VillagerRegistry}, so it works for
> professions added by other mods without knowing anything about them.

### `TradeTracker`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeTracker.java`

> Notices completed trades and keeps per-trade state in step with them.
>
> <h2>Why polling and not an event</h2>
> 1.14 does this work inside {@code VillagerEntity.onTrade}, called the moment a trade completes.
> 1.12.2 has an equivalent method - {@code EntityVillager.useRecipe} - but Forge fires no event
> from it, and it is not overridable without subclassing the entity or patching the class, both of
> which this mod avoids on purpose.
>
> <p>What 1.12.2 does give us is the evidence: {@code useRecipe} calls
> {@code recipe.incrementToolUses()}, so a trade's use count is a running total of how many times a
> player has used it. Recording that count each time we look at a villager and comparing it against
> the previous reading tells us exactly how many trades happened in between, without needing to be
> present when they happened. It is a poll rather than a callback, but it cannot miss a trade: the
> count is cumulative, so any trades completed between two readings show up in the difference.
>
> <p>The one case needing care is restock, which sets uses back to zero. A naive comparison would
> then read as a large negative delta. {@link #resetTracking} is called as part of restocking so
> the next reading starts from a correct baseline.

### `TradeVersion`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeVersion.java`

> Which version's trade tables villagers and the wandering trader use: the newest installed backport's
> ({@link Presentation#installedNewest()}, whatever the look settings).
>
> <ul>
>   <li>{@link #V1_14}: this mod alone (and Update Aquatic).</li>
>   <li>{@link #V1_15}: Buzzy Bees and Nether Update (1.15 to 1.16; 1.16 changed no trade).</li>
>   <li>{@link #V1_17}: Caves &amp; Cliffs (1.17 to 1.18).</li>
>   <li>{@link #V1_19}: Wild Update.</li>
>   <li>{@link #V1_20}: Trails &amp; Tales.</li>
>   <li>{@link #V1_21}: Tricky Trials (1.21 to 1.21.11).</li>
>   <li>{@link #V26}: Game Drops (26.1 to 26.3).</li>
>   <li>{@link #V26_4}: Game Drops 1.1.0 (26.4, Deep Freeze).</li>
> </ul>
> Each table is the previous one with that version's changes (decompiled {@code VillagerTrades} of 1.14.4, 1.15.2, 1.16.5, 1.17.1,
> 1.19.2, 1.20.1, 1.21.11, 26.3 and 26.4 Pre-Release 1, compared): a later backport adds a constant and its rows. A villager keeps the
> trades it already has; a new level, a new villager and a new trader take the current table.

### `TradeXp`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeXp.java`

> How much experience a trade is worth, using 1.14's values.
>
> <h2>The two tables</h2>
> 1.14 sets experience per trade, and reading the values out of {@code VillagerTrades} shows they
> follow a strict pattern on two axes - the tier the trade unlocks at, and which way it goes:
>
> <table>
>   <tr><th>Tier</th><th>Selling to the villager</th><th>Buying from the villager</th></tr>
>   <tr><td>1</td><td>2</td><td>1</td></tr>
>   <tr><td>2</td><td>10</td><td>5</td></tr>
>   <tr><td>3</td><td>20</td><td>10</td></tr>
>   <tr><td>4</td><td>30</td><td>15</td></tr>
>   <tr><td>5</td><td>30</td><td>30</td></tr>
> </table>
>
> <p>These are per-trade amounts, and 1.14 calibrated them against 1.14's stock levels - 16 uses for
> a trade selling to a villager, 12 for one buying from it. 1.12.2 defaults to 7, which would pay
> well under half the experience per restock. {@link TradeStock} closes that gap by raising the
> stock rather than inflating what each trade pays here.
>
> <p>Trades where the villager hands over emeralds - {@code EmeraldForItemsTrade}, the player
> selling raw materials - are worth roughly double the ones where the player spends emeralds.
>
> <p>This matters more than it first looks. The level thresholds are 10, 70, 150 and 250, so each
> level costs progressively more, and a flat experience value per trade would make later levels
> crawl. Scaling the reward with the tier is what keeps the progress bar moving at a similar rate
> throughout - and it is why the white "this trade is worth this much" marker on the bar visibly
> changes width as a villager levels up.

### `VillagerLevel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/VillagerLevel.java`

> 1.14's villager level curve.
>
> <p>Levels run 1 (Novice) to 5 (Master). The thresholds are 1.14's own, from
> {@code VillagerData}'s {@code {0, 10, 70, 150, 250}}: 10 experience to reach level 2, 70 for
> level 3, 150 for level 4, 250 for level 5.
>
> <p>1.12.2 has a parallel concept already - {@code EntityVillager.careerLevel}, which counts up
> every time the villager restocks and gates which tier of trades {@code populateBuyingList()}
> adds. It is not the same thing. Career level is incremented by the act of restocking regardless
> of how much trading happened, so it measures elapsed restocks rather than the player's investment
> in the villager. This class tracks the 1.14 quantity - experience actually earned by trading -
> and keeps it separate from career level so that vanilla's trade-tier progression continues to
> work untouched while the level shown to the player means what it means in 1.14.

### `Zombification`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/Zombification.java`

> Carries a villager's working life through zombification and back out the other side.
>
> <h2>What 1.12.2 loses and 1.14 keeps</h2>
> 1.12.2 hands over almost nothing. {@code EntityZombie.onKillEntity} copies the profession, whether
> it was a child and whether it had AI, and that is the lot; {@code finishConversion} then builds a
> brand new villager from those scraps. The career is re-rolled, the trades are gone, and everything
> this mod tracks - level, experience, demand, gossip - goes with them.
>
> <p>1.14 moves the whole villager across. {@code ZombieVillagerEntity} holds the offers, the
> experience, the villager data and the gossip while it is a zombie, and hands them all back when it
> is cured. That is what makes curing worth doing: the librarian you cure is the same librarian,
> with the same book, now selling it cheaper.
>
> <p>So the same is done here. Neither half of the conversion has an event, but each leaves a
> window: the villager dies immediately before the zombie spawns in its place, and the zombie is
> still standing there when the cured villager appears. The record rides on the zombie's own saved
> data in between, so it survives the world being saved and reloaded mid-conversion - which, at five
> minutes a cure, is not a rare case.
>
> <h2>Rows of villagers</h2>
> Players cure for the discount, so they keep villagers in cells a block apart and cure the whole
> row at once. Each half of the conversion therefore picks the closest candidate, not the first one
> in reach: the zombie stands up exactly where the villager died, and the cured villager appears
> exactly where the zombie stood. Taking the first one in reach let a cured villager pick up its
> neighbour's record, and the neighbour then came out of its own cure with a fresh set of trades.

## com.canoestudio.retrofuturevillageandpillage.trader

### `EntityTraderLlama`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/EntityTraderLlama.java`

> 1.14's trader llama: an ordinary llama that arrives on a lead held by a wandering trader.
>
> <p>From 1.14.4's {@code TraderLlama}:
> <ul>
>   <li>It wears the trader's blue and gold decor whenever it has no carpet (drawn client side).</li>
>   <li>While the trader holds its lead it cannot be ridden, and it spits at whatever hurts the
>       trader - {@link DefendTrader} - as well as at what hurts itself, as any llama does.</li>
>   <li>It panics at speed 2 when hit.</li>
>   <li>It leaves with the trader. While on the trader's lead its clock is the trader's minus one,
>       so it goes the tick before the trader does and the lead goes with it rather than dropping as
>       an item. Off the lead it has a clock of its own (47999 ticks) and leaves when that runs out -
>       unless a player has tamed it, put it on their own lead, or is riding it, any of which keeps it
>       for good. A player taking one with a lead is how 1.14 lets you keep them.</li>
>   <li>Its foals are trader llamas too.</li>
> </ul>

### `EntityWanderingTrader`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/EntityWanderingTrader.java`

> 1.14's wandering trader.
>
> <h2>What it is</h2>
> A merchant with no profession, no levels and no village. It turns up near a player (see
> {@link TraderSpawner}) with two {@link EntityTraderLlama}s on leads, sells a random nine trades from
> {@link TraderTrades}, and leaves after forty minutes. It never restocks: a trade used up stays used
> up.
>
> <h2>Why it is not an EntityVillager</h2>
> 1.14 gives villagers and the trader a shared parent, {@code AbstractVillager}, and 1.12.2 has no such
> class. Subclassing {@code EntityVillager} instead would hand the trader everything this mod and
> vanilla attach to villagers - careers, beds, workstations, gossip, restocking, breeding, zombie
> conversion - every piece of which would then have to be told to leave it alone. So it is an
> {@link EntityAgeable} (1.14's {@code AgableMob}, the parent {@code AbstractVillager} itself has) that
> implements {@link IMerchant} directly, and {@link TraderContent} points the villager hunters at it
> separately.
>
> <h2>The trade screen</h2>
> {@code EntityPlayerMP.displayVillagerTradeGui} takes any {@link IMerchant}, and the client opens the
> same screen whatever is on the other end - which this mod already swaps for its 1.14-style one. The
> trader sends no experience figures, so that screen shows no level and no experience bar, exactly as
> 1.14's does for the trader. Nothing new crosses the network.
>
> <h2>Goals</h2>
> 1.14.4's {@code WanderingTrader.registerGoals}, priority for priority:
> <pre>
>   0  swim
>   0  drink an invisibility potion: at night, while visible        ({@link TraderGoals.UseItem})
>   0  drink milk: by day, while invisible                          ({@link TraderGoals.UseItem})
>   1  trade with the player                                        ({@link TraderGoals.TradeWithPlayer})
>   1  avoid zombies 8, evokers 12, vindicators 8, vexes 8, pillagers 15, illusioners 12  (speed 0.5)
>   1  panic when hurt (0.5)
>   1  look at the customer                                         ({@link TraderGoals.LookAtCustomer})
>   2  walk to the wander target, stopping within 2 blocks          ({@link TraderGoals.WanderToTarget})
>   4  stay within 16 blocks of it once there (home distance)
>   8  wander about (0.35)
>   9  look at a nearby player (3 blocks)
>  10  look at nearby mobs (8 blocks)
> </pre>
>
> <h2>Leaving</h2>
> {@code DespawnDelay} counts down by one each tick it is loaded and nobody is trading with it, and at
> zero it is simply removed. A spawned trader starts at {@code trader.despawnTicks} (1.14: 48000); one
> from a spawn egg or a command starts at 0, which means it never leaves. Nothing else despawns it:
> {@link #canDespawn()} is false, so distance and a name tag make no difference, as in 1.14.

### `TraderCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderCommand.java`

> {@code /wanderingtrader status | spawn [x y z] | timer <ticks>} - the trader by hand.
>
> <ul>
>   <li>{@code status}: the countdown and chance, then every loaded trader - where, how long it has
>       left, whether it is invisible, what it holds, its llamas, and anything hunting it.</li>
>   <li>{@code spawn}: what the timer does when its rolls succeed, at a position (yours by default):
>       a bell nearby if there is one, a spot within the radius, two llamas. The trader leaves on the
>       usual clock.</li>
>   <li>{@code timer}: sets the countdown, so the next real attempt comes sooner.</li>
> </ul>

### `TraderContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderContent.java`

> The wandering trader and its trader llamas: registration, sounds, and the mobs that hunt it.
>
> <h2>Switched off</h2>
> With {@code trader.enabled} off nothing here is registered - no entities, no sounds, no spawn eggs -
> and {@link TraderSpawner} never runs. A world that had traders then loses them on load, with
> Forge's usual "unknown entity" warning, which is what turning a mob off has to mean. Nothing else in
> the mod refers to these classes, so the rest of it is unaffected either way.
>
> <h2>Future MC</h2>
> Future MC (0.2.21, the last 1.12.2 release) has no wandering trader, so unlike the crossbow there is
> nothing to step aside for.
>
> <h2>Who hunts it</h2>
> In 1.14 the trader is an {@code AbstractVillager}, and every mob that goes after villagers names
> that class rather than {@code Villager}: zombies (and husks, zombie villagers and drowned with
> them), pillagers, vindicators, evokers, illusioners and ravagers. 1.12.2 has no shared villager
> class to aim at - its mobs name {@code EntityVillager} - so each of them is given a second,
> identical target task for the trader as it joins the world, at the priority and with the
> line-of-sight rule its villager task already has. Zombie pigmen are a zombie subclass with their
> own targets, and are left alone as 1.14 leaves them.

### `TraderGoals`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderGoals.java`

> The wandering trader's own AI goals - the ones 1.14 has and 1.12.2 lacks, or has only for
> {@code EntityVillager}.
>
> <p>None of them touches a task list: goals run while the list is being iterated, and adding or
> removing a task from inside one is a {@code ConcurrentModificationException} that deletes entities.

### `TraderSpawner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderSpawner.java`

> 1.14's {@code WanderingTraderSpawner}: now and then, a trader turns up near a player.
>
> <h2>The timing</h2>
> From the 1.14.4 bytecode, matching what minecraft.wiki describes for current Java:
> <ul>
>   <li>Once a minute (1200 ticks) the world's countdown drops by 1200. It starts at 24000, one day.</li>
>   <li>At zero it resets, and - if {@code doMobSpawning} and {@code doTraderSpawning} are on - an
>       attempt is made with the current chance, which then rises by 25 for next time, to at most 75.
>       The roll uses the chance <em>before</em> the rise: 25%, then 50%, then 75% from then on.</li>
>   <li>An attempt picks a random player. With no player it counts as a success and the chance
>       resets; that is 1.14's code, and keeps an empty server from saving up a 75% chance.</li>
>   <li>With a player there is a further one in ten roll, so the real odds are 2.5%, 5% and 7.5%.
>       A trader that appears resets the chance to 25.</li>
> </ul>
> The countdown and chance are kept per world (here, in the overworld's saved data) and survive a
> restart, as 1.14 keeps them in {@code level.dat}.
>
> <h2>Where</h2>
> The nearest bell within 48 blocks of the player if there is one - 1.14 looks for a meeting point,
> and a bell is what makes one - and the player's own position otherwise. Then ten tries at a random
> column within 48 blocks of that, standing on the surface where a mob could spawn, and never in the
> void biome. The trader is sent to walk to that bell or player position, and told to stay within 16
> blocks of it once there. Two trader llamas are put on leads within 4 blocks of it.
>
> <p>Bells are found among loaded tile entities, by block name, so this mod's bell and any other
> mod's {@code bell} both count. A bell in an unloaded chunk is too far for 48 blocks anyway.
>
> <h2>One at a time</h2>
> 1.14 remembers the last trader's id but does not stop a second one coming. With
> {@code trader.oneAtATime} on, an attempt is skipped (and counts as a failure, so the chance still
> climbs) while the last trader is loaded and alive, or while it has not been gone long enough to
> have left - its clock only runs while it is loaded, so a trader in an unloaded chunk could still be
> out there. Overworld only, as in 1.14.

### `TraderTrades`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderTrades.java`

> The wandering trader's trade table, current Java's, in 1.12.2's items.
>
> <h2>Source</h2>
> minecraft.wiki's "Wandering Trader" page for current Java, which reworked the table after 1.14:
> every trader now has nine trades, two from a pool of things it <em>buys</em> (hay, water, baked
> potatoes, milk), two from a pool of "special" goods (packed and blue ice, logs, podzol, gunpowder, an
> invisibility potion, an enchanted iron pickaxe) and five from the long list of ordinary goods -
> flowers, seeds, saplings, dyes, coral, sand and the like. Each trade is picked with equal chance
> within its pool and no trade is picked twice. 1.14.4 itself had only the last two pools (five
> ordinary, one special), which is why its traders never bought anything.
>
> <p>Stock is the wiki's per-trade figure and never comes back: a trader does not restock, and once
> a trade is used up it stays crossed out until the trader leaves.
>
> <h2>Items 1.12.2 lacks</h2>
> The same rule {@code ModernTrades} uses for villagers. An item 1.12.2 has under another name is
> used directly (fern is tall grass, podzol is dirt, the tulips are one flower's metadata, white dye is
> bone meal unless something adds a real one). An item with no 1.12.2 equivalent - blue ice, kelp,
> sea pickles, coral blocks, cornflowers, fish buckets, the nautilus shell - is looked up by name
> from the mods that commonly add it, and drops out of its pool when none is installed, so the
> trader picks from what is left. Sea pickles are Update Aquatic Backport's, the family mod they fit
> best, and are sold only when it is installed. Items later versions added are sold by their owners' names.
>
> <h2>Versions</h2>
> The table is the newest installed backport's ({@link TradeVersion}): 1.14's layout and prices up to 1.20, with
> 1.17's cave blocks and 1.20's cherry sapling from those versions; 1.21's rework (the buying pool, two specials,
> logs, new prices) from Tricky Trials on; 26.x's additions with Game Drops.

## com.canoestudio.retrofuturevillageandpillage.trader.client

### `ModelWanderingTrader`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/client/ModelWanderingTrader.java`

> 1.14's villager model, which the wandering trader uses: 1.12.2's villager plus the two boxes 1.14
> added to the head.
>
> <p>The trader's hood is drawn on the second, slightly larger head box at texture offset 32,0, and
> its brim on the flat 16x16 sheet at 30,47 - neither of which the 1.12.2 model has. They are added as
> children of the head here, so they follow it through every pose without any copying of angles.
> Box for box the same as this mod's villager hat layer, and 1.14's {@code VillagerModel}.

### `RenderTraderLlama`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/client/RenderTraderLlama.java`

> A llama, drawn as vanilla draws one, plus 1.14's trader decor whenever it wears no carpet.
>
> <p>1.14 folds this into {@code LlamaDecorLayer}: the carpet's color if there is one, the trader's
> decor otherwise. Vanilla's layer here already draws the carpet, so this one only fills the other case.

### `RenderWanderingTrader`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/client/RenderWanderingTrader.java`

> 1.14's {@code WanderingTraderRenderer}: the villager model with its hat boxes, 1.14's trader
> texture, villager scale, and whatever it is drinking held up in front of its folded arms.

### `TraderClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/client/TraderClient.java`

> The trader's client side, in a class only a client loads.
>
> <p>Renderers are registered from {@link ModelRegistryEvent}, which a client fires during
> pre-initialization, while {@code RenderingRegistry} still takes factories - so the mod class and
> {@code ClientSetup} need no changes, and a dedicated server never sees a client type.

## com.canoestudio.retrofuturevillageandpillage.village

### `LegacyHouseWorkstations`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/LegacyHouseWorkstations.java`

> Workstations inside 1.12.2's own village buildings, for villages generated in the legacy style.
>
> <p>1.14 builds its workstations into its houses. 1.12.2's houses have none, so each building that
> plainly belongs to a trade gets that trade's workstation, at a fixed spot read off the building's
> own layout in {@code StructureVillagePieces}: a lectern in the library, a smoker in the butcher's
> hall, a blast furnace, smithing table and grindstone at the blacksmith's, a brewing stand in the
> church, a composter on the corner of each field and a bell beside the well. The small houses each
> get one workstation from the village pool, chosen from the building's position so the same seed
> always furnishes them the same way.
>
> <p>Runs after a chunk's village pieces are placed, and only places into a spot that is still
> empty, with something solid underneath, inside the chunk being populated.

### `VillageMarketStall`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/VillageMarketStall.java`

> An open market stall: two posts, a striped awning, and a workstation under it.
>
> <h2>Why an open building as well as a closed one</h2>
> 1.14's villages are not all houses - a good deal of their character comes from job sites out in
> the open, worked at from the street. A village made only of closed workshops reads as a housing
> estate, and hides the very blocks this is all meant to put on show.
>
> <p>Cheaper than a workshop in every sense: three by two, no door, no villager of its own. It does
> not enlarge the village the way a workshop does, which is the point - stalls fill in a village
> rather than inflating it.
>
> <p>The awning takes its two colours from the piece's own layout roll, so stalls in one village
> differ from each other but each one stays the colour it was built.

### `VillageMeetingPoint`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/VillageMeetingPoint.java`

> A small paved square with the village bell on it.
>
> <h2>Not a workstation</h2>
> The bell is 1.14's meeting point, not a job site - no profession works at one, and it is
> deliberately absent from the workstation mapping for that reason. So it gets a building of its own
> rather than a place in the pool, and only one per village.
>
> <p>1.14 puts the bell at the centre, on the well. Here it cannot be: 1.12.2's village is laid out
> outwards from a well that <em>is</em> the starting piece, and there is no supported way to alter
> it. A square of its own placed like any other building is the closest arrangement that does not
> involve rewriting how villages begin.

### `VillagePieces`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/VillagePieces.java`

> Registers this mod's village buildings with vanilla village generation.
>
> <h2>Why generation and not placement after the fact</h2>
> 1.12.2's villages predate job sites entirely: fourteen piece types, not one of which contains a
> workstation, and no beds either - beds only became village furniture in 1.14. So a village that
> generates normally has almost nothing for a villager to be employed at, and the employment this
> mod adds has nothing to attach to.
>
> <p>Adding pieces is the same door Recurrent Complex comes through, which is worth knowing because
> that is how RLCraft's own village houses are generated - their structure files declare
> {@code "type":"vanilla"} and are registered as weighted vanilla village pieces. So RLCraft's
> houses and these are not two systems that have to be reconciled: they are entries in one weighted
> list, mixed into one village, and neither needs to know the other exists. A village in that pack
> comes out with vanilla houses, RLCraft houses and these workshops side by side.
>
> <h2>Weights and limits</h2>
> The weight is how often a piece is picked while the layout walks outwards; the limit caps how many
> a single village may have. Vanilla's own range from a weight of 3 for a hut to 20 for a church,
> and the limits scale with village size.
>
> <p>One trap worth recording: {@code getStructureVillageWeightedPieceList} <em>removes</em> any
> entry whose limit rolled zero, so a limit that can come out zero means the piece is simply absent
> from that village. The limits here are all at least one for that reason.
>
> <h2>Why no limit is rolled</h2>
> Vanilla picks each of its limits with {@code MathHelper.getInt(random, ...)}, and copying that
> here made villages stop being reproducible from their seed - the same seed laid its villages out
> differently on each run, growing east one time and west the next.
>
> <p>The random being drawn from is the one the whole village layout is then built with, and Forge
> asks each mod's handler for its weight by iterating a map keyed on the handler's class. Class hash
> codes are identity-based, so that iteration order changes from one launch to the next; with two
> handlers drawing from the stream, the order they draw in decides where the stream is left, and
> every later decision about the village shifts with it.
>
> <p>So these limits are worked out arithmetically and nothing is drawn at all. That leaves the
> stream exactly where vanilla left it, which is what makes a seed mean the same thing twice. The
> variety lost is not really lost: pieces still compete for the spots along the roads, so two
> villages with the same limits are not alike.

### `VillageWorkshop`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/VillageWorkshop.java`

> A one-room workshop with a door, a window and somebody's job inside it.
>
> <h2>Shape</h2>
> Five by five, flat-roofed, built from the same cobblestone-and-planks vocabulary as vanilla's own
> small house - and through {@code getBiomeSpecificBlockState}, so it turns to sandstone in a desert
> and spruce in a taiga along with everything around it. A pack that swaps village materials through
> Forge's terrain-gen event gets this building swapped with the rest.
>
> <p>The workstation sits at the back wall facing the door, with the villager beside it. That is
> deliberately the arrangement 1.14 uses in its own job-site houses: you see what the building is
> for from the doorway.
>
> <p>It has a door, which matters for more than access - 1.12.2 counts doors to decide how large a
> village is and how many villagers it supports, so a workshop enlarges the village that contains it
> rather than just occupying space in it.

### `VillageWorkstationPiece`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/VillageWorkstationPiece.java`

> A village building put there to hold a workstation.
>
> <h2>Why the choice is recorded rather than re-rolled</h2>
> A village's layout is decided in one pass and written to disk; the buildings themselves are only
> constructed as the chunks under them generate, which can be a different session entirely. So the
> workstation is chosen when the piece is laid out and stored in the piece's own NBT, exactly as
> vanilla stores whether a small house got a roof terrace.
>
> <p>It is recorded by registry name, not by index into the pool. An index would quietly come to
> mean a different block the moment a pack edited its workstation mapping, and the building would be
> rebuilt wrong. A name that no longer resolves simply leaves the building empty, which is the right
> failure: a house with a missing workstation, rather than the wrong one.

### `WorkstationPool`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/WorkstationPool.java`

> Which workstation a generated village building gets.
>
> <h2>Drawn from the job mapping, not a list of its own</h2>
> The pool is every block {@link JobSiteRegistry} knows a career for, minus anything a pack has
> excluded. Keeping the two together means a village cannot be built with a workstation nobody can
> be employed at, and a pack that remaps a career gets villages built to match without touching a
> second setting.
>
> <p>The bell is absent for the same reason it is absent from the job mapping: it is 1.14's meeting
> point, not a job site. It gets its own building - see {@link VillageMeetingPoint}.

## com.canoestudio.retrofuturevillageandpillage.village.modern

### `AtlasVillages`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/AtlasVillages.java`

> Draws 1.14 villages on Antique Atlas maps, as the atlas draws 1.12.2's.
>
> <h2>Why they were missing</h2>
> Antique Atlas finds villages by reading the saved "Village" structure data and turning each piece
> it recognises - by 1.12.2's piece ids, {@code ViSH} for a small house, {@code ViBH} for a library,
> {@code ViStart} for the well - into a tile in that piece's chunk, with a village marker at the
> well. 1.14 villages are made of this mod's own pieces, whose ids it has never heard of, so it drew
> nothing; in Open Terrain Generator worlds the data is saved as "OTGVillage", which it never reads.
>
> <h2>What this does</h2>
> The same thing, for this mod's villages: reads the saved data the same way, picks the atlas tile
> closest to each 1.14 building (a library is a library, a weaponsmith a smithy, a lamp post a torch,
> a farm a field, the town centre the well) and puts the marker on the town centre. Each village is
> drawn once and remembered, so villages generated before this existed are drawn too.
>
> <p>Talks to the atlas through its API by reflection, so nothing here needs the atlas installed.

### `BackportBlocks`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/BackportBlocks.java`

> The real block, from a backport mod, for 1.14 blocks a village uses that 1.12.2 does not have.
>
> <p>The structure files carry each block's 1.14 name beside the stand-in 1.12.2 block the converter
> chose (stripped logs as logs, blue ice as packed ice, smooth sandstone as cut sandstone). This
> mod's own 1.14 block is placed first: its building blocks (slabs, stairs, walls, smooth blocks and
> wood signs, while {@code building.enabled} is on). Stripped logs and wood, wood trapdoors, buttons
> and pressure plates, blue ice and sea pickles are Backport Core's since 2.8.1 (Core 1.5.1's shared
> blocks), and are placed first in the same way. Only where the family's is missing is Future MC's, Oceanic Expanse's, Quark's or
> Farmer's Future Delight's used instead, and only with {@code villages.backportBlocks} on. A block
> nobody provides gets the stand-in, as before.
>
> <h2>A sea pickle with nobody to provide one</h2>
> 1.14's villages have one: two dry pickles on a terracotta stand in a desert house
> ({@code desert_small_house_8} and its zombie twin). Dry, they give no light. Backport Core 1.5.1 has
> sea pickles in every game; beside an older Update Aquatic (before 1.3.1), which keeps its own, that
> one is placed. With Future MC's kept ({@code compat.futureMcDuplicates}
> {@code KEEP_FUTURE_MC}), {@code FutureMc.preferred} then swaps this mod's block for its Future MC twin.
>
> <p>A backport block is given the 1.14 properties it understands, then the converted 1.12.2 ones (a
> button's {@code facing} is only right in the converted form), then any fixed ones the table names.
> A property or value the block does not have is skipped, so one table entry fits several mods.

### `FlatVillageSwap`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/FlatVillageSwap.java`

> Swaps a superflat world's village generator for this mod's before it makes any chunk.
>
> <p>{@code ChunkGeneratorFlat} builds its village generator straight into its own map of structures,
> without the {@code InitMapGenEvent} every other generator posts, so {@link MapGenModernVillage}'s
> usual swap never sees it. It is swapped here instead, keeping the preset's own village size and
> spacing. Reading the map, and why this has to happen as the spawn search begins, is Backport Core's
> {@link FlatTerrain}.

### `MapGenModernVillage`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/MapGenModernVillage.java`

> The overworld's village generator, building 1.14 villages.
>
> <h2>How it gets in</h2>
> Forge's {@link InitMapGenEvent} hands every mod the village generator as the overworld generator
> is built, and lets it substitute its own. The substitute has to be a {@link MapGenVillage}, which
> this is - placement, spacing, {@code /locate}, the "is this chunk a village" test the lake
> generator asks, and the saved structure data all keep working through the parent class, so only
> what a village <em>is</em> changes. Only vanilla's own generator is replaced; a mod that already
> substituted its own keeps it.
>
> <p>Village spacing is copied from the generator being replaced, so a superflat preset's village
> settings still apply.
>
> <p>A world generator that builds its structure generators without Forge's event offers its village generator
> through Backport Core's {@code StructureGenerators} instead (Caves &amp; Cliffs Backport's 1.18 terrain), and this
> takes its place there too. Where that generator rules where villages start ({@code StartRules}: 1.18.2's village
> set, its biome checks and the type each start is), the start check, the nearest search, {@code /locate} and the
> village's type follow it, and the 1.18 terrain is shaped around the houses (1.18's beard_thin, through
> {@code TerrainAdaptation}).

### `MapGenOutpost`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/MapGenOutpost.java`

> Where 1.14's pillager outposts go: {@code PillagerOutpostStructure}.
>
> <h2>1.14's rules</h2>
> The village grid - one candidate per 32 chunks, 8 apart - with the outposts' own seed, then a
> one-in-five roll, then the biome (plains, desert, savanna, taiga, snowy tundra), then no village
> starting within ten chunks. Saved under 1.14's name, {@code Pillager_Outpost}.
>
> <h2>Not attached to the chunk generator</h2>
> 1.12.2 gives a mod no slot in the overworld generator for a new structure, and replacing the
> generator would fight every terrain mod. So {@link OutpostGenerator} drives this from the populate
> step: each chunk populated first plans every outpost within eight chunks, then places its own part
> of them. A chunk can only be populated once its neighbours exist, and an outpost reaches at most
> five chunks from its start, so every outpost is planned before any chunk it touches is built.

### `ModernPools`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModernPools.java`

> 1.14's village template pools: {@code JigsawPattern}, its elements and its rule processors.
>
> <p>Read from {@code pools.json}, which the converter generates from 1.14.4's five
> {@code *VillagePools} classes, so weights, fallbacks and processor rules are 1.14's own.

### `ModernTemplate`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModernTemplate.java`

> One of 1.14's village structure files, converted to 1.12.2 blocks.
>
> <h2>Where these come from</h2>
> Mojang's own {@code data/minecraft/structures/village/*.nbt}, run through the converter in
> {@code tools/village-port}. That rewrites every block into 1.12.2's names and properties ahead of
> time, so nothing here needs to know 1.14 exists, while keeping each block's original 1.14 name
> beside it - 1.14's pool processors ("swap 80% of the cobblestone for mossy cobblestone") are
> written against those names, and matching on the converted ones would merge blocks 1.14 told
> apart, such as stripped and plain logs.
>
> <p>Jigsaw blocks are pulled out into their own list. In the world each one is replaced by its
> final state, as 1.14's {@code JigsawReplacementStructureProcessor} does.
>
> <h2>1.18.2's versions</h2>
> Mojang changed some of the files after 1.14: more jigsaws on the outpost's feature plate and on some houses
> and streets, terminators that ask for nothing, a resized savanna mason, fixed beds, doors and snow. Where the
> world generator lays villages out as 1.18.2 does, the same converter's output of 1.18.2's files is used
> instead, from {@code structures/v1_18/}, which holds only the files that changed.

### `ModernVillagePiece`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModernVillagePiece.java`

> One placed element of a 1.14 village: 1.14's {@code AbstractVillagePiece}.
>
> <h2>Placing</h2>
> Each chunk places the part of the piece inside it, as 1.14 does. A rigid piece goes exactly where
> the layout put it. A terrain-matching piece - a street - is laid onto the ground block by block,
> 1.14's {@code GravityStructureProcessor(WORLD_SURFACE_WG, -1)}: each column one below the surface,
> so the path replaces the grass rather than sitting on it.
>
> <h2>Standing in for 1.14's terrain shaping</h2>
> 1.14 also bends the terrain itself around a village as it generates, cutting hills back from
> houses and building ground up under them. 1.12.2's generator cannot be told to, so a rigid piece
> does the same with blocks: the template's air above floor level clears whatever terrain is inside
> the building's footprint, and the column under each foundation block is filled down to solid
> ground with the biome's own filler. Without either, a house on a slope is half buried on one side
> and standing on stilts on the other.

### `ModernVillageStart`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModernVillageStart.java`

> A 1.14 village, laid out the way 1.14 lays one out.
>
> <p>The layout is 1.14.4's {@code JigsawManager.Assembler}, line for line where 1.12.2 allows: a
> town centre at a random rotation, then breadth-first through every jigsaw, six levels deep, each
> jigsaw trying the pool's elements in weighted random order and each element in random rotations
> until one fits. "Fits" is 1.14's free-space test - inside the 80-block cube around the centre, or
> inside the parent for a piece attached to its inside, and clear of everything already placed.
> 1.14 holds that space as a voxel shape; here it is the containing box and a list of boxes cut out
> of it, which answers the same question.

### `ModVillagePieces`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModVillagePieces.java`

> Other mods' village buildings, in 1.14 villages.
>
> <h2>Why they went missing</h2>
> Mods add buildings to 1.12.2 villages through Forge's village hook: each registers a creation
> handler, and the village layout draws from their pieces alongside vanilla's houses. RLCraft's own
> village houses arrive that way (Recurrent Complex structures marked "vanilla"), and so does
> Waystones' village waystone. 1.14 villages are assembled from 1.14's building pools instead, which
> never ask those handlers anything - so without this, a 1.14 village has none of them.
>
> <h2>What this does</h2>
> Once the 1.14 village is laid out, it finds plots beside its streets and asks the handlers for
> buildings to put there, exactly as a 1.12.2 road would: the handler builds its piece from a
> position and facing at the road's edge, refuses if it would overlap anything already in the
> village, and the piece levels itself onto the ground when it is placed. Each piece is the mod's
> own, so it builds, fills its chests and spawns its villagers as it would anywhere.
>
> <ul>
> <li><b>How many:</b> as many as the mods' pieces would make up in a 1.12.2 village of the same
> number of houses - their share of the total piece weight, vanilla's houses being the rest - and
> never more than {@code villages.maxModPieces}. Each piece's own limit still applies, and a piece
> that cannot be placed does not count.</li>
> <li><b>The waystone:</b> Waystones' piece, if Waystones rolls one for the village (its own
> "Generate in Villages" chance), is placed first and on the plot nearest the town centre, where the
> bell is.</li>
> <li><b>The stand-in village:</b> handlers expect a 1.12.2 village start, so they get one, built for
> the village's position. It only answers their questions - the biome, the village type, whether it
> is infested - and is never placed.</li>
> </ul>
>
> <p>Draws from its own random, seeded from the world and the village's chunk, so the 1.14 layout
> is unchanged by whatever the handlers do and a seed gives the same village every time.

### `OutpostGenerator`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/OutpostGenerator.java`

> Builds pillager outposts and keeps them manned.
>
> <ul>
>   <li>Generation: from the populate step - see {@link MapGenOutpost} for why.</li>
>   <li>Spawning: inside an outpost, and twelve blocks round it, the only monster that spawns is the
>       pillager, at any hour, as 1.14's {@code getSpawnList} has it.</li>
>   <li>Loot: 1.14's chest, with the crossbow in {@code raids.crossbows} that players can have:
>       this mod's own, or another mod's when that steps it aside.</li>
> </ul>

### `OutpostStart`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/OutpostStart.java`

> A 1.14 pillager outpost: its base plate, watchtower and scattered features, laid out by the same
> jigsaw assembler as the villages, seven pieces deep.

### `VillageFeatures`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/VillageFeatures.java`

> The features 1.14's village decoration pools place: trees, crop piles, flowers.
>
> <p>Trees use 1.12.2's own generators for the same trees, or Dynamic Trees' where it grows its own in the biome
> (Backport Core's {@code DynamicTrees.grow}). The piles are 1.14's
> {@code BlockPileFeature}, which 1.12.2 has no equivalent of.

### `VillageLocate`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/VillageLocate.java`

> This mod's structures for Backport Core's {@code /locate structure}, under today's ids: the five village types
> ({@code minecraft:village_plains} ...; tag {@code #minecraft:village}) and {@code minecraft:pillager_outpost}.
>
> <p>Villages are found on the grid {@link MapGenModernVillage} places them on, whichever terrain it stands in for
> (vanilla's, superflat, Open Terrain Generator, Biomes O' Plenty, RTG, Caves Not Cliffs; Caves &amp; Cliffs Backport's
> 1.18 terrain on 1.18.2's grid), each start named by the
> type its biome gives it. Where 1.14 villages are not built (villages.style LEGACY, or terrain they cannot be
> planned on) the types say why, and {@code #minecraft:village} falls back to Core's 1.12.2 village search, so the
> world's own villages are still found. {@code /locate Village} keeps working the same way, unlisted.

## com.canoestudio.retrofuturevillageandpillage.worldgen

### `Placement114`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/worldgen/Placement114.java`

> 1.14's structure placement, for Backport Core's placement table (the newest installed version's numbers
> win). Every number is 1.14.4's own, read from its decompiled code: {@code ChunkGeneratorSettings} for the
> spacings and separations, each feature's {@code getRandomSalt} (or its {@code setLargeFeatureWithSalt}
> call) for the salts. The villages and outposts that read it are in {@code village/modern}, the biome map in
> {@code bamboo/Layers114}.
>
> <ul>
>   <li>Villages 32/8, salt 10387312; outposts 32/8, salt 165745296; desert pyramid, igloo, jungle temple, witch
>       hut 32/8 on salts 14357617, 14357618, 14357619 and 14357620; monument 32/5, salt 10387313, and mansion
>       80/20, salt 10387319, both triangular; shipwrecks and ocean ruins 16/8 (salts 165745295, 14357621).</li>
>   <li>Every single-biome check reads the block-scale biome at block (9, 0, 9) of the chunk.</li>
>   <li>1.14's bamboo jungles get jungle temples; strongholds go in the mushroom field shore too (1.14's "has
>       stronghold"; the bamboo jungles are above sea level, so 1.12.2's rule has them already).</li>
> </ul>
> Backport Core applies the rules every version from 1.13 on shares (temples on their four grids, with
> {@code /locate Temple} finding any of the four; the monument's squares; the strongholds' and spawn point's
> biome search; the hills layer's seeding).

## mezz.jei.api

无类级注释：`IGuiHelper`、`IJeiHelpers`、`IJeiRuntime`、`IModPlugin`、`IModRegistry`、`IRecipeRegistry`、`JEIPlugin`

## mezz.jei.api.gui

无类级注释：`IDrawable`、`IDrawableStatic`、`IGuiIngredientGroup`、`IGuiItemStackGroup`、`IRecipeLayout`

## mezz.jei.api.ingredients

无类级注释：`IIngredientBlacklist`、`IIngredients`、`VanillaTypes`

## mezz.jei.api.recipe

无类级注释：`IIngredientType`、`IRecipeCategory`、`IRecipeCategoryRegistration`、`IRecipeWrapper`

## yalter.mousetweaks.api

### `MouseTweaksIgnore`

`src/main/java/yalter/mousetweaks/api/MouseTweaksIgnore.java`

> Mouse Tweaks' own opt-out annotation, declared here so it can be used without a dependency.
>
> <p>Mouse Tweaks looks this up by name on a screen's class and leaves the screen alone if it is
> present, which is why declaring it locally works and why nothing breaks when Mouse Tweaks is not
> installed - an annotation whose class is missing at runtime is simply never seen.
>
> <p>This is the approach Mouse Tweaks documents for exactly this purpose.

## 其它注释

本节汇总源码中的方法/字段 Javadoc、内部类型注释与普通块注释；行内 `//` 注释保留在源码中。

### `GuiHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/GuiHandler.java`

- **L98-L101** [Javadoc] → `private Object furnaceScreen(TileEntityFurnaceVariant furnace, EntityPlayer player)`
  > Split out so the client-only screen class is named in a method the server never executes -
  > the same reason the packet handlers do it.
- **L117-L121** [Javadoc] → `private com.canoestudio.retrofuturevillageandpillage.block.ContainerStonecutter cutter( EntityPlayer player, World world, BlockPos pos, com.canoestudio.retrofuturevillageandpillage.block.CutterK`
  > Both saws, which are the same machine told to work a different material - see
  > {@code CutterKind}. The block is passed in so the container knows which one to check the
  > player is still standing at.
- **L132-L135** [Javadoc] → `private com.canoestudio.retrofuturevillageandpillage.block.ContainerFletchingTable fletching( EntityPlayer player, World world, BlockPos pos)`
  > The fletching table's two tabs. The block is whatever stands there, which is Future MC's fletching table
  > when that is the one right-clicked (see {@code compat.FutureMc}).

### `ModConfig`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/ModConfig.java`

- **L1396-L1399** [Javadoc] → `public static final class Mechanics`
  > Writes edits made through the in-game config screen back onto the static fields.
  > Without this, changes only take effect after a restart.
- **L1524-L1524** [Javadoc] → `public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event)`
  > Present so the class has a server-side reason to exist on a dedicated server.
- **L1531-L1531** [Javadoc] → `public static final class Trader`
  > Filled in by its 1.14 completion stream (docs/V14_COMPLETION_PLAN.md).
- **L1597-L1597** [Javadoc] → `public static final class Cats`
  > Filled in by its 1.14 completion stream (docs/V14_COMPLETION_PLAN.md).
- **L1629-L1629** [Javadoc] → `public static final class Foxes`
  > Filled in by its 1.14 completion stream (docs/V14_COMPLETION_PLAN.md).
- **L1712-L1712** [Javadoc] → `public static final class Bamboo`
  > Filled in by its 1.14 completion stream (docs/V14_COMPLETION_PLAN.md).
- **L1774-L1774** [Javadoc] → `public static final class Campfire`
  > Filled in by its 1.14 completion stream (docs/V14_COMPLETION_PLAN.md).
- **L1806-L1806** [Javadoc] → `public static final class Flora`
  > Filled in by its 1.14 completion stream (docs/V14_COMPLETION_PLAN.md).
- **L1856-L1856** [Javadoc] → `public static final class Building`
  > Filled in by its 1.14 completion stream (docs/V14_COMPLETION_PLAN.md).
- **L1888-L1891** [Javadoc] → `public static final class VillageBlocks`
  > The last blocks 1.14's villages place that 1.12.2 lacks, Backport Core's since 2.8.1 (its shared blocks). Extends
  > {@code Object}, as every category must.

### `RetroFutureVillageAndPillage`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/RetroFutureVillageAndPillage.java`

- **L37-L40** [Javadoc] → `public static final BiomeWeights BIOME_WEIGHTS`
  > How often the bamboo jungle generates: its line in Backport Core's {@code biomes.weights} list (Core 1.6.0), set on
  > Core's Biome Weights page. It scales the one-in-{@code bambooJungleRarity} roll (see BambooJungleLayers).
- **L44-L44** [Javadoc] → `public static RetroFutureVillageAndPillage instance`
  > Required by Forge's GUI system, which keys screens on the owning mod instance.
- **L48-L52** [Javadoc] → `private static void registerTweaks()`
  > The systems this mod applies CraftTweaker's {@code mods.retrofuture.*} changes to (Backport Core keeps them; see
  > Core's docs/CRAFTTWEAKER.md), each with what {@code /backporttweaks} prints. Lambdas, not method references,
  > so no system class loads before its content is registered.
- **L167-L170** [Javadoc] → `public void init(net.minecraftforge.fml.common.event.FMLInitializationEvent event)`
  > Careers are added here rather than in preInit because the vanilla profession they attach to has
  > to exist first, and registries are only populated once preInit is over.
- **L185-L185** [Javadoc] → `public void postInit(net.minecraftforge.fml.common.event.FMLPostInitializationEvent event)`
  > Catches recipes for hidden duplicates that were added after the recipe registry event.
- **L199-L199** [Javadoc] → `public void loadComplete(net.minecraftforge.fml.common.event.FMLLoadCompleteEvent event)`
  > Every mod's recipes are in by now, so the smithing table's upgrades can be gathered.
- **L206-L212** [Javadoc] → `public void serverStarting(net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent event)`
  > Drops both saws' tables so the next use rebuilds them.
  >
  > <p>It is worked out from the crafting recipes in the registry, and a client's copy of that
  > registry belongs to whatever server it last joined - so a table built against the previous one
  > would offer shapes this world has never heard of.
- **L223-L226** [Javadoc] → `public void selfTest(net.minecraftforge.fml.common.event.FMLServerStartedEvent event)`
  > Starts the headless self-test when a test build asks for one ({@code -Pselftest=all}). Reached by name,
  > so a release jar, which has no test classes, never links against them.
- **L241-L241** [Javadoc] → `public void serverStarted(net.minecraftforge.fml.common.event.FMLServerStartingEvent event)`
  > Registers the commands this mod adds: the one that draws a village, /forgive, /librarian and /discount.

### `BabyModels`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/BabyModels.java`

- **L29-L29** [Javadoc] → `public static boolean active()`
  > @return true when babies draw 26.1's models
- **L40-L43** [Javadoc] → `public static Render<?> unwrap(Render<?> render)`
  > @return the renderer under a baby wrapper (this mod's, or Game Drops' around vanilla's horses, cows and the
  >         rest: both have {@code vanilla()}), or {@code render} itself, for adding layers to what adults use

### `VillagerBabies`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/VillagerBabies.java`

- **L30-L30** [Javadoc] → `private static final List<String> TYPES`
  > 26.3's villager types, each with a baby overlay.
- **L37-L37** [Javadoc] → `public static void install()`
  > From client post-init, once the renderers exist.

### `BabyCatModel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/model/BabyCatModel.java`

- **L12-L12** [Javadoc] → `public final class BabyCatModel extends BabyModel<EntityCat>`
  > 26.3's {@code BabyCatModel}: {@code BabyFelineModel}'s layer and {@code setupAnim}.
- **L148-L148** [Javadoc] → `static float rotLerp(float delta, float from, float to)`
  > {@code Mth.rotLerp}, which wraps in degrees: 26.3's cat hands it radians, so it is a plain lerp in practice.

### `BabyFoxModel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/model/BabyFoxModel.java`

- **L13-L13** [Javadoc] → `public final class BabyFoxModel extends BabyModel<EntityFox>`
  > 26.3's {@code BabyFoxModel} with {@code FoxModel.setupAnim}.

### `BabyPandaModel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/model/BabyPandaModel.java`

- **L12-L12** [Javadoc] → `public final class BabyPandaModel extends BabyModel<EntityPanda>`
  > 26.3's {@code BabyPandaModel} with {@code PandaModel.setupAnim}. Babies never roll there ({@code rollAmount} 0).
- **L117-L117** [Javadoc] → `private static float rotLerpRad(float delta, float from, float to)`
  > {@code Mth.rotLerpRad}.

### `BabyVillagerModel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/model/BabyVillagerModel.java`

- **L15-L15** [Javadoc] → `public final class BabyVillagerModel extends BabyModel<EntityVillager> implements HeadedModel`
  > 26.3's {@code BabyVillagerModel} with {@code VillagerModel.setupAnim}. 1.12's villagers are never unhappy.

### `FoxBabyAnimation`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/model/FoxBabyAnimation.java`

- **L11-L11** [Javadoc] → `public final class FoxBabyAnimation`
  > 26.3's {@code FoxBabyAnimation}, transcribed from the jar: the baby fox's walk.

### `BabyHeadLayer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/render/BabyHeadLayer.java`

- **L35-L38** [Javadoc] → `public BabyHeadLayer(HeadedModel model, float yOffset, float skullYOffset, float horizontalScale, float headLayerScale)`
  > {@code CustomHeadLayer.Transforms}: (0, 0, 1) by default, villagers (-0.1171875, -0.07421875, 1); and the
  > model's {@code getCustomHeadLayerScale}.
- **L80-L80** [Javadoc] → `private static GameProfile profile(ItemStack stack)`
  > The skull owner, as 1.12's {@code LayerCustomHead} resolves it.

### `BabyRender`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/render/BabyRender.java`

- **L13-L13** [Javadoc] → `public interface Texture<T>`
  > Chooses a baby's texture.
- **L20-L22** [Javadoc] → `public BabyRender(RenderManager manager, ModelBase model, float shadow, Texture<T> texture)`
  > @param shadow 26.3's shadow radius for the adult; 1.12 halves it for children as 26.3 does
- **L28-L28** [Javadoc] → `public static ResourceLocation tex(String path)`
  > @return {@code retrofuturevillageandpillage:textures/entity/<path>.png}
- **L42-L42** [Javadoc] → `public boolean handles(T entity)`
  > Whether this renderer can draw the entity as 26.3 does; otherwise vanilla's draws it.

### `OverlayLayer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/babies/client/render/OverlayLayer.java`

- **L12-L12** [Javadoc] → `public interface Overlay<T>`
  > The overlay's texture and tint for an entity, or null for none.
- **L14-L14** [Javadoc] → `ResourceLocation texture(T entity)`
  > @return the texture, or null to draw nothing
- **L17-L17** [Javadoc] → `float[] color(T entity, float partialTicks)`
  > @return red, green, blue
- **L35-L35** [Javadoc] → `public static <T extends EntityLivingBase> Overlay<T> plain(final ResourceLocation texture)`
  > An untinted overlay.

### `BambooContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooContent.java`

- **L38-L38** [Javadoc] → `private static final int PANDA_ID`
  > Network id within this mod; see docs/V14_COMPLETION_PLAN.md.
- **L41-L41** [Javadoc] → `private static final int BURN_TIME`
  > Bamboo and scaffolding both burn for 50 ticks, a quarter of an item, as in 1.14.
- **L85-L85** [Javadoc] → `public static boolean enabled()`
  > @return true if this mod adds bamboo, scaffolding and pandas - fixed for the whole session
- **L229-L229** [Javadoc] → `public static void registerRecipes(RegistryEvent.Register<IRecipe> event)`
  > Lowest priority: every item and every JSON recipe is in by now.
- **L246-L246** [Javadoc] → `public static void onWorldLoad(WorldEvent.Load event)`
  > Future MC's pandas are dealt with once, when the first world loads and every mod is ready.
- **L255-L255** [Javadoc] → `public static boolean isBamboo(ItemStack stack)`
  > @return true for this mod's bamboo, or Future MC's, which pandas also eat
- **L264-L268** [Javadoc] → `private static void rtgTerrain(Biome biome, String template)`
  > Realistic Terrain Generation builds only biomes registered with it, and makes any other one plains. Backport
  > Core's {@code RtgBiomes} (1.4.5) registers this biome on the terrain of the vanilla biome named here; reached by
  > name, so with an older Core the biome simply stays RTG's patch biome in RTG worlds.

### `BambooFeature`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooFeature.java`

- **L16-L21** [Javadoc] → `static boolean place(World world, Random rand, BlockPos pos, float podzolChance, int areaX, int areaZ)`
  > @param podzolChance chance of the podzol disc: 0.2 in bamboo jungles, 0 elsewhere
  > @param areaX        west edge of the area population may touch
  > @param areaZ        north edge of that area
  > @return true if a stalk was placed
- **L67-L67** [Javadoc] → `private static boolean isDirtLike(IBlockState state)`
  > 1.14's {@code dirt_like} tag: dirt in all its kinds, grass and mycelium.

### `BambooFutureMc`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooFutureMc.java`

- **L44-L44** [Javadoc] → `static boolean generatesJungleBamboo()`
  > @return true when Future MC is generating its own bamboo in jungles
- **L49-L49** [Javadoc] → `static boolean leaveJunglesToFutureMc()`
  > @return true if this mod's pandas should be left out of ordinary jungles
- **L54-L54** [Javadoc] → `static Item futureMcBamboo()`
  > @return Future MC's bamboo item, which pandas also eat, or null
- **L66-L66** [Javadoc] → `public static Set<Item> hiddenItems()`
  > @return the bamboo and scaffolding items hidden by {@code compat.futureMcDuplicates}
- **L83-L87** [Javadoc] → `static void hide(IForgeRegistry<IRecipe> recipes)`
  > Takes the hidden items out of the creative menu and removes their recipes. Called from the
  > recipe registry event at its lowest priority, by which point every item exists and every JSON
  > recipe is loaded.
- **L112-L115** [Javadoc] → `static void removeFutureMcPandaSpawns()`
  > With this mod's pandas kept, stops Future MC's spawning naturally. Run once the first world
  > loads, after every mod has added its spawns.

### `BambooJungleLayers`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BambooJungleLayers.java`

- **L20-L20** [Javadoc] → `private static final long SEED`
  > Seeds this mod's layers so they never correlate with vanilla's.
- **L23-L23** [Javadoc] → `private static final int ZOOMS`
  > Zoom steps from the 256-block cell scale down to the 4-block scale of the biome map.
- **L29-L29** [Javadoc] → `static double weight()`
  > @return this server's bamboo jungle weight (Core's Biome Weights page)
- **L34-L37** [Javadoc] → `static boolean weighted(boolean rolled, int rarity, double weight, int draw)`
  > The one-in-{@code rarity} roll under a weight other than 1 ({@link BiomeWeights#hit}); {@code draw} is one more
  > {@code nextInt(1 << 24)} at the cell's own seed, so no other cell changes.
- **L42-L42** [Javadoc] → `public static void onInitBiomeGens(WorldTypeEvent.InitBiomeGens event)`
  > High, so the rebuilt map is the one later handlers (Update Aquatic's oceans) work on.
- **L84-L84** [Javadoc] → `private static boolean unchanged(WorldTypeEvent.InitBiomeGens event)`
  > @return true if the map is still the one vanilla built (nobody before this changed it)
- **L99-L99** [Javadoc] → `private static final class Regions extends GenLayer`
  > One cell in {@code rarity} marked, the rest not.
- **L128-L128** [Javadoc] → `private static final class Swap extends GenLayer`
  > The finished map, with marked jungle turned into bamboo jungle.

### `BiomeBambooJungle`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BiomeBambooJungle.java`

- **L30-L30** [Javadoc] → `private static final int NOISE_TO_COUNT`
  > 1.14's {@code TOP_SOLID_HEIGHTMAP_NOISE_BIASED} settings for bamboo.
- **L36-L36** [Javadoc] → `private static final WorldGenAbstractTree NOTHING`
  > A tree choice that grows nothing, for the selector's empty outcome.
- **L50-L54** [Javadoc] → `public Class<? extends Biome> getBiomeClass()`
  > A jungle to every biome layer that asks: 1.14's layers compare biome categories, and the bamboo
  > jungle's is the jungle's, where 1.12.2's layers compare {@code getBiomeClass()} (the shore layer's
  > jungle edges and beaches, "same biome" for hills and edges).

### `BlockBamboo`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BlockBamboo.java`

- **L38-L38** [Javadoc] → `public static final PropertyInteger AGE`
  > Thickness: 0 thin, 1 thick. Named as 1.14 names it.
- **L41-L41** [Javadoc] → `public static final PropertyInteger STAGE`
  > 1 once this block will grow no further.
- **L44-L44** [Javadoc] → `public static final int MAX_HEIGHT`
  > The tallest a stalk ever grows.
- **L51-L54** [Javadoc] → `static final Material MATERIAL`
  > 1.14's {@code Material.BAMBOO}: blocks movement (so water cannot wash it away and mobs path
  > around it), burns, and is broken rather than shoved by a piston.
- **L106-L112** [Javadoc] → `public static boolean isSoil(IBlockState state)`
  > 1.14's {@code bamboo_plantable_on} tag: sand, red sand, gravel, dirt, coarse dirt, podzol,
  > grass and mycelium, and bamboo itself.
  >
  > <p>Any block made of grass is accepted too, so modded grass blocks take bamboo the way the
  > vanilla grass block does.
- **L132-L135** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand)`
  > What placing bamboo here makes: a shoot on bare soil, or another block of stalk on top of a
  > stalk or shoot, as thick as the stalk below.
- **L164-L164** [Javadoc] → `public void updateTick(World world, BlockPos pos, IBlockState state, Random rand)`
  > Scheduled ticks only check the block can still stand; growth is the random tick.
- **L191-L194** [Javadoc] → `protected void grow(IBlockState state, World world, BlockPos pos, Random rand, int height)`
  > Adds one block on top of the block at {@code pos}, which is {@code height} blocks tall
  > counting itself, and moves the leaves up with it.
- **L219-L219** [Javadoc] → `protected int heightAbove(IBlockAccess world, BlockPos pos)`
  > @return how many blocks of bamboo stand directly above this one, up to 16
- **L228-L228** [Javadoc] → `protected int heightBelow(IBlockAccess world, BlockPos pos)`
  > @return how many blocks of bamboo stand directly below this one, up to 16
- **L249-L249** [Javadoc] → `public void grow(World world, Random rand, BlockPos pos, IBlockState state)`
  > One or two blocks on top of the whole stalk, wherever on it the bone meal was used.
- **L271-L271** [Javadoc] → `public float getPlayerRelativeBlockHardness(IBlockState state, EntityPlayer player, World world, BlockPos pos)`
  > A sword cuts bamboo in one hit, as in 1.14.
- **L361-L361** [Javadoc] → `public IBlockState trunk()`
  > Thick, bare and still growing: the body of a stalk, as worldgen builds it.

### `BlockScaffolding`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/BlockScaffolding.java`

- **L39-L39** [Javadoc] → `public static final int MAX_DISTANCE`
  > A scaffold this far from support cannot stand.
- **L42-L42** [Javadoc] → `private static final double EPSILON`
  > 1.14 compares heights with this slack, in floats.
- **L45-L45** [Javadoc] → `private static final AxisAlignedBB[] STABLE`
  > The platform on top and the four legs: what stops you when you stand on it.
- **L54-L54** [Javadoc] → `private static final AxisAlignedBB BOTTOM_FRAME`
  > The extra frame along the bottom of a hanging scaffold.
- **L57-L57** [Javadoc] → `private static final double CLIMB_SPEED`
  > Ladder climbing speed in 1.14.
- **L60-L64** [Javadoc] → `private static final double SNEAK_DESCENT`
  > The motion to leave behind so the next tick's move is exactly 1.14's 0.15-a-tick descent.
  > 1.12 applies gravity ({@code -0.08}, then {@code *0.98}) between this block seeing the
  > entity and that entity moving again: {@code (v - 0.08) * 0.98 = -0.15}.
- **L67-L67** [Javadoc] → `private static final Field IS_JUMPING`
  > {@code EntityLivingBase.isJumping}: the jump key for players, the jump intent for mobs.
- **L71-L76** [Javadoc] → `static final Material MATERIAL`
  > 1.14's {@code Material.MISCELLANEOUS}, sand-colored on maps. It blocks movement as far as
  > water and falling blocks are concerned - so flowing water cannot wash scaffolding away - while
  > {@link #isPassable} lets mobs plan paths through it. A water source it holds is Fluidlogged
  > API's, through Backport Core ({@link Waterloggable}), as current Java waterlogs scaffolding.
- **L132-L132** [Javadoc] → `public static int getDistance(IBlockAccess world, BlockPos pos)`
  > @return how far {@code pos} would be from support, 0 to 7, as 1.14 counts it
- **L158-L158** [Javadoc] → `private boolean isBottom(IBlockAccess world, BlockPos pos, int distance)`
  > A scaffold off the ground with no scaffold below it shows its bottom frame.
- **L189-L189** [Javadoc] → `public void updateTick(World world, BlockPos pos, IBlockState state, Random rand)`
  > 1.14's {@code tick}: re-count the distance, then settle, break or fall.
- **L208-L212** [Javadoc] → `public void addCollisionBoxToList(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, @Nullable Entity entity,`
  > 1.14's {@code getCollisionShape}, per entity: solid on top for anyone standing above it and
  > not sneaking, the bottom frame of a hanging scaffold for anyone not below it, and otherwise
  > nothing.
- **L231-L231** [Javadoc] → `public AxisAlignedBB getCollisionBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos)`
  > No box without an entity: placing scaffolding where you stand is allowed, as in 1.14.
- **L243-L243** [Javadoc] → `public boolean isLadder(IBlockState state, IBlockAccess world, BlockPos pos, EntityLivingBase entity)`
  > A ladder to anything not sneaking; see the class notes for why sneaking is not.
- **L249-L255** [Javadoc] → `public void onEntityCollision(World world, BlockPos pos, IBlockState state, Entity entity)`
  > Climbing and sneaking down, for an entity whose feet are in this scaffold - the block 1.12
  > and 1.14 both ask about when deciding whether you are on a ladder.
  >
  > <p>This runs inside the entity's move, before gravity: the same point at which 1.14 sets a
  > climbing entity's upward motion, so climbing is 1.14's speed exactly.

### `EntityPanda`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/EntityPanda.java`

- **L73-L73** [Javadoc] → `static final Predicate<EntityItem> PANDA_ITEMS`
  > Bamboo or cake lying on the ground, ready to be picked up.
- **L80-L80** [Javadoc] → `private boolean gotBamboo`
  > Set when the panda's attacker fed it bamboo: it forgives them.
- **L82-L82** [Javadoc] → `private boolean didBite`
  > Set when a panda that is not aggressive has bitten back once.
- **L84-L84** [Javadoc] → `public int rollCounter`
  > Ticks into the current roll, 0 when not rolling. Read by the renderer.
- **L87-L87** [Javadoc] → `private EntityPlayer unhappyAt`
  > Who an unhappy panda is glaring at.
- **L212-L212** [Javadoc] → `public PandaGene getPersonality()`
  > @return the personality the two genes make
- **L237-L237** [Javadoc] → `public boolean isScared()`
  > A worried panda in a thunderstorm: cowering, and good for nothing else.
- **L242-L242** [Javadoc] → `void setGenesFromParents(EntityPanda first, @Nullable EntityPanda second)`
  > One gene from each parent, each picked from that parent's two, then a 1 in 32 mutation each.
- **L271-L271** [Javadoc] → `void applyPersonalityAttributes()`
  > Weak pandas have 10 health and lazy ones walk at under half speed.
- **L426-L429** [Javadoc] → `private void handleEating()`
  > Starts eating whatever it holds a moment after sitting down with it, and finishes some time
  > after four seconds - eating it if it is food, otherwise just putting it down again.
- **L510-L510** [Javadoc] → `private void handleRoll()`
  > A roll lasts 32 ticks: a lunge forward and three hops as it goes over.
- **L538-L538** [Javadoc] → `private void afterSneeze()`
  > The sneeze itself: a puff, a sound, startled adults, and now and then a slime ball.
- **L558-L558** [Javadoc] → `public boolean canPerformAction()`
  > @return true when it is doing nothing in particular, and free to start something
- **L582-L582** [Javadoc] → `protected void updateEquipmentIfNeeded(EntityItem item)`
  > Picks up bamboo or cake when its paws are free, and always drops it again on death.
- **L696-L696** [Javadoc] → `private static final class GroupData implements IEntityLivingData`
  > Marks the second and later pandas of a spawned group, so some of them can be cubs.
- **L700-L700** [Javadoc] → `private static final class MoveHelper extends EntityMoveHelper`
  > Stands still while busy: sitting, eating, rolling, lying back or cowering.
- **L717-L717** [Javadoc] → `private static final class PanicGoal extends EntityAIPanic`
  > Only fire makes a panda run - toward water if there is some.
- **L741-L748** [Javadoc] → `private static final class BreedGoal extends EntityAIMate`
  > Breeding, but only beside growing bamboo.
  >
  > <p>Without bamboo, at most once every 30 seconds, the panda turns unhappy for 32 ticks: it
  > shakes its head, bleats twice and stares at the nearest player within 8 blocks. 1.14 makes
  > that player its attack target, which would set the bite goal on them; the wiki describes only
  > the head-shaking, so this panda glares and does not bite.
- **L774-L774** [Javadoc] → `private boolean canFindBamboo()`
  > Bamboo stalk within 7 blocks across and up to 2 blocks above the panda's feet.
- **L814-L814** [Javadoc] → `private static final class AvoidGoal<T extends Entity> extends EntityAIAvoidEntity<T>`
  > Only worried pandas keep their distance.
- **L830-L835** [Javadoc] → `private static final class SitGoal extends EntityAIBase`
  > Sitting down to eat: walks over to bamboo or cake lying within eight blocks, picks it up (as
  > any mob picks up loot), sits and holds it. Gets up again after a while - lazy pandas stay down
  > longer - putting down anything it did not eat, and waits 10 to 160 seconds (lazy: 10 to 60)
  > before doing it again.
- **L896-L896** [Javadoc] → `private static final class LieOnBackGoal extends EntityAIBase`
  > Lazy pandas roll onto their backs now and then. A player's click turns them back over.
- **L932-L932** [Javadoc] → `private static final class SneezeGoal extends EntityAIBase`
  > Cubs sneeze: one in 6000 ticks, or one in 500 for a weak cub.
- **L976-L980** [Javadoc] → `private static final class RollGoal extends EntityAIBase`
  > Rolling over: cubs and playful pandas, on the ground and free. Always when the block ahead
  > and below is air - so they tumble off ledges - otherwise one tick in 60 for a playful panda
  > and one in 500 for a cub.
- **L1024-L1027** [Javadoc] → `private static final class HurtByTargetGoal extends EntityAIHurtByTarget`
  > Fights back when hit. Aggressive pandas call nearby aggressive pandas in and keep at it; the
  > rest bite once and stop, and any panda stops if its attacker feeds it bamboo.

### `ItemScaffolding`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/ItemScaffolding.java`

- **L16-L16** [Javadoc] → `private static final int REACH`
  > How many horizontal steps the extension may search.
- **L23-L27** [Javadoc] → `public boolean canPlaceBlockOnSide(World world, BlockPos pos, EnumFacing side, EntityPlayer player, net.minecraft.item.ItemStack stack)`
  > The client asks this before it even sends the click to the server. Against a scaffold the
  > answer depends on where the extension ends up, which {@link #onItemUse} works out, so the
  > click is always let through.

### `Layers114`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/Layers114.java`

- **L32-L32** [Javadoc] → `static GenLayer[] build(long seed, WorldType type, Biome bamboo, Biome bambooHills, int rarity)`
  > @return 1.14.4's {biomes, block-scale biomes, biomes}, seeded
- **L86-L86** [Javadoc] → `static final class RareBiomeLarge extends GenLayer`
  > 1.14.4's {@code RareBiomeLargeLayer}: {@code nextRandom(10) == 0 && jungle ? bamboo jungle : value}.
- **L92-L92** [Javadoc] → `private final double weight`
  > Backport Core's {@code biomes.weights} line for the bamboo jungle, read when the world's map is built.
- **L122-L126** [Javadoc] → `static final class BiomeEdge extends GenLayer`
  > 1.12.2's biome edge layer, plus 1.14.4's one bamboo rule: a swamp with a bamboo jungle beside it (and no
  > desert or snow, which make it plains first) becomes jungle edge, as next to a jungle. The edge layer
  > draws no random numbers, so its answer can be corrected afterwards.
- **L168-L171** [Javadoc] → `static final class Hills extends GenLayer`
  > 1.12.2's {@code GenLayerHills} as 1.14.4's {@code RegionHillsLayer} runs it: bamboo jungle hills from
  > bamboo jungle, and a river noise seeded with the world seed.

### `PandaGene`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/PandaGene.java`

- **L38-L38** [Javadoc] → `public static PandaGene personality(PandaGene main, PandaGene hidden)`
  > @return the personality a panda with these two genes shows
- **L59-L62** [Javadoc] → `public static PandaGene random(Random rand)`
  > A gene for a panda that has no parents, at 1.14's odds: lazy, worried, playful and aggressive
  > 1 in 16 each, weak 5 in 16, brown 2 in 16, and normal the remaining 5.

### `BambooClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/client/BambooClient.java`

- **L24-L24** [Javadoc] → `public static void init()`
  > Called from {@code ClientSetup.init}, during pre-initialization.

### `ModelPanda`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/client/ModelPanda.java`

- **L43-L48** [Javadoc] → `public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale)`
  > 1.14.4's {@code PandaModel.render} (read from its client jar): a baby's head is scaled by 0.5555555 and moved by
  > (0, 23 * scale, 0.3), its body and legs scaled to 1/3 and moved down by 49 * scale. 1.12's {@code ModelQuadruped}
  > would use its defaults instead (full-size head moved by (0, 8, 4), body at 1/2), which left a baby's head
  > floating in front of its body.
- **L161-L161** [Javadoc] → `private static float rotlerp(float from, float to, float amount)`
  > Interpolates an angle the short way round.

### `RenderPanda`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/bamboo/client/RenderPanda.java`

- **L61-L61** [Javadoc] → `static boolean newBaby(EntityPanda panda)`
  > @return true when this panda draws 26.1's baby model
- **L142-L142** [Javadoc] → `private static final class HeldItemLayer implements LayerRenderer<EntityPanda>`
  > What a sitting panda holds, raised to its mouth and bobbing while it eats.

### `BannerPatterns`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BannerPatterns.java`

- **L11-L11** [Javadoc] → `public static final int NONE`
  > Nothing chosen. {@code BASE}'s own position, which no loom button ever selects.
- **L14-L14** [Javadoc] → `public static final int MAX_PATTERNS`
  > How many patterns one banner may carry. 1.14's limit, and 1.12.2's crafting limit too.
- **L17-L24** [Javadoc] → `private static final BannerPattern[] SPECIAL`
  > The patterns a pattern item is needed for, in 1.14's order.
  >
  > <p>Listed rather than derived: {@link BannerPattern#hasPatternItem()} looks like the right
  > question and is not, because curly border and bricks answer yes to it and are both freely
  > chosen at a loom. That is 1.12.2 describing how the pattern was <em>crafted</em>, which 1.14
  > stopped using.
- **L34-L34** [Javadoc] → `public static final int FREE_COUNT`
  > The last index a player may pick from the list. Everything above it needs a pattern item.
- **L66-L66** [Javadoc] → `public static int count()`
  > @return how many positions there are, {@code BASE} included
- **L71-L71** [Javadoc] → `public static BannerPattern byIndex(int index)`
  > @return the pattern at a position, or {@code BASE} for anything out of range
- **L76-L76** [Javadoc] → `public static int indexOf(BannerPattern pattern)`
  > @return where a pattern sits, or {@link #NONE} if it is not one this mod knows
- **L87-L87** [Javadoc] → `public static boolean isFree(int index)`
  > @return true if this is one of the patterns the loom offers without a pattern item

### `BlockBarrel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockBarrel.java`

- **L23-L23** [Javadoc] → `public static final PropertyDirection FACING`
  > All six directions, not just the horizontal four - the lid can face up or down.
- **L26-L26** [Javadoc] → `public static final PropertyBool OPEN`
  > Whether anyone currently has it open, which swaps the lid texture.
- **L51-L56** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > Opens the standard chest screen.
  >
  > <p>No handler and no packet of ours: the tile entity reports itself as a chest-shaped
  > container, so vanilla's own window handling does the rest.
- **L72-L81** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta,`
  > Placed with the lid toward the player, so standing over one and placing it gives an
  > upward-facing barrel.
  >
  > <p>Deliberately no {@code getOpposite()} here. {@code getDirectionFromEntityLiving} already
  > answers "which way is the player from this block" - it returns UP when they are standing above
  > it - so taking the opposite turned the lid away and buried it in the floor. 1.14 needs the
  > inversion because its helper reports where the player is *looking*, which is the other
  > question.
- **L91-L91** [Javadoc] → `public void breakBlock(World world, BlockPos pos, IBlockState state)`
  > Contents spill when it is broken, as any container's should.
- **L119-L122** [Javadoc] → `public IBlockState getStateFromMeta(int meta)`
  > Six directions and an open flag pack into four bits with one to spare - direction in the low
  > three, open in the fourth.

### `BlockBell`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockBell.java`

- **L18-L18** [Javadoc] → `public enum Attachment implements net.minecraft.util.IStringSerializable`
  > 1.14's {@code BellAttachment}, in its order: the saved metadata's top two bits.
- **L37-L37** [Javadoc] → `private static final AxisAlignedBB FLOOR_NS`
  > 1.14's outlines, as near as one box each gets: the stand, and the bell with its bar.
- **L65-L65** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing clicked, float hitX, float hitY, float hitZ, int meta, net.minecraft.entity.EntityLivingBase plac`
  > 1.14's placement: by the face clicked.
- **L117-L122** [Javadoc] → `public boolean eventReceived(IBlockState state, World world, BlockPos pos, int id, int param)`
  > Passes block events on to the tile entity, which is what makes the swing reach clients.
  >
  > <p>Vanilla routes them this way for chest lids and note blocks too: the server posts an event,
  > every client watching the block receives it, and each starts the animation locally.
- **L141-L147** [Javadoc] → `public boolean ringFromHit(World world, BlockPos pos, IBlockState state, EnumFacing side, net.minecraft.util.math.Vec3d at, @javax.annotation.Nullable EntityPlayer shooter)`
  > 1.14's {@code BellBlock.onProjectileHit}: an arrow rings the bell when it strikes it as a hand would count -
  > {@code isProperHit}: on the side the bell swings toward, below its top 3/16, or anywhere on the bottom or top.
  >
  > @param shooter the player who loosed it, credited with the ring
  > @return true if the bell rang
- **L158-L158** [Javadoc] → `static boolean isProperHit(IBlockState state, EnumFacing side, double y)`
  > 1.14's {@code isProperHit}.
- **L177-L180** [Javadoc] → `public void ringByVillager(World world, BlockPos pos)`
  > A villager rings the bell, as 1.14's {@code RingBellTask} has them do when a raid is coming:
  > the same as a player striking it, from the north.
- **L187-L189** [Javadoc] → `private void ring(World world, BlockPos pos, EnumFacing struck)`
  > @param struck the side the bell was hit on, which decides which way it swings

### `BlockComposter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockComposter.java`

- **L28-L28** [Javadoc] → `private static final double THICKNESS`
  > Wall thickness and floor height, in sixteenths, matching 1.14's inner box.
- **L36-L39** [Javadoc] → `public static final PropertyInteger LEVEL`
  > How full the composter is. Levels 1 to 7 are compost piling up; 8 means it has finished and is
  > holding bone meal, which is what makes the ready state visible before you take it.
- **L42-L42** [Javadoc] → `public static final int READY`
  > The level at which composting is done and bone meal can be collected.
- **L45-L45** [Javadoc] → `public static final int FULL`
  > 1.14's full bin: takes nothing more, and turns {@link #READY} after {@link #FINISH_TICKS}.
- **L48-L48** [Javadoc] → `private static final int FINISH_TICKS`
  > 1.14's 20 ticks from full to ready.
- **L51-L51** [Javadoc] → `private static final int EVENT_FILL`
  > The block event that carries 1.14's level event 1500 (fill particles) to clients.
- **L75-L81** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > Feed it, or empty it - 1.14's {@code ComposterBlock.use}.
  >
  > <p>A compostable goes in while the level is below 7; at 7 the bin is full and takes nothing (the click still
  > counts, so nothing is placed) until it finishes, a second later. A finished composter gives up its bone meal
  > whatever is held.
- **L105-L108** [Javadoc] → `private void harvest(World world, BlockPos pos, IBlockState state)`
  > Takes the bone meal and empties the bin: 1.14's item, popped from a random spot in the top of the block, and
  > its empty sound.
- **L123-L128** [Javadoc] → `private static boolean insert(World world, BlockPos pos, IBlockState state, ItemStack stack)`
  > 1.14's {@code addItem}: one item in, which raises the level if the bin is empty or the item's chance comes up.
  > Reaching 7 fills it, and it finishes a second later ({@link #updateTick}).
  >
  > @return true if the level rose
- **L143-L143** [Javadoc] → `public void updateTick(World world, BlockPos pos, IBlockState state, java.util.Random rand)`
  > 1.14's {@code tick}: a full composter finishes, with its ready sound.
- **L152-L152** [Javadoc] → `public void onBlockAdded(World world, BlockPos pos, IBlockState state)`
  > 1.14's {@code onPlace}: a full composter placed (or moved) still finishes.
- **L161-L164** [Javadoc] → `public static void fillEffects(World world, BlockPos pos, boolean success)`
  > 1.14's level event 1500: the fill sound - the success one when the level rose - and, on every client nearby,
  > {@link com.canoestudio.retrofuturevillageandpillage.client.ComposterParticles}' glints, sent as a block event.
- **L185-L187** [Javadoc] → `public static void empty(World world, BlockPos pos)`
  > Empties a full composter without dropping anything, for when a hopper takes the bone meal.
- **L195-L200** [Javadoc] → `public static void compostFromHopper(World world, BlockPos pos, ItemStack stack)`
  > Composts one item pushed in by a hopper or a dropper: 1.14's {@code InputContainer}, effects and all.
  >
  > <p>Shares the chance roll with the right-click path, so a hopper is neither faster nor slower
  > than doing it by hand - only tidier.
- **L205-L212** [Javadoc] → `public static boolean compostOne(World world, BlockPos pos, ItemStack stack, boolean effects)`
  > Composts one of this item without using it up - the caller does that, since a hopper and a
  > villager hold their items differently. Nothing goes in once the bin is full (level 7).
  >
  > @param effects whether to play the fill sound and particles now; a villager composting a handful plays them
  >                once ({@link #fillEffects})
  > @return true if the level rose
- **L226-L226** [Javadoc] → `public static boolean isFull(World world, BlockPos pos)`
  > @return true if the composter here takes no more: full (finishing) or ready
- **L232-L232** [Javadoc] → `public static boolean isReady(World world, BlockPos pos)`
  > @return true if the block here is a composter with bone meal ready
- **L238-L238** [Javadoc] → `public static void takeBoneMeal(World world, BlockPos pos)`
  > Empties a finished composter, the bone meal landing on top as when a player takes it.
- **L257-L259** [Javadoc] → `public boolean hasComparatorInputOverride(IBlockState state)`
  > @return how strongly a comparator reads it, which is simply how full it is.
- **L270-L284** [Javadoc] → `public void addCollisionBoxToList(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, @Nullable Entity entity,`
  > Adds each solid piece separately, which is what lets an entity occupy the middle.
  >
  > <p>The default implementation offers a single box and would seal the block. Listing the pieces
  > means the hollow is genuinely empty as far as collision is concerned.
  >
  > <h2>The floor rises with the compost</h2>
  > As in the game, the inside floor sits at 2/16 when empty and climbs 2/16 with each level, so a
  > nearly full composter is barely a dip and a finished one is solid.
  >
  > <h2>Except for villagers</h2>
  > Villagers treat it as solid. Their pathfinding counts the rim of a composter as somewhere to
  > walk, a farmer goes to its composter every few seconds during work hours, and one that stepped
  > on the rim dropped into the hole and could not find a way out again.
- **L304-L304** [Javadoc] → `private static double floorHeight(IBlockState state)`
  > The game's inside floor: 2/16 when empty, then 1 + 2 per level, in sixteenths, up to full.
- **L310-L310** [Javadoc] → `public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos)`
  > The aiming outline stays a full cube, as it is in 1.14.
- **L326-L328** [Javadoc] → `public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face)`
  > The sides are solid enough to support a torch, but the top is not - it is open.

### `BlockFurnaceVariant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockFurnaceVariant.java`

- **L64-L64** [Javadoc] → `public int getLightValue(IBlockState state)`
  > Lit furnaces glow, as vanilla's do.
- **L70-L75** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > Smoke and flame from the front while it is burning.
  >
  > <p>Offset onto the facing side rather than the block centre, so it reads as coming out of the
  > opening - which is the only reason these blocks have a front at all.
- **L102-L102** [Javadoc] → `public void breakBlock(World world, BlockPos pos, IBlockState state)`
  > Contents spill when broken, as a furnace's do.

### `BlockGrindstone`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockGrindstone.java`

- **L24-L24** [Javadoc] → `public enum Face implements IStringSerializable`
  > 1.14's {@code AttachFace}.
- **L59-L59** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta,`
  > 1.14's nearest looking direction: whichever axis the player's look leans along most.

### `BlockLantern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockLantern.java`

- **L26-L26** [Javadoc] → `private static final AxisAlignedBB STANDING`
  > 1.14's {@code LanternBlock} shapes, the body and the cap as one box each way up.

### `BlockLectern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockLectern.java`

- **L35-L35** [Javadoc] → `private static final int PULSE_TICKS`
  > How long the pulse lasts. Two ticks is enough for a repeater to catch, and is 1.14's.
- **L84-L89** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > Right-click puts a book on, or opens the one already there.
  >
  > <p>An empty lectern with an empty hand does nothing at all, rather than opening a blank screen -
  > the block is only interactive once there is something to read.
- **L117-L117** [Javadoc] → `public static boolean tryPlaceBook(World world, BlockPos pos, IBlockState state, ItemStack stack)`
  > @return true if the book went on the stand
- **L143-L148** [Javadoc] → `public static void pulse(World world, BlockPos pos, IBlockState state)`
  > Flicks the signal on, and schedules it back off.
  >
  > <p>Deliberately a pulse rather than a level: a page turn is an event, and a lectern that stayed
  > powered would say "a page was turned once" forever.
- **L163-L166** [Javadoc] → `private static void notifyBelow(World world, BlockPos pos, IBlockState state)`
  > The signal comes out of the bottom, as 1.14's does - so a lectern can sit on top of the circuit
  > it drives without the wire being visible beside it.
- **L191-L191** [Javadoc] → `private static void dropBook(World world, BlockPos pos, IBlockState state)`
  > Dropped just in front of the stand rather than inside it, so it is easy to see and pick up.

### `BlockWorkstation`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockWorkstation.java`

- **L23-L26** [Javadoc] → `public BlockWorkstation(Material material, SoundType sound, float hardness, boolean cutout)`
  > @param cutout true if the block's textures have transparent areas that must be discarded
  >               rather than blended
- **L37-L57** [Javadoc] → `public BlockRenderLayer getRenderLayer()`
  > Which pass this block is drawn in.
  >
  > <p>The default, {@code SOLID}, ignores alpha entirely - every texel is drawn opaque. That is
  > why a stonecutter's saw came out as a solid white slab: the blade is a flat plane whose
  > texture is mostly transparent, and drawn solid it becomes a rectangle. The same applies to the
  > grindstone's wheel, the composter's interior and the bell.
  >
  > <p>{@code CUTOUT} discards transparent texels outright, which is the right choice for textures
  > that are either fully opaque or fully clear. Translucent blending would also work but costs a
  > sorted pass and is for things like stained glass, which none of these are.
  >
  > <p>Deliberately not {@code CUTOUT_MIPPED}. Mipmapping averages neighbouring texels as it builds
  > each smaller level, so an opaque texel next to a transparent one becomes semi-transparent - and
  > a thin seam appears along every edge where the two meet. That showed up as faint outlines all
  > over the inside of a composter. Unmipped, the alpha stays binary and the seams cannot form; the
  > cost is slightly noisier texture sampling at distance, which is the better trade here.
  >
  > <p>This is safe to read here, unlike the constructor-time questions on the subclasses: nothing
  > asks for a render layer until the block is actually being drawn.

### `BlockWorkstationFacing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/BlockWorkstationFacing.java`

- **L30-L30** [Javadoc] → `public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta,`
  > Placed facing the player, as every directional workstation does in 1.14.
- **L38-L41** [Javadoc] → `public IBlockState getStateFromMeta(int meta)`
  > Horizontal index rather than the full one: these only ever face sideways, so four values are
  > enough and there is no vertical case to guard against.

### `CenterSupport`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/CenterSupport.java`

- **L23-L23** [Javadoc] → `public static boolean byShape(IBlockAccess world, BlockPos at, EnumFacing face)`
  > @return true if the block at {@code at} holds up the middle of its {@code face} by its shape alone

### `Compostables`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/Compostables.java`

- **L23-L23** [Javadoc] → `private static final int ANY_META`
  > Any item, regardless of metadata.
- **L82-L88** [Javadoc] → `private static final List<OreEntry> ORE_ENTRIES`
  > Ore dictionary entries added by configuration, checked when an item is not in the table above.
  >
  > <p>Kept separate rather than expanded into the table because ore dictionary membership is not
  > fixed at load: mods register entries throughout startup, and a few do so lazily. Matching
  > against the dictionary when asked means a late registration still counts.
- **L96-L103** [Javadoc] → `public static void loadExtras()`
  > Reads the configured extras. Safe to call repeatedly; re-reads on a config change.
  >
  > <p>This is how other mods' plants get in without being named. An entry like
  > {@code oredict:treeLeaves=0.3} covers every mod that registers its leaves properly - Dynamic
  > Trees, Better Nether and Rustic all do - which is far more robust than a list of item ids that
  > would need extending for each new mod and would break when one renames something.
- **L141-L141** [Javadoc] → `private static boolean addConfigured(String spec, float chance)`
  > @return true if the item exists and was added.
- **L169-L169** [Javadoc] → `private static float oreChanceFor(ItemStack stack)`
  > @return the configured chance for any ore dictionary name this stack belongs to.
- **L198-L201** [Javadoc] → `public static void register(float chance, Item item)`
  > Adds one of this mod's own 1.14 items to the table, at 1.14's chance - for content registered
  > after this class has loaded, such as sweet berries and the flora package's flowers.
- **L220-L220** [Javadoc] → `private static long key(Item item, int meta)`
  > Item and metadata packed into one value, so both can be looked up at once.
- **L225-L230** [Javadoc] → `public static float chanceFor(ItemStack stack)`
  > @return the chance this stack raises the composter's level, or 0 if it cannot be composted
  >
  > <p>An exact metadata match wins over a wildcard, so a specific variant can be given its own
  > chance while the rest of the block keeps a general one.
- **L240-L240** [Javadoc] → `public static java.util.List<String> probe(String[] args)`
  > {@code /backporttweaks composter <item>}: the item's chance.

### `ContainerCartographyTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerCartographyTable.java`

- **L27-L27** [Javadoc] → `private static final int SCALE_UP`
  > Paper widens a map by one zoom step, as the crafting recipe does.
- **L30-L30** [Javadoc] → `private static final int MAX_SCALE`
  > Vanilla's widest map. Zooming past it does nothing but spend a map id.
- **L96-L100** [Javadoc] → `public static boolean isMap(ItemStack stack)`
  > @return true for any map item holding a map: 1.12.2's filled map, or another mod's {@link ItemMap} - Game Drops
  > Backport's sixteen explorer maps ({@code retrofuturegamedrops:abandoned_camp_map} and the rest) are, as 26.3's are
  > {@code MapItem}s. 26.3's table takes any item with a {@code map_id}, and copies and locks it as it is.
- **L105-L108** [Javadoc] → `public static boolean isExtendable(ItemStack stack)`
  > @return true if paper can zoom the map out: 26.3's {@code #extendable_maps}, which is the filled map alone.
  > Explorer maps "can no longer be zoomed out, neither in a crafting table nor in a cartography table" (26.3).
- **L113-L119** [Javadoc] → `private static ItemStack copyOf(ItemStack map)`
  > @return two of the map - the one that went in, and its copy
  >
  > <p>Copies share a map id, which is what makes them keep updating together; that is the point of
  > copying one rather than drawing a new map beside it. Both come out of the result slot at once,
  > as 1.14 does it, because there is nowhere to leave the original behind.
- **L126-L132** [Javadoc] → `private static ItemStack zoomedOut(ItemStack map)`
  > @return the map marked to be widened a step
  >
  > <p>The tag is only a request. Vanilla reads it in {@code ItemMap.onCreated} and does the actual
  > work of allocating the wider map, which is why the result slot has to call that when the item
  > is taken rather than doing the scaling here.
- **L145-L155** [Javadoc] → `private boolean canZoom(ItemStack map)`
  > @return true unless the map is already at the widest scale the game has
  >
  > <p>Without this, paper on a fully zoomed map would still produce something: vanilla clamps the
  > scale but allocates a fresh map id anyway, so the player would pay a paper for a map that looks
  > identical and no longer matches the copies of it they already had.
  >
  > <p>The client may not have the map's data yet and will let it through; the server recomputes
  > the same slot and its answer replaces this one, so the worst case is a result that appears for
  > a moment and then does not.
- **L237-L237** [Javadoc] → `private static class ModifierSlot extends Slot`
  > Empty maps to copy onto, paper to widen with, or a glass pane to lock behind.
- **L251-L251** [Javadoc] → `private class ResultSlot extends Slot`
  > Taking the result consumes the inputs, and lets vanilla finish a zoom.

### `ContainerFletchingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerFletchingTable.java`

- **L26-L26** [Javadoc] → `public static final int BUTTON_TAB`
  > Button id of the first tab; the saw's choices are numbered from 0 and never get this far.
- **L32-L32** [Javadoc] → `public static final int ARROW_SLOT_X`
  > Where the arrow slots are on screen: tip, shaft and feather in a row on the saw's input line, then the result.
- **L53-L53** [Javadoc] → `private int tabs`
  > Bit 0: the Saw tab is on; bit 1: the Arrows tab.
- **L76-L76** [Javadoc] → `public Slot arrowSlot(int which)`
  > @return the tip, shaft or feather slot ({@link FletchingArrowRecipes#TIP} and so on)
- **L81-L81** [Javadoc] → `public int arrowResultIndex()`
  > @return the Arrows tab's result slot's index in this container
- **L90-L90** [Javadoc] → `public boolean hasTab(int tab)`
  > @return true if this tab is on in the server's config
- **L248-L248** [Javadoc] → `private class ArrowSlot extends Slot`
  > Tip, shaft or feather. Takes anything, as a crafting grid does; only the Arrows tab shows them.
- **L267-L267** [Javadoc] → `private class ArrowResultSlot extends Slot`
  > Taking the arrows uses up one craft's inputs and makes the next, so holding the mouse or shift-click goes on.

### `ContainerFurnaceVariant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerFurnaceVariant.java`

- **L28-L28** [Javadoc] → `public FurnaceKind kind()`
  > @return which of the two furnaces this screen is (the recipe books tell their screens apart by it)

### `ContainerGrindstone`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerGrindstone.java`

- **L33-L33** [Javadoc] → `private final IInventory inputs`
  > The two inputs. Recomputing on change is what keeps the result slot honest.
- **L74-L80** [Javadoc] → `private void updateResult()`
  > Works out what the two inputs produce, if anything.
  >
  > <p>Follows 1.14 step for step, including its refusals: stacks of more than one are rejected
  > outright, as are two items that are not the same thing, and a lone plain item with nothing to
  > strip produces nothing rather than a pointless copy of itself.
- **L140-L140** [Javadoc] → `private static boolean isPlain(ItemStack stack)`
  > @return true if the stack is a damageable item carrying nothing worth removing.
- **L147-L152** [Javadoc] → `private static ItemStack mergeEnchantments(ItemStack first, ItemStack second)`
  > @return a copy of the first stack carrying the second's non-cursed enchantments as well
  >
  > <p>Only used to work out what is being destroyed, so the experience can be paid for both
  > items - the enchantments are stripped from the result immediately afterwards.
- **L172-L174** [Javadoc] → `private static ItemStack strip(ItemStack stack, int damage, int count)`
  > @return the stack with its enchantments removed, curses excepted
- **L228-L233** [Javadoc] → `private int experienceFor()`
  > @return experience owed for what was destroyed
  >
  > <p>Each non-cursed enchantment is worth what it would cost to apply at that level, halved and
  > randomised. Curses pay nothing, since they are not being removed.
- **L265-L265** [Javadoc] → `public void onContainerClosed(EntityPlayer player)`
  > Inputs go back to the player rather than being lost when the screen closes.
- **L320-L320** [Javadoc] → `private static class InputSlot extends Slot`
  > Only things that can actually be ground down.
- **L335-L335** [Javadoc] → `private class ResultSlot extends Slot`
  > Taking the result consumes both inputs and pays out the experience.

### `ContainerLectern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerLectern.java`

- **L16-L16** [Javadoc] → `public static final int BUTTON_GOTO_PAGE`
  > Buttons at or above this are a jump straight to page {@code id - BUTTON_GOTO_PAGE}.
- **L55-L63** [Javadoc] → `private void turnTo(int wanted)`
  > Turns to a page, on whichever side is asking.
  >
  > <p>The client moves without waiting and without checking: a page it has just added by typing
  > exists on screen before the server has been told about it, so clamping against the server's
  > idea of how long the book is would refuse to turn to it. The screen knows the real length and
  > will not offer a page that is not there; the server clamps for real, and its answer arrives as
  > a window property a moment later.
- **L75-L92** [Javadoc] → `private boolean takeBook(EntityPlayer player)`
  > Hands the book to whoever asked, and empties the stand.
  >
  > <p>Refused in adventure mode, where a lectern is scenery someone placed on purpose - the same
  > check that stops blocks being broken.
  >
  > <h2>Server only, unlike the page buttons</h2>
  > The screen applies button presses locally before sending them, so a page turns under the cursor
  > instead of after a round trip. That is safe for a page and disastrous for this: taking the book
  > closes the window, and closing it client-side tore down the window <em>before</em> the press was
  > sent - so the server rejected the message as belonging to a window that was no longer open, and
  > never took anything.
  >
  > <p>The result looked like the book had been taken, because the client had emptied its own copy
  > of the lectern and handed itself the book. The server disagreed and, having done nothing, had
  > nothing to correct it with: the stand still held a book that the client believed was in its
  > hand, and could neither be read nor replaced.
- **L150-L150** [Javadoc] → `public net.minecraft.util.math.BlockPos getLecternPos()`
  > Which lectern this is, so an edit can name the block it belongs to.

### `ContainerLoom`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerLoom.java`

- **L32-L32** [Javadoc] → `private static final int PLAYER_START`
  > Where the player's own inventory starts. The four slots above come first.
- **L35-L35** [Javadoc] → `private static final int PROPERTY_SELECTED`
  > Window property id for the chosen design. Numbering is per-container, so 0 is free.
- **L49-L49** [Javadoc] → `private Runnable listener`
  > Lets the screen rebuild its preview when anything changes. Client only.
- **L61-L64** [Javadoc] → `private final IInventory result`
  > The result, kept apart from the inputs so that writing to it cannot re-enter
  > {@link #onCraftMatrixChanged}. It is worked out rather than stored, and never saved anywhere.
- **L148-L154** [Javadoc] → `public void onCraftMatrixChanged(IInventory inventory)`
  > Works out what the loom can produce now, and forgets the choice when it no longer can.
  >
  > <p>A pattern item overrides whatever was chosen from the list, which is what makes dropping one
  > in switch the display straight to its design without a click. A banner already carrying six
  > patterns takes no more, and clears the choice instead.
- **L179-L185** [Javadoc] → `public boolean enchantItem(EntityPlayer player, int id)`
  > Handles a click on one of the designs.
  >
  > <p>Named for enchanting because that is what vanilla built the channel for; it carries any
  > container's button presses. Only the designs in the list are accepted here, so a client cannot
  > ask for one of the four that need a pattern item without holding one.
- **L198-L198** [Javadoc] → `private void updateResult()`
  > Builds the patterned banner, leaving the result slot empty while anything is missing.
- **L238-L238** [Javadoc] → `private static boolean isFull(ItemStack banner)`
  > @return true if this banner already carries as many patterns as one can hold
- **L344-L350** [Javadoc] → `private class ResultSlot extends Slot`
  > Taking the banner spends the banner and the dye, and nothing else.
  >
  > <p>The pattern item stays where it is, which is what lets one design be applied to a whole
  > chest of banners. Emptying either of the other two clears the choice, so the loom does not go
  > on offering a design it can no longer produce.

### `ContainerSmithingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerSmithingTable.java`

- **L72-L72** [Javadoc] → `public static ItemStack upgrade(ItemStack base, ItemStack addition)`
  > @return what these two inputs make, or empty
- **L163-L163** [Javadoc] → `private boolean acceptedAsAddition(ItemStack stack)`
  > True if the item in the first slot would take this as its addition.
- **L168-L168** [Javadoc] → `private class ResultSlot extends Slot`
  > Taking the result uses up one of each input, with 1.16's hammering sound.

### `ContainerStonecutter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ContainerStonecutter.java`

- **L27-L27** [Javadoc] → `private static final int PROPERTY_SELECTED`
  > Window property id for the chosen entry. Numbering is per-container, so 0 is free.
- **L30-L30** [Javadoc] → `private static final int NONE`
  > Nothing chosen. Held as a short over the wire, so a negative value is fine.
- **L55-L55** [Javadoc] → `private ItemStack lastInput`
  > What the list was last built for, so it is only rebuilt when the input actually changes.
- **L58-L58** [Javadoc] → `private long lastCut`
  > The tick the saw was last heard, so a bulk cut does not play sixty-four of them at once.
- **L61-L61** [Javadoc] → `private Runnable listener`
  > Lets the screen reset its scroll position when the input changes. Client only.
- **L64-L64** [Javadoc] → `protected final int playerEnd`
  > One past the last player inventory slot; slots a subclass adds come after.
- **L91-L91** [Javadoc] → `protected boolean sawActive()`
  > @return false while another tab of the fletching table is showing: the saw's slots are put away
- **L96-L96** [Javadoc] → `protected void returnSawInput(EntityPlayer player)`
  > Gives the saw's input back to the player, as closing the screen does. Server side.
- **L153-L158** [Javadoc] → `public boolean enchantItem(EntityPlayer player, int id)`
  > Handles a click on one of the shapes.
  >
  > <p>Named for enchanting because that is what vanilla built the channel for; it carries any
  > container's button presses.
- **L212-L212** [Javadoc] → `public boolean canMergeSlot(ItemStack stack, Slot slot)`
  > Nothing may be merged into the shape list by double-clicking, as 1.14 also refuses.
- **L286-L286** [Javadoc] → `private class InputSlot extends Slot`
  > Only blocks the saw has something to do with.
- **L306-L311** [Javadoc] → `private class ResultSlot extends Slot`
  > Taking a result consumes one block and immediately cuts the next.
  >
  > <p>Refilling the slot rather than clearing it is what lets a whole stack be cut by holding the
  > mouse down, and is 1.14's behaviour.

### `CookingBooks`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/CookingBooks.java`

- **L24-L24** [Javadoc] → `public static void init()`
  > From init, once the blocks exist. Both sides.
- **L52-L52** [Javadoc] → `private static Map<ItemStack, ItemStack> furnaceRecipesFor(FurnaceKind kind)`
  > The furnace recipes whose input the block takes (what its input slot accepts), then scripts' added ones.
- **L74-L74** [Javadoc] → `public static java.util.List<String> probe(FurnaceKind kind, String[] args)`
  > {@code /backporttweaks smoker [item]} (or {@code blastfurnace}): what one item makes, or every recipe.

### `CropSounds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/CropSounds.java`

- **L32-L32** [Javadoc] → `private static final Map<Block, SoundType> CHANGED`
  > Blocks given a new sound type, to the type they were given.
- **L38-L38** [Javadoc] → `public static void apply()`
  > Called from postInit, once every mod's crops are registered.
- **L92-L92** [Javadoc] → `public static boolean hasCropSound(Block block)`
  > @return true if this block was given one of the crop sound types
- **L97-L103** [Javadoc] → `public static void onPlace(BlockEvent.PlaceEvent event)`
  > Plays the planting sound when a player plants seeds.
  >
  > <p>A block item already plays its block's place sound, so only seeds and the like - items that
  > place a crop without being its block item - are given one here. Played to everyone nearby,
  > the planter included, since nothing on the planter's side played it already.
- **L123-L126** [Javadoc] → `public static void playVillagerPlant(World world, BlockPos pos)`
  > Plays a crop's planting sound as a villager plants it, at full volume and pitch as 1.14's
  > farmers do.

### `CutterKind`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/CutterKind.java`

- **L63-L63** [Javadoc] → `abstract boolean derive()`
  > Whether to work the list out from the crafting recipes already in the game.
- **L66-L66** [Javadoc] → `abstract String[] extras()`
  > Cuts to add on top of whatever was worked out.
- **L69-L69** [Javadoc] → `abstract String[] blocked()`
  > Blocks this saw will not accept, whatever the rules decided.
- **L72-L72** [Javadoc] → `abstract TweakList<TweakRecipe> tweaks()`
  > Scripts' changes to this saw's cuts, kept by Backport Core.

### `FletchingArrowRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/FletchingArrowRecipes.java`

- **L40-L40** [Javadoc] → `public static final int TIPPED_PER_POTION`
  > Arrows a drinkable or splash potion tips.
- **L42-L42** [Javadoc] → `public static final int TIPPED_PER_LINGERING`
  > Arrows a lingering potion tips, as vanilla's crafting recipe.
- **L50-L50** [Javadoc] → `private static final TweakArrowRecipe TIPPED_RULE`
  > The tipped arrow rule as removes see it.
- **L59-L59** [Javadoc] → `public static final class Match`
  > What one craft takes and makes.
- **L74-L74** [Javadoc] → `public static synchronized void invalidate()`
  > Thrown away on world start, with the saws' lists.
- **L83-L83** [Javadoc] → `public static synchronized Match match(ItemStack tip, ItemStack shaft, ItemStack feather)`
  > @return the recipe these three stacks make, or null
- **L115-L115** [Javadoc] → `public static synchronized List<TweakArrowRecipe> recipes()`
  > @return the recipes in the table besides tipped arrows, scripts' additions first
- **L123-L123** [Javadoc] → `public static synchronized boolean tipsArrows()`
  > @return true if the table tips arrows
- **L129-L134** [Javadoc] → `public static int tippedCount(ItemStack potion)`
  > @return how many arrows this potion tips, or 0 if it is not a potion the table takes
  >
  > <p>Mundane, thick and awkward potions would make arrows that do nothing, so they are refused. Water is kept:
  > vanilla's lingering recipe makes Arrows of Splashing from it.
- **L151-L151** [Javadoc] → `public static ItemStack tipped(ItemStack potion, int count)`
  > As vanilla's tipped arrow recipe: the potion type, plus any effects of its own.
- **L164-L164** [Javadoc] → `public static ItemStack leftover(ItemStack tip)`
  > @return what is left of a used tip: a glass bottle for a drinkable or splash potion, as drinking leaves
- **L176-L180** [Javadoc] → `public static synchronized int slotFor(ItemStack stack)`
  > Which of the three slots shift-clicking this stack goes to.
  >
  > @return {@link #TIP}, {@link #SHAFT} or {@link #FEATHER}, or -1 when no recipe takes it
- **L275-L275** [Javadoc] → `private static Ingredient anyOf(Item item, String ore)`
  > An item, or anything the ore dictionary lists under the name.
- **L289-L301** [Javadoc] → `public static TweakArrowRecipe read(IRecipe recipe, float yield)`
  > Reads one crafting recipe making a modded arrow, in one of the two arrow shapes.
  >
  > <ul>
  >   <li>Three single ingredients: in a 1x3 column they are tip, shaft and feather from the top, as vanilla's
  >       arrow; otherwise the one taking a feather is the feather and the one taking a stick the shaft.</li>
  >   <li>Arrows plus one other item, any number of each: the item is the tip, the arrows the shaft. It never makes
  >       more arrows than go in, and takes half the item, rounded up; the yield setting does not apply.</li>
  > </ul>
  >
  > <p>Any other recipe with an arrow in it is skipped, so no shape can turn arrows into more arrows. Public for
  > the self-test.
- **L397-L397** [Javadoc] → `public static TweakArrowRecipe parseLine(String line)`
  > {@code tip+shaft*n+feather=output*n}; {@code -} for no feather; items as {@code modid:name[:meta]} or {@code ore:name}.
- **L485-L485** [Javadoc] → `public static List<String> probe(String[] args)`
  > {@code /backporttweaks fletchingarrows}: every recipe, or those whose tip, shaft or feather takes an item.

### `FurnaceKind`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/FurnaceKind.java`

- **L14-L14** [Javadoc] → `SMOKER`
  > Cooks food, and nothing else.
- **L27-L27** [Javadoc] → `BLAST_FURNACE`
  > Smelts ores and metals, and nothing else.
- **L48-L48** [Javadoc] → `public static final int COOK_TIME`
  > Ticks to cook one item. Half a furnace's 200, which is the point of these blocks.
- **L51-L51** [Javadoc] → `public boolean accepts(ItemStack stack)`
  > @return true if this furnace will take the item.
- **L56-L59** [Javadoc] → `public ItemStack result(ItemStack stack)`
  > @return what this furnace makes of the item, or empty if it will not take it: a script's recipe for it,
  > otherwise its furnace result if the rule above takes it and no script removed it. Not a copy.
- **L68-L68** [Javadoc] → `abstract boolean takesByRule(ItemStack stack)`
  > The rule this kind takes items by, before scripts.
- **L71-L71** [Javadoc] → `public abstract TweakList<TweakRecipe> tweaks()`
  > Scripts' changes to this kind's recipes.
- **L74-L79** [Javadoc] → `static ItemStack smeltResultOf(ItemStack stack)`
  > @return what the item smelts into, or empty if it does not smelt at all.
  >
  > <p>Asking the recipe list rather than keeping our own means anything a mod adds a furnace
  > recipe for is considered on the same terms as vanilla's.
- **L84-L89** [Javadoc] → `static boolean hasOrePrefix(ItemStack stack, String prefix)`
  > @return true if any of the item's ore dictionary names starts with the given prefix.
  >
  > <p>Prefix rather than exact match because the dictionary names by category - {@code oreIron},
  > {@code ingotCopper} - so the prefix is the category and the rest is the material.

### `MapLocking`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/MapLocking.java`

- **L12-L12** [Javadoc] → `public static final int LOCKED_DIMENSION`
  > "LOCK". A dimension id no world has, so nothing is ever drawn onto a locked map.
- **L15-L15** [Javadoc] → `public static final String LOCKED_TAG`
  > On the stack too, so the client can say "Locked" - the dimension is never sent to it.
- **L18-L18** [Javadoc] → `static final String LOCK_REQUEST`
  > Asks the result slot to lock the map when it is taken, as the zoom tag asks vanilla to zoom.
- **L24-L24** [Javadoc] → `public static boolean isLocked(ItemStack stack, @Nullable MapData data)`
  > @return true if this map is locked, judged from its data where that is available
- **L32-L32** [Javadoc] → `static ItemStack lockRequest(ItemStack map)`
  > @return the map marked to be locked once it is taken out of the table
- **L44-L48** [Javadoc] → `static void complete(ItemStack stack, World world)`
  > Turns a lock request into a locked map: a new map id holding a snapshot of the old one.
  >
  > <p>Server side only. The client keeps the request until the server's copy of the stack arrives.

### `ModBlocks`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ModBlocks.java`

- **L30-L30** [Javadoc] → `private static final AxisAlignedBB LECTERN_SHAPE`
  > Outlines for the blocks that are not full cubes, in sixteenths as the models are.
- **L97-L102** [Javadoc] → `public static void registerItems(RegistryEvent.Register<Item> event)`
  > Registers the item form of each block.
  >
  > <p>Driven off the list built during block registration rather than repeating the names, so the
  > two can never drift apart - a block added above cannot be forgotten here.

### `ModSounds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ModSounds.java`

- **L14-L14** [Javadoc] → `public static SoundEvent bellUse`
  > The ring, which alternates between two samples exactly as 1.14 does.
- **L17-L17** [Javadoc] → `public static SoundEvent bellResonate`
  > The lingering tone that follows, and which the highlight lands on.
- **L20-L20** [Javadoc] → `public static SoundEvent raidHorn`
  > The horn each raid wave arrives to, heard from up to 64 blocks.
- **L23-L23** [Javadoc] → `public static SoundEvent badOmen`
  > Current Java's chimes for gaining Bad Omen and Raid Omen.
- **L40-L40** [Javadoc] → `public static SoundEvent composterFill`
  > 1.14's composter: an item that does not raise the level, one that does, emptying, and done composting.
- **L45-L45** [Javadoc] → `public static SoundEvent barrelOpen`
  > 1.14's barrel lid.
- **L48-L48** [Javadoc] → `public static SoundEvent lanternBreak`
  > 1.14's {@code SoundType.LANTERN}.
- **L55-L58** [Javadoc] → `public static final net.minecraft.block.SoundType LANTERN`
  > 1.14's lantern sound type. Blocks are made before sounds are registered, so it asks for its sounds when they
  > are played, with 1.12.2's metal ones until then.
- **L88-L88** [Javadoc] → `public static SoundEvent blastFurnaceCrackle`
  > 1.14's lit blast furnace and smoker, now and then.
- **L94-L94** [Javadoc] → `public static SoundEvent[] crossbowQuickCharge`
  > The start of a load with Quick Charge I, II and III, in place of {@link #crossbowLoadingStart}.
- **L98-L98** [Javadoc] → `public static SoundEvent grindstoneUse`
  > The grinding noise, one of three samples chosen at random.
- **L101-L101** [Javadoc] → `public static SoundEvent cartographyTableUse`
  > Pen on parchment, played when a map is copied or widened. Also three samples.
- **L104-L108** [Javadoc] → `public static SoundEvent stonecutterUse`
  > The saw. Two samples, each also at a lower pitch, which is how 1.14 gets four sounds out of
  > two files - worth keeping, since this is the one that plays over and over while cutting a
  > stack.
- **L111-L111** [Javadoc] → `public static SoundEvent loomSelectPattern`
  > The clack of a design being chosen at a loom. One of five samples.
- **L114-L114** [Javadoc] → `public static SoundEvent loomTakeResult`
  > The shuttle, played when the patterned banner is taken.
- **L117-L117** [Javadoc] → `public static SoundEvent bookPut`
  > A book being set down on a lectern. 1.12.2 has no book sounds at all.
- **L120-L120** [Javadoc] → `public static SoundEvent bookPageTurn`
  > A page turning, heard by everyone near the lectern rather than only the reader.
- **L123-L123** [Javadoc] → `public static SoundEvent smithingTableUse`
  > The hammering at a smithing table as gear is upgraded. 1.16's own three samples.
- **L126-L126** [Javadoc] → `public static SoundEvent cropPlant`
  > Seeds going into farmland. 1.12.2 plants in silence.
- **L129-L129** [Javadoc] → `public static SoundEvent cropBreak`
  > A crop being broken or harvested, in place of 1.12.2's grass.
- **L132-L132** [Javadoc] → `public static SoundEvent netherWartPlant`
  > Nether wart going into soul sand.
- **L135-L135** [Javadoc] → `public static SoundEvent netherWartBreak`
  > Nether wart being broken, the planting samples pitched down.
- **L141-L144** [Javadoc] → `public static final java.util.Map<String, SoundEvent> WORK`
  > 1.14's {@code entity.villager.work_*}: the sound each profession makes at its workstation, by
  > 1.14's profession name.
- **L147-L147** [Javadoc] → `private static final String[] WORKERS`
  > 1.14's professions that have a work sound.

### `ModStats`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/ModStats.java`

- **L36-L36** [Javadoc] → `public static void register()`
  > From preInit, before any player's statistics are read.
- **L52-L52** [Javadoc] → `private static StatBase stat(String name)`
  > Saved as {@code stat.retrofuturevillageandpillage.<1.14's name>}; shown with current Java's own translation.
- **L69-L69** [Javadoc] → `public static StatBase forContainer(Container container)`
  > @return the statistic opening this screen counts toward, or null

### `Names`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/Names.java`

- **L11-L16** [Javadoc] → `public static String translateOr(String key, String fallback)`
  > @return the translation for a key, or the given fallback if there is none
  >
  > <p>{@code translateToLocal} hands back the key unchanged when it cannot resolve it, which is
  > what makes the failure detectable at all.
- **L22-L27** [Javadoc] → `public static String titleCase(ResourceLocation registryName)`
  > @return a display name built from a registry name, so {@code cartography_table} reads as
  > "Cartography Table"
  >
  > <p>Derived rather than listed, so a block added later cannot end up without one.

### `StonecutterRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/StonecutterRecipes.java`

- **L38-L38** [Javadoc] → `private static final int ANY_META`
  > Matches any metadata, for ore dictionary entries that did not name one.
- **L41-L41** [Javadoc] → `private static final int MAX_BLOCK_YIELD`
  > A whole-block recipe producing more than this per input is treated as a mistake.
- **L52-L52** [Javadoc] → `private int tweaksBuiltAt`
  > The scripts' change count ({@link CutterKind#tweaks()}) the table was built at.
- **L59-L59** [Javadoc] → `public static synchronized StonecutterRecipes of(CutterKind kind)`
  > @return the table for one of the saws, built on first use.
- **L71-L76** [Javadoc] → `public static synchronized void invalidate()`
  > Throws the table away so it is rebuilt on next use.
  >
  > <p>Called when a world starts, because the recipe registry a client sees is the server's, sent
  > during login - a table built against the previous server's recipes would be wrong.
- **L90-L96** [Javadoc] → `public List<ItemStack> resultsFor(ItemStack input)`
  > @return everything the given stack can be cut into, in a fixed order
  >
  > <p>Order matters more than it looks: the screen sends back which entry was clicked as an index,
  > so the client and the server have to agree on what is at each position. Sorting by registry name
  > guarantees that even if the two walked the recipe registry differently.
- **L115-L115** [Javadoc] → `public List<ItemStack[]> all()`
  > @return every cut as {input, output}, for JEI; an input listed for any metadata comes out as metadata 0
- **L195-L201** [Javadoc] → `private void deriveFromCrafting(Map<Long, Set<StackKey>> out)`
  > Reads every crafting recipe and keeps the ones that describe cutting a stone block to shape.
  >
  > <p>A recipe qualifies when every one of its ingredient slots accepts the same item - which is
  > what "made entirely out of one block" looks like once a recipe is reduced to its ingredients,
  > whether it was written as a shape or a shapeless pile.
- **L223-L235** [Javadoc] → `private static void chainOneForOne(Map<Long, Set<StackKey>> out)`
  > Lets a block be cut straight into whatever its one-for-one cuts can be cut into.
  >
  > <p>1.14's stonecutter takes stone to stone brick slabs and andesite to polished andesite
  > stairs in one step, although no crafting recipe does: crafting goes stone, stone bricks, slab.
  > Reading the recipes alone only finds the second half of that, so this joins the two halves.
  >
  > <p>Only through one-for-one cuts, but as deep as they go: 1.16's blackstone cuts straight to
  > polished blackstone brick slabs, two one-for-one crafts away. A block that cuts into one of
  > something passes on exactly what that something is worth, so nothing comes out of thin air;
  > a cut that yields more than one is left unchained, so a saw that splits a block into four
  > cannot also be read as splitting it into four slabs' worth of pieces each.
- **L275-L275** [Javadoc] → `private static final String[] FAMILY`
  > The mods whose blocks {@link #VANILLA_CUTS} names with {@code *}, in the order they are looked for.
- **L280-L284** [Javadoc] → `private static final List<String> VANILLA_CUTS`
  > Vanilla's stonecutting recipes that reading crafting recipes cannot reach, for the blocks the
  > backports add (named by vanilla's paths, which they keep). Chiseled blocks craft from slabs, and
  > copper is metal, not rock. {@code *} is whichever backport has the block.
- **L323-L327** [Javadoc] → `private static void addVanillaCuts(Map<Long, Set<StackKey>> out)`
  > Adds {@link #VANILLA_CUTS} for whichever of their blocks are installed. Each replaces any other
  > count of the same result worked out from crafting (four copper blocks craft four grates, but
  > vanilla cuts four grates from one).
- **L352-L352** [Javadoc] → `private static String resolve(String spec)`
  > @return the spec with a {@code *} namespace swapped for the first mod that has the item
- **L368-L368** [Javadoc] → `private static List<ItemStack> resolveAll(String spec)`
  > @return every installed item the input spec names: with {@code *}, each mod's that has it
- **L386-L386** [Javadoc] → `public static List<String> vanillaCutSpecs()`
  > @return the cuts added for vanilla's sake, unresolved; for the self-test
- **L391-L391** [Javadoc] → `private boolean readRecipe(IRecipe recipe, Map<Long, Set<StackKey>> out)`
  > @return true if this recipe contributed anything.
- **L458-L463** [Javadoc] → `private static int yieldFor(Block product, int made, int from)`
  > @return how many of the product one input block cuts into, or 0 if this is not a shape recipe
  >
  > @param made how many the crafting recipe produced
  > @param from how many blocks it consumed
- **L487-L487** [Javadoc] → `private boolean isCuttable(ItemStack stack)`
  > @return true if this is a whole block of rock, and so something a saw could work on.
- **L512-L519** [Javadoc] → `private void addConfigured(Map<Long, Set<StackKey>> out)`
  > The extras from configuration, which is also where the shapes derivation cannot see live.
  >
  > <p>1.12.2 makes each chiseled block out of slabs, so the rule that inputs must be whole blocks -
  > the rule that stops the stonecutter halving the cost of everything made from slabs - excludes
  > them. They ship as configuration defaults rather than as code, since a pack that changes those
  > recipes should be able to change these to match.
- **L548-L551** [Javadoc] → `private void applyTweaks(Map<Long, Set<StackKey>> out)`
  > Scripts' changes ({@code mods.retrofuture.Stonecutter} and {@code mods.retrofuture.Fletching}, kept by Backport
  > Core): removes take cuts out of the derived and configured ones, then the added cuts go in.
- **L582-L582** [Javadoc] → `public static List<String> probe(CutterKind kind, String[] args)`
  > {@code /backporttweaks stonecutter <item>} (or {@code fletching}): what the item cuts into.
- **L596-L596** [Javadoc] → `private static ItemStack parseWithCount(String spec)`
  > Parses {@code modid:name[:meta]} with an optional trailing {@code *count}.
- **L660-L665** [Javadoc] → `private static final class StackKey`
  > A result, reduced to the three things that make it distinct.
  >
  > <p>{@link ItemStack} has no equality or hashing of its own, so it cannot be put in a set - and a
  > set is what is wanted here, since several crafting recipes often describe the same cut.

### `TileEntityBarrel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityBarrel.java`

- **L23-L23** [Javadoc] → `private int viewers`
  > How many players have the screen open, which drives the open state and its sounds.
- **L46-L46** [Javadoc] → `public int getInventoryStackLimit()`
  > Vanilla's chest holds a full stack per slot, and so does this.
- **L59-L65** [Javadoc] → `public net.minecraft.util.text.ITextComponent getDisplayName()`
  > The title shown on the screen.
  >
  > <p>Resolved here rather than left as a translation key for the client to handle, because in a
  > pack where this mod's language file is not loaded the key is what the player would read. A
  > name given with an anvil still wins, as it should.
- **L85-L90** [Javadoc] → `public void openInventory(EntityPlayer player)`
  > Tracks viewers so the lid can show open while anyone is looking inside.
  >
  > <p>Counted rather than treated as a flag because two players can have the same barrel open, and
  > the first to close it should not shut the lid on the other.
- **L131-L141** [Javadoc] → `public boolean shouldRefresh(net.minecraft.world.World world, net.minecraft.util.math.BlockPos pos, IBlockState oldState, IBlockState newState)`
  > Keeps this tile entity alive when only the open flag changes.
  >
  > <p>Opening the screen writes the open state into the block, and a block state change normally
  > throws the tile entity away and builds a new one. That is fatal here: the container checks
  > {@code world.getTileEntity(pos) == this} every tick, so the instant the old object was orphaned
  > the screen closed again - which is why the barrel opened and shut without ever being usable.
  >
  > <p>Refreshing only when the block itself changes means the lid can move without the contents
  > being rebuilt underneath it.

### `TileEntityBell`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityBell.java`

- **L22-L22** [Javadoc] → `public static final int SWING_TICKS`
  > Ticks a swing lasts before the bell settles, matching 1.14.
- **L25-L25** [Javadoc] → `public static final int EVENT_RING`
  > Block event id for "the bell was rung", paired with the struck side.
- **L28-L28** [Javadoc] → `private static final double RAIDER_HEARING`
  > 1.14's raider check: raiders this close when the bell rings set it resonating.
- **L31-L31** [Javadoc] → `private static final double RAIDER_REVEAL`
  > 1.14's reveal: raiders this close light up once the resonance has rung out.
- **L34-L34** [Javadoc] → `private static final int LISTEN_AT`
  > Ticks into the swing before 1.14 listens for raiders, and from then to the glow.
- **L38-L38** [Javadoc] → `private static final int GLOW_TICKS`
  > How long a revealed raider glows: three seconds.
- **L45-L45** [Javadoc] → `private List<EntityLivingBase> raidersAtRing`
  > The raiders in reach when the bell was rung, found once and reused for the whole swing.
- **L65-L70** [Javadoc] → `public boolean receiveClientEvent(int id, int param)`
  > Starts a swing, or restarts one already under way.
  >
  > <p>Restarting rather than ignoring the second ring is deliberate: striking a swinging bell
  > again should set it going afresh, not be swallowed.
- **L85-L91** [Javadoc] → `private void findRaiders()`
  > Notes who is in reach, as 1.14 does when the ring event arrives - on the server and on every
  > watching client alike, since the reveal is a glow on one and particles on the other.
  >
  > <p>Kept for three seconds and not looked for again in that time, so a bell struck repeatedly
  > is not searching a 96-block box every time.
- **L106-L106** [Javadoc] → `public boolean hasRaidersNearby()`
  > @return true if a raider was within hearing of this bell when it was last rung
- **L153-L153** [Javadoc] → `private void reveal()`
  > The glow on the server, and 1.14's trail of particles pointing at each raider on clients.
- **L196-L199** [Javadoc] → `public boolean shouldRefresh(net.minecraft.world.World world, net.minecraft.util.math.BlockPos pos, net.minecraft.block.state.IBlockState oldState, net.`
  > Keeps the tile entity across block state changes, so a bell does not lose its swing to an
  > unrelated update - the same guard the barrel and furnaces needed.
- **L207-L210** [Javadoc] → `public net.minecraft.util.math.AxisAlignedBB getRenderBoundingBox()`
  > The bell body is drawn beyond the block it sits in, so the renderer has to keep working when
  > the block itself is off screen.

### `TileEntityComposter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityComposter.java`

- **L19-L19** [Javadoc] → `public static final int SLOT_INPUT`
  > Where compostables go in.
- **L22-L22** [Javadoc] → `public static final int SLOT_OUTPUT`
  > Where bone meal comes out.
- **L54-L59** [Javadoc] → `public ItemStack getStackInSlot(int index)`
  > @return bone meal in the output slot when full, and nothing anywhere else.
  >
  > <p>The input slot always reads empty because nothing is ever stored there - an inserted item is
  > composted on the spot.
- **L65-L70** [Javadoc] → `public ItemStack decrStackSize(int index, int count)`
  > Taking the bone meal empties the composter.
  >
  > <p>The whole stack goes at once whatever is asked for, because there is only ever one item in
  > there and it is not divisible into a partial pull.
- **L86-L92** [Javadoc] → `public void setInventorySlotContents(int index, ItemStack stack)`
  > Composts whatever a hopper pushes in.
  >
  > <p>Nothing is stored: the item is applied to the fill level and dropped. That is what keeps the
  > two views consistent, since the slot has to read empty again immediately or a hopper would
  > believe the composter is backed up and stop feeding it.
- **L100-L100** [Javadoc] → `public boolean isItemValidForSlot(int index, ItemStack stack)`
  > 1.14's {@code InputContainer}: open while the level is below 7 (full and ready bins take nothing).
- **L160-L160** [Javadoc] → `public void clear()`
  > Nothing to clear - the fill level is the block's, not this object's.

### `TileEntityFurnaceVariant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityFurnaceVariant.java`

- **L21-L21** [Javadoc] → `private static final int BURN_TIME`
  > Field ids as vanilla numbers them, named so the loop reads as something.
- **L33-L33** [Javadoc] → `protected abstract String plainName()`
  > Shown on the screen, and the fallback when this mod's language file is not loaded.
- **L36-L36** [Javadoc] → `public int getCookTime(ItemStack stack)`
  > Half a furnace's time - the reason to build one.
- **L85-L85** [Javadoc] → `private boolean tryLight(ItemStack fuel)`
  > Burns a piece of fuel, but only if there is something worth burning it for.
- **L110-L110** [Javadoc] → `private boolean cook()`
  > Advances the cook, and finishes it when the time is up.
- **L129-L134** [Javadoc] → `private boolean canSmelt()`
  > @return true if the input has a recipe and the result will fit
  >
  > <p>Vanilla's is private, so this is the same test written out: a recipe exists, and the output
  > slot is either empty or already holds the same thing with room to spare.
- **L177-L177** [Javadoc] → `private void setLit(boolean lit)`
  > Writes the burn state onto the block, which is what vanilla swaps whole blocks to achieve.
- **L187-L192** [Javadoc] → `public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState)`
  > Keeps this tile entity alive when only the lit flag changes.
  >
  > <p>Without it, lighting the fire would discard the contents and the burn progress with them -
  > the same trap the barrel hit when its lid opened.
- **L221-L221** [Javadoc] → `public static class Smoker extends TileEntityFurnaceVariant`
  > Cooks food at double speed.
- **L234-L234** [Javadoc] → `public static class Blast extends TileEntityFurnaceVariant`
  > Smelts ores at double speed.

### `TileEntityLectern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/TileEntityLectern.java`

- **L26-L26** [Javadoc] → `public boolean hasBook()`
  > @return true if what is held is something with pages to turn
- **L40-L45** [Javadoc] → `public void setBook(ItemStack stack)`
  > Puts a book on the stand.
  >
  > <p>Does not touch the block state - {@link BlockLectern#tryPlaceBook} does that, because the
  > state has to change in the world whether or not a tile entity happens to be loaded.
- **L50-L56** [Javadoc] → `public void setBook(ItemStack stack, int openAt)`
  > As {@link #setBook(ItemStack)}, opened at a chosen page.
  >
  > <p>Used when a draft is written on: the text changed but the reader did not turn a page, and
  > snapping back to the first one after every keystroke would make it impossible to write on any
  > other.
- **L64-L64** [Javadoc] → `public ItemStack removeBook()`
  > @return the book that was on the stand, leaving it empty
- **L76-L81** [Javadoc] → `public void setPage(int wanted)`
  > Turns to a page, and tells the world about it.
  >
  > <p>The redstone pulse is the point: 1.14 has a lectern emit a brief signal on every page turn,
  > which is what makes a book on a lectern usable as a button that counts.
- **L97-L103** [Javadoc] → `public int comparatorLevel()`
  > @return what a comparator beside the lectern should read
  >
  > <p>1.14's formula: the first page reads 1, the last reads 15, and anything between is spread
  > across the range. A lectern with no book reads nothing at all, which is what distinguishes
  > "not started" from "empty".
- **L109-L109** [Javadoc] → `private static int pagesIn(ItemStack stack)`
  > @return how many pages the book has, or 0 if it is not a book
- **L160-L160** [Javadoc] → `public NBTTagCompound getUpdateTag()`
  > Everything here is worth sending, so the update tag is just the save.
- **L176-L180** [Javadoc] → `public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState)`
  > Keeps the tile entity when only the block state changed - and here it changes constantly, since
  > placing a book, taking it, and every page turn all rewrite the state. Without this the book
  > would be destroyed by the act of turning a page.
- **L186-L186** [Javadoc] → `public net.minecraft.util.math.AxisAlignedBB getRenderBoundingBox()`
  > The book lies just above the block, so the renderer has to survive the block being culled.
- **L192-L192** [Javadoc] → `public boolean isUsableBy(EntityPlayer player)`
  > Whoever is reading has to still be there, and still be near enough.

### `VanillaRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/block/VanillaRecipes.java`

- **L17-L17** [Javadoc] → `private static final ResourceLocation BANNER_ADD_PATTERN`
  > Vanilla's own name for it - registered without an underscore, unlike most of them.

### `BlockBuildingSlab`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BlockBuildingSlab.java`

- **L19-L19** [Javadoc] → `public boolean canHoldWater(net.minecraft.block.state.IBlockState state, net.minecraft.world.IBlockAccess world, net.minecraft.util.math.BlockPos pos)`
  > 1.14: a half slab holds water (a source only, Backport Core's rules); a double one is a full block.
- **L27-L27** [Javadoc] → `public enum Variant implements IStringSerializable`
  > The only variant there is.
- **L37-L37** [Javadoc] → `Block half`
  > The half slab every one of these drops and is picked as; set once both halves exist.
- **L102-L102** [Javadoc] → `public static final class Half extends BlockBuildingSlab`
  > The slab itself.
- **L115-L115** [Javadoc] → `public static final class Double extends BlockBuildingSlab`
  > Two slabs stacked into one block space.

### `BlockWoodSign`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BlockWoodSign.java`

- **L20-L20** [Javadoc] → `public static SignWood woodOf(net.minecraft.block.Block block)`
  > The {@link SignWood} of a sign block, or null if it is not one of these.
- **L31-L31** [Javadoc] → `public static final class Standing extends BlockStandingSign implements com.canoestudio.retrofuturecore.waterlog.Waterloggable`
  > On top of a block, rotated to any of sixteen directions.
- **L58-L58** [Javadoc] → `public static final class Wall extends BlockWallSign implements com.canoestudio.retrofuturecore.waterlog.Waterloggable`
  > On the side of a block.

### `BuildingContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BuildingContent.java`

- **L40-L40** [Javadoc] → `private static final String SIGN_GROUP`
  > Group names for the recipe book, matching 1.14's where it has one.
- **L43-L43** [Javadoc] → `private static final Map<String, Block> FULL`
  > The full blocks by name, so a row can be built from one.
- **L46-L46** [Javadoc] → `private static final Map<String, Map<BuildingTable.Shape, Block>> SHAPED`
  > Each row's blocks, by shape. Doubles are not here; see {@link #DOUBLES}.
- **L50-L50** [Javadoc] → `private static final Map<Block, Block> DOUBLES`
  > Half slab to its double, for the item that joins them.
- **L57-L57** [Javadoc] → `private static final List<Block> WITH_ITEMS`
  > Every block with an item of its own, in table order, for item registration and models.
- **L63-L63** [Javadoc] → `public static boolean enabled()`
  > @return true if this mod adds the building blocks in this game - fixed for the whole session
- **L72-L72** [Javadoc] → `static BlockWoodSign.Standing standingSign(SignWood wood)`
  > @return the standing sign of a wood; only call once blocks are registered and enabled
- **L81-L81** [Javadoc] → `static Item signItem(SignWood wood)`
  > @return the sign item of a wood, or air before items are registered
- **L87-L87** [Javadoc] → `public static List<Block> blocksWithItems()`
  > @return every block with an item, for the client's model registration
- **L92-L92** [Javadoc] → `public static List<Block> slabs()`
  > @return every slab block, half and double, for the client's state mapper
- **L114-L121** [Javadoc] → `public static List<String[]> futureMcPairs()`
  > Blocks this mod shares with Future MC under different names, as {ours, theirs}.
  >
  > <p>Future MC 0.2.21 registers all twelve of 1.14's new walls and the four smooth blocks under
  > the same names as this mod; those are paired by {@code FutureMc} directly. Its signs are named
  > {@code spruce_standing_sign} where 1.14 says {@code spruce_sign}. Its slabs and stairs have
  > models in its jar but never register, so there is nothing to pair them with.
- **L267-L273** [Javadoc] → `private static void registerOres()`
  > Ore dictionary names, following the conventions Forge set for vanilla's own entries.
  >
  > <p>The smooth blocks join the families they belong to - smooth sandstone is {@code sandstone}
  > to any recipe that asks for sandstone, as vanilla's three sandstones already are. The shapes get
  > the generic {@code slab}, {@code stair} and {@code wall} names packs use for "any one of these".
- **L301-L306** [Javadoc] → `public static void registerRecipes(RegistryEvent.Register<IRecipe> event)`
  > The crafting recipes, smelting, and the vanilla recipe changes.
  >
  > <p>Normal priority, so it runs before {@code FutureMc}'s lowest-priority pass that removes
  > recipes for hidden duplicates - which then sees these like any other mod's.
- **L370-L375** [Javadoc] → `private static void registerSmelting()`
  > 1.14's smelting additions: the four smooth blocks, and cracked stone bricks.
  >
  > <p>Each takes only the plain form of its source - 1.14 smelts sandstone into smooth sandstone,
  > not chiseled or cut sandstone - so the input is pinned to metadata 0.
- **L389-L400** [Javadoc] → `private static void changeVanillaRecipes(IForgeRegistry<IRecipe> registry)`
  > Narrows the vanilla recipes 1.14 split, so each new block's recipe is reachable.
  >
  > <h2>Edited in place</h2>
  > The ingredient list of a shaped recipe is a mutable list behind a final field, so each recipe
  > keeps its own name, its place in the registry and its recipe-book advancement, and only what
  > one of its slots accepts changes. Removing and re-registering them was tried first, and cost
  > vanilla's recipe-unlocking advancements, which name the recipes they unlock.
  >
  > <p>A recipe another mod has already replaced with something that is not a plain shaped recipe
  > is left alone and named in the log; the pack has its own idea about it.
- **L441-L444** [Javadoc] → `private static void narrow(IForgeRegistry<IRecipe> registry, String name, ItemStack accepts, Ingredient ingredient, List<String> changed)`
  > Replaces every slot of a vanilla shaped recipe that accepts {@code accepts} with
  > {@code ingredient}.

### `BuildingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/BuildingTable.java`

- **L11-L11** [Javadoc] → `public enum Shape`
  > The three shapes a material can be cut into.
- **L20-L20** [Javadoc] → `public enum MapTint`
  > What a full block looks like on the map; the four smooth blocks each match their source.
- **L25-L35** [Javadoc] → `public static final List<Full> FULL_BLOCKS`
  > The whole blocks 1.14 added that 1.12.2 lacks.
  >
  > <p>1.12.2 has all four as looks - the seamless double stone slab is smooth stone, and so on - but
  > only as the doubled form of a slab: no item, no recipe, and breaking one drops two slabs. 1.14
  > made each a block in its own right, crafted by smelting, and so are these.
  >
  > <p>None of these duplicates a 1.12.2 block. 1.12.2's "Smooth Sandstone" and "Smooth Red
  > Sandstone" are the blocks 1.14 renamed to cut sandstone, and are used as such below; this mod's
  > language file gives them their 1.14 names.
- **L43-L43** [Javadoc] → `public static final List<Row> ROWS`
  > The rows. Order is the creative menu's order.
- **L81-L81** [Javadoc] → `public static final class Full`
  > One of the smooth blocks: one texture on every face, smelted from a vanilla block.
- **L98-L98** [Javadoc] → `public static final class Row`
  > One material and the shapes 1.14 cuts it into.

### `SignWood`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/SignWood.java`

- **L14-L14** [Javadoc] → `public final String name`
  > The 1.14 name, so {@code spruce_sign} and {@code spruce_wall_sign}.
- **L17-L17** [Javadoc] → `public final int planksMeta`
  > Which {@code minecraft:planks} metadata the sign is crafted from.
- **L20-L20** [Javadoc] → `public final String planksTexture`
  > The planks texture, used for the block-breaking particles.
- **L23-L23** [Javadoc] → `public final ResourceLocation texture`
  > 1.14's sign texture for this wood, the same 64 by 32 layout as 1.12.2's.

### `TileEntityWoodSignRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/building/client/TileEntityWoodSignRenderer.java`

- **L99-L99** [Javadoc] → `private static float wallAngle(int meta)`
  > Vanilla's wall-sign angle for a facing's metadata: north 0, south 180, west 90, east -90.
- **L113-L119** [Javadoc] → `private static boolean inEditScreen(double x, double y, double z)`
  > @return true when the sign editing screen is drawing this sign
  >
  > <p>The screen always draws at this one fixed offset. A sign in the world behind the screen would
  > only be passed the same numbers with the camera at exactly those fractions of a block from it,
  > and even then the cost is that one frame's sign turned on its post.

### `CatContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatContent.java`

- **L21-L21** [Javadoc] → `private static final int CAT_ID`
  > Network id within this mod; see docs/V14_COMPLETION_PLAN.md for who owns which.
- **L24-L24** [Javadoc] → `private static final int EGG_PRIMARY`
  > 1.14's cat spawn egg colors.
- **L28-L28** [Javadoc] → `public static SoundEvent begForFood`
  > The sounds 1.12.2 lacks. The cat's meows, purrs and hisses are vanilla's own.
- **L39-L39** [Javadoc] → `public static boolean enabled()`
  > @return true if this mod adds cats in this game - fixed for the session (cats.enabled)
- **L44-L47** [Javadoc] → `public static boolean isFish(ItemStack stack)`
  > @return true if this is food to a cat or an ocelot: raw cod or raw salmon. 1.12.2 keeps both as
  >         metadata of one fish item, alongside clownfish and pufferfish, which are not.

### `CatFear`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatFear.java`

- **L23-L23** [Javadoc] → `private static final double PHANTOM_RANGE`
  > 1.14's check distance.
- **L40-L40** [Javadoc] → `static final class AvoidCats extends EntityAIAvoidEntity<EntityCat>`
  > The creeper's ocelot goal, pointed at cats; a class of its own so it is added only once.
- **L74-L77** [Javadoc] → `public void onChestOpen(PlayerInteractEvent.RightClickBlock event)`
  > 1.14's {@code ChestBlock.isCatSittingOnChest}: a sitting cat on top keeps the lid shut. Checked
  > for both halves of a double chest, as 1.14 does.

### `CatSpawner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/CatSpawner.java`

- **L33-L33** [Javadoc] → `private static final int HOMES_NEEDED`
  > 1.14's limits.
- **L38-L38** [Javadoc] → `private static final double CLAIM_REACH`
  > How far a villager may sleep from where it stands, so its bed is not missed.
- **L62-L62** [Javadoc] → `static EntityCat tick(WorldServer world)`
  > One attempt, as 1.14 makes every minute. @return the cat, or null if none appeared
- **L74-L74** [Javadoc] → `static EntityCat trySpawnAt(WorldServer world, BlockPos pos)`
  > The second half of an attempt, at a chosen spot. Package-visible for the headless test.
- **L116-L116** [Javadoc] → `static int occupiedHomes(World world, BlockPos pos)`
  > Beds claimed by villagers within 48 blocks of the spot - 1.14's occupied homes.
- **L134-L134** [Javadoc] → `static boolean isWitchHut(World world, BlockPos pos)`
  > @return true if the position is inside a witch hut: a vanilla temple, in a swamp

### `EntityAICatRelaxOnOwner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/EntityAICatRelaxOnOwner.java`

- **L72-L72** [Javadoc] → `private boolean spaceIsOccupied()`
  > Another cat already lying or settling at the foot of this bed.
- **L134-L137** [Javadoc] → `private static int sleepTimer(EntityPlayer player)`
  > {@code sleepTimer}, from the field: its getter is client-only, and calling it here (the server's goal) crashed a
  > dedicated server when a cat got up from its owner's bed. Just after waking it reads 100-110, which the gift needs.
- **L146-L146** [Javadoc] → `public void giveMorningGift()`
  > Public so the headless test can call it directly; the goal is the only caller in play.
- **L180-L180** [Javadoc] → `private static Item membrane()`
  > Any mod's phantom membrane - Future MC's, or another backport's - found once.

### `EntityCat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/EntityCat.java`

- **L46-L46** [Javadoc] → `public static final String[] TYPES`
  > The coats, by 1.14's numbering; each is also a texture and an advancement criterion.
- **L50-L50** [Javadoc] → `public static final int ALL_BLACK`
  > The witch's cat.
- **L64-L64** [Javadoc] → `private float lieDown`
  > The pose blends, 0 to 1, kept on both sides from the synced flags; the model reads them.
- **L74-L74** [Javadoc] → `private boolean orderedToSit`
  > See {@link #orderSit}.
- **L108-L112** [Javadoc] → `private static final class AvoidPlayers extends EntityAIAvoidEntity<EntityPlayer>`
  > 1.14 swaps this goal in and out as a cat is tamed. Here it stays and asks instead: editing the
  > goal list from code a goal can reach (taming happens inside an interaction a goal may be
  > mid-way through) is how entities get deleted by a ConcurrentModificationException.
- **L176-L176** [Javadoc] → `public boolean isRelaxed()`
  > 1.14's "relax state one": the head tilted down, while it settles on its owner's bed.
- **L193-L197** [Javadoc] → `void orderSit(boolean sitting)`
  > Gives or withdraws the order to sit. 1.12.2's sit goal keeps its order private, and the sitting
  > flag is only the pose - which a cat on a chest has without having been told to sit - so the
  > order is mirrored here for the goals that need to tell the two apart.
- **L230-L230** [Javadoc] → `public void updateAITasks()`
  > 1.14's {@code customServerAiStep}: creeping while tempted, running while it flees.
- **L373-L373** [Javadoc] → `protected void consumeItemFromStack(EntityPlayer player, ItemStack stack)`
  > 1.14's {@code usePlayerItem}: eating a fish has its own sound.
- **L436-L436** [Javadoc] → `void tameBy(EntityPlayer player)`
  > Taming, with the advancements 1.14 hangs off it.
- **L447-L450** [Javadoc] → `void setOwnerQuietly(java.util.UUID owner)`
  > Sets the owner without the advancement - for conversions and kittens. 1.12.2's
  > {@code setTamedBy} also fires the tame trigger, so this goes round it.
- **L456-L456** [Javadoc] → `static EnumDyeColor dyeColorOf(ItemStack stack)`
  > @return the dye this stack is - vanilla's or any mod's, by ore name - or null
- **L478-L478** [Javadoc] → `private static String oreSuffix(EnumDyeColor color)`
  > {@code light_blue} to {@code LightBlue}, the ore dictionary's spelling.
- **L516-L519** [Javadoc] → `public IEntityLivingData onInitialSpawn(DifficultyInstance difficulty, @Nullable IEntityLivingData data)`
  > A random coat - black only under a full moon - and the witch's black cat if this is a witch
  > hut. Spawn eggs come here too, so an egg used in a witch hut gives a black cat, as in 1.14.
- **L536-L539** [Javadoc] → `public static EntityCat fromTemplate(World world, int type)`
  > A cat for one of 1.14's village pieces: the piece's coat, stray, and staying put - 1.14 saves
  > them with {@code PersistenceRequired}. Null when this mod adds no cats.

### `OcelotTrust`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/OcelotTrust.java`

- **L33-L33** [Javadoc] → `private static final List<EntityOcelot> PENDING`
  > Tamed ocelots waiting for the end of the tick to become cats.
- **L36-L36** [Javadoc] → `private static final int AMBIENT_INTERVAL`
  > 1.14's {@code getAmbientSoundInterval} for ocelots.
- **L76-L76** [Javadoc] → `private static void installFleeGoal(EntityOcelot ocelot)`
  > Swaps 1.12.2's flee goal, if it has one, for one that asks about trust.
- **L95-L95** [Javadoc] → `static final class AvoidPlayersUntilTrusted extends EntityAIAvoidEntity<EntityPlayer>`
  > 1.14's {@code OcelotAvoidEntityGoal}: players, 16 blocks, only while it trusts no one.
- **L135-L135** [Javadoc] → `static EntityCat convert(EntityOcelot ocelot)`
  > @return the cat that replaced it
- **L207-L207** [Javadoc] → `static void feed(EntityOcelot ocelot, EntityPlayer player, ItemStack stack)`
  > What 1.14's ocelot does with fish. Package-visible for the headless test.

### `ModelCat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/client/ModelCat.java`

- **L27-L27** [Javadoc] → `private int state`
  > 0 creeping, 1 walking, 2 running, 3 sitting - the ocelot model's states.
- **L240-L240** [Javadoc] → `private static float lerpRotation(float from, float to, float amount)`
  > The shortest way round from one angle to another, a fraction of the way.

### `RenderCat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/cat/client/RenderCat.java`

- **L42-L42** [Javadoc] → `static boolean newBaby(EntityCat cat)`
  > @return true when this cat draws 26.1's baby model
- **L84-L84** [Javadoc] → `private static final class CollarLayer implements LayerRenderer<EntityCat>`
  > 1.14's {@code CatCollarLayer}: the collar texture over a slightly larger model, dyed.

### `ComposterParticles`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/ComposterParticles.java`

- **L19-L19** [Javadoc] → `public static void fill(World world, BlockPos pos, double surface)`
  > @param surface the compost's height in the block, 0 to 1

### `CrossbowClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/CrossbowClient.java`

- **L46-L46** [Javadoc] → `public void onModelBake(net.minecraftforge.client.event.ModelBakeEvent event)`
  > The crossbow is held close to the camera, where 1.12.2's per-pixel item edges show seams; close them.
- **L122-L125** [Javadoc] → `private static boolean shown(EntityPlayerSP player, EnumHand hand)`
  > 1.14's choice of hands: while loading only the crossbow's hand is drawn, and a loaded crossbow
  > hides the other hand - from the off hand, only when the main hand is empty.
- **L141-L141** [Javadoc] → `private static void transformSide(int i, float equip)`
  > {@code ItemRenderer.transformSideFirstPerson}, private in 1.12.2.
- **L146-L146** [Javadoc] → `private static void transformSwing(int i, float swing)`
  > {@code ItemRenderer.transformFirstPerson}, private in 1.12.2.

### `EffectIcons`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/EffectIcons.java`

- **L8-L8** [Javadoc] → `public final class EffectIcons`
  > Draws an 18x18 effect icon of its own, the size 1.14's icons are, where vanilla's sheet would go.

### `GuiCartographyTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiCartographyTable.java`

- **L26-L26** [Javadoc] → `private static final int MAX_SCALE`
  > 1.14's widest map. Paper on one of these does nothing, and the screen says so.
- **L36-L36** [Javadoc] → `public void drawScreen(int mouseX, int mouseY, float partialTicks)`
  > Container screens have to render their own tooltips - see the note on the furnace screen.
- **L98-L104** [Javadoc] → `private void drawPreview(@Nullable MapData map, boolean copying, boolean zooming, boolean locking)`
  > Draws the parchment, and the map on it.
  >
  > <p>The offsets and scales are 1.14's. Zooming shrinks the map inside a full sheet, which is what
  > zooming out looks like; copying draws two sheets offset from each other, the second nudged
  > forward so it reads as being on top rather than fighting with the first.
- **L136-L141** [Javadoc] → `private void drawMap(@Nullable MapData map, int x, int y, float scale)`
  > Draws the map itself, using the same renderer that draws one held in hand.
  >
  > <p>That renderer binds its own texture, so the background has to be bound again before anything
  > else is drawn from it - which is why the caller above rebinds between the two sheets.

### `GuiFletchingTable`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiFletchingTable.java`

- **L35-L35** [Javadoc] → `private static int lastTab`
  > The tab the player last picked, for the next time a table opens. Not saved.
- **L139-L139** [Javadoc] → `private Slot arrowSlot(int which)`
  > @return the tip, shaft or feather slot
- **L144-L147** [Javadoc] → `private static boolean modernTabs()`
  > @return true while the creative menu shows 1.19.3's tabs (Core's look): {@code tabs.png} is then Core's 1.19.3
  >         sheet, 26 pixels to a tab, and the tabs sit 27 apart
- **L156-L156** [Javadoc] → `private void drawTab(int tab, boolean selected)`
  > Drawn as Core's creative screen draws its tabs, so both look the same in every look and resource pack.
- **L247-L247** [Javadoc] → `protected boolean hasClickedOutside(int mouseX, int mouseY, int guiLeft, int guiTop)`
  > Clicking a tab is not a click outside the window, which would drop the held stack.

### `GuiFurnaceVariant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiFurnaceVariant.java`

- **L38-L38** [Javadoc] → `private final SmeltingBookGui book`
  > Null when Backport Core has no book for this furnace.
- **L78-L85** [Javadoc] → `public void drawScreen(int mouseX, int mouseY, float partialTicks)`
  > Draws the screen, including the tooltip for whatever the cursor is over.
  >
  > <p>{@link GuiContainer} defines {@code renderHoveredToolTip} but never calls it - every screen
  > has to do so itself, and vanilla's own container screens all carry this same three-line
  > override. Without it the screen works perfectly and silently shows no item tooltips, which is
  > exactly how it went unnoticed.
- **L195-L201** [Javadoc] → `private int burnLeftScaled(int pixels)`
  > @return how much of the flame to draw
  >
  > <p>Falls back to a nominal full burn when the total is unknown. The server sends both numbers,
  > but the total can arrive as zero for a tick after the screen opens, and dividing by it would
  > make the flame flicker on the first frame.

### `GuiGrindstone`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiGrindstone.java`

- **L26-L26** [Javadoc] → `public void drawScreen(int mouseX, int mouseY, float partialTicks)`
  > Container screens have to render their own tooltips - see the note on the furnace screen.

### `GuiLectern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiLectern.java`

- **L44-L44** [Javadoc] → `private static final int TEXT_LEFT`
  > Where the text sits inside the book, and how wide a line may be.
- **L49-L49** [Javadoc] → `private static final int MAX_PAGES`
  > Vanilla's ceiling on how long a draft may get.
- **L65-L65** [Javadoc] → `private ItemStack readFrom`
  > The book the pages above were read out of, so a different one is noticed.
- **L68-L68** [Javadoc] → `private int cachedPage`
  > The page whose text is in {@link #lines}, so it is only re-parsed when it changes.
- **L72-L72** [Javadoc] → `private boolean writable`
  > True when what is on the stand is a draft, and this player is allowed to write in it.
- **L75-L75** [Javadoc] → `private boolean modified`
  > True when there are keystrokes the lectern has not been told about yet.
- **L78-L78** [Javadoc] → `private int ticks`
  > Ticks the screen has been open, which is only used to blink the cursor.
- **L110-L123** [Javadoc] → `public void onGuiClosed()`
  > Tells the server the window is finished with, which vanilla only does for slot screens.
  >
  > <h2>Not {@code player.closeScreen()}</h2>
  > That is the obvious call and it is a loop: {@code EntityPlayerSP.closeScreen} ends in
  > {@code displayGuiScreen(null)}, which calls this method, which calls it again. {@code
  > GuiContainer} gets away with using it because it calls it from the escape key rather than from
  > here - by the time this runs, the screen is already going.
  >
  > <p>So the packet is sent directly instead, which is all that call would have added. The guard
  > covers the case where the server closed the window first - taking the book does that - since it
  > clears {@code openContainer} before the screen goes, and a second close would be for a window
  > that no longer exists.
- **L142-L142** [Javadoc] → `public boolean doesGuiPauseGame()`
  > The world keeps going while someone reads, as it does in 1.14.
- **L148-L154** [Javadoc] → `private void readBook()`
  > Reads the pages out of whatever is on the lectern.
  >
  > <p>Called again whenever the book changes rather than only on opening, because the lectern's
  > contents arrive as tile entity data and may not have landed by the time the screen does - and
  > because someone else can swap the book while this one is open.
- **L176-L182** [Javadoc] → `private void commit()`
  > Sends anything typed since the last time, if there is any.
  >
  > <p>Called before every page turn as well as on the way out, so the lectern's copy is current
  > before anything else is asked of it - the page it is being told to turn to may be one that only
  > exists because of the text in this message.
- **L187-L192** [Javadoc] → `private void commit(boolean trim)`
  > @param trim drop empty pages off the end first
  >
  > <p>Only done on the way out. Trimming while the book is open would delete the page that was
  > just added to write on, before a single character had been typed into it.
- **L254-L259** [Javadoc] → `private void press(int id)`
  > Sends a button press over vanilla's own channel.
  >
  > <p>Applied locally first so the page turns under the cursor rather than after the round trip;
  > the server's answer arrives as a window property and replaces it either way.
- **L274-L274** [Javadoc] → `private String pageText()`
  > @return the text of the open page, as typed
- **L301-L306** [Javadoc] → `private void insert(String text)`
  > Adds typed text to the open page, if it still fits.
  >
  > <p>Both limits are vanilla's: a page holds what will draw inside the book and no more than 256
  > characters. Without them text runs off the bottom of the page and is invisible but still saved.
- **L389-L394** [Javadoc] → `private void drawDraft(int left)`
  > Draws a draft being written on: the raw text, and a cursor that blinks at the end of it.
  >
  > <p>Nothing is parsed here. A draft's pages are the characters someone typed, and showing them
  > as anything else would mean the text changed the moment the book was signed.
- **L406-L406** [Javadoc] → `private void drawWritten(int left, int mouseX, int mouseY)`
  > Draws a signed book: parsed, formatted, and with its links live.
- **L421-L427** [Javadoc] → `private List<ITextComponent> parse(int page)`
  > @return the page's text, wrapped to the width of the book
  >
  > <p>A written book's pages are JSON components, which carry colour, formatting and links. A
  > draft's are plain strings, and are shown as they are - read-only, since this is someone else's
  > lectern and not a writing desk.
- **L450-L450** [Javadoc] → `private ITextComponent componentAt(int mouseX, int mouseY)`
  > @return the piece of text under the cursor, so links can be hovered and clicked
- **L497-L503** [Javadoc] → `public boolean handleComponentClick(ITextComponent component)`
  > Follows a link in the text.
  >
  > <p>A page jump is the interesting one: it is the same operation as pressing the arrow, so it
  > goes to the lectern rather than being applied locally, and pulses redstone like any other page
  > turn. Everything else - web links, commands - is handled by vanilla.
- **L534-L534** [Javadoc] → `private static class PageButton extends GuiButton`
  > The two arrows, which live in the book texture below the page itself.

### `GuiLoom`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiLoom.java`

- **L36-L36** [Javadoc] → `private static final EnumDyeColor PREVIEW_BASE`
  > The two colours a preview is drawn in: a grey banner with the design picked out in white.
- **L52-L52** [Javadoc] → `private static final int SCROLL_TRACK`
  > The full height of the scrollbar's track, and how far the handle travels inside it.
- **L56-L56** [Javadoc] → `private static final int SCROLL_TEXTURE_X`
  > Where the handle's two states sit in the texture, live and greyed out.
- **L59-L59** [Javadoc] → `private static final int BANNER_U`
  > A banner texture is a 64 by 64 sheet with the cloth itself at (1,1), twenty by forty.
- **L66-L66** [Javadoc] → `private static final int TOTAL_ROWS`
  > How many rows the whole list of designs comes to.
- **L69-L69** [Javadoc] → `private static final int HIDDEN_ROWS`
  > Rows that do not fit, which is how far the scrollbar has to move.
- **L78-L78** [Javadoc] → `private int nextPreview`
  > The next preview to build, one per tick. Starts past {@code BASE}, which is never shown.
- **L109-L109** [Javadoc] → `public void updateScreen()`
  > Builds one design preview per tick, so opening the screen does not stall building all of them.
- **L129-L134** [Javadoc] → `private void onContentsChanged()`
  > Rebuilds the result banner and works out which of the three middle-panel states applies.
  >
  > <p>Called whenever any of the four slots changes, which on this side means whenever the server
  > sends their contents - the container's inventories report every write.
- **L219-L219** [Javadoc] → `private void drawSlotHint(Slot slot, int offset)`
  > The faint outline in an empty ingredient slot showing what belongs there.
- **L227-L227** [Javadoc] → `private void drawResult(int left, int top)`
  > The finished banner, full size beside the output slot - or a marker if it can take no more.
- **L278-L278** [Javadoc] → `private void drawPreview(int index, int x, int y)`
  > One design, drawn as a banner shrunk to a quarter size. Nothing yet if it is still being built.
- **L352-L352** [Javadoc] → `private void setScroll(float value)`
  > Moves the list, which always lands on a whole row - the designs never sit half-shown.

### `GuiStonecutter`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiStonecutter.java`

- **L33-L33** [Javadoc] → `private static final int GRID_X`
  > Where the grid of shapes starts, relative to the top left of the screen.
- **L44-L44** [Javadoc] → `private static final int SCROLL_TRAVEL`
  > How far the handle travels: the track's height less the handle's own.
- **L73-L73** [Javadoc] → `private void onInputChanged()`
  > Putting a different block in starts the list again from the top.
- **L121-L121** [Javadoc] → `private void drawCells(int mouseX, int mouseY)`
  > The button backgrounds: plain, chosen, or hovered, stacked below the screen in the texture.
- **L160-L160** [Javadoc] → `private int cellAt(int mouseX, int mouseY)`
  > @return the index of the shape under the cursor, or -1
- **L237-L237** [Javadoc] → `private int hiddenRows()`
  > @return how many rows sit below the three that fit

### `GuiVillagerMerchant`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/GuiVillagerMerchant.java`

- **L40-L40** [Javadoc] → `private static final float TEX_W`
  > The texture is wider than the 256 square GUIs usually use, so sizes are passed explicitly.
- **L44-L44** [Javadoc] → `private static final int VISIBLE_ROWS`
  > Trade rows visible at once. More than this and the list scrolls.
- **L52-L52** [Javadoc] → `private static final int SLOT_INPUT_A`
  > Container slot indices, fixed by {@code ContainerMerchant}'s construction order.
- **L60-L60** [Javadoc] → `private int selectedRecipe`
  > Index into the full trade list, not into the visible rows.
- **L63-L63** [Javadoc] → `private int scrollOffset`
  > How many rows the list is scrolled down by.
- **L99-L105** [Javadoc] → `private void select(int index)`
  > Tells the server which trade is active.
  >
  > <p>Identical to what vanilla's screen sends, so the server's existing {@code MC|TrSel} handler
  > accepts it without any addition on that side. The local container is updated too so the result
  > slot reacts immediately rather than after the round trip.
- **L122-L140** [Javadoc] → `/** * Asks the server to load the selected trade. * * @param replace true to swap out whatever the slots hold, which is what picking a trade from * the list means. Topping up from t`
  > Moves the trade's cost items out of the player's inventory and into the input slots.
  >
  > <h2>Why this is done with click packets</h2>
  > 1.14 fills the slots server-side: selecting a trade calls into {@code MerchantContainer}, which
  > moves matching stacks out of the player inventory for you. 1.12.2's {@code ContainerMerchant}
  > has no equivalent - selecting a trade only sets an index - so picking a row left the slots
  > empty and the trade unfulfilled.
  >
  > <p>Rather than add a server-side message for this, the moves are performed as ordinary window
  > clicks through {@link net.minecraft.client.multiplayer.PlayerControllerMP#windowClick}. That
  > is the exact path a player clicking the slots by hand would take: it applies the change
  > locally and sends the same packet the server already validates. Nothing about the server's
  > view of the container changes, and an item the player does not actually have cannot be
  > conjured, because the server checks every one of these clicks as normal.
  >
  > <p>Slot indices come from {@code ContainerMerchant}: 0 and 1 are the trade inputs, 2 is the
  > result, and 3 to 38 are the player's inventory and hotbar.
- **L141-L147** [Javadoc] → `private void requestRefill(boolean replace)`
  > Asks the server to load the selected trade.
  >
  > @param replace true to swap out whatever the slots hold, which is what picking a trade from
  >                the list means. Topping up from the keyboard passes false, so a trade the
  >                player loaded by hand is never taken back off them.
- **L157-L162** [Javadoc] → `protected void keyTyped(char typedChar, int keyCode) throws IOException`
  > Space refills the selected trade, the way it does in 1.14.
  >
  > <p>After a few exchanges the input slots run low; space tops them back up without having to
  > find and click the trade in the list again.
- **L262-L267** [Javadoc] → `private void drawExperienceBar()`
  > 1.14's experience bar, at (136, 16) and 102 pixels wide.
  >
  > <p>Only drawn below max level - at Master there is no next threshold to fill toward, and 1.14
  > hides the bar entirely rather than showing a permanently full one.
- **L311-L321** [Javadoc] → `private void drawPendingExperience(int x, int y, int filled, float perXp)`
  > The white segment showing what the selected trade is worth, drawn ahead of the green fill.
  >
  > <p>This is the part of 1.14's bar that makes it readable: before you trade, a white block
  > previews how much of the level that trade will advance you, and once the trade completes the
  > green catches up and swallows it.
  >
  > <p>1.14 reads the amount from the offer's own experience value. 1.12.2 recipes carry no such
  > number - only a flag for whether a trade grants experience at all - so the configured
  > per-trade amount is used, which is the same figure the server awards.
- **L382-L382** [Javadoc] → `private void drawOutOfStockMarker()`
  > The crossed-out marker 1.14 lays over the result slot when the selected trade is sold out.
- **L446-L458** [Javadoc] → `private void drawExperienceTooltip(int mouseX, int mouseY)`
  > The figures behind the experience bar, on hover.
  >
  > <p>The bar alone cannot show what happens either side of a level-up. Experience earned past a
  > threshold keeps counting, but the bar is already full and has nowhere to put it, and once the
  > level lands that surplus is measured against a level six times wider - so a few trades' worth
  > of carried-over progress lands close enough to the left edge to read as a reset. The numbers
  > say plainly that it was kept.
  >
  > <p>Measured against the next threshold the villager has <em>not</em> reached rather than the
  > level currently in effect, so the target moves up the moment the experience is earned and the
  > total never appears to fall back.
- **L478-L484** [Javadoc] → `private void drawOutOfStockTooltip(MerchantRecipeList recipes, int mouseX, int mouseY)`
  > Explains the crossed-out marker over the result slot.
  >
  > <p>Sold-out trades are otherwise a dead end with no indication of what to do about it. 1.14
  > shows this same line from the same region - a 22x21 box at (186, 35) - and it is the only
  > place the restock limit is communicated at all.
- **L500-L507** [Javadoc] → `private void drawTradeTooltip(MerchantRecipeList recipes, int mouseX, int mouseY)`
  > Tooltip for an item in the trade list.
  >
  > <p>The list is drawn by hand rather than being made of real inventory slots, so none of
  > vanilla's slot tooltip handling applies to it and hovering a trade showed nothing. That
  > matters most for enchanted books, where the item name alone is "Enchanted Book" and the
  > tooltip is the only thing that says which enchantment is actually for sale.
- **L526-L526** [Javadoc] → `private ItemStack hoveredStack(MerchantRecipe recipe, int y, int mouseX, int mouseY)`
  > @return the trade item under the cursor on this row, or empty.
- **L549-L554** [Javadoc] → `private void drawTradeRows(MerchantRecipeList recipes)`
  > Draws the item icons for each visible trade row.
  >
  > <p>Done after {@code super.drawScreen} rather than in the foreground layer so these sit above
  > the row buttons, matching how 1.14 renders offers after the rest of the screen.
- **L594-L601** [Javadoc] → `private static int refillKey()`
  > @return the key that refills the selected trade
  >
  > <p>Configurable because it has to share a keyboard with whatever else is installed. Space is
  > 1.14's - there it presses the focused trade button - but it is also what Inventory Tweaks
  > binds its "move everything" shortcut to by default, and a shortcut that consumes the click
  > wins every time. Two mods cannot both have the key; this side of it can at least move.
- **L607-L607** [Javadoc] → `private boolean inputEmpty(int slot)`
  > @return true if that input slot is holding nothing.
- **L612-L624** [Javadoc] → `private void drawCost(ItemStack cost, int basePrice, int x, int y)`
  > The first cost slot, showing both prices when demand has moved one.
  >
  > <h2>1.14's layout</h2>
  > The price the trade started at is drawn in the slot with a red line struck through it, and
  > what it actually costs now is drawn immediately to its right. Without the struck-out original
  > there is nothing on screen to say a price moved at all - the trade simply looks expensive, and
  > a player has no way to tell a dear trade from one they have made dear by clearing it out.
  >
  > <p>The offset and the line come straight from 1.14: the adjusted stack sits 14 pixels along,
  > which is inside the gap before the second cost slot, and the line is a 9x2 sprite from the
  > merchant texture drawn across the middle of the original.
- **L665-L665** [Javadoc] → `private void drawArrow(MerchantRecipe recipe, int x, int y)`
  > The arrow between cost and result, greyed when the trade is sold out.
- **L678-L684** [Javadoc] → `private class TradeRowButton extends GuiButton`
  > One selectable trade row.
  >
  > <p>Draws as a plain button with no label; the trade's items are rendered over the top. Rows
  > past the end of the trade list are hidden rather than removed, so scrolling does not have to
  > rebuild the button list.

### `HeadShake`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/HeadShake.java`

- **L18-L18** [Javadoc] → `private static final int TICKS`
  > 1.14's {@code setShakeHeadTicks(40)}.
- **L21-L21** [Javadoc] → `private static final float PITCH`
  > 1.14's held head pitch while shaking, in degrees as the model is handed it.
- **L51-L51** [Javadoc] → `public static float pitch(EntityVillager villager, float headPitch)`
  > @return the head pitch to draw with: 1.14's bowed head while shaking, the real one otherwise
- **L56-L56** [Javadoc] → `public static float roll(EntityVillager villager, float ageInTicks)`
  > @return the head's roll, in radians

### `LayerInstaller`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/LayerInstaller.java`

- **L25-L25** [Javadoc] → `private static RenderLivingBase<?> installedOn`
  > The renderer the skin layer went onto: only its draws may blank another mod's texture.
- **L29-L32** [Javadoc] → `public void onRenderLiving(RenderLivingEvent.Pre<?> event)`
  > Runs at the lowest priority so any mod that swaps the renderer during this event has already
  > done so, and the layer lands on the renderer that will actually draw.
- **L57-L60** [Javadoc] → `private static void blankForLayer(RenderLivingEvent.Pre<?> event)`
  > Blanks another mod's profession texture for this one draw when the skin layer is going to draw
  > the villager itself - see {@link VanillaSkinSuppressor#blankWhileDrawing}. The layer puts it back.
- **L70-L70** [Javadoc] → `public void onRenderPost(RenderLivingEvent.Post<?> event)`
  > In case a draw was cancelled before the layer could put the texture back.

### `LayerVillagerSkin`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/LayerVillagerSkin.java`

- **L72-L78** [Javadoc] → `private ResourceLocation modSkinFor(EntityVillager villager)`
  > Another mod's villager in its own texture, with 1.14's rank badge drawn on.
  >
  > <p>Its texture is a whole 1.12.2 villager, clothes and all, so it is kept as it is; a pack can
  > dress it in a 1.14 outfit instead with {@code display.modOutfits}. Null for a profession that
  > has no texture this mod could read, which is then drawn by its renderer as before.
- **L95-L97** [Javadoc] → `private ResourceLocation skinFor(EntityVillager villager)`
  > @return the composed 1.14 texture for this villager, or null if it could not be built
- **L131-L134** [Javadoc] → `public boolean shouldCombineTextures()`
  > @return true, so the skin takes the hurt flash and death tint as the model under it does (1.14's profession
  >         layers draw with the entity's overlay). The texture itself is still drawn as composed.

### `MapLockTooltip`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/MapLockTooltip.java`

- **L11-L11** [Javadoc] → `public final class MapLockTooltip`
  > 1.14's grey "Locked" line under a locked map's name.

### `MerchantOverlay`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/MerchantOverlay.java`

- **L30-L30** [Javadoc] → `private static final int BAR_HEIGHT`
  > Height of the experience bar in pixels.
- **L33-L33** [Javadoc] → `private static final int BAR_GAP`
  > Gap between the bottom of our overlay and the top of the trade window.
- **L41-L46** [Javadoc] → `private static int currentXp`
  > Experience for the villager whose screen is open, or -1 when we have not been told.
  >
  > <p>Static because there is only ever one trade screen open at a time, and because the render
  > event gives us no way to carry state alongside the screen it hands us.
- **L49-L49** [Javadoc] → `private static int currentLevel`
  > Level in effect, which lags {@link #currentXp} until the screen closes.
- **L60-L60** [Javadoc] → `private static int[] tradeXp`
  > Experience each trade is worth, in trade-list order.
- **L63-L63** [Javadoc] → `private static int[] basePrices`
  > What each trade cost before demand moved it, or zero where it has not moved.
- **L66-L66** [Javadoc] → `public static void acceptData(int xp, int level, int[] perTradeXp, int[] perTradeUses, int[] perTradeBasePrice)`
  > Called from the network handler on the client thread when a villager's data arrives.
- **L76-L79** [Javadoc] → `public static void acceptTradeList(int windowId, byte[] data)`
  > Takes a villager's trade list sent again while its screen is open (26.3: a level's new trades appear there),
  > for vanilla's merchant screen or this mod's, whichever has that window open.
- **L104-L115** [Javadoc] → `private static void applyUses(int[] uses)`
  > Corrects the client's idea of how used up each trade is.
  >
  > <p>The client maintains its own use counts, incrementing them as it predicts each trade, and
  > nothing in vanilla tells it when the server's figures moved independently - the trade list is
  > sent once when the screen opens and never again. A restock zeroes the real counts silently, so
  > the screen could show a trade as sold out while it still worked, or the reverse, and rapid
  > trading drifted further apart the longer a screen stayed open.
  >
  > <p>{@code MerchantRecipe} has no setter for the count, so each one is round-tripped through
  > its own NBT - the same trick used server-side to reset uses on a restock.
- **L144-L144** [Javadoc] → `public static int currentXp()`
  > @return experience for the villager whose screen is open, or -1 if unknown.
- **L149-L155** [Javadoc] → `public static int currentLevel()`
  > @return the level in effect for the villager whose screen is open.
  >
  > <p>Sent by the server rather than worked out from experience, because the two deliberately
  > disagree while the screen is open: experience earned now does not become a level until the
  > player closes the screen, so deriving it here would show a rank the villager has not reached.
- **L160-L160** [Javadoc] → `public static int tradeXp(int index)`
  > @return experience the trade at the given index grants, or 0 if not known.
- **L165-L165** [Javadoc] → `public static int basePrice(int index)`
  > @return what the trade at the given index cost before demand moved it, or 0 if unmoved.
- **L170-L177** [Javadoc] → `public void onGuiOpen(GuiOpenEvent event)`
  > Drops stored data when the player leaves the trade screen.
  >
  > <p>Without this, the numbers from the last villager would still be sitting there the next time
  > a merchant screen opened - briefly showing another villager's level before its own data
  > arrived. Opening the merchant screen itself must not clear, because the data packet is sent on
  > interact and therefore arrives before the screen does.
- **L189-L217** [Javadoc] → `public void onRenderTick(TickEvent.RenderTickEvent event)`
  > Swaps the vanilla trade screen for the 1.14-style one, once the trade list has arrived.
  >
  > <h2>Why this waits instead of swapping as the screen opens</h2>
  > The client only accepts a villager's trade list if the screen it is looking at is a
  > {@code GuiMerchant}. {@code NetHandlerPlayClient.handleCustomPayload} gates the {@code
  > MC|TrList} channel behind {@code guiscreen instanceof GuiMerchant}, and our replacement is a
  > plain {@code GuiContainer}. Swapping during {@code GuiOpenEvent} - before that packet is
  > handled - meant the trade list was read off the wire and then thrown away, which is why the
  > trade list rendered empty.
  >
  > <p>So vanilla's screen is allowed to open and receive the list, and the swap happens after.
  > Waiting is safe because the trade list is sent exactly once, from
  > {@code EntityPlayerMP.displayVillagerTradeGui}, and never resent. Nothing after this point
  > needs the screen to be a {@code GuiMerchant}.
  >
  > <h2>Why this runs on the render tick rather than the game tick</h2>
  > {@code Minecraft.runGameLoop} drains queued packet handlers every frame, but only calls
  > {@code runTick} twenty times a second:
  > <pre>
  >   1172  scheduledExecutables    // packet handlers - the screen opens here, every frame
  >   1188  this.runTick()          // ClientTickEvent - only 20x/sec
  >   1207  onRenderTickStart       // every frame
  >   1209  updateCameraAndRender   // the draw
  > </pre>
  > Swapping on the game tick therefore let several frames render the vanilla screen first at any
  > framerate above 20, which showed up as a visible flash. The render tick fires every frame,
  > after the packet handlers and before the draw, which closes that window entirely.
- **L311-L317** [Javadoc] → `private int filledWidth(int barWidth, int level)`
  > @return how much of the bar to fill, as progress through the current level rather than
  > progress toward the total.
  >
  > <p>Measuring within the level is what makes the bar useful: the thresholds are 10, 70, 150 and
  > 250, so a bar scaled to the total would barely move through the early levels and then crawl.
- **L355-L359** [Javadoc] → `private static void resolveFields()`
  > {@code guiLeft} and {@code guiTop} are protected on {@code GuiContainer}, so an outside
  > observer cannot read them directly. Resolved once and cached; if the lookup fails the overlay
  > simply does not draw rather than throwing every frame.

### `ModOutfits`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/ModOutfits.java`

- **L21-L21** [Javadoc] → `static final String NONE`
  > The value meaning "biome clothing only".
- **L24-L24** [Javadoc] → `static final Set<String> OUTFITS`
  > 1.14's outfits, by the names its textures use.
- **L35-L38** [Javadoc] → `static String outfitFor(VillagerRegistry.VillagerProfession profession, @Nullable VillagerRegistry.VillagerCareer career)`
  > @return the 1.14 outfit name this career is mapped to, {@link #NONE}, or null if the setting
  > does not mention it
- **L56-L56** [Javadoc] → `static boolean mentions(VillagerRegistry.VillagerProfession profession)`
  > @return true if anything at all is mapped for this profession, by itself or by a career
- **L71-L71** [Javadoc] → `private static synchronized void parse()`
  > Re-reads the setting whenever it has been changed, in the file or the config screen.

### `ModelRavager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/ModelRavager.java`

- **L11-L11** [Javadoc] → `public final class ModelRavager extends ModelBase`
  > 1.14's {@code RavagerModel}, box for box, with its bite, stun and roar animations.

### `RenderPillager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/RenderPillager.java`

- **L13-L13** [Javadoc] → `public final class RenderPillager extends RenderLiving<EntityPillager>`
  > 1.14's pillager renderer: the illager scale, and the crossbow drawn in its hand.
- **L34-L34** [Javadoc] → `protected void preRenderCallback(EntityPillager entity, float partialTicks)`
  > Illagers are drawn at fifteen sixteenths, as vanilla's are.

### `RenderRavager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/RenderRavager.java`

- **L10-L10** [Javadoc] → `public final class RenderRavager extends RenderLiving<EntityRavager>`
  > 1.14's ravager renderer.

### `SeamlessItemModel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SeamlessItemModel.java`

- **L30-L30** [Javadoc] → `static final float EPS`
  > Model units (a block is 1, a texture pixel 1/16): about a thirtieth of a pixel.
- **L67-L67** [Javadoc] → `static BakedQuad widen(BakedQuad quad)`
  > Pushes an edge strip's corners away from its center along the two axes in its plane.

### `SleepCache`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SleepCache.java`

- **L23-L23** [Javadoc] → `public static void accept(PacketVillagerSleep message)`
  > Called on the client thread when a sleep change arrives from the server.
- **L33-L33** [Javadoc] → `public static BlockPos bedOf(int entityId)`
  > @return the bed this villager is asleep in, or null if it is awake.
- **L39-L46** [Javadoc] → `public static BlockPos bedOf(Entity villager)`
  > The bed this villager is asleep in, or null if it is awake or the entry has gone stale.
  >
  > <p>Stale entries are forgotten here: a villager more than {@link #OUT_OF_BED} blocks from its bed,
  > or a bed that is no longer a bed. The server's wake-up message is only heard by players near
  > enough at that moment, so one who had wandered off kept a villager lying on the ground (a path,
  > nowhere near a bed) in broad daylight, as in a Scape and Run screenshot.
- **L69-L69** [Javadoc] → `private static final double OUT_OF_BED`
  > 1.14 calls a villager out of bed once it is 1.14 blocks off; past this it can't be lying in it.
- **L72-L77** [Javadoc] → `public void onWorldUnload(WorldEvent.Unload event)`
  > Forgets everything when the world goes.
  >
  > <p>Entity ids are reused between worlds, so a stale entry would put some unrelated villager to
  > bed on the far side of a world change.

### `SleepRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SleepRenderer.java`

- **L19-L25** [Javadoc] → `private static final double ALONG_BED`
  > How far down the bed a sleeping villager is drawn.
  >
  > <p>Vanilla uses 1.8 for a player, in {@code EntityPlayer.setRenderOffsetForSleep}, because the
  > model is drawn from the block it sleeps in and would otherwise lie with its feet on the
  > pillow. A villager is shorter and differently proportioned, and 1.5 is where it lands right.
- **L28-L28** [Javadoc] → `private static final double SLEEPING_EYE_HEIGHT`
  > 1.14's eye height for the sleeping pose.
- **L31-L37** [Javadoc] → `private static float angleOf(EnumFacing facing)`
  > Vanilla's own bed angles, from {@code EntityPlayer.getBedOrientationInDegrees}.
  >
  > <p>Not derived. The first attempt reasoned about which way to tip the model and produced a
  > villager lying across its bed - so these are the numbers the game already uses to lay a
  > player down, read out of the source rather than worked out again.
- **L106-L106** [Javadoc] → `/** * Lights a sleeper by the light where it lies, not where its head would be standing up. * * <p>An entity is lit by sampling the block at its eye height, and a villager's eye height is * fixed`
  > @return which way the bed points, or north if the block is no longer a bed.
- **L107-L116** [Javadoc] → `private static void lightFromBed(EntityVillager villager)`
  > Lights a sleeper by the light where it lies, not where its head would be standing up.
  >
  > <p>An entity is lit by sampling the block at its eye height, and a villager's eye height is
  > fixed at 1.62 whatever it is doing. Lying in bed that lands in the block two above the bed, so
  > a solid block there - an ordinary ceiling over a bed set into a wall - left the whole model
  > drawn in darkness. 1.14 puts a sleeper's eyes 0.2 up, inside the bed, and that is where the
  > light is taken from here. The renderer has already set the lightmap from the wrong block by
  > the time this event fires, so it is simply set again.

### `SlotLayout`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/SlotLayout.java`

- **L18-L18** [Javadoc] → `private static final int[][] TRADE_SLOTS`
  > 1.14 merchant slot positions: first cost, second cost, result.
- **L21-L21** [Javadoc] → `private static final int INVENTORY_X`
  > 1.14 player inventory origin. 1.12.2 uses x=8; the trade list needs the space.
- **L44-L51** [Javadoc] → `public static void apply(Container container)`
  > Repositions a merchant container's slots in place.
  >
  > <p>Assumes vanilla's ordering, which {@code ContainerMerchant} fixes: three trade slots, then
  > 27 inventory slots in three rows of nine, then the nine hotbar slots. Anything past that is
  > left where it is - a mod that added a slot of its own gets to keep its own position rather
  > than being dragged into a layout it knows nothing about.
- **L99-L99** [Javadoc] → `private static Field unfinalise(Field field) throws Exception`
  > Clears the FINAL modifier so the field can be written.

### `TileEntityBellRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/TileEntityBellRenderer.java`

- **L57-L62** [Javadoc] → `private static class BellModel extends ModelBase`
  > 1.14's bell, box for box.
  >
  > <p>The lip is a child of the body so it inherits the swing without being rotated separately -
  > the two are one object that happens to be built from two boxes.

### `TileEntityLecternRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/TileEntityLecternRenderer.java`

- **L20-L20** [Javadoc] → `private static final float SPREAD`
  > How far open the book lies, and how the two flipping pages sit. 1.14's numbers.
- **L25-L25** [Javadoc] → `private static final float TILT`
  > Matches the slope of the stand's top face.

### `Translate`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/Translate.java`

- **L13-L16** [Javadoc] → `public static String of(String key, String fallback)`
  > @param key      translation key
  > @param fallback English text to use if the key does not resolve
- **L22-L22** [Javadoc] → `public static String of(String key, String fallbackFormat, Object... args)`
  > As {@link #of(String, String)}, with format arguments applied to whichever string is used.
- **L31-L41** [Javadoc] → `public static String villagerName(String name)`
  > Turns an unresolved villager name into a readable one.
  >
  > <p>A villager's name is the translation of {@code entity.Villager.<career>}, built server-side
  > and resolved on arrival. A career this mod adds has no vanilla translation, and in a pack where
  > this mod's language file is not loaded there is no translation at all - either way the trade
  > screen ends up captioned {@code entity.Villager.mason}.
  >
  > <p>Anything still carrying that prefix is turned into a title-cased career name, so a new
  > career reads correctly without needing an entry anywhere.
- **L56-L56** [Javadoc] → `public static String levelName(int level)`
  > Villager rank name for a level, 1 to 5.

### `VanillaSkinSuppressor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VanillaSkinSuppressor.java`

- **L22-L22** [Javadoc] → `private static final ResourceLocation BLANK`
  > A fully transparent image, so the renderer's own pass has nothing to draw.
- **L28-L28** [Javadoc] → `private static final java.util.Map<VillagerRegistry.VillagerProfession, ResourceLocation> ORIGINALS`
  > Each suppressed profession's own texture, for drawing when a 1.14 skin cannot be built.
- **L35-L40** [Javadoc] → `public static void apply()`
  > Blanks the texture on every vanilla villager profession.
  >
  > <p>Runs once, and only when the modern skins are actually going to be drawn - with them turned
  > off, the vanilla textures are the ones doing the work and must be left alone.
- **L77-L77** [Javadoc] → `private static Field textureField`
  > The profession's texture field, once {@link #apply} has opened it.
- **L80-L80** [Javadoc] → `private static VillagerRegistry.VillagerProfession blanked`
  > Another mod's profession blanked for the villager being drawn now, or null.
- **L84-L93** [Javadoc] → `public static void blankWhileDrawing(@javax.annotation.Nullable VillagerRegistry.VillagerProfession profession)`
  > Blanks another mod's profession texture for one villager's draw, so the layer can draw its
  > own version - the mod's texture with the rank badge, or a 1.14 outfit - with nothing under it.
  >
  > <h2>Why only for the draw</h2>
  > Some mods draw their villagers with a renderer of their own, which this mod adds no layer to.
  > A texture blanked for good would leave those invisible. Blanked only while the vanilla
  > renderer this mod's layer sits on is drawing, and put back straight after, nothing else ever
  > sees it.
- **L108-L108** [Javadoc] → `public static void restore()`
  > Puts back whatever {@link #blankWhileDrawing} took away.
- **L121-L124** [Javadoc] → `public static ResourceLocation original(@javax.annotation.Nullable VillagerRegistry.VillagerProfession profession)`
  > @return the profession's own 1.12.2 texture as it was before being blanked, or null if this
  > profession was never seen
- **L130-L135** [Javadoc] → `private static void registerBlankTexture()`
  > Registers a 1x1 transparent texture under our own name.
  >
  > <p>Built in memory rather than shipped as a file, so there is no way for a resource pack to
  > replace it with something opaque and turn every villager into a blank slate.
- **L142-L142** [Javadoc] → `private static void unfinalise(Field field) throws Exception`
  > Clears the FINAL modifier so the field can be written. Java 8, which is all 1.12.2 runs.

### `VillageOutlineRenderer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillageOutlineRenderer.java`

- **L31-L31** [Javadoc] → `public static void show(PacketVillageOutline message)`
  > Called on the client thread when an outline arrives.
- **L96-L96** [Javadoc] → `private static AxisAlignedBB boxOf()`
  > @return a box containing every bed, worked out here so nothing has to be sent for it.

### `VillagerHat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerHat.java`

- **L12-L12** [Javadoc] → `private static final ModelBase OWNER`
  > Holds the boxes; ModelRenderer must belong to a model, and texture size is read from it.
- **L34-L39** [Javadoc] → `static void render(ModelBase model, float scale)`
  > Draws the hat on the head of a model that has just been rendered, with its texture still bound.
  >
  > <p>Does nothing for a model that is not the vanilla villager's: one another mod supplies has
  > its own idea of where the head is.

### `VillagerLevelCache`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerLevelCache.java`

- **L19-L24** [Javadoc] → `private static final Map<Integer, Integer> CAREERS`
  > Careers, which decide the profession outfit.
  >
  > <p>The client cannot work this out for itself: {@code EntityVillager} publishes its profession
  > through a data parameter but not its career, and one profession covers up to four 1.14 outfits.
- **L27-L27** [Javadoc] → `private static final Map<Integer, String> TYPES`
  > Biome types, which decide the outfit under the profession's; see {@code VillagerTypes}.
- **L30-L30** [Javadoc] → `public static void accept(int entityId, int level, int careerId, int type)`
  > Called on the client thread when a level arrives from the server.
- **L39-L39** [Javadoc] → `public static String type(EntityVillager villager)`
  > @return the villager's biome type, or null if the server has not said
- **L45-L50** [Javadoc] → `public static int career(EntityVillager villager)`
  > @return the villager's career, or -1 if the server has not said.
  >
  > <p>Zero is a real answer meaning unemployed, so "not known yet" has to be distinguishable
  > from it - a villager awaiting its first update should not be drawn as having lost its job.
- **L56-L62** [Javadoc] → `public static int get(EntityVillager villager)`
  > @return the villager's level, defaulting to the lowest rank when nothing is known yet.
  >
  > <p>Defaulting rather than returning "unknown" keeps the renderer simple: a villager whose
  > level has not arrived yet wears the novice badge for a moment instead of flickering between
  > having one and not.

### `VillagerSkin`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerSkin.java`

- **L21-L21** [Javadoc] → `public static final ResourceLocation BASE`
  > 1.14's plain villager body, drawn under everything else.
- **L25-L25** [Javadoc] → `private static final Map<String, ResourceLocation> PROFESSIONS`
  > 1.12.2 career name to the matching 1.14 profession texture.
- **L49-L49** [Javadoc] → `private static final java.util.Set<String> VANILLA_PROFESSIONS`
  > Registry names of the six professions 1.12.2 ships with.
- **L55-L58** [Javadoc] → `private static final Map<String, String> VANILLA_DEFAULTS`
  > The outfit for a career another mod added to a vanilla profession, by that profession: the
  > 1.12.2 texture it would have worn was the profession's.
- **L70-L70** [Javadoc] → `private static final ResourceLocation[] BADGES`
  > Rank badge textures, indexed by level 1 through 5.
- **L82-L82** [Javadoc] → `public static ResourceLocation badgeFor(int level)`
  > @return the rank badge for a level, or null when the level is outside the known range.
- **L88-L94** [Javadoc] → `public static boolean isVanilla(VillagerRegistry.VillagerProfession profession)`
  > @return true if this profession is one of 1.12.2's own, and so safe to restyle.
  >
  > <p>Professions from other mods are left entirely alone - both here and in the suppressor -
  > because there is no 1.14 equivalent to dress them in and blanking them would leave them
  > invisible.
- **L100-L100** [Javadoc] → `public static boolean isNitwit(EntityVillager villager)`
  > @return true if this villager wears the nitwit profession, which 1.14 never badges.
- **L119-L119** [Javadoc] → `public static String name(@Nullable ResourceLocation location)`
  > @return the last path segment of a texture, for building a cache key.
- **L130-L133** [Javadoc] → `public static boolean dressesAsVanilla(EntityVillager villager)`
  > @return true if this villager is dressed in 1.14's clothes: a vanilla profession, or another
  > mod's that {@code display.modOutfits} maps
- **L159-L162** [Javadoc] → `public static ResourceLocation professionFor(EntityVillager villager)`
  > @return the 1.14 profession outfit for this villager, or null if it has no counterpart and
  > should be left with whatever texture it already had.
- **L202-L207** [Javadoc] → `public static ResourceLocation typeFor(EntityVillager villager)`
  > @return the biome outfit to wear: the type the server settled when the villager spawned.
  >
  > <p>Kept for life, as in 1.14 - see {@code VillagerTypes}. Until the server's word arrives the
  > biome it stands in stands in for it, which is what the type was settled from anyway.

### `VillagerSkinComposer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/client/VillagerSkinComposer.java`

- **L26-L26** [Javadoc] → `private static final java.util.Set<String> FAILED`
  > Skins that could not be built, so they are not attempted again until resources reload.
- **L32-L40** [Javadoc] → `public static ResourceLocation compose(String key, @Nullable ResourceLocation hatless, ResourceLocation... layers)`
  > @return a single texture combining the given layers, or null if it could not be built
  >
  > <p>Layers are applied in order and may be null, which skips them - a villager with no career
  > yet has no profession outfit to wear, and gets the plain biome clothing 1.14 gives an
  > unemployed villager.
  >
  > @param hatless the layer whose hat is hidden under another's, or null for none
- **L103-L103** [Javadoc] → `public enum Hat`
  > 1.14's {@code VillagerMetadataSection.HatType}: how much of the head a layer's hat covers.
- **L110-L116** [Javadoc] → `public static boolean typeHatShows(@Nullable ResourceLocation type, @Nullable ResourceLocation profession)`
  > @return true if the biome outfit's hat shows, which is 1.14's rule: unless the profession wears
  > a full hat, or a partial one over a biome hat that is not full itself
  >
  > <p>A snowy farmer wears the straw hat, not the fur hood under it; a snowy butcher keeps the hood
  > and the butcher's cap is drawn over it.
- **L122-L129** [Javadoc] → `public static Hat hatOf(@Nullable ResourceLocation texture)`
  > @return what a texture's {@code .mcmeta} says of its hat, as 1.14 reads it. No file, or no
  > entry in it, means no hat.
  >
  > <p>Read by hand rather than through a metadata serializer: 1.12.2 has no "villager" section, and
  > registering one would be global. Resource packs can still change it, since it goes through the
  > resource manager like the texture does.
- **L167-L170** [Javadoc] → `private static BufferedImage withoutHat(BufferedImage image)`
  > Clears the two hat boxes' areas, as 1.14 does by hiding them for that layer's pass: the hat at
  > 32,0 (8x10x8) and the brim at 30,47 (16x16x1). Nothing else in the layout reaches either area.
- **L202-L208** [Javadoc] → `public static void clear()`
  > Drops every composed texture, for when the resource packs change.
  >
  > <p>The sources are reloaded from a different pack set, so anything built from the old ones is
  > stale. The textures themselves are left registered with the texture manager, which replaces
  > them by name when they are next composed.

### `ConvertedVillagers`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/ConvertedVillagers.java`

- **L21-L21** [Javadoc] → `private static final String INFERNAL_DONE`
  > RLTweaker's flag for "Infernal Mobs has already rolled this mob".
- **L23-L23** [Javadoc] → `private static final String INFERNAL_MODIFIERS`
  > Where Infernal Mobs keeps an elite's modifiers.
- **L25-L25** [Javadoc] → `private static final String SCALING_HEALTH_DONE`
  > Scaling Health's record of the difficulty a mob was processed at; zero means not yet.
- **L31-L31** [Javadoc] → `private static final String CURED`
  > Set on a villager that came out of a cure, so it can be recognised on later loads.
- **L42-L47** [Javadoc] → `public static void keepOrdinary(EntityLiving entity)`
  > Marks a zombie villager made from a villager, or a villager cured out of one, as already
  > dealt with by every mod that would otherwise give it something special.
  >
  > <p>Call before those mods see it join the world.
- **L66-L72** [Javadoc] → `public static void notBerian(EntityVillager villager)`
  > Makes sure EagleMixins never turns this villager into a Sussyberian or Mentalberian, and
  > turns it back if it already is one.
  >
  > <p>A berian is an ordinary villager with a tag and a name - it keeps its profession and its
  > trades underneath - so taking both away gives back exactly the villager it was.
- **L84-L91** [Javadoc] → `public void onVillagerJoin(EntityJoinWorldEvent event)`
  > Turns a Sussyberian or Mentalberian that came out of a cure back into an ordinary villager.
  >
  > <p>Those were made by the cure, before this class kept them from being. One counts as cured if
  > a player ever cured it - the gossip a cure leaves never fades - or if it carries trading
  > experience, which a berian cannot earn. Berians that generated as berians are Dregora's own
  > and are left alone.
- **L112-L119** [Javadoc] → `public void afterJoin(EntityJoinWorldEvent event)`
  > Takes back an Infernal Mobs elite made of a converted villager anyway.
  >
  > <p>Only needed without RLTweaker, whose patch is what makes Infernal Mobs honour
  > {@code InfernalMobsInitialized}. This runs after every other mod has seen the mob join and
  > before it has ticked, so the elite has not yet had its health raised or used a modifier;
  > dropping it from Infernal Mobs' list and its saved modifiers is all there is to undo.
- **L163-L163** [Javadoc] → `private static void noChampion(EntityLiving entity)`
  > Gives the mob Champions' empty rank, unless it already has a rank of its own.
- **L179-L179** [Javadoc] → `private static synchronized void reflect()`
  > Looks up the other mods' methods once; any that are not installed stay null.

### `FutureMc`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/FutureMc.java`

- **L23-L23** [Javadoc] → `public enum Duplicates`
  > Which half of each duplicated pair stays visible.
- **L30-L35** [Javadoc] → `private static final String[][] SHARED`
  > Every block both mods add, by the name they share, with the career it employs.
  >
  > <p>The bell employs nobody - it is the meeting point - so it is a duplicate to hide and not a
  > workstation to map.
- **L58-L58** [Javadoc] → `public static void register()`
  > Tells Backport Core this mod's pairs. From pre-init.
- **L78-L78** [Javadoc] → `private static List<String[]> pairs()`
  > {our name, Future MC's name} for every block both mods add.
- **L92-L96** [Javadoc] → `private static List<String[]> sharedPairs()`
  > {Core's name, Future MC's name} for Backport Core's shared blocks (since 2.8.1): stripped logs and wood, the
  > five wood trapdoors and blue ice, all under 1.14's names. Future MC has no wood buttons or pressure plates
  > (only crimson and warped) and no sea pickle, so those are not pairs.
- **L112-L118** [Javadoc] → `public static List<String> mappings()`
  > @return workstation entries for Future MC's blocks, in the config's own 'block=career' form
  >
  > <p>Added in code rather than to the config's defaults, because a default only reaches an
  > install that has never written the file - and the people who need this are the ones who
  > already have both mods.
- **L135-L135** [Javadoc] → `public static boolean isHidden(Block block)`
  > @return true if this block is the hidden half of a duplicated pair.
- **L140-L140** [Javadoc] → `public static Block preferred(Block block)`
  > @return the block to build with in place of this one: its visible twin, or itself.
- **L145-L151** [Javadoc] → `public static IBlockState preferred(IBlockState state, @Nullable Map<String, String> extra)`
  > @return this state as its visible twin, or the state itself if it is not hidden
  >
  > <p>Future MC uses 1.14's property names - facing, lit, open, hanging, attachment - so each
  > property carries across by name. {@code extra} supplies any the hidden block lacks: the 1.14
  > properties a structure file was written with, such as the grindstone's {@code face}.
- **L156-L156** [Javadoc] → `public static Set<Item> hiddenItems()`
  > @return the item form of every hidden block, for anything that lists items.
- **L161-L161** [Javadoc] → `public static void removeLateRecipes()`
  > Again at the end of this mod's post-init, for recipes a mod added after the registry event.

### `JeiFletching`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/JeiFletching.java`

- **L43-L43** [Javadoc] → `static final String FUTURE_MC_STONECUTTING`
  > Future MC's own stonecutter page. Its icon is its catalyst, Future MC's stonecutter.
- **L55-L55** [Javadoc] → `private static List<ItemStack> fletchingTables()`
  > @return the fletching tables that open this mod's screen: ours, and Future MC's when it is installed
- **L69-L73** [Javadoc] → `static boolean futureMcStonecutterRedundant()`
  > @return whether Future MC's stonecutter page should go: ours is shown and theirs is hidden. The page names no
  > icon, so JEI draws its first catalyst, and a hidden one is skipped - the tab showed only an "S". It would only
  > be a second, partial list for a block that can no longer be crafted, as with the smithing table.
- **L201-L201** [Javadoc] → `static final class CutCategory implements IRecipeCategory<Wrapper>`
  > One input, an arrow, one output.
- **L263-L263** [Javadoc] → `static final class ArrowCategory implements IRecipeCategory<Wrapper>`
  > Tip, shaft and feather in a column, an arrow, the result.

### `JeiPlugin`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/JeiPlugin.java`

- **L14-L17** [Javadoc] → `public void registerCategories(mezz.jei.api.recipe.IRecipeCategoryRegistration registry)`
  > Runs for every plugin before any plugin's {@code register}, which is where JEI Villagers reads
  > the careers' trades. See {@link JeiTradeLists}.
- **L28-L28** [Javadoc] → `public void onRuntimeAvailable(mezz.jei.api.IJeiRuntime runtime)`
  > Every plugin has registered by now, so the careers' own trades go back.

### `JeiSmithing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/JeiSmithing.java`

- **L34-L34** [Javadoc] → `static final String FUTURE_MC_UID`
  > Future MC's smithing category, as its JEI plugin registers it.
- **L46-L46** [Javadoc] → `static boolean shown()`
  > @return true if the category should be shown at all

### `JeiTradeLists`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/JeiTradeLists.java`

- **L29-L36** [Javadoc] → `public static synchronized List<EntityVillager.ITradeList> registeredTrades(VillagerRegistry.VillagerCareer career, int level)`
  > The career's registered trades for one level, as the career registered them - looking through
  > the swap if JEI's startup is in progress. Everything in this mod that means "1.12.2's trades"
  > reads them through here, so a villager on the old table cannot pick up a 1.14 trade even if
  > JEI restarts (F3+T) while a world is open.
  >
  > @param level zero-based, as {@code VillagerCareer.getTrades} takes it
- **L46-L46** [Javadoc] → `public static synchronized void swapIn()`
  > Puts the 1.14 tables in place, for JEI Villagers to read.
- **L74-L74** [Javadoc] → `public static synchronized void restore()`
  > Puts every career's registered trades back. Safe to call any number of times.

### `LittleMaidCompat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/LittleMaidCompat.java`

- **L24-L24** [Javadoc] → `public static void install()`
  > Load complete: LittleMaidReengaged registered its triggers during its own init.
- **L39-L44** [Javadoc] → `static boolean addArcherTrigger(Item item) throws ReflectiveOperationException`
  > Adds {@code item} to the default {@code "Archer:Bow"} triggers, leaving an entry the config already made
  > (a trigger, or "-" to keep it out) as it is.
  >
  > @return true when it was added

### `TradeStagesCompat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/TradeStagesCompat.java`

- **L38-L38** [Javadoc] → `public static void label(EntityVillager villager)`
  > Writes TradeStages Legacy's labels onto every trade this villager has.

### `VillageNamesCompat`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/VillageNamesCompat.java`

- **L25-L25** [Javadoc] → `private final Map<EntityVillager, int[]> before`
  > A jobless villager as it was before the other mods saw it join: career id and career level.
- **L35-L38** [Javadoc] → `public void beforeOthers(EntityJoinWorldEvent event)`
  > HIGH, not HIGHEST: this mod's own HIGHEST handlers run first, so a cured villager already has its
  > old trades back (Zombification) and is not mistaken for a jobless one. Village Names acts at NORMAL.
- **L73-L73** [Javadoc] → `public void beforeUpdate(LivingEvent.LivingUpdateEvent event)`
  > Before Village Names' own villager update (NORMAL), which is where it reworks trade lists.
- **L81-L81** [Javadoc] → `public void beforeInteract(PlayerInteractEvent.EntityInteract event)`
  > Its right-click handler runs the same rework.
- **L89-L89** [Javadoc] → `private Capability<?> skin`
  > Village Names' ModularSkin capability and its level accessors; resolved on first use, null if not found.
- **L95-L95** [Javadoc] → `private void markTradesModern(EntityVillager villager)`
  > Raises Village Names' stored profession level to the villager's career level, so it leaves the trades alone.
- **L127-L127** [Javadoc] → `private static boolean jobless(EntityVillager villager)`
  > @return true for a villager this mod keeps without trades: out of work, a nitwit, or a child

### `VillagerAccess`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/compat/VillagerAccess.java`

- **L16-L16** [Javadoc] → `private static Field buyingList`
  > {@code private MerchantRecipeList buyingList} - the villager's live trade list.
- **L20-L23** [Javadoc] → `private static Field timeUntilReset`
  > {@code private int timeUntilReset} - vanilla's countdown to its own restock. We read it so
  > we can stay out of the way while vanilla is already mid-restock, and never write it.
- **L27-L30** [Javadoc] → `private static Field careerLevel`
  > {@code private int careerLevel} - which tier of trades the villager has unlocked. Read to
  > work out how much experience a trade should be worth; never written.
- **L34-L34** [Javadoc] → `private static Field careerId`
  > {@code private int careerId} - which career within the profession the villager took.
- **L38-L42** [Javadoc] → `private static Field needsInitilization`
  > {@code private boolean needsInitilization} (vanilla's spelling) - vanilla's flag for "add the
  > next tier of trades when the reset countdown expires". Cleared so tiers unlock on level-up
  > rather than on restock.
- **L46-L46** [Javadoc] → `private static java.lang.reflect.Method populateBuyingList`
  > {@code private void populateBuyingList()} - appends the next career tier's trades.
- **L50-L50** [Javadoc] → `private static Field careersField`
  > {@code private List<VillagerCareer> careers} on VillagerProfession.
- **L54-L54** [Javadoc] → `private static boolean initialised`
  > Set once {@link #init()} has run, whatever the outcome, so we only probe once.
- **L57-L57** [Javadoc] → `private static boolean available`
  > True when every field we need resolved. When false the mod disables itself.
- **L63-L70** [Javadoc] → `public static void init()`
  > Resolves the field handles. Safe to call more than once; only the first call does work.
  >
  > <p>Both MCP names and SRG names are attempted. In a dev workspace fields carry their MCP
  > names ({@code buyingList}); in a shipped jar running against a reobfuscated client they
  > carry SRG names ({@code field_70963_i}). ReflectionHelper takes the candidates in order and
  > returns the first that resolves, which is what makes one build work in both environments.
- **L97-L97** [Javadoc] → `public static boolean isAvailable()`
  > @return true when reflection succeeded and the mod may safely operate.
- **L114-L122** [Javadoc] → `public static MerchantRecipeList getBuyingList(EntityVillager villager)`
  > @return the villager's live trade list, or null if it has not been built yet.
  >
  > <p>Deliberately does <em>not</em> call {@code populateBuyingList()} to force one into
  > existence. A villager only builds its list the first time a player opens its GUI, and
  > building it early would hand every villager in every loaded chunk a trade list it may
  > never need - both a memory cost and a behaviour change other mods could notice. A villager
  > with no list has nothing to restock, so we skip it and check again next time.
- **L135-L141** [Javadoc] → `public static boolean isVanillaResetPending(EntityVillager villager)`
  > @return true when vanilla's own restock countdown is running.
  >
  > <p>Vanilla arms this for 40 ticks after a lucky trade and then re-enables disabled recipes
  > and levels the villager's career up. We hold off while it runs so the two systems never
  > restock the same villager on the same tick.
- **L165-L179** [Javadoc] → `public static boolean clearPendingTierUnlock(EntityVillager villager)`
  > Clears vanilla's "unlock the next tier on the next restock" flag.
  >
  > <p>This is what decouples trade unlocking from restocking. Vanilla arms the flag inside
  > {@code useRecipe} and, forty ticks later, calls {@code populateBuyingList()} - which bumps the
  > career level and appends a whole new tier of trades. That is 1.12.2's entire progression
  > model, and it runs on trade volume alone, so a villager gains tiers simply by being traded
  > with. With a 1.14-style experience level also in play the two fight: the villager unlocks
  > master trades while still reading as Novice.
  >
  > <p>Clearing the flag leaves the rest of vanilla's reset intact - the regeneration effect still
  > plays - while the tier unlock moves to {@link #unlockTier}, driven by experience.
  >
  > @return true if the flag was set and has now been cleared
- **L195-L207** [Javadoc] → `public static void cancelPendingReset(EntityVillager villager)`
  > Stops vanilla's post-trade reset from firing at all.
  >
  > <p>1.12.2 and 1.14 share the same reset block - count down, then unlock a tier and apply a
  > regeneration effect - but arm it on completely different conditions. 1.14 arms it only when
  > the villager can actually level up, which is why the regeneration particles read as a
  > level-up cue there. 1.12.2 arms it on an ordinary trade, so the same particles fire after
  > trades that changed nothing.
  >
  > <p>Zeroing the countdown skips the whole block, because vanilla guards it with
  > {@code timeUntilReset > 0}. The flag is cleared too, so nothing is left armed if a tick is
  > ever missed. The level-up cue is then applied deliberately, only on a real level-up.
- **L223-L237** [Javadoc] → `public static void unlockTier(EntityVillager villager, int tier)`
  > Appends the trades for one career tier, as a level-up would in 1.14.
  >
  > <p>Works by setting the career level to one below the target and invoking vanilla's own
  > {@code populateBuyingList()}, which increments it and then appends
  > {@code getCareer(id).getTrades(careerLevel - 1)}. Going through vanilla's method rather than
  > building trades directly means careers registered by other mods are picked up exactly as they
  > intend, with no knowledge of them needed here.
  >
  > <p>A tier of 1 is passed through as a career level of 0, which sends vanilla down its
  > first-time branch: it picks a career and populates tier one. That is precisely what should
  > happen for a villager that has never traded.
  >
  > @param tier the tier to unlock, 1 to 5
- **L250-L255** [Javadoc] → `public static int getCareerId(EntityVillager villager)`
  > @return the villager's career id, or 0 if it cannot be read.
  >
  > <p>Identifies which career within a profession the villager took - a librarian versus a
  > cartographer, say. Stored one-based, with 0 meaning "not yet assigned".
- **L267-L277** [Javadoc] → `public static int getCareerLevel(EntityVillager villager)`
  > @return the villager's career level counter, or 1 if it cannot be read.
  >
  > <p><b>This is not a tier.</b> {@code populateBuyingList()} increments it on every call and
  > only then asks the career for that level's trades - and the call happens on every restock,
  > whether or not any trades remain to unlock. On a long-lived villager it climbs far past the
  > number of tiers its career actually defines, so it says how many times a villager has
  > restocked rather than how far it has progressed. Deriving a trade's tier from it produces
  > wildly inflated values; use the trade's position in the list instead, which is what
  > {@link com.canoestudio.retrofuturevillageandpillage.trade.TradeTier} does.
- **L289-L295** [Javadoc] → `public static void setCareerId(EntityVillager villager, int id)`
  > Sets which career within its profession a villager follows.
  >
  > <p>Zero means none, which 1.12.2 uses for a villager that has not built a trade list yet and
  > which this mod reuses to mean unemployed - there is no equivalent of 1.14's NONE profession to
  > borrow, and a career of zero already renders and behaves as "no job".
- **L307-L307** [Javadoc] → `public static void setCareerLevel(EntityVillager villager, int level)`
  > Sets the career level counter, used to reset progression when a villager changes job.
- **L319-L325** [Javadoc] → `public static void clearBuyingList(EntityVillager villager)`
  > Throws away a villager's trades so they are rebuilt for its new job.
  >
  > <p>Setting the list to null rather than emptying it is deliberate: vanilla treats null as "not
  > built yet" and repopulates on the next request, whereas an empty list is taken at face value
  > and the villager would offer nothing forever.
- **L337-L337** [Javadoc] → `public static void setBuyingList(EntityVillager villager, MerchantRecipeList list)`
  > Replaces a villager's trade list outright.
- **L349-L355** [Javadoc] → `public static java.util.List<VillagerRegistry.VillagerCareer> getCareers( VillagerRegistry.VillagerProfession profession)`
  > @return every career a profession offers, in registration order.
  >
  > <p>The list is private and {@code getCareer} is no substitute: given an id it does not know,
  > it returns the first career rather than failing, so probing it cannot discover where the list
  > ends. Reading the list directly is the only way to enumerate them or to find one by name.
- **L371-L384** [Javadoc] → `public static boolean resetUses(MerchantRecipe recipe)`
  > Clears a recipe's use count, the 1.12.2 equivalent of 1.14's {@code MerchantOffer.resetUses}.
  >
  > <p>{@link MerchantRecipe} tracks uses in a private {@code toolUses} field and offers
  > {@code incrementToolUses()} but no way to decrease it - vanilla never needed one, because
  > vanilla restocks by <em>raising</em> maxTradeUses instead. Raising it is the wrong shape
  > here: it makes the cap drift upward every restock, so a villager traded with for long
  > enough ends up with effectively unlimited stock. Instead we round-trip the recipe through
  > its own NBT, which is public on both sides, and zero the use count on the way through.
  > That leaves maxTradeUses exactly where the recipe's author - vanilla or another mod - set
  > it, which is what keeps trades from inflating.
  >
  > @return true if the recipe was reset.

### `CrossbowAdvancements`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/CrossbowAdvancements.java`

- **L26-L26** [Javadoc] → `private static final Map<UUID, Kills> KILLS`
  > Each player's latest shot, and what it has killed.

### `CrossbowContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/CrossbowContent.java`

- **L33-L33** [Javadoc] → `private static final int ARROW_ID`
  > Network ids within this mod; the pillager and ravager have 100 and 101.
- **L50-L50** [Javadoc] → `public static boolean enabled()`
  > @return true if this mod adds the crossbow in this game - fixed for the whole session
- **L62-L62** [Javadoc] → `public static int level(@Nullable Enchantment enchantment, net.minecraft.item.ItemStack stack)`
  > @return the level of one of this mod's crossbow enchantments on a stack, 0 when it has none
- **L80-L83** [Javadoc] → `public static void remapEnchantments(RegistryEvent.MissingMappings<Enchantment> event)`
  > These enchantments go by vanilla's ids ({@code minecraft:quick_charge}), as current Java lists them: a world saved
  > with this mod's old ids keeps its enchanted items.

### `EntityCrossbowArrow`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/EntityCrossbowArrow.java`

- **L13-L13** [Javadoc] → `public class EntityCrossbowArrow extends EntityTippedArrow implements Piercing.Arrow`
  > An arrow or tipped arrow from a crossbow: vanilla's, able to pierce. See {@link Piercing}.

### `EntityCrossbowFirework`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/EntityCrossbowFirework.java`

- **L137-L137** [Javadoc] → `private RayTraceResult findHit()`
  > What lies between here and where it will be next tick: the nearest living thing, else a block.
- **L180-L180** [Javadoc] → `private void dealExplosionDamage()`
  > Vanilla's {@code dealExplosionDamage}, credited to the shooter.

### `EntityCrossbowSpectralArrow`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/EntityCrossbowSpectralArrow.java`

- **L13-L13** [Javadoc] → `public class EntityCrossbowSpectralArrow extends EntitySpectralArrow implements Piercing.Arrow`
  > A spectral arrow from a crossbow: vanilla's, able to pierce. See {@link Piercing}.

### `ItemCrossbow`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/ItemCrossbow.java`

- **L44-L44** [Javadoc] → `private static final float ARROW_SPEED`
  > Arrow and rocket speeds, and the spread of 1.14's crossbow.
- **L122-L127** [Javadoc] → `private static int drawNeeded(ItemStack stack, EntityLivingBase user)`
  > How long {@code user} must draw before a release loads the crossbow: the charge time, except for
  > another mod's fake player (LittleMaidReengaged's maids). Those draw and release on their own
  > timer, as they would a bow (a maid releases after 16 ticks, short of the 25 a crossbow takes),
  > so any draw loads it, and their next use fires it.
- **L137-L137** [Javadoc] → `public EnumAction getItemUseAction(ItemStack stack)`
  > The bow's pose while drawing, the nearest 1.12.2 has to 1.14's own.
- **L148-L148** [Javadoc] → `public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged)`
  > Loading and firing change the stack's tags; neither should look like swapping items.
- **L154-L154** [Javadoc] → `public static int chargeTicks(ItemStack stack)`
  > 1.14's {@code getChargeTime}: 25 ticks, five fewer for each level of Quick Charge.
- **L166-L169** [Javadoc] → `private static ItemStack findAmmo(EntityLivingBase user)`
  > 1.14's ammunition: an arrow or rocket in either hand, else the first arrow in the inventory.
  > Rockets are only ever taken from a hand.
- **L189-L189** [Javadoc] → `private static boolean load(EntityLivingBase user, ItemStack crossbow)`
  > Takes one piece of ammunition (none in creative) and loads it, three times over with Multishot.
- **L253-L253** [Javadoc] → `private static void fire(World world, EntityLivingBase shooter, ItemStack crossbow, float speed, float inaccuracy)`
  > 1.14's {@code fireProjectiles}: everything loaded, the second and third ten degrees either side.
- **L299-L302** [Javadoc] → `public static EntityArrow arrow(World world, EntityLivingBase shooter, ItemStack crossbow, ItemStack ammo)`
  > An arrow of the kind loaded. Vanilla's three kinds are this mod's own subclasses, which know how
  > to pierce; another mod's arrow is made by its own item and flies as it always does.
- **L325-L328** [Javadoc] → `private static Vec3d spread(EntityLivingBase shooter, float angle)`
  > Where the shooter is looking, turned by an angle about the shooter's own up - so a multishot's
  > side arrows spread across the crosshair however steeply it is aimed, as 1.14's do.
- **L339-L339** [Javadoc] → `private static Vec3d direction(float pitch, float yaw)`
  > {@code Entity.getVectorForRotation}, which is protected.
- **L348-L348** [Javadoc] → `private static float[] pitches(Random random)`
  > 1.14's three shot pitches: the middle at 1, the sides a little higher, one more than the other.

### `Piercing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/Piercing.java`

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
- **L81-L85** [Javadoc] → `private void hitNextOnPath()`
  > An arrow covers three blocks a tick, and stops looking once it has hit something; so one that has
  > just gone through a target would sail past the next one if it stood within the same tick's
  > flight. 1.14 keeps looking along the rest of the path, and so does this.
- **L107-L110** [Javadoc] → `Entity findEntityOnPath(Vec3d start, Vec3d end)`
  > {@code EntityArrow.findEntityOnPath}, passing over anything already pierced. Without piercing
  > the arrow's own is used.

### `ShieldPass`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/crossbow/ShieldPass.java`

- **L9-L9** [Javadoc] → `private static final String USE_COUNT`
  > {@code EntityLivingBase.activeItemStackUseCount}, protected.
- **L22-L22** [Javadoc] → `static ShieldPass lower(Entity entity)`
  > Lowers the target's shield for one hit, if it has one up.

### `VillagerTradeData`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/data/VillagerTradeData.java`

- **L10-L10** [Javadoc] → `private static final String ROOT`
  > Our private compound inside the entity's ForgeData tag.
- **L27-L27** [Javadoc] → `private static final int TAG_COMPOUND`
  > NBT type ids, used with hasKey to distinguish "absent" from "present and zero".
- **L34-L39** [Javadoc] → `/** * @return this mod's compound on the villager, creating it if this is the first write * * <p>Shared rather than reimplemented. Four classes across three packages keep state on the same * villa`
  > @return this mod's compound on the given villager, creating it on first use.
  >
  > <p>{@code getEntityData()} returns the live ForgeData tag, so mutating the compound we put
  > inside it writes through to the entity without a further set call.
- **L40-L46** [Javadoc] → `public static NBTTagCompound root(EntityVillager villager)`
  > @return this mod's compound on the villager, creating it if this is the first write
  >
  > <p>Shared rather than reimplemented. Four classes across three packages keep state on the same
  > villager, and each used to carry its own copy of this - agreeing by coincidence rather than by
  > construction, with four places to get the tag name or the type id wrong.
- **L73-L82** [Javadoc] → `public static long getLastRestock(EntityVillager villager)`
  > @return the game time of the last restock, or {@link Long#MIN_VALUE} for a villager that has
  > never restocked.
  >
  > <p>The sentinel matters. Returning 0 for a fresh villager would mean "restocked at world
  > creation", which on an old world is far enough in the past to read as eligible - correct by
  > accident. On a brand new world it would read as "restocked this second" and lock a villager
  > out of its first restock for two minutes. MIN_VALUE is unambiguously "never", so the first
  > restock is always allowed.
- **L100-L100** [Javadoc] → `public static long getLastDayCheck(EntityVillager villager)`
  > @return the last observed world time, or -1 if we have never checked this villager.
- **L110-L110** [Javadoc] → `public static boolean isDemandRepaired(EntityVillager villager)`
  > @return true if this villager's demand has been checked over after the 0.49 catch-up bug.
- **L129-L139** [Javadoc] → `public static int getAppliedLevel(EntityVillager villager)`
  > @return the level currently in effect, or -1 for a villager not yet seen.
  >
  > <p>Deliberately separate from experience. Experience accrues the moment a trade completes, but
  > the level it earns is not applied until the player closes the trade screen - so this is what
  > the rank and the unlocked trades follow, while experience runs ahead of it.
  >
  > <p>Also distinct from the villager's career level, which vanilla increments on every restock
  > whether or not anything unlocked. The -1 case marks a villager seen for the first time, which
  > adopts its existing trades rather than levelling from scratch.
- **L149-L155** [Javadoc] → `public static long getLevelUpAt(EntityVillager villager)`
  > @return the game time a pending level-up is due to land, or -1 if none is scheduled.
  >
  > <p>A level-up waits out a short countdown after the trade screen closes rather than landing
  > the instant it shuts, which is what both vanilla versions do with {@code timeUntilReset}.
  > Persisted so the pause survives the chunk unloading in between.
- **L165-L165** [Javadoc] → `public static void clearLevelUpAt(EntityVillager villager)`
  > Cancels a scheduled level-up, for when the villager is no longer eligible for one.
- **L172-L178** [Javadoc] → `public static int getBaseCount(EntityVillager villager, String key)`
  > @return the trade's recorded base buy count, or -1 if we have not seen this trade before.
  >
  > <p>Recording the base is what makes demand pricing idempotent. The adjusted price is always
  > computed from this value, never from the trade's current count - otherwise each adjustment
  > would compound on the last and prices would run away within a few restocks.
- **L192-L197** [Javadoc] → `public static int getSecondBaseCount(EntityVillager villager, String key)`
  > @return the base count of the trade's <em>second</em> cost stack, or -1 if never recorded.
  >
  > <p>Kept under its own name so it can never be mistaken for a first-stack figure - see
  > {@code PriceEngine.pricedStack} for which trades are priced on their second stack.
- **L207-L207** [Javadoc] → `public static boolean hasDemand(EntityVillager villager, String key)`
  > @return true if this trade has a demand figure at all, as opposed to never having been seen
- **L228-L238** [Javadoc] → `public static void pruneTrades(EntityVillager villager, Set<String> liveKeys)`
  > Drops stored state for trades the villager no longer offers.
  >
  > <p>Without this the Trades compound only ever grows. A villager's trade list is normally
  > small and stable, but it is not guaranteed to be: vanilla appends a tier of trades on every
  > career level-up, and a mod that generates trades with varying NBT - RLCraft Villager Tomes
  > hands villagers player-chosen enchanted books - can produce a different key each time. Pruning
  > on restock keeps the saved data proportional to what the villager actually offers.
  >
  > @param liveKeys the keys of the trades currently in the villager's buying list

### `VillagerTypes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/data/VillagerTypes.java`

- **L21-L21** [Javadoc] → `public static final String[] NAMES`
  > 1.14's types, in its order. The index is what goes over the network.
- **L26-L26** [Javadoc] → `public static String of(EntityVillager villager)`
  > @return this villager's type, settling it from the biome it stands in if it has none yet
- **L37-L37** [Javadoc] → `public static int indexOf(EntityVillager villager)`
  > @return the index of this villager's type, for the network
- **L48-L48** [Javadoc] → `public static String forBaby(EntityVillager parent, EntityVillager mate, Random random)`
  > 1.14's rule for a baby: the biome it is born in half the time, otherwise a parent's type.
- **L66-L72** [Javadoc] → `public static String forBiome(Biome biome)`
  > Classifies a biome into one of 1.14's seven villager types.
  >
  > <p>Done by biome class and temperature rather than by name, so biomes from other mods - and
  > Dregora and Biomes O' Plenty add a great many - land somewhere sensible instead of all
  > defaulting to plains.
- **L130-L130** [Javadoc] → `public void onJoin(EntityJoinWorldEvent event)`
  > Settles the type of every villager as it enters a server world, before anyone can see it.

### `BlockFloraFlower`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/BlockFloraFlower.java`

- **L12-L12** [Javadoc] → `private static final AxisAlignedBB SHAPE`
  > 1.14's flower shape: x and z 5 to 11, y 0 to 10, in sixteenths.
- **L26-L26** [Javadoc] → `public EnumOffsetType getOffsetType()`
  > Flowers sit off-center in their block, as 1.12.2's own do.

### `BlockFloraPot`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/BlockFloraPot.java`

- **L29-L29** [Javadoc] → `private static final AxisAlignedBB SHAPE`
  > 1.12.2's pot shape: six pixels square, six tall.
- **L42-L42** [Javadoc] → `public Block getFlower()`
  > @return the flower this pot holds
- **L73-L76** [Javadoc] → `public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)`
  > 1.14's {@code FlowerPotBlock.onBlockActivated}: holding a pottable plant does nothing to a full
  > pot; holding anything else takes the flower out.
- **L115-L115** [Javadoc] → `public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune)`
  > The pot and the flower, as 1.14's loot table for every potted plant.
- **L123-L123** [Javadoc] → `public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player)`
  > Pick block gives the flower, as in 1.14.

### `BlockWitherRose`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/BlockWitherRose.java`

- **L22-L22** [Javadoc] → `private static final int WITHER_TICKS`
  > 1.14's Wither duration on contact, in ticks.
- **L38-L41** [Javadoc] → `private static boolean isImmune(EntityLivingBase living)`
  > The wiki's three immune mobs. 1.14 gives wither skeletons a potion immunity 1.12.2's do not
  > have, so they, the Wither and the dragon are named here.
- **L70-L70** [Javadoc] → `public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand)`
  > 1.14's smoke: up to three puffs a tick, from around the stem.

### `FloraContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraContent.java`

- **L49-L49** [Javadoc] → `private static final List<Item> ITEMS`
  > Every item this class registered, for the client to give models to.
- **L52-L52** [Javadoc] → `private static final List<Block> BLOCKS`
  > Every block that is drawn from a model, for the same reason.
- **L58-L58** [Javadoc] → `public static boolean enabled()`
  > @return true if stream F's content is registered in this game
- **L63-L63** [Javadoc] → `public static List<Item> items()`
  > @return the items registered here, in registration order. Empty when switched off.
- **L68-L68** [Javadoc] → `public static List<Block> blocks()`
  > @return the blocks registered here. Empty when switched off.

### `FloraFutureMc`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraFutureMc.java`

- **L34-L34** [Javadoc] → `public static boolean oursHidden()`
  > @return true if this mod's flowers, dyes and stew are the hidden half
- **L40-L40** [Javadoc] → `public static boolean theirsHidden()`
  > @return true if Future MC's copies are the hidden half
- **L46-L46** [Javadoc] → `public static List<ItemStack[]> pairs()`
  > @return {ours, theirs} for every item both mods have; empty without Future MC
- **L86-L86** [Javadoc] → `public static List<ItemStack> hiddenStacks()`
  > @return the stacks to keep out of JEI
- **L98-L103** [Javadoc] → `public static void onRecipes(RegistryEvent.Register<IRecipe> event)`
  > Hides one half of each pair from the creative menu, removes the hidden half's recipes and adds
  > the conversion recipes.
  >
  > <p>Lowest priority: every mod's items and recipes are registered by now, this mod's included.

### `FloraRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraRecipes.java`

- **L60-L60** [Javadoc] → `static final ResourceLocation DARK_PRISMARINE`
  > Vanilla's dark prismarine recipe, its ink sac slot black dye instead (1.15).

### `FloraWorldGen`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FloraWorldGen.java`

- **L32-L32** [Javadoc] → `private static final int TRIES`
  > A patch's tries and spread, as 1.12.2's {@code WorldGenFlowers}.
- **L36-L43** [Javadoc] → `private static final int PLAINS_PATCHES`
  > Patches per chunk, as the 1.12.2 decorator's {@code flowersPerChunk} for these biomes, and the
  > share of them that are one of these flowers.
  >
  > <p>1.14 plains pick a cornflower for about one patch in six (two in three are poppy, bluet, oxeye
  > daisy or cornflower), which is also its 20 in 122 in the plains' bone meal list. Forests have two
  > patches, flower forests a hundred spread over eleven flowers.
- **L63-L63** [Javadoc] → `static void register()`
  > Registers the generator once. Called from block registration, before any world exists.
- **L99-L99** [Javadoc] → `private static void patches(World world, Random random, int centerX, int centerZ, Block flower, float expected)`
  > As many patches as {@code expected} on average: its whole part, and its fraction as a chance.
- **L110-L116** [Javadoc] → `private static void patch(World world, Random random, int centerX, int centerZ, Block flower)`
  > One patch, placed exactly as 1.12.2's decorator places a flower patch: from a random height
  > between the bottom of the world and 32 above the ground, each try moving at most three blocks up
  > or down. Most patches start too far from the ground to plant anything, and that is what keeps
  > vanilla's flowers as sparse as they are; dropping every try onto the surface made these flowers
  > several times as common as the rest.
- **L136-L136** [Javadoc] → `private static float[] chances(Biome biome)`
  > @return {cornflower, lily} patch chances for a biome
- **L182-L182** [Javadoc] → `public static void onWorldLoad(WorldEvent.Load event)`
  > Adds the flowers to bone meal's lists, once, when the first world loads.

### `FlowerPots`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/FlowerPots.java`

- **L67-L67** [Javadoc] → `static BlockFloraPot pottedFor(ItemStack stack)`
  > @return the potted block for a held flower of this package's, or null
- **L83-L85** [Javadoc] → `static boolean isPottable(ItemStack stack)`
  > @return true if a stack is a plant any flower pot takes: 1.12.2's own list, or this package's

### `GlobePattern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/GlobePattern.java`

- **L13-L13** [Javadoc] → `private static final String HASH`
  > 1.14's hash for the Globe.
- **L24-L27** [Javadoc] → `public static synchronized BannerPattern globe()`
  > @return the Globe pattern, adding it to the enum on first call; null when stream F is off
  > and no other mod has added one
- **L48-L48** [Javadoc] → `private static BannerPattern existing()`
  > A Globe another mod already added: by constant name, or by 1.14's texture name.

### `ItemLeatherHorseArmor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/ItemLeatherHorseArmor.java`

- **L16-L16** [Javadoc] → `public static final int DEFAULT_COLOR`
  > Leather's undyed color, as {@code ItemArmor} uses for leather armor.
- **L19-L19** [Javadoc] → `private static final int ARMOR_POINTS`
  > 1.14's protection for leather horse armor.
- **L30-L30** [Javadoc] → `public static synchronized HorseArmorType type()`
  > @return the horse armor type this item is, added to the enum on first call
- **L44-L44** [Javadoc] → `public String getHorseArmorTexture(EntityLiving wearer, ItemStack stack)`
  > None: the client layer draws it, tinted. See the class description.
- **L56-L56** [Javadoc] → `public static int getColor(ItemStack stack)`
  > @return the armor's color, or leather's own when undyed

### `ItemModernDye`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/ItemModernDye.java`

- **L23-L23** [Javadoc] → `public String oreName()`
  > @return the ore dictionary name 1.12.2's dye of this color is under, such as {@code dyeWhite}
- **L39-L39** [Javadoc] → `public boolean itemInteractionForEntity(ItemStack stack, EntityPlayer player, EntityLivingBase target, EnumHand hand)`
  > 1.12.2's {@code ItemDye.itemInteractionForEntity}: dyes an unsheared sheep that is another color.

### `ItemSuspiciousStew`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/ItemSuspiciousStew.java`

- **L25-L25** [Javadoc] → `public static ItemStack create(@Nullable Potion effect, int ticks)`
  > @return a stew carrying one effect
- **L34-L34** [Javadoc] → `public static void addEffect(ItemStack stack, Potion effect, int ticks)`
  > 1.14's {@code SuspiciousStewItem.addEffect}: appends one entry to the list.
- **L49-L49** [Javadoc] → `protected void onFoodEaten(ItemStack stack, World world, EntityPlayer player)`
  > Applies every listed effect, then hands back to {@code ItemFood} for the hunger itself.

### `LeatherHorseArmorDyeRecipe`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/LeatherHorseArmorDyeRecipe.java`

- **L42-L42** [Javadoc] → `private static ItemStack armor(InventoryCrafting inv)`
  > @return the one leather horse armor in the grid, if the rest is all dyes and there is at least one
- **L65-L65** [Javadoc] → `static int mix(ItemStack armor, List<EnumDyeColor> dyes)`
  > {@code RecipesArmorDyes.getCraftingResult}'s arithmetic.

### `ModernDyeRecipe`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/ModernDyeRecipe.java`

- **L22-L22** [Javadoc] → `private static final Container NOBODY`
  > A grid needs a container to report changes to; this one has nobody to tell.
- **L51-L51** [Javadoc] → `private static InventoryCrafting substitute(InventoryCrafting inv)`
  > @return a copy of the grid with the new dyes swapped for 1.12.2's, or null if it holds none
- **L87-L87** [Javadoc] → `private static synchronized List<IRecipe> delegates()`
  > The three hand-written dye recipes, as registered - found by class, whatever they were named.

### `Mooshrooms`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/Mooshrooms.java`

- **L46-L46** [Javadoc] → `private static final Map<Entity, UUID> LAST_BOLT`
  > The last bolt that converted each mooshroom, so a lingering bolt converts it only once.
- **L49-L49** [Javadoc] → `private static Shearing shearing`
  > Where a brown mooshroom was just sheared, so the red mushrooms it drops can be made brown.
- **L60-L60** [Javadoc] → `public static boolean isBrown(Entity mooshroom)`
  > @return true if this mooshroom is brown. Correct on the client once it has been told.
- **L65-L65** [Javadoc] → `public static void setBrown(EntityMooshroom mooshroom, boolean brown)`
  > Makes a mooshroom brown or red, and tells everyone who can see it.
- **L77-L77** [Javadoc] → `public static void setBrownClient(Entity mooshroom, boolean brown)`
  > Client side: what the server said.
- **L98-L98** [Javadoc] → `public static boolean hasStew(Entity mooshroom)`
  > @return true if a brown mooshroom has eaten a flower it has not been milked for
- **L175-L183** [Javadoc] → `public static void onInteract(PlayerInteractEvent.EntityInteract event)`
  > Before the mooshroom's own {@code processInteract}, so a bowl on a brown mooshroom that has eaten
  > gives suspicious stew rather than mushroom stew.
  >
  > <p>The client does not know whether a mooshroom has eaten - only the server does - so on the
  > client every flower or bowl used on a brown adult is cancelled and left to the server, whose
  > reply puts the right stew in the player's hand. Forge sends the click to the server before the
  > client's event runs, so cancelling here loses nothing.
- **L288-L288** [Javadoc] → `private static final class Shearing`
  > A brown mooshroom that has just been sheared: where, and on which tick.
- **L311-L320** [Javadoc] → `public static void onJoinWorld(EntityJoinWorldEvent event)`
  > Turns a sheared brown mooshroom's red mushrooms brown.
  >
  > <p>Shearing is Forge's {@code IShearable}, which 1.12.2's mooshroom implements by removing
  > itself, spawning a cow in its place and handing back five red mushrooms for the shears to drop -
  > all in one call, the same tick, whichever shears did it. So the cow arriving where a brown
  > mooshroom has just been removed marks a shearing, and red mushrooms appearing beside it on the
  > same tick are its drop. Catching it here rather than at the shears is what covers dispensers and
  > other mods' shears too.

### `SignColor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/SignColor.java`

- **L15-L15** [Javadoc] → `private static final int[] TEXT_COLORS`
  > 1.14's {@code DyeColor} text colors, by 1.12.2 metadata (white first).
- **L26-L26** [Javadoc] → `public static EnumDyeColor get(TileEntity sign)`
  > @return the sign's dye color; black when it has never been dyed
- **L32-L32** [Javadoc] → `public static boolean set(TileEntity sign, EnumDyeColor color)`
  > @return true if the color changed
- **L46-L46** [Javadoc] → `public static int textColor(TileEntity sign)`
  > @return the RGB to draw this sign's text in, already darkened as 1.14 draws it
- **L59-L61** [Javadoc] → `private static EnumDyeColor parse(String name)`
  > 1.12.2 names light gray "silver"; 1.14 and this tag call it "light_gray". Both are read.

### `StewEffects`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/StewEffects.java`

- **L20-L20** [Javadoc] → `public static final class Entry`
  > One flower's entry.
- **L34-L34** [Javadoc] → `private static final List<Entry> ADDED`
  > Flowers added by other mods ({@link #add}), after this mod's.
- **L40-L40** [Javadoc] → `public static synchronized List<Entry> table()`
  > @return every flower's entry, 1.12.2's flowers first. Built on first use, once items exist.
- **L67-L75** [Javadoc] → `public static synchronized void add(ItemStack flower, Potion effect, int ticks)`
  > A later version's flower in suspicious stew (crafting, and a brown mooshroom fed it), for the backports that
  > add one: call it once the flower's item exists, before recipes register (an item registry event is right).
  > Reach it by reflection; it never changes shape.
  >
  > @param flower the flower's item stack (its metadata counts when the item has subtypes)
  > @param effect the effect
  > @param ticks  how long it lasts
- **L88-L88** [Javadoc] → `private static void ours(List<Entry> entries, @Nullable Block block, String name, Potion effect, int ticks)`
  > Our flower, and Future MC's of the same name when it is installed.
- **L99-L99** [Javadoc] → `public static Entry forStack(ItemStack stack)`
  > @return the entry for a held flower, or null if it is not a small flower with a stew effect

### `FloraClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/client/FloraClient.java`

- **L122-L122** [Javadoc] → `public static void acceptMooshroom(int entityId, boolean brown)`
  > Called with what the server says about a mooshroom's color.

### `RenderBrownMooshroom`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/flora/client/RenderBrownMooshroom.java`

- **L36-L36** [Javadoc] → `private static final class BrownMushrooms implements LayerRenderer<EntityMooshroom>`
  > {@code LayerMooshroomMushroom}, with brown mushrooms.

### `BerryBushGenerator`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/BerryBushGenerator.java`

- **L57-L57** [Javadoc] → `static boolean rare(Biome biome)`
  > @return true for snowy taigas and the vanilla giant ones, which get the rare rate
- **L72-L72** [Javadoc] → `static int patch(World world, Random random, int baseX, int baseZ)`
  > One 1.14 patch: a random column and a height up to twice the surface, then 64 tries around it.

### `BlockSweetBerryBush`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/BlockSweetBerryBush.java`

- **L36-L36** [Javadoc] → `private static final AxisAlignedBB SAPLING`
  > 1.14's shapes: a sprig at stage 0, almost a full block after.
- **L40-L43** [Javadoc] → `public static final DamageSource THORNS`
  > The damage the thorns deal. Its death message is 1.14's ("was poked to death by a sweet berry
  > bush"), under {@code death.attack.sweetBerryBush}.
- **L139-L144** [Javadoc] → `public static ItemStack pickForFox(World world, BlockPos pos, IBlockState state, boolean mouthEmpty)`
  > Picks a bush the way a fox does: some berries straight to {@code mouth} if it is empty, the rest
  > on the ground.
  >
  > @return what is left for the mouth to take, possibly empty
- **L166-L166** [Javadoc] → `public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune)`
  > 1.14's loot table: 2-3 berries when ripe, 1-2 at stage 2, Fortune adding 0 to its level.
- **L209-L212** [Javadoc] → `public PathNodeType getAiPathNodeType(IBlockState state, IBlockAccess world, BlockPos pos, @Nullable EntityLiving entity)`
  > Every mob but a fox treats a bush as somewhere that hurts (impassable) and the ground next to one
  > as risky; a fox treats it as open ground.
- **L221-L221** [Javadoc] → `public boolean canPlaceBlockAt(World world, BlockPos pos)`
  > The bush grows on grass, dirt, podzol, coarse dirt and farmland, as {@link BlockBush} allows.
- **L228-L228** [Javadoc] → `public boolean canGrowOn(IBlockState ground)`
  > @return true if a bush can stand on this block: grass, any dirt, or farmland

### `EntityFox`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/EntityFox.java`

- **L64-L64** [Javadoc] → `static final byte EATING_EVENT`
  > Entity event: crumbs of the held food, while it is being eaten.
- **L67-L67** [Javadoc] → `public enum Type`
  > Red or snow: the color of the coat, and whether fish or land prey comes first.
- **L97-L97** [Javadoc] → `private EntityAIBase landTarget`
  > Hunting chickens and rabbits; added at a priority that depends on the type.
- **L99-L99** [Javadoc] → `private EntityAIBase fishTarget`
  > 1.14's fish and baby turtle targets ({@code fishTargetGoal}, {@code turtleEggTargetGoal}).
- **L126-L132** [Javadoc] → `protected void initEntityAI()`
  > 1.14's goals, in 1.14's order. The hunting target goal is added separately (see
  > {@link #setTargetGoals}) because its priority depends on the type, which is not known yet.
  >
  > <p>This runs from the entity constructor, before this class's own fields are initialized, so it
  > must not depend on any of them.
- **L161-L165** [Javadoc] → `private void setTargetGoals()`
  > Adds the hunting goal at the type's priority: before anything else for a red fox, after fish for
  > a snow fox. Never called from a goal - only from spawning, loading and the entity tick before
  > any goal runs - since changing the goal list while it is being walked deletes the entity.
- **L223-L223** [Javadoc] → `static final class GroupData implements IEntityLivingData`
  > A spawned group shares one type, and every fox after the first two is a cub.
- **L233-L233** [Javadoc] → `protected void setEquipmentBasedOnDifficulty(DifficultyInstance difficulty)`
  > One fox in five spawns holding something.
- **L257-L260** [Javadoc] → `public boolean getCanSpawnHere()`
  > Current Java's ground: grass, snow, podzol, coarse dirt (and, since 1.12.2 makes them one block,
  > plain dirt), in light above 8.
- **L376-L376** [Javadoc] → `boolean canHoldItem(ItemStack stack)`
  > Whether this item is worth taking: anything when the mouth is empty, food over non-food otherwise.
- **L401-L401** [Javadoc] → `void takeInMouth(ItemStack stack)`
  > Puts a stack from a bush straight into the mouth.
- **L406-L406** [Javadoc] → `private void spitOut(ItemStack stack)`
  > Spits the held item out in front, where it cannot be picked up again for two seconds.
- **L422-L422** [Javadoc] → `protected void dropEquipment(boolean wasRecentlyHit, int lootingModifier)`
  > Whatever is in the mouth always drops on death, however it got there.
- **L484-L487** [Javadoc] → `public boolean attackEntityAsMob(Entity target)`
  > 1.14's {@code MobEntity.attackEntityAsMob}: the held item's Sharpness (and the like), Knockback and Fire Aspect
  > count, as for any mob holding a weapon.
- **L515-L515** [Javadoc] → `public void setAttackTarget(@Nullable EntityLivingBase target)`
  > Losing its target ends a fox's defense of its player.
- **L524-L524** [Javadoc] → `public void fall(float distance, float damageMultiplier)`
  > Foxes take fall damage from 5 blocks rather than 3.
- **L545-L545** [Javadoc] → `public void playLivingSound()`
  > The screech carries: twice the volume of the other sounds.
- **L680-L680** [Javadoc] → `void clearStates()`
  > Back to standing: every state off, as when a goal that used one ends.
- **L690-L690** [Javadoc] → `boolean canMove()`
  > A sleeping, sitting or face-planted fox stays where it is.
- **L710-L710** [Javadoc] → `public float getHeadRollAngle(float partialTicks)`
  > The head's tilt while interested, in radians.
- **L721-L721** [Javadoc] → `static final class LookHelper extends EntityLookHelper`
  > 1.14's look control: none while asleep; a pounce keeps its own pitch.
- **L743-L743** [Javadoc] → `static final class MoveHelper extends EntityMoveHelper`
  > 1.14's move control: a fox that cannot move does not.
- **L760-L763** [Javadoc] → `static boolean isPathClear(EntityFox fox, EntityLivingBase target)`
  > Whether nothing solid stands between this fox and its prey, checked at six points along the way
  > and three blocks up at each - the room a pounce's arc needs.

### `FoxContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxContent.java`

- **L40-L40** [Javadoc] → `private static final int FOX_ID`
  > Network id within this mod; the plan in docs/V14_COMPLETION_PLAN.md gives foxes 108.
- **L43-L43** [Javadoc] → `private static final int EGG_BASE`
  > 1.14's spawn egg colors.
- **L54-L54** [Javadoc] → `private static final Map<Biome, Boolean> FOX_BIOMES`
  > Every biome foxes were added to, and whether its foxes are snow foxes. Filled in {@link #init}.
- **L60-L60** [Javadoc] → `public static boolean registered()`
  > @return true if this mod's foxes and berries are registered in this game - fixed for the session
- **L65-L68** [Javadoc] → `public static boolean live()`
  > @return true if this mod's copies are the ones in use: its bushes generate, its foxes spawn and
  > its berries are listed
- **L74-L74** [Javadoc] → `public static Item futureMcBerries()`
  > @return Future MC's berries, or null when it is not installed or has them switched off
- **L80-L83** [Javadoc] → `public static Item berries()`
  > @return the sweet berries everything else should use - trades, village fields - or null when no
  > mod adds any
- **L93-L93** [Javadoc] → `public static Block berryBush()`
  > @return the bush that goes with {@link #berries()}, or null
- **L103-L103** [Javadoc] → `public static boolean isBerries(net.minecraft.item.ItemStack stack)`
  > @return true for either mod's sweet berries, or anything in the ore dictionary as them
- **L120-L120** [Javadoc] → `public static Set<Item> hiddenItems()`
  > @return items JEI and the creative menu should not show: the hidden half of each duplicate
- **L136-L136** [Javadoc] → `public static SoundEvent sound(String name)`
  > @return the sound under this short name: fox.ambient as "ambient", the bush's as "bushBreak", ...
- **L207-L211** [Javadoc] → `private static void ensureSounds()`
  > Block registration runs before sound registration, but the bush wants its sounds in its
  > constructor. Creating the events early and registering the same objects later is fine: a
  > {@link SoundEvent} is only a name until the sound registry holds it.
- **L227-L227** [Javadoc] → `public static void init()`
  > From the mod's init: ore names, the composter, spawns and world generation.
- **L282-L282** [Javadoc] → `public static boolean isSnowy(Biome biome)`
  > @return true if foxes born in this biome are snow foxes
- **L287-L292** [Javadoc] → `static void removeDuplicateSpawns()`
  > Stops another mod's fox spawning naturally, when this mod's is the one kept.
  >
  > <p>Run at the first world load rather than at init, because Future MC adds its spawns in its own
  > init, which may come after this mod's.

### `FoxEvents`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxEvents.java`

- **L17-L24** [Javadoc] → `private static Entity pricking`
  > The entity a bush is hurting right now, for the length of that one call.
  >
  > <p>1.14 gives a player pricked by a bush its own scratchy hurt sound. 1.12.2 picks a player's hurt
  > sound without a hook, and plays it with no entity attached, so the only way to know a given
  > {@code entity.player.hurt} is the bush's is that it is played during the bush's damage call -
  > which runs on one thread, start to finish, before anything else can play a sound.
- **L33-L33** [Javadoc] → `static void hurtByThorns(Entity entity)`
  > Deals a bush's damage, with 1.14's hurt sound for players.

### `FoxGoals`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxGoals.java`

- **L61-L64** [Javadoc] → `static boolean alertable(EntityFox fox, EntityLivingBase other)`
  > What wakes a fox, or keeps it awake: anything within 12 blocks that is not another fox, a tamed
  > pet, a player it trusts, a sneaking or sleeping one, or one in creative or spectator mode.
- **L94-L94** [Javadoc] → `static boolean hasShelter(EntityFox fox)`
  > Somewhere to sleep: out of the sky, on ground an animal would walk on.
- **L100-L100** [Javadoc] → `static boolean stalkable(@Nullable Entity entity)`
  > Prey worth stalking: chickens and rabbits.
- **L107-L107** [Javadoc] → `static final class Float extends EntityAISwimming`
  > Swims, and drops every pose on entering water.
- **L123-L123** [Javadoc] → `static final class Faceplant extends EntityAIBase`
  > Two seconds with its face in the snow after a pounce lands in a snow layer.
- **L173-L176** [Javadoc] → `static final class Avoid<T extends Entity> extends EntityAIAvoidEntity<T>`
  > Running from players (that are not sneaking, not trusted, and not in creative or spectator),
  > untamed wolves and polar bears - unless the fox is defending its player.
- **L202-L202** [Javadoc] → `static final class StalkPrey extends EntityAIBase`
  > Walking up on prey, then crouching within 6 blocks, ready to pounce.
- **L259-L263** [Javadoc] → `static final class Pounce extends EntityAIBase`
  > The pounce: from a full crouch with nothing overhead, a leap of 0.9 up and 0.8 across toward the
  > prey, biting it on the way down if it is within 2 blocks. Landing in a snow layer face first
  > ends it in a face-plant. Cannot be interrupted once airborne.
- **L354-L357** [Javadoc] → `static final class Breed extends EntityAIBase`
  > Breeding on sweet berries, as {@code EntityAIMate} does, plus 1.14's trust: the cub trusts the
  > players who fed each parent.
- **L462-L465** [Javadoc] → `static final class SeekShelter extends EntityAIBase`
  > By day, a fox in the open looks for somewhere out of the sky within 10 blocks, every five seconds
  > - and at once in a thunderstorm. Not in a village, where foxes wander through at night instead.
- **L532-L532** [Javadoc] → `static final class Bite extends EntityAIAttackMelee`
  > The bite. Not from a sitting, sleeping, crouching or face-planted fox.
- **L563-L566** [Javadoc] → `static final class Sleep extends EntityAIBase`
  > Sleeping through the day: once standing still, with no sky overhead and nothing alarming within
  > 12 blocks, after a random wait of up to 7 seconds.
- **L641-L644** [Javadoc] → `static final class StrollThroughVillage extends EntityAIMoveThroughVillage`
  > Wandering through a village at night. 1.14 tries now and then rather than every tick, and so
  > does this - the underlying 1.12.2 goal plans a path each time it is asked.
- **L676-L682** [Javadoc] → `static final class EatBerries extends EntityAIMoveToBlock`
  > Walking to a ripe sweet berry bush within 12 blocks, sniffing on the way, and picking it after
  > two seconds there. Either mod's bush will do.
  >
  > <p>1.12.2's goal targets the block a mob stands on, so the destination is the ground under the
  > bush and the bush is the block above it.
- **L742-L742** [Javadoc] → `private ItemStack pickOther(World world, BlockPos at, IBlockState state, boolean mouthEmpty)`
  > The same picking, for another mod's bush with an {@code age} of 0 to 3.
- **L767-L767** [Javadoc] → `static int ripeAge(IBlockState state)`
  > @return a sweet berry bush's age, from either mod, or -1 for anything else
- **L790-L793** [Javadoc] → `static final class SearchForItems extends EntityAIBase`
  > Trotting over to an item within 8 blocks, now and then, when the mouth is empty and nothing is
  > chasing or being chased. Picking it up is the pick-up-loot check every mob has.
- **L852-L852** [Javadoc] → `static final class PerchAndSearch extends EntityAIBase`
  > Sitting down for a few seconds now and then, looking around.
- **L911-L918** [Javadoc] → `static final class DefendTrusted extends EntityAINearestAttackableTarget<EntityLivingBase>`
  > Going after whatever last hurt a trusted player (or any trusted mob), unless it is trusted itself.
  > Checked one tick in ten, and once per hit.
  >
  > <p>1.14 also asks that the attacker has hurt something lately. 1.12.2 only records that for
  > players - a mob's own attacks never set it - so here the hit on the trusted player is that
  > evidence, as it always is in 1.14 too.

### `FoxPrey`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/FoxPrey.java`

- **L20-L20** [Javadoc] → `private static final String POTION`
  > {@code ItemFood.potionId} and {@code potionEffectProbability}, private.
- **L46-L46** [Javadoc] → `public static void foodEffects(EntityLivingBase eater, ItemStack eaten)`
  > Gives a non-player eater what the food gives a player.

### `RenderFox`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/fox/client/RenderFox.java`

- **L40-L40** [Javadoc] → `static boolean newBaby(EntityFox fox)`
  > @return true when this fox draws 26.1's baby model

### `BedBreeding`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/BedBreeding.java`

- **L16-L16** [Javadoc] → `private static final int BED_RANGE`
  > How far from the child a bed may be and still count as its own.
- **L35-L40** [Javadoc] → `public static boolean hasFreeBed(EntityVillager villager)`
  > @return true if there is a bed near this villager that nobody has claimed
  >
  > <p>Counting claims rather than villagers, because a bed is spoken for by whoever claimed it -
  > a village of five villagers and five beds is full even if two of them are out in the fields.

### `BedInteraction`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/BedInteraction.java`

- **L18-L22** [Javadoc] → `private static final int BED_USED_TICKS`
  > How long a villager woken by its bed being used stays up before trying again. The current
  > game's sleep task waits 40 ticks after it ends: long enough for the player to take the bed
  > with a second click, after which the villager finds it occupied and gives it up.
- **L25-L25** [Javadoc] → `public void onEntityInteract(PlayerInteractEvent.EntityInteract event)`
  > Right-clicking a sleeping villager wakes it, as the wiki's Bed page describes, and never trades.
- **L41-L46** [Javadoc] → `public void onRightClickBlock(PlayerInteractEvent.RightClickBlock event)`
  > Right-clicking a bed a villager is asleep in wakes the villager, without the player lying down.
  >
  > <p>The click can land on either half of the bed and the sleeper is recorded against the head,
  > so a click on the foot is followed round to the other end before asking who is in it.
- **L69-L69** [Javadoc] → `private static BlockPos headOf(World world, BlockPos pos)`
  > @return the head half of the bed at this position, or null if it is not a bed.

### `EntityAIBabyPlay`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIBabyPlay.java`

- **L24-L24** [Javadoc] → `private static final Map<EntityVillager, EntityVillager> CHASING`
  > Who each baby is chasing, so the others can see a game of tag going on.
- **L44-L44** [Javadoc] → `public static boolean isPlayTime(World world)`
  > @return true during a baby's play hours
- **L103-L103** [Javadoc] → `private boolean choose()`
  > Picks what to play, with 1.14's weights; a chased baby always runs first.
- **L146-L146** [Javadoc] → `private EntityVillager pickPlaymate(List<EntityVillager> babies)`
  > Prefer whoever a few others are already chasing, so a group plays one game.

### `EntityAIBreedOnBeds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIBreedOnBeds.java`

- **L17-L17** [Javadoc] → `private static final int COURTSHIP`
  > The game's courtship: 275 ticks, plus up to 50 more.
- **L21-L21** [Javadoc] → `private static final double CLOSE_ENOUGH_SQ`
  > How close the pair has to stand, as the game has it: within the square root of 5.
- **L66-L66** [Javadoc] → `private static boolean ready(EntityVillager villager)`
  > Grown, off cooldown, fed, awake, not at work, and with a bed of its own.
- **L79-L79** [Javadoc] → `private static boolean atWork(EntityVillager villager)`
  > Employed villagers keep their work hours for work.

### `EntityAIGatherAtBell`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIGatherAtBell.java`

- **L21-L21** [Javadoc] → `private static final int SEARCH_RADIUS`
  > 1.14's meeting point search range.
- **L24-L24** [Javadoc] → `private static final int NEAR`
  > {@code StayNearPointTask}'s completion range: close enough to count as at the meeting.
- **L27-L27** [Javadoc] → `private static final int DRIFT`
  > {@code WorkTask}: how far from the bell a villager drifts, and how often it picks a new spot.
- **L31-L31** [Javadoc] → `private static final double MINGLE_FROM_BELL`
  > {@code CongregateTask}: within 4 of the bell, 1 in 100 per tick, a villager within ~5.7.
- **L36-L36** [Javadoc] → `private static final int SEARCH_COOLDOWN`
  > Ticks between bell searches when none was found, so a bell-less village costs almost nothing.
- **L39-L39** [Javadoc] → `private static final int MAX_FAILED_PATHS`
  > Path attempts that may fail before the villager gives the meeting up for the afternoon.
- **L61-L61** [Javadoc] → `public static boolean isGatherTime(World world)`
  > @return true during the afternoon gathering window
- **L152-L152** [Javadoc] → `private boolean walkToBell()`
  > Walks to within {@link #NEAR} of the bell, if any path gets that close.

### `EntityAIInteractWithDoors`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIInteractWithDoors.java`

- **L23-L23** [Javadoc] → `private static final double FORGET_BEYOND`
  > The game's {@code SKIP_CLOSING_DOOR_IF_FURTHER_AWAY_THAN}: a door this far behind is forgotten.
- **L26-L26** [Javadoc] → `private static final double HOLD_FOR_OTHERS_WITHIN`
  > The game's {@code MAX_DISTANCE_TO_HOLD_DOOR_OPEN_FOR_OTHER_MOBS}.
- **L31-L31** [Javadoc] → `private final Set<BlockPos> toClose`
  > Doors this villager opened or walked through and has not shut or forgotten yet.
- **L78-L78** [Javadoc] → `private void closeBehind(World world, BlockPos previous, BlockPos next)`
  > The game's {@code closeDoorsThatIHaveOpenedOrPassedThrough}.
- **L98-L98** [Javadoc] → `private boolean othersComingThrough(World world, BlockPos door)`
  > The game's {@code areOtherMobsComingThroughDoor}: another villager near it with the door next on its path.
- **L122-L122** [Javadoc] → `private static boolean isOpen(World world, BlockPos pos, IBlockState state)`
  > Reads the open flag from the lower half, which is where 1.12.2 keeps it.
- **L137-L137** [Javadoc] → `static boolean isWoodenDoor(@Nullable IBlockState state)`
  > @return true for the lower or upper half of a wooden door (the game's {@code WOODEN_DOORS} tag)

### `EntityAIShelterAtNight`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIShelterAtNight.java`

- **L14-L14** [Javadoc] → `private static final int SEARCH`
  > How far a villager will look for somewhere roofed.
- **L86-L90** [Javadoc] → `public static BlockPos findRoofed(EntityVillager villager)`
  > @return somewhere roofed within reach that this villager can actually walk to, or null
  >
  > <p>Also where a villager without a bed hides from a raid.
- **L110-L110** [Javadoc] → `private static boolean reaches(EntityVillager villager, BlockPos target)`
  > A path that actually gets there, not one that stops at the nearest wall.

### `EntityAISleep`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAISleep.java`

- **L13-L13** [Javadoc] → `private static final long TICKS_PER_DAY`
  > Ticks in a Minecraft day, for reading the clock.
- **L16-L21** [Javadoc] → `private static final double SLEEP_HEIGHT`
  > How high above the bed block a sleeping villager sits.
  >
  > <p>Vanilla lies a player at 0.6875; a villager is slightly taller and wants a touch more or
  > its legs hang through the mattress.
- **L24-L24** [Javadoc] → `private static final double BED_TOP`
  > How high a bed's collision box reaches - nine sixteenths - so a waking villager stands on it.
- **L27-L30** [Javadoc] → `private static final double SHOVED_OUT`
  > How far a sleeping villager may be shoved before it is out of bed, from 1.14's
  > {@code SleepAtHomeTask.shouldContinueExecuting}: {@code blockpos.withinDistance(pos, 1.14D)}.
- **L33-L33** [Javadoc] → `private static final double LOWEST`
  > And how far it may be pushed down before the same test calls it out of bed.
- **L36-L36** [Javadoc] → `private static final int SHOVED_COOLDOWN`
  > 1.14's pause before a villager turned out of bed may get back into one.
- **L39-L42** [Javadoc] → `private static final int NO_PATH_RETRY`
  > Ticks between path searches while no way to the bed is found at all. 1.14's walk task asks again
  > every tick; one search a second is the same behavior at a twentieth of the cost.
- **L49-L49** [Javadoc] → `private int repathIn`
  > Ticks until the next path search; a path that runs out is followed by a new one at once.
- **L147-L150** [Javadoc] → `private void walkToBed()`
  > Sets off for the bed, walking a path that falls short as 1.14 does; only a path that arrives
  > stops the can't-reach clock. See {@link WorkPathing#walk}.
- **L196-L202** [Javadoc] → `private void lieStill()`
  > Keeps the villager in the bed it is asleep in.
  >
  > <p>Set every tick rather than once. A villager is still a pushable entity while it sleeps -
  > other villagers walk into it, water moves it, a golem shoves past - and without this it drifts
  > out of its own bed over the night.
- **L239-L245** [Javadoc] → `private boolean stillInBed()`
  > @return true if the villager is still in the bed rather than beside it
  >
  > <p>1.14's own test, from {@code SleepAtHomeTask}: still above the bed, and still within 1.14
  > blocks of it. Failing either is what being pushed out of bed actually is - there is no
  > separate notion of being shoved, only of no longer being in the bed.
- **L277-L282** [Javadoc] → `/** Bedtime left, in ticks, below which a villager no longer gets into bed. */ private static final int LATE`
  > @return true if it is the part of the day 1.14 gives over to sleeping
  >
  > <p>1.14's schedule turns REST on at 12000 and leaves it at daybreak, so the window runs
  > through midnight - which is why this handles a start later than its end.
- **L283-L283** [Javadoc] → `private static final int LATE`
  > Bedtime left, in ticks, below which a villager no longer gets into bed.
- **L286-L286** [Javadoc] → `static long bedtimeLeft(EntityVillager villager)`
  > @return ticks until bedtime ends (meaningful during bedtime)

### `EntityAIVillagerPanic`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/EntityAIVillagerPanic.java`

- **L13-L13** [Javadoc] → `private static final double SPEED`
  > The game's panic speed: its villager walking speed of 0.5, times 1.5.
- **L16-L16** [Javadoc] → `private static final double FLEE_WITHIN`
  > Within this many blocks, the villager runs away from the threat rather than milling about.

### `GolemSpawner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/GolemSpawner.java`

- **L20-L20** [Javadoc] → `private static final long SLEPT_WITHIN`
  > The game's constants, named.
- **L26-L26** [Javadoc] → `public static final int PANIC_REQUIREMENT`
  > How many villagers a frightened one needs beside it, and how many gossiping ones need.
- **L38-L42** [Javadoc] → `public static void tryToSpawn(EntityVillager villager, int required)`
  > Tries to bring an iron golem into the world on this villager's behalf.
  >
  > @param required how many eligible villagers must be nearby, including this one
- **L94-L99** [Javadoc] → `private static String reasonNotEligible(EntityVillager villager, long now)`
  > @return which of 1.14's four conditions this villager is failing
  >
  > <p>Only ever built for a debug line. The conditions are cheap to test but invisible from
  > outside, and "not eligible" on its own tells a tester nothing they can act on.
- **L115-L120** [Javadoc] → `public static boolean isEligible(EntityVillager villager, long now)`
  > The game's test for a villager that counts towards a golem: grown, slept in the last twenty
  > minutes, and not near a golem recently. That is all - a job, or having been to work, does not
  > come into it, so nitwits and unemployed villagers count as much as anyone. (1.14 asked for a
  > profession and a recent shift at work as well; the game no longer does.)
- **L133-L138** [Javadoc] → `public static void markWorked(EntityVillager villager)`
  > Records that this villager was at its job site.
  >
  > <p>1.14 stamps {@code LAST_WORKED_AT_POI} from the task that has a villager use its
  > workstation, which is the same moment this mod restocks from.
- **L166-L173** [Javadoc] → `private static EntityIronGolem spawn(EntityVillager villager)`
  > Looks for somewhere to put a golem, and puts one there.
  >
  > <p>1.14's search exactly: ten attempts, each at a random offset within eight blocks, scanning
  > down from six above the villager to twelve below for a space with solid ground under it. A
  > candidate is only used if the golem both fits and is allowed to spawn there, so a golem never
  > appears inside a wall or on top of a player.
- **L219-L226** [Javadoc] → `private static boolean fits(World world, EntityIronGolem golem, BlockPos at)`
  > The game's golem obstruction test, in place of 1.12.2's {@code isNotColliding}.
  >
  > <p>1.12.2 refuses a mob with any liquid in its box. The game lets a golem stand in water - only
  > the two blocks above its feet must be dry - which is what the water streams on iron farm floors
  > rely on. None of the three blocks may be solid, a power source or a rail, and nothing may be in
  > the way.

### `HomeClaims`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/HomeClaims.java`

- **L28-L28** [Javadoc] → `private static final int CLAIM_INTERVAL`
  > Ticks between attempts for a villager with no bed. Loose - homes are not urgent.
- **L31-L31** [Javadoc] → `private static final int MAX_PATH_CHECKS`
  > How many beds one search may ask the navigator about. Each question is a pathfind.
- **L34-L34** [Javadoc] → `private static final double EXPIRE_RANGE`
  > How close 1.14's {@code ExpirePOITask} has a villager come before it checks its bed.
- **L89-L95** [Javadoc] → `public static BlockPos claimNearby(EntityVillager villager)`
  > Finds the nearest bed nobody has taken and takes it.
  >
  > <p>Reads the same per-chunk index the work search uses, which already knows where every bed
  > is because it records them in the same pass that records workstations. Nothing here reads the
  > world block by block, and unloaded chunks are skipped rather than generated.
- **L113-L119** [Javadoc] → `public static BlockPos freeBedFor(EntityVillager villager, boolean needHeadroom)`
  > @return the nearest unclaimed bed this villager can find a path to, within the search sphere,
  > or null
  >
  > @param needHeadroom also require two empty blocks above the bed, which the game asks of a bed
  >                     a baby is to be born into - it needs room to jump on it
- **L166-L166** [Javadoc] → `private static BlockPos chooseReachable(EntityVillager villager, final BlockPos origin, List<BlockPos> candidates)`
  > Picks the nearest bed the villager can actually walk to and touch.
- **L200-L200** [Javadoc] → `/** @return true if the two blocks above the bed are clear to stand in */ private static boolean hasHeadroom(World world, BlockPos bed)`
  > @return true if a path exists that ends against the bed rather than merely near it.
- **L201-L201** [Javadoc] → `private static boolean hasHeadroom(World world, BlockPos bed)`
  > @return true if the two blocks above the bed are clear to stand in

### `HomeSite`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/HomeSite.java`

- **L28-L28** [Javadoc] → `private static final String BED_DIM`
  > The dimension the bed was claimed in; a claim without it predates the register.
- **L31-L31** [Javadoc] → `private static final String SLEEPING`
  > Whether the villager is in bed now, and when it last got out of one.
- **L35-L35** [Javadoc] → `private static final String AWAKE_UNTIL`
  > Set when something turns a villager out of bed, so it does not climb straight back in.
- **L38-L38** [Javadoc] → `private static final int TAG_ANY_NUMBER`
  > How long a villager stays up after a player deliberately turns it out.
- **L48-L48** [Javadoc] → `public static BlockPos get(EntityVillager villager)`
  > @return the villager's bed, or null if it has none.
- **L58-L62** [Javadoc] → `public static boolean set(EntityVillager villager, BlockPos pos)`
  > Claims the bed, if nobody else holds it - see {@link PoiTickets}.
  >
  > @return true if the villager now holds it
- **L92-L97** [Javadoc] → `public static BlockPos validated(EntityVillager villager)`
  > @return the villager's bed if it is still a bed, clearing the claim if it is not
  >
  > <p>Checked on use rather than watched for, as job sites are. Unloaded chunks are left alone:
  > a villager should not lose its home because the player walked away from the village.
- **L148-L156** [Javadoc] → `private static void evict(EntityVillager villager, BlockPos bed)`
  > Drops the claim on a bed that is no longer there, getting the villager up first if it was in it.
  >
  > <p>Clearing the claim takes the sleeping flag with it, and the sleeping goal reads that flag to
  > decide whether there is anyone to wake. So a villager whose bed was broken underneath it was
  > never woken at all: gravity stayed off, and no client was told, which left it lying in mid-air
  > turned to face a bed that had gone. Waking it here, while the bed's position is still known,
  > is what lets it drop to the floor and stand up.
- **L173-L173** [Javadoc] → `public static boolean isBed(IBlockState state)`
  > @return true if this is the head half of a bed - the half a villager sleeps in.
- **L179-L179** [Javadoc] → `public static EnumFacing facingOf(IBlockState state)`
  > @return which way the bed faces, so a sleeper can be laid along it rather than across it.
- **L190-L195** [Javadoc] → `public static void setSleeping(EntityVillager villager, boolean sleeping)`
  > Records that the villager is in bed, or has got out of it.
  >
  > <p>The waking time is what golem spawning reads: 1.14 asks whether a villager has slept within
  > the last 24000 ticks, and stamps that memory as it wakes.
- **L205-L205** [Javadoc] → `public static boolean sleptWithin(EntityVillager villager, long ticks)`
  > @return true if the villager has slept within the given number of ticks.
- **L219-L225** [Javadoc] → `public static void disturb(EntityVillager villager, int ticks)`
  > Turns a villager out of bed and keeps it out for a given time.
  >
  > <p>A villager shoved out by the crowd is 1.14's case, and 1.14 gives it forty ticks - long
  > enough not to climb straight back in mid-shove, short enough that the village settles again
  > once everyone stops pushing.
- **L239-L239** [Javadoc] → `public static boolean isDisturbed(EntityVillager villager)`
  > @return true if the villager has been turned out of bed too recently to go back.
- **L249-L249** [Javadoc] → `public static EntityVillager sleeperIn(net.minecraft.world.World world, BlockPos bed)`
  > @return the villager asleep in this bed, or null if nobody is in it.
- **L264-L270** [Javadoc] → `public static boolean isOccupiedByOther(EntityVillager villager, BlockPos bed)`
  > @return true if somebody other than this villager is lying in its bed
  >
  > <p>A player in the bed is the block's own occupied flag, which 1.12.2 sets as a player lies
  > down and clears as they get up. Another villager is this mod's sleeping flag, since villagers
  > do not touch the block.
- **L281-L281** [Javadoc] → `public static boolean isAtBed(EntityVillager villager)`
  > @return true if the villager is close enough to its bed to get into it.
- **L287-L292** [Javadoc] → `public static Set<BlockPos> claimsNear(EntityVillager villager, double radius)`
  > @return every bed claimed by another villager nearby
  >
  > <p>Gathered once per search rather than asked per bed, for the reason given on
  > {@link JobSite#claimsNear}: one entity lookup instead of one for every candidate.
- **L311-L311** [Javadoc] → `public static boolean isClaimedByOther(EntityVillager villager, BlockPos pos)`
  > @return true if any villager other than this one has claimed the bed.

### `PanicWatch`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/PanicWatch.java`

- **L29-L29** [Javadoc] → `private static final int ASK_INTERVAL`
  > The game asks for a golem once per hundred ticks while panicking.
- **L32-L32** [Javadoc] → `private static final int GOLEM_LOOK_INTERVAL`
  > The game's golem-seen sensor period.
- **L35-L35** [Javadoc] → `private static final int SENSE_INTERVAL`
  > How often the hostile sensor looks, as the game's sensors do.
- **L38-L38** [Javadoc] → `private static final double SENSE_RANGE`
  > The game's mob sensor box: everything a villager registers at all.
- **L41-L41** [Javadoc] → `private static final double ATTACKER_RANGE`
  > Whoever hurt a villager keeps it frightened while within this many blocks.
- **L44-L44** [Javadoc] → `private static final Map<EntityVillager, EntityLivingBase> SEEN_HOSTILE`
  > The hostile each villager last saw, refreshed once a second. Server side only.
- **L86-L92** [Javadoc] → `public static boolean isPanicking(EntityVillager villager)`
  > @return true while this villager is frightened
  >
  > <p>Hurt is any damage at all, as the game reads it - a fall counts as much as an arrow - and it
  > lasts the two seconds the damage is remembered for. The attacker keeps it going for as long as
  > it stays within six blocks.
- **L108-L108** [Javadoc] → `public static Entity threatOf(EntityVillager villager)`
  > @return what the villager is running from: whoever hurt it, or else the hostile it saw
- **L125-L125** [Javadoc] → `private static EntityLivingBase nearestHostile(EntityVillager villager)`
  > @return the nearest hostile this villager can see within its fright range, or null
- **L148-L157** [Javadoc] → `private static double frightRange(EntityLivingBase mob)`
  > @return how close this mob has to be to frighten a villager, or 0 if it never does
  >
  > <p>The game's hostile list for villagers, at its distances: zombies of every kind - husks and
  > zombie villagers are subclasses here - and the illagers, including any mod's pillagers and
  > ravagers. Zombie pigmen extend {@code EntityZombie} here but are not on the list.
  >
  > <p>It is a short list on purpose. Villagers are not frightened of skeletons, creepers or
  > spiders, and a test of "is it hostile" made every cave mob under a village a reason to panic.
- **L184-L184** [Javadoc] → `public static final ResourceLocation ZOGLIN`
  > The Nether Update Backport's zoglin.
- **L191-L191** [Javadoc] → `public static Class<? extends Entity> zoglin()`
  > @return the zoglin's class, or null when no mod adds it

### `Persistence`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/Persistence.java`

- **L15-L15** [Javadoc] → `private static final Map<Integer, Strike> STRUCK`
  > Per dimension, where and when a villager was last struck.

### `SleepPose`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/SleepPose.java`

- **L18-L18** [Javadoc] → `private static final float SLEEPING_SIZE`
  > 1.14's {@code EntitySize.fixed(0.2F, 0.2F)} for the sleeping pose.
- **L21-L24** [Javadoc] → `private static final Method SET_SIZE`
  > {@code EntityAgeable.setSize}, which is protected. It only records the adult size; the box
  > itself is rebuilt by {@code setScaleForAge}, which applies the baby scale on top.
- **L28-L31** [Javadoc] → `public static void apply(EntityVillager villager, boolean asleep)`
  > Gives the villager the box that goes with being asleep or awake. Cheap when nothing changes,
  > so it is safe to call every tick.
- **L56-L56** [Javadoc] → `public void onLivingUpdate(LivingEvent.LivingUpdateEvent event)`
  > Keeps the server's size in step with sleeping, including for villagers loaded asleep.

### `SleepSync`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/SleepSync.java`

- **L13-L13** [Javadoc] → `private static final double RANGE`
  > Comfortably past entity tracking distance, so everyone who can see the bed is told.
- **L16-L20** [Javadoc] → `public void onStartTracking(PlayerEvent.StartTracking event)`
  > Tells a player about a villager they have just come within range of.
  >
  > <p>Asleep or awake: a client that lost sight of a sleeper keeps it asleep until told otherwise.
- **L47-L52** [Javadoc] → `public static void broadcastAwake(EntityVillager villager, BlockPos formerBed)`
  > Tells clients a villager is up, for the case where it no longer has a bed to look up.
  >
  > <p>{@link #broadcast} reads the bed from the claim and says nothing without one, which is
  > exactly the state a villager is in the moment its bed is broken.

### `VillageCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillageCommand.java`

- **L24-L24** [Javadoc] → `private static final int DEFAULT_RADIUS`
  > How far out to look when the command is given no radius of its own.
- **L27-L27** [Javadoc] → `private static final int SHOW_FOR`
  > How long the client keeps the outline up, in seconds.
- **L40-L45** [Javadoc] → `public int getRequiredPermissionLevel()`
  > Available to everyone.
  >
  > <p>It reads state and draws lines for the player who asked; there is nothing here worth
  > restricting, and a debug view that needs operator rights is no use on somebody else's server.

### `VillageDebug`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillageDebug.java`

- **L12-L12** [Javadoc] → `private static final double RANGE`
  > How far away a player has to be to stop hearing about it.
- **L15-L15** [Javadoc] → `private static final long REPEAT_TICKS`
  > How long the same line from the same villager is held back for. Half a minute.
- **L18-L18** [Javadoc] → `private static final java.util.Map<String, Long> SAID`
  > When each villager last said each kind of thing.
- **L28-L38** [Javadoc] → `public static void repeat(EntityVillager villager, String key, String message)`
  > Sends a line that repeats, no more often than once every {@link #REPEAT_TICKS}.
  >
  > <h2>Why some lines need holding back</h2>
  > A villager with no reachable bed reports that fact every time it looks, which is every five
  > seconds, for every villager in the village, all day long - and it is the same sentence each
  > time. The useful information is that the condition exists, not that it still exists five
  > seconds later, and a debug channel nobody can read is not a debug channel.
  >
  > @param key what makes this line the same line as the last one, so repeats can be recognised
- **L56-L56** [Javadoc] → `public static void say(EntityVillager villager, String message)`
  > Sends one line to every player near enough to be the one testing this.

### `VillageOutline`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillageOutline.java`

- **L22-L22** [Javadoc] → `public static List<BlockPos> bedsAround(World world, BlockPos centre, int radius)`
  > @return every bed the index knows about within range of a point.
- **L46-L51** [Javadoc] → `public static Set<BlockPos> claimedAround(World world, BlockPos centre, int radius)`
  > @return every bed position a villager has claimed within range
  >
  > <p>Read off the villagers rather than from any register of claims, because the villagers are
  > the register - see {@link HomeSite}.
- **L66-L72** [Javadoc] → `public static AxisAlignedBB boxOf(List<BlockPos> beds)`
  > @return a box just containing every one of these beds, or null if there are none
  >
  > <p>Drawn around the beds rather than around 1.12.2's village radius on purpose. The village
  > radius is a circle grown from doors and says nothing about where anybody sleeps; the extent of
  > the beds is the shape that actually decides how far this village can grow.

### `VillageWatch`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillageWatch.java`

- **L22-L22** [Javadoc] → `private static final int CHECK_INTERVAL`
  > How often the list is read. Villages form over minutes, so this can be lazy.
- **L25-L25** [Javadoc] → `private static final double TELL_RANGE`
  > How far a player can be from a new village and still be told about it.
- **L28-L28** [Javadoc] → `private static final Map<Integer, Set<BlockPos>> KNOWN`
  > Centres already announced, per dimension, so each village is reported once.
- **L66-L72** [Javadoc] → `private void announce(World world, Village village, BlockPos centre)`
  > Says what the game thinks it has found.
  >
  > <p>The bed count comes from this mod rather than from the village, because 1.12.2's village
  > has no idea what a bed is - it counts doors. Reporting both together is the point: a village
  > of twenty doors and two beds explains a great deal about why nothing is breeding.
- **L103-L103** [Javadoc] → `public void onWorldUnload(WorldEvent.Unload event)`
  > Villages are found again from scratch on the next load, so nothing should outlive the world.

### `VillagerFood`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/home/VillagerFood.java`

- **L18-L18** [Javadoc] → `public static final int TO_BREED`
  > The nutrition a villager needs to be willing, and what one breeding uses.
- **L33-L33** [Javadoc] → `public static boolean isWilling(EntityVillager villager)`
  > @return true if this villager has the food to breed
- **L38-L38** [Javadoc] → `public static void eatForBreeding(EntityVillager villager)`
  > Eats until there are 12 unspent points, then uses 12 of them.

### `Celebrates`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/Celebrates.java`

- **L5-L5** [Javadoc] → `public interface Celebrates`
  > A raider with a cheer of its own for a village it has taken: 1.14's {@code getRaidLossSound}.

### `Crossbows`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/Crossbows.java`

- **L20-L20** [Javadoc] → `public static ItemStack newCrossbow()`
  > @return a new crossbow, the first installed in {@code raids.crossbows}
- **L33-L33** [Javadoc] → `public static boolean isCrossbow(ItemStack stack)`
  > @return true for anything a pillager will treat as its crossbow
- **L42-L42** [Javadoc] → `public static boolean isOurs(ItemStack stack)`
  > @return true if this is the pillagers' stand-in crossbow, which a pillager never drops

### `EntityPillager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/EntityPillager.java`

- **L47-L47** [Javadoc] → `private static final int BASE_CHARGE_TICKS`
  > 1.14's {@code CrossbowItem.getChargeTime}: 25 ticks, five fewer per Quick Charge level.
- **L53-L53** [Javadoc] → `private int clientChargeTicks`
  > Client side only: how long the current load has gone on, for the arm pose.
- **L56-L56** [Javadoc] → `private net.minecraft.util.math.BlockPos patrolTarget`
  > 1.14's {@code PatrollerEntity}: where the patrol is headed, and who leads it.
- **L62-L62** [Javadoc] → `private boolean eventSpawn`
  > Set before {@link #onInitialSpawn} for a patrol's or a raid's pillager: 1.14's PATROL and EVENT spawns.
- **L65-L65** [Javadoc] → `private static final float CAPTAIN_CHANCE`
  > 1.14's {@code PatrollerEntity}: a pillager spawned any other way is a captain 6% of the time.
- **L111-L111** [Javadoc] → `int chargeTicks()`
  > Ticks a load takes, with 1.14's Quick Charge.
- **L121-L121** [Javadoc] → `public int clientChargeTicks()`
  > @return how far into a load the pillager is, in ticks - what 1.14's arm pose follows
- **L164-L167** [Javadoc] → `public void markEventSpawn()`
  > Marks this pillager as a patrol's or a raid's, before {@link #onInitialSpawn}: those never roll for a
  > captain there (the patrol and the raid pick their own).
- **L180-L183** [Javadoc] → `public void applyRaidBonus(int wave, int easyWaves, int normalWaves, float enchantOdds)`
  > 1.14's raid gear: on a strong raid, a chance of a multishot crossbow that loads faster on the
  > later waves.
- **L214-L217** [Javadoc] → `public void attackEntityWithRangedAttack(EntityLivingBase target, float distanceFactor)`
  > Fires: one bolt, or three spread ten degrees apart with multishot, at 1.14's speed and with its
  > spread, which tightens with difficulty.
- **L299-L299** [Javadoc] → `public double getYOffset()`
  > 1.14 seats every raider this much lower than its feet, so it sits on what it rides.
- **L305-L308** [Javadoc] → `public void becomePatrolLeader()`
  > Makes this pillager a patrol's captain: the ominous banner on its head, always dropped, and a
  > destination somewhere within 500 blocks.
- **L317-L320** [Javadoc] → `public void becomeCaptain()`
  > 1.14's captain away from a patrol: the ominous banner on its head, always dropped, and nowhere to go. Killing
  > one gives Bad Omen as any captain does.
- **L349-L349** [Javadoc] → `void resetPatrolTarget()`
  > 1.14's next leg: anywhere within 500 blocks either way.
- **L356-L359** [Javadoc] → `protected void despawnEntity()`
  > A patrol stays together as long as anyone is near it: 1.14 only lets a patrolling pillager go
  > once no player is within 128 blocks. Others despawn as any monster does.
- **L376-L379** [Javadoc] → `public boolean getCanSpawnHere()`
  > 1.14's pillager spawn rule: not under bright artificial light, on something solid, not on
  > peaceful - and unlike other monsters, in daylight too, which is why an outpost is always manned.
- **L404-L404** [Javadoc] → `protected ResourceLocation getLootTable()`
  > 1.14's pillager drops nothing of its own; its crossbow and banner are equipment.

### `EntityRavager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/EntityRavager.java`

- **L46-L46** [Javadoc] → `private static final byte EVENT_ATTACK`
  > Client-visible states, sent as entity events the way 1.14 does.
- **L102-L107** [Javadoc] → `public void updatePassenger(Entity passenger)`
  > Seats a rider on the ravager's back rather than standing on it.
  >
  > <p>1.14 lowers every raider 0.45 below its feet when it rides ({@code PatrollerEntity.getYOffset}).
  > This mod's pillager does that itself; 1.12.2's own vindicators and evokers are lowered here.
- **L190-L190** [Javadoc] → `private void roar()`
  > The roar: 6 damage to everything close that is not an illager, and everything close thrown back.
- **L214-L222** [Javadoc] → `private void launch(Entity entity)`
  > Throws an entity away from the ravager: 1.14's shove, four over the distance, so the closest
  > fly furthest.
  >
  > <p>Capped. 1.14 divides by the squared distance with almost no floor, so anything standing
  > nearly inside the ravager - an illager pressed against its flank - was thrown at hundreds of
  > blocks a tick. The cap is what 1.14 gives something two blocks away; everything further keeps
  > 1.14's push exactly. Its own rider is never thrown.
- **L238-L238** [Javadoc] → `private static final double MAX_LAUNCH`
  > 1.14's push at two blocks.
- **L241-L245** [Javadoc] → `public boolean attackEntityAsMob(Entity target)`
  > The bite. A target holding up a shield towards it either stuns it or is thrown, as 1.14's
  > {@code blockedByShield} - 1.12.2 has no hook for the moment a shield blocks, so the check is
  > made here, the same way the shield decides.
- **L272-L272** [Javadoc] → `private boolean blocksWithShield(EntityLivingBase target)`
  > The shield's own test: raised, and facing the attacker.
- **L347-L347** [Javadoc] → `protected void dropFewItems(boolean wasRecentlyHit, int looting)`
  > 1.14's ravager drops a saddle.
- **L358-L358** [Javadoc] → `static final class AttackGoal extends EntityAIAttackMelee`
  > 1.14's attack reach, which its width makes far longer than an ordinary mob's.
- **L374-L374** [Javadoc] → `static final class Navigator extends PathNavigateGround`
  > Leaves are open ground to a ravager.

### `IllagerContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/IllagerContent.java`

- **L21-L21** [Javadoc] → `private static final int PILLAGER_ID`
  > Network ids within this mod.

### `PatrolSpawner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/illager/PatrolSpawner.java`

- **L24-L24** [Javadoc] → `public static final String GAME_RULE`
  > 1.15's game rule: false stops patrols spawning.
- **L39-L39** [Javadoc] → `public static boolean allowedBy(GameRules rules)`
  > @return whether the world's rules let patrols spawn: doMobSpawning and doPatrolSpawning
- **L84-L88** [Javadoc] → `public static int spawnNear(WorldServer world, BlockPos around, Random random)`
  > Sends a patrol out 24 to 48 blocks from a position, as 1.14 does round a player.
  >
  > @return how many pillagers it had, 0 if the spot chosen would not do
- **L120-L120** [Javadoc] → `private static int groundNoLeaves(World world, BlockPos pos)`
  > 1.14's {@code MOTION_BLOCKING_NO_LEAVES} height: the top block, looking through leaves.

### `ItemBannerPattern`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/item/ItemBannerPattern.java`

- **L23-L27** [Javadoc] → `public ItemBannerPattern(BannerPattern pattern, String fallbackDescription)`
  > @param pattern             the design this applies
  > @param fallbackDescription 1.14's own name for the design, used when this mod's language file
  >                            is not loaded - see {@link Names} for why that happens
- **L44-L44** [Javadoc] → `public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag)`
  > The design's name, in grey below the item's own - which is the only thing telling these apart.

### `ClaimReach`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/ClaimReach.java`

- **L10-L10** [Javadoc] → `private static final long GIVE_UP_AFTER`
  > 1.14's {@code StayNearPointTask} limit for both the job site and the home.
- **L15-L15** [Javadoc] → `public enum Claim`
  > The two claims a villager walks to.
- **L30-L33** [Javadoc] → `public static void walked(EntityVillager villager, Claim claim, boolean pathFound)`
  > Records the outcome of asking to walk to a claim. A path found clears the failure, as 1.14's
  > walking task does; no path starts the clock if it is not already running.
- **L42-L42** [Javadoc] → `public static void failed(EntityVillager villager, Claim claim)`
  > The walk failed: no path, or the villager got stuck on the way.
- **L50-L50** [Javadoc] → `public static void reached(EntityVillager villager, Claim claim)`
  > The villager got there, or can get there.
- **L55-L55** [Javadoc] → `public static boolean givenUp(EntityVillager villager, Claim claim)`
  > @return true once the villager has been unable to reach this claim for a full minute

### `Employment`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/Employment.java`

- **L20-L20** [Javadoc] → `private static final String ROOT`
  > Marks a villager this mod has already made a decision about.
- **L24-L30** [Javadoc] → `private static final String REAL_NITWIT`
  > Marks a real nitwit, as opposed to an unemployed villager wearing the nitwit profession.
  >
  > <p>Both are the nitwit profession in 1.12.2, and the career field cannot tell them apart:
  > opening any nitwit's screen has vanilla give it the nitwit career. So the difference is kept
  > here, decided once when the villager is first seen.
- **L35-L35** [Javadoc] → `private static final ResourceLocation NITWIT`
  > 1.12.2's nitwit, which has no trades and stands in for unemployment.
- **L45-L50** [Javadoc] → `public static boolean isUnemployed(EntityVillager villager)`
  > @return true if this villager has no job and could take one.
  >
  > <p>A real nitwit is not unemployed. In 1.14 it is a profession of its own that never takes a
  > job, never loses one, and never counts towards a golem - see {@link #isNitwit}.
- **L59-L65** [Javadoc] → `public static boolean isNitwit(EntityVillager villager)`
  > @return true if this villager is a nitwit: 1.14's villager that never works.
  >
  > <p>1.14's {@code AssignProfessionTask} only hands a job to a villager whose profession is
  > {@code NONE}, so a nitwit never takes one; its golem test excludes {@code NITWIT} by name; and
  > it has no trades, so it never gains the experience a rank needs.
- **L75-L81** [Javadoc] → `public static void initialise(EntityVillager villager)`
  > Puts a villager the mod has not seen before into the unemployed state.
  >
  > <p>Only ever done once per villager, and only to one that has never traded. A villager already
  > carrying trades or experience is one the player has invested in, and taking its job away
  > because the mod was installed afterwards would be indefensible.
- **L118-L130** [Javadoc] → `private static boolean canRegainJob(EntityVillager villager)`
  > @return true if a workstation offers this villager's career, so taking the job away is not
  > taking it away for good.
  >
  > <h2>Other mods' careers</h2>
  > A villager loses an unearned job here on the understanding that it can get one back at a
  > workstation, which is how 1.14's villagers are employed. Nothing offers another mod's career
  > unless a pack maps a block to it in {@code jobs.workstations}, so for those that understanding
  > fails: a Forestry apiarist or an Immersive Engineering engineer turned unemployed could never be
  > one again, and every such villager - from that mod's village houses, from 1.12.2's villages,
  > from a {@code /summon} - simply vanished into the unemployed. They keep their job instead,
  > restocking without a workstation as any career without one does.
- **L135-L140** [Javadoc] → `public static boolean assign(EntityVillager villager, String career)`
  > Gives a villager the job belonging to a workstation.
  >
  > @param career the career name the workstation maps to
  > @return true if the job was taken
- **L145-L148** [Javadoc] → `public static boolean assign(EntityVillager villager, String career, boolean announce)`
  > @param announce whether to say in chat which enchanted books the new trades include; off for
  >                 a villager whose trades are about to be changed anyway
- **L187-L193** [Javadoc] → `private static void buildFirstTier(EntityVillager villager, boolean announce)`
  > Builds the trades a new hire starts with, without going through vanilla.
  >
  > <p>Tier one of the trade table new villagers use - 1.14's, or the career's own registered
  > trades, which is what {@code populateBuyingList} would add minus the career re-roll that makes
  > it unusable here.
- **L206-L217** [Javadoc] → `/** * Makes this villager a real nitwit: the nitwit outfit, no job, no trades, and no badge. * * <p>The career is set to the nitwit's own so the client is sent something to dress it in. With * a c`
  > Keeps a child villager out of work.
  >
  > <p>1.12.2 gives every villager a profession the moment it spawns, babies included, so a
  > village nursery is full of toddlers dressed as blacksmiths. 1.14 does not: a baby has no
  > profession at all, and picks one up when it grows up and finds a workstation - which is
  > already how this mod employs adults, so the outfit is the only thing that needs correcting.
  >
  > <p>Checked rather than done once, because a baby can be handed a profession after it is born -
  > by breeding, by another mod, or by vanilla's own spawn path - and the job it is not old enough
  > to do should not survive that.
- **L218-L224** [Javadoc] → `private static void becomeNitwit(EntityVillager villager)`
  > Makes this villager a real nitwit: the nitwit outfit, no job, no trades, and no badge.
  >
  > <p>The career is set to the nitwit's own so the client is sent something to dress it in. With
  > a career of zero it would be drawn exactly like an unemployed villager, which is the one thing
  > 1.14 makes a point of not doing.
- **L237-L247** [Javadoc] → `public static void keepChildUnemployed(EntityVillager villager)`
  > Keeps a child out of work, and settles it as unemployed for good.
  >
  > <p>1.12.2 rolls every newborn a random profession, one time in six a nitwit. Marking the child
  > as seen here matters as much as taking the job away: {@link #initialise} only ever runs on grown
  > villagers, so a child left unmarked was first looked at the day it grew up - when its nitwit roll
  > made it look like a villager that had arrived as one, and it was kept a nitwit. Bred villagers
  > are never nitwits in the game.
  >
  > <p>A child that already is a real nitwit - a cured baby zombie villager that was one - stays one.
- **L266-L271** [Javadoc] → `public static void unassign(EntityVillager villager)`
  > Takes a villager's job away, returning it to the unemployed state.
  >
  > <p>Its trades go with the job. They belong to a career it no longer has, and leaving them
  > would produce a nitwit still selling books.
- **L288-L294** [Javadoc] → `public static boolean shouldLoseJob(EntityVillager villager)`
  > @return true if this villager should lose its job now that it has no workstation.
  >
  > <p>1.14's exact condition: no experience and still at the first level. A villager that has been
  > traded with even once keeps its profession permanently and simply cannot restock until it
  > finds another workstation.
- **L328-L328** [Javadoc] → `private static int careerIdFor(VillagerRegistry.VillagerProfession profession, String career)`
  > @return the career's index within its profession, or -1 if this profession has no such career.

### `EntityAIFarm`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/EntityAIFarm.java`

- **L39-L39** [Javadoc] → `private BlockPos site`
  > The composter this farmer works from, or null to farm anywhere.
- **L119-L119** [Javadoc] → `private boolean plant(World world, BlockPos pos)`
  > Plants the first thing in its inventory that grows here, in 1.12.2's order of preference.
- **L196-L196** [Javadoc] → `private static boolean hasRoom(InventoryBasic inventory)`
  > 1.14's test: an empty slot, or a seed stack the harvest's seeds can join.

### `EntityAIWorkAtSite`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/EntityAIWorkAtSite.java`

- **L12-L12** [Javadoc] → `private static final int WALK_TIMEOUT`
  > Ticks to keep walking before giving up on a workstation that cannot be reached.
- **L15-L15** [Javadoc] → `private static final long WORK_INTERVAL`
  > 1.14's {@code SpawnGolemTask}, which is its work task, runs at most once per 300 ticks.
- **L24-L24** [Javadoc] → `private boolean onTheWay`
  > Whether the last attempt found a way there. Without one there is no point standing about.
- **L27-L27** [Javadoc] → `private static final long RETRY_TICKS`
  > After failing to find a way, how long before trying again.

### `FarmWork`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/FarmWork.java`

- **L14-L14** [Javadoc] → `private static final int PRIORITY`
  > Where 1.12.2 puts the goal for a grown villager.
- **L17-L17** [Javadoc] → `private static final double SPEED`
  > 1.12.2's walking speed for it.

### `FarmerWork`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/FarmerWork.java`

- **L17-L17** [Javadoc] → `private static final Item[] SEEDS`
  > Current Java's {@code WorkAtComposter.COMPOSTABLE_ITEMS}.
- **L20-L20** [Javadoc] → `private static final int KEEP`
  > Seeds of each kind kept back for planting.
- **L23-L23** [Javadoc] → `private static final int PER_VISIT`
  > Most items composted in one visit.
- **L26-L26** [Javadoc] → `private static final int BREAD_CAP`
  > No more baking once a farmer carries this much bread.
- **L29-L29** [Javadoc] → `private static final int LOAVES_PER_VISIT`
  > Most loaves baked in one visit.
- **L35-L35** [Javadoc] → `public static void atWorkstation(EntityVillager villager, BlockPos site)`
  > Called when a farmer uses its workstation. Does nothing unless that is a composter.

### `JobSite`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSite.java`

- **L27-L30** [Javadoc] → `private static final String SITE_DIM`
  > The dimension the claim was made in. Written by every claim made through the register, so a
  > claim without it comes from a save made before the register existed - see {@link #validated}.
- **L33-L36** [Javadoc] → `private static final String KEEP_JOB`
  > Set on a villager that gave up an old save's shared workstation: it keeps its profession until
  > it claims another, however long that takes, rather than paying for a conflict it never caused.
- **L39-L39** [Javadoc] → `private static final int TAG_ANY_NUMBER`
  > When the claim was staked, and whether the villager ever actually got there.
- **L51-L51** [Javadoc] → `private static final String PROVISIONAL_SINCE`
  > When an unemployed villager staked its claim, for the minute it has to get there.
- **L54-L54** [Javadoc] → `private static final long PROVISIONAL_TICKS`
  > 1.14's {@code GoToPotentialJobSite}: a minute to reach a workstation before the claim lapses.
- **L57-L66** [Javadoc] → `public static boolean provisionalLapsed(EntityVillager villager)`
  > @return true once an unemployed villager has held its claim for a minute without taking the job
  >
  > <p>The wiki's rule: a villager that spots a job site claims it provisionally, and releases it "if
  > the villager cannot reach the block within 60 seconds", however the walk is going. The path-based
  > give-up clock in {@link ClaimReach} stops whenever a path is found that reaches the block, so a
  > villager wedged on a step a few blocks from its blast furnace, with a perfect path in hand, held
  > the claim for days and never looked anywhere else. A claim with no time on it - made before this
  > was recorded - starts its minute now.
- **L77-L77** [Javadoc] → `static void markProvisional(EntityVillager villager)`
  > Starts the minute an unemployed villager has to reach the workstation it just claimed.
- **L82-L82** [Javadoc] → `public static BlockPos get(EntityVillager villager)`
  > @return the villager's claimed workstation, or null if it has none.
- **L92-L96** [Javadoc] → `public static boolean set(EntityVillager villager, BlockPos pos)`
  > Claims the workstation, if nobody else holds it.
  >
  > @return true if the villager now holds it
- **L122-L122** [Javadoc] → `private static void forget(EntityVillager villager)`
  > Drops the claim from the villager alone, leaving every register as it is.
- **L132-L135** [Javadoc] → `static boolean keepsJobFromSharedSite(EntityVillager villager)`
  > @return true if the villager gave up an old save's shared workstation and has not claimed
  > another since; it does not lose its profession meanwhile.
- **L140-L149** [Javadoc] → `public static BlockPos validated(EntityVillager villager)`
  > @return the villager's claim if it is still valid, clearing and returning null if not.
  >
  > <p>A claim goes stale when the block is broken or replaced, which is entirely normal - players
  > rearrange villages. Checking on use rather than watching for block changes means no block
  > event handling and no chance of missing one.
  >
  > <p>Only checked in loaded chunks. An unloaded claim is left alone rather than being treated as
  > broken, or a villager would abandon its workstation every time the player walked away.
- **L209-L209** [Javadoc] → `public static boolean isAtSite(EntityVillager villager)`
  > @return true if the villager is close enough to its workstation to be working at it.
- **L219-L228** [Javadoc] → `public static boolean isTouching(EntityVillager villager, BlockPos pos)`
  > @return true if the villager is close enough to the block, with nothing in between
  >
  > <p>A villager standing in a block that shares a face with this one is touching it by
  > definition - two blocks that touch have nothing between them to check - so that case is
  > answered outright. It matters because the sight line is traced to the middle of the block,
  > and from directly alongside, a workstation that is not a full cube can put its own edge or a
  > neighbouring block across that line. Getting a false no there is what makes a villager stand
  > beside its workstation doing nothing.
- **L239-L239** [Javadoc] → `private static boolean sharesFace(BlockPos a, BlockPos b)`
  > @return true if the two blocks are face to face, which no wall can fit between.
- **L246-L260** [Javadoc] → `private static double centreDistanceSq(EntityVillager villager, BlockPos pos)`
  > @return the squared distance from the villager to the middle of the block
  >
  > <h2>Why not {@code Entity.getDistanceSq(BlockPos)}</h2>
  > That measures to the block's <em>corner</em>, not its middle, so the same villager standing
  > the same one block away scores differently depending on which side it is standing on: half a
  > block on the low side, one and a half on the high side. At a generous working distance the
  > difference is lost in the slack. Tightened down to "touching" it is the whole budget, and the
  > result is a villager that can work at a block from the west but not from the east - which is
  > what made turning the distance down look like it did nothing.
  >
  > <p>Measured from the villager's feet, matching how the pathfinder thinks about which block an
  > entity is standing in, so a workstation at the same level scores half a block up rather than
  > an eye height down.
- **L269-L269** [Javadoc] → `private static Vec3d eyesOf(EntityVillager villager)`
  > @return where a villager is looking from, for the sight line below.
- **L274-L287** [Javadoc] → `public static boolean canTouch(World world, Vec3d from, BlockPos pos)`
  > @return true if nothing solid stands between that point and the workstation
  >
  > <h2>Why distance alone is not enough</h2>
  > The working distance is wider than a wall is thick, so a villager standing on the far side of
  > one is within reach of a workstation it cannot touch. Put a lectern in a glass box and every
  > villager outside the box counts as standing at it - they can see it, they are two blocks from
  > it, and the only one who can actually use it is the one shut in with it.
  >
  > <p>So the question asked is whether anything is in the way. A sight line from the villager to
  > the middle of the block is traced, and anything solid it meets first - glass, a wall, a door -
  > means no. Air and blocks without a solid shape are ignored, so a fence or a carpet underfoot
  > does not count against it.
- **L296-L306** [Javadoc] → `public static Set<BlockPos> claimsNear(EntityVillager villager, double radius)`
  > @return every workstation claimed by another villager near this one
  >
  > <p>Gathered once before a search rather than asked per candidate. The question is the same
  > either way, but asking it per candidate means an entity lookup for every workstation the
  > search walks past, and the search grew large enough for that to matter.
  >
  > <p>The reach is generous on purpose: a villager standing outside the searched area can still
  > hold a claim inside it, and handing the same workstation to two villagers is worse than
  > looking at a few extra of them.
- **L325-L330** [Javadoc] → `public static boolean isClaimedByOther(EntityVillager villager, BlockPos pos)`
  > @return true if another villager has already claimed this block.
  >
  > <p>Searched over the villagers around the block rather than the whole world, because a claim
  > can only conflict with a villager close enough to use it.

### `JobSiteAttacher`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteAttacher.java`

- **L14-L17** [Javadoc] → `private static final int PRIORITY`
  > Priority for the work goal. Vanilla villagers use 0 through 9, with the low numbers on urgent
  > things - swimming, avoiding zombies, trading. This sits below all of that.
- **L20-L25** [Javadoc] → `private static final int SLEEP_PRIORITY`
  > Where going to bed sits among a villager's other business.
  >
  > <p>Ahead of work at 8 and of wandering, behind the flee-from-monster goals at 1. A villager
  > should abandon its workstation at dusk and abandon its bed for a zombie.
- **L28-L28** [Javadoc] → `private static final int MATE_PRIORITY`
  > Where vanilla puts mating, and where its replacement goes.
- **L31-L34** [Javadoc] → `private static final int GATHER_PRIORITY`
  > The afternoon gathering at the bell. Ahead of wandering and of work - the two never overlap in
  > time, gathering starts when the working day ends - and behind sleep and fleeing.
- **L37-L37** [Javadoc] → `private static final int PLAY_PRIORITY`
  > Where 1.12.2 kept its own baby play goal, which this replaces.
- **L40-L40** [Javadoc] → `private static final int PANIC_PRIORITY`
  > Where 1.12.2 kept its own fleeing goals, above sleep.
- **L43-L43** [Javadoc] → `private static final int RAID_PRIORITY`
  > Living through a raid: behind fleeing, ahead of sleep - see EntityAIRaidResponse.
- **L46-L46** [Javadoc] → `private static final int DOOR_PRIORITY`
  > Where 1.12.2 had its door goal; it shares no mutex, so it runs beside whatever is walking.
- **L132-L149** [Javadoc] → `/** * 1.14's door handling in place of 1.12.2's:`
  > Makes sure a closed door counts as something a villager can walk through.
  >
  > <h2>Why this is set rather than assumed</h2>
  > The pathfinder only treats a closed wooden door as walkable when the navigator has <em>both</em>
  > flags: it may enter doors, and it may open them. Only the first is on by default. Villagers set
  > the second themselves, so in vanilla this is already true - but it is one line in a constructor
  > that any mod is free to reset, and a pack the size of RLCraft has plenty of candidates.
  >
  > <p>When it is not set the effect is quietly severe, because the door does not merely cost more
  > to walk through - it is impassable, so no path into the building exists at all. The villager
  > gets a path that stops in the street and stands there, which is exactly what a workstation
  > being "unreachable through a wall" looked like. Measured here: with the door shut a path ended
  > one block short of it, and the same path completed the moment the door was opened by hand.
  >
  > <p>Setting it costs nothing when it is already true, so it is set unconditionally rather than
  > detected.
- **L150-L157** [Javadoc] → `private void useModernDoors(EntityVillager villager)`
  > 1.14's door handling in place of 1.12.2's: {@link com.canoestudio.retrofuturevillageandpillage.home.EntityAIInteractWithDoors}
  > opens the doors on a villager's path ahead of it and shuts them behind it. 1.12.2's two door goals
  > go: {@code EntityAIOpenDoor} only opened a door the villager had already walked into, and
  > {@code EntityAIRestrictOpenDoor} took doors away from the villager's paths altogether whenever it
  > stood near a village door at night, which is exactly when it was walking through its own front door
  > to bed. 1.14 has neither.
- **L172-L187** [Javadoc] → `private void removeStayNearVillage(EntityVillager villager)`
  > Takes away 1.12.2's "stay near the village" goal, which 1.14 does not have.
  >
  > <h2>Why villagers paced outside a house and stuck in its corners</h2>
  > 1.12.2 gives every villager a home: the centre and radius of the door-made village it last saw,
  > refreshed every few seconds. {@code EntityAIMoveTowardsRestriction} sits at priority 5 and, the
  > moment a villager is outside that radius, walks it back in - and it outranks the walk to work,
  > to bed and to the bell. A workstation or bed just past the edge (a house a player built beside
  > the village, a farm on the outskirts, a village whose doors 1.12 has not all counted) was walked
  > towards, abandoned as the edge was crossed, walked towards again: the villager paced outside, or
  > stood at the last corner before the line, until its minute ran out.
  >
  > <p>1.14's villagers have no such leash; their idle stroll prefers the village, and their job,
  > bed and meeting point are walked to wherever they are. The home stays set, so 1.12.2's wander
  > goal still picks spots inside the village as 1.14's stroll does.
- **L205-L210** [Javadoc] → `/** * Takes away 1.12.2's own get-inside-at-night goal. * * <h2>Why it has to go</h2> *`
  > @return true if this villager already has the goal.
  >
  > <p>Entities can join the world more than once - dimension changes and chunk reloads both do
  > it - and adding the goal again each time would leave a villager running several copies of it.
- **L211-L226** [Javadoc] → `private void removeMoveIndoors(EntityVillager villager)`
  > Takes away 1.12.2's own get-inside-at-night goal.
  >
  > <h2>Why it has to go</h2>
  > {@code EntityAIMoveIndoors} sits at priority 2 and runs at dusk, which is exactly when a
  > villager should be walking to its bed. It holds the movement mutex from a stronger position
  > than a sleeping goal can be given without also outranking fleeing from zombies, so the two
  > cannot share a villager: whichever way the priorities are set, one of them never runs.
  >
  > <p>1.14 has no such behaviour. Going indoors at night is what villagers did before they had
  > beds to go to, and the schedule replaced it - so this is not a compromise to make sleeping
  > work, it is the same removal Mojang made.
  >
  > <p>Only when sleeping is switched on. With it off a villager keeps every goal it was built
  > with and behaves exactly as 1.12.2 intends.
- **L237-L237** [Javadoc] → `private void removeVanillaPlay(EntityVillager villager)`
  > Takes off 1.12.2's baby play goal, which the 1.14 one replaces.
- **L248-L259** [Javadoc] → `private void replaceMatingGoal(EntityVillager villager)`
  > Swaps 1.12.2's door-counting mating goal for one that counts beds.
  >
  > <h2>Why the vanilla one cannot stay</h2>
  > {@code EntityAIVillagerMate} asks the village collection for a village and gives up if there
  > is not one, and a village in 1.12.2 is made of doors. A breeder built the way 1.14 taught
  > people to build them - beds, food, no doors - therefore never breeds at all, no matter how
  > many beds are free, because the courtship never starts.
  >
  > <p>Both goals running would be worse than either: two tasks at the same priority competing for
  > the same pair of villagers, one of which can never succeed. So vanilla's is taken off.
- **L282-L288** [Javadoc] → `private void removeVanillaFleeing(EntityVillager villager)`
  > Takes off 1.12.2's own running-away goals, which the panic goal replaces.
  >
  > <p>They ran from the wrong things at the wrong distances - zombie pigmen, which the game's
  > villagers ignore; vindicators at 8 blocks rather than 10; illusioners not at all - and with two
  > sets of goals a villager could be pulled two ways at once.

### `JobSiteClaims`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteClaims.java`

- **L27-L27** [Javadoc] → `private static final double FULL_CLAIM_RANGE`
  > How close a villager has to come to a workstation to take its job.
- **L30-L30** [Javadoc] → `private static final byte ANGRY_PARTICLES`
  > Entity statuses 1.12.2 turns into villager particles.
- **L34-L39** [Javadoc] → `private static final int CLAIM_INTERVAL`
  > Ticks between attempts for a villager with no workstation.
  >
  > <p>Short enough that placing a workstation next to a villager gets a visible reaction, which
  > is the behaviour anyone would test first.
- **L42-L52** [Javadoc] → `private static final int MAX_PATH_CHECKS`
  > How many workstations one search may ask the navigator about.
  >
  > <p>Each question is a pathfind, so this is not unbounded - but a profile of the whole search
  > put it at roughly a hundredth of a percent of a tick, so there is no reason to be mean with it
  > either. Failures are remembered regardless, so a later search carries on from here.
  >
  > <p>Raised once the answers became strict. A rejected candidate is now simply rejected rather
  > than falling back to a claim made on trust, so a villager in a village whose nearest few
  > workstations are all walled off needs enough questions in one search to get past them.
- **L82-L82** [Javadoc] → `public static void update(EntityVillager villager)`
  > Claims a workstation if there is one to claim, and takes the job it offers.
- **L118-L123** [Javadoc] → `private static final double NEWS_RADIUS`
  > How far around a workstation villagers are told about it changing.
  >
  > <p>Only wide enough to cover whoever was using it or is standing over it. Everyone further
  > off finds out on their own schedule, which is what that schedule is for.
- **L126-L126** [Javadoc] → `private static final int MAX_WOKEN`
  > How many villagers one placement may set searching, so a wall of lecterns cannot pile up.
- **L129-L129** [Javadoc] → `private static final List<Placement> PENDING`
  > Workstations placed this tick, to be offered round at the end of it.
- **L132-L132** [Javadoc] → `private static final class Placement`
  > A workstation placement waiting for the tick to finish.
- **L144-L156** [Javadoc] → `public static void onWorkstationPlaced(World world, BlockPos pos)`
  > A workstation has appeared: let whoever is standing nearby have a go at it now.
  >
  > <h2>Why this is not left to the normal cycle</h2>
  > Villagers look for work on a fixed cycle, offset by entity id so a village does not search all
  > at once. That is right for a village going about its business and wrong for a player standing
  > over a lectern breaking and replacing it: the answer arrives somewhere between immediately and
  > three seconds later depending on which tick the block went down on, which reads as the villager
  > randomly deciding whether to co-operate.
  >
  > <p>A workstation being placed is a rare, deliberate event and the one moment a villager most
  > obviously ought to react, so it is answered on the spot instead.
- **L171-L171** [Javadoc] → `public void onServerTick(TickEvent.ServerTickEvent event)`
  > Runs the placement reactions queued during this tick, once the tick's block work is done.
- **L218-L230** [Javadoc] → `public static void onWorkstationBroken(World world, BlockPos pos)`
  > A workstation has gone: whoever had claimed it finds out now rather than on its next check.
  >
  > <p>This is what makes breaking a lectern take effect at once. The claim cannot be validated
  > away here because the block is still standing at the point the break is announced - the event
  > is cancellable, so it fires before the world changes - which is exactly why the position is
  > matched directly instead of being looked up in the world.
  >
  > <p>The job goes with it under 1.14's rule, which is the rule that makes rerolling work at all:
  > a villager that has never been traded with loses the profession and rolls a fresh set of
  > trades when it takes a workstation again. One that has been traded with keeps everything and
  > simply waits for its workstation to come back.
- **L251-L251** [Javadoc] → `private static List<EntityVillager> villagersNear(World world, final BlockPos pos)`
  > @return villagers around a position, nearest first.
- **L266-L271** [Javadoc] → `public static void noteUnreachable(EntityVillager villager, BlockPos site)`
  > Records that a villager could not get to a workstation, so the next search looks past it.
  >
  > <p>Called by the walking goal when it gives up. The claim itself is left alone - one owner
  > decides that, on the villager's tick - but the failure is worth knowing about immediately.
- **L278-L280** [Javadoc] → `public static void onArrival(EntityVillager villager)`
  > Called when a villager reaches its workstation: the claim is now its for keeps.
- **L296-L304** [Javadoc] → `public static void takeJob(EntityVillager villager)`
  > Takes the job the claimed workstation offers, if the villager has not got one.
  >
  > <h2>Within two blocks of it</h2>
  > Spotting a workstation only stakes a provisional claim: the villager sets off towards it, and
  > gives the claim up if it cannot get there within a minute - see {@link #update}. The claim
  > becomes its own, and the profession with it, once the villager is within two blocks of the
  > block's centre, and it gives off green particles as it does.
- **L323-L342** [Javadoc] → `static BlockPos claimNearby(EntityVillager villager)`
  > Finds the nearest unclaimed workstation and takes it.
  >
  > <p>The nearest is preferred, which keeps villagers from crossing a village past three free
  > lecterns to reach a fourth.
  >
  > <h2>Why it walks chunks rather than positions</h2>
  > This used to ask the world for each position in turn. That is a chunk lookup per block, and it
  > put a hard ceiling on how far a villager could look - which showed up as villagers in the
  > larger villages a pack like RLCraft generates never finding work at all, because the nearest
  > free workstation was simply further away than they could see.
  >
  > <p>Walking the chunks instead means one lookup per chunk and then straight array reads through
  > its sections, and sections a chunk has nothing in are skipped whole. That is cheap enough to
  > afford a reach worth having: at the default radius this reads about ten times as many blocks
  > as the old search did, for less work than the old one cost.
  >
  > <p>Chunks that are not loaded are skipped rather than generated. Looking for work must never be
  > a reason to generate terrain.
- **L425-L432** [Javadoc] → `private static void report(EntityVillager villager, boolean unemployed, Set<Block> wanted, int candidates)`
  > Says why no workstation was claimed.
  >
  > <p>Written out rather than left as a bare "no", because the reasons are very different
  > problems: a villager that already has a job wanting a workstation of a kind nobody built is
  > nothing like one standing beside a free lectern it cannot path to, and from outside the two
  > look identical - a villager doing nothing.
- **L450-L477** [Javadoc] → `private static BlockPos chooseReachable(EntityVillager villager, final BlockPos origin, List<BlockPos> candidates, long now)`
  > Picks the nearest workstation the villager can actually walk to.
  >
  > <h2>Why nearness alone was not enough</h2>
  > Choosing purely by distance meant claiming whatever was closest as the crow flies, which is
  > routinely something behind a wall - a workstation in a house whose door is blocked is a couple
  > of blocks away and completely out of reach. The villager would then walk at it, and because
  > {@code tryMoveToXYZ} paths to the nearest point it <em>can</em> reach when the target is
  > unreachable, it would settle against the outside of the back wall and stay there.
  >
  > <p>That one mistake accounted for most of what this looked like from the outside: villagers
  > standing at walls, villagers apparently refusing to use doors - they were never routed through
  > a door, because the path they were given did not go into the building at all - and villagers
  > ignoring a perfectly good workstation slightly further off in favour of an unreachable one
  > nearby.
  >
  > <h2>What it costs</h2>
  > Asking the navigator for a path is not free, so only the nearest few are asked about, and each
  > failure is remembered so the next search starts past it. A villager therefore works its way
  > outwards over a few seconds rather than paying for every candidate at once.
  >
  > <p>Anything beyond the navigator's own search range cannot be answered - it will not path that
  > far - and is therefore not claimed. That reach is deliberately set past the search radius, so
  > in practice every candidate gets a real answer; what it rules out is a claim staked on a
  > workstation nobody ever established a route to. Waiting for the unreached timeout to undo
  > those was not good enough - for ten minutes the block is spoken for, and the villager who
  > could actually walk to it cannot have it.
- **L522-L522** [Javadoc] → `private static boolean canReach(EntityVillager villager, BlockPos pos)`
  > @return true if the navigator can find a path that actually arrives at the workstation.
- **L582-L582** [Javadoc] → `private static boolean sharesFace(PathPoint end, BlockPos pos)`
  > @return true if the path ended in a block touching the workstation face to face.

### `JobSiteRegistry`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteRegistry.java`

- **L28-L28** [Javadoc] → `private static final Map<String, Set<Block>> SITES`
  > Career name to the blocks its villagers work at.
- **L31-L31** [Javadoc] → `private static final Map<Block, String> CAREERS_BY_BLOCK`
  > The same mapping the other way round, for working out what job a block offers.
- **L39-L41** [Javadoc] → `public static void load()`
  > Parses the configured mapping. Safe to call repeatedly; re-reads on a config change.
- **L100-L104** [Javadoc] → `public static Set<Block> sitesFor(EntityVillager villager)`
  > @return the blocks this villager works at, empty if its career has none registered
  >
  > <p>Empty is the ungated case: a career nobody mapped, or one whose blocks are all missing.
- **L115-L115** [Javadoc] → `public static boolean hasSite(EntityVillager villager)`
  > @return true if this villager's career has at least one workstation to go to.
- **L120-L124** [Javadoc] → `public static String careerForBlock(Block block)`
  > @return the career this block offers, or null if it is not a workstation.
  >
  > <p>Used when an unemployed villager claims a block, to work out what job it just took.
- **L133-L133** [Javadoc] → `public static boolean isWorkstation(Block block)`
  > @return true if any career works at this block.
- **L138-L146** [Javadoc] → `public static Collection<Block> allSites()`
  > @return every block some career works at, in the order the mapping lists them
  >
  > <p>This is what village generation draws its workstations from, so the blocks a village is
  > built with and the blocks a villager will take a job at are the same set by construction -
  > generating a workstation nobody can be employed at is not a mistake this can make. A pack that
  > remaps a career therefore also changes what its villages are built with, which is the
  > behaviour worth having.
- **L154-L154** [Javadoc] → `public static boolean isSiteFor(EntityVillager villager, World world, BlockPos pos)`
  > @return true if the block at this position is the villager's workstation.
- **L159-L165** [Javadoc] → `private static String careerName(EntityVillager villager)`
  > @return the villager's career name, or null before it has picked one.
  >
  > <p>A villager has no career until its trade list is first built, which means an untraded
  > villager has no workstation to seek. That is the correct behaviour rather than a gap: it has
  > nothing to restock either.

### `JobSiteTickets`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteTickets.java`

- **L10-L10** [Javadoc] → `public final class JobSiteTickets`
  > Workstation tickets: {@link PoiTickets} for {@link PoiTickets.Kind#JOB}.
- **L37-L37** [Javadoc] → `public static void reloadForTest(World world)`
  > Self-test hook; see {@link PoiTickets#reloadForTest}.
- **L42-L42** [Javadoc] → `public static void forgetForTest(World world)`
  > Self-test hook; see {@link PoiTickets#forgetForTest}.

### `JobSiteWork`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/JobSiteWork.java`

- **L12-L14** [Javadoc] → `public static boolean canRestock(EntityVillager villager)`
  > @return true if the villager is allowed to restock right now

### `LongPathFinder`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/LongPathFinder.java`

- **L18-L18** [Javadoc] → `private static final int NODES_PER_BLOCK`
  > 1.14's budget: nodes per block of search range.
- **L21-L21** [Javadoc] → `private static final int ACCURACY`
  > How close counts as there: 1.14's valid range for a job site or a bed, in blocks, Manhattan.
- **L24-L24** [Javadoc] → `private static final int VANILLA_NODES`
  > 1.12's own budget, which this never goes below.
- **L30-L35** [Javadoc] → `public static Path find(EntityLiving entity, BlockPos target, float range)`
  > @return a path towards the block, or null if the entity cannot path at all from where it is
  >
  > <p>Like the game's, a path that cannot reach the target comes back ending at the closest point it
  > did reach. Callers decide whether that is good enough.
- **L67-L70** [Javadoc] → `private static boolean canNavigate(EntityLiving entity)`
  > Whether the navigator would look for a path at all right now: {@code PathNavigateGround}'s rule,
  > on the ground, swimming, or riding. Its own check is protected.
- **L75-L89** [Javadoc] → `private static Path search(EntityLiving entity, NodeProcessor processor, PathPoint from, PathPoint to, float maxDistance, int budget)`
  > 1.14.4's {@code PathFinder.func_224779_a}, for one target: Euclidean step costs, the distance to
  > the target weighted by 1.5 as the heuristic, the search range measured from the start, and done
  > as soon as a node is within {@value #ACCURACY} block (Manhattan) of the target.
  >
  > <h2>Why villagers walked to the wrong side of the wall</h2>
  > This used to be 1.12's search with 1.14's budget, and 1.12's stops only on the target block
  > itself. A workstation or a bed is never a node anyone stands in, so every search ran through its
  > whole budget and handed back the node nearest the target by Manhattan distance - for a lectern in
  > a house, very often the grass outside its back wall, three blocks away through stone, rather than
  > the floor inside the door. 1.14 asks for the job site's valid range (one block, {@code
  > GatherPOITask}) and stops on it, and its greedier heuristic gets through the door long before the
  > budget runs out. Measured on eight generated villages, a third of the workstations were out of
  > reach before this and their villagers stayed unemployed.
- **L174-L185** [Javadoc] → `private static int fitting(EntityLiving entity, PathPoint[] options, int count)`
  > Drops the options the entity would not actually fit into, and returns how many are left.
  >
  > <h2>Why carpet stranded villagers</h2>
  > 1.12's walk node processor treats a carpet, snow layer or other thin block as open air: a
  > node on it is walkable when two blocks of headroom sit above the floor block. But the entity
  > stands on top of the carpet, a sixteenth higher, and a villager is 1.95 tall - so under a
  > ceiling two blocks up it no longer fits. The search sent villagers across exactly such carpets
  > in plains houses, and they stood pressed against the step all night, the path reaching the
  > bed on paper so the give-up clock never ran. This checks the entity's own box, standing on
  > whatever the node's block really is, before the node is used.

### `MasonCareer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/MasonCareer.java`

- **L22-L22** [Javadoc] → `private static final int GRANITE`
  > Metadata for the stone variants, which are one block with subtypes in 1.12.2.
- **L30-L30** [Javadoc] → `private static final int CHISELED_STONE_BRICK`
  > Chiseled stone brick, likewise a metadata variant here.
- **L33-L33** [Javadoc] → `private static final net.minecraft.block.Block[] GLAZED`
  > 1.12.2 gives each glazed terracotta colour its own block rather than a metadata value.
- **L50-L54** [Javadoc] → `public static void register()`
  > Adds the career to the smith profession. Safe to call more than once.
  >
  > <p>Called after registries are populated, since it needs the vanilla profession to exist.
- **L110-L110** [Javadoc] → `private static EntityVillager.ITradeList terracotta()`
  > One of the sixteen stained terracottas, which are metadata on a single block here.
- **L127-L132** [Javadoc] → `private static EntityVillager.ITradeList buy(ItemStack stack, int count)`
  > The villager buys: the player hands over {@code count} of the stack for one emerald.
  >
  > <p>Vanilla's {@code EmeraldForItems} takes only an {@link net.minecraft.item.Item} and so
  > cannot express a metadata variant, which most of a mason's stone is.
- **L137-L137** [Javadoc] → `private static EntityVillager.ITradeList sell(ItemStack stack, int count)`
  > The villager sells: one emerald buys {@code count} of the stack.
- **L142-L144** [Javadoc] → `private static class BuyStack implements EntityVillager.ITradeList`
  > Buys a stack of a specific metadata variant for one emerald.
- **L163-L168** [Javadoc] → `private static class OneOf implements EntityVillager.ITradeList`
  > Picks one of several trades at random.
  >
  > <p>1.12.2 adds every trade a career tier lists, where 1.14 picks a couple from a longer set.
  > Without this a mason would offer thirty-two terracotta trades at once.

### `MobGriefingExemption`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/MobGriefingExemption.java`

- **L18-L18** [Javadoc] → `private static Method pickUp`
  > {@code EntityLiving.updateEquipmentIfNeeded}, which the villager overrides to take food and seeds.
- **L22-L22** [Javadoc] → `public static boolean allowsFarming(EntityVillager villager)`
  > @return true if this villager may farm: the gamerule allows it, or the setting overrides it
- **L27-L30** [Javadoc] → `public void onLivingUpdate(LivingEvent.LivingUpdateEvent event)`
  > 1.12.2's own pickup, for when the gamerule kept it from running: every item lying within a
  > block of the villager, offered to it the same way.

### `PoiTickets`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/PoiTickets.java`

- **L31-L31** [Javadoc] → `public enum Kind`
  > The kinds of point of interest that take one villager each.
- **L33-L33** [Javadoc] → `JOB("Tickets"), /** A bed, by its head: 1.14's home. */ HOME("Homes")`
  > A workstation: 1.14's job site.
- **L35-L35** [Javadoc] → `HOME("Homes")`
  > A bed, by its head: 1.14's home.
- **L45-L45** [Javadoc] → `private static final String NAME`
  > The file name kept from when this held job sites only, so a world that has one keeps it.
- **L48-L63** [Javadoc] → `private static final long ABSENT_LIMIT`
  > How long a holder may be missing <em>while its block's surroundings are loaded</em> before the
  > block is freed: three game days.
  >
  > <h2>The rule</h2>
  > As in 1.14, a holder that is merely unloaded keeps its block, however long it stays unloaded -
  > time with the block's own area unloaded never counts. The clock only runs while the area around
  > the block ({@link #ABSENT_AREA} blocks) is loaded and the holder is not loaded anywhere in the
  > dimension, which is what a villager that no longer exists looks like: its village is right there
  > and it is not in it. Seeing the holder again, anywhere in the dimension, wipes the clock.
  >
  > <p>Deaths, profession changes, broken blocks and dimension changes free a block at once; this is
  > only for owners removed by something that never told anyone (a mod deleting entities, an edited
  > or trimmed save), which would otherwise hold their block forever. Three days of a loaded village
  > without its villager is far past anything a living one does.
- **L66-L66** [Javadoc] → `private static final int ABSENT_AREA`
  > How far around the block must be loaded for an absent holder's clock to run.
- **L69-L72** [Javadoc] → `private static final long ABSENT_STEP`
  > The most one check adds to a holder's absence. Checks come at least every autosave (900 ticks);
  > a longer gap means nobody was looking - the area was very likely unloaded - so it is not counted.
- **L77-L77** [Javadoc] → `private final Map<UUID, Long> absentTicks`
  > Loaded-area ticks each absent holder has been missing, by holder. Saved.
- **L80-L80** [Javadoc] → `private final Map<UUID, Long> lastChecked`
  > When each absent holder was last checked, or none if that check did not count. Not saved.
- **L108-L108** [Javadoc] → `public static UUID holder(Kind kind, World world, BlockPos pos)`
  > @return who holds this block, or null if nobody does.
- **L115-L118** [Javadoc] → `public static boolean isFreeFor(Kind kind, World world, BlockPos pos, EntityVillager villager)`
  > @return true if this villager may hold the block: nobody does, it already does, or the holder on
  > record is gone.
- **L137-L144** [Javadoc] → `public static boolean take(Kind kind, World world, BlockPos pos, EntityVillager villager)`
  > Takes the block for this villager if it may; @return true if it now holds it.
  >
  > <p>This is also how a claim from a save made before the register existed is settled: the first
  > villager carrying it to be asked gets the ticket. Whoever else carries it learns it lost only
  > from partial information - the others may have been unloaded - so callers treat that loss
  > gently; see {@link JobSite#validated} and {@code HomeSite.validated}.
- **L162-L162** [Javadoc] → `public static void release(Kind kind, World world, BlockPos pos, EntityVillager villager)`
  > Gives the block up, if this villager is the one holding it.
- **L172-L172** [Javadoc] → `public static void releaseBlock(Kind kind, World world, BlockPos pos)`
  > The block itself is gone.
- **L184-L184** [Javadoc] → `static void releaseAll(World world, UUID owner)`
  > Everything this villager holds, of every kind, for a villager leaving for good.
- **L214-L214** [Javadoc] → `private static boolean isRightBlock(Kind kind, World world, BlockPos pos)`
  > @return true if the block at a loaded position is still the kind this ticket is for.
- **L221-L221** [Javadoc] → `private void seen(UUID holder)`
  > The holder is loaded: its absence clock, if it had one, starts over.
- **L239-L243** [Javadoc] → `private boolean isStale(Kind kind, World world, BlockPos pos, UUID holder)`
  > @return true if the holder on record no longer stands behind the ticket: loaded but dead, loaded
  > but claiming something else, or missing from a loaded village for {@link #ABSENT_LIMIT} ticks.
  > A holder that is only unloaded is never stale.
- **L271-L278** [Javadoc] → `private void sweep(World world)`
  > Drops tickets nothing stands behind any more, on each world save: a loaded block that is no
  > longer a workstation or a bed (broken while this mod was not watching - another mod, a trimmed
  > or edited chunk), a loaded holder that is dead or claims something else, and a holder missing
  > from its loaded village for {@link #ABSENT_LIMIT} ticks. Unloaded blocks and unloaded holders
  > are left alone. Running this every save is also what keeps an absent holder's clock moving when
  > nobody happens to want its block.
- **L365-L365** [Javadoc] → `public static void reloadForTest(World world)`
  > Writes the register out and reads it back into a fresh one, as a save and load does.
- **L376-L376** [Javadoc] → `public static Map<BlockPos, UUID> holdersForTest(Kind kind, World world)`
  > @return a copy of who holds what, straight from the register, for checking a save and load.
- **L382-L382** [Javadoc] → `public static void forgetForTest(World world)`
  > Empties the register, as a save from before it existed has none.
- **L397-L397** [Javadoc] → `public static final class Events`
  > Watches villagers enter and leave each server world.
- **L415-L420** [Javadoc] → `public void onTravel(EntityTravelToDimensionEvent event)`
  > A villager leaving for another dimension gives up its workstation and its bed here, in the
  > dimension it is leaving: the blocks are not where it is going. Its claims are cleared before
  > the copy that arrives on the other side is made, so that copy never looks its old positions
  > up in the new dimension's register. Not run if another mod cancels the trip.
- **L436-L440** [Javadoc] → `private static final class Listener implements IWorldEventListener`
  > A villager removed dead - killed, turned into a zombie villager, gone to another
  > dimension - gives up its workstation and its bed. Unloading with its chunk is not leaving: it
  > keeps them, however long it stays unloaded.
- **L449-L449** [Javadoc] → `public void onEntityAdded(Entity entity)`
  > A holder loaded anywhere in the dimension is not missing, wherever its blocks are.

### `SpawnSource`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/SpawnSource.java`

- **L26-L26** [Javadoc] → `private static final Map<Integer, Long> MADE_AT`
  > Per dimension, the tick a player last made a villager on.
- **L29-L29** [Javadoc] → `public static boolean isPlayerMade(EntityVillager villager)`
  > @return true if a player made this villager with an egg or a bare /summon

### `UnreachableSites`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/UnreachableSites.java`

- **L13-L13** [Javadoc] → `private static final long FORGET_AFTER`
  > Ticks a failure is remembered for.
- **L31-L39** [Javadoc] → `static void forget(BlockPos pos)`
  > Clears every villager's grudge against one position.
  >
  > <p>For when a workstation appears there. A failure recorded against a position outlives the
  > block it was about - break a lectern while a villager is on its way to it and the attempt
  > fails, which is remembered - so a lectern put straight back could be ignored for the rest of
  > the minute by the one villager most likely to want it. The note was about a block that no
  > longer exists; a new one deserves a fresh attempt.
- **L58-L63** [Javadoc] → `private static void prune(long now)`
  > Drops everything old.
  >
  > <p>Swept on write rather than on a timer: writes are rare - a villager only records one when it
  > has actually failed to reach somewhere - and it means nothing has to own a schedule.

### `WorkPathing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/WorkPathing.java`

- **L20-L20** [Javadoc] → `private static final UUID REACH`
  > The modifier older versions put on the follow range, found by id so it can be taken off.
- **L26-L28** [Javadoc] → `public enum Walk`
  > How a walk to a claim went, as 1.14's {@code WalkToTargetTask} sees it.
- **L30-L30** [Javadoc] → `REACHES, /** * No path arrives, but the villager is walking the nearest part of the way, or towards the * target, and will ask again from there. The can't-reach clock runs meanwhile.`
  > A path that arrives was found, and the villager is on it.
- **L32-L35** [Javadoc] → `PARTIAL, /** * The villager is off the ground - mid-hop up a step, falling, climbing - and no path can be * searched from there. Not an answer about the target: ask again in a moment, and lea`
  > No path arrives, but the villager is walking the nearest part of the way, or towards the
  > target, and will ask again from there. The can't-reach clock runs meanwhile.
- **L37-L41** [Javadoc] → `WAITING, /** No way at all from here. */ NONE`
  > The villager is off the ground - mid-hop up a step, falling, climbing - and no path can be
  > searched from there. Not an answer about the target: ask again in a moment, and leave the
  > can't-reach clock alone.
- **L43-L43** [Javadoc] → `NONE`
  > No way at all from here.
- **L50-L50** [Javadoc] → `public boolean answered()`
  > @return true when this walk says whether the target can be reached, which WAITING does not
- **L56-L56** [Javadoc] → `private static final double MARGIN`
  > How far past the radius the reach goes, so a claim at the edge of it can still be walked to.
- **L59-L62** [Javadoc] → `public static Path pathTo(EntityVillager villager, BlockPos pos)`
  > @return a path to the target with 1.14's search budget - see {@link LongPathFinder} - which may
  > end short of it when no route arrives
- **L73-L73** [Javadoc] → `public static boolean arrives(@Nullable Path path, BlockPos pos)`
  > @return true if the path ends against the target rather than merely near it
- **L81-L97** [Javadoc] → `public static Walk walk(EntityVillager villager, BlockPos pos, double speed)`
  > Starts the villager walking to its workstation or bed, as 1.14's {@code WalkToTargetTask} does.
  >
  > <h2>Partial paths are walked, as in 1.14</h2>
  > This used to drop any path that did not arrive, so a villager behind a fence would not stand
  > pressed against it. With 1.12's 200-node search, though, nearly every path across a village fell
  > short, so a villager forty blocks from its bed was told there was no way home. It stood still,
  > gave the bed up a minute later, found nothing reachable from the edge of the village, and spent
  > the night there.
  >
  > <p>1.14 does neither. Its search has the budget to cross a village ({@link LongPathFinder}). When
  > a path still does not arrive, the villager walks it anyway and asks again from where it ends.
  > Only the can't-reach clock remembers that the path fell short, so a target that really is walled
  > off is still given up after a minute, and the villager at the fence stands there for that minute
  > and no longer. When there is no path at all, it takes a few steps towards the target, as 1.14
  > does, and tries again from there.
- **L135-L139** [Javadoc] → `public static boolean walkTo(EntityVillager villager, BlockPos pos, double speed)`
  > Starts the villager walking to the target only if a path arrives.
  >
  > @return true if a path reaching the target was found and the villager is on its way
- **L150-L162** [Javadoc] → `public static boolean follow(EntityVillager villager, Path path, double speed)`
  > Hands the navigator a path this mod found, and makes it forget the target it last searched for
  > itself.
  >
  > <h2>Why the villagers wandered off at night</h2>
  > 1.12's {@code PathNavigate} remembers the block of its last own search in {@code targetPos}, and
  > {@code setPath} leaves that alone. When a block changes near a path - a door opening is enough -
  > {@code PathWorldListener} calls {@code updatePath}, which throws the current path away and
  > searches again to {@code targetPos}. So a villager walking to bed along a path from here would
  > turn round at the first door and set off for wherever its wander goal last picked. With no
  > target remembered, {@code updatePath} only flags a later retry and the path stands; the goals
  > here re-path themselves when it runs out.
- **L178-L184** [Javadoc] → `public static void removeStale(EntityVillager villager)`
  > Takes off a modifier left behind by an older version of this mod.
  >
  > <p>Attributes are saved with the entity, so a villager that met the version which applied this
  > permanently is still carrying it - and would go on searching the larger volume forever, on a
  > world where nothing was doing that deliberately any more.
- **L193-L199** [Javadoc] → `public static double effectiveRange(EntityVillager villager)`
  > @return how far a path for this villager will actually be searched
  >
  > <p>Not the same as reading the attribute: the extra reach is only on the villager while a path
  > is being worked out, so anything asking outside that window sees the base figure and would
  > wrongly conclude the villager cannot path that far.

### `WorkstationIndex`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/job/WorkstationIndex.java`

- **L27-L34** [Javadoc] → `private static final long REBUILD_AFTER`
  > Ticks before a chunk is read again regardless.
  >
  > <p>Only a safety net: a workstation placed or broken throws its chunk's entry away at once, so
  > this exists for the rare block that changes by some other route. Reading a chunk is tens of
  > thousands of block lookups, and doing that to every chunk around every village every couple of
  > minutes is a real cost for a case that hardly ever happens.
- **L41-L41** [Javadoc] → `final List<BlockPos> bells`
  > Bells: 1.14's meeting points, where villagers gather in the afternoon.
- **L67-L67** [Javadoc] → `private static final Map<Integer, Map<Long, Entry>> WORLDS`
  > Dimension to chunk to what is in it.
- **L85-L89** [Javadoc] → `public static List<BlockPos> workstationsIn(World world, int chunkX, int chunkZ)`
  > @return the workstations in this chunk, or an empty list if it is not loaded
  >
  > <p>Never generates a chunk. Looking for work must not be a reason to build terrain.
- **L94-L100** [Javadoc] → `public static List<BlockPos> bedsIn(World world, int chunkX, int chunkZ)`
  > @return the beds in this chunk, or an empty list if it is not loaded
  >
  > <p>Only the head of each bed. A bed is two blocks and one home, and counting both would give
  > a village twice the beds it has - which, with beds standing in for 1.14's population marker,
  > is twice the villagers and twice the golems.
- **L105-L105** [Javadoc] → `public static List<BlockPos> bellsIn(World world, int chunkX, int chunkZ)`
  > @return the bells in this chunk, or an empty list if it is not loaded
- **L139-L139** [Javadoc] → `private static Entry scan(Chunk chunk, long now)`
  > Reads a chunk once. Sections it has nothing in are skipped whole, which is most of a column.
- **L179-L179** [Javadoc] → `static boolean isBell(IBlockState state)`
  > @return true if this is a bell - this mod's, or Future MC's twin of it.
- **L186-L186** [Javadoc] → `static boolean isBedHead(IBlockState state)`
  > @return true if this is the head half of a bed, the half a villager calls home.
- **L192-L204** [Javadoc] → `static BlockPos bedHeadOf(IBlockState state, BlockPos pos)`
  > @return where the head of this bed is, or null if the block is not part of one
  >
  > <h2>Why the foot has to be followed to the head</h2>
  > A bed is two blocks and the index records only the head, but the block a player <em>places</em>
  > is the foot - that is the one the item goes into, and the one the place event reports. Testing
  > the reported block for a head therefore said no to every bed ever laid, and the chunk's entry
  > was left as it was until the rebuild timer came round ten minutes later. From the outside: a
  > bed you just put down that no villager can see and no debug view will draw.
  >
  > <p>Following the foot round to the head fixes both halves of that, and works for breaking too -
  > either half breaks the whole bed, and the head is the record that has to go.
- **L220-L238** [Javadoc] → `private static void apply(World world, BlockPos pos, boolean present, boolean bed)`
  > Applies a single known change to a chunk's entry, rather than re-reading the chunk.
  >
  > <h2>Why the chunk is not simply re-read</h2>
  > It was, and it is the reason a lectern broken and replaced in quick succession could be
  > ignored for the best part of ten minutes.
  >
  > <p>The block events say what changed, but they are cancellable, and a cancellable event fires
  > with the world in the state it would be rolled back to. {@code BreakEvent} in particular runs
  > while the block is still standing. Throwing the entry away and letting the next villager to
  > ask rebuild it therefore re-reads the world at exactly the wrong moment: the rebuilt entry
  > records the block as still there, or the newly placed one as not there yet, and that answer
  > is then cached until the rebuild interval comes round. Whether it happened at all depended on
  > whether a villager searched in the same tick, which is what made the wait unpredictable.
  >
  > <p>Applying the change the event describes needs no reading at all, so it cannot be caught out
  > by when it runs. The list is replaced rather than edited because callers iterate the one they
  > were handed.
- **L260-L260** [Javadoc] → `public static void invalidateAll()`
  > Drops everything the index knows, so a config change to the mapping takes effect at once.
- **L272-L288** [Javadoc] → `public static void onPopulated(PopulateChunkEvent.Post event)`
  > Forgets the chunks a population pass has just written into.
  >
  > <h2>Why naturally generated beds went unseen</h2>
  > A chunk exists, and can be asked about, before it is decorated. Village houses, their beds and
  > their workstations are written in the population pass, and that pass runs only once the chunk's
  > neighbors are loaded too, often well after the villagers in the next chunk over have asked about
  > it. Nothing in population fires a place event. So the first answer, an empty one, read before the
  > houses were built, was kept for ten minutes. A newly generated village looked to its own
  > villagers like a village with no beds and no workstations, and the bed a villager did find on the
  > first evening could be the only one it knew of.
  >
  > <p>1.14 records points of interest as the blocks are set, so it never has this gap. Here the
  > population pass for chunk (x, z) writes into the area from x*16+8 to x*16+23 (and the same in z),
  > which covers that chunk and its three neighbors on the positive side. Forgetting those four has
  > them read again, with the houses in them, the next time anybody asks.
- **L311-L314** [Javadoc] → `/** Drops a chunk's entry so it is read again next time`
  > Both handlers run last, so a placement or a break another mod goes on to cancel is not one we
  > ever hear about - Forge does not deliver a cancelled event unless asked to.
- **L315-L315** [Javadoc] → `private static void forget(World world, BlockPos pos)`
  > Drops a chunk's entry so it is read again next time; bells are rare enough not to patch in place.

### `LookAndFeel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/lookfeel/LookAndFeel.java`

- **L17-L17** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides.

### `Cartography`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/Cartography.java`

- **L21-L21** [Javadoc] → `public static MapDecoration.Type icon(String name)`
  > @return the decoration for one of today's icons (Core's), or the red marker if it is unknown

### `CrouchSync`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/CrouchSync.java`

- **L23-L23** [Javadoc] → `public static final int PACKET_ID`
  > Network id, after the 1.14 completion streams' 10-19.
- **L26-L26** [Javadoc] → `private static volatile Boolean serverSays`
  > Client side: what the server said; null when not connected to a server that runs this mod.
- **L44-L44** [Javadoc] → `static boolean active()`
  > @return the short crouch on this thread's side: the server's setting, and on a client what the server sent
- **L53-L53** [Javadoc] → `static boolean crawling()`
  > @return crawling on this thread's side: the server's setting, and on a client what the server sent
- **L75-L75** [Javadoc] → `public void onServerTick(TickEvent.ServerTickEvent event)`
  > Once a second: a changed setting reaches everyone.

### `Mechanics`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/Mechanics.java`

- **L63-L63** [Javadoc] → `static final float[] STICK_CHANCES`
  > 1.14's {@code leaves} loot table: the stick entry's {@code table_bonus} chances by Fortune level.
- **L66-L66** [Javadoc] → `private static final Map<Explosion, Set<BlockPos>> TNT`
  > TNT explosions running right now (between Detonate and the end of the tick), by the positions they break.
- **L74-L74** [Javadoc] → `public static void preInit()`
  > Pre-init, both sides.
- **L112-L112** [Javadoc] → `public static void init()`
  > Init, both sides, once sounds are registered.
- **L119-L119** [Javadoc] → `public static boolean crawling()`
  > @return this mod's crawling switch: the server's, which a client is told when it joins (see CrouchSync)
- **L124-L124** [Javadoc] → `public static boolean crouch()`
  > @return the short crouch's switch: the server's, which a client is told when it joins (see CrouchSync)
- **L163-L163** [Javadoc] → `static boolean inActiveRaid(EntityLiving mob)`
  > @return true if the mob is in a raid that is still going: 1.14's {@code hasActiveRaid}
- **L173-L176** [Javadoc] → `public void onLivingUpdate(LivingEvent.LivingUpdateEvent event)`
  > 1.14's {@code VindicatorEntity.updateAITasks}: while it stands where a raid is, its path may run through wooden
  > doors (which the door goal then breaks). Here only on the difficulties the door can break on.
- **L201-L204** [Javadoc] → `public void onDetonate(ExplosionEvent.Detonate event)`
  > 1.14 (19w11a): blocks broken by TNT and TNT minecarts all drop ({@code tnt_explosion_drop_decay} false). Lowest
  > priority, so the list is what other mods left. The chance itself is set as each block drops, below.
- **L233-L233** [Javadoc] → `public void onHarvestTnt(BlockEvent.HarvestDropsEvent event)`
  > Lowest priority: after any mod that changes the drops, before they are rolled against the chance.
- **L252-L256** [Javadoc] → `public void onHarvestLeaves(BlockEvent.HarvestDropsEvent event)`
  > 1.14 (18w43a): oak, spruce, birch, jungle, acacia and dark oak leaves drop 1 or 2 sticks, 2% of the time, more with
  > Fortune ({@link #STICK_CHANCES}), on decay too, never when sheared (1.12.2's shears take the leaves before any
  > drops) or broken with Silk Touch. Other mods' leaves keep their own drops.
- **L280-L283** [Javadoc] → `public void onDrops(LivingDropsEvent event)`
  > 1.14: a creeper killed by any skeleton drops a disc ({@code AbstractSkeletonEntity}). 1.12.2's creeper checks for
  > {@code EntitySkeleton} only, so strays and wither skeletons gave nothing; those get it here.
- **L300-L304** [Javadoc] → `public void onDeath(LivingDeathEvent event)`
  > 1.14 (19w11a): a hit from a tamed wolf counts as its owner's: {@code LivingEntity.hurt} sets
  > {@code lastHurtByPlayer} to the owner, where 1.12.2 sets {@code attackingPlayer} to null. So a mob a wolf kills
  > drops what only player kills drop.
- **L333-L333** [Javadoc] → `public void onFuel(FurnaceFuelBurnTimeEvent event)`
  > 1.14 (18w43a): a dead bush burns for 100 ticks, half an item.
- **L342-L342** [Javadoc] → `public void onArrow(ProjectileImpactEvent.Arrow event)`
  > 1.14 (18w43a): an arrow breaks a chorus flower it hits, and the flower drops ({@code ChorusFlowerBlock.onProjectileHit}).
- **L359-L362** [Javadoc] → `public void onCheckSpawn(LivingSpawnEvent.CheckSpawn event)`
  > 1.14: {@code NaturalSpawner} refuses a mob that would despawn the moment it spawned, more than 128 blocks from
  > every player ({@code removeWhenFarAway}). 1.12.2 spawns it and {@code despawnEntity} removes it the next tick.

### `MechanicsSounds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/MechanicsSounds.java`

- **L46-L46** [Javadoc] → `static void registerImitations()`
  > Init: the parrot learns the two raiders (1.12.2 keeps the list in a static map).
- **L52-L52** [Javadoc] → `public static SoundEvent instrument(IBlockState below)`
  > 1.14's {@code NoteBlockInstrument.byState} for the six new instruments, by the block under the note block.
- **L94-L98** [Javadoc] → `public void onNote(NoteBlockEvent.Play event)`
  > A note block over one of the six blocks plays its 1.14 instrument. 1.12.2's block event has no way to name a
  > new sound, so the server cancels it and plays the note itself, with vanilla's pitch, volume, category and
  > note particle; the cancelled event is never sent on to clients.

### `ModernRecipes`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/ModernRecipes.java`

- **L53-L53** [Javadoc] → `static String oreName(EnumDyeColor color)`
  > {@code dyeLightGray} and the rest, from the color's 1.12.2 unlocalized name ({@code silver} is light gray).
- **L62-L62** [Javadoc] → `private static void shapeless(IForgeRegistry<IRecipe> registry, String name, String group, ItemStack result, List<String> changed, Object... items)`
  > Swaps vanilla's shaped recipe for a shapeless one of the same name; one another mod changed is left alone.

### `ModernSiege`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/ModernSiege.java`

- **L86-L86** [Javadoc] → `public void forceTonight()`
  > For the self-tests: starts tonight's siege as midnight's one-in-ten would.
- **L92-L92** [Javadoc] → `public int zombiesToSpawn()`
  > @return zombies still to come tonight
- **L156-L156** [Javadoc] → `private boolean canZombieSpawn(BlockPos pos)`
  > {@code Monster.checkMonsterSpawnRules} for a zombie: dark enough, a block to stand on, room.
- **L168-L168** [Javadoc] → `public void onLoad(WorldEvent.Load event)`
  > The overworld's siege becomes 1.14's (1.14 runs sieges in the overworld only).
- **L183-L183** [Javadoc] → `public static ModernSiege of(WorldServer world)`
  > @return the overworld's siege, if it is this one

### `Parity114`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/Parity114.java`

- **L75-L75** [Javadoc] → `private static final String FIRE`
  > {@code Entity.fire}, private: the fire ticks left.
- **L78-L78** [Javadoc] → `private static final Map<Entity, Integer> FIRE_BEFORE`
  > Fire ticks of each living thing an arrow is about to hit, before the arrow's own fire is put on it.
- **L99-L99** [Javadoc] → `static void huntFoxes(EntityWolf wolf)`
  > 1.14's wolf: foxes are prey too, at the sheep-and-rabbit task's priority, while it is untamed.
- **L113-L113** [Javadoc] → `public static final class HuntFox extends EntityAITargetNonTamed<EntityFox>`
  > The wolf's fox task, its own class so it is recognized and added once.
- **L120-L120** [Javadoc] → `static void seeToAttack(EntityBlaze blaze)`
  > Swaps 1.12.2's fireball attack for 1.14.3's, which needs line of sight.
- **L135-L135** [Javadoc] → `public static final class BlazeAttack extends EntityAIBase`
  > 1.14.3's {@code BlazeAttackGoal}: 1.12.2's, but it strikes and throws only at a target it can see.
- **L233-L233** [Javadoc] → `public static boolean inRaid(EntityVillager villager)`
  > @return true if an active raid that is not over is going on around the villager
- **L242-L242** [Javadoc] → `static void sweat(WorldServer world, EntityLivingBase entity)`
  > 1.14's {@code addParticlesAroundSelf(SPLASH)}: five drops about the body.
- **L275-L275** [Javadoc] → `public static EntityAgeable foal(AbstractHorse parent, ItemStack egg, @Nullable EntityPlayer player)`
  > 1.14's {@code AgeableEntity.processInteract} with a spawn egg: a foal of the same kind, beside it.
- **L297-L297** [Javadoc] → `public static void registerShearing()`
  > Wraps whatever shears do in a dispenser now (Buzzy Bees' hives, say): sheep first, as 1.14.
- **L314-L314** [Javadoc] → `public static boolean shearSheep(World world, BlockPos front, ItemStack shears)`
  > 1.14's {@code ShearsDispenseBehavior}: the first shearable adult sheep in the block, wool dropped, shears worn.
- **L360-L360** [Javadoc] → `public static void onAttack(LivingAttackEvent event)`
  > The arrow's hit, before the shield: a blocked flaming arrow leaves its target's fire as it was.
- **L373-L373** [Javadoc] → `public static boolean shieldBlocks(EntityLivingBase target, DamageSource source)`
  > 1.12.2's {@code EntityLivingBase.canBlockDamageSource}, private: a raised shield facing the hit.
- **L412-L412** [Javadoc] → `public static final class BannerCopy extends RecipesBanners.RecipeDuplicatePattern`
  > 1.14's {@code BannerDuplicateRecipe}: 1.12.2's, but a banner with more than six patterns is not copied.
- **L428-L428** [Javadoc] → `public static void init()`
  > From init: what needs the registries filled.
- **L438-L438** [Javadoc] → `public static IBehaviorDispenseItem shearsBehavior()`
  > For the tests: the shears behavior now registered.
- **L443-L443** [Javadoc] → `public static List<EntityAITasks.EntityAITaskEntry> tasks(EntityLiving mob, boolean target)`
  > For the tests.

### `SugarCane`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/SugarCane.java`

- **L25-L25** [Javadoc] → `private static final EnumFacing[] ORDER`
  > {@code World.notifyNeighborsOfStateChange}'s order.
- **L29-L29** [Javadoc] → `private static final Map<World, Map<BlockPos, Long>> PENDING`
  > Canes waiting for their tick, by world: position to the world time it is due.
- **L39-L39** [Javadoc] → `public static boolean doomed(World world, BlockPos pos)`
  > @return true if a cane stands here that can no longer stay
- **L45-L45** [Javadoc] → `public static int pending(World world)`
  > @return how many canes are waiting for their tick in this world; for the self-test
- **L105-L105** [Javadoc] → `public static void tick(World world)`
  > Breaks the canes due by now; public for the self-test.

### `Targeting`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/Targeting.java`

- **L31-L31** [Javadoc] → `public static boolean sparesBaby(@Nullable EntityLivingBase target)`
  > @return true if a villager target is allowed under {@link ModConfig.Mechanics#illagersSpareBabies}
- **L36-L39** [Javadoc] → `public static boolean noticed(EntityLiving looker, @Nullable EntityLivingBase target)`
  > @return false if {@link ModConfig.Mechanics#invisibilityHides} is on and the target is too hidden to be noticed
  > from where the looker stands (1.14's {@code TargetingConditions} range test)
- **L50-L50** [Javadoc] → `public static double visibility(@Nullable EntityLiving looker, EntityLivingBase target)`
  > 1.14's {@code LivingEntity.getVisibilityPercent}.
- **L76-L76** [Javadoc] → `static float armorCover(EntityLivingBase target)`
  > 1.14's {@code getArmorCoverPercentage}: the share of the four armor slots that hold something.
- **L89-L94** [Javadoc] → `public static int restrict(final EntityLiving owner, Class<?> targetClass, final TargetTest test)`
  > Adds a test to every nearest-target task in the list whose target class can hold {@code targetClass}: a villager
  > task for {@code EntityVillager}, a guardian's any-living task for {@code EntityLivingBase}.
  >
  > @return how many tasks were changed
- **L119-L119** [Javadoc] → `public interface TargetTest`
  > A target test for one looker.
- **L124-L124** [Javadoc] → `static final class Restricted implements Predicate<Object>`
  > The task's own selector (vanilla's suitability test), then ours.

### `VanillaAdvancements`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/VanillaAdvancements.java`

- **L61-L61** [Javadoc] → `public static void check(MinecraftServer server)`
  > Changes the loaded Two by Two and A Balanced Diet if they are new; public for the self-test.
- **L96-L99** [Javadoc] → `public static ResourceLocation kept(IForgeRegistry<?> registry, String path)`
  > @return the name of the copy in use: this mod's, or Future MC's when that one is kept or this mod's is off;
  >         null when neither is registered
- **L112-L112** [Javadoc] → `private static boolean bred(Advancement two, String name, @Nullable ResourceLocation entity) throws IllegalAccessException`
  > One more bred_animals criterion with a child of this type.
- **L124-L124** [Javadoc] → `private static boolean ate(Advancement diet, String name, @Nullable ResourceLocation food) throws IllegalAccessException`
  > One more consume_item criterion for this item.
- **L136-L136** [Javadoc] → `private static boolean add(Advancement advancement, String name, ICriterionInstance instance) throws IllegalAccessException`
  > @return true if the criterion was added (false if the advancement already had it)

### `GuiBookEditor`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/client/GuiBookEditor.java`

- **L66-L66** [Javadoc] → `public GuiBookEditor(EntityPlayer player, ItemStack book, boolean signScreen)`
  > @param signScreen true to sign on 1.21.6's separate screen, false on the editor's page (1.14)
- **L182-L182** [Javadoc] → `void sign(String title)`
  > 1.21.6's signing screen signs here: the same {@code MC|BSign} as the editor's own page.
- **L188-L188** [Javadoc] → `private String owner()`
  > @return the player's name (the session's, for an editor opened without a player)
- **L193-L193** [Javadoc] → `private void send(boolean sign)`
  > 1.12.2's {@code sendBookToServer}: trailing empty pages dropped, then {@code MC|BEdit} or {@code MC|BSign}.
- **L230-L230** [Javadoc] → `private boolean fits(String text)`
  > @return true if the text fits a page: under 256 characters and 14 lines (1.14's 128 / 9)
- **L235-L238** [Javadoc] → `List<int[]> lines(String text)`
  > The page cut into lines, as [start, end) character ranges: at each newline (left out of the line), and where the
  > next character would pass 116 pixels, after the last space if the line has one.
- **L282-L282** [Javadoc] → `private void insert(String what)`
  > Replaces the selection (or inserts at the cursor), as far as the page has room.
- **L323-L323** [Javadoc] → `private int word(int from, int dir)`
  > 1.14's {@code getWordPosition}: the next word boundary in that direction.
- **L352-L352** [Javadoc] → `private int lineOf(List<int[]> lines, int index)`
  > @return the line holding a character index (a line's end belongs to it unless the next line starts there)
- **L364-L364** [Javadoc] → `private int indexAt(String text, int[] line, int x)`
  > @return the character index nearest a pixel x on a line
- **L503-L503** [Javadoc] → `private int indexAtMouse(int mouseX, int mouseY)`
  > @return the character index under the mouse, or -1 outside the text
- **L627-L627** [Javadoc] → `public String pageText()`
  > For the client self-test: the open page's text, the page count and the selection.
- **L644-L644** [Javadoc] → `public ItemStack book()`
  > For the client self-test: the book being edited, and whether Sign opens 1.21.6's screen.
- **L653-L653** [Javadoc] → `public void pressSign()`
  > For the client self-test: the editor's Sign button.
- **L658-L658** [Javadoc] → `public void press(char typedChar, int keyCode) throws java.io.IOException`
  > For the client self-test: a key press, as LWJGL would deliver it.
- **L663-L663** [Javadoc] → `public void clickText(int line, int x) throws java.io.IOException`
  > For the client self-test: a left click on a character of the open page, by its line and pixel.
- **L673-L673** [Javadoc] → `static final class PageButton extends GuiButton`
  > The book's page arrows, from its own texture, as 1.12.2's private {@code NextPageButton}.

### `GuiBookSign`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/client/GuiBookSign.java`

- **L171-L174** [Javadoc] → `private void drawTitle()`
  > 26.3's EditBox, borderless and centered: black text at the box's top, no shadow; a 1-pixel bar inside the text or
  > an underscore after it while there is room, blinking every 300 ms; the selection inverted blue.
- **L198-L198** [Javadoc] → `private static void invert(int x0, int y0, int x1, int y1)`
  > 1.12.2's GuiTextField selection: blue, OR_REVERSE (26.3's inverted text highlight).
- **L217-L217** [Javadoc] → `public String titleText()`
  > For the client self-test: the title typed so far and whether Sign and Close can be pressed.
- **L226-L226** [Javadoc] → `public void press(char typedChar, int keyCode) throws IOException`
  > For the client self-test: a key press, as LWJGL would deliver it, and the two buttons.

### `HorseArmorClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/client/HorseArmorClient.java`

- **L29-L29** [Javadoc] → `public static void init()`
  > Client pre-init. A change to the setting takes effect on restart: horses cache their baked textures.
- **L54-L54** [Javadoc] → `public static boolean active()`
  > @return true when vanilla's horse armor is drawn as a layer (and the layer must be attached)
- **L59-L59** [Javadoc] → `public static ResourceLocation texture(ItemStack armor)`
  > @return the layer texture of a vanilla horse armor, or null for none

### `MechanicsClient`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/mechanics/client/MechanicsClient.java`

- **L18-L18** [Javadoc] → `public final class MechanicsClient`
  > The client side of {@code mechanics}: 1.14's horse armor drawing and book editor.
- **L25-L25** [Javadoc] → `public static void init()`
  > Client pre-init.
- **L33-L36** [Javadoc] → `public void onGuiOpen(GuiOpenEvent event)`
  > A book and quill opens in 1.14's editor. Only vanilla's own screen for an unsigned book is replaced (a mod's
  > own book screen is left alone); lowest priority, so a mod that swaps the screen first keeps its own.

### `FutureMcPairs`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/FutureMcPairs.java`

- **L18-L18** [Javadoc] → `private static final String[] DYES`
  > Future MC's one dye item, meta 0 to 3, to this mod's four.
- **L24-L24** [Javadoc] → `public static void register()`
  > From pre-init.
- **L98-L101** [Javadoc] → `private static void stew(NBTTagCompound tag)`
  > Future MC keeps a stew's effect as a potion does ({@code CustomPotionEffects}); this mod keeps it
  > as 1.14 does ({@code Effects}).

### `ItemFutureMcStandIn`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/ItemFutureMcStandIn.java`

- **L30-L30** [Javadoc] → `public static void register(RegistryEvent.Register<Item> event)`
  > After the default priority, so this mod's dyes are registered first.
- **L53-L53** [Javadoc] → `private static ItemModernDye dye(int meta)`
  > @return this mod's dye for a Future MC dye damage value: white, blue, brown, black
- **L70-L73** [Javadoc] → `public static ItemStack real(String futureMcName, int meta, int count)`
  > @param futureMcName Future MC's item name, without its namespace
  > @return what one of that item with this damage really is, or empty if nothing

### `ItemOminousBottleStandIn`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/ItemOminousBottleStandIn.java`

- **L24-L24** [Javadoc] → `public ItemStack real(int damage, int count)`
  > @return the bottle that took over, at the same level, or nothing while there is none

### `OminousBottles`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/migrate/OminousBottles.java`

- **L24-L24** [Javadoc] → `public static final int LEVELS`
  > Bottle levels I to V, metadata 0 to 4.
- **L32-L32** [Javadoc] → `public static Item standIn()`
  > @return the stand-in under the old name, or null when another mod's bottle takes it
- **L38-L38** [Javadoc] → `public static Item bottle()`
  > @return Tricky Trials' ominous bottle, or Deeper Depths', or null when there is none
- **L45-L45** [Javadoc] → `public static boolean captainsDropBottles()`
  > @return true when captains drop ominous bottles, as in 1.21, instead of giving Bad Omen, as in 1.14
- **L50-L50** [Javadoc] → `public static ItemStack bottle(int level)`
  > @return one ominous bottle of {@code level} (0 = I), or empty when there is no bottle
- **L56-L56** [Javadoc] → `public static void registerItems(RegistryEvent.Register<Item> event)`
  > Lowest priority, so every other mod's items are in first.

### `NetworkHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/NetworkHandler.java`

- **L13-L16** [Javadoc] → `private static final String CHANNEL`
  > Channel names share a global namespace and are capped at 20 characters, so this uses the mod
  > id rather than something descriptive that might collide with another mod.
- **L42-L42** [Javadoc] → `public static SimpleNetworkWrapper channel()`
  > @return the mod's channel, for packages that send their own messages; null before preInit
- **L47-L52** [Javadoc] → `public static void sendLecternEdit(net.minecraft.util.math.BlockPos pos, net.minecraft.nbt.NBTTagList pages)`
  > Sends the text of a draft book being written on a lectern.
  >
  > <p>The one message that goes the other way. See {@link PacketLecternEdit} for why vanilla's
  > book-editing message could not be used and what the server checks before believing this one.
- **L60-L65** [Javadoc] → `public static void sendVillagerData(EntityPlayerMP player, int xp, int level, int[] tradeXp, int[] tradeUses, int[] basePrices)`
  > Sends a villager's experience to one player.
  >
  > <p>Silently does nothing if the channel is not up yet. A player joining mid-initialisation is
  > not a case worth crashing over, and the next trade screen they open sends the data again.
- **L73-L78** [Javadoc] → `public static void requestRefill(int recipeIndex, boolean replace)`
  > Asks the server to load the selected trade's cost into the merchant input slots.
  >
  > <p>One request rather than a burst of window clicks - see {@link PacketRefillTrade} for why
  > that distinction is the whole point.
- **L85-L85** [Javadoc] → `public static void sendVillagerLevel(EntityPlayerMP player, Entity villager, int level, int careerId, int type)`
  > Sends one villager's level to one player, for the rank badge.
- **L92-L98** [Javadoc] → `/** Sends one player the beds of the village around them, for their client to draw. */ public static void sendVillageOutline(EntityPlayerMP player, java.util.List<net.minec`
  > Sends a villager's level to everyone nearby.
  >
  > <p>1.12.2's channel has no "everyone tracking this entity" option - that arrived in later
  > versions - so a radius around the villager stands in. Anyone close enough to see the badge
  > change is inside it.
- **L99-L99** [Javadoc] → `public static void sendVillageOutline(EntityPlayerMP player, java.util.List<net.minecraft.util.math.BlockPos> beds, java.util.List<net`
  > Sends one player the beds of the village around them, for their client to draw.
- **L109-L109** [Javadoc] → `public static void sendVillagerSleepTo(EntityPlayerMP player, Entity villager, boolean sleeping, net.minecraft.util.math.BlockPos bed)`
  > Tells one player about a villager they have just come within range of.
- **L118-L118** [Javadoc] → `public static void sendVillagerSleep(Entity villager, boolean sleeping, net.minecraft.util.math.BlockPos bed, double range)`
  > Tells everyone who can see a villager that it has got into or out of bed.
- **L132-L132** [Javadoc] → `public static void sendVillagerShake(Entity villager, double range)`
  > Tells everyone who can see a villager that it is shaking its head. See {@link PacketVillagerShake}.
- **L154-L154** [Javadoc] → `public static void sendFlora(net.minecraftforge.fml.common.network.simpleimpl.IMessage message, EntityPlayerMP player)`
  > Sends one player a flora packet. Does nothing before the channel exists.

### `PacketLecternEdit`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketLecternEdit.java`

- **L23-L23** [Javadoc] → `private static final int MAX_PAGES`
  > Vanilla's ceilings for a book, applied here for the same reasons.
- **L106-L106** [Javadoc] → `private static NBTTagList sanitise(NBTTagList pages)`
  > @return the pages, or null if they are past what a book may hold

### `PacketRefillTrade`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketRefillTrade.java`

- **L28-L35** [Javadoc] → `private boolean replace`
  > Whether this refill may clear the slots first.
  >
  > <p>True when the player picked a trade from the list, which is a deliberate "I want this one
  > now" and should swap out whatever was loaded for the last one. False when it is the keyboard
  > topping the same trade back up, which must never take anything out - see the note in
  > {@code refill} on what happens when it does.
- **L60-L60** [Javadoc] → `public static void forget(EntityPlayerMP player)`
  > Forgets a player's selection when their trade screen closes.
- **L65-L65** [Javadoc] → `private static final java.util.Map<java.util.UUID, Integer> LAST_INDEX`
  > The trade each player last asked to load, so a top-up knows what to reload.
- **L88-L94** [Javadoc] → `private static void refill(EntityPlayerMP player, int index, boolean replace)`
  > Fills the input slots for one trade, taking only from the player's own inventory.
  >
  > <p>Everything is checked here rather than trusted from the message: that the player has a
  > merchant screen open at all, that the index names a real trade, and that the items being
  > moved are the player's. A client asking for something impossible gets nothing.
- **L161-L175** [Javadoc] → `public static void topUp(EntityPlayerMP player)`
  > Reloads the payment slot as soon as a trade empties it, without waiting to be asked.
  >
  > <h2>Why the keyboard is not enough</h2>
  > A trade costing more than half a stack can only be paid for once per load: sixty-four
  > paper against a price of fifty-six buys one trade and leaves eight, and the result slot
  > empties until the slot is filled again. Refilling on a keypress means a packet out, a move,
  > and a window update back - and a player clicking ten times a second spends nine of those
  > clicks on an empty slot, because the payment has not arrived yet.
  >
  > <p>Doing it here, on the villager's own tick, closes that window: the slot is refilled
  > within a tick or two of the trade that emptied it, server-side, before the next click can
  > arrive. It only ever fires when the result slot is empty and the player has more of what
  > the trade wants, so a villager nobody is buying from costs nothing.
- **L192-L197** [Javadoc] → `private static boolean loadedFully(InventoryMerchant inventory, int slot, ItemStack wanted)`
  > @return true if this slot is holding all it usefully can of what the trade wants
  >
  > <p>Either the trade wants nothing here, or the slot is already at the item's stack limit.
  > Anything less and there may be more in the player's inventory worth pulling in.
- **L208-L213** [Javadoc] → `private static boolean giveBack(EntityPlayerMP player, ContainerMerchant container, InventoryMerchant inventory, int slot)`
  > Sends whatever is in an input slot back to the player.
  >
  > @return false if it would not fit, which is 1.14's signal to abandon the whole move rather
  >         than half-empty a trade the player cannot get back
- **L233-L237** [Javadoc] → `private static boolean load(ContainerMerchant container, InventoryMerchant inventory, int slot, ItemStack wanted)`
  > Loads one input slot from the player's inventory, up to the item's stack limit.
  >
  > @return true if anything moved
- **L278-L286** [Javadoc] → `private static MerchantRecipeList recipesOf(InventoryMerchant inventory, EntityPlayerMP player)`
  > @return the trades on the merchant behind this screen
  >
  > <h2>Found by type rather than by name</h2>
  > {@code InventoryMerchant} keeps its merchant private with no accessor, and the field's name
  > differs between a development workspace and a running game. It is, however, the only field
  > of its type on the class, so looking it up by type finds it under either mapping without
  > this needing to know what either of them calls it.
- **L323-L330** [Javadoc] → `private static boolean matches(ItemStack wanted, ItemStack candidate)`
  > The item and its damage, ignoring how many - what a trade actually matches on.
  >
  > <p>Tags only matter where the trade asks for some. A trade wanting plain paper takes
  > renamed paper, and an enchanted sword can be sold where a sword is wanted: the game ignores
  > an item's extra data when a villager buys it. This is the same test 1.12.2 applies to the
  > trade itself, so the slots are only ever loaded with something the trade will accept.
- **L338-L338** [Javadoc] → `private static boolean loadedFor(InventoryMerchant inventory, MerchantRecipe recipe)`
  > @return true if the payment slots already hold this trade's items, in either order

### `PacketTradeList`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketTradeList.java`

- **L44-L44** [Javadoc] → `public static class Handler implements IMessageHandler<PacketTradeList, IMessage>`
  > Client-side receiver; client classes only inside the method body, as in {@link PacketVillagerData}.

### `PacketVillageOutline`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillageOutline.java`

- **L15-L15** [Javadoc] → `private static final int MAX_BEDS`
  > Guards against a malformed packet asking the client to allocate something enormous.
- **L80-L80** [Javadoc] → `public static class Handler implements IMessageHandler<PacketVillageOutline, IMessage>`
  > Client-side receiver. See {@link PacketVillagerData} on why the client type is not named here.

### `PacketVillagerData`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillagerData.java`

- **L13-L16** [Javadoc] → `private int level`
  > The level actually in effect, which lags experience until the trade screen closes.
  > Sent rather than derived from experience so the rank on screen does not jump ahead of it.
- **L19-L25** [Javadoc] → `private int[] tradeXp`
  > Experience each trade grants, in the same order as the villager's trade list.
  >
  > <p>Sent rather than derived client-side because the amount depends on the tier a trade
  > unlocked at, and only the server knows that - 1.12.2 keeps no per-trade record of it, so this
  > mod tracks it in the villager's own saved data.
- **L28-L35** [Javadoc] → `private int[] tradeUses`
  > How many times each trade has been used, in trade-list order.
  >
  > <p>The client keeps its own count, incremented as it predicts each trade, and nothing tells it
  > when the server disagrees - a restock zeroes the real figures without a word. That drift is
  > what let a trade show as sold out while still working, and the reverse. Sending the
  > authoritative counts alongside the experience keeps the lock state honest.
- **L38-L46** [Javadoc] → `private int[] basePrices`
  > What each trade cost before demand moved it, in trade-list order.
  >
  > <p>The client is sent the trade list with the adjusted price already in it and nothing to
  > compare it against, so it cannot tell an expensive trade from a trade that has been made
  > expensive. 1.14's screen shows both - the old price struck out beside the new one - and only
  > the server knows the old one, because the base is what this mod records rather than something
  > the recipe still carries. Zero means the price has not moved.
- **L49-L49** [Javadoc] → `public PacketVillagerData()`
  > Required no-arg constructor for the network layer to instantiate before reading.
- **L127-L135** [Javadoc] → `public static class Handler implements IMessageHandler<PacketVillagerData, IMessage>`
  > Client-side receiver.
  >
  > <p>The reference to {@code Minecraft} sits inside the method body rather than in a field or
  > signature on purpose. Registering a handler causes its class to be loaded on both sides, but
  > the JVM only resolves a method-body reference when that method actually runs - which here is
  > client-only. Putting a client class in a field or parameter type would resolve at class load
  > and crash a dedicated server.

### `PacketVillagerLevel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillagerLevel.java`

- **L14-L20** [Javadoc] → `private int careerId`
  > The villager's career, which the client has no other way to learn.
  >
  > <p>{@code EntityVillager} publishes its profession through a data parameter but not its
  > career, and it is the career that decides which 1.14 outfit a villager wears - one profession
  > covers up to four of them. Zero means unemployed, which renders as plain biome clothing.
- **L23-L23** [Javadoc] → `private int type`
  > The villager's biome type, as an index into {@code VillagerTypes.NAMES}; fixed for life.
- **L26-L26** [Javadoc] → `public PacketVillagerLevel()`
  > Required no-arg constructor for the network layer to instantiate before reading.
- **L69-L74** [Javadoc] → `public static class Handler implements IMessageHandler<PacketVillagerLevel, IMessage>`
  > Client-side receiver.
  >
  > <p>As with the other packet, the client class is named only inside the method body so the
  > handler can be registered on a dedicated server without resolving anything client-only.

### `PacketVillagerShake`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillagerShake.java`

- **L34-L37** [Javadoc] → `public static class Handler implements IMessageHandler<PacketVillagerShake, IMessage>`
  > Client-side receiver. The client class is named only inside the method body; see
  > {@link PacketVillagerSleep.Handler}.

### `PacketVillagerSleep`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/network/PacketVillagerSleep.java`

- **L66-L72** [Javadoc] → `public static class Handler implements IMessageHandler<PacketVillagerSleep, IMessage>`
  > Client-side receiver.
  >
  > <p>The reference to the client cache sits inside the method body rather than in a field or a
  > signature, for the reason spelled out on {@link PacketVillagerData}: a client-only type in a
  > method descriptor is resolved when the class loads and crashes a dedicated server.

### `BellHearing`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/BellHearing.java`

- **L13-L13** [Javadoc] → `public static final double REACH`
  > 1.14's bell reaches every villager within 32 blocks.
- **L16-L16** [Javadoc] → `public static final long HIDE_TICKS`
  > 1.14's {@code ExpireHidingTask}: out again fifteen seconds after the bell.
- **L24-L24** [Javadoc] → `public static void ring(World world, BlockPos pos)`
  > Tells every villager in earshot that the bell at this position just rang.
- **L41-L41** [Javadoc] → `public static boolean heardRecently(EntityVillager villager)`
  > @return true if this villager heard a bell within the last fifteen seconds
- **L47-L47** [Javadoc] → `public static void forget(EntityVillager villager)`
  > The villager has hidden for long enough, or the bell stopped mattering.

### `EntityAIGiveHeroGifts`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/EntityAIGiveHeroGifts.java`

- **L28-L28** [Javadoc] → `private static final double SIGHT`
  > 1.14's nearest-visible-player sensor reaches 16 blocks.
- **L31-L31** [Javadoc] → `private static final double GIVE_WITHIN`
  > 1.14 hands over the gift within five blocks, a second after setting off.
- **L35-L35** [Javadoc] → `private static final long FIRST_COOLDOWN`
  > The first gift waits 30 seconds, as 1.14's cooldown starts at 600.
- **L112-L112** [Javadoc] → `private boolean givesHere()`
  > @return false where another mod's gifts already cover this villager
- **L157-L157** [Javadoc] → `private void throwAt(ItemStack stack, EntityPlayer target)`
  > 1.14's {@code BrainUtil.throwItemAt}: from just below the eyes, a gentle lob at the target.

### `EntityAIRaidResponse`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/EntityAIRaidResponse.java`

- **L33-L33** [Javadoc] → `private static final int HIDE_REACH`
  > 1.14's hiding radii: 32 for a bell in peacetime, 24 during a raid.
- **L37-L37** [Javadoc] → `private static final double AT_HIDING_PLACE`
  > Close enough to the hiding place to count as there: 1.14's 2 blocks, plus one.
- **L40-L40** [Javadoc] → `private static final int HIDE_FOR`
  > 1.14's {@code ExpireHidingTask(15, 3)}: fifteen seconds at the hiding place and it is over.
- **L43-L43** [Javadoc] → `private static final double BELL_NEAR`
  > 1.14's pre-raid gathering: within 2 blocks of the bell, half as fast again.
- **L146-L149** [Javadoc] → `private RaidView.Raid raid()`
  > The raid this villager is in, looked up at most every ten ticks. Which raid covers a spot
  > changes on the scale of minutes; its state is still read fresh each time.
- **L174-L174** [Javadoc] → `private void hide()`
  > Hiding: get there, then stay put. Time only counts once there, as in 1.14.
- **L255-L255** [Javadoc] → `private void launchFirework()`
  > 1.14's celebration rocket: one burst of a random colour, flight 0 to 2.
- **L278-L282** [Javadoc] → `private boolean repathTo(BlockPos pos, double speed)`
  > Sets off for the target again if the villager has stopped, at most once a second.
  >
  > @return true if a path was looked for and none reaches the target
- **L292-L297** [Javadoc] → `private BlockPos hidingPlace(int reach)`
  > Where to hide: its own bed if that is in reach, else the nearest bed, else any roof.
  >
  > <p>1.14 picks among the beds in reach at random and only falls back to the villager's own. Its
  > own first keeps a village from all running for the one bed nearest the bell.
- **L318-L318** [Javadoc] → `private BlockPos nearestBell()`
  > 1.14 gathers at the meeting point it knows of; here, the nearest bell within 48 blocks.

### `ModEffects`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/ModEffects.java`

- **L24-L24** [Javadoc] → `private static final int BAD_OMEN_COLOUR`
  > Current Java's colours for the three.
- **L29-L29** [Javadoc] → `private static final ResourceLocation[] OTHER_BAD_OMENS`
  > Other mods' Bad Omen, which this mod's raids accept as their own.
- **L53-L53** [Javadoc] → `public static PotionEffect badOmenOn(EntityLivingBase entity)`
  > @return the Bad Omen this entity has, from whichever mod, or null
- **L65-L65** [Javadoc] → `public static void clearBadOmen(EntityLivingBase entity)`
  > Takes every mod's Bad Omen off: it has been turned into a raid.
- **L91-L94** [Javadoc] → `static final class Effect extends Potion`
  > An effect drawn from its own icon, as 1.14 draws every effect, rather than from vanilla's
  > shared sheet of them, which has no room for more.
- **L107-L107** [Javadoc] → `public boolean hasStatusIcon()`
  > Drawing on the client only; the server never loads these.

### `OminousBanner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/OminousBanner.java`

- **L12-L12** [Javadoc] → `public static final String TAG`
  > Marks a banner as ominous, so it is recognised whatever name a player gives it.
- **L48-L48** [Javadoc] → `private static void add(NBTTagList patterns, String pattern, EnumDyeColor colour)`
  > Banner colours are saved as dye damage in 1.12.2, not as 1.14's colour id.

### `RaidEvents`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidEvents.java`

- **L36-L36** [Javadoc] → `private static final int RAID_OMEN_TICKS`
  > Current Java's Raid Omen: 30 seconds of warning.
- **L39-L39** [Javadoc] → `private static final int BAD_OMEN_TICKS`
  > 1.14's Bad Omen from a captain: 100 minutes.
- **L61-L61** [Javadoc] → `public void onPlayerTick(TickEvent.PlayerTickEvent event)`
  > Bad Omen, carried into a village, becomes a raid.
- **L98-L98** [Javadoc] → `public void onPotionExpired(PotionEvent.PotionExpiryEvent event)`
  > The Raid Omen has run out: the raid begins where it was taken.
- **L124-L124** [Javadoc] → `public void onPotionAdded(PotionEvent.PotionAddedEvent event)`
  > The omens' own sounds, as current Java plays them when one takes hold.
- **L184-L189** [Javadoc] → `public void onPotionThrown(EntityJoinWorldEvent event)`
  > 1.14's {@code WitchEntity.performRangedAttack}: a witch throwing at a raider throws healing if it is down to 4
  > health or less, regeneration otherwise, and then lets it go. 1.12.2's witch throws harm at whatever it targets,
  > so the potion is changed as it leaves her hand. Raid witches pick raiders out with
  > {@link RaiderGoals.HealRaiders}.

### `RaidManager`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidManager.java`

- **L25-L25** [Javadoc] → `private static final double FIND_RADIUS_SQ`
  > 1.14 finds the raid covering a position within 96 blocks of its centre.
- **L28-L28** [Javadoc] → `public static final String DISABLE_RAIDS`
  > The game rule 1.14 added, kept by name so players can type what they know.
- **L36-L36** [Javadoc] → `private NBTTagList pending`
  > Raids read back before the world was attached, waiting for it.
- **L104-L104** [Javadoc] → `public VillageRaid findRaid(BlockPos pos)`
  > @return the raid nearest this position within 96 blocks, or null
- **L119-L125** [Javadoc] → `public VillageRaid startOrExtend(BlockPos at, int omenLevel)`
  > Starts a raid on the village at this position, or makes the one already there stronger:
  > 1.14's {@code badOmenTick}, run when a Raid Omen ends.
  >
  > @param omenLevel the omen's amplifier plus one
  > @return the raid, or null if raids are off here or it is already at full strength
- **L158-L158** [Javadoc] → `void rejoin(EntityLiving raider)`
  > A raider loaded from disk finds its raid again, or forgets it if that raid is over.
- **L205-L205** [Javadoc] → `static final RaidView VIEW`
  > The view villagers see this manager's raids through.

### `RaidView`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidView.java`

- **L11-L11** [Javadoc] → `Raid raidAt(World world, BlockPos pos)`
  > @return the raid covering this position - 1.14's {@code findRaid}, 96 blocks - or null
- **L15-L15** [Javadoc] → `boolean inRaid(Entity entity)`
  > @return true if this entity is taking part in a raid right now
- **L18-L18** [Javadoc] → `interface Raid`
  > The parts of a raid a villager reacts to, in 1.14's terms.
- **L21-L21** [Javadoc] → `boolean isActive()`
  > Waves are still to come or still fighting.
- **L24-L24** [Javadoc] → `boolean isVictory()`
  > Every wave beaten. Villagers come out and celebrate.
- **L27-L27** [Javadoc] → `boolean isLoss()`
  > The village fell or the raid timed out.
- **L30-L30** [Javadoc] → `boolean isStopped()`
  > Over either way, and about to be forgotten.
- **L33-L36** [Javadoc] → `boolean hasFirstWaveSpawned()`
  > The first raiders have arrived. Before this is the 1.14 "pre-raid", when villagers gather
  > at the bell and ring it; after it they hide.
- **L40-L40** [Javadoc] → `RaidView NONE`
  > No raid system at all: there is never a raid anywhere.

### `RaidVillages`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidVillages.java`

- **L21-L21** [Javadoc] → `private static final double CLAIM_REACH`
  > How far from a point of interest its villager can be. 1.14 claims within 48.
- **L29-L29** [Javadoc] → `public static boolean isVillage(World world, BlockPos pos)`
  > @return true if this position counts as inside a village: 1.14's {@code isVillage}
- **L69-L72** [Javadoc] → `public static BlockPos centreFor(World world, BlockPos pos)`
  > @return where a raid started here should be centred: the middle of the occupied points of
  >         interest within 64 blocks, as 1.14 has it, or the position itself if there are none
- **L90-L90** [Javadoc] → `private static List<BlockPos> occupiedNear(World world, AxisAlignedBB box)`
  > Claimed beds and workstations, and bells villagers are near, inside the box.

### `RaiderData`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaiderData.java`

- **L17-L17** [Javadoc] → `public static int raidId(EntityLiving entity)`
  > @return the raid id, or 0 for none - 1.14 numbers raids from 1

### `RaiderGoals`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaiderGoals.java`

- **L28-L28** [Javadoc] → `static void attach(EntityLiving raider)`
  > Adds the goals to a raider that does not have them yet. Only creatures can walk to a village.
- **L44-L47** [Javadoc] → `private static void healRaiders(EntityWitch witch)`
  > 1.14's witch targets: {@code NearestHealableRaiderTargetGoal} ahead of the player target, which waits while
  > the heal's cooldown runs.
- **L59-L66** [Javadoc] → `private static void stopInfighting(EntityCreature creature)`
  > Swaps a raider's fight-back goal for one that never turns on other raiders.
  >
  > <p>1.12.2's vindicators and evokers fight back against anything that hits them, so one
  > pillager's stray bolt would start a brawl inside the raid. 1.14's raiders ignore each other.
  > Done here, when the mob joins, rather than from any goal of its own, so its task list is never
  > changed while it is being run.
- **L97-L97** [Javadoc] → `static final class MoveTowardsRaid extends EntityAIBase`
  > 1.14's {@code MoveTowardsRaidGoal}: walk at the village while outside it and not fighting.
- **L140-L140** [Javadoc] → `private void recruit(VillageRaid raid)`
  > 1.14 sweeps raiders it walks past into the raid: illagers met on the way join in.
- **L152-L152** [Javadoc] → `static final class InvadeHome extends EntityAIBase`
  > 1.14's {@code InvadeHomeGoal}: visit beds within 48 blocks, one after another.
- **L228-L231** [Javadoc] → `static final class ObtainBanner extends EntityAIBase`
  > 1.14's {@code ObtainRaidLeaderBannerGoal}: while its wave has no living captain, a raider that can lead walks to
  > an ominous banner lying within 16 blocks (8 up or down), picks it up and is the wave's captain.
- **L278-L278** [Javadoc] → `private VillageRaid wanting()`
  > @return the raider's raid when it can take up the banner, or null
- **L291-L291** [Javadoc] → `static boolean isLooseBanner(@Nullable EntityItem item)`
  > 1.14's {@code ALLOWED_ITEMS}: an ominous banner on the ground that can be picked up.
- **L296-L296** [Javadoc] → `static void pickUp(EntityLiving raider, EntityItem item)`
  > 1.14's {@code Raider.pickUpItem} for the banner: worn, and the raider leads its wave.
- **L321-L325** [Javadoc] → `static final class HealRaiders extends EntityAINearestAttackableTarget<EntityLiving>`
  > 1.14's {@code NearestHealableRaiderTargetGoal}: a raid witch, at 1.14's odds (a coin toss, then one chance in
  > 500), takes the nearest raider that is not a witch as her target - so her next throw is a helpful potion (see
  > {@link RaidEvents#onPotionThrown}) - and waits 200 ticks before the next. Players wait out those 200 ticks too.
- **L360-L360** [Javadoc] → `static final class UnlessHealing extends EntityAIBase`
  > A witch's player target, held back while her heal's cooldown runs ({@code NearestAttackableWitchTargetGoal}).
- **L402-L402** [Javadoc] → `static final class CelebrateLoss extends EntityAIBase`
  > 1.14's {@code CelebrateRaidLossGoal}: the village fell, so jump about.

### `Raids`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/Raids.java`

- **L28-L28** [Javadoc] → `public enum Source`
  > Whose raids villagers live through - see {@code compat.raids}.
- **L36-L36** [Javadoc] → `private static final Set<String> RAIDER_NAMES`
  > 1.14's {@code #raiders} tag, under every name the 1.12.2 mods use for its members.
- **L43-L43** [Javadoc] → `private static final ResourceLocation[] HERO_EFFECTS`
  > Every Hero of the Village effect a mod might grant. The first one registered is used.
- **L57-L57** [Javadoc] → `private static Potion[] heroEffects`
  > Read once, the first time a hero is asked about; potions are all registered by then.
- **L64-L64** [Javadoc] → `public static void init()`
  > Picks the raid system. Run in postInit, once every mod has loaded its classes.
- **L86-L86** [Javadoc] → `public static boolean usingOwnRaids()`
  > @return true when this mod runs the raids itself
- **L95-L95** [Javadoc] → `public static boolean usingRaidsBackport()`
  > @return true when Raids Backport is the raid system in use
- **L100-L105** [Javadoc] → `public static boolean isRaider(Entity entity)`
  > @return true if this mob is one of 1.14's raiders, whatever mod it comes from
  >
  > <p>A raider in the tag sense: true for a vindicator out on its own as much as for one in a
  > raid, which is what 1.14's bell and villagers go by.
- **L116-L121** [Javadoc] → `public static double frightRange(Entity entity)`
  > @return how close this mob has to be to frighten a villager, or 0 if this class says nothing
  >
  > <p>1.14's distances for the two raiders 1.12.2 never had. The others keep their own entries
  > in {@code PanicWatch}.
- **L142-L142** [Javadoc] → `public static int heroLevel(EntityPlayer player)`
  > @return this player's Hero of the Village amplifier, or -1 if they are not a hero
- **L153-L158** [Javadoc] → `public static int heroDiscount(EntityPlayer player, int basePrice)`
  > 1.14's hero discount: 30% off, plus 6.25% a level, of the trade's base price, and always at
  > least one.
  >
  > @return the discount as a negative number, or 0 for a player who is not a hero
- **L173-L173** [Javadoc] → `static boolean othersGiveGiftsFor(@Nullable VillagerRegistry.VillagerCareer career)`
  > @return true if another mod already gives heroes gifts for this career
- **L178-L191** [Javadoc] → `public void onTradeOffers(MerchantTradeOffersEvent event)`
  > Takes Raids Backport's own hero discount off the trades it has just priced.
  >
  > <h2>Why</h2>
  > It would otherwise be counted twice - once by it, once by this mod - and only its half would
  > be charged without being shown, because it draws its prices on the vanilla trade screen this
  > mod replaces. It also works the discount out from whatever the price is at that moment, which
  > by then already includes demand and reputation; 1.14 takes it from the base price.
  >
  > <p>Raids Backport sets its discount from this same event, which fires every time the trade
  > list is read - so it is cleared here every time too, last of all. Only when this mod is the
  > one pricing trades: with demand pricing off, Raids Backport's discount is the only one there is
  > and is left alone.
- **L231-L231** [Javadoc] → `public static void reloadConfig()`
  > Forgets the extra raider list, so a config change in game takes effect.

### `RaidsBackportRaids`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/RaidsBackportRaids.java`

- **L30-L30** [Javadoc] → `private final Method setDiscountedPrice`
  > Raids Backport's discount, mixed into every trade. Null if this version has none.
- **L34-L34** [Javadoc] → `private final Object giftConfig`
  > Its villager gift table, for finding the careers it gives nothing for. Null if absent.
- **L79-L79** [Javadoc] → `static RaidsBackportRaids create()`
  > @return the view, or null if this version of Raids Backport does not fit it
- **L116-L119** [Javadoc] → `void clearDiscount(MerchantRecipe recipe)`
  > Takes Raids Backport's discount off a trade, so the hero discount is counted once - here,
  > through this mod's prices.
- **L132-L132** [Javadoc] → `boolean givesGiftsFor(VillagerRegistry.VillagerCareer career)`
  > @return true if Raids Backport has gifts of its own for this career

### `VillageRaid`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/raid/VillageRaid.java`

- **L65-L65** [Javadoc] → `enum Member`
  > 1.14's {@code WaveMember}: how many of each, by wave, with index 0 unused.
- **L84-L84** [Javadoc] → `private static final double LEAVE_DISTANCE_SQ`
  > Raiders this far (112 blocks) from the centre have wandered off and leave the raid.
- **L233-L233** [Javadoc] → `public boolean isBetweenWaves()`
  > 1.14's {@code isBetweenWaves}: a wave beaten, the next not yet here.
- **L244-L248** [Javadoc] → `void absorbOmen(int omenLevel)`
  > Adds an omen to the raid: its levels go on top of the raid's own, up to five.
  >
  > @param omenLevel the omen's amplifier plus one
- **L253-L253** [Javadoc] → `float enchantOdds()`
  > 1.14's chance of enchanted gear, by raid level.
- **L403-L403** [Javadoc] → `private void tickOutcome()`
  > Victory or defeat stays on the bar for 30 seconds, then the raid is forgotten.
- **L421-L421** [Javadoc] → `private void moveCenterToVillage()`
  > The village moved, or its centre emptied: find the nearest village section within two.
- **L452-L452** [Javadoc] → `private boolean hasMoreWaves()`
  > 1.14's {@code shouldSpawnGroup}: waves remain, counting the bonus one.
- **L480-L484** [Javadoc] → `void joinRaid(int wave, EntityLiving raider, boolean countHealth)`
  > Adds a raider to this raid, or puts a reloaded one back in its place.
  >
  > @param countHealth whether its health counts towards the bar - not for one being reloaded
- **L534-L534** [Javadoc] → `EntityLiving leaderOf(int wave)`
  > @return the wave's captain, or null
- **L540-L540** [Javadoc] → `void takeBanner(int wave, EntityLiving raider)`
  > 1.14's {@code Raider.pickUpItem}: a raider who picked up the ominous banner is its wave's captain.
- **L549-L549** [Javadoc] → `static boolean canLead(EntityLiving raider)`
  > 1.14's {@code canBeLeader}: every raider but witches and ravagers.
- **L555-L564** [Javadoc] → `private void dropStrays()`
  > 1.14's clean-up of raiders that are no longer really in it: unloaded for good, wandered more
  > than 112 blocks off, gone to another dimension, or idle outside the village - no player within
  > 32 blocks for two minutes - for thirty seconds more.
  >
  > <p>One change from 1.14: a raider with something to fight is never idle. 1.14's idle clock only
  > measures how long since a player was near, so pillagers busy at the far end of a village from
  > the player were dropped while still shooting villagers, and the bar counted them as gone. Each
  > drop is logged with its reason.
- **L608-L608** [Javadoc] → `private void updateBossInfoVisibility()`
  > The bar is shown to every living player this raid covers.
- **L696-L699** [Javadoc] → `private void applyWaveBonus(EntityLiving raider, int wave)`
  > 1.14's per-wave gear: the vindicator's axe, sharper on the later waves of a strong raid, and
  > this mod's pillager's multishot crossbow.
- **L725-L725** [Javadoc] → `private int extraCount(Member member, int wave, DifficultyInstance difficulty, boolean bonus)`
  > 1.14's {@code getPotentialBonusSpawns}: a few more on normal and hard, ravagers on bonus waves.
- **L755-L755** [Javadoc] → `private EntityLiving create(Member member)`
  > @return a new raider of this kind, from the first installed mob the config names, or null
- **L791-L794** [Javadoc] → `private BlockPos findSpawnSpot(int proximity, int tries)`
  > 1.14's spawn ring: 64 blocks out at first, 32 if that fails, then anywhere near the centre;
  > outside the village for the first two, on loaded ground a mob can stand on.
- **L817-L817** [Javadoc] → `private void playHorn(BlockPos at)`
  > The horn, sent to each player from 13 blocks away in the wave's direction, as 1.14 does.
- **L838-L838** [Javadoc] → `static int wavesFor(EnumDifficulty difficulty)`
  > 1.14's wave counts: three, five or seven.
- **L852-L852** [Javadoc] → `List<EntityLiving> allRaiders()`
  > Every raider currently counted, for commands and the bell.

### `RestockHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/restock/RestockHandler.java`

- **L25-L25** [Javadoc] → `private static final RestockHandler INSTANCE`
  > For the arrival path, which has a villager but no handler.
- **L28-L37** [Javadoc] → `private static final int CHECK_INTERVAL_TICKS`
  > How often to evaluate a villager, in ticks. 1.14 checks restock eligibility inside the brain
  > task that walks a villager to its job site, so it is naturally infrequent - the check only
  > happens when the villager gets there.
  >
  > <p>Here the two are separate: the work goal handles walking, and this handles the decision, so
  > the rate is set by hand. Once a second is far more often than a restock can actually fire -
  > the cooldown alone is two minutes - and keeps the per-tick cost off a pack that may have
  > hundreds of villagers loaded.
- **L40-L44** [Javadoc] → `private static final int TRADING_INTERVAL_TICKS`
  > How often to evaluate a villager that has a player trading with it. Two ticks is a tenth of a
  > second, fast enough that the experience bar moves as the trade completes rather than visibly
  > catching up afterwards.
- **L47-L47** [Javadoc] → `private static final long TICKS_PER_DAY`
  > Ticks in a Minecraft day, used to convert world time into a day number.
- **L111-L119** [Javadoc] → `public static void workNow(EntityVillager villager)`
  > Runs a villager's evaluation now, rather than waiting for its next scheduled one.
  >
  > <p>Called the moment a villager reaches its workstation. Without it, arriving and restocking
  > are separate events up to a second apart, and in that second the goal that walked the villager
  > there has already finished - releasing it to whatever wants to move it next. The villager gets
  > walked off, notices its trades are still sold out, and comes back: a round trip per second
  > until a poll happens to catch it standing still. Doing the work on arrival closes that gap.
- **L139-L146** [Javadoc] → `private void tick(EntityVillager villager)`
  > One evaluation of a villager: account for any trades completed since we last looked, then
  > decide whether to restock.
  >
  > <p>The two halves are ordered deliberately. Polling first means the experience and demand
  > bookkeeping is up to date with the use counts <em>before</em> a restock zeroes them, so a
  > villager that is restocked on the same tick a trade completes still gets credit for it.
- **L180-L186** [Javadoc] → `private void checkJobLoss(EntityVillager villager)`
  > Takes a villager's job away if it has lost its workstation and never earned anything.
  >
  > <p>1.14's rule exactly: no experience and still at the first level. Trading with a villager
  > even once makes its profession permanent - the workstation then only controls whether it can
  > restock, not whether it keeps its trades.
- **L195-L202** [Javadoc] → `private void tryRestock(EntityVillager villager, MerchantRecipeList recipes, Set<String> liveKeys)`
  > Runs 1.14's restock decision for one villager.
  >
  > <p>Order matters here and mirrors 1.14's {@code shouldRestock()}: the daily counter is
  > rolled over <em>before</em> eligibility is tested, so a villager that comes back into a
  > loaded chunk on a new day is immediately eligible rather than having to wait out a check
  > cycle first.
- **L245-L267** [Javadoc] → `private void rollOverDay(EntityVillager villager, MerchantRecipeList recipes, long gameTime)`
  > Starts a villager's new day: settles yesterday's unused restocks, then refunds the allowance.
  >
  > <p>1.14 checks for a new day two ways and so do we, because either one alone has a hole.
  > Comparing day numbers from world time handles the normal case, but world time can be frozen
  > ({@code doDaylightCycle false}) or moved backwards by a command, and then the day number
  > never advances and villagers would stop restocking for good. The elapsed-game-time check
  > covers that: game time is monotonic and unaffected by both. A villager that was unloaded
  > across a day boundary is caught by the day-number branch when it loads back in.
  >
  > <h2>One step, in this order</h2>
  > The settling reads how many restocks were spent, so it has to run before that count is
  > cleared, and at the same moment - 1.14's {@code resetRestocksAndCatchUp} is the two lines
  > together. Here they used to be apart: the count was cleared as soon as half a day had passed
  > since the last restock, which is always the same evening, and the settling ran at midnight
  > and so always found nothing spent. Every villager shed two full stocks of demand a day
  > however hard it had been traded, and no price ever built up from one day to the next.
  >
  > <h2>Once, not for the rest of the morning</h2>
  > The elapsed-time test stays true until the next restock. 1.14.4 runs the settling on every
  > work call for as long as it does, which strips demand from any villager nobody is buying
  > from; later versions restart the clock here so it happens once, and so does this.
- **L292-L302** [Javadoc] → `private void repairDemand(EntityVillager villager, MerchantRecipeList recipes)`
  > Clears demand driven negative by the runaway catch-up in 0.49.
  >
  > <p>That bug settled a villager's unused restocks once a second instead of once a day, which
  > pushed every trade's demand into the floor within minutes. Negative demand is legitimate - it
  > is how 1.14 records a trade nobody wants - but a value that got there by accident would take
  > days of heavy trading to work off, and until it did, prices could not rise at all.
  >
  > <p>There is no way to recover what the value should have been, so it is put back to neutral
  > and left to build again honestly. Run once per villager.
- **L319-L336** [Javadoc] → `private void catchUpDemand(EntityVillager villager, MerchantRecipeList recipes)`
  > 1.14's {@code catchUpDemand()}: settle the restocks a villager never got round to using.
  >
  > <h2>Why demand has to move on a day nothing happened</h2>
  > Demand only rolls forward inside a restock, and a restock only happens when a trade has sold
  > out. So a villager nobody buys from never restocks, and without this its demand would be
  > frozen at whatever the last busy day left it at - a trade that was expensive once would stay
  > expensive for good, however long the village went quiet.
  >
  > <p>1.14 settles that on waking: whatever allowance went unspent yesterday is run through
  > {@code updateDemand} now, against use counts of zero. Each unused restock therefore sheds a
  > full stock's worth of demand, which is exactly what a restock would have done for a trade
  > nobody touched. Prices come down for a village that has been left alone, at the same rate they
  > would have come down had anyone been trading.
  >
  > <p>Uses are cleared first, as 1.14 does, so the demand being settled is the demand of an
  > untouched trade rather than of the last thing that happened to it.
- **L352-L360** [Javadoc] → `private void restock(EntityVillager villager, MerchantRecipeList recipes, long gameTime)`
  > 1.14's {@code restock()}: clear every trade's use count and spend one daily allowance.
  >
  > <p>Resetting uses rather than raising the cap is the important half. Vanilla 1.12.2's own
  > reset calls {@code increaseMaxTradeUses(...)}, which ratchets the cap up a little every
  > time; over a long-lived world a heavily traded villager drifts toward unlimited stock.
  > Zeroing uses restores the trade to exactly its author's intended stock instead, so a trade
  > another mod declared with a deliberately small {@code maxTradeUses} stays scarce.

### `RestockRules`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/restock/RestockRules.java`

- **L13-L13** [Javadoc] → `private static final long TICKS_PER_DAY`
  > Ticks in a Minecraft day, for turning world time into a time of day.
- **L19-L32** [Javadoc] → `public static boolean isWorkingHours(World world)`
  > @return true if it is a time of day a villager would be at work
  >
  > <h2>Why a clock is part of restocking at all</h2>
  > 1.14 never asks whether a villager may restock outside working hours, because the question can
  > only come up inside {@code WorkAtPoi} - a task in the WORK activity, which the villager
  > schedule turns on at 2000 and off at 9000. Everything either side of that is idling, gathering
  > at the meeting point, or asleep.
  >
  > <p>Leaving that out is what made "twice a day" wrong rather than merely approximate. The daily
  > allowance comes back 12000 ticks after the last restock, which is half a day - so a villager
  > standing at its workstation with nothing to stop it simply spends two more restocks every half
  > day, all night included. The cap was never the limit in 1.14; the working day was.
- **L50-L57** [Javadoc] → `public static boolean hasAllowance(EntityVillager villager, long gameTime)`
  > 1.14's {@code allowedToRestock()}: allowance left today, and the cooldown elapsed.
  >
  > <p>The cooldown is what stops a player standing at a villager and draining it indefinitely;
  > the daily cap is what stops the same over a longer window. The day's first restock is exempt
  > from the cooldown, as 1.14's {@code numberOfRestocksToday == 0} branch has it - nothing has
  > been drained yet for the two minutes to be protecting against.
- **L85-L92** [Javadoc] → `public static boolean hasExhaustedTrade(MerchantRecipeList recipes)`
  > @return true if any trade is used up, matching 1.14's check for an offer with
  > {@code uses >= maxUses}.
  >
  > <p>1.12.2 spells the same condition {@link MerchantRecipe#isRecipeDisabled()}. Restocking a
  > villager whose trades are all still available would burn a daily allowance for nothing, so
  > this gate is what makes the two-per-day budget mean something.

### `WorkSounds`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/restock/WorkSounds.java`

- **L22-L22** [Javadoc] → `static void playFor(EntityVillager villager)`
  > Plays the work sound for wherever this villager is standing to work.
- **L40-L43** [Javadoc] → `private static final java.util.Map<String, String> PROFESSIONS`
  > 1.12.2's career names, which abbreviate three, to 1.14's professions. 1.14 picks the work sound
  > by profession, not by block: a farmer sounds like a composter filling wherever it works.
- **L57-L57** [Javadoc] → `private static SoundEvent forCareer(EntityVillager villager)`
  > @return 1.14's work sound for this villager's career, or null for a career 1.14 does not have
- **L64-L67** [Javadoc] → `public static String modernProfession(EntityVillager villager)`
  > @return the 1.14 profession this villager's career is - {@code "armorer"}, {@code "mason"} -
  >         or null for no career, or another mod's career 1.14 does not have
- **L74-L74** [Javadoc] → `public static net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerCareer careerOf( EntityVillager villager)`
  > @return this villager's career, or null if it has none
- **L92-L92** [Javadoc] → `private static SoundEvent forBlock(IBlockState state, EntityVillager villager, BlockPos pos)`
  > Another mod's career: the workstation's own sound, or its material's.
- **L110-L116** [Javadoc] → `private static SoundEvent ofOurs(String name)`
  > @return 1.14's own sound for one of this mod's workstations, or null for one that has none
  >
  > <p>Matched on the registered name rather than by holding references to the blocks, so a
  > workstation this mod does not define - a vanilla cauldron, another mod's block someone mapped
  > to a career - simply falls through to the material sound rather than needing a case here.

### `BookAnnouncer`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/BookAnnouncer.java`

- **L25-L30** [Javadoc] → `private static final double HEARING_RANGE`
  > How far away a player is told, in blocks.
  >
  > <p>Comfortably past the distance anyone stands at while rerolling, and short of hearing about
  > villagers elsewhere in the village taking jobs of their own.
- **L36-L40** [Javadoc] → `public static void announce(EntityVillager villager, MerchantRecipeList recipes, int from)`
  > Announces the enchanted books among a villager's trades from the given index onward.
  >
  > @param from the first trade to look at, so unlocking a tier reports only what it added
- **L64-L73** [Javadoc] → `private static ITextComponent rolled(ITextComponent name)`
  > @return the finished line, as "Rolled: Unbreaking III"
  >
  > <h2>Why the wording is not a translation key of its own</h2>
  > It was, and it came out in chat as the raw key. A key only resolves against a language table
  > that has it, and this line is built on the server: the server's table is vanilla's own, and
  > mod language files are not in it. Vanilla's enchantment keys are, which is why the part that
  > actually matters - the enchantment's name - is still a component and still arrives in the
  > player's own language, renamed by whatever mod renamed it.
- **L95-L101** [Javadoc] → `private static ITextComponent nameOf(ItemStack book)`
  > @return the enchantments on the book, written out, or null if it carries none
  >
  > <p>Built from translation components rather than translated here. This runs on the server,
  > which has no business deciding what language the player reads - and enchantment names are
  > exactly the kind of thing another mod may have renamed on the client.
- **L137-L137** [Javadoc] → `private static void tell(EntityVillager villager, ITextComponent message)`
  > Sends the line to everyone close enough to have been the one who caused it.

### `DiscountCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/DiscountCommand.java`

- **L27-L27** [Javadoc] → `public int getRequiredPermissionLevel()`
  > Operators only: it is the reward for a cure, without the cure.

### `EnchantedTrades`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/EnchantedTrades.java`

- **L26-L26** [Javadoc] → `private static final Set<String> UNTRADEABLE`
  > 26.3's {@code #treasure} members that are not {@code #tradeable}, by registry path.
- **L29-L29** [Javadoc] → `private static final int MAX_COST`
  > {@code TradeCost.toItemCost}'s ceiling: an emerald stack.
- **L35-L38** [Javadoc] → `public static List<Enchantment> tradeable()`
  > @return the books' pool: from 1.21 {@code #tradeable}, every registered enchantment a book may hold but soul speed,
  > swift sneak and wind burst; before 1.21 every one a book may hold (1.14's {@code Registry.ENCHANTMENT.getRandom})
- **L50-L50** [Javadoc] → `public static int bookCost(Enchantment enchantment, int level, Random random)`
  > @return 26.1's enchanting cost of a book holding the enchantment at the level, before the stack clamp
- **L56-L56** [Javadoc] → `public static MerchantRecipe book(int stock, Random random)`
  > 26.3's librarian enchanted book trade: emeralds and a book for a book of one tradeable enchantment.
- **L75-L80** [Javadoc] → `public static MerchantRecipe item(Item item, int basePrice, int stock, Random random)`
  > {@code EnchantedItemForEmeraldsTrade} (1.14) and 26.3's {@code enchantedItem}: the item enchanted at a level of 5
  > to 19, priced at the base plus that level, at most a stack.
  >
  > @return the trade, or null where trades.modernEnchantedTrades is on and the item rolled no enchantment

### `ForgiveCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/ForgiveCommand.java`

- **L19-L19** [Javadoc] → `private static final double LOOK_REACH`
  > How far away the villager being looked at may stand, a little past arm's reach.
- **L32-L37** [Javadoc] → `public int getRequiredPermissionLevel()`
  > Operators only, unlike {@code /village}.
  >
  > <p>That one only reads. This one undoes the cost of killing a villager, which on a server is
  > the whole point of there being a cost.
- **L76-L76** [Javadoc] → `static EntityVillager lookedAt(EntityPlayerMP player)`
  > @return the nearest villager the player's line of sight passes through, or null

### `Gossip`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/Gossip.java`

- **L34-L34** [Javadoc] → `private static final long GOSSIP_COOLDOWN`
  > 1.14's minute between any one villager's conversations.
- **L37-L37** [Javadoc] → `private static final int DRAWS_PER_MEETING`
  > How many opinions 1.14 draws from a partner per meeting.
- **L40-L40** [Javadoc] → `private static final long DECAY_INTERVAL`
  > 1.14 decays gossip once a day, measured in game time rather than by the clock.
- **L69-L74** [Javadoc] → `public static void add(EntityVillager villager, UUID player, GossipType type, int amount)`
  > Adds to one kind of opinion, up to that kind's ceiling.
  >
  > <p>1.14's {@code add}: the value is capped at the type's maximum rather than the addition
  > being refused, so a player who keeps trading stays at the cap rather than drifting past it.
- **L86-L91** [Javadoc] → `public static boolean wasCured(EntityVillager villager)`
  > @return true if any player ever cured this villager
  >
  > <p>Curing is the only thing that gives major positive gossip, and that kind never decays, so
  > a cured villager carries it for good.
- **L102-L106** [Javadoc] → `public static int reputation(EntityVillager villager, EntityPlayer player)`
  > @return how well this villager thinks of the player, as 1.14's weighted total
  >
  > <p>Signed: positive earns a discount, negative costs extra.
- **L122-L144** [Javadoc] → `public static int specialPriceFor(int reputation, double multiplier)`
  > @return what a reputation is worth on one trade - negative for a discount, positive for the
  > surcharge a villager puts on someone it has reason to dislike
  >
  > <h2>Both directions, and why</h2>
  > 1.14's {@code updateSpecialPrices} is a single line per offer - {@code -floor(reputation *
  > offer.getPriceMultiplier())} - and it is signed on purpose. The {@code Math.max(0, ...)} that
  > stops prices falling below base applies to the demand term alone and never to this one.
  >
  > <h2>Per trade, not per villager</h2>
  > The multiplier is the offer's own, the same one demand uses, so standing counts four times as
  > much on a premium trade as on an ordinary one. Watching you murder a neighbour is -125: seven
  > more wheat at 0.05, twenty-five more emeralds for an enchanted book at 0.2. Curing a villager
  > is +125 and worth the same the other way.
  >
  > <p>Float arithmetic, as 1.14 has it, and not for show: in doubles {@code -125 * 0.2} can land
  > a hair under -25 and floor to -26.
  >
  > <p>1.14 also discounts for Hero of the Village here. That effect is part of raids, which
  > 1.12.2 has none of, so there is nothing to read and the branch simply does not exist.
  >
  > @param multiplier the trade's price multiplier - see {@link PriceEngine#multiplierFor}
- **L153-L159** [Javadoc] → `public static void decayIfDue(EntityVillager villager)`
  > Wears opinions down once a day, dropping any that reach nothing.
  >
  > <p>Called from the villager's own tick. 1.14 does the same on a 24000 tick timer held on the
  > villager, which means an unloaded villager does not decay while nobody is watching - time
  > passing is not what fades a memory here, the villager living through it is.
- **L206-L227** [Javadoc] → `public static void meet(EntityVillager villager, Random random)`
  > Two villagers meeting and swapping news, 1.14's {@code ShareItemsTask} gossip.
  >
  > <h2>When</h2>
  > 1.14 villagers gossip when one walks up to another - within {@code sqrt 5}, a little over two
  > blocks - and only if neither has gossiped in the last minute. Both are then marked, so a pair
  > that just talked does not talk again straight away, and neither does either of them with
  > anyone else. Here it is checked on every poll against whoever is standing that close, which is
  > the same rule without 1.14's walking-up step.
  >
  > <h2>What is said</h2>
  > The villager running the check hears from its partner, as in 1.14 - one direction per meeting.
  > It is not told everything: 1.14 draws ten times from the partner's opinions, weighted by how
  > much each is worth, and passes on only what was drawn. A strong grudge is almost certain to
  > come up; a passing remark about one trade may not. See {@link #hear} for how much of each
  > survives the retelling.
  >
  > <h2>The golem</h2>
  > 1.14 asks for a golem from the same place, needing five eligible villagers rather than the
  > three a frightened one needs, and it asks whether or not there was anything to say. Villagers
  > standing about talking is how a peaceful village gets its golem.
- **L254-L260** [Javadoc] → `private static void hearFrom(EntityVillager listener, EntityVillager teller, Random random)`
  > 1.14's {@code transferFrom}: ten weighted draws, with replacement, from the teller's opinions.
  >
  > <p>Each opinion's weight is what it is worth on a price, {@code |value * weight|}, so a killing
  > at 25 major-negative (worth 125) is drawn far more often than two points of trading. An
  > opinion drawn more than once is still only passed on once.
- **L341-L345** [Javadoc] → `public static boolean forgive(EntityVillager villager, UUID player)`
  > Drops everything this villager holds against one player, leaving any goodwill alone.
  >
  > @return true if there was a grudge to drop
- **L375-L375** [Javadoc] → `private static void hear(EntityVillager villager, UUID player, GossipType type, int amount)`
  > Takes on a retold opinion if it is stronger than the one already held.
- **L393-L393** [Javadoc] → `public static boolean isEmpty(EntityVillager villager)`
  > @return true if this villager holds any opinion at all, so the cheap case stays cheap.

### `GossipType`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/GossipType.java`

- **L16-L16** [Javadoc] → `public final String id`
  > The name this is stored under, matching 1.14's so the saved shape is recognisable.
- **L19-L19** [Javadoc] → `public final int weight`
  > What one point of this opinion is worth when reputation is totted up.
- **L22-L22** [Javadoc] → `public final int max`
  > How much of this opinion can accumulate.
- **L25-L25** [Javadoc] → `public final int decay`
  > How much wears off per day.
- **L28-L28** [Javadoc] → `public final int shareFloor`
  > How much is lost each time this is passed on to another villager.

### `LevelGate`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/LevelGate.java`

- **L14-L14** [Javadoc] → `private static final int CELEBRATION_TICKS`
  > Duration of the level-up regeneration effect, matching both versions' 200 ticks.
- **L17-L20** [Javadoc] → `private static final int LEVEL_UP_DELAY_TICKS`
  > Ticks between closing the screen and the level-up landing. Both versions set
  > {@code timeUntilReset = 40} and only count it down once trading has stopped.
- **L23-L23** [Javadoc] → `private static final String LEVEL_UP_EARNED`
  > Set by a trade that earned a level-up, cleared when the level lands.
- **L26-L26** [Javadoc] → `private static final byte LEVEL_UP_PARTICLE_STATUS`
  > Entity status for a burst of VILLAGER_HAPPY particles, the same value in both versions.
- **L32-L36** [Javadoc] → `public static void apply(EntityVillager villager)`
  > Keeps a villager's level and unlocked trades in step with its experience.
  >
  > <p>Called from the villager tick.
- **L112-L118** [Javadoc] → `public static void noteTrade(EntityVillager villager)`
  > Records that the trade just made has earned a level-up, if it has.
  >
  > <p>1.14's {@code onVillagerTrade}: after adding the trade's experience it asks whether the
  > villager can now level up, and if so marks the level-up to happen once the screen closes. That
  > one question per trade is the only way a level is ever gained.
- **L131-L144** [Javadoc] → `private static int adoptedLevel(EntityVillager villager)`
  > @return the level to start a villager we have never seen before on
  >
  > <h2>Why vanilla's counter cannot be used as-is</h2>
  > {@code careerLevel} is not a tier. {@code populateBuyingList} increments it on every restock
  > whether or not anything unlocked, so a villager that has been restocking since world creation
  > reports numbers far past the five levels that exist - one in a test world had reached 17.
  >
  > <p>Adopting that verbatim put the villager above Master, where {@code canLevelUp} is false
  > forever: no further tiers, no experience bar drawn, and no route back down however much it
  > was traded with. Clamping to the real range keeps it inside the ladder, and taking whatever
  > its experience has already earned means the clamp can never demote a villager below the level
  > it can prove it deserves.
- **L152-L152** [Javadoc] → `private static boolean canLevelUp(EntityVillager villager, int applied)`
  > 1.14's {@code canLevelUp}: below the cap, and enough experience for the next threshold.
- **L158-L163** [Javadoc] → `private static void levelUp(EntityVillager villager, int level)`
  > Advances one level, unlocks that tier's trades, and plays the cue.
  >
  > <p>One level at a time even when enough experience arrived at once to cross two thresholds -
  > a bulk trade should not skip a tier of trades. The next tick picks up the next level.

### `LevelSyncHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/LevelSyncHandler.java`

- **L15-L18** [Javadoc] → `private static final double LEVEL_UP_BROADCAST_RANGE`
  > Range in blocks for a level-up broadcast. Comfortably beyond entity tracking distance, so
  > everyone who can see the villager is told, without reaching players who cannot.
- **L21-L23** [Javadoc] → `public void onStartTracking(PlayerEvent.StartTracking event)`
  > Sends a villager's level to a player who has just come within range of it.
- **L40-L45** [Javadoc] → `public static void broadcastLevelUp(EntityVillager villager, int level)`
  > Tells everyone nearby that a villager's rank changed.
  >
  > <p>Called from {@link LevelGate} at the moment the level lands, so the badge changes in step
  > with the particles rather than the next time a player walks away and back.
- **L50-L56** [Javadoc] → `public static void broadcastJobChange(EntityVillager villager)`
  > Tells everyone nearby that a villager's job changed.
  >
  > <p>The outfit is chosen from the career, so taking or losing a job has to reach the client or
  > a villager would keep wearing the clothes of a job it no longer has until someone walked away
  > and back.
- **L66-L72** [Javadoc] → `private static int careerOf(EntityVillager villager)`
  > @return the career to publish, or 0 for an unemployed villager.
  >
  > <p>Not simply the career field. Opening an unemployed villager's screen makes vanilla assign
  > it a nitwit career, so the raw field stops reading as zero while the villager is still very
  > much out of work. Sending zero keeps the client's view honest: no outfit, no rank badge.
- **L77-L80** [Javadoc] → `private static int levelOf(EntityVillager villager)`
  > @return the villager's level, falling back to the experience-derived value for one the tick
  > has not reached yet and so has no applied level recorded.

### `LibrarianCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/LibrarianCommand.java`

- **L41-L41** [Javadoc] → `private static final int STOCK`
  > The stock 1.14 gives an enchanted book trade.
- **L128-L134** [Javadoc] → `private static void sellBook(MerchantRecipeList list, int firstLevelEnd, Enchantment enchantment, int level, int price)`
  > Makes the first level's enchanted book the one asked for.
  >
  > <p>1.14's novice librarian has two of paper, a book and bookshelves, so a third of them have no
  > book at that level. Then the bookshelves make way for it, which keeps the first level the
  > same size and every trade after it on the level it was recorded at.
- **L151-L151** [Javadoc] → `private static int price(Enchantment enchantment, int level, EntityVillager villager)`
  > {@code EnchantBookForEmeraldsTrade}'s price: doubled for a treasure enchantment, at most 64.
- **L160-L163** [Javadoc] → `private static Enchantment find(String name) throws CommandException`
  > Finds an enchantment by registry name, by the name without its mod - "strengthenedvitality" -
  > or by its English name with or without spaces and underscores.

### `ModernTrades`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/ModernTrades.java`

- **L35-L35** [Javadoc] → `private static final int TRADES_PER_LEVEL`
  > 1.14 takes this many trades from a level's pool.
- **L38-L38** [Javadoc] → `private static final int STOCK`
  > 1.14's stock for an ordinary trade, the {@code MerchantOffer} constructor's default.
- **L41-L41** [Javadoc] → `private static final int GEAR_STOCK`
  > Stock for enchanted tools, weapons and armour.
- **L44-L44** [Javadoc] → `private static final List<String> FREEZING_POTIONS`
  > 26.4's {@code #tradeable} additions, Game Drops Backport's potions: the fletcher's tipped arrows take them.
- **L47-L47** [Javadoc] → `private static final String[] YELLOW_CANDLES`
  > The candles a master librarian sells, by name: Deeper Depths', then Caves &amp; Cliffs Backport's.
- **L51-L51** [Javadoc] → `private static final Map<String, Trade[][]> TABLES`
  > Career key ("profession registry name/career name") to its five levels of pools.
- **L61-L61** [Javadoc] → `interface Trade`
  > One entry in a level's pool.
- **L64-L64** [Javadoc] → `boolean available()`
  > @return false when the item this trade needs does not exist in this game
- **L67-L71** [Javadoc] → `MerchantRecipe offer(@Nullable EntityVillager villager, Random random)`
  > @param villager the villager, or null when another mod asks for an example of the trade
  >                 (JEI Villagers does, with a stand-in merchant)
  > @return the trade, or null if it cannot be made here (a map to a structure that does not exist)
- **L76-L76** [Javadoc] → `public static boolean has(String careerKey)`
  > @return true if the career has a 1.14 table
- **L81-L81** [Javadoc] → `public static int levels(String careerKey)`
  > @return how many levels the career's table defines, or 0 if it has none
- **L87-L90** [Javadoc] → `public static List<List<EntityVillager.ITradeList>> asCareerTrades(String careerKey)`
  > @return the career's 1.14 table in the shape Forge's careers use, every pool entry as its own
  > trade, for mods that read careers to list what villagers sell. Null if the career has no table.
- **L119-L124** [Javadoc] → `public static int addTier(String careerKey, int tier, EntityVillager villager, MerchantRecipeList list, Random random)`
  > Adds one level's trades to a list, picking as 1.14 does.
  >
  > @param tier the level, 1 to 5
  > @return how many trades were added
- **L156-L160** [Javadoc] → `private static List<Trade> pool(String careerKey, int tier, Trade[] own)`
  > @return a level's pool: this mod's table, then whatever other mods added to it through Backport
  > Core's {@code TradeRegistry}, then the scripts' changes ({@code mods.retrofuture.VillagerTrades}, Core's
  > {@code TradeTweaks})
- **L197-L200** [Javadoc] → `public static List<String> probe(String[] args)`
  > {@code /backporttweaks villagertrades [career] [level]}: the careers with tables, or one example of each
  > trade a career's pools can offer now (a trade a script removed shows nothing).
- **L236-L236** [Javadoc] → `public static String describe(MerchantRecipe recipe)`
  > {@code 12 x minecraft:wheat + nothing -> minecraft:emerald}, as the probes print a trade.
- **L435-L435** [Javadoc] → `private abstract static class Fixed implements Trade`
  > Fixed stacks, always available.
- **L443-L443** [Javadoc] → `private static Trade buy(Item item, int count, int stock)`
  > {@code EmeraldForItemsTrade}: the player hands over goods for one emerald.
- **L461-L461** [Javadoc] → `private static Trade sell(Item item, int emeralds, int count, int stock)`
  > {@code ItemsForEmeraldsTrade}: emeralds for goods.
- **L481-L481** [Javadoc] → `private static Trade convert(final ItemStack given, final int emeralds, final ItemStack result, final int stock)`
  > {@code ItemsForEmeraldsAndItemsTrade}: goods plus emeralds for other goods.
- **L491-L494** [Javadoc] → `private static Trade enchanted(final Item item, final int basePrice)`
  > {@code EnchantedItemForEmeraldsTrade}: an item enchanted at a level from 5 to 19, priced at the
  > base plus that level, capped at a stack.
- **L499-L499** [Javadoc] → `private static Trade enchanted(final Item item, final int basePrice, final int stock)`
  > An enchanted item stocked {@code stock}: 26.1 to 26.3 stock the weaponsmith's iron sword 12, 26.4 3 again.
- **L509-L512** [Javadoc] → `private static Trade enchantedBook()`
  > {@code EnchantedBookForEmeraldsTrade}, or with trades.modernEnchantedTrades 26.1's enchanted book trade
  > ({@link EnchantedTrades#book}). 1.12.2's own librarian trade is 1.14's formula.
- **L526-L526** [Javadoc] → `private static Trade map(final int emeralds, final String structure, final MapDecoration.Type type)`
  > {@code EmeraldForMapTrade}: emeralds and a compass for a map to the nearest such structure.
- **L552-L552** [Javadoc] → `private static Trade[] legacy(Trade... trades)`
  > @return the trades, each offered only while trades.modernCartographer is off (1.14's table)
- **L557-L557** [Javadoc] → `private static Trade[] modern(Trade... trades)`
  > @return the trades, each offered only while trades.modernCartographer is on
- **L584-L587** [Javadoc] → `private static Trade biomeMap(final String structure, final String name, final String icon, final String... types)`
  > Today's {@code TypeSpecificTrade.oneTradeInBiomes(TreasureMapForEmeralds(8, ...))}: 8 emeralds and a compass for
  > a map to the nearest such structure, sold only by cartographers of the listed biomes.
- **L607-L611** [Javadoc] → `private static Trade locatedMap(final int emeralds, final String structure, final String name, final String icon)`
  > Today's {@code TreasureMapForEmeralds} for a structure found through Backport Core's {@code /locate} registry
  > (this mod's villages, Core's temples, Tricky Trials Backport's trial chambers): offered only when an installed
  > mod has registered the structure, and only if one is found within today's 100 regions.
- **L646-L646** [Javadoc] → `private static Trade[] biomeBanners()`
  > Today's expert cartographer banners: 2 emeralds each, each color sold in the biomes listed (VillagerTrades).
- **L673-L673** [Javadoc] → `private static MerchantRecipe single(EntityVillager.ITradeList trade, EntityVillager villager, Random random)`
  > Runs a vanilla trade and returns what it added, or null if it added nothing.
- **L685-L685** [Javadoc] → `private static Trade dyed(final Item armour, final int emeralds)`
  > {@code DyedArmorForEmeraldsTrade}: leather armour in one to three dyes mixed.
- **L708-L708** [Javadoc] → `private static int mix(List<EnumDyeColor> dyes)`
  > The crafting grid's dye mix, as 1.12.2's {@code RecipesArmorDyes} and 1.14 both do it.
- **L737-L737** [Javadoc] → `private static Trade tippedArrows()`
  > {@code ItemWithPotionForEmeraldsAndItemsTrade}: five arrows and two emeralds for five tipped.
- **L765-L771** [Javadoc] → `private static Trade boatForVillage()`
  > {@code EmeraldForVillageTypeItemTrade}: one boat of the village's wood for an emerald.
  >
  > <p>1.14 reads the villager's type, fixed by the biome it was born in. 1.12.2 villagers have no
  > type, so the biome it stands in when it reaches Master decides instead - for a villager that
  > has lived in its village all along, the same answer.
- **L797-L797** [Javadoc] → `private static Trade[] everyColour(Block block, int emeralds, int count, int stock)`
  > One entry per colour, each its own pool entry, as 1.14 lists them.
- **L820-L820** [Javadoc] → `private static Trade[] beds()`
  > Beds in sixteen colours. The bed item's metadata is its colour.
- **L829-L829** [Javadoc] → `private static Trade[] banners()`
  > Banners in sixteen colours. The banner item's metadata is the dye damage of its base.
- **L838-L838** [Javadoc] → `private static Trade bell()`
  > The armourer's, weaponsmith's and toolsmith's bell, which is this mod's own block.
- **L843-L847** [Javadoc] → `private static Trade bannerPattern()`
  > The master cartographer's Globe banner pattern, 8 emeralds. With the flora package switched off
  > there is no Globe, and one of this mod's four other patterns stands in, so a master is never
  > left with nothing to sell.
- **L873-L877** [Javadoc] → `private static Trade buyDye(final EnumDyeColor colour, final int count, final int stock)`
  > {@code EmeraldForItemsTrade} for one of the four colors 1.14 gave a dye item of its own: that
  > item when the flora package is on, 1.12.2's bone meal, ink sac, cocoa beans or lapis otherwise.
  > Looked up when offered, since the table is built before items exist.
- **L905-L909** [Javadoc] → `private static Trade stew(final String effect, final int ticks)`
  > {@code SuspiciousStewForEmeraldTrade}: one emerald for a stew with a hidden effect. Each of the
  > six is its own entry in the expert farmer's pool, with 1.14's trade durations (which are not the
  > flowers' durations). Falls back to Future MC's stew, plain, when the flora package is off.
- **L936-L936** [Javadoc] → `private static Trade dyedHorseArmor(final int emeralds)`
  > {@code DyedArmorForEmeraldsTrade} for leather horse armor, which only the flora package adds.
- **L965-L965** [Javadoc] → `private abstract static class Optional implements Trade`
  > A trade on an item looked up by name, the first of the candidates that exists.
- **L998-L998** [Javadoc] → `private static Trade from(TradeVersion since, Trade trade)`
  > The trade, from that version's table on.
- **L1003-L1003** [Javadoc] → `private static Trade between(final TradeVersion since, @Nullable final TradeVersion until, final Trade trade)`
  > The trade in the tables of {@code since} up to, not including, {@code until} (null: every later one).
- **L1020-L1020** [Javadoc] → `private static Trade unless(final Trade trade, final String... absent)`
  > A trade offered only when none of the named items exist - the fallback for a missing one.
- **L1063-L1066** [Javadoc] → `private static Trade sweetBerriesBuy(final int count, final int stock)`
  > Buying sweet berries: this mod's own, or Future MC's when that is the copy kept - whichever
  > {@code FoxContent.berries()} says is in use, so a villager never asks for the hidden one.

### `PriceEngine`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/PriceEngine.java`

- **L23-L38** [Javadoc] → `public static int[] baseList(EntityVillager villager, MerchantRecipeList recipes)`
  > @return each trade's base price, in trade-list order, for the client's price display
  >
  > <p>Zero for a trade whose base has never been recorded, which means nothing has priced it.
  >
  > <h2>Why the comparison is left to the client</h2>
  > This once sent the base only where it differed from what the recipe currently cost, which
  > seemed tidier and was wrong: the packet is sent as the player interacts, and the surcharge is
  > written into the recipe <em>after</em> that. So at the moment of sending, the price always
  > still equals the base, and the screen was told nothing had moved every single time it opened.
  > It only ever appeared to work after a trade, because the second packet goes out once the
  > surcharge is in place.
  >
  > <p>The client holds the priced recipe list and can compare for itself, which needs no
  > assumption about what has happened to the recipe by the time this runs.
- **L56-L63** [Javadoc] → `public static void recordBaseIfAbsent(EntityVillager villager, MerchantRecipe recipe, String key)`
  > Records a trade's base price if it has not been seen before.
  >
  > <p>Deliberately called only when the villager has no customer, which is exactly when its
  > recipes are guaranteed to be holding base prices rather than a surcharge. Capturing the base
  > at that moment means a stray surcharge - left behind by, say, a world saved while a player had
  > the trade screen open - cannot be mistaken for the trade's real price and baked in permanently.
- **L76-L85** [Javadoc] → `private static void startDemand(EntityVillager villager, MerchantRecipe recipe, String key)`
  > Gives a trade seen for the first time the game's starting demand: minus twice its stock.
  >
  > <p>So a new trade has to sell out on several days running before its price first goes up,
  > rather than after the first. Each sold-out restock adds one stock's worth of demand and each
  > untouched one takes one away, so a trade with 12 in stock starts 24 below the point where
  > prices begin to rise.
  >
  > <p>Only ever for a trade with no demand recorded. One already in a world keeps what it has.
- **L92-L103** [Javadoc] → `public static ItemStack pricedStack(MerchantRecipe recipe)`
  > @return the stack whose count is this trade's price
  >
  > <h2>Usually the first, and when it is not</h2>
  > 1.14 only ever adjusts an offer's first cost, and every 1.14 offer with two costs puts the
  > emeralds first: an enchanted book is {@code emeralds + book}. 1.12.2 builds the same trade
  > the other way round, {@code book + emeralds}, so pricing "the first stack" here charged a
  > player who had upset a librarian eight books instead of more emeralds.
  >
  > <p>So where the emeralds are the second cost and not the first, the emeralds are the price.
  > Every other trade is priced on its first stack, as before.
- **L108-L108** [Javadoc] → `public static ItemStack unpricedStack(MerchantRecipe recipe)`
  > @return the cost stack that is not the price, which may be empty
- **L121-L127** [Javadoc] → `private static int storedBase(EntityVillager villager, MerchantRecipe recipe, String key)`
  > @return the recorded base count of the stack {@link #pricedStack} names, or -1
  >
  > <p>Also where villagers saved before second-stack pricing are put right. For such a trade the
  > figure under the old name is the base of its <em>first</em> stack - the book count - so it is
  > written back onto that stack, undoing any surcharge still sitting there, and then dropped.
- **L151-L156** [Javadoc] → `public static void applyPrice(EntityVillager villager, MerchantRecipe recipe, String key)`
  > Applies the demand-adjusted price for a single trade.
  >
  > <p>Idempotent: running it twice with the same demand produces the same price, because the
  > calculation always starts from the recorded base count.
- **L161-L167** [Javadoc] → `public static void applyPrice(EntityVillager villager, MerchantRecipe recipe, String key, int discount)`
  > Applies the price this player in particular is charged.
  >
  > @param discount what the player's standing with the villager is worth, as a negative number -
  >                 1.14's {@code specialPrice}, the only term in the whole calculation that can
  >                 bring a price below its base
- **L173-L176** [Javadoc] → `public static void applyPrice(EntityVillager villager, MerchantRecipe recipe, String key, int discount, @javax.annotation.Nullable net.minecraft.entity.player.EntityPlayer customer)`
  > @param customer the player the price is for, whose Hero of the Village discount - taken from
  >                 the base price, as 1.14 does - is added to {@code discount}; null for none
- **L201-L206** [Javadoc] → `public static void restoreBasePrice(EntityVillager villager, MerchantRecipe recipe, String key)`
  > Puts a trade back to its base price, undoing {@link #applyPrice}.
  >
  > <p>A no-op when no base has been recorded, which means we have never adjusted this trade and
  > there is nothing to undo.
- **L219-L225** [Javadoc] → `public static int priceFor(int base, int demand, int maxStackSize)`
  > The 1.14 price calculation, with no {@code specialPrice}.
  >
  > @param base         the trade's original buy-stack count
  > @param demand       accumulated demand, may be negative
  > @param maxStackSize the buy item's stack limit, the hard ceiling on price
- **L230-L235** [Javadoc] → `public static int priceFor(int base, int demand, int discount, int maxStackSize)`
  > @param discount 1.14's {@code specialPrice}, negative or zero
  >
  > <p>Added inside the clamp exactly as 1.14 has it, so a discount can take a price down to one
  > item but never to nothing.
- **L240-L240** [Javadoc] → `public static int priceFor(int base, int demand, int discount, int maxStackSize, double multiplier)`
  > @param multiplier how sharply demand moves this particular trade - see {@link #multiplierFor}.
- **L246-L266** [Javadoc] → `public static double multiplierFor(MerchantRecipe recipe)`
  > @return how sharply demand and reputation should move this trade's price
  >
  > <h2>1.14 has two of these, not one</h2>
  > Every offer carries its own multiplier, and vanilla only ever uses two values: 0.05 for the
  > ordinary trades and 0.2 for the premium ones. Applying one figure to everything, as this once
  > did, made exactly the trades players care about the least responsive.
  >
  > <h2>Which trades are premium</h2>
  > 1.12.2 recipes carry no such field, so the tier is looked up from what is being sold, against
  > which of 1.14's trades pass 0.2:
  > <ul>
  >   <li>every enchanted book, and every explorer map;</li>
  >   <li>enchanted gear, with two exceptions 1.14 builds through the constructor that defaults
  >       to 0.05 - the weaponsmith's enchanted iron sword and the fletcher's enchanted bow;</li>
  >   <li>and some gear sold plain: iron and chainmail armour, shields, the iron axe, the stone
  >       tools, the diamond hoe, saddles and leather armour.</li>
  > </ul>
  > Everything else is ordinary, including every trade the player sells into - those all pay
  > emeralds, and no 1.14 emerald-paying trade is premium.
- **L292-L292** [Javadoc] → `private static final Set<Item> PREMIUM_PLAIN`
  > Unenchanted items 1.14 sells at 0.2. Its bell is one too, but 1.12.2 has no bell to sell.
- **L301-L301** [Javadoc] → `private static final int SAFETY_LIMIT`
  > Where demand stops when no ceiling is configured. Far past anything a stack-size price needs.
- **L304-L319** [Javadoc] → `public static int updatedDemand(int demand, int uses, int maxUses)`
  > 1.14's {@code updateDemand()}, run once per restock per trade.
  >
  > <p>Reads as: a trade used more than half its stock gains demand, a trade used less loses it.
  > A trade sold out completely ({@code uses == maxUses}) gains its full stock as demand, and a
  > trade untouched since the last restock loses the same. Over time this tracks what a village's
  > players actually buy.
  >
  > <p>Unbounded by default, as 1.14 has it: the price is clamped by stack size, and that is the
  > only ceiling 1.14 has. A configured ceiling, if set, bounds both directions. The counter
  > itself cannot realistically overflow - it moves by at most one stock per restock - but it is
  > still held inside a million either way, so a corrupted save cannot wrap it round.
  >
  > @param uses    the trade's use count for the period now ending
  > @param maxUses the trade's stock per period

### `PricingHandler`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/PricingHandler.java`

- **L19-L25** [Javadoc] → `public void onContainerClosed(PlayerContainerEvent.Close event)`
  > Drops the trade a player had loaded once their screen shuts.
  >
  > <p>The refill remembers which trade to keep topping up, and that note belongs to the screen
  > rather than to the player - left behind it would outlive the villager, the session and the
  > player themselves.
- **L36-L42** [Javadoc] → `private static void returnPayment(PlayerContainerEvent.Close event)`
  > Puts whatever is left in the payment slots back in the player's inventory.
  >
  > <p>1.12.2 throws it on the ground when the screen closes; the game puts it back, and only drops
  > what will not fit. This runs before the container's own close, so anything still in a slot
  > afterwards - the part that did not fit - is dropped by 1.12.2 exactly as before.
- **L128-L138** [Javadoc] → `private int displayLevel(EntityVillager villager)`
  > @return the level to show on the trade screen.
  >
  > <p>The level actually in effect, not the one the villager's experience would imply. The two
  > disagree on purpose while a screen is open: experience earned now does not become a level
  > until the player closes it, so sending the derived value would show a rank the villager has
  > not taken yet.
  >
  > <p>Falls back to the derived level for a villager the tick has not reached, which has no
  > applied level recorded yet.

### `ReputationEvents`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/ReputationEvents.java`

- **L25-L25** [Javadoc] → `private static final double WITNESS_RANGE`
  > How far a villager has to be to have witnessed something, matching 1.14's reach.
- **L28-L31** [Javadoc] → `private static Field conversionStarter`
  > {@code private UUID converstionStarter} - vanilla's spelling - on a converting zombie
  > villager. It is the player who fed it the golden apple, and the only record of who cured it.
- **L37-L42** [Javadoc] → `public void onHurt(LivingHurtEvent event)`
  > A villager was hurt: it holds that against whoever did it.
  >
  > <p>Against the attacker only, and only the villager that was actually hit - 1.14 reports this
  > one from the victim rather than to the neighbourhood.
- **L56-L61** [Javadoc] → `public void onDeath(LivingDeathEvent event)`
  > A villager was killed: the ones who saw it hold that against whoever did it.
  >
  > <p>Told to the witnesses rather than the victim, which is the only way it can matter - a dead
  > villager's opinion goes with it. This is 1.14's {@code tellWitnessesThatIWasMurdered}.
- **L86-L102** [Javadoc] → `public void onEntityJoin(EntityJoinWorldEvent event)`
  > A zombie villager finished being cured: the villager it turned back into remembers who did it.
  >
  > <h2>Why this is caught here of all places</h2>
  > There is no event for it. 1.12.2 cures a zombie villager inside
  > {@code EntityZombieVillager.finishConversion}, which spawns the new villager and then kills the
  > zombie, and Forge has nothing to say about either half.
  >
  > <p>What that method does leave is a window: at the moment the new villager joins the world the
  > zombie is still standing in the same place, still holding the UUID of whoever fed it the golden
  > apple. So a villager appearing on top of a converting zombie villager is the cure, and the
  > zombie is asked who to thank on its way out.
  >
  > <p>This is the discount that matters. 1.14 grants both positives for a cure - 20 major and 25
  > minor - and major positive is the one gossip type that never decays, so a cured villager is
  > permanently cheaper for the player who cured it.
- **L130-L130** [Javadoc] → `private static UUID curerOf(EntityZombieVillager zombie)`
  > @return who fed this zombie villager the golden apple, or null if that cannot be read.
- **L166-L166** [Javadoc] → `private static EntityPlayer playerBehind(@Nullable Entity source)`
  > @return the player responsible for a source of damage, directly or through what they fired.

### `RollMessagesCommand`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/RollMessagesCommand.java`

- **L27-L27** [Javadoc] → `private static final String HIDDEN`
  > Kept in the persisted tag so it survives death, as a player's own setting should.
- **L79-L79** [Javadoc] → `public static boolean wantsMessages(EntityPlayer player)`
  > @return true unless this player has turned the messages off for themselves

### `ShowWares`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/ShowWares.java`

- **L26-L26** [Javadoc] → `private static final double FOCUS_RANGE_SQ`
  > The game's reach for picking a player to look at, four blocks.
- **L29-L29** [Javadoc] → `private static final double KEEP_RANGE_SQ`
  > How far the player can drift before the villager stops showing, the game's 17 squared.
- **L32-L32** [Javadoc] → `private static final int SHOWING_TICKS`
  > How long it shows something it has found a trade for, and how long it waits otherwise.
- **L36-L36** [Javadoc] → `private static final int CYCLE_TICKS`
  > Ticks between offers when there are several.

### `TradeExperience`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeExperience.java`

- **L13-L13** [Javadoc] → `private static final int LEVEL_UP_BONUS`
  > The game's bonus for the trade that levels a villager up.
- **L38-L38** [Javadoc] → `static void levelUpBonus(EntityVillager villager)`
  > Pays the level-up bonus for the trade that just earned one.

### `TradeKey`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeKey.java`

- **L16-L31** [Javadoc] → `private static final Map<MerchantRecipe, String> CACHE`
  > Keys already computed, so a trade is only ever hashed once.
  >
  > <p>Building a key means serialising the sell stack's NBT, which for an enchanted book is not
  > cheap. This is called for every trade a villager has, on every poll - and a villager with a
  > customer is polled five times a second so its experience bar keeps up with the trades being
  > made. Recomputing throughout a bulk trade was enough to be felt as a stutter.
  >
  > <p>Weakly keyed, so entries disappear when the villager's trade list drops the recipe. Keys
  > are derived from item identity only, which no part of this mod changes, so a cached entry
  > stays correct for as long as the recipe object lives - price adjustments rewrite stack counts
  > and restocks rewrite use counts, and the key deliberately depends on neither.
  >
  > <p>Only ever touched from the server thread: the two callers are the villager tick and the
  > interact handler, both server-side.
- **L37-L41** [Javadoc] → `public static String of(EntityVillager villager, MerchantRecipe recipe)`
  > Builds the storage key for a trade, or returns the one already computed for it.
  >
  > @return a string safe to use as an NBT compound key
- **L55-L71** [Javadoc] → `private static String ordinal(EntityVillager villager, MerchantRecipe recipe, String base)`
  > @return a suffix separating trades that would otherwise share a key, or nothing for the first
  >
  > <h2>Why identical trades need separating</h2>
  > The key is built from item identity and deliberately not from counts, because it has to
  > survive the price changing - that is the whole point of it. The cost is that a villager
  > offering the same items twice produces one key for both, and the two then share a base price
  > and a demand value. Vanilla re-rolls prices when it unlocks a tier, so the pair drift apart
  > and one of them ends up priced from the other's record.
  >
  > <p>Counting how many earlier trades in the villager's own list already carry this key
  > separates them without reintroducing the price into the key. Order is stable because vanilla
  > only ever appends a tier to the end of the list.
  >
  > <p>The first of a kind gets no suffix at all, so every key a world already has keeps working
  > and nothing needs migrating.
- **L122-L126** [Javadoc] → `private static long hash64(String s)`
  > FNV-1a. Chosen over {@link String#hashCode()} because that is only 32 bits, which across the
  > trades of many villagers in a long-lived world is inside the range where collisions start to
  > be likely rather than theoretical.

### `TradeScreen`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeScreen.java`

- **L21-L24** [Javadoc] → `static void refresh(EntityVillager villager, int from)`
  > Prices the trades from {@code from} on for the villager's customer and sends that player the whole list and the
  > villager's level data. Does nothing without a customer whose open screen is this villager's.

### `TradeStock`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeStock.java`

- **L17-L17** [Javadoc] → `private static final int ENCHANTED_GEAR`
  > 1.14's {@code EnchantedItemForEmeraldsTrade} stock, for every enchanted tool, weapon and armour.
- **L20-L20** [Javadoc] → `private static final Map<Item, Integer> SELLING`
  > What the villager takes, for trades where the player sells to it.
- **L23-L23** [Javadoc] → `private static final Map<Item, Integer> BUYING`
  > What the villager hands over, for trades where the player buys from it.
- **L51-L58** [Javadoc] → `public static void normalise(MerchantRecipe recipe)`
  > Brings one trade to its stock level.
  >
  > <p>Idempotent, so safe to call every poll. {@code increaseMaxTradeUses} is the only way 1.12.2
  > offers to change the figure - there is no setter - so the change is computed from the gap.
  > Vanilla's own reset raises the figure a little whenever it fires; re-applying here every poll
  > is what holds a 1.14 trade at 1.14's number regardless.
- **L80-L80** [Javadoc] → `private static int fromTable(MerchantRecipe recipe, boolean playerBuying)`
  > @return 1.14's stock for this trade, or 0 if 1.14 has no matching trade

### `TradeTables`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeTables.java`

- **L19-L19** [Javadoc] → `private static final String TABLE`
  > Records which table built the villager's current trade list.
- **L22-L25** [Javadoc] → `private static final String TIER_ENDS`
  > Trade-list size after each level was added, so a trade's tier is known rather than guessed.
  > Kept for both tables, for villagers whose first level this mod built.
- **L36-L36** [Javadoc] → `public static String careerKey(EntityVillager villager)`
  > @return the career key {@link ModernTrades} is indexed by, or null if the villager has no career
- **L47-L47** [Javadoc] → `public static Table recorded(EntityVillager villager)`
  > @return the table the villager's list was built from, or null if nothing has recorded one
- **L57-L57** [Javadoc] → `private static Table forNewTrades(EntityVillager villager)`
  > @return the table a villager building trades now should use
- **L70-L74** [Javadoc] → `public static MerchantRecipeList buildFirstTier(EntityVillager villager)`
  > Builds a new hire's first level of trades, from whichever table it should have.
  >
  > @return the new list
- **L92-L96** [Javadoc] → `public static void unlockTier(EntityVillager villager, int tier)`
  > Appends one level's trades, from the table the villager's list came from.
  >
  > @param tier the level being reached, 2 to 5
- **L133-L133** [Javadoc] → `private static void recordTierEnd(EntityVillager villager, int tier, int size)`
  > Records that the list was this long once the given level's trades were in.
- **L145-L148** [Javadoc] → `public static int tierOf(EntityVillager villager, int index)`
  > @return the tier a trade at this position unlocked at, or 0 if the villager's own record cannot
  > say, in which case the caller works it out from the career's registered trades
- **L163-L168** [Javadoc] → `public static void adopt(EntityVillager villager)`
  > Settles which table an existing villager's trades belong to, rebuilding them if nobody has
  > traded with it yet and they came from the other table.
  >
  > <p>Called from the villager tick. Cheap once settled: one tag read and one comparison.
- **L216-L227** [Javadoc] → `private static void buildFirstTrades(EntityVillager villager)`
  > Builds the first level of trades for a villager that has a career but no trades yet - another
  > mod's villager, one from a {@code /summon}, one from 1.12.2's own village houses.
  >
  > <h2>Why not leave it to vanilla</h2>
  > Vanilla builds the list when a player first opens it, in {@code populateBuyingList}, which for
  > a villager that already has a career and a level counts the level up first: one summoned at
  > level one gets level two's trades, never level one's, and level two's again when it reaches
  > it. One with a career and level zero has its career rolled again. Building the first level
  > here, as hiring does (see {@code Employment.assign}), gives every villager its own career's
  > first level and a record of where it ends, so each trade's experience follows its real tier.
- **L247-L247** [Javadoc] → `private static boolean hasTraded(EntityVillager villager, MerchantRecipeList list)`
  > @return true if a player has ever completed a trade with this villager
- **L260-L260** [Javadoc] → `private static int legacyCount(EntityVillager villager)`
  > @return how many trades the career's registered tiers give up to the villager's level
- **L279-L279** [Javadoc] → `private static void addLegacyTier(EntityVillager villager, int tier, MerchantRecipeList list)`
  > Asks the career's registered trades for one level, straight into the list.

### `TradeTier`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeTier.java`

- **L12-L12** [Javadoc] → `private static final int MAX_TIERS_SCANNED`
  > Upper bound on tiers to walk, guarding against a career that never returns null.
- **L18-L22** [Javadoc] → `public static int forIndex(EntityVillager villager, int recipeIndex)`
  > @param villager    the villager
  > @param recipeIndex position of the trade in the villager's buying list
  > @return the tier, 1 to 5

### `TradeTracker`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeTracker.java`

- **L21-L24** [Javadoc] → `private static final int TRADING_GOSSIP`
  > What one trade adds to the TRADING opinion of the player who made it. 4, from the wiki's gossip
  > table; 1.14's code added 2. It still caps at 25, about one emerald off.
- **L27-L27** [Javadoc] → `private static final byte HAPPY_PARTICLES`
  > The entity status both versions turn into green VILLAGER_HAPPY particles.
- **L30-L30** [Javadoc] → `private static final Map<EntityVillager, UUID> LAST_CUSTOMER`
  > Who last had each villager's trade screen open. Weak, so a villager that is gone is dropped.
- **L36-L52** [Javadoc] → `public static Set<String> poll(EntityVillager villager, MerchantRecipeList recipes)`
  > Reads the villager's trade list, awards experience for any trades completed since the last
  > reading, and applies current demand pricing.
  >
  > <h2>Bulk trading</h2>
  > Experience is deliberately settled in one go rather than trade by trade. Because a trade's use
  > count is cumulative, emptying a stack into a villager shows up as a single large difference on
  > the next reading, which becomes one addition to the total and one packet to the player - no
  > matter whether it was one trade or forty. Reacting to each individual trade would mean a
  > write and a packet per exchange, which is what makes bulk trading stutter.
  >
  > <p>This only affects the total. The white marker on the experience bar stays sized to a single
  > trade, because that is what it means - what the next exchange is worth, not what a stack of
  > them would be.
  >
  > @return the set of live trade keys, for pruning stale stored state
- **L143-L156** [Javadoc] → `private static int countedTrades(MerchantRecipe recipe, int lastSeen, int delta)`
  > @return how many of the trades seen since the last reading should actually count.
  >
  > <p>A trade can only be made as many times as it has stock left. Vanilla enforces that by
  > refusing to produce a result once {@code toolUses} reaches {@code maxTradeUses}, so a player
  > emptying a full stack into a trade with five uses remaining gets five trades, not however many
  > the stack would have paid for. Experience has to follow the same ceiling, or bulk trading
  > would credit trades that never happened.
  >
  > <p>Vanilla normally stops the count at the cap on its own and this changes nothing. It matters
  > when something else has pushed the use count past the maximum - another mod granting extra
  > trades, or a restock landing mid-sequence - where taking the raw difference would hand out
  > experience for trades beyond what the villager allowed.
- **L162-L172** [Javadoc] → `private static void pushToCustomer(EntityVillager villager, MerchantRecipeList recipes)`
  > Sends the villager's updated experience to whoever is trading with it.
  >
  > <p>Without this the progress bar only ever reflects what the villager was worth at the moment
  > the screen opened. Completing a trade moved the real total on the server, but the client was
  > never told, so the green fill sat still and the white preview stayed where it was until the
  > screen was closed and reopened.
  >
  > <p>Only sent when the total actually changed and only to the one player looking at it, so the
  > cost is a handful of bytes per completed trade rather than anything periodic.
- **L190-L197** [Javadoc] → `public static void updateDemandAndReset(EntityVillager villager, MerchantRecipeList recipes)`
  > Rolls demand forward for every trade and re-baselines use tracking. Called as part of a
  > restock, mirroring 1.14 where {@code updateDemand()} runs on each offer inside
  > {@code restock()}.
  >
  > <p>Order matters: demand has to be computed from the use counts of the period that is ending,
  > so this must run <em>before</em> the caller resets those counts to zero.
- **L213-L213** [Javadoc] → `public static void resetTracking(EntityVillager villager, MerchantRecipe recipe)`
  > Re-baselines tracking for one trade without touching demand.

### `TradeVersion`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeVersion.java`

- **L20-L20** [Javadoc] → `private static TradeVersion override`
  > Test only: the version to use in place of the installed one, or null.
- **L28-L28** [Javadoc] → `public static TradeVersion current()`
  > @return the table for the newest installed backport
- **L36-L36** [Javadoc] → `public static TradeVersion of(GameVersion version)`
  > @return the table for a game version: the newest constant at or below it
- **L51-L51** [Javadoc] → `public static void override(@Nullable TradeVersion version)`
  > Test only: uses {@code version} in place of the installed one; null goes back to the installed one.

### `TradeXp`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/TradeXp.java`

- **L12-L12** [Javadoc] → `private static final int[] SELLING`
  > Player gives goods, villager gives emeralds.
- **L15-L15** [Javadoc] → `private static final int[] BUYING`
  > Player gives emeralds, villager gives goods.
- **L21-L26** [Javadoc] → `public static int[] forList(EntityVillager villager, MerchantRecipeList recipes)`
  > @return experience per trade, in trade-list order, for the client's progress bar.
  >
  > <p>Order matters: the client holds the same list and indexes into this by the trade it has
  > selected, so the two have to line up.
- **L39-L39** [Javadoc] → `public static int[] usesList(MerchantRecipeList recipes)`
  > @return each trade's current use count, in trade-list order, for the client's lock display.
- **L52-L56** [Javadoc] → `public static int forTrade(MerchantRecipe recipe, int tier)`
  > @param recipe the trade
  > @param tier   the tier the trade unlocked at, 1 to 5
  > @return experience granted for completing it once

### `VillagerLevel`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/VillagerLevel.java`

- **L5-L5** [Javadoc] → `private static final int[] THRESHOLDS`
  > Cumulative experience required to have reached each level, indexed from level 1.
- **L14-L14** [Javadoc] → `public static int levelFor(int xp)`
  > @return the level, 1 to 5, that the given total experience corresponds to.
- **L25-L28** [Javadoc] → `public static int xpForLevel(int level)`
  > @return total experience needed to reach the given level, or 0 if it is out of range.
  > Matches 1.14's {@code VillagerData.func_221133_b}.
- **L36-L41** [Javadoc] → `public static int xpForNextLevel(int level)`
  > @return experience needed to reach the next level, or 0 at max level.
  >
  > <p>The XP bar in the merchant screen is drawn from this and {@link #xpForLevel(int)}, so it
  > exists now even though nothing renders it until the GUI phase.

### `Zombification`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trade/Zombification.java`

- **L34-L34** [Javadoc] → `private static final double HANDOVER_RANGE`
  > How far the zombie may spawn from where the villager died, in blocks.
- **L37-L41** [Javadoc] → `private static final double SAME_SPOT`
  > How far a cured villager may stand from a zombie that is still alive, in blocks. Vanilla
  > removes the zombie first and spawns the villager on its exact spot, so this is only for a mod
  > that cures in the other order.
- **L44-L44** [Javadoc] → `private static final long HANDOVER_TICKS`
  > How long a snapshot waits to be claimed. The spawn follows the death in the same tick.
- **L47-L47** [Javadoc] → `private static final List<Snapshot> PENDING`
  > Villagers that have just died, waiting to see whether a zombie stands up in their place.
- **L68-L68** [Javadoc] → `double distanceTo(EntityZombieVillager zombie)`
  > @return the squared distance to the zombie, or -1 if it is out of reach
- **L83-L90** [Javadoc] → `public void onVillagerDeath(LivingDeathEvent event)`
  > Takes a copy of everything worth keeping the moment a villager dies.
  >
  > <p>Taken on every villager death rather than only on the ones that turn, because at this point
  > there is no way to know: the zombie decides whether to convert after the kill, and by the time
  > it has, the villager is gone from the world entirely. A copy that nobody claims is dropped a
  > few ticks later.
- **L104-L110** [Javadoc] → `public void onZombieJoin(EntityJoinWorldEvent event)`
  > A zombie villager has appeared: if a villager just died where it is standing, it is that one.
  >
  > <p>Highest priority, so it is marked as a converted villager before Infernal Mobs, Scaling
  > Health and Champions decide what to make of it - see {@link ConvertedVillagers}. That happens
  > again each time it is loaded, for the mods that roll again then.
- **L151-L157** [Javadoc] → `public void onVillagerJoin(EntityJoinWorldEvent event)`
  > A villager appearing on top of a converting zombie villager is that zombie being cured.
  >
  > <p>There is no event for it; see {@link ReputationEvents#onEntityJoin}, which credits the cure
  > afterwards. Highest priority so the villager is itself again before any other mod looks at
  > it, and EagleMixins sees a librarian it has already rolled.
- **L174-L174** [Javadoc] → `public static boolean isCarrying(Entity entity)`
  > @return true if this is a zombie villager holding the record of the villager it was
- **L179-L184** [Javadoc] → `static void restore(EntityVillager villager, EntityZombieVillager zombie)`
  > Gives a cured villager back the life it had before it was bitten.
  >
  > <p>Done before {@link ReputationEvents} adds the gossip for the cure, so the discount lands on
  > the trades it was earned against rather than on a fresh set.
- **L228-L228** [Javadoc] → `private static void expire(long now)`
  > Drops snapshots nobody came for.
- **L237-L244** [Javadoc] → `static EntityZombieVillager convertingUnder(EntityVillager villager)`
  > @return the converting zombie villager this one was just cured out of, if any
  >
  > <p>Vanilla removes the zombie and then spawns the villager on its exact spot, so the zombie is
  > the one already marked dead, still in its chunk's entity list until the end of the tick. In a
  > row of villagers being cured together the neighbours are converting too, a block away; they
  > are still alive, and a live one only counts if it stands on the very same spot.

### `EntityTraderLlama`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/EntityTraderLlama.java`

- **L32-L32** [Javadoc] → `protected void mountTo(EntityPlayer player)`
  > No riding while the trader has hold of it.
- **L48-L48** [Javadoc] → `private void tickDespawn()`
  > 1.14's {@code maybeDespawn}; kept on the entity tick, never in a goal.
- **L63-L63** [Javadoc] → `private boolean canLeave()`
  > Not tamed, not on anyone else's lead, nobody riding it.
- **L77-L80** [Javadoc] → `public EntityLlama createChild(EntityAgeable other)`
  > A trader llama foal. The llama's own breeding makes the strength and coat; they are carried
  > across through the saved form, since 1.12.2 keeps the strength setter private.
- **L105-L108** [Javadoc] → `static final class DefendTrader extends EntityAITarget`
  > 1.14's {@code TraderLlamaDefendWanderingTraderGoal}: target whatever last hurt the trader
  > holding the lead, once per hurt. The llama's ranged attack does the rest - it spits.
- **L116-L120** [Javadoc] → `private int handledTimer`
  > The trader's revenge timer when this last fired, so one hit is answered once. The timer is
  > the trader's age at the hit, which is 0 for a hit on the tick it arrived, so "nothing
  > handled yet" has to be a value it can never take.

### `EntityWanderingTrader`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/EntityWanderingTrader.java`

- **L54-L54** [Javadoc] → `private BlockPos wanderTarget`
  > Where it was sent; cleared once it has arrived or been distracted from getting there.
- **L102-L102** [Javadoc] → `public void setDespawnDelay(int ticks)`
  > Sets the ticks until it leaves. 0 means never.
- **L133-L136** [Javadoc] → `void tickDespawn()`
  > 1.14's {@code maybeDespawn}. On the entity tick rather than in a goal: a goal's checks can go
  > unasked while another goal holds the mutex, and a timer kept there would stall.
- **L155-L159** [Javadoc] → `public boolean processInteract(EntityPlayer player, EnumHand hand)`
  > 1.14's {@code mobInteract}: a name tag names it; otherwise, if it has anything to sell and is
  > free, the trade screen opens. A spawn egg of its own kind is left to the egg, which makes a new
  > trader (there are no baby traders), and sneaking does nothing, as with villagers.
- **L184-L184** [Javadoc] → `public MerchantRecipeList getOffers()`
  > The trades, rolled the first time anyone asks.
- **L209-L209** [Javadoc] → `public void setRecipes(@Nullable MerchantRecipeList recipes)`
  > Client side only: the trade list that arrived over the network. Never called on the trader.
- **L214-L217** [Javadoc] → `public void useRecipe(MerchantRecipe recipe)`
  > A trade went through: count it, say yes, and drop 1.14's experience orbs - three to six,
  > unconditionally, since the trader has no levels to feed.
- **L229-L229** [Javadoc] → `public void verifySellingItem(ItemStack stack)`
  > 1.14's {@code notifyTradeUpdated}: a yes or a no as the result slot fills or empties.
- **L250-L255** [Javadoc] → `protected void updateItemUse(ItemStack stack, int eatingParticleCount)`
  > Plays the trader's own drinking sounds while it drinks, where 1.12.2 would play the generic one.
  >
  > <p>1.14 gives mobs a {@code getDrinkingSound} to override. 1.12.2 hard-codes the generic drink in
  > here, so this takes over the drinking case and leaves eating to the original.
- **L283-L286** [Javadoc] → `protected ResourceLocation getLootTable()`
  > No loot, as 1.14's empty loot table. What the trader is holding when it dies - the potion or
  > the milk, mid-drink - still drops at the usual 8.5% equipment chance.

### `TraderContent`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderContent.java`

- **L26-L26** [Javadoc] → `private static final int TRADER_ID`
  > Network ids within this mod; the crossbow's projectiles end at 104.
- **L30-L30** [Javadoc] → `private static final int TRADER_EGG_BASE`
  > 1.14's spawn egg colors.
- **L48-L48** [Javadoc] → `public static boolean enabled()`
  > @return true if this mod adds the wandering trader in this game - fixed for the whole session
- **L97-L104** [Javadoc] → `public static void onJoin(EntityJoinWorldEvent event)`
  > Gives villager hunters a target task for the trader too.
  >
  > <p>Runs as the hunter joins, before it has ticked, so its task list is not being iterated - the
  > one moment it is safe to add to. A mob that joins again (a chunk reloading it) is a new object
  > with a fresh task list; the duplicate check covers anything that re-fires the event on the
  > same one.
- **L144-L144** [Javadoc] → `public static final class HuntTrader extends EntityAINearestAttackableTarget<EntityWanderingTrader>`
  > A villager hunter's target task, aimed at the trader. Its own class so it can be recognized.

### `TraderGoals`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderGoals.java`

- **L19-L26** [Javadoc] → `static final class UseItem extends EntityAIBase`
  > 1.14's {@code UseItemGoal}: when a condition holds, put an item in the hand and use it, then put
  > it away with a sound. The trader's two are the invisibility potion at night and milk by day.
  >
  > <p>It takes no mutex bits, as in 1.14, so the trader keeps walking (or fleeing) while it drinks.
  > The drink itself is vanilla's item use: holding the hand active for the item's 32 ticks, then the
  > item's own {@code onItemUseFinish}, which is what applies the potion or clears the effects.
- **L41-L41** [Javadoc] → `private final boolean atNight`
  > True: drink at night while visible. False: drink by day while invisible.
- **L78-L83** [Javadoc] → `static final class TradeWithPlayer extends EntityAIBase`
  > 1.14's {@code TradeWithPlayerGoal}: stand still while someone has the trade screen open, and let
  > go of them when they walk off or close it.
  >
  > <p>1.12.2's {@code EntityAITradePlayer} is the same goal but takes an {@code EntityVillager}.
- **L120-L120** [Javadoc] → `static final class LookAtCustomer extends EntityAIWatchClosest`
  > 1.14's {@code LookAtTradingPlayerGoal}: watch whoever is trading, and nobody else while they are.
- **L140-L148** [Javadoc] → `static final class WanderToTarget extends EntityAIBase`
  > 1.14's {@code WanderToPositionGoal}: walk to the spot the trader was sent to.
  >
  > <p>Far away it heads ten blocks at a time along the straight line, so no single path is longer
  > than a mob's follow range allows - which is also why this never needs that range raised. Within
  > ten blocks it paths to the spot itself. Within {@code stopDistance} the goal ends, and ending -
  > for any reason, including being interrupted by panic or a zombie - forgets the target for good,
  > as 1.14's does. From then on the trader's home distance of 16 keeps it nearby.

### `TraderSpawner`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderSpawner.java`

- **L33-L33** [Javadoc] → `public static final String GAME_RULE`
  > The game rule current Java uses for this; added to worlds that do not have it.
- **L36-L36** [Javadoc] → `private static final int STEP`
  > How often the countdown is updated, and by how much.
- **L39-L39** [Javadoc] → `private static final int HOME_DISTANCE`
  > 1.14's home distance round the wander target.
- **L42-L42** [Javadoc] → `private static final int LLAMA_RADIUS`
  > How close to the trader its llamas are placed.
- **L77-L77** [Javadoc] → `private static void tick(WorldServer world)`
  > One minute of 1.14's {@code WanderingTraderSpawner.tick}.
- **L108-L111** [Javadoc] → `private static boolean attempt(WorldServer world)`
  > 1.14's {@code spawn}: true when the attempt is spent - a trader appeared, or there was nobody to
  > send one to.
- **L132-L132** [Javadoc] → `public static boolean previousStillAround(WorldServer world)`
  > @return true if the last natural trader may still be in the world
- **L146-L154** [Javadoc] → `public static EntityWanderingTrader spawnNear(WorldServer world, BlockPos around, boolean natural)`
  > Sends a trader to a position: a bell near it if there is one, then a spot within the spawn
  > radius, then the llamas.
  >
  > @param natural true for the timer's own traders, which leave after {@code trader.despawnTicks}
  >                and are remembered for {@code trader.oneAtATime}; false for one a command asked
  >                for, which also leaves but is not remembered
  > @return the trader, or null if no spot in ten tries would do
- **L205-L208** [Javadoc] → `static BlockPos findSpawnSpot(World world, BlockPos around, int radius, Random random)`
  > 1.14's {@code findSpawnPositionNear}: ten tries at a random column within {@code radius}, on the
  > surface, where a ground mob could spawn.
- **L226-L226** [Javadoc] → `static BlockPos nearestBell(World world, BlockPos around, int radius)`
  > The nearest loaded bell within {@code radius} of a position, or null.
- **L246-L246** [Javadoc] → `public static int[] status(WorldServer world)`
  > Ticks until the next attempt, and the chance it will have.
- **L252-L252** [Javadoc] → `public static void setDelay(WorldServer world, int ticks)`
  > Sets the countdown, for testing.
- **L259-L259** [Javadoc] → `public static final class Data extends WorldSavedData`
  > The countdown, the chance and the last trader, kept with the overworld.

### `TraderTrades`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/TraderTrades.java`

- **L31-L31** [Javadoc] → `private static final int BUYING_PICKS`
  > How many trades each pool contributes, in the order the wiki lists them.
- **L47-L47** [Javadoc] → `interface Trade`
  > One entry in a pool.
- **L50-L50** [Javadoc] → `boolean available()`
  > @return false when the item this trade needs does not exist in this game
- **L53-L53** [Javadoc] → `MerchantRecipe offer(Random random)`
  > @return the trade, or null if it cannot be made here
- **L58-L63** [Javadoc] → `public static MerchantRecipeList roll(Random random)`
  > A fresh trader's trades: two bought, two special, five ordinary, in that order on screen.
  >
  > <p>Picking is 1.14's {@code addTrades}: distinct entries at random from the pool's available
  > ones, all of them when the pool is no bigger than the count.
- **L76-L76** [Javadoc] → `public static List<MerchantRecipe> examples(Random random)`
  > @return every trade the three pools can produce in this game, one example each - for listings
- **L93-L96** [Javadoc] → `private static List<Trade> pool(List<Trade> own, TradeRegistry.TraderPool which)`
  > @return this mod's pool, then whatever other mods added to it through Backport Core's TradeRegistry, then
  > the scripts' changes ({@code mods.retrofuture.WanderingTrader}, Core's {@code TradeTweaks})
- **L133-L133** [Javadoc] → `public static List<String> probe(String[] args)`
  > {@code /backporttweaks wanderingtrader [pool]}: one example of each trade the pools can offer now.
- **L287-L287** [Javadoc] → `private static Trade from(TradeVersion since, Trade trade)`
  > The trade, from that version's table on.
- **L292-L292** [Javadoc] → `private static Trade between(final TradeVersion since, @Nullable final TradeVersion until, final Trade trade)`
  > The trade in the tables of {@code since} up to, not including, {@code until} (null: every later one).
- **L314-L314** [Javadoc] → `private static ItemStack log(BlockPlanks.EnumType wood, int count)`
  > 1.12.2 keeps oak to jungle on one log block and acacia and dark oak on a second.
- **L348-L351** [Javadoc] → `private static Trade enchantedPickaxe()`
  > An iron pickaxe enchanted at level 5 to 19, for one emerald plus one per level - 1.14's {@code
  > EnchantedItemForEmeralds} with a base price of 1. One in stock.
- **L369-L369** [Javadoc] → `private static Trade buy(final ItemStack wanted, final int emeralds, final int stock)`
  > The trader pays {@code emeralds} for {@code wanted}.
- **L384-L384** [Javadoc] → `private static Trade sell(final ItemStack sold, final int emeralds, final int stock)`
  > The trader sells {@code sold} for {@code emeralds}.
- **L399-L399** [Javadoc] → `private static Trade optionalSell(final int emeralds, final int count, final int stock, final String... candidates)`
  > A sale of an item looked up by name: the first of the candidates that exists, or no trade.

### `RenderTraderLlama`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/client/RenderTraderLlama.java`

- **L27-L27** [Javadoc] → `private final ModelLlama model`
  > Slightly inflated, as vanilla's decor model is, so it sits over the coat.

### `RenderWanderingTrader`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/trader/client/RenderWanderingTrader.java`

- **L35-L35** [Javadoc] → `protected void preRenderCallback(EntityWanderingTrader entity, float partialTicks)`
  > Villagers and the trader are drawn at fifteen sixteenths.
- **L41-L45** [Javadoc] → `private static final class HeldItem implements LayerRenderer<EntityWanderingTrader>`
  > 1.14's {@code CrossedArmsItemLayer}: the held item forward of the arms, drawn as an item lying
  > on the ground is, which gives it its size and angle. The trader only ever holds the potion or
  > the milk it is drinking.

### `LegacyHouseWorkstations`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/LegacyHouseWorkstations.java`

- **L32-L32** [Javadoc] → `private static final class Spot`
  > A workstation at a building-relative spot. Local z = 0 is the building's front.
- **L82-L82** [Javadoc] → `public static void furnish(World world, StructureStart start, StructureBoundingBox area)`
  > Furnishes every legacy village building in this start that the chunk being populated reaches.
- **L101-L104** [Javadoc] → `private static boolean isBuilt(StructureComponent piece)`
  > A 1.12.2 village building settles its height the first time any part of it is placed. Until then
  > its box is still at the height it was laid out at, and local coordinates would land in the air.
- **L140-L140** [Javadoc] → `private static IBlockState face(IBlockState state, EnumFacing front)`
  > Turns a directional workstation to face the building's door.
- **L165-L168** [Javadoc] → `private static BlockPos local(StructureComponent piece, int x, int y, int z)`
  > {@code StructureComponent.getXWithOffset} and friends, which are protected: building-relative
  > coordinates to world coordinates for the building's facing.

### `VillageMarketStall`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/VillageMarketStall.java`

- **L23-L23** [Javadoc] → `private static final EnumDyeColor[] AWNINGS`
  > The awnings 1.14 uses on its stalls: a plain white and a colour beside it.

### `VillagePieces`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/VillagePieces.java`

- **L24-L29** [Javadoc] → `public static void register()`
  > Makes the pieces known to the save format.
  >
  > <p>The save names are prefixed because they share a namespace with every other mod's village
  > pieces, and a collision would have one mod's building loaded as another's.
- **L41-L63** [Javadoc] → `private static void stabiliseHandlerOrder()`
  > Makes the order mods' village pieces are offered in stable from one launch to the next.
  >
  > <h2>What goes wrong without it</h2>
  > Forge keeps the creation handlers in a {@code HashMap} keyed on the handler's component class,
  > and hands them to village generation by iterating it. A {@code Class} hashes by identity, and
  > identity hashes depend on how much of the JVM's hashing has already happened - so that
  > iteration order is not the same twice.
  >
  > <p>Order is not cosmetic here. Vanilla picks a piece by rolling against the total weight and
  > walking the list subtracting as it goes, so the same roll lands on a different piece if the
  > list is in a different order. The whole village follows from those picks: it grew east one run
  > and west the next, on one seed, with no change but the order.
  >
  > <p>Swapping the map for a {@code LinkedHashMap} makes it registration order instead, and mods
  > load in a fixed order. Anything already registered is carried over sorted by class name, so
  > mods that got in first are ordered too rather than keeping whatever the hash map had.
  >
  > <p>This helps every mod that adds village pieces, not only this one - Recurrent Complex, which
  > is how RLCraft's houses arrive, is subject to exactly the same thing. It is also entirely
  > optional: if the field cannot be reached the only loss is that a seed stops meaning the same
  > thing twice, so a failure here is logged and generation carries on.
- **L105-L108** [Javadoc] → `}`
  > The enclosed workshop: a real house, so it is allowed to be as common as vanilla's own small
  > houses and to scale with the village.

### `VillageWorkstationPiece`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/VillageWorkstationPiece.java`

- **L22-L22** [Javadoc] → `public VillageWorkstationPiece()`
  > Required by {@code MapGenStructureIO}, which instantiates pieces reflectively when loading.
- **L47-L47** [Javadoc] → `protected Block workstation()`
  > @return the block this building was laid out to hold, or null if it is not installed.
- **L53-L59** [Javadoc] → `protected boolean placeWorkstation(World world, StructureBoundingBox box, int x, int y, int z, EnumFacing facing)`
  > Puts the workstation down, facing the given way in the building's own coordinates.
  >
  > <p>The piece's rotation is applied to the block state by {@code setBlockState}, so a
  > workstation laid out facing the door faces the door whichever way the building ended up
  > turned - which is why these are written as if every building faced north.

### `WorkstationPool`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/WorkstationPool.java`

- **L26-L31** [Javadoc] → `public static List<Block> blocks()`
  > @return the blocks village generation may choose from, in the mapping's own order
  >
  > <p>Resolved on each call rather than cached: the mapping is reloaded when the config changes,
  > and generation is far too rare for the cost to matter.
- **L55-L60** [Javadoc] → `public static List<Block> weighted()`
  > @return the pool with each block repeated as many times as its weight
  >
  > <p>Weighting by repetition rather than by running totals: the lists are a dozen entries long
  > and picked from a handful of times per village, so the simple version is the right one.
- **L96-L103** [Javadoc] → `public static Block pick(Random random)`
  > @return a workstation for a building about to be laid out, or null if the pool is empty
  >
  > <p>Chosen when the piece is created rather than when it is built, because a village's layout is
  > decided in one go and then written to disk - the building may not actually be constructed until
  > a later session. The choice travels in the piece's own NBT, which is why this returns a block
  > to be recorded by name rather than being re-rolled at build time.
- **L109-L114** [Javadoc] → `public static Block pick(Random random, @Nullable Block besides)`
  > @param besides a block the answer must not be, or null for no restriction
  >
  > <p>Used where the workstation being replaced is itself in the pool - swapping a cauldron for a
  > cauldron is a wasted roll, and at a glance looks like the swap simply not working.
- **L132-L132** [Javadoc] → `public static Block byName(String name)`
  > @return the block a recorded name refers to, or null if nothing by that name is installed.
- **L141-L141** [Javadoc] → `public static String nameOf(@Nullable Block block)`
  > @return the name to record for a block, or an empty string for none.

### `AtlasVillages`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/AtlasVillages.java`

- **L29-L29** [Javadoc] → `private static final int INTERVAL`
  > How often each world is checked for villages not yet drawn.
- **L32-L32** [Javadoc] → `private static final String[] PRIORITY`
  > The atlas's tile names, best first: where two pieces share a chunk, the higher one is drawn.
- **L132-L132** [Javadoc] → `private static String tileFor(NBTTagCompound child)`
  > The atlas tile nearest in meaning to a piece, or null to draw nothing (streets, decorations).
- **L233-L233** [Javadoc] → `private static boolean autoMarkers()`
  > The atlas's own "automatically mark villages" setting, which its village markers follow.
- **L244-L244** [Javadoc] → `public static final class Drawn extends WorldSavedData`
  > Which villages have been drawn, saved with the world so each is drawn once.

### `BackportBlocks`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/BackportBlocks.java`

- **L18-L18** [Javadoc] → `private static final String BC`
  > Backport Core, which has the blocks two backports need (its shared blocks, since 1.5.1).
- **L21-L21** [Javadoc] → `private static final String UA`
  > Update Aquatic Backport, whose sea pickle an older version (before 1.3.1) keeps.
- **L26-L32** [Javadoc] → `private static final Map<String, String> OWN`
  > 1.14 blocks this mod adds itself, placed whatever {@code villages.backportBlocks} says: that
  > setting is about borrowing other mods' blocks, and these are not borrowed. Each still goes
  > through {@code FutureMc.preferred} afterwards, so with Future MC's kept, its twin is placed.
  > A block switched off in this mod's config is not registered, and the converted names - Future
  > MC's, then air - are used as before.
- **L39-L39** [Javadoc] → `private static final Map<String, List<Option>> TABLE`
  > 1.14 block name, with {@code #double} for a double slab, to the blocks to try in order.
- **L118-L121** [Javadoc] → `static IBlockState resolve(String source, NBTTagCompound sourceProps, NBTTagCompound props)`
  > @param source 1.14 block name, e.g. {@code minecraft:stripped_spruce_log}
  > @return the backport mod's state for it, or null to place the converted 1.12.2 block
- **L167-L167** [Javadoc] → `private static boolean family(String name)`
  > @return true for this mod's own blocks and the family's: tried before any other mod's
- **L189-L189** [Javadoc] → `private static void addIfAbsent(String source, String name)`
  > Adds a name only if no line above has it, for the long tail no 1.14 village uses today.

### `FlatVillageSwap`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/FlatVillageSwap.java`

- **L18-L18** [Javadoc] → `public void onCreateSpawn(WorldEvent.CreateSpawnPosition event)`
  > A new world, before its spawn search generates anything.
- **L24-L24** [Javadoc] → `public void onWorldLoad(WorldEvent.Load event)`
  > A world that already has its spawn. Does nothing if the spawn search already swapped it.

### `MapGenModernVillage`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/MapGenModernVillage.java`

- **L36-L36** [Javadoc] → `private static final java.util.Map<net.minecraft.world.World, MapGenModernVillage> STAND_INS`
  > The generators standing in for a world generator's own (Caves &amp; Cliffs Backport's), by world.
- **L40-L40** [Javadoc] → `private int spacing`
  > 1.12.2's village spacing in chunks, as copied from the generator replaced.
- **L43-L47** [Javadoc] → `private net.minecraft.world.gen.structure.MapGenStructure otg`
  > Open Terrain Generator's own village generator, when this stands in for it: villages go only
  > where its biome configs allow, of the kind they name, and fall back to it where 1.14 villages
  > cannot be laid out. Null in every other world.
- **L60-L63** [Javadoc] → `static MapGenModernVillage forOtg(net.minecraft.world.gen.structure.MapGenStructure otg) throws ReflectiveOperationException`
  > Stands in for Open Terrain Generator's village generator, keeping its spacing, its biomes and
  > the village kind each biome config names.
- **L101-L101** [Javadoc] → `ModernVillageStart.Type typeAt(net.minecraft.world.biome.Biome biome)`
  > @return the 1.14 village kind for a village starting in this biome
- **L107-L113** [Javadoc] → `protected boolean canSpawnStructureAtCoords(int chunkX, int chunkZ)`
  > 1.14's {@code VillageFeature.isFeatureChunk}: the region's candidate chunk on 1.12.2's grid (which is
  > 1.14's: spacing 32, separation 8, salt 10387312), whose biome at the newest installed version's point
  > (Backport Core's placement table: the block biome at (9, 9) to 1.15, the 1:4 cell at (4x + 2, 4z + 2) from
  > 1.16) is a village biome. 1.12.2 reads the 1:4 cell at (8, 8) instead, which moves villages near biome
  > edges off the seed maps. With OTG, its own biome list and 1.12.2's point.
- **L132-L135** [Javadoc] → `static boolean startsAtModern(net.minecraft.world.World world, int spacing, int chunkX, int chunkZ)`
  > The village start rule of 1.14 and later, on the vanilla village biomes (Forge's list, with this mod's
  > snowy tundra): the grid candidate, and the biome at the newest installed version's point.
- **L145-L145** [Javadoc] → `static boolean isGridCandidate(net.minecraft.world.World world, int spacing, int chunkX, int chunkZ)`
  > @return true if the chunk is its region's candidate on the village grid (spacing, 8 apart, salt 10387312)
- **L153-L156** [Javadoc] → `public boolean startsAt(net.minecraft.world.World world, int chunkX, int chunkZ)`
  > @return true if a village starts in this chunk - what 1.14's outposts ask of every chunk within
  >         ten of their own, to stay out of villages
- **L164-L164** [Javadoc] → `public int spacing()`
  > @return the village grid spacing, in chunks (the world generator's, where it rules villages)
- **L170-L170** [Javadoc] → `public ScatteredPlacement placement()`
  > @return the grid villages start on in this world: 1.14's (this generator's spacing), or the world generator's
- **L176-L176** [Javadoc] → `public ScatteredPlacement placement(net.minecraft.world.World world)`
  > @return {@link #placement()} in this world
- **L184-L187** [Javadoc] → `private StartRule rule()`
  > The world generator's rule for where villages start, where it has one (Caves &amp; Cliffs Backport's 1.18
  > terrain, through Backport Core's {@code StartRules}: 1.18.2's villages), or null for 1.14's.
- **L193-L193** [Javadoc] → `private static ModernVillageStart.Type ruledType(StartRule rule, int chunkX, int chunkZ)`
  > @return the type the world generator's rule names for a start ("village_desert"), or null for none
- **L220-L225** [Javadoc] → `void startsNear(net.minecraft.world.World world, int chunkX, int chunkZ, java.util.function.Consumer<StructureStart> out)`
  > Every village whose box (grown by 12 blocks, 1.18's adapt_noise box) reaches a chunk, laid out first if it was
  > not, for Backport Core's {@code TerrainAdaptation}: a 1.18 generator shapes its terrain around the houses
  > before the chunk exists. The layout reads only {@code TerrainHeights}, so laying it out early changes nothing.
  > Loads and generates nothing.
- **L254-L254** [Javadoc] → `public String getStructureName()`
  > OTG saves its villages as "OTGVillage"; keeping the name keeps the villages already there.
- **L273-L281** [Javadoc] → `public ModernVillageStart.Type startTypeAt(net.minecraft.world.World world, int chunkX, int chunkZ)`
  > The 1.14 village type that starts in a chunk, for Backport Core's {@code /locate structure}: the start rule
  > ({@link #canSpawnStructureAtCoords}) and the type {@link #getStructureStart} gives it, from the biome at
  > block (9, 9). Villages not yet generated are found too, since the seed and the biome decide both. A village
  > already generated the 1.12.2 way, before 1.14 villages were switched on, is not one of today's types and is
  > skipped, as is a start laid out with nothing in it. Loads and generates nothing.
  >
  > @return the type, or null where no 1.14 village starts
- **L301-L301** [Javadoc] → `public static MapGenModernVillage of(net.minecraft.world.World world)`
  > @return the overworld's village generator if it is this one and builds 1.14 villages, else null
- **L371-L371** [Javadoc] → `private static Object otgVillageGenerator(net.minecraft.world.gen.IChunkGenerator generator)`
  > @return the village generator OTG keeps on its world object, or null
- **L384-L384** [Javadoc] → `private static net.minecraft.world.gen.IChunkGenerator innerStructureGenerator( @javax.annotation.Nullable net.minecraft.world.gen.IChunkGenerator outer)`
  > @return the vanilla overworld generator a terrain mod keeps for its structures, or null
- **L402-L402** [Javadoc] → `private int villageSize()`
  > 1.12.2's village size setting, which other mods' pieces scale their limits by.
- **L449-L455** [Javadoc] → `public synchronized boolean generateStructure(net.minecraft.world.World world, java.util.Random random, net.minecraft.util.math.ChunkPos chunk)`
  > Places the chunk's village pieces, then - for villages built 1.12.2's way - the workstations
  > 1.12.2's houses lack. See {@link com.canoestudio.retrofuturevillageandpillage.village.LegacyHouseWorkstations}.
  > Then snow over the pieces (1.14's freeze_top_layer, Backport Core's {@code FreezeTopLayer}): 1.12.2's own
  > snow pass comes later in a Default world but skips every column a lamp lights, and Caves &amp; Cliffs' 1.18
  > terrain snowed before the village was built.
- **L484-L484** [Javadoc] → `private StructureStart otgStart(int chunkX, int chunkZ)`
  > OTG's own village, for where 1.14's cannot be laid out: its generator, with this one's world and random.
- **L501-L501** [Javadoc] → `MODERN, /** 1.12.2's villages. */ LEGACY } /** Registers the saved-data names and the generator swap. Called once, during init. */ public static void register()`
  > 1.14's villages, from 1.14's own structure files.
- **L503-L503** [Javadoc] → `LEGACY } /** Registers the saved-data names and the generator swap. Called once, during init. */ public static void register()`
  > 1.12.2's villages.
- **L507-L507** [Javadoc] → `public static void register()`
  > Registers the saved-data names and the generator swap. Called once, during init.
- **L586-L586** [Javadoc] → `private static MapGenModernVillage otgSwap(Object otg)`
  > Only with 1.14 villages switched on: in 1.12.2 style OTG's own villages are the right ones.
- **L601-L604** [Javadoc] → `private static final class Wrapped`
  > A generator another mod has wrapped: the wrapper holds a hook object with a public
  > {@code base} field naming the generator it stands in front of.

### `MapGenOutpost`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/MapGenOutpost.java`

- **L37-L37** [Javadoc] → `private static final int SEED`
  > 1.14's {@code PillagerOutpostStructure.getSeedModifier}.
- **L40-L40** [Javadoc] → `private static final int SEPARATION`
  > 1.14's village separation, which outposts share.
- **L43-L43** [Javadoc] → `private static final int VILLAGE_CLEARANCE`
  > How far round an outpost 1.14 looks for a village start, in chunks.
- **L57-L57** [Javadoc] → `public static synchronized MapGenOutpost of(World world)`
  > @return this world's outposts, or null where there are none
- **L81-L86** [Javadoc] → `private static boolean allowedIn(World world)`
  > Outposts are this mod's own raid content: only with this mod's raids, only in the overworld,
  > only where structures are on, and only where the terrain can be predicted to plan on.
  > Never in superflat: no 1.12.2 preset can list them, and today's default preset has villages and no outposts
  > (Backport Core's {@code FlatWorlds}).
- **L116-L119** [Javadoc] → `private StartRule rule()`
  > The world generator's rule for where outposts start, where it has one (Caves &amp; Cliffs Backport's 1.18
  > terrain, through Backport Core's {@code StartRules}: 1.18's outposts), or null for 1.14's.
- **L125-L125** [Javadoc] → `public int spacing()`
  > @return the outposts' grid spacing in chunks (the village grid's, or the world generator's)
- **L131-L131** [Javadoc] → `public ScatteredPlacement placement()`
  > @return the grid outposts start on in this world: 1.14's, or the world generator's ({@link #rule})
- **L137-L141** [Javadoc] → `void startsNear(World world, int chunkX, int chunkZ, java.util.function.Consumer<StructureStart> out)`
  > Every outpost whose box (pillagers' margin included: 12 blocks, 1.18's adapt_noise box) reaches a chunk, laid
  > out first if it was not, for Backport Core's {@code TerrainAdaptation}: a 1.18 generator shapes its terrain
  > around them before the chunk exists. Loads and generates nothing.
- **L169-L169** [Javadoc] → `public static int salt()`
  > {@code PillagerOutpostStructure}'s seed modifier: the outposts' grid salt.
- **L174-L177** [Javadoc] → `public boolean startsAt(World world, int chunkX, int chunkZ)`
  > @return true if an outpost starts in this chunk (by the seed, laid out or not), skipping a start laid out with
  >         nothing in it; for Backport Core's {@code /locate}. Loads and generates nothing.
- **L229-L233** [Javadoc] → `static boolean isOutpostBiome(Biome biome)`
  > 1.14's five biomes, and - with {@code raids.outpostsInModdedBiomes} - another mod's biome that
  > is like one of them: open plains, sandy desert, savanna, coniferous forest or snowy flats, but
  > not hills, mountains, water or beaches.

### `ModVillagePieces`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModVillagePieces.java`

- **L32-L32** [Javadoc] → `private static final int VANILLA_WEIGHT`
  > The total weight of vanilla's nine house pieces, which mod pieces compete with in 1.12.2.
- **L35-L35** [Javadoc] → `private static final int TRIES`
  > Plots tried per piece before giving up on it.
- **L38-L38** [Javadoc] → `private static final int STEP`
  > Spacing between candidate plots along a street's side.
- **L41-L41** [Javadoc] → `private static final int MAX_SLOPE`
  > Most the ground may rise and fall across a building's footprint.
- **L44-L44** [Javadoc] → `private static final int MAX_STREET_GAP`
  > Most a building's ground may sit above or below the street it stands beside.
- **L165-L165** [Javadoc] → `private static final class Plot`
  > A spot at a street's edge, and the way a building there faces away from the street.
- **L180-L183** [Javadoc] → `private static List<Plot> plots(List<StructureComponent> components, TerrainHeights heights)`
  > Plots along every side of every street and of the town centre, one block out from its edge,
  > facing away from it - the position and facing a 1.12.2 road hands a house beside it.
- **L223-L226** [Javadoc] → `private static boolean place(StructureVillagePieces.PieceWeight weight, VillagerRegistry.IVillageCreationHandler handler, StructureVillagePieces.Start start, List<StructureComponent> com`
  > Asks the handler to build its piece at the first plot it accepts. Handlers check for overlap
  > against the list themselves, which holds the 1.14 village's own pieces too.
- **L257-L268** [Javadoc] → `private static final class Ground`
  > Whether a building's footprint is fit to build on, judged from the predicted terrain before
  > anything is placed.
  >
  > <p>A 1.12.2 village piece levels itself to the average ground height under it when it is
  > built, and Recurrent Complex fills dirt down to the ground beneath. On ground that falls away
  > steeply - Dregora's terraced badlands and mountainsides - that average leaves one side buried
  > and the other standing on a wall of dirt. On a lake the average is the water's surface, and
  > the building floats. 1.12.2's own villages have the same weakness; they are just rarely built
  > on ground this rough. So a plot is only taken if its ground is dry, rises and falls by no more
  > than {@value #MAX_SLOPE} blocks, and sits within {@value #MAX_STREET_GAP} of the street.
- **L303-L303** [Javadoc] → `private static StructureVillagePieces.PieceWeight pick(List<StructureVillagePieces.PieceWeight> weights, Random random)`
  > 1.12.2's weighted pick, honouring each piece's limit.
- **L349-L352** [Javadoc] → `static List<String> names(VillagerRegistry.IVillageCreationHandler handler)`
  > The names a handler's pieces can be excluded by: its mod's id, the mod id with the piece's
  > class name, and for Recurrent Complex the structure's own name.
- **L409-L409** [Javadoc] → `static File jarOf(Class<?> type) throws Exception`
  > @return the jar or folder a class was loaded from, as a canonical path
- **L428-L428** [Javadoc] → `private static void listOnce(Map<Class<?>, VillagerRegistry.IVillageCreationHandler> handlers)`
  > Logs the pieces on offer once, with the names the exclusion list accepts.
- **L442-L442** [Javadoc] → `private static final class StandIn extends StructureVillagePieces.Start`
  > The 1.12.2 village start the handlers are given, standing for the 1.14 village.

### `ModernPools`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModernPools.java`

- **L39-L39** [Javadoc] → `public static final class Pool`
  > {@code JigsawPattern}: a weighted list of elements and the pool to fall back on.
- **L43-L43** [Javadoc] → `final List<Element> expanded`
  > Each element repeated by its weight, as 1.14 stores them.
- **L45-L45** [Javadoc] → `final List<Element> distinct`
  > Each distinct element once, in file order. Pieces save their element as an index into this.
- **L55-L55** [Javadoc] → `Element random(Random random)`
  > {@code func_214944_a}: one element at random, weighted.
- **L60-L60** [Javadoc] → `List<Element> shuffled(Random random)`
  > {@code func_214943_b}: every weighted entry, shuffled.
- **L65-L69** [Javadoc] → `List<Element> shuffled(Random random, boolean fastutil)`
  > @param fastutil shuffled as 1.18.2's {@code StructureTemplatePool.getShuffledTemplates} does, with fastutil's
  >                 {@code ObjectArrays.shuffle}: the same swaps as {@code Collections.shuffle}, but it also draws
  >                 {@code nextInt(1)} for the last element, so the random ends one draw further on
- **L87-L91** [Javadoc] → `int maxHeight(boolean modern)`
  > {@code func_214945_a}: the tallest element, for reserving room above a piece.
  >
  > @param modern measured on 1.18.2's templates (see {@link ModernTemplate#get(String, boolean)})
- **L111-L111** [Javadoc] → `public abstract static class Element`
  > {@code JigsawPiece}: one thing a pool can place.
- **L114-L114** [Javadoc] → `Pool pool`
  > Set once the element is in a pool, so a piece can save it by pool and index.
- **L122-L126** [Javadoc] → `abstract List<ModernTemplate.PlacedJigsaw> jigsaws(BlockPos at, Rotation rotation, Random random, boolean modern)`
  > The element's jigsaws placed at {@code at}, shuffled. {@code modern}: from 1.18.2's templates (see
  > {@link ModernTemplate#get(String, boolean)}), listed in 1.18.2's order before the shuffle (see
  > {@link ModernTemplate#jigsaws}), not 1.14's.
- **L133-L133** [Javadoc] → `abstract StructureBoundingBox boundingBox(BlockPos at, Rotation rotation, boolean modern)`
  > @param modern the box of 1.18.2's template rather than 1.14's
- **L140-L140** [Javadoc] → `int groundLevelDelta()`
  > 1.14's default ground level delta, used for every element type.
- **L171-L171** [Javadoc] → `public static final class SingleElement extends Element`
  > {@code SingleJigsawPiece}: one structure file, with its processors.
- **L176-L179** [Javadoc] → `float integrity`
  > 1.14's {@code IntegrityProcessor}: the share of the template's blocks that are placed, each
  > kept or dropped by a roll seeded from its position. 1 places them all.
- **L192-L192** [Javadoc] → `ModernTemplate template(boolean modern)`
  > @param modern 1.18.2's version of the template, where Mojang changed it after 1.14
- **L208-L208** [Javadoc] → `public static final class FeatureElement extends Element`
  > {@code FeatureJigsawPiece}: a tree, a hay pile, a patch of flowers. One block, facing down.
- **L231-L231** [Javadoc] → `public static final class ListElement extends Element`
  > {@code ListJigsawPiece}: several elements placed together; the first supplies the jigsaws.
- **L264-L264** [Javadoc] → `static final class Rule`
  > {@code RuleEntry}: when the template block and the world block both match, place the output.
- **L346-L352** [Javadoc] → `static IBlockState process(List<List<Rule>> processors, ModernTemplate.PaletteEntry source, @Nullable IBlockState state, World world, BlockPos pos, boolean modern)`
  > {@code RuleStructureProcessor}: the first rule that matches decides the block. Seeded from the
  > position, as 1.14 does, so the same village rebuilt from its seed weathers the same way.
  >
  > @param modern seeded as 1.18.2 seeds it (see positionSeed)
  > @return the state to place in place of the template's
- **L368-L371** [Javadoc] → `/** @return true if 1.14's`
  > {@code MathHelper.getPositionRandom}, which 1.12.2 marks client-only, so a dedicated server
  > does not have it.
- **L372-L372** [Javadoc] → `static boolean keeps(SingleElement element, BlockPos pos, boolean modern)`
  > @return true if 1.14's {@code IntegrityProcessor} keeps the block placed here
- **L377-L380** [Javadoc] → `private static long positionSeed(BlockPos pos, boolean modern)`
  > @param modern 1.18.2's {@code Mth.getSeed}, which drops the low 16 bits; without it, 1.12.2's
  >               {@code getCoordinateRandom}, as this port has always seeded 1.14's villages
- **L391-L391** [Javadoc] → `public static synchronized Pool get(String name)`
  > @return the pool by its 1.14 name without the namespace, or null if there is none
- **L414-L414** [Javadoc] → `private static final String[] KINDS`
  > Every jigsaw structure ported from 1.14, by its folder under {@code structures/}.

### `ModernTemplate`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModernTemplate.java`

- **L33-L33** [Javadoc] → `private static final String V118`
  > Where 1.18.2's changed templates are kept, beside 1.14's.
- **L36-L36** [Javadoc] → `private static final ModernTemplate EMPTY`
  > A missing template, so a bad pool entry costs one log line rather than a crash.
- **L47-L47** [Javadoc] → `static final class PaletteEntry`
  > One palette slot: the 1.12.2 state to place, and the 1.14 block it was.
- **L79-L79** [Javadoc] → `IBlockState state()`
  > @return the state to place, or null for "place nothing"
- **L118-L126** [Javadoc] → `static final class Jigsaw`
  > A jigsaw connector, in template coordinates.
  >
  > <p>1.14 gives a jigsaw one attachment type, and two jigsaws join when theirs are equal. 1.16 and later give it a
  > name and a target instead, and it joins a jigsaw named its target; Mojang's upgrade of 1.14's files sets both to
  > the old attachment type, so a 1.14 file reads here as that. A 1.16 jigsaw also has a top, the way it is turned
  > about its front, and a joint: a rollable one joins whatever way the other is turned, an aligned one only a
  > jigsaw turned the same way. 1.14's horizontal jigsaws are aligned with their top up, its vertical ones rollable.
- **L133-L133** [Javadoc] → `final EnumFacing top`
  > null where it never matters: a rollable 1.14 jigsaw.
- **L138-L138** [Javadoc] → `Jigsaw(BlockPos pos, EnumFacing facing, String pool, String attachment)`
  > A 1.14 jigsaw.
- **L143-L143** [Javadoc] → `Jigsaw(BlockPos pos, EnumFacing facing, String pool, String name, String target, @Nullable EnumFacing top, String joint)`
  > @param joint 1.16's "rollable" or "aligned", or "" for the default: aligned when horizontal
- **L174-L174** [Javadoc] → `static final class PlacedJigsaw`
  > A jigsaw placed in the world: where it is and which way it faces after rotation.
- **L189-L193** [Javadoc] → `boolean attachesTo(PlacedJigsaw other)`
  > 1.18.2's {@code JigsawBlock.canAttach}, with this the parent's jigsaw: facing each other, turned alike unless
  > this one is rollable, and the other named this one's target. For 1.14's files that is 1.14's
  > {@code JigsawBlock.func_220171_a}: facing each other, and the same attachment type.
- **L240-L240** [Javadoc] → `public static synchronized ModernTemplate get(String location)`
  > @param location as 1.14 names it, e.g. {@code village/plains/houses/plains_small_house_1}
- **L250-L253** [Javadoc] → `public static synchronized ModernTemplate get(String location, boolean modern)`
  > @param modern 1.18.2's version where it differs from 1.14's, for villages laid out as 1.18.2 lays them out;
  >               1.14's file where Mojang left it alone
- **L295-L295** [Javadoc] → `static BlockPos transform(BlockPos pos, Rotation rotation)`
  > 1.14's {@code Template.getTransformedPos} for a rotation about the origin.
- **L311-L311** [Javadoc] → `StructureBoundingBox boundingBox(BlockPos at, Rotation rotation)`
  > The bounding box the template occupies when placed at {@code at} with {@code rotation}.
- **L322-L328** [Javadoc] → `List<PlacedJigsaw> jigsaws(BlockPos at, Rotation rotation, java.util.Random random, boolean sorted)`
  > The template's jigsaws placed at {@code at}, shuffled as 1.14 shuffles them.
  >
  > <p>What the shuffle starts from decides which jigsaw it lands on. 1.14 lists them as the structure file does;
  > {@code sorted} lists them as 1.18.2 does, whose {@code StructureTemplate.buildInfoList} sorts a template's
  > blocks by y, then x, then z, in template coordinates.
- **L356-L359** [Javadoc] → `static IBlockState resolve(String[] names, NBTTagCompound props)`
  > Turns a converted palette entry into a state: the first of its candidate blocks that exists,
  > with every property that block understands applied.

### `ModernVillagePiece`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModernVillagePiece.java`

- **L47-L47** [Javadoc] → `private static final int MAX_FOUNDATION`
  > How deep a foundation is filled before giving up, for a house on the edge of a cliff.
- **L55-L55** [Javadoc] → `private boolean modern`
  > Built from 1.18.2's templates (see ModernTemplate.get(String, boolean)). Saved only when set.
- **L58-L58** [Javadoc] → `/** @return the 1.14 pool this piece was drawn from, e.g.`
  > For loading from disk.
- **L59-L59** [Javadoc] → `String poolName()`
  > @return the 1.14 pool this piece was drawn from, e.g. {@code village/plains/streets}
- **L100-L100** [Javadoc] → `public boolean rigid()`
  > For a 1.18 terrain's beardifier (Backport Core's TerrainAdaptation): rigid pieces get a beard of their own.
- **L106-L106** [Javadoc] → `public int[] junctions()`
  > 1.14's jigsaw junctions are not kept by the assembler.
- **L267-L270** [Javadoc] → `private static final ThreadLocal<List<StructureBoundingBox>> RIGID_BOXES`
  > The rigid pieces' boxes of the structure whose pieces are being placed on this thread, set by its start
  > ({@link #placing}). See {@link #ground}.
- **L273-L273** [Javadoc] → `static List<StructureBoundingBox> rigidBoxes(List<StructureComponent> components)`
  > @return the rigid pieces' boxes among a structure's pieces, for {@link #placing}
- **L284-L288** [Javadoc] → `static void placing(List<StructureBoundingBox> boxes, Runnable place)`
  > Runs a structure start's placement with its rigid pieces' boxes known to {@link #ground}.
  >
  > @param boxes from {@link #rigidBoxes}
- **L299-L307** [Javadoc] → `static int ground(World world, int x, int z)`
  > Where a terrain-matching piece's column stands: {@link #surface}, looking past the structure's own rigid pieces.
  >
  > <p>1.14 and later drop a street onto {@code WORLD_SURFACE_WG}. While structures are placed, that heightmap still
  > holds the terrain as generated, so a street that the layout puts under a building (the jigsaw check only keeps
  > boxes apart, and a street's box sits below the building's) goes into the ground under it, out of sight. Read
  > from the chunk as it stands, the ground there is the building itself: a street under a well was laid over its
  > rim and its roof.
- **L322-L328** [Javadoc] → `static int surface(World world, int x, int z)`
  > 1.14's surface: one above the highest block that is solid or liquid, ignoring leaves and plants.
  >
  > <p>Not {@code World.getTopSolidOrLiquidBlock}: despite its name 1.12.2's version only stops at
  > blocks that block movement, so it looks straight through water to the sea floor. A street laid
  > with it runs along the bottom of a lake instead of becoming 1.14's plank bridge across it.
- **L333-L333** [Javadoc] → `private static int surface(World world, int x, int z, List<StructureBoundingBox> skip)`
  > {@link #surface}, not counting blocks inside {@code skip} (boxes over this column).
- **L357-L365** [Javadoc] → `private static void setWithoutSupportCheck(World world, BlockPos at, IBlockState state)`
  > Places a torch without 1.12.2's placement check.
  >
  > <p>{@code BlockTorch.onBlockAdded} drops a torch on the spot if the block it is fixed to is not
  > there yet. A building is placed one chunk at a time, so a torch on a wall that falls in the
  > neighbouring chunk always arrives first and always dropped - every lamp and wall torch on a
  > chunk edge came off as an item. 1.14's torches only check when a neighbour changes, which is
  > what writing straight into the chunk gives: the wall arrives later without disturbing it.
- **L392-L392** [Javadoc] → `private static void clearPlantsAbove(World world, BlockPos at)`
  > A path laid through long grass should not have grass standing on it.

### `ModernVillageStart`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/ModernVillageStart.java`

- **L27-L27** [Javadoc] → `private static final int DEPTH`
  > 1.14's {@code VillageConfig} size for every village type.
- **L30-L30** [Javadoc] → `private static final int REACH`
  > Half the side of the cube a village must fit inside.
- **L40-L40** [Javadoc] → `static Type of(Biome biome)`
  > 1.14 gives each village biome its own type. A modded biome is placed by what it is like.
- **L58-L61** [Javadoc] → `static Type ofOtg(String kind, @javax.annotation.Nullable Biome biome)`
  > The kind an Open Terrain Generator biome config names ({@code VillageType}), or null for
  > none. OTG has no snowy kind, so a snowy biome's wood or taiga village becomes 1.14's snowy.
- **L80-L80** [Javadoc] → `public ModernVillageStart()`
  > For loading from disk.
- **L89-L89** [Javadoc] → `public ModernVillageStart(World world, Random random, int chunkX, int chunkZ, TerrainHeights heights, Type type, int size, boolean modern)`
  > @param modern laid out as 1.18.2 lays one out, where the world generator rules 1.18.2's villages
- **L100-L104** [Javadoc] → `static Random largeFeatureRandom(long seed, int chunkX, int chunkZ)`
  > 1.14 and later's {@code setLargeFeatureSeed(seed, chunkX, chunkZ)}: the random a jigsaw structure is laid
  > out with. 1.12.2's MapGenBase seeds its random the same way, but MapGenStructure then draws one
  > {@code nextInt()} before the start is built, so that random is one step off.
- **L113-L113** [Javadoc] → `public void generateStructure(World world, Random random, net.minecraft.world.gen.structure.StructureBoundingBox box)`
  > Places the pieces in the chunk, with streets set onto the ground under the buildings (ModernVillagePiece.ground).
- **L119-L119** [Javadoc] → `public boolean isSizeableStructure()`
  > 1.14 keeps every village, however few pieces fitted; there is no 1.12.2-style size cull.
- **L125-L128** [Javadoc] → `public void writeToNBT(net.minecraft.nbt.NBTTagCompound tag)`
  > Saves 1.12.2's "Valid" flag too. Mods that read villages from the saved data look for it -
  > Antique Atlas treats a village without it as fake and erases what it drew there.
- **L137-L137** [Javadoc] → `private static final class Space`
  > Free space: a box with boxes cut out of it.
- **L146-L146** [Javadoc] → `boolean fits(StructureBoundingBox box)`
  > 1.14 tests the candidate shrunk by a quarter block, so touching faces do not count.
- **L170-L170** [Javadoc] → `private static final class Entry`
  > One piece waiting for its jigsaws to be filled.
- **L183-L183** [Javadoc] → `static final class Assembler`
  > 1.14's {@code JigsawManager.Assembler}, for any jigsaw structure: villages, and pillager outposts.
- **L190-L190** [Javadoc] → `private final int maxDepth`
  > How many jigsaws deep the structure grows: 6 for villages, 7 for outposts, as in 1.14.
- **L193-L198** [Javadoc] → `private final boolean modern`
  > Laid out as 1.18.2's {@code JigsawPlacement} does where it differs from this 1.14 port: a template's jigsaws
  > are listed in 1.18.2's order before each shuffle (see ModernTemplate.jigsaws), and pools are shuffled with
  > fastutil's shuffle (see ModernPools.Pool.shuffled). And the templates are 1.18.2's, where Mojang changed them
  > after 1.14 (see ModernTemplate.get(String, boolean)).
- **L337-L340** [Javadoc] → `private int headroom(List<ModernTemplate.PlacedJigsaw> jigsaws, StructureBoundingBox bare)`
  > 1.14 reserves room above a short piece for whatever its inward-facing jigsaws will bring -
  > the villager standing in a house, say - so that space is not handed to a neighbour first.

### `OutpostGenerator`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/OutpostGenerator.java`

- **L35-L35** [Javadoc] → `private static final int WEIGHT`
  > Low, so outposts are in place before anything decorates the chunk around them.
- **L77-L81** [Javadoc] → `private static final Biome.SpawnListEntry PILLAGERS`
  > The one entry, shared. The spawner asks for the list twice - once to choose, once to check
  > its choice is still allowed - and checks by identity, so a fresh entry each time would never
  > be allowed to spawn.
- **L109-L109** [Javadoc] → `private static Item installedCrossbow()`
  > @return the first crossbow in {@code raids.crossbows} that players can have, or null

### `OutpostStart`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/OutpostStart.java`

- **L13-L13** [Javadoc] → `private static final int DEPTH`
  > 1.14's {@code PillagerOutpostPieces}: depth 7.
- **L16-L16** [Javadoc] → `private static final int MARGIN`
  > 1.14's {@code MarginedStructureStart}: pillagers spawn up to twelve blocks outside the pieces.
- **L19-L19** [Javadoc] → `public OutpostStart()`
  > For loading from disk.
- **L27-L27** [Javadoc] → `public OutpostStart(Random random, int chunkX, int chunkZ, @Nullable TerrainHeights heights, boolean modern)`
  > @param modern laid out as 1.18.2 lays one out, where the world generator rules 1.18.2's outposts
- **L45-L45** [Javadoc] → `public void generateStructure(net.minecraft.world.World world, Random random, net.minecraft.world.gen.structure.StructureBoundingBox box)`
  > Places the pieces in the chunk, with features set onto the ground under the buildings (ModernVillagePiece.ground).

### `VillageFeatures`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/VillageFeatures.java`

- **L91-L91** [Javadoc] → `private static void pile(World world, Random random, BlockPos pos, Pile pile)`
  > 1.14's {@code BlockPileFeature}.
- **L122-L122** [Javadoc] → `private static void flowers(World world, Random random, BlockPos pos)`
  > 1.14's flower patch: up to 64 tries in a 15 by 7 by 15 area around the spot.
- **L139-L139** [Javadoc] → `private static void berries(World world, Random random, BlockPos pos)`
  > This mod's sweet berry bushes, or Future MC's when that copy is kept (see FoxContent).

### `VillageLocate`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/village/modern/VillageLocate.java`

- **L16-L16** [Javadoc] → `static final int VILLAGE_SALT`
  > 1.14's village grid salt ({@code VillageFeature}), which is 1.12.2's.
- **L23-L23** [Javadoc] → `public static String id(ModernVillageStart.Type type)`
  > @return today's id of a 1.14 village type
- **L66-L69** [Javadoc] → `static StructureLocate.Unavailable whyNoModernVillages(WorldServer world)`
  > Says why this world has no 1.14 villages to locate, so a player in a world with its own terrain generator
  > (Dregora's OTG, say) learns that is the reason rather than suspecting the mod.
- **L81-L84** [Javadoc] → `private static String ownerOf(Class<?> type, World world)`
  > @return the name of the mod a generator comes from, or for one of vanilla's own (a superflat world, say) the
  >         world type's name

### `Placement114`

`src/main/java/com/canoestudio/retrofuturevillageandpillage/worldgen/Placement114.java`

- **L12-L12** [Javadoc] → `public static void register()`
  > Pre-init.

### `IGuiHelper`

`src/main/java/mezz/jei/api/IGuiHelper.java`

- **L7-L7** [Javadoc] → `public interface IGuiHelper`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IJeiHelpers`

`src/main/java/mezz/jei/api/IJeiHelpers.java`

- **L5-L5** [Javadoc] → `public interface IJeiHelpers`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IJeiRuntime`

`src/main/java/mezz/jei/api/IJeiRuntime.java`

- **L3-L3** [Javadoc] → `public interface IJeiRuntime`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IModPlugin`

`src/main/java/mezz/jei/api/IModPlugin.java`

- **L3-L3** [Javadoc] → `public interface IModPlugin`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IModRegistry`

`src/main/java/mezz/jei/api/IModRegistry.java`

- **L5-L5** [Javadoc] → `public interface IModRegistry`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IRecipeRegistry`

`src/main/java/mezz/jei/api/IRecipeRegistry.java`

- **L3-L3** [Javadoc] → `public interface IRecipeRegistry`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `JEIPlugin`

`src/main/java/mezz/jei/api/JEIPlugin.java`

- **L8-L8** [Javadoc] → `public @interface JEIPlugin`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IDrawable`

`src/main/java/mezz/jei/api/gui/IDrawable.java`

- **L5-L5** [Javadoc] → `public interface IDrawable`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IDrawableStatic`

`src/main/java/mezz/jei/api/gui/IDrawableStatic.java`

- **L3-L3** [Javadoc] → `public interface IDrawableStatic extends IDrawable`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IGuiIngredientGroup`

`src/main/java/mezz/jei/api/gui/IGuiIngredientGroup.java`

- **L5-L5** [Javadoc] → `public interface IGuiIngredientGroup<T>`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IGuiItemStackGroup`

`src/main/java/mezz/jei/api/gui/IGuiItemStackGroup.java`

- **L5-L5** [Javadoc] → `public interface IGuiItemStackGroup extends IGuiIngredientGroup<ItemStack>`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IRecipeLayout`

`src/main/java/mezz/jei/api/gui/IRecipeLayout.java`

- **L3-L3** [Javadoc] → `public interface IRecipeLayout`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IIngredientBlacklist`

`src/main/java/mezz/jei/api/ingredients/IIngredientBlacklist.java`

- **L3-L3** [Javadoc] → `public interface IIngredientBlacklist`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IIngredients`

`src/main/java/mezz/jei/api/ingredients/IIngredients.java`

- **L7-L7** [Javadoc] → `public interface IIngredients`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `VanillaTypes`

`src/main/java/mezz/jei/api/ingredients/VanillaTypes.java`

- **L6-L6** [Javadoc] → `public final class VanillaTypes`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IIngredientType`

`src/main/java/mezz/jei/api/recipe/IIngredientType.java`

- **L3-L3** [Javadoc] → `public interface IIngredientType<T>`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IRecipeCategory`

`src/main/java/mezz/jei/api/recipe/IRecipeCategory.java`

- **L7-L7** [Javadoc] → `public interface IRecipeCategory<T extends IRecipeWrapper>`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IRecipeCategoryRegistration`

`src/main/java/mezz/jei/api/recipe/IRecipeCategoryRegistration.java`

- **L5-L5** [Javadoc] → `public interface IRecipeCategoryRegistration`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.

### `IRecipeWrapper`

`src/main/java/mezz/jei/api/recipe/IRecipeWrapper.java`

- **L5-L5** [Javadoc] → `public interface IRecipeWrapper`
  > Stand-in for JEI's own, compiled against and never shipped. See build.gradle.


## 维护约定

- 本文件汇总各 Java 类的类级 Javadoc，路径相对于模块根目录（`src/main/java/...`）。
- 新增或修改类的职责说明时，同步更新本文件；代码内只保留与实现直接相关的局部注释。
- 方法/字段 Javadoc、内部类型注释与块注释见上方「其它注释」；行内 // 注释保留在源码中。

