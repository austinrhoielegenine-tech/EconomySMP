package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.composer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.LoaderOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentEventsCollector;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentLine;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentType;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.YAMLException;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.AliasEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.Event;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.MappingStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.NodeEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.ScalarEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.SequenceStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.MappingNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeId;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.ScalarNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.SequenceNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.parser.Parser;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.resolver.Resolver;

public class Composer {
   protected final Parser parser;
   private final Resolver resolver;
   private final Map<String, Node> anchors;
   private final Set<Node> recursiveNodes;
   private int nonScalarAliasesCount = 0;
   private final LoaderOptions loadingConfig;
   private final CommentEventsCollector blockCommentsCollector;
   private final CommentEventsCollector inlineCommentsCollector;
   private int nestingDepth = 0;
   private final int nestingDepthLimit;

   public Composer(Parser var1, Resolver var2, LoaderOptions var3) {
      if (var1 == null) {
         throw new NullPointerException("Parser must be provided");
      } else if (var2 == null) {
         throw new NullPointerException("Resolver must be provided");
      } else if (var3 == null) {
         throw new NullPointerException("LoaderOptions must be provided");
      } else {
         this.parser = var1;
         this.resolver = var2;
         this.anchors = new HashMap();
         this.recursiveNodes = new HashSet();
         this.loadingConfig = var3;
         this.blockCommentsCollector = new CommentEventsCollector(var1, new CommentType[]{CommentType.BLANK_LINE, CommentType.BLOCK});
         this.inlineCommentsCollector = new CommentEventsCollector(var1, new CommentType[]{CommentType.IN_LINE});
         this.nestingDepthLimit = var3.getNestingDepthLimit();
      }
   }

   public boolean checkNode() {
      if (this.parser.checkEvent(Event.ID.StreamStart)) {
         this.parser.getEvent();
      }

      return !this.parser.checkEvent(Event.ID.StreamEnd);
   }

   public Node getNode() {
      this.blockCommentsCollector.collectEvents();
      if (this.parser.checkEvent(Event.ID.StreamEnd)) {
         List var5 = this.blockCommentsCollector.consume();
         Mark var2 = ((CommentLine)var5.get(0)).getStartMark();
         List var3 = Collections.emptyList();
         MappingNode var4 = new MappingNode(Tag.COMMENT, false, var3, var2, (Mark)null, DumperOptions.FlowStyle.BLOCK);
         ((Node)var4).setBlockComments(var5);
         return var4;
      } else {
         this.parser.getEvent();
         Node var1 = this.composeNode((Node)null);
         this.blockCommentsCollector.collectEvents();
         if (!this.blockCommentsCollector.isEmpty()) {
            var1.setEndComments(this.blockCommentsCollector.consume());
         }

         this.parser.getEvent();
         this.anchors.clear();
         this.recursiveNodes.clear();
         return var1;
      }
   }

   public Node getSingleNode() {
      this.parser.getEvent();
      Node var1 = null;
      if (!this.parser.checkEvent(Event.ID.StreamEnd)) {
         var1 = this.getNode();
      }

      if (!this.parser.checkEvent(Event.ID.StreamEnd)) {
         Event var2 = this.parser.getEvent();
         Mark var3 = var1 != null ? var1.getStartMark() : null;
         throw new ComposerException("expected a single document in the stream", var3, "but found another document", var2.getStartMark());
      } else {
         this.parser.getEvent();
         return var1;
      }
   }

   private Node composeNode(Node var1) {
      this.blockCommentsCollector.collectEvents();
      if (var1 != null) {
         this.recursiveNodes.add(var1);
      }

      Node var2;
      if (this.parser.checkEvent(Event.ID.Alias)) {
         AliasEvent var3 = (AliasEvent)this.parser.getEvent();
         String var4 = var3.getAnchor();
         if (!this.anchors.containsKey(var4)) {
            throw new ComposerException((String)null, (Mark)null, "found undefined alias " + var4, var3.getStartMark());
         }

         var2 = (Node)this.anchors.get(var4);
         if (!(var2 instanceof ScalarNode)) {
            ++this.nonScalarAliasesCount;
            if (this.nonScalarAliasesCount > this.loadingConfig.getMaxAliasesForCollections()) {
               throw new YAMLException("Number of aliases for non-scalar nodes exceeds the specified max=" + this.loadingConfig.getMaxAliasesForCollections());
            }
         }

         if (this.recursiveNodes.remove(var2)) {
            var2.setTwoStepsConstruction(true);
         }

         this.blockCommentsCollector.consume();
         this.inlineCommentsCollector.collectEvents().consume();
      } else {
         NodeEvent var5 = (NodeEvent)this.parser.peekEvent();
         String var6 = var5.getAnchor();
         this.increaseNestingDepth();
         if (this.parser.checkEvent(Event.ID.Scalar)) {
            var2 = this.composeScalarNode(var6, this.blockCommentsCollector.consume());
         } else if (this.parser.checkEvent(Event.ID.SequenceStart)) {
            var2 = this.composeSequenceNode(var6);
         } else {
            var2 = this.composeMappingNode(var6);
         }

         this.decreaseNestingDepth();
      }

      this.recursiveNodes.remove(var1);
      return var2;
   }

