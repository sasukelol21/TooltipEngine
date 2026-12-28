package com.tooltipengine.forge;

import com.mojang.brigadier.Command;
import com.tooltipengine.api.TooltipEngine;
import com.tooltipengine.api.TooltipEntry;
import com.tooltipengine.core.TooltipAssembler;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;

import java.lang.reflect.Method;
import java.util.function.Consumer;

/**
 * Forge entrypoint for TooltipEngine (compatible with 1.21.1, 1.21.4, and 1.21.11+).
 * Author: sasukelol21
 */
@Mod(TooltipEngine.MOD_ID)
public final class TooltipEngineForge {

    public TooltipEngineForge() {
        TooltipEngine.reloadJson(FMLPaths.CONFIGDIR.get());
        registerLegacyBorderColorHook();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void registerLegacyBorderColorHook() {
        try {
            Class<? extends Event> colorEventClass = (Class<? extends Event>) Class.forName(
                    "net.minecraftforge.client.event.RenderTooltipEvent$Color");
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
            MinecraftForge.EVENT_BUS.addListener(net.minecraftforge.eventbus.api.EventPriority.NORMAL, false, (Class) colorEventClass, listener);
        } catch (Throwable ignored) {}
    }

    @Mod.EventBusSubscriber(modid = TooltipEngine.MOD_ID, value = Dist.CLIENT)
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
