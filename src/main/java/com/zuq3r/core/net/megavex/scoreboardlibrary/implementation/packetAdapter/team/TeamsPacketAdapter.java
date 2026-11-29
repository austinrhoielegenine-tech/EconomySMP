package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.team;

import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import org.jetbrains.annotations.NotNull;

public interface TeamsPacketAdapter {
   @NotNull TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> var1);

   default @NotNull TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> var1) {
      throw new UnsupportedOperationException();
   }
}
