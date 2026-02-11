/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.math.vector.Vector3i
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3i;
import com.hypixel.hytale.server.core.entity.entities.Player;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;

public final class Xb
extends B {
    private static final /* synthetic */ double G = 6.0;
    private static final /* synthetic */ int C = 25;
    private final /* synthetic */ Map i;
    private static final /* synthetic */ int J = 8;
    private static final /* synthetic */ int j = 20;

    private /* synthetic */ Nc A() {
        return (Nc)Ia.A(1702, new Object[]{this});
    }

    private static /* synthetic */ FC c(UUID uUID) {
        return (FC)Ia.A(1703, new Object[]{uUID});
    }

    public /* synthetic */ Xb(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        Xb xb = object;
        Object object = blockShieldPlugin;
        Xb a2 = xb;
        int[] nArray = new int[--3];
        nArray[5 >> 3] = -2003766414;
        nArray[4 ^ 5] = 0x7FF7 & 0x7B3A;
        nArray[5 >> 1] = 0x100003;
        int[] nArray2 = new int[--3];
        nArray2[3 & 4] = 41647710;
        nArray2[3 & 5] = 0x61 & 0x3F;
        nArray2[1 ^ 3] = 3 ^ 3;
        int[] nArray3 = new int[--3];
        nArray3[3 ^ 3] = 338026103;
        nArray3[2 ^ 3] = 0x6D & 0x72;
        nArray3[1 ^ 3] = 3 >> 2;
        int[] nArray4 = new int[--4];
        nArray4[3 >> 2] = 824312180;
        nArray4[5 >> 2] = -651866454;
        nArray4[--2] = 0x5B & 0x7F;
        nArray4[--3] = 2293764;
        int[] nArray5 = new int[--4];
        nArray5[3 & 4] = 2104578963;
        nArray5[--1] = 1769748050;
        nArray5[--2] = 0x3DFD & 0x42AF;
        nArray5[--3] = 5 >> 3;
        int[] nArray6 = new int[--4];
        nArray6[2 & 5] = 1930117722;
        nArray6[3 & 5] = 1396120193;
        nArray6[1 ^ 3] = 0xF & 0x7F;
        nArray6[--3] = 5 >> 3;
        int[] nArray7 = new int[--3];
        nArray7[2 & 5] = 1276866853;
        nArray7[--1] = -682504828;
        nArray7[1 ^ 3] = 3 & 4;
        super((BlockShieldPlugin)((Object)object), ba.A(nArray, nArray2, nArray3, new int[5 >> 3], 1608040482, 0x59 & 0x36), ba.A(nArray4, nArray5, nArray6, nArray7, -498628198, 0x33 & 0x6F));
        Xb xb2 = a2;
        xb2.i = new ConcurrentHashMap();
    }

    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(1704, new Object[]{this, uUID});
    }

    private /* synthetic */ double A(Vector3d vector3d, Vector3i vector3i) {
        return (Double)Ia.A(1705, new Object[]{this, vector3d, vector3i});
    }

    public /* synthetic */ boolean c(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3i vector3i, @Nonnull Vector3d vector3d) {
        return (Boolean)Ia.A(1706, new Object[]{this, player, ta2, vector3i, vector3d});
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3i vector3i, @Nonnull Vector3d vector3d) {
        return (Boolean)Ia.A(1707, new Object[]{this, player, ta2, vector3i, vector3d});
    }

    private static /* synthetic */ FC A(UUID uUID) {
        return (FC)Ia.A(1708, new Object[]{uUID});
    }

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1709, new Object[]{this});
    }
}

