package com.zuq3r.core.revxrsal.commands.bukkit.actor;

import java.util.Optional;
import com.zuq3r.core.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.process.MessageSender;

@FunctionalInterface
public interface ActorFactory<A extends BukkitCommandActor> {
   static @NotNull ActorFactory<BukkitCommandActor> defaultFactory(@NotNull Plugin var0, @NotNull Optional<BukkitAudiences> var1) {
      return new BasicActorFactory(var0, var1);
   }

   static <A extends BukkitCommandActor> Object defaultFactory(@NotNull JavaPlugin var0, @NotNull Optional<BukkitAudiences> var1, @Nullable MessageSender<? super A, ComponentLike> var2) {
      return new BasicActorFactory(var0, var1, var2);
   }

   @NotNull A create(@NotNull CommandSender var1, @NotNull Lamp<A> var2);
}
