package com.zuq3r.core.xyz.refinedev.api.tablist.listener;

import com.github.retrooper.packetevents.PacketEventsAPI;
import com.github.retrooper.packetevents.event.PacketListenerAbstract;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.manager.server.ServerManager;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate.Action;
import java.util.EnumSet;
import java.util.List;
import lombok.Generated;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import com.zuq3r.core.xyz.refinedev.api.tablist.TablistHandler;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.GlitchFixEvent;
import com.zuq3r.core.xyz.refinedev.api.tablist.util.PacketUtils;

public class TeamsPacketListener extends PacketListenerAbstract {
   private final PacketEventsAPI<?> packetEvents;

   public void onPacketSend(PacketSendEvent var1) {
      if (var1.getPacketType() == Server.PLAYER_INFO || var1.getPacketType() == Server.PLAYER_INFO_UPDATE || var1.getPacketType() == Server.TEAMS) {
         ServerManager var2 = this.packetEvents.getServerManager();
         boolean var3 = var2.getVersion().isNewerThanOrEquals(ServerVersion.V_1_19_3);
         Player var4 = (Player)var1.getPlayer();
         TablistHandler var5 = TablistHandler.getInstance();
         if (var4 != null && (!var5.isIgnore1_7() || !PacketUtils.isLegacyClient(var4))) {
            if (var3 && var1.getPacketType() == Server.PLAYER_INFO_UPDATE) {
               WrapperPlayServerPlayerInfoUpdate var15 = new WrapperPlayServerPlayerInfoUpdate(var1);
               EnumSet var16 = var15.getActions();
               if (!var16.contains(Action.ADD_PLAYER) && !var16.contains(Action.UPDATE_LISTED)) {
                  return;
               }

               boolean var17 = false;
               List var18 = var15.getEntries();

               for(int var19 = 0; var19 < var18.size(); ++var19) {
                  WrapperPlayServerPlayerInfoUpdate.PlayerInfo var11 = (WrapperPlayServerPlayerInfoUpdate.PlayerInfo)var18.get(var19);
                  UserProfile var12 = var11.getGameProfile();
                  if (var12 != null) {
                     Player var13 = Bukkit.getPlayer(var12.getUUID());
                     if (var13 != null && var11.isListed()) {
                        WrapperPlayServerPlayerInfoUpdate.PlayerInfo var14 = new WrapperPlayServerPlayerInfoUpdate.PlayerInfo(var11.getGameProfile(), false, var11.getLatency(), var11.getGameMode(), var11.getDisplayName(), var11.getChatSession());
                        var18.set(var19, var14);
                        var17 = true;
                     }

                     this.preventGlitch(var4, var12);
                  }
               }

               if (var17) {
                  var1.markForReEncode(true);
               }
            } else if (var1.getPacketType() == Server.PLAYER_INFO) {
               WrapperPlayServerPlayerInfo var6 = new WrapperPlayServerPlayerInfo(var1);
               WrapperPlayServerPlayerInfo.Action var7 = var6.getAction();
               if (var7 != com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.ADD_PLAYER) {
                  return;
               }

               for(WrapperPlayServerPlayerInfo.PlayerData var8 : var6.getPlayerDataList()) {
                  UserProfile var10 = var8.getUserProfile();
                  if (var10 != null) {
                     this.preventGlitch(var4, var10);
                  }
               }
            }

         }
      }
   }

   private void preventGlitch(Player var1, UserProfile var2) {
      if (var1 != null) {
         if (!TablistHandler.isFolia()) {
            Player var3 = Bukkit.getPlayer(var2.getUUID());
            if (var3 != null) {
               try {
                  Scoreboard var4 = var1.getScoreboard();
                  Team var5 = var4.getTeam("rtab");
                  if (var5 == null) {
                     var5 = var4.registerNewTeam("rtab");
                  }

                  if (!var5.hasEntry(var3.getName())) {
                     var5.addEntry(var3.getName());
                  }
               } catch (UnsupportedOperationException var6) {
                  return;
               }

               GlitchFixEvent var7 = new GlitchFixEvent(var1);
               if (TablistHandler.getInstance().getPlugin().isEnabled()) {
                  Bukkit.getPluginManager().callEvent(var7);
               }

            }
         }
      }
   }

   @Generated
   public TeamsPacketListener(PacketEventsAPI<?> var1) {
      this.packetEvents = var1;
   }
}
