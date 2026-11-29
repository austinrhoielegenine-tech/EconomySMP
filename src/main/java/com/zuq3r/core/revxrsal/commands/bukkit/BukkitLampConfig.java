package com.zuq3r.core.revxrsal.commands.bukkit;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;
import com.zuq3r.core.net.kyori.adventure.platform.bukkit.BukkitAudiences;
import com.zuq3r.core.net.kyori.adventure.text.ComponentLike;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.LampBuilderVisitor;
import com.zuq3r.core.revxrsal.commands.brigadier.types.ArgumentTypes;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.ActorFactory;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.brigadier.BukkitArgumentTypes;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitVersion;
import com.zuq3r.core.revxrsal.commands.process.MessageSender;
import com.zuq3r.core.revxrsal.commands.util.Lazy;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class BukkitLampConfig<A extends BukkitCommandActor> implements LampBuilderVisitor<A> {
   private final ActorFactory<A> actorFactory;
   private final Supplier<ArgumentTypes<A>> argumentTypes;
   private final JavaPlugin plugin;
   private final String fallbackPrefix;
   private final boolean disableBrigadier;
   private final boolean disableAsyncCompletion;

   public static <A extends BukkitCommandActor> Builder<A> builder(@NotNull JavaPlugin var0) {
      Preconditions.notNull(var0, "plugin");
      return new Builder<A>(var0);
   }

   public static BukkitLampConfig<BukkitCommandActor> createDefault(@NotNull JavaPlugin var0) {
      Preconditions.notNull(var0, "plugin");
      return new BukkitLampConfig<BukkitCommandActor>(ActorFactory.defaultFactory(var0, Optional.empty()), () -> BukkitArgumentTypes.builder().build(), var0, var0.getName(), false, false);
   }

   public void visit(Lamp.@NotNull Builder<A> var1) {
      var1.accept(BukkitVisitors.legacyColorCodes()).accept(BukkitVisitors.bukkitSenderResolver()).accept(BukkitVisitors.bukkitParameterTypes(!this.disableBrigadier)).accept(BukkitVisitors.bukkitExceptionHandler()).accept(BukkitVisitors.bukkitPermissions()).accept(BukkitVisitors.registrationHooks(this.plugin, this.actorFactory, this.fallbackPrefix)).accept(BukkitVisitors.pluginContextParameters(this.plugin));
      if (!this.disableAsyncCompletion) {
         var1.accept(BukkitVisitors.asyncTabCompletion(this.plugin, this.actorFactory));
      }

      if (BukkitVersion.isBrigadierSupported() && !this.disableBrigadier) {
         var1.accept(BukkitVisitors.brigadier(this.plugin, (ArgumentTypes)this.argumentTypes.get(), this.actorFactory));
      }

   }

   public BukkitLampConfig(ActorFactory<A> var1, Supplier<ArgumentTypes<A>> var2, JavaPlugin var3, String var4, boolean var5, boolean var6) {
      this.actorFactory = var1;
      this.argumentTypes = var2;
      this.plugin = var3;
      this.fallbackPrefix = var4;
      this.disableBrigadier = var5;
      this.disableAsyncCompletion = var6;
   }

   public static class Builder<A extends BukkitCommandActor> {
      private final Supplier<ArgumentTypes.Builder<A>> argumentTypes = Lazy.<ArgumentTypes.Builder<A>>of(() -> BukkitArgumentTypes.builder());
      private final @NotNull JavaPlugin plugin;
      private ActorFactory<A> actorFactory;
      private boolean disableBrigadier;
      private String fallbackPrefix;
      private Optional<BukkitAudiences> audiences;
      private @Nullable MessageSender<A, ComponentLike> messageSender;
      private boolean disableAsyncCompletion = true;

      Builder(@NotNull JavaPlugin var1) {
         this.plugin = var1;
         this.fallbackPrefix = var1.getName();
      }

      public @NotNull Builder<A> actorFactory(@NotNull ActorFactory<A> var1) {
         this.actorFactory = var1;
         return this;
      }

      public ArgumentTypes.@NotNull Builder<A> argumentTypes() {
         return (ArgumentTypes.Builder)this.argumentTypes.get();
      }

      public @NotNull Builder<A> argumentTypes(@NotNull Consumer<ArgumentTypes.Builder<A>> var1) {
         var1.accept(this.argumentTypes.get());
         return this;
      }

      public @NotNull Builder<A> disableBrigadier() {
         return this.disableBrigadier(true);
      }

      public @NotNull Builder<A> disableAsyncCompletion() {
         return this.disableAsyncCompletion(true);
      }

      public @NotNull Builder<A> enableAsyncCompletion() {
         return this.disableAsyncCompletion(false);
      }

      public @NotNull Builder<A> disableBrigadier(boolean var1) {
         this.disableBrigadier = var1;
         return this;
      }

      public @NotNull Builder<A> disableAsyncCompletion(boolean var1) {
         this.disableAsyncCompletion = var1;
         return this;
      }

      public @NotNull Builder<A> fallbackPrefix(String var1) {
         this.fallbackPrefix = var1;
         return this;
      }

      public @NotNull Builder<A> audiences(@NotNull BukkitAudiences var1) {
         this.audiences = Optional.of(var1);
         return this;
      }

      public @NotNull Builder<A> messageSender(@Nullable MessageSender<? super A, ComponentLike> var1) {
         this.messageSender = var1;
         return this;
      }

      @Contract("-> new")
      public @NotNull BukkitLampConfig<A> build() {
         if (this.actorFactory == null) {
            this.actorFactory = (ActorFactory)ActorFactory.defaultFactory(this.plugin, this.audiences, this.messageSender);
         }

         return new BukkitLampConfig<A>(this.actorFactory, Lazy.of(() -> ((ArgumentTypes.Builder)this.argumentTypes.get()).build()), this.plugin, this.fallbackPrefix, this.disableBrigadier, this.disableAsyncCompletion);
      }
   }
}
