/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.protocol.MovementStates
 */
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.MovementStates;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;

public final class kc {
    private static final /* synthetic */ double G = 1.3;
    private static final /* synthetic */ int C = 8;
    private final /* synthetic */ ConcurrentHashMap i;
    private static final /* synthetic */ int J = 20;
    private static final /* synthetic */ long j = 1000L;

    public /* synthetic */ boolean A(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(1558, new Object[]{this, uUID});
    }

    private static /* synthetic */ JB c(UUID uUID) {
        return (JB)Ia.A(1559, new Object[]{uUID});
    }

    public /* synthetic */ kc() {
        kc a2;
        kc kc2 = a2;
        kc2.i = new ConcurrentHashMap();
    }

    public /* synthetic */ ec A(@Nonnull UUID uUID, @Nonnull Vector3d vector3d, long l2, @Nonnull MovementStates movementStates, double d2) {
        return (ec)((Object)Ia.A(1560, new Object[]{this, uUID, vector3d, l2, movementStates, d2}));
    }

    public /* synthetic */ JB A(@Nonnull UUID uUID) {
        return (JB)Ia.A(1561, new Object[]{this, uUID});
    }

    public /* synthetic */ void c(@Nonnull UUID uUID) {
        Ia.A(1562, new Object[]{this, uUID});
    }

    public /* synthetic */ double A(@Nonnull UUID uUID) {
        return (Double)Ia.A(1563, new Object[]{this, uUID});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(1564, new Object[]{this, uUID});
    }
}

