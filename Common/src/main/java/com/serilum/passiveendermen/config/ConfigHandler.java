package com.serilum.passiveendermen.config;

import com.natamus.collective.config.DuskConfig;
import com.serilum.passiveendermen.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<String, List<String>>();

	@Entry public static boolean preventEndermenFromTeleporting = true;
	@Entry public static boolean preventEndermenFromGriefing = true;
	@Entry public static boolean preventEndermenFromAttackingFirst = true;

	public static void initConfig() {
		configMetaData.put("preventEndermenFromTeleporting", Arrays.asList(
			"If enabled, prevents the endermen from teleporting."
		));
		configMetaData.put("preventEndermenFromGriefing", Arrays.asList(
			"If enabled, prevents the endermen from picking up and placing blocks."
		));
		configMetaData.put("preventEndermenFromAttackingFirst", Arrays.asList(
			"If enabled, endermen only attack players who hurt them first."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}