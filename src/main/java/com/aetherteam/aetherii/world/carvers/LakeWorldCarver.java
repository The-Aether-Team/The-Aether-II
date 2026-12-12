package com.aetherteam.aetherii.world.carvers;

import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.data.resources.registries.AetherIIDimensions;
import com.aetherteam.aetherii.world.density.PerlinNoiseFunction;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.material.Fluids;

import java.util.Objects;
import java.util.function.Function;

public class LakeWorldCarver extends WorldCarver<LakeCarverConfiguration> {
    public LakeWorldCarver(Codec<LakeCarverConfiguration> configurationFactory) {
        super(configurationFactory);
    }

    public boolean isStartChunk(LakeCarverConfiguration config, RandomSource random) {
        return true;
    }

    public boolean carve(
            CarvingContext context,
            LakeCarverConfiguration config,
            ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomeGetter,
            RandomSource random,
            Aquifer aquifer,
            ChunkPos sourceChunkPos,
            CarvingMask mask
    ) {
        DensityFunction lakeYOffset = config.lakeYOffsetNoise;
        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(0); //todo
        //DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(Objects.requireNonNull(Objects.requireNonNull(Objects.requireNonNull(chunk.getLevel()).getServer()).getLevel(AetherIIDimensions.AETHER_HOLY_ISLES_LEVEL)).getSeed()); //todo
        lakeYOffset.mapAll(visitor);

        BlockPos pos = new BlockPos(sourceChunkPos.getBlockX(random.nextInt(16)), 0, sourceChunkPos.getBlockZ(random.nextInt(16)));

        int chunkX = pos.getX() - (pos.getX() % 16);
        int chunkZ = pos.getZ() - (pos.getZ() % 16);
        double noiseStartValue = config.noiseStartValue;

        // Generates this feature chunk-wise
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int xCoord = chunkX + x;
                int zCoord = chunkZ + z;

//                double yOffset = Objects.requireNonNull(chunk.getLevel().getServer().getLevel(AetherIIDimensions.AETHER_HOLY_ISLES_LEVEL)).getLevel().getChunkSource().randomState().router().fluidLevelSpreadNoise().compute(new DensityFunction.SinglePointContext(xCoord, pos.getY(), zCoord));
   //             int height = (int) (config.height.minInclusive() + yOffset * -1); //todo
                int height = config.height.minInclusive();
                BlockPos layerPos = new BlockPos(xCoord, height, zCoord);

                if (!config.frozen) {
                    placeShore(config, chunk, layerPos);
                }

                placeShoreLayer(config, chunk, layerPos, noiseStartValue, 1.0);
                placeLakeLayer(config, chunk, layerPos.below(1), noiseStartValue + 0.025, 0.8);
                placeLakeLayer(config, chunk, layerPos.below(2), noiseStartValue + 0.04, 0.75);
                placeLakeLayer(config, chunk, layerPos.below(3), noiseStartValue + 0.045, 0.7);
                placeLakeLayer(config, chunk, layerPos.below(4), noiseStartValue + 0.05, 0.625);
                placeLakeLayer(config, chunk, layerPos.below(5), noiseStartValue + 0.055, 0.55);
                placeLakeLayer(config, chunk, layerPos.below(6), noiseStartValue + 0.06, 0.475);
                placeLakeLayer(config, chunk, layerPos.below(7), noiseStartValue + 0.065, 0.4);
                placeLakeLayer(config, chunk, layerPos.below(8), noiseStartValue + 0.07, 0.3);
                placeLakeLayer(config, chunk, layerPos.below(9), noiseStartValue + 0.075, 0.2);
                placeLakeLayer(config, chunk, layerPos.below(10), noiseStartValue + 0.082, 0.1);
                placeLakeLayer(config, chunk, layerPos.below(11), noiseStartValue + 0.05, 0.035);
            }
        }
        return true;
    }

    @SuppressWarnings("deprecation")
    public void placeLakeLayer(LakeCarverConfiguration config, ChunkAccess chunk, BlockPos pos, double noiseValue, double floorNoiseValue) {
        DensityFunction lakeNoise = config.lakeNoise;
        DensityFunction lakeFloorNoise = config.lakeFloorNoise;
        DensityFunction lakeBarrierNoise = config.lakeBarrierNoise;

        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(0); //todo

        lakeNoise.mapAll(visitor);
        lakeFloorNoise.mapAll(visitor);
        lakeBarrierNoise.mapAll(visitor);

        double density = lakeNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double floor = lakeFloorNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double barrier = lakeBarrierNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        int thickness = calculateThickness(barrier, pos.getY(), config.height.value());

        // Determines the block to place at specific noise values
        if (density > noiseValue && density < 1.5) {
            if (floor < floorNoiseValue) {
                for (int i = 0; i < barrier; i++) {
                    if (!chunk.getBlockState(pos).isAir()
                            && !chunk.getBlockState(pos.east(thickness)).isAir()
                            && !chunk.getBlockState(pos.north(thickness)).isAir()
                            && !chunk.getBlockState(pos.south(thickness)).isAir()
                            && !chunk.getBlockState(pos.west(thickness)).isAir()
                            && !chunk.getBlockState(pos.below(2)).isAir()
                            && (!chunk.getBlockState(pos.above()).isSolid() || chunk.getBlockState(pos.above()).is(AetherIIBlocks.ARCTIC_ICE) || chunk.getBlockState(pos.above()).is(AetherIIBlocks.FRAGILE_ARCTIC_ICE))
                    ) {
                        if (pos.getY() == config.height.value() - 1 && config.frozen) {
//                            chunk.setBlockState(pos, config.iceBlock.getState(level, context.randomState().aquiferRandom().at(pos), pos)); //todo
                            chunk.setBlockState(pos, Blocks.AIR.defaultBlockState());
                        }
                        else chunk.setBlockState(pos, Blocks.WATER.defaultBlockState());
//                        chunk.setBlockState(pos.below(), config.underwaterBlock.getState(level, context.randomState().aquiferRandom().at(pos), pos.below())); //todo
                        chunk.setBlockState(pos.below(), AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState());
                        if (chunk.getBlockState(pos.below(2)).isAir()) {
                            chunk.setBlockState(pos.below(2), AetherIIBlocks.HOLYSTONE.get().defaultBlockState());
                        }
                    }
                }
            }
        }
    }

    @SuppressWarnings("deprecation")
    public void placeShoreLayer(LakeCarverConfiguration config, ChunkAccess chunk, BlockPos pos, double noiseValue, double floorNoiseValue) {
        DensityFunction lakeNoise = config.lakeNoise;
        DensityFunction lakeFloorNoise = config.lakeFloorNoise;
        DensityFunction lakeBarrierNoise = config.lakeBarrierNoise;
        DensityFunction lakeWaterfallNoise = config.lakeWaterfallNoise;

        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(0); //todo

        lakeNoise.mapAll(visitor);
        lakeFloorNoise.mapAll(visitor);
        lakeBarrierNoise.mapAll(visitor);
        lakeWaterfallNoise.mapAll(visitor);

        double density = lakeNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double floor = lakeFloorNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double barrier = lakeBarrierNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double waterfalls = lakeWaterfallNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        int thickness = config.frozen ? calculateThickness(barrier, pos.getY(), config.height.value()) : calculateShoreThickness(barrier, waterfalls, pos.getY(), config.height.value());

        // Determines the block to place at specific noise values
        if (density > noiseValue && density < 1.5) {
            if (floor < floorNoiseValue) {
                for (int i = 0; i < barrier; i++) {
                    if (!chunk.getBlockState(pos).isAir()
                            && !chunk.getBlockState(pos.below().east(thickness)).isAir()
                            && !chunk.getBlockState(pos.below().north(thickness)).isAir()
                            && !chunk.getBlockState(pos.below().south(thickness)).isAir()
                            && !chunk.getBlockState(pos.below().west(thickness)).isAir()
                            && !chunk.getBlockState(pos.below().below(2)).isAir()
                            && !chunk.getBlockState(pos.above()).isSolid()
                    ) {
                        chunk.setBlockState(pos, Blocks.AIR.defaultBlockState());
                        if (thickness > 1) {
//                            this.setBlockState(pos.below(), config.shoreBlock().getState(level, context.random(), pos.below()));
                            chunk.setBlockState(pos.below(), AetherIIBlocks.QUICKSOIL.get().defaultBlockState());
                        } else {
                            chunk.setBlockState(pos, Blocks.AIR.defaultBlockState());
                            chunk.setBlockState(pos.below(), Fluids.WATER.defaultFluidState().createLegacyBlock(), 2);
                            chunk.markPosForPostprocessing(pos.below());
                        }
                        chunk.setBlockState(pos.below(2), AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());

                        // Removes floating vegetation above lakes
                        if (chunk.getBlockState(pos.above()).is(AetherIITags.Blocks.LAKE_VEGETATION_REPLACEABLES) || chunk.getBlockState(pos.above(2)).is(AetherIITags.Blocks.LAKE_VEGETATION_REPLACEABLES)) {
                            chunk.setBlockState(pos.above(), Blocks.AIR.defaultBlockState());
                        }
                    }
                }
            }
        }
    }

    public void placeShore(LakeCarverConfiguration config, ChunkAccess chunk, BlockPos pos) {
        DensityFunction lakeNoise = config.lakeNoise;
        DensityFunction shoreNoise = config.shoreNoise;

        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(Objects.requireNonNull(Objects.requireNonNull(Objects.requireNonNull(chunk.getLevel()).getServer()).getLevel(AetherIIDimensions.AETHER_HOLY_ISLES_LEVEL)).getSeed()); //todo

        lakeNoise.mapAll(visitor);
        shoreNoise.mapAll(visitor);

        double density = lakeNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
        double shore = shoreNoise.compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));

        // Determinds the block to place at specific noise values
        if (density > config.shoreStartValue + shore) {
            if (chunk.getBlockState(pos.below()).is(AetherIITags.Blocks.AETHER_GROUND_BLOCKS) && chunk.getBlockState(pos.above()).is(AetherIITags.Blocks.AETHER_GROUND_BLOCKS)) {
                //chunk.setBlockState(pos.below(), config.shoreBlock.getState(chunk.getLevel().getLevelData().getW, chunk.getLevel().getRandom()));
                chunk.setBlockState(pos.below(), AetherIIBlocks.QUICKSOIL.get().defaultBlockState());
                for (int i = 0; i < 4; i++) {
                    chunk.setBlockState(new BlockPos(pos.getX(), pos.getY() + i, pos.getZ()), Blocks.AIR.defaultBlockState());
                }
            }
        }

        // Blends the shores with the surrounding terrain
        if (density > config.shoreStartValue + shore - 0.005) {
            if (chunk.getBlockState(pos.above()).is(AetherIIBlocks.AETHER_GRASS_BLOCK)) {
                chunk.setBlockState(pos.below(), AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());
                chunk.setBlockState(pos, AetherIIBlocks.AETHER_GRASS_BLOCK.get().defaultBlockState());
                chunk.setBlockState(pos.above(), Blocks.AIR.defaultBlockState());
            }

            if (chunk.getBlockState(pos.above(2)).is(AetherIIBlocks.AETHER_GRASS_BLOCK)) {
                chunk.setBlockState(pos.below(), AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());
                chunk.setBlockState(pos, AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());
                chunk.setBlockState(pos.above(), AetherIIBlocks.AETHER_GRASS_BLOCK.get().defaultBlockState());
                chunk.setBlockState(pos.above(2), Blocks.AIR.defaultBlockState());
            }

            // Removes floating vegetation above shores
            if (chunk.getBlockState(pos.above()).is(AetherIITags.Blocks.LAKE_VEGETATION_REPLACEABLES) || chunk.getBlockState(pos.above(2)).is(AetherIITags.Blocks.LAKE_VEGETATION_REPLACEABLES)) {
                chunk.setBlockState(pos.above(), Blocks.AIR.defaultBlockState());
            }
        }
    }

    public int calculateThickness(double barrier, int y, int height) {
        return (int) (y == height ? barrier / 2 : barrier);
    }

    public int calculateShoreThickness(double barrier, double waterfalls, int y, int height) {
        return waterfalls < 0.02 ? 0 : (int) (y == height ? barrier / 2 : barrier);
    }
}
