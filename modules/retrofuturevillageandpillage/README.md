# RetroFuture+ Village & Pillage

Theme: Minecraft 1.14 Village & Pillage.

The module owns the 1.14 content namespace, registration entry points, and
resource pack:

- blocks, items, entities, biomes, professions, and tile-entity registration;
- models, textures, sounds, language files, advancements, loot tables, trades,
  workstations, processor lists, and village/pillager-outpost structures;
- client model and renderer registration for 1.14 content.

Shared runtime code remains in `retrofuturecore`, while bytecode transforms and
other ASM hooks stay in the Core coremod. The module depends on Core and the
1.13 Aquatic module for shared modern-world content used by village templates.
