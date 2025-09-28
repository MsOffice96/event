package org.example.eventprocess.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AsyncServiceTest {

    @Autowired
    AsyncService asyncService;

    @Test
    void outerAsyncTask() throws Exception{
        // given
        asyncService.methodOuterAsyncTask();
        // when

        // then
    }

    @Test
    void innerAsyncTask() throws Exception{
        // given
        asyncService.methodInnerAsyncBlockingTask();
        // when

        // then
    }
}