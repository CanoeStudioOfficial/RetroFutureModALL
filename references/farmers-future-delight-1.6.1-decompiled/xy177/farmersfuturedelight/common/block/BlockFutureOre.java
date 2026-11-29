/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockFutureStone;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockFutureOre
extends BlockFutureStone {
    private final Drop drop;

    public BlockFutureOre(String name, Drop drop, int harvestLevel) {
        this(name, drop, harvestLevel, 4.5f, FFDSounds.DEEPSLATE);
    }

    public BlockFutureOre(String name, Drop drop, int harvestLevel, float hardness, SoundType soundType) {
        super(name, hardness, 3.0f, soundType, harvestLevel);
        this.drop = drop;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        if (!this.rawDropEnabled()) {
            return Item.func_150898_a((Block)this);
        }
        switch (this.drop) {
            case COAL: {
                return Items.field_151044_h;
            }
            case IRON: {
                return FFDItems.RAW_IRON;
            }
            case COPPER: {
                return FFDItems.RAW_COPPER;
            }
            case GOLD: {
                return FFDItems.RAW_GOLD;
            }
            case REDSTONE: {
                return Items.field_151137_ax;
            }
            case LAPIS: {
                return Items.field_151100_aR;
            }
            case DIAMOND: {
                return Items.field_151045_i;
            }
            case EMERALD: {
                return Items.field_151166_bC;
            }
        }
        return Item.func_150898_a((Block)this);
    }

    public int func_149745_a(Random random) {
        if (!this.rawDropEnabled()) {
            return 1;
        }
        if (this.drop == Drop.COPPER) {
            return 2 + random.nextInt(4);
        }
        if (this.drop == Drop.REDSTONE) {
            return 4 + random.nextInt(2);
        }
        if (this.drop == Drop.LAPIS) {
            return 4 + random.nextInt(6);
        }
        return 1;
    }

    public int func_149679_a(int fortune, Random random) {
        int count = this.func_149745_a(random);
        if (fortune <= 0 || this.func_180660_a(this.func_176223_P(), random, fortune) == Item.func_150898_a((Block)this)) {
            return count;
        }
        if (this.drop == Drop.REDSTONE) {
            return count + random.nextInt(fortune + 1);
        }
        int multiplier = random.nextInt(fortune + 2) - 1;
        return count * (Math.max(0, multiplier) + 1);
    }

    public int func_180651_a(IBlockState state) {
        return this.drop == Drop.LAPIS ? EnumDyeColor.BLUE.func_176767_b() : 0;
    }

    public int getExpDrop(IBlockState state, IBlockAccess world, BlockPos pos, int fortune) {
        Random random;
        Random random2 = random = world instanceof World ? ((World)world).field_73012_v : new Random();
        if (this.func_180660_a(state, random, fortune) == Item.func_150898_a((Block)this)) {
            return 0;
        }
        switch (this.drop) {
            case COAL: {
                return MathHelper.func_76136_a((Random)random, (int)0, (int)2);
            }
            case IRON: 
            case COPPER: 
            case GOLD: {
                return 0;
            }
            case REDSTONE: {
                return MathHelper.func_76136_a((Random)random, (int)1, (int)5);
            }
            case LAPIS: {
                return MathHelper.func_76136_a((Random)random, (int)2, (int)5);
            }
            case DIAMOND: 
            case EMERALD: {
                return MathHelper.func_76136_a((Random)random, (int)3, (int)7);
            }
        }
        return 0;
    }

    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return new ItemStack((Block)this);
    }

    private boolean rawDropEnabled() {
        if (!FFDConfig.oresDropRawMaterials) {
            return this.drop != Drop.IRON && this.drop != Drop.COPPER && this.drop != Drop.GOLD;
        }
        if (this.drop == Drop.IRON || this.drop == Drop.GOLD) {
            return FFDItems.isRawOreEnabled();
        }
        return this.drop != Drop.COPPER || FFDItems.isCopperEnabled();
    }

    public static enum Drop {
        COAL,
        IRON,
        COPPER,
        GOLD,
        REDSTONE,
        LAPIS,
        DIAMOND,
        EMERALD;

    }
}

