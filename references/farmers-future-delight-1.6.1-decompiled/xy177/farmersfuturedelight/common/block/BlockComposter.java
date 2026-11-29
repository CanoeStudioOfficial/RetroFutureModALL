/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.CompostingRules;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStats;
import xy177.farmersfuturedelight.common.tile.TileEntityComposter;

public class BlockComposter
extends BlockContainer {
    public static final PropertyInteger LEVEL = PropertyInteger.func_177719_a((String)"level", (int)0, (int)8);
    private static final AxisAlignedBB BOTTOM = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.125, 1.0);
    private static final AxisAlignedBB[] SIDES = new AxisAlignedBB[]{new AxisAlignedBB(0.0, 0.125, 0.0, 0.125, 1.0, 1.0), new AxisAlignedBB(0.875, 0.125, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.125, 0.125, 0.0, 0.875, 1.0, 0.125), new AxisAlignedBB(0.125, 0.125, 0.875, 0.875, 1.0, 1.0)};

    public BlockComposter() {
        super(Material.field_151575_d);
        this.setRegistryName("farmers_future_delight", "composter");
        this.func_149663_c("farmers_future_delight.composter");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.6f);
        this.func_149752_b(0.2f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)LEVEL, (Comparable)Integer.valueOf(0)));
    }

    public TileEntity func_149915_a(World world, int metadata) {
        return new TileEntityComposter();
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return face == EnumFacing.DOWN ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> boxes, @Nullable Entity entity, boolean actualState) {
        BlockComposter.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)BOTTOM);
        for (AxisAlignedBB side : SIDES) {
            BlockComposter.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)side);
        }
    }

    @Nullable
    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        double height = (double)Math.max(2, Math.min(15, 1 + (Integer)state.func_177229_b((IProperty)LEVEL) * 2)) / 16.0;
        RayTraceResult closest = this.func_185503_a(pos, start, end, new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, height, 1.0));
        for (AxisAlignedBB side : SIDES) {
            RayTraceResult hit = this.func_185503_a(pos, start, end, side);
            if (hit == null || closest != null && !(start.func_72436_e(hit.field_72307_f) < start.func_72436_e(closest.field_72307_f))) continue;
            closest = hit;
        }
        return closest;
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        int level = (Integer)state.func_177229_b((IProperty)LEVEL);
        if (level == 8) {
            if (!world.field_72995_K) {
                BlockComposter.extract(world, pos, true);
                player.func_71029_a(FFDStats.COMPOSTER_INTERACTION);
            }
            return true;
        }
        ItemStack stack = player.func_184586_b(hand);
        CompostingRules.Rule rule = CompostingRules.find(stack);
        if (level < 8 && rule != null) {
            if (!world.field_72995_K && level < 7) {
                BlockComposter.insert(world, pos, rule);
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
                player.func_71029_a(FFDStats.COMPOSTER_INTERACTION);
            }
            return true;
        }
        return false;
    }

    public static boolean insert(World world, BlockPos pos, CompostingRules.Rule rule) {
        boolean success;
        IBlockState state = world.func_180495_p(pos);
        if (world.field_72995_K || !(state.func_177230_c() instanceof BlockComposter) || (Integer)state.func_177229_b((IProperty)LEVEL) >= 7 || rule == null) {
            return false;
        }
        int level = (Integer)state.func_177229_b((IProperty)LEVEL);
        boolean bl = success = level == 0 && rule.getChance() > 0.0 || world.field_73012_v.nextDouble() < rule.getChance();
        if (success) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)LEVEL, (Comparable)Integer.valueOf(level + 1)), 3);
            if (level + 1 == 7) {
                world.func_175684_a(pos, state.func_177230_c(), 20);
            }
        }
        world.func_175718_b(1500, pos, success ? 1 : 0);
        return success;
    }

    public static ItemStack extract(World world, BlockPos pos, boolean spawn) {
        IBlockState state = world.func_180495_p(pos);
        if (world.field_72995_K || !(state.func_177230_c() instanceof BlockComposter) || (Integer)state.func_177229_b((IProperty)LEVEL) != 8) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = new ItemStack(Items.field_151100_aR, 1, 15);
        world.func_180501_a(pos, state.func_177226_a((IProperty)LEVEL, (Comparable)Integer.valueOf(0)), 3);
        world.func_184133_a(null, pos, FFDSounds.COMPOSTER_EMPTY, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (spawn) {
            EntityItem item = new EntityItem(world, (double)pos.func_177958_n() + 0.15 + world.field_73012_v.nextDouble() * 0.7, (double)pos.func_177956_o() + 1.01, (double)pos.func_177952_p() + 0.15 + world.field_73012_v.nextDouble() * 0.7, result);
            item.func_174869_p();
            world.func_72838_d((Entity)item);
        }
        return result;
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        if ((Integer)state.func_177229_b((IProperty)LEVEL) == 7) {
            world.func_175684_a(pos, (Block)this, 20);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if ((Integer)state.func_177229_b((IProperty)LEVEL) == 7) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)LEVEL, (Comparable)Integer.valueOf(8)), 3);
            world.func_184133_a(null, pos, FFDSounds.COMPOSTER_READY, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        return (Integer)state.func_177229_b((IProperty)LEVEL);
    }

    public IBlockState func_176203_a(int metadata) {
        return this.func_176223_P().func_177226_a((IProperty)LEVEL, (Comparable)Integer.valueOf(Math.min(8, metadata & 0xF)));
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)LEVEL);
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{LEVEL});
    }
}

