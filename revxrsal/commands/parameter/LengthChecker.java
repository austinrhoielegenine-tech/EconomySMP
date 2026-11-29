package revxrsal.commands.parameter;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import revxrsal.commands.Lamp;
import revxrsal.commands.annotation.Length;
import revxrsal.commands.command.CommandActor;
import revxrsal.commands.exception.InvalidStringSizeException;
import revxrsal.commands.node.ParameterNode;
import revxrsal.commands.process.ParameterValidator;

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
