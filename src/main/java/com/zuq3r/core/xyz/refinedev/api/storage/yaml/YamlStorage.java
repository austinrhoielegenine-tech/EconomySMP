package com.zuq3r.core.xyz.refinedev.api.storage.yaml;

import com.google.common.base.Charsets;
import java.io.File;
import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bukkit.plugin.java.JavaPlugin;
import com.zuq3r.core.xyz.refinedev.api.storage.annotations.Header;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationSection;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormat;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfiguration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlFile;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlImplementation;

public class YamlStorage {
   private static final Logger LOGGER = LogManager.getLogger(YamlStorage.class);
   protected final String name;
   protected final YamlFile config;

   public YamlStorage(JavaPlugin var1, String var2, boolean var3) {
      File var4 = new File(var1.getDataFolder(), var2 + ".yml");
      this.name = var2;
      this.config = new YamlFile(var4);
      if (!var4.exists()) {
         try {
            if (var3) {
               var1.saveResource(var2 + ".yml", false);
            } else {
               this.config.createNewFile(false);
            }
         } catch (IOException var6) {
            LOGGER.error("[Storage] Could not create/save " + var2 + ".yml!");
            LOGGER.error("[Storage] Error: " + var6.getMessage());
         }
      }

      this.setup();
   }

   public YamlStorage(String var1, String var2) {
      File var3 = new File(var2, var1 + ".yml");
      this.name = var1;
      this.config = new YamlFile(var3);
      if (!var3.exists()) {
         try {
            this.config.createNewFile(false);
         } catch (IOException var5) {
            LOGGER.error("[Storage] Could not create/save " + var1 + ".yml!");
            LOGGER.error("[Storage] Error: " + var5.getMessage());
         }
      }

      this.setup();
   }

   public void setup() {
      this.setupConfigOptions(this.config.options());
      this.loadConfig();
   }

   public void loadConfig() {
      try {
         this.config.loadWithComments();
      } catch (IOException var2) {
         LOGGER.error("[Storage] Could not load " + this.name + ".yml, please correct your syntax errors!");
         LOGGER.error("[Storage] Error: " + var2.getMessage());
      }

   }

   public void reloadConfig() {
      try {
         this.config.loadWithComments();
      } catch (IOException var2) {
         LOGGER.error("[Storage] Could not load " + this.name + ".yml, please correct your syntax errors!");
         LOGGER.error("[Storage] Error: " + var2.getMessage());
      }

      this.saveConfig();
   }

   public void saveConfig() {
      try {
         this.config.save();
      } catch (IOException var2) {
         LOGGER.error("[Storage] Unable to save " + this.name + ".yml!");
      }

   }

   public void clearConfig() {
      this.config.getKeys(false).forEach((var1) -> this.config.set(var1, (Object)null));
      this.saveConfig();
   }

   public void setupConfigOptions(YamlConfigurationOptions var1) {
      this.config.setCommentFormat(YamlCommentFormat.PRETTY);
      var1.charset(Charsets.UTF_8);
      var1.useComments(true);
      var1.quoteStyleDefaults().setQuoteStyle(String.class, QuoteStyle.DOUBLE);
      var1.quoteStyleDefaults().setQuoteStyle(List.class, QuoteStyle.DOUBLE);
      String[] var2 = this.getHeader();
      if (var2 != null) {
         var1.header(String.join("\n", var2));
      }

      SnakeYamlImplementation var3 = (SnakeYamlImplementation)var1.configuration().getImplementation();
      var3.getDumperOptions().setSplitLines(false);
   }

   public void addSeparateComments() {
   }

   public String[] getHeader() {
      String[] var1 = null;
      if (this.getClass().isAnnotationPresent(Header.class)) {
         Header var2 = (Header)this.getClass().getAnnotation(Header.class);
         var1 = var2.value();
      }

      return var1;
   }

   public String getString(String var1) {
      return this.config.contains(var1) ? this.config.getString(var1) : null;
   }

   public boolean contains(String var1) {
      return this.config.contains(var1);
   }

   public String getStringOrDefault(String var1, String var2) {
      return this.config.contains(var1) ? this.config.getString(var1) : var2;
   }

   public int getInteger(String var1) {
      return this.config.contains(var1) ? this.config.getInt(var1) : 0;
   }

   public int getInteger(String var1, int var2) {
      int var3 = this.getInteger(var1);
      return this.config.contains(var1) ? var3 : var2;
   }

   public void set(String var1, Object var2) {
      this.config.set(var1, var2);
   }

   public boolean getBoolean(String var1) {
      return this.config.contains(var1) && this.config.getBoolean(var1);
   }

   public double getDouble(String var1) {
      return this.config.contains(var1) ? this.config.getDouble(var1) : (double)0.0F;
   }

   public void addComment(String var1, String var2) {
      this.addComment(var1, var2, false);
   }

   public void addCommentWithBlankLine(String var1, String var2) {
      this.addComment(var1, var2, true);
   }

   public void addComment(String var1, String var2, boolean var3) {
      this.addComment(var1, new String[]{var2}, var3);
   }

   public void addComment(String var1, String[] var2, boolean var3) {
      this.config.setComment(var1, String.join("\n", var2));
      if (var3) {
         this.config.setBlankLine(var1);
      }

   }

   public Object get(String var1) {
      return this.config.contains(var1) ? this.config.get(var1) : null;
   }

   public List<String> getStringList(String var1) {
      return this.config.contains(var1) ? this.config.getStringList(var1) : null;
   }

   public ConfigurationSection getConfigurationSection(String var1) {
      return this.config.getConfigurationSection(var1);
   }

   public ConfigurationSection createSection(String var1) {
      return this.config.createSection(var1);
   }

   public YamlConfiguration getConfiguration() {
      return this.config;
   }
}
