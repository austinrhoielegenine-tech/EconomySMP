package com.zuq3r.core.economy.metrics.charts;

import java.util.Map;
import java.util.concurrent.Callable;
import com.zuq3r.core.economy.metrics.json.JsonObjectBuilder;

public class AdvancedBarChart extends CustomChart {
   private final Callable<Map<String, int[]>> callable;

   public AdvancedBarChart(String chartId, Callable<Map<String, int[]>> callable) {
      super(chartId);
      this.callable = callable;
   }

   protected JsonObjectBuilder.JsonObject getChartData() throws Exception {
      JsonObjectBuilder valuesBuilder = new JsonObjectBuilder();
      Map<String, int[]> map = (Map)this.callable.call();
      if (map != null && !map.isEmpty()) {
         boolean allSkipped = true;

         for(Map.Entry<String, int[]> entry : map.entrySet()) {
            if (((int[])entry.getValue()).length != 0) {
               allSkipped = false;
               valuesBuilder.appendField((String)entry.getKey(), (int[])entry.getValue());
            }
         }

         if (allSkipped) {
            return null;
         } else {
            return (new JsonObjectBuilder()).appendField("values", valuesBuilder.build()).build();
         }
      } else {
         return null;
      }
   }
}
