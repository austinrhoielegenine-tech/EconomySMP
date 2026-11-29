package com.zuq3r.core.economy.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fJ\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u0019J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0019J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0010J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002J \u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\fJ\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\fH\u0002JP\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020\f2\u0018\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0+0\u00192\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\fH\u0002J\u000e\u0010-\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\fJ\u000e\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\"J\u000e\u00100\u001a\u0002012\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u00102\u001a\u0002012\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u00103\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u001cJ\u000e\u00105\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u00106\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u00107\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002J\u000e\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\"J\u0016\u0010:\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00070\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u00070\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006;"},
   d2 = {"Lcom/zuq3r/core/economy/utils/DrillUtils;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "expirationKey", "Lorg/bukkit/NamespacedKey;", "Lorg/jetbrains/annotations/NotNull;", "toolTypeKey", "amethystTools", "", "", "getAmethystTools", "()Ljava/util/Set;", "isAmethystToolDisabled", "", "player", "Lorg/bukkit/entity/Player;", "isSpecificAmethystTool", "item", "Lorg/bukkit/inventory/ItemStack;", "type", "getToolParticle", "getPickaxeDisabledBlocks", "", "getShovelAllowedBlocks", "getAxeBlocksLimit", "", "getAxeBreakLeaves", "stripColor", "input", "createAmethystItem", "expirationTime", "", "timeString", "getEnchantment", "Lorg/bukkit/enchantments/Enchantment;", "name", "buildAmethyst", "material", "Lorg/bukkit/Material;", "enchantments", "Lkotlin/Pair;", "lore", "parseTimeToMillis", "formatInitialTime", "durationMillis", "checkPlayerInventory", "", "checkEnderChest", "checkAndUpdateItem", "slot", "isAmethystTool", "updateAmethystToolTime", "getFirstColorCode", "formatDonutSMPTime", "milliseconds", "checkSpecificTool", "Economy"}
)
@SourceDebugExtension({"SMAP\nDrillUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrillUtils.kt\ncom/zuq3r/core/economy/utils/DrillUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,491:1\n1617#2,9:492\n1869#2:501\n1870#2:504\n1626#2:505\n1761#2,3:506\n1563#2:509\n1634#2,3:510\n1869#2,2:513\n388#2,7:517\n360#2,7:524\n1#3:502\n1#3:503\n37#4,2:515\n*S KotlinDebug\n*F\n+ 1 DrillUtils.kt\ncom/zuq3r/core/economy/utils/DrillUtils\n*L\n32#1:492,9\n32#1:501\n32#1:504\n32#1:505\n43#1:506,3\n271#1:509\n271#1:510,3\n310#1:513,2\n429#1:517,7\n441#1:524,7\n32#1:503\n311#1:515,2\n*E\n"})
public final class DrillUtils {
   @NotNull
   public static final DrillUtils INSTANCE = new DrillUtils();
   @NotNull
   private static final EconomyPlugin plugin;
   @NotNull
   private static final NamespacedKey expirationKey;
   @NotNull
   private static final NamespacedKey toolTypeKey;

   private DrillUtils() {
   }

   @NotNull
   public final Set<String> getAmethystTools() {
      Object var25 = null;
      ConfigurationSection var10000 = plugin.getMainConfig().getConfig().getConfigurationSection("AMETHYST-TOOLS");
      if (var10000 == null) {
         String[] var19 = new String[]{"ᴀᴍᴇᴛʜʏѕᴛ ᴅʀɪʟʟ", "ᴀᴍᴇᴛʜʏѕᴛ ᴛʀᴇᴇ ᴄʜᴏᴘᴘᴇʀ", "ᴀᴍᴇᴛʜʏѕᴛ ѕᴇʟʟ ᴀxᴇ", "ᴀᴍᴇᴛʜʏѕᴛ ѕʜᴏᴠᴇʟ", "ᴀᴍᴇᴛʜʏѕᴛ ʙᴜᴄᴋᴇᴛ", "ѕʜᴀʀᴅ ʙᴏᴏѕᴛᴇʀ"};
         return SetsKt.setOf(var19);
      } else {
         ConfigurationSection section = var10000;
         Set var22 = section.getKeys(false);
         Intrinsics.checkNotNullExpressionValue(var22, "getKeys(...)");
         Iterable $this$mapNotNull$iv = (Iterable)var22;
         int $i$f$mapNotNull = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$mapNotNullTo = 0;
         int $i$f$forEach = 0;

         for(Object element$iv$iv$iv : $this$mapNotNull$iv) {
            label26: {
               int var12 = 0;
               String key = (String)element$iv$iv$iv;
               int var14 = 0;
               String var23 = section.getString(key + ".NAME");
               if (var23 != null) {
                  String it = var23;
                  int var16 = 0;
                  var23 = CC.INSTANCE.translate(it);
                  if (var23 != null) {
                     it = var23;
                     var16 = 0;
                   var25 = INSTANCE.stripColor(it);
                     break label26;
                  }
               }

             var25 = null;
            }

            if (var25 != null) {
               Object it$iv$iv = var25;
               int var18 = 0;
               destination$iv$iv.add(it$iv$iv);
            }
         }

         return CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
      }
   }

