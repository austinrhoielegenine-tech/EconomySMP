package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.packetAdapter;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import com.zuq3r.core.net.kyori.adventure.text.format.NamedTextColor;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import com.zuq3r.core.net.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ImmutableTeamProperties<T> {
   default @NotNull Collection<String> syncedEntries() {
      return ImmutableList.of();
   }

   @NotNull T displayName();

   @NotNull T prefix();

   @NotNull T suffix();

   default boolean friendlyFire() {
      return false;
   }

   default boolean canSeeFriendlyInvisibles() {
      return false;
   }

   default @NotNull NameTagVisibility nameTagVisibility() {
      return NameTagVisibility.ALWAYS;
   }

   default @NotNull CollisionRule collisionRule() {
      return CollisionRule.ALWAYS;
   }

   default @Nullable NamedTextColor playerColor() {
      return null;
   }

   default int packOptions() {
      int var1 = 0;
      if (this.friendlyFire()) {
         var1 |= 1;
      }

      if (this.canSeeFriendlyInvisibles()) {
         var1 |= 2;
      }

      return var1;
   }
}
