package com.aetherteam.aetherii.data.generators.tags;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.data.resources.registries.holyisles.HolyIslesConfiguredFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.KeyTagProvider;
import net.minecraft.tags.FeatureTags;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

import java.util.concurrent.CompletableFuture;

public class AetherIIFeatureTagData extends KeyTagProvider<ConfiguredFeature<?, ?>> {
    public AetherIIFeatureTagData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Registries.CONFIGURED_FEATURE, registries, AetherII.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // Vanilla
        this.tag(FeatureTags.CAN_SPAWN_FROM_BONE_MEAL).add(
                HolyIslesConfiguredFeatures.VALKYRIE_SPROUT,
                HolyIslesConfiguredFeatures.AETHER_BUSH,
                HolyIslesConfiguredFeatures.BLUEBERRY_BUSH,
                HolyIslesConfiguredFeatures.ORANGE_TREE,
                HolyIslesConfiguredFeatures.HOLY_ISLES_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.FLOURISHING_FIELD_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.VERDANT_WOODS_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.SHROUDED_FOREST_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.SHIMMERING_BASIN_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.MAGNETIC_SCAR_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.TURQUOISE_FOREST_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.GLISTENING_SWAMP_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.VIOLET_HIGHWOODS_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.FRIGID_SIERRA_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.ENDURING_WOODLAND_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.FROZEN_LAKES_FLOWER_PATCH,
                HolyIslesConfiguredFeatures.SHEER_TUNDRA_FLOWER_PATCH
        );
    }
}
