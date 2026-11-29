package com.zuq3r.core.economy.ui.team;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.data.team.TeamPermission;
import com.zuq3r.core.economy.managers.TeamManager;
import com.zuq3r.core.economy.ui.team.sub.ConfirmKickMemberMenu;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.SoundUtils;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002JL\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J,\u0010!\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J$\u0010\"\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010\u0019\u001a\u00020\u000fH\u0002J\u001a\u0010#\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010%\u001a\u00020\u0013H\u0002J\u0010\u0010&\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0002J.\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0(2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0002J\b\u0010+\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"},
   d2 = {"Lcom/zuq3r/core/economy/ui/team/TeamEditMemberMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "member", "Lorg/bukkit/OfflinePlayer;", "<init>", "(Lorg/bukkit/OfflinePlayer;)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "createPlaceholderButton", "material", "Lorg/bukkit/Material;", "addPermissionButton", "", "buttons", "", "configKey", "defaultSlot", "permission", "", "defaultMaterial", "team", "Lcom/zuq3r/core/economy/data/team/Team;", "teamPermission", "Lcom/zuq3r/core/economy/data/team/TeamPermission;", "addKickButton", "addBackButton", "getMaterial", "materialName", "default", "getDefaultTitle", "getDefaultLore", "", "onState", "offState", "getSize", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamEditMemberMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamEditMemberMenu.kt\ncom/zuq3r/core/economy/ui/team/TeamEditMemberMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n1563#2:242\n1634#2,3:243\n1563#2:246\n1634#2,3:247\n*S KotlinDebug\n*F\n+ 1 TeamEditMemberMenu.kt\ncom/zuq3r/core/economy/ui/team/TeamEditMemberMenu\n*L\n94#1:242\n94#1:243,3\n129#1:246\n129#1:247,3\n*E\n"})
public final class TeamEditMemberMenu extends Menu {
   @NotNull
   private final OfflinePlayer member;
   @Nullable
   private final ConfigurationSection config;

   public TeamEditMemberMenu(@NotNull OfflinePlayer member) {
      Intrinsics.checkNotNullParameter(member, "member");
      super();
      this.member = member;
      this.config = this.getPlugin().getMenusConfig().getConfig().getConfigurationSection("TEAM-MENUS.TEAM-EDIT-MEMBER");
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      ConfigurationSection var10000 = this.config;
      String var3;
      if (var10000 != null) {
         var3 = var10000.getString("TITLE", "&8ᴇᴅɪᴛ {player}");
         if (var3 != null) {
            String var10002 = this.member.getName();
            if (var10002 == null) {
               var10002 = "Unknown";
            }

            var3 = StringsKt.replace$default(var3, "{player}", var10002, false, 4, (Object)null);
            if (var3 != null) {
               return var3;
            }
         }
      }

      var3 = "&8ᴇᴅɪᴛ " + this.member.getName();
      return var3;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      TeamManager var10000 = this.getPlugin().getManagerHandler().getTeamManager();
      UUID var10001 = this.member.getUniqueId();
      Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
      Team var12 = var10000.getTeam(var10001);
      if (var12 == null) {
         return buttons;
      } else {
         Team team = var12;
         var10001 = this.member.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         boolean editHome = team.getPermission(var10001, TeamPermission.EDIT_HOME);
         var10001 = this.member.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         boolean manageTeammates = team.getPermission(var10001, TeamPermission.EDIT_TEAMMATES);
         var10001 = this.member.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         boolean editPvp = team.getPermission(var10001, TeamPermission.EDIT_PVP);
         var10001 = this.member.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         boolean editVisitHome = team.getPermission(var10001, TeamPermission.EDIT_VISIT_HOME);
         var10001 = this.member.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         boolean teamChat = team.getPermission(var10001, TeamPermission.SPEAK_CHAT);
         ConfigurationSection var13 = this.config;
         if (var13 != null ? var13.getBoolean("PLACEHOLDER", false) : false) {
            Material placeholderMaterial = this.getMaterial(this.config.getString("PLACEHOLDER-MATERIAL"), Material.BLACK_STAINED_GLASS_PANE);
            int i = 0;

            for(int var11 = this.getSize(); i < var11; ++i) {
               buttons.put(i, this.createPlaceholderButton(placeholderMaterial));
            }
         }

         this.addPermissionButton(buttons, "EDIT-HOME-BUTTON", 10, editHome, Material.WHITE_BANNER, team, TeamPermission.EDIT_HOME);
         this.addKickButton(buttons, 11, player);
         this.addPermissionButton(buttons, "MANAGE-TEAMMATES-BUTTON", 12, manageTeammates, Material.IRON_HELMET, team, TeamPermission.EDIT_TEAMMATES);
         this.addPermissionButton(buttons, "PVP-BUTTON", 13, editPvp, Material.IRON_SWORD, team, TeamPermission.EDIT_PVP);
         this.addPermissionButton(buttons, "VISIT-HOME-BUTTON", 14, editVisitHome, Material.ENDER_PEARL, team, TeamPermission.EDIT_VISIT_HOME);
         this.addPermissionButton(buttons, "TEAM-CHAT-BUTTON", 15, teamChat, Material.FEATHER, team, TeamPermission.SPEAK_CHAT);
         this.addBackButton(buttons, 18);
         return buttons;
      }
   }

   private final Button createPlaceholderButton(final Material material) {
      return new Button() {
         public ItemStack getButtonItem(Player player) {
            Intrinsics.checkNotNullParameter(player, "player");
            return (new ItemBuilder(material)).name(" ").build();
         }

         public void clicked(Player player, ClickType clickType) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(clickType, "clickType");
         }
      };
   }

   private final void addPermissionButton(Map<Integer, Button> buttons, String configKey, int defaultSlot, boolean permission, Material defaultMaterial, Team team, TeamPermission teamPermission) {
      ConfigurationSection buttonConfig;
      int slot;
      Material material;
      String var28;
      label82: {
         ConfigurationSection var10000 = this.config;
         buttonConfig = var10000 != null ? var10000.getConfigurationSection(configKey) : null;
         slot = buttonConfig != null ? buttonConfig.getInt("SLOT", defaultSlot) : defaultSlot;
         material = this.getMaterial(buttonConfig != null ? buttonConfig.getString("MATERIAL") : null, defaultMaterial);
         if (buttonConfig != null) {
            var28 = buttonConfig.getString("TITLE");
            if (var28 != null) {
               break label82;
            }
         }

         var28 = this.getDefaultTitle(configKey);
      }

      String title;
      label77: {
         title = var28;
         if (buttonConfig != null) {
            var28 = buttonConfig.getString("ON-STATE", "&a&lON");
            if (var28 != null) {
               break label77;
            }
         }

         var28 = "&a&lON";
      }

      String onState;
      label72: {
         onState = var28;
         if (buttonConfig != null) {
            var28 = buttonConfig.getString("OFF-STATE", "&c&lOFF");
            if (var28 != null) {
               break label72;
            }
         }

         var28 = "&c&lOFF";
      }

      String offState = var28;
      List loreConfig = buttonConfig != null ? buttonConfig.getStringList("LORE") : null;
      Collection var16 = (Collection)loreConfig;
      List var31;
      if (var16 == null || var16.isEmpty()) {
         var31 = this.getDefaultLore(configKey, permission, onState, offState);
      } else {
         Iterable $this$map$iv = (Iterable)loreConfig;
         int $i$f$map = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
         int $i$f$mapTo = 0;

         for(Object item$iv$iv : $this$map$iv) {
            String line = (String)item$iv$iv;
            int var24 = 0;
            Intrinsics.checkNotNull(line);
            String var10002 = this.member.getName();
            if (var10002 == null) {
               var10002 = "Unknown";
            }

            destination$iv$iv.add(StringsKt.replace$default(StringsKt.replace$default(line, "{player}", var10002, false, 4, (Object)null), "{state}", permission ? onState : offState, false, 4, (Object)null));
         }

         var31 = (List)destination$iv$iv;
      }

      List lore = var31;
      Integer var27 = slot;
      TeamEditButton var32 = new TeamEditButton;
      String var10004 = this.member.getName();
      if (var10004 == null) {
         var10004 = "Unknown";
      }

      var32.<init>(StringsKt.replace$default(title, "{player}", var10004, false, 4, (Object)null), lore, material, false, TeamEditMemberMenu::addPermissionButton$lambda$1, 8, (DefaultConstructorMarker)null);
      TeamEditButton $this$mapTo$iv$iv = var32;
      buttons.put(var27, $this$mapTo$iv$iv);
   }

   private final void addKickButton(Map<Integer, Button> buttons, int defaultSlot, Player player) {
      ConfigurationSection buttonConfig;
      int slot;
      Material material;
      String var22;
      label63: {
         ConfigurationSection var10000 = this.config;
         buttonConfig = var10000 != null ? var10000.getConfigurationSection("KICK-BUTTON") : null;
         slot = buttonConfig != null ? buttonConfig.getInt("SLOT", defaultSlot) : defaultSlot;
         material = this.getMaterial(buttonConfig != null ? buttonConfig.getString("MATERIAL") : null, Material.OAK_DOOR);
         if (buttonConfig != null) {
            String var21 = buttonConfig.getString("TITLE", "&#6BF18Dᴋɪᴄᴋ");
            if (var21 != null) {
               String var10002 = this.member.getName();
               if (var10002 == null) {
                  var10002 = "Unknown";
               }

               var22 = StringsKt.replace$default(var21, "{player}", var10002, false, 4, (Object)null);
               if (var22 != null) {
                  break label63;
               }
            }
         }

         var22 = "&#6BF18Dᴋɪᴄᴋ";
      }

      String title = var22;
      List loreConfig = buttonConfig != null ? buttonConfig.getStringList("LORE") : null;
      Collection var10 = (Collection)loreConfig;
      List var23;
      if (var10 == null || var10.isEmpty()) {
         var23 = CollectionsKt.listOf("&fClick to kick " + this.member.getName());
      } else {
         Iterable $this$map$iv = (Iterable)loreConfig;
         int $i$f$map = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
         int $i$f$mapTo = 0;

         for(Object item$iv$iv : $this$map$iv) {
            String it = (String)item$iv$iv;
            int var18 = 0;
            Intrinsics.checkNotNull(it);
            String var24 = this.member.getName();
            if (var24 == null) {
               var24 = "Unknown";
            }

            destination$iv$iv.add(StringsKt.replace$default(it, "{player}", var24, false, 4, (Object)null));
         }

         var23 = (List)destination$iv$iv;
      }

      List lore = var23;
      buttons.put(slot, new TeamEditButton(title, lore, material, false, TeamEditMemberMenu::addKickButton$lambda$1));
   }

   private final void addBackButton(Map<Integer, Button> buttons, int defaultSlot) {
      ConfigurationSection buttonConfig;
      int slot;
      final Material material;
      String var9;
      label34: {
         ConfigurationSection var10000 = this.config;
         buttonConfig = var10000 != null ? var10000.getConfigurationSection("BACK-BUTTON") : null;
         slot = buttonConfig != null ? buttonConfig.getInt("SLOT", defaultSlot) : defaultSlot;
         material = this.getMaterial(buttonConfig != null ? buttonConfig.getString("MATERIAL") : null, Material.RED_STAINED_GLASS_PANE);
         if (buttonConfig != null) {
            var9 = buttonConfig.getString("TITLE", "&cʙᴀᴄᴋ");
            if (var9 != null) {
               break label34;
            }
         }

         var9 = "&cʙᴀᴄᴋ";
      }

      final String title = var9;
      List loreConfig = buttonConfig != null ? buttonConfig.getStringList("LORE") : null;
      List var10 = loreConfig;
      if (loreConfig == null) {
         var10 = CollectionsKt.listOf("&fClick to return");
      }

      final List lore = var10;
      buttons.put(slot, new Button() {
         public ItemStack getButtonItem(Player player) {
            Intrinsics.checkNotNullParameter(player, "player");
            return (new ItemBuilder(material)).name(title).lore(lore).build();
         }

         public void clicked(Player player, ClickType clickType) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            TeamManager var10000 = this.getPlugin().getManagerHandler().getTeamManager();
            UUID var10001 = TeamEditMemberMenu.this.member.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Team var4 = var10000.getTeam(var10001);
            if (var4 != null) {
               Team team = var4;
               (new TeamMenu(team)).openMenu(player);
               SoundUtils.INSTANCE.playSound(player, "menus.button-click", Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
            }
         }
      });
   }

   private final Material getMaterial(String materialName, Material default) {
      if (materialName == null) {
         return default;
      } else {
         Material var3;
         try {
            String var10000 = materialName.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
            var3 = Material.valueOf(var10000);
         } catch (IllegalArgumentException var5) {
            var3 = default;
         }

         return var3;
      }
   }

   private final String getDefaultTitle(String configKey) {
      String var10000;
      switch (configKey) {
         case "TEAM-CHAT-BUTTON":
            var10000 = "&#6BF18Dᴛᴇᴀᴍ ᴄʜᴀᴛ";
            return var10000;
         case "VISIT-HOME-BUTTON":
            var10000 = "&#6BF18Dᴠɪѕɪᴛ ᴛᴇᴀᴍ ʜᴏᴍᴇ";
            return var10000;
         case "EDIT-HOME-BUTTON":
            var10000 = "&#6BF18Dᴇᴅɪᴛ ʜᴏᴍᴇ";
            return var10000;
         case "MANAGE-TEAMMATES-BUTTON":
            var10000 = "&#6BF18Dᴍᴀɴᴀɢᴇ ᴛᴇᴀᴍᴍᴀᴛᴇѕ";
            return var10000;
         case "PVP-BUTTON":
            var10000 = "&#6BF18Dᴘᴠᴘ";
            return var10000;
      }

      var10000 = "&#6BF18D" + StringsKt.replace$default(configKey, "-BUTTON", "", false, 4, (Object)null);
      return var10000;
   }

   private final List<String> getDefaultLore(String configKey, boolean permission, String onState, String offState) {
      List var10000;
      switch (configKey) {
         case "TEAM-CHAT-BUTTON":
            String[] var10 = new String[2];
            String var14 = this.member.getName();
            var10[0] = "&fLet " + var14 + " speak in chat";
            var10[1] = "&fCurrently: " + (permission ? onState : offState);
            var10000 = CollectionsKt.listOf(var10);
            return var10000;
         case "VISIT-HOME-BUTTON":
            String[] var9 = new String[2];
            String var13 = this.member.getName();
            var9[0] = "&fLet " + var13 + " go to team home";
            var9[1] = "&fCurrently: " + (permission ? onState : offState);
            var10000 = CollectionsKt.listOf(var9);
            return var10000;
         case "EDIT-HOME-BUTTON":
            String[] var8 = new String[2];
            String var12 = this.member.getName();
            var8[0] = "&fLet " + var12 + " set and remove the team home";
            var8[1] = "&fCurrently: " + (permission ? onState : offState);
            var10000 = CollectionsKt.listOf(var8);
            return var10000;
         case "MANAGE-TEAMMATES-BUTTON":
            String[] var7 = new String[2];
            String var11 = this.member.getName();
            var7[0] = "&fLet " + var11 + " invite and kick teammates";
            var7[1] = "&fCurrently: " + (permission ? onState : offState);
            var10000 = CollectionsKt.listOf(var7);
            return var10000;
         case "PVP-BUTTON":
            String[] var6 = new String[2];
            String var10002 = this.member.getName();
            var6[0] = "&fLet " + var10002 + " turn on and off team pvp";
            var6[1] = "&fCurrently: " + (permission ? onState : offState);
            var10000 = CollectionsKt.listOf(var6);
            return var10000;
      }

      var10000 = CollectionsKt.listOf("&fCurrently: " + (permission ? onState : offState));
      return var10000;
   }

   public int getSize() {
      ConfigurationSection var10000 = this.config;
      return var10000 != null ? var10000.getInt("SIZE", 27) : 27;
   }

   private static final Unit addPermissionButton$lambda$1(boolean $permission, final Team $team, final TeamEditMemberMenu this$0, TeamPermission $teamPermission) {
      if ($permission) {
         UUID var10001 = this$0.member.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         $team.removePermission(var10001, $teamPermission);
      } else {
         UUID var4 = this$0.member.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var4, "getUniqueId(...)");
         $team.addPermission(var4, $teamPermission);
      }

      BuildersKt.launch$default(this$0.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  TeamManager var10000 = this$0.getPlugin().getManagerHandler().getTeamManager();
                  Team var10001 = $team;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.save(var10001, var10002) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, 3, (Object)null);
      return Unit.INSTANCE;
   }

   private static final Unit addKickButton$lambda$1(TeamEditMemberMenu this$0, Player $player) {
      (new ConfirmKickMemberMenu(this$0.member)).openMenu($player);
      return Unit.INSTANCE;
   }
}
