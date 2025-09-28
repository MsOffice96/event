package org.example.eventprocess.event.model.advanced;

import lombok.Getter;

@Getter
public abstract class AbstractZEvent extends AbstractDomainEvent {
    private Object data;

    public AbstractZEvent(Object source, Object data) {
        super(source);
        this.data = data;
    }
}
