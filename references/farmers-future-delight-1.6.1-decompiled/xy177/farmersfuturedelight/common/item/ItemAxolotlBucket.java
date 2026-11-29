/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.ItemBucket
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.registry.EntityEntry
 */
package xy177.farmersfuturedelight.common.item;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityEntry;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.entity.EntityAxolotl;
import xy177.farmersfuturedelight.common.item.FFDAquaticBucketPlacement;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class ItemAxolotlBucket
extends ItemBucket {
    public ItemAxolotlBucket() {
        super((Block)Blocks.field_150358_i);
        this.func_77625_d(1);
        this.func_77642_a(Items.field_151133_ar);
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack original = player.func_184586_b(hand).func_77946_l();
        RayTraceResult hit = this.func_77621_a(world, player, false);
        FFDAquaticBucketPlacement.PlacementResult placement = FFDAquaticBucketPlacement.empty(this, world, player, hand, hit, FFDSounds.BUCKET_EMPTY_AXOLOTL, SoundCategory.BLOCKS);
        if (placement.action.func_188397_a() == EnumActionResult.SUCCESS && placement.spawnPos != null && !world.field_72995_K) {
            ItemAxolotlBucket.spawnAxolotl(world, placement.spawnPos, original);
        }
        return placement.action;
    }

    public static boolean spawnAxolotl(World world, BlockPos pos, ItemStack bucket) {
        EntityAxolotl axolotl;
        if (FFDEntities.isLocalAxolotlEnabled()) {
            axolotl = new EntityAxolotl(world);
        } else {
            EntityEntry external = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.AXOLOTL, "axolotl");
            Object object = axolotl = external == null ? null : external.newInstance(world);
        }
        if (axolotl == null) {
            return false;
        }
        axolotl.func_70012_b((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.1, (double)pos.func_177952_p() + 0.5, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
        if (axolotl instanceof EntityLiving) {
            ((EntityLiving)axolotl).func_180482_a(world.func_175649_E(pos), null);
        }
        if (axolotl instanceof EntityAxolotl) {
            axolotl.readFromBucket(bucket);
        }
        if (axolotl instanceof EntityLiving) {
            ((EntityLiving)axolotl).func_110163_bv();
        }
        return world.func_72838_d((Entity)axolotl);
    }

    public boolean func_180616_a(@Nullable EntityPlayer player, World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        Material material = state.func_185904_a();
        boolean nonSolid = !material.func_76220_a();
        boolean replaceable = state.func_177230_c().func_176200_f((IBlockAccess)world, pos);
        if (!(world.func_175623_d(pos) || nonSolid || replaceable)) {
            return false;
        }
        if (world.field_73011_w.func_177500_n()) {
            world.func_184133_a(player, pos, SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 0.5f, 2.6f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.8f);
            for (int i = 0; i < 8; ++i) {
                world.func_175688_a(EnumParticleTypes.SMOKE_LARGE, (double)pos.func_177958_n() + Math.random(), (double)pos.func_177956_o() + Math.random(), (double)pos.func_177952_p() + Math.random(), 0.0, 0.0, 0.0, new int[0]);
            }
            return true;
        }
        if (!world.field_72995_K && (nonSolid || replaceable) && !material.func_76224_d()) {
            world.func_175655_b(pos, true);
        }
        world.func_184133_a(player, pos, FFDSounds.BUCKET_EMPTY_AXOLOTL, SoundCategory.BLOCKS, 1.0f, 1.0f);
        world.func_180501_a(pos, Blocks.field_150358_i.func_176223_P(), 11);
        return true;
    }
}

