package com.zuq3r.core.economy.ui.team.sub;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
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
import com.zuq3r.core.economy.ui.team.TeamEditMemberMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/sub/CancelButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "member", "Lorg/bukkit/OfflinePlayer;", "<init>", "(Lorg/bukkit/OfflinePlayer;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
@SourceDebugExtension({"SMAP\nConfirmKickMemberMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmKickMemberMenu.kt\ncom/zuq3r/core/economy/ui/team/sub/CancelButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1563#2:92\n1634#2,3:93\n*S KotlinDebug\n*F\n+ 1 ConfirmKickMemberMenu.kt\ncom/zuq3r/core/economy/ui/team/sub/CancelButton\n*L\n83#1:92\n83#1:93,3\n*E\n"})
public final class CancelButton extends Button {
   @NotNull
   private final OfflinePlayer member;

   public CancelButton(@NotNull OfflinePlayer member) {
      super();
      Intrinsics.checkNotNullParameter(member, "member");
      this.member = member;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM-KICK-MEMBER.CANCEL-BUTTON");
      Intrinsics.checkNotNull(var10000);
      ConfigurationSection section = var10000;
      String var10002 = section.getString("MATERIAL");
      Intrinsics.checkNotNull(var10002);
      ItemBuilder var14 = new ItemBuilder(Material.valueOf(var10002));
      CC var10001 = CC.INSTANCE;
      var10002 = section.getString("TITLE");
      Intrinsics.checkNotNull(var10002);
      String var10004 = this.member.getName();
      if (var10004 == null) {
         var10004 = "Unknown";
      }

      var14 = var14.name(var10001.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{player}", var10004, false, 4, (Object)null)));
      List var17 = section.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var17, "getStringList(...)");
      Iterable $this$map$iv = (Iterable)var17;
      ItemBuilder var12 = var14;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var11 = 0;
         CC var16 = CC.INSTANCE;
         Intrinsics.checkNotNull(it);
         String var10003 = this.member.getName();
         if (var10003 == null) {
            var10003 = "Unknown";
         }

         destination$iv$iv.add(var16.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{player}", var10003, false, 4, (Object)null)));
      }

      return var12.lore((List)destination$iv$iv).build();
   }

   public void clicked(@NotNull Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      (new TeamEditMemberMenu(this.member)).openMenu(player);
   }
}
