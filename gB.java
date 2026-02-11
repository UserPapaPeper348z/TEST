/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;

public final class gB {
    private /* synthetic */ long i;
    private final /* synthetic */ Map J;
    private /* synthetic */ int j;

    public /* synthetic */ gB() {
        gB a2;
        gB gB2 = a2;
        gB gB3 = a2;
        gB3.J = new ConcurrentHashMap();
        gB2.j = 3 & 4;
        gB2.i = 0L;
    }

    public /* synthetic */ int A() {
        return (Integer)Ia.A(228, new Object[]{this});
    }

    public /* synthetic */ int A(@Nonnull String string, int n2) {
        return (Integer)Ia.A(229, new Object[]{this, string, n2});
    }

    public /* synthetic */ void A(long l2, double d2) {
        Ia.A(230, new Object[]{this, l2, d2});
    }

    public /* synthetic */ long A() {
        return (Long)Ia.A(231, new Object[]{this});
    }

    public /* synthetic */ void A() {
        Ia.A(232, new Object[]{this});
    }

    public /* synthetic */ int A(@Nonnull String string) {
        return (Integer)Ia.A(233, new Object[]{this, string});
    }
}

