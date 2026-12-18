package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.world.density.PerlinNoiseFunction;
import com.aetherteam.aetherii.world.feature.configuration.CrystalIslandConfiguration;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import org.joml.Vector2i;

import java.util.*;

public class CrystalIslandFeature extends Feature<CrystalIslandConfiguration> {
    public CrystalIslandFeature(Codec<CrystalIslandConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CrystalIslandConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos pos = context.origin().below(2);
        CrystalIslandConfiguration config = context.config();

        DensityFunction noise = config.noise();
        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(level.getSeed());
        noise.mapAll(visitor);

        Multimap<Vector2i, BlockPos> placeMap = this.placeCrystalIsland(level, pos, context, config, noise);
        int maxY = placeMap.values().stream().map(Vec3i::getY).max(Comparator.naturalOrder()).orElse(-1);

        if (!placeMap.isEmpty() && maxY != -1) {
            HashSet<BlockPos> vegetationPositions = new HashSet<>();

            for (Map.Entry<Vector2i, Collection<BlockPos>> entry : placeMap.asMap().entrySet()) {
                NavigableSet<BlockPos> entryValues = (NavigableSet<BlockPos>) entry.getValue();
                BlockPos topPosition = entryValues.getFirst();
                if (topPosition.getY() >= maxY - 2) {
                    level.setBlock(topPosition, config.surfaceState().getState(level, context.random(), topPosition), 2);
                    for (int i = 1; i <= 1 + context.random().nextInt(3); i++) {
                        BlockPos belowPos = topPosition.below(i);
                        if (entryValues.contains(belowPos)) {
                            level.setBlock(belowPos, config.dirtState().getState(level, context.random(), belowPos), 2);
                        }
                    }
                    vegetationPositions.add(topPosition.above());
                }
            }

            config.treeFeature().value().place(level, context.chunkGenerator(), context.random(), pos);

            for (BlockPos vegetationPos : vegetationPositions) {
                if (config.vegetationChance() > 0.0F && context.random().nextFloat() < config.vegetationChance()) {
                    config.vegetationFeature().ifPresent(placedFeatureHolder -> placedFeatureHolder.value().place(level, context.chunkGenerator(), context.random(), vegetationPos));
                }
            }

            return true;
        }
        return false;
    }

    public Multimap<Vector2i, BlockPos> placeCrystalIsland(WorldGenLevel level, BlockPos pos, FeaturePlaceContext<CrystalIslandConfiguration> context, CrystalIslandConfiguration config, DensityFunction noise) {
        Multimap<Vector2i, BlockPos> placePositions = Multimaps.newMultimap(new HashMap<>(), () -> new TreeSet<>(Comparator.comparingInt(Vec3i::getY).reversed()));
        Set<BlockPos> planPositions = new HashSet<>();

        RandomSource random = context.random();
        float radius = config.radius().sample(random);
        int height = config.height().sample(random);
        float inclineFactor = config.inclineFactor().sample(random);
        float scatterFactor = config.scatterFactor().sample(random);

        for (int i = height; i > 0; --i) {
            this.planDisk(level, new BlockPos(pos.getX(), pos.getY() - i, pos.getZ()), radius - (float) (i / 2), planPositions);

            for (BlockPos position : planPositions) {
                double density = noise.compute(new DensityFunction.SinglePointContext(position.getX(), position.getY(), position.getZ()));
                if (position.getY() == pos.getY() - i) {
                    double densitySmoothed = density - Mth.clamp(position.distToCenterSqr(pos.getX(), pos.getY() - i, pos.getZ()) * inclineFactor - radius * scatterFactor, 0, 10);
                    if (densitySmoothed > 0) {
                        level.setBlock(position, config.stoneState().getState(level, random, position), 2);
                        BlockState oreState = config.oreState().getState(level, random, pos);
                        if (!oreState.isAir()) {
                            level.setBlock(position, oreState, 2);
                        }
                        placePositions.put(new Vector2i(position.getX(), position.getZ()), position);
                    }
                }
            }
        }
        return placePositions;
    }

    public void planDisk(WorldGenLevel level, BlockPos center, float radius, Set<BlockPos> positions) {
        float radiusSq = radius * radius;
        this.planProvidedBlock(level, center, positions);
        for (int z = 0; z < radius; z++) {
            for (int x = 0; x < radius; x++) {
                if (x * x + z * z > radiusSq) continue;
                this.planProvidedBlock(level, center.offset(x, 0, z), positions);
                this.planProvidedBlock(level, center.offset(-x, 0, -z), positions);
                this.planProvidedBlock(level, center.offset(-z, 0, x), positions);
                this.planProvidedBlock(level, center.offset(z, 0, -x), positions);
            }
        }
    }

    public void planProvidedBlock(WorldGenLevel level, BlockPos pos, Set<BlockPos> positions) {
        if (level.getBlockState(pos).isAir()) {
            positions.add(pos);
        }
    }
}