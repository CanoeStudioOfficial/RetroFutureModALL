/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.block.BlockBeehive;
import xy177.farmersfuturedelight.common.entity.EntityBee;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedApiAccess;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class TileEntityBeehive
extends TileEntity
implements ITickable {
    public static final int MAX_BEES = 3;
    public static final int MAX_HONEY_LEVEL = 5;
    private final List<BeeOccupant> occupants = new ArrayList<BeeOccupant>();
    private int honeyLevel;
    @Nullable
    private BlockPos flowerPos;
    private boolean preserveOnBreak;
    private boolean suppressReleaseOnBreak;
    private boolean pendingHoneyStateSync;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public void func_73660_a() {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.isFireNearby()) {
            this.releaseAll(ReleaseStatus.EMERGENCY, null);
            return;
        }
        if (this.pendingHoneyStateSync) {
            this.syncHoneyState();
            this.pendingHoneyStateSync = false;
        }
        if (this.occupants.isEmpty()) {
            return;
        }
        boolean changed = false;
        Iterator<BeeOccupant> iterator = this.occupants.iterator();
        while (iterator.hasNext()) {
            BeeOccupant occupant = iterator.next();
            changed = true;
            if (occupant.ticksInHive++ <= occupant.minOccupationTicks || !this.releaseBee(occupant, occupant.hasNectar() ? ReleaseStatus.HONEY_DELIVERED : ReleaseStatus.BEE_RELEASED, null)) continue;
            iterator.remove();
        }
        if (!this.occupants.isEmpty() && this.field_145850_b.field_73012_v.nextDouble() < 0.005) {
            this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.BEEHIVE_WORK, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        if (changed) {
            this.func_70296_d();
        }
    }

    public boolean tryEnterHive(EntityBee bee, boolean hasNectar) {
        NBTTagCompound entityData;
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K || this.isFullOfBees() || this.isFireNearby()) {
            return false;
        }
        bee.func_184210_p();
        bee.func_184226_ay();
        if (bee.func_110167_bD()) {
            bee.func_110160_i(true, false);
        }
        if (!bee.func_184198_c(entityData = new NBTTagCompound())) {
            return false;
        }
        TileEntityBeehive.cleanStoredBeeData(entityData);
        this.occupants.add(new BeeOccupant(entityData, 0, hasNectar ? 2400 : 600));
        if (bee.getFlowerPos() != null && (this.flowerPos == null || this.field_145850_b.field_73012_v.nextBoolean())) {
            this.flowerPos = bee.getFlowerPos();
        }
        bee.func_70106_y();
        this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.BEE_ENTER_HIVE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        this.func_70296_d();
        return true;
    }

    public void addNewBees(int count) {
        this.addNewBees(count, this.field_145850_b == null ? new Random() : this.field_145850_b.field_73012_v);
    }

    public void addNewBees(int count, Random random) {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K || !FFDEntities.isLocalBeeEnabled()) {
            return;
        }
        for (int i = 0; i < count && !this.isFullOfBees(); ++i) {
            EntityBee bee = new EntityBee(this.field_145850_b);
            bee.setHivePos(this.field_174879_c);
            NBTTagCompound entityData = new NBTTagCompound();
            if (!bee.func_184198_c(entityData)) continue;
            TileEntityBeehive.cleanStoredBeeData(entityData);
            this.occupants.add(new BeeOccupant(entityData, random.nextInt(599), 600));
        }
        this.func_70296_d();
    }

    public boolean isFullOfBees() {
        return this.occupants.size() >= 3;
    }

    public boolean isEmpty() {
        return this.occupants.isEmpty();
    }

    public int getOccupantCount() {
        return this.occupants.size();
    }

    public int getHoneyLevel() {
        return this.honeyLevel;
    }

    public void setHoneyLevel(int level) {
        int clampedLevel = Math.max(0, Math.min(5, level));
        if (this.honeyLevel == clampedLevel) {
            return;
        }
        this.honeyLevel = clampedLevel;
        this.syncHoneyState();
        this.func_70296_d();
    }

    public boolean harvest(EntityPlayer player, EnumHand hand) {
        if (this.honeyLevel < 5) {
            return false;
        }
        ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() == Items.field_151097_aZ) {
            if (!this.field_145850_b.field_72995_K) {
                held.func_77972_a(1, (EntityLivingBase)player);
                this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.BEEHIVE_SHEAR, SoundCategory.BLOCKS, 1.0f, 1.0f);
                for (int i = 0; i < 3; ++i) {
                    Block.func_180635_a((World)this.field_145850_b, (BlockPos)this.field_174879_c, (ItemStack)FFDItems.effectiveStack(FFDItems.HONEYCOMB));
                }
                player.func_71029_a(StatList.func_188057_b((Item)Items.field_151097_aZ));
                this.setHoneyLevel(0);
                if (!this.isSedated() && !this.isEmpty()) {
                    this.angerNearbyBees();
                    this.releaseAll(ReleaseStatus.EMERGENCY, player);
                }
            }
            return true;
        }
        if (held.func_77973_b() == Items.field_151069_bo) {
            if (!this.field_145850_b.field_72995_K) {
                boolean sedated = this.isSedated();
                held.func_190918_g(1);
                ItemStack honeyBottle = FFDItems.effectiveStack(FFDItems.HONEY_BOTTLE);
                if (held.func_190926_b()) {
                    player.func_184611_a(hand, honeyBottle);
                } else if (!player.field_71071_by.func_70441_a(honeyBottle)) {
                    player.func_71019_a(honeyBottle, false);
                }
                this.field_145850_b.func_184148_a(null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187615_H, SoundCategory.BLOCKS, 1.0f, 1.0f);
                player.func_71029_a(StatList.func_188057_b((Item)Items.field_151069_bo));
                this.setHoneyLevel(0);
                if (sedated && player instanceof EntityPlayerMP) {
                    FFDAdvancements.BEE_OUR_GUEST.trigger((EntityPlayerMP)player);
                }
                if (!sedated && !this.isEmpty()) {
                    this.angerNearbyBees();
                    this.releaseAll(ReleaseStatus.EMERGENCY, player);
                }
            }
            return true;
        }
        return false;
    }

    public void angerBees(@Nullable EntityPlayer player) {
        this.releaseAll(ReleaseStatus.EMERGENCY, player);
        this.angerNearbyBees();
    }

    public void angerNearbyBees() {
        if (this.field_145850_b == null) {
            return;
        }
        AxisAlignedBB area = new AxisAlignedBB(this.field_174879_c).func_72314_b(8.0, 6.0, 8.0);
        List players = this.field_145850_b.func_72872_a(EntityPlayer.class, area);
        if (players.isEmpty()) {
            return;
        }
        for (EntityBee bee : this.field_145850_b.func_72872_a(EntityBee.class, area)) {
            if (bee.func_70638_az() != null) continue;
            EntityPlayer target = (EntityPlayer)players.get(this.field_145850_b.field_73012_v.nextInt(players.size()));
            bee.setBeeAttacker((EntityLivingBase)target, 400 + this.field_145850_b.field_73012_v.nextInt(380));
        }
    }

    public boolean isFireNearby() {
        if (this.field_145850_b == null) {
            return false;
        }
        for (BlockPos.MutableBlockPos cursor : BlockPos.func_177975_b((BlockPos)this.field_174879_c.func_177982_a(-1, -1, -1), (BlockPos)this.field_174879_c.func_177982_a(1, 1, 1))) {
            IBlockState state;
            if (!this.field_145850_b.func_175667_e((BlockPos)cursor) || (state = this.field_145850_b.func_180495_p((BlockPos)cursor)).func_177230_c() != Blocks.field_150480_ab && state.func_185904_a() != Material.field_151581_o) continue;
            return true;
        }
        return false;
    }

    public boolean isSedated() {
        if (this.field_145850_b == null) {
            return false;
        }
        for (int distance = 1; distance <= 5; ++distance) {
            BlockPos smokePos = this.field_174879_c.func_177979_c(distance);
            IBlockState state = this.field_145850_b.func_180495_p(smokePos);
            if (this.isLitSmokeSource(state, smokePos)) {
                return true;
            }
            if (!this.blocksSmoke(state, smokePos)) continue;
            return this.isLitSmokeSource(this.field_145850_b.func_180495_p(smokePos.func_177977_b()), smokePos.func_177977_b());
        }
        return false;
    }

    private boolean blocksSmoke(IBlockState state, BlockPos smokePos) {
        AxisAlignedBB column = new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 1.0, 0.625).func_186670_a(smokePos);
        ArrayList collisions = new ArrayList();
        state.func_185908_a(this.field_145850_b, smokePos, column, collisions, null, false);
        return !collisions.isEmpty();
    }

    private boolean isLitSmokeSource(IBlockState state, BlockPos smokePos) {
        if (WaterloggedBlockApi.isWaterlogged((IBlockAccess)this.field_145850_b, smokePos) || FFDFluidloggedApiAccess.getFluid((IBlockAccess)this.field_145850_b, smokePos) != null) {
            return false;
        }
        if (state.func_177230_c().getRegistryName() == null) {
            return false;
        }
        String path = state.func_177230_c().getRegistryName().func_110623_a();
        if (!(path.equals("campfire") || path.endsWith("_campfire") || path.equals("brazier") || path.endsWith("_brazier") || path.equals("stove") || path.endsWith("_stove"))) {
            return false;
        }
        for (IProperty property : state.func_177227_a()) {
            if (!"lit".equals(property.func_177701_a())) continue;
            Comparable value = state.func_177229_b(property);
            return Boolean.TRUE.equals(value);
        }
        return false;
    }

    public List<EntityBee> releaseAll(ReleaseStatus status, @Nullable EntityPlayer angryAt) {
        ArrayList<EntityBee> released = new ArrayList<EntityBee>();
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return released;
        }
        Iterator<BeeOccupant> iterator = this.occupants.iterator();
        while (iterator.hasNext()) {
            BeeOccupant occupant = iterator.next();
            if (!this.releaseBee(occupant, status, angryAt, released)) continue;
            iterator.remove();
        }
        if (angryAt != null) {
            boolean sedated = this.isSedated();
            for (EntityBee bee : released) {
                if (bee.func_70068_e((Entity)angryAt) > 16.0) continue;
                if (sedated) {
                    bee.setCannotEnterHiveTicks(400);
                    continue;
                }
                bee.setBeeAttacker((EntityLivingBase)angryAt, 400 + this.field_145850_b.field_73012_v.nextInt(380));
            }
        }
        this.func_70296_d();
        return released;
    }

    public void preserveForSilkTouch() {
        this.preserveOnBreak = true;
    }

    public boolean consumePreserveOnBreak() {
        boolean preserved = this.preserveOnBreak;
        this.preserveOnBreak = false;
        return preserved;
    }

    public void suppressReleaseOnBreak() {
        this.suppressReleaseOnBreak = true;
    }

    public boolean consumeSuppressReleaseOnBreak() {
        boolean suppressed = this.suppressReleaseOnBreak;
        this.suppressReleaseOnBreak = false;
        return suppressed;
    }

    public ItemStack createItemStack() {
        return this.createItemStack(this.field_145850_b.func_180495_p(this.field_174879_c));
    }

    public ItemStack createItemStack(IBlockState state) {
        ItemStack stack = new ItemStack(Item.func_150898_a((Block)state.func_177230_c()));
        NBTTagCompound tag = new NBTTagCompound();
        this.func_189515_b(tag);
        tag.func_82580_o("id");
        tag.func_82580_o("x");
        tag.func_82580_o("y");
        tag.func_82580_o("z");
        stack.func_77983_a("BlockEntityTag", (NBTBase)tag);
        return stack;
    }

    public void loadFromItem(ItemStack stack) {
        if (!stack.func_77942_o() || !stack.func_77978_p().func_150297_b("BlockEntityTag", 10)) {
            return;
        }
        NBTTagCompound data = stack.func_77978_p().func_74775_l("BlockEntityTag").func_74737_b();
        data.func_74768_a("x", this.field_174879_c.func_177958_n());
        data.func_74768_a("y", this.field_174879_c.func_177956_o());
        data.func_74768_a("z", this.field_174879_c.func_177952_p());
        this.func_145839_a(data);
    }

    public void func_145839_a(NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.honeyLevel = Math.max(0, Math.min(5, compound.func_74762_e("HoneyLevel")));
        this.flowerPos = TileEntityBeehive.readPos(compound, "FlowerPos");
        this.pendingHoneyStateSync = true;
        this.occupants.clear();
        NBTTagList bees = compound.func_150295_c("Bees", 10);
        for (int i = 0; i < bees.func_74745_c(); ++i) {
            NBTTagCompound beeTag = bees.func_150305_b(i);
            if (!beeTag.func_150297_b("EntityData", 10)) continue;
            this.occupants.add(new BeeOccupant(beeTag.func_74775_l("EntityData"), beeTag.func_74762_e("TicksInHive"), beeTag.func_74762_e("MinOccupationTicks")));
        }
    }

    public NBTTagCompound func_189515_b(NBTTagCompound compound) {
        super.func_189515_b(compound);
        compound.func_74768_a("HoneyLevel", this.honeyLevel);
        TileEntityBeehive.writePos(compound, "FlowerPos", this.flowerPos);
        NBTTagList bees = new NBTTagList();
        for (BeeOccupant occupant : this.occupants) {
            NBTTagCompound beeTag = new NBTTagCompound();
            beeTag.func_74782_a("EntityData", (NBTBase)occupant.entityData.func_74737_b());
            beeTag.func_74768_a("TicksInHive", occupant.ticksInHive);
            beeTag.func_74768_a("MinOccupationTicks", occupant.minOccupationTicks);
            bees.func_74742_a((NBTBase)beeTag);
        }
        compound.func_74782_a("Bees", (NBTBase)bees);
        return compound;
    }

    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 11, this.func_189515_b(new NBTTagCompound()));
    }

    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }

    public void onDataPacket(NetworkManager network, SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }

    private boolean releaseBee(BeeOccupant occupant, ReleaseStatus status, @Nullable EntityPlayer angryAt) {
        return this.releaseBee(occupant, status, angryAt, null);
    }

    private boolean releaseBee(BeeOccupant occupant, ReleaseStatus status, @Nullable EntityPlayer angryAt, @Nullable List<EntityBee> released) {
        boolean deliveredHoney;
        boolean frontBlocked;
        if (this.field_145850_b == null || (!this.field_145850_b.func_72935_r() || this.field_145850_b.func_72896_J()) && status != ReleaseStatus.EMERGENCY) {
            return false;
        }
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (!(state.func_177230_c() instanceof BlockBeehive)) {
            return false;
        }
        BlockPos exit = this.field_174879_c.func_177972_a((EnumFacing)state.func_177229_b((IProperty)BlockBeehive.FACING));
        boolean bl = frontBlocked = this.field_145850_b.func_180495_p(exit).func_185890_d((IBlockAccess)this.field_145850_b, exit) != null;
        if (frontBlocked && status != ReleaseStatus.EMERGENCY) {
            return false;
        }
        NBTTagCompound entityData = occupant.entityData.func_74737_b();
        TileEntityBeehive.cleanStoredBeeData(entityData);
        TileEntityBeehive.advanceBeeTimers(entityData, occupant.ticksInHive);
        Entity entity = EntityList.func_75615_a((NBTTagCompound)entityData, (World)this.field_145850_b);
        if (!(entity instanceof EntityBee)) {
            return false;
        }
        EntityBee bee = (EntityBee)entity;
        bee.func_189654_d(true);
        double offset = frontBlocked ? 0.0 : 0.55 + (double)bee.field_70130_N / 2.0;
        bee.func_70107_b((double)this.field_174879_c.func_177958_n() + 0.5 + (double)((EnumFacing)state.func_177229_b((IProperty)BlockBeehive.FACING)).func_82601_c() * offset, (double)this.field_174879_c.func_177956_o() + 0.5 - (double)bee.field_70131_O / 2.0, (double)this.field_174879_c.func_177952_p() + 0.5 + (double)((EnumFacing)state.func_177229_b((IProperty)BlockBeehive.FACING)).func_82599_e() * offset);
        bee.setHivePos(this.field_174879_c);
        if (this.flowerPos != null && bee.getFlowerPos() == null && this.field_145850_b.field_73012_v.nextFloat() < 0.9f) {
            bee.setFlowerPos(this.flowerPos);
        }
        boolean bl2 = deliveredHoney = status == ReleaseStatus.HONEY_DELIVERED;
        if (deliveredHoney) {
            bee.onHoneyDelivered();
        }
        if (!this.field_145850_b.func_72838_d((Entity)bee)) {
            return false;
        }
        if (deliveredHoney) {
            this.setHoneyLevel(this.honeyLevel + (this.field_145850_b.field_73012_v.nextInt(100) == 0 ? 2 : 1));
        }
        this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.BEE_EXIT_HIVE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (released != null) {
            released.add(bee);
        }
        return true;
    }

    private static void cleanStoredBeeData(NBTTagCompound data) {
        String[] ignored;
        for (String key : ignored = new String[]{"Air", "ArmorDropChances", "ArmorItems", "CanPickUpLoot", "DeathTime", "Dimension", "FallDistance", "FallFlying", "Fire", "HandDropChances", "HandItems", "HurtTime", "LeftHanded", "Motion", "NoGravity", "OnGround", "PortalCooldown", "Pos", "Rotation", "CannotEnterHiveTicks", "TicksSincePollination", "CropsGrownSincePollination", "HivePos", "Passengers", "Leash", "Leashed", "UUID", "UUIDMost", "UUIDLeast"}) {
            data.func_82580_o(key);
        }
    }

    private static void advanceBeeTimers(NBTTagCompound entityData, int ticksInHive) {
        int age = entityData.func_74762_e("Age");
        if (age < 0) {
            entityData.func_74768_a("Age", Math.min(0, age + ticksInHive));
        } else if (age > 0) {
            entityData.func_74768_a("Age", Math.max(0, age - ticksInHive));
        }
        if (entityData.func_150297_b("InLove", 99)) {
            entityData.func_74768_a("InLove", Math.max(0, entityData.func_74762_e("InLove") - ticksInHive));
        }
    }

    private void syncHoneyState() {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() instanceof BlockBeehive) {
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
            this.field_145850_b.func_175666_e(this.field_174879_c, state.func_177230_c());
        }
    }

    private static void writePos(NBTTagCompound compound, String key, @Nullable BlockPos pos) {
        if (pos == null) {
            return;
        }
        NBTTagCompound posTag = new NBTTagCompound();
        posTag.func_74768_a("X", pos.func_177958_n());
        posTag.func_74768_a("Y", pos.func_177956_o());
        posTag.func_74768_a("Z", pos.func_177952_p());
        compound.func_74782_a(key, (NBTBase)posTag);
    }

    @Nullable
    private static BlockPos readPos(NBTTagCompound compound, String key) {
        if (!compound.func_150297_b(key, 10)) {
            return null;
        }
        NBTTagCompound posTag = compound.func_74775_l(key);
        return new BlockPos(posTag.func_74762_e("X"), posTag.func_74762_e("Y"), posTag.func_74762_e("Z"));
    }

    public static enum ReleaseStatus {
        HONEY_DELIVERED,
        BEE_RELEASED,
        EMERGENCY;

    }

    private static final class BeeOccupant {
        private final NBTTagCompound entityData;
        private int ticksInHive;
        private final int minOccupationTicks;

        private BeeOccupant(NBTTagCompound entityData, int ticksInHive, int minOccupationTicks) {
            this.entityData = entityData;
            this.ticksInHive = ticksInHive;
            this.minOccupationTicks = minOccupationTicks;
        }

        private boolean hasNectar() {
            return this.entityData.func_74767_n("HasNectar");
        }
    }
}

