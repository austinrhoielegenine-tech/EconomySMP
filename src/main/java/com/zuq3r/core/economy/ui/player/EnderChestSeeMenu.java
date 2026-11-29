package com.zuq3r.core.economy.ui.player;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.VersionUtils;
import com.zuq3r.core.economy.utils.menu.Button;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u001d\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0016J%\u0010\u0017\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00032\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0002¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/zuq3r/core/economy/ui/player/EnderChestSeeMenu;", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "target", "Lorg/bukkit/entity/Player;", "<init>", "(Lorg/bukkit/entity/Player;)V", "extraKey", "Lorg/bukkit/NamespacedKey;", "getTitle", "", "player", "getSize", "", "getButtons", "", "Lcom/zuq3r/core/economy/utils/menu/Button;", "onOpen", "", "onClose", "loadExtraContents", "", "Lorg/bukkit/inventory/ItemStack;", "(Lorg/bukkit/entity/Player;)[Lorg/bukkit/inventory/ItemStack;", "saveExtraContents", "contents", "(Lorg/bukkit/entity/Player;[Lorg/bukkit/inventory/ItemStack;)V", "Economy"}
)
@SourceDebugExtension({"SMAP\nEnderChestSeeMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnderChestSeeMenu.kt\ncom/zuq3r/core/economy/ui/player/EnderChestSeeMenu\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,107:1\n12767#2,2:108\n*S KotlinDebug\n*F\n+ 1 EnderChestSeeMenu.kt\ncom/zuq3r/core/economy/ui/player/EnderChestSeeMenu\n*L\n90#1:108,2\n*E\n"})
public final class EnderChestSeeMenu extends Menu {
   @NotNull
   private final Player target;
   @NotNull
   private final NamespacedKey extraKey;

   public EnderChestSeeMenu(@NotNull Player target) {
      super();
      Intrinsics.checkNotNullParameter(target, "target");
      this.target = target;
      this.extraKey = new NamespacedKey((Plugin)this.getPlugin().getCUY(), "extended_ender_chest");
      this.setCanInteract(true);
   }

   @NotNull
   public String getTitle(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return "&8Ender Chest - " + this.target.getName();
   }

   public int getSize() {
      boolean sixRow = this.getPlugin().getMainConfig().getConfig().getBoolean("ENDER-CHEST.SIX-ROW", false);
      return sixRow ? 54 : 27;
   }

   @NotNull
   public Map<Integer, Button> getButtons(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      return MapsKt.emptyMap();
   }

   public void onOpen(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      VersionUtils var10000 = VersionUtils.INSTANCE;
      InventoryView var10001 = player.getOpenInventory();
      Intrinsics.checkNotNullExpressionValue(var10001, "getOpenInventory(...)");
      Inventory inventory = var10000.getTopInventory(var10001);
      boolean sixRow = this.getPlugin().getMainConfig().getConfig().getBoolean("ENDER-CHEST.SIX-ROW", false);
      ItemStack[] baseContents = this.target.getEnderChest().getContents();
      int i = 0;

      for(int var6 = baseContents.length; i < var6; ++i) {
         if (i < inventory.getSize()) {
            inventory.setItem(i, baseContents[i]);
         }
      }

      if (sixRow && inventory.getSize() == 54) {
         ItemStack[] extraContents = this.loadExtraContents(this.target);
         int i_87 = 0;

         for(int var7 = extraContents.length; i_87 < var7; ++i_87) {
            if (i_87 + 27 < inventory.getSize()) {
               inventory.setItem(i_87 + 27, extraContents[i_87]);
            }
         }
      }

   }

   public void onClose(@NotNull Player player) {
      Intrinsics.checkNotNullParameter(player, "player");
      VersionUtils var10000 = VersionUtils.INSTANCE;
      InventoryView var10001 = player.getOpenInventory();
      Intrinsics.checkNotNullExpressionValue(var10001, "getOpenInventory(...)");
      Inventory inventory = var10000.getTopInventory(var10001);
      boolean sixRow = this.getPlugin().getMainConfig().getConfig().getBoolean("ENDER-CHEST.SIX-ROW", false);

      for(int i = 0; i < 27; ++i) {
         this.target.getEnderChest().setItem(i, inventory.getItem(i));
      }

      if (sixRow && inventory.getSize() == 54) {
         ItemStack[] extraContents = new ItemStack[27];

         for(int i = 0; i < 27; ++i) {
            extraContents[i] = inventory.getItem(i + 27);
         }

         this.saveExtraContents(this.target, extraContents);
      }

   }

   private final ItemStack[] loadExtraContents(Player player) {
      byte[] var10000 = (byte[])player.getPersistentDataContainer().get(this.extraKey, PersistentDataType.BYTE_ARRAY);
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
         player.getPersistentDataContainer().remove(this.extraKey);
      } else {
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

         player.getPersistentDataContainer().set(this.extraKey, PersistentDataType.BYTE_ARRAY, (byte[])var30);
      }
   }
}
