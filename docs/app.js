(() => {
  const RELEASE_BASE = "https://github.com/sasukelol21/TooltipEngine/releases/download";

  const MC_VERSIONS = [
    { id: "26.4.1",  java: "Java 25", loaders: ["neoforge", "fabric"],          coreVer: "1.1.0", tag: "v1.1.0", addons: true },
    { id: "26.4",    java: "Java 25", loaders: ["neoforge", "fabric"],          coreVer: "1.1.0", tag: "v1.1.0", addons: true },
    { id: "26.3",    java: "Java 25", loaders: ["neoforge", "fabric"],          coreVer: "1.1.0", tag: "v1.1.0", addons: true },
    { id: "1.21.11", java: "Java 21", loaders: ["neoforge", "fabric"],          coreVer: "1.1.0", tag: "v1.1.0", addons: true },
    { id: "1.21.4",  java: "Java 21", loaders: ["neoforge", "fabric", "forge"], coreVer: "1.1.0", tag: "v1.1.0", addons: true },
    { id: "1.21.1",  java: "Java 21", loaders: ["neoforge", "fabric", "forge"], coreVer: "1.1.0", tag: "v1.1.0", addons: true }
  ];

  const ALL_LOADERS = [
    { id: "neoforge", label: "NeoForge" },
    { id: "fabric",   label: "Fabric" },
    { id: "forge",    label: "Forge" }
  ];

  const I18N = {
    en: {
      "nav.download": "Download",
      "nav.addons": "Addons",
      "nav.gallery": "Gallery",
      "nav.api": "API",
      "hero.badge": "Client-Side · NeoForge · Fabric · Forge · 1.21.1 – 26.4.1",
      "hero.title1": "Next-Gen Tooltips for",
      "hero.desc": "A lightweight multi-loader library with RGB gradients, Shift/Ctrl expandable details, dynamic item-aware borders, and live gear comparison — built to stay clean and compatible with vanilla servers.",
      "hero.ctaDownload": "Configure Download",
      "hero.ctaReleases": "All Releases",
      "hero.mVersions": "MC Versions",
      "hero.mLoaders": "Mod Loaders",
      "hero.mLangs": "Languages",
      "hero.mLicense": "Open Source",
      "preview.title": "Live Tooltip Preview",
      "preview.borders": "Dynamic Borders",
      "preview.compare": "Combat Compare",
      "dl.title": "Download Builder",
      "dl.subtitle": "Pick your modules, Minecraft version, and mod loader to get direct release links.",
      "dl.step1": "Select Modules",
      "dl.step2": "Minecraft Version",
      "dl.step3": "Mod Loader",
      "dl.required": "Required",
      "dl.addon": "Addon",
      "dl.coreShort": "Core library & API",
      "dl.bordersShort": "Item-aware borders, 100% vanilla text",
      "dl.compareShort": "Live green/red gear stat deltas",
      "dl.readyTitle": "Ready to Download",
      "dl.viewRelease": "View GitHub Release",
      "dl.installTitle": "Quick Install:",
      "dl.installText": "Drop all downloaded .jar files into your .minecraft/mods/ folder (or Modrinth App profile mods/). Client-side only — safe on vanilla servers.",
      "dl.btn": "Download",
      "dl.addonsNote": "Addons require TooltipEngine 1.1.0 (available on 1.21.1 and 26.3 – 26.4.1)",
      "addons.title": "Core Library & Official Addons",
      "addons.subtitle": "Install only what you need — modular, lightweight, and built on a shared API.",
      "addons.coreDesc": "Multi-loader tooltip engine with true 24-bit RGB gradients, Shift/Ctrl inspector, JSON overrides with live /tooltipengine reload, and dynamic addon hooks.",
      "addons.c1": "Shift lore & Ctrl technical inspector",
      "addons.c2": "BorderStyle & TooltipBorderProvider API",
      "addons.c3": "5 built-in languages (EN/ES/FR/DE/PT)",
      "addons.bordersDesc": "Purely visual border overhaul for every vanilla and modded item. Automatically picks colors by material, potion, dye, spawn egg, enchantment, and rarity — zero extra text.",
      "addons.b1": "100% vanilla descriptions untouched",
      "addons.b2": "Reads real potion & dyed leather colors",
      "addons.b3": "Works on vanilla + modded items",
      "addons.compareDesc": "Instantly compares any hovered weapon, tool, or armor piece against your currently equipped gear with color-coded green/red stat deltas.",
      "addons.a1": "Attack Damage (incl. Sharpness) & Speed",
      "addons.a2": "Armor, Toughness & Knockback Resistance",
      "addons.a3": "Hold Shift for Durability & equal stats",
      "gallery.title": "In-Game Screenshots",
      "gallery.subtitle": "Real captures running in Minecraft — click any image to zoom.",
      "api.title": "Developer API & Modpack JSON",
      "api.subtitle": "Build your own TooltipEngine addons in Java or customize modpacks with zero code.",
      "api.copy": "Copy",
      "api.copied": "Copied!",
      "footer.by": "Created by"
    },
    es: {
      "nav.download": "Descargar",
      "nav.addons": "Addons",
      "nav.gallery": "Galería",
      "nav.api": "API",
      "hero.badge": "Solo Cliente · NeoForge · Fabric · Forge · 1.21.1 – 26.4.1",
      "hero.title1": "Tooltips de Nueva Generación para",
      "hero.desc": "Librería multi-loader ligera con degradados RGB, detalles desplegables con Shift/Ctrl, bordes dinámicos según el ítem y comparador de equipo en vivo — 100% compatible con servidores vanilla.",
      "hero.ctaDownload": "Configurar Descarga",
      "hero.ctaReleases": "Ver Releases",
      "hero.mVersions": "Versiones MC",
      "hero.mLoaders": "Mod Loaders",
      "hero.mLangs": "Idiomas",
      "hero.mLicense": "Código Abierto",
      "preview.title": "Vista Previa Interactiva",
      "preview.borders": "Dynamic Borders",
      "preview.compare": "Combat Compare",
      "dl.title": "Configurador de Descarga",
      "dl.subtitle": "Elige tus módulos, versión de Minecraft y mod loader para descargar los JARs exactos.",
      "dl.step1": "Selecciona los Módulos",
      "dl.step2": "Versión de Minecraft",
      "dl.step3": "Mod Loader",
      "dl.required": "Requerido",
      "dl.addon": "Addon",
      "dl.coreShort": "Librería principal y API",
      "dl.bordersShort": "Bordes por ítem, texto 100% vanilla",
      "dl.compareShort": "Comparación verde/rojo en vivo",
      "dl.readyTitle": "Listo para Descargar",
      "dl.viewRelease": "Ver Release en GitHub",
      "dl.installTitle": "Instalación rápida:",
      "dl.installText": "Coloca todos los archivos .jar descargados en tu carpeta .minecraft/mods/ (o en mods/ de tu perfil de Modrinth App). Solo cliente — funciona en servidores vanilla.",
      "dl.btn": "Descargar",
      "dl.addonsNote": "Los addons requieren TooltipEngine 1.1.0 (disponible en 1.21.1 y 26.3 – 26.4.1)",
      "addons.title": "Librería Base y Addons Oficiales",
      "addons.subtitle": "Instala solo lo que necesites — modular, ligero y sobre una API compartida.",
      "addons.coreDesc": "Motor de tooltips multi-loader con degradados RGB de 24 bits, inspector Shift/Ctrl, overrides JSON con /tooltipengine reload en vivo y hooks para addons.",
      "addons.c1": "Lore con Shift e inspector técnico con Ctrl",
      "addons.c2": "API BorderStyle y TooltipBorderProvider",
      "addons.c3": "5 idiomas integrados (EN/ES/FR/DE/PT)",
      "addons.bordersDesc": "Mejora visual exclusiva para los bordes de todos los ítems vanilla y de mods. Elige el color según material, poción, tinte, huevo generador, encantamiento y rareza — sin añadir texto.",
      "addons.b1": "Descripciones vanilla 100% intactas",
      "addons.b2": "Lee colores reales de pociones y cuero teñido",
      "addons.b3": "Funciona en ítems vanilla y de mods",
      "addons.compareDesc": "Compara automáticamente cualquier arma, herramienta o armadura frente a tu equipo actual mostrando diferencias en verde y rojo.",
      "addons.a1": "Daño de ataque (con Filo) y velocidad",
      "addons.a2": "Armadura, dureza y resistencia al empuje",
      "addons.a3": "Mantén Shift para durabilidad y stats iguales",
      "gallery.title": "Capturas en el Juego",
      "gallery.subtitle": "Capturas reales funcionando en Minecraft — haz clic para ampliar.",
      "api.title": "API para Desarrolladores y JSON",
      "api.subtitle": "Crea tus propios addons en Java o personaliza modpacks sin programar.",
      "api.copy": "Copiar",
      "api.copied": "¡Copiado!",
      "footer.by": "Creado por"
    }
  };

  const CODE_SNIPPETS = {
    java: `TooltipEngine.builder(Items.DIAMOND_SWORD)
        .rarity(RarityStyle.ARCANE)
        .summaryLocalized("en_us", "<gradient:#00F2FE:#8E2DE2>Crystalline blade.</gradient>")
        .summaryLocalized("es_es", "<gradient:#00F2FE:#8E2DE2>Hoja cristalina.</gradient>")
        .onShiftLocalized("en_us", "&7Deals extra arcane damage.")
        .stat("Rarity", "Arcane", "#00F2FE")
        .register();`,
    providers: `// Custom border for any item without adding text lines
TooltipEngine.registerBorderProvider(stack ->
        BorderStyle.of(0xFF55FFFF, 0xFF0088CC, 0xF008141A));

// Dynamic live tooltip lines on every hovered item
TooltipEngine.registerDynamicProvider((stack, lines, shiftDown, ctrlDown) -> {
    if (shiftDown) {
        lines.add(Component.literal("Live dynamic line!").withStyle(ChatFormatting.AQUA));
    }
});`,
    json: `{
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
  }
}`
  };

  let state = {
    lang: (navigator.language || "en").toLowerCase().startsWith("es") ? "es" : "en",
    mc: "26.4.1",
    loader: "neoforge",
    borders: true,
    compare: true,
    simItem: "diamond_sword",
    codeTab: "java"
  };

  const $ = (id) => document.getElementById(id);

  function t(key) {
    return (I18N[state.lang] && I18N[state.lang][key]) || I18N.en[key] || key;
  }

  function applyI18n() {
    document.querySelectorAll("[data-i18n]").forEach((el) => {
      el.textContent = t(el.dataset.i18n);
    });
    $("langToggle").textContent = state.lang === "en" ? "ES" : "EN";
    renderDownloads();
    renderSimulator();
  }

  function renderPills() {
    const vWrap = $("versionPills");
    vWrap.innerHTML = "";
    MC_VERSIONS.forEach((v) => {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "pill" + (state.mc === v.id ? " active" : "");
      btn.textContent = v.id;
      btn.onclick = () => {
        state.mc = v.id;
        if (!v.loaders.includes(state.loader)) {
          state.loader = v.loaders[0];
        }
        renderPills();
        renderDownloads();
      };
      vWrap.appendChild(btn);
    });

    const curMc = MC_VERSIONS.find((v) => v.id === state.mc);
    const lWrap = $("loaderPills");
    lWrap.innerHTML = "";
    ALL_LOADERS.forEach((l) => {
      const btn = document.createElement("button");
      btn.type = "button";
      const supported = curMc.loaders.includes(l.id);
      btn.className = "pill" + (state.loader === l.id ? " active" : "");
      btn.textContent = l.label;
      btn.disabled = !supported;
      btn.onclick = () => {
        state.loader = l.id;
        renderPills();
        renderDownloads();
      };
      lWrap.appendChild(btn);
    });
  }

  function renderDownloads() {
    const curMc = MC_VERSIONS.find((v) => v.id === state.mc);
    const loaderLabel = ALL_LOADERS.find((l) => l.id === state.loader).label;
    $("envBadge").textContent = `Minecraft ${curMc.id} · ${loaderLabel} · ${curMc.java}`;
    $("releaseFallback").href = `https://github.com/sasukelol21/TooltipEngine/releases/tag/${curMc.tag}`;

    const list = $("downloadList");
    list.innerHTML = "";

    const items = [
      {
        name: "TooltipEngine",
        logo: "assets/logo.png",
        file: `TooltipEngine-${curMc.coreVer}+${curMc.id}-${state.loader}.jar`,
        tag: curMc.tag,
        available: true,
        sub: `v${curMc.coreVer} · Core Library`
      }
    ];

    if (state.borders) {
      items.push({
        name: "Dynamic Borders",
        logo: "assets/logo-dynamic-borders.png",
        file: `TooltipEngine-DynamicBorders-1.0.0+${curMc.id}-${state.loader}.jar`,
        tag: "v1.1.0",
        available: curMc.addons,
        sub: "v1.0.0 · Addon"
      });
    }

    if (state.compare) {
      items.push({
        name: "Armor & Combat Compare",
        logo: "assets/logo-combat-compare.png",
        file: `TooltipEngine-CombatCompare-1.0.0+${curMc.id}-${state.loader}.jar`,
        tag: "v1.1.0",
        available: curMc.addons,
        sub: "v1.0.0 · Addon"
      });
    }

    items.forEach((it) => {
      const row = document.createElement("div");
      row.className = "dl-item";
      const url = `${RELEASE_BASE}/${it.tag}/${encodeURIComponent(it.file)}`;
      row.innerHTML = `
        <div class="dl-item-left">
          <img src="${it.logo}" alt="${it.name}" />
          <div>
            <div class="dl-filename">${it.file}</div>
            <div class="dl-sub">${it.sub}</div>
          </div>
        </div>
        ${it.available
          ? `<a href="${url}" class="btn-primary-sm" download>${t("dl.btn")}</a>`
          : `<span class="dl-unavail">${t("dl.addonsNote")}</span>`
        }
      `;
      list.appendChild(row);
    });
  }

  function renderSimulator() {
    const tt = $("mcTooltip");
    const useBorders = $("simBorders").checked;
    const useCompare = $("simCompare").checked;
    const shift = $("simShift").checked;
    const ctrl = $("simCtrl").checked;
    const es = state.lang === "es";

    const palettes = {
      diamond_sword: { b1: "#55ffff", b2: "#0088cc", bg: "rgba(8, 20, 26, 0.95)" },
      netherite_chestplate: { b1: "#c27c70", b2: "#4a2e38", bg: "rgba(20, 13, 16, 0.95)" },
      nether_star: { b1: "#ffe566", b2: "#ff8800", bg: "rgba(24, 18, 5, 0.95)" }
    };

    const pal = useBorders
      ? palettes[state.simItem]
      : { b1: "#5000ff", b2: "#28007f", bg: "rgba(16, 0, 16, 0.95)" };

    tt.style.setProperty("--tt-b1", pal.b1);
    tt.style.setProperty("--tt-b2", pal.b2);
    tt.style.setProperty("--tt-bg", pal.bg);

    const lines = [];
    if (state.simItem === "diamond_sword") {
      lines.push(`<div class="tt-line tt-aqua">${es ? "Espada de diamante" : "Diamond Sword"}</div>`);
      lines.push(`<div class="tt-spacer"></div>`);
      lines.push(`<div class="tt-line tt-gray">${es ? "En la mano principal:" : "When in Main Hand:"}</div>`);
      lines.push(`<div class="tt-line tt-darkgreen"> 7 ${es ? "Daño de ataque" : "Attack Damage"}</div>`);
      lines.push(`<div class="tt-line tt-darkgreen"> 1.6 ${es ? "Velocidad de ataque" : "Attack Speed"}</div>`);
      if (useCompare) {
        lines.push(`<div class="tt-spacer"></div>`);
        lines.push(`<div class="tt-line"><span class="tt-gold">⚔ </span><span class="tt-gray">vs </span><span class="tt-white">${es ? "Espada de hierro" : "Iron Sword"}</span></div>`);
        lines.push(`<div class="tt-line"><span class="tt-green">  ▲ +1 </span><span class="tt-gray">${es ? "Daño de ataque" : "Attack Damage"}</span></div>`);
        if (shift) {
          lines.push(`<div class="tt-line tt-darkgray">  = 0 ${es ? "Velocidad de ataque" : "Attack Speed"}</div>`);
          lines.push(`<div class="tt-line"><span class="tt-green">  ▲ +1311 </span><span class="tt-gray">${es ? "Durabilidad" : "Durability"}</span></div>`);
        }
      }
      if (ctrl) {
        lines.push(`<div class="tt-spacer"></div>`);
        lines.push(`<div class="tt-line tt-aqua">${es ? "Información técnica:" : "Technical Info:"}</div>`);
        lines.push(`<div class="tt-line tt-gray">  ID: minecraft:diamond_sword</div>`);
        lines.push(`<div class="tt-line tt-gray">  ${es ? "Durabilidad" : "Durability"}: 1561 / 1561</div>`);
      }
    } else if (state.simItem === "netherite_chestplate") {
      lines.push(`<div class="tt-line tt-white">${es ? "Pechera de netherite" : "Netherite Chestplate"}</div>`);
      lines.push(`<div class="tt-spacer"></div>`);
      lines.push(`<div class="tt-line tt-gray">${es ? "En el cuerpo:" : "When on Body:"}</div>`);
      lines.push(`<div class="tt-line tt-blue">+8 ${es ? "Armadura" : "Armor"}</div>`);
      lines.push(`<div class="tt-line tt-blue">+3 ${es ? "Dureza de armadura" : "Armor Toughness"}</div>`);
      lines.push(`<div class="tt-line tt-blue">+1 ${es ? "Resistencia al empuje" : "Knockback Resistance"}</div>`);
      if (useCompare) {
        lines.push(`<div class="tt-spacer"></div>`);
        lines.push(`<div class="tt-line"><span class="tt-gold">🛡 </span><span class="tt-gray">vs </span><span class="tt-white">${es ? "Pechera de diamante" : "Diamond Chestplate"}</span></div>`);
        lines.push(`<div class="tt-line"><span class="tt-green">  ▲ +1 </span><span class="tt-gray">${es ? "Dureza de armadura" : "Armor Toughness"}</span></div>`);
        lines.push(`<div class="tt-line"><span class="tt-green">  ▲ +10% </span><span class="tt-gray">${es ? "Resistencia al empuje" : "Knockback Resistance"}</span></div>`);
        if (shift) {
          lines.push(`<div class="tt-line"><span class="tt-green">  ▲ +64 </span><span class="tt-gray">${es ? "Durabilidad" : "Durability"}</span></div>`);
        }
      }
      if (ctrl) {
        lines.push(`<div class="tt-spacer"></div>`);
        lines.push(`<div class="tt-line tt-aqua">${es ? "Información técnica:" : "Technical Info:"}</div>`);
        lines.push(`<div class="tt-line tt-gray">  ID: minecraft:netherite_chestplate</div>`);
      }
    } else {
      lines.push(`<div class="tt-line tt-yellow">${es ? "Estrella del Nether" : "Nether Star"}</div>`);
      lines.push(`<div class="tt-line tt-grad-gold">${es ? "Núcleo radiante del Wither." : "Radiant core dropped by the Wither."}</div>`);
      if (shift) {
        lines.push(`<div class="tt-line tt-gold">${es ? "Detalles:" : "Details:"}</div>`);
        lines.push(`<div class="tt-line tt-gray"> • ${es ? "Usada para crear un Faro." : "Used to craft a Beacon."}</div>`);
      } else {
        lines.push(`<div class="tt-line tt-darkgray">${es ? "Mantén [SHIFT] para detalles" : "Hold [SHIFT] for details"}</div>`);
      }
      if (ctrl) {
        lines.push(`<div class="tt-line tt-aqua">${es ? "Información técnica:" : "Technical Info:"}</div>`);
        lines.push(`<div class="tt-line tt-gray">  ID: minecraft:nether_star</div>`);
        lines.push(`<div class="tt-line tt-gray">  Max Stack: 64</div>`);
      } else {
        lines.push(`<div class="tt-line tt-darkgray">${es ? "Mantén [CTRL] para info técnica" : "Hold [CTRL] for technical info"}</div>`);
      }
    }

    tt.innerHTML = lines.join("");
  }

  function renderCode() {
    $("codeDisplay").querySelector("code").textContent = CODE_SNIPPETS[state.codeTab];
  }

  // Event wiring
  $("langToggle").onclick = () => {
    state.lang = state.lang === "en" ? "es" : "en";
    applyI18n();
  };

  $("modBorders").onchange = (e) => {
    state.borders = e.target.checked;
    e.target.closest(".module-card").classList.toggle("selected", state.borders);
    renderDownloads();
  };

  $("modCompare").onchange = (e) => {
    state.compare = e.target.checked;
    e.target.closest(".module-card").classList.toggle("selected", state.compare);
    renderDownloads();
  };

  document.querySelectorAll(".item-chip").forEach((chip) => {
    chip.onclick = () => {
      document.querySelectorAll(".item-chip").forEach((c) => c.classList.remove("active"));
      chip.classList.add("active");
      state.simItem = chip.dataset.item;
      renderSimulator();
    };
  });

  ["simBorders", "simCompare", "simShift", "simCtrl"].forEach((id) => {
    $(id).onchange = renderSimulator;
  });

  document.querySelectorAll(".code-tab").forEach((tab) => {
    tab.onclick = () => {
      document.querySelectorAll(".code-tab").forEach((b) => b.classList.remove("active"));
      tab.classList.add("active");
      state.codeTab = tab.dataset.tab;
      renderCode();
    };
  });

  $("copyCodeBtn").onclick = async () => {
    try {
      await navigator.clipboard.writeText(CODE_SNIPPETS[state.codeTab]);
      $("copyCodeBtn").textContent = t("api.copied");
      setTimeout(() => { $("copyCodeBtn").textContent = t("api.copy"); }, 1400);
    } catch (_) {}
  };

  // Lightbox
  const lb = $("lightbox");
  document.querySelectorAll(".shot-card").forEach((card) => {
    card.onclick = () => {
      $("lightboxImg").src = card.dataset.full;
      lb.hidden = false;
    };
  });
  $("lightboxClose").onclick = () => { lb.hidden = true; };
  lb.onclick = (e) => { if (e.target === lb) lb.hidden = true; };

  // Init
  renderPills();
  renderCode();
  applyI18n();
})();
