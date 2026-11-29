package com.zuq3r.core.economy.commands.player;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Optional;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.rtp.RtpMenu;
import com.zuq3r.core.economy.utils.CC;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/RtpCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onRtp", "", "player", "Lorg/bukkit/entity/Player;", "world", "", "Economy"}
)
@SourceDebugExtension({"SMAP\nRtpCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RtpCommand.kt\ncom/zuq3r/core/economy/commands/player/RtpCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1761#2,3:36\n*S KotlinDebug\n*F\n+ 1 RtpCommand.kt\ncom/zuq3r/core/economy/commands/player/RtpCommand\n*L\n22#1:36,3\n*E\n"})
public final class RtpCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(RtpCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"rtp", "randomteleport", "wild", "wildtp"})
   public final void onRtp(@NotNull Player player, @Optional @Nullable String world) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (world != null) {
            List var10000 = this.getPlugin().getRtpConfig().getConfig().getStringList("DENIED-WORLDS");
            Intrinsics.checkNotNullExpressionValue(var10000, "getStringList(...)");
            List deniedWorlds = var10000;
            Iterable $this$any$iv = (Iterable)deniedWorlds;
            int $i$f$any = 0;
            boolean var11;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
               var11 = false;
            } else {
               Iterator var6 = $this$any$iv.iterator();

               while(true) {
                  if (!var6.hasNext()) {
                     var11 = false;
                     break;
                  }

                  Object element$iv = var6.next();
                  String it = (String)element$iv;
                  int var9 = 0;
                  if (StringsKt.equals(it, world, true)) {
                     var11 = true;
                     break;
                  }
               }
            }

            if (var11) {
               String var12 = this.getPlugin().getRtpConfig().getConfig().getString("MESSAGES.DESTINATION-DISABLED");
               if (var12 == null) {
                  var12 = "&cThis RTP destination is currently disabled.";
               }

               String message = var12;
               player.sendMessage(CC.INSTANCE.translate(message));
               return;
            }

            this.getPlugin().getManagerHandler().getRtpManager().rtp(player, world);
         } else {
            (new RtpMenu()).openMenu(player);
         }

      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
