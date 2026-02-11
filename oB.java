/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.server.core.command.system.CommandContext
 *  com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg
 *  com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes
 *  com.hypixel.hytale.server.core.command.system.arguments.types.ArgumentType
 *  com.hypixel.hytale.server.core.command.system.basecommands.CommandBase
 */
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgumentType;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import javax.annotation.Nonnull;

public final class ob
extends CommandBase {
    @Nonnull
    private final /* synthetic */ RequiredArg j;

    public /* synthetic */ void executeSync(@Nonnull CommandContext commandContext) {
        Ia.A(1505, new Object[]{this, commandContext});
    }

    public /* synthetic */ ob() {
        ob a2;
        ob ob2 = a2;
        int n2 = --3;
        int[] nArray = new int[--2];
        nArray[3 ^ 3] = 12456044;
        nArray[3 & 5] = 393218;
        int[] nArray2 = new int[5 >> 1];
        nArray2[3 >> 2] = 11246905;
        nArray2[2 ^ 3] = 5 >> 3;
        int[] nArray3 = new int[--4];
        nArray3[3 & 4] = -1442326763;
        nArray3[--1] = 1265776820;
        nArray3[5 >> 1] = 1644980425;
        nArray3[--3] = 3014660;
        int[] nArray4 = new int[--4];
        nArray4[3 & 4] = -1976784193;
        nArray4[--1] = 1217532775;
        nArray4[--2] = 851573610;
        nArray4[--3] = 5 >> 3;
        int[] nArray5 = new int[--4];
        nArray5[2 & 5] = 1431332738;
        nArray5[3 >> 1] = -352176942;
        nArray5[--2] = 13504879;
        nArray5[--3] = 3 ^ 3;
        int[] nArray6 = new int[--4];
        nArray6[2 & 5] = 324352326;
        nArray6[3 & 5] = -1090212306;
        nArray6[5 >> 1] = 620150;
        nArray6[--3] = 2 & 5;
        super(ba.A(nArray, nArray2, new int[3 ^ 3], new int[3 >> 2], 330169512, 0x3E & 0x47), ba.A(nArray3, nArray4, nArray5, nArray6, 156173991, 0x6F & 0x3E));
        int[] nArray7 = new int[n2];
        nArray7[3 & 4] = -829081264;
        nArray7[--1] = 0xCCD4DC;
        nArray7[--2] = 1769476;
        int[] nArray8 = new int[--3];
        nArray8[5 >> 3] = 942584840;
        nArray8[3 >> 1] = 12078708;
        nArray8[--2] = 5 >> 3;
        int[] nArray9 = new int[--3];
        nArray9[2 & 5] = 1796804754;
        nArray9[--1] = 6591361;
        nArray9[--2] = 3 >> 2;
        int[] nArray10 = new int[--3];
        nArray10[3 >> 2] = 464766964;
        nArray10[--1] = 0x72B9 & 0x1D5F;
        nArray10[--2] = 3 & 4;
        ob2.requirePermission(ba.A(nArray7, nArray8, nArray9, nArray10, -883269094, 0x1F & 0x7B));
        int[] nArray11 = new int[5 >> 1];
        nArray11[3 >> 2] = 16218292;
        nArray11[5 >> 2] = 393218;
        int[] nArray12 = new int[1 ^ 3];
        nArray12[3 >> 2] = 13200950;
        nArray12[--1] = 5 >> 3;
        int[] nArray13 = new int[--4];
        nArray13[5 >> 3] = 1709264107;
        nArray13[--1] = 317194925;
        nArray13[--2] = 4800511;
        nArray13[--3] = 2883588;
        int[] nArray14 = new int[--4];
        nArray14[3 ^ 3] = -120225552;
        nArray14[--1] = 1525946127;
        nArray14[1 ^ 3] = 5213117;
        nArray14[--3] = 3 >> 2;
        int[] nArray15 = new int[--4];
        nArray15[3 & 4] = 1788829391;
        nArray15[3 >> 1] = -1029540923;
        nArray15[5 >> 1] = 11246412;
        nArray15[3] = 3 & 4;
        int[] nArray16 = new int[4];
        nArray16[3 ^ 3] = -493887231;
        nArray16[3 >> 1] = 67837902;
        nArray16[2] = 846259;
        nArray16[3] = 3 >> 2;
        ob2.j = ob2.withRequiredArg(ba.A(nArray11, nArray12, new int[5 >> 3], new int[5 >> 3], 1447104015, 0x2E & 0x57), ba.A(nArray13, nArray14, nArray15, nArray16, 1105467662, 0x3D & 0x6E), (ArgumentType)ArgTypes.STRING);
    }
}

