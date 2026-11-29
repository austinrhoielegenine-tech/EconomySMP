package com.revxrsal.commands.bukkit.parameters;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.autocomplete.SuggestionProvider;
import com.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.revxrsal.commands.bukkit.exception.InvalidPlayerException;
import com.revxrsal.commands.bukkit.util.BukkitVersion;
import com.revxrsal.commands.node.ExecutionContext;
import com.revxrsal.commands.parameter.ParameterType;
import com.revxrsal.commands.stream.MutableStringStream;
import com.revxrsal.commands.util.Collections;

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
