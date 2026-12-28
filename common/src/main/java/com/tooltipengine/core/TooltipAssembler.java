package com.tooltipengine.core;

import com.tooltipengine.api.DynamicTooltipProvider;
import com.tooltipengine.api.TooltipEngine;
import com.tooltipengine.api.TooltipEntry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.lang.reflect.Method;
import java.util.List;

/**
 * Shared client-side tooltip assembly logic used by NeoForge, Fabric, and Forge hooks (1.21.1 - 1.21.11+).
 * Author: sasukelol21
 */
public final class TooltipAssembler {

    private TooltipAssembler() {}

    public static void appendTooltip(ItemStack stack, List<Component> lines) {
        if (stack == null || stack.isEmpty()) return;

        // Capture stack for MC 26.3-26.4.1 deferred tooltip background rendering
        // (covers AbstractContainerScreen, Creative, JEI, REI, EMI, and all modded screens)
        TooltipRenderContext26.setNextStack(stack);

        Minecraft mc = Minecraft.getInstance();
        boolean shift = isShiftDown(mc);
        boolean ctrl = isControlDown(mc);

        TooltipEntry entry = TooltipEngine.getEntry(stack);
        if (entry != null) {
            String lang = (mc != null && mc.getLanguageManager() != null)
                    ? mc.getLanguageManager().getSelected()
                    : "en_us";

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

        // 4. Dynamic addon providers (run on every item, even without a static TooltipEntry)
        for (DynamicTooltipProvider provider : TooltipEngine.getDynamicProviders()) {
            try {
                provider.append(stack, lines, shift, ctrl);
            } catch (Throwable ignored) {}
        }
    }

    private static long getWindowHandle(Minecraft mc) {
        if (mc == null || mc.getWindow() == null) return 0L;
        try {
            Method m = mc.getWindow().getClass().getMethod("getWindow");
            Object res = m.invoke(mc.getWindow());
            if (res instanceof Long h) return h;
        } catch (Throwable ignored) {}
        try {
            Method m = mc.getWindow().getClass().getMethod("handle");
            Object res = m.invoke(mc.getWindow());
            if (res instanceof Long h) return h;
        } catch (Throwable ignored) {}
        return 0L;
    }

    private static Method glfwGetKeyMethod;
    private static boolean glfwLookedUp = false;

    private static boolean isKeyPressed(long handle, int keyCode) {
        if (handle == 0L) return false;
        try {
            if (!glfwLookedUp) {
                glfwLookedUp = true;
                Class<?> glfw = Class.forName("org.lwjgl.glfw.GLFW");
                glfwGetKeyMethod = glfw.getMethod("glfwGetKey", long.class, int.class);
            }
            if (glfwGetKeyMethod != null) {
                return ((Integer) glfwGetKeyMethod.invoke(null, handle, keyCode)) == 1;
            }
        } catch (Throwable ignored) {}
        return false;
    }

    private static boolean isShiftDown(Minecraft mc) {
        long handle = getWindowHandle(mc);
        // GLFW_KEY_LEFT_SHIFT = 340, GLFW_KEY_RIGHT_SHIFT = 344
        return isKeyPressed(handle, 340) || isKeyPressed(handle, 344);
    }

    private static boolean isControlDown(Minecraft mc) {
        long handle = getWindowHandle(mc);
        // LEFT_CONTROL=341, RIGHT_CONTROL=345, LEFT_SUPER=343, RIGHT_SUPER=347
        return isKeyPressed(handle, 341) || isKeyPressed(handle, 345)
                || isKeyPressed(handle, 343) || isKeyPressed(handle, 347);
    }
}
