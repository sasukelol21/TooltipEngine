package com.tooltipengine.borders.forge;

import com.tooltipengine.borders.DynamicBorderResolver;
import net.minecraftforge.fml.common.Mod;

@Mod(DynamicBorderResolver.MOD_ID)
public final class DynamicBordersForge {
    public DynamicBordersForge() {
        DynamicBorderResolver.init();
    }
}
