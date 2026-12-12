package com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.assemblers.MaterialQuantityPersistenceAssembler;

public final class DispatchOrderPersistenceAssembler {
    private DispatchOrderPersistenceAssembler() {}
    public static DispatchOrder toDomainFromPersistence(DispatchOrderPersistenceEntity entity) {
        return DispatchOrder.reconstitute(entity.getId(), entity.getSiloId(), entity.getProductionLineCode(),
                MaterialQuantityPersistenceAssembler.toDomainFromPersistence(entity.getRequestedQuantity()),
                entity.getDispatchStatus(), entity.getRequestedAt());
    }
    public static DispatchOrderPersistenceEntity toPersistenceFromDomain(DispatchOrder order) {
        var entity = new DispatchOrderPersistenceEntity();
        entity.setId(order.getId());
        entity.setSiloId(order.getSiloId());
        entity.setProductionLineCode(order.getProductionLineCode());
        entity.setRequestedQuantity(MaterialQuantityPersistenceAssembler.toPersistenceFromDomain(order.getRequestedQuantity()));
        entity.setDispatchStatus(order.getDispatchStatus());
        entity.setRequestedAt(order.getRequestedAt());
        return entity;}}