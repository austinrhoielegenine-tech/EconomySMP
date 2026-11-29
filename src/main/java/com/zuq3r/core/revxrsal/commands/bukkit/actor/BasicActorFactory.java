package com.zuq3r.core.revxrsal.commands.bukkit.actor;

import java.util.Optional;
import com.zuq3r.core.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.process.MessageSender;

final class BasicActorFactory implements ActorFactory<BukkitCommandActor> {
   private final Plugin plugin;
   private final Optional<BukkitAudiences> bukkitAudiences;
   private final MessageSender<BukkitCommandActor, ComponentLike> messageSender;

   public BasicActorFactory(Plugin var1, Optional<BukkitAudiences> var2) {
      this(var1, var2, (MessageSender)null);
   }

   public BasicActorFactory(Plugin var1, Optional<BukkitAudiences> var2, MessageSender<BukkitCommandActor, ComponentLike> var3) {
      this.plugin = var1;
      this.bukkitAudiences = var2;
      this.messageSender = var3;
   }

   public @NotNull BukkitCommandActor create(@NotNull CommandSender var1, @NotNull Lamp<BukkitCommandActor> var2) {
      return new BasicBukkitActor(var1, this.plugin, this.bukkitAudiences, this.messageSender, var2);
   }
}
