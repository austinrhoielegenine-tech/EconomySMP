package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.representer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.introspector.PropertyUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.AnchorNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.MappingNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.ScalarNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.SequenceNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;

public abstract class BaseRepresenter {
   protected final Map<Class<?>, Represent> representers = new HashMap();
   protected Represent nullRepresenter;
   protected final Map<Class<?>, Represent> multiRepresenters = new LinkedHashMap();
   protected DumperOptions.ScalarStyle defaultScalarStyle = null;
   protected DumperOptions.FlowStyle defaultFlowStyle;
   protected final Map<Object, Node> representedObjects;
   protected Object objectToRepresent;
   private PropertyUtils propertyUtils;
   private boolean explicitPropertyUtils;

   public BaseRepresenter() {
      this.defaultFlowStyle = DumperOptions.FlowStyle.AUTO;
      this.representedObjects = new IdentityHashMap<Object, Node>() {
         private static final long serialVersionUID = -5576159264232131854L;

         public Node put(Object var1, Node var2) {
            return (Node)super.put(var1, new AnchorNode(var2));
         }
      };
      this.explicitPropertyUtils = false;
   }

   public Node represent(Object var1) {
      Node var2 = this.representData(var1);
      this.representedObjects.clear();
      this.objectToRepresent = null;
      return var2;
   }

   protected final Node representData(Object var1) {
      this.objectToRepresent = var1;
      if (this.representedObjects.containsKey(this.objectToRepresent)) {
         Node var9 = (Node)this.representedObjects.get(this.objectToRepresent);
         return var9;
      } else if (var1 == null) {
         Node var8 = this.nullRepresenter.representData((Object)null);
         return var8;
      } else {
         Class var3 = var1.getClass();
         Node var2;
         if (this.representers.containsKey(var3)) {
            Represent var4 = (Represent)this.representers.get(var3);
            var2 = var4.representData(var1);
         } else {
            for(Class var5 : this.multiRepresenters.keySet()) {
               if (var5 != null && var5.isInstance(var1)) {
                  Represent var6 = (Represent)this.multiRepresenters.get(var5);
                  var2 = var6.representData(var1);
                  return var2;
               }
            }

            if (this.multiRepresenters.containsKey((Object)null)) {
               Represent var11 = (Represent)this.multiRepresenters.get((Object)null);
               var2 = var11.representData(var1);
            } else {
               Represent var12 = (Represent)this.representers.get((Object)null);
               var2 = var12.representData(var1);
            }
         }

         return var2;
      }
   }

   protected Node representScalar(Tag var1, String var2, DumperOptions.ScalarStyle var3) {
      if (var3 == null) {
         var3 = this.defaultScalarStyle;
      }

      ScalarNode var4 = new ScalarNode(var1, var2, (Mark)null, (Mark)null, var3);
      return var4;
   }

   protected Node representScalar(Tag var1, String var2) {
      return this.representScalar(var1, var2, (DumperOptions.ScalarStyle)null);
   }

   protected Node representSequence(Tag var1, Iterable<?> var2, DumperOptions.FlowStyle var3) {
      int var4 = 10;
      if (var2 instanceof List) {
         var4 = ((List)var2).size();
      }

      ArrayList var5 = new ArrayList(var4);
      SequenceNode var6 = new SequenceNode(var1, var5, var3);
      this.representedObjects.put(this.objectToRepresent, var6);
      DumperOptions.FlowStyle var7 = DumperOptions.FlowStyle.FLOW;

      for(Object var9 : var2) {
         Node var10 = this.representData(var9);
         if (!(var10 instanceof ScalarNode) || !((ScalarNode)var10).isPlain()) {
            var7 = DumperOptions.FlowStyle.BLOCK;
         }

         var5.add(var10);
      }

      if (var3 == DumperOptions.FlowStyle.AUTO) {
         if (this.defaultFlowStyle != DumperOptions.FlowStyle.AUTO) {
            var6.setFlowStyle(this.defaultFlowStyle);
         } else {
            var6.setFlowStyle(var7);
         }
      }

      return var6;
   }

   protected Node representMapping(Tag var1, Map<?, ?> var2, DumperOptions.FlowStyle var3) {
      ArrayList var4 = new ArrayList(var2.size());
      MappingNode var5 = new MappingNode(var1, var4, var3);
      this.representedObjects.put(this.objectToRepresent, var5);
      DumperOptions.FlowStyle var6 = DumperOptions.FlowStyle.FLOW;

      for(Map.Entry var8 : var2.entrySet()) {
         Node var9 = this.representData(var8.getKey());
         Node var10 = this.representData(var8.getValue());
         if (!(var9 instanceof ScalarNode) || !((ScalarNode)var9).isPlain()) {
            var6 = DumperOptions.FlowStyle.BLOCK;
         }

         if (!(var10 instanceof ScalarNode) || !((ScalarNode)var10).isPlain()) {
            var6 = DumperOptions.FlowStyle.BLOCK;
         }

         var4.add(new NodeTuple(var9, var10));
      }

      if (var3 == DumperOptions.FlowStyle.AUTO) {
         if (this.defaultFlowStyle != DumperOptions.FlowStyle.AUTO) {
            var5.setFlowStyle(this.defaultFlowStyle);
         } else {
            var5.setFlowStyle(var6);
         }
      }

      return var5;
   }

   public void setDefaultScalarStyle(DumperOptions.ScalarStyle var1) {
      this.defaultScalarStyle = var1;
   }

   public DumperOptions.ScalarStyle getDefaultScalarStyle() {
      return this.defaultScalarStyle == null ? DumperOptions.ScalarStyle.PLAIN : this.defaultScalarStyle;
   }

   public void setDefaultFlowStyle(DumperOptions.FlowStyle var1) {
      this.defaultFlowStyle = var1;
   }

   public DumperOptions.FlowStyle getDefaultFlowStyle() {
      return this.defaultFlowStyle;
   }

   public void setPropertyUtils(PropertyUtils var1) {
      this.propertyUtils = var1;
      this.explicitPropertyUtils = true;
   }

   public final PropertyUtils getPropertyUtils() {
      if (this.propertyUtils == null) {
         this.propertyUtils = new PropertyUtils();
      }

      return this.propertyUtils;
   }

   public final boolean isExplicitPropertyUtils() {
      return this.explicitPropertyUtils;
   }
}
