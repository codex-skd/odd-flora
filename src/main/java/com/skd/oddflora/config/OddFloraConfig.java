package com.skd.oddflora.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class OddFloraConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue SNIFFER_PLANTS_ENABLED;
    public static final ForgeConfigSpec.DoubleValue SNIFFER_PLANT_CHANCE;
    public static final ForgeConfigSpec.IntValue FLYTRAP_RARITY;
    public static final ForgeConfigSpec.IntValue MANDRAKE_RARITY;
    public static final ForgeConfigSpec.IntValue PITCHER_PLANT_RARITY;
    public static final ForgeConfigSpec.IntValue STINKY_FLOWER_RARITY;
    public static final ForgeConfigSpec.IntValue SUNDEW_RARITY;
    public static final ForgeConfigSpec.IntValue GIANT_LILY_RARITY;
    public static final ForgeConfigSpec.IntValue SANDBOX_TREE_RARITY;
    public static final ForgeConfigSpec.IntValue TOTEM_RARITY;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        SNIFFER_PLANTS_ENABLED = builder
                .comment("Whether the Sniffer can dig up Odd Flora plants instead of its vanilla item.")
                .define("snifferPlantsEnabled", false);
        SNIFFER_PLANT_CHANCE = builder
                .comment("Chance that a Sniffer dig yields one of the plants in the odd_flora:sniffer_plants item tag instead of its vanilla item.")
                .defineInRange("snifferPlantChance", 0.25, 0.0, 1.0);

        builder.comment(
                "Average number of chunks per generation attempt in the biomes of that plant (1 in N chunks).",
                "Higher values make the plant rarer. A value of 0 disables natural generation.",
                "Only affects newly generated chunks."
        );
        builder.push("worldgen");
        FLYTRAP_RARITY = builder
                .comment("Average chunks per flytrap generation attempt (1 in N chunks).")
                .defineInRange("flytrapRarity", 32, 0, 100000);
        MANDRAKE_RARITY = builder
                .comment("Average chunks per mandrake generation attempt (1 in N chunks).")
                .defineInRange("mandrakeRarity", 32, 0, 100000);
        PITCHER_PLANT_RARITY = builder
                .comment("Average chunks per pitcher plant generation attempt (1 in N chunks).")
                .defineInRange("pitcherPlantRarity", 32, 0, 100000);
        STINKY_FLOWER_RARITY = builder
                .comment("Average chunks per stinky flower generation attempt (1 in N chunks).")
                .defineInRange("stinkyFlowerRarity", 32, 0, 100000);
        SUNDEW_RARITY = builder
                .comment("Average chunks per sundew generation attempt (1 in N chunks).")
                .defineInRange("sundewRarity", 32, 0, 100000);
        GIANT_LILY_RARITY = builder
                .comment("Average chunks per giant lily generation attempt (1 in N chunks).")
                .defineInRange("giantLilyRarity", 3, 0, 100000);
        SANDBOX_TREE_RARITY = builder
                .comment("Average chunks per sandbox tree generation attempt (1 in N chunks).")
                .defineInRange("sandboxTreeRarity", 10, 0, 100000);
        TOTEM_RARITY = builder
                .comment("Average chunks per totem generation attempt (1 in N chunks).")
                .defineInRange("totemRarity", 24, 0, 100000);
        builder.pop();

        SPEC = builder.build();
    }

    private OddFloraConfig() {
    }
}
