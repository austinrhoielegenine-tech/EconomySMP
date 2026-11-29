package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;

public final class StreamEndEvent extends Event {
   public StreamEndEvent(Mark var1, Mark var2) {
      super(var1, var2);
   }

   public Event.ID getEventId() {
      return Event.ID.StreamEnd;
   }
}
