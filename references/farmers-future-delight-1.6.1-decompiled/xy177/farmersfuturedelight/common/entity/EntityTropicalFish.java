/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagInt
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

import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagInt;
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

public class EntityTropicalFish
extends EntitySchoolingFish {
    private static final DataParameter<Integer> VARIANT = EntityDataManager.func_187226_a(EntityTropicalFish.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final ResourceLocation[] BASE_TEXTURES = new ResourceLocation[]{EntityTropicalFish.texture("tropical_a.png"), EntityTropicalFish.texture("tropical_b.png")};
    private static final ResourceLocation[][] PATTERN_TEXTURES = new ResourceLocation[][]{EntityTropicalFish.patternTextures("tropical_a_pattern_"), EntityTropicalFish.patternTextures("tropical_b_pattern_")};
    public static final int[] PREDEFINED_VARIANTS = new int[]{EntityTropicalFish.variant(Type.STRIPEY, EnumDyeColor.ORANGE, EnumDyeColor.GRAY), EntityTropicalFish.variant(Type.FLOPPER, EnumDyeColor.GRAY, EnumDyeColor.GRAY), EntityTropicalFish.variant(Type.FLOPPER, EnumDyeColor.GRAY, EnumDyeColor.BLUE), EntityTropicalFish.variant(Type.CLAYFISH, EnumDyeColor.WHITE, EnumDyeColor.GRAY), EntityTropicalFish.variant(Type.SUNSTREAK, EnumDyeColor.BLUE, EnumDyeColor.GRAY), EntityTropicalFish.variant(Type.KOB, EnumDyeColor.ORANGE, EnumDyeColor.WHITE), EntityTropicalFish.variant(Type.SPOTTY, EnumDyeColor.PINK, EnumDyeColor.LIGHT_BLUE), EntityTropicalFish.variant(Type.BLOCKFISH, EnumDyeColor.PURPLE, EnumDyeColor.YELLOW), EntityTropicalFish.variant(Type.CLAYFISH, EnumDyeColor.WHITE, EnumDyeColor.RED), EntityTropicalFish.variant(Type.SPOTTY, EnumDyeColor.WHITE, EnumDyeColor.YELLOW), EntityTropicalFish.variant(Type.GLITTER, EnumDyeColor.WHITE, EnumDyeColor.GRAY), EntityTropicalFish.variant(Type.CLAYFISH, EnumDyeColor.WHITE, EnumDyeColor.ORANGE), EntityTropicalFish.variant(Type.DASHER, EnumDyeColor.CYAN, EnumDyeColor.PINK), EntityTropicalFish.variant(Type.BRINELY, EnumDyeColor.LIME, EnumDyeColor.LIGHT_BLUE), EntityTropicalFish.variant(Type.BETTY, EnumDyeColor.RED, EnumDyeColor.WHITE), EntityTropicalFish.variant(Type.SNOOPER, EnumDyeColor.GRAY, EnumDyeColor.RED), EntityTropicalFish.variant(Type.BLOCKFISH, EnumDyeColor.RED, EnumDyeColor.WHITE), EntityTropicalFish.variant(Type.FLOPPER, EnumDyeColor.WHITE, EnumDyeColor.YELLOW), EntityTropicalFish.variant(Type.KOB, EnumDyeColor.RED, EnumDyeColor.WHITE), EntityTropicalFish.variant(Type.SUNSTREAK, EnumDyeColor.GRAY, EnumDyeColor.WHITE), EntityTropicalFish.variant(Type.DASHER, EnumDyeColor.CYAN, EnumDyeColor.YELLOW), EntityTropicalFish.variant(Type.FLOPPER, EnumDyeColor.YELLOW, EnumDyeColor.YELLOW)};
    private boolean schooling = true;

    public EntityTropicalFish(World world) {
        super(world);
        this.func_70105_a(0.5f, 0.4f);
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(VARIANT, (Object)0);
    }

    public int getVariant() {
        return (Integer)this.field_70180_af.func_187225_a(VARIANT);
    }

    public void setVariant(int variant) {
        this.field_70180_af.func_187227_b(VARIANT, (Object)variant);
    }

    public int getShape() {
        return EntityTropicalFish.shape(this.getVariant());
    }

    public int getPattern() {
        return EntityTropicalFish.pattern(this.getVariant());
    }

    public EnumDyeColor getBaseColor() {
        return EntityTropicalFish.color(EntityTropicalFish.baseColor(this.getVariant()));
    }

    public EnumDyeColor getPatternColor() {
        return EntityTropicalFish.color(EntityTropicalFish.patternColor(this.getVariant()));
    }

    public float[] getBaseColorComponents() {
        return this.getBaseColor().func_193349_f();
    }

    public float[] getPatternColorComponents() {
        return this.getPatternColor().func_193349_f();
    }

    public ResourceLocation getBaseTexture() {
        return BASE_TEXTURES[this.getShape()];
    }

    public ResourceLocation getPatternTexture() {
        return PATTERN_TEXTURES[this.getShape()][this.getPattern()];
    }

    @Override
    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        int selected;
        IEntityLivingData result = super.func_180482_a(difficulty, livingData);
        if (livingData instanceof TropicalFishSchoolData) {
            this.setVariant(((TropicalFishSchoolData)livingData).variant);
            return livingData;
        }
        if (this.field_70146_Z.nextFloat() < 0.9f) {
            selected = PREDEFINED_VARIANTS[this.field_70146_Z.nextInt(PREDEFINED_VARIANTS.length)];
        } else {
            this.schooling = false;
            selected = EntityTropicalFish.pack(this.field_70146_Z.nextInt(2), this.field_70146_Z.nextInt(6), this.field_70146_Z.nextInt(16), this.field_70146_Z.nextInt(16));
        }
        this.setVariant(selected);
        return this.schooling ? new TropicalFishSchoolData(this, selected) : result;
    }

    @Override
    public int func_70641_bl() {
        return this.schooling ? super.func_70641_bl() : 1;
    }

    @Override
    protected ItemStack getBucketStack() {
        return FFDItems.effectiveStack(FFDItems.TROPICAL_FISH_BUCKET);
    }

    @Override
    protected void writeToBucket(ItemStack bucket) {
        super.writeToBucket(bucket);
        bucket.func_77983_a("BucketVariantTag", (NBTBase)new NBTTagInt(this.getVariant()));
        if (bucket.func_77973_b() instanceof ItemMonsterPlacer) {
            bucket.func_190925_c("EntityTag").func_74768_a("Variant", this.getVariant());
        }
    }

    @Override
    public void readFromBucket(ItemStack bucket) {
        super.readFromBucket(bucket);
        if (bucket.func_77942_o() && bucket.func_77978_p().func_150297_b("BucketVariantTag", 99)) {
            this.setVariant(bucket.func_77978_p().func_74762_e("BucketVariantTag"));
        } else if (bucket.func_77942_o() && bucket.func_77978_p().func_150297_b("EntityTag", 10) && bucket.func_77978_p().func_74775_l("EntityTag").func_150297_b("Variant", 99)) {
            this.setVariant(bucket.func_77978_p().func_74775_l("EntityTag").func_74762_e("Variant"));
        }
    }

    @Override
    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("Variant", this.getVariant());
    }

    @Override
    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setVariant(compound.func_74762_e("Variant"));
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.TROPICAL_FISH;
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.TROPICAL_FISH_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.TROPICAL_FISH_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.TROPICAL_FISH_DEATH;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return FFDSounds.TROPICAL_FISH_FLOP;
    }

    public static int pack(int shape, int pattern, int baseColor, int patternColor) {
        return shape & 0xFF | (pattern & 0xFF) << 8 | (baseColor & 0xFF) << 16 | (patternColor & 0xFF) << 24;
    }

    public static int shape(int variant) {
        return Math.min(variant & 0xFF, 1);
    }

    public static int pattern(int variant) {
        return Math.min((variant & 0xFF00) >> 8, 5);
    }

    public static int baseColor(int variant) {
        return (variant & 0xFF0000) >> 16;
    }

    public static int patternColor(int variant) {
        return variant >>> 24 & 0xFF;
    }

    public static int predefinedIndex(int variant) {
        for (int index = 0; index < PREDEFINED_VARIANTS.length; ++index) {
            if (PREDEFINED_VARIANTS[index] != variant) continue;
            return index;
        }
        return -1;
    }

    public static String typeName(int variant) {
        return Type.by(EntityTropicalFish.shape(variant), EntityTropicalFish.pattern(variant)).name().toLowerCase(Locale.ROOT);
    }

    private static int variant(Type type, EnumDyeColor base, EnumDyeColor pattern) {
        return EntityTropicalFish.pack(type.shape, type.pattern, base.func_176765_a(), pattern.func_176765_a());
    }

    private static EnumDyeColor color(int value) {
        return EnumDyeColor.func_176764_b((int)Math.max(0, Math.min(15, value)));
    }

    private static ResourceLocation texture(String file) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/fish/" + file);
    }

    private static ResourceLocation[] patternTextures(String prefix) {
        ResourceLocation[] textures = new ResourceLocation[6];
        for (int index = 0; index < textures.length; ++index) {
            textures[index] = EntityTropicalFish.texture(prefix + (index + 1) + ".png");
        }
        return textures;
    }

    private static enum Type {
        KOB(0, 0),
        SUNSTREAK(0, 1),
        SNOOPER(0, 2),
        DASHER(0, 3),
        BRINELY(0, 4),
        SPOTTY(0, 5),
        FLOPPER(1, 0),
        STRIPEY(1, 1),
        GLITTER(1, 2),
        BLOCKFISH(1, 3),
        BETTY(1, 4),
        CLAYFISH(1, 5);

        private static final Type[] VALUES;
        private final int shape;
        private final int pattern;

        private Type(int shape, int pattern) {
            this.shape = shape;
            this.pattern = pattern;
        }

        private static Type by(int shape, int pattern) {
            return VALUES[Math.max(0, Math.min(1, shape)) * 6 + Math.max(0, Math.min(5, pattern))];
        }

        static {
            VALUES = Type.values();
        }
    }

    private static final class TropicalFishSchoolData
    extends EntitySchoolingFish.SchoolData {
        private final int variant;

        private TropicalFishSchoolData(EntityTropicalFish leader, int variant) {
            super(leader);
            this.variant = variant;
        }
    }
}

