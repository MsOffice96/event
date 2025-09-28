package org.example.eventprocess.event.publisher.specific;

import lombok.RequiredArgsConstructor;
import org.example.eventprocess.event.model.advanced.AbstractZEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InternalZEventPublisher implements SpecificEventPublisher<AbstractZEvent>{
    private final ApplicationEventPublisher applicationEventPublisher;
    @Override
    public Class<AbstractZEvent> supportType() {
        return AbstractZEvent.class;
    }

    @Override
    public void publish(AbstractZEvent event) {
        applicationEventPublisher.publishEvent(event);
    }
}
