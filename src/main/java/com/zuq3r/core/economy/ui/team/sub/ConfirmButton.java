package com.zuq3r.core.economy.ui.team.sub;

import java.util.ArrayList;
import java.util.Collection;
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
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/sub/ConfirmButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "member", "Lorg/bukkit/OfflinePlayer;", "<init>", "(Lorg/bukkit/OfflinePlayer;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "Economy"}
)
@SourceDebugExtension({"SMAP\nConfirmKickMemberMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmKickMemberMenu.kt\ncom/zuq3r/core/economy/ui/team/sub/ConfirmButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1563#2:92\n1634#2,3:93\n*S KotlinDebug\n*F\n+ 1 ConfirmKickMemberMenu.kt\ncom/zuq3r/core/economy/ui/team/sub/ConfirmButton\n*L\n42#1:92\n42#1:93,3\n*E\n"})
public final class ConfirmButton extends Button {
   @NotNull
   private final OfflinePlayer member;

   public ConfirmButton(@NotNull OfflinePlayer member) {
      Intrinsics.checkNotNullParameter(member, "member");
      super();
      this.member = member;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM-KICK-MEMBER.CONFIRM-BUTTON");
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
      TeamManager var10000 = this.getPlugin().getManagerHandler().getTeamManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team var4 = var10000.getTeam(var10001);
      if (var4 == null) {
         CC var14 = CC.INSTANCE;
         String var19 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.NO-TEAM");
         Intrinsics.checkNotNull(var19);
         player.sendMessage(var14.translate(var19));
      } else {
         Team team = var4;
         if (!Intrinsics.areEqual(team.getLeader(), player.getUniqueId())) {
            CC var13 = CC.INSTANCE;
            String var18 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.NOT-LEADER");
            Intrinsics.checkNotNull(var18);
            player.sendMessage(var13.translate(var18));
         } else if (Intrinsics.areEqual(team.getLeader(), this.member.getUniqueId())) {
            CC var12 = CC.INSTANCE;
            String var17 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.CANT-KICK-SELF");
            Intrinsics.checkNotNull(var17);
            player.sendMessage(var12.translate(var17));
         } else {
            if (team.getMembers().contains(this.member.getUniqueId())) {
               player.closeInventory();
               TeamManager var5 = this.getPlugin().getManagerHandler().getTeamManager();
               var10001 = this.member.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               var5.leave(var10001, team);
               CC var9 = CC.INSTANCE;
               String var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.KICK-SUCCESS");
               Intrinsics.checkNotNull(var10002);
               String var10004 = this.member.getName();
               Intrinsics.checkNotNull(var10004);
               player.sendMessage(var9.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{player}", var10004, false, 4, (Object)null)));
               if (this.member.isOnline()) {
                  OfflinePlayer var6 = this.member;
                  Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type org.bukkit.entity.Player");
                  Player var7 = (Player)var6;
                  var9 = CC.INSTANCE;
                  var10002 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.KICKED-FROM-TEAM");
                  Intrinsics.checkNotNull(var10002);
                  var7.sendMessage(var9.translate(var10002));
               }
            } else {
               CC var11 = CC.INSTANCE;
               String var16 = this.getPlugin().getMessagesConfig().getConfig().getString("TEAM.PLAYER-NOT-IN-TEAM");
               Intrinsics.checkNotNull(var16);
               String var20 = this.member.getName();
               Intrinsics.checkNotNull(var20);
               player.sendMessage(var11.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var16, "{player}", var20, false, 4, (Object)null)));
            }

         }
      }
   }
}
