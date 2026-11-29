package com.zuq3r.core.revxrsal.commands.exception;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;

public class DefaultExceptionHandler<A extends CommandActor> extends RuntimeExceptionAdapter<A> {
   @RuntimeExceptionAdapter.HandleException
   public void onEnumNotFound(@NotNull EnumNotFoundException var1, @NotNull A var2) {
      var2.error("Invalid choice: '" + var1.input() + "'. Please enter a valid option from the available values.");
   }

   @RuntimeExceptionAdapter.HandleException
   public void onExpectedLiteral(@NotNull ExpectedLiteralException var1, @NotNull A var2) {
      var2.error("Expected '" + var1.node().name() + "', found '" + var1.input() + "'");
   }

   @RuntimeExceptionAdapter.HandleException
   public void onInputParse(@NotNull InputParseException var1, @NotNull A var2) {
      switch (var1.cause()) {
         case INVALID_ESCAPE_CHARACTER:
            var2.error("Invalid input. Use \\\\ to include a backslash.");
            break;
         case UNCLOSED_QUOTE:
            var2.error("Unclosed quote. Make sure to close all quotes.");
            break;
         case EXPECTED_WHITESPACE:
            var2.error("Expected whitespace to end one argument, but found trailing data.");
      }

   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidListSize(@NotNull InvalidListSizeException var1, @NotNull A var2, @NotNull ParameterNode<A, ?> var3) {
      if (var1.inputSize() < var1.minimum()) {
         var2.error("You must input at least " + fmt(var1.minimum()) + " entries for " + var3.name());
      }

      if (var1.inputSize() > var1.maximum()) {
         var2.error("You must input at most " + fmt(var1.maximum()) + " entries for " + var3.name());
      }

   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidStringSize(@NotNull InvalidStringSizeException var1, @NotNull A var2, @NotNull ParameterNode<A, ?> var3) {
      if (var1.input().length() < var1.minimum()) {
         var2.error("Parameter " + var3.name() + " must be at least " + fmt(var1.minimum()) + " characters long.");
      }

      if (var1.input().length() > var1.maximum()) {
         var2.error("Parameter " + var3.name() + " can be at most " + fmt(var1.maximum()) + " characters long.");
      }

   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidBoolean(@NotNull InvalidBooleanException var1, @NotNull A var2) {
      var2.error("Expected 'true' or 'false', found " + var1.input());
   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidDecimal(@NotNull InvalidDecimalException var1, @NotNull A var2) {
      var2.error("Invalid number: " + var1.input());
   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidInteger(@NotNull InvalidIntegerException var1, @NotNull A var2) {
      var2.error("Invalid integer: " + var1.input());
   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidUUID(@NotNull InvalidUUIDException var1, @NotNull A var2) {
      var2.error("Invalid UUID: " + var1.input());
   }

   @RuntimeExceptionAdapter.HandleException
   public void onMissingArgument(@NotNull MissingArgumentException var1, @NotNull A var2, @NotNull ParameterNode<A, ?> var3) {
      var2.error("Required parameter is missing: " + var3.name() + ". Usage: " + var3.command().usage());
   }

   @RuntimeExceptionAdapter.HandleException
   public void onNoPermission(@NotNull NoPermissionException var1, @NotNull A var2) {
      var2.error("You do not have permission to execute this command!");
   }

   @RuntimeExceptionAdapter.HandleException
   public void onNumberNotInRange(@NotNull NumberNotInRangeException var1, @NotNull A var2, @NotNull ParameterNode<A, Number> var3) {
      if (var1.input().doubleValue() < var1.minimum()) {
         var2.error(var3.name() + " too small (" + fmt(var1.input()) + "). Must be at least " + fmt(var1.minimum()));
      }

      if (var1.input().doubleValue() > var1.maximum()) {
         var2.error(var3.name() + " too large (" + fmt(var1.input()) + "). Must be at most " + fmt(var1.maximum()));
      }

   }

   @RuntimeExceptionAdapter.HandleException
   public void onUnknownCommand(@NotNull UnknownCommandException var1, @NotNull A var2) {
      var2.error("Unknown command: " + var1.input());
   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidHelpPage(@NotNull InvalidHelpPageException var1, @NotNull A var2) {
      if (var1.numberOfPages() == 1) {
         var2.error("Invalid help page: " + var1.page() + ". Must be 1.");
      } else {
         var2.error("Invalid help page: " + var1.page() + ". Must be between 1 and " + var1.numberOfPages());
      }

   }

   @RuntimeExceptionAdapter.HandleException
   public void onCommandInvocation(@NotNull CommandInvocationException var1, @NotNull A var2) {
      var2.error("An error has occurred while executing this command. Please contact the developers. Errors have been printed to the console.");
      var1.cause().printStackTrace();
   }

   @RuntimeExceptionAdapter.HandleException
   public void onUnknownParameter(@NotNull UnknownParameterException var1, @NotNull A var2) {
      if (var1.shorthand()) {
         var2.error("Unknown shorthand flag: " + var1.name());
      } else {
         var2.error("Unknown flag: " + var1.name());
      }

   }

   @RuntimeExceptionAdapter.HandleException
   public void onCooldown(@NotNull CooldownException var1, @NotNull A var2) {
      var2.error("You must wait " + formatTimeFancy(var1.getTimeLeftMillis()) + " before using this command again.");
   }

   @RuntimeExceptionAdapter.HandleException
   public void onValueNotAllowed(@NotNull ValueNotAllowedException var1, @NotNull A var2) {
      String var3 = String.join(", ", var1.allowedValues());
      var2.error("Received an invalid value: " + var1.input() + ". Allowed values: " + var3);
   }

   @RuntimeExceptionAdapter.HandleException
   public void onSendable(@NotNull SendableException var1, @NotNull A var2) {
      var1.sendTo(var2);
   }

   public static String formatTimeFancy(long var0) {
      Duration var2 = Duration.ofMillis(var0);
      long var3 = var2.toHours();
      long var5 = var2.minusHours(var3).getSeconds() / 60L;
      long var7 = var2.minusMinutes(var5).minusHours(var3).getSeconds();
      ArrayList var9 = new ArrayList();
      if (var3 != 0L) {
         var9.add(var3 + plural(var3, " hour"));
      }

      if (var5 != 0L) {
         var9.add(var5 + plural(var5, " minute"));
      }

      if (var7 != 0L) {
         var9.add(var7 + plural(var7, " second"));
      }

      return toFancyString(var9);
   }

   public static <T> String toFancyString(List<T> var0) {
      StringJoiner var1 = new StringJoiner(", ");
      if (var0.isEmpty()) {
         return "";
      } else if (var0.size() == 1) {
         return var0.get(0).toString();
      } else {
         for(int var2 = 0; var2 < var0.size(); ++var2) {
            Object var3 = var0.get(var2);
            if (var2 + 1 == var0.size()) {
               return var1 + " and " + var3.toString();
            }

            var1.add(var3.toString());
         }

         return var1.toString();
      }
   }

   public static String plural(Number var0, String var1) {
      if (var0.intValue() == 1) {
         return var1;
      } else {
         return var1.endsWith("y") ? var1.substring(0, var1.length() - 1) + "ies" : var1 + "s";
      }
   }
}
