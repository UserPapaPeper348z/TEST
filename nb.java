/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.protocol.MovementStates
 *  com.hypixel.hytale.server.core.entity.entities.Player
 *  com.hypixel.hytale.server.core.entity.entities.player.movement.MovementManager
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.MovementStates;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.movement.MovementManager;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;

public final class nb
extends B {
    private static final /* synthetic */ int G = 50;
    private static final /* synthetic */ double C = 100.0;
    private static final /* synthetic */ double i = 15.0;
    private static final /* synthetic */ long J = 500L;
    private final /* synthetic */ Map j;

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1519, new Object[]{this});
    }

    public /* synthetic */ void A(@Nonnull Player player, @Nonnull Vector3d vector3d) {
        Ia.A(1520, new Object[]{this, player, vector3d});
    }

    private /* synthetic */ void A(@Nonnull Ta ta2, @Nonnull Vector3d vector3d) {
        Ia.A(1521, new Object[]{this, ta2, vector3d});
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, @Nonnull MovementStates movementStates, @Nonnull MovementManager movementManager, float f2) {
        return (Boolean)Ia.A(1522, new Object[]{this, player, ta2, vector3d, movementStates, movementManager, Float.valueOf(f2)});
    }

    public /* synthetic */ void A(@Nonnull Player player) {
        Ia.A(1523, new Object[]{this, player});
    }

    public /* synthetic */ nb(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        nb nb2 = object;
        Object object = blockShieldPlugin;
        nb a2 = nb2;
        int[] nArray = new int[--2];
        nArray[5 >> 3] = 1381224589;
        nArray[2 ^ 3] = 524290;
        int[] nArray2 = new int[1 ^ 3];
        nArray2[3 >> 2] = -2093230040;
        nArray2[--1] = 2 & 5;
        int[] nArray3 = new int[--3];
        nArray3[3 & 4] = -1324913528;
        nArray3[4 ^ 5] = 12342365;
        nArray3[1 ^ 3] = 1769476;
        int[] nArray4 = new int[--3];
        nArray4[5 >> 3] = -874358163;
        nArray4[3 & 5] = 15523785;
        nArray4[--2] = 3 ^ 3;
        int[] nArray5 = new int[--3];
        nArray5[5 >> 3] = 1433232536;
        nArray5[3 & 5] = 6615954;
        nArray5[--2] = 3 & 4;
        int[] nArray6 = new int[--3];
        nArray6[2 & 5] = 1796985511;
        nArray6[--1] = 32877;
        nArray6[--2] = 2 & 5;
        super((BlockShieldPlugin)((Object)object), ba.A(nArray, nArray2, new int[5 >> 3], new int[3 >> 2], 345936431, 0x48 & 0x3F), ba.A(nArray3, nArray4, nArray5, nArray6, 1531545401, 0x5B & 0x3F));
        nb nb3 = a2;
        nb3.j = new ConcurrentHashMap();
    }

    public /* synthetic */ void c(@Nonnull UUID uUID) {
        Ia.A(1524, new Object[]{this, uUID});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(1525, new Object[]{this, uUID});
    }
}

