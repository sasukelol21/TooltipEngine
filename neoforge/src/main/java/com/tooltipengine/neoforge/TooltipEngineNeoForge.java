package com.tooltipengine.neoforge;

import com.mojang.brigadier.Command;
import com.tooltipengine.api.TooltipEngine;
import com.tooltipengine.api.TooltipEntry;
import com.tooltipengine.core.TooltipAssembler;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.lang.reflect.Method;
import java.util.function.Consumer;

/**
 * NeoForge entrypoint for TooltipEngine (compatible with 1.21.1, 1.21.4, and 1.21.11+).
 * Author: sasukelol21
 */
@Mod(TooltipEngine.MOD_ID)
public final class TooltipEngineNeoForge {

    public TooltipEngineNeoForge() {
        TooltipEngine.reloadJson(FMLPaths.CONFIGDIR.get());
        registerLegacyBorderColorHook();
    }

    /**
     * Dynamically hooks RenderTooltipEvent.Color when present (Minecraft 1.21.1),
     * while staying 100% compatible with 1.21.2 - 1.21.11+ where Mojang replaced vertex borders.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerLegacyBorderColorHook() {
        try {
            Class<? extends Event> colorEventClass = (Class<? extends Event>) Class.forName(
                    "net.neoforged.neoforge.client.event.RenderTooltipEvent$Color");
            Method getStack = colorEventClass.getMethod("getItemStack");
            Method setBorderStart = colorEventClass.getMethod("setBorderStart", int.class);
            Method setBorderEnd = colorEventClass.getMethod("setBorderEnd", int.class);
            Method setBgStart = colorEventClass.getMethod("setBackgroundStart", int.class);
            Method setBgEnd = colorEventClass.getMethod("setBackgroundEnd", int.class);

            Consumer listener = event -> {
                try {
                    ItemStack stack = (ItemStack) getStack.invoke(event);
                    TooltipEntry entry = TooltipEngine.getEntry(stack);
                    if (entry == null) return;
                    if (entry.getBorderStart() != null) setBorderStart.invoke(event, entry.getBorderStart());
                    if (entry.getBorderEnd() != null) setBorderEnd.invoke(event, entry.getBorderEnd());
                    if (entry.getBackgroundColor() != null) {
                        setBgStart.invoke(event, entry.getBackgroundColor());
                        setBgEnd.invoke(event, entry.getBackgroundColor());
                    }
                } catch (Throwable ignored) {}
            };
            NeoForge.EVENT_BUS.addListener(colorEventClass, listener);
        } catch (Throwable ignored) {
            // 1.21.2+ uses vanilla tooltip style sprites instead of RenderTooltipEvent.Color
        }
    }

    @EventBusSubscriber(modid = TooltipEngine.MOD_ID, value = Dist.CLIENT)
    public static final class ClientEvents {

        @SubscribeEvent
        public static void onItemTooltip(ItemTooltipEvent event) {
            TooltipAssembler.appendTooltip(event.getItemStack(), event.getToolTip());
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
