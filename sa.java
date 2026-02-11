/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.logger.HytaleLogger
 *  com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent
 *  com.hypixel.hytale.server.core.event.events.player.PlayerInteractEvent
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerInteractEvent;
import java.util.UUID;
import javax.annotation.Nonnull;

public final class Sa {
    private static final /* synthetic */ HytaleLogger J;
    private final /* synthetic */ BlockShieldPlugin j;

    public /* synthetic */ Sa(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        Sa sa2 = object;
        Object object = blockShieldPlugin;
        Sa a2 = sa2;
        a2.j = object;
    }

    public /* synthetic */ void A(@Nonnull PlayerInteractEvent playerInteractEvent) {
        Ia.A(771, new Object[]{this, playerInteractEvent});
    }

    public /* synthetic */ void A(@Nonnull xa xa2) {
        Ia.A(772, new Object[]{this, xa2});
    }

    public /* synthetic */ void A(@Nonnull va va2) {
        Ia.A(773, new Object[]{this, va2});
    }

    private /* synthetic */ void A(UUID uUID, String string, int n2, int n3, int n4) {
        Ia.A(774, new Object[]{this, uUID, string, n2, n3, n4});
    }

    public /* synthetic */ void A(@Nonnull Ya ya2) {
        Ia.A(775, new Object[]{this, ya2});
    }

    public /* synthetic */ void A(@Nonnull Pa pa2) {
        Ia.A(776, new Object[]{this, pa2});
    }

    public /* synthetic */ void A(@Nonnull qa qa2) {
        Ia.A(777, new Object[]{this, qa2});
    }

    public /* synthetic */ void A(@Nonnull BreakBlockEvent breakBlockEvent) {
        Ia.A(778, new Object[]{this, breakBlockEvent});
    }

    static {
        J = HytaleLogger.forEnclosingClass();
    }
}

