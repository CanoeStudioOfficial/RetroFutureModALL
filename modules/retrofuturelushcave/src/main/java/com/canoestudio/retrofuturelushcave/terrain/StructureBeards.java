package com.canoestudio.retrofuturelushcave.terrain;

import com.canoestudio.retrofuturecore.structure.TerrainAdaptation;
import com.canoestudio.retrofuturelushcave.RetroFutureLushCave;
import com.canoestudio.retrofuturelushcave.terrain.core.Beardifier;
import com.canoestudio.retrofuturelushcave.terrain.core.Pipeline;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class StructureBeards implements Pipeline.BeardSource {

    private final World world;
    private final ModernStructures.Village village;
    private final ModernStructures.Stronghold stronghold;
    private final Set<String> unsupported = new HashSet<>();

    StructureBeards(World world, ModernStructures.Village village, ModernStructures.Stronghold stronghold) {
        this.world = world;
        this.village = village;
        this.stronghold = stronghold;
    }

    @Override
    public Beardifier forChunk(int cx, int cz) {
        final List<Beardifier.Piece> pieces = new ArrayList<>();
        List<TerrainAdaptation.Entry> registered = TerrainAdaptation.registered();
        if (village != null) {
            village.startsNear(world, cx, cz, start -> {
                for (StructureComponent c : start.getComponents()) {
                    if (ModernStructures.grounded(c)) {
                        StructureBoundingBox b = c.getBoundingBox();
                        pieces.add(new Beardifier.Piece(b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ, Beardifier.BEARD,
                                true, ModernStructures.groundOf(c) - b.minY, true, new int[0]));
                    }
                }
            });
        } else {
            for (TerrainAdaptation.Entry e : registered) {
                if (e.kind.equals(com.canoestudio.retrofuturecore.structure.Structures.VILLAGE)) {
                    plan(e, cx, cz, pieces);
                }
            }
        }
        stronghold.startsNear(world, cx, cz, start -> add(start, Beardifier.BURY, pieces));
        for (TerrainAdaptation.Entry e : registered) {
            if (village != null || !e.kind.equals(com.canoestudio.retrofuturecore.structure.Structures.VILLAGE)) {
                plan(e, cx, cz, pieces);
            }
        }
        return pieces.isEmpty() ? null : Beardifier.forChunk(cx, cz, pieces);
    }

    private void plan(TerrainAdaptation.Entry e, int cx, int cz, List<Beardifier.Piece> pieces) {
        final int effect = effect(e);
        if (effect == Beardifier.NONE) {
            return;
        }
        try {
            e.planner.startsNear(world, cx, cz, start -> add(start, effect, pieces));
        } catch (RuntimeException ex) {
            RetroFutureLushCave.LOGGER.error("Laying out {} near chunk {}, {} failed; the terrain does not adapt to it there.",
                    e.kind, cx, cz, ex);
        }
    }

    private static void add(StructureStart start, int effect, List<Beardifier.Piece> pieces) {
        for (StructureComponent c : start.getComponents()) {
            StructureBoundingBox b = c.getBoundingBox();
            if (c instanceof TerrainAdaptation.AdaptingPiece) {
                TerrainAdaptation.AdaptingPiece a = (TerrainAdaptation.AdaptingPiece) c;
                int[] j = a.junctions();
                pieces.add(new Beardifier.Piece(b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ, effect, true,
                        a.groundLevelDelta(), a.rigid(), j == null ? new int[0] : j));
            } else {
                pieces.add(new Beardifier.Piece(b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ, effect));
            }
        }
    }

    private int effect(TerrainAdaptation.Entry e) {
        switch (e.adaptation) {
            case BEARD_THIN:
                return Beardifier.BEARD;
            case BURY:
                return Beardifier.BURY;
            case BEARD_BOX:
                return Beardifier.BEARD_BOX;
            case NONE:
                return Beardifier.NONE;
            default:
                if (unsupported.add(e.kind)) {
                    RetroFutureLushCave.LOGGER.warn("{} asks for terrain adaptation {}, which 1.18.2's terrain does not "
                            + "have; the terrain does not adapt to it.", e.kind, e.adaptation);
                }
                return Beardifier.NONE;
        }
    }
}
