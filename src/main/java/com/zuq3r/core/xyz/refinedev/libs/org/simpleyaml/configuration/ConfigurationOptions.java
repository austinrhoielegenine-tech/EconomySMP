package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration;

import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class ConfigurationOptions {
   private final Configuration configuration;
   private char pathSeparator = '.';
   private boolean copyDefaults = true;
   private int indent = 2;

   protected ConfigurationOptions(Configuration var1) {
      this.configuration = var1;
   }

   public Configuration configuration() {
      return this.configuration;
   }

   public char pathSeparator() {
      return this.pathSeparator;
   }

   public ConfigurationOptions pathSeparator(char var1) {
      Validate.isTrue(var1 != '\\', var1 + " is used for escaping and cannot be a path separator");
      Validate.isTrue(var1 != '[' && var1 != ']', var1 + " is used for indexing and cannot be a path separator");
      this.pathSeparator = var1;
      StringUtils.setSeparator(var1);
      return this;
   }

   public boolean copyDefaults() {
      return this.copyDefaults;
   }

   public ConfigurationOptions copyDefaults(boolean var1) {
      this.copyDefaults = var1;
      return this;
   }

   public int indent() {
      return this.indent;
   }

   public ConfigurationOptions indent(int var1) {
      this.indent = var1;
      return this;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ConfigurationOptions)) {
         return false;
      } else {
         ConfigurationOptions var2 = (ConfigurationOptions)var1;
         return this.indent == var2.indent && this.pathSeparator == var2.pathSeparator && this.copyDefaults == var2.copyDefaults && Objects.equals(this.configuration, var2.configuration);
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.indent, this.pathSeparator, this.copyDefaults, this.configuration});
   }
}
