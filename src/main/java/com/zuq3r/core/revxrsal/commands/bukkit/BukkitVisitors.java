package com.zuq3r.core.revxrsal.commands.bukkit;

import java.util.Optional;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.LampBuilderVisitor;
import com.zuq3r.core.revxrsal.commands.brigadier.types.ArgumentTypes;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.ActorFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.brigadier.BrigadierRegistryHook;
import com.zuq3r.core.revxrsal.commands.bukkit.brigadier.BukkitArgumentTypes;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.BukkitExceptionHandler;
import com.zuq3r.core.revxrsal.commands.bukkit.hooks.BukkitCommandHooks;
import com.zuq3r.core.revxrsal.commands.bukkit.listener.AsyncPaperTabListener;
import com.zuq3r.core.revxrsal.commands.bukkit.parameters.EntityParameterType;
import com.zuq3r.core.revxrsal.commands.bukkit.parameters.EntitySelectorParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.parameters.LocationParameterType;
import com.zuq3r.core.revxrsal.commands.bukkit.parameters.OfflinePlayerParameterType;
import com.zuq3r.core.revxrsal.commands.bukkit.parameters.PlayerParameterType;
import com.zuq3r.core.revxrsal.commands.bukkit.parameters.WorldParameterType;
import com.zuq3r.core.revxrsal.commands.bukkit.sender.BukkitPermissionFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.sender.BukkitSenderResolver;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitUtils;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitVersion;

public final class BukkitVisitors {
   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> legacyColorCodes() {
      return (var0) -> var0.defaultMessageSender((var0x, var1) -> var0x.sendRawMessage(BukkitUtils.legacyColorize(var1))).defaultErrorSender((var0x, var1) -> var0x.sendRawMessage(BukkitUtils.legacyColorize("&c" + var1)));
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> bukkitExceptionHandler() {
      return (var0) -> var0.exceptionHandler(new BukkitExceptionHandler());
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> bukkitSenderResolver() {
      return (var0) -> var0.senderResolver(new BukkitSenderResolver());
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> bukkitParameterTypes() {
      return bukkitParameterTypes(BukkitVersion.isBrigadierSupported());
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> bukkitParameterTypes(boolean var0) {
      return (var1) -> {
         var1.parameterTypes().addParameterTypeLast(Player.class, new PlayerParameterType(var0)).addParameterTypeLast(OfflinePlayer.class, new OfflinePlayerParameterType(var0)).addParameterTypeLast(World.class, new WorldParameterType()).addParameterTypeLast(Location.class, new LocationParameterType()).addParameterTypeFactoryLast(new EntitySelectorParameterTypeFactory());
         if (BukkitVersion.isBrigadierSupported()) {
            var1.parameterTypes().addParameterTypeLast(Entity.class, new EntityParameterType());
         }

      };
   }

   public static @NotNull LampBuilderVisitor<BukkitCommandActor> registrationHooks(@NotNull JavaPlugin var0) {
      return registrationHooks(var0, ActorFactory.defaultFactory(var0, Optional.empty()));
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> registrationHooks(@NotNull JavaPlugin var0, @NotNull ActorFactory<A> var1) {
      return registrationHooks(var0, var1, var0.getName());
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> registrationHooks(@NotNull JavaPlugin var0, @NotNull ActorFactory<A> var1, @NotNull String var2) {
      BukkitCommandHooks var3 = new BukkitCommandHooks(var0, var1, var2);
      return (var1x) -> var1x.hooks().onCommandRegistered(var3);
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> pluginContextParameters(JavaPlugin var0) {
      return (var1) -> {
         var1.parameterTypes().addContextParameterLast(Plugin.class, (var1x, var2) -> var0);
         var1.parameterTypes().addContextParameterLast(var0.getClass(), (var1x, var2) -> var0);
         var1.dependency(Plugin.class, var0);
         var1.dependency(var0.getClass(), var0);
      };
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> bukkitPermissions() {
      return (var0) -> var0.permissionFactory(BukkitPermissionFactory.INSTANCE);
   }

   public static @NotNull LampBuilderVisitor<BukkitCommandActor> brigadier(@NotNull JavaPlugin var0) {
      ArgumentTypes.Builder var1 = BukkitArgumentTypes.builder();
      return brigadier(var0, var1.build(), ActorFactory.defaultFactory(var0, Optional.empty()));
   }

   public static @NotNull LampBuilderVisitor<BukkitCommandActor> brigadier(@NotNull JavaPlugin var0, @NotNull ArgumentTypes<? super BukkitCommandActor> var1) {
      return brigadier(var0, var1, ActorFactory.defaultFactory(var0, Optional.empty()));
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> brigadier(@NotNull JavaPlugin var0, @NotNull ArgumentTypes<? super A> var1, @NotNull ActorFactory<A> var2) {
      return BukkitVersion.isBrigadierSupported() ? (var3) -> var3.hooks().onCommandRegistered(new BrigadierRegistryHook(var1, var2, var0)) : LampBuilderVisitor.nothing();
   }

   public static <A extends BukkitCommandActor> @NotNull LampBuilderVisitor<A> asyncTabCompletion(final @NotNull JavaPlugin var0, final @NotNull ActorFactory<A> var1) {
      return BukkitVersion.supportsAsyncCompletion() ? new LampBuilderVisitor<A>() {
         private boolean registered = false;

         public void visit(Lamp.@NotNull Builder<A> var1x) {
            var1x.hooks().onCommandRegistered((var3, var4) -> {
               if (!this.registered) {
                  this.registered = true;
                  Bukkit.getPluginManager().registerEvents(new AsyncPaperTabListener(var3.lamp(), var1), var0);
               }
            });
         }
      } : LampBuilderVisitor.nothing();
   }
}
