<p align="center">
  <img src="assets/logo.png" alt="TooltipEngine" width="96" />
</p>

<h1 align="center">TooltipEngine</h1>

<p align="center">
  Lightweight multi-loader tooltip library and official addon suite for NeoForge, Fabric, and Forge (1.21.1 – 26.4.1).<br />
  <a href="https://sasukelol21.github.io/TooltipEngine/">Website</a> ·
  <a href="https://modrinth.com/user/sasukelol21">Modrinth</a> ·
  <a href="https://github.com/sasukelol21/TooltipEngine/releases">Downloads</a> ·
  <strong>English</strong> · <a href="README.es.md">Español</a>
</p>

---

## Download

Compiled releases are available under [Releases](https://github.com/sasukelol21/TooltipEngine/releases) and on [Modrinth](https://modrinth.com/user/sasukelol21):

| Mod | Version | Loaders | Minecraft | Languages |
| :--- | :--- | :--- | :--- | :--- |
| <img src="assets/logo.png" width="24" valign="middle" /> **[TooltipEngine](common/)** | `1.1.0` | NeoForge / Fabric / Forge | `1.21.1`, `1.21.4`, `1.21.11`, `26.3`, `26.4`, `26.4.1` | `en`, `es`, `fr`, `de`, `pt` |
| <img src="assets/logo-dynamic-borders.png" width="24" valign="middle" /> **[Dynamic Borders](addons/dynamic-borders/)** | `1.0.0` | NeoForge / Fabric / Forge | `1.21.1`, `1.21.4`, `1.21.11`, `26.3`, `26.4`, `26.4.1` | Visual-only (100% vanilla text) |
| <img src="assets/logo-combat-compare.png" width="24" valign="middle" /> **[Armor & Combat Compare](addons/combat-compare/)** | `1.0.0` | NeoForge / Fabric / Forge | `1.21.1`, `1.21.4`, `1.21.11`, `26.3`, `26.4`, `26.4.1` | `en`, `es`, `fr`, `de`, `pt` |

All mods are **100% client-side** (compatible with vanilla servers). `1.21.x` builds require **Java 21+**; `26.3 – 26.4.1` builds require **Java 25+**.

## Modules & Official Addons

### TooltipEngine (`common/`, `neoforge/`, `fabric/`, `fabric26/`, `forge/`)
Core multi-loader library providing the developer API, RGB gradient parser, JSON override engine, and dynamic provider hooks.

- Expandable **`Shift`** (lore & stats) and **`Ctrl`** (item ID, max stack, exact durability) tooltip sections.
- True 24-bit RGB gradients (`<gradient:#HEX1:#HEX2>text</gradient>`), `<#RRGGBB>`, `<bold>`, `<italic>`, and `&` color codes.
- Custom `RarityStyle` presets, `BorderStyle` ARGB gradients, `TooltipBorderProvider`, and `DynamicTooltipProvider` hooks (including Fabric 1.21.1 Mixin border rendering).
- No-code modpack JSON overrides in `config/tooltipengine/` with live `/tooltipengine reload`.

### Dynamic Borders (`addons/dynamic-borders/`)
Purely visual tooltip border overhaul for **all vanilla & modded items**, keeping **100% vanilla item descriptions untouched**.

- Automatically styles every item frame using real potion colors (`POTION_CONTENTS`), dyed leather colors (`DYED_COLOR`), and spawn egg colors.
- Smart material & family palettes for Netherite, Diamond, Emerald, Gold, Iron, Copper, Amethyst, Redstone, Lapis, Sculk, Ender, Blaze/Magma, Prismarine, Ice, Honey, Slime, all 16 dyes/wools/glasses, Wood, Stone, and Food.
- Subtle arcane violet lower-edge glow on enchanted items and clean vanilla rarity fallbacks.
- See full documentation in [addons/dynamic-borders/README.md](addons/dynamic-borders/README.md).

### Armor & Combat Compare (`addons/combat-compare/`)
Automatic weapon, tool, and armor comparison against your currently equipped gear with live green/red deltas.

- Automatically matches hovered armor to your equipped helmet, chestplate, leggings, or boots, and weapons/tools to your main hand.
- Compares **Attack Damage** (including **Sharpness**), **Attack Speed**, **Armor**, **Armor Toughness**, and **Knockback Resistance** (`▲ +X` green / `▼ -X` red).
- Hold **`Shift`** to also compare remaining **Durability** and view equal stats.
- Works with vanilla and modded gear in **5 built-in languages** (`en_us`, `es_es`, `fr_fr`, `de_de`, `pt_br`).
- See full documentation in [addons/combat-compare/README.md](addons/combat-compare/README.md).

## Screenshots

<p align="center">
  <img src="assets/screenshots/arcane-sword.jpg" alt="Arcane Border &amp; Gradient Tooltip" width="48%" />
  &nbsp;
  <img src="assets/screenshots/mythic-totem.jpg" alt="Mythic Border &amp; Gradient Tooltip" width="48%" />
</p>

<p align="center">
  <img src="assets/screenshots/legendary-star.jpg" alt="Legendary Border &amp; Gradient Tooltip" width="48%" />
  &nbsp;
  <img src="assets/screenshots/ctrl-inspector.jpg" alt="CTRL Technical Inspector" width="48%" />
</p>

## Developer API

```java
// 1. Static item tooltip builder
TooltipEngine.builder(Items.DIAMOND_SWORD)
        .rarity(RarityStyle.ARCANE)
        .summaryLocalized("en_us", "<gradient:#00F2FE:#8E2DE2>Crystalline blade.</gradient>")
        .summaryLocalized("es_es", "<gradient:#00F2FE:#8E2DE2>Hoja cristalina.</gradient>")
        .onShiftLocalized("en_us", "&7Deals extra arcane damage.")
        .stat("Rarity", "Arcane", "#00F2FE")
        .register();

// 2. Dynamic border provider (v1.1.0+)
TooltipEngine.registerBorderProvider(stack ->
        BorderStyle.of(0xFF55FFFF, 0xFF0088CC, 0xF008141A));

// 3. Dynamic tooltip provider (v1.1.0+)
TooltipEngine.registerDynamicProvider((stack, lines, shiftDown, ctrlDown) -> {
    // Append live stats or comparisons to any item
});
```

## Repository layout

```text
TooltipEngine/
├── common/                    # Core API, gradient parser, JSON loader & 5 languages
├── neoforge/                  # NeoForge (1.21.1 - 26.4.1) entrypoint
├── fabric/                    # Fabric (1.21.1 - 1.21.4) entrypoint + border Mixin
├── fabric26/                  # Fabric Loom 1.20.2 build for Minecraft 26.3 / 26.4 / 26.4.1
├── forge/                     # Forge (1.21.1 - 1.21.4) entrypoint
├── addons/
│   ├── dynamic-borders/       # TooltipEngine: Dynamic Borders (v1.0.0)
│   └── combat-compare/        # TooltipEngine: Armor & Combat Compare (v1.0.0)
├── testmod-neoforge/          # Companion demo mod verifying the Java API
└── assets/                    # TOE, DB, ACC logos and screenshots
```

## Credits and license

Created by **[sasukelol21](https://modrinth.com/user/sasukelol21)**.

Distributed under the **MIT License** (see [LICENSE](LICENSE)).
