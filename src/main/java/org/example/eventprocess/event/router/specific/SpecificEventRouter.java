package org.example.eventprocess.event.router.specific;

import lombok.extern.slf4j.Slf4j;
import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;
import org.example.eventprocess.event.publisher.specific.SpecificEventPublisher;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class SpecificEventRouter {
    private final List<SpecificEventPublisher<?>> publishers;
    private final Map<Class<?>, List<SpecificEventPublisher<?>>> publishersMap;

    public SpecificEventRouter(List<SpecificEventPublisher<?>> publishers) {
        this.publishers = publishers;
        this.publishersMap = new ConcurrentHashMap<>();
    }

    public void publish(AbstractDomainEvent d) {
        publish(getPublisherByEventType(d), d);
    }

    private void publish(List<SpecificEventPublisher<?>> publishers,
                         AbstractDomainEvent abstractDomainEvent){
        publishers.forEach(p->p.tryPublish(abstractDomainEvent));
    }

    private List<SpecificEventPublisher<?>> getPublisherByEventType(AbstractDomainEvent d){
        return publishersMap.computeIfAbsent(
                d.getClass(),
                clazz -> publishers.stream()
                        .filter(e->e.supportType().isAssignableFrom(clazz))
                        .toList()
        );
    }
}
