/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  net.minecraft.block.BlockBanner
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemBanner
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTUtil
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityBanner
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.storage.MapData
 *  net.minecraft.world.storage.MapDecoration
 *  net.minecraft.world.storage.MapDecoration$Type
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.item;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.BlockBanner;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBanner;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.MapDecoration;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.item.FFDMapDecorationData;
import xy177.farmersfuturedelight.common.item.FFDMapDecorations;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDMapBanners {
    public static final String BANNERS_KEY = "Banners";
    private static final int TRACKED_LIMIT = 256;
    private static final int MAX_LABEL_LENGTH = 1024;
    private static final EnumSet<MapDecoration.Type> TRACKED_TYPES = EnumSet.of(MapDecoration.Type.PLAYER, new MapDecoration.Type[]{MapDecoration.Type.FRAME, MapDecoration.Type.RED_MARKER, MapDecoration.Type.BLUE_MARKER, MapDecoration.Type.PLAYER_OFF_MAP, MapDecoration.Type.PLAYER_OFF_LIMITS});
    private final Long2ObjectOpenHashMap<List<Marker>> columns = new Long2ObjectOpenHashMap();

    private FFDMapBanners() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onUseMap(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        World world = event.getWorld();
        if (!(stack.func_77973_b() instanceof ItemMap) || event.getEntityPlayer().func_175149_v() || event.getUseItem() == Event.Result.DENY) {
            return;
        }
        BlockPos pos = event.getPos();
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityBanner) && !(world.func_180495_p(pos).func_177230_c() instanceof BlockBanner)) {
            return;
        }
        EnumActionResult result = EnumActionResult.SUCCESS;
        if (!world.field_72995_K) {
            MapData data;
            MapData mapData = data = stack.func_77973_b() == Items.field_151098_aY ? (MapData)world.func_72943_a(MapData.class, "map_" + stack.func_77960_j()) : ((ItemMap)stack.func_77973_b()).func_77873_a(stack, world);
            if (!(data == null || tile instanceof TileEntityBanner && FFDMapBanners.toggle(world, data, pos, (TileEntityBanner)tile))) {
                result = EnumActionResult.FAIL;
            }
        }
        event.setCancellationResult(result);
        event.setCanceled(true);
    }

    private static boolean toggle(World world, MapData data, BlockPos pos, TileEntityBanner banner) {
        if (!(data instanceof FFDMapDecorationData)) {
            return false;
        }
        double scale = 1 << data.field_76197_d;
        double mapX = (double)pos.func_177958_n() + 0.5 - (double)data.field_76201_a;
        double mapZ = (double)pos.func_177952_p() + 0.5 - (double)data.field_76199_b;
        if (Math.abs(mapX) > 63.0 * scale || Math.abs(mapZ) > 63.0 * scale) {
            return false;
        }
        NBTTagCompound decorations = FFDMapDecorations.get(data);
        NBTTagCompound banners = decorations.func_74775_l(BANNERS_KEY);
        String key = Long.toString(pos.func_177986_g());
        int color = FFDMapBanners.baseColor(banner);
        String name = FFDMapBanners.name(banner);
        if (banners.func_150297_b(key, 10) && FFDMapBanners.matches(banners.func_74775_l(key), color, name)) {
            banners.func_82580_o(key);
            FFDMapBanners.remove(data, pos, key);
        } else {
            if (FFDMapBanners.trackLimitExceeded(data)) {
                return false;
            }
            NBTTagCompound marker = NBTUtil.func_186859_a((BlockPos)pos);
            marker.func_74774_a("Color", (byte)color);
            if (!name.isEmpty()) {
                marker.func_74778_a("Name", name);
            }
            banners.func_74782_a(key, (NBTBase)marker);
            byte heading = 8;
            if (data.field_76200_c == -1) {
                int time = (int)(world.func_82737_E() / 10L);
                heading = (byte)(time * time * 34187121 + time * 121 >> 15 & 0xF);
            }
            FFDMapBanners.put(data, new Marker(data, pos, key, color, name, 0.5, heading));
        }
        decorations.func_74782_a(BANNERS_KEY, (NBTBase)banners);
        ((FFDMapDecorationData)data).ffd$setDecorations(decorations);
        data.func_76185_a();
        return true;
    }

    static void restore(MapData data, NBTTagCompound decorations) {
        data.field_76203_h.values().removeIf(marker -> marker instanceof Marker);
        ((FFDMapDecorationData)data).ffd$setBanners(null);
        NBTTagCompound banners = decorations.func_74775_l(BANNERS_KEY);
        for (String key : banners.func_150296_c()) {
            NBTTagCompound marker2 = banners.func_74775_l(key);
            BlockPos pos = NBTUtil.func_186861_c((NBTTagCompound)marker2);
            FFDMapBanners.put(data, new Marker(data, pos, key, marker2.func_74771_c("Color"), marker2.func_74779_i("Name"), 0.0, 8));
        }
    }

    private static boolean trackLimitExceeded(MapData data) {
        int trackedCount = 0;
        for (MapDecoration decoration : data.field_76203_h.values()) {
            if (!(decoration instanceof Marker) && !TRACKED_TYPES.contains(decoration.func_191179_b()) || ++trackedCount <= 256) continue;
            return true;
        }
        return false;
    }

    private static void put(MapData data, Marker marker) {
        long column;
        ArrayList<Marker> markers;
        FFDMapDecorationData access = (FFDMapDecorationData)data;
        FFDMapBanners banners = access.ffd$getBanners();
        if (banners == null) {
            banners = new FFDMapBanners();
            access.ffd$setBanners(banners);
        }
        if ((markers = (ArrayList<Marker>)banners.columns.get(column = ChunkPos.func_77272_a((int)marker.pos.func_177958_n(), (int)marker.pos.func_177952_p()))) == null) {
            markers = new ArrayList<Marker>(1);
            banners.columns.put(column, markers);
        } else {
            markers.removeIf(previous -> ((Marker)previous).key.equals(marker.key));
        }
        markers.add(marker);
        data.field_76203_h.put(FFDMapBanners.decorationKey(marker.key), marker);
    }

    private static void remove(MapData data, BlockPos pos, String key) {
        long column;
        List markers;
        data.field_76203_h.remove(FFDMapBanners.decorationKey(key));
        FFDMapBanners banners = ((FFDMapDecorationData)data).ffd$getBanners();
        if (banners != null && (markers = (List)banners.columns.get(column = ChunkPos.func_77272_a((int)pos.func_177958_n(), (int)pos.func_177952_p()))) != null) {
            markers.removeIf(marker -> ((Marker)marker).key.equals(key));
            if (markers.isEmpty()) {
                banners.removeColumn(data, column);
            }
        }
    }

    public static int sampleHeight(Chunk chunk, int localX, int localZ, World world, MapData data) {
        FFDMapBanners banners = ((FFDMapDecorationData)data).ffd$getBanners();
        if (banners != null && !world.field_72995_K) {
            banners.checkColumn(world, data, (chunk.field_76635_g << 4) + localX, (chunk.field_76647_h << 4) + localZ);
        }
        return chunk.func_76611_b(localX, localZ);
    }

    private void checkColumn(World world, MapData data, int worldX, int worldZ) {
        long column = ChunkPos.func_77272_a((int)worldX, (int)worldZ);
        List markers = (List)this.columns.get(column);
        if (markers == null) {
            return;
        }
        Iterator iterator = markers.iterator();
        while (iterator.hasNext()) {
            Marker marker = (Marker)((Object)iterator.next());
            TileEntity tile = world.func_175625_s(marker.pos);
            if (tile instanceof TileEntityBanner) {
                TileEntityBanner banner = (TileEntityBanner)tile;
                if (marker.color == FFDMapBanners.baseColor(banner) && marker.name.equals(FFDMapBanners.name(banner))) continue;
            }
            iterator.remove();
            data.field_76203_h.remove(FFDMapBanners.decorationKey(marker.key));
            FFDMapDecorations.get(data).func_74775_l(BANNERS_KEY).func_82580_o(marker.key);
            data.func_76185_a();
        }
        if (markers.isEmpty()) {
            this.removeColumn(data, column);
        }
    }

    private void removeColumn(MapData data, long column) {
        this.columns.remove(column);
        if (this.columns.isEmpty()) {
            ((FFDMapDecorationData)data).ffd$setBanners(null);
        }
    }

    static void writeIcons(Iterable<MapDecoration> decorationsOnMap, NBTTagCompound decorations, NBTTagCompound icons) {
        if (!decorations.func_150297_b(BANNERS_KEY, 10)) {
            return;
        }
        NBTTagList markers = new NBTTagList();
        int index = 0;
        for (MapDecoration decoration : decorationsOnMap) {
            if (decoration instanceof Marker) {
                markers.func_74742_a((NBTBase)((Marker)decoration).writeIcon(index));
            }
            ++index;
        }
        icons.func_74782_a(BANNERS_KEY, (NBTBase)markers);
    }

    private static String decorationKey(String key) {
        return "ffd:banner:" + key;
    }

    private static int baseColor(TileEntityBanner banner) {
        return ItemBanner.func_179225_h((ItemStack)banner.func_190615_l()).func_176765_a();
    }

    private static String name(TileEntityBanner banner) {
        return banner.func_145818_k_() ? banner.func_70005_c_() : "";
    }

    private static boolean matches(NBTTagCompound marker, int color, String name) {
        return marker.func_74771_c("Color") == color && marker.func_74779_i("Name").equals(name);
    }

    private static final class Marker
    extends MapDecoration {
        private final BlockPos pos;
        private final String key;
        private final int color;
        private final String name;

        private Marker(MapData data, BlockPos pos, String key, int color, String name, double anchor, byte heading) {
            super(MapDecoration.Type.TARGET_POINT, FFDMapDecorations.coordinate((float)(((double)pos.func_177958_n() + anchor - (double)data.field_76201_a) / (double)(1 << data.field_76197_d))), FFDMapDecorations.coordinate((float)(((double)pos.func_177952_p() + anchor - (double)data.field_76199_b) / (double)(1 << data.field_76197_d))), heading);
            this.pos = pos.func_185334_h();
            this.key = key;
            this.color = color;
            this.name = name;
        }

        private NBTTagCompound writeIcon(int index) {
            NBTTagCompound marker = new NBTTagCompound();
            marker.func_74768_a("Index", index);
            marker.func_74774_a("X", this.func_176112_b());
            marker.func_74774_a("Y", this.func_176113_c());
            marker.func_74774_a("Color", (byte)this.color);
            if (!this.name.isEmpty()) {
                int length = Math.min(this.name.length(), 1024);
                if (length < this.name.length() && Character.isHighSurrogate(this.name.charAt(length - 1))) {
                    --length;
                }
                marker.func_74778_a("Name", this.name.substring(0, length));
            }
            return marker;
        }
    }
}

