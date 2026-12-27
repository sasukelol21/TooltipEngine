package com.tooltipengine.api;

import java.util.*;

/**
 * Immutable tooltip definition for a registered item.
 * Supports multi-language maps (e.g. "en_us", "es_es") or Minecraft translation keys.
 */
public final class TooltipEntry {

    public record StatLine(String label, String value, String colorHex) {}

    private final List<String> summaryLines;
    private final List<String> shiftLines;
    private final List<String> ctrlLines;
    private final List<StatLine> stats;
    private final Map<String, List<String>> localizedSummary;
    private final Map<String, List<String>> localizedShift;
    private final Map<String, List<String>> localizedCtrl;
    private final Integer borderStart;
    private final Integer borderEnd;
    private final Integer backgroundColor;
    private final boolean techInspectorEnabled;

    public TooltipEntry(
            List<String> summaryLines,
            List<String> shiftLines,
            List<String> ctrlLines,
            List<StatLine> stats,
            Map<String, List<String>> localizedSummary,
            Map<String, List<String>> localizedShift,
            Map<String, List<String>> localizedCtrl,
            Integer borderStart,
            Integer borderEnd,
            Integer backgroundColor,
            boolean techInspectorEnabled
    ) {
        this.summaryLines = List.copyOf(summaryLines);
        this.shiftLines = List.copyOf(shiftLines);
        this.ctrlLines = List.copyOf(ctrlLines);
        this.stats = List.copyOf(stats);
        this.localizedSummary = copyMap(localizedSummary);
        this.localizedShift = copyMap(localizedShift);
        this.localizedCtrl = copyMap(localizedCtrl);
        this.borderStart = borderStart;
        this.borderEnd = borderEnd;
        this.backgroundColor = backgroundColor;
        this.techInspectorEnabled = techInspectorEnabled;
    }

    private static Map<String, List<String>> copyMap(Map<String, List<String>> src) {
        if (src == null || src.isEmpty()) return Collections.emptyMap();
        Map<String, List<String>> out = new HashMap<>();
        for (var e : src.entrySet()) {
            out.put(e.getKey().toLowerCase(Locale.ROOT), List.copyOf(e.getValue()));
        }
        return Collections.unmodifiableMap(out);
    }

    public List<String> resolveSummary(String langCode) {
        return resolveLocalized(localizedSummary, summaryLines, langCode);
    }

    public List<String> resolveShift(String langCode) {
        return resolveLocalized(localizedShift, shiftLines, langCode);
    }

    public List<String> resolveCtrl(String langCode) {
        return resolveLocalized(localizedCtrl, ctrlLines, langCode);
    }

    private List<String> resolveLocalized(Map<String, List<String>> map, List<String> fallback, String langCode) {
        if (!map.isEmpty()) {
            String key = langCode != null ? langCode.toLowerCase(Locale.ROOT) : "en_us";
            if (map.containsKey(key)) return map.get(key);
            // Try base language prefix (e.g. "es_mx" -> "es_es")
            String prefix = key.contains("_") ? key.substring(0, key.indexOf('_')) : key;
            for (var e : map.entrySet()) {
                if (e.getKey().startsWith(prefix)) return e.getValue();
            }
            if (map.containsKey("en_us")) return map.get("en_us");
            return map.values().iterator().next();
        }
        return fallback;
    }

    public List<StatLine> getStats() { return stats; }
    public Integer getBorderStart() { return borderStart; }
    public Integer getBorderEnd() { return borderEnd; }
    public Integer getBackgroundColor() { return backgroundColor; }
    public boolean isTechInspectorEnabled() { return techInspectorEnabled; }
    public boolean hasShiftContent() { return !shiftLines.isEmpty() || !localizedShift.isEmpty() || !stats.isEmpty(); }
    public boolean hasCtrlContent() { return !ctrlLines.isEmpty() || !localizedCtrl.isEmpty() || techInspectorEnabled; }
}
