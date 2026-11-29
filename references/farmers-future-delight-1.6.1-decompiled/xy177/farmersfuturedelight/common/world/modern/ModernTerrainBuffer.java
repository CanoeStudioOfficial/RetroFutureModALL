/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 */
package xy177.farmersfuturedelight.common.world.modern;

import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationInput;

public final class ModernTerrainBuffer
implements IBlockAccess {
    private final ExtendedBlockStorage[] sections;
    private final ModernGenerationInput input;
    private final boolean skylight;
    private StateReader neighbors;

    public ModernTerrainBuffer(ExtendedBlockStorage[] sections, ModernGenerationInput input, boolean skylight) {
        this.sections = sections;
        this.input = input;
        this.skylight = skylight;
    }

    public ExtendedBlockStorage[] getBlockStorageArray() {
        return this.sections;
    }

    public boolean hasSkylight() {
        return this.skylight;
    }

    public void setNeighborReader(StateReader neighbors) {
        this.neighbors = neighbors;
    }

    public void setState(int localX, int blockY, int localZ, IBlockState state) {
        int logical = blockY - -64 >> 4;
        if (logical < 0 || logical >= this.sections.length) {
            return;
        }
        ExtendedBlockStorage section = this.sections[logical];
        if (section == null) {
            if (state.func_185904_a() == Material.field_151579_a) {
                return;
            }
            this.sections[logical] = section = new ExtendedBlockStorage(blockY >> 4 << 4, this.skylight);
        }
        section.func_177484_a(localX & 0xF, blockY & 0xF, localZ & 0xF, state);
    }

    public IBlockState stateAt(int localX, int blockY, int localZ) {
        int logical = blockY - -64 >> 4;
        if (logical < 0 || logical >= this.sections.length) {
            return Blocks.field_150350_a.func_176223_P();
        }
        ExtendedBlockStorage section = this.sections[logical];
        return section == null ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(localX & 0xF, blockY & 0xF, localZ & 0xF);
    }

    @Nullable
    public TileEntity func_175625_s(BlockPos position) {
        return null;
    }

    public int func_175626_b(BlockPos position, int lightValue) {
        return lightValue << 4;
    }

    public IBlockState func_180495_p(BlockPos position) {
        if (position.func_177958_n() >> 4 != this.input.chunkX || position.func_177952_p() >> 4 != this.input.chunkZ) {
            return this.neighbors == null ? Blocks.field_150350_a.func_176223_P() : this.neighbors.get(position.func_177958_n(), position.func_177956_o(), position.func_177952_p());
        }
        return this.stateAt(position.func_177958_n(), position.func_177956_o(), position.func_177952_p());
    }

    public boolean func_175623_d(BlockPos position) {
        return this.func_180495_p(position).func_185904_a() == Material.field_151579_a;
    }

    public Biome func_180494_b(BlockPos position) {
        return this.input.biomeAt(position.func_177958_n(), position.func_177952_p());
    }

    public int func_175627_a(BlockPos position, EnumFacing direction) {
        return 0;
    }

    public WorldType func_175624_G() {
        return WorldType.field_77137_b;
    }

    public boolean isSideSolid(BlockPos position, EnumFacing side, boolean defaultValue) {
        return this.func_180495_p(position).isSideSolid((IBlockAccess)this, position, side);
    }

    @FunctionalInterface
    public static interface StateReader {
        public IBlockState get(int var1, int var2, int var3);
    }
}

