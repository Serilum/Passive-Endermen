package com.serilum.passiveendermen.mixin;

import com.serilum.passiveendermen.config.ConfigHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(value = LivingEntity.class, priority = 1001)
public class LivingEntityMixin {
	@Inject(method = "randomTeleport(DDDZLjava/util/function/Predicate;)Z", at = @At(value = "HEAD"), cancellable = true)
	public void randomTeleport(double x, double y, double z, boolean showParticles, Predicate<BlockState> isInvalidPosition, CallbackInfoReturnable<Boolean> cir) {
		if (ConfigHandler.preventEndermenFromTeleporting) {
			if ((Object)this instanceof Enderman) {
				cir.setReturnValue(false);
			}
		}
	}
}
