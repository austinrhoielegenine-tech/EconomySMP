package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;

public class YamlKeyTree extends KeyTree {
   public YamlKeyTree(YamlConfigurationOptions var1) {
      super(var1);
   }

   public YamlConfigurationOptions options() {
      return (YamlConfigurationOptions)this.options;
   }

   protected KeyTree.Node createNode(KeyTree.Node var1, int var2, String var3) {
      return new YamlCommentNode(var1, var2, var3);
   }

   public class YamlCommentNode extends KeyTree.Node {
      YamlCommentNode(KeyTree.Node var2, int var3, String var4) {
         super(var2, var3, var4);
      }

      protected KeyTree.Node add(String var1, boolean var2) {
         int var3 = 0;
         if (this != YamlKeyTree.this.root) {
            var3 = this.indent;
            if (this.isList) {
               var3 += YamlKeyTree.this.options().indentList();
            } else {
               var3 += YamlKeyTree.this.options.indent();
            }
         }

         return this.add(var3, var1, var2);
      }

      public void isList(int var1) {
         super.isList(var1);
         if (this.parent != null && this.parent.isList) {
            this.indent = this.parent.indent + YamlKeyTree.this.options().indentList() + 2;
         }

      }
   }
}
