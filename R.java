/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import com.blockshield.BlockShieldPlugin;
import java.io.File;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nonnull;

public final class r {
    private static final /* synthetic */ long I = 30000L;
    private static final /* synthetic */ String e = "/api/plugin/integrity";
    private final /* synthetic */ AtomicLong D;
    private final /* synthetic */ AtomicBoolean L;
    private final /* synthetic */ BlockShieldPlugin K;
    private final /* synthetic */ ScheduledExecutorService f;
    private /* synthetic */ String G;
    private /* synthetic */ String C;
    private volatile /* synthetic */ String i;
    private volatile /* synthetic */ boolean J;
    private volatile /* synthetic */ boolean j;

    private /* synthetic */ String[] c(String string) {
        return (String[])Ia.A(419, new Object[]{this, string});
    }

    private /* synthetic */ void d(@Nonnull String string) {
        Ia.A(420, new Object[]{this, string});
    }

    public /* synthetic */ long A() {
        return (Long)Ia.A(421, new Object[]{this});
    }

    private /* synthetic */ void c(String string, String string2) {
        Ia.A(422, new Object[]{this, string, string2});
    }

    public /* synthetic */ r(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        r a2;
        r r2 = object;
        Object object = blockShieldPlugin;
        r r3 = a2 = r2;
        r r4 = a2;
        r r5 = a2;
        a2.L = new AtomicBoolean(5 >> 3);
        r r6 = a2;
        r5.D = new AtomicLong(0L);
        r4.J = 3 ^ 3;
        r4.i = null;
        r3.j = 2 & 5;
        r3.K = object;
        r3.f = Executors.newSingleThreadScheduledExecutor(runnable -> (Thread)Ia.A(441, new Object[]{runnable}));
    }

    private /* synthetic */ boolean d(String string) {
        return (Boolean)Ia.A(423, new Object[]{this, string});
    }

    private /* synthetic */ String[] A(@Nonnull String string) {
        return (String[])Ia.A(424, new Object[]{this, string});
    }

    private /* synthetic */ void c(String string) {
        Ia.A(425, new Object[]{this, string});
    }

    private /* synthetic */ void A(File file, List list, int n2) {
        Ia.A(426, new Object[]{this, file, list, n2});
    }

    public /* synthetic */ boolean c(@Nonnull String string) {
        return (Boolean)Ia.A(427, new Object[]{this, string});
    }

    private /* synthetic */ void G() {
        Ia.A(428, new Object[]{this});
    }

    public /* synthetic */ boolean d() {
        return (Boolean)Ia.A(429, new Object[]{this});
    }

    private /* synthetic */ void d() {
        Ia.A(430, new Object[]{this});
    }

    public /* synthetic */ boolean c() {
        return (Boolean)Ia.A(431, new Object[]{this});
    }

    private /* synthetic */ String c(@Nonnull String string) {
        return (String)Ia.A(432, new Object[]{this, string});
    }

    public /* synthetic */ String d() {
        return (String)Ia.A(433, new Object[]{this});
    }

    public /* synthetic */ String c() {
        return (String)Ia.A(434, new Object[]{this});
    }

    private /* synthetic */ boolean A(@Nonnull String string) {
        return (Boolean)Ia.A(435, new Object[]{this, string});
    }

    private /* synthetic */ void A(@Nonnull String string) {
        Ia.A(436, new Object[]{this, string});
    }

    private /* synthetic */ String A(String string) {
        return (String)Ia.A(437, new Object[]{this, string});
    }

    public /* synthetic */ void c() {
        Ia.A(438, new Object[]{this});
    }

    private /* synthetic */ void A(@Nonnull String string, @Nonnull String string2) {
        Ia.A(439, new Object[]{this, string, string2});
    }

    public /* synthetic */ void A() {
        Ia.A(440, new Object[]{this});
    }

    public /* synthetic */ String A() {
        return (String)Ia.A(442, new Object[]{this});
    }

    private /* synthetic */ boolean A() {
        return (Boolean)Ia.A(443, new Object[]{this});
    }
}

