package com.aetherteam.aetherii.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Optional;

public record FerrositePillarConfiguration(BlockStateProvider surfaceState, BlockStateProvider dirtState, BlockStateProvider stoneBlock, BlockStateProvider strataBlock, DensityFunction strataNoise, Optional<Holder<PlacedFeature>> vegetationFeature, float vegetationChance, float baseRadius, int additionalRadius, int baseHeight, int additionalHeight, TagKey<Block> validBlocks) implements FeatureConfiguration {
    public static final Codec<FerrositePillarConfiguration> CODEC = RecordCodecBuilder.create((instance) -> instance.group(
            BlockStateProvider.CODEC.fieldOf("surface_state").forGetter(FerrositePillarConfiguration::surfaceState),
            BlockStateProvider.CODEC.fieldOf("dirt_state").forGetter(FerrositePillarConfiguration::dirtState),
            BlockStateProvider.CODEC.fieldOf("stone_block").forGetter(FerrositePillarConfiguration::stoneBlock),
            BlockStateProvider.CODEC.fieldOf("strata_block").forGetter(FerrositePillarConfiguration::strataBlock),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("strata_noise").forGetter(FerrositePillarConfiguration::strataNoise),
            PlacedFeature.CODEC.optionalFieldOf("vegetation_feature").forGetter(FerrositePillarConfiguration::vegetationFeature),
            Codec.floatRange(0.0F, 1.0F).fieldOf("vegetation_chance").forGetter(FerrositePillarConfiguration::vegetationChance),
            Codec.FLOAT.fieldOf("base_radius").forGetter(FerrositePillarConfiguration::baseRadius),
            Codec.INT.fieldOf("additional_radius").forGetter(FerrositePillarConfiguration::additionalRadius),
            Codec.INT.fieldOf("base_height").forGetter(FerrositePillarConfiguration::baseHeight),
            Codec.INT.fieldOf("additional_height").forGetter(FerrositePillarConfiguration::additionalHeight),
            TagKey.codec(Registries.BLOCK).fieldOf("valid_blocks").forGetter(FerrositePillarConfiguration::validBlocks)
    ).apply(instance, FerrositePillarConfiguration::new));
}