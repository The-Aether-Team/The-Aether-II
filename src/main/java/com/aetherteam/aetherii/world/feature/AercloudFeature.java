package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.world.feature.configuration.AercloudConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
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

        //todo
        //  an idea: what if instead of the way im currently doing adding and subtracting horizontal and vertical values.. i added and subtracted axes of rotation on a unit vector.
        //      so like id have a unit vector that does maybe perfectly north a bit, then it curves upwards and to the side a bit, and slowly curves like that for every increment of i, and then curves back the other way.



        int size = context.config().bounds();
        float edge = size / 2.0F;

        Map<Vector2i, Column> centerRadiLine = new LinkedHashMap<>();

        float yMultiplier = (0.525F + (random.nextFloat() / 4.0F)) * (random.nextBoolean() ? -1 : 1);
        float zMultiplier = (1.0F + random.nextFloat()) * (random.nextBoolean() ? -1 : 1);

        float yOffset = 0;
        float zOffset = 0;
        int offsetMultiplier = random.nextBoolean() ? -1 : 1;

        float curve = 0;
        float curveIncrement = 1;
        boolean curveUp = true;

        for (float i = -edge; i < edge; i += 0.5F) {
            if (curveUp) {
                curve = Math.min(curve + curveIncrement, edge);

                if (curve < edge / 2.0F) {
                    if (random.nextBoolean()) {
                        curveIncrement = Math.min(curveIncrement + 0.5F, 2);
                    }
                } else {
                    if (curve == edge) {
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

                if (curve > edge / 2.0F) {
                    if (random.nextBoolean()) {
                        curveIncrement = Math.max(curveIncrement + 0.2F, 1);
                    }
                } else {
                    if (curveIncrement > 1 && random.nextBoolean()) {
                        curveIncrement--;
                    }
                }
            }

            float x = origin.getX() + i;
            float z = origin.getZ() + (Mth.sin(i / 2.0F) * zMultiplier) + zOffset;
            float bottomY = origin.getY() + yOffset;
            float bottomYCurve = Mth.sin(i / 1.75F) * yMultiplier;
            float topYCurve = curve / 2.25F;

            float radiusCurve = -Mth.abs(i) + edge;
            float radius = Mth.floor(Math.pow(radiusCurve, 0.5F)) + 0.5F;

            BlockPos bottom = BlockPos.containing(x, bottomY + bottomYCurve, z);
            BlockPos top = BlockPos.containing(x, bottomY + topYCurve, z);
            centerRadiLine.put(new Vector2i(bottom.getX(), bottom.getZ()), new Column(bottom.getY(), top.getY(), radius));

            if (random.nextInt(5) == 0) {
                yOffset += 0.25F * offsetMultiplier;
            } else if (random.nextInt(6) == 0) {
                yOffset -= 0.25F * offsetMultiplier;
            }

            if (i > -edge + 3 && i < edge - 3) {
                if (random.nextBoolean()) {
                    zOffset += 0.5F * offsetMultiplier;
                } else if (random.nextInt(4) == 0) {
                    zOffset -= 0.5F * offsetMultiplier;
                }
            }
        }

        Set<BlockPos> blockPositions = new LinkedHashSet<>();

        for (Map.Entry<Vector2i, Column> entry : centerRadiLine.entrySet()) {
            Vector2i vec = entry.getKey();
            Column column = entry.getValue();
            float radius = column.radius();

            int min = column.bottomY();
            int max = column.topY();
            for (float y = min; y <= max; y += 0.5F) {
                float i = y - min;
                float radiusCurve = (float) Math.pow(i, 1.75F) / 10.0F;
                float radiusCalc = Math.min(radius - radiusCurve, 2.25F);
                if (radiusCalc > 1.0F) {
                    this.planCircle(
                            BlockPos.containing(vec.x(), y, vec.y()),
                            radiusCalc,
                            blockPositions
                    );
                    float aboveRadiusCalc = Math.min((radius - radiusCurve) - 0.75F, 2.25F);
                    if (aboveRadiusCalc > 1.0F) {
                        this.planCircle(
                                BlockPos.containing(vec.x(), y + 1, vec.y()),
                                aboveRadiusCalc,
                                blockPositions
                        );
                    }
                }
            }
            this.planCircle(
                    BlockPos.containing(vec.x(), min, vec.y()),
                    1.25F,
                    blockPositions
            );
            this.planCircle(
                    BlockPos.containing(vec.x() + 1, min, vec.y()),
                    1.25F,
                    blockPositions
            );
        }

        for (BlockPos pos : blockPositions) {
            if (level.getBlockState(pos).canBeReplaced()) {
                this.setBlock(level, pos, state);
            }
            if (random.nextInt(2) == 0) {
                BlockPos offsetPos = pos.offset(random.nextBoolean() ? 1 : -1, 0, 0);
                if (level.getBlockState(pos).canBeReplaced()) {
                    this.setBlock(level, offsetPos, state);
                }
            }
        }

        return true;



//        WorldGenLevel level = context.level();
//        RandomSource random = context.random();
//        BlockPos origin = context.origin();
//        BlockState state = context.config().block().getState(level, random, origin);
//
//        int size = context.config().bounds();
//        int edge = size / 2;
//
//        Map<Vector2i, Column> centerRadiLine = new LinkedHashMap<>();
//
//        float yMultiplier = (0.525F + (random.nextFloat() / 4.0F)) * (random.nextBoolean() ? -1 : 1);
//        float zMultiplier = (1 + random.nextFloat()) * (random.nextBoolean() ? -1 : 1);
//
//        float yOffset = 0;
//        float zOffset = 0;
//        int offsetMultiplier = random.nextBoolean() ? -1 : 1;
//
//        float curve = 0;
//        float curveIncrement = 1;
//        boolean curveUp = true;
//
//        for (float i = -edge; i < edge; i += 0.5F) {
//            if (curveUp) {
//                curve = Math.min(curve + curveIncrement, edge);
//
//                if (curve < edge / 2.0F) {
//                    if (random.nextBoolean()) {
//                        curveIncrement = Math.min(curveIncrement + 0.2F, 1.5F);
//                    }
//                } else {
//                    if (curve == edge) {
//                        curveUp = false;
//                        curveIncrement = 1;
//                    } else {
//                        if (curveIncrement > 1 && random.nextBoolean()) {
//                            curveIncrement--;
//                        }
//                    }
//                }
//            } else {
//                curve = Math.max(curve - curveIncrement, 2);
//
//                if (curve > edge / 2.0F) {
//                    if (random.nextBoolean()) {
//                        curveIncrement = Math.max(curveIncrement + 0.2F, 1.0F);
//                    }
//                } else {
//                    if (curveIncrement > 1 && random.nextBoolean()) {
//                        curveIncrement--;
//                    }
//                }
//            }
//
//            float x = origin.getX() + i;
//            float z = origin.getZ() + (Mth.sin(i * 0.5F) * zMultiplier) + zOffset;
//            float bottomY = origin.getY() + yOffset;
//            float bottomYCurve = Mth.sin(i / 1.75F) * yMultiplier;
////            float topYCurve = Math.max(curve / 2.25F, bottomYCurve + 1);
//            float topYCurve = curve / 2.25F;
//
//            float radiusCurve = -Math.abs(i) + edge;
//            float radius = Mth.floor(Math.pow(radiusCurve, 0.25F)) + 0.5F;
//
//            BlockPos bottom = BlockPos.containing(x, bottomY + bottomYCurve, z);
//            BlockPos top = BlockPos.containing(x, bottomY + topYCurve, z);
//            centerRadiLine.put(new Vector2i(bottom.getX(), bottom.getZ()), new Column(bottom.getY(), top.getY(), radius));
//
//            if (random.nextInt(5) == 0) {
//                yOffset += 0.25F * offsetMultiplier;
//            } else if (random.nextInt(6) == 0) {
//                yOffset -= 0.25F * offsetMultiplier;
//            }
//
//            if (random.nextBoolean()) {
//                zOffset += 0.25F * offsetMultiplier;
//            } else if (random.nextInt(4) == 0) {
//                zOffset -= 0.25F * offsetMultiplier;
//            }
//        }
//
//        Set<BlockPos> blockPositions = new LinkedHashSet<>();
//
//        for (Map.Entry<Vector2i, Column> entry : centerRadiLine.entrySet()) {
//            Vector2i vec = entry.getKey();
//            Column column = entry.getValue();
//            float radius = column.radius();
//
//            int min = column.bottomY();
//            int max = column.topY();
//            for (float y = min; y <= max; y += 0.25F) {
//                float i = y - min;
//                float radiusCurve = (float) Math.pow(i, 1.75F) / 10.0F;
//                float trueRadius = radius - radiusCurve;
//                this.planCircle(
//                        BlockPos.containing(vec.x(), y, vec.y()),
//                        trueRadius,
//                        blockPositions
//                );
//            }
//            this.planCircle(
//                    BlockPos.containing(vec.x(), min, vec.y()),
//                    1.25F,
//                    blockPositions
//            );
//            this.planCircle(
//                    BlockPos.containing(vec.x() + 1, min, vec.y()),
//                    1.25F,
//                    blockPositions
//            );
////            entryI++;
//
////            this.setBlock(level, BlockPos.containing(vec.x(), min, vec.y()), AetherIIBlocks.RED_CLOUDWOOL.get().defaultBlockState());
////            this.setBlock(level, BlockPos.containing(vec.x(), max, vec.y()), AetherIIBlocks.RED_CLOUDWOOL.get().defaultBlockState());
//        }
//
//        for (BlockPos pos : blockPositions) {
//            if (level.getBlockState(pos).canBeReplaced()) {
//                this.setBlock(level, pos, state);
//            }
//            if (random.nextInt(2) == 0) {
//                BlockPos offsetPos = pos.offset(random.nextBoolean() ? 1 : -1, 0, 0);
//                if (level.getBlockState(pos).canBeReplaced()) {
//                    this.setBlock(level, offsetPos, state);
//                }
//            }
//        }
//
//        return true;
    }

    public void planCircle(BlockPos center, float radius, Set<BlockPos> positions) {
        float radiusSq = radius * radius;

        positions.add(center);
        for (int z = 0; z < radius; z++) {
            for (int x = 0; x < radius; x++) {
                if (x * x + z * z > radiusSq) continue;
                positions.add(center.offset(x, 0, z));
                positions.add(center.offset(-x, 0, -z));
                positions.add(center.offset(-z, 0, x));
                positions.add(center.offset(z, 0, -x));
            }
        }
    }

    public record Column(int bottomY, int topY, float radius) { }
}