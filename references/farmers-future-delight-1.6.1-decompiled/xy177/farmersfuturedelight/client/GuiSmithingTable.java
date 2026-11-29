/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.item.EntityArmorStand
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.inventory.EntityEquipmentSlot$Type
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package xy177.farmersfuturedelight.client;

import java.nio.FloatBuffer;
import java.util.Arrays;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import xy177.farmersfuturedelight.api.ArmorTrims;
import xy177.farmersfuturedelight.common.inventory.ContainerSmithingTable;
import xy177.farmersfuturedelight.common.item.ItemArmorTrimTemplate;

public final class GuiSmithingTable
extends GuiContainer {
    private static final ResourceLocation BACKGROUND = new ResourceLocation("farmers_future_delight", "textures/gui/container/smithing.png");
    private static final ResourceLocation[] TEMPLATES = GuiSmithingTable.slots("smithing_template_armor_trim", "smithing_template_netherite_upgrade");
    private static final ResourceLocation[] ARMOR = GuiSmithingTable.slots("helmet", "chestplate", "leggings", "boots");
    private static final ResourceLocation[] MATERIALS = GuiSmithingTable.slots("ingot", "redstone_dust", "lapis_lazuli", "quartz", "diamond", "emerald", "amethyst_shard");
    private static final ResourceLocation ERROR = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/smithing/error.png");
    private final InventoryPlayer playerInventory;
    private final EntityArmorStand preview;
    private int ticks;

    public GuiSmithingTable(InventoryPlayer playerInventory, World world, BlockPos pos) {
        super((Container)new ContainerSmithingTable(playerInventory, world, pos));
        this.playerInventory = playerInventory;
        this.preview = new EntityArmorStand(world);
        NBTTagCompound data = new NBTTagCompound();
        data.func_74757_a("ShowArms", true);
        data.func_74757_a("NoBasePlate", true);
        this.preview.func_70037_a(data);
        this.preview.field_70761_aq = 210.0f;
        this.preview.field_70760_ar = 210.0f;
        this.preview.field_70177_z = 210.0f;
        this.preview.field_70126_B = 210.0f;
        this.preview.field_70759_as = 210.0f;
        this.preview.field_70758_at = 210.0f;
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    protected void func_146979_b(int mouseX, int mouseY) {
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.farmers_future_delight.upgrade", (Object[])new Object[0]), 44, 15, 0x404040);
        this.field_146289_q.func_78276_b(this.playerInventory.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 94, 0x404040);
    }

    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(BACKGROUND);
        GuiSmithingTable.func_146110_a((int)this.field_147003_i, (int)this.field_147009_r, (float)0.0f, (float)0.0f, (int)this.field_146999_f, (int)this.field_147000_g, (float)256.0f, (float)256.0f);
        this.drawEmptySlot(0, TEMPLATES);
        if (this.hasTrimTemplate()) {
            this.drawEmptySlot(1, ARMOR);
            this.drawEmptySlot(2, MATERIALS);
        }
        if (this.hasRecipeError()) {
            this.field_146297_k.func_110434_K().func_110577_a(ERROR);
            GuiSmithingTable.func_146110_a((int)(this.field_147003_i + 65), (int)(this.field_147009_r + 46), (float)0.0f, (float)0.0f, (int)28, (int)21, (float)28.0f, (float)21.0f);
        }
        this.drawPreview();
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
        if (this.hasTrimTemplate()) {
            if (this.emptySlotHovered(1, mouseX, mouseY)) {
                this.func_146279_a(I18n.func_135052_a((String)"item.farmers_future_delight.smithing_template.armor_trim.base_slot_description", (Object[])new Object[0]), mouseX, mouseY);
            } else if (this.emptySlotHovered(2, mouseX, mouseY)) {
                this.func_146279_a(I18n.func_135052_a((String)"item.farmers_future_delight.smithing_template.armor_trim.additions_slot_description", (Object[])new Object[0]), mouseX, mouseY);
            }
        }
    }

    public void func_73876_c() {
        super.func_73876_c();
        this.ticks = (this.ticks + 1) % 1680;
    }

    private static ResourceLocation[] slots(String ... names) {
        return (ResourceLocation[])Arrays.stream(names).map(name -> new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/slot/" + name + ".png")).toArray(ResourceLocation[]::new);
    }

    private boolean hasTrimTemplate() {
        return this.field_147002_h.func_75139_a(0).func_75211_c().func_77973_b() instanceof ItemArmorTrimTemplate;
    }

    private boolean emptySlotHovered(int index, int mouseX, int mouseY) {
        return !this.field_147002_h.func_75139_a(index).func_75216_d() && this.func_146978_c(8 + index * 18, 48, 16, 16, mouseX, mouseY);
    }

    private void drawEmptySlot(int index, ResourceLocation[] icons) {
        if (this.field_147002_h.func_75139_a(index).func_75216_d()) {
            return;
        }
        this.field_146297_k.func_110434_K().func_110577_a(icons[this.ticks / 30 % icons.length]);
        GuiSmithingTable.func_146110_a((int)(this.field_147003_i + 8 + index * 18), (int)(this.field_147009_r + 48), (float)0.0f, (float)0.0f, (int)16, (int)16, (float)16.0f, (float)16.0f);
    }

    private boolean hasRecipeError() {
        return ((ContainerSmithingTable)this.field_147002_h).hasRecipeError();
    }

    private void drawPreview() {
        for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            this.preview.func_184201_a(slot, ItemStack.field_190927_a);
        }
        ItemStack result = this.field_147002_h.func_75139_a(3).func_75211_c();
        if (!result.func_190926_b()) {
            ArmorTrims.Armor armor = ArmorTrims.getArmor(result);
            EntityEquipmentSlot slot = armor == null ? EntityLiving.func_184640_d((ItemStack)result) : armor.slot;
            this.preview.func_184201_a(slot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR ? slot : EntityEquipmentSlot.OFFHAND, result.func_77946_l());
        }
        GlStateManager.func_179142_g();
        GlStateManager.func_179091_B();
        RenderHelper.func_74519_b();
        GuiSmithingTable.previewLight(16384, new Vec3d(0.2, -1.0, 1.0));
        GuiSmithingTable.previewLight(16385, new Vec3d(-0.2, -1.0, 0.0));
        float brightnessX = OpenGlHelper.lastBrightnessX;
        float brightnessY = OpenGlHelper.lastBrightnessY;
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)this.field_147003_i + 141.0f), (float)((float)this.field_147009_r + 75.0f), (float)50.0f);
        GlStateManager.func_179152_a((float)25.0f, (float)25.0f, (float)-25.0f);
        GlStateManager.func_179114_b((float)25.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        RenderManager manager = this.field_146297_k.func_175598_ae();
        boolean shadows = manager.func_178627_a();
        float viewYaw = manager.field_78735_i;
        manager.func_178631_a(180.0f);
        manager.func_178633_a(false);
        manager.func_188391_a((Entity)this.preview, 0.0, 0.0, 0.0, 210.0f, 1.0f, false);
        manager.func_178633_a(shadows);
        manager.func_178631_a(viewYaw);
        GlStateManager.func_179121_F();
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)brightnessX, (float)brightnessY);
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    private static void previewLight(int light, Vec3d direction) {
        Vec3d normal = direction.func_72432_b();
        FloatBuffer position = BufferUtils.createFloatBuffer((int)4);
        position.put(new float[]{(float)normal.field_72450_a, (float)normal.field_72448_b, (float)normal.field_72449_c, 0.0f});
        position.flip();
        GL11.glLight((int)light, (int)4611, (FloatBuffer)position);
    }
}

