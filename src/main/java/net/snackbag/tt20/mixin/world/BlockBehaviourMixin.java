package net.snackbag.tt20.mixin.world;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.snackbag.tt20.TT20;
import net.snackbag.tt20.util.TPSCalculator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockBehaviour.class)
public abstract class BlockBehaviourMixin {
    @ModifyReturnValue(method = "getDestroyProgress", at = @At("RETURN"))
    private float tt20$blockBreak(float original, @Local(argsOnly = true) Player player) {
        if (!TT20.config.enabled() || !TT20.config.blockBreakingAcceleration()) return original;
        //? if >=1.20.1 {
        if (player.level().isClientSide()) return original;
        //?} else {
        /*if (player.level.isClientSide()) return original;
        *///?}
        if (original >= 1.0F) return original;
        float accelerated = original * TPSCalculator.MAX_TPS / (float) TT20.TPS_CALCULATOR.getMostAccurateTPS();
        return Math.min(accelerated, Math.nextDown(1.0F));
    }
}
