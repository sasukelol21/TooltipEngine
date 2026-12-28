package com.tooltipengine.fabric.mixin;

import com.tooltipengine.core.TooltipRenderContext;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Captures the ItemStack being rendered by GuiGraphics.renderTooltip so TooltipRenderUtilMixin
 * can apply TooltipEngine BorderStyle gradients on Fabric 1.21.1.
 * Author: sasukelol21
 */
@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {

    @Inject(method = "renderTooltip(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V", at = @At("HEAD"))
    private void tooltipengine$captureStack(Font font, ItemStack stack, int mouseX, int mouseY, CallbackInfo ci) {
        TooltipRenderContext.set(stack);
    }

    @Inject(method = "renderTooltip(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V", at = @At("RETURN"))
    private void tooltipengine$clearStack(Font font, ItemStack stack, int mouseX, int mouseY, CallbackInfo ci) {
        TooltipRenderContext.clear();
    }
}
