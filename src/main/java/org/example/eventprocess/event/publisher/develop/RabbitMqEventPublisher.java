package org.example.eventprocess.event.publisher.develop;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.eventprocess.event.model.basic.BaseEvent;
import org.example.eventprocess.event.publisher.basic.EventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
// todo feat RabbitMq
public class RabbitMqEventPublisher implements EventPublisher {


    @Override
    public void publish(BaseEvent event) {

    }
}
