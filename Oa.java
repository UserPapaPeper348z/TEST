/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class oa {
    private final /* synthetic */ Map C;
    private /* synthetic */ AC i;
    private static final /* synthetic */ long J = 5000L;
    private final /* synthetic */ Map j;

    public /* synthetic */ void A() {
        Ia.A(861, new Object[]{this});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(862, new Object[]{this, uUID});
    }

    public /* synthetic */ boolean A(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(863, new Object[]{this, uUID});
    }

    @Nullable
    public /* synthetic */ Ta c(@Nonnull UUID uUID) {
        return (Ta)Ia.A(864, new Object[]{this, uUID});
    }

    @Nonnull
    public /* synthetic */ Iterable A() {
        return (Iterable)Ia.A(865, new Object[]{this});
    }

    public /* synthetic */ int A() {
        return (Integer)Ia.A(866, new Object[]{this});
    }

    public /* synthetic */ void A(@Nonnull AC aC2) {
        Ia.A(867, new Object[]{this, aC2});
    }

    public /* synthetic */ oa() {
        oa a2;
        oa oa2 = a2;
        a2.C = new ConcurrentHashMap();
        oa oa3 = a2;
        oa2.j = new ConcurrentHashMap();
    }

    @Nonnull
    public /* synthetic */ Ta A(@Nonnull UUID uUID) {
        return (Ta)Ia.A(868, new Object[]{this, uUID});
    }
}

