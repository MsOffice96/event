package org.example.eventprocess.event.publisher.specific;

import lombok.RequiredArgsConstructor;
import org.example.eventprocess.event.model.advanced.AbstractXEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InternalXEventPublisher implements SpecificEventPublisher<AbstractXEvent>{
    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public Class<AbstractXEvent> supportType() {
        return AbstractXEvent.class;
    }

    @Override
    public void publish(AbstractXEvent event) {
        // business logic
        applicationEventPublisher.publishEvent(event);
    }
}
