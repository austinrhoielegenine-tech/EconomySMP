package revxrsal.commands.exception;

import org.jetbrains.annotations.NotNull;
import revxrsal.commands.command.CommandActor;

public class SendMessageException extends SendableException {
   public SendMessageException() {
   }

   public SendMessageException(String var1) {
      super(var1);
   }

   public void sendTo(@NotNull CommandActor var1) {
      if (!this.getMessage().isEmpty()) {
         var1.reply(this.getMessage());
      }
   }
}
