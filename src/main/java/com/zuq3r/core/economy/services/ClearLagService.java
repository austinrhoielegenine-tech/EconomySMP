package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.VersionUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/services/ClearLagService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "time", "", "warning", "", "init", "", "message", "clean", "Economy"}
)
@SourceDebugExtension({"SMAP\nClearLagService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClearLagService.kt\ncom/zuq3r/core/economy/services/ClearLagService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,106:1\n1869#2,2:107\n1869#2:109\n1870#2:112\n1869#2,2:113\n1869#2,2:118\n1869#2,2:120\n13805#3,2:110\n3919#3:115\n4434#3,2:116\n*S KotlinDebug\n*F\n+ 1 ClearLagService.kt\ncom/zuq3r/core/economy/services/ClearLagService\n*L\n23#1:107,2\n57#1:109\n57#1:112\n26#1:113,2\n81#1:118,2\n90#1:120,2\n62#1:110,2\n64#1:115\n64#1:116,2\n*E\n"})
public final class ClearLagService {
   @NotNull
   private final EconomyPlugin plugin;
   private final int time;
   @NotNull
   private final List<Integer> warning;

   public ClearLagService(@NotNull EconomyPlugin plugin) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
      this.time = this.plugin.getMainConfig().getConfig().getInt("CLEAR-LAG.EVERY", 5);
      Integer[] var2 = new Integer[]{60, 30, 15, 10, 5, 4, 3, 2, 1};
      this.warning = CollectionsKt.listOf(var2);
   }

   public final void init() {
      this.plugin.getFoliaScheduler().global().runAtFixedRate((a0) -> { ClearLagService.init$lambda$0(this, a0); }, 1L, (long)(20 * this.time * 60));
   }

   private final void message() {
      Iterable $this$forEach$iv = (Iterable)this.warning;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         int seconds = ((Number)element$iv).intValue();
         int var6 = 0;
         if (!CuyRuntimeGuard.INSTANCE.checkCuy()) {
            return;
         }

         this.plugin.getFoliaScheduler().global().runDelayed((a0) -> { ClearLagService.message$lambda$0$0(this, seconds, a0); }, (long)(20 * (this.time * 60 - seconds)));
      }

      this.plugin.getFoliaScheduler().global().runDelayed(() -> ClearLagService.message$lambda$1(this), (long)(20 * this.time * 60));
   }

   private final void clean() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         boolean animals = this.plugin.getMainConfig().getConfig().getBoolean("CLEAR-LAG.ANIMALS");
         boolean monsters = this.plugin.getMainConfig().getConfig().getBoolean("CLEAR-LAG.MONSTERS");
         boolean droppedItems = this.plugin.getMainConfig().getConfig().getBoolean("CLEAR-LAG.DROPPED-ITEMS");
         List var10000 = this.plugin.getMainConfig().getConfig().getStringList("CLEAR-LAG.EXCLUDED-WORLDS");
         Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
         List excludedWorlds = var10000;
         Ref.IntRef totalEntities = new Ref.IntRef();
         var10000 = this.plugin.getCUY().getServer().getWorlds();
         Intrinsics.checkNotNullExpressionValue(var10000, "getWorlds(...)");
         Iterable $this$forEach$iv = (Iterable)var10000;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            World world = (World)element$iv;
            int var11 = 0;
            if (!excludedWorlds.contains(world.getName())) {
               Chunk[] var20 = world.getLoadedChunks();
               Intrinsics.checkNotNullExpressionValue(var20, "getLoadedChunks(...)");
               Object[] $this$forEach$iv_93 = var20;
               int $i$f$forEach_94 = 0;
               int var14 = 0;

               for(int var15 = $this$forEach$iv_93.length; var14 < var15; ++var14) {
                  Object element$iv_98 = $this$forEach$iv_93[var14];
                  Chunk chunk = (Chunk)element$iv_98;
                  int var18 = 0;
                  this.plugin.getFoliaScheduler().region(chunk).run((a0) -> { ClearLagService.clean$lambda$0$0$0(chunk, totalEntities, droppedItems, animals, monsters, a0); });
               }
            }
         }

         this.plugin.getFoliaScheduler().global().run((a0) -> { ClearLagService.clean$lambda$1(this, totalEntities, a0); });
      }
   }

   private static final void init$lambda$0(ClearLagService this$0, TaskImplementation it) {
      this$0.message();
   }

   private static final void message$lambda$0$0(ClearLagService this$0, int $seconds, TaskImplementation it) {
      Collection var10000 = this$0.plugin.getCUY().getServer().getOnlinePlayers();
      Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
      Iterable $this$forEach$iv = (Iterable)var10000;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Player player = (Player)element$iv;
         int var8 = 0;
         ProfileManager var12 = this$0.plugin.getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile profile = var12.getProfile(var10001);
         if (profile != null) {
            int var11 = 0;
            if (profile.getSettings().getClearEntitiesMessages()) {
               CC var13 = CC.INSTANCE;
               String var10002 = this$0.plugin.getMessagesConfig().getConfig().getString("CLEAR-LAG.COUNTDOWN");
               Intrinsics.checkNotNull(var10002);
               player.sendMessage(var13.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{seconds}", String.valueOf($seconds), false, 4, (Object)null)));
            }
         }
      }

   }

   private static final void message$lambda$1(ClearLagService this$0) {
      this$0.clean();
   }

   private static final void clean$lambda$0$0$0(Chunk $chunk, Ref.IntRef $totalEntities, boolean $droppedItems, boolean $animals, boolean $monsters, TaskImplementation it) {
      Entity[] var10000 = $chunk.getEntities();
      Intrinsics.checkNotNullExpressionValue(var10000, "getEntities(...)");
      Object[] $this$filter$iv = var10000;
      int $i$f$filter = 0;
      Object[] $this$filterTo$iv$iv = $this$filter$iv;
      Collection destination$iv$iv = (Collection)(new ArrayList());
      int $i$f$filterTo = 0;
      int var12 = 0;

      for(int var13 = $this$filter$iv.length; var12 < var13; ++var12) {
         Object element$iv$iv = $this$filterTo$iv$iv[var12];
         Entity entity = (Entity)element$iv$iv;
         int var16 = 0;
         boolean var23;
         if (entity.hasMetadata("NPC")) {
            var23 = false;
         } else {
            label70: {
               if (entity.getCustomName() != null) {
                  String var24 = entity.getCustomName();
                  Intrinsics.checkNotNull(var24);
                  if (((CharSequence)var24).length() > 0) {
                     var23 = false;
                     break label70;
                  }
               }

               if ($droppedItems) {
                  VersionUtils var25 = VersionUtils.INSTANCE;
                  Intrinsics.checkNotNull(entity);
                  if (var25.isDroppedItem(entity)) {
                     var23 = true;
                     break label70;
                  }
               }

               var23 = $animals && entity instanceof Animals ? true : $monsters && entity instanceof Monster;
            }
         }

         if (var23) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List entitiesToRemove = (List)destination$iv$iv;
      Iterable<?> filterIter2 = (Iterable)entitiesToRemove;
      int $i$f$filter2 = 0;

      for(Object element$iv : filterIter2) {
         Entity entity = (Entity)element$iv;
         var12 = 0;
         entity.remove();
      }

      $totalEntities.element += entitiesToRemove.size();
   }

   private static final void clean$lambda$1(ClearLagService this$0, Ref.IntRef $totalEntities, TaskImplementation it) {
      Collection var10000 = this$0.plugin.getCUY().getServer().getOnlinePlayers();
      Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
      Iterable $this$forEach$iv = (Iterable)var10000;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         Player player = (Player)element$iv;
         int var8 = 0;
         ProfileManager var12 = this$0.plugin.getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile profile = var12.getProfile(var10001);
         if (profile != null) {
            int var11 = 0;
            if (profile.getSettings().getClearEntitiesMessages()) {
               CC var13 = CC.INSTANCE;
               String var10002 = this$0.plugin.getMessagesConfig().getConfig().getString("CLEAR-LAG.SUCCESS");
               Intrinsics.checkNotNull(var10002);
               player.sendMessage(var13.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(var10002, "{total}", String.valueOf($totalEntities.element), false, 4, (Object)null)));
            }
         }
      }

   }
}
