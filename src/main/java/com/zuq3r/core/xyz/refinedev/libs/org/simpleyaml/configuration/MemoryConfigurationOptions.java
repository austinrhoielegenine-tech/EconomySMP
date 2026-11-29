package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration;

public class MemoryConfigurationOptions extends ConfigurationOptions {
   protected MemoryConfigurationOptions(MemoryConfiguration var1) {
      super(var1);
   }

   public MemoryConfiguration configuration() {
      return (MemoryConfiguration)super.configuration();
   }

   public MemoryConfigurationOptions pathSeparator(char var1) {
      super.pathSeparator(var1);
      return this;
   }

   public MemoryConfigurationOptions copyDefaults(boolean var1) {
      super.copyDefaults(var1);
      return this;
   }
}
