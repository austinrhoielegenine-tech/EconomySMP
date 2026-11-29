package com.zuq3r.core.xyz.refinedev.api.scoreboard.utils;

public class FastLegacyConverter {
   private static final String[] LEGACY_MAP = new String[256];

   static {
      LEGACY_MAP[48] = "<black>";
      LEGACY_MAP[49] = "<dark_blue>";
      LEGACY_MAP[50] = "<dark_green>";
      LEGACY_MAP[51] = "<dark_aqua>";
      LEGACY_MAP[52] = "<dark_red>";
      LEGACY_MAP[53] = "<dark_purple>";
      LEGACY_MAP[54] = "<gold>";
      LEGACY_MAP[55] = "<gray>";
      LEGACY_MAP[56] = "<dark_gray>";
      LEGACY_MAP[57] = "<blue>";
      LEGACY_MAP[97] = "<green>";
      LEGACY_MAP[98] = "<aqua>";
      LEGACY_MAP[99] = "<red>";
      LEGACY_MAP[100] = "<light_purple>";
      LEGACY_MAP[101] = "<yellow>";
      LEGACY_MAP[102] = "<white>";
      LEGACY_MAP[107] = "<obfuscated>";
      LEGACY_MAP[108] = "<bold>";
      LEGACY_MAP[109] = "<strikethrough>";
      LEGACY_MAP[110] = "<underlined>";
      LEGACY_MAP[111] = "<italic>";
      LEGACY_MAP[114] = "<reset>";
   }

   public static String convertToMiniMessage(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         if (var0.indexOf(167) == -1 && var0.indexOf(38) == -1) {
            return var0;
         } else {
            char[] var1 = var0.toCharArray();
            StringBuilder var2 = new StringBuilder(var0.length() + 32);
            char[] var3 = new char[5];
            int var4 = 0;

            for(int var5 = 0; var5 < var1.length; ++var5) {
               char var6 = var1[var5];
               if ((var6 == 167 || var6 == '&') && var5 + 1 < var1.length) {
                  char var7 = Character.toLowerCase(var1[var5 + 1]);
                  if (var7 == '#' && var5 + 7 < var1.length) {
                     while(var4 > 0) {
                        StringBuilder var15 = var2.append("</");
                        --var4;
                        var15.append(LEGACY_MAP[var3[var4]].substring(1));
                     }

                     var2.append("<#");

                     for(int var13 = 2; var13 <= 7; ++var13) {
                        var2.append(var1[var5 + var13]);
                     }

                     var2.append(">");
                     var5 += 7;
                     continue;
                  }

                  if (var7 == 'x' && var5 + 13 < var1.length) {
                     while(var4 > 0) {
                        StringBuilder var14 = var2.append("</");
                        --var4;
                        var14.append(LEGACY_MAP[var3[var4]].substring(1));
                     }

                     var2.append("<#").append(var1[var5 + 3]).append(var1[var5 + 5]).append(var1[var5 + 7]).append(var1[var5 + 9]).append(var1[var5 + 11]).append(var1[var5 + 13]).append(">");
                     var5 += 13;
                     continue;
                  }

                  boolean var8 = var7 >= '0' && var7 <= '9' || var7 >= 'a' && var7 <= 'f';
                  boolean var9 = var7 >= 'k' && var7 <= 'o';
                  boolean var10 = var7 == 'r';
                  if (var8 || var10) {
                     while(var4 > 0) {
                        StringBuilder var10000 = var2.append("</");
                        --var4;
                        var10000.append(LEGACY_MAP[var3[var4]].substring(1));
                     }

                     var2.append(LEGACY_MAP[var7]);
                     ++var5;
                     continue;
                  }

                  if (var9) {
                     boolean var11 = false;

                     for(int var12 = 0; var12 < var4; ++var12) {
                        if (var3[var12] == var7) {
                           var11 = true;
                           break;
                        }
                     }

                     if (!var11) {
                        var3[var4++] = var7;
                        var2.append(LEGACY_MAP[var7]);
                     }

                     ++var5;
                     continue;
                  }
               }

               var2.append(var6);
            }

            while(var4 > 0) {
               StringBuilder var16 = var2.append("</");
               --var4;
               var16.append(LEGACY_MAP[var3[var4]].substring(1));
            }

            return var2.toString();
         }
      } else {
         return var0;
      }
   }
}
