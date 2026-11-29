package com.zuq3r.core.economy.ui.profile;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.listeners.HomeRenameListener;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.ui.profile.home.HomeConfirmDeleteMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.cuboid.CuboidUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/CreateHomeButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "homeNumber", "", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(ILcom/zuq3r/core/economy/data/profile/Profile;)V", "getHomeCoords", "", "getSetHomeCount", "player", "Lorg/bukkit/entity/Player;", "calculateMaxHomeSlots", "hasMaxHomes", "", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "startRenameProcess", "Economy"}
)
@SourceDebugExtension({"SMAP\nProfileHomeMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileHomeMenu.kt\ncom/zuq3r/core/economy/ui/profile/CreateHomeButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,577:1\n1788#2,4:578\n1761#2,3:582\n*S KotlinDebug\n*F\n+ 1 ProfileHomeMenu.kt\ncom/zuq3r/core/economy/ui/profile/CreateHomeButton\n*L\n84#1:578,4\n176#1:582,3\n*E\n"})
public final class CreateHomeButton extends Button {
   private final int homeNumber;
   @NotNull
   private final Profile profile;

   public CreateHomeButton(int homeNumber, @NotNull Profile profile) {
      Intrinsics.checkNotNullParameter(profile, "profile");
      super();
      this.homeNumber = homeNumber;
      this.profile = profile;
   }

   private final String getHomeCoords() {
      return this.profile.getHomes().getHomeCoords(this.homeNumber);
   }

   private final int getSetHomeCount(Player player) {
      int maxSlots = this.calculateMaxHomeSlots(player);
      Iterable $this$count$iv = (Iterable)(new IntRange(1, maxSlots));
      int $i$f$count = 0;
      int var10000;
      if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
         var10000 = 0;
      } else {
         int count$iv = 0;
         Iterator var6 = $this$count$iv.iterator();

         while(var6.hasNext()) {
            int element$iv = ((IntIterator)var6).nextInt();
            int var9 = 0;
            if (((CharSequence)this.profile.getHomes().getHomeCoords(element$iv)).length() > 0) {
               ++count$iv;
               if (count$iv < 0) {
                  CollectionsKt.throwCountOverflow();
               }
            }
         }

         var10000 = count$iv;
      }

