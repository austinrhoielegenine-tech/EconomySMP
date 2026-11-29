package com.zuq3r.core.revxrsal.commands.bukkit.sender;

import java.util.Objects;
import org.bukkit.permissions.Permission;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandPermission;

public final class BukkitCommandPermission implements CommandPermission<BukkitCommandActor> {
   private final @NotNull Permission permission;

   public BukkitCommandPermission(@NotNull Permission var1) {
      this.permission = var1;
   }

   public boolean isExecutableBy(@NotNull BukkitCommandActor var1) {
      return var1.sender().hasPermission(this.permission);
   }

   public @NotNull Permission permission() {
      return this.permission;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         BukkitCommandPermission var2 = (BukkitCommandPermission)var1;
         return Objects.equals(this.permission, var2.permission);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.permission});
   }

   public String toString() {
      return "BukkitCommandPermission[permission=" + this.permission.getName() + "]";
   }
}
