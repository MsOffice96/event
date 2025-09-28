package org.example.eventprocess.event.publisher.advanced;

import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;
import org.example.eventprocess.event.subscriber.advanced.AdvancedEventSubscriber;

public interface AdvancedEventPublisher <T extends AbstractDomainEvent>{
    Class<T> supportAbstractType();
    default boolean isSupportType(AbstractDomainEvent event){
        return supportAbstractType().isAssignableFrom(event.getClass());
    }
    default PublisherType publisherType(){
        return PublisherType.INTERNAL;
    }
    default void publish(AdvancedEventSubscriber subscriber,
                         AbstractDomainEvent event){
        subscriber.invoke(event);
    }
    default void publish(AbstractDomainEvent event){

    }

}
