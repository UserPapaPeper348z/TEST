/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.logger.HytaleLogger
 *  com.hypixel.hytale.server.core.HytaleServer
 *  com.hypixel.hytale.server.core.command.system.AbstractCommand
 *  com.hypixel.hytale.server.core.plugin.JavaPlugin
 *  com.hypixel.hytale.server.core.plugin.JavaPluginInit
 */
package com.blockshield;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import java.util.UUID;
import javax.annotation.Nonnull;

public final class BlockShieldPlugin
extends JavaPlugin {
    private static volatile /* synthetic */ boolean f;
    private /* synthetic */ kb G;
    private static final /* synthetic */ HytaleLogger C;
    private static final /* synthetic */ String i = "blockshield.lateInitMs";
    private static /* synthetic */ BlockShieldPlugin J;
    private static final /* synthetic */ long j = 15000L;

    private /* synthetic */ long A() {
        BlockShieldPlugin blockShieldPlugin = this;
        int[] nArray = new int[--3];
        nArray[3 ^ 3] = -317158009;
        nArray[3 & 5] = -1651155466;
        nArray[--2] = 1441795;
        int[] nArray2 = new int[--3];
        nArray2[3 >> 2] = 1728767356;
        nArray2[--1] = 10146423;
        nArray2[--2] = 5 >> 3;
        int[] nArray3 = new int[--3];
        nArray3[3 ^ 3] = 554409333;
        nArray3[5 >> 2] = 0xBBB4B6;
        nArray3[5 >> 1] = 2 & 5;
        Object a2 = System.getProperty(ba.A(nArray, nArray2, nArray3, new int[5 >> 3], -594083642, 0x5E & 0x37), "").trim();
        if (((String)a2).isEmpty()) {
            return 15000L;
        }
        try {
            return Long.parseLong((String)a2);
        } catch (NumberFormatException numberFormatException) {
            return 15000L;
        }
    }

    public /* synthetic */ ga A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ mB A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ bB A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ ha A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ sc A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ BlockShieldPlugin(@Nonnull JavaPluginInit javaPluginInit) {
        BlockShieldPlugin a2;
        BlockShieldPlugin blockShieldPlugin = blockShieldPlugin2;
        BlockShieldPlugin blockShieldPlugin2 = javaPluginInit;
        BlockShieldPlugin blockShieldPlugin3 = a2 = blockShieldPlugin;
        super((JavaPluginInit)blockShieldPlugin2);
        J = blockShieldPlugin3;
    }

    public /* synthetic */ o A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ ma A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ boolean A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ nb A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ U A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ AC A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ nA A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ void setup() {
        BlockShieldPlugin a2;
        if (f) {
            int[] nArray = new int[0x5F & 0x27];
            nArray[2 & 5] = 1969911390;
            nArray[2 ^ 3] = -1152615013;
            nArray[1 ^ 3] = 1445078820;
            nArray[--3] = 1496562968;
            nArray[--4] = 1741324359;
            nArray[--5] = 0x4FDD & 0x30EB;
            nArray[0x2E & 0x57] = 0x540004;
            int[] nArray2 = new int[0x1F & 0x67];
            nArray2[2 & 5] = -1316926591;
            nArray2[2 ^ 3] = 1008628049;
            nArray2[1 ^ 3] = 917524592;
            nArray2[--3] = -788645368;
            nArray2[--4] = -63789797;
            nArray2[--5] = 0x77 & 0x3F;
            nArray2[0xE & 0x77] = 3 & 4;
            int[] nArray3 = new int[0x5F & 0x27];
            nArray3[3 ^ 3] = -64886427;
            nArray3[4 ^ 5] = 1884553254;
            nArray3[5 >> 1] = 2091878602;
            nArray3[--3] = 1935019881;
            nArray3[--4] = 1613994100;
            nArray3[--5] = 0x7E & 0x35;
            nArray3[0x3E & 0x47] = 5 >> 3;
            int[] nArray4 = new int[0x2F & 0x57];
            nArray4[5 >> 3] = 211757310;
            nArray4[3 >> 1] = -1841213511;
            nArray4[5 >> 1] = 1769280714;
            nArray4[--3] = -158939957;
            nArray4[--4] = 866872007;
            nArray4[--5] = 0x65 & 0x7F;
            nArray4[0x67 & 0x1E] = 3 ^ 3;
            System.out.println(ba.A(nArray, nArray2, nArray3, nArray4, 483745684, 0x76 & 0x5D));
            return;
        }
        f = true;
        BlockShieldPlugin blockShieldPlugin = a2;
        blockShieldPlugin.G = kb.A();
        blockShieldPlugin.G.A();
        blockShieldPlugin.G.G(a2);
        blockShieldPlugin.A();
        new Zc().d();
        blockShieldPlugin.G.A(fa.c());
        if (!blockShieldPlugin.G.A()) {
            LC.A(3 >> 2);
            return;
        }
        long l2 = a2.A();
        int[] nArray = new int[--3];
        nArray[2 & 5] = 858492374;
        nArray[--1] = 1998385;
        nArray[5 >> 1] = 1310723;
        int[] nArray5 = new int[--3];
        nArray5[5 >> 3] = 1276601661;
        nArray5[5 >> 2] = 4005884;
        nArray5[5 >> 1] = 2 & 5;
        int[] nArray6 = new int[--3];
        nArray6[3 & 4] = -442668022;
        nArray6[2 ^ 3] = 33086;
        nArray6[--2] = 3 & 4;
        Thread thread = new Thread(() -> {
            BlockShieldPlugin a3;
            a3.A(l2);
        }, ba.A(nArray, nArray5, nArray6, new int[2 & 5], 1990223221, 0x7C & 0x17));
        thread.setDaemon((4 ^ 5) != 0);
        thread.start();
    }

    public /* synthetic */ void A(UUID uUID) {
        Object a2 = uUID;
        BlockShieldPlugin a3 = this;
        a3.G.A((UUID)a2);
    }

    public /* synthetic */ jc A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public static /* synthetic */ BlockShieldPlugin A() {
        return J;
    }

    public /* synthetic */ aC A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ Ea A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ IA A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ X A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ int A() {
        BlockShieldPlugin blockShieldPlugin = this;
        Aa a2 = blockShieldPlugin.G.A();
        if (a2 != null) {
            return a2.A();
        }
        return 0;
    }

    public /* synthetic */ Nc A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    private /* synthetic */ void A() {
        BlockShieldPlugin a2;
        a2.getCommandRegistry().registerCommand((AbstractCommand)new fc());
    }

    public /* synthetic */ Aa A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ oa A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ Bb A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ Cd A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ oB A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    public /* synthetic */ r A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }

    private /* synthetic */ void A(long a22) {
        BlockShieldPlugin a3;
        try {
            Thread.sleep(Math.max(0L, a22));
        } catch (InterruptedException a22) {
            // empty catch block
        }
        try {
            HytaleServer.SCHEDULED_EXECUTOR.execute(() -> {
                BlockShieldPlugin blockShieldPlugin = this;
                try {
                    cb a2 = new cb(blockShieldPlugin);
                    if (a2.G()) {
                        a2.M();
                        LC.A(5 >> 2);
                        return;
                    }
                    LC.A(false);
                    return;
                } catch (Exception a2) {
                    int[] nArray = new int[--4];
                    nArray[2 & 5] = -939355792;
                    nArray[--1] = 1739080242;
                    nArray[--2] = -853081342;
                    nArray[--3] = 3014660;
                    int[] nArray2 = new int[--4];
                    nArray2[3 ^ 3] = -45896415;
                    nArray2[3 >> 1] = 1079774056;
                    nArray2[1 ^ 3] = 1752683223;
                    nArray2[--3] = 3 & 4;
                    int[] nArray3 = new int[--4];
                    nArray3[5 >> 3] = 41737920;
                    nArray3[5 >> 2] = -1822637377;
                    nArray3[--2] = 10520643;
                    nArray3[--3] = 2 & 5;
                    int[] nArray4 = new int[--4];
                    nArray4[3 & 4] = -644007879;
                    nArray4[--1] = -1901976318;
                    nArray4[1 ^ 3] = 3287576;
                    nArray4[--3] = 3 & 4;
                    System.err.println(ba.A(nArray, nArray2, nArray3, nArray4, 544451984, 0x7E & 0x2F));
                    a2.printStackTrace();
                    boolean bl = 5 >> 3;
                    blockShieldPlugin.G.A(bl);
                    LC.A(bl);
                    return;
                }
            });
            return;
        } catch (Exception a22) {
            int[] nArray = new int[--4];
            nArray[3 >> 2] = -1973190806;
            nArray[3 & 5] = 2036580502;
            nArray[--2] = 2578806;
            nArray[--3] = 2818052;
            int[] nArray2 = new int[--4];
            nArray2[5 >> 3] = -135823669;
            nArray2[4 ^ 5] = -1640470758;
            nArray2[--2] = 16674711;
            nArray2[--3] = 3 ^ 3;
            int[] nArray3 = new int[--4];
            nArray3[2 & 5] = -1250255712;
            nArray3[3 & 5] = 75501421;
            nArray3[--2] = 11802530;
            nArray3[--3] = 3 ^ 3;
            int[] nArray4 = new int[--4];
            nArray4[2 & 5] = -1048010027;
            nArray4[3 >> 1] = -293757290;
            nArray4[5 >> 1] = 44142;
            nArray4[--3] = 5 >> 3;
            System.err.println(ba.A(nArray, nArray2, nArray3, nArray4, -1539900168, 0x7F & 0x2B));
            a22.printStackTrace();
            a3.G.A(5 >> 3);
            return;
        }
    }

    static {
        C = HytaleLogger.forEnclosingClass();
        f = 3 & 4;
    }

    public /* synthetic */ nc A() {
        BlockShieldPlugin a2;
        return a2.G.A();
    }
}

