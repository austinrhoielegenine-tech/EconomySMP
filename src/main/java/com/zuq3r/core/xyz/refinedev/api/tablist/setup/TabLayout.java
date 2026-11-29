package com.zuq3r.core.xyz.refinedev.api.tablist.setup;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.PacketEventsAPI;
import com.github.retrooper.packetevents.manager.server.ServerManager;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.chat.RemoteChatSession;
import com.github.retrooper.packetevents.protocol.player.GameMode;
import com.github.retrooper.packetevents.protocol.player.TextureProperty;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.util.adventure.AdventureSerializer;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoRemove;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerListHeaderAndFooter;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate.Action;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import com.zuq3r.core.xyz.refinedev.api.skin.data.CachedSkin;
import com.zuq3r.core.xyz.refinedev.api.tablist.TablistHandler;
import com.zuq3r.core.xyz.refinedev.api.tablist.adapter.TabAdapter;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.PacketUtils;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.Skin;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.StringUtils;

public class TabLayout {
   @Generated
   private static final Logger log = LogManager.getLogger(TabLayout.class);
   public static String[] TAB_NAMES = new String[80];
   private final Map<Integer, TabEntryInfo> entryMapping = new HashMap();
   private final Set<Integer> activeSlots = new HashSet();
   private final int mod = 4;
   private final int maxEntries;
   private final Player player;
   private boolean isFirstJoin = true;
   private final Scoreboard scoreboard;
   private String header;
   private String footer;

   static {
      for(int var0 = 0; var0 < TAB_NAMES.length; ++var0) {
         int var1 = var0 % 4;
         int var2 = var0 / 4;
         String var3 = "§0§" + var1 + (var2 > 9 ? "§" + String.valueOf(var2).toCharArray()[0] + "§" + String.valueOf(var2).toCharArray()[1] : "§0§" + String.valueOf(var2).toCharArray()[0]) + ChatColor.RESET;
         TAB_NAMES[var0] = var3;
      }

   }

   public TabLayout(Player var1) {
      this.maxEntries = PacketUtils.isLegacyClient(var1) ? 60 : 80;
      this.player = var1;
      if (!TablistHandler.getInstance().isHook() && var1.getScoreboard() == Bukkit.getScoreboardManager().getMainScoreboard()) {
         if (TablistHandler.isFolia()) {
            this.scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
         } else {
            this.scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();
         }
      } else {
         this.scoreboard = var1.getScoreboard();
      }

      if (!TablistHandler.isFolia()) {
         var1.setScoreboard(this.scoreboard);
      }

   }

   public void create() {
      PacketEventsAPI var1 = TablistHandler.getInstance().getPacketEvents();
      ServerManager var2 = var1.getServerManager();

      for(int var3 = 0; var3 < 80; ++var3) {
         int var4 = var3 % this.mod;
         if (var4 < 3 || !PacketUtils.isLegacyClient(this.player)) {
            int var5 = var3 / this.mod;
            int var6 = var5 * this.mod + var4;
            UserProfile var7 = this.generateProfile(var6);
            TabEntryInfo var8 = new TabEntryInfo(var7);
            this.entryMapping.put(var6, var8);
         }
      }

      if (!TablistHandler.isFolia()) {
         Team var11 = this.scoreboard.getTeam("rtab");
         if (var11 == null) {
            var11 = this.scoreboard.registerNewTeam("rtab");
         }

         for(Player var12 : Bukkit.getOnlinePlayers()) {
            if (var12 != null && !var11.hasEntry(var12.getName())) {
               var11.addEntry(var12.getName());
            }
         }

         for(int var13 = 0; var13 < 80; ++var13) {
            int var16 = var13 % this.mod;
            if (var16 < 3 || !PacketUtils.isLegacyClient(this.player)) {
               int var18 = var13 / this.mod;
               int var20 = var18 * this.mod + var16;
               String var21 = this.getTeamAt(var20);
               String var9 = "$" + var21;
               Team var10 = this.scoreboard.getTeam(var9);
               if (var10 == null) {
                  var10 = this.scoreboard.registerNewTeam(var9);
                  var10.addEntry(var21);
               }
            }
         }

         for(Player var14 : Bukkit.getOnlinePlayers()) {
            Team var19 = var14.getScoreboard().getTeam("rtab");
            if (var19 != null && !var19.hasEntry(this.player.getName())) {
               var19.addEntry(this.player.getName());
            }
         }
      }

   }

