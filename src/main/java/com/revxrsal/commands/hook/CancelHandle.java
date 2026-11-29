package com.revxrsal.commands.hook;

public interface CancelHandle {
   boolean wasCancelled();

   void cancel();
}
