package com.zuq3r.core.api;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.zuq3r.core.api.plugin.EconomyAPI;
import com.zuq3r.core.api.plugin.VoyagerAPI;

public final class CuyAPI {
   public static final CuyAPI INSTANCE = new CuyAPI();
   private static EconomyAPI economyAPI;
   private static VoyagerAPI voyagerAPI;
   private static final Map registry = new ConcurrentHashMap();

   private CuyAPI() {
   }

   public final EconomyAPI getEconomyAPI() {
      return economyAPI;
   }

   public final void setEconomyAPI(EconomyAPI var1) {
      economyAPI = var1;
   }

   public final VoyagerAPI getVoyagerAPI() {
      return voyagerAPI;
   }

   public final void setVoyagerAPI(VoyagerAPI var1) {
      voyagerAPI = var1;
   }

   public final void registerService(String var1, Object var2) {
      registry.put(var1, var2);
   }

   public final Object getService(String var1) {
      return registry.get(var1);
   }
}
