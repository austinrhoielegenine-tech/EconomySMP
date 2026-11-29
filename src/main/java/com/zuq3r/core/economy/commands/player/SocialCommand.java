package com.zuq3r.core.economy.commands.player;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.media.MediaMenu;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/SocialCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onStore", "", "player", "Lorg/bukkit/entity/Player;", "onDiscord", "onTwitter", "onMedia", "Economy"}
)
@SourceDebugExtension({"SMAP\nSocialCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialCommand.kt\ncom/zuq3r/core/economy/commands/player/SocialCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n1869#2,2:57\n1869#2,2:59\n1869#2,2:61\n*S KotlinDebug\n*F\n+ 1 SocialCommand.kt\ncom/zuq3r/core/economy/commands/player/SocialCommand\n*L\n21#1:57,2\n33#1:59,2\n45#1:61,2\n*E\n"})
public final class SocialCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(SocialCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"store"})
   public final void onStore(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         List var10000 = this.getPlugin().getMessagesConfig().getConfig().getStringList("SOCIAL.STORE");
         Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
         List format = var10000;
         Iterable $this$forEach$iv = (Iterable)format;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            int var8 = 0;
            CC var10001 = CC.INSTANCE;
            Intrinsics.checkNotNull(it);
            player.sendMessage(var10001.translate(it));
         }

      }
   }

   @Command({"discord"})
   public final void onDiscord(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         List var10000 = this.getPlugin().getMessagesConfig().getConfig().getStringList("SOCIAL.DISCORD");
         Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
         List format = var10000;
         Iterable $this$forEach$iv = (Iterable)format;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            int var8 = 0;
            CC var10001 = CC.INSTANCE;
            Intrinsics.checkNotNull(it);
            player.sendMessage(var10001.translate(it));
         }

      }
   }

   @Command({"twitter"})
   public final void onTwitter(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         List var10000 = this.getPlugin().getMessagesConfig().getConfig().getStringList("SOCIAL.TWITTER");
         Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
         List format = var10000;
         Iterable $this$forEach$iv = (Iterable)format;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            int var8 = 0;
            CC var10001 = CC.INSTANCE;
            Intrinsics.checkNotNull(it);
            player.sendMessage(var10001.translate(it));
         }

      }
   }

   @Command({"media"})
   public final void onMedia(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         (new MediaMenu()).openMenu(player);
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
