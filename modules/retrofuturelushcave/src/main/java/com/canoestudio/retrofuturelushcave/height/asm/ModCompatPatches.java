package com.canoestudio.retrofuturelushcave.height.asm;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

import static com.canoestudio.retrofuturelushcave.height.asm.Asm.*;

final class ModCompatPatches {

    static final String BC_HOOKS = "com/canoestudio/retrofuturelushcave/height/compat/BuildCraftHooks";
    static final String KAGIC_HOOKS = "com/canoestudio/retrofuturelushcave/height/compat/KagicHooks";
    static final String PARASITES_HOOKS = "com/canoestudio/retrofuturelushcave/height/compat/ParasitesHooks";
    private static final String POS = "Lnet/minecraft/util/math/BlockPos;";
    private static final String TE = "Lnet/minecraft/tileentity/TileEntity;";

    private ModCompatPatches() {
    }

    static MethodInsnNode bc(String name, String desc) {
        return new MethodInsnNode(Opcodes.INVOKESTATIC, BC_HOOKS, name, desc, false);
    }

    static MethodInsnNode kagic(String name, String desc) {
        return new MethodInsnNode(Opcodes.INVOKESTATIC, KAGIC_HOOKS, name, desc, false);
    }

    static P ldc(final Object value) {
        return n -> n instanceof LdcInsnNode && value.equals(((LdcInsnNode) n).cst);
    }

    static P own(final int opcode, final String name) {
        return n -> n.getOpcode() == opcode && ((FieldInsnNode) n).name.equals(name);
    }

    static P iinc(final int increment) {
        return n -> n instanceof IincInsnNode && ((IincInsnNode) n).incr == increment;
    }

    static FieldNode field(ClassNode node, String name) {
        for (FieldNode f : node.fields) {
            if (f.name.equals(name)) {
                return f;
            }
        }
        return null;
    }

    abstract static class ModPatch extends ClassPatch {
        ModPatch(String target, String label) {
            super(target, label);
        }

        @Override
        protected final boolean modCompat() {
            return true;
        }
    }

    static final class QuarryPatch extends ModPatch {
        QuarryPatch() {
            super("buildcraft.builders.tile.TileQuarry", "BuildCraftQuarry");
        }

