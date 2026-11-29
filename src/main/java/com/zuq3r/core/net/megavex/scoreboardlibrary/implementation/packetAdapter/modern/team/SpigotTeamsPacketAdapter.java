package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class SpigotTeamsPacketAdapter extends AbstractTeamsPacketAdapterImpl {
   public SpigotTeamsPacketAdapter(PacketAdapterProviderImpl var1, @NotNull String var2) {
      super(var1, var2);
   }

   public @NotNull TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> var1) {
      return new TeamDisplayPacketAdapterImpl(var1);
   }

   private class TeamDisplayPacketAdapterImpl extends AbstractTeamsPacketAdapterImpl.TeamDisplayPacketAdapterImpl {
      public TeamDisplayPacketAdapterImpl(ImmutableTeamProperties<Component> var2) {
         super(var2);
      }

      public void sendProperties(@NotNull PropertiesPacketType var1, @NotNull Collection<Player> var2) {
         ArrayList var3 = new ArrayList(this.properties.syncedEntries());
         LocalePacketUtil.sendLocalePackets(SpigotTeamsPacketAdapter.this.provider.packetSender(), var2, (var3x) -> {
            Object var4 = ModernComponentProvider.fromAdventure(this.properties.displayName(), var3x);
            Object var5 = ModernComponentProvider.fromAdventure(this.properties.prefix(), var3x);
            Object var6 = ModernComponentProvider.fromAdventure(this.properties.suffix(), var3x);
            if (PacketAccessors.IS_1_17_OR_ABOVE) {
               assert PacketAccessors.PARAMETERS_CONSTRUCTOR != null;

               Object var8 = PacketAccessors.createTeamParameters(var4, var5, var6, this.properties);
               return PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(SpigotTeamsPacketAdapter.this.teamName, TeamConstants.mode(var1), Optional.of(var8), var3);
            } else {
               assert PacketAccessors.TEAM_NAME_FIELD != null;

               assert PacketAccessors.TEAM_MODE_FIELD != null;

               assert PacketAccessors.TEAM_ENTRIES_FIELD != null;

               Object var7 = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke();
               PacketAccessors.TEAM_NAME_FIELD.set(var7, SpigotTeamsPacketAdapter.this.teamName);
               PacketAccessors.TEAM_MODE_FIELD.set(var7, TeamConstants.mode(var1));
               PacketAccessors.TEAM_ENTRIES_FIELD.set(var7, var3);
               PacketAccessors.setupOldTeamPropertiesFields(var7, var4, var5, var6, this.properties);
               return var7;
            }
         });
      }
   }
}
