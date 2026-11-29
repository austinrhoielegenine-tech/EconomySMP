package com.zuq3r.core.economy.utils.cuboid;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010(\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u00018B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\fBA\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\b\u0010\u0016BA\b\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\b\u0010\u0019B\u001d\b\u0016\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\b\u0010\u001dJ\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u001bJ\u0006\u0010\u001f\u001a\u00020\u0006J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!J\u0006\u0010#\u001a\u00020\u000eJ\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010%\u001a\u00020\u0010J\u0006\u0010&\u001a\u00020\u0010J\u0006\u0010'\u001a\u00020\u0010J\u0006\u0010(\u001a\u00020\u0010J\u0006\u0010)\u001a\u00020\u0010J\u0016\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0010J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0002J\u000e\u0010.\u001a\u00020/2\u0006\u00101\u001a\u00020\u0006J\u000e\u00102\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\u0000J\u000e\u0010.\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\u0000J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000204J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000206H\u0096\u0002J\b\u00107\u001a\u00020\u0000H\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"},
   d2 = {"Lcom/zuq3r/core/economy/utils/cuboid/CuboidUtils;", "", "Lorg/bukkit/block/Block;", "", "Ljava/io/Serializable;", "l1", "Lorg/bukkit/Location;", "l2", "<init>", "(Lorg/bukkit/Location;Lorg/bukkit/Location;)V", "(Lorg/bukkit/Location;)V", "other", "(Lcom/zuq3r/core/economy/utils/cuboid/CuboidUtils;)V", "world", "Lorg/bukkit/World;", "x1", "", "y1", "z1", "x2", "y2", "z2", "(Lorg/bukkit/World;IIIIII)V", "worldName", "", "(Ljava/lang/String;IIIIII)V", "map", "", "", "(Ljava/util/Map;)V", "serialize", "getCenter", "getPlayers", "", "Lorg/bukkit/entity/Player;", "getWorld", "getLowerX", "getLowerY", "getLowerZ", "getUpperX", "getUpperY", "getUpperZ", "expand", "dir", "Lcom/zuq3r/core/economy/utils/cuboid/CuboidUtils$CuboidDirection;", "amount", "contains", "", "block", "loc", "intersects", "getBlocks", "", "iterator", "", "clone", "CuboidDirection", "Economy"}
)
@SourceDebugExtension({"SMAP\nCuboidUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CuboidUtils.kt\ncom/zuq3r/core/economy/utils/cuboid/CuboidUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,286:1\n1#2:287\n774#3:288\n865#3,2:289\n1374#3:291\n1460#3,2:292\n1374#3:294\n1460#3,2:295\n1563#3:297\n1634#3,3:298\n1462#3,3:301\n1462#3,3:304\n*S KotlinDebug\n*F\n+ 1 CuboidUtils.kt\ncom/zuq3r/core/economy/utils/cuboid/CuboidUtils\n*L\n138#1:288\n138#1:289,2\n266#1:291\n266#1:292,2\n267#1:294\n267#1:295,2\n268#1:297\n268#1:298,3\n267#1:301,3\n266#1:304,3\n*E\n"})
public final class CuboidUtils implements Iterable<Block>, Cloneable, Serializable, KMappedMarker {
   @NotNull
   private final String worldName;
   private final int x1;
   private final int y1;
   private final int z1;
   private final int x2;
   private final int y2;
   private final int z2;

   public CuboidUtils(@NotNull Location l1, @NotNull Location l2) {
      super();
      Intrinsics.checkNotNullParameter(l1, "l1");
      Intrinsics.checkNotNullParameter(l2, "l2");
      if (!Intrinsics.areEqual(l1.getWorld(), l2.getWorld())) {
         int var3 = 0;
         String var4 = "Locations must be on the same world";
         throw new IllegalArgumentException(var4.toString());
      } else {
         World var10001 = l1.getWorld();
         if (var10001 != null) {
            String var5 = var10001.getName();
            if (var5 != null) {
               this.worldName = var5;
               this.x1 = Math.min(l1.getBlockX(), l2.getBlockX());
               this.y1 = Math.min(l1.getBlockY(), l2.getBlockY());
               this.z1 = Math.min(l1.getBlockZ(), l2.getBlockZ());
               this.x2 = Math.max(l1.getBlockX(), l2.getBlockX());
               this.y2 = Math.max(l1.getBlockY(), l2.getBlockY());
               this.z2 = Math.max(l1.getBlockZ(), l2.getBlockZ());
               return;
            }
         }

         throw new IllegalArgumentException("Location world cannot be null");
      }
   }