        @Override
        protected void apply(ClassNode node) {
            // B1: int minY = max.getY() - 1 - BCCoreConfig.miningMaxDepth;
            //     if (world.isOutsideBuildHeight(new BlockPos(min.getX(), minY, min.getZ()))) minY = 0;
            MethodNode m = method(node, "onPlacedBy", "onPlacedBy",
                    "(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/item/ItemStack;)V");
            FieldInsnNode depth = null;
            int floor = -1;
            for (AbstractInsnNode n : expect("onPlacedBy.depth", m, 1, getY(), icst(1), op(Opcodes.ISUB),
                    own(Opcodes.GETSTATIC, "miningMaxDepth"), op(Opcodes.ISUB), istore(-1))) {
                depth = (FieldInsnNode) at(n, 3);
                floor = ((VarInsnNode) at(n, 5)).var;
            }
            if (depth == null) {
                return;
            }
            for (AbstractInsnNode n : expect("onPlacedBy.floor", m, 1,
                    invoke(Opcodes.INVOKEVIRTUAL, "isOutsideBuildHeight", "func_189509_E", "(" + POS + ")Z"),
                    op(Opcodes.IFEQ), icst(0), istore(floor))) {
                replace(m, at(n, 2), list(new VarInsnNode(Opcodes.ALOAD, 0), bc("quarryFloor", "(" + TE + ")I")));
            }

            // B2: right after readFromNBT reads the boxes and the iterator (boxIterator = BoxIterator.readFromNbt(..)):
            //     BlockPos low = savedQuarryFloor(this, frameBox.max(), miningBox.min(), miningMaxDepth);
            //     miningBox.setMin(low);  (BuildCraft's setMin ignores null)
            //     boxIterator = quarryIterator(boxIterator, low);
            FieldNode frameBox = field(node, "frameBox");
            FieldNode miningBox = field(node, "miningBox");
            FieldNode iterator = field(node, "boxIterator");
            if (!site("fields", frameBox != null && miningBox != null && iterator != null
                    && frameBox.desc.equals(miningBox.desc))) {
                return;
            }
            String box = Type.getType(miningBox.desc).getInternalName();
            m = method(node, "readFromNBT", "func_145839_a", "(Lnet/minecraft/nbt/NBTTagCompound;)V");
            int boxesRead = -1;
            for (AbstractInsnNode n : expect("readFromNBT.boxes", m, 1, own(Opcodes.GETFIELD, "frameBox"), aload(1),
                    ldc("frame"), op(Opcodes.INVOKEVIRTUAL), op(Opcodes.INVOKEVIRTUAL))) {
                boxesRead = m.instructions.indexOf(n);
            }
            if (boxesRead < 0) {
                return;
            }
            for (AbstractInsnNode n : expect("readFromNBT.iterator", m, 1, ldc("boxIterator"), op(Opcodes.INVOKEVIRTUAL),
                    op(Opcodes.INVOKESTATIC), own(Opcodes.PUTFIELD, "boxIterator"))) {
                // Both boxes are read by then (the mining box first, then the frame box).
                if (!site("readFromNBT.order", boxesRead < m.instructions.indexOf(n))) {
                    return;
                }
                int low = m.maxLocals;
                m.maxLocals += 1;
                m.instructions.insert(at(n, 3), list(
                        new VarInsnNode(Opcodes.ALOAD, 0),
                        new VarInsnNode(Opcodes.ALOAD, 0),
                        new FieldInsnNode(Opcodes.GETFIELD, node.name, frameBox.name, frameBox.desc),
                        new MethodInsnNode(Opcodes.INVOKEVIRTUAL, box, "max", "()" + POS, false),
                        new VarInsnNode(Opcodes.ALOAD, 0),
                        new FieldInsnNode(Opcodes.GETFIELD, node.name, miningBox.name, miningBox.desc),
                        new MethodInsnNode(Opcodes.INVOKEVIRTUAL, box, "min", "()" + POS, false),
                        new FieldInsnNode(Opcodes.GETSTATIC, depth.owner, depth.name, depth.desc),
                        bc("savedQuarryFloor", "(" + TE + POS + POS + "I)" + POS),
                        new VarInsnNode(Opcodes.ASTORE, low),
                        new VarInsnNode(Opcodes.ALOAD, 0),
                        new FieldInsnNode(Opcodes.GETFIELD, node.name, miningBox.name, miningBox.desc),
                        new VarInsnNode(Opcodes.ALOAD, low),
                        new MethodInsnNode(Opcodes.INVOKEVIRTUAL, box, "setMin", "(" + POS + ")V", false),
                        new VarInsnNode(Opcodes.ALOAD, 0),
                        new VarInsnNode(Opcodes.ALOAD, 0),
                        new FieldInsnNode(Opcodes.GETFIELD, node.name, iterator.name, iterator.desc),
                        new VarInsnNode(Opcodes.ALOAD, low),
                        bc("quarryIterator", "(Ljava/lang/Object;" + POS + ")Ljava/lang/Object;"),
                        new TypeInsnNode(Opcodes.CHECKCAST, Type.getType(iterator.desc).getInternalName()),
                        new FieldInsnNode(Opcodes.PUTFIELD, node.name, iterator.name, iterator.desc)));
            }
        }
    }

    static final class SpringPopulatePatch extends ModPatch {
        SpringPopulatePatch() {
            super("buildcraft.core.gen.SpringPopulate", "BuildCraftSpringPopulate");
        }

        @Override
        protected void apply(ClassNode node) {
            MethodNode m = method(node, "doPopulate", "doPopulate", "(Lnet/minecraft/world/World;Ljava/util/Random;II)V");
            int layer = -1;
            for (AbstractInsnNode n : expect("doPopulate.loop", m, 1, iload(-1), icst(5), op(Opcodes.IF_ICMPGE))) {
                layer = ((VarInsnNode) n).var;
            }
            if (layer < 0) {
                return;
            }
            for (AbstractInsnNode n : expect("doPopulate.search", m, 1, iload(-1), iload(layer), iload(-1),
                    invoke(Opcodes.INVOKESPECIAL, "<init>", "<init>", "(III)V"), op(Opcodes.ASTORE), aload(0), aload(-1),
                    invoke(Opcodes.INVOKEVIRTUAL, "getBlockState", "func_180495_p", null))) {
                m.instructions.insert(at(n, 1), list(new VarInsnNode(Opcodes.ALOAD, 0),
                        bc("springY", "(I" + WORLD_DESC + ")I")));
            }
            // y = i > 0 ? i : i - 1: both branches meet at the store.
            for (AbstractInsnNode n : expect("doPopulate.spring", m, 1, iload(layer), icst(1), op(Opcodes.ISUB),
                    istore(-1))) {
                m.instructions.insertBefore(at(n, 3), list(new VarInsnNode(Opcodes.ALOAD, 0),
                        bc("springY", "(I" + WORLD_DESC + ")I")));
            }
        }
    }

