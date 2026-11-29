package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import java.util.LinkedHashMap;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationSection;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.QuoteValue;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.representer.Represent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.representer.Representer;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.representer.SafeRepresenter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.serialization.ConfigurationSerializable;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.serialization.ConfigurationSerialization;

public class SnakeYamlRepresenter extends Representer {
   private final DumperOptions dumperOptions;

   public SnakeYamlRepresenter(DumperOptions var1) {
      super(var1);
      this.dumperOptions = var1;
      this.multiRepresenters.put(ConfigurationSection.class, new RepresentConfigurationSection());
      this.multiRepresenters.put(ConfigurationSerializable.class, new RepresentConfigurationSerializable());
      this.multiRepresenters.put(QuoteValue.class, new RepresentQuoteValue());
   }

   protected final DumperOptions getDumperOptions() {
      return this.dumperOptions;
   }

   private final class RepresentConfigurationSection extends SafeRepresenter.RepresentMap {
      private RepresentConfigurationSection() {
      }

      public Node representData(Object var1) {
         return super.representData(((ConfigurationSection)var1).getValues(false));
      }
   }

   private final class RepresentConfigurationSerializable extends SafeRepresenter.RepresentMap {
      private RepresentConfigurationSerializable() {
      }

      public Node representData(Object var1) {
         ConfigurationSerializable var2 = (ConfigurationSerializable)var1;
         LinkedHashMap var3 = new LinkedHashMap();
         var3.put("==", ConfigurationSerialization.getAlias(var2.getClass()));
         var3.putAll(var2.serialize());
         return super.representData(var3);
      }
   }

   private final class RepresentQuoteValue implements Represent {
      private RepresentQuoteValue() {
      }

      public Node representData(Object var1) {
         QuoteValue var2 = (QuoteValue)var1;
         DumperOptions.ScalarStyle var3 = SnakeYamlQuoteValue.getQuoteScalarStyle(var2.getQuoteStyle());
         Object var4 = var2.getValue();
         if (var4 == null) {
            return SnakeYamlRepresenter.this.representScalar(Tag.NULL, "", var3);
         } else {
            DumperOptions.ScalarStyle var5 = SnakeYamlRepresenter.this.getDefaultScalarStyle();
            SnakeYamlRepresenter.this.setDefaultScalarStyle(var3);
            Node var6 = SnakeYamlRepresenter.this.representData(var4);
            SnakeYamlRepresenter.this.setDefaultScalarStyle(var5);
            return var6;
         }
      }
   }
}
