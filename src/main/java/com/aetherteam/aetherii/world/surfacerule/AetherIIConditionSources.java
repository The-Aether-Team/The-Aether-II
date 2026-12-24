package com.aetherteam.aetherii.world.surfacerule;

import com.aetherteam.aetherii.AetherII;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AetherIIConditionSources {
    public static final DeferredRegister<MapCodec<? extends SurfaceRules.ConditionSource>> CONDITION_SOURCES = DeferredRegister.create(BuiltInRegistries.MATERIAL_CONDITION, AetherII.MODID);

    public static DeferredHolder<MapCodec<? extends SurfaceRules.ConditionSource>, MapCodec<UnderHeightmapConditionSource>> UNDER_HEIGHTMAP_CONDITION = CONDITION_SOURCES.register("under_heightmap_condition", UnderHeightmapConditionSource.KEY_CODEC::codec);
    public static DeferredHolder<MapCodec<? extends SurfaceRules.ConditionSource>, MapCodec<RandomDepthConditionSource>> RANDOM_DEPTH_CONDITION = CONDITION_SOURCES.register("random_depth_condition", RandomDepthConditionSource.KEY_CODEC::codec);
}
