package com.aetherteam.aetherii.world.feature.modifier;

import com.aetherteam.aetherii.AetherII;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AetherIIPlacementModifierTypes {
    public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIER_TYPES = DeferredRegister.create(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE, AetherII.MODID);

    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<StructureBlacklistFilter>> STRUCTURE_BLACKLIST_FILTER = PLACEMENT_MODIFIER_TYPES.register("structure_blacklist_filter", () -> () -> StructureBlacklistFilter.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<ElevationFilter>> ELEVATION_FILTER = PLACEMENT_MODIFIER_TYPES.register("elevation_filter", () -> () -> ElevationFilter.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<UndercloudBiomeFilter>> UNDERCLOUD_BIOME_FILTER = PLACEMENT_MODIFIER_TYPES.register("undercloud_biome_filter", () -> () -> UndercloudBiomeFilter.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<NormalNoiseFilter>> NORMAL_NOISE_FILTER = PLACEMENT_MODIFIER_TYPES.register("normal_noise_filter", () -> () -> NormalNoiseFilter.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<CarverNoiseFilter>> CARVER_NOISE_FILTER = PLACEMENT_MODIFIER_TYPES.register("carver_noise_filter", () -> () -> CarverNoiseFilter.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<RouterNoiseFilter>> ROUTER_NOISE_FILTER = PLACEMENT_MODIFIER_TYPES.register("router_noise_filter", () -> () -> RouterNoiseFilter.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<HeightmapRelativePlacement>> HEIGHTMAP_RELATIVE_PLACEMENT = PLACEMENT_MODIFIER_TYPES.register("heightmap_relative_placement", () -> () -> HeightmapRelativePlacement.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<ImprovedLayerPlacementModifier>> IMPROVED_LAYER_PLACEMENT = PLACEMENT_MODIFIER_TYPES.register("improved_layer_placement", () -> () -> ImprovedLayerPlacementModifier.CODEC);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<ElevationBasedCountPlacement>> ELEVATION_BASED_COUNT_PLACEMENT = PLACEMENT_MODIFIER_TYPES.register("elevation_based_count_placement", () -> () -> ElevationBasedCountPlacement.CODEC);
}
