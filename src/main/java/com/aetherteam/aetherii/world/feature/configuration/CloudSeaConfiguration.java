package com.aetherteam.aetherii.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record CloudSeaConfiguration(BlockStateProvider block, BlockPredicate predicate, int yLevel, DensityFunction cloudNoise, double cloudRadius, DensityFunction yOffset, double maxYOffset) implements FeatureConfiguration {
    public static final Codec<CloudSeaConfiguration> CODEC = RecordCodecBuilder.create((instance) -> instance.group(
            BlockStateProvider.CODEC.fieldOf("block").forGetter(CloudSeaConfiguration::block),
            BlockPredicate.CODEC.fieldOf("predicate").forGetter(CloudSeaConfiguration::predicate),
            Codec.INT.fieldOf("y_level").forGetter(CloudSeaConfiguration::yLevel),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("cloud_noise").forGetter(CloudSeaConfiguration::cloudNoise),
            Codec.DOUBLE.fieldOf("cloud_radius").forGetter(CloudSeaConfiguration::cloudRadius),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("offset_noise").forGetter(CloudSeaConfiguration::yOffset),
            Codec.DOUBLE.fieldOf("offset_max").forGetter(CloudSeaConfiguration::maxYOffset)
    ).apply(instance, CloudSeaConfiguration::new));
}