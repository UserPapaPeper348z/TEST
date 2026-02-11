/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blockshield.hook.advice;

import net.bytebuddy.asm.Advice;

public class SetPositionAdvice {
    @Advice.OnMethodEnter
    public static void onEnter(@Advice.This Object object, @Advice.AllArguments Object[] objectArray) {
        Ia.A(1, new Object[]{object, objectArray});
    }
}