      return var10000;
   }

   private final int calculateMaxHomeSlots(Player player) {
      return ProfileHomeMenu.Companion.calculateMaxHomeSlots(player);
   }

   private final boolean hasMaxHomes(Player player) {
      return this.getSetHomeCount(player) >= this.calculateMaxHomeSlots(player);
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String configPath = "HOME-MENU.CREATE.HOME-" + this.homeNumber;
      String homeCoords = this.getHomeCoords();
      int maxSlots = this.calculateMaxHomeSlots(player);
      Triple var10000;
      if (this.homeNumber > maxSlots) {
         CC var10002 = CC.INSTANCE;
         String var10003 = this.getPlugin().getMenusConfig().getConfig().getString(configPath + ".DISPLAY-NAME.NO-PERMISSION");
         Intrinsics.checkNotNull(var10003);
         String var15 = var10002.translate(var10003);
         var10003 = this.getPlugin().getMenusConfig().getConfig().getString(configPath + ".LORE.NO-PERMISSION");
         Intrinsics.checkNotNull(var10003);
         String var10004 = this.getPlugin().getMenusConfig().getConfig().getString("HOME-MENU.CREATE-NO-PERMISSION-MATERIAL");
         Intrinsics.checkNotNull(var10004);
         var10000 = new Triple(var15, var10003, var10004);
      } else if (((CharSequence)homeCoords).length() > 0) {
         String homeName = this.profile.getHomes().getHomeName(this.homeNumber);
         CC var13 = CC.INSTANCE;
         String var10001 = this.getPlugin().getMenusConfig().getConfig().getString(configPath + ".DISPLAY-NAME.USED");
         Intrinsics.checkNotNull(var10001);
         String baseName = var13.translate(var10001);
         String finalName = ((CharSequence)homeName).length() > 0 ? baseName + " " + homeName : baseName;
         String var19 = this.getPlugin().getMenusConfig().getConfig().getString(configPath + ".LORE.USED");
         Intrinsics.checkNotNull(var19);
         String var22 = this.getPlugin().getMenusConfig().getConfig().getString("HOME-MENU.CREATE-USED-MATERIAL");
         Intrinsics.checkNotNull(var22);
         var10000 = new Triple(finalName, var19, var22);
      } else {
         CC var16 = CC.INSTANCE;
         String var20 = this.getPlugin().getMenusConfig().getConfig().getString(configPath + ".DISPLAY-NAME.NO-USED");
         Intrinsics.checkNotNull(var20);
         String var17 = var16.translate(var20);
         var20 = this.getPlugin().getMenusConfig().getConfig().getString(configPath + ".LORE.NO-USED");
         Intrinsics.checkNotNull(var20);
         String var23 = this.getPlugin().getMenusConfig().getConfig().getString("HOME-MENU.CREATE-NO-USED-MATERIAL");
         Intrinsics.checkNotNull(var23);
         var10000 = new Triple(var17, var20, var23);
      }

      Triple var5 = var10000;
      String displayName = (String)var5.component1();
      String lore = (String)var5.component2();
      String material = (String)var5.component3();
      ItemBuilder var14 = (new ItemBuilder(Material.valueOf(material))).name(displayName);
      String[] var9 = new String[]{lore};
      return var14.lore(var9).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      String homeCoords = this.getHomeCoords();
      int maxSlots = this.calculateMaxHomeSlots(player);
      if (this.homeNumber <= maxSlots) {
         if (!this.hasMaxHomes(player) || ((CharSequence)homeCoords).length() != 0) {
            if (((CharSequence)homeCoords).length() > 0) {
               if (clickType.isRightClick()) {
                  this.startRenameProcess(player);
                  return;
               }

               ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Profile var14 = var10000.getProfile(var10001);
               if (var14 == null) {
                  return;
               }

               Profile profile = var14;
               (new HomeConfirmDeleteMenu(profile, this.homeNumber)).openMenu(player);
            } else {
               Iterable $this$any$iv = (Iterable)this.getPlugin().getManagerHandler().getCuboidManager().getAllCuboids();
               int $i$f$any = 0;
               boolean var18;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var18 = false;
               } else {
                  Iterator var8 = $this$any$iv.iterator();

                  while(true) {
                     if (!var8.hasNext()) {
                        var18 = false;
                        break;
                     }

                     Object element$iv = var8.next();
                     Cuboid cuboid = (Cuboid)element$iv;
                     int var11 = 0;
                     String var15 = cuboid.getName().toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var15, "toLowerCase(...)");
                     String name = var15;
                     boolean var17;
                     if (!com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"afk", false, 2, (Object)null) && !com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"spawn", false, 2, (Object)null) && !com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)name, (CharSequence)"rtp", false, 2, (Object)null)) {
                        var17 = false;
                     } else {
                        CuboidUtils var16 = this.getPlugin().getManagerHandler().getCuboidManager().getCuboidArea(cuboid);
                        Location var19 = player.getLocation();
                        Intrinsics.checkNotNullExpressionValue(var19, "getLocation(...)");
                        var17 = var16.contains(var19);
                     }

                     if (var17) {
                        var18 = true;
                        break;
                     }
                  }
               }

               boolean inRestricted = var18;
               if (inRestricted) {
                  player.closeInventory();
                  return;
               }

               this.getPlugin().getManagerHandler().getProfileManager().saveHome(this.profile, player.getLocation(), this.homeNumber);
               CC var20 = CC.INSTANCE;
               String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("HOME.SET");
               Intrinsics.checkNotNull(var10002);
               player.sendMessage(var20.translate(var10002));
               var20 = CC.INSTANCE;
               var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("HOME.SET");
               Intrinsics.checkNotNull(var10002);
               player.sendActionBar(var20.translate(var10002));
               (new ProfileHomeMenu(this.profile)).openMenu(player);
            }

         }
      }
   }

   private final void startRenameProcess(Player player) {
      player.closeInventory();
      ((Map)HomeRenameListener.Companion.getRenamingPlayers()).put(player.getUniqueId(), this.homeNumber);
      String var10000 = this.getPlugin().getMessagesConfig().getConfig().getString("HOME.RENAME-PROMPT");
      if (var10000 == null) {
         var10000 = "&7Type the new home name in chat";
      }

      String prompt = var10000;
      player.sendMessage(CC.INSTANCE.translate(prompt));
      player.sendActionBar(CC.INSTANCE.translate(prompt));
   }
}
