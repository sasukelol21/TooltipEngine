package com.tooltipengine.api;

/**
 * Built-in tooltip border and background color presets for TooltipEngine.
 * Author: sasukelol21
 */
public enum RarityStyle {
    COMMON(0xFFAAAAAA, 0xFF555555, 0xF0100010),
    UNCOMMON(0xFF55FF55, 0xFF00AA00, 0xF0081408),
    RARE(0xFF55FFFF, 0xFF0077CC, 0xF0081018),
    EPIC(0xFFCC55FF, 0xFF6600CC, 0xF014081A),
    LEGENDARY(0xFFFFD700, 0xFFFF6600, 0xF01A1004),
    MYTHIC(0xFFFF55AA, 0xFF00E5FF, 0xF0140816),
    ARCANE(0xFF00F2FE, 0xFF8E2DE2, 0xF00A0818);

    private final int borderStart;
    private final int borderEnd;
    private final int background;

    RarityStyle(int borderStart, int borderEnd, int background) {
        this.borderStart = borderStart;
        this.borderEnd = borderEnd;
        this.background = background;
    }

    public int getBorderStart() { return borderStart; }
    public int getBorderEnd() { return borderEnd; }
    public int getBackground() { return background; }
}
