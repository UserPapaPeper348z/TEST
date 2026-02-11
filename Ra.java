/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public final class ra
extends PrintStream {
    private final /* synthetic */ StringBuilder i;
    private final /* synthetic */ PrintStream J;
    private final /* synthetic */ String j;

    @Override
    public /* synthetic */ void write(int n2) {
        Ia.A(672, new Object[]{this, n2});
    }

    @Override
    public /* synthetic */ PrintStream printf(String string, Object ... objectArray) {
        return (PrintStream)Ia.A(673, new Object[]{this, string, objectArray});
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ra(PrintStream printStream, String string) {
        void a2;
        ra a3;
        PrintStream a4 = printStream;
        ra ra2 = a3 = this;
        super((OutputStream)new Ga(a4), (2 ^ 3) != 0, StandardCharsets.UTF_8);
        ra ra3 = a3;
        a3.i = new StringBuilder();
        ra2.J = a4;
        ra2.j = a2;
    }

    @Override
    public /* synthetic */ void print(String string) {
        Ia.A(674, new Object[]{this, string});
    }

    @Override
    public /* synthetic */ void println() {
        Ia.A(675, new Object[]{this});
    }

    @Override
    public /* synthetic */ void println(String string) {
        Ia.A(676, new Object[]{this, string});
    }

    @Override
    public /* synthetic */ void write(byte[] byArray, int n2, int n3) {
        Ia.A(677, new Object[]{this, byArray, n2, n3});
    }

    private synchronized /* synthetic */ void A(byte by) {
        Ia.A(678, new Object[]{this, by});
    }

    @Override
    public /* synthetic */ void flush() {
        Ia.A(679, new Object[]{this});
    }

    @Override
    public /* synthetic */ void close() {
        Ia.A(680, new Object[]{this});
    }
}

