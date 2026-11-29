/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.IntInsnNode
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.LdcInsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TypeInsnNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

final class FFDNuclearHeightTransformer {
    private static final String HEIGHT = "xy177/farmersfuturedelight/core/FFDHeightHooks";
    private static final String HOOKS = "xy177/farmersfuturedelight/core/FFDNuclearHeightHooks";
    private static final String WORLD = "Lnet/minecraft/world/World;";
    private static final String CHUNK = "Lnet/minecraft/world/chunk/Chunk;";
    private static final String RADIATION = "com/hbm/handler/RadiationSystemNT";
    private static final String STORAGE = "com/hbm/handler/RadiationSystemNT$ChunkRadiationStorage";

    private FFDNuclearHeightTransformer() {
    }

    static boolean supports(String name) {
        return "ic2.core.ExplosionIC2".equals(name) || "com.hbm.lib.Library".equals(name) || "com.hbm.explosion.ExplosionNukeRayBatched".equals(name) || RADIATION.replace('/', '.').equals(name) || STORAGE.replace('/', '.').equals(name);
    }

    static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        switch (node.name) {
            case "com/hbm/lib/Library": {
                FFDNuclearHeightTransformer.hbmBlockTrace(node);
                break;
            }
            case "ic2/core/ExplosionIC2": {
                FFDNuclearHeightTransformer.ic2(node);
                break;
            }
            case "com/hbm/explosion/ExplosionNukeRayBatched": {
                FFDNuclearHeightTransformer.hbmExplosion(node);
                break;
            }
            case "com/hbm/handler/RadiationSystemNT": {
                FFDNuclearHeightTransformer.radiation(node);
                break;
            }
            case "com/hbm/handler/RadiationSystemNT$ChunkRadiationStorage": {
                FFDNuclearHeightTransformer.radiationStorage(node);
                break;
            }
            default: {
                throw new IllegalStateException("Unexpected nuclear height target " + node.name);
            }
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        LogManager.getLogger((String)"FFD Height Core").info("Patched nuclear height compatibility for {}", (Object)node.name);
        return writer.toByteArray();
    }

