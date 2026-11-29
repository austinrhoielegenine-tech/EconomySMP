package com.zuq3r.core.revxrsal.commands.node;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Range;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.util.Preconditions;
import com.zuq3r.core.revxrsal.commands.util.StackTraceSanitizer;

public final class DispatcherSettings<A extends CommandActor> {
   public static final String LONG_FORMAT_PREFIX = "--";
   public static final String SHORT_FORMAT_PREFIX = "-";
   public static final int DEFAULT_MAXIMUM_FAILED_ATTEMPTS = 5;
   private final int maximumFailedAttempts;
   private final @NotNull FailureHandler<A> failureHandler;
   private final @NotNull StackTraceSanitizer stackTraceSanitizer;

   private DispatcherSettings(Builder<A> var1) {
      this.maximumFailedAttempts = var1.maximumFailedAttempts;
      this.failureHandler = var1.failureHandler;
      this.stackTraceSanitizer = var1.stackTraceSanitizer;
   }

   public static <A extends CommandActor> @NotNull Builder<A> builder() {
      return new Builder<A>();
   }

   public int maximumFailedAttempts() {
      return this.maximumFailedAttempts;
   }

   public @NotNull FailureHandler<A> failureHandler() {
      return this.failureHandler;
   }

   public @NotNull StackTraceSanitizer stackTraceSanitizer() {
      return this.stackTraceSanitizer;
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public @NotNull Builder<A> toBuilder() {
      return (new Builder<A>()).maximumFailedAttempts(this.maximumFailedAttempts).failureHandler(this.failureHandler);
   }

   public static final class Builder<A extends CommandActor> {
      private int maximumFailedAttempts = 5;
      private FailureHandler<A> failureHandler = DefaultFailureHandler.<A>defaultFailureHandler();
      private @NotNull StackTraceSanitizer stackTraceSanitizer = StackTraceSanitizer.defaultSanitizer();

      public @NotNull Builder<A> maximumFailedAttempts(@Range(
   from = 1L,
   to = 2147483647L
) int var1) {
         if (var1 < 0) {
            throw new IllegalArgumentException("Maximum failed attempts cannot be a negative number!");
         } else {
            this.maximumFailedAttempts = var1;
            return this;
         }
      }

      @Contract("null -> fail")
      public @NotNull Builder<A> failureHandler(FailureHandler<? super A> var1) {
         Preconditions.notNull(var1, "failure handler");
         this.failureHandler = var1;
         return this;
      }

      public Builder<A> stackTraceSanitizer(@NotNull StackTraceSanitizer var1) {
         this.stackTraceSanitizer = (StackTraceSanitizer)Preconditions.notNull(var1, "stack trace sanitizer");
         return this;
      }

      @Contract(
         value = "-> new",
         pure = true
      )
      public @NotNull DispatcherSettings<A> build() {
         return new DispatcherSettings<A>(this);
      }
   }
}
