package com.zuq3r.core.revxrsal.commands.parameter;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.annotation.Length;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.exception.InvalidStringSizeException;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;
import com.zuq3r.core.revxrsal.commands.process.ParameterValidator;

@Internal
public enum LengthChecker implements ParameterValidator<CommandActor, String> {
   INSTANCE;

   public void validate(@NotNull CommandActor var1, String var2, @NotNull ParameterNode<CommandActor, String> var3, @NotNull Lamp<CommandActor> var4) {
      Length var5 = (Length)var3.annotations().get(Length.class);
      if (var5 != null) {
         if (var2.length() > var5.max() || var2.length() < var5.min()) {
            throw new InvalidStringSizeException(var5.min(), var5.max(), var2);
         }
      }
   }
}
