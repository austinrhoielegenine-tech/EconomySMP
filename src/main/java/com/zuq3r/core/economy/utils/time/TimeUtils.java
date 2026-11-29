package com.zuq3r.core.economy.utils.time;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\nRF\u0010\u0004\u001a:\u0012\u0016\u0012\u0014 \b*\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00070\u0006j\u0002`\u0007 \b*\u001c\u0012\u0016\u0012\u0014 \b*\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00070\u0006j\u0002`\u0007\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/utils/time/TimeUtils;", "", "<init>", "()V", "MMSS_BUILDER", "Ljava/lang/ThreadLocal;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "kotlin.jvm.PlatformType", "formatIntoMMSS", "", "secs", "", "nowDate", "Economy"}
)
public final class TimeUtils {
   @NotNull
   public static final TimeUtils INSTANCE = new TimeUtils();
   private static final ThreadLocal<StringBuilder> MMSS_BUILDER = ThreadLocal.withInitial(TimeUtils::MMSS_BUILDER$lambda$0);

   private TimeUtils() {
   }

   @NotNull
   public final String formatIntoMMSS(int secs) {
      StringBuilder result = (StringBuilder)MMSS_BUILDER.get();
      result.setLength(0);
      int minutesCount = secs / 60;
      int minutes = minutesCount % 60;
      int hours = minutesCount / 60;
      if ((long)hours > 0L) {
         if ((long)hours < 10L) {
            result.append("0");
         }

         result.append(hours);
         result.append(":");
      }

      if ((long)minutes < 10L) {
         result.append("0");
      }

      result.append(minutes);
      result.append(":");
      if (secs < 10) {
         result.append("0");
      }

      result.append(secs % 60);
      String var10000 = result.toString();
      Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
      return var10000;
   }

   @NotNull
   public final String nowDate() {
      DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss");
      LocalDateTime now = LocalDateTime.now();
      String var10000 = dtf.format((TemporalAccessor)now);
      Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      return var10000;
   }

   private static final StringBuilder MMSS_BUILDER$lambda$0() {
      return new StringBuilder();
   }
}
