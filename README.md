# ASISTANT.jar — Minecraft 1.12.2

A Forge horror and exploration mod for Minecraft Java Edition 1.12.2 (Forge 14.23.5.2860).

## Implemented in this build
- In-game guidebook automatically given when a player joins.
- Three-night progression: night events become more frequent and boss appearances can begin after the second day.
- 20 hostile creature variants and 20 helpful angel variants, each with its own spawn egg.
- Angels periodically heal nearby players.
- Two boss variants with increased health, a second phase at half health, key drops and victory messages.
- Two boss reward chests; each requires its matching boss key and grants a different reward.
- Randomly generated abandoned huts, watchtowers and supply outposts with helpful supplies.
- Turkish and English item names.
- GitHub Actions workflow builds a JAR artifact.

## Build
Target: Java 8, Forge 1.12.2-14.23.5.2860, ForgeGradle 2.3.
The GitHub Actions workflow builds the ASISTANT JAR in build/libs and uploads it as ASISTANT-1.12.2.

## Notes
The creature variants currently share a common base model and AI framework; their names, stats and friendly/hostile roles vary. The separate boss arena dimension, portal return system, unique animated models and individualized creature sound sets are not part of this build yet.
