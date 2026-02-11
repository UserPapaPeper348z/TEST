/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.server.core.command.system.CommandContext
 *  com.hypixel.hytale.server.core.command.system.basecommands.CommandBase
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import java.util.UUID;
import javax.annotation.Nonnull;

public final class tc
extends CommandBase {
    public /* synthetic */ tc() {
        tc a2;
        tc tc2 = a2;
        int[] nArray = new int[1 ^ 3];
        nArray[3 >> 2] = 4587576;
        nArray[3 >> 1] = 327682;
        int[] nArray2 = new int[1 ^ 3];
        nArray2[2 & 5] = 0x7F9F & 0x5BFF;
        nArray2[3 >> 1] = 3 >> 2;
        int[] nArray3 = new int[--3];
        nArray3[2 & 5] = -31183711;
        nArray3[--1] = 4882055;
        nArray3[1 ^ 3] = 0x130003;
        int[] nArray4 = new int[--3];
        nArray4[3 ^ 3] = 112085672;
        nArray4[4 ^ 5] = 0x4DFE & 0x7B19;
        nArray4[1 ^ 3] = 3 & 4;
        int[] nArray5 = new int[--3];
        nArray5[3 ^ 3] = -801490880;
        nArray5[3 >> 1] = 55565;
        nArray5[--2] = 2 & 5;
        super(ba.A(nArray, nArray2, new int[3 >> 2], new int[3 ^ 3], 357025302, --5), ba.A(nArray3, nArray4, nArray5, new int[3 >> 2], 51383988, 0x7F & 0x13));
        int[] nArray6 = new int[--3];
        nArray6[5 >> 3] = 967664536;
        nArray6[3 >> 1] = 1157803493;
        nArray6[5 >> 1] = 1507331;
        int[] nArray7 = new int[--3];
        nArray7[3 ^ 3] = 101262974;
        nArray7[--1] = 1024703275;
        nArray7[5 >> 1] = 5 >> 3;
        int[] nArray8 = new int[--3];
        nArray8[3 >> 2] = 1838560966;
        nArray8[--1] = 0x4EBE4B;
        nArray8[5 >> 1] = 5 >> 3;
        tc2.requirePermission(ba.A(nArray6, nArray7, nArray8, new int[3 ^ 3], -99822881, 0x7F & 0x17));
    }

    public /* synthetic */ void executeSync(@Nonnull CommandContext commandContext) {
        Ia.A(1508, new Object[]{this, commandContext});
    }

    private static /* synthetic */ void A(String string, BlockShieldPlugin blockShieldPlugin, String string2, UUID uUID, String string3, CommandContext commandContext) {
        Ia.A(1509, new Object[]{string, blockShieldPlugin, string2, uUID, string3, commandContext});
    }
}

