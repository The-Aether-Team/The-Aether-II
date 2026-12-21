package com.aetherteam.aetherii.client;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.block.AetherIIBlockStateProperties;
import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.block.natural.AetherGrassBlock;
import com.aetherteam.aetherii.block.natural.AetherLeavesBlock;
import com.aetherteam.aetherii.block.natural.IrradiatedLeavesBlock;
import com.aetherteam.aetherii.world.AetherIIEnvironmentAttributes;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.RandomSupport;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import java.awt.*;
import java.util.List;

public class AetherIIColorResolvers {
    public static final NormalNoise GRASS_NOISE = NormalNoise.create(new XoroshiroRandomSource(RandomSupport.generateUniqueSeed()), new NormalNoise.NoiseParameters(-1, -1.0, 1.0, 0.0, 1.0));

    public static final int ENCHANTED_GRASS_COLOR = 0xFFED7C;
    public static final int BRYALINN_COLOR = 0x96CEA1;
    public static final int SHAYELINN_COLOR = 0xB4A6DB;
    public static final int AMBRELINN_COLOR = 0xFFED7C;

    public static final ColorResolver GRASS_COLORS_LIGHT_BASE = (biome, x, z) -> biome.getAttributes().applyModifier(AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get(), AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue());
    public static final ColorResolver GRASS_COLORS_DARK_BASE = (biome, x, z) -> biome.getAttributes().applyModifier(AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_DARK.get(), AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_DARK.get().defaultValue());
    public static final ColorResolver AETHER_BUSH_COLORS = (biome, x, z) -> biome.getAttributes().applyModifier(AetherIIEnvironmentAttributes.AETHER_BUSH_COLOR.get(), AetherIIEnvironmentAttributes.AETHER_BUSH_COLOR.get().defaultValue());
    public static final ColorResolver BLUEBERRY_BUSH_COLORS = (biome, x, z) -> biome.getAttributes().applyModifier(AetherIIEnvironmentAttributes.BLUEBERRY_BUSH_COLOR.get(), AetherIIEnvironmentAttributes.BLUEBERRY_BUSH_COLOR.get().defaultValue());
    public static final ColorResolver FOLIAGE_COLORS_ENCHANTED_GRASS = (biome, x, z) -> ENCHANTED_GRASS_COLOR;
    public static final ColorResolver FOLIAGE_COLORS_BRYALINN = (biome, x, z) -> BRYALINN_COLOR;
    public static final ColorResolver FOLIAGE_COLORS_SHAYELINN = (biome, x, z) -> SHAYELINN_COLOR;
    public static final ColorResolver FOLIAGE_COLORS_AMBRELINN = (biome, x, z) -> AMBRELINN_COLOR;

    public static final ColorResolver GRASS_COLORS = (biome, x, z) -> noiseTint(GRASS_NOISE, GRASS_COLORS_LIGHT_BASE, GRASS_COLORS_DARK_BASE, biome, x, z);


    public static void registerColorResolvers(RegisterColorHandlersEvent.ColorResolvers event) {
        event.register(GRASS_COLORS);
        event.register(AETHER_BUSH_COLORS);
        event.register(BLUEBERRY_BUSH_COLORS);
        event.register(FOLIAGE_COLORS_ENCHANTED_GRASS);
        event.register(FOLIAGE_COLORS_BRYALINN);
        event.register(FOLIAGE_COLORS_SHAYELINN);
        event.register(FOLIAGE_COLORS_AMBRELINN);
    }

    public static void registerBlockColor(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(irradiatedLeaves()),
                AetherIIBlocks.IRRADIATED_SKYROOT_LEAVES.get(),
                AetherIIBlocks.IRRADIATED_SKYPLANE_LEAVES.get(),
                AetherIIBlocks.IRRADIATED_SKYBIRCH_LEAVES.get(),
                AetherIIBlocks.IRRADIATED_SKYPINE_LEAVES.get(),
                AetherIIBlocks.IRRADIATED_WISPROOT_LEAVES.get(),
                AetherIIBlocks.IRRADIATED_WISPTOP_LEAVES.get(),
                AetherIIBlocks.IRRADIATED_GREATROOT_LEAVES.get(),
                AetherIIBlocks.IRRADIATED_GREATOAK_LEAVES.get(),
                AetherIIBlocks.IRRADIATED_GREATBOA_LEAVES.get());

        event.register(List.of(
                grassBlockColor(0, AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue(), 5.0F, 6.0F),
                grassBlockColor(1, AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue(), 5.0F, 6.0F),
                grassBlockColor(2, AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue(), 5.0F, 6.0F)
        ), AetherIIBlocks.AETHER_GRASS_BLOCK.get());

