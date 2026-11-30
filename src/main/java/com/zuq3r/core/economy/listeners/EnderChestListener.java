package com.zuq3r.core.economy.listeners;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.security.CuyRuntimeGuard;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0014H\u0007J\u001d\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0002\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016H\u0002¢\u0006\u0002\u0010\u001dR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001f"},
   d2 = {"Lcom/zuq3r/core/economy/listeners/EnderChestListener;", "Lorg/bukkit/event/Listener;", "<init>", "()V", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "getPlugin", "()Lcom/zuq3r/core/economy/EconomyPlugin;", "plugin$delegate", "Lkotlin/Lazy;", "extraKey", "Lorg/bukkit/NamespacedKey;", "getExtraKey", "()Lorg/bukkit/NamespacedKey;", "extraKey$delegate", "onEnderChestOpen", "", "event", "Lorg/bukkit/event/inventory/InventoryOpenEvent;", "onEnderChestClose", "Lorg/bukkit/event/inventory/InventoryCloseEvent;", "loadExtraContents", "", "Lorg/bukkit/inventory/ItemStack;", "player", "Lorg/bukkit/entity/Player;", "(Lorg/bukkit/entity/Player;)[Lorg/bukkit/inventory/ItemStack;", "saveExtraContents", "contents", "(Lorg/bukkit/entity/Player;[Lorg/bukkit/inventory/ItemStack;)V", "EnderChestHolder", "Economy"}
)
@SourceDebugExtension({"SMAP\nEnderChestListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnderChestListener.kt\ncom/zuq3r/core/economy/listeners/EnderChestListener\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,137:1\n12767#2,2:138\n*S KotlinDebug\n*F\n+ 1 EnderChestListener.kt\ncom/zuq3r/core/economy/listeners/EnderChestListener\n*L\n102#1:138,2\n*E\n"})
public final class EnderChestListener implements Listener {
   @NotNull
   private final Lazy plugin$delegate = LazyKt.lazy(EnderChestListener::plugin_delegate$lambda$0);
   @NotNull
   private final Lazy extraKey$delegate = LazyKt.lazy(() -> EnderChestListener.extraKey_delegate$lambda$0(this));

   private final EconomyPlugin getPlugin() {
      Lazy var1 = this.plugin$delegate;
      return (EconomyPlugin)var1.getValue();
   }

