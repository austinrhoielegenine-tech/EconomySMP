package com.zuq3r.core.economy.ui.profile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KMutableProperty0;
import kotlin.text.StringsKt;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProfileSettings;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.Utilities;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\nH\u0016¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/ui/profile/ProfileSettingsMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "createSettingsButton", "section", "Lorg/bukkit/configuration/ConfigurationSection;", "property", "Lkotlin/reflect/KMutableProperty0;", "", "command", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nProfileSettingsMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileSettingsMenu.kt\ncom/zuq3r/core/economy/ui/profile/ProfileSettingsMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1869#2,2:126\n*S KotlinDebug\n*F\n+ 1 ProfileSettingsMenu.kt\ncom/zuq3r/core/economy/ui/profile/ProfileSettingsMenu\n*L\n57#1:126,2\n*E\n"})
public final class ProfileSettingsMenu extends Menu {
   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("SETTINGS-MENU.TITLE", "&8ѕᴇᴛᴛɪɴɢѕ");
      if (var10000 == null) {
         var10000 = "&8ѕᴇᴛᴛɪɴɢѕ";
      }

      String title = var10000;
      return CC.INSTANCE.translate(Utilities.INSTANCE.processPlaceholders(player, title));
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
      UUID var10001 = player.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Profile var18 = var10000.getProfile(var10001);
      if (var18 == null) {
         return buttons;
      } else {
         Profile profile = var18;
         Pair[] var5 = new Pair[]{TuplesKt.to("PAY_ALERTS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getPayAlerts();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setPayAlerts((Boolean)value);
            }
         }), TuplesKt.to("HOTBAR_MESSAGES", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getHotbarMessages();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setHotbarMessages((Boolean)value);
            }
         }), TuplesKt.to("CLEAR_ENTITIES_MESSAGES", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getClearEntitiesMessages();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setClearEntitiesMessages((Boolean)value);
            }
         }), TuplesKt.to("BOUNTY_ALERTS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getBountyAlerts();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setBountyAlerts((Boolean)value);
            }
         }), TuplesKt.to("CHAINMAIL_ON_RESPAWN", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getChainmailOnRespawn();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setChainmailOnRespawn((Boolean)value);
            }
         }), TuplesKt.to("SCOREBOARD_VISIBILITY", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getShowScoreboard();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setShowScoreboard((Boolean)value);
            }
         }), TuplesKt.to("TPA_CONFIRM_MENUS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getTpaConfirmMenus();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setTpaConfirmMenus((Boolean)value);
            }
         }), TuplesKt.to("LUNAR_TEAMMATES", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getLunarTeammates();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setLunarTeammates((Boolean)value);
            }
         }), TuplesKt.to("TPA_REQUESTS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getTpaRequests();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setTpaRequests((Boolean)value);
            }
         }), TuplesKt.to("TPA_HERE_REQUESTS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getTpaHereRequests();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setTpaHereRequests((Boolean)value);
            }
         }), TuplesKt.to("TEAM_INVITES", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getTeamInvites();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setTeamInvites((Boolean)value);
            }
         }), TuplesKt.to("PAYMENTS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getPayments();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setPayments((Boolean)value);
            }
         }), TuplesKt.to("TEAM_CHAT", new com.zuq3r.core.economy.utils.MutableProp(profile) {
            public Object get() {
               return ((Profile)this.receiver).getTeamChat();
            }

            public void set(Object value) {
               ((Profile)this.receiver).setTeamChat((Boolean)value);
            }
         }), TuplesKt.to("DISABLE_MOB_SPAWN", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getDisableMobSpawn();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setDisableMobSpawn((Boolean)value);
            }
         }), TuplesKt.to("DISABLE_PHANTOM_SPAWN", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getDisablePhantomSpawn();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setDisablePhantomSpawn((Boolean)value);
            }
         }), TuplesKt.to("PAY_CONFIRM_MENUS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getPayConfirmMenus();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setPayConfirmMenus((Boolean)value);
            }
         }), TuplesKt.to("TP_AUTO", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getTpAuto();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setTpAuto((Boolean)value);
            }
         }), TuplesKt.to("TOTEM_PARTICLES", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getTotemParticles();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setTotemParticles((Boolean)value);
            }
         }), TuplesKt.to("FAST_CRYSTALS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getFastCrystals();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setFastCrystals((Boolean)value);
            }
         }), TuplesKt.to("WORTH_DISPLAY", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getWorthDisplay();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setWorthDisplay((Boolean)value);
            }
         }), TuplesKt.to("NIGHT_VISION", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getNightVision();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setNightVision((Boolean)value);
            }
         }), TuplesKt.to("DESTROY_PEARL_ON_DEATH", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getDestroyPearlOnDeath();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setDestroyPearlOnDeath((Boolean)value);
            }
         }), TuplesKt.to("RANDOMIZED_COORDS", new com.zuq3r.core.economy.utils.MutableProp(profile.getSettings()) {
            public Object get() {
               return ((ProfileSettings)this.receiver).getRandomizedCoords();
            }

            public void set(Object value) {
               ((ProfileSettings)this.receiver).setRandomizedCoords((Boolean)value);
            }
         })};
         Map settingsMap = MapsKt.mapOf(var5);
         ConfigurationSection var19 = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("SETTINGS-MENU.BUTTONS");
         if (var19 != null) {
            ConfigurationSection buttonsSection = var19;
            int var7 = 0;
            Set var20 = buttonsSection.getKeys(false);
            Intrinsics.checkNotNullExpressionValue(var20, "getKeys(...)");
            Iterable $this$forEach$iv = (Iterable)var20;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               String buttonKey = (String)element$iv;
               int var13 = 0;
               ConfigurationSection var21 = buttonsSection.getConfigurationSection(buttonKey);
               if (var21 != null) {
                  ConfigurationSection buttonSection = var21;
                  int slot = buttonSection.getInt("SLOT", -1);
                  if (0 <= slot ? slot < this.getSize() : false) {
                     KMutableProperty0 property = (KMutableProperty0)settingsMap.get(buttonKey);
                     String var22 = buttonSection.getString("COMMAND");
                     if (var22 == null) {
                        var22 = "";
                     }

                     String command = var22;
                     buttons.put(slot, this.createSettingsButton(buttonSection, property, command));
                  }
               }
            }
         }

         return buttons;
      }
   }

   private final Button createSettingsButton(final ConfigurationSection section, final KMutableProperty0<Boolean> property, final String command) {
      return new Button() {
         public ItemStack getButtonItem(Player player) {
            Intrinsics.checkNotNullParameter(player, "player");
            KMutableProperty0 var10000 = property;
            String var20;
            if (var10000 != null) {
               KMutableProperty0 it = var10000;
               int var7 = 0;
               var20 = (Boolean)it.get() ? "&a&lᴏɴ" : "&c&lᴏꜰꜰ";
            } else {
               var20 = "&7&lᴜɴᴋɴᴏᴡɴ";
            }

            String status = var20;
            var20 = section.getString("DISPLAY-NAME", "&7Undefined");
            Intrinsics.checkNotNull(var20);
            String displayName = var20;
            String processedDisplayName = com.zuq3r.core.economy.utils.KtDefaults.replace$default(Utilities.INSTANCE.processPlaceholders(player, displayName), "{status}", status, false, 4, (Object)null);
            List var22;
            if (section.isList("LORE")) {
               var22 = section.getStringList("LORE");
               Intrinsics.checkNotNullExpressionValue(var22, "getStringList(...)");
            } else if (section.isString("LORE")) {
               label37: {
                  String var23 = section.getString("LORE");
                  if (var23 != null) {
                     String it = var23;
                     int var10 = 0;
                     var22 = CollectionsKt.listOf(it);
                     if (var22 != null) {
                        break label37;
                     }
                  }

                  var22 = CollectionsKt.emptyList();
               }
            } else {
               var22 = CollectionsKt.emptyList();
            }

            List rawLore = var22;
            Iterable $this$map$iv = (Iterable)rawLore;
            int $i$f$map = 0;
            Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
            int $i$f$mapTo = 0;

            for(Object item$iv$iv : $this$map$iv) {
               String line = (String)item$iv$iv;
               int var15 = 0;
               CC var24 = CC.INSTANCE;
               Utilities var10001 = Utilities.INSTANCE;
               Intrinsics.checkNotNull(line);
               destination$iv$iv.add(var24.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10001.processPlaceholders(player, line), "{status}", status, false, 4, (Object)null)));
            }

            List lore = (List)destination$iv$iv;
            ItemBuilder var25;
            String var10002 = section.getString("MATERIAL");
            Intrinsics.checkNotNull(var10002);
            Material var26 = Material.matchMaterial(var10002);
            if (var26 == null) {
               var26 = Material.STONE;
            }

            var25 = new ItemBuilder(var26);
            return var25.name(CC.INSTANCE.translate(processedDisplayName)).lore(lore).removeFlags().build();
         }

         public void clicked(Player player, int slot, ClickType clickType, int hotbarSlot) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            if (property != null) {
               boolean newValue = !(Boolean)property.get();
               property.set(newValue);
               if (Intrinsics.areEqual(property.getName(), "randomizedCoords")) {
                  player.kick(Component.text(CC.INSTANCE.translate("&cThe setting has been changed. Please rejoin,")));
                  return;
               }
            } else if (!StringsKt.isBlank((CharSequence)command)) {
               player.performCommand(command);
            }

            SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
         }

         public boolean shouldUpdate(Player player, ClickType clickType) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            return true;
         }
      };
   }

   public int getSize() {
      return this.getPlugin().getMenusConfig().getConfig().getInt("SETTINGS-MENU.SIZE", 45);
   }
}
