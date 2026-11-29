package com.zuq3r.core.economy.commands.player;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.profile.Profile;
import com.zuq3r.core.economy.managers.ProfileManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007JA\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132*\u0010\u0015\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00170\u0016\"\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017H\u0002¢\u0006\u0002\u0010\u0018R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u00070\u000b¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/ShardsCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "config", "Lorg/bukkit/configuration/ConfigurationSection;", "Lorg/jetbrains/annotations/Nullable;", "onShards", "", "player", "Lorg/bukkit/entity/Player;", "target", "getMessage", "", "key", "replacements", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "Economy"}
)
@SourceDebugExtension({"SMAP\nShardsCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShardsCommand.kt\ncom/zuq3r/core/economy/commands/player/ShardsCommand\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,54:1\n13805#2,2:55\n*S KotlinDebug\n*F\n+ 1 ShardsCommand.kt\ncom/zuq3r/core/economy/commands/player/ShardsCommand\n*L\n49#1:55,2\n*E\n"})
public final class ShardsCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(ShardsCommand::plugin_delegate$lambda$0);
   @NotNull
   private final ConfigurationSection config;

   public ShardsCommand() {
      ConfigurationSection var10001 = this.getPlugin().getMessagesConfig().getConfig().getConfigurationSection("BALANCE");
      if (var10001 == null) {
         throw new IllegalStateException("Balance configuration section not found");
      } else {
         this.config = var10001;
      }
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"shards"})
   public final void onShards(@NotNull final Player player, @Optional @Nullable final Player target) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (target == null) {
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var10000 = ShardsCommand.this.getPlugin().getManagerHandler().getProfileManager();
                        UUID var10001 = player.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Profile var4 = var10000.getProfile(var10001);
                        if (var4 == null) {
                           return Unit.INSTANCE;
                        }

                        Profile profile = var4;
                        Player var5 = player;
                        ShardsCommand var6 = ShardsCommand.this;
                        Pair[] var3 = new Pair[]{TuplesKt.to("{amount}", String.valueOf(profile.getShards()))};
                        var5.sendMessage(var6.getMessage("YOUR-SHARDS", var3));
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }, 3, (Object)null);
         } else {
            BuildersKt.launch$default(this.getPlugin().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ProfileManager var10000 = ShardsCommand.this.getPlugin().getManagerHandler().getProfileManager();
                        UUID var10001 = target.getUniqueId();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
                        Profile var4 = var10000.getProfile(var10001);
                        if (var4 == null) {
                           return Unit.INSTANCE;
                        }

                        Profile targetProfile = var4;
                        Player var5 = player;
                        ShardsCommand var6 = ShardsCommand.this;
                        Pair[] var3 = new Pair[]{TuplesKt.to("{player}", target.getName()), TuplesKt.to("{amount}", String.valueOf(targetProfile.getShards()))};
                        var5.sendMessage(var6.getMessage("OTHER-SHARDS", var3));
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            }, 3, (Object)null);
         }
      }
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

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
