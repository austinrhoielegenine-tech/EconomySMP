package com.revxrsal.commands.bukkit.parameters;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.autocomplete.SuggestionProvider;
import com.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.revxrsal.commands.bukkit.exception.InvalidWorldException;
import com.revxrsal.commands.node.ExecutionContext;
import com.revxrsal.commands.parameter.ParameterType;
import com.revxrsal.commands.stream.MutableStringStream;
import com.revxrsal.commands.util.Collections;

public final class WorldParameterType implements ParameterType<BukkitCommandActor, World> {
   public World parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<BukkitCommandActor> var2) {
      String var3 = var1.readString();
      if (!var3.equals("self") && !var3.equals("me") && !var3.equals("mine")) {
         World var4 = Bukkit.getWorld(var3);
         if (var4 != null) {
            return var4;
         } else {
            throw new InvalidWorldException(var3);
         }
      } else {
         return ((BukkitCommandActor)var2.actor()).requirePlayer().getWorld();
      }
   }

   public @NotNull SuggestionProvider<BukkitCommandActor> defaultSuggestions() {
      return (var0) -> Collections.map(Bukkit.getWorlds(), World::getName);
   }
}
