package com.canoestudio.retrofuturecore.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

public final class RFCModernEnchantmentTransformer
        implements IClassTransformer {
    private static final String VILLAGER_BOOK =
            "net.minecraft.entity.passive.EntityVillager$ListEnchantedBookForEmeralds";
    private static final String ENCHANT_RANDOMLY =
            "net.minecraft.world.storage.loot.functions.EnchantRandomly";
    private static final String ENCHANTMENT_HELPER =
            "net.minecraft.enchantment.EnchantmentHelper";
    private static final String REGISTRY =
            "net/minecraft/util/registry/RegistryNamespaced";
    private static final String HOOK =
            "com/canoestudio/retrofuturecore/common/enchantment/"
                    + "RFCModernEnchantmentFilter";

    @Override
    public byte[] transform(String name, String transformedName,
                            byte[] bytes) {
        String target =
                transformedName == null ? name : transformedName;
        if (bytes == null || !handles(target)) {
            return bytes;
        }
        boolean trade = VILLAGER_BOOK.equals(target);
        String descriptor = trade
                ? "(Lnet/minecraft/entity/IMerchant;"
                + "Lnet/minecraft/village/MerchantRecipeList;"
                + "Ljava/util/Random;)V"
                : ENCHANT_RANDOMLY.equals(target)
                ? "(Lnet/minecraft/item/ItemStack;Ljava/util/Random;"
                + "Lnet/minecraft/world/storage/loot/LootContext;)"
                + "Lnet/minecraft/item/ItemStack;"
                : "(ILnet/minecraft/item/ItemStack;Z)"
                + "Ljava/util/List;";
        String original = trade
                ? "(Ljava/util/Random;)Ljava/lang/Object;"
                : "()Ljava/util/Iterator;";
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        for (MethodNode method : node.methods) {
            if (!descriptor.equals(method.desc)) {
                continue;
            }
            for (AbstractInsnNode instruction
                    : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)
                        || instruction.getOpcode() != 182) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (!REGISTRY.equals(call.owner)
                        || !original.equals(call.desc)) {
                    continue;
                }
                AbstractInsnNode receiver = previousReal(call);
                if (trade) {
                    receiver = previousReal(receiver);
                }
                if (!(receiver instanceof FieldInsnNode)
                        || receiver.getOpcode() != 178
                        || !"net/minecraft/enchantment/Enchantment"
                        .equals(((FieldInsnNode) receiver).owner)) {
                    continue;
                }
                method.instructions.set(call, new MethodInsnNode(184,
                        HOOK, trade ? "randomTrade" : "discoverable",
                        "(L" + REGISTRY + ";" + original.substring(1),
                        false));
                ClassWriter writer = new ClassWriter(1);
                node.accept(writer);
                return writer.toByteArray();
            }
        }
        return bytes;
    }

    private static AbstractInsnNode previousReal(AbstractInsnNode instruction) {
        AbstractInsnNode previous = instruction == null
                ? null : instruction.getPrevious();
        while (previous != null && previous.getOpcode() < 0) {
            previous = previous.getPrevious();
        }
        return previous;
    }

    private static boolean handles(String target) {
        return VILLAGER_BOOK.equals(target)
                || ENCHANT_RANDOMLY.equals(target)
                || ENCHANTMENT_HELPER.equals(target);
    }
}
