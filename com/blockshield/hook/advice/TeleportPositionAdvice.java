/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blockshield.hook.advice;

import net.bytebuddy.asm.Advice;

public class TeleportPositionAdvice {
    @Advice.OnMethodEnter
    public static void onEnter(@Advice.This Object object, @Advice.AllArguments Object[] objectArray) {
        Ia.A(3, new Object[]{object, objectArray});
    }
}

