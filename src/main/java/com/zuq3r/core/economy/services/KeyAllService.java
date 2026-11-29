package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0006\u0010\u0013\u001a\u00020\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"},
   d2 = {"Lcom/zuq3r/core/economy/services/KeyAllService;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "running", "", "time", "", "nextExecution", "", "init", "", "update", "countdown", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nKeyAllService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyAllService.kt\ncom/zuq3r/core/economy/services/KeyAllService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1869#2,2:67\n1869#2,2:69\n1869#2,2:71\n*S KotlinDebug\n*F\n+ 1 KeyAllService.kt\ncom/zuq3r/core/economy/services/KeyAllService\n*L\n38#1:67,2\n47#1:69,2\n49#1:71,2\n*E\n"})
public final class KeyAllService {
   @NotNull
   public static final KeyAllService INSTANCE = new KeyAllService();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(KeyAllService::plugin_delegate$lambda$0);
   private static boolean running;
   private static final int time;
   private static long nextExecution;

   private KeyAllService() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   public final void init() {
      if (!running) {
         running = true;
         nextExecution = System.currentTimeMillis() + (long)(time * 60 * 1000);
         this.getPlugin().getFoliaScheduler().global().runAtFixedRate(KeyAllService::init$lambda$0, 1L, (long)(20 * time * 60));
      }

   }

   private final void update() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         List var10000 = this.getPlugin().getMainConfig().getConfig().getStringList("KEY-ALL.COMMANDS");
         Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
         List commands = var10000;
         var10000 = this.getPlugin().getMainConfig().getConfig().getStringList("KEY-ALL.MESSAGE");
         Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
         List messages = var10000;
         if (!((Collection)commands).isEmpty()) {
            Iterable $this$forEach$iv = (Iterable)commands;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               String command = (String)element$iv;
               int var8 = 0;
               Intrinsics.checkNotNull(command);
               if (!StringsKt.isBlank((CharSequence)command)) {
                  Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command);
               }
            }
         } else {
            this.getPlugin().getCUY().getLogger().warning("KEY-ALL commands is empty.");
         }

         Collection var16 = Bukkit.getOnlinePlayers();
         Intrinsics.checkNotNullExpressionValue(var16, "getOnlinePlayers(...)");
         Iterable $this$forEach$iv = (Iterable)var16;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            Player player = (Player)element$iv;
            int var14 = 0;
            INSTANCE.getPlugin().getFoliaScheduler().entity((Entity)player).run((a0) -> { KeyAllService.update$lambda$1$0(messages, player, a0); });
         }

      }
   }

   @NotNull
   public final String countdown() {
      long currentTime = System.currentTimeMillis();
      long timeRemaining = RangesKt.coerceAtLeast(nextExecution - currentTime, 0L);
      long minutes = TimeUnit.MILLISECONDS.toMinutes(timeRemaining);
      long seconds = TimeUnit.MILLISECONDS.toSeconds(timeRemaining) % (long)60;
      return minutes + "m " + seconds + "s";
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void init$lambda$0(TaskImplementation it) {
      INSTANCE.update();
      nextExecution = System.currentTimeMillis() + (long)(time * 60 * 1000);
   }

   private static final void update$lambda$1$0(List $messages, Player $player, TaskImplementation it) {
      Iterable $this$forEach$iv = (Iterable)$messages;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         String message = (String)element$iv;
         int var8 = 0;
         Intrinsics.checkNotNull(message);
         String var10002 = $player.getName();
         Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
         String processedMessage = com.zuq3r.core.economy.utils.KtDefaults.replace$default(message, "%player%", var10002, false, 4, (Object)null);
         $player.sendMessage(CC.INSTANCE.translate(processedMessage));
      }

   }

   static {
      time = INSTANCE.getPlugin().getMainConfig().getConfig().getInt("KEY-ALL.EVERY", 60);
   }
}
