package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.commons.LineRenderingStrategy;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PacketAdapterProvider;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public final class PacketAdapterProviderImpl implements PacketAdapterProvider {
   public PacketAdapterProviderImpl(Plugin var1) {
   }

   public @NotNull TeamsPacketAdapter createTeamPacketAdapter(@NotNull String var1) {
      return new TeamsPacketAdapterImpl(var1);
   }

   public @NotNull ObjectivePacketAdapter createObjectiveAdapter(@NotNull String var1) {
      return new ObjectivePacketAdapterImpl(var1);
   }

   public @NotNull LineRenderingStrategy lineRenderingStrategy(@NotNull Player var1) {
      return LineRenderingStrategy.LEGACY;
   }
}
