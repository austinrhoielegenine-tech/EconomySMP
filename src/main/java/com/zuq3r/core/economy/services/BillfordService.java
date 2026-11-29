package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/zuq3r/core/economy/services/BillfordService;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "dateFormat", "Ljava/text/SimpleDateFormat;", "running", "", "init", "", "updateBillford", "getCountdown", "", "formatTime", "millis", "", "Economy"}
)
public final class BillfordService {
   @NotNull
   public static final BillfordService INSTANCE = new BillfordService();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(BillfordService::plugin_delegate$lambda$0);
   @NotNull
   private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
   private static boolean running;

   private BillfordService() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void init() {
      if (!running) {
         FileConfiguration config = this.getPlugin().getBillfordConfig().getConfig();
         if (config.getBoolean("COUNTDOWN.ENABLED", false)) {
            running = true;
            this.getPlugin().getFoliaScheduler().async().runAtFixedRate(BillfordService::init$lambda$0, 1L, 20L);
         }
      }
   }

   public final void updateBillford() {
      Object var16 = null;
      FileConfiguration config = this.getPlugin().getBillfordConfig().getConfig();
      if (config.getBoolean("COUNTDOWN.ENABLED", false)) {
         String var10000 = config.getString("COUNTDOWN.START_DATE");
         if (var10000 != null) {
            String startDateStr;
            int intervalDays;
            label32: {
               startDateStr = var10000;
               intervalDays = config.getInt("COUNTDOWN.INTERVAL_DAYS", 3);
               ConfigurationSection billfordSection = config.getConfigurationSection("BILLFORD");
               if (billfordSection != null) {
                  Set var15 = billfordSection.getKeys(false);
                  if (var15 != null) {
                   var16 = var15.size();
                     break label32;
                  }
               }

             var16 = 1;
            }

            int totalBillfords = var16;

            try {
               Date startDate = dateFormat.parse(startDateStr);
               Date now = new Date();
               if (now.before(startDate)) {
                  return;
               }

               long diffInMillis = now.getTime() - startDate.getTime();
               long diffInDays = TimeUnit.MILLISECONDS.toDays(diffInMillis);
               int calculatedBillford = (int)(diffInDays / (long)intervalDays % (long)totalBillfords) + 1;
               int currentBillford = config.getInt("CURRENT", 1);
               if (calculatedBillford != currentBillford) {
                  config.set("CURRENT", calculatedBillford);
                  this.getPlugin().getBillfordConfig().save();
                  this.getPlugin().getCUY().getLogger().info("[Billford] Automatically updated CURRENT to " + calculatedBillford + ".");
               }
            } catch (Exception e) {
               this.getPlugin().getCUY().getLogger().severe("[Billford] Error parsing START_DATE: " + e.getMessage());
            }

         }
      }
   }

   @NotNull
   public final String getCountdown() {
      FileConfiguration config = this.getPlugin().getBillfordConfig().getConfig();
      if (!config.getBoolean("COUNTDOWN.ENABLED", false)) {
         return "Disabled";
      } else {
         String var10000 = config.getString("COUNTDOWN.START_DATE");
         if (var10000 == null) {
            return "N/A";
         } else {
            String startDateStr = var10000;
            int intervalDays = config.getInt("COUNTDOWN.INTERVAL_DAYS", 3);

            try {
               Date startDate = dateFormat.parse(startDateStr);
               Date now = new Date();
               if (now.before(startDate)) {
                  long diff = startDate.getTime() - now.getTime();
                  var10000 = this.formatTime(diff);
                  return "Starts in: " + var10000;
               } else {
                  long diffInMillis = now.getTime() - startDate.getTime();
                  long intervalMillis = TimeUnit.DAYS.toMillis((long)intervalDays);
                  long timeIntoCurrentInterval = diffInMillis % intervalMillis;
                  long timeRemaining = intervalMillis - timeIntoCurrentInterval;
                  return this.formatTime(timeRemaining);
               }
            } catch (Exception var14) {
               return "Error";
            }
         }
      }
   }

   private final String formatTime(long millis) {
      long days = TimeUnit.MILLISECONDS.toDays(millis);
      long hours = TimeUnit.MILLISECONDS.toHours(millis) % (long)24;
      long minutes = TimeUnit.MILLISECONDS.toMinutes(millis) % (long)60;
      long seconds = TimeUnit.MILLISECONDS.toSeconds(millis) % (long)60;
      return days > 0L ? days + "d " + hours + "h " + minutes + "m" : (hours > 0L ? hours + "h " + minutes + "m" : (minutes > 0L ? minutes + "m " + seconds + "s" : seconds + "s"));
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void init$lambda$0(TaskImplementation it) {
      INSTANCE.updateBillford();
   }
}
