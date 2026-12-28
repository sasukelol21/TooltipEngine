package com.tooltipengine.compare.neoforge;

import com.tooltipengine.compare.CombatCompareProvider;
import net.neoforged.fml.common.Mod;

@Mod(CombatCompareProvider.MOD_ID)
public final class CombatCompareNeoForge {
    public CombatCompareNeoForge() {
        CombatCompareProvider.init();
    }
}
