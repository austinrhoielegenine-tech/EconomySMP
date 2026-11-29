package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class YamlSideCommentFormatterConfiguration extends YamlCommentFormatterConfiguration {
   public static final String DEFAULT_SIDE_COMMENT_PREFIX = " # ";

   public YamlSideCommentFormatterConfiguration() {
      this(" # ");
   }

   public YamlSideCommentFormatterConfiguration(String var1) {
      super(var1);
   }

   public YamlSideCommentFormatterConfiguration(String var1, String var2) {
      super(var1, var2);
   }

   public YamlSideCommentFormatterConfiguration prefix(String var1) {
      super.prefix(var1, "# ");
      return this;
   }

   public YamlSideCommentFormatterConfiguration prefix(String var1, String var2) {
      super.prefix(var1, var2);
      return this;
   }

   public YamlSideCommentFormatterConfiguration suffix(String var1) {
      super.suffix(var1);
      return this;
   }

   public YamlSideCommentFormatterConfiguration suffix(String var1, String var2) {
      super.suffix(var1, var2);
      return this;
   }

   public YamlSideCommentFormatterConfiguration trim(boolean var1) {
      super.trim(var1);
      return this;
   }

   public YamlSideCommentFormatterConfiguration stripPrefix(boolean var1) {
      super.stripPrefix(var1);
      return this;
   }

   protected void checkCommentPrefix(String var1) {
      Validate.isTrue(var1 != null && !var1.isEmpty() && Character.isWhitespace(var1.charAt(0)), "Side comment prefix must start with space");
      super.checkCommentPrefix(var1);
   }

   protected void checkCommentPrefixMultiline(String var1) {
      super.checkCommentPrefix(var1);
   }
}
