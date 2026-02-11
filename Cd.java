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

public final class Cd
extends B {
    public /* synthetic */ void c(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d) {
        Ia.A(1663, new Object[]{this, player, ta2, vector3d});
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d, @Nonnull MovementStates movementStates) {
        return (Boolean)Ia.A(1664, new Object[]{this, player, ta2, vector3d, movementStates});
    }

    private /* synthetic */ Nc A() {
        return (Nc)Ia.A(1665, new Object[]{this});
    }

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1666, new Object[]{this});
    }

    public /* synthetic */ Cd(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        Cd cd = object;
        Object object = blockShieldPlugin;
        Cd a2 = cd;
        int[] nArray = new int[5 >> 1];
        nArray[2 & 5] = 11037545;
        nArray[3 & 5] = 393218;
        int[] nArray2 = new int[--2];
        nArray2[3 ^ 3] = 0xCC6663;
        nArray2[3 >> 1] = 5 >> 3;
        int[] nArray3 = new int[--3];
        nArray3[3 & 4] = 851610222;
        nArray3[5 >> 2] = 11253785;
        nArray3[1 ^ 3] = 1638404;
        int[] nArray4 = new int[--3];
        nArray4[3 & 4] = -1593333759;
        nArray4[4 ^ 5] = 0x76FB & 0x3DEF;
        nArray4[1 ^ 3] = 2 & 5;
        int[] nArray5 = new int[--3];
        nArray5[3 ^ 3] = -89966527;
        nArray5[--1] = 0x7DBB & 0xBFE;
        nArray5[1 ^ 3] = 3 & 4;
        int[] nArray6 = new int[--3];
        nArray6[3 >> 2] = -1016778549;
        nArray6[4 ^ 5] = 57429;
        nArray6[--2] = 3 >> 2;
        super((BlockShieldPlugin)((Object)object), ba.A(nArray, nArray2, new int[3 >> 2], new int[3 ^ 3], -1937651906, 0x26 & 0x5F), ba.A(nArray3, nArray4, nArray5, nArray6, 123690911, 0x3B & 0x5D));
    }
}

