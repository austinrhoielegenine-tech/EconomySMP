package com.zuq3r.core.revxrsal.commands.stream;

import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.ApiStatus.Internal;
import com.zuq3r.core.revxrsal.commands.exception.InputParseException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidBooleanException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidDecimalException;
import com.zuq3r.core.revxrsal.commands.exception.InvalidIntegerException;

public final class MutableStringStreamImpl extends BaseStringStream implements MutableStringStream {
   private StringStreamView immutableView = null;

   MutableStringStreamImpl(String var1) {
      super(var1);
   }

   MutableStringStreamImpl(String var1, int var2) {
      super(var1, var2);
   }

   public String read(int var1) {
      return !this.canRead(var1) ? this.consumeRemaining() : this.source.substring(this.pos, this.pos += var1);
   }

   public void moveForward() {
      this.moveForward(1);
   }

   public void skipWhitespace() {
      while(this.hasRemaining() && this.peek() == ' ') {
         this.moveForward();
      }

   }

   public void moveBackward() {
      this.moveBackward(1);
   }

   public void moveForward(int var1) {
      this.pos += var1;
   }

   public void moveBackward(int var1) {
      this.pos = Math.max(0, this.pos - var1);
   }

   public @NotNull String consumeRemaining() {
      if (this.hasFinished()) {
         return "";
      } else {
         String var1 = this.source.substring(this.pos);
         this.skipToEnd();
         return var1;
      }
   }

   public void skipToEnd() {
      this.pos = this.source.length();
   }

   @Internal
   public void extend(@NotNull String var1) {
      this.source = this.source + var1;
   }

   public @NotNull String readUntil(char var1) {
      StringBuilder var2 = new StringBuilder();
      boolean var3 = false;

      while(this.hasRemaining()) {
         char var4 = this.read();
         if (var3) {
            if (var4 != var1 && var4 != '\\') {
               this.moveBackward(1);
               throw new InputParseException(InputParseException.Cause.INVALID_ESCAPE_CHARACTER);
            }

            var2.append(var4);
            var3 = false;
         } else if (var4 == '\\') {
            var3 = true;
         } else {
            if (var4 == var1) {
               return var2.toString();
            }

            var2.append(var4);
         }
      }

      throw new InputParseException(InputParseException.Cause.UNCLOSED_QUOTE);
   }

   public @NotNull String readWhile(CharPredicate var1) {
      int var2 = this.pos;

      while(this.hasRemaining() && var1.test(this.peek())) {
         this.moveForward();
      }

      return this.source.substring(var2, this.pos);
   }

   public float readFloat() {
      String var1 = this.readUnquotedString();

      try {
         float var2 = Float.parseFloat(var1);
         if (Float.isFinite(var2)) {
            return var2;
         } else {
            throw new InvalidDecimalException(var1);
         }
      } catch (NumberFormatException var3) {
         throw new InvalidDecimalException(var1);
      }
   }

   public double readDouble() {
      String var1 = this.readUnquotedString();

      try {
         double var2 = Double.parseDouble(var1);
         if (Double.isFinite(var2)) {
            return var2;
         } else {
            throw new InvalidDecimalException(var1);
         }
      } catch (NumberFormatException var4) {
         throw new InvalidDecimalException(var1);
      }
   }

   public int readInt() {
      String var1 = this.readUnquotedString();

      try {
         return Integer.parseInt(var1);
      } catch (NumberFormatException var3) {
         throw new InvalidIntegerException(var1);
      }
   }

   public long readLong() {
      String var1 = this.readUnquotedString();

      try {
         return Long.parseLong(var1);
      } catch (NumberFormatException var3) {
         throw new InvalidIntegerException(var1);
      }
   }

   public short readShort() {
      String var1 = this.readUnquotedString();

      try {
         return Short.parseShort(var1);
      } catch (NumberFormatException var3) {
         throw new InvalidIntegerException(var1);
      }
   }

   public byte readByte() {
      String var1 = this.readUnquotedString();

      try {
         return Byte.parseByte(var1);
      } catch (NumberFormatException var3) {
         throw new InvalidIntegerException(var1);
      }
   }

   public boolean readBoolean() {
      String var1 = this.readString();
      switch (var1.toLowerCase(Locale.ENGLISH)) {
         case "true":
         case "yes":
            return true;
         case "false":
         case "no":
         case "nope":
            return false;
         default:
            throw new InvalidBooleanException(var1);
      }
   }

   public void setPosition(int var1) {
      this.pos = var1;
   }

   public boolean isMutable() {
      return true;
   }

   public @NotNull @Unmodifiable StringStream toImmutableView() {
      if (this.immutableView == null) {
         this.immutableView = new StringStreamView();
      }

      return this.immutableView;
   }

   private class StringStreamView implements StringStream {
      private StringStreamView() {
      }

      public @NotNull String source() {
         return MutableStringStreamImpl.this.source();
      }

      public int totalSize() {
         return MutableStringStreamImpl.this.totalSize();
      }

      public int remaining() {
         return MutableStringStreamImpl.this.remaining();
      }

      public char peek() {
         return MutableStringStreamImpl.this.peek();
      }

      public String peek(int var1) {
         return MutableStringStreamImpl.this.peek(var1);
      }

      public char peekOffset(int var1) {
         return MutableStringStreamImpl.this.peekOffset(var1);
      }

      public boolean hasRemaining() {
         return MutableStringStreamImpl.this.hasRemaining();
      }

      public boolean hasFinished() {
         return MutableStringStreamImpl.this.hasFinished();
      }

      public boolean canRead(int var1) {
         return MutableStringStreamImpl.this.canRead(var1);
      }

      public int position() {
         return MutableStringStreamImpl.this.position();
      }

      public @NotNull String peekUnquotedString() {
         return MutableStringStreamImpl.this.peekUnquotedString();
      }

      public @NotNull String peekString() {
         return MutableStringStreamImpl.this.peekString();
      }

      public @NotNull String peekRemaining() {
         return MutableStringStreamImpl.this.peekRemaining();
      }

      public @NotNull @Unmodifiable StringStream toImmutableCopy() {
         return MutableStringStreamImpl.this.toImmutableCopy();
      }

      public @NotNull MutableStringStream toMutableCopy() {
         return MutableStringStreamImpl.this.toMutableCopy();
      }

      public boolean isMutable() {
         return false;
      }

      public boolean isEmpty() {
         return MutableStringStreamImpl.this.isEmpty();
      }
   }
}
