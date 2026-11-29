package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration;

import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class MemoryConfiguration extends MemorySection implements Configuration {
   protected Configuration defaults;
   protected MemoryConfigurationOptions options;

   public MemoryConfiguration() {
   }

   public MemoryConfiguration(Configuration var1) {
      this.defaults = var1;
   }

   public void addDefaults(Map<String, Object> var1) {
      Validate.notNull(var1, "Defaults may not be null");

      for(Map.Entry var3 : var1.entrySet()) {
         this.addDefault((String)var3.getKey(), var3.getValue());
      }

   }

   public void addDefaults(Configuration var1) {
      Validate.notNull(var1, "Defaults may not be null");

      for(String var3 : var1.getKeys(true)) {
         if (!var1.isConfigurationSection(var3)) {
            this.addDefault(var3, var1.get(var3));
         }
      }

   }

   public Configuration getDefaults() {
      return this.defaults;
   }

   public void setDefaults(Configuration var1) {
      Validate.notNull(var1, "Defaults may not be null");
      this.defaults = var1;
   }

   public MemoryConfigurationOptions options() {
      if (this.options == null) {
         this.options = new MemoryConfigurationOptions(this);
      }

      return this.options;
   }

   public ConfigurationSection getParent() {
      return null;
   }

   public void addDefault(String var1, Object var2) {
      Validate.notNull(var1, "Path may not be null");
      if (this.defaults == null) {
         this.defaults = new MemoryConfiguration();
      }

      this.defaults.set(var1, var2);
   }
}
