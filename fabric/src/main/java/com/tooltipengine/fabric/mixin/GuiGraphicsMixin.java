package com.tooltipengine.fabric.mixin;

import com.tooltipengine.core.TooltipRenderContext26;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Captures ItemStack tooltips and clears context on plain text tooltips on MC 1.21.1.
 * AbstractContainerScreen / JEI / EMI stacks are also captured via TooltipAssembler.appendTooltip.
 * Author: sasukelol21
 */
@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {

    @Inject(method = "renderTooltip(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V",
            at = @At("HEAD"), require = 0)
    private void tooltipengine$captureStack(Font font, ItemStack stack, int mouseX, int mouseY, CallbackInfo ci) {
        TooltipRenderContext26.setNextStack(stack);
    }

    @Inject(method = "renderTooltip(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;II)V",
            at = @At("HEAD"), require = 0)
    private void tooltipengine$clearPlainText(Font font, Component text, int mouseX, int mouseY, CallbackInfo ci) {
        TooltipRenderContext26.clear();
    }
}
