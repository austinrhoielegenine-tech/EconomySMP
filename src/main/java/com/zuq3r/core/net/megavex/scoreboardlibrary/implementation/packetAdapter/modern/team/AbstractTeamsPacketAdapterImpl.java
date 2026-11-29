package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractTeamsPacketAdapterImpl implements TeamsPacketAdapter {
   protected final PacketAdapterProviderImpl provider;
   protected final String teamName;
   private Object removePacket;

   public AbstractTeamsPacketAdapterImpl(@NotNull PacketAdapterProviderImpl var1, @NotNull String var2) {
      this.provider = var1;
      this.teamName = var2;
   }

   public @NotNull TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> var1) {
      return new LegacyTeamDisplayPacketAdapter(this.provider, this.teamName, var1);
   }

   public abstract class TeamDisplayPacketAdapterImpl implements TeamDisplayPacketAdapter {
      protected final ImmutableTeamProperties<Component> properties;

      public TeamDisplayPacketAdapterImpl(ImmutableTeamProperties<Component> var2) {
         this.properties = var2;
      }

      public void removeTeam(@NotNull Iterable<Player> var1) {
         if (AbstractTeamsPacketAdapterImpl.this.removePacket == null) {
            if (PacketAccessors.IS_1_17_OR_ABOVE) {
               AbstractTeamsPacketAdapterImpl.this.removePacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(AbstractTeamsPacketAdapterImpl.this.teamName, 1, null, Collections.emptyList());
            } else {
               assert PacketAccessors.TEAM_NAME_FIELD != null;

               assert PacketAccessors.TEAM_MODE_FIELD != null;

               AbstractTeamsPacketAdapterImpl.this.removePacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke();
               PacketAccessors.TEAM_NAME_FIELD.set(AbstractTeamsPacketAdapterImpl.this.removePacket, AbstractTeamsPacketAdapterImpl.this.teamName);
               PacketAccessors.TEAM_MODE_FIELD.set(AbstractTeamsPacketAdapterImpl.this.removePacket, 1);
            }
         }

         AbstractTeamsPacketAdapterImpl.this.provider.packetSender().sendPacket(var1, AbstractTeamsPacketAdapterImpl.this.removePacket);
      }

      public void sendEntries(@NotNull EntriesPacketType var1, @NotNull Collection<Player> var2, @NotNull Collection<String> var3) {
         if (PacketAccessors.IS_1_17_OR_ABOVE) {
            Object var4 = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(AbstractTeamsPacketAdapterImpl.this.teamName, TeamConstants.mode(var1), Optional.empty(), var3);
            AbstractTeamsPacketAdapterImpl.this.provider.packetSender().sendPacket(var2, var4);
         } else {
            assert PacketAccessors.TEAM_NAME_FIELD != null;

            assert PacketAccessors.TEAM_ENTRIES_FIELD != null;

            assert PacketAccessors.TEAM_ENTRIES_FIELD != null;

            Object var5 = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke();
            PacketAccessors.TEAM_NAME_FIELD.set(var5, AbstractTeamsPacketAdapterImpl.this.teamName);
            PacketAccessors.TEAM_MODE_FIELD.set(var5, TeamConstants.mode(var1));
            PacketAccessors.TEAM_ENTRIES_FIELD.set(var5, var3);
            AbstractTeamsPacketAdapterImpl.this.provider.packetSender().sendPacket(var2, var5);
         }

      }
   }
}
