package com.zuq3r.core.revxrsal.commands.autocomplete;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.SuggestWith;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.util.InstanceCreator;

enum SuggestWithProviderFactory implements SuggestionProvider.Factory<CommandActor> {
   INSTANCE;

   public @Nullable SuggestionProvider<CommandActor> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      SuggestWith var4 = (SuggestWith)var2.get(SuggestWith.class);
      if (var4 == null) {
         return null;
      } else {
         BaseSuggestionProvider var5 = (BaseSuggestionProvider)InstanceCreator.create(var4.value());
         if (var5 instanceof SuggestionProvider) {
            SuggestionProvider var8 = (SuggestionProvider)var5;
            return var8;
         } else if (var5 instanceof SuggestionProvider.Factory) {
            SuggestionProvider.Factory var7 = (SuggestionProvider.Factory)var5;
            return var7.create(var1, var2, var3);
         } else if (var5 instanceof AsyncSuggestionProvider) {
            AsyncSuggestionProvider var6 = (AsyncSuggestionProvider)var5;
            return SuggestionProvider.<CommandActor>fromAsync(var6);
         } else {
            throw new IllegalArgumentException("Don't know how to create a SuggestionProvider from " + var5);
         }
      }
   }
}
