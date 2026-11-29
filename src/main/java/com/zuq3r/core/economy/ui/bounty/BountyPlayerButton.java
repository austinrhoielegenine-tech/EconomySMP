package com.zuq3r.core.economy.ui.bounty;

import java.util.ArrayList;
import java.util.Arrays;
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
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.bounty.Bounty;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.SkullUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00070\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lcom/zuq3r/core/economy/ui/bounty/BountyPlayerButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "bounty", "Lcom/zuq3r/core/economy/data/bounty/Bounty;", "<init>", "(Lcom/zuq3r/core/economy/data/bounty/Bounty;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
@SourceDebugExtension({"SMAP\nBountiesMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BountiesMenu.kt\ncom/zuq3r/core/economy/ui/bounty/BountyPlayerButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,113:1\n1563#2:114\n1634#2,3:115\n37#3,2:118\n*S KotlinDebug\n*F\n+ 1 BountiesMenu.kt\ncom/zuq3r/core/economy/ui/bounty/BountyPlayerButton\n*L\n71#1:114\n71#1:115,3\n80#1:118,2\n*E\n"})
public final class BountyPlayerButton extends Button {
   @NotNull
   private final Bounty bounty;
   @NotNull
   private final ConfigurationSection config;

   public BountyPlayerButton(@NotNull Bounty bounty) {
      super();
      Intrinsics.checkNotNullParameter(bounty, "bounty");
      this.bounty = bounty;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("BOUNTIES-MENU.BOUNTY-BUTTON");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Object length = null;
      Intrinsics.checkNotNullParameter(player, "player");
      UUID uuid = UUID.fromString(this.bounty.getUuid());
      OfflinePlayer var10000 = this.getPlugin().getCUY().getServer().getOfflinePlayer(uuid);
      Intrinsics.checkNotNullExpressionValue(var10000, "getOfflinePlayer(...)");
      OfflinePlayer bountyPlayer = var10000;
      String var22 = bountyPlayer.getName();
      if (var22 == null) {
         var22 = "Loading...";
      }

      String bountyName = var22;
      var22 = this.config.getString("NAME");
      Intrinsics.checkNotNull(var22);
      String name = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var22, "{player}", bountyName, false, 4, (Object)null);
      List var24 = this.config.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var24, "getStringList(...)");
      Iterable $this$map$iv = (Iterable)var24;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var15 = 0;
         Intrinsics.checkNotNull(it);
         destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{player}", bountyName, false, 4, (Object)null), "{price}", PlayerUtils.INSTANCE.getNicestInteger(this.bounty.getPrice()), false, 4, (Object)null));
      }

      List lore = (List)destination$iv$iv;
      String var25 = this.config.getString("MATERIAL");
      Intrinsics.checkNotNull(var25);
      Material material = Material.valueOf(var25);
      ItemBuilder var26 = (new ItemBuilder(material)).name(name);
      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] $this$getButtonItem_u24lambda_u241 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      ItemBuilder $this$getButtonItem_u24lambda_u241_88 = var26.addLore((String[])Arrays.copyOf($this$getButtonItem_u24lambda_u241_88, $this$getButtonItem_u24lambda_u241_88.length));
      $i$f$toTypedArray = 0;
      if (material == Material.PLAYER_HEAD) {
         $this$getButtonItem_u24lambda_u241_88.meta(SkullMeta.class, (a0) -> BountyPlayerButton.getButtonItem$lambda$1$0(uuid, bountyName, a0));
         $this$getButtonItem_u24lambda_u241_88.data(3);
      }

      return $this$getButtonItem_u24lambda_u241_88.build();
   }

   private static final void getButtonItem$lambda$1$0(UUID $uuid, String $bountyName, SkullMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      SkullUtils var10000 = SkullUtils.INSTANCE;
      Intrinsics.checkNotNull($uuid);
      var10000.applySkull(meta, $uuid, $bountyName);
   }
}
