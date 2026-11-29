package com.zuq3r.core.economy.providers;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.entity.Player;
import com.zuq3r.core.economy.utils.luckperms.LuckPermsUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 3,
   xi = 48
)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 TablistProvider.kt\ncom/zuq3r/core/economy/providers/TablistProvider\n*L\n1#1,328:1\n41#2:329\n*E\n"})
public final class TablistProvider$getLines$$inlined$sortedByDescending$1<T> implements Comparator<T> {
   public final int compare(T a, T b) {
      Player it = (Player)b;
      int var4 = 0;
      LuckPermsUtils var10000 = LuckPermsUtils.INSTANCE;
      Intrinsics.checkNotNull(it);
      Comparable var8 = (Comparable)var10000.getPriority(it);
      it = (Player)a;
      Comparable var5 = var8;
      var4 = 0;
      LuckPermsUtils var9 = LuckPermsUtils.INSTANCE;
      Intrinsics.checkNotNull(it);
      return ComparisonsKt.compareValues(var5, (Comparable)var9.getPriority(it));
   }
}
