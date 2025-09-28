package org.example.eventprocess.event.model.basic;

import org.springframework.context.ApplicationEvent;

public class BaseEvent extends ApplicationEvent {
    private final EventType eventType;
    private final Object eventObj;

    public BaseEvent(Object source, EventType eventType, Object eventObj) {
        super(source);
        this.eventType = eventType;
        this.eventObj = eventObj;
    }

    public EventType getEventType() {
        return eventType;
    }

    public Object getEventObj() {
        return eventObj;
    }
}
