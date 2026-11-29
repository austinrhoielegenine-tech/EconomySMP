package com.zuq3r.core.revxrsal.commands.parameter.primitives;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.parameter.PrioritySpec;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;

public final class ShortParameterType implements ParameterType<CommandActor, Short> {
   private static final PrioritySpec PRIORITY = PrioritySpec.builder().higherThan(DoubleParameterType.class).higherThan(FloatParameterType.class).higherThan(LongParameterType.class).higherThan(IntParameterType.class).build();

   public Short parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      return var1.readShort();
   }

   public @NotNull PrioritySpec parsePriority() {
      return PRIORITY;
   }
}
