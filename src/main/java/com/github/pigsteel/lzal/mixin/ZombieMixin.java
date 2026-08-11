package com.github.pigsteel.lzal.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityDimensions;
//? >1.21.11 {
/*import net.minecraft.world.entity.EntitySpawnReason;
*///?}
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
//? >1.21.1 {
/*import net.minecraft.world.entity.monster.zombie.Zombie;
*///?} <= 1.21.1 {
import net.minecraft.world.entity.monster.Zombie;
//?}
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.github.pigsteel.lzal.LeaderDataAttachment.*;

@Mixin(Zombie.class)
@MixinEnvironment(type = MixinEnvironment.Env.SERVER)
public abstract class ZombieMixin extends Monster {

	@Final
	@Shadow
	private static ResourceLocation LEADER_ZOMBIE_BONUS_ID;

	private ZombieMixin(EntityType<? extends Monster> type, Level level) {
		super(type, level);
	}

	@Inject(
			method = "handleAttributes",
			at = @At(
					value = "INVOKE",
					//? >1.21.1 {
					/*target = "Lnet/minecraft/world/entity/monster/zombie/Zombie;setCanBreakDoors(Z)V",
					*///?} <= 1.21.1 {
					target = "Lnet/minecraft/world/entity/monster/Zombie;setCanBreakDoors(Z)V",
					//?}
					shift = At.Shift.AFTER
			)
	)
	//? >1.21.11 {
	/*private void lzal$addLeaderAttribute(float difficultyModifier, EntitySpawnReason spawnReason, CallbackInfo ci) {
	*///?} <= 1.21.11 {
	private void lzal$addLeaderAttribute(float difficultyModifier, CallbackInfo ci) {
	//?}
		this.getAttribute(Attributes.SCALE).addOrReplacePermanentModifier(
				new AttributeModifier(
						LEADER_ZOMBIE_BONUS_ID,
						0.1F,
						AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
				)
		);

		setIsLeader(this, true);
	}

	@ModifyReturnValue(
			method = "getDefaultDimensions",
			at = @At("RETURN")
	)
	private EntityDimensions lzal$getDefaultDimensions(EntityDimensions original) {
		if (getIsLeader(this)) return original.scale(1.0F, 0.90909F);

		return original;
	}
}
