package com.aetherteam.aetherii.world.ruletest;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTestType;

public class StripedPosRuleTest extends PosRuleTest {
    public static final MapCodec<StripedPosRuleTest> CODEC = MapCodec.unit(StripedPosRuleTest::new);

    public StripedPosRuleTest() { }

    public boolean test(BlockPos inTemplatePos, BlockPos worldPos, BlockPos worldReference, RandomSource random) {
        return worldPos.getY() % 2 == 0 || random.nextInt((int) Math.round(Math.sqrt(inTemplatePos.getCenter().length()))) == 0;
    }

    protected PosRuleTestType<?> getType() {
        return AetherIIPosRuleTests.STRIPED_TEST.get();
    }
}
