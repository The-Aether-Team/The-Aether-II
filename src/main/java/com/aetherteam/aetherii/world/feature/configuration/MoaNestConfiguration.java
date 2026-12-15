package com.aetherteam.aetherii.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.FloatProviders;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record MoaNestConfiguration(BlockStateProvider nestBlock, FloatProvider radius, boolean spawnMoas) implements FeatureConfiguration {
    public static final Codec<MoaNestConfiguration> CODEC = RecordCodecBuilder.create((instance) -> instance.group(
            BlockStateProvider.CODEC.fieldOf("nest_block").forGetter(MoaNestConfiguration::nestBlock),
            FloatProviders.CODEC.fieldOf("radius").forGetter(MoaNestConfiguration::radius),
            Codec.BOOL.fieldOf("spawn_moas").orElse(false).forGetter(MoaNestConfiguration::spawnMoas)
    ).apply(instance, MoaNestConfiguration::new));
}