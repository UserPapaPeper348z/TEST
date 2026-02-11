/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.server.core.entity.entities.Player;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class S {
    private final /* synthetic */ Map i;
    private static /* synthetic */ S J;
    private /* synthetic */ BlockShieldPlugin j;

    public /* synthetic */ int A(@Nonnull UUID uUID) {
        return (Integer)Ia.A(382, new Object[]{this, uUID});
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull String string, @Nonnull String string2) {
        return (Boolean)Ia.A(383, new Object[]{this, player, string, string2});
    }

    public /* synthetic */ void A(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        Ia.A(384, new Object[]{this, blockShieldPlugin});
    }

    public /* synthetic */ boolean A(@Nonnull UUID uUID, @Nullable String string, @Nullable Player player, @Nonnull String string2, @Nonnull String string3) {
        return (Boolean)Ia.A(385, new Object[]{this, uUID, string, player, string2, string3});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(386, new Object[]{this, uUID});
    }

    private static /* synthetic */ Y A(UUID uUID) {
        return (Y)Ia.A(387, new Object[]{uUID});
    }

    private /* synthetic */ void A(UUID uUID, String string, String string2, String string3, int n2, int n3) {
        Ia.A(388, new Object[]{this, uUID, string, string2, string3, n2, n3});
    }

    private /* synthetic */ S() {
        S a2;
        S s2 = a2;
        s2.i = new ConcurrentHashMap();
    }

    public static /* synthetic */ S A() {
        return (S)Ia.A(389, new Object[0]);
    }

    @Nullable
    private /* synthetic */ String A(@Nonnull Player player) {
        return (String)Ia.A(390, new Object[]{this, player});
    }
}

