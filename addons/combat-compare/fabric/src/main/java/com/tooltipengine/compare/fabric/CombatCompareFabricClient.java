package com.tooltipengine.compare.fabric;

import com.tooltipengine.compare.CombatCompareProvider;
import net.fabricmc.api.ClientModInitializer;

public final class CombatCompareFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CombatCompareProvider.init();
    }
}
