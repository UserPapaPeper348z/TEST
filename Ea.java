/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.protocol.Packet
 *  com.hypixel.hytale.protocol.packets.interaction.SyncInteractionChain
 *  com.hypixel.hytale.protocol.packets.player.ClientMovement
 *  com.hypixel.hytale.protocol.packets.player.ClientPlaceBlock
 *  com.hypixel.hytale.protocol.packets.player.MouseInteraction
 *  com.hypixel.hytale.server.core.io.adapter.PacketFilter
 *  com.hypixel.hytale.server.core.universe.PlayerRef
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.protocol.Packet;
import com.hypixel.hytale.protocol.packets.interaction.SyncInteractionChain;
import com.hypixel.hytale.protocol.packets.player.ClientMovement;
import com.hypixel.hytale.protocol.packets.player.ClientPlaceBlock;
import com.hypixel.hytale.protocol.packets.player.MouseInteraction;
import com.hypixel.hytale.server.core.io.adapter.PacketFilter;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nonnull;

public final class ea {
    private static volatile /* synthetic */ BlockShieldPlugin I;
    private static final /* synthetic */ int e = 60;
    private static final /* synthetic */ Map D;
    private static final /* synthetic */ int L = 25;
    private static final /* synthetic */ Map K;
    private static final /* synthetic */ AtomicBoolean f;
    private static final /* synthetic */ AtomicLong G;
    private static final /* synthetic */ Map C;
    private static /* synthetic */ PacketFilter i;
    private static final /* synthetic */ int J = 30;
    private static final /* synthetic */ AtomicLong j;

    public static /* synthetic */ void c() {
        Ia.A(624, new Object[0]);
    }

    private static /* synthetic */ AtomicLong c(String string) {
        return (AtomicLong)Ia.A(625, new Object[]{string});
    }

    private static /* synthetic */ void A(@Nonnull PlayerRef playerRef, @Nonnull UUID uUID, @Nonnull ClientPlaceBlock clientPlaceBlock, @Nonnull ca ca2) {
        Ia.A(626, new Object[]{playerRef, uUID, clientPlaceBlock, ca2});
    }

    private static /* synthetic */ void c(Map map, String string, AtomicLong atomicLong) {
        Ia.A(627, new Object[]{map, string, atomicLong});
    }

    private static /* synthetic */ void A(@Nonnull PlayerRef playerRef, @Nonnull UUID uUID, @Nonnull ClientMovement clientMovement, @Nonnull ca ca2) {
        Ia.A(628, new Object[]{playerRef, uUID, clientMovement, ca2});
    }

    public static /* synthetic */ long c() {
        return j.get();
    }

    public static /* synthetic */ Map c() {
        return (Map)Ia.A(629, new Object[0]);
    }

    public static /* synthetic */ void A() {
        Ia.A(630, new Object[0]);
    }

    private static /* synthetic */ ca A(UUID uUID) {
        return (ca)Ia.A(631, new Object[]{uUID});
    }

    public static /* synthetic */ long A() {
        return G.get();
    }

    private static /* synthetic */ void A(String string) {
        Ia.A(632, new Object[]{string});
    }

    public static /* synthetic */ boolean A() {
        return f.get();
    }

    public static /* synthetic */ boolean A(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        return (Boolean)Ia.A(633, new Object[]{blockShieldPlugin});
    }

    private static /* synthetic */ void c(@Nonnull PlayerRef playerRef, @Nonnull Packet packet) {
        Ia.A(634, new Object[]{playerRef, packet});
    }

    private /* synthetic */ ea() {
        ea a2;
    }

    private static /* synthetic */ void A(PlayerRef playerRef, Packet packet) {
        Ia.A(635, new Object[]{playerRef, packet});
    }

    public static /* synthetic */ int A() {
        return D.size();
    }

    public static /* synthetic */ Map A() {
        return (Map)Ia.A(636, new Object[0]);
    }

    private static /* synthetic */ AtomicLong A(String string) {
        return (AtomicLong)Ia.A(637, new Object[]{string});
    }

    public static /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(638, new Object[]{uUID});
    }

    private static /* synthetic */ void A(Map map, String string, AtomicLong atomicLong) {
        Ia.A(639, new Object[]{map, string, atomicLong});
    }

    private static /* synthetic */ void A(@Nonnull PlayerRef playerRef, @Nonnull UUID uUID, @Nonnull MouseInteraction mouseInteraction, @Nonnull ca ca2) {
        Ia.A(640, new Object[]{playerRef, uUID, mouseInteraction, ca2});
    }

    private static /* synthetic */ void A(@Nonnull PlayerRef playerRef, @Nonnull UUID uUID, @Nonnull SyncInteractionChain syncInteractionChain, @Nonnull ca ca2) {
        Ia.A(641, new Object[]{playerRef, uUID, syncInteractionChain, ca2});
    }

    static {
        f = new AtomicBoolean((3 ^ 3) != 0);
        C = new ConcurrentHashMap();
        K = new ConcurrentHashMap();
        G = new AtomicLong(0L);
        j = new AtomicLong(0L);
        D = new ConcurrentHashMap();
    }
}