   public final boolean isAmethystToolDisabled(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      List var10000 = plugin.getMainConfig().getConfig().getStringList("AMETHYST-TOOLS.EXCLUDED-WORLDS");
      Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
      List excludedWorlds = var10000;
      Iterable $this$any$iv = (Iterable)excludedWorlds;
      int $i$f$any = 0;
      boolean var9;
      if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
         var9 = false;
      } else {
         Iterator var5 = $this$any$iv.iterator();

         while(true) {
            if (!var5.hasNext()) {
               var9 = false;
               break;
            }

            Object element$iv = var5.next();
            String it = (String)element$iv;
            int var8 = 0;
            if (StringsKt.equals(it, player.getWorld().getName(), true)) {
               var9 = true;
               break;
            }
         }
      }

      return var9;
   }

   public final boolean isSpecificAmethystTool(@NotNull ItemStack item, @NotNull String type) {
      Intrinsics.checkNotNullParameter(item, "item");
      Intrinsics.checkNotNullParameter(type, "type");
      if (!this.isAmethystTool(item)) {
         return false;
      } else {
         ItemMeta var10000 = item.getItemMeta();
         if (var10000 == null) {
            return false;
         } else {
            ItemMeta meta = var10000;
            PersistentDataContainer var13 = meta.getPersistentDataContainer();
            Intrinsics.checkNotNullExpressionValue(var13, "getPersistentDataContainer(...)");
            PersistentDataContainer pdc = var13;
            if (pdc.has(toolTypeKey, PersistentDataType.STRING)) {
               String storedType = (String)pdc.get(toolTypeKey, PersistentDataType.STRING);
               return StringsKt.equals(storedType, type, true);
            } else {
               String var10001 = meta.getDisplayName();
               Intrinsics.checkNotNullExpressionValue(var10001, "getDisplayName(...)");
               String displayName = this.stripColor(var10001);
               String var14 = type.toLowerCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var14, "toLowerCase(...)");
               String configuredName = var14;
               switch (configuredName.hashCode()) {
                  case -1378203158:
                     if (!configuredName.equals("bucket")) {
                        return false;
                     }

                     var14 = "BUCKET";
                     break;
                  case -903145309:
                     if (!configuredName.equals("shovel")) {
                        return false;
                     }

                     var14 = "SHOVEL";
                     break;
                  case -578028723:
                     if (!configuredName.equals("pickaxe")) {
                        return false;
                     }

                     var14 = "PICKAXE";
                     break;
                  case 97038:
                     if (!configuredName.equals("axe")) {
                        return false;
                     }

                     var14 = "AXE";
                     break;
                  case 64934800:
                     if (!configuredName.equals("booster")) {
                        return false;
                     }

                     var14 = "BOOSTER";
                     break;
                  case 1978307196:
                     if (configuredName.equals("sellaxe")) {
                        var14 = "SELLAXE";
                        break;
                     }

                     return false;
                  default:
                     return false;
               }

               String configKey = var14;
               configuredName = plugin.getMainConfig().getConfig().getString("AMETHYST-TOOLS." + configKey + ".NAME");
               if (configuredName != null) {
                  String configNameStripped = this.stripColor(CC.INSTANCE.translate(configuredName));
                  if (StringsKt.contains((CharSequence)displayName, (CharSequence)configNameStripped, true)) {
                     return true;
                  }
               }

               label68: {
                  switch (configKey) {
                     case "SHOVEL":
                        var14 = "ᴀᴍᴇᴛʜʏѕᴛ ѕʜᴏᴠᴇʟ";
                        break label68;
                     case "SELLAXE":
                        var14 = "ᴀᴍᴇᴛʜʏѕᴛ ѕᴇʟʟ ᴀxᴇ";
                        break label68;
                     case "AXE":
                        var14 = "ᴀᴍᴇᴛʜʏѕᴛ ᴛʀᴇᴇ ᴄʜᴏᴘᴘᴇʀ";
                        break label68;
                     case "PICKAXE":
                        var14 = "ᴀᴍᴇᴛʜʏѕᴛ ᴅʀɪʟʟ";
                        break label68;
                     case "BOOSTER":
                        var14 = "ѕʜᴀʀᴅ ʙᴏᴏѕᴛᴇʀ";
                        break label68;
                     case "BUCKET":
                        var14 = "ᴀᴍᴇᴛʜʏѕᴛ ʙᴜᴄᴋᴇᴛ";
                        break label68;
                  }

                  var14 = "";
               }

               String defaultName = var14;
               return StringsKt.contains((CharSequence)displayName, (CharSequence)defaultName, true);
            }
         }
      }
   }

   @NotNull
   public final String getToolParticle(@NotNull String type) {
      Intrinsics.checkNotNullParameter(type, "type");
      String var10000 = type.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      String var3 = var10000;
      switch (var3.hashCode()) {
         case -1378203158:
            if (!var3.equals("bucket")) {
               return "PORTAL";
            }

            var10000 = "BUCKET";
            break;
         case -903145309:
            if (!var3.equals("shovel")) {
               return "PORTAL";
            }

            var10000 = "SHOVEL";
            break;
         case -578028723:
            if (!var3.equals("pickaxe")) {
               return "PORTAL";
            }

            var10000 = "PICKAXE";
            break;
         case 97038:
            if (!var3.equals("axe")) {
               return "PORTAL";
            }

            var10000 = "AXE";
            break;
         case 64934800:
            if (!var3.equals("booster")) {
               return "PORTAL";
            }

            var10000 = "BOOSTER";
            break;
         case 1978307196:
            if (var3.equals("sellaxe")) {
               var10000 = "SELLAXE";
               break;
            }

            return "PORTAL";
         default:
            return "PORTAL";
      }

      String configKey = var10000;
      var10000 = plugin.getMainConfig().getConfig().getString("AMETHYST-TOOLS." + configKey + ".PARTICLE");
      if (var10000 == null) {
         var10000 = "PORTAL";
      }

      return var10000;
   }

   @NotNull
   public final List<String> getPickaxeDisabledBlocks() {
      Collection var1 = (Collection)plugin.getMainConfig().getConfig().getStringList("AMETHYST-TOOLS.PICKAXE.DISABLED-BLOCKS");
      Object var10000;
      if (var1.isEmpty()) {
         int var2 = 0;
         String[] var3 = new String[]{"GRASS_BLOCK", "DIRT_PATH", "DIRT", "COARSE_DIRT", "ROOTED_DIRT", "CLAY", "FARMLAND", "SAND", "RED_SAND", "GRAVEL", "SPAWNER"};
         var10000 = CollectionsKt.listOf(var3);
      } else {
         var10000 = var1;
      }

      return (List)var10000;
   }

   @NotNull
   public final List<String> getShovelAllowedBlocks() {
      Collection var1 = (Collection)plugin.getMainConfig().getConfig().getStringList("AMETHYST-TOOLS.SHOVEL.ALLOWED-BLOCKS");
      Object var10000;
      if (var1.isEmpty()) {
         int var2 = 0;
         String[] var3 = new String[]{"GRASS_BLOCK", "DIRT_PATH", "DIRT", "COARSE_DIRT", "ROOTED_DIRT", "CLAY", "FARMLAND", "SAND", "RED_SAND", "GRAVEL"};
         var10000 = CollectionsKt.listOf(var3);
      } else {
         var10000 = var1;
      }

      return (List)var10000;
   }

   public final int getAxeBlocksLimit() {
      return plugin.getMainConfig().getConfig().getInt("AMETHYST-TOOLS.AXE.BLOCKS-LIMIT", 32);
   }

   public final boolean getAxeBreakLeaves() {
      return plugin.getMainConfig().getConfig().getBoolean("AMETHYST-TOOLS.AXE.BREAK-LEAVES", false);
   }

   private final String stripColor(String input) {
      CharSequence var2 = (CharSequence)input;
      Regex var3 = new Regex("&[0-9a-fk-orA-FK-OR]|&#[A-Fa-f0-9]{6}|§[0-9a-fk-orA-FK-OR]");
      String var4 = "";
      return var3.replace(var2, var4);
   }

   @Nullable
   public final ItemStack createAmethystItem(@NotNull String item, long expirationTime, @NotNull String timeString) {
      Material var52 = null;
      List var54 = null;
      Intrinsics.checkNotNullParameter(item, "item");
      Intrinsics.checkNotNullParameter(timeString, "timeString");
      String var10000 = item.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      String type = var10000;
      switch (type.hashCode()) {
         case -1378203158:
            if (!type.equals("bucket")) {
               return null;
            }

            var10000 = "BUCKET";
            break;
         case -903145309:
            if (!type.equals("shovel")) {
               return null;
            }

            var10000 = "SHOVEL";
            break;
         case -578028723:
            if (!type.equals("pickaxe")) {
               return null;
            }

            var10000 = "PICKAXE";
            break;
         case 97038:
            if (!type.equals("axe")) {
               return null;
            }

            var10000 = "AXE";
            break;
         case 64934800:
            if (!type.equals("booster")) {
               return null;
            }

            var10000 = "BOOSTER";
            break;
         case 1978307196:
            if (type.equals("sellaxe")) {
               var10000 = "SELLAXE";
               break;
            }

            return null;
         default:
            return null;
      }

      String configKey;
      label235: {
         configKey = var10000;
         switch (type.hashCode()) {
            case -1378203158:
               if (!type.equals("bucket")) {
                  return null;
               }

             var52 = Material.BUCKET;
               break label235;
            case -903145309:
               if (!type.equals("shovel")) {
                  return null;
               }

             var52 = Material.NETHERITE_SHOVEL;
               break label235;
            case -578028723:
               if (!type.equals("pickaxe")) {
                  return null;
               }

             var52 = Material.NETHERITE_PICKAXE;
               break label235;
            case 97038:
               if (!type.equals("axe")) {
                  return null;
               }
               break;
            case 64934800:
               if (!type.equals("booster")) {
                  return null;
               }

             var52 = Material.POTION;
               break label235;
            case 1978307196:
               if (!type.equals("sellaxe")) {
                  return null;
               }
               break;
            default:
               return null;
         }

       var52 = Material.NETHERITE_AXE;
      }

      Material material;
      ConfigurationSection section;
      label258: {
         material = var52;
         section = plugin.getMainConfig().getConfig().getConfigurationSection("AMETHYST-TOOLS." + configKey);
         if (section != null) {
            var10000 = section.getString("NAME");
            if (var10000 != null) {
               break label258;
            }
         }

         switch (type) {
            case "bucket":
               var10000 = "&#A303F9ᴀᴍᴇᴛʜʏѕᴛ ʙᴜᴄᴋᴇᴛ";
               break label258;
            case "shovel":
               var10000 = "&#A303F9ᴀᴍᴇᴛʜʏѕᴛ ѕʜᴏᴠᴇʟ";
               break label258;
            case "pickaxe":
               var10000 = "&#A303F9ᴀᴍᴇᴛʜʏѕᴛ ᴅʀɪʟʟ";
               break label258;
            case "axe":
               var10000 = "&#A303F9ᴀᴍᴇᴛʜʏѕᴛ ᴛʀᴇᴇ ᴄʜᴏᴘᴘᴇʀ";
               break label258;
            case "booster":
               var10000 = "&#A303F9ѕʜᴀʀᴅ ʙᴏᴏѕᴛᴇʀ";
               break label258;
            case "sellaxe":
               var10000 = "&#A303F9ᴀᴍᴇᴛʜʏѕᴛ ѕᴇʟʟ ᴀxᴇ";
               break label258;
         }

         var10000 = "";
      }

      String name;
      label259: {
         name = var10000;
         int boosterMultiplier = plugin.getMainConfig().getConfig().getInt("SHARDS.BOOSTER-MULTIPLIER", 4);
         if (section != null) {
          var54 = section.getStringList("LORE");
            if (var54 != null) {
               break label259;
            }
         }

         switch (type) {
            case "bucket":
               String[] it = new String[]{"&7Drains 27 Water At Once", "&8Self Destruct", "&8{time}"};
             var54 = CollectionsKt.listOf(it);
               break label259;
            case "shovel":
               String[] it_521 = new String[]{"&79 Blocks Per Break", "&8Self Destruct", "&8{time}"};
             var54 = CollectionsKt.listOf(it_521);
               break label259;
            case "pickaxe":
               String[] it_525 = new String[]{"&79 Blocks Per Break", "&8Self Destruct", "&8{time}"};
             var54 = CollectionsKt.listOf(it_525);
               break label259;
            case "axe":
               String[] it_529 = new String[]{"&7Breaks Trees Instantly", "&8Self Destruct", "&8{time}"};
             var54 = CollectionsKt.listOf(it_529);
               break label259;
            case "booster":
               String[] it_533 = new String[]{"&7" + boosterMultiplier + "x Shard Production for 24 hours", "&8Self Destruct", "&8{time}"};
             var54 = CollectionsKt.listOf(it_533);
               break label259;
            case "sellaxe":
               String[] it_537 = new String[]{"&7Instantly Sells All Items in A Chest", "&8Self Destruct", "&8{time}"};
             var54 = CollectionsKt.listOf(it_537);
               break label259;
         }

       var54 = CollectionsKt.emptyList();
      }

      List lore = var54;
      List enchantStrings = section != null ? section.getStringList("ENCHANTMENTS") : null;
      List enchantments = (List)(new ArrayList());
      if (enchantStrings != null) {
         for(String enchStr : (Iterable<String>)(Iterable)enchantStrings) {
            Intrinsics.checkNotNull(enchStr);
            CharSequence var55 = (CharSequence)enchStr;
            String[] enchName_arr551 = new String[]{":"};
            String enchName;
            List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var55, enchName_arr551, false, 0, 6, (Object)null);
            if (parts.size() == 2) {
               String var56 = ((String)parts.get(0)).toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var56, "toUpperCase(...)");
               enchName = var56;
               Integer var57 = StringsKt.toIntOrNull((String)parts.get(1));
               int level = var57 != null ? var57 : 1;
               Enchantment enchantment = this.getEnchantment(enchName);
               if (enchantment != null) {
                  enchantments.add(TuplesKt.to(enchantment, level));
               }
            }
         }
      } else {
         label260: {
            Enchantment efficiency = this.getEnchantment("EFFICIENCY");
            Enchantment unbreaking = this.getEnchantment("UNBREAKING");
            Enchantment mending = this.getEnchantment("MENDING");
            Enchantment silkTouch = this.getEnchantment("SILK_TOUCH");
            switch (type.hashCode()) {
               case -903145309:
                  if (!type.equals("shovel")) {
                     break label260;
                  }
                  break;
               case -578028723:
                  if (!type.equals("pickaxe")) {
                     break label260;
                  }
                  break;
               case 97038:
                  if (type.equals("axe")) {
                     if (mending != null) {
                        int var43 = 0;
                        enchantments.add(TuplesKt.to(mending, 1));
                     }

                     if (efficiency != null) {
                        int var44 = 0;
                        enchantments.add(TuplesKt.to(efficiency, 5));
                     }

                     if (unbreaking != null) {
                        int var45 = 0;
                        enchantments.add(TuplesKt.to(unbreaking, 3));
                     }

                     if (silkTouch != null) {
                        int var46 = 0;
                        enchantments.add(TuplesKt.to(silkTouch, 1));
                     }
                  }
                  break label260;
               case 1978307196:
                  if (type.equals("sellaxe")) {
                     if (efficiency != null) {
                        int var21 = 0;
                        enchantments.add(TuplesKt.to(efficiency, 5));
                     }

                     if (unbreaking != null) {
                        int var41 = 0;
                        enchantments.add(TuplesKt.to(unbreaking, 3));
                     }

                     if (mending != null) {
                        int var42 = 0;
                        enchantments.add(TuplesKt.to(mending, 1));
                     }
                  }
               default:
                  break label260;
            }

            if (mending != null) {
               int var47 = 0;
               enchantments.add(TuplesKt.to(mending, 1));
            }

            if (efficiency != null) {
               int var48 = 0;
               enchantments.add(TuplesKt.to(efficiency, 5));
            }

            if (unbreaking != null) {
               int var49 = 0;
               enchantments.add(TuplesKt.to(unbreaking, 3));
            }
         }
      }

      Iterable $this$map$iv = (Iterable)lore;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String it = (String)item$iv$iv;
         int var23 = 0;
         Intrinsics.checkNotNull(it);
         destination$iv$iv.add(com.zuq3r.core.economy.utils.KtDefaults.replace$default(it, "{time}", timeString, false, 4, (Object)null));
      }

      List finalLore = (List)destination$iv$iv;
      return this.buildAmethyst(material, name, enchantments, finalLore, expirationTime, type);
   }

   private final Enchantment getEnchantment(String name) {
      Pair[] var3 = new Pair[4];
      String[] var4 = new String[]{"DIG_SPEED", "EFFICIENCY"};
      var3[0] = TuplesKt.to("EFFICIENCY", CollectionsKt.listOf(var4));
      var4 = new String[]{"DURABILITY", "UNBREAKING"};
      var3[1] = TuplesKt.to("UNBREAKING", CollectionsKt.listOf(var4));
      var3[2] = TuplesKt.to("MENDING", CollectionsKt.listOf("MENDING"));
      var3[3] = TuplesKt.to("SILK_TOUCH", CollectionsKt.listOf("SILK_TOUCH"));
      Map legacyMap = MapsKt.mapOf(var3);
      List var10000 = (List)legacyMap.get(name);
      if (var10000 == null) {
         var10000 = CollectionsKt.listOf(name);
      }

      for(String searchName : (Iterable<String>)(Iterable)var10000) {
         Enchantment ench = Enchantment.getByName(searchName);
         if (ench != null) {
            return ench;
         }

         try {
            String var13 = searchName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var13, "toLowerCase(...)");
            NamespacedKey var14 = NamespacedKey.minecraft(var13);
            Intrinsics.checkNotNullExpressionValue(var14, "minecraft(...)");
            NamespacedKey key = var14;
            Enchantment registryEnch = (Enchantment)Registry.ENCHANTMENT.get(key);
            if (registryEnch != null) {
               return registryEnch;
            }
         } catch (Exception var9) {
         }
      }

      return null;
   }

   private final ItemStack buildAmethyst(Material material, String name, List<? extends Pair<? extends Enchantment, Integer>> enchantments, List<String> lore, long expirationTime, String type) {
      ItemBuilder itemBuilder = (new ItemBuilder(material)).name(name);
      Iterable $this$forEach$iv = (Iterable)enchantments;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Pair var13 = (Pair)element$iv;
         int var14 = 0;
         Enchantment ench = (Enchantment)var13.component1();
         int lvl = ((Number)var13.component2()).intValue();
         itemBuilder.enchant(ench, lvl);
      }

      Collection $this$toTypedArray$iv = (Collection)lore;
      int $i$f$toTypedArray = 0;
      String[] item = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      itemBuilder.addLore((String[])Arrays.copyOf(item, item.length));
      ItemStack item_714 = itemBuilder.build();
      ItemMeta var10000 = item_714.getItemMeta();
      Intrinsics.checkNotNull(var10000);
      ItemMeta meta = var10000;
      meta.getPersistentDataContainer().set(expirationKey, PersistentDataType.LONG, expirationTime);
      PersistentDataContainer var22 = meta.getPersistentDataContainer();
      NamespacedKey var10001 = toolTypeKey;
      PersistentDataType var10002 = PersistentDataType.STRING;
      String var10003 = type.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10003, "toLowerCase(...)");
      var22.set(var10001, var10002, var10003);
      item_714.setItemMeta(meta);
      return item_714;
   }

   public final long parseTimeToMillis(@NotNull String input) {
      long var11 = null;
      String var10 = null;
      Intrinsics.checkNotNullParameter(input, "input");
      Regex regex = new Regex("(\\d+)([smhd])");
      String var10001 = input.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
      Sequence matches = com.zuq3r.core.economy.utils.KtDefaults.findAll$default(regex, (CharSequence)var10001, 0, 2, (Object)null);
      if (!SequencesKt.any(matches)) {
         return 86400000L;
      } else {
         long totalMillis = 0L;

         for(MatchResult match : (Iterable<MatchResult>)(() -> matches.iterator())) {
            label41: {
               long amount = Long.parseLong((String)match.getGroupValues().get(1));
               switch (var10) {
                  case "d":
                   var11 = amount * (long)24 * (long)60 * (long)60 * 1000L;
                     break label41;
                  case "h":
                   var11 = amount * (long)60 * (long)60 * 1000L;
                     break label41;
                  case "m":
                   var11 = amount * (long)60 * 1000L;
                     break label41;
                  case "s":
                   var11 = amount * 1000L;
                     break label41;
               }

             var11 = 0L;
            }

            totalMillis += var11;
         }

         return totalMillis == 0L ? 86400000L : totalMillis;
      }
   }

   @NotNull
   public final String formatInitialTime(long durationMillis) {
      long totalMinutes = durationMillis / (long)1000 / (long)60;
      int days = (int)(totalMinutes / (long)1440);
      int hours = (int)(totalMinutes % (long)1440 / (long)60);
      int minutes = (int)(totalMinutes % (long)60);
      return days > 0 ? days + "d " + hours + "h " + minutes + "m" : (hours > 0 ? hours + "h " + minutes + "m" : (minutes > 0 ? minutes + "m" : "0m"));
   }

   public final void checkPlayerInventory(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      PlayerInventory var10000 = player.getInventory();
      Intrinsics.checkNotNullExpressionValue(var10000, "getInventory(...)");
      PlayerInventory inventory = var10000;
      boolean hasExpiredItems = false;
      int slot = 0;

      for(int var5 = inventory.getSize(); slot < var5; ++slot) {
         ItemStack item = inventory.getItem(slot);
         if (item != null && this.isAmethystTool(item) && !this.checkAndUpdateItem(player, item, slot)) {
            hasExpiredItems = true;
         }
      }

      this.checkEnderChest(player);
      if (hasExpiredItems) {
         player.sendMessage(CC.INSTANCE.translate("&cOne or more of your Amethyst tools have expired!"));
      }

   }

   public final void checkEnderChest(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Inventory var10000 = player.getEnderChest();
      Intrinsics.checkNotNullExpressionValue(var10000, "getEnderChest(...)");
      Inventory enderChest = var10000;
      boolean hasExpiredItems = false;
      int slot = 0;

      for(int var5 = enderChest.getSize(); slot < var5; ++slot) {
         ItemStack item = enderChest.getItem(slot);
         if (item != null && this.isAmethystTool(item) && !this.updateAmethystToolTime(item)) {
            enderChest.setItem(slot, new ItemStack(Material.AIR));
            hasExpiredItems = true;
         }
      }

      if (hasExpiredItems) {
         player.sendMessage(CC.INSTANCE.translate("&cSome Amethyst tools in your enderchest have expired!"));
      }

   }

   public final boolean checkAndUpdateItem(@NotNull Player player, @NotNull ItemStack item, int slot) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(item, "item");
      if (!this.updateAmethystToolTime(item)) {
         player.getInventory().setItem(slot, new ItemStack(Material.AIR));
         SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "amethyst.expired", Sound.ENTITY_ITEM_BREAK, 0.0F, 0.0F, 24, (Object)null);
         return false;
      } else {
         return true;
      }
   }

   public final boolean isAmethystTool(@NotNull ItemStack item) {
      Intrinsics.checkNotNullParameter(item, "item");
      ItemMeta var10000 = item.getItemMeta();
      if (var10000 == null) {
         return false;
      } else {
         ItemMeta meta = var10000;
         return meta.getPersistentDataContainer().has(expirationKey, PersistentDataType.LONG);
      }
   }

   public final boolean updateAmethystToolTime(@NotNull ItemStack item) {
      int var30 = 0;
      int var33 = 0;
      Intrinsics.checkNotNullParameter(item, "item");
      ItemMeta var10000 = item.getItemMeta();
      if (var10000 == null) {
         return false;
      } else {
         ItemMeta meta = var10000;
         Long var27 = (Long)meta.getPersistentDataContainer().get(expirationKey, PersistentDataType.LONG);
         if (var27 != null) {
            long expirationTimestamp = var27;
            long currentTime = System.currentTimeMillis();
            if (currentTime >= expirationTimestamp) {
               return false;
            } else {
               List var28 = meta.getLore();
               if (var28 != null) {
                  var28 = CollectionsKt.toMutableList((Collection)var28);
                  if (var28 != null) {
                     List lore = var28;
                     long timeRemaining = expirationTimestamp - currentTime;
                     String timeString = this.formatDonutSMPTime(timeRemaining);
                     Regex timePattern = new Regex(".*(?:(\\d+d\\s+)?(\\d+h\\s+)?(\\d+m)|\\{time\\}).*");
                     int $i$f$indexOfLast = 0;
                     ListIterator iterator$iv = lore.listIterator(lore.size());

                     while(true) {
                        if (iterator$iv.hasPrevious()) {
                           String it = (String)iterator$iv.previous();
                           int var17 = 0;
                           DrillUtils var10001 = INSTANCE;
                           Intrinsics.checkNotNull(it);
                           if (!timePattern.matches((CharSequence)var10001.stripColor(it))) {
                              continue;
                           }

                         var30 = iterator$iv.nextIndex();
                           break;
                        }

                      var30 = -1;
                        break;
                     }

                     int timeIndex = var30;
                     if (timeIndex != -1) {
                        String originalLine = (String)lore.get(timeIndex);
                        Intrinsics.checkNotNull(originalLine);
                        String colorCode = this.getFirstColorCode(originalLine);
                        lore.set(timeIndex, colorCode + timeString);
                        meta.setLore(lore);
                        item.setItemMeta(meta);
                     } else {
                        int $i$f$indexOfFirst = 0;
                        int index$iv = 0;
                        Iterator var26 = lore.iterator();

                        while(true) {
                           if (!var26.hasNext()) {
                            var33 = -1;
                              break;
                           }

                           Object item$iv = var26.next();
                           String it = (String)item$iv;
                           int var20 = 0;
                           DrillUtils var31 = INSTANCE;
                           Intrinsics.checkNotNull(it);
                           String var32 = var31.stripColor(it).toLowerCase(Locale.ROOT);
                           Intrinsics.checkNotNullExpressionValue(var32, "toLowerCase(...)");
                           String stripped = var32;
                           if (com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)stripped, (CharSequence)"self destruct", false, 2, (Object)null) || com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)stripped, (CharSequence)"tự hủy", false, 2, (Object)null) || com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)stripped, (CharSequence)"destrucción", false, 2, (Object)null)) {
                            var33 = index$iv;
                              break;
                           }

                           ++index$iv;
                        }

                        int markerLineIndex = var33;
                        if (markerLineIndex != -1 && markerLineIndex + 1 < lore.size()) {
                           lore.set(markerLineIndex + 1, "§8" + timeString);
                           meta.setLore(lore);
                           item.setItemMeta(meta);
                        }
                     }

                     return true;
                  }
               }

               return true;
            }
         } else {
            return false;
         }
      }
   }

   private final String getFirstColorCode(String input) {
      Regex regex = new Regex("§[0-9a-fk-orA-FK-OR]|§x(§[A-Fa-f0-9]){6}");
      MatchResult var10000 = com.zuq3r.core.economy.utils.KtDefaults.find$default(regex, (CharSequence)input, 0, 2, (Object)null);
      String var3;
      if (var10000 != null) {
         var3 = var10000.getValue();
         if (var3 != null) {
            return var3;
         }
      }

      var3 = "§8";
      return var3;
   }

   @NotNull
   public final String formatDonutSMPTime(long milliseconds) {
      long totalSeconds = milliseconds / (long)1000;
      long totalMinutes = totalSeconds / (long)60;
      long totalHours = totalMinutes / (long)60;
      long days = totalHours / (long)24;
      long hours = totalHours % (long)24;
      long minutes = totalMinutes % (long)60;
      return days > 0L ? days + "d " + hours + "h " + minutes + "m" : (hours > 0L ? hours + "h " + minutes + "m" : (minutes > 0L ? minutes + "m" : "0m"));
   }

   public final boolean checkSpecificTool(@NotNull Player player, @NotNull ItemStack item) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(item, "item");
      if (!this.isAmethystTool(item)) {
         return true;
      } else if (!this.updateAmethystToolTime(item)) {
         SoundUtils.playSound$default(SoundUtils.INSTANCE, player, "amethyst.expired", Sound.ENTITY_ITEM_BREAK, 0.0F, 0.0F, 24, (Object)null);
         player.sendMessage(CC.INSTANCE.translate("&cYour Amethyst tool has expired."));
         return false;
      } else {
         return true;
      }
   }

   static {
      plugin = EconomyPlugin.Companion.getINSTANCE();
      NamespacedKey var10000 = NamespacedKey.minecraft("amethyst_expiration");
      Intrinsics.checkNotNullExpressionValue(var10000, "minecraft(...)");
      expirationKey = var10000;
      var10000 = NamespacedKey.minecraft("amethyst_tool_type");
      Intrinsics.checkNotNullExpressionValue(var10000, "minecraft(...)");
      toolTypeKey = var10000;
   }
}
