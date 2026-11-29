package com.zuq3r.core.economy.commands.player;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import revxrsal.commands.annotation.Command;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.commands.suggestions.annotations.AvailableHomes;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.profile.ProfileHomeMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u001a\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u001a\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/HomeCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onHome", "", "player", "Lorg/bukkit/entity/Player;", "onHomeTeleport", "home", "", "onSetHome", "onDelHome", "getMaxAllowedHomes", "", "findAvailableHomeSlot", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "maxHomes", "Economy"}
)
@SourceDebugExtension({"SMAP\nHomeCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeCommand.kt\ncom/zuq3r/core/economy/commands/player/HomeCommand\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n1#2:176\n1761#3,3:177\n*S KotlinDebug\n*F\n+ 1 HomeCommand.kt\ncom/zuq3r/core/economy/commands/player/HomeCommand\n*L\n79#1:177,3\n*E\n"})
public final class HomeCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(HomeCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"home", "homes"})
   public final void onHome(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var3 = var10000.getProfile(var10001);
         if (var3 != null) {
            Profile profile = var3;
            (new ProfileHomeMenu(profile)).openMenu(player);
         }
      }
   }

   @Command({"home", "homes"})
   public final void onHomeTeleport(@NotNull Player player, @AvailableHomes @NotNull String home) {
      Object var16 = null;
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(home, "home");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var15 = var10000.getProfile(var10001);
         if (var15 != null) {
            Profile profile = var15;
            Iterable it = (Iterable)(new IntRange(1, 10));
            Iterator var8 = it.iterator();

            while(true) {
               if (!var8.hasNext()) {
                var16 = null;
                  break;
               }

               Object var9 = var8.next();
               int id = ((Number)var9).intValue();
               int var11 = 0;
               String name = profile.getHomes().getHomeName(id);
               if (Intrinsics.areEqual(String.valueOf(id), home) || ((CharSequence)name).length() > 0 && StringsKt.equals(name, home, true)) {
                var16 = var9;
                  break;
               }
            }

            int homeSlot = (Integer)var16 != null ? (Integer)var16 : -1;
            if (homeSlot == -1) {
               player.sendMessage(CC.INSTANCE.translate("&cHome not found."));
            } else {
               int maxSlots = ProfileHomeMenu.Companion.calculateMaxHomeSlots(player);
               if (homeSlot > maxSlots) {
                  CC var17 = CC.INSTANCE;
                  String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("HOME.NO-PERMISSION");
                  if (var10002 == null) {
                     var10002 = "&cYou do not have permission to access this home slot.";
                  }

                  player.sendMessage(var17.translate(var10002));
               } else {
                  String homeCoords = profile.getHomes().getHomeCoords(homeSlot);
                  if (((CharSequence)homeCoords).length() == 0) {
                     player.sendMessage(CC.INSTANCE.translate("&cHome not found."));
                  } else {
                     Location location = LocationUtils.INSTANCE.getLocation(homeCoords);
                     if (location != null) {
                        int var14 = 0;
                        TeleportManager.addTeleport$default(this.getPlugin().getManagerHandler().getTeleportManager(), player, (Location)location, "HOME", 0L, (Function0)null, 24, (Object)null);
                     } else {
                        player.sendMessage(CC.INSTANCE.translate("&cInvalid home location."));
                     }

                  }
               }
            }
         }
      }
   }

   @Command({"sethome"})
   public final void onSetHome(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var13 = var10000.getProfile(var10001);
         if (var13 != null) {
            Profile profile = var13;
            int maxHomes = this.getMaxAllowedHomes(player);
            int availableSlot = this.findAvailableHomeSlot(profile, maxHomes);
            if (availableSlot == -1) {
               player.sendMessage(CC.INSTANCE.translate("&cYou reached home limits."));
            } else {
               Iterable $this$any$iv = (Iterable)this.getPlugin().getManagerHandler().getCuboidManager().getAllCuboids();
               int $i$f$any = 0;
               boolean var17;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var17 = false;
               } else {
                  Iterator var8 = $this$any$iv.iterator();

                  while(true) {
                     if (!var8.hasNext()) {
                        var17 = false;
                        break;
                     }

                     Object element$iv = var8.next();
                     Cuboid cuboid = (Cuboid)element$iv;
                     int var11 = 0;
                     String var14 = cuboid.getName().toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var14, "toLowerCase(...)");
                     String name = var14;
                     boolean var16;
                     if (!com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"afk", false, 2, (Object)null) && !com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"spawn", false, 2, (Object)null) && !com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"rtp", false, 2, (Object)null)) {
                        var16 = false;
                     } else {
                        CuboidUtils var15 = this.getPlugin().getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
                        Location var18 = player.getLocation();
                        Intrinsics.checkNotNullExpressionValue(var18, "getLocation(...)");
                        var16 = var15.contains(var18);
                     }

                     if (var16) {
                        var17 = true;
                        break;
                     }
                  }
               }

               boolean inRestricted = var17;
               if (!inRestricted) {
                  this.getPlugin().getManagerHandler().getProfileManager().saveHome(profile, player.getLocation(), availableSlot);
                  CC var19 = CC.INSTANCE;
                  String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("HOME.SET");
                  if (var10002 == null) {
                     var10002 = "&7Home set.";
                  }

                  player.sendMessage(var19.translate(var10002));
               }
            }
         }
      }
   }

   @Command({"delhome"})
   public final void onDelHome(@NotNull Player player, @AvailableHomes @NotNull String home) {
      Object var13 = null;
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(home, "home");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var12 = var10000.getProfile(var10001);
         if (var12 != null) {
            Profile profile = var12;
            Iterable var6 = (Iterable)(new IntRange(1, 10));
            Iterator var7 = var6.iterator();

            while(true) {
               if (!var7.hasNext()) {
                var13 = null;
                  break;
               }

               Object var8 = var7.next();
               int id = ((Number)var8).intValue();
               int var10 = 0;
               String name = profile.getHomes().getHomeName(id);
               if (Intrinsics.areEqual(String.valueOf(id), home) || ((CharSequence)name).length() > 0 && StringsKt.equals(name, home, true)) {
                var13 = var8;
                  break;
               }
            }

            int homeSlot = (Integer)var13 != null ? (Integer)var13 : -1;
            if (homeSlot == -1) {
               player.sendMessage(CC.INSTANCE.translate("&cHome not found."));
            } else {
               String homeCoords = profile.getHomes().getHomeCoords(homeSlot);
               if (((CharSequence)homeCoords).length() == 0) {
                  player.sendMessage(CC.INSTANCE.translate("&cHome does not exist."));
               } else {
                  switch (homeSlot) {
                     case 1 -> profile.getHomes().setHome1("");
                     case 2 -> profile.getHomes().setHome2("");
                     case 3 -> profile.getHomes().setHome3("");
                     case 4 -> profile.getHomes().setHome4("");
                     case 5 -> profile.getHomes().setHome5("");
                     case 6 -> profile.getHomes().setHome6("");
                     case 7 -> profile.getHomes().setHome7("");
                     case 8 -> profile.getHomes().setHome8("");
                     case 9 -> profile.getHomes().setHome9("");
                     case 10 -> profile.getHomes().setHome10("");
                  }

                  CC var14 = CC.INSTANCE;
                  String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("HOME.DELETED");
                  if (var10002 == null) {
                     var10002 = "&7Home deleted";
                  }

                  player.sendMessage(var14.translate(var10002));
               }
            }
         }
      }
   }

   private final int getMaxAllowedHomes(Player player) {
      return ProfileHomeMenu.Companion.calculateMaxHomeSlots(player);
   }

   private final int findAvailableHomeSlot(Profile profile, int maxHomes) {
      int slot = 1;
      int var4 = Math.min(maxHomes, 10);
      if (slot <= var4) {
         while(true) {
            label42: {
               String var10000 = "";
               switch (slot) {
                  case 1 -> var10000 = profile.getHomes().getHome1();
                  case 2 -> var10000 = profile.getHomes().getHome2();
                  case 3 -> var10000 = profile.getHomes().getHome3();
                  case 4 -> var10000 = profile.getHomes().getHome4();
                  case 5 -> var10000 = profile.getHomes().getHome5();
                  case 6 -> var10000 = profile.getHomes().getHome6();
                  case 7 -> var10000 = profile.getHomes().getHome7();
                  case 8 -> var10000 = profile.getHomes().getHome8();
                  case 9 -> var10000 = profile.getHomes().getHome9();
                  case 10 -> var10000 = profile.getHomes().getHome10();
                  default -> { }
               }

               String homeValue = var10000;
               if (((CharSequence)homeValue).length() == 0) {
                  return slot;
               }
            }

            if (slot == var4) {
               break;
            }

            ++slot;
         }
      }

      return -1;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
