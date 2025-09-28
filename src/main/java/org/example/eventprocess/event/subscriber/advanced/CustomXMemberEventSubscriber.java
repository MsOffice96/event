package org.example.eventprocess.event.subscriber.advanced;

import lombok.extern.slf4j.Slf4j;
import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;
import org.example.eventprocess.event.model.advanced.XMemberEvent;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomXMemberEventSubscriber implements AdvancedEventSubscriber<XMemberEvent> {
    @Override
    public Class<XMemberEvent> supportConcreteType() {
        return XMemberEvent.class;
    }

    @Async("virtualThreadExecutor")
    @Override
    public void invoke(AbstractDomainEvent abstractDomainEvent) {
        AdvancedEventSubscriber.super.invoke(abstractDomainEvent);
    }

    @Override
    public void businessLogic(XMemberEvent event) {
        try {
//            log.info("Thread start: {}", Thread.currentThread().getName());
            Thread.sleep(5000L);
//            log.info("Thread end: {}", Thread.currentThread().getName());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
