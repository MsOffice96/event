package org.example.eventprocess.event.model.advanced;

import lombok.Getter;

@Getter
public class
XGroupEvent extends AbstractXEvent {
    private final String naming = "XGroupEvent";

    public XGroupEvent(Object source, Object data) {
        super(source, data);
    }
}
