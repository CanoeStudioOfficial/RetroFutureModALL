package com.canoestudio.retrofuturemccore.client;

import com.canoestudio.retrofuturemccore.api.fluid.WaterloggedBlockApi;
import com.canoestudio.retrofuturemccore.api.fluid.RetroFluidCompat;
import com.canoestudio.retrofuturemccore.client.model.WaterloggedPlantBakedModel;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroStoredFluidStates;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;

/** Client hooks used by the ASM transformer for universal water rendering. */
public final class RetroWaterloggedClientHooks {
    private RetroWaterloggedClientHooks() {
    }

    public static boolean canRenderWaterloggedLayer(boolean original, IBlockState state,
            BlockRenderLayer layer) {
        return original || layer == BlockRenderLayer.TRANSLUCENT
                && (WaterloggedBlockApi.isWaterlogged(state)
                        || RetroStoredFluidStates.mayContain(state.getBlock()));
    }

    public static IBlockState extendedWaterloggedRenderState(IBlockState state,
            IBlockAccess world, BlockPos pos) {
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT
                && !(RetroFluidCompat.isFluidloggedModPresent()
                        && WaterloggedBlockApi.getFluidForBlock(state.getBlock()) != null)
                ? WaterloggedBlockApi.getExtendedState(state, world, pos) : state;
    }

    public static boolean fluidSideVisible(boolean original, IBlockState state,
            IBlockAccess world, BlockPos pos, EnumFacing side) {
        Fluid fluid = FluidRegistry.lookupFluidForBlock(state.getBlock());
        return original && !(fluid != null
                && WaterloggedBlockApi.containsFluid(world, pos.offset(side), fluid));
    }

    public static boolean isWaterloggedSpecialRender(IBlockState state,
            IBlockAccess world, BlockPos pos) {
        return MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT
                && WaterloggedBlockApi.getFluidForBlock(state.getBlock()) == null
                && WaterloggedBlockApi.isWaterlogged(world, pos);
    }

    public static boolean renderWaterloggedSpecial(BlockRendererDispatcher renderer,
            IBlockState state, BlockPos pos, IBlockAccess world, BufferBuilder buffer) {
        boolean rendered = false;
        if (state.getRenderType() == EnumBlockRenderType.MODEL
                && state.getBlock().getBlockLayer() == BlockRenderLayer.TRANSLUCENT) {
            IBlockState actual = state.getActualState(world, pos);
            IBakedModel model = renderer.getModelForState(actual);
            if (model instanceof WaterloggedPlantBakedModel) {
                model = ((WaterloggedPlantBakedModel) model).getPlantModel();
            }
            rendered = renderer.getBlockModelRenderer().renderModel(world, model,
                    actual.getBlock().getExtendedState(actual, world, pos), pos, buffer, true);
        }
        IBlockState fluid = WaterloggedBlockApi.getFluidState(world, pos);
        return renderer.renderBlock(fluid, pos, world, buffer) || rendered;
    }
}
