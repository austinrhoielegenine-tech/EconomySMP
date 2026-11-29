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
      CharSequence var10000 = (CharSequence)com.zuq3r.core.economy.utils.KtDefaults.replace$default(name, "_", " ", false, 4, (Object)null);
      String[] var2 = new String[]{" "};
      return com.zuq3r.core.economy.utils.KtDefaults.joinToString$default((Iterable)com.zuq3r.core.economy.utils.KtDefaults.split$default(var10000, var2, false, 0, 6, (Object)null), (CharSequence)" ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, Utilities::formatItemName$lambda$0, 30, (Object)null);
   }

   public final double calculatePercentage(double current, double goal) {
      if (goal <= (double)0.0F) {
         return (double)100.0F;
      } else {
         return current >= goal ? (double)100.0F : current / goal * (double)100.0F;
      }
   }

   public final void sendBlockParticles(@NotNull Block block, @NotNull String toolType) {
      ConfigurationSection section;
      String var27;
      label63: {
         Intrinsics.checkNotNullParameter(block, "block");
         Intrinsics.checkNotNullParameter(toolType, "toolType");
         var27 = toolType.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var27, "toUpperCase(...)");
         String configPath = "AMETHYST-TOOLS." + var27 + ".PARTICLE";
         section = this.getPlugin().getMainConfig().getConfig().getConfigurationSection(configPath);
         if (section != null) {
            var27 = section.getString("NAME");
            if (var27 != null) {
               break label63;
            }
         }

         var27 = "PORTAL";
      }

      String type = var27;
      int amount = section != null ? section.getInt("AMOUNT", 10) : 10;
      String materialName = section != null ? section.getString("MATERIAL") : null;

      try {
         double x = (double)block.getX() + (double)0.5F;
         double y = (double)block.getY() + (double)0.5F;
         double z = (double)block.getZ() + (double)0.5F;

         try {
            String var10001 = type.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10001, "toUpperCase(...)");
            Field field = ParticleTypes.class.getField(var10001);
            Object var30 = field.get((Object)null);
            Intrinsics.checkNotNull(var30, "null cannot be cast to non-null type com.github.retrooper.packetevents.protocol.particle.type.ParticleType<*>");
            ParticleType var26 = (ParticleType)var30;
         } catch (Exception var21) {
            ParticleType var17 = ParticleTypes.PORTAL;
            Intrinsics.checkNotNull(var17);
         }

         throw new KotlinNothingValueException();
      } catch (Exception var22) {
         try {
            org.bukkit.Particle y;
            try {
               var27 = type.toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var27, "toUpperCase(...)");
               y = org.bukkit.Particle.valueOf(var27);
            } catch (Exception var19) {
               y = org.bukkit.Particle.PORTAL;
            }

            org.bukkit.Particle bukkitParticle = y;
            Object data = null;
            if (materialName != null) {
               Material z;
               try {
                  var27 = materialName.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var27, "toUpperCase(...)");
                  z = Material.valueOf(var27);
               } catch (Exception var18) {
                  z = null;
               }

               if (z != null) {
                  data = z.createBlockData();
               }
            }

            block.getWorld().spawnParticle(bukkitParticle, block.getLocation().add((double)0.5F, (double)0.5F, (double)0.5F), amount, (double)0.25F, (double)0.25F, (double)0.25F, (double)0.0F, data);
         } catch (Exception var20) {
         }

      }
   }

   @NotNull
   public final String processPlaceholders(@NotNull Player player, @NotNull String text) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(text, "text");
      String var10000;
      if (this.getPlugin().getCUY().getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
         String var3 = PlaceholderAPI.setPlaceholders(player, text);
         Intrinsics.checkNotNull(var3);
         var10000 = var3;
      } else {
         var10000 = text;
      }

      return var10000;
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final CharSequence formatItemName$lambda$0(String word) {
      Intrinsics.checkNotNullParameter(word, "word");
      String var10000 = word.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      String var1 = var10000;
      if (((CharSequence)var1).length() > 0) {
         StringBuilder var6 = new StringBuilder();
         char it = var1.charAt(0);
         StringBuilder var4 = var6;
         int var3 = 0;
         String var7 = String.valueOf(it);
         Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type java.lang.String");
         var7 = var7.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var7, "toUpperCase(...)");
         StringBuilder var9 = var4.append((CharSequence)var7);
         var3 = 1;
         String var10001 = var1.substring(var3);
         Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
         var10000 = var9.append(var10001).toString();
      } else {
         var10000 = var1;
      }

      return (CharSequence)var10000;
   }
}
