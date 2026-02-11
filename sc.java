/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.logger.HytaleLogger
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.entity.entities.Player;
import javax.annotation.Nonnull;

public final class sc
extends B {
    private static final /* synthetic */ HytaleLogger j;

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, double d2) {
        return (Boolean)Ia.A(1644, new Object[]{this, player, ta2, d2});
    }

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1645, new Object[]{this});
    }

    public /* synthetic */ sc(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        sc sc2 = object;
        Object object = blockShieldPlugin;
        sc a2 = sc2;
        int[] nArray = new int[--2];
        nArray[2 & 5] = 15395277;
        nArray[3 & 5] = 393218;
        int[] nArray2 = new int[1 ^ 3];
        nArray2[3 ^ 3] = 74334;
        nArray2[--1] = 5 >> 3;
        int[] nArray3 = new int[--3];
        nArray3[2 & 5] = 1805934571;
        nArray3[--1] = 3790539;
        nArray3[5 >> 1] = 1638404;
        int[] nArray4 = new int[--3];
        nArray4[3 ^ 3] = -1522492179;
        nArray4[3 >> 1] = 52796;
        nArray4[5 >> 1] = 3 & 4;
        int[] nArray5 = new int[--3];
        nArray5[2 & 5] = 1406223173;
        nArray5[--1] = 0x54FF & Short.MAX_VALUE;
        nArray5[1 ^ 3] = 5 >> 3;
        int[] nArray6 = new int[--3];
        nArray6[3 & 4] = 1465793609;
        nArray6[3 & 5] = 0x36E5 & 0x59FE;
        nArray6[1 ^ 3] = 3 >> 2;
        super((BlockShieldPlugin)((Object)object), ba.A(nArray, nArray2, new int[2 & 5], new int[2 & 5], 481717093, 0x3F & 0x46), ba.A(nArray3, nArray4, nArray5, nArray6, 1959718660, 0x5D & 0x3B));
    }

    static {
        j = HytaleLogger.forEnclosingClass();
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, double d2, double d3) {
        return (Boolean)Ia.A(1646, new Object[]{this, player, ta2, d2, d3});
    }
}

