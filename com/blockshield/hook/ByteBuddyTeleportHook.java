/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 * 
 * Could not load the following classes:
 *  com.hypixel.hytale.math.vector.Vector3d
 */
package com.blockshield.hook;

import com.blockshield.BlockShieldPlugin;
import com.hypixel.hytale.math.vector.Vector3d;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.ProtectionDomain;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaModule;

public final class ByteBuddyTeleportHook {
    private static /* synthetic */ Map BOOTSTRAP_UNRESOLVED_MAP;
    private static /* synthetic */ Map BOOTSTRAP_PENDING_PRIVACY_EVENTS;
    private static /* synthetic */ Map BOOTSTRAP_REF_MAP;
    public static final /* synthetic */ String KEY_METHOD_ADD = "bs.2";
    private static /* synthetic */ Map BOOTSTRAP_TRANSFORM_MAP;
    private static /* synthetic */ Map BOOTSTRAP_AUTH_MAP;
    public static volatile /* synthetic */ String TELEPORT_HOOK_STATE_CLASS_NAME;
    public static final /* synthetic */ String KEY_CLASS = "bs.1";
    private static volatile /* synthetic */ BiConsumer TELEPORT_CALLBACK;
    private static volatile /* synthetic */ Field BOOTSTRAP_HOOK_COUNT_FIELD;
    private static final /* synthetic */ AtomicBoolean HOOK_VERIFIED;
    private static volatile /* synthetic */ Instrumentation INSTRUMENTATION;
    private static /* synthetic */ Map BOOTSTRAP_PENDING_EVENTS;
    private static volatile /* synthetic */ BlockShieldPlugin PLUGIN;
    private static volatile /* synthetic */ long lastHookInvocationTime;
    private static final /* synthetic */ AtomicBoolean INSTALLED;
    public static final /* synthetic */ String KEY_METHOD_TELEPORT = "bs.3";
    private static /* synthetic */ Map BOOTSTRAP_PROTECTED_POSITIONS;
    private static volatile /* synthetic */ Method BOOTSTRAP_RESOLVE_METHOD;

    public static /* synthetic */ void markHookInvoked() {
        Ia.A(701, new Object[0]);
    }

    private static /* synthetic */ DynamicType.Builder lambda$install$2(Class clazz, DynamicType.Builder builder, TypeDescription typeDescription, ClassLoader classLoader, JavaModule javaModule, ProtectionDomain protectionDomain) {
        DynamicType.Builder a2 = builder;
        Class a3 = clazz;
        return a2.visit(Advice.to(a3).on(ElementMatchers.named("teleportPosition").and(ElementMatchers.takesArguments(--1))));
    }

    public static /* synthetic */ void unregisterPlayer(@Nonnull UUID uUID) {
        Ia.A(702, new Object[]{uUID});
    }

    private static /* synthetic */ boolean lambda$unregisterPlayer$4(String string, Map.Entry entry) {
        Map.Entry a2 = entry;
        String a3 = string;
        return a3.equals(a2.getValue());
    }

    public static /* synthetic */ boolean isFullyOperational() {
        return (Boolean)Ia.A(703, new Object[0]);
    }

    public static /* synthetic */ long getHookInvocationCount() {
        return (Long)Ia.A(704, new Object[0]);
    }

    public static /* synthetic */ int processPendingTeleportEvents() {
        return (Integer)Ia.A(705, new Object[0]);
    }

    public static /* synthetic */ long getTimeSinceLastHook() {
        return (Long)Ia.A(706, new Object[0]);
    }

    public static /* synthetic */ int getProtectedPositionsSize() {
        return (Integer)Ia.A(707, new Object[0]);
    }

    public static /* synthetic */ boolean isGlobalExemptionActive() {
        return (Boolean)Ia.A(708, new Object[0]);
    }

    private static /* synthetic */ boolean lambda$unregisterPlayer$5(String string, Map.Entry entry) {
        Map.Entry a2 = entry;
        String a3 = string;
        return a3.equals(a2.getValue());
    }

    public static /* synthetic */ boolean hasAnyRecentProtection() {
        return (Boolean)Ia.A(709, new Object[0]);
    }

    public static /* synthetic */ void processTeleportEvent(String string, String string2, double d2, double d3, double d4, boolean bl) {
        Ia.A(710, new Object[]{string, string2, d2, d3, d4, bl});
    }

