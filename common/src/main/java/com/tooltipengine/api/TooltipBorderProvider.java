package com.tooltipengine.api;

import net.minecraft.world.item.ItemStack;

/**
 * Functional provider that dynamically resolves custom tooltip border/background colors
 * for any ItemStack without modifying its text lines.
 * Return null to fall through to the next provider or vanilla rendering.
 * Author: sasukelol21
 */
@FunctionalInterface
public interface TooltipBorderProvider {
    BorderStyle resolve(ItemStack stack);
}
