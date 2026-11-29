package com.zuq3r.core.revxrsal.commands.parameter.primitives;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.PrioritySpec;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

public final class LongParameterType implements ParameterType<CommandActor, Long> {
   private static final PrioritySpec PRIORITY = PrioritySpec.builder().higherThan(DoubleParameterType.class).higherThan(FloatParameterType.class).build();

   public Long parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      return var1.readLong();
   }

   public @NotNull PrioritySpec parsePriority() {
      return PRIORITY;
   }
}
