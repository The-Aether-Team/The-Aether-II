package com.aetherteam.aetherii.block.natural;

import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.block.YPixelOffset;
import com.aetherteam.aetherii.mixin.wrappers.common.BlockBehaviourPropertiesWrapper;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;

public class AetherTallFlowerBlock extends TallFlowerBlock implements YPixelOffset {
    public AetherTallFlowerBlock(Properties properties) {
        super(((BlockBehaviourPropertiesWrapper) properties).aether_ii$offsetFunction(AetherIIBlocks.XYZ_PIXEL));
    }

    @Override
    public float getMaxYPixelOffset(BlockState state) {
        return 0.0625F;
    }

    @Override
    public float getMaxXOffset() {
        return super.getMaxHorizontalOffset();
    }
}
