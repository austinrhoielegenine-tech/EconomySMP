package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;

public final class AliasEvent extends NodeEvent {
   public AliasEvent(String var1, Mark var2, Mark var3) {
      super(var1, var2, var3);
      if (var1 == null) {
         throw new NullPointerException("anchor is not specified for alias");
      }
   }

   public Event.ID getEventId() {
      return Event.ID.Alias;
   }
}
