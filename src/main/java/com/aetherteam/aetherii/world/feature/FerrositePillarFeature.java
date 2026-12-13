package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.data.resources.registries.holyisles.HolyIslesConfiguredFeatures;
import com.aetherteam.aetherii.world.BlockPlacementUtil;
import com.aetherteam.aetherii.world.density.PerlinNoiseFunction;
import com.aetherteam.aetherii.world.feature.configuration.FerrositePillarConfiguration;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import org.joml.Vector2i;
import org.joml.Vector3i;

import java.util.*;

public class FerrositePillarFeature extends Feature<FerrositePillarConfiguration> {
    public static final List<BlockPos> AROUND_OFFSETS = BlockPos.betweenClosedStream(-1, -1, -1, 1, 1, 1).map(BlockPos::immutable).filter((e) -> Vector3i.length(e.getX(), e.getY(), e.getZ()) != 0).toList();

    public FerrositePillarFeature(Codec<FerrositePillarConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<FerrositePillarConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos pos = context.origin();
        FerrositePillarConfiguration config = context.config();
        DensityFunction.Visitor visitor = PerlinNoiseFunction.createOrGetVisitor(level.getSeed());
        config.strataNoise().mapAll(visitor);

        ChunkPos originChunk = ChunkPos.containing(pos);
        pos = pos.offset(random.nextBoolean() ? 4 : -4, 0, random.nextBoolean() ? 4 : -4);

        float radius = random.nextInt(config.additionalRadius()) + config.baseRadius();
        int baseHeight = config.baseHeight();
        int additionalHeight = config.additionalHeight();

        Set<BlockPos> sandPositions = new HashSet<>();
        Set<BlockPos> groupedPositions = new HashSet<>();
        List<Multimap<Vector2i, BlockPos>> pillarPositions = new ArrayList<>();

        boolean success = this.placeCenterPillar(config, level, random, originChunk, pos, radius, baseHeight, additionalHeight, pillarPositions, sandPositions);
        success = this.distributeSidePillars(config, level, random, originChunk, pos, radius, baseHeight, additionalHeight, 1, pillarPositions, sandPositions) || success;
        success = this.distributeSidePillars(config, level, random, originChunk, pos, radius, baseHeight, additionalHeight, -1, pillarPositions, sandPositions) || success;

        if (success) {
            for (Multimap<Vector2i, BlockPos> pillar : pillarPositions) {
                int maxY = pillar.values().stream().map(Vec3i::getY).max(Comparator.naturalOrder()).orElse(-1);
                if (!pillar.isEmpty() && maxY != -1) {
                    HashSet<BlockPos> vegetationPositions = new HashSet<>();

                    for (Map.Entry<Vector2i, Collection<BlockPos>> entry : pillar.asMap().entrySet()) {
                        NavigableSet<BlockPos> entryValues = (NavigableSet<BlockPos>) entry.getValue();
                        BlockPos topPosition = entryValues.getFirst();
                        if (topPosition.getY() >= maxY - 2 && !level.getBlockState(topPosition.above()).isSolid()) {
                            level.setBlock(topPosition, config.surfaceState().getState(level, context.random(), topPosition), 2);
                            for (int i = 1; i <= 1 + context.random().nextInt(3); i++) {
                                BlockPos belowPos = topPosition.below(i);
                                if (entryValues.contains(belowPos)) {
                                    level.setBlock(belowPos, config.dirtState().getState(level, context.random(), belowPos), 2);
                                }
                            }
                            vegetationPositions.add(topPosition);
                        }
                    }

                    for (BlockPos vegetationPos : vegetationPositions) {
                        if (config.vegetationChance() > 0.0F && context.random().nextFloat() < config.vegetationChance()) {
                            config.vegetationFeature().ifPresent(placedFeatureHolder -> placedFeatureHolder.value().place(level, context.chunkGenerator(), context.random(), vegetationPos));
                        }
                    }
                }
                groupedPositions.addAll(pillar.values());
            }

            this.placeSand(level, random, originChunk, groupedPositions, sandPositions);
        }
        return success;
    }

