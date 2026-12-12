package com.bulkflow.supply.platform.eb7747u20241f109.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.exceptions.DispatchRuleViolationException;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import static com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.exceptions.DispatchRuleViolationException.Reason.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class DispatchOrderCreatedEventHandler {
    private final MaterialSiloRepository materialSiloRepository;

    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void on(DispatchOrderCreatedEvent event) {
        var silo = materialSiloRepository.findById(event.siloId())
                .orElseThrow(() -> new DispatchRuleViolationException(NOT_FOUND));
        if (event.orderId().equals(silo.getActiveOrderId())) return;
        silo.registerOrder(event.orderId(), event.requestedQuantity());
        materialSiloRepository.save(silo);
    }
}