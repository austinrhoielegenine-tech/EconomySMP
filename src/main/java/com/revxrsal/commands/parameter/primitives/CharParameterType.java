package com.revxrsal.commands.parameter.primitives;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ExecutionContext;
import com.revxrsal.commands.parameter.ParameterType;
import com.revxrsal.commands.parameter.PrioritySpec;
import com.revxrsal.commands.parameter.StringParameterType;
import com.revxrsal.commands.stream.MutableStringStream;

public final class CharParameterType implements ParameterType<CommandActor, Character> {
   private static final PrioritySpec PRIORITY = PrioritySpec.lowest().toBuilder().higherThan(StringParameterType.class).build();

   public Character parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      return var1.read();
   }

   public @NotNull PrioritySpec parsePriority() {
      return PRIORITY;
   }
}
