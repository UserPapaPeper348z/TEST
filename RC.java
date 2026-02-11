/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.server.core.command.system.CommandContext
 *  com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg
 *  com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes
 *  com.hypixel.hytale.server.core.command.system.arguments.types.ArgumentType
 *  com.hypixel.hytale.server.core.command.system.basecommands.CommandBase
 *  com.hypixel.hytale.server.core.entity.entities.Player
 *  com.hypixel.hytale.server.core.universe.world.World
 */
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgumentType;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.world.World;
import javax.annotation.Nonnull;

public final class RC
extends CommandBase {
    private final /* synthetic */ RequiredArg j;

    public /* synthetic */ void executeSync(@Nonnull CommandContext commandContext) {
        Ia.A(1498, new Object[]{this, commandContext});
    }

    public /* synthetic */ RC() {
        RC a2;
        RC rC = a2;
        int n2 = --3;
        int[] nArray = new int[1 ^ 3];
        nArray[2 & 5] = 9204110;
        nArray[5 >> 2] = 393218;
        int[] nArray2 = new int[5 >> 1];
        nArray2[2 & 5] = 15623813;
        nArray2[3 & 5] = 3 >> 2;
        int[] nArray3 = new int[--5];
        nArray3[3 >> 2] = -437214437;
        nArray3[4 ^ 5] = 21291283;
        nArray3[1 ^ 3] = -579996926;
        nArray3[--3] = 0x1FB7 & 0x60FD;
        nArray3[--4] = 0x340004;
        int[] nArray4 = new int[--5];
        nArray4[5 >> 3] = -885372879;
        nArray4[4 ^ 5] = -1096969404;
        nArray4[--2] = -415555586;
        nArray4[--3] = 0x2FB9 & 0x50FF;
        nArray4[--4] = 3 >> 2;
        int[] nArray5 = new int[--5];
        nArray5[5 >> 3] = -289185745;
        nArray5[4 ^ 5] = 1081336310;
        nArray5[1 ^ 3] = 1358879672;
        nArray5[--3] = 0x11BF & 0x6ECF;
        nArray5[--4] = 2 & 5;
        int[] nArray6 = new int[--5];
        nArray6[3 >> 2] = -401040455;
        nArray6[3 >> 1] = 1635388438;
        nArray6[5 >> 1] = -887926488;
        nArray6[--3] = 0x539E & 0x2CF7;
        nArray6[--4] = 3 ^ 3;
        super(ba.A(nArray, nArray2, new int[3 & 4], new int[5 >> 3], -94222705, 0x57 & 0x2E), ba.A(nArray3, nArray4, nArray5, nArray6, -1202231062, 0x74 & 0x3F));
        int[] nArray7 = new int[n2];
        nArray7[3 ^ 3] = -1162997499;
        nArray7[--1] = 0x7E3F & 0x21F8;
        nArray7[--2] = 0x110003;
        int[] nArray8 = new int[--3];
        nArray8[3 ^ 3] = -1390288045;
        nArray8[2 ^ 3] = 0x1FF7 & 0x6D5B;
        nArray8[1 ^ 3] = 3 >> 2;
        int[] nArray9 = new int[--3];
        nArray9[2 & 5] = 2117783272;
        nArray9[3 >> 1] = 0x4BF7 & 0x34C8;
        nArray9[5 >> 1] = 3 ^ 3;
        rC.requirePermission(ba.A(nArray7, nArray8, nArray9, new int[3 >> 2], 1234025738, 0x5D & 0x33));
        int[] nArray10 = new int[--2];
        nArray10[5 >> 3] = 7160152;
        nArray10[--1] = 393218;
        int[] nArray11 = new int[--2];
        nArray11[5 >> 3] = 5038056;
        nArray11[3 & 5] = 2 & 5;
        int[] nArray12 = new int[--3];
        nArray12[5 >> 3] = -1722882851;
        nArray12[4 ^ 5] = 3786087;
        nArray12[--2] = 1376259;
        int[] nArray13 = new int[--3];
        nArray13[2 & 5] = -1712194244;
        nArray13[--1] = 4500736;
        nArray13[1 ^ 3] = 3 >> 2;
        int[] nArray14 = new int[--3];
        nArray14[5 >> 3] = -1451639196;
        nArray14[--1] = 9759625;
        nArray14[1 ^ 3] = 5 >> 3;
        rC.j = rC.withRequiredArg(ba.A(nArray10, nArray11, new int[3 & 4], new int[3 >> 2], -55860043, 0xE & 0x77), ba.A(nArray12, nArray13, nArray14, new int[3 & 4], 1951418728, 0x3D & 0x57), (ArgumentType)ArgTypes.INTEGER);
    }

    private static /* synthetic */ void A(Player player, CommandContext commandContext, int n2, World world) {
        Ia.A(1499, new Object[]{player, commandContext, n2, world});
    }
}

