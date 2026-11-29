/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryHelper
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemHoe
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemSword
 *  net.minecraft.item.ItemTool
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.common.property.ExtendedBlockState
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.event.entity.ProjectileImpactEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.block;

import com.google.common.base.Predicate;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Mirror;
import net.minecraft.util.NonNullList;
import net.minecraft.util.Rotation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntityDecoratedPot;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class BlockDecoratedPot
extends BlockContainer
implements IWaterloggableBlock {
    public static final PropertyDirection FACING = PropertyDirection.func_177712_a((String)"facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    public static final PropertyBool CRACKED = PropertyBool.func_177716_a((String)"cracked");
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 1.0, 0.9375);

    public BlockDecoratedPot() {
        super(Material.field_151576_e);
        this.setRegistryName("farmers_future_delight", "decorated_pot");
        this.func_149663_c("farmers_future_delight.decorated_pot");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149672_a(FFDSounds.DECORATED_POT);
        this.func_149711_c(0.0f);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)CRACKED, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
    }

    public TileEntity func_149915_a(World world, int meta) {
        return new TileEntityDecoratedPot();
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing face, float hitX, float hitY, float hitZ) {
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityDecoratedPot)) {
            return false;
        }
        if (!world.field_72995_K) {
            TileEntityDecoratedPot pot = (TileEntityDecoratedPot)tile;
            ItemStack held = player.func_184586_b(hand);
            boolean inserted = pot.insert(held);
            pot.wobble(inserted);
            if (inserted) {
                player.func_71029_a(StatList.func_188057_b((Item)held.func_77973_b()));
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
                world.func_184133_a(null, pos, FFDSounds.DECORATED_POT_INSERT, SoundCategory.BLOCKS, 1.0f, 0.7f + 0.5f * pot.fullness());
                ((WorldServer)world).func_175739_a(EnumParticleTypes.SMOKE_NORMAL, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 1.2, (double)pos.func_177952_p() + 0.5, 7, 0.0, 0.0, 0.0, 0.0, new int[0]);
            } else {
                world.func_184133_a(null, pos, FFDSounds.DECORATED_POT_INSERT_FAIL, SoundCategory.BLOCKS, 1.0f, 1.0f);
            }
            FFDVibrations.emit(world, FFDVibrations.Event.BLOCK_CHANGE, pos, (Entity)player, state);
        }
        return true;
    }

    public void func_180633_a(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        if (!world.field_72995_K && stack.func_179543_a("BlockEntityTag") != null) {
            world.func_184138_a(pos, state, state, 2);
        }
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntityDecoratedPot ? ((TileEntityDecoratedPot)tile).comparatorPower() : 0;
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        TileEntity tile = world.func_175625_s(pos);
        if (((Boolean)state.func_177229_b((IProperty)CRACKED)).booleanValue()) {
            if (tile instanceof TileEntityDecoratedPot) {
                for (ItemStack side : ((TileEntityDecoratedPot)tile).getDecorations()) {
                    drops.add((Object)(side.func_190926_b() ? new ItemStack(Items.field_151118_aC) : side.func_77946_l()));
                }
            } else {
                drops.add((Object)new ItemStack(Items.field_151118_aC, 4));
            }
        } else if (tile instanceof TileEntityDecoratedPot) {
            drops.add((Object)TileEntityDecoratedPot.createStack(((TileEntityDecoratedPot)tile).getDecorations()));
        } else {
            drops.add((Object)new ItemStack(FFDItems.DECORATED_POT));
        }
    }

    public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player) {
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntityDecoratedPot ? TileEntityDecoratedPot.createStack(((TileEntityDecoratedPot)tile).getDecorations()) : new ItemStack(FFDItems.DECORATED_POT);
    }

    public boolean canHarvestBlock(IBlockAccess world, BlockPos pos, EntityPlayer player) {
        return true;
    }

    protected boolean func_149700_E() {
        return false;
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return willHarvest || WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void func_180657_a(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tile, ItemStack tool) {
        if (!world.field_72995_K && BlockDecoratedPot.shatters(tool)) {
            state = state.func_177226_a((IProperty)CRACKED, (Comparable)Boolean.valueOf(true));
            world.func_184133_a(null, pos, FFDSounds.DECORATED_POT_SHATTER, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        super.func_180657_a(world, player, pos, state, tile, tool);
        if (world.func_180495_p(pos).func_177230_c() == this) {
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        }
    }

    private static boolean shatters(ItemStack tool) {
        Item item = tool.func_77973_b();
        return (item instanceof ItemTool || item instanceof ItemSword || item instanceof ItemHoe || FFDItems.isTridentStack(tool)) && EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185306_r, (ItemStack)tool) == 0;
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        TileEntity tile = world.func_175625_s(pos);
        if (!world.field_72995_K && tile instanceof TileEntityDecoratedPot) {
            ItemStack stored = ((TileEntityDecoratedPot)tile).takeContents();
            if (!stored.func_190926_b()) {
                InventoryHelper.func_180173_a((World)world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (ItemStack)stored);
            }
            world.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(world, pos, state);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onProjectileImpact(ProjectileImpactEvent event) {
        EntityPlayer player;
        Entity projectile = event.getEntity();
        World world = projectile.field_70170_p;
        RayTraceResult hit = event.getRayTraceResult();
        if (world.field_72995_K || hit == null || hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        BlockPos pos = hit.func_178782_a();
        IBlockState state = world.func_180495_p(pos);
        if (!(state.func_177230_c() instanceof BlockDecoratedPot) || !FFDGameplayHooks.isBlockBreakingProjectile(projectile)) {
            return;
        }
        Entity owner = FFDGameplayHooks.getImpactProjectileOwner(projectile);
        if (owner instanceof EntityPlayer ? !world.func_175660_a(player = (EntityPlayer)owner, pos) || !player.func_175151_a(pos, hit.field_178784_b, player.func_184614_ca()) : owner != null && !ForgeEventFactory.getMobGriefingEvent((World)world, (Entity)owner)) {
            return;
        }
        world.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)state));
        state.func_177230_c().func_176226_b(world, pos, state.func_177226_a((IProperty)CRACKED, (Comparable)Boolean.valueOf(true)), 0);
        if (WaterloggedBlockApi.restoreFluid(world, pos, state, 3)) {
            world.func_184133_a(null, pos, FFDSounds.DECORATED_POT_SHATTER, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing face, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO()).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)));
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)WATERLOGGED);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    public Material func_149688_o(IBlockState state) {
        return this.isWaterloggedState(state) ? Material.field_151586_h : Material.field_151576_e;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        WaterloggedBlockApi.onBlockAdded(world, pos, (Block)this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos source) {
        WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        WaterloggedBlockApi.updateTick(world, pos, state);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE;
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
        return BlockFaceShape.UNDEFINED;
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return this.func_185499_a(state, mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{FACING, CRACKED, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(meta & 3))).func_177226_a((IProperty)CRACKED, (Comparable)Boolean.valueOf((meta & 4) != 0)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 8) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | ((Boolean)state.func_177229_b((IProperty)CRACKED) != false ? 4 : 0) | (this.isWaterloggedState(state) ? 8 : 0);
    }
}

