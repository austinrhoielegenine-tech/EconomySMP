package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class YamlCommentFormatterConfiguration extends CommentFormatterConfiguration {
   public static final String COMMENT_INDICATOR = "#";
   public static final String DEFAULT_COMMENT_PREFIX = "# ";
   private boolean stripPrefix;
   private boolean trim;

   public YamlCommentFormatterConfiguration() {
      this("# ");
   }

   public YamlCommentFormatterConfiguration(String var1) {
      this.stripPrefix = false;
      this.trim = true;
      this.prefix(var1);
   }

   public YamlCommentFormatterConfiguration(String var1, String var2) {
      this.stripPrefix = false;
      this.trim = true;
      this.prefix(var1, var2);
   }

   public YamlCommentFormatterConfiguration prefix(String var1) {
      this.checkCommentPrefix(var1);
      super.prefix(var1, var1);
      return this;
   }

   public YamlCommentFormatterConfiguration prefix(String var1, String var2) {
      this.checkCommentPrefix(var1);
      this.checkCommentPrefixMultiline(var2);
      super.prefix(var1, var2);
      return this;
   }

   public YamlCommentFormatterConfiguration suffix(String var1) {
      this.checkCommentSuffix(var1);
      super.suffix(var1);
      return this;
   }

   public YamlCommentFormatterConfiguration suffix(String var1, String var2) {
      this.checkCommentSuffix(var1);
      this.checkCommentSuffixMultiline(var2);
      super.suffix(var1, var2);
      return this;
   }

   public YamlCommentFormatterConfiguration stripPrefix(boolean var1) {
      this.stripPrefix = var1;
      return this;
   }

   public boolean stripPrefix() {
      return this.stripPrefix;
   }

   public YamlCommentFormatterConfiguration trim(boolean var1) {
      this.trim = var1;
      return this;
   }

   public boolean trim() {
      return this.trim;
   }

   protected void checkCommentPrefix(String var1) {
      Validate.notNull(var1, "Comment prefix cannot be null");
      String[] var2 = StringUtils.lines(var1, false);
      int var3 = var2.length - 1;

      for(int var4 = 0; var4 <= var3; ++var4) {
         String var5 = var2[var4].trim();
         if (var4 == var3 && !var5.startsWith("#")) {
            throw new IllegalArgumentException("Last prefix line must be optional space followed by a #");
         }

         if (!var5.isEmpty() && !var5.startsWith("#")) {
            throw new IllegalArgumentException("All comment prefix lines must be blank or optional space followed by a #");
         }
      }

   }

   protected void checkCommentPrefixMultiline(String var1) {
      this.checkCommentPrefix(var1);
   }

   protected void checkCommentSuffix(String var1) {
      Validate.notNull(var1, "Comment suffix cannot be null");
      Validate.isTrue(StringUtils.allLinesArePrefixedOrBlank(StringUtils.afterNewLine(var1), "#"), "All comment suffix lines must be blank or optional space followed by a #");
   }

   protected void checkCommentSuffixMultiline(String var1) {
      this.checkCommentSuffix(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         if (!super.equals(var1)) {
            return false;
         } else {
            YamlCommentFormatterConfiguration var2 = (YamlCommentFormatterConfiguration)var1;
            return this.stripPrefix == var2.stripPrefix && this.trim == var2.trim;
         }
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{super.hashCode(), this.stripPrefix, this.trim});
   }

   public String toString() {
      return "{stripPrefix=" + this.stripPrefix + ", trim=" + this.trim + ", " + super.toString() + '}';
   }
}
