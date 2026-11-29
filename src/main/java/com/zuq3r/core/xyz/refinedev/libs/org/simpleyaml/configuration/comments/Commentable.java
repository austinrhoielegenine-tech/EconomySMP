package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments;

public interface Commentable {
   void setComment(String var1, String var2, CommentType var3);

   default void setComment(String var1, String var2) {
      this.setComment(var1, var2, CommentType.BLOCK);
   }

   String getComment(String var1, CommentType var2);

   default String getComment(String var1) {
      return this.getComment(var1, CommentType.BLOCK);
   }
}
