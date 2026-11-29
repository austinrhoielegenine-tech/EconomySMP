package com.zuq3r.core.xyz.refinedev.api.storage.yaml.impl;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.util.Arrays;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bukkit.plugin.java.JavaPlugin;
import com.zuq3r.core.xyz.refinedev.api.storage.annotations.Comment;
import com.zuq3r.core.xyz.refinedev.api.storage.annotations.Create;
import com.zuq3r.core.xyz.refinedev.api.storage.annotations.Ignore;
import com.zuq3r.core.xyz.refinedev.api.storage.utils.ReflectionUtils;
import com.zuq3r.core.xyz.refinedev.api.storage.yaml.YamlStorage;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationSection;

public abstract class ClassesYamlStorage extends YamlStorage {
   protected static final Logger LOGGER = LogManager.getLogger(ClassesYamlStorage.class);

   public ClassesYamlStorage(JavaPlugin var1, String var2, boolean var3) {
      super(var1, var2, var3);
   }

   public ClassesYamlStorage(String var1, String var2) {
      super(var1, var2);
   }

   public void reloadConfig() {
      this.loadConfig();
      this.setSectionValue(this.config.getConfigurationSection(this.config.getCurrentPath()), "");
      this.clearConfig();
      this.saveConfig();
   }

   public void setup() {
      this.setupConfigOptions(this.config.options());

      try {
         this.setupInstances("", this.getClass(), this);
      } catch (Exception var2) {
         LOGGER.error("[Storage] Failed to setup instances.", var2);
      }

      this.loadConfig();
      this.setSectionValue(this.config.getConfigurationSection(this.config.getCurrentPath()), "");
      this.clearConfig();
      this.saveConfig();
   }

   public void addSeparateComments() {
   }

   public void saveConfig() {
      try {
         this.save("", this.getClass(), this);
         this.config.save();
      } catch (Exception var2) {
         LOGGER.error("[Storage] Unable to save {}.yml!", this.name, var2);
      }

   }

   public void setupInstances(String var1, Class<?> var2, Object var3) throws Exception {
      for(Field var7 : var2.getFields()) {
         if (var7.getAnnotation(Ignore.class) == null) {
            String var8 = !var1.isEmpty() ? "." : "";
            if (var7.isAnnotationPresent(Create.class)) {
               Class var9 = var7.getType();
               ReflectionUtils.setAccessible(var7);
               Object var10 = var7.get(var3);
               if (var10 == null) {
                  var10 = var9.getConstructor().newInstance();
                  var7.set(var3, var10);
               }

               this.setupInstances(var1 + var8 + ReflectionUtils.toNodeName(var9.getSimpleName()), var9, var10);
            }
         }
      }

   }

   public void save(String var1, Class<?> var2, Object var3) throws Exception {
      for(Field var7 : var2.getFields()) {
         if (var7.getAnnotation(Ignore.class) == null) {
            String var8 = !var1.isEmpty() ? "." : "";
            String var9 = var1 + var8 + ReflectionUtils.toNodeName(var7.getName());
            if (!var7.isAnnotationPresent(Create.class)) {
               if (var7.isAnnotationPresent(Comment.class)) {
                  Comment var10 = (Comment)var7.getAnnotation(Comment.class);
                  this.addComment(var9, var10.value(), var10.lineBreak());
               }

               this.config.set(var9, var7.get(var3));
            } else {
               Class var12 = var7.getType();
               if (var12.isAnnotationPresent(Comment.class)) {
                  Comment var11 = (Comment)var12.getAnnotation(Comment.class);
                  this.addComment(var9, var11.value(), var11.lineBreak());
               }

               ReflectionUtils.setAccessible(var7);
               Object var13 = var7.get(var3);
               if (var13 == null) {
                  var13 = var12.getConstructor().newInstance();
                  var7.set(var3, var13);
               }

               this.save(var1 + var8 + ReflectionUtils.toNodeName(var7.getName()), var12, var13);
            }
         }
      }

   }

   protected void setSectionValue(ConfigurationSection var1, String var2) {
      for(String var4 : var1.getKeys(false)) {
         Object var5 = var1.get(var4);
         String var6 = var2 + (var2.isEmpty() ? "" : ".") + var4;
         if (var5 instanceof ConfigurationSection) {
            this.setSectionValue((ConfigurationSection)var5, var6.toUpperCase());
         } else {
            this.setKeyValue(var6.toUpperCase(), var5);
         }
      }

   }

   private void setKeyValue(String var1, Object var2) {
      String[] var3 = var1.split("\\.");
      Object var4 = this.getInstance(var3, this.getClass());
      if (var4 != null) {
         Field var5 = ReflectionUtils.getField(var3, var4);
         if (var5 != null) {
            try {
               if (var5.getType() == String.class && !(var2 instanceof String)) {
                  var2 = var2.toString();
               }

               var5.set(var4, var2);
            } catch (IllegalArgumentException | IllegalAccessException var7) {
               LOGGER.error("Failed to set value for {}: {}", var1, var7);
            }

         }
      }
   }

   private Object getInstance(String[] var1, Class<?> var2) {
      try {
         Class var3 = var2 == null ? MethodHandles.lookup().lookupClass() : var2;
         Object var4 = this;

         while(var1.length > 0) {
            if (var1.length == 1) {
               return var4;
            }

            String[] var5 = var1;
            if (var3 == null) {
               for(Class var9 : var2.getDeclaredClasses()) {
                  if (Arrays.stream(var9.getDeclaredFields()).anyMatch((var1x) -> var1x.getName().equalsIgnoreCase(ReflectionUtils.toFieldName(var5[0])))) {
                     var3 = var9;
                     break;
                  }
               }

               if (var3 == null) {
                  return null;
               }
            }

            Class var12 = (Class)Arrays.stream(var3.getDeclaredClasses()).filter((var1x) -> var1x.getSimpleName().equalsIgnoreCase(ReflectionUtils.toFieldName(var5[0]))).findFirst().orElse((Object)null);

            try {
               Field var13 = var3.getDeclaredField(ReflectionUtils.toFieldName(var1[0]));
               ReflectionUtils.setAccessible(var13);
               Object var14 = var13.get(var4);
               if (var14 == null && var12 != null) {
                  var14 = var12.getDeclaredConstructor().newInstance();
                  var13.set(var4, var14);
               }

               var3 = var12;
               var4 = var14;
               var1 = (String[])Arrays.copyOfRange(var1, 1, var1.length);
            } catch (NoSuchFieldException var10) {
               return null;
            }
         }
      } catch (ReflectiveOperationException var11) {
         LOGGER.error("[Storage] Invalid Instance. {}", var11.getMessage(), var11);
      }

      return null;
   }
}
