package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.world.feature.configuration.AercloudConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2i;

import java.util.*;

public class AercloudFeature extends Feature<AercloudConfiguration> {
    public AercloudFeature(Codec<AercloudConfiguration> codec) {
        super(codec);
    }

    /**
     * Randomly places an area blocks in a direction to create a cloud.
     * The code is taken from older versions.
     *
     * @param context The {@link FeaturePlaceContext} with a {@link AercloudConfiguration}.
     * @return Whether the placement was successful, as a {@link Boolean}.
     */
    @Override
    public boolean place(FeaturePlaceContext<AercloudConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        BlockState state = context.config().block().getState(level, random, origin);

        ChunkPos originChunk = ChunkPos.containing(origin);

        int size = context.config().bounds();

        Map<Vector2i, Column> centerRadiLine = new LinkedHashMap<>();

        float yMultiplier = (0.525F + (random.nextFloat() / 4.0F)) * (random.nextBoolean() ? -1 : 1);
        float zMultiplier = (1.0F + random.nextFloat()) * (random.nextBoolean() ? -1 : 1);

        float yOffset = 0;
        float zOffset = 0;
        int offsetMultiplier = random.nextBoolean() ? -1 : 1;

        float curve = 0;
        float curveIncrement = 1;
        boolean curveUp = true;

        float rotation = random.nextInt(360) * Mth.DEG_TO_RAD;

        for (float x = -size; x < size; x += 0.5F) {
            if (curveUp) {
                curve = Math.min(curve + curveIncrement, size);

                if (curve < size / 2.0F) {
                    if (random.nextBoolean()) {
                        curveIncrement = Math.min(curveIncrement + 0.5F, 2);
                    }
                } else {
                    if (curve == size) {
                        curveUp = false;
                        curveIncrement = 1;
                    } else {
                        if (curveIncrement > 1 && random.nextBoolean()) {
                            curveIncrement--;
                        }
                    }
                }
            } else {
                curve = Math.max(curve - curveIncrement, 2);

                if (curve > size / 2.0F) {
                    if (random.nextBoolean()) {
                        curveIncrement = Math.max(curveIncrement + 0.2F, 1);
                    }
                } else {
                    if (curveIncrement > 1 && random.nextBoolean()) {
                        curveIncrement--;
                    }
                }
            }

            float z = (Mth.sin(x / 2.0F) * zMultiplier) + zOffset;
            float bottomY = yOffset;
            float bottomYCurve = Mth.sin(x / 1.75F) * yMultiplier;
            float topYCurve = curve / 2.25F;

            float radiusCurve = -Mth.abs(x) + size;
            float radius = Mth.floor(Math.pow(radiusCurve, 0.5F)) + 0.5F;

            Vec3 bottomVec = new Vec3(x, bottomY + bottomYCurve, z).yRot(rotation);
            Vec3 topVec = new Vec3(x, bottomY + topYCurve, z).yRot(rotation);
            BlockPos bottomPos = BlockPos.containing(bottomVec);
            BlockPos topPos = BlockPos.containing(topVec);
            centerRadiLine.put(new Vector2i(origin.getX() + bottomPos.getX(), origin.getZ() + bottomPos.getZ()), new Column(origin.getY() + bottomPos.getY(), origin.getY() + topPos.getY(), radius));

            if (random.nextInt(5) == 0) {
                yOffset += 0.25F * offsetMultiplier;
            } else if (random.nextInt(6) == 0) {
                yOffset -= 0.25F * offsetMultiplier;
            }

            if (x > -size + 3 && x < size - 3) {
                if (random.nextBoolean()) {
                    zOffset += 0.5F * offsetMultiplier;
                } else if (random.nextInt(4) == 0) {
                    zOffset -= 0.5F * offsetMultiplier;
                }
            }
        }

        Set<BlockPos> blockPositions = new LinkedHashSet<>();

        boolean placed = true;
        for (Map.Entry<Vector2i, Column> entry : centerRadiLine.entrySet()) {
            Vector2i vec = entry.getKey();
            Column column = entry.getValue();
            float radius = column.radius();

            int min = column.bottomY();
            int max = column.topY();
            for (float y = min; y <= max; y += 0.5F) {
                float i = y - min;
                float radiusCurve = (float) Math.pow(i, 1.75F) / 10.0F;
                float radiusCalc = Math.min(radius - radiusCurve, 3.5F);
                if (radiusCalc > 1.0F) {
                    placed = placed && this.planCircle(
                            originChunk,
                            BlockPos.containing(vec.x(), y, vec.y()),
                            radiusCalc,
                            blockPositions
                    );
                    float aboveRadiusCalc = Math.min((radius - radiusCurve) - 0.75F, 3.0F);
                    if (aboveRadiusCalc > 1.0F) {
                        placed = placed && this.planCircle(
                                originChunk,
                                BlockPos.containing(vec.x(), y + 1, vec.y()),
                                aboveRadiusCalc,
                                blockPositions
                        );
                    }
                }
            }
            placed = placed && this.planCircle(
                    originChunk,
                    BlockPos.containing(vec.x(), min, vec.y()),
                    1.25F,
                    blockPositions
            );
            placed = placed && this.planCircle(
                    originChunk,
                    BlockPos.containing(vec.x() + 1, min, vec.y()),
                    1.25F,
                    blockPositions
            );
        }

        if (placed) {
            boolean success = false;
            for (BlockPos pos : blockPositions) {
                if (level.getBlockState(pos).canBeReplaced()) {
                    this.setBlock(level, pos, state);
                    success = true;
                }
                if (random.nextInt(3) == 0) {
                    BlockPos offsetPos = pos.offset(random.nextBoolean() ? 1 : -1, 0, 0);
                    if (ChunkPos.containing(origin).getChessboardDistance(ChunkPos.containing(offsetPos)) <= 1) {
                        if (level.getBlockState(offsetPos).canBeReplaced()) {
                            this.setBlock(level, offsetPos, state);
                            success = true;
                        }
                    }
                }
            }
            return success;
        }
        return false;
    }

    public boolean planCircle(ChunkPos originChunk, BlockPos center, float radius, Set<BlockPos> positions) {
        float radiusSq = radius * radius;
        boolean placed = this.prepareBlock(originChunk, center, positions);
        for (int z = 0; z < radius; z++) {
            for (int x = 0; x < radius; x++) {
                if (x * x + z * z > radiusSq) continue;
                placed = placed && this.prepareBlock(originChunk, center.offset(x, 0, z), positions);
                placed = placed && this.prepareBlock(originChunk, center.offset(-x, 0, -z), positions);
                placed = placed && this.prepareBlock(originChunk, center.offset(-z, 0, x), positions);
                placed = placed && this.prepareBlock(originChunk, center.offset(z, 0, -x), positions);
            }
        }
        return placed;
    }

    protected boolean prepareBlock(ChunkPos originChunk, BlockPos pos, Set<BlockPos> positions) {
        if (originChunk.getChessboardDistance(ChunkPos.containing(pos)) <= 1) {
            positions.add(pos);
            return true;
        }
        return false;
    }

    public record Column(int bottomY, int topY, float radius) { }
}