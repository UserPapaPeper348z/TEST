/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class N {
    private static final /* synthetic */ double L = 0.05;
    private static final /* synthetic */ Set K;
    private static final /* synthetic */ double f = 0.8;
    private static final /* synthetic */ double G = 0.15;
    private static final /* synthetic */ int C = 50;
    private final /* synthetic */ Map i;
    private final /* synthetic */ Map J;
    private final /* synthetic */ long j;

    private static /* synthetic */ boolean A(long l2, E e2) {
        return (Boolean)Ia.A(132, new Object[]{l2, e2});
    }

    public /* synthetic */ void A(int n2, int n3, int n4, String string) {
        Ia.A(133, new Object[]{this, n2, n3, n4, string});
    }

    static {
        Object[] objectArray = new String[0x6D & 0x36];
        int[] nArray = new int[--3];
        int n2 = 3 & 4;
        nArray[n2] = 843129096;
        nArray[4 ^ 5] = 0xBBC & 0x74FB;
        nArray[--2] = 655362;
        int[] nArray2 = new int[--3];
        nArray2[3 >> 2] = -1386223503;
        nArray2[--1] = 0x3FAA & 0x40DD;
        nArray2[--2] = 3 ^ 3;
        objectArray[n2] = ba.A(nArray, nArray2, new int[3 & 4], new int[3 & 4], 154542433, 0x2F & 0x5A);
        int[] nArray3 = new int[5 >> 1];
        nArray3[3 >> 2] = 429531622;
        int n3 = --1;
        nArray3[n3] = 458754;
        int[] nArray4 = new int[1 ^ 3];
        nArray4[3 ^ 3] = 7483773;
        nArray4[4 ^ 5] = 5 >> 3;
        objectArray[n3] = ba.A(nArray3, nArray4, new int[3 >> 2], new int[3 >> 2], -1270052624, 0x57 & 0x2F);
        int[] nArray5 = new int[--2];
        nArray5[2 & 5] = 1004155080;
        nArray5[--1] = 524290;
        int n4 = 5 >> 1;
        int[] nArray6 = new int[n4];
        nArray6[3 & 4] = -2010643480;
        nArray6[2 ^ 3] = 3 >> 2;
        objectArray[n4] = ba.A(nArray5, nArray6, new int[3 >> 2], new int[5 >> 3], -2010250307, 0x7A & 0xD);
        int[] nArray7 = new int[1 ^ 3];
        nArray7[5 >> 3] = -745512699;
        nArray7[3 >> 1] = 524290;
        int[] nArray8 = new int[1 ^ 3];
        nArray8[3 ^ 3] = -2030533748;
        nArray8[--1] = 3 >> 2;
        objectArray[--3] = ba.A(nArray7, nArray8, new int[5 >> 3], new int[3 ^ 3], 442185741, 0x7B & 0xC);
        int[] nArray9 = new int[--3];
        nArray9[3 & 4] = 1651803928;
        nArray9[--1] = 0x5F & 0x2E;
        nArray9[1 ^ 3] = 655362;
        int[] nArray10 = new int[--3];
        nArray10[2 & 5] = 660986456;
        nArray10[2 ^ 3] = 0x65A7 & 0x1ADD;
        nArray10[1 ^ 3] = 3 ^ 3;
        objectArray[--4] = ba.A(nArray9, nArray10, new int[3 >> 2], new int[2 & 5], -1453272815, 0x5B & 0x2E);
        int[] nArray11 = new int[--2];
        nArray11[3 & 4] = 154289591;
        nArray11[4 ^ 5] = 524290;
        int[] nArray12 = new int[--2];
        nArray12[3 ^ 3] = 976916223;
        nArray12[3 >> 1] = 3 >> 2;
        objectArray[--5] = ba.A(nArray11, nArray12, new int[3 ^ 3], new int[5 >> 3], 237447565, 0x3F & 0x48);
        int[] nArray13 = new int[--3];
        nArray13[3 >> 2] = 1424051382;
        nArray13[2 ^ 3] = 0x5F7F & 0x3DB5;
        nArray13[--2] = 720898;
        int[] nArray14 = new int[--3];
        nArray14[3 & 4] = -459927965;
        nArray14[4 ^ 5] = --3;
        nArray14[5 >> 1] = 3 & 4;
        objectArray[0x67 & 0x1E] = ba.A(nArray13, nArray14, new int[5 >> 3], new int[3 >> 2], 1429837274, 0xB & 0x7F);
        int[] nArray15 = new int[--3];
        nArray15[5 >> 3] = 1648905606;
        nArray15[3 & 5] = 0x48DE & 0x37BF;
        nArray15[5 >> 1] = 655362;
        int[] nArray16 = new int[--3];
        nArray16[3 ^ 3] = 2061571062;
        nArray16[3 & 5] = 0x50 & 0x7F;
        nArray16[1 ^ 3] = 2 & 5;
        objectArray[0x37 & 0x4F] = ba.A(nArray15, nArray16, new int[3 & 4], new int[5 >> 3], -180928946, 0x1E & 0x6B);
        int[] nArray17 = new int[--3];
        nArray17[3 & 4] = 1228614875;
        nArray17[--1] = 0x6FDF & 0x7279;
        nArray17[1 ^ 3] = 720898;
        int[] nArray18 = new int[--3];
        nArray18[2 & 5] = -1206296225;
        nArray18[3 >> 1] = 0x3F & 0x67;
        nArray18[5 >> 1] = 2 & 5;
        objectArray[0x7A & 0xD] = ba.A(nArray17, nArray18, new int[3 & 4], new int[2 & 5], 2004506681, 0x7B & 0xF);
        int[] nArray19 = new int[3];
        nArray19[5 >> 3] = 1163183198;
        nArray19[1] = 61063;
        nArray19[2] = 786434;
        int[] nArray20 = new int[3];
        nArray20[0] = -2078770019;
        nArray20[1] = 0x5FDF & 0x75F9;
        nArray20[2] = 0;
        objectArray[0x59 & 0x2F] = ba.A(nArray19, nArray20, new int[0], new int[0], 1683037556, 0x3F & 0x4C);
        int[] nArray21 = new int[3];
        nArray21[0] = 1410405520;
        nArray21[1] = 54003;
        nArray21[2] = 786434;
        int[] nArray22 = new int[3];
        nArray22[0] = -543377712;
        nArray22[1] = 41307;
        nArray22[2] = 0;
        objectArray[0x2E & 0x5B] = ba.A(nArray21, nArray22, new int[0], new int[0], -661150336, 0x6D & 0x1E);
        int[] nArray23 = new int[3];
        nArray23[0] = 2028648115;
        nArray23[1] = 3538335;
        nArray23[2] = 917506;
        int[] nArray24 = new int[3];
        nArray24[0] = -1364700240;
        nArray24[1] = 280837;
        nArray24[2] = 0;
        objectArray[0xB & 0x7F] = ba.A(nArray23, nArray24, new int[0], new int[0], 1722124610, 0x7F & 0xE);
        int[] nArray25 = new int[3];
        nArray25[0] = -110019579;
        nArray25[1] = 51979;
        nArray25[2] = 720898;
        int[] nArray26 = new int[3];
        nArray26[0] = -1037676308;
        nArray26[1] = 0x5697 & 0x29E9;
        nArray26[2] = 0;
        objectArray[0xD & 0x7E] = ba.A(nArray25, nArray26, new int[0], new int[0], 453933753, 0xB & 0x7F);
        int[] nArray27 = new int[3];
        nArray27[0] = -843493389;
        nArray27[1] = 45;
        nArray27[2] = 655362;
        int[] nArray28 = new int[3];
        nArray28[0] = 2093721540;
        nArray28[1] = 101;
        nArray28[2] = 0;
        objectArray[13] = ba.A(nArray27, nArray28, new int[0], new int[0], -429271571, 10);
        int[] nArray29 = new int[3];
        nArray29[0] = -313856565;
        nArray29[1] = 8611498;
        nArray29[2] = 851970;
        int[] nArray30 = new int[3];
        nArray30[0] = -530193095;
        nArray30[1] = 22814;
        nArray30[2] = 0;
        objectArray[14] = ba.A(nArray29, nArray30, new int[0], new int[0], -684256726, 13);
        int[] nArray31 = new int[3];
        nArray31[0] = 891329209;
        nArray31[1] = 180;
        nArray31[2] = 655362;
        int[] nArray32 = new int[3];
        nArray32[0] = 365361646;
        nArray32[1] = 98;
        nArray32[2] = 0;
        objectArray[15] = ba.A(nArray31, nArray32, new int[0], new int[0], -1548048706, 10);
        int[] nArray33 = new int[3];
        nArray33[0] = -122238963;
        nArray33[1] = 52074;
        nArray33[2] = 720898;
        int[] nArray34 = new int[3];
        nArray34[0] = 1105004596;
        nArray34[1] = 218;
        nArray34[2] = 0;
        objectArray[16] = ba.A(nArray33, nArray34, new int[0], new int[0], -336559927, 11);
        int[] nArray35 = new int[3];
        nArray35[0] = -79621897;
        nArray35[1] = 55614;
        nArray35[2] = 720898;
        int[] nArray36 = new int[3];
        nArray36[0] = 973558934;
        nArray36[1] = 138;
        nArray36[2] = 0;
        objectArray[17] = ba.A(nArray35, nArray36, new int[0], new int[0], -1898480314, 11);
        int[] nArray37 = new int[3];
        nArray37[0] = 1174351857;
        nArray37[1] = 44566;
        nArray37[2] = 786434;
        int[] nArray38 = new int[3];
        nArray38[0] = -1296677863;
        nArray38[1] = 4457;
        nArray38[2] = 0;
        objectArray[18] = ba.A(nArray37, nArray38, new int[0], new int[0], 1376262518, 12);
        int[] nArray39 = new int[2];
        nArray39[0] = -1519404952;
        nArray39[1] = 524290;
        int[] nArray40 = new int[2];
        nArray40[0] = -1948189183;
        nArray40[1] = 0;
        objectArray[19] = ba.A(nArray39, nArray40, new int[0], new int[0], -922322819, 8);
        int[] nArray41 = new int[3];
        nArray41[0] = -1790908024;
        nArray41[1] = 184;
        nArray41[2] = 589826;
        int[] nArray42 = new int[2];
        nArray42[0] = -1698483183;
        nArray42[1] = 0;
        objectArray[20] = ba.A(nArray41, nArray42, new int[0], new int[0], 147552212, 9);
        int[] nArray43 = new int[3];
        nArray43[0] = -241197279;
        nArray43[1] = 2057247;
        nArray43[2] = 1376259;
        int[] nArray44 = new int[3];
        nArray44[0] = -277807045;
        nArray44[1] = 3117814;
        nArray44[2] = 0;
        int[] nArray45 = new int[3];
        nArray45[0] = -2020809482;
        nArray45[1] = 14023214;
        nArray45[2] = 0;
        objectArray[21] = ba.A(nArray43, nArray44, nArray45, new int[0], -1872611611, 21);
        int[] nArray46 = new int[3];
        nArray46[0] = -1931329421;
        nArray46[1] = 54802;
        nArray46[2] = 1572868;
        int[] nArray47 = new int[3];
        nArray47[0] = -1511926872;
        nArray47[1] = 48761;
        nArray47[2] = 0;
        int[] nArray48 = new int[3];
        nArray48[0] = 1895430591;
        nArray48[1] = 7243;
        nArray48[2] = 0;
        int[] nArray49 = new int[3];
        nArray49[0] = 1700318494;
        nArray49[1] = 54306;
        nArray49[2] = 0;
        objectArray[22] = ba.A(nArray46, nArray47, nArray48, nArray49, 78056872, 24);
        int[] nArray50 = new int[3];
        nArray50[0] = -1758885750;
        nArray50[1] = 30343509;
        nArray50[2] = 1507331;
        int[] nArray51 = new int[3];
        nArray51[0] = -2043969644;
        nArray51[1] = -1689188240;
        nArray51[2] = 0;
        int[] nArray52 = new int[3];
        nArray52[0] = -1015708011;
        nArray52[1] = 14295299;
        nArray52[2] = 0;
        objectArray[23] = ba.A(nArray50, nArray51, nArray52, new int[0], -820120248, 23);
        int[] nArray53 = new int[3];
        nArray53[0] = -1259177758;
        nArray53[1] = 852895012;
        nArray53[2] = 1441795;
        int[] nArray54 = new int[3];
        nArray54[0] = 432351039;
        nArray54[1] = 16042534;
        nArray54[2] = 0;
        int[] nArray55 = new int[3];
        nArray55[0] = -388070185;
        nArray55[1] = 3371809;
        nArray55[2] = 0;
        objectArray[24] = ba.A(nArray53, nArray54, nArray55, new int[0], 1580774423, 22);
        int[] nArray56 = new int[3];
        nArray56[0] = 983002134;
        nArray56[1] = 3628639;
        nArray56[2] = 1638404;
        int[] nArray57 = new int[3];
        nArray57[0] = 465124173;
        nArray57[1] = 21426;
        nArray57[2] = 0;
        int[] nArray58 = new int[3];
        nArray58[0] = -984825783;
        nArray58[1] = 64948;
        nArray58[2] = 0;
        int[] nArray59 = new int[3];
        nArray59[0] = -424386954;
        nArray59[1] = 3952;
        nArray59[2] = 0;
        objectArray[25] = ba.A(nArray56, nArray57, nArray58, nArray59, 1472451530, 25);
        int[] nArray60 = new int[3];
        nArray60[0] = -2091624692;
        nArray60[1] = 27101;
        nArray60[2] = 1572868;
        int[] nArray61 = new int[3];
        nArray61[0] = 14673902;
        nArray61[1] = 58209;
        nArray61[2] = 0;
        int[] nArray62 = new int[3];
        nArray62[0] = 658324723;
        nArray62[1] = 17596;
        nArray62[2] = 0;
        int[] nArray63 = new int[3];
        nArray63[0] = 1402871833;
        nArray63[1] = 59912;
        nArray63[2] = 0;
        objectArray[26] = ba.A(nArray60, nArray61, nArray62, nArray63, -1834716322, 24);
        int[] nArray64 = new int[3];
        nArray64[0] = -1721277875;
        nArray64[1] = 14066685;
        nArray64[2] = 1376259;
        int[] nArray65 = new int[3];
        nArray65[0] = 150974172;
        nArray65[1] = 6283802;
        nArray65[2] = 0;
        int[] nArray66 = new int[3];
        nArray66[0] = -1299756923;
        nArray66[1] = 8192529;
        nArray66[2] = 0;
        objectArray[27] = ba.A(nArray64, nArray65, nArray66, new int[0], 1507361053, 21);
        int[] nArray67 = new int[3];
        nArray67[0] = 1463406872;
        nArray67[1] = 57255;
        nArray67[2] = 1572868;
        int[] nArray68 = new int[3];
        nArray68[0] = -1268246353;
        nArray68[1] = 55706;
        nArray68[2] = 0;
        int[] nArray69 = new int[3];
        nArray69[0] = 1887824412;
        nArray69[1] = 29327;
        nArray69[2] = 0;
        int[] nArray70 = new int[3];
        nArray70[0] = 274150020;
        nArray70[1] = 60505;
        nArray70[2] = 0;
        objectArray[28] = ba.A(nArray67, nArray68, nArray69, nArray70, 452065371, 24);
        int[] nArray71 = new int[3];
        nArray71[0] = 1652251808;
        nArray71[1] = -43981973;
        nArray71[2] = 1507331;
        int[] nArray72 = new int[3];
        nArray72[0] = 1721736618;
        nArray72[1] = 376062675;
        nArray72[2] = 0;
        int[] nArray73 = new int[3];
        nArray73[0] = 267864136;
        nArray73[1] = 3367805;
        nArray73[2] = 0;
        objectArray[29] = ba.A(nArray71, nArray72, nArray73, new int[0], 1251193418, 23);
        int[] nArray74 = new int[3];
        nArray74[0] = 1409692549;
        nArray74[1] = -1395931462;
        nArray74[2] = 1507331;
        int[] nArray75 = new int[3];
        nArray75[0] = -1724864850;
        nArray75[1] = 130989323;
        nArray75[2] = 0;
        int[] nArray76 = new int[3];
        nArray76[0] = -1255380219;
        nArray76[1] = 7288025;
        nArray76[2] = 0;
        objectArray[30] = ba.A(nArray74, nArray75, nArray76, new int[0], -1446581434, 23);
        int[] nArray77 = new int[3];
        nArray77[0] = 1605503709;
        nArray77[1] = 15287300;
        nArray77[2] = 1703940;
        int[] nArray78 = new int[3];
        nArray78[0] = -1481156364;
        nArray78[1] = 8493477;
        nArray78[2] = 0;
        int[] nArray79 = new int[3];
        nArray79[0] = 109260709;
        nArray79[1] = 53321;
        nArray79[2] = 0;
        int[] nArray80 = new int[3];
        nArray80[0] = 1023880570;
        nArray80[1] = 61302;
        nArray80[2] = 0;
        objectArray[31] = ba.A(nArray77, nArray78, nArray79, nArray80, 962291525, 26);
        int[] nArray81 = new int[3];
        nArray81[0] = -362501612;
        nArray81[1] = 10258787;
        nArray81[2] = 1638404;
        int[] nArray82 = new int[3];
        nArray82[0] = -38545333;
        nArray82[1] = 2300;
        nArray82[2] = 0;
        int[] nArray83 = new int[3];
        nArray83[0] = 370265914;
        nArray83[1] = 45006;
        nArray83[2] = 0;
        int[] nArray84 = new int[3];
        nArray84[0] = -1697382213;
        nArray84[1] = 37608;
        nArray84[2] = 0;
        objectArray[32] = ba.A(nArray81, nArray82, nArray83, nArray84, -1019243172, 25);
        int[] nArray85 = new int[3];
        nArray85[0] = 1261882524;
        nArray85[1] = 11702120;
        nArray85[2] = 1310723;
        int[] nArray86 = new int[3];
        nArray86[0] = -1841125984;
        nArray86[1] = 2187772;
        nArray86[2] = 0;
        int[] nArray87 = new int[3];
        nArray87[0] = 1087489517;
        nArray87[1] = 34304;
        nArray87[2] = 0;
        objectArray[33] = ba.A(nArray85, nArray86, nArray87, new int[0], 1917246541, 20);
        int[] nArray88 = new int[3];
        nArray88[0] = 1643280812;
        nArray88[1] = -1091633804;
        nArray88[2] = 1507331;
        int[] nArray89 = new int[3];
        nArray89[0] = -481810510;
        nArray89[1] = -1311722286;
        nArray89[2] = 0;
        int[] nArray90 = new int[3];
        nArray90[0] = -913799731;
        nArray90[1] = 6184284;
        nArray90[2] = 0;
        objectArray[34] = ba.A(nArray88, nArray89, nArray90, new int[0], -769328128, 23);
        int[] nArray91 = new int[3];
        nArray91[0] = 810853035;
        nArray91[1] = -750660783;
        nArray91[2] = 1441795;
        int[] nArray92 = new int[3];
        nArray92[0] = -1276785051;
        nArray92[1] = 7579481;
        nArray92[2] = 0;
        int[] nArray93 = new int[3];
        nArray93[0] = -342986664;
        nArray93[1] = 8174275;
        nArray93[2] = 0;
        objectArray[35] = ba.A(nArray91, nArray92, nArray93, new int[0], 1414622256, 22);
        K = Set.of((Object[])objectArray);
    }

    private /* synthetic */ e A(UUID uUID, g g2) {
        return (e)Ia.A(134, new Object[]{this, uUID, g2});
    }

    public /* synthetic */ v A(int n2, int n3, int n4) {
        return (v)Ia.A(135, new Object[]{this, n2, n3, n4});
    }

    public /* synthetic */ List A(int n2, int n3, I i2) {
        return (List)Ia.A(136, new Object[]{this, n2, n3, i2});
    }

    private static /* synthetic */ g d(UUID uUID) {
        return (g)Ia.A(137, new Object[]{uUID});
    }

    public /* synthetic */ boolean A(String string) {
        return (Boolean)Ia.A(138, new Object[]{this, string});
    }

    public /* synthetic */ double A(UUID uUID) {
        return (Double)Ia.A(139, new Object[]{this, uUID});
    }

    public /* synthetic */ N(long a2) {
        N a3;
        N n2 = a3;
        N n3 = a3;
        n3.i = new ConcurrentHashMap();
        N n4 = a3;
        n2.J = new ConcurrentHashMap();
        n2.j = a2;
    }

    private /* synthetic */ g c(UUID uUID) {
        return (g)Ia.A(140, new Object[]{this, uUID});
    }

    private /* synthetic */ double A(g g2) {
        return (Double)Ia.A(141, new Object[]{this, g2});
    }

    private static /* synthetic */ Set A(Long a2) {
        return ConcurrentHashMap.newKeySet();
    }

    public /* synthetic */ void A(UUID uUID, v v2, n n2) {
        Ia.A(142, new Object[]{this, uUID, v2, n2});
    }

    private static /* synthetic */ g A(UUID uUID) {
        return (g)Ia.A(143, new Object[]{uUID});
    }

    public /* synthetic */ void A(int n2, int n3) {
        Ia.A(144, new Object[]{this, n2, n3});
    }

    private /* synthetic */ boolean A(g g2, int n2, int n3, int n4) {
        return (Boolean)Ia.A(145, new Object[]{this, g2, n2, n3, n4});
    }

    public /* synthetic */ void c(UUID uUID) {
        Ia.A(146, new Object[]{this, uUID});
    }

    public /* synthetic */ void A(UUID uUID) {
        Ia.A(147, new Object[]{this, uUID});
    }

    public /* synthetic */ a A(UUID uUID) {
        return (a)Ia.A(148, new Object[]{this, uUID});
    }

    private /* synthetic */ long A(int n2, int n3) {
        return (Long)Ia.A(149, new Object[]{this, n2, n3});
    }

    public /* synthetic */ boolean A(UUID uUID, int n2, int n3, int n4) {
        return (Boolean)Ia.A(150, new Object[]{this, uUID, n2, n3, n4});
    }

    public /* synthetic */ void A(UUID uUID, double d2, double d3, double d4, double d5, double d6, double d7) {
        Ia.A(151, new Object[]{this, uUID, d2, d3, d4, d5, d6, d7});
    }

    public /* synthetic */ e A(UUID uUID, int n2, int n3, int n4, String string) {
        return (e)Ia.A(152, new Object[]{this, uUID, n2, n3, n4, string});
    }
}

