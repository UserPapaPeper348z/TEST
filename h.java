/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 *  com.hypixel.hytale.server.core.entity.entities.Player
 */
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.server.core.entity.entities.Player;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nonnull;

public interface H {
    public /* synthetic */ CompletableFuture A(@Nonnull Player var1, @Nonnull Vector3d var2);

    public /* synthetic */ void A(@Nonnull Player var1, long var2);

    public /* synthetic */ void A(@Nonnull UUID var1);

    public /* synthetic */ void A(@Nonnull Player var1);

    public /* synthetic */ void A(@Nonnull UUID var1, long var2);

    public /* synthetic */ boolean A(@Nonnull UUID var1, @Nonnull Vector3d var2);

    public /* synthetic */ boolean A(@Nonnull Player var1, @Nonnull Vector3d var2);
}

