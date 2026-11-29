/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 */
package xy177.farmersfuturedelight.common.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import xy177.farmersfuturedelight.common.command.ContextSender;

final class FFDCommandCoordinates {
    private FFDCommandCoordinates() {
    }

    static Vec3d parse(ICommandSender sender, String[] arguments, int start, boolean centerBlock) throws CommandException {
        FFDCommandCoordinates.validate(arguments, start, centerBlock);
        if (arguments[start].startsWith("^")) {
            float pitch;
            float yaw;
            Vec3d origin;
            double left = FFDCommandCoordinates.parseLocalOffset(arguments[start]);
            double up = FFDCommandCoordinates.parseLocalOffset(arguments[start + 1]);
            double forward = FFDCommandCoordinates.parseLocalOffset(arguments[start + 2]);
            if (sender instanceof ContextSender) {
                ContextSender context = (ContextSender)sender;
                origin = context.getAnchorPosition();
                yaw = context.getYaw();
                pitch = context.getPitch();
            } else {
                origin = sender.func_174791_d();
                Entity entity = sender.func_174793_f();
                yaw = entity == null ? 0.0f : entity.field_70177_z;
                pitch = entity == null ? 0.0f : entity.field_70125_A;
            }
            float yawRadians = (yaw + 90.0f) * ((float)Math.PI / 180);
            float pitchRadians = -pitch * ((float)Math.PI / 180);
            float pitchUpRadians = (-pitch + 90.0f) * ((float)Math.PI / 180);
            double forwardX = MathHelper.func_76134_b((float)yawRadians) * MathHelper.func_76134_b((float)pitchRadians);
            double forwardY = MathHelper.func_76126_a((float)pitchRadians);
            double forwardZ = MathHelper.func_76126_a((float)yawRadians) * MathHelper.func_76134_b((float)pitchRadians);
            double upX = MathHelper.func_76134_b((float)yawRadians) * MathHelper.func_76134_b((float)pitchUpRadians);
            double upY = MathHelper.func_76126_a((float)pitchUpRadians);
            double upZ = MathHelper.func_76126_a((float)yawRadians) * MathHelper.func_76134_b((float)pitchUpRadians);
            double leftX = -(forwardY * upZ - forwardZ * upY);
            double leftY = -(forwardZ * upX - forwardX * upZ);
            double leftZ = -(forwardX * upY - forwardY * upX);
            return new Vec3d(origin.field_72450_a + leftX * left + upX * up + forwardX * forward, origin.field_72448_b + leftY * left + upY * up + forwardY * forward, origin.field_72449_c + leftZ * left + upZ * up + forwardZ * forward);
        }
        Vec3d origin = sender.func_174791_d();
        return new Vec3d(CommandBase.func_175769_b((double)origin.field_72450_a, (String)arguments[start], (int)-30000000, (int)30000000, (boolean)centerBlock), CommandBase.func_175769_b((double)origin.field_72448_b, (String)arguments[start + 1], (int)-30000000, (int)30000000, (boolean)false), CommandBase.func_175769_b((double)origin.field_72449_c, (String)arguments[start + 2], (int)-30000000, (int)30000000, (boolean)centerBlock));
    }

    static BlockPos parseBlockPosition(ICommandSender sender, String[] arguments, int start) throws CommandException {
        Vec3d position = FFDCommandCoordinates.parse(sender, arguments, start, false);
        return new BlockPos(position.field_72450_a, position.field_72448_b, position.field_72449_c);
    }

    static void validate(String[] arguments, int start, boolean centerBlock) throws CommandException {
        boolean localX = arguments[start].startsWith("^");
        boolean localY = arguments[start + 1].startsWith("^");
        boolean localZ = arguments[start + 2].startsWith("^");
        if (localX || localY || localZ) {
            if (!(localX && localY && localZ)) {
                throw new CommandException("commands.farmers_future_delight.execute.local_mixed", new Object[0]);
            }
            FFDCommandCoordinates.parseLocalOffset(arguments[start]);
            FFDCommandCoordinates.parseLocalOffset(arguments[start + 1]);
            FFDCommandCoordinates.parseLocalOffset(arguments[start + 2]);
            return;
        }
        CommandBase.func_175769_b((double)0.0, (String)arguments[start], (int)-30000000, (int)30000000, (boolean)centerBlock);
        CommandBase.func_175769_b((double)0.0, (String)arguments[start + 1], (int)-30000000, (int)30000000, (boolean)false);
        CommandBase.func_175769_b((double)0.0, (String)arguments[start + 2], (int)-30000000, (int)30000000, (boolean)centerBlock);
    }

    private static double parseLocalOffset(String value) throws CommandException {
        String offset = value.substring(1);
        if (offset.isEmpty()) {
            return 0.0;
        }
        try {
            double parsed = Double.parseDouble(offset);
            if (!Double.isFinite(parsed)) {
                throw new NumberFormatException();
            }
            return parsed;
        }
        catch (NumberFormatException exception) {
            throw new CommandException("commands.farmers_future_delight.execute.local_invalid", new Object[]{value});
        }
    }
}

