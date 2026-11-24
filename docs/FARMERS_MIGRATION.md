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

`settings.gradle` discovers `retrofuturecore` and 17 theme module scaffolds.
The theme directories contain build metadata and documentation but no migrated
gameplay classes or registrations. `retrofuturemccore` is absent and remains
retired. Root `README.md` now distinguishes these scaffolds from implemented
theme content.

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
| ocean, waterlogged, drowned, trident, coral, aquatic registries/resources | 1.13 Update Aquatic / 1.12.2 / 1.12.2 | `retrofutureupdateaquatic` | Update Aquatic | Some hooks in Core | Fluidlogged API compatibility and shared water mechanics |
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

The current RetroFuture Core has one configured `IFMLLoadingPlugin`, an `@Mod`
entry, and an empty transformer list. No Farmers transformer or Hook has been
copied. Target-hit/miss and launch-order validation are not claimed.

## Migration and compatibility status

| Surface | Source state | Migration state |
|---|---|---|
| Mod ID | `farmers_future_delight` | Retained in source only; no destination theme module yet |
| Registry/entity IDs | Registered under the original ID | Not migrated; no namespace rewrite has occurred |
| Resource namespace | `assets/farmers_future_delight` and related data | Not migrated |
| Config path and keys | `FFDConfig` and feature-specific configuration | Not yet enumerated |
| NBT/saved data | World, entity, chunk, fluid, raid, and feature systems | Not yet enumerated |
| Network channel/messages | `FFDNetwork` | Not yet enumerated |
| Optional dependencies | JEI, CraftTweaker, Fluidlogged API compatibility | Module dependencies and absent-mod paths need audit |
| Duplicate registrations | One source entry initializes broad registries | No destination registrations exist to compare |

No old-world migration or missing-mapping handler has been implemented. New
theme module IDs cannot safely own old registry IDs until a transfer table and
Forge missing-mapping behavior are designed.

## Not present / pending

Theme scaffolds exist for every listed version, but no theme module has
implemented gameplay yet. Farmers does include 247 resources under
`worldgen/26_3`; they are a Wilderness Bound candidate and are not classified
as absent. Their loader and schema must be audited before migration. Exact
feature origins, source-file-to-module mappings, duplicate registrations,
resource references, and compatibility behavior remain to be audited before
moving the 823 Java and 6,326 resource files. The table above is a preliminary
group map, not a claim of completed file-level classification.

## Verification

- `gradlew listMods --no-daemon`: passed; discovers Core and all 17 theme
  scaffolds.
- `:retrofuturecore:build --no-daemon --stacktrace`: passed before theme
  scaffolds were added.
- `buildAllMods --no-daemon --stacktrace`: interrupted during the RFG setup for
  the theme projects. Several projects completed, but the full task did not.
- `buildAllInOne --no-daemon --stacktrace`: not rerun after adding theme
  scaffolds. The earlier one-Core aggregate check predates these additions.
- Client/server startup, Forge registration scan, old-save migration, and
  transformer hit/miss checks: not run.
