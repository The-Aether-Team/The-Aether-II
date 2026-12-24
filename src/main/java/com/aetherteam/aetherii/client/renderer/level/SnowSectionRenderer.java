package com.aetherteam.aetherii.client.renderer.level;

import com.aetherteam.aetherii.block.AetherIIBlocks;
import com.aetherteam.aetherii.block.natural.AetherGrassBlock;
import com.aetherteam.aetherii.block.natural.ArcticSnowLayerBlock;
import com.aetherteam.aetherii.block.natural.Snowable;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.event.AddSectionGeometryEvent;

public class SnowSectionRenderer implements AddSectionGeometryEvent.AdditionalSectionRenderer {
    private final BlockPos origin;

    public SnowSectionRenderer(BlockPos origin) {
        this.origin = origin;
    }

    @Override
    public void render(AddSectionGeometryEvent.SectionRenderingContext context) {
        ModelBlockRenderer blockRenderer = context.getBlockRenderer();
        BlockAndTintGetter region = context.getRegion();
        SectionPos sectionPos = SectionPos.of(this.origin);

        BlockQuadOutput quadOutput = (x, y, z, quad, instance) -> {
            VertexConsumer consumer = context.getOrCreateChunkBuffer(quad.materialInfo().layer());
            consumer.putBlockBakedQuad(x, y, z, quad, instance);
        };
        sectionPos.blocksInside().forEach(pos -> {
            BlockState state = region.getBlockState(pos);
            if (AetherGrassBlock.plantIsSnowed(state)) {
                BlockState snow = AetherIIBlocks.ARCTIC_SNOW.get().defaultBlockState().setValue(ArcticSnowLayerBlock.LAYERS, state.getValue(Snowable.SNOW_LAYERS));
                blockRenderer.tesselateBlock(
                        quadOutput,
                        SectionPos.sectionRelative(pos.getX()),
                        SectionPos.sectionRelative(pos.getY()),
                        SectionPos.sectionRelative(pos.getZ()),
                        region,
                        pos,
                        snow,
                        Minecraft.getInstance().getModelManager().getBlockStateModelSet().get(snow),
                        snow.getSeed(pos)
                );
            }
        });
    }
}
