package com.zuq3r.core.revxrsal.commands.node;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.Potential;
import com.zuq3r.core.revxrsal.commands.exception.ExpectedLiteralException;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;
import com.zuq3r.core.revxrsal.commands.util.Collections;

final class DefaultFailureHandler<A extends CommandActor> implements FailureHandler<A> {
   private static final int MAX_NUMBER_OF_SUGGESTIONS = 6;
   private static final DefaultFailureHandler<CommandActor> INSTANCE = new DefaultFailureHandler<CommandActor>();

   public static <A extends CommandActor> FailureHandler<A> defaultFailureHandler() {
      return INSTANCE;
   }

   public void handleFailedAttempts(@NotNull A var1, @NotNull @Unmodifiable List<Potential<A>> var2, @NotNull StringStream var3) {
      if (!var2.isEmpty()) {
         if (var2.size() == 1) {
            ((Potential)var2.get(0)).handleException();
         } else {
            List var4 = Collections.filter(var2, (var0) -> !(var0.error() instanceof ExpectedLiteralException));
            if (var4.isEmpty()) {
               var1.error("Failed to find a suitable command for your input (\"" + var3.source() + "\"). Did you mean:");

               for(int var5 = 0; var5 < var2.size() && var5 < 6; ++var5) {
                  Potential var6 = (Potential)var2.get(var5);
                  var1.reply("- " + var6.context().command().path());
               }
            } else {
               ((Potential)var4.get(0)).handleException();
            }

         }
      }
   }
}
