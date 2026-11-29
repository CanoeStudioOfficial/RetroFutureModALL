/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.entity.EntitySchoolingFish;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntitySalmon
extends EntitySchoolingFish {
    private static final DataParameter<Integer> VARIANT = EntityDataManager.func_187226_a(EntitySalmon.class, (DataSerializer)DataSerializers.field_187192_b);

    public EntitySalmon(World world) {
        super(world);
        this.updateSize();
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(VARIANT, (Object)Variant.MEDIUM.id);
    }

    public void func_184206_a(DataParameter<?> key) {
        super.func_184206_a(key);
        if (VARIANT.equals(key)) {
            this.updateSize();
        }
    }

    @Override
    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        int roll = this.field_70146_Z.nextInt(95);
        this.setVariant(roll < 30 ? Variant.SMALL : (roll < 80 ? Variant.MEDIUM : Variant.LARGE));
        return super.func_180482_a(difficulty, livingData);
    }

    @Override
    protected int getMaxSchoolSize() {
        return 5;
    }

    @Override
    protected ItemStack getBucketStack() {
        return FFDItems.effectiveStack(FFDItems.SALMON_BUCKET);
    }

    @Override
    protected void writeToBucket(ItemStack bucket) {
        super.writeToBucket(bucket);
        bucket.func_190925_c("EntityTag").func_74778_a("type", this.getVariant().name);
    }

    @Override
    public void readFromBucket(ItemStack bucket) {
        super.readFromBucket(bucket);
        NBTTagCompound entityTag = bucket.func_179543_a("EntityTag");
        this.setVariant(entityTag == null ? Variant.MEDIUM : Variant.byName(entityTag.func_74779_i("type")));
    }

    @Override
    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74778_a("type", this.getVariant().name);
    }

    @Override
    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setVariant(compound.func_150297_b("type", 8) ? Variant.byName(compound.func_74779_i("type")) : Variant.MEDIUM);
    }

    public Variant getVariant() {
        return Variant.byId((Integer)this.field_70180_af.func_187225_a(VARIANT));
    }

    public void setVariant(Variant variant) {
        this.field_70180_af.func_187227_b(VARIANT, (Object)(variant == null ? Variant.MEDIUM.id : variant.id));
        this.updateSize();
    }

    public float getSalmonScale() {
        return this.getVariant().scale;
    }

    private void updateSize() {
        float scale = this.getSalmonScale();
        this.func_70105_a(0.7f * scale, 0.4f * scale);
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.SALMON;
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.SALMON_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.SALMON_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.SALMON_DEATH;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return FFDSounds.SALMON_FLOP;
    }

    public static enum Variant {
        SMALL(0, "small", 0.5f),
        MEDIUM(1, "medium", 1.0f),
        LARGE(2, "large", 1.5f);

        private final int id;
        private final String name;
        private final float scale;

        private Variant(int id, String name, float scale) {
            this.id = id;
            this.name = name;
            this.scale = scale;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public float getScale() {
            return this.scale;
        }

        public static Variant byId(int id) {
            if (id <= Variant.SMALL.id) {
                return SMALL;
            }
            return id >= Variant.LARGE.id ? LARGE : MEDIUM;
        }

        public static Variant byName(String name) {
            for (Variant variant : Variant.values()) {
                if (!variant.name.equalsIgnoreCase(name)) continue;
                return variant;
            }
            return MEDIUM;
        }
    }
}

