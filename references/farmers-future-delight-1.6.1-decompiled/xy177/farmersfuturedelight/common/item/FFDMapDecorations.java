/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.Packet
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.storage.MapData
 *  net.minecraft.world.storage.MapDecoration
 *  net.minecraft.world.storage.MapDecoration$Type
 */
package xy177.farmersfuturedelight.common.item;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.MapDecoration;
import xy177.farmersfuturedelight.common.item.FFDMapBanners;
import xy177.farmersfuturedelight.common.item.FFDMapDecorationData;
import xy177.farmersfuturedelight.common.network.FFDNetwork;

public final class FFDMapDecorations {
    private static final String DATA_KEY = "FFDMapDecorations";

    private FFDMapDecorations() {
    }

    @Nullable
    public static ResourceLocation texture(String decoration) {
        String asset;
        ResourceLocation id;
        try {
            id = new ResourceLocation(decoration);
        }
        catch (IllegalArgumentException exception) {
            return null;
        }
        if (!"minecraft".equals(id.func_110624_b())) {
            return null;
        }
        switch (id.func_110623_a()) {
            case "village_desert": {
                asset = "desert_village";
                break;
            }
            case "village_plains": {
                asset = "plains_village";
                break;
            }
            case "village_savanna": {
                asset = "savanna_village";
                break;
            }
            case "village_snowy": {
                asset = "snowy_village";
                break;
            }
            case "village_taiga": {
                asset = "taiga_village";
                break;
            }
            case "jungle_temple": {
                asset = "jungle_temple";
                break;
            }
            case "swamp_hut": {
                asset = "swamp_hut";
                break;
            }
            default: {
                return null;
            }
        }
        return new ResourceLocation("farmers_future_delight", "textures/map/decorations/" + asset + ".png");
    }

    public static void addTarget(ItemStack stack, World world, BlockPos position, String decoration) {
        MapDecoration.Type fallback = "minecraft:mansion".equals(decoration) ? MapDecoration.Type.MANSION : ("minecraft:monument".equals(decoration) ? MapDecoration.Type.MONUMENT : MapDecoration.Type.TARGET_X);
        MapData.func_191094_a((ItemStack)stack, (BlockPos)position, (String)"+", (MapDecoration.Type)fallback);
        if (FFDMapDecorations.texture(decoration) == null) {
            return;
        }
        MapData data = ((ItemMap)stack.func_77973_b()).func_77873_a(stack, world);
        if (data instanceof FFDMapDecorationData) {
            NBTTagCompound decorations = FFDMapDecorations.get(data).func_74737_b();
            decorations.func_74778_a("+", decoration);
            ((FFDMapDecorationData)data).ffd$setDecorations(decorations);
            data.func_76185_a();
        }
    }

    public static NBTTagCompound get(MapData data) {
        NBTTagCompound decorations = data instanceof FFDMapDecorationData ? ((FFDMapDecorationData)data).ffd$getDecorations() : null;
        return decorations == null ? new NBTTagCompound() : decorations;
    }

    public static void read(MapData data, NBTTagCompound tag) {
        NBTTagCompound decorations = tag.func_74775_l(DATA_KEY).func_74737_b();
        ((FFDMapDecorationData)data).ffd$setDecorations(decorations);
        FFDMapBanners.restore(data, decorations);
    }

    public static NBTTagCompound write(NBTTagCompound tag, MapData data) {
        NBTTagCompound decorations = FFDMapDecorations.get(data);
        if (!decorations.func_82582_d()) {
            tag.func_74782_a(DATA_KEY, (NBTBase)decorations.func_74737_b());
        }
        return tag;
    }

    public static boolean updateTarget(MapData data, World world, String name, double targetX, double targetZ, double rotation) {
        byte heading;
        if (!(data instanceof FFDMapDecorationData)) {
            return false;
        }
        NBTTagCompound decorations = ((FFDMapDecorationData)data).ffd$getDecorations();
        if (decorations == null || !decorations.func_150297_b(name, 8) || FFDMapDecorations.texture(decorations.func_74779_i(name)) == null) {
            return false;
        }
        int factor = 1 << data.field_76197_d;
        float horizontal = (float)(targetX - (double)data.field_76201_a) / (float)factor;
        float vertical = (float)(targetZ - (double)data.field_76199_b) / (float)factor;
        if (!data.field_191096_f && (horizontal < -63.0f || horizontal > 63.0f || vertical < -63.0f || vertical > 63.0f)) {
            data.field_76203_h.remove(name);
            return true;
        }
        if (data.field_76200_c == -1 && world != null) {
            int time = (int)(world.func_82737_E() / 10L);
            heading = (byte)(time * time * 34187121 + time * 121 >> 15 & 0xF);
        } else {
            heading = (byte)((rotation += rotation < 0.0 ? -8.0 : 8.0) * 16.0 / 360.0);
        }
        data.field_76203_h.put(name, new MapDecoration(MapDecoration.Type.TARGET_X, FFDMapDecorations.coordinate(horizontal), FFDMapDecorations.coordinate(vertical), heading));
        return true;
    }

    static byte coordinate(float position) {
        if (position <= -63.0f) {
            return -128;
        }
        if (position >= 63.0f) {
            return 127;
        }
        return (byte)((double)(position * 2.0f) + 0.5);
    }

    public static Packet<?> sync(@Nullable Packet<?> packet, MapData data, EntityPlayer player) {
        NBTTagCompound decorations = FFDMapDecorations.get(data);
        if (packet == null || decorations.func_82582_d() || !(player instanceof EntityPlayerMP)) {
            return packet;
        }
        FFDNetwork.sendMapDecorations((EntityPlayerMP)player, data.field_76190_i, FFDMapDecorations.icons(FFDMapDecorations.visibleMarkers(data, player), decorations));
        return packet;
    }

    public static Collection<MapDecoration> visibleDecorations(MapData data, EntityPlayer player) {
        return FFDMapDecorations.visibleMarkers(data, player).values();
    }

    private static Map<String, MapDecoration> visibleMarkers(MapData data, EntityPlayer viewer) {
        LinkedHashMap<String, MapDecoration> result = new LinkedHashMap<String, MapDecoration>(data.field_76203_h);
        for (EntityPlayer other : viewer.field_70170_p.field_73010_i) {
            if (other == viewer || other.func_184582_a(EntityEquipmentSlot.HEAD).func_77973_b() != Item.func_150898_a((Block)Blocks.field_150423_aK)) continue;
            result.remove(other.func_70005_c_());
        }
        return result;
    }

    private static NBTTagCompound icons(Map<String, MapDecoration> markers, NBTTagCompound decorations) {
        NBTTagCompound icons = new NBTTagCompound();
        int index = 0;
        for (Map.Entry<String, MapDecoration> entry : markers.entrySet()) {
            String decoration = decorations.func_74779_i(entry.getKey());
            if (FFDMapDecorations.texture(decoration) != null) {
                icons.func_74778_a("icon-" + index, decoration);
            }
            ++index;
        }
        FFDMapBanners.writeIcons(markers.values(), decorations, icons);
        return icons;
    }
}

