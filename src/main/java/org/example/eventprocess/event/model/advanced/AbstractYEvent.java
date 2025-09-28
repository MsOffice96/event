package org.example.eventprocess.event.model.advanced;

import lombok.Getter;

@Getter
public abstract class AbstractYEvent extends AbstractDomainEvent {
    private Object data;

    public AbstractYEvent(Object source,Object data) {
        super(source);
        this.data = data;
    }
}
