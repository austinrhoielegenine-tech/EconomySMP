package com.zuq3r.core.revxrsal.commands.util;

import java.util.ArrayList;
import java.util.List;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.node.ParameterNode;

public final class Permutations {
   private Permutations() {
      Preconditions.cannotInstantiate(Permutations.class);
   }

   public static <A extends CommandActor> List<List<ParameterNode<A, Object>>> generatePermutations(List<ParameterNode<A, Object>> var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();

      for(ParameterNode var4 : var0) {
         if (var4.isRequired()) {
            var1.add(var4);
         } else {
            var2.add(var4);
         }
      }

      ArrayList var11 = new ArrayList();
      ArrayList var12 = new ArrayList();
      permute(var1, 0, var11);
      permute(var2, 0, var12);
      ArrayList var5 = new ArrayList();

      for(List var7 : var11) {
         for(List var9 : var12) {
            ArrayList var10 = new ArrayList(var7);
            var10.addAll(var9);
            var5.add(var10);
         }
      }

      return var5;
   }

   private static <A extends CommandActor> void permute(List<ParameterNode<A, Object>> var0, int var1, List<List<ParameterNode<A, Object>>> var2) {
      if (var1 == var0.size()) {
         var2.add(new ArrayList(var0));
      } else {
         for(int var3 = var1; var3 < var0.size(); ++var3) {
            java.util.Collections.swap(var0, var1, var3);
            permute(var0, var1 + 1, var2);
            java.util.Collections.swap(var0, var1, var3);
         }

      }
   }
}
