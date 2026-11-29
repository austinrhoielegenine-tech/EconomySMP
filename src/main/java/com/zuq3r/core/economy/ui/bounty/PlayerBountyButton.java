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
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u00070\u000b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/ui/bounty/PlayerBountyButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "uuid", "Ljava/util/UUID;", "username", "", "price", "", "<init>", "(Ljava/util/UUID;Ljava/lang/String;D)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
@SourceDebugExtension({"SMAP\nConfirmBountyMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmBountyMenu.kt\ncom/zuq3r/core/economy/ui/bounty/PlayerBountyButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,157:1\n1563#2:158\n1634#2,3:159\n37#3,2:162\n*S KotlinDebug\n*F\n+ 1 ConfirmBountyMenu.kt\ncom/zuq3r/core/economy/ui/bounty/PlayerBountyButton\n*L\n55#1:158\n55#1:159,3\n61#1:162,2\n*E\n"})
public final class PlayerBountyButton extends Button {
   @NotNull
   private final UUID uuid;
   @NotNull
   private final String username;
   private final double price;
   @NotNull
   private final ConfigurationSection config;

   public PlayerBountyButton(@NotNull UUID uuid, @NotNull String username, double price) {
      super();
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(username, "username");
      this.uuid = uuid;
      this.username = username;
      this.price = price;
      ConfigurationSection var10001 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("BOUNTY-CONFIRM-MENU.PLAYER-BUTTON");
      Intrinsics.checkNotNull(var10001);
      this.config = var10001;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("MATERIAL", "PLAYER_HEAD");
      Intrinsics.checkNotNull(var10000);
      Material material = Material.valueOf(var10000);
      CC var19 = CC.INSTANCE;
      String var10001 = this.config.getString("NAME", "&#00FC00{player}");
      Intrinsics.checkNotNull(var10001);
      String name = var19.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10001, "{player}", this.username, false, 4, (Object)null));
      List var20 = this.config.getStringList("LORE");
      Intrinsics.checkNotNullExpressionValue(var20, "getStringList(...)");
      Iterable $this$map$iv = (Iterable)var20;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var13 = 0;
         CC var21 = CC.INSTANCE;
         Intrinsics.checkNotNull(it);
         destination$iv$iv.add(var21.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{amount}", PlayerUtils.INSTANCE.getNicestInteger(this.price).toString(), false, 4, (Object)null)));
      }

      List lore = (List)destination$iv$iv;
      ItemBuilder var22 = (new ItemBuilder(material)).name(name);
      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] var15 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      ItemBuilder var16 = var22.addLore((String[])Arrays.copyOf(var15, var15.length));
      $i$f$toTypedArray = 0;
      if (material == Material.PLAYER_HEAD) {
         if (this.uuid.version() != 3) {
            var16.owner(this.uuid, this.username);
         }

         var16.data(3);
      }

      return var16.build();
   }
}
