package com.zuq3r.core.economy.ui.worth;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 3,
   xi = 48
)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 WorthMenu.kt\ncom/zuq3r/core/economy/ui/worth/WorthMenu\n*L\n1#1,328:1\n39#2:329\n*E\n"})
public final class WorthMenu$getAllPagesButtons$$inlined$sortedByDescending$1<T> implements Comparator<T> {
   private static double price(Object o) {
      return o instanceof ItemButton ? ((ItemButton)o).getPrice() : 0.0D;
   }

   public final int compare(T a, T b) {
      return Double.compare(price(b), price(a));
   }
}
