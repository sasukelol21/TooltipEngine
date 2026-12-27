package com.tooltipengine.api;

import com.tooltipengine.core.JsonTooltipLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Main public API for TooltipEngine (Multi-Loader: NeoForge, Fabric, Forge).
 * Created by sasukelol21 (https://modrinth.com/user/sasukelol21).
 */
public final class TooltipEngine {

    public static final String MOD_ID = "tooltipengine";
    public static final String VERSION = "1.0.0";

    private static final Map<String, TooltipEntry> CODE_ENTRIES = new ConcurrentHashMap<>();
    private static final Map<String, TooltipEntry> JSON_ENTRIES = new ConcurrentHashMap<>();
    private static Path lastConfigDir;

    private TooltipEngine() {}

    /**
     * Starts a fluent tooltip builder for a Minecraft Item.
     */
    public static TooltipBuilder builder(Item item) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
        return new TooltipBuilder(id.toString());
    }

    /**
     * Starts a fluent tooltip builder for a ResourceLocation (e.g. minecraft:netherite_sword).
     */
    public static TooltipBuilder builder(ResourceLocation itemId) {
        return new TooltipBuilder(itemId.toString());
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
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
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
}
