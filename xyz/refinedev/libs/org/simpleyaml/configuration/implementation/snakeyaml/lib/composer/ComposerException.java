package xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.composer;

import xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;
import xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.MarkedYAMLException;

public class ComposerException extends MarkedYAMLException {
   private static final long serialVersionUID = 2146314636913113935L;

   protected ComposerException(String var1, Mark var2, String var3, Mark var4) {
      super(var1, var2, var3, var4);
   }
}
