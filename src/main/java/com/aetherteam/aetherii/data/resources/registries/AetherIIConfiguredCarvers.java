package com.aetherteam.aetherii.data.resources.registries;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.world.carvers.AetherIICarvers;
import com.aetherteam.aetherii.world.carvers.HolyIslesCarverConfiguration;
import com.aetherteam.aetherii.world.carvers.LakeCarverConfiguration;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformFloat;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.CarverDebugSettings;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.DualNoiseProvider;
import net.minecraft.world.level.levelgen.heightproviders.TrapezoidHeight;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.List;

public class AetherIIConfiguredCarvers {
    public static final ResourceKey<ConfiguredWorldCarver<?>> HOLY_ISLES_CAVE = createKey("holy_isles_cave");
    public static final ResourceKey<ConfiguredWorldCarver<?>> LAKE = createKey("lake");
    public static final ResourceKey<ConfiguredWorldCarver<?>> HESTVEIL_CAVE = createKey("hestveil_cave");

    private static ResourceKey<ConfiguredWorldCarver<?>> createKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_CARVER, Identifier.fromNamespaceAndPath(AetherII.MODID, name));
    }

    public static void bootstrap(BootstrapContext<ConfiguredWorldCarver<?>> context) {
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        HolderGetter<DensityFunction> function = context.lookup(Registries.DENSITY_FUNCTION);

        context.register(HOLY_ISLES_CAVE, AetherIICarvers.HOLY_ISLES.get().configured(new HolyIslesCarverConfiguration(
                0.25F,
                TrapezoidHeight.of(VerticalAnchor.aboveBottom(-16), VerticalAnchor.absolute(256)),
                UniformFloat.of(0.3F, 0.9F),
                VerticalAnchor.aboveBottom(-64),
                blocks.getOrThrow(AetherIITags.Blocks.AETHER_CARVER_REPLACEABLES),
                UniformFloat.of(0.9F, 2.2F),
                UniformFloat.of(1.0F, 2.0F),
                UniformFloat.of(-1.0F, -0.4F),
                85,
                AetherIINoises.SURFACE_FLOOR_DIRT,
                AetherIINoises.UNDERGROUND_FLOOR_DIRT,
                AetherIINoises.UNDERGROUND_CEILING_DIRT)));

        context.register(LAKE, AetherIICarvers.LAKE.get().configured(new LakeCarverConfiguration(
                1.0F,
                UniformHeight.of(VerticalAnchor.bottom(), VerticalAnchor.top()),
                ConstantFloat.of(0.0F),
                VerticalAnchor.bottom(),
                CarverDebugSettings.DEFAULT,
                blocks.getOrThrow(AetherIITags.Blocks.AETHER_CARVER_REPLACEABLES),
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_NOISE),
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKE_Y_OFFSET),
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_FLOOR),
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_BARRIER),
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_WATERFALLS),
                0.3,
                ConstantInt.of(124),
                new DualNoiseProvider(
                        new InclusiveRange<>(1, 4),
                        new NormalNoise.NoiseParameters(-6, 1.0),
                        1.0F,
                        2345L,
                        new NormalNoise.NoiseParameters(-2, 1.0),
                        1.0F,
                        List.of(
                                AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState(),
                                AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(),
                                AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState(),
                                AetherIIBlocks.AETHER_DIRT.get().defaultBlockState(),
                                AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState()
                        )
                ),
                0.31,
                BlockStateProvider.simple(AetherIIBlocks.QUICKSOIL.get()),
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_SHORE),
                BlockStateProvider.simple(Blocks.AIR),
                false)));

        context.register(HESTVEIL_CAVE, AetherIICarvers.HOLY_ISLES.get().configured(new HolyIslesCarverConfiguration(
                0.3F,
                TrapezoidHeight.of(VerticalAnchor.aboveBottom(-16), VerticalAnchor.absolute(72)),
                UniformFloat.of(0.4F, 0.9F),
                VerticalAnchor.aboveBottom(-64),
                blocks.getOrThrow(AetherIITags.Blocks.AETHER_CARVER_REPLACEABLES),
                UniformFloat.of(0.5F, 1.25F),
                UniformFloat.of(1.3F, 2.4F),
                UniformFloat.of(-1.0F, -0.3F),
                85,
                AetherIINoises.SURFACE_FLOOR_DIRT,
                AetherIINoises.UNDERGROUND_FLOOR_DIRT,
                AetherIINoises.UNDERGROUND_CEILING_DIRT)));
    }
}