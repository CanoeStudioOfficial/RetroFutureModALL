/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityMobSpawner
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.text.translation.I18n
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.item;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public final class ItemVanillaSpawnEgg
extends ItemMonsterPlacer {
    private final ResourceLocation entityType;

    public ItemVanillaSpawnEgg(String name, String legacyEntity, boolean inCreativeInventory) {
        this.entityType = new ResourceLocation("minecraft", legacyEntity);
        String path = name + "_spawn_egg";
        this.setRegistryName("farmers_future_delight", path);
        this.func_77655_b("farmers_future_delight." + path);
        this.func_77637_a(inCreativeInventory ? FFDCreativeTab.INSTANCE : null);
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this));
        }
    }

    public String func_77653_i(ItemStack stack) {
        return I18n.func_74838_a((String)(this.func_77657_g(stack) + ".name"));
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing face, float hitX, float hitY, float hitZ) {
        BlockPos target;
        ItemStack stack = player.func_184586_b(hand);
        IBlockState state = world.func_180495_p(pos);
        boolean offset = state.func_185890_d((IBlockAccess)world, pos) != Block.field_185506_k;
        BlockPos blockPos = target = offset ? pos.func_177972_a(face) : pos;
        if (!world.func_175660_a(player, pos) || !player.func_175151_a(target, face, stack)) {
            return EnumActionResult.FAIL;
        }
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityMobSpawner) {
            ((TileEntityMobSpawner)tile).func_145881_a().func_190894_a(this.entityType);
            tile.func_70296_d();
            world.func_184138_a(pos, state, state, 3);
        } else if (!this.spawn(world, player, stack, target, offset && face == EnumFacing.UP)) {
            return EnumActionResult.FAIL;
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        RayTraceResult hit = this.func_77621_a(world, player, true);
        if (hit == null || hit.field_72313_a != RayTraceResult.Type.BLOCK || !(world.func_180495_p(hit.func_178782_a()).func_177230_c() instanceof BlockLiquid)) {
            return new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        BlockPos pos = hit.func_178782_a();
        if (!world.func_175660_a(player, pos) || !player.func_175151_a(pos, hit.field_178784_b, stack)) {
            return new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (!world.field_72995_K) {
            if (!this.spawn(world, player, stack, pos, false)) {
                return new ActionResult(EnumActionResult.FAIL, (Object)stack);
            }
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            player.func_71029_a(StatList.func_188057_b((Item)this));
        }
        return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }

    public boolean spawn(World world, @Nullable EntityPlayer player, ItemStack stack, BlockPos pos, boolean adjustHeight) {
        Entity created = EntityList.func_188429_b((ResourceLocation)this.entityType, (World)world);
        if (!(created instanceof EntityLiving)) {
            return false;
        }
        EntityLiving entity = (EntityLiving)created;
        double x = (double)pos.func_177958_n() + 0.5;
        double y = (double)pos.func_177956_o() + (adjustHeight ? this.func_190909_a(world, pos) : 0.0);
        double z = (double)pos.func_177952_p() + 0.5;
        float yaw = MathHelper.func_76142_g((float)(world.field_73012_v.nextFloat() * 360.0f));
        entity.func_70012_b(x, y, z, yaw, 0.0f);
        entity.field_70759_as = yaw;
        entity.field_70761_aq = yaw;
        if (ForgeEventFactory.doSpecialSpawn((EntityLiving)entity, (World)world, (float)((float)x), (float)((float)y), (float)((float)z), null)) {
            return false;
        }
        entity.func_180482_a(world.func_175649_E(pos), null);
        if (stack.func_82837_s()) {
            entity.func_96094_a(stack.func_82833_r());
        }
        ItemVanillaSpawnEgg.func_185079_a((World)world, (EntityPlayer)player, (ItemStack)stack, (Entity)entity);
        if (!world.func_72838_d((Entity)entity)) {
            return false;
        }
        entity.func_70642_aH();
        return true;
    }
}

