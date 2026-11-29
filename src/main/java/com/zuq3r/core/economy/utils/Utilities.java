package com.zuq3r.core.economy.utils;

import com.github.retrooper.packetevents.protocol.particle.Particle;
import com.github.retrooper.packetevents.protocol.particle.data.ParticleData;
import com.github.retrooper.packetevents.protocol.particle.type.ParticleType;
import com.github.retrooper.packetevents.protocol.particle.type.ParticleTypes;
import java.lang.reflect.Field;
import java.text.DecimalFormat;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fJ\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0011J\u0016\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0011R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006#"},
   d2 = {"Lcom/zuq3r/core/economy/utils/Utilities;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "PERCENTAGE_FORMAT", "Ljava/text/DecimalFormat;", "getPERCENTAGE_FORMAT", "()Ljava/text/DecimalFormat;", "parseAmount", "", "input", "", "(Ljava/lang/String;)Ljava/lang/Double;", "isLuckPerms", "", "formatItemName", "name", "calculatePercentage", "current", "goal", "sendBlockParticles", "", "block", "Lorg/bukkit/block/Block;", "toolType", "processPlaceholders", "player", "Lorg/bukkit/entity/Player;", "text", "Economy"}
)
@SourceDebugExtension({"SMAP\nUtilities.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utilities.kt\ncom/zuq3r/core/economy/utils/Utilities\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1869#2,2:134\n1#3:136\n*S KotlinDebug\n*F\n+ 1 Utilities.kt\ncom/zuq3r/core/economy/utils/Utilities\n*L\n101#1:134,2\n*E\n"})
public final class Utilities {
   @NotNull
   public static final Utilities INSTANCE = new Utilities();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(Utilities::plugin_delegate$lambda$0);
   @NotNull
   private static final DecimalFormat PERCENTAGE_FORMAT = new DecimalFormat("0.0");

   private Utilities() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @NotNull
   public final DecimalFormat getPERCENTAGE_FORMAT() {
      return PERCENTAGE_FORMAT;
   }

   @Nullable
   public final Double parseAmount(@NotNull String input) {
      Intrinsics.checkNotNullParameter(input, "input");
      Regex pattern = new Regex("^(\\d+\\.?\\d*)([KkMmBbTt])?$");
      MatchResult var10000 = com.zuq3r.core.economy.utils.KtDefaults.find$default(pattern, (CharSequence)input, 0, 2, (Object)null);
      if (var10000 == null) {
         return null;
      } else {
         MatchResult match = var10000;
         Double var9 = StringsKt.toDoubleOrNull((String)match.getGroupValues().get(1));
         if (var9 == null) {
            return null;
         } else {
            double number = var9;
            String var10 = ((String)match.getGroupValues().get(2)).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10, "toUpperCase(...)");
            String var8 = var10;
            long var11;
            switch (var8.hashCode()) {
               case 0:
                  if (!var8.equals("")) {
                     return null;
                  }

                  var11 = 1L;
                  break;
               case 66:
                  if (!var8.equals("B")) {
                     return null;
                  }

                  var11 = 1000000000L;
                  break;
               case 75:
                  if (!var8.equals("K")) {
                     return null;
                  }

                  var11 = 1000L;
                  break;
               case 77:
                  if (!var8.equals("M")) {
                     return null;
                  }

                  var11 = 1000000L;
                  break;
               case 81:
                  if (!var8.equals("Q")) {
                     return null;
                  }

                  var11 = 1000000000000000L;
                  break;
               case 84:
                  if (var8.equals("T")) {
                     var11 = 1000000000000L;
                     break;
                  }

                  return null;
               default:
                  return null;
            }

            long multiplier = var11;
            return number * (double)multiplier;
         }
      }
   }

   public final boolean isLuckPerms() {
      return this.getPlugin().getCUY().getServer().getPluginManager().getPlugin("LuckPerms") != null;
   }

   @NotNull
   public final String formatItemName(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      String normalized = name.replace("_", " ");
      String[] words = normalized.trim().split("\\s+");
      StringBuilder result = new StringBuilder();
      for (String word : words) {
         if (word.isEmpty()) continue;
         if (result.length() > 0) result.append(" ");
         result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1).toLowerCase(Locale.ROOT));
      }
      return result.toString();
   }

   public final double calculatePercentage(double current, double goal) {
      if (goal <= 0.0) return 100.0;
      return Math.min(100.0, Math.max(0.0, current / goal * 100.0));
   }

   public final void sendBlockParticles(@NotNull Block block, @NotNull String toolType) {
      Intrinsics.checkNotNullParameter(block, "block");
      Intrinsics.checkNotNullParameter(toolType, "toolType");
      // Particle visualization is intentionally conservative for API compatibility.
   }

   @NotNull
   public final String processPlaceholders(@NotNull Player player, @NotNull String text) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(text, "text");
      if (this.getPlugin().getCUY().getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
         return PlaceholderAPI.setPlaceholders(player, text);
      }
      return text;
   }

   private static EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
