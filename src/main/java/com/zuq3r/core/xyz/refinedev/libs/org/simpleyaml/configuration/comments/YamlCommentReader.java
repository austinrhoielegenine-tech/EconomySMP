package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments;

import java.io.Closeable;
import java.io.IOException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;

public abstract class YamlCommentReader extends YamlCommentMapper implements Closeable {
   protected String currentLine;
   protected String trim;
   protected int indent;
   protected String key;
   protected int position = -1;
   protected char currentChar;
   protected boolean isEscaping = false;
   protected boolean isLiteral = false;
   protected ReadingQuoteStyle quoteNotation;
   protected boolean beginExplicit;
   protected ReadingExplicitStyle explicitNotation;
   protected KeyTree.Node currentNode;
   protected KeyTree.Node currentList;
   protected boolean isListElement;
   protected ReaderStage stage;

   protected YamlCommentReader(YamlConfigurationOptions var1) {
      super(var1);
      this.quoteNotation = YamlCommentReader.ReadingQuoteStyle.NONE;
      this.beginExplicit = false;
      this.isListElement = false;
      this.stage = YamlCommentReader.ReaderStage.START;
   }

   protected abstract String readLine() throws IOException;

   protected synchronized boolean nextLine() throws IOException {
      this.currentLine = this.readLine();
      this.position = -1;
      this.currentChar = 0;
      this.isListElement = false;
      if (this.currentLine != null) {
         this.stage = YamlCommentReader.ReaderStage.NEW_LINE;
         boolean var1 = this.isLiteral;
         int var2 = this.readIndent();
         this.trim = this.currentLine.substring(var2).trim();
         this.checkSpecialLines(var1, var2);
         return true;
      } else {
         this.indent = 0;
         this.trim = null;
         this.stage = YamlCommentReader.ReaderStage.END_OF_FILE;
         this.endExplicitNotation();
         return false;
      }
   }

   protected boolean nextChar() {
      if (this.hasNext()) {
         ++this.position;
         this.currentChar = this.currentLine.charAt(this.position);
         return this.checkSpecialChars();
      } else {
         this.stage = YamlCommentReader.ReaderStage.END_OF_LINE;
         return false;
      }
   }

   protected boolean hasChar() {
      return this.stage != YamlCommentReader.ReaderStage.END_OF_LINE && this.stage != YamlCommentReader.ReaderStage.END_OF_FILE;
   }

   protected boolean hasNext() {
      return this.position + 1 < this.currentLine.length();
   }

   protected char peek(int var1) {
      return this.currentLine.charAt(this.position + var1);
   }

   protected boolean isBlank() {
      return this.trim.isEmpty();
   }

   public static boolean isSpace(char var0) {
      return var0 == ' ' || var0 == '\t';
   }

   protected boolean isComment() {
      if (this.stage == YamlCommentReader.ReaderStage.COMMENT) {
         return true;
      } else if (this.currentChar == '#' && this.canStartComment()) {
         this.stage = YamlCommentReader.ReaderStage.COMMENT;
         return true;
      } else {
         return false;
      }
   }

   protected boolean canStartComment() {
      return this.position == 0 || this.stage == YamlCommentReader.ReaderStage.QUOTE_CLOSE || !this.isInQuote() && this.position > 0 && isSpace(this.peek(-1));
   }

   protected boolean isInQuote() {
      return this.quoteNotation != YamlCommentReader.ReadingQuoteStyle.NONE;
   }

   protected boolean isExplicit() {
      return this.explicitNotation != null;
   }

   protected void endExplicitNotation() throws IOException {
      if (this.isExplicit()) {
         this.explicitNotation.finish();
         this.currentNode = this.explicitNotation.getNode();
         this.endExplicitBlock();
      }

      this.explicitNotation = null;
   }

   protected void processLine() throws IOException {
   }

   protected void processMultiline(boolean var1) throws IOException {
   }

   protected void endExplicitBlock() throws IOException {
   }

