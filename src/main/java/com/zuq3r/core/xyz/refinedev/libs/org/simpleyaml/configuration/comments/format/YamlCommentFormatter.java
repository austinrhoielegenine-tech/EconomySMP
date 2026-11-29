package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class YamlCommentFormatter implements CommentFormatter {
   protected final YamlCommentFormatterConfiguration blockFormatter;
   protected final YamlSideCommentFormatterConfiguration sideFormatter;

   public YamlCommentFormatter(YamlCommentFormatterConfiguration var1, YamlSideCommentFormatterConfiguration var2) {
      Validate.notNull(var1, "blockFormatter configuration cannot be null!");
      Validate.notNull(var1, "sideFormatter configuration cannot be null!");
      this.blockFormatter = var1;
      this.sideFormatter = var2;
   }

   public YamlCommentFormatter(YamlCommentFormatterConfiguration var1) {
      this(var1, new YamlSideCommentFormatterConfiguration());
      this.stripPrefix(true);
   }

   public YamlCommentFormatter() {
      this(new YamlCommentFormatterConfiguration());
   }

   public String parse(Reader var1, CommentType var2, KeyTree.Node var3) throws IOException {
      if (var1 == null) {
         return null;
      } else {
         YamlCommentFormatterConfiguration var4 = this.formatterConfiguration(var2);
         String var5 = StringUtils.stripIndentation(var4.prefixFirst());
         String var6 = StringUtils.stripIndentation(var4.prefixMultiline());
         BufferedReader var7 = var1 instanceof BufferedReader ? (BufferedReader)var1 : new BufferedReader(var1);
         Throwable var8 = null;

         String var14;
         try {
            StringBuilder var9 = new StringBuilder();
            boolean var10 = var4.stripPrefix();
            String var11 = var7.readLine();
            if (var11 != null) {
               var9.append(this.parseCommentLine(var11, var5, var10));
            }

            String var12;
            while((var12 = var7.readLine()) != null) {
               var9.append('\n').append(this.parseCommentLine(var12, var6, var10));
            }

            String var13 = var9.toString();
            var14 = var4.trim() ? var13.trim() : var13;
         } catch (Throwable var23) {
            var8 = var23;
            throw var23;
         } finally {
            if (var7 != null) {
               if (var8 != null) {
                  try {
                     var7.close();
                  } catch (Throwable var22) {
                     var8.addSuppressed(var22);
                  }
               } else {
                  var7.close();
               }
            }

         }

         return var14;
      }
   }

   protected String parseCommentLine(String var1, String var2, boolean var3) {
      String var4 = StringUtils.stripIndentation(var1);
      if (var3) {
         var4 = StringUtils.stripPrefix(var4, var2, "#");
      }

      return var4;
   }

   public String dump(String var1, CommentType var2, KeyTree.Node var3) {
      YamlCommentFormatterConfiguration var4 = this.formatterConfiguration(var2);
      String var5 = null;
      String var6 = null;
      if (var1 != null) {
         if (StringUtils.allLinesArePrefixedOrBlank(var1, "#")) {
            if (var2 == CommentType.SIDE && !var1.startsWith(" ")) {
               var5 = " ";
               var6 = "";
            }
         } else {
            var5 = var4.prefixFirst();
            var6 = var4.prefixMultiline();
         }
      }

      return CommentFormatter.format(var3.getIndentation(), var5, var6, var1, var2, var4.suffixMultiline(), var4.suffixLast());
   }

   public final YamlCommentFormatterConfiguration blockFormatter() {
      return this.blockFormatter;
   }

   public final YamlSideCommentFormatterConfiguration sideFormatter() {
      return this.sideFormatter;
   }

   public final YamlCommentFormatterConfiguration formatterConfiguration(CommentType var1) {
      return (YamlCommentFormatterConfiguration)(var1 == CommentType.BLOCK ? this.blockFormatter : this.sideFormatter);
   }

   public YamlCommentFormatter stripPrefix(boolean var1) {
      this.blockFormatter.stripPrefix(var1);
      this.sideFormatter.stripPrefix(var1);
      return this;
   }

   public YamlCommentFormatter trim(boolean var1) {
      this.blockFormatter.trim(var1);
      this.sideFormatter.trim(var1);
      return this;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         YamlCommentFormatter var2 = (YamlCommentFormatter)var1;
         return Objects.equals(this.blockFormatter, var2.blockFormatter) && Objects.equals(this.sideFormatter, var2.sideFormatter);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.blockFormatter, this.sideFormatter});
   }

   public String toString() {
      return this.getClass().getSimpleName() + "{\nblockFormatter=" + this.blockFormatter + ",\nsideFormatter=" + this.sideFormatter + "\n}";
   }
}
