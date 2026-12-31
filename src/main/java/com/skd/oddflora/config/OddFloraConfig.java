package com.skd.oddflora.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.skd.oddflora.OddFlora;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class OddFloraConfig {
    public static boolean snifferPlantsEnabled = false;
    public static double snifferPlantChance = 0.25;

    // Average number of chunks per generation attempt in the biomes of that plant (1 in N chunks).
    // Higher = rarer; 0 disables natural generation; only newly generated chunks are affected.
    public static int flytrapRarity = 32;
    public static int mandrakeRarity = 32;
    public static int pitcherPlantRarity = 32;
    public static int stinkyFlowerRarity = 32;
    public static int sundewRarity = 32;
    public static int giantLilyRarity = 3;
    public static int sandboxTreeRarity = 10;
    public static int totemRarity = 24;

    private static final String[] WORLDGEN_KEYS = {
            "flytrapRarity",
            "mandrakeRarity",
            "pitcherPlantRarity",
            "stinkyFlowerRarity",
            "sundewRarity",
            "giantLilyRarity",
            "sandboxTreeRarity",
            "totemRarity"
    };
    private static final int[] WORLDGEN_DEFAULTS = {32, 32, 32, 32, 32, 3, 10, 24};
    private static final int WORLDGEN_MIN = 0;
    private static final int WORLDGEN_MAX = 100000;

    private OddFloraConfig() {
    }

    public static void load() {
        resetDefaults();
        Path path = FabricLoader.getInstance().getConfigDir().resolve("odd_flora.json");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        if (!Files.exists(path)) {
            JsonObject defaults = new JsonObject();
            defaults.addProperty("snifferPlantsEnabled", false);
            defaults.addProperty("snifferPlantChance", 0.25);
            JsonObject worldgen = new JsonObject();
            for (int i = 0; i < WORLDGEN_KEYS.length; i++) {
                worldgen.addProperty(WORLDGEN_KEYS[i], WORLDGEN_DEFAULTS[i]);
            }
            defaults.add("worldgen", worldgen);
            try {
                Files.createDirectories(path.getParent());
                Files.writeString(path, gson.toJson(defaults), StandardCharsets.UTF_8);
            } catch (IOException | RuntimeException e) {
                OddFlora.LOGGER.warn("Could not write Odd Flora config, using defaults", e);
            }
            return;
        }
        try {
            JsonElement root = JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8));
            if (!root.isJsonObject()) {
                OddFlora.LOGGER.warn("Invalid Odd Flora config, using defaults");
                return;
            }
            JsonObject object = root.getAsJsonObject();
            loadSnifferOptions(object);
            loadWorldgenOptions(object);
            upgradeWorldgenKeys(object, path, gson);
        } catch (IOException | RuntimeException e) {
            resetDefaults();
            OddFlora.LOGGER.warn("Could not read Odd Flora config, using defaults", e);
        }
    }

    private static void resetDefaults() {
        snifferPlantsEnabled = false;
        snifferPlantChance = 0.25;
        for (int i = 0; i < WORLDGEN_KEYS.length; i++) {
            setWorldgenValue(i, WORLDGEN_DEFAULTS[i]);
        }
    }

    private static void loadSnifferOptions(JsonObject object) {
        if (object.has("snifferPlantsEnabled")) {
            JsonElement element = object.get("snifferPlantsEnabled");
            if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isBoolean()) {
                OddFlora.LOGGER.warn("Invalid snifferPlantsEnabled in Odd Flora config, using defaults");
            } else {
                snifferPlantsEnabled = element.getAsBoolean();
            }
        }
        if (object.has("snifferPlantChance")) {
            JsonElement element = object.get("snifferPlantChance");
            if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
                OddFlora.LOGGER.warn("Invalid snifferPlantChance in Odd Flora config, using defaults");
            } else {
                double value = element.getAsDouble();
                if (!Double.isNaN(value)) {
                    snifferPlantChance = Math.max(0.0, Math.min(1.0, value));
                }
            }
        }
    }

    private static void loadWorldgenOptions(JsonObject object) {
        if (!object.has("worldgen")) {
            return;
        }
        JsonElement element = object.get("worldgen");
        if (!element.isJsonObject()) {
            OddFlora.LOGGER.warn("Invalid worldgen in Odd Flora config, using defaults");
            return;
        }
        JsonObject worldgen = element.getAsJsonObject();
        for (int i = 0; i < WORLDGEN_KEYS.length; i++) {
            String key = WORLDGEN_KEYS[i];
            if (!worldgen.has(key)) {
                continue;
            }
            JsonElement value = worldgen.get(key);
            if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) {
                OddFlora.LOGGER.warn("Invalid " + key + " in Odd Flora config, using default");
                continue;
            }
            double raw = value.getAsDouble();
            int number = (int) Math.max(WORLDGEN_MIN, Math.min(WORLDGEN_MAX, Math.floor(raw)));
            setWorldgenValue(i, number);
        }
    }

    private static void upgradeWorldgenKeys(JsonObject object, Path path, Gson gson) {
        boolean changed = false;
        JsonObject worldgen;
        if (!object.has("worldgen")) {
            worldgen = new JsonObject();
            object.add("worldgen", worldgen);
            changed = true;
        } else {
            JsonElement element = object.get("worldgen");
            if (!element.isJsonObject()) {
                return;
            }
            worldgen = element.getAsJsonObject();
        }
        for (int i = 0; i < WORLDGEN_KEYS.length; i++) {
            if (!worldgen.has(WORLDGEN_KEYS[i])) {
                worldgen.addProperty(WORLDGEN_KEYS[i], WORLDGEN_DEFAULTS[i]);
                changed = true;
            }
        }
        if (!changed) {
            return;
        }
        try {
            Files.writeString(path, gson.toJson(object), StandardCharsets.UTF_8);
        } catch (IOException | RuntimeException e) {
            OddFlora.LOGGER.warn("Could not write Odd Flora config", e);
        }
    }

    private static void setWorldgenValue(int index, int value) {
        switch (index) {
            case 0 -> flytrapRarity = value;
            case 1 -> mandrakeRarity = value;
            case 2 -> pitcherPlantRarity = value;
            case 3 -> stinkyFlowerRarity = value;
            case 4 -> sundewRarity = value;
            case 5 -> giantLilyRarity = value;
            case 6 -> sandboxTreeRarity = value;
            case 7 -> totemRarity = value;
            default -> {
            }
        }
    }
}
