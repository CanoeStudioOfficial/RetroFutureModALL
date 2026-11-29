/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponentTemplate
 *  net.minecraft.world.gen.structure.WoodlandMansionPieces$MansionTemplate
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponentTemplate;
import net.minecraft.world.gen.structure.WoodlandMansionPieces;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDEntities;

public final class FFDMansionAllayHooks {
    private static final String ALLAY_GROUP_MARKER = "Group of Allays";
    private static final BlockPos PRISON_SIZE = new BlockPos(15, 8, 15);
    private static final BlockPos[] PRISON_CELLS = new BlockPos[]{new BlockPos(2, 2, 8), new BlockPos(4, 2, 2), new BlockPos(5, 2, 12), new BlockPos(12, 2, 12)};

    private FFDMansionAllayHooks() {
    }

    public static void onDataMarker(String marker, BlockPos position, World world, Random random) {
        if (world.field_72995_K || !ALLAY_GROUP_MARKER.equals(marker) || FFDMansionAllayHooks.getAllayEntry() == null) {
            return;
        }
        FFDMansionAllayHooks.spawnGroup(world, position, random);
    }

    public static void onTemplatePlaced(StructureComponentTemplate piece, World world, StructureBoundingBox bounds, Template template, BlockPos origin, PlacementSettings settings) {
        if (piece.getClass() != WoodlandMansionPieces.MansionTemplate.class || world.field_72995_K || !PRISON_SIZE.equals((Object)template.func_186259_a()) || FFDMansionAllayHooks.getAllayEntry() == null || !"2x2_a1".equals(piece.func_143010_b().func_74779_i("Template")) || template.func_186258_a(origin, settings.func_186217_a().func_186223_a(null)).containsValue(ALLAY_GROUP_MARKER)) {
            return;
        }
        for (BlockPos cell : PRISON_CELLS) {
            BlockPos position = Template.func_186266_a((PlacementSettings)settings, (BlockPos)cell).func_177971_a((Vec3i)origin);
            if (!bounds.func_175898_b((Vec3i)position) || !world.func_175623_d(position)) continue;
            FFDMansionAllayHooks.spawnGroup(world, position, new Random(world.func_72905_C() ^ position.func_177986_g()));
        }
    }

    private static void spawnGroup(World world, BlockPos position, Random random) {
        EntityEntry entry = FFDMansionAllayHooks.getAllayEntry();
        if (entry == null) {
            return;
        }
        int count = random.nextInt(3) + 1;
        for (int index = 0; index < count; ++index) {
            Entity allay = entry.newInstance(world);
            if (!(allay instanceof EntityLiving)) continue;
            double angle = Math.PI * 2 * (double)index / (double)count;
            double radius = count == 1 ? 0.0 : 0.22;
            allay.func_70012_b((double)position.func_177958_n() + 0.5 + Math.cos(angle) * radius, (double)position.func_177956_o(), (double)position.func_177952_p() + 0.5 + Math.sin(angle) * radius, random.nextFloat() * 360.0f, 0.0f);
            ((EntityLiving)allay).func_110163_bv();
            world.func_72838_d(allay);
        }
    }

    private static EntityEntry getAllayEntry() {
        if (FFDEntities.isLocalAllayEnabled()) {
            return (EntityEntry)ForgeRegistries.ENTITIES.getValue(FFDEntities.ALLAY_ID);
        }
        if (FFDConfig.allayMode != FFDConfig.FeatureMode.AUTO) {
            return null;
        }
        return FFDCompat.getExternalEntityEntry(FFDCompat.Feature.ALLAY, "allay");
    }
}

