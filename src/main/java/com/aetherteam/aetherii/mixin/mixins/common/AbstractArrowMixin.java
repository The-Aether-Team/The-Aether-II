package com.aetherteam.aetherii.mixin.mixins.common;

import com.aetherteam.aetherii.entity.projectile.ScatterglassBolt;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractArrow.class)
public class AbstractArrowMixin {
    @Shadow
    private double baseDamage;

    @WrapOperation(method = "onHitEntity(Lnet/minecraft/world/phys/EntityHitResult;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;hurtOrSimulate(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
    private boolean onHitEntity(Entity instance, DamageSource source, float damage, Operation<Boolean> original) {
        AbstractArrow arrow = (AbstractArrow) (Object) this;
        if (arrow instanceof ScatterglassBolt) {
            damage = (float) this.baseDamage;
        }
        return original.call(instance, source, damage);
    }
}
