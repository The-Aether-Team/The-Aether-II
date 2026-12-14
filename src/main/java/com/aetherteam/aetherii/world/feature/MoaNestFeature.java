package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.block.miscellaneous.MoaEggBlock;
import com.aetherteam.aetherii.entity.AetherIIEntityTypes;
import com.aetherteam.aetherii.entity.ai.brain.MoaAi;
import com.aetherteam.aetherii.entity.passive.Moa;
import com.aetherteam.aetherii.world.feature.configuration.MoaNestConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class MoaNestFeature extends Feature<MoaNestConfiguration> {
    public MoaNestFeature(Codec<MoaNestConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<MoaNestConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos pos = context.origin();
        RandomSource random = context.random();
        MoaNestConfiguration config = context.config();
        float radius = random.nextInt(config.additionalRadius()) + config.baseRadius();

        boolean success = placeNest(level, config.nestBlock(), pos.below(), radius, random);
        success = placeNest(level, config.nestBlock(), pos, radius + 1.0F, random) || success;
        success = placeNest(level, BlockStateProvider.simple(Blocks.AIR), pos, radius, random) || success;

        success = placeNest(level, BlockStateProvider.simple(Blocks.AIR), pos.above(), radius + 1, random) || success;
        success = placeNest(level, BlockStateProvider.simple(Blocks.AIR), pos.above(2), radius, random) || success;

        if (success) {
            if (config.spawnMoas()) {
                Moa.KeratinColor keratinColor = Moa.KeratinColor.getRandom(random, false);
                Moa.EyeColor eyeColor = Moa.EyeColor.getRandom(random, false);
                Moa.FeatherColor featherColor = Moa.FeatherColor.getRandom(random, false);
                Moa.FeatherShape featherShape = Moa.FeatherShape.getRandom(random, false);
                this.setBlock(level, pos, AetherIIBlocks.MOA_EGG.get().defaultBlockState().setValue(MoaEggBlock.KERATIN, keratinColor).setValue(MoaEggBlock.EYES, eyeColor).setValue(MoaEggBlock.FEATHERS, featherColor).setValue(MoaEggBlock.FEATHER_SHAPE, featherShape).setValue(MoaEggBlock.WILD, true));
                for (int i = 0; i < 1; i++) {
                    Moa moa = AetherIIEntityTypes.MOA.get().create(level.getLevel(), EntitySpawnReason.CHUNK_GENERATION);
                    assert moa != null;
                    moa.setPos(pos.getCenter().add(i, 0, i));
                    MoaAi.initMoaHomeMemories(moa, level.getRandom());
                    moa.setBaby(false);
                    moa.setKeratinColor(keratinColor);
                    moa.setEyeColor(eyeColor);
                    moa.setFeatherColor(featherColor);
                    moa.setFeatherShape(featherShape);
                    level.addFreshEntity(moa);
                }
            }
            return true;
        }
        return success;
    }

    public static boolean placeNest(WorldGenLevel level, BlockStateProvider blockProvider, BlockPos center, float radius, RandomSource random) {
        float radiusSq = radius * radius;
        boolean success = placeNestBlock(level, blockProvider, center, random);
        for (int z = 0; z < radius; z++) {
            for (int x = 0; x < radius; x++) {
                if (x * x + z * z > radiusSq) continue;
                success = placeNestBlock(level, blockProvider, center.offset(x, 0, z), random) || success;
                success = placeNestBlock(level, blockProvider, center.offset(-x, 0, -z), random) || success;
                success = placeNestBlock(level, blockProvider, center.offset(-z, 0, x), random) || success;
                success = placeNestBlock(level, blockProvider, center.offset(z, 0, -x), random) || success;
            }
        }
        return success;
    }

    @SuppressWarnings("UnusedReturnValue")
    public static boolean placeNestBlock(WorldGenLevel level, BlockStateProvider provider, BlockPos pos, RandomSource random) {
        BlockState state = provider.getState(level, random, pos);
        if (!level.getBlockState(pos).is(BlockTags.LOGS_THAT_BURN)) {
            if (state.isAir() || !level.getBlockState(pos).is(BlockTags.LOGS)) {
                return level.setBlock(pos, state, 3);
            }
        } else {
            return false;
        }
        return false;
    }
}