# Farmers Future Delight Migration Status

## Source record

- Project: Farmer's Future Delight
- Source version: 1.6.0 (`源码/Farmers-Future-Delight-main/build.gradle`)
- Source Minecraft/Forge: 1.12.2 / 14.23.5.2859, using snapshot mappings
  `20171003-1.12`
- Author: xy177 (`src/main/resources/mcmod.info`)
- Source path: `源码/Farmers-Future-Delight-main`
- Upstream URL: not supplied; the source metadata has an empty URL and no
  project README was present
- Migration date: 2026-11-23
- Source type: native 1.12.2 mod containing backported content from multiple
  later Minecraft releases; it is not a 26.x-to-1.20.1 backport chain
- Scope rule: source is treated as the project author's work; no license review
  was performed

## Workspace baseline

`settings.gradle` discovers `retrofuturecore` and 17 theme modules.
`retrofutureupdateaquatic` now owns the 1.13 Update Aquatic runtime, with 100
Java files and 768 resource files. Core retains the CoreMod entry, bootstrap
tweakers, ASM transformers, shared fluid system, and registry-ID bridges, with
741 Java files and 5,588 resource files. The other theme directories remain
scaffolds without migrated gameplay registrations.
`retrofuturemccore` is absent and remains retired. Root `README.md`
distinguishes these scaffolds from the implemented core content.

The source contains 823 Java files and 6,326 resource files. The original
project has one `@Mod` entry, `FarmerFutureDelight`, with mod ID
`farmers_future_delight`. Its entry point initializes registrations, network,
world generation, API state, compatibility hooks, and server commands across
all content families. Moving classes into several new mod IDs without a
registration and save migration design would change registry ownership.

## Preliminary module matrix

This is a first-pass package/symbol inventory, not a completed per-file
classification. Files with cross-theme imports need registration and call-graph
review before they move.

| Source group | New content / source Minecraft target / final target | Proposed module | Wiki theme | ASM | Direct dependencies and risks |
|---|---|---|---|---|---|
| `core/**`, `bootstrap/**` | Multiple post-1.12 features / 1.12.2 / 1.12.2 | `retrofuturecore` after hook decoupling | shared CoreMod infrastructure | Yes | Hooks directly import gameplay, registration, worldgen, and client code |
| `api/**` | Cross-feature API / 1.12.2 / 1.12.2 | `shared-review`, then minimum interfaces in Core or owning themes | shared-review | No | APIs reference fluid storage and biome systems; public API ownership needs call-graph review |
| `common/world/nether/**`, Nether feature/registry classes | 1.16 Nether Update / 1.12.2 / 1.12.2 | `retrofuturenetherupdate` | Nether Update | Some hooks in Core | World generation and global gameplay hooks; legacy registry IDs need an alias plan |
| ocean, waterlogged, drowned, trident, coral, aquatic registries/resources | 1.13 Update Aquatic / 1.12.2 / 1.12.2 | `retrofutureupdateaquatic` (initial split complete) | Update Aquatic | ASM and shared fluid hooks remain in Core | Theme owns content registration and resources; Core accesses theme content through registry-ID bridges |
| village, raid, workstation, bamboo/scaffolding and pillager classes/resources | 1.14 Village & Pillage / 1.12.2 / 1.12.2 | `retrofuturevillageandpillage` | Village & Pillage | Some hooks in Core | Raid and workstation APIs cross content and command systems |
| bee, hive, honey and pollination classes/resources | 1.15 Buzzy Bees / 1.12.2 / 1.12.2 | `retrofuturebuzzybees` | Buzzy Bees | Hooks to confirm | Registry and resource ownership must be traced |
| copper, amethyst, deepslate, caves, height and modern terrain classes/resources | 1.17/1.18 Caves & Cliffs / 1.12.2 / 1.12.2 | `retrofuturelushcave` | Lush Caves and related Caves & Cliffs content | Yes | Height transformer is large and hooks optional mods and multiple feature families |
| mangrove, mud, frog, sculk, Warden and ancient-city classes/resources | 1.19 The Wild Update / 1.12.2 / 1.12.2 | `retrofuturethewildupdate` | The Wild Update | Hooks to confirm | Shared entity and worldgen registrations need review |
| cherry, archaeology, sniffer, bamboo wood and hanging-sign classes/resources | 1.20 Trails & Tales / 1.12.2 / 1.12.2 | `retrofuturetrailsandtales` | Trails & Tales | Hooks to confirm | Shared modern-world data and recipes need review |
| trial chamber, breeze, crafter, armadillo and mace classes/resources | 1.21 Tricky Trials / 1.12.2 / 1.12.2 | `retrofuturetrickytrials` | Tricky Trials | Hooks to confirm | Later-version names also occur; exact feature origin needs review |
| `assets/farmers_future_delight/worldgen/26_3/**` | 26.3 Wilderness Bound data / 1.12.2 / 1.12.2 | `retrofuturewildernessbound` candidate; not created | Wilderness Bound | No ASM identified in these resources | 247 source resources found; resource schema, loaders, functionality, and compatibility have not been audited |
| shared registration, config, network, proxy, command, and common systems | Mixed / 1.12.2 / 1.12.2 | `shared-review` | shared-review | Some Core hooks | One original mod entry ties these systems together; splitting may affect saved data and compatibility |

