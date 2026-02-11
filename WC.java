/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.server.core.entity.entities.Player;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class WC
implements H {
    private final /* synthetic */ BlockShieldPlugin J;
    private static /* synthetic */ WC j;

    public /* synthetic */ boolean G(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(1738, new Object[]{this, uUID});
    }

    private /* synthetic */ String A(Vector3d vector3d) {
        return (String)Ia.A(1739, new Object[]{this, vector3d});
    }

    private /* synthetic */ WC() {
        WC a2;
        a2.J = BlockShieldPlugin.A();
    }

    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(1740, new Object[]{this});
    }

    public /* synthetic */ void c(@Nonnull Object object, @Nonnull UUID uUID) {
        Ia.A(1741, new Object[]{this, object, uUID});
    }

    public /* synthetic */ void A(@Nullable BiConsumer biConsumer) {
        Ia.A(1742, new Object[]{this, biConsumer});
    }

    public /* synthetic */ int A(@Nonnull UUID uUID, @Nonnull String string) {
        return (Integer)Ia.A(1743, new Object[]{this, uUID, string});
    }

    @Override
    public /* synthetic */ boolean A(@Nonnull UUID uUID, @Nonnull Vector3d vector3d) {
        return (Boolean)Ia.A(1744, new Object[]{this, uUID, vector3d});
    }

    public /* synthetic */ void d(@Nonnull UUID uUID) {
        Ia.A(1745, new Object[]{this, uUID});
    }

    private /* synthetic */ Boolean A(Player player, Vector3d vector3d) {
        return (Boolean)Ia.A(1746, new Object[]{this, player, vector3d});
    }

    @Nullable
    public static /* synthetic */ WC A() {
        return (WC)Ia.A(1747, new Object[0]);
    }

    public /* synthetic */ void c(@Nonnull UUID uUID) {
        Ia.A(1748, new Object[]{this, uUID});
    }

    public /* synthetic */ boolean d(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(1749, new Object[]{this, uUID});
    }

    public /* synthetic */ int A(@Nonnull UUID uUID) {
        return (Integer)Ia.A(1750, new Object[]{this, uUID});
    }

    public /* synthetic */ boolean c(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(1751, new Object[]{this, uUID});
    }

    @Override
    public /* synthetic */ void A(@Nonnull Player player) {
        Ia.A(1752, new Object[]{this, player});
    }

    public /* synthetic */ void A(@Nonnull UUID uUID, @Nonnull Vector3d vector3d) {
        Ia.A(1753, new Object[]{this, uUID, vector3d});
    }

    @Override
    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Vector3d vector3d) {
        return (Boolean)Ia.A(1754, new Object[]{this, player, vector3d});
    }

    @Override
    public /* synthetic */ void A(@Nonnull UUID uUID) {
        Ia.A(1755, new Object[]{this, uUID});
    }

    @Override
    public /* synthetic */ CompletableFuture A(@Nonnull Player player, @Nonnull Vector3d vector3d) {
        return (CompletableFuture)Ia.A(1756, new Object[]{this, player, vector3d});
    }

    @Nullable
    public /* synthetic */ String A(@Nonnull UUID uUID) {
        return (String)Ia.A(1757, new Object[]{this, uUID});
    }

    @Override
    public /* synthetic */ void A(@Nonnull UUID uUID, long l2) {
        Ia.A(1758, new Object[]{this, uUID, l2});
    }

    @Override
    public /* synthetic */ void A(@Nonnull Player player, long l2) {
        Ia.A(1759, new Object[]{this, player, l2});
    }

    public /* synthetic */ String c() {
        return aA.A();
    }

    public /* synthetic */ void A(@Nonnull Object object, @Nonnull UUID uUID) {
        Ia.A(1760, new Object[]{this, object, uUID});
    }

    public /* synthetic */ boolean A(@Nonnull UUID uUID) {
        return (Boolean)Ia.A(1761, new Object[]{this, uUID});
    }

    public /* synthetic */ String A() {
        return (String)Ia.A(1762, new Object[]{this});
    }
}