        event.register(List.of(
                grassColor(0, AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue(), 5.0F, 6.0F),
                grassColor(1, AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue(), 5.0F, 6.0F),
                grassColor(2, AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue(), 5.0F, 6.0F)
        ), AetherIIBlocks.SHORT_AETHER_GRASS.get(), AetherIIBlocks.MEDIUM_AETHER_GRASS.get(), AetherIIBlocks.TALL_AETHER_GRASS.get());

        event.register(List.of(
                foliageColor(AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue(), GRASS_COLORS)
        ), AetherIIBlocks.AETHER_FERN.get(), AetherIIBlocks.POTTED_AETHER_FERN.get(),
                AetherIIBlocks.PHYGTAIL.get(),AetherIIBlocks.PINK_BELLS.get());

        event.register(List.of(
                        snowyFoliageColor(AetherIIEnvironmentAttributes.AETHER_GRASS_COLOR_LIGHT.get().defaultValue(), GRASS_COLORS)
                ), AetherIIBlocks.HESPEROSE.get(), AetherIIBlocks.POTTED_HESPEROSE.get(),
                AetherIIBlocks.BURSTBLOSSOM.get(), AetherIIBlocks.POTTED_BURSTBLOSSOM.get(),
                AetherIIBlocks.TARABLOOM.get(), AetherIIBlocks.POTTED_TARABLOOM.get(),
                AetherIIBlocks.PINK_SWINGTIP.get(), AetherIIBlocks.POTTED_PINK_SWINGTIP.get(),
                AetherIIBlocks.ROUGE_TULIPS.get(), AetherIIBlocks.POTTED_ROUGE_TULIPS.get(),
                AetherIIBlocks.PURPLE_SWINGTIP.get(), AetherIIBlocks.POTTED_PURPLE_SWINGTIP.get(),
                AetherIIBlocks.LILICHIME.get(), AetherIIBlocks.POTTED_LILICHIME.get(),
                AetherIIBlocks.PLURACIAN.get(), AetherIIBlocks.POTTED_PLURACIAN.get(),
                AetherIIBlocks.QUICKSHOOT.get(), AetherIIBlocks.POTTED_QUICKSHOOT.get(),
                AetherIIBlocks.MINT_SWINGTIP.get(), AetherIIBlocks.POTTED_MINT_SWINGTIP.get(),
                AetherIIBlocks.GOLDSHOOT.get(), AetherIIBlocks.POTTED_GOLDSHOOT.get(),
                AetherIIBlocks.POASPROUT.get(), AetherIIBlocks.POTTED_POASPROUT.get(),
                AetherIIBlocks.SATIVAL_SHOOT.get(), AetherIIBlocks.POTTED_SATIVAL_SHOOT.get(),
                AetherIIBlocks.SPIKESPRING.get(), AetherIIBlocks.POTTED_SPIKESPRING.get(),
                AetherIIBlocks.PIROUETTE.get(), AetherIIBlocks.POTTED_PIROUETTE.get(),
                AetherIIBlocks.NEVERBLOOM.get(), AetherIIBlocks.POTTED_NEVERBLOOM.get(),
                AetherIIBlocks.VALKYRIE_SPROUT.get());

