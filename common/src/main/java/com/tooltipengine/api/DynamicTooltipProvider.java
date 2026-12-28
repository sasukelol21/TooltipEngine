package com.tooltipengine.api;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Functional provider that dynamically appends tooltip lines to any ItemStack at render time
 * (e.g. live equipment comparison, durability bars, enchant info).
 * Author: sasukelol21
 */
@FunctionalInterface
public interface DynamicTooltipProvider {
    void append(ItemStack stack, List<Component> lines, boolean shiftDown, boolean ctrlDown);
}
