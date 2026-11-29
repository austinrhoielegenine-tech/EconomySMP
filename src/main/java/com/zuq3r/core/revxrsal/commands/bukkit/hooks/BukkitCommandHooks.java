package com.zuq3r.core.revxrsal.commands.bukkit.hooks;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.ActorFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.FallbackPrefix;
import com.zuq3r.core.revxrsal.commands.bukkit.util.PluginCommands;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.hook.CancelHandle;
import com.zuq3r.core.revxrsal.commands.hook.CommandRegisteredHook;
import com.zuq3r.core.revxrsal.commands.hook.CommandUnregisteredHook;

public final class BukkitCommandHooks<A extends BukkitCommandActor> implements CommandRegisteredHook<A>, CommandUnregisteredHook<A> {
   private final Set<String> registeredRootNames = new HashSet();
   private final JavaPlugin plugin;
   private final ActorFactory<A> actorFactory;
   private final String defaultFallbackPrefix;

   public BukkitCommandHooks(JavaPlugin var1, ActorFactory<A> var2, @NotNull String var3) {
      this.plugin = var1;
      this.actorFactory = var2;
      this.defaultFallbackPrefix = var3;
   }

   public void onRegistered(@NotNull ExecutableCommand<A> var1, @NotNull CancelHandle var2) {
      String var3 = var1.firstNode().name();
      if (this.registeredRootNames.add(var3)) {
         String var4 = (String)var1.annotations().mapOr(FallbackPrefix.class, FallbackPrefix::value, this.defaultFallbackPrefix);
         PluginCommand var5 = PluginCommands.create(var4, var1.firstNode().name(), this.plugin);
         LampCommandExecutor var6 = new LampCommandExecutor(var1.lamp(), this.actorFactory);
         var5.setExecutor(var6);
         var5.setTabCompleter(var6);
         if (var5.getDescription().isEmpty() && var1.description() != null) {
            var5.setDescription((String)Objects.requireNonNull(var1.description()));
         }

         if (var5.getUsage().isEmpty()) {
            var5.setUsage(var1.usage());
         }
      }

   }

   public void onUnregistered(@NotNull ExecutableCommand<A> var1, @NotNull CancelHandle var2) {
      String var3 = var1.firstNode().name();
      String var4 = this.fallbackPrefix(var1);
      PluginCommand var5 = Bukkit.getServer().getPluginCommand(var4 + ':' + var3);
      if (!var1.lamp().registry().any((var4x) -> var4x != var1 && var4x.firstNode().name().equals(var3) && this.fallbackPrefix(var4x).equals(var4)) && var5 != null) {
         PluginCommands.unregister(var5, this.plugin);
      }

      if (!var1.lamp().registry().any((var2x) -> var2x != var1 && var2x.firstNode().name().equals(var3))) {
         var5 = PluginCommands.getCommand(this.plugin, var3);
         if (var5 != null) {
            PluginCommands.unregister(var5, this.plugin);
         }
      }

   }

   private @NotNull String fallbackPrefix(@NotNull ExecutableCommand<A> var1) {
      return (String)var1.annotations().mapOr(FallbackPrefix.class, FallbackPrefix::value, this.defaultFallbackPrefix);
   }
}