        event.register(List.of(
                bushColor(AetherIIEnvironmentAttributes.AETHER_BUSH_COLOR.get().defaultValue(), AETHER_BUSH_COLORS)
        ), AetherIIBlocks.AETHER_BUSH.get(), AetherIIBlocks.POTTED_AETHER_BUSH.get());
        event.register(List.of(
                bushColor(AetherIIEnvironmentAttributes.BLUEBERRY_BUSH_COLOR.get().defaultValue(), BLUEBERRY_BUSH_COLORS)
        ), AetherIIBlocks.BLUEBERRY_BUSH_STEM.get(), AetherIIBlocks.BLUEBERRY_BUSH.get(), AetherIIBlocks.POTTED_BLUEBERRY_BUSH_STEM.get(), AetherIIBlocks.POTTED_BLUEBERRY_BUSH.get());
    }

    public static BlockTintSource irradiatedLeaves() {
        return new BlockTintSource() {
            private static final int BOTTOM_COLOR = 0xFFF68D;
            private static final int TOP_COLOR = 0xFFFFFF;

            public int color(BlockState state) {
                float shade = state.getValue(IrradiatedLeavesBlock.SHADE);
                float shadeMax = 7.0F;

                Color bottom = new Color(BOTTOM_COLOR);
                Color top = new Color(TOP_COLOR);

                int resultRed = bottom.getRed() + (int) ((shade / shadeMax) * (top.getRed() - bottom.getRed()));
                int resultGreen = bottom.getGreen() + (int) ((shade / shadeMax) * (top.getGreen() - bottom.getGreen()));
                int resultBlue = bottom.getBlue() + (int) ((shade / shadeMax) * (top.getBlue() - bottom.getBlue()));

                return new Color(resultRed, resultGreen, resultBlue).getRGB();
            }

            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                return this.color(state);
            }
        };
    }

    public static BlockTintSource grassBlockColor(int tintIndex, int defaultColor, float darkSaturationOffset, float lightSaturationOffset) {
        return new BlockTintSource() {
            public int color(BlockState state) {
                return createTriTintGrassColor(tintIndex, defaultColor, darkSaturationOffset, lightSaturationOffset);
            }

            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                return createTriTintGrassColor(tintIndex, getAverageColor(level, pos, GRASS_COLORS, defaultColor), darkSaturationOffset, lightSaturationOffset);
            }

            @Override
            public int colorAsTerrainParticle(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                return -1;
            }
        };
    }

    public static BlockTintSource grassColor(int tintIndex, int defaultColor, float darkSaturationOffset, float lightSaturationOffset) {
        return new BlockTintSource() {
            public int color(BlockState state) {
                return createTriTintGrassColor(tintIndex, defaultColor, darkSaturationOffset, lightSaturationOffset);
            }

            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                BlockState belowState = level.getBlockState(pos.below());
                if (belowState.is(AetherIIBlocks.BRYALINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.BRYALINN) {
                    return createTriTintGrassColor(tintIndex, getAverageColor(level, pos, FOLIAGE_COLORS_BRYALINN, BRYALINN_COLOR), darkSaturationOffset, lightSaturationOffset);
                } else if (belowState.is(AetherIIBlocks.SHAYELINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.SHAYELINN) {
                    return createTriTintGrassColor(tintIndex, getAverageColor(level, pos, FOLIAGE_COLORS_SHAYELINN, SHAYELINN_COLOR), darkSaturationOffset, lightSaturationOffset);
                } else if (belowState.is(AetherIIBlocks.AMBRELINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.AMBRELINN) {
                    return createTriTintGrassColor(tintIndex, getAverageColor(level, pos, FOLIAGE_COLORS_AMBRELINN, AMBRELINN_COLOR), darkSaturationOffset, lightSaturationOffset);
                } else if (belowState.is(AetherIIBlocks.ENCHANTED_AETHER_GRASS_BLOCK)) {
                    return createTriTintGrassColor(tintIndex, getAverageColor(level, pos, FOLIAGE_COLORS_ENCHANTED_GRASS, ENCHANTED_GRASS_COLOR), darkSaturationOffset, lightSaturationOffset);
                }
                return createTriTintGrassColor(tintIndex, getAverageColor(level, pos, GRASS_COLORS, defaultColor), darkSaturationOffset, lightSaturationOffset);
            }
        };
    }

    public static BlockTintSource foliageColor(int defaultColor, ColorResolver resolver) {
        return new BlockTintSource() {
            public int color(BlockState state) {
                return defaultColor;
            }

            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                if (state.hasProperty(DoublePlantBlock.HALF) && state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER) {
                    pos = pos.below();
                }
                BlockState belowState = level.getBlockState(pos.below());
                if (belowState.is(AetherIIBlocks.BRYALINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.BRYALINN) {
                    return getAverageColor(level, pos, FOLIAGE_COLORS_BRYALINN, BRYALINN_COLOR);
                } else if (belowState.is(AetherIIBlocks.SHAYELINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.SHAYELINN) {
                    return getAverageColor(level, pos, FOLIAGE_COLORS_SHAYELINN, SHAYELINN_COLOR);
                } else if (belowState.is(AetherIIBlocks.AMBRELINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.AMBRELINN) {
                    return getAverageColor(level, pos, FOLIAGE_COLORS_AMBRELINN, AMBRELINN_COLOR);
                } else if (belowState.is(AetherIIBlocks.ENCHANTED_AETHER_GRASS_BLOCK)) {
                    return getAverageColor(level, pos, FOLIAGE_COLORS_ENCHANTED_GRASS, ENCHANTED_GRASS_COLOR);
                }
                return getAverageColor(level, pos, resolver, defaultColor);
            }
        };
    }

    public static BlockTintSource bushColor(int defaultColor, ColorResolver resolver) {
        return new BlockTintSource() {
            public int color(BlockState state) {
                return defaultColor;
            }

            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                BlockState belowState = level.getBlockState(pos.below());
                if (belowState.is(state.getBlock())) {
                    return this.colorInWorld(state, level, pos.below());
                } else {
                    if (belowState.is(AetherIIBlocks.BRYALINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.BRYALINN) {
                        return getAverageColor(level, pos, FOLIAGE_COLORS_BRYALINN, BRYALINN_COLOR);
                    } else if (belowState.is(AetherIIBlocks.SHAYELINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.SHAYELINN) {
                        return getAverageColor(level, pos, FOLIAGE_COLORS_SHAYELINN, SHAYELINN_COLOR);
                    } else if (belowState.is(AetherIIBlocks.AMBRELINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.AMBRELINN) {
                        return getAverageColor(level, pos, FOLIAGE_COLORS_AMBRELINN, AMBRELINN_COLOR);
                    } else if (belowState.is(AetherIIBlocks.ENCHANTED_AETHER_GRASS_BLOCK)) {
                        return getAverageColor(level, pos, FOLIAGE_COLORS_ENCHANTED_GRASS, ENCHANTED_GRASS_COLOR);
                    }
                    return getAverageColor(level, pos, resolver, defaultColor);
                }
            }
        };
    }

    public static BlockTintSource snowyFoliageColor(int defaultColor, ColorResolver resolver) {
        return new BlockTintSource() {
            public int color(BlockState state) {
                return defaultColor;
            }

            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                BlockState belowState = level.getBlockState(pos.below());
                if (AetherGrassBlock.plantIsSnowed(state)) {
                    return -1;
                } else if (belowState.is(AetherIIBlocks.BRYALINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.BRYALINN) {
                    return getAverageColor(level, pos, FOLIAGE_COLORS_BRYALINN, BRYALINN_COLOR);
                } else if (belowState.is(AetherIIBlocks.SHAYELINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.SHAYELINN) {
                    return getAverageColor(level, pos, FOLIAGE_COLORS_SHAYELINN, SHAYELINN_COLOR);
                } else if (belowState.is(AetherIIBlocks.AMBRELINN_MOSS_BLOCK) || belowState.getValueOrElse(AetherLeavesBlock.MOSSY, AetherIIBlockStateProperties.Mossy.NONE) == AetherIIBlockStateProperties.Mossy.AMBRELINN) {
                    return getAverageColor(level, pos, FOLIAGE_COLORS_AMBRELINN, AMBRELINN_COLOR);
                } else if (belowState.is(AetherIIBlocks.ENCHANTED_AETHER_GRASS_BLOCK)) {
                    return getAverageColor(level, pos, FOLIAGE_COLORS_ENCHANTED_GRASS, ENCHANTED_GRASS_COLOR);
                }
                return getAverageColor(level, pos, resolver, defaultColor);
            }
        };
    }

    public static int createTriTintGrassColor(int tintIndex, int defaultColor, float darkSaturationOffset, float lightSaturationOffset) {
        Color midColor = new Color(defaultColor);

        float[] hsb = Color.RGBtoHSB(midColor.getRed(), midColor.getGreen(), midColor.getBlue(), null);
        float hue = hsb[0];
        float saturation = hsb[1];
        float brightness = hsb[2];

        Color darkColor = Color.getHSBColor(hue, saturation + (darkSaturationOffset / 100.0F), brightness);
        Color lightColor = Color.getHSBColor(hue, saturation - (lightSaturationOffset / 100.0F), brightness);

        switch (tintIndex) {
            case 0 -> {
                return darkColor.getRGB();
            }
            case 1 -> {
                return midColor.getRGB();
            }
            case 2 -> {
                return lightColor.getRGB();
            }
            default -> {
                return defaultColor;
            }
        }
    }

    private static int getAverageColor(BlockAndTintGetter level, BlockPos blockPos, ColorResolver colorResolver, int defaultColor) {
        if (level != null && blockPos != null) {
            try {
                return level.getBlockTint(blockPos, colorResolver);
            } catch (Exception e) {
                AetherII.LOGGER.error("Failed to get Aether Grass color, this is not intended! Ignoring exception and using default color", e);
            }
        }
        return defaultColor;
    }

    private static int noiseTint(NormalNoise noise, ColorResolver lightResolver, ColorResolver darkResolver, Biome biome, double x, double z) {
        float scale = (float) Mth.clamp(0.5F + noise.getValue(x, 0.0F, z), 0.0F, 1.0F);
        int lightColor = lightResolver.getColor(biome, x, z);
        int darkColor = darkResolver.getColor(biome, x, z);
        return ARGB.srgbLerp(scale, lightColor, darkColor);
    }
}
