package com.org.yaml.snakeyaml.serializer;

import com.org.yaml.snakeyaml.nodes.Node;

public interface AnchorGenerator {
   String nextAnchor(Node var1);
}
