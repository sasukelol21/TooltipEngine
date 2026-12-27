package com.tooltipenginedemo;

import com.tooltipengine.api.RarityStyle;
import com.tooltipengine.api.TooltipEngine;
import net.minecraft.world.item.Items;
import net.neoforged.fml.common.Mod;

/**
 * Companion test mod demonstrating the TooltipEngine Java API.
 * Registers dynamic, multi-language tooltips with Shift/Ctrl expansion and custom borders.
 * Author: sasukelol21
 */
@Mod(TooltipEngineDemoMod.MOD_ID)
public final class TooltipEngineDemoMod {

    public static final String MOD_ID = "tooltipenginedemo";

    public TooltipEngineDemoMod() {
        registerDemoTooltips();
    }

    private static void registerDemoTooltips() {
        // 1. Arcane Rarity Example: Diamond Sword
        TooltipEngine.builder(Items.DIAMOND_SWORD)
                .rarity(RarityStyle.ARCANE)
                .summaryLocalized("en_us", "<gradient:#00F2FE:#8E2DE2>Crystalline blade tested with TooltipEngine.</gradient>")
                .summaryLocalized("es_es", "<gradient:#00F2FE:#8E2DE2>Hoja cristalina probada con TooltipEngine.</gradient>")
                .onShiftLocalized("en_us",
                        "&7Demonstrates multi-language Shift details,",
                        "&7RGB gradients, and custom tooltip borders.")
                .onShiftLocalized("es_es",
                        "&7Demuestra detalles multi-idioma con Shift,",
                        "&7degradados RGB y bordes personalizados.")
                .stat("Rarity", "Arcane", "#00F2FE")
                .stat("Library", "TooltipEngine 1.0.0", "#C471ED")
                .register();

        // 2. Legendary Rarity Example: Nether Star
        TooltipEngine.builder(Items.NETHER_STAR)
                .rarity(RarityStyle.LEGENDARY)
                .summaryLocalized("en_us", "<gradient:#FFD700:#FF5500>Radiant core dropped by the Wither.</gradient>")
                .summaryLocalized("es_es", "<gradient:#FFD700:#FF5500>Nucleo radiante soltado por el Wither.</gradient>")
                .onShiftLocalized("en_us", "&7Used to craft Beacons and endgame relics.")
                .onShiftLocalized("es_es", "&7Se usa para fabricar Faros y reliquias endgame.")
                .stat("Tier", "Legendary", "#FFD700")
                .register();

        // 3. Mythic Rarity Example: Totem of Undying
        TooltipEngine.builder(Items.TOTEM_OF_UNDYING)
                .rarity(RarityStyle.MYTHIC)
                .summaryLocalized("en_us", "<gradient:#FF55AA:#00E5FF>Defies fatal damage when held in either hand.</gradient>")
                .summaryLocalized("es_es", "<gradient:#FF55AA:#00E5FF>Evita la muerte al llevarlo en cualquier mano.</gradient>")
                .onShiftLocalized("en_us", "&7Grants Regeneration II, Absorption II, and Fire Resistance.")
                .onShiftLocalized("es_es", "&7Otorga Regeneracion II, Absorcion II y Resistencia al Fuego.")
                .stat("Type", "Relic", "#FF55AA")
                .register();
    }
}
