package org.simpleyaml.configuration.implementation.snakeyaml.lib.serializer;

import org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;

public interface AnchorGenerator {
   String nextAnchor(Node var1);
}
