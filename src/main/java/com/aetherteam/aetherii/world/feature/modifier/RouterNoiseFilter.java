package com.aetherteam.aetherii.world.feature.modifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public class RouterNoiseFilter extends PlacementFilter {
    public static final MapCodec<RouterNoiseFilter> CODEC = RecordCodecBuilder.mapCodec((codec) -> codec.group(
            Functions.CODEC.fieldOf("noise").forGetter((modifier) -> modifier.noise),
            Codec.FLOAT.fieldOf("min").forGetter((modifier) -> modifier.min),
            Codec.FLOAT.fieldOf("max").forGetter((modifier) -> modifier.max)
    ).apply(codec, RouterNoiseFilter::new));
    private final Functions noise;
    private final float min;
    private final float max;

    public RouterNoiseFilter(Functions noise, float min, float max) {
        this.noise = noise;
        this.min = min;
        this.max = max;
    }

    @Override
    protected boolean shouldPlace(PlacementContext placementContext, RandomSource randomSource, BlockPos blockPos) {
        if (placementContext.getLevel().getChunkSource() instanceof ServerChunkCache serverChunkCache) {
            NoiseRouter randomState = serverChunkCache.randomState().router();
            DensityFunction densityFunction = switch (this.noise) {
                case BARRIER_NOISE -> randomState.barrierNoise();
                case FLUID_LEVEL_FLOODEDNESS_NOISE -> randomState.fluidLevelFloodednessNoise();
                case FLUID_LEVEL_SPREAD_NOISE -> randomState.fluidLevelSpreadNoise();
                case LAVA_NOISE -> randomState.lavaNoise();
                case TEMPERATURE -> randomState.temperature();
                case VEGETATION -> randomState.vegetation();
                case CONTINENTS -> randomState.continents();
                case EROSION -> randomState.erosion();
                case DEPTH -> randomState.depth();
                case RIDGES -> randomState.ridges();
                case PRELIMINARY_SURFACE_LEVEL -> randomState.preliminarySurfaceLevel();
                case FINAL_DENSITY -> randomState.finalDensity();
                case VEIN_TOGGLE -> randomState.veinToggle();
                case VEIN_RIDGED -> randomState.veinRidged();
                case VEIN_GAP -> randomState.veinGap();
            };
            double value = densityFunction.compute(new DensityFunction.SinglePointContext(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
            return value >= this.min && value <= this.max;
        }
        return false;
    }

    @Override
    public PlacementModifierType<?> type() {
        return AetherIIPlacementModifierTypes.ROUTER_NOISE_FILTER.get();
    }

    public enum Functions implements StringRepresentable {
        BARRIER_NOISE,
        FLUID_LEVEL_FLOODEDNESS_NOISE,
        FLUID_LEVEL_SPREAD_NOISE,
        LAVA_NOISE,
        TEMPERATURE,
        VEGETATION,
        CONTINENTS,
        EROSION,
        DEPTH,
        RIDGES,
        PRELIMINARY_SURFACE_LEVEL,
        FINAL_DENSITY,
        VEIN_TOGGLE,
        VEIN_RIDGED,
        VEIN_GAP;

        public static final StringRepresentable.EnumCodec<Functions> CODEC = StringRepresentable.fromEnum(Functions::values);

        @Override
        public String getSerializedName() {
            return this.name();
        }
    }
}
