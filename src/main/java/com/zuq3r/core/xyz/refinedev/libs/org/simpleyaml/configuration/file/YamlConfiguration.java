package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.file.Files;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.Configuration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlHeaderFormatter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.QuoteValue;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.YamlImplementation;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlImplementation;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.SupplierIO;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class YamlConfiguration extends FileConfiguration {
   protected YamlImplementation yamlImplementation;

   public YamlConfiguration() {
      this((Configuration)null);
   }

   public YamlConfiguration(Configuration var1) {
      this(var1, new SnakeYamlImplementation());
   }

   public YamlConfiguration(YamlImplementation var1) {
      this((Configuration)null, var1);
   }

   public YamlConfiguration(Configuration var1, YamlImplementation var2) {
      super(var1);
      this.setImplementation(var2);
   }

   public YamlImplementation getImplementation() {
      return this.yamlImplementation;
   }

   public void setImplementation(YamlImplementation var1) {
      Validate.notNull(var1, "YAML implementation cannot be null!");
      this.yamlImplementation = var1;
      this.yamlImplementation.configure(this.options());
   }

   public String saveToString() throws IOException {
      StringWriter var1 = new StringWriter();
      this.save(var1);
      return StringUtils.stripCarriage(var1.toString());
   }

   public void save(Writer var1) throws IOException {
      Validate.notNull(var1, "Writer cannot be null");

      try {
         var1.write(this.buildHeader());
         this.dump(var1);
      } finally {
         var1.close();
      }

   }

   public String dump() throws IOException {
      return this.yamlImplementation.dump(this);
   }

   public void dump(Writer var1) throws IOException {
      Validate.notNull(var1, "Writer cannot be null");
      this.yamlImplementation.dump(var1, this);
   }

   public void load(SupplierIO.Reader var1) throws IOException, InvalidConfigurationException {
      Validate.notNull(var1, "Reader supplier cannot be null");
      this.loadHeader((Reader)var1.get());
      this.yamlImplementation.load((SupplierIO.Reader)var1, this);
   }

   protected void loadHeader(Reader var1) throws IOException {
      YamlConfigurationOptions var2 = this.options();
      YamlHeaderFormatter var3 = var2.headerFormatter();
      boolean var4 = var3.stripPrefix();
      var3.stripPrefix(false);
      var2.header(var3.parse(var1));
      var3.stripPrefix(var4);
   }

   public static YamlConfiguration loadConfiguration(SupplierIO.Reader var0) throws IOException {
      Validate.notNull(var0, "Reader supplier cannot be null");
      return load((YamlConfigurationLoader)((var1) -> var1.load(var0)));
   }

   public static YamlConfiguration loadConfiguration(File var0) throws IOException {
      Validate.notNull(var0, "File cannot be null");
      return load((YamlConfigurationLoader)((var1) -> var1.load(var0)));
   }

   public void load(File var1) throws FileNotFoundException, IOException, InvalidConfigurationException {
      Validate.notNull(var1, "File cannot be null");
      this.load((SupplierIO.InputStream)(() -> Files.newInputStream(var1.toPath())));
   }

   public static YamlConfiguration loadConfigurationFromString(String var0) throws IOException {
      return load((YamlConfigurationLoader)((var1) -> var1.loadFromString(var0)));
   }

   public void loadFromString(String var1) throws IOException {
      Validate.notNull(var1, "Contents cannot be null");
      this.load((SupplierIO.Reader)(() -> new StringReader(var1)));
   }

   public static YamlConfiguration loadConfiguration(SupplierIO.InputStream var0) throws IOException {
      Validate.notNull(var0, "Reader supplier cannot be null");
      return load((YamlConfigurationLoader)((var1) -> var1.load(var0)));
   }

   public void load(SupplierIO.InputStream var1) throws IOException, InvalidConfigurationException {
      Validate.notNull(var1, "Stream supplier cannot be null");
      this.load((SupplierIO.Reader)(() -> new InputStreamReader((InputStream)var1.get(), this.options().charset())));
   }

   /** @deprecated */
   @Deprecated
   public static YamlConfiguration loadConfiguration(InputStream var0) throws IOException {
      Validate.notNull(var0, "Stream cannot be null");
      return load((YamlConfigurationLoader)((var1) -> var1.load(var0)));
   }

   /** @deprecated */
   @Deprecated
   public void load(InputStream var1) throws IOException, InvalidConfigurationException {
      super.load(var1);
   }

   /** @deprecated */
   @Deprecated
   public static YamlConfiguration loadConfiguration(Reader var0) throws IOException {
      Validate.notNull(var0, "Reader cannot be null");
      return load((YamlConfigurationLoader)((var1) -> var1.load(var0)));
   }

   /** @deprecated */
   @Deprecated
   public void load(Reader var1) throws IOException, InvalidConfigurationException {
      super.load(var1);
   }

   public void set(String var1, Object var2, QuoteStyle var3) {
      this.set(var1, new QuoteValue(var2, var3));
   }

   public void set(String var1, Object var2) {
      if (var2 != null && !(var2 instanceof QuoteValue)) {
         QuoteStyle var3 = this.options().quoteStyleDefaults().getExplicitQuoteStyleInstanceOf(var2.getClass());
         if (var3 != null) {
            this.set(var1, var2, var3);
            return;
         }
      }

      super.set(var1, var2);
   }

   public Object get(String var1, Object var2) {
      Object var3 = super.get(var1, var2);
      if (var3 instanceof QuoteValue) {
         var3 = ((QuoteValue)var3).getValue();
      }

      return var3;
   }

   public YamlConfigurationOptions options() {
      if (this.options == null) {
         this.options = new YamlConfigurationOptions(this);
      }

      return (YamlConfigurationOptions)this.options;
   }

   private static YamlConfiguration load(YamlConfigurationLoader var0) throws IOException {
      YamlConfiguration var1 = new YamlConfiguration();
      var0.load(var1);
      return var1;
   }

   @FunctionalInterface
   private interface YamlConfigurationLoader {
      void load(YamlConfiguration var1) throws IOException;
   }
}
