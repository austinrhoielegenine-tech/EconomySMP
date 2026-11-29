package com.zuq3r.core.economy.data.profile.progress;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.configuration.file.FileConfiguration;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/zuq3r/core/economy/data/profile/progress/LevelSystem;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "levelGoals", "", "", "progressBarChar", "", "defaultGoals", "init", "", "getMultiplierForLevel", "currentLevel", "", "getNextLevelGoal", "getProgressBarChar", "getMaxLevel", "Economy"}
)
@SourceDebugExtension({"SMAP\nLevelSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LevelSystem.kt\ncom/zuq3r/core/economy/data/profile/progress/LevelSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1563#2:46\n1634#2,3:47\n*S KotlinDebug\n*F\n+ 1 LevelSystem.kt\ncom/zuq3r/core/economy/data/profile/progress/LevelSystem\n*L\n23#1:46\n23#1:47,3\n*E\n"})
public final class LevelSystem {
   @NotNull
   public static final LevelSystem INSTANCE = new LevelSystem();
   @NotNull
   private static final EconomyPlugin plugin;
   private static List<Double> levelGoals;
   @NotNull
   private static String progressBarChar;
   @NotNull
   private static final List<Double> defaultGoals;

   private LevelSystem() {
   }

   public final void init() {
      FileConfiguration config = plugin.getMenusConfig().getConfig();
      List var10000 = config.getDoubleList("PROGRESS-MENU.LEVEL");
      Intrinsics.checkNotNullExpressionValue(var10000, "getDoubleList(...)");
      List configGoals = var10000;
      if (configGoals.isEmpty()) {
         var10000 = defaultGoals;
      } else {
         Iterable $this$map$iv = (Iterable)configGoals;
         int $i$f$map = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
         int $i$f$mapTo = 0;

         for(Object item$iv$iv : $this$map$iv) {
            Double it = (Double)item$iv$iv;
            int var11 = 0;
            destination$iv$iv.add(it);
         }

         var10000 = (List)destination$iv$iv;
      }

      levelGoals = var10000;
      String var14 = config.getString("PROGRESS-MENU.PROGRESS-BAR");
      if (var14 == null) {
         var14 = "■";
      }

      progressBarChar = var14;
   }

   public final double getMultiplierForLevel(int currentLevel) {
      double var10000;
      if (currentLevel <= 0) {
         var10000 = (double)1.0F;
      } else {
         List var10001 = levelGoals;
         if (var10001 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("levelGoals");
            var10001 = null;
         }

         var10000 = currentLevel >= var10001.size() ? (double)3.0F : (double)1.0F + (double)currentLevel * 0.1;
      }

      return var10000;
   }

   public final double getNextLevelGoal(int currentLevel) {
      List var10001 = levelGoals;
      if (var10001 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("levelGoals");
         var10001 = null;
      }

      double var2;
      if (currentLevel >= var10001.size()) {
         List var10000 = levelGoals;
         if (var10000 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("levelGoals");
            var10000 = null;
         }

         var2 = ((Number)CollectionsKt.last(var10000)).doubleValue();
      } else {
         List var3 = levelGoals;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("levelGoals");
            var3 = null;
         }

         var2 = ((Number)var3.get(currentLevel)).doubleValue();
      }

      return var2;
   }

   @NotNull
   public final String getProgressBarChar() {
      return progressBarChar;
   }

   public final int getMaxLevel() {
      List var10000 = levelGoals;
      if (var10000 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("levelGoals");
         var10000 = null;
      }

      return var10000.size();
   }

   static {
      plugin = EconomyPlugin.Companion.getINSTANCE();
      progressBarChar = "■";
      Double[] var0 = new Double[]{(double)25000.0F, (double)150000.0F, (double)500000.0F, (double)1000000.0F, (double)5000000.0F, (double)2.5E7F, (double)2.5E8F, (double)5.5E8F, (double)8.5E8F, (double)1.0E9F, (double)2.0E9F, (double)4.0E9F, (double)8.0E9F, (double)1.0E10F, (double)2.0E10F, (double)4.0E10F, (double)8.0E10F, (double)1.6E11F, (double)3.2E11F, (double)6.4E11F};
      defaultGoals = CollectionsKt.listOf(var0);
   }
}
