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

public final class Rb
extends CommandBase {
    @Nonnull
    private final /* synthetic */ RequiredArg j;

    public /* synthetic */ void executeSync(@Nonnull CommandContext commandContext) {
        Ia.A(1497, new Object[]{this, commandContext});
    }

    public /* synthetic */ Rb() {
        Rb a2;
        Rb rb = a2;
        int[] nArray = new int[5 >> 1];
        nArray[2 & 5] = 8090030;
        nArray[4 ^ 5] = 327682;
        int[] nArray2 = new int[5 >> 1];
        nArray2[3 ^ 3] = 61835;
        nArray2[--1] = 3 ^ 3;
        int n2 = --3;
        int[] nArray3 = new int[n2];
        nArray3[3 >> 2] = 159647270;
        nArray3[--1] = 339304010;
        nArray3[1 ^ 3] = 1966084;
        int[] nArray4 = new int[--3];
        nArray4[2 & 5] = -648499347;
        nArray4[--1] = 901819612;
        nArray4[1 ^ 3] = 3 >> 2;
        int[] nArray5 = new int[--3];
        nArray5[3 >> 2] = -72350044;
        nArray5[3 >> 1] = 11704485;
        nArray5[5 >> 1] = 3 & 4;
        int[] nArray6 = new int[--3];
        nArray6[5 >> 3] = -886331437;
        nArray6[--1] = 12091476;
        nArray6[1 ^ 3] = 3 ^ 3;
        super(ba.A(nArray, nArray2, new int[3 & 4], new int[3 ^ 3], -2120809809, --5), ba.A(nArray3, nArray4, nArray5, nArray6, -1874146189, 0x1E & 0x7F));
        int[] nArray7 = new int[n2];
        nArray7[2 & 5] = 1203695053;
        nArray7[--1] = 12241412;
        nArray7[5 >> 1] = 1376259;
        int[] nArray8 = new int[--3];
        nArray8[2 & 5] = 796005666;
        nArray8[--1] = 1770675;
        nArray8[--2] = 3 & 4;
        int[] nArray9 = new int[--3];
        nArray9[2 & 5] = -157847921;
        nArray9[--1] = 10132022;
        nArray9[1 ^ 3] = 3 ^ 3;
        rb.requirePermission(ba.A(nArray7, nArray8, nArray9, new int[3 & 4], 2043078826, 0x5D & 0x37));
        int[] nArray10 = new int[1 ^ 3];
        nArray10[5 >> 3] = 5894135;
        nArray10[3 & 5] = 327682;
        int[] nArray11 = new int[--2];
        nArray11[5 >> 3] = 59863;
        nArray11[4 ^ 5] = 2 & 5;
        int[] nArray12 = new int[--4];
        nArray12[3 ^ 3] = -2138027763;
        nArray12[3 >> 1] = 1902584558;
        nArray12[--2] = 58020;
        nArray12[--3] = 2555908;
        int[] nArray13 = new int[--4];
        nArray13[5 >> 3] = 443665600;
        nArray13[5 >> 2] = 516536635;
        nArray13[5 >> 1] = 63029;
        nArray13[--3] = 5 >> 3;
        int[] nArray14 = new int[--4];
        nArray14[2 & 5] = 1231339038;
        nArray14[3 >> 1] = -728594135;
        nArray14[5 >> 1] = 46779;
        nArray14[--3] = 3 ^ 3;
        int[] nArray15 = new int[--4];
        nArray15[5 >> 3] = 1835639853;
        nArray15[3 >> 1] = -1744474045;
        nArray15[--2] = 0x5B & 0x76;
        nArray15[--3] = 3 ^ 3;
        rb.j = rb.withRequiredArg(ba.A(nArray10, nArray11, new int[3 >> 2], new int[5 >> 3], -1131492809, --5), ba.A(nArray12, nArray13, nArray14, nArray15, 363798630, 0x67 & 0x3F), (ArgumentType)ArgTypes.STRING);
    }
}

