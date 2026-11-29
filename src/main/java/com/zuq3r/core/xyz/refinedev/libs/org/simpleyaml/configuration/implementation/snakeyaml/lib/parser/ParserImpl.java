package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.parser;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.LoaderOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.YAMLException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.AliasEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.CommentEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.DocumentEndEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.DocumentStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.Event;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.ImplicitTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.MappingEndEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.MappingStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.ScalarEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.SequenceEndEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.SequenceStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.StreamEndEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.StreamStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.reader.StreamReader;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.scanner.Scanner;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.scanner.ScannerImpl;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.AliasToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.AnchorToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.BlockEntryToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.CommentToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.DirectiveToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.ScalarToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.StreamEndToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.StreamStartToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.TagToken;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.TagTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.tokens.Token;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.util.ArrayStack;

public class ParserImpl implements Parser {
   private static final Map<String, String> DEFAULT_TAGS = new HashMap();
   protected final Scanner scanner;
   private Event currentEvent;
   private final ArrayStack<Production> states;
   private final ArrayStack<Mark> marks;
   private Production state;
   private VersionTagsTuple directives;

   public ParserImpl(StreamReader var1, LoaderOptions var2) {
      this(new ScannerImpl(var1, var2));
   }

   public ParserImpl(Scanner var1) {
      this.scanner = var1;
      this.currentEvent = null;
      this.directives = new VersionTagsTuple((DumperOptions.Version)null, new HashMap(DEFAULT_TAGS));
      this.states = new ArrayStack<Production>(100);
      this.marks = new ArrayStack<Mark>(10);
      this.state = new ParseStreamStart();
   }

   public boolean checkEvent(Event.ID var1) {
      this.peekEvent();
      return this.currentEvent != null && this.currentEvent.is(var1);
   }

   public Event peekEvent() {
      if (this.currentEvent == null && this.state != null) {
         this.currentEvent = this.state.produce();
      }

      return this.currentEvent;
   }

   public Event getEvent() {
      this.peekEvent();
      Event var1 = this.currentEvent;
      this.currentEvent = null;
      return var1;
   }

   private CommentEvent produceCommentEvent(CommentToken var1) {
      Mark var2 = var1.getStartMark();
      Mark var3 = var1.getEndMark();
      String var4 = var1.getValue();
      CommentType var5 = var1.getCommentType();
      return new CommentEvent(var5, var4, var2, var3);
   }

   private VersionTagsTuple processDirectives() {
      HashMap var1 = new HashMap(this.directives.getTags());

      for(String var3 : DEFAULT_TAGS.keySet()) {
         var1.remove(var3);
      }

      this.directives = new VersionTagsTuple((DumperOptions.Version)null, var1);

      while(this.scanner.checkToken(Token.ID.Directive)) {
         DirectiveToken var6 = (DirectiveToken)this.scanner.getToken();
         if (var6.getName().equals("YAML")) {
            if (this.directives.getVersion() != null) {
               throw new ParserException((String)null, (Mark)null, "found duplicate YAML directive", var6.getStartMark());
            }

            List var8 = var6.getValue();
            Integer var4 = (Integer)var8.get(0);
            if (var4 != 1) {
               throw new ParserException((String)null, (Mark)null, "found incompatible YAML document (version 1.* is required)", var6.getStartMark());
            }

            Integer var5 = (Integer)var8.get(1);
            if (var5 == 0) {
               this.directives = new VersionTagsTuple(DumperOptions.Version.V1_0, var1);
            } else {
               this.directives = new VersionTagsTuple(DumperOptions.Version.V1_1, var1);
            }
         } else if (var6.getName().equals("TAG")) {
            List var9 = var6.getValue();
            String var11 = (String)var9.get(0);
            String var13 = (String)var9.get(1);
            if (var1.containsKey(var11)) {
               throw new ParserException((String)null, (Mark)null, "duplicate tag handle " + var11, var6.getStartMark());
            }

            var1.put(var11, var13);
         }
      }

      HashMap var7 = new HashMap();
      if (!var1.isEmpty()) {
         var7 = new HashMap(var1);
      }

      for(String var12 : DEFAULT_TAGS.keySet()) {
         if (!var1.containsKey(var12)) {
            var1.put(var12, DEFAULT_TAGS.get(var12));
         }
      }

      return new VersionTagsTuple(this.directives.getVersion(), var7);
   }

