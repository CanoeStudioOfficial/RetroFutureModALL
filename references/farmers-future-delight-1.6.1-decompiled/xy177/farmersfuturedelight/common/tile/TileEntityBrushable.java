/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.block.BlockSuspiciousSediment;

public final class TileEntityBrushable
extends TileEntity {
    private static final int BRUSH_COOLDOWN = 10;
    private static final int RESET_DELAY = 40;
    private static final int RETRACTION_INTERVAL = 4;
    private static final int STROKES_TO_COMPLETE = 10;
    private int strokes;
    private long nextStroke;
    private long retractAt;
    private ItemStack item = ItemStack.field_190927_a;
    @Nullable
    private ResourceLocation lootTable;
    private long lootSeed;
    @Nullable
    private EnumFacing face;

    public void setLootTable(ResourceLocation table, long seed) {
        this.lootTable = table;
        this.lootSeed = seed;
        this.item = ItemStack.field_190927_a;
        this.func_70296_d();
    }

    public boolean brush(EntityPlayer player, EnumFacing hitFace) {
        boolean firstStroke;
        if (!(this.field_145850_b instanceof WorldServer)) {
            return false;
        }
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (!(state.func_177230_c() instanceof BlockSuspiciousSediment)) {
            return false;
        }
        long now = this.field_145850_b.func_82737_E();
        this.retractAt = now + 40L;
        if (now < this.nextStroke) {
            return false;
        }
        this.nextStroke = now + 10L;
        boolean bl = firstStroke = this.face == null;
        if (firstStroke) {
            this.face = hitFace;
        }
        this.unpackLoot((WorldServer)this.field_145850_b, player);
        if (++this.strokes >= 10) {
            this.finish((WorldServer)this.field_145850_b, (BlockSuspiciousSediment)state.func_177230_c(), state);
            return true;
        }
        if (!this.updateDust(state) && firstStroke) {
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 2);
        }
        this.field_145850_b.func_175684_a(this.field_174879_c, state.func_177230_c(), 2);
        return false;
    }

    private void unpackLoot(WorldServer server, EntityPlayer player) {
        ResourceLocation table = this.lootTable;
        if (table == null) {
            return;
        }
        Random random = this.lootSeed == 0L ? server.field_73012_v : new Random(this.lootSeed);
        LootContext context = new LootContext.Builder(server).func_186470_a(player).func_186469_a(player.func_184817_da()).func_186471_a();
        List drops = server.func_184146_ak().func_186521_a(table).func_186462_a(random, context);
        this.item = drops.isEmpty() ? ItemStack.field_190927_a : (ItemStack)drops.get(0);
        this.lootTable = null;
        this.lootSeed = 0L;
        this.func_70296_d();
        if (player instanceof EntityPlayerMP && !player.func_175149_v()) {
            FFDAdvancements.BRUSH_LOOT.trigger((EntityPlayerMP)player, table.toString());
        }
    }

    private void finish(WorldServer server, BlockSuspiciousSediment block, IBlockState state) {
        if (!this.item.func_190926_b()) {
            BlockPos exit = this.field_174879_c.func_177972_a(this.face == null ? EnumFacing.UP : this.face);
            ItemStack drop = this.item.func_77979_a(10 + server.field_73012_v.nextInt(21));
            this.item = ItemStack.field_190927_a;
            EntityItem found = new EntityItem((World)server, (double)exit.func_177958_n() + 0.5, (double)exit.func_177956_o() + 0.625, (double)exit.func_177952_p() + 0.5, drop);
            found.field_70159_w = 0.0;
            found.field_70181_x = 0.0;
            found.field_70179_y = 0.0;
            server.func_72838_d((Entity)found);
        }
        server.func_184133_a(null, this.field_174879_c, block.completedSound(), SoundCategory.BLOCKS, 1.0f, 1.0f);
        server.func_175739_a(EnumParticleTypes.BLOCK_CRACK, (double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5, 32, 0.4, 0.4, 0.4, 0.1, new int[]{Block.func_176210_f((IBlockState)state)});
        server.func_180501_a(this.field_174879_c, block.finishedState(), 3);
    }

    public void retract() {
        if (this.strokes == 0) {
            return;
        }
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (!(state.func_177230_c() instanceof BlockSuspiciousSediment)) {
            return;
        }
        long now = this.field_145850_b.func_82737_E();
        if (now >= this.retractAt) {
            this.strokes = Math.max(0, this.strokes - 2);
            this.retractAt = now + 4L;
            if (this.strokes == 0) {
                this.face = null;
                this.nextStroke = 0L;
                this.retractAt = 0L;
            }
            this.updateDust(state);
        }
        if (this.strokes != 0) {
            this.field_145850_b.func_175684_a(this.field_174879_c, state.func_177230_c(), 2);
        }
    }

    private boolean updateDust(IBlockState state) {
        int dusted;
        int n = this.strokes == 0 ? 0 : (this.strokes < 3 ? 1 : (dusted = this.strokes < 6 ? 2 : 3));
        if ((Integer)state.func_177229_b((IProperty)BlockSuspiciousSediment.DUSTED) != dusted) {
            return this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockSuspiciousSediment.DUSTED, (Comparable)Integer.valueOf(dusted)), 3);
        }
        return false;
    }

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState previous, IBlockState replacement) {
        return previous.func_177230_c() != replacement.func_177230_c();
    }

    @Nullable
    public EnumFacing visibleFace() {
        return this.face;
    }

    public ItemStack visibleItem() {
        return this.item;
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.lootTable = tag.func_150297_b("LootTable", 8) ? new ResourceLocation(tag.func_74779_i("LootTable")) : null;
        this.lootSeed = tag.func_74763_f("LootTableSeed");
        this.item = this.lootTable == null ? new ItemStack(tag.func_74775_l("item")) : ItemStack.field_190927_a;
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        if (this.lootTable != null) {
            tag.func_74778_a("LootTable", this.lootTable.toString());
            if (this.lootSeed != 0L) {
                tag.func_74772_a("LootTableSeed", this.lootSeed);
            }
        } else if (!this.item.func_190926_b()) {
            tag.func_74782_a("item", (NBTBase)this.item.func_77955_b(new NBTTagCompound()));
        }
        return tag;
    }

    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189515_b(new NBTTagCompound());
        if (this.face != null) {
            tag.func_74774_a("hit_direction", (byte)this.face.func_176745_a());
            if (!this.item.func_190926_b()) {
                tag.func_74782_a("item", (NBTBase)this.item.func_77955_b(new NBTTagCompound()));
            }
        }
        return tag;
    }

    public void handleUpdateTag(NBTTagCompound tag) {
        this.func_145839_a(tag);
        this.face = tag.func_150297_b("hit_direction", 99) ? EnumFacing.func_82600_a((int)tag.func_74771_c("hit_direction")) : null;
    }

    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }

    public void onDataPacket(NetworkManager network, SPacketUpdateTileEntity packet) {
        this.handleUpdateTag(packet.func_148857_g());
    }
}

