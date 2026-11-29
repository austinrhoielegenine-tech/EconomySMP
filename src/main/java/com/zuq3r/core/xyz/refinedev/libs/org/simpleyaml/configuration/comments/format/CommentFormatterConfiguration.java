package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments.format;

import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;

public class CommentFormatterConfiguration {
   private String prefixFirst;
   private String prefixMultiline;
   private String suffixMultiline;
   private String suffixLast;

   public CommentFormatterConfiguration prefix(String var1) {
      return this.prefix(var1, var1);
   }

   public CommentFormatterConfiguration prefix(String var1, String var2) {
      this.prefixFirst = var1;
      this.prefixMultiline = var2;
      return this;
   }

   public CommentFormatterConfiguration suffix(String var1) {
      this.suffixLast = var1;
      return this;
   }

   public CommentFormatterConfiguration suffix(String var1, String var2) {
      this.suffixLast = var1;
      this.suffixMultiline = var2;
      return this;
   }

   public String prefixFirst(String var1) {
      return this.prefixFirst != null ? this.prefixFirst : var1;
   }

   public String prefixFirst() {
      return this.prefixFirst("");
   }

   public String prefixMultiline(String var1) {
      return this.prefixMultiline != null ? this.prefixMultiline : this.prefixFirst(var1);
   }

   public String prefixMultiline() {
      return this.prefixMultiline("");
   }

   public String suffixMultiline(String var1) {
      return this.suffixMultiline != null ? this.suffixMultiline : var1;
   }

   public String suffixMultiline() {
      return this.suffixMultiline("");
   }

   public String suffixLast(String var1) {
      return this.suffixLast != null ? this.suffixLast : var1;
   }

   public String suffixLast() {
      return this.suffixLast("");
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         CommentFormatterConfiguration var2 = (CommentFormatterConfiguration)var1;
         return Objects.equals(this.prefixFirst, var2.prefixFirst) && Objects.equals(this.prefixMultiline, var2.prefixMultiline) && Objects.equals(this.suffixMultiline, var2.suffixMultiline) && Objects.equals(this.suffixLast, var2.suffixLast);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.prefixFirst, this.prefixMultiline, this.suffixMultiline, this.suffixLast});
   }

   public String toString() {
      return StringUtils.quoteNewLines("{prefixFirst='" + this.prefixFirst + '\'' + ", prefixMultiline='" + this.prefixMultiline + '\'' + ", suffixMultiline='" + this.suffixMultiline + '\'' + ", suffixLast='" + this.suffixLast + '\'' + '}');
   }
}
