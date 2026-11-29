/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.village.MerchantRecipe
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.village.MerchantRecipe;

public class FFDModernMerchantRecipe
extends MerchantRecipe {
    public static final String DATA_TAG = "farmers_future_delight:offer";
    private int demand;
    private int specialPrice;
    private float priceMultiplier = 0.05f;
    private int villagerExperience = 1;

    public FFDModernMerchantRecipe(NBTTagCompound compound) {
        super(compound);
        if (compound.func_150297_b(DATA_TAG, 10)) {
            NBTTagCompound data = compound.func_74775_l(DATA_TAG);
            this.demand = data.func_74762_e("demand");
            this.priceMultiplier = data.func_74760_g("priceMultiplier");
            if (!Float.isFinite(this.priceMultiplier) || this.priceMultiplier < 0.0f) {
                this.priceMultiplier = 0.05f;
            }
            this.villagerExperience = Math.max(0, data.func_74762_e("experience"));
        }
    }

    public ItemStack func_77394_a() {
        ItemStack base = super.func_77394_a();
        if (base.func_190926_b()) {
            return base;
        }
        int demandIncrease = Math.max(0, MathHelper.func_76141_d((float)((float)base.func_190916_E() * (float)this.demand * this.priceMultiplier)));
        long cost = (long)base.func_190916_E() + (long)demandIncrease + (long)this.specialPrice;
        int count = (int)Math.max(1L, Math.min((long)base.func_77976_d(), cost));
        if (count == base.func_190916_E()) {
            return base;
        }
        ItemStack result = base.func_77946_l();
        result.func_190920_e(count);
        return result;
    }

    public ItemStack getBaseCost() {
        return super.func_77394_a();
    }

    public int getDemand() {
        return this.demand;
    }

    public void updateDemand() {
        long updated = (long)this.demand + (long)this.func_180321_e() - (long)(this.func_180320_f() - this.func_180321_e());
        this.demand = (int)Math.max(Integer.MIN_VALUE, Math.min(Integer.MAX_VALUE, updated));
    }

    public void resetUses() {
        NBTTagCompound compound = super.func_77395_g();
        compound.func_74768_a("uses", 0);
        super.func_77390_a(compound);
    }

    public int getVillagerExperience() {
        return this.villagerExperience;
    }

    public float getPriceMultiplier() {
        return this.priceMultiplier;
    }

    public void setSpecialPrice(int adjustment) {
        this.specialPrice = adjustment;
    }

    public NBTTagCompound func_77395_g() {
        NBTTagCompound compound = super.func_77395_g();
        NBTTagCompound data = new NBTTagCompound();
        data.func_74768_a("demand", this.demand);
        data.func_74776_a("priceMultiplier", this.priceMultiplier);
        data.func_74768_a("experience", this.villagerExperience);
        compound.func_74782_a(DATA_TAG, (NBTBase)data);
        return compound;
    }
}

