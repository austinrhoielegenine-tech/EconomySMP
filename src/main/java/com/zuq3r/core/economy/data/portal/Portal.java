package com.zuq3r.core.economy.data.portal;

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
import com.zuq3r.core.economy.managers.PortalManager;
import com.zuq3r.core.economy.utils.LocationUtils;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006#"},
   d2 = {"Lcom/zuq3r/core/economy/data/portal/Portal;", "", "name", "", "pos1", "pos2", "destination", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getPos1", "setPos1", "getPos2", "setPos2", "getDestination", "setDestination", "save", "", "isInside", "", "location", "Lorg/bukkit/Location;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Economy"}
)
public final class Portal {
   @NotNull
   private String name;
   @NotNull
   private String pos1;
   @NotNull
   private String pos2;
   @NotNull
   private String destination;

   public Portal(@NotNull String name, @NotNull String pos1, @NotNull String pos2, @NotNull String destination) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(pos1, "pos1");
      Intrinsics.checkNotNullParameter(pos2, "pos2");
      Intrinsics.checkNotNullParameter(destination, "destination");
      super();
      this.name = name;
      this.pos1 = pos1;
      this.pos2 = pos2;
      this.destination = destination;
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

   @NotNull
   public final String getDestination() {
      return this.destination;
   }

   public final void setDestination(@NotNull String setValue) {
      Intrinsics.checkNotNullParameter(setValue, "setValue");
      this.destination = setValue;
   }

   public final void save() {
      BuildersKt.launch$default(EconomyPlugin.Companion.getINSTANCE().getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  PortalManager var10000 = EconomyPlugin.Companion.getINSTANCE().getManagerHandler().getPortalManager();
                  Portal var10001 = Portal.this;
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
   public final String component4() {
      return this.destination;
   }

   @NotNull
   public final Portal copy(@NotNull String name, @NotNull String pos1, @NotNull String pos2, @NotNull String destination) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(pos1, "pos1");
      Intrinsics.checkNotNullParameter(pos2, "pos2");
      Intrinsics.checkNotNullParameter(destination, "destination");
      return new Portal(name, pos1, pos2, destination);
   }

   // $FF: synthetic method
   public static Portal copy$default(Portal var0, String var1, String var2, String var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.pos1;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.pos2;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.destination;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   public String toString() {
      return "Portal(name=" + this.name + ", pos1=" + this.pos1 + ", pos2=" + this.pos2 + ", destination=" + this.destination + ")";
   }

   public int hashCode() {
      int result = this.name.hashCode();
      result = result * 31 + this.pos1.hashCode();
      result = result * 31 + this.pos2.hashCode();
      result = result * 31 + this.destination.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Portal)) {
         return false;
      } else {
         Portal var2 = (Portal)other;
         if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pos1, var2.pos1)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pos2, var2.pos2)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.destination, var2.destination);
         }
      }
   }
}