    static {
        INSTALLED = new AtomicBoolean(3 >> 2);
        HOOK_VERIFIED = new AtomicBoolean((3 & 4) != 0);
        lastHookInvocationTime = 0L;
        TELEPORT_HOOK_STATE_CLASS_NAME = null;
    }

    @Nullable
    public static /* synthetic */ UUID getPlayerIdForRef(@Nonnull Object object) {
        return (UUID)Ia.A(711, new Object[]{object});
    }

    @Nullable
    public static /* synthetic */ String makeRefKey(Object object) {
        return (String)Ia.A(712, new Object[]{object});
    }

    private static /* synthetic */ void disableGlobalExemptionIfExpired() {
        Ia.A(713, new Object[0]);
    }

    public static /* synthetic */ void authorizeTeleport(@Nonnull UUID uUID, @Nonnull Object object) {
        Ia.A(714, new Object[]{uUID, object});
    }

    @Nullable
    public static /* synthetic */ double[] consumePendingTeleport(@Nonnull String string) {
        return (double[])Ia.A(715, new Object[]{string});
    }

    private /* synthetic */ ByteBuddyTeleportHook() {
        ByteBuddyTeleportHook a2;
    }

    public static /* synthetic */ void registerTransformComponent(@Nonnull Object object, @Nonnull UUID uUID) {
        Ia.A(716, new Object[]{object, uUID});
    }

    @Nullable
    public static /* synthetic */ BlockShieldPlugin getPlugin() {
        return PLUGIN;
    }

    public static /* synthetic */ int getPendingEventsSize() {
        return (Integer)Ia.A(717, new Object[0]);
    }

    public static /* synthetic */ boolean hasVerifiedHookInvocation() {
        return (Boolean)Ia.A(718, new Object[0]);
    }

    private static /* synthetic */ DynamicType.Builder lambda$install$0(Class clazz, DynamicType.Builder builder, TypeDescription typeDescription, ClassLoader classLoader, JavaModule javaModule, ProtectionDomain protectionDomain) {
        DynamicType.Builder a2 = builder;
        Class a3 = clazz;
        return a2.visit(Advice.to(a3).on(ElementMatchers.named("addComponent").and(ElementMatchers.takesArguments(--3))));
    }

    public static /* synthetic */ boolean install(@Nonnull BlockShieldPlugin blockShieldPlugin) {
        return (Boolean)Ia.A(719, new Object[]{blockShieldPlugin});
    }

    public static /* synthetic */ boolean isPositionProtected(double d2, double d3, double d4) {
        return (Boolean)Ia.A(720, new Object[]{d2, d3, d4});
    }

    private static /* synthetic */ void resolveUnresolvedTeleportForPlayer(int n2, String string) {
        Ia.A(721, new Object[]{n2, string});
    }

    private static /* synthetic */ DynamicType.Builder lambda$install$3(Class clazz, DynamicType.Builder builder, TypeDescription typeDescription, ClassLoader classLoader, JavaModule javaModule, ProtectionDomain protectionDomain) {
        DynamicType.Builder a2 = builder;
        Class a3 = clazz;
        return a2.visit(Advice.to(a3).on(ElementMatchers.named("setPosition").and(ElementMatchers.takesArguments(--1))));
    }

    public static /* synthetic */ int processPendingPrivacyEvents() {
        return (Integer)Ia.A(722, new Object[0]);
    }

    public static /* synthetic */ void setCallback(@Nullable BiConsumer biConsumer) {
        Ia.A(723, new Object[]{biConsumer});
    }

    @Nullable
    public static /* synthetic */ double[] extractXYZ(Object object) {
        return (double[])Ia.A(724, new Object[]{object});
    }

    public static /* synthetic */ void authorizeTeleport(@Nonnull UUID uUID, @Nonnull Vector3d vector3d) {
        Ia.A(725, new Object[]{uUID, vector3d});
    }

    private static /* synthetic */ DynamicType.Builder lambda$install$1(Class clazz, DynamicType.Builder builder, TypeDescription typeDescription, ClassLoader classLoader, JavaModule javaModule, ProtectionDomain protectionDomain) {
        DynamicType.Builder a2 = builder;
        Class a3 = clazz;
        return a2.visit(Advice.to(a3).on(ElementMatchers.named("addComponent").and(ElementMatchers.takesArguments(--3))));
    }

    public static /* synthetic */ void registerPlayerRef(@Nonnull Object object, @Nonnull UUID uUID) {
        Ia.A(726, new Object[]{object, uUID});
    }
}

