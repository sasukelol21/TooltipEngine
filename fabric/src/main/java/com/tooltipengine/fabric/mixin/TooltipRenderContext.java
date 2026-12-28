package com.tooltipengine.fabric.mixin;

import net.minecraft.world.item.ItemStack;

/**
 * Holds the currently hovered ItemStack during tooltip rendering on Fabric.
 * Author: sasukelol21
 */
public final class TooltipRenderContext {
    private static final ThreadLocal<ItemStack> CURRENT_STACK = new ThreadLocal<>();

    private TooltipRenderContext() {}

    public static void set(ItemStack stack) {
        CURRENT_STACK.set(stack);
    }

    public static ItemStack get() {
        return CURRENT_STACK.get();
    }

    public static void clear() {
        CURRENT_STACK.remove();
    }
}
