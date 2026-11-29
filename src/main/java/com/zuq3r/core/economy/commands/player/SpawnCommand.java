package com.zuq3r.core.economy.commands.player;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import revxrsal.commands.annotation.Command;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.managers.TeleportManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.ui.spawn.SpawnMenu;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.LocationUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/SpawnCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onSpawn", "", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class SpawnCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(SpawnCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"spawn"})
   public final void onSpawn(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         FileConfiguration config = this.getPlugin().getMainConfig().getConfig();
         if (config.getBoolean("SETTINGS.SPAWN-MENU", true)) {
            (new SpawnMenu()).openMenu(player);
         } else {
            List allLocations = LocationUtils.INSTANCE.getAllSpawnLocations();
            if (allLocations.isEmpty()) {
               String var10000 = config.getString("MESSAGES.SPAWN_LOCATION_NOT_SET");
               if (var10000 == null) {
                  var10000 = "&cSpawn location &#6BF18D#{number} &cnot set";
               }

               String msg = var10000;
               player.sendMessage(CC.INSTANCE.translate(com.zuq3r.core.economy.utils.KtDefaults.replace$default(msg, "#{number}", "?", false, 4, (Object)null)));
               return;
            }

            Location target = (Location)CollectionsKt.random((Collection)allLocations, (Random)Random.Default);
            TeleportManager.addTeleport$default(this.getPlugin().getManagerHandler().getTeleportManager(), player, (Location)target, "SPAWN", 0L, (Function0)null, 24, (Object)null);
         }

      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
