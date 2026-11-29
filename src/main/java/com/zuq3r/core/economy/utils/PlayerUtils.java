package com.zuq3r.core.economy.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002J\"\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J-\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0019J\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u0013J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0019H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006)"},
   d2 = {"Lcom/zuq3r/core/economy/utils/PlayerUtils;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "giveChainmailKit", "", "player", "Lorg/bukkit/entity/Player;", "getChainmailRespawnItems", "", "Lorg/bukkit/inventory/ItemStack;", "defaultChainmailRespawnItems", "parseAmount", "", "value", "getConfigValue", "map", "", "key", "", "createItem", "material", "Lorg/bukkit/Material;", "name", "amount", "(Lorg/bukkit/Material;Ljava/lang/String;Ljava/lang/Integer;)Lorg/bukkit/inventory/ItemStack;", "sendActionBar", "msg", "getPlaytime", "time", "getNicestInteger", "money", "", "formatCompact", "suffix", "Economy"}
)
@SourceDebugExtension({"SMAP\nPlayerUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerUtils.kt\ncom/zuq3r/core/economy/utils/PlayerUtils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n37#2,2:147\n1617#3,9:149\n1869#3:158\n1870#3:160\n1626#3:161\n1#4:159\n1#4:162\n*S KotlinDebug\n*F\n+ 1 PlayerUtils.kt\ncom/zuq3r/core/economy/utils/PlayerUtils\n*L\n17#1:147,2\n26#1:149,9\n26#1:158\n26#1:160\n26#1:161\n26#1:159\n*E\n"})
public final class PlayerUtils {
   @NotNull
   public static final PlayerUtils INSTANCE = new PlayerUtils();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(PlayerUtils::plugin_delegate$lambda$0);

   private PlayerUtils() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void giveChainmailKit(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List items = this.getChainmailRespawnItems();
      PlayerInventory var10000 = player.getInventory();
      Collection $this$toTypedArray$iv = (Collection)items;
      int $i$f$toTypedArray = 0;
      ItemStack[] var3 = (ItemStack[])$this$toTypedArray$iv.toArray(new ItemStack[0]);
      var10000.addItem((ItemStack[])Arrays.copyOf(var3, var3.length));
   }

   private final List<ItemStack> getChainmailRespawnItems() {
      List var10000 = this.getPlugin().getMainConfig().getConfig().getMapList("SETTINGS.CHAINMAIL-RESPAWN-ITEMS");
      Intrinsics.checkNotNullExpressionValue(var10000, "getMapList(...)");
      List configItems = var10000;
      if (configItems.isEmpty()) {
         return this.defaultChainmailRespawnItems();
      } else {
         Iterable $this$mapNotNull$iv = (Iterable)configItems;
         int $i$f$mapNotNull = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$mapNotNullTo = 0;
         int $i$f$forEach = 0;

         for(Object element$iv$iv$iv : $this$mapNotNull$iv) {
            int var13 = 0;
            Map entry = (Map)element$iv$iv$iv;
            int var15 = 0;
            ItemStack var25;
            if (entry == null) {
               var25 = null;
            } else {
               label41: {
                  Object var26 = INSTANCE.getConfigValue(entry, "MATERIAL");
                  if (var26 != null) {
                     String var27 = var26.toString();
                     if (var27 != null) {
                        String materialName = var27;
                        Material var28 = Material.matchMaterial(materialName);
                        if (var28 == null) {
                           var25 = null;
                        } else {
                           Material material = var28;
                           int amount = INSTANCE.parseAmount(INSTANCE.getConfigValue(entry, "AMOUNT"));
                           Object var29 = INSTANCE.getConfigValue(entry, "NAME");
                           String name = var29 != null ? var29.toString() : null;
                           var25 = INSTANCE.createItem(material, name, amount);
                        }
                        break label41;
                     }
                  }

                  var25 = null;
               }
            }

            if (var25 != null) {
               Object it$iv$iv = var25;
               int var22 = 0;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         List items = (List)destination$iv$iv;
         Collection $this$forEach$iv$iv$iv = (Collection)items;
         Object var30;
         if ($this$forEach$iv$iv$iv.isEmpty()) {
            $i$f$mapNotNull = 0;
            var30 = INSTANCE.defaultChainmailRespawnItems();
         } else {
            var30 = $this$forEach$iv$iv$iv;
         }

         return (List)var30;
      }
   }

   private final List<ItemStack> defaultChainmailRespawnItems() {
      ItemStack[] var1 = new ItemStack[]{createItem$default(this, Material.STONE_SWORD, (String)null, 1, 2, (Object)null), this.createItem(Material.CHAINMAIL_HELMET, "&eChainmail Helmet", 1), this.createItem(Material.CHAINMAIL_CHESTPLATE, "&eChainmail Chestplate", 1), this.createItem(Material.CHAINMAIL_LEGGINGS, "&eChainmail Leggings", 1), this.createItem(Material.CHAINMAIL_BOOTS, "&eChainmail Boots", 1), createItem$default(this, Material.COOKED_BEEF, (String)null, 16, 2, (Object)null)};
      return CollectionsKt.listOf(var1);
   }

   private final int parseAmount(Object value) {
      int var10000;
      if (value instanceof Number) {
         var10000 = ((Number)value).intValue();
      } else if (value instanceof String) {
         Integer var3 = StringsKt.toIntOrNull((String)value);
         var10000 = var3 != null ? var3 : 1;
      } else {
         var10000 = 1;
      }

      return var10000;
   }

   private final Object getConfigValue(Map<?, ?> map, String key) {
      Object var10000 = map.get(key);
      if (var10000 == null) {
         String var10001 = key.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
         var10000 = map.get(var10001);
         if (var10000 == null) {
            var10001 = key.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10001, "toUpperCase(...)");
            var10000 = map.get(var10001);
         }
      }

      return var10000;
   }

   private final ItemStack createItem(Material material, String name, Integer amount) {
      ItemBuilder var4 = new ItemBuilder(material);
      int var6 = 0;
      if (name != null) {
         var4.name(name);
      }

      if (amount != null) {
         var4.amount(amount);
      }

      return var4.build();
   }

   // $FF: synthetic method
   static ItemStack createItem$default(PlayerUtils var0, Material var1, String var2, Integer var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 1;
      }

      return var0.createItem(var1, var2, var3);
   }

