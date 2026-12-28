package com.tooltipengine.api;

import com.tooltipengine.core.JsonTooltipLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Main public API for TooltipEngine (Multi-Loader: NeoForge, Fabric, Forge | 1.21.1 - 1.21.11+).
 * Created by sasukelol21 (https://modrinth.com/user/sasukelol21).
 */
public final class TooltipEngine {

    public static final String MOD_ID = "tooltipengine";
    public static final String VERSION = "1.1.0";

    private static final Map<String, TooltipEntry> CODE_ENTRIES = new ConcurrentHashMap<>();
    private static final Map<String, TooltipEntry> JSON_ENTRIES = new ConcurrentHashMap<>();
    private static final List<DynamicTooltipProvider> DYNAMIC_PROVIDERS = new CopyOnWriteArrayList<>();
    private static final List<TooltipBorderProvider> BORDER_PROVIDERS = new CopyOnWriteArrayList<>();
    private static Path lastConfigDir;

    private TooltipEngine() {}

    /**
     * Starts a fluent tooltip builder for a Minecraft Item.
     */
    public static TooltipBuilder builder(Item item) {
        Object id = BuiltInRegistries.ITEM.getKey(item);
        return new TooltipBuilder(id.toString());
    }

    /**
     * Starts a fluent tooltip builder for a string item ID (e.g. "mymod:arcane_blade").
     */
    public static TooltipBuilder builder(String itemId) {
        return new TooltipBuilder(itemId);
    }

    public static void registerEntry(String itemId, TooltipEntry entry) {
        if (itemId == null || entry == null) return;
        CODE_ENTRIES.put(itemId.toLowerCase(Locale.ROOT), entry);
    }

    public static void registerJsonEntry(String itemId, TooltipEntry entry) {
        if (itemId == null || entry == null) return;
        JSON_ENTRIES.put(itemId.toLowerCase(Locale.ROOT), entry);
    }

    /**
     * Resolves the active TooltipEntry for an ItemStack.
     * JSON overrides (modpack configs) take priority over Java API defaults.
     */
    public static TooltipEntry getEntry(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return null;
        Object id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        String key = id.toString().toLowerCase(Locale.ROOT);
        TooltipEntry json = JSON_ENTRIES.get(key);
        return json != null ? json : CODE_ENTRIES.get(key);
    }

    public static int reloadJson(Path configDir) {
        if (configDir != null) {
            lastConfigDir = configDir;
        }
        if (lastConfigDir == null) return 0;
        JSON_ENTRIES.clear();
        return JsonTooltipLoader.loadAll(lastConfigDir);
    }

    public static int getCodeEntryCount() {
        return CODE_ENTRIES.size();
    }

    public static int getJsonEntryCount() {
        return JSON_ENTRIES.size();
    }

    /**
     * Registers a dynamic tooltip provider executed on every hovered item (even without a static TooltipEntry).
     */
    public static void registerDynamicProvider(DynamicTooltipProvider provider) {
        if (provider != null && !DYNAMIC_PROVIDERS.contains(provider)) {
            DYNAMIC_PROVIDERS.add(provider);
        }
    }

    /**
     * Registers a dynamic border color provider used whenever an item does not have an explicit entry border.
     */
    public static void registerBorderProvider(TooltipBorderProvider provider) {
        if (provider != null && !BORDER_PROVIDERS.contains(provider)) {
            BORDER_PROVIDERS.add(provider);
        }
    }

    public static List<DynamicTooltipProvider> getDynamicProviders() {
        return DYNAMIC_PROVIDERS;
    }

    public static List<TooltipBorderProvider> getBorderProviders() {
        return BORDER_PROVIDERS;
    }

    /**
     * Resolves the effective BorderStyle for an ItemStack.
     * Explicit TooltipEntry borders take priority; otherwise dynamic TooltipBorderProviders are queried in order.
     */
    public static BorderStyle resolveBorder(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return null;

        TooltipEntry entry = getEntry(stack);
        if (entry != null && (entry.getBorderStart() != null || entry.getBorderEnd() != null || entry.getBackgroundColor() != null)) {
            int bStart = entry.getBorderStart() != null ? entry.getBorderStart() : 0x505000FF;
            int bEnd = entry.getBorderEnd() != null ? entry.getBorderEnd() : 0x5028007F;
            int bg = entry.getBackgroundColor() != null ? entry.getBackgroundColor() : 0xF0100010;
            return new BorderStyle(bStart, bEnd, bg, bg);
        }

        for (TooltipBorderProvider provider : BORDER_PROVIDERS) {
            try {
                BorderStyle style = provider.resolve(stack);
                if (style != null) return style;
            } catch (Throwable ignored) {}
        }
        return null;
    }
}