   private void ensureSlotActive(int var1) {
      if (!this.activeSlots.contains(var1)) {
         PacketEventsAPI var2 = TablistHandler.getInstance().getPacketEvents();
         ServerManager var3 = var2.getServerManager();
         boolean var4 = var3.getVersion().isNewerThanOrEquals(ServerVersion.V_1_19_3);
         TabEntryInfo var5 = (TabEntryInfo)this.entryMapping.get(var1);
         if (var5 != null) {
            if (var4) {
               WrapperPlayServerPlayerInfoUpdate.PlayerInfo var6 = new WrapperPlayServerPlayerInfoUpdate.PlayerInfo(var5.getProfile(), true, 0, GameMode.SURVIVAL, !PacketUtils.isLegacyClient(this.player) ? AdventureSerializer.fromLegacyFormat(this.getTeamAt(var1)) : null, (RemoteChatSession)null);
               this.sendPacket(new WrapperPlayServerPlayerInfoUpdate(Action.ADD_PLAYER, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{var6}));
               this.sendPacket(new WrapperPlayServerPlayerInfoUpdate(Action.UPDATE_LISTED, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{var6}));
               this.sendPacket(new WrapperPlayServerPlayerInfoUpdate(Action.UPDATE_GAME_MODE, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{var6}));
               if (!PacketUtils.isLegacyClient(this.player)) {
                  this.sendPacket(new WrapperPlayServerPlayerInfoUpdate(Action.UPDATE_DISPLAY_NAME, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{var6}));
               }
            } else {
               WrapperPlayServerPlayerInfo var7 = new WrapperPlayServerPlayerInfo(com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.ADD_PLAYER, new WrapperPlayServerPlayerInfo.PlayerData[0]);
               var7.getPlayerDataList().add(new WrapperPlayServerPlayerInfo.PlayerData(!PacketUtils.isLegacyClient(this.player) ? AdventureSerializer.fromLegacyFormat(this.getTeamAt(var1)) : null, var5.getProfile(), GameMode.SURVIVAL, 0));
               this.sendPacket(var7);
            }

            this.activeSlots.add(var1);
         }
      }
   }

   private void deactivateSlots(Set<Integer> var1) {
      if (!var1.isEmpty()) {
         PacketEventsAPI var2 = TablistHandler.getInstance().getPacketEvents();
         ServerManager var3 = var2.getServerManager();
         boolean var4 = var3.getVersion().isNewerThanOrEquals(ServerVersion.V_1_19_3);
         if (var4) {
            for(int var5 : var1) {
               TabEntryInfo var7 = (TabEntryInfo)this.entryMapping.get(var5);
               if (var7 != null) {
                  this.sendPacket(new WrapperPlayServerPlayerInfoRemove(new UUID[]{var7.getProfile().getUUID()}));
               }
            }
         } else {
            WrapperPlayServerPlayerInfo var9 = new WrapperPlayServerPlayerInfo(com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.REMOVE_PLAYER, new WrapperPlayServerPlayerInfo.PlayerData[0]);

            for(int var10 : var1) {
               TabEntryInfo var8 = (TabEntryInfo)this.entryMapping.get(var10);
               if (var8 != null) {
                  var9.getPlayerDataList().add(new WrapperPlayServerPlayerInfo.PlayerData((Component)null, var8.getProfile(), GameMode.SURVIVAL, 0));
               }
            }

            this.sendPacket(var9);
         }

         this.activeSlots.removeAll(var1);
      }
   }

