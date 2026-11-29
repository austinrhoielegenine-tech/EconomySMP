package org.simpleyaml.configuration.implementation.snakeyaml.lib.inspector;

import org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;

public interface TagInspector {
   boolean isGlobalTagAllowed(Tag var1);
}
