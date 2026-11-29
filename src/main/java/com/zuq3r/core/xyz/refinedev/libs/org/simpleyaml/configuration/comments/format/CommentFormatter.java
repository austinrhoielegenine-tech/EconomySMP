package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;

public interface CommentFormatter {
   String parse(Reader var1, CommentType var2, KeyTree.Node var3) throws IOException;

   String dump(String var1, CommentType var2, KeyTree.Node var3);

   default String parse(String var1, CommentType var2, KeyTree.Node var3) throws IOException {
      return this.parse((Reader)(new StringReader(var1)), var2, var3);
   }

   default String parse(Reader var1, CommentType var2) throws IOException {
      return this.parse((Reader)var1, var2, (KeyTree.Node)null);
   }

   default String parse(String var1, CommentType var2) throws IOException {
      return this.parse((String)var1, var2, (KeyTree.Node)null);
   }

   default String parse(Reader var1) throws IOException {
      return this.parse(var1, CommentType.BLOCK);
   }

   default String parse(String var1) throws IOException {
      return this.parse(var1, CommentType.BLOCK);
   }

   default String dump(String var1, CommentType var2) {
      return this.dump(var1, var2, (KeyTree.Node)null);
   }

   default String dump(String var1) {
      return this.dump(var1, CommentType.BLOCK);
   }

   static String format(int var0, String var1, String var2, String var3, CommentType var4, String var5, String var6) {
      if (var3 == null) {
         return "";
      } else {
         Stream var7 = Arrays.stream(StringUtils.lines(var3, var3.trim().isEmpty()));
         String var8 = StringUtils.indentation(var0);
         String var9 = "\n" + var8;
         String var10;
         if (var5 == null) {
            var10 = var9;
         } else {
            var10 = String.join(var9, StringUtils.lines(var5, false)) + var9;
         }

         if (var1 == null) {
            var1 = "";
         } else {
            var1 = String.join(var9, StringUtils.lines(var1, false));
         }

         if (var2 == null) {
            var2 = var1;
         } else {
            var2 = String.join(var9, StringUtils.lines(var2, false));
         }

         if (var4 == CommentType.BLOCK) {
            var1 = var8 + var1;
         }

         var10 = var10 + var2;
         if (var6 == null) {
            var6 = "";
         } else {
            var6 = String.join(var9, StringUtils.lines(var6, false));
         }

         return (String)var7.collect(Collectors.joining(var10, var1, var6));
      }
   }

   static String format(String var0, String var1, String var2, String var3, String var4) {
      return format(0, var0, var1, var2, CommentType.BLOCK, var3, var4);
   }

   static String format(int var0, String var1, CommentType var2, CommentFormatterConfiguration var3) {
      return format(var0, var3.prefixFirst(), var3.prefixMultiline(), var1, var2, var3.suffixMultiline(), var3.suffixLast());
   }
}
