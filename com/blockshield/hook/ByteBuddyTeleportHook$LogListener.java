/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blockshield.hook;

import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.utility.JavaModule;

public final class ByteBuddyTeleportHook$LogListener
implements AgentBuilder.Listener {
    @Override
    public /* synthetic */ void onDiscovery(String string, ClassLoader classLoader, JavaModule javaModule, boolean bl) {
        Ia.A(729, new Object[]{this, string, classLoader, javaModule, bl});
    }

    @Override
    public /* synthetic */ void onError(String string, ClassLoader classLoader, JavaModule javaModule, boolean bl, Throwable throwable) {
        Ia.A(730, new Object[]{this, string, classLoader, javaModule, bl, throwable});
    }

    public /* synthetic */ ByteBuddyTeleportHook$LogListener() {
        ByteBuddyTeleportHook$LogListener a2;
    }

    @Override
    public /* synthetic */ void onIgnored(TypeDescription typeDescription, ClassLoader classLoader, JavaModule javaModule, boolean bl) {
        Ia.A(731, new Object[]{this, typeDescription, classLoader, javaModule, bl});
    }

    @Override
    public /* synthetic */ void onTransformation(TypeDescription typeDescription, ClassLoader classLoader, JavaModule javaModule, boolean bl, DynamicType dynamicType) {
        Ia.A(732, new Object[]{this, typeDescription, classLoader, javaModule, bl, dynamicType});
    }

    @Override
    public /* synthetic */ void onComplete(String string, ClassLoader classLoader, JavaModule javaModule, boolean bl) {
        Ia.A(733, new Object[]{this, string, classLoader, javaModule, bl});
    }
}

