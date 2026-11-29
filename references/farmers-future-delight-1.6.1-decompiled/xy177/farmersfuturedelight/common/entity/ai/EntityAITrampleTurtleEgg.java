/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityAITrampleTurtleEgg
extends EntityAIBase {
    private static final int SEARCH_RANGE = 24;
    private static final int VERTICAL_SEARCH_RANGE = 3;
    private static final int GOAL_EVALUATION_INTERVAL = 3;
    private static final double REACH_DISTANCE_SQ = 1.2995999999999999;
    private static final int DESTROY_TICKS = 60;
    private static final EnumFacing[] EGG_CHECK_DIRECTIONS = new EnumFacing[]{EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.SOUTH};
    private final EntityCreature creature;
    private final Block turtleEgg;
    private BlockPos destinationBlock;
    private int runDelay;
    private int pathTimeout;
    private int maxStayTicks;
    private int ticksSinceReachedGoal;

    public EntityAITrampleTurtleEgg(EntityCreature creature) {
        this.creature = creature;
        this.turtleEgg = FFDItems.effectiveBlock(FFDBlocks.TURTLE_EGG);
        this.func_75248_a(5);
    }

    public boolean func_75250_a() {
        if (this.turtleEgg == null || !ForgeEventFactory.getMobGriefingEvent((World)this.creature.field_70170_p, (Entity)this.creature)) {
            return false;
        }
        if (this.runDelay > 0) {
            --this.runDelay;
            return false;
        }
        this.destinationBlock = this.findEgg(this.creature.field_70170_p);
        int delayTicks = this.destinationBlock == null ? 200 + this.creature.func_70681_au().nextInt(200) : 20;
        this.runDelay = (delayTicks + 3 - 1) / 3;
        return this.destinationBlock != null;
    }

    public boolean func_75253_b() {
        return this.destinationBlock != null && this.pathTimeout <= 1200 && this.pathTimeout >= -this.maxStayTicks && ForgeEventFactory.getMobGriefingEvent((World)this.creature.field_70170_p, (Entity)this.creature) && this.isValidTarget(this.creature.field_70170_p, this.destinationBlock);
    }

    public void func_75249_e() {
        this.moveToEgg();
        this.pathTimeout = 0;
        this.maxStayTicks = 1200 + this.creature.func_70681_au().nextInt(1200 + this.creature.func_70681_au().nextInt(1200));
        this.ticksSinceReachedGoal = 0;
    }

    public void func_75251_c() {
        this.creature.field_70143_R = 1.0f;
        this.destinationBlock = null;
    }

    public void func_75246_d() {
        if (this.creature.func_174831_c(this.destinationBlock.func_177984_a()) >= 1.2995999999999999) {
            if (++this.pathTimeout % 40 == 0) {
                this.moveToEgg();
            }
            return;
        }
        --this.pathTimeout;
        World world = this.creature.field_70170_p;
        BlockPos pos = this.findEggAtFeet(world);
        if (pos == null) {
            return;
        }
        if (this.ticksSinceReachedGoal > 0) {
            this.creature.field_70181_x = 0.3;
            if (world instanceof WorldServer) {
                ((WorldServer)world).func_175739_a(EnumParticleTypes.ITEM_CRACK, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.7, (double)pos.func_177952_p() + 0.5, 3, ((double)this.creature.func_70681_au().nextFloat() - 0.5) * 0.08, ((double)this.creature.func_70681_au().nextFloat() - 0.5) * 0.08, ((double)this.creature.func_70681_au().nextFloat() - 0.5) * 0.08, 0.15, new int[]{Item.func_150891_b((Item)Items.field_151110_aK), 0});
            }
        }
        if (this.ticksSinceReachedGoal % 2 == 0) {
            this.creature.field_70181_x = -0.3;
            if (this.ticksSinceReachedGoal % 6 == 0) {
                world.func_184133_a(null, this.destinationBlock, FFDSounds.ZOMBIE_DESTROY_EGG, SoundCategory.HOSTILE, 0.5f, 0.9f + this.creature.func_70681_au().nextFloat() * 0.2f);
            }
        }
        if (this.ticksSinceReachedGoal++ > 60) {
            this.destroyEgg(world, pos);
            this.ticksSinceReachedGoal = 0;
        }
    }

    private void moveToEgg() {
        this.creature.func_70661_as().func_75492_a((double)this.destinationBlock.func_177958_n() + 0.5, (double)(this.destinationBlock.func_177956_o() + 1), (double)this.destinationBlock.func_177952_p() + 0.5, 1.0);
    }

    private BlockPos findEgg(World world) {
        BlockPos origin = new BlockPos((Entity)this.creature);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int vertical = 0;
        while (vertical <= 3) {
            for (int radius = 0; radius < 24; ++radius) {
                int offsetX = 0;
                while (offsetX <= radius) {
                    int firstZ;
                    int offsetZ = firstZ = Math.abs(offsetX) == radius ? 0 : radius;
                    while (offsetZ <= radius) {
                        pos.func_181079_c(origin.func_177958_n() + offsetX, origin.func_177956_o() + vertical - 1, origin.func_177952_p() + offsetZ);
                        if (this.creature.func_180485_d((BlockPos)pos) && this.isValidTarget(world, (BlockPos)pos)) {
                            return pos.func_185334_h();
                        }
                        offsetZ = EntityAITrampleTurtleEgg.nextSearchOffset(offsetZ);
                    }
                    offsetX = EntityAITrampleTurtleEgg.nextSearchOffset(offsetX);
                }
            }
            vertical = EntityAITrampleTurtleEgg.nextSearchOffset(vertical);
        }
        return null;
    }

    private static int nextSearchOffset(int offset) {
        return offset > 0 ? -offset : 1 - offset;
    }

    private boolean isValidTarget(World world, BlockPos pos) {
        return this.isEgg(world, pos) && world.func_175623_d(pos.func_177984_a()) && world.func_175623_d(pos.func_177981_b(2));
    }

    private boolean isEgg(World world, BlockPos pos) {
        return world.func_175667_e(pos) && world.func_180495_p(pos).func_177230_c() == this.turtleEgg;
    }

    private BlockPos findEggAtFeet(World world) {
        BlockPos feet = new BlockPos((Entity)this.creature);
        if (this.isEgg(world, feet)) {
            return feet;
        }
        for (EnumFacing direction : EGG_CHECK_DIRECTIONS) {
            BlockPos nearby = feet.func_177972_a(direction);
            if (!this.isEgg(world, nearby)) continue;
            return nearby;
        }
        BlockPos below = feet.func_177979_c(2);
        return this.isEgg(world, below) ? below : null;
    }

    private void destroyEgg(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (!(state.func_177230_c() == this.turtleEgg && this.turtleEgg.canEntityDestroy(state, (IBlockAccess)world, pos, (Entity)this.creature) && ForgeEventFactory.onEntityDestroyBlock((EntityLivingBase)this.creature, (BlockPos)pos, (IBlockState)state) && world.func_180495_p(pos) == state && world.func_175698_g(pos))) {
            return;
        }
        if (world instanceof WorldServer) {
            ((WorldServer)world).func_175739_a(EnumParticleTypes.EXPLOSION_NORMAL, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), (double)pos.func_177952_p() + 0.5, 20, 0.02, 0.02, 0.02, 0.15, new int[0]);
        }
        world.func_184133_a(null, pos, FFDSounds.TURTLE_EGG_BREAK, SoundCategory.BLOCKS, 0.7f, 0.9f + world.field_73012_v.nextFloat() * 0.2f);
    }
}

