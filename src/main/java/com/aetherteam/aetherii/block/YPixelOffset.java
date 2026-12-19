package com.aetherteam.aetherii.block;

import net.minecraft.world.level.block.state.BlockState;

public interface YPixelOffset {
    float getMaxYPixelOffset(BlockState state);

    float getMaxXOffset();
}
