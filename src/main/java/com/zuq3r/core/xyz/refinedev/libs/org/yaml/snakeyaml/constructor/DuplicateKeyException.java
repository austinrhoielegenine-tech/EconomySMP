package com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.constructor;

import com.zuq3r.core.xyz.refinedev.libs.org.yaml.snakeyaml.error.Mark;

public class DuplicateKeyException extends ConstructorException {
   protected DuplicateKeyException(Mark var1, Object var2, Mark var3) {
      super("while constructing a mapping", var1, "found duplicate key " + var2, var3);
   }
}