    public boolean placeCenterPillar(FerrositePillarConfiguration config, WorldGenLevel level, RandomSource random, ChunkPos originChunk, BlockPos pos, float radius, int baseHeight, int additionalHeight, List<Multimap<Vector2i, BlockPos>> pillarPositions, Set<BlockPos> sandPositions) {
        Multimap<Vector2i, BlockPos> placePositions = Multimaps.newMultimap(new HashMap<>(), () -> new TreeSet<>(Comparator.comparingInt(Vec3i::getY).reversed()));

        int height = random.nextInt(additionalHeight) + baseHeight;
        int offset = (int) (-radius * 20 + radius * 16);

        for (int i = offset; i < 0; ++i) {
            BlockPos center = new BlockPos(pos.getX(), pos.getY() + i + height + (int) radius, pos.getZ());
            Multimap<Vector2i, BlockPos> localPositions = this.prepareDisk(
                    level,
                    originChunk,
                    center,
                    radius + i * BlockPlacementUtil.shapeVariator(random, 0.05F)
            );
            if (localPositions != null) {
                placePositions.putAll(localPositions);
            } else {
                return false;
            }
        }

        for (int i = (int) (-radius * 0.5); i < 0; ++i) {
            BlockPos center = new BlockPos(pos.getX(), pos.getY() + i + height + offset + (int) radius, pos.getZ());
            Multimap<Vector2i, BlockPos> localPositions = this.prepareDisk(
                    level,
                    originChunk,
                    center,
                    radius + i * 2F
            );
            if (localPositions != null) {
                placePositions.putAll(localPositions);
            } else {
                return false;
            }
        }

        BlockPos center = new BlockPos(pos.getX() + random.nextInt(2) - 1, pos.getY() + height + (int) radius, pos.getZ() + random.nextInt(2) - 1);
        Multimap<Vector2i, BlockPos> localPositions = this.prepareDisk(
                level,
                originChunk,
                center,
                radius - 3
        );
        if (localPositions != null) {
            placePositions.putAll(localPositions);
        } else {
            return false;
        }

        pillarPositions.add(placePositions);
        this.placePillar(config, level, random, placePositions.values(), sandPositions);

        return true;
    }

    public boolean distributeSidePillars(FerrositePillarConfiguration config, WorldGenLevel level, RandomSource random, ChunkPos originChunk, BlockPos pos, float radius, int baseHeight, int additionalHeight, int offsetMultiplier, List<Multimap<Vector2i, BlockPos>> pillarPositions, Set<BlockPos> sandPositions) {
        boolean success = this.placeSidePillar(config, level, random, originChunk, new BlockPos(pos.getX() + random.nextInt((int) (radius * 1.25F)) * offsetMultiplier, pos.getY() + random.nextInt(additionalHeight + 2) + baseHeight, pos.getZ() + random.nextInt((int) (radius * 1.25F)) * offsetMultiplier), pillarPositions, sandPositions);
        success = this.placeSidePillar(config, level, random, originChunk, new BlockPos(pos.getX() + random.nextInt((int) (radius * 1.25F)) * offsetMultiplier, pos.getY() + random.nextInt(additionalHeight + 2) + baseHeight, pos.getZ() + random.nextInt((int) (radius * 1.25F)) * offsetMultiplier), pillarPositions, sandPositions) || success;
        if (random.nextBoolean()) {
            success = this.placeSidePillar(config, level, random, originChunk, new BlockPos(pos.getX() + random.nextInt((int) (radius * 1.25F)) * offsetMultiplier, pos.getY() + random.nextInt(additionalHeight + 2) + baseHeight, pos.getZ() + random.nextInt((int) (radius * 1.25F)) * offsetMultiplier), pillarPositions, sandPositions) || success;
        }
        if (random.nextBoolean()) {
            success = this.placeSidePillar(config, level, random, originChunk, new BlockPos(pos.getX() + random.nextInt((int) (radius * 1.25F)) * offsetMultiplier, pos.getY() + random.nextInt(additionalHeight + 2) + baseHeight, pos.getZ() + random.nextInt((int) (radius * 1.25F)) * offsetMultiplier), pillarPositions, sandPositions) || success;
        }
        return success;
    }

    public boolean placeSidePillar(FerrositePillarConfiguration config, WorldGenLevel level, RandomSource random, ChunkPos originChunk, BlockPos pos, List<Multimap<Vector2i, BlockPos>> pillarPositions, Set<BlockPos> sandPositions) {
        Multimap<Vector2i, BlockPos> placePositions = Multimaps.newMultimap(new HashMap<>(), () -> new TreeSet<>(Comparator.comparingInt(Vec3i::getY).reversed()));

        float radius = random.nextInt(3) + 2.5F;
        int offset = (int) (-radius * 20 + radius * 16);

        for (int i = offset; i < 0; ++i) {
            BlockPos center = new BlockPos(pos.getX(), pos.getY() + i + (int) radius, pos.getZ());
            Multimap<Vector2i, BlockPos> localPositions = this.prepareDisk(
                    level,
                    originChunk,
                    center,
                    radius + i * BlockPlacementUtil.shapeVariator(random, 0.05F)
            );
            if (localPositions != null) {
                placePositions.putAll(localPositions);
            } else {
                return false;
            }
        }

        for (int i = (int) (-radius * 0.5); i < 0; ++i) {
            BlockPos center = new BlockPos(pos.getX(), pos.getY() + i + offset + (int) radius, pos.getZ());
            Multimap<Vector2i, BlockPos> localPositions = this.prepareDisk(
                    level,
                    originChunk,
                    center,
                    radius + i * BlockPlacementUtil.shapeVariator(random, 2F)
            );
            if (localPositions != null) {
                placePositions.putAll(localPositions);
            } else {
                return false;
            }
        }

        BlockPos center = new BlockPos(pos.getX() + random.nextInt(2) - 1, pos.getY() + (int) radius, pos.getZ() + random.nextInt(2) - 1);
        Multimap<Vector2i, BlockPos> localPositions = this.prepareDisk(
                level,
                originChunk,
                center,
                radius - 2
        );
        if (localPositions != null) {
            placePositions.putAll(localPositions);
        } else {
            return false;
        }

        pillarPositions.add(placePositions);
        this.placePillar(config, level, random, placePositions.values(), sandPositions);

        return true;
    }

