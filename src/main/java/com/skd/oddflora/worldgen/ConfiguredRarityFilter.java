package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.oddflora.config.OddFloraConfig;
import java.util.function.IntSupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public class ConfiguredRarityFilter extends PlacementFilter {
    public static final MapCodec<ConfiguredRarityFilter> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(Plant::values).fieldOf("plant").forGetter(ConfiguredRarityFilter::plant)
    ).apply(instance, ConfiguredRarityFilter::new));

    private final Plant plant;

    private ConfiguredRarityFilter(Plant plant) {
        this.plant = plant;
    }

    public static ConfiguredRarityFilter of(Plant plant) {
        return new ConfiguredRarityFilter(plant);
    }

    public Plant plant() {
        return plant;
    }

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        int rarity = plant.getRarity();
        return rarity > 0 && random.nextFloat() < 1.0F / rarity;
    }

    @Override
    public PlacementModifierType<?> type() {
        return OddFloraPlacementModifiers.CONFIGURED_RARITY.get();
    }

    public enum Plant implements StringRepresentable {
        FLYTRAP("flytrap", () -> OddFloraConfig.FLYTRAP_RARITY.get()),
        MANDRAKE("mandrake", () -> OddFloraConfig.MANDRAKE_RARITY.get()),
        PITCHER_PLANT("pitcher_plant", () -> OddFloraConfig.PITCHER_PLANT_RARITY.get()),
        STINKY_FLOWER("stinky_flower", () -> OddFloraConfig.STINKY_FLOWER_RARITY.get()),
        SUNDEW("sundew", () -> OddFloraConfig.SUNDEW_RARITY.get()),
        GIANT_LILY("giant_lily", () -> OddFloraConfig.GIANT_LILY_RARITY.get()),
        SANDBOX_TREE("sandbox_tree", () -> OddFloraConfig.SANDBOX_TREE_RARITY.get()),
        TOTEM("totem", () -> OddFloraConfig.TOTEM_RARITY.get());

        private final String name;
        private final IntSupplier rarity;

        Plant(String name, IntSupplier rarity) {
            this.name = name;
            this.rarity = rarity;
        }

        public int getRarity() {
            return rarity.getAsInt();
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }
}
