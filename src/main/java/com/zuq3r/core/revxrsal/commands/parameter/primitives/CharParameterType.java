package com.zuq3r.core.revxrsal.commands.parameter.primitives;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.PrioritySpec;
import com.zuq3r.core.revxrsal.commands.parameter.StringParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

public final class CharParameterType implements ParameterType<CommandActor, Character> {
   private static final PrioritySpec PRIORITY = PrioritySpec.lowest().toBuilder().higherThan(StringParameterType.class).build();

   public Character parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      return var1.read();
   }

   public @NotNull PrioritySpec parsePriority() {
      return PRIORITY;
   }
}
