# RetroFutureCore

`retrofuturecore` is the sole CoreMod module. It owns the CoreMod manifest and
will own neutral interfaces used by topic modules. It must not depend on a
topic module.

The loading plugin is currently a valid launch entry with no registered
transformers. Farmers Future Delight's transformers and hooks are not yet
migrated; their dependency graph includes topic gameplay and client classes,
so the source core package cannot be moved here as a directory-only change.

## Source record

- Source project: Farmer's Future Delight 1.6.0
- Source Minecraft target: 1.12.2
- Author: xy177 (from source `mcmod.info`)
- Source directory: `源码/Farmers-Future-Delight-main`
- Upstream URL: not supplied by the source build or metadata
- Migration date: 2026-11-23
- Migrated files: none yet; this module contains the RetroFuture CoreMod entry
- Original CoreMod entry: `xy177.farmersfuturedelight.core.FFDLoadingPlugin`
- Original tweakers: `xy177.farmersfuturedelight.bootstrap.FFDEarlyTweaker`,
  `xy177.farmersfuturedelight.bootstrap.FFDLateTweaker`
