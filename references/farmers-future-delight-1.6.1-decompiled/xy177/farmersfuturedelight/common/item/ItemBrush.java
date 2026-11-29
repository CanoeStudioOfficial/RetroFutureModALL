/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EntitySelectors
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockSuspiciousSediment;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntityBrushable;

public final class ItemBrush
extends Item {
    public static final int CYCLE = 10;
    private static final int USE_DURATION = 200;

    public ItemBrush() {
        this.func_77625_d(1);
        this.func_77656_e(64);
        this.func_185043_a(new ResourceLocation("use_cycle"), (stack, world, entity) -> entity != null && entity.func_184587_cr() && entity.func_184607_cu() == stack ? (float)((200 - entity.func_184605_cv()) % 10) / 10.0f : 0.0f);
    }

    public int func_77626_a(ItemStack stack) {
        return 200;
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        return new ActionResult(EnumActionResult.PASS, (Object)player.func_184586_b(hand));
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
        RayTraceResult hit = ItemBrush.target(player);
        if (hit == null || !pos.equals((Object)hit.func_178782_a())) {
            return EnumActionResult.PASS;
        }
        player.func_184598_c(hand);
        return EnumActionResult.SUCCESS;
    }

    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.func_77973_b() != newStack.func_77973_b();
    }

    public void onUsingTick(ItemStack stack, EntityLivingBase user, int ticksRemaining) {
        if (!(user instanceof EntityPlayer) || ticksRemaining < 0) {
            user.func_184597_cx();
            return;
        }
        EntityPlayer player = (EntityPlayer)user;
        RayTraceResult hit = ItemBrush.target(player);
        if (hit == null) {
            player.func_184602_cy();
            return;
        }
        if ((200 - ticksRemaining + 1) % 10 != 5) {
            return;
        }
        World world = player.field_70170_p;
        BlockPos pos = hit.func_178782_a();
        IBlockState state = world.func_180495_p(pos);
        Block block = state.func_177230_c();
        SoundEvent sound = block instanceof BlockSuspiciousSediment ? ((BlockSuspiciousSediment)block).brushSound() : FFDSounds.BRUSH_GENERIC;
        world.func_184133_a(player, pos, sound, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (world.field_72995_K) {
            if (state.func_185901_i() != EnumBlockRenderType.INVISIBLE) {
                ItemBrush.dust(player, hit, state);
            }
        } else {
            TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileEntityBrushable && ((TileEntityBrushable)tile).brush(player, hit.field_178784_b)) {
                stack.func_77972_a(1, (EntityLivingBase)player);
            }
        }
    }

    @Nullable
    private static RayTraceResult target(EntityPlayer player) {
        Vec3d eye = player.func_174824_e(1.0f);
        Vec3d look = player.func_70676_i(1.0f);
        double reach = player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e();
        Vec3d range = look.func_186678_a(player.field_71075_bZ.field_75098_d ? reach : Math.max(0.0, reach - 0.5));
        Vec3d end = eye.func_178787_e(range);
        RayTraceResult block = player.field_70170_p.func_147447_a(eye, end, false, true, false);
        if (block == null || block.field_72313_a != RayTraceResult.Type.BLOCK) {
            return null;
        }
        for (Entity entity : player.field_70170_p.func_175674_a((Entity)player, player.func_174813_aQ().func_72321_a(range.field_72450_a, range.field_72448_b, range.field_72449_c).func_186662_g(1.0), candidate -> EntitySelectors.field_180132_d.apply(candidate) && candidate.func_70067_L())) {
            AxisAlignedBB bounds;
            if (entity == player.func_184187_bx() && !entity.canRiderInteract() || !(bounds = entity.func_174813_aQ().func_186662_g((double)entity.func_70111_Y())).func_72318_a(eye) && bounds.func_72327_a(eye, block.field_72307_f) == null) continue;
            return null;
        }
        return block;
    }

    private static void dust(EntityPlayer player, RayTraceResult hit, IBlockState state) {
        Vec3d look = player.func_70676_i(0.0f);
        EnumFacing side = hit.field_178784_b;
        double spreadX = look.field_72449_c;
        double spreadZ = -look.field_72450_a;
        if (side.func_176740_k() == EnumFacing.Axis.Z) {
            spreadX = -side.func_82599_e();
            spreadZ = 0.1 * (double)side.func_82599_e();
        } else if (side.func_176740_k() == EnumFacing.Axis.X) {
            spreadX = 0.1 * (double)side.func_82601_c();
            spreadZ = side.func_82601_c();
        }
        EnumHandSide arm = player.func_184600_cs() == EnumHand.MAIN_HAND ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
        int sign = arm == EnumHandSide.RIGHT ? 1 : -1;
        World world = player.field_70170_p;
        Vec3d location = hit.field_72307_f;
        int count = 7 + world.field_73012_v.nextInt(5);
        for (int particle = 0; particle < count; ++particle) {
            world.func_175688_a(EnumParticleTypes.BLOCK_CRACK, location.field_72450_a - (side == EnumFacing.WEST ? 1.0E-6 : 0.0), location.field_72448_b, location.field_72449_c - (side == EnumFacing.NORTH ? 1.0E-6 : 0.0), spreadX * (double)sign * 3.0 * world.field_73012_v.nextDouble(), 0.0, spreadZ * (double)sign * 3.0 * world.field_73012_v.nextDouble(), new int[]{Block.func_176210_f((IBlockState)state)});
        }
    }
}

