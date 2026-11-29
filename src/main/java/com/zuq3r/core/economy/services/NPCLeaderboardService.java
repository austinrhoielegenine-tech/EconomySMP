package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.data.HologramData;
import de.oliver.fancyholograms.api.data.TextHologramData;
import de.oliver.fancyholograms.api.hologram.Hologram;
import de.oliver.fancynpcs.api.FancyNpcsPlugin;
import de.oliver.fancynpcs.api.Npc;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Location;
import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.databases.LeaderboardEntry;
import com.zuq3r.core.economy.managers.LeaderboardManager;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0018H\u0002J(\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J\u0014\u0010 \u001a\u0004\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""},
   d2 = {"Lcom/zuq3r/core/economy/services/NPCLeaderboardService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "leaderboardManager", "Lcom/zuq3r/core/economy/managers/LeaderboardManager;", "getLeaderboardManager", "()Lcom/zuq3r/core/economy/managers/LeaderboardManager;", "leaderboardManager$delegate", "Lkotlin/Lazy;", "npcNames", "", "", "time", "", "currentFieldIndex", "leaderboardFields", "leaderboardIcons", "", "Lorg/bukkit/Material;", "leaderboardName", "init", "", "updateLeaderboards", "updateNpcHologram", "npc", "Lde/oliver/fancynpcs/api/Npc;", "npcIndex", "playerName", "playerValue", "findNpcByName", "name", "Economy"}
)
@SourceDebugExtension({"SMAP\nNPCLeaderboardService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NPCLeaderboardService.kt\ncom/zuq3r/core/economy/services/NPCLeaderboardService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1878#2,2:126\n1880#2:129\n1#3:128\n*S KotlinDebug\n*F\n+ 1 NPCLeaderboardService.kt\ncom/zuq3r/core/economy/services/NPCLeaderboardService\n*L\n66#1:126,2\n66#1:129\n*E\n"})
public final class NPCLeaderboardService {
   @NotNull
   private final EconomyPlugin plugin;
   @NotNull
   private final Lazy leaderboardManager$delegate;
   @NotNull
   private final List<String> npcNames;
   private final int time;
   private int currentFieldIndex;
   @NotNull
   private final List<String> leaderboardFields;
   @NotNull
   private final Map<String, Material> leaderboardIcons;
   @NotNull
   private final Map<String, String> leaderboardName;

