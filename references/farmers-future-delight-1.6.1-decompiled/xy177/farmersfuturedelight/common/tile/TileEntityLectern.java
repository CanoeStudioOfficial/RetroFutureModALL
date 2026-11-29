/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandSenderWrapper
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemWrittenBook
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.ITextComponent$Serializer
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentUtils
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandSenderWrapper;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemWrittenBook;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentUtils;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockLectern;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class TileEntityLectern
extends TileEntity {
    private ItemStack book = ItemStack.field_190927_a;
    private int page;
    private int pageCount = 1;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public ItemStack getBook() {
        return this.book;
    }

    public void setBook(ItemStack stack) {
        this.setBook(stack, null);
    }

    public void setBook(ItemStack stack, @Nullable EntityPlayer player) {
        BlockPos pos;
        IBlockState state;
        ItemStack itemStack = this.book = stack.func_190926_b() ? ItemStack.field_190927_a : stack.func_77946_l();
        if (!this.book.func_190926_b()) {
            this.book.func_190920_e(1);
        }
        this.resolveBook(player);
        this.page = 0;
        this.pageCount = TileEntityLectern.getPageCount(this.book);
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && (state = this.field_145850_b.func_180495_p(pos = this.func_174877_v())).func_177230_c() instanceof BlockLectern) {
            this.field_145850_b.func_180501_a(pos, state.func_177226_a((IProperty)BlockLectern.HAS_BOOK, (Comparable)Boolean.valueOf(!this.book.func_190926_b())).func_177226_a((IProperty)BlockLectern.POWERED, (Comparable)Boolean.valueOf(false)), 3);
            this.field_145850_b.func_175685_c(pos.func_177977_b(), state.func_177230_c(), false);
            this.field_145850_b.func_175666_e(pos, state.func_177230_c());
        }
        this.func_70296_d();
        this.notifyUpdate();
    }

    public ItemStack removeBook() {
        return this.removeBook(true);
    }

    public ItemStack removeBook(boolean updateState) {
        IBlockState state;
        ItemStack removed = this.book;
        this.book = ItemStack.field_190927_a;
        this.page = 0;
        this.pageCount = 1;
        if (updateState && this.field_145850_b != null && !this.field_145850_b.field_72995_K && (state = this.field_145850_b.func_180495_p(this.field_174879_c)).func_177230_c() instanceof BlockLectern) {
            this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockLectern.HAS_BOOK, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)BlockLectern.POWERED, (Comparable)Boolean.valueOf(false)), 3);
            this.field_145850_b.func_175685_c(this.field_174879_c.func_177977_b(), state.func_177230_c(), false);
            this.field_145850_b.func_175666_e(this.field_174879_c, state.func_177230_c());
        }
        this.func_70296_d();
        this.notifyUpdate();
        return removed;
    }

    public int getPage() {
        return this.page;
    }

    public void onLoad() {
        if (this.resolveBook(null)) {
            this.func_70296_d();
            this.notifyUpdate();
        }
    }

    private boolean resolveBook(@Nullable EntityPlayer player) {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K || this.book.func_77973_b() != Items.field_151164_bB || !this.book.func_77942_o() || this.book.func_77978_p().func_74767_n("resolved")) {
            return false;
        }
        NBTTagCompound tag = this.book.func_77978_p();
        tag.func_74757_a("resolved", true);
        if (!ItemWrittenBook.func_77828_a((NBTTagCompound)tag)) {
            return true;
        }
        EntityPlayer delegate = player == null ? this.field_145850_b.func_73046_m() : player;
        CommandSenderWrapper sender = new CommandSenderWrapper((ICommandSender)delegate, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5), this.field_174879_c, Integer.valueOf(2), (Entity)player, Boolean.valueOf(false));
        NBTTagList pages = tag.func_150295_c("pages", 8);
        for (int index = 0; index < pages.func_74745_c(); ++index) {
            ITextComponent component;
            String text = pages.func_150307_f(index);
            try {
                component = ITextComponent.Serializer.func_186877_b((String)text);
                component = TextComponentUtils.func_179985_a((ICommandSender)sender, (ITextComponent)component, (Entity)player);
            }
            catch (Exception exception) {
                component = new TextComponentString(text);
            }
            pages.func_150304_a(index, (NBTBase)new NBTTagString(ITextComponent.Serializer.func_150696_a((ITextComponent)component)));
        }
        tag.func_74782_a("pages", (NBTBase)pages);
        return true;
    }

    public void setPage(int requestedPage) {
        IBlockState state;
        int nextPage = MathHelper.func_76125_a((int)requestedPage, (int)0, (int)Math.max(0, this.pageCount - 1));
        if (nextPage == this.page || this.book.func_190926_b()) {
            return;
        }
        this.page = nextPage;
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && (state = this.field_145850_b.func_180495_p(this.field_174879_c)).func_177230_c() instanceof BlockLectern) {
            this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockLectern.POWERED, (Comparable)Boolean.valueOf(true)), 3);
            this.field_145850_b.func_175685_c(this.field_174879_c.func_177977_b(), state.func_177230_c(), false);
            this.field_145850_b.func_175684_a(this.field_174879_c, state.func_177230_c(), 2);
            this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.BOOK_PAGE_TURN, SoundCategory.BLOCKS, 1.0f, 0.9f + this.field_145850_b.field_73012_v.nextFloat() * 0.1f);
            this.field_145850_b.func_175666_e(this.field_174879_c, state.func_177230_c());
        }
        this.func_70296_d();
        this.notifyUpdate();
    }

    public int getRedstoneSignal() {
        if (this.book.func_190926_b()) {
            return 0;
        }
        float progress = this.pageCount > 1 ? (float)this.page / (float)(this.pageCount - 1) : 1.0f;
        return MathHelper.func_76141_d((float)(progress * 14.0f)) + 1;
    }

    public boolean isUsableByPlayer(EntityPlayer player) {
        return this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_70092_e((double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }

    public NBTTagCompound func_189515_b(NBTTagCompound compound) {
        super.func_189515_b(compound);
        if (!this.book.func_190926_b()) {
            compound.func_74782_a("Book", (NBTBase)this.book.func_77955_b(new NBTTagCompound()));
            compound.func_74768_a("Page", this.page);
        }
        return compound;
    }

    public void func_145839_a(NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.book = compound.func_150297_b("Book", 10) ? new ItemStack(compound.func_74775_l("Book")) : ItemStack.field_190927_a;
        this.pageCount = TileEntityLectern.getPageCount(this.book);
        this.page = MathHelper.func_76125_a((int)compound.func_74762_e("Page"), (int)0, (int)Math.max(0, this.pageCount - 1));
    }

    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }

    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }

    public void onDataPacket(NetworkManager manager, SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
    }

    private void notifyUpdate() {
        if (this.field_145850_b != null) {
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        }
    }

    private static int getPageCount(ItemStack book) {
        if (book.func_190926_b() || !book.func_77942_o()) {
            return 1;
        }
        NBTTagList pages = book.func_77978_p().func_150295_c("pages", 8);
        return Math.max(1, pages.func_74745_c());
    }
}

