package com.serilum.passiveendermen.util;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.entity.player.Player;

public class Util {
	public static boolean isAttackingFirst(Enderman enderman, LivingEntity target) {
		if (!(target instanceof Player)) {
			return false;
		}

		if (target.equals(enderman.getLastHurtByMob())) {
			return false;
		}

		if (!(enderman.level() instanceof ServerLevel serverLevel)) {
			return false;
		}

		return !enderman.isAngryAt(target, serverLevel);
	}
}
