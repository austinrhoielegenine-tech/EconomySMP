package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class YamlHeaderFormatter implements CommentFormatter {
   protected YamlCommentFormatterConfiguration configuration;

   protected YamlHeaderFormatter(YamlCommentFormatterConfiguration var1) {
      Validate.notNull(var1);
      this.configuration = var1;
   }

   public YamlHeaderFormatter(String var1, boolean var2) {
      this((new YamlCommentFormatterConfiguration()).prefix(var1).stripPrefix(var2).suffix("\n\n"));
   }

   public YamlHeaderFormatter() {
      this("# ", false);
   }

   public String parse(String var1, CommentType var2, KeyTree.Node var3) throws IOException {
      return var1 == null ? null : this.parse((Reader)(new StringReader(var1)), var2, var3);
   }

   public String parse(Reader var1, CommentType var2, KeyTree.Node var3) throws IOException {
      if (var1 == null) {
         return null;
      } else {
         BufferedReader var4 = var1 instanceof BufferedReader ? (BufferedReader)var1 : new BufferedReader(var1);
         Throwable var5 = null;

         String var10;
         try {
            StringBuilder var6 = new StringBuilder();
            boolean var7 = false;

            String var8;
            while((var8 = var4.readLine()) != null) {
               String var9 = var8.trim();
               if (var9.isEmpty()) {
                  if (var7) {
                     break;
                  }

                  var6.append('\n');
               } else {
                  if (!var9.startsWith("#")) {
                     var7 = false;
                     break;
                  }

                  if (this.stripPrefix()) {
                     var8 = StringUtils.stripPrefix(var9, this.commentPrefix(), "#");
                  }

                  if (var7) {
                     var6.append('\n');
                  } else {
                     var7 = true;
                  }

                  var6.append(var8);
               }
            }

            if (!var7) {
               return null;
            }

            var10 = var6.toString();
         } catch (Throwable var20) {
            var5 = var20;
            throw var20;
         } finally {
            if (var4 != null) {
               if (var5 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var19) {
                     var5.addSuppressed(var19);
                  }
               } else {
                  var4.close();
               }
            }

         }

         return var10;
      }
   }

   public String dump(String var1, CommentType var2, KeyTree.Node var3) {
      if (var1 == null) {
         return null;
      } else {
         String var4 = null;
         String var5 = null;
         String var6 = null;
         String var7 = null;
         if (!StringUtils.allLinesArePrefixed(var1, "#")) {
            var5 = this.commentPrefix();
            var4 = this.configuration.prefixFirst(var5);
            var7 = this.configuration.suffixMultiline();
            if (!var4.equals(var5)) {
               String var8 = '\n' + var5;
               if (!var4.endsWith(var8)) {
                  var4 = var4 + var8;
               }
            }
         }

         if (!var1.endsWith(this.configuration.suffixLast())) {
            var6 = this.configuration.suffixLast();
         }

         if (var6 != null && var7 != null && !var7.isEmpty()) {
            String var9 = var7 + '\n';
            if (!var6.startsWith(var9)) {
               var6 = var9 + var6;
            }
         }

         return CommentFormatter.format(var4, var5, var1, var7, var6);
      }
   }

   public boolean stripPrefix() {
      return this.configuration.stripPrefix();
   }

   public YamlHeaderFormatter stripPrefix(boolean var1) {
      this.configuration.stripPrefix(var1);
      return this;
   }

   public String commentPrefix() {
      return this.configuration.prefixMultiline("# ");
   }

   public YamlHeaderFormatter commentPrefix(String var1) {
      String var2 = this.configuration.prefixFirst("# ");
      if (var2.equals("# ")) {
         var2 = var1;
      }

      this.configuration.prefix(var2, var1);
      return this;
   }

   public YamlHeaderFormatter prefixFirst(String var1) {
      this.configuration.prefix(var1, this.commentPrefix());
      return this;
   }

   public YamlHeaderFormatter commentSuffix(String var1) {
      this.configuration.suffix(this.configuration.suffixLast("\n\n"), var1);
      return this;
   }

   public YamlHeaderFormatter suffixLast(String var1) {
      if (var1 == null) {
         var1 = "\n\n";
      } else if (!var1.endsWith("\n\n")) {
         var1 = var1 + "\n\n";
      }

      this.configuration.suffix(var1);
      return this;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         YamlHeaderFormatter var2 = (YamlHeaderFormatter)var1;
         return Objects.equals(this.configuration, var2.configuration);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.configuration});
   }
}
