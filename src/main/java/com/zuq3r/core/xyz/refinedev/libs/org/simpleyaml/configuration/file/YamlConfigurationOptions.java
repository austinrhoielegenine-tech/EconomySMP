package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.CommentFormatter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormat;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlCommentFormatter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format.YamlHeaderFormatter;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class YamlConfigurationOptions extends FileConfigurationOptions {
   private int indentList = 2;
   private YamlCommentFormatter commentFormatter;
   private final QuoteStyleDefaults quoteStyleDefaults = new QuoteStyleDefaults();
   private boolean useComments = false;

   protected YamlConfigurationOptions(YamlConfiguration var1) {
      super(var1);
      this.headerFormatter(new YamlHeaderFormatter());
   }

   public YamlConfiguration configuration() {
      return (YamlConfiguration)super.configuration();
   }

   public YamlConfigurationOptions copyDefaults(boolean var1) {
      super.copyDefaults(var1);
      return this;
   }

   public YamlConfigurationOptions pathSeparator(char var1) {
      super.pathSeparator(var1);
      return this;
   }

   public YamlConfigurationOptions charset(Charset var1) {
      super.charset(var1);
      return this;
   }

   public YamlConfigurationOptions header(String var1) {
      super.header(var1);
      return this;
   }

   public YamlConfigurationOptions copyHeader(boolean var1) {
      super.copyHeader(var1);
      return this;
   }

   public YamlConfigurationOptions headerFormatter(CommentFormatter var1) {
      Validate.isTrue(var1 instanceof YamlHeaderFormatter, "The header formatter must inherit YamlHeaderFormatter");
      super.headerFormatter(var1);
      return this;
   }

   public YamlHeaderFormatter headerFormatter() {
      return (YamlHeaderFormatter)super.headerFormatter();
   }

   public YamlConfigurationOptions indent(int var1) {
      Validate.isTrue(var1 >= 2, "Indent must be at least 2 characters");
      Validate.isTrue(var1 <= 9, "Indent cannot be greater than 9 characters");
      super.indent(var1);
      return this;
   }

   public int indentList() {
      return this.indentList;
   }

   public YamlConfigurationOptions indentList(int var1) {
      Validate.isTrue(var1 >= 0, "List indent must be at least 0 characters");
      Validate.isTrue(var1 <= this.indent(), "List indent cannot be greater than the indent");
      this.indentList = var1;
      return this;
   }

   public YamlCommentFormatter commentFormatter() {
      if (this.commentFormatter == null) {
         this.commentFormatter = YamlCommentFormat.DEFAULT.commentFormatter();
      }

      return this.commentFormatter;
   }

   public YamlConfigurationOptions commentFormatter(YamlCommentFormatter var1) {
      this.commentFormatter = var1;
      return this;
   }

   public YamlConfigurationOptions useComments(boolean var1) {
      this.useComments = var1;
      return this;
   }

   public boolean useComments() {
      return this.useComments;
   }

   public QuoteStyleDefaults quoteStyleDefaults() {
      return this.quoteStyleDefaults;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof YamlConfigurationOptions)) {
         return false;
      } else if (!super.equals(var1)) {
         return false;
      } else {
         YamlConfigurationOptions var2 = (YamlConfigurationOptions)var1;
         return this.indentList == var2.indentList && Objects.equals(this.commentFormatter, var2.commentFormatter);
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{super.hashCode(), this.indentList, this.commentFormatter});
   }

   public static final class QuoteStyleDefaults {
      private final Map<Class<?>, QuoteStyle> typeQuoteStyles;
      private QuoteStyle defaultQuoteStyle;

      private QuoteStyleDefaults() {
         this.typeQuoteStyles = new HashMap();
         this.defaultQuoteStyle = defaultQuoteStyle();
      }

      public QuoteStyle getDefaultQuoteStyle() {
         return this.defaultQuoteStyle;
      }

      public QuoteStyleDefaults setDefaultQuoteStyle(QuoteStyle var1) {
         if (var1 == null) {
            var1 = defaultQuoteStyle();
         }

         this.defaultQuoteStyle = var1;
         return this;
      }

      public QuoteStyleDefaults setQuoteStyle(Class<?> var1, QuoteStyle var2) {
         if (var2 == null) {
            this.typeQuoteStyles.remove(var1);
         } else {
            this.typeQuoteStyles.put(var1, var2);
         }

         return this;
      }

      public QuoteStyle getQuoteStyle(Class<?> var1) {
         QuoteStyle var2 = this.getExplicitQuoteStyleInstanceOf(var1);
         return var2 != null ? var2 : this.getDefaultQuoteStyle();
      }

      public Map<Class<?>, QuoteStyle> getQuoteStyles() {
         return this.typeQuoteStyles;
      }

      QuoteStyle getExplicitQuoteStyleInstanceOf(Class<?> var1) {
         QuoteStyle var2 = (QuoteStyle)this.typeQuoteStyles.get(var1);
         if (var2 == null && var1 != null) {
            for(Class var4 : this.typeQuoteStyles.keySet()) {
               if (var4.isAssignableFrom(var1)) {
                  return (QuoteStyle)this.typeQuoteStyles.get(var4);
               }
            }
         }

         return var2;
      }

      private static QuoteStyle defaultQuoteStyle() {
         return QuoteStyle.PLAIN;
      }
   }
}