    protected Multimap<Vector2i, BlockPos> prepareDisk(WorldGenLevel level, ChunkPos originChunk, BlockPos center, float radius) {
        Multimap<Vector2i, BlockPos> positions = Multimaps.newMultimap(new HashMap<>(), () -> new TreeSet<>(Comparator.comparingInt(Vec3i::getY).reversed()));
        float radiusSq = radius * radius;
        boolean placed = this.prepareBlock(level, originChunk, center, true, positions);
        for (int z = 0; z <= radius; z++) {
            for (int x = 0; x <= radius; x++) {
                if (x * x + z * z <= radiusSq) {
                    placed = placed && this.prepareBlock(level, originChunk, center.offset(x, 0, z), true, positions);
                    placed = placed && this.prepareBlock(level, originChunk, center.offset(-x, 0, -z), true, positions);
                    placed = placed && this.prepareBlock(level, originChunk, center.offset(-z, 0, x), true, positions);
                    placed = placed && this.prepareBlock(level, originChunk, center.offset(z, 0, -x), true, positions);
                    if (!placed) {
                        return null;
                    }
                }
            }
        }
        return positions;
    }

    public boolean prepareBlock(WorldGenLevel level, ChunkPos originChunk, BlockPos pos, boolean replaceBlocks, Multimap<Vector2i, BlockPos> positions) {
        if (originChunk.getChessboardDistance(ChunkPos.containing(pos)) <= 1 && (replaceBlocks || level.getBlockState(pos).isAir())) {
            positions.put(new Vector2i(pos.getX(), pos.getZ()), pos);
            return true;
        }
        return false;
    }

    public void placePillar(FerrositePillarConfiguration config, WorldGenLevel level, RandomSource random, Collection<BlockPos> positions, Set<BlockPos> sandPositions) {
        for (BlockPos pos : positions) {
            BlockStateProvider provider = config.stoneBlock();
            double noiseValue = config.strataNoise().compute(new DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()));
            if (noiseValue < -0.1F) {
                provider = config.strataBlock();
            }
            BlockState state = provider.getState(level, random, pos);
            if (!state.isAir()) {
                level.setBlock(pos, state, 2);
                if (state.is(AetherIIBlocks.FERROSITE_SAND)) {
                    sandPositions.add(pos);
                }
            }
        }
    }

    public void placeSand(WorldGenLevel level, RandomSource random, ChunkPos originChunk, Set<BlockPos> groupedPositions, Set<BlockPos> sandPositions) {
        for (BlockPos sandPos : sandPositions) {
            if (level.getBlockState(sandPos).is(AetherIIBlocks.FERROSITE_SAND)) {
                boolean bordersAir = false;
                for (Direction direction : Direction.Plane.HORIZONTAL) {
                    BlockPos relativePos = sandPos.relative(direction);
                    if (originChunk.getChessboardDistance(ChunkPos.containing(relativePos)) <= 1 && level.getBlockState(relativePos).isAir()) {
                        bordersAir = true;
                    }
                }
                if (bordersAir) {
                    BlockPos.spiralAround(sandPos, 3, Direction.EAST, Direction.SOUTH).forEach(pos -> {
                        if (originChunk.getChessboardDistance(ChunkPos.containing(pos)) <= 1 && !groupedPositions.contains(pos)) {
                            if (random.nextInt(100) == 0) {
                                boolean airAround = true;
                                for (BlockPos around : AROUND_OFFSETS) {
                                    if (originChunk.getChessboardDistance(ChunkPos.containing(pos)) > 1 || !level.getBlockState(pos.offset(around)).isAir()) {
                                        airAround = false;
                                        break;
                                    }
                                }
                                if (airAround) {
                                    for (int i = random.nextInt(2); i > -random.nextInt(2); i--) {
                                        level.setBlock(pos.above(i), AetherIIBlocks.FERROSITE_SAND.get().defaultBlockState(), 2);
                                    }
                                }
                            }
                        }
                    });
                }
            }
        }
    }
}