    static final class InjectorPatch extends ModPatch {
        InjectorPatch() {
            super("mod.akrivus.kagic.blocks.BlockInjector", "KagicInjector");
        }

        private static org.objectweb.asm.tree.InsnList floor() {
            return list(new VarInsnNode(Opcodes.ALOAD, 1), kagic("injectorFloor", "(" + WORLD_DESC + ")I"));
        }

        @Override
        protected void apply(ClassNode node) {
            String desc = "(" + WORLD_DESC + POS + ")I";
            // int y = -1; int floor = 5;
            MethodNode m = method(node, "calcDistanceAutomatically", "calcDistanceAutomatically", desc);
            for (AbstractInsnNode n : expect("calcDistanceAutomatically.floor", m, 1, icst(-1), istore(-1), icst(5),
                    istore(-1))) {
                replace(m, at(n, 2), floor());
            }

            m = method(node, "calcDistanceUsingRedstoneSignals", "calcDistanceUsingRedstoneSignals", desc);
            // if (seed.getY() < 5 || bedrock) distance -= 5 - seed.getY();
            AbstractInsnNode check = null;
            for (AbstractInsnNode n : expect("calcDistanceUsingRedstoneSignals.floorCheck", m, 1, getY(), icst(5),
                    op(Opcodes.IF_ICMPLT))) {
                check = at(n, 1);
            }
            AbstractInsnNode clamp = null;
            for (AbstractInsnNode n : expect("calcDistanceUsingRedstoneSignals.floorClamp", m, 1, iload(-1), icst(5),
                    aload(-1), getY(), op(Opcodes.ISUB), op(Opcodes.ISUB))) {
                clamp = at(n, 1);
            }
            // if (seed already there) distance += 256;
            IincInsnNode taken = null;
            for (AbstractInsnNode n : expect("calcDistanceUsingRedstoneSignals.seedTaken", m, 1, iinc(256))) {
                taken = (IincInsnNode) n;
            }
            if (check != null && clamp != null && taken != null) {
                replace(m, check, floor());
                replace(m, clamp, floor());
                replace(m, taken, list(new VarInsnNode(Opcodes.ILOAD, taken.var), new VarInsnNode(Opcodes.ALOAD, 1),
                        kagic("seedTaken", "(" + WORLD_DESC + ")I"), insn(Opcodes.IADD),
                        new VarInsnNode(Opcodes.ISTORE, taken.var)));
            }

            // if (y > 5) place the seed, else fail.
            m = method(node, "injectGemSeed", "injectGemSeed", "(" + WORLD_DESC + POS + ")V");
            for (AbstractInsnNode n : expect("injectGemSeed.floor", m, 1, iload(-1), icst(5), op(Opcodes.IF_ICMPLE))) {
                replace(m, at(n, 1), floor());
            }
        }
    }

    static final class InjectorResultPatch extends ModPatch {
        InjectorResultPatch() {
            super("mod.akrivus.kagic.util.injector.InjectorResult", "KagicInjectorResult");
        }

        @Override
        protected void apply(ClassNode node) {
            MethodNode m = method(node, "create", "create",
                    "(" + WORLD_DESC + POS + "Z)Lmod/akrivus/kagic/util/injector/InjectorResult;");
            for (AbstractInsnNode n : expect("create.depthRatio", m, 1, op(Opcodes.DLOAD), aload(1), getY(),
                    op(Opcodes.I2D), op(Opcodes.DDIV))) {
                m.instructions.insert(at(n, 2), list(new VarInsnNode(Opcodes.ALOAD, 0),
                        kagic("depthY", "(I" + WORLD_DESC + ")I")));
            }
        }
    }

