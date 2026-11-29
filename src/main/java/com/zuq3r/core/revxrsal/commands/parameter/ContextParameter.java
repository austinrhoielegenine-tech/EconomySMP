package com.zuq3r.core.revxrsal.commands.parameter;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.ClassContextParameterFactory;

@FunctionalInterface
public interface ContextParameter<A extends CommandActor, T> {
   T resolve(@NotNull CommandParameter var1, @NotNull ExecutionContext<A> var2);

   @FunctionalInterface
   public interface Factory<A extends CommandActor> extends ParameterFactory {
      static <A extends CommandActor, T> @NotNull Factory<A> forType(@NotNull Class<T> var0, @NotNull ContextParameter<A, T> var1) {
         return new ClassContextParameterFactory(var0, var1, false);
      }

      static <A extends CommandActor, T> @NotNull Factory<A> forTypeAndSubclasses(@NotNull Class<T> var0, @NotNull ContextParameter<A, T> var1) {
         return new ClassContextParameterFactory(var0, var1, true);
      }

      <T> @Nullable ContextParameter<A, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<A> var3);
   }
}
