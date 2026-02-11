/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.protocol.Direction
 */
import com.hypixel.hytale.protocol.Direction;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;

public final class vB {
    private static final /* synthetic */ double L = 0.001;
    private static final /* synthetic */ int K = 3;
    private static final /* synthetic */ double f = 60.0;
    private static final /* synthetic */ double G = 90.0;
    private static final /* synthetic */ double C = 120.0;
    private static final /* synthetic */ double i = 180.0;
    private static final /* synthetic */ double J = 90.0;
    private final /* synthetic */ ConcurrentHashMap j;

    private static /* synthetic */ Rd A(UUID uUID) {
        return (Rd)Ia.A(1583, new Object[]{uUID});
    }

    public /* synthetic */ boolean A(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(1584, new Object[]{this, uUID});
    }

    private static /* synthetic */ double A(double d2) {
        return (Double)Ia.A(1585, new Object[]{d2});
    }

    public /* synthetic */ boolean A(@Nonnull Direction direction, double d2, double d3) {
        return (Boolean)Ia.A(1586, new Object[]{this, direction, d2, d3});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(1587, new Object[]{this, uUID});
    }

    public /* synthetic */ rA A(@Nonnull UUID uUID, @Nonnull Direction direction, double d2) {
        return (rA)((Object)Ia.A(1588, new Object[]{this, uUID, direction, d2}));
    }

    public /* synthetic */ vB() {
        vB a2;
        vB vB2 = a2;
        vB2.j = new ConcurrentHashMap();
    }
}

