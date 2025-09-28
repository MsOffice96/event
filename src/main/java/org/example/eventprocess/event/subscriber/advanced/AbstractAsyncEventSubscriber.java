package org.example.eventprocess.event.subscriber.advanced;

import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;
import org.springframework.scheduling.annotation.Async;

public abstract class AbstractAsyncEventSubscriber<T extends AbstractDomainEvent>
        implements AdvancedEventSubscriber<T> {

    @Override
    @Async("firstAsyncExecutor")
    public void invoke(AbstractDomainEvent abstractDomainEvent) {
        AdvancedEventSubscriber.super.invoke(abstractDomainEvent);
    }
}
