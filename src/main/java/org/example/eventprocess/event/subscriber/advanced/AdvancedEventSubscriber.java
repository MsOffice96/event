package org.example.eventprocess.event.subscriber.advanced;

import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;

@SuppressWarnings("unchecked")
public interface AdvancedEventSubscriber<T extends AbstractDomainEvent>{
    Class<T> supportConcreteType();
    default void invoke(AbstractDomainEvent abstractDomainEvent){
//        if (abstractDomainEvent.getClass().equals(supportConcreteType())){
//            businessLogic((T) abstractDomainEvent);
//        }
        businessLogic((T) abstractDomainEvent);
    }
    void businessLogic(T event);
}
