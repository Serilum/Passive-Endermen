package com.serilum.passiveendermen.mixin;

import com.serilum.passiveendermen.config.ConfigHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.world.entity.monster.EnderMan$EndermanLeaveBlockGoal", priority = 1001)
public class EndermanLeaveBlockGoalMixin {
	@Inject(method = "canUse()Z", at = @At(value = "HEAD"), cancellable = true)
	public void canUse(CallbackInfoReturnable<Boolean> cir) {
		if (ConfigHandler.preventEndermenFromGriefing) {
			cir.setReturnValue(false);
		}
	}
}
