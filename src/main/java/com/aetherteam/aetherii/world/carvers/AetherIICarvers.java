package com.aetherteam.aetherii.world.carvers;

import com.aetherteam.aetherii.AetherII;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AetherIICarvers {
    public static final DeferredRegister<WorldCarver<?>> CARVERS = DeferredRegister.create(BuiltInRegistries.CARVER, AetherII.MODID);

    public static DeferredHolder<WorldCarver<?>, WorldCarver<HolyIslesCarverConfiguration>> HOLY_ISLES = CARVERS.register("holy_isles", () -> new HolyIslesWorldCarver(HolyIslesCarverConfiguration.CODEC));
    public static DeferredHolder<WorldCarver<?>, WorldCarver<LakeCarverConfiguration>> LAKE = CARVERS.register("lake", () -> new LakeWorldCarver(LakeCarverConfiguration.CODEC));
}
