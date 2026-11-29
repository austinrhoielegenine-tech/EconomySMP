package revxrsal.commands.command;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import revxrsal.commands.node.ExecutionContext;
import revxrsal.commands.process.CommandCondition;

@Internal
public enum PermissionConditionChecker implements CommandCondition<CommandActor> {
   INSTANCE;

   public void test(@NotNull ExecutionContext<CommandActor> var1) {
      if (!var1.command().permission().isExecutableBy(var1.actor())) {
         var1.command().permission().throwMissingPermission(var1);
      }

   }
}
