package com.zuq3r.core.xyz.refinedev.api.tablist;

import com.github.retrooper.packetevents.PacketEventsAPI;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Team;
import com.zuq3r.core.xyz.refinedev.api.skin.SkinAPI;
import com.zuq3r.core.xyz.refinedev.api.tablist.adapter.TabAdapter;
import com.zuq3r.core.xyz.refinedev.api.tablist.listener.TabListener;
import com.zuq3r.core.xyz.refinedev.api.tablist.listener.TeamsPacketListener;
import com.zuq3r.core.xyz.refinedev.api.tablist.setup.TabLayout;
import com.zuq3r.core.xyz.refinedev.api.tablist.thread.TablistThread;

public class TablistHandler {
   @Generated
   private static final Logger log = LogManager.getLogger(TablistHandler.class);
   private static final boolean folia;
   private static TablistHandler instance;
   private final Map<UUID, TabLayout> layoutMapping = new ConcurrentHashMap();
   private final JavaPlugin plugin;
   private SkinAPI skinAPI;
   private TabAdapter adapter;
   private TabListener listener;
   private TablistThread thread;
   private PacketEventsAPI<?> packetEvents;
   private final boolean debug;
   private boolean hook;
   private boolean ignore1_7;
   private long ticks = 20L;

   static {
      boolean var0;
      try {
         Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
         var0 = true;
      } catch (ClassNotFoundException var2) {
         var0 = false;
      }

      folia = var0;
   }

   public TablistHandler(JavaPlugin var1) {
      instance = this;
      this.plugin = var1;
      this.debug = Boolean.getBoolean("BDebug");
   }

   public void init(PacketEventsAPI<?> var1) {
      this.packetEvents = var1;
      this.listener = new TabListener(this);
      this.packetEvents.getEventManager().registerListener(new TeamsPacketListener(this.packetEvents));
      Bukkit.getPluginManager().registerEvents(this.listener, this.plugin);
   }

   public void setupSkinCache(SkinAPI var1) {
      this.skinAPI = var1;
   }

   public void registerAdapter(TabAdapter var1, long var2) {
      Preconditions.checkNotNull(this.skinAPI, "SkinAPI was not registered!");
      this.adapter = var1;
      if (var2 < 20L) {
         log.info("[{}] Provided refresh tick rate for Tablist is too low, reverting to 20 ticks!", this.plugin.getName());
         this.ticks = 20L;
      } else {
         this.ticks = var2;
      }

      if (Bukkit.getMaxPlayers() < 60) {
         log.fatal("[{}] Max Players is below 60, this will cause issues for players on 1.7 and below!", this.plugin.getName());
      }

      this.thread = new TablistThread(this);
      this.thread.start();
   }

   public void unload() {
      if (this.listener != null) {
         HandlerList.unregisterAll(this.listener);
         this.listener = null;
      }

      for(Map.Entry var1 : (Iterable<Map.Entry>)(Iterable)this.layoutMapping.entrySet()) {
         UUID var3 = (UUID)var1.getKey();
         ((TabLayout)var1.getValue()).cleanup();
         Player var4 = Bukkit.getPlayer(var3);
         if (var4 != null && var4.isOnline()) {
            if (!isFolia()) {
               Team var5 = var4.getScoreboard().getTeam("rtab");
               if (var5 != null) {
                  var5.unregister();
               }
            }

            this.layoutMapping.remove(var3);
         }
      }

      this.thread.terminate();
      this.thread = null;
   }

   @Generated
   public static boolean isFolia() {
      return folia;
   }

   @Generated
   public static TablistHandler getInstance() {
      return instance;
   }

   @Generated
   public void setHook(boolean var1) {
      this.hook = var1;
   }

   @Generated
   public void setIgnore1_7(boolean var1) {
      this.ignore1_7 = var1;
   }

   @Generated
   public Map<UUID, TabLayout> getLayoutMapping() {
      return this.layoutMapping;
   }

   @Generated
   public JavaPlugin getPlugin() {
      return this.plugin;
   }

   @Generated
   public SkinAPI getSkinAPI() {
      return this.skinAPI;
   }

   @Generated
   public TabAdapter getAdapter() {
      return this.adapter;
   }

   @Generated
   public TabListener getListener() {
      return this.listener;
   }

   @Generated
   public TablistThread getThread() {
      return this.thread;
   }

   @Generated
   public PacketEventsAPI<?> getPacketEvents() {
      return this.packetEvents;
   }

   @Generated
   public boolean isDebug() {
      return this.debug;
   }

   @Generated
   public boolean isHook() {
      return this.hook;
   }

   @Generated
   public boolean isIgnore1_7() {
      return this.ignore1_7;
   }

   @Generated
   public long getTicks() {
      return this.ticks;
   }
}
