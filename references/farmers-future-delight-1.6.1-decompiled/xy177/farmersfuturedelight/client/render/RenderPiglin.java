/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerBipedArmor
 *  net.minecraft.client.renderer.entity.layers.LayerCustomHead
 *  net.minecraft.client.renderer.entity.layers.LayerHeldItem
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.inventory.EntityEquipmentSlot$Type
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTUtil
 *  net.minecraft.tileentity.TileEntitySkull
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import com.mojang.authlib.GameProfile;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelPiglin;
import xy177.farmersfuturedelight.client.model.ModelPiglinBabyArmor;
import xy177.farmersfuturedelight.client.render.RenderModernZombieVillager;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;

public final class RenderPiglin<T extends EntityLiving>
extends RenderLiving<T> {
    private final ModelBase adultModel = new ModelPiglin(false);
    private final ModelBase babyModel = new ModelPiglin(true);

    public RenderPiglin(RenderManager manager) {
        super(manager, (ModelBase)new ModelPiglin(false), 0.5f);
        this.func_177094_a(new LayerRenderer<T>(){
            private final LayerHeldItem adultHeld;
            {
                this.adultHeld = new LayerHeldItem((RenderLivingBase)RenderPiglin.this);
            }

            public void doRenderLayer(T entity, float limbSwing, float limbSwingAmount, float partialTicks, float age, float netHeadYaw, float headPitch, float scale) {
                if (!entity.func_70631_g_()) {
                    this.adultHeld.func_177141_a(entity, limbSwing, limbSwingAmount, partialTicks, age, netHeadYaw, headPitch, scale);
                    return;
                }
                boolean right = entity.func_184591_cq() == EnumHandSide.RIGHT;
                RenderPiglin.this.renderHeld(entity, right ? entity.func_184614_ca() : entity.func_184592_cb(), EnumHandSide.RIGHT, scale);
                RenderPiglin.this.renderHeld(entity, right ? entity.func_184592_cb() : entity.func_184614_ca(), EnumHandSide.LEFT, scale);
            }

            public boolean func_177142_b() {
                return false;
            }
        });
        this.func_177094_a((LayerRenderer)new PiglinArmor());
        this.func_177094_a(new LayerRenderer<T>(){
            private final LayerCustomHead adultHead;
            {
                this.adultHead = new LayerCustomHead(((ModelPiglin)((RenderPiglin)RenderPiglin.this).adultModel).field_78116_c);
            }

            public void doRenderLayer(T entity, float limbSwing, float limbSwingAmount, float partialTicks, float age, float netHeadYaw, float headPitch, float scale) {
                if (entity.func_70631_g_()) {
                    RenderPiglin.this.renderBabyHead(entity, scale, limbSwing);
                } else {
                    this.adultHead.func_177141_a(entity, limbSwing, limbSwingAmount, partialTicks, age, netHeadYaw, headPitch, scale);
                }
            }

            public boolean func_177142_b() {
                return false;
            }
        });
    }

    private void renderBabyHead(T entity, float scale, float swing) {
        ItemStack head = entity.func_184582_a(EntityEquipmentSlot.HEAD);
        if (head.func_190926_b() || head.func_77973_b() instanceof ItemArmor) {
            return;
        }
        GlStateManager.func_179094_E();
        ((ModelPiglin)this.babyModel).field_78116_c.func_78794_c(scale);
        if (head.func_77973_b() == Items.field_151144_bL) {
            GlStateManager.func_179152_a((float)1.1875f, (float)-1.1875f, (float)-1.1875f);
            GameProfile profile = null;
            NBTTagCompound data = head.func_77978_p();
            if (data != null && data.func_150297_b("SkullOwner", 10)) {
                profile = NBTUtil.func_152459_a((NBTTagCompound)data.func_74775_l("SkullOwner"));
            } else if (data != null && data.func_150297_b("SkullOwner", 8) && !data.func_74779_i("SkullOwner").trim().isEmpty()) {
                profile = TileEntitySkull.func_174884_b((GameProfile)new GameProfile(null, data.func_74779_i("SkullOwner")));
                data.func_74782_a("SkullOwner", (NBTBase)NBTUtil.func_180708_a((NBTTagCompound)new NBTTagCompound(), (GameProfile)profile));
            }
            TileEntitySkullRenderer.field_147536_b.func_188190_a(-0.5f, 0.0f, -0.5f, EnumFacing.UP, 180.0f, head.func_77960_j(), profile, -1, swing);
        } else {
            GlStateManager.func_179109_b((float)0.0f, (float)-0.25f, (float)0.0f);
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179152_a((float)0.625f, (float)-0.625f, (float)-0.625f);
            Minecraft.func_71410_x().func_175597_ag().func_178099_a(entity, head, ItemCameraTransforms.TransformType.HEAD);
        }
        GlStateManager.func_179121_F();
    }

    private void renderHeld(T entity, ItemStack stack, EnumHandSide hand, float scale) {
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        ((ModelPiglin)this.babyModel).func_187073_a(scale, hand);
        GlStateManager.func_179114_b((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179109_b((float)0.0f, (float)0.0625f, (float)-0.28125f);
        boolean left = hand == EnumHandSide.LEFT;
        Minecraft.func_71410_x().func_175597_ag().func_187462_a(entity, stack, left ? ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND : ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, left);
        GlStateManager.func_179121_F();
    }

    public void func_76986_a(T entity, double posX, double posY, double posZ, float yaw, float partialTicks) {
        this.field_77045_g = entity.func_70631_g_() ? this.babyModel : this.adultModel;
        this.field_76989_e = entity.func_70631_g_() ? 0.25f : 0.5f;
        super.func_76986_a(entity, posX, posY, posZ, yaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(T entity) {
        String name = entity instanceof EntityPigZombie ? "zombified_piglin" : (entity instanceof EntityPiglin && ((EntityPiglin)((Object)entity)).isBrute() ? "piglin_brute" : "piglin");
        return new ResourceLocation("farmers_future_delight", "textures/entity/piglin/" + name + (entity.func_70631_g_() ? "_baby" : "") + ".png");
    }

    protected void applyRotations(T entity, float age, float yaw, float partialTicks) {
        if (entity instanceof EntityPiglin && ((EntityPiglin)((Object)entity)).isConverting()) {
            yaw += (float)(Math.cos((double)age * 3.25) * Math.PI * 0.4);
        }
        super.func_77043_a(entity, age, yaw, partialTicks);
    }

    private final class PiglinAdultArmor
    extends ModelBiped {
        private PiglinAdultArmor(float size) {
            super(size);
        }

        public void func_78087_a(float swing, float amount, float age, float yaw, float pitch, float scale, Entity entity) {
            ModelBiped parent = (ModelBiped)RenderPiglin.this.adultModel;
            PiglinAdultArmor.func_178685_a((ModelRenderer)parent.field_78116_c, (ModelRenderer)this.field_78116_c);
            PiglinAdultArmor.func_178685_a((ModelRenderer)parent.field_78116_c, (ModelRenderer)this.field_178720_f);
            PiglinAdultArmor.func_178685_a((ModelRenderer)parent.field_78115_e, (ModelRenderer)this.field_78115_e);
            PiglinAdultArmor.func_178685_a((ModelRenderer)parent.field_178723_h, (ModelRenderer)this.field_178723_h);
            PiglinAdultArmor.func_178685_a((ModelRenderer)parent.field_178724_i, (ModelRenderer)this.field_178724_i);
            PiglinAdultArmor.func_178685_a((ModelRenderer)parent.field_178721_j, (ModelRenderer)this.field_178721_j);
            PiglinAdultArmor.func_178685_a((ModelRenderer)parent.field_178722_k, (ModelRenderer)this.field_178722_k);
        }
    }

    private final class PiglinArmor
    extends LayerBipedArmor {
        private final Map<EntityEquipmentSlot, ModelBiped> babyArmor;

        private PiglinArmor() {
            super((RenderLivingBase)RenderPiglin.this);
            this.babyArmor = new EnumMap<EntityEquipmentSlot, ModelBiped>(EntityEquipmentSlot.class);
            for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
                if (slot.func_188453_a() != EntityEquipmentSlot.Type.ARMOR) continue;
                this.babyArmor.put(slot, new ModelPiglinBabyArmor((ModelPiglin)RenderPiglin.this.babyModel, slot));
            }
        }

        protected void func_177177_a() {
            this.field_177189_c = new PiglinAdultArmor(0.5f);
            this.field_177186_d = new PiglinAdultArmor(1.02f);
        }

        public ModelBiped getModelFromSlot(EntityEquipmentSlot slot) {
            return RenderPiglin.this.field_77045_g == RenderPiglin.this.babyModel ? this.babyArmor.get(slot) : (ModelBiped)super.func_188360_a(slot);
        }

        public ResourceLocation getArmorResource(Entity entity, ItemStack stack, EntityEquipmentSlot slot, String overlay) {
            if (!(entity instanceof EntityLivingBase) || !((EntityLivingBase)entity).func_70631_g_()) {
                return super.getArmorResource(entity, stack, slot, overlay);
            }
            String material = RenderModernZombieVillager.babyArmorMaterial(stack);
            if (material.isEmpty()) {
                return super.getArmorResource(entity, stack, slot, overlay);
            }
            return new ResourceLocation("farmers_future_delight", "textures/entity/equipment/humanoid_baby/" + material + (overlay == null ? "" : "_" + overlay) + ".png");
        }
    }
}

