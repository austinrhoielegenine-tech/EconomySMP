package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import java.util.LinkedHashMap;
import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.LoaderOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.constructor.SafeConstructor;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.YAMLException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.MappingNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.ScalarNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.serialization.ConfigurationSerialization;

public class SnakeYamlConstructor extends SafeConstructor {
   public SnakeYamlConstructor(LoaderOptions var1) {
      super(var1);
      this.yamlConstructors.put(Tag.MAP, new ConstructCustomObject());
   }

   public void flattenMapping(MappingNode var1) {
      super.flattenMapping(var1);
   }

   public Object construct(Node var1) {
      return super.constructObject(var1);
   }

   protected boolean hasSerializedTypeKey(MappingNode var1) {
      for(NodeTuple var3 : var1.getValue()) {
         Node var4 = var3.getKeyNode();
         if (var4 instanceof ScalarNode) {
            String var5 = ((ScalarNode)var4).getValue();
            if (var5.equals("==")) {
               return true;
            }
         }
      }

      return false;
   }

   private final class ConstructCustomObject extends SafeConstructor.ConstructYamlMap {
      private ConstructCustomObject() {
      }

      public Object construct(Node var1) {
         if (var1.isTwoStepsConstruction()) {
            throw new YAMLException("Unexpected referential mapping structure. Node: " + var1);
         } else {
            Map var2 = (Map)super.construct(var1);
            if (!var2.containsKey("==")) {
               return var2;
            } else {
               LinkedHashMap var3 = new LinkedHashMap(var2.size());

               for(Map.Entry var5 : var2.entrySet()) {
                  var3.put(var5.getKey().toString(), var5.getValue());
               }

               try {
                  return ConfigurationSerialization.deserializeObject(var3);
               } catch (IllegalArgumentException var6) {
                  throw new YAMLException("Could not deserialize object", var6);
               }
            }
         }
      }

      public void construct2ndStep(Node var1, Object var2) {
         throw new YAMLException("Unexpected referential mapping structure. Node: " + var1);
      }
   }
}
