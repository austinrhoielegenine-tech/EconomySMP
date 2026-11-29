package com.zuq3r.core.economy.data.cuboid;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.bukkit.Location;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.managers.CuboidManager;
import com.zuq3r.core.economy.utils.LocationUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001f"},
   d2 = {"Lcom/zuq3r/core/economy/data/cuboid/Cuboid;", "", "name", "", "pos1", "pos2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getPos1", "setPos1", "getPos2", "setPos2", "save", "", "isInside", "", "location", "Lorg/bukkit/Location;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Economy"}
)
public final class Cuboid {
   @NotNull
   private String name;
   @NotNull
   private String pos1;
   @NotNull
   private String pos2;

   public Cuboid(@NotNull String name, @NotNull String pos1, @NotNull String pos2) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(pos1, "pos1");
      Intrinsics.checkNotNullParameter(pos2, "pos2");
      super();
      this.name = name;
      this.pos1 = pos1;
      this.pos2 = pos2;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   public final void setName(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.name = setValue;
   }

   @NotNull
   public final String getPos1() {
      return this.pos1;
   }

   public final void setPos1(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.pos1 = setValue;
   }

   @NotNull
   public final String getPos2() {
      return this.pos2;
   }

   public final void setPos2(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.pos2 = setValue;
   }

   public final void save() {
      BuildersKt.launch$default(EconomyPlugin.Companion.getINSTANCE().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  CuboidManager var10000 = EconomyPlugin.Companion.getINSTANCE().getManagerHandler().getCuboidManager();
                  Cuboid var10001 = Cuboid.this;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.save(var10001, var10002) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, 3, (Object)null);
   }

   public final boolean isInside(@NotNull Location location) {
      Intrinsics.checkNotNullParameter(location, "location");
      Location var10000 = LocationUtils.INSTANCE.getLocation(this.pos1);
      if (var10000 == null) {
         return false;
      } else {
         Location location1 = var10000;
         var10000 = LocationUtils.INSTANCE.getLocation(this.pos2);
         if (var10000 == null) {
            return false;
         } else {
            Location location2 = var10000;
            double x1 = Math.min(location1.getX(), location2.getX());
            double x2 = Math.max(location1.getX(), location2.getX());
            double y1 = Math.min(location1.getY(), location2.getY());
            double y2 = Math.max(location1.getY(), location2.getY());
            double z1 = Math.min(location1.getZ(), location2.getZ());
            double z2 = Math.max(location1.getZ(), location2.getZ());
            double var16 = location.getX();
            boolean var23;
            if (x1 <= var16 ? var16 <= x2 : false) {
               var16 = location.getY();
               if (y1 <= var16 ? var16 <= y2 : false) {
                  var16 = location.getZ();
                  if (z1 <= var16 ? var16 <= z2 : false) {
                     World var21 = location.getWorld();
                     String var22 = var21 != null ? var21.getName() : null;
                     World var10001 = location1.getWorld();
                     if (Intrinsics.areEqual(var22, var10001 != null ? var10001.getName() : null)) {
                        var23 = true;
                        return var23;
                     }
                  }
               }
            }

            var23 = false;
            return var23;
         }
      }
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final String component2() {
      return this.pos1;
   }

   @NotNull
   public final String component3() {
      return this.pos2;
   }

   @NotNull
   public final Cuboid copy(@NotNull String name, @NotNull String pos1, @NotNull String pos2) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(pos1, "pos1");
      Intrinsics.checkNotNullParameter(pos2, "pos2");
      return new Cuboid(name, pos1, pos2);
   }

   // $FF: synthetic method
   public static Cuboid copy$default(Cuboid var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.pos1;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.pos2;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   public String toString() {
      return "Cuboid(name=" + this.name + ", pos1=" + this.pos1 + ", pos2=" + this.pos2 + ")";
   }

   public int hashCode() {
      int result = this.name.hashCode();
      result = result * 31 + this.pos1.hashCode();
      result = result * 31 + this.pos2.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Cuboid)) {
         return false;
      } else {
         Cuboid var2 = (Cuboid)other;
         if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pos1, var2.pos1)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.pos2, var2.pos2);
         }
      }
   }
}
