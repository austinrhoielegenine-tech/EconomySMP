package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.resolver;

import java.util.regex.Pattern;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;

final class ResolverTuple {
   private final Tag tag;
   private final Pattern regexp;
   private final int limit;

   public ResolverTuple(Tag var1, Pattern var2, int var3) {
      this.tag = var1;
      this.regexp = var2;
      this.limit = var3;
   }

   public Tag getTag() {
      return this.tag;
   }

   public Pattern getRegexp() {
      return this.regexp;
   }

   public int getLimit() {
      return this.limit;
   }

   public String toString() {
      return "Tuple tag=" + this.tag + " regexp=" + this.regexp + " limit=" + this.limit;
   }
}
