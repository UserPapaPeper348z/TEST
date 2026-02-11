/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.component.ArchetypeChunk
 *  com.hypixel.hytale.component.CommandBuffer
 *  com.hypixel.hytale.component.Store
 *  com.hypixel.hytale.component.dependency.Order
 *  com.hypixel.hytale.component.dependency.SystemDependency
 *  com.hypixel.hytale.component.query.Query
 *  com.hypixel.hytale.component.system.tick.EntityTickingSystem
 *  com.hypixel.hytale.logger.HytaleLogger
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.protocol.MovementStates
 *  com.hypixel.hytale.server.core.entity.entities.Player
 *  com.hypixel.hytale.server.core.entity.entities.player.movement.MovementManager
 *  com.hypixel.hytale.server.core.modules.entity.component.HeadRotation
 *  com.hypixel.hytale.server.core.modules.entity.player.PlayerSystems$ProcessPlayerInput
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.dependency.Order;
import com.hypixel.hytale.component.dependency.SystemDependency;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.tick.EntityTickingSystem;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.MovementStates;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.movement.MovementManager;
import com.hypixel.hytale.server.core.modules.entity.component.HeadRotation;
import com.hypixel.hytale.server.core.modules.entity.player.PlayerSystems;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;

public final class Fa
extends EntityTickingSystem {
    private static /* synthetic */ long e;
    private volatile /* synthetic */ long D;
    private final /* synthetic */ BlockShieldPlugin L;
    @Nonnull
    private final /* synthetic */ Query K;
    private static /* synthetic */ long f;
    private final /* synthetic */ Set G;
    private static final /* synthetic */ long C = 60000L;
    private final /* synthetic */ Set i;
    private final /* synthetic */ Set J;
    private static final /* synthetic */ HytaleLogger j;

    private /* synthetic */ void A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, @Nonnull MovementStates movementStates, float f2, @Nonnull CommandBuffer commandBuffer) {
        Ia.A(607, new Object[]{this, player, ta2, vector3d, movementStates, Float.valueOf(f2), commandBuffer});
    }

    private /* synthetic */ boolean A(@Nonnull Vector3d vector3d) {
        return (Boolean)Ia.A(608, new Object[]{this, vector3d});
    }

    private /* synthetic */ void A(@Nonnull Player player, @Nonnull Ta ta2) {
        Ia.A(609, new Object[]{this, player, ta2});
    }

    private /* synthetic */ void A() {
        Ia.A(610, new Object[]{this});
    }

    @Nonnull
    public /* synthetic */ Query getQuery() {
        return (Query)Ia.A(611, new Object[]{this});
    }

    private /* synthetic */ void A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, @Nonnull MovementStates movementStates, @Nonnull MovementManager movementManager, float f2, @Nonnull CommandBuffer commandBuffer) {
        Ia.A(612, new Object[]{this, player, ta2, vector3d, movementStates, movementManager, Float.valueOf(f2), commandBuffer});
    }

    public /* synthetic */ Fa(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        Fa a2;
        Fa fa2 = object;
        Object object = blockShieldPlugin;
        Fa fa3 = a2 = fa2;
        a2.G = ConcurrentHashMap.newKeySet();
        a2.J = ConcurrentHashMap.newKeySet();
        fa3.D = -1L;
        Query[] queryArray = new Query[--1];
        queryArray[5 >> 3] = Player.getComponentType();
        fa3.K = Query.and((Query[])queryArray);
        Fa fa4 = a2;
        Fa fa5 = a2;
        fa4.i = Set.of((Object)new SystemDependency(Order.BEFORE, PlayerSystems.ProcessPlayerInput.class));
        fa4.L = object;
    }

    private /* synthetic */ void A(@Nonnull Player player, @Nonnull UUID uUID, String string, @Nonnull Vector3d vector3d, @Nonnull Ta ta2) {
        Ia.A(613, new Object[]{this, player, uUID, string, vector3d, ta2});
    }

    private /* synthetic */ void A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull MovementStates movementStates) {
        Ia.A(614, new Object[]{this, player, ta2, movementStates});
    }

    public /* synthetic */ void tick(float f2, int n2, @Nonnull ArchetypeChunk archetypeChunk, @Nonnull Store store, @Nonnull CommandBuffer commandBuffer) {
        Ia.A(615, new Object[]{this, Float.valueOf(f2), n2, archetypeChunk, store, commandBuffer});
    }

    private /* synthetic */ void A(@Nonnull Ta ta2, @Nonnull HeadRotation headRotation) {
        Ia.A(616, new Object[]{this, ta2, headRotation});
    }

    static {
        j = HytaleLogger.forEnclosingClass();
        e = 0L;
        f = 0L;
    }

    @Nonnull
    public /* synthetic */ Set getDependencies() {
        return (Set)Ia.A(617, new Object[]{this});
    }
}

