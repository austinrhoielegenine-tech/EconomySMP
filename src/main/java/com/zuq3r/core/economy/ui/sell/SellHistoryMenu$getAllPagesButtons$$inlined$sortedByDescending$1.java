package com.zuq3r.core.economy.ui.sell;

import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bson.Document;

@Metadata(
   mv = {2, 2, 0},
   k = 3,
   xi = 48
)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SellHistoryMenu.kt\ncom/zuq3r/core/economy/ui/sell/SellHistoryMenu\n*L\n1#1,328:1\n40#2:329\n*E\n"})
public final class SellHistoryMenu$getAllPagesButtons$$inlined$sortedByDescending$1<T> implements Comparator<T> {
   public final int compare(T a, T b) {
      Map.Entry it = (Map.Entry)b;
      int var4 = 0;
      Comparable var10000 = (Comparable)((Document)it.getValue()).getInteger("amount");
      it = (Map.Entry)a;
      Comparable var5 = var10000;
      var4 = 0;
      return ComparisonsKt.compareValues(var5, (Comparable)((Document)it.getValue()).getInteger("amount"));
   }
}
