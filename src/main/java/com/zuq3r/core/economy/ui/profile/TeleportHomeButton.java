package com.zuq3r.core.economy.ui.profile;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.listeners.HomeRenameListener;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.LocationUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/TeleportHomeButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "homeNumber", "", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(ILcom/zuq3r/core/economy/data/profile/Profile;)V", "getHomeCoords", "", "calculateMaxHomeSlots", "player", "Lorg/bukkit/entity/Player;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "startRenameProcess", "Economy"}
)
public final class TeleportHomeButton extends Button {
   private final int homeNumber;
   @NotNull
   private final Profile profile;

   public TeleportHomeButton(int homeNumber, @NotNull Profile profile) {
      Intrinsics.checkNotNullParameter(profile, "profile");
      super();
      this.homeNumber = homeNumber;
      this.profile = profile;
   }

   private final String getHomeCoords() {
      return this.profile.getHomes().getHomeCoords(this.homeNumber);
   }

   private final int calculateMaxHomeSlots(Player player) {
      return ProfileHomeMenu.Companion.calculateMaxHomeSlots(player);
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String configPath = "HOME-MENU.TELEPORT.HOME-" + this.homeNumber;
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
         String var10004 = this.getPlugin().getMenusConfig().getConfig().getString("HOME-MENU.TELEPORT-NO-PERMISSION-MATERIAL");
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
         String var22 = this.getPlugin().getMenusConfig().getConfig().getString("HOME-MENU.TELEPORT-USED-MATERIAL");
         Intrinsics.checkNotNull(var22);
         var10000 = new Triple(finalName, var19, var22);
      } else {
         CC var16 = CC.INSTANCE;
         String var20 = this.getPlugin().getMenusConfig().getConfig().getString(configPath + ".DISPLAY-NAME.NO-USED");
         Intrinsics.checkNotNull(var20);
         String var17 = var16.translate(var20);
         var20 = this.getPlugin().getMenusConfig().getConfig().getString(configPath + ".LORE.NO-USED");
         Intrinsics.checkNotNull(var20);
         String var23 = this.getPlugin().getMenusConfig().getConfig().getString("HOME-MENU.TELEPORT-NO-USED-MATERIAL");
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
         if (((CharSequence)homeCoords).length() != 0) {
            if (clickType.isRightClick()) {
               this.startRenameProcess(player);
            } else {
               Location location = LocationUtils.INSTANCE.getLocation(homeCoords);
               if (location != null) {
                  int var7 = 0;
                  player.closeInventory();
                  TeleportManager.addTeleport$default(this.getPlugin().getManagerHandler().getTeleportManager(), player, (Location)location, "HOME", 0L, (Function0)null, 24, (Object)null);
               }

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
