package com.zuq3r.core.economy.databases;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0001HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"},
   d2 = {"Lcom/zuq3r/core/economy/databases/LeaderboardEntry;", "", "uuid", "Ljava/util/UUID;", "username", "", "value", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/Object;)V", "getUuid", "()Ljava/util/UUID;", "getUsername", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Economy"}
)
public final class LeaderboardEntry {
   @NotNull
   private final UUID uuid;
   @NotNull
   private final String username;
   @NotNull
   private final Object value;

   public LeaderboardEntry(@NotNull UUID uuid, @NotNull String username, @NotNull Object value) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(username, "username");
      Intrinsics.checkNotNullParameter(value, "value");
      super();
      this.uuid = uuid;
      this.username = username;
      this.value = value;
   }

   @NotNull
   public final UUID getUuid() {
      return this.uuid;
   }

   @NotNull
   public final String getUsername() {
      return this.username;
   }

   @NotNull
   public final Object getValue() {
      return this.value;
   }

   @NotNull
   public final UUID component1() {
      return this.uuid;
   }

   @NotNull
   public final String component2() {
      return this.username;
   }

   @NotNull
   public final Object component3() {
      return this.value;
   }

   @NotNull
   public final LeaderboardEntry copy(@NotNull UUID uuid, @NotNull String username, @NotNull Object value) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      Intrinsics.checkNotNullParameter(username, "username");
      Intrinsics.checkNotNullParameter(value, "value");
      return new LeaderboardEntry(uuid, username, value);
   }

   // $FF: synthetic method
   public static LeaderboardEntry copy$default(LeaderboardEntry var0, UUID var1, String var2, Object var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.uuid;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.username;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.value;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   public String toString() {
      return "LeaderboardEntry(uuid=" + this.uuid + ", username=" + this.username + ", value=" + this.value + ")";
   }

   public int hashCode() {
      int result = this.uuid.hashCode();
      result = result * 31 + this.username.hashCode();
      result = result * 31 + this.value.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LeaderboardEntry)) {
         return false;
      } else {
         LeaderboardEntry var2 = (LeaderboardEntry)other;
         if (!Intrinsics.areEqual(this.uuid, var2.uuid)) {
            return false;
         } else if (!Intrinsics.areEqual(this.username, var2.username)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.value, var2.value);
         }
      }
   }
}
