/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  java.net.http.HttpClient
 */
import com.blockshield.BlockShieldPlugin;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class ja {
    private final /* synthetic */ BlockShieldPlugin D;
    private final /* synthetic */ String L;
    private /* synthetic */ String K;
    private /* synthetic */ ScheduledExecutorService f;
    private final /* synthetic */ HttpClient G;
    private static final /* synthetic */ String C = "https://blockshield.ac/api";
    private final /* synthetic */ String i;
    private volatile /* synthetic */ boolean J;
    private /* synthetic */ int j;

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ja(@Nonnull BlockShieldPlugin blockShieldPlugin, @Nonnull String string) {
        void plugin;
        ja ja2 = string2;
        String string2 = string;
        ja a2 = ja2;
        int[] nArray = new int[--3];
        nArray[3 >> 2] = 1923846689;
        nArray[3 & 5] = 4902499;
        nArray[--2] = 1703940;
        int[] nArray2 = new int[--3];
        nArray2[5 >> 3] = 2028018940;
        nArray2[5 >> 2] = 2213332;
        nArray2[5 >> 1] = 5 >> 3;
        int[] nArray3 = new int[--3];
        nArray3[5 >> 3] = -1379879723;
        nArray3[3 >> 1] = 0x67B3 & 0x1EFC;
        nArray3[1 ^ 3] = 5 >> 3;
        int[] nArray4 = new int[--3];
        nArray4[5 >> 3] = 1404177113;
        nArray4[--1] = 56106;
        nArray4[1 ^ 3] = 3 ^ 3;
        a2((BlockShieldPlugin)plugin, string2, ba.A(nArray, nArray2, nArray3, nArray4, -178980045, 0x5F & 0x3A));
    }

    @Nullable
    private /* synthetic */ String c(String string, String string2) {
        return (String)Ia.A(458, new Object[]{this, string, string2});
    }

    @Nullable
    public /* synthetic */ String c() {
        return (String)Ia.A(459, new Object[]{this});
    }

    @Nullable
    private /* synthetic */ String A(String string, String string2) {
        return (String)Ia.A(460, new Object[]{this, string, string2});
    }

    private /* synthetic */ void G(String string, String string2, Consumer consumer) {
        Ia.A(461, new Object[]{this, string, string2, consumer});
    }

    public /* synthetic */ void M() {
        Ia.A(462, new Object[]{this});
    }

    public /* synthetic */ void A(@Nonnull String string, @Nonnull String string2, @Nonnull String string3, int n2, @Nullable String string4) {
        Ia.A(463, new Object[]{this, string, string2, string3, n2, string4});
    }

    private /* synthetic */ String A() {
        return (String)Ia.A(464, new Object[]{this});
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ja(@Nonnull BlockShieldPlugin blockShieldPlugin, @Nonnull String string, @Nonnull String string2) {
        String string3;
        void licenseKey;
        void plugin;
        ja a2;
        ja ja2 = string4;
        String string4 = string2;
        ja ja3 = a2 = ja2;
        ja ja4 = a2;
        a2.J = 3 >> 2;
        ja4.j = a2.J;
        ja4.D = plugin;
        ja3.L = licenseKey;
        if (string4.endsWith("/")) {
            String string5 = string4;
            string3 = string5.substring(3 ^ 3, string5.length() - (3 & 5));
        } else {
            string3 = string4;
        }
        ja3.i = string3;
        a2.G = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
    }

    private static /* synthetic */ void A(Qa qa2, Integer n2) {
        Ia.A(465, new Object[]{qa2, n2});
    }

    private /* synthetic */ void d(String string, String string2, Consumer consumer) {
        Ia.A(466, new Object[]{this, string, string2, consumer});
    }

    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(467, new Object[]{this});
    }

    private /* synthetic */ void c(String string, String string2, Consumer consumer) {
        Ia.A(468, new Object[]{this, string, string2, consumer});
    }

    private /* synthetic */ void J() {
        Ia.A(469, new Object[]{this});
    }

    private /* synthetic */ void A(String string, String string2, Consumer consumer) {
        Ia.A(470, new Object[]{this, string, string2, consumer});
    }

    private static /* synthetic */ Thread A(Runnable runnable) {
        return (Thread)Ia.A(471, new Object[]{runnable});
    }

    public /* synthetic */ void A(@Nonnull String string, @Nonnull String string2, @Nonnull String string3, @Nullable String string4) {
        Ia.A(472, new Object[]{this, string, string2, string3, string4});
    }

    public /* synthetic */ void i() {
        Ia.A(473, new Object[]{this});
    }

    public /* synthetic */ void G() {
        Ia.A(474, new Object[]{this});
    }

    private /* synthetic */ int A() {
        return (Integer)Ia.A(475, new Object[]{this});
    }

    private /* synthetic */ void d() {
        Ia.A(476, new Object[]{this});
    }

    private /* synthetic */ void c() {
        Ia.A(477, new Object[]{this});
    }

    public /* synthetic */ void A() {
        Ia.A(478, new Object[]{this});
    }

    private /* synthetic */ void A(@Nonnull String string) {
        Ia.A(479, new Object[]{this, string});
    }
}

