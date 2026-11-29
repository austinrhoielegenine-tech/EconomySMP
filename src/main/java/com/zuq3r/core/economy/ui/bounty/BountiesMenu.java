package com.zuq3r.core.economy.ui.bounty;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.pagination.PaginatedMenu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016R\u0013\u0010\u0004\u001a\u00070\u0005¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/ui/bounty/BountiesMenu;", "Lcom/zuq3r/core/economy/utils/menu/pagination/PaginatedMenu;", "<init>", "()V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getPrePaginatedTitle", "", "player", "Lorg/bukkit/entity/Player;", "getAllPagesButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getGlobalButtons", "getMaxItemsPerPage", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nBountiesMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BountiesMenu.kt\ncom/zuq3r/core/economy/ui/bounty/BountiesMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1068#2:114\n1869#2,2:115\n*S KotlinDebug\n*F\n+ 1 BountiesMenu.kt\ncom/zuq3r/core/economy/ui/bounty/BountiesMenu\n*L\n31#1:114\n32#1:115,2\n*E\n"})
public final class BountiesMenu extends PaginatedMenu {
   @NotNull
   private final ConfigurationSection config;

   public BountiesMenu() {
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("BOUNTIES-MENU");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public String getPrePaginatedTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("TITLE");
      Intrinsics.checkNotNull(var10000);
      return var10000;
   }

   @NotNull
   public Map<Integer, Button> getAllPagesButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      HashMap buttons = new HashMap();
      int index = 0;
      Iterable $this$sortedByDescending$iv = (Iterable)this.getPlugin().getManagerHandler().getBountyManager().getAllBounties();
      int $i$f$sortedByDescending = 0;
      $this$sortedByDescending$iv = (Iterable)CollectionsKt.sortedWith($this$sortedByDescending$iv, new BountiesMenu$getAllPagesButtons$$inlined$sortedByDescending$1());
      $i$f$sortedByDescending = 0;

      for(Object element$iv : $this$sortedByDescending$iv) {
         Bounty bounty = (Bounty)element$iv;
         int var9 = 0;
         Map var10 = (Map)buttons;
         int var11 = index++;
         Integer var15 = var11;
         BountyPlayerButton var12 = new BountyPlayerButton(bounty);
         var10.put(var15, var12);
      }

      return (Map)buttons;
   }

   @NotNull
   public Map<Integer, Button> getGlobalButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      int slot = this.config.getInt("REFRESH-BUTTON.SLOT");
      return MapsKt.mapOf(TuplesKt.to(slot, new BountiesButton()));
   }

   public int getMaxItemsPerPage(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.config.getInt("MAX-ITEMS-PER-PAGE");
   }

   public int getSize() {
      return this.config.getInt("SIZE");
   }
}
