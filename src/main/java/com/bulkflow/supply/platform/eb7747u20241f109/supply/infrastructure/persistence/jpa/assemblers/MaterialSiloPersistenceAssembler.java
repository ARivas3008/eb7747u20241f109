package com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.entities.MaterialSiloPersistenceEntity;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.assemblers.MaterialQuantityPersistenceAssembler;

public final class MaterialSiloPersistenceAssembler {
    private MaterialSiloPersistenceAssembler() {}
    public static MaterialSilo toDomainFromPersistence(MaterialSiloPersistenceEntity entity) {
        return MaterialSilo.reconstitute(entity.getId(), entity.getSiloCode(), entity.getLocationCode(),
                MaterialQuantityPersistenceAssembler.toDomainFromPersistence(entity.getAvailableQuantity()),
                entity.getActiveOrderId(), entity.getVersion());
    }
    public static MaterialSiloPersistenceEntity toPersistenceFromDomain(MaterialSilo silo) {
        var entity = new MaterialSiloPersistenceEntity();
        entity.setId(silo.getId());
        entity.setVersion(silo.getVersion());
        entity.setSiloCode(silo.getSiloCode());
        entity.setLocationCode(silo.getLocationCode());
        applyOrderState(silo, entity);
        return entity;
    }
    public static void applyOrderState(MaterialSilo silo, MaterialSiloPersistenceEntity entity) {
        entity.setAvailableQuantity(MaterialQuantityPersistenceAssembler.toPersistenceFromDomain(silo.getAvailableQuantity()));
        entity.setActiveOrderId(silo.getActiveOrderId());
    }
}