   public NPCLeaderboardService(@NotNull EconomyPlugin plugin) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
      this.leaderboardManager$delegate = LazyKt.lazy(() -> NPCLeaderboardService.leaderboardManager_delegate$lambda$0(this));
      String[] var2 = new String[]{"top1", "top2", "top3"};
      this.npcNames = CollectionsKt.listOf(var2);
      this.time = this.plugin.getMainConfig().getConfig().getInt("LEADERBOARD.NPC-REFRESH", 1);
      var2 = new String[]{"money", "shards", "kills", "deaths", "playtime", "blocksPlaced", "blocksBroken", "mobsKilled", "killStreak", "highestKillStreak"};
      this.leaderboardFields = CollectionsKt.listOf(var2);
      Pair[] var4 = new Pair[]{TuplesKt.to("money", Material.EMERALD), TuplesKt.to("shards", Material.AMETHYST_SHARD), TuplesKt.to("kills", Material.DIAMOND_SWORD), TuplesKt.to("deaths", Material.SKELETON_SKULL), TuplesKt.to("playtime", Material.CLOCK), TuplesKt.to("blocksPlaced", Material.STONE), TuplesKt.to("blocksBroken", Material.COBBLESTONE), TuplesKt.to("mobsKilled", Material.ZOMBIE_HEAD), TuplesKt.to("killStreak", Material.DIAMOND_AXE), TuplesKt.to("highestKillStreak", Material.NETHERITE_SWORD)};
      this.leaderboardIcons = MapsKt.mapOf(var4);
      var4 = new Pair[]{TuplesKt.to("money", "Money"), TuplesKt.to("shards", "Shards"), TuplesKt.to("kills", "Kills"), TuplesKt.to("deaths", "Deaths"), TuplesKt.to("playtime", "Playtime"), TuplesKt.to("blocksPlaced", "Blocks Placed"), TuplesKt.to("blocksBroken", "Blocks Broken"), TuplesKt.to("mobsKilled", "Mobs Killed"), TuplesKt.to("killStreak", "Kill Streak"), TuplesKt.to("highestKillStreak", "Highest Kill Streak")};
      this.leaderboardName = MapsKt.mapOf(var4);
   }

   private final LeaderboardManager getLeaderboardManager() {
      Lazy var1 = this.leaderboardManager$delegate;
      return (LeaderboardManager)var1.getValue();
   }

   public final void init() {
      this.plugin.getFoliaScheduler().global().runAtFixedRate((a0) -> { NPCLeaderboardService.init$lambda$0(this, a0); }, 300L, (long)(20 * this.time * 60));
   }

   private final void updateLeaderboards() {
      String currentField = (String)this.leaderboardFields.get(this.currentFieldIndex);
      List topPlayers = CollectionsKt.take((Iterable)this.getLeaderboardManager().getLeaderboardByField(currentField), 3);
      Iterable $this$forEachIndexed$iv = (Iterable)topPlayers;
      int $i$f$forEachIndexed = 0;
      int index$iv = 0;

      for(Object item$iv : $this$forEachIndexed$iv) {
         int npcIndex = index$iv++;
         if (npcIndex < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         LeaderboardEntry entry = (LeaderboardEntry)item$iv;
         int var11 = 0;
         Npc npc = this.findNpcByName((String)CollectionsKt.getOrNull(this.npcNames, npcIndex));
         if (npc != null) {
            int var14 = 0;
            this.updateNpcHologram(npc, npcIndex, entry.getUsername(), entry.getValue().toString());
         }
      }

   }

   private final void updateNpcHologram(Npc npc, int npcIndex, String playerName, String playerValue) {
      HologramManager hologramManager = FancyHologramsPlugin.get().getHologramManager();
      String hologramName = "top" + (npcIndex + 1);
      String[] var8 = new String[]{CC.INSTANCE.translate("&bTop #" + (npcIndex + 1)), CC.INSTANCE.translate("&7" + playerName), CC.INSTANCE.translate("&e" + playerValue)};
      List lines = CollectionsKt.listOf(var8);
      Location hologramLocation = npc.getData().getLocation();
      Hologram existingHologram = (Hologram)hologramManager.getHologram(hologramName).orElse((Object)null);
      if (existingHologram == null) {
         TextHologramData hologramData = new TextHologramData(hologramName, hologramLocation);
         hologramData.setText(lines);
         hologramData.setLinkedNpcName(hologramName);
         hologramData.setPersistent(true);
         Hologram hologram = hologramManager.create((HologramData)hologramData);
         hologramManager.addHologram(hologram);
      } else {
         TextHologramData hologramData = new TextHologramData(hologramName, hologramLocation);
         hologramData.setText(lines);
         hologramData.setLinkedNpcName(hologramName);
         existingHologram.forceUpdate();
      }

      try {
         npc.removeForAll();
         npc.spawnForAll();
      } catch (Exception e) {
         CC var10000 = CC.INSTANCE;
         String var10001 = npc.getData().getName();
         var10000.console("Failed to update NPC skin for " + var10001 + ": " + e.getMessage());
      }

   }

   private final Npc findNpcByName(String name) {
      Npc var10000;
      if (name != null) {
         int var3 = 0;
         var10000 = FancyNpcsPlugin.get().getNpcManager().getNpc(name);
      } else {
         var10000 = null;
      }

      return var10000;
   }

   private static final LeaderboardManager leaderboardManager_delegate$lambda$0(NPCLeaderboardService this$0) {
      return this$0.plugin.getManagerHandler().getLeaderboardManager();
   }

   private static final void init$lambda$0(NPCLeaderboardService this$0, TaskImplementation it) {
      this$0.updateLeaderboards();
      this$0.currentFieldIndex = (this$0.currentFieldIndex + 1) % this$0.leaderboardFields.size();
   }
}
