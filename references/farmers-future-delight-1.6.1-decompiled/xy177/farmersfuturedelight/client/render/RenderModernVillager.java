/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockBed
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.RenderVillager
 *  net.minecraft.client.renderer.entity.layers.LayerCustomHead
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.client.resources.IReloadableResourceManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.block.BlockBed;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderVillager;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.FFDRenderLayerBridge;
import xy177.farmersfuturedelight.client.render.LayerVillagerHeldItem;
import xy177.farmersfuturedelight.client.render.ModelModernVillager;
import xy177.farmersfuturedelight.common.FFDConfig;

@SideOnly(value=Side.CLIENT)
@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class RenderModernVillager
extends RenderLiving<EntityVillager> {
    private static final String[] BADGES = new String[]{"stone", "iron", "gold", "emerald", "diamond"};
    private static final Map<ResourceLocation, String> HATS = new HashMap<ResourceLocation, String>();
    private static RenderModernVillager adultRenderer;
    private static RenderModernVillager babyRenderer;
    private static boolean reloadRegistered;
    private final ModelModernVillager model = (ModelModernVillager)this.func_177087_b();

    private RenderModernVillager(RenderManager manager, boolean baby) {
        super(manager, (ModelBase)new ModelModernVillager(baby), baby ? 0.25f : 0.5f);
        this.func_177094_a(new ProfessionLayer());
        this.func_177094_a((LayerRenderer)new LayerCustomHead(this.model.field_78191_a));
        this.func_177094_a(new LayerVillagerHeldItem((RenderLivingBase<EntityVillager>)this));
        if (!reloadRegistered && Minecraft.func_71410_x().func_110442_L() instanceof IReloadableResourceManager) {
            ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a(resourceManager -> HATS.clear());
            reloadRegistered = true;
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void renderModern(RenderLivingEvent.Pre<?> event) {
        if (event.getEntity().getClass() != EntityVillager.class || event.getRenderer().getClass() != RenderVillager.class) {
            return;
        }
        EntityVillager villager = (EntityVillager)event.getEntity();
        if (villager.func_70631_g_() && !FFDConfig.modernBabyModels) {
            return;
        }
        if (!RenderModernVillager.state(villager).func_74767_n("modern")) {
            return;
        }
        if (adultRenderer == null) {
            adultRenderer = new RenderModernVillager(Minecraft.func_71410_x().func_175598_ae(), false);
            babyRenderer = new RenderModernVillager(Minecraft.func_71410_x().func_175598_ae(), true);
        }
        if (!FFDRenderLayerBridge.cancelOriginalRender(event)) {
            return;
        }
        (villager.func_70631_g_() ? babyRenderer : adultRenderer).func_76986_a((EntityLiving)villager, event.getX(), event.getY(), event.getZ(), villager.field_70177_z, event.getPartialRenderTick());
    }

    private static NBTTagCompound state(EntityVillager villager) {
        return villager.getEntityData().func_74775_l("farmers_future_delight:villager_client_state");
    }

    private static ResourceLocation texture(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/villager/" + path + ".png");
    }

    protected ResourceLocation getEntityTexture(EntityVillager villager) {
        return RenderModernVillager.texture(villager.func_70631_g_() ? "villager_baby" : "villager");
    }

    protected void preRenderCallback(EntityVillager villager, float partialTicks) {
        if (!villager.func_70631_g_()) {
            GlStateManager.func_179152_a((float)0.9375f, (float)0.9375f, (float)0.9375f);
        }
    }

    protected void applyRotations(EntityVillager villager, float age, float yaw, float partialTicks) {
        if (!RenderModernVillager.state(villager).func_74767_n("sleeping") || villager.field_70725_aQ > 0) {
            super.func_77043_a((EntityLivingBase)villager, age, yaw, partialTicks);
            return;
        }
        BlockPos bed = BlockPos.func_177969_a((long)RenderModernVillager.state(villager).func_74763_f("home"));
        IBlockState block = villager.field_70170_p.func_180495_p(bed);
        EnumFacing facing = block.func_177230_c() instanceof BlockBed ? (EnumFacing)block.func_177229_b((IProperty)BlockBed.field_185512_D) : EnumFacing.NORTH;
        float standingEyeHeight = villager.func_70631_g_() ? 0.81f : 1.62f;
        float headOffset = standingEyeHeight - 0.1f;
        GlStateManager.func_179109_b((float)((float)(-facing.func_82601_c()) * headOffset), (float)0.0f, (float)((float)(-facing.func_82599_e()) * headOffset));
        float rotation = facing == EnumFacing.SOUTH ? 90.0f : (facing == EnumFacing.WEST ? 0.0f : (facing == EnumFacing.NORTH ? 270.0f : 180.0f));
        GlStateManager.func_179114_b((float)rotation, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        GlStateManager.func_179114_b((float)270.0f, (float)0.0f, (float)1.0f, (float)0.0f);
    }

    private static String hat(ResourceLocation texture) {
        return HATS.computeIfAbsent(texture, location -> {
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

    private final class ProfessionLayer
    implements LayerRenderer<EntityVillager> {
        private ProfessionLayer() {
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void doRenderLayer(EntityVillager villager, float limbSwing, float limbAmount, float partialTicks, float age, float yaw, float pitch, float scale) {
            if (villager.func_82150_aj()) {
                return;
            }
            NBTTagCompound state = RenderModernVillager.state(villager);
            String type = state.func_74779_i("type");
            String profession = state.func_74779_i("profession");
            ResourceLocation typeTexture = RenderModernVillager.texture((villager.func_70631_g_() ? "baby/" : "type/") + type);
            ResourceLocation professionTexture = RenderModernVillager.texture("profession/" + profession);
            String professionHat = "none".equals(profession) ? "none" : RenderModernVillager.hat(professionTexture);
            String typeHat = RenderModernVillager.hat(RenderModernVillager.texture("type/" + type));
            boolean showTypeHead = "none".equals(professionHat) || "partial".equals(professionHat) && !"full".equals(typeHat);
            GlStateManager.func_179088_q();
            try {
                GlStateManager.func_179136_a((float)0.0f, (float)-1.0f);
                ((RenderModernVillager)RenderModernVillager.this).model.field_78191_a.field_78806_j = showTypeHead;
                RenderModernVillager.this.func_110776_a(typeTexture);
                GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                RenderModernVillager.this.model.func_78088_a((Entity)villager, limbSwing, limbAmount, age, yaw, pitch, scale);
                ((RenderModernVillager)RenderModernVillager.this).model.field_78191_a.field_78806_j = true;
                if (villager.func_70631_g_() || "none".equals(profession)) {
                    return;
                }
                GlStateManager.func_179136_a((float)0.0f, (float)-2.0f);
                RenderModernVillager.this.func_110776_a(professionTexture);
                RenderModernVillager.this.model.func_78088_a((Entity)villager, limbSwing, limbAmount, age, yaw, pitch, scale);
                if ("nitwit".equals(profession)) {
                    return;
                }
                int level = Math.max(1, Math.min(5, state.func_74762_e("level")));
                GlStateManager.func_179136_a((float)0.0f, (float)-3.0f);
                RenderModernVillager.this.func_110776_a(RenderModernVillager.texture("profession_level/" + BADGES[level - 1]));
                RenderModernVillager.this.model.func_78088_a((Entity)villager, limbSwing, limbAmount, age, yaw, pitch, scale);
            }
            finally {
                ((RenderModernVillager)RenderModernVillager.this).model.field_78191_a.field_78806_j = true;
                GlStateManager.func_179136_a((float)0.0f, (float)0.0f);
                GlStateManager.func_179113_r();
            }
        }

        public boolean func_177142_b() {
            return true;
        }
    }
}

