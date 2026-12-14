package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.ArrayList;
import java.util.List;

public class HestveilFeature extends Feature<NoneFeatureConfiguration> {
    public HestveilFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        List<BlockPos> hestveilPositions = new ArrayList<>();

        Iterable<BlockPos> randomPositions = random.nextInt(4) == 0
                ? BlockPos.randomInCube(random, 15, origin, 2)
                : BlockPos.randomInCube(random, 5, origin, 1);

        randomPositions.forEach(center -> {
            int i = random.nextInt(2);
            int j = random.nextInt(2);

            for (int x = -4; x < 4; x++) {
                for (int y = -4; y < 4; y++) {
                    for (int z = -4; z < 4; z++) {
                        if (x * x + y * y + z * z < (2 + i) * (2 + j)) {
                            BlockPos pos = center.offset(x, y, z);
                            if (level.getBlockState(pos).isSolid()) {
                                hestveilPositions.add(pos);
                            }
                        }
                    }
                }
            }
        });

        for (int x = -4; x < 4; x++) {
            for (int y = -4; y < 4; y++) {
                for (int z = -4; z < 4; z++) {
                    if (x * x + y * y + z * z < 3 * 3) {
                        BlockPos pos = origin.offset(x, y, z);
                        if (level.getBlockState(pos).isSolid()) {
                            hestveilPositions.add(pos);
                        }
                    }
                }
            }
        }

        if (!hestveilPositions.isEmpty()) {
            for (BlockPos hestveilPos : hestveilPositions) {
                if ((hestveilPositions.contains(hestveilPos.north()) || level.getBlockState(hestveilPos.north()).isSolid())
                        && (hestveilPositions.contains(hestveilPos.east()) || level.getBlockState(hestveilPos.east()).isSolid())
                        && (hestveilPositions.contains(hestveilPos.south()) || level.getBlockState(hestveilPos.south()).isSolid())
                        && (hestveilPositions.contains(hestveilPos.west()) || level.getBlockState(hestveilPos.west()).isSolid())
                        && (hestveilPositions.contains(hestveilPos.above()) || level.getBlockState(hestveilPos.above()).isSolid())
                        && (hestveilPositions.contains(hestveilPos.below()) || level.getBlockState(hestveilPos.below()).isSolid())) {
                    level.setBlock(hestveilPos, AetherIIBlocks.HESTVEIL.get().defaultBlockState(), 2);
                }
            }
            return true;
        }

        return false;
    }
}