## CoreMod call graph and startup

The Farmers standalone `build.gradle` declares:

- CoreMod: `xy177.farmersfuturedelight.core.FFDLoadingPlugin`
- Early tweaker: `xy177.farmersfuturedelight.bootstrap.FFDEarlyTweaker`
- Late tweaker: `xy177.farmersfuturedelight.bootstrap.FFDLateTweaker`
- Tweaker order: `-10000`; CoreMod sorting index: `1001`
- Normal transformer order: `FFDSoulFireTransformer`, `FFDHeightTransformer`,
  `FFDRabbitJumpTransformer`, `FFDCreativeInventoryTransformer`,
  `FFDMenuTransformer`, `FFDFunctionPermissionTransformer`,
  `FFDCommandPermissionTransformer`, `FFDVanillaAdvancementTransformer`
- When `ffd.cleanMixActive` is true, the plugin omits `FFDHeightTransformer`
- `FFDHeightTransformer` delegates to `FFDTreeGenerationTransformer`,
  `FFDNuclearHeightTransformer`, `FFDNetherUpdateTransformer`,
  `FFDAgeLockTransformer`, and `FFDOcelotSoundTransformer`; these helpers are
  not all registered as top-level LaunchWrapper transformers
- Additional transformer classes include `FFDAlfheimCompatTransformer` and
  `FFDHorseSoundTransformer`; activation and call sites need individual review
- Direct Hook dependencies include configuration, block/item/sound registries,
  advancements, custom entities, waterlogged storage, worldgen hooks, and
  client render/model classes

The current RetroFuture Core has one configured `IFMLLoadingPlugin`, the
`RetrofutureCore` `@Mod` entry, the early and late bootstrap tweakers, and all
Farmers transformer and hook implementations. The CoreMod manifest points to
`com.canoestudio.retrofuturecore.core.RFCLoadingPlugin`. Compilation and jar
content checks pass; runtime target-hit/miss validation is not claimed.

## Migration and compatibility status

| Surface | Source state | Migration state |
|---|---|---|
| Mod ID | `farmers_future_delight` | General runtime migrated under `retrofuturecore`; 1.13 content under `retrofutureupdateaquatic` |
| Registry/entity IDs | Registered under the original ID | Theme IDs migrated; legacy `farmers_future_delight` and `retrofuturecore` mappings remap to the new theme IDs |
| Resource namespace | `assets/farmers_future_delight` and related data | Core and Update Aquatic resource trees split under their respective namespaces |
| Config path and keys | `FFDConfig` and feature-specific configuration | Not yet enumerated |
| NBT/saved data | World, entity, chunk, fluid, raid, and feature systems | Not yet enumerated |
| Network channel/messages | `FFDNetwork` | Not yet enumerated |
| Optional dependencies | JEI, CraftTweaker, Fluidlogged API compatibility | JEI and CraftTweaker compile dependencies added; absent-mod runtime paths need validation |
| Duplicate registrations | One source entry initializes broad registries | Update Aquatic registrations removed from Core; remaining theme splits and duplicate-registration validation remain pending |

Update Aquatic blocks, items, biomes, and entities include Forge
`MissingMappings` remapping from the original `farmers_future_delight` and
early `retrofuturecore` IDs. NBT payload migration and the full old-save feature
set are not implemented.

## Not present / pending

Update Aquatic is the first completed theme split. The remaining theme
scaffolds have no gameplay implementation yet. Core still contains shared
systems and the 247 resources under `worldgen/26_3`. Feature origins,
source-file-to-theme ownership for the remaining themes, duplicate
registrations, old-world compatibility, and optional-mod runtime paths still
require validation.

## Verification

- `gradlew listMods --no-daemon`: passed; discovers Core and all 17 theme
  scaffolds.
- `:retrofuturecore:compileJava`: passed without any Update Aquatic content
  classes on its compile classpath.
- `:retrofutureupdateaquatic:compileJava`: passed with a one-way dependency on
  Core.
- `:retrofuturecore:build :retrofutureupdateaquatic:build :all:jar`: passed,
  including resource processing, reobfuscated module jars, and the aggregate
  jar.
- `:retrofutureupdateaquatic:runClient`: loaded all seven mods, entered an
  integrated-server test world, and reported no Update Aquatic registration,
  model, texture, sound, advancement, or loot-table errors.
- Aggregate jar inspection: no duplicate ZIP entries; CoreMod, bootstrap, and
  ASM classes occur only once and remain in Core; Update Aquatic content occurs
  only in the theme module.
- Dedicated-server startup, old-save migration, and transformer hit/miss
  instrumentation were not run.
