<p align="center">
  <img src="assets/logo.png" alt="TooltipEngine" width="96" />
</p>

<h1 align="center">TooltipEngine</h1>

<p align="center">
  Librería multi-loader ligera de tooltips y suite de addons oficiales para NeoForge, Fabric y Forge (1.21.1 – 26.4.1).<br />
  <a href="https://sasukelol21.github.io/TooltipEngine/">Web</a> ·
  <a href="https://modrinth.com/user/sasukelol21">Modrinth</a> ·
  <a href="https://github.com/sasukelol21/TooltipEngine/releases">Descargas</a> ·
  <a href="README.md">English</a> · <strong>Español</strong>
</p>

---

## Descargas

Compilaciones oficiales disponibles en [Releases](https://github.com/sasukelol21/TooltipEngine/releases) y en [Modrinth](https://modrinth.com/user/sasukelol21):

| Mod | Versión | Loaders | Minecraft | Idiomas |
| :--- | :--- | :--- | :--- | :--- |
| <img src="assets/logo.png" width="24" valign="middle" /> **[TooltipEngine](common/)** | `1.1.0` | NeoForge / Fabric / Forge | `1.21.1`, `1.21.4`, `1.21.11`, `26.3`, `26.4`, `26.4.1` | `en`, `es`, `fr`, `de`, `pt` |
| <img src="assets/logo-dynamic-borders.png" width="24" valign="middle" /> **[Dynamic Borders](addons/dynamic-borders/)** | `1.0.0` | NeoForge / Fabric / Forge | `1.21.1`, `1.21.4`, `1.21.11`, `26.3`, `26.4`, `26.4.1` | Solo visual (texto 100% vanilla) |
| <img src="assets/logo-combat-compare.png" width="24" valign="middle" /> **[Armor & Combat Compare](addons/combat-compare/)** | `1.0.0` | NeoForge / Fabric / Forge | `1.21.1`, `1.21.4`, `1.21.11`, `26.3`, `26.4`, `26.4.1` | `en`, `es`, `fr`, `de`, `pt` |

Todos los mods son **100% cliente** (compatibles con servidores vanilla). `1.21.x` requiere **Java 21+**; `26.3 – 26.4.1` requiere **Java 25+**.

## Módulos y Addons Oficiales

### TooltipEngine (`common/`, `neoforge/`, `fabric/`, `fabric26/`, `forge/`)
Librería núcleo multi-loader con API para desarrolladores, parser de degradados RGB, motor JSON y proveedores dinámicos.

- Secciones desplegables con **`Shift`** (lore y estadísticas) y **`Ctrl`** (ID del ítem, pila máxima y durabilidad exacta).
- Degradados RGB de 24 bits (`<gradient:#HEX1:#HEX2>texto</gradient>`), `<#RRGGBB>`, `<bold>`, `<italic>` y códigos `&`.
- Presets `RarityStyle`, bordes ARGB `BorderStyle`, `TooltipBorderProvider` y `DynamicTooltipProvider` (con Mixin de bordes en Fabric 1.21.1).
- Modo Modpack sin programar mediante JSON en `config/tooltipengine/` con recarga en vivo `/tooltipengine reload`.

### Dynamic Borders (`addons/dynamic-borders/`)
Mejora visual exclusiva para los bordes del tooltip en **todos los ítems vanilla y de mods**, manteniendo **100% intactas las descripciones vanilla**.

- Adapta el borde automáticamente usando el color real de pociones (`POTION_CONTENTS`), tintes de armadura de cuero (`DYED_COLOR`) y huevos generadores.
- Paletas inteligentes por material y familia: Netherite, Diamante, Esmeralda, Oro, Hierro, Cobre, Amatista, Redstone, Lapis, Sculk, Ender, Blaze/Magma, Prismarina, Hielo, Miel, Slime, los 16 tintes/lanas/cristales, Madera, Piedra y Comida.
- Destello violeta arcano sutil en el borde inferior de ítems encantados y respaldo por rareza vanilla.
- Documentación completa en [addons/dynamic-borders/README.md](addons/dynamic-borders/README.md).

### Armor & Combat Compare (`addons/combat-compare/`)
Comparación automática de armas, herramientas y armaduras frente a tu equipamiento actual con diferencias en verde/rojo en tiempo real.

- Empareja automáticamente cualquier pieza de armadura con tu casco, pechera, grebas o botas equipadas, y armas/herramientas con tu mano principal.
- Compara **Daño de ataque** (incluyendo **Filo/Sharpness**), **Velocidad de ataque**, **Armadura**, **Dureza** y **Resistencia al empuje** (`▲ +X` verde / `▼ -X` rojo).
- Mantén **`Shift`** para ver también la diferencia de **Durabilidad** y estadísticas iguales.
- Compatible con equipo vanilla y de mods en **5 idiomas integrados** (`en_us`, `es_es`, `fr_fr`, `de_de`, `pt_br`).
- Documentación completa en [addons/combat-compare/README.md](addons/combat-compare/README.md).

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

## Estructura del repositorio

```text
TooltipEngine/
├── common/                    # API común, parser de degradados, cargador JSON y 5 idiomas
├── neoforge/                  # Implementación NeoForge (1.21.1 - 26.4.1)
├── fabric/                    # Implementación Fabric (1.21.1 - 1.21.4) + Mixin de bordes
├── fabric26/                  # Build Fabric Loom 1.20.2 para Minecraft 26.3 / 26.4 / 26.4.1
├── forge/                     # Implementación Forge (1.21.1 - 1.21.4)
├── addons/
│   ├── dynamic-borders/       # TooltipEngine: Dynamic Borders (v1.0.0)
│   └── combat-compare/        # TooltipEngine: Armor & Combat Compare (v1.0.0)
├── testmod-neoforge/          # Mod de prueba que verifica la API Java
└── assets/                    # Logos TOE, DB, ACC y capturas
```

## Créditos y licencia

Creado por **[sasukelol21](https://modrinth.com/user/sasukelol21)**.

Distribuido bajo la **Licencia MIT** (ver [LICENSE](LICENSE)).