   private Event parseFlowNode() {
      return this.parseNode(false, false);
   }

   private Event parseBlockNodeOrIndentlessSequence() {
      return this.parseNode(true, true);
   }

   private Event parseNode(boolean var1, boolean var2) {
      Mark var4 = null;
      Mark var5 = null;
      Mark var6 = null;
      Object var3;
      if (this.scanner.checkToken(Token.ID.Alias)) {
         AliasToken var7 = (AliasToken)this.scanner.getToken();
         var3 = new AliasEvent(var7.getValue(), var7.getStartMark(), var7.getEndMark());
         this.state = this.states.pop();
      } else {
         String var20 = null;
         TagTuple var8 = null;
         if (this.scanner.checkToken(Token.ID.Anchor)) {
            AnchorToken var9 = (AnchorToken)this.scanner.getToken();
            var4 = var9.getStartMark();
            var5 = var9.getEndMark();
            var20 = var9.getValue();
            if (this.scanner.checkToken(Token.ID.Tag)) {
               TagToken var10 = (TagToken)this.scanner.getToken();
               var6 = var10.getStartMark();
               var5 = var10.getEndMark();
               var8 = var10.getValue();
            }
         } else if (this.scanner.checkToken(Token.ID.Tag)) {
            TagToken var21 = (TagToken)this.scanner.getToken();
            var4 = var21.getStartMark();
            var6 = var4;
            var5 = var21.getEndMark();
            var8 = var21.getValue();
            if (this.scanner.checkToken(Token.ID.Anchor)) {
               AnchorToken var23 = (AnchorToken)this.scanner.getToken();
               var5 = var23.getEndMark();
               var20 = var23.getValue();
            }
         }

         String var22 = null;
         if (var8 != null) {
            String var24 = var8.getHandle();
            String var11 = var8.getSuffix();
            if (var24 != null) {
               if (!this.directives.getTags().containsKey(var24)) {
                  throw new ParserException("while parsing a node", var4, "found undefined tag handle " + var24, var6);
               }

               var22 = (String)this.directives.getTags().get(var24) + var11;
            } else {
               var22 = var11;
            }
         }

         if (var4 == null) {
            var4 = this.scanner.peekToken().getStartMark();
            var5 = var4;
         }

         var3 = null;
         boolean var25 = var22 == null || var22.equals("!");
         if (var2 && this.scanner.checkToken(Token.ID.BlockEntry)) {
            var5 = this.scanner.peekToken().getEndMark();
            var3 = new SequenceStartEvent(var20, var22, var25, var4, var5, DumperOptions.FlowStyle.BLOCK);
            this.state = new ParseIndentlessSequenceEntryKey();
         } else if (this.scanner.checkToken(Token.ID.Scalar)) {
            ScalarToken var26 = (ScalarToken)this.scanner.getToken();
            var5 = var26.getEndMark();
            ImplicitTuple var12;
            if ((!var26.getPlain() || var22 != null) && !"!".equals(var22)) {
               if (var22 == null) {
                  var12 = new ImplicitTuple(false, true);
               } else {
                  var12 = new ImplicitTuple(false, false);
               }
            } else {
               var12 = new ImplicitTuple(true, false);
            }

            var3 = new ScalarEvent(var20, var22, var12, var26.getValue(), var4, var5, var26.getStyle());
            this.state = this.states.pop();
         } else if (this.scanner.checkToken(Token.ID.FlowSequenceStart)) {
            var5 = this.scanner.peekToken().getEndMark();
            var3 = new SequenceStartEvent(var20, var22, var25, var4, var5, DumperOptions.FlowStyle.FLOW);
            this.state = new ParseFlowSequenceFirstEntry();
         } else if (this.scanner.checkToken(Token.ID.FlowMappingStart)) {
            var5 = this.scanner.peekToken().getEndMark();
            var3 = new MappingStartEvent(var20, var22, var25, var4, var5, DumperOptions.FlowStyle.FLOW);
            this.state = new ParseFlowMappingFirstKey();
         } else if (var1 && this.scanner.checkToken(Token.ID.BlockSequenceStart)) {
            var5 = this.scanner.peekToken().getStartMark();
            var3 = new SequenceStartEvent(var20, var22, var25, var4, var5, DumperOptions.FlowStyle.BLOCK);
            this.state = new ParseBlockSequenceFirstEntry();
         } else if (var1 && this.scanner.checkToken(Token.ID.BlockMappingStart)) {
            var5 = this.scanner.peekToken().getStartMark();
            var3 = new MappingStartEvent(var20, var22, var25, var4, var5, DumperOptions.FlowStyle.BLOCK);
            this.state = new ParseBlockMappingFirstKey();
         } else {
            if (var20 == null && var22 == null) {
               Token var27 = this.scanner.peekToken();
               throw new ParserException("while parsing a " + (var1 ? "block" : "flow") + " node", var4, "expected the node content, but found '" + var27.getTokenId() + "'", var27.getStartMark());
            }

            var3 = new ScalarEvent(var20, var22, new ImplicitTuple(var25, false), "", var4, var5, DumperOptions.ScalarStyle.PLAIN);
            this.state = this.states.pop();
         }
      }

      return (Event)var3;
   }

