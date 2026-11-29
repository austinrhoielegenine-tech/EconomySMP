package com.zuq3r.core.economy.packets;

import com.cjcrafter.foliascheduler.TaskImplementation;
import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerAbstract;
import com.github.retrooper.packetevents.event.PacketListenerCommon;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.item.ItemStack;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetSlot;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerWindowItems;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bukkit.GameMode;
import org.bukkit.block.BlockState;
import org.bukkit.block.ShulkerBox;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionType;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProfileSettings;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.worth.WorthCache;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001cH\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/zuq3r/core/economy/packets/WorthPacket;", "Lcom/github/retrooper/packetevents/event/PacketListenerAbstract;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "amethystItemNames", "", "", "onPacketSend", "", "event", "Lcom/github/retrooper/packetevents/event/PacketSendEvent;", "onPacketReceive", "Lcom/github/retrooper/packetevents/event/PacketReceiveEvent;", "handleWindowItems", "worthLine", "handleSetSlot", "processPacketItem", "Lcom/github/retrooper/packetevents/protocol/item/ItemStack;", "packetItem", "calculatePrice", "", "item", "Lorg/bukkit/inventory/ItemStack;", "getWorthKey", "onWorthDrop", "Lorg/bukkit/event/player/PlayerDropItemEvent;", "onWorthCloseInventory", "Lorg/bukkit/event/inventory/InventoryCloseEvent;", "Economy"}
)
@SourceDebugExtension({"SMAP\nWorthPacket.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorthPacket.kt\ncom/zuq3r/core/economy/packets/WorthPacket\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1761#2,3:230\n827#2:233\n855#2,2:234\n1869#2,2:236\n*S KotlinDebug\n*F\n+ 1 WorthPacket.kt\ncom/zuq3r/core/economy/packets/WorthPacket\n*L\n131#1:230,3\n144#1:233\n144#1:234,2\n171#1:236,2\n*E\n"})
public final class WorthPacket extends PacketListenerAbstract implements Listener {
   @NotNull
   private final Set<String> amethystItemNames;

   public WorthPacket() {
      EconomyPlugin.Companion.getINSTANCE().getCUY().getServer().getPluginManager().registerEvents(this, (Plugin)EconomyPlugin.Companion.getINSTANCE().getCUY());
      PacketEvents.getAPI().getEventManager().registerListener((PacketListenerCommon)this);
      String[] var1 = new String[]{"ᴀᴍᴇᴛʜʏѕᴛ ᴅʀɪʟʟ", "ᴀᴍᴇᴛʜʏѕᴛ ᴛʀᴇᴇ ᴄʜᴏᴘᴘᴇʀ", "ᴀᴍᴇᴛʜʏѕᴛ ѕᴇʟʟ ᴀxᴇ", "ᴀᴍᴇᴛʜʏѕᴛ ѕʜᴏᴠᴇʟ", "ᴀᴍᴇᴛʜʏѕᴛ ʙᴜᴄᴋᴇᴛ", "ѕʜᴀʀᴅ ʙᴏᴏѕᴛᴇʀ"};
      this.amethystItemNames = SetsKt.setOf(var1);
   }

   public void onPacketSend(@NotNull PacketSendEvent event) {
      boolean var8 = false;
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = (Player)event.getPlayer();
      if (var10000 != null) {
         Player player = var10000;
         if (player.getGameMode() != GameMode.CREATIVE) {
            label35: {
               ProfileManager var6 = EconomyPlugin.Companion.getINSTANCE().getManagerHandler().getProfileManager();
               UUID var10001 = player.getUniqueId();
               Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
               Profile profile = var6.getProfile(var10001);
               if (profile != null) {
                  ProfileSettings var7 = profile.getSettings();
                  if (var7 != null) {
                   var8 = var7.getWorthDisplay();
                     break label35;
                  }
               }

             var8 = false;
            }

            if (var8) {
               String var9 = EconomyPlugin.Companion.getINSTANCE().getMainConfig().getConfig().getString("WORTH-LORE.FORMAT");
               if (var9 == null) {
                  var9 = "&7Worth: &a$%price%";
               }

               String worthLine = var9;
               PacketTypeCommon var5 = event.getPacketType();
               if (var5 == Server.WINDOW_ITEMS) {
                  this.handleWindowItems(event, worthLine);
               } else if (var5 == Server.SET_SLOT) {
                  this.handleSetSlot(event, worthLine);
               }

            }
         }
      }
   }

