package com.zuq3r.core.xyz.refinedev.api.storage.yaml.impl;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bukkit.plugin.java.JavaPlugin;
import com.zuq3r.core.xyz.refinedev.api.storage.annotations.ConfigValue;
import com.zuq3r.core.xyz.refinedev.api.storage.yaml.YamlStorage;

public class StaticFieldsYamlStorage extends YamlStorage {
   private static final Logger LOGGER = LogManager.getLogger(StaticFieldsYamlStorage.class);
   private List<Field> fields;

   public StaticFieldsYamlStorage(String var1, String var2) {
      super(var1, var2);
      this.readConfig();
   }

   public StaticFieldsYamlStorage(JavaPlugin var1, String var2, boolean var3) {
      super(var1, var2, var3);
      this.readConfig();
   }

   public void setup() {
      this.fields = this.getConfigFields();
      super.setup();
   }

   public void readConfig() {
      for(Field var2 : this.fields) {
         try {
            ConfigValue var3 = (ConfigValue)var2.getAnnotation(ConfigValue.class);
            Object var4 = var2.get((Object)null);
            if (this.config.contains(var3.path())) {
               var2.setAccessible(true);
               var2.set((Object)null, this.config.get(var3.path()));
               var2.setAccessible(false);
            } else {
               this.config.set(var3.path(), var4);
            }

            if (!var3.comment().isEmpty()) {
               this.config.path(var3.path()).comment(var3.comment()).blankLine();
            }
         } catch (IllegalAccessException | IllegalArgumentException var5) {
            LOGGER.error("[Storage] Error invoking {}", var2, var5);
         }
      }

      this.addSeparateComments();
      this.saveConfig();
   }

   public void writeConfig() {
      for(Field var2 : this.fields) {
         ConfigValue var3 = (ConfigValue)var2.getAnnotation(ConfigValue.class);

         try {
            Object var4 = var2.get((Object)null);
            this.config.set(var3.path(), var4);
         } catch (IllegalAccessException | IllegalArgumentException var5) {
            LOGGER.error("[Storage] Error invoking " + var2, var5);
         }
      }

      this.saveConfig();
   }

   public void reloadConfig() {
      try {
         this.config.loadWithComments();
      } catch (IOException var2) {
         LOGGER.error("[Storage] Could not load {}.yml, please correct your syntax errors!", this.name);
         LOGGER.error("[Storage] Error: {}", var2.getMessage());
      }

      this.readConfig();
   }

   public void addSeparateComments() {
   }

   public List<Field> getConfigFields() {
      ArrayList var1 = new ArrayList();

      for(Field var5 : this.getClass().getDeclaredFields()) {
         if (Modifier.isPublic(var5.getModifiers()) && Modifier.isStatic(var5.getModifiers())) {
            ConfigValue var6 = (ConfigValue)var5.getAnnotation(ConfigValue.class);
            if (var6 != null) {
               var1.add(var5);
            }
         }
      }

      var1.sort(Comparator.comparingInt((var0) -> ((ConfigValue)var0.getAnnotation(ConfigValue.class)).priority()));
      return var1;
   }
}
