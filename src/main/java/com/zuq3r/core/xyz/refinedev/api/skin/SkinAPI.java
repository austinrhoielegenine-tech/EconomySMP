package com.zuq3r.core.xyz.refinedev.api.skin;

import com.google.common.collect.Iterables;
import com.google.gson.Gson;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import lombok.Generated;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import com.zuq3r.core.xyz.refinedev.api.skin.data.CachedSkin;
import com.zuq3r.core.xyz.refinedev.api.skin.player.IPlayerAdapter;
import com.zuq3r.core.xyz.refinedev.api.skin.player.impl.ModernAdapter;
import com.zuq3r.core.xyz.refinedev.api.skin.profile.MojangProfileProvider;

public class SkinAPI {
   private static SkinAPI instance;
   public static final CachedSkin DEFAULT = new CachedSkin("Default", "", "");
   private final Map<String, CompletableFuture<GameProfile>> skinFutures;
   private final Map<String, CachedSkin> temporaryCache;
   private final IPlayerAdapter playerAdapter;
   private final MojangProfileProvider gameProfileProvider;
   public static String VERSION;
   public static int MINOR_VERSION;
   public static boolean SUPPORTS_CARBON;

   static {
      try {
         String var0 = Bukkit.getServer().getClass().getPackage().getName();
         VERSION = var0.length() < 4 ? var0.split("\\.")[2] : var0.split("\\.")[3];
         MINOR_VERSION = parseMinorVersion(VERSION);
      } catch (Exception var4) {
         VERSION = "v" + Bukkit.getServer().getBukkitVersion().replace("-SNAPSHOT", "").replace("-R0.", "_R").replace(".", "_");
         MINOR_VERSION = parseMinorVersion(VERSION);
      }

      try {
         Class.forName("com.zuq3r.core.xyz.refinedev.spigot.features.combat.CombatAPI");
         SUPPORTS_CARBON = true;
      } catch (ClassNotFoundException var3) {
         try {
            Class.forName("com.zuq3r.core.xyz.refinedev.spigot.api.knockback.KnockbackAPI");
            SUPPORTS_CARBON = true;
         } catch (ClassNotFoundException var2) {
            SUPPORTS_CARBON = false;
         }
      }

   }

   public SkinAPI(MojangProfileProvider var1) {
      this.skinFutures = new ConcurrentHashMap();
      this.temporaryCache = new ConcurrentHashMap();
      instance = this;
      if (MINOR_VERSION >= 13 && MINOR_VERSION <= 26) {
         this.gameProfileProvider = var1;
         this.playerAdapter = new ModernAdapter();
      } else {
         throw new UnsupportedOperationException("SkinAPI only supports Minecraft 1.13 – 1.26. Detected version: " + VERSION);
      }
   }

   public SkinAPI(Plugin var1, Gson var2) {
      this(new MojangProfileProvider(var1, var2));
   }

   public SkinAPI() {
      this(new MojangProfileProvider());
   }

   public CachedSkin getByPlayer(Player var1) {
      CachedSkin var2 = this.getSkin(var1.getName());
      if (var2 != null) {
         return var2;
      } else {
         var2 = this.playerAdapter.getByPlayer(var1);
         if (var2 == null) {
            return DEFAULT;
         } else {
            this.temporaryCache.put(var1.getName(), var2);
            return var2;
         }
      }
   }

   public void fetchSkin(String var1, Consumer<CachedSkin> var2) {
      Player var3 = Bukkit.getPlayerExact(var1);
      if (var3 != null) {
         CachedSkin var6 = this.getByPlayer(var3);
         var2.accept(var6);
      } else {
         BiConsumer<GameProfile, Throwable> var4 = (var2x, var3x) -> {
            if (var2x != null && !var2x.getProperties().isEmpty()) {
               Optional<Property> var4_100 = getTextureProperty(var2x);
               if (!var4_100.isPresent()) {
                  var2.accept(DEFAULT);
               } else {
                  String var5 = ((Property)var4_100.get()).value();
                  String var6 = ((Property)var4_100.get()).signature();
                  CachedSkin var7 = new CachedSkin(var1, var5, var6);
                  var2.accept(var7);
               }
            } else {
               var2.accept(DEFAULT);
            }
         };
         if (this.skinFutures.containsKey(var1)) {
            CompletableFuture var7 = (CompletableFuture)this.skinFutures.get(var1);
            var7.whenComplete(var4);
         } else {
            CompletableFuture var5 = CompletableFuture.supplyAsync(() -> this.gameProfileProvider.getProfile(var1));
            var5.whenComplete(var4);
            this.skinFutures.put(var1, var5);
         }
      }
   }

   public static Optional<Property> getTextureProperty(GameProfile var0) {
      return Optional.ofNullable((Property)Iterables.getFirst(var0.getProperties().get("textures"), (Object)null));
   }

   public CachedSkin getSkin(String var1) {
      return (CachedSkin)((java.util.Map)this.temporaryCache).getOrDefault(var1, null);
   }

   public void clear(Player var1) {
      this.temporaryCache.remove(var1.getName());
   }

   private static int parseMinorVersion(String var0) {
      String var1 = var0.startsWith("v") ? var0.substring(1) : var0;
      String[] var2 = var1.split("_");

      int var3;
      try {
         var3 = Integer.parseInt(var2[0]);
      } catch (NumberFormatException var5) {
         var3 = 0;
      }

      if (var3 == 1 && var2.length > 1) {
         try {
            return Integer.parseInt(var2[1]);
         } catch (NumberFormatException var6) {
         }
      }

      return var3;
   }

   @Generated
   public static SkinAPI getInstance() {
      return instance;
   }

   @Generated
   public Map<String, CachedSkin> getTemporaryCache() {
      return this.temporaryCache;
   }
}
