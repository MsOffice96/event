package org.example.eventprocess.event.publisher.develop;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;
import org.example.eventprocess.event.model.basic.BaseEvent;
import org.example.eventprocess.event.publisher.advanced.AdvancedEventPublisher;
import org.example.eventprocess.event.publisher.advanced.PublisherType;
import org.example.eventprocess.event.publisher.basic.EventPublisher;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
// todo feat kafka
public class KafkaEventPublisher implements AdvancedEventPublisher<AbstractDomainEvent> {

    @Override
    public Class<AbstractDomainEvent> supportAbstractType() {
        return AbstractDomainEvent.class;
    }

    @Override
    public PublisherType publisherType() {
        return PublisherType.EXTERNAL;
    }

    @Override
    public void publish(AbstractDomainEvent event) {
//        log.info("kafka event publisher : {} ", event);
    }
}
