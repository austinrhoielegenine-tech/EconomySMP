package com.zuq3r.core.economy.services;

import com.cjcrafter.foliascheduler.TaskImplementation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.team.Team;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
   d2 = {"Lcom/zuq3r/core/economy/services/TeamViewService;", "", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "ticks", "", "init", "", "update", "Economy"}
)
@SourceDebugExtension({"SMAP\nTeamViewService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TeamViewService.kt\ncom/zuq3r/core/economy/services/TeamViewService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n1869#2,2:29\n*S KotlinDebug\n*F\n+ 1 TeamViewService.kt\ncom/zuq3r/core/economy/services/TeamViewService\n*L\n24#1:29,2\n*E\n"})
public final class TeamViewService {
   @NotNull
   private final EconomyPlugin plugin;
   private final int ticks;

   public TeamViewService(@NotNull EconomyPlugin plugin) {
      super();
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      this.plugin = plugin;
      this.ticks = this.plugin.getMainConfig().getConfig().getInt("LUNAR-CLIENT.TEAM-VIEW.UPDATE", 20);
   }

   public final void init() {
      this.plugin.getFoliaScheduler().global().runAtFixedRate((a0) -> { TeamViewService.init$lambda$0(this, a0); }, 20L, (long)this.ticks);
   }

   private final void update() {
      if (CuyRuntimeGuard.INSTANCE.checkCuy()) {
         Iterable $this$forEach$iv = (Iterable)this.plugin.getManagerHandler().getTeamManager().getAllTeams();
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            Team team = (Team)element$iv;
            int var6 = 0;
            team.refreshLunarMembers();
         }

      }
   }

   private static final void init$lambda$0(TeamViewService this$0, TaskImplementation it) {
      this$0.update();
   }
}
