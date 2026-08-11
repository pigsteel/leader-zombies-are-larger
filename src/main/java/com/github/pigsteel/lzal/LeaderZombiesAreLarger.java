package com.github.pigsteel.lzal;

import com.github.pigsteel.lzal.platform.Platform;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? fabric {
/*import com.github.pigsteel.lzal.platform.fabric.FabricPlatform;
*///?} neoforge {
import com.github.pigsteel.lzal.platform.neoforge.NeoforgePlatform;
 //?}

@SuppressWarnings("LoggingSimilarMessage")
public class LeaderZombiesAreLarger {

	public static final String MOD_ID = /*$ mod_id*/ "lzal";
	public static final String MOD_VERSION = /*$ mod_version*/ "0.1.0";
	public static final String MOD_FRIENDLY_NAME = /*$ mod_name*/ "Leader Zombies are Larger";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final Platform PLATFORM = createPlatformInstance();

	public static void onInitialize() {
		//LOGGER.info("Initializing {} on {}", MOD_ID, LeaderZombiesAreLarger.xplat().loader());
		LOGGER.debug("{}: { version: {}; friendly_name: {} }", MOD_ID, MOD_VERSION, MOD_FRIENDLY_NAME);

		LeaderDataAttachment.init();
	}

	public static void onInitializeClient() {
		//LOGGER.info("Initializing {} Client on {}", MOD_ID, LeaderZombiesAreLarger.xplat().loader());
		LOGGER.debug("{}: { version: {}; friendly_name: {} }", MOD_ID, MOD_VERSION, MOD_FRIENDLY_NAME);
	}

	static Platform xplat() {
		return PLATFORM;
	}

	private static Platform createPlatformInstance() {
		//? fabric {
		/*return new FabricPlatform();
		*///?} neoforge {
		return new NeoforgePlatform();
		 //?}
	}

	private static ResourceLocation id(String path) {
		//? > 1.19.2 {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
		 //?} <= 1.19.2 {
		/*return new ResourceLocation(MOD_ID, path);
		*///?}
	}

	private static ResourceLocation id(String namespace, String path) {
		//? > 1.19.2 {
		return ResourceLocation.fromNamespaceAndPath(namespace, path);
		 //?} <= 1.19.2 {
		/*return new ResourceLocation(namespace, path);
		*///?}
	}
}
