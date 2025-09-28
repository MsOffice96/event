package org.example.eventprocess.event.publisher.advanced;

import org.example.eventprocess.event.model.advanced.XMemberEvent;
import org.springframework.stereotype.Component;

@Component
public class ConcreteXMemberPublisher implements AdvancedEventPublisher<XMemberEvent>{
    @Override
    public Class<XMemberEvent> supportAbstractType() {
        return XMemberEvent.class;
    }
}
