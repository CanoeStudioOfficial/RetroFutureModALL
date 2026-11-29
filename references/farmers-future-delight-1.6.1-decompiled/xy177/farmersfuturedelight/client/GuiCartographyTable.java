/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.Container
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.storage.MapData
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.block.Block;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;
import xy177.farmersfuturedelight.common.inventory.ContainerCartographyTable;
import xy177.farmersfuturedelight.common.tile.TileEntityCartographyTable;

public class GuiCartographyTable
extends GuiContainer {
    private static final ResourceLocation BACKGROUND = new ResourceLocation("farmers_future_delight", "textures/gui/container/cartography_table.png");
    private static final ResourceLocation ERROR = GuiCartographyTable.sprite("cartography_table/error");
    private static final ResourceLocation SCALED_MAP = GuiCartographyTable.sprite("cartography_table/scaled_map");
    private static final ResourceLocation DUPLICATED_MAP = GuiCartographyTable.sprite("cartography_table/duplicated_map");
    private static final ResourceLocation MAP = GuiCartographyTable.sprite("cartography_table/map");
    private static final ResourceLocation LOCKED = GuiCartographyTable.sprite("cartography_table/locked");
    private final InventoryPlayer playerInventory;
    private final TileEntityCartographyTable table;

    public GuiCartographyTable(InventoryPlayer playerInventory, TileEntityCartographyTable table) {
        super((Container)new ContainerCartographyTable(playerInventory, table));
        this.playerInventory = playerInventory;
        this.table = ((ContainerCartographyTable)this.field_147002_h).getWorkInventory();
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }

    protected void func_146979_b(int mouseX, int mouseY) {
        this.field_146289_q.func_78276_b(this.table.func_145748_c_().func_150260_c(), 8, 6, 0x404040);
        this.field_146289_q.func_78276_b(this.playerInventory.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 94, 0x404040);
    }

    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.func_179140_f();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(BACKGROUND);
        GuiCartographyTable.func_146110_a((int)this.field_147003_i, (int)this.field_147009_r, (float)0.0f, (float)0.0f, (int)this.field_146999_f, (int)this.field_147000_g, (float)256.0f, (float)256.0f);
        this.drawMapPreview();
    }

    private void drawMapPreview() {
        MapData mapData = this.table.getMapData();
        ItemStack additional = this.table.func_70301_a(1);
        int operation = this.table.getOperation();
        if ((additional.func_77973_b() == Items.field_151121_aF || additional.func_77973_b() == Item.func_150898_a((Block)Blocks.field_150410_aZ)) && operation == 0) {
            this.drawSprite(ERROR, 35, 31, 28, 21);
        }
        if (operation == 1) {
            this.drawSprite(SCALED_MAP, 67, 13, 66, 66);
            this.drawMap(mapData, 85, 31, 0.226f);
        } else if (operation == 2) {
            this.drawSprite(DUPLICATED_MAP, 83, 13, 50, 66);
            this.drawMap(mapData, 86, 16, 0.34f);
            this.drawSprite(DUPLICATED_MAP, 67, 29, 50, 66);
            this.drawMap(mapData, 70, 32, 0.34f);
        } else if (operation == 3) {
            this.drawSprite(MAP, 67, 13, 66, 66);
            this.drawMap(mapData, 71, 17, 0.45f);
            this.drawSprite(LOCKED, 118, 60, 10, 14);
        } else {
            this.drawSprite(MAP, 67, 13, 66, 66);
            this.drawMap(mapData, 71, 17, 0.45f);
        }
    }

    private void drawMap(MapData mapData, int x, int y, float scale) {
        if (mapData == null) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(this.field_147003_i + x), (float)(this.field_147009_r + y), (float)0.0f);
        GlStateManager.func_179152_a((float)scale, (float)scale, (float)1.0f);
        GlStateManager.func_179097_i();
        this.field_146297_k.field_71460_t.func_147701_i().func_148250_a(mapData, true);
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
    }

    private void drawSprite(ResourceLocation texture, int x, int y, int width, int height) {
        this.field_146297_k.func_110434_K().func_110577_a(texture);
        GuiCartographyTable.func_146110_a((int)(this.field_147003_i + x), (int)(this.field_147009_r + y), (float)0.0f, (float)0.0f, (int)width, (int)height, (float)width, (float)height);
        this.field_146297_k.func_110434_K().func_110577_a(BACKGROUND);
    }

    private static ResourceLocation sprite(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/" + path + ".png");
    }
}