   private Event processEmptyScalar(Mark var1) {
      return new ScalarEvent((String)null, (String)null, new ImplicitTuple(true, false), "", var1, var1, DumperOptions.ScalarStyle.PLAIN);
   }

   static {
      DEFAULT_TAGS.put("!", "!");
      DEFAULT_TAGS.put("!!", "tag:yaml.org,2002:");
   }

   private class ParseStreamStart implements Production {
      private ParseStreamStart() {
      }

      public Event produce() {
         StreamStartToken var1 = (StreamStartToken)ParserImpl.this.scanner.getToken();
         StreamStartEvent var2 = new StreamStartEvent(var1.getStartMark(), var1.getEndMark());
         ParserImpl.this.state = ParserImpl.this.new ParseImplicitDocumentStart();
         return var2;
      }
   }

   private class ParseImplicitDocumentStart implements Production {
      private ParseImplicitDocumentStart() {
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseImplicitDocumentStart();
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else if (!ParserImpl.this.scanner.checkToken(Token.ID.Directive, Token.ID.DocumentStart, Token.ID.StreamEnd)) {
            Token var1 = ParserImpl.this.scanner.peekToken();
            Mark var2 = var1.getStartMark();
            DocumentStartEvent var4 = new DocumentStartEvent(var2, var2, false, (DumperOptions.Version)null, (Map)null);
            ParserImpl.this.states.push(ParserImpl.this.new ParseDocumentEnd());
            ParserImpl.this.state = ParserImpl.this.new ParseBlockNode();
            return var4;
         } else {
            return (ParserImpl.this.new ParseDocumentStart()).produce();
         }
      }
   }

   private class ParseDocumentStart implements Production {
      private ParseDocumentStart() {
      }

