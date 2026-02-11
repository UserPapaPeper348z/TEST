/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import java.io.OutputStream;
import java.io.PrintStream;

public final class Ga
extends OutputStream {
    public final /* synthetic */ PrintStream j;

    @Override
    public /* synthetic */ void write(int n2) {
        Ia.A(681, new Object[]{this, n2});
    }

    public /* synthetic */ Ga(PrintStream outputStream) {
        OutputStream a2 = outputStream;
        outputStream = this;
        ((Ga)outputStream).j = a2;
    }
}

