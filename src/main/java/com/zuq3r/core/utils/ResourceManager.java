package com.zuq3r.core.utils;

import java.io.File;
import java.io.InputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import org.bukkit.plugin.java.JavaPlugin;

public final class ResourceManager {
   private static final String[] ECONOMY_FILES = new String[]{"config.yml", "database.yml", "sounds.yml", "worth.yml", "shop/shop.yml", "scoreboard.yml", "rtp.yml", "messages.yml", "menus.yml", "death-messages.yml", "billford.yml"};

   public static void copyResources(JavaPlugin var0, String var1) {
      File var2 = new File(var0.getDataFolder().getParentFile(), "Economy");
      if (!var2.exists()) {
         var2.mkdirs();
      }

      File var3 = new File(var0.getDataFolder(), "data");
      if (!var3.exists()) {
         var3.mkdirs();
      }

      for(String var7 : ECONOMY_FILES) {
         File var8 = new File(var2, var7);
         if (!var8.exists() && "shop/shop.yml".equals(var7)) {
            File legacyShop = new File(var2, "shop.yml");
            if (legacyShop.exists()) {
               try { Files.copy(legacyShop.toPath(), var8.toPath()); }
               catch (Exception migrationError) { var0.getLogger().warning("Failed to migrate old shop.yml: " + migrationError.getMessage()); }
            }
         }
         if (!var8.exists()) {
            var8.getParentFile().mkdirs();
            String var9 = var1 + "/" + var7;

            try {
               InputStream var10 = var0.getResource(var9);

               label57: {
                  try {
                     if (var10 == null) {
                        break label57;
                     }

                     Files.copy(var10, var8.toPath(), new CopyOption[0]);
                  } catch (Throwable var14) {
                     if (var10 != null) {
                        try {
                           var10.close();
                        } catch (Throwable var13) {
                           var14.addSuppressed(var13);
                        }
                     }

                     throw var14;
                  }

                  if (var10 != null) {
                     var10.close();
                  }
                  continue;
               }

               if (var10 != null) {
                  var10.close();
               }
            } catch (Exception var15) {
               var0.getLogger().warning("Failed to copy " + var7 + ": " + var15.getMessage());
            }
         }
      }

   }
}
