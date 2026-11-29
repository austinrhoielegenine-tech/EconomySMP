package com.zuq3r.core.revxrsal.commands.autocomplete;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;

final class WrapperAsyncSuggestionProvider<A extends CommandActor> implements SuggestionProvider<A>, AsyncSuggestionProvider<A> {
   private final @NotNull AsyncSuggestionProvider<A> provider;

   public WrapperAsyncSuggestionProvider(@NotNull AsyncSuggestionProvider<A> var1) {
      this.provider = var1;
   }

   public @NotNull Collection<String> getSuggestions(@NotNull ExecutionContext<A> var1) {
      try {
         return (Collection)this.provider.getSuggestionsAsync(var1).get();
      } catch (Throwable var3) {
         throw var3;
      }
   }

   public @NotNull CompletableFuture<Collection<String>> getSuggestionsAsync(@NotNull ExecutionContext<A> var1) {
      return this.provider.getSuggestionsAsync(var1);
   }
}
