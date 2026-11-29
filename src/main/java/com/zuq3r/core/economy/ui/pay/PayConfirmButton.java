package com.zuq3r.core.economy.ui.pay;

import com.cjcrafter.foliascheduler.TaskImplementation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.ItemBuilder;
import com.zuq3r.core.economy.utils.PlayerUtils;
import com.zuq3r.core.economy.utils.menu.Button;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016JA\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032*\u0010\u0017\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00190\u0018\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0019H\u0002¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u00070\u000b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lcom/zuq3r/core/economy/ui/pay/PayConfirmButton;", "Lcom/zuq3r/core/economy/utils/menu/Button;", "targetName", "", "targetUuid", "Ljava/util/UUID;", "amountFr", "", "<init>", "(Ljava/lang/String;Ljava/util/UUID;D)V", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "getButtonItem", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "clicked", "", "clickType", "Lorg/bukkit/event/inventory/ClickType;", "getMessage", "key", "replacements", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "Economy"}
)
@SourceDebugExtension({"SMAP\nPayConfirmMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayConfirmMenu.kt\ncom/zuq3r/core/economy/ui/pay/PayConfirmButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,198:1\n1563#2:199\n1634#2,3:200\n37#3,2:203\n13805#4,2:205\n*S KotlinDebug\n*F\n+ 1 PayConfirmMenu.kt\ncom/zuq3r/core/economy/ui/pay/PayConfirmButton\n*L\n80#1:199\n80#1:200,3\n86#1:203,2\n171#1:205,2\n*E\n"})
public final class PayConfirmButton extends Button {
   @NotNull
   private final String targetName;
   @NotNull
   private final UUID targetUuid;
   private final double amountFr;
   @NotNull
   private final ConfigurationSection config;

   public PayConfirmButton(@NotNull String targetName, @NotNull UUID targetUuid, double amountFr) {
      Intrinsics.checkNotNullParameter(targetName, "targetName");
      Intrinsics.checkNotNullParameter(targetUuid, "targetUuid");
      super();
      this.targetName = targetName;
      this.targetUuid = targetUuid;
      this.amountFr = amountFr;
      ConfigurationSection var10001 = this.getPlugin().getMessagesConfig().getConfig().getConfigurationSection("BALANCE");
      if (var10001 == null) {
         throw new IllegalStateException("Balance configuration section not found");
      } else {
         this.config = var10001;
      }
   }

   @NotNull
   public ItemStack getButtonItem(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      String var10000 = this.getPlugin().getMenusConfig().getConfig().getString("PAY-CONFIRM-MENU.CONFIRM-BUTTON.MATERIAL");
      if (var10000 == null) {
         var10000 = "LIME_STAINED_GLASS_PANE";
      }

      Material var18 = Material.matchMaterial(var10000);
      Intrinsics.checkNotNull(var18);
      Material material = var18;
      String var19 = this.getPlugin().getMenusConfig().getConfig().getString("PAY-CONFIRM-MENU.CONFIRM-BUTTON.TITLE");
      if (var19 == null) {
         var19 = "&aᴄᴏɴꜰɪʀᴍ";
      }

      String name = var19;
      List var20 = this.getPlugin().getMenusConfig().getConfig().getStringList("PAY-CONFIRM-MENU.CONFIRM-BUTTON.LORE");
      Intrinsics.checkNotNullExpressionValue(var20, "getStringList(...)");
      List lore = var20;
      Iterable $this$map$iv = (Iterable)lore;
      int $i$f$map = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
      int $i$f$mapTo = 0;

      for(Object item$iv$iv : $this$map$iv) {
         String line = (String)item$iv$iv;
         int var14 = 0;
         Intrinsics.checkNotNull(line);
         destination$iv$iv.add(StringsKt.replace$default(line, "{amount}", PlayerUtils.INSTANCE.getNicestInteger(this.amountFr), false, 4, (Object)null));
      }

      List formattedLore = (List)destination$iv$iv;
      ItemBuilder var21 = (new ItemBuilder(material)).name(name);
      Collection $this$toTypedArray$iv = (Collection)formattedLore;
      int $i$f$toTypedArray = 0;
      String[] var16 = (String[])$this$toTypedArray$iv.toArray(new String[0]);
      return var21.addLore((String[])Arrays.copyOf(var16, var16.length)).build();
   }

   public void clicked(@NotNull final Player player, @NotNull ClickType clickType) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(clickType, "clickType");
      BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$1;
         Object L$2;
         double D$0;
         int label;
         // $FF: synthetic field
         private Object L$0;

