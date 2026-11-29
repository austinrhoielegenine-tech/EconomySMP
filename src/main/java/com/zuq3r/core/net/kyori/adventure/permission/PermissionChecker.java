package com.zuq3r.core.net.kyori.adventure.permission;

import java.util.Objects;
import java.util.function.Predicate;
import com.zuq3r.core.net.kyori.adventure.key.Key;
import com.zuq3r.core.net.kyori.adventure.pointer.Pointer;
import com.zuq3r.core.net.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;

public interface PermissionChecker extends Predicate<String> {
   Pointer<PermissionChecker> POINTER = Pointer.<PermissionChecker>pointer(PermissionChecker.class, Key.key("adventure", "permission"));

   static @NotNull PermissionChecker always(final @NotNull TriState state) {
      Objects.requireNonNull(state);
      if (state == TriState.TRUE) {
         return PermissionCheckers.TRUE;
      } else {
         return state == TriState.FALSE ? PermissionCheckers.FALSE : PermissionCheckers.NOT_SET;
      }
   }

   @NotNull TriState value(final @NotNull String permission);

   default boolean test(final @NotNull String permission) {
      return this.value(permission) == TriState.TRUE;
   }
}
