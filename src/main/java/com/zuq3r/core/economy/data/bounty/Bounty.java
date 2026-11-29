package com.zuq3r.core.economy.data.bounty;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\u0005R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001c"},
   d2 = {"Lcom/zuq3r/core/economy/data/bounty/Bounty;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "uuid", "getUuid", "setUuid", "username", "getUsername", "setUsername", "price", "", "getPrice", "()D", "setPrice", "(D)V", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Economy"}
)
public final class Bounty {
   @NotNull
   private final String id;
   @NotNull
   private String uuid;
   @NotNull
   private String username;
   private double price;

   public Bounty(@NotNull String id) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      this.id = id;
      this.uuid = "";
      this.username = "";
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getUuid() {
      return this.uuid;
   }

   public final void setUuid(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.uuid = setValue;
   }

   @NotNull
   public final String getUsername() {
      return this.username;
   }

   public final void setUsername(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.username = setValue;
   }

   public final double getPrice() {
      return this.price;
   }

   public final void setPrice(double setValue) {
      this.price = setValue;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final Bounty copy(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      return new Bounty(id);
   }

   // $FF: synthetic method
   public static Bounty copy$default(Bounty var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.id;
      }

      return var0.copy(var1);
   }

   @NotNull
   public String toString() {
      return "Bounty(id=" + this.id + ")";
   }

   public int hashCode() {
      return this.id.hashCode();
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bounty)) {
         return false;
      } else {
         Bounty var2 = (Bounty)other;
         return Intrinsics.areEqual(this.id, var2.id);
      }
   }
}
