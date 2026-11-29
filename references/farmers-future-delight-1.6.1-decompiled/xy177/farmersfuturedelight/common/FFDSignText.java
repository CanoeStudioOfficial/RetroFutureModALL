/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockStandingSign
 *  net.minecraft.block.BlockWallSign
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.ITextComponent$Serializer
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 */
package xy177.farmersfuturedelight.common;

import net.minecraft.block.Block;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockWallSign;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import xy177.farmersfuturedelight.common.block.BlockHangingSign;

public final class FFDSignText {
    private static final String GLOW_KEY = "glowingText";
    private static final String BACK_GLOW_KEY = "glowingBackText";
    private static final String COLOR_KEY = "textDyeColor";
    private static final String BACK_COLOR_KEY = "backTextDyeColor";
    private static final int[] TEXT_COLORS = new int[]{0xFFFFFF, 16738335, 0xFF00FF, 10141901, 0xFFFF00, 0xBFFF00, 16738740, 0x808080, 0xD3D3D3, 65535, 10494192, 255, 9127187, 65280, 0xFF0000, 0};
    private static final String WAXED_KEY = "waxedText";
    private static final String BACK_TEXT_PREFIX = "backText";

    private FFDSignText() {
    }

    public static boolean isGlowing(TileEntitySign sign) {
        return FFDSignText.isGlowing(sign, false);
    }

    public static boolean isGlowing(TileEntitySign sign, boolean back) {
        return sign.getTileData().func_74767_n(back ? BACK_GLOW_KEY : GLOW_KEY);
    }

    public static boolean setGlowing(TileEntitySign sign, boolean glowing) {
        return FFDSignText.setGlowing(sign, glowing, false);
    }

    public static boolean setGlowing(TileEntitySign sign, boolean glowing, boolean back) {
        if (FFDSignText.isGlowing(sign, back) == glowing || FFDSignText.isWaxed(sign)) {
            return false;
        }
        sign.getTileData().func_74757_a(back ? BACK_GLOW_KEY : GLOW_KEY, glowing);
        sign.func_70296_d();
        return true;
    }

    public static boolean applyDye(TileEntitySign sign, EnumDyeColor dye) {
        return FFDSignText.applyDye(sign, dye, false);
    }

    public static boolean applyDye(TileEntitySign sign, EnumDyeColor dye, boolean back) {
        if (FFDSignText.isWaxed(sign)) {
            return false;
        }
        ITextComponent[] text = back ? FFDSignText.getBackText(sign) : sign.field_145915_a;
        String key = back ? BACK_COLOR_KEY : COLOR_KEY;
        boolean changed = !sign.getTileData().func_150297_b(key, 99) || sign.getTileData().func_74762_e(key) != dye.func_176765_a();
        sign.getTileData().func_74768_a(key, dye.func_176765_a());
        for (int i = 0; i < text.length; ++i) {
            ITextComponent copy;
            ITextComponent original = text[i];
            if (original == null) {
                original = new TextComponentString("");
            }
            if (!(copy = FFDSignText.recolor(original, null)).equals(original)) {
                changed = true;
            }
            text[i] = copy;
        }
        if (changed) {
            if (back) {
                FFDSignText.setBackText(sign, text);
            }
            sign.func_70296_d();
        }
        return changed;
    }

    public static int getTextColor(TileEntitySign sign, boolean back) {
        EnumDyeColor dye = FFDSignText.getDyeColor(sign, back);
        return TEXT_COLORS[(dye == null ? EnumDyeColor.BLACK : dye).func_176765_a()];
    }

    public static ITextComponent getRenderText(TileEntitySign sign, ITextComponent text, boolean back) {
        return FFDSignText.getDyeColor(sign, back) == null ? text : FFDSignText.recolor(text, null);
    }

    private static EnumDyeColor getDyeColor(TileEntitySign sign, boolean back) {
        String key;
        String string = key = back ? BACK_COLOR_KEY : COLOR_KEY;
        if (sign.getTileData().func_150297_b(key, 99)) {
            return EnumDyeColor.func_176764_b((int)sign.getTileData().func_74762_e(key));
        }
        ITextComponent[] lines = back ? FFDSignText.getBackText(sign) : sign.field_145915_a;
        TextFormatting legacy = null;
        for (ITextComponent iTextComponent : lines) {
            if (iTextComponent == null || iTextComponent.func_150260_c().isEmpty()) continue;
            TextFormatting color = iTextComponent.func_150256_b().func_150215_a();
            if (legacy != null && color != legacy) {
                return null;
            }
            if (color == null) continue;
            legacy = color;
        }
        if (legacy != null) {
            for (ITextComponent iTextComponent : EnumDyeColor.values()) {
                if (FFDSignText.textFormatting((EnumDyeColor)iTextComponent) != legacy) continue;
                return iTextComponent;
            }
        }
        return null;
    }

