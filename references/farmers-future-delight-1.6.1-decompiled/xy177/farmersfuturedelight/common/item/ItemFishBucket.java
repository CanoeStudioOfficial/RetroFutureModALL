/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.client.util.ITooltipFlag
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemBucket
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.entity.EntityTropicalFish;
import xy177.farmersfuturedelight.common.entity.IFishBucketEntity;
import xy177.farmersfuturedelight.common.item.FFDAquaticBucketPlacement;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class ItemFishBucket
extends ItemBucket {
    private final ResourceLocation entityId;
    private final String entityPath;
    private final SoundEvent emptySound;

    public ItemFishBucket(String entityPath) {
        this(entityPath, FFDSounds.BUCKET_EMPTY_FISH);
    }

    public ItemFishBucket(String entityPath, SoundEvent emptySound) {
        super((Block)Blocks.field_150358_i);
        this.entityId = new ResourceLocation("farmers_future_delight", entityPath);
        this.entityPath = entityPath;
        this.emptySound = emptySound;
        this.func_77625_d(1);
        this.func_77642_a(Items.field_151133_ar);
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack original = player.func_184586_b(hand).func_77946_l();
        RayTraceResult hit = this.func_77621_a(world, player, false);
        FFDAquaticBucketPlacement.PlacementResult placement = FFDAquaticBucketPlacement.empty(this, world, player, hand, hit, this.emptySound, SoundCategory.NEUTRAL);
        if (placement.action.func_188397_a() == EnumActionResult.SUCCESS && placement.spawnPos != null && !world.field_72995_K) {
            this.spawnFish(world, placement.spawnPos, original);
        }
        return placement.action;
    }

    public boolean spawnFish(World world, BlockPos pos, ItemStack bucket) {
        Entity fish;
        EntityEntry entry = (EntityEntry)ForgeRegistries.ENTITIES.getValue(this.entityId);
        if (entry == null) {
            entry = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.FISH, this.entityPath);
        }
        Entity entity = fish = entry == null ? null : entry.newInstance(world);
        if (fish == null) {
            return false;
        }
        fish.func_70012_b((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.1, (double)pos.func_177952_p() + 0.5, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
        if (fish instanceof EntityLiving) {
            ((EntityLiving)fish).func_180482_a(world.func_175649_E(pos), null);
        }
        if (fish instanceof IFishBucketEntity) {
            ((IFishBucketEntity)fish).readFromBucket(bucket);
        } else {
            if (bucket.func_82837_s()) {
                fish.func_96094_a(bucket.func_82833_r());
            }
            if (fish instanceof EntityLiving) {
                ((EntityLiving)fish).func_110163_bv();
            }
        }
        return world.func_72838_d(fish);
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
        world.func_184133_a(player, pos, this.emptySound, SoundCategory.NEUTRAL, 1.0f, 1.0f);
        world.func_180501_a(pos, Blocks.field_150358_i.func_176223_P(), 11);
        return true;
    }

    public void func_77624_a(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        super.func_77624_a(stack, world, tooltip, flag);
        if (!("tropical_fish".equals(this.entityPath) && stack.func_77942_o() && stack.func_77978_p().func_150297_b("BucketVariantTag", 99))) {
            return;
        }
        int variant = stack.func_77978_p().func_74762_e("BucketVariantTag");
        int predefined = EntityTropicalFish.predefinedIndex(variant);
        if (predefined >= 0) {
            tooltip.add(TextFormatting.GRAY.toString() + TextFormatting.ITALIC + I18n.func_135052_a((String)("entity.farmers_future_delight.tropical_fish.predefined." + predefined), (Object[])new Object[0]));
            return;
        }
        tooltip.add(TextFormatting.GRAY.toString() + TextFormatting.ITALIC + I18n.func_135052_a((String)("entity.farmers_future_delight.tropical_fish.type." + EntityTropicalFish.typeName(variant)), (Object[])new Object[0]));
        String base = ItemFishBucket.dyeName(EntityTropicalFish.baseColor(variant));
        String pattern = ItemFishBucket.dyeName(EntityTropicalFish.patternColor(variant));
        tooltip.add(TextFormatting.GRAY.toString() + TextFormatting.ITALIC + (base.equals(pattern) ? base : base + ", " + pattern));
    }

    private static String dyeName(int metadata) {
        EnumDyeColor color = EnumDyeColor.func_176764_b((int)metadata);
        return I18n.func_135052_a((String)("item.fireworksCharge." + color.func_176762_d()), (Object[])new Object[0]);
    }
}