   private final NamespacedKey getExtraKey() {
      Lazy var1 = this.extraKey$delegate;
      return (NamespacedKey)var1.getValue();
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onEnderChestOpen(@NotNull InventoryOpenEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (event.getInventory().getType() == InventoryType.ENDER_CHEST) {
         HumanEntity var4 = event.getPlayer();
         Player var10000 = var4 instanceof Player ? (Player)var4 : null;
         if ((var4 instanceof Player ? (Player)var4 : null) != null) {
            Player player = var10000;
            if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
               if (this.getPlugin().getMainConfig().getConfig().getBoolean("ENDER-CHEST.SIX-ROW", false)) {
                  event.setCancelled(true);
                  UUID var10002 = player.getUniqueId();
                  Intrinsics.checkNotNullExpressionValue(var10002, "getUniqueId(...)");
                  EnderChestHolder holder = new EnderChestHolder(var10002);
                  Inventory var12 = Bukkit.createInventory(holder, 54, "Ender Chest");
                  Intrinsics.checkNotNullExpressionValue(var12, "createInventory(...)");
                  Inventory inventory = var12;
                  holder.setInventory(inventory);
                  ItemStack[] baseContents = player.getEnderChest().getContents();
                  int i = 0;

                  for(int var7 = baseContents.length; i < var7; ++i) {
                     inventory.setItem(i, baseContents[i]);
                  }

                  ItemStack[] extraContents = this.loadExtraContents(player);
                  int i_91 = 0;

                  for(int var8 = extraContents.length; i_91 < var8; ++i_91) {
                     inventory.setItem(i_91 + 27, extraContents[i_91]);
                  }

                  player.openInventory(inventory);
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public final void onEnderChestClose(@NotNull InventoryCloseEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      InventoryHolder var4 = event.getInventory().getHolder();
      EnderChestHolder var10000 = var4 instanceof EnderChestHolder ? (EnderChestHolder)var4 : null;
      if ((var4 instanceof EnderChestHolder ? (EnderChestHolder)var4 : null) != null) {
         EnderChestHolder holder = var10000;
         HumanEntity var5 = event.getPlayer();
         Player var11 = var5 instanceof Player ? (Player)var5 : null;
         if ((var5 instanceof Player ? (Player)var5 : null) != null) {
            Player player = var11;
            if (CuyRuntimeGuard.INSTANCE.checkCuy(player)) {
               if (Intrinsics.areEqual(holder.getPlayerId(), player.getUniqueId())) {
                  Inventory var12 = event.getInventory();
                  Intrinsics.checkNotNullExpressionValue(var12, "getInventory(...)");
                  Inventory inventory = var12;

                  for(int i = 0; i < 27; ++i) {
                     player.getEnderChest().setItem(i, inventory.getItem(i));
                  }

                  ItemStack[] extraContents = new ItemStack[27];

                  for(int i = 0; i < 27; ++i) {
                     ItemStack item = inventory.getItem(i + 27);
                     extraContents[i] = item != null && item.getType() != Material.AIR ? item : null;
                  }

                  this.saveExtraContents(player, extraContents);
               }
            }
         }
      }
   }

   private final ItemStack[] loadExtraContents(Player player) {
      byte[] var10000 = (byte[])player.getPersistentDataContainer().get(this.getExtraKey(), PersistentDataType.BYTE_ARRAY);
      if (var10000 == null) {
         return new ItemStack[27];
      } else {
         byte[] data = var10000;

         ItemStack[] var3;
         try {
            Closeable var30 = (Closeable)(new ByteArrayInputStream(data));
            Throwable var4 = null;

            ItemStack[] var31;
            try {
               ByteArrayInputStream inputStream = (ByteArrayInputStream)var30;
               int var6 = 0;
               Closeable var7 = (Closeable)(new BukkitObjectInputStream((InputStream)inputStream));
               Throwable var8 = null;

               ItemStack[] var32;
               try {
                  BukkitObjectInputStream dataInput = (BukkitObjectInputStream)var7;
                  int var10 = 0;
                  int size = dataInput.readInt();
                  ItemStack[] contents = new ItemStack[size];

                  for(int i = 0; i < size; ++i) {
                     Object var14 = dataInput.readObject();
                     contents[i] = var14 instanceof ItemStack ? (ItemStack)var14 : null;
                  }

                  var32 = contents.length == 27 ? contents : new ItemStack[27];
               } catch (Throwable var25) {
                  var8 = var25;
                  throw var25;
               } finally {
                  CloseableKt.closeFinally(var7, var8);
               }

               var31 = var32;
            } catch (Throwable var27) {
               var4 = var27;
               throw var27;
            } finally {
               CloseableKt.closeFinally(var30, var4);
            }

            var3 = var31;
         } catch (Exception var29) {
            var3 = new ItemStack[27];
         }

         return var3;
      }
   }

   private final void saveExtraContents(Player player, ItemStack[] contents) {
      Object var30 = null;
      Object[] $this$all$iv = contents;
      int $i$f$all = 0;
      int var5 = 0;
      int var6 = contents.length;

      boolean var10000;
      while(true) {
         if (var5 >= var6) {
            var10000 = true;
            break;
         }

         Object element$iv = $this$all$iv[var5];
         int var9 = 0;
         if (element$iv != null && ((ItemStack)element$iv).getType() != Material.AIR) {
            var10000 = false;
            break;
         }

         ++var5;
      }

      if (var10000) {
         player.getPersistentDataContainer().remove(this.getExtraKey());
      } else {
         try {
            Closeable var27 = (Closeable)(new ByteArrayOutputStream());
            Throwable var28 = null;

            try {
               ByteArrayOutputStream outputStream = (ByteArrayOutputStream)var27;
               int var31 = 0;
               Closeable it = (Closeable)(new BukkitObjectOutputStream((OutputStream)outputStream));
               Throwable var32 = null;

               try {
                  BukkitObjectOutputStream dataOutput = (BukkitObjectOutputStream)it;
                  int var11 = 0;
                  dataOutput.writeInt(contents.length);
                  int var12 = 0;

                  for(int var13 = contents.length; var12 < var13; ++var12) {
                     ItemStack item = contents[var12];
                     dataOutput.writeObject(item);
                  }

                  Unit var33 = Unit.INSTANCE;
               } catch (Throwable var23) {
                  var32 = var23;
                  throw var23;
               } finally {
                  CloseableKt.closeFinally(it, var32);
               }

               var30 = outputStream.toByteArray();
            } catch (Throwable var25) {
               var28 = var25;
               throw var25;
            } finally {
               CloseableKt.closeFinally(var27, var28);
            }

            player.getPersistentDataContainer().set(this.getExtraKey(), PersistentDataType.BYTE_ARRAY, (byte[])var30);
         } catch (java.io.IOException ioEx) {
            throw new java.io.UncheckedIOException(ioEx);
         }
      }
   }

   private static final EconomyPlugin plugin_delegate$lambda$0() {
      return EconomyPlugin.Companion.getINSTANCE();
   }

   private static final NamespacedKey extraKey_delegate$lambda$0(EnderChestListener this$0) {
      return new NamespacedKey((Plugin)this$0.getPlugin().getCUY(), "extended_ender_chest");
   }

   @Metadata(
      mv = {2, 2, 0},
      k = 1,
      xi = 48,
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\b\u0010\f\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lcom/zuq3r/core/economy/listeners/EnderChestListener$EnderChestHolder;", "Lorg/bukkit/inventory/InventoryHolder;", "playerId", "Ljava/util/UUID;", "<init>", "(Ljava/util/UUID;)V", "getPlayerId", "()Ljava/util/UUID;", "inventory", "Lorg/bukkit/inventory/Inventory;", "setInventory", "", "getInventory", "Economy"}
   )
   private static final class EnderChestHolder implements InventoryHolder {
      @NotNull
      private final UUID playerId;
      @Nullable
      private Inventory inventory;

      public EnderChestHolder(@NotNull UUID playerId) {
         super();
         Intrinsics.checkNotNullParameter(playerId, "playerId");
         this.playerId = playerId;
      }

      @NotNull
      public final UUID getPlayerId() {
         return this.playerId;
      }

      public final void setInventory(@NotNull Inventory inventory) {
         Intrinsics.checkNotNullParameter(inventory, "inventory");
         this.inventory = inventory;
      }

      @NotNull
      public Inventory getInventory() {
         Inventory var10000 = this.inventory;
         if (var10000 == null) {
            var10000 = Bukkit.createInventory((InventoryHolder)null, 54);
            Intrinsics.checkNotNullExpressionValue(var10000, "createInventory(...)");
         }

         return var10000;
      }
   }
}
