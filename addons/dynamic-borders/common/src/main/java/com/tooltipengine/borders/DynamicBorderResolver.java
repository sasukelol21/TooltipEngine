package com.tooltipengine.borders;

import com.tooltipengine.api.BorderStyle;
import com.tooltipengine.api.TooltipEngine;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.DyedItemColor;

import java.lang.reflect.Method;
import java.util.Locale;

/**
 * TooltipEngine: Dynamic Borders
 * Purely visual border/frame colorizer for ALL items (vanilla & modded).
 * Keeps 100% vanilla tooltip descriptions untouched — zero extra text lines.
 * Author: sasukelol21 (https://modrinth.com/user/sasukelol21)
 */
public final class DynamicBorderResolver {

    public static final String MOD_ID = "tooltipengine_borders";
    private static boolean registered = false;

    private DynamicBorderResolver() {}

    public static void init() {
        if (registered) return;
        registered = true;
        TooltipEngine.registerBorderProvider(DynamicBorderResolver::resolve);
    }

    public static BorderStyle resolve(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return null;

        // 1. Potions & tipped arrows -> exact potion color gradient
        PotionContents potion = stack.get(DataComponents.POTION_CONTENTS);
        if (potion != null) {
            int rgb = potion.getColor() & 0x00FFFFFF;
            return fromSingleColor(rgb);
        }

        // 2. Dyed leather / wolf armor -> exact dye color gradient
        DyedItemColor dyed = stack.get(DataComponents.DYED_COLOR);
        if (dyed != null) {
            int rgb = dyed.rgb() & 0x00FFFFFF;
            return fromSingleColor(rgb);
        }

        // 3. Spawn eggs -> mob primary & secondary egg colors (reflection-safe across 1.21.1 - 26.4.1)
        BorderStyle eggStyle = tryResolveSpawnEgg(stack);
        if (eggStyle != null) {
            return eggStyle;
        }

        String fullId = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString().toLowerCase(Locale.ROOT);
        int colon = fullId.indexOf(':');
        String path = colon >= 0 ? fullId.substring(colon + 1) : fullId;

        BorderStyle base = resolveByItemIdentity(path, stack);

        // 4. Subtle arcane violet tint on the bottom edge when enchanted
        if (stack.isEnchanted()) {
            int newEnd = lerpArgb(base.borderEnd(), 0xFFC066FF, 0.45f);
            int newBg = lerpArgb(base.backgroundEnd(), 0xF014081E, 0.40f);
            return new BorderStyle(base.borderStart(), newEnd, base.backgroundStart(), newBg);
        }

        return base;
    }

