package com.zuq3r.core.economy.utils.menu.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.economy.utils.menu.Menu;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"},
   d2 = {"Lcom/zuq3r/core/economy/utils/menu/event/MenuUpdateEvent;", "Lcom/zuq3r/core/economy/utils/menu/event/BaseEvent;", "menu", "Lcom/zuq3r/core/economy/utils/menu/Menu;", "<init>", "(Lcom/zuq3r/core/economy/utils/menu/Menu;)V", "getMenu", "()Lcom/zuq3r/core/economy/utils/menu/Menu;", "Economy"}
)
public final class MenuUpdateEvent extends BaseEvent {
   @NotNull
   private final Menu menu;

   public MenuUpdateEvent(@NotNull Menu menu) {
      super();
      Intrinsics.checkNotNullParameter(menu, "menu");
      this.menu = menu;
   }

   @NotNull
   public final Menu getMenu() {
      return this.menu;
   }
}
