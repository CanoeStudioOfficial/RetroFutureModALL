# Changelog

## [1.0.0] - 2026-11-27

### Added
- Migrated Minecraft 1.13 Update Aquatic blocks, items, entities, potions,
  biomes, structures, world generation, client rendering, sounds, loot,
  language files, and textures into the theme module.
- Kept CoreMod bootstrap, ASM transformers, and shared fluid infrastructure in
  `retrofuturecore`.
- Added registry-ID bridges so Core can provide shared hooks without linking
  against theme content classes.

### Fixed
- Moved Update Aquatic sound assets, entity loot-table registration, advancement
  data, and translations under the theme namespace.
- Completed the 1.13 language set across all 11 bundled languages, including
  cod, fish buckets, pufferfish and turtle-egg subtitles, buried-treasure maps,
  and the Update Aquatic creative tab.
- Added the theme resource-pack metadata so Forge exposes the Update Aquatic
  language domain in development and release jars.
- Corrected registry namespaces for stairs, slabs, walls, stone decor, models,
  waterlogged state mappers, and client particles.
- Verified client startup and integrated-world loading without Update Aquatic
  registration, resource, advancement, or loot-table errors.
