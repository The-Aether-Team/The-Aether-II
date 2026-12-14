package com.aetherteam.aetherii.mixin.mixins.common;

import com.aetherteam.aetherii.item.equipment.weapons.TieredCrossbowItem;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(ProjectileWeaponItem.class)
public class ProjectileWeaponItemMixin {
    @WrapOperation(method = "draw(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/LivingEntity;)Ljava/util/List;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;processProjectileCount(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;I)I"))
    private static int draw(ServerLevel serverLevel, ItemStack weapon, Entity shooter, int count, Operation<Integer> original, @Local(argsOnly = true, name = "projectile") ItemStack projectile) {
        if (weapon.getItem() instanceof TieredCrossbowItem tieredCrossbowItem) {
            return tieredCrossbowItem.getProjectileCount(serverLevel, weapon, projectile, shooter, count);
        }
        return original.call(serverLevel, weapon, shooter, count);
    }

    @WrapOperation(method = "shoot(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;Ljava/util/List;FFZLnet/minecraft/world/entity/LivingEntity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;processProjectileSpread(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;F)F"))
    private float shoot(ServerLevel serverLevel, ItemStack weapon, Entity shooter, float angle, Operation<Float> original, @Local(argsOnly = true, name = "projectiles") List<ItemStack> projectiles) {
        if (weapon.getItem() instanceof TieredCrossbowItem tieredCrossbowItem) {
            return tieredCrossbowItem.getProjectileSpread(serverLevel, weapon, projectiles, shooter, 0.0F);
        }
        return original.call(serverLevel, weapon, shooter, angle);
    }
}
