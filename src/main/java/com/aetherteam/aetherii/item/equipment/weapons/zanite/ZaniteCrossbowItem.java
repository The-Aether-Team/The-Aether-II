package com.aetherteam.aetherii.item.equipment.weapons.zanite;

import com.aetherteam.aetherii.AetherIIStats;
import com.aetherteam.aetherii.entity.attributes.AetherIIAttributes;
import com.aetherteam.aetherii.item.equipment.AetherIIToolMaterials;
import com.aetherteam.aetherii.item.equipment.weapons.TieredCrossbowItem;
import com.aetherteam.aetherii.item.equipment.weapons.abilities.ZaniteRangedWeapon;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;

public class ZaniteCrossbowItem extends TieredCrossbowItem implements ZaniteRangedWeapon {
    public ZaniteCrossbowItem(Properties properties) {
        super(AetherIIToolMaterials.ZANITE, properties.attributes(new ItemAttributeModifiers(AetherIIStats.ZANITE_CROSSBOW)));
    }

    @Override
    protected Projectile createProjectile(Level level, LivingEntity shooter, ItemStack weapon, ItemStack ammo, boolean isCrit) {
        Projectile projectile = super.createProjectile(level, shooter, weapon, ammo, isCrit);
        if (projectile instanceof AbstractArrow arrow) {
            AttributeInstance attribute = shooter.getAttribute(this.getDamageType());
            if (attribute != null) {
                arrow.setBaseDamage(attribute.getValue());
                arrow.setCritArrow(false);
            }
        }
        return projectile;
    }

    @Override
    public Holder<Attribute> getDamageType() {
        return AetherIIAttributes.PIERCE_RANGED_DAMAGE;
    }
}
