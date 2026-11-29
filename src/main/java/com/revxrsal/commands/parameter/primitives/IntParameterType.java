package com.revxrsal.commands.parameter.primitives;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.node.ExecutionContext;
import com.revxrsal.commands.parameter.ParameterType;
import com.revxrsal.commands.parameter.PrioritySpec;
import com.revxrsal.commands.stream.MutableStringStream;

public final class IntParameterType implements ParameterType<CommandActor, Integer> {
   private static final PrioritySpec PRIORITY = PrioritySpec.builder().higherThan(DoubleParameterType.class).higherThan(FloatParameterType.class).higherThan(LongParameterType.class).build();

   public Integer parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      return var1.readInt();
   }

   public @NotNull PrioritySpec parsePriority() {
      return PRIORITY;
   }
}
