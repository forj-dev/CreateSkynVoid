# Create: Sky and Void

> Mount your encased fans at the edge of the world and let the air current cross the build limits — blocks condense above the sky and corrode beneath the void.

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62B47A)
![NeoForge](https://img.shields.io/badge/NeoForge-21.1.267%2B-orange)
![Create](https://img.shields.io/badge/Create-6.0.10-yellow)
![JEI](https://img.shields.io/badge/JEI-19.27%2B-blue)

---

## Introduction

**Create: Sky and Void** is an addon for Create. It adds two cross-dimensional processing methods to the encased fan:

* **Sky Transformation** — air currents pass **beyond the world's build limit**;
* **Void Transformation** — air currents pass **below the world's build floor**.

Items carried by the air current are transformed in the part of the airflow that lies outside the world: the sky side favors meteoric condensation and oxidation, while the void side favors high-pressure compaction and corrosive reduction. The same input yields different results in different dimensions; the Nether and the End each have their own recipe tables.

The mod also adds a **Bedrock Breaker**, making bedrock a mineable material for the first time — it is the key to the late-game transformation zones at the bottom of the Overworld and at the top and bottom of the Nether.

---

## Contents

| Type | Name | ID |
|---|---|---|
| Block | Bedrock Breaker | `createskynvoid:bedrock_breaker` |
| Item | Bedrock Fragment | `createskynvoid:bedrock_fragment` |
| Item | Void Seed | `createskynvoid:void_seed` |

---

## Core Mechanics

### Air Currents Beyond the World

Point an encased fan at the top or the bottom of the world and let the current blow in from beyond the build height. That section of the airflow is the sky/void current.

Sky currents will reset the air ticks of living entities, while void currents will apply void damage.

Default thresholds (can be pushed out by 0–64 blocks in the config):

| Dimension | Sky Transformation | Void Transformation |
|---|---|---|
| Overworld | Y ≥ 320 | Y < -64 |
| Nether | Y ≥ 256 | Y < 0 |
| End | Y ≥ 256 | Y < 0 |

![Sky transformation: an encased-fan rig sailing above the clouds](docs/images/sky.jpg)

![Void transformation: a fan machine tunnelling beneath the world](docs/images/void.jpg)

*(Using Complementary Shaders - Unbound; the tilted blocks in the image are Sable's physics structures.)*

### Bedrock Breaker

* An upgraded mechanical drill; it can be mounted on contraptions and placed in a line;
* Requires **≥ 128 RPM** (configurable);
* Only breaks blocks in the `createskynvoid:bedrock_breakable` tag (bedrock only by default), which can be extended with a data pack;
* About 45 seconds per block at 256 RPM and about 90 seconds at 128 RPM (configurable), with 10 cracking stages;
* Each bedrock has a 60% chance to drop 1 Bedrock Fragment, plus another 15% chance to drop a second one (configurable).

> 9 Bedrock Fragments can be crafted back into 1 Bedrock at a crafting table: it is meant for relocation and reuse, not for an infinite bedrock loop.

![Bedrock Breaker mining through bedrock](docs/images/bedrock.jpg)

---

## Recipes

### Sky Transformation (`createskynvoid:sky_processing`)

| Dimension | Input          | Output (chance) |
|---|----------------|---|
| Overworld | Gravel         | Copper Nugget 12.5% · Flint 10% |
| Overworld | Sand           | Zinc Nugget 12.5% · Clay Ball 10% |
| Overworld | Glowstone Dust | Redstone 40% · Lapis Lazuli 5% |
| Overworld | Granite        | Veridium 100% |
| Overworld | Andesite       | Asurine 100% |
| Overworld | Clay Block     | Limestone 90% · Calcite 10% |
| Nether | Netherrack     | Glowstone Dust 25% · Quartz 10% |
| Nether | Quartz         | Redstone 25% · Glowstone Dust 10% |
| Nether | Blackstone     | Ochrum 100% |
| Nether | Soul Soil      | Magma Block 100% |
| End | Amethyst Block | Budding Amethyst 2% · Calcite 25% |
| End | Chorus Fruit   | Shulker Shell 1% · Popped Chorus Fruit 15% |

### Void Transformation (`createskynvoid:void_processing`)

| Dimension | Input | Output (chance) |
|---|---|---|
| Overworld | Cobblestone | Cobbled Deepslate 100% |
| Overworld | Cobbled Deepslate | Tuff 100% |
| Overworld | Bone Block | Calcite 100% · Bone Meal 15% |
| Overworld | Coal Block | Diamond 2% · Coal 20% |
| Overworld | Nautilus Shell | Heart of the Sea 1% · Prismarine Shard 20% |
| Overworld | Moss Block | Sculk 60% · Sculk Catalyst 3% |
| Overworld | Amethyst Shard | Echo Shard 10% |
| Overworld | Void Seed | Diamond 30% · Bedrock Fragment 5% · Void Seed 5% |
| Nether | Stone | Netherrack 100% |
| Nether | Netherrack | Crimsite 80% · Soul Sand 15% |
| Nether | Magma Block | Blackstone 100% |
| Nether | Blackstone | Ancient Debris 0.5% · Gold Nugget 10% |
| Nether | Void Seed | Ancient Debris 20% · Bedrock Fragment 5% · Void Seed 2.5% |
| End | Cobblestone | End Stone 100% |
| End | Void Seed | End Crystal 40% · Ender Pearl 10% · Elytra 0.02% · Void Seed 2% |

### Crafting & Mixing

| Method | Input | Output |
|---|---|---|
| Crafting 3×3 | 9 × Bedrock Fragment | 1 × Bedrock |
| Crafting 3×3 | 8 × Void Seed + 1 × Golden Apple (center) | 1 × Enchanted Golden Apple |
| Heated Mixing | 1 × Amethyst Shard + 1 × Bedrock Fragment | 1 × Void Seed |

### Bedrock Breaker (5×5 Mechanical Crafting)

```
O B O B O
B P D P B
O D M D O
B P D P B
O B O B O
```

`O` Obsidian · `B` Brass Casing · `P` Precision Mechanism · `D` Diamond · `M` Mechanical Drill

### Appendix: Expected Yield of Bedrock Recipes

| Target | Expected Cost | Single Breaker @256 RPM |
|---|---|---|
| 1 Diamond (Overworld Void Seed) | ≈3.2 fragments + 3.3 amethyst shards | **≈3.2 minutes** |
| 1 Ancient Debris (Nether Void Seed) | ≈5 fragments | ≈5 minutes |
| 1 Elytra (End Void Seed) | **≈4,900 void seeds** | **≈80 hours** |
| 1 Block of Bedrock (crafted from 9 fragments) | the mining yield of 12 blocks of bedrock | ≈9 minutes |

---

## JEI Support

With JEI installed you get two separate pages:

* **Sky Transformation**: banner at the top, fan in the middle, input → arrow → outputs at the bottom;
* **Void Transformation**: mirrored vertically, banner at the bottom.

Dimension icons are shown in the middle-left of the page; hover them to see the dimension name and the exact Y threshold; hover the banner or the fan for the airflow hint.

![Sky Transformation JEI page](docs/images/jei_sky.png)

![Void Transformation JEI page](docs/images/jei_void.png)

---

## Configuration

`config/createskynvoid-common.toml`

| Key | Default | Range | Description |
|---|---|---|---|
| `skyProcessExcessDistance` | 0 | 0–64 | Extra blocks the sky transformation zone extends above the build limit |
| `voidProcessExcessDistance` | 0 | 0–64 | Extra blocks the void transformation zone extends below the build floor |
| `bedrockBreakerMinSpeed` | 128 | 1–256 | Minimum RPM for the Bedrock Breaker to make progress |
| `bedrockBreakerBaseTicks` | 900 | 20–24000 | Ticks to break one bedrock at 256 RPM |
| `fragmentDropChance1` | 0.6 | 0–1 | Chance to drop the first Bedrock Fragment |
| `fragmentDropChance2` | 0.15 | 0–1 | Chance to drop an additional Bedrock Fragment |

---

## Installation

1. Minecraft **1.21.1** + NeoForge **21.1.267+**;
2. Create **6.0.10** (6.0.x);
3. Optional: JEI **19.27+** (for viewing recipes);
4. Drop `createskynvoid-1.0.0.jar` into `mods/`.

## Building from Source

Java 21 is required:

```bash
./gradlew build
```

The output is `build/libs/createskynvoid-1.0.0.jar`.

---

### For Modpack Authors

Code is licensed under MIT; textures and text under CC BY 4.0.
You may freely include, modify, redistribute and use commercially,
as long as copyright and license notices are retained. No prior permission needed.

This mod makes the following vanilla non-renewable resources renewable. If you do not want this in your pack, simply delete the corresponding datapack recipes (no code changes required):

| Content to Disable | Recipe ID(s) to Override/Delete |
| --- | --- |
| Renewable Netherite | `createskynvoid:void/nether_void_seed`<br>`createskynvoid:void/nether_blackstone` |
| Renewable Diamonds | `createskynvoid:void/overworld_void_seed`<br>`createskynvoid:void/overworld_coal_block` |
| Renewable Elytra | `createskynvoid:void/end_void_seed` |
| Renewable Budding Amethyst | `createskynvoid:sky/end_amethyst` |
| Craftable Enchanted Golden Apple | `createskynvoid:crafting/enchanted_golden_apple` |

Additionally, if you want to tighten **early-game copper/zinc output**, change `skyProcessExcessDistance` from `0` to `8`–`16`: the airflow must extend farther to cross the boundary, so low-speed fans naturally stop working. This is a config-only change.

---

## Compatibility & Notes

* Air currents also work on **Sable**'s physics structures.
* Uses a Mixin on Create's `AirCurrent#getFlowLimit` to let air currents extend beyond the build height; may conflict with other mods that modify airflow logic.
* All recipes are data-pack recipes and can be overridden or added to with a data pack; the `createskynvoid:bedrock_breakable` block tag can also be extended.
* Custom dimensions use their own build height to calculate the thresholds.
