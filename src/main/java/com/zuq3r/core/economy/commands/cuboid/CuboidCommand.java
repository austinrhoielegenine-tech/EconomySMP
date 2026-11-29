package com.zuq3r.core.economy.commands.cuboid;

import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.annotation.Command;
import com.zuq3r.core.revxrsal.commands.annotation.Subcommand;
import com.zuq3r.core.revxrsal.commands.bukkit.annotation.CommandPermission;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.data.cuboid.Cuboid;
import com.zuq3r.core.economy.data.wand.Wand;
import com.zuq3r.core.economy.managers.CuboidManager;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;
import com.zuq3r.core.economy.utils.CC;

@Command({"cuboid"})
@CommandPermission("economy.admin")
@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u0017"},
   d2 = {"Lcom/zuq3r/core/economy/commands/cuboid/CuboidCommand;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "cuboidManager", "Lcom/zuq3r/core/economy/managers/CuboidManager;", "getCuboidManager", "()Lcom/zuq3r/core/economy/managers/CuboidManager;", "cuboidManager$delegate", "onCuboidListCommand", "", "player", "Lorg/bukkit/entity/Player;", "onCuboidCreateCommand", "name", "", "onCuboidDeleteCommand", "Economy"}
)
@SourceDebugExtension({"SMAP\nCuboidCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CuboidCommand.kt\ncom/zuq3r/core/economy/commands/cuboid/CuboidCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1869#2,2:73\n*S KotlinDebug\n*F\n+ 1 CuboidCommand.kt\ncom/zuq3r/core/economy/commands/cuboid/CuboidCommand\n*L\n31#1:73,2\n*E\n"})
public final class CuboidCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(CuboidCommand::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy cuboidManager$delegate = LazyKt.lazy(CuboidCommand::cuboidManager_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final CuboidManager getCuboidManager() {
      Lazy var1 = this.cuboidManager$delegate;
      return (CuboidManager)var1.getValue();
   }

   @Subcommand({"list"})
   public final void onCuboidListCommand(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Collection cuboids = this.getCuboidManager().getAllCuboids();
         if (cuboids.isEmpty()) {
            player.sendMessage(CC.INSTANCE.translate("&cNo cuboids have been created yet."));
         } else {
            player.sendMessage("");
            player.sendMessage(CC.INSTANCE.translate("&b&lCuboids List &7(&f" + cuboids.size() + "&7)"));
            Iterable $this$forEach$iv = (Iterable)cuboids;
            int $i$f$forEach = 0;

            for(Object element$iv : $this$forEach$iv) {
               Cuboid cuboid = (Cuboid)element$iv;
               int var8 = 0;
               player.sendMessage(CC.INSTANCE.translate(" &7- &f" + cuboid.getName()));
            }

            player.sendMessage(" ");
         }
      }
   }

   @Subcommand({"create"})
   public final void onCuboidCreateCommand(@NotNull Player player, @NotNull String name) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(name, "name");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         Wand var10000 = this.getPlugin().getManagerHandler().getWandManager().getWand(player);
         if (var10000 == null) {
            CuboidCommand $this$onCuboidCreateCommand_u24lambda_u240 = this;
            int var9 = 0;
            player.sendMessage(CC.INSTANCE.translate("&cWand not found."));
         } else {
            Wand wand = var10000;
            int var7 = 0;
            Pair var4 = new Pair(wand.getFirstLocation(), wand.getSecondLocation());
            Location firstLocation = (Location)var4.component1();
            Location secondLocation = (Location)var4.component2();
            if (firstLocation != null && secondLocation != null) {
               this.getCuboidManager().createCuboid(name, firstLocation, secondLocation);
               player.sendMessage(CC.INSTANCE.translate("&aCuboid created successfully &7(" + name + ")."));
            } else {
               player.sendMessage(CC.INSTANCE.translate("&cWand locations are not selected."));
            }
         }
      }
   }

   @Subcommand({"delete"})
   public final void onCuboidDeleteCommand(@NotNull Player player, @NotNull String name) {
      Intrinsics.checkNotNullParameter(player, "player");
      Intrinsics.checkNotNullParameter(name, "name");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         if (this.getCuboidManager().getCuboidByName(name) != null) {
            this.getCuboidManager().deleteCuboid(name);
            player.sendMessage(CC.INSTANCE.translate("&acuboid &7(" + name + ") &ahas been deleted."));
         } else {
            player.sendMessage(CC.INSTANCE.translate("&ccuboid &6(" + name + ") &cdoes not exist."));
         }

      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final CuboidManager cuboidManager_delegate$lambda$0(CuboidCommand this$0) {
      return this$0.getPlugin().getManagerHandler().getCuboidManager();
   }
}
