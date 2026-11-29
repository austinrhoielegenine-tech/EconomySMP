package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;

public abstract class NodeEvent extends Event {
   private final String anchor;

   public NodeEvent(String var1, Mark var2, Mark var3) {
      super(var2, var3);
      this.anchor = var1;
   }

   public String getAnchor() {
      return this.anchor;
   }

   protected String getArguments() {
      return "anchor=" + this.anchor;
   }
}
