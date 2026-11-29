package com.zuq3r.core.revxrsal.commands.help;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.exception.InvalidHelpPageException;

public interface Help {
   static <A extends CommandActor> @NotNull @Unmodifiable List<ExecutableCommand<A>> paginate(@NotNull List<ExecutableCommand<A>> var0, @Range(
   from = 1L,
   to = 2147483647L
) int var1, @Range(
   from = 1L,
   to = 2147483647L
) int var2) throws InvalidHelpPageException {
      if (var0.isEmpty()) {
         return Collections.emptyList();
      } else {
         int var3 = numberOfPages(var0.size(), var2);
         if (var1 <= 0) {
            throw new InvalidHelpPageException(var0, var1, var2, var3);
         } else {
            ArrayList var4 = new ArrayList();
            if (var1 > var3) {
               throw new InvalidHelpPageException(var0, var1, var2, var3);
            } else {
               int var5 = var1 - 1;
               int var6 = Math.min(var1 * var2, var0.size());

               for(int var7 = var5 * var2; var7 < var6; ++var7) {
                  var4.add(var0.get(var7));
               }

               return Collections.unmodifiableList(var4);
            }
         }
      }
   }

   static @Range(
   from = 1L,
   to = Long.MAX_VALUE
) int numberOfPages(@Range(
   from = 0L,
   to = 2147483647L
) int var0, @Range(
   from = 1L,
   to = 2147483647L
) int var1) {
      if (var1 < 1) {
         throw new IllegalArgumentException("Elements per page cannot be less than 1! (Found " + var1 + ")");
      } else {
         return var0 / var1 + (var0 % var1 == 0 ? 0 : 1);
      }
   }

   public interface ChildrenCommands<A extends CommandActor> extends CommandList<A> {
   }

   public interface CommandList<A extends CommandActor> extends Iterable<ExecutableCommand<A>> {
      @Unmodifiable List<ExecutableCommand<A>> all();

      @Range(
   from = 1L,
   to = 2147483647L
) int numberOfPages(@Range(
   from = 1L,
   to = 2147483647L
) int var1);

      @Unmodifiable List<ExecutableCommand<A>> paginate(@Range(
   from = 1L,
   to = 2147483647L
) int var1, @Range(
   from = 1L,
   to = 2147483647L
) int var2) throws InvalidHelpPageException;
   }

   public interface RelatedCommands<A extends CommandActor> extends CommandList<A> {
   }

   public interface SiblingCommands<A extends CommandActor> extends CommandList<A> {
   }
}