    public static ITextComponent[] getBackText(TileEntitySign sign) {
        NBTTagCompound data = sign.getTileData();
        ITextComponent[] result = new ITextComponent[4];
        for (int index = 0; index < result.length; ++index) {
            String key = BACK_TEXT_PREFIX + (index + 1);
            if (!data.func_150297_b(key, 8)) {
                result[index] = new TextComponentString("");
                continue;
            }
            try {
                ITextComponent parsed = ITextComponent.Serializer.func_150699_a((String)data.func_74779_i(key));
                result[index] = parsed == null ? new TextComponentString("") : parsed;
                continue;
            }
            catch (RuntimeException exception) {
                result[index] = new TextComponentString("");
            }
        }
        return result;
    }

    public static void setBackText(TileEntitySign sign, ITextComponent[] text) {
        NBTTagCompound data = sign.getTileData();
        for (int index = 0; index < 4; ++index) {
            TextComponentString component = index < text.length && text[index] != null ? text[index] : new TextComponentString("");
            data.func_74778_a(BACK_TEXT_PREFIX + (index + 1), ITextComponent.Serializer.func_150696_a((ITextComponent)component));
        }
        sign.func_70296_d();
    }

    public static boolean isWaxed(TileEntitySign sign) {
        return sign.getTileData().func_74767_n(WAXED_KEY);
    }

    public static boolean setWaxed(TileEntitySign sign, boolean waxed) {
        if (FFDSignText.isWaxed(sign) == waxed) {
            return false;
        }
        sign.getTileData().func_74757_a(WAXED_KEY, waxed);
        sign.func_70296_d();
        return true;
    }

    public static boolean isBackSide(TileEntitySign sign, EntityPlayer player) {
        double yaw;
        IBlockState state = player.field_70170_p.func_180495_p(sign.func_174877_v());
        Block block = state.func_177230_c();
        int metadata = block.func_176201_c(state);
        if (block instanceof BlockHangingSign) {
            yaw = (double)((BlockHangingSign)block).rotationSegment(state) * 22.5;
        } else if (block instanceof BlockStandingSign) {
            yaw = (double)metadata * 22.5;
        } else if (block instanceof BlockWallSign) {
            yaw = metadata == 2 ? 180.0 : (metadata == 4 ? 90.0 : (metadata == 5 ? -90.0 : 0.0));
        } else {
            return false;
        }
        double radians = Math.toRadians(yaw);
        double frontX = -Math.sin(radians);
        double frontZ = Math.cos(radians);
        double dx = player.field_70165_t - ((double)sign.func_174877_v().func_177958_n() + 0.5);
        double dz = player.field_70161_v - ((double)sign.func_174877_v().func_177952_p() + 0.5);
        return dx * frontX + dz * frontZ < 0.0;
    }

    private static ITextComponent recolor(ITextComponent component, TextFormatting formatting) {
        ITextComponent copy = component.func_150259_f();
        copy.func_150256_b().func_150238_a(formatting);
        for (ITextComponent sibling : copy.func_150253_a()) {
            FFDSignText.recolorInPlace(sibling, formatting);
        }
        return copy;
    }

    private static void recolorInPlace(ITextComponent component, TextFormatting formatting) {
        component.func_150256_b().func_150238_a(formatting);
        for (ITextComponent sibling : component.func_150253_a()) {
            FFDSignText.recolorInPlace(sibling, formatting);
        }
    }

    private static TextFormatting textFormatting(EnumDyeColor dye) {
        switch (dye) {
            case WHITE: {
                return TextFormatting.WHITE;
            }
            case ORANGE: {
                return TextFormatting.GOLD;
            }
            case MAGENTA: {
                return TextFormatting.AQUA;
            }
            case LIGHT_BLUE: {
                return TextFormatting.BLUE;
            }
            case YELLOW: {
                return TextFormatting.YELLOW;
            }
            case LIME: {
                return TextFormatting.GREEN;
            }
            case PINK: {
                return TextFormatting.LIGHT_PURPLE;
            }
            case GRAY: {
                return TextFormatting.DARK_GRAY;
            }
            case SILVER: {
                return TextFormatting.GRAY;
            }
            case CYAN: {
                return TextFormatting.DARK_AQUA;
            }
            case PURPLE: {
                return TextFormatting.DARK_PURPLE;
            }
            case BLUE: {
                return TextFormatting.DARK_BLUE;
            }
            case BROWN: {
                return TextFormatting.GOLD;
            }
            case GREEN: {
                return TextFormatting.DARK_GREEN;
            }
            case RED: {
                return TextFormatting.DARK_RED;
            }
            case BLACK: {
                return TextFormatting.BLACK;
            }
        }
        return TextFormatting.WHITE;
    }
}

