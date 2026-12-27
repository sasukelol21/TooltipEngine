package com.tooltipengine.neoforge;

import com.mojang.brigadier.Command;
import com.tooltipengine.api.TooltipEngine;
import com.tooltipengine.api.TooltipEntry;
import com.tooltipengine.core.TooltipAssembler;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

/**
 * NeoForge entrypoint for TooltipEngine (1.21.1+).
 * Author: sasukelol21
 */
@Mod(TooltipEngine.MOD_ID)
public final class TooltipEngineNeoForge {

    public TooltipEngineNeoForge() {
        TooltipEngine.reloadJson(FMLPaths.CONFIGDIR.get());
    }

    @EventBusSubscriber(modid = TooltipEngine.MOD_ID, value = Dist.CLIENT)
    public static final class ClientEvents {

        @SubscribeEvent
        public static void onItemTooltip(ItemTooltipEvent event) {
            TooltipAssembler.appendTooltip(event.getItemStack(), event.getToolTip());
        }

        @SubscribeEvent
        public static void onTooltipColor(RenderTooltipEvent.Color event) {
            TooltipEntry entry = TooltipEngine.getEntry(event.getItemStack());
            if (entry == null) return;
            if (entry.getBorderStart() != null) event.setBorderStart(entry.getBorderStart());
            if (entry.getBorderEnd() != null) event.setBorderEnd(entry.getBorderEnd());
            if (entry.getBackgroundColor() != null) {
                event.setBackgroundStart(entry.getBackgroundColor());
                event.setBackgroundEnd(entry.getBackgroundColor());
            }
        }

        @SubscribeEvent
        public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
            event.getDispatcher().register(
                    Commands.literal("tooltipengine")
                            .then(Commands.literal("reload").executes(ctx -> {
                                int count = TooltipEngine.reloadJson(FMLPaths.CONFIGDIR.get());
                                ctx.getSource().sendSuccess(() -> Component.translatable(
                                        "tooltipengine.command.reloaded",
                                        count, TooltipEngine.getCodeEntryCount()
                                ), false);
                                return Command.SINGLE_SUCCESS;
                            }))
            );
        }
    }
}
