/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.event.IAsyncEvent
 *  com.hypixel.hytale.math.vector.Vector3i
 *  com.hypixel.hytale.server.core.asset.type.blocktype.config.BlockType
 *  com.hypixel.hytale.server.core.universe.PlayerRef
 */
import com.hypixel.hytale.event.IAsyncEvent;
import com.hypixel.hytale.math.vector.Vector3i;
import com.hypixel.hytale.server.core.asset.type.blocktype.config.BlockType;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import javax.annotation.Nonnull;

public final class Ya
implements IAsyncEvent {
    @Nonnull
    public final /* synthetic */ String G;
    @Nonnull
    public final /* synthetic */ Vector3i C;
    @Nonnull
    public final /* synthetic */ BlockType i;
    private /* synthetic */ boolean J;
    @Nonnull
    public final /* synthetic */ PlayerRef j;

    public /* synthetic */ void A(boolean bl) {
        Ia.A(779, new Object[]{this, bl});
    }

    public /* synthetic */ int d() {
        return (Integer)Ia.A(780, new Object[]{this});
    }

    public /* synthetic */ boolean A() {
        return (Boolean)Ia.A(781, new Object[]{this});
    }

    public /* synthetic */ int c() {
        return (Integer)Ia.A(782, new Object[]{this});
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ Ya(@Nonnull PlayerRef playerRef, @Nonnull Vector3i vector3i, @Nonnull BlockType blockType) {
        void position;
        void player;
        Ya a2;
        Ya ya2 = ya3;
        Ya ya3 = blockType;
        Ya ya4 = a2 = ya2;
        Ya ya5 = a2;
        a2.J = 2 & 5;
        ya5.j = player;
        ya5.C = position;
        ya4.i = ya3;
        ya4.G = ya3.getId();
    }

    public /* synthetic */ int A() {
        return (Integer)Ia.A(783, new Object[]{this});
    }
}

