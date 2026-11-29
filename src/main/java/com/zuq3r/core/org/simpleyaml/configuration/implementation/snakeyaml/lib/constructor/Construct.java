package com.zuq3r.core.org.simpleyaml.configuration.implementation.snakeyaml.lib.constructor;

import com.zuq3r.core.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;

public interface Construct {
   Object construct(Node var1);

   void construct2ndStep(Node var1, Object var2);
}
