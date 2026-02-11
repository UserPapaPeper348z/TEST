/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import net.bytebuddy.asm.Advice;

public final class Na {
    @Advice.OnMethodEnter(suppress=Throwable.class)
    public static /* synthetic */ void A(@Advice.Argument(value=0) Object object) {
        Ia.A(768, new Object[]{object});
    }

    public /* synthetic */ Na() {
        Na a2;
    }
}