    private static BorderStyle resolveByItemIdentity(String p, ItemStack stack) {
        // Iconic rare/epic items first
        if (containsAny(p, "nether_star", "totem_of_undying", "enchanted_golden_apple", "golden_apple", "beacon")) {
            return style(0xFFFFE566, 0xFFFF8800, 0xF0181205);
        }
        if (containsAny(p, "dragon_egg", "dragon_breath", "dragon_head", "elytra")) {
            return style(0xFFE879F9, 0xFF7E22CE, 0xF015091C);
        }
        if (containsAny(p, "mace", "heavy_core", "breeze_rod", "wind_charge")) {
            return style(0xFFCBD5E1, 0xFF7C3AED, 0xF010121A);
        }
        if (containsAny(p, "trident", "heart_of_the_sea", "nautilus", "prismarine", "conduit", "sea_lantern")) {
            return style(0xFF5EEAD4, 0xFF0F766E, 0xF0081618);
        }

        // Core metals & gems (works with vanilla + most modded ores/gear)
        if (containsAny(p, "netherite")) {
            return style(0xFFC27C70, 0xFF4A2E38, 0xF0140D10);
        }
        if (containsAny(p, "diamond")) {
            return style(0xFF55FFFF, 0xFF0088CC, 0xF008141A);
        }
        if (containsAny(p, "emerald")) {
            return style(0xFF50FF8A, 0xFF009944, 0xF008160E);
        }
        if (containsAny(p, "gold", "golden", "gilded", "bell", "clock")) {
            return style(0xFFFFE047, 0xFFD97706, 0xF0181206);
        }
        if (containsAny(p, "copper", "lightning_rod", "spyglass")) {
            if (containsAny(p, "oxidized", "weathered")) {
                return style(0xFF5EEAD4, 0xFF2D7A6E, 0xF00A1614);
            }
            return style(0xFFEF8A57, 0xFF9A4424, 0xF018100B);
        }
        if (containsAny(p, "amethyst", "purpur", "shulker", "chorus", "crying_obsidian")) {
            return style(0xFFD88CFF, 0xFF7C3AED, 0xF0140A1C);
        }
        if (containsAny(p, "sculk", "echo_shard", "recovery_compass", "disc_fragment")) {
            return style(0xFF22D3EE, 0xFF0B3B49, 0xF0061216);
        }
        if (containsAny(p, "ender", "end_stone", "end_rod", "end_crystal")) {
            return style(0xFF2DD4BF, 0xFF6B21A8, 0xF00B1218);
        }
        if (containsAny(p, "redstone", "ruby", "crimson", "tnt", "repeater", "comparator")) {
            return style(0xFFFF5555, 0xFF990022, 0xF01A080A);
        }
        if (containsAny(p, "lapis", "sapphire", "cobalt")) {
            return style(0xFF4D94FF, 0xFF1E3A8A, 0xF008101C);
        }
        if (containsAny(p, "blaze", "magma", "lava", "fire_charge", "flint_and_steel", "campfire", "soul_lantern", "torch", "lantern", "nether_brick", "netherrack")) {
            if (p.contains("soul")) {
                return style(0xFF38BDF8, 0xFF0369A1, 0xF008121A);
            }
            return style(0xFFFF9933, 0xFFCC2200, 0xF01A0C06);
        }
        if (containsAny(p, "iron", "chainmail", "steel", "silver", "titanium", "anvil", "cauldron", "hopper", "shears", "bucket", "compass", "minecart", "rail", "shield")) {
            return style(0xFFE2E8F0, 0xFF64748B, 0xF0111318);
        }
        if (containsAny(p, "obsidian")) {
            return style(0xFF7E57C2, 0xFF261838, 0xF0100A16);
        }
        if (containsAny(p, "quartz", "calcite", "bone", "paper", "book", "feather", "ghast_tear", "sugar", "milk", "egg")) {
            return style(0xFFF5F0E6, 0xFF9E988E, 0xF0141311);
        }
        if (containsAny(p, "ice", "snow", "frost")) {
            return style(0xFFE0F7FF, 0xFF60A5FA, 0xF00B131A);
        }
        if (containsAny(p, "honey", "glowstone", "amber", "ochre", "sponge", "hay", "wheat")) {
            return style(0xFFFCD34D, 0xFFB45309, 0xF0171206);
        }
        if (containsAny(p, "slime", "moss", "bamboo", "vine", "kelp", "lily_pad", "leaves", "sapling", "grass", "fern", "cactus", "sugar_cane", "azalea", "seed")) {
            return style(0xFF84CC16, 0xFF15803D, 0xF00A140A);
        }
        if (containsAny(p, "cherry", "pink_petals", "spore_blossom")) {
            return style(0xFFF9A8D4, 0xFFBE185D, 0xF0180D14);
        }

        // 16 vanilla dye/color families (wool, glass, concrete, terracotta, candles, beds, banners, dyes)
        BorderStyle dyeStyle = resolveByColorPrefix(p);
        if (dyeStyle != null) return dyeStyle;

        // Wood & botanicals
        if (containsAny(p, "oak", "spruce", "birch", "jungle", "acacia", "mangrove", "warped", "wood", "log", "planks", "stick", "chest", "barrel", "crafting_table", "lectern", "bookshelf", "boat", "bow", "crossbow", "fishing_rod", "ladder", "sign", "door", "fence")) {
            if (p.contains("warped")) {
                return style(0xFF2DD4BF, 0xFF115E59, 0xF0081515);
            }
            return style(0xFFC69C6D, 0xFF6B4423, 0xF015100B);
        }

        // Stone & earth
        if (containsAny(p, "deepslate", "blackstone", "basalt", "coal", "charcoal", "flint")) {
            return style(0xFF6B7280, 0xFF27272A, 0xF00E0E11);
        }
        if (containsAny(p, "stone", "cobble", "andesite", "diorite", "granite", "tuff", "gravel", "clay", "brick", "furnace", "dispenser", "dropper", "piston", "observer")) {
            return style(0xFF9CA3AF, 0xFF4B5563, 0xF0121316);
        }
        if (containsAny(p, "sand", "dirt", "mud", "podzol", "mycelium", "soul_sand", "terracotta", "leather", "saddle")) {
            return style(0xFFD6B588, 0xFF7C5836, 0xF015110C);
        }

        // Food items
        if (stack.has(DataComponents.FOOD)) {
            return style(0xFFFBBF24, 0xFF9A3412, 0xF0171009);
        }

        // Fallback by vanilla rarity
        Rarity rarity = stack.getRarity();
        return switch (rarity) {
            case EPIC -> style(0xFFE879F9, 0xFF7E22CE, 0xF015091C);
            case RARE -> style(0xFF38BDF8, 0xFF0369A1, 0xF008121A);
            case UNCOMMON -> style(0xFFFDE047, 0xFFCA8A04, 0xF0161408);
            default -> style(0xFF94A3B8, 0xFF3B4454, 0xF00F1016);
        };
    }

