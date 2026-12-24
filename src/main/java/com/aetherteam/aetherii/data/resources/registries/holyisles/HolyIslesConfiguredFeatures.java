package com.aetherteam.aetherii.data.resources.registries.holyisles;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.block.AetherIIBlockStateProperties;
import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.block.natural.*;
import com.aetherteam.aetherii.data.resources.registries.AetherIIConfiguredFeatures;
import com.aetherteam.aetherii.data.resources.registries.AetherIIDensityFunctions;
import com.aetherteam.aetherii.world.density.DensityTest;
import com.aetherteam.aetherii.world.feature.AetherIIFeatures;
import com.aetherteam.aetherii.world.feature.StructureCoverFeature;
import com.aetherteam.aetherii.world.feature.configuration.*;
import com.aetherteam.aetherii.world.feature.predicate.DoubleTreeSurfacePredicate;
import com.aetherteam.aetherii.world.feature.stateprovider.DensityFunctionProvider;
import com.aetherteam.aetherii.world.ruletest.StripedPosRuleTest;
import com.aetherteam.aetherii.world.tree.decorator.*;
import com.aetherteam.aetherii.world.tree.foliage.AetherBushFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.amberoot.AmberootFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.amberoot.LargeAmberootFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.amberoot.SingularAmberootFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.crystalroot.CrystalrootFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.greatroot.GreatboaFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.greatroot.GreatoakFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.greatroot.GreatrootFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.skyroot.*;
import com.aetherteam.aetherii.world.tree.foliage.wisproot.WisprootFoliagePlacer;
import com.aetherteam.aetherii.world.tree.foliage.wisproot.WisptopFoliagePlacer;
import com.aetherteam.aetherii.world.tree.trunk.MultiTreeTrunkPlacer;
import com.google.common.collect.ImmutableList;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.LeafLitterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.ThreeLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.*;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLogsDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.PlaceOnGroundDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.material.Fluids;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class HolyIslesConfiguredFeatures {
    public static final RuleTest HOLYSTONE_ORE_TEST = new TagMatchTest(AetherIITags.Blocks.HOLYSTONE_ORE_REPLACEABLE);
    public static final RuleTest UNDERSHALE_ORE_TEST = new TagMatchTest(AetherIITags.Blocks.UNDERSHALE_ORE_REPLACEABLE);
    public static final RuleTest UNDERGROUND_TEST = new TagMatchTest(AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS);

    // Surface
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYROOT_TWIGS = createKey("skyroot_twigs");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HOLYSTONE_ROCKS = createKey("holystone_rocks");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MOSSY_HOLYSTONE_BOULDER = createKey("mossy_holystone_boulder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERWATER_MOSSY_HOLYSTONE_BOULDER = createKey("underwater_mossy_holystone_boulder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICESTONE_BOULDER = createKey("icestone_boulder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERWATER_ARCTIC_HOLYSTONE_BOULDER = createKey("underwater_arctic_holystone_boulder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HOLYSTONE_LOGAN_ROCK = createKey("holystone_logan_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICESTONE_LOGAN_ROCK = createKey("icestone_logan_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MOA_NEST = createKey("moa_nest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANIMAL_DEN = createKey("animal_den");


    // Vegetation
    public static final ResourceKey<ConfiguredFeature<?, ?>> GRASS_FIELD = createKey("grass_field");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_GRASS = createKey("small_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEDIUM_GRASS = createKey("medium_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_GRASS = createKey("large_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> IRRADIATED_GRASS = createKey("irradiated_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MYCELIAL_SPROUTS = createKey("mycelial_sprouts");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AETHER_FERN = createKey("aether_fern");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VALKYRIE_SPROUT = createKey("valkyrie_sprout");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AETHER_BUSH = createKey("aether_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUEBERRY_BUSH = createKey("blueberry_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_TREE = createKey("orange_tree_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PHYGTAIL = createKey("phygtail");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CYAN_REEDS = createKey("cyan_reeds");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_BELLS = createKey("pink_bells");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRETTL_PLANT = createKey("brettl_plant");

    public static final ResourceKey<ConfiguredFeature<?, ?>> AETHER_BUSH_PATCH = createKey("aether_bush_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AETHER_BUSH_HEDGE = createKey("aether_bush_hedge");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYROOT_BUSH = createKey("skyroot_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISPTOP_BUSH = createKey("wisptop_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATROOT_BUSH = createKey("greatroot_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATBOA_BUSH = createKey("greatboa_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUEBERRY_BUSH_PATCH = createKey("blueberry_bush_patch");

    public static final ResourceKey<ConfiguredFeature<?, ?>> HOLY_ISLES_FLOWER_PATCH = createKey("holy_isles_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOURISHING_FIELD_FLOWER_PATCH = createKey("flourishing_field_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERDANT_WOODS_WARM_FLOWERS = createKey("verdant_woods_warm_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERDANT_WOODS_COOL_FLOWERS = createKey("verdant_woods_cool_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERDANT_WOODS_FLOWER_PATCH = createKey("verdant_woods_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHROUDED_FOREST_FLOWER_PATCH = createKey("shroudest_forest_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHIMMERING_BASIN_FLOWERS = createKey("shimmering_basin_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHIMMERING_BASIN_FLOWER_PATCH = createKey("shimmering_basin_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNETIC_PLURACIAN = createKey("magnetic_pluracian");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNETIC_GOLDSHOOT = createKey("magnetic_goldshoot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNETIC_SCAR_FLOWERS = createKey("magnetic_scar_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNETIC_SCAR_FLOWER_PATCH = createKey("magnetic_scar_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TURQUOISE_FOREST_FLOWERS = createKey("turquoise_forest_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TURQUOISE_FOREST_FLOWER_PATCH = createKey("turquoise_forest_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GLISTENING_SWAMP_FLOWERS = createKey("glistening_swamp_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GLISTENING_SWAMP_FLOWER_PATCH = createKey("glistening_swamp_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VIOLET_HIGHWOODS_FLOWERS = createKey("violet_highwoods_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VIOLET_HIGHWOODS_FLOWER_PATCH = createKey("violet_highwoods_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCTIC_SATIVAL_SHOOT = createKey("arctic_satival_shoot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCTIC_HOLPUPEA = createKey("arctic_holpupea");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCTIC_SPIKESPRING = createKey("arctic_spikespring");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FRIGID_SIERRA_FLOWER_PATCH = createKey("frigid_sierra_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ENDURING_WOODLAND_DARK_FLOWERS = createKey("enduring_woodland_dark_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ENDURING_WOODLAND_LIGHT_FLOWERS = createKey("enduring_woodland_light_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ENDURING_WOODLAND_FLOWER_PATCH = createKey("enduring_woodland_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FROZEN_LAKES_FLOWERS = createKey("frozen_lakes_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FROZEN_LAKES_FLOWER_PATCH = createKey("frozen_lakes_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHEER_TUNDRA_FLOWERS = createKey("sheer_tundra_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHEER_TUNDRA_FLOWER_PATCH = createKey("sheer_tundra_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNETIC_SHROOM_PATCH = createKey("magnetic_shroom_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_FLOWER_PATCH = createKey("bryalinn_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FERROSITE_PILLAR_BLOCK_PATCH = createKey("ferrosite_pillar_block_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FERROSITE_PILLAR_VEGETATION_PATCH = createKey("ferrosite_pillar_vegetation_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HIGHFIELDS_CRYSTAL_ISLAND_FLOWER_PATCH = createKey("highfields_crystal_island_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNETIC_CRYSTAL_ISLAND_FLOWER_PATCH = createKey("magnetic_crystal_island_flower_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCTIC_CRYSTAL_ISLAND_FLOWER_PATCH = createKey("arctic_crystal_island_flower_patch");

    public static final ResourceKey<ConfiguredFeature<?, ?>> SHORT_ARILUM = createKey("short_arilum");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARILUM = createKey("arilum");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOMING_ARILUM = createKey("blooming_arilum");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MIXED_ARILUM = createKey("mixed_arilum");
    public static final ResourceKey<ConfiguredFeature<?, ?>> POND_ARILUM = createKey("pond_arilum");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TREE_MOSS_COVER = createKey("tree_moss_cover");

    public static final ResourceKey<ConfiguredFeature<?, ?>> AETHER_GRASS_BONEMEAL = createKey("aether_grass_bonemeal");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARILUM_BONEMEAL = createKey("arilum_bonemeal");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOMING_ARILUM_BONEMEAL = createKey("blooming_arilum_bonemeal");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARILUM_RANDOM_BONEMEAL = createKey("arilum_random_bonemeal");


    // Trees
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBEROOT = createKey("amberoot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_AMBEROOT = createKey("large_amberoot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SINGULAR_AMBEROOT = createKey("singular_amberoot");

    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBEROOT_WITH_FERNS = createKey("amberoot_with_ferns");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_AMBEROOT_WITH_FERNS = createKey("large_amberoot_with_ferns");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SINGULAR_AMBEROOT_WITH_FERNS = createKey("singular_amberoot_with_ferns");

    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBEROOT_SNOWY = createKey("amberoot_snowy");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_AMBEROOT_SNOWY = createKey("large_amberoot_snowy");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SINGULAR_AMBEROOT_SNOWY = createKey("singular_amberoot_snowy");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_AMBEROOT_FIELDS = createKey("trees_amberoot_fields");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_AMBEROOT_SPARSE = createKey("trees_amberoot_sparse");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_AMBEROOT_DENSE = createKey("trees_amberoot_dense");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_AMBEROOT_SNOWY = createKey("trees_amberoot_snowy");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CRYSTALROOT = createKey("crystalroot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CRYSTALROOT_SAPLING = createKey("crystalroot_sapling");

    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_BRYALINN_SKYROOT_TREE = createKey("fallen_bryalinn_skyroot_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_SHAYELINN_SKYROOT_TREE = createKey("fallen_shayelinn_skyroot_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_WISPROOT_TREE = createKey("fallen_wisproot_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_OVERGROWN_WISPROOT_TREE = createKey("fallen_overgrown_wisproot_tree");

    // Highfields
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYROOT = createKey("skyroot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYROOT_WITH_FERNS = createKey("skyroot_with_ferns");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHORT_SKYROOT = createKey("short_skyroot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHORT_SKYROOT_WITH_FERNS = createKey("short_skyroot_with_ferns");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_SKYROOT = createKey("large_skyroot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_SKYROOT_WITH_FERNS = createKey("large_skyroot_with_ferns");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NEST_SKYROOT = createKey("nest_skyroot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYPLANE = createKey("skyplane");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYPLANE_PATCH = createKey("skyplane_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHORT_SKYPLANE = createKey("short_skyplane");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHORT_SKYPLANE_WITH_FERNS = createKey("short_skyplane_with_ferns");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISPROOT = createKey("wisproot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISPROOT_WITH_FERNS = createKey("wisproot_with_ferns");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATOAK = createKey("greatoak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_GREATOAK = createKey("tall_greatoak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_GREATOAK_WITH_LEAF_PILES = createKey("tall_greatoak_with_leaf_piles");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHORT_GREATOAK = createKey("short_greatoak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHORT_GREATOAK_WITH_FERNS = createKey("short_greatoak_with_ferns");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_FLOURISHING_FIELD = createKey("trees_biome_flourishing_field");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_VERDANT_WOODS = createKey("trees_biome_verdant_woods");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_SHROUDED_FOREST = createKey("trees_biome_shrouded_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_SHIMMERING_BASIN = createKey("trees_biome_shimmering_basin");

    // Magnetic
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYBIRCH = createKey("skybirch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISPTOP = createKey("wisptop");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISPTOP_WITH_LEAF_PILES = createKey("wisptop_with_leaf_piles");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISPTOP_WITH_FERROSITE_SAND = createKey("wisptop_with_ferrosite_sand");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATROOT = createKey("greatroot");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SWAMP_GREATROOT = createKey("swamp_greatroot");

    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_MAGNETIC_SHROOM = createKey("small_magnetic_shroom");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEDIUM_MAGNETIC_SHROOM = createKey("medium_magnetic_shroom");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_MAGNETIC_SHROOM = createKey("huge_magnetic_shroom");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_MAGNETIC_SCAR = createKey("trees_biome_magnetic_scar");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_TURQUOISE_FOREST = createKey("trees_biome_turquoise_forest");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_GLISTENING_SWAMP = createKey("trees_glistening_swamp");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_VIOLET_HIGHWOODS = createKey("trees_biome_violet_highwoods");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNETIC_SHROOMS_BIOME_GLISTENING_SWAMP = createKey("magnetic_shrooms_biome_glistening_swamp");

    // Arctic
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYPINE = createKey("skypine");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYPINE_DECORATED = createKey("skypine_decorated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATBOA = createKey("greatboa");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATBOA_DECORATED = createKey("greatboa_decorated");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_FRIGID_SIERRA = createKey("trees_biome_frigid_sierra");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_ENDURING_WOODLANDS = createKey("trees_biome_enduring_woodland");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_BIOME_FROZEN_LAKES = createKey("trees_biome_frozen_lakes");

    // Irradiated
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYROOT_IRRADIATED = createKey("skyroot_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_SKYROOT_IRRADIATED = createKey("large_skyroot_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYPLANE_IRRADIATED = createKey("skyplane_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYBIRCH_IRRADIATED = createKey("skybirch_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYPINE_IRRADIATED = createKey("skypine_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISPROOT_IRRADIATED = createKey("wisproot_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WISPTOP_IRRADIATED = createKey("wisptop_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATROOT_IRRADIATED = createKey("greatroot_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATOAK_IRRADIATED = createKey("greatoak_irradiated");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREATBOA_IRRADIATED = createKey("greatboa_irradiated");

    public static final ResourceKey<ConfiguredFeature<?, ?>> TREES_IRRADIATED = createKey("trees_irradiated");

    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_MAGNETIC_SHROOM_GROWN = createKey("huge_magnetic_shroom_grown");


    // Underground
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKY_ROOTS = createKey("sky_roots");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FROSTED_SKY_ROOTS = createKey("frosted_sky_roots");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICE = createKey("ice");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICE_CRYSTALS = createKey("ice_crystals");
    public static final ResourceKey<ConfiguredFeature<?, ?>> POINTED_HOLYSTONE = createKey("pointed_holystone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> POINTED_ICHORITE = createKey("pointed_ichorite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> POINTED_HOLYSTONE_PATCH = createKey("pointed_holystone_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> POINTED_ICHORITE_PATCH = createKey("pointed_ichorite_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GRASS_BLOCKS = createKey("grass_blocks");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ENCHANTED_GRASS_BLOCKS = createKey("enchanted_grass_blocks");
    public static final ResourceKey<ConfiguredFeature<?, ?>> QUICKSOIL_FLOOR = createKey("quicksoil_floor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_MYCELIUM_FLOOR = createKey("small_mycelium_floor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BIG_MYCELIUM_FLOOR = createKey("big_mycelium_floor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_MOSS_CARPET = createKey("bryalinn_moss_carpet");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_MOSS_COVER = createKey("bryalinn_moss_cover");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_MOSS_FLOWERS = createKey("bryalinn_moss_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_MOSS_VINES = createKey("bryalinn_moss_vines");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_MOSS_FLOOR = createKey("bryalinn_moss_floor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_MOSS_FLOOR_SWAMP = createKey("bryalinn_moss_floor_swamp");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERCLOUD_BRYALINN_MOSS_FLOOR = createKey("undercloud_bryalinn_moss_floor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_MOSS_FLOOR_LOGAN_ROCK = createKey("bryalinn_moss_floor_logan_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHAYELINN_MOSS_CARPET = createKey("shayelinn_moss_carpet");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHAYELINN_MOSS_COVER = createKey("shayelinn_moss_cover");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHAYELINN_MOSS_FLOWERS = createKey("shayelinn_moss_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHAYELINN_MOSS_VINES = createKey("shayelinn_moss_vines");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHAYELINN_MOSS_FLOOR = createKey("shayelinn_moss_floor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERCLOUD_SHAYELINN_MOSS_FLOOR = createKey("undercloud_shayelinn_moss_floor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHAYELINN_MOSS_FLOOR_LOGAN_ROCK = createKey("shayelinn_moss_floor_logan_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBRELINN_MOSS_CARPET = createKey("ambrelinn_moss_carpet");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBRELINN_MOSS_COVER = createKey("ambrelinn_moss_cover");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBRELINN_MOSS_FLOWERS = createKey("ambrelinn_moss_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBRELINN_MOSS_VINES = createKey("ambrelinn_moss_vines");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBRELINN_MOSS_FLOOR = createKey("ambrelinn_moss_floor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERCLOUD_AMBRELINN_MOSS_FLOOR = createKey("undercloud_ambrelinn_moss_floor");

    public static final ResourceKey<ConfiguredFeature<?, ?>> UNSTABLE_HOLYSTONE = createKey("unstable_holystone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNSTABLE_UNDERSHALE = createKey("unstable_undershale");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ALKAHEST_POOL = createKey("alkahest_pool");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_SCATTERGLASS = createKey("ore_scatterglass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ICESTONE = createKey("ore_icestone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ICESTONE_SMALL = createKey("ore_icestone_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_AGIOSITE = createKey("ore_agiosite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_AGIOSITE_SMALL = createKey("ore_agiosite_small");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_HOLYSTONE_QUARTZ = createKey("ore_holystone_quartz");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_AMBROSIUM = createKey("ore_ambrosium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ZANITE = createKey("ore_zanite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ZANITE_MOUNTAIN = createKey("ore_zanite_mountain");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_GLINT = createKey("ore_glint");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ARKENIUM = createKey("ore_arkenium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_GRAVITITE_BURIED = createKey("ore_gravitite_buried");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_GRAVITITE = createKey("ore_gravitite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_CORROBONITE = createKey("ore_corrobonite");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_HESTVEIL_BURIED = createKey("ore_hestveil_buried");


    // Worldgen
    public static final ResourceKey<ConfiguredFeature<?, ?>> COAST_QUICKSOIL = createKey("coast_quicksoil");
    public static final ResourceKey<ConfiguredFeature<?, ?>> COAST_FERROSITE_SAND = createKey("coast_ferrosite_sand");
    public static final ResourceKey<ConfiguredFeature<?, ?>> COAST_ARCTIC_SPIKE = createKey("coast_arctic_spike");

    public static final ResourceKey<ConfiguredFeature<?, ?>> WATER_POND = createKey("water_pond");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WATER_POND_TUNDRA = createKey("water_pond_tundra");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WATER_SPRING = createKey("water_spring");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NOISE_LAKE = createKey("noise_lake");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NOISE_LAKE_ARCTIC = createKey("noise_lake_arctic");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NOISE_LAKE_SWAMP = createKey("noise_lake_swamp");

    public static final ResourceKey<ConfiguredFeature<?, ?>> FERROSITE_PILLAR = createKey("ferrosite_pillar");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FERROSITE_SPIKE = createKey("ferrosite_spike");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FERROSITE_SPIKE_SMALL = createKey("ferrosite_spike_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCTIC_SPIKE = createKey("arctic_spike");

    public static final ResourceKey<ConfiguredFeature<?, ?>> FREEZE_TOP_LAYER_ARCTIC = createKey("freeze_top_layer_arctic");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CRATER = createKey("crater");

    public static final ResourceKey<ConfiguredFeature<?, ?>> HIGHFIELDS_CRYSTAL_ISLAND = createKey("highfields_crystal_island");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGNETIC_CRYSTAL_ISLAND = createKey("magnetic_crystal_island");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ARCTIC_CRYSTAL_ISLAND = createKey("arctic_crystal_island");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CLOUD_SEA = createKey("cloud_sea");


    // Air
    public static final ResourceKey<ConfiguredFeature<?, ?>> COLD_AERCLOUD = createKey("cold_aercloud");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_AERCLOUD = createKey("golden_aercloud");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUE_AERCLOUD = createKey("blue_aercloud");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_AERCLOUD = createKey("green_aercloud");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_AERCLOUD = createKey("purple_aercloud");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_AERCLOUD_SMALL = createKey("purple_aercloud_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> STORM_AERCLOUD = createKey("storm_aercloud");


    // Structure
    public static final ResourceKey<ConfiguredFeature<?, ?>> BRYALINN_MOSS_STRUCTURE = createKey("bryalinn_moss_structure");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHAYELINN_MOSS_STRUCTURE = createKey("shayelinn_moss_structure");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBRELINN_MOSS_STRUCTURE = createKey("ambrelinn_moss_structure");

    public static final ResourceKey<ConfiguredFeature<?, ?>> COLD_AERCLOUD_STRUCTURE = createKey("cold_aercloud_structure");

    public static final ResourceKey<ConfiguredFeature<?, ?>> PILE_RUBBLE = createKey("pile_rubble");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PILE_HOLYSTONE = createKey("pile_holystone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PILE_UNDERSHALE = createKey("pile_undershale");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PILE_AGIOSITE = createKey("pile_agiosite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PILE_AMBROSIUM_ORE = createKey("pile_ambrosium_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PILE_FERROSITE = createKey("pile_ferrosite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PILE_ICESTONE = createKey("pile_icestone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PILE_ARCTIC_PACKED_ICE = createKey("pile_arctic_packed_ice");

    public static final ResourceKey<ConfiguredFeature<?, ?>> PILES_MATERIAL_DEPOSIT = createKey("piles_material_deposit");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PILES_COLD_STORAGE = createKey("piles_cold_storage");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_SHELF_ROTSHROOM = createKey("large_shelf_rotshroom");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_SHELF_ROTSHROOM_UNDERGROUND = createKey("large_shelf_rotshroom_underground");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ROTSHROOM_PATCH = createKey("rotshroom_patch");

    public static final ResourceKey<ConfiguredFeature<?, ?>> COARSE_AETHER_DIRT_DUNGEON = createKey("coarse_aether_dirt_dungeon");

    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERGROWTH_VINE = createKey("undergrowth_vine");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UNDERGROWTH_PATCH = createKey("undergrowth_patch");

    public static final ResourceKey<ConfiguredFeature<?, ?>> INFECTED_GUARDIAN_TREE_ENTRANCE_COVER = createKey("infected_guardian_tree_entrance_cover");
    public static final ResourceKey<ConfiguredFeature<?, ?>> INFECTED_GUARDIAN_TREE_STAIRCASE_COVER = createKey("infected_guardian_tree_staircase_cover");
    public static final ResourceKey<ConfiguredFeature<?, ?>> INFECTED_GUARDIAN_TREE_LOBBY_COVER = createKey("infected_guardian_tree_lobby_cover");
    public static final ResourceKey<ConfiguredFeature<?, ?>> INFECTED_GUARDIAN_TREE_BOSS_ROOM_COVER = createKey("infected_guardian_tree_boss_room_cover");


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        bootstrapSurface(context);
        bootstrapVegetation(context);
        bootstrapTrees(context);
        bootstrapUnderground(context);
        bootstrapWorldgen(context);
        bootstrapAir(context);
        bootstrapStructure(context);
    }

    private static void bootstrapSurface(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<DensityFunction> function = context.lookup(Registries.DENSITY_FUNCTION);

        WeightedList.Builder<BlockState> twigs = new WeightedList.Builder<>();
        for (Direction facing : TwigBlock.FACING.getPossibleValues()) {
            for (int amount : TwigBlock.AMOUNT.getPossibleValues()) {
                twigs.add(AetherIIBlocks.SKYROOT_TWIG.get().defaultBlockState().setValue(TwigBlock.FACING, facing).setValue(TwigBlock.AMOUNT, amount), amount);
            }
        }

        WeightedList.Builder<BlockState> rocks = new WeightedList.Builder<>();
        for (Direction facing : RockBlock.FACING.getPossibleValues()) {
            for (int amount : RockBlock.AMOUNT.getPossibleValues()) {
                rocks.add(AetherIIBlocks.HOLYSTONE_ROCK.get().defaultBlockState().setValue(RockBlock.FACING, facing).setValue(RockBlock.AMOUNT, amount), amount);
            }
        }

        register(context, SKYROOT_TWIGS, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(twigs)));
        register(context, HOLYSTONE_ROCKS, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(rocks)));
        register(context, MOSSY_HOLYSTONE_BOULDER, AetherIIFeatures.BOULDER.get(), new BoulderConfiguration(
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(AetherIIBlocks.MOSSY_HOLYSTONE.get().defaultBlockState(), 4)
                        .add(AetherIIBlocks.HOLYSTONE.get().defaultBlockState(), 1)
                        .build()),
                UniformFloat.of(0.5F, 1.5F),
                Optional.of(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.HOLYSTONE_ROCKS_BOULDER)),
                0.5F));
        register(context, UNDERWATER_MOSSY_HOLYSTONE_BOULDER, AetherIIFeatures.BOULDER.get(), new BoulderConfiguration(
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(AetherIIBlocks.MOSSY_HOLYSTONE.get().defaultBlockState(), 2)
                        .add(AetherIIBlocks.HOLYSTONE.get().defaultBlockState(), 1)
                        .build()),
                UniformFloat.of(0.5F, 1.75F),
                Optional.of(PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(
                        List.of(new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_COVER_UNDERWATER_PATCH), 0.35F)),
                        placedFeatures.getOrThrow(HolyIslesPlacedFeatures.HOLYSTONE_ROCKS_UNDERWATER)
                ), CountPlacement.of(UniformInt.of(1, 3)), BlockPredicateFilter.forPredicate(BlockPredicate.replaceable()))),
                1.0F));
        register(context, ICESTONE_BOULDER, AetherIIFeatures.BOULDER.get(), new BoulderConfiguration(
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(AetherIIBlocks.ICESTONE.get().defaultBlockState(), 1)
                        .add(AetherIIBlocks.HOLYSTONE.get().defaultBlockState(), 3)
                        .build()),
                UniformFloat.of(0.5F, 1.5F),
                Optional.of(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.HOLYSTONE_ROCKS_BOULDER)),
                0.0F));
        register(context, UNDERWATER_ARCTIC_HOLYSTONE_BOULDER, AetherIIFeatures.BOULDER.get(), new BoulderConfiguration(
                BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get()),
                UniformFloat.of(0.5F, 1.75F),
                Optional.of(PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(
                        List.of(new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_COVER_UNDERWATER_PATCH), 0.35F)),
                        placedFeatures.getOrThrow(HolyIslesPlacedFeatures.HOLYSTONE_ROCKS_UNDERWATER)
                ), CountPlacement.of(UniformInt.of(1, 3)), BlockPredicateFilter.forPredicate(BlockPredicate.replaceable()))),
                1.0F));
        register(context, HOLYSTONE_LOGAN_ROCK, AetherIIFeatures.LOGAN_ROCK.get(), new LoganRockConfiguration(
                PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.HOLYSTONE_ROCKS)),
                PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.BRYALINN_MOSS_FLOOR_LOGAN_ROCK)),
                new DensityFunctionProvider(List.of(new DensityTest(AetherIIBlocks.HOLYSTONE.get().defaultBlockState(), 0.0, 1.0), new DensityTest(AetherIIBlocks.MOSSY_HOLYSTONE.get().defaultBlockState(), -1.0, 0.0)), AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRATA_MOSSY_HOLYSTONE)),
                UniformInt.of(6, 16),
                AetherIITags.Blocks.SUPPORTS_BOULDER,
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.ENVIRONMENTAL_HOLYSTONE_FORMATION),
                0.15F,
                0.15F
        ));
        register(context, ICESTONE_LOGAN_ROCK, AetherIIFeatures.LOGAN_ROCK.get(), new LoganRockConfiguration(
                PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.HOLYSTONE_ROCKS)),
                PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.SHAYELINN_MOSS_FLOOR_LOGAN_ROCK)),
                new DensityFunctionProvider(List.of(new DensityTest(AetherIIBlocks.ICESTONE.get().defaultBlockState(), -1.0, 0), new DensityTest(AetherIIBlocks.HOLYSTONE.get().defaultBlockState(), 0, 1.0)), AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRATA_ARCTIC_PACKED_ICE)),
                UniformInt.of(6, 16),
                AetherIITags.Blocks.SUPPORTS_BOULDER,
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.ENVIRONMENTAL_HOLYSTONE_FORMATION),
                0.15F,
                0.15F
        ));
        register(context, MOA_NEST, AetherIIFeatures.MOA_NEST.get(), new MoaNestConfiguration(BlockStateProvider.simple(AetherIIBlocks.WOVEN_SKYROOT_STICKS.get()), UniformInt.of(1, 2), true));
        register(context, ANIMAL_DEN, AetherIIFeatures.ANIMAL_DEN.get(), new NoneFeatureConfiguration());
    }

    private static void bootstrapVegetation(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        WeightedList.Builder<BlockState> pluracian = new WeightedList.Builder<>();
        for (Direction facing : FacingCountFlowerBlock.FACING.getPossibleValues()) {
            pluracian.add(AetherIIBlocks.PLURACIAN.get().defaultBlockState().setValue(FacingCountFlowerBlock.FACING, facing), 1);
        }
        WeightedList.Builder<BlockState> goldshoot = new WeightedList.Builder<>();
        for (Direction facing : FacingCountFlowerBlock.FACING.getPossibleValues()) {
            for (int amount : FacingCountFlowerBlock.AMOUNT.getPossibleValues()) {
                goldshoot.add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState().setValue(FacingCountFlowerBlock.AMOUNT, amount).setValue(FacingCountFlowerBlock.FACING, facing), amount);
            }
        }
        WeightedList.Builder<BlockState> holpupea = new WeightedList.Builder<>();
        for (Direction facing : MossFlowersBlock.FACING.getPossibleValues()) {
            for (int amount : MossFlowersBlock.AMOUNT.getPossibleValues()) {
                holpupea.add(AetherIIBlocks.HOLPUPEA.get().defaultBlockState().setValue(MossFlowersBlock.AMOUNT, amount).setValue(MossFlowersBlock.FACING, facing), amount);
            }
        }

        WeightedList.Builder<BlockState> bryallinMossFlowers = WeightedList.builder();
        for (int i = 1; i <= 4; i++) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                bryallinMossFlowers.add(AetherIIBlocks.BRYALINN_MOSS_FLOWERS.get().defaultBlockState().setValue(MossFlowersBlock.AMOUNT, i).setValue(MossFlowersBlock.FACING, direction), 1);
            }
        }

        register(context, GRASS_FIELD, AetherIIFeatures.AETHER_BLOCK.get(), (
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(0, 1.0),
                                0.02F,
                                List.of(
                                        AetherIIBlocks.TALL_AETHER_GRASS.get().defaultBlockState(),
                                        AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(),
                                        AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(),
                                        AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(),
                                        AetherIIBlocks.TALL_AETHER_GRASS.get().defaultBlockState()
                                )
                        )
                )
        ));
        register(context, SMALL_GRASS, AetherIIFeatures.AETHER_BLOCK.get(), (
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>()
                                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 2)
                                .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 1)
                                .build())
                )
        ));
        register(context, MEDIUM_GRASS, AetherIIFeatures.AETHER_BLOCK.get(), (
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>()
                                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 2)
                                .add(AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(), 3)
                                .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 1)
                                .build())
                )
        ));
        register(context, LARGE_GRASS, AetherIIFeatures.AETHER_BLOCK.get(), (
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>()
                                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 2)
                                .add(AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(), 3)
                                .add(AetherIIBlocks.TALL_AETHER_GRASS.get().defaultBlockState(), 4)
                                .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 1)
                                .build())
                )
        ));
        register(context, IRRADIATED_GRASS, AetherIIFeatures.AETHER_BLOCK.get(), (
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>()
                                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 1)
                                .add(AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(), 2)
                                .add(AetherIIBlocks.TALL_AETHER_GRASS.get().defaultBlockState(), 1)
                                .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 1)
                                .add(AetherIIBlocks.SHIELD_FERN.get().defaultBlockState(), 2)
                                .add(AetherIIBlocks.BLADE_POA.get().defaultBlockState(), 2)
                                .build())
                )
        ));
        register(context, MYCELIAL_SPROUTS, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.MYCELIAL_SPROUTS.get().defaultBlockState())));
        register(context, AETHER_FERN, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.AETHER_FERN.get().defaultBlockState())));
        register(context, VALKYRIE_SPROUT, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.VALKYRIE_SPROUT.get().defaultBlockState().setValue(ValkyrieSproutBlock.AGE, 2))));
        register(context, AETHER_BUSH, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.AETHER_BUSH.get().defaultBlockState())));
        register(context, BLUEBERRY_BUSH, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.BLUEBERRY_BUSH.get().defaultBlockState())));
        register(context, ORANGE_TREE, AetherIIFeatures.ORANGE_TREE.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.ORANGE_TREE.get().defaultBlockState().setValue(OrangeTreeBlock.AGE, 4))));
        register(context, PHYGTAIL, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.PHYGTAIL.get().defaultBlockState())));
        register(context, CYAN_REEDS, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.CYAN_REEDS.get().defaultBlockState())));
        register(context, PINK_BELLS, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.PINK_BELLS.get().defaultBlockState())));
        register(context, BRETTL_PLANT, AetherIIFeatures.BRETTL_PLANT.get());

        register(context, AETHER_BUSH_PATCH, AetherIIFeatures.MERGED.get(), new MergedConfiguration(List.of(
                placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BUSH_FERNS_PATCH),
                placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AETHER_BUSH_PATCH)
        )));
        register(context, AETHER_BUSH_HEDGE, AetherIIFeatures.HEDGE.get(), new HedgeConfiguration(BlockStateProvider.simple(AetherIIBlocks.AETHER_BUSH.get().defaultBlockState()), UniformInt.of(5, 8)));
        register(context, SKYROOT_BUSH, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get()),
                new StraightTrunkPlacer(1, 0, 0),
                BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LEAVES.get()),
                new AetherBushFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0), 1),
                new TwoLayersFeatureSize(0, 0, 0))
                .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get())).build());
        register(context, WISPTOP_BUSH, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get()),
                new StraightTrunkPlacer(1, 0, 0),
                BlockStateProvider.simple(AetherIIBlocks.WISPTOP_LEAVES.get()),
                new AetherBushFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0), 1),
                new TwoLayersFeatureSize(0, 0, 0))
                .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get())).build());
        register(context, GREATROOT_BUSH, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get()),
                new StraightTrunkPlacer(1, 0, 0),
                BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LEAVES.get()),
                new AetherBushFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0), 1),
                new TwoLayersFeatureSize(0, 0, 0))
                .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get())).build());
        register(context, GREATBOA_BUSH, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get()),
                new StraightTrunkPlacer(1, 0, 0),
                BlockStateProvider.simple(AetherIIBlocks.GREATBOA_LEAVES.get()),
                new AetherBushFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0), 1),
                new TwoLayersFeatureSize(0, 0, 0))
                .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get())).build());
        register(context, BLUEBERRY_BUSH_PATCH, AetherIIFeatures.MERGED.get(), new MergedConfiguration(List.of(
                placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BUSH_FERNS_PATCH),
                placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BLUEBERRY_BUSH_PATCH)
        )));

        register(context, HOLY_ISLES_FLOWER_PATCH, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(AetherIIBlocks.AECHOR_CUTTING.get().defaultBlockState(), 2)
                        .add(AetherIIBlocks.CARRION_CUTTING.get().defaultBlockState(), 1)
                        .build()
                ))
        );
        register(context, FLOURISHING_FIELD_FLOWER_PATCH, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                5432L,
                                new NormalNoise.NoiseParameters(-4, 1.0),
                                0.75F,
                                List.of(
                                        AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), //Blocks.DANDELION.defaultBlockState()  //todo concept art 2:2
                                        AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), //Blocks.DANDELION.defaultBlockState()  //todo concept art 2:2
                                        AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), //Blocks.DANDELION.defaultBlockState()  //todo concept art 2:2
                                        AetherIIBlocks.HESPEROSE.get().defaultBlockState(),
                                        AetherIIBlocks.HESPEROSE.get().defaultBlockState(),
                                        AetherIIBlocks.HESPEROSE.get().defaultBlockState(),
                                        AetherIIBlocks.BURSTBLOSSOM.get().defaultBlockState(),
                                        AetherIIBlocks.PINK_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.TARABLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.TARABLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.TARABLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.TARABLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.TARABLOOM.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, VERDANT_WOODS_WARM_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-3, 0.5, -3),
                                0.75F,
                                List.of(
                                        AetherIIBlocks.PINK_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(),
                                        AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), //Blocks.POPPY.defaultBlockState(), //todo concept art 1:4
                                        AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), //Blocks.RED_TULIP.defaultBlockState(), //todo concept art 1:5
                                        AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), //Blocks.ORANGE_TULIP.defaultBlockState(), //todo concept art 2:3
                                        AetherIIBlocks.GOLDSHOOT.get().defaultBlockState() //Blocks.DANDELION.defaultBlockState() //todo concept art 2:2
                                )
                        )
                )
        );
        register(context, VERDANT_WOODS_COOL_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-2, -0.5, 3.5),
                                0.75F,
                                List.of(
                                        AetherIIBlocks.BURSTBLOSSOM.get().defaultBlockState(),
                                        AetherIIBlocks.HESPEROSE.get().defaultBlockState(),
                                        AetherIIBlocks.TARABLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.PINK_SWINGTIP.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, VERDANT_WOODS_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(VERDANT_WOODS_WARM_FLOWERS)), 0.3F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PHYGTAIL)), 0.15F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(VERDANT_WOODS_COOL_FLOWERS)))
        );
        register(context, SHROUDED_FOREST_FLOWER_PATCH, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new DualNoiseProvider(
                                new InclusiveRange<>(1, 2),
                                new NormalNoise.NoiseParameters(-3, 2.0, 0.5, 1.0),
                                0.75F,
                                2345L,
                                new NormalNoise.NoiseParameters(-2, 2.0, 1.0),
                                0.5F,
                                List.of(
                                        AetherIIBlocks.PINK_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.TARABLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.BURSTBLOSSOM.get().defaultBlockState(),
                                        AetherIIBlocks.HESPEROSE.get().defaultBlockState()

                                )
                        )
                )
        );
        register(context, SHIMMERING_BASIN_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-3, 1.0, 2.0),
                                1.0F,
                                List.of(
                                        AetherIIBlocks.HESPEROSE.get().defaultBlockState(),
                                        AetherIIBlocks.BURSTBLOSSOM.get().defaultBlockState(),
                                        AetherIIBlocks.PINK_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.TARABLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(),
                                        AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), //Blocks.POPPY.defaultBlockState(), //todo concept art 1:4
                                        AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), //Blocks.RED_TULIP.defaultBlockState(), //todo concept art 1:5
                                        AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), //Blocks.ORANGE_TULIP.defaultBlockState(), //todo concept art 2:3
                                        AetherIIBlocks.GOLDSHOOT.get().defaultBlockState() //Blocks.DANDELION.defaultBlockState() //todo concept art 2:2
                                )
                        )
                )
        );
        register(context, SHIMMERING_BASIN_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PHYGTAIL)), 0.15F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHIMMERING_BASIN_FLOWERS)))
        );
        register(context, MAGNETIC_PLURACIAN, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(pluracian)));
        register(context, MAGNETIC_GOLDSHOOT, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(goldshoot)));
        register(context, MAGNETIC_SCAR_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                5432L,
                                new NormalNoise.NoiseParameters(-4, 1.0),
                                0.75F,
                                List.of(
                                        AetherIIBlocks.LILICHIME.get().defaultBlockState(),
                                        AetherIIBlocks.LILICHIME.get().defaultBlockState(),
                                        AetherIIBlocks.LILICHIME.get().defaultBlockState(),
                                        AetherIIBlocks.MINT_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.MINT_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.QUICKSHOOT.get().defaultBlockState(),
                                        AetherIIBlocks.QUICKSHOOT.get().defaultBlockState(),
                                        AetherIIBlocks.POASPROUT.get().defaultBlockState(),
                                        AetherIIBlocks.POASPROUT.get().defaultBlockState(),
                                        AetherIIBlocks.POASPROUT.get().defaultBlockState(),
                                        AetherIIBlocks.POASPROUT.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, MAGNETIC_SCAR_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MAGNETIC_PLURACIAN)), 0.05F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MAGNETIC_GOLDSHOOT)), 0.075F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MAGNETIC_SCAR_FLOWERS)))
        );
        register(context, TURQUOISE_FOREST_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-2, 0.5, -3),
                                0.75F,
                                List.of(
                                        AetherIIBlocks.POASPROUT.get().defaultBlockState(),
                                        AetherIIBlocks.LILICHIME.get().defaultBlockState(),
                                        AetherIIBlocks.QUICKSHOOT.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, TURQUOISE_FOREST_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MAGNETIC_GOLDSHOOT)), 0.2F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MAGNETIC_PLURACIAN)), 0.175F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TURQUOISE_FOREST_FLOWERS)))
        );
        register(context, GLISTENING_SWAMP_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-3, 1.0, 2.0),
                                1.0F,
                                List.of(
                                        AetherIIBlocks.PURPLE_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.LILICHIME.get().defaultBlockState(),
                                        AetherIIBlocks.MINT_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.QUICKSHOOT.get().defaultBlockState(),
                                        AetherIIBlocks.POASPROUT.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, GLISTENING_SWAMP_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MAGNETIC_PLURACIAN)), 0.25F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GLISTENING_SWAMP_FLOWERS)))
        );
        register(context, VIOLET_HIGHWOODS_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new DualNoiseProvider(
                                new InclusiveRange<>(1, 2),
                                new NormalNoise.NoiseParameters(-3, 2.0, 0.5, 1.0),
                                0.75F,
                                2345L,
                                new NormalNoise.NoiseParameters(-2, 2.0, 1.0),
                                0.5F,
                                List.of(
                                        AetherIIBlocks.PURPLE_SWINGTIP.get().defaultBlockState(),
                                        AetherIIBlocks.LILICHIME.get().defaultBlockState(),
                                        AetherIIBlocks.POASPROUT.get().defaultBlockState()

                                )
                        )
                )
        );
        register(context, VIOLET_HIGHWOODS_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MAGNETIC_PLURACIAN)), 0.2F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(CYAN_REEDS)), 0.05F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(VIOLET_HIGHWOODS_FLOWERS)))
        );
        register(context, ARCTIC_SATIVAL_SHOOT, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(SimpleStateProvider.simple(AetherIIBlocks.SATIVAL_SHOOT.get())));
        register(context, ARCTIC_HOLPUPEA, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(holpupea)));
        register(context, ARCTIC_SPIKESPRING, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(SimpleStateProvider.simple(AetherIIBlocks.SPIKESPRING.get())));
        register(context, FRIGID_SIERRA_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ARCTIC_SATIVAL_SHOOT)), 0.35F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ARCTIC_HOLPUPEA)))
        );
        register(context, ENDURING_WOODLAND_DARK_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-4, -0.5, 3.5),
                                0.875F,
                                List.of(
                                        AetherIIBlocks.SATIVAL_SHOOT.get().defaultBlockState(),
                                        AetherIIBlocks.NEVERBLOOM.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, ENDURING_WOODLAND_LIGHT_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-5, 0.5, -3),
                                0.875F,
                                List.of(
                                        AetherIIBlocks.NEST_EGG.get().defaultBlockState(),
                                        AetherIIBlocks.PIROUETTE.get().defaultBlockState(),
                                        AetherIIBlocks.PINK_BLOSSOM.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, ENDURING_WOODLAND_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ARCTIC_HOLPUPEA)), 0.025F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PINK_BELLS)), 0.125F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ENDURING_WOODLAND_DARK_FLOWERS)), 0.3F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ENDURING_WOODLAND_LIGHT_FLOWERS)))
        );
        register(context, FROZEN_LAKES_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-3, 1.0, 2.0),
                                1.0F,
                                List.of(
                                        AetherIIBlocks.SATIVAL_SHOOT.get().defaultBlockState(),
                                        AetherIIBlocks.NEVERBLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.PIROUETTE.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, FROZEN_LAKES_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ARCTIC_HOLPUPEA)), 0.3F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PINK_BELLS)), 0.15F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FROZEN_LAKES_FLOWERS)))
        );
        register(context, SHEER_TUNDRA_FLOWERS, AetherIIFeatures.AETHER_BLOCK.get(),
                new SimpleBlockConfiguration(
                        new NoiseProvider(
                                5432L,
                                new NormalNoise.NoiseParameters(-4, 1.0),
                                0.75F,
                                List.of(
                                        AetherIIBlocks.PIROUETTE.get().defaultBlockState(),
                                        AetherIIBlocks.PIROUETTE.get().defaultBlockState(),
                                        AetherIIBlocks.SATIVAL_SHOOT.get().defaultBlockState(),
                                        AetherIIBlocks.NEVERBLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.NEVERBLOOM.get().defaultBlockState(),
                                        AetherIIBlocks.NEVERBLOOM.get().defaultBlockState()
                                )
                        )
                )
        );
        register(context, SHEER_TUNDRA_FLOWER_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ARCTIC_HOLPUPEA)), 0.4F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHEER_TUNDRA_FLOWERS)))
        );
        register(context, MAGNETIC_SHROOM_PATCH, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.MAGNETIC_SHROOM.get().defaultBlockState())));
        register(context, BRYALINN_FLOWER_PATCH, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(bryallinMossFlowers)));
        register(context, FERROSITE_PILLAR_BLOCK_PATCH, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 12)
                .add(AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(), 12)
                .add(AetherIIBlocks.TALL_AETHER_GRASS.get().defaultBlockState(), 12)
                .add(AetherIIBlocks.POASPROUT.get().defaultBlockState(), 4)
                .add(AetherIIBlocks.LILICHIME.get().defaultBlockState(), 4)
                .add(AetherIIBlocks.PLURACIAN.get().defaultBlockState(), 4)
                .add(AetherIIBlocks.AETHER_BUSH.get().defaultBlockState(), 3)
                .add(AetherIIBlocks.BLUEBERRY_BUSH.get().defaultBlockState(), 3)))
        );
        register(context, FERROSITE_PILLAR_VEGETATION_PATCH, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPTOP), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.0065F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SPARSE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.003F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYBIRCH), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYBIRCH_SAPLING.get())), 0.0085F)
                ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FERROSITE_PILLAR_BLOCK_PATCH)))
        );
        register(context, HIGHFIELDS_CRYSTAL_ISLAND_FLOWER_PATCH, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 10)
                .add(AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(), 10)
                .add(AetherIIBlocks.HESPEROSE.get().defaultBlockState(), 3)
                .add(AetherIIBlocks.TARABLOOM.get().defaultBlockState(), 3)
                .add(AetherIIBlocks.PINK_SWINGTIP.get().defaultBlockState(), 3)
                .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 3)
                .add(AetherIIBlocks.BLUEBERRY_BUSH.get().defaultBlockState(), 2)
        )));
        register(context, MAGNETIC_CRYSTAL_ISLAND_FLOWER_PATCH, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 10)
                .add(AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(), 10)
                .add(AetherIIBlocks.POASPROUT.get().defaultBlockState(), 2)
                .add(AetherIIBlocks.LILICHIME.get().defaultBlockState(), 2)
                .add(AetherIIBlocks.PLURACIAN.get().defaultBlockState(), 2)
                .add(AetherIIBlocks.BLUEBERRY_BUSH.get().defaultBlockState(), 2)
        )));
        register(context, ARCTIC_CRYSTAL_ISLAND_FLOWER_PATCH, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 20)
                .add(AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(), 20)
                .add(AetherIIBlocks.SATIVAL_SHOOT.get().defaultBlockState(), 8)
                .add(AetherIIBlocks.BLUEBERRY_BUSH.get().defaultBlockState(), 4)
                .addAll(holpupea.build())
        )));

        register(context, SHORT_ARILUM, AetherIIFeatures.ARILUM.get(), new ArilumConfiguration(SimpleStateProvider.simple(AetherIIBlocks.ARILUM.get()), SimpleStateProvider.simple(AetherIIBlocks.ARILUM_PLANT.get()), UniformInt.of(0, 2), ConstantInt.of(0)));
        register(context, ARILUM, AetherIIFeatures.ARILUM.get(), new ArilumConfiguration(SimpleStateProvider.simple(AetherIIBlocks.ARILUM.get()), SimpleStateProvider.simple(AetherIIBlocks.ARILUM_PLANT.get()), UniformInt.of(1, 8), ConstantInt.of(0)));
        register(context, BLOOMING_ARILUM, AetherIIFeatures.ARILUM.get(), new ArilumConfiguration(SimpleStateProvider.simple(AetherIIBlocks.BLOOMING_ARILUM.get()), SimpleStateProvider.simple(AetherIIBlocks.BLOOMING_ARILUM_PLANT.get()), UniformInt.of(1, 3), UniformInt.of(4, 6)));
        register(context, MIXED_ARILUM, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(BLOOMING_ARILUM)), 0.6F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHORT_ARILUM)), 0.15F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ARILUM))));
        register(context, POND_ARILUM, AetherIIFeatures.ARILUM.get(), new ArilumConfiguration(SimpleStateProvider.simple(AetherIIBlocks.ARILUM.get()), SimpleStateProvider.simple(AetherIIBlocks.ARILUM_PLANT.get()), UniformInt.of(0, 3), ConstantInt.of(0)));

        register(context, TREE_MOSS_COVER, AetherIIFeatures.TREE_MOSS_COVER.get());

        register(context, AETHER_GRASS_BONEMEAL, AetherIIFeatures.AETHER_BLOCK.get(), new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(AetherIIBlocks.SHORT_AETHER_GRASS.get().defaultBlockState(), 1)
                .add(AetherIIBlocks.MEDIUM_AETHER_GRASS.get().defaultBlockState(), 1)
                .add(AetherIIBlocks.TALL_AETHER_GRASS.get().defaultBlockState(), 1)
        )));
        register(context, ARILUM_BONEMEAL, AetherIIFeatures.ARILUM.get(), new ArilumConfiguration(SimpleStateProvider.simple(AetherIIBlocks.ARILUM.get()), SimpleStateProvider.simple(AetherIIBlocks.ARILUM_PLANT.get()), UniformInt.of(1, 7), ConstantInt.of(0)));
        register(context, BLOOMING_ARILUM_BONEMEAL, AetherIIFeatures.ARILUM.get(), new ArilumConfiguration(SimpleStateProvider.simple(AetherIIBlocks.BLOOMING_ARILUM.get()), SimpleStateProvider.simple(AetherIIBlocks.BLOOMING_ARILUM_PLANT.get()), UniformInt.of(1, 3), UniformInt.of(4, 6)));
        register(context, ARILUM_RANDOM_BONEMEAL, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ARILUM_BONEMEAL)), 0.5F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(BLOOMING_ARILUM_BONEMEAL))));
    }

    private static void bootstrapTrees(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        WeightedList.Builder<BlockState> twigs = new WeightedList.Builder<>();
        for (Direction facing : TwigBlock.FACING.getPossibleValues()) {
            for (int amount : TwigBlock.AMOUNT.getPossibleValues()) {
                twigs.add(AetherIIBlocks.SKYROOT_TWIG.get().defaultBlockState().setValue(TwigBlock.FACING, facing).setValue(TwigBlock.AMOUNT, amount), amount);
            }
        }

        WeightedList.Builder<BlockState> bryallinMossFlowers = WeightedList.builder();
        for (int i = 1; i <= 4; i++) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                bryallinMossFlowers.add(AetherIIBlocks.BRYALINN_MOSS_FLOWERS.get().defaultBlockState().setValue(MossFlowersBlock.AMOUNT, i).setValue(MossFlowersBlock.FACING, direction), 1);
            }
        }

        WeightedList.Builder<BlockState> tarahespFlowers = WeightedList.builder();
        for (int i = 1; i <= 4; i++) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                tarahespFlowers.add(AetherIIBlocks.TARAHESP_FLOWERS.get().defaultBlockState().setValue(MossFlowersBlock.AMOUNT, i).setValue(MossFlowersBlock.FACING, direction), 1);
            }
        }

        WeightedList.Builder<BlockState> skyrootLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.SKYROOT_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> skyplaneLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.SKYPLANE_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> skybirchLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.SKYBIRCH_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> skypineLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.SKYPINE_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> wisprootLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.WISPROOT_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> wisptopLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.WISPTOP_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> greatrootLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.GREATROOT_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> greatoakLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.GREATOAK_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> greatboaLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.GREATBOA_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> amberootLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.AMBEROOT_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> crystalrootLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.CRYSTALROOT_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> irradiatedFlatLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.IRRADIATED_FLAT_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> irradiatedSpikedLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.IRRADIATED_SPIKED_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);
        WeightedList.Builder<BlockState> irradiatedNeedleLeafLitter = AetherIIConfiguredFeatures.segmentedBlockPatchBuilder(AetherIIBlocks.IRRADIATED_NEEDLE_LEAF_LITTER.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING);

        register(context, AMBEROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(5, 4, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new AmberootFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.5F, 0.33F, 0.4F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter)))))
                        ).build());
        register(context, LARGE_AMBEROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(8, 5, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new LargeAmberootFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(3)))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.75F, 0.5F, 0.7F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter))))
                        )).build());
        register(context, SINGULAR_AMBEROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(6, 4, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new SingularAmberootFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.2F, 0.1F, 0.15F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter))))
                        )).build());

        register(context, AMBEROOT_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(5, 4, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new AmberootFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.5F, 0.33F, 0.4F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter)))),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4)
                        )).build());
        register(context, LARGE_AMBEROOT_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(8, 5, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new LargeAmberootFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(3)))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.75F, 0.5F, 0.7F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter)))),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4)
                        )).build());
        register(context, SINGULAR_AMBEROOT_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(6, 4, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new SingularAmberootFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.2F, 0.1F, 0.15F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter)))),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4)
                        )).build());

        register(context, AMBEROOT_SNOWY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(5, 4, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new AmberootFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new AlterGroundTagDecorator(BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()), AetherIITags.Blocks.GRASS_SNOW_REPLACEABLE),
                                new SnowyLeavesDecorator(),
                                new GroundBlockDecorator(new WeightedStateProvider(twigs), 50),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.5F, 0.33F, 0.4F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter))))
                        )).build());
        register(context, LARGE_AMBEROOT_SNOWY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(8, 5, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new LargeAmberootFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(3)))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new AlterGroundTagDecorator(BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()), AetherIITags.Blocks.GRASS_SNOW_REPLACEABLE),
                                new SnowyLeavesDecorator(),
                                new GroundBlockDecorator(new WeightedStateProvider(twigs), 50),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.75F, 0.5F, 0.7F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter))))
                        )).build());
        register(context, SINGULAR_AMBEROOT_SNOWY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.AMBEROOT_DEPOSIT.get().defaultBlockState(), 3).add(AetherIIBlocks.AMBEROOT_LOG.get().defaultBlockState(), 2).build()),
                        new StraightTrunkPlacer(6, 4, 0), BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_LEAVES.get().defaultBlockState()),
                        new SingularAmberootFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new AlterGroundTagDecorator(BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()), AetherIITags.Blocks.GRASS_SNOW_REPLACEABLE),
                                new SnowyLeavesDecorator(),
                                new GroundBlockDecorator(new WeightedStateProvider(twigs), 50),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.AMBEROOT_TRUNK.get().defaultBlockState()), 0.2F, 0.1F, 0.15F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(amberootLeafLitter))))
                        )).build());

        register(context, TREES_AMBEROOT_FIELDS, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SINGULAR_AMBEROOT_WITH_FERNS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.3F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_AMBEROOT_WITH_FERNS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.2F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(AMBEROOT_WITH_FERNS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get()))));
        register(context, TREES_AMBEROOT_SPARSE, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SINGULAR_AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.3F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.2F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get()))));
        register(context, TREES_AMBEROOT_DENSE, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SINGULAR_AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.3F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.2F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get()))));
        register(context, TREES_AMBEROOT_SNOWY, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SINGULAR_AMBEROOT_SNOWY), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.3F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_AMBEROOT_SNOWY), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.2F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(AMBEROOT_SNOWY), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get()))));

        register(context, CRYSTALROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.CRYSTALROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(15, 0, 0), BlockStateProvider.simple(AetherIIBlocks.CRYSTALROOT_LEAVES.get().defaultBlockState()),
                        new CrystalrootFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new CrystalApplesDecorator(),
                                new CrystalTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.CRYSTALROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.CRYSTALROOT_WOOD.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.CRYSTALROOT_TRUNK.get().defaultBlockState())),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(crystalrootLeafLitter))))
                        )).build());
        register(context, CRYSTALROOT_SAPLING, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.CRYSTALROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(15, 0, 0), BlockStateProvider.simple(AetherIIBlocks.CRYSTALROOT_LEAVES.get().defaultBlockState()),
                        new CrystalrootFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.CRYSTALROOT_TRUNK.get().defaultBlockState()), 0.33F, 0.0F, 0.0F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(crystalrootLeafLitter))))
                        )).build());

        register(context, FALLEN_BRYALINN_SKYROOT_TREE, AetherIIFeatures.FALLEN_TREE.get(), new AetherFallenTreeConfiguration.FallenTreeConfigurationBuilder(
                BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get()),
                ConstantInt.of(1),
                UniformInt.of(4, 7)
        ).logDecorators(ImmutableList.of(
                new PlaceOnGroundDecorator(5, 1, 1, BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get())),
                new MossFallenLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get()), BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_VINES.get()), 0.45F)
        )).stumpDecorators(ImmutableList.of(
                new MossFallenStumpsDecorator(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get()), BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_VINES.get()), 1.0F)
        )).build());
        register(context, FALLEN_SHAYELINN_SKYROOT_TREE, AetherIIFeatures.FALLEN_TREE.get(), new AetherFallenTreeConfiguration.FallenTreeConfigurationBuilder(
                BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get()),
                ConstantInt.of(1),
                UniformInt.of(4, 7)
        ).logDecorators(ImmutableList.of(
                new PlaceOnGroundDecorator(4, 1, 1, BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_CARPET.get())),
                new MossFallenLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_CARPET.get()), BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_VINES.get()), 0.35F)
        )).stumpDecorators(ImmutableList.of(
                new MossFallenStumpsDecorator(BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_CARPET.get()), BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_VINES.get()), 1.0F)
        )).build());
        register(context, FALLEN_WISPROOT_TREE, AetherIIFeatures.FALLEN_TREE.get(), new AetherFallenTreeConfiguration.FallenTreeConfigurationBuilder(
                BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get()),
                UniformInt.of(1, 2),
                UniformInt.of(4, 11)
        ).logDecorators(ImmutableList.of(
                new PlaceOnGroundDecorator(5, 1, 1, BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get())),
                new MossFallenLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get()), BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_VINES.get()), 0.45F)
        )).stumpDecorators(ImmutableList.of(
                new MossFallenStumpsDecorator(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get()), BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_VINES.get()), 1.0F)
        )).build());
        register(context, FALLEN_OVERGROWN_WISPROOT_TREE, AetherIIFeatures.FALLEN_TREE.get(), new AetherFallenTreeConfiguration.FallenTreeConfigurationBuilder(
                BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get()),
                UniformInt.of(1, 3),
                UniformInt.of(4, 11)
        ).logDecorators(ImmutableList.of(
                new PlaceOnGroundDecorator(10, 1, 1, BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get())),
                new AttachedToLogsDecorator(0.1F, BlockStateProvider.simple(AetherIIBlocks.MAGNETIC_SHROOM.get()), List.of(Direction.UP)),
                new AttachedToLogsDecorator(0.5F, BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get()), List.of(Direction.UP)),
                new MossCoverLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_COVER.get()), 1.0F),
                new HorizontalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG_BASE.get().defaultBlockState()), UniformInt.of(1, 3))
        )).stumpDecorators(ImmutableList.of(
                new AttachedToLogsDecorator(1.0F, BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get()), List.of(Direction.UP)),
                new MossCoverLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_COVER.get()), 1.0F),
                new VerticalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), ConstantInt.of(3))
        )).build());

        // Highfields
        register(context, SKYROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(4, 2, 1),
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LEAVES.get().defaultBlockState()),
                        new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyrootLeafLitter))))
                        )).build());
        register(context, SKYROOT_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(4, 2, 1),
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LEAVES.get().defaultBlockState()),
                        new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new GroundFeatureDecorator(configuredFeatures.getOrThrow(MOSSY_HOLYSTONE_BOULDER), 100),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyrootLeafLitter))))
                        )).build());
        register(context, SHORT_SKYROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(4, 2, 0),
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LEAVES.get().defaultBlockState()),
                        new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyrootLeafLitter))))
                        )).build());
        register(context, SHORT_SKYROOT_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(4, 2, 0),
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LEAVES.get().defaultBlockState()),
                        new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new GroundFeatureDecorator(configuredFeatures.getOrThrow(MOSSY_HOLYSTONE_BOULDER), 100),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyrootLeafLitter))))
                        )).build());
        register(context, LARGE_SKYROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(7, 6, 0), BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LEAVES.get().defaultBlockState()),
                        new LargeSkyrootFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(3)))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.25F, 0.5F, 0.35F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(64, 4, 3, new WeightedStateProvider(skyrootLeafLitter))))
                        )).build());
        register(context, LARGE_SKYROOT_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(7, 6, 0), BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LEAVES.get().defaultBlockState()),
                        new LargeSkyrootFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(3)))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new GroundFeatureDecorator(configuredFeatures.getOrThrow(MOSSY_HOLYSTONE_BOULDER), 100),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.25F, 0.5F, 0.35F),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyrootLeafLitter))))
                        )).build());
        register(context, NEST_SKYROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(12, 3, 0), BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LEAVES.get().defaultBlockState()),
                        new NestSkyrootFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.75F, 0.6F, 0.7F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyrootLeafLitter))))
                        )).build());
        register(context, SKYPLANE, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(10, 4, 2), BlockStateProvider.simple(AetherIIBlocks.SKYPLANE_LEAVES.get().defaultBlockState()),
                        new SkyplaneFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 0, OptionalInt.empty()))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.35F, 0.2F, 0.3F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyplaneLeafLitter))))
                        )).build());
        register(context, SKYPLANE_PATCH, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new MultiTreeTrunkPlacer(10, 4, 2, UniformInt.of(3, 6), 10), BlockStateProvider.simple(AetherIIBlocks.SKYPLANE_LEAVES.get().defaultBlockState()),
                        new SkyplaneFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 0, OptionalInt.empty()))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new PlaceOnGroundDecorator(256, 4, 3, new WeightedStateProvider(skyplaneLeafLitter)),
                                new ShroudedCanopyDecorator(
                                        BlockStateProvider.simple(AetherIIBlocks.WOVEN_SKYROOT_STICKS.get().defaultBlockState()),
                                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_WOOD.get().defaultBlockState()),
                                        UniformInt.of(2, 5),
                                        UniformInt.of(4, 7),
                                        UniformInt.of(2, 4),
                                        0.025
                                ))).build());
        register(context, SHORT_SKYPLANE, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(10, 3, 0), BlockStateProvider.simple(AetherIIBlocks.SKYPLANE_LEAVES.get().defaultBlockState()),
                        new SkyplaneFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 0, OptionalInt.empty()))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.2F, 0.15F, 0.15F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyplaneLeafLitter))))
                        )).build());
        register(context, SHORT_SKYPLANE_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(10, 3, 0), BlockStateProvider.simple(AetherIIBlocks.SKYPLANE_LEAVES.get().defaultBlockState()),
                        new SkyplaneFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 0, OptionalInt.empty()))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new GroundFeatureDecorator(configuredFeatures.getOrThrow(MOSSY_HOLYSTONE_BOULDER), 100),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.2F, 0.15F, 0.15F),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skyplaneLeafLitter))))
                        )).build());
        register(context, WISPROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(12, 4, 0), BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LEAVES.get().defaultBlockState()),
                        new WisprootFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(2, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new VerticalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG_BASE.get().defaultBlockState()), UniformInt.of(0, 1)),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(wisprootLeafLitter))))
                        )).build());
        register(context, WISPROOT_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(12, 4, 0), BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LEAVES.get().defaultBlockState()),
                        new WisprootFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(2, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new GroundFeatureDecorator(configuredFeatures.getOrThrow(MOSSY_HOLYSTONE_BOULDER), 100),
                                new VerticalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG_BASE.get().defaultBlockState()), UniformInt.of(0, 1)),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(wisprootLeafLitter))))
                        )).build());
        register(context, GREATOAK, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(17, 2, 1), BlockStateProvider.simple(AetherIIBlocks.GREATOAK_LEAVES.get().defaultBlockState()),
                        new GreatoakFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 1, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(greatoakLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), UniformInt.of(1, 3))
                        )).build());
        register(context, TALL_GREATOAK, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(21, 2, 4), BlockStateProvider.simple(AetherIIBlocks.GREATOAK_LEAVES.get().defaultBlockState()),
                        new GreatoakFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 1, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(greatoakLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), UniformInt.of(2, 5)),
                                new HangingLeavesDecorator(BlockStateProvider.simple(AetherIIBlocks.HANGING_GREATOAK_LEAVES.get()), 0.35F)
                        )).build());
        register(context, TALL_GREATOAK_WITH_LEAF_PILES, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(21, 2, 4), BlockStateProvider.simple(AetherIIBlocks.GREATOAK_LEAVES.get().defaultBlockState()),
                        new GreatoakFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 1, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new PlaceOnGroundDecorator(128, 4, 3, new WeightedStateProvider(greatoakLeafLitter)),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), UniformInt.of(2, 5)),
                                new HangingLeavesDecorator(BlockStateProvider.simple(AetherIIBlocks.HANGING_GREATOAK_LEAVES.get()), 0.35F)
                        )).build());
        register(context, SHORT_GREATOAK, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(13, 2, 0), BlockStateProvider.simple(AetherIIBlocks.GREATOAK_LEAVES.get().defaultBlockState()),
                        new GreatoakFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(greatoakLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), ConstantInt.of(1))
                        )).build());
        register(context, SHORT_GREATOAK_WITH_FERNS, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(13, 2, 0), BlockStateProvider.simple(AetherIIBlocks.GREATOAK_LEAVES.get().defaultBlockState()),
                        new GreatoakFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new GroundFeatureDecorator(configuredFeatures.getOrThrow(MOSSY_HOLYSTONE_BOULDER), 100),
                                new GroundBlockDecorator(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(AetherIIBlocks.AETHER_FERN.get().defaultBlockState(), 10)
                                        .add(AetherIIBlocks.GOLDSHOOT.get().defaultBlockState(), 1) //todo concept art 2:3
                                        .add(AetherIIBlocks.ROUGE_TULIPS.get().defaultBlockState(), 1)
                                        .build()
                                ), 4),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(greatoakLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), ConstantInt.of(1))
                        )).build());

        register(context, TREES_BIOME_FLOURISHING_FIELD, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYROOT_WITH_FERNS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.1F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_SKYROOT_WITH_FERNS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.3F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHORT_SKYPLANE_WITH_FERNS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYPLANE_SAPLING.get())), 0.01F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPROOT_WITH_FERNS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.2F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHORT_GREATOAK_WITH_FERNS), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATOAK_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.005F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_FIELDS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.1F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHORT_SKYROOT_WITH_FERNS), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get()))));
        register(context, TREES_BIOME_VERDANT_WOODS, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_SKYROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.6F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(NEST_SKYROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.015F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FALLEN_BRYALINN_SKYROOT_TREE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.15F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FALLEN_WISPROOT_TREE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.015F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYPLANE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYPLANE_SAPLING.get())), 0.01F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.1F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHORT_GREATOAK), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATOAK_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.005F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_DENSE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.05F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get()))));
        register(context, TREES_BIOME_SHROUDED_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYPLANE_PATCH), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.1F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.025F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(NEST_SKYROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.0015F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FALLEN_BRYALINN_SKYROOT_TREE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.01F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.015F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TALL_GREATOAK), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATOAK_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.02F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TALL_GREATOAK_WITH_LEAF_PILES), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATOAK_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.01F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SPARSE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.01F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYPLANE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYPLANE_SAPLING.get()))));
        register(context, TREES_BIOME_SHIMMERING_BASIN, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.6F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_SKYROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.3F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHORT_SKYPLANE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYPLANE_SAPLING.get())), 0.05F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHORT_GREATOAK), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATOAK_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.025F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SPARSE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.1F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SHORT_SKYROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get()))));

        // Magnetic
        register(context, SKYBIRCH, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(8, 3, 0), BlockStateProvider.simple(AetherIIBlocks.SKYBIRCH_LEAVES.get().defaultBlockState()),
                        new SkybirchFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 0, OptionalInt.empty()))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.25F, 0.1F, 0.2F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skybirchLeafLitter))))
                        )).build());
        register(context, WISPTOP, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(13, 6, 0), BlockStateProvider.simple(AetherIIBlocks.WISPTOP_LEAVES.get().defaultBlockState()),
                        new WisptopFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(2, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new VerticalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG_BASE.get().defaultBlockState()), UniformInt.of(0, 1)),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(wisptopLeafLitter))))
                        )).build());
        register(context, WISPTOP_WITH_LEAF_PILES, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(13, 6, 0), BlockStateProvider.simple(AetherIIBlocks.WISPTOP_LEAVES.get().defaultBlockState()),
                        new WisptopFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(2, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get())).decorators(List.of(
                                new VerticalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG_BASE.get().defaultBlockState()), UniformInt.of(0, 2)),
                                new PlaceOnGroundDecorator(128, 4, 3, new WeightedStateProvider(wisptopLeafLitter)),
                                new WisptopSandDecorator(BlockStateProvider.simple(AetherIIBlocks.FERROSITE_SAND.get()), 0.15F),
                                new MossCoverLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_COVER.get().defaultBlockState()), 1.0F)
                        )).build());
        register(context, WISPTOP_WITH_FERROSITE_SAND, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(13, 6, 0), BlockStateProvider.simple(AetherIIBlocks.WISPTOP_LEAVES.get().defaultBlockState()),
                        new WisptopFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(2, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get())).decorators(List.of(
                                new VerticalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG_BASE.get().defaultBlockState()), UniformInt.of(0, 2)),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(wisptopLeafLitter)))),
                                new WisptopSandDecorator(BlockStateProvider.simple(AetherIIBlocks.FERROSITE_SAND.get()), 0.15F),
                                new MossCoverLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_COVER.get().defaultBlockState()), 1.0F)
                        )).build());
        register(context, GREATROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(7, 2, 3), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LEAVES.get().defaultBlockState()),
                        new GreatrootFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(greatrootLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), UniformInt.of(1, 2))
                        )).build());
        register(context, SWAMP_GREATROOT, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(7, 1, 1), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LEAVES.get().defaultBlockState()),
                        new GreatrootFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.BRYALINN, SimpleStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(bryallinMossFlowers))),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(greatrootLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), ConstantInt.of(1))
                        )).belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get().defaultBlockState())).build());

        register(context, SMALL_MAGNETIC_SHROOM, AetherIIFeatures.SMALL_MAGNETIC_SHROOM.get(), new BigMagneticShroomConfiguration(
                new NoiseThresholdProvider(
                        2345L,
                        new NormalNoise.NoiseParameters(0, 1.0),
                        1.0F,
                        -0.15F,
                        1.0F,
                        AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState(),
                        List.of(AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()),
                        List.of(AetherIIBlocks.SPOTTED_MAGNETIC_SHROOM_BLOCK.get().defaultBlockState())),
                new NoiseThresholdProvider(
                        2345L,
                        new NormalNoise.NoiseParameters(0, 1.0),
                        1.0F,
                        -0.15F,
                        1.0F,
                        AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()
                                .setValue(HugeMushroomBlock.DOWN, false),
                        List.of(AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()
                                .setValue(HugeMushroomBlock.DOWN, false)),
                        List.of(AetherIIBlocks.SPOTTED_MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()
                                .setValue(HugeMushroomBlock.DOWN, false))),
                BlockStateProvider.simple(AetherIIBlocks.MAGNETIC_SHROOM_STEM.get()),
                Optional.empty(),
                new TwoLayersFeatureSize(1, 0, 1),
                false
        ));
        register(context, MEDIUM_MAGNETIC_SHROOM, AetherIIFeatures.HUGE_MAGNETIC_SHROOM.get(), new BigMagneticShroomConfiguration(
                new NoiseThresholdProvider(
                        2345L,
                        new NormalNoise.NoiseParameters(0, 1.0),
                        1.0F,
                        -0.15F,
                        1.0F,
                        AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState(),
                        List.of(AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()),
                        List.of(AetherIIBlocks.SPOTTED_MAGNETIC_SHROOM_BLOCK.get().defaultBlockState())),
                BlockStateProvider.simple(AetherIIBlocks.SPOTTED_MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()
                        .setValue(HugeMushroomBlock.NORTH, false)
                        .setValue(HugeMushroomBlock.EAST, false)
                        .setValue(HugeMushroomBlock.SOUTH, false)
                        .setValue(HugeMushroomBlock.WEST, false)
                        .setValue(HugeMushroomBlock.UP, false)
                        .setValue(HugeMushroomBlock.DOWN, false)),
                BlockStateProvider.simple(AetherIIBlocks.MAGNETIC_SHROOM_STEM.get()),
                Optional.empty(),
                new TwoLayersFeatureSize(1, 0, 1),
                false
        ));
        register(context, HUGE_MAGNETIC_SHROOM, AetherIIFeatures.HUGE_MAGNETIC_SHROOM.get(), new BigMagneticShroomConfiguration(
                new NoiseThresholdProvider(
                        2345L,
                        new NormalNoise.NoiseParameters(0, 1.0),
                        1.0F,
                        -0.15F,
                        1.0F,
                        AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState(),
                        List.of(AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()),
                        List.of(AetherIIBlocks.SPOTTED_MAGNETIC_SHROOM_BLOCK.get().defaultBlockState())),
                BlockStateProvider.simple(AetherIIBlocks.SPOTTED_MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()
                        .setValue(HugeMushroomBlock.NORTH, false)
                        .setValue(HugeMushroomBlock.EAST, false)
                        .setValue(HugeMushroomBlock.SOUTH, false)
                        .setValue(HugeMushroomBlock.WEST, false)
                        .setValue(HugeMushroomBlock.UP, false)
                        .setValue(HugeMushroomBlock.DOWN, false)),
                BlockStateProvider.simple(AetherIIBlocks.MAGNETIC_SHROOM_STEM.get()),
                Optional.empty(),
                new TwoLayersFeatureSize(1, 0, 1),
                true
        ));

        register(context, TREES_BIOME_MAGNETIC_SCAR, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPTOP), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.35F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATROOT), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATROOT_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.01F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SPARSE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.025F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYBIRCH), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYBIRCH_SAPLING.get()))));
        register(context, TREES_BIOME_TURQUOISE_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FALLEN_BRYALINN_SKYROOT_TREE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.025F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPTOP), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.0075F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FALLEN_WISPROOT_TREE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.0075F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATROOT), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATROOT_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.05F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_DENSE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.005F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYBIRCH), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYBIRCH_SAPLING.get()))));
        register(context, TREES_BIOME_GLISTENING_SWAMP, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPTOP), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.3F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SPARSE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.01F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYBIRCH), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYBIRCH_SAPLING.get()))));
        register(context, TREES_BIOME_VIOLET_HIGHWOODS, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPTOP_WITH_LEAF_PILES), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPTOP_SAPLING.get())), 0.25F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FALLEN_OVERGROWN_WISPROOT_TREE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.25F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYBIRCH), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYBIRCH_SAPLING.get())), 0.005F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATROOT), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATROOT_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.002F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SPARSE), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.0025F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPTOP_WITH_FERROSITE_SAND), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPTOP_SAPLING.get()))));
        register(context, MAGNETIC_SHROOMS_BIOME_GLISTENING_SWAMP, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HUGE_MAGNETIC_SHROOM), BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Vec3i.ZERO.below(), AetherIIBlocks.FERROSITE_MUD.get()))), 0.15F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MEDIUM_MAGNETIC_SHROOM), BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Vec3i.ZERO.below(), AetherIIBlocks.FERROSITE_MUD.get()))), 0.35F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SMALL_MAGNETIC_SHROOM), BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Vec3i.ZERO.below(), AetherIIBlocks.FERROSITE_MUD.get())))));

        // Arctic
        register(context, SKYPINE, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(6, 4, 2), BlockStateProvider.simple(AetherIIBlocks.SKYPINE_LEAVES.get().defaultBlockState()),
                        new SkypineFoliagePlacer(UniformInt.of(3, 6), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(2, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.2F, 0.2F, 0.15F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skypineLeafLitter))))
                        )).build());
        register(context, SKYPINE_DECORATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(6, 4, 2), BlockStateProvider.simple(AetherIIBlocks.SKYPINE_LEAVES.get().defaultBlockState()),
                        new SkypineFoliagePlacer(UniformInt.of(3, 6), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(2, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new AlterGroundTagDecorator(BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()), AetherIITags.Blocks.GRASS_SNOW_REPLACEABLE),
                                new SnowyLeavesDecorator(),
                                new GroundBlockDecorator(new WeightedStateProvider(twigs), 50),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.2F, 0.2F, 0.15F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(skypineLeafLitter))))
                        )).build());
        register(context, GREATBOA, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(17, 3, 4), BlockStateProvider.simple(AetherIIBlocks.GREATBOA_LEAVES.get().defaultBlockState()),
                        new GreatboaFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 2, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(greatboaLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), UniformInt.of(1, 3))
                        )).build());
        register(context, GREATBOA_DECORATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(17, 3, 4), BlockStateProvider.simple(AetherIIBlocks.GREATBOA_LEAVES.get().defaultBlockState()),
                        new GreatboaFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 2, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(List.of(
                                new AlterGroundTagDecorator(BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()), AetherIITags.Blocks.GRASS_SNOW_REPLACEABLE),
                                new SnowyLeavesDecorator(),
                                new GroundBlockDecorator(new WeightedStateProvider(twigs), 50),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(greatboaLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), UniformInt.of(1, 3))
                        )).build());

        register(context, TREES_BIOME_FRIGID_SIERRA, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FALLEN_SHAYELINN_SKYROOT_TREE), BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(BlockPos.ZERO.below(), AetherIITags.Blocks.SUPPORTS_ARCTIC_TREE))), 0.05F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYPINE_DECORATED), BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(BlockPos.ZERO.below(), AetherIITags.Blocks.SUPPORTS_ARCTIC_TREE))), 0.33F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SNOWY), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.0025F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATBOA_DECORATED), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.matchesTag(BlockPos.ZERO.below(), AetherIITags.Blocks.SUPPORTS_ARCTIC_TREE))))));
        register(context, TREES_BIOME_ENDURING_WOODLANDS, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(FALLEN_SHAYELINN_SKYROOT_TREE), BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(BlockPos.ZERO.below(), AetherIITags.Blocks.SUPPORTS_ARCTIC_TREE))), 0.025F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATBOA_DECORATED), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATBOA_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.03F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SNOWY), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.00375F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYPINE_DECORATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYPINE_SAPLING.get()))));
        register(context, TREES_BIOME_FROZEN_LAKES, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATBOA_DECORATED), BlockPredicateFilter.forPredicate(new DoubleTreeSurfacePredicate(BlockPredicate.wouldSurvive(AetherIIBlocks.GREATBOA_SAPLING.get().defaultBlockState(), BlockPos.ZERO)))), 0.35F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(TREES_AMBEROOT_SNOWY), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.0075F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYPINE_DECORATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYPINE_SAPLING.get()))));

        // Irradiated
        register(context, SKYROOT_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(4, 2, 0), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_SKYROOT_LEAVES.get().defaultBlockState()),
                        new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedFlatLeafLitter))))))
                        .build());
        register(context, LARGE_SKYROOT_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(7, 6, 0), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_SKYROOT_LEAVES.get().defaultBlockState()),
                        new LargeSkyrootFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(3)))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.25F, 0.5F, 0.35F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedFlatLeafLitter))))))
                        .build());
        register(context, SKYPLANE_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(10, 4, 0), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_SKYPLANE_LEAVES.get().defaultBlockState()),
                        new SkyplaneFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 0, OptionalInt.empty()))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.35F, 0.2F, 0.3F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedSpikedLeafLitter))))))
                        .build());
        register(context, SKYBIRCH_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(8, 3, 0), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_SKYBIRCH_LEAVES.get().defaultBlockState()),
                        new SkybirchFoliagePlacer(ConstantInt.of(1), ConstantInt.of(2)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 0, OptionalInt.empty()))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.25F, 0.1F, 0.2F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedSpikedLeafLitter))))))
                        .build());
        register(context, SKYPINE_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.SKYROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(6, 4, 2), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_SKYPINE_LEAVES.get().defaultBlockState()),
                        new SkypineFoliagePlacer(UniformInt.of(3, 6), ConstantInt.of(2)),
                        new TwoLayersFeatureSize(2, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new SimpleTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.SKYROOT_TRUNK.get().defaultBlockState()), 0.2F, 0.2F, 0.15F),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedNeedleLeafLitter))))))
                        .build());
        register(context, WISPROOT_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(12, 4, 0), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_WISPROOT_LEAVES.get().defaultBlockState()),
                        new WisprootFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(2, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new VerticalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG_BASE.get().defaultBlockState()), UniformInt.of(0, 1)),
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedFlatLeafLitter))))))
                        .build());
        register(context, WISPTOP_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.WISPROOT_LOG.get().defaultBlockState()),
                        new StraightTrunkPlacer(13, 6, 0), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_WISPTOP_LEAVES.get().defaultBlockState()),
                        new WisptopFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(2, 0, 1))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new VerticalMossyWisprootLogsDecorator(BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.MOSSY_WISPROOT_LOG_BASE.get().defaultBlockState()), UniformInt.of(0, 1)),
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedSpikedLeafLitter))))))
                        .build());
        register(context, GREATROOT_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(7, 2, 3), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_GREATROOT_LEAVES.get().defaultBlockState()),
                        new GreatrootFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedFlatLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), UniformInt.of(1, 2))
                        )).build());
        register(context, GREATOAK_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(13, 2, 0), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_GREATOAK_LEAVES.get().defaultBlockState()),
                        new GreatoakFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedFlatLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), ConstantInt.of(1))
                        )).build());
        register(context, GREATBOA_IRRADIATED, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()),
                        new GiantTrunkPlacer(17, 3, 4), BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_GREATBOA_LEAVES.get().defaultBlockState()),
                        new GreatboaFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 2, 2))
                        .ignoreVines().belowTrunkProvider(BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()))
                        .decorators(ImmutableList.of(
                                new IrradiatedLeavesDecorator(),
                                new MossyLeavesDecorator(AetherIIBlockStateProperties.Mossy.AMBRELINN, SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get()), SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()), Optional.of(new WeightedStateProvider(tarahespFlowers))),
                                new RandomDecorator(0.6F, List.of(new PlaceOnGroundDecorator(32, 4, 3, new WeightedStateProvider(irradiatedFlatLeafLitter)))),
                                new GiantTrunkTreeDecorator(BlockStateProvider.simple(AetherIIBlocks.GREATROOT_LOG.get().defaultBlockState()), BlockStateProvider.simple(AetherIIBlocks.GREATROOT_TRUNK.get().defaultBlockState()), UniformInt.of(1, 3))
                        )).build());

        register(context, TREES_IRRADIATED, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_SKYROOT_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get())), 0.4F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPROOT_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPROOT_SAPLING.get())), 0.025F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYPLANE_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYPLANE_SAPLING.get())), 0.05F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATOAK_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.GREATOAK_SAPLING.get())), 0.002F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYBIRCH_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYBIRCH_SAPLING.get())), 0.075F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(WISPTOP_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.WISPTOP_SAPLING.get())), 0.005F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATROOT_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.GREATROOT_SAPLING.get())), 0.0075F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYPINE_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYPINE_SAPLING.get())), 0.125F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATBOA_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.GREATBOA_SAPLING.get())), 0.001F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.025F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SINGULAR_AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.025F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(LARGE_AMBEROOT), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.AMBEROOT_SAPLING.get())), 0.065F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SKYROOT_IRRADIATED), PlacementUtils.filteredByBlockSurvival(AetherIIBlocks.SKYROOT_SAPLING.get()))));

        register(context, HUGE_MAGNETIC_SHROOM_GROWN, AetherIIFeatures.HUGE_MAGNETIC_SHROOM.get(), new BigMagneticShroomConfiguration(
                new NoiseThresholdProvider(
                        2345L,
                        new NormalNoise.NoiseParameters(0, 1.0),
                        1.0F,
                        -0.15F,
                        1.0F,
                        AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState(),
                        List.of(AetherIIBlocks.MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()),
                        List.of(AetherIIBlocks.SPOTTED_MAGNETIC_SHROOM_BLOCK.get().defaultBlockState())),
                BlockStateProvider.simple(AetherIIBlocks.SPOTTED_MAGNETIC_SHROOM_BLOCK.get().defaultBlockState()
                        .setValue(HugeMushroomBlock.NORTH, false)
                        .setValue(HugeMushroomBlock.EAST, false)
                        .setValue(HugeMushroomBlock.SOUTH, false)
                        .setValue(HugeMushroomBlock.WEST, false)
                        .setValue(HugeMushroomBlock.UP, false)
                        .setValue(HugeMushroomBlock.DOWN, false)),
                BlockStateProvider.simple(AetherIIBlocks.MAGNETIC_SHROOM_STEM.get()),
                Optional.of(new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(), 10).add(AetherIIBlocks.MYCELIAL_AETHER_DIRT.get().defaultBlockState(), 15).build())),
                new TwoLayersFeatureSize(1, 0, 1),
                false
        ));
    }

    private static void bootstrapUnderground(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        List<OreConfiguration.TargetBlockState> quartz = List.of(
                OreConfiguration.target(HOLYSTONE_ORE_TEST, AetherIIBlocks.HOLYSTONE_QUARTZ_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> ambrosium = List.of(
                OreConfiguration.target(HOLYSTONE_ORE_TEST, AetherIIBlocks.AMBROSIUM_ORE.get().defaultBlockState()),
                OreConfiguration.target(UNDERSHALE_ORE_TEST, AetherIIBlocks.UNDERSHALE_AMBROSIUM_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> zanite = List.of(
                OreConfiguration.target(HOLYSTONE_ORE_TEST, AetherIIBlocks.ZANITE_ORE.get().defaultBlockState()),
                OreConfiguration.target(UNDERSHALE_ORE_TEST, AetherIIBlocks.UNDERSHALE_ZANITE_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> glint = List.of(
                OreConfiguration.target(HOLYSTONE_ORE_TEST, AetherIIBlocks.GLINT_ORE.get().defaultBlockState()),
                OreConfiguration.target(UNDERSHALE_ORE_TEST, AetherIIBlocks.UNDERSHALE_GLINT_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> arkenium = List.of(
                OreConfiguration.target(HOLYSTONE_ORE_TEST, AetherIIBlocks.ARKENIUM_ORE.get().defaultBlockState()),
                OreConfiguration.target(UNDERSHALE_ORE_TEST, AetherIIBlocks.UNDERSHALE_ARKENIUM_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> gravitite = List.of(
                OreConfiguration.target(HOLYSTONE_ORE_TEST, AetherIIBlocks.GRAVITITE_ORE.get().defaultBlockState()),
                OreConfiguration.target(UNDERSHALE_ORE_TEST, AetherIIBlocks.UNDERSHALE_GRAVITITE_ORE.get().defaultBlockState()));

        WeightedList.Builder<BlockState> bryalinnFlowers = WeightedList.builder();
        for (int i = 1; i <= 4; i++) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                bryalinnFlowers.add(AetherIIBlocks.BRYALINN_MOSS_FLOWERS.get().defaultBlockState().setValue(MossFlowersBlock.AMOUNT, i).setValue(MossFlowersBlock.FACING, direction), 1);
            }
        }
        WeightedList.Builder<BlockState> holpupea = new WeightedList.Builder<>();
        for (Direction facing : MossFlowersBlock.FACING.getPossibleValues()) {
            for (int amount : MossFlowersBlock.AMOUNT.getPossibleValues()) {
                holpupea.add(AetherIIBlocks.HOLPUPEA.get().defaultBlockState().setValue(MossFlowersBlock.AMOUNT, amount).setValue(MossFlowersBlock.FACING, facing), amount);
            }
        }
        WeightedList.Builder<BlockState> tarahespFlowers = WeightedList.builder();
        for (int i = 1; i <= 4; i++) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                tarahespFlowers.add(AetherIIBlocks.TARAHESP_FLOWERS.get().defaultBlockState().setValue(MossFlowersBlock.AMOUNT, i).setValue(MossFlowersBlock.FACING, direction), 1);
            }
        }

        register(context, SKY_ROOTS, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.SKY_ROOTS.get().defaultBlockState())));
        register(context, FROSTED_SKY_ROOTS, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.SKY_ROOTS.get().defaultBlockState().setValue(AetherHangingRootsBlock.SNOWY, true))));
        register(context, ICE, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.ARCTIC_PACKED_ICE.get().defaultBlockState())));
        register(context, ICE_CRYSTALS, Feature.SIMPLE_BLOCK, (
                new SimpleBlockConfiguration(
                        new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(AetherIIBlocks.SMALL_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 1)
                        .add(AetherIIBlocks.MEDIUM_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 1)
                        .add(AetherIIBlocks.LARGE_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 1)
                        .build())
                )
        ));

        register(context, POINTED_HOLYSTONE, AetherIIFeatures.POINTED_STONE.get(), new PointedStoneConfiguration(BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get()), BlockStateProvider.simple(AetherIIBlocks.POINTED_HOLYSTONE.get()), 0.2F, 0.7F, 0.5F, 0.5F));
        register(context, POINTED_ICHORITE, AetherIIFeatures.POINTED_STONE.get(), new PointedStoneConfiguration(BlockStateProvider.simple(AetherIIBlocks.ICHORITE.get()), BlockStateProvider.simple(AetherIIBlocks.POINTED_ICHORITE.get()), 0.2F, 0.7F, 0.5F, 0.5F));
        register(context, POINTED_HOLYSTONE_PATCH, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfiguration(
                HolderSet.direct(
                        PlacementUtils.inlinePlaced(
                                configuredFeatures.getOrThrow(POINTED_HOLYSTONE),
                                EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, 12),
                                RandomOffsetPlacement.vertical(ConstantInt.of(1))
                        ),
                        PlacementUtils.inlinePlaced(
                                configuredFeatures.getOrThrow(POINTED_HOLYSTONE),
                                EnvironmentScanPlacement.scanningFor(Direction.UP, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, 12),
                                RandomOffsetPlacement.vertical(ConstantInt.of(-1))
                        ))));
        register(context, POINTED_ICHORITE_PATCH, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfiguration(
                HolderSet.direct(
                        PlacementUtils.inlinePlaced(
                                configuredFeatures.getOrThrow(POINTED_ICHORITE),
                                EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, 12),
                                RandomOffsetPlacement.vertical(ConstantInt.of(1))
                        ),
                        PlacementUtils.inlinePlaced(
                                configuredFeatures.getOrThrow(POINTED_ICHORITE),
                                EnvironmentScanPlacement.scanningFor(Direction.UP, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, 12),
                                RandomOffsetPlacement.vertical(ConstantInt.of(-1))
                        ))));
        register(context, GRASS_BLOCKS, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get().defaultBlockState())));
        register(context, ENCHANTED_GRASS_BLOCKS, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.ENCHANTED_AETHER_GRASS_BLOCK.get().defaultBlockState())));
        register(
                context,
                QUICKSOIL_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.QUICKSOIL_REPLACEABLE,
                        new NoiseProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(-2, 2.0),
                                1.0F,
                                List.of(
                                        AetherIIBlocks.QUICKSOIL.get().defaultBlockState(),
                                        AetherIIBlocks.QUICKSOIL.get().defaultBlockState(),
                                        AetherIIBlocks.QUICKSOIL.get().defaultBlockState(),
                                        AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState(),
                                        AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState()
                                )
                        ),
                        placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRETTL_PATCH),
                        CaveSurface.FLOOR,
                        UniformInt.of(2, 3),
                        0.5F,
                        3,
                        0.05F,
                        UniformInt.of(2, 3),
                        0.75F
                )
        );
        register(
                context,
                SMALL_MYCELIUM_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.MYCELIAL_AETHER_DIRT_REPLACEABLE,
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(), 10).add(AetherIIBlocks.MYCELIAL_AETHER_DIRT.get().defaultBlockState(), 15).build()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SMALL_MAGNETIC_SHROOM)), 0.2F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.MYCELIAL_SPROUTS_PATCH), 0.3F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.MYCELIAL_MAGNETIC_SHROOM_PATCH))),
                        CaveSurface.FLOOR,
                        UniformInt.of(1, 3),
                        0.25F,
                        3,
                        0.3F,
                        UniformInt.of(2, 5),
                        0.75F
                )
        );
        register(
                context,
                BIG_MYCELIUM_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.MYCELIAL_AETHER_DIRT_REPLACEABLE,
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(), 10).add(AetherIIBlocks.MYCELIAL_AETHER_DIRT.get().defaultBlockState(), 15).build()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(SMALL_MAGNETIC_SHROOM)), 0.2F),
                                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(MEDIUM_MAGNETIC_SHROOM)), 0.15F),
                                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HUGE_MAGNETIC_SHROOM)), 0.1F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.MYCELIAL_SPROUTS_PATCH), 0.3F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.MYCELIAL_MAGNETIC_SHROOM_PATCH))),
                        CaveSurface.FLOOR,
                        UniformInt.of(1, 3),
                        0.25F,
                        3,
                        0.15F,
                        UniformInt.of(2, 5),
                        0.75F
                )
        );
        register(context, BRYALINN_MOSS_CARPET, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_CARPET.get().defaultBlockState())));
        register(context, BRYALINN_MOSS_COVER, Feature.MULTIFACE_GROWTH, new MultifaceGrowthConfiguration(
                AetherIIBlocks.BRYALINN_MOSS_COVER.get(),
                20,
                true,
                true,
                true,
                0.8F,
                HolderSet.direct(
                        Block::builtInRegistryHolder,
                        AetherIIBlocks.HOLYSTONE.get(),
                        AetherIIBlocks.MOSSY_HOLYSTONE.get(),
                        AetherIIBlocks.UNDERSHALE.get(),
                        AetherIIBlocks.AGIOSITE.get(),
                        AetherIIBlocks.AETHER_DIRT.get(),
                        AetherIIBlocks.SHIMMERING_SILT.get(),
                        AetherIIBlocks.QUICKSOIL.get(),
                        AetherIIBlocks.FERROSITE_SAND.get(),
                        AetherIIBlocks.FERROSITE_MUD.get(),
                        AetherIIBlocks.BRYALINN_MOSS_BLOCK.get()
                )
        ));
        register(context, BRYALINN_MOSS_FLOWERS, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(bryalinnFlowers)));
        register(context,
                BRYALINN_MOSS_VINES,
                AetherIIFeatures.MOSS_VINES.get(),
                new MossVinesConfiguration(SimpleStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_VINES.get()))
        );
        register(
                context,
                BRYALINN_MOSS_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_GROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_COVER_FLOOR_PATCH), 0.15F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_CARPET_PATCH), 0.2F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_FLOWER_PATCH), 0.3F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.1F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.5F
                )
        );
        register(
                context,
                BRYALINN_MOSS_FLOOR_SWAMP,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_GROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_COVER_FLOOR_PATCH), 0.1F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_CARPET_PATCH), 0.1F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_FLOWER_PATCH), 0.05F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        3,
                        0.925F,
                        UniformInt.of(1, 2),
                        0.65F
                )
        );
        register(
                context,
                UNDERCLOUD_BRYALINN_MOSS_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_COVER_FLOOR_PATCH), 0.15F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_CARPET_PATCH), 0.2F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_FLOWER_PATCH), 0.3F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.1F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.5F
                )
        );
        register(
                context,
                BRYALINN_MOSS_FLOOR_LOGAN_ROCK,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(
                                List.of(
                                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(BRYALINN_MOSS_COVER), CountPlacement.of(16), RandomOffsetPlacement.of(UniformInt.of(-1, 1), UniformInt.of(-1, 1))), 0.15F),
                                        new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_CARPET_PATCH), 0.2F),
                                        new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_FLOWER_PATCH), 0.3F),
                                        new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BUSH_FERNS_PATCH), 0.15F),
                                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(AETHER_BUSH_HEDGE), CountPlacement.of(2)), 0.15F)
                                ),
                                PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(BRYALINN_MOSS_VINES), CountPlacement.of(16), RandomOffsetPlacement.of(UniformInt.of(-1, 1), UniformInt.of(-1, 1))))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.5F
                )
        );
        register(context, SHAYELINN_MOSS_CARPET, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_CARPET.get().defaultBlockState())));
        register(context, SHAYELINN_MOSS_COVER, Feature.MULTIFACE_GROWTH, new MultifaceGrowthConfiguration(
                AetherIIBlocks.SHAYELINN_MOSS_COVER.get(),
                20,
                true,
                true,
                true,
                0.8F,
                HolderSet.direct(
                        Block::builtInRegistryHolder,
                        AetherIIBlocks.HOLYSTONE.get(),
                        AetherIIBlocks.MOSSY_HOLYSTONE.get(),
                        AetherIIBlocks.ICESTONE.get(),
                        AetherIIBlocks.ARCTIC_PACKED_ICE.get(),
                        AetherIIBlocks.UNDERSHALE.get(),
                        AetherIIBlocks.AGIOSITE.get(),
                        AetherIIBlocks.AETHER_DIRT.get(),
                        AetherIIBlocks.SHIMMERING_SILT.get(),
                        AetherIIBlocks.QUICKSOIL.get(),
                        AetherIIBlocks.SHAYELINN_MOSS_BLOCK.get()
                )
        ));
        register(context, SHAYELINN_MOSS_FLOWERS, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(holpupea)));
        register(context,
                SHAYELINN_MOSS_VINES,
                AetherIIFeatures.MOSS_VINES.get(),
                new MossVinesConfiguration(SimpleStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_VINES.get()))
        );
        register(
                context,
                SHAYELINN_MOSS_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_GROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_COVER_FLOOR_PATCH), 0.15F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_CARPET_PATCH), 0.4F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.2F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.5F
                )
        );
        register(
                context,
                UNDERCLOUD_SHAYELINN_MOSS_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_COVER_FLOOR_PATCH), 0.15F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_CARPET_PATCH), 0.2F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_FLOWER_PATCH), 0.3F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.1F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.5F
                )
        );
        register(
                context,
                SHAYELINN_MOSS_FLOOR_LOGAN_ROCK,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.SHAYELINN_MOSS_REPLACEABLE,
                        BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_COVER_FLOOR_PATCH), 0.15F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_CARPET_PATCH), 0.2F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_FLOWER_PATCH), 0.15F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.1F),
                                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(GREATBOA_BUSH), CountPlacement.of(2)), 0.15F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.5F
                )
        );
        register(context, AMBRELINN_MOSS_CARPET, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_CARPET.get().defaultBlockState())));
        register(context, AMBRELINN_MOSS_COVER, Feature.MULTIFACE_GROWTH, new MultifaceGrowthConfiguration(
                AetherIIBlocks.AMBRELINN_MOSS_COVER.get(),
                20,
                true,
                true,
                true,
                0.8F,
                HolderSet.direct(
                        Block::builtInRegistryHolder,
                        AetherIIBlocks.HOLYSTONE.get(),
                        AetherIIBlocks.MOSSY_HOLYSTONE.get(),
                        AetherIIBlocks.IRRADIATED_HOLYSTONE.get(),
                        AetherIIBlocks.UNDERSHALE.get(),
                        AetherIIBlocks.AGIOSITE.get(),
                        AetherIIBlocks.AETHER_DIRT.get(),
                        AetherIIBlocks.QUICKSOIL.get(),
                        AetherIIBlocks.AMBRELINN_MOSS_BLOCK.get()
                )
        ));
        register(context, AMBRELINN_MOSS_FLOWERS, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(tarahespFlowers)));
        register(context,
                AMBRELINN_MOSS_VINES,
                AetherIIFeatures.MOSS_VINES.get(),
                new MossVinesConfiguration(SimpleStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_VINES.get()))
        );
        register(
                context,
                AMBRELINN_MOSS_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_GROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_COVER_FLOOR_PATCH), 0.15F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_CARPET_PATCH), 0.2F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_FLOWER_PATCH), 0.3F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.1F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.5F
                )
        );
        register(
                context,
                UNDERCLOUD_AMBRELINN_MOSS_FLOOR,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_UNDERGROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_COVER_FLOOR_PATCH), 0.15F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_CARPET_PATCH), 0.2F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_FLOWER_PATCH), 0.3F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.1F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.5F
                )
        );

        register(
                context,
                UNSTABLE_HOLYSTONE,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.HOLYSTONE,
                        BlockStateProvider.simple(AetherIIBlocks.UNSTABLE_HOLYSTONE.get()),
                        PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HOLYSTONE_ROCKS)),
                        CaveSurface.FLOOR,
                        UniformInt.of(6, 9),
                        0.5F,
                        4,
                        0.15F,
                        UniformInt.of(3, 6),
                        0.5F
                )
        );
        register(
                context,
                UNSTABLE_UNDERSHALE,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.UNDERSHALE,
                        BlockStateProvider.simple(AetherIIBlocks.UNSTABLE_UNDERSHALE.get()),
                        PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HOLYSTONE_ROCKS)),
                        CaveSurface.FLOOR,
                        UniformInt.of(6, 9),
                        0.5F,
                        4,
                        0.15F,
                        UniformInt.of(3, 6),
                        0.5F
                )
        );

        register(context, ALKAHEST_POOL, AetherIIFeatures.ALKAHEST_POOL.get(), new AlkahestPoolConfiguration(UniformInt.of(1, 4), UniformInt.of(4, 6), UniformInt.of(-4, 2)));

        register(context, ORE_SCATTERGLASS, Feature.ORE, new OreConfiguration(UNDERGROUND_TEST, AetherIIBlocks.CRUDE_SCATTERGLASS.get().defaultBlockState(), 24));
        register(context, ORE_ICESTONE, AetherIIFeatures.PROCESSOR_ORE.get(), new ProcessorOreConfiguration(new ProcessorRule(HOLYSTONE_ORE_TEST, AlwaysTrueTest.INSTANCE, new StripedPosRuleTest(), AetherIIBlocks.ICESTONE.get().defaultBlockState()), 56));
        register(context, ORE_ICESTONE_SMALL, AetherIIFeatures.PROCESSOR_ORE.get(), new ProcessorOreConfiguration(new ProcessorRule(HOLYSTONE_ORE_TEST, AlwaysTrueTest.INSTANCE, new StripedPosRuleTest(), AetherIIBlocks.ICESTONE.get().defaultBlockState()), 48));
        register(context, ORE_AGIOSITE, Feature.ORE, new OreConfiguration(UNDERSHALE_ORE_TEST, AetherIIBlocks.AGIOSITE.get().defaultBlockState(), 64));
        register(context, ORE_AGIOSITE_SMALL, Feature.ORE, new OreConfiguration(UNDERSHALE_ORE_TEST, AetherIIBlocks.AGIOSITE.get().defaultBlockState(), 32));

        register(context, ORE_HOLYSTONE_QUARTZ, Feature.ORE, new OreConfiguration(quartz, 15));
        register(context, ORE_AMBROSIUM, Feature.ORE, new OreConfiguration(ambrosium, 16));
        register(context, ORE_ZANITE, Feature.ORE, new OreConfiguration(zanite, 6, 0.15F));
        register(context, ORE_ZANITE_MOUNTAIN, Feature.ORE, new OreConfiguration(zanite, 4));
        register(context, ORE_GLINT, Feature.ORE, new OreConfiguration(glint, 4));
        register(context, ORE_ARKENIUM, Feature.ORE, new OreConfiguration(arkenium, 6, 0.25F));
        register(context, ORE_GRAVITITE_BURIED, Feature.ORE, new OreConfiguration(gravitite, 5, 0.5F));
        register(context, ORE_GRAVITITE, Feature.ORE, new OreConfiguration(gravitite, 5));
        register(context, ORE_CORROBONITE, AetherIIFeatures.CORROBONITE_ORE.get(), new OreConfiguration(UNDERSHALE_ORE_TEST, AetherIIBlocks.CORROBONITE_ORE.get().defaultBlockState(), 5));

        register(context, ORE_HESTVEIL_BURIED, AetherIIFeatures.HESTVEIL.get());
    }

    @SuppressWarnings("deprecation")
    private static void bootstrapWorldgen(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<DensityFunction> function = context.lookup(Registries.DENSITY_FUNCTION);

        register(context, COAST_QUICKSOIL, AetherIIFeatures.QUICKSOIL_COAST.get(), new CoastConfiguration(
                BlockStateProvider.simple(AetherIIBlocks.QUICKSOIL.get()),
                0.5F,
                Optional.of(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRETTL_PATCH)),
                0.00375F,
                AetherIITags.Blocks.SHAPES_COASTS,
                AetherIITags.Blocks.COAST_SOILS
        ));
        register(context, COAST_FERROSITE_SAND, AetherIIFeatures.FERROSITE_SAND_COAST.get(), new CoastConfiguration(
                BlockStateProvider.simple(AetherIIBlocks.FERROSITE_SAND.get()),
                0.45F,
                Optional.of(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRETTL_PATCH)),
                0.00375F,
                AetherIITags.Blocks.SHAPES_COASTS,
                AetherIITags.Blocks.COAST_SOILS
        ));
        register(context, COAST_ARCTIC_SPIKE, AetherIIFeatures.ARCTIC_SPIKE_COAST.get(), new ArcticIceSpikeConfiguration(
                BlockStateProvider.simple(AetherIIBlocks.ARCTIC_PACKED_ICE.get()),
                new WeightedStateProvider(new WeightedList.Builder<BlockState>()
                        .add(AetherIIBlocks.ARCTIC_PACKED_ICE.get().defaultBlockState(), 1)
                        .add(AetherIIBlocks.ARCTIC_ICE.get().defaultBlockState(), 3)
                        .build()),
                new WeightedStateProvider(new WeightedList.Builder<BlockState>()
                        .add(AetherIIBlocks.SMALL_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 3)
                        .add(AetherIIBlocks.MEDIUM_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 2)
                        .add(AetherIIBlocks.LARGE_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 1)
                        .build()),
                BlockStateProvider.simple(AetherIIBlocks.ICESTONE.get()),
                ConstantFloat.of(3.25F),
                UniformInt.of(15, 20),
                AetherIITags.Blocks.SHAPES_ARCTIC_COASTS,
                BlockTags.ICE
        ));

        register(context, WATER_POND, AetherIIFeatures.LAKE.get(),
                new AetherLakeConfiguration(ConstantInt.of(2), BlockStateProvider.simple(Blocks.WATER), new NoiseProvider(
                        2345L,
                        new NormalNoise.NoiseParameters(0, 1.0),
                        0.25F,
                        List.of(
                                AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState(),
                                AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState(),
                                AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(),
                                AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState()
                        )
                )));

        register(context, WATER_POND_TUNDRA, AetherIIFeatures.LAKE.get(),
                new AetherLakeConfiguration(UniformInt.of(2, 5), BlockStateProvider.simple(Blocks.WATER), SimpleStateProvider.simple(AetherIIBlocks.COARSE_AETHER_DIRT.get())));
        register(context, WATER_SPRING, Feature.SPRING,
                new SpringConfiguration(Fluids.WATER.defaultFluidState(), true, 4, 1, HolderSet.direct(Block::builtInRegistryHolder, AetherIIBlocks.UNDERSHALE.get(), AetherIIBlocks.HOLYSTONE.get(), AetherIIBlocks.AETHER_DIRT.get())));

        register(context, NOISE_LAKE, AetherIIFeatures.NOISE_LAKE.get(),
                new NoiseLakeConfiguration(
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_NOISE),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_FLOOR),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_BARRIER),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_WATERFALLS),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_WATERFALLS_LAYER_TRANSITION),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_Y_OFFSET),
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
                        BlockStateProvider.simple(AetherIIBlocks.QUICKSOIL.get()),
                        BlockStateProvider.simple(Blocks.AIR),
                        false
                ));
        register(context, NOISE_LAKE_ARCTIC, AetherIIFeatures.NOISE_LAKE.get(),
                new NoiseLakeConfiguration(
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_NOISE),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_FLOOR),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_BARRIER),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_WATERFALLS),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_WATERFALLS_LAYER_TRANSITION),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_Y_OFFSET_ARCTIC),
                        0.3,
                        ConstantInt.of(157),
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
                                        AetherIIBlocks.HOLYSTONE.get().defaultBlockState(),
                                        AetherIIBlocks.AETHER_DIRT.get().defaultBlockState(),
                                        AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState()
                                )
                        ),
                        new DualNoiseProvider(
                                new InclusiveRange<>(1, 4),
                                new NormalNoise.NoiseParameters(-6, 1.0),
                                2.0F,
                                2345L,
                                new NormalNoise.NoiseParameters(-2, 1.0),
                                2.0F,
                                List.of(
                                        AetherIIBlocks.ARCTIC_PACKED_ICE.get().defaultBlockState(),
                                        AetherIIBlocks.ARCTIC_PACKED_ICE.get().defaultBlockState(),
                                        AetherIIBlocks.ARCTIC_PACKED_ICE.get().defaultBlockState(),
                                        AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(),
                                        AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState(),
                                        AetherIIBlocks.SHIMMERING_SILT.get().defaultBlockState()
                                )
                        ),
                        new NoiseProvider(
                                123L,
                                new NormalNoise.NoiseParameters(-3, 1.25, 0.5, 0.0, 0.0, 0.0),
                                0.75F,
                                List.of(
                                        AetherIIBlocks.ARCTIC_ICE.get().defaultBlockState(),
                                        AetherIIBlocks.ARCTIC_ICE.get().defaultBlockState(),
                                        AetherIIBlocks.ARCTIC_ICE.get().defaultBlockState(),
                                        AetherIIBlocks.ARCTIC_ICE.get().defaultBlockState(),
                                        AetherIIBlocks.FRAGILE_ARCTIC_ICE.get().defaultBlockState(),
                                        AetherIIBlocks.FRAGILE_ARCTIC_ICE.get().defaultBlockState()
                                )
                        ),
                        true
                ));

        register(context, NOISE_LAKE_SWAMP, AetherIIFeatures.NOISE_LAKE.get(),
                new NoiseLakeConfiguration(
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_NOISE_SWAMP),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_FLOOR),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_BARRIER),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_WATERFALLS),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_WATERFALLS_LAYER_TRANSITION),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.LAKES_Y_OFFSET),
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
                                        AetherIIBlocks.FERROSITE_MUD.get().defaultBlockState(),
                                        AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(),
                                        AetherIIBlocks.FERROSITE_MUD.get().defaultBlockState(),
                                        AetherIIBlocks.AETHER_DIRT.get().defaultBlockState(),
                                        AetherIIBlocks.FERROSITE_SAND.get().defaultBlockState()
                                )
                        ),
                        new DualNoiseProvider(
                                new InclusiveRange<>(1, 4),
                                new NormalNoise.NoiseParameters(-6, 1.0),
                                1.0F,
                                2345L,
                                new NormalNoise.NoiseParameters(-2, 1.0),
                                1.0F,
                                List.of(
                                        AetherIIBlocks.FERROSITE_MUD.get().defaultBlockState(),
                                        AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(),
                                        AetherIIBlocks.FERROSITE_MUD.get().defaultBlockState(),
                                        AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(),
                                        AetherIIBlocks.BRYALINN_MOSS_BLOCK.get().defaultBlockState()
                                )
                        ),
                        BlockStateProvider.simple(Blocks.AIR),
                        false
                ));

        register(context, FERROSITE_PILLAR, AetherIIFeatures.FERROSITE_PILLAR.get(), new FerrositePillarConfiguration(
                BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()),
                BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()),
                new NoiseProvider(
                        123L,
                        new NormalNoise.NoiseParameters(-2, 1, -1),
                        1.0F,
                        List.of(
                                AetherIIBlocks.FERROSITE.get().defaultBlockState(),
                                AetherIIBlocks.FERROSITE.get().defaultBlockState(),
                                AetherIIBlocks.FERROSITE.get().defaultBlockState(),
                                AetherIIBlocks.RUSTED_FERROSITE.get().defaultBlockState(),
                                AetherIIBlocks.FERROSITE_SAND.get().defaultBlockState(),
                                AetherIIBlocks.FERROSITE_SAND.get().defaultBlockState()
                        )
                ),
                new NoiseProvider(
                        123L,
                        new NormalNoise.NoiseParameters(-2, 1, -1),
                        1.0F,
                        List.of(
                                AetherIIBlocks.RUSTED_FERROSITE.get().defaultBlockState(),
                                AetherIIBlocks.RUSTED_FERROSITE.get().defaultBlockState(),
                                AetherIIBlocks.RUSTED_FERROSITE.get().defaultBlockState(),
                                AetherIIBlocks.RUSTED_FERROSITE.get().defaultBlockState(),
                                AetherIIBlocks.FERROSITE_SAND.get().defaultBlockState(),
                                AetherIIBlocks.FERROSITE_SAND.get().defaultBlockState()
                        )
                ),
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRATA_FERROSITE),
                UniformFloat.of(4.5F, 9.5F),
                UniformInt.of(64, 96),
                AetherIITags.Blocks.FERROSITE_PILLAR_GENERATES_ON,
                Optional.of(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.FERROSITE_PILLAR_VEGETATION_PATCH), BlockPredicateFilter.forPredicate(BlockPredicate.allOf(BlockPredicate.matchesTag(Vec3i.ZERO.below(), AetherIITags.Blocks.SUPPORTS_AETHER_PLANT), BlockPredicate.ONLY_IN_AIR_PREDICATE)))),
                0.5F
        ));
        register(context, FERROSITE_SPIKE, AetherIIFeatures.FERROSITE_SPIKE.get(), new FerrositeSpikeConfiguration(
                new DensityFunctionProvider(List.of(new DensityTest(AetherIIBlocks.FERROSITE.get().defaultBlockState(), -0.1, 1.0), new DensityTest(AetherIIBlocks.RUSTED_FERROSITE.get().defaultBlockState(), -1.0, -0.1)), AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRATA_FERROSITE)),
                UniformInt.of(4, 20),
                AetherIITags.Blocks.FERROSITE_SPIKE_GENERATES_ON,
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.ENVIRONMENTAL_MAGNETIC_FORMATION_CRACK),
                0.15F,
                0.15F
        ));
        register(context, FERROSITE_SPIKE_SMALL, AetherIIFeatures.FERROSITE_SPIKE.get(), new FerrositeSpikeConfiguration(
                new DensityFunctionProvider(List.of(new DensityTest(AetherIIBlocks.FERROSITE.get().defaultBlockState(), -0.1, 1.0), new DensityTest(AetherIIBlocks.RUSTED_FERROSITE.get().defaultBlockState(), -1.0, -0.1)), AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRATA_FERROSITE)),
                UniformInt.of(3, 9),
                AetherIITags.Blocks.FERROSITE_SPIKE_GENERATES_ON,
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.ENVIRONMENTAL_MAGNETIC_FORMATION_CRACK),
                0.15F,
                0.15F
        ));
        register(context, ARCTIC_SPIKE, AetherIIFeatures.ARCTIC_SPIKE.get(), new ArcticIceSpikeConfiguration(
                BlockStateProvider.simple(AetherIIBlocks.ARCTIC_PACKED_ICE.get()),
                new WeightedStateProvider(new WeightedList.Builder<BlockState>()
                        .add(AetherIIBlocks.ARCTIC_PACKED_ICE.get().defaultBlockState(), 1)
                        .add(AetherIIBlocks.ARCTIC_ICE.get().defaultBlockState(), 3)
                        .build()),
                new WeightedStateProvider(new WeightedList.Builder<BlockState>()
                        .add(AetherIIBlocks.SMALL_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 3)
                        .add(AetherIIBlocks.MEDIUM_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 2)
                        .add(AetherIIBlocks.LARGE_ARCTIC_ICE_CRYSTAL.get().defaultBlockState().setValue(IceCrystalBlock.FACING, Direction.DOWN), 1)
                        .build()),
                BlockStateProvider.simple(AetherIIBlocks.ICESTONE.get()),
                ConstantFloat.of(3.25F),
                UniformInt.of(13, 16),
                AetherIITags.Blocks.ARCTIC_ICE_SPIKE_GENERATES_ON,
                BlockTags.ICE
        ));

        register(context, FREEZE_TOP_LAYER_ARCTIC, AetherIIFeatures.FREEZE_TOP_LAYER_ARCTIC.get());

        register(context, CRATER, AetherIIFeatures.CRATER.get(), new CraterConfiguration(
                UniformInt.of(4, 5),
                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.ENVIRONMENTAL_CRATER),
                new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(AetherIIBlocks.IRRADIATED_HOLYSTONE.get().defaultBlockState(), 1).add(AetherIIBlocks.COARSE_AETHER_DIRT.get().defaultBlockState(), 5).build()),
                BlockStateProvider.simple(Blocks.WATER),
                BlockStateProvider.simple(AetherIIBlocks.IRRADIATED_DUST_BLOCK.get())
        ));

        register(context, HIGHFIELDS_CRYSTAL_ISLAND, AetherIIFeatures.CRYSTAL_ISLAND.get(),
                new CrystalIslandConfiguration(
                        BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()),
                        BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()),
                        BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get()),
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(Blocks.AIR.defaultBlockState(), 35).add(AetherIIBlocks.AMBROSIUM_ORE.get().defaultBlockState(), 3).add(AetherIIBlocks.GLINT_ORE.get().defaultBlockState(), 1).build()),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.ENVIRONMENTAL_CRYSTAL_ISLAND),
                        ConstantFloat.of(6.0F),
                        ConstantInt.of(8),
                        ConstantFloat.of(0.15F),
                        ConstantFloat.of(0.15F),
                        configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.CRYSTALROOT),
                        Optional.of(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.HIGHFIELDS_CRYSTAL_ISLAND_FLOWER_PATCH), BlockPredicateFilter.forPredicate(BlockPredicate.allOf(BlockPredicate.matchesTag(Vec3i.ZERO.below(), AetherIITags.Blocks.SUPPORTS_AETHER_PLANT), BlockPredicate.ONLY_IN_AIR_PREDICATE)))),
                        0.7F
                )
        );
        register(context, MAGNETIC_CRYSTAL_ISLAND, AetherIIFeatures.CRYSTAL_ISLAND.get(),
                new CrystalIslandConfiguration(
                        BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()),
                        BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()),
                        new DensityFunctionProvider(List.of(new DensityTest(AetherIIBlocks.FERROSITE.get().defaultBlockState(), -0.1, 1.0), new DensityTest(AetherIIBlocks.RUSTED_FERROSITE.get().defaultBlockState(), -1.0, -0.1)), AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRATA_FERROSITE)),
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(Blocks.AIR.defaultBlockState(), 35).add(AetherIIBlocks.AMBROSIUM_ORE.get().defaultBlockState(), 3).add(AetherIIBlocks.GLINT_ORE.get().defaultBlockState(), 1).build()),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.ENVIRONMENTAL_CRYSTAL_ISLAND),
                        ConstantFloat.of(6.0F),
                        ConstantInt.of(8),
                        ConstantFloat.of(0.15F),
                        ConstantFloat.of(0.15F),
                        configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.CRYSTALROOT),
                        Optional.of(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.MAGNETIC_CRYSTAL_ISLAND_FLOWER_PATCH), BlockPredicateFilter.forPredicate(BlockPredicate.allOf(BlockPredicate.matchesTag(Vec3i.ZERO.below(), AetherIITags.Blocks.SUPPORTS_AETHER_PLANT), BlockPredicate.ONLY_IN_AIR_PREDICATE)))),
                        0.7F
                )
        );
        register(context, ARCTIC_CRYSTAL_ISLAND, AetherIIFeatures.CRYSTAL_ISLAND.get(),
                new CrystalIslandConfiguration(
                        BlockStateProvider.simple(AetherIIBlocks.AETHER_GRASS_BLOCK.get()),
                        BlockStateProvider.simple(AetherIIBlocks.AETHER_DIRT.get()),
                        BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get()),
                        new WeightedStateProvider(new WeightedList.Builder<BlockState>().add(Blocks.AIR.defaultBlockState(), 35).add(AetherIIBlocks.AMBROSIUM_ORE.get().defaultBlockState(), 3).add(AetherIIBlocks.GLINT_ORE.get().defaultBlockState(), 1).build()),
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.ENVIRONMENTAL_CRYSTAL_ISLAND),
                        ConstantFloat.of(6.0F),
                        ConstantInt.of(8),
                        ConstantFloat.of(0.15F),
                        ConstantFloat.of(0.15F),
                        configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.CRYSTALROOT),
                        Optional.of(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(HolyIslesConfiguredFeatures.ARCTIC_CRYSTAL_ISLAND_FLOWER_PATCH), BlockPredicateFilter.forPredicate(BlockPredicate.allOf(BlockPredicate.matchesTag(Vec3i.ZERO.below(), AetherIITags.Blocks.SUPPORTS_AETHER_PLANT), BlockPredicate.ONLY_IN_AIR_PREDICATE)))),
                        0.7F
                )
        );

        register(context, CLOUD_SEA, AetherIIFeatures.CLOUD_SEA.get(),
                new CloudSeaConfiguration(
                        new DensityFunctionProvider(
                                List.of(
                                        new DensityTest(AetherIIBlocks.BLUE_AERCLOUD.get().defaultBlockState(), -1.0, -0.3),
                                        new DensityTest(AetherIIBlocks.COLD_AERCLOUD.get().defaultBlockState(), -0.3, 0.45),
                                        new DensityTest(AetherIIBlocks.GREEN_AERCLOUD.get().defaultBlockState(), 0.45, 1.0)
                                ),
                                AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.CLOUD_SEA_PATTERN)
                        ),
                        BlockPredicate.anyOf(BlockPredicate.matchesTag(BlockTags.AIR), BlockPredicate.matchesBlocks(AetherIIBlocks.HESTVEIL.get())),
                        96,
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.CLOUD_SEA_NOISE),
                        10D,
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.CLOUD_SEA_Y_OFFSET),
                        15D
                ));
    }

    private static void bootstrapAir(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        WeightedList.Builder<BlockState> purpleAerclouds = new WeightedList.Builder<>();
        for (Direction direction : PurpleAercloudBlock.DIRECTIONS) {
            purpleAerclouds.add(AetherIIBlocks.PURPLE_AERCLOUD.get().defaultBlockState().setValue(PurpleAercloudBlock.FACING, direction), 1);
        }

        register(context, COLD_AERCLOUD, AetherIIFeatures.AERCLOUD.get(), new AercloudConfiguration(11, BlockStateProvider.simple(AetherIIBlocks.COLD_AERCLOUD.get().defaultBlockState())));
        register(context, GOLDEN_AERCLOUD, AetherIIFeatures.AERCLOUD.get(), new AercloudConfiguration(5, BlockStateProvider.simple(AetherIIBlocks.GOLDEN_AERCLOUD.get().defaultBlockState())));
        register(context, BLUE_AERCLOUD, AetherIIFeatures.AERCLOUD.get(), new AercloudConfiguration(7, BlockStateProvider.simple(AetherIIBlocks.BLUE_AERCLOUD.get().defaultBlockState())));
        register(context, GREEN_AERCLOUD, AetherIIFeatures.AERCLOUD.get(), new AercloudConfiguration(7, BlockStateProvider.simple(AetherIIBlocks.GREEN_AERCLOUD.get().defaultBlockState())));
        register(context, PURPLE_AERCLOUD, AetherIIFeatures.AERCLOUD.get(), new AercloudConfiguration(7, new WeightedStateProvider(purpleAerclouds)));
        register(context, PURPLE_AERCLOUD_SMALL, AetherIIFeatures.AERCLOUD.get(), new AercloudConfiguration(5, new WeightedStateProvider(purpleAerclouds)));
        register(context, STORM_AERCLOUD, AetherIIFeatures.AERCLOUD.get(), new AercloudConfiguration(8, BlockStateProvider.simple(AetherIIBlocks.STORM_AERCLOUD.get().defaultBlockState())));
    }

    private static void bootstrapStructure(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<DensityFunction> function = context.lookup(Registries.DENSITY_FUNCTION);

        register(
                context,
                BRYALINN_MOSS_STRUCTURE,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.STRUCTURE_MOSS_REPLACEABLES,
                        BlockStateProvider.simple(AetherIIBlocks.BRYALINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_CARPET_PATCH), 0.2F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_FLOWER_PATCH), 0.3F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.1F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.BRYALINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.35F
                )
        );
        register(
                context,
                SHAYELINN_MOSS_STRUCTURE,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.STRUCTURE_MOSS_REPLACEABLES,
                        BlockStateProvider.simple(AetherIIBlocks.SHAYELINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_CARPET_PATCH), 0.4F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.2F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.SHAYELINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.35F
                )
        );
        register(
                context,
                AMBRELINN_MOSS_STRUCTURE,
                Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.STRUCTURE_MOSS_REPLACEABLES,
                        BlockStateProvider.simple(AetherIIBlocks.AMBRELINN_MOSS_BLOCK.get()),
                        PlacementUtils.inlinePlaced(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_CARPET_PATCH), 0.4F),
                                new WeightedPlacedFeature(placedFeatures.getOrThrow(HolyIslesPlacedFeatures.VEGETATION_GRASS_PATCH), 0.2F)
                        ), placedFeatures.getOrThrow(HolyIslesPlacedFeatures.AMBRELINN_MOSS_VINES_PATCH))),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.35F,
                        5,
                        0.925F,
                        UniformInt.of(1, 4),
                        0.35F
                )
        );

        register(context, COLD_AERCLOUD_STRUCTURE, AetherIIFeatures.AERCLOUD.get(), new AercloudConfiguration(6, BlockStateProvider.simple(AetherIIBlocks.COLD_AERCLOUD.get().defaultBlockState())));

        register(context, PILE_RUBBLE, Feature.BLOCK_PILE, new BlockPileConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(AetherIIBlocks.HOLYSTONE.get().defaultBlockState(), 3)
                .add(AetherIIBlocks.FADED_HOLYSTONE_BRICKS.get().defaultBlockState(), 1)
                .build())));
        register(context, PILE_HOLYSTONE, Feature.BLOCK_PILE, new BlockPileConfiguration(BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get())));
        register(context, PILE_UNDERSHALE, Feature.BLOCK_PILE, new BlockPileConfiguration(BlockStateProvider.simple(AetherIIBlocks.UNDERSHALE.get())));
        register(context, PILE_AGIOSITE, Feature.BLOCK_PILE, new BlockPileConfiguration(BlockStateProvider.simple(AetherIIBlocks.AGIOSITE.get())));
        register(context, PILE_AMBROSIUM_ORE, Feature.BLOCK_PILE, new BlockPileConfiguration(BlockStateProvider.simple(AetherIIBlocks.AMBROSIUM_ORE.get())));
        register(context, PILE_FERROSITE, Feature.BLOCK_PILE, new BlockPileConfiguration(BlockStateProvider.simple(AetherIIBlocks.FERROSITE.get())));
        register(context, PILE_ICESTONE, Feature.BLOCK_PILE, new BlockPileConfiguration(BlockStateProvider.simple(AetherIIBlocks.ICESTONE.get())));
        register(context, PILE_ARCTIC_PACKED_ICE, Feature.BLOCK_PILE, new BlockPileConfiguration(BlockStateProvider.simple(AetherIIBlocks.ARCTIC_PACKED_ICE.get())));

        register(context, PILES_MATERIAL_DEPOSIT, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PILE_UNDERSHALE)), 0.4F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PILE_AGIOSITE)), 0.2F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PILE_AMBROSIUM_ORE)), 0.1F),
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PILE_FERROSITE)), 0.05F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PILE_HOLYSTONE))));

        register(context, PILES_COLD_STORAGE, Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(
                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PILE_ARCTIC_PACKED_ICE)), 0.25F)
        ), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(PILE_ICESTONE))));

        register(context, LARGE_SHELF_ROTSHROOM, AetherIIFeatures.LARGE_SHELF_MUSHROOM.get(), new LargeShelfMushroomConfiguration(BlockStateProvider.simple(AetherIIBlocks.SHELF_ROTSHROOM_SLAB.get()), 1, 2, 96));
        register(context, LARGE_SHELF_ROTSHROOM_UNDERGROUND, AetherIIFeatures.LARGE_SHELF_MUSHROOM.get(), new LargeShelfMushroomConfiguration(BlockStateProvider.simple(AetherIIBlocks.SHELF_ROTSHROOM_SLAB.get()), 1, 2, 0));
        register(context, ROTSHROOM_PATCH, Feature.SIMPLE_BLOCK, (
                new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(AetherIIBlocks.ROTSHROOM_CLUSTER.get().defaultBlockState(), 3)
                        .add(AetherIIBlocks.ROTSHROOM_TOADSTOOL.get().defaultBlockState(), 1)
                        .build())
                )
        ));

        register(context, COARSE_AETHER_DIRT_DUNGEON, Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.AETHER_GROUND_BLOCKS,
                        BlockStateProvider.simple(AetherIIBlocks.COARSE_AETHER_DIRT.get()),
                        PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ROTSHROOM_PATCH)),
                        CaveSurface.FLOOR,
                        ConstantInt.of(2),
                        0.4F,
                        6,
                        0.65F,
                        UniformInt.of(2, 4),
                        0.375F));

        register(context, UNDERGROWTH_VINE, Feature.BLOCK_COLUMN,
                new BlockColumnConfiguration(
                        List.of(
                                BlockColumnConfiguration.layer(
                                        new WeightedListInt(
                                                WeightedList.<IntProvider>builder()
                                                        .add(UniformInt.of(1, 5), 1)
                                                        .add(UniformInt.of(0, 2), 3)
                                                        .build()
                                        ),
                                        BlockStateProvider.simple(AetherIIBlocks.HANGING_UNDERGROWTH_PLANT.get())
                                ),
                                BlockColumnConfiguration.layer(ConstantInt.of(1), BlockStateProvider.simple(AetherIIBlocks.HANGING_UNDERGROWTH.get()))
                        ),
                        Direction.DOWN,
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        true));
        register(context, UNDERGROWTH_PATCH, Feature.VEGETATION_PATCH,
                new VegetationPatchConfiguration(
                        AetherIITags.Blocks.UNDERGROWTH_PATCH_GENERATES_ON,
                        BlockStateProvider.simple(AetherIIBlocks.UNDERGROWTH_LEAVES.get().defaultBlockState()),
                        PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(UNDERGROWTH_VINE)),
                        CaveSurface.CEILING, ConstantInt.of(1),
                        0.6F,
                        2,
                        1.0F,
                        UniformInt.of(2, 3),
                        0.6F));

        register(context, INFECTED_GUARDIAN_TREE_ENTRANCE_COVER, AetherIIFeatures.STRUCTURE_COVER.get(),
                new StructureCoverConfiguration(
                        BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get().defaultBlockState()),
                        BlockStateProvider.simple(AetherIIBlocks.UNDERSHALE.get().defaultBlockState()),
                        95,
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRUCTURES_STRUCTURE_COVER),
                        16.0F,
                        12,
                        0.0125F,
                        0.05F,
                        StructureCoverFeature.CalculationType.BOTTOM_TO_TOP
                ));
        register(context, INFECTED_GUARDIAN_TREE_STAIRCASE_COVER, AetherIIFeatures.STRUCTURE_COVER.get(),
                new StructureCoverConfiguration(
                        BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get().defaultBlockState()),
                        BlockStateProvider.simple(AetherIIBlocks.UNDERSHALE.get().defaultBlockState()),
                        95,
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRUCTURES_STRUCTURE_COVER),
                        16.0F,
                        20,
                        0.0125F,
                        0.05F,
                        StructureCoverFeature.CalculationType.BOTTOM_TO_TOP
                ));
        register(context, INFECTED_GUARDIAN_TREE_LOBBY_COVER, AetherIIFeatures.STRUCTURE_COVER.get(),
                new StructureCoverConfiguration(
                        BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get().defaultBlockState()),
                        BlockStateProvider.simple(AetherIIBlocks.UNDERSHALE.get().defaultBlockState()),
                        95,
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRUCTURES_STRUCTURE_COVER),
                        22.0F,
                        14,
                        0.0075F,
                        0.05F,
                        StructureCoverFeature.CalculationType.BOTTOM_TO_TOP
                ));
        register(context, INFECTED_GUARDIAN_TREE_BOSS_ROOM_COVER, AetherIIFeatures.STRUCTURE_COVER.get(),
                new StructureCoverConfiguration(
                        BlockStateProvider.simple(AetherIIBlocks.HOLYSTONE.get().defaultBlockState()),
                        BlockStateProvider.simple(AetherIIBlocks.UNDERSHALE.get().defaultBlockState()),
                        95,
                        AetherIIDensityFunctions.getFunction(function, AetherIIDensityFunctions.STRUCTURES_STRUCTURE_COVER),
                        24.0F,
                        28,
                        0.0075F,
                        0.05F,
                        StructureCoverFeature.CalculationType.BOTTOM_TO_TOP
                ));
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(AetherII.MODID, name));
    }

    private static void register(BootstrapContext<ConfiguredFeature<?, ?>> BootstrapContext, ResourceKey<ConfiguredFeature<?, ?>> resourceKey, Feature<NoneFeatureConfiguration> feature) {
        register(BootstrapContext, resourceKey, feature, FeatureConfiguration.NONE);
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}