<p align="center">
  <img src="../../assets/logo-dynamic-borders.png" alt="TooltipEngine: Dynamic Borders" width="128" />
</p>

<h1 align="center">TooltipEngine: Dynamic Borders</h1>

<p align="center">
  Purely visual tooltip border overhaul for <strong>all vanilla &amp; modded items</strong>, powered by <a href="../../">TooltipEngine</a>.<br />
  <a href="https://modrinth.com/user/sasukelol21">Modrinth</a> ·
  <a href="https://github.com/sasukelol21/TooltipEngine/releases">Downloads</a> ·
  <a href="../../README.md">Back to TooltipEngine</a>
</p>

---

## Overview

**TooltipEngine: Dynamic Borders** (`tooltipengine_borders`) automatically colors the tooltip border and subtle background tint of **every item in the game** based on what the item actually is — while keeping **100% of vanilla item descriptions untouched** (zero extra lore lines added).

## Features

- **100% Vanilla Descriptions Preserved:** Only changes the tooltip frame and background gradient; never injects extra text or clutters your tooltips.
- **Potions & Tipped Arrows:** Reads the real potion color (`POTION_CONTENTS`) and builds a matching gradient frame.
- **Dyed Armor & Leather Gear:** Matches the exact dye color (`DYED_COLOR`) applied to leather or wolf armor.
- **Spawn Eggs:** Uses the mob's real primary and secondary egg colors on supported versions.
- **Smart Material & Family Detection (Vanilla + Modded):** Automatically detects Netherite, Diamond, Emerald, Gold, Iron, Copper (normal & oxidized), Amethyst, Redstone, Lapis, Sculk, Ender, Blaze/Magma, Prismarine, Quartz, Ice/Snow, Honey, Slime/Nature, Cherry, all 16 dye/wool/glass colors, Wood, Stone, and Food items.
- **Enchantment Accent:** Enchanted items receive a subtle arcane violet gradient blend on the lower edge so they stand out immediately.
- **Rarity Fallback:** Automatically styles `EPIC`, `RARE`, `UNCOMMON`, and `COMMON` items.

## Requirements & Compatibility

- **Required Dependency:** [TooltipEngine `1.1.0+`](https://github.com/sasukelol21/TooltipEngine/releases)
- **Side:** Client-side only (works on vanilla servers)
- **Supported Versions:**
  - `1.21.1` — NeoForge, Fabric, Forge (Java 21)
  - `26.3`, `26.4`, `26.4.1` — NeoForge, Fabric (Java 25)

## Installation

1. Install **TooltipEngine `1.1.0+`** in your `mods/` folder.
2. Drop `TooltipEngine-DynamicBorders-1.0.0+<mc>-<loader>.jar` into your `mods/` folder.
3. Launch Minecraft — every item tooltip frame updates automatically with zero configuration.

---
*Created by **[sasukelol21](https://modrinth.com/user/sasukelol21)** · MIT License*
