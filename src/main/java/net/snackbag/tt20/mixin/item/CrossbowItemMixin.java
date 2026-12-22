package net.snackbag.tt20.mixin.item;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.snackbag.tt20.TT20;
import net.snackbag.tt20.util.TPSUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CrossbowItem.class)
public class CrossbowItemMixin {
    @ModifyReturnValue(method = "getChargeDuration", at = @At("RETURN"))
    //? if >1.25.5 {
    private static int tt20$crossbowCharge(int original, ItemStack crossbow, LivingEntity user) {
        if (user.level().isClientSide()) return original;
    //?} else {
    /*private static int tt20$crossbowCharge(int original) {
        if (!Thread.currentThread().getName().equals("Server thread")) return original; // Workaround to check side) return original;
    *///?}
        if (!TT20.config.enabled() || !TT20.config.crossbowAcceleration()) return original;

        return TPSUtil.tt20(original, true);
    }
}