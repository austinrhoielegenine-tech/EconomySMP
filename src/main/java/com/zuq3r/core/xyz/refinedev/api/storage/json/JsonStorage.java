package com.zuq3r.core.xyz.refinedev.api.storage.json;

import com.google.gson.Gson;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public class JsonStorage<T> {
   private static final Logger LOGGER = LogManager.getLogger(JsonStorage.class);
   private final String name;
   private final File file;
   private final Gson gson;

   public JsonStorage(String var1, JavaPlugin var2, Gson var3) {
      this(var1, new File(var2.getDataFolder().getAbsolutePath() + File.separator + "data"), var3);
   }

   public JsonStorage(String var1, File var2, Gson var3) {
      if (!var2.exists()) {
         boolean var4 = var2.mkdir();
         if (!var4) {
            LOGGER.info("[Storage] Couldn't create " + var1 + "'s storage");
         }
      }

      this.file = new File(var2, var1 + ".json");
      this.gson = var3;
      this.name = var1;
      if (!this.file.exists()) {
         try {
            boolean var6 = this.file.createNewFile();
            if (!var6) {
               LOGGER.info("[Storage] Couldn't create " + var1 + "'s storage");
            }
         } catch (IOException var5) {
            var5.printStackTrace();
         }
      }

   }

   public T getData(Type var1) {
      try {
         FileReader var2 = new FileReader(this.file);

         Object var3;
         try {
            var3 = this.gson.fromJson(var2, var1);
         } catch (Throwable var6) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }

            throw var6;
         }

         var2.close();
         return (T)var3;
      } catch (IOException var7) {
         LOGGER.info("[Storage] Unable to load JSON Storage for " + this.name + ", check for syntax errors!");
         var7.printStackTrace();
         return null;
      }
   }

   public void saveAsync(T var1) {
      CompletableFuture.runAsync(() -> this.save(var1));
   }

   public void save(T var1) {
      try {
         FileWriter var2 = new FileWriter(this.file);

         try {
            this.gson.toJson(var1, var2);
         } catch (Throwable var6) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }

            throw var6;
         }

         var2.close();
      } catch (IOException var7) {
         var7.printStackTrace();
      }

   }
}
