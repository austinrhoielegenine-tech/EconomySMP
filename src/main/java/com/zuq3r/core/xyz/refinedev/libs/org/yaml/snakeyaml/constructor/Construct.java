package com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.constructor;

import com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.nodes.Node;

public interface Construct {
   Object construct(Node var1);

   void construct2ndStep(Node var1, Object var2);
}
