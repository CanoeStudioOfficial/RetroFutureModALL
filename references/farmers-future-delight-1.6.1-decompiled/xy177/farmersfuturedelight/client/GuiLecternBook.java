/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreenBook
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.Container
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.ITextComponent$Serializer
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.relauncher.ReflectionHelper
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.lang.reflect.Method;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import xy177.farmersfuturedelight.common.inventory.ContainerLectern;

public class GuiLecternBook
extends GuiContainer {
    private static final Method UPDATE_BUTTONS = ReflectionHelper.findMethod(GuiScreenBook.class, (String)"updateButtons", (String)"func_146464_h", (Class[])new Class[0]);
    private final EntityPlayer player;
    private final ContainerLectern container;
    private ItemStack displayedBook = ItemStack.field_190927_a;
    private BookView view;

    public GuiLecternBook(EntityPlayer player, ContainerLectern container) {
        super((Container)container);
        this.player = player;
        this.container = container;
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        this.view = null;
        this.updateBook();
    }

    private void updateBook() {
        if (this.view == null || !ItemStack.func_77989_b((ItemStack)this.displayedBook, (ItemStack)this.container.getBook())) {
            this.displayedBook = this.container.getBook().func_77946_l();
            this.view = new BookView(this.displayedBook);
            this.view.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        }
        this.view.setPage(this.container.getPage());
    }

    public void func_73876_c() {
        super.func_73876_c();
        this.updateBook();
        this.view.func_73876_c();
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        this.updateBook();
        this.view.func_73863_a(mouseX, mouseY, partialTicks);
    }

    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
        this.view.click(mouseX, mouseY, mouseButton);
    }

    public void func_146281_b() {
        if (this.view != null) {
            this.view.func_146281_b();
        }
        super.func_146281_b();
    }

    private void sendButton(int button) {
        this.field_146297_k.field_71442_b.func_78756_a(this.container.field_75152_c, button);
    }

    private static ItemStack readableBook(ItemStack book) {
        if (book.func_77973_b() != Items.field_151099_bA) {
            return book;
        }
        ItemStack readable = new ItemStack(Items.field_151164_bB);
        NBTTagCompound tag = book.func_77942_o() ? book.func_77978_p().func_74737_b() : new NBTTagCompound();
        NBTTagList sourcePages = tag.func_150295_c("pages", 8);
        NBTTagList pages = new NBTTagList();
        for (int index = 0; index < sourcePages.func_74745_c(); ++index) {
            pages.func_74742_a((NBTBase)new NBTTagString(ITextComponent.Serializer.func_150696_a((ITextComponent)new TextComponentString(sourcePages.func_150307_f(index)))));
        }
        tag.func_74782_a("pages", (NBTBase)pages);
        tag.func_74778_a("title", "");
        tag.func_74778_a("author", "");
        readable.func_77982_d(tag);
        return readable;
    }

    private class BookView
    extends GuiScreenBook {
        private BookView(ItemStack book) {
            super(GuiLecternBook.this.player, GuiLecternBook.readableBook(book), false);
        }

        public void func_73866_w_() {
            super.func_73866_w_();
            if (((GuiLecternBook)GuiLecternBook.this).player.field_71075_bZ.field_75099_e) {
                GuiButton done = null;
                for (GuiButton button : this.field_146292_n) {
                    if (button.field_146127_k != 0) continue;
                    done = button;
                    break;
                }
                if (done != null) {
                    done.field_146120_f = 98;
                    done.field_146128_h = this.field_146294_l / 2 - 100;
                    this.func_189646_b(new GuiButton(3, this.field_146294_l / 2 + 2, done.field_146129_i, 98, 20, I18n.func_135052_a((String)"lectern.take_book", (Object[])new Object[0])));
                }
            }
        }

        protected void func_146284_a(GuiButton button) {
            if (!button.field_146124_l) {
                return;
            }
            if (button.field_146127_k == 0) {
                this.field_146297_k.field_71439_g.func_71053_j();
            } else if (button.field_146127_k == 1) {
                GuiLecternBook.this.sendButton(2);
            } else if (button.field_146127_k == 2) {
                GuiLecternBook.this.sendButton(1);
            } else if (button.field_146127_k == 3) {
                GuiLecternBook.this.sendButton(3);
            }
        }

        public boolean func_175276_a(ITextComponent component) {
            boolean handled = super.func_175276_a(component);
            int page = (Integer)ObfuscationReflectionHelper.getPrivateValue(GuiScreenBook.class, (Object)((Object)this), (String)"field_146484_x");
            if (page != GuiLecternBook.this.container.getPage()) {
                GuiLecternBook.this.sendButton(100 + page);
            }
            return handled;
        }

        private void setPage(int page) {
            ObfuscationReflectionHelper.setPrivateValue(GuiScreenBook.class, (Object)((Object)this), (Object)page, (String)"field_146484_x");
            try {
                UPDATE_BUTTONS.invoke((Object)this, new Object[0]);
            }
            catch (ReflectiveOperationException exception) {
                throw new IllegalStateException("Cannot update lectern page controls", exception);
            }
        }

        private void click(int mouseX, int mouseY, int button) throws IOException {
            super.func_73864_a(mouseX, mouseY, button);
        }
    }
}

