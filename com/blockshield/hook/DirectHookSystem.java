/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blockshield.hook;

import com.blockshield.BlockShieldPlugin;
import java.lang.instrument.Instrumentation;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nonnull;

public final class DirectHookSystem {
    private static final AtomicBoolean INSTALLED = new AtomicBoolean(false);
    private static volatile Instrumentation instrumentation;
    private static volatile BlockShieldPlugin plugin;
    private static final Map<String, Long> hookInvocations;
    private static final String LOG_PREFIX = "[BlockShield] [DirectHook] ";

    private DirectHookSystem() {
    }

    public static boolean install(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        return (Boolean)Ia.A(8, new Object[]{blockShieldPlugin});
    }

    private static void injectBootstrapState() throws Exception {
        Ia.A(9, new Object[0]);
    }

    private static void setupProperties() throws Exception {
        Ia.A(10, new Object[0]);
    }

    private static boolean hookStoreClass() {
        return (Boolean)Ia.A(11, new Object[0]);
    }

    private static boolean hookCommandBufferClass() {
        return (Boolean)Ia.A(12, new Object[0]);
    }

    private static boolean hookTransformComponentClass() {
        return (Boolean)Ia.A(13, new Object[0]);
    }

    private static boolean installTransformerFor(String string, String string2) {
        return (Boolean)Ia.A(14, new Object[]{string, string2});
    }

    public static void recordInvocation(String string) {
        Ia.A(15, new Object[]{string});
    }

    public static long getTotalInvocations() {
        return (Long)Ia.A(16, new Object[0]);
    }

    public static boolean hasAnyInvocations() {
        return (Boolean)Ia.A(17, new Object[0]);
    }

    public static String getDiagnostics() {
        return (String)Ia.A(18, new Object[0]);
    }

    static {
        hookInvocations = new ConcurrentHashMap<String, Long>();
    }
}