      public Event produce() {
         while(ParserImpl.this.scanner.checkToken(Token.ID.DocumentEnd)) {
            ParserImpl.this.scanner.getToken();
         }

         if (!ParserImpl.this.scanner.checkToken(Token.ID.StreamEnd)) {
            Token var2 = ParserImpl.this.scanner.peekToken();
            Mark var3 = var2.getStartMark();
            VersionTagsTuple var4 = ParserImpl.this.processDirectives();

            while(ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
               ParserImpl.this.scanner.getToken();
            }

            if (!ParserImpl.this.scanner.checkToken(Token.ID.StreamEnd)) {
               if (!ParserImpl.this.scanner.checkToken(Token.ID.DocumentStart)) {
                  throw new ParserException((String)null, (Mark)null, "expected '<document start>', but found '" + ParserImpl.this.scanner.peekToken().getTokenId() + "'", ParserImpl.this.scanner.peekToken().getStartMark());
               }

               var2 = ParserImpl.this.scanner.getToken();
               Mark var5 = var2.getEndMark();
               DocumentStartEvent var6 = new DocumentStartEvent(var3, var5, true, var4.getVersion(), var4.getTags());
               ParserImpl.this.states.push(ParserImpl.this.new ParseDocumentEnd());
               ParserImpl.this.state = ParserImpl.this.new ParseDocumentContent();
               return var6;
            }
         }

         StreamEndToken var7 = (StreamEndToken)ParserImpl.this.scanner.getToken();
         StreamEndEvent var1 = new StreamEndEvent(var7.getStartMark(), var7.getEndMark());
         if (!ParserImpl.this.states.isEmpty()) {
            throw new YAMLException("Unexpected end of stream. States left: " + ParserImpl.this.states);
         } else if (!ParserImpl.this.marks.isEmpty()) {
            throw new YAMLException("Unexpected end of stream. Marks left: " + ParserImpl.this.marks);
         } else {
            ParserImpl.this.state = null;
            return var1;
         }
      }
   }

   private class ParseDocumentEnd implements Production {
      private ParseDocumentEnd() {
      }

      public Event produce() {
         Token var1 = ParserImpl.this.scanner.peekToken();
         Mark var2 = var1.getStartMark();
         Mark var3 = var2;
         boolean var4 = false;
         if (ParserImpl.this.scanner.checkToken(Token.ID.DocumentEnd)) {
            var1 = ParserImpl.this.scanner.getToken();
            var3 = var1.getEndMark();
            var4 = true;
         }

         DocumentEndEvent var5 = new DocumentEndEvent(var2, var3, var4);
         ParserImpl.this.state = ParserImpl.this.new ParseDocumentStart();
         return var5;
      }
   }

   private class ParseDocumentContent implements Production {
      private ParseDocumentContent() {
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseDocumentContent();
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else if (ParserImpl.this.scanner.checkToken(Token.ID.Directive, Token.ID.DocumentStart, Token.ID.DocumentEnd, Token.ID.StreamEnd)) {
            Event var1 = ParserImpl.this.processEmptyScalar(ParserImpl.this.scanner.peekToken().getStartMark());
            ParserImpl.this.state = ParserImpl.this.states.pop();
            return var1;
         } else {
            return (ParserImpl.this.new ParseBlockNode()).produce();
         }
      }
   }

   private class ParseBlockNode implements Production {
      private ParseBlockNode() {
      }

      public Event produce() {
         return ParserImpl.this.parseNode(true, false);
      }
   }

   private class ParseBlockSequenceFirstEntry implements Production {
      private ParseBlockSequenceFirstEntry() {
      }

      public Event produce() {
         Token var1 = ParserImpl.this.scanner.getToken();
         ParserImpl.this.marks.push(var1.getStartMark());
         return (ParserImpl.this.new ParseBlockSequenceEntryKey()).produce();
      }
   }

   private class ParseBlockSequenceEntryKey implements Production {
      private ParseBlockSequenceEntryKey() {
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseBlockSequenceEntryKey();
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else if (ParserImpl.this.scanner.checkToken(Token.ID.BlockEntry)) {
            BlockEntryToken var4 = (BlockEntryToken)ParserImpl.this.scanner.getToken();
            return (ParserImpl.this.new ParseBlockSequenceEntryValue(var4)).produce();
         } else if (!ParserImpl.this.scanner.checkToken(Token.ID.BlockEnd)) {
            Token var3 = ParserImpl.this.scanner.peekToken();
            throw new ParserException("while parsing a block collection", ParserImpl.this.marks.pop(), "expected <block end>, but found '" + var3.getTokenId() + "'", var3.getStartMark());
         } else {
            Token var1 = ParserImpl.this.scanner.getToken();
            SequenceEndEvent var2 = new SequenceEndEvent(var1.getStartMark(), var1.getEndMark());
            ParserImpl.this.state = ParserImpl.this.states.pop();
            ParserImpl.this.marks.pop();
            return var2;
         }
      }
   }

