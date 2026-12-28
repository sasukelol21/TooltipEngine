package com.tooltipengine.api;

/**
 * Immutable ARGB color definition for a tooltip frame (border gradient + background gradient).
 * Author: sasukelol21
 */
public record BorderStyle(int borderStart, int borderEnd, int backgroundStart, int backgroundEnd) {

    public static BorderStyle of(int borderStart, int borderEnd, int background) {
        return new BorderStyle(borderStart, borderEnd, background, background);
    }

    public static BorderStyle fromRarity(RarityStyle rarity) {
        return new BorderStyle(
                rarity.getBorderStart(),
                rarity.getBorderEnd(),
                rarity.getBackground(),
                rarity.getBackground()
        );
    }
}
