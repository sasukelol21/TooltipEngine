<p align="center">
  <img src="assets/logo.png" alt="TooltipEngine" width="160" />
</p>

<h1 align="center">TooltipEngine</h1>

<p align="center">
  Librería multi-loader ligera para tooltips dinámicos con Shift/Ctrl, degradados RGB, bordes personalizados y JSON multi-idioma (1.21.1+).<br />
  <a href="https://modrinth.com/user/sasukelol21">Modrinth</a> ·
  <a href="https://github.com/sasukelol21/TooltipEngine/releases">Descargas</a> ·
  <a href="README.md">English</a> · <strong>Español</strong>
</p>

---

## Capturas

<p align="center">
  <img src="assets/screenshots/arcane-sword.jpg" alt="Borde y degradado Arcane" width="48%" />
  &nbsp;
  <img src="assets/screenshots/mythic-totem.jpg" alt="Borde y degradado Mythic" width="48%" />
</p>

<p align="center">
  <img src="assets/screenshots/legendary-star.jpg" alt="Borde y degradado Legendary" width="48%" />
  &nbsp;
  <img src="assets/screenshots/ctrl-inspector.jpg" alt="Inspector técnico con CTRL" width="48%" />
</p>

## Descargas

Compilaciones oficiales para **NeoForge**, **Fabric** y **Forge** (`1.21.1+`, Java 21+) en [Releases](https://github.com/sasukelol21/TooltipEngine/releases) y [Modrinth](https://modrinth.com/user/sasukelol21):

- **NeoForge (`1.21.1+`):** `TooltipEngine-1.0.0+1.21.1-neoforge.jar`
- **Fabric (`1.21.1+`):** `TooltipEngine-1.0.0+1.21.1-fabric.jar`
- **Forge (`1.21.1+`):** `TooltipEngine-1.0.0+1.21.1-forge.jar`
- **Mod de prueba (`NeoForge 1.21.1+`):** `TooltipEngineDemo-1.0.0+1.21.1-neoforge.jar`

## Características

- **Tooltips desplegables con `Shift` y `Ctrl`:** Mantén los tooltips limpios con un resumen breve, despliega lore y estadísticas manteniendo `Shift`, e inspecciona ID, pila máxima y durabilidad exacta con `Ctrl`.
- **Degradados RGB de 24 bits y HEX:** Soporta `<gradient:#HEX1:#HEX2>texto</gradient>`, `<#RRGGBB>`, `<bold>`, `<italic>` y códigos `&`.
- **Bordes y fondos personalizados:** Presets `RarityStyle` (`COMMON`, `UNCOMMON`, `RARE`, `EPIC`, `LEGENDARY`, `MYTHIC`, `ARCANE`) o degradados ARGB propios (NeoForge y Forge).
- **Multi-idioma integrado (`en_us`, `es_es`, `fr_fr`, `de_de`, `pt_br`):** Detección automática del idioma del cliente con respaldo a inglés (`en_us`).
- **Modo Modpack sin programar (JSON):** Coloca cualquier `.json` en `config/tooltipengine/` para personalizar tooltips de cualquier ítem vanilla o de otro mod, y recarga en vivo con `/tooltipengine reload`.

## Estructura del repositorio

```text
TooltipEngine/
├── common/            # API común, parser de degradados, cargador JSON y 5 idiomas
├── neoforge/          # Implementación NeoForge 1.21.1+
├── fabric/            # Implementación Fabric 1.21.1+
├── forge/             # Implementación Forge 1.21.1+
├── testmod-neoforge/  # Mod de prueba que verifica la API de TooltipEngine
└── assets/            # Logotipo e identidad
```

## Créditos y licencia

Creado por **[sasukelol21](https://modrinth.com/user/sasukelol21)**.

Distribuido bajo la **Licencia MIT** (ver [LICENSE](LICENSE)).
