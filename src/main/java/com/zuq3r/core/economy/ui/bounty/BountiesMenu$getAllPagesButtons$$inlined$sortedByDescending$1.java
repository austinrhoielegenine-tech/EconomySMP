package com.zuq3r.core.economy.ui.bounty;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import com.zuq3r.core.economy.data.bounty.Bounty;

@Metadata(
   mv = {2, 2, 0},
   k = 3,
   xi = 48
)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 BountiesMenu.kt\ncom/zuq3r/core/economy/ui/bounty/BountiesMenu\n*L\n1#1,328:1\n31#2:329\n*E\n"})
public final class BountiesMenu$getAllPagesButtons$$inlined$sortedByDescending$1<T> implements Comparator<T> {
   public final int compare(T a, T b) {
      Bounty it = (Bounty)b;
      int var4 = 0;
      Comparable var10000 = (Comparable)it.getPrice();
      it = (Bounty)a;
      Comparable var5 = var10000;
      var4 = 0;
      return ComparisonsKt.compareValues(var5, (Comparable)it.getPrice());
   }
}
