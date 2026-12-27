package com.tooltipengine.api;

import java.util.*;

/**
 * Fluent builder for registering dynamic tooltips via the TooltipEngine API.
 * Author: sasukelol21
 */
public final class TooltipBuilder {

    private final String itemId;
    private final List<String> summaryLines = new ArrayList<>();
    private final List<String> shiftLines = new ArrayList<>();
    private final List<String> ctrlLines = new ArrayList<>();
    private final List<TooltipEntry.StatLine> stats = new ArrayList<>();
    private final Map<String, List<String>> localizedSummary = new LinkedHashMap<>();
    private final Map<String, List<String>> localizedShift = new LinkedHashMap<>();
    private final Map<String, List<String>> localizedCtrl = new LinkedHashMap<>();
    private Integer borderStart;
    private Integer borderEnd;
    private Integer backgroundColor;
    private boolean techInspector = true;

    public TooltipBuilder(String itemId) {
        this.itemId = itemId.toLowerCase(Locale.ROOT);
    }

    public TooltipBuilder summary(String... lines) {
        Collections.addAll(this.summaryLines, lines);
        return this;
    }

    public TooltipBuilder summaryLocalized(String langCode, String... lines) {
        this.localizedSummary.put(langCode.toLowerCase(Locale.ROOT), Arrays.asList(lines));
        return this;
    }

    public TooltipBuilder onShift(String... lines) {
        Collections.addAll(this.shiftLines, lines);
        return this;
    }

    public TooltipBuilder onShiftLocalized(String langCode, String... lines) {
        this.localizedShift.put(langCode.toLowerCase(Locale.ROOT), Arrays.asList(lines));
        return this;
    }

    public TooltipBuilder onCtrl(String... lines) {
        Collections.addAll(this.ctrlLines, lines);
        return this;
    }

    public TooltipBuilder onCtrlLocalized(String langCode, String... lines) {
        this.localizedCtrl.put(langCode.toLowerCase(Locale.ROOT), Arrays.asList(lines));
        return this;
    }

    public TooltipBuilder stat(String label, String value) {
        return stat(label, value, "#55FFFF");
    }

    public TooltipBuilder stat(String label, String value, String colorHex) {
        this.stats.add(new TooltipEntry.StatLine(label, value, colorHex));
        return this;
    }

    public TooltipBuilder rarity(RarityStyle style) {
        if (style != null) {
            this.borderStart = style.getBorderStart();
            this.borderEnd = style.getBorderEnd();
            this.backgroundColor = style.getBackground();
        }
        return this;
    }

    public TooltipBuilder borderGradient(int startArgb, int endArgb) {
        this.borderStart = startArgb;
        this.borderEnd = endArgb;
        return this;
    }

    public TooltipBuilder background(int argb) {
        this.backgroundColor = argb;
        return this;
    }

    public TooltipBuilder techInspector(boolean enabled) {
        this.techInspector = enabled;
        return this;
    }

    public TooltipEntry build() {
        return new TooltipEntry(
                summaryLines, shiftLines, ctrlLines, stats,
                localizedSummary, localizedShift, localizedCtrl,
                borderStart, borderEnd, backgroundColor, techInspector
        );
    }

    /**
     * Finalizes and registers this tooltip definition into TooltipEngine.
     */
    public TooltipEntry register() {
        TooltipEntry entry = build();
        TooltipEngine.registerEntry(itemId, entry);
        return entry;
    }
}
