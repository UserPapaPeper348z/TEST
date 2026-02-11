/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blockshield.hook;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class TeleportHookState {
    public static final Map<Integer, String> TRANSFORM_TO_PLAYER = new ConcurrentHashMap<Integer, String>();
    public static final Map<String, String> REF_TO_PLAYER = new ConcurrentHashMap<String, String>();
    public static final Map<String, double[]> AUTHORIZED_TELEPORTS = new ConcurrentHashMap<String, double[]>();
    public static final Map<String, Long> RECENT_TELEPORTS = new ConcurrentHashMap<String, Long>();
    public static final Map<String, Long> PROTECTED_POSITIONS = new ConcurrentHashMap<String, Long>();
    public static final Map<String, double[]> PENDING_TELEPORT_EVENTS = new ConcurrentHashMap<String, double[]>();
    public static final Map<String, double[]> PENDING_PRIVACY_EVENTS = new ConcurrentHashMap<String, double[]>();
    public static volatile long HOOK_INVOCATION_COUNT = 0L;
    public static final Map<Integer, double[]> UNRESOLVED_TRANSFORM_TELEPORTS = new ConcurrentHashMap<Integer, double[]>();
    public static volatile boolean GLOBAL_TELEPORT_EXEMPTION = true;
    public static volatile long GLOBAL_EXEMPTION_START = System.currentTimeMillis();

    private TeleportHookState() {
    }

    public static double[] resolveUnresolvedTeleport(int n2, String string) {
        return (double[])Ia.A(19, new Object[]{n2, string});
    }

    public static void disableGlobalExemption() {
        Ia.A(20, new Object[0]);
    }

    public static boolean isGlobalExemptionActive() {
        return (Boolean)Ia.A(21, new Object[0]);
    }

    public static boolean isPositionProtected(double d2, double d3, double d4) {
        return (Boolean)Ia.A(22, new Object[]{d2, d3, d4});
    }

    public static void cleanupProtectedPositions() {
        Ia.A(23, new Object[0]);
    }

    public static void handleAddComponent(String string, Object object, Object object2) {
        Ia.A(24, new Object[]{string, object, object2});
    }

    public static void handleTransformTeleport(String string, Object object, Object object2) {
        Ia.A(25, new Object[]{string, object, object2});
    }

    private static void triggerTeleportPrivacy(String string, Object object, double[] dArray) {
        Ia.A(26, new Object[]{string, object, dArray});
    }

    private static double[] extractPosition(Object object) {
        return (double[])Ia.A(27, new Object[]{object});
    }

    private static double[] extractXYZ(Object object) {
        return (double[])Ia.A(28, new Object[]{object});
    }

    private static String lookupPlayerByRef(Object object) {
        return (String)Ia.A(29, new Object[]{object});
    }

    private static boolean checkAndConsumeAuth(String string, double d2, double d3, double d4) {
        return (Boolean)Ia.A(30, new Object[]{string, d2, d3, d4});
    }

    private static void logTeleport(String source, String playerIdStr, double x2, double y2, double z2, boolean authorized) {
    }

    private static /* synthetic */ boolean lambda$handleTransformTeleport$1(long now, Map.Entry entry) {
        Object value = entry.getValue();
        if (value instanceof Long) {
            return now - (Long)value > 2000L;
        }
        return true;
    }

    private static /* synthetic */ boolean lambda$cleanupProtectedPositions$0(long now, Map.Entry entry) {
        return now - (Long)entry.getValue() > 5000L;
    }
}

