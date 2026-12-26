package com.aetherteam.aetherii.data.resources.registries.pools;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

public class LakeRuinsPools {
    public static final ResourceKey<StructureTemplatePool> LAKE_RUINS = AetherIIPools.createKey("lake_ruins/ruins");

    public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
        HolderGetter<StructureTemplatePool> templatePools = context.lookup(Registries.TEMPLATE_POOL);
        Holder<StructureTemplatePool> fallback = templatePools.getOrThrow(Pools.EMPTY);

        context.register(LAKE_RUINS, new StructureTemplatePool(
                fallback,
                ImmutableList.of(
                        Pair.of(AetherIIPools.aetherPoolAquatic("lake_ruins/ruin_01"), 1),
                        Pair.of(AetherIIPools.aetherPoolAquatic("lake_ruins/ruin_02"), 1),
                        Pair.of(AetherIIPools.aetherPoolAquatic("lake_ruins/ruin_03"), 1),
                        Pair.of(AetherIIPools.aetherPoolAquatic("lake_ruins/ruin_04"), 1),
                        Pair.of(AetherIIPools.aetherPoolAquatic("lake_ruins/ruin_05"), 1),
                        Pair.of(AetherIIPools.aetherPoolAquatic("lake_ruins/ruin_06"), 1)
                ),
                StructureTemplatePool.Projection.RIGID)
        );
    }
}