   public void onPacketReceive(@NotNull PacketReceiveEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (event.getPacketType() == Client.CLOSE_WINDOW) {
         Player var10000 = (Player)event.getPlayer();
         if (var10000 == null) {
            return;
         }

         Player player = var10000;
         if (player.getGameMode() == GameMode.SURVIVAL) {
            EconomyPlugin.Companion.getINSTANCE().getFoliaScheduler().global().runDelayed((a0) -> { WorthPacket.onPacketReceive$lambda$0(player, a0); }, 3L);
         }
      }

   }

   private final void handleWindowItems(PacketSendEvent event, String worthLine) {
      WrapperPlayServerWindowItems wrapper = new WrapperPlayServerWindowItems(event);
      if (wrapper.getWindowId() == 0) {
         List items = wrapper.getItems();
         List newItems = (List)(new ArrayList());

         for(ItemStack packetItem : (Iterable<ItemStack>)(Iterable)items) {
            Intrinsics.checkNotNull(packetItem);
            ItemStack processedItem = this.processPacketItem(packetItem, worthLine);
            newItems.add(processedItem);
         }

         wrapper.setItems(newItems);
      }
   }

   private final void handleSetSlot(PacketSendEvent event, String worthLine) {
      WrapperPlayServerSetSlot wrapper = new WrapperPlayServerSetSlot(event);
      if (wrapper.getWindowId() == 0 || wrapper.getWindowId() == -1) {
         ItemStack packetItem = wrapper.getItem();
         Intrinsics.checkNotNull(packetItem);
         ItemStack processedItem = this.processPacketItem(packetItem, worthLine);
         wrapper.setItem(processedItem);
      }
   }

   private final ItemStack processPacketItem(ItemStack packetItem, String worthLine) {
      org.bukkit.inventory.ItemStack bukkitItem = SpigotConversionUtil.toBukkitItemStack(packetItem);
      if (bukkitItem != null && !bukkitItem.getType().isAir()) {
         if (Intrinsics.areEqual(bukkitItem.getType().name(), "SPAWNER")) {
            return packetItem;
         } else {
            org.bukkit.inventory.ItemStack var10000 = bukkitItem.clone();
            Intrinsics.checkNotNullExpressionValue(var10000, "clone(...)");
            org.bukkit.inventory.ItemStack clonedItem = var10000;
            ItemMeta var35 = clonedItem.getItemMeta();
            String displayName = var35 != null ? var35.getDisplayName() : null;
            if (displayName != null) {
               Iterable $this$any$iv = (Iterable)this.amethystItemNames;
               int $i$f$any = 0;
               boolean var36;
               if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                  var36 = false;
               } else {
                  Iterator var8 = $this$any$iv.iterator();

                  while(true) {
                     if (!var8.hasNext()) {
                        var36 = false;
                        break;
                     }

                     Object element$iv = var8.next();
                     String it = (String)element$iv;
                     int var11 = 0;
                     if (com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)displayName, (CharSequence)it, false, 2, (Object)null)) {
                        var36 = true;
                        break;
                     }
                  }
               }

               if (var36) {
                  return packetItem;
               }
            }

