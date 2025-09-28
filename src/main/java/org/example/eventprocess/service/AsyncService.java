package org.example.eventprocess.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Service
@Slf4j
public class AsyncService {
    private final Executor platformThreadExecutor;
    private final Executor virtualThreadExecutor;

    public AsyncService(@Qualifier("firstAsyncExecutor") Executor platformThreadExecutor,
                        @Qualifier("virtualThreadExecutor") Executor virtualThreadExecutor) {
        this.platformThreadExecutor = platformThreadExecutor;
        this.virtualThreadExecutor = virtualThreadExecutor;
    }

    @Async("firstAsyncExecutor")
    public void methodOuterAsyncTask() {
        logThreadName(); // taskExecutor thread-1
        CompletableFuture // taskExecutor thread-2
                .supplyAsync(
                        () -> {
                            logThreadName();
                            sleep(2000L);
                            return "end";
                        },
                        virtualThreadExecutor
                ).thenAccept(log::info);
        logThreadName(); // taskExecutor thread-1
    }

    @Async("firstAsyncExecutor")
    public void methodOuterAsyncBlockingTask() {
        logThreadName(); // taskExecutor thread-1
        CompletableFuture<String> stringCompletableFuture = CompletableFuture // taskExecutor thread-2
                .supplyAsync(
                        () -> {
                            logThreadName();
                            sleep(2000L);
                            return "end";
                        },
                        platformThreadExecutor
                );
        logThreadName(); // taskExecutor thread-1
        log.info(stringCompletableFuture.join()); // thread-1 blocking
    }

    public void methodInnerAsyncBlockingTask(){
        logThreadName(); // tomcat thread

        CompletableFuture<String> stringCompletableFuture = CompletableFuture // platform thread
                .supplyAsync(
                        () -> {
                            logThreadName();
                            sleep(2000L);
                            return "end";
                        },
                        platformThreadExecutor
                );

        logThreadName();
        log.info(stringCompletableFuture.join()); // tomcat thread blocking
    }

    public void methodInnerAsyncTask() {
        logThreadName(); // tomcat thread

        CompletableFuture
                .supplyAsync(
                        () -> {
                            logThreadName();
                            sleep(2000L);
                            return "end";
                        },
                        platformThreadExecutor
                ).thenAccept(log::info); // platform thread

        logThreadName(); // tomcat thread
    }


    private void logThreadName(){
        log.info("execute thread name : {}", Thread.currentThread().getName());
    }

    private void sleep(Long millis){
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
