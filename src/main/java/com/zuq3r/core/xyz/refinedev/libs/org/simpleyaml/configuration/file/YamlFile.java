package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.util.Collection;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.Commentable;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.YamlCommentMapper;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormat;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormatter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlHeaderFormatter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.SimpleYamlImplementation;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.QuoteValue;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.YamlImplementation;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.YamlImplementationCommentable;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.SupplierIO;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class YamlFile extends YamlConfiguration implements Commentable {
   private File configFile;

   public YamlFile() {
      super((YamlImplementation)(new SimpleYamlImplementation()));
   }

   public YamlFile(YamlImplementation var1) {
      super(var1);
   }

   public YamlFile(String var1) throws IllegalArgumentException {
      this();
      this.setConfigurationFile(var1);
   }

   public YamlFile(File var1) throws IllegalArgumentException {
      this();
      this.setConfigurationFile(var1);
   }

   public YamlFile(URI var1) throws IllegalArgumentException {
      this();
      this.setConfigurationFile(var1);
   }

   public YamlFile(URL var1) throws IllegalArgumentException, URISyntaxException {
      this(var1.toURI());
   }

   public void save() throws IOException {
      Validate.notNull(this.configFile, "The configuration file is not set!");
      this.save(this.configFile);
   }

   public String saveToString() throws IOException {
      return super.saveToString();
   }

   public void setComment(String var1, String var2, CommentType var3) {
      if (this.yamlImplementation instanceof YamlImplementationCommentable) {
         ((YamlImplementationCommentable)this.yamlImplementation).setComment(var1, var2, var3);
      }

   }

   public void setComment(String var1, String var2) {
      this.setComment(var1, var2, CommentType.BLOCK);
   }

   public void setComment(String var1, String var2, CommentType var3, YamlCommentFormatter var4) {
      YamlCommentFormatter var5 = this.options().commentFormatter();
      this.setCommentFormat(var4);
      this.setComment(var1, var2, var3);
      this.setCommentFormat(var5);
   }

   public void setComment(String var1, String var2, CommentType var3, YamlCommentFormat var4) {
      Validate.notNull(var4, "yamlCommentFormat cannot be null!");
      this.setComment(var1, var2, var3, var4.commentFormatter());
   }

   public void setComment(String var1, String var2, YamlCommentFormatter var3) {
      this.setComment(var1, var2, CommentType.BLOCK, var3);
   }

   public void setComment(String var1, String var2, YamlCommentFormat var3) {
      this.setComment(var1, var2, CommentType.BLOCK, var3);
   }

   public void setBlankLine(String var1) {
      YamlCommentFormatter var2 = this.options().commentFormatter();
      this.setCommentFormat(YamlCommentFormat.RAW);
      String var3 = this.getComment(var1, CommentType.BLOCK);
      if (var3 == null) {
         this.setComment(var1, "\n", CommentType.BLOCK);
      } else {
         this.setComment(var1, '\n' + var3, CommentType.BLOCK);
      }

      this.setCommentFormat(var2);
   }

   public String getComment(String var1, CommentType var2) {
      return this.yamlImplementation instanceof YamlImplementationCommentable ? ((YamlImplementationCommentable)this.yamlImplementation).getComment(var1, var2) : null;
   }

   public String getComment(String var1) {
      return this.getComment(var1, CommentType.BLOCK);
   }

   public String getComment(String var1, CommentType var2, YamlCommentFormatter var3) {
      YamlCommentFormatter var4 = this.options().commentFormatter();
      this.setCommentFormat(var3);
      String var5 = this.getComment(var1, var2);
      this.setCommentFormat(var4);
      return var5;
   }

   public String getComment(String var1, CommentType var2, YamlCommentFormat var3) {
      Validate.notNull(var3, "yamlCommentFormat cannot be null!");
      return this.getComment(var1, var2, var3.commentFormatter());
   }

   public String getComment(String var1, YamlCommentFormatter var2) {
      return this.getComment(var1, CommentType.BLOCK, var2);
   }

   public String getComment(String var1, YamlCommentFormat var2) {
      return this.getComment(var1, CommentType.BLOCK, var2);
   }

   public void setCommentFormat(YamlCommentFormat var1) {
      Validate.notNull(var1, "yamlCommentFormat cannot be null!");
      this.setCommentFormat(var1.commentFormatter());
   }

   public void setCommentFormat(YamlCommentFormatter var1) {
      this.options().commentFormatter(var1);
   }

   public String getHeader() {
      YamlConfigurationOptions var1 = this.options();
      YamlHeaderFormatter var2 = var1.headerFormatter();

      try {
         return var2.parse(var2.dump(var1.header()));
      } catch (IOException var4) {
         throw new RuntimeException("Cannot parse header", var4);
      }
   }

   public void setHeader(String var1) {
      this.options().header(var1);
   }

   public String getFooter() {
      return this.getComment((String)null);
   }

   public void setFooter(String var1) {
      this.setComment((String)null, var1);
   }

   public YamlFileWrapper path(String var1) {
      return new YamlFileWrapper(this, var1);
   }

   public YamlCommentMapper getCommentMapper() {
      return this.yamlImplementation instanceof YamlImplementationCommentable ? ((YamlImplementationCommentable)this.yamlImplementation).getCommentMapper() : null;
   }

   public void set(String var1, Object var2) {
      super.set(var1, var2);
      if (this.getCommentMapper() != null) {
         Object var3 = var2 instanceof QuoteValue ? ((QuoteValue)var2).getValue() : var2;
         if (var3 instanceof Collection) {
            this.setListNode((Collection)var3, this.getCommentMapper().getNode(var1));
         }
      }

   }

   protected void setListNode(Collection<?> var1, KeyTree.Node var2) {
      if (var2 != null) {
         var2.isList(var1.size());
         int var3 = 0;

         for(Object var5 : var1) {
            if (!(var5 instanceof Collection)) {
               return;
            }

            var2 = var2.getElement(var3++);
            this.setListNode((Collection)var5, var2);
         }
      }

   }

   public void load() throws InvalidConfigurationException, IOException {
      Validate.notNull(this.configFile, "This configuration file is null!");
      this.load(this.configFile);
   }

   public void loadWithComments() throws InvalidConfigurationException, IOException {
      this.options().useComments(true);
      this.load();
   }

   public void load(SupplierIO.Reader var1) throws IOException, InvalidConfigurationException {
      super.load(var1);
   }

   public void createOrLoad() throws IOException, InvalidConfigurationException {
      this.createNewFile(false);
      this.load();
   }

   public void createOrLoadWithComments() throws IOException, InvalidConfigurationException {
      this.createNewFile(false);
      this.loadWithComments();
   }

   public boolean exists() {
      return this.configFile != null && this.configFile.exists();
   }

   public void createNewFile(boolean var1) throws IOException {
      Validate.notNull(this.configFile, "This configuration file is null!");
      if (var1 || !this.configFile.exists()) {
         try {
            File var2 = this.configFile.getParentFile();
            if (var2 != null && !var2.exists() && !var2.mkdirs()) {
               throw new IOException("Cannot create successfully all needed parent directories!");
            }

            if (!this.configFile.createNewFile() && (!var1 || !this.configFile.exists())) {
               throw new IOException("Cannot create successfully the configuration file!");
            }
         } catch (SecurityException var3) {
            throw new IOException(var3.getMessage(), var3.getCause());
         }
      }

   }

   public void createNewFile() throws IOException {
      this.createNewFile(false);
   }

   public void deleteFile() throws IOException {
      Validate.notNull(this.configFile, "This configuration file is null!");
      if (!this.configFile.delete()) {
         throw new IOException("Failed to delete " + this.configFile);
      }
   }

   public long getSize() {
      return this.configFile.length();
   }

   public String getFilePath() {
      Validate.notNull(this.configFile, "This configuration file is null!");
      return this.configFile.getAbsolutePath();
   }

   public File getConfigurationFile() {
      return this.configFile;
   }

   public void setConfigurationFile(String var1) throws IllegalArgumentException {
      Validate.notNull(var1, "Path cannot be null.");
      this.setConfigFile(new File(var1));
   }

   public void setConfigurationFile(URI var1) throws IllegalArgumentException {
      Validate.notNull(var1, "URI cannot be null.");
      this.setConfigFile(new File(var1));
   }

   public void setConfigurationFile(File var1) throws IllegalArgumentException {
      Validate.notNull(var1, "File cannot be null.");
      this.setConfigFile(var1);
   }

   private void setConfigFile(File var1) throws IllegalArgumentException {
      if (var1.isDirectory()) {
         throw new IllegalArgumentException(var1.getName() + " is a directory!");
      } else {
         this.configFile = var1;
      }
   }

   public File copyTo(String var1) throws FileNotFoundException, IllegalArgumentException, IOException {
      Validate.notNull(var1, "Path cannot be null.");
      File var2 = new File(var1);
      this.copyTo(var2);
      return var2;
   }

   public void copyTo(File var1) throws FileNotFoundException, IllegalArgumentException, IOException {
      Validate.notNull(this.configFile, "This configuration file is null!");
      if (!this.configFile.exists()) {
         throw new FileNotFoundException(this.configFile.getName() + " is not found in " + this.configFile.getAbsolutePath());
      } else if (var1.isDirectory()) {
         throw new IllegalArgumentException(var1.getAbsolutePath() + " is a directory!");
      } else {
         try {
            OutputStream var2 = Files.newOutputStream(var1.toPath());
            Throwable var3 = null;

            try {
               Files.copy(this.configFile.toPath(), var2);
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
         } catch (Exception var15) {
            var15.printStackTrace();
         }

      }
   }

   public String fileToString() throws IOException {
      return !this.exists() ? null : new String(Files.readAllBytes(this.configFile.toPath()));
   }

   public String toString() {
      try {
         return this.saveToString();
      } catch (IOException var2) {
         return var2.getMessage();
      }
   }

   public static YamlFile loadConfiguration(File var0, boolean var1) throws IOException {
      Validate.notNull(var0, "File cannot be null");
      return load((var1x) -> {
         var1x.setConfigurationFile(var0);
         var1x.load();
      }, var1);
   }

   public static YamlFile loadConfiguration(File var0) throws IOException {
      return loadConfiguration(var0, false);
   }

   public static YamlFile loadConfigurationFromString(String var0, boolean var1) throws IOException {
      return load((var1x) -> var1x.loadFromString(var0), var1);
   }

   public static YamlFile loadConfigurationFromString(String var0) throws IOException {
      return loadConfigurationFromString(var0, false);
   }

   public static YamlFile loadConfiguration(SupplierIO.Reader var0, boolean var1) throws IOException {
      Validate.notNull(var0, "Reader supplier cannot be null");
      return load((var1x) -> var1x.load(var0), var1);
   }

   public static YamlFile loadConfiguration(SupplierIO.Reader var0) throws IOException {
      return loadConfiguration(var0, false);
   }

   public static YamlFile loadConfiguration(SupplierIO.InputStream var0, boolean var1) throws IOException {
      Validate.notNull(var0, "Stream supplier cannot be null");
      return load((var1x) -> var1x.load(var0), var1);
   }

   public static YamlFile loadConfiguration(SupplierIO.InputStream var0) throws IOException {
      return loadConfiguration(var0, false);
   }

   /** @deprecated */
   @Deprecated
   public static YamlFile loadConfiguration(InputStream var0, boolean var1) throws IOException {
      Validate.notNull(var0, "Stream cannot be null");
      return load((var1x) -> var1x.load(var0), var1);
   }

   /** @deprecated */
   @Deprecated
   public static YamlFile loadConfiguration(InputStream var0) throws IOException {
      return loadConfiguration(var0, false);
   }

   /** @deprecated */
   @Deprecated
   public static YamlFile loadConfiguration(Reader var0, boolean var1) throws IOException {
      Validate.notNull(var0, "Reader cannot be null");
      return load((var1x) -> var1x.load(var0), var1);
   }

   /** @deprecated */
   @Deprecated
   public static YamlFile loadConfiguration(Reader var0) throws IOException {
      return loadConfiguration(var0, false);
   }

   private static YamlFile load(YamlFileLoader var0, boolean var1) throws IOException {
      YamlFile var2 = new YamlFile();
      var2.options().useComments(var1);
      var0.load(var2);
      return var2;
   }

   @FunctionalInterface
   private interface YamlFileLoader {
      void load(YamlFile var1) throws IOException, InvalidConfigurationException;
   }
}
