/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.server.core.entity.entities.Player;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class mB
extends B {
    private final /* synthetic */ Map f;
    private final /* synthetic */ Map G;
    private static final /* synthetic */ double C = 1.5;
    private static final /* synthetic */ double i = 1.0;
    private static final /* synthetic */ long J = 1000L;
    private static final /* synthetic */ double j = 5.0;

    private /* synthetic */ void A(UUID uUID, Vector3d vector3d) {
        Ia.A(1539, new Object[]{this, uUID, vector3d});
    }

    public /* synthetic */ void A(UUID uUID) {
        Ia.A(1540, new Object[]{this, uUID});
    }

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1541, new Object[]{this});
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, float f2) {
        return (Boolean)Ia.A(1542, new Object[]{this, player, ta2, vector3d, Float.valueOf(f2)});
    }

    public /* synthetic */ boolean A(@Nonnull UUID uUID, @Nonnull Ta ta2, @Nonnull Vector3d vector3d) {
        return (Boolean)Ia.A(1543, new Object[]{this, uUID, ta2, vector3d});
    }

    public /* synthetic */ mB(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        mB mB2 = object;
        Object object = blockShieldPlugin;
        mB a2 = mB2;
        int[] nArray = new int[--3];
        nArray[3 >> 2] = -417528630;
        nArray[3 >> 1] = 2592601;
        nArray[--2] = 851970;
        int[] nArray2 = new int[--3];
        nArray2[3 >> 2] = -1529114522;
        nArray2[5 >> 2] = 0x4FDB & 0x7FF7;
        nArray2[1 ^ 3] = 2 & 5;
        int[] nArray3 = new int[--3];
        nArray3[3 >> 2] = -1971054333;
        nArray3[4 ^ 5] = 35181;
        nArray3[1 ^ 3] = 1572868;
        int[] nArray4 = new int[--3];
        nArray4[3 & 4] = -1499343872;
        nArray4[3 & 5] = 0x7E2E & 0x19F1;
        nArray4[--2] = 5 >> 3;
        int[] nArray5 = new int[--3];
        nArray5[3 ^ 3] = -718169851;
        nArray5[2 ^ 3] = 51643;
        nArray5[--2] = 2 & 5;
        int[] nArray6 = new int[--3];
        nArray6[3 >> 2] = 1263893812;
        nArray6[2 ^ 3] = 57018;
        nArray6[--2] = 3 ^ 3;
        super((BlockShieldPlugin)((Object)object), ba.A(nArray, nArray2, new int[3 ^ 3], new int[3 >> 2], 977641096, 0x7D & 0xF), ba.A(nArray3, nArray4, nArray5, nArray6, -2058072240, 0x78 & 0x1F));
        mB mB3 = a2;
        a2.G = new ConcurrentHashMap();
        mB mB4 = a2;
        mB3.f = new ConcurrentHashMap();
    }

    private /* synthetic */ boolean A(UUID uUID, Vector3d vector3d, uC uC2) {
        return (Boolean)Ia.A(1544, new Object[]{this, uUID, vector3d, uC2});
    }

    private static /* synthetic */ Integer A(UUID uUID, Integer n2) {
        return (Integer)Ia.A(1545, new Object[]{uUID, n2});
    }

    @Nullable
    public /* synthetic */ Vector3d A(@Nonnull UUID uUID) {
        return (Vector3d)Ia.A(1546, new Object[]{this, uUID});
    }
}

