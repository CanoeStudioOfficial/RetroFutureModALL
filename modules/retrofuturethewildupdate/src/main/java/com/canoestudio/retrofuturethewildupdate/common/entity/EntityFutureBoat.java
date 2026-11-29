package com.canoestudio.retrofuturethewildupdate.common.entity;

import com.canoestudio.retrofuturethewildupdate.Tags;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;

public class EntityFutureBoat extends EntityBoat {
    private static final DataParameter<Integer> WOOD =
            EntityDataManager.createKey(EntityFutureBoat.class,
                    DataSerializers.VARINT);

    public EntityFutureBoat(World world) {
        super(world);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        dataManager.register(WOOD, defaultWood().ordinal());
    }

    protected Wood defaultWood() {
        return Wood.MANGROVE;
    }

    public Wood getWood() {
        int index = dataManager.get(WOOD);
        return index >= 0 && index < Wood.VALUES.length
                ? Wood.VALUES[index] : defaultWood();
    }

    public void setWood(Wood wood) {
        dataManager.set(WOOD, wood.ordinal());
        setBoatType(wood.legacyBoat == null ? EntityBoat.Type.OAK
                : EntityBoat.Type.getTypeFromString(wood.name));
    }

    public boolean hasChest() {
        return false;
    }

    @Override
    public Item getItemBoat() {
        Item item = getWood().item(hasChest());
        return item == null ? super.getItemBoat() : item;
    }

    @Override
    public ITextComponent getDisplayName() {
        return hasCustomName() ? super.getDisplayName()
                : new TextComponentTranslation(
                        getItemBoat().getTranslationKey()
                                + ".name");
    }

    @Override
    public ItemStack getPickedResult(RayTraceResult target) {
        return new ItemStack(getItemBoat());
    }

    @Override
    public double getMountedYOffset() {
        return getWood() == Wood.BAMBOO
                ? height * 0.8888888888888888D : height / 3.0D;
    }

    @Override
    public void updatePassenger(Entity passenger) {
        super.updatePassenger(passenger);
        if (isPassenger(passenger) && !isDead) {
            Vec3d offset = hasChest()
                    ? new Vec3d(0.0D, 0.0D, 0.15D).rotateYaw(
                            -rotationYaw * ((float) Math.PI / 180.0F))
                    : Vec3d.ZERO;
            passenger.setPosition(passenger.posX + offset.x,
                    posY + getMountedYOffset(),
                    passenger.posZ + offset.z);
        }
    }

    @Override
    protected void updateFallState(double y, boolean onGround,
                                   IBlockState state, BlockPos pos) {
        fallDistance = 0.0F;
        super.updateFallState(y, onGround, state, pos);
        fallDistance = 0.0F;
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setString("Wood", getWood().name);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        String name = compound.getString("Wood");
        for (Wood wood : Wood.VALUES) {
            if (wood.name.equals(name)) {
                setWood(wood);
                return;
            }
        }
        setWood(defaultWood());
    }

    public enum Wood {
        OAK("oak", Items.BOAT),
        SPRUCE("spruce", Items.SPRUCE_BOAT),
        BIRCH("birch", Items.BIRCH_BOAT),
        JUNGLE("jungle", Items.JUNGLE_BOAT),
        ACACIA("acacia", Items.ACACIA_BOAT),
        DARK_OAK("dark_oak", Items.DARK_OAK_BOAT),
        MANGROVE("mangrove", null),
        CHERRY("cherry", null),
        BAMBOO("bamboo", null);

        private static final Wood[] VALUES = values();
        public final String name;
        public final Item legacyBoat;
        private final ResourceLocation texture;
        private final ResourceLocation chestTexture;

        Wood(String name, Item legacyBoat) {
            this.name = name;
            this.legacyBoat = legacyBoat;
            texture = new ResourceLocation(Tags.MOD_ID,
                    "textures/entity/boat/" + name + ".png");
            chestTexture = new ResourceLocation(Tags.MOD_ID,
                    "textures/entity/chest_boat/" + name + ".png");
        }

        public ResourceLocation texture(boolean chest) {
            return chest ? chestTexture : texture;
        }

        public String path(boolean chest) {
            return name + (chest ? "_chest" : "")
                    + (this == BAMBOO ? "_raft" : "_boat");
        }

        public Item item(boolean chest) {
            return !chest && legacyBoat != null ? legacyBoat
                    : Item.getByNameOrId(Tags.MOD_ID + ":"
                            + path(chest));
        }
    }
}
