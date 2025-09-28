package org.example.eventprocess.event.publisher.basic;

import org.example.eventprocess.event.model.basic.BaseEvent;

public interface EventPublisher {
    void publish(BaseEvent event);
}
