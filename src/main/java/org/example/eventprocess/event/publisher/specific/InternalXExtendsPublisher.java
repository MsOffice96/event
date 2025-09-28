package org.example.eventprocess.event.publisher.specific;

import lombok.RequiredArgsConstructor;
import org.example.eventprocess.event.model.advanced.XGroupEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InternalXExtendsPublisher implements SpecificEventPublisher<XGroupEvent>{
    private final ApplicationEventPublisher publisher;
    @Override
    public Class<XGroupEvent> supportType() {
        return XGroupEvent.class;
    }

    @Override
    public void publish(XGroupEvent event) {
        publisher.publishEvent(event);
    }
}
