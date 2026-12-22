package net.snackbag.tt20.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.snackbag.tt20.TT20;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(PrimedTnt.class)
public class PrimedTntMixin {
    @ModifyVariable(
            method = "tick",
            at = @At(value = "STORE"),
            ordinal = 0
    )
    private int tt20$tnt(int original) {

        //? if >=1.20.1 {
        if (((Entity) (Object) this).level().isClientSide()) return original;
        //?} else {
        /*if (((Entity) (Object) this).level.isClientSide()) return original;
        *///?}

        if (!TT20.config.enabled() || !TT20.config.tntAcceleration()) return original;

        return original - TT20.TPS_CALCULATOR.applicableMissedTicks();
    }
}
