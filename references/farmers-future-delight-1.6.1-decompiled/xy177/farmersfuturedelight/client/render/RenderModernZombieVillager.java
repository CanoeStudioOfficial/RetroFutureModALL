/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelZombieVillager
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.RenderZombieVillager
 *  net.minecraft.client.renderer.entity.layers.LayerBipedArmor
 *  net.minecraft.client.renderer.entity.layers.LayerCustomHead
 *  net.minecraft.client.renderer.entity.layers.LayerElytra
 *  net.minecraft.client.renderer.entity.layers.LayerHeldItem
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.client.renderer.entity.layers.LayerVillagerArmor
 *  net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer
 *  net.minecraft.client.resources.IReloadableResourceManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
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
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import com.mojang.authlib.GameProfile;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelZombieVillager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderZombieVillager;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerElytra;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerVillagerArmor;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityZombieVillager;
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
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.FFDRenderLayerBridge;
import xy177.farmersfuturedelight.client.render.ModelModernZombieVillager;
import xy177.farmersfuturedelight.client.render.ModelModernZombieVillagerArmor;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDZombieVillagerState;

@SideOnly(value=Side.CLIENT)
@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class RenderModernZombieVillager
extends RenderLiving<EntityZombieVillager> {
    private static final String[] BADGES = new String[]{"stone", "iron", "gold", "emerald", "diamond"};
    private static final Map<ResourceLocation, String> HATS = new HashMap<ResourceLocation, String>();
    private static RenderModernZombieVillager adultRenderer;
    private static RenderModernZombieVillager babyRenderer;
    private static boolean reloadRegistered;
    private final ModelModernZombieVillager model;
    private final FFDRenderLayerBridge<EntityZombieVillager> externalLayers = new FFDRenderLayerBridge();

    private RenderModernZombieVillager(RenderManager manager, boolean baby) {
        super(manager, (ModelBase)new ModelModernZombieVillager(baby), 0.5f);
        this.model = (ModelModernZombieVillager)this.func_177087_b();
        this.func_177094_a(new ProfessionLayer());
        this.func_177094_a(new HeadLayer());
        this.func_177094_a((LayerRenderer)new WingsLayer());
        this.func_177094_a(new HeldItemLayer());
        this.func_177094_a((LayerRenderer)new ArmorLayer(baby));
        if (!reloadRegistered && Minecraft.func_71410_x().func_110442_L() instanceof IReloadableResourceManager) {
            ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a(resourceManager -> HATS.clear());
            reloadRegistered = true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void renderModern(RenderLivingEvent.Pre<?> event) {
        List layers;
        RenderModernZombieVillager renderer;
        if (event.getEntity().getClass() != EntityZombieVillager.class || event.getRenderer().getClass() != RenderZombieVillager.class || event.getRenderer().func_177087_b().getClass() != ModelZombieVillager.class) {
            return;
        }
        EntityZombieVillager zombie = (EntityZombieVillager)event.getEntity();
        if (zombie.func_70631_g_() && !FFDConfig.modernBabyModels) {
            return;
        }
        if (!FFDZombieVillagerState.canRender(zombie) || !RenderModernZombieVillager.hasVanillaLayers(event.getRenderer())) {
            return;
        }
        if (zombie.func_70631_g_()) {
            for (EntityEquipmentSlot slot : new EntityEquipmentSlot[]{EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET}) {
                ItemStack stack = zombie.func_184582_a(slot);
                if (!(stack.func_77973_b() instanceof ItemArmor) || !RenderModernZombieVillager.babyArmorMaterial(stack).isEmpty()) continue;
                return;
            }
        }
        if (adultRenderer == null) {
            adultRenderer = new RenderModernZombieVillager(Minecraft.func_71410_x().func_175598_ae(), false);
            babyRenderer = new RenderModernZombieVillager(Minecraft.func_71410_x().func_175598_ae(), true);
        }
        if (!renderer.externalLayers.synchronize((RenderLivingBase<EntityZombieVillager>)(renderer = zombie.func_70631_g_() ? babyRenderer : adultRenderer), layers = (List)ObfuscationReflectionHelper.getPrivateValue(RenderLivingBase.class, (Object)event.getRenderer(), (String)"field_177097_h"), renderer.field_177097_h)) {
            return;
        }
        if (!FFDRenderLayerBridge.cancelOriginalRender(event)) {
            return;
        }
        boolean outlines = (Boolean)ObfuscationReflectionHelper.getPrivateValue(Render.class, (Object)event.getRenderer(), (String)"field_188301_f");
        renderer.func_188297_a(outlines);
        try {
            renderer.func_76986_a((EntityLiving)zombie, event.getX(), event.getY(), event.getZ(), zombie.field_70177_z, event.getPartialRenderTick());
        }
        finally {
            renderer.func_188297_a(false);
        }
    }

    private static boolean hasVanillaLayers(RenderLivingBase<?> renderer) {
        List layers = (List)ObfuscationReflectionHelper.getPrivateValue(RenderLivingBase.class, renderer, (String)"field_177097_h");
        HashSet<Class> expected = new HashSet<Class>(Arrays.asList(LayerCustomHead.class, LayerElytra.class, LayerHeldItem.class, LayerVillagerArmor.class));
        for (LayerRenderer layer : layers) {
            if (FFDRenderLayerBridge.supports(layer) || expected.remove(layer.getClass())) continue;
            return false;
        }
        return expected.isEmpty();
    }

    private static NBTTagCompound state(EntityZombieVillager zombie) {
        return zombie.getEntityData().func_74775_l("farmers_future_delight:zombie_villager_client_state");
    }

    private static ResourceLocation texture(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/zombie_villager/" + path + ".png");
    }

    protected ResourceLocation getEntityTexture(EntityZombieVillager zombie) {
        return RenderModernZombieVillager.texture(zombie.func_70631_g_() ? "zombie_villager_baby" : "zombie_villager");
    }

    protected void applyRotations(EntityZombieVillager zombie, float age, float yaw, float partialTicks) {
        if (zombie.func_82230_o()) {
            yaw += (float)(Math.cos((float)MathHelper.func_76141_d((float)age) * 3.25f) * Math.PI * (double)0.4f);
        }
        super.func_77043_a((EntityLivingBase)zombie, age, yaw, partialTicks);
    }

    private static String hat(ResourceLocation location) {
        return HATS.computeIfAbsent(location, texture -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
    }

    static String babyArmorMaterial(ItemStack stack) {
        if (!(stack.func_77973_b() instanceof ItemArmor)) {
            return "";
        }
        ItemArmor armor = (ItemArmor)stack.func_77973_b();
        if (armor == FFDItems.NETHERITE_HELMET || armor == FFDItems.NETHERITE_CHESTPLATE || armor == FFDItems.NETHERITE_LEGGINGS || armor == FFDItems.NETHERITE_BOOTS) {
            return "netherite";
        }
        if (armor == FFDItems.TURTLE_HELMET) {
            return "turtle_scute";
        }
        ResourceLocation id = armor.getRegistryName();
        if (armor.getClass() != ItemArmor.class || id == null || !"minecraft".equals(id.func_110624_b())) {
            return "";
        }
        switch (armor.func_82812_d()) {
            case LEATHER: {
                return "leather";
            }
            case CHAIN: {
                return "chainmail";
            }
            case IRON: {
                return "iron";
            }
            case GOLD: {
                return "gold";
            }
            case DIAMOND: {
                return "diamond";
            }
        }
        return "";
    }

    private final class ArmorLayer
    extends LayerBipedArmor {
        private final Map<EntityEquipmentSlot, ModelBiped> models;
        private final boolean baby;

        private ArmorLayer(boolean baby) {
            super((RenderLivingBase)RenderModernZombieVillager.this);
            this.models = new EnumMap<EntityEquipmentSlot, ModelBiped>(EntityEquipmentSlot.class);
            this.baby = baby;
            for (EntityEquipmentSlot slot : new EntityEquipmentSlot[]{EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET}) {
                this.models.put(slot, new ModelModernZombieVillagerArmor(baby, slot));
            }
        }

        protected void func_177177_a() {
        }

        public ModelBiped getModelFromSlot(EntityEquipmentSlot slot) {
            return this.models.get(slot);
        }

        public ResourceLocation getArmorResource(Entity entity, ItemStack stack, EntityEquipmentSlot slot, String type) {
            String material;
            if (this.baby && !(material = RenderModernZombieVillager.babyArmorMaterial(stack)).isEmpty()) {
                return RenderModernZombieVillager.texture("armor/baby/" + material + (type == null ? "" : "_" + type));
            }
            return super.getArmorResource(entity, stack, slot, type);
        }
    }

    private final class WingsLayer
    extends LayerElytra {
        private WingsLayer() {
            super((RenderLivingBase)RenderModernZombieVillager.this);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void func_177141_a(EntityLivingBase entity, float limbSwing, float limbAmount, float partialTicks, float age, float yaw, float pitch, float scale) {
            GlStateManager.func_179094_E();
            try {
                if (entity.func_70631_g_()) {
                    GlStateManager.func_179109_b((float)0.0f, (float)5.0E-4f, (float)0.05f);
                }
                super.func_177141_a(entity, limbSwing, limbAmount, partialTicks, age, yaw, pitch, scale);
            }
            finally {
                GlStateManager.func_179121_F();
            }
        }
    }

    private final class HeadLayer
    implements LayerRenderer<EntityZombieVillager> {
        private HeadLayer() {
        }

        public void doRenderLayer(EntityZombieVillager zombie, float limbSwing, float limbAmount, float partialTicks, float age, float yaw, float pitch, float scale) {
            ItemStack stack = zombie.func_184582_a(EntityEquipmentSlot.HEAD);
            if (stack.func_190926_b() || stack.func_77973_b() instanceof ItemArmor && ((ItemArmor)stack.func_77973_b()).func_185083_B_() == EntityEquipmentSlot.HEAD) {
                return;
            }
            GlStateManager.func_179094_E();
            ((RenderModernZombieVillager)RenderModernZombieVillager.this).model.field_78116_c.func_78794_c(scale);
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            if (stack.func_77973_b() == Items.field_151144_bL) {
                GlStateManager.func_179109_b((float)0.0f, (float)-0.07421875f, (float)0.0f);
                GlStateManager.func_179152_a((float)1.1875f, (float)-1.1875f, (float)-1.1875f);
                GameProfile profile = null;
                NBTTagCompound data = stack.func_77978_p();
                if (data != null && data.func_150297_b("SkullOwner", 10)) {
                    profile = NBTUtil.func_152459_a((NBTTagCompound)data.func_74775_l("SkullOwner"));
                } else if (data != null && data.func_150297_b("SkullOwner", 8) && !data.func_74779_i("SkullOwner").trim().isEmpty()) {
                    profile = TileEntitySkull.func_174884_b((GameProfile)new GameProfile((UUID)null, data.func_74779_i("SkullOwner")));
                    data.func_74782_a("SkullOwner", (NBTBase)NBTUtil.func_180708_a((NBTTagCompound)new NBTTagCompound(), (GameProfile)profile));
                }
                TileEntitySkullRenderer.field_147536_b.func_188190_a(-0.5f, 0.0f, -0.5f, EnumFacing.UP, 180.0f, stack.func_77960_j(), profile, -1, limbSwing);
            } else {
                GlStateManager.func_179109_b((float)0.0f, (float)-0.3671875f, (float)0.0f);
                GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                GlStateManager.func_179152_a((float)0.625f, (float)-0.625f, (float)-0.625f);
                Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)zombie, stack, ItemCameraTransforms.TransformType.HEAD);
            }
            GlStateManager.func_179121_F();
        }

        public boolean func_177142_b() {
            return false;
        }
    }

    private final class HeldItemLayer
    implements LayerRenderer<EntityZombieVillager> {
        private HeldItemLayer() {
        }

        public void doRenderLayer(EntityZombieVillager zombie, float limbSwing, float limbAmount, float partialTicks, float age, float yaw, float pitch, float scale) {
            boolean right = zombie.func_184591_cq() == EnumHandSide.RIGHT;
            this.renderItem(zombie, right ? zombie.func_184614_ca() : zombie.func_184592_cb(), EnumHandSide.RIGHT, scale);
            this.renderItem(zombie, right ? zombie.func_184592_cb() : zombie.func_184614_ca(), EnumHandSide.LEFT, scale);
        }

        private void renderItem(EntityZombieVillager zombie, ItemStack stack, EnumHandSide side, float scale) {
            boolean left;
            if (stack.func_190926_b()) {
                return;
            }
            GlStateManager.func_179094_E();
            RenderModernZombieVillager.this.model.func_187073_a(scale, side);
            GlStateManager.func_179114_b((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            boolean bl = left = side == EnumHandSide.LEFT;
            GlStateManager.func_179109_b((float)(zombie.func_70631_g_() ? 0.0f : (left ? -1.0f : 1.0f) / 16.0f), (float)(zombie.func_70631_g_() ? 0.0625f : 0.125f), (float)(zombie.func_70631_g_() ? -0.28125f : -0.625f));
            Minecraft.func_71410_x().func_175597_ag().func_187462_a((EntityLivingBase)zombie, stack, left ? ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND : ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, left);
            GlStateManager.func_179121_F();
        }

        public boolean func_177142_b() {
            return false;
        }
    }

    private final class ProfessionLayer
    implements LayerRenderer<EntityZombieVillager> {
        private ProfessionLayer() {
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void doRenderLayer(EntityZombieVillager zombie, float limbSwing, float limbAmount, float partialTicks, float age, float yaw, float pitch, float scale) {
            boolean showTypeHead;
            if (zombie.func_82150_aj()) {
                return;
            }
            NBTTagCompound state = RenderModernZombieVillager.state(zombie);
            String type = state.func_74779_i("type");
            String profession = state.func_74779_i("profession");
            ResourceLocation typeTexture = RenderModernZombieVillager.texture((zombie.func_70631_g_() ? "baby/" : "type/") + type);
            ResourceLocation professionTexture = RenderModernZombieVillager.texture("profession/" + profession);
            String professionHat = "none".equals(profession) ? "none" : RenderModernZombieVillager.hat(professionTexture);
            ((RenderModernZombieVillager)RenderModernZombieVillager.this).model.field_78116_c.field_78806_j = showTypeHead = "none".equals(professionHat) || "partial".equals(professionHat) && !"full".equals(RenderModernZombieVillager.hat(RenderModernZombieVillager.texture("type/" + type)));
            try {
                RenderModernZombieVillager.this.func_110776_a(typeTexture);
                GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                RenderModernZombieVillager.this.model.func_78088_a((Entity)zombie, limbSwing, limbAmount, age, yaw, pitch, scale);
            }
            finally {
                ((RenderModernZombieVillager)RenderModernZombieVillager.this).model.field_78116_c.field_78806_j = true;
            }
            if (zombie.func_70631_g_() || "none".equals(profession)) {
                return;
            }
            RenderModernZombieVillager.this.func_110776_a(professionTexture);
            RenderModernZombieVillager.this.model.func_78088_a((Entity)zombie, limbSwing, limbAmount, age, yaw, pitch, scale);
            if ("nitwit".equals(profession)) {
                return;
            }
            int level = Math.max(1, Math.min(5, state.func_74762_e("level")));
            RenderModernZombieVillager.this.func_110776_a(RenderModernZombieVillager.texture("profession_level/" + BADGES[level - 1]));
            RenderModernZombieVillager.this.model.func_78088_a((Entity)zombie, limbSwing, limbAmount, age, yaw, pitch, scale);
        }

        public boolean func_177142_b() {
            return true;
        }
    }
}

