package revxrsal.commands.ktx;

import org.jetbrains.annotations.NotNull;
import revxrsal.commands.Lamp;
import revxrsal.commands.LampBuilderVisitor;
import revxrsal.commands.command.CommandActor;
import revxrsal.commands.reflect.ktx.KotlinConstants;

public enum KotlinFeatureRegistry implements LampBuilderVisitor<CommandActor> {
   INSTANCE;

   public void visit(Lamp.@NotNull Builder<CommandActor> var1) {
      if (KotlinConstants.continuation() != null) {
         var1.accept(SuspendFunctionsSupport.INSTANCE);
      }

   }
}
