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

public final class zc
extends CommandBase {
    @Nonnull
    private final /* synthetic */ RequiredArg j;

    public /* synthetic */ zc() {
        zc a2;
        zc zc2 = a2;
        int n2 = --3;
        int[] nArray = new int[--2];
        nArray[3 ^ 3] = 0x7997 & 0x47EB;
        nArray[2 ^ 3] = 196610;
        int[] nArray2 = new int[--2];
        nArray2[2 & 5] = 0x5F & 0x3F;
        nArray2[4 ^ 5] = 5 >> 3;
        int[] nArray3 = new int[--4];
        nArray3[3 >> 2] = 1872024192;
        nArray3[5 >> 2] = -2020264238;
        nArray3[1 ^ 3] = 9604630;
        nArray3[--3] = 2686980;
        int[] nArray4 = new int[--4];
        nArray4[3 ^ 3] = -479265378;
        nArray4[3 & 5] = -699474164;
        nArray4[1 ^ 3] = 0x37EE & 0x6FBF;
        nArray4[--3] = 2 & 5;
        int[] nArray5 = new int[--4];
        nArray5[3 >> 2] = 1049668729;
        nArray5[3 >> 1] = 1421296073;
        nArray5[5 >> 1] = 0x18BF & 0x7FFE;
        nArray5[--3] = 3 ^ 3;
        int[] nArray6 = new int[--4];
        nArray6[2 & 5] = -617701315;
        nArray6[2 ^ 3] = 1290154330;
        nArray6[1 ^ 3] = 0x3F & 0x59;
        nArray6[--3] = 3 ^ 3;
        super(ba.A(nArray, nArray2, new int[2 & 5], new int[3 >> 2], 735984251, --3), ba.A(nArray3, nArray4, nArray5, nArray6, 1157647055, 0x2F & 0x79));
        int[] nArray7 = new int[n2];
        nArray7[3 & 4] = -65445156;
        nArray7[--1] = 10164737;
        nArray7[5 >> 1] = 1769476;
        int[] nArray8 = new int[--3];
        nArray8[2 & 5] = -1040065721;
        nArray8[--1] = 11524129;
        nArray8[1 ^ 3] = 2 & 5;
        int[] nArray9 = new int[--3];
        nArray9[3 & 4] = -1969199452;
        nArray9[--1] = 12037993;
        nArray9[1 ^ 3] = 2 & 5;
        int[] nArray10 = new int[--3];
        nArray10[3 >> 2] = -1465499941;
        nArray10[4 ^ 5] = 59237;
        nArray10[5 >> 1] = 5 >> 3;
        zc2.requirePermission(ba.A(nArray7, nArray8, nArray9, nArray10, 1378694280, 0x3B & 0x5F));
        int[] nArray11 = new int[5 >> 1];
        nArray11[3 & 4] = 16462578;
        nArray11[2 ^ 3] = 393218;
        int[] nArray12 = new int[--2];
        nArray12[3 >> 2] = 2308004;
        nArray12[2 ^ 3] = 3 >> 2;
        int[] nArray13 = new int[--3];
        nArray13[3 >> 2] = -1971697057;
        nArray13[3 & 5] = 528851111;
        nArray13[5 >> 1] = 0x200004;
        int[] nArray14 = new int[--3];
        nArray14[3 & 4] = -1080569567;
        nArray14[2 ^ 3] = -1029867546;
        nArray14[1 ^ 3] = 2 & 5;
        int[] nArray15 = new int[--3];
        nArray15[3 & 4] = -1126579081;
        nArray15[--1] = 1058555146;
        nArray15[--2] = 3 >> 2;
        int[] nArray16 = new int[--3];
        nArray16[3 ^ 3] = -1493655636;
        nArray16[--1] = -37626981;
        nArray16[2] = 3 >> 2;
        zc2.j = zc2.withRequiredArg(ba.A(nArray11, nArray12, new int[2 & 5], new int[2 & 5], 1808261996, 0x3F & 0x46), ba.A(nArray13, nArray14, nArray15, nArray16, 972882202, 0x7F & 0x20), (ArgumentType)ArgTypes.STRING);
    }

    public /* synthetic */ void executeSync(@Nonnull CommandContext commandContext) {
        Ia.A(1510, new Object[]{this, commandContext});
    }
}

