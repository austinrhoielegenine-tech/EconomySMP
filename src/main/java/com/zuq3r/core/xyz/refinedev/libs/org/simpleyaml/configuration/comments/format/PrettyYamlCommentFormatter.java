package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.KeyTree;

public class PrettyYamlCommentFormatter extends YamlCommentFormatter {
   public PrettyYamlCommentFormatter() {
      this(new YamlCommentFormatterConfiguration());
   }

   public PrettyYamlCommentFormatter(YamlCommentFormatterConfiguration var1) {
      this(var1, new YamlSideCommentFormatterConfiguration());
   }

   public PrettyYamlCommentFormatter(YamlCommentFormatterConfiguration var1, YamlSideCommentFormatterConfiguration var2) {
      super(var1, var2);
      this.stripPrefix(true).trim(true);
   }

   public String dump(String var1, CommentType var2, KeyTree.Node var3) {
      if (var2 == CommentType.BLOCK && var3 != null && var3.getIndentation() == 0 && !var3.isFirstNode()) {
         YamlCommentFormatterConfiguration var4 = this.formatterConfiguration(CommentType.BLOCK);
         String var5 = var4.prefixFirst();
         String var6 = var4.prefixMultiline();
         var4.prefix('\n' + var5, var6);
         String var7 = super.dump(var1, var2, var3);
         var4.prefix(var5, var6);
         return var7;
      } else {
         return super.dump(var1, var2, var3);
      }
   }
}
