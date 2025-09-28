package org.example.eventprocess.event.model.advanced;

import lombok.Getter;

@Getter
public class XMemberEvent extends XGroupEvent{
    private final String naming = "XMemberEvent";

    public XMemberEvent(Object source, Object data) {
        super(source, data);
    }
}
