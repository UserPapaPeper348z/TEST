/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 */
import com.hypixel.hytale.math.vector.Vector3d;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;

public final class od {
    private static final /* synthetic */ long f = 50L;
    private static final /* synthetic */ double G = 4.5;
    private static final /* synthetic */ double C = 3.0;
    private static final /* synthetic */ long i = 100L;
    private static final /* synthetic */ double J = 0.5;
    private final /* synthetic */ ConcurrentHashMap j;

    public /* synthetic */ int c(@Nonnull UUID uUID) {
        return (Integer)Ia.A(1672, new Object[]{this, uUID});
    }

    public /* synthetic */ void c(@Nonnull UUID uUID) {
        Ia.A(1673, new Object[]{this, uUID});
    }

    private static /* synthetic */ Xc c(UUID uUID) {
        return (Xc)Ia.A(1674, new Object[]{uUID});
    }

    private /* synthetic */ double A(Vector3d vector3d, Vector3d vector3d2) {
        return (Double)Ia.A(1675, new Object[]{this, vector3d, vector3d2});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID, @Nonnull Vector3d vector3d, long l2) {
        Ia.A(1676, new Object[]{this, uUID, vector3d, l2});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(1677, new Object[]{this, uUID});
    }

    public /* synthetic */ hd A(@Nonnull UUID uUID, @Nonnull Vector3d vector3d, @Nonnull Vector3d vector3d2, long l2, double d2) {
        return (hd)((Object)Ia.A(1678, new Object[]{this, uUID, vector3d, vector3d2, l2, d2}));
    }

    private static /* synthetic */ Xc A(UUID uUID) {
        return (Xc)Ia.A(1679, new Object[]{uUID});
    }

    public /* synthetic */ int A(@Nonnull UUID uUID) {
        return (Integer)Ia.A(1680, new Object[]{this, uUID});
    }

    public /* synthetic */ od() {
        od a2;
        od od2 = a2;
        od2.j = new ConcurrentHashMap();
    }
}

