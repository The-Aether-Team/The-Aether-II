package com.aetherteam.aetherii.data.resources.builders.worldgen;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.data.resources.registries.AetherIIDensityFunctions;
import com.aetherteam.aetherii.data.resources.registries.AetherIINoises;
import com.aetherteam.aetherii.world.density.PerlinNoiseFunction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.BoundedFloatFunction;
import net.minecraft.util.CubicSpline;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import static com.aetherteam.aetherii.data.resources.builders.worldgen.holyisles.HolyIslesBiomeSourceBuilders.*;

public class AetherIIDensityFunctionBuilders {
    public static final ResourceKey<DensityFunction> TEMPERATURE = createKey("holy_isles/temperature");
    public static final ResourceKey<DensityFunction> VEGETATION = createKey("holy_isles/vegetation");
    public static final ResourceKey<DensityFunction> VEGETATION_RARE = createKey("holy_isles/vegetation_rare");
    public static final ResourceKey<DensityFunction> VEGETATION_RARITY_MAPPER = createKey("holy_isles/vegetation_rarity_mapper");
    public static final ResourceKey<DensityFunction> CONTINENTS_BASE_HEIGHTMAP = createKey("holy_isles/continents_base_heightmap");
    public static final ResourceKey<DensityFunction> CONTINENTS_HEIGHTMAP = createKey("holy_isles/continents_heightmap");
    public static final ResourceKey<DensityFunction> CONTINENTS = createKey("holy_isles/continents");
    public static final ResourceKey<DensityFunction> EROSION = createKey("holy_isles/erosion");
    public static final ResourceKey<DensityFunction> DEPTH = createKey("holy_isles/depth");
    public static final ResourceKey<DensityFunction> CAVE_BIOMES = createKey("holy_isles/cave_biomes");
    public static final ResourceKey<DensityFunction> CAVE_BIOMES_RARITY_MAPPER = createKey("holy_isles/cave_biomes_rarity_mapper");
    public static final ResourceKey<DensityFunction> AMPLIFICATION = createKey("holy_isles/amplification");
    public static final ResourceKey<DensityFunction> RIDGES = createKey("holy_isles/ridges");
    public static final ResourceKey<DensityFunction> BASE_3D_NOISE = createKey("holy_isles/base_3d_noise");
    public static final ResourceKey<DensityFunction> BASE_SUNKEN_3D_NOISE = createKey("holy_isles/base_sunken_3d_noise");

    public static final ResourceKey<DensityFunction> SHATTERED_ISLANDS = createKey("holy_isles/terrain/shattered_islands");
    public static final ResourceKey<DensityFunction> SUNKEN_ISLANDS = createKey("holy_isles/terrain/sunken_islands");
    public static final ResourceKey<DensityFunction> BASE_ISLANDS = createKey("holy_isles/terrain/base_islands");
    public static final ResourceKey<DensityFunction> FINAL_ISLANDS = createKey("holy_isles/terrain/final_islands");

    public static final ResourceKey<DensityFunction> FACTOR = createKey("holy_isles/terrain/base/factor");
    public static final ResourceKey<DensityFunction> ELEVATION = createKey("holy_isles/terrain/base/elevation");
    public static final ResourceKey<DensityFunction> ELEVATION_DENSE = createKey("holy_isles/terrain/base/elevation_dense");
    public static final ResourceKey<DensityFunction> ELEVATION_MAPPER = createKey("holy_isles/terrain/base/elevation_mapper");
    public static final ResourceKey<DensityFunction> BOTTOM_SLIDE = createKey("holy_isles/terrain/base/bottom_slide");
    public static final ResourceKey<DensityFunction> TOP_SLIDE = createKey("holy_isles/terrain/base/top_slide");
    public static final ResourceKey<DensityFunction> SLOPER = createKey("holy_isles/terrain/base/sloper");
    public static final ResourceKey<DensityFunction> BASE_TERRAIN_SHAPER = createKey("holy_isles/terrain/base/base_terrain_shaper");
    public static final ResourceKey<DensityFunction> TERRAIN_SHAPER = createKey("holy_isles/terrain/base/terrain_shaper");

    public static final ResourceKey<DensityFunction> TOP_SLIDE_ARCTIC = createKey("holy_isles/terrain/arctic/top_slide_arctic");
    public static final ResourceKey<DensityFunction> SLOPER_ARCTIC = createKey("holy_isles/terrain/arctic/sloper_arctic");

    public static final ResourceKey<DensityFunction> FACTOR_SHATTERED = createKey("holy_isles/terrain/shattered/factor_shattered");
    public static final ResourceKey<DensityFunction> ELEVATION_SHATTERED = createKey("holy_isles/terrain/shattered/elevation_shattered");
    public static final ResourceKey<DensityFunction> BOTTOM_SLIDE_SHATTERED = createKey("holy_isles/terrain/shattered/bottom_slide_shattered");
    public static final ResourceKey<DensityFunction> TOP_SLIDE_SHATTERED = createKey("holy_isles/terrain/shattered/top_slide_shattered");