    private static BorderStyle resolveByColorPrefix(String p) {
        if (p.startsWith("white_") || p.endsWith("_white")) return style(0xFFF8FAFC, 0xFF94A3B8, 0xF0141518);
        if (p.startsWith("orange_") || p.endsWith("_orange")) return style(0xFFFB923C, 0xFFC2410C, 0xF0181008);
        if (p.startsWith("magenta_") || p.endsWith("_magenta")) return style(0xFFE879F9, 0xFFA21CAF, 0xF0170A18);
        if (p.startsWith("light_blue_") || p.endsWith("_light_blue")) return style(0xFF7DD3FC, 0xFF0284C7, 0xF008131A);
        if (p.startsWith("yellow_") || p.endsWith("_yellow")) return style(0xFFFDE047, 0xFFCA8A04, 0xF0171407);
        if (p.startsWith("lime_") || p.endsWith("_lime")) return style(0xFFA3E635, 0xFF4D7C0F, 0xF00E1608);
        if (p.startsWith("pink_") || p.endsWith("_pink")) return style(0xFFF472B6, 0xFFBE185D, 0xF0180B12);
        if (p.startsWith("light_gray_") || p.endsWith("_light_gray")) return style(0xFFD1D5DB, 0xFF6B7280, 0xF0121315);
        if (p.startsWith("gray_") || p.endsWith("_gray")) return style(0xFF9CA3AF, 0xFF374151, 0xF0101114);
        if (p.startsWith("cyan_") || p.endsWith("_cyan")) return style(0xFF22D3EE, 0xFF0E7490, 0xF0081417);
        if (p.startsWith("purple_") || p.endsWith("_purple")) return style(0xFFC084FC, 0xFF6B21A8, 0xF0140A1A);
        if (p.startsWith("blue_") || p.endsWith("_blue")) return style(0xFF60A5FA, 0xFF1D4ED8, 0xF008101B);
        if (p.startsWith("brown_") || p.endsWith("_brown")) return style(0xFFB4825A, 0xFF5C3A21, 0xF0140F0B);
        if (p.startsWith("green_") || p.endsWith("_green")) return style(0xFF4ADE80, 0xFF15803D, 0xF008150C);
        if (p.startsWith("red_") || p.endsWith("_red")) return style(0xFFF87171, 0xFFB91C1C, 0xF0190909);
        if (p.startsWith("black_") || p.endsWith("_black")) return style(0xFF64748B, 0xFF1E293B, 0xF00A0B0E);
        return null;
    }

    private static boolean containsAny(String haystack, String... needles) {
        for (String n : needles) {
            if (haystack.contains(n)) return true;
        }
        return false;
    }

    private static BorderStyle style(int borderStart, int borderEnd, int bg) {
        return new BorderStyle(borderStart, borderEnd, bg, bg);
    }

    private static BorderStyle fromSingleColor(int rgb) {
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;

        int topR = Math.min(255, (int) (r * 1.15f + 24));
        int topG = Math.min(255, (int) (g * 1.15f + 24));
        int topB = Math.min(255, (int) (b * 1.15f + 24));

        int botR = Math.max(0, (int) (r * 0.55f));
        int botG = Math.max(0, (int) (g * 0.55f));
        int botB = Math.max(0, (int) (b * 0.55f));

        int top = 0xFF000000 | (topR << 16) | (topG << 8) | topB;
        int bot = 0xFF000000 | (botR << 16) | (botG << 8) | botB;
        int bg = makeTintedBackground(rgb);
        return new BorderStyle(top, bot, bg, bg);
    }

    private static int makeTintedBackground(int rgb) {
        int r = Math.min(28, ((rgb >> 16) & 0xFF) / 9 + 6);
        int g = Math.min(28, ((rgb >> 8) & 0xFF) / 9 + 6);
        int b = Math.min(28, (rgb & 0xFF) / 9 + 8);
        return 0xF0000000 | (r << 16) | (g << 8) | b;
    }

    private static BorderStyle tryResolveSpawnEgg(ItemStack stack) {
        try {
            Object item = stack.getItem();
            if (!item.getClass().getSimpleName().contains("SpawnEgg")) return null;
            Method getColor = item.getClass().getMethod("getColor", int.class);
            int c0 = ((Integer) getColor.invoke(item, 0)) & 0x00FFFFFF;
            int c1 = ((Integer) getColor.invoke(item, 1)) & 0x00FFFFFF;
            int top = 0xFF000000 | c0;
            int bot = 0xFF000000 | c1;
            int bg = makeTintedBackground(c0);
            return new BorderStyle(top, bot, bg, bg);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static int lerpArgb(int a, int b, float t) {
        int aA = (a >>> 24) & 0xFF, aR = (a >> 16) & 0xFF, aG = (a >> 8) & 0xFF, aB = a & 0xFF;
        int bA = (b >>> 24) & 0xFF, bR = (b >> 16) & 0xFF, bG = (b >> 8) & 0xFF, bB = b & 0xFF;
        int oA = Math.round(aA + (bA - aA) * t);
        int oR = Math.round(aR + (bR - aR) * t);
        int oG = Math.round(aG + (bG - aG) * t);
        int oB = Math.round(aB + (bB - aB) * t);
        return (oA << 24) | (oR << 16) | (oG << 8) | oB;
    }
}
