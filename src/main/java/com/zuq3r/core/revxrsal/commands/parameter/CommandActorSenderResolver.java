package com.zuq3r.core.revxrsal.commands.parameter;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandParameter;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.process.SenderResolver;

@Internal
public enum CommandActorSenderResolver implements SenderResolver<CommandActor> {
   INSTANCE;

   public boolean isSenderType(@NotNull CommandParameter var1) {
      return CommandActor.class.isAssignableFrom(var1.type());
   }

   public @NotNull Object getSender(@NotNull Class<?> var1, @NotNull CommandActor var2, @NotNull ExecutableCommand<CommandActor> var3) {
      return var2;
   }
}
