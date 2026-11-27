package com.github.pigsteel.lzal;

import com.github.pigsteel.lzal.platform.Platform;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? fabric {
import com.github.pigsteel.lzal.platform.fabric.FabricPlatform;
//?} neoforge {
//import com.github.pigsteel.lzal.platform.neoforge.NeoforgePlatform;
 //?}

@SuppressWarnings("LoggingSimilarMessage")
public class LeaderZombiesAreLarger {

	public static final String MOD_ID = /*$ mod_id*/"lzal";
	public static final String MOD_FRIENDLY_NAME = /*$ mod_name*/"Leader Zombies are Larger";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final Platform PLATFORM = createPlatformInstance();

	public static void onInitialize() {
		LeaderDataAttachment.init();
	}

	public static void onInitializeClient() {
	}

	static Platform xplat() {
		return PLATFORM;
	}

	private static Platform createPlatformInstance() {
		//? fabric {
		return new FabricPlatform();
		//?} neoforge {
		//return new NeoforgePlatform();
		 //?}
	}

	private static ResourceLocation id(String path) {
		//? > 1.19.2 {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
		 //?} <= 1.19.2 {
		//return new ResourceLocation(MOD_ID, path);
		//?}
	}

	private static ResourceLocation id(String namespace, String path) {
		//? > 1.19.2 {
		return ResourceLocation.fromNamespaceAndPath(namespace, path);
		 //?} <= 1.19.2 {
		//return new ResourceLocation(namespace, path);
		//?}
	}
}
