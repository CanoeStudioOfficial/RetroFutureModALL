/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockSlab
 *  net.minecraft.block.BlockSlab$EnumBlockHalf
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.IStringSerializable
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public abstract class BlockFutureSlab
extends BlockSlab
implements IWaterloggableBlock {
    public static final PropertyEnum<Variant> VARIANT = PropertyEnum.func_177709_a((String)"variant", Variant.class);
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private final BlockSlab itemSlab;
    private MapColor mapColor;

    public void setMapColor(MapColor color) {
        this.mapColor = color;
    }

    public MapColor func_180659_g(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.mapColor;
    }

    protected BlockFutureSlab(String name, SoundType sound, BlockSlab itemSlab) {
        this(name, sound, itemSlab, Material.field_151576_e, MapColor.field_151665_m);
    }

    protected BlockFutureSlab(String name, SoundType sound, BlockSlab itemSlab, Material material, MapColor mapColor) {
        super(material, mapColor);
        this.mapColor = mapColor;
        this.field_149783_u = true;
        this.itemSlab = itemSlab == null ? this : itemSlab;
        IBlockState state = this.field_176227_L.func_177621_b().func_177226_a(VARIANT, (Comparable)((Object)Variant.DEFAULT));
        if (!this.func_176552_j()) {
            state = state.func_177226_a((IProperty)field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false));
        }
        this.func_180632_j(state);
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        if (!this.func_176552_j()) {
            this.func_149647_a(FFDCreativeTab.INSTANCE);
        }
        boolean wood = material == Material.field_151575_d;
        this.func_149711_c(wood ? 2.0f : 3.5f);
        this.func_149752_b(wood ? 5.0f : 2.0f);
        this.func_149672_a(sound);
        this.setHarvestLevel(wood ? "axe" : "pickaxe", 0);
    }

    public String func_150002_b(int meta) {
        return this.func_149739_a();
    }

    public IProperty<?> func_176551_l() {
        return VARIANT;
    }

    public Comparable<?> func_185674_a(ItemStack stack) {
        return Variant.DEFAULT;
    }

    public IBlockState func_176203_a(int meta) {
        IBlockState state = this.func_176223_P().func_177226_a(VARIANT, (Comparable)((Object)Variant.DEFAULT));
        if (this.func_176552_j()) {
            return state;
        }
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 1) != 0)).func_177226_a((IProperty)field_176554_a, (Comparable)((meta & 8) == 0 ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP));
    }

    public int func_176201_c(IBlockState state) {
        int meta = !this.func_176552_j() && state.func_177229_b((IProperty)field_176554_a) == BlockSlab.EnumBlockHalf.TOP ? 8 : 0;
        return !this.func_176552_j() && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? meta | 1 : meta;
    }

    public int func_180651_a(IBlockState state) {
        return 0;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)this.itemSlab);
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack((Block)this.itemSlab);
    }

    public void func_149666_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (!(tab != FFDCreativeTab.INSTANCE && tab != CreativeTabs.field_78027_g || this.func_176552_j())) {
            items.add((Object)new ItemStack((Block)this));
        }
    }

    protected BlockStateContainer func_180661_e() {
        return this.func_176552_j() ? new ExtendedBlockState((Block)this, new IProperty[]{VARIANT}, WaterloggedBlockApi.extendedProperties()) : new ExtendedBlockState((Block)this, new IProperty[]{field_176554_a, VARIANT, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer) {
        IBlockState state = super.func_180642_a(world, pos, facing, hitX, hitY, hitZ, meta, placer);
        return this.func_176552_j() ? state : state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.containsWater((IBlockAccess)world, pos)));
    }

    public Material func_149688_o(IBlockState state) {
        return this.isWaterloggedState(state) ? Material.field_151586_h : super.func_149688_o(state);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return !this.func_176552_j() && state.func_177230_c() == this && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false;
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return this.func_176552_j() ? (waterlogged ? null : state) : state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, (Block)this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        super.func_189540_a(state, world, pos, blockIn, fromPos);
        WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        super.func_180650_b(world, pos, state, random);
        if (this.isWaterloggedState(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        this.func_176226_b(world, pos, state, 0);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public static final class Double
    extends BlockFutureSlab {
        public Double(String name, SoundType sound, BlockSlab itemSlab) {
            super(name, sound, itemSlab);
        }

        public Double(String name, SoundType sound, BlockSlab itemSlab, MapColor woodColor) {
            super(name, sound, itemSlab, Material.field_151575_d, woodColor);
        }

        public boolean func_176552_j() {
            return true;
        }
    }

    public static final class Half
    extends BlockFutureSlab {
        public Half(String name, SoundType sound) {
            super(name, sound, null);
        }

        public Half(String name, SoundType sound, MapColor woodColor) {
            super(name, sound, null, Material.field_151575_d, woodColor);
        }

        public boolean func_176552_j() {
            return false;
        }
    }

    public static enum Variant implements IStringSerializable
    {
        DEFAULT("default");

        private final String name;

        private Variant(String name) {
            this.name = name;
        }

        public String func_176610_l() {
            return this.name;
        }
    }
}