   protected boolean isLiteralChar() {
      return this.currentChar == '|' || this.currentChar == '>';
   }

   protected void checkSpecialLines(boolean var1, int var2) throws IOException {
      if (var1 && this.isLiteral) {
         if (this.quoteNotation != YamlCommentReader.ReadingQuoteStyle.LITERAL) {
            this.quoteNotation = YamlCommentReader.ReadingQuoteStyle.LITERAL;
         } else if (var2 <= this.indent) {
            this.quoteNotation = YamlCommentReader.ReadingQuoteStyle.NONE;
            this.isLiteral = false;
            this.indent = var2;
            this.checkSpecialChars();
         }
      } else {
         this.indent = var2;
      }

      if (this.beginExplicit) {
         this.beginExplicit = false;
         this.endExplicitNotation();
         this.explicitNotation = new ReadingExplicitStyle(var2);
      } else if (this.isExplicit() && !this.isBlank() && var2 <= this.explicitNotation.getIndentation() && this.trim.charAt(0) != ':') {
         this.endExplicitNotation();
      }

      if (this.currentList != null) {
         int var3 = this.currentList.getIndentation();
         if (var2 < var3 || !this.isListElement && var2 == var3) {
            this.currentList = null;
         }
      }

   }

   protected boolean checkSpecialChars() {
      if (this.quoteNotation == YamlCommentReader.ReadingQuoteStyle.NONE) {
         if (!this.isLiteral && (this.stage == YamlCommentReader.ReaderStage.NEW_LINE || this.stage == YamlCommentReader.ReaderStage.AFTER_KEY)) {
            if (this.currentChar == YamlCommentReader.ReadingQuoteStyle.SINGLE.getChar()) {
               this.inQuote(YamlCommentReader.ReadingQuoteStyle.SINGLE);
               return this.nextChar();
            }

            if (this.currentChar == YamlCommentReader.ReadingQuoteStyle.DOUBLE.getChar()) {
               this.inQuote(YamlCommentReader.ReadingQuoteStyle.DOUBLE);
               return this.nextChar();
            }

            if (this.isLiteralChar()) {
               this.isLiteral = true;
            }
         }
      } else if (this.quoteNotation == YamlCommentReader.ReadingQuoteStyle.SINGLE) {
         if (!this.isEscaping) {
            if (this.currentChar == this.quoteNotation.getChar()) {
               this.isEscaping = true;
               boolean var1 = this.nextChar();
               if (!var1 || this.currentChar != this.quoteNotation.getChar()) {
                  this.inQuote(YamlCommentReader.ReadingQuoteStyle.NONE);
                  this.isEscaping = false;
               }

               return var1;
            }
         } else {
            this.isEscaping = false;
         }
      } else if (this.quoteNotation == YamlCommentReader.ReadingQuoteStyle.DOUBLE) {
         if (!this.isEscaping) {
            if (this.currentChar == this.quoteNotation.getChar()) {
               this.inQuote(YamlCommentReader.ReadingQuoteStyle.NONE);
               return this.nextChar();
            }

            if (this.currentChar == '\\') {
               this.isEscaping = true;
               return this.nextChar();
            }
         } else {
            this.isEscaping = false;
         }
      }

      return true;
   }

   protected void inQuote(ReadingQuoteStyle var1) {
      this.quoteNotation = var1;
      if (this.hasChar()) {
         if (var1 == YamlCommentReader.ReadingQuoteStyle.NONE) {
            this.stage = YamlCommentReader.ReaderStage.QUOTE_CLOSE;
         } else {
            this.stage = YamlCommentReader.ReaderStage.QUOTE_OPEN;
         }
      }

   }

