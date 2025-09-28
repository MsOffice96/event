package org.example.async;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

public class AsyncTest {
    private static final Logger log = LoggerFactory.getLogger(AsyncTest.class);

    @Test
    void async() throws Exception{
        List<CompletableFuture<String>> futures = IntStream.range(0, 5)
                .mapToObj(i -> CompletableFuture.supplyAsync(() -> {
                    log.info("task-"+i+" sleep");
                    sleep(1000L);
                    return "task-" + i;
                }))
                .toList();

        CompletableFuture[] array = futures.toArray(new CompletableFuture[0]);
        CompletableFuture<Void> completableFutures = CompletableFuture.allOf(array);

        Void join = completableFutures.thenAccept(
                v -> futures.forEach(f -> log.info(f.join()))
        ).join();



//        List<String> listCompletableFuture = completableFutures
//                .thenApply( //
//                        v -> futures.stream().map(CompletableFuture::join).toList()
//                ).join();
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
