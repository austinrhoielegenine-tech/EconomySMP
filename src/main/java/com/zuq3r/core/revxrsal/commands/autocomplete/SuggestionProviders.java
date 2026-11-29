package com.zuq3r.core.revxrsal.commands.autocomplete;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;

public final class SuggestionProviders<A extends CommandActor> {
   private static final List<SuggestionProvider.Factory<?>> DEFAULT_FACTORIES;
   private final List<SuggestionProvider.Factory<? super A>> factories;
   private final int lastIndex;

   private SuggestionProviders(Builder<A> var1) {
      ArrayList var2 = new ArrayList(var1.factories.size() + DEFAULT_FACTORIES.size());
      var2.addAll(var1.factories);
      var2.addAll(DEFAULT_FACTORIES);
      this.factories = var2;
      this.lastIndex = var1.lastIndex;
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public static <A extends CommandActor> @NotNull Builder<A> builder() {
      return new Builder<A>();
   }

   public @NotNull SuggestionProvider<A> provider(@NotNull CommandParameter var1, @NotNull Lamp<A> var2) {
      Preconditions.notNull(var1, "parameter");
      Preconditions.notNull(var2, "Lamp");
      return this.provider(var1.fullType(), var1.annotations(), var2);
   }

   public @NotNull SuggestionProvider<A> provider(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<A> var3) {
      Preconditions.notNull(var1, "type");
      Preconditions.notNull(var2, "annotations");
      Preconditions.notNull(var3, "Lamp");

      for(SuggestionProvider.Factory var5 : this.factories) {
         SuggestionProvider var6 = var5.create(var1, var2, var3);
         if (var6 != null) {
            return var6;
         }
      }

      return SuggestionProvider.<A>empty();
   }

   public @NotNull SuggestionProvider<A> findNextProvider(@NotNull Type var1, @NotNull AnnotationList var2, SuggestionProvider.@NotNull Factory<? super A> var3, @NotNull Lamp<A> var4) {
      int var5 = this.factories.indexOf(var3);
      if (var5 == -1) {
         throw new IllegalArgumentException("Don't know how to skip past unknown provider factory: " + var5 + " (it isn't registered?)");
      } else {
         int var6 = var5 + 1;

         for(int var7 = this.factories.size(); var6 < var7; ++var6) {
            SuggestionProvider.Factory var8 = (SuggestionProvider.Factory)this.factories.get(var6);
            SuggestionProvider var9 = var8.create(var1, var2, var4);
            if (var9 != null) {
               return var9;
            }
         }

         return SuggestionProvider.<A>empty();
      }
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public @NotNull Builder<A> toBuilder() {
      Builder var1 = new Builder();

      for(int var2 = 0; var2 < this.lastIndex; ++var2) {
         var1.addProviderFactory((SuggestionProvider.Factory)this.factories.get(var2));
      }

      int var4 = this.lastIndex;

      for(int var3 = this.factories.size() - DEFAULT_FACTORIES.size(); var4 < var3; ++var4) {
         var1.addProviderFactoryLast((SuggestionProvider.Factory)this.factories.get(var4));
      }

      return var1;
   }

   static {
      DEFAULT_FACTORIES = Arrays.asList(SuggestAnnotationProviderFactory.INSTANCE, SuggestWithProviderFactory.INSTANCE);
   }

   public static class Builder<A extends CommandActor> {
      private final List<SuggestionProvider.Factory<? super A>> factories = new ArrayList();
      private int lastIndex = 0;

      public @NotNull Builder<A> addProvider(@NotNull Class<?> var1, @NotNull SuggestionProvider<A> var2) {
         this.addProviderFactory(SuggestionProvider.Factory.forType(var1, var2));
         return this;
      }

      public @NotNull Builder<A> addProviderLast(@NotNull Class<?> var1, @NotNull SuggestionProvider<A> var2) {
         Preconditions.notNull(var1, "type");
         this.addProviderFactoryLast(SuggestionProvider.Factory.forType(var1, var2));
         return this;
      }

      public <L extends Annotation> @NotNull Builder<A> addProviderForAnnotation(@NotNull Class<L> var1, @NotNull Function<L, SuggestionProvider<A>> var2) {
         this.addProviderFactory(SuggestionProvider.Factory.forAnnotation(var1, var2));
         return this;
      }

      public <L extends Annotation> @NotNull Builder<A> addProviderForAnnotationLast(@NotNull Class<L> var1, @NotNull Function<L, SuggestionProvider<A>> var2) {
         this.addProviderFactoryLast(SuggestionProvider.Factory.forAnnotation(var1, var2));
         return this;
      }

      public Builder<A> addProviderFactory(SuggestionProvider.@NotNull Factory<? super A> var1) {
         Preconditions.notNull(var1, "factory");
         this.factories.add(this.lastIndex++, var1);
         return this;
      }

      public Builder<A> addProviderFactoryLast(SuggestionProvider.@NotNull Factory<? super A> var1) {
         Preconditions.notNull(var1, "factory");
         this.factories.add(var1);
         return this;
      }

      @Contract(
         pure = true,
         value = "-> new"
      )
      public @NotNull SuggestionProviders<A> build() {
         return new SuggestionProviders<A>(this);
      }
   }
}
