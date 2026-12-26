package com.teammoeg.steampowered.content.cogwheel;

import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;
import com.teammoeg.steampowered.block.SPBlockPartials;
import com.teammoeg.steampowered.registrate.SPBlocks;
import dev.engine_room.flywheel.api.model.Model;
import dev.engine_room.flywheel.api.visual.BlockEntityVisual;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.model.Models;
import net.minecraft.world.level.block.state.BlockState;

public class MetalCogwheelVisual
{
    public static BlockEntityVisual<MetalCogwheelBlockEntity> create(VisualizationContext context, MetalCogwheelBlockEntity blockEntity, float partialTick)
    {
        BlockState state = blockEntity.getBlockState();
        Model model;

        if (SPBlocks.BRONZE_COGWHEEL.is(state.getBlock()))
        {
            model = Models.partial(SPBlockPartials.BRONZE_COGWHEEL);
        } else if (SPBlocks.BRONZE_LARGE_COGWHEEL.is(state.getBlock()))
        {
            model = Models.partial(SPBlockPartials.BRONZE_LARGE_COGWHEEL);
        } else if (SPBlocks.CAST_IRON_COGWHEEL.is(state.getBlock()))
        {
            model = Models.partial(SPBlockPartials.CAST_IRON_COGWHEEL);
        } else if (SPBlocks.CAST_IRON_LARGE_COGWHEEL.is(state.getBlock()))
        {
            model = Models.partial(SPBlockPartials.CAST_IRON_LARGE_COGWHEEL);
        } else if (SPBlocks.STEEL_COGWHEEL.is(state.getBlock()))
        {
            model = Models.partial(SPBlockPartials.STEEL_COGWHEEL);
        } else if (SPBlocks.STEEL_LARGE_COGWHEEL.is(state.getBlock()))
        {
            model = Models.partial(SPBlockPartials.STEEL_LARGE_COGWHEEL);
        } else
        {
            throw new IllegalStateException("Unknown metal cogwheel: " + state);
        }

        return new SingleAxisRotatingVisual<>(context, blockEntity, partialTick, model);
    }
}
