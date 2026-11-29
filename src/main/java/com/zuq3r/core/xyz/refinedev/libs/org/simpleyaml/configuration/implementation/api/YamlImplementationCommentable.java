package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.Commentable;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.YamlCommentMapper;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;

public abstract class YamlImplementationCommentable implements YamlImplementation, Commentable {
   protected YamlCommentMapper yamlCommentMapper;
   protected YamlConfigurationOptions options;

   public void setComment(String var1, String var2, CommentType var3) {
      if (this.yamlCommentMapper != null) {
         this.yamlCommentMapper.setComment(var1, var2, var3);
      }

   }

   public String getComment(String var1, CommentType var2) {
      return this.yamlCommentMapper == null ? null : this.yamlCommentMapper.getComment(var1, var2);
   }

   public YamlCommentMapper getCommentMapper() {
      return this.yamlCommentMapper;
   }

   public void configure(YamlConfigurationOptions var1) {
      this.options = var1;
   }
}
