package com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories.DispatchOrderRepository;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.assemblers.DispatchOrderPersistenceAssembler;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.repositories.DispatchOrderPersistenceRepository;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.events.DomainEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class DispatchOrderRepositoryImpl implements DispatchOrderRepository {
    private final DispatchOrderPersistenceRepository repository;
    private final DomainEventPublisher domainEventPublisher;

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public DispatchOrder save(DispatchOrder order) {
        var saved = DispatchOrderPersistenceAssembler.toDomainFromPersistence(
                repository.saveAndFlush(DispatchOrderPersistenceAssembler.toPersistenceFromDomain(order)));
        if (order.getId() == null) {
            saved.onCreated();
            domainEventPublisher.publishAndClearEvents(saved);
        }
        return saved;
    }
}