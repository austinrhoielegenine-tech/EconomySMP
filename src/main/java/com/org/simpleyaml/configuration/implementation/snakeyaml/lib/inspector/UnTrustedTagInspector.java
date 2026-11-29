package com.org.simpleyaml.configuration.implementation.snakeyaml.lib.inspector;

import com.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;

public final class UnTrustedTagInspector implements TagInspector {
   public boolean isGlobalTagAllowed(Tag var1) {
      return false;
   }
}
