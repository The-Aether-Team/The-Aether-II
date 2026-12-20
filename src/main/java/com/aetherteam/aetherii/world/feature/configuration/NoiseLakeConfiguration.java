package com.aetherteam.aetherii.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record NoiseLakeConfiguration(DensityFunction noise, DensityFunction floorNoise, DensityFunction barrierNoise, DensityFunction waterfallNoise, DensityFunction waterfallLayerTransitionNoise, DensityFunction yOffsetNoise, double noiseStartValue, ConstantInt height, BlockStateProvider underwaterBlock, BlockStateProvider shoreBlock, BlockStateProvider iceBlock, boolean frozen) implements FeatureConfiguration {
    public static final Codec<NoiseLakeConfiguration> CODEC = RecordCodecBuilder.create((instance) -> instance.group(
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("noise").forGetter(NoiseLakeConfiguration::noise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("floor_noise").forGetter(NoiseLakeConfiguration::floorNoise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("barrier_noise").forGetter(NoiseLakeConfiguration::barrierNoise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("waterfall_noise").forGetter(NoiseLakeConfiguration::waterfallNoise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("waterfall_layer_transition_noise").forGetter(NoiseLakeConfiguration::waterfallLayerTransitionNoise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("y_offset_noise").forGetter(NoiseLakeConfiguration::yOffsetNoise),
            Codec.DOUBLE.fieldOf("noise_start_value").forGetter(NoiseLakeConfiguration::noiseStartValue),
            ConstantInt.MAP_CODEC.fieldOf("height").forGetter(NoiseLakeConfiguration::height),
            BlockStateProvider.CODEC.fieldOf("underwater_block").forGetter(NoiseLakeConfiguration::underwaterBlock),
            BlockStateProvider.CODEC.fieldOf("shore_block").forGetter(NoiseLakeConfiguration::shoreBlock),
            BlockStateProvider.CODEC.fieldOf("ice_block").forGetter(NoiseLakeConfiguration::iceBlock),
            Codec.BOOL.fieldOf("frozen").orElse(false).forGetter(NoiseLakeConfiguration::frozen)
    ).apply(instance, NoiseLakeConfiguration::new));
}