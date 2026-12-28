package com.tooltipengine.borders.fabric;

import com.tooltipengine.borders.DynamicBorderResolver;
import net.fabricmc.api.ClientModInitializer;

public final class DynamicBordersFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DynamicBorderResolver.init();
    }
}