   public void refresh() {
      TablistHandler var1 = TablistHandler.getInstance();

      try {
         List var2 = var1.getAdapter().getLines(this.player);
         TabEntry[] var3 = new TabEntry[80];
         HashSet var4 = new HashSet();

         for(TabEntry var5 : (Iterable<TabEntry>)(Iterable)var2) {
            if (var5 != null) {
               int var7 = var5.getX();
               if (var7 < 3 || !PacketUtils.isLegacyClient(this.player)) {
                  int var8 = var5.getY();
                  int var9 = var8 * this.mod + var7;
                  if (var9 < 80) {
                     var3[var9] = var5;
                     var4.add(var9);
                  }
               }
            }
         }

         HashSet var14 = new HashSet(this.activeSlots);
         var14.removeAll(var4);
         this.deactivateSlots(var14);
         boolean var15 = this.isFirstJoin;

         for(int var16 : (Iterable<Integer>)(Iterable)var4) {
            this.ensureSlotActive(var16);
            TabEntry var18 = var3[var16];

            try {
               this.update(var16, var18.getText(), var18.getPing(), var18.getSkin());
            } catch (Exception var11) {
               log.fatal("[{}] There was an error updating tablist for {}", var1.getPlugin().getName(), this.player.getName());
               log.error(var11);
               var11.printStackTrace();
            }
         }

         if (var15) {
            this.isFirstJoin = false;
         }
      } catch (NullPointerException var12) {
         if (!var1.getPlugin().getName().equals("Bolt") || var1.isDebug()) {
            log.fatal("[{}] There was an error updating tablist for {}", var1.getPlugin().getName(), this.player.getName());
            log.error(var12);
            var12.printStackTrace();
         }
      } catch (Exception var13) {
         log.fatal("[{}] There was an error updating tablist for {}", var1.getPlugin().getName(), this.player.getName());
         log.error(var13);
         var13.printStackTrace();
      }

      this.setHeaderAndFooter();
      if (this.player.getScoreboard() != this.scoreboard && !var1.isHook() && !TablistHandler.isFolia()) {
         this.player.setScoreboard(this.scoreboard);
      }

   }

   public void cleanup() {
      for(int var1 = 0; var1 < 80; ++var1) {
         if (!TablistHandler.isFolia()) {
            String var2 = this.getTeamAt(var1);
            String var3 = "$" + var2;
            Team var4 = this.player.getScoreboard().getTeam(var3);
            if (var4 != null) {
               var4.unregister();
            }
         }

         TabEntryInfo var5 = (TabEntryInfo)this.entryMapping.get(var1);
         if (var5 != null) {
            UserProfile var6 = var5.getProfile();
            WrapperPlayServerPlayerInfoRemove var7 = new WrapperPlayServerPlayerInfoRemove(new UUID[]{var6.getUUID()});
            this.sendPacket(var7);
         }
      }

      if (!TablistHandler.getInstance().isHook() && !TablistHandler.isFolia()) {
         this.player.setScoreboard(Bukkit.getScoreboardManager().getMainScoreboard());
      }

   }

   public void setHeaderAndFooter() {
      if (!PacketUtils.isLegacyClient(this.player)) {
         TabAdapter var1 = TablistHandler.getInstance().getAdapter();
         if (var1 != null) {
            Component var2 = var1.getHeaderComponent(this.player);
            Component var3 = var1.getFooterComponent(this.player);
            MiniMessage var4 = MiniMessage.miniMessage();
            String var5 = (String)var4.serialize(var2);
            String var6 = (String)var4.serialize(var3);
            if (!var5.equals(this.header) || !var6.equals(this.footer)) {
               this.header = var5;
               this.footer = var6;
               WrapperPlayServerPlayerListHeaderAndFooter var7 = new WrapperPlayServerPlayerListHeaderAndFooter(var2, var3);
               this.sendPacket(var7);
            }
         }
      }
   }

