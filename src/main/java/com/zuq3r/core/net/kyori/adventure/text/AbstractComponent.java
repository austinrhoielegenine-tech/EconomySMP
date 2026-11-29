package com.zuq3r.core.net.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import com.zuq3r.core.net.kyori.adventure.text.format.Style;
import com.zuq3r.core.net.kyori.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;
import org.jetbrains.annotations.Debug.Renderer;

/** @deprecated */
@Deprecated
@ScheduledForRemoval(
   inVersion = "5.0.0"
)
@Renderer(
   text = "this.debuggerString()",
   childrenArray = "this.children().toArray()",
   hasChildren = "!this.children().isEmpty()"
)
public abstract class AbstractComponent implements Component {
   protected final List<Component> children;
   protected final Style style;

   protected AbstractComponent(final @NotNull List<? extends ComponentLike> children, final @NotNull Style style) {
      this.children = ComponentLike.asComponents(children, IS_NOT_EMPTY);
      this.style = style;
   }

   public final @NotNull List<Component> children() {
      return this.children;
   }

   public final @NotNull Style style() {
      return this.style;
   }

   public boolean equals(final @Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AbstractComponent)) {
         return false;
      } else {
         AbstractComponent var2 = (AbstractComponent)other;
         return Objects.equals(this.children, var2.children) && Objects.equals(this.style, var2.style);
      }
   }

   public int hashCode() {
      int var1 = this.children.hashCode();
      var1 = 31 * var1 + this.style.hashCode();
      return var1;
   }

   public abstract String toString();

   private String debuggerString() {
      Stream var1 = this.examinableProperties().filter((var0) -> !var0.name().equals("children"));
      return (String)StringExaminer.simpleEscaping().examine(this.examinableName(), var1);
   }
}
