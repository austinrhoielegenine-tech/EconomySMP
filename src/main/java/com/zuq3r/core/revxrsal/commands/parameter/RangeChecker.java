package com.zuq3r.core.revxrsal.commands.parameter;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.Range;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.NumberNotInRangeException;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.process.ParameterValidator;

@Internal
public enum RangeChecker implements ParameterValidator<CommandActor, Number> {
   INSTANCE;

   public void validate(@NotNull CommandActor var1, Number var2, @NotNull ParameterNode<CommandActor, Number> var3, @NotNull Lamp<CommandActor> var4) {
      Range var5 = (Range)var3.annotations().get(Range.class);
      if (var5 != null) {
         if (var2 != null) {
            if (var2.doubleValue() > var5.max() || var2.doubleValue() < var5.min()) {
               throw new NumberNotInRangeException(var2, var5.min(), var5.max());
            }
         }
      }
   }
}
