package com.zuq3r.core.economy.ui.leaderboard.type;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SkullUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"},
   d2 = {"Lcom/zuq3r/core/economy/ui/leaderboard/type/LeaderboardHeadButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "uuid", "Ljava/util/UUID;", "username", "", "value", "position", "", "type", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "menusConfig", "Lorg/bukkit/configuration/file/FileConfiguration;", "getMenusConfig", "()Lorg/bukkit/configuration/file/FileConfiguration;", "menusConfig$delegate", "Lkotlin/Lazy;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class LeaderboardHeadButton extends Button {
   @NotNull
   private final UUID uuid;
   @NotNull
   private final String username;
   @NotNull
   private final String value;
   private final int position;
   @NotNull
   private final String type;
   @NotNull
   private final Lazy menusConfig$delegate;

   public LeaderboardHeadButton(@NotNull UUID uuid, @NotNull String username, @NotNull String value, int position, @NotNull String type) {
      super();
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(username, "username");
      Intrinsics.checkNotNullParameter(value, "value");
      Intrinsics.checkNotNullParameter(type, "type");
      this.uuid = uuid;
      this.username = username;
      this.value = value;
      this.position = position;
      this.type = type;
      this.menusConfig$delegate = LazyKt.lazy(() -> LeaderboardHeadButton.menusConfig_delegate$lambda$0(this));
   }

   private final FileConfiguration getMenusConfig() {
      Lazy var1 = this.menusConfig$delegate;
      return (FileConfiguration)var1.getValue();
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      ConfigurationSection buttonSection;
      String var10000;
      label37: {
         Intrinsics.checkNotNullParameter(player, "player");
         buttonSection = this.getMenusConfig().getConfigurationSection("LEADERBOARDS-MENU.TYPE-MENU.BUTTON");
         if (buttonSection != null) {
            var10000 = buttonSection.getString("MATERIAL");
            if (var10000 != null) {
               break label37;
            }
         }

         var10000 = "PLAYER_HEAD";
      }

      Material material;
      label32: {
         material = Material.valueOf(var10000);
         if (buttonSection != null) {
            var10000 = buttonSection.getString("DISPLAY-NAME");
            if (var10000 != null) {
               var10000 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10000, "{player}", this.username, false, 4, (Object)null);
               if (var10000 != null) {
                  break label32;
               }
            }
         }

         var10000 = "&#6BF18D" + this.username;
      }

      String displayName = var10000;
      var10000 = this.getMenusConfig().getString("LEADERBOARDS-MENU.TYPE-NAMES." + this.type);
      if (var10000 == null) {
         var10000 = this.type;
      }

      String displayType;
      label25: {
         displayType = var10000;
         if (buttonSection != null) {
            var10000 = buttonSection.getString("LORE");
            if (var10000 != null) {
               break label25;
            }
         }

         var10000 = "&f" + displayType + ": &7{value} &#6BF18D(#{position})";
      }

      String loreFormat = var10000;
      String lore = com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(loreFormat, "{value}", this.value, false, 4, (Object)null), "{position}", String.valueOf(this.position), false, 4, (Object)null), "{type}", displayType, false, 4, (Object)null);
      ItemBuilder var16 = (new ItemBuilder(material)).name(displayName);
      String[] $this$getButtonItem_u24lambda_u240 = new String[]{lore};
      ItemBuilder $this$getButtonItem_u24lambda_u240_115 = var16.lore($this$getButtonItem_u24lambda_u240_115);
      int var10 = 0;
      if (material == Material.PLAYER_HEAD) {
         $this$getButtonItem_u24lambda_u240_115.meta(SkullMeta.class, (a0) -> LeaderboardHeadButton.getButtonItem$lambda$0$0(this, a0));
         $this$getButtonItem_u24lambda_u240_115.data(3);
      }

      return $this$getButtonItem_u24lambda_u240_115.build();
   }

   private static final FileConfiguration menusConfig_delegate$lambda$0(LeaderboardHeadButton this$0) {
      return this$0.getPlugin().getMenusConfig().getConfig();
   }

   private static final void getButtonItem$lambda$0$0(LeaderboardHeadButton this$0, SkullMeta meta) {
      Intrinsics.checkNotNullParameter(meta, "meta");
      SkullUtils.INSTANCE.applySkull(meta, this$0.uuid, this$0.username);
   }
}
