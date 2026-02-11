/*
 * Decompiled with CFR 0.153-SNAPSHOT (d6f6758-dirty).
 */
package com.blockshield.hook;

public final class ByteBuddyTeleportHook$TeleportEvent
extends Enum {
    public static final /* synthetic */ /* enum */ ByteBuddyTeleportHook$TeleportEvent UNKNOWN;
    public static final /* synthetic */ /* enum */ ByteBuddyTeleportHook$TeleportEvent AUTHORIZED;
    private static final /* synthetic */ ByteBuddyTeleportHook$TeleportEvent[] $VALUES;
    public static final /* synthetic */ /* enum */ ByteBuddyTeleportHook$TeleportEvent UNAUTHORIZED;

    public static /* synthetic */ ByteBuddyTeleportHook$TeleportEvent valueOf(String string) {
        return (ByteBuddyTeleportHook$TeleportEvent)((Object)Ia.A(727, new Object[]{string}));
    }

    private static /* synthetic */ ByteBuddyTeleportHook$TeleportEvent[] $values() {
        return (ByteBuddyTeleportHook$TeleportEvent[])Ia.A(728, new Object[0]);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private /* synthetic */ ByteBuddyTeleportHook$TeleportEvent() {
        void var1_-1;
        void var2_-1;
        void a2 = var2_-1;
        ByteBuddyTeleportHook$TeleportEvent byteBuddyTeleportHook$TeleportEvent = this;
    }

    public static /* synthetic */ ByteBuddyTeleportHook$TeleportEvent[] values() {
        return (ByteBuddyTeleportHook$TeleportEvent[])$VALUES.clone();
    }

    static {
        AUTHORIZED = new ByteBuddyTeleportHook$TeleportEvent("AUTHORIZED", 3 ^ 3);
        UNAUTHORIZED = new ByteBuddyTeleportHook$TeleportEvent("UNAUTHORIZED", --1);
        UNKNOWN = new ByteBuddyTeleportHook$TeleportEvent("UNKNOWN", 5 >> 1);
        $VALUES = ByteBuddyTeleportHook$TeleportEvent.$values();
    }
}

