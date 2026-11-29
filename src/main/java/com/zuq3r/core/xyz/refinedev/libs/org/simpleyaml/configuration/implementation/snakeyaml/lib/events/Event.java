package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.events;

import com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.configuration.implementation.snakeyaml.lib.error.Mark;

public abstract class Event {
   private final Mark startMark;
   private final Mark endMark;

   public Event(Mark var1, Mark var2) {
      this.startMark = var1;
      this.endMark = var2;
   }

   public String toString() {
      return "<" + this.getClass().getName() + "(" + this.getArguments() + ")>";
   }

   public Mark getStartMark() {
      return this.startMark;
   }

   public Mark getEndMark() {
      return this.endMark;
   }

   protected String getArguments() {
      return "";
   }

   public boolean is(ID var1) {
      return this.getEventId() == var1;
   }

   public abstract ID getEventId();

   public boolean equals(Object var1) {
      return var1 instanceof Event ? this.toString().equals(var1.toString()) : false;
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public static enum ID {
      Alias,
      Comment,
      DocumentEnd,
      DocumentStart,
      MappingEnd,
      MappingStart,
      Scalar,
      SequenceEnd,
      SequenceStart,
      StreamEnd,
      StreamStart;
   }
}
