<p align="center">
  <img src="assets/logo.png" alt="TooltipEngine" width="160" />
</p>

<h1 align="center">TooltipEngine</h1>

<p align="center">
  Lightweight multi-loader library for dynamic Shift/Ctrl tooltips, RGB gradients, custom borders, live providers, and multi-language JSON overrides (<code>1.21.1 – 26.4.1</code>).<br />
  <a href="https://modrinth.com/user/sasukelol21">Modrinth</a> ·
  <a href="https://github.com/sasukelol21/TooltipEngine/releases">Downloads</a> ·
  <strong>English</strong> · <a href="README.es.md">Español</a>
</p>

---

## Official Addons

<table>
  <tr>
    <td align="center" width="110">
      <img src="assets/logo-dynamic-borders.png" alt="TooltipEngine: Dynamic Borders" width="76" />
    </td>
    <td>
      <strong>TooltipEngine: Dynamic Borders</strong> (<code>tooltipengine_borders</code>)<br />
      Purely visual tooltip border overhaul for <strong>all vanilla &amp; modded items</strong>. Automatically adapts border gradients by item material, rarity, potion color, dye color, spawn egg colors, and enchantments — while keeping <strong>100% vanilla item descriptions untouched</strong>.
    </td>
  </tr>
  <tr>
    <td align="center" width="110">
      <img src="assets/logo-combat-compare.png" alt="TooltipEngine: Armor &amp; Combat Compare" width="76" />
    </td>
    <td>
      <strong>TooltipEngine: Armor &amp; Combat Compare</strong> (<code>tooltipengine_compare</code>)<br />
      Automatic weapon, tool, and armor comparison against your currently equipped gear. Displays live green/red deltas (Attack Damage incl. Sharpness, Attack Speed, Armor, Toughness, Knockback Resistance, plus Shift Durability) in <strong>5 languages</strong> (<code>EN / ES / FR / DE / PT</code>).
    </td>
  </tr>
</table>

---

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

## Supported Versions & Downloads

All compiled JARs for **TooltipEngine `1.1.0`**, **Dynamic Borders `1.0.0`**, and **Armor & Combat Compare `1.0.0`** are available under [Releases](https://github.com/sasukelol21/TooltipEngine/releases) and [Modrinth](https://modrinth.com/user/sasukelol21):

| Minecraft | NeoForge | Fabric | Forge | Java |
| :--- | :---: | :---: | :---: | :---: |
| **`26.4.1`** | ✅ | ✅ | — | Java 25 |
| **`26.4`** | ✅ | ✅ | — | Java 25 |
| **`26.3`** | ✅ | ✅ | — | Java 25 |
| **`1.21.11`** | ✅ | ✅ | — | Java 21 |
| **`1.21.4`** | ✅ | ✅ | ✅ | Java 21 |
| **`1.21.1`** | ✅ | ✅ | ✅ | Java 21 |

## Features

- **Expandable `Shift` & `Ctrl` Tooltips:** Keep item tooltips clean with a short summary, expand lore and stat lines when holding `Shift`, and inspect item IDs, max stack size, and exact durability when holding `Ctrl`.
- **True 24-Bit RGB Gradients & HEX Colors:** Native `<gradient:#HEX1:#HEX2>text</gradient>`, `<#RRGGBB>`, `<bold>`, `<italic>`, and `&` legacy color codes.
- **Custom Tooltip Borders & Backgrounds:** Built-in `RarityStyle` presets (`COMMON`, `UNCOMMON`, `RARE`, `EPIC`, `LEGENDARY`, `MYTHIC`, `ARCANE`), custom ARGB `BorderStyle` gradients, and `TooltipBorderProvider` hooks (NeoForge, Forge, and Fabric 1.21.1 via Mixin).
- **Dynamic Addon Providers (`v1.1.0`):** Register `DynamicTooltipProvider` and `TooltipBorderProvider` callbacks to dynamically augment or style any item at render time.
- **Multi-Language Ready (`en_us`, `es_es`, `fr_fr`, `de_de`, `pt_br`):** Automatic client language detection with smart fallback to English (`en_us`).
- **No-Code Modpack JSON Overrides:** Drop any `.json` file into `config/tooltipengine/` to customize tooltips on any vanilla or modded item, and reload live with `/tooltipengine reload`.

## Developer API

```java
// 1. Static item tooltip builder
TooltipEngine.builder(Items.DIAMOND_SWORD)
        .rarity(RarityStyle.ARCANE)
        .summaryLocalized("en_us", "<gradient:#00F2FE:#8E2DE2>Crystalline blade.</gradient>")
        .summaryLocalized("es_es", "<gradient:#00F2FE:#8E2DE2>Hoja cristalina.</gradient>")
        .onShiftLocalized("en_us", "&7Deals extra arcane damage.")
        .onShiftLocalized("es_es", "&7Inflige daño arcano adicional.")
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
├── common/                    # Loader-agnostic API, gradient parser, JSON loader & 5 languages
├── neoforge/                  # NeoForge (1.21.1 - 26.4.1) entrypoint
├── fabric/                    # Fabric (1.21.1 - 1.21.4) entrypoint + border Mixin
├── fabric26/                  # Fabric Loom 1.20.2 build for Minecraft 26.3 / 26.4 / 26.4.1
├── forge/                     # Forge (1.21.1 - 1.21.4) entrypoint
├── addons/
│   ├── dynamic-borders/       # TooltipEngine: Dynamic Borders (DB)
│   └── combat-compare/        # TooltipEngine: Armor & Combat Compare (ACC)
├── testmod-neoforge/          # Companion demo mod verifying the Java API
└── assets/                    # TOE, DB, ACC logos and in-game screenshots
```

## License

Created by **[sasukelol21](https://modrinth.com/user/sasukelol21)** · Licensed under the **MIT License** (see [LICENSE](LICENSE)).
