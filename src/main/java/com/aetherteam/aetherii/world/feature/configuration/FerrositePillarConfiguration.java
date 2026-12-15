package com.aetherteam.aetherii.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.FloatProviders;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Optional;

public record FerrositePillarConfiguration(BlockStateProvider surfaceState, BlockStateProvider dirtState, BlockStateProvider stoneBlock, BlockStateProvider strataBlock, DensityFunction strataNoise, FloatProvider radius, IntProvider height, TagKey<Block> validBlocks, Optional<Holder<PlacedFeature>> vegetationFeature, float vegetationChance) implements FeatureConfiguration {
    public static final Codec<FerrositePillarConfiguration> CODEC = RecordCodecBuilder.create((instance) -> instance.group(
            BlockStateProvider.CODEC.fieldOf("surface_state").forGetter(FerrositePillarConfiguration::surfaceState),
            BlockStateProvider.CODEC.fieldOf("dirt_state").forGetter(FerrositePillarConfiguration::dirtState),
            BlockStateProvider.CODEC.fieldOf("stone_block").forGetter(FerrositePillarConfiguration::stoneBlock),
            BlockStateProvider.CODEC.fieldOf("strata_block").forGetter(FerrositePillarConfiguration::strataBlock),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("strata_noise").forGetter(FerrositePillarConfiguration::strataNoise),
            FloatProviders.CODEC.fieldOf("radius").forGetter(FerrositePillarConfiguration::radius),
            IntProviders.CODEC.fieldOf("height").forGetter(FerrositePillarConfiguration::height),
            TagKey.codec(Registries.BLOCK).fieldOf("valid_blocks").forGetter(FerrositePillarConfiguration::validBlocks),
            PlacedFeature.CODEC.optionalFieldOf("vegetation_feature").forGetter(FerrositePillarConfiguration::vegetationFeature),
            Codec.floatRange(0.0F, 1.0F).fieldOf("vegetation_chance").forGetter(FerrositePillarConfiguration::vegetationChance)
    ).apply(instance, FerrositePillarConfiguration::new));
}