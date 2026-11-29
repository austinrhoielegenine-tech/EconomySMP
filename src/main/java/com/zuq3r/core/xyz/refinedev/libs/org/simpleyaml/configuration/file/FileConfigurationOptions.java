package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.MemoryConfiguration;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.MemoryConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.CommentFormatter;

public class FileConfigurationOptions extends MemoryConfigurationOptions {
   private Charset charset;
   private String header;
   private boolean copyHeader;
   private CommentFormatter headerFormatter;

   protected FileConfigurationOptions(MemoryConfiguration var1) {
      super(var1);
      this.charset = StandardCharsets.UTF_8;
      this.header = null;
      this.copyHeader = true;
   }

   public FileConfiguration configuration() {
      return (FileConfiguration)super.configuration();
   }

   public FileConfigurationOptions pathSeparator(char var1) {
      super.pathSeparator(var1);
      return this;
   }

   public FileConfigurationOptions copyDefaults(boolean var1) {
      super.copyDefaults(var1);
      return this;
   }

   public Charset charset() {
      return this.charset;
   }

   public FileConfigurationOptions charset(Charset var1) {
      this.charset = var1;
      return this;
   }

   public boolean isUnicode() {
      return this.charset.name().startsWith("UTF");
   }

   public String header() {
      return this.header;
   }

   public FileConfigurationOptions header(String var1) {
      this.header = var1;
      return this;
   }

   public boolean copyHeader() {
      return this.copyHeader;
   }

   public FileConfigurationOptions copyHeader(boolean var1) {
      this.copyHeader = var1;
      return this;
   }

   public CommentFormatter headerFormatter() {
      return this.headerFormatter;
   }

   public FileConfigurationOptions headerFormatter(CommentFormatter var1) {
      this.headerFormatter = var1;
      return this;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof FileConfigurationOptions)) {
         return false;
      } else if (!super.equals(var1)) {
         return false;
      } else {
         FileConfigurationOptions var2 = (FileConfigurationOptions)var1;
         return this.copyHeader == var2.copyHeader && Objects.equals(this.charset, var2.charset) && Objects.equals(this.header, var2.header) && Objects.equals(this.headerFormatter, var2.headerFormatter);
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{super.hashCode(), this.charset, this.header, this.copyHeader, this.headerFormatter});
   }
}
