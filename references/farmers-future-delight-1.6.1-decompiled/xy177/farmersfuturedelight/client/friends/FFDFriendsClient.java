/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiYesNo
 *  net.minecraft.client.gui.toasts.IToast
 *  net.minecraft.client.resources.I18n
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 */
package xy177.farmersfuturedelight.client.friends;

import java.lang.management.ManagementFactory;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.toasts.IToast;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.client.friends.FFDFriendToast;
import xy177.farmersfuturedelight.client.friends.FFDFriendsPreferences;
import xy177.farmersfuturedelight.client.friends.FFDFriendsService;
import xy177.farmersfuturedelight.client.gui.FFDGuiFriends;

public final class FFDFriendsClient {
    public static final FFDFriendsClient INSTANCE = new FFDFriendsClient();
    private final ThreadPoolExecutor executor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue<Runnable>(4), runnable -> {
        Thread thread = new Thread(runnable, "FFD Friends");
        thread.setDaemon(true);
        return thread;
    });
    private UUID account;
    private String sessionToken;
    private volatile FFDFriendsService service;
    private FFDFriendsService.Data data = FFDFriendsService.Data.empty();
    private Map<UUID, String> presence = Collections.emptyMap();
    private FFDFriendsService.Error error;
    private FFDFriendsService.Error actionError;
    private boolean ready;
    private boolean busy;
    private boolean installed;
    private int generation;
    private int revision;
    private int tick;
    private int failures;
    private long lastRefresh;
    private long nextRefresh;
    private long nextPresence;
    private long retryNotBefore;
    private String lastPresence;
    private volatile boolean reportOffline;

    private FFDFriendsClient() {
        this.executor.allowCoreThreadTimeOut(true);
    }

    public void install() {
        if (this.installed) {
            return;
        }
        this.installed = true;
        MinecraftForge.EVENT_BUS.register((Object)this);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            FFDFriendsService current = this.service;
            this.executor.shutdownNow();
            if (current != null) {
                try {
                    if (this.reportOffline) {
                        current.presence("OFFLINE");
                    }
                }
                catch (FFDFriendsService.Failure failure) {
                }
                finally {
                    current.close();
                }
            }
        }, "FFD Friends Shutdown"));
    }

    public FFDFriendsService.Data data() {
        return this.data;
    }

    public Map<UUID, String> presence() {
        return this.presence;
    }

    public FFDFriendsService.Error error() {
        return this.error;
    }

    public FFDFriendsService.Error actionError() {
        return this.actionError;
    }

    public boolean canAct() {
        return this.ready && !this.busy && this.error == null && System.currentTimeMillis() >= this.retryNotBefore;
    }

    public boolean ready() {
        return this.ready;
    }

    public boolean busy() {
        return this.busy;
    }

    public int revision() {
        return this.revision;
    }

    public UUID account() {
        this.session();
        return this.account;
    }

    private boolean customAuthentication() {
        for (String arg : ManagementFactory.getRuntimeMXBean().getInputArguments()) {
            String value = arg.toLowerCase(Locale.ROOT);
            if (!value.contains("authlib-injector") && !value.contains("authlibinjector") && !value.contains("yggdrasil") && !value.contains("littleskin") && !value.contains("ely.by")) continue;
            return true;
        }
        return false;
    }

    private void session() {
        Minecraft mc = Minecraft.func_71410_x();
        String token = mc.func_110432_I().func_148254_d();
        UUID id = FFDFriendsService.profileId(mc.func_110432_I().func_148255_b());
        if (Objects.equals(this.account, id) && Objects.equals(this.sessionToken, token)) {
            return;
        }
        ++this.generation;
        FFDFriendsService old = this.service;
        this.service = null;
        if (old != null) {
            old.close();
        }
        this.executor.getQueue().clear();
        this.account = id;
        this.sessionToken = token;
        this.data = FFDFriendsService.Data.empty();
        this.presence = Collections.emptyMap();
        this.busy = false;
        this.ready = false;
        this.actionError = null;
        this.failures = 0;
        this.retryNotBefore = 0L;
        this.nextPresence = 0L;
        this.nextRefresh = 0L;
        this.lastRefresh = 0L;
        this.lastPresence = null;
        this.reportOffline = false;
        this.error = token == null || token.isEmpty() || "0".equals(token) || id == null || this.customAuthentication() ? FFDFriendsService.Error.OFFLINE_SESSION : null;
        ++this.revision;
    }

    public void open(GuiScreen parent) {
        this.session();
        Minecraft mc = Minecraft.func_71410_x();
        if (this.error == FFDFriendsService.Error.OFFLINE_SESSION || FFDFriendsPreferences.allowed(this.account)) {
            mc.func_147108_a((GuiScreen)new FFDGuiFriends(parent));
            this.refresh();
            return;
        }
        UUID selected = this.account;
        mc.func_147108_a((GuiScreen)new GuiYesNo((accepted, id) -> {
            this.session();
            if (accepted && selected != null && selected.equals(this.account)) {
                FFDFriendsPreferences.allow(this.account, true);
                mc.func_147108_a((GuiScreen)new FFDGuiFriends(parent));
                this.refresh();
            } else {
                mc.func_147108_a(parent);
            }
        }, I18n.func_135052_a((String)"ffd.friends.connect.title", (Object[])new Object[0]), I18n.func_135052_a((String)"ffd.friends.connect.message", (Object[])new Object[0]), I18n.func_135052_a((String)"ffd.friends.connect.proceed", (Object[])new Object[0]), I18n.func_135052_a((String)"gui.cancel", (Object[])new Object[0]), 0));
    }

    public void refresh() {
        this.session();
        if (this.error == FFDFriendsService.Error.OFFLINE_SESSION || !FFDFriendsPreferences.allowed(this.account)) {
            return;
        }
        long now = System.currentTimeMillis();
        if (!this.busy && now >= this.retryNotBefore && now - this.lastRefresh >= 10000L) {
            this.nextRefresh = 0L;
        }
    }

    private FFDFriendsService service() {
        if (this.service == null) {
            this.service = new FFDFriendsService(this.sessionToken, this.account, Minecraft.func_71410_x().func_110437_J());
        }
        return this.service;
    }

    @SubscribeEvent
    public void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || ++this.tick % 20 != 0) {
            return;
        }
        this.session();
        if (this.error == FFDFriendsService.Error.OFFLINE_SESSION || !FFDFriendsPreferences.allowed(this.account) || this.busy) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now >= this.nextRefresh) {
            this.lastRefresh = now;
            this.submit(FFDFriendsService::read, this::apply, true);
        } else if (this.ready && this.data.enabled && !this.data.friends.isEmpty() && now >= this.nextPresence) {
            String state = this.publicPresence();
            this.submit(current -> current.presence(state), values -> {
                this.presence = values;
                this.lastPresence = state;
                this.reportOffline = !state.equals("OFFLINE");
                this.nextPresence = System.currentTimeMillis() + Math.max(60000L, this.service().presencePollMillis());
                ++this.revision;
            });
        }
    }

    private String publicPresence() {
        int sharing = FFDFriendsPreferences.sharing();
        if (sharing == 0) {
            return "OFFLINE";
        }
        if (sharing == 1) {
            return "ONLINE";
        }
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.func_71401_C() != null) {
            return mc.func_71401_C().func_71344_c() ? "PLAYING_HOSTED_SERVER" : "PLAYING_OFFLINE";
        }
        if (mc.field_71441_e != null && mc.func_181540_al()) {
            return "PLAYING_REALMS";
        }
        if (mc.field_71441_e != null && mc.func_147104_D() != null) {
            return "PLAYING_SERVER";
        }
        return "ONLINE";
    }

    public void presenceChanged() {
        this.nextPresence = 0L;
    }

    private void apply(FFDFriendsService.Data updated) {
        if (this.ready && FFDFriendsPreferences.notifications()) {
            this.notifyAdded(this.data.friends, updated.friends, "gui.friends.toast.friend_added.message");
            this.notifyAdded(this.data.incoming, updated.incoming, "gui.friends.toast.request_received.message");
        }
        boolean newlyEnabled = !this.data.enabled && updated.enabled;
        boolean firstFriends = this.data.friends.isEmpty() && !updated.friends.isEmpty();
        this.data = updated;
        this.ready = true;
        this.failures = 0;
        this.error = null;
        this.actionError = null;
        this.retryNotBefore = 0L;
        long interval = Minecraft.func_71410_x().field_71462_r instanceof FFDGuiFriends ? 60000L : 300000L;
        this.nextRefresh = System.currentTimeMillis() + Math.max(interval, this.service().pollMillis());
        if (!this.data.enabled) {
            this.presence = Collections.emptyMap();
            this.nextPresence = Long.MAX_VALUE;
            this.reportOffline = false;
        } else if (newlyEnabled || firstFriends || this.lastPresence == null) {
            this.nextPresence = 0L;
        }
        ++this.revision;
    }

    private void notifyAdded(List<FFDFriendsService.Friend> previous, List<FFDFriendsService.Friend> next, String key) {
        HashSet<UUID> ids = new HashSet<UUID>();
        for (FFDFriendsService.Friend friend : previous) {
            ids.add(friend.id);
        }
        int shown = 0;
        for (FFDFriendsService.Friend friend : next) {
            if (ids.contains(friend.id) || shown++ >= 3) continue;
            Minecraft.func_71410_x().func_193033_an().func_192988_a((IToast)new FFDFriendToast(key, friend.name));
        }
    }

    public void change(UUID id, String name, boolean add, Consumer<Boolean> completed) {
        this.session();
        if (!this.canAct() || !this.data.enabled) {
            return;
        }
        this.submit(current -> current.change(id, name, add), result -> {
            this.apply((FFDFriendsService.Data)result);
            if (completed != null) {
                completed.accept(true);
            }
        });
    }

    public void settings(boolean enabled, boolean allowRequests) {
        this.session();
        if (!this.canAct()) {
            return;
        }
        boolean wasEnabled = this.data.enabled;
        this.submit(current -> {
            if (wasEnabled && !enabled && !this.data.friends.isEmpty()) {
                try {
                    current.presence("OFFLINE");
                }
                catch (FFDFriendsService.Failure failure) {
                    // empty catch block
                }
            }
            return current.settings(enabled, allowRequests);
        }, result -> {
            this.lastPresence = null;
            this.apply((FFDFriendsService.Data)result);
        });
    }

    public void disconnect() {
        FFDFriendsPreferences.allow(this.account, false);
        FFDFriendsService current = this.service;
        boolean offline = this.ready && this.data.enabled && !this.data.friends.isEmpty();
        ++this.generation;
        this.service = null;
        this.reportOffline = false;
        this.ready = false;
        this.busy = false;
        this.data = FFDFriendsService.Data.empty();
        this.presence = Collections.emptyMap();
        this.error = null;
        this.actionError = null;
        ++this.revision;
        this.executor.getQueue().clear();
        if (current != null) {
            try {
                this.executor.execute(() -> {
                    try {
                        if (offline) {
                            current.presence("OFFLINE");
                        }
                    }
                    catch (FFDFriendsService.Failure failure) {
                    }
                    finally {
                        current.close();
                    }
                });
            }
            catch (RejectedExecutionException ignored) {
                current.close();
            }
        }
    }

    private <T> void submit(Operation<T> task, Consumer<T> complete) {
        this.submit(task, complete, false);
    }

    private <T> void submit(Operation<T> task, Consumer<T> complete, boolean reading) {
        if (this.busy) {
            return;
        }
        FFDFriendsService selected = this.service();
        int expected = this.generation;
        this.busy = true;
        try {
            this.executor.execute(() -> {
                Object result = null;
                FFDFriendsService.Failure failure = null;
                try {
                    result = task.run(selected);
                }
                catch (FFDFriendsService.Failure problem) {
                    failure = problem;
                }
                catch (RuntimeException problem) {
                    failure = new FFDFriendsService.Failure(FFDFriendsService.Error.INVALID_RESPONSE);
                }
                Object value = result;
                FFDFriendsService.Failure problem = failure;
                Minecraft.func_71410_x().func_152344_a(() -> {
                    this.session();
                    if (this.generation != expected || this.service != selected) {
                        return;
                    }
                    this.busy = false;
                    if (problem == null) {
                        this.error = null;
                        this.actionError = null;
                        complete.accept(value);
                    } else {
                        if (reading || problem.error == FFDFriendsService.Error.UNAUTHORIZED || problem.error == FFDFriendsService.Error.PROFILE_MISMATCH || problem.error == FFDFriendsService.Error.UNSAFE_ENDPOINT) {
                            this.error = problem.error;
                        } else {
                            this.actionError = problem.error;
                        }
                        long backoff = Math.max(problem.retryMillis, Math.min(300000L, 30000L << Math.min(4, this.failures++)));
                        this.nextRefresh = this.nextPresence = System.currentTimeMillis() + backoff;
                        if (problem.error == FFDFriendsService.Error.RATE_LIMITED) {
                            this.retryNotBefore = this.nextRefresh;
                        }
                        if (problem.error == FFDFriendsService.Error.UNAUTHORIZED || problem.error == FFDFriendsService.Error.PROFILE_MISMATCH) {
                            this.nextPresence = Long.MAX_VALUE;
                            this.nextRefresh = Long.MAX_VALUE;
                        }
                        ++this.revision;
                    }
                });
            });
        }
        catch (RejectedExecutionException rejected) {
            this.busy = false;
            this.error = FFDFriendsService.Error.UNAVAILABLE;
            this.nextRefresh = this.nextPresence = System.currentTimeMillis() + 60000L;
            ++this.revision;
        }
    }

    private static interface Operation<T> {
        public T run(FFDFriendsService var1) throws FFDFriendsService.Failure;
    }
}

