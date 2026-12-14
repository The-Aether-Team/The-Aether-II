package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.world.feature.configuration.ProcessorOreConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.BulkSectionAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.ProcessorRule;

import java.util.BitSet;
import java.util.Objects;
import java.util.function.Function;

public class ProcessorOreFeature extends Feature<ProcessorOreConfiguration> {
    public ProcessorOreFeature(Codec<ProcessorOreConfiguration> codec) {
        super(codec);
    }

    public boolean place(FeaturePlaceContext<ProcessorOreConfiguration> context) {
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        WorldGenLevel level = context.level();
        ProcessorOreConfiguration config = context.config();
        float dir = random.nextFloat() * Mth.PI;
        float spreadXY = config.size() / 8.0F;
        int maxRadius = Mth.ceil((config.size() / 16.0F * 2.0F + 1.0F) / 2.0F);
        double x0 = origin.getX() + Math.sin(dir) * spreadXY;
        double x1 = origin.getX() - Math.sin(dir) * spreadXY;
        double z0 = origin.getZ() + Math.cos(dir) * spreadXY;
        double z1 = origin.getZ() - Math.cos(dir) * spreadXY;
        double y0 = origin.getY() + random.nextInt(3) - 2;
        double y1 = origin.getY() + random.nextInt(3) - 2;
        int xStart = origin.getX() - Mth.ceil(spreadXY) - maxRadius;
        int yStart = origin.getY() - 2 - maxRadius;
        int zStart = origin.getZ() - Mth.ceil(spreadXY) - maxRadius;
        int sizeXZ = 2 * (Mth.ceil(spreadXY) + maxRadius);
        int sizeY = 2 * (2 + maxRadius);

        for (int xProbe = xStart; xProbe <= xStart + sizeXZ; ++xProbe) {
            for (int zProbe = zStart; zProbe <= zStart + sizeXZ; ++zProbe) {
                if (yStart <= level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, xProbe, zProbe)) {
                    return this.doPlace(level, random, config, x0, x1, z0, z1, y0, y1, xStart, yStart, zStart, sizeXZ, sizeY);
                }
            }
        }

