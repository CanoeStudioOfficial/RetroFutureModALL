/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Matrix4f
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.block.model.ItemOverrideList
 *  net.minecraft.client.renderer.block.model.ModelBakery
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.resources.IResource
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ModelBakeEvent
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.client.model.BakedModelWrapper
 *  net.minecraftforge.client.model.ICustomModelLoader
 *  net.minecraftforge.client.model.IModel
 *  net.minecraftforge.client.model.ModelLoaderRegistry
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.relauncher.Side
 *  org.apache.commons.lang3.tuple.Pair
 */
package xy177.farmersfuturedelight.client.model;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.vecmath.Matrix4f;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import org.apache.commons.lang3.tuple.Pair;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class ModernSpawnEggModel
extends BakedModelWrapper<IBakedModel> {
    private static final Map<ResourceLocation, ModelResourceLocation> MODELS = new HashMap<ResourceLocation, ModelResourceLocation>();
    private static final Map<String, ResourceLocation> DEFINITIONS = new HashMap<String, ResourceLocation>();
    private static final OptionalLoader LOADER = new OptionalLoader();
    private final ItemOverrideList overrides;

    private static void registerModels(String domain, String ... names) {
        for (String name : names) {
            ModernSpawnEggModel.registerModel(domain, name, name);
        }
    }

    private static void registerModel(String domain, String entityName, String modelName) {
        String modelPath = "optional_spawn_egg/" + modelName;
        MODELS.put(new ResourceLocation(domain, entityName), new ModelResourceLocation("farmers_future_delight:" + modelPath, "inventory"));
        DEFINITIONS.put(modelPath, new ResourceLocation("farmers_future_delight", "models/item/" + modelName + "_spawn_egg.json"));
    }

    private ModernSpawnEggModel(final IBakedModel original, final Map<ResourceLocation, IBakedModel> models) {
        super(original);
        this.overrides = new ItemOverrideList(Collections.emptyList()){

            public IBakedModel handleItemState(IBakedModel originalModel, ItemStack stack, World world, EntityLivingBase entity) {
                IBakedModel selected = (IBakedModel)models.get(ItemMonsterPlacer.func_190908_h((ItemStack)stack));
                return selected != null ? selected : original.func_188617_f().handleItemState(original, stack, world, entity);
            }
        };
    }

    @SubscribeEvent
    public static void register(ModelRegistryEvent event) {
        for (ResourceLocation entity : ForgeRegistries.ENTITIES.getKeys()) {
            if (MODELS.containsKey(entity)) continue;
            String entityPath = entity.func_110624_b() + "/" + entity.func_110623_a();
            String modelPath = "optional_spawn_egg/modded/" + entityPath;
            MODELS.put(entity, new ModelResourceLocation("farmers_future_delight:" + modelPath, "inventory"));
            DEFINITIONS.put(modelPath, new ResourceLocation("farmers_future_delight", "models/item/mod_spawn_eggs/" + entityPath + ".json"));
        }
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)LOADER);
        ModelBakery.registerItemVariants((Item)Items.field_151063_bx, (ResourceLocation[])new ResourceLocation[]{new ResourceLocation("minecraft", "spawn_egg")});
        for (ModelResourceLocation model : MODELS.values()) {
            ModelBakery.registerItemVariants((Item)Items.field_151063_bx, (ResourceLocation[])new ResourceLocation[]{new ResourceLocation(model.func_110624_b(), model.func_110623_a())});
        }
    }

    @SubscribeEvent
    public static void bake(ModelBakeEvent event) {
        ModelResourceLocation location = new ModelResourceLocation("minecraft:spawn_egg", "inventory");
        IBakedModel original = (IBakedModel)event.getModelRegistry().func_82594_a((Object)location);
        if (original == null) {
            return;
        }
        HashMap<ResourceLocation, IBakedModel> models = new HashMap<ResourceLocation, IBakedModel>();
        for (Map.Entry<ResourceLocation, ModelResourceLocation> entry : MODELS.entrySet()) {
            IBakedModel baked;
            if (!LOADER.available.contains(entry.getValue().func_110623_a()) || (baked = (IBakedModel)event.getModelRegistry().func_82594_a((Object)entry.getValue())) == null || baked == event.getModelManager().func_174951_a()) continue;
            models.put(entry.getKey(), (IBakedModel)new Untinted(baked));
        }
        event.getModelRegistry().func_82595_a((Object)location, (Object)new ModernSpawnEggModel(original, models));
    }

    public ItemOverrideList func_188617_f() {
        return this.overrides;
    }

    static {
        ModernSpawnEggModel.registerModels("minecraft", "bat", "blaze", "cave_spider", "chicken", "cow", "creeper", "donkey", "elder_guardian", "enderman", "endermite", "ghast", "guardian", "horse", "husk", "llama", "magma_cube", "mooshroom", "mule", "ocelot", "parrot", "pig", "polar_bear", "rabbit", "sheep", "shulker", "silverfish", "skeleton", "skeleton_horse", "slime", "spider", "squid", "stray", "vex", "villager", "witch", "wither_skeleton", "wolf", "zombie", "zombie_horse", "zombie_villager");
        ModernSpawnEggModel.registerModel("minecraft", "evocation_illager", "evoker");
        ModernSpawnEggModel.registerModel("minecraft", "vindication_illager", "vindicator");
        ModernSpawnEggModel.registerModel("minecraft", "zombie_pigman", "zombified_piglin");
        ModernSpawnEggModel.registerModels("farmers_future_delight", "allay", "axolotl", "bee", "camel", "cat", "cod", "dolphin", "drowned", "fox", "frog", "glow_squid", "goat", "panda", "phantom", "pillager", "pufferfish", "ravager", "tadpole", "salmon", "sniffer", "trader_llama", "tropical_fish", "turtle", "wandering_trader", "hoglin", "zoglin", "strider", "piglin", "piglin_brute");
    }

    private static final class Untinted
    extends BakedModelWrapper<IBakedModel> {
        private final Map<EnumFacing, List<BakedQuad>> quads = new HashMap<EnumFacing, List<BakedQuad>>();

        private Untinted(IBakedModel original) {
            super(original);
            this.quads.put(null, Untinted.withoutTint(original.func_188616_a(null, null, 0L)));
            for (EnumFacing side : EnumFacing.values()) {
                this.quads.put(side, Untinted.withoutTint(original.func_188616_a(null, side, 0L)));
            }
        }

        private static List<BakedQuad> withoutTint(List<BakedQuad> source) {
            ArrayList<BakedQuad> converted = new ArrayList<BakedQuad>();
            for (BakedQuad quad : source) {
                converted.add(new BakedQuad(quad.func_178209_a(), -1, quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat()));
            }
            return Collections.unmodifiableList(converted);
        }

        public List<BakedQuad> func_188616_a(IBlockState state, EnumFacing side, long random) {
            return this.quads.get(side);
        }

        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(ItemCameraTransforms.TransformType transform) {
            return Pair.of((Object)((Object)this), (Object)this.originalModel.handlePerspective(transform).getRight());
        }
    }

    private static final class OptionalLoader
    implements ICustomModelLoader {
        private static final String PREFIX = "models/item/";
        private final Set<String> available = new HashSet<String>();
        private IResourceManager resources;

        private OptionalLoader() {
        }

        public void func_110549_a(IResourceManager resourceManager) {
            this.resources = resourceManager;
            this.available.clear();
        }

        public boolean accepts(ResourceLocation location) {
            return "farmers_future_delight".equals(location.func_110624_b()) && location.func_110623_a().startsWith(PREFIX) && DEFINITIONS.containsKey(location.func_110623_a().substring(PREFIX.length()));
        }

        public IModel loadModel(ResourceLocation location) throws Exception {
            String modelPath = location.func_110623_a().substring(PREFIX.length());
            ResourceLocation definition = (ResourceLocation)DEFINITIONS.get(modelPath);
            try (IResource resource = this.resources.func_110536_a(definition);){
                this.available.add(modelPath);
            }
            catch (FileNotFoundException absent) {
                return ModelLoaderRegistry.getModel((ResourceLocation)new ResourceLocation("minecraft:item/spawn_egg"));
            }
            String definitionPath = definition.func_110623_a();
            return ModelLoaderRegistry.getModel((ResourceLocation)new ResourceLocation(definition.func_110624_b(), definitionPath.substring("models/".length(), definitionPath.length() - ".json".length())));
        }
    }
}

