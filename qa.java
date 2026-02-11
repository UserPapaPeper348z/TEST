/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.server.core.universe.world.World
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.server.core.universe.world.World;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class Qa {
    private /* synthetic */ ScheduledFuture A;
    private /* synthetic */ double B;
    private /* synthetic */ int H;
    private final /* synthetic */ Object b;
    private volatile /* synthetic */ boolean h;
    private /* synthetic */ long a;
    private /* synthetic */ double F;
    private final /* synthetic */ Map g;
    private final /* synthetic */ Map d;
    private final /* synthetic */ BlockShieldPlugin k;
    private static /* synthetic */ Qa I;
    private /* synthetic */ int e;
    private /* synthetic */ long D;
    private /* synthetic */ double L;
    private /* synthetic */ ScheduledExecutorService K;
    private final /* synthetic */ Map f;
    private /* synthetic */ boolean G;
    private /* synthetic */ double C;
    private /* synthetic */ boolean i;
    private final /* synthetic */ Map J;
    private /* synthetic */ ua j;

    private static /* synthetic */ Thread A(Runnable runnable) {
        return (Thread)Ia.A(827, new Object[]{runnable});
    }

    public /* synthetic */ void c(@Nonnull UUID uUID, @Nonnull UUID uUID2, @Nonnull World world, @Nonnull Vector3d vector3d, @Nonnull Vector3d vector3d2) {
        Ia.A(828, new Object[]{this, uUID, uUID2, world, vector3d, vector3d2});
    }

    private static /* synthetic */ List A(UUID uUID) {
        return (List)Ia.A(829, new Object[]{uUID});
    }

    public /* synthetic */ double G() {
        return (Double)Ia.A(830, new Object[]{this});
    }

    public /* synthetic */ int A() {
        return (Integer)Ia.A(831, new Object[]{this});
    }

    public /* synthetic */ void G(double d2) {
        Ia.A(832, new Object[]{this, d2});
    }

    private /* synthetic */ void A(@Nonnull UUID uUID, @Nonnull UUID uUID2, @Nonnull World world, @Nonnull Vector3d vector3d, @Nonnull Vector3d vector3d2) {
        Ia.A(833, new Object[]{this, uUID, uUID2, world, vector3d, vector3d2});
    }

    public /* synthetic */ void c(long l2) {
        Ia.A(834, new Object[]{this, l2});
    }

    public /* synthetic */ void A(long l2) {
        Ia.A(835, new Object[]{this, l2});
    }

    public /* synthetic */ void A(@Nonnull ua ua2) {
        Ia.A(836, new Object[]{this, ua2});
    }

    public /* synthetic */ double d() {
        return (Double)Ia.A(837, new Object[]{this});
    }

    private /* synthetic */ void A(@Nonnull UUID uUID, @Nonnull UUID uUID2, @Nonnull Vector3d vector3d, @Nonnull Vector3d vector3d2) {
        Ia.A(838, new Object[]{this, uUID, uUID2, vector3d, vector3d2});
    }

    private /* synthetic */ void A(@Nonnull UUID uUID, @Nonnull String string) {
        Ia.A(839, new Object[]{this, uUID, string});
    }

    public /* synthetic */ void A(int n2) {
        Ia.A(840, new Object[]{this, n2});
    }

    public /* synthetic */ void c(boolean bl) {
        Ia.A(841, new Object[]{this, bl});
    }

    public /* synthetic */ double c() {
        return (Double)Ia.A(842, new Object[]{this});
    }

    public /* synthetic */ long c() {
        return (Long)Ia.A(843, new Object[]{this});
    }

    private /* synthetic */ void G() {
        Ia.A(844, new Object[]{this});
    }

    public /* synthetic */ void c(@Nonnull UUID uUID) {
        Ia.A(845, new Object[]{this, uUID});
    }

    private /* synthetic */ void A(List list, String string, UUID uUID, UUID uUID2, Vector3d vector3d, int n2, Vector3d vector3d2, za za2) {
        Ia.A(846, new Object[]{this, list, string, uUID, uUID2, vector3d, n2, vector3d2, za2});
    }

    public /* synthetic */ boolean c() {
        return (Boolean)Ia.A(847, new Object[]{this});
    }

    public /* synthetic */ void d(double d2) {
        Ia.A(848, new Object[]{this, d2});
    }

    public /* synthetic */ double A() {
        return (Double)Ia.A(849, new Object[]{this});
    }

    public /* synthetic */ Qa(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        Qa a2;
        Qa qa2 = object;
        Object object = blockShieldPlugin;
        Qa qa3 = a2 = qa2;
        Qa qa4 = a2;
        Qa qa5 = a2;
        Qa qa6 = a2;
        Qa qa7 = a2;
        Qa qa8 = a2;
        a2.g = new ConcurrentHashMap();
        Qa qa9 = a2;
        qa8.J = new ConcurrentHashMap();
        Qa qa10 = a2;
        a2.d = new ConcurrentHashMap();
        Qa qa11 = a2;
        a2.f = new ConcurrentHashMap();
        qa7.i = 3 >> 1;
        qa7.e = --2;
        qa6.a = 3000L;
        qa6.D = 60000L;
        qa5.F = 0.4;
        qa5.L = 0.2;
        qa4.C = 1.2;
        qa4.B = 0.3;
        qa3.G = 5 >> 2;
        qa3.h = 5 >> 3;
        Qa qa12 = a2;
        qa3.b = new Object();
        a2.H = qa3.h;
        a2.k = object;
        I = a2;
    }

    public static /* synthetic */ Qa A() {
        return I;
    }

    public /* synthetic */ void c(double d2) {
        Ia.A(850, new Object[]{this, d2});
    }

    private /* synthetic */ void d() {
        Ia.A(851, new Object[]{this});
    }

    public /* synthetic */ void A(double d2) {
        Ia.A(852, new Object[]{this, d2});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(853, new Object[]{this, uUID});
    }

    private /* synthetic */ void c() {
        Ia.A(854, new Object[]{this});
    }

    public /* synthetic */ void A(@Nonnull String string, @Nonnull UUID uUID, @Nonnull Vector3d vector3d, int n2) {
        Ia.A(855, new Object[]{this, string, uUID, vector3d, n2});
    }

    public /* synthetic */ void A(boolean bl) {
        Ia.A(856, new Object[]{this, bl});
    }

    public /* synthetic */ void A() {
        Ia.A(857, new Object[]{this});
    }

    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(858, new Object[]{this});
    }

    public /* synthetic */ long A() {
        return (Long)Ia.A(859, new Object[]{this});
    }

    @Nullable
    private /* synthetic */ Vector3d A(@Nonnull UUID uUID) {
        return (Vector3d)Ia.A(860, new Object[]{this, uUID});
    }
}

