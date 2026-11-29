/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.common.world.nether;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.world.nether.NetherFeaturePlacement;

final class NetherOreFeature
implements NetherFeaturePlacement.Feature {
    private final int size;
    private final float discard;
    private final boolean scattered;
    private final List<Set<Block>> targets = new ArrayList<Set<Block>>();
    private final List<IBlockState> states = new ArrayList<IBlockState>();

    NetherOreFeature(JsonObject definition, boolean scattered) {
        this.size = definition.get("size").getAsInt();
        this.discard = definition.has("discard_chance_on_air_exposure") ? definition.get("discard_chance_on_air_exposure").getAsFloat() : 0.0f;
        this.scattered = scattered;
        for (JsonElement element : definition.getAsJsonArray("targets")) {
            JsonObject entry = element.getAsJsonObject();
            JsonObject predicate = entry.getAsJsonObject("target");
            if (predicate.has("block")) {
                this.targets.add(NetherFeaturePlacement.blocks(predicate.get("block")));
            } else {
                this.targets.add(NetherFeaturePlacement.blocks((JsonElement)new JsonPrimitive("#" + predicate.get("tag").getAsString())));
            }
            this.states.add(NetherFeaturePlacement.state(entry.get("state")));
        }
    }

    @Override
    public void place(NetherFeaturePlacement.Context context, Random random, BlockPos pos) {
        int index;
        if (this.scattered) {
            int count = random.nextInt(this.size + 1);
            for (int attempt = 0; attempt < count; ++attempt) {
                int spread = Math.min(attempt, 7);
                BlockPos candidate = pos.func_177982_a(Math.round((random.nextFloat() - random.nextFloat()) * (float)spread), Math.round((random.nextFloat() - random.nextFloat()) * (float)spread), Math.round((random.nextFloat() - random.nextFloat()) * (float)spread));
                this.replace(context, random, candidate);
            }
            return;
        }
        float angle = random.nextFloat() * (float)Math.PI;
        float spread = (float)this.size / 8.0f;
        int radius = MathHelper.func_76123_f((float)(((float)this.size / 16.0f * 2.0f + 1.0f) / 2.0f));
        double startX = (double)pos.func_177958_n() + Math.sin(angle) * (double)spread;
        double endX = (double)pos.func_177958_n() - Math.sin(angle) * (double)spread;
        double startZ = (double)pos.func_177952_p() + Math.cos(angle) * (double)spread;
        double endZ = (double)pos.func_177952_p() - Math.cos(angle) * (double)spread;
        double startY = pos.func_177956_o() + random.nextInt(3) - 2;
        double endY = pos.func_177956_o() + random.nextInt(3) - 2;
        int minimumX = pos.func_177958_n() - MathHelper.func_76123_f((float)spread) - radius;
        int minimumY = pos.func_177956_o() - 2 - radius;
        int minimumZ = pos.func_177952_p() - MathHelper.func_76123_f((float)spread) - radius;
        int width = 2 * (MathHelper.func_76123_f((float)spread) + radius);
        int height = 2 * (2 + radius);
        BitSet visited = new BitSet(width * width * height);
        double[] spheres = new double[this.size * 4];
        for (index = 0; index < this.size; ++index) {
            float fraction = (float)index / (float)this.size;
            spheres[index * 4] = startX + (double)fraction * (endX - startX);
            spheres[index * 4 + 1] = startY + (double)fraction * (endY - startY);
            spheres[index * 4 + 2] = startZ + (double)fraction * (endZ - startZ);
            double scale = random.nextDouble() * (double)this.size / 16.0;
            spheres[index * 4 + 3] = ((double)(MathHelper.func_76126_a((float)((float)Math.PI * fraction)) + 1.0f) * scale + 1.0) / 2.0;
        }
        for (int first = 0; first < this.size - 1; ++first) {
            if (spheres[first * 4 + 3] <= 0.0) continue;
            for (int second = first + 1; second < this.size; ++second) {
                double deltaZ;
                double deltaY;
                double deltaX;
                double deltaRadius;
                if (spheres[second * 4 + 3] <= 0.0 || !((deltaRadius = spheres[first * 4 + 3] - spheres[second * 4 + 3]) * deltaRadius > (deltaX = spheres[first * 4] - spheres[second * 4]) * deltaX + (deltaY = spheres[first * 4 + 1] - spheres[second * 4 + 1]) * deltaY + (deltaZ = spheres[first * 4 + 2] - spheres[second * 4 + 2]) * deltaZ)) continue;
                spheres[(deltaRadius > 0.0 ? second : first) * 4 + 3] = -1.0;
            }
        }
        for (index = 0; index < this.size; ++index) {
            double sphereRadius = spheres[index * 4 + 3];
            if (sphereRadius < 0.0) continue;
            double centerX = spheres[index * 4];
            double centerY = spheres[index * 4 + 1];
            double centerZ = spheres[index * 4 + 2];
            int minX = Math.max(MathHelper.func_76128_c((double)(centerX - sphereRadius)), minimumX);
            int minY = Math.max(MathHelper.func_76128_c((double)(centerY - sphereRadius)), minimumY);
            int minZ = Math.max(MathHelper.func_76128_c((double)(centerZ - sphereRadius)), minimumZ);
            int maxX = Math.max(MathHelper.func_76128_c((double)(centerX + sphereRadius)), minX);
            int maxY = Math.max(MathHelper.func_76128_c((double)(centerY + sphereRadius)), minY);
            int maxZ = Math.max(MathHelper.func_76128_c((double)(centerZ + sphereRadius)), minZ);
            for (int blockX = minX; blockX <= maxX; ++blockX) {
                double normalizedX = ((double)blockX + 0.5 - centerX) / sphereRadius;
                if (normalizedX * normalizedX >= 1.0) continue;
                for (int blockY = minY; blockY <= maxY; ++blockY) {
                    double normalizedY = ((double)blockY + 0.5 - centerY) / sphereRadius;
                    if (normalizedX * normalizedX + normalizedY * normalizedY >= 1.0) continue;
                    for (int blockZ = minZ; blockZ <= maxZ; ++blockZ) {
                        int bit;
                        double normalizedZ = ((double)blockZ + 0.5 - centerZ) / sphereRadius;
                        if (normalizedX * normalizedX + normalizedY * normalizedY + normalizedZ * normalizedZ >= 1.0 || visited.get(bit = blockX - minimumX + (blockY - minimumY) * width + (blockZ - minimumZ) * width * height)) continue;
                        visited.set(bit);
                        this.replace(context, random, new BlockPos(blockX, blockY, blockZ));
                    }
                }
            }
        }
    }

    private void replace(NetherFeaturePlacement.Context context, Random random, BlockPos pos) {
        if (!context.available(pos)) {
            return;
        }
        Block current = context.get(pos).func_177230_c();
        for (int index = 0; index < this.targets.size(); ++index) {
            if (this.states.get(index) == null || !this.targets.get(index).contains(current)) continue;
            if (this.discard > 0.0f && (this.discard >= 1.0f || random.nextFloat() < this.discard)) {
                boolean exposed = false;
                for (EnumFacing direction : EnumFacing.values()) {
                    if (context.get(pos.func_177972_a(direction)).func_185904_a() != Material.field_151579_a) continue;
                    exposed = true;
                    break;
                }
                if (exposed) continue;
            }
            context.set(pos, this.states.get(index));
            return;
        }
    }
}

