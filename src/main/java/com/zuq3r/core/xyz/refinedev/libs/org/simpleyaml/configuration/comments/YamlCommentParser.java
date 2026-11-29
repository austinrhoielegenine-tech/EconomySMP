package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.comments;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.regex.Pattern;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.file.YamlConfigurationOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.StringUtils;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils.Validate;

public class YamlCommentParser extends YamlCommentReader {
   protected final BufferedReader reader;
   protected StringBuilder blockComment;
   protected boolean blockCommentStarted = false;
   protected boolean headerParsed = false;

   public YamlCommentParser(YamlConfigurationOptions var1, Reader var2) {
      super(var1);
      Validate.notNull(var2, "Reader is null!");
      this.reader = var2 instanceof BufferedReader ? (BufferedReader)var2 : new BufferedReader(var2);
   }

   public void parse() throws IOException {
      while(this.nextLine()) {
         this.processLine();
      }

      this.track();
      this.close();
   }

   protected String readLine() throws IOException {
      return this.reader.readLine();
   }

   protected void processLine() throws IOException {
      if (this.isBlank()) {
         this.appendLine();
      } else if (this.isComment()) {
         this.appendCommentLine();
      } else {
         this.track();
      }

   }

   protected void appendLine() {
      if (!this.isExplicit()) {
         if (this.blockComment == null) {
            this.blockComment = new StringBuilder();
         }

         this.blockComment.append('\n');
      }

   }

   protected void appendCommentLine() {
      this.trackSideCommentBelow();
      if (this.isExplicit()) {
         this.explicitNotation.addComment(this.currentLine);
      } else {
         if (this.blockComment == null) {
            this.blockComment = new StringBuilder(this.currentLine);
         } else {
            if (this.blockCommentStarted) {
               this.blockComment.append('\n');
            }

            this.blockComment.append(this.currentLine);
         }

         this.blockCommentStarted = true;
      }

   }

   protected KeyTree.Node track() throws IOException {
      this.trackSideCommentBelow();
      this.currentNode = super.track();
      this.trackBlockComment(this.currentNode);
      this.trackSideComment(this.currentNode);
      return this.currentNode;
   }

   protected void endExplicitBlock() throws IOException {
      this.trackBlockCommentExplicit(this.currentNode);
      this.trackSideComment(this.currentNode);
   }

   protected String trackBlockComment(KeyTree.Node var1) {
      String var2 = null;
      if (var1 != null && this.blockComment != null && (!this.isExplicit() || this.explicitNotation.getNode() == var1)) {
         var2 = this.blockComment.toString();
         if (!this.headerParsed) {
            var2 = removeHeader(var2, this.options());
            this.headerParsed = true;
         }

         this.setRawComment(var1, var2, CommentType.BLOCK);
         this.blockComment = null;
         this.blockCommentStarted = false;
      }

      return var2;
   }

   protected void trackBlockCommentExplicit(KeyTree.Node var1) {
      String var2 = this.trackBlockComment(var1);
      String var3 = this.explicitNotation.getKeyComment();
      if (var3 != null) {
         if (var2 == null) {
            var2 = var1.getComment();
         }

         if (var2 == null) {
            var2 = var3;
         } else {
            var2 = var2 + '\n' + var3;
         }

         this.setRawComment(var1, var2, CommentType.BLOCK);
      }

   }

   public static String removeHeader(String var0, YamlConfigurationOptions var1) {
      String var2 = var1.headerFormatter().dump(var1.header());
      if (var2 != null && !var2.isEmpty()) {
         boolean var3 = var2.endsWith("\n\n");
         if (var3) {
            var0 = var0 + '\n';
         }

         var0 = var0.replaceFirst(Pattern.quote(var2), "");
         if (var0.isEmpty()) {
            var0 = null;
         } else if (var3) {
            var0 = var0.substring(0, var0.length() - 1);
         }
      }

      return var0;
   }

   protected void trackSideComment(KeyTree.Node var1) throws IOException {
      if (this.isExplicit()) {
         if (this.currentLine != null && !this.explicitNotation.isFinished()) {
            this.readValue();
            if (this.isComment() && this.isExplicit()) {
               String var2 = this.currentLine.substring(this.position);
               if (var1 != null && var1 != this.explicitNotation.getNode()) {
                  this.setSideComment(var1, var2);
               } else {
                  this.explicitNotation.addComment(var2);
               }
            }
         } else if (var1 != null) {
            this.setSideComment(var1, this.explicitNotation.getValueComment());
         }
      } else if (this.currentLine != null && var1 != null) {
         this.readValue();
         if (this.isComment()) {
            this.setSideComment(var1, this.currentLine.substring(this.position));
         }
      }

   }

   protected void setSideComment(KeyTree.Node var1, String var2) {
      if (var2 != null && !var2.isEmpty() && !isSpace(var2.charAt(0))) {
         var2 = " " + var2;
      }

      this.setRawComment(var1, var2, CommentType.SIDE);
   }

   protected void trackSideCommentBelow() {
      if (this.isSectionEnd()) {
         if (this.blockComment != null && this.blockCommentStarted) {
            String var1 = this.getRawComment(this.currentNode, CommentType.SIDE);
            if (var1 == null) {
               var1 = "";
            }

            var1 = var1 + '\n';
            String[] var2 = StringUtils.splitTrailingNewLines(this.blockComment.toString());
            var1 = var1 + var2[0];
            if (var2[1].isEmpty()) {
               this.blockComment = null;
            } else {
               this.blockComment = new StringBuilder(var2[1]);
            }

            this.blockCommentStarted = false;
            this.setRawComment(this.currentNode, var1, CommentType.SIDE);
         }

         this.clearCurrentNodeIfNoComments();
      }

   }

   protected void processMultiline(boolean var1) {
      if (this.isExplicit() && this.isComment()) {
         this.explicitNotation.addComment(this.currentLine.substring(this.position));
      }

   }

   public void close() throws IOException {
      this.reader.close();
   }
}
