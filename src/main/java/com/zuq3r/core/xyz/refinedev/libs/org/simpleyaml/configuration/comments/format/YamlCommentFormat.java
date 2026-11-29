package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

public enum YamlCommentFormat {
   DEFAULT(YamlCommentFormatter::new),
   PRETTY(PrettyYamlCommentFormatter::new),
   BLANK_LINE(BlankLineYamlCommentFormatter::new),
   RAW(() -> (new YamlCommentFormatter()).stripPrefix(false).trim(false));

   private YamlCommentFormatter yamlCommentFormatter;
   private final YamlCommentFormatterFactory yamlCommentFormatterFactory;

   private YamlCommentFormat(YamlCommentFormatterFactory var3) {
      this.yamlCommentFormatterFactory = var3;
   }

   public YamlCommentFormatter commentFormatter() {
      if (this.yamlCommentFormatter == null) {
         this.buildCommentFormatter();
      }

      return this.yamlCommentFormatter;
   }

   private void buildCommentFormatter() {
      this.yamlCommentFormatter = this.yamlCommentFormatterFactory.commentFormatter();
   }

   public static void reset() {
      for(YamlCommentFormat var3 : values()) {
         if (var3.yamlCommentFormatter != null) {
            var3.buildCommentFormatter();
         }
      }

   }

   @FunctionalInterface
   public interface YamlCommentFormatterFactory {
      YamlCommentFormatter commentFormatter();
   }
}
