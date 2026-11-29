/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.item.EntityBoat$Type
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;

public class EntityFutureBoat
extends EntityBoat {
    private static final DataParameter<Integer> WOOD = EntityDataManager.func_187226_a(EntityFutureBoat.class, (DataSerializer)DataSerializers.field_187192_b);

    public EntityFutureBoat(World world) {
        super(world);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(WOOD, (Object)this.defaultWood().ordinal());
    }

    protected Wood defaultWood() {
        return Wood.MANGROVE;
    }

    public Wood getWood() {
        int index = (Integer)this.field_70180_af.func_187225_a(WOOD);
        return index >= 0 && index < Wood.VALUES.length ? Wood.VALUES[index] : this.defaultWood();
    }

    public void setWood(Wood wood) {
        this.field_70180_af.func_187227_b(WOOD, (Object)wood.ordinal());
        this.func_184458_a(EntityBoat.Type.func_184981_a((String)wood.name));
    }

    public boolean hasChest() {
        return false;
    }

    public Item func_184455_j() {
        Item item = this.getWood().item(this.hasChest());
        return item == null ? super.func_184455_j() : item;
    }

    public ITextComponent func_145748_c_() {
        return this.func_145818_k_() ? super.func_145748_c_() : new TextComponentTranslation(new ItemStack(this.func_184455_j()).func_77977_a() + ".name", new Object[0]);
    }

    public ItemStack getPickedResult(RayTraceResult target) {
        return new ItemStack(this.func_184455_j());
    }

    public double func_70042_X() {
        return this.getWood() == Wood.BAMBOO ? (double)this.field_70131_O * 0.8888888888888888 : (double)this.field_70131_O / 3.0;
    }

    public void func_184232_k(Entity passenger) {
        super.func_184232_k(passenger);
        if (this.func_184196_w(passenger) && !this.field_70128_L) {
            Vec3d offset = this.hasChest() ? new Vec3d(0.0, 0.0, 0.15).func_178785_b(-this.field_70177_z * ((float)Math.PI / 180)) : Vec3d.field_186680_a;
            passenger.func_70107_b(passenger.field_70165_t + offset.field_72450_a, this.field_70163_u + this.func_70042_X(), passenger.field_70161_v + offset.field_72449_c);
        }
    }

    protected void func_184231_a(double height, boolean grounded, IBlockState state, BlockPos pos) {
        this.field_70143_R = 0.0f;
        super.func_184231_a(height, grounded, state, pos);
        this.field_70143_R = 0.0f;
    }

    protected void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74778_a("Wood", this.getWood().name);
    }

    protected void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        String name = compound.func_74779_i("Wood");
        for (Wood wood : Wood.VALUES) {
            if (!wood.name.equals(name)) continue;
            this.setWood(wood);
            return;
        }
        this.setWood(this.defaultWood());
    }

    public static enum Wood {
        OAK("oak", Items.field_151124_az),
        SPRUCE("spruce", Items.field_185150_aH),
        BIRCH("birch", Items.field_185151_aI),
        JUNGLE("jungle", Items.field_185152_aJ),
        ACACIA("acacia", Items.field_185153_aK),
        DARK_OAK("dark_oak", Items.field_185154_aL),
        MANGROVE("mangrove", null),
        CHERRY("cherry", null),
        BAMBOO("bamboo", null);

        private static final Wood[] VALUES;
        public final String name;
        public final Item legacyBoat;
        private final ResourceLocation texture;
        private final ResourceLocation chestTexture;

        private Wood(String name, Item legacyBoat) {
            this.name = name;
            this.legacyBoat = legacyBoat;
            this.texture = new ResourceLocation("farmers_future_delight", "textures/entity/boat/" + name + ".png");
            this.chestTexture = new ResourceLocation("farmers_future_delight", "textures/entity/chest_boat/" + name + ".png");
        }

        public ResourceLocation texture(boolean chest) {
            return chest ? this.chestTexture : this.texture;
        }

        public String path(boolean chest) {
            return this.name + (chest ? "_chest" : "") + (this == BAMBOO ? "_raft" : "_boat");
        }

        public Item item(boolean chest) {
            return !chest && this.legacyBoat != null ? this.legacyBoat : Item.func_111206_d((String)("farmers_future_delight:" + this.path(chest)));
        }

        static {
            VALUES = Wood.values();
        }
    }
}

