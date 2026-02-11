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
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public abstract class B {
    public final /* synthetic */ String i;
    public final /* synthetic */ String J;
    public final /* synthetic */ BlockShieldPlugin j;

    public /* synthetic */ void A(@Nonnull Player player, @Nonnull String string, int n2, @Nullable Vector3d vector3d) {
        Ia.A(1715, new Object[]{this, player, string, n2, vector3d});
    }

    public abstract /* synthetic */ boolean A();

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ B(@Nonnull BlockShieldPlugin blockShieldPlugin, @Nonnull String string, @Nonnull String string2) {
        void checkName;
        void plugin;
        B a2;
        B b2 = string3;
        String string3 = string2;
        B b3 = a2 = b2;
        a2.j = plugin;
        b3.i = checkName;
        b3.J = string3;
    }

    @Nonnull
    public /* synthetic */ String A() {
        return (String)Ia.A(1716, new Object[]{this});
    }

    public /* synthetic */ void A(@Nonnull Player player, @Nonnull Ta ta2, @Nonnull Vector3d vector3d) {
        Ia.A(1717, new Object[]{this, player, ta2, vector3d});
    }

    public /* synthetic */ boolean A(@Nonnull Player player, @Nonnull Ta ta2) {
        return (Boolean)Ia.A(1718, new Object[]{this, player, ta2});
    }

    public /* synthetic */ void A(@Nonnull Player player, @Nonnull String string, int n2) {
        Ia.A(1719, new Object[]{this, player, string, n2});
    }

    public /* synthetic */ void A(@Nonnull Player player, @Nonnull Ta ta2) {
        Ia.A(1720, new Object[]{this, player, ta2});
    }
}

