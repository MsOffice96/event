package org.example.eventprocess.event.model.advanced;

import lombok.Getter;

@Getter
public abstract class AbstractXEvent extends AbstractDomainEvent {
    private final Object data;

    public AbstractXEvent(Object source, Object data) {
        super(source);
        this.data = data;
    }
}
