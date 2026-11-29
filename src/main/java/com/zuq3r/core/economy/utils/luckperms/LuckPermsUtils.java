package com.zuq3r.core.economy.utils.luckperms;

import java.util.OptionalInt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/zuq3r/core/economy/utils/luckperms/LuckPermsUtils;", "", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "luckPerms", "Lnet/luckperms/api/LuckPerms;", "getPrefix", "", "player", "Lorg/bukkit/entity/Player;", "getPrefixWithName", "getPriority", "", "Economy"}
)
public final class LuckPermsUtils {
   @NotNull
   public static final LuckPermsUtils INSTANCE = new LuckPermsUtils();
   @NotNull
   private static final Lazy plugin$delegate = LazyKt.lazy(LuckPermsUtils::plugin_delegate$lambda$0);
   @NotNull
   private static final LuckPerms luckPerms;

   private LuckPermsUtils() {
   }

   private final EconomyPlugin getPlugin() {
      Lazy var1 = plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   @NotNull
   public final String getPrefix(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      User var10000 = luckPerms.getUserManager().getUser(player.getUniqueId());
      if (var10000 == null) {
         return "";
      } else {
         User user = var10000;
         String var3 = user.getCachedData().getMetaData().getPrefix();
         if (var3 == null) {
            var3 = "";
         }

         return var3;
      }
   }

   @NotNull
   public final String getPrefixWithName(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      User var10000 = luckPerms.getUserManager().getUser(player.getUniqueId());
      if (var10000 == null) {
         return "";
      } else {
         User user = var10000;
         String var3 = user.getCachedData().getMetaData().getPrefix();
         return var3 + player.getName();
      }
   }

   public final int getPriority(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      User var10000 = luckPerms.getUserManager().getUser(player.getUniqueId());
      if (var10000 == null) {
         return -1;
      } else {
         User user = var10000;
         String var5 = user.getPrimaryGroup();
         Intrinsics.checkNotNullExpressionValue(var5, "getPrimaryGroup(...)");
         String primaryGroup = var5;
         Group group = luckPerms.getGroupManager().getGroup(primaryGroup);
         int var7;
         if (group != null) {
            OptionalInt var6 = group.getWeight();
            if (var6 != null) {
               var7 = var6.orElse(-1);
               return var7;
            }
         }

         var7 = -1;
         return var7;
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   static {
      luckPerms = INSTANCE.getPlugin().getLuckPerms();
   }
}
