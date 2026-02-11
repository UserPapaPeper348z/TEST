/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.server.core.command.system.AbstractCommand
 *  com.hypixel.hytale.server.core.command.system.CommandContext
 *  com.hypixel.hytale.server.core.command.system.basecommands.CommandBase
 */
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import javax.annotation.Nonnull;

public final class fc
extends CommandBase {
    public /* synthetic */ void executeSync(@Nonnull CommandContext commandContext) {
        Ia.A(1496, new Object[]{this, commandContext});
    }

    public /* synthetic */ fc() {
        fc a2;
        fc fc2 = a2;
        int[] nArray = new int[--3];
        nArray[2 & 5] = 318485384;
        nArray[5 >> 2] = 36053;
        nArray[5 >> 1] = 720898;
        int[] nArray2 = new int[--3];
        nArray2[3 >> 2] = 1180098941;
        nArray2[3 >> 1] = 0x8E2 & 0x77DD;
        nArray2[1 ^ 3] = 5 >> 3;
        int[] nArray3 = new int[--4];
        nArray3[3 >> 2] = 2001649127;
        nArray3[3 >> 1] = 122803379;
        nArray3[--2] = 0x3E91 & 0x777F;
        nArray3[--3] = 2621444;
        int[] nArray4 = new int[--4];
        nArray4[3 ^ 3] = -346229900;
        nArray4[--1] = 713983480;
        nArray4[--2] = 44450;
        nArray4[--3] = 3 & 4;
        int[] nArray5 = new int[--4];
        nArray5[5 >> 3] = -2108175211;
        nArray5[3 & 5] = 860023627;
        nArray5[5 >> 1] = 36622;
        nArray5[--3] = 3 & 4;
        int[] nArray6 = new int[--4];
        nArray6[5 >> 3] = -831080163;
        nArray6[4 ^ 5] = 941258770;
        nArray6[5 >> 1] = 45601;
        nArray6[--3] = 3 & 4;
        super(ba.A(nArray, nArray2, new int[2 & 5], new int[2 & 5], 1533661397, 0x7B & 0xF), ba.A(nArray3, nArray4, nArray5, nArray6, 1560418422, 0x3F & 0x68));
        String[] stringArray = new String[--2];
        int[] nArray7 = new int[1 ^ 3];
        int n2 = 2 & 5;
        nArray7[n2] = 0x3F & 0x6D;
        nArray7[5 >> 2] = 131074;
        int[] nArray8 = new int[--2];
        nArray8[2 & 5] = 0x5B & 0x37;
        nArray8[--1] = 3 ^ 3;
        stringArray[n2] = ba.A(nArray7, nArray8, new int[5 >> 3], new int[3 ^ 3], -1199380642, 5 >> 1);
        int[] nArray9 = new int[1 ^ 3];
        nArray9[2 & 5] = 0x71BE & 0xEED;
        int n3 = 3 >> 1;
        nArray9[n3] = 131074;
        int[] nArray10 = new int[1 ^ 3];
        nArray10[3 & 4] = 0x5F & 0x6B;
        nArray10[5 >> 2] = 3 & 4;
        stringArray[n3] = ba.A(nArray9, nArray10, new int[3 ^ 3], new int[2 & 5], 1916578213, 5 >> 1);
        fc2.addAliases(stringArray);
        fc fc3 = a2;
        int[] nArray11 = new int[--3];
        nArray11[3 ^ 3] = 170467823;
        nArray11[3 & 5] = 47964;
        nArray11[--2] = 0x110003;
        int[] nArray12 = new int[--3];
        nArray12[3 >> 2] = -1818567822;
        nArray12[--1] = 60637;
        nArray12[5 >> 1] = 5 >> 3;
        int[] nArray13 = new int[--3];
        nArray13[3 & 4] = 1716775254;
        nArray13[5 >> 2] = 0x4A9F & 0x35F6;
        nArray13[5 >> 1] = 3 >> 2;
        fc3.requirePermission(ba.A(nArray11, nArray12, nArray13, new int[3 >> 2], 1305518371, 0x51 & 0x3F));
        fc3.addSubCommand((AbstractCommand)new zc());
        fc fc4 = a2;
        a2.addSubCommand((AbstractCommand)new ob());
        fc fc5 = a2;
        fc3.addSubCommand((AbstractCommand)new Rb());
        fc fc6 = a2;
        fc3.addSubCommand((AbstractCommand)new cc());
        fc fc7 = a2;
        fc3.addSubCommand((AbstractCommand)new RC());
        fc fc8 = a2;
        fc3.addSubCommand((AbstractCommand)new tc());
        fc fc9 = a2;
        fc3.addSubCommand((AbstractCommand)new lc());
        fc fc10 = a2;
        fc3.addSubCommand((AbstractCommand)new gd());
        fc fc11 = a2;
        fc3.addSubCommand((AbstractCommand)new ub());
    }
}

