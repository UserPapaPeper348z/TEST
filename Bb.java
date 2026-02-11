/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.protocol.MovementStates
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.MovementStates;
import com.hypixel.hytale.server.core.entity.entities.Player;
import javax.annotation.Nonnull;

public final class bB
extends B {
    private static final /* synthetic */ int C = 5;
    private static final /* synthetic */ int i = 20;
    private static final /* synthetic */ String[] J;
    private static final /* synthetic */ float j = 0.01f;

    static {
        String[] stringArray = new String[--5];
        int[] nArray = new int[--2];
        int n2 = 2 & 5;
        nArray[n2] = -1658211799;
        nArray[--1] = 458754;
        int[] nArray2 = new int[1 ^ 3];
        nArray2[5 >> 3] = 15650393;
        nArray2[4 ^ 5] = 3 ^ 3;
        stringArray[n2] = ba.A(nArray, nArray2, new int[3 >> 2], new int[3 ^ 3], -89779588, 0x5F & 0x27);
        int[] nArray3 = new int[5 >> 1];
        nArray3[5 >> 3] = -1367103865;
        int n3 = 5 >> 2;
        nArray3[n3] = 458754;
        int[] nArray4 = new int[5 >> 1];
        nArray4[2 & 5] = 6564480;
        nArray4[5 >> 2] = 3 ^ 3;
        stringArray[n3] = ba.A(nArray3, nArray4, new int[5 >> 3], new int[2 & 5], 910791782, 0x7F & 7);
        int[] nArray5 = new int[--3];
        nArray5[3 >> 2] = 856384145;
        nArray5[2 ^ 3] = 5116887;
        int n4 = 1 ^ 3;
        nArray5[n4] = 917506;
        int[] nArray6 = new int[--3];
        nArray6[3 ^ 3] = 1915705049;
        nArray6[3 >> 1] = 2310959;
        nArray6[1 ^ 3] = 3 >> 2;
        stringArray[n4] = ba.A(nArray5, nArray6, new int[3 >> 2], new int[5 >> 3], -2077920719, 0xE & 0x7F);
        int[] nArray7 = new int[--3];
        nArray7[5 >> 3] = 109038244;
        nArray7[3 >> 1] = 8243670;
        nArray7[5 >> 1] = 851970;
        int n5 = --3;
        int[] nArray8 = new int[n5];
        nArray8[3 ^ 3] = 1300700770;
        nArray8[3 & 5] = 0x5D3F & 0x3FF4;
        nArray8[--2] = 3 ^ 3;
        stringArray[n5] = ba.A(nArray7, nArray8, new int[2 & 5], new int[2 & 5], 913051696, 0x4D & 0x3F);
        int[] nArray9 = new int[--3];
        nArray9[2 & 5] = -1389966757;
        nArray9[--1] = 4561374;
        nArray9[5 >> 1] = 917506;
        int[] nArray10 = new int[--3];
        nArray10[3 >> 2] = -123804127;
        nArray10[3 & 5] = 9882992;
        nArray10[5 >> 1] = 2 & 5;
        stringArray[--4] = ba.A(nArray9, nArray10, new int[3 ^ 3], new int[5 >> 3], 290350425, 0xE & 0x7F);
        J = stringArray;
    }

    private /* synthetic */ float A(@Nonnull Player player) {
        return ((Float)Ia.A(1526, new Object[]{this, player})).floatValue();
    }

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1527, new Object[]{this});
    }

    public /* synthetic */ bB(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        bB bB2 = object;
        Object object = blockShieldPlugin;
        bB a2 = bB2;
        int[] nArray = new int[5 >> 1];
        nArray[5 >> 3] = 447774692;
        nArray[5 >> 2] = 458754;
        int[] nArray2 = new int[--2];
        nArray2[3 ^ 3] = 15201785;
        nArray2[3 & 5] = 2 & 5;
        int[] nArray3 = new int[--3];
        nArray3[3 & 4] = -1696907079;
        nArray3[--1] = 9678979;
        nArray3[--2] = 1703940;
        int[] nArray4 = new int[--3];
        nArray4[5 >> 3] = 690881387;
        nArray4[2 ^ 3] = 6632850;
        nArray4[5 >> 1] = 3 ^ 3;
        int[] nArray5 = new int[--3];
        nArray5[3 >> 2] = -340982224;
        nArray5[3 >> 1] = 0x6F92 & 0x7F7D;
        nArray5[5 >> 1] = 2 & 5;
        int[] nArray6 = new int[--3];
        nArray6[5 >> 3] = 133507694;
        nArray6[--1] = 0x7CEF & 0x67B9;
        nArray6[--2] = 3 & 4;
        super((BlockShieldPlugin)((Object)object), ba.A(nArray, nArray2, new int[5 >> 3], new int[3 >> 2], 1776421789, 0x4F & 0x37), ba.A(nArray3, nArray4, nArray5, nArray6, -2121818101, 0x3A & 0x5F));
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, @Nonnull MovementStates movementStates, float f2) {
        return (Boolean)Ia.A(1528, new Object[]{this, player, ta2, vector3d, movementStates, Float.valueOf(f2)});
    }
}

