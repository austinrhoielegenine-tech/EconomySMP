package com.zuq3r.core.economy.commands.player;

import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bukkit.Location;
import org.bukkit.World.Environment;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import revxrsal.commands.annotation.Command;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.managers.CuboidManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;
import com.zuq3r.core.economy.utils.PlayerUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"},
   d2 = {"Lcom/zuq3r/core/economy/commands/player/FindPlayerCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onFindPlayer", "", "player", "Lorg/bukkit/entity/Player;", "target", "Economy"}
)
public final class FindPlayerCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(FindPlayerCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"findplayer", "fp"})
   public final void onFindPlayer(@NotNull Player player, @NotNull Player target) {
      String var13 = null;
      Object location = null;
      String var14 = null;
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(target, "target");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Location var10000 = target.getLocation();
         Intrinsics.checkNotNullExpressionValue(var10000, "getLocation(...)");
         Location targetLocation = var10000;
         CuboidManager cuboidManager = this.getPlugin().getManagerHandler().getCuboidManager();
         Iterator var8 = ((Iterable)cuboidManager.getAllCuboids()).iterator();

         while(true) {
            if (var8.hasNext()) {
               Cuboid cuboid = (Cuboid)var8.next();
               int var10 = 0;
               String var12 = cuboidManager.getCuboidArea(cuboid).contains(targetLocation) ? (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"afk", true) ? "AFK" : (StringsKt.contains((CharSequence)cuboid.getName(), (CharSequence)"spawn", true) ? "Spawn" : null)) : null;
               if (var12 == null) {
                  continue;
               }

             var13 = var12;
               break;
            }

          var13 = null;
            break;
         }

         if (var13 == null) {
            switch (FindPlayerCommand.WhenMappings.$EnumSwitchMapping$0[target.getWorld().getEnvironment().ordinal()]) {
               case 1 -> var13 = "Overworld";
               case 2 -> var13 = "Nether";
               case 3 -> var13 = "The End";
               default -> var13 = "Unknown";
            }
         }

         label62: {
          location = var13;
            switch (location) {
               case "Nether":
                var14 = "NETHER";
                  break label62;
               case "AFK":
                var14 = "AFK";
                  break label62;
               case "Spawn":
                var14 = "SPAWN";
                  break label62;
               case "The End":
                var14 = "THE_END";
                  break label62;
               case "Overworld":
                var14 = "OVERWORLD";
                  break label62;
            }

          var14 = "UNKNOWN";
         }

         String msgKey = var14;
         String raw = this.getPlugin().getMessagesConfig().getConfig().getString("FINDPLAYER." + msgKey);
         String var15 = raw;
         if (raw == null) {
            var15 = "&7" + target.getName() + "'s in the &b" + location;
         }

         String var10002 = target.getName();
         Intrinsics.checkNotNullExpressionValue(var10002, "getName(...)");
         String message = com.zuq3r.core.economy.utils.KtDefaults.replace$default(var15, "{player}", var10002, false, 4, (Object)null);
         player.sendMessage(CC.INSTANCE.translate(message));
         PlayerUtils.INSTANCE.sendActionBar(player, message);
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Environment.values().length];

         try {
            var0[Environment.NORMAL.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[Environment.NETHER.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[Environment.THE_END.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
