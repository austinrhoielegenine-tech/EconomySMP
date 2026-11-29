package com.zuq3r.core.revxrsal.commands.bukkit.exception;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.util.BukkitUtils;
import com.zuq3r.core.revxrsal.commands.exception.DefaultExceptionHandler;
import com.zuq3r.core.revxrsal.commands.exception.EnumNotFoundException;
import com.zuq3r.core.revxrsal.commands.exception.ExpectedLiteralException;
import com.zuq3r.core.revxrsal.commands.exception.InputParseException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidBooleanException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidDecimalException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidHelpPageException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidIntegerException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidListSizeException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidStringSizeException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidUUIDException;
import com.zuq3r.core.revxrsal.commands.exception.MissingArgumentException;
import com.zuq3r.core.revxrsal.commands.exception.NoPermissionException;
import com.zuq3r.core.revxrsal.commands.exception.NumberNotInRangeException;
import com.zuq3r.core.revxrsal.commands.exception.RuntimeExceptionAdapter;
import com.zuq3r.core.revxrsal.commands.exception.UnknownCommandException;
import com.zuq3r.core.revxrsal.commands.exception.ValueNotAllowedException;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;

public class BukkitExceptionHandler extends DefaultExceptionHandler<BukkitCommandActor> {
   @RuntimeExceptionAdapter.HandleException
   public void onInvalidPlayer(InvalidPlayerException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cInvalid player: &e" + var1.input() + "&c."));
   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidWorld(InvalidWorldException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cInvalid world: &e" + var1.input() + "&c."));
   }

   @RuntimeExceptionAdapter.HandleException
   public void onInvalidWorld(MissingLocationParameterException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cExpected &e" + var1.axis().name().toLowerCase() + "&c."));
   }

   @RuntimeExceptionAdapter.HandleException
   public void onSenderNotConsole(SenderNotConsoleException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cYou must be the console to execute this command!"));
   }

   @RuntimeExceptionAdapter.HandleException
   public void onSenderNotPlayer(SenderNotPlayerException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cYou must be a player to execute this command!"));
   }

   @RuntimeExceptionAdapter.HandleException
   public void onMalformedEntitySelector(MalformedEntitySelectorException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cMalformed entity selector: &e" + var1.input() + "&c. Error: &e" + var1.errorMessage()));
   }

   @RuntimeExceptionAdapter.HandleException
   public void onNonPlayerEntities(NonPlayerEntitiesException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cYour entity selector (&e" + var1.input() + "&c) only allows players, but it contains non-player entities too."));
   }

   @RuntimeExceptionAdapter.HandleException
   public void onMoreThanOneEntity(MoreThanOneEntityException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cOnly one entity is allowed, but the provided selector allows more than one"));
   }

   @RuntimeExceptionAdapter.HandleException
   public void onEmptyEntitySelector(EmptyEntitySelectorException var1, BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cNo entities were found."));
   }

   public void onEnumNotFound(@NotNull EnumNotFoundException var1, @NotNull BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cInvalid choice: &e" + var1.input() + "&c. Please enter a valid option from the available values."));
   }

   public void onExpectedLiteral(@NotNull ExpectedLiteralException var1, @NotNull BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cExpected &e" + var1.node().name() + "&c, found &e" + var1.input() + "&c."));
   }

   public void onInputParse(@NotNull InputParseException var1, @NotNull BukkitCommandActor var2) {
      switch (var1.cause()) {
         case INVALID_ESCAPE_CHARACTER:
            var2.error(BukkitUtils.legacyColorize("&cInvalid input. Use &e\\\\ &cto include a backslash."));
            break;
         case UNCLOSED_QUOTE:
            var2.error(BukkitUtils.legacyColorize("&cUnclosed quote. Make sure to close all quotes."));
            break;
         case EXPECTED_WHITESPACE:
            var2.error(BukkitUtils.legacyColorize("&cExpected whitespace to end one argument, but found trailing data."));
      }

   }

   public void onInvalidListSize(@NotNull InvalidListSizeException var1, @NotNull BukkitCommandActor var2, @NotNull ParameterNode<BukkitCommandActor, ?> var3) {
      if (var1.inputSize() < var1.minimum()) {
         var2.error(BukkitUtils.legacyColorize("&cYou must input at least &e" + fmt(var1.minimum()) + " &centries for &e" + var3.name() + "&c."));
      }

      if (var1.inputSize() > var1.maximum()) {
         var2.error(BukkitUtils.legacyColorize("&cYou must input at most &e" + fmt(var1.maximum()) + " &centries for &e" + var3.name() + "&c."));
      }

   }

   public void onInvalidStringSize(@NotNull InvalidStringSizeException var1, @NotNull BukkitCommandActor var2, @NotNull ParameterNode<BukkitCommandActor, ?> var3) {
      if (var1.input().length() < var1.minimum()) {
         var2.error(BukkitUtils.legacyColorize("&cParameter &e" + var3.name() + " &cmust be at least &e" + fmt(var1.minimum()) + " &ccharacters long."));
      }

      if (var1.input().length() > var1.maximum()) {
         var2.error(BukkitUtils.legacyColorize("&cParameter &e" + var3.name() + " &ccan be at most &e" + fmt(var1.maximum()) + " &ccharacters long."));
      }

   }

   public void onInvalidBoolean(@NotNull InvalidBooleanException var1, @NotNull BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cExpected &etrue &cor &efalse&c, found &e" + var1.input() + "&c."));
   }

   public void onInvalidDecimal(@NotNull InvalidDecimalException var1, @NotNull BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cInvalid number: &e" + var1.input() + "&c."));
   }

   public void onInvalidInteger(@NotNull InvalidIntegerException var1, @NotNull BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cInvalid integer: &e" + var1.input() + "&c."));
   }

   public void onInvalidUUID(@NotNull InvalidUUIDException var1, @NotNull BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cInvalid UUID: " + var1.input() + "&c."));
   }

   public void onMissingArgument(@NotNull MissingArgumentException var1, @NotNull BukkitCommandActor var2, @NotNull ParameterNode<BukkitCommandActor, ?> var3) {
      var2.error(BukkitUtils.legacyColorize("&cRequired parameter is missing: &e" + var3.name() + "&c. Usage: &e/" + var3.command().usage() + "&c."));
   }

   public void onNoPermission(@NotNull NoPermissionException var1, @NotNull BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cYou do not have permission to execute this command!"));
   }

   public void onNumberNotInRange(@NotNull NumberNotInRangeException var1, @NotNull BukkitCommandActor var2, @NotNull ParameterNode<BukkitCommandActor, Number> var3) {
      if (var1.input().doubleValue() < var1.minimum()) {
         var2.error(BukkitUtils.legacyColorize("&c" + var3.name() + " too small &e(" + fmt(var1.input()) + ")&c. Must be at least &e" + fmt(var1.minimum()) + "&c."));
      }

      if (var1.input().doubleValue() > var1.maximum()) {
         var2.error(BukkitUtils.legacyColorize("&c" + var3.name() + " too large &e(" + fmt(var1.input()) + ")&c. Must be at most &e" + fmt(var1.maximum()) + "&c."));
      }

   }

   public void onInvalidHelpPage(@NotNull InvalidHelpPageException var1, @NotNull BukkitCommandActor var2) {
      if (var1.numberOfPages() == 1) {
         var2.error(BukkitUtils.legacyColorize("Invalid help page: &e" + var1.page() + "&c. Must be 1."));
      } else {
         var2.error(BukkitUtils.legacyColorize("Invalid help page: &e" + var1.page() + "&c. Must be between &e1 &cand &e" + var1.numberOfPages()));
      }

   }

   public void onUnknownCommand(@NotNull UnknownCommandException var1, @NotNull BukkitCommandActor var2) {
      var2.error(BukkitUtils.legacyColorize("&cUnknown command: &e" + var1.input() + "&c."));
   }

   public void onValueNotAllowed(@NotNull ValueNotAllowedException var1, @NotNull BukkitCommandActor var2) {
      String var3 = String.join("&c, &e", var1.allowedValues());
      var2.error(BukkitUtils.legacyColorize("Received an invalid value: &e" + var1.input() + "&c. Allowed values: &e" + var3 + "&c."));
   }
}
