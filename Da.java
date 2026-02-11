/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
public final class da
extends ClassLoader {
    /*
     * WARNING - void declaration
     */
    public /* synthetic */ Class A(String string, byte[] byArray) {
        void a2;
        Object a3 = byArray;
        da a4 = this;
        Object object = a3;
        return a4.defineClass((String)a2, (byte[])object, 3 & 4, ((Object)object).length);
    }

    public /* synthetic */ da(ClassLoader classLoader) {
        ClassLoader a2 = classLoader;
        da a3 = this;
        super(a2);
    }
}

