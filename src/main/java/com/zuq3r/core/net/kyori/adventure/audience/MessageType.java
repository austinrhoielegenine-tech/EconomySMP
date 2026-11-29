package com.zuq3r.core.net.kyori.adventure.audience;

import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

/** @deprecated */
@Deprecated
@ScheduledForRemoval(
   inVersion = "5.0.0"
)
public enum MessageType {
   CHAT,
   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   SYSTEM;

   /** @deprecated */
   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )

   // $FF: synthetic method
   private static MessageType[] $values() {
      return new MessageType[]{CHAT, SYSTEM};
   }
}
