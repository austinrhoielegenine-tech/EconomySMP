package com.zuq3r.core.economy.utils;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/utils/VersionUtils;", "", "<init>", "()V", "is21OrNewer", "", "isDroppedItem", "entity", "Lorg/bukkit/entity/Entity;", "getTopInventory", "Lorg/bukkit/inventory/Inventory;", "view", "Economy"}
)
public final class VersionUtils {
   @NotNull
   public static final VersionUtils INSTANCE = new VersionUtils();

   private VersionUtils() {
   }

   public final boolean is21OrNewer() {
      ServerVersion version = PacketEvents.getAPI().getServerManager().getVersion();
      return version.isNewerThanOrEquals(ServerVersion.V_1_21);
   }

   public final boolean isDroppedItem(@NotNull Entity entity) {
      Intrinsics.checkNotNullParameter(entity, "entity");
      return this.is21OrNewer() ? entity instanceof Item : entity.getType() == EntityType.DROPPED_ITEM;
   }

   @NotNull
   public final Inventory getTopInventory(@NotNull Object view) {
      Intrinsics.checkNotNullParameter(view, "view");

      try {
         Method method = view.getClass().getMethod("getTopInventory");
         method.setAccessible(true);
         Object var10000 = method.invoke(view);
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.inventory.Inventory");
         Inventory var5 = (Inventory)var10000;
         return var5;
      } catch (Exception e) {
         throw new RuntimeException("Error: InventoryView.", (Throwable)e);
      }
   }
}
