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
            Codec.INT.fieldOf("undercloud_limit").forGetter((c) -> c.undercloudLimit),
            ResourceKey.codec(Registries.NOISE).fieldOf("surface_dirt_floor_noise").forGetter((c) -> c.surfaceDirtFloorNoise),
            ResourceKey.codec(Registries.NOISE).fieldOf("underground_dirt_floor_noise").forGetter((c) -> c.surfaceDirtFloorNoise),
            ResourceKey.codec(Registries.NOISE).fieldOf("dirt_ceiling_noise").forGetter((c) -> c.dirtCeilingNoise),
            ResourceKey.codec(Registries.NOISE).fieldOf("dirt_ceiling_noise").forGetter((c) -> c.hestveilNoise)
    ).apply(i, HolyIslesCarverConfiguration::new));

    public final int undercloudLimit;
    public final ResourceKey<NormalNoise.NoiseParameters> surfaceDirtFloorNoise;
    public final ResourceKey<NormalNoise.NoiseParameters> undergroundDirtFloorNoise;
    public final ResourceKey<NormalNoise.NoiseParameters> dirtCeilingNoise;
    public final ResourceKey<NormalNoise.NoiseParameters> hestveilNoise;

    public HolyIslesCarverConfiguration(float probability, HeightProvider y, FloatProvider yScale, VerticalAnchor lavaLevel, CarverDebugSettings debugSettings, HolderSet<Block> replaceable, FloatProvider horizontalRadiusMultiplier, FloatProvider verticalRadiusMultiplier, FloatProvider floorLevel, int undercloudLimit, ResourceKey<NormalNoise.NoiseParameters> surfaceDirtFloorNoise, ResourceKey<NormalNoise.NoiseParameters> undergroundDirtFloorNoise, ResourceKey<NormalNoise.NoiseParameters> dirtCeilingNoise, ResourceKey<NormalNoise.NoiseParameters> hestveilNoise) {
        super(probability, y, yScale, lavaLevel, debugSettings, replaceable, horizontalRadiusMultiplier, verticalRadiusMultiplier, floorLevel);
        this.undercloudLimit = undercloudLimit;
        this.surfaceDirtFloorNoise = surfaceDirtFloorNoise;
        this.undergroundDirtFloorNoise = undergroundDirtFloorNoise;
        this.dirtCeilingNoise = dirtCeilingNoise;
        this.hestveilNoise = hestveilNoise;
    }

    public HolyIslesCarverConfiguration(float probability, HeightProvider y, FloatProvider yScale, VerticalAnchor lavaLevel, HolderSet<Block> replaceable, FloatProvider horizontalRadiusMultiplier, FloatProvider verticalRadiusMultiplier, FloatProvider floorLevel, int undercloudLimit, ResourceKey<NormalNoise.NoiseParameters> surfaceDirtFloorNoise, ResourceKey<NormalNoise.NoiseParameters> dirtCeilingNoise, ResourceKey<NormalNoise.NoiseParameters> undergroundDirtFloorNoise, ResourceKey<NormalNoise.NoiseParameters> hestveilNoise) {
        this(probability, y, yScale, lavaLevel, CarverDebugSettings.DEFAULT, replaceable, horizontalRadiusMultiplier, verticalRadiusMultiplier, floorLevel, undercloudLimit, surfaceDirtFloorNoise, undergroundDirtFloorNoise, dirtCeilingNoise, hestveilNoise);
    }

    public HolyIslesCarverConfiguration(CaveCarverConfiguration carver, int undercloudLimit, ResourceKey<NormalNoise.NoiseParameters> surfaceDirtFloorNoise, ResourceKey<NormalNoise.NoiseParameters> dirtCeilingNoise, ResourceKey<NormalNoise.NoiseParameters> undergroundDirtFloorNoise, ResourceKey<NormalNoise.NoiseParameters> hestveilNoise) {
        this(carver.probability, carver.y, carver.yScale, carver.lavaLevel, carver.debugSettings, carver.replaceable, carver.horizontalRadiusMultiplier, carver.verticalRadiusMultiplier, carver.floorLevel, undercloudLimit, surfaceDirtFloorNoise, undergroundDirtFloorNoise, dirtCeilingNoise, hestveilNoise);
    }
}