   private class ParseBlockSequenceEntryValue implements Production {
      BlockEntryToken token;

      public ParseBlockSequenceEntryValue(BlockEntryToken var2) {
         this.token = var2;
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseBlockSequenceEntryValue(this.token);
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else if (!ParserImpl.this.scanner.checkToken(Token.ID.BlockEntry, Token.ID.BlockEnd)) {
            ParserImpl.this.states.push(ParserImpl.this.new ParseBlockSequenceEntryKey());
            return (ParserImpl.this.new ParseBlockNode()).produce();
         } else {
            ParserImpl.this.state = ParserImpl.this.new ParseBlockSequenceEntryKey();
            return ParserImpl.this.processEmptyScalar(this.token.getEndMark());
         }
      }
   }

   private class ParseIndentlessSequenceEntryKey implements Production {
      private ParseIndentlessSequenceEntryKey() {
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseIndentlessSequenceEntryKey();
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else if (ParserImpl.this.scanner.checkToken(Token.ID.BlockEntry)) {
            BlockEntryToken var3 = (BlockEntryToken)ParserImpl.this.scanner.getToken();
            return (ParserImpl.this.new ParseIndentlessSequenceEntryValue(var3)).produce();
         } else {
            Token var1 = ParserImpl.this.scanner.peekToken();
            SequenceEndEvent var2 = new SequenceEndEvent(var1.getStartMark(), var1.getEndMark());
            ParserImpl.this.state = ParserImpl.this.states.pop();
            return var2;
         }
      }
   }

   private class ParseIndentlessSequenceEntryValue implements Production {
      BlockEntryToken token;

      public ParseIndentlessSequenceEntryValue(BlockEntryToken var2) {
         this.token = var2;
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseIndentlessSequenceEntryValue(this.token);
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else if (!ParserImpl.this.scanner.checkToken(Token.ID.BlockEntry, Token.ID.Key, Token.ID.Value, Token.ID.BlockEnd)) {
            ParserImpl.this.states.push(ParserImpl.this.new ParseIndentlessSequenceEntryKey());
            return (ParserImpl.this.new ParseBlockNode()).produce();
         } else {
            ParserImpl.this.state = ParserImpl.this.new ParseIndentlessSequenceEntryKey();
            return ParserImpl.this.processEmptyScalar(this.token.getEndMark());
         }
      }
   }

   private class ParseBlockMappingFirstKey implements Production {
      private ParseBlockMappingFirstKey() {
      }

      public Event produce() {
         Token var1 = ParserImpl.this.scanner.getToken();
         ParserImpl.this.marks.push(var1.getStartMark());
         return (ParserImpl.this.new ParseBlockMappingKey()).produce();
      }
   }

   private class ParseBlockMappingKey implements Production {
      private ParseBlockMappingKey() {
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseBlockMappingKey();
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else if (ParserImpl.this.scanner.checkToken(Token.ID.Key)) {
            Token var4 = ParserImpl.this.scanner.getToken();
            if (!ParserImpl.this.scanner.checkToken(Token.ID.Key, Token.ID.Value, Token.ID.BlockEnd)) {
               ParserImpl.this.states.push(ParserImpl.this.new ParseBlockMappingValue());
               return ParserImpl.this.parseBlockNodeOrIndentlessSequence();
            } else {
               ParserImpl.this.state = ParserImpl.this.new ParseBlockMappingValue();
               return ParserImpl.this.processEmptyScalar(var4.getEndMark());
            }
         } else if (!ParserImpl.this.scanner.checkToken(Token.ID.BlockEnd)) {
            Token var3 = ParserImpl.this.scanner.peekToken();
            throw new ParserException("while parsing a block mapping", ParserImpl.this.marks.pop(), "expected <block end>, but found '" + var3.getTokenId() + "'", var3.getStartMark());
         } else {
            Token var1 = ParserImpl.this.scanner.getToken();
            MappingEndEvent var2 = new MappingEndEvent(var1.getStartMark(), var1.getEndMark());
            ParserImpl.this.state = ParserImpl.this.states.pop();
            ParserImpl.this.marks.pop();
            return var2;
         }
      }
   }

