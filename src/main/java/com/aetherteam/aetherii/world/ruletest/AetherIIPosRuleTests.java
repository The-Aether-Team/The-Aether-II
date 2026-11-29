package com.aetherteam.aetherii.world.ruletest;

import com.aetherteam.aetherii.AetherII;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTestType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AetherIIPosRuleTests {
    public static final DeferredRegister<PosRuleTestType<? extends PosRuleTest>> POS_RULE_TESTS = DeferredRegister.create(BuiltInRegistries.POS_RULE_TEST, AetherII.MODID);

    public static DeferredHolder<PosRuleTestType<?>, PosRuleTestType<StripedPosRuleTest>> STRIPED_TEST = POS_RULE_TESTS.register("striped_test", () -> () -> StripedPosRuleTest.CODEC);
}
