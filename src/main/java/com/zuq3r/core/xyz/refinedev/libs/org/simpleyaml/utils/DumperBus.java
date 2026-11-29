package com.zuq3r.core.xyz.refinedev.libs.org.simpleyaml.utils;

import java.io.IOException;
import java.io.Writer;
import java.util.Optional;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DumperBus extends Writer {
   private final ExecutorService executor;
   private final BlockingQueue<Optional<String>> lineQueue;
   private final Dumper source;
   private StringBuffer lineBuffer;

   public DumperBus(Dumper var1, int var2) {
      this.executor = Executors.newSingleThreadExecutor();
      Validate.notNull(var1, "Source not provided");
      this.source = var1;
      this.lineQueue = new ArrayBlockingQueue(var2, true);
   }

   public DumperBus(Dumper var1) {
      this(var1, 100);
   }

   public void dump() throws IOException {
      this.lineBuffer = new StringBuffer();
      this.runThread(() -> {
         try {
            this.source.dump(this);
         } finally {
            this.close();
         }

      });
   }

   public void write(char[] var1, int var2, int var3) throws IOException {
      synchronized(this.lock) {
         int var5 = var2 + var3 - 1;
         if (var5 >= var2 && var5 < var1.length && var1[var5] == '\n') {
            --var5;
            --var3;
            if (var5 >= var2 && var1[var5] == '\r') {
               --var3;
            }

            if (var3 > 0) {
               this.lineBuffer.append(var1, var2, var3);
            }

            this.flush();
         } else {
            this.lineBuffer.append(var1, var2, var3);
         }

      }
   }

   public void flush() throws IOException {
      if (this.lineBuffer.length() > 0) {
         this.append(this.lineBuffer.toString());
      }

      this.lineBuffer.setLength(0);
   }

   private void append(String var1) throws IOException {
      try {
         this.lineQueue.put(Optional.ofNullable(var1));
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      } catch (Exception var4) {
         throw new IOException(var4);
      }

   }

   public String await() throws IOException {
      try {
         return this.lineQueue.isEmpty() && this.isClosed() ? null : (String)((Optional)this.lineQueue.take()).orElse((Object)null);
      } catch (InterruptedException var2) {
         return null;
      } catch (Exception var3) {
         throw new IOException(var3);
      }
   }

   public void close() throws IOException {
      if (!this.isClosed()) {
         this.flush();
         this.lineBuffer = null;
         this.append((String)null);
      }

      this.executor.shutdown();
   }

   protected boolean isClosed() {
      return this.lineBuffer == null;
   }

   public Dumper source() {
      return this.source;
   }

   protected void runThread(Task var1) throws IOException {
      try {
         this.executor.submit(() -> {
            var1.run();
            return null;
         });
      } catch (Exception var3) {
         throw new IOException(var3);
      }
   }

   @FunctionalInterface
   public interface Dumper {
      void dump(Writer var1) throws IOException;
   }

   @FunctionalInterface
   private interface Task {
      void run() throws Exception;
   }
}
