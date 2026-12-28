package com.tooltipengine.core;

import net.minecraft.world.item.ItemStack;

/**
 * Stores the hovered ItemStack queued for deferred tooltip rendering in Minecraft 26.3 - 26.4.1.
 * Lives outside the mixin package so SpongeMixin allows direct references.
 * Author: sasukelol21
 */
public final class TooltipRenderContext26 {

    private static volatile ItemStack pendingStack;
    private static volatile long pendingTimeMs;

    private TooltipRenderContext26() {}

    public static void setNextStack(ItemStack stack) {
        pendingStack = stack;
        pendingTimeMs = System.currentTimeMillis();
    }

    public static void clear() {
        pendingStack = null;
    }

    public static ItemStack consume() {
        ItemStack stack = pendingStack;
        pendingStack = null;
        if (stack == null || stack.isEmpty()) return null;
        if (System.currentTimeMillis() - pendingTimeMs > 250L) return null;
        return stack;
    }
}
