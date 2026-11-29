package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;

public final class SequenceStartEvent extends CollectionStartEvent {
   public SequenceStartEvent(String var1, String var2, boolean var3, Mark var4, Mark var5, DumperOptions.FlowStyle var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   public Event.ID getEventId() {
      return Event.ID.SequenceStart;
   }
}
