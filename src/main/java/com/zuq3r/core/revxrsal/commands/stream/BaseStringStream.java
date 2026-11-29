package com.zuq3r.core.revxrsal.commands.stream;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import com.zuq3r.core.revxrsal.commands.exception.InputParseException;

class BaseStringStream implements StringStream {
   protected static final char ESCAPE = '\\';
   protected static final char DOUBLE_QUOTE = '"';
   protected String source;
   protected int pos;

   BaseStringStream(@NotNull String var1) {
      this(var1, 0);
   }

   BaseStringStream(@NotNull String var1, int var2) {
      this.source = var1;
      this.pos = var2;
   }

   public @NotNull String source() {
      return this.source;
   }

   public int totalSize() {
      return this.source.length();
   }

   public int remaining() {
      return this.source.length() - this.pos;
   }

   @Contract(
      pure = true
   )
   public char peek() {
      return this.source.charAt(this.pos);
   }

   public String peek(int var1) {
      return !this.canRead(var1) ? this.peekRemaining() : this.source.substring(this.pos, this.pos + var1);
   }

   @Contract(
      pure = true
   )
   public char peekOffset(int var1) {
      return this.source.charAt(this.pos + var1);
   }

   public boolean hasRemaining() {
      return this.canRead(1);
   }

   public boolean hasFinished() {
      return !this.hasRemaining();
   }

   public boolean canRead(int var1) {
      return this.pos + var1 <= this.source.length();
   }

   public int position() {
      return this.pos;
   }

   public @NotNull String readUnquotedString() {
      int var1;
      for(var1 = this.pos; this.hasRemaining() && !Character.isWhitespace(this.peek()); ++this.pos) {
      }

      return this.source.substring(var1, this.pos);
   }

   public @NotNull String readString() {
      if (!this.hasRemaining()) {
         return "";
      } else {
         char var1 = this.peek();
         if (var1 == '"') {
            ++this.pos;
            return this.readUntil('"');
         } else {
            return this.readUnquotedString();
         }
      }
   }

   public char read() {
      return this.source.charAt(this.pos++);
   }

   public @NotNull String readUntil(char var1) {
      return this.readUntil(var1, false);
   }

   public @NotNull String readUntil(char var1, boolean var2) {
      StringBuilder var3 = new StringBuilder();
      boolean var4 = false;

      while(this.hasRemaining()) {
         char var5 = this.read();
         if (var4) {
            if (var5 != var1 && var5 != '\\') {
               --this.pos;
               throw new InputParseException(InputParseException.Cause.INVALID_ESCAPE_CHARACTER);
            }

            var3.append(var5);
            var4 = false;
         } else if (var5 == '\\') {
            var4 = true;
         } else {
            if (var5 == var1) {
               return var3.toString();
            }

            var3.append(var5);
         }
      }

      if (var2) {
         return var3.toString();
      } else {
         throw new InputParseException(InputParseException.Cause.UNCLOSED_QUOTE);
      }
   }

   public @NotNull String peekString() {
      if (!this.hasRemaining()) {
         return "";
      } else {
         int var1 = this.pos;
         char var2 = this.peek();
         if (var2 == '"') {
            ++this.pos;
            String var3 = this.readUntil('"', true);
            this.pos = var1;
            return var3;
         } else {
            return this.peekUnquotedString();
         }
      }
   }

   public @NotNull String peekUnquotedString() {
      int var1 = this.pos;
      String var2 = this.readUnquotedString();
      this.pos = var1;
      return var2;
   }

   public @NotNull String peekRemaining() {
      return this.hasFinished() ? "" : this.source.substring(this.pos);
   }

   public @NotNull @Unmodifiable StringStream toImmutableCopy() {
      return new BaseStringStream(this.source, this.pos);
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   public @NotNull MutableStringStream toMutableCopy() {
      return new MutableStringStreamImpl(this.source, this.pos);
   }

   public boolean isMutable() {
      return false;
   }

   public boolean isEmpty() {
      return this.source.isEmpty();
   }
}
