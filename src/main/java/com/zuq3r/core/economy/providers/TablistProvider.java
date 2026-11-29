package com.zuq3r.core.economy.providers;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.utils.Utilities;
import com.zuq3r.core.economy.utils.luckperms.LuckPermsUtils;
import com.zuq3r.core.xyz.refinedev.api.tablist.adapter.TabAdapter;
import com.zuq3r.core.xyz.refinedev.api.tablist.setup.TabEntry;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/providers/TablistProvider;", "Lcom/zuq3r/core/xyz/refinedev/api/tablist/adapter/TabAdapter;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "getHeader", "", "player", "Lorg/bukkit/entity/Player;", "getFooter", "getLines", "", "Lcom/zuq3r/core/xyz/refinedev/api/tablist/setup/TabEntry;", "Economy"}
)
@SourceDebugExtension({"SMAP\nTablistProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TablistProvider.kt\ncom/zuq3r/core/economy/providers/TablistProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1068#2:86\n*S KotlinDebug\n*F\n+ 1 TablistProvider.kt\ncom/zuq3r/core/economy/providers/TablistProvider\n*L\n41#1:86\n*E\n"})
public final class TablistProvider implements TabAdapter {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(TablistProvider::plugin_delegate$lambda$0);
   @NotNull
   private final FileConfiguration config = this.getPlugin().getMainConfig().getConfig();

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @NotNull
   public String getHeader(@NotNull Player player) {
      String var10000;
      label12: {
         Intrinsics.checkNotNullParameter(player, "player");
         String var3 = this.config.getString("TABLIST.HEADER");
         if (var3 != null) {
            String var4 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var3, "%online%", String.valueOf(this.getPlugin().getCUY().getServer().getOnlinePlayers().size()), false, 4, (Object)null);
            if (var4 != null) {
               var10000 = var4;
               break label12;
            }
         }

         var10000 = "";
      }

      String header = var10000;
      return Utilities.INSTANCE.processPlaceholders(player, header);
   }

   @NotNull
   public String getFooter(@NotNull Player player) {
      String var10000;
      label12: {
         Intrinsics.checkNotNullParameter(player, "player");
         String var3 = this.config.getString("TABLIST.FOOTER");
         if (var3 != null) {
            String var4 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var3, "%online%", String.valueOf(this.getPlugin().getCUY().getServer().getOnlinePlayers().size()), false, 4, (Object)null);
            if (var4 != null) {
               var10000 = var4;
               break label12;
            }
         }

         var10000 = "";
      }

      String footer = var10000;
      return Utilities.INSTANCE.processPlaceholders(player, footer);
   }

   @NotNull
   public List<TabEntry> getLines(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List entries = (List)(new ArrayList());
      boolean luckPriority = this.config.getBoolean("TABLIST.LUCKPERMS-PRIORITY");
      boolean showTeamName = this.config.getBoolean("TABLIST.SHOW-TEAM-NAME");
      List var23;
      if (Utilities.INSTANCE.isLuckPerms() && luckPriority) {
         Collection var24 = this.getPlugin().getCUY().getServer().getOnlinePlayers();
         Intrinsics.checkNotNullExpressionValue(var24, "getOnlinePlayers(...)");
         Iterable $this$sortedByDescending$iv = (Iterable)var24;
         int $i$f$sortedByDescending = 0;
         var23 = CollectionsKt.sortedWith($this$sortedByDescending$iv, new TablistProvider$getLines$$inlined$sortedByDescending$1());
      } else {
         Collection var10000 = this.getPlugin().getCUY().getServer().getOnlinePlayers();
         Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
         var23 = CollectionsKt.toList((Iterable)var10000);
      }

      List players = var23;
      int columns = 4;
      int maxRows = Math.max(1, (int)Math.ceil((double)players.size() / (double)columns));
      int i = 0;

      for(int var9 = Math.min(players.size(), 80); i < var9; ++i) {
         int x = i / maxRows;
         int y = i % maxRows;
         Player tabPlayer = (Player)players.get(i);
         TeamManager var25 = this.getPlugin().getManagerHandler().getTeamManager();
         UUID var10001 = tabPlayer.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Team team = var25.getTeam(var10001);
         String var26 = this.config.getString("TABLIST.PLAYER-ENTRY-FORMAT");
         if (var26 != null) {
            String it = var26;
            int var18 = 0;
            if (Utilities.INSTANCE.isLuckPerms()) {
               LuckPermsUtils var27 = LuckPermsUtils.INSTANCE;
               Intrinsics.checkNotNull(tabPlayer);
               var26 = var27.getPrefix(tabPlayer);
            } else {
               var26 = "";
            }

            String prefix = var26;
            var26 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "%luckperms_prefix%", prefix, false, 4, (Object)null);
            String var10002 = tabPlayer.getName();
            Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
            var26 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var26, "%player_name%", var10002, false, 4, (Object)null);
         } else {
            var26 = null;
         }

         String format = var26;
         if (format != null) {
            Utilities var31 = Utilities.INSTANCE;
            Intrinsics.checkNotNull(tabPlayer);
            var26 = var31.processPlaceholders(tabPlayer, format);
         } else {
            StringBuilder $this$getLines_u24lambda_u242 = new StringBuilder();
            int var22 = 0;
            String var34;
            if (Utilities.INSTANCE.isLuckPerms()) {
               LuckPermsUtils var33 = LuckPermsUtils.INSTANCE;
               Intrinsics.checkNotNull(tabPlayer);
               var34 = var33.getPrefixWithName(tabPlayer);
            } else {
               var34 = tabPlayer.getDisplayName();
               Intrinsics.checkNotNullExpressionValue(var34, "getDisplayName(...)");
            }

            $this$getLines_u24lambda_u242.append(var34);
            if (showTeamName && (team != null ? team.getName() : null) != null) {
               $this$getLines_u24lambda_u242.append(" &7[" + team.getName() + "]");
            }

            var26 = $this$getLines_u24lambda_u242.toString();
         }

         String displayName = var26;
         entries.add(new TabEntry(x, y, Utilities.INSTANCE.processPlaceholders(player, displayName), this.getPlugin().getSkinAPI().getByPlayer(tabPlayer)));
      }

      return entries;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
