package org.example.eventprocess.event.model.advanced;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public abstract class AbstractDomainEvent {
    private final LocalDateTime occurredAt;
    private final Object source;
    private final Class<?> sourceClass;

    public AbstractDomainEvent(Object source) {
        this.occurredAt = LocalDateTime.now();
        this.source = source;
        this.sourceClass = source != null ? source.getClass() : null;
    }
}
