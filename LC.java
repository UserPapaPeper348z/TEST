/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.server.core.command.system.CommandContext
 *  com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg
 *  com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes
 *  com.hypixel.hytale.server.core.command.system.arguments.types.ArgumentType
 *  com.hypixel.hytale.server.core.command.system.basecommands.CommandBase
 *  com.hypixel.hytale.server.core.universe.world.World
 */
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgumentType;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.universe.world.World;
import javax.annotation.Nonnull;

public final class lc
extends CommandBase {
    private final /* synthetic */ RequiredArg j;

    private static /* synthetic */ void A(CommandContext commandContext, int n2, String string, Vector3d vector3d, World world) {
        Ia.A(1500, new Object[]{commandContext, n2, string, vector3d, world});
    }

    public /* synthetic */ lc() {
        lc a2;
        lc lc2 = a2;
        int[] nArray = new int[--3];
        nArray[3 & 4] = 1206996354;
        nArray[--1] = 1470034349;
        nArray[1 ^ 3] = 983042;
        int n2 = --3;
        int[] nArray2 = new int[n2];
        nArray2[3 ^ 3] = -1658577537;
        nArray2[3 >> 1] = 12479448;
        nArray2[--2] = 3 & 4;
        int[] nArray3 = new int[--4];
        nArray3[5 >> 3] = 52212985;
        nArray3[--1] = -1228835301;
        nArray3[5 >> 1] = 9405002;
        nArray3[--3] = 2818052;
        int[] nArray4 = new int[--4];
        nArray4[3 ^ 3] = -520013989;
        nArray4[--1] = -885817470;
        nArray4[--2] = 11655044;
        nArray4[--3] = 2 & 5;
        int[] nArray5 = new int[--4];
        nArray5[2 & 5] = 1067444502;
        nArray5[5 >> 2] = -634235522;
        nArray5[--2] = 11712697;
        nArray5[--3] = 3 >> 2;
        int[] nArray6 = new int[--4];
        nArray6[3 >> 2] = 315916689;
        nArray6[2 ^ 3] = -1633188814;
        nArray6[5 >> 1] = 0x1FFF & 0x66FF;
        nArray6[--3] = 3 & 4;
        super(ba.A(nArray, nArray2, new int[3 & 4], new int[2 & 5], -1575925000, 0x7F & 0xF), ba.A(nArray3, nArray4, nArray5, nArray6, -626205432, 0x7B & 0x2F));
        int[] nArray7 = new int[n2];
        nArray7[5 >> 3] = 278839544;
        nArray7[2 ^ 3] = 56190;
        nArray7[5 >> 1] = 0x110003;
        int[] nArray8 = new int[--3];
        nArray8[3 & 4] = 1983261572;
        nArray8[2 ^ 3] = 64741;
        nArray8[5 >> 1] = 3 & 4;
        int[] nArray9 = new int[--3];
        nArray9[3 ^ 3] = 325923993;
        nArray9[5 >> 2] = 0x46FD & 0x39DF;
        nArray9[5 >> 1] = 3 & 4;
        lc2.requirePermission(ba.A(nArray7, nArray8, nArray9, new int[2 & 5], 973482118, 0x39 & 0x57));
        int[] nArray10 = new int[5 >> 1];
        nArray10[5 >> 3] = 3878780;
        nArray10[2 ^ 3] = 327682;
        int[] nArray11 = new int[1 ^ 3];
        nArray11[3 >> 2] = 64444;
        nArray11[5 >> 2] = 5 >> 3;
        int[] nArray12 = new int[--4];
        nArray12[5 >> 3] = -752632967;
        nArray12[4 ^ 5] = -27424969;
        nArray12[--2] = 0x5BEF & 0x24BF;
        nArray12[--3] = 0x220004;
        int[] nArray13 = new int[--4];
        nArray13[3 >> 2] = -260690695;
        nArray13[3 & 5] = 1599272149;
        nArray13[--2] = 0x7F & 0x4D;
        nArray13[--3] = 5 >> 3;
        int[] nArray14 = new int[--3];
        nArray14[3 & 4] = 849336640;
        nArray14[5 >> 2] = -229003642;
        nArray14[--2] = 3 & 4;
        int[] nArray15 = new int[3];
        nArray15[3 >> 2] = 1255391917;
        nArray15[--1] = -2136720454;
        nArray15[2] = 3 ^ 3;
        lc2.j = lc2.withRequiredArg(ba.A(nArray10, nArray11, new int[3 >> 2], new int[5 >> 3], 1499524353, --5), ba.A(nArray12, nArray13, nArray14, nArray15, 1748694992, 0x7A & 0x27), (ArgumentType)ArgTypes.INTEGER);
    }

    public /* synthetic */ void executeSync(@Nonnull CommandContext commandContext) {
        Ia.A(1501, new Object[]{this, commandContext});
    }
}

