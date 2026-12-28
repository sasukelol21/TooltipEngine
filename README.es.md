<p align="center">
  <img src="assets/logo.png" alt="TooltipEngine" width="160" />
</p>

<h1 align="center">TooltipEngine</h1>

<p align="center">
  Librería multi-loader ligera para tooltips dinámicos con Shift/Ctrl, degradados RGB, bordes personalizados, proveedores dinámicos y JSON multi-idioma (<code>1.21.1 – 26.4.1</code>).<br />
  <a href="https://modrinth.com/user/sasukelol21">Modrinth</a> ·
  <a href="https://github.com/sasukelol21/TooltipEngine/releases">Descargas</a> ·
  <a href="README.md">English</a> · <strong>Español</strong>
</p>

---

## Addons Oficiales

<table>
  <tr>
    <td align="center" width="110">
      <img src="assets/logo-dynamic-borders.png" alt="TooltipEngine: Dynamic Borders" width="76" />
    </td>
    <td>
      <strong>TooltipEngine: Dynamic Borders</strong> (<code>tooltipengine_borders</code>)<br />
      Mejora visual exclusiva para los bordes del tooltip en <strong>todos los ítems vanilla y de mods</strong>. Adapta automáticamente el color del marco según material, rareza, color de poción, tinte, huevos generadores y encantamientos, manteniendo <strong>100% intactas las descripciones vanilla</strong>.
    </td>
  </tr>
  <tr>
    <td align="center" width="110">
      <img src="assets/logo-combat-compare.png" alt="TooltipEngine: Armor &amp; Combat Compare" width="76" />
    </td>
    <td>
      <strong>TooltipEngine: Armor &amp; Combat Compare</strong> (<code>tooltipengine_compare</code>)<br />
      Comparación automática de armas, herramientas y armaduras frente a tu equipo actual. Muestra diferencias en verde/rojo en tiempo real (Daño con Filo, Velocidad de ataque, Armadura, Dureza, Resistencia al empuje y Durabilidad con Shift) en <strong>5 idiomas</strong> (<code>EN / ES / FR / DE / PT</code>).
    </td>
  </tr>
</table>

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

## Versiones soportadas y descargas

Todos los JARs compilados de **TooltipEngine `1.1.0`**, **Dynamic Borders `1.0.0`** y **Armor & Combat Compare `1.0.0`** están disponibles en [Releases](https://github.com/sasukelol21/TooltipEngine/releases) y [Modrinth](https://modrinth.com/user/sasukelol21):

| Minecraft | NeoForge | Fabric | Forge | Java |
| :--- | :---: | :---: | :---: | :---: |
| **`26.4.1`** | ✅ | ✅ | — | Java 25 |
| **`26.4`** | ✅ | ✅ | — | Java 25 |
| **`26.3`** | ✅ | ✅ | — | Java 25 |
| **`1.21.11`** | ✅ | ✅ | — | Java 21 |
| **`1.21.4`** | ✅ | ✅ | ✅ | Java 21 |
| **`1.21.1`** | ✅ | ✅ | ✅ | Java 21 |

## Características

- **Tooltips desplegables con `Shift` y `Ctrl`:** Mantén los tooltips limpios con un resumen breve, despliega lore y estadísticas manteniendo `Shift`, e inspecciona ID, pila máxima y durabilidad exacta con `Ctrl`.
- **Degradados RGB de 24 bits y HEX:** Soporta `<gradient:#HEX1:#HEX2>texto</gradient>`, `<#RRGGBB>`, `<bold>`, `<italic>` y códigos `&`.
- **Bordes y fondos personalizados:** Presets `RarityStyle` (`COMMON`, `UNCOMMON`, `RARE`, `EPIC`, `LEGENDARY`, `MYTHIC`, `ARCANE`), degradados ARGB `BorderStyle` y `TooltipBorderProvider` (NeoForge, Forge y Fabric 1.21.1 mediante Mixin).
- **Proveedores dinámicos (`v1.1.0`):** Registra `DynamicTooltipProvider` y `TooltipBorderProvider` para añadir información en vivo o estilizar cualquier ítem.
- **Multi-idioma integrado (`en_us`, `es_es`, `fr_fr`, `de_de`, `pt_br`):** Detección automática del idioma del cliente con respaldo a inglés (`en_us`).
- **Modo Modpack sin programar (JSON):** Coloca cualquier `.json` en `config/tooltipengine/` y recarga en vivo con `/tooltipengine reload`.

## Estructura del repositorio

```text
TooltipEngine/
├── common/                    # API común, parser de degradados, cargador JSON y 5 idiomas
├── neoforge/                  # Implementación NeoForge (1.21.1 - 26.4.1)
├── fabric/                    # Implementación Fabric (1.21.1 - 1.21.4) + Mixin de bordes
├── fabric26/                  # Build Fabric Loom 1.20.2 para Minecraft 26.3 / 26.4 / 26.4.1
├── forge/                     # Implementación Forge (1.21.1 - 1.21.4)
├── addons/
│   ├── dynamic-borders/       # TooltipEngine: Dynamic Borders (DB)
│   └── combat-compare/        # TooltipEngine: Armor & Combat Compare (ACC)
├── testmod-neoforge/          # Mod de prueba que verifica la API Java
└── assets/                    # Logos TOE, DB, ACC y capturas dentro del juego
```

## Créditos y licencia

Creado por **[sasukelol21](https://modrinth.com/user/sasukelol21)**.

Distribuido bajo la **Licencia MIT** (ver [LICENSE](LICENSE)).