        return false;
    }

    protected boolean doPlace(WorldGenLevel level, RandomSource random, ProcessorOreConfiguration config, double x0, double x1, double z0, double z1, double y0, double y1, int xStart, int yStart, int zStart, int sizeXZ, int sizeY) {
        int placed = 0;
        BitSet tested = new BitSet(sizeXZ * sizeY * sizeXZ);
        BlockPos originPos = new BlockPos(xStart, yStart, zStart);
        BlockPos.MutableBlockPos orePos = new BlockPos.MutableBlockPos();
        int size = config.size();
        double[] data = new double[size * 4];

        for (int i = 0; i < size; ++i) {
            float step = i / (float) size;
            double xx = Mth.lerp(step, x0, x1);
            double yy = Mth.lerp(step, y0, y1);
            double zz = Mth.lerp(step, z0, z1);
            double ss = random.nextDouble() * size / 16.0F;
            double r = ((Mth.sin((float)Math.PI * step) + 1.0F) * ss + 1.0F) / 2.0F;
            data[i * 4] = xx;
            data[i * 4 + 1] = yy;
            data[i * 4 + 2] = zz;
            data[i * 4 + 3] = r;
        }

        for (int i1 = 0; i1 < size - 1; ++i1) {
            if (!(data[i1 * 4 + 3] <= 0.0F)) {
                for (int i2 = i1 + 1; i2 < size; ++i2) {
                    if (!(data[i2 * 4 + 3] <= 0.0F)) {
                        double dx = data[i1 * 4] - data[i2 * 4];
                        double dy = data[i1 * 4 + 1] - data[i2 * 4 + 1];
                        double dz = data[i1 * 4 + 2] - data[i2 * 4 + 2];
                        double dr = data[i1 * 4 + 3] - data[i2 * 4 + 3];
                        if (dr * dr > dx * dx + dy * dy + dz * dz) {
                            if (dr > 0.0F) {
                                data[i2 * 4 + 3] = -1.0F;
                            } else {
                                data[i1 * 4 + 3] = -1.0F;
                            }
                        }
                    }
                }
            }
        }

        try (BulkSectionAccess sectionGetter = new BulkSectionAccess(level)) {
            for (int i = 0; i < size; ++i) {
                double r = data[i * 4 + 3];
                if (!(r < 0.0F)) {
                    double xx = data[i * 4];
                    double yy = data[i * 4 + 1];
                    double zz = data[i * 4 + 2];
                    int xMin = Math.max(Mth.floor(xx - r), xStart);
                    int yMin = Math.max(Mth.floor(yy - r), yStart);
                    int zMin = Math.max(Mth.floor(zz - r), zStart);
                    int xMax = Math.max(Mth.floor(xx + r), xMin);
                    int yMax = Math.max(Mth.floor(yy + r), yMin);
                    int zMax = Math.max(Mth.floor(zz + r), zMin);

                    for (int x = xMin; x <= xMax; ++x) {
                        double xd = (x + 0.5F - xx) / r;
                        if (xd * xd < 1.0F) {
                            for (int y = yMin; y <= yMax; ++y) {
                                double yd = (y + 0.5F - yy) / r;
                                if (xd * xd + yd * yd < 1.0F) {
                                    for (int z = zMin; z <= zMax; ++z) {
                                        double zd = (z + 0.5F - zz) / r;
                                        if (xd * xd + yd * yd + zd * zd < 1.0F && !level.isOutsideBuildHeight(y)) {
                                            int bitSetIndex = x - xStart + (y - yStart) * sizeXZ + (z - zStart) * sizeXZ * sizeY;
                                            if (!tested.get(bitSetIndex)) {
                                                tested.set(bitSetIndex);
                                                orePos.set(x, y, z);
                                                if (level.ensureCanWrite(orePos)) {
                                                    LevelChunkSection section = sectionGetter.getSection(orePos);
                                                    if (section != null) {
                                                        int sectionRelativeX = SectionPos.sectionRelative(x);
                                                        int sectionRelativeY = SectionPos.sectionRelative(y);
                                                        int sectionRelativeZ = SectionPos.sectionRelative(z);
                                                        BlockState blockState = section.getBlockState(sectionRelativeX, sectionRelativeY, sectionRelativeZ);

                                                        for (ProcessorRule processorRule : config.processorRules()) {
                                                            Objects.requireNonNull(sectionGetter);
                                                            if (canPlaceOre(blockState, sectionGetter::getBlockState, random, config, processorRule, originPos, orePos)) {
                                                                section.setBlockState(sectionRelativeX, sectionRelativeY, sectionRelativeZ, processorRule.getOutputState(), false);
                                                                ++placed;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return placed > 0;
    }

    public static boolean canPlaceOre(BlockState orePosState, Function<BlockPos, BlockState> blockGetter, RandomSource random, ProcessorOreConfiguration config, ProcessorRule processorRule, BlockPos originPos, BlockPos.MutableBlockPos orePos) {
        if (!processorRule.test(orePosState, Blocks.AIR.defaultBlockState(), orePos.subtract(originPos), orePos, BlockPos.ZERO, random)) {
            return false;
        } else {
            return shouldSkipAirCheck(random, config.discardChanceOnAirExposure()) || !isAdjacentToAir(blockGetter, orePos);
        }
    }

    protected static boolean shouldSkipAirCheck(RandomSource random, float discardChanceOnAirExposure) {
        if (discardChanceOnAirExposure <= 0.0F) {
            return true;
        } else {
            return !(discardChanceOnAirExposure >= 1.0F) && random.nextFloat() >= discardChanceOnAirExposure;
        }
    }
}
