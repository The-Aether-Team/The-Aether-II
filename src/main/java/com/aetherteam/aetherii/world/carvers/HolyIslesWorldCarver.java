package com.aetherteam.aetherii.world.carvers;

import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.mojang.serialization.Codec;
import net.minecraft.core.*;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import org.apache.commons.lang3.mutable.MutableBoolean;

import java.util.*;
import java.util.function.Function;

public class HolyIslesWorldCarver extends WorldCarver<HolyIslesCarverConfiguration> {
    private final Multimap<Integer, CarverRule> carverRules;

    public HolyIslesWorldCarver(Codec<HolyIslesCarverConfiguration> configurationFactory) {
        super(configurationFactory);
        this.carverRules = Multimaps.newMultimap(new LinkedHashMap<>(), LinkedHashSet::new);
        this.carverRules.put(2, (context, configuration, chunk, biomeGetter, mask, offsetPos, aquifer, hasGrass) -> {
            RandomSource random = context.randomState().getOrCreateRandomFactory(Identifier.parse("underground_aether_coarse_dirt")).at(offsetPos);
            NormalNoise ceilingNoise = context.randomState().getOrCreateNoise(configuration.dirtCeilingNoise);
            if (offsetPos.getY() > configuration.undercloudLimit) {
                if (random.nextBoolean()) {
                    if (chunk.getBlockState(offsetPos).is(AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS)) {
                        double noiseValue = ceilingNoise.getValue(offsetPos.getX(), 0, offsetPos.getZ());
                        if (noiseValue <= -0.5) {
                            chunk.setBlockState(offsetPos, AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState());
                        }
                    }
                }
            }
        });
        this.carverRules.put(1, (context, configuration, chunk, biomeGetter, mask, offsetPos, aquifer, hasGrass) -> {
            NormalNoise ceilingNoise = context.randomState().getOrCreateNoise(configuration.dirtCeilingNoise);
            if (offsetPos.getY() > configuration.undercloudLimit) {
                if (chunk.getBlockState(offsetPos).is(AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS)) {
                    double noiseValue = ceilingNoise.getValue(offsetPos.getX(), 0, offsetPos.getZ());
                    if (noiseValue <= -0.5) {
                        chunk.setBlockState(offsetPos, AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState());
                    }
                }
            }
        });
        this.carverRules.put(-1, (context, configuration, chunk, biomeGetter, mask, offsetPos, aquifer, hasGrass) -> {
            NormalNoise surfaceNoise = context.randomState().getOrCreateNoise(configuration.surfaceDirtFloorNoise);
            NormalNoise undergroundNoise = context.randomState().getOrCreateNoise(configuration.undergroundDirtFloorNoise);
            if (offsetPos.getY() > configuration.undercloudLimit) {
                if (chunk.getBlockState(offsetPos).is(configuration.replaceable)) {
                    if ((chunk.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, offsetPos.getX(), offsetPos.getZ()) == offsetPos.getY())) {
                        double noiseValue = surfaceNoise.getValue(offsetPos.getX(), 0, offsetPos.getZ());
                        if (noiseValue < -0.325) {
                            chunk.setBlockState(offsetPos, AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState());
                        } else {
                            context.topMaterial(biomeGetter, chunk, offsetPos, false).ifPresent((topMaterial) -> {
                                chunk.setBlockState(offsetPos, topMaterial);
                                hasGrass.setTrue();
                            });
                        }
                    } else {
                        double yRange = chunk.getMaxY() - configuration.undercloudLimit;
                        double yMultiplier = ((yRange + offsetPos.getY()) / yRange) - 1;
                        double noiseValue = undergroundNoise.getValue(offsetPos.getX(), 0, offsetPos.getZ()) - yMultiplier;

                        if (noiseValue <= -1.0) {
                            context.topMaterial(biomeGetter, chunk, offsetPos.atY(chunk.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, offsetPos.getX(), offsetPos.getZ())), false).ifPresent((topMaterial) -> {
                                chunk.setBlockState(offsetPos, topMaterial);
                                hasGrass.setTrue();
                            });
                        } else if (noiseValue <= -0.75) {
                            chunk.setBlockState(offsetPos, AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState());
                        }
                    }
                }
            }
        });
        this.carverRules.put(-2, (context, configuration, chunk, biomeGetter, mask, offsetPos, aquifer, hasGrass) -> {
            if (hasGrass.isTrue() && chunk.getBlockState(offsetPos).is(configuration.replaceable)) {
                chunk.setBlockState(offsetPos, AetherIIBlocks.AETHER_DIRT.get().defaultBlockState());
            }
        });
    }

    @Override
    public boolean isStartChunk(HolyIslesCarverConfiguration configuration, RandomSource random) {
        return random.nextFloat() <= configuration.probability;
    }

    @Override
    public boolean carve(CarvingContext context, HolyIslesCarverConfiguration configuration, ChunkAccess chunk, Function<BlockPos, Holder<Biome>> biomeGetter, RandomSource random, Aquifer aquifer, ChunkPos sourceChunkPos, CarvingMask mask) {
        int maxDistance = SectionPos.sectionToBlockCoord(this.getRange() * 2 - 1);
        int caveCount = random.nextInt(random.nextInt(random.nextInt(this.getCaveBound()) + 1) + 1);

        for (int cave = 0; cave < caveCount; ++cave) {
            double x = sourceChunkPos.getBlockX(random.nextInt(16));
            double y = configuration.y.sample(random, context);
            double z = sourceChunkPos.getBlockZ(random.nextInt(16));
            double horizontalRadiusMultiplier = configuration.horizontalRadiusMultiplier.sample(random);
            double verticalRadiusMultiplier = configuration.verticalRadiusMultiplier.sample(random);
            double floorLevel = configuration.floorLevel.sample(random);
            WorldCarver.CarveSkipChecker skipChecker = (c, xd, yd, zd, worldY) -> shouldSkip(xd, yd, zd, floorLevel);
            int tunnels = 1;
            if (random.nextInt(4) == 0) {
                double yScale = configuration.yScale.sample(random);
                float thickness = 1.0F + random.nextFloat() * 6.0F;
                this.createRoom(context, configuration, chunk, biomeGetter, aquifer, x, y, z, thickness, yScale, mask, skipChecker);
                tunnels += random.nextInt(4);
            }
            for (int i = 0; i < tunnels; ++i) {
                float horizontalRotation = random.nextFloat() * Mth.TWO_PI;
                float verticalRotation = (random.nextFloat() - 0.5F) / 4.0F;
                float thickness = this.getThickness(random);
                int distance = maxDistance - random.nextInt(maxDistance / 4);
                int initialStep = 0;
                this.createTunnel(context, configuration, chunk, biomeGetter, random.nextLong(), aquifer, x, y, z, horizontalRadiusMultiplier, verticalRadiusMultiplier, thickness, horizontalRotation, verticalRotation, initialStep, distance, this.getYScale(), mask, skipChecker);
            }
        }
        return true;
    }

    protected void createRoom(CarvingContext context, HolyIslesCarverConfiguration configuration, ChunkAccess chunk, Function<BlockPos, Holder<Biome>> biomeGetter, Aquifer aquifer, double x, double y, double z, float thickness, double yScale, CarvingMask mask, WorldCarver.CarveSkipChecker skipChecker) {
        double horizontalRadius = 1.5 + (Mth.sin(Mth.HALF_PI) * thickness);
        double verticalRadius = horizontalRadius * yScale;
        this.carveEllipsoid(context, configuration, chunk, biomeGetter, aquifer, x + 1.0, y, z, horizontalRadius, verticalRadius, mask, skipChecker);
    }

    protected void createTunnel(CarvingContext context, HolyIslesCarverConfiguration configuration, ChunkAccess chunk, Function<BlockPos, Holder<Biome>> biomeGetter, long tunnelSeed, Aquifer aquifer, double x, double y, double z, double horizontalRadiusMultiplier, double verticalRadiusMultiplier, float thickness, float horizontalRotation, float verticalRotation, int step, int dist, double yScale, CarvingMask mask, WorldCarver.CarveSkipChecker skipChecker) {
        RandomSource random = RandomSource.createThreadLocalInstance(tunnelSeed);
        int splitPoint = random.nextInt(dist / 2) + dist / 4;
        boolean steep = random.nextInt(6) == 0;
        float yRota = 0.0F;
        float xRota = 0.0F;

        for (int currentStep = step; currentStep < dist; ++currentStep) {
            double horizontalRadius = 1.5 + (Mth.sin(Mth.PI * currentStep / dist) * thickness);
            double verticalRadius = horizontalRadius * yScale;
            float cosX = Mth.cos(verticalRotation);
            x += Mth.cos(horizontalRotation) * cosX;
            y += Mth.sin(verticalRotation);
            z += Mth.sin(horizontalRotation) * cosX;
            verticalRotation *= steep ? 0.92F : 0.7F;
            verticalRotation += xRota * 0.1F;
            horizontalRotation += yRota * 0.1F;
            xRota *= 0.9F;
            yRota *= 0.75F;
            xRota += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0F;
            yRota += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0F;
            if (currentStep == splitPoint && thickness > 1.0F) {
                this.createTunnel(context, configuration, chunk, biomeGetter, random.nextLong(), aquifer, x, y, z, horizontalRadiusMultiplier, verticalRadiusMultiplier, random.nextFloat() * 0.5F + 0.5F, horizontalRotation - Mth.HALF_PI, verticalRotation / 3.0F, currentStep, dist, 1.0F, mask, skipChecker);
                this.createTunnel(context, configuration, chunk, biomeGetter, random.nextLong(), aquifer, x, y, z, horizontalRadiusMultiplier, verticalRadiusMultiplier, random.nextFloat() * 0.5F + 0.5F, horizontalRotation + Mth.HALF_PI, verticalRotation / 3.0F, currentStep, dist, 1.0F, mask, skipChecker);
                return;
            }

            if (random.nextInt(4) != 0) {
                if (!canReach(chunk.getPos(), x, z, currentStep, dist, thickness)) {
                    return;
                }
                this.carveEllipsoid(context, configuration, chunk, biomeGetter, aquifer, x, y, z, horizontalRadius * horizontalRadiusMultiplier, verticalRadius * verticalRadiusMultiplier, mask, skipChecker);
            }
        }
    }

    @Override
    protected boolean carveEllipsoid(CarvingContext context, HolyIslesCarverConfiguration configuration, ChunkAccess chunk, Function<BlockPos, Holder<Biome>> biomeGetter, Aquifer aquifer, double x, double y, double z, double horizontalRadius, double verticalRadius, CarvingMask mask, CarveSkipChecker skipChecker) {
        ChunkPos chunkPos = chunk.getPos();
        double centerX = chunkPos.getMiddleBlockX();
        double centerZ = chunkPos.getMiddleBlockZ();
        double maxDelta = 16.0 + horizontalRadius * 2.0;
        if (!(Math.abs(x - centerX) > maxDelta) && !(Math.abs(z - centerZ) > maxDelta)) {
            int chunkMinX = chunkPos.getMinBlockX();
            int chunkMinZ = chunkPos.getMinBlockZ();
            int minXIndex = Math.max(Mth.floor(x - horizontalRadius) - chunkMinX - 1, 0);
            int maxXIndex = Math.min(Mth.floor(x + horizontalRadius) - chunkMinX, 15);
            int minY = Math.max(Mth.floor(y - verticalRadius) - 1, context.getMinGenY() + 1);
            int protectedBlocksOnTop = chunk.isUpgrading() ? 0 : 7;
            int maxY = Math.min(Mth.floor(y + verticalRadius) + 1, context.getMinGenY() + context.getGenDepth() - 1 - protectedBlocksOnTop);
            int minZIndex = Math.max(Mth.floor(z - horizontalRadius) - chunkMinZ - 1, 0);
            int maxZIndex = Math.min(Mth.floor(z + horizontalRadius) - chunkMinZ, 15);
            boolean carved = false;
            BlockPos.MutableBlockPos blockPos = new BlockPos.MutableBlockPos();
            BlockPos.MutableBlockPos helperPos = new BlockPos.MutableBlockPos();

            for (int xIndex = minXIndex; xIndex <= maxXIndex; ++xIndex) {
                int worldX = chunkPos.getBlockX(xIndex);
                double xd = (worldX + 0.5 - x) / horizontalRadius;

                for (int zIndex = minZIndex; zIndex <= maxZIndex; ++zIndex) {
                    int worldZ = chunkPos.getBlockZ(zIndex);
                    double zd = (worldZ + 0.5 - z) / horizontalRadius;
                    if (!(xd * xd + zd * zd >= 1.0)) {

                        for (int worldY = maxY; worldY > minY; --worldY) {
                            double yd = (worldY - 0.5 - y) / verticalRadius;
                            if (!skipChecker.shouldSkip(context, xd, yd, zd, worldY) && (!mask.get(xIndex, worldY, zIndex) || isDebugEnabled(configuration))) {
                                MutableBoolean hasGrass = new MutableBoolean(false);

                                mask.set(xIndex, worldY, zIndex);
                                blockPos.set(worldX, worldY, worldZ);
                                carved |= this.carveBlock(context, configuration, chunk, biomeGetter, mask, blockPos, helperPos, aquifer, hasGrass);

                                for (Map.Entry<Integer, Collection<CarverRule>> carverRuleEntry : this.carverRules.asMap().entrySet()) {
                                    int yOffset = carverRuleEntry.getKey();
                                    for (CarverRule carverRule : carverRuleEntry.getValue()) {
                                        BlockPos offsetPos = blockPos.offset(0, yOffset, 0);
                                        int offsetWorldY = worldY + yOffset;
                                        double offsetYd = (offsetWorldY - 0.5 - y) / verticalRadius;
                                        if (skipChecker.shouldSkip(context, xd, offsetYd, zd, offsetWorldY) || (mask.get(xIndex, offsetWorldY, zIndex) && !isDebugEnabled(configuration))) {
                                            carverRule.carve(context, configuration, chunk, biomeGetter, mask, offsetPos, aquifer, hasGrass);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return carved;
        } else {
            return false;
        }
    }

    @Override
    protected boolean carveBlock(CarvingContext context, HolyIslesCarverConfiguration configuration, ChunkAccess chunk, Function<BlockPos, Holder<Biome>> biomeGetter, CarvingMask mask, BlockPos.MutableBlockPos blockPos, BlockPos.MutableBlockPos helperPos, Aquifer aquifer, MutableBoolean hasGrass) {
        NormalNoise hestveilNoise = context.randomState().getOrCreateNoise(configuration.hestveilNoise);
        BlockState blockState = chunk.getBlockState(blockPos);
        if (!this.canReplaceBlock(configuration, blockState) && !isDebugEnabled(configuration)) {
            return false;
        } else {
            BlockState state = this.getCarveState(context, configuration, blockPos, aquifer);
            if (state == null) {
                return false;
            } else {
                if (state.getFluidState().isEmpty()) {
                    double noiseValue = hestveilNoise.getValue(blockPos.getX(), blockPos.getY(), blockPos.getZ());
                    if (noiseValue < -0.5) {
                        state = AetherIIBlocks.HESTVEIL.get().defaultBlockState();
                    }
                    /* //todo elevation limiting; heightmap limiting

                HeightRangePlacement.of(TrapezoidHeight.of(VerticalAnchor.aboveBottom(-64), VerticalAnchor.aboveBottom(96))),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),
                BlockPredicateFilter.forPredicate(new SearchPredicate(Direction.UP, BlockPredicate.matchesTag(AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS), 4)),
                BlockPredicateFilter.forPredicate(new SearchPredicate(Direction.DOWN, BlockPredicate.matchesTag(AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS), 4)),
                SurfaceRelativeThresholdFilter.of(Heightmap.Types.OCEAN_FLOOR_WG, Integer.MIN_VALUE, -4),
                new StructureBlacklistFilter(AetherIITags.Structures.ALKAHEST_POOL_BLACKLIST_FILTER),
                     */
                }
                chunk.setBlockState(blockPos, state);
                if (aquifer.shouldScheduleFluidUpdate() && !state.getFluidState().isEmpty()) {
                    chunk.markPosForPostprocessing(blockPos);
                }
                return true;
            }
        }
    }

    protected int getCaveBound() {
        return 15;
    }

    protected float getThickness(RandomSource random) {
        float thickness = random.nextFloat() * 2.0F + random.nextFloat();
        if (random.nextInt(10) == 0) {
            thickness *= random.nextFloat() * random.nextFloat() * 3.0F + 1.0F;
        }
        return thickness;
    }

    protected double getYScale() {
        return 1.0;
    }

    private static boolean shouldSkip(double xd, double yd, double zd, double floorLevel) {
        return yd <= floorLevel || xd * xd + yd * yd + zd * zd >= 1.0;
    }
}