    public static final ResourceKey<DensityFunction> FACTOR_SUNKEN = createKey("holy_isles/terrain/sunken/factor_sunken");
    public static final ResourceKey<DensityFunction> ELEVATION_SUNKEN = createKey("holy_isles/terrain/sunken/elevation_sunken");
    public static final ResourceKey<DensityFunction> BOTTOM_SLIDE_SUNKEN = createKey("holy_isles/terrain/sunken/bottom_slide_sunken");
    public static final ResourceKey<DensityFunction> TOP_SLIDE_SUNKEN = createKey("holy_isles/terrain/sunken/top_slide_sunken");

    public static final ResourceKey<DensityFunction> NOISE_CAVES = createKey("holy_isles/caves/noise_caves");
    public static final ResourceKey<DensityFunction> UNDERGROUND_SHAPER = createKey("holy_isles/caves/underground_shaper");

    public static final ResourceKey<DensityFunction> LAKES_NOISE = createKey("holy_isles/lakes/noise");
    public static final ResourceKey<DensityFunction> LAKES_NOISE_SWAMP = createKey("holy_isles/lakes/noise_swamp");
    public static final ResourceKey<DensityFunction> LAKES_BASE_RIVER_NOISE = createKey("holy_isles/lakes/base_river_noise");
    public static final ResourceKey<DensityFunction> LAKES_RIVER_NOISE = createKey("holy_isles/lakes/river_noise");
    public static final ResourceKey<DensityFunction> LAKES_FACTOR = createKey("holy_isles/lakes/factor");
    public static final ResourceKey<DensityFunction> LAKES_Y_OFFSET = createKey("holy_isles/lakes/y_offset");
    public static final ResourceKey<DensityFunction> LAKES_Y_OFFSET_ARCTIC = createKey("holy_isles/lakes/y_offset_arctic");
    public static final ResourceKey<DensityFunction> LAKES_FLOOR = createKey("holy_isles/lakes/lake_floor");
    public static final ResourceKey<DensityFunction> LAKES_BARRIER = createKey("holy_isles/lakes/lake_barrier");
    public static final ResourceKey<DensityFunction> LAKES_WATERFALLS = createKey("holy_isles/lakes/lake_waterfalls");
    public static final ResourceKey<DensityFunction> LAKES_WATERFALLS_LAYER_TRANSITION = createKey("holy_isles/lakes/lakes_waterfalls_layer_transition");
    public static final ResourceKey<DensityFunction> LAKES_WATERFALLS_FREQUENCY_DETERMINER = createKey("holy_isles/lakes/lakes_waterfalls_frequency_determiner");

    public static final ResourceKey<DensityFunction> ENVIRONMENTAL_SNOW = createKey("holy_isles/environmental/snow");
    public static final ResourceKey<DensityFunction> ENVIRONMENTAL_TREE_MOSS = createKey("holy_isles/environmental/tree_moss");
    public static final ResourceKey<DensityFunction> ENVIRONMENTAL_CRATER = createKey("holy_isles/environmental/crater");
    public static final ResourceKey<DensityFunction> ENVIRONMENTAL_BUSHES = createKey("holy_isles/environmental/bushes");
    public static final ResourceKey<DensityFunction> ENVIRONMENTAL_HOLYSTONE_FORMATION = createKey("holy_isles/environmental/holystone_formation");
    public static final ResourceKey<DensityFunction> ENVIRONMENTAL_LOGAN_ROCK_DISTRIBUTION = createKey("holy_isles/environmental/logan_rock_distribution");
    public static final ResourceKey<DensityFunction> ENVIRONMENTAL_MAGNETIC_FORMATION_CRACK = createKey("holy_isles/environmental/magnetic_formation_crack");
    public static final ResourceKey<DensityFunction> ENVIRONMENTAL_CRYSTAL_ISLAND = createKey("holy_isles/environmental/crystal_island");

    public static final ResourceKey<DensityFunction> STRATA_ICHORITE = createKey("holy_isles/strata/ichorite");
    public static final ResourceKey<DensityFunction> STRATA_AGIOSITE = createKey("holy_isles/strata/agiosite");
    public static final ResourceKey<DensityFunction> STRATA_MOSSY_HOLYSTONE = createKey("holy_isles/strata/mossy_holystone");
    public static final ResourceKey<DensityFunction> STRATA_FERROSITE = createKey("holy_isles/strata/ferrosite");
    public static final ResourceKey<DensityFunction> STRATA_ARCTIC_PACKED_ICE = createKey("holy_isles/strata/arctic_packed_ice");
    public static final ResourceKey<DensityFunction> STRATA_IRRADIATED_HOLYSTONE = createKey("holy_isles/strata/irradiated_holystone");

    public static final ResourceKey<DensityFunction> CLOUD_SEA_NOISE = createKey("holy_isles/cloud_sea/noise");
    public static final ResourceKey<DensityFunction> CLOUD_SEA_Y_OFFSET = createKey("holy_isles/cloud_sea/y_offset");
    public static final ResourceKey<DensityFunction> CLOUD_SEA_PATTERN = createKey("holy_isles/cloud_sea/pattern");

    public static final ResourceKey<DensityFunction> STRUCTURES_DECAY = createKey("holy_isles/structures/decay");
    public static final ResourceKey<DensityFunction> STRUCTURES_DECAY_REDUCED = createKey("holy_isles/structures/decay_reduced");
    public static final ResourceKey<DensityFunction> STRUCTURES_INFECTED_BLOCKS = createKey("holy_isles/structures/infected_blocks");

