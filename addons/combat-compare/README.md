<p align="center">
  <img src="../../assets/logo-combat-compare.png" alt="TooltipEngine: Armor &amp; Combat Compare" width="128" />
</p>

<h1 align="center">TooltipEngine: Armor &amp; Combat Compare</h1>

<p align="center">
  Automatic live weapon, tool, and armor stat comparison against your currently equipped gear, powered by <a href="../../">TooltipEngine</a>.<br />
  <a href="https://modrinth.com/user/sasukelol21">Modrinth</a> ·
  <a href="https://github.com/sasukelol21/TooltipEngine/releases">Downloads</a> ·
  <a href="../../README.md">Back to TooltipEngine</a>
</p>

---

## Overview

**TooltipEngine: Armor & Combat Compare** (`tooltipengine_compare`) automatically compares any weapon, tool, or armor piece you hover over against the item you currently have equipped in the matching slot, displaying instant green/red stat deltas right inside the tooltip.

## Features

- **Automatic Slot Matching:** Compares armor pieces against your equipped helmet, chestplate, leggings, or boots, and compares weapons/tools against your main-hand item.
- **Clear Visual Deltas:** Shows upgrades in **green (`▲ +X`)** and downgrades in **red (`▼ -X`)** without cluttering identical items.
- **Full Combat & Defense Stats:** Compares **Attack Damage** (including **Sharpness** enchantment bonuses), **Attack Speed**, **Armor**, **Armor Toughness**, and **Knockback Resistance**.
- **Shift-Expanded Comparison:** Hold **`Shift`** to also inspect **Durability** differences and equal (`= 0`) stats.
- **Vanilla & Modded Compatible:** Reads live item attribute modifiers (`ATTRIBUTE_MODIFIERS` / `EQUIPPABLE`), working automatically with modded weapons and armor.
- **5 Built-In Languages:** `en_us`, `es_es`, `fr_fr`, `de_de`, `pt_br`.

## Requirements & Compatibility

- **Required Dependency:** [TooltipEngine `1.1.0+`](https://github.com/sasukelol21/TooltipEngine/releases)
- **Side:** Client-side only (works on vanilla servers)
- **Supported Versions:**
  - `1.21.1` — NeoForge, Fabric, Forge (Java 21)
  - `26.3`, `26.4`, `26.4.1` — NeoForge, Fabric (Java 25)

## Installation

1. Install **TooltipEngine `1.1.0+`** in your `mods/` folder.
2. Drop `TooltipEngine-CombatCompare-1.0.0+<mc>-<loader>.jar` into your `mods/` folder.
3. Launch Minecraft — equip any weapon or armor piece and hover over another item to see live stat deltas.

---
*Created by **[sasukelol21](https://modrinth.com/user/sasukelol21)** · MIT License*
