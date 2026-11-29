package com.revxrsal.commands.bukkit.brigadier;

import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.brigadier.types.ArgumentTypes;
import com.revxrsal.commands.bukkit.actor.ActorFactory;
import com.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.revxrsal.commands.bukkit.util.BukkitVersion;
import com.revxrsal.commands.command.ExecutableCommand;
import com.revxrsal.commands.hook.CancelHandle;
import com.revxrsal.commands.hook.CommandRegisteredHook;

public final class BrigadierRegistryHook<A extends BukkitCommandActor> implements CommandRegisteredHook<A> {
   private final ActorFactory<A> actorFactory;
   private final ArgumentTypes<A> argumentTypes;
   private final BukkitBrigadierBridge<A> bridge;
   private final JavaPlugin plugin;

   public BrigadierRegistryHook(ArgumentTypes<A> var1, ActorFactory<A> var2, JavaPlugin var3) {
      this.actorFactory = var2;
      this.argumentTypes = var1;
      this.plugin = var3;
      this.bridge = this.createBridge();
   }

   private BukkitBrigadierBridge<A> createBridge() {
      if (BukkitVersion.isPaper()) {
         if (BukkitVersion.supports(1, 20, 6)) {
            return new ByPaperLifecycle<A>(this.plugin, this.argumentTypes, this.actorFactory);
         }

         if (BukkitVersion.supports(1, 19)) {
            return new ByPaperEvents<A>(this.plugin, this.argumentTypes, this.actorFactory);
         }
      }

      return new ByReflection<A>(this.plugin, this.argumentTypes, this.actorFactory);
   }

   public void onRegistered(@NotNull ExecutableCommand<A> var1, @NotNull CancelHandle var2) {
      this.bridge.register(var1);
   }
}
