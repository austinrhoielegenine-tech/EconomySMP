package com.zuq3r.core.revxrsal.commands.bukkit.parameters;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.InvalidPlayerException;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitVersion;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;

public final class OfflinePlayerParameterType implements ParameterType<BukkitCommandActor, OfflinePlayer> {
   private final boolean brigadierEnabled;

   public OfflinePlayerParameterType(boolean var1) {
      this.brigadierEnabled = var1;
   }

   private static boolean exists(OfflinePlayer var0) {
      return var0.hasPlayedBefore() || var0.isOnline() || var0.getFirstPlayed() != 0L;
   }

   public OfflinePlayer parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<BukkitCommandActor> var2) {
      String var3 = var1.readString();
      if (!var3.equals("self") && !var3.equals("me") && !var3.equals("@s")) {
         OfflinePlayer var4 = Bukkit.getOfflinePlayer(var3);
         if (exists(var4)) {
            return var4;
         } else {
            throw new InvalidPlayerException(var3);
         }
      } else {
         return ((BukkitCommandActor)var2.actor()).requirePlayer();
      }
   }

   public @NotNull SuggestionProvider<BukkitCommandActor> defaultSuggestions() {
      return BukkitVersion.isBrigadierSupported() && this.brigadierEnabled ? SuggestionProvider.empty() : (var0) -> Collections.map(Bukkit.getOnlinePlayers(), OfflinePlayer::getName);
   }
}