   public void update(int var1, String var2, int var3, CachedSkin var4) {
      var2 = StringUtils.color(var2);
      String[] var5 = StringUtils.split(var2);
      String var6 = var5[0];
      String var7 = var5[1];
      String var8 = this.getTeamAt(var1);
      String var9 = "$" + var8;
      if ((var9.length() > 16 || var8.length() > 16) && TablistHandler.getInstance().isDebug()) {
         log.info("[TablistAPI] Team Name or Display Name is longer than 16");
      }

      if ((var6.length() > 16 || var7.length() > 16) && TablistHandler.getInstance().isDebug()) {
         log.info("[TablistAPI] Prefix or Suffix is longer than 16");
      }

      TabEntryInfo var10 = (TabEntryInfo)this.entryMapping.get(var1);
      if (var10 != null) {
         boolean var11 = false;
         if (!var6.equals(var10.getPrefix())) {
            var10.setPrefix(var6);
            var11 = true;
         }

         if (!var7.equals(var10.getSuffix())) {
            var10.setSuffix(var7);
            var11 = true;
         }

         if (PacketUtils.isLegacyClient(this.player)) {
            Scoreboard var12 = this.player.getScoreboard();
            Team var13 = var12.getTeam(var9);
            boolean var14 = var13 != null;
            if (var13 == null) {
               var13 = var12.registerNewTeam(var9);
               var13.addEntry(var8);
            }

            if (var11 || !var14) {
               var13.setPrefix(var6);
               var13.setSuffix(!var7.isEmpty() ? var7 : "");
            }

            this.updatePing(var10, var3);
         } else {
            boolean var16 = this.updateSkin(var10, var4, var2);
            this.updatePing(var10, var3);
            if (!var16 && (var11 || this.isFirstJoin)) {
               this.updateDisplayName(var10, var2.isEmpty() ? this.getTeamAt(var1) : var2);
               if (this.isFirstJoin) {
                  this.isFirstJoin = false;
               }
            }
         }

      }
   }

   private void updatePing(TabEntryInfo var1, int var2) {
      PacketEventsAPI var3 = TablistHandler.getInstance().getPacketEvents();
      ServerManager var4 = var3.getServerManager();
      boolean var5 = var4.getVersion().isNewerThanOrEquals(ServerVersion.V_1_19_3);
      int var6 = var1.getPing();
      if (var6 != var2) {
         var1.setPing(var2);
         UserProfile var7 = var1.getProfile();
         Object var8;
         if (var5) {
            var8 = new WrapperPlayServerPlayerInfoUpdate(Action.UPDATE_LATENCY, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{new WrapperPlayServerPlayerInfoUpdate.PlayerInfo(var7, true, var2, GameMode.SURVIVAL, (Component)null, (RemoteChatSession)null)});
         } else {
            var8 = new WrapperPlayServerPlayerInfo(com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.UPDATE_LATENCY, new WrapperPlayServerPlayerInfo.PlayerData[]{new WrapperPlayServerPlayerInfo.PlayerData((Component)null, var7, GameMode.SURVIVAL, var2)});
         }

         this.sendPacket((PacketWrapper)var8);
      }
   }

