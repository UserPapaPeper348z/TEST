/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.server.core.entity.entities.Player;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class U {
    private volatile /* synthetic */ boolean D;
    private final /* synthetic */ m L;
    private final /* synthetic */ BlockShieldPlugin K;
    private final /* synthetic */ N f;
    private final /* synthetic */ G G;
    private final /* synthetic */ M C;
    private final /* synthetic */ Map i;
    private final /* synthetic */ T J;
    private final /* synthetic */ long j;

    public /* synthetic */ void G(UUID uUID) {
        Ia.A(170, new Object[]{this, uUID});
    }

    public /* synthetic */ boolean A(UUID uUID, double d2, double d3, double d4, float f2, float f3, UUID uUID2, String string, double d5, double d6, double d7, K k2) {
        return (Boolean)Ia.A(171, new Object[]{this, uUID, d2, d3, d4, Float.valueOf(f2), Float.valueOf(f3), uUID2, string, d5, d6, d7, k2});
    }

    public /* synthetic */ void c(String string) {
        Ia.A(172, new Object[]{this, string});
    }

    public /* synthetic */ m A() {
        return (m)Ia.A(173, new Object[]{this});
    }

    public /* synthetic */ boolean A(UUID uUID, UUID uUID2) {
        return (Boolean)Ia.A(174, new Object[]{this, uUID, uUID2});
    }

    public /* synthetic */ List A(UUID uUID, int n2, int n3, int n4) {
        return (List)Ia.A(175, new Object[]{this, uUID, n2, n3, n4});
    }

    public /* synthetic */ Set A() {
        return (Set)Ia.A(176, new Object[]{this});
    }

    public /* synthetic */ A A(UUID uUID) {
        return (A)Ia.A(177, new Object[]{this, uUID});
    }

    public /* synthetic */ T A() {
        return (T)Ia.A(178, new Object[]{this});
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ U(BlockShieldPlugin blockShieldPlugin, long l2) {
        void a2;
        U a3;
        BlockShieldPlugin a4 = blockShieldPlugin;
        U u2 = a3 = this;
        U u3 = a3;
        U u4 = a3;
        a3.D = 3 ^ 3;
        u4.K = a4;
        u4.j = a2;
        U u5 = a3;
        u3.J = new T();
        U u6 = a3;
        u5.i = new ConcurrentHashMap();
        U u7 = a3;
        u3.G = new G();
        U u8 = a3;
        u3.L = new m();
        U u9 = a3;
        u3.f = new N((long)a2);
        U u10 = a3;
        u3.C = new M(a4);
        u2.C.A(a3.L);
        u2.C.A(a3.f);
        u2.D = a4.A().e();
    }

    public /* synthetic */ boolean A(String string) {
        return (Boolean)Ia.A(179, new Object[]{this, string});
    }

    public /* synthetic */ void d(UUID uUID) {
        Ia.A(180, new Object[]{this, uUID});
    }

    public /* synthetic */ void A(UUID uUID, int n2, int n3) {
        Ia.A(181, new Object[]{this, uUID, n2, n3});
    }

    public /* synthetic */ String A(UUID uUID) {
        return (String)Ia.A(182, new Object[]{this, uUID});
    }

    public /* synthetic */ M A() {
        return (M)Ia.A(183, new Object[]{this});
    }

    public /* synthetic */ void A(UUID uUID, double d2, double d3, double d4, double d5, double d6, double d7) {
        Ia.A(184, new Object[]{this, uUID, d2, d3, d4, d5, d6, d7});
    }

    public /* synthetic */ void c(UUID uUID) {
        Ia.A(185, new Object[]{this, uUID});
    }

    public /* synthetic */ G A() {
        return (G)Ia.A(186, new Object[]{this});
    }

    public /* synthetic */ void A(boolean bl) {
        Ia.A(187, new Object[]{this, bl});
    }

    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(188, new Object[]{this});
    }

    public /* synthetic */ void A(int n2, int n3) {
        Ia.A(189, new Object[]{this, n2, n3});
    }

    public /* synthetic */ String A(UUID uUID, String string, int n2, int n3, int n4, K k2) {
        return (String)Ia.A(190, new Object[]{this, uUID, string, n2, n3, n4, k2});
    }

    public /* synthetic */ void A(String string) {
        Ia.A(191, new Object[]{this, string});
    }

    public /* synthetic */ void A(UUID uUID, double d2, double d3, double d4) {
        Ia.A(192, new Object[]{this, uUID, d2, d3, d4});
    }

    public /* synthetic */ boolean A(UUID uUID, int n2, int n3, int n4) {
        return (Boolean)Ia.A(193, new Object[]{this, uUID, n2, n3, n4});
    }

    public /* synthetic */ boolean A(UUID uUID, int n2, int n3, int n4, boolean bl) {
        return (Boolean)Ia.A(194, new Object[]{this, uUID, n2, n3, n4, bl});
    }

    public /* synthetic */ Set A(UUID uUID) {
        return (Set)Ia.A(195, new Object[]{this, uUID});
    }

    public /* synthetic */ double A(UUID uUID) {
        return (Double)Ia.A(196, new Object[]{this, uUID});
    }

    public /* synthetic */ void A(UUID uUID, int n2, int n3, I i2) {
        Ia.A(197, new Object[]{this, uUID, n2, n3, i2});
    }

    public /* synthetic */ boolean A(Player player, String string, int n2, int n3, int n4) {
        return (Boolean)Ia.A(198, new Object[]{this, player, string, n2, n3, n4});
    }

    public /* synthetic */ void A(Player player) {
        Ia.A(199, new Object[]{this, player});
    }

    public /* synthetic */ N A() {
        return (N)Ia.A(200, new Object[]{this});
    }

    public /* synthetic */ void A(UUID uUID) {
        Ia.A(201, new Object[]{this, uUID});
    }
}

