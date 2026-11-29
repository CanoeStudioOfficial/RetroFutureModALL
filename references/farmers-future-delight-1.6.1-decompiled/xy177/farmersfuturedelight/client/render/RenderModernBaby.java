/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerBipedArmor
 *  net.minecraft.client.renderer.entity.layers.LayerElytra
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityHusk
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.monster.EntityPolarBear
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.passive.EntityChicken
 *  net.minecraft.entity.passive.EntityCow
 *  net.minecraft.entity.passive.EntityDonkey
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.entity.passive.EntityLlama
 *  net.minecraft.entity.passive.EntityMooshroom
 *  net.minecraft.entity.passive.EntityMule
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.entity.passive.EntityPig
 *  net.minecraft.entity.passive.EntityRabbit
 *  net.minecraft.entity.passive.EntitySheep
 *  net.minecraft.entity.passive.EntitySkeletonHorse
 *  net.minecraft.entity.passive.EntityWolf
 *  net.minecraft.entity.passive.EntityZombieHorse
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.inventory.EntityEquipmentSlot$Type
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTUtil
 *  net.minecraft.tileentity.TileEntitySkull
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraftforge.client.ForgeHooksClient
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client.render;

import com.mojang.authlib.GameProfile;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerElytra;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityHusk;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityMule;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.passive.EntityZombieHorse;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.client.model.ModelModernBaby;
import xy177.farmersfuturedelight.client.model.ModelModernBabyArmor;
import xy177.farmersfuturedelight.client.render.FFDModernHorseTextures;
import xy177.farmersfuturedelight.client.render.FFDRenderLayerBridge;
import xy177.farmersfuturedelight.client.render.LayerLeatherHorseArmor;
import xy177.farmersfuturedelight.client.render.RenderModernOcelot;
import xy177.farmersfuturedelight.client.render.RenderModernZombieVillager;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.FFDMooshroomData;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class RenderModernBaby
extends RenderLiving<EntityLiving> {
    private static final Map<String, RenderModernBaby> RENDERERS = new HashMap<String, RenderModernBaby>();
    private final String kind;
    private final ModelModernBaby babyModel;
    private final FFDRenderLayerBridge<EntityLiving> externalLayers = new FFDRenderLayerBridge();

    private RenderModernBaby(RenderManager manager, String kind) {
        super(manager, (ModelBase)new ModelModernBaby(kind), "rabbit_adult".equals(kind) ? 0.3f : 0.25f);
        this.kind = kind;
        this.babyModel = (ModelModernBaby)this.field_77045_g;
        if ("sheep".equals(kind)) {
            this.func_177094_a(new BabyOverlay(this, "sheep/sheep_wool_baby", new ModelModernBaby("sheep_wool")));
        }
        if ("wolf".equals(kind)) {
            this.func_177094_a(new BabyOverlay(this, "wolf/wolf_collar_baby", this.babyModel));
        }
        if ("zombie".equals(kind) || "zombie_pigman".equals(kind)) {
            this.func_177094_a(new BabyEquipment());
            this.func_177094_a((LayerRenderer)new BabyArmor());
            this.func_177094_a((LayerRenderer)new LayerElytra((RenderLivingBase)this));
        }
    }

    public static String modelKind(EntityLiving entity) {
        Class<?> type = entity.getClass();
        if (type == EntityCow.class || type == EntityMooshroom.class) {
            return "cow";
        }
        if (type == EntitySheep.class) {
            return "sheep";
        }
        if (type == EntityPig.class) {
            return "pig";
        }
        if (type == EntityWolf.class) {
            return "wolf";
        }
        if (type == EntityOcelot.class) {
            return "ocelot";
        }
        if (type == EntityChicken.class) {
            return "chicken";
        }
        if (type == EntityRabbit.class) {
            return entity.func_70631_g_() ? "rabbit" : "rabbit_adult";
        }
        if (type == EntityPolarBear.class) {
            return "polar_bear";
        }
        if (type == EntityHorse.class || type == EntityZombieHorse.class || type == EntitySkeletonHorse.class) {
            return "horse";
        }
        if (type == EntityDonkey.class || type == EntityMule.class) {
            return "donkey";
        }
        if (type == EntityLlama.class) {
            return "llama";
        }
        if (type == EntityZombie.class || type == EntityHusk.class) {
            return "zombie";
        }
        if (type == EntityPigZombie.class) {
            return "zombie_pigman";
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void renderBaby(RenderLivingEvent.Pre<?> event) {
        boolean adultRabbit;
        boolean bl = adultRabbit = event.getEntity().getClass() == EntityRabbit.class && !event.getEntity().func_70631_g_();
        if (event.getEntity().getClass() == EntityOcelot.class && !event.getEntity().func_70631_g_()) {
            RenderModernOcelot.renderOcelot(event);
            return;
        }
        if (!((adultRabbit || FFDConfig.modernBabyModels && event.getEntity().func_70631_g_()) && event.getEntity() instanceof EntityLiving && !(event.getRenderer() instanceof RenderModernBaby) && event.getRenderer().getClass().getName().startsWith("net.minecraft.client.renderer.entity."))) {
            return;
        }
        EntityLiving entity = (EntityLiving)event.getEntity();
        String kind = RenderModernBaby.modelKind(entity);
        if (kind == null) {
            return;
        }
        List layers = (List)ObfuscationReflectionHelper.getPrivateValue(RenderLivingBase.class, (Object)event.getRenderer(), (String)"field_177097_h");
        for (EntityEquipmentSlot[] layer : layers) {
            String name = layer.getClass().getName();
            if (name.startsWith("net.minecraft.client.renderer.entity.") || layer.getClass() == LayerLeatherHorseArmor.class || FFDRenderLayerBridge.supports(layer)) continue;
            return;
        }
        RenderModernBaby renderer = RENDERERS.get(kind);
        if (renderer == null) {
            renderer = new RenderModernBaby(Minecraft.func_71410_x().func_175598_ae(), kind);
            RENDERERS.put(kind, renderer);
        }
        if (entity instanceof EntityZombie) {
            for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
                ItemStack stack = entity.func_184582_a(slot);
                if (slot.func_188453_a() != EntityEquipmentSlot.Type.ARMOR || !(stack.func_77973_b() instanceof ItemArmor) || !RenderModernZombieVillager.babyArmorMaterial(stack).isEmpty() && ForgeHooksClient.getArmorModel((EntityLivingBase)entity, (ItemStack)stack, (EntityEquipmentSlot)slot, (ModelBiped)renderer.babyModel) == renderer.babyModel) continue;
                return;
            }
        }
        if (!renderer.externalLayers.synchronize((RenderLivingBase<EntityLiving>)renderer, layers, renderer.field_177097_h)) {
            return;
        }
        if (!FFDRenderLayerBridge.cancelOriginalRender(event)) {
            return;
        }
        boolean outlines = (Boolean)ObfuscationReflectionHelper.getPrivateValue(Render.class, (Object)event.getRenderer(), (String)"field_188301_f");
        renderer.func_188297_a(outlines);
        try {
            renderer.func_76986_a(entity, event.getX(), event.getY(), event.getZ(), entity.field_70177_z, event.getPartialRenderTick());
        }
        finally {
            renderer.func_188297_a(false);
        }
    }

    public void func_76986_a(EntityLiving entity, double positionX, double positionY, double positionZ, float yaw, float partialTicks) {
        if (entity instanceof EntityWolf && ((EntityWolf)entity).func_70921_u()) {
            float shading = entity.func_70013_c() * ((EntityWolf)entity).func_70915_j(partialTicks);
            GlStateManager.func_179124_c((float)shading, (float)shading, (float)shading);
        }
        super.func_76986_a(entity, positionX, positionY, positionZ, yaw, partialTicks);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    protected void preRenderCallback(EntityLiving entity, float partialTicks) {
        if (entity instanceof EntityHusk) {
            GlStateManager.func_179152_a((float)1.0625f, (float)1.0625f, (float)1.0625f);
        }
    }

    protected float handleRotationFloat(EntityLiving entity, float partialTicks) {
        if (entity instanceof EntityChicken) {
            EntityChicken chicken = (EntityChicken)entity;
            float flap = chicken.field_70888_h + (chicken.field_70886_e - chicken.field_70888_h) * partialTicks;
            float speed = chicken.field_70884_g + (chicken.field_70883_f - chicken.field_70884_g) * partialTicks;
            return (MathHelper.func_76126_a((float)flap) + 1.0f) * speed;
        }
        return super.func_77044_a((EntityLivingBase)entity, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityLiving entity) {
        String path;
        if (entity instanceof EntityMooshroom) {
            path = "cow/mooshroom_" + (FFDMooshroomData.isBrown((EntityMooshroom)entity) ? "brown" : "red") + "_baby";
        } else if (entity instanceof EntityWolf) {
            EntityWolf wolf = (EntityWolf)entity;
            path = "wolf/" + (wolf.func_70909_n() ? "wolf_tame_baby" : (wolf.func_70919_bu() ? "wolf_angry_baby" : "wolf_baby"));
        } else if (entity instanceof EntityRabbit) {
            EntityRabbit rabbit = (EntityRabbit)entity;
            String[] variants = new String[]{"brown", "white", "black", "white_splotched", "gold", "salt"};
            String variant = "Toast".equals(TextFormatting.func_110646_a((String)rabbit.func_70005_c_())) ? "toast" : (rabbit.func_175531_cl() == 99 ? "caerbannog" : variants[MathHelper.func_76125_a((int)rabbit.func_175531_cl(), (int)0, (int)5)]);
            path = "rabbit/rabbit_" + variant + (rabbit.func_70631_g_() ? "_baby" : "");
        } else if (entity instanceof EntityOcelot) {
            int variant = ((EntityOcelot)entity).func_70913_u();
            path = variant == 0 ? "cat/ocelot_baby" : "cat/cat_" + (variant == 1 ? "black" : (variant == 2 ? "red" : "siamese")) + "_baby";
        } else {
            if (entity instanceof EntityHorse) {
                return FFDModernHorseTextures.get((EntityHorse)entity, true);
            }
            if (entity instanceof EntityZombieHorse) {
                path = "horse/horse_zombie_baby";
            } else if (entity instanceof EntitySkeletonHorse) {
                path = "horse/horse_skeleton_baby";
            } else if (entity instanceof EntityDonkey) {
                path = "horse/donkey_baby";
            } else if (entity instanceof EntityMule) {
                path = "horse/mule_baby";
            } else if (entity instanceof EntityLlama) {
                String[] variants = new String[]{"creamy", "white", "brown", "gray"};
                path = "llama/llama_" + variants[MathHelper.func_76125_a((int)((EntityLlama)entity).func_190719_dM(), (int)0, (int)3)] + "_baby";
            } else {
                path = entity instanceof EntityPigZombie ? "piglin/zombified_piglin_baby" : (entity instanceof EntityHusk ? "zombie/husk_baby" : (entity instanceof EntityZombie ? "zombie/zombie_baby" : ("cow".equals(this.kind) ? "cow/cow_temperate_baby" : ("pig".equals(this.kind) ? "pig/pig_temperate_baby" : ("chicken".equals(this.kind) ? "chicken/chicken_temperate_baby" : ("polar_bear".equals(this.kind) ? "bear/polarbear_baby" : "sheep/sheep_baby"))))));
            }
        }
        return RenderModernBaby.texture(path);
    }

    private static ResourceLocation texture(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/" + path + ".png");
    }

    private static final class BabyOverlay
    implements LayerRenderer<EntityLiving> {
        private final RenderModernBaby renderer;
        private final ResourceLocation texture;
        private final ModelModernBaby model;

        private BabyOverlay(RenderModernBaby renderer, String texture, ModelModernBaby model) {
            this.renderer = renderer;
            this.texture = RenderModernBaby.texture(texture);
            this.model = model;
        }

        public void doRenderLayer(EntityLiving entity, float swing, float amount, float partial, float age, float yaw, float pitch, float scale) {
            float[] color;
            if (entity.func_82150_aj()) {
                return;
            }
            if (entity instanceof EntitySheep) {
                EntitySheep sheep = (EntitySheep)entity;
                if (sheep.func_70892_o()) {
                    return;
                }
                if ("jeb_".equals(sheep.func_95999_t())) {
                    int cycle = sheep.field_70173_aa / 25 + sheep.func_145782_y();
                    float blend = ((float)(sheep.field_70173_aa % 25) + partial) / 25.0f;
                    float[] first = EntitySheep.func_175513_a((EnumDyeColor)EnumDyeColor.func_176764_b((int)(cycle % 16)));
                    float[] second = EntitySheep.func_175513_a((EnumDyeColor)EnumDyeColor.func_176764_b((int)((cycle + 1) % 16)));
                    color = new float[]{first[0] * (1.0f - blend) + second[0] * blend, first[1] * (1.0f - blend) + second[1] * blend, first[2] * (1.0f - blend) + second[2] * blend};
                } else {
                    color = EntitySheep.func_175513_a((EnumDyeColor)sheep.func_175509_cj());
                }
            } else {
                EntityWolf wolf = (EntityWolf)entity;
                if (!wolf.func_70909_n()) {
                    return;
                }
                color = wolf.func_175546_cu().func_193349_f();
            }
            this.renderer.func_110776_a(this.texture);
            GlStateManager.func_179131_c((float)color[0], (float)color[1], (float)color[2], (float)1.0f);
            this.model.func_178686_a(this.renderer.field_77045_g);
            this.model.func_78086_a((EntityLivingBase)entity, swing, amount, partial);
            this.model.func_78088_a((Entity)entity, swing, amount, age, yaw, pitch, scale);
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        }

        public boolean func_177142_b() {
            return true;
        }
    }

    private final class BabyEquipment
    implements LayerRenderer<EntityLiving> {
        private BabyEquipment() {
        }

        public void doRenderLayer(EntityLiving entity, float swing, float amount, float partial, float age, float yaw, float pitch, float scale) {
            boolean right = entity.func_184591_cq() == EnumHandSide.RIGHT;
            this.renderHeld(entity, right ? entity.func_184614_ca() : entity.func_184592_cb(), EnumHandSide.RIGHT, scale);
            this.renderHeld(entity, right ? entity.func_184592_cb() : entity.func_184614_ca(), EnumHandSide.LEFT, scale);
            ItemStack head = entity.func_184582_a(EntityEquipmentSlot.HEAD);
            if (head.func_190926_b() || head.func_77973_b() instanceof ItemArmor) {
                return;
            }
            GlStateManager.func_179094_E();
            ((RenderModernBaby)RenderModernBaby.this).babyModel.field_78116_c.func_78794_c(scale);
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
                Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)entity, head, ItemCameraTransforms.TransformType.HEAD);
            }
            GlStateManager.func_179121_F();
        }

        private void renderHeld(EntityLiving entity, ItemStack stack, EnumHandSide hand, float scale) {
            if (stack.func_190926_b()) {
                return;
            }
            GlStateManager.func_179094_E();
            RenderModernBaby.this.babyModel.func_187073_a(scale, hand);
            GlStateManager.func_179114_b((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179109_b((float)0.0f, (float)0.0625f, (float)-0.28125f);
            boolean left = hand == EnumHandSide.LEFT;
            Minecraft.func_71410_x().func_175597_ag().func_187462_a((EntityLivingBase)entity, stack, left ? ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND : ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, left);
            GlStateManager.func_179121_F();
        }

        public boolean func_177142_b() {
            return false;
        }
    }

    private final class BabyArmor
    extends LayerBipedArmor {
        private final Map<EntityEquipmentSlot, ModelBiped> models;

        private BabyArmor() {
            super((RenderLivingBase)RenderModernBaby.this);
            this.models = new EnumMap<EntityEquipmentSlot, ModelBiped>(EntityEquipmentSlot.class);
            for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
                if (slot.func_188453_a() != EntityEquipmentSlot.Type.ARMOR) continue;
                this.models.put(slot, new ModelModernBabyArmor(RenderModernBaby.this.kind, slot, RenderModernBaby.this.babyModel));
            }
        }

        protected void func_177177_a() {
        }

        public ModelBiped getModelFromSlot(EntityEquipmentSlot slot) {
            return this.models.get(slot);
        }

        public ResourceLocation getArmorResource(Entity entity, ItemStack stack, EntityEquipmentSlot slot, String overlay) {
            return RenderModernBaby.texture("equipment/humanoid_baby/" + RenderModernZombieVillager.babyArmorMaterial(stack) + (overlay == null ? "" : "_" + overlay));
        }
    }
}

