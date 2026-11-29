package com.zuq3r.core.revxrsal.commands.node;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnmodifiableView;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Classes;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

class BasicExecutionContext<A extends CommandActor> implements ExecutionContext<A> {
   protected final ExecutableCommand<A> command;
   protected final StringStream input;
   protected final A actor;
   protected final Map<String, Object> resolvedArguments = new LinkedHashMap();

   public BasicExecutionContext(ExecutableCommand<A> var1, StringStream var2, A var3) {
      this.command = var1;
      this.input = var2;
      this.actor = var3;
   }

   public @NotNull A actor() {
      return this.actor;
   }

   public @NotNull Lamp<A> lamp() {
      return this.command.lamp();
   }

   public @NotNull ExecutableCommand<A> command() {
      return this.command;
   }

   public @NotNull @UnmodifiableView Map<String, Object> resolvedArguments() {
      return this.resolvedArguments;
   }

   public @NotNull StringStream input() {
      return this.input;
   }

   public <T> @Nullable T getResolvedArgumentOrNull(@NotNull Class<T> var1) {
      Preconditions.notNull(var1, "argument type");
      var1 = Classes.wrap(var1);

      for(Object var3 : this.resolvedArguments.values()) {
         if (var3 != null && var1.isAssignableFrom(var3.getClass())) {
            return (T)var3;
         }
      }

      return null;
   }

   public <T> @Nullable T getResolvedArgumentOrNull(@NotNull String var1) {
      Preconditions.notNull(var1, "argument name");
      return (T)this.resolvedArguments.get(var1);
   }
}
