/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.structure.StructureBoundingBox;

public final class FFDStructureBeard {
    public static final FFDStructureBeard EMPTY = new FFDStructureBeard(0, 0, 0, 0, new float[0]);
    private static final float[] KERNEL = new float[13824];
    private final int startX;
    private final int startZ;
    private final int minY;
    private final int height;
    private final float[] values;

    private FFDStructureBeard(int startX, int startZ, int minY, int height, float[] values) {
        this.startX = startX;
        this.startZ = startZ;
        this.minY = minY;
        this.height = height;
        this.values = values;
    }

    public boolean isEmpty() {
        return this.values.length == 0;
    }

    public float sample(int blockX, int blockY, int blockZ) {
        int localX = blockX - this.startX;
        int localZ = blockZ - this.startZ;
        int localY = blockY - this.minY;
        if (localX < 0 || localX >= 16 || localZ < 0 || localZ >= 16 || localY < 0 || localY >= this.height) {
            return 0.0f;
        }
        return this.values[(localZ * 16 + localX) * this.height + localY];
    }

    private static float contribution(int deltaX, int deltaY, int deltaZ) {
        return FFDStructureBeard.contribution(deltaX, deltaY, deltaZ, deltaY);
    }

    private static float contribution(int deltaX, int deltaY, int deltaZ, int heightFromGround) {
        int kernelX = deltaX + 12;
        int kernelY = deltaY + 12;
        int kernelZ = deltaZ + 12;
        if (kernelX < 0 || kernelX >= 24 || kernelY < 0 || kernelY >= 24 || kernelZ < 0 || kernelZ >= 24) {
            return 0.0f;
        }
        float offsetY = (float)heightFromGround + 0.5f;
        float distance = (float)(deltaX * deltaX) + offsetY * offsetY + (float)(deltaZ * deltaZ);
        float value = -offsetY * (float)MathHelper.func_181161_i((double)(distance / 2.0f)) / 2.0f;
        return value * KERNEL[kernelZ * 24 * 24 + kernelX * 24 + kernelY];
    }

    static {
        for (int localZ = 0; localZ < 24; ++localZ) {
            for (int localX = 0; localX < 24; ++localX) {
                for (int localY = 0; localY < 24; ++localY) {
                    double deltaY = (double)(localY - 12) + 0.5;
                    double distance = (double)((localX - 12) * (localX - 12)) + deltaY * deltaY + (double)((localZ - 12) * (localZ - 12));
                    FFDStructureBeard.KERNEL[localZ * 24 * 24 + localX * 24 + localY] = (float)Math.pow(Math.E, -distance / 16.0);
                }
            }
        }
    }

    static final class Builder {
        private final int startX;
        private final int startZ;
        private final int worldMinY;
        private final int worldMaxY;
        private final List<Piece> pieces = new ArrayList<Piece>();
        private final List<BlockPos> junctions = new ArrayList<BlockPos>();
        private int minY = Integer.MAX_VALUE;
        private int maxY = Integer.MIN_VALUE;

        Builder(int chunkX, int chunkZ, int worldMinY, int worldMaxY) {
            this.startX = chunkX * 16;
            this.startZ = chunkZ * 16;
            this.worldMinY = worldMinY;
            this.worldMaxY = worldMaxY;
        }

        void piece(StructureBoundingBox bounds, int groundDelta) {
            this.piece(bounds, groundDelta, Adjustment.THIN);
        }

        void piece(StructureBoundingBox bounds, int groundDelta, Adjustment adjustment) {
            int padding;
            int n = padding = adjustment == Adjustment.BURY ? 5 : 11;
            if (!bounds.func_78885_a(this.startX - padding, this.startZ - padding, this.startX + 15 + padding, this.startZ + 15 + padding)) {
                return;
            }
            Piece piece = new Piece(bounds, groundDelta, adjustment);
            this.pieces.add(piece);
            this.include(piece.ground, piece.top);
        }

        void junction(BlockPos position) {
            if (position.func_177958_n() < this.startX - 11 || position.func_177958_n() > this.startX + 26 || position.func_177952_p() < this.startZ - 11 || position.func_177952_p() > this.startZ + 26) {
                return;
            }
            this.junctions.add(position);
            this.include(position.func_177956_o(), position.func_177956_o());
        }

