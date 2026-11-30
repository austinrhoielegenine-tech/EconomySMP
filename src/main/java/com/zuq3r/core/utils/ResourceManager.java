package com.zuq3r.core.utils;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import org.bukkit.plugin.java.JavaPlugin;

public final class ResourceManager {
   private static final String[] ECONOMY_FILES = {
      "config.yml", "database.yml", "sounds.yml", "worth.yml",
      "shop/shop.yml", "shop/categories/concrete.yml",
      "shop/categories/end.yml", "shop/categories/farm.yml",
      "shop/categories/gear.yml", "shop/categories/nether.yml",
      "shop/categories/redstone.yml", "shop/categories/shard.yml",
      "shop/categories/spawner.yml",
      "scoreboard.yml", "rtp.yml", "messages.yml", "menus.yml",
      "death-messages.yml", "billford.yml"
   };

   public static void copyResources(JavaPlugin plugin, String resourceRoot) {
      File economyFolder = new File(plugin.getDataFolder().getParentFile(), "Economy");
      if (!economyFolder.exists() && !economyFolder.mkdirs()) {
         plugin.getLogger().warning("Could not create Economy configuration folder: " + economyFolder);
      }
      File dataFolder = new File(plugin.getDataFolder(), "data");
      if (!dataFolder.exists()) dataFolder.mkdirs();

      for (String relative : ECONOMY_FILES) {
         File target = new File(economyFolder, relative);
         if (target.exists()) continue; // Never overwrite existing configs.
         File parent = target.getParentFile();
         if (parent != null && !parent.exists() && !parent.mkdirs()) {
            plugin.getLogger().warning("Could not create config directory: " + parent);
            continue;
         }

         String resourcePath = resourceRoot + "/" + relative;
         try (InputStream stream = plugin.getResource(resourcePath)) {
            if (stream == null) {
               plugin.getLogger().warning("Bundled resource missing: " + resourcePath);
               continue;
            }
            Files.copy(stream, target.toPath(), StandardCopyOption.COPY_ATTRIBUTES);
            plugin.getLogger().info("Created config: " + target.getPath());
         } catch (Exception ex) {
            plugin.getLogger().warning("Failed to copy " + resourcePath + ": " + ex.getMessage());
         }
      }
   }
}