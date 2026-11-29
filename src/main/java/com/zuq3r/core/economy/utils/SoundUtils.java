package com.zuq3r.core.economy.utils;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/utils/SoundUtils;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "playSound", "", "player", "Lorg/bukkit/entity/Player;", "configPath", "", "defaultSound", "Lorg/bukkit/Sound;", "defaultVolume", "", "defaultPitch", "Economy"}
)
public final class SoundUtils {
   @NotNull
   public static final SoundUtils INSTANCE = new SoundUtils();
   @NotNull
   private static final EconomyPlugin plugin;

   private SoundUtils() {
   }

   public final void playSound(@NotNull Player player, @NotNull String configPath, @Nullable Sound defaultSound, float defaultVolume, float defaultPitch) {
      Object var20 = null;
      Object var17 = null;
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(configPath, "configPath");
      FileConfiguration var10000 = plugin.getSoundsConfig().getConfig();
      String var10001 = configPath.toUpperCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10001, "toUpperCase(...)");
      String configValue = var10000.getString(var10001);
      if (configValue != null && ((CharSequence)configValue).length() != 0) {
         CharSequence var14 = (CharSequence)configValue;
         String soundName = new String[]{"|"};
         List parts = com.zuq3r.core.economy.utils.KtDefaults.split$default(var14, soundName, false, 0, 6, (Object)null);
         if (!parts.isEmpty()) {
            label51: {
               soundName = (String)parts.get(0);
               String var15 = (String)CollectionsKt.getOrNull(parts, 1);
               if (var15 != null) {
                  Float var16 = StringsKt.toFloatOrNull(var15);
                  if (var16 != null) {
                   var17 = var16;
                     break label51;
                  }
               }

             var17 = defaultVolume;
            }

            float volume;
            label46: {
               volume = var17;
               String var18 = (String)CollectionsKt.getOrNull(parts, 2);
               if (var18 != null) {
                  Float var19 = StringsKt.toFloatOrNull(var18);
                  if (var19 != null) {
                   var20 = var19;
                     break label46;
                  }
               }

             var20 = defaultPitch;
            }

            float pitch = var20;

            try {
               if (com.zuq3r.core.economy.utils.KtDefaults.contains$default((CharSequence)soundName, (CharSequence)":", false, 2, (Object)null)) {
                  player.playSound(player.getLocation(), soundName, volume, pitch);
               } else {
                  String var21 = soundName.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var21, "toUpperCase(...)");
                  Sound sound = Sound.valueOf(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var21, ".", "_", false, 4, (Object)null));
                  player.playSound(player.getLocation(), sound, volume, pitch);
               }
            } catch (Exception var12) {
               if (defaultSound != null) {
                  player.playSound(player.getLocation(), defaultSound, defaultVolume, defaultPitch);
               }
            }

         }
      } else {
         if (defaultSound != null) {
            player.playSound(player.getLocation(), defaultSound, defaultVolume, defaultPitch);
         }

      }
   }

   // $FF: synthetic method
   public static void playSound$default(SoundUtils var0, Player var1, String var2, Sound var3, float var4, float var5, int var6, Object var7) {
      if ((var6 & 4) != 0) {
         var3 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = 1.0F;
      }

      if ((var6 & 16) != 0) {
         var5 = 1.0F;
      }

      var0.playSound(var1, var2, var3, var4, var5);
   }

   static {
      plugin = EconomyPlugin.Companion.getINSTANCE();
   }
}
