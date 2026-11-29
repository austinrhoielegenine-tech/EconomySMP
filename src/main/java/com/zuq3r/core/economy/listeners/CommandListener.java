package com.zuq3r.core.economy.listeners;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.SoundUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/CommandListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onCombatCommand", "", "event", "Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;", "Economy"}
)
public final class CommandListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(CommandListener::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @EventHandler
   public final void onCombatCommand(@NotNull PlayerCommandPreprocessEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      Player var10000 = event.getPlayer();
      Intrinsics.checkNotNullExpressionValue(var10000, "getPlayer(...)");
      Player player = var10000;
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.getPlugin().getManagerHandler().getCombatManager().isInCombat(player)) {
            String var7 = event.getMessage();
            Intrinsics.checkNotNullExpressionValue(var7, "getMessage(...)");
            CharSequence var8 = (CharSequence)var7;
            String[] var4 = new String[]{" "};
            var8 = (CharSequence)com.zuq3r.core.economy.utils.KtDefaults.split$default(var8, var4, false, 0, 6, (Object)null).get(0);
            var4 = new String[]{":"};
            String command = (String)com.zuq3r.core.economy.utils.KtDefaults.split$default(var8, var4, false, 0, 6, (Object)null).get(0);
            List var10 = this.getPlugin().getMainConfig().getConfig().getStringList("COMBAT-MANAGER.BLOCK-COMMANDS");
            Intrinsics.checkNotNullExpressionValue(var10, "getStringList(...)");
            List blockedCommands = var10;
            if (blockedCommands.contains(command)) {
               event.setCancelled(true);
               SoundUtils.INSTANCE.playSound(player, "commands.error", Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
               CC var10001 = CC.INSTANCE;
               String var10002 = this.getPlugin().getMainConfig().getConfig().getString("COMBAT-MANAGER.BLOCK-MESSAGE");
               Intrinsics.checkNotNull(var10002);
               player.sendMessage(var10001.translate(var10002));
            }

         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
