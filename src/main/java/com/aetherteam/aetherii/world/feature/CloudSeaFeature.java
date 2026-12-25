package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.world.density.NormalNoiseFunction;
import com.aetherteam.aetherii.world.feature.configuration.CloudSeaConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

import java.util.HashSet;
import java.util.Set;

public class CloudSeaFeature extends Feature<CloudSeaConfiguration> {
    public CloudSeaFeature(Codec<CloudSeaConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CloudSeaConfiguration> context) {
        CloudSeaConfiguration config = context.config();
        WorldGenLevel level = context.level();
        RandomSource random = context.random();

        DensityFunction cloudNoise = config.cloudNoise();
        DensityFunction yOffsetNoise = config.yOffset();

        DensityFunction.Visitor visitor = NormalNoiseFunction.createOrGetVisitor(level.getSeed());

        cloudNoise.mapAll(visitor);
        yOffsetNoise.mapAll(visitor);

        Set<BlockPos> positions = new HashSet<>();

        // This should be placed, once per chunk
        int chunkX = context.origin().getX() - (context.origin().getX() % 16);
        int chunkZ = context.origin().getZ() - (context.origin().getZ() % 16);
        // Place blocks across the entire chunk
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                // calculate new coords based on the for loops' values
                int xCoord = chunkX + x;
                int zCoord = chunkZ + z;
                DensityFunction.SinglePointContext functionContext = new DensityFunction.SinglePointContext(xCoord, config.yLevel(), zCoord);
                // The main cloud noise is what is used for the distinction of gaps and non-gaps
                double cloudCalc = cloudNoise.compute(functionContext);
                // A Y offset is then calculated and applied using a second, smoother and larger noise
                double offsetCalc = yOffsetNoise.compute(functionContext);
                float realOffset =  cosineInterp((float) Mth.inverseLerp(offsetCalc, -0.5, 0.5), 0F, (float) config.maxYOffset());
                // We don't need to, and shouldn't, generate anything if the cloud noise value is below zero
                if (cloudCalc >= 0) {
                    // Interpolate for some extra smoothness
                    float realCloud = cosineInterp((float) Mth.clamp(cloudCalc, 0, 1), 0, 1);
                    // Calculate how many blocks up from the main y offset plane should be generated
                    float blocksUp = Mth.lerp(realCloud, 0F, (float) config.cloudRadius()) + realOffset;
                    // Calculate how many blocks down from the main y offset plane should be generated
                    float blocksDown = Mth.lerp(realCloud, 0F, (float) config.cloudRadius() - 1F) - realOffset;
                    // Floor these values and then place the blocks
                    for (int i = Mth.floor(-blocksDown); i <= Mth.floor(blocksUp); i++) {
                        int y = Mth.clamp(config.yLevel() + i, context.level().getMinY(), context.level().getMaxY());
                        BlockPos pos = new BlockPos(xCoord, y, zCoord);
                        if (config.predicate().test(context.level(), pos)) {
                            positions.add(pos);
                        }
                    }
                }
            }
        }
        for (BlockPos pos : positions) {
            BlockState state = config.block().getState(level, context.random(), pos);
            this.setBlock(context.level(), pos, state);
            if (random.nextInt(3) == 0) {
                BlockPos offsetPos = pos.offset(random.nextBoolean() ? 1 : -1, 0, 0);
                if ((!positions.contains(offsetPos) && config.predicate().test(context.level(), offsetPos))
                        || (state.getBlock() != config.block().getState(level, context.random(), offsetPos).getBlock() && (config.predicate().test(context.level(), offsetPos) || level.getBlockState(offsetPos).is(AetherIITags.Blocks.AERCLOUDS)))) {
                    this.setBlock(context.level(), offsetPos, state);
                }
            }
        }
        return true;
    }
    
    private static float cosineInterp(float progress, float start, float end) {
        return (-Mth.cos((float) (Math.PI * progress)) + 1F) * 0.5F * (end - start) + start;
    }
}