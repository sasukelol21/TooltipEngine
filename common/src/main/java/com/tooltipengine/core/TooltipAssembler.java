package com.tooltipengine.core;

import com.tooltipengine.api.TooltipEngine;
import com.tooltipengine.api.TooltipEntry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Shared client-side tooltip assembly logic used by NeoForge, Fabric, and Forge hooks.
 * Author: sasukelol21
 */
public final class TooltipAssembler {

    private TooltipAssembler() {}

    public static void appendTooltip(ItemStack stack, List<Component> lines) {
        TooltipEntry entry = TooltipEngine.getEntry(stack);
        if (entry == null) return;

        Minecraft mc = Minecraft.getInstance();
        String lang = (mc != null && mc.getLanguageManager() != null)
                ? mc.getLanguageManager().getSelected()
                : "en_us";

        boolean shift = Screen.hasShiftDown();
        boolean ctrl = Screen.hasControlDown();

        // 1. Always-visible summary lines
        List<String> summary = entry.resolveSummary(lang);
        for (String line : summary) {
            lines.add(GradientTextParser.parse(line));
        }

        // 2. Shift-expandable details & stats
        if (entry.hasShiftContent()) {
            if (shift) {
                lines.add(Component.translatable("tooltipengine.header.details").withStyle(ChatFormatting.GOLD));
                for (String line : entry.resolveShift(lang)) {
                    lines.add(GradientTextParser.parse(line));
                }
                for (TooltipEntry.StatLine st : entry.getStats()) {
                    lines.add(GradientTextParser.parse("&8• &7" + st.label() + ": <" + st.colorHex() + ">" + st.value()));
                }
            } else {
                lines.add(Component.translatable("tooltipengine.hint.shift").withStyle(ChatFormatting.DARK_GRAY));
            }
        }

        // 3. Ctrl-expandable technical inspector
        if (entry.hasCtrlContent()) {
            if (ctrl) {
                lines.add(Component.translatable("tooltipengine.header.technical").withStyle(ChatFormatting.AQUA));
                for (String line : entry.resolveCtrl(lang)) {
                    lines.add(GradientTextParser.parse(line));
                }
                if (entry.isTechInspectorEnabled()) {
                    String id = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
                    lines.add(Component.literal("  ID: " + id).withStyle(ChatFormatting.GRAY));
                    lines.add(Component.translatable("tooltipengine.tech.max_stack", stack.getMaxStackSize()).withStyle(ChatFormatting.GRAY));
                    if (stack.isDamageableItem()) {
                        int remaining = stack.getMaxDamage() - stack.getDamageValue();
                        lines.add(Component.translatable("tooltipengine.tech.durability", remaining, stack.getMaxDamage()).withStyle(ChatFormatting.GRAY));
                    }
                }
            } else {
                lines.add(Component.translatable("tooltipengine.hint.ctrl").withStyle(ChatFormatting.DARK_GRAY));
            }
        }
    }
}
