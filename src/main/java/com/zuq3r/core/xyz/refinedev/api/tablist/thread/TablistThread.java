package com.zuq3r.core.xyz.refinedev.api.tablist.thread;

import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import lombok.Generated;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import com.zuq3r.core.xyz.refinedev.api.tablist.TablistHandler;
import com.zuq3r.core.xyz.refinedev.api.tablist.setup.TabLayout;

public class TablistThread {
   @Generated
   private static final Logger log = LogManager.getLogger(TablistThread.class);
   private static final boolean FOLIA;
   private static final Method GET_ASYNC_SCHEDULER;
   private static final Method RUN_AT_FIXED_RATE;
   private static final Method CANCEL_TASK;
   private final TablistHandler handler;
   private Object taskHandle;

   static {
      boolean var0 = false;
      Method var1 = null;
      Method var2 = null;
      Method var3 = null;

      try {
         Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
         var0 = true;
         var1 = Bukkit.class.getMethod("getAsyncScheduler");
         Object var4 = var1.invoke((Object)null);

         Method[] var8;
         for(Method var5 : var8 = var4.getClass().getMethods()) {
            if (var5.getName().equals("runAtFixedRate") && var5.getParameterCount() == 5) {
               var2 = var5;
               break;
            }
         }

         Class var10 = Class.forName("io.papermc.paper.threadedregions.scheduler.ScheduledTask");
         var3 = var10.getMethod("cancel");
      } catch (Exception var9) {
      }

      FOLIA = var0;
      GET_ASYNC_SCHEDULER = var1;
      RUN_AT_FIXED_RATE = var2;
      CANCEL_TASK = var3;
   }

   public TablistThread(TablistHandler var1) {
      this.handler = var1;
   }

   public void start() {
      JavaPlugin var1 = this.handler.getPlugin();
      long var2 = this.handler.getTicks();
      if (FOLIA && GET_ASYNC_SCHEDULER != null && RUN_AT_FIXED_RATE != null) {
         long var4 = var2 * 50L;

         try {
            Object var6 = GET_ASYNC_SCHEDULER.invoke((Object)null);
            this.taskHandle = RUN_AT_FIXED_RATE.invoke(var6, var1, (Consumer)(var1x) -> this.tick(), var4, var4, TimeUnit.MILLISECONDS);
         } catch (Exception var7) {
            log.error("[TablistAPI] Failed to start Folia async scheduler, falling back to BukkitScheduler", var7);
            this.startBukkit(var1, var2);
         }
      } else {
         this.startBukkit(var1, var2);
      }

   }

   private void startBukkit(JavaPlugin var1, long var2) {
      this.taskHandle = Bukkit.getScheduler().runTaskTimerAsynchronously(var1, this::tick, var2, var2);
   }

   public void terminate() {
      if (this.taskHandle != null) {
         if (FOLIA && CANCEL_TASK != null && !(this.taskHandle instanceof BukkitTask)) {
            try {
               CANCEL_TASK.invoke(this.taskHandle);
            } catch (Exception var2) {
               log.error("[TablistAPI] Failed to cancel Folia scheduler task", var2);
            }
         } else if (this.taskHandle instanceof BukkitTask) {
            ((BukkitTask)this.taskHandle).cancel();
         }

         this.taskHandle = null;
      }
   }

   private void tick() {
      if (!this.handler.getPlugin().isEnabled()) {
         this.terminate();
      } else {
         for(TabLayout var1 : this.handler.getLayoutMapping().values()) {
            var1.refresh();
         }

      }
   }
}
