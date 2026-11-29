package com.zuq3r.core.xyz.refinedev.api.skin.profile;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;
import org.bukkit.plugin.Plugin;

public class MojangProfileProvider {
   private static final String UUID_URL = "https://api.mojang.com/users/profiles/minecraft/";
   private static final String PROFILE_URL = "https://sessionserver.mojang.com/session/minecraft/profile/";
   private static final String UNSIGNED_PARAM = "?unsigned=false";
   private static final int TIMEOUT_MS = 5000;
   private final Plugin plugin;
   private final Gson gson;

   public MojangProfileProvider(Plugin var1, Gson var2) {
      this.plugin = var1;
      this.gson = var2;
   }

   public MojangProfileProvider() {
      this((Plugin)null, (Gson)null);
   }

   public GameProfile getProfile(String var1) {
      try {
         String var2 = this.fetchUuid(var1);
         return var2 == null ? emptyProfile(var1) : this.fetchSessionProfile(var2, var1);
      } catch (Exception var3) {
         return emptyProfile(var1);
      }
   }

   private String fetchUuid(String var1) throws Exception {
      JsonObject var2 = this.getJson("https://api.mojang.com/users/profiles/minecraft/" + var1);
      return var2 != null && var2.has("id") ? var2.get("id").getAsString() : null;
   }

   private GameProfile fetchSessionProfile(String var1, String var2) throws Exception {
      JsonObject var3 = this.getJson("https://sessionserver.mojang.com/session/minecraft/profile/" + var1 + "?unsigned=false");
      if (var3 == null) {
         return emptyProfile(var2);
      } else {
         UUID var4 = fromTrimmed(var1);
         String var5 = var3.has("name") ? var3.get("name").getAsString() : var2;
         GameProfile var6 = new GameProfile(var4, var5);
         if (var3.has("properties")) {
            for(JsonElement var7 : var3.getAsJsonArray("properties")) {
               JsonObject var9 = var7.getAsJsonObject();
               String var10 = var9.get("name").getAsString();
               String var11 = var9.get("value").getAsString();
               String var12 = var9.has("signature") ? var9.get("signature").getAsString() : null;
               var6.getProperties().put(var10, new Property(var10, var11, var12));
            }
         }

         return var6;
      }
   }

   private JsonObject getJson(String var1) throws Exception {
      URL var2 = new URL(var1);
      HttpURLConnection var3 = (HttpURLConnection)var2.openConnection();
      var3.setConnectTimeout(5000);
      var3.setReadTimeout(5000);
      var3.setRequestMethod("GET");
      var3.setRequestProperty("User-Agent", "SkinAPI/1.3");
      int var4 = var3.getResponseCode();
      if (var4 != 204 && var4 != 404) {
         JsonObject var10;
         try {
            Throwable var5 = null;
            Object var6 = null;

            try {
               InputStreamReader var7 = new InputStreamReader(var3.getInputStream());

               try {
                  JsonElement var8 = (new JsonParser()).parse(var7);
                  var10 = var8.isJsonObject() ? var8.getAsJsonObject() : null;
               } finally {
                  if (var7 != null) {
                     var7.close();
                  }

               }
            } catch (Throwable var21) {
               if (var5 == null) {
                  var5 = var21;
               } else if (var5 != var21) {
                  var5.addSuppressed(var21);
               }

               throw var5;
            }
         } finally {
            var3.disconnect();
         }

         return var10;
      } else {
         return null;
      }
   }

   private static GameProfile emptyProfile(String var0) {
      return new GameProfile(UUID.randomUUID(), var0);
   }

   private static UUID fromTrimmed(String var0) {
      String var1 = var0.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5");
      return UUID.fromString(var1);
   }
}
