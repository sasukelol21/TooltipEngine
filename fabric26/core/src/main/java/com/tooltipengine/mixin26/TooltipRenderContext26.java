package com.tooltipengine.mixin26;

import net.minecraft.world.item.ItemStack;

/**
 * Stores the hovered ItemStack queued for deferred tooltip rendering in Minecraft 26.3 - 26.4.1.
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
        // Safety guard against stale references if a tooltip was queued but never drawn
        if (System.currentTimeMillis() - pendingTimeMs > 250L) return null;
        return stack;
    }
}
