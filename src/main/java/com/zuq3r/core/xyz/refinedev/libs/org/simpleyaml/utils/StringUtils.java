package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils;

import java.util.Arrays;
import java.util.regex.Pattern;

public final class StringUtils {
   public static final String BLANK_LINE = "\n\n";
   public static final Pattern NEW_LINE = Pattern.compile("\\R");
   public static final Pattern INDENTATION = Pattern.compile("^[^\\S\n]+", 8);
   public static final Pattern LIST_INDEX = Pattern.compile("^(.*)\\[(-?\\d+)]$", 32);
   public static final char ESCAPE_CHAR = '\\';
   private static String SEPARATOR = ".";
   private static String ESCAPE_SEPARATOR;

   public static String[] splitNewLines(String var0, int var1) {
      return NEW_LINE.split(var0, var1);
   }

   public static String[] lines(String var0, boolean var1) {
      return splitNewLines(var0, var1 ? 0 : -1);
   }

   public static String[] lines(String var0) {
      return lines(var0, true);
   }

   public static String indentation(int var0) {
      return padding(var0, ' ');
   }

   public static String padding(int var0, char var1) {
      if (var0 <= 0) {
         return "";
      } else {
         char[] var2 = new char[var0];

         for(int var3 = 0; var3 < var0; ++var3) {
            var2[var3] = var1;
         }

         return new String(var2);
      }
   }

   public static String stripIndentation(String var0) {
      return var0 == null ? null : INDENTATION.matcher(var0).replaceAll("");
   }

   public static String stripPrefix(String var0, String var1) {
      return stripPrefix(var0, var1, (String)null);
   }

   public static String stripPrefix(String var0, String var1, String var2) {
      if (var0 == null) {
         return null;
      } else {
         int var3 = 0;
         if (var1 != null && var0.startsWith(var1)) {
            var3 = var1.length();
         } else if (var2 != null && var0.startsWith(var2)) {
            var3 = var2.length();
         }

         return var0.substring(var3);
      }
   }

   public static String afterNewLine(String var0) {
      if (var0 == null) {
         return null;
      } else {
         int var1 = var0.indexOf(10);
         return var1 >= 0 ? var0.substring(var1 + 1) : "";
      }
   }

   public static String[] splitTrailingNewLines(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var1 = new String[2];

         int var2;
         for(var2 = var0.length() - 1; var2 >= 0 && var0.charAt(var2) == '\n'; --var2) {
         }

         var1[0] = var2 >= 0 ? var0.substring(0, var2 + 1) : "";
         var1[1] = var0.substring(var2 + 1);
         return var1;
      }
   }

   public static int lastSeparatorIndex(String var0, char var1, int var2) {
      if (var2 < 0) {
         var2 = 0;
      }

      boolean var3 = false;
      int var4 = var0.length();
      int var5 = -1;

      for(int var6 = var2; var6 < var4; ++var6) {
         char var7 = var0.charAt(var6);
         if (var7 == '\\') {
            var3 = !var3;
         } else {
            if (var7 == var1 && !var3) {
               var5 = var6;
            }

            var3 = false;
         }
      }

      return var5;
   }

   public static int lastSeparatorIndex(String var0, char var1) {
      return lastSeparatorIndex(var0, var1, 0);
   }

   public static int firstSeparatorIndex(String var0, char var1, int var2) {
      if (var2 < 0) {
         var2 = 0;
      }

      boolean var3 = false;
      int var4 = var0.length();

      for(int var5 = var2; var5 < var4; ++var5) {
         char var6 = var0.charAt(var5);
         if (var6 == '\\') {
            var3 = !var3;
         } else {
            if (var6 == var1 && !var3) {
               return var5;
            }

            var3 = false;
         }
      }

      return -1;
   }

   public static int firstSeparatorIndex(String var0, char var1) {
      return firstSeparatorIndex(var0, var1, 0);
   }

   public static boolean allLinesArePrefixed(String var0, String var1) {
      return Arrays.stream(lines(var0, false)).allMatch((var1x) -> var1x.trim().startsWith(var1));
   }

   public static boolean allLinesArePrefixedOrBlank(String var0, String var1) {
      return Arrays.stream(lines(var0)).map(String::trim).allMatch((var1x) -> var1x.isEmpty() || var1x.startsWith(var1));
   }

   public static String quoteNewLines(String var0) {
      return NEW_LINE.matcher(var0).replaceAll("\\\\n");
   }

   public static String stripCarriage(String var0) {
      return var0 != null ? var0.replace("\r", "") : null;
   }

   public static String wrap(String var0) {
      return var0 == null ? "" : '\'' + var0 + '\'';
   }

   public static void setSeparator(char var0) {
      SEPARATOR = String.valueOf(var0);
      ESCAPE_SEPARATOR = '\\' + SEPARATOR;
   }

   public static String escape(String var0) {
      return var0 != null ? var0.replace(SEPARATOR, ESCAPE_SEPARATOR) : null;
   }

   static {
      ESCAPE_SEPARATOR = '\\' + SEPARATOR;
   }
}
