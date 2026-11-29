package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.ConfigurationWrapper;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormat;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormatter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;

public class YamlFileWrapper extends ConfigurationWrapper<YamlFile> {
   public YamlFileWrapper(YamlFile var1, String var2) {
      super(var1, var2);
   }

   protected YamlFileWrapper(YamlFile var1, String var2, YamlFileWrapper var3) {
      super(var1, var2, var3);
   }

   public YamlFileWrapper comment(String var1) {
      ((YamlFile)this.configuration).setComment(this.path, var1, CommentType.BLOCK);
      return this;
   }

   public YamlFileWrapper comment(String var1, YamlCommentFormatter var2) {
      ((YamlFile)this.configuration).setComment(this.path, var1, CommentType.BLOCK, var2);
      return this;
   }

   public YamlFileWrapper comment(String var1, YamlCommentFormat var2) {
      ((YamlFile)this.configuration).setComment(this.path, var1, CommentType.BLOCK, var2);
      return this;
   }

   public YamlFileWrapper commentSide(String var1) {
      ((YamlFile)this.configuration).setComment(this.path, var1, CommentType.SIDE);
      return this;
   }

   public YamlFileWrapper commentSide(String var1, YamlCommentFormatter var2) {
      ((YamlFile)this.configuration).setComment(this.path, var1, CommentType.SIDE, var2);
      return this;
   }

   public YamlFileWrapper commentSide(String var1, YamlCommentFormat var2) {
      ((YamlFile)this.configuration).setComment(this.path, var1, CommentType.SIDE, var2);
      return this;
   }

   public YamlFileWrapper blankLine() {
      YamlFile var10001 = this.configuration;
      this.apply(var10001::setBlankLine);
      return this;
   }

   public YamlFileWrapper path(String var1) {
      return new YamlFileWrapper(this.configuration, var1, this);
   }

   public YamlFileWrapper set(Object var1) {
      super.set(var1);
      return this;
   }

   public YamlFileWrapper setChild(String var1, Object var2) {
      super.setChild(var1, var2);
      return this;
   }

   public YamlFileWrapper set(Object var1, QuoteStyle var2) {
      ((YamlFile)this.configuration).set(this.path, var1, var2);
      return this;
   }

   public YamlFileWrapper setChild(String var1, Object var2, QuoteStyle var3) {
      ((YamlFile)this.configuration).set(this.childPath(var1), var2, var3);
      return this;
   }

   public YamlFileWrapper addDefault(Object var1) {
      super.addDefault(var1);
      return this;
   }

   public YamlFileWrapper addDefault(String var1, Object var2) {
      super.addDefault(var1, var2);
      return this;
   }

   public YamlFileWrapper createSection() {
      super.createSection();
      return this;
   }

   public YamlFileWrapper createSection(String var1) {
      super.createSection(var1);
      return this;
   }

   public YamlFileWrapper parent() {
      if (this.parent == null && this.path != null) {
         int var1 = this.path.lastIndexOf(((YamlFile)this.configuration).options().pathSeparator());
         if (var1 >= 0) {
            return new YamlFileWrapper(this.configuration, this.path.substring(0, var1));
         }
      }

      return (YamlFileWrapper)this.parent;
   }
}
