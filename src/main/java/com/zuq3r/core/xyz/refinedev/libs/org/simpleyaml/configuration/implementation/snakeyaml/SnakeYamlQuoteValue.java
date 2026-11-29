package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.api.QuoteStyle;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;

public class SnakeYamlQuoteValue {
   private static final Map<QuoteStyle, DumperOptions.ScalarStyle> QUOTE_SCALAR_STYLES = mapQuoteScalarStyles();

   public static DumperOptions.ScalarStyle getQuoteScalarStyle(QuoteStyle var0) {
      return (DumperOptions.ScalarStyle)QUOTE_SCALAR_STYLES.get(var0);
   }

   private static Map<QuoteStyle, DumperOptions.ScalarStyle> mapQuoteScalarStyles() {
      HashMap var0 = new HashMap();
      var0.put((Object)null, DumperOptions.ScalarStyle.PLAIN);
      var0.put(QuoteStyle.PLAIN, DumperOptions.ScalarStyle.PLAIN);
      var0.put(QuoteStyle.SINGLE, DumperOptions.ScalarStyle.SINGLE_QUOTED);
      var0.put(QuoteStyle.DOUBLE, DumperOptions.ScalarStyle.DOUBLE_QUOTED);
      var0.put(QuoteStyle.LITERAL, DumperOptions.ScalarStyle.LITERAL);
      var0.put(QuoteStyle.FOLDED, DumperOptions.ScalarStyle.FOLDED);
      return Collections.unmodifiableMap(var0);
   }
}
