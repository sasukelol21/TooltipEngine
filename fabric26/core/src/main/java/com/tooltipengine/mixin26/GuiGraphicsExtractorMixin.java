package com.tooltipengine.mixin26;

import com.tooltipengine.core.TooltipRenderContext26;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Captures the hovered ItemStack when GuiGraphicsExtractor schedules a deferred tooltip in MC 26.3 - 26.4.1.
 * Author: sasukelol21
 */
@Mixin(GuiGraphicsExtractor.class)
public abstract class GuiGraphicsExtractorMixin {

    @Inject(method = "setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V",
            at = @At("HEAD"), require = 0)
    private void tooltipengine$captureItem(Font font, ItemStack stack, int x, int y, CallbackInfo ci) {
        TooltipRenderContext26.setNextStack(stack);
    }

    @Inject(method = "setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;II)V",
            at = @At("HEAD"), require = 0)
    private void tooltipengine$captureItemPositioned(Font font, ItemStack stack, ClientTooltipPositioner pos, int x, int y, CallbackInfo ci) {
        TooltipRenderContext26.setNextStack(stack);
    }

    @Inject(method = "setTooltipForNextFrame(Lnet/minecraft/network/chat/Component;II)V",
            at = @At("HEAD"), require = 0)
    private void tooltipengine$clearOnPlainText(Component text, int x, int y, CallbackInfo ci) {
        TooltipRenderContext26.clear();
    }

    @Inject(method = "setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;II)V",
            at = @At("HEAD"), require = 0)
    private void tooltipengine$clearOnFontText(Font font, Component text, int x, int y, CallbackInfo ci) {
        TooltipRenderContext26.clear();
    }

    @Inject(method = "setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IILnet/minecraft/resources/Identifier;)V",
            at = @At("HEAD"), require = 0)
    private void tooltipengine$clearOnFontStyledText(Font font, Component text, int x, int y, net.minecraft.resources.Identifier style, CallbackInfo ci) {
        TooltipRenderContext26.clear();
    }
}
