package com.aetherteam.aetherii.data.generators.tags;

import com.aetherteam.aetherii.AetherII;
import com.aetherteam.aetherii.AetherIITags;
import com.aetherteam.aetherii.data.resources.registries.AetherIIStructures;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.StructureTagsProvider;

import java.util.concurrent.CompletableFuture;

public class AetherIIStructureTagData extends StructureTagsProvider {
    public AetherIIStructureTagData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, AetherII.MODID);
    }

    @SuppressWarnings("unchecked")
    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(AetherIITags.Structures.OUTPOSTS).add(
                AetherIIStructures.OUTPOST
        );
        this.tag(AetherIITags.Structures.CAMPS).add(
                AetherIIStructures.CAMP_HIGHFIELDS,
                AetherIIStructures.CAMP_MAGNETIC,
                AetherIIStructures.CAMP_ARCTIC
        );
        this.tag(AetherIITags.Structures.DUNGEONS).add(
                AetherIIStructures.SENTRY_RUINS,
                AetherIIStructures.INFECTED_GUARDIAN_TREE
        );
        this.tag(AetherIITags.Structures.WATCHTOWERS).add(
                AetherIIStructures.WATCHTOWER_HIGHFIELDS,
                AetherIIStructures.WATCHTOWER_MAGNETIC,
                AetherIIStructures.WATCHTOWER_ARCTIC
        );
        this.tag(AetherIITags.Structures.SURFACE_RUINS).add(
                AetherIIStructures.VERADEXIAN_RUINS_HIGHFIELDS,
                AetherIIStructures.VERADEXIAN_RUINS_MAGNETIC,
                AetherIIStructures.VERADEXIAN_RUINS_ARCTIC,
                AetherIIStructures.VERADEXIAN_LIBRARY_TEMPERATE,
                AetherIIStructures.VERADEXIAN_LIBRARY_ARCTIC
        );

        this.tag(AetherIITags.Structures.TREE_BLACKLIST_FILTER).addTags(
                AetherIITags.Structures.CAMPS
        );
        this.tag(AetherIITags.Structures.ALKAHEST_POOL_BLACKLIST_FILTER).addTags(
                AetherIITags.Structures.DUNGEONS
        );
        this.tag(AetherIITags.Structures.COAST_BLACKLIST_FILTER).add(
                AetherIIStructures.SENTRY_RUINS
        );
        this.tag(AetherIITags.Structures.FERROSITE_SPIKE_BLACKLIST_FILTER).addTags(
                AetherIITags.Structures.OUTPOSTS,
                AetherIITags.Structures.CAMPS,
                AetherIITags.Structures.WATCHTOWERS
        );
        this.tag(AetherIITags.Structures.ARCTIC_ICE_SPIKE_BLACKLIST_FILTER).addTags(
                AetherIITags.Structures.OUTPOSTS,
                AetherIITags.Structures.CAMPS,
                AetherIITags.Structures.WATCHTOWERS
        );
        this.tag(AetherIITags.Structures.CRYSTAL_ISLAND_BLACKLIST_FILTER).addTags(
                AetherIITags.Structures.DUNGEONS
        );
        this.tag(AetherIITags.Structures.AERCLOUD_BLACKLIST_FILTER).addTags(
                AetherIITags.Structures.DUNGEONS
        );

        this.tag(AetherIITags.Structures.ON_VERADEXIAN_RUINS_EXPLORER_MAPS).add(
                AetherIIStructures.VERADEXIAN_RUINS_HIGHFIELDS,
                AetherIIStructures.VERADEXIAN_RUINS_MAGNETIC,
                AetherIIStructures.VERADEXIAN_RUINS_ARCTIC
        );
        this.tag(AetherIITags.Structures.ON_VERADEXIAN_LIBRARY_EXPLORER_MAPS).add(
                AetherIIStructures.VERADEXIAN_LIBRARY_TEMPERATE,
                AetherIIStructures.VERADEXIAN_LIBRARY_ARCTIC
        );
        this.tag(AetherIITags.Structures.ON_UNDERCLOUD_MINESHAFT_EXPLORER_MAPS).add(
                AetherIIStructures.UNDERCLOUD_MINESHAFT
        );
    }
}