        private void include(int ground, int top) {
            this.minY = Math.min(this.minY, Math.max(this.worldMinY, ground - 12));
            this.maxY = Math.max(this.maxY, Math.min(this.worldMaxY - 1, top + 11));
        }

        FFDStructureBeard build() {
            if (this.minY > this.maxY) {
                return EMPTY;
            }
            int height = this.maxY - this.minY + 1;
            float[] result = new float[256 * height];
            for (Piece piece : this.pieces) {
                StructureBoundingBox bounds = piece.bounds;
                int radius = piece.adjustment == Adjustment.BURY ? 6 : 12;
                for (int localZ = 0; localZ < 16; ++localZ) {
                    int blockZ = this.startZ + localZ;
                    int deltaZ = Math.max(0, Math.max(bounds.field_78896_c - blockZ, blockZ - bounds.field_78892_f));
                    if (deltaZ >= radius) continue;
                    for (int localX = 0; localX < 16; ++localX) {
                        int blockX = this.startX + localX;
                        int deltaX = Math.max(0, Math.max(bounds.field_78897_a - blockX, blockX - bounds.field_78893_d));
                        if (deltaX >= radius) continue;
                        int offset = (localZ * 16 + localX) * height;
                        for (int blockY = Math.max(this.minY, piece.ground - 12); blockY <= Math.min(this.maxY, piece.top + 11); ++blockY) {
                            int heightFromGround = blockY - piece.ground;
                            if (piece.adjustment == Adjustment.BURY) {
                                float distanceSquared = (float)(deltaX * deltaX + deltaZ * deltaZ) + (float)(heightFromGround * heightFromGround) * 0.25f;
                                if (!(distanceSquared < 36.0f)) continue;
                                int n = offset + blockY - this.minY;
                                result[n] = result[n] + (1.0f - MathHelper.func_76129_c((float)distanceSquared) / 6.0f);
                                continue;
                            }
                            int deltaY = piece.adjustment == Adjustment.BOX ? Math.max(0, Math.max(-heightFromGround, blockY - piece.top)) : heightFromGround;
                            int n = offset + blockY - this.minY;
                            result[n] = result[n] + FFDStructureBeard.contribution(deltaX, deltaY, deltaZ, heightFromGround) * 0.8f;
                        }
                    }
                }
            }
            for (BlockPos junction : this.junctions) {
                for (int localZ = Math.max(0, junction.func_177952_p() - 12 - this.startZ); localZ <= Math.min(15, junction.func_177952_p() + 11 - this.startZ); ++localZ) {
                    for (int localX = Math.max(0, junction.func_177958_n() - 12 - this.startX); localX <= Math.min(15, junction.func_177958_n() + 11 - this.startX); ++localX) {
                        int offset = (localZ * 16 + localX) * height;
                        for (int blockY = Math.max(this.minY, junction.func_177956_o() - 12); blockY <= Math.min(this.maxY, junction.func_177956_o() + 11); ++blockY) {
                            int n = offset + blockY - this.minY;
                            result[n] = result[n] + FFDStructureBeard.contribution(this.startX + localX - junction.func_177958_n(), blockY - junction.func_177956_o(), this.startZ + localZ - junction.func_177952_p()) * 0.4f;
                        }
                    }
                }
            }
            return new FFDStructureBeard(this.startX, this.startZ, this.minY, height, result);
        }
    }

    private static final class Piece {
        private final StructureBoundingBox bounds;
        private final int ground;
        private final int top;
        private final Adjustment adjustment;

        private Piece(StructureBoundingBox bounds, int groundDelta, Adjustment adjustment) {
            this.bounds = bounds;
            this.ground = bounds.field_78895_b + groundDelta;
            this.top = adjustment == Adjustment.BOX ? Math.max(this.ground, bounds.field_78894_e) : this.ground;
            this.adjustment = adjustment;
        }
    }

    static enum Adjustment {
        THIN,
        BOX,
        BURY;

    }
}