   private boolean updateSkin(TabEntryInfo var1, CachedSkin var2, String var3) {
      PacketEventsAPI var4 = TablistHandler.getInstance().getPacketEvents();
      ServerManager var5 = var4.getServerManager();
      boolean var6 = var5.getVersion().isNewerThanOrEquals(ServerVersion.V_1_19_3);
      if (var2 == null) {
         var2 = Skin.DEFAULT_SKIN;
      }

      CachedSkin var7 = var1.getSkin();
      if (var2.equals(var7)) {
         return false;
      } else {
         var1.setSkin(var2);
         UserProfile var8 = var1.getProfile();
         TextureProperty var9 = new TextureProperty("textures", var2.getValue(), var2.getSignature());
         var8.setTextureProperties(Collections.singletonList(var9));
         int var10 = var1.getPing();
         Object var11 = null;
         if (var6) {
            var11 = new WrapperPlayServerPlayerInfoRemove(new UUID[]{var8.getUUID()});
         } else {
            var11 = new WrapperPlayServerPlayerInfo(com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.REMOVE_PLAYER, new WrapperPlayServerPlayerInfo.PlayerData[]{new WrapperPlayServerPlayerInfo.PlayerData((Component)null, var8, GameMode.SURVIVAL, var10)});
         }

         if (var6) {
            WrapperPlayServerPlayerInfoUpdate.PlayerInfo var12 = new WrapperPlayServerPlayerInfoUpdate.PlayerInfo(var8, true, var10, GameMode.SURVIVAL, !PacketUtils.isLegacyClient(this.player) ? AdventureSerializer.fromLegacyFormat(var3) : null, (RemoteChatSession)null);
            WrapperPlayServerPlayerInfoUpdate var13 = new WrapperPlayServerPlayerInfoUpdate(Action.ADD_PLAYER, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{var12});
            WrapperPlayServerPlayerInfoUpdate var14 = new WrapperPlayServerPlayerInfoUpdate(Action.UPDATE_LISTED, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{var12});
            if (PacketUtils.isModernClient(this.player)) {
               this.sendPacket((PacketWrapper)var11);
            }

            this.sendPacket(var13);
            this.sendPacket(var14);
            if (!PacketUtils.isLegacyClient(this.player)) {
               WrapperPlayServerPlayerInfoUpdate var15 = new WrapperPlayServerPlayerInfoUpdate(Action.UPDATE_DISPLAY_NAME, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{var12});
               this.sendPacket(var15);
            }
         } else {
            WrapperPlayServerPlayerInfo.PlayerData var17 = new WrapperPlayServerPlayerInfo.PlayerData(!PacketUtils.isLegacyClient(this.player) ? AdventureSerializer.fromLegacyFormat(var3) : null, var8, GameMode.SURVIVAL, var10);
            WrapperPlayServerPlayerInfo var18 = new WrapperPlayServerPlayerInfo(com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.ADD_PLAYER, new WrapperPlayServerPlayerInfo.PlayerData[]{var17});
            if (PacketUtils.isModernClient(this.player)) {
               this.sendPacket((PacketWrapper)var11);
            }

            this.sendPacket(var18);
         }

         return true;
      }
   }

   private void sendPacket(PacketWrapper<?> var1) {
      if (this.player != null) {
         PacketUtils.sendPacket(this.player, var1);
      }
   }

   private UserProfile generateProfile(int var1) {
      CachedSkin var2 = Skin.DEFAULT_SKIN;
      UserProfile var3 = new UserProfile(UUID.randomUUID(), this.getTeamAt(var1));
      TextureProperty var4 = new TextureProperty("textures", var2.getValue(), var2.getSignature());
      var3.setTextureProperties(Collections.singletonList(var4));
      return var3;
   }

   private void updateDisplayName(TabEntryInfo var1, String var2) {
      PacketEventsAPI var3 = PacketEvents.getAPI();
      ServerManager var4 = var3.getServerManager();
      UserProfile var5 = var1.getProfile();
      Object var6;
      if (var4.getVersion().isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
         WrapperPlayServerPlayerInfoUpdate.PlayerInfo var7 = new WrapperPlayServerPlayerInfoUpdate.PlayerInfo(var5, true, 0, (GameMode)null, AdventureSerializer.fromLegacyFormat(var2), (RemoteChatSession)null);
         var6 = new WrapperPlayServerPlayerInfoUpdate(Action.UPDATE_DISPLAY_NAME, new WrapperPlayServerPlayerInfoUpdate.PlayerInfo[]{var7});
      } else {
         WrapperPlayServerPlayerInfo.PlayerData var8 = new WrapperPlayServerPlayerInfo.PlayerData(AdventureSerializer.fromLegacyFormat(var2), var5, (GameMode)null, 0);
         var6 = new WrapperPlayServerPlayerInfo(com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.UPDATE_DISPLAY_NAME, new WrapperPlayServerPlayerInfo.PlayerData[]{var8});
      }

      this.sendPacket((PacketWrapper)var6);
   }

   public String getTeamAt(int var1) {
      return TAB_NAMES[var1];
   }

   @Generated
   public int getMod() {
      return this.mod;
   }

   @Generated
   public int getMaxEntries() {
      return this.maxEntries;
   }

   @Generated
   public Player getPlayer() {
      return this.player;
   }

   @Generated
   public Scoreboard getScoreboard() {
      return this.scoreboard;
   }
}
