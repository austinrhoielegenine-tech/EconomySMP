package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;

public class BlankLineYamlCommentFormatter extends YamlCommentFormatter {
   public BlankLineYamlCommentFormatter() {
      this(new YamlCommentFormatterConfiguration());
   }

   public BlankLineYamlCommentFormatter(YamlCommentFormatterConfiguration var1) {
      this(var1, new YamlSideCommentFormatterConfiguration());
   }

   public BlankLineYamlCommentFormatter(YamlCommentFormatterConfiguration var1, YamlSideCommentFormatterConfiguration var2) {
      super(var1, var2);
      this.stripPrefix(true).trim(false);
      var1.prefix('\n' + var1.prefixFirst(), var1.prefixMultiline());
   }

   public String dump(String var1, CommentType var2, KeyTree.Node var3) {
      if (var2 == CommentType.SIDE) {
         String var4 = this.sideFormatter.prefixFirst();
         String var5 = '\n' + StringUtils.stripIndentation(var4);
         this.sideFormatter.prefix(var5, this.sideFormatter.prefixMultiline());
         String var6 = super.dump(var1, var2, var3);
         this.sideFormatter.prefix(var4, this.sideFormatter.prefixMultiline());
         return var6;
      } else {
         return super.dump(var1, var2, var3);
      }
   }
}
