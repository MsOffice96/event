package org.example.eventprocess.event.publisher.advanced;

import org.example.eventprocess.event.model.advanced.XGroupEvent;
import org.springframework.stereotype.Component;

@Component
public class ConcreteXGroupPublisher implements AdvancedEventPublisher<XGroupEvent>{
    @Override
    public Class<XGroupEvent> supportAbstractType() {
        return XGroupEvent.class;
    }
}
