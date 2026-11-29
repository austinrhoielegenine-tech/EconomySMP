package com.zuq3r.core.revxrsal.commands.exception;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;

@ThrowableFromCommand
public class InvalidHelpPageException extends RuntimeException {
   private final List<ExecutableCommand<CommandActor>> commands;
   private final int page;
   private final int elementsPerPage;
   private final int numberOfPages;

   public <A extends CommandActor> InvalidHelpPageException(List<ExecutableCommand<A>> var1, int var2, int var3, int var4) {
      this.commands = var1;
      this.page = var2;
      this.elementsPerPage = var3;
      this.numberOfPages = var4;
   }

   public int elementsPerPage() {
      return this.elementsPerPage;
   }

   public int page() {
      return this.page;
   }

   public @Range(
   from = 1L,
   to = 2147483647L
) int numberOfPages() {
      return this.numberOfPages;
   }

   public <A extends CommandActor> @NotNull @Unmodifiable List<ExecutableCommand<A>> commands() {
      return this.commands;
   }
}
