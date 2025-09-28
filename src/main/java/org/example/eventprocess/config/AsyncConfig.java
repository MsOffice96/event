package org.example.eventprocess.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@Configuration
@EnableAsync
public class AsyncConfig {

    // default task Executor
    @Bean(name = "taskExecutor")
    public Executor defaultTaskExecutor(){
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("Default-AsyncExecutor");
        executor.initialize();
        return executor;
    }

    @Bean(name = "firstAsyncExecutor")
    public Executor taskExecutorF(){
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("First-AsyncExecutor");
        executor.initialize();
        return executor;
    }

    @Bean(name = "secondAsyncExecutor")
    public Executor taskExecutorS(){
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("Second-AsyncExecutor");
        executor.initialize();
        return executor;
    }

    @Bean(name = "virtualThreadExecutor")
    public Executor virtualThreadExecutor() {
//        return Executors.newVirtualThreadPerTaskExecutor();
        ThreadFactory virtualThread = Thread.ofVirtual()
                .name("virtualThread", 0)
                .factory();
        return Executors.newThreadPerTaskExecutor(virtualThread);
    }
}
