/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.hypixel.hytale.server.core.entity.entities.Player;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class Aa {
    private final /* synthetic */ Map J;
    private final /* synthetic */ Map j;

    @Nonnull
    private static /* synthetic */ String A(@Nonnull Object object, @Nonnull String string) {
        return (String)Ia.A(395, new Object[]{object, string});
    }

    @Nullable
    private static /* synthetic */ String A(@Nonnull Player player) {
        return (String)Ia.A(396, new Object[]{player});
    }

    public /* synthetic */ void A(@Nonnull Player player) {
        Ia.A(397, new Object[]{this, player});
    }

    public /* synthetic */ Aa() {
        Aa a2;
        Aa aa2 = a2;
        a2.J = new ConcurrentHashMap();
        Aa aa3 = a2;
        aa2.j = new ConcurrentHashMap();
    }

    public /* synthetic */ int A() {
        return (Integer)Ia.A(398, new Object[]{this});
    }

    @Nullable
    public /* synthetic */ UUID A(@Nonnull String string) {
        return (UUID)Ia.A(399, new Object[]{this, string});
    }

    @Nullable
    public /* synthetic */ String A(@Nonnull UUID uUID) {
        return (String)Ia.A(400, new Object[]{this, uUID});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(401, new Object[]{this, uUID});
    }
}

