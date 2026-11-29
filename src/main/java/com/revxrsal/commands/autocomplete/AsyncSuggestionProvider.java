package com.revxrsal.commands.autocomplete;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ExecutionContext;

@FunctionalInterface
public interface AsyncSuggestionProvider<A extends CommandActor> extends BaseSuggestionProvider {
   static <A extends CommandActor> @NotNull AsyncSuggestionProvider<A> from(@NotNull SuggestionProvider<A> var0) {
      return (var1) -> CompletableFuture.supplyAsync(() -> var0.getSuggestions(var1));
   }

   @NotNull CompletableFuture<Collection<String>> getSuggestionsAsync(@NotNull ExecutionContext<A> var1);
}
