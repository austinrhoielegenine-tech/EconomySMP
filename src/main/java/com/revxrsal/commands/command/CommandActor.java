package com.revxrsal.commands.command;

import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.Lamp;
import com.revxrsal.commands.process.MessageSender;

public interface CommandActor {
   @NotNull String name();

   @NotNull UUID uniqueId();

   default void reply(@NotNull String var1) {
      MessageSender var2 = this.lamp().messageSender();
      var2.send(this, var1);
   }

   void sendRawMessage(@NotNull String var1);

   default void error(@NotNull String var1) {
      MessageSender var2 = this.lamp().errorSender();
      var2.send(this, var1);
   }

   void sendRawError(@NotNull String var1);

   Lamp<?> lamp();
}
