package com.net.megavex.scoreboardlibrary.implementation.packetAdapter.team;

import com.net.kyori.adventure.text.Component;
import com.net.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import org.jetbrains.annotations.NotNull;

public interface TeamsPacketAdapter {
   @NotNull TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> var1);

   default @NotNull TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> var1) {
      throw new UnsupportedOperationException();
   }
}
