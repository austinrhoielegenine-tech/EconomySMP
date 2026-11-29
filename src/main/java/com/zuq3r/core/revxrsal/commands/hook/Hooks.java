package com.zuq3r.core.revxrsal.commands.hook;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.util.Collections;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class Hooks<A extends CommandActor> {
   private final @Unmodifiable List<Hook> hooks;

   private Hooks(Builder<A> var1) {
      this.hooks = Collections.<Hook>copyList(var1.hooks);
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public static <A extends CommandActor> @NotNull Builder<A> builder() {
      return new Builder<A>();
   }

   private static @NotNull CancelHandle newCancelHandle() {
      return new BasicCancelHandle();
   }

   @Internal
   public boolean onCommandRegistered(@NotNull ExecutableCommand<A> var1) {
      CancelHandle var2 = newCancelHandle();

      for(Hook var4 : this.hooks) {
         if (var4 instanceof CommandRegisteredHook) {
            CommandRegisteredHook var5 = (CommandRegisteredHook)var4;
            var5.onRegistered(var1, var2);
         }
      }

      return !var2.wasCancelled();
   }

   @Internal
   public boolean onCommandUnregistered(@NotNull ExecutableCommand<A> var1) {
      CancelHandle var2 = newCancelHandle();

      for(Hook var4 : this.hooks) {
         if (var4 instanceof CommandUnregisteredHook) {
            CommandUnregisteredHook var5 = (CommandUnregisteredHook)var4;
            var5.onUnregistered(var1, var2);
         }
      }

      return !var2.wasCancelled();
   }

   @Internal
   public boolean onCommandExecuted(@NotNull ExecutableCommand<A> var1, @NotNull ExecutionContext<A> var2) {
      CancelHandle var3 = newCancelHandle();

      for(Hook var5 : this.hooks) {
         if (var5 instanceof CommandExecutedHook) {
            CommandExecutedHook var6 = (CommandExecutedHook)var5;
            var6.onExecuted(var1, var2, var3);
         }
      }

      return !var3.wasCancelled();
   }

   @Internal
   public void onPostCommandExecuted(@NotNull ExecutableCommand<A> var1, @NotNull ExecutionContext<A> var2) {
      for(Hook var4 : this.hooks) {
         if (var4 instanceof PostCommandExecutedHook) {
            PostCommandExecutedHook var5 = (PostCommandExecutedHook)var4;
            var5.onPostExecuted(var1, var2);
         }
      }

   }

   public static class Builder<A extends CommandActor> {
      private final List<Hook> hooks = new ArrayList();

      public @NotNull Builder<A> onCommandExecuted(@NotNull CommandExecutedHook<? super A> var1) {
         return this.hook(var1);
      }

      public @NotNull Builder<A> onPostCommandExecuted(@NotNull PostCommandExecutedHook<? super A> var1) {
         return this.hook(var1);
      }

      public @NotNull Builder<A> onCommandRegistered(@NotNull CommandRegisteredHook<? super A> var1) {
         return this.hook(var1);
      }

      public @NotNull Builder<A> onCommandUnregistered(@NotNull CommandUnregisteredHook<? super A> var1) {
         return this.hook(var1);
      }

      private @NotNull Builder<A> hook(@NotNull Hook var1) {
         Preconditions.notNull(var1, "hook");
         this.hooks.add(var1);
         return this;
      }

      @Contract(
         value = "-> new",
         pure = true
      )
      public @NotNull Hooks<A> build() {
         return new Hooks<A>(this);
      }
   }

   private static final class BasicCancelHandle implements CancelHandle {
      private boolean cancelled;

      private BasicCancelHandle() {
         this.cancelled = false;
      }

      public boolean wasCancelled() {
         return this.cancelled;
      }

      public void cancel() {
         this.cancelled = true;
      }
   }
}
