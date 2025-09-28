package org.example.eventprocess.event.subscriber.specific;

import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;

public interface SpecificSubscriber<T extends AbstractDomainEvent> {
    Class<T> supportType();

    void subscribe(T event);
}
