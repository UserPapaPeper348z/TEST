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
 *  com.hypixel.hytale.server.core.entity.entities.Player
 *  com.hypixel.hytale.server.core.modules.entity.component.TransformComponent
 *  com.hypixel.hytale.server.core.modules.entity.player.PlayerInput
 *  com.hypixel.hytale.server.core.modules.entity.player.PlayerInput$InputUpdate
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
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.component.TransformComponent;
import com.hypixel.hytale.server.core.modules.entity.player.PlayerInput;
import com.hypixel.hytale.server.core.modules.entity.player.PlayerSystems;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nonnull;

public final class x
extends EntityTickingSystem {
    private static final /* synthetic */ double e = 10.0;
    @Nonnull
    private final /* synthetic */ Query D;
    private static final /* synthetic */ int L = 3;
    private static final /* synthetic */ int K = 5;
    private final /* synthetic */ Set f;
    private final /* synthetic */ BlockShieldPlugin G;
    private final /* synthetic */ BA C;
    private final /* synthetic */ kc i;
    private static final /* synthetic */ double J = 20.0;
    private static final /* synthetic */ HytaleLogger j;

    @Nonnull
    public /* synthetic */ Query getQuery() {
        return (Query)Ia.A(402, new Object[]{this});
    }

    public /* synthetic */ void c(UUID uUID) {
        Ia.A(403, new Object[]{this, uUID});
    }

    private /* synthetic */ List A(List list) {
        return (List)Ia.A(404, new Object[]{this, list});
    }

    static {
        j = HytaleLogger.forEnclosingClass();
    }

    public /* synthetic */ kc A() {
        return (kc)Ia.A(405, new Object[]{this});
    }

    public /* synthetic */ void A(UUID uUID) {
        Ia.A(406, new Object[]{this, uUID});
    }

    private /* synthetic */ Vector3d A(PlayerInput.InputUpdate inputUpdate, Vector3d vector3d) {
        return (Vector3d)Ia.A(407, new Object[]{this, inputUpdate, vector3d});
    }

    @Nonnull
    public /* synthetic */ Set getDependencies() {
        return (Set)Ia.A(408, new Object[]{this});
    }

    public /* synthetic */ void tick(float f2, int n2, @Nonnull ArchetypeChunk archetypeChunk, @Nonnull Store store, @Nonnull CommandBuffer commandBuffer) {
        Ia.A(409, new Object[]{this, Float.valueOf(f2), n2, archetypeChunk, store, commandBuffer});
    }

    public /* synthetic */ BA A() {
        return (BA)Ia.A(410, new Object[]{this});
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ x(@Nonnull BlockShieldPlugin object) {
        void a2;
        x x2 = object2;
        Object object2 = object;
        object = x2;
        Query[] queryArray = new Query[--3];
        queryArray[3 & 4] = Player.getComponentType();
        queryArray[--1] = PlayerInput.getComponentType();
        queryArray[5 >> 1] = TransformComponent.getComponentType();
        a2.D = Query.and((Query[])queryArray);
        void v2 = a2;
        void v3 = a2;
        v2.f = Set.of((Object)new SystemDependency(Order.BEFORE, PlayerSystems.ProcessPlayerInput.class));
        v2.G = object2;
        void v4 = a2;
        v2.i = new kc();
        void v5 = a2;
        v4.C = new BA();
    }
}