   public CuboidUtils(@NotNull Location l1) {
      this(l1, l1);
      Intrinsics.checkNotNullParameter(l1, "l1");
   }

   public CuboidUtils(@NotNull CuboidUtils other) {
      this(other.worldName, other.x1, other.y1, other.z1, other.x2, other.y2, other.z2);
      Intrinsics.checkNotNullParameter(other, "other");
   }

   public CuboidUtils(@NotNull World world, int x1, int y1, int z1, int x2, int y2, int z2) {
      super();
      Intrinsics.checkNotNullParameter(world, "world");
      String var10001 = world.getName();
      Intrinsics.checkNotNullExpressionValue(var10001, "getName(...)");
      this.worldName = var10001;
      this.x1 = Math.min(x1, x2);
      this.y1 = Math.min(y1, y2);
      this.z1 = Math.min(z1, z2);
      this.x2 = Math.max(x1, x2);
      this.y2 = Math.max(y1, y2);
      this.z2 = Math.max(z1, z2);
   }

   private CuboidUtils(String worldName, int x1, int y1, int z1, int x2, int y2, int z2) {
      this.worldName = worldName;
      this.x1 = Math.min(x1, x2);
      this.y1 = Math.min(y1, y2);
      this.z1 = Math.min(z1, z2);
      this.x2 = Math.max(x1, x2);
      this.y2 = Math.max(y1, y2);
      this.z2 = Math.max(z1, z2);
   }

   public CuboidUtils(@NotNull Map<String, ? extends Object> map) {
      super();
      Intrinsics.checkNotNullParameter(map, "map");
      Object var10001 = map.get("worldName");
      Intrinsics.checkNotNull(var10001, "null cannot be cast to non-null type kotlin.String");
      this.worldName = (String)var10001;
      var10001 = map.get("x1");
      Intrinsics.checkNotNull(var10001, "null cannot be cast to non-null type kotlin.Int");
      this.x1 = (Integer)var10001;
      var10001 = map.get("x2");
      Intrinsics.checkNotNull(var10001, "null cannot be cast to non-null type kotlin.Int");
      this.x2 = (Integer)var10001;
      var10001 = map.get("y1");
      Intrinsics.checkNotNull(var10001, "null cannot be cast to non-null type kotlin.Int");
      this.y1 = (Integer)var10001;
      var10001 = map.get("y2");
      Intrinsics.checkNotNull(var10001, "null cannot be cast to non-null type kotlin.Int");
      this.y2 = (Integer)var10001;
      var10001 = map.get("z1");
      Intrinsics.checkNotNull(var10001, "null cannot be cast to non-null type kotlin.Int");
      this.z1 = (Integer)var10001;
      var10001 = map.get("z2");
      Intrinsics.checkNotNull(var10001, "null cannot be cast to non-null type kotlin.Int");
      this.z2 = (Integer)var10001;
   }

   @NotNull
   public final Map<String, Object> serialize() {
      Pair[] var1 = new Pair[]{TuplesKt.to("worldName", this.worldName), TuplesKt.to("x1", this.x1), TuplesKt.to("y1", this.y1), TuplesKt.to("z1", this.z1), TuplesKt.to("x2", this.x2), TuplesKt.to("y2", this.y2), TuplesKt.to("z2", this.z2)};
      return MapsKt.mapOf(var1);
   }

   @NotNull
   public final Location getCenter() {
      int x1 = this.getUpperX() + 1;
      int y1 = this.getUpperY() + 1;
      int z1 = this.getUpperZ() + 1;
      return new Location(this.getWorld(), (double)this.getLowerX() + (double)(x1 - this.getLowerX()) / (double)2.0F, (double)this.getLowerY() + (double)(y1 - this.getLowerY()) / (double)2.0F, (double)this.getLowerZ() + (double)(z1 - this.getLowerZ()) / (double)2.0F);
   }

