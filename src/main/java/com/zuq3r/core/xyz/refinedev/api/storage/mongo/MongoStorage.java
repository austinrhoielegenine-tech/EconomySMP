package com.zuq3r.core.xyz.refinedev.api.storage.mongo;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import com.mongodb.client.model.Updates;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import org.bson.Document;
import org.bson.conversions.Bson;

public class MongoStorage<V> {
   private static final ReplaceOptions REPLACE_OPTIONS = (new ReplaceOptions()).upsert(true);
   private final ExecutorService threadHandler;
   private final MongoCollection<Document> collection;
   private final Gson gson;
   private final Type typeToken;

   public MongoStorage(ExecutorService var1, MongoCollection<Document> var2, Gson var3) {
      this.threadHandler = var1;
      this.collection = var2;
      this.gson = var3;
      this.typeToken = (new TypeToken<V>() {
      }).getType();
   }

   public CompletableFuture<List<V>> fetchAllEntries() {
      return CompletableFuture.supplyAsync(() -> {
         ArrayList var1 = new ArrayList();
         MongoCursor var2 = this.collection.find().iterator();

         while(var2.hasNext()) {
            Document var3 = (Document)var2.next();
            if (var3 != null) {
               var1.add(this.gson.fromJson(var3.toJson(), this.typeToken));
            }
         }

         return var1;
      }, this.threadHandler);
   }

   public CompletableFuture<List<Document>> fetchAllRawEntries() {
      return CompletableFuture.supplyAsync(() -> {
         ArrayList var1 = new ArrayList();
         MongoCursor var2 = this.collection.find().iterator();

         while(var2.hasNext()) {
            Document var3 = (Document)var2.next();
            var1.add(var3);
         }

         return var1;
      }, this.threadHandler);
   }

   public void saveData(UUID var1, V var2, Type var3) {
      CompletableFuture.runAsync(() -> this.saveDataSync(var1, var2, var3), this.threadHandler);
   }

   public void saveDataSync(UUID var1, V var2, Type var3) {
      Bson var4 = Filters.eq("_id", var1.toString());
      Document var5 = Document.parse(this.gson.toJson(var2, var3));
      this.collection.replaceOne(var4, var5, REPLACE_OPTIONS);
   }

   public void saveRawData(UUID var1, Document var2) {
      CompletableFuture.runAsync(() -> this.saveRawDataSync(var1, var2), this.threadHandler);
   }

   public void saveRawDataSync(UUID var1, Document var2) {
      Bson var3 = Filters.eq("_id", var1.toString());
      this.collection.replaceOne(var3, var2, REPLACE_OPTIONS);
   }

   public V loadData(UUID var1, Type var2) {
      Bson var3 = Filters.eq("_id", var1.toString());
      Document var4 = (Document)this.collection.find(var3).first();
      return (V)(var4 == null ? null : this.gson.fromJson(var4.toJson(), var2));
   }

   public CompletableFuture<V> loadDataAsync(UUID var1, Type var2) {
      return CompletableFuture.supplyAsync(() -> this.loadData(var1, var2), this.threadHandler);
   }

   public Document loadRawData(UUID var1) {
      Bson var2 = Filters.eq("_id", var1.toString());
      return (Document)this.collection.find(var2).first();
   }

   public CompletableFuture<Document> loadRawDataAsync(UUID var1) {
      return CompletableFuture.supplyAsync(() -> this.loadRawData(var1), this.threadHandler);
   }

   public void deleteData(UUID var1) {
      CompletableFuture.runAsync(() -> {
         Bson var2 = Filters.eq("_id", var1.toString());
         this.collection.deleteOne(var2);
      }, this.threadHandler);
   }

   public CompletableFuture<Long> deleteKeyInAll(String var1) {
      return CompletableFuture.supplyAsync(() -> {
         Bson var2 = Updates.unset(var1);
         return this.collection.updateMany(new Document(), var2).getModifiedCount();
      }, this.threadHandler);
   }

   public ExecutorService getThreadHandler() {
      return this.threadHandler;
   }

   public MongoCollection<Document> getCollection() {
      return this.collection;
   }

   public Gson getGson() {
      return this.gson;
   }

   public Type getTypeToken() {
      return this.typeToken;
   }
}
