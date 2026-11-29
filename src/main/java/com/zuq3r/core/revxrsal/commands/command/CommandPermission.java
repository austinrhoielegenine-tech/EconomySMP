package com.zuq3r.core.revxrsal.commands.command;

import java.lang.annotation.Annotation;
import java.util.function.Function;
import java.util.function.Predicate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.exception.NoPermissionException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.util.Classes;

@FunctionalInterface
public interface CommandPermission<A extends CommandActor> extends Predicate<A> {
   static <A extends CommandActor> CommandPermission<A> alwaysTrue() {
      return (var0) -> true;
   }

   boolean isExecutableBy(@NotNull A var1);

   default boolean test(A var1) {
      return this.isExecutableBy(var1);
   }

   default void throwMissingPermission(@NotNull ExecutionContext<A> var1) {
      throw new NoPermissionException(var1.command());
   }

   @FunctionalInterface
   public interface Factory<A extends CommandActor> {
      static <A extends CommandActor, T extends Annotation> Factory<A> forAnnotation(@NotNull Class<T> var0, @NotNull Function<T, @Nullable CommandPermission<A>> var1) {
         Classes.checkRetention(var0);
         return (var2, var3) -> {
            Annotation var4 = var2.get(var0);
            return var4 != null ? (CommandPermission)var1.apply(var4) : null;
         };
      }

      @Nullable CommandPermission<A> create(@NotNull AnnotationList var1, @NotNull Lamp<A> var2);
   }
}
