package xyz.refinedev.libs.org.yaml.snakeyaml.inspector;

import xyz.refinedev.libs.org.yaml.snakeyaml.nodes.Tag;

public final class UnTrustedTagInspector implements TagInspector {
   public boolean isGlobalTagAllowed(Tag var1) {
      return false;
   }
}
