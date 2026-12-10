package com.aetherteam.aetherii.data.resources.builders.worldgen.holyisles;

import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.world.feature.modifier.StructureBlacklistFilter;
import com.aetherteam.aetherii.world.feature.modifier.UndercloudBiomeFilter;
import com.google.common.collect.ImmutableList;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class HolyIslesPlacementBuilders {
    public static ImmutableList.Builder<PlacementModifier> treePlacementBase(PlacementModifier placement, ResourceKey<Biome> biomeException) {
        return ImmutableList.<PlacementModifier>builder()
                .add(placement)
                .add(InSquarePlacement.spread())
                .add(PlacementUtils.HEIGHTMAP_OCEAN_FLOOR)
                .add(SurfaceWaterDepthFilter.forMaxDepth(0))
                .add(new UndercloudBiomeFilter(biomeException));
    }

    public static List<PlacementModifier> treePlacement(PlacementModifier placement, ResourceKey<Biome> biomeException) {
        return treePlacementBase(placement, biomeException)
                .add(new StructureBlacklistFilter(AetherIITags.Structures.TREE_BLACKLIST_FILTER))
                .build();
    }

    public static List<PlacementModifier> commonOrePlacement(int count, PlacementModifier heightRange) {
        return orePlacement(CountPlacement.of(count), heightRange);
    }

    private static List<PlacementModifier> orePlacement(PlacementModifier count, PlacementModifier heightRange) {
        return List.of(count, InSquarePlacement.spread(), heightRange, SurfaceRelativeThresholdFilter.of(Heightmap.Types.OCEAN_FLOOR_WG, Integer.MIN_VALUE, -2), BiomeFilter.biome());
    }
}