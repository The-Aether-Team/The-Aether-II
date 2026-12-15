package com.aetherteam.aetherii.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.FloatProviders;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Optional;

public record CrystalIslandConfiguration(BlockStateProvider surfaceState, BlockStateProvider dirtState, BlockStateProvider stoneState, BlockStateProvider oreState, DensityFunction noise, FloatProvider radius, IntProvider height, FloatProvider inclineFactor, FloatProvider scatterFactor, Holder<ConfiguredFeature<?, ?>> treeFeature, Optional<Holder<PlacedFeature>> vegetationFeature, float vegetationChance) implements FeatureConfiguration {
    public static final Codec<CrystalIslandConfiguration> CODEC = RecordCodecBuilder.create((instance) -> instance.group(
            BlockStateProvider.CODEC.fieldOf("surface_state").forGetter(CrystalIslandConfiguration::surfaceState),
            BlockStateProvider.CODEC.fieldOf("dirt_state").forGetter(CrystalIslandConfiguration::dirtState),
            BlockStateProvider.CODEC.fieldOf("stone_state").forGetter(CrystalIslandConfiguration::stoneState),
            BlockStateProvider.CODEC.fieldOf("ore_state").forGetter(CrystalIslandConfiguration::oreState),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("noise").forGetter(CrystalIslandConfiguration::noise),
            FloatProviders.CODEC.fieldOf("radius").forGetter(CrystalIslandConfiguration::radius),
            IntProviders.CODEC.fieldOf("height").forGetter(CrystalIslandConfiguration::height),
            FloatProviders.CODEC.fieldOf("incline_factor").forGetter(CrystalIslandConfiguration::inclineFactor),
            FloatProviders.CODEC.fieldOf("scatter_factor").forGetter(CrystalIslandConfiguration::scatterFactor),
            ConfiguredFeature.CODEC.fieldOf("tree_feature").forGetter(CrystalIslandConfiguration::treeFeature),
            PlacedFeature.CODEC.optionalFieldOf("vegetation_feature").forGetter(CrystalIslandConfiguration::vegetationFeature),
            Codec.floatRange(0.0F, 1.0F).fieldOf("vegetation_chance").forGetter(CrystalIslandConfiguration::vegetationChance)
    ).apply(instance, CrystalIslandConfiguration::new));
}