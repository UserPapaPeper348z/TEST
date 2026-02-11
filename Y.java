/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;

public final class y {
    private final /* synthetic */ int C;
    private final /* synthetic */ long i;
    private final /* synthetic */ Set J;
    private volatile /* synthetic */ long j;

    public /* synthetic */ int hashCode() {
        return (Integer)Ia.A(537, new Object[]{this});
    }

    public /* synthetic */ boolean equals(Object object) {
        return (Boolean)Ia.A(538, new Object[]{this, object});
    }

    public /* synthetic */ void c(@Nonnull UUID uUID) {
        Ia.A(539, new Object[]{this, uUID});
    }

    public /* synthetic */ int c() {
        return (Integer)Ia.A(540, new Object[]{this});
    }

    public /* synthetic */ boolean d() {
        return (Boolean)Ia.A(541, new Object[]{this});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(542, new Object[]{this, uUID});
    }

    public /* synthetic */ long c() {
        return (Long)Ia.A(543, new Object[]{this});
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ y(int n2, long l2) {
        void a2;
        y a3;
        int a4 = n2;
        y y2 = a3 = this;
        a3.J = ConcurrentHashMap.newKeySet();
        a3.C = a4;
        y2.i = a2;
        y2.j = a2;
    }

    public /* synthetic */ boolean A(long l2, long l3) {
        return (Boolean)Ia.A(544, new Object[]{this, l2, l3});
    }

    public /* synthetic */ int A() {
        return (Integer)Ia.A(545, new Object[]{this});
    }

    public /* synthetic */ void A(long l2) {
        Ia.A(546, new Object[]{this, l2});
    }

    public /* synthetic */ long A() {
        return (Long)Ia.A(547, new Object[]{this});
    }

    @Nonnull
    public /* synthetic */ Set A(@Nonnull UUID uUID) {
        return (Set)Ia.A(548, new Object[]{this, uUID});
    }

    public /* synthetic */ boolean A(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(549, new Object[]{this, uUID});
    }

    @Nonnull
    public /* synthetic */ Set A() {
        return (Set)Ia.A(550, new Object[]{this});
    }

    public /* synthetic */ long A(long l2) {
        return (Long)Ia.A(551, new Object[]{this, l2});
    }

    public /* synthetic */ boolean c() {
        return (Boolean)Ia.A(552, new Object[]{this});
    }

    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(553, new Object[]{this});
    }
}

