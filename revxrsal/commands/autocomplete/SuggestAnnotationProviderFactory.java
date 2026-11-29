package revxrsal.commands.autocomplete;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import revxrsal.commands.Lamp;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.annotation.list.AnnotationList;
import revxrsal.commands.command.CommandActor;

enum SuggestAnnotationProviderFactory implements SuggestionProvider.Factory<CommandActor> {
   INSTANCE;

   public @Nullable SuggestionProvider<CommandActor> create(@NotNull Type var1, @NotNull AnnotationList var2, @NotNull Lamp<CommandActor> var3) {
      Suggest var4 = (Suggest)var2.get(Suggest.class);
      return var4 == null ? null : SuggestionProvider.of(var4.value());
   }
}
