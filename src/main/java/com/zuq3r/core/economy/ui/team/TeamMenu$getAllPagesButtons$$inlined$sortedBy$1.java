package com.zuq3r.core.economy.ui.team;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.OfflinePlayer;

@Metadata(
   mv = {2, 2, 0},
   k = 3,
   xi = 48
)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TeamMenu.kt\ncom/zuq3r/core/economy/ui/team/TeamMenu\n*L\n1#1,328:1\n41#2:329\n*E\n"})
public final class TeamMenu$getAllPagesButtons$$inlined$sortedBy$1 implements Comparator<Object> {
   public final int compare(Object a, Object b) {
      OfflinePlayer it = (OfflinePlayer)a;
      int var4 = 0;
      Comparable var10000 = (Comparable)it.getName();
      it = (OfflinePlayer)b;
      Comparable var5 = var10000;
      var4 = 0;
      return ComparisonsKt.compareValues(var5, (Comparable)it.getName());
   }
}
