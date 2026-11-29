package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.nodes;

public class AnchorNode extends Node {
   private final Node realNode;

   public AnchorNode(Node var1) {
      super(var1.getTag(), var1.getStartMark(), var1.getEndMark());
      this.realNode = var1;
   }

   public NodeId getNodeId() {
      return NodeId.anchor;
   }

   public Node getRealNode() {
      return this.realNode;
   }
}
