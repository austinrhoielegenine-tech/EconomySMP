package com.zuq3r.core.revxrsal.commands.ktx;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.LampBuilderVisitor;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.reflect.ktx.KotlinConstants;

public enum KotlinFeatureRegistry implements LampBuilderVisitor<CommandActor> {
   INSTANCE;

   public void visit(Lamp.@NotNull Builder<CommandActor> var1) {
      if (KotlinConstants.continuation() != null) {
         var1.accept(SuspendFunctionsSupport.INSTANCE);
      }

   }
}