   protected Node composeScalarNode(String var1, List<CommentLine> var2) {
      ScalarEvent var3 = (ScalarEvent)this.parser.getEvent();
      String var4 = var3.getTag();
      boolean var5 = false;
      Tag var6;
      if (var4 != null && !var4.equals("!")) {
         var6 = new Tag(var4);
         if (var6.isCustomGlobal() && !this.loadingConfig.getTagInspector().isGlobalTagAllowed(var6)) {
            throw new ComposerException((String)null, (Mark)null, "Global tag is not allowed: " + var4, var3.getStartMark());
         }
      } else {
         var6 = this.resolver.resolve(NodeId.scalar, var3.getValue(), var3.getImplicit().canOmitTagInPlainScalar());
         var5 = true;
      }

      ScalarNode var7 = new ScalarNode(var6, var5, var3.getValue(), var3.getStartMark(), var3.getEndMark(), var3.getScalarStyle());
      if (var1 != null) {
         ((Node)var7).setAnchor(var1);
         this.anchors.put(var1, var7);
      }

      ((Node)var7).setBlockComments(var2);
      ((Node)var7).setInLineComments(this.inlineCommentsCollector.collectEvents().consume());
      return var7;
   }

   protected Node composeSequenceNode(String var1) {
      SequenceStartEvent var2 = (SequenceStartEvent)this.parser.getEvent();
      String var3 = var2.getTag();
      boolean var5 = false;
      Tag var4;
      if (var3 != null && !var3.equals("!")) {
         var4 = new Tag(var3);
         if (var4.isCustomGlobal() && !this.loadingConfig.getTagInspector().isGlobalTagAllowed(var4)) {
            throw new ComposerException((String)null, (Mark)null, "Global tag is not allowed: " + var3, var2.getStartMark());
         }
      } else {
         var4 = this.resolver.resolve(NodeId.sequence, (String)null, var2.getImplicit());
         var5 = true;
      }

      ArrayList var6 = new ArrayList();
      SequenceNode var7 = new SequenceNode(var4, var5, var6, var2.getStartMark(), (Mark)null, var2.getFlowStyle());
      if (var2.isFlow()) {
         var7.setBlockComments(this.blockCommentsCollector.consume());
      }

      if (var1 != null) {
         var7.setAnchor(var1);
         this.anchors.put(var1, var7);
      }

      while(!this.parser.checkEvent(Event.ID.SequenceEnd)) {
         this.blockCommentsCollector.collectEvents();
         if (this.parser.checkEvent(Event.ID.SequenceEnd)) {
            break;
         }

         var6.add(this.composeNode(var7));
      }

      if (var2.isFlow()) {
         var7.setInLineComments(this.inlineCommentsCollector.collectEvents().consume());
      }

      Event var8 = this.parser.getEvent();
      var7.setEndMark(var8.getEndMark());
      this.inlineCommentsCollector.collectEvents();
      if (!this.inlineCommentsCollector.isEmpty()) {
         var7.setInLineComments(this.inlineCommentsCollector.consume());
      }

      return var7;
   }

   protected Node composeMappingNode(String var1) {
      MappingStartEvent var2 = (MappingStartEvent)this.parser.getEvent();
      String var3 = var2.getTag();
      boolean var5 = false;
      Tag var4;
      if (var3 != null && !var3.equals("!")) {
         var4 = new Tag(var3);
         if (var4.isCustomGlobal() && !this.loadingConfig.getTagInspector().isGlobalTagAllowed(var4)) {
            throw new ComposerException((String)null, (Mark)null, "Global tag is not allowed: " + var3, var2.getStartMark());
         }
      } else {
         var4 = this.resolver.resolve(NodeId.mapping, (String)null, var2.getImplicit());
         var5 = true;
      }

      ArrayList var6 = new ArrayList();
      MappingNode var7 = new MappingNode(var4, var5, var6, var2.getStartMark(), (Mark)null, var2.getFlowStyle());
      if (var2.isFlow()) {
         var7.setBlockComments(this.blockCommentsCollector.consume());
      }

      if (var1 != null) {
         var7.setAnchor(var1);
         this.anchors.put(var1, var7);
      }

      while(!this.parser.checkEvent(Event.ID.MappingEnd)) {
         this.blockCommentsCollector.collectEvents();
         if (this.parser.checkEvent(Event.ID.MappingEnd)) {
            break;
         }

         this.composeMappingChildren(var6, var7);
      }

      if (var2.isFlow()) {
         var7.setInLineComments(this.inlineCommentsCollector.collectEvents().consume());
      }

      Event var8 = this.parser.getEvent();
      var7.setEndMark(var8.getEndMark());
      this.inlineCommentsCollector.collectEvents();
      if (!this.inlineCommentsCollector.isEmpty()) {
         var7.setInLineComments(this.inlineCommentsCollector.consume());
      }

      return var7;
   }

   protected void composeMappingChildren(List<NodeTuple> var1, MappingNode var2) {
      Node var3 = this.composeKeyNode(var2);
      if (var3.getTag().equals(Tag.MERGE)) {
         var2.setMerged(true);
      }

      Node var4 = this.composeValueNode(var2);
      var1.add(new NodeTuple(var3, var4));
   }

   protected Node composeKeyNode(MappingNode var1) {
      return this.composeNode(var1);
   }

   protected Node composeValueNode(MappingNode var1) {
      return this.composeNode(var1);
   }

   private void increaseNestingDepth() {
      if (this.nestingDepth > this.nestingDepthLimit) {
         throw new YAMLException("Nesting Depth exceeded max " + this.nestingDepthLimit);
      } else {
         ++this.nestingDepth;
      }
   }

   private void decreaseNestingDepth() {
      if (this.nestingDepth > 0) {
         --this.nestingDepth;
      } else {
         throw new YAMLException("Nesting Depth cannot be negative");
      }
   }
}
