package com.tooltipengine.fabric;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.tooltipengine.api.TooltipEngine;
import com.tooltipengine.core.TooltipAssembler;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;

/**
 * Fabric client entrypoint for TooltipEngine (1.21.1 - 26.4.1+).
 * Author: sasukelol21
 */
public final class TooltipEngineFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        TooltipEngine.reloadJson(FabricLoader.getInstance().getConfigDir());

        ItemTooltipCallback.EVENT.register((stack, context, type, lines) ->
                TooltipAssembler.appendTooltip(stack, lines));

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(
                        LiteralArgumentBuilder.<FabricClientCommandSource>literal("tooltipengine")
                                .then(LiteralArgumentBuilder.<FabricClientCommandSource>literal("reload").executes(ctx -> {
                                    int count = TooltipEngine.reloadJson(FabricLoader.getInstance().getConfigDir());
                                    ctx.getSource().sendFeedback(Component.translatable(
                                            "tooltipengine.command.reloaded",
                                            count, TooltipEngine.getCodeEntryCount()
                                    ));
                                    return Command.SINGLE_SUCCESS;
                                }))
                ));
    }
}
