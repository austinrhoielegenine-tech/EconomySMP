package com.revxrsal.commands.bukkit;

import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.Lamp;
import com.revxrsal.commands.bukkit.actor.BukkitCommandActor;

public final class BukkitLamp {
   public static Lamp.Builder<BukkitCommandActor> builder(@NotNull JavaPlugin var0) {
      return builder(BukkitLampConfig.createDefault(var0));
   }

   public static <A extends BukkitCommandActor> Lamp.Builder<A> builder(@NotNull BukkitLampConfig<A> var0) {
      return Lamp.<A>builder().accept(var0);
   }
}
