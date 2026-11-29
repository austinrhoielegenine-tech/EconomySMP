package com.zuq3r.core.net.kyori.adventure.text;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import com.zuq3r.core.net.kyori.adventure.builder.AbstractBuilder;
import com.zuq3r.core.net.kyori.adventure.util.Buildable;
import com.zuq3r.core.net.kyori.adventure.util.IntFunction2;
import com.zuq3r.core.net.kyori.examination.Examinable;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TextReplacementConfig extends Buildable<TextReplacementConfig, Builder>, Examinable {
   static @NotNull Builder builder() {
      return new TextReplacementConfigImpl.Builder();
   }

   @NotNull Pattern matchPattern();

   public interface Builder extends AbstractBuilder<TextReplacementConfig>, Buildable.Builder<TextReplacementConfig> {
      @Contract("_ -> this")
      default Builder matchLiteral(final String literal) {
         return this.match(Pattern.compile(literal, 16));
      }

      @Contract("_ -> this")
      default @NotNull Builder match(@RegExp final @NotNull String pattern) {
         return this.match(Pattern.compile(pattern));
      }

      @Contract("_ -> this")
      @NotNull Builder match(final @NotNull Pattern pattern);

      default @NotNull Builder once() {
         return this.times(1);
      }

      @Contract("_ -> this")
      default @NotNull Builder times(final int times) {
         return this.condition((IntFunction2)((var1, var2) -> var2 < times ? PatternReplacementResult.REPLACE : PatternReplacementResult.STOP));
      }

      @Contract("_ -> this")
      default @NotNull Builder condition(final @NotNull IntFunction2<PatternReplacementResult> condition) {
         return this.condition((Condition)((var1, var2, var3) -> (PatternReplacementResult)condition.apply(var2, var3)));
      }

      @Contract("_ -> this")
      @NotNull Builder condition(final @NotNull Condition condition);

      @Contract("_ -> this")
      default @NotNull Builder replacement(final @NotNull String replacement) {
         Objects.requireNonNull(replacement, "replacement");
         return this.replacement((Function)((var1) -> var1.content(replacement)));
      }

      @Contract("_ -> this")
      @NotNull
      default Builder replacement(@Nullable final ComponentLike replacement) {
         Component var2 = ComponentLike.unbox(replacement);
         return this.replacement((BiFunction)((var1, var2x) -> var2));
      }

      @Contract("_ -> this")
      default @NotNull Builder replacement(final @NotNull Function<TextComponent.Builder, @Nullable ComponentLike> replacement) {
         Objects.requireNonNull(replacement, "replacement");
         return this.replacement((BiFunction)((var1, var2) -> (ComponentLike)replacement.apply(var2)));
      }

      @Contract("_ -> this")
      @NotNull Builder replacement(final @NotNull BiFunction<MatchResult, TextComponent.Builder, @Nullable ComponentLike> replacement);

      @Contract("_ -> this")
      @NotNull Builder replaceInsideHoverEvents(final boolean replace);
   }

   @FunctionalInterface
   public interface Condition {
      @NotNull PatternReplacementResult shouldReplace(final @NotNull MatchResult result, final int matchCount, final int replaced);
   }
}
