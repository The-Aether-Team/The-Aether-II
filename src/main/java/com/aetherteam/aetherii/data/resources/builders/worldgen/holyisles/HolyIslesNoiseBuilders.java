package com.aetherteam.aetherii.data.resources.builders.worldgen.holyisles;

import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.data.resources.builders.worldgen.AetherIIDensityFunctionBuilders;
import com.aetherteam.aetherii.data.resources.registries.AetherIIDensityFunctions;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.*;

import java.util.List;

public class HolyIslesNoiseBuilders extends AetherIIDensityFunctionBuilders {
    public static NoiseGeneratorSettings holyIslesNoiseSettings(HolderGetter<DensityFunction> function) {
        BlockState holystone = AetherIIBlocks.HOLYSTONE.get().defaultBlockState();
        return new NoiseGeneratorSettings(
                new NoiseSettings(0, 384, 2, 1), // noiseSettings
                holystone, // defaultBlock
                Blocks.WATER.defaultBlockState(), // defaultFluid
                makeNoiseRouter(function), // noiseRouter
                HolyIslesSurfaceBuilders.surfaceRules(function), // surfaceRule
                List.of(), // spawnTarget
                -64, // seaLevel
                false, // disableMobGeneration
                false, // aquifersEnabled
                false, // oreVeinsEnabled
                false  // useLegacyRandomSource
        );
    }

    private static NoiseRouter makeNoiseRouter(HolderGetter<DensityFunction> function) {
        return createNoiseRouter(function, getFunction(function, AetherIIDensityFunctions.FINAL_ISLANDS));
    }

    private static NoiseRouter createNoiseRouter(HolderGetter<DensityFunction> function, DensityFunction finalDensity) {
        DensityFunction temperature = getFunction(function, AetherIIDensityFunctions.TEMPERATURE);
        DensityFunction vegetation = getFunction(function, AetherIIDensityFunctions.VEGETATION_RARITY_MAPPER);
        DensityFunction continentalness = getFunction(function, AetherIIDensityFunctions.CONTINENTS);
        DensityFunction erosion = getFunction(function, AetherIIDensityFunctions.EROSION);
        DensityFunction depth = getFunction(function, AetherIIDensityFunctions.CAVE_BIOMES_RARITY_MAPPER);
        DensityFunction ridges = getFunction(function, AetherIIDensityFunctions.LAKES_NOISE);
        DensityFunction fluidLevelSpread = getFunction(function, AetherIIDensityFunctions.LAKES_Y_OFFSET);
        DensityFunction barrier = getFunction(function, AetherIIDensityFunctions.LAKES_WATERFALLS_FREQUENCY_DETERMINER);
        return new NoiseRouter(
                barrier, // barrier
                DensityFunctions.zero(), // fluid level floodedness
                fluidLevelSpread, // fluid level spread // [work around] used by the noise lake feature to access a shifted noise density function which cannot be referenced directly normally
                DensityFunctions.zero(), // lava
                temperature, // temperature
                vegetation, // vegetation
                continentalness , // continentalness
                erosion, // erosion
                depth, // depth
                ridges, // ridges
                DensityFunctions.zero(), // initial density without jaggedness
                finalDensity, // final density
                DensityFunctions.zero(), // vein toggle
                DensityFunctions.zero(), // vein ridged
                DensityFunctions.zero()); // vein gap
    }
}