   public final void sendActionBar(@NotNull Player player, @NotNull String msg) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(msg, "msg");
      ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var4 = var10000.getProfile(var10001);
      if (var4 != null) {
         Profile profile = var4;
         if (profile.getSettings().getHotbarMessages()) {
            player.sendActionBar(CC.INSTANCE.translate(Utilities.INSTANCE.processPlaceholders(player, msg)));
         }

      }
   }

   @NotNull
   public final String getPlaytime(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      long seconds = (long)player.getStatistic(Statistic.PLAY_ONE_MINUTE) / 20L;
      long days = seconds / (long)86400;
      long months = days / (long)30;
      long remainingDays = days % (long)30;
      long hours = seconds % (long)86400 / (long)3600;
      long minutes = seconds % (long)3600 / (long)60;
      long secs = seconds % (long)60;
      return months > 0L ? months + "mo " + remainingDays + "d" : (days > 0L ? days + "d " + hours + "h" : (hours > 0L ? hours + "h " + minutes + "m" : (minutes > 0L ? minutes + "m " + secs + "s" : secs + "s")));
   }

   @NotNull
   public final String getPlaytime(int time) {
      if (time <= 0) {
         return "0s";
      } else {
         long seconds = (long)time / 20L;
         long days = seconds / (long)86400;
         long months = days / (long)30;
         long remainingDays = days % (long)30;
         long hours = seconds % (long)86400 / (long)3600;
         long minutes = seconds % (long)3600 / (long)60;
         long secs = seconds % (long)60;
         return months > 0L ? months + "mo " + remainingDays + "d" : (days > 0L ? days + "d " + hours + "h" : (hours > 0L ? hours + "h " + minutes + "m" : (minutes > 0L ? minutes + "m " + secs + "s" : secs + "s")));
      }
   }

   @NotNull
   public final String getNicestInteger(double money) {
      String var10000;
      if (money >= 1.0E15) {
         var10000 = this.formatCompact(money / (double)1000000000000000L, "Q");
      } else if (money >= 1.0E12) {
         var10000 = this.formatCompact(money / (double)1000000000000L, "T");
      } else if (money >= (double)1.0E9F) {
         var10000 = this.formatCompact(money / (double)1000000000, "B");
      } else if (money >= (double)1000000.0F) {
         var10000 = this.formatCompact(money / (double)1000000, "M");
      } else if (money >= (double)1000.0F) {
         var10000 = this.formatCompact(money / (double)1000, "K");
      } else if (money % (double)1 == (double)0.0F) {
         String var3 = "%.0f";
         Object[] var4 = new Object[]{money};
         var10000 = String.format(var3, Arrays.copyOf(var4, var4.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      } else {
         String var5 = "%.2f";
         Object[] var6 = new Object[]{money};
         var10000 = String.format(var5, Arrays.copyOf(var6, var6.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      }

      return var10000;
   }

   private final String formatCompact(double value, String suffix) {
      String var10000;
      if (value % (double)1 == (double)0.0F) {
         String var4 = "%.0f%s";
         Object[] var5 = new Object[]{value, suffix};
         var10000 = String.format(var4, Arrays.copyOf(var5, var5.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      } else if (value * (double)10 % (double)1 == (double)0.0F) {
         String var6 = "%.1f%s";
         Object[] var8 = new Object[]{value, suffix};
         var10000 = String.format(var6, Arrays.copyOf(var8, var8.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      } else {
         String var7 = "%.2f%s";
         Object[] var9 = new Object[]{value, suffix};
         var10000 = String.format(var7, Arrays.copyOf(var9, var9.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      }

      return var10000;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
