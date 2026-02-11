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
import java.util.UUID;
import javax.annotation.Nonnull;

public final class IA
extends B {
    private static final /* synthetic */ double i = 180.0;
    private static final /* synthetic */ HytaleLogger J;
    private static final /* synthetic */ double j = 20.0;

    static {
        J = HytaleLogger.forEnclosingClass();
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, float f2, float f3) {
        return (Boolean)Ia.A(1637, new Object[]{this, player, ta2, Float.valueOf(f2), Float.valueOf(f3)});
    }

    private /* synthetic */ boolean d(@Nonnull Player player, @Nonnull Ta ta2) {
        return (Boolean)Ia.A(1638, new Object[]{this, player, ta2});
    }

    @Override
    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1639, new Object[]{this});
    }

    private /* synthetic */ boolean c(@Nonnull Player player, @Nonnull Ta ta2) {
        return (Boolean)Ia.A(1640, new Object[]{this, player, ta2});
    }

    public /* synthetic */ boolean c(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull UUID uUID) {
        return (Boolean)Ia.A(1641, new Object[]{this, player, ta2, uUID});
    }

    private /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull UUID uUID) {
        return (Boolean)Ia.A(1642, new Object[]{this, player, ta2, uUID});
    }

    private /* synthetic */ float A(float f2) {
        return ((Float)Ia.A(1643, new Object[]{this, Float.valueOf(f2)})).floatValue();
    }

    public /* synthetic */ IA(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        IA iA = object;
        Object object = blockShieldPlugin;
        IA a2 = iA;
        int[] nArray = new int[5 >> 1];
        nArray[3 >> 2] = -364083710;
        nArray[4 ^ 5] = 524290;
        int[] nArray2 = new int[1 ^ 3];
        nArray2[3 >> 2] = 1432808739;
        nArray2[4 ^ 5] = 3 & 4;
        int[] nArray3 = new int[--3];
        nArray3[2 & 5] = -278527397;
        nArray3[2 ^ 3] = 12283530;
        nArray3[--2] = 1769476;
        int[] nArray4 = new int[--3];
        nArray4[3 >> 2] = 1828820713;
        nArray4[3 >> 1] = 1838643;
        nArray4[--2] = 5 >> 3;
        int[] nArray5 = new int[--3];
        nArray5[3 >> 2] = 166259285;
        nArray5[--1] = 13459457;
        nArray5[1 ^ 3] = 5 >> 3;
        int[] nArray6 = new int[--3];
        nArray6[3 ^ 3] = -1928975973;
        nArray6[3 >> 1] = 0x7E7E & 0x53FF;
        nArray6[5 >> 1] = 3 ^ 3;
        super((BlockShieldPlugin)((Object)object), ba.A(nArray, nArray2, new int[3 >> 2], new int[5 >> 3], -194057561, 0x3F & 0x48), ba.A(nArray3, nArray4, nArray5, nArray6, -734496198, 0x3B & 0x5F));
    }
}

