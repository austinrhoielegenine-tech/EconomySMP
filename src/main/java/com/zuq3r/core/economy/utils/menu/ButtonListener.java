package com.zuq3r.core.economy.utils.menu;

import com.cjcrafter.foliascheduler.TaskImplementation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.EconomyPlugin;
import com.zuq3r.core.economy.utils.VersionUtils;
import com.zuq3r.core.economy.utils.menu.pagination.PaginatedMenu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/zuq3r/core/economy/utils/menu/ButtonListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lcom/zuq3r/core/economy/EconomyPlugin;", "<init>", "(Lcom/zuq3r/core/economy/EconomyPlugin;)V", "onButtonPress", "", "event", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "onInventoryClose", "Lorg/bukkit/event/inventory/InventoryCloseEvent;", "Economy"}
)
@SourceDebugExtension({"SMAP\nButtonListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ButtonListener.kt\ncom/zuq3r/core/economy/utils/menu/ButtonListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class ButtonListener implements Listener {
   @NotNull
   private final EconomyPlugin plugin;

   public ButtonListener(@NotNull EconomyPlugin plugin) {
      Intrinsics.checkNotNullParameter(plugin, "plugin");
      super();
      this.plugin = plugin;
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public final void onButtonPress(@NotNull InventoryClickEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      HumanEntity var4 = event.getWhoClicked();
      Player var10000 = var4 instanceof Player ? (Player)var4 : null;
      if ((var4 instanceof Player ? (Player)var4 : null) != null) {
         Player player = var10000;
         Menu var14 = (Menu)Menu.Companion.getCurrentlyOpenedMenus().get(player.getUniqueId());
         if (var14 != null) {
            Menu openMenu = var14;
            VersionUtils var15 = VersionUtils.INSTANCE;
            InventoryView var10001 = event.getView();
            Intrinsics.checkNotNullExpressionValue(var10001, "getView(...)");
            Inventory topInventory = var15.getTopInventory(var10001);
            PlayerInventory var16 = player.getInventory();
            Intrinsics.checkNotNullExpressionValue(var16, "getInventory(...)");
            PlayerInventory bottomInventory = var16;
            if (!openMenu.getCanInteract()) {
               if (Intrinsics.areEqual(event.getClickedInventory(), topInventory)) {
                  event.setCancelled(true);
               }

               if ((event.getClick() == ClickType.SHIFT_LEFT || event.getClick() == ClickType.SHIFT_RIGHT) && Intrinsics.areEqual(event.getClickedInventory(), bottomInventory)) {
                  event.setCancelled(true);
               } else if (event.getClick() == ClickType.NUMBER_KEY) {
                  event.setCancelled(true);
               } else if (Intrinsics.areEqual(event.getClickedInventory(), topInventory)) {
                  Button var17 = (Button)openMenu.getButtons().get(event.getSlot());
                  if (var17 != null) {
                     Button button = var17;
                     int var7 = 0;
                     ClickType var10002 = event.getClick();
                     Intrinsics.checkNotNullExpressionValue(var10002, "getClick(...)");
                     boolean cancel = button.shouldCancel(player, var10002);
                     if (!cancel && (event.getClick() == ClickType.SHIFT_LEFT || event.getClick() == ClickType.SHIFT_RIGHT)) {
                        event.setCancelled(true);
                        ItemStack var18 = event.getCurrentItem();
                        if (var18 != null) {
                           ItemStack it = var18;
                           int var10 = 0;
                           PlayerInventory var19 = player.getInventory();
                           ItemStack[] var11 = new ItemStack[]{it};
                           var19.addItem(var11);
                        }
                     } else {
                        event.setCancelled(cancel);
                     }

                     label53: {
                        var10002 = event.getClick();
                        Intrinsics.checkNotNullExpressionValue(var10002, "getClick(...)");
                        button.clicked(player, var10002);
                        int var21 = event.getSlot();
                        ClickType var10003 = event.getClick();
                        Intrinsics.checkNotNullExpressionValue(var10003, "getClick(...)");
                        button.clicked(player, var21, var10003, event.getHotbarButton());
                        Menu newMenu = (Menu)Menu.Companion.getCurrentlyOpenedMenus().get(player.getUniqueId());
                        if (Intrinsics.areEqual(newMenu, openMenu)) {
                           ClickType var22 = event.getClick();
                           Intrinsics.checkNotNullExpressionValue(var22, "getClick(...)");
                           if (button.shouldUpdate(player, var22)) {
                              openMenu.setClosedByMenu(true);
                              newMenu.openMenu(player);
                              break label53;
                           }
                        }

                        ClickType var23 = event.getClick();
                        Intrinsics.checkNotNullExpressionValue(var23, "getClick(...)");
                        if (button.shouldUpdate(player, var23)) {
                           openMenu.setClosedByMenu(true);
                           openMenu.openMenu(player);
                        }
                     }

                     if (event.isCancelled()) {
                        this.plugin.getFoliaScheduler().entity((Entity)player).run(ButtonListener::onButtonPress$lambda$0$1);
                     }
                  }

               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGH
   )
   public final void onInventoryClose(@NotNull InventoryCloseEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      HumanEntity var10000 = event.getPlayer();
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.entity.Player");
      final Player player = (Player)var10000;
      Menu openMenu = (Menu)Menu.Companion.getCurrentlyOpenedMenus().get(player.getUniqueId());
      if (openMenu != null) {
         openMenu.onClose(player);
         Menu.Companion.getCurrentlyOpenedMenus().remove(player.getUniqueId());
         if (openMenu instanceof PaginatedMenu) {
            return;
         }
      }

      BuildersKt.launch$default(this.plugin.getCoroutineScope(), (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Continuation var10001 = (Continuation)this;
                  this.label = 1;
                  if (DelayKt.delay(500L, var10001) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ButtonListener.this.plugin.getFoliaScheduler().entity((Entity)player).run(<undefinedtype>::invokeSuspend$lambda$0);
            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         private static final void invokeSuspend$lambda$0(Player $player, TaskImplementation <unused var>) {
            if ($player.isOnline()) {
               ItemStack[] var10000 = $player.getInventory().getContents();
               Intrinsics.checkNotNullExpressionValue(var10000, "getContents(...)");
               Object[] $this$forEach$iv = var10000;
               int $i$f$forEach = 0;
               int var4 = 0;

               for(int var5 = $this$forEach$iv.length; var4 < var5; ++var4) {
                  Object element$iv = $this$forEach$iv[var4];
                  ItemStack item = (ItemStack)element$iv;
                  int var8 = 0;
                  if (item != null) {
                     ItemMeta var11 = item.getItemMeta();
                     if (var11 != null) {
                        ItemMeta meta = var11;
                        int var10 = 0;
                        if (meta.hasDisplayName()) {
                           String var12 = meta.getDisplayName();
                           Intrinsics.checkNotNullExpressionValue(var12, "getDisplayName(...)");
                           if (StringsKt.contains$default((CharSequence)var12, (CharSequence)"§b§c§d§e", false, 2, (Object)null)) {
                              $player.getInventory().remove(item);
                           }
                        }
                     }
                  }
               }
            }

         }
      }, 3, (Object)null);
   }

   private static final void onButtonPress$lambda$0$1(Player $player, TaskImplementation <unused var>) {
      $player.updateInventory();
   }
}
