/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.shape.Box
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.protocol.MovementStates
 *  com.hypixel.hytale.server.core.entity.entities.Player
 *  com.hypixel.hytale.server.core.modules.collision.CollisionModule
 *  com.hypixel.hytale.server.core.universe.world.World
 *  com.hypixel.hytale.server.core.universe.world.storage.ChunkStore
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.shape.Box;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.MovementStates;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.collision.CollisionModule;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class aC
extends B {
    private static final /* synthetic */ double f = 0.6;
    private static final /* synthetic */ double G = 1.8;
    private /* synthetic */ int C;
    private /* synthetic */ long i;
    private static final /* synthetic */ long J = 15000L;
    private static final /* synthetic */ long j = 500L;

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ aC(@Nonnull BlockShieldPlugin object) {
        void a2;
        aC aC2 = object2;
        Object object2 = object;
        object = aC2;
        void v1 = a2;
        int[] nArray = new int[1 ^ 3];
        nArray[3 & 4] = 14343700;
        nArray[3 >> 1] = 393218;
        int[] nArray2 = new int[--2];
        nArray2[5 >> 3] = 11825635;
        nArray2[5 >> 2] = 3 & 4;
        int[] nArray3 = new int[--3];
        nArray3[3 & 4] = 192502999;
        nArray3[--1] = 12041489;
        nArray3[5 >> 1] = 1638404;
        int[] nArray4 = new int[--3];
        nArray4[3 ^ 3] = -76866061;
        nArray4[2 ^ 3] = 0x67DF & 0x5FFF;
        nArray4[1 ^ 3] = 3 ^ 3;
        int[] nArray5 = new int[--3];
        nArray5[5 >> 3] = 1169518618;
        nArray5[5 >> 2] = 37976;
        nArray5[--2] = 2 & 5;
        int[] nArray6 = new int[--3];
        nArray6[3 >> 2] = 1939832454;
        nArray6[--1] = 41064;
        nArray6[5 >> 1] = 3 >> 2;
        super((BlockShieldPlugin)((Object)object2), ba.A(nArray, nArray2, new int[5 >> 3], new int[3 >> 2], -1141163071, 0x66 & 0x1F), ba.A(nArray3, nArray4, nArray5, nArray6, -47253428, 0x7B & 0x1D));
        v1.i = 0L;
        v1.C = 3 ^ 3;
    }

    private /* synthetic */ Nc A() {
        return (Nc)Ia.A(1547, new Object[]{this});
    }

    private /* synthetic */ boolean A(@Nonnull ChunkStore chunkStore, int n2, int n3, int n4) {
        return (Boolean)Ia.A(1548, new Object[]{this, chunkStore, n2, n3, n4});
    }

    private /* synthetic */ boolean A(@Nonnull Player player) {
        return (Boolean)Ia.A(1549, new Object[]{this, player});
    }

    @Nullable
    private /* synthetic */ CollisionModule A() {
        return (CollisionModule)Ia.A(1550, new Object[]{this});
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, @Nonnull MovementStates movementStates, float f2) {
        return (Boolean)Ia.A(1551, new Object[]{this, player, ta2, vector3d, movementStates, Float.valueOf(f2)});
    }

    private /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull String string) {
        return (Boolean)Ia.A(1552, new Object[]{this, player, ta2, string});
    }

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1553, new Object[]{this});
    }

    private /* synthetic */ double A(@Nonnull Vector3d vector3d, @Nonnull Box box, @Nonnull World world, @Nonnull CollisionModule collisionModule) {
        return (Double)Ia.A(1554, new Object[]{this, vector3d, box, world, collisionModule});
    }

    private /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Vector3d vector3d) {
        return (Boolean)Ia.A(1555, new Object[]{this, player, vector3d});
    }

    @Nullable
    private /* synthetic */ World A(@Nonnull Player player) {
        return (World)Ia.A(1556, new Object[]{this, player});
    }

    private /* synthetic */ void c(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d) {
        Ia.A(1557, new Object[]{this, player, ta2, vector3d});
    }
}

