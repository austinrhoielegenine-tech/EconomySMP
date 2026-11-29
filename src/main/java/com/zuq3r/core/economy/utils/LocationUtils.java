package com.zuq3r.core.economy.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\rJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rJ\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"},
   d2 = {"Lcom/zuq3r/core/economy/utils/LocationUtils;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "getLocation", "Lorg/bukkit/Location;", "location", "", "getLocations", "", "path", "getRandomLocation", "getAllSpawnLocations", "getAllAfkLocations", "saveLocation", "", "addLocation", "toLocationString", "Economy"}
)
@SourceDebugExtension({"SMAP\nLocationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationUtils.kt\ncom/zuq3r/core/economy/utils/LocationUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1617#2,9:107\n1869#2:116\n1870#2:118\n1626#2:119\n1869#2,2:120\n1869#2,2:122\n1#3:117\n*S KotlinDebug\n*F\n+ 1 LocationUtils.kt\ncom/zuq3r/core/economy/utils/LocationUtils\n*L\n30#1:107,9\n30#1:116\n30#1:118\n30#1:119\n50#1:120,2\n65#1:122,2\n30#1:117\n*E\n"})
public final class LocationUtils {
   @NotNull
   public static final LocationUtils INSTANCE = new LocationUtils();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(LocationUtils::plugin_delegate$lambda$0);

   private LocationUtils() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Nullable
   public final Location getLocation(@NotNull String location) {
      Intrinsics.checkNotNullParameter(location, "location");
      CharSequence var10000 = (CharSequence)location;
      String[] var3 = new String[]{","};
      List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var10000, var3, false, 0, 6, (Object)null);
      if (parts.size() == 6) {
         World var13 = Bukkit.getWorld((String)parts.get(5));
         if (var13 == null) {
            return null;
         } else {
            World world = var13;
            double x = Double.parseDouble((String)parts.get(0));
            double y = Double.parseDouble((String)parts.get(1));
            double z = Double.parseDouble((String)parts.get(2));
            float yaw = Float.parseFloat((String)parts.get(3));
            float pitch = Float.parseFloat((String)parts.get(4));
            return new Location(world, x, y, z, yaw, pitch);
         }
      } else {
         return null;
      }
   }

   @NotNull
   public final List<Location> getLocations(@NotNull String path) {
      Intrinsics.checkNotNullParameter(path, "path");
      FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
      if (config.isList(path)) {
         List var19 = config.getStringList(path);
         Intrinsics.checkNotNullExpressionValue(var19, "getStringList(...)");
         Iterable $this$mapNotNull$iv = (Iterable)var19;
         int $i$f$mapNotNull = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$mapNotNullTo = 0;
         int $i$f$forEach = 0;

         for(Object element$iv$iv$iv : $this$mapNotNull$iv) {
            int var13 = 0;
            String it = (String)element$iv$iv$iv;
            int var15 = 0;
            LocationUtils var20 = INSTANCE;
            Intrinsics.checkNotNull(it);
            Location var21 = var20.getLocation(it);
            if (var21 != null) {
               Object it$iv$iv = var21;
               int var17 = 0;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         return (List)destination$iv$iv;
      } else {
         String var10000 = config.getString(path);
         if (var10000 == null) {
            return CollectionsKt.emptyList();
         } else {
            String single = var10000;
            return ((CharSequence)single).length() == 0 ? CollectionsKt.emptyList() : CollectionsKt.listOfNotNull(this.getLocation(single));
         }
      }
   }

   @Nullable
   public final Location getRandomLocation(@NotNull String path) {
      Intrinsics.checkNotNullParameter(path, "path");
      List locations = this.getLocations(path);
      return locations.isEmpty() ? null : (Location)CollectionsKt.random((Collection)locations, (Random)Random.Default);
   }

   @NotNull
   public final List<Location> getAllSpawnLocations() {
      FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
      List allLocations = (List)(new ArrayList());
      allLocations.addAll((Collection)this.getLocations("LOCATIONS.SPAWN-LOCATION"));
      ConfigurationSection section = config.getConfigurationSection("LOCATIONS");
      if (section != null) {
         Set var10000 = section.getKeys(false);
         if (var10000 != null) {
            Iterable $this$forEach$iv = (Iterable)var10000;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               String key = (String)element$iv;
               int var9 = 0;
               Intrinsics.checkNotNull(key);
               if (StringsKt.toIntOrNull(key) != null) {
                  allLocations.addAll((Collection)INSTANCE.getLocations("LOCATIONS." + key));
               }
            }
         }
      }

      return allLocations;
   }

   @NotNull
   public final List<Location> getAllAfkLocations() {
      FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
      List allLocations = (List)(new ArrayList());
      allLocations.addAll((Collection)this.getLocations("LOCATIONS.AFK-LOCATION"));
      ConfigurationSection section = config.getConfigurationSection("LOCATIONS");
      if (section != null) {
         Set var10000 = section.getKeys(false);
         if (var10000 != null) {
            Iterable $this$forEach$iv = (Iterable)var10000;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               String key = (String)element$iv;
               int var9 = 0;
               Intrinsics.checkNotNull(key);
               if (StringsKt.toIntOrNull(key) != null) {
                  allLocations.addAll((Collection)INSTANCE.getLocations("LOCATIONS." + key));
               }
            }
         }
      }

      return allLocations;
   }

   public final void saveLocation(@NotNull Location location, @NotNull String path) {
      Intrinsics.checkNotNullParameter(location, "location");
      Intrinsics.checkNotNullParameter(path, "path");
      String coords = this.toLocationString(location);
      this.getPlugin().getMainConfig().getConfig().set(path, coords);
      this.getPlugin().getMainConfig().save();
   }

   public final void addLocation(@NotNull Location location, @NotNull String path) {
      Intrinsics.checkNotNullParameter(location, "location");
      Intrinsics.checkNotNullParameter(path, "path");
      String coords = this.toLocationString(location);
      FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
      List var8;
      if (config.isList(path)) {
         var8 = config.getStringList(path);
         Intrinsics.checkNotNullExpressionValue(var8, "getStringList(...)");
         var8 = CollectionsKt.toMutableList((Collection)var8);
      } else {
         String current = config.getString(path);
         if (current != null && ((CharSequence)current).length() > 0) {
            String[] var7 = new String[]{current};
            var8 = CollectionsKt.mutableListOf(var7);
         } else {
            var8 = (List)(new ArrayList());
         }
      }

      List list = var8;
      list.add(coords);
      config.set(path, list);
      this.getPlugin().getMainConfig().save();
   }

   @NotNull
   public final String toLocationString(@NotNull Location location) {
      Intrinsics.checkNotNullParameter(location, "location");
      double var10000 = location.getX();
      double var10001 = location.getY();
      double var10002 = location.getZ();
      float var10003 = location.getYaw();
      float var10004 = location.getPitch();
      World var10005 = location.getWorld();
      String var2;
      if (var10005 != null) {
         var2 = var10005.getName();
         if (var2 != null) {
            return var10000 + "," + var10001 + "," + var10002 + "," + var10003 + "," + var10004 + "," + var2;
         }
      }

      var2 = "blob_world";
      return var10000 + "," + var10001 + "," + var10002 + "," + var10003 + "," + var10004 + "," + var2;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
