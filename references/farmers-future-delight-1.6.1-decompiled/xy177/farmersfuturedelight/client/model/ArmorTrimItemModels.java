/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Matrix4f
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.block.model.ItemOverrideList
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.renderer.vertex.VertexFormat
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ModelBakeEvent
 *  net.minecraftforge.client.event.TextureStitchEvent$Pre
 *  net.minecraftforge.client.model.BakedModelWrapper
 *  net.minecraftforge.client.model.ItemLayerModel
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  org.apache.commons.lang3.tuple.Pair
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.client.model;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import javax.vecmath.Matrix4f;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.ItemLayerModel;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.ArmorTrims;
import xy177.farmersfuturedelight.client.ArmorTrimTextures;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class ArmorTrimItemModels {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Armor Trims");
    private static final EntityEquipmentSlot[] SLOTS = new EntityEquipmentSlot[]{EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET};
    private static final String[] MASKS = new String[]{"helmet", "chestplate", "leggings", "boots"};
    private static final Map<Item, ModelResourceLocation> CUSTOM = new LinkedHashMap<Item, ModelResourceLocation>();
    private static final Map<ResourceLocation, List<BakedQuad>> OVERLAYS = new HashMap<ResourceLocation, List<BakedQuad>>();

    private ArmorTrimItemModels() {
    }

    public static void registerModel(Item item, ModelResourceLocation model) {
        CUSTOM.put(item, model);
    }

    @SubscribeEvent
    public static void stitch(TextureStitchEvent.Pre event) {
        TextureMap map = event.getMap();
        if (map != Minecraft.func_71410_x().func_147117_R()) {
            return;
        }
        FFDArmorTrims.registerInputs();
        OVERLAYS.clear();
        for (int i = 0; i < SLOTS.length; ++i) {
            ResourceLocation mask = ArmorTrimTextures.texture("trims/items/" + MASKS[i] + "_trim");
            for (ArmorTrims.Material material : ArmorTrims.getMaterials()) {
                map.setTextureEntry((TextureAtlasSprite)new TrimSprite(ArmorTrimItemModels.sprite(SLOTS[i], material.palette), mask, material.palette, map));
                if (material.matchingArmorPalette == null) continue;
                map.setTextureEntry((TextureAtlasSprite)new TrimSprite(ArmorTrimItemModels.sprite(SLOTS[i], material.matchingArmorPalette), mask, material.matchingArmorPalette, map));
            }
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void bake(ModelBakeEvent event) {
        for (Item item : ArmorTrims.getArmorItems()) {
            ModelResourceLocation location = CUSTOM.getOrDefault(item, new ModelResourceLocation(item.getRegistryName(), "inventory"));
            IBakedModel model = (IBakedModel)event.getModelRegistry().func_82594_a((Object)location);
            if (model == null || model == event.getModelManager().func_174951_a() || model instanceof Selector) continue;
            event.getModelRegistry().func_82595_a((Object)location, (Object)new Selector(model));
        }
    }

    private static ResourceLocation sprite(EntityEquipmentSlot slot, ResourceLocation palette) {
        return new ResourceLocation("farmers_future_delight", "armor_trim_items/" + slot.func_188450_d() + "/" + palette.func_110624_b() + "/" + palette.func_110623_a());
    }

    private static List<BakedQuad> overlay(ArmorTrims.Armor armor, ArmorTrims.Material material) {
        ResourceLocation key = ArmorTrimItemModels.sprite(armor.slot, material.paletteFor(armor));
        return OVERLAYS.computeIfAbsent(key, id -> {
            TextureMap map = Minecraft.func_71410_x().func_147117_R();
            TextureAtlasSprite texture = map.func_110572_b(id.toString());
            if (texture == map.func_174944_f()) {
                return Collections.emptyList();
            }
            ArrayList<BakedQuad> quads = new ArrayList<BakedQuad>();
            for (BakedQuad quad : ItemLayerModel.getQuadsForSprite((int)0, (TextureAtlasSprite)texture, (VertexFormat)DefaultVertexFormats.field_176599_b, Optional.empty())) {
                quads.add(new BakedQuad(quad.func_178209_a(), -1, quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat()));
            }
            return quads;
        });
    }

    private static final class TrimSprite
    extends TextureAtlasSprite {
        private final ResourceLocation mask;
        private final ResourceLocation palette;
        private final TextureMap atlas;

        TrimSprite(ResourceLocation name, ResourceLocation mask, ResourceLocation palette, TextureMap atlas) {
            super(name.toString());
            this.mask = mask;
            this.palette = palette;
            this.atlas = atlas;
        }

        public boolean hasCustomLoader(IResourceManager resources, ResourceLocation location) {
            return true;
        }

        public boolean load(IResourceManager resources, ResourceLocation location, Function<ResourceLocation, TextureAtlasSprite> getter) {
            try {
                BufferedImage image = ArmorTrimTextures.colorize(resources, this.mask, this.palette);
                int width = image.getWidth();
                int height = image.getHeight();
                int[][] levels = new int[this.atlas.getMipmapLevels() + 1][];
                levels[0] = image.getRGB(0, 0, width, height, null, 0, width);
                this.func_110966_b(width);
                this.func_110969_c(height);
                this.func_110968_a(new ArrayList<int[][]>(Collections.singletonList(levels)));
                return false;
            }
            catch (IOException error) {
                LOGGER.warn("Cannot stitch armor trim item mask {} with palette {}", (Object)this.mask, (Object)this.palette, (Object)error);
                return true;
            }
        }
    }

    private static final class TrimmedModel
    extends BakedModelWrapper<IBakedModel> {
        private final List<BakedQuad> trim;

        TrimmedModel(IBakedModel original, List<BakedQuad> trim) {
            super(original);
            this.trim = trim;
        }

        public List<BakedQuad> func_188616_a(IBlockState state, EnumFacing side, long seed) {
            List base = super.func_188616_a(state, side, seed);
            if (side != null) {
                return base;
            }
            ArrayList<BakedQuad> quads = new ArrayList<BakedQuad>(base.size() + this.trim.size());
            quads.addAll(base);
            quads.addAll(this.trim);
            return quads;
        }

        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(ItemCameraTransforms.TransformType type) {
            Pair pose = this.originalModel.handlePerspective(type);
            return Pair.of((Object)((Object)(pose.getLeft() == this.originalModel ? this : new TrimmedModel((IBakedModel)pose.getLeft(), this.trim))), (Object)pose.getRight());
        }
    }

    private static final class Selector
    extends BakedModelWrapper<IBakedModel> {
        private final ItemOverrideList overrides;

        Selector(final IBakedModel original) {
            super(original);
            this.overrides = new ItemOverrideList(Collections.emptyList()){

                public IBakedModel handleItemState(IBakedModel model, ItemStack stack, World world, EntityLivingBase entity) {
                    IBakedModel base = original.func_188617_f().handleItemState(original, stack, world, entity);
                    ArmorTrims.Armor armor = ArmorTrims.getArmor(stack);
                    if (armor == null || base.func_188618_c()) {
                        return base;
                    }
                    ArmorTrims.Trim trim = ArmorTrims.getTrim(stack);
                    if (trim == null || FFDArmorTrims.getTemplate(trim.pattern) == null) {
                        return base;
                    }
                    ArmorTrims.Material material = ArmorTrims.getMaterial(trim.material);
                    if (material == null) {
                        return base;
                    }
                    List quads = ArmorTrimItemModels.overlay(armor, material);
                    return quads.isEmpty() ? base : new TrimmedModel(base, quads);
                }
            };
        }

        public ItemOverrideList func_188617_f() {
            return this.overrides;
        }
    }
}

