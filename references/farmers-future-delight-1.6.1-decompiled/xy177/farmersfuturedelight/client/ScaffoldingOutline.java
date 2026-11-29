/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockFire
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.world.IBlockAccess
 *  net.minecraftforge.client.event.DrawBlockHighlightEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import net.minecraft.block.BlockFire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.block.BlockCandleCake;
import xy177.farmersfuturedelight.common.block.BlockScaffolding;
import xy177.farmersfuturedelight.core.FFDSoulFireHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class ScaffoldingOutline {
    private static final Map<List<AxisAlignedBB>, List<double[]>> EDGES = new HashMap<List<AxisAlignedBB>, List<double[]>>();

    private ScaffoldingOutline() {
    }

    @SubscribeEvent
    public static void draw(DrawBlockHighlightEvent event) {
        RayTraceResult target = event.getTarget();
        EntityPlayer player = event.getPlayer();
        if (target == null || target.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        BlockPos pos = target.func_178782_a();
        IBlockState state = player.field_70170_p.func_180495_p(pos);
        if (!(state.func_177230_c() instanceof BlockScaffolding || state.func_177230_c() instanceof BlockFire || state.func_177230_c() instanceof BlockCandleCake)) {
            return;
        }
        event.setCanceled(true);
        if (!player.field_70170_p.func_175723_af().func_177746_a(pos)) {
            return;
        }
        List<AxisAlignedBB> boxes = state.func_177230_c() instanceof BlockFire ? FFDSoulFireHooks.fireOutline(state, (IBlockAccess)player.field_70170_p, pos) : (state.func_177230_c() instanceof BlockCandleCake ? BlockCandleCake.outline() : ((BlockScaffolding)state.func_177230_c()).outline(state, (IBlockAccess)player.field_70170_p, pos, FarmerFutureDelight.proxy.isHoldingScaffolding()));
        List edges = EDGES.computeIfAbsent(boxes, ScaffoldingOutline::edges);
        double partial = event.getPartialTicks();
        double cameraX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partial;
        double cameraY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partial;
        double cameraZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partial;
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187441_d((float)2.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a((boolean)false);
        BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
        for (double[] edge : edges) {
            for (int vertex = 0; vertex < 2; ++vertex) {
                int offset = vertex * 3;
                buffer.func_181662_b((double)pos.func_177958_n() + edge[offset] - cameraX, (double)pos.func_177956_o() + edge[offset + 1] - cameraY, (double)pos.func_177952_p() + edge[offset + 2] - cameraZ).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
            }
        }
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179132_a((boolean)true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }

    private static List<double[]> edges(List<AxisAlignedBB> boxes) {
        int axis;
        ArrayList<double[]> result = new ArrayList<double[]>();
        ArrayList<Double[]> coordinates = new ArrayList<Double[]>();
        for (axis = 0; axis < 3; ++axis) {
            TreeSet<Double> values = new TreeSet<Double>();
            for (AxisAlignedBB box : boxes) {
                values.add(axis == 0 ? box.field_72340_a : (axis == 1 ? box.field_72338_b : box.field_72339_c));
                values.add(axis == 0 ? box.field_72336_d : (axis == 1 ? box.field_72337_e : box.field_72334_f));
            }
            coordinates.add(values.toArray(new Double[0]));
        }
        for (axis = 0; axis < 3; ++axis) {
            int across = (axis + 1) % 3;
            int around = (axis + 2) % 3;
            Double[] alongValues = (Double[])coordinates.get(axis);
            for (int along = 1; along < alongValues.length; ++along) {
                Double[] doubleArray = (Double[])coordinates.get(across);
                int n = doubleArray.length;
                for (int i = 0; i < n; ++i) {
                    double cross = doubleArray[i];
                    Double[] doubleArray2 = (Double[])coordinates.get(around);
                    int n2 = doubleArray2.length;
                    for (int j = 0; j < n2; ++j) {
                        double depth = doubleArray2[j];
                        int mask = 0;
                        block6: for (int corner = 0; corner < 4; ++corner) {
                            double[] sample = new double[3];
                            sample[axis] = (alongValues[along - 1] + alongValues[along]) * 0.5;
                            sample[across] = cross + (double)((corner & 1) == 0 ? -1 : 1) * 0.001;
                            sample[around] = depth + (double)((corner & 2) == 0 ? -1 : 1) * 0.001;
                            for (AxisAlignedBB box : boxes) {
                                if (!(box.field_72340_a < sample[0]) || !(sample[0] < box.field_72336_d) || !(box.field_72338_b < sample[1]) || !(sample[1] < box.field_72337_e) || !(box.field_72339_c < sample[2]) || !(sample[2] < box.field_72334_f)) continue;
                                mask |= 1 << corner;
                                continue block6;
                            }
                        }
                        if (mask == 0 || mask == 15 || mask == 3 || mask == 5 || mask == 10 || mask == 12) continue;
                        double[] edge = new double[6];
                        edge[axis] = alongValues[along - 1];
                        edge[axis + 3] = alongValues[along];
                        double d = cross;
                        edge[across + 3] = d;
                        edge[across] = d;
                        double d2 = depth;
                        edge[around + 3] = d2;
                        edge[around] = d2;
                        result.add(edge);
                    }
                }
            }
        }
        return result;
    }
}

