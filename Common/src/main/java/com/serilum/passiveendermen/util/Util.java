package com.serilum.passiveendermen.util;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;

public class Util {
	public static boolean isAttackingFirst(EnderMan enderman, LivingEntity target) {
		if (!(target instanceof Player)) {
			return false;
		}

		if (target.equals(enderman.getLastHurtByMob())) {
			return false;
		}

		return !enderman.isAngryAt(target);
	}
}
