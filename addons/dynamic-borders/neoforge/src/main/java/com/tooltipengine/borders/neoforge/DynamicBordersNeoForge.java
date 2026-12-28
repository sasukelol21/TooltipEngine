package com.tooltipengine.borders.neoforge;

import com.tooltipengine.borders.DynamicBorderResolver;
import net.neoforged.fml.common.Mod;

@Mod(DynamicBorderResolver.MOD_ID)
public final class DynamicBordersNeoForge {
    public DynamicBordersNeoForge() {
        DynamicBorderResolver.init();
    }
}