   @NotNull
   public final Set<Player> getPlayers() {
      Collection var10000 = Bukkit.getOnlinePlayers();
      Intrinsics.checkNotNullExpressionValue(var10000, "getOnlinePlayers(...)");
      Iterable $this$filter$iv = (Iterable)var10000;
      int $i$f$filter = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList());
      int $i$f$filterTo = 0;

      for(Object element$iv$iv : $this$filter$iv) {
         Player it = (Player)element$iv$iv;
         int var9 = 0;
         Location var10001 = it.getLocation();
         Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
         if (this.contains(var10001)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
   }

   @NotNull
   public final World getWorld() {
      return Bukkit.getWorld(this.worldName);
   }

   public final int getLowerX() {
      return this.x1;
   }

   public final int getLowerY() {
      return this.y1;
   }

   public final int getLowerZ() {
      return this.z1;
   }

   public final int getUpperX() {
      return this.x2;
   }

   public final int getUpperY() {
      return this.y2;
   }

   public final int getUpperZ() {
      return this.z2;
   }

   @NotNull
   public final CuboidUtils expand(@NotNull CuboidDirection dir, int amount) {
      Intrinsics.checkNotNullParameter(dir, "dir");
      CuboidUtils var10000;
      switch (CuboidUtils.WhenMappings.$EnumSwitchMapping$0[dir.ordinal()]) {
         case 1 -> var10000 = new CuboidUtils(this.worldName, this.x1 - amount, this.y1, this.z1, this.x2, this.y2, this.z2);
         case 2 -> var10000 = new CuboidUtils(this.worldName, this.x1, this.y1, this.z1, this.x2 + amount, this.y2, this.z2);
         case 3 -> var10000 = new CuboidUtils(this.worldName, this.x1, this.y1, this.z1 - amount, this.x2, this.y2, this.z2);
         case 4 -> var10000 = new CuboidUtils(this.worldName, this.x1, this.y1, this.z1, this.x2, this.y2, this.z2 + amount);
         case 5 -> var10000 = new CuboidUtils(this.worldName, this.x1, this.y1 - amount, this.z1, this.x2, this.y2, this.z2);
         case 6 -> var10000 = new CuboidUtils(this.worldName, this.x1, this.y1, this.z1, this.x2, this.y2 + amount, this.z2);
         default -> throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public final boolean contains(@NotNull Block block) {
      Intrinsics.checkNotNullParameter(block, "block");
      Location var10001 = block.getLocation();
      Intrinsics.checkNotNullExpressionValue(var10001, "getLocation(...)");
      return this.contains(var10001);
   }

   public final boolean contains(@NotNull Location loc) {
      Intrinsics.checkNotNullParameter(loc, "loc");
      World var10000 = loc.getWorld();
      if (!Intrinsics.areEqual(var10000 != null ? var10000.getName() : null, this.worldName)) {
         return false;
      } else {
         int var2 = this.x1;
         int var3 = this.x2;
         int var4 = loc.getBlockX();
         boolean var11;
         if (var2 <= var4 ? var4 <= var3 : false) {
            var2 = this.y1;
            var3 = this.y2;
            var4 = loc.getBlockY();
            if (var2 <= var4 ? var4 <= var3 : false) {
               var2 = this.z1;
               var3 = this.z2;
               var4 = loc.getBlockZ();
               if (var2 <= var4 ? var4 <= var3 : false) {
                  var11 = true;
                  return var11;
               }
            }
         }

         var11 = false;
         return var11;
      }
   }

   public final boolean intersects(@NotNull CuboidUtils other) {
      Intrinsics.checkNotNullParameter(other, "other");
      return Intrinsics.areEqual(this.worldName, other.worldName) && this.x1 <= other.x2 && this.x2 >= other.x1 && this.y1 <= other.y2 && this.y2 >= other.y1 && this.z1 <= other.z2 && this.z2 >= other.z1;
   }

   public final boolean contains(@NotNull CuboidUtils other) {
      Intrinsics.checkNotNullParameter(other, "other");
      return Intrinsics.areEqual(this.worldName, other.worldName) && this.x1 <= other.x1 && this.x2 >= other.x2 && this.y1 <= other.y1 && this.y2 >= other.y2 && this.z1 <= other.z1 && this.z2 >= other.z2;
   }

   @NotNull
   public final List<Block> getBlocks() {
      Iterable $this$flatMap$iv = (Iterable)(new IntRange(this.y1, this.y2));
      int $i$f$flatMap = 0;
      Collection destination$iv$iv = (Collection)(new ArrayList());
      int $i$f$flatMapTo = 0;
      Iterator var6 = $this$flatMap$iv.iterator();

      while(var6.hasNext()) {
         int element$iv$iv = ((IntIterator)var6).nextInt();
         int y = element$iv$iv;
         int var9 = 0;
         Iterable $this$flatMap$iv_277 = (Iterable)(new IntRange(this.x1, this.x2));
         int $i$f$flatMap_278 = 0;
         Collection destination$iv$iv_279 = (Collection)(new ArrayList());
         int $i$f$flatMapTo_280 = 0;
         Iterator var15 = $this$flatMap$iv_277.iterator();

         while(var15.hasNext()) {
            int element$iv$iv_284 = ((IntIterator)var15).nextInt();
            int x = element$iv$iv_284;
            int var18 = 0;
            Iterable $this$map$iv = (Iterable)(new IntRange(this.z1, this.z2));
            int $i$f$map = 0;
            Collection destination$iv$iv_289 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10)));
            int $i$f$mapTo = 0;
            Iterator var24 = $this$map$iv.iterator();

            while(var24.hasNext()) {
               int item$iv$iv = ((IntIterator)var24).nextInt();
               int var28 = 0;
               destination$iv$iv_289.add(this.getWorld().getBlockAt(x, y, item$iv$iv));
            }

            Iterable list$iv$iv = (Iterable)((List)destination$iv$iv_289);
            CollectionsKt.addAll(destination$iv$iv_289, list$iv$iv);
         }

         Iterable list$iv$iv = (Iterable)((List)destination$iv$iv_279);
         CollectionsKt.addAll(destination$iv$iv_279, list$iv$iv);
      }

      return (List)destination$iv$iv;
   }

