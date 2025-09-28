package org.example.eventprocess.event.publisher.specific;

import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;

@SuppressWarnings("unchecked")
public interface SpecificEventPublisher<T extends AbstractDomainEvent>{
    Class<T> supportType();
    default void tryPublish(AbstractDomainEvent abstractDomainEvent){
        if (supportType().isAssignableFrom(abstractDomainEvent.getClass())){
            publish((T) abstractDomainEvent);
        }
    }
    void publish(T event);
}
