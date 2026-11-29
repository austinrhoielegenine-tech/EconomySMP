package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationSection;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.SupplierIO;

public interface YamlImplementation {
   void load(Reader var1, ConfigurationSection var2) throws IOException, InvalidConfigurationException;

   default void load(SupplierIO.Reader var1, ConfigurationSection var2) throws IOException, InvalidConfigurationException {
      this.load((Reader)var1.get(), var2);
   }

   default void load(String var1, ConfigurationSection var2) throws IOException, InvalidConfigurationException {
      this.load((Reader)(new StringReader(var1)), var2);
   }

   void dump(Writer var1, ConfigurationSection var2) throws IOException;

   default String dump(ConfigurationSection var1) throws IOException {
      StringWriter var2 = new StringWriter();
      this.dump(var2, var1);
      return var2.toString();
   }

   void configure(YamlConfigurationOptions var1);
}