   @NotNull
   public Iterator<Block> iterator() {
      return this.getBlocks().iterator();
   }

   @NotNull
   public CuboidUtils clone() {
      return new CuboidUtils(this);
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"},
      d2 = {"Lcom/zuq3r/core/economy/utils/cuboid/CuboidUtils$CuboidDirection;", "", "<init>", "(Ljava/lang/String;I)V", "North", "South", "East", "West", "Up", "Down", "Economy"}
   )
   public static enum CuboidDirection {
      North,
      South,
      East,
      West,
      Up,
      Down;

      // $FF: synthetic field
      private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

      @NotNull
      public static EnumEntries<CuboidDirection> getEntries() {
         return $ENTRIES;
      }

      // $FF: synthetic method
      private static final CuboidDirection[] $values() {
         CuboidDirection[] var0 = new CuboidDirection[]{North, South, East, West, Up, Down};
         return var0;
      }
   }

   // $FF: synthetic class
   @Metadata(
      mv = {2, 2, 0},
      k = 3,
      xi = 48
   )
   public static final class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[CuboidUtils.CuboidDirection.values().length];

         try {
            var0[CuboidUtils.CuboidDirection.North.ordinal()] = 1;
         } catch (NoSuchFieldError var7) {
         }

         try {
            var0[CuboidUtils.CuboidDirection.South.ordinal()] = 2;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[CuboidUtils.CuboidDirection.East.ordinal()] = 3;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[CuboidUtils.CuboidDirection.West.ordinal()] = 4;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[CuboidUtils.CuboidDirection.Down.ordinal()] = 5;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[CuboidUtils.CuboidDirection.Up.ordinal()] = 6;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
