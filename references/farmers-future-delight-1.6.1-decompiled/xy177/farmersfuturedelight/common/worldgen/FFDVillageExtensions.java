/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureVillagePieces
 *  net.minecraft.world.gen.structure.StructureVillagePieces$PieceWeight
 *  net.minecraft.world.gen.structure.StructureVillagePieces$Start
 *  net.minecraft.world.gen.structure.StructureVillagePieces$Village
 *  net.minecraft.world.gen.structure.template.TemplateManager
 *  net.minecraftforge.fml.common.registry.VillagerRegistry
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

final class FFDVillageExtensions {
    private static final String TORO_QUEST_KEEP = "net.torocraft.toroquest.generation.village.VillageHandlerKeep$VillagePieceKeep";
    private final StructureVillagePieces.Start start;
    private final List<StructureVillagePieces.PieceWeight> weights;
    private final StructureVillagePieces.PieceWeight toroQuestKeep;

    FFDVillageExtensions(WorldServer world, BlockPos origin, Random random) {
        this.weights = StructureVillagePieces.func_75084_a((Random)random, (int)0);
        this.weights.removeIf(weight -> weight.field_75090_a.getName().startsWith("net.minecraft."));
        this.toroQuestKeep = this.weights.stream().filter(weight -> weight.field_75088_b > 0 && weight.func_75086_a() && TORO_QUEST_KEEP.equals(weight.field_75090_a.getName())).findFirst().orElse(null);
        if (this.toroQuestKeep != null) {
            this.weights.remove(this.toroQuestKeep);
        }
        this.start = this.weights.isEmpty() && this.toroQuestKeep == null ? null : new StructureVillagePieces.Start(world.func_72959_q(), 0, random, origin.func_177958_n(), origin.func_177952_p(), this.weights, 0);
    }

    List<StructureVillagePieces.PieceWeight> available() {
        ArrayList<StructureVillagePieces.PieceWeight> result = new ArrayList<StructureVillagePieces.PieceWeight>();
        for (StructureVillagePieces.PieceWeight weight : this.weights) {
            if (weight.field_75088_b <= 0 || !weight.func_75086_a()) continue;
            result.add(weight);
        }
        return result;
    }

    StructureVillagePieces.PieceWeight toroQuestKeep() {
        return this.toroQuestKeep;
    }

    StructureComponent buildToroQuestKeep(BlockPos entrance, EnumFacing facing, int depth, Random random) {
        int factoryY = Math.max(64, entrance.func_177956_o());
        StructureVillagePieces.Village piece = VillagerRegistry.getVillageComponent((StructureVillagePieces.PieceWeight)this.toroQuestKeep, (StructureVillagePieces.Start)this.start, Collections.emptyList(), (Random)random, (int)entrance.func_177958_n(), (int)factoryY, (int)entrance.func_177952_p(), (EnumFacing)facing, (int)depth);
        if (piece == null) {
            return null;
        }
        StructureBoundingBox bounds = piece.func_74874_b();
        int dx = facing.func_176740_k() == EnumFacing.Axis.Z ? entrance.func_177958_n() - bounds.field_78897_a - bounds.func_78883_b() / 2 : 0;
        int dz = facing.func_176740_k() == EnumFacing.Axis.X ? entrance.func_177952_p() - bounds.field_78896_c - bounds.func_78880_d() / 2 : 0;
        piece.func_181138_a(dx, entrance.func_177956_o() - bounds.field_78895_b - 1, dz);
        return piece;
    }

    List<StructureComponent> build(StructureVillagePieces.PieceWeight weight, BlockPos origin, EnumFacing facing, int depth, List<StructureBoundingBox> occupied, StructureBoundingBox enclosing, Random random) {
        if (this.start == null || facing.func_176740_k() == EnumFacing.Axis.Y || !weight.func_75085_a(depth)) {
            return Collections.emptyList();
        }
        ArrayList<ReservedSpace> components = new ArrayList<ReservedSpace>();
        for (StructureBoundingBox bounds : occupied) {
            components.add(new ReservedSpace(bounds));
        }
        int first = components.size();
        StructureVillagePieces.Village piece = VillagerRegistry.getVillageComponent((StructureVillagePieces.PieceWeight)weight, (StructureVillagePieces.Start)this.start, components, (Random)random, (int)origin.func_177958_n(), (int)origin.func_177956_o(), (int)origin.func_177952_p(), (EnumFacing)facing, (int)depth);
        if (piece == null) {
            return Collections.emptyList();
        }
        StructureBoundingBox bounds = piece.func_74874_b();
        if (enclosing != null && (bounds.field_78897_a < enclosing.field_78897_a || bounds.field_78893_d > enclosing.field_78893_d || bounds.field_78895_b < enclosing.field_78895_b || bounds.field_78894_e > enclosing.field_78894_e || bounds.field_78896_c < enclosing.field_78896_c || bounds.field_78892_f > enclosing.field_78892_f)) {
            return Collections.emptyList();
        }
        components.add((ReservedSpace)piece);
        ++weight.field_75089_c;
        this.start.field_74926_d = weight;
        this.start.field_74932_i.clear();
        this.start.field_74930_j.clear();
        piece.func_74861_a((StructureComponent)this.start, components, random);
        int built = 0;
        while (!this.start.field_74932_i.isEmpty() || !this.start.field_74930_j.isEmpty()) {
            if (++built > 512 || components.size() - first > 512) {
                throw new IllegalArgumentException("External village component limit exceeded");
            }
            List pending = this.start.field_74930_j.isEmpty() ? this.start.field_74932_i : this.start.field_74930_j;
            StructureComponent next = (StructureComponent)pending.remove(random.nextInt(pending.size()));
            next.func_74861_a((StructureComponent)this.start, components, random);
        }
        return new ArrayList<StructureComponent>(components.subList(first, components.size()));
    }

    private static final class ReservedSpace
    extends StructureComponent {
        private ReservedSpace(StructureBoundingBox bounds) {
            super(0);
            this.field_74887_e = new StructureBoundingBox(bounds);
        }

        protected void func_143012_a(NBTTagCompound tag) {
        }

        protected void func_143011_b(NBTTagCompound tag, TemplateManager manager) {
        }

        public boolean func_74875_a(World world, Random random, StructureBoundingBox bounds) {
            return true;
        }
    }
}

