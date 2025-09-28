package org.example.eventprocess.controller;

import lombok.RequiredArgsConstructor;
import org.example.eventprocess.service.AdvancedEventService;
import org.example.eventprocess.service.AsyncService;
import org.example.eventprocess.service.BasicEventService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api")
@RequiredArgsConstructor
public class ApiController {
    private final BasicEventService basicEventService;
    private final AdvancedEventService advancedEventService;

    private final AsyncService asyncService;

    // basic event trigger
    @PostMapping("/event/basic")
    public void basicEvent(@RequestBody Object o){
        basicEventService.event(o);
    }

    // advanced event trigger
    @PostMapping("/event/advanced")
    public void advancedEvent(@RequestBody Object o){
        advancedEventService.advancedEvent(o);
    }

    @GetMapping("/async/inner")
    public void asyncInner(){
        asyncService.methodInnerAsyncTask();
//        asyncService.methodInnerAsyncBlockingTask();
    }

    @GetMapping("/async/outer")
    public void asyncOuter(){
        asyncService.methodOuterAsyncTask();
//        asyncService.methodOuterAsyncBlockingTask();
    }

}
