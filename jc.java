/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.protocol.MovementStates
 *  com.hypixel.hytale.server.core.entity.entities.Player
 *  com.hypixel.hytale.server.core.entity.entities.player.movement.MovementManager
 *  com.hypixel.hytale.server.core.universe.world.storage.ChunkStore
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.MovementStates;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.movement.MovementManager;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class jc
extends B {
    private static final /* synthetic */ double I = 0.08;
    private static final /* synthetic */ double e = 0.05;
    private static final /* synthetic */ double D = 12.0;
    private static final /* synthetic */ long L = 800L;
    private static final /* synthetic */ double K = 0.03;
    private static final /* synthetic */ long f = 3000L;
    private static final /* synthetic */ double G = 0.02;
    private static final /* synthetic */ double C = 0.15;
    private static final /* synthetic */ double i = 0.42;
    private static final /* synthetic */ int J = 25;
    private static final /* synthetic */ double j = -3.92;

    private /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull String string, @Nonnull String string2) {
        return (Boolean)Ia.A(1647, new Object[]{this, player, ta2, string, string2});
    }

    @Nullable
    private /* synthetic */ String A(@Nonnull Player player) {
        return (String)Ia.A(1648, new Object[]{this, player});
    }

    private /* synthetic */ boolean c(@Nonnull Player player) {
        return (Boolean)Ia.A(1649, new Object[]{this, player});
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, @Nonnull MovementStates movementStates, float f2) {
        return (Boolean)Ia.A(1650, new Object[]{this, player, ta2, vector3d, movementStates, Float.valueOf(f2)});
    }

    private /* synthetic */ boolean c(@Nonnull ChunkStore chunkStore, int n2, int n3, int n4) {
        return (Boolean)Ia.A(1651, new Object[]{this, chunkStore, n2, n3, n4});
    }

    private /* synthetic */ boolean A(@Nonnull ChunkStore chunkStore, int n2, int n3, int n4) {
        return (Boolean)Ia.A(1652, new Object[]{this, chunkStore, n2, n3, n4});
    }

    private /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Vector3d vector3d) {
        return (Boolean)Ia.A(1653, new Object[]{this, player, vector3d});
    }

    private /* synthetic */ boolean A(@Nonnull Player player) {
        return (Boolean)Ia.A(1654, new Object[]{this, player});
    }

    private /* synthetic */ boolean c(@Nonnull Player player, @Nonnull Ta ta2) {
        return (Boolean)Ia.A(1655, new Object[]{this, player, ta2});
    }

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1656, new Object[]{this});
    }

    private /* synthetic */ Nc A() {
        return (Nc)Ia.A(1657, new Object[]{this});
    }

    private /* synthetic */ void A(@Nonnull Ta ta2) {
        Ia.A(1658, new Object[]{this, ta2});
    }

    private /* synthetic */ void c(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d) {
        Ia.A(1659, new Object[]{this, player, ta2, vector3d});
    }

    private /* synthetic */ boolean A(String string) {
        return (Boolean)Ia.A(1660, new Object[]{this, string});
    }

    public /* synthetic */ jc(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        jc jc2 = object;
        Object object = blockShieldPlugin;
        jc a2 = jc2;
        int[] nArray = new int[--2];
        nArray[5 >> 3] = 0x7F97 & 0x3EED;
        nArray[3 & 5] = 196610;
        int[] nArray2 = new int[1 ^ 3];
        nArray2[3 ^ 3] = 0x25FD & 0x5ADF;
        nArray2[4 ^ 5] = 3 ^ 3;
        int[] nArray3 = new int[--3];
        nArray3[5 >> 3] = 1731269415;
        nArray3[3 & 5] = 1786082927;
        nArray3[5 >> 1] = 1441795;
        int[] nArray4 = new int[--3];
        nArray4[5 >> 3] = -2049995247;
        nArray4[4 ^ 5] = 342851;
        nArray4[--2] = 3 ^ 3;
        int[] nArray5 = new int[--3];
        nArray5[5 >> 3] = 121731182;
        nArray5[--1] = 2402323;
        nArray5[--2] = 3 ^ 3;
        super((BlockShieldPlugin)((Object)object), ba.A(nArray, nArray2, new int[2 & 5], new int[3 ^ 3], 821908447, --3), ba.A(nArray3, nArray4, nArray5, new int[5 >> 3], -1646426004, 0x5F & 0x36));
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, @Nonnull MovementStates movementStates, @Nullable MovementManager movementManager, float f2) {
        return (Boolean)Ia.A(1661, new Object[]{this, player, ta2, vector3d, movementStates, movementManager, Float.valueOf(f2)});
    }

    private /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull MovementStates movementStates) {
        return (Boolean)Ia.A(1662, new Object[]{this, player, ta2, movementStates});
    }
}

