package com.aetherteam.aetherii.world.carvers;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.CarverDebugSettings;
import net.minecraft.world.level.levelgen.carver.CaveCarverConfiguration;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public class HolyIslesCarverConfiguration extends CaveCarverConfiguration {
    public static final Codec<HolyIslesCarverConfiguration> CODEC = RecordCodecBuilder.create((i) -> i.group(
            CaveCarverConfiguration.CODEC.fieldOf("carver").forGetter((c) -> c),
            ResourceKey.codec(Registries.NOISE).fieldOf("noise").forGetter((c) -> c.noise)
    ).apply(i, HolyIslesCarverConfiguration::new));

    public final ResourceKey<NormalNoise.NoiseParameters> noise;

    public HolyIslesCarverConfiguration(float probability, HeightProvider y, FloatProvider yScale, VerticalAnchor lavaLevel, CarverDebugSettings debugSettings, HolderSet<Block> replaceable, FloatProvider horizontalRadiusMultiplier, FloatProvider verticalRadiusMultiplier, FloatProvider floorLevel, ResourceKey<NormalNoise.NoiseParameters> noise) {
        super(probability, y, yScale, lavaLevel, debugSettings, replaceable, horizontalRadiusMultiplier, verticalRadiusMultiplier, floorLevel);
        this.noise = noise;
    }

    public HolyIslesCarverConfiguration(float probability, HeightProvider y, FloatProvider yScale, VerticalAnchor lavaLevel, HolderSet<Block> replaceable, FloatProvider horizontalRadiusMultiplier, FloatProvider verticalRadiusMultiplier, FloatProvider floorLevel, ResourceKey<NormalNoise.NoiseParameters> noise) {
        this(probability, y, yScale, lavaLevel, CarverDebugSettings.DEFAULT, replaceable, horizontalRadiusMultiplier, verticalRadiusMultiplier, floorLevel, noise);
    }

    public HolyIslesCarverConfiguration(CaveCarverConfiguration carver, ResourceKey<NormalNoise.NoiseParameters> noise) {
        this(carver.probability, carver.y, carver.yScale, carver.lavaLevel, carver.debugSettings, carver.replaceable, carver.horizontalRadiusMultiplier, carver.verticalRadiusMultiplier, carver.floorLevel, noise);
    }
}