    static final class MeteorRubyTickPatch extends ModPatch {
        MeteorRubyTickPatch() {
            super("mod.akrivus.kagic.init.ModEvents", "KagicMeteorRubyTick");
        }

        @Override
        protected void apply(ClassNode node) {
            MethodNode m = method(node, "onWorldTick", "onWorldTick",
                    "(Lnet/minecraftforge/fml/common/gameevent/TickEvent$WorldTickEvent;)V");
            // ruby.setPosition(x, 256.0, z)
            for (AbstractInsnNode n : expect("onWorldTick.rubyY", m, 1, aload(-1), op(Opcodes.DLOAD), dcst(256.0),
                    op(Opcodes.DLOAD), invoke(Opcodes.INVOKEVIRTUAL, "setPosition", "func_70107_b", "(DDD)V"))) {
                replace(m, at(n, 2), list(new VarInsnNode(Opcodes.ALOAD, ((VarInsnNode) n).var),
                        kagic("meteorY", "(Lnet/minecraft/entity/Entity;)D")));
            }
        }
    }

    static final class MeteorRubyCommandPatch extends ModPatch {
        MeteorRubyCommandPatch() {
            super("mod.akrivus.kagic.command.CommandMeteorRuby", "KagicMeteorRubyCommand");
        }

        @Override
        protected void apply(ClassNode node) {
            MethodNode m = method(node, "execute", "func_184881_a",
                    "(Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;)V");
            String sender = "Lnet/minecraft/command/ICommandSender;";
            P getX = invoke(Opcodes.INVOKEVIRTUAL, "getX", "func_177958_n", "()I");
            // ruby.setPosition(sender.getPosition().getX(), 256.0, ...)
            AbstractInsnNode rubyY = null;
            for (AbstractInsnNode n : expect("execute.rubyY", m, 1, op(Opcodes.I2D), dcst(256.0), aload(2))) {
                rubyY = at(n, 1);
            }
            // the sound at new BlockPos(x, 256, z), and the chat message's y
            AbstractInsnNode soundY = null;
            for (AbstractInsnNode n : expect("execute.soundY", m, 1, getX, icst(256), aload(2))) {
                soundY = at(n, 1);
            }
            AbstractInsnNode messageY = null;
            for (AbstractInsnNode n : expect("execute.messageY", m, 1, op(Opcodes.DUP), icst(1), icst(256),
                    invoke(Opcodes.INVOKESTATIC, "valueOf", "valueOf", "(I)Ljava/lang/Integer;"))) {
                messageY = at(n, 2);
            }
            if (rubyY == null || soundY == null || messageY == null) {
                return;
            }
            replace(m, rubyY, list(new VarInsnNode(Opcodes.ALOAD, 2), kagic("meteorY", "(" + sender + ")D")));
            replace(m, soundY, list(new VarInsnNode(Opcodes.ALOAD, 2), kagic("meteorTop", "(" + sender + ")I")));
            replace(m, messageY, list(new VarInsnNode(Opcodes.ALOAD, 2), kagic("meteorTop", "(" + sender + ")I")));
        }
    }

    static final class OtgMaterialPatch extends ModPatch {
        static final String OTG_HOOKS = "com/canoestudio/retrofuturelushcave/height/compat/OtgHooks";

        OtgMaterialPatch() {
            super("com.pg85.otg.forge.world.ForgeWorld", "OtgMaterial");
        }

