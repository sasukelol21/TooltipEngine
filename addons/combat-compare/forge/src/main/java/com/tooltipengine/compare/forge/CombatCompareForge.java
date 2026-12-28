package com.tooltipengine.compare.forge;

import com.tooltipengine.compare.CombatCompareProvider;
import net.minecraftforge.fml.common.Mod;

@Mod(CombatCompareProvider.MOD_ID)
public final class CombatCompareForge {
    public CombatCompareForge() {
        CombatCompareProvider.init();
    }
}
