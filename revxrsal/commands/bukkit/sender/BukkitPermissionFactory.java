package revxrsal.commands.bukkit.sender;

import org.bukkit.permissions.Permission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import revxrsal.commands.Lamp;
import revxrsal.commands.annotation.list.AnnotationList;
import revxrsal.commands.bukkit.actor.BukkitCommandActor;
import revxrsal.commands.command.CommandPermission;

public enum BukkitPermissionFactory implements CommandPermission.Factory<BukkitCommandActor> {
   INSTANCE;

   public @Nullable CommandPermission<BukkitCommandActor> create(@NotNull AnnotationList var1, @NotNull Lamp<BukkitCommandActor> var2) {
      revxrsal.commands.bukkit.annotation.CommandPermission var3 = (revxrsal.commands.bukkit.annotation.CommandPermission)var1.get(revxrsal.commands.bukkit.annotation.CommandPermission.class);
      return var3 == null ? null : new BukkitCommandPermission(new Permission(var3.value(), var3.defaultAccess()));
   }
}
