package com.tooltipengine.compare;

import com.tooltipengine.api.TooltipEngine;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * TooltipEngine: Armor & Combat Compare
 * Compares hovered weapons, tools, and armor against the player's currently equipped gear,
 * displaying live green/red stat deltas directly in the tooltip.
 * Author: sasukelol21 (https://modrinth.com/user/sasukelol21)
 */
public final class CombatCompareProvider {

    public static final String MOD_ID = "tooltipengine_compare";
    private static final DecimalFormat FMT = new DecimalFormat("0.##", DecimalFormatSymbols.getInstance(Locale.US));
    private static boolean registered = false;

    private CombatCompareProvider() {}

    public static void init() {
        if (registered) return;
        registered = true;
        TooltipEngine.registerDynamicProvider(CombatCompareProvider::append);
    }

    public static void append(ItemStack hovered, List<Component> lines, boolean shiftDown, boolean ctrlDown) {
        if (hovered == null || hovered.isEmpty()) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.player == null) return;
        LocalPlayer player = mc.player;

        EquipmentSlot targetSlot = detectTargetSlot(hovered);
        if (targetSlot == null) return;

        ItemStack equipped = player.getItemBySlot(targetSlot);
        // Do not compare an item against itself (same stack instance in the equipped slot)
        if (hovered == equipped) return;

        GearStats hoveredStats = extractStats(hovered, targetSlot);
        if (!hoveredStats.hasAnyCombatStat()) return;

        GearStats equippedStats = equipped.isEmpty() ? GearStats.empty() : extractStats(equipped, targetSlot);

        List<Component> diffLines = new ArrayList<>();
        boolean isArmor = isArmorSlot(targetSlot);

        if (!isArmor) {
            addDelta(diffLines, hoveredStats.attackDamage - equippedStats.attackDamage,
                    "tooltipengine_compare.stat.attack_damage", "", shiftDown, hoveredStats.hasDamage || equippedStats.hasDamage);
            addDelta(diffLines, hoveredStats.attackSpeed - equippedStats.attackSpeed,
                    "tooltipengine_compare.stat.attack_speed", "", shiftDown, hoveredStats.hasSpeed || equippedStats.hasSpeed);
        } else {
            addDelta(diffLines, hoveredStats.armor - equippedStats.armor,
                    "tooltipengine_compare.stat.armor", "", shiftDown, hoveredStats.armor > 0 || equippedStats.armor > 0);
            addDelta(diffLines, hoveredStats.toughness - equippedStats.toughness,
                    "tooltipengine_compare.stat.toughness", "", shiftDown, hoveredStats.toughness > 0 || equippedStats.toughness > 0);
            addDelta(diffLines, (hoveredStats.knockbackRes - equippedStats.knockbackRes) * 100.0,
                    "tooltipengine_compare.stat.knockback", "%", shiftDown, hoveredStats.knockbackRes > 0 || equippedStats.knockbackRes > 0);
        }

        if (shiftDown && hovered.isDamageableItem()) {
            int hovDur = hovered.getMaxDamage() - hovered.getDamageValue();
            int eqDur = (!equipped.isEmpty() && equipped.isDamageableItem())
                    ? (equipped.getMaxDamage() - equipped.getDamageValue()) : 0;
            addDelta(diffLines, hovDur - eqDur, "tooltipengine_compare.stat.durability", "", true, true);
        }

        if (diffLines.isEmpty()) {
            // Identical stats — only show compact "same stats" badge if Shift is held
            if (!shiftDown) return;
        }

        lines.add(Component.empty());
        String icon = isArmor ? "\uD83D\uDEE1 " : "\u2694 ";
        MutableComponent header;
        if (equipped.isEmpty()) {
            header = Component.literal(icon).withStyle(ChatFormatting.GOLD)
                    .append(Component.translatable("tooltipengine_compare.header.empty").withStyle(ChatFormatting.GRAY));
        } else {
            header = Component.literal(icon).withStyle(ChatFormatting.GOLD)
                    .append(Component.translatable("tooltipengine_compare.header.vs", equipped.getHoverName().copy().withStyle(ChatFormatting.WHITE))
                            .withStyle(ChatFormatting.GRAY));
        }
        lines.add(header);

        if (diffLines.isEmpty()) {
            lines.add(Component.literal("  = ").withStyle(ChatFormatting.DARK_GRAY)
                    .append(Component.translatable("tooltipengine_compare.same_stats").withStyle(ChatFormatting.DARK_GRAY)));
        } else {
            lines.addAll(diffLines);
        }
    }

    private static boolean isArmorSlot(EquipmentSlot slot) {
        return slot == EquipmentSlot.HEAD
                || slot == EquipmentSlot.CHEST
                || slot == EquipmentSlot.LEGS
                || slot == EquipmentSlot.FEET;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static EquipmentSlot detectTargetSlot(ItemStack stack) {
        // 1. 1.21.2 - 26.4.1+: DataComponents.EQUIPPABLE
        try {
            Field eqField = DataComponents.class.getField("EQUIPPABLE");
            Object compType = eqField.get(null);
            Object equippable = stack.get((net.minecraft.core.component.DataComponentType) compType);
            if (equippable != null) {
                Method slotMethod = equippable.getClass().getMethod("slot");
                Object slotObj = slotMethod.invoke(equippable);
                if (slotObj instanceof EquipmentSlot es && isArmorSlot(es)) {
                    return es;
                }
            }
        } catch (Throwable ignored) {}

        // 2. 1.21.1: ArmorItem.getEquipmentSlot()
        try {
            Method getEqSlot = stack.getItem().getClass().getMethod("getEquipmentSlot");
            Object slotObj = getEqSlot.invoke(stack.getItem());
            if (slotObj instanceof EquipmentSlot es && isArmorSlot(es)) {
                return es;
            }
        } catch (Throwable ignored) {}

        // 3. Attribute modifiers check (modded armor + all weapons/tools)
        ItemAttributeModifiers mods = stack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        if (mods.modifiers().isEmpty()) {
            try {
                Method defMods = stack.getItem().getClass().getMethod("getDefaultAttributeModifiers");
                Object res = defMods.invoke(stack.getItem());
                if (res instanceof ItemAttributeModifiers iam) {
                    mods = iam;
                }
            } catch (Throwable ignored) {}
        }

        boolean hasMainHandCombat = false;
        for (ItemAttributeModifiers.Entry entry : mods.modifiers()) {
            for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                if (entry.slot().test(slot) && isArmorAttribute(entry.attribute())) {
                    return slot;
                }
            }
            if (entry.slot().test(EquipmentSlot.MAINHAND) && isWeaponAttribute(entry.attribute())) {
                hasMainHandCombat = true;
            }
        }
        return hasMainHandCombat ? EquipmentSlot.MAINHAND : null;
    }

    private static boolean isArmorAttribute(Holder<Attribute> attr) {
        return attr.is(Attributes.ARMOR) || attr.is(Attributes.ARMOR_TOUGHNESS) || attr.is(Attributes.KNOCKBACK_RESISTANCE);
    }

    private static boolean isWeaponAttribute(Holder<Attribute> attr) {
        return attr.is(Attributes.ATTACK_DAMAGE) || attr.is(Attributes.ATTACK_SPEED);
    }

    private static GearStats extractStats(ItemStack stack, EquipmentSlot slot) {
        double[] dmg = {0.0};
        double[] spd = {0.0};
        double[] arm = {0.0};
        double[] tgh = {0.0};
        double[] kbr = {0.0};
        boolean[] hasDmg = {false};
        boolean[] hasSpd = {false};

        stack.forEachModifier(slot, (holder, mod) -> {
            if (mod.operation() != AttributeModifier.Operation.ADD_VALUE) return;
            if (holder.is(Attributes.ATTACK_DAMAGE)) {
                dmg[0] += mod.amount();
                hasDmg[0] = true;
            } else if (holder.is(Attributes.ATTACK_SPEED)) {
                spd[0] += mod.amount();
                hasSpd[0] = true;
            } else if (holder.is(Attributes.ARMOR)) {
                arm[0] += mod.amount();
            } else if (holder.is(Attributes.ARMOR_TOUGHNESS)) {
                tgh[0] += mod.amount();
            } else if (holder.is(Attributes.KNOCKBACK_RESISTANCE)) {
                kbr[0] += mod.amount();
            }
        });

        // Add player base damage (1.0) and base attack speed (4.0) for MAINHAND comparisons
        double finalDmg = hasDmg[0] ? (1.0 + dmg[0]) : 1.0;
        double finalSpd = hasSpd[0] ? (4.0 + spd[0]) : 4.0;

        // Include Sharpness enchantment bonus on melee weapons
        if (!isArmorSlot(slot)) {
            int sharpness = getEnchantmentLevel(stack, "sharpness");
            if (sharpness > 0) {
                finalDmg += 0.5 * sharpness + 0.5;
                hasDmg[0] = true;
            }
        }

        return new GearStats(finalDmg, finalSpd, arm[0], tgh[0], kbr[0], hasDmg[0], hasSpd[0]);
    }

    private static int getEnchantmentLevel(ItemStack stack, String pathContains) {
        ItemEnchantments enchants = stack.get(DataComponents.ENCHANTMENTS);
        if (enchants == null || enchants.isEmpty()) return 0;
        for (Holder<Enchantment> holder : enchants.keySet()) {
            String key = holder.getRegisteredName().toLowerCase(Locale.ROOT);
            if (key.endsWith(":" + pathContains) || key.equals(pathContains)) {
                return enchants.getLevel(holder);
            }
        }
        return 0;
    }

    private static void addDelta(List<Component> out, double delta, String langKey, String suffix, boolean showEqual, boolean relevant) {
        if (!relevant) return;
        if (Math.abs(delta) < 0.005) {
            if (showEqual) {
                out.add(Component.literal("  = 0" + suffix + " ").withStyle(ChatFormatting.DARK_GRAY)
                        .append(Component.translatable(langKey).withStyle(ChatFormatting.DARK_GRAY)));
            }
            return;
        }
        boolean positive = delta > 0;
        String arrow = positive ? "  \u25B2 +" : "  \u25BC ";
        ChatFormatting color = positive ? ChatFormatting.GREEN : ChatFormatting.RED;
        out.add(Component.literal(arrow + FMT.format(delta) + suffix + " ").withStyle(color)
                .append(Component.translatable(langKey).withStyle(ChatFormatting.GRAY)));
    }

    private record GearStats(
            double attackDamage,
            double attackSpeed,
            double armor,
            double toughness,
            double knockbackRes,
            boolean hasDamage,
            boolean hasSpeed
    ) {
        static GearStats empty() {
            return new GearStats(1.0, 4.0, 0.0, 0.0, 0.0, false, false);
        }

        boolean hasAnyCombatStat() {
            return hasDamage || hasSpeed || armor > 0 || toughness > 0 || knockbackRes > 0;
        }
    }
}
