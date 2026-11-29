package com.zuq3r.core.economy.data.warp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.utils.LocationUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"},
   d2 = {"Lcom/zuq3r/core/economy/data/warp/Warp;", "", "name", "", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getLocation", "cleanLocation", "Lorg/bukkit/Location;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Economy"}
)
public final class Warp {
   @NotNull
   private final String name;
   @NotNull
   private final String location;

   public Warp(@NotNull String name, @NotNull String location) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(location, "location");
      super();
      this.name = name;
      this.location = location;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getLocation() {
      return this.location;
   }

   @Nullable
   public final Location cleanLocation() {
      return LocationUtils.INSTANCE.getLocation(this.location);
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final String component2() {
      return this.location;
   }

   @NotNull
   public final Warp copy(@NotNull String name, @NotNull String location) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(location, "location");
      return new Warp(name, location);
   }

   // $FF: synthetic method
   public static Warp copy$default(Warp var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.location;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   public String toString() {
      return "Warp(name=" + this.name + ", location=" + this.location + ")";
   }

   public int hashCode() {
      int result = this.name.hashCode();
      result = result * 31 + this.location.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Warp)) {
         return false;
      } else {
         Warp var2 = (Warp)other;
         if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.location, var2.location);
         }
      }
   }
}
