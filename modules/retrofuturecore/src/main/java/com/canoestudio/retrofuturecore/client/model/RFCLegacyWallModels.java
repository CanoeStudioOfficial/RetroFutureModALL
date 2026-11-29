package com.canoestudio.retrofuturecore.client.model;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.block.BlockFutureWall;
import com.canoestudio.retrofuturecore.common.block.BlockModernWall;
import com.canoestudio.retrofuturecore.common.block.RFCLegacyWall;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockWall;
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

@Mod.EventBusSubscriber(modid = RetrofutureCore.MODID, value = Side.CLIENT)
public final class RFCLegacyWallModels {
    private static volatile Map<String, Parts> textures = ImmutableMap.of();

    private RFCLegacyWallModels() {
    }

    @SubscribeEvent
    public static void bake(ModelBakeEvent event) {
        Map<String, Parts> baked = new HashMap<>();
        TextureMap atlas = Minecraft.getMinecraft().getTextureMapBlocks();
        baked.put("minecraft:blocks/cobblestone",
                new Parts(atlas, "minecraft:blocks/cobblestone"));
        baked.put("minecraft:blocks/cobblestone_mossy",
                new Parts(atlas, "minecraft:blocks/cobblestone_mossy"));
        for (Block block : new Block[] {
                RFCBlocks.COBBLED_DEEPSLATE_WALL,
                RFCBlocks.POLISHED_DEEPSLATE_WALL,
                RFCBlocks.DEEPSLATE_BRICK_WALL,
                RFCBlocks.DEEPSLATE_TILE_WALL}) {
            if (block != null && block.getRegistryName() != null) {
                String texture = texture(block.getDefaultState());
                baked.put(texture, new Parts(atlas, texture));
            }
        }
        textures = ImmutableMap.copyOf(baked);
    }

    private static String texture(IBlockState state) {
        Block block = state.getBlock();
        if (block == Blocks.COBBLESTONE_WALL) {
            return state.getValue(BlockWall.VARIANT) == BlockWall.EnumType.MOSSY
                    ? "minecraft:blocks/cobblestone_mossy"
                    : "minecraft:blocks/cobblestone";
        }
        if (block == RFCBlocks.DEEPSLATE_BRICK_WALL) {
            return block.getRegistryName().getNamespace()
                    + ":block/deepslate_bricks";
        }
        if (block == RFCBlocks.DEEPSLATE_TILE_WALL) {
            return block.getRegistryName().getNamespace()
                    + ":block/deepslate_tiles";
        }
        String name = block.getRegistryName().getPath();
        return block.getRegistryName().getNamespace() + ":block/"
                + name.substring(0, name.length() - "_wall".length());
    }

    public static IBakedModel select(IBakedModel original, IBlockState state,
                                     IBlockAccess world, BlockPos pos) {
        if (!RFCLegacyWall.isLegacyWall(state.getBlock())) {
            return original;
        }
        Parts parts = textures.get(texture(state));
        return parts == null ? original : parts.models.computeIfAbsent(
                RFCLegacyWall.layout(state, world, pos),
                layout -> parts.assemble(layout));
    }

    public static void refreshStackedWalls(RenderGlobal renderer, World world,
                                           BlockPos changed) {
        refreshColumn(renderer, world, changed.down());
        for (EnumFacing side : EnumFacing.HORIZONTALS) {
            refreshColumn(renderer, world, changed.offset(side).down());
        }
    }

    private static void refreshColumn(RenderGlobal renderer, World world,
                                      BlockPos top) {
        if (!world.isBlockLoaded(top)) {
            return;
        }
        int minY = RFCHeightHooks.minY(world);
        boolean containsLegacy = false;
        BlockPos bottom = top;
        while (bottom.getY() >= minY) {
            Block block = world.getBlockState(bottom).getBlock();
            boolean legacy = RFCLegacyWall.isLegacyWall(block);
            if (!legacy && !(block instanceof BlockModernWall)) {
                break;
            }
            containsLegacy |= legacy;
            bottom = bottom.down();
        }
        bottom = bottom.up();
        if (containsLegacy && bottom.getY() >> 4 < top.getY() >> 4) {
            renderer.markBlockRangeForRenderUpdate(top.getX(), bottom.getY(),
                    top.getZ(), top.getX(), top.getY(), top.getZ());
        }
    }

    private static final class Parts {
        private final IBakedModel post;
        private final IBakedModel[][] sides = new IBakedModel[4][2];
        private final Map<Integer, IBakedModel> models = new ConcurrentHashMap<>();

        private Parts(TextureMap atlas, String texture) {
            post = bakePart(atlas, texture, "post", 0);
            for (EnumFacing side : EnumFacing.HORIZONTALS) {
                int index = side.getHorizontalIndex();
                int rotation = (index + 2) % 4 * 90;
                sides[index][0] = bakePart(atlas, texture, "side", rotation);
                sides[index][1] = bakePart(atlas, texture, "side_tall", rotation);
            }
        }

        private IBakedModel assemble(int layout) {
            List<IBakedModel> parts = new ArrayList<>(5);
            if (RFCLegacyWall.hasPost(layout)) {
                parts.add(post);
            }
            for (EnumFacing side : EnumFacing.HORIZONTALS) {
                int height = RFCLegacyWall.armHeight(layout, side);
                if (height > 0) {
                    parts.add(sides[side.getHorizontalIndex()][height - 1]);
                }
            }
            List<net.minecraft.client.renderer.block.model.BakedQuad> general =
                    new ArrayList<>();
            Map<EnumFacing, List<net.minecraft.client.renderer.block.model.BakedQuad>>
                    faces = new EnumMap<>(EnumFacing.class);
            for (EnumFacing side : EnumFacing.values()) {
                faces.put(side, new ArrayList<>());
            }
            for (IBakedModel part : parts) {
                general.addAll(part.getQuads(null, null, 0L));
                for (EnumFacing side : EnumFacing.values()) {
                    faces.get(side).addAll(part.getQuads(null, side, 0L));
                }
            }
            return new SimpleBakedModel(general, faces, post.isAmbientOcclusion(),
                    post.isGui3d(), post.getParticleTexture(),
                    post.getItemCameraTransforms(), post.getOverrides());
        }

        private static IBakedModel bakePart(TextureMap atlas, String texture,
                                            String part, int rotation) {
            ResourceLocation location = new ResourceLocation(RetrofutureCore.MODID,
                    "block/stone_decor_wall_" + part);
            IModel model = ModelLoaderRegistry.getModelOrLogError(location,
                    "Could not load wall part " + location);
            return model.retexture(ImmutableMap.of("wall", texture))
                    .uvlock(rotation != 0)
                    .bake(ModelRotation.getModelRotation(0, rotation),
                            DefaultVertexFormats.BLOCK,
                            sprite -> atlas.getAtlasSprite(sprite.toString()));
        }
    }
}
