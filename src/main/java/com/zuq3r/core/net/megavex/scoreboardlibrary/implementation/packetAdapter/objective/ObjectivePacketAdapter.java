package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.objective;

import java.util.Collection;
import com.zuq3r.core.net.kyori.adventure.text.Component;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ObjectivePacketAdapter {
   @NotNull String objectiveName();

   void display(@NotNull Collection<Player> var1, @NotNull ObjectiveDisplaySlot var2);

   void sendProperties(@NotNull Collection<Player> var1, @NotNull PropertiesPacketType var2, @NotNull Component var3, @NotNull ObjectiveRenderType var4, @Nullable ScoreFormat var5);

   void remove(@NotNull Collection<Player> var1);

   void sendScore(@NotNull Collection<Player> var1, @NotNull String var2, int var3, @Nullable Component var4, @Nullable ScoreFormat var5);

   void removeScore(@NotNull Collection<Player> var1, @NotNull String var2);
}
