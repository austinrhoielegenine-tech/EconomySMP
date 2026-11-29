package com.revxrsal.commands.ktx;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.Lamp;
import com.revxrsal.commands.LampBuilderVisitor;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.reflect.ktx.KotlinConstants;

public enum KotlinFeatureRegistry implements LampBuilderVisitor<CommandActor> {
   INSTANCE;

   public void visit(Lamp.@NotNull Builder<CommandActor> var1) {
      if (KotlinConstants.continuation() != null) {
         var1.accept(SuspendFunctionsSupport.INSTANCE);
      }

   }
}
