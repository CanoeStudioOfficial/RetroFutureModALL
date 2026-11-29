/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.common.tile;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.common.block.BlockJigsaw;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;

public final class TileEntityJigsaw
extends TileEntity {
    private NBTTagCompound definition = TileEntityJigsaw.defaults();

    private static NBTTagCompound defaults() {
        NBTTagCompound data = new NBTTagCompound();
        data.func_74778_a("name", "minecraft:empty");
        data.func_74778_a("target", "minecraft:empty");
        data.func_74778_a("pool", "minecraft:empty");
        data.func_74778_a("final_state", "minecraft:air");
        data.func_74778_a("joint", "rollable");
        data.func_74768_a("selection_priority", 0);
        data.func_74768_a("placement_priority", 0);
        return data;
    }

    public NBTTagCompound getDefinition() {
        return this.definition.func_74737_b();
    }

    public void configure(NBTTagCompound data) {
        NBTTagCompound result = TileEntityJigsaw.defaults();
        for (String key : new String[]{"name", "target", "pool"}) {
            String value = data.func_74779_i(key);
            if (value.length() > 256 || value.isEmpty()) {
                throw new IllegalArgumentException(key);
            }
            result.func_74778_a(key, new ResourceLocation(value).toString());
        }
        String finalState = data.func_74779_i("final_state");
        if (finalState.isEmpty() || finalState.length() > 1024) {
            throw new IllegalArgumentException("final_state");
        }
        FFDJigsawPlacement.parseFinalState(finalState);
        result.func_74778_a("final_state", finalState);
        String joint = data.func_74779_i("joint");
        if (!"aligned".equals(joint) && !"rollable".equals(joint)) {
            throw new IllegalArgumentException("joint");
        }
        result.func_74778_a("joint", joint);
        result.func_74768_a("selection_priority", data.func_74762_e("selection_priority"));
        result.func_74768_a("placement_priority", data.func_74762_e("placement_priority"));
        this.definition = result;
        this.func_70296_d();
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
        }
    }

    public NBTTagCompound func_189515_b(NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_179237_a(this.definition);
        return data;
    }

    public void func_145839_a(NBTTagCompound data) {
        IBlockState state;
        super.func_145839_a(data);
        NBTTagCompound result = TileEntityJigsaw.defaults();
        for (String key : result.func_150296_c()) {
            if (!data.func_150297_b(key, (int)result.func_150299_b(key))) continue;
            result.func_74782_a(key, data.func_74781_a(key).func_74737_b());
        }
        if (!data.func_150297_b("joint", 8) && this.field_145850_b != null && (state = this.field_145850_b.func_180495_p(this.field_174879_c)).func_177230_c() instanceof BlockJigsaw && ((BlockJigsaw.Orientation)((Object)state.func_177229_b(BlockJigsaw.ORIENTATION))).front.func_176740_k() != EnumFacing.Axis.Y) {
            result.func_74778_a("joint", "aligned");
        }
        this.definition = result;
    }

    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }

    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }

    public void onDataPacket(NetworkManager manager, SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
    }
}

