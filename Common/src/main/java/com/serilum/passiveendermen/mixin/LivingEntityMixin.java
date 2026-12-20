package com.serilum.passiveendermen.mixin;

import com.serilum.passiveendermen.config.ConfigHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LivingEntity.class, priority = 1001)
public class LivingEntityMixin {
	@Inject(method = "randomTeleport(DDDZ)Z", at = @At(value = "HEAD"), cancellable = true)
	public void randomTeleport(double x, double y, double z, boolean broadcastTeleport, CallbackInfoReturnable<Boolean> cir) {
		if (ConfigHandler.preventEndermenFromTeleporting) {
			if ((Object)this instanceof EnderMan) {
				cir.setReturnValue(false);
			}
		}
	}
}
