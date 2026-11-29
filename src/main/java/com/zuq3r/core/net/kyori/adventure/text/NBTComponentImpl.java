package com.zuq3r.core.net.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import com.zuq3r.core.net.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class NBTComponentImpl<C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> extends AbstractComponent implements NBTComponent<C, B> {
   static final boolean INTERPRET_DEFAULT = false;
   final String nbtPath;
   final boolean interpret;
   final @Nullable Component separator;

   NBTComponentImpl(final @NotNull List<Component> children, final @NotNull Style style, final String nbtPath, final boolean interpret, final @Nullable Component separator) {
      super(children, style);
      this.nbtPath = nbtPath;
      this.interpret = interpret;
      this.separator = separator;
   }

   public @NotNull String nbtPath() {
      return this.nbtPath;
   }

   public boolean interpret() {
      return this.interpret;
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof NBTComponent)) {
         return false;
      } else if (!super.equals(other)) {
         return false;
      } else {
         NBTComponent var2 = (NBTComponent)other;
         return Objects.equals(this.nbtPath, var2.nbtPath()) && this.interpret == var2.interpret() && Objects.equals(this.separator, var2.separator());
      }
   }

   public int hashCode() {
      int var1 = super.hashCode();
      var1 = 31 * var1 + this.nbtPath.hashCode();
      var1 = 31 * var1 + Boolean.hashCode(this.interpret);
      var1 = 31 * var1 + Objects.hashCode(this.separator);
      return var1;
   }
}
