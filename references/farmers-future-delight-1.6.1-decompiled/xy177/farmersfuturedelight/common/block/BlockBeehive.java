/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.boss.EntityWither
 *  net.minecraft.entity.item.EntityMinecartTNT
 *  net.minecraft.entity.item.EntityTNTPrimed
 *  net.minecraft.entity.monster.EntityCreeper
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityWitherSkull
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.ReflectionHelper
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.tile.TileEntityBeehive;

public class BlockBeehive
extends Block {
    public static final PropertyDirection FACING = BlockHorizontal.field_185512_D;
    public static final PropertyInteger HONEY_LEVEL = PropertyInteger.func_177719_a((String)"honey_level", (int)0, (int)5);
    private final boolean naturalNest;

    public BlockBeehive(boolean naturalNest) {
        super(Material.field_151575_d);
        this.naturalNest = naturalNest;
        String name = naturalNest ? "bee_nest" : "beehive";
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(naturalNest ? 0.3f : 0.6f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)HONEY_LEVEL, (Comparable)Integer.valueOf(0)));
    }

    public boolean isNaturalNest() {
        return this.naturalNest;
    }

    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityBeehive();
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(meta & 3))).func_177226_a((IProperty)HONEY_LEVEL, (Comparable)Integer.valueOf(0));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b();
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{FACING, HONEY_LEVEL});
    }

    public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntityBeehive ? state.func_177226_a((IProperty)HONEY_LEVEL, (Comparable)Integer.valueOf(((TileEntityBeehive)tile).getHoneyLevel())) : state;
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO().func_176734_d()).func_177226_a((IProperty)HONEY_LEVEL, (Comparable)Integer.valueOf(0));
    }

    public void func_180633_a(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityBeehive) {
            ((TileEntityBeehive)tile).loadFromItem(stack);
        }
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntityBeehive && ((TileEntityBeehive)tile).harvest(player, hand);
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_180641_l(IBlockState blockState, World world, BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntityBeehive ? ((TileEntityBeehive)tile).getHoneyLevel() : ((Integer)blockState.func_177229_b((IProperty)HONEY_LEVEL)).intValue();
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        int honeyLevel;
        TileEntity tile = world.func_175625_s(pos);
        int n = honeyLevel = tile instanceof TileEntityBeehive ? ((TileEntityBeehive)tile).getHoneyLevel() : ((Integer)state.func_177229_b((IProperty)HONEY_LEVEL)).intValue();
        if (honeyLevel < 5 || random.nextFloat() < 0.3f) {
            return;
        }
        BlockPos below = pos.func_177977_b();
        IBlockState belowState = world.func_180495_p(below);
        if (belowState.func_185904_a().func_76224_d() || belowState.func_185917_h()) {
            return;
        }
        FarmerFutureDelight.proxy.spawnHoneyDripParticle(world, (double)pos.func_177958_n() + random.nextDouble(), (double)pos.func_177956_o() - 0.05, (double)pos.func_177952_p() + random.nextDouble());
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        super.func_189540_a(state, world, pos, blockIn, fromPos);
        if (world.field_72995_K) {
            return;
        }
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityBeehive && ((TileEntityBeehive)tile).isFireNearby()) {
            ((TileEntityBeehive)tile).releaseAll(TileEntityBeehive.ReleaseStatus.EMERGENCY, null);
        }
    }

    public void func_176208_a(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityBeehive) {
            TileEntityBeehive hive = (TileEntityBeehive)tile;
            ItemStack tool = player.func_184614_ca();
            if (player.field_71075_bZ.field_75098_d) {
                if (!(world.field_72995_K || !world.func_82736_K().func_82766_b("doTileDrops") || hive.isEmpty() && hive.getHoneyLevel() <= 0)) {
                    BlockBeehive.func_180635_a((World)world, (BlockPos)pos, (ItemStack)hive.createItemStack());
                }
                hive.preserveForSilkTouch();
            } else if (EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185306_r, (ItemStack)tool) > 0) {
                hive.preserveForSilkTouch();
            } else {
                hive.angerBees(player);
            }
        }
        super.func_176208_a(world, pos, state, player);
    }

    public void func_180657_a(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tile, ItemStack tool) {
        if (!world.field_72995_K && !player.field_71075_bZ.field_75098_d && tile instanceof TileEntityBeehive && EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185306_r, (ItemStack)tool) > 0) {
            TileEntityBeehive hive = (TileEntityBeehive)tile;
            if (this.naturalNest && hive.getOccupantCount() == 3 && player instanceof EntityPlayerMP) {
                FFDAdvancements.TOTAL_BEELOCATION.trigger((EntityPlayerMP)player);
            }
            BlockBeehive.func_180635_a((World)world, (BlockPos)pos, (ItemStack)hive.createItemStack(state));
            player.func_71029_a(StatList.func_188055_a((Block)this));
            player.func_71020_j(0.005f);
            return;
        }
        super.func_180657_a(world, player, pos, state, tile, tool);
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityBeehive) {
            TileEntityBeehive hive = (TileEntityBeehive)tile;
            boolean preserve = hive.consumePreserveOnBreak();
            boolean suppressRelease = hive.consumeSuppressReleaseOnBreak();
            if (!preserve && !suppressRelease) {
                hive.releaseAll(TileEntityBeehive.ReleaseStatus.EMERGENCY, null);
            }
        }
        super.func_180663_b(world, pos, state);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        TileEntity tile = world.func_175625_s(pos);
        if (!world.field_72995_K && tile instanceof TileEntityBeehive) {
            TileEntityBeehive hive = (TileEntityBeehive)tile;
            if (BlockBeehive.releasesBees(explosion)) {
                hive.releaseAll(TileEntityBeehive.ReleaseStatus.EMERGENCY, null);
            } else {
                hive.suppressReleaseOnBreak();
            }
            hive.angerNearbyBees();
        }
        super.onBlockExploded(world, pos, explosion);
    }

    private static boolean releasesBees(Explosion explosion) {
        Entity exploder;
        try {
            exploder = (Entity)ReflectionHelper.getPrivateValue(Explosion.class, (Object)explosion, (String)"exploder", (String)"field_77283_e");
        }
        catch (RuntimeException ignored) {
            return false;
        }
        return exploder instanceof EntityTNTPrimed || exploder instanceof EntityMinecartTNT || exploder instanceof EntityCreeper || exploder instanceof EntityWither || exploder instanceof EntityWitherSkull;
    }

    public Item func_180660_a(IBlockState state, Random rand, int fortune) {
        return this.naturalNest ? Items.field_190931_a : Item.func_150898_a((Block)this);
    }
}

