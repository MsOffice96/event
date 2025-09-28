package org.example.eventprocess.event.subscriber.advanced;

import lombok.extern.slf4j.Slf4j;
import org.example.eventprocess.event.model.advanced.XMemberEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomXMemberAsyncEventSubscriber extends AbstractAsyncEventSubscriber<XMemberEvent>{
    @Override
    public Class<XMemberEvent> supportConcreteType() {
        return XMemberEvent.class;
    }

    @Override
    public void businessLogic(XMemberEvent event) {
//        log.info("CustomXMember 'Async' EventSubscriber : {}", event.toString());
    }
}
