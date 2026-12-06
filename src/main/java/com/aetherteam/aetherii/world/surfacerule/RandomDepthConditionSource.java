package com.aetherteam.aetherii.world.surfacerule;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public record RandomDepthConditionSource(Identifier randomName, int offset, boolean addSurfaceDepth, int secondaryDepthRange, int randomDepthRange, CaveSurface surfaceType) implements SurfaceRules.ConditionSource {
    public static final KeyDispatchDataCodec<RandomDepthConditionSource> KEY_CODEC = KeyDispatchDataCodec.of(RecordCodecBuilder.mapCodec((i) -> i.group(
            Identifier.CODEC.fieldOf("random_name").forGetter(RandomDepthConditionSource::randomName),
            Codec.INT.fieldOf("offset").forGetter(RandomDepthConditionSource::offset),
            Codec.BOOL.fieldOf("add_surface_depth").forGetter(RandomDepthConditionSource::addSurfaceDepth),
            Codec.INT.fieldOf("secondary_depth_range").forGetter(RandomDepthConditionSource::secondaryDepthRange),
            Codec.INT.fieldOf("random_depth_range").forGetter(RandomDepthConditionSource::randomDepthRange),
            CaveSurface.CODEC.fieldOf("surface_type").forGetter(RandomDepthConditionSource::surfaceType)
    ).apply(i, RandomDepthConditionSource::new)));

    @Override
    public SurfaceRules.Condition apply(SurfaceRules.Context ruleContext) {
        final boolean ceiling = this.surfaceType == CaveSurface.CEILING;
        final PositionalRandomFactory randomFactory = ruleContext.randomState.getOrCreateRandomFactory(this.randomName());

        class RandomDepthCondition extends SurfaceRules.LazyYCondition {
            private RandomDepthCondition() {
                super(ruleContext);
            }

            protected boolean compute() {
                int stoneDepth = ceiling ? this.context.stoneDepthBelow : this.context.stoneDepthAbove;
                int surfaceDepth = RandomDepthConditionSource.this.addSurfaceDepth ? this.context.surfaceDepth : 0;
                int secondarySurfaceDepth = RandomDepthConditionSource.this.secondaryDepthRange == 0 ? 0 : (int) Mth.map(this.context.getSurfaceSecondary(), -1.0F, 1.0F, 0.0F, RandomDepthConditionSource.this.secondaryDepthRange);
                RandomSource random = randomFactory.at(this.context.blockX, this.context.blockY, this.context.blockZ);
                return stoneDepth <= 1 + RandomDepthConditionSource.this.offset + surfaceDepth + secondarySurfaceDepth + random.nextInt(RandomDepthConditionSource.this.randomDepthRange);
            }
        }

        return new RandomDepthCondition();
    }

    @Override
    public KeyDispatchDataCodec<? extends SurfaceRules.ConditionSource> codec() {
        return KEY_CODEC;
    }
}