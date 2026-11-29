package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.DumperBus;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;

public class YamlCommentDumper extends YamlCommentReader {
   protected final YamlCommentMapper yamlCommentMapper;
   protected final DumperBus bus;
   protected BufferedWriter writer;
   protected StringWriter explicitBlock;
   protected KeyTree.Node commentNode;
   protected KeyTree.Node commentNodeFallback;
   protected KeyTree.Node firstListMapElement;

   public YamlCommentDumper(YamlCommentMapper var1, DumperBus.Dumper var2, Writer var3) {
      super(var1.options());
      this.yamlCommentMapper = var1;
      this.writer = var3 instanceof BufferedWriter ? (BufferedWriter)var3 : new BufferedWriter(var3);
      this.bus = new DumperBus(var2);
   }

   public void dump() throws IOException {
      this.bus.dump();

      while(this.nextLine()) {
         this.processLine();
         this.writer.newLine();
      }

      this.clearSection();
      this.commentNode = this.getNode((String)null);
      this.appendBlockComment();
      this.close();
   }

   protected String readLine() throws IOException {
      return this.bus.await();
   }

   protected void processLine() throws IOException {
      this.clearSection();
      this.getCommentNode(this.track());
      this.appendBlockComment();
      this.writer.write(this.currentLine);
      this.appendSideComment();
   }

   protected void clearSection() {
      this.commentNode = this.commentNodeFallback = this.firstListMapElement = null;
      if (this.isSectionEnd()) {
         this.clearCurrentNode();
      }

   }

   public void getCommentNode(KeyTree.Node var1) {
      if (var1 != null) {
         this.commentNode = this.getNode(var1.getPath());
         if (this.commentNode != null && this.commentNode.parent != null && this.commentNode.parent.isList && this.commentNode.size() == 1) {
            this.checkFirstListMapElement(this.commentNode, var1);
         }

         if ((this.commentNode == null || var1.name != null && (this.commentNode.comment == null || this.commentNode.sideComment == null)) && var1.parent != null && var1.parent.isList && var1.elementIndex != null) {
            this.commentNodeFallback = this.getNode(var1.getPathWithName());
         }
      }

   }

   protected void checkFirstListMapElement(KeyTree.Node var1, KeyTree.Node var2) {
      KeyTree.Node var3 = var1.getFirst();
      Integer var4 = var3.getElementIndex();
      if (var4 == null) {
         String var5 = var3.getName();
         if (var5 != null && var5.equals(var2.getName())) {
            this.firstListMapElement = var3;
         }
      } else if (var4 == 0) {
         this.firstListMapElement = var3;
      }

   }

   public KeyTree.Node getNode(String var1) {
      return this.yamlCommentMapper.getPriorityNode(var1);
   }

   protected void appendBlockComment() throws IOException {
      String var1 = null;
      if (this.commentNode != null) {
         var1 = this.commentNode.getComment();
      }

      if (var1 == null && this.commentNodeFallback != null) {
         var1 = this.commentNodeFallback.getComment();
      }

      this.appendBlockComment(var1);
      if (this.firstListMapElement != null) {
         this.appendBlockComment(this.firstListMapElement.getComment());
      }

      if (this.explicitBlock != null) {
         this.writer.write(this.explicitBlock.toString());
         this.writer.newLine();
         this.explicitBlock = null;
      }

   }

   protected void appendBlockComment(String var1) throws IOException {
      if (var1 != null) {
         this.writer.write(var1);
         if (!var1.endsWith("\n")) {
            this.writer.newLine();
         }
      }

   }

   protected void appendSideComment() throws IOException {
      String var1 = null;
      if (this.commentNode != null) {
         var1 = this.commentNode.getSideComment();
      }

      if (var1 == null && this.firstListMapElement != null) {
         var1 = this.firstListMapElement.getSideComment();
      }

      if (var1 == null && this.commentNodeFallback != null) {
         var1 = this.commentNodeFallback.getSideComment();
      }

      this.readValue();
      if (var1 != null && !var1.isEmpty()) {
         if (this.isLiteral) {
            this.appendSideCommentLiteral(var1);
         } else {
            this.writer.write(var1);
         }
      }

   }

   protected void appendSideCommentLiteral(String var1) throws IOException {
      String[] var2 = StringUtils.splitNewLines(var1, 2);
      this.writer.write(var2[0]);
      if (var2.length > 1 && this.nextLine()) {
         this.writer.newLine();
         this.writer.write(this.currentLine);

         while(this.nextLine() && this.isLiteral) {
            this.writer.newLine();
            this.writer.write(this.currentLine);
         }

         this.writer.newLine();
         this.writer.write(var2[1]);
         if (this.stage != YamlCommentReader.ReaderStage.END_OF_FILE) {
            this.writer.newLine();
            this.processLine();
         }
      }

   }

   protected void readValue() throws IOException {
      if (this.hasChar()) {
         this.stage = YamlCommentReader.ReaderStage.VALUE;
         if (this.isInQuote() && !this.isLiteral) {
            this.skipMultiline();
         } else {
            this.skipToEnd();
         }
      }

   }

   protected void skipMultiline() throws IOException {
      for(boolean var1 = this.hasChar() && this.nextChar(); var1; var1 = this.nextChar()) {
      }

      if (this.isMultiline()) {
         this.readValueMultiline();
      }

   }

   protected void processMultiline(boolean var1) throws IOException {
      Object var2;
      if (this.isExplicit()) {
         if (this.explicitBlock == null) {
            this.explicitBlock = new StringWriter();
         }

         var2 = this.explicitBlock;
      } else {
         var2 = this.writer;
      }

      if (this.isLiteral && this.quoteNotation != YamlCommentReader.ReadingQuoteStyle.LITERAL) {
         ((Writer)var2).write(this.currentLine);
      } else {
         ((Writer)var2).write(System.lineSeparator());
         if (var1) {
            ((Writer)var2).write(this.currentLine);
         }
      }

   }

   public void close() throws IOException {
      this.writer.close();
   }
}
