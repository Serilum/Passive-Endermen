package com.serilum.passiveendermen.mixin;

import com.serilum.passiveendermen.config.ConfigHandler;
import com.serilum.passiveendermen.util.Util;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Enderman.class, priority = 1001)
public class EndermanMixin {
	@Inject(method = "teleport(DDD)Z", at = @At(value = "HEAD"), cancellable = true)
	private void teleport(double p_32544_, double p_32545_, double p_32546_, CallbackInfoReturnable<Boolean> cir) {
		if (ConfigHandler.preventEndermenFromTeleporting) {
			cir.setReturnValue(false);
		}
	}

	@Inject(method = "isBeingStaredBy(Lnet/minecraft/world/entity/player/Player;)Z", at = @At(value = "HEAD"), cancellable = true)
	void isLookingAtMe(Player player, CallbackInfoReturnable<Boolean> cir) {
		if (ConfigHandler.preventEndermenFromAttackingFirst) {
			cir.setReturnValue(false);
		}
	}

	@Inject(method = "setTarget(Lnet/minecraft/world/entity/LivingEntity;)V", at = @At(value = "HEAD"), cancellable = true)
	public void setTarget(LivingEntity target, CallbackInfo ci) {
		if (ConfigHandler.preventEndermenFromAttackingFirst) {
			if (Util.isAttackingFirst((Enderman)(Object)this, target)) {
				ci.cancel();
			}
		}
	}
}