   private class ParseBlockMappingValue implements Production {
      private ParseBlockMappingValue() {
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Value)) {
            Token var2 = ParserImpl.this.scanner.getToken();
            if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
               ParserImpl.this.state = ParserImpl.this.new ParseBlockMappingValueComment();
               return ParserImpl.this.state.produce();
            } else if (!ParserImpl.this.scanner.checkToken(Token.ID.Key, Token.ID.Value, Token.ID.BlockEnd)) {
               ParserImpl.this.states.push(ParserImpl.this.new ParseBlockMappingKey());
               return ParserImpl.this.parseBlockNodeOrIndentlessSequence();
            } else {
               ParserImpl.this.state = ParserImpl.this.new ParseBlockMappingKey();
               return ParserImpl.this.processEmptyScalar(var2.getEndMark());
            }
         } else if (ParserImpl.this.scanner.checkToken(Token.ID.Scalar)) {
            ParserImpl.this.states.push(ParserImpl.this.new ParseBlockMappingKey());
            return ParserImpl.this.parseBlockNodeOrIndentlessSequence();
         } else {
            ParserImpl.this.state = ParserImpl.this.new ParseBlockMappingKey();
            Token var1 = ParserImpl.this.scanner.peekToken();
            return ParserImpl.this.processEmptyScalar(var1.getStartMark());
         }
      }
   }

   private class ParseBlockMappingValueComment implements Production {
      List<CommentToken> tokens;

      private ParseBlockMappingValueComment() {
         this.tokens = new LinkedList();
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            this.tokens.add((CommentToken)ParserImpl.this.scanner.getToken());
            return this.produce();
         } else if (!ParserImpl.this.scanner.checkToken(Token.ID.Key, Token.ID.Value, Token.ID.BlockEnd)) {
            if (!this.tokens.isEmpty()) {
               return ParserImpl.this.produceCommentEvent((CommentToken)this.tokens.remove(0));
            } else {
               ParserImpl.this.states.push(ParserImpl.this.new ParseBlockMappingKey());
               return ParserImpl.this.parseBlockNodeOrIndentlessSequence();
            }
         } else {
            ParserImpl.this.state = ParserImpl.this.new ParseBlockMappingValueCommentList(this.tokens);
            return ParserImpl.this.processEmptyScalar(ParserImpl.this.scanner.peekToken().getStartMark());
         }
      }
   }

   private class ParseBlockMappingValueCommentList implements Production {
      List<CommentToken> tokens;

      public ParseBlockMappingValueCommentList(List<CommentToken> var2) {
         this.tokens = var2;
      }

      public Event produce() {
         return (Event)(!this.tokens.isEmpty() ? ParserImpl.this.produceCommentEvent((CommentToken)this.tokens.remove(0)) : (ParserImpl.this.new ParseBlockMappingKey()).produce());
      }
   }

   private class ParseFlowSequenceFirstEntry implements Production {
      private ParseFlowSequenceFirstEntry() {
      }

      public Event produce() {
         Token var1 = ParserImpl.this.scanner.getToken();
         ParserImpl.this.marks.push(var1.getStartMark());
         return (ParserImpl.this.new ParseFlowSequenceEntry(true)).produce();
      }
   }

   private class ParseFlowSequenceEntry implements Production {
      private final boolean first;

      public ParseFlowSequenceEntry(boolean var2) {
         this.first = var2;
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseFlowSequenceEntry(this.first);
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else {
            if (!ParserImpl.this.scanner.checkToken(Token.ID.FlowSequenceEnd)) {
               if (!this.first) {
                  if (!ParserImpl.this.scanner.checkToken(Token.ID.FlowEntry)) {
                     Token var4 = ParserImpl.this.scanner.peekToken();
                     throw new ParserException("while parsing a flow sequence", ParserImpl.this.marks.pop(), "expected ',' or ']', but got " + var4.getTokenId(), var4.getStartMark());
                  }

                  ParserImpl.this.scanner.getToken();
                  if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
                     ParserImpl.this.state = ParserImpl.this.new ParseFlowSequenceEntry(true);
                     return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
                  }
               }

               if (ParserImpl.this.scanner.checkToken(Token.ID.Key)) {
                  Token var3 = ParserImpl.this.scanner.peekToken();
                  MappingStartEvent var5 = new MappingStartEvent((String)null, (String)null, true, var3.getStartMark(), var3.getEndMark(), DumperOptions.FlowStyle.FLOW);
                  ParserImpl.this.state = ParserImpl.this.new ParseFlowSequenceEntryMappingKey();
                  return var5;
               }

               if (!ParserImpl.this.scanner.checkToken(Token.ID.FlowSequenceEnd)) {
                  ParserImpl.this.states.push(ParserImpl.this.new ParseFlowSequenceEntry(false));
                  return ParserImpl.this.parseFlowNode();
               }
            }

            Token var1 = ParserImpl.this.scanner.getToken();
            SequenceEndEvent var2 = new SequenceEndEvent(var1.getStartMark(), var1.getEndMark());
            if (!ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
               ParserImpl.this.state = ParserImpl.this.states.pop();
            } else {
               ParserImpl.this.state = ParserImpl.this.new ParseFlowEndComment();
            }

            ParserImpl.this.marks.pop();
            return var2;
         }
      }
   }

   private class ParseFlowEndComment implements Production {
      private ParseFlowEndComment() {
      }

      public Event produce() {
         CommentEvent var1 = ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         if (!ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.states.pop();
         }

         return var1;
      }
   }

   private class ParseFlowSequenceEntryMappingKey implements Production {
      private ParseFlowSequenceEntryMappingKey() {
      }

      public Event produce() {
         Token var1 = ParserImpl.this.scanner.getToken();
         if (!ParserImpl.this.scanner.checkToken(Token.ID.Value, Token.ID.FlowEntry, Token.ID.FlowSequenceEnd)) {
            ParserImpl.this.states.push(ParserImpl.this.new ParseFlowSequenceEntryMappingValue());
            return ParserImpl.this.parseFlowNode();
         } else {
            ParserImpl.this.state = ParserImpl.this.new ParseFlowSequenceEntryMappingValue();
            return ParserImpl.this.processEmptyScalar(var1.getEndMark());
         }
      }
   }

   private class ParseFlowSequenceEntryMappingValue implements Production {
      private ParseFlowSequenceEntryMappingValue() {
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Value)) {
            Token var2 = ParserImpl.this.scanner.getToken();
            if (!ParserImpl.this.scanner.checkToken(Token.ID.FlowEntry, Token.ID.FlowSequenceEnd)) {
               ParserImpl.this.states.push(ParserImpl.this.new ParseFlowSequenceEntryMappingEnd());
               return ParserImpl.this.parseFlowNode();
            } else {
               ParserImpl.this.state = ParserImpl.this.new ParseFlowSequenceEntryMappingEnd();
               return ParserImpl.this.processEmptyScalar(var2.getEndMark());
            }
         } else {
            ParserImpl.this.state = ParserImpl.this.new ParseFlowSequenceEntryMappingEnd();
            Token var1 = ParserImpl.this.scanner.peekToken();
            return ParserImpl.this.processEmptyScalar(var1.getStartMark());
         }
      }
   }

   private class ParseFlowSequenceEntryMappingEnd implements Production {
      private ParseFlowSequenceEntryMappingEnd() {
      }

      public Event produce() {
         ParserImpl.this.state = ParserImpl.this.new ParseFlowSequenceEntry(false);
         Token var1 = ParserImpl.this.scanner.peekToken();
         return new MappingEndEvent(var1.getStartMark(), var1.getEndMark());
      }
   }

   private class ParseFlowMappingFirstKey implements Production {
      private ParseFlowMappingFirstKey() {
      }

      public Event produce() {
         Token var1 = ParserImpl.this.scanner.getToken();
         ParserImpl.this.marks.push(var1.getStartMark());
         return (ParserImpl.this.new ParseFlowMappingKey(true)).produce();
      }
   }

   private class ParseFlowMappingKey implements Production {
      private final boolean first;

      public ParseFlowMappingKey(boolean var2) {
         this.first = var2;
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
            ParserImpl.this.state = ParserImpl.this.new ParseFlowMappingKey(this.first);
            return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
         } else {
            if (!ParserImpl.this.scanner.checkToken(Token.ID.FlowMappingEnd)) {
               if (!this.first) {
                  if (!ParserImpl.this.scanner.checkToken(Token.ID.FlowEntry)) {
                     Token var4 = ParserImpl.this.scanner.peekToken();
                     throw new ParserException("while parsing a flow mapping", ParserImpl.this.marks.pop(), "expected ',' or '}', but got " + var4.getTokenId(), var4.getStartMark());
                  }

                  ParserImpl.this.scanner.getToken();
                  if (ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
                     ParserImpl.this.state = ParserImpl.this.new ParseFlowMappingKey(true);
                     return ParserImpl.this.produceCommentEvent((CommentToken)ParserImpl.this.scanner.getToken());
                  }
               }

               if (ParserImpl.this.scanner.checkToken(Token.ID.Key)) {
                  Token var3 = ParserImpl.this.scanner.getToken();
                  if (!ParserImpl.this.scanner.checkToken(Token.ID.Value, Token.ID.FlowEntry, Token.ID.FlowMappingEnd)) {
                     ParserImpl.this.states.push(ParserImpl.this.new ParseFlowMappingValue());
                     return ParserImpl.this.parseFlowNode();
                  }

                  ParserImpl.this.state = ParserImpl.this.new ParseFlowMappingValue();
                  return ParserImpl.this.processEmptyScalar(var3.getEndMark());
               }

               if (!ParserImpl.this.scanner.checkToken(Token.ID.FlowMappingEnd)) {
                  ParserImpl.this.states.push(ParserImpl.this.new ParseFlowMappingEmptyValue());
                  return ParserImpl.this.parseFlowNode();
               }
            }

            Token var1 = ParserImpl.this.scanner.getToken();
            MappingEndEvent var2 = new MappingEndEvent(var1.getStartMark(), var1.getEndMark());
            ParserImpl.this.marks.pop();
            if (!ParserImpl.this.scanner.checkToken(Token.ID.Comment)) {
               ParserImpl.this.state = ParserImpl.this.states.pop();
            } else {
               ParserImpl.this.state = ParserImpl.this.new ParseFlowEndComment();
            }

            return var2;
         }
      }
   }

   private class ParseFlowMappingValue implements Production {
      private ParseFlowMappingValue() {
      }

      public Event produce() {
         if (ParserImpl.this.scanner.checkToken(Token.ID.Value)) {
            Token var2 = ParserImpl.this.scanner.getToken();
            if (!ParserImpl.this.scanner.checkToken(Token.ID.FlowEntry, Token.ID.FlowMappingEnd)) {
               ParserImpl.this.states.push(ParserImpl.this.new ParseFlowMappingKey(false));
               return ParserImpl.this.parseFlowNode();
            } else {
               ParserImpl.this.state = ParserImpl.this.new ParseFlowMappingKey(false);
               return ParserImpl.this.processEmptyScalar(var2.getEndMark());
            }
         } else {
            ParserImpl.this.state = ParserImpl.this.new ParseFlowMappingKey(false);
            Token var1 = ParserImpl.this.scanner.peekToken();
            return ParserImpl.this.processEmptyScalar(var1.getStartMark());
         }
      }
   }

   private class ParseFlowMappingEmptyValue implements Production {
      private ParseFlowMappingEmptyValue() {
      }

      public Event produce() {
         ParserImpl.this.state = ParserImpl.this.new ParseFlowMappingKey(false);
         return ParserImpl.this.processEmptyScalar(ParserImpl.this.scanner.peekToken().getStartMark());
      }
   }
}
