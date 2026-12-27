<p align="center">
  <img src="assets/logo.png" alt="TooltipEngine" width="160" />
</p>

<h1 align="center">TooltipEngine</h1>

<p align="center">
  Lightweight multi-loader library for dynamic Shift/Ctrl tooltips, RGB gradients, custom borders, and multi-language JSON overrides (1.21.1+).<br />
  <a href="https://modrinth.com/user/sasukelol21">Modrinth</a> ·
  <a href="https://github.com/sasukelol21/TooltipEngine/releases">Downloads</a> ·
  <strong>English</strong> · <a href="README.es.md">Español</a>
</p>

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

## Download

Compiled builds for **NeoForge**, **Fabric**, and **Forge** (`1.21.1+`, Java 21+) are available under [Releases](https://github.com/sasukelol21/TooltipEngine/releases) and [Modrinth](https://modrinth.com/user/sasukelol21):

- **NeoForge (`1.21.1+`):** `TooltipEngine-1.0.0+1.21.1-neoforge.jar`
- **Fabric (`1.21.1+`):** `TooltipEngine-1.0.0+1.21.1-fabric.jar`
- **Forge (`1.21.1+`):** `TooltipEngine-1.0.0+1.21.1-forge.jar`
- **Demo Test Mod (`NeoForge 1.21.1+`):** `TooltipEngineDemo-1.0.0+1.21.1-neoforge.jar`

## Features

- **Expandable `Shift` & `Ctrl` Tooltips:** Keep item tooltips clean with a short summary, expand lore and stat lines when holding `Shift`, and inspect item IDs, max stack size, and exact durability when holding `Ctrl`.
- **True 24-Bit RGB Gradients & HEX Colors:** Native `<gradient:#HEX1:#HEX2>text</gradient>`, `<#RRGGBB>`, `<bold>`, `<italic>`, and `&` legacy color codes.
- **Custom Tooltip Borders & Backgrounds:** Built-in `RarityStyle` presets (`COMMON`, `UNCOMMON`, `RARE`, `EPIC`, `LEGENDARY`, `MYTHIC`, `ARCANE`) or custom ARGB border gradients (NeoForge & Forge).
- **Multi-Language Ready (`en_us`, `es_es`, `fr_fr`, `de_de`, `pt_br`):** Automatic client language detection with smart fallback to English (`en_us`).
- **No-Code Modpack JSON Overrides:** Drop any `.json` file into `config/tooltipengine/` to customize tooltips on any vanilla or modded item, and reload live with `/tooltipengine reload`.

## Developer API

```java
TooltipEngine.builder(Items.DIAMOND_SWORD)
        .rarity(RarityStyle.ARCANE)
        .summaryLocalized("en_us", "<gradient:#00F2FE:#8E2DE2>Crystalline blade.</gradient>")
        .summaryLocalized("es_es", "<gradient:#00F2FE:#8E2DE2>Hoja cristalina.</gradient>")
        .onShiftLocalized("en_us", "&7Deals extra arcane damage.")
        .onShiftLocalized("es_es", "&7Inflige daño arcano adicional.")
        .stat("Rarity", "Arcane", "#00F2FE")
        .register();
```

## Modpack JSON Example (`config/tooltipengine/custom.json`)

```json
{
  "item": "minecraft:netherite_sword",
  "rarity": "LEGENDARY",
  "border_gradient": ["#FFD700", "#FF5500"],
  "summary": {
    "en_us": "<gradient:#FFD700:#FF8800>Forged in the depths of the Nether.</gradient>",
    "es_es": "<gradient:#FFD700:#FF8800>Forjada en las profundidades del Nether.</gradient>"
  },
  "shift_details": {
    "en_us": ["&7Immune to fire and lava when dropped."],
    "es_es": ["&7Inmune al fuego y la lava al soltarla."]
  },
  "stats": [
    { "label": "Tier", "value": "Endgame", "color": "#FFD700" }
  ]
}
```

## Repository layout

```text
TooltipEngine/
├── common/            # Loader-agnostic API, gradient parser, JSON loader & 5 languages
├── neoforge/          # NeoForge 1.21.1+ entrypoint (tooltips, custom borders, reload cmd)
├── fabric/            # Fabric 1.21.1+ client entrypoint (tooltips, reload cmd)
├── forge/             # Forge 1.21.1+ entrypoint (tooltips, custom borders, reload cmd)
├── testmod-neoforge/  # Companion demo mod verifying the TooltipEngine Java API
└── assets/            # Branding and logo
```

## Building from source

Requires **JDK 21**:

```bash
./gradlew :neoforge:build :fabric:build :forge:build :testmod-neoforge:build
```

## Credits and license

Created by **[sasukelol21](https://modrinth.com/user/sasukelol21)**.

Distributed under the **MIT License** (see [LICENSE](LICENSE)) — free to use as a library dependency in open-source or commercial mods and modpacks while preserving attribution.
