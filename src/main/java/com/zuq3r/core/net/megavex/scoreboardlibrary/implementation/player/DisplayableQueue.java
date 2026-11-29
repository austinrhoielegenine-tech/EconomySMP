package com.zuq3r.core.net.megavex.scoreboardlibrary.implementation.player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DisplayableQueue<T extends PlayerDisplayable> {
   private final UUID playerUuid;
   private final List<T> queue = new ArrayList(1);

   public DisplayableQueue(@NotNull UUID var1) {
      this.playerUuid = var1;
   }

   public @Nullable T current() {
      synchronized(this) {
         return (T)(this.queue.isEmpty() ? null : (PlayerDisplayable)this.queue.get(0));
      }
   }

   public void add(@NotNull T var1) {
      synchronized(this) {
         if (this.queue.contains(var1)) {
            throw new IllegalStateException("displayable already registered");
         } else {
            this.queue.add(var1);
            if (this.current() == var1) {
               Player var3 = Bukkit.getPlayer(this.playerUuid);
               if (var3 != null) {
                  var1.display(var3);
               }
            }

         }
      }
   }

   public void remove(@NotNull T var1) {
      synchronized(this) {
         boolean var3 = var1 == this.current();
         if (!this.queue.remove(var1)) {
            throw new IllegalStateException("displayable not registered");
         } else if (var3) {
            PlayerDisplayable var4 = this.current();
            if (var4 != null) {
               Player var5 = Bukkit.getPlayer(this.playerUuid);
               if (var5 != null) {
                  var4.display(var5);
               }
            }

         }
      }
   }
}
