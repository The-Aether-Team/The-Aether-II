package com.aetherteam.aetherii.world.carvers;

import com.aetherteam.aetherii.AetherII;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.carver.CaveCarverConfiguration;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AetherIICarvers {
    public static final DeferredRegister<WorldCarver<?>> CARVERS = DeferredRegister.create(BuiltInRegistries.CARVER, AetherII.MODID);

    public static DeferredHolder<WorldCarver<?>, WorldCarver<CaveCarverConfiguration>> HOLY_ISLES = CARVERS.register("holy_isles", () -> new HolyIslesWorldCarver(CaveCarverConfiguration.CODEC));
}