            double price = this.calculatePrice(clonedItem);
            if (price <= (double)0.0F) {
               return packetItem;
            } else {
               var35 = clonedItem.getItemMeta();
               if (var35 == null) {
                  return packetItem;
               } else {
                  ItemMeta meta = var35;
                  if (meta.hasLore()) {
                     List var38 = meta.getLore();
                     if (var38 == null) {
                        var38 = (List)(new ArrayList());
                     }

                     List currentLore = var38;
                     CharSequence filteredLore = (CharSequence)com.zuq3r.core.economy.utils.KtDefaults.substringBefore$default(worthLine, "%price%", (String)null, 2, (Object)null);
                     Regex var12 = new Regex("&[0-9a-fk-or]");
                     String var13 = "";
                     String cleanPrefixPattern = StringsKt.trim((CharSequence)var12.replace(filteredLore, var13)).toString();
                     Iterable $this$filterNot$iv = (Iterable)currentLore;
                     int $i$f$filterNot = 0;
                     Collection destination$iv$iv = (Collection)(new ArrayList());
                     int $i$f$filterNotTo = 0;

                     for(Object element$iv$iv : $this$filterNot$iv) {
                        String loreLine = (String)element$iv$iv;
                        int var20 = 0;
                        Intrinsics.checkNotNull(loreLine);
                        CharSequence var21 = (CharSequence)loreLine;
                        Regex var22 = new Regex("§[0-9a-fk-or]");
                        String var23 = "";
                        String cleanLoreLine = StringsKt.trim((CharSequence)var22.replace(var21, var23)).toString();
                        if (!com.zuq3r.core.economy.utils.KtDefaults.startsWith$default(cleanLoreLine, cleanPrefixPattern, false, 2, (Object)null) && !com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)loreLine, (CharSequence)"Worth:", false, 2, (Object)null) && !com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)loreLine, (CharSequence)"$", false, 2, (Object)null)) {
                           destination$iv$iv.add(element$iv$iv);
                        }
                     }

                     List filteredLore_240 = (List)destination$iv$iv;
                     meta.setLore(CollectionsKt.toMutableList((Collection)filteredLore_240));
                  }

                  String formattedLore = CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(worthLine, "%price%", PlayerUtils.INSTANCE.getNicestInteger(price), false, 4, (Object)null));
                  List var39 = meta.getLore();
                  if (var39 == null) {
                     var39 = (List)(new ArrayList());
                  }

                  List currentLore = var39;
                  meta.setLore(CollectionsKt.toMutableList((Collection)CollectionsKt.plus((Collection)currentLore, formattedLore)));
                  clonedItem.setItemMeta(meta);
                  ItemStack var40 = SpigotConversionUtil.fromBukkitItemStack(clonedItem);
                  Intrinsics.checkNotNullExpressionValue(var40, "fromBukkitItemStack(...)");
                  return var40;
               }
            }
         }
      } else {
         return packetItem;
      }
   }

   private final double calculatePrice(org.bukkit.inventory.ItemStack item) {
      double total = (double)0.0F;
      String worthKey = this.getWorthKey(item);
      double basePrice = WorthCache.INSTANCE.getPrice(worthKey);
      if (basePrice > (double)0.0F) {
         total += basePrice * (double)item.getAmount();
      }

      ItemMeta meta = item.getItemMeta();
      if (meta instanceof BlockStateMeta) {
         BlockState var10000 = ((BlockStateMeta)meta).getBlockState();
         Intrinsics.checkNotNullExpressionValue(var10000, "getBlockState(...)");
         BlockState state = var10000;
         if (state instanceof ShulkerBox) {
            org.bukkit.inventory.ItemStack[] var16 = ((ShulkerBox)state).getInventory().getContents();
            Intrinsics.checkNotNullExpressionValue(var16, "getContents(...)");
            Iterable $this$forEach$iv = (Iterable)ArraysKt.filterNotNull(var16);
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               org.bukkit.inventory.ItemStack it = (org.bukkit.inventory.ItemStack)element$iv;
               int var12 = 0;
               String key = this.getWorthKey(it);
               total += WorthCache.INSTANCE.getPrice(key) * (double)it.getAmount();
            }
         }
      }

      return total;
   }

   @NotNull
   public final String getWorthKey(@NotNull org.bukkit.inventory.ItemStack item) {
      Intrinsics.checkNotNullParameter(item, "item");
      String materialName = item.getType().name();
      if (Intrinsics.areEqual(materialName, "ENCHANTED_BOOK")) {
         ItemMeta basePotionData = item.getItemMeta();
         EnchantmentStorageMeta var17 = basePotionData instanceof EnchantmentStorageMeta ? (EnchantmentStorageMeta)basePotionData : null;
         if ((basePotionData instanceof EnchantmentStorageMeta ? (EnchantmentStorageMeta)basePotionData : null) == null) {
            return materialName;
         } else {
            EnchantmentStorageMeta meta = var17;
            if (meta.getStoredEnchants().isEmpty()) {
               return materialName;
            } else {
               Map.Entry var4 = (Map.Entry)CollectionsKt.first((Iterable)meta.getStoredEnchants().entrySet());
               Enchantment enchant = (Enchantment)var4.getKey();
               Integer level = (Integer)var4.getValue();
               String var20 = enchant.getKey().getKey();
               Intrinsics.checkNotNullExpressionValue(var20, "getKey(...)");
               var20 = var20.toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var20, "toUpperCase(...)");
               return materialName + ":" + var20 + ":" + level;
            }
         }
      } else {
         switch (materialName.hashCode()) {
            case -1929101933:
               if (!materialName.equals("POTION")) {
                  return materialName;
               }
               break;
            case 647953427:
               if (!materialName.equals("LINGERING_POTION")) {
                  return materialName;
               }
               break;
            case 1854040683:
               if (!materialName.equals("SPLASH_POTION")) {
                  return materialName;
               }
               break;
            default:
               return materialName;
         }

         ItemMeta enchant = item.getItemMeta();
         PotionMeta var10000 = enchant instanceof PotionMeta ? (PotionMeta)enchant : null;
         if ((enchant instanceof PotionMeta ? (PotionMeta)enchant : null) == null) {
            return materialName;
         } else {
            PotionMeta meta = var10000;

            PotionType baseType;

            try {
               baseType = meta.getBasePotionType();
            } catch (Exception var7) {
               baseType = null;
            }

            if (baseType == null) {
               List var16 = meta.getCustomEffects();
               Intrinsics.checkNotNullExpressionValue(var16, "getCustomEffects(...)");
               List customEffects = var16;
               if (!((Collection)customEffects).isEmpty()) {
                  PotionEffect firstEffect = (PotionEffect)CollectionsKt.first(customEffects);
                  String var18 = firstEffect.getType().getName();
                  Intrinsics.checkNotNullExpressionValue(var18, "getName(...)");
                  var18 = var18.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var18, "toUpperCase(...)");
                  return materialName + ":" + var18;
               } else {
                  return materialName + ":CUSTOM";
               }
            } else {
               PotionType var15 = baseType;
               Intrinsics.checkNotNullExpressionValue(var15, "getType(...)");
               PotionType type = var15;
               String var10001 = type.name().toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var10001, "toUpperCase(...)");
               return materialName + ":" + var10001;
            }
         }
      }
   }

   @EventHandler
   public final void onWorthDrop(@NotNull PlayerDropItemEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (event.getPlayer().getGameMode() == GameMode.SURVIVAL) {
         event.getPlayer().updateInventory();
      }

   }

   @EventHandler
   public final void onWorthCloseInventory(@NotNull InventoryCloseEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (event.getPlayer().getGameMode() == GameMode.SURVIVAL) {
         HumanEntity var10000 = event.getPlayer();
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.entity.Player");
         ((Player)var10000).updateInventory();
      }

   }

   private static final void onPacketReceive$lambda$0(Player $player, TaskImplementation it) {
      $player.updateInventory();
   }
}
