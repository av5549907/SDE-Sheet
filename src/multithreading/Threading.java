package multithreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import  java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class Threading {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService ex= Executors.newFixedThreadPool(100);
        ExecutorService ext= Executors.newCachedThreadPool();
        ExecutorService es=Executors.newSingleThreadExecutor();
        Future<String> future= ex.submit(()->{
            return "Task completed";
        });// blocking way to manage threads
        String res=future.get();
        System.out.println(res);
        ex.shutdown();

        // non-blocking way to manage threads
        CompletableFuture<String> cf1=CompletableFuture.supplyAsync(()->{return "indigo";} ).thenApply(Function.identity());
        CompletableFuture<String> cf2=CompletableFuture.supplyAsync(()->{return "Air";} ).thenApply(Function.identity());
        CompletableFuture<String> cf3=CompletableFuture.supplyAsync(()->{return "Vistara";} ).thenApply(Function.identity());
        CompletableFuture cf4=CompletableFuture.allOf(cf1,cf2,cf3);

        //Indigo, Air, Vistara
    }
}
