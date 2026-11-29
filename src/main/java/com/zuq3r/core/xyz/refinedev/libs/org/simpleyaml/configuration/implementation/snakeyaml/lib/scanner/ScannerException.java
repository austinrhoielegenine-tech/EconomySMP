package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.scanner;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.MarkedYAMLException;

public class ScannerException extends MarkedYAMLException {
   private static final long serialVersionUID = 4782293188600445954L;

   public ScannerException(String var1, Mark var2, String var3, Mark var4, String var5) {
      super(var1, var2, var3, var4, var5);
   }

   public ScannerException(String var1, Mark var2, String var3, Mark var4) {
      this(var1, var2, var3, var4, (String)null);
   }
}
