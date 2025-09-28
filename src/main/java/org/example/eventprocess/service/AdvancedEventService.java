package org.example.eventprocess.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.eventprocess.event.model.advanced.*;
import org.example.eventprocess.event.router.advanced.AdvancedEventRouter;
import org.example.eventprocess.event.router.specific.SpecificEventRouter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdvancedEventService {
    private final SpecificEventRouter specificEventRouter;
    private final AdvancedEventRouter advancedEventRouter;

    // Business Logic & Publish Event
    public void event(Object o){
        specificEventRouter.publish(new XGroupEvent(this, 2L));
    }

    public void advancedEvent(Object o){
        log.info("service -> XGroupEvent -> advancedEventRouter");
        advancedEventRouter.publish(new XGroupEvent(this, o));
        log.info("service -> XMemberEvent -> advancedEventRouter");
        advancedEventRouter.publish(new XMemberEvent(this, o));
    }

}