        @Override
        protected void apply(ClassNode node) {
            if (Boolean.getBoolean("retrofuturelushcave.height.skipOtgPatch")) {
                // The self-test's control run: OTG as it ships.
                return;
            }
            MethodNode m = method(node, "getMaterial", "getMaterial",
                    "(IIILcom/pg85/otg/util/ChunkCoordinate;)Lcom/pg85/otg/common/LocalMaterialData;");
            // if (y >= 256 || y < 0) return null;   (the method's first instructions)
            for (AbstractInsnNode n : expect("getMaterial.top", m, 1, iload(2), icst(256), op(Opcodes.IF_ICMPGE))) {
                if (n != m.instructions.getFirst() && !(m.instructions.getFirst() instanceof org.objectweb.asm.tree.LabelNode
                        || m.instructions.getFirst() instanceof org.objectweb.asm.tree.LineNumberNode)) {
                    // Not at the start: leave the class alone rather than guess its frames.
                    continue;
                }
                org.objectweb.asm.tree.LabelNode below = new org.objectweb.asm.tree.LabelNode();
                m.instructions.insert(list(
                        new VarInsnNode(Opcodes.ILOAD, 2),
                        new org.objectweb.asm.tree.IntInsnNode(Opcodes.SIPUSH, 256),
                        new org.objectweb.asm.tree.JumpInsnNode(Opcodes.IF_ICMPLT, below),
                        new VarInsnNode(Opcodes.ALOAD, 0),
                        new FieldInsnNode(Opcodes.GETFIELD, "com/pg85/otg/forge/world/ForgeWorld", "world",
                                "Lnet/minecraft/world/World;"),
                        new VarInsnNode(Opcodes.ILOAD, 1),
                        new VarInsnNode(Opcodes.ILOAD, 2),
                        new VarInsnNode(Opcodes.ILOAD, 3),
                        new MethodInsnNode(Opcodes.INVOKESTATIC, OTG_HOOKS, "above",
                                "(Lnet/minecraft/world/World;III)Ljava/lang/Object;", false),
                        // Null only if OTG's material class could not be reached: OTG's own answer above 255.
                        new TypeInsnNode(Opcodes.CHECKCAST, "com/pg85/otg/common/LocalMaterialData"),
                        new org.objectweb.asm.tree.InsnNode(Opcodes.ARETURN),
                        below,
                        new org.objectweb.asm.tree.FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            }
        }
    }

    static final class StructureGuardPatch extends ModPatch {
        StructureGuardPatch() {
            super("net.minecraft.world.gen.structure.MapGenStructure", "StructureGuard");
        }

        @Override
        protected void apply(ClassNode node) {
            MethodNode m = method(node, "recursiveGenerate", "func_180701_a",
                    "(" + WORLD_DESC + "IIIILnet/minecraft/world/chunk/ChunkPrimer;)V");
            for (AbstractInsnNode n : expect("recursiveGenerate.start", m, 1, invoke(Opcodes.INVOKEVIRTUAL,
                    "getStructureStart", "func_75049_b", "(II)Lnet/minecraft/world/gen/structure/StructureStart;"))) {
                // Only this is loaded: a parameter past vanilla's last use of it can be TOP in ProGuard's frames.
                m.instructions.insert(n, list(new VarInsnNode(Opcodes.ALOAD, 0),
                        new MethodInsnNode(Opcodes.INVOKESTATIC, "com/canoestudio/retrofuturelushcave/upgrade/StructureGuard",
                                "filter", "(Lnet/minecraft/world/gen/structure/StructureStart;"
                                        + "Lnet/minecraft/world/gen/structure/MapGenStructure;)"
                                        + "Lnet/minecraft/world/gen/structure/StructureStart;", false)));
            }
        }
    }

    static final String GC_HOOKS = "micdoodle8/mods/galacticraft/core/TransformerHooks";

    static final class GalacticraftGeneratePatch extends ModPatch {
        GalacticraftGeneratePatch() {
            super("micdoodle8.mods.galacticraft.core.TransformerHooks", "GalacticraftOtherModGenerate");
        }

        @Override
        protected void apply(ClassNode node) {
            MethodNode m = method(node, "otherModGenerate", "otherModGenerate", ChunkPatch.GENERATE_WORLD_DESC);
            for (AbstractInsnNode n : expect("otherModGenerate.generateWorld", m, 1,
                    p -> p.getOpcode() == Opcodes.INVOKESTATIC && ChunkPatch.GAME_REGISTRY.equals(((MethodInsnNode) p).owner)
                            && "generateWorld".equals(((MethodInsnNode) p).name)
                            && ChunkPatch.GENERATE_WORLD_DESC.equals(((MethodInsnNode) p).desc))) {
                ((MethodInsnNode) n).owner = WorldPatch.ORE_HEIGHTS;
            }
        }
    }

    static class ParasitesSpawnerPatch extends ModPatch {
        ParasitesSpawnerPatch() {
            this("com.dhanantry.scapeandrunparasites.world.SRPWorldEntitySpawner", "ParasitesSpawner");
        }

        ParasitesSpawnerPatch(String target, String label) {
            super(target, label);
        }

        @Override
        protected void apply(ClassNode node) {
            if (Asm.method(node, "findGroundSpawnPos", "findGroundSpawnPos", "(" + WORLD_DESC + POS + ")" + POS) != null) {
                applyFloors(node);
                return;
            }
            MethodNode m = method(node, "getRandomChunkPosition", "getRandomChunkPosition",
                    "(" + WORLD_DESC + "II)" + POS);
            // int l = world.rand.nextInt(Math.max(1, k > 0 ? k : chunk.getTopFilledSegment() + 16 - 1));
            for (AbstractInsnNode n : expect("getRandomChunkPosition.y", m, 1,
                    invoke(Opcodes.INVOKEVIRTUAL, "nextInt", "nextInt", "(I)I"), istore(-1))) {
                replace(m, n, list(new VarInsnNode(Opcodes.ALOAD, 0),
                        new MethodInsnNode(Opcodes.INVOKESTATIC, PARASITES_HOOKS, "spawnY",
                                "(Ljava/util/Random;I" + WORLD_DESC + ")I", false)));
            }
        }

        private void applyFloors(ClassNode node) {
            MethodNode draw = method(node, "getRandomChunkPosition", "getRandomChunkPosition",
                    "(" + WORLD_DESC + "II)" + POS);
            // int minY = 1; int maxY = Math.max(minY + 1, world.getActualHeight() - 2);
            for (AbstractInsnNode n : expect("getRandomChunkPosition.floor", draw, 1, icst(1), istore(-1), iload(-1),
                    icst(1), op(Opcodes.IADD), aload(0),
                    invoke(Opcodes.INVOKEVIRTUAL, "getActualHeight", "func_72940_L", "()I"))) {
                floor(draw, n);
            }
            MethodNode ground = method(node, "findGroundSpawnPos", "findGroundSpawnPos",
                    "(" + WORLD_DESC + POS + ")" + POS);
            // int lo = Math.max(1, pos.getY() - 12);
            for (AbstractInsnNode n : expect("findGroundSpawnPos.floor", ground, 1, icst(1), aload(1), getY(),
                    icst(12), op(Opcodes.ISUB))) {
                floor(ground, n);
            }
            MethodNode water = method(node, "findWaterSpawnPos", "findWaterSpawnPos",
                    "(" + WORLD_DESC + POS + ")" + POS);
            // int hi = Math.max(1, top.getY() + 2); ... for (int y = 1; y <= hi; y++)
            for (AbstractInsnNode n : expect("findWaterSpawnPos.top", water, 1, icst(1), aload(-1), getY(), icst(2),
                    op(Opcodes.IADD))) {
                floor(water, n);
            }
            for (AbstractInsnNode n : expect("findWaterSpawnPos.loop", water, 1, icst(1), istore(-1), iload(-1),
                    iload(-1), op(Opcodes.IF_ICMPGT))) {
                floor(water, n);
            }
        }

        private static void floor(MethodNode m, AbstractInsnNode constant) {
            m.instructions.insert(constant, list(new VarInsnNode(Opcodes.ALOAD, 0),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, PARASITES_HOOKS, "floor", "(I" + WORLD_DESC + ")I", false)));
        }
    }

