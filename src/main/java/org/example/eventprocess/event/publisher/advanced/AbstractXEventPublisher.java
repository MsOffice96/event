package org.example.eventprocess.event.publisher.advanced;

import org.example.eventprocess.event.model.advanced.AbstractXEvent;
import org.springframework.stereotype.Component;

@Component
public class AbstractXEventPublisher implements AdvancedEventPublisher<AbstractXEvent>{
    @Override
    public Class<AbstractXEvent> supportAbstractType() {
        return AbstractXEvent.class;
    }
}
