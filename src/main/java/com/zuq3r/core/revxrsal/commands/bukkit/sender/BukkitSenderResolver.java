package com.zuq3r.core.revxrsal.commands.bukkit.sender;

import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.process.SenderResolver;

public final class BukkitSenderResolver implements SenderResolver<BukkitCommandActor> {
   public boolean isSenderType(@NotNull CommandParameter var1) {
      return CommandSender.class.isAssignableFrom(var1.type());
   }

   public @NotNull Object getSender(@NotNull Class<?> var1, @NotNull BukkitCommandActor var2, @NotNull ExecutableCommand<BukkitCommandActor> var3) {
      if (Player.class.isAssignableFrom(var1)) {
         return var2.requirePlayer();
      } else {
         return ConsoleCommandSender.class.isAssignableFrom(var1) ? var2.requireConsole() : var2.sender();
      }
   }
}