    static final class ParasitesSpawner110Patch extends ParasitesSpawnerPatch {
        ParasitesSpawner110Patch() {
            super("com.dhanantry.scapeandrunparasites.world.SRPWorldParasiteSpawner", "ParasitesSpawner110");
        }
    }

    static final String MOWZIE_HOOKS = "com/canoestudio/retrofuturelushcave/height/compat/MowzieHooks";

    static final class MowzieGenHeightPatch extends ModPatch {
        MowzieGenHeightPatch() {
            super("com.bobmowzie.mowziesmobs.server.world.MowzieWorldGenerator", "MowzieGenHeight");
        }

        @Override
        protected void apply(ClassNode node) {
            String desc = "(" + WORLD_DESC + POS + "II)I";
            MethodNode m = method(node, "findGenHeight", "findGenHeight", desc);
            if (!site("findGenHeight", m != null && (m.access & Opcodes.ACC_STATIC) != 0)) {
                return;
            }
            site("findGenHeight.head", AlfheimPatches.headRedirect(m, list(
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ILOAD, 2),
                    new VarInsnNode(Opcodes.ILOAD, 3),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, MOWZIE_HOOKS, "findGenHeight", desc, false),
                    new org.objectweb.asm.tree.InsnNode(Opcodes.IRETURN))));
        }
    }
}
