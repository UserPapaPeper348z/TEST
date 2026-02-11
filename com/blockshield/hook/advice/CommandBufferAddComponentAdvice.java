/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blockshield.hook.advice;

import net.bytebuddy.asm.Advice;

public class CommandBufferAddComponentAdvice {
    @Advice.OnMethodEnter
    public static void onEnter(@Advice.AllArguments Object[] objectArray) {
        Ia.A(0, new Object[]{objectArray});
    }
}

