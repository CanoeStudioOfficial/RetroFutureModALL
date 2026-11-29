package com.canoestudio.retrofuturecore.core;

import java.util.ArrayList;

import net.minecraft.launchwrapper.IClassTransformer;
import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class RFCTrailsRulesTransformer
        implements IClassTransformer {
    private static final String CART =
            "net/minecraft/entity/item/EntityMinecart";
    private static final String CONTAINER =
            "net/minecraft/inventory/ContainerEnchantment";
    private static final String TABLE =
            "net/minecraft/block/BlockEnchantmentTable";
    private static final String WORLD = "Lnet/minecraft/world/World;";
    private static final String POS =
            "Lnet/minecraft/util/math/BlockPos;";
    private static final String ITEM = "Lnet/minecraft/item/Item;";
    private static final String POWER =
            "(Lnet/minecraft/world/World;"
                    + "Lnet/minecraft/util/math/BlockPos;)F";
    private static final String DISPLAY =
            "(Lnet/minecraft/block/state/IBlockState;"
                    + "Lnet/minecraft/world/World;"
                    + "Lnet/minecraft/util/math/BlockPos;"
                    + "Ljava/util/Random;)V";
    private static final String HOOK =
            "com/canoestudio/retrofuturecore/core/RFCTrailsRules";

    @Override
    public byte[] transform(String name, String transformedName,
                            byte[] bytes) {
        String target =
                transformedName == null ? name : transformedName;
        if (bytes == null || !handles(target)) {
            return bytes;
        }
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        for (MethodNode method : node.methods) {
            boolean container = CONTAINER.equals(node.name);
            boolean table = TABLE.equals(node.name);
            if (container
                    ? !matches(method, "onCraftMatrixChanged",
                    "func_75130_a",
                    "(Lnet/minecraft/inventory/IInventory;)V")
                    : table
                    ? !matches(method, "randomDisplayTick",
                    "func_180655_c", DISPLAY)
                    : !matches(method, "killMinecart",
                    "func_94095_a",
                    "(Lnet/minecraft/util/DamageSource;)V")) {
                continue;
            }
            if (alreadyPatched(method)) {
                return bytes;
            }
            boolean changed = container ? patchEnchanting(method)
                    : table ? patchParticles(node, method)
                    : patchMinecart(node, method);
            if (!changed) {
                LogManager.getLogger("RetroFuture").warn(
                        "Cannot apply modern trails rule to {}.{}",
                        node.name, method.name);
                return bytes;
            }
            ClassWriter writer = new ClassWriter(1);
            node.accept(writer);
            return writer.toByteArray();
        }
        return bytes;
    }

    private static boolean handles(String name) {
        if (name == null) {
            return false;
        }
        switch (name) {
            case CART:
            case "net.minecraft.entity.item.EntityMinecartChest":
            case "net.minecraft.entity.item.EntityMinecartFurnace":
            case "net.minecraft.entity.item.EntityMinecartHopper":
            case "net.minecraft.entity.item.EntityMinecartTNT":
            case CONTAINER:
            case TABLE:
                return true;
            default:
                return false;
        }
    }

    private static boolean alreadyPatched(MethodNode method) {
        for (AbstractInsnNode instruction
                : method.instructions.toArray()) {
            if (instruction instanceof MethodInsnNode
                    && HOOK.equals(((MethodInsnNode) instruction).owner)) {
                return true;
            }
        }
        return false;
    }

    private static boolean patchMinecart(ClassNode node,
                                         MethodNode method) {
        for (AbstractInsnNode instruction
                : method.instructions.toArray()) {
            if (CART.equals(node.name)) {
                if (!(instruction instanceof FieldInsnNode)
                        || instruction.getOpcode() != 178) {
                    continue;
                }
                FieldInsnNode field = (FieldInsnNode) instruction;
                if (!"net/minecraft/init/Items".equals(field.owner)
                        || !ITEM.equals(field.desc)
                        || !"MINECART".equals(field.name)
                        && !"field_151143_au".equals(field.name)) {
                    continue;
                }
                InsnList hook = new InsnList();
                hook.add(new VarInsnNode(25, 0));
                hook.add(call("minecartDrop",
                        "(Lnet/minecraft/item/Item;"
                                + "Lnet/minecraft/entity/item/"
                                + "EntityMinecart;)"
                                + "Lnet/minecraft/item/Item;"));
                method.instructions.insert(field, hook);
                return true;
            }
            if (!(instruction instanceof MethodInsnNode)
                    || instruction.getOpcode() != 182) {
                continue;
            }
            MethodInsnNode drop = (MethodInsnNode) instruction;
            if (!matches(drop, "entityDropItem", "func_70099_a",
                    "(Lnet/minecraft/item/ItemStack;F)"
                            + "Lnet/minecraft/entity/item/EntityItem;")
                    && !matches(drop, "dropItemWithOffset",
                    "func_145778_a",
                    "(Lnet/minecraft/item/Item;IF)"
                            + "Lnet/minecraft/entity/item/EntityItem;")
                    || nextCode(drop) == null
                    || nextCode(drop).getOpcode() != 87) {
                continue;
            }
            method.instructions.set(drop, call("dropMinecartBlock",
                    "(Lnet/minecraft/entity/item/EntityMinecart;"
                            + drop.desc.substring(1)));
            return true;
        }
        return false;
    }

    private static boolean patchEnchanting(MethodNode method) {
        ArrayList<MethodInsnNode> powers = new ArrayList<>();
        ArrayList<AbstractInsnNode> gates = new ArrayList<>();
        FieldInsnNode table = null;
        JumpInsnNode reject = null;
        int[] gate = {25, 180, 25, 180, 21, 3, 21, 182, 182};
        for (AbstractInsnNode instruction
                : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) {
                continue;
            }
            MethodInsnNode invoke = (MethodInsnNode) instruction;
            if (isPower(invoke)) {
                powers.add(invoke);
                continue;
            }
            if (!isAir(invoke)) {
                continue;
            }
            AbstractInsnNode jump = nextCode(instruction);
            if (!(jump instanceof JumpInsnNode)
                    || jump.getOpcode() != 153
                    || reject != null
                    && reject.label != ((JumpInsnNode) jump).label) {
                return false;
            }
            reject = (JumpInsnNode) jump;
            AbstractInsnNode[] parts =
                    new AbstractInsnNode[gate.length];
            AbstractInsnNode cursor = instruction;
            for (int index = gate.length - 1; index >= 0; index--) {
                int expected = index == 5 && table != null
                        ? 4 : gate[index];
                if (cursor == null || cursor.getOpcode() != expected) {
                    return false;
                }
                parts[index] = cursor;
                cursor = previousCode(cursor);
            }
            FieldInsnNode pos = (FieldInsnNode) parts[3];
            if (!(((VarInsnNode) parts[0]).var == 0
                    && ((VarInsnNode) parts[2]).var == 0
                    && WORLD.equals(((FieldInsnNode) parts[1]).desc)
                    && POS.equals(pos.desc)
                    && (table == null
                    || table.owner.equals(pos.owner)
                    && table.name.equals(pos.name))
                    && matches((MethodInsnNode) parts[7], "add",
                    "func_177982_a",
                    "(III)Lnet/minecraft/util/math/BlockPos;"))) {
                return false;
            }
            table = pos;
            for (AbstractInsnNode part : parts) {
                gates.add(part);
            }
            gates.add(jump);
        }
        if (table == null
                || gates.size() != 2 * (gate.length + 1)
                || powers.size() != 6) {
            return false;
        }
        for (AbstractInsnNode gatePart : gates) {
            method.instructions.remove(gatePart);
        }
        for (MethodInsnNode invoke : powers) {
            InsnList position = new InsnList();
            position.add(new VarInsnNode(25, 0));
            position.add(new FieldInsnNode(180, table.owner,
                    table.name, POS));
            method.instructions.insertBefore(invoke, position);
            method.instructions.set(invoke, call("getEnchantPower",
                    "(Lnet/minecraft/world/World;"
                            + "Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/util/math/BlockPos;)F"));
        }
        return true;
    }

    private static boolean patchParticles(ClassNode node,
                                          MethodNode method) {
        MethodInsnNode inherited = null;
        int checks = 0;
        for (AbstractInsnNode instruction
                : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) {
                continue;
            }
            MethodInsnNode invoke = (MethodInsnNode) instruction;
            if (invoke.getOpcode() == 183
                    && node.superName.equals(invoke.owner)
                    && matches(invoke, "randomDisplayTick",
                    "func_180655_c", DISPLAY)) {
                inherited = invoke;
            }
            if (isPower(invoke)) {
                checks++;
            }
        }
        if (inherited == null || checks != 1
                || !method.tryCatchBlocks.isEmpty()) {
            return false;
        }
        while (inherited.getNext() != null) {
            method.instructions.remove(inherited.getNext());
        }
        method.localVariables = null;
        for (int local = 2; local <= 4; local++) {
            method.instructions.add(new VarInsnNode(25, local));
        }
        method.instructions.add(call("enchantingParticles",
                "(Lnet/minecraft/world/World;"
                        + "Lnet/minecraft/util/math/BlockPos;"
                        + "Ljava/util/Random;)V"));
        method.instructions.add(new InsnNode(177));
        return true;
    }

    private static boolean isAir(MethodInsnNode invoke) {
        return "net/minecraft/world/World".equals(invoke.owner)
                && matches(invoke, "isAirBlock", "func_175623_d",
                "(Lnet/minecraft/util/math/BlockPos;)Z");
    }

    private static boolean isPower(MethodInsnNode invoke) {
        return "net/minecraftforge/common/ForgeHooks".equals(invoke.owner)
                && matches(invoke, "getEnchantPower",
                "getEnchantPower", POWER);
    }

    private static AbstractInsnNode previousCode(
            AbstractInsnNode instruction) {
        while ((instruction = instruction.getPrevious()) != null
                && instruction.getOpcode() < 0) {
        }
        return instruction;
    }

    private static AbstractInsnNode nextCode(
            AbstractInsnNode instruction) {
        while ((instruction = instruction.getNext()) != null
                && instruction.getOpcode() < 0) {
        }
        return instruction;
    }

    private static boolean matches(MethodNode method, String mcp,
                                   String srg, String desc) {
        return desc.equals(method.desc)
                && (mcp.equals(method.name) || srg.equals(method.name));
    }

    private static boolean matches(MethodInsnNode method, String mcp,
                                   String srg, String desc) {
        return desc.equals(method.desc)
                && (mcp.equals(method.name) || srg.equals(method.name));
    }

    private static MethodInsnNode call(String name, String desc) {
        return new MethodInsnNode(184, HOOK, name, desc, false);
    }
}
