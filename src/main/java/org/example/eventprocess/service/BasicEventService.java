package org.example.eventprocess.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.eventprocess.event.model.basic.BaseEvent;
import org.example.eventprocess.event.model.basic.EventType;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BasicEventService {
    private final ApplicationEventPublisher applicationEventPublisher;

    @Transactional
    public void event(Object o) {
        applicationEventPublisher.publishEvent(
                new BaseEvent(this, EventType.BASIC, o)
        );
    }
}
