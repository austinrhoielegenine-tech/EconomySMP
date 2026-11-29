package com.zuq3r.core.revxrsal.commands.autocomplete;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.util.Classes;

@FunctionalInterface
public interface SuggestionProvider<A extends CommandActor> extends BaseSuggestionProvider {
   static <A extends CommandActor> @NotNull SuggestionProvider<A> empty() {
      return EmptySuggestionProvider.INSTANCE;
   }

   @Contract("_ -> new")
   static <A extends CommandActor> @NotNull SuggestionProvider<A> fromAsync(@NotNull AsyncSuggestionProvider<A> var0) {
      return new WrapperAsyncSuggestionProvider<A>(var0);
   }

   static <A extends CommandActor> @NotNull SuggestionProvider<A> of(String... var0) {
      if (var0 != null && var0.length != 0) {
         List var1 = Arrays.asList(var0);
         return (var1x) -> var1;
      } else {
         return empty();
      }
   }

   static <A extends CommandActor> @NotNull SuggestionProvider<A> of(@NotNull List<String> var0) {
      return var0.isEmpty() ? empty() : (var1) -> var0;
   }

   @NotNull Collection<String> getSuggestions(@NotNull ExecutionContext<A> var1);

   public interface Factory<A extends CommandActor> extends BaseSuggestionProvider {
      static <A extends CommandActor> Factory<? super A> forType(@NotNull Class<?> var0, @NotNull SuggestionProvider<A> var1) {
         return new ClassSuggestionProviderFactory<A>(var0, var1, false);
      }

      static <A extends CommandActor> Factory<? super A> forTypeAndSubclasses(@NotNull Class<?> var0, @NotNull SuggestionProvider<A> var1) {
         return new ClassSuggestionProviderFactory<A>(var0, var1, true);
      }

      static <A extends CommandActor, L extends Annotation> @NotNull @NotNull Factory<? super A> forAnnotation(@NotNull Class<L> var0, @NotNull Function<L, SuggestionProvider<A>> var1) {
         Classes.checkRetention(var0);
         return (var2, var3, var4) -> {
            Annotation var5 = var3.get(var0);
            return var5 != null ? (SuggestionProvider)var1.apply(var5) : null;
         };
      }

      @Nullable SuggestionProvider<A> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<A> var3);
   }
}
