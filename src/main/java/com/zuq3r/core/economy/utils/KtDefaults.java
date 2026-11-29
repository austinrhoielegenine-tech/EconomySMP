package com.zuq3r.core.economy.utils;

import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.Nullable;

/**
 * Java-callable equivalents of the compiler-generated Kotlin "$default" bridge methods,
 * which the decompiler emitted as direct calls but javac cannot see (they are synthetic).
 */
@SuppressWarnings({"unchecked", "rawtypes"})
public final class KtDefaults {
   private KtDefaults() {
   }

   public static Throwable exceptionOrNull(Object result) {
      return result instanceof kotlin.Result.Failure ? ((kotlin.Result.Failure)result).exception : null;
   }

   public static boolean isFailure(Object result) {
      return result instanceof kotlin.Result.Failure;
   }

   @SuppressWarnings("unchecked")
   public static <T> T withContext(CoroutineContext ctx, Function2 block, kotlin.coroutines.Continuation completion) {
      return (T)BuildersKt.withContext(ctx, block, completion);
   }

   public static String replace$default(String s, String oldValue, Object newValue, boolean ignoreCase, int mask, Object marker) {
      return replace$default(s, oldValue, String.valueOf(newValue), ignoreCase, mask, marker);
   }

   public static String replace$default(String s, String oldValue, String newValue, boolean ignoreCase, int mask, Object marker) {
      return StringsKt.replace(s, oldValue, newValue, (mask & 8) != 0 ? false : ignoreCase);
   }

   public static String replace$default(String s, char oldChar, char newChar, boolean ignoreCase, int mask, Object marker) {
      return StringsKt.replace(s, oldChar, newChar, (mask & 8) != 0 ? false : ignoreCase);
   }

   public static boolean contains$default(CharSequence s, CharSequence other, boolean ignoreCase, int mask, Object marker) {
      return StringsKt.contains(s, other, (mask & 2) != 0 ? false : ignoreCase);
   }

   public static boolean contains$default(CharSequence s, char c, boolean ignoreCase, int mask, Object marker) {
      return StringsKt.contains(s, c, (mask & 2) != 0 ? false : ignoreCase);
   }

   public static List<String> split$default(CharSequence s, String[] delimiters, boolean ignoreCase, int limit, int mask, Object marker) {
      return StringsKt.split(s, delimiters, (mask & 2) != 0 ? false : ignoreCase, (mask & 4) != 0 ? 0 : limit);
   }

   public static List<String> split$default(CharSequence s, char[] delimiters, boolean ignoreCase, int limit, int mask, Object marker) {
      return StringsKt.split(s, delimiters, (mask & 2) != 0 ? false : ignoreCase, (mask & 4) != 0 ? 0 : limit);
   }

   public static boolean endsWith$default(String s, String suffix, boolean ignoreCase, int mask, Object marker) {
      return StringsKt.endsWith(s, suffix, (mask & 4) != 0 ? false : ignoreCase);
   }

   public static boolean startsWith$default(String s, String prefix, boolean ignoreCase, int mask, Object marker) {
      return StringsKt.startsWith(s, prefix, (mask & 4) != 0 ? false : ignoreCase);
   }

   public static String substringBefore$default(String s, String delimiter, String missing, int mask, Object marker) {
      return StringsKt.substringBefore(s, delimiter, (mask & 2) != 0 ? s : missing);
   }

   public static String substringAfter$default(String s, String delimiter, String missing, int mask, Object marker) {
      return StringsKt.substringAfter(s, delimiter, (mask & 2) != 0 ? s : missing);
   }

   public static String substringAfterLast$default(String s, String delimiter, String missing, int mask, Object marker) {
      return StringsKt.substringAfterLast(s, delimiter, (mask & 2) != 0 ? s : missing);
   }

   public static String joinToString$default(Iterable<?> it, CharSequence sep, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1 transform, int mask, Object marker) {
      return CollectionsKt.joinToString(it,
         (mask & 1) != 0 ? ", " : sep, (mask & 2) != 0 ? "" : prefix, (mask & 4) != 0 ? "" : postfix,
         (mask & 8) != 0 ? -1 : limit, (mask & 16) != 0 ? "..." : truncated, (mask & 32) != 0 ? null : transform);
   }

   public static String joinToString$default(Object[] arr, CharSequence sep, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1 transform, int mask, Object marker) {
      return ArraysKt.joinToString(arr,
         (mask & 1) != 0 ? ", " : sep, (mask & 2) != 0 ? "" : prefix, (mask & 4) != 0 ? "" : postfix,
         (mask & 8) != 0 ? -1 : limit, (mask & 16) != 0 ? "..." : truncated, (mask & 32) != 0 ? null : transform);
   }

   public static Job launch$default(CoroutineScope scope, @Nullable CoroutineContext ctx, @Nullable CoroutineStart start, Function2 block, int mask, Object marker) {
      return BuildersKt.launch(scope,
         (mask & 1) != 0 || ctx == null ? EmptyCoroutineContext.INSTANCE : ctx,
         (mask & 2) != 0 || start == null ? CoroutineStart.DEFAULT : start, block);
   }

   @SuppressWarnings("unchecked")
   public static <T> T runBlockingSafe(CoroutineContext ctx, Function2 block) {
      try {
         return (T)BuildersKt.runBlocking(ctx, block);
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
         throw new RuntimeException(e);
      }
   }

   public static Object runBlocking$default(@Nullable CoroutineContext ctx, Function2 block, int mask, Object marker) {
      return runBlockingSafe((mask & 1) != 0 || ctx == null ? EmptyCoroutineContext.INSTANCE : ctx, block);
   }

   public static CompletableJob SupervisorJob$default(@Nullable Job parent, int mask, Object marker) {
      return SupervisorKt.SupervisorJob((mask & 1) != 0 ? null : parent);
   }

   public static Mutex Mutex$default(boolean locked, int mask, Object marker) {
      return MutexKt.Mutex((mask & 1) != 0 ? false : locked);
   }

   public static MatchResult find$default(Regex regex, CharSequence input, int start, int mask, Object marker) {
      return regex.find(input, (mask & 2) != 0 ? 0 : start);
   }

   public static Sequence<MatchResult> findAll$default(Regex regex, CharSequence input, int start, int mask, Object marker) {
      return regex.findAll(input, (mask & 2) != 0 ? 0 : start);
   }
}
