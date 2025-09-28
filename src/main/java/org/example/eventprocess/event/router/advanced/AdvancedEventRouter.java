package org.example.eventprocess.event.router.advanced;

import lombok.extern.slf4j.Slf4j;
import org.example.eventprocess.event.model.advanced.AbstractDomainEvent;
import org.example.eventprocess.event.publisher.advanced.PublisherType;
import org.example.eventprocess.event.subscriber.advanced.AdvancedEventSubscriber;
import org.example.eventprocess.event.publisher.advanced.AdvancedEventPublisher;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class AdvancedEventRouter {
    private final List<AdvancedEventPublisher<?>> publishers;
    // 비동기 기능때문에 applicationContext 에서 proxy 를 끄내서 쓰는 방식으로 일단 구성
    private final List<AdvancedEventSubscriber<?>> subscribers;
    private final ApplicationContext applicationContext;

    private final Map<Class<? extends AbstractDomainEvent>, List<AdvancedEventSubscriber>> subscriberCache;
    private final Map<Class<? extends AbstractDomainEvent>, List<AdvancedEventPublisher<?>>> publisherCache;

    public AdvancedEventRouter(List<AdvancedEventPublisher<?>> publishers,
                               List<AdvancedEventSubscriber<?>> subscribers,
                               ApplicationContext applicationContext) {
        this.publishers = publishers;
        this.subscribers = subscribers;
        this.applicationContext = applicationContext;
        this.subscriberCache = new ConcurrentHashMap<>();
        this.publisherCache = new ConcurrentHashMap<>();
    }

    @SuppressWarnings("rawtypes")
    public void publish(AbstractDomainEvent abstractDomainEvent) {
        List<AdvancedEventPublisher<?>> supportPublishers = getPublisherBySupportType(abstractDomainEvent);

        List<AdvancedEventSubscriber> proxySupportSubscribers = getSubscribersBySupportType(abstractDomainEvent);

        for (AdvancedEventPublisher<?> supportPublisher : supportPublishers) {
            PublisherType publisherType = supportPublisher.publisherType();
            switch (publisherType) {
                case BOTH -> {
                    publish(supportPublisher, proxySupportSubscribers, abstractDomainEvent);
                    publish(supportPublisher, null, abstractDomainEvent);
                }
                case INTERNAL ->
                    publish(supportPublisher, proxySupportSubscribers, abstractDomainEvent);
                case EXTERNAL ->
                    publish(supportPublisher, null, abstractDomainEvent);
            }
        }

    }

    private void publish(AdvancedEventPublisher<?> publisher, List<AdvancedEventSubscriber> subscribers, AbstractDomainEvent event){
        if (subscribers != null) {
            subscribers.forEach(subscriber -> {
                log.info("publisher : {} -> event : {} -> subscriber : {}",
                        publisher.getClass().getSimpleName(),
                        event.getClass().getSimpleName(),
                        subscriber.getClass().getSimpleName()
                );
                publisher.publish(subscriber, event);
            });
        } else {
            log.info("publisher : {} -> publish event : {} ",
                    publisher.getClass().getSimpleName(),
                    event.getClass().getSimpleName()
            );
            publisher.publish(event);
        }
    }

    private List<AdvancedEventSubscriber> getSubscribersBySupportType(AbstractDomainEvent abstractDomainEvent){
        Class<? extends AbstractDomainEvent> eventClazz = abstractDomainEvent.getClass();
        return subscriberCache.computeIfAbsent(
                eventClazz,
                clazz-> applicationContext
                            .getBeansOfType(AdvancedEventSubscriber.class)
                            .values()
                            .stream()
                            .filter(s -> eventClazz.equals(s.supportConcreteType()))
                            .toList()
        );
    }

    private List<AdvancedEventPublisher<?>> getPublisherBySupportType(AbstractDomainEvent abstractDomainEvent) {
        Class<? extends AbstractDomainEvent> eventClazz = abstractDomainEvent.getClass();
        return publisherCache.computeIfAbsent(
                eventClazz,
                clazz -> publishers.stream()
                        .filter(p->p.isSupportType(abstractDomainEvent))
                        .toList()
        );
    }
}
