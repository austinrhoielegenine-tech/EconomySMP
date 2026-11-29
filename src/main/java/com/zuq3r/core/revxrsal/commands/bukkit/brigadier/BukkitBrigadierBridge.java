package com.zuq3r.core.revxrsal.commands.bukkit.brigadier;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.bukkit.command.Command;
import org.bukkit.command.PluginCommand;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;

public interface BukkitBrigadierBridge<A extends BukkitCommandActor> {
   static @NotNull List<String> getAliases(Command var0) {
      Objects.requireNonNull(var0, "command");
      Stream var1 = Stream.concat(Stream.of(var0.getLabel()), var0.getAliases().stream());
      if (var0 instanceof PluginCommand) {
         String var2 = ((PluginCommand)var0).getPlugin().getName().toLowerCase().trim();
         var1 = var1.flatMap((var1x) -> Stream.of(var1x, var2 + ":" + var1x));
      }

      return (List)var1.distinct().collect(Collectors.toList());
   }

   void register(ExecutableCommand<A> var1);
}
