package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.Configuration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.LoadableConfiguration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.MemoryConfiguration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.CommentFormatter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public abstract class FileConfiguration extends MemoryConfiguration implements LoadableConfiguration {
   public FileConfiguration() {
   }

   public FileConfiguration(Configuration var1) {
      super(var1);
   }

   public void save(File var1) throws IOException {
      Validate.notNull(var1, "File cannot be null");
      File var2 = var1.getParentFile();
      if (var2 != null && !var2.exists() && !var2.mkdirs()) {
         throw new IOException("Cannot create successfully all needed parent directories!");
      } else {
         this.save((Writer)(new OutputStreamWriter(Files.newOutputStream(var1.toPath()), this.options().charset())));
      }
   }

   public void save(String var1) throws IOException {
      Validate.notNull(var1, "File cannot be null");
      this.save(new File(var1));
   }

   public void save(Writer var1) throws IOException {
      Validate.notNull(var1, "Writer cannot be null");

      try {
         var1.write(this.saveToString());
      } finally {
         var1.close();
      }

   }

   public void load(String var1) throws FileNotFoundException, IOException, InvalidConfigurationException {
      Validate.notNull(var1, "File cannot be null");
      this.load(new File(var1));
   }

   public void load(File var1) throws FileNotFoundException, IOException, InvalidConfigurationException {
      Validate.notNull(var1, "File cannot be null");
      this.load(Files.newInputStream(var1.toPath()));
   }

   public void load(InputStream var1) throws IOException, InvalidConfigurationException {
      Validate.notNull(var1, "Stream cannot be null");
      this.load((Reader)(new InputStreamReader(var1, this.options().charset())));
   }

   public void load(Reader var1) throws IOException, InvalidConfigurationException {
      Validate.notNull(var1, "Reader cannot be null");
      BufferedReader var2 = var1 instanceof BufferedReader ? (BufferedReader)var1 : new BufferedReader(var1);
      Throwable var3 = null;

      try {
         StringBuilder var4 = new StringBuilder();

         String var5;
         while((var5 = var2.readLine()) != null) {
            var4.append(var5);
            var4.append('\n');
         }

         this.loadFromString(var4.toString());
      } catch (Throwable var13) {
         var3 = var13;
         throw var13;
      } finally {
         if (var2 != null) {
            if (var3 != null) {
               try {
                  var2.close();
               } catch (Throwable var12) {
                  var3.addSuppressed(var12);
               }
            } else {
               var2.close();
            }
         }

      }

   }

   public FileConfigurationOptions options() {
      if (this.options == null) {
         this.options = new FileConfigurationOptions(this);
      }

      return (FileConfigurationOptions)this.options;
   }

   public String buildHeader() {
      FileConfigurationOptions var1 = this.options();
      if (!var1.copyHeader()) {
         return "";
      } else {
         Configuration var2 = this.getDefaults();
         if (var2 instanceof FileConfiguration) {
            FileConfiguration var3 = (FileConfiguration)var2;
            String var4 = var3.buildHeader();
            if (var4 != null && !var4.isEmpty()) {
               return var4;
            }
         }

         String var6 = var1.header();
         CommentFormatter var7 = var1.headerFormatter();
         if (var7 != null) {
            String var5 = var7.dump(var6);
            return var5 != null ? var5 : "";
         } else {
            return var6 != null && !var6.isEmpty() ? var6 + '\n' : "";
         }
      }
   }
}
