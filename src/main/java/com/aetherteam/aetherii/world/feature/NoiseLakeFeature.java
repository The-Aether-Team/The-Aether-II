package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.world.density.PerlinNoiseFunction;
import com.aetherteam.aetherii.world.feature.configuration.NoiseLakeConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.Fluids;

public class NoiseLakeFeature extends Feature<NoiseLakeConfiguration> {
    public NoiseLakeFeature(Codec<NoiseLakeConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoiseLakeConfiguration> context) { //todo see if its possible to improve the lake coasts according to the changes to CoastFeature

        BlockPos pos = context.origin();
        NoiseLakeConfiguration config = context.config();

        DensityFunction lakeYOffset = config.lakeYOffsetNoise();
        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(context.level().getSeed());
        lakeYOffset.mapAll(visitor);

        int chunkX = pos.getX() - (pos.getX() % 16);
        int chunkZ = pos.getZ() - (pos.getZ() % 16);

        double noiseStartValue = config.noiseStartValue();

        // Generates this feature chunk-wise
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int xCoord = chunkX + x;
                int zCoord = chunkZ + z;

                double yOffset = context.level().getLevel().getChunkSource().randomState().router().fluidLevelSpreadNoise().compute(new DensityFunction.SinglePointContext(xCoord, pos.getY(), zCoord));
                int height = (int) (config.height().minInclusive() + yOffset * -1);
                BlockPos layerPos = new BlockPos(xCoord, height, zCoord);

                if (!config.frozen()) {
                    placeShore(context, layerPos);
                }

                placeShoreLayer(context, layerPos, noiseStartValue, 2.0);
                placeLakeLayer(context, layerPos, 1, noiseStartValue + 0.025, 2.0);
                placeLakeLayer(context, layerPos, 2, noiseStartValue + 0.04, 0.75);
                placeLakeLayer(context, layerPos, 3, noiseStartValue + 0.045, 0.7);
                placeLakeLayer(context, layerPos, 4, noiseStartValue + 0.05, 0.625);
                placeLakeLayer(context, layerPos, 5, noiseStartValue + 0.055, 0.55);
                placeLakeLayer(context, layerPos, 6, noiseStartValue + 0.06, 0.475);
                placeLakeLayer(context, layerPos, 7, noiseStartValue + 0.065, 0.4);
                placeLakeLayer(context, layerPos, 8, noiseStartValue + 0.07, 0.3);
                placeLakeLayer(context, layerPos, 9, noiseStartValue + 0.075, 0.2);
                placeLakeLayer(context, layerPos, 10, noiseStartValue + 0.082, 0.1);
                placeLakeLayer(context, layerPos, 11, noiseStartValue + 0.05, 0.035);
            }
        }
        return true;
    }

    @SuppressWarnings("deprecation")
    public void placeLakeLayer(FeaturePlaceContext<NoiseLakeConfiguration> context, BlockPos layerPos, int offset, double noiseValue, double floorNoiseValue) {
        NoiseLakeConfiguration config = context.config();
        BlockPos pos = layerPos.below(offset);

        DensityFunction lakeNoise = config.lakeNoise();
        DensityFunction lakeFloorNoise = config.lakeFloorNoise();
        DensityFunction lakeBarrierNoise = config.lakeBarrierNoise();

        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(context.level().getSeed());

        lakeNoise.mapAll(visitor);
        lakeFloorNoise.mapAll(visitor);
        lakeBarrierNoise.mapAll(visitor);

        double density = lakeNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double floor = lakeFloorNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double barrier = lakeBarrierNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        int thickness = calculateThickness(barrier, pos.getY(), config.height().value()) + offset;

        // Determines the block to place at specific noise values
        WorldGenLevel level = context.level();
        if (density > noiseValue && density < 1.5) {
            if (floor < floorNoiseValue) {
                for (int i = 0; i < barrier; i++) {
                    if (!level.isEmptyBlock(pos)
                            && !level.isEmptyBlock(pos.east(thickness))
                            && !level.isEmptyBlock(pos.north(thickness))
                            && !level.isEmptyBlock(pos.south(thickness))
                            && !level.isEmptyBlock(pos.west(thickness))
                            && !level.isEmptyBlock(pos.below(2))
                            && (!level.getBlockState(pos.above()).isSolid() || level.getBlockState(pos.above()).is(AetherIIBlocks.ARCTIC_ICE) || level.getBlockState(pos.above()).is(AetherIIBlocks.FRAGILE_ARCTIC_ICE))
                    ) {
                        if (pos.getY() == config.height().value() - 1 && config.frozen()) {
                            this.setBlock(level, pos, config.iceBlock().getState(level, context.random(), pos));
                        }
                        else this.setBlock(level, pos, Blocks.WATER.defaultBlockState());
                        this.setBlock(level, pos.below(), config.underwaterBlock().getState(level, context.random(), pos.below()));
                        if (level.isEmptyBlock(pos.below(2))) {
                            this.setBlock(level, pos.below(2), AetherIIBlocks.HOLYSTONE.get().defaultBlockState());
                        }
                    }
                }
            }
        }
    }

    @SuppressWarnings("deprecation")
    public void placeShoreLayer(FeaturePlaceContext<NoiseLakeConfiguration> context, BlockPos pos, double noiseValue, double floorNoiseValue) {
        NoiseLakeConfiguration config = context.config();

        DensityFunction lakeNoise = config.lakeNoise();
        DensityFunction lakeFloorNoise = config.lakeFloorNoise();
        DensityFunction lakeBarrierNoise = config.lakeBarrierNoise();
        DensityFunction lakeWaterfallNoise = config.lakeWaterfallNoise();

        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(context.level().getSeed());

        lakeNoise.mapAll(visitor);
        lakeFloorNoise.mapAll(visitor);
        lakeBarrierNoise.mapAll(visitor);
        lakeWaterfallNoise.mapAll(visitor);

        double density = lakeNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double floor = lakeFloorNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double barrier = lakeBarrierNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double waterfalls = lakeWaterfallNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        int thickness = config.frozen() ? calculateThickness(barrier, pos.getY(), config.height().value()) : calculateShoreThickness(barrier, waterfalls, pos.getY(), config.height().value(), pos.getY() > config.height().minInclusive());

        // Determines the block to place at specific noise values
        WorldGenLevel level = context.level();
        if (density > noiseValue && density < 1.5) {
            if (floor < floorNoiseValue) {
                for (int i = 0; i < barrier; i++) {
                    if (!level.isEmptyBlock(pos)
                            && !level.isEmptyBlock(pos.below().east(thickness))
                            && !level.isEmptyBlock(pos.below().north(thickness))
                            && !level.isEmptyBlock(pos.below().south(thickness))
                            && !level.isEmptyBlock(pos.below().west(thickness))
                            && !level.isEmptyBlock(pos.below().below(2))
                            && !level.getBlockState(pos.above()).isSolid()
                    ) {
                        this.setBlock(level, pos, Blocks.AIR.defaultBlockState());
                        if (thickness > 1) {
                            this.setBlock(level, pos.below(), config.shoreBlock().getState(level, context.random(), pos.below()));
                        } else {
                            this.setBlock(level, pos, Blocks.AIR.defaultBlockState());
                            level.setBlock(pos.below(), Fluids.WATER.defaultFluidState().createLegacyBlock(), 2);
                            level.scheduleTick(pos.below(), Fluids.WATER.defaultFluidState().getType(), 0);
                        }
                        this.setBlock(level, pos.below(2), AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());

                        for (int j = 1; j < 4; j++) {
                            // Removes floating vegetation above lakes
                            if (level.getBlockState(pos.above(j)).is(AetherIITags.Blocks.LAKE_VEGETATION_REPLACEABLES)) {
                                this.setBlock(level, pos.above(), Blocks.AIR.defaultBlockState());
                            }
                        }
                    }
                }
            }
        }
    }

    public void placeShore(FeaturePlaceContext<NoiseLakeConfiguration> context, BlockPos pos) {
        NoiseLakeConfiguration config = context.config();

        DensityFunction lakeNoise = config.lakeNoise();
        DensityFunction shoreNoise = config.shoreNoise();

        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(context.level().getSeed());

        lakeNoise.mapAll(visitor);
        shoreNoise.mapAll(visitor);

        double density = lakeNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double shore = shoreNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));

        // Determinds the block to place at specific noise values
        WorldGenLevel level = context.level();
        if (density > config.shoreStartValue() + shore) {
            if (level.getBlockState(pos.below()).is(AetherIITags.Blocks.AETHER_GROUND_BLOCKS) && level.getBlockState(pos.above()).is(AetherIITags.Blocks.AETHER_GROUND_BLOCKS)) {
                this.setBlock(level, pos.below(), config.shoreBlock().getState(level, context.random(), pos.below()));
                for (int i = 0; i < 5; i++) {
                    this.setBlock(level, new BlockPos(pos.getX(), pos.getY() + i, pos.getZ()), Blocks.AIR.defaultBlockState());
                }
            }
        }

        // Blends the shores with the surrounding terrain
        /*
        if (density > config.shoreStartValue() + shore - 0.005) {
            if (level.getBlockState(pos.above()).is(AetherIIBlocks.AETHER_GRASS_BLOCK)) {
                this.setBlock(level, pos.below(), AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());
                this.setBlock(level, pos, AetherIIBlocks.AETHER_GRASS_BLOCK.get().defaultBlockState());
                this.setBlock(level, pos.above(), Blocks.AIR.defaultBlockState());
            }

            if (level.getBlockState(pos.above(2)).is(AetherIIBlocks.AETHER_GRASS_BLOCK)) {
                this.setBlock(level, pos.below(), AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());
                this.setBlock(level, pos, AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());
                this.setBlock(level, pos.above(), AetherIIBlocks.AETHER_GRASS_BLOCK.get().defaultBlockState());
                this.setBlock(level, pos.above(2), Blocks.AIR.defaultBlockState());
            }

            // Removes floating vegetation above shores
            if (level.getBlockState(pos.above()).is(AetherIITags.Blocks.LAKE_VEGETATION_REPLACEABLES) || level.getBlockState(pos.above(2)).is(AetherIITags.Blocks.LAKE_VEGETATION_REPLACEABLES)) {
                this.setBlock(level, pos.above(), Blocks.AIR.defaultBlockState());
            }
        }


         */
    }

    public int calculateThickness(double barrier, int y, int height) {
        return (int) (y == height ? barrier / 2 : barrier);
    }

    public int calculateShoreThickness(double barrier, double waterfalls, int y, int height, boolean elevated) {
        return waterfalls > (elevated ? 0.225 : 0.275) ? 0 : (int) (y == height ? barrier / 2 : barrier);
    }
}