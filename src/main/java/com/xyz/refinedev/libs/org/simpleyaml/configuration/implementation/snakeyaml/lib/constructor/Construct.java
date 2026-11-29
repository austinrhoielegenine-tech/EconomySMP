package com.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.constructor;

import com.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;

public interface Construct {
   Object construct(Node var1);

   void construct2ndStep(Node var1, Object var2);
}
