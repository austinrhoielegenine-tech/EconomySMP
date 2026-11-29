package com.zuq3r.core.economy.ui.rtp;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J6\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001c"},
   d2 = {"Lcom/zuq3r/core/economy/ui/rtp/RtpMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "config", "Lorg/bukkit/configuration/file/FileConfiguration;", "getConfig", "()Lorg/bukkit/configuration/file/FileConfiguration;", "config$delegate", "Lkotlin/Lazy;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "createWorldButton", "worldName", "material", "Lorg/bukkit/Material;", "displayName", "lore", "", "enabled", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nRtpMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RtpMenu.kt\ncom/zuq3r/core/economy/ui/rtp/RtpMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1869#2,2:101\n*S KotlinDebug\n*F\n+ 1 RtpMenu.kt\ncom/zuq3r/core/economy/ui/rtp/RtpMenu\n*L\n32#1:101,2\n*E\n"})
public final class RtpMenu extends Menu {
   @NotNull
   private final Lazy config$delegate = LazyKt.lazy(() -> RtpMenu.config_delegate$lambda$0(this));

   public RtpMenu() {
      this.setPlaceholder(this.getConfig().getBoolean("RTP-MENU.PLACEHOLDER", true));
   }

   private final FileConfiguration getConfig() {
      Lazy var1 = this.config$delegate;
      return (FileConfiguration)var1.getValue();
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      CC var10000 = CC.INSTANCE;
      String var10001 = this.getConfig().getString("RTP-MENU.TITLE", "&8ʀᴀɴᴅᴏᴍ ᴛᴇʟᴇᴘᴏʀᴛ");
      if (var10001 == null) {
         var10001 = "&8ʀᴀɴᴅᴏᴍ ᴛᴇʟᴇᴘᴏʀᴛ";
      }

      return var10000.translate(var10001);
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      ConfigurationSection buttonsSection = this.getConfig().getConfigurationSection("RTP-MENU.BUTTONS");
      if (buttonsSection != null) {
         Set var10000 = buttonsSection.getKeys(false);
         if (var10000 != null) {
            Iterable $this$forEach$iv = (Iterable)var10000;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               String buttonKey = (String)element$iv;
               int var9 = 0;
               ConfigurationSection buttonSection = buttonsSection.getConfigurationSection(buttonKey);
               if (buttonSection != null) {
                  int var12 = 0;
                  int slot = buttonSection.getInt("SLOT", -1);
                  if (0 <= slot ? slot < this.getSize() : false) {
                     Integer var15 = slot;
                     String var10001 = buttonSection.getString("WORLD");
                     if (var10001 == null) {
                        var10001 = "world";
                     }

                     String var10002 = buttonSection.getString("MATERIAL", "STONE");
                     Intrinsics.checkNotNull(var10002);
                     Material var17 = Material.matchMaterial(var10002);
                     if (var17 == null) {
                        var17 = Material.STONE;
                     }

                     String var10003 = buttonSection.getString("DISPLAY-NAME", "&7Undefined");
                     Intrinsics.checkNotNull(var10003);
                     List var10004 = buttonSection.getStringList("LORE");
                     Intrinsics.checkNotNullExpressionValue(var10004, "getStringList(...)");
                     Button var16 = this.createWorldButton(var10001, var17, var10003, var10004, buttonSection.getBoolean("ENABLED", true));
                     buttons.put(var15, var16);
                  }
               }
            }
         }
      }

      return buttons;
   }

   public int getSize() {
      return this.getConfig().getInt("RTP-MENU.SIZE", 27);
   }

   private final Button createWorldButton(final String worldName, final Material material, final String displayName, final List<String> lore, final boolean enabled) {
      return new Button() {
         public ItemStack getButtonItem(Player player) {
            int var18;
            label21: {
               Intrinsics.checkNotNullParameter(player, "player");
               World world = Bukkit.getWorld(worldName);
               if (world != null) {
                  List var10000 = world.getPlayers();
                  if (var10000 != null) {
                     var18 = var10000.size();
                     break label21;
                  }
               }

               var18 = 0;
            }

            int playerCount = var18;
            Iterable $this$map$iv = (Iterable)lore;
            String var6 = worldName;
            int $i$f$map = 0;
            Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
            int $i$f$mapTo = 0;

            for(Object item$iv$iv : $this$map$iv) {
               String line = (String)item$iv$iv;
               int var14 = 0;
               String it = com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(line, "{players}", String.valueOf(playerCount), false, 4, (Object)null), "{ping}", String.valueOf(player.getPing()), false, 4, (Object)null), "{world}", var6, false, 4, (Object)null);
               int var16 = 0;
               destination$iv$iv.add(CC.INSTANCE.translate(it));
            }

            List processedLore = (List)destination$iv$iv;
            return (new ItemBuilder(material)).name(CC.INSTANCE.translate(displayName)).lore(processedLore).build();
         }

         public void clicked(Player player, ClickType clickType) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            if (!RtpMenu.this.getConfig().getBoolean("ENABLED", true)) {
               CC var3 = CC.INSTANCE;
               String var4 = RtpMenu.this.getConfig().getString("MESSAGES.DISABLED", "&cRTP is currently disabled.");
               Intrinsics.checkNotNull(var4);
               player.sendMessage(var3.translate(var4));
               player.closeInventory();
            } else if (!enabled) {
               CC var10001 = CC.INSTANCE;
               String var10002 = RtpMenu.this.getConfig().getString("MESSAGES.DESTINATION_DISABLED", "&cThis RTP destination is currently disabled.");
               Intrinsics.checkNotNull(var10002);
               player.sendMessage(var10001.translate(var10002));
            } else {
               this.getPlugin().getManagerHandler().getRtpManager().rtp(player, worldName);
               player.closeInventory();
            }
         }
      };
   }

   private static final FileConfiguration config_delegate$lambda$0(RtpMenu this$0) {
      return this$0.getPlugin().getRtpConfig().getConfig();
   }
}
