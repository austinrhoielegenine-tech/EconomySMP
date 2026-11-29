package com.zuq3r.core.revxrsal.commands.bukkit.parameters;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.InvalidWorldException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;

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
