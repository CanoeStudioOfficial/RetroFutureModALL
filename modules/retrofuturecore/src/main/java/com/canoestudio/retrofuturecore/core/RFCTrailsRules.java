package com.canoestudio.retrofuturecore.core;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.entity.item.EntityMinecartFurnace;
import net.minecraft.entity.item.EntityMinecartHopper;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;

public final class RFCTrailsRules {
    private static final ResourceLocation LIGHT =
            new ResourceLocation("retrofuturecore:light");
    private static final ResourceLocation SEAGRASS =
            new ResourceLocation("retrofutureupdateaquatic:seagrass");
    private static final ResourceLocation TALL_SEAGRASS =
            new ResourceLocation("retrofutureupdateaquatic:tall_seagrass");
    private static final ResourceLocation BUBBLE_COLUMN =
            new ResourceLocation("retrofutureupdateaquatic:bubble_column");

    private RFCTrailsRules() {
    }

    private static Item combinedMinecart(EntityMinecart cart) {
        Class<?> type = cart.getClass();
        if (type == EntityMinecartChest.class) {
            return Items.CHEST_MINECART;
        }
        if (type == EntityMinecartFurnace.class) {
            return Items.FURNACE_MINECART;
        }
        if (type == EntityMinecartHopper.class) {
            return Items.HOPPER_MINECART;
        }
        if (type == EntityMinecartTNT.class) {
            return Items.TNT_MINECART;
        }
        return null;
    }

    public static Item minecartDrop(Item original, EntityMinecart cart) {
        Item combined = combinedMinecart(cart);
        return combined == null ? original : combined;
    }

    public static EntityItem dropMinecartBlock(EntityMinecart cart,
                                               ItemStack stack,
                                               float offset) {
        return combinedMinecart(cart) == null
                ? cart.entityDropItem(stack, offset) : null;
    }

    public static EntityItem dropMinecartBlock(EntityMinecart cart,
                                               Item item, int count,
                                               float offset) {
        return combinedMinecart(cart) == null
                ? cart.dropItemWithOffset(item, count, offset) : null;
    }

    public static void playMuffledWadingStep(Entity entity,
                                             BlockPos support) {
        if (!(entity instanceof EntityPlayer) || !entity.onGround
                || RFCGameplayHooks.isSwimming((EntityPlayer) entity)) {
            return;
        }
        IBlockState floor = entity.world.getBlockState(support);
        if (!(floor.getBlock().isAir(floor, entity.world, support)
                || floor.getMaterial().isLiquid()
                && !WaterloggedBlockApi.isWaterlogged(
                        entity.world, support))) {
            playBlockStep(entity, support, floor, 0.05F, 0.8F);
        }
    }

    public static boolean playLayeredStep(Entity entity,
                                          BlockPos support) {
        if (!(entity instanceof EntityPlayer)) {
            return false;
        }
        BlockPos surfacePos = support.up();
        IBlockState surface = entity.world.getBlockState(surfacePos);
        Block block = surface.getBlock();
        boolean combination = isOneOf(block,
                "minecraft:short_grass", "minecraft:tall_grass",
                "minecraft:fern", "minecraft:double_plant",
                "retrofuturecore:moss_carpet",
                "retrofuturecore:nether_sprouts",
                "retrofuturecore:warped_roots",
                "retrofuturecore:crimson_roots");
        if (!(combination
                || isOneOf(block, "minecraft:deadbush",
                "retrofuturecore:powder_snow",
                "retrofuturecore:glow_lichen",
                "retrofuturecore:sculk_vein",
                "retrofuturecore:small_amethyst_bud",
                "retrofuturetrailsandtales:pink_petals"))) {
            return false;
        }
        playBlockStep(entity, surfacePos, surface, 0.15F, 1.0F);
        if (combination) {
            playBlockStep(entity, support,
                    entity.world.getBlockState(support), 0.05F, 0.8F);
        }
        return true;
    }

    private static boolean isOneOf(Block block, String... names) {
        ResourceLocation id = block.getRegistryName();
        if (id == null) {
            return false;
        }
        for (String name : names) {
            if (id.equals(new ResourceLocation(name))) {
                return true;
            }
        }
        return false;
    }

    private static void playBlockStep(Entity entity, BlockPos pos,
                                      IBlockState state,
                                      float volume, float pitch) {
        SoundType sound = state.getBlock().getSoundType(
                state, entity.world, pos, entity);
        entity.playSound(sound.getStepSound(),
                sound.getVolume() * volume,
                sound.getPitch() * pitch);
    }

    public static float getEnchantPower(World world, BlockPos bookshelf,
                                        BlockPos table) {
        BlockPos gap = new BlockPos(
                table.getX() + (bookshelf.getX() - table.getX()) / 2,
                bookshelf.getY(),
                table.getZ() + (bookshelf.getZ() - table.getZ()) / 2);
        return isEnchantingGap(world, gap)
                ? ForgeHooks.getEnchantPower(world, bookshelf) : 0.0F;
    }

    private static boolean isEnchantingGap(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        Block block = state.getBlock();
        if (block == Blocks.DOUBLE_PLANT) {
            BlockDoublePlant.EnumPlantType type =
                    state.getActualState(world, pos)
                            .getValue(BlockDoublePlant.VARIANT);
            return type == BlockDoublePlant.EnumPlantType.GRASS
                    || type == BlockDoublePlant.EnumPlantType.FERN;
        }
        if (block.isAir(state, world, pos)) {
            return true;
        }
        ResourceLocation id = block.getRegistryName();
        return id != null && (id.equals(new ResourceLocation(
                "minecraft:water"))
                || id.equals(new ResourceLocation("minecraft:flowing_water"))
                || id.equals(new ResourceLocation("minecraft:lava"))
                || id.equals(new ResourceLocation("minecraft:flowing_lava"))
                || id.equals(new ResourceLocation("minecraft:tallgrass"))
                || id.equals(new ResourceLocation("minecraft:deadbush"))
                || id.equals(new ResourceLocation("minecraft:vine"))
                || id.equals(new ResourceLocation("minecraft:double_plant"))
                || id.equals(new ResourceLocation("minecraft:snow_layer"))
                || id.equals(LIGHT) || id.equals(SEAGRASS)
                || id.equals(TALL_SEAGRASS)
                || id.equals(new ResourceLocation(
                "retrofuturecore:soul_fire"))
                || id.equals(new ResourceLocation(
                "retrofuturecore:glow_lichen"))
                || id.equals(BUBBLE_COLUMN)
                || id.equals(new ResourceLocation(
                "retrofuturecore:warped_roots"))
                || id.equals(new ResourceLocation(
                "retrofuturecore:nether_sprouts"))
                || id.equals(new ResourceLocation(
                "retrofuturecore:crimson_roots"))
                || id.equals(new ResourceLocation(
                "retrofuturecore:hanging_roots")));
    }

    public static void enchantingParticles(World world, BlockPos table,
                                           Random random) {
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                if (Math.abs(x) != 2 && Math.abs(z) != 2) {
                    continue;
                }
                for (int y = 0; y <= 1; y++) {
                    if (random.nextInt(16) == 0
                            && getEnchantPower(world,
                            table.add(x, y, z), table) > 0.0F) {
                        world.spawnParticle(
                                EnumParticleTypes.ENCHANTMENT_TABLE,
                                table.getX() + 0.5D,
                                table.getY() + 2.0D,
                                table.getZ() + 0.5D,
                                (float) x + random.nextFloat() - 0.5D,
                                (float) y - random.nextFloat() - 1.0D,
                                (float) z + random.nextFloat() - 0.5D);
                    }
                }
            }
        }
    }
}
