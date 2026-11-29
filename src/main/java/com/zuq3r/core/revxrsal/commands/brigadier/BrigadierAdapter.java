package com.zuq3r.core.revxrsal.commands.brigadier;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType.StringType;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.IntegerSuggestion;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.autocomplete.AsyncSuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.Potential;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Strings;

public final class BrigadierAdapter {
   public static <S, A extends CommandActor> @Nullable SuggestionProvider<S> createSuggestionProvider(ParameterNode<A, ?> var0, BrigadierConverter<A, S> var1) {
      com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider var2 = var0.suggestions();
      if (var2.equals(com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider.empty())) {
         if (var0.parameterType() instanceof BrigadierParameterType) {
            BrigadierParameterType var4 = (BrigadierParameterType)var0.parameterType();
            ArgumentType var10000 = var4.argumentType;
            return var10000::listSuggestions;
         } else {
            return null;
         }
      } else {
         String var3 = var0.description() == null ? var0.name() : var0.description();
         return (var4x, var5) -> {
            CommandActor var6 = var1.createActor(var4x.getSource(), var0.lamp());
            LiteralMessage var7 = new LiteralMessage(var3);
            String var8 = var4x.getInput();
            MutableStringStream var9 = StringStream.createMutable(var8.startsWith("/") ? var8.substring(1) : var8);
            if (var9.peekUnquotedString().indexOf(58) != -1) {
               var9 = StringStream.createMutable(Strings.stripNamespace(var8));
            }

            Potential var10 = var0.command().test(var6, var9.toMutableCopy());
            if (var2 instanceof AsyncSuggestionProvider) {
               return provideAsyncCompletions((AsyncSuggestionProvider)var2, var5, var10.context(), var7);
            } else {
               List var11 = (List)var2.getSuggestions(var10.context()).stream().sorted(String.CASE_INSENSITIVE_ORDER).distinct().map((var2x) -> toSuggestion(var2x, var5, var7)).collect(Collectors.toList());
               return CompletableFuture.completedFuture(Suggestions.create(var5.getInput(), var11));
            }
         };
      }
   }

   public static <A extends CommandActor> @NotNull CompletableFuture<Suggestions> provideAsyncCompletions(@NotNull AsyncSuggestionProvider<A> var0, @NotNull SuggestionsBuilder var1, @NotNull ExecutionContext<A> var2, @Nullable Message var3) {
      CompletableFuture var4 = var0.getSuggestionsAsync(var2);
      return var4.thenApply((var2x) -> Suggestions.create(var1.getInput(), (Collection)var2x.stream().sorted(String.CASE_INSENSITIVE_ORDER).distinct().map((var2) -> toSuggestion(var2, var1, var3)).collect(Collectors.toList())));
   }

   private static @NotNull Suggestion toSuggestion(@NotNull String var0, @NotNull SuggestionsBuilder var1, @Nullable Message var2) {
      try {
         int var3 = Integer.parseInt(var0);
         return new IntegerSuggestion(StringRange.between(var1.getStart(), var1.getInput().length()), var3, var2);
      } catch (NumberFormatException var4) {
         return new Suggestion(StringRange.between(var1.getStart(), var1.getInput().length()), var0, var2);
      }
   }

   public static <A extends CommandActor, T> @NotNull ParameterType<A, T> toParameterType(@NotNull ArgumentType<T> var0) {
      return new BrigadierParameterType<A, T>(var0);
   }

   private static final class BrigadierParameterType<A extends CommandActor, T> implements ParameterType<A, T> {
      private final ArgumentType<T> argumentType;

      private BrigadierParameterType(ArgumentType<T> var1) {
         this.argumentType = var1;
      }

      public boolean isGreedy() {
         if (this.argumentType instanceof StringArgumentType) {
            StringArgumentType var1 = (StringArgumentType)this.argumentType;
            return var1.getType() == StringType.GREEDY_PHRASE;
         } else {
            return false;
         }
      }

      public T parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<A> var2) {
         try {
            StringReader var3 = new StringReader(var1.source());
            var3.setCursor(var1.position());
            Object var4 = this.argumentType.parse(var3);
            var1.setPosition(var3.getCursor());
            return (T)var4;
         } catch (Throwable var5) {
            throw var5;
         }
      }

      public ArgumentType<T> argumentType() {
         return this.argumentType;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 != null && var1.getClass() == this.getClass()) {
            BrigadierParameterType var2 = (BrigadierParameterType)var1;
            return Objects.equals(this.argumentType, var2.argumentType);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return Objects.hash(new Object[]{this.argumentType});
      }

      public String toString() {
         return "BrigadierParameterType[argumentType=" + this.argumentType + ']';
      }
   }
}
