package com.zuq3r.core.org.yaml.snakeyaml.inspector;

import com.zuq3r.core.org.yaml.snakeyaml.nodes.Tag;

public final class UnTrustedTagInspector implements TagInspector {
   public boolean isGlobalTagAllowed(Tag var1) {
      return false;
   }
}
