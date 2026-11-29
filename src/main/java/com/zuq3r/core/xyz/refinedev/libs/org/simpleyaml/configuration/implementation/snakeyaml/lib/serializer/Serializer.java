package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.serializer;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.DumperOptions;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.comments.CommentLine;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.emitter.Emitable;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.AliasEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.CommentEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.DocumentEndEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.DocumentStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.ImplicitTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.MappingEndEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.MappingStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.ScalarEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.SequenceEndEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.SequenceStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.StreamEndEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events.StreamStartEvent;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.AnchorNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.MappingNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Node;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeId;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.NodeTuple;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.ScalarNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.SequenceNode;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes.Tag;
import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.resolver.Resolver;

public final class Serializer {
   private final Emitable emitter;
   private final Resolver resolver;
   private final boolean explicitStart;
   private final boolean explicitEnd;
   private DumperOptions.Version useVersion;
   private final Map<String, String> useTags;
   private final Set<Node> serializedNodes;
   private final Map<Node, String> anchors;
   private final AnchorGenerator anchorGenerator;
   private Boolean closed;
   private final Tag explicitRoot;

   public Serializer(Emitable var1, Resolver var2, DumperOptions var3, Tag var4) {
      if (var1 == null) {
         throw new NullPointerException("Emitter must  be provided");
      } else if (var2 == null) {
         throw new NullPointerException("Resolver must  be provided");
      } else if (var3 == null) {
         throw new NullPointerException("DumperOptions must  be provided");
      } else {
         this.emitter = var1;
         this.resolver = var2;
         this.explicitStart = var3.isExplicitStart();
         this.explicitEnd = var3.isExplicitEnd();
         if (var3.getVersion() != null) {
            this.useVersion = var3.getVersion();
         }

         this.useTags = var3.getTags();
         this.serializedNodes = new HashSet();
         this.anchors = new HashMap();
         this.anchorGenerator = var3.getAnchorGenerator();
         this.closed = null;
         this.explicitRoot = var4;
      }
   }

   public void open() throws IOException {
      if (this.closed == null) {
         this.emitter.emit(new StreamStartEvent((Mark)null, (Mark)null));
         this.closed = Boolean.FALSE;
      } else if (Boolean.TRUE.equals(this.closed)) {
         throw new SerializerException("serializer is closed");
      } else {
         throw new SerializerException("serializer is already opened");
      }
   }

   public void close() throws IOException {
      if (this.closed == null) {
         throw new SerializerException("serializer is not opened");
      } else {
         if (!Boolean.TRUE.equals(this.closed)) {
            this.emitter.emit(new StreamEndEvent((Mark)null, (Mark)null));
            this.closed = Boolean.TRUE;
            this.serializedNodes.clear();
            this.anchors.clear();
         }

      }
   }

   public void serialize(Node var1) throws IOException {
      if (this.closed == null) {
         throw new SerializerException("serializer is not opened");
      } else if (this.closed) {
         throw new SerializerException("serializer is closed");
      } else {
         this.emitter.emit(new DocumentStartEvent((Mark)null, (Mark)null, this.explicitStart, this.useVersion, this.useTags));
         this.anchorNode(var1);
         if (this.explicitRoot != null) {
            var1.setTag(this.explicitRoot);
         }

         this.serializeNode(var1, (Node)null);
         this.emitter.emit(new DocumentEndEvent((Mark)null, (Mark)null, this.explicitEnd));
         this.serializedNodes.clear();
         this.anchors.clear();
      }
   }

