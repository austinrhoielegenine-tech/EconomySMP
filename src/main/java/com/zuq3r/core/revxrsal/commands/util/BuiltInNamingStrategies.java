package com.zuq3r.core.revxrsal.commands.util;

public final class BuiltInNamingStrategies {
   public static String separateCamelCase(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();

      for(int var3 = 0; var3 < var0.length(); ++var3) {
         char var4 = var0.charAt(var3);
         if (Character.isUpperCase(var4) && var2.length() != 0) {
            var2.append(var1);
         }

         var2.append(var4);
      }

      return var2.toString();
   }

   public static String upperCaseFirstLetter(String var0) {
      StringBuilder var1 = new StringBuilder();
      int var2 = 0;

      char var3;
      for(var3 = var0.charAt(var2); var2 < var0.length() - 1 && !Character.isLetter(var3); var3 = var0.charAt(var2)) {
         var1.append(var3);
         ++var2;
      }

      if (!Character.isUpperCase(var3)) {
         char var10000 = Character.toUpperCase(var3);
         ++var2;
         String var4 = modifyString(var10000, var0, var2);
         return var1.append(var4).toString();
      } else {
         return var0;
      }
   }

   private static String modifyString(char var0, String var1, int var2) {
      return var2 < var1.length() ? var0 + var1.substring(var2) : String.valueOf(var0);
   }
}
