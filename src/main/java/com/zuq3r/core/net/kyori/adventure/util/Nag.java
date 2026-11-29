package com.zuq3r.core.net.kyori.adventure.util;

import org.jetbrains.annotations.NotNull;

public abstract class Nag extends RuntimeException {
   private static final long serialVersionUID = -695562541413409498L;

   public static void print(final @NotNull Nag nag) {
      nag.printStackTrace();
   }

   protected Nag(final String message) {
      super(message);
   }
}
