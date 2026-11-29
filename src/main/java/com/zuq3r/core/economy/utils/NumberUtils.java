package com.zuq3r.core.economy.utils;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u0004\u0018\u00010\u0001J\f\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\u0001¨\u0006\b"},
   d2 = {"Lcom/zuq3r/core/economy/utils/NumberUtils;", "", "<init>", "()V", "toSafeDouble", "", "toSafeInt", "", "Economy"}
)
public final class NumberUtils {
   @NotNull
   public static final NumberUtils INSTANCE = new NumberUtils();

   private NumberUtils() {
   }

   public final double toSafeDouble(@Nullable Object $this$toSafeDouble) {
      double var10000;
      if ($this$toSafeDouble instanceof Double) {
         var10000 = ((Number)$this$toSafeDouble).doubleValue();
      } else if ($this$toSafeDouble instanceof Integer) {
         var10000 = (double)((Number)$this$toSafeDouble).intValue();
      } else if ($this$toSafeDouble instanceof Long) {
         var10000 = (double)((Number)$this$toSafeDouble).longValue();
      } else if ($this$toSafeDouble instanceof Float) {
         var10000 = (double)((Number)$this$toSafeDouble).floatValue();
      } else if ($this$toSafeDouble instanceof Number) {
         var10000 = ((Number)$this$toSafeDouble).doubleValue();
      } else if ($this$toSafeDouble instanceof String) {
         Double var3 = StringsKt.toDoubleOrNull((String)$this$toSafeDouble);
         var10000 = var3 != null ? var3 : (double)0.0F;
      } else {
         var10000 = (double)0.0F;
      }

      return var10000;
   }

   public final int toSafeInt(@Nullable Object $this$toSafeInt) {
      int var10000;
      if ($this$toSafeInt instanceof Integer) {
         var10000 = ((Number)$this$toSafeInt).intValue();
      } else if ($this$toSafeInt instanceof Long) {
         var10000 = (int)((Number)$this$toSafeInt).longValue();
      } else if ($this$toSafeInt instanceof Double) {
         var10000 = (int)((Number)$this$toSafeInt).doubleValue();
      } else if ($this$toSafeInt instanceof Float) {
         var10000 = (int)((Number)$this$toSafeInt).floatValue();
      } else if ($this$toSafeInt instanceof Number) {
         var10000 = ((Number)$this$toSafeInt).intValue();
      } else if ($this$toSafeInt instanceof String) {
         Integer var3 = StringsKt.toIntOrNull((String)$this$toSafeInt);
         var10000 = var3 != null ? var3 : 0;
      } else {
         var10000 = 0;
      }

      return var10000;
   }
}
