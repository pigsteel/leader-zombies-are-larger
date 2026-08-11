package com.github.pigsteel.lzal.mixin;

import com.github.pigsteel.lzal.LeaderDataAttachment;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
@MixinEnvironment(type = MixinEnvironment.Env.SERVER)
public abstract class LivingEntityMixin extends Entity {
	public LivingEntityMixin(EntityType<?> type, Level level) {
		super(type, level);
	}

	@ModifyReturnValue(
			method = "getVoicePitch", at = @At("RETURN")
	)
	private float lzal$getVoicePitch(float original) {
		return original - (LeaderDataAttachment.getIsLeader(this) ? 0.3F : 0.0F);
	}
}
