package com.zuq3r.core.revxrsal.commands.node;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnmodifiableView;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public interface ExecutionContext<A extends CommandActor> {
   @Contract("_,_,_ -> new")
   static <A extends CommandActor> @NotNull MutableExecutionContext<A> createMutable(@NotNull ExecutableCommand<A> var0, @NotNull A var1, @NotNull StringStream var2) {
      Preconditions.notNull(var0, "command");
      Preconditions.notNull(var1, "actor");
      Preconditions.notNull(var2, "input");
      return new BasicMutableExecutionContext<A>(var0, var2, var1);
   }

   @Contract("_,_,_ -> new")
   static <A extends CommandActor> @NotNull ExecutionContext<A> create(@NotNull ExecutableCommand<A> var0, @NotNull A var1, @NotNull StringStream var2) {
      Preconditions.notNull(var0, "command");
      Preconditions.notNull(var1, "actor");
      Preconditions.notNull(var2, "input");
      return new BasicExecutionContext<A>(var0, var2, var1);
   }

   @NotNull A actor();

   @NotNull Lamp<A> lamp();

   @NotNull ExecutableCommand<A> command();

   @NotNull @UnmodifiableView Map<String, Object> resolvedArguments();

   @NotNull StringStream input();

   <T> @Nullable T getResolvedArgumentOrNull(@NotNull String var1);

   <T> @Nullable T getResolvedArgumentOrNull(@NotNull Class<T> var1);

   default <T> @NotNull T getResolvedArgument(@NotNull String var1) {
      Object var2 = this.getResolvedArgumentOrNull(var1);
      return (T)var2;
   }

   default <T> @NotNull T getResolvedArgument(@NotNull Class<T> var1) {
      Object var2 = this.getResolvedArgumentOrNull(var1);
      if (var2 == null) {
         List var3 = (List)this.resolvedArguments().values().stream().filter(Objects::nonNull).map(Object::getClass).collect(Collectors.toList());
         throw new IllegalArgumentException("Couldn't find an argument that matches the type " + var1 + ". Available types: " + var3);
      } else {
         return (T)var2;
      }
   }
}
