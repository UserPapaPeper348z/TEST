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

public final class ha {
    private final /* synthetic */ BlockShieldPlugin J;
    private final /* synthetic */ Map j;

    public /* synthetic */ void A() {
        Ia.A(618, new Object[]{this});
    }

    public /* synthetic */ void A(@Nonnull Player player, @Nonnull Ta ta2) {
        Ia.A(619, new Object[]{this, player, ta2});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(620, new Object[]{this, uUID});
    }

    public /* synthetic */ ha(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        ha ha2 = object;
        Object object = blockShieldPlugin;
        ha a2 = ha2;
        ha ha3 = a2;
        a2.j = new ConcurrentHashMap();
        a2.J = object;
    }
}

