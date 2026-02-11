/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.component.Holder
 *  com.hypixel.hytale.component.Ref
 *  com.hypixel.hytale.component.Store
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.protocol.PlayerSkin
 *  com.hypixel.hytale.server.core.entity.movement.MovementStatesComponent
 *  com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent
 *  com.hypixel.hytale.server.core.modules.entity.player.ChunkTracker
 *  com.hypixel.hytale.server.core.universe.PlayerRef
 *  com.hypixel.hytale.server.core.universe.Universe
 *  com.hypixel.hytale.server.core.universe.world.World
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.component.Holder;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.PlayerSkin;
import com.hypixel.hytale.server.core.entity.movement.MovementStatesComponent;
import com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent;
import com.hypixel.hytale.server.core.modules.entity.player.ChunkTracker;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class ua {
    private final /* synthetic */ BlockShieldPlugin e;
    private static final /* synthetic */ String[] D;
    private /* synthetic */ Field L;
    private static final /* synthetic */ String[] K;
    private final /* synthetic */ Map f;
    private static final /* synthetic */ Random G;
    private static /* synthetic */ ua C;
    private static final /* synthetic */ String[] i;
    private static final /* synthetic */ String[] J;
    private final /* synthetic */ Map j;

    private /* synthetic */ void A(@Nonnull World world, @Nonnull UUID uUID) {
        Ia.A(784, new Object[]{this, world, uUID});
    }

    public /* synthetic */ int c() {
        return (Integer)Ia.A(785, new Object[]{this});
    }

    private static /* synthetic */ void A(Ref ref, sa sa2) {
        Ia.A(786, new Object[]{ref, sa2});
    }

    @Nonnull
    public static /* synthetic */ UUID A(@Nonnull String string) {
        return (UUID)Ia.A(787, new Object[]{string});
    }

    public static /* synthetic */ ua A() {
        return C;
    }

    private /* synthetic */ void A(@Nonnull Ref ref, @Nonnull Store store, @Nonnull Vector3d vector3d, float f2) {
        Ia.A(788, new Object[]{this, ref, store, vector3d, Float.valueOf(f2)});
    }

    public static /* synthetic */ String A() {
        return (String)Ia.A(789, new Object[0]);
    }

    static {
        String[] stringArray = new String[0x5E & 0x3F];
        int[] nArray = new int[--2];
        int n2 = 3 ^ 3;
        nArray[n2] = 0x7DFE & 0x53FF;
        nArray[3 & 5] = 262146;
        int[] nArray2 = new int[1 ^ 3];
        nArray2[3 >> 2] = 34196;
        nArray2[--1] = 2 & 5;
        stringArray[n2] = ba.A(nArray, nArray2, new int[3 ^ 3], new int[5 >> 3], 2048889161, --4);
        int[] nArray3 = new int[--2];
        nArray3[3 & 4] = 3133938;
        int n3 = --1;
        nArray3[n3] = 327682;
        int[] nArray4 = new int[--2];
        nArray4[5 >> 3] = 0x77BF & 0x4CFD;
        nArray4[2 ^ 3] = 3 >> 2;
        stringArray[n3] = ba.A(nArray3, nArray4, new int[5 >> 3], new int[2 & 5], 1383178486, --5);
        int[] nArray5 = new int[5 >> 1];
        nArray5[3 ^ 3] = 4348434;
        nArray5[2 ^ 3] = 393218;
        int n4 = --2;
        int[] nArray6 = new int[n4];
        nArray6[3 ^ 3] = 9315738;
        nArray6[4 ^ 5] = 3 ^ 3;
        stringArray[n4] = ba.A(nArray5, nArray6, new int[3 ^ 3], new int[3 ^ 3], 1151110614, 0x6E & 0x17);
        int[] nArray7 = new int[5 >> 1];
        nArray7[3 & 4] = 8143221;
        nArray7[3 >> 1] = 327682;
        int[] nArray8 = new int[1 ^ 3];
        nArray8[3 & 4] = 47808;
        nArray8[3 & 5] = 3 ^ 3;
        stringArray[--3] = ba.A(nArray7, nArray8, new int[3 & 4], new int[3 ^ 3], -2099944140, --5);
        int[] nArray9 = new int[1 ^ 3];
        nArray9[5 >> 3] = Short.MAX_VALUE & 0x2EF9;
        nArray9[--1] = 262146;
        int[] nArray10 = new int[--2];
        nArray10[2 & 5] = 64364;
        nArray10[3 & 5] = 3 >> 2;
        stringArray[--4] = ba.A(nArray9, nArray10, new int[3 & 4], new int[2 & 5], -1737086568, --4);
        int[] nArray11 = new int[--2];
        nArray11[3 & 4] = 43284;
        nArray11[4 ^ 5] = 196610;
        int[] nArray12 = new int[5 >> 1];
        nArray12[3 >> 2] = 0x7F & 0x5E;
        nArray12[3 & 5] = 2 & 5;
        stringArray[--5] = ba.A(nArray11, nArray12, new int[5 >> 3], new int[3 ^ 3], 1818237925, --3);
        int[] nArray13 = new int[1 ^ 3];
        nArray13[3 & 4] = -723336537;
        nArray13[3 >> 1] = 458754;
        int[] nArray14 = new int[1 ^ 3];
        nArray14[2 & 5] = 13365645;
        nArray14[5 >> 2] = 3 ^ 3;
        stringArray[0xE & 0x77] = ba.A(nArray13, nArray14, new int[3 ^ 3], new int[3 ^ 3], -1845643680, 0x27 & 0x5F);
        int[] nArray15 = new int[5 >> 1];
        nArray15[3 ^ 3] = 5727398;
        nArray15[5 >> 2] = 327682;
        int[] nArray16 = new int[5 >> 1];
        nArray16[3 ^ 3] = 55925;
        nArray16[4 ^ 5] = 3 ^ 3;
        stringArray[0x2F & 0x57] = ba.A(nArray15, nArray16, new int[5 >> 3], new int[3 & 4], 2091496649, --5);
        int[] nArray17 = new int[--2];
        nArray17[3 & 4] = 12388930;
        nArray17[2 ^ 3] = 393218;
        int[] nArray18 = new int[5 >> 1];
        nArray18[3 ^ 3] = 8436182;
        nArray18[--1] = 3 & 4;
        stringArray[0x3D & 0x4A] = ba.A(nArray17, nArray18, new int[2 & 5], new int[3 >> 2], 1705905140, 0x5F & 0x26);
        int[] nArray19 = new int[1 ^ 3];
        nArray19[3 ^ 3] = 65516;
        nArray19[1] = 262146;
        int[] nArray20 = new int[1 ^ 3];
        nArray20[0] = 43997;
        nArray20[1] = 0;
        stringArray[0x3D & 0x4B] = ba.A(nArray19, nArray20, new int[0], new int[0], 1100085396, --4);
        int[] nArray21 = new int[--2];
        nArray21[0] = 5066515;
        nArray21[1] = 393218;
        int[] nArray22 = new int[--2];
        nArray22[0] = 2276996;
        nArray22[1] = 0;
        stringArray[0x3A & 0x4F] = ba.A(nArray21, nArray22, new int[0], new int[0], -1832997878, 0x27 & 0x5E);
        int[] nArray23 = new int[2];
        nArray23[0] = 13808992;
        nArray23[1] = 327682;
        int[] nArray24 = new int[2];
        nArray24[0] = 34374;
        nArray24[1] = 0;
        stringArray[0x2F & 0x5B] = ba.A(nArray23, nArray24, new int[0], new int[0], -246291116, 5);
        int[] nArray25 = new int[2];
        nArray25[0] = 0x3267 & 0x7FBF;
        nArray25[1] = 262146;
        int[] nArray26 = new int[2];
        nArray26[0] = 59688;
        nArray26[1] = 0;
        stringArray[0xE & 0x7D] = ba.A(nArray25, nArray26, new int[0], new int[0], 874389190, 4);
        int[] nArray27 = new int[2];
        nArray27[0] = 34201;
        nArray27[1] = 262146;
        int[] nArray28 = new int[2];
        nArray28[0] = 36924;
        nArray28[1] = 0;
        stringArray[0x6D & 0x1F] = ba.A(nArray27, nArray28, new int[0], new int[0], -1204659319, 4);
        int[] nArray29 = new int[2];
        nArray29[0] = 16245697;
        nArray29[1] = 327682;
        int[] nArray30 = new int[2];
        nArray30[0] = 0x7D17 & 0x66E9;
        nArray30[1] = 0;
        stringArray[0x1F & 0x6E] = ba.A(nArray29, nArray30, new int[0], new int[0], 1807372200, 5);
        int[] nArray31 = new int[2];
        nArray31[0] = 12967488;
        nArray31[1] = 327682;
        int[] nArray32 = new int[2];
        nArray32[0] = 41725;
        nArray32[1] = 0;
        stringArray[0x1F & 0x6F] = ba.A(nArray31, nArray32, new int[0], new int[0], -979706231, 5);
        int[] nArray33 = new int[2];
        nArray33[0] = 2374576;
        nArray33[1] = 327682;
        int[] nArray34 = new int[2];
        nArray34[0] = 55104;
        nArray34[1] = 0;
        stringArray[0x56 & 0x39] = ba.A(nArray33, nArray34, new int[0], new int[0], 407516133, 5);
        int[] nArray35 = new int[2];
        nArray35[0] = 38649;
        nArray35[1] = 262146;
        int[] nArray36 = new int[2];
        nArray36[0] = Short.MAX_VALUE & 0x7623;
        nArray36[1] = 0;
        stringArray[0x55 & 0x3B] = ba.A(nArray35, nArray36, new int[0], new int[0], 1775818821, 4);
        int[] nArray37 = new int[2];
        nArray37[0] = 11912853;
        nArray37[1] = 327682;
        int[] nArray38 = new int[2];
        nArray38[0] = 64786;
        nArray38[1] = 0;
        stringArray[0x5A & 0x37] = ba.A(nArray37, nArray38, new int[0], new int[0], -1666520421, 5);
        int[] nArray39 = new int[2];
        nArray39[0] = 14130093;
        nArray39[1] = 327682;
        int[] nArray40 = new int[2];
        nArray40[0] = 61552;
        nArray40[1] = 0;
        stringArray[0x1B & 0x77] = ba.A(nArray39, nArray40, new int[0], new int[0], 1442718020, 5);
        int[] nArray41 = new int[2];
        nArray41[0] = 10217878;
        nArray41[1] = 327682;
        int[] nArray42 = new int[2];
        nArray42[0] = 54387;
        nArray42[1] = 0;
        stringArray[0x1D & 0x76] = ba.A(nArray41, nArray42, new int[0], new int[0], 835127253, 5);
        int[] nArray43 = new int[2];
        nArray43[0] = 39131;
        nArray43[1] = 262146;
        int[] nArray44 = new int[2];
        nArray44[0] = 61104;
        nArray44[1] = 0;
        stringArray[0x75 & 0x1F] = ba.A(nArray43, nArray44, new int[0], new int[0], -503016291, 4);
        int[] nArray45 = new int[2];
        nArray45[0] = 11255256;
        nArray45[1] = 327682;
        int[] nArray46 = new int[2];
        nArray46[0] = 64805;
        nArray46[1] = 0;
        stringArray[0x3E & 0x57] = ba.A(nArray45, nArray46, new int[0], new int[0], -531461454, 5);
        int[] nArray47 = new int[2];
        nArray47[0] = 11497028;
        nArray47[1] = 327682;
        int[] nArray48 = new int[2];
        nArray48[0] = 0x2FBF & 0x54FF;
        nArray48[1] = 0;
        stringArray[0x7F & 0x17] = ba.A(nArray47, nArray48, new int[0], new int[0], 114113423, 5);
        int[] nArray49 = new int[2];
        nArray49[0] = 40968;
        nArray49[1] = 262146;
        int[] nArray50 = new int[2];
        nArray50[0] = 16979;
        nArray50[1] = 0;
        stringArray[0x7E & 0x19] = ba.A(nArray49, nArray50, new int[0], new int[0], -865966374, 4);
        int[] nArray51 = new int[3];
        nArray51[0] = 1094460034;
        nArray51[1] = 80;
        nArray51[2] = 589826;
        int[] nArray52 = new int[2];
        nArray52[0] = 378991540;
        nArray52[1] = 0;
        stringArray[25] = ba.A(nArray51, nArray52, new int[0], new int[0], 1930213227, 9);
        int[] nArray53 = new int[2];
        nArray53[0] = 16252419;
        nArray53[1] = 327682;
        int[] nArray54 = new int[2];
        nArray54[0] = 52565;
        nArray54[1] = 0;
        stringArray[26] = ba.A(nArray53, nArray54, new int[0], new int[0], -461309674, 5);
        int[] nArray55 = new int[2];
        nArray55[0] = -146339087;
        nArray55[1] = 458754;
        int[] nArray56 = new int[2];
        nArray56[0] = 10579748;
        nArray56[1] = 0;
        stringArray[27] = ba.A(nArray55, nArray56, new int[0], new int[0], -902867249, 7);
        int[] nArray57 = new int[2];
        nArray57[0] = -2054639483;
        nArray57[1] = 458754;
        int[] nArray58 = new int[2];
        nArray58[0] = 1610862;
        nArray58[1] = 0;
        stringArray[28] = ba.A(nArray57, nArray58, new int[0], new int[0], 1039112208, 7);
        int[] nArray59 = new int[2];
        nArray59[0] = 14783590;
        nArray59[1] = 327682;
        int[] nArray60 = new int[2];
        nArray60[0] = 57897;
        nArray60[1] = 0;
        stringArray[29] = ba.A(nArray59, nArray60, new int[0], new int[0], 81669122, 5);
        K = stringArray;
        String[] stringArray2 = new String[30];
        int[] nArray61 = new int[2];
        nArray61[0] = 58686;
        nArray61[1] = 262146;
        int[] nArray62 = new int[2];
        nArray62[0] = 26141;
        nArray62[1] = 0;
        stringArray2[0] = ba.A(nArray61, nArray62, new int[0], new int[0], 896341592, 4);
        int[] nArray63 = new int[2];
        nArray63[0] = 59997;
        nArray63[1] = 196610;
        int[] nArray64 = new int[2];
        nArray64[0] = 132;
        nArray64[1] = 0;
        stringArray2[1] = ba.A(nArray63, nArray64, new int[0], new int[0], 20635598, 3);
        int[] nArray65 = new int[2];
        nArray65[0] = 16372679;
        nArray65[1] = 393218;
        int[] nArray66 = new int[2];
        nArray66[0] = 11311614;
        nArray66[1] = 0;
        stringArray2[2] = ba.A(nArray65, nArray66, new int[0], new int[0], -1341905268, 6);
        int[] nArray67 = new int[2];
        nArray67[0] = 809229385;
        nArray67[1] = 458754;
        int[] nArray68 = new int[2];
        nArray68[0] = 11302385;
        nArray68[1] = 0;
        stringArray2[3] = ba.A(nArray67, nArray68, new int[0], new int[0], -1807057741, 7);
        int[] nArray69 = new int[2];
        nArray69[0] = 5208;
        nArray69[1] = 262146;
        int[] nArray70 = new int[2];
        nArray70[0] = 43484;
        nArray70[1] = 0;
        stringArray2[4] = ba.A(nArray69, nArray70, new int[0], new int[0], 512160147, 4);
        int[] nArray71 = new int[2];
        nArray71[0] = 8384409;
        nArray71[1] = 327682;
        int[] nArray72 = new int[2];
        nArray72[0] = 58378;
        nArray72[1] = 0;
        stringArray2[5] = ba.A(nArray71, nArray72, new int[0], new int[0], -860901135, 5);
        int[] nArray73 = new int[2];
        nArray73[0] = 26106;
        nArray73[1] = 262146;
        int[] nArray74 = new int[2];
        nArray74[0] = 6877;
        nArray74[1] = 0;
        stringArray2[6] = ba.A(nArray73, nArray74, new int[0], new int[0], 577543514, 4);
        int[] nArray75 = new int[2];
        nArray75[0] = 17398;
        nArray75[1] = 262146;
        int[] nArray76 = new int[2];
        nArray76[0] = 26292;
        nArray76[1] = 0;
        stringArray2[7] = ba.A(nArray75, nArray76, new int[0], new int[0], -1235593305, 4);
        int[] nArray77 = new int[2];
        nArray77[0] = 16036706;
        nArray77[1] = 327682;
        int[] nArray78 = new int[2];
        nArray78[0] = 754;
        nArray78[1] = 0;
        stringArray2[8] = ba.A(nArray77, nArray78, new int[0], new int[0], 1608802850, 5);
        int[] nArray79 = new int[2];
        nArray79[0] = 1334522815;
        nArray79[1] = 458754;
        int[] nArray80 = new int[2];
        nArray80[0] = 14245717;
        nArray80[1] = 0;
        stringArray2[9] = ba.A(nArray79, nArray80, new int[0], new int[0], -961560565, 7);
        int[] nArray81 = new int[2];
        nArray81[0] = 7266941;
        nArray81[1] = 393218;
        int[] nArray82 = new int[2];
        nArray82[0] = 3405909;
        nArray82[1] = 0;
        stringArray2[10] = ba.A(nArray81, nArray82, new int[0], new int[0], 598267447, 6);
        int[] nArray83 = new int[2];
        nArray83[0] = 9967516;
        nArray83[1] = 327682;
        int[] nArray84 = new int[2];
        nArray84[0] = 13045;
        nArray84[1] = 0;
        stringArray2[11] = ba.A(nArray83, nArray84, new int[0], new int[0], 194462935, 5);
        int[] nArray85 = new int[2];
        nArray85[0] = 1565189742;
        nArray85[1] = 458754;
        int[] nArray86 = new int[2];
        nArray86[0] = 3532379;
        nArray86[1] = 0;
        stringArray2[12] = ba.A(nArray85, nArray86, new int[0], new int[0], 750319817, 7);
        int[] nArray87 = new int[2];
        nArray87[0] = 15501645;
        nArray87[1] = 393218;
        int[] nArray88 = new int[2];
        nArray88[0] = 9907808;
        nArray88[1] = 0;
        stringArray2[13] = ba.A(nArray87, nArray88, new int[0], new int[0], 995503767, 6);
        int[] nArray89 = new int[2];
        nArray89[0] = 10856774;
        nArray89[1] = 393218;
        int[] nArray90 = new int[2];
        nArray90[0] = 16242204;
        nArray90[1] = 0;
        stringArray2[14] = ba.A(nArray89, nArray90, new int[0], new int[0], -233287035, 6);
        int[] nArray91 = new int[2];
        nArray91[0] = -483435087;
        nArray91[1] = 458754;
        int[] nArray92 = new int[2];
        nArray92[0] = 4746306;
        nArray92[1] = 0;
        stringArray2[15] = ba.A(nArray91, nArray92, new int[0], new int[0], 36999114, 7);
        int[] nArray93 = new int[2];
        nArray93[0] = 14671408;
        nArray93[1] = 393218;
        int[] nArray94 = new int[2];
        nArray94[0] = 11947657;
        nArray94[1] = 0;
        stringArray2[16] = ba.A(nArray93, nArray94, new int[0], new int[0], 633141867, 6);
        int[] nArray95 = new int[2];
        nArray95[0] = 64875;
        nArray95[1] = 262146;
        int[] nArray96 = new int[2];
        nArray96[0] = 27228;
        nArray96[1] = 0;
        stringArray2[17] = ba.A(nArray95, nArray96, new int[0], new int[0], -2086895030, 4);
        int[] nArray97 = new int[2];
        nArray97[0] = 9830180;
        nArray97[1] = 327682;
        int[] nArray98 = new int[2];
        nArray98[0] = 46634;
        nArray98[1] = 0;
        stringArray2[18] = ba.A(nArray97, nArray98, new int[0], new int[0], -1572614233, 5);
        int[] nArray99 = new int[2];
        nArray99[0] = -1469260724;
        nArray99[1] = 458754;
        int[] nArray100 = new int[2];
        nArray100[0] = 5575536;
        nArray100[1] = 0;
        stringArray2[19] = ba.A(nArray99, nArray100, new int[0], new int[0], -1479373817, 7);
        int[] nArray101 = new int[2];
        nArray101[0] = 13023470;
        nArray101[1] = 327682;
        int[] nArray102 = new int[2];
        nArray102[0] = 55477;
        nArray102[1] = 0;
        stringArray2[20] = ba.A(nArray101, nArray102, new int[0], new int[0], 1184900697, 5);
        int[] nArray103 = new int[2];
        nArray103[0] = 30936;
        nArray103[1] = 262146;
        int[] nArray104 = new int[2];
        nArray104[0] = 47643;
        nArray104[1] = 0;
        stringArray2[21] = ba.A(nArray103, nArray104, new int[0], new int[0], 334818457, 4);
        int[] nArray105 = new int[2];
        nArray105[0] = 4729;
        nArray105[1] = 262146;
        int[] nArray106 = new int[2];
        nArray106[0] = 12869;
        nArray106[1] = 0;
        stringArray2[22] = ba.A(nArray105, nArray106, new int[0], new int[0], 2077053832, 4);
        int[] nArray107 = new int[2];
        nArray107[0] = 7507270;
        nArray107[1] = 327682;
        int[] nArray108 = new int[2];
        nArray108[0] = 1902;
        nArray108[1] = 0;
        stringArray2[23] = ba.A(nArray107, nArray108, new int[0], new int[0], -1139842880, 5);
        int[] nArray109 = new int[2];
        nArray109[0] = 16002468;
        nArray109[1] = 327682;
        int[] nArray110 = new int[2];
        nArray110[0] = 42314;
        nArray110[1] = 0;
        stringArray2[24] = ba.A(nArray109, nArray110, new int[0], new int[0], 710464879, 5);
        int[] nArray111 = new int[2];
        nArray111[0] = 1910205;
        nArray111[1] = 327682;
        int[] nArray112 = new int[2];
        nArray112[0] = 35481;
        nArray112[1] = 0;
        stringArray2[25] = ba.A(nArray111, nArray112, new int[0], new int[0], -1060663470, 5);
        int[] nArray113 = new int[2];
        nArray113[0] = 51191;
        nArray113[1] = 262146;
        int[] nArray114 = new int[2];
        nArray114[0] = 39863;
        nArray114[1] = 0;
        stringArray2[26] = ba.A(nArray113, nArray114, new int[0], new int[0], 375960199, 4);
        int[] nArray115 = new int[2];
        nArray115[0] = 21656;
        nArray115[1] = 262146;
        int[] nArray116 = new int[2];
        nArray116[0] = 37576;
        nArray116[1] = 0;
        stringArray2[27] = ba.A(nArray115, nArray116, new int[0], new int[0], 1023867574, 4);
        int[] nArray117 = new int[2];
        nArray117[0] = 48165;
        nArray117[1] = 196610;
        int[] nArray118 = new int[2];
        nArray118[0] = 178;
        nArray118[1] = 0;
        stringArray2[28] = ba.A(nArray117, nArray118, new int[0], new int[0], -1568066101, 3);
        int[] nArray119 = new int[2];
        nArray119[0] = 39328;
        nArray119[1] = 196610;
        int[] nArray120 = new int[2];
        nArray120[0] = 189;
        nArray120[1] = 0;
        stringArray2[29] = ba.A(nArray119, nArray120, new int[0], new int[0], -1876884846, 3);
        D = stringArray2;
        String[] stringArray3 = new String[20];
        stringArray3[0] = "X";
        stringArray3[1] = "Z";
        int[] nArray121 = new int[2];
        nArray121[0] = 215;
        nArray121[1] = 131074;
        int[] nArray122 = new int[2];
        nArray122[0] = 46;
        nArray122[1] = 0;
        stringArray3[2] = ba.A(nArray121, nArray122, new int[0], new int[0], -203348914, 2);
        int[] nArray123 = new int[2];
        nArray123[0] = 84;
        nArray123[1] = 131074;
        int[] nArray124 = new int[2];
        nArray124[0] = 213;
        nArray124[1] = 0;
        stringArray3[3] = ba.A(nArray123, nArray124, new int[0], new int[0], -19861284, 2);
        int[] nArray125 = new int[2];
        nArray125[0] = 198;
        nArray125[1] = 131074;
        int[] nArray126 = new int[2];
        nArray126[0] = 153;
        nArray126[1] = 0;
        stringArray3[4] = ba.A(nArray125, nArray126, new int[0], new int[0], -211590266, 2);
        int[] nArray127 = new int[2];
        nArray127[0] = 46370;
        nArray127[1] = 196610;
        int[] nArray128 = new int[2];
        nArray128[0] = 71;
        nArray128[1] = 0;
        stringArray3[5] = ba.A(nArray127, nArray128, new int[0], new int[0], 1261767569, 3);
        int[] nArray129 = new int[2];
        nArray129[0] = 52255;
        nArray129[1] = 196610;
        int[] nArray130 = new int[2];
        nArray130[0] = 183;
        nArray130[1] = 0;
        stringArray3[6] = ba.A(nArray129, nArray130, new int[0], new int[0], -838178093, 3);
        int[] nArray131 = new int[2];
        nArray131[0] = 37179;
        nArray131[1] = 262146;
        int[] nArray132 = new int[2];
        nArray132[0] = 63537;
        nArray132[1] = 0;
        stringArray3[7] = ba.A(nArray131, nArray132, new int[0], new int[0], -565954708, 4);
        int[] nArray133 = new int[2];
        nArray133[0] = 61085;
        nArray133[1] = 262146;
        int[] nArray134 = new int[2];
        nArray134[0] = 33224;
        nArray134[1] = 0;
        stringArray3[8] = ba.A(nArray133, nArray134, new int[0], new int[0], -662166196, 4);
        int[] nArray135 = new int[2];
        nArray135[0] = 45752;
        nArray135[1] = 262146;
        int[] nArray136 = new int[2];
        nArray136[0] = 5035;
        nArray136[1] = 0;
        stringArray3[9] = ba.A(nArray135, nArray136, new int[0], new int[0], 916573358, 4);
        int[] nArray137 = new int[2];
        nArray137[0] = 171;
        nArray137[1] = 131074;
        int[] nArray138 = new int[2];
        nArray138[0] = 151;
        nArray138[1] = 0;
        stringArray3[10] = ba.A(nArray137, nArray138, new int[0], new int[0], -328908539, 2);
        int[] nArray139 = new int[2];
        nArray139[0] = 58903;
        nArray139[1] = 196610;
        int[] nArray140 = new int[2];
        nArray140[0] = 107;
        nArray140[1] = 0;
        stringArray3[11] = ba.A(nArray139, nArray140, new int[0], new int[0], -262937736, 3);
        int[] nArray141 = new int[2];
        nArray141[0] = 72;
        nArray141[1] = 131074;
        int[] nArray142 = new int[2];
        nArray142[0] = 180;
        nArray142[1] = 0;
        stringArray3[12] = ba.A(nArray141, nArray142, new int[0], new int[0], 636365309, 2);
        int[] nArray143 = new int[2];
        nArray143[0] = 33591;
        nArray143[1] = 196610;
        int[] nArray144 = new int[2];
        nArray144[0] = 220;
        nArray144[1] = 0;
        stringArray3[13] = ba.A(nArray143, nArray144, new int[0], new int[0], -2002449324, 3);
        int[] nArray145 = new int[2];
        nArray145[0] = 25438;
        nArray145[1] = 196610;
        int[] nArray146 = new int[2];
        nArray146[0] = 213;
        nArray146[1] = 0;
        stringArray3[14] = ba.A(nArray145, nArray146, new int[0], new int[0], -106782103, 3);
        int[] nArray147 = new int[2];
        nArray147[0] = 48891;
        nArray147[1] = 196610;
        int[] nArray148 = new int[2];
        nArray148[0] = 158;
        nArray148[1] = 0;
        stringArray3[15] = ba.A(nArray147, nArray148, new int[0], new int[0], -845377271, 3);
        int[] nArray149 = new int[2];
        nArray149[0] = 1675;
        nArray149[1] = 196610;
        int[] nArray150 = new int[2];
        nArray150[0] = 227;
        nArray150[1] = 0;
        stringArray3[16] = ba.A(nArray149, nArray150, new int[0], new int[0], -424459113, 3);
        int[] nArray151 = new int[2];
        nArray151[0] = 3369;
        nArray151[1] = 196610;
        int[] nArray152 = new int[2];
        nArray152[0] = 221;
        nArray152[1] = 0;
        stringArray3[17] = ba.A(nArray151, nArray152, new int[0], new int[0], 1700557514, 3);
        int[] nArray153 = new int[2];
        nArray153[0] = 33662;
        nArray153[1] = 196610;
        int[] nArray154 = new int[2];
        nArray154[0] = 169;
        nArray154[1] = 0;
        stringArray3[18] = ba.A(nArray153, nArray154, new int[0], new int[0], -1206737576, 3);
        int[] nArray155 = new int[2];
        nArray155[0] = 6386;
        nArray155[1] = 196610;
        int[] nArray156 = new int[2];
        nArray156[0] = 5;
        nArray156[1] = 0;
        stringArray3[19] = ba.A(nArray155, nArray156, new int[0], new int[0], 1144963863, 3);
        J = stringArray3;
        String[] stringArray4 = new String[50];
        int[] nArray157 = new int[3];
        nArray157[0] = -405913992;
        nArray157[1] = 55;
        nArray157[2] = 655362;
        int[] nArray158 = new int[3];
        nArray158[0] = -616646583;
        nArray158[1] = 40;
        nArray158[2] = 0;
        stringArray4[0] = ba.A(nArray157, nArray158, new int[0], new int[0], -4901322, 10);
        int[] nArray159 = new int[3];
        nArray159[0] = -145018711;
        nArray159[1] = 29174;
        nArray159[2] = 786434;
        int[] nArray160 = new int[3];
        nArray160[0] = 1425841342;
        nArray160[1] = 63665;
        nArray160[2] = 0;
        stringArray4[1] = ba.A(nArray159, nArray160, new int[0], new int[0], 1234515479, 12);
        int[] nArray161 = new int[3];
        nArray161[0] = -751267007;
        nArray161[1] = 8587;
        nArray161[2] = 786434;
        int[] nArray162 = new int[3];
        nArray162[0] = -1218256897;
        nArray162[1] = 45642;
        nArray162[2] = 0;
        stringArray4[2] = ba.A(nArray161, nArray162, new int[0], new int[0], 1682283386, 12);
        int[] nArray163 = new int[3];
        nArray163[0] = 457680353;
        nArray163[1] = 22812;
        nArray163[2] = 786434;
        int[] nArray164 = new int[3];
        nArray164[0] = 301638357;
        nArray164[1] = 42344;
        nArray164[2] = 0;
        stringArray4[3] = ba.A(nArray163, nArray164, new int[0], new int[0], -36408358, 12);
        int[] nArray165 = new int[3];
        nArray165[0] = 1007611540;
        nArray165[1] = 21380;
        nArray165[2] = 786434;
        int[] nArray166 = new int[3];
        nArray166[0] = -145946666;
        nArray166[1] = 7457;
        nArray166[2] = 0;
        stringArray4[4] = ba.A(nArray165, nArray166, new int[0], new int[0], 145125892, 12);
        int[] nArray167 = new int[3];
        nArray167[0] = 1396303635;
        nArray167[1] = 25656;
        nArray167[2] = 720898;
        int[] nArray168 = new int[3];
        nArray168[0] = -689139002;
        nArray168[1] = 91;
        nArray168[2] = 0;
        stringArray4[5] = ba.A(nArray167, nArray168, new int[0], new int[0], -1443669797, 11);
        int[] nArray169 = new int[3];
        nArray169[0] = -1709470890;
        nArray169[1] = 5;
        nArray169[2] = 655362;
        int[] nArray170 = new int[3];
        nArray170[0] = -948593351;
        nArray170[1] = 123;
        nArray170[2] = 0;
        stringArray4[6] = ba.A(nArray169, nArray170, new int[0], new int[0], -1110794678, 10);
        int[] nArray171 = new int[3];
        nArray171[0] = 580699719;
        nArray171[1] = 6401;
        nArray171[2] = 786434;
        int[] nArray172 = new int[3];
        nArray172[0] = -1056802234;
        nArray172[1] = 27602;
        nArray172[2] = 0;
        stringArray4[7] = ba.A(nArray171, nArray172, new int[0], new int[0], 1980312578, 12);
        int[] nArray173 = new int[3];
        nArray173[0] = -557855920;
        nArray173[1] = 170;
        nArray173[2] = 589826;
        int[] nArray174 = new int[2];
        nArray174[0] = 142034229;
        nArray174[1] = 0;
        stringArray4[8] = ba.A(nArray173, nArray174, new int[0], new int[0], -1805770451, 9);
        int[] nArray175 = new int[2];
        nArray175[0] = 1073421908;
        nArray175[1] = 524290;
        int[] nArray176 = new int[2];
        nArray176[0] = -2098626168;
        nArray176[1] = 0;
        stringArray4[9] = ba.A(nArray175, nArray176, new int[0], new int[0], -1967009007, 8);
        int[] nArray177 = new int[3];
        nArray177[0] = 688014976;
        nArray177[1] = 4993;
        nArray177[2] = 786434;
        int[] nArray178 = new int[3];
        nArray178[0] = -602627033;
        nArray178[1] = 65053;
        nArray178[2] = 0;
        stringArray4[10] = ba.A(nArray177, nArray178, new int[0], new int[0], 1343295044, 12);
        int[] nArray179 = new int[3];
        nArray179[0] = -2011864318;
        nArray179[1] = 109;
        nArray179[2] = 655362;
        int[] nArray180 = new int[3];
        nArray180[0] = 690995272;
        nArray180[1] = 178;
        nArray180[2] = 0;
        stringArray4[11] = ba.A(nArray179, nArray180, new int[0], new int[0], -2027999499, 10);
        int[] nArray181 = new int[3];
        nArray181[0] = -1081223837;
        nArray181[1] = 36;
        nArray181[2] = 655362;
        int[] nArray182 = new int[3];
        nArray182[0] = -702310872;
        nArray182[1] = 171;
        nArray182[2] = 0;
        stringArray4[12] = ba.A(nArray181, nArray182, new int[0], new int[0], 1756578184, 10);
        int[] nArray183 = new int[3];
        nArray183[0] = 975339159;
        nArray183[1] = 50;
        nArray183[2] = 655362;
        int[] nArray184 = new int[3];
        nArray184[0] = -748873273;
        nArray184[1] = 9;
        nArray184[2] = 0;
        stringArray4[13] = ba.A(nArray183, nArray184, new int[0], new int[0], 1446760017, 10);
        int[] nArray185 = new int[3];
        nArray185[0] = -689489487;
        nArray185[1] = 85;
        nArray185[2] = 655362;
        int[] nArray186 = new int[3];
        nArray186[0] = 1158686489;
        nArray186[1] = 108;
        nArray186[2] = 0;
        stringArray4[14] = ba.A(nArray185, nArray186, new int[0], new int[0], 1226534797, 10);
        int[] nArray187 = new int[3];
        nArray187[0] = 2116008000;
        nArray187[1] = 38;
        nArray187[2] = 589826;
        int[] nArray188 = new int[2];
        nArray188[0] = -1493896123;
        nArray188[1] = 0;
        stringArray4[15] = ba.A(nArray187, nArray188, new int[0], new int[0], -1328855905, 9);
        int[] nArray189 = new int[3];
        nArray189[0] = -480253418;
        nArray189[1] = 77;
        nArray189[2] = 589826;
        int[] nArray190 = new int[2];
        nArray190[0] = -1126996425;
        nArray190[1] = 0;
        stringArray4[16] = ba.A(nArray189, nArray190, new int[0], new int[0], -1453801531, 9);
        int[] nArray191 = new int[3];
        nArray191[0] = -1158475038;
        nArray191[1] = 15836;
        nArray191[2] = 720898;
        int[] nArray192 = new int[3];
        nArray192[0] = -651268018;
        nArray192[1] = 140;
        nArray192[2] = 0;
        stringArray4[17] = ba.A(nArray191, nArray192, new int[0], new int[0], -1926269357, 11);
        int[] nArray193 = new int[3];
        nArray193[0] = -1202647825;
        nArray193[1] = 175;
        nArray193[2] = 655362;
        int[] nArray194 = new int[3];
        nArray194[0] = 251385718;
        nArray194[1] = 109;
        nArray194[2] = 0;
        stringArray4[18] = ba.A(nArray193, nArray194, new int[0], new int[0], 74497553, 10);
        int[] nArray195 = new int[3];
        nArray195[0] = -2005565109;
        nArray195[1] = 65384;
        nArray195[2] = 786434;
        int[] nArray196 = new int[3];
        nArray196[0] = -668238489;
        nArray196[1] = 28478;
        nArray196[2] = 0;
        stringArray4[19] = ba.A(nArray195, nArray196, new int[0], new int[0], 6193966, 12);
        int[] nArray197 = new int[2];
        nArray197[0] = 503414666;
        nArray197[1] = 524290;
        int[] nArray198 = new int[2];
        nArray198[0] = 1042238754;
        nArray198[1] = 0;
        stringArray4[20] = ba.A(nArray197, nArray198, new int[0], new int[0], -1833801463, 8);
        int[] nArray199 = new int[3];
        nArray199[0] = 1900539190;
        nArray199[1] = 19;
        nArray199[2] = 655362;
        int[] nArray200 = new int[3];
        nArray200[0] = 350563749;
        nArray200[1] = 173;
        nArray200[2] = 0;
        stringArray4[21] = ba.A(nArray199, nArray200, new int[0], new int[0], 1891113067, 10);
        int[] nArray201 = new int[2];
        nArray201[0] = 1294570724;
        nArray201[1] = 524290;
        int[] nArray202 = new int[2];
        nArray202[0] = 957747523;
        nArray202[1] = 0;
        stringArray4[22] = ba.A(nArray201, nArray202, new int[0], new int[0], -1248119616, 8);
        int[] nArray203 = new int[3];
        nArray203[0] = -1027076791;
        nArray203[1] = 27;
        nArray203[2] = 589826;
        int[] nArray204 = new int[2];
        nArray204[0] = -2065939806;
        nArray204[1] = 0;
        stringArray4[23] = ba.A(nArray203, nArray204, new int[0], new int[0], 978140989, 9);
        int[] nArray205 = new int[3];
        nArray205[0] = 533426270;
        nArray205[1] = 239;
        nArray205[2] = 655362;
        int[] nArray206 = new int[3];
        nArray206[0] = 663534907;
        nArray206[1] = 79;
        nArray206[2] = 0;
        stringArray4[24] = ba.A(nArray205, nArray206, new int[0], new int[0], -472869448, 10);
        int[] nArray207 = new int[3];
        nArray207[0] = 1888035963;
        nArray207[1] = 27697;
        nArray207[2] = 720898;
        int[] nArray208 = new int[3];
        nArray208[0] = -1270512172;
        nArray208[1] = 60;
        nArray208[2] = 0;
        stringArray4[25] = ba.A(nArray207, nArray208, new int[0], new int[0], 1388010385, 11);
        int[] nArray209 = new int[3];
        nArray209[0] = 747163768;
        nArray209[1] = 21582;
        nArray209[2] = 786434;
        int[] nArray210 = new int[3];
        nArray210[0] = 1274854247;
        nArray210[1] = 64958;
        nArray210[2] = 0;
        stringArray4[26] = ba.A(nArray209, nArray210, new int[0], new int[0], -1210224980, 12);
        int[] nArray211 = new int[3];
        nArray211[0] = -71686554;
        nArray211[1] = 194;
        nArray211[2] = 655362;
        int[] nArray212 = new int[3];
        nArray212[0] = 1335369254;
        nArray212[1] = 177;
        nArray212[2] = 0;
        stringArray4[27] = ba.A(nArray211, nArray212, new int[0], new int[0], -1216160436, 10);
        int[] nArray213 = new int[3];
        nArray213[0] = 1064540200;
        nArray213[1] = 34380;
        nArray213[2] = 720898;
        int[] nArray214 = new int[3];
        nArray214[0] = -249972758;
        nArray214[1] = 70;
        nArray214[2] = 0;
        stringArray4[28] = ba.A(nArray213, nArray214, new int[0], new int[0], -1601334958, 11);
        int[] nArray215 = new int[3];
        nArray215[0] = 152706584;
        nArray215[1] = 7491;
        nArray215[2] = 786434;
        int[] nArray216 = new int[3];
        nArray216[0] = 1790984603;
        nArray216[1] = 49956;
        nArray216[2] = 0;
        stringArray4[29] = ba.A(nArray215, nArray216, new int[0], new int[0], -1354578420, 12);
        int[] nArray217 = new int[3];
        nArray217[0] = -569466005;
        nArray217[1] = 156;
        nArray217[2] = 655362;
        int[] nArray218 = new int[3];
        nArray218[0] = 554161203;
        nArray218[1] = 56;
        nArray218[2] = 0;
        stringArray4[30] = ba.A(nArray217, nArray218, new int[0], new int[0], 1189935390, 10);
        int[] nArray219 = new int[3];
        nArray219[0] = 792097122;
        nArray219[1] = 152;
        nArray219[2] = 589826;
        int[] nArray220 = new int[2];
        nArray220[0] = 1036144149;
        nArray220[1] = 0;
        stringArray4[31] = ba.A(nArray219, nArray220, new int[0], new int[0], -1910032559, 9);
        int[] nArray221 = new int[2];
        nArray221[0] = 927470720;
        nArray221[1] = 458754;
        int[] nArray222 = new int[2];
        nArray222[0] = 7319875;
        nArray222[1] = 0;
        stringArray4[32] = ba.A(nArray221, nArray222, new int[0], new int[0], -1181785359, 7);
        int[] nArray223 = new int[2];
        nArray223[0] = 527222716;
        nArray223[1] = 524290;
        int[] nArray224 = new int[2];
        nArray224[0] = 1964904635;
        nArray224[1] = 0;
        stringArray4[33] = ba.A(nArray223, nArray224, new int[0], new int[0], 932182992, 8);
        int[] nArray225 = new int[3];
        nArray225[0] = 1955566809;
        nArray225[1] = 218;
        nArray225[2] = 655362;
        int[] nArray226 = new int[3];
        nArray226[0] = -443340605;
        nArray226[1] = 162;
        nArray226[2] = 0;
        stringArray4[34] = ba.A(nArray225, nArray226, new int[0], new int[0], 775903037, 10);
        int[] nArray227 = new int[3];
        nArray227[0] = -679055020;
        nArray227[1] = 79;
        nArray227[2] = 655362;
        int[] nArray228 = new int[3];
        nArray228[0] = 1983486620;
        nArray228[1] = 156;
        nArray228[2] = 0;
        stringArray4[35] = ba.A(nArray227, nArray228, new int[0], new int[0], 1003366301, 10);
        int[] nArray229 = new int[2];
        nArray229[0] = 4413251;
        nArray229[1] = 393218;
        int[] nArray230 = new int[2];
        nArray230[0] = 2349145;
        nArray230[1] = 0;
        stringArray4[36] = ba.A(nArray229, nArray230, new int[0], new int[0], -224556605, 6);
        int[] nArray231 = new int[2];
        nArray231[0] = 9467066;
        nArray231[1] = 393218;
        int[] nArray232 = new int[2];
        nArray232[0] = 14603408;
        nArray232[1] = 0;
        stringArray4[37] = ba.A(nArray231, nArray232, new int[0], new int[0], 1743324188, 6);
        int[] nArray233 = new int[2];
        nArray233[0] = -352039429;
        nArray233[1] = 458754;
        int[] nArray234 = new int[2];
        nArray234[0] = 12778194;
        nArray234[1] = 0;
        stringArray4[38] = ba.A(nArray233, nArray234, new int[0], new int[0], -433051123, 7);
        int[] nArray235 = new int[2];
        nArray235[0] = 12700294;
        nArray235[1] = 393218;
        int[] nArray236 = new int[2];
        nArray236[0] = 5213790;
        nArray236[1] = 0;
        stringArray4[39] = ba.A(nArray235, nArray236, new int[0], new int[0], 806615109, 6);
        int[] nArray237 = new int[3];
        nArray237[0] = 1398534948;
        nArray237[1] = 115;
        nArray237[2] = 589826;
        int[] nArray238 = new int[2];
        nArray238[0] = 1941655418;
        nArray238[1] = 0;
        stringArray4[40] = ba.A(nArray237, nArray238, new int[0], new int[0], -563843606, 9);
        int[] nArray239 = new int[3];
        nArray239[0] = 1237781546;
        nArray239[1] = 181;
        nArray239[2] = 589826;
        int[] nArray240 = new int[2];
        nArray240[0] = 1185709325;
        nArray240[1] = 0;
        stringArray4[41] = ba.A(nArray239, nArray240, new int[0], new int[0], 1423448279, 9);
        int[] nArray241 = new int[2];
        nArray241[0] = 91619149;
        nArray241[1] = 458754;
        int[] nArray242 = new int[2];
        nArray242[0] = 12691131;
        nArray242[1] = 0;
        stringArray4[42] = ba.A(nArray241, nArray242, new int[0], new int[0], -1709745662, 7);
        int[] nArray243 = new int[2];
        nArray243[0] = 3013993;
        nArray243[1] = 393218;
        int[] nArray244 = new int[2];
        nArray244[0] = 5937698;
        nArray244[1] = 0;
        stringArray4[43] = ba.A(nArray243, nArray244, new int[0], new int[0], 1092194867, 6);
        int[] nArray245 = new int[2];
        nArray245[0] = 9887031;
        nArray245[1] = 393218;
        int[] nArray246 = new int[2];
        nArray246[0] = 781798;
        nArray246[1] = 0;
        stringArray4[44] = ba.A(nArray245, nArray246, new int[0], new int[0], 917871693, 6);
        int[] nArray247 = new int[3];
        nArray247[0] = 498446166;
        nArray247[1] = 65005;
        nArray247[2] = 786434;
        int[] nArray248 = new int[3];
        nArray248[0] = -1853262970;
        nArray248[1] = 9021;
        nArray248[2] = 0;
        stringArray4[45] = ba.A(nArray247, nArray248, new int[0], new int[0], 473807380, 12);
        int[] nArray249 = new int[2];
        nArray249[0] = 2641194;
        nArray249[1] = 393218;
        int[] nArray250 = new int[2];
        nArray250[0] = 396466;
        nArray250[1] = 0;
        stringArray4[46] = ba.A(nArray249, nArray250, new int[0], new int[0], 253541320, 6);
        int[] nArray251 = new int[3];
        nArray251[0] = -442215978;
        nArray251[1] = 148;
        nArray251[2] = 655362;
        int[] nArray252 = new int[3];
        nArray252[0] = -1724827520;
        nArray252[1] = 223;
        nArray252[2] = 0;
        stringArray4[47] = ba.A(nArray251, nArray252, new int[0], new int[0], 1791822682, 10);
        int[] nArray253 = new int[3];
        nArray253[0] = 901041338;
        nArray253[1] = 20722;
        nArray253[2] = 786434;
        int[] nArray254 = new int[3];
        nArray254[0] = 2141422359;
        nArray254[1] = 24904;
        nArray254[2] = 0;
        stringArray4[48] = ba.A(nArray253, nArray254, new int[0], new int[0], 1734216448, 12);
        int[] nArray255 = new int[2];
        nArray255[0] = 304501941;
        nArray255[1] = 524290;
        int[] nArray256 = new int[2];
        nArray256[0] = 1785354757;
        nArray256[1] = 0;
        stringArray4[49] = ba.A(nArray255, nArray256, new int[0], new int[0], 925475350, 8);
        i = stringArray4;
        G = new Random();
    }

    private /* synthetic */ void A(UUID uUID, PlayerRef playerRef, String string, sa sa2, World world, CompletableFuture completableFuture, PlayerRef playerRef2) {
        Ia.A(790, new Object[]{this, uUID, playerRef, string, sa2, world, completableFuture, playerRef2});
    }

    public /* synthetic */ boolean c(@Nonnull String string) {
        return (Boolean)Ia.A(791, new Object[]{this, string});
    }

    private static /* synthetic */ Void A(CompletableFuture completableFuture, Throwable throwable) {
        return (Void)Ia.A(792, new Object[]{completableFuture, throwable});
    }

    public /* synthetic */ boolean A(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(793, new Object[]{this, uUID});
    }

    private /* synthetic */ void A(@Nonnull World world, @Nonnull UUID uUID, @Nonnull String string) {
        Ia.A(794, new Object[]{this, world, uUID, string});
    }

    public /* synthetic */ int A() {
        return (Integer)Ia.A(795, new Object[]{this});
    }

    private /* synthetic */ void A(AddPlayerToWorldEvent addPlayerToWorldEvent) {
        Ia.A(796, new Object[]{this, addPlayerToWorldEvent});
    }

    public /* synthetic */ void A(@Nonnull String string) {
        Ia.A(797, new Object[]{this, string});
    }

    private /* synthetic */ void A(Ref ref, Vector3d vector3d, float f2) {
        Ia.A(798, new Object[]{this, ref, vector3d, Float.valueOf(f2)});
    }

    private static /* synthetic */ void A(Ref ref, Store store) {
        Ia.A(799, new Object[]{ref, store});
    }

    @Nonnull
    public /* synthetic */ CompletableFuture A(@Nonnull World world, @Nonnull String string, @Nonnull Vector3d vector3d) {
        return (CompletableFuture)Ia.A(800, new Object[]{this, world, string, vector3d});
    }

    @Nonnull
    public /* synthetic */ List A() {
        return (List)Ia.A(801, new Object[]{this});
    }

    private /* synthetic */ void A() {
        Ia.A(802, new Object[]{this});
    }

    @Nonnull
    public /* synthetic */ CompletableFuture A(@Nonnull World world, @Nonnull String string, @Nonnull Vector3d vector3d, @Nullable PlayerSkin playerSkin, @Nonnull sa sa2) {
        return (CompletableFuture)Ia.A(803, new Object[]{this, world, string, vector3d, playerSkin, sa2});
    }

    @Nullable
    public /* synthetic */ Vector3d A(@Nonnull String string) {
        return (Vector3d)Ia.A(804, new Object[]{this, string});
    }

    private /* synthetic */ void A(@Nonnull UUID uUID, @Nonnull PlayerRef playerRef) {
        Ia.A(805, new Object[]{this, uUID, playerRef});
    }

    public /* synthetic */ boolean A(@Nonnull String string) {
        return (Boolean)Ia.A(806, new Object[]{this, string});
    }

    @Nullable
    public /* synthetic */ PlayerRef A(@Nonnull String string) {
        return (PlayerRef)Ia.A(807, new Object[]{this, string});
    }

    private /* synthetic */ void A(@Nonnull Holder holder, @Nonnull PlayerRef playerRef, @Nonnull ChunkTracker chunkTracker, @Nonnull UUID uUID, @Nullable PlayerSkin playerSkin, @Nonnull Ua ua2, @Nonnull String string, @Nonnull sa sa2) {
        Ia.A(808, new Object[]{this, holder, playerRef, chunkTracker, uUID, playerSkin, ua2, string, sa2});
    }

    @Nullable
    public /* synthetic */ PlayerRef A(@Nonnull UUID uUID) {
        return (PlayerRef)Ia.A(809, new Object[]{this, uUID});
    }

    private /* synthetic */ void A(@Nonnull PlayerRef playerRef, @Nonnull sa sa2) {
        Ia.A(810, new Object[]{this, playerRef, sa2});
    }

    public /* synthetic */ ua(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        ua ua2;
        ua ua3 = object;
        Object object = blockShieldPlugin;
        ua a2 = ua3;
        ua ua4 = a2;
        ua4.f = new ConcurrentHashMap();
        ua ua5 = a2;
        a2.j = new ConcurrentHashMap();
        a2.e = object;
        C = a2;
        try {
            int[] nArray = new int[--2];
            nArray[2 & 5] = -733441627;
            nArray[3 >> 1] = 458754;
            int[] nArray2 = new int[5 >> 1];
            nArray2[5 >> 3] = 8468890;
            nArray2[3 & 5] = 3 ^ 3;
            a2.L = Universe.class.getDeclaredField(ba.A(nArray, nArray2, new int[3 & 4], new int[3 & 4], 1013243692, 0x57 & 0x2F));
            a2.L.setAccessible(--1 != 0);
            ua2 = a2;
        } catch (Exception exception) {
            ua2 = a2;
        }
        ua2.A();
    }

    public /* synthetic */ boolean A(@Nonnull String string, @Nonnull Vector3d vector3d, float f2) {
        return (Boolean)Ia.A(811, new Object[]{this, string, vector3d, Float.valueOf(f2)});
    }

    @Nonnull
    private /* synthetic */ MovementStatesComponent A() {
        return (MovementStatesComponent)Ia.A(812, new Object[]{this});
    }
}

