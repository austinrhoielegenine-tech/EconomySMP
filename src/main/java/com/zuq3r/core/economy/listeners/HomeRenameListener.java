package com.zuq3r.core.economy.listeners;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.profile.ProfileHomeMenu;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/HomeRenameListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "追踪标识", "", "get追踪标识", "()Ljava/lang/String;", "set追踪标识", "(Ljava/lang/String;)V", "onChat", "", "event", "Lorg/bukkit/event/player/AsyncPlayerChatEvent;", "Companion", "Economy"}
)
public final class HomeRenameListener implements Listener {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(HomeRenameListener::plugin_delegate$lambda$0);
   @NotNull
   private String 追踪标识 = "%%__USER__%%";
   @NotNull
   private static final ConcurrentHashMap<UUID, Integer> renamingPlayers = new ConcurrentHashMap();

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @NotNull
   public final String get追踪标识() {
      return this.追踪标识;
   }

   public final void set追踪标识(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.追踪标识 = setValue;
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public final void onChat(@NotNull AsyncPlayerChatEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Integer var8 = (Integer)renamingPlayers.get(player.getUniqueId());
         if (var8 != null) {
            int homeId = var8;
            event.setCancelled(true);
            renamingPlayers.remove(player.getUniqueId());
            String var9 = event.getMessage();
            Intrinsics.checkNotNullExpressionValue(var9, "getMessage(...)");
            String newName = StringsKt.take(var9, 16);
            ProfileManager var10 = this.getPlugin().getManagerHandler().getProfileManager();
            UUID var10001 = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
            Profile var11 = var10.getProfile(var10001);
            if (var11 != null) {
               final Profile profile = var11;
               profile.getHomes().setHomeName(homeId, newName);
               BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           ProfileManager var10000 = HomeRenameListener.this.getPlugin().getManagerHandler().getProfileManager();
                           Profile var10001 = profile;
                           Continuation var10002 = (Continuation)this;
                           this.label = 1;
                           if (var10000.save(var10001, var10002) == var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation)(new <anonymous constructor>($completion));
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }, 3, (Object)null);
               String var12 = this.getPlugin().getMessagesConfig().getConfig().getString("HOME.RENAME-SUCCESS");
               if (var12 == null) {
                  var12 = "&7You rename your home to &b{name}";
               }

               String successMsg = var12;
               String formattedMsg = CC.INSTANCE.translate(StringsKt.replace$default(successMsg, "{name}", newName, false, 4, (Object)null));
               player.sendMessage(formattedMsg);
               this.getPlugin().getFoliaScheduler().entity((Entity)player).run(HomeRenameListener::onChat$lambda$0);
            }
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final void onChat$lambda$0(Profile $profile, Player $player, TaskImplementation <unused var>) {
      (new ProfileHomeMenu($profile)).openMenu($player);
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"},
      d2 = {"Lcom/zuq3r/core/economy/listeners/HomeRenameListener$Companion;", "", "<init>", "()V", "renamingPlayers", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "", "getRenamingPlayers", "()Ljava/util/concurrent/ConcurrentHashMap;", "Economy"}
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final ConcurrentHashMap<UUID, Integer> getRenamingPlayers() {
         return HomeRenameListener.renamingPlayers;
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