         public final Object invokeSuspend(Object $result) {
            Profile profile;
            Profile targetProfile;
            label62: {
               CoroutineScope $this$launch;
               Object var12;
               Profile var20;
               label56: {
                  $this$launch = (CoroutineScope)this.L$0;
                  var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var18 = PayConfirmButton.this.getPlugin().getManagerHandler().getProfileManager();
                        UUID var10001 = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Profile var19 = var18.getProfile(var10001);
                        if (var19 == null) {
                           return Unit.INSTANCE;
                        }

                        profile = var19;
                        var20 = PayConfirmButton.this.getPlugin().getManagerHandler().getProfileManager().getProfile(PayConfirmButton.this.targetUuid);
                        if (var20 != null) {
                           break label56;
                        }

                        ProfileManager var21 = PayConfirmButton.this.getPlugin().getManagerHandler().getProfileManager();
                        var10001 = PayConfirmButton.this.targetUuid;
                        Continuation var10002 = (Continuation)this;
                        this.L$0 = $this$launch;
                        this.L$1 = profile;
                        this.label = 1;
                        var10000 = var21.loadOfflineProfile(var10001, var10002);
                        if (var10000 == var12) {
                           return var12;
                        }
                        break;
                     case 1:
                        profile = (Profile)this.L$1;
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break;
                     case 2:
                        double currentBalance = this.D$0;
                        targetProfile = (Profile)this.L$2;
                        profile = (Profile)this.L$1;
                        ResultKt.throwOnFailure($result);
                        break label62;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var20 = (Profile)var10000;
                  if (var20 == null) {
                     Player var8 = player;
                     PayConfirmButton var9 = PayConfirmButton.this;
                     int var11 = 0;
                     var8.sendMessage(var9.getMessage("PAY.TARGET-PROFILE-NOT-FOUND"));
                     return Unit.INSTANCE;
                  }
               }

               targetProfile = var20;
               if (!targetProfile.getSettings().getPayments()) {
                  player.sendMessage(PayConfirmButton.this.getMessage("PAY.TARGET-DISABLED-PAYMENTS"));
                  return Unit.INSTANCE;
               }

               if (PayConfirmButton.this.amountFr <= (double)0.0F) {
                  player.sendMessage(PayConfirmButton.this.getMessage("PAY.MUST-BE-POSITIVE"));
                  return Unit.INSTANCE;
               }

               double currentBalance = profile.getMoney();
               if (currentBalance < PayConfirmButton.this.amountFr) {
                  player.sendMessage(PayConfirmButton.this.getMessage("PAY.NOT-ENOUGH-MONEY"));
                  return Unit.INSTANCE;
               }

               profile.setMoney(profile.getMoney() - PayConfirmButton.this.amountFr);
               targetProfile.setMoney(targetProfile.getMoney() + PayConfirmButton.this.amountFr);
               ProfileManager var22 = PayConfirmButton.this.getPlugin().getManagerHandler().getProfileManager();
               Continuation var30 = (Continuation)this;
               this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
               this.L$1 = profile;
               this.L$2 = targetProfile;
               this.D$0 = currentBalance;
               this.label = 2;
               if (var22.save(targetProfile, var30) == var12) {
                  return var12;
               }
            }

            if (profile.getSettings().getPayAlerts()) {
               Player var23 = player;
               PayConfirmButton var27 = PayConfirmButton.this;
               Pair[] var7 = new Pair[]{TuplesKt.to("{player}", PayConfirmButton.this.targetName), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(PayConfirmButton.this.amountFr))};
               var23.sendMessage(var27.getMessage("PAY.SUCCESS-SENDER", var7));
               PlayerUtils var24 = PlayerUtils.INSTANCE;
               Player var28 = player;
               PayConfirmButton var31 = PayConfirmButton.this;
               var7 = new Pair[]{TuplesKt.to("{player}", PayConfirmButton.this.targetName), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(PayConfirmButton.this.amountFr))};
               var24.sendActionBar(var28, var31.getMessage("PAY.SUCCESS-SENDER", var7));
            }

            Player targetPlayer = Bukkit.getPlayer(PayConfirmButton.this.targetUuid);
            if (targetPlayer != null && targetProfile.getSettings().getPayAlerts()) {
               PayConfirmButton var29 = PayConfirmButton.this;
               Pair[] var16 = new Pair[]{TuplesKt.to("{player}", player.getName()), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(PayConfirmButton.this.amountFr))};
               targetPlayer.sendMessage(var29.getMessage("PAY.SUCCESS-RECEIVER", var16));
               PlayerUtils var25 = PlayerUtils.INSTANCE;
               PayConfirmButton var32 = PayConfirmButton.this;
               var16 = new Pair[]{TuplesKt.to("{player}", player.getName()), TuplesKt.to("{amount}", PlayerUtils.INSTANCE.getNicestInteger(PayConfirmButton.this.amountFr))};
               var25.sendActionBar(targetPlayer, var32.getMessage("PAY.SUCCESS-RECEIVER", var16));
            }

            PayConfirmButton.this.getPlugin().getFoliaScheduler().entity((Entity)player).run(<undefinedtype>::invokeSuspend$lambda$1);
            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         private static final void invokeSuspend$lambda$1(Player $player, TaskImplementation <unused var>) {
            $player.closeInventory();
         }
      }, 3, (Object)null);
   }

   private final String getMessage(String key, Pair<String, String>... replacements) {
      Object message = null;
      String var10000 = this.config.getString(key);
      if (var10000 == null) {
         return "&cMissing message for " + key;
      } else {
         Object var13 = var10000;
         Object[] $this$forEach$iv = replacements;
         int $i$f$forEach = 0;
         int var6 = 0;

         for(int var7 = replacements.length; var6 < var7; ++var6) {
            Object element$iv = $this$forEach$iv[var6];
            int var10 = 0;
            String key = (String)((Pair)element$iv).component1();
            String value = (String)((Pair)element$iv).component2();
            var13 = StringsKt.replace$default(var13, key, value, false, 4, (Object)null);
         }

         return CC.INSTANCE.translate(var13);
      }
   }
}
