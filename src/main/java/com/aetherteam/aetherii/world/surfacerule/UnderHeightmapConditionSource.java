package com.aetherteam.aetherii.world.surfacerule;

import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.SurfaceRules;

public record UnderHeightmapConditionSource(Heightmap.Types heightmap) implements SurfaceRules.ConditionSource {
    public static final KeyDispatchDataCodec<UnderHeightmapConditionSource> KEY_CODEC = KeyDispatchDataCodec.of(RecordCodecBuilder.mapCodec((i) -> i.group(
            Heightmap.Types.CODEC.fieldOf("heightmap").forGetter(UnderHeightmapConditionSource::heightmap)
    ).apply(i, UnderHeightmapConditionSource::new)));

    @Override
    public SurfaceRules.Condition apply(SurfaceRules.Context ruleContext) {
        class UnderHeightmapCondition extends SurfaceRules.LazyYCondition {
            private UnderHeightmapCondition() {
                super(ruleContext);
            }

            protected boolean compute() {
                int height = this.context.chunk.getHeight(UnderHeightmapConditionSource.this.heightmap(), this.context.blockX, this.context.blockZ);
                return this.context.blockY < height;
            }
        }

        return new UnderHeightmapCondition();
    }

    @Override
    public KeyDispatchDataCodec<? extends SurfaceRules.ConditionSource> codec() {
        return KEY_CODEC;
    }
}
