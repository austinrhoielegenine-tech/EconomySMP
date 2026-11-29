package com.zuq3r.core.economy.ui.wipe;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.databases.DatabaseAdapter;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"},
   d2 = {"Lcom/zuq3r/core/economy/ui/wipe/EconomyWipeMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "()V", "getTitle", "", "player", "Lorg/bukkit/entity/Player;", "getButtons", "", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "getSize", "Economy"}
)
public final class EconomyWipeMenu extends Menu {
   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return "&8ᴇᴄᴏɴᴏᴍʏ ᴡɪᴘᴇ ᴍᴇɴᴜ";
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      Map buttons = (Map)(new LinkedHashMap());
      int currentProfiles = this.getPlugin().getDatabaseAdapter().countProfiles();
      int currentTeams = this.getPlugin().getDatabaseAdapter().countTeams();
      int currentBounties = this.getPlugin().getDatabaseAdapter().countBounties();
      Integer var7 = 11;
      String[] var8 = new String[]{"&7There are &a" + currentProfiles + " &7profiles", "&7in the database.", "", "&aClick to delete all profiles."};
      WipeButton var11 = new WipeButton("&eᴘʀᴏꜰɪʟᴇ ᴅᴏᴄᴜᴍᴇɴᴛѕ", CollectionsKt.listOf(var8), Material.SKELETON_SKULL, EconomyWipeMenu::getButtons$lambda$0);
      buttons.put(var7, var11);
      var7 = 13;
      String[] var12 = new String[]{"&7There are &a" + currentBounties + " &7bounties", "&7in the database.", "", "&aClick to delete all bounties."};
      WipeButton var13 = new WipeButton("&cʙᴏᴜɴᴛɪᴇѕ ᴅᴏᴄᴜᴍᴇɴᴛѕ", CollectionsKt.listOf(var12), Material.PAPER, EconomyWipeMenu::getButtons$lambda$1);
      buttons.put(var7, var13);
      var7 = 15;
      String[] var14 = new String[]{"&7There are &a" + currentTeams + " &7teams", "&7in the database.", "", "&aClick to delete all teams."};
      WipeButton var15 = new WipeButton("&dᴛᴇᴀᴍ ᴅᴏᴄᴜᴍᴇɴᴛѕ", CollectionsKt.listOf(var14), Material.CYAN_BANNER, EconomyWipeMenu::getButtons$lambda$2);
      buttons.put(var7, var15);
      return buttons;
   }

   public int getSize() {
      return 27;
   }

   private static final Unit getButtons$lambda$0(final int $currentProfiles, final EconomyWipeMenu this$0, final Player $player) {
      if ($currentProfiles >= 1) {
         final long start = System.currentTimeMillis();
         BuildersKt.launch$default(this$0.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = this$0.getPlugin().getDatabaseAdapter();
                     Continuation var10001 = (Continuation)this;
                     this.label = 1;
                     if (var10000.wipeProfiles(var10001) == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               this$0.getPlugin().getManagerHandler().getProfileManager().clearAllProfiles();
               int var10002 = $currentProfiles;
               $player.sendMessage(CC.INSTANCE.translate("&eYou wiped &a" + var10002 + " &eprofiles. &7(Took " + (System.currentTimeMillis() - start) + "ms)"));
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }, 3, (Object)null);
      }

      return Unit.INSTANCE;
   }

   private static final Unit getButtons$lambda$1(final int $currentBounties, final EconomyWipeMenu this$0, final Player $player) {
      if ($currentBounties >= 1) {
         final long start = System.currentTimeMillis();
         BuildersKt.launch$default(this$0.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = this$0.getPlugin().getDatabaseAdapter();
                     Continuation var10001 = (Continuation)this;
                     this.label = 1;
                     if (var10000.wipeBounties(var10001) == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               this$0.getPlugin().getManagerHandler().getBountyManager().clearAllBounties();
               int var10002 = $currentBounties;
               $player.sendMessage(CC.INSTANCE.translate("&eYou wiped &a" + var10002 + " &ebounties. &7(Took " + (System.currentTimeMillis() - start) + "ms)"));
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }, 3, (Object)null);
      }

      return Unit.INSTANCE;
   }

   private static final Unit getButtons$lambda$2(final int $currentTeams, final EconomyWipeMenu this$0, final Player $player) {
      if ($currentTeams >= 1) {
         final long start = System.currentTimeMillis();
         BuildersKt.launch$default(this$0.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     DatabaseAdapter var10000 = this$0.getPlugin().getDatabaseAdapter();
                     Continuation var10001 = (Continuation)this;
                     this.label = 1;
                     if (var10000.wipeTeams(var10001) == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               this$0.getPlugin().getManagerHandler().getTeamManager().clearAllTeams();
               int var10002 = $currentTeams;
               $player.sendMessage(CC.INSTANCE.translate("&eYou wiped &a" + var10002 + " &eteams. &7(Took " + (System.currentTimeMillis() - start) + "ms)"));
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }, 3, (Object)null);
      }

      return Unit.INSTANCE;
   }
}
