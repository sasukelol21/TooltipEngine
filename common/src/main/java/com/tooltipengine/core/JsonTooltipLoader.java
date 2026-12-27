package com.tooltipengine.core;

import com.google.gson.*;
import com.tooltipengine.api.RarityStyle;
import com.tooltipengine.api.TooltipBuilder;
import com.tooltipengine.api.TooltipEngine;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Loads custom multi-language tooltip JSON definitions from config/tooltipengine/*.json.
 * Allows modpack authors and server owners to customize any item tooltip without Java code.
 * Author: sasukelol21
 */
public final class JsonTooltipLoader {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private JsonTooltipLoader() {}

    public static int loadAll(Path rootConfigDir) {
        Path dir = rootConfigDir.resolve("tooltipengine");
        try {
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
                writeExampleFile(dir.resolve("example.json.disabled"));
            }
        } catch (IOException ignored) {
            return 0;
        }

        int loaded = 0;
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.json")) {
            for (Path file : stream) {
                loaded += loadFile(file);
            }
        } catch (IOException ignored) {}
        return loaded;
    }

    private static int loadFile(Path file) {
        int count = 0;
        try {
            String content = Files.readString(file, StandardCharsets.UTF_8);
            JsonElement root = JsonParser.parseString(content);
            if (root.isJsonArray()) {
                for (JsonElement el : root.getAsJsonArray()) {
                    if (el.isJsonObject() && registerFromJson(el.getAsJsonObject())) count++;
                }
            } else if (root.isJsonObject()) {
                if (registerFromJson(root.getAsJsonObject())) count++;
            }
        } catch (Exception ignored) {}
        return count;
    }

    private static boolean registerFromJson(JsonObject obj) {
        if (!obj.has("item")) return false;
        String itemId = obj.get("item").getAsString();
        if (itemId == null || itemId.isBlank()) return false;

        TooltipBuilder builder = TooltipEngine.builder(itemId);

        if (obj.has("rarity")) {
            try {
                builder.rarity(RarityStyle.valueOf(obj.get("rarity").getAsString().toUpperCase(Locale.ROOT)));
            } catch (IllegalArgumentException ignored) {}
        }

        if (obj.has("border_gradient") && obj.get("border_gradient").isJsonArray()) {
            JsonArray arr = obj.getAsJsonArray("border_gradient");
            if (arr.size() >= 2) {
                Integer c1 = parseHexArgb(arr.get(0).getAsString());
                Integer c2 = parseHexArgb(arr.get(1).getAsString());
                if (c1 != null && c2 != null) builder.borderGradient(c1, c2);
            }
        }

        if (obj.has("background")) {
            Integer bg = parseHexArgb(obj.get("background").getAsString());
            if (bg != null) builder.background(bg);
        }

        if (obj.has("tech_inspector")) {
            builder.techInspector(obj.get("tech_inspector").getAsBoolean());
        }

        readLocalizedOrList(obj, "summary", builder::summary, builder::summaryLocalized);
        readLocalizedOrList(obj, "shift_details", builder::onShift, builder::onShiftLocalized);
        readLocalizedOrList(obj, "ctrl_details", builder::onCtrl, builder::onCtrlLocalized);

        if (obj.has("stats") && obj.get("stats").isJsonArray()) {
            for (JsonElement el : obj.getAsJsonArray("stats")) {
                if (!el.isJsonObject()) continue;
                JsonObject st = el.getAsJsonObject();
                String label = st.has("label") ? st.get("label").getAsString() : "";
                String val = st.has("value") ? st.get("value").getAsString() : "";
                String col = st.has("color") ? st.get("color").getAsString() : "#55FFFF";
                if (!label.isBlank()) builder.stat(label, val, col);
            }
        }

        TooltipEngine.registerJsonEntry(itemId, builder.build());
        return true;
    }

    @FunctionalInterface
    private interface SimpleConsumer { void accept(String... lines); }

    @FunctionalInterface
    private interface LangConsumer { void accept(String lang, String... lines); }

    private static void readLocalizedOrList(JsonObject obj, String key, SimpleConsumer simple, LangConsumer localized) {
        if (!obj.has(key)) return;
        JsonElement el = obj.get(key);
        if (el.isJsonPrimitive()) {
            simple.accept(el.getAsString());
        } else if (el.isJsonArray()) {
            simple.accept(toStringArray(el.getAsJsonArray()));
        } else if (el.isJsonObject()) {
            for (var entry : el.getAsJsonObject().entrySet()) {
                JsonElement v = entry.getValue();
                if (v.isJsonPrimitive()) {
                    localized.accept(entry.getKey(), v.getAsString());
                } else if (v.isJsonArray()) {
                    localized.accept(entry.getKey(), toStringArray(v.getAsJsonArray()));
                }
            }
        }
    }

    private static String[] toStringArray(JsonArray arr) {
        List<String> list = new ArrayList<>();
        for (JsonElement e : arr) list.add(e.getAsString());
        return list.toArray(new String[0]);
    }

    private static Integer parseHexArgb(String raw) {
        if (raw == null) return null;
        String clean = raw.trim().replace("#", "").replace("0x", "").replace("0X", "");
        try {
            if (clean.length() == 6) {
                return 0xFF000000 | Integer.parseInt(clean, 16);
            } else if (clean.length() == 8) {
                return (int) Long.parseLong(clean, 16);
            }
        } catch (NumberFormatException ignored) {}
        return null;
    }

    private static void writeExampleFile(Path path) throws IOException {
        String sample = """
                {
                  "item": "minecraft:netherite_sword",
                  "rarity": "LEGENDARY",
                  "border_gradient": ["#FFD700", "#FF5500"],
                  "summary": {
                    "en_us": "<gradient:#FFD700:#FF8800>Forged in the depths of the Nether.</gradient>",
                    "es_es": "<gradient:#FFD700:#FF8800>Forjada en las profundidades del Nether.</gradient>",
                    "fr_fr": "<gradient:#FFD700:#FF8800>Forgee dans les profondeurs du Nether.</gradient>",
                    "de_de": "<gradient:#FFD700:#FF8800>Geschmiedet in den Tiefen des Nethers.</gradient>",
                    "pt_br": "<gradient:#FFD700:#FF8800>Forjada nas profundezas do Nether.</gradient>"
                  },
                  "shift_details": {
                    "en_us": ["&7Immune to fire and lava when dropped.", "&7Rename this file to example.json to activate it!"],
                    "es_es": ["&7Inmune al fuego y la lava al soltarla.", "&7Renombra este archivo a example.json para activarlo!"]
                  },
                  "stats": [
                    { "label": "Tier", "value": "Endgame", "color": "#FFD700" },
                    { "label": "Fireproof", "value": "Yes", "color": "#55FF55" }
                  ]
                }
                """;
        Files.writeString(path, sample, StandardCharsets.UTF_8);
    }
}
