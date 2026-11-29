package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api;

import java.util.Objects;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;

public class QuoteValue<T> {
   protected final T value;
   protected final QuoteStyle quoteStyle;

   public QuoteValue(T var1, QuoteStyle var2) {
      this.value = var1;
      this.quoteStyle = var2;
   }

   public T getValue() {
      return this.value;
   }

   public QuoteStyle getQuoteStyle() {
      return this.quoteStyle;
   }

   public String toString() {
      return this.quoteStyle.toString() + "=" + (this.value == null ? "!!null" : StringUtils.quoteNewLines(this.value.toString()));
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         QuoteValue var2 = (QuoteValue)var1;
         return Objects.equals(this.value, var2.value) && this.quoteStyle == var2.quoteStyle;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.value, this.quoteStyle});
   }
}
