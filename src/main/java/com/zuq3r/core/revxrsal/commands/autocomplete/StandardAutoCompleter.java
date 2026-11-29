package com.zuq3r.core.revxrsal.commands.autocomplete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.Lamp;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.ExecutableCommand;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.stream.StringStream;

final class StandardAutoCompleter<A extends CommandActor> implements AutoCompleter<A> {
   private final Lamp<A> lamp;

   public StandardAutoCompleter(Lamp<A> var1) {
      this.lamp = var1;
   }

   public @NotNull List<String> complete(@NotNull A var1, @NotNull String var2) {
      return this.complete(var1, StringStream.create(var2));
   }

   public @NotNull List<String> complete(@NotNull A var1, @NotNull StringStream var2) {
      LinkedHashSet var3 = new LinkedHashSet();
      if (var2.isEmpty()) {
         return Collections.emptyList();
      } else {
         String var4 = var2.peekUnquotedString();

         for(ExecutableCommand var6 : this.lamp.registry().commands()) {
            if (!var6.isSecret() && var6.firstNode().name().startsWith(var4) && var6.permission().isExecutableBy(var1)) {
               var3.addAll(this.complete(var6, var2.toMutableCopy(), var1));
            }
         }

         return new ArrayList(var3);
      }
   }

   private List<String> complete(ExecutableCommand<A> var1, MutableStringStream var2, A var3) {
      SingleCommandCompleter var4 = new SingleCommandCompleter(var3, var1, var2);
      var4.complete();
      return var4.suggestions();
   }
}
