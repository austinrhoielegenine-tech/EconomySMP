package com.zuq3r.core.economy.ui.sell;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bson.Document;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.pagination.PaginatedMenu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001aB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u00070\r¢\u0006\u0002\b\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lcom/zuq3r/core/economy/ui/sell/SellHistoryMenu;", "Lcom/zuq3r/core/economy/utils/menu/pagination/PaginatedMenu;", "targetProfile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "<init>", "(Lcom/zuq3r/core/economy/data/profile/Profile;)V", "sortState", "Lcom/zuq3r/core/economy/ui/sell/SellHistoryMenu$SortState;", "getSortState", "()Lcom/zuq3r/core/economy/ui/sell/SellHistoryMenu$SortState;", "setSortState", "(Lcom/zuq3r/core/economy/ui/sell/SellHistoryMenu$SortState;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getPrePaginatedTitle", "", "player", "Lorg/bukkit/entity/Player;", "getSize", "", "getMaxItemsPerPage", "getAllPagesButtons", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getGlobalButtons", "SortState", "Economy"}
)
@SourceDebugExtension({"SMAP\nSellHistoryMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SellHistoryMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellHistoryMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1068#2:116\n1056#2:117\n1869#2,2:118\n*S KotlinDebug\n*F\n+ 1 SellHistoryMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellHistoryMenu\n*L\n40#1:116\n41#1:117\n46#1:118,2\n*E\n"})
public final class SellHistoryMenu extends PaginatedMenu {
   @Nullable
   private final Profile targetProfile;
   @NotNull
   private SortState sortState;
   @NotNull
   private final ConfigurationSection config;

   public SellHistoryMenu(@Nullable Profile targetProfile) {
      this.targetProfile = targetProfile;
      this.sortState = SellHistoryMenu.SortState.BY_AMOUNT;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("SELL-HISTORY-MENU");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   // $FF: synthetic method
   public SellHistoryMenu(Profile var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   @NotNull
   public final SortState getSortState() {
      return this.sortState;
   }

   public final void setSortState(@NotNull SortState setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.sortState = setValue;
   }

   @NotNull
   public String getPrePaginatedTitle(@NotNull Player player) {
      String title;
      String var5;
      label11: {
         Intrinsics.checkNotNullParameter(player, "player");
         var5 = this.config.getString("TITLE", "&8ѕᴇʟʟ ʜɪѕᴛᴏʀʏ");
         Intrinsics.checkNotNull(var5);
         title = var5;
         Profile var4 = this.targetProfile;
         if (var4 != null) {
            var5 = var4.getUsername();
            if (var5 != null) {
               break label11;
            }
         }

         var5 = player.getName();
         Intrinsics.checkNotNullExpressionValue(var5, "getName(...)");
      }

      String name = var5;
      return CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(title, "{player}", name, false, 4, (Object)null));
   }

   public int getSize() {
      return this.config.getInt("SIZE", 54);
   }

   public int getMaxItemsPerPage(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return this.config.getInt("MAX-ITEMS-PER-PAGE", 45);
   }

   @NotNull
   public Map<Integer, Button> getAllPagesButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      Profile var10000 = this.targetProfile;
      if (var10000 == null) {
         ProfileManager var22 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         var10000 = var22.getProfile(var10001);
         if (var10000 == null) {
            return buttons;
         }
      }

      Profile profile = var10000;
      Map soldItems = profile.getSellHistory().getSoldItems();
      List var23;
      switch (SellHistoryMenu.WhenMappings.$EnumSwitchMapping$0[this.sortState.ordinal()]) {
         case 1:
            Iterable $this$sortedByDescending$iv = (Iterable)soldItems.entrySet();
            int $i$f$sortedByDescending = 0;
            var23 = CollectionsKt.sortedWith($this$sortedByDescending$iv, new SellHistoryMenu$getAllPagesButtons$$inlined$sortedByDescending$1());
            break;
         case 2:
            Iterable $this$sortedBy$iv = (Iterable)soldItems.entrySet();
            int $i$f$sortedBy = 0;
            var23 = CollectionsKt.sortedWith($this$sortedBy$iv, new SellHistoryMenu$getAllPagesButtons$$inlined$sortedBy$1());
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      List sortedItems = var23;
      ConfigurationSection var24 = this.config.getConfigurationSection("BUTTONS.MATERIAL-ITEM");
      Intrinsics.checkNotNull(var24);
      ConfigurationSection materialItemConfig = var24;
      Iterable $this$forEach$iv = (Iterable)sortedItems;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Map.Entry var11 = (Map.Entry)element$iv;
         int var12 = 0;
         String materialName = (String)var11.getKey();
         Document data = (Document)var11.getValue();
         Material var25 = Material.matchMaterial(materialName);
         if (var25 != null) {
            Material material = var25;
            Integer amount = data.getInteger("amount");
            Double price = data.getDouble("price");
            Integer var26 = buttons.size();
            Intrinsics.checkNotNull(amount);
            int var10005 = amount;
            Intrinsics.checkNotNull(price);
            buttons.put(var26, new MaterialButton(material, var10005, price, materialItemConfig));
         }
      }

      return buttons;
   }

   @NotNull
   public Map<Integer, Button> getGlobalButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.config.getConfigurationSection("BUTTONS.SORT");
      Intrinsics.checkNotNull(var10000);
      ConfigurationSection sortConfig = var10000;
      int slot = sortConfig.getInt("SLOT", 49);
      return MapsKt.mapOf(TuplesKt.to(slot, new SortButton(this, sortConfig)));
   }

   public SellHistoryMenu() {
      this((Profile)null, 1, (DefaultConstructorMarker)null);
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"},
      d2 = {"Lcom/zuq3r/core/economy/ui/sell/SellHistoryMenu$SortState;", "", "<init>", "(Ljava/lang/String;I)V", "BY_AMOUNT", "BY_NAME", "Economy"}
   )
   public static enum SortState {
      BY_AMOUNT,
      BY_NAME;

      // $FF: synthetic field
      private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

      @NotNull
      public static EnumEntries<SortState> getEntries() {
         return $ENTRIES;
      }

      // $FF: synthetic method
      private static final SortState[] $values() {
         SortState[] var0 = new SortState[]{BY_AMOUNT, BY_NAME};
         return var0;
      }
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[SellHistoryMenu.SortState.values().length];

         try {
            var0[SellHistoryMenu.SortState.BY_AMOUNT.ordinal()] = 1;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[SellHistoryMenu.SortState.BY_NAME.ordinal()] = 2;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
