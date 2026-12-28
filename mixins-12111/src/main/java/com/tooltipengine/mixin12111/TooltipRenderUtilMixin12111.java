package com.tooltipengine.mixin12111;

import com.tooltipengine.api.BorderStyle;
import com.tooltipengine.api.TooltipEngine;
import com.tooltipengine.core.TooltipRenderContext26;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.TooltipRenderUtil;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Renders TooltipEngine custom ARGB border & background gradients on Minecraft 1.21.11
 * (NeoForge & Fabric).
 * Author: sasukelol21
 */
@Mixin(TooltipRenderUtil.class)
public abstract class TooltipRenderUtilMixin12111 {

    @Inject(method = "renderTooltipBackground(Lnet/minecraft/client/gui/GuiGraphics;IIIILnet/minecraft/resources/Identifier;)V",
            at = @At("HEAD"), cancellable = true, require = 0)
    private static void tooltipengine$renderCustomBorder12111(GuiGraphics gui, int x, int y, int width, int height, Identifier styleId, CallbackInfo ci) {
        ItemStack stack = TooltipRenderContext26.consume();
        if (stack == null || stack.isEmpty()) return;

        BorderStyle style = TooltipEngine.resolveBorder(stack);
        if (style == null) return;

        int left = x - 3;
        int top = y - 3;
        int totalW = width + 6;
        int totalH = height + 6;

        int bgTop = style.backgroundStart();
        int bgBot = style.backgroundEnd();
        int borderTop = style.borderStart();
        int borderBot = style.borderEnd();

        gui.fillGradient(left, top - 1, left + totalW, top, bgTop, bgTop);
        gui.fillGradient(left, top + totalH, left + totalW, top + totalH + 1, bgBot, bgBot);
        gui.fillGradient(left, top, left + totalW, top + totalH, bgTop, bgBot);
        gui.fillGradient(left - 1, top, left, top + totalH, bgTop, bgBot);
        gui.fillGradient(left + totalW, top, left + totalW + 1, top + totalH, bgTop, bgBot);

        gui.fillGradient(left, top + 1, left + 1, top + totalH - 1, borderTop, borderBot);
        gui.fillGradient(left + totalW - 1, top + 1, left + totalW, top + totalH - 1, borderTop, borderBot);
        gui.fillGradient(left, top, left + totalW, top + 1, borderTop, borderTop);
        gui.fillGradient(left, top + totalH - 1, left + totalW, top + totalH, borderBot, borderBot);

        ci.cancel();
    }
}
