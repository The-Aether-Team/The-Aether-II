package com.aetherteam.aetherii.item.equipment.weapons.holystone;

import com.aetherteam.aetherii.AetherIIStats;
import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.attachment.AetherIIDataAttachments;
import com.aetherteam.aetherii.item.equipment.AetherIIToolMaterials;
import com.aetherteam.aetherii.item.equipment.weapons.TieredCrossbowItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.List;

public class HolystoneCrossbowItem extends TieredCrossbowItem {
    public HolystoneCrossbowItem(Properties properties) {
        super(AetherIIToolMaterials.HOLYSTONE, properties.attributes(new ItemAttributeModifiers(AetherIIStats.HOLYSTONE_CROSSBOW)));
    }

    @Override
    public int getProjectileCount(ServerLevel level, ItemStack tool, ItemStack projectile, Entity entity, int projectileCount) {
        if (entity.getData(AetherIIDataAttachments.ABILITY_BEHAVIOR).isCrossbowSpecial() && !projectile.is(AetherIITags.Items.UTILITY_CROSSBOW_AMMO)) {
            return 3;
        }
        return super.getProjectileCount(level, tool, projectile, entity, projectileCount);
    }

    @Override
    public float getProjectileSpread(ServerLevel level, ItemStack tool, List<ItemStack> projectiles, Entity entity, float projectileSpread) {
        if (entity.getData(AetherIIDataAttachments.ABILITY_BEHAVIOR).isCrossbowSpecial() && projectiles.stream().noneMatch((stack) -> stack.is(AetherIITags.Items.UTILITY_CROSSBOW_AMMO))) {
            return 10.0F;
        }
        return super.getProjectileSpread(level, tool, projectiles, entity, projectileSpread);
    }
}
