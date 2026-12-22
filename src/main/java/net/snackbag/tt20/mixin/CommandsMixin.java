package net.snackbag.tt20.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.snackbag.tt20.TT20Command;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
//? if >26.4 {
/*import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.Consumer;
*///?} elif >=1.19.2 {
import net.minecraft.commands.CommandBuildContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//?} else {
/*import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

@Mixin(Commands.class)
public class CommandsMixin {
    //? if >26.4 {
    /**///?} else {
    @Final
    @Shadow
    private CommandDispatcher<CommandSourceStack> dispatcher;
    //?}

    //? if >26.4 {
    /*@Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Ljava/util/function/Consumer;accept(Ljava/lang/Object;)V"))
    private void tt20$commandRegister(Consumer<Object> commandRegistration, Object value) {
        @SuppressWarnings("unchecked")
        CommandDispatcher<CommandSourceStack> dispatcher = (CommandDispatcher<CommandSourceStack>) value;
        commandRegistration.accept(dispatcher);
        TT20Command.register(dispatcher);
    }
    *///?} elif >=1.19.2 {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void tt20$commandRegister(Commands.CommandSelection selection, CommandBuildContext context, CallbackInfo ci) {
        TT20Command.register(dispatcher);
    }
    //?} else {
    /*@Inject(method = "<init>", at = @At("RETURN"))
    private void tt20$commandRegister(Commands.CommandSelection selection, CallbackInfo ci) {
        TT20Command.register(dispatcher);
    }
    *///?}
}
