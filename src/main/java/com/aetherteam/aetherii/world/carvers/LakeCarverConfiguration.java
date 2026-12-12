package com.aetherteam.aetherii.world.carvers;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.CarverConfiguration;
import net.minecraft.world.level.levelgen.carver.CarverDebugSettings;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;

public class LakeCarverConfiguration extends CarverConfiguration {
    public static final Codec<LakeCarverConfiguration> CODEC = RecordCodecBuilder.create((instance) -> instance.group(
            CarverConfiguration.CODEC.fieldOf("carver").forGetter((c) -> c),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("lake_noise").forGetter((c) -> c.lakeNoise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("lake_y_offset_noise").forGetter((c) -> c.lakeYOffsetNoise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("lake_floor_noise").forGetter((c) -> c.lakeFloorNoise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("lake_barrier_noise").forGetter((c) -> c.lakeBarrierNoise),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("lake_waterfall_noise").forGetter((c) -> c.lakeWaterfallNoise),
            Codec.DOUBLE.fieldOf("noise_start_value").forGetter((c) -> c.noiseStartValue),
            ConstantInt.MAP_CODEC.fieldOf("height").forGetter((c) -> c.height),
            BlockStateProvider.CODEC.fieldOf("underwater_block").forGetter((c) -> c.underwaterBlock),
            Codec.DOUBLE.fieldOf("shore_start_value").forGetter((c) -> c.shoreStartValue),
            BlockStateProvider.CODEC.fieldOf("shore_block").forGetter((c) -> c.shoreBlock),
            DensityFunction.HOLDER_HELPER_CODEC.fieldOf("shore_noise").forGetter((c) -> c.shoreNoise),
            BlockStateProvider.CODEC.fieldOf("ice_block").forGetter((c) -> c.iceBlock),
            Codec.BOOL.fieldOf("frozen").orElse(false).forGetter((c) -> c.frozen)
    ).apply(instance, LakeCarverConfiguration::new));
    public final DensityFunction lakeNoise;
    public final DensityFunction lakeYOffsetNoise;
    public final DensityFunction lakeFloorNoise;
    public final DensityFunction lakeBarrierNoise;
    public final DensityFunction lakeWaterfallNoise;
    public final double noiseStartValue;
    public final ConstantInt height;
    public final BlockStateProvider underwaterBlock;
    public final double shoreStartValue;
    public final BlockStateProvider shoreBlock;
    public final DensityFunction shoreNoise;
    public final BlockStateProvider iceBlock;
    public final boolean frozen;

    public LakeCarverConfiguration(float probability, HeightProvider y, FloatProvider yScale, VerticalAnchor lavaLevel, CarverDebugSettings debugSettings, HolderSet<Block> replaceable, DensityFunction lakeNoise, DensityFunction lakeYOffsetNoise, DensityFunction lakeFloorNoise, DensityFunction lakeBarrierNoise, DensityFunction lakeWaterfallNoise, double noiseStartValue, ConstantInt height, BlockStateProvider underwaterBlock, double shoreStartValue, BlockStateProvider shoreBlock, DensityFunction shoreNoise, BlockStateProvider iceBlock, boolean frozen) {
        super(probability, y, yScale, lavaLevel, debugSettings, replaceable);
        this.lakeNoise = lakeNoise;
        this.lakeYOffsetNoise = lakeYOffsetNoise;
        this.lakeFloorNoise = lakeFloorNoise;
        this.lakeBarrierNoise = lakeBarrierNoise;
        this.lakeWaterfallNoise = lakeWaterfallNoise;
        this.noiseStartValue = noiseStartValue;
        this.height = height;
        this.underwaterBlock = underwaterBlock;
        this.shoreStartValue = shoreStartValue;
        this.shoreBlock = shoreBlock;
        this.shoreNoise = shoreNoise;
        this.iceBlock = iceBlock;
        this.frozen = frozen;
    }

    public LakeCarverConfiguration(CarverConfiguration carver, DensityFunction lakeNoise, DensityFunction lakeYOffsetNoise, DensityFunction lakeFloorNoise, DensityFunction lakeBarrierNoise, DensityFunction lakeWaterfallNoise, double noiseStartValue, ConstantInt height, BlockStateProvider underwaterBlock, double shoreStartValue, BlockStateProvider shoreBlock, DensityFunction shoreNoise, BlockStateProvider iceBlock, boolean frozen) {
        this(carver.probability, carver.y, carver.yScale, carver.lavaLevel, carver.debugSettings, carver.replaceable, lakeNoise, lakeYOffsetNoise, lakeFloorNoise, lakeBarrierNoise, lakeWaterfallNoise, noiseStartValue, height, underwaterBlock, shoreStartValue, shoreBlock, shoreNoise, iceBlock, frozen);
    }
}
