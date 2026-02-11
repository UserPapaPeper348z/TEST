package com.blockshield.hook;

import Ia;
import net.bytebuddy.asm.Advice.Argument;
import net.bytebuddy.asm.Advice.OnMethodEnter;
import net.bytebuddy.asm.Advice.This;

public class TransformTeleportAdvice {
  @OnMethodEnter(suppress = Throwable.class)
  public static void onEnter(@This Object paramObject1, @Argument(0) Object paramObject2) {
    Ia.A(7, new Object[] { paramObject1, paramObject2 });
  }
}


/* Location:              C:\HySurvival\mods\BlockShield-2.8.1.jar!\com\blockshield\hook\ByteBuddyTeleportHook$TransformTeleportAdvice.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */