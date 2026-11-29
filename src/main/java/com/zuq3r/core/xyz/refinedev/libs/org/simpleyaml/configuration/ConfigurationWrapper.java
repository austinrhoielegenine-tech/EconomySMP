package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration;

import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class ConfigurationWrapper<T extends Configuration> {
   protected final T configuration;
   protected final String path;
   protected final ConfigurationWrapper<T> parent;

   protected ConfigurationWrapper(T var1, String var2, ConfigurationWrapper<T> var3) {
      Validate.notNull(var1, "configuration cannot be null!");
      this.configuration = var1;
      this.path = var3 == null ? var2 : var3.childPath(var2);
      this.parent = var3;
   }

   public ConfigurationWrapper(T var1, String var2) {
      this(var1, var2, (ConfigurationWrapper)null);
   }

   public ConfigurationWrapper<T> path(String var1) {
      return new ConfigurationWrapper<T>(this.configuration, var1, this);
   }

   public ConfigurationWrapper<T> set(Object var1) {
      return this.set(this.configuration::set, var1);
   }

   public ConfigurationWrapper<T> setChild(String var1, Object var2) {
      return this.setToChild(this.configuration::set, var1, var2);
   }

   public ConfigurationWrapper<T> addDefault(Object var1) {
      return this.set(this.configuration::addDefault, var1);
   }

   public ConfigurationWrapper<T> addDefault(String var1, Object var2) {
      return this.setToChild(this.configuration::addDefault, var1, var2);
   }

   public ConfigurationWrapper<T> createSection() {
      Configuration var10001 = this.configuration;
      var10001.getClass();
      return this.apply(var10001::createSection);
   }

   public ConfigurationWrapper<T> createSection(String var1) {
      return this.applyToChild(this.configuration::createSection, var1);
   }

   public String getCurrentPath() {
      return this.path;
   }

   public ConfigurationWrapper<T> parent() {
      if (this.parent == null && this.path != null) {
         int var1 = this.path.lastIndexOf(this.configuration.options().pathSeparator());
         if (var1 >= 0) {
            return new ConfigurationWrapper<T>(this.configuration, this.path.substring(0, var1));
         }
      }

      return this.parent;
   }

   protected final String childPath(String var1) {
      return this.path == null ? var1 : this.path + this.configuration.options().pathSeparator() + var1;
   }

   protected ConfigurationWrapper<T> apply(ApplyToPath var1) {
      var1.apply(this.path);
      return this;
   }

   protected ConfigurationWrapper<T> applyToChild(ApplyToPath var1, String var2) {
      var1.apply(this.childPath(var2));
      return this;
   }

   protected ConfigurationWrapper<T> set(SetToPath var1, Object var2) {
      var1.set(this.path, var2);
      return this;
   }

   protected ConfigurationWrapper<T> setToChild(SetToPath var1, String var2, Object var3) {
      var1.set(this.childPath(var2), var3);
      return this;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ConfigurationWrapper var2 = (ConfigurationWrapper)var1;
         return this.configuration == var2.configuration && Objects.equals(this.path, var2.path) && Objects.equals(this.parent, var2.parent);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.configuration, this.path, this.parent});
   }

   @FunctionalInterface
   protected interface ApplyToPath {
      void apply(String var1);
   }

   @FunctionalInterface
   protected interface SetToPath {
      <T> void set(String var1, T var2);
   }
}
