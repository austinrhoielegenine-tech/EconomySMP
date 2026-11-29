package com.zuq3r.core.economy.data.booster;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006!"},
   d2 = {"Lcom/zuq3r/core/economy/data/booster/Booster;", "", "uuid", "Ljava/util/UUID;", "<init>", "(Ljava/util/UUID;)V", "getUuid", "()Ljava/util/UUID;", "active", "", "getActive", "()Z", "setActive", "(Z)V", "end", "", "getEnd", "()J", "setEnd", "(J)V", "multiplier", "", "getMultiplier", "()I", "setMultiplier", "(I)V", "component1", "copy", "equals", "other", "hashCode", "toString", "", "Economy"}
)
public final class Booster {
   @NotNull
   private final UUID uuid;
   private boolean active;
   private long end;
   private int multiplier;

   public Booster(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      super();
      this.uuid = uuid;
      this.multiplier = 4;
   }

   @NotNull
   public final UUID getUuid() {
      return this.uuid;
   }

   public final boolean getActive() {
      return this.active;
   }

   public final void setActive(boolean setValue) {
      this.active = setValue;
   }

   public final long getEnd() {
      return this.end;
   }

   public final void setEnd(long setValue) {
      this.end = setValue;
   }

   public final int getMultiplier() {
      return this.multiplier;
   }

   public final void setMultiplier(int setValue) {
      this.multiplier = setValue;
   }

   @NotNull
   public final UUID component1() {
      return this.uuid;
   }

   @NotNull
   public final Booster copy(@NotNull UUID uuid) {
      Intrinsics.checkNotNullParameter(uuid, "uuid");
      return new Booster(uuid);
   }

   // $FF: synthetic method
   public static Booster copy$default(Booster var0, UUID var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.uuid;
      }

      return var0.copy(var1);
   }

   @NotNull
   public String toString() {
      return "Booster(uuid=" + this.uuid + ")";
   }

   public int hashCode() {
      return this.uuid.hashCode();
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Booster)) {
         return false;
      } else {
         Booster var2 = (Booster)other;
         return Intrinsics.areEqual(this.uuid, var2.uuid);
      }
   }
}
