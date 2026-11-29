package com.zuq3r.core.revxrsal.commands.bukkit.parameters;

import com.google.common.base.Preconditions;
import java.util.function.DoubleSupplier;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.zuq3r.core.revxrsal.commands.bukkit.exception.MissingLocationParameterException;
import com.zuq3r.core.revxrsal.commands.exception.CommandErrorException;
import com.zuq3r.core.revxrsal.commands.node.ExecutionContext;
import com.zuq3r.core.revxrsal.commands.parameter.ParameterType;
import com.zuq3r.core.revxrsal.commands.stream.MutableStringStream;
import com.zuq3r.core.revxrsal.commands.util.Lazy;

public final class LocationParameterType implements ParameterType<BukkitCommandActor, Location> {
   public Location parse(@NotNull MutableStringStream var1, @NotNull ExecutionContext<BukkitCommandActor> var2) {
      return var1.peek() == '^' ? this.parseLocal(var1, (BukkitCommandActor)var2.actor()) : this.parseWorld(var1, (BukkitCommandActor)var2.actor());
   }

   private void consumeSpace(@NotNull MutableStringStream var1, MissingLocationParameterException.@NotNull MissingAxis var2) {
      if (var1.hasFinished()) {
         throw new MissingLocationParameterException(var1.peekString(), var2);
      } else {
         if (var1.peek() == ' ') {
            var1.moveForward();
         }

      }
   }

   private Location parseWorld(@NotNull MutableStringStream var1, @NotNull BukkitCommandActor var2) {
      Supplier var3 = Lazy.of(() -> var2.requirePlayer().getLocation());
      double var4 = this.readWorldCoordinate(var1, () -> ((Location)var3.get()).getX());
      this.consumeSpace(var1, MissingLocationParameterException.MissingAxis.Y);
      double var6 = this.readWorldCoordinate(var1, () -> ((Location)var3.get()).getY());
      this.consumeSpace(var1, MissingLocationParameterException.MissingAxis.Z);
      double var8 = this.readWorldCoordinate(var1, () -> ((Location)var3.get()).getZ());
      World var10 = var2.isPlayer() ? ((Location)var3.get()).getWorld() : Bukkit.getWorld("world");
      return new Location(var10, var4, var6, var8);
   }

   private double readWorldCoordinate(@NotNull MutableStringStream var1, DoubleSupplier var2) {
      if (var1.peek() == '~') {
         double var3 = var2.getAsDouble();
         var1.moveForward();
         if (!var1.hasFinished() && !Character.isWhitespace(var1.peek())) {
            var3 += var1.readDouble();
         }

         return var3;
      } else {
         return var1.readDouble();
      }
   }

   private Location parseLocal(@NotNull MutableStringStream var1, @NotNull BukkitCommandActor var2) {
      Location var3 = var2.requirePlayer().getLocation();
      double var4 = this.readLocalCoordinate(var1);
      this.consumeSpace(var1, MissingLocationParameterException.MissingAxis.Y);
      double var6 = this.readLocalCoordinate(var1);
      this.consumeSpace(var1, MissingLocationParameterException.MissingAxis.Z);
      double var8 = this.readLocalCoordinate(var1);
      Vector var10 = this.getLocal(var3, new Vector(var4, var6, var8));
      return new Location(var3.getWorld(), var10.getX(), var10.getY(), var10.getZ());
   }

   private double readLocalCoordinate(@NotNull MutableStringStream var1) {
      if (var1.read() != '^') {
         throw new CommandErrorException("Expected '^'.", new Object[0]);
      } else {
         return !var1.hasFinished() && !Character.isWhitespace(var1.peek()) ? var1.readDouble() : (double)0.0F;
      }
   }

   private Vector getLocal(Location var1, Vector var2) {
      Vector var3 = new Vector(0, 0, 1);
      Vector var4 = this.rotateAroundY(var3.clone(), Math.toRadians((double)(-var1.getYaw() + 90.0F)));
      Vector var5 = this.rotateAroundNonUnitAxis(var1.getDirection().clone(), var4, Math.toRadians((double)-90.0F));
      Vector var6 = var4.clone().normalize().multiply(var2.getX());
      Vector var7 = var5.clone().normalize().multiply(var2.getY());
      Vector var8 = var1.getDirection().clone().multiply(var2.getZ());
      return (new Vector(var1.getX(), var1.getY(), var1.getZ())).add(var6).add(var7).add(var8);
   }

   private @NotNull Vector rotateAroundY(Vector var1, double var2) {
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      double var8 = var4 * var1.getX() + var6 * var1.getZ();
      double var10 = -var6 * var1.getX() + var4 * var1.getZ();
      return var1.setX(var8).setZ(var10);
   }

   private @NotNull Vector rotateAroundNonUnitAxis(@NotNull Vector var1, @NotNull Vector var2, double var3) throws IllegalArgumentException {
      Preconditions.checkArgument(var2 != null, "The provided axis vector was null");
      double var5 = var1.getX();
      double var7 = var1.getY();
      double var9 = var1.getZ();
      double var11 = var2.getX();
      double var13 = var2.getY();
      double var15 = var2.getZ();
      double var17 = Math.cos(var3);
      double var19 = Math.sin(var3);
      double var21 = var1.dot(var2);
      double var23 = var11 * var21 * ((double)1.0F - var17) + var5 * var17 + (-var15 * var7 + var13 * var9) * var19;
      double var25 = var13 * var21 * ((double)1.0F - var17) + var7 * var17 + (var15 * var5 - var11 * var9) * var19;
      double var27 = var15 * var21 * ((double)1.0F - var17) + var9 * var17 + (-var13 * var5 + var11 * var7) * var19;
      return var1.setX(var23).setY(var25).setZ(var27);
   }
}
