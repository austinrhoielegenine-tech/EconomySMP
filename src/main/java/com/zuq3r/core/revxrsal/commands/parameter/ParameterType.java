package com.zuq3r.core.revxrsal.commands.parameter;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.builtins.ClassParameterTypeFactory;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

@FunctionalInterface
public interface ParameterType<A extends CommandActor, T> extends BaseParameterType {
   T parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<@NotNull A> var2);

   default @NotNull SuggestionProvider<@NotNull A> defaultSuggestions() {
      return SuggestionProvider.<A>empty();
   }

   default @NotNull PrioritySpec parsePriority() {
      return PrioritySpec.defaultPriority();
   }

   default boolean isGreedy() {
      return false;
   }

   public interface Factory<A extends CommandActor> extends ParameterFactory, BaseParameterType {
      static <A extends CommandActor, T> @NotNull Factory<A> forType(@NotNull Class<T> var0, @NotNull ParameterType<A, T> var1) {
         return new ClassParameterTypeFactory(var0, var1, false);
      }

      static <A extends CommandActor, T> @NotNull Factory<A> forTypeAndSubclasses(@NotNull Class<T> var0, @NotNull ParameterType<A, T> var1) {
         return new ClassParameterTypeFactory(var0, var1, true);
      }

      <T> @Nullable ParameterType<A, T> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<A> var3);
   }
}
