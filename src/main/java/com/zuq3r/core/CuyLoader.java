package com.zuq3r.core;

import kotlin.Metadata;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006À\u0006\u0003"},
   d2 = {"Lcom/zuq3r/core/CuyLoader;", "", "onLoad", "", "onEnable", "onDisable", "cuy-plugin"}
)
public interface CuyLoader {
   default void onLoad() {
   }

   default void onEnable() {
   }

   default void onDisable() {
   }

   // $FF: synthetic method
   static void access$onLoad$jd(CuyLoader var0) {
      var0.onLoad();
   }

   // $FF: synthetic method
   static void access$onEnable$jd(CuyLoader var0) {
      var0.onEnable();
   }

   // $FF: synthetic method
   static void access$onDisable$jd(CuyLoader var0) {
      var0.onDisable();
   }

   public static final class DefaultImpls {
      public static void onLoad(CuyLoader var0) {
      }

      public static void onEnable(CuyLoader var0) {
      }

      public static void onDisable(CuyLoader var0) {
      }
   }
}
