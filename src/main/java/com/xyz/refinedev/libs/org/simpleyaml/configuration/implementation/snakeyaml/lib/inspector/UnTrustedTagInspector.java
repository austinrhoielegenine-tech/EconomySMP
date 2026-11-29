package com.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.inspector;

import com.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;

public final class UnTrustedTagInspector implements TagInspector {
   public boolean isGlobalTagAllowed(Tag var1) {
      return false;
   }
}