   protected boolean isSectionKey() {
      if (this.currentChar == ':' && (this.stage == YamlCommentReader.ReaderStage.KEY || this.stage == YamlCommentReader.ReaderStage.QUOTE_CLOSE)) {
         if (this.hasNext()) {
            if (isSpace(this.peek(1))) {
               this.nextChar();
               this.stage = YamlCommentReader.ReaderStage.AFTER_KEY;
               this.readTag();
               return true;
            } else {
               return false;
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   protected void readTag() {
      this.readIndent(false);
      if (this.hasChar() && this.currentChar == '!' && this.hasNext() && this.peek(1) == '!') {
         this.nextChar();

         while(this.nextChar() && !isSpace(this.currentChar)) {
         }

         this.readIndent(false);
      }

   }

   protected int readIndent(boolean var1) {
      int var2;
      for(var2 = 0; this.nextChar() && this.stage != YamlCommentReader.ReaderStage.QUOTE_OPEN; ++var2) {
         if (!isSpace(this.currentChar)) {
            if (var1 && this.canStartSpecialIndent(var2) && (this.isListChar() || this.isExplicitChar())) {
               this.nextChar();
               this.readIndent(!this.isListElement);
            }
            break;
         }
      }

      return var2;
   }

   protected int readIndent() {
      return this.readIndent(true);
   }

   protected boolean canStartSpecialIndent(int var1) {
      return this.stage == YamlCommentReader.ReaderStage.NEW_LINE && (this.quoteNotation == YamlCommentReader.ReadingQuoteStyle.NONE || this.quoteNotation == YamlCommentReader.ReadingQuoteStyle.LITERAL && var1 <= this.indent);
   }

   protected boolean isListChar() {
      if (this.currentChar == '-') {
         this.isListElement = this.nextIsSpace();
         return this.isListElement;
      } else {
         return false;
      }
   }

   protected boolean isExplicitChar() {
      if (this.currentChar == '?' && this.nextIsSpace()) {
         this.beginExplicit = true;
         return true;
      } else if (this.isExplicit() && this.currentChar == ':' && this.nextIsSpace()) {
         this.explicitNotation.valueStep();
         return true;
      } else {
         return false;
      }
   }

   protected final boolean nextIsSpace() {
      return this.hasNext() && isSpace(this.peek(1));
   }

   protected final boolean isMultiline() {
      return !this.hasChar() && this.isInQuote();
   }

   protected boolean hasKey() {
      if (!this.isExplicit()) {
         return !this.isLiteral;
      } else {
         return this.explicitNotation.isKey() || this.explicitNotation.isListKey;
      }
   }

   protected String readKey() throws IOException {
      String var1 = null;
      boolean var2 = this.hasChar();
      if (var2 && this.hasKey()) {
         StringBuilder var3 = new StringBuilder();
         boolean var4 = this.isInQuote();
         this.stage = YamlCommentReader.ReaderStage.KEY;
         boolean var5 = this.isLiteral && this.isExplicit();
         if (this.quoteNotation == YamlCommentReader.ReadingQuoteStyle.LITERAL) {
            var3.append(this.currentLine.substring(this.position));
            this.skipToEnd();
         } else if (var5) {
            if (this.isLiteralChar()) {
               this.nextChar();
            }

            this.stage = YamlCommentReader.ReaderStage.COMMENT;
            this.processMultiline(true);
            this.skipToEnd();
         } else {
            while(var2 && !this.isSectionKey() && this.stage != YamlCommentReader.ReaderStage.QUOTE_CLOSE && !this.isComment()) {
               var3.append(this.currentChar);
               var2 = this.nextChar();
            }
         }

         if (var5 || this.isMultiline()) {
            this.readKeyMultiline(var3);
         }

         var1 = var3.toString();
         if (!var4) {
            var1 = var1.trim();
         }
      }

      return var1;
   }

   protected void readKeyMultiline(StringBuilder var1) throws IOException {
      ReadingQuoteStyle var2 = this.quoteNotation;
      if (this.nextLine() && (!this.isExplicit() || this.explicitNotation.isKey())) {
         boolean var3 = var2 != YamlCommentReader.ReadingQuoteStyle.LITERAL || this.quoteNotation == var2;
         this.processMultiline(var3);
         if (var3) {
            String var4 = this.readKey();
            if (var4 != null) {
               if (var1.length() > 0) {
                  var1.append(' ');
               }

               var1.append(var4);
            }
         } else {
            this.processLine();
         }
      }

   }

   protected void readValue() throws IOException {
      boolean var1 = this.hasChar();
      if (var1) {
         if (this.stage != YamlCommentReader.ReaderStage.QUOTE_CLOSE) {
            this.stage = YamlCommentReader.ReaderStage.VALUE;
         }

         if (this.quoteNotation == YamlCommentReader.ReadingQuoteStyle.LITERAL) {
            this.skipToEnd();
         } else if (!this.isComment()) {
            while(var1 && !this.isComment()) {
               var1 = this.nextChar();
            }
         }
      }

      if (this.isMultiline()) {
         this.readValueMultiline();
      }

      if (this.isComment()) {
         while(this.position > 0 && isSpace(this.peek(-1))) {
            --this.position;
         }
      }

   }

   protected void readValueMultiline() throws IOException {
      ReadingQuoteStyle var1 = this.quoteNotation;
      if (this.nextLine() && (!this.isExplicit() || this.explicitNotation.isValue())) {
         boolean var2 = var1 != YamlCommentReader.ReadingQuoteStyle.LITERAL || this.quoteNotation == var1;
         this.processMultiline(var2);
         if (var2) {
            this.readValue();
         } else {
            this.processLine();
         }
      }

   }

   protected void skipToEnd() {
      this.position = this.currentLine.length() - 1;
      this.currentChar = this.peek(0);
      this.nextChar();
   }

   protected boolean isSectionEnd() {
      return this.currentNode != null && this.indent <= this.currentNode.getIndentation() - this.options().indent();
   }

   protected KeyTree.Node track() throws IOException {
      if (this.quoteNotation == YamlCommentReader.ReadingQuoteStyle.LITERAL) {
         return null;
      } else if (this.isExplicit()) {
         return this.trackExplicit();
      } else {
         this.key = this.readKey();
         if (this.isListElement) {
            this.trackListElement();
         } else {
            this.track(this.indent, this.key);
         }

         return this.currentNode;
      }
   }

   protected void trackListElement() {
      if (this.currentList == null || this.currentNode != null && this.indent > this.currentNode.indent) {
         this.currentList = this.keyTree.findParent(this.indent + 2);
         if (this.currentList.listSize == null || this.currentList.size() == 0) {
            this.currentList.isList(0);
         }
      }

      if (this.isExplicit() && this.indent == this.explicitNotation.getIndentation()) {
         this.currentNode = this.currentList.add(this.key);
      } else {
         this.currentNode = this.currentList.add(this.indent, this.key);
      }

      this.currentList.isList(this.currentList.listSize + 1);
      this.currentNode.setElementIndex(this.currentList.listSize - 1);
   }

   protected KeyTree.Node trackExplicit() throws IOException {
      boolean var1 = this.explicitNotation.isKey();
      boolean var2 = var1 && this.isListElement;
      this.key = this.readKey();
      if (var1) {
         this.explicitNotation.addKey(this.key, var2);
         if (this.explicitNotation.isKey()) {
            return null;
         }
      }

      this.currentNode = this.explicitNotation.track();
      if (!var1 && this.isListElement) {
         this.trackListElement();
      }

      return this.currentNode;
   }

   protected KeyTree.Node track(int var1, String var2) {
      KeyTree.Node var3 = this.keyTree.findParent(var1);
      this.currentNode = var3.add(var1, var2);
      return this.currentNode;
   }

   protected void clearCurrentNode() {
      super.clearNode(this.currentNode);
      this.currentNode = null;
   }

   protected void clearCurrentNodeIfNoComments() {
      super.clearNodeIfNoComments(this.currentNode);
      this.currentNode = null;
   }

   public String toString() {
      return "YamlCommentReader{currentLine='" + this.currentLine + '\'' + ", trim='" + this.trim + '\'' + ", stage=" + this.stage + ", indent=" + this.indent + ", key='" + this.key + '\'' + ", position=" + this.position + ", currentChar=" + this.currentChar + ", isEscaping=" + this.isEscaping + ", isLiteral=" + this.isLiteral + ", quoteNotation=" + this.quoteNotation + ", explicit= " + this.explicitNotation + ", keyTree=" + this.keyTree + '}';
   }

   protected static enum ReaderStage {
      START,
      NEW_LINE,
      KEY,
      AFTER_KEY,
      VALUE,
      COMMENT,
      QUOTE_OPEN,
      QUOTE_CLOSE,
      END_OF_LINE,
      END_OF_FILE;
   }

   public static enum ReadingQuoteStyle {
      NONE('\u0000'),
      SINGLE('\''),
      DOUBLE('"'),
      LITERAL('|');

      private final char quote;

      private ReadingQuoteStyle(char var3) {
         this.quote = var3;
      }

      public char getChar() {
         return this.quote;
      }
   }

   public final class ReadingExplicitStyle {
      public static final char KEY = '?';
      public static final char VALUE = ':';
      private char step = '?';
      private final int indent;
      private StringBuilder key;
      private StringBuilder keyComment;
      private StringBuilder valueComment;
      private KeyTree.Node node;
      private boolean finished = false;
      private boolean isListKey = false;

      ReadingExplicitStyle(int var2) {
         this.indent = var2;
      }

      public boolean isKey() {
         return this.step == '?';
      }

      public boolean isValue() {
         return this.step == ':';
      }

      public void valueStep() {
         this.step = ':';
      }

      public boolean isFinished() {
         return this.finished;
      }

      public KeyTree.Node track() {
         if (this.node == null) {
            this.node = YamlCommentReader.this.track(this.getIndentation(), this.getKey());
         }

         return this.node;
      }

      public void finish() {
         this.track();
         this.finished = true;
      }

      public int getIndentation() {
         return this.indent;
      }

      public KeyTree.Node getNode() {
         return this.node;
      }

      public String getKey() {
         if (this.key == null) {
            return "";
         } else {
            String var1 = this.key.toString();
            return this.isListKey ? var1 + ']' : var1;
         }
      }

      public void addKey(String var1, boolean var2) {
         if (var1 != null && !var1.isEmpty()) {
            if (this.key == null) {
               if (var2) {
                  this.isListKey = true;
                  var1 = '[' + var1;
               }

               this.key = new StringBuilder(var1);
            } else {
               this.key.append(this.isListKey ? ", " : " ").append(var1);
            }
         }

      }

      public String getKeyComment() {
         return this.keyComment != null ? this.keyComment.toString() : null;
      }

      public String getValueComment() {
         return this.valueComment != null ? this.valueComment.toString() : null;
      }

      public void addComment(String var1) {
         if (this.isKey()) {
            this.keyComment = this.addComment(var1, this.keyComment);
         } else {
            this.valueComment = this.addComment(var1, this.valueComment);
         }

      }

      private StringBuilder addComment(String var1, StringBuilder var2) {
         if (var2 == null) {
            var2 = new StringBuilder();
            if (this.isKey()) {
               this.appendIndentComment(var1, var2);
            } else {
               var2.append(var1);
            }
         } else {
            var2.append('\n');
            this.appendIndentComment(var1, var2);
         }

         return var2;
      }

      private void appendIndentComment(String var1, StringBuilder var2) {
         var2.append(StringUtils.indentation(this.getIndentation()));
         var2.append(StringUtils.stripIndentation(var1));
      }

      public String getStep() {
         return this.isFinished() ? "END" : (this.isKey() ? "KEY" : "VALUE");
      }

      public String toString() {
         return "{step = " + this.getStep() + ", indent = " + this.getIndentation() + ", key = " + this.getKey() + ", keyComment = " + this.getKeyComment() + ", valueComment = " + this.getValueComment() + "}";
      }
   }
}