    public static final ResourceKey<DensityFunction> STRUCTURES_STRUCTURE_COVER = createKey("holy_isles/structures/structure_cover");

    private static ResourceKey<DensityFunction> createKey(String name) {
        return ResourceKey.create(Registries.DENSITY_FUNCTION, Identifier.fromNamespaceAndPath(AetherII.MODID, name));
    }

    public static final ResourceKey<DensityFunction> SHIFT_X = createVanillaKey("shift_x");
    public static final ResourceKey<DensityFunction> SHIFT_Z = createVanillaKey("shift_z");
    public static final ResourceKey<DensityFunction> Y = createVanillaKey("y");

    private static ResourceKey<DensityFunction> createVanillaKey(String name) {
        return ResourceKey.create(Registries.DENSITY_FUNCTION, Identifier.withDefaultNamespace(name));
    }

    // Noises
    public static DensityFunction buildVegetationRarityMapper(HolderGetter<DensityFunction> function) {
        DensityFunction vegetation = getFunction(function, VEGETATION);
        DensityFunction density = vegetation;
        density = DensityFunctions.rangeChoice(getFunction(function, VEGETATION_RARE), -1.5, 0.45, density, DensityFunctions.constant(2.0));
        density = DensityFunctions.rangeChoice(getFunction(function, TEMPERATURE), ARCTIC_START_VALUE, 0.3, density, vegetation);
        density = DensityFunctions.rangeChoice(getFunction(function, EROSION), 0.0, MAGNETIC_START_VALUE, density, vegetation);
        return density;
    }

    public static DensityFunction buildCaveBiomesRarityMapper(HolderGetter<DensityFunction> function) {
        DensityFunction depth = getFunction(function, DEPTH);
        DensityFunction density = depth;
        density = DensityFunctions.rangeChoice(getFunction(function, CAVE_BIOMES), -1.5, 0.325, density, DensityFunctions.constant(-2.0));
        density = DensityFunctions.rangeChoice(depth, -1.5, -0.35, density, depth);
        density = DensityFunctions.rangeChoice(getFunction(function, RIDGES), -1.5, 0.2, density, depth);
        return density;
    }

