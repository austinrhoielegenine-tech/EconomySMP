package com.zuq3r.core.net.kyori.adventure.text;

import java.util.regex.Matcher;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.examination.Examinable;
import com.zuq3r.core.net.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface BlockNBTComponent extends NBTComponent<BlockNBTComponent, Builder>, ScopedComponent<BlockNBTComponent> {
   @NotNull Pos pos();

   @Contract(
      pure = true
   )
   @NotNull BlockNBTComponent pos(final @NotNull Pos pos);

   @Contract(
      pure = true
   )
   default @NotNull BlockNBTComponent localPos(final double left, final double up, final double forwards) {
      return this.pos(BlockNBTComponent.LocalPos.localPos(left, up, forwards));
   }

   @Contract(
      pure = true
   )
   default @NotNull BlockNBTComponent worldPos(final WorldPos.@NotNull Coordinate x, final WorldPos.@NotNull Coordinate y, final WorldPos.@NotNull Coordinate z) {
      return this.pos(BlockNBTComponent.WorldPos.worldPos(x, y, z));
   }

   @Contract(
      pure = true
   )
   default @NotNull BlockNBTComponent absoluteWorldPos(final int x, final int y, final int z) {
      return this.worldPos(BlockNBTComponent.WorldPos.Coordinate.absolute(x), BlockNBTComponent.WorldPos.Coordinate.absolute(y), BlockNBTComponent.WorldPos.Coordinate.absolute(z));
   }

   @Contract(
      pure = true
   )
   default @NotNull BlockNBTComponent relativeWorldPos(final int x, final int y, final int z) {
      return this.worldPos(BlockNBTComponent.WorldPos.Coordinate.relative(x), BlockNBTComponent.WorldPos.Coordinate.relative(y), BlockNBTComponent.WorldPos.Coordinate.relative(z));
   }

   default @NotNull Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(Stream.of(ExaminableProperty.of("pos", (Object)this.pos())), NBTComponent.super.examinableProperties());
   }

   public interface Builder extends NBTComponentBuilder<BlockNBTComponent, Builder> {
      @Contract("_ -> this")
      @NotNull Builder pos(final @NotNull Pos pos);

      @Contract("_, _, _ -> this")
      default @NotNull Builder localPos(final double left, final double up, final double forwards) {
         return this.pos(BlockNBTComponent.LocalPos.localPos(left, up, forwards));
      }

      @Contract("_, _, _ -> this")
      default @NotNull Builder worldPos(final WorldPos.@NotNull Coordinate x, final WorldPos.@NotNull Coordinate y, final WorldPos.@NotNull Coordinate z) {
         return this.pos(BlockNBTComponent.WorldPos.worldPos(x, y, z));
      }

      @Contract("_, _, _ -> this")
      default @NotNull Builder absoluteWorldPos(final int x, final int y, final int z) {
         return this.worldPos(BlockNBTComponent.WorldPos.Coordinate.absolute(x), BlockNBTComponent.WorldPos.Coordinate.absolute(y), BlockNBTComponent.WorldPos.Coordinate.absolute(z));
      }

      @Contract("_, _, _ -> this")
      default @NotNull Builder relativeWorldPos(final int x, final int y, final int z) {
         return this.worldPos(BlockNBTComponent.WorldPos.Coordinate.relative(x), BlockNBTComponent.WorldPos.Coordinate.relative(y), BlockNBTComponent.WorldPos.Coordinate.relative(z));
      }
   }

   public interface Pos extends Examinable {
      static @NotNull Pos fromString(final @NotNull String input) throws IllegalArgumentException {
         Matcher var1 = BlockNBTComponentImpl.Tokens.LOCAL_PATTERN.matcher(input);
         if (var1.matches()) {
            return BlockNBTComponent.LocalPos.localPos(Double.parseDouble(var1.group(1)), Double.parseDouble(var1.group(3)), Double.parseDouble(var1.group(5)));
         } else {
            Matcher var2 = BlockNBTComponentImpl.Tokens.WORLD_PATTERN.matcher(input);
            if (var2.matches()) {
               return BlockNBTComponent.WorldPos.worldPos(BlockNBTComponentImpl.Tokens.deserializeCoordinate(var2.group(1), var2.group(2)), BlockNBTComponentImpl.Tokens.deserializeCoordinate(var2.group(3), var2.group(4)), BlockNBTComponentImpl.Tokens.deserializeCoordinate(var2.group(5), var2.group(6)));
            } else {
               throw new IllegalArgumentException("Cannot convert position specification '" + input + "' into a position");
            }
         }
      }

      @NotNull String asString();
   }

   public interface LocalPos extends Pos {
      static @NotNull LocalPos localPos(final double left, final double up, final double forwards) {
         return new BlockNBTComponentImpl.LocalPosImpl(left, up, forwards);
      }

      /** @deprecated */
      @Deprecated
      @ScheduledForRemoval(
         inVersion = "5.0.0"
      )
      static @NotNull LocalPos of(final double left, final double up, final double forwards) {
         return new BlockNBTComponentImpl.LocalPosImpl(left, up, forwards);
      }

      double left();

      double up();

      double forwards();
   }

   public interface WorldPos extends Pos {
      static @NotNull WorldPos worldPos(final @NotNull Coordinate x, final @NotNull Coordinate y, final @NotNull Coordinate z) {
         return new BlockNBTComponentImpl.WorldPosImpl(x, y, z);
      }

      /** @deprecated */
      @Deprecated
      @ScheduledForRemoval(
         inVersion = "5.0.0"
      )
      static @NotNull WorldPos of(final @NotNull Coordinate x, final @NotNull Coordinate y, final @NotNull Coordinate z) {
         return new BlockNBTComponentImpl.WorldPosImpl(x, y, z);
      }

      @NotNull Coordinate x();

      @NotNull Coordinate y();

      @NotNull Coordinate z();

      public interface Coordinate extends Examinable {
         static @NotNull Coordinate absolute(final int value) {
            return coordinate(value, BlockNBTComponent.WorldPos.Coordinate.Type.ABSOLUTE);
         }

         static @NotNull Coordinate relative(final int value) {
            return coordinate(value, BlockNBTComponent.WorldPos.Coordinate.Type.RELATIVE);
         }

         static @NotNull Coordinate coordinate(final int value, final @NotNull Type type) {
            return new BlockNBTComponentImpl.WorldPosImpl.CoordinateImpl(value, type);
         }

         /** @deprecated */
         @Deprecated
         @ScheduledForRemoval(
            inVersion = "5.0.0"
         )
         static @NotNull Coordinate of(final int value, final @NotNull Type type) {
            return new BlockNBTComponentImpl.WorldPosImpl.CoordinateImpl(value, type);
         }

         int value();

         @NotNull Type type();

         public static enum Type {
            ABSOLUTE,
            RELATIVE;

            // $FF: synthetic method
            private static Type[] $values() {
               return new Type[]{ABSOLUTE, RELATIVE};
            }
         }
      }
   }
}
