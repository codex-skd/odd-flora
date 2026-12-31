package com.skd.oddflora.mixin;

import com.skd.oddflora.block.custom.SandboxLog;
import com.skd.oddflora.block.custom.Totem;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(AxeItem.class)
public class AxeItemMixin {
    @Inject(method = "evaluateNewBlockState", at = @At("HEAD"), cancellable = true)
    private void oddFlora$evaluateNewBlockState(Level level, BlockPos pos, @Nullable Player player, BlockState state, CallbackInfoReturnable<Optional<BlockState>> cir) {
        BlockState carvedState = SandboxLog.getCarvedState(state);
        if (carvedState == null) {
            carvedState = Totem.getCarvedState(state);
        }

        if (carvedState != null) {
            level.playSound(player, pos, SoundEvents.AXE_STRIP, SoundSource.BLOCKS, 1.0F, 1.0F);
            cir.setReturnValue(Optional.of(carvedState));
        }
    }
}