    public static DensityFunction buildContinentsBaseHeightmap(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, BASE_ISLANDS);
        density = DensityFunctions.blendDensity(density);
        density = DensityFunctions.interpolated(density);
        density = density.squeeze();
        density = DensityFunctions.add(density, DensityFunctions.constant(0.1));
        return density;
    }


    public static DensityFunction buildContinentsHeightmap(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, CONTINENTS_BASE_HEIGHTMAP);
        density = DensityFunctions.findTopSurface(density, DensityFunctions.rangeChoice(getFunction(function, ELEVATION_MAPPER), 0.0, 0.4, DensityFunctions.constant(160), DensityFunctions.constant(192)), 96, 16);
        return density;
    }

    public static DensityFunction buildContinents(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate heightmap = new DensityFunctions.Spline.Coordinate(function.getOrThrow(CONTINENTS_HEIGHTMAP));
        return DensityFunctions.cacheOnce(DensityFunctions.rangeChoice(getFunction(function, ELEVATION_MAPPER), 0.0, 0.4, DensityFunctions.spline(continents(heightmap)), DensityFunctions.spline(continentsElevated(heightmap))));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> continents(I heightmap) {
        return CubicSpline.builder(heightmap)
                .addPoint(96, 0.0F)
                .addPoint(160, 1.0F)
                .build();
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> continentsElevated(I heightmap) {
        return CubicSpline.builder(heightmap)
                .addPoint(96, 0.0F)
                .addPoint(192, 1.0F)
                .build();
    }

    public static DensityFunction buildElevationMapper(HolderGetter<DensityFunction> function) {
        return DensityFunctions.cacheOnce(DensityFunctions.rangeChoice(getFunction(function, EROSION), -1.5, MAGNETIC_START_VALUE,
                DensityFunctions.rangeChoice(getFunction(function, TEMPERATURE), ARCTIC_START_VALUE, 1.5, getFunction(function, ELEVATION), getFunction(function, ELEVATION_DENSE)), getFunction(function, ELEVATION_DENSE)));
    }

    // Terrain
    public static DensityFunction buildShatteredIslands(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, BASE_3D_NOISE);
        density = DensityFunctions.add(density, DensityFunctions.constant(-0.1));
        density = DensityFunctions.add(density, DensityFunctions.constant(0.2));
        density = DensityFunctions.mul(density, getFunction(function, TOP_SLIDE_SHATTERED));
        density = DensityFunctions.add(density, factorizeShattered(function, -0.27));
        density = DensityFunctions.add(density, DensityFunctions.constant(0.1));
        density = DensityFunctions.mul(density, getFunction(function, BOTTOM_SLIDE_SHATTERED));
        density = DensityFunctions.add(density, factorizeShattered(function, -0.27));
        return density;
    }

    public static DensityFunction buildSunkenIslands(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, BASE_SUNKEN_3D_NOISE);
        density = DensityFunctions.add(density, DensityFunctions.constant(-0.1));
        density = DensityFunctions.add(density, DensityFunctions.constant(0.2));
        density = DensityFunctions.mul(density, getFunction(function, TOP_SLIDE_SUNKEN));
        density = DensityFunctions.add(density, factorizeSunken(function, -0.25));
        density = DensityFunctions.add(density, DensityFunctions.constant(0.1));
        density = DensityFunctions.mul(density, getFunction(function, BOTTOM_SLIDE_SUNKEN));
        density = DensityFunctions.add(density, factorizeSunken(function, -0.25));
        return density;
    }

    public static DensityFunction buildBaseIslands(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, BASE_3D_NOISE);
        density = DensityFunctions.add(density, DensityFunctions.constant(-0.03));
        density = DensityFunctions.add(density, DensityFunctions.constant(0.2));
        density = DensityFunctions.mul(density, selectSlide(function));
        density = DensityFunctions.add(density, factorize(function, -0.19));
        density = DensityFunctions.add(density, DensityFunctions.constant(0.1));
        density = DensityFunctions.mul(density, getFunction(function, BOTTOM_SLIDE));
        density = DensityFunctions.add(density, factorize(function, -0.19));
        density = DensityFunctions.cacheOnce(density);
        return density;
    }

    public static DensityFunction buildFinalIslands(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, BASE_ISLANDS);
        density = DensityFunctions.min(density, getFunction(function, NOISE_CAVES));
        density = DensityFunctions.max(density, DensityFunctions.rangeChoice(getFunction(function, Y), DimensionType.MIN_Y * 2, 130, DensityFunctions.constant(-1), getFunction(function, AetherIIDensityFunctions.SHATTERED_ISLANDS)));
        density = DensityFunctions.max(density, getFunction(function, SUNKEN_ISLANDS));
        density = DensityFunctions.blendDensity(density);
        density = DensityFunctions.interpolated(density);
        density = density.squeeze();
        return density;
    }

    // Base Islands
    public static DensityFunction buildFactor(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate temperature = new DensityFunctions.Spline.Coordinate(function.getOrThrow(TEMPERATURE));
        DensityFunctions.Spline.Coordinate erosion = new DensityFunctions.Spline.Coordinate(function.getOrThrow(EROSION));
        DensityFunctions.Spline.Coordinate ridges = new DensityFunctions.Spline.Coordinate(function.getOrThrow(RIDGES));
        return DensityFunctions.spline(factor(temperature, erosion, ridges));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> factor(I temperature, I erosion, I ridges) {
        CubicSpline<C, I> temperatureSpline = CubicSpline.builder(temperature)
                .addPoint(ARCTIC_START_VALUE - 0.06F, 1.0F)
                .addPoint(ARCTIC_START_VALUE - 0.03F, 1.5F)
                .addPoint(ARCTIC_START_VALUE, 7.5F)
                .addPoint(ARCTIC_START_VALUE + 0.075F , 1.0F)
                .addPoint(IRRADIATED_START_VALUE - 0.075F, 1.0F)
                .addPoint(IRRADIATED_START_VALUE, 7.5F)
                .addPoint(IRRADIATED_START_VALUE + 0.06F, 1.0F)
                .build();

        CubicSpline<C, I> erosionSpline = CubicSpline.builder(erosion)
                .addPoint(MAGNETIC_START_VALUE - 0.075F, temperatureSpline)
                .addPoint(MAGNETIC_START_VALUE, 7.5F)
                .addPoint(MAGNETIC_START_VALUE + 0.06F, 1.0F)
                .build();

        return CubicSpline.builder(ridges)
                .addPoint(0.0F, 3.0F)
                .addPoint(0.2F, erosionSpline)
                .build();
    }

    public static DensityFunction factorize(HolderGetter<DensityFunction> function, double value) {
        DensityFunction density = getFunction(function, FACTOR);
        density = DensityFunctions.mul(density, DensityFunctions.constant(value));
        density = DensityFunctions.mul(density, getFunction(function, TERRAIN_SHAPER));
        return density;
    }


    public static DensityFunction buildTopSlide(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_MAPPER));
        return DensityFunctions.cacheOnce(DensityFunctions.spline(topSlide(y, elevation, 0.0F)));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> topSlide(I y, I elevation, float value) {
        return CubicSpline.builder(elevation)
                .addPoint(0.1F, slidePiece(y, 128, 184, 1, value))
                .addPoint(0.15F, slidePiece(y, 136, 192, 1, value))
                .addPoint(0.2F, slidePiece(y, 144, 200, 1, value))
                .addPoint(0.25F, slidePiece(y, 152, 208, 1, value))
                .addPoint(0.3F, slidePiece(y, 160, 216, 1, value))
                .addPoint(0.35F, slidePiece(y, 168, 224, 1, value))
                .addPoint(0.4F, slidePiece(y, 176, 232, 1, value))
                .addPoint(0.45F, slidePiece(y, 184, 240, 1, value))
                .addPoint(0.5F, slidePiece(y, 192, 248, 1, value))
                .addPoint(0.55F, slidePiece(y, 200, 256, 1, value))
                .addPoint(0.6F, slidePiece(y, 208, 264, 1, value))
                .addPoint(0.65F, slidePiece(y, 216, 272, 1, value))
                .addPoint(0.7F, slidePiece(y, 224, 280, 1, value))
                .addPoint(0.75F, slidePiece(y, 232, 288, 1, value))
                .build();
    }

    public static DensityFunction buildBottomSlide(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_MAPPER));
        return DensityFunctions.spline(bottomSlide(y, elevation));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> bottomSlide(I y, I elevation) {
        return CubicSpline.builder(elevation)
                .addPoint(0.1F, slidePiece(y, -64, 128, 0, 1))
                .addPoint(0.15F, slidePiece(y, -56, 136, 0, 1))
                .addPoint(0.2F, slidePiece(y, -48, 144, 0, 1))
                .addPoint(0.25F, slidePiece(y, -40, 152, 0, 1))
                .addPoint(0.3F, slidePiece(y, -32, 160, 0, 1))
                .addPoint(0.35F, slidePiece(y, -24, 168, 0, 1))
                .addPoint(0.4F, slidePiece(y, -16, 176, 0, 1))
                .addPoint(0.45F, slidePiece(y, -8, 184, 0, 1))
                .addPoint(0.5F, slidePiece(y, 0, 192, 0, 1))
                .addPoint(0.55F, slidePiece(y, 8, 200, 0, 1))
                .addPoint(0.6F, slidePiece(y, 16, 208, 0, 1))
                .addPoint(0.65F, slidePiece(y, 24, 216, 0, 1))
                .addPoint(0.7F, slidePiece(y, 32, 224, 0, 1))
                .addPoint(0.75F, slidePiece(y, 40, 232, 0, 1))
                .build();
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> slidePiece(I y, float locationFrom, float locationTo, float valueFrom, float valueTo) {
        return CubicSpline.builder(y)
                .addPoint(locationFrom, valueFrom)
                .addPoint(locationTo, valueTo)
                .build();
    }

    public static DensityFunction selectSlide(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, TEMPERATURE);
        density = DensityFunctions.rangeChoice(density, ARCTIC_START_VALUE, 1.5, getFunction(function, TOP_SLIDE), getFunction(function, TOP_SLIDE_ARCTIC));
        density = DensityFunctions.rangeChoice(getFunction(function, EROSION), 0.0, MAGNETIC_START_VALUE, density, getFunction(function, TOP_SLIDE));
        density = DensityFunctions.cacheOnce(density);
        return density;
    }


    public static DensityFunction buildSloper(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_MAPPER));
        return DensityFunctions.cacheOnce(DensityFunctions.spline(topSlide(y, elevation, 2.0F)));
    }

    public static DensityFunction selectSloper(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, TEMPERATURE);
        density = DensityFunctions.rangeChoice(density, ARCTIC_START_VALUE, 1.5, getFunction(function, SLOPER), getFunction(function, SLOPER_ARCTIC));
        density = DensityFunctions.rangeChoice(getFunction(function, EROSION), 0.0, MAGNETIC_START_VALUE, density, getFunction(function, SLOPER));
        density = DensityFunctions.mul(density, getFunction(function, UNDERGROUND_SHAPER));
        density = DensityFunctions.cacheOnce(density);
        return density;
    }


    public static DensityFunction buildBaseTerrainShaper(HolderGetter<DensityFunction> function) {
        DensityFunction density = getFunction(function, AMPLIFICATION);
        density = DensityFunctions.add(density, DensityFunctions.yClampedGradient(96, 128, 0.65, 0.35));
        density = DensityFunctions.mul(density, selectSloper(function));
        return density.clamp(0, 1);
    }

    public static DensityFunction buildTerrainShaper(HolderGetter<DensityFunction> function) {
        DensityFunction base = getFunction(function, BASE_TERRAIN_SHAPER);
        DensityFunction density = base;
        density = DensityFunctions.rangeChoice(DensityFunctions.add(getFunction(function, Y), getFunction(function, LAKES_Y_OFFSET)), DimensionType.MIN_Y * 2, 128, density, DensityFunctions.mul(density, getFunction(function, LAKES_FACTOR)));
        density = DensityFunctions.rangeChoice(getFunction(function, EROSION), MAGNETIC_START_VALUE, 1.5, density, DensityFunctions.rangeChoice(getFunction(function, TEMPERATURE), ARCTIC_START_VALUE, 1.5, density, DensityFunctions.rangeChoice(DensityFunctions.add(getFunction(function, Y), getFunction(function, LAKES_Y_OFFSET_ARCTIC)), DimensionType.MIN_Y * 2, 160, base, DensityFunctions.mul(base, getFunction(function, LAKES_FACTOR)))));
        density = DensityFunctions.rangeChoice(getFunction(function, TEMPERATURE), -1.5, IRRADIATED_START_VALUE, density, base);
        return density;
    }

    // Arctic Islands
    public static DensityFunction buildTopSlideArctic(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_MAPPER));
        return DensityFunctions.spline(topSlideArctic(y, elevation, 0.0F));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> topSlideArctic(I y, I elevation, float value) {
        return CubicSpline.builder(elevation)
                .addPoint(0.0F, slidePiece(y, 128, 200, 1, value))
                .addPoint(0.05F, slidePiece(y, 136, 212, 1, value))
                .addPoint(0.1F, slidePiece(y, 144, 224, 1, value))
                .addPoint(0.15F, slidePiece(y, 152, 236, 1, value))
                .addPoint(0.2F, slidePiece(y, 160, 248, 1, value))
                .addPoint(0.25F, slidePiece(y, 168, 260, 1, value))
                .addPoint(0.3F, slidePiece(y, 176, 272, 1, value))
                .addPoint(0.33F, slidePiece(y, 184, 284, 1, value))
                .addPoint(0.36F, slidePiece(y, 192, 296, 1, value))
                .addPoint(0.4F, slidePiece(y, 200, 308, 1, value))
                .addPoint(0.425F, slidePiece(y, 208, 320, 1, value))
                .addPoint(0.45F, slidePiece(y, 216, 332, 1, value))
                .addPoint(0.575F, slidePiece(y, 224, 344, 1, value))
                .build();
    }


    public static DensityFunction buildSloperArctic(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_MAPPER));
        return DensityFunctions.spline(topSlideArctic(y, elevation, 2.0F));
    }

    // Shattered Islands
    public static DensityFunction buildFactorShattered(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate temperature = new DensityFunctions.Spline.Coordinate(function.getOrThrow(TEMPERATURE));
        DensityFunctions.Spline.Coordinate erosion = new DensityFunctions.Spline.Coordinate(function.getOrThrow(EROSION));
        DensityFunctions.Spline.Coordinate ridges = new DensityFunctions.Spline.Coordinate(function.getOrThrow(RIDGES));
        return DensityFunctions.spline(factorShattered(temperature, erosion, ridges));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> factorShattered(I temperature, I erosion, I ridges) {
        CubicSpline<C, I> temperatureSpline = CubicSpline.builder(temperature)
                .addPoint(ARCTIC_START_VALUE - 0.06F, 1.0F)
                .addPoint(ARCTIC_START_VALUE - 0.03F, 1.5F)
                .addPoint(ARCTIC_START_VALUE, 7.5F)
                .addPoint(ARCTIC_START_VALUE + 0.075F , 1.0F)
                .addPoint(IRRADIATED_START_VALUE - 0.075F, 1.0F)
                .addPoint(IRRADIATED_START_VALUE, 7.5F)
                .addPoint(IRRADIATED_START_VALUE + 0.06F, 1.0F)
                .build();

        CubicSpline<C, I> erosionSpline = CubicSpline.builder(erosion)
                .addPoint(MAGNETIC_START_VALUE - 0.075F, temperatureSpline)
                .addPoint(MAGNETIC_START_VALUE, 7.5F)
                .addPoint(MAGNETIC_START_VALUE + 0.06F, 1.0F)
                .build();

        return CubicSpline.builder(ridges)
                .addPoint(0.05F, 2.0F)
                .addPoint(0.2F, erosionSpline)
                .build();
    }

    public static DensityFunction factorizeShattered(HolderGetter<DensityFunction> function, double value) {
        DensityFunction density = getFunction(function, FACTOR_SHATTERED);
        density = DensityFunctions.mul(density, DensityFunctions.constant(value));
        density = DensityFunctions.mul(density, DensityFunctions.add(DensityFunctions.constant(0.5D), getFunction(function, AMPLIFICATION)));
        return density;
    }

    public static DensityFunction buildTopSlideShattered(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_SHATTERED));
        return DensityFunctions.spline(topSlideShattered(y, elevation));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> topSlideShattered(I y, I elevation) {
        return CubicSpline.builder(elevation)
                .addPoint(0.05F, slidePiece(y, 162, 182, 1, 0.0F))
                .addPoint(0.1F, slidePiece(y, 166, 186, 1, 0.0F))
                .addPoint(0.15F, slidePiece(y, 170, 190, 1, 0.0F))
                .addPoint(0.2F, slidePiece(y, 174, 194, 1, 0.0F))
                .addPoint(0.25F, slidePiece(y, 178, 198, 1, 0.0F))
                .addPoint(0.3F, slidePiece(y, 182, 202, 1, 0.0F))
                .addPoint(0.35F, slidePiece(y, 186, 206, 1, 0.0F))
                .addPoint(0.4F, slidePiece(y, 190, 210, 1, 0.0F))
                .addPoint(0.45F, slidePiece(y, 194, 214, 1, 0.0F))
                .addPoint(0.5F, slidePiece(y, 198, 218, 1, 0.0F))
                .build();
    }

    public static DensityFunction buildBottomSlideShattered(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_SHATTERED));
        return DensityFunctions.spline(bottomSlideShattered(y, elevation));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> bottomSlideShattered(I y, I elevation) {
        return CubicSpline.builder(elevation)
                .addPoint(0.05F, slidePiece(y, 130, 162, 0, 1))
                .addPoint(0.1F, slidePiece(y, 134, 166, 0, 1))
                .addPoint(0.15F, slidePiece(y, 138, 170, 0, 1))
                .addPoint(0.2F, slidePiece(y, 142, 174, 0, 1))
                .addPoint(0.25F, slidePiece(y, 146, 178, 0, 1))
                .addPoint(0.3F, slidePiece(y, 150, 182, 0, 1))
                .addPoint(0.35F, slidePiece(y, 154, 186, 0, 1))
                .addPoint(0.4F, slidePiece(y, 158, 190, 0, 1))
                .addPoint(0.45F, slidePiece(y, 162, 194, 0, 1))
                .addPoint(0.5F, slidePiece(y, 166, 198, 0, 1))
                .build();
    }

    // Sunken Islands
    public static DensityFunction buildFactorSunken(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate continents = new DensityFunctions.Spline.Coordinate(function.getOrThrow(CONTINENTS));
        return DensityFunctions.spline(factorSunken(continents));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> factorSunken(I continents) {
        return CubicSpline.builder(continents)
                .addPoint(1.0F, 7.5F)
                .addPoint(2.0F, 1.0F)
                .build();
    }

    public static DensityFunction factorizeSunken(HolderGetter<DensityFunction> function, double value) {
        DensityFunction density = getFunction(function, FACTOR_SUNKEN);
        density = DensityFunctions.mul(density, DensityFunctions.constant(value));
        density = DensityFunctions.mul(density, DensityFunctions.add(DensityFunctions.constant(0.35D), getFunction(function, AMPLIFICATION)));
        return density;
    }

    public static DensityFunction buildTopSlideSunken(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_SUNKEN));
        return DensityFunctions.spline(topSlideSunken(y, elevation));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> topSlideSunken(I y, I elevation) {
        return CubicSpline.builder(elevation)
                .addPoint(0.05F, slidePiece(y, 64, 136, 1, 0.0F))
                .addPoint(0.15F, slidePiece(y, 68, 140, 1, 0.0F))
                .addPoint(0.25F, slidePiece(y, 72, 144, 1, 0.0F))
                .addPoint(0.35F, slidePiece(y, 76, 148, 1, 0.0F))
                .addPoint(0.45F, slidePiece(y, 80, 152, 1, 0.0F))
                .addPoint(0.55F, slidePiece(y, 84, 156, 1, 0.0F))
                .build();
    }

    public static DensityFunction buildBottomSlideSunken(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_SUNKEN));
        return DensityFunctions.spline(bottomSlideSunken(y, elevation));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> bottomSlideSunken(I y, I elevation) {
        return CubicSpline.builder(elevation)
                .addPoint(0.05F, slidePiece(y, 36, 60, 0, 1))
                .addPoint(0.15F, slidePiece(y, 40, 64, 0, 1))
                .addPoint(0.25F, slidePiece(y, 44, 68, 0, 1))
                .addPoint(0.35F, slidePiece(y, 48, 72, 0, 1))
                .addPoint(0.45F, slidePiece(y, 52, 76, 0, 1))
                .addPoint(0.55F, slidePiece(y, 56, 80, 0, 1))
                .build();
    }

    // Underground
    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> caveGradient(I y) {
        return CubicSpline.builder(y)
                .addPoint(96, 0.0F)
                .addPoint(112, 0.175F)
                .build();
    }

    public static DensityFunction buildNoiseCaves(HolderGetter<DensityFunction> function, HolderGetter<NormalNoise.NoiseParameters> noise) {
        DensityFunction density = DensityFunctions.weirdScaledSampler(getFunction(function, BASE_3D_NOISE), noise.getOrThrow(AetherIINoises.CAVE_THICKNESS), DensityFunctions.WeirdScaledSampler.RarityValueMapper.TYPE1);
        density = DensityFunctions.add(density, DensityFunctions.yClampedGradient(16, 32, 0.05, 0.0));
        density = DensityFunctions.add(density, DensityFunctions.constant(-0.125));
        density = DensityFunctions.add(density, DensityFunctions.weirdScaledSampler(getFunction(function, BASE_3D_NOISE), noise.getOrThrow(AetherIINoises.CAVES), DensityFunctions.WeirdScaledSampler.RarityValueMapper.TYPE2));
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        density = DensityFunctions.add(density, DensityFunctions.spline(caveGradient(y)));
        density = DensityFunctions.cacheOnce(density);
        return density;
    }


    public static DensityFunction buildUndergroundShaper(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate y = new DensityFunctions.Spline.Coordinate(function.getOrThrow(Y));
        return DensityFunctions.spline(undergroundShaper(y));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> undergroundShaper(I y) {
        return CubicSpline.builder(y)
                .addPoint(0, 3.0F)
                .addPoint(8, 1.0F)
                .addPoint(16, 0.7F)
                .addPoint(32, 0.5F)
                .addPoint(64, 0.55F)
                .addPoint(72, 0.6F)
                .addPoint(88, 0.8F)
                .addPoint(96, 0.9F)
                .addPoint(112, 1.0F)
                .build();
    }

    // Lakes
    public static DensityFunction buildLakeRiverNoise(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate baseRiverNoise = new DensityFunctions.Spline.Coordinate(function.getOrThrow(LAKES_BASE_RIVER_NOISE));
        return DensityFunctions.spline(lakeRiverNoise(baseRiverNoise));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> lakeRiverNoise(I baseRiverNoise) {
        return CubicSpline.builder(baseRiverNoise)
                .addPoint(0.0F, 0.305F)
                .addPoint(0.022F, 0.3F)
                .addPoint(0.075F, 0.0F)
                .build();
    }

    public static DensityFunction buildLakeFactor(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate lakes = new DensityFunctions.Spline.Coordinate(function.getOrThrow(LAKES_NOISE));
        DensityFunctions.Spline.Coordinate temperature = new DensityFunctions.Spline.Coordinate(function.getOrThrow(TEMPERATURE));
        return DensityFunctions.spline(lakeFactor(lakes, temperature));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> lakeFactor(I lakes, I temperature) {

        CubicSpline<C, I> lakeSpline = CubicSpline.builder(lakes)
                .addPoint(0.15F, 1.0F)
                .addPoint(0.3F, 1.35F)
                .addPoint(0.325F, 1.75F)
                .addPoint(0.345F, 2.25F)
                .addPoint(0.35F, 5.0F)
                .addPoint(0.4F, 25.0F)
                .build();

        CubicSpline<C, I> lakeSplineArctic = CubicSpline.builder(lakes)
                .addPoint(0.15F, 1.0F)
                .addPoint(0.3F, 1.35F)
                .addPoint(0.325F, 1.75F)
                .addPoint(0.345F, 2.25F)
                .addPoint(0.35F, 5.0F)
                .addPoint(0.4F, 75.0F)
                .addPoint(0.5F, 200.0F)
                .build();

        return CubicSpline.builder(temperature)
                .addPoint(ARCTIC_START_VALUE, lakeSplineArctic)
                .addPoint(ARCTIC_START_VALUE + 0.075F, lakeSpline)
                .addPoint(IRRADIATED_START_VALUE - 0.075F, lakeSpline)
                .addPoint(IRRADIATED_START_VALUE, 1.0F)
                .build();
    }


    public static DensityFunction buildLakeYOffset(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_MAPPER));
        return DensityFunctions.cacheOnce(DensityFunctions.spline(lakeYOffset(elevation)));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> lakeYOffset(I elevation) {
        return CubicSpline.builder(elevation)
                .addPoint(0.15F, 0)
                .addPoint(0.1525F, -8)
                .addPoint(0.25F, -8)
                .addPoint(0.2525F, -16)
                .addPoint(0.35F, -16)
                .addPoint(0.3525F, -32)
                .addPoint(0.45F, -32)
                .addPoint(0.4525F, -48)
                .addPoint(0.55F, -48)
                .addPoint(0.5525F, -64)
                .addPoint(0.65F, -64)
                .addPoint(0.6525F, -80)
                .addPoint(0.75F, -80)
                .addPoint(0.7525F, -96)
                .build();
    }

    public static DensityFunction buildLakeYOffsetArctic(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_MAPPER));
        return DensityFunctions.cacheOnce(DensityFunctions.spline(lakeYOffsetArctic(elevation)));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> lakeYOffsetArctic(I elevation) {
        return CubicSpline.builder(elevation)
                .addPoint(0.15F, 0)
                .addPoint(0.1525F, -8)
                .addPoint(0.25F, -8)
                .addPoint(0.2525F, -16)
                .addPoint(0.325F, -16)
                .addPoint(0.32525F, -32)
                .addPoint(0.4F, -32)
                .addPoint(0.425F, -48)
                .addPoint(0.45F, -48)
                .addPoint(0.4525F, -64)
                .addPoint(0.5F, -64)
                .addPoint(0.5025F, -80)
                .addPoint(0.525F, -80)
                .addPoint(0.52525F, -96)
                .addPoint(0.55F, -96)
                .addPoint(0.5525F, -112)
                .addPoint(0.575F, -112)
                .addPoint(0.57525F, -128)
                .build();
    }

    public static DensityFunction buildLakeWaterfallFrequencyDeterminer(HolderGetter<DensityFunction> function) {
        DensityFunctions.Spline.Coordinate elevation = new DensityFunctions.Spline.Coordinate(function.getOrThrow(ELEVATION_MAPPER));
        return DensityFunctions.cacheOnce(DensityFunctions.spline(lakeWaterfallFrequencyDeterminer(elevation)));
    }

    public static <C, I extends BoundedFloatFunction<C>> CubicSpline<C, I> lakeWaterfallFrequencyDeterminer(I elevation) {
        return CubicSpline.builder(elevation)
                .addPoint(0.125F, 0)
                .addPoint(0.15125F, 1)
                .addPoint(0.1575F, 0)
                .addPoint(0.225F, 0)
                .addPoint(0.25125F, 1)
                .addPoint(0.2575F, 0)
                .addPoint(0.325F, 0)
                .addPoint(0.35125F, 1)
                .addPoint(0.3575F, 0)
                .addPoint(0.425F, 0)
                .addPoint(0.45125F, 1)
                .addPoint(0.4575F, 0)
                .addPoint(0.525F, 0)
                .addPoint(0.55125F, 1)
                .addPoint(0.5575F, 0)
                .addPoint(0.625F, 0)
                .addPoint(0.65125F, 1)
                .addPoint(0.6575F, 0)
                .addPoint(0.725F, 0)
                .addPoint(0.75125F, 1)
                .addPoint(0.7575F, 0)
                .build();
    }

    // Environmental
    public static DensityFunction buildBaseEnvironmentalNoise(long seed) {
        return DensityFunctions.add(DensityFunctions.mul(new PerlinNoiseFunction(new NormalNoise.NoiseParameters(0, 0.75F, 0.5F, 0.25F, 1.0F), 0.05D, 0.0D, seed), DensityFunctions.constant(1.0D)), DensityFunctions.constant(0.1D));
    }

    public static DensityFunction getFunction(HolderGetter<DensityFunction> function, ResourceKey<DensityFunction> key) {
        return new DensityFunctions.HolderHolder(function.getOrThrow(key));
    }
}