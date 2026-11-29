package revxrsal.commands.parameter.primitives;

import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import revxrsal.commands.command.CommandActor;
import revxrsal.commands.exception.InvalidUUIDException;
import revxrsal.commands.node.ExecutionContext;
import revxrsal.commands.parameter.ParameterType;
import revxrsal.commands.stream.MutableStringStream;

public final class UUIDParameterType implements ParameterType<CommandActor, UUID> {
   public UUID parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<CommandActor> var2) {
      String var3 = var1.readUnquotedString();

      try {
         return UUID.fromString(var3);
      } catch (IllegalArgumentException var5) {
         throw new InvalidUUIDException(var3);
      }
   }
}
