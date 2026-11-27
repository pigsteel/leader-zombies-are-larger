package com.github.pigsteel.lzal;

import com.mojang.serialization.Codec;

import net.minecraft.world.entity.monster.Zombie;
//? fabric {
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
//?} neoforge {
/*import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
*///?}
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

import java.util.function.Supplier;


public class LeaderDataAttachment {
	//? neoforge {
	//public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, LeaderZombiesAreLarger.MOD_ID);
	//?}

	private static ResourceLocation identifier = ResourceLocation.fromNamespaceAndPath(LeaderZombiesAreLarger.MOD_ID, "is_leader");

	//? fabric {
	public static final AttachmentType<Boolean> FABRIC_IS_LEADER = AttachmentRegistry.create(
			identifier,
			builder -> builder
					.syncWith(
							ByteBufCodecs.BOOL,
							AttachmentSyncPredicate.all()
					)
					.persistent(Codec.BOOL)
					.copyOnDeath()
	);
	//?} neoforge {
	/*public static final Supplier<AttachmentType<Boolean>> NEOFORGE_IS_LEADER = ATTACHMENT_TYPES.register(
			"is_leader",
			() -> AttachmentType.builder(() -> false).serialize(
					//? >1.21.1 {
					//Codec.BOOL.fieldOf("is_leader")
					//?} <= 1.21.11 {
					Codec.BOOL
					//?}
			).sync(ByteBufCodecs.BOOL).copyOnDeath().build()
	);
	*///?}

	public static void setIsLeader(Entity entity, boolean isLeader) {
		//? fabric {
		entity.setAttached(FABRIC_IS_LEADER, isLeader);
		//?} neoforge {
		//entity.setData(NEOFORGE_IS_LEADER, isLeader);
		//?}

		//? < 26.1 {
		Zombie zombie = (Zombie) entity;
		zombie.setHealth(zombie.getMaxHealth());
		//?}
	}

	public static boolean getIsLeader(Entity entity) {
		//? fabric {
		return entity.getAttachedOrElse(FABRIC_IS_LEADER, false);
		//?} neoforge {
		//return entity.getData(NEOFORGE_IS_LEADER);
		//?}
	}

	public static boolean getHasLeader(Entity entity) {
		//? fabric {
		return entity.hasAttached(FABRIC_IS_LEADER);
		//?} neoforge {
		//return entity.hasData(NEOFORGE_IS_LEADER);
		//?}
	}

	public static void init() {}
}
