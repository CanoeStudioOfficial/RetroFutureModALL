/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockWall
 *  net.minecraft.block.BlockWall$EnumType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.RenderGlobal
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ModelRotation
 *  net.minecraft.client.renderer.block.model.SimpleBakedModel
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ModelBakeEvent
 *  net.minecraftforge.client.model.IModel
 *  net.minecraftforge.client.model.ModelLoaderRegistry
 *  net.minecraftforge.common.model.IModelState
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client.model;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockWall;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraft.client.renderer.block.model.SimpleBakedModel;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.block.BlockModernWall;
import xy177.farmersfuturedelight.common.block.FFDLegacyWall;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class LegacyWallModels {
    private static final String MODID = "farmers_future_delight";
    private static volatile Map<String, Parts> textures = ImmutableMap.of();

    private LegacyWallModels() {
    }

    @SubscribeEvent
    public static void bake(ModelBakeEvent event) {
        HashMap<String, Parts> baked = new HashMap<String, Parts>();
        TextureMap atlas = Minecraft.func_71410_x().func_147117_R();
        for (String string : new String[]{"minecraft:blocks/cobblestone", "minecraft:blocks/cobblestone_mossy"}) {
            baked.put(string, new Parts(atlas, string));
        }
        for (String string : new Block[]{FFDBlocks.COBBLED_DEEPSLATE_WALL, FFDBlocks.POLISHED_DEEPSLATE_WALL, FFDBlocks.DEEPSLATE_BRICK_WALL, FFDBlocks.DEEPSLATE_TILE_WALL}) {
            if (!Block.field_149771_c.func_148741_d((Object)string.getRegistryName())) continue;
            String texture = LegacyWallModels.texture(string.func_176223_P());
            baked.put(texture, new Parts(atlas, texture));
        }
        textures = ImmutableMap.copyOf(baked);
    }

    private static String texture(IBlockState state) {
        Block block = state.func_177230_c();
        if (block == Blocks.field_150463_bK) {
            return state.func_177229_b((IProperty)BlockWall.field_176255_P) == BlockWall.EnumType.MOSSY ? "minecraft:blocks/cobblestone_mossy" : "minecraft:blocks/cobblestone";
        }
        if (block == FFDBlocks.DEEPSLATE_BRICK_WALL) {
            return "farmers_future_delight:block/deepslate_bricks";
        }
        if (block == FFDBlocks.DEEPSLATE_TILE_WALL) {
            return "farmers_future_delight:block/deepslate_tiles";
        }
        String name = block.getRegistryName().func_110623_a();
        return "farmers_future_delight:block/" + name.substring(0, name.length() - "_wall".length());
    }

    public static IBakedModel select(IBakedModel original, IBlockState state, IBlockAccess world, BlockPos pos) {
        if (!FFDLegacyWall.isLegacyWall(state.func_177230_c())) {
            return original;
        }
        Parts parts = textures.get(LegacyWallModels.texture(state));
        return parts == null ? original : parts.models.computeIfAbsent(FFDLegacyWall.layout(state, world, pos), x$0 -> parts.assemble(x$0));
    }

    public static void refreshStackedWalls(RenderGlobal renderer, World world, BlockPos changed) {
        LegacyWallModels.refreshColumn(renderer, world, changed.func_177977_b());
        for (EnumFacing side : EnumFacing.field_176754_o) {
            LegacyWallModels.refreshColumn(renderer, world, changed.func_177972_a(side).func_177977_b());
        }
    }

    private static void refreshColumn(RenderGlobal renderer, World world, BlockPos top) {
        Block block;
        boolean legacy;
        if (!world.func_175667_e(top)) {
            return;
        }
        int minY = FFDHeightHooks.minY(world);
        boolean containsLegacy = false;
        BlockPos bottom = top;
        while (bottom.func_177956_o() >= minY && ((legacy = FFDLegacyWall.isLegacyWall(block = world.func_180495_p(bottom).func_177230_c())) || block instanceof BlockModernWall)) {
            containsLegacy |= legacy;
            bottom = bottom.func_177977_b();
        }
        bottom = bottom.func_177984_a();
        if (containsLegacy && bottom.func_177956_o() >> 4 < top.func_177956_o() >> 4) {
            renderer.func_147585_a(top.func_177958_n(), bottom.func_177956_o(), top.func_177952_p(), top.func_177958_n(), top.func_177956_o(), top.func_177952_p());
        }
    }

    private static final class Parts {
        private final IBakedModel post;
        private final IBakedModel[][] sides = new IBakedModel[4][2];
        private final Map<Integer, IBakedModel> models = new ConcurrentHashMap<Integer, IBakedModel>();

        private Parts(TextureMap atlas, String texture) {
            this.post = Parts.bakePart(atlas, texture, "post", 0);
            for (EnumFacing side : EnumFacing.field_176754_o) {
                int index = side.func_176736_b();
                int rotation = (index + 2) % 4 * 90;
                this.sides[index][0] = Parts.bakePart(atlas, texture, "side", rotation);
                this.sides[index][1] = Parts.bakePart(atlas, texture, "side_tall", rotation);
            }
        }

        private IBakedModel assemble(int layout) {
            ArrayList<IBakedModel> parts = new ArrayList<IBakedModel>(5);
            if (FFDLegacyWall.hasPost(layout)) {
                parts.add(this.post);
            }
            for (EnumFacing side : EnumFacing.field_176754_o) {
                int height = FFDLegacyWall.armHeight(layout, side);
                if (height <= 0) continue;
                parts.add(this.sides[side.func_176736_b()][height - 1]);
            }
            ArrayList general = new ArrayList();
            EnumMap faces = new EnumMap(EnumFacing.class);
            for (EnumFacing side : EnumFacing.field_82609_l) {
                faces.put(side, new ArrayList());
            }
            for (IBakedModel part : parts) {
                general.addAll(part.func_188616_a(null, null, 0L));
                for (EnumFacing side : EnumFacing.field_82609_l) {
                    ((List)faces.get(side)).addAll(part.func_188616_a(null, side, 0L));
                }
            }
            return new SimpleBakedModel(general, faces, this.post.func_177555_b(), this.post.func_177556_c(), this.post.func_177554_e(), this.post.func_177552_f(), this.post.func_188617_f());
        }

        private static IBakedModel bakePart(TextureMap atlas, String texture, String part, int rotation) {
            ResourceLocation location = new ResourceLocation(LegacyWallModels.MODID, "block/stone_decor_wall_" + part);
            IModel model = ModelLoaderRegistry.getModelOrLogError((ResourceLocation)location, (String)("Could not load wall part " + location));
            return model.retexture(ImmutableMap.of((Object)"wall", (Object)texture)).uvlock(rotation != 0).bake((IModelState)ModelRotation.func_177524_a((int)0, (int)rotation), DefaultVertexFormats.field_176600_a, sprite -> atlas.func_110572_b(sprite.toString()));
        }
    }
}

