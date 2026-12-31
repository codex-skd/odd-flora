package com.skd.oddflora.event;

import com.skd.oddflora.block.custom.Totem;
import com.skd.oddflora.registry.OddFloraBlocks;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.CopyPropertiesProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RandomizedIntStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Carving of sandbox logs and totems with an axe. Since 26.3 the axe transformations live in the vanilla
 * minecraft:axe block transformer, which mods can only replace as a whole, so this mod runs its own one.
 */
public class AxeCarving {
    private static BlockTransformer transformer;

    public static InteractionResult carve(Player player, Level level, InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.getItemInHand(hand);
        if (!stack.is(ItemTags.AXES) || player.isSpectator() || player.getCooldowns().isOnCooldown(stack)) {
            return InteractionResult.PASS;
        }
        BlockPos pos = hit.getBlockPos();
        if (!player.getAbilities().mayBuild && !stack.canPlaceOnBlockInAdventureMode(new BlockInWorld(level, pos, false))) {
            return InteractionResult.PASS;
        }

        Item item = stack.getItem();
        InteractionResult result = transformer().transformBlock(new UseOnContext(player, hand, hit));
        if (result.consumesAction()) {
            player.awardStat(Stats.ITEM_USED.get(item));
        }
        return result;
    }

    private static BlockTransformer transformer() {
        if (transformer == null) {
            transformer = new BlockTransformer(List.of(
                    toTotem(OddFloraBlocks.SANDBOX_LOG.get(), 3),
                    toTotem(OddFloraBlocks.SANDBOX_WOOD.get(), 3),
                    toTotem(OddFloraBlocks.TOTEM.get(), 4)
            ));
        }
        return transformer;
    }

    private static BlockTransformer.BlockTransformData toTotem(Block block, int maxStyle) {
        return BlockTransformer.BlockTransformData.builder(
                RuleBasedStateProvider.builder()
                        .ifTrueThenProvide(
                                BlockPredicate.matchesBlocks(block),
                                new RandomizedIntStateProvider(
                                        new CopyPropertiesProvider(OddFloraBlocks.TOTEM.get()), Totem.STYLE, UniformInt.of(1, maxStyle)
                                )
                        )
                        .build()
        ).sound(SoundEvents.AXE_STRIP).build();
    }
}
