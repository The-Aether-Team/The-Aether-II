package com.aetherteam.aetherii.effect.beneficial;

import com.aetherteam.aetherii.effect.AetherIIEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.entity.living.LivingEvent;

public class NaturalCamouflageEffect extends MobEffect {
    public NaturalCamouflageEffect() {
        super(MobEffectCategory.NEUTRAL, 0x81A76D);
    }

    public static void adjustVisibilityModifier(LivingEvent.LivingVisibilityEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.hasEffect(AetherIIEffects.NATURAL_CAMOUFLAGE)) {
            event.modifyVisibility(event.getVisibilityModifier() * 0.5F);
        }
    }
}
