package org.example.eventprocess.event.publisher.specific;

import lombok.RequiredArgsConstructor;
import org.example.eventprocess.event.model.advanced.AbstractYEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InternalYEventPublisher implements SpecificEventPublisher<AbstractYEvent>{
    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public Class<AbstractYEvent> supportType() {
        return AbstractYEvent.class;
    }

    @Override
    public void publish(AbstractYEvent event) {
        // business logic
        applicationEventPublisher.publishEvent(event);
    }
}
