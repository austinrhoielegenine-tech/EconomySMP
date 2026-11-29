package com.net.megavex.scoreboardlibrary.implementation.packetAdapter;

import com.net.megavex.scoreboardlibrary.implementation.commons.LineRenderingStrategy;
import com.net.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import com.net.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface PacketAdapterProvider {
   @NotNull ObjectivePacketAdapter createObjectiveAdapter(@NotNull String var1);

   @NotNull TeamsPacketAdapter createTeamPacketAdapter(@NotNull String var1);

   @NotNull LineRenderingStrategy lineRenderingStrategy(@NotNull Player var1);
}
