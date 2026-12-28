package com.tooltipengine.core;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Lightweight parser converting <gradient:#HEX1:#HEX2>text</gradient>, <#RRGGBB>,
 * <bold>, <italic>, and legacy & color codes into native Minecraft Components.
 * Author: sasukelol21
 */
public final class GradientTextParser {

    private static final Pattern GRADIENT_PATTERN = Pattern.compile(
            "(?i)<gradient:#([0-9a-f]{6}):#([0-9a-f]{6})>(.*?)</gradient>"
    );
    private static final Pattern HEX_PATTERN = Pattern.compile("(?i)<#([0-9a-f]{6})>");

    private GradientTextParser() {}

    public static MutableComponent parse(String raw) {
        if (raw == null || raw.isEmpty()) {
            return Component.empty();
        }
        // If it looks like a Minecraft translation key (no spaces, contains dots, no color tags)
        if (!raw.contains(" ") && raw.contains(".") && !raw.contains("<") && !raw.contains("&")) {
            return Component.translatable(raw);
        }

        MutableComponent root = Component.empty();
        Matcher m = GRADIENT_PATTERN.matcher(raw);
        int last = 0;
        while (m.find()) {
            if (m.start() > last) {
                root.append(parseSegment(raw.substring(last, m.start())));
            }
            int c1 = Integer.parseInt(m.group(1), 16);
            int c2 = Integer.parseInt(m.group(2), 16);
            String body = m.group(3);
            boolean bold = body.contains("<bold>") || body.contains("&l");
            boolean italic = body.contains("<italic>") || body.contains("&o");
            String clean = body.replaceAll("(?i)<bold>|</bold>|<italic>|</italic>|&[lo]", "");
            root.append(buildGradient(clean, c1, c2, bold, italic));
            last = m.end();
        }
        if (last < raw.length()) {
            root.append(parseSegment(raw.substring(last)));
        }
        return root;
    }

    private static MutableComponent buildGradient(String text, int startRgb, int endRgb, boolean bold, boolean italic) {
        MutableComponent out = Component.empty();
        int len = text.length();
        if (len == 0) return out;

        int r1 = (startRgb >> 16) & 0xFF, g1 = (startRgb >> 8) & 0xFF, b1 = startRgb & 0xFF;
        int r2 = (endRgb >> 16) & 0xFF, g2 = (endRgb >> 8) & 0xFF, b2 = endRgb & 0xFF;

        for (int i = 0; i < len; i++) {
            float t = len == 1 ? 0f : (float) i / (float) (len - 1);
            int r = Math.round(r1 + (r2 - r1) * t);
            int g = Math.round(g1 + (g2 - g1) * t);
            int b = Math.round(b1 + (b2 - b1) * t);
            int rgb = (r << 16) | (g << 8) | b;
            Style style = Style.EMPTY.withColor(TextColor.fromRgb(rgb)).withBold(bold).withItalic(italic);
            out.append(Component.literal(String.valueOf(text.charAt(i))).withStyle(style));
        }
        return out;
    }

    private static MutableComponent parseSegment(String seg) {
        MutableComponent out = Component.empty();
        Matcher hm = HEX_PATTERN.matcher(seg);
        int last = 0;
        Style activeStyle = Style.EMPTY;

        while (hm.find()) {
            if (hm.start() > last) {
                out.append(parseLegacy(seg.substring(last, hm.start()), activeStyle));
            }
            int rgb = Integer.parseInt(hm.group(1), 16);
            activeStyle = Style.EMPTY.withColor(TextColor.fromRgb(rgb));
            last = hm.end();
        }
        if (last < seg.length()) {
            out.append(parseLegacy(seg.substring(last), activeStyle));
        }
        return out;
    }

    private static MutableComponent parseLegacy(String text, Style baseStyle) {
        String normalized = text.replace("<bold>", "&l").replace("</bold>", "&r")
                .replace("<italic>", "&o").replace("</italic>", "&r");
        MutableComponent out = Component.empty();
        Style current = baseStyle;
        StringBuilder buf = new StringBuilder();

        for (int i = 0; i < normalized.length(); i++) {
            char c = normalized.charAt(i);
            if ((c == '&' || c == '§') && i + 1 < normalized.length()) {
                ChatFormatting fmt = ChatFormatting.getByCode(normalized.charAt(i + 1));
                if (fmt != null) {
                    if (!buf.isEmpty()) {
                        out.append(Component.literal(buf.toString()).withStyle(current));
                        buf.setLength(0);
                    }
                    char code = Character.toLowerCase(normalized.charAt(i + 1));
                    if (fmt == ChatFormatting.RESET) {
                        current = Style.EMPTY;
                    } else if ((code >= '0' && code <= '9') || (code >= 'a' && code <= 'f')) {
                        current = Style.EMPTY.withColor(fmt);
                    } else {
                        current = current.applyFormat(fmt);
                    }
                    i++;
                    continue;
                }
            }
            buf.append(c);
        }
        if (!buf.isEmpty()) {
            out.append(Component.literal(buf.toString()).withStyle(current));
        }
        return out;
    }
}
