package com.aetherteam.aetherii.block.natural;

import com.aetherteam.aetherii.block.AetherIIBlockStateProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;

public class FacingCountFlowerBlock extends FacingFlowerBlock {
    public static final IntegerProperty AMOUNT = AetherIIBlockStateProperties.FLOWER_AMOUNT_THREE;
    public static final Map<Direction, VoxelShape> SHAPES_1 = Shapes.rotateHorizontal(Block.box(5.0F, 0.0F, 5.0F, 11.0F, 10.0F, 11.0F));
    public static final Map<Direction, VoxelShape> SHAPES_2 = Shapes.rotateHorizontal(Block.box(1.5F, 0.0F, 5.0F, 14.5F, 10.0F, 11.0F));
    public static final Map<Direction, VoxelShape> SHAPES_3 = Shapes.rotateHorizontal(Block.box(0.0F, 0.0F, 5.0F, 16.0F, 10.0F, 11.0F));

    public FacingCountFlowerBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(AMOUNT, 1));
    }

    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return (!context.isSecondaryUseActive() && context.getItemInHand().is(state.getBlock().asItem()) && state.getValue(AMOUNT) < 3) || super.canBeReplaced(state, context);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = context.getLevel().getBlockState(context.getClickedPos());
        return state.is(this) ? state.setValue(AMOUNT, Math.min(3, state.getValue(AMOUNT) + 1)) : this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction facing = state.getValue(FACING);
        Map<Direction, VoxelShape> shape = switch(state.getValue(AMOUNT)) {
            case 3 -> SHAPES_3;
            case 2 -> SHAPES_2;
            default -> SHAPES_1;
        };
        return this.getShape(state, level, pos, context, shape.get(facing).move(state.getOffset(pos)));
    }

    @Override
    public float getMaxXOffset() {
        return 0.15F;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(AMOUNT);
    }
}
