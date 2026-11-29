package com.revxrsal.commands.parameter.primitives;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.autocomplete.SuggestionProvider;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ExecutionContext;
import com.revxrsal.commands.parameter.ParameterType;
import com.revxrsal.commands.parameter.PrioritySpec;
import com.revxrsal.commands.stream.MutableStringStream;

public final class BooleanParameterType implements ParameterType<CommandActor, Boolean> {
   private static final SuggestionProvider<CommandActor> SUGGESTIONS = SuggestionProvider.of("true", "false");

   public Boolean parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      return var1.readBoolean();
   }

   public @NotNull SuggestionProvider<CommandActor> defaultSuggestions() {
      return SUGGESTIONS;
   }

   public @NotNull PrioritySpec parsePriority() {
      return PrioritySpec.highest();
   }
}
