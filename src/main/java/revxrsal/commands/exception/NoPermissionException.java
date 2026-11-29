package revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import revxrsal.commands.command.CommandActor;
import revxrsal.commands.node.RequiresPermission;

@ThrowableFromCommand
public class NoPermissionException extends RuntimeException {
   private final @NotNull RequiresPermission<?> target;

   public NoPermissionException(@NotNull RequiresPermission<?> var1) {
      this.target = var1;
   }

   public <A extends CommandActor> @NotNull RequiresPermission<A> target() {
      return this.target;
   }
}
