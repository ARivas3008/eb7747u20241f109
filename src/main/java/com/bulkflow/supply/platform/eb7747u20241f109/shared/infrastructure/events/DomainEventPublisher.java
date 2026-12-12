package com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.events;

import org.springframework.stereotype.Component;
import org.springframework.context.ApplicationEventPublisher;
import lombok.RequiredArgsConstructor;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.aggregates.AbstractDomainAggregateRoot;


@Component
@RequiredArgsConstructor
public class DomainEventPublisher {
    private final ApplicationEventPublisher applicationEventPublisher;
    public <T extends AbstractDomainAggregateRoot<T>> void publishAndClearEvents(T aggregate) {
        aggregate.domainEvents().forEach(applicationEventPublisher::publishEvent);
        aggregate.clearDomainEvents();
    }
}