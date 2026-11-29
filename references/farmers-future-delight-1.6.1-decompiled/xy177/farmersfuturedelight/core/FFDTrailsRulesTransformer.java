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
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import java.util.ArrayList;
import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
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

final class FFDTrailsRulesTransformer {
    private static final String CART = "net/minecraft/entity/item/EntityMinecart";
    private static final String CONTAINER = "net/minecraft/inventory/ContainerEnchantment";
    private static final String TABLE = "net/minecraft/block/BlockEnchantmentTable";
    private static final String WORLD = "Lnet/minecraft/world/World;";
    private static final String POS = "Lnet/minecraft/util/math/BlockPos;";
    private static final String ITEM = "Lnet/minecraft/item/Item;";
    private static final String DROP = "Lnet/minecraft/entity/item/EntityItem;";
    private static final String POWER = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)F";
    private static final String DISPLAY = "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Ljava/util/Random;)V";
    private static final String HOOK = "xy177/farmersfuturedelight/core/FFDTrailsRules";

    private FFDTrailsRulesTransformer() {
    }

    static boolean handles(String name) {
        if (name == null) {
            return false;
        }
        switch (name) {
            case "net.minecraft.entity.item.EntityMinecart": 
            case "net.minecraft.entity.item.EntityMinecartChest": 
            case "net.minecraft.entity.item.EntityMinecartFurnace": 
            case "net.minecraft.entity.item.EntityMinecartHopper": 
            case "net.minecraft.entity.item.EntityMinecartTNT": 
            case "net.minecraft.inventory.ContainerEnchantment": 
            case "net.minecraft.block.BlockEnchantmentTable": {
                return true;
            }
        }
        return false;
    }

    static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        for (MethodNode method : node.methods) {
            boolean changed;
            boolean container = CONTAINER.equals(node.name);
            boolean table = TABLE.equals(node.name);
            if (container ? !FFDTrailsRulesTransformer.matches(method, "onCraftMatrixChanged", "func_75130_a", "(Lnet/minecraft/inventory/IInventory;)V") : (table ? !FFDTrailsRulesTransformer.matches(method, "randomDisplayTick", "func_180655_c", DISPLAY) : !FFDTrailsRulesTransformer.matches(method, "killMinecart", "func_94095_a", "(Lnet/minecraft/util/DamageSource;)V"))) continue;
            for (AbstractInsnNode insn : method.instructions.toArray()) {
                if (!(insn instanceof MethodInsnNode) || !HOOK.equals(((MethodInsnNode)insn).owner)) continue;
                return bytes;
            }
            boolean bl = container ? FFDTrailsRulesTransformer.patchEnchanting(method) : (changed = table ? FFDTrailsRulesTransformer.patchParticles(node, method) : FFDTrailsRulesTransformer.patchMinecart(node, method));
            if (!changed) {
                LogManager.getLogger((String)"FFD").warn("Cannot apply modern trails rule to {}.{}", (Object)node.name, (Object)method.name);
                return bytes;
            }
            ClassWriter writer = new ClassWriter(1);
            node.accept((ClassVisitor)writer);
            return writer.toByteArray();
        }
        return bytes;
    }

    private static boolean patchMinecart(ClassNode node, MethodNode method) {
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            MethodInsnNode drop;
            if (CART.equals(node.name)) {
                if (!(insn instanceof FieldInsnNode) || insn.getOpcode() != 178) continue;
                FieldInsnNode field = (FieldInsnNode)insn;
                if (!"net/minecraft/init/Items".equals(field.owner) || !ITEM.equals(field.desc) || !"MINECART".equals(field.name) && !"field_151143_au".equals(field.name)) continue;
                InsnList hook = new InsnList();
                hook.add((AbstractInsnNode)new VarInsnNode(25, 0));
                hook.add((AbstractInsnNode)FFDTrailsRulesTransformer.call("minecartDrop", "(Lnet/minecraft/item/Item;Lnet/minecraft/entity/item/EntityMinecart;)Lnet/minecraft/item/Item;"));
                method.instructions.insert((AbstractInsnNode)field, hook);
                return true;
            }
            if (!(insn instanceof MethodInsnNode) || insn.getOpcode() != 182 || !FFDTrailsRulesTransformer.matches(drop = (MethodInsnNode)insn, "entityDropItem", "func_70099_a", "(Lnet/minecraft/item/ItemStack;F)Lnet/minecraft/entity/item/EntityItem;") && !FFDTrailsRulesTransformer.matches(drop, "dropItemWithOffset", "func_145778_a", "(Lnet/minecraft/item/Item;IF)Lnet/minecraft/entity/item/EntityItem;") || FFDTrailsRulesTransformer.nextCode((AbstractInsnNode)drop) == null || FFDTrailsRulesTransformer.nextCode((AbstractInsnNode)drop).getOpcode() != 87) continue;
            method.instructions.set((AbstractInsnNode)drop, (AbstractInsnNode)FFDTrailsRulesTransformer.call("dropMinecartBlock", "(Lnet/minecraft/entity/item/EntityMinecart;" + drop.desc.substring(1)));
            return true;
        }
        return false;
    }

    private static boolean patchEnchanting(MethodNode method) {
        ArrayList<MethodInsnNode> power = new ArrayList<MethodInsnNode>();
        ArrayList<AbstractInsnNode> gates = new ArrayList<AbstractInsnNode>();
        FieldInsnNode table = null;
        JumpInsnNode reject = null;
        int[] gate = new int[]{25, 180, 25, 180, 21, 3, 21, 182, 182};
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (!(insn instanceof MethodInsnNode)) continue;
            MethodInsnNode invoke = (MethodInsnNode)insn;
            if (FFDTrailsRulesTransformer.isPower(invoke)) {
                power.add(invoke);
                continue;
            }
            if (!FFDTrailsRulesTransformer.isAir(invoke)) continue;
            AbstractInsnNode jump = FFDTrailsRulesTransformer.nextCode(insn);
            if (!(jump instanceof JumpInsnNode) || jump.getOpcode() != 153 || reject != null && reject.label != ((JumpInsnNode)jump).label) {
                return false;
            }
            reject = (JumpInsnNode)jump;
            AbstractInsnNode[] parts = new AbstractInsnNode[gate.length];
            AbstractInsnNode cursor = insn;
            for (int i = gate.length - 1; i >= 0; --i) {
                int expected;
                int n = expected = i == 5 && table != null ? 4 : gate[i];
                if (cursor == null || cursor.getOpcode() != expected) {
                    return false;
                }
                parts[i] = cursor;
                cursor = FFDTrailsRulesTransformer.previousCode(cursor);
            }
            FieldInsnNode pos = (FieldInsnNode)parts[3];
            if (!(((VarInsnNode)parts[0]).var == 0 && ((VarInsnNode)parts[2]).var == 0 && WORLD.equals(((FieldInsnNode)parts[1]).desc) && POS.equals(pos.desc) && (table == null || table.owner.equals(pos.owner) && table.name.equals(pos.name)) && FFDTrailsRulesTransformer.matches((MethodInsnNode)parts[7], "add", "func_177982_a", "(III)Lnet/minecraft/util/math/BlockPos;"))) {
                return false;
            }
            table = pos;
            for (AbstractInsnNode part : parts) {
                gates.add(part);
            }
            gates.add(jump);
        }
        if (table == null || gates.size() != 2 * (gate.length + 1) || power.size() != 6) {
            return false;
        }
        for (AbstractInsnNode insn : gates) {
            method.instructions.remove(insn);
        }
        for (MethodInsnNode invoke : power) {
            InsnList position = new InsnList();
            position.add((AbstractInsnNode)new VarInsnNode(25, 0));
            position.add((AbstractInsnNode)new FieldInsnNode(180, table.owner, table.name, POS));
            method.instructions.insertBefore((AbstractInsnNode)invoke, position);
            method.instructions.set((AbstractInsnNode)invoke, (AbstractInsnNode)FFDTrailsRulesTransformer.call("getEnchantPower", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/BlockPos;)F"));
        }
        return true;
    }

    private static boolean patchParticles(ClassNode node, MethodNode method) {
        MethodInsnNode inherited = null;
        int checks = 0;
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (!(insn instanceof MethodInsnNode)) continue;
            MethodInsnNode invoke = (MethodInsnNode)insn;
            if (invoke.getOpcode() == 183 && node.superName.equals(invoke.owner) && FFDTrailsRulesTransformer.matches(invoke, "randomDisplayTick", "func_180655_c", DISPLAY)) {
                inherited = invoke;
            }
            if (!FFDTrailsRulesTransformer.isPower(invoke)) continue;
            ++checks;
        }
        if (inherited == null || checks != 1 || !method.tryCatchBlocks.isEmpty()) {
            return false;
        }
        while (inherited.getNext() != null) {
            method.instructions.remove(inherited.getNext());
        }
        method.localVariables = null;
        for (int local = 2; local <= 4; ++local) {
            method.instructions.add((AbstractInsnNode)new VarInsnNode(25, local));
        }
        method.instructions.add((AbstractInsnNode)FFDTrailsRulesTransformer.call("enchantingParticles", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Ljava/util/Random;)V"));
        method.instructions.add((AbstractInsnNode)new InsnNode(177));
        return true;
    }

    private static boolean isAir(MethodInsnNode invoke) {
        return "net/minecraft/world/World".equals(invoke.owner) && FFDTrailsRulesTransformer.matches(invoke, "isAirBlock", "func_175623_d", "(Lnet/minecraft/util/math/BlockPos;)Z");
    }

    private static boolean isPower(MethodInsnNode invoke) {
        return "net/minecraftforge/common/ForgeHooks".equals(invoke.owner) && FFDTrailsRulesTransformer.matches(invoke, "getEnchantPower", "getEnchantPower", POWER);
    }

    private static AbstractInsnNode previousCode(AbstractInsnNode insn) {
        while ((insn = insn.getPrevious()) != null && insn.getOpcode() < 0) {
        }
        return insn;
    }

    private static AbstractInsnNode nextCode(AbstractInsnNode insn) {
        while ((insn = insn.getNext()) != null && insn.getOpcode() < 0) {
        }
        return insn;
    }

    private static boolean matches(MethodNode method, String mcp, String srg, String desc) {
        return desc.equals(method.desc) && (mcp.equals(method.name) || srg.equals(method.name));
    }

    private static boolean matches(MethodInsnNode method, String mcp, String srg, String desc) {
        return desc.equals(method.desc) && (mcp.equals(method.name) || srg.equals(method.name));
    }

    private static MethodInsnNode call(String name, String desc) {
        return new MethodInsnNode(184, HOOK, name, desc, false);
    }
}

