package com.zuq3r.core.revxrsal.commands.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.annotation.list.AnnotationList;
import com.zuq3r.core.revxrsal.commands.command.CommandFunction;

public final class CommandPaths {
   private CommandPaths() {
      Preconditions.cannotInstantiate(CommandPaths.class);
   }

   public static @NotNull List<String> parseCommandAnnotations(@NotNull Class<?> var0, @NotNull CommandFunction var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      Command var4 = (Command)var1.annotations().require(Command.class, "Method " + var1.name() + " does not have a parent command! You might have forgotten one of the following:\n- @Command on the method or class\n- implement OrphanCommand");
      Preconditions.notEmpty(var4.value(), "@Command#value() cannot be an empty array!");
      java.util.Collections.addAll(var2, var4.value());
      ArrayList var5 = new ArrayList();

      for(Class var7 : Reflections.getTopClasses(var0)) {
         AnnotationList var8 = AnnotationList.create(var7).replaceAnnotations(var7, var1.lamp().annotationReplacers());
         Subcommand var9 = (Subcommand)var8.get(Subcommand.class);
         if (var9 != null) {
            java.util.Collections.addAll(var5, var9.value());
         }
      }

      Subcommand var12 = (Subcommand)var1.annotations().get(Subcommand.class);
      if (var12 != null) {
         if (var5.isEmpty()) {
            java.util.Collections.addAll(var3, var12.value());
         } else {
            for(String var15 : var5) {
               Arrays.stream(var12.value()).map((var1x) -> var15 + ' ' + var1x).forEach(var3::add);
            }
         }
      }

      ArrayList var14 = new ArrayList();

      for(String var17 : var2) {
         if (!var3.isEmpty()) {
            for(String var11 : var3) {
               var14.add(var17 + ' ' + var11);
            }
         } else {
            var14.add(var17);
         }
      }

      return var14;
   }
}
