/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EntitySelectors
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.entity.EntityChestBoat;
import xy177.farmersfuturedelight.common.entity.EntityFutureBoat;

public final class ItemFutureBoat
extends Item {
    private final EntityFutureBoat.Wood wood;
    private final boolean chest;

    private ItemFutureBoat(EntityFutureBoat.Wood wood, boolean chest) {
        this.wood = wood;
        this.chest = chest;
        String path = wood.path(chest);
        this.setRegistryName("farmers_future_delight", path);
        this.func_77655_b("farmers_future_delight." + path);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
        this.func_77625_d(1);
    }

    public static ItemFutureBoat[] createItems() {
        ArrayList<ItemFutureBoat> items = new ArrayList<ItemFutureBoat>();
        for (EntityFutureBoat.Wood wood : EntityFutureBoat.Wood.values()) {
            if (wood.legacyBoat == null) {
                items.add(new ItemFutureBoat(wood, false));
            }
            items.add(new ItemFutureBoat(wood, true));
        }
        return items.toArray(new ItemFutureBoat[0]);
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        RayTraceResult hit = this.func_77621_a(world, player, true);
        if (hit == null || hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        Vec3d look = player.func_70040_Z().func_186678_a(5.0);
        Vec3d eyes = player.func_174824_e(1.0f);
        for (Entity entity : world.func_175674_a((Entity)player, player.func_174813_aQ().func_72321_a(look.field_72450_a, look.field_72448_b, look.field_72449_c).func_186662_g(1.0), other -> EntitySelectors.field_180132_d.apply(other) && other.func_70067_L())) {
            if (!entity.func_174813_aQ().func_186662_g((double)entity.func_70111_Y()).func_72318_a(eyes)) continue;
            return new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        EntityFutureBoat boat = this.createBoat(world, stack, hit.field_72307_f.field_72450_a, hit.field_72307_f.field_72448_b, hit.field_72307_f.field_72449_c, player.field_70177_z);
        if (!world.func_184144_a((Entity)boat, boat.func_174813_aQ().func_186662_g(-0.1)).isEmpty() || !world.field_72995_K && !world.func_72838_d((Entity)boat)) {
            return new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (!world.field_72995_K && !player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        player.func_71029_a(StatList.func_188057_b((Item)this));
        return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }

    public EntityFutureBoat createBoat(World world, ItemStack stack, double x, double y, double z, float yaw) {
        EntityFutureBoat boat = this.chest ? new EntityChestBoat(world) : new EntityFutureBoat(world);
        boat.setWood(this.wood);
        boat.func_70012_b(x, y, z, yaw, 0.0f);
        if (stack.func_82837_s()) {
            boat.func_96094_a(stack.func_82833_r());
        }
        return boat;
    }
}

