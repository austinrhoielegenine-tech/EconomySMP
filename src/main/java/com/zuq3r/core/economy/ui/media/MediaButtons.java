package com.zuq3r.core.economy.ui.media;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"},
   d2 = {"Lcom/zuq3r/core/economy/ui/media/MediaButtons;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "<init>", "(Lorg/bukkit/configuration/file/FileConfiguration;)V", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class MediaButtons extends Button {
   @NotNull
   private final FileConfiguration config;

   public MediaButtons(@NotNull FileConfiguration config) {
      super();
      Intrinsics.checkNotNullParameter(config, "config");
      this.config = config;
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.config.getString("MEDIA-MENU.MEDIA-BUTTON.DISPLAY-NAME");
      Intrinsics.checkNotNull(var10000);
      String displayName = var10000;
      var10000 = this.config.getString("MEDIA-MENU.MEDIA-BUTTON.MATERIAL");
      Intrinsics.checkNotNull(var10000);
      Material material = Material.valueOf(var10000);
      List var6 = this.config.getStringList("MEDIA-MENU.MEDIA-BUTTON.LORE");
      Intrinsics.checkNotNullExpressionValue(var6, "getStringList(...)");
      List lore = var6;
      return (new ItemBuilder(material)).name(displayName).lore(lore).build();
   }
}
