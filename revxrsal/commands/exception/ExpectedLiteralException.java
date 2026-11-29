package revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import revxrsal.commands.command.CommandActor;
import revxrsal.commands.node.LiteralNode;

public class ExpectedLiteralException extends InvalidValueException {
   private final @NotNull LiteralNode<CommandActor> node;

   public ExpectedLiteralException(@NotNull String var1, @NotNull LiteralNode<CommandActor> var2) {
      super(var1);
      this.node = var2;
   }

   public <A extends CommandActor> @NotNull LiteralNode<A> node() {
      return this.node;
   }
}
