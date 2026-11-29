package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments;

import java.io.IOException;
import java.util.function.Predicate;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;

public class YamlCommentMapper implements Commentable {
   protected final KeyTree keyTree;
   protected static final Predicate<KeyTree.Node> NO_COMMENTS = (var0) -> var0.getComment() == null && var0.getSideComment() == null;

   public YamlCommentMapper(YamlConfigurationOptions var1) {
      this(new YamlKeyTree(var1));
   }

   protected YamlCommentMapper(YamlKeyTree var1) {
      this.keyTree = var1;
   }

   public void setComment(String var1, String var2, CommentType var3) {
      if (var2 == null) {
         this.removeComment(this.getNode(var1), var3);
      } else {
         this.setFormattedComment(this.getOrAddNode(var1), var2, var3);
      }

   }

   protected final void setFormattedComment(KeyTree.Node var1, String var2, CommentType var3) {
      if (var1 != null) {
         String var4 = this.options().commentFormatter().dump(var2, var3, var1);
         this.setRawComment(var1, var4, var3);
      }
   }

   protected final void setRawComment(KeyTree.Node var1, String var2, CommentType var3) {
      if (var1 != null) {
         if (var3 == CommentType.BLOCK) {
            var1.setComment(var2);
         } else {
            var1.setSideComment(var2);
         }

      }
   }

   public String getComment(String var1, CommentType var2) {
      return this.getComment(this.getNode(var1), var2);
   }

   protected final String getComment(KeyTree.Node var1, CommentType var2) {
      String var3 = this.getRawComment(var1, var2);
      if (var3 == null) {
         return null;
      } else {
         try {
            return this.options().commentFormatter().parse(var3, var2, var1);
         } catch (IOException var5) {
            throw new RuntimeException("Cannot parse comment", var5);
         }
      }
   }

   protected final String getRawComment(KeyTree.Node var1, CommentType var2) {
      if (var1 == null) {
         return null;
      } else {
         return var2 == CommentType.BLOCK ? var1.getComment() : var1.getSideComment();
      }
   }

   public String getRawComment(String var1, CommentType var2) {
      return this.getRawComment(this.getNode(var1), var2);
   }

   public void removeComment(String var1, CommentType var2) {
      this.removeComment(this.getNode(var1), var2);
   }

   protected final void removeComment(KeyTree.Node var1, CommentType var2) {
      if (var1 != null) {
         if (var2 == CommentType.BLOCK) {
            var1.setComment((String)null);
         } else {
            var1.setSideComment((String)null);
         }
      }

   }

   public KeyTree getKeyTree() {
      return this.keyTree;
   }

   protected YamlConfigurationOptions options() {
      return (YamlConfigurationOptions)this.keyTree.options();
   }

   public KeyTree.Node getNode(String var1) {
      return this.keyTree.get(var1);
   }

   protected KeyTree.Node getPriorityNode(String var1) {
      return this.keyTree.getPriority(var1);
   }

   protected KeyTree.Node getOrAddNode(String var1) {
      return this.keyTree.add(var1);
   }

   protected void clearNodeIfNoComments(KeyTree.Node var1) {
      if (var1 != null) {
         KeyTree.Node var2 = var1.getParent();
         var2 = var2 != null ? var2 : var1;
         var2.clearIf(NO_COMMENTS);
      }

   }

   protected void clearNode(KeyTree.Node var1) {
      if (var1 != null) {
         KeyTree.Node var2 = var1.getParent();
         var2 = var2 != null ? var2 : var1;
         var2.clear();
      }

   }
}
