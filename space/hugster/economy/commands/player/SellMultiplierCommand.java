package space.hugster.economy.commands.player;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import revxrsal.commands.annotation.Command;
import space.hugster.economy.EconomyPlugin;
import space.hugster.economy.data.profile.Profile;
import space.hugster.economy.managers.ProfileManager;
import space.hugster.economy.security.CuyRuntimeGuard;
import space.hugster.economy.ui.sell.SellMultiplierMenu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lspace/hugster/economy/commands/player/SellMultiplierCommand;", "", "<init>", "()V", "plugin", "Lspace/hugster/economy/EconomyPlugin;", "getPlugin", "()Lspace/hugster/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "onSellMultiplier", "", "player", "Lorg/bukkit/entity/Player;", "Economy"}
)
public final class SellMultiplierCommand {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(SellMultiplierCommand::plugin_delegate$lambda$0);

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @Command({"sellmulti", "sellmultiplier"})
   public final void onSellMultiplier(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
         ProfileManager var10000 = this.getPlugin().getManagerHandler().getProfileManager();
         UUID var10001 = player.getUniqueId();
         Intrinsics.checkNotNullExpressionValue(var10001, "getUniqueId(...)");
         Profile var3 = var10000.getProfile(var10001);
         if (var3 != null) {
            Profile profile = var3;
            (new SellMultiplierMenu(profile)).openMenu(player);
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }
}
