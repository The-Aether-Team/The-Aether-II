package com.aetherteam.aetherii.world.feature;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.world.feature.configuration.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AetherIIFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(BuiltInRegistries.FEATURE, AetherII.MODID);

    public static DeferredHolder<Feature<?>, Feature<MergedConfiguration>> MERGED = FEATURES.register("merged", () -> new MergedFeature(MergedConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<SimpleBlockConfiguration>> AETHER_BLOCK = FEATURES.register("aether_block", () -> new AetherBlockFeature(SimpleBlockConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<AetherVegetationPatchConfiguration>> AETHER_VEGETATION_PATCH = FEATURES.register("aether_vegetation_patch", () -> new AetherVegetationPatchFeature(AetherVegetationPatchConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<HedgeConfiguration>> HEDGE = FEATURES.register("hedge", () -> new HedgeFeature(HedgeConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<AetherLakeConfiguration>> LAKE = FEATURES.register("lake", () -> new AetherLakeFeature(AetherLakeConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<NoiseLakeConfiguration>> NOISE_LAKE = FEATURES.register("noise_lake", () -> new NoiseLakeFeature(NoiseLakeConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<CoastConfiguration>> QUICKSOIL_COAST = FEATURES.register("quicksoil_coast", () -> new QuicksoilCoastFeature(CoastConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<CoastConfiguration>> FERROSITE_SAND_COAST = FEATURES.register("ferrosite_sand_coast", () -> new FerrositeSandCoastFeature(CoastConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<ArcticIceSpikeConfiguration>> ARCTIC_SPIKE_COAST = FEATURES.register("arctic_spike_coast", () -> new ArcticSpikeCoastFeature(ArcticIceSpikeConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<FerrositeSpikeConfiguration>> FERROSITE_SPIKE = FEATURES.register("ferrosite_spike", () -> new FerrositeSpikeFeature(FerrositeSpikeConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<FerrositePillarConfiguration>> FERROSITE_PILLAR = FEATURES.register("ferrosite_pillar", () -> new FerrositePillarFeature(FerrositePillarConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<ArcticIceSpikeConfiguration>> ARCTIC_SPIKE = FEATURES.register("arctic_spike", () -> new ArcticSpikeFeature(ArcticIceSpikeConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<MoaNestConfiguration>> MOA_NEST = FEATURES.register("moa_nest", () -> new MoaNestFeature(MoaNestConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ANIMAL_DEN = FEATURES.register("animal_den", () -> new AnimalDenFeature(NoneFeatureConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<SimpleBlockConfiguration>> ORANGE_TREE = FEATURES.register("orange_tree", () -> new OrangeTreeFeature(SimpleBlockConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BRETTL_PLANT = FEATURES.register("brettl_plant", () -> new BrettlPlantFeature(NoneFeatureConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<AercloudConfiguration>> AERCLOUD = FEATURES.register("aercloud", () -> new AercloudFeature(AercloudConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> FREEZE_TOP_LAYER_ARCTIC = FEATURES.register("freeze_top_layer_arctic", () -> new ArcticSnowAndFreezeFeature(NoneFeatureConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<CloudbedConfiguration>> CLOUDBED = FEATURES.register("cloudbed", () -> new CloudbedFeature(CloudbedConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<ProcessorOreConfiguration>> PROCESSOR_ORE = FEATURES.register("processor_ore", () -> new ProcessorOreFeature(ProcessorOreConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<OreConfiguration>> CORROBONITE_ORE = FEATURES.register("corrobonite_ore", () -> new CorroboniteOreFeature(OreConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<BoulderConfiguration>> BOULDER = FEATURES.register("boulder", () -> new BoulderFeature(BoulderConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<LoganRockConfiguration>> LOGAN_ROCK = FEATURES.register("logan_rock", () -> new LoganRockFeature(LoganRockConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<MossVinesConfiguration>> MOSS_VINES = FEATURES.register("moss_vines", () -> new MossVinesFeature(MossVinesConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<ArilumConfiguration>> ARILUM = FEATURES.register("arilum", () -> new ArilumFeature(ArilumConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<AlkahestPoolConfiguration>> ALKAHEST_POOL = FEATURES.register("alkahest_pool", () -> new AlkahestPoolFeature(AlkahestPoolConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<AlkahestNoiseLakeConfiguration>> ALKAHEST_NOISE_LAKE = FEATURES.register("alkahest_noise_lake", () -> new AlkahestNoiseLakeFeature(AlkahestNoiseLakeConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> HESTVEIL = FEATURES.register("hestveil", () -> new HestveilFeature(NoneFeatureConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<PointedStoneConfiguration>> POINTED_STONE = FEATURES.register("pointed_stone", () -> new PointedStoneFeature(PointedStoneConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<LargeSpeleothemConfiguration>> LARGE_SPELEOTHEM = FEATURES.register("large_speleothem", () -> new LargeSpeleothemFeature(LargeSpeleothemConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<CraterConfiguration>> CRATER = FEATURES.register("crater", () -> new CraterFeature(CraterConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<AetherFallenTreeConfiguration>> FALLEN_TREE = FEATURES.register("fallen_tree", () -> new AetherFallenTreeFeature(AetherFallenTreeConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> TREE_MOSS_COVER = FEATURES.register("tree_moss_cover", () -> new TreeMossCoverFeature(NoneFeatureConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<CrystalIslandConfiguration>> CRYSTAL_ISLAND = FEATURES.register("crystal_island", () -> new CrystalIslandFeature(CrystalIslandConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<BigMagneticShroomConfiguration>> SMALL_MAGNETIC_SHROOM = FEATURES.register("small_magnetic_shroom", () -> new SmallMagneticShroomFeature(BigMagneticShroomConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<BigMagneticShroomConfiguration>> HUGE_MAGNETIC_SHROOM = FEATURES.register("huge_magnetic_shroom", () -> new HugeMagneticShroomFeature(BigMagneticShroomConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<LargeShelfMushroomConfiguration>> LARGE_SHELF_MUSHROOM = FEATURES.register("large_shelf_mushroom", () -> new LargeShelfMushroom(LargeShelfMushroomConfiguration.CODEC));
    public static DeferredHolder<Feature<?>, Feature<StructureCoverConfiguration>> STRUCTURE_COVER = FEATURES.register("structure_cover", () -> new StructureCoverFeature(StructureCoverConfiguration.CODEC));
//    public static DeferredHolder<Feature<?>, Feature<InfectedPatchConfiguration>> INFECTED_PATCH = FEATURES.register("infected_patch", () -> new InfectedPatchFeature(InfectedPatchConfiguration.CODEC));
}