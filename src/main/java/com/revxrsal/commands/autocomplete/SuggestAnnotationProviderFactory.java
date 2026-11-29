package com.revxrsal.commands.autocomplete;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.revxrsal.commands.Lamp;
import com.revxrsal.commands.annotation.Suggest;
import com.revxrsal.commands.annotation.list.AnnotationList;
import com.revxrsal.commands.command.CommandActor;

enum SuggestAnnotationProviderFactory implements SuggestionProvider.Factory<CommandActor> {
   INSTANCE;

   public @Nullable SuggestionProvider<CommandActor> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Suggest var4 = (Suggest)var2.get(Suggest.class);
      return var4 == null ? null : SuggestionProvider.of(var4.value());
   }
}
