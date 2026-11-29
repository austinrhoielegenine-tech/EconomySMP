package com.zuq3r.core.economy.ui.bounty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u00070\t¢\u0006\u0002\b\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/zuq3r/core/economy/ui/bounty/ConfirmBountyButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "username", "", "price", "", "<init>", "(Ljava/lang/String;D)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "slot", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "hotbarSlot", "Economy"}
)
@SourceDebugExtension({"SMAP\nConfirmBountyMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmBountyMenu.kt\ncom/zuq3r/core/economy/ui/bounty/ConfirmBountyButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,157:1\n1563#2:158\n1634#2,3:159\n1761#2,3:164\n37#3,2:162\n*S KotlinDebug\n*F\n+ 1 ConfirmBountyMenu.kt\ncom/zuq3r/core/economy/ui/bounty/ConfirmBountyButton\n*L\n104#1:158\n104#1:159,3\n131#1:164,3\n110#1:162,2\n*E\n"})
public final class ConfirmBountyButton extends Button {
   @NotNull
   private final String username;
   private final double price;
   @NotNull
   private final ConfigurationSection config;

   public ConfirmBountyButton(@NotNull String username, double price) {
      Intrinsics.checkNotNullParameter(username, "username");
      super();
      this.username = username;
      this.price = price;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("BOUNTY-CONFIRM-MENU.CONFIRM-BUTTON");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("MATERIAL", "LIME_STAINED_GLASS_PANE");
      Intrinsics.checkNotNull(var10000);
      Material material = Material.valueOf(var10000);
      CC var17 = CC.INSTANCE;
      String var10001 = this.config.getString("NAME", "&#00FC00ᴄᴏɴꜰɪʀᴍ");
      Intrinsics.checkNotNull(var10001);
      String name = var17.translate(var10001);
      List var18 = this.config.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var18, "getStringList(...)");
      Iterable $this$map$iv = (Iterable)var18;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var13 = 0;
         CC var19 = CC.INSTANCE;
         Intrinsics.checkNotNull(it);
         destination$iv$iv.add(var19.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{amount}", PlayerUtils.INSTANCE.getNicestInteger(this.price).toString(), false, 4, (Object)null)));
      }

      List lore = (List)destination$iv$iv;
      ItemBuilder var20 = (new ItemBuilder(material)).name(name);
      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] var15 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      return var20.addLore((String[])Arrays.copyOf(var15, var15.length)).build();
   }

   public void clicked(@NotNull Player player, int slot, @NotNull ClickType clickType, int hotbarSlot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      OfflinePlayer var10000 = this.getPlugin().getCUY().getServer().getOfflinePlayerIfCached(this.username);
      if (var10000 == null) {
         ConfirmBountyButton $this$clicked_u24lambda_u240 = this;
         int $i$f$any = 0;
         player.sendMessage(CC.INSTANCE.translate("&cThat player does not exist."));
      } else {
         OfflinePlayer targetPlayer = var10000;
         ProfileManager var17 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var18 = var17.getProfile(var10001);
         if (var18 != null) {
            Profile profile = var18;
            if (profile.getMoney() < this.price) {
               player.sendMessage(CC.INSTANCE.translate("&cYou don't have enough money to confirm."));
               player.closeInventory();
            } else {
               String var19 = targetPlayer.getUniqueId().toString();
               Intrinsics.checkNotNullExpressionValue(var19, "toString(...)");
               String uuid = var19;
               Iterable $this$any$iv = (Iterable)this.getPlugin().getManagerHandler().getBountyManager().getAllBounties();
               int $i$f$any = 0;
               boolean var20;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var20 = false;
               } else {
                  Iterator var10 = $this$any$iv.iterator();

                  while(true) {
                     if (!var10.hasNext()) {
                        var20 = false;
                        break;
                     }

                     Object element$iv = var10.next();
                     Bounty it = (Bounty)element$iv;
                     int var13 = 0;
                     if (Intrinsics.areEqual(it.getUuid(), uuid)) {
                        var20 = true;
                        break;
                     }
                  }
               }

               if (var20) {
                  CC var24 = CC.INSTANCE;
                  String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("BOUNTY.INCREASED");
                  if (var10002 == null) {
                     var10002 = "&aThe bounty for " + this.username + " has been increased by $" + PlayerUtils.INSTANCE.getNicestInteger(this.price) + "!";
                  }

                  player.sendMessage(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var24.translate(var10002), "{player}", this.username, false, 4, (Object)null), "{price}", PlayerUtils.INSTANCE.getNicestInteger(this.price), false, 4, (Object)null));
               } else {
                  CC var25 = CC.INSTANCE;
                  String var29 = this.getPlugin().getMessagesConfig().getConfig().getString("BOUNTY.NEW");
                  if (var29 == null) {
                     var29 = "&aA new bounty of $" + PlayerUtils.INSTANCE.getNicestInteger(this.price) + " has been placed on " + this.username + "!";
                  }

                  player.sendMessage(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var25.translate(var29), "{player}", this.username, false, 4, (Object)null), "{price}", PlayerUtils.INSTANCE.getNicestInteger(this.price), false, 4, (Object)null));
                  if (targetPlayer.isOnline()) {
                     ProfileManager var21 = this.getPlugin().getManagerHandler().getProfileManager();
                     UUID var26 = targetPlayer.getUniqueId();
                     Intrinsics.checkNotNullExpressionValue(var26, "getUniqueId(...)");
                     Profile var22 = var21.getProfile(var26);
                     if (var22 == null) {
                        return;
                     }

                     Profile targetProfile = var22;
                     if (targetProfile.getSettings().getBountyAlerts()) {
                        Player var23 = targetPlayer.getPlayer();
                        if (var23 != null) {
                           CC var27 = CC.INSTANCE;
                           var29 = this.getPlugin().getMessagesConfig().getConfig().getString("BOUNTY.ALERT");
                           if (var29 == null) {
                              var29 = "&aYou have a new bounty from " + player.getName() + " for $" + PlayerUtils.INSTANCE.getNicestInteger(this.price);
                           }

                           String var28 = var27.translate(var29);
                           String var10003 = player.getName();
                           Intrinsics.checkNotNullExpressionValue(var10003, "getName(...)");
                           var23.sendMessage(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var28, "{who}", var10003, false, 4, (Object)null), "{price}", PlayerUtils.INSTANCE.getNicestInteger(this.price), false, 4, (Object)null));
                        }
                     }
                  }
               }

               this.getPlugin().getManagerHandler().getBountyManager().addBounty(uuid, this.price);
               profile.setMoney(profile.getMoney() - this.price);
               player.closeInventory();
            }
         }
      }
   }
}
