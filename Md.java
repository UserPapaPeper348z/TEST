/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.server.core.event.events.player.PlayerChatEvent
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.server.core.event.events.player.PlayerChatEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;

public final class Md {
    private /* synthetic */ Set D;
    private final /* synthetic */ Map L;
    private /* synthetic */ Pattern K;
    private static /* synthetic */ Md f;
    private /* synthetic */ Pattern G;
    private final /* synthetic */ BlockShieldPlugin C;
    private static final /* synthetic */ Map i;
    private /* synthetic */ Pattern J;
    private /* synthetic */ Set j;

    public static /* synthetic */ Md A() {
        return f;
    }

    private static /* synthetic */ boolean A(long l2, Long l3) {
        return (Boolean)Ia.A(1721, new Object[]{l2, l3});
    }

    public /* synthetic */ void A(UUID uUID) {
        Ia.A(1722, new Object[]{this, uUID});
    }

    public /* synthetic */ void J() {
        Ia.A(1723, new Object[]{this});
    }

    public /* synthetic */ void i() {
        Ia.A(1724, new Object[]{this});
    }

    private /* synthetic */ String d(String string, Nc nc2) {
        return (String)Ia.A(1725, new Object[]{this, string, nc2});
    }

    private /* synthetic */ String A(UUID uUID, String string, Nc nc2) {
        return (String)Ia.A(1726, new Object[]{this, uUID, string, nc2});
    }

    public /* synthetic */ void G() {
        Ia.A(1727, new Object[]{this});
    }

    private /* synthetic */ void d() {
        Ia.A(1728, new Object[]{this});
    }

    private static /* synthetic */ Bc A(UUID uUID) {
        return (Bc)Ia.A(1729, new Object[]{uUID});
    }

    static {
        i = new HashMap();
        i.put(Character.valueOf((char)(0x4F & 0x70)), Character.valueOf((char)(0x6D & 0x73)));
        i.put(Character.valueOf((char)(0x7C & 0x37)), Character.valueOf((char)(0x73 & 0x6D)));
        i.put(Character.valueOf((char)(0x7F & 0x33)), Character.valueOf((char)(0x75 & 0x6F)));
        i.put(Character.valueOf((char)(0x7F & 0x31)), Character.valueOf((char)(0x7F & 0x69)));
        i.put(Character.valueOf((char)(0x71 & 0x2F)), Character.valueOf((char)(0x6F & 0x79)));
        i.put(Character.valueOf((char)(0x3E & 0x71)), Character.valueOf((char)(0x6F & 0x7F)));
        i.put(Character.valueOf((char)(0x75 & 0x3F)), Character.valueOf((char)(0x77 & 0x7B)));
        i.put(Character.valueOf((char)(0x3F & 0x64)), Character.valueOf((char)(0x73 & 0x7F)));
        i.put(Character.valueOf((char)(0x77 & 0x3F)), Character.valueOf((char)(0x76 & 0x7D)));
        i.put(Character.valueOf((char)(0x2B & 0x7F)), Character.valueOf((char)(0x74 & 0x7F)));
        i.put(Character.valueOf((char)(0x3F & 0x72)), Character.valueOf((char)(0x7F & 0x7A)));
    }

    private /* synthetic */ boolean c(String string) {
        return (Boolean)Ia.A(1730, new Object[]{this, string});
    }

    public /* synthetic */ void c() {
        Ia.A(1731, new Object[]{this});
    }

    private /* synthetic */ String c(String string, Nc nc2) {
        return (String)Ia.A(1732, new Object[]{this, string, nc2});
    }

    private /* synthetic */ boolean A(String string) {
        return (Boolean)Ia.A(1733, new Object[]{this, string});
    }

    private /* synthetic */ void A(@Nonnull PlayerChatEvent playerChatEvent) {
        Ia.A(1734, new Object[]{this, playerChatEvent});
    }

    public /* synthetic */ void A() {
        Ia.A(1735, new Object[]{this});
    }

    public /* synthetic */ Md(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        Md md = object;
        Object object = blockShieldPlugin;
        Md a2 = md;
        Md md2 = a2;
        a2.L = new ConcurrentHashMap();
        a2.C = object;
        f = a2;
        a2.d();
    }

    private /* synthetic */ String A(String string, Nc nc2) {
        return (String)Ia.A(1736, new Object[]{this, string, nc2});
    }

    private /* synthetic */ String A(String string) {
        return (String)Ia.A(1737, new Object[]{this, string});
    }
}

