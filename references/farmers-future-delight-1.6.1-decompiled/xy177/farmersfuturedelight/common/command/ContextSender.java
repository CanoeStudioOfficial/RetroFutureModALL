/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandResultStats$Type
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.Entity
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.command;

import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.World;

public final class ContextSender
implements ICommandSender {
    private final ICommandSender delegate;
    private final Entity executor;
    private final World world;
    private final Vec3d position;
    private final float pitch;
    private final float yaw;
    private final boolean eyesAnchor;
    private Integer commandResult;
    private Integer queryResult;
    private boolean commandSucceeded;

    public ContextSender(ICommandSender delegate, Entity executor, World world, Vec3d position) {
        this(delegate, executor, world, position, executor == null ? 0.0f : executor.field_70125_A, executor == null ? 0.0f : executor.field_70177_z, false);
    }

    private ContextSender(ICommandSender delegate, Entity executor, World world, Vec3d position, float pitch, float yaw, boolean eyesAnchor) {
        this.delegate = delegate;
        this.executor = executor;
        this.world = world;
        this.position = position;
        this.pitch = pitch;
        this.yaw = yaw;
        this.eyesAnchor = eyesAnchor;
    }

    public ContextSender withExecutor(Entity entity) {
        return new ContextSender(this.delegate, entity, this.world, this.position, this.pitch, this.yaw, this.eyesAnchor);
    }

    public ContextSender at(Entity entity) {
        return new ContextSender(this.delegate, this.executor, entity.func_130014_f_(), entity.func_174791_d(), entity.field_70125_A, entity.field_70177_z, this.eyesAnchor);
    }

    public ContextSender in(World world) {
        double scale = this.world.field_73011_w.getMovementFactor() / world.field_73011_w.getMovementFactor();
        return new ContextSender(this.delegate, this.executor, world, new Vec3d(this.position.field_72450_a * scale, this.position.field_72448_b, this.position.field_72449_c * scale), this.pitch, this.yaw, this.eyesAnchor);
    }

    public ContextSender positionedAt(Entity entity) {
        return new ContextSender(this.delegate, this.executor, this.world, entity.func_174791_d(), this.pitch, this.yaw, this.eyesAnchor);
    }

    public ContextSender positionedAt(Vec3d position) {
        return new ContextSender(this.delegate, this.executor, this.world, position, this.pitch, this.yaw, this.eyesAnchor);
    }

    public ContextSender positionedAtFeet(Vec3d position) {
        return new ContextSender(this.delegate, this.executor, this.world, position, this.pitch, this.yaw, false);
    }

    public ContextSender withRotation(float pitch, float yaw) {
        return new ContextSender(this.delegate, this.executor, this.world, this.position, pitch, yaw, this.eyesAnchor);
    }

    public ContextSender withEyesAnchor(boolean eyesAnchor) {
        return new ContextSender(this.delegate, this.executor, this.world, this.position, this.pitch, this.yaw, eyesAnchor);
    }

    public ContextSender facing(Vec3d target) {
        double originY = this.position.field_72448_b;
        if (this.eyesAnchor && this.executor != null) {
            originY += (double)this.executor.func_70047_e();
        }
        double deltaX = target.field_72450_a - this.position.field_72450_a;
        double deltaY = target.field_72448_b - originY;
        double deltaZ = target.field_72449_c - this.position.field_72449_c;
        double horizontalDistance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        float nextPitch = MathHelper.func_76142_g((float)((float)(-MathHelper.func_181159_b((double)deltaY, (double)horizontalDistance) * 57.2957763671875)));
        float nextYaw = MathHelper.func_76142_g((float)((float)(MathHelper.func_181159_b((double)deltaZ, (double)deltaX) * 57.2957763671875) - 90.0f));
        return this.withRotation(nextPitch, nextYaw);
    }

    public float getPitch() {
        return this.pitch;
    }

    public void clearCommandResult() {
        this.commandResult = null;
        this.queryResult = null;
        this.commandSucceeded = false;
    }

    public void setCommandResult(int result, boolean succeeded) {
        this.commandResult = result;
        this.commandSucceeded = succeeded;
    }

    public int getCommandResult(int fallback) {
        return this.commandResult != null ? this.commandResult : (this.queryResult != null ? this.queryResult : fallback);
    }

    public boolean didCommandSucceed(int fallback) {
        return this.commandResult == null ? fallback > 0 : this.commandSucceeded;
    }

    public float getYaw() {
        return this.yaw;
    }

    public Vec3d getAnchorPosition() {
        if (!this.eyesAnchor || this.executor == null) {
            return this.position;
        }
        return new Vec3d(this.position.field_72450_a, this.position.field_72448_b + (double)this.executor.func_70047_e(), this.position.field_72449_c);
    }

    public String func_70005_c_() {
        return this.executor == null ? this.delegate.func_70005_c_() : this.executor.func_70005_c_();
    }

    public ITextComponent func_145748_c_() {
        return this.executor == null ? this.delegate.func_145748_c_() : this.executor.func_145748_c_();
    }

    public void func_145747_a(ITextComponent component) {
        this.delegate.func_145747_a(component);
    }

    public boolean func_70003_b(int permissionLevel, String commandName) {
        return this.delegate.func_70003_b(permissionLevel, commandName);
    }

    public BlockPos func_180425_c() {
        return new BlockPos(this.position.field_72450_a, this.position.field_72448_b, this.position.field_72449_c);
    }

    public Vec3d func_174791_d() {
        return this.position;
    }

    public World func_130014_f_() {
        return this.world;
    }

    public Entity func_174793_f() {
        return this.executor;
    }

    public boolean func_174792_t_() {
        return this.delegate.func_174792_t_();
    }

    public void func_174794_a(CommandResultStats.Type type, int amount) {
        if (type == CommandResultStats.Type.QUERY_RESULT) {
            this.queryResult = amount;
        }
        this.delegate.func_174794_a(type, amount);
    }

    public MinecraftServer func_184102_h() {
        return this.delegate.func_184102_h();
    }
}