    private static void hbmBlockTrace(ClassNode node) {
        int methods = 0;
        int bounds = 0;
        int storage = 0;
        for (MethodNode method : node.methods) {
            if (!"rayTraceBlocksInternal".equals(method.name) || !"(Lnet/minecraft/world/World;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;ZZZI)Lnet/minecraft/util/math/RayTraceResult;".equals(method.desc)) continue;
            FFDNuclearHeightTransformer.require((method.access & 8) != 0, "HBM block trace static method");
            ++methods;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (FFDNuclearHeightTransformer.constant(instruction, -256)) {
                    AbstractInsnNode value = FFDNuclearHeightTransformer.previous(instruction);
                    AbstractInsnNode mask = FFDNuclearHeightTransformer.next(instruction);
                    AbstractInsnNode branch = FFDNuclearHeightTransformer.next(mask);
                    FFDNuclearHeightTransformer.require(value instanceof VarInsnNode && value.getOpcode() == 21 && mask != null && mask.getOpcode() == 126 && branch != null && (branch.getOpcode() == 153 || branch.getOpcode() == 154), "HBM block trace height mask");
                    method.instructions.remove(instruction);
                    InsnList height = FFDNuclearHeightTransformer.load(0);
                    height.add((AbstractInsnNode)FFDNuclearHeightTransformer.call(HOOKS, "hbmTraceOutsideHeight", "(ILnet/minecraft/world/World;)Z"));
                    FFDNuclearHeightTransformer.replace(method, mask, height);
                    ++bounds;
                    continue;
                }
                if (instruction.getOpcode() != 50) continue;
                AbstractInsnNode index = FFDNuclearHeightTransformer.previous(instruction);
                AbstractInsnNode array = FFDNuclearHeightTransformer.previous(index);
                if (!(index instanceof VarInsnNode) || index.getOpcode() != 21 || !(array instanceof VarInsnNode) || array.getOpcode() != 25) continue;
                InsnList section = FFDNuclearHeightTransformer.load(0);
                section.add((AbstractInsnNode)FFDNuclearHeightTransformer.call(HOOKS, "hbmTraceStorage", "([Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;ILnet/minecraft/world/World;)Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;"));
                FFDNuclearHeightTransformer.replace(method, instruction, section);
                ++storage;
            }
        }
        FFDNuclearHeightTransformer.require(methods == 1 && bounds == 2 && storage == 2, "HBM block trace height patterns " + methods + "/" + bounds + "/" + storage);
    }

    private static void ic2(ClassNode node) {
        Supplier<InsnList> world = () -> FFDNuclearHeightTransformer.fieldWorld(node.name, "worldObj");
        int constructorHeight = 0;
        int allocation = 0;
        int indices = 0;
        int loop = 0;
        int lower = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction instanceof MethodInsnNode) {
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if ("<init>".equals(method.name) && "ic2/core/IC2".equals(call.owner) && "getWorldHeight".equals(call.name) && "(Lnet/minecraft/world/World;)I".equals(call.desc)) {
                        InsnList extra = new InsnList();
                        extra.add((AbstractInsnNode)new VarInsnNode(25, 1));
                        extra.add((AbstractInsnNode)FFDNuclearHeightTransformer.call(HOOKS, "ic2ExplosionHeight", "(ILnet/minecraft/world/World;)I"));
                        method.instructions.insert((AbstractInsnNode)call, extra);
                        ++constructorHeight;
                    }
                }
                if (instruction instanceof FieldInsnNode) {
                    InsnList extra;
                    FieldInsnNode field = (FieldInsnNode)instruction;
                    AbstractInsnNode next = FFDNuclearHeightTransformer.next((AbstractInsnNode)field);
                    if (field.getOpcode() == 180 && node.name.equals(field.owner) && "mapHeight".equals(field.name) && next instanceof TypeInsnNode && next.getOpcode() == 189 && "[J".equals(((TypeInsnNode)next).desc)) {
                        extra = FFDNuclearHeightTransformer.bound(world, "minY");
                        extra.add((AbstractInsnNode)new InsnNode(100));
                        method.instructions.insert((AbstractInsnNode)field, extra);
                        ++allocation;
                    }
                    if (field.getOpcode() != 180 || !node.name.equals(field.owner) || !"destroyedBlockPositions".equals(field.name)) continue;
                    if (next.getOpcode() == 190) {
                        AbstractInsnNode variable = FFDNuclearHeightTransformer.previous(FFDNuclearHeightTransformer.previous((AbstractInsnNode)field));
                        FFDNuclearHeightTransformer.require(variable instanceof VarInsnNode && variable.getOpcode() == 21, "IC2 destruction loop");
                        int index = ((VarInsnNode)variable).var;
                        AbstractInsnNode store = FFDNuclearHeightTransformer.previous(variable);
                        while (!(store == null || store instanceof VarInsnNode && store.getOpcode() == 54 && ((VarInsnNode)store).var == index)) {
                            store = FFDNuclearHeightTransformer.previous(store);
                        }
                        FFDNuclearHeightTransformer.require(store != null && FFDNuclearHeightTransformer.constant(FFDNuclearHeightTransformer.previous(store), 0), "IC2 destruction loop origin");
                        FFDNuclearHeightTransformer.replace(method, FFDNuclearHeightTransformer.previous(store), FFDNuclearHeightTransformer.bound(world, "minY"));
                        InsnList extra2 = FFDNuclearHeightTransformer.bound(world, "minY");
                        extra2.add((AbstractInsnNode)new InsnNode(96));
                        method.instructions.insert(next, extra2);
                        ++loop;
                    } else if (next instanceof VarInsnNode && next.getOpcode() == 21) {
                        extra = FFDNuclearHeightTransformer.bound(world, "minY");
                        extra.add((AbstractInsnNode)new InsnNode(100));
                        method.instructions.insert(next, extra);
                        ++indices;
                    }
                }
                if (!"shootRay".equals(method.name) || instruction.getOpcode() != 155) continue;
                AbstractInsnNode after = FFDNuclearHeightTransformer.next(instruction);
                AbstractInsnNode height = FFDNuclearHeightTransformer.next(FFDNuclearHeightTransformer.next(after));
                if (!(after instanceof VarInsnNode) || !(height instanceof FieldInsnNode) || !"mapHeight".equals(((FieldInsnNode)height).name)) continue;
                method.instructions.insertBefore(instruction, FFDNuclearHeightTransformer.bound(world, "minY"));
                ((JumpInsnNode)instruction).setOpcode(161);
                ++lower;
            }
        }
        FFDNuclearHeightTransformer.require(constructorHeight == 1 && allocation == 1 && indices == 3 && loop == 1 && lower == 1, "IC2 explosion height patterns " + constructorHeight + "/" + allocation + "/" + indices + "/" + loop + "/" + lower);
    }

    private static void hbmExplosion(ClassNode node) {
        Supplier<InsnList> world = () -> FFDNuclearHeightTransformer.fieldWorld(node.name, "world");
        int bounds = 0;
        int encode = 0;
        int decode = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if ("collectTip".equals(method.name) || "cacheChunksTick".equals(method.name)) {
                    if (instruction.getOpcode() == 155 && FFDNuclearHeightTransformer.previous(instruction) instanceof VarInsnNode && FFDNuclearHeightTransformer.previous(instruction).getOpcode() == 21 && FFDNuclearHeightTransformer.constant(FFDNuclearHeightTransformer.next(FFDNuclearHeightTransformer.next(instruction)), 255)) {
                        method.instructions.insertBefore(instruction, FFDNuclearHeightTransformer.bound(world, "minY"));
                        ((JumpInsnNode)instruction).setOpcode(161);
                        ++bounds;
                        continue;
                    }
                    if (!FFDNuclearHeightTransformer.constant(instruction, 255) || FFDNuclearHeightTransformer.next(instruction).getOpcode() != 164) continue;
                    FFDNuclearHeightTransformer.replace(method, instruction, FFDNuclearHeightTransformer.bound(world, "maxYInclusive"));
                    ++bounds;
                    continue;
                }
                if ("addPos".equals(method.name) && FFDNuclearHeightTransformer.constant(instruction, 255)) {
                    AbstractInsnNode height = FFDNuclearHeightTransformer.next(instruction);
                    AbstractInsnNode subtract = FFDNuclearHeightTransformer.next(height);
                    FFDNuclearHeightTransformer.require(height instanceof VarInsnNode && ((VarInsnNode)height).var == 2 && subtract.getOpcode() == 100, "HBM explosion Y encoding");
                    method.instructions.remove(instruction);
                    method.instructions.set(subtract, (AbstractInsnNode)FFDNuclearHeightTransformer.call(HOOKS, "explosionYIndex", "(I)I"));
                    ++encode;
                    continue;
                }
                if (!"processChunkBlocks".equals(method.name) || !FFDNuclearHeightTransformer.constant(instruction, 255)) continue;
                AbstractInsnNode subtract = FFDNuclearHeightTransformer.next(instruction);
                while (subtract != null && subtract.getOpcode() != 100) {
                    subtract = FFDNuclearHeightTransformer.next(subtract);
                }
                FFDNuclearHeightTransformer.require(subtract != null && FFDNuclearHeightTransformer.previous(subtract).getOpcode() == 122, "HBM explosion Y decoding");
                method.instructions.remove(instruction);
                method.instructions.set(subtract, (AbstractInsnNode)FFDNuclearHeightTransformer.call(HOOKS, "explosionYFromIndex", "(I)I"));
                ++decode;
            }
        }
        FFDNuclearHeightTransformer.require(bounds == 2 && encode == 1 && decode == 1, "HBM explosion height patterns " + bounds + "/" + encode + "/" + decode);
    }

    private static void radiation(ClassNode node) {
        int bounds = 0;
        int storage = 0;
        for (MethodNode method : node.methods) {
            Supplier<Object> world = "incrementRad".equals(method.name) || "decrementRad".equals(method.name) || "isSubChunkLoaded".equals(method.name) ? () -> FFDNuclearHeightTransformer.load(0) : ("buildPocket".equals(method.name) ? () -> FFDNuclearHeightTransformer.load(1) : ("updateRadiation".equals(method.name) ? FFDNuclearHeightTransformer.radiationWorld(method) : null));
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (world != null && FFDNuclearHeightTransformer.isGetY(FFDNuclearHeightTransformer.previous(instruction))) {
                    if (instruction.getOpcode() == 155 || instruction.getOpcode() == 156) {
                        method.instructions.insertBefore(instruction, FFDNuclearHeightTransformer.bound(world, "minY"));
                        ((JumpInsnNode)instruction).setOpcode(instruction.getOpcode() == 155 ? 161 : 162);
                        ++bounds;
                    } else if (FFDNuclearHeightTransformer.constant(instruction, 255)) {
                        FFDNuclearHeightTransformer.replace(method, instruction, FFDNuclearHeightTransformer.bound(world, "maxYInclusive"));
                        ++bounds;
                    }
                }
                if (!"rebuildChunkPockets".equals(method.name) || !(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode access = (MethodInsnNode)instruction;
                if (!"net/minecraft/world/chunk/Chunk".equals(access.owner) || !"func_76587_i".equals(access.name) && !"getBlockStorageArray".equals(access.name)) continue;
                AbstractInsnNode index = FFDNuclearHeightTransformer.next((AbstractInsnNode)access);
                AbstractInsnNode read = FFDNuclearHeightTransformer.next(index);
                FFDNuclearHeightTransformer.require(index instanceof VarInsnNode && ((VarInsnNode)index).var == 1 && read.getOpcode() == 50, "HBM radiation chunk storage");
                method.instructions.remove((AbstractInsnNode)access);
                method.instructions.set(read, (AbstractInsnNode)FFDNuclearHeightTransformer.call(HEIGHT, "getStorageForSectionY", "(Lnet/minecraft/world/chunk/Chunk;I)Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;"));
                ++storage;
            }
        }
        FFDNuclearHeightTransformer.require(bounds == 10 && storage == 1, "HBM radiation height patterns " + bounds + "/" + storage);
    }

    private static void radiationStorage(ClassNode node) {
        int allocation = 0;
        int indices = 0;
        int guard = 0;
        int marker = 0;
        int buffer = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if ("<init>".equals(method.name) && FFDNuclearHeightTransformer.constant(instruction, 16) && FFDNuclearHeightTransformer.next(instruction).getOpcode() == 189) {
                    InsnList size = FFDNuclearHeightTransformer.load(2);
                    size.add((AbstractInsnNode)FFDNuclearHeightTransformer.call(HOOKS, "radiationSectionCount", "(Lnet/minecraft/world/chunk/Chunk;)I"));
                    FFDNuclearHeightTransformer.replace(method, instruction, size);
                    ++allocation;
                }
                if (("getForYLevel".equals(method.name) || "setForYLevel".equals(method.name)) && instruction.getOpcode() == 122 && FFDNuclearHeightTransformer.constant(FFDNuclearHeightTransformer.previous(instruction), 4)) {
                    AbstractInsnNode value = FFDNuclearHeightTransformer.previous(FFDNuclearHeightTransformer.previous(instruction));
                    FFDNuclearHeightTransformer.require(value instanceof VarInsnNode && ((VarInsnNode)value).var == 1, "HBM radiation Y index");
                    method.instructions.remove(FFDNuclearHeightTransformer.previous(instruction));
                    InsnList index = FFDNuclearHeightTransformer.load(0);
                    index.add((AbstractInsnNode)new FieldInsnNode(180, node.name, "chunk", CHUNK));
                    index.add((AbstractInsnNode)FFDNuclearHeightTransformer.call(HOOKS, "radiationIndex", "(ILnet/minecraft/world/chunk/Chunk;)I"));
                    FFDNuclearHeightTransformer.replace(method, instruction, index);
                    ++indices;
                }
                if ("getForYLevel".equals(method.name) && (instruction.getOpcode() == 163 || instruction.getOpcode() == 164) && FFDNuclearHeightTransformer.previous(instruction).getOpcode() == 190) {
                    ((JumpInsnNode)instruction).setOpcode(instruction.getOpcode() == 163 ? 162 : 161);
                    ++guard;
                }
                if ("readFromNBT".equals(method.name) && marker == 0 && instruction instanceof MethodInsnNode) {
                    MethodInsnNode read = (MethodInsnNode)instruction;
                    if ("java/nio/ByteBuffer".equals(read.owner) && "get".equals(read.name) && "()B".equals(read.desc)) {
                        method.instructions.set((AbstractInsnNode)read, (AbstractInsnNode)FFDNuclearHeightTransformer.call(HOOKS, "readRadiationSectionMarker", "(Ljava/nio/ByteBuffer;)B"));
                        ++marker;
                    }
                }
                if (!"<clinit>".equals(method.name) || !FFDNuclearHeightTransformer.constant(instruction, 524288)) continue;
                method.instructions.set(instruction, (AbstractInsnNode)new LdcInsnNode((Object)786432));
                ++buffer;
            }
        }
        FFDNuclearHeightTransformer.require(allocation == 1 && indices == 6 && guard == 1 && marker == 1 && buffer == 1, "HBM radiation storage patterns " + allocation + "/" + indices + "/" + guard + "/" + marker + "/" + buffer);
    }

    private static InsnList fieldWorld(String owner, String field) {
        InsnList instructions = FFDNuclearHeightTransformer.load(0);
        instructions.add((AbstractInsnNode)new FieldInsnNode(180, owner, field, WORLD));
        return instructions;
    }

    private static Supplier<InsnList> radiationWorld(MethodNode method) {
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof FieldInsnNode)) continue;
            FieldInsnNode field = (FieldInsnNode)instruction;
            AbstractInsnNode source = FFDNuclearHeightTransformer.previous((AbstractInsnNode)field);
            if (field.getOpcode() != 180 || !"com/hbm/handler/RadiationSystemNT$WorldRadiationData".equals(field.owner) || !"world".equals(field.name) || !WORLD.equals(field.desc) || !(source instanceof VarInsnNode) || source.getOpcode() != 25) continue;
            int variable = ((VarInsnNode)source).var;
            return () -> {
                InsnList instructions = FFDNuclearHeightTransformer.load(variable);
                instructions.add((AbstractInsnNode)new FieldInsnNode(180, field.owner, field.name, field.desc));
                return instructions;
            };
        }
        throw new IllegalStateException("HBM active radiation world");
    }

    private static InsnList load(int variable) {
        InsnList instructions = new InsnList();
        instructions.add((AbstractInsnNode)new VarInsnNode(25, variable));
        return instructions;
    }

    private static InsnList bound(Supplier<InsnList> world, String method) {
        InsnList instructions = world.get();
        instructions.add((AbstractInsnNode)FFDNuclearHeightTransformer.call(HEIGHT, method, "(Lnet/minecraft/world/World;)I"));
        return instructions;
    }

    private static MethodInsnNode call(String owner, String method, String descriptor) {
        return new MethodInsnNode(184, owner, method, descriptor, false);
    }

    private static void replace(MethodNode method, AbstractInsnNode old, InsnList instructions) {
        method.instructions.insertBefore(old, instructions);
        method.instructions.remove(old);
    }

    private static AbstractInsnNode next(AbstractInsnNode instruction) {
        while ((instruction = instruction.getNext()) != null && instruction.getOpcode() < 0) {
        }
        return instruction;
    }

    private static AbstractInsnNode previous(AbstractInsnNode instruction) {
        if (instruction == null) {
            return null;
        }
        while ((instruction = instruction.getPrevious()) != null && instruction.getOpcode() < 0) {
        }
        return instruction;
    }

    private static boolean isGetY(AbstractInsnNode instruction) {
        if (!(instruction instanceof MethodInsnNode)) {
            return false;
        }
        MethodInsnNode call = (MethodInsnNode)instruction;
        return "()I".equals(call.desc) && ("func_177956_o".equals(call.name) || "getY".equals(call.name));
    }

    private static boolean constant(AbstractInsnNode instruction, int value) {
        if (instruction == null) {
            return false;
        }
        if (instruction instanceof IntInsnNode) {
            return ((IntInsnNode)instruction).operand == value;
        }
        if (instruction instanceof LdcInsnNode) {
            return Integer.valueOf(value).equals(((LdcInsnNode)instruction).cst);
        }
        return value >= -1 && value <= 5 && instruction.getOpcode() == 3 + value;
    }

    private static void require(boolean condition, String description) {
        if (!condition) {
            throw new IllegalStateException(description);
        }
    }
}

