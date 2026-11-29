/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.FFDBubbleColumnEvents;
import xy177.farmersfuturedelight.common.block.BlockBubbleColumn;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class FFDClientBubbleColumnHooks {
    private static EntityPlayerSP lastPlayer;
    private static boolean wasInBubbleColumn;

    private FFDClientBubbleColumnHooks() {
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        boolean firstTick;
        Minecraft mc = Minecraft.func_71410_x();
        if (event.phase != TickEvent.Phase.END || mc.func_147113_T()) {
            return;
        }
        EntityPlayerSP player = mc.field_71439_g;
        boolean bl = firstTick = player != lastPlayer;
        if (firstTick || player == null) {
            wasInBubbleColumn = false;
            lastPlayer = player;
        }
        if (player == null || mc.field_71441_e == null) {
            return;
        }
        AxisAlignedBB box = player.func_174813_aQ().func_72314_b(0.0, (double)-0.4f, 0.0).func_186664_h(1.0E-6);
        IBlockState column = null;
        BlockPos min = new BlockPos(box.field_72340_a, box.field_72338_b, box.field_72339_c);
        BlockPos max = new BlockPos(box.field_72336_d, box.field_72337_e, box.field_72334_f);
        if (player.field_70170_p.func_175707_a(min, max)) {
            for (BlockPos pos : BlockPos.func_177980_a((BlockPos)min, (BlockPos)max)) {
                IBlockState state = player.field_70170_p.func_180495_p(pos);
                if (!(state.func_177230_c() instanceof BlockBubbleColumn)) continue;
                column = state;
                break;
            }
        }
        if (!(column == null || wasInBubbleColumn || firstTick || player.func_175149_v())) {
            player.func_184185_a((Boolean)column.func_177229_b((IProperty)BlockBubbleColumn.DRAG) != false ? FFDSounds.BUBBLE_COLUMN_WHIRLPOOL_INSIDE : FFDSounds.BUBBLE_COLUMN_UPWARDS_INSIDE, 1.0f, 1.0f);
        }
        wasInBubbleColumn = column != null;
    }

    public static void applyBoatRotation(EntityBoat boat, float partialTicks) {
        float angle = FFDBubbleColumnEvents.getBoatBubbleAngle(boat, partialTicks);
        if (angle != 0.0f) {
            GlStateManager.func_179114_b((float)angle, (float)1.0f, (float)0.0f, (float)1.0f);
        }
    }
}

