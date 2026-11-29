package com.zuq3r.core.revxrsal.commands.parameter.primitives;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.autocomplete.SuggestionProvider;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.PrioritySpec;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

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