   private void anchorNode(Node var1) {
      if (var1.getNodeId() == NodeId.anchor) {
         var1 = ((AnchorNode)var1).getRealNode();
      }

      if (this.anchors.containsKey(var1)) {
         String var2 = (String)this.anchors.get(var1);
         if (null == var2) {
            var2 = this.anchorGenerator.nextAnchor(var1);
            this.anchors.put(var1, var2);
         }
      } else {
         this.anchors.put(var1, var1.getAnchor() != null ? this.anchorGenerator.nextAnchor(var1) : null);
         switch (var1.getNodeId()) {
            case sequence:
               SequenceNode var11 = (SequenceNode)var1;

               for(Node var13 : var11.getValue()) {
                  this.anchorNode(var13);
               }
               break;
            case mapping:
               MappingNode var4 = (MappingNode)var1;

               for(NodeTuple var7 : var4.getValue()) {
                  Node var8 = var7.getKeyNode();
                  Node var9 = var7.getValueNode();
                  this.anchorNode(var8);
                  this.anchorNode(var9);
               }
         }
      }

   }

   private void serializeNode(Node var1, Node var2) throws IOException {
      if (var1.getNodeId() == NodeId.anchor) {
         var1 = ((AnchorNode)var1).getRealNode();
      }

      String var3 = (String)this.anchors.get(var1);
      if (this.serializedNodes.contains(var1)) {
         this.emitter.emit(new AliasEvent(var3, (Mark)null, (Mark)null));
      } else {
         this.serializedNodes.add(var1);
         switch (var1.getNodeId()) {
            case sequence:
               SequenceNode var9 = (SequenceNode)var1;
               this.serializeComments(var1.getBlockComments());
               boolean var10 = var1.getTag().equals(this.resolver.resolve(NodeId.sequence, (String)null, true));
               this.emitter.emit(new SequenceStartEvent(var3, var1.getTag().getValue(), var10, (Mark)null, (Mark)null, var9.getFlowStyle()));

               for(Node var13 : var9.getValue()) {
                  this.serializeNode(var13, var1);
               }

               this.emitter.emit(new SequenceEndEvent((Mark)null, (Mark)null));
               this.serializeComments(var1.getInLineComments());
               this.serializeComments(var1.getEndComments());
               break;
            case scalar:
               ScalarNode var4 = (ScalarNode)var1;
               this.serializeComments(var1.getBlockComments());
               Tag var5 = this.resolver.resolve(NodeId.scalar, var4.getValue(), true);
               Tag var6 = this.resolver.resolve(NodeId.scalar, var4.getValue(), false);
               ImplicitTuple var7 = new ImplicitTuple(var1.getTag().equals(var5), var1.getTag().equals(var6));
               ScalarEvent var8 = new ScalarEvent(var3, var1.getTag().getValue(), var7, var4.getValue(), (Mark)null, (Mark)null, var4.getScalarStyle());
               this.emitter.emit(var8);
               this.serializeComments(var1.getInLineComments());
               this.serializeComments(var1.getEndComments());
               break;
            default:
               this.serializeComments(var1.getBlockComments());
               Tag var20 = this.resolver.resolve(NodeId.mapping, (String)null, true);
               boolean var21 = var1.getTag().equals(var20);
               MappingNode var14 = (MappingNode)var1;
               List var15 = var14.getValue();
               if (var14.getTag() != Tag.COMMENT) {
                  this.emitter.emit(new MappingStartEvent(var3, var14.getTag().getValue(), var21, (Mark)null, (Mark)null, var14.getFlowStyle()));

                  for(NodeTuple var17 : var15) {
                     Node var18 = var17.getKeyNode();
                     Node var19 = var17.getValueNode();
                     this.serializeNode(var18, var14);
                     this.serializeNode(var19, var14);
                  }

                  this.emitter.emit(new MappingEndEvent((Mark)null, (Mark)null));
                  this.serializeComments(var1.getInLineComments());
                  this.serializeComments(var1.getEndComments());
               }
         }
      }

   }

   private void serializeComments(List<CommentLine> var1) throws IOException {
      if (var1 != null) {
         for(CommentLine var3 : var1) {
            CommentEvent var4 = new CommentEvent(var3.getCommentType(), var3.getValue(), var3.getStartMark(), var3.getEndMark());
            this.emitter.emit(var4);
         }

      }
   }
}
