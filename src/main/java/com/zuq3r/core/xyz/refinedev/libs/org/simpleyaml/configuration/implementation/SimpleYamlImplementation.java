package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationSection;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.YamlCommentDumper;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.YamlCommentMapper;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.YamlCommentParser;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfiguration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlFile;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlConstructor;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlImplementation;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.SnakeYamlRepresenter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.LoaderOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.YAMLException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.resolver.Resolver;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.exceptions.InvalidConfigurationException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.SectionUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.SupplierIO;

public class SimpleYamlImplementation extends SnakeYamlImplementation {
   public SimpleYamlImplementation() {
   }

   public SimpleYamlImplementation(LoaderOptions var1, DumperOptions var2) {
      super(var1, var2);
   }

   public SimpleYamlImplementation(SnakeYamlRepresenter var1) {
      super(var1);
   }

   public SimpleYamlImplementation(SnakeYamlConstructor var1, SnakeYamlRepresenter var2) {
      super(var1, var2);
   }

   public SimpleYamlImplementation(SnakeYamlConstructor var1, SnakeYamlRepresenter var2, Resolver var3) {
      super(var1, var2, var3);
   }

   public void setComment(String var1, String var2, CommentType var3) {
      if (this.yamlCommentMapper == null) {
         this.options.useComments(true);
         this.yamlCommentMapper = new YamlCommentMapper(this.options);
      }

      this.yamlCommentMapper.setComment(var1, var2, var3);
   }

   public void load(SupplierIO.Reader var1, ConfigurationSection var2) throws IOException, InvalidConfigurationException {
      if (var1 != null) {
         this.load((Reader)var1.get(), var2);
         if (this.options.useComments()) {
            this.parseComments((Reader)var1.get());
         }
      }

   }

   public void load(Reader var1, ConfigurationSection var2) throws IOException, InvalidConfigurationException {
      this.configure(this.options);
      if (var1 != null && var2 != null) {
         try {
            Map var3 = (Map)this.getYaml().load(var1);
            if (var3 != null) {
               SectionUtils.convertMapsToSections(var3, var2);
            }
         } catch (YAMLException var8) {
            throw new InvalidConfigurationException(var8);
         } catch (ClassCastException var9) {
            throw new InvalidConfigurationException("Top level is not a Map.");
         } finally {
            var1.close();
         }
      }

   }

   public void dump(Writer var1, ConfigurationSection var2) throws IOException {
      this.configure(this.options);
      if (this.hasContent(var1, var2)) {
         if (this.options.useComments()) {
            YamlCommentDumper var3 = new YamlCommentDumper(this.parseComments(), (var2x) -> super.dumpYaml(var2x, var2), var1);
            var3.dump();
         } else {
            super.dumpYaml(var1, var2);
         }
      }

   }

   private YamlCommentMapper parseComments() throws IOException {
      if (this.yamlCommentMapper != null) {
         return this.yamlCommentMapper;
      } else {
         YamlConfiguration var1 = this.options.configuration();
         BufferedReader var2 = null;
         if (var1 instanceof YamlFile) {
            File var3 = ((YamlFile)var1).getConfigurationFile();
            if (var3 != null) {
               var2 = var3.exists() ? Files.newBufferedReader(var3.toPath(), this.options.charset()) : null;
            }
         }

         return this.parseComments(var2);
      }
   }

   public YamlCommentMapper parseComments(Reader var1) throws InvalidConfigurationException {
      try {
         if (var1 != null) {
            this.yamlCommentMapper = new YamlCommentParser(this.options, var1);
            ((YamlCommentParser)this.yamlCommentMapper).parse();
         } else {
            this.yamlCommentMapper = new YamlCommentMapper(this.options);
         }

         return this.yamlCommentMapper;
      } catch (IOException var3) {
         throw new InvalidConfigurationException(var3);
      }
   }

   public void configure(YamlConfigurationOptions var1) {
      super.configure(var1);
      this.loaderOptions.setProcessComments(false);
      this.dumperOptions.setProcessComments(false);
   }
}
