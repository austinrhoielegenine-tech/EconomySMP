package com.zuq3r.core.economy.sell.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.data.profile.ProgressData;
import com.zuq3r.core.economy.data.profile.progress.LevelSystem;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/zuq3r/core/economy/sell/services/ProgressUpdateService;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "updatePlayerStats", "", "profile", "Lcom/zuq3r/core/economy/data/profile/Profile;", "statCategoryEarnings", "", "", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nProgressUpdateService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressUpdateService.kt\ncom/zuq3r/core/economy/sell/services/ProgressUpdateService\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n382#2,7:62\n1563#3:69\n1634#3,3:70\n1869#3,2:74\n1#4:73\n*S KotlinDebug\n*F\n+ 1 ProgressUpdateService.kt\ncom/zuq3r/core/economy/sell/services/ProgressUpdateService\n*L\n24#1:62,7\n47#1:69\n47#1:70,3\n55#1:74,2\n*E\n"})
public final class ProgressUpdateService {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ProgressUpdateService::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void updatePlayerStats(@NotNull Profile profile, @NotNull Map<String, Double> statCategoryEarnings) {
      boolean leveledUp = false;
      Intrinsics.checkNotNullParameter(profile, "profile");
      Intrinsics.checkNotNullParameter(statCategoryEarnings, "statCategoryEarnings");
      boolean enabled = this.getPlugin().getMainConfig().getConfig().getBoolean("SETTINGS.SELL-MULTIPLIER", true);
      if (enabled) {
         Player player = Bukkit.getPlayer(profile.getUuid());

         for(Map.Entry var6 : (Iterable<Map.Entry>)(Iterable)statCategoryEarnings.entrySet()) {
            String category = (String)var6.getKey();
            double earnings = ((Number)var6.getValue()).doubleValue();
            Map $this$getOrPut$iv = profile.getStats();
            int $i$f$getOrPut = 0;
            Object value$iv = $this$getOrPut$iv.get(category);
            Object var10000;
            if (value$iv == null) {
               int var15 = 0;
               Object answer$iv = new ProgressData(0, (double)0.0F, 3, (DefaultConstructorMarker)null);
               $this$getOrPut$iv.put(category, answer$iv);
               var10000 = answer$iv;
            } else {
               var10000 = value$iv;
            }

            ProgressData statData = (ProgressData)var10000;
            statData.setEarned(statData.getEarned() + earnings);

            for(leveledUp = false; statData.getCurrentLevel() < LevelSystem.INSTANCE.getMaxLevel() && statData.getEarned() >= LevelSystem.INSTANCE.getNextLevelGoal(statData.getCurrentLevel()); leveledUp = true) {
               int key$iv = statData.getCurrentLevel();
               statData.setCurrentLevel(key$iv + 1);
            }

            if (leveledUp && player != null && player.isOnline()) {
               int newLevel = statData.getCurrentLevel();
               double newMultiplier = LevelSystem.INSTANCE.getMultiplierForLevel(newLevel);
               List var37 = this.getPlugin().getMessagesConfig().getConfig().getStringList("SELL-MULTIPLIER.LEVEL-UP");
               Intrinsics.checkNotNullExpressionValue(var37, "getStringList(...)");
               List rawMsgList = var37;
               if (!((Collection)rawMsgList).isEmpty()) {
                  String var38 = com.zuq3r.core.economy.utils.KtDefaults.replace$default(category, "_", " ", false, 4, (Object)null).toLowerCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var38, "toLowerCase(...)");
                  CharSequence var39 = (CharSequence)var38;
                  String[] formattedMultiplier_arr86 = new String[]{" "};
                  String formattedMultiplier;
                  String formattedCategory = com.zuq3r.core.economy.utils.KtDefaults.joinToString$default((Iterable)com.zuq3r.core.economy.utils.KtDefaults.split$default(var39, formattedMultiplier_arr86, false, 0, 6, (Object)null), (CharSequence)" ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (kotlin.jvm.functions.Function1)((Object __x) -> ProgressUpdateService.updatePlayerStats$lambda$1((String)__x)), 30, (Object)null);
                  String var18 = "%.1f";
                  Object[] $this$map$iv_arr90 = new Object[]{newMultiplier};
                  Iterable $this$map$iv;
                  String var40 = String.format(var18, Arrays.copyOf($this$map$iv_arr90, ((Object[])$this$map$iv_arr90).length));
                  Intrinsics.checkNotNullExpressionValue(var40, "format(...)");
                  formattedMultiplier = var40;
                  $this$map$iv = (Iterable)rawMsgList;
                  int $i$f$map = 0;
                  Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
                  int $i$f$mapTo = 0;

                  for(Object item$iv$iv : $this$map$iv) {
                     String line = (String)item$iv$iv;
                     int var27 = 0;
                     CC var41 = CC.INSTANCE;
                     Intrinsics.checkNotNull(line);
                     destination$iv$iv.add(var41.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(com.zuq3r.core.economy.utils.KtDefaults.replace$default(line, "{category}", formattedCategory, false, 4, (Object)null), "{level}", String.valueOf(newLevel), false, 4, (Object)null), "{multiplier}", formattedMultiplier, false, 4, (Object)null)));
                  }

                  List finalLines = (List)destination$iv$iv;
                  this.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { ProgressUpdateService.updatePlayerStats$lambda$3(finalLines, player, a0); });
               }
            }
         }

      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final CharSequence updatePlayerStats$lambda$1(String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      String var9;
      if (((CharSequence)it).length() > 0) {
         StringBuilder var10000 = new StringBuilder();
         char var2 = it.charAt(0);
         StringBuilder var4 = var10000;
         int var3 = 0;
         String var6 = String.valueOf(var2);
         Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type java.lang.String");
         var6 = var6.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var6, "toUpperCase(...)");
         StringBuilder var8 = var4.append((CharSequence)var6);
         var3 = 1;
         String var10001 = it.substring(var3);
         Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
         var9 = var8.append(var10001).toString();
      } else {
         var9 = it;
      }

      return (CharSequence)var9;
   }

   private static final void updatePlayerStats$lambda$3(List $finalLines, Player $player, TaskImplementation it) {
      Iterable $this$forEach$iv = (Iterable)$finalLines;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         String it_149 = (String)element$iv;
         int var8 = 0;
         $player.sendMessage(it_149);
      }

   }
}
